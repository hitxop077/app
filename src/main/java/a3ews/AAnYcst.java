package a3ews;

import ce98vs.W7Cnq5;
import java.util.Collections;
import java.util.List;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst implements W7Cnq5 {
    public final ce98vs.AAnYcst[] njNibPNp;
    public final long[] vo5p9AUA;

    public AAnYcst(ce98vs.AAnYcst[] aAnYcstArr, long[] jArr) {
        this.njNibPNp = aAnYcstArr;
        this.vo5p9AUA = jArr;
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
        t3jmd7k.MY3jR.eszJ2B0a(i10 >= 0);
        t3jmd7k.MY3jR.eszJ2B0a(i10 < this.vo5p9AUA.length);
        return this.vo5p9AUA[i10];
    }

    @Override // ce98vs.W7Cnq5
    public List oZ7qYn(long j10) {
        ce98vs.AAnYcst aAnYcst;
        int iRjljd6i = YcaGN.rjljd6i(this.vo5p9AUA, j10, true, false);
        return (iRjljd6i == -1 || (aAnYcst = this.njNibPNp[iRjljd6i]) == ce98vs.AAnYcst.lw3QOa) ? Collections.EMPTY_LIST : Collections.singletonList(aAnYcst);
    }

    @Override // ce98vs.W7Cnq5
    public int osx7Pl0E() {
        return this.vo5p9AUA.length;
    }
}
