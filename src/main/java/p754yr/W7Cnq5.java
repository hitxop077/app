package p754yr;

/* JADX INFO: loaded from: classes5.dex */
public class W7Cnq5 {
    public int eszJ2B0a = 11994318;

    public void aXYSYCVY() {
        this.eszJ2B0a = 11994318;
    }

    public void eLbhX59K(int i10) {
        this.eszJ2B0a = (i10 << 16) ^ this.eszJ2B0a;
        for (int i11 = 0; i11 < 8; i11++) {
            int i12 = this.eszJ2B0a << 1;
            this.eszJ2B0a = i12;
            if ((16777216 & i12) != 0) {
                this.eszJ2B0a = i12 ^ 25578747;
            }
        }
    }

    public int eszJ2B0a() {
        return this.eszJ2B0a;
    }
}
