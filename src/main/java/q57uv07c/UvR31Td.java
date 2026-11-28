package q57uv07c;

import java.nio.ByteBuffer;
import kotlin.UByte;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class UvR31Td extends LksRT6 {
    public static final int rjljd6i = Float.floatToIntBits(Float.NaN);

    public static void q1ORKN(int i10, ByteBuffer byteBuffer) {
        int iFloatToIntBits = Float.floatToIntBits((float) (((double) i10) * 4.656612875245797E-10d));
        if (iFloatToIntBits == rjljd6i) {
            iFloatToIntBits = Float.floatToIntBits(0.0f);
        }
        byteBuffer.putInt(iFloatToIntBits);
    }

    @Override // q57uv07c.HicDZW
    public void aXYSYCVY(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferQLLw0g;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i10 = iLimit - iPosition;
        int i11 = this.aXYSYCVY.eLbhX59K;
        if (i11 == 536870912) {
            byteBufferQLLw0g = qLLw0g((i10 / 3) * 4);
            while (iPosition < iLimit) {
                q1ORKN(((byteBuffer.get(iPosition) & UByte.MAX_VALUE) << 8) | ((byteBuffer.get(iPosition + 1) & UByte.MAX_VALUE) << 16) | ((byteBuffer.get(iPosition + 2) & UByte.MAX_VALUE) << 24), byteBufferQLLw0g);
                iPosition += 3;
            }
        } else {
            if (i11 != 805306368) {
                throw new IllegalStateException();
            }
            byteBufferQLLw0g = qLLw0g(i10);
            while (iPosition < iLimit) {
                q1ORKN((byteBuffer.get(iPosition) & UByte.MAX_VALUE) | ((byteBuffer.get(iPosition + 1) & UByte.MAX_VALUE) << 8) | ((byteBuffer.get(iPosition + 2) & UByte.MAX_VALUE) << 16) | ((byteBuffer.get(iPosition + 3) & UByte.MAX_VALUE) << 24), byteBufferQLLw0g);
                iPosition += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferQLLw0g.flip();
    }

    @Override // q57uv07c.LksRT6
    public HicDZW.MY3jR dUI84(HicDZW.MY3jR mY3jR) throws HicDZW.AAnYcst {
        int i10 = mY3jR.eLbhX59K;
        if (t3jmd7k.YcaGN.ajI4U(i10)) {
            return i10 != 4 ? new HicDZW.MY3jR(mY3jR.eszJ2B0a, mY3jR.aXYSYCVY, 4) : HicDZW.MY3jR.ivfTYNl;
        }
        throw new HicDZW.AAnYcst(mY3jR);
    }
}
