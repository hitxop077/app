package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import com.paytm.network.utils.RedirectTrail;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class PxxW8Q1 {
    public final W7Cnq5 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class AAnYcst extends MY3jR {
        public AAnYcst(Window window, YcaGN ycaGN) {
            super(window, ycaGN);
        }

        @Override // androidx.core.view.PxxW8Q1.W7Cnq5
        public boolean eLbhX59K() {
            return (this.eszJ2B0a.getDecorView().getSystemUiVisibility() & 8192) != 0;
        }

        @Override // androidx.core.view.PxxW8Q1.W7Cnq5
        public void ivfTYNl(boolean z10) {
            if (!z10) {
                qLLw0g(8192);
                return;
            }
            q1ORKN(67108864);
            rjljd6i(Integer.MIN_VALUE);
            oZ7qYn(8192);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class MY3jR extends W7Cnq5 {
        public final YcaGN aXYSYCVY;
        public final Window eszJ2B0a;

        public MY3jR(Window window, YcaGN ycaGN) {
            this.eszJ2B0a = window;
            this.aXYSYCVY = ycaGN;
        }

        public final void dUI84(int i10) {
            if (i10 == 1) {
                oZ7qYn(4);
            } else if (i10 == 2) {
                oZ7qYn(2);
            } else {
                if (i10 != 8) {
                    return;
                }
                this.aXYSYCVY.eszJ2B0a();
            }
        }

        @Override // androidx.core.view.PxxW8Q1.W7Cnq5
        public void eszJ2B0a(int i10) {
            for (int i11 = 1; i11 <= 512; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    dUI84(i11);
                }
            }
        }

        public void oZ7qYn(int i10) {
            View decorView = this.eszJ2B0a.getDecorView();
            decorView.setSystemUiVisibility(i10 | decorView.getSystemUiVisibility());
        }

        @Override // androidx.core.view.PxxW8Q1.W7Cnq5
        public void osx7Pl0E(int i10) {
            for (int i11 = 1; i11 <= 512; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    zPJpxWz(i11);
                }
            }
        }

        public void q1ORKN(int i10) {
            this.eszJ2B0a.clearFlags(i10);
        }

        public void qLLw0g(int i10) {
            View decorView = this.eszJ2B0a.getDecorView();
            decorView.setSystemUiVisibility((~i10) & decorView.getSystemUiVisibility());
        }

        public void rjljd6i(int i10) {
            this.eszJ2B0a.addFlags(i10);
        }

        public final void zPJpxWz(int i10) {
            if (i10 == 1) {
                qLLw0g(4);
                q1ORKN(RedirectTrail.MAX_SERIALIZED_LEN);
            } else if (i10 == 2) {
                qLLw0g(2);
            } else {
                if (i10 != 8) {
                    return;
                }
                this.aXYSYCVY.aXYSYCVY();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd extends LNd998w {
        public N1vNRFSd(Window window, PxxW8Q1 pxxW8Q1, YcaGN ycaGN) {
            super(window, pxxW8Q1, ycaGN);
        }

        public N1vNRFSd(WindowInsetsController windowInsetsController, PxxW8Q1 pxxW8Q1, YcaGN ycaGN) {
            super(windowInsetsController, pxxW8Q1, ycaGN);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class RFQ3AA8 extends AAnYcst {
        public RFQ3AA8(Window window, YcaGN ycaGN) {
            super(window, ycaGN);
        }

        @Override // androidx.core.view.PxxW8Q1.W7Cnq5
        public boolean aXYSYCVY() {
            return (this.eszJ2B0a.getDecorView().getSystemUiVisibility() & 16) != 0;
        }

        @Override // androidx.core.view.PxxW8Q1.W7Cnq5
        public void zDWsfFRp(boolean z10) {
            if (!z10) {
                qLLw0g(16);
                return;
            }
            q1ORKN(134217728);
            rjljd6i(Integer.MIN_VALUE);
            oZ7qYn(16);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class XbU7b extends N1vNRFSd {
        public XbU7b(Window window, PxxW8Q1 pxxW8Q1, YcaGN ycaGN) {
            super(window, pxxW8Q1, ycaGN);
        }

        @Override // androidx.core.view.PxxW8Q1.LNd998w, androidx.core.view.PxxW8Q1.W7Cnq5
        public boolean aXYSYCVY() {
            return (this.aXYSYCVY.getSystemBarsAppearance() & 16) != 0;
        }

        @Override // androidx.core.view.PxxW8Q1.LNd998w, androidx.core.view.PxxW8Q1.W7Cnq5
        public boolean eLbhX59K() {
            return (this.aXYSYCVY.getSystemBarsAppearance() & 8) != 0;
        }

        public XbU7b(WindowInsetsController windowInsetsController, PxxW8Q1 pxxW8Q1, YcaGN ycaGN) {
            super(windowInsetsController, pxxW8Q1, ycaGN);
        }
    }

    public PxxW8Q1(WindowInsetsController windowInsetsController) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.eszJ2B0a = new XbU7b(windowInsetsController, this, new YcaGN(windowInsetsController));
        } else {
            this.eszJ2B0a = new LNd998w(windowInsetsController, this, new YcaGN(windowInsetsController));
        }
    }

    public static PxxW8Q1 dUI84(WindowInsetsController windowInsetsController) {
        return new PxxW8Q1(windowInsetsController);
    }

    public boolean aXYSYCVY() {
        return this.eszJ2B0a.aXYSYCVY();
    }

    public boolean eLbhX59K() {
        return this.eszJ2B0a.eLbhX59K();
    }

    public void eszJ2B0a(int i10) {
        this.eszJ2B0a.eszJ2B0a(i10);
    }

    public void ivfTYNl(boolean z10) {
        this.eszJ2B0a.ivfTYNl(z10);
    }

    public void osx7Pl0E(int i10) {
        this.eszJ2B0a.osx7Pl0E(i10);
    }

    public void zDWsfFRp(boolean z10) {
        this.eszJ2B0a.zDWsfFRp(z10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w extends W7Cnq5 {
        public final WindowInsetsController aXYSYCVY;
        public final YcaGN eLbhX59K;
        public final PxxW8Q1 eszJ2B0a;
        public Window ivfTYNl;
        public final androidx.collection.ZQB7k zDWsfFRp;

        public LNd998w(Window window, PxxW8Q1 pxxW8Q1, YcaGN ycaGN) {
            this(window.getInsetsController(), pxxW8Q1, ycaGN);
            this.ivfTYNl = window;
        }

        @Override // androidx.core.view.PxxW8Q1.W7Cnq5
        public boolean aXYSYCVY() {
            this.aXYSYCVY.setSystemBarsAppearance(0, 0);
            return (this.aXYSYCVY.getSystemBarsAppearance() & 16) != 0;
        }

        public void dUI84(int i10) {
            View decorView = this.ivfTYNl.getDecorView();
            decorView.setSystemUiVisibility(i10 | decorView.getSystemUiVisibility());
        }

        @Override // androidx.core.view.PxxW8Q1.W7Cnq5
        public boolean eLbhX59K() {
            this.aXYSYCVY.setSystemBarsAppearance(0, 0);
            return (this.aXYSYCVY.getSystemBarsAppearance() & 8) != 0;
        }

        @Override // androidx.core.view.PxxW8Q1.W7Cnq5
        public void eszJ2B0a(int i10) {
            if ((i10 & 8) != 0) {
                this.eLbhX59K.eszJ2B0a();
            }
            this.aXYSYCVY.hide(i10 & (-9));
        }

        @Override // androidx.core.view.PxxW8Q1.W7Cnq5
        public void ivfTYNl(boolean z10) {
            if (z10) {
                if (this.ivfTYNl != null) {
                    dUI84(8192);
                }
                this.aXYSYCVY.setSystemBarsAppearance(8, 8);
            } else {
                if (this.ivfTYNl != null) {
                    oZ7qYn(8192);
                }
                this.aXYSYCVY.setSystemBarsAppearance(0, 8);
            }
        }

        public void oZ7qYn(int i10) {
            View decorView = this.ivfTYNl.getDecorView();
            decorView.setSystemUiVisibility((~i10) & decorView.getSystemUiVisibility());
        }

        @Override // androidx.core.view.PxxW8Q1.W7Cnq5
        public void osx7Pl0E(int i10) {
            if ((i10 & 8) != 0) {
                this.eLbhX59K.aXYSYCVY();
            }
            this.aXYSYCVY.show(i10 & (-9));
        }

        @Override // androidx.core.view.PxxW8Q1.W7Cnq5
        public void zDWsfFRp(boolean z10) {
            if (z10) {
                if (this.ivfTYNl != null) {
                    dUI84(16);
                }
                this.aXYSYCVY.setSystemBarsAppearance(16, 16);
            } else {
                if (this.ivfTYNl != null) {
                    oZ7qYn(16);
                }
                this.aXYSYCVY.setSystemBarsAppearance(0, 16);
            }
        }

        public LNd998w(WindowInsetsController windowInsetsController, PxxW8Q1 pxxW8Q1, YcaGN ycaGN) {
            this.zDWsfFRp = new androidx.collection.ZQB7k();
            this.aXYSYCVY = windowInsetsController;
            this.eszJ2B0a = pxxW8Q1;
            this.eLbhX59K = ycaGN;
        }
    }

    public PxxW8Q1(Window window, View view) {
        YcaGN ycaGN = new YcaGN(view);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 35) {
            this.eszJ2B0a = new XbU7b(window, this, ycaGN);
            return;
        }
        if (i10 >= 30) {
            this.eszJ2B0a = new LNd998w(window, this, ycaGN);
        } else if (i10 >= 26) {
            this.eszJ2B0a = new RFQ3AA8(window, ycaGN);
        } else {
            this.eszJ2B0a = new AAnYcst(window, ycaGN);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class W7Cnq5 {
        public boolean aXYSYCVY() {
            return false;
        }

        public abstract boolean eLbhX59K();

        public abstract void eszJ2B0a(int i10);

        public abstract void ivfTYNl(boolean z10);

        public abstract void osx7Pl0E(int i10);

        public void zDWsfFRp(boolean z10) {
        }
    }
}
