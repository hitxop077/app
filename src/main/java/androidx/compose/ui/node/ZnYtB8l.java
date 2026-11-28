package androidx.compose.ui.node;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class ZnYtB8l {
    public static final MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.runtime.collection.AAnYcst $result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(androidx.compose.runtime.collection.AAnYcst aAnYcst) {
            super(1);
            this.$result = aAnYcst;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(androidx.compose.ui.JQAVH.AAnYcst aAnYcst) {
            this.$result.eLbhX59K(aAnYcst);
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends androidx.compose.ui.JQAVH.RFQ3AA8 {
        public String toString() {
            return "<Head>";
        }
    }

    static {
        MY3jR mY3jR = new MY3jR();
        mY3jR.eGN7m5(-1);
        eszJ2B0a = mY3jR;
    }

    public static final androidx.compose.runtime.collection.AAnYcst ivfTYNl(androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.collection.AAnYcst aAnYcst) {
        androidx.compose.runtime.collection.AAnYcst aAnYcst2 = new androidx.compose.runtime.collection.AAnYcst(new androidx.compose.ui.JQAVH[RangesKt.coerceAtLeast(aAnYcst.bsO5Vo(), 16)], 0);
        aAnYcst2.eLbhX59K(jqavh);
        AAnYcst aAnYcst3 = null;
        while (aAnYcst2.eImdmIyv()) {
            androidx.compose.ui.JQAVH jqavh2 = (androidx.compose.ui.JQAVH) aAnYcst2.jdF33N(aAnYcst2.bsO5Vo() - 1);
            if (jqavh2 instanceof androidx.compose.ui.XbU7b) {
                androidx.compose.ui.XbU7b xbU7b = (androidx.compose.ui.XbU7b) jqavh2;
                aAnYcst2.eLbhX59K(xbU7b.zDWsfFRp());
                aAnYcst2.eLbhX59K(xbU7b.qLLw0g());
            } else if (jqavh2 instanceof androidx.compose.ui.JQAVH.AAnYcst) {
                aAnYcst.eLbhX59K(jqavh2);
            } else {
                if (aAnYcst3 == null) {
                    aAnYcst3 = new AAnYcst(aAnYcst);
                }
                jqavh2.aXYSYCVY(aAnYcst3);
                aAnYcst3 = aAnYcst3;
            }
        }
        return aAnYcst;
    }

    public static final void osx7Pl0E(Kuh1mAB7 kuh1mAB7, androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8) {
        Intrinsics.checkNotNull(rfq3aa8, "null cannot be cast to non-null type T of androidx.compose.ui.node.NodeChainKt.updateUnsafe");
        kuh1mAB7.qLLw0g(rfq3aa8);
    }

    public static final int zDWsfFRp(androidx.compose.ui.JQAVH.AAnYcst aAnYcst, androidx.compose.ui.JQAVH.AAnYcst aAnYcst2) {
        if (Intrinsics.areEqual(aAnYcst, aAnYcst2)) {
            return 2;
        }
        return androidx.compose.ui.AAnYcst.eszJ2B0a(aAnYcst, aAnYcst2) ? 1 : 0;
    }
}
