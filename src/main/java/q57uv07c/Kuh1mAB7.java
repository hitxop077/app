package q57uv07c;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Kuh1mAB7 implements HicDZW {
    public int aXYSYCVY;
    public HicDZW.MY3jR dUI84;
    public HicDZW.MY3jR ivfTYNl;
    public boolean mTWLV;
    public HicDZW.MY3jR oZ7qYn;
    public HicDZW.MY3jR osx7Pl0E;
    public ShortBuffer q1ORKN;
    public ByteBuffer qLLw0g;
    public boolean rjljd6i;
    public ByteBuffer uTIfLNK0;
    public long uYRSwDm;
    public long yxejkub;
    public FsJiNjAN zPJpxWz;
    public float eLbhX59K = 1.0f;
    public float zDWsfFRp = 1.0f;

    public Kuh1mAB7() {
        HicDZW.MY3jR mY3jR = HicDZW.MY3jR.ivfTYNl;
        this.ivfTYNl = mY3jR;
        this.osx7Pl0E = mY3jR;
        this.dUI84 = mY3jR;
        this.oZ7qYn = mY3jR;
        ByteBuffer byteBuffer = HicDZW.eszJ2B0a;
        this.qLLw0g = byteBuffer;
        this.q1ORKN = byteBuffer.asShortBuffer();
        this.uTIfLNK0 = byteBuffer;
        this.aXYSYCVY = -1;
    }

    @Override // q57uv07c.HicDZW
    public void aXYSYCVY(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            FsJiNjAN fsJiNjAN = (FsJiNjAN) t3jmd7k.MY3jR.ivfTYNl(this.zPJpxWz);
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.uYRSwDm += (long) iRemaining;
            fsJiNjAN.oyaOvpOs(shortBufferAsShortBuffer);
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
    }

    public void dUI84(float f10) {
        if (this.zDWsfFRp != f10) {
            this.zDWsfFRp = f10;
            this.rjljd6i = true;
        }
    }

    @Override // q57uv07c.HicDZW
    public boolean eLbhX59K() {
        if (!this.mTWLV) {
            return false;
        }
        FsJiNjAN fsJiNjAN = this.zPJpxWz;
        return fsJiNjAN == null || fsJiNjAN.qLLw0g() == 0;
    }

    @Override // q57uv07c.HicDZW
    public HicDZW.MY3jR eszJ2B0a(HicDZW.MY3jR mY3jR) throws HicDZW.AAnYcst {
        if (mY3jR.eLbhX59K != 2) {
            throw new HicDZW.AAnYcst(mY3jR);
        }
        int i10 = this.aXYSYCVY;
        if (i10 == -1) {
            i10 = mY3jR.eszJ2B0a;
        }
        this.ivfTYNl = mY3jR;
        HicDZW.MY3jR mY3jR2 = new HicDZW.MY3jR(i10, mY3jR.aXYSYCVY, 2);
        this.osx7Pl0E = mY3jR2;
        this.rjljd6i = true;
        return mY3jR2;
    }

    @Override // q57uv07c.HicDZW
    public void flush() {
        if (isActive()) {
            HicDZW.MY3jR mY3jR = this.ivfTYNl;
            this.dUI84 = mY3jR;
            HicDZW.MY3jR mY3jR2 = this.osx7Pl0E;
            this.oZ7qYn = mY3jR2;
            if (this.rjljd6i) {
                this.zPJpxWz = new FsJiNjAN(mY3jR.eszJ2B0a, mY3jR.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, mY3jR2.eszJ2B0a);
            } else {
                FsJiNjAN fsJiNjAN = this.zPJpxWz;
                if (fsJiNjAN != null) {
                    fsJiNjAN.rjljd6i();
                }
            }
        }
        this.uTIfLNK0 = HicDZW.eszJ2B0a;
        this.uYRSwDm = 0L;
        this.yxejkub = 0L;
        this.mTWLV = false;
    }

    @Override // q57uv07c.HicDZW
    public boolean isActive() {
        if (this.osx7Pl0E.eszJ2B0a != -1) {
            return Math.abs(this.eLbhX59K - 1.0f) >= 1.0E-4f || Math.abs(this.zDWsfFRp - 1.0f) >= 1.0E-4f || this.osx7Pl0E.eszJ2B0a != this.ivfTYNl.eszJ2B0a;
        }
        return false;
    }

    @Override // q57uv07c.HicDZW
    public ByteBuffer ivfTYNl() {
        int iQLLw0g;
        FsJiNjAN fsJiNjAN = this.zPJpxWz;
        if (fsJiNjAN != null && (iQLLw0g = fsJiNjAN.qLLw0g()) > 0) {
            if (this.qLLw0g.capacity() < iQLLw0g) {
                ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(iQLLw0g).order(ByteOrder.nativeOrder());
                this.qLLw0g = byteBufferOrder;
                this.q1ORKN = byteBufferOrder.asShortBuffer();
            } else {
                this.qLLw0g.clear();
                this.q1ORKN.clear();
            }
            fsJiNjAN.zPJpxWz(this.q1ORKN);
            this.yxejkub += (long) iQLLw0g;
            this.qLLw0g.limit(iQLLw0g);
            this.uTIfLNK0 = this.qLLw0g;
        }
        ByteBuffer byteBuffer = this.uTIfLNK0;
        this.uTIfLNK0 = HicDZW.eszJ2B0a;
        return byteBuffer;
    }

    public void oZ7qYn(float f10) {
        if (this.eLbhX59K != f10) {
            this.eLbhX59K = f10;
            this.rjljd6i = true;
        }
    }

    public long osx7Pl0E(long j10) {
        if (this.yxejkub < 1024) {
            return (long) (((double) this.eLbhX59K) * j10);
        }
        long jQ1ORKN = this.uYRSwDm - ((long) ((FsJiNjAN) t3jmd7k.MY3jR.ivfTYNl(this.zPJpxWz)).q1ORKN());
        int i10 = this.oZ7qYn.eszJ2B0a;
        int i11 = this.dUI84.eszJ2B0a;
        return i10 == i11 ? t3jmd7k.YcaGN.nZaGFW(j10, jQ1ORKN, this.yxejkub) : t3jmd7k.YcaGN.nZaGFW(j10, jQ1ORKN * ((long) i10), this.yxejkub * ((long) i11));
    }

    @Override // q57uv07c.HicDZW
    public void reset() {
        this.eLbhX59K = 1.0f;
        this.zDWsfFRp = 1.0f;
        HicDZW.MY3jR mY3jR = HicDZW.MY3jR.ivfTYNl;
        this.ivfTYNl = mY3jR;
        this.osx7Pl0E = mY3jR;
        this.dUI84 = mY3jR;
        this.oZ7qYn = mY3jR;
        ByteBuffer byteBuffer = HicDZW.eszJ2B0a;
        this.qLLw0g = byteBuffer;
        this.q1ORKN = byteBuffer.asShortBuffer();
        this.uTIfLNK0 = byteBuffer;
        this.aXYSYCVY = -1;
        this.rjljd6i = false;
        this.zPJpxWz = null;
        this.uYRSwDm = 0L;
        this.yxejkub = 0L;
        this.mTWLV = false;
    }

    @Override // q57uv07c.HicDZW
    public void zDWsfFRp() {
        FsJiNjAN fsJiNjAN = this.zPJpxWz;
        if (fsJiNjAN != null) {
            fsJiNjAN.rtsRj();
        }
        this.mTWLV = true;
    }
}
