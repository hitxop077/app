package androidx.compose.ui.text.font;

import androidx.compose.runtime.QwG7ExJ;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class NUIvmoc implements VI3TfJlk.AAnYcst {
    public final O0DWnU aXYSYCVY;
    public final DrXCNOo9 eLbhX59K;
    public final UvR31Td eszJ2B0a;
    public final QChIE25g ivfTYNl;
    public final Function1 osx7Pl0E;
    public final XR9Xco zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ ZnYtB8l $typefaceRequest;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(ZnYtB8l znYtB8l) {
            super(1);
            this.$typefaceRequest = znYtB8l;
        }

        @Override // kotlin.jvm.functions.Function1
        public final B7egvu invoke(Function1<? super B7egvu, Unit> function1) {
            B7egvu b7egvuEszJ2B0a = NUIvmoc.this.zDWsfFRp.eszJ2B0a(this.$typefaceRequest, NUIvmoc.this.dUI84(), function1, NUIvmoc.this.osx7Pl0E);
            if (b7egvuEszJ2B0a != null) {
                return b7egvuEszJ2B0a;
            }
            B7egvu b7egvuEszJ2B0a2 = NUIvmoc.this.ivfTYNl.eszJ2B0a(this.$typefaceRequest, NUIvmoc.this.dUI84(), function1, NUIvmoc.this.osx7Pl0E);
            if (b7egvuEszJ2B0a2 != null) {
                return b7egvuEszJ2B0a2;
            }
            throw new IllegalStateException("Could not load font");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(ZnYtB8l znYtB8l) {
            return NUIvmoc.this.oZ7qYn(ZnYtB8l.aXYSYCVY(znYtB8l, null, null, 0, 0, null, 30, null)).getValue();
        }
    }

    public NUIvmoc(UvR31Td uvR31Td, O0DWnU o0DWnU, DrXCNOo9 drXCNOo9, XR9Xco xR9Xco, QChIE25g qChIE25g) {
        this.eszJ2B0a = uvR31Td;
        this.aXYSYCVY = o0DWnU;
        this.eLbhX59K = drXCNOo9;
        this.zDWsfFRp = xR9Xco;
        this.ivfTYNl = qChIE25g;
        this.osx7Pl0E = new MY3jR();
    }

    public final UvR31Td dUI84() {
        return this.eszJ2B0a;
    }

    @Override // androidx.compose.ui.text.font.VI3TfJlk.AAnYcst
    public QwG7ExJ eszJ2B0a(VI3TfJlk vI3TfJlk, ZKBAd zKBAd, int i10, int i11) {
        return oZ7qYn(new ZnYtB8l(this.aXYSYCVY.eszJ2B0a(vI3TfJlk), this.aXYSYCVY.aXYSYCVY(zKBAd), this.aXYSYCVY.eLbhX59K(i10), this.aXYSYCVY.zDWsfFRp(i11), this.eszJ2B0a.eszJ2B0a(), null));
    }

    public final QwG7ExJ oZ7qYn(ZnYtB8l znYtB8l) {
        return this.eLbhX59K.eLbhX59K(znYtB8l, new AAnYcst(znYtB8l));
    }

    public /* synthetic */ NUIvmoc(UvR31Td uvR31Td, O0DWnU o0DWnU, DrXCNOo9 drXCNOo9, XR9Xco xR9Xco, QChIE25g qChIE25g, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(uvR31Td, (i10 & 2) != 0 ? O0DWnU.eszJ2B0a.eszJ2B0a() : o0DWnU, (i10 & 4) != 0 ? O5Z56VT6.aXYSYCVY() : drXCNOo9, (i10 & 8) != 0 ? new XR9Xco(O5Z56VT6.eszJ2B0a(), null, 2, 0 == true ? 1 : 0) : xR9Xco, (i10 & 16) != 0 ? new QChIE25g() : qChIE25g);
    }
}
