public class ProductoElectrico extends Producto {

    private int mesesGarantia;
    
    public void ProductoElectrico (int mesesGarantia ){

        this.ProductoElectrico(mesesGarantia);

        

    }



    public void calcularPrecioGarantia(String ProductoElectrico, double precio){


        if ( mesesGarantia > 12 ){
            precio = precio + 50;

        }else{
            precio = 0;
        }
       


    }

    public String obtenerInformacion( String nombre, double precio, String garantia){
        return "Informacion de producto : " + nombre + precio + garantia;

    }


}
