package androidx.compose.ui.node;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class LNd998w {
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static final Function1 aXYSYCVY = AAnYcst.INSTANCE;
    public static final Function1 eLbhX59K = RFQ3AA8.INSTANCE;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.node.RFQ3AA8) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.node.RFQ3AA8 rfq3aa8) {
            rfq3aa8.mpAwBV();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements androidx.compose.ui.modifier.Lx1jI {
        @Override // androidx.compose.ui.modifier.Lx1jI
        public Object yxejkub(androidx.compose.ui.modifier.RFQ3AA8 rfq3aa8) {
            return rfq3aa8.eszJ2B0a().invoke();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        public static final RFQ3AA8 INSTANCE = new RFQ3AA8();

        public RFQ3AA8() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.node.RFQ3AA8) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.node.RFQ3AA8 rfq3aa8) {
            rfq3aa8.xtQACAHT();
        }
    }

    public static final boolean zDWsfFRp(androidx.compose.ui.node.RFQ3AA8 rfq3aa8) {
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8MTWLV = Lx1jI.uTIfLNK0(rfq3aa8).e13FQ6().mTWLV();
        Intrinsics.checkNotNull(rfq3aa8MTWLV, "null cannot be cast to non-null type androidx.compose.ui.node.TailModifierNode");
        return ((LzHtV) rfq3aa8MTWLV).mbqfW();
    }
}
