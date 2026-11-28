package androidx.work;

import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class ZKBAd {
    public static final PGzD6265 eLbhX59K(final QChIE25g tracer, final String label, final Executor executor, final Function0 block) {
        Intrinsics.checkNotNullParameter(tracer, "tracer");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(block, "block");
        final androidx.lifecycle.AfGFIA afGFIA = new androidx.lifecycle.AfGFIA(PGzD6265.aXYSYCVY);
        kh5243.N1vNRFSd n1vNRFSdEszJ2B0a = androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: androidx.work.ItX6BnZf
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                return ZKBAd.zDWsfFRp(executor, tracer, label, block, afGFIA, mY3jR);
            }
        });
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdEszJ2B0a, "getFuture { completer ->…}\n            }\n        }");
        return new AliKj1I(afGFIA, n1vNRFSdEszJ2B0a);
    }

    public static final void ivfTYNl(QChIE25g qChIE25g, String str, Function0 function0, androidx.lifecycle.AfGFIA afGFIA, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        boolean zIsEnabled = qChIE25g.isEnabled();
        if (zIsEnabled) {
            try {
                qChIE25g.eszJ2B0a(str);
            } catch (Throwable th2) {
                if (zIsEnabled) {
                    qChIE25g.zDWsfFRp();
                }
                throw th2;
            }
        }
        try {
            function0.invoke();
            PGzD6265.AAnYcst.RFQ3AA8 rfq3aa8 = PGzD6265.eszJ2B0a;
            afGFIA.postValue(rfq3aa8);
            mY3jR.eLbhX59K(rfq3aa8);
        } catch (Throwable th3) {
            afGFIA.postValue(new PGzD6265.AAnYcst.MY3jR(th3));
            mY3jR.osx7Pl0E(th3);
        }
        Unit unit = Unit.INSTANCE;
        if (zIsEnabled) {
            qChIE25g.zDWsfFRp();
        }
    }

    public static final Unit zDWsfFRp(Executor executor, final QChIE25g qChIE25g, final String str, final Function0 function0, final androidx.lifecycle.AfGFIA afGFIA, final androidx.concurrent.futures.RFQ3AA8.MY3jR completer) {
        Intrinsics.checkNotNullParameter(completer, "completer");
        executor.execute(new Runnable() { // from class: androidx.work.GMtmhHQ
            @Override // java.lang.Runnable
            public final void run() {
                ZKBAd.ivfTYNl(qChIE25g, str, function0, afGFIA, completer);
            }
        });
        return Unit.INSTANCE;
    }
}
