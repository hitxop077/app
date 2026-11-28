package androidx.compose.ui.layout;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AjKBk {
    public static final int osx7Pl0E = 8;
    public ZKBAd aXYSYCVY;
    public final Function2 eLbhX59K;
    public final ZIAa4n eszJ2B0a;
    public final Function2 ivfTYNl;
    public final Function2 zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function2 {
        public AAnYcst() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.ui.node.EY5bX) obj, (androidx.compose.runtime.O5Z56VT6) obj2);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.node.EY5bX eY5bX, androidx.compose.runtime.O5Z56VT6 o5z56vt6) {
            AjKBk.this.oZ7qYn().ceTXybVl(o5z56vt6);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function2 {
        public LNd998w() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.ui.node.EY5bX) obj, (AjKBk) obj2);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.node.EY5bX eY5bX, AjKBk ajKBk) {
            AjKBk ajKBk2 = AjKBk.this;
            ZKBAd zKBAdAx4dV = eY5bX.ax4dV();
            if (zKBAdAx4dV == null) {
                zKBAdAx4dV = new ZKBAd(eY5bX, AjKBk.this.eszJ2B0a);
                eY5bX.ueK9oLv(zKBAdAx4dV);
            }
            ajKBk2.aXYSYCVY = zKBAdAx4dV;
            AjKBk.this.oZ7qYn().nyeBEo();
            AjKBk.this.oZ7qYn().d3penA(AjKBk.this.eszJ2B0a);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function2 {
        public RFQ3AA8() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.ui.node.EY5bX) obj, (Function2<? super Wg91SLQ, ? super fxz8mb.AAnYcst, ? extends O0DWnU>) obj2);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.node.EY5bX eY5bX, Function2<? super Wg91SLQ, ? super fxz8mb.AAnYcst, ? extends O0DWnU> function2) {
            eY5bX.dUI84(AjKBk.this.oZ7qYn().n84TFkA9(function2));
        }
    }

    public AjKBk(ZIAa4n zIAa4n) {
        this.eszJ2B0a = zIAa4n;
        this.eLbhX59K = new LNd998w();
        this.zDWsfFRp = new AAnYcst();
        this.ivfTYNl = new RFQ3AA8();
    }

    public final Function2 dUI84() {
        return this.eLbhX59K;
    }

    public final Function2 ivfTYNl() {
        return this.zDWsfFRp;
    }

    public final ZKBAd oZ7qYn() {
        ZKBAd zKBAd = this.aXYSYCVY;
        if (zKBAd != null) {
            return zKBAd;
        }
        throw new IllegalArgumentException("SubcomposeLayoutState is not attached to SubcomposeLayout");
    }

    public final Function2 osx7Pl0E() {
        return this.ivfTYNl;
    }

    public final MY3jR rjljd6i(Object obj, Function2 function2) {
        return oZ7qYn().z3luKc(obj, function2);
    }

    public final void zDWsfFRp() {
        oZ7qYn().mK94T();
    }

    public AjKBk() {
        this(ZTkvew3.eszJ2B0a);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void dispose();

        default int eLbhX59K() {
            return 0;
        }

        default void aXYSYCVY(int i10, long j10) {
        }

        default void eszJ2B0a(Object obj, Function1 function1) {
        }
    }
}
