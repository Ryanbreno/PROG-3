public class atv2 {
    static int totalObjetos = 0;
    public atv2() {
        totalObjetos++;
    }
    public static void mostrarTotal() {
        System.out.println("Total de instâncias criadas: " + totalObjetos);
    }
    public static void main(String[] args) {
        System.out.println("Iniciando o programa...");
        atv2.mostrarTotal();
        atv2 obj1 = new atv2();
        atv2 obj2 = new atv2();
        atv2 obj3 = new atv2();
        atv2 obj4 = new atv2();
        atv2.mostrarTotal();
    }
}