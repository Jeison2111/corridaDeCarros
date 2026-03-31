class Carro(

    val modelo: String,
    val velocidade: Int,
    val aceleracao: Int, // quanto ganha de velocidade
    val freio: Int,
    val tanque: Int, // quanto combustível cabe
    val consumo: Int, // quanto combustível gasta
    val resistencia: Int, // o quanto ele aguenta sem quebrar

    val piloto: Piloto // cada carro tem um piloto

) {

    // a distancia comeca no 0 porque ainda não andou nada
    var distanciaPercorrida: Int = 0

    // começa como falso porque não quebrouno inicio
    var quebrou: Boolean = false
}