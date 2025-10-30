package model;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "clients")
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, length = 75)
    private String name;

    @Column(nullable = false, length = 75)
    private String lastname;

    @Column(name = "docnumber", nullable = false, unique = true, length = 11)
    private String docNumber;

    // Relación: un cliente puede tener muchas facturas
    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Invoice> invoices = new ArrayList<>();

    // Constructores
    public Client() {}

    public Client(String name, String lastname, String docNumber) {
        this.name = name;
        this.lastname = lastname;
        this.docNumber = docNumber;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getLastname() { return lastname; }
    public void setLastname(String lastname) { this.lastname = lastname; }

    public String getDocNumber() { return docNumber; }
    public void setDocNumber(String docNumber) {
        if (docNumber == null || docNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("El número de documento no puede estar vacío");
        }
        this.docNumber = docNumber.trim();
    }

    public List<Invoice> getInvoices() { return invoices; }
    public void setInvoices(List<Invoice> invoices) { this.invoices = invoices; }

    public void addInvoice(Invoice invoice) {
        invoices.add(invoice);
        invoice.setClient(this);
    }

    @Override
    public String toString() {
        return "Client{id=" + id + ", name='" + name + "', lastname='" + lastname + "'}";
    }
}