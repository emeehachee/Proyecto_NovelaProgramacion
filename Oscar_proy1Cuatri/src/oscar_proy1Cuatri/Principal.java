package oscar_proy1Cuatri;

import java.util.Arrays;
import java.util.Scanner;

public class Principal {
	
	//Declaro un Scanner estatico para no tener que poner(crear) en cada funcion un Scanner para recoger los datos
	static Scanner sc = new Scanner (System.in);
	
	//Declaro variables estaticas para poder utilizarlas en todo el proyecto	
	static int vidas; 				//vidas actuales del jugador, serviran para jugar los retos
	static int vidasjugables;		//vidas que el jugador eligio al princpio de la historia (al inicar un reto se copiaran las vidasJugables a vidas para tener las mismas vidas en cada reto)
	static int modoJuego;			//modo de juego elegido por el jugador
	static int puntos;				//puntos de todo el programa (siempre que se elija el modo competicion)
	
	public static void main (String[] args) {
		
		System.out.println("===================================\n"
					+ "\tUNA NOCHE CUALQUIERA\n"
					+ "===================================\n");
		
		System.out.println("Bienvenido a este ¿posible? y extraño mundo.\r\n\n"
				+ "Seguro que sabes perfectamente cómo funcionan este tipo de juegos, pero por si acaso te voy a dar una breve explicación y unos cuantos\r\n"
				+ "consejos previos a sumergirte en esta historia.");	
		
		System.out.println("(Introduce la tecla ENTER para continuar)");
		sc.nextLine();			 //Para obligar al usuario a pulsar "enter" para continuar la historia
		mododejuego();		
	}
	
	/**
	 * Funcion para dirigir al usuario a un capitulo correspondiente con el parametro indicado
	 * @param capitulo , numero entero que corresponde con el capitulo al que queremos dirigirnos
	 */
	static void capitulo(int capitulo) {
		
	    switch (capitulo) {
	        case 1->{
	        	capitulo1();
	        }
	        case 2->{
	        	capitulo2();
	        }
	        case 3->{
	        	capitulo3();
	        }
	        case 4->{
	        	capitulo4();
	        }
	        case 5->{
	        	capitulo5();
	        }
	    }
	}
	
	/**
	 * Funcion para dirigir al usuario a un reto correspondiente con el parametro indicado
	 * @param reto, numero entero para poder entrar a una de las opciones del switch
	 */
	static void reto(int reto) {
		
	    switch (reto) {
	        case 1->{
	        	reto1();
	        }
	        case 2->{
	        	reto2();
	        }
	        case 3->{
	        	reto3();
	        }
	        case 4->{
	        	reto4();
	        }
	        case 5->{
	        	reto5();
	        }
	    }
	}
	
	/**
	 * Funcion para ingresar el modo de juego y en caso necesario(modo 1), las vidas que el usuario elija, ademas se guardaran, el modo de juego, las vidas y,
	 *  en caso necesario(al elegir modo competicion), los puntos en las variables estaticas
	 */
	static void mododejuego() {
		
		System.out.println("MODO DE JUEGO");
		
		System.out.println("Selecciona el modo de juego.\r\n"
				+ "1. Lectura libre (sin puntuación).\r\n"
				+ "2. Competición."); 
		
		System.out.print("Eleccion: ");
		String modo=sc.next();
		
		while(!modo.equals("1") && !modo.equals("2")) {
			System.out.println("Ingresa un número correcto (1:Libre - 2:Competicon)");
			System.out.print("Eleccion: ");
			modo=sc.next();
		}

		System.out.println("Has elegido el modo "+ modo);
		
		if(modo.equals("1")) {
			modoJuego=1;
			System.out.println("¿Cuál será el máximo número de intentos permitido por reto?");
			vidas=sc.nextInt();
			while(vidas<=0) {
				System.out.println("Elije una cantidad de vidas adecuada (mayor que 0):");
				vidas=sc.nextInt();
			}
		}else if(modo.equals("2")) {
			modoJuego=2;
			vidas=2;
			puntos=0;
		}
		
		System.out.println("Tienes " +vidas+ " vidas por reto");
		
		vidasjugables=vidas; 	//copio el numero de vidas a vidasjugables para poder reinicar las vidas en cada reto
		
		antesdeempezar();
	}
	
	/**
	 * Funcion que muestra por pantalla informacion, dependiendo de el numero que ingresa el usuario (comprobando que este sea correcto) llevara a "quiero saber mas" si elije 1 , o "capitulo1" si elije 2
	 */
	static void antesdeempezar() {
		
		System.out.println();
		
		System.out.println("ANTES DE EMPEZAR");
		
		System.out.println("Antes de nada, necesito que entiendas que esto es más que un juego. Aunque me gustaría que me dieses la oportunidad de sorprenderte, no\r\n"
				+ "quiero que te sientas obligado; así que, si no te gusta leer, te aconsejo que no sigas adelante y olvides que nos hemos conocido...\r\n\n"
				+ "La historia literaria es mucho más extensa que la jugable; para avanzar tendrás que leer... y mucho!!\r\n\n"
				+ "Oh, perdona ¿Qué me decías?");
		
		System.out.println("1. No he dicho nada, continua \r\n"
				+ "2. Me aburren los tutoriales, paso de tus consejos. Quiero empezar ya!!");
		
		System.out.print("Eleccion: ");
		String numADE=sc.next();
		
		numADE=pedirModo(numADE);
		
		System.out.println("Has elegido el numero: " +numADE);
		
		if(numADE.equals("1")) {
			quierosabermas();
		}else if(numADE.equals("2")) {
			capitulo(1);
		}
	}
	
	/**
	 * Funcion que muestra por pantalla informacion, dependiendo de el numero que ingresa el usuario (comprobando que este sea correcto) llevara a "hastaluego" si elije 1 , o "capitulo1" si elije 2 
	 */
	static void quierosabermas() {
		
		System.out.println();
		
		System.out.println("QUIERO SABER MAS...");
		
		System.out.println("Bien, en ese caso sigamos...\r\n\n"
				+ "En cada pantalla tendrás que:\r\n"
				+ "• Elegir entre las opciones posibles introduciendo el número asociado.\r\n"
				+ "• Introducir la solución a los distintos problemas que se te planteen. Solo avanzaras de capitulo si superas el reto, por lo que ten\r\n"
				+ "cuidado con contestar lo primero que se te ocurra, porque solo tienes dos oportunidades antes de morir como un patán.\r\n"
				+ "\r\n"
				+ "Por mucho que te frustres, patalees y te empeñes en creerlo, no hay batallas imposibles ni callejones sin salida. Siempre hay una manera de\r\n"
				+ "superar el reto, lo que te llevará al siguiente capítulo. Dependerá únicamente de ti y tu interés encontrar la manera de continuar o abandonar\r\n"
				+ "la lucha como un cobarde.\r\n\n"
				+ "¿Sigues ahí? Fantástico, eso significa que eres un valiente que no teme enfrentarse a lo desconocido. ¿Empezamos?");
		
		
		System.out.println("1. Ufff... esto me está dando demasiada pereza. Lo dejo para otro día.\r\n"
				+ "2. Estoy preparado para comenzar el reto.");
		
		System.out.print("Eleccion: ");
		String numQSM=sc.next();
		
		numQSM=pedirModo(numQSM);
		
		System.out.println("Has elegido el numero: " +numQSM);
		
		if(numQSM.equals("1")) {
			hastaluego();
		}else if(numQSM.equals("2")) {
			capitulo(1);
		}		
	}
	
	/**
	 * Funcion que muestra por pantalla informacion, se debe de presionar enter para poder llegar a "fin"
	 */
	static void hastaluego() {
		
		System.out.println();
		
		System.out.println("HASTA LUEGO...");
		
		System.out.println("Enhorabuena por tu sinceridad. Parece que este reto no es para ti y el tiempo vale demasiado como para perderlo.\r\n\n"
				+ "Si cambias de idea aquí estaré esperándote para comenzar la aventura.");
		
		System.out.println("(Tecla Enter para continuar)");
		enter();
		
		fin();
	}
	
	/**
	 * Funcion que muestra por pantalla informacion, dependiendo de el numero que ingresa el usuario (comprobando que este sea correcto) llevara a "reto1" si elije 1 , o "reto2" si elije 2
	 */
	static void capitulo1() {
		
		System.out.println();
		
		System.out.println("CAPITULO 1: EL PAN DE CADA DIA");
		
		System.out.println("Un día más... mejor dicho, una noche más, te diriges conduciendo al trabajo. Ensimismado en tus pensamientos te detienes en un semáforo en\r\n"
				+ "rojo en medio de una calle vacía, cuando algo extraño llama tu atención. A unos pocos metros, dos individuos persiguen a otro que huye\r\n"
				+ "despavorido.\r\n\n"
				+ "- Como lo pillen lo matan – piensas en voz alta.\r\n\n"
				+ "El claxon del coche que se sitúa justo detrás de ti te despierta. El semáforo ha cambiado a verde. Te apresuras a arrancar mientras piensas en la\r\n"
				+ "escena que acabas de presenciar.\r\n\n"
				+ "Finalmente, decides que no es asunto tuyo; además, ¿Qué puedes hacer tu? ¿Llamar a la policía? Mientras sigues al volante te imaginas la\r\n"
				+ "conversación...\r\n"
				+ "- Policía, ¿qué le ocurre?\r\n"
				+ "- Buenas noches, acabo de ver a dos personas persiguiendo a un hombre con extrañas intenciones.\r\n"
				+ "- No me diga... ¿No le parece que podrían estar haciendo footing, jugando a pillar o quizá perdían el autobús? ¿A caso llevaban un arma?\r\n"
				+ "- No, no, tiene usted razón, lo siento.\r\n"
				+ "- Lo siento... la policía no está para perder el tiempo atendiendo llamadas absurdas. Dígame su nombre y su DNI para apuntarle en la\r\n"
				+ "lista de “personas que llaman por estupideces”.\r\n\n"
				+ "Continúas conduciendo camino a tu “penitencia personal”, ese trabajo que te da de comer, pero tanto odias... ¿Por qué decidirías dejar de\r\n"
				+ "estudiar cuando eras un adolescente? Avanzas por las calles completamente despobladas de las afueras de la ciudad, pero no puedes quitarte\r\n"
				+ "de la cabeza la persecución; algo te hace pensar que ese hombre podría estar en peligro... En fin, olvidemos el resto del camino, ¿te parece?\r\n\n"
				+ "Por fin llegas al parking de la fábrica en la que trabajas, aparcas y detienes tu vehículo... antes de bajarte del coche debes tomar una decisión:");
		
		System.out.println("1. Llamar a la policía y explicar la escena que has presenciado.\r\n"
				+ "2. Olvidar lo sucedido y dirigirte al vestuario.");
		
		System.out.print("Eleccion: ");
		String numC1=sc.next();
		
		numC1=pedirModo(numC1);
		
		System.out.println("Has elegido el numero: " +numC1);
		
		if(numC1.equals("1")) {
			reto(1);
		}else if(numC1.equals("2")) {
			reto(2);
		}
	}
	
	/**
	 * Funcion que muestra informacion del reto 1 , el usuario ingresara un numero y se comprobara si es igual que el resutado calculado internamente
	 * si es igual , el programa seguira ( si el modo elegido es 2 (competitivo) se sumaran los puntos respectivos, y se seguira el flujo del programa
	 * si el usuario a fallado, se le dara tantas oportundiad como vidas se tenga, si se queda sin vidas, sera dirigido a "fin"
	 */
	static void reto1 () {
		
		System.out.println();
		
		System.out.println("RETO 1");
		
		System.out.println("La escena que has presenciado te ha inquietado demasiado como para dejarla pasar. Puede que piensen que eres un alarmista, pero no te\r\n"
				+ "importa, prefieres entrar a trabajar con la conciencia tranquila.\r\n\n"
				+ "Sacas tu teléfono de la mochila e introduces el código de desbloqueo, una, dos, tres veces...\r\n"
				+ "“Teléfono bloqueado, introduzca el código de verificación segura para desbloquear su terminal o póngase en contacto con su compañía”,\r\n"
				+ "reza la pantalla del aparato.\r\n\n"
				+ "Maldita sea, has vuelto a olvidar el código de desbloqueo de tu teléfono... ¿Cómo puedes ser tan inútil?\r\n\n"
				+ "Afortunadamente en la guantera del coche guardas un papel para salir de estas situaciones, bastante habituales en tú, a tú juicio, desdichada\r\n"
				+ "vida.\r\n\n"
				+ "Debes apresurarte en desbloquear el teléfono o llegaras tarde a trabajar y tendrás que vértelas con Ernesto, el “amable” encargado del turno\r\n"
				+ "de noche.\r\n\n"
				+ "En el papel de la guantera encuentras las siguientes instrucciones:\r\n\n"
				+ "Para desbloquear tu teléfono calcula la diferencia entre el mayor y menor de los 8 números que se muestran en la pantalla del\r\n"
				+ "teléfono, multiplícalo por la cantidad de números primos que se presentan en la pantalla y sumarle la media aritmética de todos los\r\n"
				+ "números omitiendo la parte decimal.\n");
		
		int longuitud=8;
		int min=10;
		int max=99;
		int array[]=numaleatorios(longuitud, min, max); // se calcula el array pasando los parametros indicados y con el que se calculara la solucion
		boolean acertado=false;
		
		System.out.println("Al revisar la pantalla de tu telefono encuentras "+ Arrays.toString(array));
		
		int resultado=reto1(array);   					//calculo la solucion para poder validar si la respuesta del usuario es correcta
		
		System.out.println("Resultado: "+resultado);

		while (vidas>0 && !acertado) {
			System.out.print("Respuesta: ");
			int numR1 = sc.nextInt();
		    acertado = resolverRetoInt(numR1, resultado);
		}

		if (vidas==0) {									//si se agotan las vidas se dirige al usuario ira a "hasmuerto", si no, ira a "capitulo2"
		    hasmuerto();
		} else {
			capitulo(2);
		}	
	}
	
	/**
	 * Funcion que muestra informacion del reto 2, el usuario ingresara un numero y se comprobara si es igual que el resutado calculado internamente
	 * si es igual , el programa seguira ( si el modo elegido es 2 (competitivo) se sumaran los puntos respectivos, y se seguira el flujo del programa
	 * si el usuario ha fallado, se le dara tantas oportunidades como vidas se tenga, si se queda sin vidas, sera dirigido a "hasmuerto"
	 */
	static void reto2(){
		
		System.out.println();
		
		System.out.println("RETO 2");
		
		System.out.println("Convencido de que te has montado un peliculón, como esos que te gusta ver los viernes por la noche en la televisión local, decides olvidar los\r\n"
				+ "acontecimientos presenciados. Sales del coche y avanzas a paso ligero hacia la puerta del vestuario...\r\n\n"
				+ "Al llegar te sorprende que la puerta este cerrada, nunca lo está... Indignado lees el cartel que se encuentra pegado junto al picaporte.\r\n\n"
				+ "“En caso de que la puerta este cerrada, introduce el código de apertura en el teclado situado a tu derecha”\r\n"
				+ "- ¿El código de apertura? ¿Qué código es ese? – maldices frente a la puerta\r\n"
				+ "Haces memoria y te acuerdas de ese sobre que cada 3 meses introducen en tu taquilla bajo el lema “Abrir solo en caso de puerta cerrada”.\r\n\n"
				+ "Rebuscas en tu mochila, no estas convencido de que has hecho con el maldito sobre, pero finalmente lo encuentras arrugado y algo sucio entre\r\n"
				+ "tu ropa. Lo abres con cuidado y comienzas a leer:\r\n\n"
				+ "Para abrir la puerta de vestuarios debes observar la secuencia de números situados en el marco de la puerta, separar los dígitos en\r\n"
				+ "posiciones pares e impares, sumar los dígitos de las posiciones pares y multiplicar los dígitos de las posiciones impares. El código es la\r\n"
				+ "suma de los pares multiplicado por diez menos el resto de dividir el producto de los impares entre 20.\n");
		
		
		int longuitud=10;
		int min=5;
		int max=20;
		int array[]=numaleatorios(longuitud, min, max);
		boolean acertado=false;
		
		System.out.println("Observas el marco de la puerta y, en su parte superior, encuentras los 10 siguientes números:"+ Arrays.toString(array));
		
		int resultado=reto2(array);
		
		System.out.println("Resultado: "+resultado);
		
		vidas=vidasjugables;

		while (vidas> 0 && !acertado) {
		    System.out.print("Respuesta: ");
		    int numR2=sc.nextInt(); 
		    acertado=resolverRetoInt(numR2, resultado);
		}

		if (vidas==0) {
		    hasmuerto();
		} else {
			capitulo(3);
		}
	}
	
	/**
	 * Funcion que muestra por pantalla informacion, dependiendo de el numero que ingresa el usuario (comprobando que este sea correcto) llevara a "reto3" si elije 1 ,o "reto2" si elije 2
	 */
	static void capitulo2() {
		
		System.out.println();
		
		System.out.println("CAPITULO 2: LA LLAMADA");
		
		System.out.println("Tu esfuerzo ha tenido recompensa, has conseguido desbloquear tu móvil y ya puedes llamar a la policía. El tiempo para fichar se te está echando encima, dudas, pero\r\n"
				+ "finalmente marcas el teléfono de emergencias y pulsas el botón de llamada.\r\n"
				+ "- Sera una llamada rápida – dices mientras esperas respuesta al otro lado del teléfono.\r\n"
				+ "Tras unos segundos de espera recibes respuesta:\r\n"
				+ "- Buenas noches, policía, ¿le puedo ayudar en algo?\r\n"
				+ "- Buenas noches, quería reportar una persecución en la Avenida El Correcaminos\r\n"
				+ "- ¿Podría darme más detalles? – replica la agente al otro lado de la línea\r\n"
				+ "- ...\r\n"
				+ "Mientras le explicas todos los detalles que recuerdas a la amable agente, el ruido de la comisaria va en aumento... voces, teclas, gritos, carreras y sirenas se convierten\r\n"
				+ "en la banda sonora de la conversación... cada vez se hace más difícil escuchar las preguntas que te hace.\r\n"
				+ "- No sabía que se lo pasaban tan bien en la comisaria por la noche – comentas jocoso.\r\n"
				+ "La agente ni se inmuta ante tal comentario y continúa tecleando tu declaración. Finalmente, después de una larga lista de preguntas, se despide de ti apresurada, pero\r\n"
				+ "sin perder la amabilidad\r\n"
				+ "- Muchas gracias por la información, a continuación, un compañero le solicitara sus datos personales para tramitar la denuncia, no cuelgue.\r\n"
				+ "- Vale, muchas gracias, tenga una buena noche.\r\n"
				+ "- Igualmente\r\n"
				+ "Tras la breve despedida, empiezas a escuchar el tono de espera al otro lado de la línea.\r\n\n"
				+ "De repente recuerdas que tienes prisa, tu hora de entrar al trabajo tiene que estar próxima, si no ha pasado ya... Miras el reloj, faltan tres minutos para las 23:00, tu hora\r\n"
				+ "de fichar, si te apresuras aun puedes llegar a tiempo y ahorrarte la bronca de Ernesto y las explicaciones pertinentes.\r\n\n"
				+ "No tienes claro que hacer, al otro lado de la línea no aparece nadie, debes tomar una decisión.");
		
		System.out.println("1. Esperar, ya pensaras que excusa le pones a Ernesto. Además, la empresa te debe horas.\r\n"
				+ "2. Has llegado demasiado lejos, la policía tienes cosas mejores que hacer. Te disculpas, por si hay alguien escuchando, y cuelgas");
		
		System.out.print("Eleccion: ");
		String numC2=sc.next();
		
		numC2=pedirModo(numC2);
		
		System.out.println("Has elegido el numero: " +numC2);
		
		if(numC2.equals("1")) {
			reto(3);
		}else if(numC2.equals("2")) {
			reto(2);
		}	
	}
	
	/**
	 * Funcion que muestra informacion del reto 3 , el usuario ingresara un numero y se comprobara si es igual que el resutado calculado internamente
	 * si es igual , el programa seguira ( si el modo elegido es 2 (competitivo) se sumaran los puntos respectivos, y se seguira el flujo del programa
	 * si el usuario ha fallado, se le dara tantas oportundiad como vidas se tenga, si se queda sin vidas, sera dirigido a "hasmuerto"
	 */
	static void reto3() {
		
		System.out.println();
		
		System.out.println("RETO 3");
		
		System.out.println("Al cabo de unos pocos minutos la voz grave de un hombre te sobresalta desde el otro lado del auricular:\r\n"
				+ "- Buenas noches caballero, ¿sigue usted ahí?\r\n"
				+ "- Si, si, aquí estoy – contestas medio infartado\r\n"
				+ "- Vale, perfecto. A continuación le voy a solicitar sus datos personales; por favor, conteste con precisión y sinceridad. ¿Entendido?\r\n"
				+ "- Si, lo entiendo.\r\n"
				+ "- ...\r\n"
				+ "- Muchas gracias por su colaboración, antes de que se corte la llamada debe resolver una pequeña prueba que nos permita asegurarnos\r\n"
				+ "de que es usted una persona. Que tenga una buena noche\r\n"
				+ "Antes de que puedas replicar oyes como la voz grave desaparece de la línea, vuelves a estar solo al teléfono.\r\n\n"
				+ "Pasan 15 minutos de tu hora de entrada, cada vez estas más seguro de que no ha sido una buena idea contactar con la policía, y encima ahora\r\n"
				+ "tienes que ponerte con jueguecitos para comprobar si eres una persona... ¿qué vas a ser? ¿una merluza parlante? En fin... te dispones a\r\n"
				+ "resolver la prueba cuanto antes para acabar, de una vez por todas, con la llamada.\r\n\n"
				+ "Debes determinar de los números que aparecen en pantalla cuantos son divisibles por su posición en la secuencia y multiplicar ese\r\n"
				+ "resultado por el número de Fibonacci correspondiente a la cantidad de números de una cifra que existan en la secuencia.\n");

		int longuitud=7;
		int min=1;
		int max=100;
		int array[]=numaleatorios(longuitud, min, max);
		boolean acertado=false;
		
		System.out.println("Observas la pantalla de tu teléfono en la que se muestra la siguiente secuencia: "+Arrays.toString(array));
		
		int resultado=reto3(array);
		
		System.out.println("Resultado: "+resultado);
		
		vidas=vidasjugables;

		while (vidas>0 && !acertado) {
		    System.out.print("Respuesta: ");
		    int numR3 = sc.nextInt(); 
		    acertado = resolverRetoInt(numR3, resultado);
		}

		if (vidas==0) {
		    hasmuerto();
		} else {
			if (modoJuego==2) {			//al ser un reto que al superar, mas adelante no se puede morir por no tener que resolver otro reto, por lo que se enteinde que si se resuelve este reto
										// no se va a morir antes de llegar a fin y por ello sumamos el bonus del 100 puntos
			    puntos=bonus();
			}
			capitulo(4);
		}
	}
	
	/**
	 * Funcion que muestra por pantalla informacion, el usuario pulsara enter para acabar la historia
	 */
	static void capitulo4(){
		
		System.out.println();
		
		System.out.println("CAPITULO 4: JUSTO A TIEMPO");
		
		System.out.println("Por fin logras finalizar la llamada demostrando ser una persona y no un pescado con neuronas entrenadas por IA. Satisfecho, te dispones a salir\r\n"
				+ "del coche pensado en que le contaras a Ernesto para justificar tu retraso; pero antes de que puedas poner un pie fuera del vehículo empiezas a\r\n"
				+ "oír sirenas y luces a tu alrededor, pronto te das cuenta de que la policía está rodeando la fábrica.\r\n\n"
				+ "Confuso intentas acercarte a un agente para preguntarle qué está pasando.\r\n"
				+ "- Señor agente, ¿Qué sucede?\r\n"
				+ "- No haga preguntas y aléjese fuera del perímetro - te responde el agente mientras te empuja.\r\n"
				+ "- Pero ese es mi coche!! Yo trabajo aquí!!\r\n"
				+ "- No le he preguntado, haga lo que le he dicho si no quiere tener problemas.\r\n"
				+ "Contrariado decides hacer caso al agente y alejarte. Justo a tiempo! Los GEOS acaban de llegar y se disponen a entrar a la fábrica haciendo uso\r\n"
				+ "de la fuerza.\r\n\n"
				+ "Varias llamadas han alertado de un posible secuestro, parece que una banda criminal tiene a varias personas retenidas en el interior de la nave.\r\n"
				+ "...\r\n"
				+ "Al cabo de unos minutos, que parecen días, ves salir a un par de hombres esposados; no puedes garantizarlo, pero su complexión te resulta\r\n"
				+ "similar a la de los individuos que viste en la persecución. Instantes después aparece Ernesto acompañado por varios sanitarios y un agente,\r\n"
				+ "puedes apreciar varias heridas en su rostro, pero abandona la nave por su propio pie. Te acercas y escuchas su declaración... dos hombres le\r\n"
				+ "persiguieron cuando iba andando camino al trabajo y... el resto es historia.\r\n\n"
				+ "Tu llamada, junto con la de otros ciudadanos anónimos, ha salvado a Ernesto y ha ayudado a desarticular una peligrosa organización criminal... y\r\n"
				+ "es que la noche de hoy ha sido muchas cosas, pero sin duda, no ha sido “una noche cualquiera”.");
		
		System.out.println("(Tecla Enter para continuar)");
		enter();
		
		fin();
	}
	
	/**
	 * Funcion que muestra por pantalla informacion, dependiendo de el numero que ingresa el usuario (comprobando que este sea correcto) llevara a "reto4" si elije 1 , o "reto5" si elije 2
	 */
	static void capitulo3() {
		
		System.out.println();
		
		System.out.println("CAPITULO 3: ECOOO");
		
		System.out.println("Código correcto! Abres la puerta lentamente... al otro lado todo esta inusualmente oscuro, esto empieza a ser demasiado raro.\r\n"
				+ "- ¿Hola? – Dices susurrando.\r\n"
				+ "- ¿Hola? – Repites con un poco más de intensidad.\r\n"
				+ "Ambas preguntas reciben la misma respuesta, ninguna; tan solo el ligero eco que caracteriza al sórdido y desangelado vestuario sin reformar\r\n"
				+ "desde que abrió la fábrica, hace más de 50 años.\r\n\n"
				+ "Empiezas a sentirte inquieto, no sabes que hacer, tienes que tomar una decisión, quizá ha llegado el momento de dejar de hacerte el valiente\r\n"
				+ "(de valientes está lleno el cementerio) y pedir ayuda. ¿Qué haces?");
		
		System.out.println("1. Entrar, ¿qué puede pasar? ¿Qué te coma el coco? Si esto es una broma, ya te esta cansando.\r\n"
				+ "2. Ir a la puerta principal a avisar al vigilante del turno.");
		
		System.out.print("Eleccion: ");
		String numC3=sc.next();
		
		numC3=pedirModo(numC3);
		
		System.out.println("Has elegido el numero: " +numC3);
		
		if(numC3.equals("1")) {
			reto(4);
		}else if(numC3.equals("2")) {
			reto(5);
		}
	}
	
	/**
	 * Funcion que muestra informacion del reto 4 , el usuario ingresara un numero y se comprobara si es igual que el resutado calculado internamente
	 * si es igual , el programa seguira , en este caso sera, "hasmuerto",( si el modo elegido es 2 (competitivo) se sumaran los puntos respectivos, y se seguira el flujo del programa
	 * si el usuario ha fallado, se le dara tantas oportundiad como vidas se tenga, si se queda sin vidas, sera dirigido a "hasmuerto"
	 */
	static void reto4 () {
		
		System.out.println();
		
		System.out.println("RETO 4");
		
		System.out.println("Cruzas el quicio de la puerta, llegas al interruptor de la luz y lo pulsas insistentemente... maldita sea, no hay luz, una vez más han saltado los\r\n"
				+ "plomos.\r\n\n"
				+ "Te dispones a atravesar el vestuario en busca del cuadro de luces, subirás los plomos y todo solucionado, cuando de repente la puerta de\r\n"
				+ "entrada se cierra de golpe... Intentas convencerte de que habrá sido una corriente, allí no se escucha nada, seguro que estas tu solo.\r\n\n"
				+ "Continúas avanzando hacia la caja de luces mientras tropiezas con varios zapatos que se encuentran tirados por el suelo.\r\n"
				+ "- Maldito desorden!! - Espetas. Si por ti fuera sancionarías ese comportamiento (bueno, ese y todos, teniendo en cuenta tu\r\n"
				+ "animadversión hacia el resto de los seres humanos).\r\n"
				+ "Afortunadamente el vestuario es un cuartucho pequeño, por lo que pronto logras llegar a la pared en la que se encuentra tu objetivo.\r\n\n"
				+ "Para subir los plomos debes abrir el precinto de la caja de luces. Jacinto, el electricista, es muy cuidadoso en su trabajo, por lo que no será una\r\n"
				+ "tarea fácil.\r\n\n"
				+ "Para abrir la caja de luces debes calcular la mediana de todos los números que se encuentran en el precinto, conocer los valores que\r\n"
				+ "se encuentran por encima de la mediana y, de estos, sumar solo los que sean números compuestos.\n");
		
		int longuitud=7;
		int min=1;
		int max=100;
		int array[]=numaleatorios(longuitud, min, max);
		boolean acertado=false;
		
		System.out.println("Revisas el precinto, la tenue luz que entra por la ventana te permite identificar malamente los siguientes números: "+ Arrays.toString(array));
		
		int resultado=reto4(array);
		
		System.out.println("Resultado: "+resultado);
		
		vidas=vidasjugables;

		while (vidas>0 && !acertado) {
		    System.out.print("Respuesta: ");
		    int numR4 = sc.nextInt(); 
		    acertado = resolverRetoInt(numR4, resultado);
		}

		if (vidas==0) {
		    hasmuerto();
		} else {
		    hasmuerto();
		}
	}
	
	/**
	 * Funcion que muestra informacion del reto 5 , el usuario ingresara un numero y se comprobara si es igual que el resutado calculado internamente
	 * si es igual , el programa seguira ( si el modo elegido es 2 (competitivo) se sumaran los puntos respectivos, y se seguira el flujo del programa
	 * si el usuario ha fallado, se le dara tantas oportundiad como vidas se tenga, si se queda sin vidas, sera dirigido a "hasmuerto"
	 */
	static void reto5() {
		
		System.out.println();
		
		System.out.println("RETO 5");
		
		System.out.println("Dejas la puerta del vestuario abierta y te dispones a rodear la fábrica caminando hasta la entrada principal. Una llovizna empieza a mojar el\r\n"
				+ "suelo.\r\n"
				+ "- Maldita sea, he dejado el abrigo en el coche – Dices mientras avanzas resguardándote bajo los salientes del tejado de chapa.\r\n"
				+ "Al llegar a la entrada principal compruebas que no hay nadie... ¿Dónde está todo el mundo?\r\n"
				+ "- ¿Hola?, ¿Hay alguien? – No recibes respuesta\r\n"
				+ "Confuso, esperas unos segundos, de repente escuchas unas pisadas a lo lejos. Te acercas a la puerta de entrada a la nave de montaje, todo esta\r\n"
				+ "oscuro y cerrado... todo es demasiado extraño...\r\n\n"
				+ "Tras unos segundos para asimilar lo sucedido decides acercarte a la centralita que hay en la recepción y llamar a la oficina de seguridad de la\r\n"
				+ "empresa a ver si ellos pueden ayudarte.\r\n\n"
				+ "Para hacer esta llamada necesitas conocer la extensión adecuada. Recuerdas que en la formación que te dan cada año (y en la que no haces\r\n"
				+ "demasiado caso) que para conocer la extensión de seguridad basta con mirar el panel numérico ubicado bajo la mesa e interpretar la matriz\r\n"
				+ "como binario por filas, siendo cada fila un digito de los que conforman la extensión (convertir a decimal).\n");
		
		
		int longuitudf=3;
		int longuitudc=3;
		int min=0;
		int max=1;
		int array[][]=numaleatorios(longuitudf,longuitudc, min, max);  //aqui se utiliza una funcion distina a los demas reto, al ser un array bidimensional
		boolean acertado=false;
		
		
		System.out.println("Miras el panel, la tensión empieza a pasarte factura y ves bastante borroso, pero consigues diferenciar la siguiente estructura:");
		
		//Utilizo el for para mostrarlo en vez de todo seguido, en 3 lineas
		for (int i = 0; i < array.length; i++) {
		    System.out.println(Arrays.toString(array[i]));
		}
		
		String resultado=reto5(array);		//Utilizo String para que los numeros del resultado aparezcan concatenados y no uno por uno
		
		System.out.println("Resultado: "+resultado);
		
		vidas=vidasjugables;								
		
		while (vidas>0 && !acertado) {
		    System.out.print("Respuesta: ");
		    String numR5= sc.next();	//Utilizo un string para poder comprobarlo con la solucion
		    acertado = resolverRetoString(numR5, resultado);
		}

		if (!acertado) {
		    hasmuerto();
		} else {
			if (modoJuego==2) {			//al ser un reto que al superar, mas adelante no se puede morir por no tener que resolver otro reto, por lo que se enteinde que si se resuelve este reto
										// no se va a morir antes de llegar a fin y por ello sumamos el bonus del 100 puntos
			    puntos=bonus();
			}
			capitulo(5);
		}
	}	
	
	/**
	 * Funcion que muestra por pantalla informacion, el usuario pulsara enter para acabar la historia
	 */
	static void capitulo5() {
		
		System.out.println();
		
		System.out.println("CAPITULO 5: DEMASIADO TARDE");
		
		System.out.println("Introduces la extensión correcta en el teléfono y pronto una amable chica responde al otro lado.\r\n"
				+ "- Buenas noches, “Seguridad Aquí no Pasa Nada”, ¿puedo ayudarle?\r\n"
				+ "Esta fue la única frase que pudiste oír antes de que dos disparos en el interior de la nave te hicieran huir hacia el parking. En ese momento poco te importaba lo\r\n"
				+ "que estuviera pasando, solo querías salir de allí y salvar tu pellejo.\r\n\n"
				+ "Nada más llegar junto a tu coche, dispuesto a emprender la huida presa del pánico, empiezas a oír sirenas y ver luces a tu alrededor, pronto te das cuenta de que\r\n"
				+ "la policía está rodeando la fábrica. Temblando intentas acercarte a un agente para preguntarle que está sucediendo.\r\n"
				+ "- Señor agente, ¿Qué sucede?\r\n"
				+ "- No haga preguntas y aléjese fuera del perímetro- te responde el agente mientras te empuja.\r\n"
				+ "- Pero ese es mi coche!! Yo trabajo aquí!!\r\n"
				+ "- No le he preguntado, haga lo que le he dicho si no quiere tener problemas.\r\n"
				+ "Contrariado decides hacer caso al agente y alejarte, justo a tiempo, los GEOS acaban de llegar y se disponen a entrar a la fábrica haciendo uso de la fuerza.\r\n"
				+ "Varias llamadas han alertado de un posible secuestro, parece que una banda criminal tiene a varias personas retenidas en el interior de la nave.\r\n"
				+ "...\r\n"
				+ "Al cabo de unos minutos, que parecen días, ves salir a un par de hombres esposados, no puedes garantizarlo, pero su complexión te resulta similar a la de los\r\n"
				+ "individuos que viste en la persecución.. Pasa el tiempo, nadie más abandona la fábrica, finalmente un hombre identificado con un chaleco con la inscripción\r\n"
				+ "“Medico Forense” se dirige a un policía que se encuentra a escasos metros de ti.\r\n"
				+ "- Ha habido una víctima mortal, ha recibido dos disparos, no hemos podido hacer nada por él. En su tarjeta de empleado estaba identificado como\r\n"
				+ "Ernesto, estamos intentando contactar con su familia.\r\n"
				+ "Tu despreocupación cauta te ha permitido salvar la vida, pero no la de Ernesto, que tras ser atrapado en la persecución ha muerto a manos de unos criminales...\r\n"
				+ "no te puedes quitar de la cabeza la imagen de la persecución, y creo que tardaras un tiempo en recuperarte de la noche que has vivido... y es que la noche de hoy\r\n"
				+ "ha sido muchas cosas, pero sin duda, no ha sido “una noche cualquiera”.");
		
		System.out.println("(Tecla Enter para continuar)");
		enter();
		
		fin();
	}	
	
	/**
	 * Funcion que muestra por pantalla informacion, el usuario pulsara enter para acabar la historia
	 */
	static void hasmuerto () {		
		
		System.out.println();
		
		System.out.println("HAS MUERTO");
		
		System.out.println("Chaval, tu osadía o falta de sentido común tienen un precio y pronto vas a descubrirlo. Mientras intentabas tomar una decisión correcta, que\r\n"
				+ "te cuesta, y hacías sumas con los dedos (usar la calculadora del móvil es para premios nobel), un nuevo virus ha llegado a nuestro país y tú vas\r\n"
				+ "a ser su primera víctima, por espabilado.\r\n"
				+ "¿Quieres un poco de tiempo para redactar tu epitafio o prefieres una muerte rápida e indolora?\r\n"
				+ "...\r\n"
				+ "Como lo de acertar en tus decisiones hemos visto que no se te da muy bien vamos a acelerar el proceso, que no tengo todo el día... Descansa,\r\n"
				+ "que te hace falta, nos vemos mañana, o mejor pasado.\r\n"
				+ "\r\n"
				+ "=== HAS MUERTO ===");
		
		System.out.println("(Tecla Enter para continuar)");
		enter();
		
		fin();
	}
	
	/**
	 * Funcion que muestra por pantalla informacion, se mostrara tambien si el modo elejdo es el 2 (competicion) los puntos ganados en la historia
	 */
	static void fin () {
		
		System.out.println("FIN");
		
		System.out.println("Este es el final de nuestra aventura...\r\n\n"
				+ "No sé si has llegado hasta aquí vivo o muerto. En cualquier caso, gracias por jugar; y recuerda, esta aventura presenta múltiples caminos, así\r\n"
				+ "que si te ha gustado no dudes en volver a adentrarte en ella y explorar nuevas decisiones.\r\n\n"
				+ "Que tengas un feliz día y cuidado... cualquier noche puede convertirse en “una noche cualquiera”.\r\n\n"
				+ "FIN.\n");
		
		
		  if (modoJuego==2) {
		        System.out.println("PUNTUACIÓN FINAL: " + puntos + " puntos");
		    }
		System.out.println();
	}
	
	/**
	 * Funcion para validar que el numero elegido por el usuario sea 1 o 2
	 * @param num , numero que se validara 
	 * @return, se retorna un true si el numero es valido, o false si no es valido
	 */
	static boolean comprobacion(String num) {
		
		boolean valido=false;
		
		if(!num.equals("1") && !num.equals("2")) {
			valido=false;
		}else {
			valido=true;
		}
		
		return(valido);
	}
	
	/**
	 * Funcion para pedir hasta que valido el numero introdicudo por el usuario
	 * @param num, numero que se comprueba si es correcto o no
	 * @return, se devuelve el numero valido 
	 */
	static String pedirModo(String num) {

	    while (!comprobacion(num)) {				// se llamara a "comprobacion" para verificar si el numero es valido
	        System.out.println("Ingresa un número correcto (1 o 2)");
	        System.out.print("Eleccion: ");
	        num= sc.next();
	    }

	    return (num);
	}
	
	/**
	 * Funcion para poder hacer que al pulsar el usuario "enter" la historia continue
	 */
	static void enter () {
		sc.nextLine();							// el primero es para limpiar cualquier salto de linea, pendiente en el buffer
		sc.nextLine();							// el segundo es para obligar al usuario ya con el buffer limpio a que pulse "enter" para avanzar en la historia
	}	
	
	/**
	 * Funcion para restar vidas si el usuario falla en resolver un reto
	 * @param vidas, vidas que el usuario tiene
	 * @return, se retorna las vidas que el usuario tiene , menos una
	 */
	static int perdervidas(int vidas) {
		
		if (vidas>0) {
	        vidas--; 
	    }
		
		return(vidas);					
	}
	
	/**
	 * Funcion para generar un array con numeros aleatorios, con el numero minimo y maximo elegidos, ademas de la longuitud
	 * @param longuitud, numeros maximos en el array
	 * @param min, numero minimo posible en el array
	 * @param max, numero maximo posible en el array
	 * @return , se devuvele el array generado
	 */
	static int[] numaleatorios(int longuitud,int min, int max) {
		
		int reto[]= new int[longuitud];
		
		for(int i=0; i<reto.length;i++) {	
			int random=(int) (Math.random()*(max-min+1))+min;
			reto[i]=random;
		}
			
		return (reto);
	}
	
	/**
	 * Funcion para generar un array con numeros aleatorios, con el numero minimo y maximo elegidos, ademas de la longuitud elegida tanto de columnas como de filas
	 * @param longuitudF , numeros maximo en el array ( de filas)
	 * @param longuitudC, numeros maximo en el aray ( de columnas)
	 * @param min, numero minimo posible en el array
	 * @param max, numero maximo posible en el array
	 * @return, se devuvele el array generado
	 */
	static int[][] numaleatorios(int longuitudF, int longuitudC,int min, int max){
		
		int reto[][]= new int[longuitudF][longuitudC];
		for(int i=0; i<longuitudF;i++) {
			for(int j=0; j<longuitudC;j++) {
				int random=(int) (Math.random()*(max-min+1))+min;
				reto[i][j]=random;
			}
		}
		
		return (reto);
	}
	
	/**
	 * Funcion para calcular el resultado del reto 1
	 * @param reto, array para poder trabajar con el y calcular el resultado del reto 
	 * @return, se devuelve el resultado del reto (numero entero)
	 */
	static int reto1(int []reto) {

		int menor=0;
		int mayor=0;
		int resta=0;
		int contadorPrimo=0;
		int suma=0;
		int media=0;
		int resultado=0;
		
		//Calculo que numero es el mayor y cual es el menor , comparando cada numero con el primero numero del array(elemento)
		for(int i=0; i<reto.length;i++) {	
			if(i==0) {
				menor=reto[i];
				mayor=reto[i];
			}else if(reto[i]>mayor) {
				mayor=reto[i];
			}else if(reto[i]<menor) {
				menor=reto[i];
			}
			
			suma=suma+reto[i];
			
			if(primo(reto[i])) {
				contadorPrimo++;
			}
		}
		
		resta=mayor-menor;
		
		//Los trunco para quedarme con la parte entera solo
		media=(int)suma/reto.length;
		
		resultado=(resta*contadorPrimo)+media;
		
		return (resultado);
	}
	
	/**
	 * Funcion para calcular el resultado del reto 2
	 * @param reto, array para poder trabajar con el y calcular el resultado del reto 
	 * @return, se devuelve el resultado del reto (numero entero)
	 */
	static int reto2(int [] reto) {
		
		int posicion=1;
		int par=0;
		int impar=1;
		int multiplicacion=1;
		int division=0;
		int resultado=0;	
		
		//Recorro el array para calcular las posiciones pares y operarar con la variable "pares" para sumar los elemetnos de los posiciones pares, 
		// y si las posiciones son impares, multiplico los elemetntos de las posiciones impares
		for(int i=0; i<reto.length;i++) {	
				if(posicion%2==0) {
					par=par+reto[i];			//sumo en "pares" solo los elementos que san pares
				}else {
					impar=impar*reto[i];		//multiplico en impares solo los elementos que sean impares
				}
		posicion++;
		}
		
		multiplicacion=par*10;

		division=impar%20;
	
		resultado=multiplicacion-division;
		
		return (resultado);
	}
	
	/**
	 * Funcion para calcular el resultado del reto 3
	 * @param reto, array para poder trabajar con el y calcular el resultado del reto 
	 * @return, se devuelve el resultado del reto (numero entero)
	 */
	static int reto3 (int[] reto) {
		
		int contadorDivisible=0;
		int contadorCifra=0;
		int posicion=1;				//Variable para representar la posicion del numero (elemento) en el array, el primer indice, 0, se representara como 1
		int a=1;					//Variables para calcular Fibonacci
		int b=1;
		int fibonacci=0;
		int resultado=0;		
		
		//Recorro el array para calcular cuantos numeros son divisibles por su posicion
		for(int i=0; i<reto.length;i++) { 
			if( reto[i]%posicion==0) {
				contadorDivisible++;
			}
			if (reto[i] >= 0 && reto[i] <= 9) {
			    contadorCifra++;
			}
			
			posicion++;
		}		
		
		//Calculo con el numero de numeros de una cfra,el numero correspodiente en la secuencia de fibonnaci 
		if(contadorCifra == 0) {
		    fibonacci = 1;
		} else if(contadorCifra == 1) {
		    fibonacci = 1;
		}else {
			for(int i=2; i<=contadorCifra;i++){ 	//empezamos en 2 porque ya tenemos los dos primeros 1,1
				fibonacci=a+b;
				a=b;
				b=fibonacci;	
			}
		}
			
		resultado=contadorDivisible*fibonacci;
		
		return (resultado);
	}
	
	/**
	 * Funcion para calcular el resultado del reto 4
	 * @param reto, array para poder trabajar con el y calcular el resultado del reto 
	 * @return, se devuelve el resultado del reto (numero entero)
	 */
	static int reto4 (int[] reto ) {

		int mediana=0;
		int resultado=0;
		
		Arrays.sort(reto);					//ordeno el array para poder calcular la mediana
		
		mediana=reto[reto.length/2];		//calculo la mediana , siendo este el indice del medio del array
		
		//Recorro el array para sumar los numeros compuestos que sean mayores que el elemento del indice elegido como mediana
		for(int i=0; i<reto.length;i++) {	
			if(reto[i]>mediana && primo(reto[i])==false) {
				resultado=resultado+reto[i];
			}	
		}
		
		return (resultado);		
	}
	
	/**
	 *  Funcion para calcular el resultado del reto 4
	 * @param reto, array para poder trabajar con el y calcular el resultado del reto 
	 * @return, se devuelve el resultado del reto (cadena de 3 numeros concatenados)
	 */
	static String reto5 (int[][] reto) {
		
		int valor=0;
		String extension="";
		
		//Recorro el array para pasar cada fila de numeros binarios a un numero decimal
		for(int i=0; i<3;i++) {
			valor=0;
			for(int j=0; j<3;j++) {						
				valor=(2*valor)+reto[i][j]; 	//calculo el numero en decimal de los 3 numeros en binarios de cada fila
			}
			extension=extension+valor;			//concateno en la extension, el numero resultante en cada fila
		}
		
		return (extension);
	}	
	
	/**
	 * Funcion para calcular si un numero es primo o no
	 * @param numero, numero entero para comprobrar si es primo
	 * @return, se devuelve true si es primo, o false si no lo es
	 */
	static boolean primo(int numero) {
		
		boolean primo = true;
		
		for (int i=2; i<=numero; i++){    		
			primo= true;
			for (int j=2; j<=i/2; j++){			
				if (i%j==0) {
				 	primo=false;
				 }
			}			
		}	
		return(primo);	
	}
	
	/**
	 * Funcion para sumar puntos, si vidas ==2 (el usuario lo resolvio a la primer) se suma 100 puntos, si vida == 1 ( a la segunda vez) se suman 50 puntos, la suma se hace a los puntos anteriores que se tenga
	 * @param vidas , vidas que tiene el usario al resolver el reto ( 2 o 1)
	 * @return se devuelve los puntos total (ya obtenido mas los puntos nuevos)
	 */
	static int sumarPuntos(int vidas) {
		
		int suma1=100;
		int sum2=50;
		
	    if (vidas==2) {
	        puntos=puntos+suma1;
	    } else if (vidas==1) {
	        puntos=puntos+sum2;
	    }
	    
	    return (puntos);
	}
	
	/**
	 * Funcion para sumar el bonus correspondiente si se finaliza el juego sin morir
	 * @return, se devulve los puntos con la suma del bonus
	 */
	static int bonus() {
		
		int bonus=100;
		
	    puntos =puntos+bonus;
	    
	    return (puntos);
	}
	
	/**
	 * Funcion para validar si la respuesta del reto introducida por el usuario y su correccion son iguales (del reto 1 al 4)
	 * @param respuestaUsuario, numero que el usuario introduce como respuesta al reto
	 * @param resultadoCorrecto, numero que corresponde con la solucion del reto
	 * @return, se devuelve un verdadera si ambos son iguales, o falso si se falla el reto
	 */
	static boolean resolverRetoInt(int respuestaUsuario, int resultadoCorrecto) {
		
		boolean acertado=false;

	    if (respuestaUsuario==resultadoCorrecto) {
	        System.out.println("Correcto!");
	        if (modoJuego==2) {						
	            sumarPuntos(vidas);								//si el modo de juego es 2 , llamo a sumar puntos para poder ir sumando puntos en cada reto
	        }
	        acertado=true;
	    } else {
	        vidas=perdervidas(vidas);							// si pierdo un intento, llamo a perdervidas para que me reste una vida
	        if (vidas>0) {										//siempre que no me quedan 0 vidas, podre volver a intentar resolver el reto
	            System.out.println("Vuelve a intentarlo");
	        }
	        acertado=false;
	    }
	    
	    return(acertado);
	}
	
	/**
	 * Funcion para validar si la respuesta del reto introducida por el usuario y su correccion son iguales (para el reto 5)
	 * @param respuestaUsuario,  numero que el usuario introduce como respuesta al reto
	 * @param resultadoCorrecto, numero que corresponde con la solucion del reto
	 * @return, se devuelve un verdadera si ambos son iguales, o falso si se falla el reto
	 */
	static boolean resolverRetoString(String respuestaUsuario, String resultadoCorrecto) {
		
		boolean acertado=false;

	    if (respuestaUsuario.equals(resultadoCorrecto)) {
	        System.out.println("Correcto!");
	        if (modoJuego==2) {
	            sumarPuntos(vidas);
	        }
	        acertado=true;
	    } else {
	    	 vidas=perdervidas(vidas);
	        if (vidas>0) {
	            System.out.println("Vuelve a intentarlo");
	        }
	        acertado=false;
	    }
	    return(acertado);
	}
}
