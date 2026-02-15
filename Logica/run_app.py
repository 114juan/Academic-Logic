import sys
from tkinter import Tk
from src.gui.authentication_window import AuthenticationWindow
from src.users.user import User
from src.users.user_manager import UserManager

if __name__ == "__main__":
    root = Tk()
    app = AuthenticationWindow(root)
    root.mainloop()