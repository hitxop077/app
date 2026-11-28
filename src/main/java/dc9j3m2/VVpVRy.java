package dc9j3m2;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class VVpVRy extends XbU7b {
    public VVpVRy(HicDZW hicDZW, LNd998w lNd998w, int i10) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(lNd998w.eszJ2B0a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.eszJ2B0a = hicDZW.q1ORKN(byteBufferAllocate, lNd998w.zDWsfFRp + ((long) (i10 * lNd998w.dUI84)) + 44);
    }
}
