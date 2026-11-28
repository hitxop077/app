package mkegl00m;

import com.google.android.gms.common.data.DataHolder;
import f5zilcb.Lx1jI;
import f5zilcb.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class LNd998w {
    public int aXYSYCVY;
    public int eLbhX59K;
    public final DataHolder eszJ2B0a;

    public LNd998w(DataHolder dataHolder, int i10) {
        this.eszJ2B0a = (DataHolder) VVpVRy.uTIfLNK0(dataHolder);
        aXYSYCVY(i10);
    }

    public final void aXYSYCVY(int i10) {
        boolean z10 = false;
        if (i10 >= 0 && i10 < this.eszJ2B0a.getCount()) {
            z10 = true;
        }
        VVpVRy.rJCQt16(z10);
        this.aXYSYCVY = i10;
        this.eLbhX59K = this.eszJ2B0a.egsKh(i10);
    }

    public boolean equals(Object obj) {
        if (obj instanceof LNd998w) {
            LNd998w lNd998w = (LNd998w) obj;
            if (Lx1jI.eszJ2B0a(Integer.valueOf(lNd998w.aXYSYCVY), Integer.valueOf(this.aXYSYCVY)) && Lx1jI.eszJ2B0a(Integer.valueOf(lNd998w.eLbhX59K), Integer.valueOf(this.eLbhX59K)) && lNd998w.eszJ2B0a == this.eszJ2B0a) {
                return true;
            }
        }
        return false;
    }

    public String eszJ2B0a(String str) {
        return this.eszJ2B0a.yxejkub(str, this.aXYSYCVY, this.eLbhX59K);
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(Integer.valueOf(this.aXYSYCVY), Integer.valueOf(this.eLbhX59K), this.eszJ2B0a);
    }
}
