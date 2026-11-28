package Qa;

import androidx.compose.ui.graphics.vector.aVy.lOwuPvixBgDWa;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class NUIvmoc<T> implements Jg4Z0Io9 {
    public static NUIvmoc aXYSYCVY(JmXmcSi jmXmcSi) {
        Objects.requireNonNull(jmXmcSi, "source is null");
        return Za.MY3jR.uYRSwDm(new p269io.reactivex.rxjava3.internal.operators.single.MY3jR(jmXmcSi));
    }

    public static NUIvmoc eLbhX59K(Callable callable) {
        Objects.requireNonNull(callable, "callable is null");
        return Za.MY3jR.uYRSwDm(new p269io.reactivex.rxjava3.internal.operators.single.AAnYcst(callable));
    }

    public abstract void dUI84(AXWzg4r aXWzg4r);

    @Override // Qa.Jg4Z0Io9
    public final void eszJ2B0a(AXWzg4r aXWzg4r) {
        Objects.requireNonNull(aXWzg4r, "observer is null");
        AXWzg4r aXWzg4rBsO5Vo = Za.MY3jR.bsO5Vo(this, aXWzg4r);
        Objects.requireNonNull(aXWzg4rBsO5Vo, "The RxJavaPlugins.onSubscribe hook returned a null SingleObserver. Please check the handler provided to RxJavaPlugins.setOnSingleSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            dUI84(aXWzg4rBsO5Vo);
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th2) {
            Sa.AAnYcst.aXYSYCVY(th2);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th2);
            throw nullPointerException;
        }
    }

    public final Ra.RFQ3AA8 ivfTYNl() {
        return osx7Pl0E(Va.MY3jR.eszJ2B0a(), Va.MY3jR.osx7Pl0E);
    }

    public final NUIvmoc oZ7qYn(Gyx10a gyx10a) {
        Objects.requireNonNull(gyx10a, "scheduler is null");
        return Za.MY3jR.uYRSwDm(new p269io.reactivex.rxjava3.internal.operators.single.LNd998w(this, gyx10a));
    }

    public final AXWzg4r rjljd6i(AXWzg4r aXWzg4r) {
        eszJ2B0a(aXWzg4r);
        return aXWzg4r;
    }

    public final NUIvmoc zDWsfFRp(Gyx10a gyx10a) {
        Objects.requireNonNull(gyx10a, "scheduler is null");
        return Za.MY3jR.uYRSwDm(new p269io.reactivex.rxjava3.internal.operators.single.RFQ3AA8(this, gyx10a));
    }

    public final Ra.RFQ3AA8 osx7Pl0E(Ta.LNd998w lNd998w, Ta.LNd998w lNd998w2) {
        Objects.requireNonNull(lNd998w, "onSuccess is null");
        Objects.requireNonNull(lNd998w2, lOwuPvixBgDWa.RWowFJTOd);
        p269io.reactivex.rxjava3.internal.observers.RFQ3AA8 rfq3aa8 = new p269io.reactivex.rxjava3.internal.observers.RFQ3AA8(lNd998w, lNd998w2);
        eszJ2B0a(rfq3aa8);
        return rfq3aa8;
    }
}
