import tkinter as tk
from tkinter import filedialog, messagebox
import pygame.mixer
from linked_list.singly_linked_list import SinglyLinkedList
from linked_list.audio_node import Node
from pathlib import Path

class MainWindow:
    def __init__(self, root):
        self.root = root
        self.root.title("Audio Manager")
        self.root.geometry("400x300")

        # Inicializar pygame.mixer
        pygame.mixer.init()

        # Lista enlazada para los audios
        self.audio_list = SinglyLinkedList()

        # Botón para añadir audio
        self.add_audio_button = tk.Button(self.root, text="Add Audio", command=self.add_audio)
        self.add_audio_button.pack(pady=10)

        # Botón para reproducir audio
        self.play_audio_button = tk.Button(self.root, text="Play Audio", command=self.play_audio)
        self.play_audio_button.pack(pady=10)

        # Botón para detener audio
        self.stop_audio_button = tk.Button(self.root, text="Stop Audio", command=self.stop_audio)
        self.stop_audio_button.pack(pady=10)

        # Botón para generar HTML
        self.generate_html_button = tk.Button(self.root, text="Generate HTML", command=self.generate_html)
        self.generate_html_button.pack(pady=10)

        # Lista para mostrar los audios añadidos
        self.audio_listbox = tk.Listbox(self.root, width=50, height=10)
        self.audio_listbox.pack(pady=10)

    def add_audio(self):
        # Abrir un cuadro de diálogo para seleccionar un archivo de audio
        file_path = filedialog.askopenfilename(
            title="Select Audio File",
            filetypes=(("Audio Files", "*.mp3;*.wav"), ("All Files", "*.*"))
        )
        if file_path:
            # Crear un nodo de audio y añadirlo a la lista enlazada
            audio_node = Node(file_path)
            self.audio_list.insert_at_end(audio_node)

            # Mostrar el archivo en la interfaz
            self.audio_listbox.insert(tk.END, file_path.split("/")[-1])

    def play_audio(self):
        # Reproducir el audio seleccionado
        selected_index = self.audio_listbox.curselection()
        if not selected_index:
            messagebox.showerror("Error", "Please select an audio file to play.")
            return

        # Obtener el nodo correspondiente de la lista enlazada
        current = self.audio_list.head
        for _ in range(selected_index[0]):
            current = current.next

        audio_path = current.data
        pygame.mixer.music.load(audio_path)
        pygame.mixer.music.play()

    def stop_audio(self):
        # Detener la reproducción de audio
        pygame.mixer.music.stop()

    def generate_html(self):
        # Ruta del template HTML
        template_path = Path("src/gui/html_templates/singly_list_template.html")
        output_path = Path("output/singly_list.html")

        # Leer el contenido del template
        if not template_path.exists():
            messagebox.showerror("Error", "Template file not found.")
            return

        with open(template_path, "r", encoding="utf-8") as template_file:
            template_content = template_file.read()

        # Generar el contenido dinámico basado en la lista enlazada
        current = self.audio_list.head
        nodes_html = ""
        while current:
            nodes_html += f'<div class="node"><span>{current.data.split("/")[-1]}</span></div>\n'
            current = current.next

        # Insertar los nodos en el template
        html_content = template_content.replace("<!-- Example nodes -->", nodes_html)

        # Guardar el archivo HTML generado
        output_path.parent.mkdir(parents=True, exist_ok=True)
        with open(output_path, "w", encoding="utf-8") as output_file:
            output_file.write(html_content)

        messagebox.showinfo("Success", f"HTML file generated at: {output_path.resolve()}")
