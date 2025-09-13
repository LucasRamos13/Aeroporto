
/**
 * Escreva a descrição da classe Aeroporto aqui.
 * 
 * @author (seu nome) 
 * @version (número de versão ou data)
 */
public class Aeroporto
{
    // variáveis de instância - substitua o exemplo abaixo pelo seu próprio

    /**
     * Exemplo de método - substitua este comentário pelo seu próprio
     * 
     * @param  y   exemplo de um parâmetro de método
     * @return     a soma de x com y 
     */
    public static void main (String[] args)
    {
        Piloto piloto1 = new Piloto("José da Silva", 123456, 2000);
        Piloto piloto2 = new Piloto("Maria das Graças", 456789, 19350);
        Aviao aviao1 = new Aviao("Boeing", "737", 215, 1000);
        Aviao aviao2 = new Aviao("AirBus", "A320", 200, 3000);
        Aviao aviao3 = new Aviao("Northrop", "f5", 1, 30000);
        
        System.out.println(piloto1.toString() + piloto2.toString() + aviao1.toString() + aviao2.toString() + aviao3.toString());
        
        System.out.println("\n\nColocando piloto 1 como piloto de todos:");
        aviao1.inserirPiloto(piloto1);
        aviao2.inserirPiloto(piloto1);
        aviao3.inserirPiloto(piloto1);
        System.out.println(aviao1.toString() + aviao2.toString() + aviao3.toString());
        
        System.out.println("\n\nColocando piloto 2 como piloto dos aviões 2 e 3:");
        aviao2.inserirPiloto(piloto2);
        aviao3.inserirPiloto(piloto2);
        System.out.println(aviao1.toString() + aviao2.toString() + aviao3.toString());
        
        System.out.println("\n\nVoando todos aviões por 20 horas -- antes:");
        System.out.println(aviao1.toString() + aviao2.toString() + aviao3.toString());
        aviao1.voar(20);
        aviao2.voar(20);
        aviao3.voar(20);
        System.out.println("\n\nVoando todos aviões por 20 horas -- depois:");
        System.out.println(aviao1.toString() + aviao2.toString() + aviao3.toString());
        
        System.out.println("\n\nAumentando horas do piloto 1 para que possa voar avião 3 -- antes:");
        System.out.println(piloto1);
        piloto1.realizarVoo(30000 - piloto1.horasVoo);
        System.out.println("\n\nAumentando horas do piloto 1 para que possa voar avião 3 -- depois:");
        System.out.println(piloto1);
        System.out.println("\n\nColocando piloto1 como piloto do avião 3 -- antes:");
        System.out.println(aviao3);
        aviao3.inserirPiloto(piloto1);
        System.out.println("\n\nColocando piloto1 como piloto do avião 3 -- depois:");
        System.out.println(aviao3);
        
        System.out.println("\n\nVoando avião 3 por 5 horas -- antes:");
        System.out.println(piloto1);
        aviao3.voar(5);
        System.out.println("\n\nVoando avião 3 por 5 horas -- depois:");
        System.out.println(piloto1);
        
    }
}
