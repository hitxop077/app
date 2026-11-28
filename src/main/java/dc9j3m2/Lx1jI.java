package dc9j3m2;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class Lx1jI extends N1vNRFSd {
    public Lx1jI(HicDZW hicDZW, LNd998w lNd998w, long j10) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(lNd998w.eszJ2B0a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j11 = lNd998w.eLbhX59K + (j10 * ((long) lNd998w.ivfTYNl));
        this.eszJ2B0a = hicDZW.q1ORKN(byteBufferAllocate, j11);
        this.aXYSYCVY = hicDZW.zPJpxWz(byteBufferAllocate, 8 + j11);
        this.eLbhX59K = hicDZW.zPJpxWz(byteBufferAllocate, 16 + j11);
        this.zDWsfFRp = hicDZW.zPJpxWz(byteBufferAllocate, j11 + 40);
    }
}
