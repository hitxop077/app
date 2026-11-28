package p136ed;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class XbU7b {
    public static RFQ3AA8 aXYSYCVY;
    public static final XbU7b eszJ2B0a = new XbU7b();
    public static final Lazy eLbhX59K = LazyKt.lazy(new Function0() { // from class: ed.LNd998w
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return XbU7b.rjljd6i();
        }
    });
    public static final Lazy zDWsfFRp = LazyKt.lazy(new Function0() { // from class: ed.N1vNRFSd
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return XbU7b.oZ7qYn();
        }
    });
    public static final int ivfTYNl = 8;

    public static final MY3jR eLbhX59K() {
        return eszJ2B0a.ivfTYNl();
    }

    public static final MY3jR oZ7qYn() {
        RFQ3AA8 rfq3aa8 = aXYSYCVY;
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mIJRDependencyHelper");
        return null;
    }

    public static final AAnYcst rjljd6i() {
        RFQ3AA8 rfq3aa8 = aXYSYCVY;
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mIJRDependencyHelper");
        return null;
    }

    public static final AAnYcst zDWsfFRp() {
        return eszJ2B0a.osx7Pl0E();
    }

    public final void dUI84(RFQ3AA8 mIJRDependencyHelper) {
        Intrinsics.checkNotNullParameter(mIJRDependencyHelper, "mIJRDependencyHelper");
        aXYSYCVY = mIJRDependencyHelper;
    }

    public final MY3jR ivfTYNl() {
        return (MY3jR) zDWsfFRp.getValue();
    }

    public final AAnYcst osx7Pl0E() {
        return (AAnYcst) eLbhX59K.getValue();
    }
}
