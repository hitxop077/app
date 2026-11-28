package fx39ah;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR extends RFQ3AA8 {
    public void dUI84(int i10, ByteBuffer byteBuffer) {
        eLbhX59K(i10, byteBuffer);
    }

    public int oZ7qYn(int i10) {
        int iAXYSYCVY = aXYSYCVY(16);
        if (iAXYSYCVY != 0) {
            return this.aXYSYCVY.getInt(zDWsfFRp(iAXYSYCVY) + (i10 * 4));
        }
        return 0;
    }

    public MY3jR osx7Pl0E(int i10, ByteBuffer byteBuffer) {
        dUI84(i10, byteBuffer);
        return this;
    }

    public int q1ORKN() {
        int iAXYSYCVY = aXYSYCVY(4);
        if (iAXYSYCVY != 0) {
            return this.aXYSYCVY.getInt(iAXYSYCVY + this.eszJ2B0a);
        }
        return 0;
    }

    public short qLLw0g() {
        int iAXYSYCVY = aXYSYCVY(14);
        if (iAXYSYCVY != 0) {
            return this.aXYSYCVY.getShort(iAXYSYCVY + this.eszJ2B0a);
        }
        return (short) 0;
    }

    public int rjljd6i() {
        int iAXYSYCVY = aXYSYCVY(16);
        if (iAXYSYCVY != 0) {
            return ivfTYNl(iAXYSYCVY);
        }
        return 0;
    }

    public short uTIfLNK0() {
        int iAXYSYCVY = aXYSYCVY(8);
        if (iAXYSYCVY != 0) {
            return this.aXYSYCVY.getShort(iAXYSYCVY + this.eszJ2B0a);
        }
        return (short) 0;
    }

    public short uYRSwDm() {
        int iAXYSYCVY = aXYSYCVY(12);
        if (iAXYSYCVY != 0) {
            return this.aXYSYCVY.getShort(iAXYSYCVY + this.eszJ2B0a);
        }
        return (short) 0;
    }

    public boolean zPJpxWz() {
        int iAXYSYCVY = aXYSYCVY(6);
        return (iAXYSYCVY == 0 || this.aXYSYCVY.get(iAXYSYCVY + this.eszJ2B0a) == 0) ? false : true;
    }
}
