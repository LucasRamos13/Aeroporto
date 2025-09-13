
/**
 * Escreva a descrição da classe Piloto aqui.
 * 
 * @author (seu nome) 
 * @version (número de versão ou data)
 */
public class Piloto
{
    // variáveis de instância - substitua o exemplo abaixo pelo seu próprio
    
    String nome;
    int horasVoo=0, breve;
    
    public Piloto(String nome, int breve, int horasVoo){
        this.nome = nome;
        this.horasVoo = horasVoo;
        this.breve = breve;
    }
    
    /**
     * Exemplo de método - substitua este comentário pelo seu próprio
     * 
     * @param  y   exemplo de um parâmetro de método
     * @return     a soma de x com y 
     */
    public void realizarVoo(int horas)
    {
        horasVoo += horas;
    }
    
    public String toString()
    {
        return "\nPiloto: "+nome+"\nBrevê: "+breve+"\nPossui "+horasVoo+" horas de voo\n";
    }
}
