package q57uv07c;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class BgOcqi extends LksRT6 {
    public int jAM6dcNA;
    public int mTWLV;
    public long oyaOvpOs;
    public int q1ORKN;
    public final short qLLw0g;
    public int rJCQt16;
    public final long rjljd6i;
    public boolean rtsRj;
    public boolean uTIfLNK0;
    public byte[] uYRSwDm;
    public byte[] yxejkub;
    public final long zPJpxWz;

    public BgOcqi() {
        this(150000L, 20000L, (short) 1024);
    }

    @Override // q57uv07c.HicDZW
    public void aXYSYCVY(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining() && !osx7Pl0E()) {
            int i10 = this.mTWLV;
            if (i10 == 0) {
                rtsRj(byteBuffer);
            } else if (i10 == 1) {
                jAM6dcNA(byteBuffer);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException();
                }
                oyaOvpOs(byteBuffer);
            }
        }
    }

    public final void bsO5Vo(ByteBuffer byteBuffer, byte[] bArr, int i10) {
        int iMin = Math.min(byteBuffer.remaining(), this.jAM6dcNA);
        int i11 = this.jAM6dcNA - iMin;
        System.arraycopy(bArr, i10 - i11, this.yxejkub, 0, i11);
        byteBuffer.position(byteBuffer.limit() - iMin);
        byteBuffer.get(this.yxejkub, i11, iMin);
    }

    @Override // q57uv07c.LksRT6
    public HicDZW.MY3jR dUI84(HicDZW.MY3jR mY3jR) throws HicDZW.AAnYcst {
        if (mY3jR.eLbhX59K == 2) {
            return this.uTIfLNK0 ? mY3jR : HicDZW.MY3jR.ivfTYNl;
        }
        throw new HicDZW.AAnYcst(mY3jR);
    }

    @Override // q57uv07c.LksRT6, q57uv07c.HicDZW
    public boolean isActive() {
        return this.uTIfLNK0;
    }

    public final void jAM6dcNA(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        int iUYRSwDm = uYRSwDm(byteBuffer);
        int iPosition = iUYRSwDm - byteBuffer.position();
        byte[] bArr = this.uYRSwDm;
        int length = bArr.length;
        int i10 = this.rJCQt16;
        int i11 = length - i10;
        if (iUYRSwDm < iLimit && iPosition < i11) {
            rJCQt16(bArr, i10);
            this.rJCQt16 = 0;
            this.mTWLV = 0;
            return;
        }
        int iMin = Math.min(iPosition, i11);
        byteBuffer.limit(byteBuffer.position() + iMin);
        byteBuffer.get(this.uYRSwDm, this.rJCQt16, iMin);
        int i12 = this.rJCQt16 + iMin;
        this.rJCQt16 = i12;
        byte[] bArr2 = this.uYRSwDm;
        if (i12 == bArr2.length) {
            if (this.rtsRj) {
                rJCQt16(bArr2, this.jAM6dcNA);
                this.oyaOvpOs += (long) ((this.rJCQt16 - (this.jAM6dcNA * 2)) / this.q1ORKN);
            } else {
                this.oyaOvpOs += (long) ((i12 - this.jAM6dcNA) / this.q1ORKN);
            }
            bsO5Vo(byteBuffer, this.uYRSwDm, this.rJCQt16);
            this.rJCQt16 = 0;
            this.mTWLV = 2;
        }
        byteBuffer.limit(iLimit);
    }

    public final void mTWLV(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        qLLw0g(iRemaining).put(byteBuffer).flip();
        if (iRemaining > 0) {
            this.rtsRj = true;
        }
    }

    public void n84TFkA9(boolean z10) {
        this.uTIfLNK0 = z10;
    }

    @Override // q57uv07c.LksRT6
    public void oZ7qYn() {
        if (this.uTIfLNK0) {
            this.q1ORKN = this.aXYSYCVY.zDWsfFRp;
            int iQ1ORKN = q1ORKN(this.rjljd6i) * this.q1ORKN;
            if (this.uYRSwDm.length != iQ1ORKN) {
                this.uYRSwDm = new byte[iQ1ORKN];
            }
            int iQ1ORKN2 = q1ORKN(this.zPJpxWz) * this.q1ORKN;
            this.jAM6dcNA = iQ1ORKN2;
            if (this.yxejkub.length != iQ1ORKN2) {
                this.yxejkub = new byte[iQ1ORKN2];
            }
        }
        this.mTWLV = 0;
        this.oyaOvpOs = 0L;
        this.rJCQt16 = 0;
        this.rtsRj = false;
    }

    public final void oyaOvpOs(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        int iUYRSwDm = uYRSwDm(byteBuffer);
        byteBuffer.limit(iUYRSwDm);
        this.oyaOvpOs += (long) (byteBuffer.remaining() / this.q1ORKN);
        bsO5Vo(byteBuffer, this.yxejkub, this.jAM6dcNA);
        if (iUYRSwDm < iLimit) {
            rJCQt16(this.yxejkub, this.jAM6dcNA);
            this.mTWLV = 0;
            byteBuffer.limit(iLimit);
        }
    }

    public final int q1ORKN(long j10) {
        return (int) ((j10 * ((long) this.aXYSYCVY.eszJ2B0a)) / 1000000);
    }

    public final void rJCQt16(byte[] bArr, int i10) {
        qLLw0g(i10).put(bArr, 0, i10).flip();
        if (i10 > 0) {
            this.rtsRj = true;
        }
    }

    @Override // q57uv07c.LksRT6
    public void rjljd6i() {
        int i10 = this.rJCQt16;
        if (i10 > 0) {
            rJCQt16(this.uYRSwDm, i10);
        }
        if (this.rtsRj) {
            return;
        }
        this.oyaOvpOs += (long) (this.jAM6dcNA / this.q1ORKN);
    }

    public final void rtsRj(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + this.uYRSwDm.length));
        int iUTIfLNK0 = uTIfLNK0(byteBuffer);
        if (iUTIfLNK0 == byteBuffer.position()) {
            this.mTWLV = 1;
        } else {
            byteBuffer.limit(iUTIfLNK0);
            mTWLV(byteBuffer);
        }
        byteBuffer.limit(iLimit);
    }

    public final int uTIfLNK0(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        do {
            iLimit -= 2;
            if (iLimit < byteBuffer.position()) {
                return byteBuffer.position();
            }
        } while (Math.abs((int) byteBuffer.getShort(iLimit)) <= this.qLLw0g);
        int i10 = this.q1ORKN;
        return ((iLimit / i10) * i10) + i10;
    }

    public final int uYRSwDm(ByteBuffer byteBuffer) {
        for (int iPosition = byteBuffer.position(); iPosition < byteBuffer.limit(); iPosition += 2) {
            if (Math.abs((int) byteBuffer.getShort(iPosition)) > this.qLLw0g) {
                int i10 = this.q1ORKN;
                return i10 * (iPosition / i10);
            }
        }
        return byteBuffer.limit();
    }

    public long yxejkub() {
        return this.oyaOvpOs;
    }

    @Override // q57uv07c.LksRT6
    public void zPJpxWz() {
        this.uTIfLNK0 = false;
        this.jAM6dcNA = 0;
        byte[] bArr = t3jmd7k.YcaGN.osx7Pl0E;
        this.uYRSwDm = bArr;
        this.yxejkub = bArr;
    }

    public BgOcqi(long j10, long j11, short s10) {
        t3jmd7k.MY3jR.eszJ2B0a(j11 <= j10);
        this.rjljd6i = j10;
        this.zPJpxWz = j11;
        this.qLLw0g = s10;
        byte[] bArr = t3jmd7k.YcaGN.osx7Pl0E;
        this.uYRSwDm = bArr;
        this.yxejkub = bArr;
    }
}
