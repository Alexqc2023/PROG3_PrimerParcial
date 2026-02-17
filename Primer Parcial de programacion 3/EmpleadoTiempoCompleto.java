public class EmpleadoTiempoCompleto extends Empleado {

   

    public EmpleadoTiempoCompleto(double bono, double salarioTotal){
        
    

        @Override
        public void calcularSalario(Empleado){
            return salarioBase + bono;
        }

        double salarioTotal = calcularSalario("Salario total es igual a " + salarioTotal);


    }
    
    

    @Override
    public String toString(String nombre, double salarioTotal){

        System.out.println(" Aqui tienes:" + nombre + " tu salario total" + salarioTotal);
    }

}
