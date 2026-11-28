package Aa;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class Qq2TyU2J extends AliKj1I {
    public static final p269io.netty.util.internal.Bv3FS lxTJQA = p269io.netty.util.internal.Bv3FS.aXYSYCVY(new MY3jR());

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements io.netty.util.internal.Bv3FS.AAnYcst {
        @Override // io.netty.util.internal.Bv3FS.AAnYcst
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public Qq2TyU2J eszJ2B0a(io.netty.util.internal.Bv3FS.MY3jR mY3jR) {
            return new Qq2TyU2J(mY3jR, 0);
        }
    }

    public Qq2TyU2J(io.netty.util.internal.Bv3FS.MY3jR mY3jR, int i10) {
        super(mY3jR, i10);
    }

    public static Qq2TyU2J fJF5ikJ(int i10) {
        Qq2TyU2J qq2TyU2J = (Qq2TyU2J) lxTJQA.eszJ2B0a();
        qq2TyU2J.e0iijGfH(i10);
        return qq2TyU2J;
    }

    @Override // Aa.MY3jR
    public long akPTh9t(int i10) {
        return O5Z56VT6.zDWsfFRp((byte[]) this.ytgMq, pjLCAo(i10));
    }

    @Override // Aa.Bv3FS
    public final byte[] array() {
        sgCXktTD();
        return (byte[]) this.ytgMq;
    }

    @Override // Aa.Bv3FS
    public final int arrayOffset() {
        return this.lw3QOa;
    }

    @Override // Aa.MY3jR
    public void baBvqf(int i10, int i11) {
        O5Z56VT6.oZ7qYn((byte[]) this.ytgMq, pjLCAo(i10), i11);
    }

    @Override // Aa.MY3jR
    public byte bzHsCEa(int i10) {
        return O5Z56VT6.eszJ2B0a((byte[]) this.ytgMq, pjLCAo(i10));
    }

    @Override // Aa.Bv3FS
    public final Bv3FS copy(int i10, int i11) {
        qCP0O(i10, i11);
        return alloc().heapBuffer(i11, maxCapacity()).writeBytes((byte[]) this.ytgMq, pjLCAo(i10), i11);
    }

    @Override // Aa.MY3jR
    public short dhljW(int i10) {
        return O5Z56VT6.osx7Pl0E((byte[]) this.ytgMq, pjLCAo(i10));
    }

    @Override // Aa.Bv3FS
    public final Bv3FS getBytes(int i10, Bv3FS bv3FS, int i11, int i12) {
        supclA(i10, i12, i11, bv3FS.capacity());
        if (bv3FS.hasMemoryAddress() && p269io.netty.util.internal.U080F.sVizei()) {
            p269io.netty.util.internal.U080F.mTWLV((byte[]) this.ytgMq, pjLCAo(i10), ((long) i11) + bv3FS.memoryAddress(), i12);
            return this;
        }
        if (bv3FS.hasArray()) {
            getBytes(i10, bv3FS.array(), bv3FS.arrayOffset() + i11, i12);
            return this;
        }
        bv3FS.setBytes(i11, (byte[]) this.ytgMq, pjLCAo(i10), i12);
        return this;
    }

    @Override // Aa.Bv3FS
    public final boolean hasArray() {
        return true;
    }

    @Override // Aa.Bv3FS
    public final boolean hasMemoryAddress() {
        return false;
    }

    @Override // Aa.Bv3FS
    public final boolean isDirect() {
        return false;
    }

    @Override // Aa.AliKj1I
    public final ByteBuffer k85yoboL(int i10, int i11) {
        qCP0O(i10, i11);
        return ByteBuffer.wrap((byte[]) this.ytgMq, pjLCAo(i10), i11).slice();
    }

    @Override // Aa.MY3jR
    public int kOOHmYh(int i10) {
        return O5Z56VT6.aXYSYCVY((byte[]) this.ytgMq, pjLCAo(i10));
    }

    @Override // Aa.Bv3FS
    public final long memoryAddress() {
        throw new UnsupportedOperationException();
    }

    @Override // Aa.MY3jR
    public void oFBLnx7(int i10, int i11) {
        O5Z56VT6.zPJpxWz((byte[]) this.ytgMq, pjLCAo(i10), i11);
    }

    @Override // Aa.MY3jR
    public short oqgjooY(int i10) {
        return O5Z56VT6.ivfTYNl((byte[]) this.ytgMq, pjLCAo(i10));
    }

    @Override // Aa.MY3jR
    public int pXVfQS(int i10) {
        return O5Z56VT6.dUI84((byte[]) this.ytgMq, pjLCAo(i10));
    }

    @Override // Aa.Bv3FS
    public final Bv3FS setBytes(int i10, Bv3FS bv3FS, int i11, int i12) {
        cNOKsX(i10, i12, i11, bv3FS.capacity());
        if (bv3FS.hasMemoryAddress() && p269io.netty.util.internal.U080F.sVizei()) {
            p269io.netty.util.internal.U080F.yxejkub(bv3FS.memoryAddress() + ((long) i11), (byte[]) this.ytgMq, pjLCAo(i10), i12);
            return this;
        }
        if (bv3FS.hasArray()) {
            setBytes(i10, bv3FS.array(), bv3FS.arrayOffset() + i11, i12);
            return this;
        }
        bv3FS.getBytes(i11, (byte[]) this.ytgMq, pjLCAo(i10), i12);
        return this;
    }

    @Override // Aa.MY3jR
    public int wZvYQ(int i10) {
        return O5Z56VT6.eLbhX59K((byte[]) this.ytgMq, pjLCAo(i10));
    }

    @Override // Aa.AliKj1I
    /* JADX INFO: renamed from: xtDvlagA, reason: merged with bridge method [inline-methods] */
    public final ByteBuffer g6RGH0(byte[] bArr) {
        return ByteBuffer.wrap(bArr);
    }

    @Override // Aa.MY3jR
    public void zlPyDfl(int i10, int i11) {
        O5Z56VT6.rjljd6i((byte[]) this.ytgMq, pjLCAo(i10), i11);
    }

    @Override // Aa.Bv3FS
    public final Bv3FS getBytes(int i10, byte[] bArr, int i11, int i12) {
        supclA(i10, i12, i11, bArr.length);
        System.arraycopy(this.ytgMq, pjLCAo(i10), bArr, i11, i12);
        return this;
    }

    @Override // Aa.Bv3FS
    public final Bv3FS setBytes(int i10, byte[] bArr, int i11, int i12) {
        cNOKsX(i10, i12, i11, bArr.length);
        System.arraycopy(bArr, i11, this.ytgMq, pjLCAo(i10), i12);
        return this;
    }

    @Override // Aa.Bv3FS
    public final Bv3FS setBytes(int i10, ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        qCP0O(i10, iRemaining);
        byteBuffer.get((byte[]) this.ytgMq, pjLCAo(i10), iRemaining);
        return this;
    }
}
