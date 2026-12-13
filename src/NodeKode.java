
public class NodeKode {
    String kode;    // kode mata kuliah
    NodeKode next;  // penunjuk ke node selanjutnya

    public NodeKode(String kode) {
        this.kode = kode;
        this.next = null;
    }
}