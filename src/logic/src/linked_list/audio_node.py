class Node:
    def __init__(self, audio_path):
        self.audio_path = audio_path
        self.next = None
        self.prev = None