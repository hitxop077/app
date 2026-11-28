package androidx.compose.ui.text.font;

import androidx.compose.runtime.QwG7ExJ;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class DrXCNOo9 {
    public final androidx.compose.ui.text.platform.AXWzg4r eszJ2B0a = androidx.compose.ui.text.platform.O5Z56VT6.eszJ2B0a();
    public final mw1k5sn.AAnYcst aXYSYCVY = new mw1k5sn.AAnYcst(16);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ ZnYtB8l $typefaceRequest;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(ZnYtB8l znYtB8l) {
            super(1);
            this.$typefaceRequest = znYtB8l;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((B7egvu) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(B7egvu b7egvu) {
            androidx.compose.ui.text.platform.AXWzg4r aXWzg4rAXYSYCVY = DrXCNOo9.this.aXYSYCVY();
            DrXCNOo9 drXCNOo9 = DrXCNOo9.this;
            ZnYtB8l znYtB8l = this.$typefaceRequest;
            synchronized (aXWzg4rAXYSYCVY) {
                try {
                    if (b7egvu.osx7Pl0E()) {
                        drXCNOo9.aXYSYCVY.ivfTYNl(znYtB8l, b7egvu);
                    } else {
                        drXCNOo9.aXYSYCVY.osx7Pl0E(znYtB8l);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final androidx.compose.ui.text.platform.AXWzg4r aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final QwG7ExJ eLbhX59K(ZnYtB8l znYtB8l, Function1 function1) {
        synchronized (this.eszJ2B0a) {
            B7egvu b7egvu = (B7egvu) this.aXYSYCVY.zDWsfFRp(znYtB8l);
            if (b7egvu != null) {
                if (b7egvu.osx7Pl0E()) {
                    return b7egvu;
                }
            }
            try {
                B7egvu b7egvu2 = (B7egvu) function1.invoke(new MY3jR(znYtB8l));
                synchronized (this.eszJ2B0a) {
                    try {
                        if (this.aXYSYCVY.zDWsfFRp(znYtB8l) == null && b7egvu2.osx7Pl0E()) {
                            this.aXYSYCVY.ivfTYNl(znYtB8l, b7egvu2);
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return b7egvu2;
            } catch (Exception e10) {
                throw new IllegalStateException("Could not load font", e10);
            }
        }
    }
}
