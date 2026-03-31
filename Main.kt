fun main() {

    // Criando os pilotos, fazendo um objeto da classe piloto que criamos
    val piloto1 = Piloto("Carlos", 25, 7)
    val piloto2 = Piloto("Renan", 30, 8)
    val piloto3 = Piloto("Luan", 22, 9)
    val piloto4 = Piloto("Fernando", 35, 5)

    // Criando os carros da mesma forma ali de cima, e ligamos cada carro a um piloto
    val carro1 = Carro("Ferrari", 200, 10, 8, 100, 5, 9, piloto1)
    val carro2 = Carro("Mercedes", 190, 9, 9, 100, 6, 8, piloto2)
    val carro3 = Carro("BMW", 210, 11, 7, 100, 7, 7, piloto3)
    val carro4 = Carro("Volvo", 180, 8, 10, 100, 5, 10, piloto4)

    // Colocando todos os carros dentro de uma lista, que vão competir
    val lista = listOf(carro1, carro2, carro3, carro4)

    // Criando a pista onde a corrida vai acontecer
    val corrida = Pista("Interlagos", lista, 5, "Chuvoso")

    // puxando a função de começar a partida
    corrida.iniciarCorrida()

    // Mostra quem ganhou no final
    corrida.mostrarPlacar()
}