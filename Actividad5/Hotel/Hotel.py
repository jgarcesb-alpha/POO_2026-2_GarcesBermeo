# -*- coding: utf-8 -*-
"""
Created on Sat Dec 12 01:53:38 2026

@author: Garces
"""

import tkinter as tk
from tkinter import messagebox, ttk
import datetime as dt

class Huesped:
    def __init__(self, nombre, apellido, numeroID, fechaIngreso):
        self.nombre = nombre
        self.apellido = apellido
        self.numeroID = numeroID
        self.fechaIngreso = fechaIngreso
    
class Habitacion:
    def __init__(self, numero, tipo, precioNoche):
        self.numero = numero
        self.disponible: bool = True
        self.tipo = tipo
        self.huespedActual: Huesped | None =  None
        self.precioNoche = precioNoche
    
class Hotel:
    def __init__(self):
        self.habitaciones: dict[int, Habitacion] = {}
        self.agregarHabitacion()
        
    def agregarHabitacion(self) -> None:
        precioSencillo = 120_000
        precioSuite = 150_000
        
        for num in range(101, 106):
            self.habitaciones[num] = Habitacion(
                numero=num,
                tipo="Sencilla",
                precioNoche=precioSencillo,
                )
            
        for num in range(201, 206):
            self.habitaciones[num] = Habitacion(
                numero=num,
                tipo="Suite",
                precioNoche = precioSuite,
                )
    
    def ocuparHabitacion(self, numero: int, huesped: Huesped) -> None:
        try:
            hab = self.habitaciones[numero]
            if hab.disponible == True:
                hab.huespedActual = huesped
                hab.disponible = False
                
            else:
                raise ValueError(f"La habitación {numero} está ocupada.")
        except KeyError:
            raise ValueError(f"La habitación {numero} no existe.")
            
    def liberarHabitacion(self, numero: int, fechaSalida: dt.date) -> float:
        try:
            hab = self.habitaciones[numero]
        except KeyError as exc:
            raise ValueError(f"La habitacion {numero} no existe.") from exc
            
        if hab.disponible or hab.huespedActual is None:
            raise ValueError(f"La habitacion {numero} esta disponible.")
        
        salida = fechaSalida if fechaSalida is not None else dt.date.today()
        ingreso = hab.huespedActual.fechaIngreso
        
        if isinstance(ingreso, dt.datetime):
            ingreso = ingreso.date()
            
        if salida < ingreso:
            raise ValueError("La fecha de salida no puede ser anterior a la de ingreso")
        
        dias = (salida-ingreso).days
        noches = max(1, dias)
        total = float(noches*hab.precioNoche)
        
        hab.huespedActual = None
        hab.disponible = True
        return total
        
class VentanaPrincipal(tk.Tk):
    def __init__(self):
        super().__init__()
        self.hotel = Hotel()
        self.title("Gestión de hotel")
        self.geometry("500x300")
        self.resizable(False, False)
        self.construirContenido()

    def construirContenido(self):
        frame = ttk.Frame(self, padding = 20)
        frame.pack(fill="both", expand=True)
        
        ttk.Label(
            frame,
            text="Gestión de hotel",
            font = ("TkDefaultFont", 13, "bold"),
            ).pack(pady=(10,6))
        
        ttk.Button(frame, text="Ingreso de huesped", command = self.ingresoHuesped).pack(fill="x", pady=4)
        ttk.Button(frame, text = "Salida de huesped", command = self.salidaHuesped).pack(fill="x", pady=4)
        
    def ingresoHuesped(self):
        VentanaIngresoHuesped(self, self.hotel)
            
    def salidaHuesped(self):
        VentanaSalidaHuesped(self, self.hotel)
            
class VentanaIngresoHuesped(tk.Toplevel):
    def __init__(self, parent, hotel: Hotel):
        super().__init__(parent)
        self.hotel = hotel
        self.title("Ingreso de huesped")
        self.geometry("400x300")
        self.transient(parent)
        self.grab_set()
        self.construirFormulario()
        
    def construirFormulario(self):
        frame = ttk.Frame(self, padding=15)
        frame.pack(fill="both", expand=True)
        
        libres = [
            f"{hab.numero} - {hab.tipo} (${hab.precioNoche:,.0f})"
            for hab in self.hotel.habitaciones.values()
            if hab.disponible
            ]
        
        ttk.Label(frame, text="Habitacion disponible").grid(row=0, column=0, sticky="w", pady=4)
        self.comboHab = ttk.Combobox(frame, values=libres, state="readonly")
        self.comboHab.grid(row=0, column=1, sticky="ew", pady=4)
        if libres:
            self.comboHab.current(0)
            
        ttk.Label(frame, text="Nombre:").grid(row=1, column=0, sticky="w", pady=4)
        self.entryNombre = ttk.Entry(frame)
        self.entryNombre.grid(row=1, column=1, sticky = "ew", pady=4)
        
        ttk.Label(frame, text="Apellido:").grid(row=2, column=0, sticky="w", pady=4)
        self.entryApellido = ttk.Entry(frame)
        self.entryApellido.grid(row=2, column=1, sticky = "ew", pady=4)
        
        ttk.Label(frame, text="Documento:").grid(row=3, column=0, sticky="w", pady=4)
        self.entryID = ttk.Entry(frame)
        self.entryID.grid(row=3, column=1, sticky = "ew", pady=4)
        
        ttk.Label(frame, text="Ingreso (YYYY-MM-DD):").grid(row=4, column=0, sticky="w", pady=4)
        self.entryIngreso = ttk.Entry(frame)
        self.entryIngreso.insert(0, dt.date.today().isoformat())
        self.entryIngreso.grid(row=4, column=1, sticky = "ew", pady=4)
        
        frame.columnconfigure(1, weight=1)
        
        btn = ttk.Button(frame, text="Registrar ingreso", command=self.guardar)
        btn.grid(row=5, column=0, columnspan=2, sticky="ew", pady=(12,0))
        if not libres:
            btn.state(["disabled"])
            
    def guardar(self):
        try:
            seleccion = self.comboHab.get().strip()
            if not seleccion:
                raise ValueError("Selecciona una habitacion disponible")
                
            numHab = int(seleccion.split(" - ", 1)[0])
            nombre = self.entryNombre.get().strip()
            apellido = self.entryApellido.get().strip()
            numID = self.entryID.get().strip()
            fechaTXT = self.entryIngreso.get().strip()
            
            if not nombre or not apellido or not numID:
                raise ValueError("Completa, nombre, apellido y documento.")
                
            fechaIngreso = dt.date.fromisoformat(fechaTXT)
            huesped = Huesped(nombre, apellido, numID, fechaIngreso)
            self.hotel.ocuparHabitacion(numHab, huesped)
            
            messagebox.showinfo("Exito",f"Habitacion {numHab} ocupada por {nombre}")
            self.destroy()
        
        except ValueError as exc:
            messagebox.showerror("Error de validacion", str(exc))
            
class VentanaSalidaHuesped(tk.Toplevel):
    def __init__(self, parent, hotel: Hotel):
        super().__init__(parent)
        self.hotel = hotel
        self.title("Salida de huesped")
        self.geometry("400x300")
        self.transient(parent)
        self.grab_set()
        self.construirFormulario()
        
    def construirFormulario(self):
        frame = ttk.Frame(self, padding = 15)
        frame.pack(fill = "both", expand = True)
        
        ocupadas = [
            f"{hab.numero} - {hab.huespedActual.nombre} {hab.huespedActual.apellido} ({hab.huespedActual.fechaIngreso})"
            for hab in self.hotel.habitaciones.values()
            if not hab.disponible and hab.huespedActual is not None
            ]
        
        ttk.Label(frame, text = "Habitacion ocupada:").grid(row=0, column=0, sticky="w", pady=4)
        self.comboHab = ttk.Combobox(frame, values = ocupadas, state = "readonly")
        self.comboHab.grid(row = 0, column = 1, sticky = "ew", pady = 4)
        if ocupadas:
            self.comboHab.current(0)
        
        ttk.Label(frame, text = "Salida (YYYY-MM-DD)").grid(row=1, column=0, sticky="w", pady=4)
        self.entryFecha = ttk.Entry(frame)
        self.entryFecha.insert(0, dt.date.today().isoformat())
        self.entryFecha.grid(row=1, column=1, sticky="ew", pady=4)
        
        frame.columnconfigure(1, weight=1)
        
        btn = ttk.Button(frame, text = "Calcular y liberar", command = self.procesarSalida)
        btn.grid(row=2, column=0, columnspan=2, sticky="ew", pady=(12,0))
        if not ocupadas:
            btn.state(["disabled"])
            
    def procesarSalida(self):
        try:
            seleccion = self.comboHab.get().strip()
            if not seleccion:
                raise ValueError("Selecciona una habitación ocupada")
                
            numHab = int(seleccion.split(" - ", 1)[0])
            fechaSalida = dt.date.fromisoformat(self.entryFecha.get().strip())
            total = self.hotel.liberarHabitacion(numHab, fechaSalida)
            
            messagebox.showinfo(
                "Salida registrada",
                f"Habitacion {numHab} liberada.\nTotal a cobrar: ${total:,.0f}",
                )
            self.destroy()
        except ValueError as exc:
            messagebox.showerror("Error", str(exc))
    
if __name__ == "__main__":
    app = VentanaPrincipal()
    app.mainloop()