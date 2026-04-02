public class MarvelSwitch {
    public static void main(String[] args) {
        String faseWanda = "Feiticeira Escarlate";

        String status = switch (faseWanda){
            case "vingadora" -> "heroína em treinamento e controle de poderes";
            case "WandaVision" -> "Criação da realidade alternativa (Hex) por luto";
            case "Feiticeira Escarlate" -> "poder máximo: Manipulação da magia do caos e do Darkhold";
            case "Civil War" -> "Confinamento no complexo dos vingadores";
                default -> "fase não identificada no multiverso";

        };
        System.out.println("status da Wanda:" + status);
    }
    
}
