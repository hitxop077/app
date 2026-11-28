package dc9j3m2;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MY3jR extends RFQ3AA8 {
    public MY3jR(HicDZW hicDZW, LNd998w lNd998w, long j10, int i10) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(lNd998w.eszJ2B0a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j11 = j10 + ((long) (i10 * 8));
        this.eszJ2B0a = hicDZW.q1ORKN(byteBufferAllocate, j11);
        this.aXYSYCVY = hicDZW.q1ORKN(byteBufferAllocate, j11 + 4);
    }
}
