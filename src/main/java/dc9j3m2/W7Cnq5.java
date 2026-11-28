package dc9j3m2;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class W7Cnq5 extends LNd998w {
    public final HicDZW zPJpxWz;

    public W7Cnq5(boolean z10, HicDZW hicDZW) {
        this.eszJ2B0a = z10;
        this.zPJpxWz = hicDZW;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(z10 ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.aXYSYCVY = hicDZW.rjljd6i(byteBufferAllocate, 16L);
        this.eLbhX59K = hicDZW.q1ORKN(byteBufferAllocate, 28L);
        this.zDWsfFRp = hicDZW.q1ORKN(byteBufferAllocate, 32L);
        this.ivfTYNl = hicDZW.rjljd6i(byteBufferAllocate, 42L);
        this.osx7Pl0E = hicDZW.rjljd6i(byteBufferAllocate, 44L);
        this.dUI84 = hicDZW.rjljd6i(byteBufferAllocate, 46L);
        this.oZ7qYn = hicDZW.rjljd6i(byteBufferAllocate, 48L);
        this.rjljd6i = hicDZW.rjljd6i(byteBufferAllocate, 50L);
    }

    @Override // dc9j3m2.LNd998w
    public N1vNRFSd aXYSYCVY(long j10) {
        return new JQAVH(this.zPJpxWz, this, j10);
    }

    @Override // dc9j3m2.LNd998w
    public XbU7b eLbhX59K(int i10) {
        return new Bv3FS(this.zPJpxWz, this, i10);
    }

    @Override // dc9j3m2.LNd998w
    public RFQ3AA8 eszJ2B0a(long j10, int i10) {
        return new MY3jR(this.zPJpxWz, this, j10, i10);
    }
}
