import java.util.*;

public class SimulasiPenjadwalan {

    static class Proses {
        String nama;
        int at, bt, ct, tat, wt;

        Proses(String nama, int at, int bt) {
            this.nama = nama;
            this.at = at;
            this.bt = bt;
        }
    }

    static void hitung(List<Proses> urutan) {
        int t = 0;
        for (Proses p : urutan) {
            t = Math.max(t, p.at);   
            t += p.bt;
            p.ct = t;
            p.tat = p.ct - p.at;
            p.wt = p.tat - p.bt;
        }
    }

    static List<Proses> fcfs(List<Proses> data) {
        List<Proses> urutan = new ArrayList<>(data);
        urutan.sort(Comparator.comparingInt(p -> p.at));
        hitung(urutan);
        return urutan;
    }

    static List<Proses> sjf(List<Proses> data) {
        List<Proses> sisa = new ArrayList<>(data);
        List<Proses> urutan = new ArrayList<>();
        int t = 0;
        while (!sisa.isEmpty()) {
            List<Proses> siap = new ArrayList<>();
            for (Proses p : sisa) {
                if (p.at <= t) siap.add(p);
            }
            if (siap.isEmpty()) {   
                Proses awal = Collections.min(sisa, Comparator.comparingInt(p -> p.at));
                siap.add(awal);
            }
            
            Proses pilih = Collections.min(siap,
                    Comparator.comparingInt((Proses p) -> p.bt).thenComparingInt(p -> p.at));
            t = Math.max(t, pilih.at) + pilih.bt;
            urutan.add(pilih);
            sisa.remove(pilih);
        }
        hitung(urutan);
        return urutan;
    }

    static void tampil(String judul, List<Proses> hasil) {
        System.out.println("\n" + judul);
        System.out.println("Proses\tAT\tBT\tCT\tTAT\tWT");
        double totalWT = 0, totalTAT = 0;
        for (Proses p : hasil) {
            System.out.println(p.nama + "\t" + p.at + "\t" + p.bt + "\t"
                    + p.ct + "\t" + p.tat + "\t" + p.wt);
            totalWT += p.wt;
            totalTAT += p.tat;
        }
        System.out.printf("Rata-rata WT  : %.2f%n", totalWT / hasil.size());
        System.out.printf("Rata-rata TAT : %.2f%n", totalTAT / hasil.size());
    }

    public static void main(String[] args) {
        List<Proses> data = Arrays.asList(
                new Proses("P1", 0, 6),
                new Proses("P2", 1, 8),
                new Proses("P3", 2, 7),
                new Proses("P4", 3, 3));

        tampil("=== FCFS ===", fcfs(data));
        tampil("=== SJF ===", sjf(data));
    }
}