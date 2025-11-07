import scala.collection.mutable
import scala.util.Random

class OrderService {
  private val db: mutable.HashMap[String, Order] = mutable.HashMap(
    "1"-> Order("1", "Delhi", 200.12, OrderType.Normal),
    "2" -> Order("2", "Delhi", 200.12, OrderType.Normal),
    "3" -> Order("3", "Delhi", 200.12, OrderType.Normal)
  )

  def getOrder(id: String): Option[Order] =   db.get(id)
  def orders: Seq[Order] = db.values.toSeq
  def addOrder(destination: String, total: Double): Option[Order] = {
    val id = Random.nextLong(10000).toString
    val orderType = if(total >= 20000.0) OrderType.Large else OrderType.Normal
    val order = Order(id = id, destination = destination, total = total, `type` = orderType)
    db.put(id, order)
    db.get(id)
  }

  def editDestination(id: String, destination: String): Option[Order] = {
    db.get(id).flatMap { order =>
      val updatedOrder = order.copy(destination = destination)
      db.update(id, updatedOrder)
      db.get(id)
    }
  }
}
