package Aa;

import java.nio.ByteOrder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class QChIE25g extends B7egvu {
    public final p269io.netty.util.LksRT6 unpHX;

    public QChIE25g(VI3TfJlk vI3TfJlk, p269io.netty.util.LksRT6 lksRT6) {
        super(vI3TfJlk);
        this.unpHX = (p269io.netty.util.LksRT6) p269io.netty.util.internal.VVpVRy.eLbhX59K(lksRT6, "leak");
    }

    public final void aaT6EaG(Bv3FS bv3FS) {
        this.unpHX.aXYSYCVY(bv3FS);
    }

    public final UjGBKKw cS1hSU(Bv3FS bv3FS) {
        return newLeakAwareByteBuf(bv3FS, unwrap(), this.unpHX);
    }

    @Override // Aa.B7egvu, Aa.MY3jR, Aa.Bv3FS
    public Bv3FS duplicate() {
        return cS1hSU(super.duplicate());
    }

    public UjGBKKw newLeakAwareByteBuf(Bv3FS bv3FS, Bv3FS bv3FS2, p269io.netty.util.LksRT6 lksRT6) {
        return new UjGBKKw(bv3FS, bv3FS2, lksRT6);
    }

    @Override // Aa.B7egvu, Aa.MY3jR, Aa.Bv3FS
    public Bv3FS order(ByteOrder byteOrder) {
        return order() == byteOrder ? this : cS1hSU(super.order(byteOrder));
    }

    @Override // Aa.B7egvu, Aa.N1vNRFSd, p269io.netty.util.JmXmcSi
    public boolean release() {
        Bv3FS bv3FSUnwrap = unwrap();
        if (!super.release()) {
            return false;
        }
        aaT6EaG(bv3FSUnwrap);
        return true;
    }

    @Override // Aa.B7egvu, Aa.MY3jR, Aa.Bv3FS
    public Bv3FS retainedDuplicate() {
        return cS1hSU(super.retainedDuplicate());
    }

    @Override // Aa.B7egvu, Aa.MY3jR, Aa.Bv3FS
    public Bv3FS slice() {
        return cS1hSU(super.slice());
    }

    @Override // Aa.B7egvu, Aa.MY3jR, Aa.Bv3FS
    public Bv3FS slice(int i10, int i11) {
        return cS1hSU(super.slice(i10, i11));
    }

    @Override // Aa.B7egvu, Aa.VI3TfJlk, Aa.N1vNRFSd, p269io.netty.util.JmXmcSi
    public boolean release(int i10) {
        Bv3FS bv3FSUnwrap = unwrap();
        if (!super.release(i10)) {
            return false;
        }
        aaT6EaG(bv3FSUnwrap);
        return true;
    }
}
