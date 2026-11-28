package ce98vs;

import java.util.List;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class VVpVRy extends btej7.GU39Hcg implements W7Cnq5 {
    public long xINpNt2d;
    public W7Cnq5 zYD7SXW6;

    @Override // ce98vs.W7Cnq5
    public int dUI84(long j10) {
        return ((W7Cnq5) t3jmd7k.MY3jR.ivfTYNl(this.zYD7SXW6)).dUI84(j10 - this.xINpNt2d);
    }

    @Override // ce98vs.W7Cnq5
    public long eszJ2B0a(int i10) {
        return ((W7Cnq5) t3jmd7k.MY3jR.ivfTYNl(this.zYD7SXW6)).eszJ2B0a(i10) + this.xINpNt2d;
    }

    @Override // ce98vs.W7Cnq5
    public List oZ7qYn(long j10) {
        return ((W7Cnq5) t3jmd7k.MY3jR.ivfTYNl(this.zYD7SXW6)).oZ7qYn(j10 - this.xINpNt2d);
    }

    @Override // ce98vs.W7Cnq5
    public int osx7Pl0E() {
        return ((W7Cnq5) t3jmd7k.MY3jR.ivfTYNl(this.zYD7SXW6)).osx7Pl0E();
    }

    public void oyaOvpOs(long j10, W7Cnq5 w7Cnq5, long j11) {
        this.vo5p9AUA = j10;
        this.zYD7SXW6 = w7Cnq5;
        if (j11 != LongCompanionObject.MAX_VALUE) {
            j10 = j11;
        }
        this.xINpNt2d = j10;
    }

    @Override // btej7.MY3jR
    public void zPJpxWz() {
        super.zPJpxWz();
        this.zYD7SXW6 = null;
    }
}
