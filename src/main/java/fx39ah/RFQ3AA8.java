package fx39ah;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class RFQ3AA8 {
    public ByteBuffer aXYSYCVY;
    public int eLbhX59K;
    public int eszJ2B0a;
    public LNd998w ivfTYNl = LNd998w.eszJ2B0a();
    public int zDWsfFRp;

    public int aXYSYCVY(int i10) {
        if (i10 < this.zDWsfFRp) {
            return this.aXYSYCVY.getShort(this.eLbhX59K + i10);
        }
        return 0;
    }

    public void eLbhX59K(int i10, ByteBuffer byteBuffer) {
        this.aXYSYCVY = byteBuffer;
        if (byteBuffer == null) {
            this.eszJ2B0a = 0;
            this.eLbhX59K = 0;
            this.zDWsfFRp = 0;
        } else {
            this.eszJ2B0a = i10;
            int i11 = i10 - byteBuffer.getInt(i10);
            this.eLbhX59K = i11;
            this.zDWsfFRp = this.aXYSYCVY.getShort(i11);
        }
    }

    public int eszJ2B0a(int i10) {
        return i10 + this.aXYSYCVY.getInt(i10);
    }

    public int ivfTYNl(int i10) {
        int i11 = i10 + this.eszJ2B0a;
        return this.aXYSYCVY.getInt(i11 + this.aXYSYCVY.getInt(i11));
    }

    public int zDWsfFRp(int i10) {
        int i11 = i10 + this.eszJ2B0a;
        return i11 + this.aXYSYCVY.getInt(i11) + 4;
    }
}
