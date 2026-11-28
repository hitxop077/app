package ukcyk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR {
    public float aXYSYCVY;
    public long eszJ2B0a;

    public MY3jR(long j10, float f10) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = f10;
    }

    public final long aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final void eLbhX59K(float f10) {
        this.aXYSYCVY = f10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return this.eszJ2B0a == mY3jR.eszJ2B0a && Float.compare(this.aXYSYCVY, mY3jR.aXYSYCVY) == 0;
    }

    public final float eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (Long.hashCode(this.eszJ2B0a) * 31) + Float.hashCode(this.aXYSYCVY);
    }

    public String toString() {
        return "DataPointAtTime(time=" + this.eszJ2B0a + ", dataPoint=" + this.aXYSYCVY + ')';
    }

    public final void zDWsfFRp(long j10) {
        this.eszJ2B0a = j10;
    }
}
