package D0;

import f5zilcb.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class LNd998w {
    public final float aXYSYCVY;
    public final AAnYcst eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        boolean aXYSYCVY(float f10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public float aXYSYCVY;
        public final AAnYcst eszJ2B0a;

        public MY3jR(AAnYcst aAnYcst) {
            this.eszJ2B0a = aAnYcst;
        }

        public MY3jR aXYSYCVY(float f10) {
            this.aXYSYCVY = f10;
            return this;
        }

        public LNd998w eszJ2B0a() {
            return new LNd998w(this.eszJ2B0a, this.aXYSYCVY, null);
        }
    }

    public /* synthetic */ LNd998w(AAnYcst aAnYcst, float f10, XbU7b xbU7b) {
        this.eszJ2B0a = aAnYcst;
        this.aXYSYCVY = f10;
    }

    public final AAnYcst aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LNd998w)) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        return Lx1jI.eszJ2B0a(this.eszJ2B0a, lNd998w.eszJ2B0a) && this.aXYSYCVY == lNd998w.aXYSYCVY;
    }

    public final float eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return Lx1jI.aXYSYCVY(this.eszJ2B0a, Float.valueOf(this.aXYSYCVY));
    }
}
