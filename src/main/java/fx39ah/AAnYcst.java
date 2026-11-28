package fx39ah;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst extends RFQ3AA8 {
    public static AAnYcst oZ7qYn(ByteBuffer byteBuffer) {
        return rjljd6i(byteBuffer, new AAnYcst());
    }

    public static AAnYcst rjljd6i(ByteBuffer byteBuffer, AAnYcst aAnYcst) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return aAnYcst.osx7Pl0E(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public void dUI84(int i10, ByteBuffer byteBuffer) {
        eLbhX59K(i10, byteBuffer);
    }

    public AAnYcst osx7Pl0E(int i10, ByteBuffer byteBuffer) {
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

    public int qLLw0g() {
        int iAXYSYCVY = aXYSYCVY(6);
        if (iAXYSYCVY != 0) {
            return ivfTYNl(iAXYSYCVY);
        }
        return 0;
    }

    public MY3jR zPJpxWz(MY3jR mY3jR, int i10) {
        int iAXYSYCVY = aXYSYCVY(6);
        if (iAXYSYCVY != 0) {
            return mY3jR.osx7Pl0E(eszJ2B0a(zDWsfFRp(iAXYSYCVY) + (i10 * 4)), this.aXYSYCVY);
        }
        return null;
    }
}
