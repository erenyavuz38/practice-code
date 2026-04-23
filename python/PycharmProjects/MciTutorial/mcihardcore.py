import tkinter as tk
import  random as rnd
print("**********************************")
from tkinter import ttk


class MyApp(tk.Tk):
    def __init__(self,root):
        self.root = root
        self.init_ui()


    def init_ui(self):
        self.root.title("My App")
        self.canvas = tk.Canvas(self.root,bg="white",height=900,width=1500)
        self.canvas.grid(column = 0, row = 0)

        self.button = ttk.Button(self.root,text="Click Me", command=self.button_click)
        self.button.grid(row=1,column=0)

    def button_click(self):
        self.canvas.delete("all")
        x = rnd.randint(0,1500)
        y = rnd.randint(0,900)
        width = rnd.randint(100,500)
        self.circle = self.canvas.create_oval(x-int(width/2),y-int(width/2),
                                              x+int(width/2),y+int(width/2),
                                              fill="blue", tags="c")
        self.canvas.tag_bind("c","<Button-1>",self.circle_click)

    def circle_click(self,event):
        self.canvas.itemconfig(self.circle,fill="red")

if __name__ == "__main__":
    root = tk.Tk()
    app = MyApp(root)
    root.mainloop()