public class LinkedListMK {
    private NodeMK head; 
    private NodeMK tail; 
    private int size;    

    public LinkedListMK() {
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

    public NodeMK getHead() {
        return head;
    }

    public boolean tambahMK(MataKuliah mk) {
        if (cariMK(mk.getKode()) != null) {
            return false;
        }
        NodeMK baru = new NodeMK(mk);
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

    public MataKuliah cariMK(String kode) {
        NodeMK bantu = head;
        while (bantu != null) {
            if (bantu.data.getKode().equalsIgnoreCase(kode)) {
                return bantu.data;
            }
            bantu = bantu.next;
        }
        return null;
    }

    public boolean hapusMK(String kode) {
        if (head == null) {
            return false;
        }

        if (head.data.getKode().equalsIgnoreCase(kode)) {
            head = head.next;
            if (head == null) {
                tail = null; // list jadi kosong
            }
            size--;
            return true;
        }


        NodeMK sebelum = head;
        while (sebelum.next != null) {
            if (sebelum.next.data.getKode().equalsIgnoreCase(kode)) {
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

    public void tampilSemuaMK() {
        if (head == null) {
            System.out.println("Data mata kuliah kosong.");
            return;
        }
        NodeMK bantu = head;
        int no = 1;
        while (bantu != null) {
            System.out.println(no + ". " + bantu.data);
            bantu = bantu.next;
            no++;
        }
    }
}