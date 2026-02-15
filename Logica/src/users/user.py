class User:
    def __init__(self, username: str, password_hash: str, is_premium: bool = False):
        self.username = username
        self.password_hash = password_hash
        self.is_premium = is_premium

    def __repr__(self):
        return f"User(username='{self.username}', is_premium={self.is_premium})"