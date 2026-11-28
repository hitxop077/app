package Aa;

import java.nio.ByteBuffer;
import kotlin.UByte;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class ZKBAd extends AliKj1I {
    public static final p269io.netty.util.internal.Bv3FS lxTJQA = p269io.netty.util.internal.Bv3FS.aXYSYCVY(new MY3jR());

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements io.netty.util.internal.Bv3FS.AAnYcst {
        @Override // io.netty.util.internal.Bv3FS.AAnYcst
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public ZKBAd eszJ2B0a(io.netty.util.internal.Bv3FS.MY3jR mY3jR) {
            return new ZKBAd(mY3jR, 0, null);
        }
    }

    public /* synthetic */ ZKBAd(io.netty.util.internal.Bv3FS.MY3jR mY3jR, int i10, MY3jR mY3jR2) {
        this(mY3jR, i10);
    }

    public static ZKBAd xtDvlagA(int i10) {
        ZKBAd zKBAd = (ZKBAd) lxTJQA.eszJ2B0a();
        zKBAd.e0iijGfH(i10);
        return zKBAd;
    }

    @Override // Aa.MY3jR
    public long akPTh9t(int i10) {
        return ((ByteBuffer) this.ytgMq).getLong(pjLCAo(i10));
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
        ((ByteBuffer) this.ytgMq).put(pjLCAo(i10), (byte) i11);
    }

    @Override // Aa.MY3jR
    public byte bzHsCEa(int i10) {
        return ((ByteBuffer) this.ytgMq).get(pjLCAo(i10));
    }

    @Override // Aa.Bv3FS
    public Bv3FS copy(int i10, int i11) {
        qCP0O(i10, i11);
        return alloc().directBuffer(i11, maxCapacity()).writeBytes(this, i10, i11);
    }

    @Override // Aa.MY3jR
    public short dhljW(int i10) {
        return U080F.yxejkub(oqgjooY(i10));
    }

    public Bv3FS fJF5ikJ(int i10, ByteBuffer byteBuffer) {
        byteBuffer.put(k85yoboL(i10, byteBuffer.remaining()));
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS getBytes(int i10, Bv3FS bv3FS, int i11, int i12) {
        supclA(i10, i12, i11, bv3FS.capacity());
        if (bv3FS.hasArray()) {
            getBytes(i10, bv3FS.array(), bv3FS.arrayOffset() + i11, i12);
            return this;
        }
        if (bv3FS.nioBufferCount() <= 0) {
            bv3FS.setBytes(i11, this, i10, i12);
            return this;
        }
        ByteBuffer[] byteBufferArrNioBuffers = bv3FS.nioBuffers(i11, i12);
        for (ByteBuffer byteBuffer : byteBufferArrNioBuffers) {
            int iRemaining = byteBuffer.remaining();
            fJF5ikJ(i10, byteBuffer);
            i10 += iRemaining;
        }
        return this;
    }

    @Override // Aa.Bv3FS
    public boolean hasArray() {
        return false;
    }

    @Override // Aa.Bv3FS
    public boolean hasMemoryAddress() {
        return false;
    }

    @Override // Aa.Bv3FS
    public boolean isDirect() {
        return true;
    }

    @Override // Aa.MY3jR
    public int kOOHmYh(int i10) {
        return ((ByteBuffer) this.ytgMq).getInt(pjLCAo(i10));
    }

    @Override // Aa.AliKj1I
    /* JADX INFO: renamed from: kuaYnerb, reason: merged with bridge method [inline-methods] */
    public ByteBuffer g6RGH0(ByteBuffer byteBuffer) {
        return byteBuffer.duplicate();
    }

    @Override // Aa.Bv3FS
    public long memoryAddress() {
        throw new UnsupportedOperationException();
    }

    @Override // Aa.MY3jR
    public void oFBLnx7(int i10, int i11) {
        ((ByteBuffer) this.ytgMq).putShort(pjLCAo(i10), (short) i11);
    }

    @Override // Aa.MY3jR
    public short oqgjooY(int i10) {
        return ((ByteBuffer) this.ytgMq).getShort(pjLCAo(i10));
    }

    @Override // Aa.MY3jR
    public int pXVfQS(int i10) {
        int iPjLCAo = pjLCAo(i10);
        return (((ByteBuffer) this.ytgMq).get(iPjLCAo + 2) & UByte.MAX_VALUE) | ((((ByteBuffer) this.ytgMq).get(iPjLCAo) & UByte.MAX_VALUE) << 16) | ((((ByteBuffer) this.ytgMq).get(iPjLCAo + 1) & UByte.MAX_VALUE) << 8);
    }

    @Override // Aa.Bv3FS
    public Bv3FS setBytes(int i10, Bv3FS bv3FS, int i11, int i12) {
        cNOKsX(i10, i12, i11, bv3FS.capacity());
        if (bv3FS.hasArray()) {
            setBytes(i10, bv3FS.array(), bv3FS.arrayOffset() + i11, i12);
            return this;
        }
        if (bv3FS.nioBufferCount() <= 0) {
            bv3FS.getBytes(i11, this, i10, i12);
            return this;
        }
        ByteBuffer[] byteBufferArrNioBuffers = bv3FS.nioBuffers(i11, i12);
        for (ByteBuffer byteBuffer : byteBufferArrNioBuffers) {
            int iRemaining = byteBuffer.remaining();
            setBytes(i10, byteBuffer);
            i10 += iRemaining;
        }
        return this;
    }

    @Override // Aa.MY3jR
    public int wZvYQ(int i10) {
        return U080F.q1ORKN(kOOHmYh(i10));
    }

    @Override // Aa.MY3jR
    public void zlPyDfl(int i10, int i11) {
        ((ByteBuffer) this.ytgMq).putInt(pjLCAo(i10), i11);
    }

    public ZKBAd(io.netty.util.internal.Bv3FS.MY3jR mY3jR, int i10) {
        super(mY3jR, i10);
    }

    @Override // Aa.Bv3FS
    public Bv3FS getBytes(int i10, byte[] bArr, int i11, int i12) {
        supclA(i10, i12, i11, bArr.length);
        jQ1un5PA(i10, i12, true).get(bArr, i11, i12);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS setBytes(int i10, byte[] bArr, int i11, int i12) {
        cNOKsX(i10, i12, i11, bArr.length);
        jQ1un5PA(i10, i12, false).put(bArr, i11, i12);
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS setBytes(int i10, ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        qCP0O(i10, iRemaining);
        ByteBuffer byteBufferWzitIAJ8 = wzitIAJ8();
        if (byteBuffer == byteBufferWzitIAJ8) {
            byteBuffer = byteBuffer.duplicate();
        }
        int iPjLCAo = pjLCAo(i10);
        byteBufferWzitIAJ8.limit(iRemaining + iPjLCAo).position(iPjLCAo);
        byteBufferWzitIAJ8.put(byteBuffer);
        return this;
    }
}
