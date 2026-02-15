from users.user_manager import UserManager
from users.user import User
import tkinter as tk
from tkinter import messagebox

class AuthenticationWindow:
    def __init__(self, root):
        self.root = root
        self.root.title("Authentication")
        self.user_manager = UserManager()

        # Frame para el inicio de sesión
        self.login_frame = tk.Frame(self.root)
        self.login_frame.pack(pady=10)

        tk.Label(self.login_frame, text="Login", font=("Arial", 14)).grid(row=0, column=0, columnspan=2, pady=5)
        tk.Label(self.login_frame, text="Username:").grid(row=1, column=0, sticky="e")
        tk.Label(self.login_frame, text="Password:").grid(row=2, column=0, sticky="e")

        self.login_username = tk.Entry(self.login_frame)
        self.login_password = tk.Entry(self.login_frame, show="*")
        self.login_username.grid(row=1, column=1, pady=5)
        self.login_password.grid(row=2, column=1, pady=5)

        tk.Button(self.login_frame, text="Login", command=self.login).grid(row=3, column=0, columnspan=2, pady=10)

        # Frame para el registro
        self.register_frame = tk.Frame(self.root)
        self.register_frame.pack(pady=10)

        tk.Label(self.register_frame, text="Register", font=("Arial", 14)).grid(row=0, column=0, columnspan=2, pady=5)
        tk.Label(self.register_frame, text="Username:").grid(row=1, column=0, sticky="e")
        tk.Label(self.register_frame, text="Password:").grid(row=2, column=0, sticky="e")
        tk.Label(self.register_frame, text="Premium:").grid(row=3, column=0, sticky="e")

        self.register_username = tk.Entry(self.register_frame)
        self.register_password = tk.Entry(self.register_frame, show="*")
        self.register_premium = tk.BooleanVar()
        self.register_username.grid(row=1, column=1, pady=5)
        self.register_password.grid(row=2, column=1, pady=5)
        tk.Checkbutton(self.register_frame, variable=self.register_premium).grid(row=3, column=1, pady=5)

        tk.Button(self.register_frame, text="Register", command=self.register).grid(row=4, column=0, columnspan=2, pady=10)

    def login(self):
        username = self.login_username.get()
        password = self.login_password.get()

        if not username or not password:
            messagebox.showerror("Error", "Please fill in all fields.")
            return

        if self.user_manager.authenticate_user(username, password):
            messagebox.showinfo("Success", f"Welcome, {username}!")
        else:
            messagebox.showerror("Error", "Invalid username or password.")

    def register(self):
        username = self.register_username.get()
        password = self.register_password.get()
        is_premium = self.register_premium.get()

        if not username or not password:
            messagebox.showerror("Error", "Please fill in all fields.")
            return

        try:
            self.user_manager.register_user(username, password, is_premium)
            messagebox.showinfo("Success", "User registered successfully!")
        except ValueError as e:
            messagebox.showerror("Error", str(e))
