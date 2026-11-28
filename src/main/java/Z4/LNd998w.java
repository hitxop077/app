package Z4;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class LNd998w implements RFQ3AA8 {
    public p009a5.MY3jR eszJ2B0a;

    public LNd998w(p009a5.MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
    }

    @Override // Z4.RFQ3AA8
    public void aXYSYCVY(List list) {
        this.eszJ2B0a.aXYSYCVY(list);
    }

    @Override // Z4.RFQ3AA8
    public void eLbhX59K(p343l5.MY3jR mY3jR) {
        this.eszJ2B0a.zDWsfFRp(mY3jR);
    }

    @Override // Z4.RFQ3AA8
    public List eszJ2B0a(int i10) {
        return this.eszJ2B0a.eszJ2B0a(i10);
    }

    @Override // Z4.RFQ3AA8
    public synchronized void zDWsfFRp() {
        try {
            try {
                int count = this.eszJ2B0a.getCount();
                if (1200 - count > 0) {
                    return;
                }
                int i10 = count - 1200;
                this.eszJ2B0a.aXYSYCVY(i10 > 100 ? this.eszJ2B0a.eLbhX59K(i10) : this.eszJ2B0a.eLbhX59K(100));
                this.eszJ2B0a.getCount();
            } catch (Exception e10) {
                e10.toString();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
