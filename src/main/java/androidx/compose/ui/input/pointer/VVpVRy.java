package androidx.compose.ui.input.pointer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class VVpVRy {
    public static final int aXYSYCVY = androidx.compose.runtime.collection.AAnYcst.zYD7SXW6;
    public final androidx.compose.runtime.collection.AAnYcst eszJ2B0a = new androidx.compose.runtime.collection.AAnYcst(new Bv3FS[16], 0);

    public void aXYSYCVY(W7Cnq5 w7Cnq5) {
        int iBsO5Vo = this.eszJ2B0a.bsO5Vo();
        while (true) {
            iBsO5Vo--;
            if (-1 >= iBsO5Vo) {
                return;
            }
            if (((Bv3FS) this.eszJ2B0a.oyaOvpOs()[iBsO5Vo]).q1ORKN().dUI84()) {
                this.eszJ2B0a.jdF33N(iBsO5Vo);
            }
        }
    }

    public final androidx.compose.runtime.collection.AAnYcst dUI84() {
        return this.eszJ2B0a;
    }

    public final void eLbhX59K() {
        this.eszJ2B0a.q1ORKN();
    }

    public boolean eszJ2B0a(androidx.collection.Jg4Z0Io9 jg4Z0Io9, androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io10, W7Cnq5 w7Cnq5, boolean z10) {
        androidx.compose.runtime.collection.AAnYcst aAnYcst = this.eszJ2B0a;
        int iBsO5Vo = aAnYcst.bsO5Vo();
        if (iBsO5Vo <= 0) {
            return false;
        }
        Object[] objArrOyaOvpOs = aAnYcst.oyaOvpOs();
        int i10 = 0;
        boolean z11 = false;
        do {
            z11 = ((Bv3FS) objArrOyaOvpOs[i10]).eszJ2B0a(jg4Z0Io9, jg4Z0Io10, w7Cnq5, z10) || z11;
            i10++;
        } while (i10 < iBsO5Vo);
        return z11;
    }

    public boolean ivfTYNl(W7Cnq5 w7Cnq5) {
        androidx.compose.runtime.collection.AAnYcst aAnYcst = this.eszJ2B0a;
        int iBsO5Vo = aAnYcst.bsO5Vo();
        boolean z10 = false;
        if (iBsO5Vo > 0) {
            Object[] objArrOyaOvpOs = aAnYcst.oyaOvpOs();
            int i10 = 0;
            boolean z11 = false;
            do {
                z11 = ((Bv3FS) objArrOyaOvpOs[i10]).ivfTYNl(w7Cnq5) || z11;
                i10++;
            } while (i10 < iBsO5Vo);
            z10 = z11;
        }
        aXYSYCVY(w7Cnq5);
        return z10;
    }

    public final void oZ7qYn() {
        int i10 = 0;
        while (i10 < this.eszJ2B0a.bsO5Vo()) {
            Bv3FS bv3FS = (Bv3FS) this.eszJ2B0a.oyaOvpOs()[i10];
            if (bv3FS.qLLw0g().aaT6EaG()) {
                i10++;
                bv3FS.oZ7qYn();
            } else {
                bv3FS.zDWsfFRp();
                this.eszJ2B0a.jdF33N(i10);
            }
        }
    }

    public boolean osx7Pl0E(androidx.collection.Jg4Z0Io9 jg4Z0Io9, androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io10, W7Cnq5 w7Cnq5, boolean z10) {
        androidx.compose.runtime.collection.AAnYcst aAnYcst = this.eszJ2B0a;
        int iBsO5Vo = aAnYcst.bsO5Vo();
        if (iBsO5Vo <= 0) {
            return false;
        }
        Object[] objArrOyaOvpOs = aAnYcst.oyaOvpOs();
        int i10 = 0;
        boolean z11 = false;
        do {
            z11 = ((Bv3FS) objArrOyaOvpOs[i10]).osx7Pl0E(jg4Z0Io9, jg4Z0Io10, w7Cnq5, z10) || z11;
            i10++;
        } while (i10 < iBsO5Vo);
        return z11;
    }

    public void rjljd6i(long j10, androidx.collection.AfGFIA afGFIA) {
        androidx.compose.runtime.collection.AAnYcst aAnYcst = this.eszJ2B0a;
        int iBsO5Vo = aAnYcst.bsO5Vo();
        if (iBsO5Vo > 0) {
            Object[] objArrOyaOvpOs = aAnYcst.oyaOvpOs();
            int i10 = 0;
            do {
                ((Bv3FS) objArrOyaOvpOs[i10]).rjljd6i(j10, afGFIA);
                i10++;
            } while (i10 < iBsO5Vo);
        }
    }

    public void zDWsfFRp() {
        androidx.compose.runtime.collection.AAnYcst aAnYcst = this.eszJ2B0a;
        int iBsO5Vo = aAnYcst.bsO5Vo();
        if (iBsO5Vo > 0) {
            Object[] objArrOyaOvpOs = aAnYcst.oyaOvpOs();
            int i10 = 0;
            do {
                ((Bv3FS) objArrOyaOvpOs[i10]).zDWsfFRp();
                i10++;
            } while (i10 < iBsO5Vo);
        }
    }
}
