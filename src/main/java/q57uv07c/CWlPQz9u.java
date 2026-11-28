package q57uv07c;

import java.nio.ByteBuffer;
import kotlin.UByte;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class CWlPQz9u extends LksRT6 {
    @Override // q57uv07c.HicDZW
    public void aXYSYCVY(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i10 = iLimit - iPosition;
        int i11 = this.aXYSYCVY.eLbhX59K;
        if (i11 == 3) {
            i10 *= 2;
        } else if (i11 == 4) {
            i10 /= 2;
        } else if (i11 != 268435456) {
            if (i11 != 536870912) {
                if (i11 != 805306368) {
                    throw new IllegalStateException();
                }
                i10 /= 2;
            } else {
                i10 /= 3;
                i10 *= 2;
            }
        }
        ByteBuffer byteBufferQLLw0g = qLLw0g(i10);
        int i12 = this.aXYSYCVY.eLbhX59K;
        if (i12 == 3) {
            while (iPosition < iLimit) {
                byteBufferQLLw0g.put((byte) 0);
                byteBufferQLLw0g.put((byte) ((byteBuffer.get(iPosition) & UByte.MAX_VALUE) - 128));
                iPosition++;
            }
        } else if (i12 == 4) {
            while (iPosition < iLimit) {
                short sYxejkub = (short) (t3jmd7k.YcaGN.yxejkub(byteBuffer.getFloat(iPosition), -1.0f, 1.0f) * 32767.0f);
                byteBufferQLLw0g.put((byte) (sYxejkub & 255));
                byteBufferQLLw0g.put((byte) ((sYxejkub >> 8) & 255));
                iPosition += 4;
            }
        } else if (i12 == 268435456) {
            while (iPosition < iLimit) {
                byteBufferQLLw0g.put(byteBuffer.get(iPosition + 1));
                byteBufferQLLw0g.put(byteBuffer.get(iPosition));
                iPosition += 2;
            }
        } else if (i12 == 536870912) {
            while (iPosition < iLimit) {
                byteBufferQLLw0g.put(byteBuffer.get(iPosition + 1));
                byteBufferQLLw0g.put(byteBuffer.get(iPosition + 2));
                iPosition += 3;
            }
        } else {
            if (i12 != 805306368) {
                throw new IllegalStateException();
            }
            while (iPosition < iLimit) {
                byteBufferQLLw0g.put(byteBuffer.get(iPosition + 2));
                byteBufferQLLw0g.put(byteBuffer.get(iPosition + 3));
                iPosition += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferQLLw0g.flip();
    }

    @Override // q57uv07c.LksRT6
    public HicDZW.MY3jR dUI84(HicDZW.MY3jR mY3jR) throws HicDZW.AAnYcst {
        int i10 = mY3jR.eLbhX59K;
        if (i10 == 3 || i10 == 2 || i10 == 268435456 || i10 == 536870912 || i10 == 805306368 || i10 == 4) {
            return i10 != 2 ? new HicDZW.MY3jR(mY3jR.eszJ2B0a, mY3jR.aXYSYCVY, 2) : HicDZW.MY3jR.ivfTYNl;
        }
        throw new HicDZW.AAnYcst(mY3jR);
    }
}
