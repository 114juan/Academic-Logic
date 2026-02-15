from audio_node import Node
from base_linked_list import BaseLinkedList


class DoublyCircularLinkedList(BaseLinkedList):
    def insert_at_end(self, data):
        new_node = Node(data)
        if not self.head:
            self.head = new_node
            self.head.next = self.head
            self.head.prev = self.head
            return
        tail = self.head.prev
        tail.next = new_node
        new_node.prev = tail
        new_node.next = self.head
        self.head.prev = new_node

    def insert_at_beginning(self, data):
        new_node = Node(data)
        if not self.head:
            self.head = new_node
            self.head.next = self.head
            self.head.prev = self.head
            return
        tail = self.head.prev
        new_node.next = self.head
        new_node.prev = tail
        tail.next = new_node
        self.head.prev = new_node
        self.head = new_node

    def insert_after(self, prev_data, data):
        current = self.head
        if not current:
            raise ValueError("List is empty.")
        while True:
            if current.data == prev_data:
                new_node = Node(data)
                new_node.next = current.next
                new_node.prev = current
                current.next.prev = new_node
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
        while True:
            if current.data == data:
                if current.next == current: 
                    self.head = None
                else:
                    current.prev.next = current.next
                    current.next.prev = current.prev
                    if current == self.head: 
                        self.head = current.next
                return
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