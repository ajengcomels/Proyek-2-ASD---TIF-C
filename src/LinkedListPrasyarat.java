public class LinkedListPrasyarat {
    private NodePrasyarat head;
    private NodePrasyarat tail;
    private int size;

    public LinkedListPrasyarat() {
        head = null;
        tail = null;
        size = 0;
    }

    public int getSize() {
        return size;
    }

    public NodePrasyarat getHead() {
        return head;
    }

    public void tambahPrasyarat(String syarat, String matakuliah) {
        NodePrasyarat baru = new NodePrasyarat(syarat, matakuliah);
        if (head == null) {
            head = baru;
            tail = baru;
        } else {
            tail.next = baru;
            tail = baru;
        }
        size++;
    }

    public LinkedListKode getSyaratLangsung(String kodeMK) {
        LinkedListKode hasil = new LinkedListKode();
        NodePrasyarat bantu = head;
        while (bantu != null) {
            if (bantu.matakuliah.equalsIgnoreCase(kodeMK)) {
                hasil.tambahKode(bantu.syarat);
            }
            bantu = bantu.next;
        }
        return hasil;
    }

    public boolean punyaSyarat(String kodeMK) {
        NodePrasyarat bantu = head;
        while (bantu != null) {
            if (bantu.matakuliah.equalsIgnoreCase(kodeMK)) {
                return true;
            }
            bantu = bantu.next;
        }
        return false;
    }
}