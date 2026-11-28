package Re;

import Ho.AAnYcst;
import X9.JQAVH;
import X9.N1vNRFSd;
import android.app.Application;
import net.one97.paytm.moneytransfer.collect.viewmodel.PaymentRequestVM;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR implements N1vNRFSd {
    public final JQAVH aXYSYCVY;
    public final JQAVH eLbhX59K;
    public final JQAVH ivfTYNl;
    public final JQAVH osx7Pl0E;
    public final JQAVH zDWsfFRp;

    public MY3jR(JQAVH jqavh, JQAVH jqavh2, JQAVH jqavh3, JQAVH jqavh4, JQAVH jqavh5) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
        this.zDWsfFRp = jqavh3;
        this.ivfTYNl = jqavh4;
        this.osx7Pl0E = jqavh5;
    }

    public static PaymentRequestVM eLbhX59K(p270ip.MY3jR mY3jR, AAnYcst aAnYcst, p630uk.MY3jR mY3jR2, Me.AAnYcst aAnYcst2, Application application) {
        return new PaymentRequestVM(mY3jR, aAnYcst, mY3jR2, aAnYcst2, application);
    }

    public static MY3jR eszJ2B0a(JQAVH jqavh, JQAVH jqavh2, JQAVH jqavh3, JQAVH jqavh4, JQAVH jqavh5) {
        return new MY3jR(jqavh, jqavh2, jqavh3, jqavh4, jqavh5);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public PaymentRequestVM get() {
        return eLbhX59K((p270ip.MY3jR) this.aXYSYCVY.get(), (AAnYcst) this.eLbhX59K.get(), (p630uk.MY3jR) this.zDWsfFRp.get(), (Me.AAnYcst) this.ivfTYNl.get(), (Application) this.osx7Pl0E.get());
    }
}
