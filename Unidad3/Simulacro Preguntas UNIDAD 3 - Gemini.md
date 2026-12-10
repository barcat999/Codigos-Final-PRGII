**A- "En Java Swing, ¿qué diferencia hay entre un Contenedor (JFrame, JPanel) y un Componente (JButton, JLabel, JTextField), y para qué sirve un Layout Manager (FlowLayout, BorderLayout, GridLayout)?"**



* contenedor -> objeto que aloja y organiza elementos gráficos

  * JFrame -> contenedor principal -> crea un hilo de ejecución paralelo al de la aplicación
  * JPanel -> contenedor secundario -> ayuda a organizar componentes internamente
* componente -> elemento visual individual con el que el usuario interactúa

  * JButton -> botón de accion
  * JLabel -> texto simple
  * JTextField -> cuadro de texto de una linea
* Layaout Manager -> controlan cómo se sitúan los componentes en un contenedor

  * FlowLayaout -> añade los componentes de izquierda a derecha y de arriba hacia abajo
  * BorderLayaout -> divide el contenedor en 5 zonas: North , South , East , West , y Center
  * GridLayaout -> utiliza una matriz de celdas del mismo tamaño



**B- "¿Cómo funciona el modelo de delegación de eventos en Java Swing? Explicá los tres actores que intervienen (Fuente, Evento y Oyente/Listener) y cómo se conecta un JButton para que ejecute una acción al hacer clic."**



* fuente -> objeto donde ocurre la acción -> ej un boton (JButton)
* evento -> objeto que encapsula la información de lo que ocurrió -> eh ActionEvent
* oyente -> objeto que "escucha" o espera ese evento y define qué hacer cuando llega -> recibe el evento y ejecuta la respuesta -> implementa la interfaz correspondiente (ActionListener) y define qué hacer dentro de actionPerformed(ActionEvent e)
* conexion entre JButton y clic -> se registran mediante boton.addActionListener(oyente) cuando ocurre el clic , la fuente notifica a todos los oyentes registrados llamando a su actionPerformed()



**C- "¿Qué diferencia hay entre implementar una interfaz Listener directamente (por ejemplo MouseListener o WindowListener) versus heredar de una clase Adapter (MouseAdapter o WindowAdapter), y por qué existen los Adapters?"**



* la diferencia que radica en ambas es que en listener estas obligado a escribir todos los metodos que exige las interfaz (los demas quedan vacios) , por mas que no se haga uso de todos. con ese problema es que existe el adapter , que nos permite hacer uso de un solo metodo -> se reemplaza listener por adapter -> como un adapter es una clase y Java no tiene herencia múltiple de clases , si la clase ya hereda de otra , no se puede hacer extends MouseAdapter en esa misma clase , se tiene que usar una clase interna o anónima



**D- "En Swing, ¿para qué sirve un ButtonGroup cuando usás varios JRadioButton, y cómo obtenés el texto que escribió el usuario en un JTextField?"**



* BottonGroup -> agrupa botones de selección justamente como JRadioButton -> para que solo uno esté seleccionado a la vez. al marcar uno, los demás del grupo se desmarcan automáticamente 
* obtener texto del JTextField -> se llama al método campoTXT.getText() , que devuelve un string

