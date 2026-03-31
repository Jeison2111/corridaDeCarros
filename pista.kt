// Importa uma ferramenta que gera números aleatórios (tipo sorte)
import kotlin.random.Random


class Pista(

    val nomePista: String,
    val competidores: List<Carro>, // lista dos carros que vao competir
    val voltas: Int,
    val clima: String

) {

    fun iniciarCorrida() {
        println("A corrida está iniciando na Pista $nomePista")
        println("Hoje, no dia da corrida, o clima está de $clima")
        println("Nossa corrida terá a quantidade de voltas de : $voltas\n")

        //Aqui é um loop que vai pegar um carro por vez, da lista de competidores
        for (carro in competidores) {

            //Vai criar uma variável, onde é sorteado um número de 1 a 10, para decidir se o carro acidentou ou não
            val sorte = Random.nextInt(1, 11)

            // se o número sorteado ali em cima for maior que a resistência do carro, ele muda pra quebrado
            if (sorte > carro.resistencia) {
                carro.quebrou = true
                carro.distanciaPercorrida = 0
                println("A ${carro.modelo} quebrou e e está desclassificada")
            } else {

                //Se não "quebrar", ele cria uma variável de desempenho que soma velocidade, aceleracao, freio e afins
                // e aumenta a habilidade
                var desempenho = carro.velocidade +
                        carro.aceleracao +
                        carro.freio +
                        (carro.piloto.habilidade * 10)

                // essa variável de desempenho, vai variar com o clima caso chova ou faça sol
                if (clima == "Chuvoso") {
                    desempenho -= 15
                }

                // consumo de combustível de acordo co as voltas da pista
                val consumoTotal = carro.consumo * voltas
                desempenho -= consumoTotal

                //adiciona a sorte ao desempenho
                desempenho += sorte

                carro.distanciaPercorrida = desempenho

                println("A ${carro.modelo} terminou a corrida!")
            }
        }
    }

    fun mostrarPlacar() {

        //vai criar uma variável ranqueando os competidores (na lista que criamos),
        //e ordena do maior pro menor da lista e faz isso vendo o quanto cada carro (it) andou (distancia)
        val ranking = competidores.sortedByDescending { it.distanciaPercorrida }

        println("\nO placar final ficou assim:")

        //Pega a variável de ranking que organizamos e passa por cada carro e pega a posição dele e qual modelo
        ranking.forEachIndexed { index, carro ->

            //Cria variável que mostra se quebrou ou não, e mostra os pontos
            val status = if (carro.quebrou)
                "O carro quebrou ️"
            else
                "${carro.distanciaPercorrida} pontos"

            //index+1 porque carro começa no 0 e piloto no 1

            println("${index + 1}º - ${carro.modelo} (${carro.piloto.nome}) -> $status")
        }
    }
}