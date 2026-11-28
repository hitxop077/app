package decofa;

import ce98vs.W7Cnq5;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst implements W7Cnq5 {
    public static final AAnYcst vo5p9AUA = new AAnYcst();
    public final List njNibPNp;

    public AAnYcst(ce98vs.AAnYcst aAnYcst) {
        this.njNibPNp = Collections.singletonList(aAnYcst);
    }

    @Override // ce98vs.W7Cnq5
    public int dUI84(long j10) {
        return j10 < 0 ? 0 : -1;
    }

    @Override // ce98vs.W7Cnq5
    public long eszJ2B0a(int i10) {
        t3jmd7k.MY3jR.eszJ2B0a(i10 == 0);
        return 0L;
    }

    @Override // ce98vs.W7Cnq5
    public List oZ7qYn(long j10) {
        return j10 >= 0 ? this.njNibPNp : Collections.EMPTY_LIST;
    }

    @Override // ce98vs.W7Cnq5
    public int osx7Pl0E() {
        return 1;
    }

    public AAnYcst() {
        this.njNibPNp = Collections.EMPTY_LIST;
    }
}
