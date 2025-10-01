package com.example.tarea2

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.tarea2.databinding.FragmentListaPersonajesBinding
import kotlin.math.abs

class ListaPersonajesFragment : Fragment() {

    private var _binding: FragmentListaPersonajesBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentListaPersonajesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // --- LÓGICA DE DETECCIÓN Y APLICACIÓN DE FONDO PRINCIPAL ---
        val isDark = ThemePreference.isDarkModeEnabled(requireContext())

        // Carga el fondo temático principal basado en la preferencia
        val fondoPrincipalName = if (isDark) "fondo" else "fondo_light"

        val fondoPrincipalId = resources.getIdentifier(
            fondoPrincipalName,
            "drawable",
            requireContext().packageName
        )
        if (fondoPrincipalId != 0) {
            binding.fragmentListaPersonajes.setBackgroundResource(fondoPrincipalId)
        }

        // --- LÓGICA DE TEMAS Y SWITCH---
        binding.themeSwitch.isChecked = isDark
        binding.themeSwitch.setOnCheckedChangeListener { _, isChecked ->
            // 1. Guardar la nueva preferencia de tema
            ThemePreference.setDarkModeEnabled(requireContext(), isChecked)
            // 2. Recrear la Activity para aplicar el nuevo tema inmediatamente
            requireActivity().recreate()
        }
        // ------------------------------------------

        // Prepara los datos de tus personajes
        val personajes = listOf(
            Personaje(
                "Jonathan Joestar",
                R.drawable.jonathan,
                "Durante su niñez, Jonathan era bastante orgulloso y travieso. A pesar de que ya que aspiraba a ser un \"verdadero caballero\", le faltaban modales y en su mayoría se comportaba como un niño normal, a pesar de su juventud solitaria. Sin embargo, su determinación inquebrantable era ya visible, cuando se levantaba ante el acoso de Dio y sus intentos por quebrarlo psicológicamente.\n" +
                        "\n" +
                        "Primero y ante todo, Jonathan se esfuerza por convertirse en un \"verdadero caballero\". Él lleva su apellido Joestar con orgullo, nunca traicionando el código de conducta que ha establecido para sí mismo y tratara cualquier otro ser humano con respeto a menos que demuestre ser maligno.\n" +
                        "\n" +
                        "Jonathan también posee una fuerza interna feroz y el impulso para enfrentar y superar los conflictos, que Dio llama como una \"fuerza explosiva\". Ese impulso, alimentado por su afecto a sus amigos y seres queridos, le permitió superar las situaciones más extremas, en particular la lograr salvar a su esposa Erina cuando su barco estuvo repleto de zombis y fue gravemente herido en la garganta. Jonathan lucha por lo que cree, y una vez que se ha comprometido con algo, que no dará marcha atrás hasta que se termine la tarea. Durante su viaje para encontrar una cura para la enfermedad de su padre, fue emboscado por una banda de matones inadaptados. Él no hizo más que apenas estremecerse mientras agarraba el cuchillo de uno de los asaltantes dentro de su mano, diciendo que tenía mucho más en juego en esta lucha que simplemente cuatro dedos.\n" +
                        "\n" +
                        "Amable, positivo, y, a veces ingenuo, Jonathan tiene una mentalidad donde trata de imaginar las consecuencias que sus acciones tendrían sobre otras personas, incluso si parecen ser enemigos. Él es gentil y simpático, sintiendo angustia incluso cuando desintegra a un policía zombificado. A pesar de su destreza en la lucha, nunca dañará gravemente a una persona sin una razón válida. Al final, incluso después de todo lo que ha hecho Dio, Jonathan aún lo considera su hermano, y derrama lágrimas por él, dedicándole incluso sus pensamientos finales antes de fallecer. Su naturaleza amable, así como su fortaleza mental y la capacidad de soportar el miedo y el dolor, es la razón principal por la que Speedwagon decide ayudarle en su viaje.\n" +
                        "\n" +
                        "Sin embargo, Jonathan puede sentir ira justificada ante la maldad de sus enemigos, y llevará a cabo la justicia al eliminarlos. Admitió que su razón principal para luchar contra Dio no estaba fuera de servicio para salvar al mundo, sino para vengar a sus seres queridos que Dio mató.\n" +
                        "\n" +
                        "Con su valor y espíritu, Jonathan estableció un legado como el primer JoJo de la serie.",
                Stand(
                    "Hamon",
                    R.drawable.hamon,
                    "Jonathan tiene un arsenal de técnicas de artes marciales antiguas, la mayoría heredados de Will A. Zeppeli y que involucran Hamon, a su disposición. Algunas son su creación original, cada una terminando con \"Overdrive\".",
                    mapOf("poder" to 1, "velocidad" to 1, "rango" to 1, "durabilidad" to 1, "precision" to 1, "potencial" to 1),
                    listOf("Zoom Punch", "Sendo Hamon Overdrive", "Scarlet Overdrive", "Overdrive Barrage", "Metal Silver Overdrive", "Underwater Turquoise Blue Overdrive", "Sunlight Yellow Overdrive")
                ),
                listOf(
                    R.drawable.carrusel_jonathan1,
                    R.drawable.carrusel_jonathan2,
                    R.drawable.carrusel_jonathan3,
                    R.drawable.carrusel_jonathan4,
                    R.drawable.carrusel_jonathan5
                )
            ),
            Personaje(
                "Joseph Joestar",
                R.drawable.joseph,
                "En Battle Tendency, Joseph es un joven impetuoso y confrontacional exaltado. Rápido en responder violentamente ante la más leve provocación, usó regularmente el Hamon para responder a aquellos que le agraviaron ya desde su juventud. No teniendo respeto por la autoridad excepto por la de su abuela Erina, y más tarde por Lisa Lisa, ha antagonizado con policías y mafiosos por igual. Además es un individuo mal hablado, y regularmente se burla provocando a sus enemigos, disfrutando agraviándolos. Se burló notablemente de Kars cuando lo lanzó al espacio, alegando haber planeado de nuevo todo desde el principio sólo para fastidiarlo.\n" +
                        "\n" +
                        "Es un hombre con un sentido del humor alegre y que prefiere tontear alrededor a tener cualquier responsabilidad. Por su propia admisión, sus oraciones más odiadas son \"trabajo duro\" y \"trabajar duro\", y todavía tuvo que ser empujado a entrenar su talento Hamon a pesar de enfrentarse a la muerte segura si no lo lograba y luchar contra Wamuu nuevamente. Tiene un lado bastante ridiculo, y pasa la mitad de sus peleas disfrutando de haber superado a su enemigo actual con esquemas increíblemente alocados, que toman a sus adversarios por sorpresa por lo absurdo que sus planes son a primera vista. Siendo un presumido, a Joseph le gusta ser el centro de atención y no podía soportar que su rival Caesar tuviera una técnica especial. Con su talento de prestidigitación, mezcla su naturaleza jactanciosa y su amor por las jugarretas en una herramienta peligrosa en la batalla.\n" +
                        "\n" +
                        "Al comienzo de su aventura, el único rasgo redentor de Joseph es su devoción a su familia y amigos. Se preocupa profundamente por su abuela Erina Joestar, y estuvo profundamente enojado cuando un gángster tuvo el valor de mencionar la muerte de Speedwagon antes de ella, lo que la alteró. También se preocupa por su \"tío Speedwagon\", que él considera como un padre y su desaparición le empujó a salir a buscarlo en México. También tiene un don para hacer amistad con la gente. A pesar de haber robado su billetera, rápidamente se hizo amigo de Smokey Brown y no podía tolerar la discriminación racial contra él. De la misma manera, se hizo amigo de Caesar Zeppeli y Lisa Lisa, aunque tuvieron comienzos difíciles. Incluso llegó a respetar al Hombre del Pilar llamado Wamuu, y le dio un último saludo a medida que expiraba.\n" +
                        "\n" +
                        "Durante el transcurso de esta Parte 2, aunque nunca perdió realmente su actitud general, se convirtió en un héroe fuerte y centrado. Concordando con su destitución de cualquier tipo de disciplina, Joseph cree que cualquier cosa es justa en una pelea, siempre y cuando uno no sea innecesariamente cruel. Esto resulta en que él sea un tramposo y una vez esto le ganó un regaño cuando trató de subir el Pilar de Escalada Infernal usando una cuerda en vez de usar el Hamon como se pretendía. Posee un peculiar sentido del honor, reconociendo los movimientos socavados de Esidisi como algo noble, ya que los hizo por sus camaradas Hombres del Pilar. Sin embargo, cuando Kars apuñaló a Lisa Lisa por la espalda, estuvo furioso ya que así manchó la memoria de su compañero Wamuu. En consecuencia se podría decir que valora mucho el compañerismo.\n" +
                        "\n" +
                        "Joseph es bastante flirteador. Regularmente comenta sobre la voluptuosidad de las mujeres y fue audaz en su coqueteo con la que sería años después su futura esposa Suzi Q. Su comportamiento antagónico hacia Caesar pudo haber sido por celos mayormente porque él podía seducir a las chicas tan fácilmente. No sabiendo que Lisa Lisa era su madre, disfrutó espiándola y cuando prácticamente se reveló como su madre, le preocupaba más su edad real.",
                Stand(
                    "Hermit Purple",
                    R.drawable.hermit_purple,
                    "Hermit Purple se manifiesta como múltiples enredaderas espinosas cubiertas de color púrpura que se generan a partir de las manos de Joseph. Estas enredaderas son lo suficientemente fuertes como para soportar su propio peso y el tiempo suficiente para atar a alguien completamente. También, la mayoría de veces, se ven envueltas de Hamon, lo cual le otorga una tonalidad de morado con dorado. Son algo translúcidas.\n" +
                            "\n" +
                            "Este Stand, al igual que la mayoría, no tiene personalidad.\n" +
                            "\n" +
                            "Representa a la carta del tarot 'El Ermitaño', que representa introspección, meditación en solitario, necesidad de auto-conocimiento, retiro del mundo para entender mejor lo aprendido y asimilarlo.",
                    mapOf("poder" to 2, "velocidad" to 3, "rango" to 2, "durabilidad" to 5, "precision" to 2, "potencial" to 1),
                    listOf("Adivinación", "Transmisión de Hamon")
                ),
                listOf(
                    R.drawable.carrusel_joseph1,
                    R.drawable.carrusel_joseph2,
                    R.drawable.carrusel_joseph3,
                    R.drawable.carrusel_joseph4,
                    R.drawable.carrusel_joseph5
                )
            ),
            Personaje(
                "Jotaro Kujo",
                R.drawable.jotaro,
                "Jotaro es introducido como un rebelde tosco buscapleitos, pero tiene un corazón gentil y es leal a aquellos que le agradan. Es muy perspicaz, inteligente y de ingenio rápido, manteniendo una actitud ligeramente neutral o indiferente perpetuamente serena.\n" +
                        "\n" +
                        "Su rasgo más notable es su naturaleza aparentemente distante. Es un individuo callado, a menudo satisfecho con expresarse en frases cortas. Araki ha explicado que cree que cualquier persona puede notar sus emociones con sólo mirarlo, y probablemente piensa que esforzarse de más en retratar cómo se siente sería una pérdida de tiempo, haciendo que los demás tiendan a percibirlo como insensible.[11]\n" +
                        "\n" +
                        "Jotaro es a la vez feroz y amable, demostrando estos rasgos en varias escenas: desde su pelea con N'Doul hasta el encuentro con Daniel y Telence D'Arby. Un claro ejemplo es la forma en que salvó a Noriaki Kakyoin en lugar de matarlo pura y simplemente (incluso poniendo su propia vida en riesgo sólo para salvar al joven de la esclavitud mortal de DIO). A pesar de no ser demasiado abierto a demostrarlo, ama a su madre Holy y respeta a su abuelo Joseph.\n" +
                        "\n" +
                        "El ímpetu de Jotaro para dirigirse a Egipto es la vida de Holy, siendo puesta en peligro por el Stand de DIO, y él montó en una rabia poco característica de sí mismo cuando el vampiro profanó el cadáver de su abuelo, antes de disculparse con el espíritu de Joseph (que previamente le había advertido a Jotaro de no sucumbir ante la ira). Durante su viaje a Egipto, fue congeniando con sus compañeros, y a través de varios gestos pequeños expresó su amistad hacia ellos, que culminó con un abrazo con Polnareff a punto de marcharse.\n" +
                        "\n" +
                        "Signos de él relajando su postura también se muestran de vez en cuando, como al sonreír (aunque no muy a menudo), como por ejemplo cuando el grupo se burlaba de ZZ y en un momento incluso se ríe junto Kakyoin y Polnareff al descubrir la debilidad del Stand Sun en el capitulo 167 (episodio 44). No tolera cuando alguien lastima a mujeres o niños en una pelea, incluso si son malvados, y será especialmente violento con el perpetrador, como se ve en contra de Steely Dan, a quien golpeó de la manera más severamente posible. Jotaro sigue siendo propenso a la violencia, y no duda de lastimar seriamente a sus enemigos, incluso si son mujeres.[12]\n" +
                        "\n" +
                        "Es un individuo muy calmado, capaz de mantener la compostura incluso en las situaciones más extremas. El mejor ejemplo de su sangre fría estaría en su enfrentamiento contra Daniel J. D'Arby, participando de un peligroso juego de póquer durante la cual engañó con éxito al experto jugador al doblegarlo, incluso si no sabía qué cartas tenía él mismo y apostado las almas de todos sus compañeros y aliados involucrados. Aún así, sigue siendo ligeramente ansioso cuando algo inesperado sucede, pero casi nunca llega tan lejos como para perder la calma.\n" +
                        "\n" +
                        "Por otra parte, es contundente y malhablado, no teniendo ningún problema en ser insolente hacia su madre o cualquier figura de autoridad. El adolescente favorece frases ingeniosas de una sola línea, a menudo ridiculizando a quien sea blanco de sus agudezas y ofreciendo razones absurdas para sus proezas, siendo más notable el derrotar a DIO porque lo hizo enojar. Ya sea que se tome en serio a sí mismo o sólo divirtiéndose al utilizar sus frases ingeniosas, es algo que queda sin respuesta definida.\n" +
                        "\n" +
                        "Está interesado en una amplia gama de temas, tales como el sumo o la serie de televisión Columbo, de la que afirma haber adquirido sus habilidades deductivas.[13] Varias de sus aficiones indican que tiene un lado intelectual, lo que provocaría que en el futuro se volviera en un biólogo marino.\n" +
                        "\n" +
                        "Jotaro se siente irritado por las numerosas chicas adoradoras que lo perseguían (tanto en su escuela y a lo largo de su viaje), a las que ignora o ahuyenta bruscamente, sobre todo cuando empiezan a quejarse o discutir. Sin embargo, dio a entender que tiene un punto débil (o al menos es más tolerante) por los niños. Cuando Anne les acompaña en su viaje, él nunca le grita a ella e incluso la protege de Usuarios de Stand enemigos, y también cuida de ella de una manera similar a un hermano mayor. Cuando toma una paleta de un niño pequeño, le dice que como compensación le comprará una nueva después.\n" +
                        "\n" +
                        "Otra peculiaridad de su personalidad interesante parece ser un apego a su vestimenta. Cuando la enfermera en su escuela sugirió cortar partes de su pantalón, él se negó.[14] Cuando sus ropas fueron arrancadas durante su pelea contra ZZ, llegó tan lejos como para pagar para confeccionar un uniforme exactamente igual al que tenía. Cuando intercambia golpes por primera vez contra DIO, específicamente señala cómo la batalla le hizo un agujero en su pantalón. También tiene un apego por su gorra. Esto implica que sería ya sea tacaño o tiene un particular sentido de la moda; el hecho de que señalara el precio de sus pantalones después de que DIO les hiciera un agujero a estos pareciera implicar el primer caso.",
                Stand(
                    "Star Platinum",
                    R.drawable.star_platinum,
                    "Jotaro describió a Star Platinum como un ser muy violento. Suele ser silencioso, excepto cuando lanza golpes, gritando \"ORA ORA ORA\" en voz alta, bastante rápido y repetidamente. Con una cara relativamente humana, ha demostrado tener expresiones tales como fruncir el ceño y sonreír.\n" +
                            "\n" +
                            "Star Platinum demuestra un tipo de interés en la auto-conservación, como se ve cuando detiene una bala que Jotaro dispara experimentalmente en su propia cabeza, protege a un Jotaro incapacitado de los ataques de DIO durante los efectos de su The World, y lo revive de cerca de la muerte directamente hacia latir su corazón (Sin embargo, considerando el papel pionero de Star Platinum en la serie, esta capacidad puede hablar principalmente de cualidades metafísicas o subconscientes genéricas para los usuarios de Stand).\n" +
                            "\n" +
                            "En el manga original, Star Platinum desde el principio se ve con una sonrisa amplia y desconcertante. Más tarde, Star Platinum gana el rostro estoico de Jotaro, cualquier sonrisa futura va a advertir a la persona que se dirige a un gran dolor inminente.\n" +
                            "\n" +
                            "Star Platinum lleva el nombre de la carta del Tarot La Estrella, que simboliza el optimismo, el discernimiento y la esperanza.",
                    mapOf("poder" to 5, "velocidad" to 5, "rango" to 3, "durabilidad" to 5, "precision" to 5, "potencial" to 5),
                    listOf("Super fuerza", "Super velocidad", "Auto-conservación", "Precisión", "Visión mejorada", "Star Finger", "Detener el tiempo")
                ),
                listOf(
                    R.drawable.carrusel_jotaro1,
                    R.drawable.carrusel_jotaro2,
                    R.drawable.carrusel_jotaro3,
                    R.drawable.carrusel_jotaro4,
                    R.drawable.carrusel_jotaro5
                )
            ),
            Personaje(
                "Josuke Higashikata",
                R.drawable.josuke,
                "Josuke es un adolescente experimentado, seguro y valiente (aunque a simple vista no lo parezca). Amigable y leal, su personalidad cordial le ayuda a hacer amigos a lo largo de la historia.\n" +
                        "\n" +
                        "El rasgo principal de Josuke es su amabilidad general, reflejada en su Stand Crazy Diamond, que repara objetos y regenera materia orgánica. Cuando un peatón desconocido ayudó a salvarlo por pura bondad genuina, Josuke inconscientemente reflejó esa bondad en él mismo. Incluso después de la revelación de que es el hijo de Joseph, pensó primero y principalmente en los inconvenientes que esto le habría causado a los Joestars e ignoró cualquier reclamo de una herencia, queriendo asegurarle a su padre biológico que se encontraba en buenas condiciones económicas así como estaba. Agradable por naturaleza, no es tan propenso a la violencia como otros JoJos e incluso puede tolerar tranquilamente la intimidación por parte de los estudiantes de grados superiores o el egoísmo de Shigechi. Es leal a sus amigos y seres queridos; arriesgando su vida después de que Koichi fuera herido por el Arco de Keicho y cargando con el cuerpo de Okuyasu mientras que estaba aparentemente muerto durante la primera parte de su batalla contra Yoshikage Kira y Killer Queen. Cuando su abuelo murió, Josuke adoptó sobre sí mismo convertirse en el protector de Morioh. Al conocer a alguien en circunstancias no particularmente antagónicas, generalmente será educado y amistoso.\n" +
                        "\n" +
                        "En general, se comporta como un adolescente que solo quiere pasar el rato, y aparte de su objetivo general de proteger a Morioh de cualquier amenaza de los Stands, se preocupa por cosas más ordinarias, como salir con sus amigos o jugar videojuegos. Josuke protege de manera pasiva a su ciudad, y sólo actúa cuando se le solicita directamente por el mucho más proactivo Jotaro o cuando se encuentra directamente con un usuario de Stand. Siendo curioso, es rápido investigando cualquier fenómeno inusual, que a menudo lo conduce ante un usuario de Stand. Es muy propenso a comunicar abiertamente sus sentimientos, ya sea expresando asombro, regocijo, miedo e ira, por lo que aparenta como un individuo disparatado.\n" +
                        "\n" +
                        "Suficientemente humilde, confiesa estar nervioso alrededor de la gente famosa, optando en no ir junto con Koichi a conocer por primera vez a Rohan Kishibe debido a su gran fama como un mangaka. También tiene miedo a las tortugas, y ha tratado de tocar una tortuga para deshacerse de ese temor. No es tímido para admitir sus propias limitaciones, confesando que no sabe mucho sobre manga, o que no es muy bueno en los videojuegos, a pesar de que no está nada cómodo con que alguien más pudiera conocer estos factoides. De la misma manera, intenta estar a la altura de las expectativas de Jotaro, a quien admira, y ha estado nervioso a su alrededor por temor a no cumplir con la tarea que le encomienda. También ha mostrado un leve temor a los fantasmas en un principio, como se muestra cuando Koichi se pregunta si vio un fantasma en la casa al lado de Josuke, y Josuke le dice nerviosamente que terminara de hablar sobre esas cosas.\n" +
                        "\n" +
                        "Sin embargo, en una pelea, es mucho más calmado, y tiene una confianza inquebrantable en su Crazy Diamond, pero su confianza no se extiende a sí mismo, ya que puede estar nervioso si las cosas no salen a su manera. Además, Terunosuke Miyamoto revela que en términos de lenguaje corporal, la primera reacción inconsciente de Josuke cuando está inseguro es morderse el labio inferior. En general, su actitud mezclará tranquilidad y torpeza, y además puede cambiar entre un dialogo provocador y una serena afirmación de la situación. Se distrae ocasionalmente en una pelea, a menudo reflexionando sobre la tontería de la situación en la que se encuentra actualmente o tratando de actuar de una manera genial. Incluso si es gentil por naturaleza, no tiene ningún escrúpulo en golpear violentamente a un enemigo, y en el caso de que alguien haya herido o puesto en peligro a sus seres queridos, será aún más vengativo, ya que fusionó a Angelo con una roca y a Terunosuke con un libro .\n" +
                        "\n" +
                        "Tiene un respeto tangencial de la ley en el mejor de los casos, habiendo heredado el lado picaro de su padre, demostrado principalmente en lo que respecta a ganar dinero. Después de casi vaciar su cuenta bancaria en gastos frívolos, ha estado tratando de obtener dinero extra de manera rápida. Cuando él y Okuyasu se encuentran por primera vez con Shigechi, él rápidamente diseña un plan para explotar al Stand Harvest de Shigechi para encontrar primero cambio desechado, y luego cupones descartados de todo Morioh, llegando a cometer una felonía para cobrar el dinero de un boleto ganador. Del mismo modo, después de reunirse con Mikitaka Hazekura, se aprovecha de su poder Stand para cambiar de forma, convenciéndolo de convertirse en dados para estafarle dinero a Rohan, con quien tiene una mala relación. Por último, caracterizado como un gesto de conocimiento, roba la cartera de Joseph con su Stand, restaurándola a su posesión con un pedazo de una imagen plantada allí. El hecho de que su Stand pueda casi reparar o curar cualquier cosa significa que puede evadirse por la destrucción de la propiedad o poner en peligro a alguien, por lo que no está realmente preocupado por las ramificaciones legales de sus acciones ya que serán sin consecuencias, al menos para él.\n" +
                        "\n" +
                        "Cuando se trata de mujeres, es un moderado entre Joseph y Jotaro. No flirtea implacablemente y no es pervertido como Joseph, pero cuando las chicas que se le acercan expresan interés en él, se siente halagado y se ha mostrado llevándose muy bien con sus compañeras de clase y admiradoras. No los ahuyenta como Jotaro, pero no coquetea sin descanso o persigue a cualquiera. Cuando Jotaro le pide a Josuke que vayan a cazar, inicialmente cree que él quería salir a cazar chicas y entonces dice ruborizándose y sonriendo que él es más del tipo del amor. Sin embargo, parece estar dispuesto a golpearlas si son el enemigo, dado que amenazaba con matar a Yukako si intentaba hacerle daño de cualquier manera a Koichi (ya que estaba obsesionada con Koichi y en un momento lo secuestró). Aunque expresa interés en las mujeres, no es su principal prioridad.",
                Stand(
                    "Crazy Diamond",
                    R.drawable.crazy_diamond,
                    "Crazy Diamond es un Stand con una estructura de gran alcance y estatura alta (cerca de dos cabezas por encima de Josuke).\n" +
                            "\n" +
                            "Está revestida en un tocado de altura, que forma parte de una máscara (en ocasiones se asemeja a un casco corintio); y las placas de armadura que se extienden sobre muchos grandes superficies de su cuerpo. Los cables se unen a la parte posterior de su cabeza y a la parte superior de su espalda. Lleva un adorno de corazón entre la parte superior de la cabeza, la barbilla, los hombros, el plexo celiaco, el cinturón y las rodillas; con pares de picos cortos que sobresalen de sus hombros y los tobillos. Tiene cierta similitud con la apariencia de The World.\n" +
                            "\n" +
                            "Su esquema de color más común consiste en un interior rosa chicle (dado su nombre, probablemente como una referencia a Pink Floyd) y una ligera armadura color azul plateado.",
                    mapOf("poder" to 5, "velocidad" to 5, "rango" to 2, "durabilidad" to 4, "precision" to 4, "potencial" to 3),
                    listOf("Restauración de la materia")
                ),
                listOf(
                    R.drawable.carrusel_josuke1,
                    R.drawable.carrusel_josuke2,
                    R.drawable.carrusel_josuke3,
                    R.drawable.carrusel_josuke4,
                    R.drawable.carrusel_josuke5
                )
            ),
            Personaje(
                "Giorno Giovanna",
                R.drawable.giorno,
                "Durante su niñez, Giorno fue un niño infeliz y solitario hasta que se hizo amigo de un gángster. Desde ese día, el gángster lo protegió y aprendió que podía confiar en las personas, desde entonces volviéndose una persona más segura.\n" +
                        "\n" +
                        "Es una persona ambiciosa, tomando cada oportunidad de acercarse a su meta de convertirse en un \"Gangstar\". Al comienzo de su cooperación con el gánster de Passione llamado Bruno Bucciarati, no pierde el tiempo en infiltrarse en esta organización, y trabaja de manera constante preparando el camino de Bruno hacia el ascenso entre sus filas, siendo el asesinato de Polpo insinuado parcialmente como una manera de conseguir una promoción para Bruno. Más tarde Giorno también trató de acercarse personalmente al Jefe de Passione, y tenia previsto plantar un bicho sobre él.\n" +
                        "\n" +
                        "Es un adolescente bastante serio, él no despega su mente de su misión y los logros que se propone. Aunque en algunas situaciones Giorno pensó en asuntos más mundanos, como la deliciosa pizza margarita de Nápoles, justo antes de recibir un ataque de Notorious B.I.G.. Giorno tiende a enfrentar las cosas con calma y una gran compostura, pero todavía puede estar ansioso cuando las cosas van a peor. Raramente deja que su ira tome control de sus acciones, pero muestra momentos de furia tranquila contra ciertos enemigos.\n" +
                        "\n" +
                        "Al parecer Giorno heredó parte de las personalidades de Jonathan Joestar y Dio Brando, con el primero estando presente y mostrando su lado amigable hacia sus compañeros y aliados, y el último mostrando un lado despiadado y cruel hacia los enemigos. Tiene un buen corazón y busca ayudar a cualquiera que le ha demostrado afecto, pero no hace caso omiso de la ley despreocupadamente, habiendo sido un ladrón de poca monta en el inicio de su encuentro con Koichi y sobornando a los policías corruptos del aeropuerto para continuar haciéndolo, en general siguiendo su propia moralidad y sin compromiso.\n" +
                        "\n" +
                        "Aprecia mucho la vida y siempre busca el modo de nunca dejar morir a nadie, incluso poniéndose en peligro a sí mismo si de esa manera otro puede permanecer ileso. En el mismo sentido, busca poner fin al tráfico de drogas que está arruinando muchas vidas en Italia.\n" +
                        "\n" +
                        "Por otra parte, no tiene problemas o reparos en castigar a los que sin necesidad e intencionalmente dañan a otras personas, como se demuestra cuando orquesta la muerte de Polpo para vengar a un conserje que asesinó su Stand, y de hecho será particularmente despiadado y feroz al hacerlo. Con la excepción de Bucciarati, a quien perdonó porque reconoció que él era una persona moral, ha matado a todos los que lucharon contra él sin remordimiento o vacilación, y todos fallecieron con una muerte horripilante. Por ejemplo, hizo que Melone fuera mordido por una serpiente venenosa, rápidamente pateó a Ghiaccio hasta que un poste de luz astillado se había empalado por completo en su cuello, y le había mentido a Cioccolata sobre perdonarlo, solo meramente ganando tiempo para que transformase una bala en un escarabajo y devorara el cerebro de Ciocolata antes de darle una paliza hasta la muerte y lanzar su cuerpo mutilado a un camión de basura, alejándose caminando imperturbable.\n" +
                        "\n" +
                        "Usualmente introvertido, mantiene regularmente una fachada de audacia confiada, respaldada por su inteligencia y su carisma natural, para hacerle ver como una persona impecable por sus pares. Esto es especialmente visible en su primera reunión con la Pandilla de Bruno, cambiando de un comportamiento pasivo y educado a una persona segura de sí misma cuando tratan de intimidarlo, e impresionando a todo el equipo. Cuando está solo, Giorno ha demostrado ser una persona más disparatada y sólo en estos momentos él mismo se permite pensar en otra cosa que no sea su meta o actuar seriamente. El abuso de sus padres incentivó su carácter introvertido y su costumbre de observar a otros, lo que no solo resultó en el desarrollo de sus habilidades deductivas sino que también lo volvió una persona silenciosa hasta que él tiene algo importante que decir.\n" +
                        "\n" +
                        "Por el contrario, cuando tiene un enemigo a su merced, es propenso a la charla, ya sea largamente exponiendo su forma de vida o el análisis de sus pensamientos, al igual que su padre Dio, e incluso toma su tiempo para estar burlándose de Diavolo durante su batalla climática. Giorno es educado en sus interacciones con figuras de autoridad o sus superiores, y de hecho no dice vulgaridades de ninguna clase. Sin embargo, no teme de expresar sus opiniones, incluso si contradicen las de su interlocutor, como se ve cuando argumenta en contra de Abbacchio sobre abandonar a Fugo ante el enemigo.\n" +
                        "\n" +
                        "También tiene el hábito de asumir solo la responsabilidad de sus acciones, que conduce a un estado temporal de pánico cuando sus planes fracasan. Giorno se altera cuando no puede hacer nada acerca de su situación, yendo tan lejos como para disculparse profundamente con Mista por ser incapaz de usar su Gold Experience contra el White Album de Ghiaccio. En el transcurso de Vento Aureo, que poco a poco aprende a confiar en sus compañeros de equipo, incluso con sus imperfecciones y límites en lugar de asumir el control o actuar por sí mismo, eventualmente cooperando plenamente con ellos.\n" +
                        "\n" +
                        "Hacer que Giorno se repita a sí mismo le molesta enormemente, ya que cree que significa que su interlocutor es estúpido. Esto es especialmente irónico, ya que su propio grito de batalla consiste en repetir enfurecido \"MudaMudaMuda\". Además, al igual que Jotaro, es irritado por las numerosas muchachas que coquetean con él y las rechaza bruscamente, sin embargo, no lo hace de forma grosera , mantiendo la compostura cuando lo hace y ocupa un tono educado.",
                Stand(
                    "Golden Experience",
                    R.drawable.golden_experience,
                    "Gold Experience es un Stand humanoide delgado y estatura media, similar a su portador, Giorno. La parte superior de su cabeza asemeja al casco de un soldado moderno con varias marcas en su superficie. Por sobre sus mejillas se extienden dos largas marcas similares a la letra J que recorren sus lagrimales. Lleva adornos de insectos en su pecho y en la superfície de las manos. Estos adornos simbolizan a los Escarabajos que en el Egipto Antiguo representaban la creación y a las mariquitas que simbolizan la regeneración.\n" +
                            "\n" +
                            "También lleva dos alas estilizadas en los hombros que representan la paz y unos lazos blancos en los costados como DIO.",
                    mapOf("poder" to 3, "velocidad" to 5, "rango" to 3, "durabilidad" to 2, "precision" to 3, "potencial" to 5),
                    listOf("Creación de vida", "Dosificador de vida", "Creación de carne y órganos internos", "Reanimación", "Sensor de vida")
                ),
                listOf(
                    R.drawable.carrusel_giorno1,
                    R.drawable.carrusel_giorno2,
                    R.drawable.carrusel_giorno3,
                    R.drawable.carrusel_giorno4,
                    R.drawable.carrusel_giorno5
                )
            ),
            Personaje(
                "Jolyne Kujo",
                R.drawable.jolyne,
                "Caprichosa, abrupta, e irritable con sus mayores, Jolyne en su adolescencia se consideraría fácilmente como una busca pleitos y causa perdida. Resentida hacia Jotaro por descuidar de ella, intentó varias veces captar la atención de su padre cometiendo múltiples delitos menores y fue a la cárcel varias veces a causa de estos. Debido a la negligencia de Jotaro hacia su hija, Jolyne mencionó que era dependiente del afecto y aprobación de aquellos a su alrededor, incluso estando lista para encubrir el accidente de Romeo, aunque ella fue condenada a quince años de prisión por esto.\n" +
                        "\n" +
                        "Después de adquirir su Stand, Stone Free, y de serle revelado por Jotaro que él la apreciaba, Jolyne madura notablemente, llegando a ser más valiente y confiada. \"Revivir\" a Jotaro, que cayó en coma debido a que Whitesnake le robó su Stand y memorias, se convierte en su prioridad.\n" +
                        "\n" +
                        "Posee una determinación feroz, lo que le permite atravesar muchas peleas e inspira en gran medida sus compañeros. Después de enterarse del plan de DIO, Jolyne se enorgulleció de su linaje y optó por continuar los esfuerzos de Jotaro para sellar la amenaza que DIO dejó tras de sí. Ella soporta estoicamente las dificultades que enfrenta y seguir adelante hacia su objetivo, haciendo caso omiso del sufrimiento y riesgos. Su determinación es tan alta que está dispuesta a perder una extremidad o incluso su vida para derrotar a su enemigo y salvar a sus compañeros, una inclinación especialmente frecuente en ella y que culmina en su sacrificio para llevar a Emporio lejos de Pucci. Jolyne todavía había expresado sus dudas una vez sobre ser capaz de detener a Pucci, después de que Weather Report murió y el sacerdote se escapó por segunda vez de ella.\n" +
                        "\n" +
                        "Conserva su actitud confrontativa a lo largo del manga. Al ser una anterior delincuente y vivir en una prisión de máxima seguridad, Jolyne tuvo que endurecerse y es una JoJo especialmente tosca. Sus raras interacciones con los villanos son ya sea provocaciones rudas o amenazas de muerte, sabiendo cuán despreciable son la mayoría de ellos. También promulga agresivamente imponiéndose a sí misma, sobre todo en la prisión, y una vez le dijo a F. F. para confrontara violentamente a un recluso que se salteó la fila para comprar su almuerzo. Ella es particularmente violenta en sus peleas; estando acostumbrada a utilizar la habilidad de corte de sus cuerdas para herir grotescamente a sus adversarios, cortando orejas y uñas por ejemplo. También tiene un lado vengativo y devolverá diez veces cualquier agravio cometido contra ella, notablemente cortando de manera indirecta la lengua de Romeo por traicionarla; por otra parte, todavía tiene un poco de resentimiento contra Gwess, su primer enemiga introducida durante Stone Ocean y a su vez compañera de celda, y no quiere tener nada que ver con ella a pesar de los esfuerzos de esta última para comportarse frente a Jolyne.\n" +
                        "\n" +
                        "Sin embargo, todavía tiene una moral honorable y atesora a su familia y amigos. Ella haría desinteresadamente todo en su poder para ayudar a sus compañeros y las personas víctimas aleatorias, una vez ayudando a una compañera prisionera maltratada a recuperar su dinero. Está dispuesta a creer que existe el bien dentro de la gente, que resultó buena parte debido a las traiciones, pero sin embargo también se ganó la amistad de F. F. Ella es especialmente dulce con Emporio, su verdadero primer aliado en la Prisión Green Dolphin Street, y a pesar de ser un enemigo, Jolyne no quería matar al Bebé Verde. Su motivación principal para investigar a Whitesnake fue su amor por su padre, y Pucci se aprovecharía de dicho afecto para escapar de ella una primera vez.\n" +
                        "\n" +
                        "Fuera de combate, Jolyne se comporta como una adolescente promedio, saliendo con sus amigos y ocupándose de sí misma lo mejor que puede en la prisión, ya que también es amante de la diversión. Notablemente juega a la pelota con F. F. y Ermes, y se hizo a si misma a un piercing de ombligo mientras que estuvo aislada. A diferencia de su padre, es bastante extrovertida y expresa fácilmente sus sentimientos a los demás. Ella es una mujer alegre, y puede conversar con sus compañeros de prisión con facilidad, pidiendo explicaciones sobre los pros y contras de la Prisión Green Dolphin Street.\n" +
                        "\n" +
                        "Ella es notable por ser bastante libertina, siendo la primer y única JoJo en admitir masturbarse, y comentar sin miramientos que la capacidad de los caracoles de copular con cualquier cosa le daba un poco de celos. También es capaz de hablar de su necesidad de orinar en medio de una pelea con otra persona, un hombre en eso. Aunque todavía se avergüenza de hablar de ello en público y ser atrapada en el acto por un guardia la alteró profundamente.",
                Stand(
                    "Stone Free",
                    R.drawable.stone_free,
                    "Stone Free es un Stand humanoide de una altura y una estructura similar a la de Jolyne.\n" +
                            "\n" +
                            "Lleva lo que parecen ser un par de gafas de sol que varían en la oscuridad, oscureciendo los ojos verticalmente estriados. Cuatro protuberancias de tipo cuchilla se extienden por su cabeza desde la parte superior de la mandíbula hasta la parte posterior de su cuello, bordeando los lados de sus ojos. Conos truncados a una longitud de un tercio de la anchura de su cabeza sobresalen de la región de las orejas.\n" +
                            "\n" +
                            "Lleva hombreras elípticas con un patrón vagamente serpenteado, y rodilleras hexagonales. Varios remiendos de su cuerpo ligeramente sombreado revelan un interior fibroso, enrollado horizontalmente. Su frente, cuello, brazos y el área desde su vientre hasta la parte superior de sus pies tienen pequeños y espaciados pernos/protuberancias.\n" +
                            "\n" +
                            "Compuesto de cuerda, cuando se desenreda su textura es como la seda, y al parecer huele a jabón.",
                    mapOf("poder" to 5, "velocidad" to 4, "rango" to 3, "durabilidad" to 5, "precision" to 3, "potencial" to 5),
                    listOf("Descomposición en cuerdas")
                ),
                listOf(
                    R.drawable.carrusel_jolyne1,
                    R.drawable.carrusel_jolyne2,
                    R.drawable.carrusel_jolyne3,
                    R.drawable.carrusel_jolyne4,
                    R.drawable.carrusel_jolyne5
                )
            )
        )

        // Configura el RecyclerView
        val recyclerView = binding.recyclerViewPersonajes
        val adapter = PersonajeAdapter(personajes) { personaje ->
            val intent = Intent(context, DetallePersonajeActivity::class.java).apply {
                // Pasa el objeto Personaje completo directamente
                putExtra("personaje", personaje)
            }
            startActivity(intent)
        }
        binding.recyclerViewPersonajes.adapter = adapter
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false) // Lista en horizontal

        // Efecto de zoom para lista horizontal
        recyclerView.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                super.onScrolled(recyclerView, dx, dy)

                // Centro del RecyclerView
                val recyclerViewCenterX = recyclerView.width / 2

                // Iterar sobre los ítems visibles
                for (i in 0 until recyclerView.childCount) {
                    val child = recyclerView.getChildAt(i)
                    val childCenterX = (child.left + child.right) / 2

                    val distance = abs(childCenterX - recyclerViewCenterX)
                    val maxDistance = recyclerView.width / 2

                    // Calcular el factor de escala
                    val scale = 1 - (distance.toFloat() / maxDistance * 0.4f)
                    val finalScale = Math.max(0.6f, scale)

                    // Aplicar el factor de escala al ítem
                    child.scaleX = finalScale
                    child.scaleY = finalScale
                }
            }
        })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

