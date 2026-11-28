package Qa;

import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class HicDZW<T> implements Lx1jI {
    public static HicDZW aXYSYCVY(Callable callable) {
        Objects.requireNonNull(callable, "callable is null");
        return Za.MY3jR.q1ORKN(new Wa.MY3jR(callable));
    }

    public abstract void eLbhX59K(JQAVH jqavh);

    @Override // Qa.Lx1jI
    public final void eszJ2B0a(JQAVH jqavh) {
        Objects.requireNonNull(jqavh, "observer is null");
        JQAVH jqavhOyaOvpOs = Za.MY3jR.oyaOvpOs(this, jqavh);
        Objects.requireNonNull(jqavhOyaOvpOs, "The RxJavaPlugins.onSubscribe hook returned a null MaybeObserver. Please check the handler provided to RxJavaPlugins.setOnMaybeSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            eLbhX59K(jqavhOyaOvpOs);
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th2) {
            Sa.AAnYcst.aXYSYCVY(th2);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th2);
            throw nullPointerException;
        }
    }
}
