public abstract class Pokemon implements Comparable<Pokemon>
{
    //  Atributos 
    private String nPokedex;
    private String tipo_1;
    private String tipo_2;
    private String nombre;
    private int nivel;
    private int ps;
    private int ataque;
    private int ataque_sp;
    private int defensa;
    private int defensa_sp;
    private int velocidad;

    //  Constructor completo
    public Pokemon(String nPokedex, String tipo_1, String tipo_2, String nombre, int nivel, int ps, int ataque, int ataque_sp, int defensa, int defensa_sp, int velocidad)
    {
        this.nPokedex = nPokedex;
        this.tipo_1 = tipo_1;
        this.tipo_2 = (tipo_2 == null || tipo_2.isBlank()) ? "Ninguno" : tipo_2;
        this.nombre = nombre;
        this.nivel = nivel;
        this.ps = ps;
        this.ataque = ataque;
        this.ataque_sp = ataque_sp;
        this.defensa = defensa;
        this.defensa_sp = defensa_sp;
        this.velocidad  = velocidad;
    }

    //  Métodos abstractos
    public abstract void atacar(Pokemon rival);

    //  Métodos concretos 
    public void recibirDanyo(int cantidad)
    {
        int danyoReal = Math.max(1, cantidad - this.defensa);
        this.ps = Math.max(0, this.ps - danyoReal);
        System.out.println(nombre + " recibe " + danyoReal + " de daño. PS restantes: " + ps);
    }

    public boolean estaVivo()
    {
        return this.ps > 0;
    }

    //  Getters y Setters 
    public String getnPokedex() { return nPokedex; }
    public void   setnPokedex(String n) { this.nPokedex = n; }

    public String getTipo_1() { return tipo_1; }
    public void   setTipo_1(String t) { this.tipo_1 = t; }

    public String getTipo_2() { return tipo_2; }
    public void   setTipo_2(String t) { this.tipo_2 = (t == null || t.isBlank()) ? "Ninguno" : t; }

    public String getNombre() { return nombre; }
    public void   setNombre(String n) { this.nombre = n; }

    public int  getNivel() { return nivel; }
    public void setNivel(int nivel) { this.nivel = nivel; }

    public int  getPs() { return ps; }
    public void setPs(int ps) { this.ps = Math.max(0, ps); }

    public int  getAtaque() { return ataque; }
    public void setAtaque(int ataque) { this.ataque = ataque; }

    public int  getAtaque_sp() { return ataque_sp; }
    public void setAtaque_sp(int a) { this.ataque_sp = a; }

    public int  getDefensa() { return defensa; }
    public void setDefensa(int defensa) { this.defensa = defensa; }

    public int  getDefensa_sp() { return defensa_sp; }
    public void setDefensa_sp(int d) { this.defensa_sp = d; }

    public int  getVelocidad() { return velocidad; }
    public void setVelocidad(int v) { this.velocidad = v; }

    //  toString
    @Override
    public String toString()
    {
        String tiposStr = tipo_2.equals("Ninguno")
                ? tipo_1
                : tipo_1 + " / " + tipo_2;

        return String.format(
                "╔══════════════════════════════════════╗%n" +
                        "  #%-6s  %-12s  Nv. %d%n"              +
                        "  Tipo: %-30s%n"                         +
                        "  PS: %-5d  ATQ: %-5d  ATQ.Esp: %-5d%n" +
                        "  DEF: %-5d  DEF.Esp: %-5d  VEL: %-5d%n"+
                        "╚══════════════════════════════════════╝",
                nPokedex, nombre, nivel,
                tiposStr,
                ps, ataque, ataque_sp,
                defensa, defensa_sp, velocidad
        );
    }

    //  equals & hashCode (basados en nPokedex) 
    @Override
    public boolean equals(Object obj)
    {
        if (this == obj) return true;
        if (!(obj instanceof Pokemon)) return false;
        Pokemon other = (Pokemon) obj;
        return this.nPokedex.equals(other.nPokedex);
    }

    @Override
    public int hashCode()
    {
        return nPokedex.hashCode();
    }

    //  compareTo (orden por nPokedex) ─
    @Override
    public int compareTo(Pokemon other)
    {
        return this.nPokedex.compareTo(other.nPokedex);
    }
}