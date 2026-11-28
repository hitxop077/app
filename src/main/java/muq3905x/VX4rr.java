package muq3905x;

import android.util.SparseArray;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VX4rr {
    public final t3jmd7k.GU39Hcg eLbhX59K;
    public final SparseArray aXYSYCVY = new SparseArray();
    public int eszJ2B0a = -1;

    public VX4rr(t3jmd7k.GU39Hcg gU39Hcg) {
        this.eLbhX59K = gU39Hcg;
    }

    public void aXYSYCVY() {
        for (int i10 = 0; i10 < this.aXYSYCVY.size(); i10++) {
            this.eLbhX59K.accept(this.aXYSYCVY.valueAt(i10));
        }
        this.eszJ2B0a = -1;
        this.aXYSYCVY.clear();
    }

    public boolean dUI84() {
        return this.aXYSYCVY.size() == 0;
    }

    public void eLbhX59K(int i10) {
        for (int size = this.aXYSYCVY.size() - 1; size >= 0 && i10 < this.aXYSYCVY.keyAt(size); size--) {
            this.eLbhX59K.accept(this.aXYSYCVY.valueAt(size));
            this.aXYSYCVY.removeAt(size);
        }
        this.eszJ2B0a = this.aXYSYCVY.size() > 0 ? Math.min(this.eszJ2B0a, this.aXYSYCVY.size() - 1) : -1;
    }

    public void eszJ2B0a(int i10, Object obj) {
        if (this.eszJ2B0a == -1) {
            t3jmd7k.MY3jR.osx7Pl0E(this.aXYSYCVY.size() == 0);
            this.eszJ2B0a = 0;
        }
        if (this.aXYSYCVY.size() > 0) {
            SparseArray sparseArray = this.aXYSYCVY;
            int iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
            t3jmd7k.MY3jR.eszJ2B0a(i10 >= iKeyAt);
            if (iKeyAt == i10) {
                t3jmd7k.GU39Hcg gU39Hcg = this.eLbhX59K;
                SparseArray sparseArray2 = this.aXYSYCVY;
                gU39Hcg.accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        this.aXYSYCVY.append(i10, obj);
    }

    public Object ivfTYNl(int i10) {
        if (this.eszJ2B0a == -1) {
            this.eszJ2B0a = 0;
        }
        while (true) {
            int i11 = this.eszJ2B0a;
            if (i11 <= 0 || i10 >= this.aXYSYCVY.keyAt(i11)) {
                break;
            }
            this.eszJ2B0a--;
        }
        while (this.eszJ2B0a < this.aXYSYCVY.size() - 1 && i10 >= this.aXYSYCVY.keyAt(this.eszJ2B0a + 1)) {
            this.eszJ2B0a++;
        }
        return this.aXYSYCVY.valueAt(this.eszJ2B0a);
    }

    public Object osx7Pl0E() {
        SparseArray sparseArray = this.aXYSYCVY;
        return sparseArray.valueAt(sparseArray.size() - 1);
    }

    public void zDWsfFRp(int i10) {
        int i11 = 0;
        while (i11 < this.aXYSYCVY.size() - 1) {
            int i12 = i11 + 1;
            if (i10 < this.aXYSYCVY.keyAt(i12)) {
                return;
            }
            this.eLbhX59K.accept(this.aXYSYCVY.valueAt(i11));
            this.aXYSYCVY.removeAt(i11);
            int i13 = this.eszJ2B0a;
            if (i13 > 0) {
                this.eszJ2B0a = i13 - 1;
            }
            i11 = i12;
        }
    }
}
