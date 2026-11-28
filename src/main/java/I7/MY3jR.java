package I7;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class MY3jR {
    public int aXYSYCVY;
    public int eLbhX59K;
    public int eszJ2B0a;

    public MY3jR(int i10, int i11, int i12) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = i12;
    }

    public final int aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final int eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return this.eszJ2B0a == mY3jR.eszJ2B0a && this.aXYSYCVY == mY3jR.aXYSYCVY && this.eLbhX59K == mY3jR.eLbhX59K;
    }

    public final int eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.eszJ2B0a) * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + Integer.hashCode(this.eLbhX59K);
    }

    public String toString() {
        return "JankData(totalFrames=" + this.eszJ2B0a + ", slowFrames=" + this.aXYSYCVY + ", frozenFrames=" + this.eLbhX59K + ")";
    }
}
