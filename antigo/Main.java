package antigo;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

/**
 *
 * @author André
 */
public class Main {
    public static void main(String[] args) {
        
        try {
            CalculadoraTaxaDeDescontoEntregaService calculadoraEntrega = new CalculadoraTaxaDeDescontoEntregaService();
           
            CalculadoraDeDescontoService servicoCupons = new CalculadoraDeDescontoService(); 
            
            Cliente c1 = new Cliente("Andre", "Bronze", 2.0, "Av numero1", "Guar", "Alegre");
            Cliente c2 = new Cliente("Bianca", "Prata", 3.0, "Rua numero5", "Bela Vista", "Alegre");
            Cliente c3 = new Cliente("Carlos", "Bronze", 0.0, "Alameda numero9", "Cidade Maravilhosa", "Alegre");
            
            Item i1 = new Item("Arroz", 10, 27.00, "Alimentação");
            Item i2 = new Item("Video Game", 1, 500.00, "Lazer");
            Item i3 = new Item("Livro", 10, 20.00, "Educação");
            Item i4 = new Item("Batata", 5, 2.00, "Alimentação");
            Item i5 = new Item("Jogo", 1, 20.00, "Lazer");
            Item i6 = new Item("Caneta", 10, 2.50, "Educação");
            Item i7 = new Item("Cinema", 1, 80.0, "Entretenimento");
//          Item i8 = new Item("Feijao", 2, 5.00, "Alimentação");

            Pedido p1 = new Pedido(LocalDate.now(), c1);
            p1.adicionarItem(i1);
            p1.adicionarItem(i2);
            p1.adicionarItem(i3);
            
            Pedido p2 = new Pedido(LocalDate.now(), c2);
            p2.adicionarItem(i4);
            p2.adicionarItem(i5);
            
            Pedido p3 = new Pedido(LocalDate.now(), c3);
            p3.adicionarItem(i6);
            p3.adicionarItem(i7);
            p3.adicionarItem(i3);
            p3.adicionarItem(i1);
            
            List<Pedido> pedidos = new ArrayList<>();
            pedidos.add(p1);
            pedidos.add(p2);
            pedidos.add(p3);
            
            for(Pedido p : pedidos) {
                System.out.println("+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
                System.out.println("Processando Pedido para o cliente: " + p.getCliente().getNome());
                System.out.println("ANTES dos descontos: " + p);
                System.out.println("-------------------------------------------------------------");
                
                List<CupomDescontoEntrega> cuponsEntrega = calculadoraEntrega.calcularDescontos(p);
                
                System.out.println("Calculadora de entrega encontrou " + cuponsEntrega.size() + " desconto(s) aplicavel(is):");
                
                for (CupomDescontoEntrega cupomE : cuponsEntrega) { 
                    System.out.println(" -> Aplicando desconto entrega: " + cupomE.getNomeMetodo() + " | Valor: R$ " + cupomE.getValorDesconto());
                    p.aplicarDescontoTaxaEntrega(cupomE);
                } 


                if (p.getCliente().getNome().equals("Andre")) {
                    System.out.println("...Tentando aplicar cupom de produto 'TESTE'...");
                    servicoCupons.tentarAplicarCupom("TESTE", p);
                } else if (p.getCliente().getNome().equals("Carlos")) {
                    System.out.println("...Tentando aplicar cupom de produto 'BLACK50'...");
                    servicoCupons.tentarAplicarCupom("BLACK50", p);
                }
                
                System.out.println("-------------------------------------------------------------");
                System.out.println("DEPOIS dos descontos: " + p);
                System.out.println("+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++\n");
            }
     
        } catch (Exception ex) {
            System.out.println("Falha:" + ex.getMessage());
        }
    }
}