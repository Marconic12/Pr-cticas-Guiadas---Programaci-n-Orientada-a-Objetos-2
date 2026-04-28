package models;

public class Cliente
{
    private String nombre;

    public Cliente(String nombre)
    {
        this.nombre = nombre;
    }

    public void realizarPedido(Tienda tienda, String producto, int cantidad)
    {
        tienda.procesarPedido(this,producto,cantidad);

    }

    public String getNombre() {
        return nombre;
    }
}
