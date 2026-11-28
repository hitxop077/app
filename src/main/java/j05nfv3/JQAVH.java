package j05nfv3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class JQAVH {
    public int aXYSYCVY;
    public float eszJ2B0a;

    public void eszJ2B0a(float f10) {
        float f11 = this.eszJ2B0a + f10;
        this.eszJ2B0a = f11;
        int i10 = this.aXYSYCVY + 1;
        this.aXYSYCVY = i10;
        if (i10 == Integer.MAX_VALUE) {
            this.eszJ2B0a = f11 / 2.0f;
            this.aXYSYCVY = i10 / 2;
        }
    }
}
