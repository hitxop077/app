package androidx.compose.animation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AliKj1I {
    public final fxz8mb.LNd998w aXYSYCVY;
    public final float eLbhX59K;
    public final float eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final float aXYSYCVY;
        public final long eLbhX59K;
        public final float eszJ2B0a;

        public MY3jR(float f10, float f11, long j10) {
            this.eszJ2B0a = f10;
            this.aXYSYCVY = f11;
            this.eLbhX59K = j10;
        }

        public final float aXYSYCVY(long j10) {
            long j11 = this.eLbhX59K;
            return (((androidx.compose.animation.MY3jR.eszJ2B0a.aXYSYCVY(j11 > 0 ? j10 / j11 : 1.0f).aXYSYCVY() * Math.signum(this.eszJ2B0a)) * this.aXYSYCVY) / this.eLbhX59K) * 1000.0f;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Float.compare(this.eszJ2B0a, mY3jR.eszJ2B0a) == 0 && Float.compare(this.aXYSYCVY, mY3jR.aXYSYCVY) == 0 && this.eLbhX59K == mY3jR.eLbhX59K;
        }

        public final float eszJ2B0a(long j10) {
            long j11 = this.eLbhX59K;
            return this.aXYSYCVY * Math.signum(this.eszJ2B0a) * androidx.compose.animation.MY3jR.eszJ2B0a.aXYSYCVY(j11 > 0 ? j10 / j11 : 1.0f).eszJ2B0a();
        }

        public int hashCode() {
            return (((Float.hashCode(this.eszJ2B0a) * 31) + Float.hashCode(this.aXYSYCVY)) * 31) + Long.hashCode(this.eLbhX59K);
        }

        public String toString() {
            return "FlingInfo(initialVelocity=" + this.eszJ2B0a + ", distance=" + this.aXYSYCVY + ", duration=" + this.eLbhX59K + ')';
        }
    }

    public AliKj1I(float f10, fxz8mb.LNd998w lNd998w) {
        this.eszJ2B0a = f10;
        this.aXYSYCVY = lNd998w;
        this.eLbhX59K = eszJ2B0a(lNd998w);
    }

    public final float aXYSYCVY(float f10) {
        return (float) (((double) (this.eszJ2B0a * this.eLbhX59K)) * Math.exp((((double) ItX6BnZf.eszJ2B0a) / (((double) ItX6BnZf.eszJ2B0a) - 1.0d)) * ivfTYNl(f10)));
    }

    public final long eLbhX59K(float f10) {
        return (long) (Math.exp(ivfTYNl(f10) / (((double) ItX6BnZf.eszJ2B0a) - 1.0d)) * 1000.0d);
    }

    public final float eszJ2B0a(fxz8mb.LNd998w lNd998w) {
        return ItX6BnZf.eLbhX59K(0.84f, lNd998w.getDensity());
    }

    public final double ivfTYNl(float f10) {
        return androidx.compose.animation.MY3jR.eszJ2B0a.eszJ2B0a(f10, this.eszJ2B0a * this.eLbhX59K);
    }

    public final MY3jR zDWsfFRp(float f10) {
        double dIvfTYNl = ivfTYNl(f10);
        double d10 = ((double) ItX6BnZf.eszJ2B0a) - 1.0d;
        return new MY3jR(f10, (float) (((double) (this.eszJ2B0a * this.eLbhX59K)) * Math.exp((((double) ItX6BnZf.eszJ2B0a) / d10) * dIvfTYNl)), (long) (Math.exp(dIvfTYNl / d10) * 1000.0d));
    }
}
