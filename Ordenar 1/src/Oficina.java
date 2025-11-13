import java.util.ArrayList;
import java.util.List;

public class Oficina {
    private List<Paquete> oficina;

    public Oficina(){
        oficina=new ArrayList<Paquete>();
        predefinir();
    }

    public void predefinir(){
        Paquete p1=new Paquete(1,"Quito",1.78f,"Juan", "enviado");
        Paquete p2=new Paquete(1,"Cuenca",1.45f,"Maria", "enviado");
        Paquete p3=new Paquete(1,"Guayakill",1.75f,"Eduardo", "enviado");
        Paquete p4=new Paquete(1,"Ibarra",1.62f,"Daniela", "enviado");
        Paquete p5=new Paquete(1,"Cotacachi",1.52f,"Mercedes", "enviado");
        oficina.add(p1);
        oficina.add(p2);
        oficina.add(p3);
        oficina.add(p4);
        oficina.add(p5);
    }

    public void ordenar() {          //Metodo para ordenar de menor a mayor por el atributo de PESO vamos a aplicar BURBUJA
        //Auxiliar de tipo objeto paquete
        Paquete aux;

        int i;                              //Función para ordenar el peso de menor a mayor.
        for (i = 0; i < oficina.size() - 1;i++){
            for (int j = i + 1; j < oficina.size(); j++) {
                if (oficina.get(i).getPeso() > oficina.get(j).getPeso()) {
                    aux = oficina.get(i);
                    oficina.set(i, oficina.get(j));
                    oficina.set(j,aux);
                }
            }
        }

    }

    public List<Paquete> getOficina() {
        return oficina;
    }

}
