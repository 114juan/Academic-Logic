import json
import hashlib
from pathlib import Path
from user import User

class UserManager:
    def __init__(self, data_file: str = "data/users.json"):
        self.data_file = Path(data_file)
        self.users = self._load_users()

    def _load_users(self):
        if not self.data_file.exists():
            return []
        with open(self.data_file, "r", encoding="utf-8") as file:
            user_data = json.load(file)
            return [User(**user) for user in user_data]

    def _save_users(self):
        with open(self.data_file, "w", encoding="utf-8") as file:
            json.dump([user.__dict__ for user in self.users], file, indent=4)

    def hash_password(self, password: str) -> str:
        return hashlib.sha256(password.encode()).hexdigest()

    def register_user(self, username: str, password: str, is_premium: bool = False):
        if any(user.username == username for user in self.users):
            raise ValueError(f"Username '{username}' is already taken.")
        password_hash = self.hash_password(password)
        new_user = User(username, password_hash, is_premium)
        self.users.append(new_user)
        self._save_users()

    def authenticate_user(self, username: str, password: str) -> bool:
        password_hash = self.hash_password(password)
        for user in self.users:
            if user.username == username and user.password_hash == password_hash:
                return True
        return False

    def get_user(self, username: str) -> User:
        for user in self.users:
            if user.username == username:
                return user
        raise ValueError(f"User '{username}' not found.")