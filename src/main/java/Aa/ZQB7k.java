package Aa;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class ZQB7k extends ECK8f {
    public ZQB7k(VVpVRy vVpVRy, int i10, int i11, boolean z10) {
        super(vVpVRy, i10, i11, z10);
    }

    @Override // Aa.CWlPQz9u, Aa.Bv3FS
    public Bv3FS capacity(int i10) {
        rCZ0V(i10);
        if (i10 == capacity()) {
            return this;
        }
        bJd1xA(i10);
        wzitIAJ8(e0iijGfH(this.cOkM2, i10), false);
        return this;
    }

    public ByteBuffer e0iijGfH(ByteBuffer byteBuffer, int i10) {
        return p269io.netty.util.internal.U080F.jwHWK(byteBuffer, i10);
    }

    @Override // Aa.CWlPQz9u
    public ByteBuffer jQ1un5PA(int i10) {
        return p269io.netty.util.internal.U080F.zPJpxWz(i10);
    }

    @Override // Aa.CWlPQz9u
    public void k85yoboL(ByteBuffer byteBuffer) {
        p269io.netty.util.internal.U080F.eImdmIyv(byteBuffer);
    }
}
