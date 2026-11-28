package androidx.compose.foundation.layout;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Db8eU7XV {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ float $bottom;
        final /* synthetic */ float $end;
        final /* synthetic */ float $start;
        final /* synthetic */ float $top;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(float f10, float f11, float f12, float f13) {
            super(1);
            this.$start = f10;
            this.$top = f11;
            this.$end = f12;
            this.$bottom = f13;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            android.support.v4.media.MY3jR.eszJ2B0a(obj);
            invoke((androidx.compose.ui.platform.MCUSO) null);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.MCUSO mcuso) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function1 {
        final /* synthetic */ float $all;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(float f10) {
            super(1);
            this.$all = f10;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            android.support.v4.media.MY3jR.eszJ2B0a(obj);
            invoke((androidx.compose.ui.platform.MCUSO) null);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.MCUSO mcuso) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ float $bottom;
        final /* synthetic */ float $left;
        final /* synthetic */ float $right;
        final /* synthetic */ float $top;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(float f10, float f11, float f12, float f13) {
            super(1);
            this.$left = f10;
            this.$top = f11;
            this.$right = f12;
            this.$bottom = f13;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            android.support.v4.media.MY3jR.eszJ2B0a(obj);
            invoke((androidx.compose.ui.platform.MCUSO) null);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.MCUSO mcuso) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function1 {
        final /* synthetic */ Q5YIo $paddingValues;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(Q5YIo q5YIo) {
            super(1);
            this.$paddingValues = q5YIo;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            android.support.v4.media.MY3jR.eszJ2B0a(obj);
            invoke((androidx.compose.ui.platform.MCUSO) null);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.MCUSO mcuso) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        final /* synthetic */ float $horizontal;
        final /* synthetic */ float $vertical;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(float f10, float f11) {
            super(1);
            this.$horizontal = f10;
            this.$vertical = f11;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            android.support.v4.media.MY3jR.eszJ2B0a(obj);
            invoke((androidx.compose.ui.platform.MCUSO) null);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.MCUSO mcuso) {
            throw null;
        }
    }

    public static final Q5YIo aXYSYCVY(float f10, float f11) {
        return new CuakH3s9(f10, f11, f10, f11, null);
    }

    public static final float dUI84(Q5YIo q5YIo, fxz8mb.AXWzg4r aXWzg4r) {
        return aXWzg4r == fxz8mb.AXWzg4r.Ltr ? q5YIo.eLbhX59K(aXWzg4r) : q5YIo.eszJ2B0a(aXWzg4r);
    }

    public static /* synthetic */ Q5YIo eLbhX59K(float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = fxz8mb.GU39Hcg.qLLw0g(0);
        }
        if ((i10 & 2) != 0) {
            f11 = fxz8mb.GU39Hcg.qLLw0g(0);
        }
        return aXYSYCVY(f10, f11);
    }

    public static final Q5YIo eszJ2B0a(float f10) {
        return new CuakH3s9(f10, f10, f10, f10, null);
    }

    public static /* synthetic */ Q5YIo ivfTYNl(float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = fxz8mb.GU39Hcg.qLLw0g(0);
        }
        if ((i10 & 2) != 0) {
            f11 = fxz8mb.GU39Hcg.qLLw0g(0);
        }
        if ((i10 & 4) != 0) {
            f12 = fxz8mb.GU39Hcg.qLLw0g(0);
        }
        if ((i10 & 8) != 0) {
            f13 = fxz8mb.GU39Hcg.qLLw0g(0);
        }
        return zDWsfFRp(f10, f11, f12, f13);
    }

    public static final float oZ7qYn(Q5YIo q5YIo, fxz8mb.AXWzg4r aXWzg4r) {
        return aXWzg4r == fxz8mb.AXWzg4r.Ltr ? q5YIo.eszJ2B0a(aXWzg4r) : q5YIo.eLbhX59K(aXWzg4r);
    }

    public static final androidx.compose.ui.JQAVH osx7Pl0E(androidx.compose.ui.JQAVH jqavh, float f10, float f11, float f12, float f13) {
        return jqavh.ivfTYNl(new PaddingElement(f10, f11, f12, f13, false, new MY3jR(f10, f11, f12, f13), null));
    }

    public static /* synthetic */ androidx.compose.ui.JQAVH q1ORKN(androidx.compose.ui.JQAVH jqavh, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = fxz8mb.GU39Hcg.qLLw0g(0);
        }
        if ((i10 & 2) != 0) {
            f11 = fxz8mb.GU39Hcg.qLLw0g(0);
        }
        return qLLw0g(jqavh, f10, f11);
    }

    public static final androidx.compose.ui.JQAVH qLLw0g(androidx.compose.ui.JQAVH jqavh, float f10, float f11) {
        return jqavh.ivfTYNl(new PaddingElement(f10, f11, f10, f11, true, new RFQ3AA8(f10, f11), null));
    }

    public static final androidx.compose.ui.JQAVH rjljd6i(androidx.compose.ui.JQAVH jqavh, Q5YIo q5YIo) {
        return jqavh.ivfTYNl(new PaddingValuesElement(q5YIo, new N1vNRFSd(q5YIo)));
    }

    public static final androidx.compose.ui.JQAVH uTIfLNK0(androidx.compose.ui.JQAVH jqavh, float f10, float f11, float f12, float f13) {
        return jqavh.ivfTYNl(new PaddingElement(f10, f11, f12, f13, true, new AAnYcst(f10, f11, f12, f13), null));
    }

    public static /* synthetic */ androidx.compose.ui.JQAVH uYRSwDm(androidx.compose.ui.JQAVH jqavh, float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = fxz8mb.GU39Hcg.qLLw0g(0);
        }
        if ((i10 & 2) != 0) {
            f11 = fxz8mb.GU39Hcg.qLLw0g(0);
        }
        if ((i10 & 4) != 0) {
            f12 = fxz8mb.GU39Hcg.qLLw0g(0);
        }
        if ((i10 & 8) != 0) {
            f13 = fxz8mb.GU39Hcg.qLLw0g(0);
        }
        return uTIfLNK0(jqavh, f10, f11, f12, f13);
    }

    public static final Q5YIo zDWsfFRp(float f10, float f11, float f12, float f13) {
        return new CuakH3s9(f10, f11, f12, f13, null);
    }

    public static final androidx.compose.ui.JQAVH zPJpxWz(androidx.compose.ui.JQAVH jqavh, float f10) {
        return jqavh.ivfTYNl(new PaddingElement(f10, f10, f10, f10, true, new LNd998w(f10), null));
    }
}
