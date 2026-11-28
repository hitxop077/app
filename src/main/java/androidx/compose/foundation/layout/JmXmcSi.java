package androidx.compose.foundation.layout;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class JmXmcSi {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8(null);
    public static final JmXmcSi aXYSYCVY = AAnYcst.ivfTYNl;
    public static final JmXmcSi eLbhX59K = XbU7b.ivfTYNl;
    public static final JmXmcSi zDWsfFRp = LNd998w.ivfTYNl;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends JmXmcSi {
        public static final AAnYcst ivfTYNl = new AAnYcst();

        public AAnYcst() {
            super(null);
        }

        @Override // androidx.compose.foundation.layout.JmXmcSi
        public int eszJ2B0a(int i10, fxz8mb.AXWzg4r aXWzg4r, androidx.compose.ui.layout.CuakH3s9 cuakH3s9, int i11) {
            return i10 / 2;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends JmXmcSi {
        public static final LNd998w ivfTYNl = new LNd998w();

        public LNd998w() {
            super(null);
        }

        @Override // androidx.compose.foundation.layout.JmXmcSi
        public int eszJ2B0a(int i10, fxz8mb.AXWzg4r aXWzg4r, androidx.compose.ui.layout.CuakH3s9 cuakH3s9, int i11) {
            if (aXWzg4r == fxz8mb.AXWzg4r.Ltr) {
                return i10;
            }
            return 0;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends JmXmcSi {
        public final androidx.compose.foundation.layout.RFQ3AA8 ivfTYNl;

        public MY3jR(androidx.compose.foundation.layout.RFQ3AA8 rfq3aa8) {
            super(null);
            this.ivfTYNl = rfq3aa8;
        }

        @Override // androidx.compose.foundation.layout.JmXmcSi
        public Integer aXYSYCVY(androidx.compose.ui.layout.CuakH3s9 cuakH3s9) {
            return Integer.valueOf(this.ivfTYNl.eszJ2B0a(cuakH3s9));
        }

        @Override // androidx.compose.foundation.layout.JmXmcSi
        public boolean eLbhX59K() {
            return true;
        }

        @Override // androidx.compose.foundation.layout.JmXmcSi
        public int eszJ2B0a(int i10, fxz8mb.AXWzg4r aXWzg4r, androidx.compose.ui.layout.CuakH3s9 cuakH3s9, int i11) {
            int iEszJ2B0a = this.ivfTYNl.eszJ2B0a(cuakH3s9);
            if (iEszJ2B0a == Integer.MIN_VALUE) {
                return 0;
            }
            int i12 = i11 - iEszJ2B0a;
            return aXWzg4r == fxz8mb.AXWzg4r.Rtl ? i10 - i12 : i12;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends JmXmcSi {
        public final androidx.compose.ui.RFQ3AA8.AAnYcst ivfTYNl;

        public N1vNRFSd(androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcst) {
            super(null);
            this.ivfTYNl = aAnYcst;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof N1vNRFSd) && Intrinsics.areEqual(this.ivfTYNl, ((N1vNRFSd) obj).ivfTYNl);
        }

        @Override // androidx.compose.foundation.layout.JmXmcSi
        public int eszJ2B0a(int i10, fxz8mb.AXWzg4r aXWzg4r, androidx.compose.ui.layout.CuakH3s9 cuakH3s9, int i11) {
            return this.ivfTYNl.eszJ2B0a(0, i10, aXWzg4r);
        }

        public int hashCode() {
            return this.ivfTYNl.hashCode();
        }

        public String toString() {
            return "HorizontalCrossAxisAlignment(horizontal=" + this.ivfTYNl + ')';
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public /* synthetic */ RFQ3AA8(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final JmXmcSi aXYSYCVY(androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcst) {
            return new N1vNRFSd(aAnYcst);
        }

        public final JmXmcSi eLbhX59K(androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8) {
            return new W7Cnq5(interfaceC0503RFQ3AA8);
        }

        public final JmXmcSi eszJ2B0a(androidx.compose.foundation.layout.RFQ3AA8 rfq3aa8) {
            return new MY3jR(rfq3aa8);
        }

        public RFQ3AA8() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends JmXmcSi {
        public final androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 ivfTYNl;

        public W7Cnq5(androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8) {
            super(null);
            this.ivfTYNl = interfaceC0503RFQ3AA8;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof W7Cnq5) && Intrinsics.areEqual(this.ivfTYNl, ((W7Cnq5) obj).ivfTYNl);
        }

        @Override // androidx.compose.foundation.layout.JmXmcSi
        public int eszJ2B0a(int i10, fxz8mb.AXWzg4r aXWzg4r, androidx.compose.ui.layout.CuakH3s9 cuakH3s9, int i11) {
            return this.ivfTYNl.eszJ2B0a(0, i10);
        }

        public int hashCode() {
            return this.ivfTYNl.hashCode();
        }

        public String toString() {
            return "VerticalCrossAxisAlignment(vertical=" + this.ivfTYNl + ')';
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends JmXmcSi {
        public static final XbU7b ivfTYNl = new XbU7b();

        public XbU7b() {
            super(null);
        }

        @Override // androidx.compose.foundation.layout.JmXmcSi
        public int eszJ2B0a(int i10, fxz8mb.AXWzg4r aXWzg4r, androidx.compose.ui.layout.CuakH3s9 cuakH3s9, int i11) {
            if (aXWzg4r == fxz8mb.AXWzg4r.Ltr) {
                return 0;
            }
            return i10;
        }
    }

    public /* synthetic */ JmXmcSi(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public Integer aXYSYCVY(androidx.compose.ui.layout.CuakH3s9 cuakH3s9) {
        return null;
    }

    public boolean eLbhX59K() {
        return false;
    }

    public abstract int eszJ2B0a(int i10, fxz8mb.AXWzg4r aXWzg4r, androidx.compose.ui.layout.CuakH3s9 cuakH3s9, int i11);

    public JmXmcSi() {
    }
}
