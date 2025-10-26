import java.util.ArrayList;
import java.util.List;

interface CajaTe{
    int obtenerCantidad();
    void mostrar();
}

class CajaTeBlanco implements CajaTe{

    public int obtenerCantidad(){
        return 60;
    }

    public void mostrar(){
        System.out.println("Añado una caja de Té Blanco");
    }
}

class CajaTeVerde implements CajaTe{

    public int obtenerCantidad(){
        return 24;
    }

    public void mostrar(){
        System.out.println("Añado una caja de Té Verde");
    }
}

class PaqueteCaja implements CajaTe{

    private List<CajaTe> cajas = new ArrayList<>();

    public void añadir(CajaTe caja){
        cajas.add(caja);
    }

    @Override
    public int obtenerCantidad(){
        int total = 0;
        for (CajaTe caja: cajas){
            total += caja.obtenerCantidad();
        }
        return total;
    }

    @Override
    public void mostrar(){
        System.out.println("Añado una caja de Paquete de cajas");
    }
}

public class EmpaquetadorTe {

    public static void main(String[] args) {
        System.out.println("Demo empaquetador de Té...");

        PaqueteCaja paquete1 = new PaqueteCaja();
        CajaTe caja1 = new CajaTeBlanco();
        CajaTe caja2 = new CajaTeBlanco();
        CajaTe caja3 = new CajaTeVerde();

        PaqueteCaja paquete2 = new PaqueteCaja();
        CajaTe caja4 = new CajaTeVerde();
        CajaTe caja5 = new CajaTeVerde();
        CajaTe caja6 = new CajaTeBlanco();

        caja1.mostrar();
        caja2.mostrar();
        caja3.mostrar();
        caja4.mostrar();
        caja5.mostrar();
        caja6.mostrar();

        paquete1.añadir(caja1);
        paquete1.añadir(caja2);
        paquete1.añadir(caja3);
        paquete2.añadir(caja4);
        paquete2.añadir(caja5);
        paquete2.añadir(caja6);

        PaqueteCaja envioAsia = new PaqueteCaja();
        envioAsia.añadir(paquete1);
        envioAsia.añadir(paquete2);

        paquete1.mostrar();
        paquete2.mostrar();
        envioAsia.mostrar();

        System.out.println("Este paquete consta de " + paquete1.obtenerCantidad() + " unidades");
        System.out.println("Este paquete consta de " + paquete2.obtenerCantidad() + " unidades");
        System.out.println("Este paquete consta de " + envioAsia.obtenerCantidad() + " unidades");
        System.out.println("El envío a Asia contiene " + envioAsia.obtenerCantidad() + " unidades de té");
    }
}
