package q57uv07c;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RkdvoZ extends LksRT6 {
    public int[] rjljd6i;
    public int[] zPJpxWz;

    @Override // q57uv07c.HicDZW
    public void aXYSYCVY(ByteBuffer byteBuffer) {
        int[] iArr = (int[]) t3jmd7k.MY3jR.ivfTYNl(this.zPJpxWz);
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferQLLw0g = qLLw0g(((iLimit - iPosition) / this.aXYSYCVY.zDWsfFRp) * this.eLbhX59K.zDWsfFRp);
        while (iPosition < iLimit) {
            for (int i10 : iArr) {
                byteBufferQLLw0g.putShort(byteBuffer.getShort((i10 * 2) + iPosition));
            }
            iPosition += this.aXYSYCVY.zDWsfFRp;
        }
        byteBuffer.position(iLimit);
        byteBufferQLLw0g.flip();
    }

    @Override // q57uv07c.LksRT6
    public HicDZW.MY3jR dUI84(HicDZW.MY3jR mY3jR) throws HicDZW.AAnYcst {
        int[] iArr = this.rjljd6i;
        if (iArr == null) {
            return HicDZW.MY3jR.ivfTYNl;
        }
        if (mY3jR.eLbhX59K != 2) {
            throw new HicDZW.AAnYcst(mY3jR);
        }
        boolean z10 = mY3jR.aXYSYCVY != iArr.length;
        int i10 = 0;
        while (i10 < iArr.length) {
            int i11 = iArr[i10];
            if (i11 >= mY3jR.aXYSYCVY) {
                throw new HicDZW.AAnYcst(mY3jR);
            }
            z10 |= i11 != i10;
            i10++;
        }
        return z10 ? new HicDZW.MY3jR(mY3jR.eszJ2B0a, iArr.length, 2) : HicDZW.MY3jR.ivfTYNl;
    }

    @Override // q57uv07c.LksRT6
    public void oZ7qYn() {
        this.zPJpxWz = this.rjljd6i;
    }

    public void q1ORKN(int[] iArr) {
        this.rjljd6i = iArr;
    }

    @Override // q57uv07c.LksRT6
    public void zPJpxWz() {
        this.zPJpxWz = null;
        this.rjljd6i = null;
    }
}
