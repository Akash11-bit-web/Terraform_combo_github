
import sqlite3
from flask import Flask, request
#displaying users from db
app = Flask(__name__)
#routing
@app.route("/user")
def get_user():

    username = request.args.get("username")
    # db connection
    connection = sqlite3.connect("users.db")

    # Intentionally vulnerable SQL query
    query = f"SELECT * FROM users WHERE username = '{username}'"

    result = connection.execute(query)

    return str(result.fetchall())
#
#