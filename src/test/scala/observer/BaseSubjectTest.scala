package cl.uchile.dcc
package observer

import munit.FunSuite

class BaseSubjectTest extends FunSuite {
  private var subject: TestSubject = _
  private var observer: TestObserver = _

  override def beforeEach(context: BeforeEach): Unit = {
    subject = new TestSubject
    observer = new TestObserver
  }

  private class TestSubject extends BaseSubject[Int] {
    def publish(event: Int): Unit = {
      notifyObservers(event)
    }
  }

  private class TestObserver extends Observer[Int] {
    var receivedEvents: List[Int] = Nil
    var receivedSubject: Option[Subject[Int]] = None

    override def update(subject: Subject[Int], event: Int): Unit = {
      receivedEvents = receivedEvents :+ event
      receivedSubject = Some(subject)
    }
  }

  test("A registered observer receives notifications") {

    subject.attach(observer)
    subject.publish(10)

    assertEquals(observer.receivedEvents, List(10))
    assert(observer.receivedSubject.contains(subject))
  }

  test("Multiple observers receive notifications") {
    val observer2 = new TestObserver

    subject.attach(observer)
    subject.attach(observer2)

    subject.publish(20)

    assertEquals(observer.receivedEvents, List(20))
    assertEquals(observer2.receivedEvents, List(20))
  }

  test("A detached observer does not receive notifications") {

    subject.attach(observer)
    subject.detach(observer)

    subject.publish(30)

    assertEquals(observer.receivedEvents, List.empty[Int])
  }

  test("An observer cannot be registered twice") {

    subject.attach(observer)
    subject.attach(observer)

    subject.publish(40)

    assertEquals(observer.receivedEvents, List(40))
  }

  test("A subject can notify without registered observers") {

    subject.publish(50)
  }

  test("An observer can detach itself during a notification") {
    var notifications = 0

    val selfDetachingObserver = new Observer[Int] {

      override def update(source: Subject[Int], event: Int): Unit = {
        notifications += 1
        source.detach(this)
      }
    }

    subject.attach(selfDetachingObserver)
    subject.attach(observer)

    subject.publish(10)
    subject.publish(20)

    assertEquals(notifications, 1)
    assertEquals(observer.receivedEvents, List(10, 20))
  }


}
