package D0;

import f5zilcb.Lx1jI;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AAnYcst {
    public final boolean aXYSYCVY;
    public final Executor eLbhX59K;
    public final int eszJ2B0a;
    public final LNd998w zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public boolean aXYSYCVY;
        public Executor eLbhX59K;
        public int eszJ2B0a = 0;
        public LNd998w zDWsfFRp;

        public MY3jR aXYSYCVY(int i10, int... iArr) {
            this.eszJ2B0a = i10;
            if (iArr != null) {
                for (int i11 : iArr) {
                    this.eszJ2B0a = i11 | this.eszJ2B0a;
                }
            }
            return this;
        }

        public MY3jR eLbhX59K(Executor executor) {
            this.eLbhX59K = executor;
            return this;
        }

        public AAnYcst eszJ2B0a() {
            return new AAnYcst(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, null);
        }

        public MY3jR zDWsfFRp(LNd998w lNd998w) {
            this.zDWsfFRp = lNd998w;
            return this;
        }
    }

    public /* synthetic */ AAnYcst(int i10, boolean z10, Executor executor, LNd998w lNd998w, N1vNRFSd n1vNRFSd) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = z10;
        this.eLbhX59K = executor;
        this.zDWsfFRp = lNd998w;
    }

    public final LNd998w aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final Executor eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return this.eszJ2B0a == aAnYcst.eszJ2B0a && this.aXYSYCVY == aAnYcst.aXYSYCVY && Lx1jI.eszJ2B0a(this.eLbhX59K, aAnYcst.eLbhX59K) && Lx1jI.eszJ2B0a(this.zDWsfFRp, aAnYcst.zDWsfFRp);
    }

    public final int eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(Integer.valueOf(this.eszJ2B0a), Boolean.valueOf(this.aXYSYCVY), this.eLbhX59K, this.zDWsfFRp);
    }

    public final boolean zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
