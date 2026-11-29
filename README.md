# DS.2E2--Ejercicio-8-Registro-Compartido-de-Movimientos-de-Insumos
#### **Explicación y Razonamiento de la Solución (para documentar):**

&gt; **Razonamiento:** Para consolidar las entradas y salidas de insumos entre depósito, consultorios y laboratorio sin discrepancias de stock, se implementó la clase `RegistroMovimientosInsumos` bajo el patrón **Singleton**.

* **Registro Unificado de Insumos:** Todos los sectores comparten el mismo objeto de historial para auditoría global de inventario.
* **Control de Stock No Negativo:** El método `registrar` valida que las salidas no excedan el saldo actual calculado dinámicamente a partir de los movimientos de entrada previa.
* **Inmutabilidad del Historial:** La lista de movimientos es de solo lectura hacia los clientes externos (`List.copyOf`), impidiendo ediciones o eliminaciones accidentales de transacciones de insumos.


<img width="1280" height="336" alt="captura" src="https://github.com/user-attachments/assets/e47960f7-7c10-4d1e-833b-143c7bdde496" />
