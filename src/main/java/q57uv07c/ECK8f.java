package q57uv07c;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ECK8f extends LksRT6 {
    public int q1ORKN;
    public boolean qLLw0g;
    public int rjljd6i;
    public byte[] uTIfLNK0 = t3jmd7k.YcaGN.osx7Pl0E;
    public int uYRSwDm;
    public long yxejkub;
    public int zPJpxWz;

    @Override // q57uv07c.HicDZW
    public void aXYSYCVY(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i10 = iLimit - iPosition;
        if (i10 == 0) {
            return;
        }
        int iMin = Math.min(i10, this.q1ORKN);
        this.yxejkub += (long) (iMin / this.aXYSYCVY.zDWsfFRp);
        this.q1ORKN -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.q1ORKN > 0) {
            return;
        }
        int i11 = i10 - iMin;
        int length = (this.uYRSwDm + i11) - this.uTIfLNK0.length;
        ByteBuffer byteBufferQLLw0g = qLLw0g(length);
        int iMTWLV = t3jmd7k.YcaGN.mTWLV(length, 0, this.uYRSwDm);
        byteBufferQLLw0g.put(this.uTIfLNK0, 0, iMTWLV);
        int iMTWLV2 = t3jmd7k.YcaGN.mTWLV(length - iMTWLV, 0, i11);
        byteBuffer.limit(byteBuffer.position() + iMTWLV2);
        byteBufferQLLw0g.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i12 = i11 - iMTWLV2;
        int i13 = this.uYRSwDm - iMTWLV;
        this.uYRSwDm = i13;
        byte[] bArr = this.uTIfLNK0;
        System.arraycopy(bArr, iMTWLV, bArr, 0, i13);
        byteBuffer.get(this.uTIfLNK0, this.uYRSwDm, i12);
        this.uYRSwDm += i12;
        byteBufferQLLw0g.flip();
    }

    @Override // q57uv07c.LksRT6
    public HicDZW.MY3jR dUI84(HicDZW.MY3jR mY3jR) throws HicDZW.AAnYcst {
        if (mY3jR.eLbhX59K != 2) {
            throw new HicDZW.AAnYcst(mY3jR);
        }
        this.qLLw0g = true;
        return (this.rjljd6i == 0 && this.zPJpxWz == 0) ? HicDZW.MY3jR.ivfTYNl : mY3jR;
    }

    @Override // q57uv07c.LksRT6, q57uv07c.HicDZW
    public boolean eLbhX59K() {
        return super.eLbhX59K() && this.uYRSwDm == 0;
    }

    @Override // q57uv07c.LksRT6, q57uv07c.HicDZW
    public ByteBuffer ivfTYNl() {
        int i10;
        if (super.eLbhX59K() && (i10 = this.uYRSwDm) > 0) {
            qLLw0g(i10).put(this.uTIfLNK0, 0, this.uYRSwDm).flip();
            this.uYRSwDm = 0;
        }
        return super.ivfTYNl();
    }

    @Override // q57uv07c.LksRT6
    public void oZ7qYn() {
        if (this.qLLw0g) {
            this.qLLw0g = false;
            int i10 = this.zPJpxWz;
            int i11 = this.aXYSYCVY.zDWsfFRp;
            this.uTIfLNK0 = new byte[i10 * i11];
            this.q1ORKN = this.rjljd6i * i11;
        }
        this.uYRSwDm = 0;
    }

    public long q1ORKN() {
        return this.yxejkub;
    }

    @Override // q57uv07c.LksRT6
    public void rjljd6i() {
        if (this.qLLw0g) {
            int i10 = this.uYRSwDm;
            if (i10 > 0) {
                this.yxejkub += (long) (i10 / this.aXYSYCVY.zDWsfFRp);
            }
            this.uYRSwDm = 0;
        }
    }

    public void uTIfLNK0() {
        this.yxejkub = 0L;
    }

    public void uYRSwDm(int i10, int i11) {
        this.rjljd6i = i10;
        this.zPJpxWz = i11;
    }

    @Override // q57uv07c.LksRT6
    public void zPJpxWz() {
        this.uTIfLNK0 = t3jmd7k.YcaGN.osx7Pl0E;
    }
}
