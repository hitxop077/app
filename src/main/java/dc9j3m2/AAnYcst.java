package dc9j3m2;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AAnYcst extends RFQ3AA8 {
    public AAnYcst(HicDZW hicDZW, LNd998w lNd998w, long j10, int i10) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(lNd998w.eszJ2B0a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j11 = j10 + ((long) (i10 * 16));
        this.eszJ2B0a = hicDZW.zPJpxWz(byteBufferAllocate, j11);
        this.aXYSYCVY = hicDZW.zPJpxWz(byteBufferAllocate, j11 + 8);
    }
}
