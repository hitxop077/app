package plmyuea;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GU39Hcg implements ce98vs.W7Cnq5 {
    public final Map gmzPK;
    public final LNd998w njNibPNp;
    public final long[] vo5p9AUA;
    public final Map xINpNt2d;
    public final Map zYD7SXW6;

    public GU39Hcg(LNd998w lNd998w, Map map, Map map2, Map map3) {
        this.njNibPNp = lNd998w;
        this.zYD7SXW6 = map2;
        this.xINpNt2d = map3;
        this.gmzPK = map != null ? Collections.unmodifiableMap(map) : Collections.EMPTY_MAP;
        this.vo5p9AUA = lNd998w.zPJpxWz();
    }

    @Override // ce98vs.W7Cnq5
    public int dUI84(long j10) {
        int iIvfTYNl = YcaGN.ivfTYNl(this.vo5p9AUA, j10, false, false);
        if (iIvfTYNl < this.vo5p9AUA.length) {
            return iIvfTYNl;
        }
        return -1;
    }

    @Override // ce98vs.W7Cnq5
    public long eszJ2B0a(int i10) {
        return this.vo5p9AUA[i10];
    }

    @Override // ce98vs.W7Cnq5
    public List oZ7qYn(long j10) {
        return this.njNibPNp.oZ7qYn(j10, this.gmzPK, this.zYD7SXW6, this.xINpNt2d);
    }

    @Override // ce98vs.W7Cnq5
    public int osx7Pl0E() {
        return this.vo5p9AUA.length;
    }
}
