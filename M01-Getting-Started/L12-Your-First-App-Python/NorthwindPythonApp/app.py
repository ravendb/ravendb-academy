from datetime import datetime
from ravendb import DocumentStore


class Order:
    def __init__(self, **fields):
        self.__dict__.update(fields)

    @classmethod
    def from_json(cls, json_dict):
        return cls(Id=None, **json_dict)


store = DocumentStore(urls=["http://localhost:8080"], database="Northwind")
store.initialize()
print("Store ready for database: " + store.database)

# Store a document
# with store.open_session() as session:
#     order = Order(
#         Company="companies/1-A",
#         Employee="employees/1-A",
#         OrderedAt=datetime.now(),
#         Lines=[
#             {"Product": "products/1-A", "ProductName": "Chai", "PricePerUnit": 18, "Quantity": 2}
#         ],
#     )

#     session.store(order)
#     print("New order ID: " + order.Id)

#     session.save_changes()
#     new_order_id = order.Id

# Load, change, delete
# with store.open_session() as session:
    # loaded = session.load("orders/1-A", Order)
    # print("Loaded: " + loaded.Id + ", shipped to " + loaded.ShipTo["City"])

    # loaded_again = session.load("orders/1-A", Order)

    # loaded.Freight = 50
    # session.save_changes()
    # print("Freight changed to 50")

    # session.delete("orders/1-A")
    # session.save_changes()
    # print("Deleted: " + "orders/1-A")

# Query
with store.open_session() as session:
    german_orders = list(
        session.query(object_type=Order).where_equals("ShipTo.Country", "Germany")
    )

    print("Orders shipped to Germany: " + str(len(german_orders)))

store.close()
