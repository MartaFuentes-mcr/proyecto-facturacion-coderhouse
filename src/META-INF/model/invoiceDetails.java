package model;

import javax.persistence.*;

@Entity
@Table(name = "invoice_details")
public class InvoiceDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int invoiceDetailId;

    @Column(nullable = false)
    private int amount;

    @Column(nullable = false)
    private double price;

    // Relación con Invoice
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "invoice_id", nullable = false)
    private Invoice invoice;

    // Relación con Product
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    public InvoiceDetail() {}

    public InvoiceDetail(Product product, int amount) {
        this.product = product;
        this.amount = amount;
        this.price = product.getPrice(); // Captura el precio al momento de la venta
    }

    // Getters y Setters
    public int getInvoiceDetailId() { return invoiceDetailId; }
    public void setInvoiceDetailId(int invoiceDetailId) { this.invoiceDetailId = invoiceDetailId; }

    public int getAmount() { return amount; }
    public void setAmount(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero");
        }
        this.amount = amount;
    }

    public double getPrice() { return price; }
    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        this.price = price;
    }

    public Invoice getInvoice() { return invoice; }
    public void setInvoice(Invoice invoice) { this.invoice = invoice; }

    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }

    @Override
    public String toString() {
        return "InvoiceDetail{product=" + product.getCode() + ", amount=" + amount + ", price=" + price + "}";
    }
}