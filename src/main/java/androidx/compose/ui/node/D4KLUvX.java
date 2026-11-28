package androidx.compose.ui.node;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class D4KLUvX implements VaiTyLF {
    public final CuakH3s9 njNibPNp;
    public static final AAnYcst vo5p9AUA = new AAnYcst(null);
    public static final int gmzPK = 8;
    public static final Function1 zYD7SXW6 = MY3jR.INSTANCE;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Function1 eszJ2B0a() {
            return D4KLUvX.zYD7SXW6;
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((D4KLUvX) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(D4KLUvX d4KLUvX) {
            if (d4KLUvX.cn2fu()) {
                d4KLUvX.aXYSYCVY().g6RGH0();
            }
        }
    }

    public D4KLUvX(CuakH3s9 cuakH3s9) {
        this.njNibPNp = cuakH3s9;
    }

    public final CuakH3s9 aXYSYCVY() {
        return this.njNibPNp;
    }

    @Override // androidx.compose.ui.node.VaiTyLF
    public boolean cn2fu() {
        return this.njNibPNp.wtGiK9b().aaT6EaG();
    }
}
