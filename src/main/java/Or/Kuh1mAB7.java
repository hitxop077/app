package Or;

/* JADX INFO: loaded from: classes5.dex */
public class Kuh1mAB7 {
    public int aXYSYCVY;
    public long eLbhX59K;
    public int eszJ2B0a;
    public long zDWsfFRp;

    public Kuh1mAB7(int i10, int i11) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Kuh1mAB7)) {
            return false;
        }
        Kuh1mAB7 kuh1mAB7 = (Kuh1mAB7) obj;
        return kuh1mAB7.aXYSYCVY == this.aXYSYCVY && kuh1mAB7.eszJ2B0a == this.eszJ2B0a && kuh1mAB7.zDWsfFRp == this.zDWsfFRp && kuh1mAB7.eLbhX59K == this.eLbhX59K;
    }

    public int hashCode() {
        int i10 = this.eszJ2B0a ^ this.aXYSYCVY;
        long j10 = this.eLbhX59K;
        int i11 = (i10 ^ ((int) j10)) ^ ((int) (j10 >> 32));
        long j11 = this.zDWsfFRp;
        return (i11 ^ ((int) j11)) ^ ((int) (j11 >> 32));
    }

    public Kuh1mAB7(long j10, long j11) {
        this.eLbhX59K = j10;
        this.zDWsfFRp = j11;
    }
}
