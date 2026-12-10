package Bcollections.equals.domin;

import java.util.Objects;

public class Animes implements Comparable<Animes> {
    private Long id;
    private String name;
    private double preco;

    public Animes(Long id, String name, double preco) {
        Objects.requireNonNull(id, "Id não pode ser nulo.");
        Objects.requireNonNull(name, "Name não pode ser nulo.");
        this.id = id;
        this.name = name;
        this.preco = preco;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Animes animes = (Animes) o;
        return Double.compare(preco, animes.preco) == 0 && Objects.equals(id, animes.id) && Objects.equals(name, animes.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, preco);
    }

    @Override
    public String toString() {
        return "Animes{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", preco=" + preco +
                '}';
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    @Override

    public int compareTo(Animes outroAnime) {

//        if (this.id < outroAnime.getId()) {
//            return -1;
//
//        } else if (this.id.equals(outroAnime.getId())) {
//            return 0;
//        } else {
//            return 1;
//        }

          return this.id.compareTo(outroAnime.getId());
//        return this.name.compareTo(outroAnime.getName());
//        return Double.compare(this.preco, outroAnime.getPreco());
    }
}
