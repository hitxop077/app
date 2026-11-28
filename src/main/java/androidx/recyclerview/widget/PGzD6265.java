package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class PGzD6265 {
    public MY3jR aXYSYCVY = new MY3jR();
    public final AAnYcst eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface AAnYcst {
        int aXYSYCVY();

        int eLbhX59K();

        View eszJ2B0a(int i10);

        int ivfTYNl(View view);

        int zDWsfFRp(View view);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public int aXYSYCVY;
        public int eLbhX59K;
        public int eszJ2B0a = 0;
        public int ivfTYNl;
        public int zDWsfFRp;

        public boolean aXYSYCVY() {
            int i10 = this.eszJ2B0a;
            if ((i10 & 7) != 0 && (i10 & eLbhX59K(this.zDWsfFRp, this.aXYSYCVY)) == 0) {
                return false;
            }
            int i11 = this.eszJ2B0a;
            if ((i11 & 112) != 0 && (i11 & (eLbhX59K(this.zDWsfFRp, this.eLbhX59K) << 4)) == 0) {
                return false;
            }
            int i12 = this.eszJ2B0a;
            if ((i12 & 1792) != 0 && (i12 & (eLbhX59K(this.ivfTYNl, this.aXYSYCVY) << 8)) == 0) {
                return false;
            }
            int i13 = this.eszJ2B0a;
            return (i13 & 28672) == 0 || (i13 & (eLbhX59K(this.ivfTYNl, this.eLbhX59K) << 12)) != 0;
        }

        public int eLbhX59K(int i10, int i11) {
            if (i10 > i11) {
                return 1;
            }
            return i10 == i11 ? 2 : 4;
        }

        public void eszJ2B0a(int i10) {
            this.eszJ2B0a = i10 | this.eszJ2B0a;
        }

        public void ivfTYNl(int i10, int i11, int i12, int i13) {
            this.aXYSYCVY = i10;
            this.eLbhX59K = i11;
            this.zDWsfFRp = i12;
            this.ivfTYNl = i13;
        }

        public void zDWsfFRp() {
            this.eszJ2B0a = 0;
        }
    }

    public PGzD6265(AAnYcst aAnYcst) {
        this.eszJ2B0a = aAnYcst;
    }

    public boolean aXYSYCVY(View view, int i10) {
        this.aXYSYCVY.ivfTYNl(this.eszJ2B0a.aXYSYCVY(), this.eszJ2B0a.eLbhX59K(), this.eszJ2B0a.zDWsfFRp(view), this.eszJ2B0a.ivfTYNl(view));
        if (i10 == 0) {
            return false;
        }
        this.aXYSYCVY.zDWsfFRp();
        this.aXYSYCVY.eszJ2B0a(i10);
        return this.aXYSYCVY.aXYSYCVY();
    }

    public View eszJ2B0a(int i10, int i11, int i12, int i13) {
        int iAXYSYCVY = this.eszJ2B0a.aXYSYCVY();
        int iELbhX59K = this.eszJ2B0a.eLbhX59K();
        int i14 = i11 > i10 ? 1 : -1;
        View view = null;
        while (i10 != i11) {
            View viewEszJ2B0a = this.eszJ2B0a.eszJ2B0a(i10);
            this.aXYSYCVY.ivfTYNl(iAXYSYCVY, iELbhX59K, this.eszJ2B0a.zDWsfFRp(viewEszJ2B0a), this.eszJ2B0a.ivfTYNl(viewEszJ2B0a));
            if (i12 != 0) {
                this.aXYSYCVY.zDWsfFRp();
                this.aXYSYCVY.eszJ2B0a(i12);
                if (this.aXYSYCVY.aXYSYCVY()) {
                    return viewEszJ2B0a;
                }
            }
            if (i13 != 0) {
                this.aXYSYCVY.zDWsfFRp();
                this.aXYSYCVY.eszJ2B0a(i13);
                if (this.aXYSYCVY.aXYSYCVY()) {
                    view = viewEszJ2B0a;
                }
            }
            i10 += i14;
        }
        return view;
    }
}
