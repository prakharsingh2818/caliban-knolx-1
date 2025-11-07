case class Order(id: String, destination: String, total: Double, `type`: OrderType)

sealed trait OrderType

case object OrderType {
  case object Large extends OrderType
  case object Normal extends OrderType
}

case class GetOrderArgs(id: String)
case class AddOrderArgs(destination: String, total: Float)
case class EditDestinationArgs(id: String, destination: String)

// define all the queries - equivalent to REST GET Calls
case class Queries(
                  getOrder: GetOrderArgs => Option[Order],
                  orders: Seq[Order]
                  )

// define all the mutations - equivalent to REST PUT, POST, DELETE etc..
case class Mutations(
                    addOrder: AddOrderArgs => Option[Order],
                    editDestination: EditDestinationArgs => Option[Order]
                    )

