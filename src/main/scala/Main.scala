import caliban.{GraphQL, RootResolver, graphQL}
import zio.{Scope, ZIO, ZIOAppArgs, ZIOAppDefault}

object Main extends ZIOAppDefault {
  private val orderService: OrderService = new OrderService

  // define resolvers for each case class - Queries, Mutations and Subscriptions
  private val queries: Queries = Queries(
    getOrder = args => orderService.getOrder(args.id),
    orders = orderService.orders
  )
  private val mutations: Mutations = Mutations(
    addOrder = args => orderService.addOrder(destination = args.destination, total = args.total),
    editDestination = args => orderService.editDestination(id = args.id, destination = args.destination)
  )

  // grouping individual resolvers into a RootResolver that is passed to the graphQL function
  private val rootResolver: RootResolver[Queries, Mutations, Unit] = RootResolver(queries, mutations)

  import caliban.schema.Schema.auto._
  import caliban.schema.ArgBuilder.auto._

  private val api: GraphQL[Any] = graphQL(rootResolver)
  // println(api.render)

  private val query: String = {
    """
      |{
      |  getOrder(id: "1") { 
      |    destination, 
      |    total, 
      |    type 
      |  }
      |}
      |""".stripMargin
  }

  override def run: ZIO[Any with ZIOAppArgs with Scope, Any, Any] = {
    for {
      interpreter <- api.interpreter
      result <- interpreter.execute(query)
      _ <- zio.Console.print(result.data.toString)
    } yield ()
  }
}
