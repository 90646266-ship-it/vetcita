# Respuestas teóricas (Bloque 2)
1 prevencion Los errores : 
El ingreso manual de texto libre para la especie conejo o fehcas
/horas fuera de rango permite queel rececionista digite datos 4
inavalidos antes de ser procesados 

propuestoa : Implementar seleccion por menu 
numerado para especies validas y validacion 
del campo inmmediata 

2,. Ver el estado de sistema 
Durante la conexion con postgre
o el procesamiento de un lote  grande, la consola no muestr
indicadores de progreso ni confirmacion visual clara del costo
calculado ants de guardas

Propuesta : Pos mostrar mensajes de estado 
cosa que asi ayuda a indentificar , y una vista previa del desglose
antes de persistir .

3.-No recuerda 
El usuario debe recordar las relgas del negocio sin ayuda en pantalla 

Propuesta : mostrar las relgas vigentes directamente en las etiquetas





## Pregunta 5

### a)Las pruebas unitarias son como una red de seguridad
verifgica que las salidas del metodo calcular permanece identicas
antes y desúes de reestructurar el codio proc. Si se hubera indtroducio un error al extraer
Aplicar Recargo urgerncia o Aplicar descuento frecuente
las pruebas habrianallado inmmediatamente

### b)
Sin join Fetch  en citas del dia , listar 40 citas de mascotas 
distitnas provocaria el problema N+1  y el hibnerate ejecutaria 41 consultas 
para trar las 40 citas mas 40 sleect , indivioduales a mascoatas la invocar el metofo de get mascota . 
a parte siget mascota , se accede fuera del bloqu try,
donde se cerro la sesion ,, Hibernate lanzaria una exception , por 
que el prozy no tiene conexion activar para cargar el objeto

## Pregunta 6

### a)
En el ci.yml , agregaria los pasos del logic action ,y el push action
apuntando al dockerifle del proyecto. L aimagen debe construirse despues de
nvm verify y nunca antes para garantizar que solo el codigo compliado 
y validado por las pruebas de calculadora costo
se empaquete como artefacto desplegable. asi evita imagenes defectuosas

### b)
Dentro de la red interna creada por el docker compose , los contenedores se resuelve por nombre de}
seervicio , mientras que desde el anfitiro , se accede mediante el mapeo 
de puertos publicados hacia el exterior .
El 2volumen con nombre" desacopla datos de Postgre SQLdel ciclo de vida del 
contenedor evitando perder las citas al recrealro
y el healty ceck asegura que vetcita arranque solo caundo posstgre ya acepta conexiones .