package androidx.work;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AL02fFI {
    public static final void dUI84(AtomicBoolean atomicBoolean) {
        atomicBoolean.set(true);
    }

    public static final kh5243.N1vNRFSd ivfTYNl(final Executor executor, final Function0 function0) {
        kh5243.N1vNRFSd n1vNRFSdEszJ2B0a = androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: androidx.work.ECK8f
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                return AL02fFI.osx7Pl0E(executor, function0, mY3jR);
            }
        });
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdEszJ2B0a, "getFuture {\n        val …        }\n        }\n    }");
        return n1vNRFSdEszJ2B0a;
    }

    public static final void oZ7qYn(AtomicBoolean atomicBoolean, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR, Function0 function0) {
        if (atomicBoolean.get()) {
            return;
        }
        try {
            mY3jR.eLbhX59K(function0.invoke());
        } catch (Throwable th2) {
            mY3jR.osx7Pl0E(th2);
        }
    }

    public static final Unit osx7Pl0E(Executor executor, final Function0 function0, final androidx.concurrent.futures.RFQ3AA8.MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        it2.eszJ2B0a(new Runnable() { // from class: androidx.work.ZTkvew3
            @Override // java.lang.Runnable
            public final void run() {
                AL02fFI.dUI84(atomicBoolean);
            }
        }, HicDZW.INSTANCE);
        executor.execute(new Runnable() { // from class: androidx.work.ZQB7k
            @Override // java.lang.Runnable
            public final void run() {
                AL02fFI.oZ7qYn(atomicBoolean, it2, function0);
            }
        });
        return Unit.INSTANCE;
    }
}
