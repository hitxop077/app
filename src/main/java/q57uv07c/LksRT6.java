package q57uv07c;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class LksRT6 implements HicDZW {
    public HicDZW.MY3jR aXYSYCVY;
    public ByteBuffer dUI84;
    public HicDZW.MY3jR eLbhX59K;
    public HicDZW.MY3jR ivfTYNl;
    public boolean oZ7qYn;
    public ByteBuffer osx7Pl0E;
    public HicDZW.MY3jR zDWsfFRp;

    public LksRT6() {
        ByteBuffer byteBuffer = HicDZW.eszJ2B0a;
        this.osx7Pl0E = byteBuffer;
        this.dUI84 = byteBuffer;
        HicDZW.MY3jR mY3jR = HicDZW.MY3jR.ivfTYNl;
        this.zDWsfFRp = mY3jR;
        this.ivfTYNl = mY3jR;
        this.aXYSYCVY = mY3jR;
        this.eLbhX59K = mY3jR;
    }

    public abstract HicDZW.MY3jR dUI84(HicDZW.MY3jR mY3jR);

    @Override // q57uv07c.HicDZW
    public boolean eLbhX59K() {
        return this.oZ7qYn && this.dUI84 == HicDZW.eszJ2B0a;
    }

    @Override // q57uv07c.HicDZW
    public final HicDZW.MY3jR eszJ2B0a(HicDZW.MY3jR mY3jR) {
        this.zDWsfFRp = mY3jR;
        this.ivfTYNl = dUI84(mY3jR);
        return isActive() ? this.ivfTYNl : HicDZW.MY3jR.ivfTYNl;
    }

    @Override // q57uv07c.HicDZW
    public final void flush() {
        this.dUI84 = HicDZW.eszJ2B0a;
        this.oZ7qYn = false;
        this.aXYSYCVY = this.zDWsfFRp;
        this.eLbhX59K = this.ivfTYNl;
        oZ7qYn();
    }

    @Override // q57uv07c.HicDZW
    public boolean isActive() {
        return this.ivfTYNl != HicDZW.MY3jR.ivfTYNl;
    }

    @Override // q57uv07c.HicDZW
    public ByteBuffer ivfTYNl() {
        ByteBuffer byteBuffer = this.dUI84;
        this.dUI84 = HicDZW.eszJ2B0a;
        return byteBuffer;
    }

    public final boolean osx7Pl0E() {
        return this.dUI84.hasRemaining();
    }

    public final ByteBuffer qLLw0g(int i10) {
        if (this.osx7Pl0E.capacity() < i10) {
            this.osx7Pl0E = ByteBuffer.allocateDirect(i10).order(ByteOrder.nativeOrder());
        } else {
            this.osx7Pl0E.clear();
        }
        ByteBuffer byteBuffer = this.osx7Pl0E;
        this.dUI84 = byteBuffer;
        return byteBuffer;
    }

    @Override // q57uv07c.HicDZW
    public final void reset() {
        flush();
        this.osx7Pl0E = HicDZW.eszJ2B0a;
        HicDZW.MY3jR mY3jR = HicDZW.MY3jR.ivfTYNl;
        this.zDWsfFRp = mY3jR;
        this.ivfTYNl = mY3jR;
        this.aXYSYCVY = mY3jR;
        this.eLbhX59K = mY3jR;
        zPJpxWz();
    }

    @Override // q57uv07c.HicDZW
    public final void zDWsfFRp() {
        this.oZ7qYn = true;
        rjljd6i();
    }

    public void oZ7qYn() {
    }

    public void rjljd6i() {
    }

    public void zPJpxWz() {
    }
}
