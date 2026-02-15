from audio_node import Node
from base_linked_list import BaseLinkedList

class DoublyLinkedList(BaseLinkedList):
    def insert_at_end(self, data):
        new_node = Node(data)
        if not self.head:
            self.head = new_node
            return
        current = self.head
        while current.next:
            current = current.next
        current.next = new_node
        new_node.prev = current

    def insert_at_beginning(self, data):
        new_node = Node(data)
        new_node.next = self.head
        if self.head:
            self.head.prev = new_node
        self.head = new_node

    def insert_after(self, prev_data, data):
        current = self.head
        while current and current.data != prev_data:
            current = current.next
        if not current:
            raise ValueError(f"Node with data {prev_data} not found.")
        new_node = Node(data)
        new_node.next = current.next
        new_node.prev = current
        if current.next:
            current.next.prev = new_node
        current.next = new_node

    def delete(self, data):
        if not self.head:
            raise ValueError("List is empty.")
        if self.head.data == data:
            if self.head.next:
                self.head.next.prev = None
            self.head = self.head.next
            return
        current = self.head
        while current and current.data != data:
            current = current.next
        if not current:
            raise ValueError(f"Node with data {data} not found.")
        if current.next:
            current.next.prev = current.prev
        if current.prev:
            current.prev.next = current.next

    def search(self, data):
        current = self.head
        while current:
            if current.data == data:
                return True
            current = current.next
        return False

    def traverse(self):
        elements = []
        current = self.head
        while current:
            elements.append(current.data)
            current = current.next
        return elements