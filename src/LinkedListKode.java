public class LinkedListKode {
    private NodeKode head;
    private NodeKode tail;
    private int size;

    public LinkedListKode() {
        head = null;
        tail = null;
        size = 0;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public int getSize() {
        return size;
    }

    public NodeKode getHead() {
        return head;
    }

    public boolean tambahKode(String kode) {
        if (adaKode(kode)) {
            return false;
        }
        NodeKode baru = new NodeKode(kode);
        if (head == null) {
            head = baru;
            tail = baru;
        } else {
            tail.next = baru;
            tail = baru;
        }
        size++;
        return true;
    }

    public boolean adaKode(String kode) {
        NodeKode bantu = head;
        while (bantu != null) {
            if (bantu.kode.equalsIgnoreCase(kode)) {
                return true;
            }
            bantu = bantu.next;
        }
        return false;
    }

    public boolean hapusKode(String kode) {
        if (head == null) {
            return false;
        }
        if (head.kode.equalsIgnoreCase(kode)) {
            head = head.next;
            if (head == null) {
                tail = null;
            }
            size--;
            return true;
        }
        NodeKode sebelum = head;
        while (sebelum.next != null) {
            if (sebelum.next.kode.equalsIgnoreCase(kode)) {
                if (sebelum.next == tail) {
                    tail = sebelum;
                }
                sebelum.next = sebelum.next.next;
                size--;
                return true;
            }
            sebelum = sebelum.next;
        }
        return false;
    }

    public String toString() {
        String hasil = "";
        NodeKode bantu = head;
        while (bantu != null) {
            hasil = hasil + bantu.kode;
            if (bantu.next != null) {
                hasil = hasil + ", ";
            }
            bantu = bantu.next;
        }
        return hasil;
    }
}