package su;

import Qa.Bv3FS;
import Qa.Gyx10a;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class W7Cnq5 implements retrofit2.N1vNRFSd {
    public final Gyx10a aXYSYCVY;
    public final boolean dUI84;
    public final boolean eLbhX59K;
    public final Type eszJ2B0a;
    public final boolean ivfTYNl;
    public final boolean oZ7qYn;
    public final boolean osx7Pl0E;
    public final boolean rjljd6i;
    public final boolean zDWsfFRp;

    public W7Cnq5(Type type, Gyx10a gyx10a, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16) {
        this.eszJ2B0a = type;
        this.aXYSYCVY = gyx10a;
        this.eLbhX59K = z10;
        this.zDWsfFRp = z11;
        this.ivfTYNl = z12;
        this.osx7Pl0E = z13;
        this.dUI84 = z14;
        this.oZ7qYn = z15;
        this.rjljd6i = z16;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0028  */
    /* JADX WARN: Code duplicated, block: B:18:0x0030  */
    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    /* JADX WARN: Code duplicated, block: B:22:0x003b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0040  */
    /* JADX WARN: Code duplicated, block: B:26:0x0044  */
    /* JADX WARN: Code duplicated, block: B:28:0x0049  */
    /* JADX WARN: Code duplicated, block: B:30:0x004d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0052  */
    @Override // retrofit2.N1vNRFSd
    public Object aXYSYCVY(retrofit2.LNd998w lNd998w) {
        Bv3FS mY3jR;
        Gyx10a gyx10a;
        Bv3FS aAnYcst = this.eLbhX59K ? new AAnYcst(lNd998w) : new RFQ3AA8(lNd998w);
        if (!this.zDWsfFRp) {
            if (this.ivfTYNl) {
                mY3jR = new MY3jR(aAnYcst);
            }
            gyx10a = this.aXYSYCVY;
            if (gyx10a != null) {
                aAnYcst = aAnYcst.oyaOvpOs(gyx10a);
            }
            if (this.osx7Pl0E) {
                return aAnYcst.n84TFkA9(Qa.MY3jR.LATEST);
            }
            if (this.dUI84) {
                return aAnYcst.yxejkub();
            }
            if (this.oZ7qYn) {
                return aAnYcst.uYRSwDm();
            }
            return this.rjljd6i ? aAnYcst.zPJpxWz() : Za.MY3jR.uTIfLNK0(aAnYcst);
        }
        mY3jR = new XbU7b(aAnYcst);
        aAnYcst = mY3jR;
        gyx10a = this.aXYSYCVY;
        if (gyx10a != null) {
            aAnYcst = aAnYcst.oyaOvpOs(gyx10a);
        }
        if (this.osx7Pl0E) {
            return aAnYcst.n84TFkA9(Qa.MY3jR.LATEST);
        }
        if (this.dUI84) {
            return aAnYcst.yxejkub();
        }
        if (this.oZ7qYn) {
            return aAnYcst.uYRSwDm();
        }
        if (this.rjljd6i) {
        }
    }

    @Override // retrofit2.N1vNRFSd
    public Type eszJ2B0a() {
        return this.eszJ2B0a;
    }
}
