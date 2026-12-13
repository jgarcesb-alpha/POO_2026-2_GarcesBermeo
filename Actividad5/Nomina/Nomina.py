# -*- coding: utf-8 -*-
"""
Created on Fri Dec 11 21:56:37 2026

@author: Garces
"""
import tkinter as tk
from tkinter import messagebox, ttk
from dataclasses import dataclass
from pathlib import Path

CARGOS = ["DIRECTIVO", "ESTRATEGICO", "OPERATIVO"]
GENEROS = ["M", "F"]

@dataclass
class Empleado:
    nombre: str
    apellido: str
    cargo: list
    genero: str
    diasTrabajo: int
    salarioDiario: float
    otrosIngresos: float
    pagosSalud: float
    aportePensiones: float
    
    def calcularSalarioMes(self) -> float:
        return (self.diasTrabajo*self.salarioDiario) + self.otrosIngresos - self.pagosSalud - self.aportePensiones
    
class VentanaAgregarEmpleado(tk.Toplevel):
    def __init__(self, parent, lista_empleados):
        super().__init__(parent)
        self.lista_empleados = lista_empleados
        self._vcmd_texto = (self.register(self.validartextoSinNumeros), "%P")
        self.title("Agregar Empleado")
        self.geometry("420x430")
        self.resizable(False,False)
        self.transient(parent)
        self.grab_set()
        self.construirFormulario()
        
    def validartextoSinNumeros(self, propuesto: str) -> bool:
        if propuesto == "":
            return True
        return all(
            not ch.isdigit() and (ch.isalpha() or ch in (" ", "-", "'"))
            for ch in propuesto
            )
        
    def construirFormulario(self):
        frame = ttk.Frame(self, padding = 16)
        frame.pack(fill="both", expand=True)
        frame.columnconfigure(1, weight=1)
        
        #Nombre
        ttk.Label(frame, text="Nombre:").grid(row=0, column=0, sticky="w", pady=5, padx=(0, 10))
        self.entry_nombre = ttk.Entry(frame, validate="key", validatecommand=self._vcmd_texto,)
        self.entry_nombre.grid(row=0, column=1, sticky="ew", pady=5)
        
        #Apellidos
        ttk.Label(frame, text="Apellidos:").grid(row=1, column=0, sticky="w", pady=5, padx=(0, 10))
        self.entry_apellidos = ttk.Entry(frame, validate="key", validatecommand=self._vcmd_texto,)
        self.entry_apellidos.grid(row=1, column=1, sticky="ew", pady=5)
        
        #Cargo
        ttk.Label(frame, text="Cargo:").grid(row=2, column=0, sticky="w", pady=5, padx=(0, 10))
        self.combo_cargo = ttk.Combobox(frame, values=CARGOS, state="readonly")
        self.combo_cargo.set(CARGOS[0])
        self.combo_cargo.grid(row=2, column=1, sticky="ew", pady=5)
        
        #Genero
        ttk.Label(frame, text="Genero:").grid(row=3, column=0, sticky="w", pady=5, padx=(0, 10))
        self.combo_genero = ttk.Combobox(frame, values=GENEROS, state="readonly")
        self.combo_genero.set(GENEROS[0])
        self.combo_genero.grid(row=3, column=1, sticky="ew", pady=5)
        
        #Días trabajados
        ttk.Label(frame, text="Dias trabajados:").grid(row=4, column=0, sticky="w", pady=5, padx=(0, 10))
        self.var_dias = tk.StringVar(value="30")
        self.spin_dias = ttk.Spinbox(frame, from_=1, to=31, increment=1, textvariable=self.var_dias, state="readonly")
        self.spin_dias.grid(row=4, column=1, sticky="ew", pady=5)
        
        #Salario diario
        ttk.Label(frame, text = "Salario diario:").grid(row=5, column=0, sticky="w", pady=5, padx=(0,10))
        self.entry_salarioDiario = tk.Entry(frame)
        self.entry_salarioDiario.grid(row=5, column = 1, sticky = "ew", pady = 5)
        
        #Otros ingresos
        ttk.Label(frame, text="Otros ingresos:").grid(row=6, column=0, sticky="w", pady=5, padx=(0, 10))
        self.entry_otrosIngresos = ttk.Entry(frame)
        self.entry_otrosIngresos.insert(0, "0")
        self.entry_otrosIngresos.grid(row=6, column=1, sticky="ew", pady=5)
        
        #Pagos salud
        ttk.Label(frame, text="Pagos salud:").grid(row=7, column=0, sticky="w", pady=5, padx=(0, 10))
        self.entry_pagosSalud = ttk.Entry(frame)
        self.entry_pagosSalud.insert(0, "0")
        self.entry_pagosSalud.grid(row=7, column=1, sticky="ew", pady=5)
        
        #Pagos pension
        ttk.Label(frame, text="Pagos pension:").grid(row=8, column=0, sticky="w", pady=5, padx=(0, 10))
        self.entry_pagosPension = ttk.Entry(frame)
        self.entry_pagosPension.insert(0, "0")
        self.entry_pagosPension.grid(row=8, column=1, sticky="ew", pady=5)
        
        btn_frame = ttk.Frame(frame)
        btn_frame.grid(row=9, column=0, columnspan=2, pady=(16,0))
        
        ttk.Button(btn_frame, text="Guardar", command=self.guardarEmpleado).pack(side="left", padx=6)
        ttk.Button(btn_frame, text = "Limpiar", command=self.limpiarCampos).pack(side="left", padx=6)
        ttk.Button(btn_frame, text="Cancelar", command = self.destroy).pack(side="left", padx=6)
        
    def parsearFloatNoNegativo(self, texto: str, nombreCampo: str) -> float | None:
        limpio = texto.strip().replace(",", ".")
        if not limpio:
            messagebox.showwarning("Campo vacio", f"Debe ingresar un valor para '{nombreCampo}'.", parent=self)
            return None
        try:
            valor = float(limpio)
            if valor < 0:
                messagebox.showwarning("Valor invalido", f"{nombreCampo} no puede ser negativo.", parent=self)
                return None
            return valor
        except ValueError:
            messagebox.showerror("Formato Invalido", f"{nombreCampo} debe ser un numero valido.", parent=self)
            return None
            
    def guardarEmpleado(self):
        nombre = self.entry_nombre.get().strip()
        apellidos = self.entry_apellidos.get().strip()
        
        if not nombre or not apellidos:
            messagebox.showwarning("Campos obligatorios", "Nombres y apellidos son obligatorios", parent=self)
            return
        
        cargo = self.combo_cargo.get().strip()
        genero = self.combo_genero.get().strip()
        
        salarioDiario = self.parsearFloatNoNegativo(self.entry_salarioDiario.get(), "Salario diario")
        if salarioDiario is None:
            return
        
        try:
            diasTrabajo = int(self.var_dias.get())
            if not (1 <= diasTrabajo <= 31):
                raise ValueError
        except ValueError:
            messagebox.showerror("Valor invalido", "Los dias trabajados deben estar entre 1 y 31")
            return
        
        otrosIngresos = self.parsearFloatNoNegativo(self.entry_otrosIngresos.get(), "Otros ingresos")
        if otrosIngresos is None:
            return
        
        pagosSalud = self.parsearFloatNoNegativo(self.entry_pagosSalud.get(), "Pagos salud")
        if pagosSalud is None:
            return
        
        aportePensiones = self.parsearFloatNoNegativo(self.entry_pagosPension.get(), "Pagos pension")
        if aportePensiones is None:
            return
        
        empleado = Empleado(
            nombre=nombre,
            apellido=apellidos,
            cargo=cargo,
            genero = genero,
            salarioDiario = salarioDiario,
            diasTrabajo = diasTrabajo,
            otrosIngresos = otrosIngresos,
            pagosSalud = pagosSalud,
            aportePensiones = aportePensiones
            )
        
        self.lista_empleados.agregar(empleado)
        messagebox.showinfo("Guardado", f"Empleado {nombre} {apellidos} agregado correctamente.", parent=self)
        self.destroy()
        
    def limpiarCampos(self):
        self.entry_nombre.delete(0, tk.END)
        self.entry_apellidos.delete(0, tk.END)
        self.entry_nombre.config(validate="key", validatecommand=self._vcmd_texto)
        self.entry_apellidos.config(validate="key", validatecommand=self._vcmd_texto)
        self.combo_cargo.set(CARGOS[0])
        self.combo_genero.set(GENEROS[0])
        self.entry_salarioDiario.delete(0, tk.END)
        self.var_dias.set("30")
        self.entry_otrosIngresos.delete(0, tk.END)
        self.entry_otrosIngresos.insert(0, "0")
        self.entry_pagosSalud.delete(0, tk.END)
        self.entry_pagosSalud.insert(0, "0")
        self.entry_pagosPension.delete(0, tk.END)
        self.entry_pagosPension.insert(0,"0")
        
class lista_empleados:
    def __init__(self):
        self.lista: list[Empleado] = []
        
    def agregar(self, empleado: Empleado) -> None:
        self.lista.append(empleado)
        
    def calcularTotalNomina(self) -> float:
        return sum(emp.calcularSalarioMes() for emp in self.lista)
    
    def obtenerMatriz(self) -> list[tuple[str, str, float]]:
        """Devuelve (nombre, apellidos, sueldo_mensual) para llenar la tabla"""
        return[
            (emp.nombre, emp.apellido, emp.calcularSalarioMes())
            for emp in self.lista
            ]
    def guardarArchivo(self, ruta_carpeta: str|Path|None = None) -> Path:
        carpeta = (
            Path(__file__).resolve().parent
            if ruta_carpeta is None
            else Path(ruta_carpeta)
            )
        carpeta.mkdir(parents=True, exist_ok=True)
        archivoSalida = carpeta / "Nomina.txt"
        
        lineas = [
            "NOMINA DE EMPLEADOS",
            "=" * 55,
            f"{'Nombre': <18} {'Apellidos':<20} {'Sueldo Mensual':>15}",
            "-" * 55,
            ]
        
        for emp in self.lista:
            sueldo = emp.calcularSalarioMes()
            lineas.append(f"{emp.nombre:<18} {emp.apellido:<20} $ {sueldo:>13,.2f}")
        
        lineas.append("-"*55)
        lineas.append(f"{'TOTAL NOMINA':<39} $ {self.calcularTotalNomina():>13,.2f}")
            
        archivoSalida.write_text("\n".join(lineas), encoding="utf-8")
        return archivoSalida
    
class VentanaCalcularNomina(tk.Toplevel):
    def __init__(self, parent, lista_empleados: lista_empleados):
        super().__init__(parent)
        self.lista_empleados = lista_empleados
        self.title("Calcular nómina")
        self.geometry("500x340")
        self.resizable(False, False)
        self.transient(parent)
        self.grab_set()
        self.construirUI()
        self.cargarDatos()
        
    def construirUI(self):
        frame = ttk.Frame(self, padding=14)
        frame.pack(fill="both", expand=True)
        
        columnas = ("nombre", "apellidos", "sueldo")
        self.tabla = ttk.Treeview(frame, columns=columnas, show="headings", height=10)
        
        self.tabla.heading("nombre", text="Nombre")
        self.tabla.heading("apellidos", text="Apellidos")
        self.tabla.heading("sueldo", text="Sueldo mensual")
        
        self.tabla.column("nombre", width = 150, anchor="w")
        self.tabla.column("apellidos", width = 170, anchor = "w")
        self.tabla.column("sueldo", width = 130, anchor = "e")
        
        scrollbar = ttk.Scrollbar(frame, orient="vertical", command=self.tabla.yview)
        self.tabla.configure(yscrollcommand = scrollbar.set)
        
        self.tabla.pack(side="top", fill="both", expand=True)
        scrollbar.pack(side="right", fill="y")
        
        panelInferior = ttk.Frame(frame)
        panelInferior.pack(side="bottom", fill="x", pady=(12, 0))
        
        self.lblTotal = ttk.Label(
            panelInferior,
            text="Total Nomina: $0.00",
            font=("TkDefaultFont", 10, "bold"),
            )
        self.lblTotal.pack(side="left")
        
        ttk.Button(panelInferior, text = "Cerrar", command=self.destroy).pack(side="right")
        
    def cargarDatos(self):
        for fila_id in self.tabla.get_children():
            self.tabla.detlete(fila_id)
            
        for nombre, apellido, sueldo in self.lista_empleados.obtenerMatriz():
            self.tabla.insert("",tk.END, values=(nombre, apellido, f"${sueldo:,.2f}"))
        
        total = self.lista_empleados.calcularTotalNomina()
        self.lblTotal.config(text=f"Total nomina: ${total:,.2f}")
        

class VentanaPrincipalNomina(tk.Tk):
    def __init__(self):
        super().__init__()
        self.lista_empleados = lista_empleados()
        self.title("Gestion de Nomina")
        self.geometry("460x280")
        self.resizable(False, False)
        self.construirMenu()
        self.construirContenido()
        
    def construirMenu(self):
        barraMenu = tk.Menu(self)
        menuNomina = tk.Menu(barraMenu, tearoff=0)
    
        menuNomina.add_command(label="Agregar Empleado", command= self.abrirAgregarEmpleado)
        menuNomina.add_command(label="Calcular Nomina", command = self.abrirCalcularNomina)
        menuNomina.add_separator()
        menuNomina.add_command(label="Guardar Archivo", command = self.guardarArchivo)
        
        barraMenu.add_cascade(label="Menu", menu=menuNomina)
        self.config(menu=barraMenu)
        
    def construirContenido(self):
        frame = ttk.Frame(self, padding=20)
        frame.pack(fill="both", expand=True)
        
        ttk.Label(
            frame,
            text="Sistema de Nomina de Empleados",
            font=("TkDefaultFont", 13, "bold"),
            ).pack(pady=(10,6))
        
        ttk.Label(
            frame,
            text="Use el menu superior para registrar empleados, consultar la nomina o generar Nomina.txt",
            wraplength=400,
            justify="center",
            ).pack(pady=(0,18))
        
        ttk.Button(frame, text="Agregar empleado", command = self.abrirAgregarEmpleado).pack(fill="x", pady=4)
        ttk.Button(frame, text="Calcular nomina", command = self.abrirCalcularNomina).pack(fill="x", pady=4)
        ttk.Button(frame, text = "Guardar archivo", command = self.guardarArchivo).pack(fill="x", pady=4)
        
    def abrirAgregarEmpleado(self):
        VentanaAgregarEmpleado(self, self.lista_empleados)
            
    def abrirCalcularNomina(self):
        if not self.lista_empleados.lista:
            messagebox.showinfo("Sin empleados", "Debe agregar por lo menos un empleado para calcular la nómina", parent=self)
            return
        VentanaCalcularNomina(self, self.lista_empleados)
            
    def guardarArchivo(self):
        if not self.lista_empleados.lista:
            messagebox.showwarning("Sin datos", "no hay empleados registrados para guardar en Nomina.txt", parent=self)
            return
        try:
            rutaGuardada = self.lista_empleados.guardarArchivo()
            messagebox.showinfo("Archivo guardado", f"La nómina se guardo correctamente en: \n{rutaGuardada}",parent=self)
        except OSError as exc:
            messagebox.showerror("Error al guardiar", f"No se pudo guardar Nomina.txt:\n{exc}", parent=self)
                
if __name__ == "__main__":
    app = VentanaPrincipalNomina()
    app.mainloop()