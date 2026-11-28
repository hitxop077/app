package androidx.recyclerview.widget;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class N1vNRFSd implements NUIvmoc {
    public final NUIvmoc eszJ2B0a;
    public int aXYSYCVY = 0;
    public int eLbhX59K = -1;
    public int zDWsfFRp = -1;
    public Object ivfTYNl = null;

    public N1vNRFSd(NUIvmoc nUIvmoc) {
        this.eszJ2B0a = nUIvmoc;
    }

    @Override // androidx.recyclerview.widget.NUIvmoc
    public void aXYSYCVY(int i10, int i11) {
        int i12;
        if (this.aXYSYCVY == 2 && (i12 = this.eLbhX59K) >= i10 && i12 <= i10 + i11) {
            this.zDWsfFRp += i11;
            this.eLbhX59K = i10;
        } else {
            ivfTYNl();
            this.eLbhX59K = i10;
            this.zDWsfFRp = i11;
            this.aXYSYCVY = 2;
        }
    }

    @Override // androidx.recyclerview.widget.NUIvmoc
    public void eLbhX59K(int i10, int i11, Object obj) {
        int i12;
        if (this.aXYSYCVY == 3) {
            int i13 = this.eLbhX59K;
            int i14 = this.zDWsfFRp;
            if (i10 <= i13 + i14 && (i12 = i10 + i11) >= i13 && this.ivfTYNl == obj) {
                this.eLbhX59K = Math.min(i10, i13);
                this.zDWsfFRp = Math.max(i14 + i13, i12) - this.eLbhX59K;
                return;
            }
        }
        ivfTYNl();
        this.eLbhX59K = i10;
        this.zDWsfFRp = i11;
        this.ivfTYNl = obj;
        this.aXYSYCVY = 3;
    }

    @Override // androidx.recyclerview.widget.NUIvmoc
    public void eszJ2B0a(int i10, int i11) {
        int i12;
        if (this.aXYSYCVY == 1 && i10 >= (i12 = this.eLbhX59K)) {
            int i13 = this.zDWsfFRp;
            if (i10 <= i12 + i13) {
                this.zDWsfFRp = i13 + i11;
                this.eLbhX59K = Math.min(i10, i12);
                return;
            }
        }
        ivfTYNl();
        this.eLbhX59K = i10;
        this.zDWsfFRp = i11;
        this.aXYSYCVY = 1;
    }

    public void ivfTYNl() {
        int i10 = this.aXYSYCVY;
        if (i10 == 0) {
            return;
        }
        if (i10 == 1) {
            this.eszJ2B0a.eszJ2B0a(this.eLbhX59K, this.zDWsfFRp);
        } else if (i10 == 2) {
            this.eszJ2B0a.aXYSYCVY(this.eLbhX59K, this.zDWsfFRp);
        } else if (i10 == 3) {
            this.eszJ2B0a.eLbhX59K(this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl);
        }
        this.ivfTYNl = null;
        this.aXYSYCVY = 0;
    }

    @Override // androidx.recyclerview.widget.NUIvmoc
    public void zDWsfFRp(int i10, int i11) {
        ivfTYNl();
        this.eszJ2B0a.zDWsfFRp(i10, i11);
    }
}
