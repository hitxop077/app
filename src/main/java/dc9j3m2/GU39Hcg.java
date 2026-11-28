package dc9j3m2;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class GU39Hcg extends LNd998w {
    public final HicDZW zPJpxWz;

    public GU39Hcg(boolean z10, HicDZW hicDZW) {
        this.eszJ2B0a = z10;
        this.zPJpxWz = hicDZW;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(z10 ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.aXYSYCVY = hicDZW.rjljd6i(byteBufferAllocate, 16L);
        this.eLbhX59K = hicDZW.zPJpxWz(byteBufferAllocate, 32L);
        this.zDWsfFRp = hicDZW.zPJpxWz(byteBufferAllocate, 40L);
        this.ivfTYNl = hicDZW.rjljd6i(byteBufferAllocate, 54L);
        this.osx7Pl0E = hicDZW.rjljd6i(byteBufferAllocate, 56L);
        this.dUI84 = hicDZW.rjljd6i(byteBufferAllocate, 58L);
        this.oZ7qYn = hicDZW.rjljd6i(byteBufferAllocate, 60L);
        this.rjljd6i = hicDZW.rjljd6i(byteBufferAllocate, 62L);
    }

    @Override // dc9j3m2.LNd998w
    public N1vNRFSd aXYSYCVY(long j10) {
        return new Lx1jI(this.zPJpxWz, this, j10);
    }

    @Override // dc9j3m2.LNd998w
    public XbU7b eLbhX59K(int i10) {
        return new VVpVRy(this.zPJpxWz, this, i10);
    }

    @Override // dc9j3m2.LNd998w
    public RFQ3AA8 eszJ2B0a(long j10, int i10) {
        return new AAnYcst(this.zPJpxWz, this, j10, i10);
    }
}
