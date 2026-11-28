package giabc;

import java.nio.ByteBuffer;
import kotlin.ranges.RangesKt;
import p090cr.ECK8f;
import p090cr.Kuh1mAB7;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class N1vNRFSd {
    public static final Kuh1mAB7 eszJ2B0a(ByteBuffer byteBuffer) {
        return new MY3jR(byteBuffer);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Kuh1mAB7 {
        public final ByteBuffer njNibPNp;
        public final int vo5p9AUA;

        public MY3jR(ByteBuffer byteBuffer) {
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            this.njNibPNp = byteBufferSlice;
            this.vo5p9AUA = byteBufferSlice.capacity();
        }

        @Override // p090cr.Kuh1mAB7
        public long read(p090cr.N1vNRFSd n1vNRFSd, long j10) {
            if (this.njNibPNp.position() == this.vo5p9AUA) {
                return -1L;
            }
            this.njNibPNp.limit(RangesKt.coerceAtMost((int) (((long) this.njNibPNp.position()) + j10), this.vo5p9AUA));
            return n1vNRFSd.write(this.njNibPNp);
        }

        @Override // p090cr.Kuh1mAB7
        public ECK8f timeout() {
            return ECK8f.osx7Pl0E;
        }

        @Override // p090cr.Kuh1mAB7, java.lang.AutoCloseable
        public void close() {
        }
    }
}
