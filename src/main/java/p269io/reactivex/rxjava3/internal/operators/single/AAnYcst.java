package p269io.reactivex.rxjava3.internal.operators.single;

import Qa.AXWzg4r;
import Qa.NUIvmoc;
import Ra.RFQ3AA8;
import Za.MY3jR;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AAnYcst extends NUIvmoc {
    public final Callable eszJ2B0a;

    public AAnYcst(Callable callable) {
        this.eszJ2B0a = callable;
    }

    @Override // Qa.NUIvmoc
    public void dUI84(AXWzg4r aXWzg4r) {
        RFQ3AA8 rfq3aa8Osx7Pl0E = RFQ3AA8.osx7Pl0E();
        aXWzg4r.onSubscribe(rfq3aa8Osx7Pl0E);
        if (rfq3aa8Osx7Pl0E.isDisposed()) {
            return;
        }
        try {
            Object objCall = this.eszJ2B0a.call();
            Objects.requireNonNull(objCall, "The callable returned a null value");
            if (rfq3aa8Osx7Pl0E.isDisposed()) {
                return;
            }
            aXWzg4r.onSuccess(objCall);
        } catch (Throwable th2) {
            Sa.AAnYcst.aXYSYCVY(th2);
            if (rfq3aa8Osx7Pl0E.isDisposed()) {
                MY3jR.mTWLV(th2);
            } else {
                aXWzg4r.onError(th2);
            }
        }
    }
}
