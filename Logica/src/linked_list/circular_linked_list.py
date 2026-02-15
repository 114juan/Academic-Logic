from audio_node import Node
from base_linked_list import BaseLinkedList


class CircularLinkedList(BaseLinkedList):
    def insert_at_end(self, data):
        new_node = Node(data)
        if not self.head:
            self.head = new_node
            self.head.next = self.head
            return
        current = self.head
        while current.next != self.head:
            current = current.next
        current.next = new_node
        new_node.next = self.head

    def insert_at_beginning(self, data):
        new_node = Node(data)
        if not self.head:
            self.head = new_node
            self.head.next = self.head
            return
        current = self.head
        while current.next != self.head:
            current = current.next
        new_node.next = self.head
        current.next = new_node
        self.head = new_node

    def insert_after(self, prev_data, data):
        current = self.head
        if not current:
            raise ValueError("List is empty.")
        while True:
            if current.data == prev_data:
                new_node = Node(data)
                new_node.next = current.next
                current.next = new_node
                return
            current = current.next
            if current == self.head:
                break
        raise ValueError(f"Node with data {prev_data} not found.")

    def delete(self, data):
        if not self.head:
            raise ValueError("List is empty.")
        current = self.head
        prev = None
        while True:
            if current.data == data:
                if current == self.head and current.next == self.head:  # Only one node in the list
                    self.head = None
                else:
                    if current == self.head:  # Deleting the head
                        tail = self.head
                        while tail.next != self.head:
                            tail = tail.next
                        self.head = current.next
                        tail.next = self.head
                    else:
                        prev.next = current.next
                return
            prev = current
            current = current.next
            if current == self.head:
                break
        raise ValueError(f"Node with data {data} not found.")

    def search(self, data):
        if not self.head:
            return False
        current = self.head
        while True:
            if current.data == data:
                return True
            current = current.next
            if current == self.head:
                break
        return False

    def traverse(self):
        elements = []
        if not self.head:
            return elements
        current = self.head
        while True:
            elements.append(current.data)
            current = current.next
            if current == self.head:
                break
        return elements