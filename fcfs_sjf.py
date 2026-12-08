def hitung(proses, urutan):
    t, hasil = 0, []
    for p in urutan:
        nama, at, bt = p
        t = max(t, at)
        t += bt
        tat = t - at
        wt = tat - bt
        hasil.append((nama, at, bt, t, tat, wt))
    return hasil

def fcfs(proses):
    return hitung(proses, sorted(proses, key=lambda p: p[1]))

def sjf(proses):
    sisa, urutan, t = proses[:], [], 0
    while sisa:
        siap = [p for p in sisa if p[1] <= t] or [min(sisa, key=lambda p: p[1])]
        p = min(siap, key=lambda p: (p[2], p[1]))
        t = max(t, p[1]) + p[2]
        urutan.append(p)
        sisa.remove(p)
    return hitung(proses, urutan)

def tampil(judul, hasil):
    print(f"\n{judul}")
    print("Proses AT BT CT TAT WT")
    for r in hasil:
        print(*r, sep="\t")
    print("Rata-rata WT :", sum(r[5] for r in hasil) / len(hasil))
    print("Rata-rata TAT:", sum(r[4] for r in hasil) / len(hasil))

data = [("P1", 0, 6), ("P2", 1, 8), ("P3", 2, 7), ("P4", 3, 3)]
tampil("=== FCFS ===", fcfs(data))
tampil("=== SJF ===", sjf(data))