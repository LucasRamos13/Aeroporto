
/**
 * Escreva a descrição da classe Aviao aqui.
 * 
 * @author (seu nome) 
 * @version (número de versão ou data)
 */
public class Aviao
{
    // variáveis de instância - substitua o exemplo abaixo pelo seu próprio
    String marca, modelo;
    int capacidade, minimoHoras;
    Piloto piloto;
    
    public Aviao(String marca, String modelo, int capacidade, int minimoHoras){
        this.marca = marca;
        this.modelo = modelo;
        this.capacidade = capacidade;
        this.minimoHoras = minimoHoras;
    }
    
    /**
     * Exemplo de método - substitua este comentário pelo seu próprio
     * 
     * @param  y   exemplo de um parâmetro de método
     * @return     a soma de x com y 
     */
    public void voar(int tempo)
    {
        if(this.piloto == null){
            System.out.println("Impossível voar! Voo sem piloto!");
        }else{
            System.out.println(marca+" - "+modelo+" decolando com o piloto "+piloto.nome);
            piloto.realizarVoo(tempo);
        }
    }
    
    public boolean inserirPiloto(Piloto pilotoCandidato)
    {
        if(pilotoCandidato.horasVoo >= minimoHoras){
            System.out.println("O piloto "+pilotoCandidato.nome+" é o novo piloto de "+marca+" - "+modelo);
            this.piloto = pilotoCandidato;
            return true;
        }else{
            System.out.println("O Piloto não está autorizado a operar este avião!");
            return false;
        }
    }
    
    public String toString()
    {
        if(this.piloto == null){
            return "\n\nAvião "+marca+" - "+modelo+" com capacidade para "+capacidade+" passageiros e não possui piloto";
        }else{
            return "\n\nAvião "+marca+" - "+modelo+" com capacidade para "+capacidade+" passageiros. Pilotado por "+this.piloto.nome;
        }
    }
}
