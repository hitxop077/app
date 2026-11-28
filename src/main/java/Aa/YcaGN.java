package Aa;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class YcaGN extends Aa.AAnYcst {
    public static final YcaGN ivfTYNl = new YcaGN(p269io.netty.util.internal.U080F.oyaOvpOs());
    public final W7Cnq5 aXYSYCVY;
    public final boolean eLbhX59K;
    public final boolean zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends CWlPQz9u {
        public AAnYcst(YcaGN ycaGN, int i10, int i11) {
            super(ycaGN, i10, i11);
        }

        @Override // Aa.CWlPQz9u
        public ByteBuffer jQ1un5PA(int i10) {
            ByteBuffer byteBufferJQ1un5PA = super.jQ1un5PA(i10);
            ((YcaGN) alloc()).zDWsfFRp(byteBufferJQ1un5PA.capacity());
            return byteBufferJQ1un5PA;
        }

        @Override // Aa.CWlPQz9u
        public void k85yoboL(ByteBuffer byteBuffer) {
            int iCapacity = byteBuffer.capacity();
            super.k85yoboL(byteBuffer);
            ((YcaGN) alloc()).aXYSYCVY(iCapacity);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ECK8f {
        public LNd998w(YcaGN ycaGN, int i10, int i11) {
            super(ycaGN, i10, i11);
        }

        @Override // Aa.CWlPQz9u
        public ByteBuffer jQ1un5PA(int i10) {
            ByteBuffer byteBufferJQ1un5PA = super.jQ1un5PA(i10);
            ((YcaGN) alloc()).zDWsfFRp(byteBufferJQ1un5PA.capacity());
            return byteBufferJQ1un5PA;
        }

        @Override // Aa.CWlPQz9u
        public void k85yoboL(ByteBuffer byteBuffer) {
            int iCapacity = byteBuffer.capacity();
            super.k85yoboL(byteBuffer);
            ((YcaGN) alloc()).aXYSYCVY(iCapacity);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends ZTkvew3 {
        public N1vNRFSd(YcaGN ycaGN, int i10, int i11) {
            super(ycaGN, i10, i11);
        }

        @Override // Aa.ZTkvew3, Aa.FsJiNjAN
        public byte[] jQ1un5PA(int i10) {
            byte[] bArrJQ1un5PA = super.jQ1un5PA(i10);
            ((YcaGN) alloc()).ivfTYNl(bArrJQ1un5PA.length);
            return bArrJQ1un5PA;
        }

        @Override // Aa.FsJiNjAN
        public void k85yoboL(byte[] bArr) {
            int length = bArr.length;
            super.k85yoboL(bArr);
            ((YcaGN) alloc()).eLbhX59K(length);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends FsJiNjAN {
        public RFQ3AA8(YcaGN ycaGN, int i10, int i11) {
            super(ycaGN, i10, i11);
        }

        @Override // Aa.FsJiNjAN
        public byte[] jQ1un5PA(int i10) {
            byte[] bArrJQ1un5PA = super.jQ1un5PA(i10);
            ((YcaGN) alloc()).ivfTYNl(bArrJQ1un5PA.length);
            return bArrJQ1un5PA;
        }

        @Override // Aa.FsJiNjAN
        public void k85yoboL(byte[] bArr) {
            int length = bArr.length;
            super.k85yoboL(bArr);
            ((YcaGN) alloc()).eLbhX59K(length);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 {
        public final p269io.netty.util.internal.HicDZW aXYSYCVY;
        public final p269io.netty.util.internal.HicDZW eszJ2B0a;

        public W7Cnq5() {
            this.eszJ2B0a = p269io.netty.util.internal.U080F.iQPti();
            this.aXYSYCVY = p269io.netty.util.internal.U080F.iQPti();
        }

        public long aXYSYCVY() {
            return this.aXYSYCVY.value();
        }

        public long eszJ2B0a() {
            return this.eszJ2B0a.value();
        }

        public String toString() {
            return p269io.netty.util.internal.H8UuVVi.rjljd6i(this) + "(usedHeapMemory: " + aXYSYCVY() + "; usedDirectMemory: " + eszJ2B0a() + ')';
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends ZQB7k {
        public XbU7b(YcaGN ycaGN, int i10, int i11) {
            super(ycaGN, i10, i11, true);
        }

        @Override // Aa.ZQB7k
        public ByteBuffer e0iijGfH(ByteBuffer byteBuffer, int i10) {
            int iCapacity = byteBuffer.capacity();
            ByteBuffer byteBufferE0iijGfH = super.e0iijGfH(byteBuffer, i10);
            ((YcaGN) alloc()).zDWsfFRp(byteBufferE0iijGfH.capacity() - iCapacity);
            return byteBufferE0iijGfH;
        }

        @Override // Aa.ZQB7k, Aa.CWlPQz9u
        public ByteBuffer jQ1un5PA(int i10) {
            ByteBuffer byteBufferJQ1un5PA = super.jQ1un5PA(i10);
            ((YcaGN) alloc()).zDWsfFRp(byteBufferJQ1un5PA.capacity());
            return byteBufferJQ1un5PA;
        }

        @Override // Aa.ZQB7k, Aa.CWlPQz9u
        public void k85yoboL(ByteBuffer byteBuffer) {
            int iCapacity = byteBuffer.capacity();
            super.k85yoboL(byteBuffer);
            ((YcaGN) alloc()).aXYSYCVY(iCapacity);
        }
    }

    public YcaGN(boolean z10) {
        this(z10, false);
    }

    public void aXYSYCVY(int i10) {
        this.aXYSYCVY.eszJ2B0a.add(-i10);
    }

    @Override // Aa.AAnYcst
    public VI3TfJlk compositeDirectBuffer(int i10) {
        VI3TfJlk vI3TfJlk = new VI3TfJlk(this, true, i10);
        return this.eLbhX59K ? vI3TfJlk : Aa.AAnYcst.toLeakAwareBuffer(vI3TfJlk);
    }

    @Override // Aa.AAnYcst
    public VI3TfJlk compositeHeapBuffer(int i10) {
        VI3TfJlk vI3TfJlk = new VI3TfJlk(this, false, i10);
        return this.eLbhX59K ? vI3TfJlk : Aa.AAnYcst.toLeakAwareBuffer(vI3TfJlk);
    }

    public void eLbhX59K(int i10) {
        this.aXYSYCVY.aXYSYCVY.add(-i10);
    }

    @Override // Aa.VVpVRy
    public boolean eszJ2B0a() {
        return false;
    }

    public void ivfTYNl(int i10) {
        this.aXYSYCVY.aXYSYCVY.add(i10);
    }

    @Override // Aa.AAnYcst
    public Bv3FS newDirectBuffer(int i10, int i11) {
        Bv3FS aAnYcst;
        if (p269io.netty.util.internal.U080F.sVizei()) {
            aAnYcst = this.zDWsfFRp ? new XbU7b(this, i10, i11) : new LNd998w(this, i10, i11);
        } else {
            aAnYcst = new AAnYcst(this, i10, i11);
        }
        return this.eLbhX59K ? aAnYcst : Aa.AAnYcst.toLeakAwareBuffer(aAnYcst);
    }

    @Override // Aa.AAnYcst
    public Bv3FS newHeapBuffer(int i10, int i11) {
        return p269io.netty.util.internal.U080F.sVizei() ? new N1vNRFSd(this, i10, i11) : new RFQ3AA8(this, i10, i11);
    }

    public void zDWsfFRp(int i10) {
        this.aXYSYCVY.eszJ2B0a.add(i10);
    }

    public YcaGN(boolean z10, boolean z11) {
        this(z10, z11, p269io.netty.util.internal.U080F.pwNLHN6());
    }

    public YcaGN(boolean z10, boolean z11, boolean z12) {
        super(z10);
        this.aXYSYCVY = new W7Cnq5();
        this.eLbhX59K = z11;
        this.zDWsfFRp = z12 && p269io.netty.util.internal.U080F.sVizei() && p269io.netty.util.internal.U080F.fIz14cTt();
    }
}
