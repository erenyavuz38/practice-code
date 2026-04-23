import tkinter as tk

def button_clicked():
    label.config(text="Button was clicked")

root = tk.Tk()
root.title("MCI Übung")

label = tk.Label(root, text="Hello World!")
label.grid(row=0, column=0)

buton = tk.Button(root,text="Click Me!",
                  command=button_clicked)
buton.grid(row=1,column=0)
root.mainloop()