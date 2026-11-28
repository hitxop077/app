package fn9tk1;

import ce98vs.W7Cnq5;
import java.util.Collections;
import java.util.List;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w implements W7Cnq5 {
    public final List njNibPNp;
    public final List vo5p9AUA;

    public LNd998w(List list, List list2) {
        this.njNibPNp = list;
        this.vo5p9AUA = list2;
    }

    @Override // ce98vs.W7Cnq5
    public int dUI84(long j10) {
        int iZDWsfFRp = YcaGN.zDWsfFRp(this.vo5p9AUA, Long.valueOf(j10), false, false);
        if (iZDWsfFRp < this.vo5p9AUA.size()) {
            return iZDWsfFRp;
        }
        return -1;
    }

    @Override // ce98vs.W7Cnq5
    public long eszJ2B0a(int i10) {
        t3jmd7k.MY3jR.eszJ2B0a(i10 >= 0);
        t3jmd7k.MY3jR.eszJ2B0a(i10 < this.vo5p9AUA.size());
        return ((Long) this.vo5p9AUA.get(i10)).longValue();
    }

    @Override // ce98vs.W7Cnq5
    public List oZ7qYn(long j10) {
        int iOsx7Pl0E = YcaGN.osx7Pl0E(this.vo5p9AUA, Long.valueOf(j10), true, false);
        return iOsx7Pl0E == -1 ? Collections.EMPTY_LIST : (List) this.njNibPNp.get(iOsx7Pl0E);
    }

    @Override // ce98vs.W7Cnq5
    public int osx7Pl0E() {
        return this.vo5p9AUA.size();
    }
}
