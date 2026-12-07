public class TestAutomovil {
    public static void main(String[] args) {
        //Creamos el coche y usamos el try-catch para ver si hay algun error
        Automovil miCoche = new Automovil("Citroen", "C4", 1979);
        miCoche.mostrarInformacion();
        System.out.println("---------");
        System.out.println(miCoche);

        try{
            miCoche.setMarca("");
        } catch (IllegalArgumentException e){
            System.out.println("Error: " + e.getMessage());
        }
        try{
            miCoche.setModelo(null);
        } catch (IllegalArgumentException e){
            System.out.println("Error: " + e.getMessage());
        }
        try{
            miCoche.setAnio(12);
        } catch (IllegalArgumentException e){
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println(Automovil.ANIO_PRIMER_AUTOMOVIL);

        try{
            Automovil cocheMal = new Automovil("Peugot", "73", 12);
        } catch (IllegalArgumentException e){
            System.out.println("Error: " + e.getMessage());
        }
    }
}
