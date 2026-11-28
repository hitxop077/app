package androidx.biometric;

import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.ZKBAd;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class BiometricViewModel extends Q5YIo {
    public AfGFIA aunfN;
    public boolean bBHqyf;
    public AfGFIA cOkM2;
    public boolean ca3iT;
    public h2jhy0.AAnYcst fdmP9GD;
    public N1vNRFSd.LNd998w gmzPK;
    public boolean i2VlO;
    public AfGFIA lw3QOa;
    public AfGFIA lxTJQA;
    public AfGFIA nhkrxQ;
    public Executor njNibPNp;
    public CharSequence pz7TsV;
    public AfGFIA qLTwSRg;
    public AfGFIA sRtu3PUY;
    public N1vNRFSd.MY3jR vo5p9AUA;
    public DialogInterface.OnClickListener vskcqLTQ;
    public androidx.biometric.MY3jR xINpNt2d;
    public boolean xnFvJEz;
    public AfGFIA ytgMq;
    public N1vNRFSd.RFQ3AA8 zYD7SXW6;
    public boolean zigsCJW;
    public int dNE3s = 0;
    public boolean kEFka3 = true;
    public int gzG2nSGx = 0;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends androidx.biometric.MY3jR.LNd998w {
        public final WeakReference eszJ2B0a;

        public AAnYcst(BiometricViewModel biometricViewModel) {
            this.eszJ2B0a = new WeakReference(biometricViewModel);
        }

        @Override // androidx.biometric.MY3jR.LNd998w
        public void aXYSYCVY() {
            if (this.eszJ2B0a.get() == null || !((BiometricViewModel) this.eszJ2B0a.get()).xaBTL6e()) {
                return;
            }
            ((BiometricViewModel) this.eszJ2B0a.get()).m8rcW6(true);
        }

        @Override // androidx.biometric.MY3jR.LNd998w
        public void eLbhX59K(CharSequence charSequence) {
            if (this.eszJ2B0a.get() != null) {
                ((BiometricViewModel) this.eszJ2B0a.get()).lJEvO(charSequence);
            }
        }

        @Override // androidx.biometric.MY3jR.LNd998w
        public void eszJ2B0a(int i10, CharSequence charSequence) {
            if (this.eszJ2B0a.get() == null || ((BiometricViewModel) this.eszJ2B0a.get()).lLajV96G() || !((BiometricViewModel) this.eszJ2B0a.get()).xaBTL6e()) {
                return;
            }
            ((BiometricViewModel) this.eszJ2B0a.get()).hOufK(new h2jhy0.MY3jR(i10, charSequence));
        }

        @Override // androidx.biometric.MY3jR.LNd998w
        public void zDWsfFRp(N1vNRFSd.AAnYcst aAnYcst) {
            if (this.eszJ2B0a.get() == null || !((BiometricViewModel) this.eszJ2B0a.get()).xaBTL6e()) {
                return;
            }
            if (aAnYcst.eszJ2B0a() == -1) {
                aAnYcst = new N1vNRFSd.AAnYcst(aAnYcst.aXYSYCVY(), ((BiometricViewModel) this.eszJ2B0a.get()).bbHLTg0());
            }
            ((BiometricViewModel) this.eszJ2B0a.get()).nTsRtF9(aAnYcst);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w implements DialogInterface.OnClickListener {
        public final WeakReference njNibPNp;

        public LNd998w(BiometricViewModel biometricViewModel) {
            this.njNibPNp = new WeakReference(biometricViewModel);
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            if (this.njNibPNp.get() != null) {
                ((BiometricViewModel) this.njNibPNp.get()).aJzbOa5L(true);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends N1vNRFSd.MY3jR {
        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 implements Executor {
        public final Handler njNibPNp = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.njNibPNp.post(runnable);
        }
    }

    public static void mtvoSHYx(AfGFIA afGFIA, Object obj) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            afGFIA.setValue(obj);
        } else {
            afGFIA.postValue(obj);
        }
    }

    public void aJzbOa5L(boolean z10) {
        if (this.qLTwSRg == null) {
            this.qLTwSRg = new AfGFIA();
        }
        mtvoSHYx(this.qLTwSRg, Boolean.valueOf(z10));
    }

    public boolean aaT6EaG() {
        return this.i2VlO;
    }

    public void ahxwvx7(int i10) {
        this.gzG2nSGx = i10;
    }

    public int bbHLTg0() {
        int iHdY4U1I = hdY4U1I();
        return (!androidx.biometric.AAnYcst.zDWsfFRp(iHdY4U1I) || androidx.biometric.AAnYcst.eLbhX59K(iHdY4U1I)) ? -1 : 2;
    }

    public void cS1hSU() {
        this.vo5p9AUA = null;
    }

    public boolean dQccS3() {
        return this.xnFvJEz;
    }

    public void eGN7m5(Executor executor) {
        this.njNibPNp = executor;
    }

    public void eeGvX4e(N1vNRFSd.RFQ3AA8 rfq3aa8) {
        this.zYD7SXW6 = rfq3aa8;
    }

    public ZKBAd fxjjp3L() {
        if (this.lw3QOa == null) {
            this.lw3QOa = new AfGFIA();
        }
        return this.lw3QOa;
    }

    public void gUh8W(int i10) {
        this.dNE3s = i10;
    }

    public void hOufK(h2jhy0.MY3jR mY3jR) {
        if (this.sRtu3PUY == null) {
            this.sRtu3PUY = new AfGFIA();
        }
        mtvoSHYx(this.sRtu3PUY, mY3jR);
    }

    public int hdY4U1I() {
        N1vNRFSd.LNd998w lNd998w = this.gmzPK;
        if (lNd998w != null) {
            return androidx.biometric.AAnYcst.aXYSYCVY(lNd998w, this.zYD7SXW6);
        }
        return 0;
    }

    public CharSequence hk3cm() {
        N1vNRFSd.LNd998w lNd998w = this.gmzPK;
        if (lNd998w != null) {
            return lNd998w.aXYSYCVY();
        }
        return null;
    }

    public Executor i8UtiT() {
        Executor executor = this.njNibPNp;
        return executor != null ? executor : new RFQ3AA8();
    }

    public void jcL6PiUV(CharSequence charSequence) {
        if (this.lxTJQA == null) {
            this.lxTJQA = new AfGFIA();
        }
        mtvoSHYx(this.lxTJQA, charSequence);
    }

    public CharSequence kHUok5hr() {
        N1vNRFSd.LNd998w lNd998w = this.gmzPK;
        if (lNd998w != null) {
            return lNd998w.zDWsfFRp();
        }
        return null;
    }

    public void kYt7w(N1vNRFSd.MY3jR mY3jR) {
        this.vo5p9AUA = mY3jR;
    }

    public void kwniG(boolean z10) {
        this.ca3iT = z10;
    }

    public boolean lAA5v0F() {
        N1vNRFSd.LNd998w lNd998w = this.gmzPK;
        return lNd998w == null || lNd998w.osx7Pl0E();
    }

    public void lJEvO(CharSequence charSequence) {
        if (this.ytgMq == null) {
            this.ytgMq = new AfGFIA();
        }
        mtvoSHYx(this.ytgMq, charSequence);
    }

    public boolean lLajV96G() {
        return this.ca3iT;
    }

    public boolean lRish() {
        return this.bBHqyf;
    }

    public void m8rcW6(boolean z10) {
        if (this.lw3QOa == null) {
            this.lw3QOa = new AfGFIA();
        }
        mtvoSHYx(this.lw3QOa, Boolean.valueOf(z10));
    }

    public CharSequence mO2eijT() {
        CharSequence charSequence = this.pz7TsV;
        if (charSequence != null) {
            return charSequence;
        }
        N1vNRFSd.LNd998w lNd998w = this.gmzPK;
        if (lNd998w != null) {
            return lNd998w.eLbhX59K();
        }
        return null;
    }

    public void mbqfW(boolean z10) {
        this.xnFvJEz = z10;
    }

    public ZKBAd mdZSo() {
        if (this.ytgMq == null) {
            this.ytgMq = new AfGFIA();
        }
        return this.ytgMq;
    }

    public void mnnFu(int i10) {
        if (this.aunfN == null) {
            this.aunfN = new AfGFIA();
        }
        mtvoSHYx(this.aunfN, Integer.valueOf(i10));
    }

    public void mpAwBV(N1vNRFSd.LNd998w lNd998w) {
        this.gmzPK = lNd998w;
    }

    public int n40GqHTQ() {
        return this.dNE3s;
    }

    public void nTsRtF9(N1vNRFSd.AAnYcst aAnYcst) {
        if (this.cOkM2 == null) {
            this.cOkM2 = new AfGFIA();
        }
        mtvoSHYx(this.cOkM2, aAnYcst);
    }

    public void o8XBpFs(boolean z10) {
        if (this.nhkrxQ == null) {
            this.nhkrxQ = new AfGFIA();
        }
        mtvoSHYx(this.nhkrxQ, Boolean.valueOf(z10));
    }

    public ZKBAd p5ixf7A() {
        if (this.lxTJQA == null) {
            this.lxTJQA = new AfGFIA();
        }
        return this.lxTJQA;
    }

    public ZKBAd pRC4y() {
        if (this.cOkM2 == null) {
            this.cOkM2 = new AfGFIA();
        }
        return this.cOkM2;
    }

    public int pYrsb() {
        return this.gzG2nSGx;
    }

    public androidx.biometric.MY3jR q621agW() {
        if (this.xINpNt2d == null) {
            this.xINpNt2d = new androidx.biometric.MY3jR(new AAnYcst(this));
        }
        return this.xINpNt2d;
    }

    public ZKBAd rGuJugJ() {
        if (this.qLTwSRg == null) {
            this.qLTwSRg = new AfGFIA();
        }
        return this.qLTwSRg;
    }

    public void rJZoEBN(boolean z10) {
        this.zigsCJW = z10;
    }

    public boolean rOicYIrx() {
        return this.kEFka3;
    }

    public ZKBAd t6NhO2() {
        if (this.aunfN == null) {
            this.aunfN = new AfGFIA();
        }
        return this.aunfN;
    }

    public void uGNMI(boolean z10) {
        this.bBHqyf = z10;
    }

    public h2jhy0.AAnYcst ueK9oLv() {
        if (this.fdmP9GD == null) {
            this.fdmP9GD = new h2jhy0.AAnYcst();
        }
        return this.fdmP9GD;
    }

    public N1vNRFSd.MY3jR vY04b() {
        if (this.vo5p9AUA == null) {
            this.vo5p9AUA = new MY3jR();
        }
        return this.vo5p9AUA;
    }

    public N1vNRFSd.RFQ3AA8 vZ7b2() {
        return this.zYD7SXW6;
    }

    public ZKBAd vtWRdB6() {
        if (this.nhkrxQ == null) {
            this.nhkrxQ = new AfGFIA();
        }
        return this.nhkrxQ;
    }

    public AfGFIA wsnPLH() {
        if (this.sRtu3PUY == null) {
            this.sRtu3PUY = new AfGFIA();
        }
        return this.sRtu3PUY;
    }

    public boolean xaBTL6e() {
        return this.zigsCJW;
    }

    public void ygu2r(CharSequence charSequence) {
        this.pz7TsV = charSequence;
    }

    public void ytuWpJ(boolean z10) {
        this.i2VlO = z10;
    }

    public CharSequence zY0gbzI() {
        N1vNRFSd.LNd998w lNd998w = this.gmzPK;
        if (lNd998w != null) {
            return lNd998w.ivfTYNl();
        }
        return null;
    }

    public DialogInterface.OnClickListener znIff() {
        if (this.vskcqLTQ == null) {
            this.vskcqLTQ = new LNd998w(this);
        }
        return this.vskcqLTQ;
    }

    public void zqwV0(boolean z10) {
        this.kEFka3 = z10;
    }
}
