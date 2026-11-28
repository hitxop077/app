package Wa;

import Qa.HicDZW;
import Qa.JQAVH;
import Ra.RFQ3AA8;
import Sa.AAnYcst;
import Ta.GU39Hcg;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR extends HicDZW implements GU39Hcg {
    public final Callable njNibPNp;

    public MY3jR(Callable callable) {
        this.njNibPNp = callable;
    }

    @Override // Qa.HicDZW
    public void eLbhX59K(JQAVH jqavh) {
        RFQ3AA8 rfq3aa8Osx7Pl0E = RFQ3AA8.osx7Pl0E();
        jqavh.onSubscribe(rfq3aa8Osx7Pl0E);
        if (rfq3aa8Osx7Pl0E.isDisposed()) {
            return;
        }
        try {
            Object objCall = this.njNibPNp.call();
            if (rfq3aa8Osx7Pl0E.isDisposed()) {
                return;
            }
            if (objCall == null) {
                jqavh.onComplete();
            } else {
                jqavh.onSuccess(objCall);
            }
        } catch (Throwable th2) {
            AAnYcst.aXYSYCVY(th2);
            if (rfq3aa8Osx7Pl0E.isDisposed()) {
                Za.MY3jR.mTWLV(th2);
            } else {
                jqavh.onError(th2);
            }
        }
    }

    @Override // Ta.GU39Hcg
    public Object get() {
        return this.njNibPNp.call();
    }
}
