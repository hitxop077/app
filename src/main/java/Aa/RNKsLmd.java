package Aa;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RNKsLmd extends AliKj1I {
    public static final p269io.netty.util.internal.Bv3FS c7YX1WU9 = p269io.netty.util.internal.Bv3FS.aXYSYCVY(new MY3jR());
    public long lxTJQA;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements io.netty.util.internal.Bv3FS.AAnYcst {
        @Override // io.netty.util.internal.Bv3FS.AAnYcst
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public RNKsLmd eszJ2B0a(io.netty.util.internal.Bv3FS.MY3jR mY3jR) {
            return new RNKsLmd(mY3jR, 0, null);
        }
    }

    public /* synthetic */ RNKsLmd(io.netty.util.internal.Bv3FS.MY3jR mY3jR, int i10, MY3jR mY3jR2) {
        this(mY3jR, i10);
    }

    private long fJF5ikJ(int i10) {
        return this.lxTJQA + ((long) i10);
    }

    public static RNKsLmd kuaYnerb(int i10) {
        RNKsLmd rNKsLmd = (RNKsLmd) c7YX1WU9.eszJ2B0a();
        rNKsLmd.e0iijGfH(i10);
        return rNKsLmd;
    }

    @Override // Aa.MY3jR
    public long akPTh9t(int i10) {
        return AL02fFI.qLLw0g(fJF5ikJ(i10));
    }

    @Override // Aa.Bv3FS
    public byte[] array() {
        throw new UnsupportedOperationException("direct buffer");
    }

    @Override // Aa.Bv3FS
    public int arrayOffset() {
        throw new UnsupportedOperationException("direct buffer");
    }

    @Override // Aa.MY3jR
    public void baBvqf(int i10, int i11) {
        AL02fFI.oyaOvpOs(fJF5ikJ(i10), (byte) i11);
    }

    @Override // Aa.MY3jR
    public byte bzHsCEa(int i10) {
        return AL02fFI.aXYSYCVY(fJF5ikJ(i10));
    }

    @Override // Aa.Bv3FS
    public Bv3FS copy(int i10, int i11) {
        return AL02fFI.eszJ2B0a(this, fJF5ikJ(i10), i10, i11);
    }

    @Override // Aa.MY3jR
    public short dhljW(int i10) {
        return AL02fFI.yxejkub(fJF5ikJ(i10));
    }

    @Override // Aa.MY3jR
    public O0DWnU gGesuy64() {
        return p269io.netty.util.internal.U080F.htsFy() ? new VX4rr(this) : super.gGesuy64();
    }

    @Override // Aa.Bv3FS
    public Bv3FS getBytes(int i10, Bv3FS bv3FS, int i11, int i12) {
        AL02fFI.zDWsfFRp(this, fJF5ikJ(i10), i10, bv3FS, i11, i12);
        return this;
    }

    @Override // Aa.Bv3FS
    public boolean hasArray() {
        return false;
    }

    @Override // Aa.Bv3FS
    public boolean hasMemoryAddress() {
        return true;
    }

    @Override // Aa.Bv3FS
    public boolean isDirect() {
        return true;
    }

    @Override // Aa.AliKj1I
    public void ixFdeR(XR9Xco xR9Xco, ByteBuffer byteBuffer, long j10, int i10, int i11, int i12, PGzD6265 pGzD6265) {
        super.ixFdeR(xR9Xco, byteBuffer, j10, i10, i11, i12, pGzD6265);
        xtDvlagA();
    }

    @Override // Aa.AliKj1I
    /* JADX INFO: renamed from: k3b39g5, reason: merged with bridge method [inline-methods] */
    public ByteBuffer g6RGH0(ByteBuffer byteBuffer) {
        return byteBuffer.duplicate();
    }

    @Override // Aa.MY3jR
    public int kOOHmYh(int i10) {
        return AL02fFI.dUI84(fJF5ikJ(i10));
    }

    @Override // Aa.Bv3FS
    public long memoryAddress() {
        sgCXktTD();
        return this.lxTJQA;
    }

    @Override // Aa.AliKj1I
    public void nCkWf(XR9Xco xR9Xco, int i10) {
        super.nCkWf(xR9Xco, i10);
        xtDvlagA();
    }

    @Override // Aa.MY3jR
    public void oFBLnx7(int i10, int i11) {
        AL02fFI.eTQUrp(fJF5ikJ(i10), i11);
    }

    @Override // Aa.MY3jR
    public short oqgjooY(int i10) {
        return AL02fFI.uTIfLNK0(fJF5ikJ(i10));
    }

    @Override // Aa.MY3jR
    public int pXVfQS(int i10) {
        return AL02fFI.rJCQt16(fJF5ikJ(i10));
    }

    @Override // Aa.Bv3FS
    public Bv3FS setBytes(int i10, Bv3FS bv3FS, int i11, int i12) {
        AL02fFI.bsO5Vo(this, fJF5ikJ(i10), i10, bv3FS, i11, i12);
        return this;
    }

    @Override // Aa.MY3jR
    public int wZvYQ(int i10) {
        return AL02fFI.rjljd6i(fJF5ikJ(i10));
    }

    public final void xtDvlagA() {
        this.lxTJQA = p269io.netty.util.internal.U080F.rtsRj((ByteBuffer) this.ytgMq) + ((long) this.lw3QOa);
    }

    @Override // Aa.MY3jR
    public void zlPyDfl(int i10, int i11) {
        AL02fFI.eImdmIyv(fJF5ikJ(i10), i11);
    }

    public RNKsLmd(io.netty.util.internal.Bv3FS.MY3jR mY3jR, int i10) {
        super(mY3jR, i10);
    }

    @Override // Aa.Bv3FS
    public Bv3FS getBytes(int i10, byte[] bArr, int i11, int i12) {
        AL02fFI.osx7Pl0E(this, fJF5ikJ(i10), i10, bArr, i11, i12);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS setBytes(int i10, byte[] bArr, int i11, int i12) {
        AL02fFI.c1pvtY(this, fJF5ikJ(i10), i10, bArr, i11, i12);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS setBytes(int i10, ByteBuffer byteBuffer) {
        AL02fFI.sMxPLer(this, fJF5ikJ(i10), i10, byteBuffer);
        return this;
    }
}
