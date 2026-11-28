package ohz1s7;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst implements ce98vs.W7Cnq5 {
    public final List njNibPNp;

    public AAnYcst(List list) {
        this.njNibPNp = Collections.unmodifiableList(list);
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
}
