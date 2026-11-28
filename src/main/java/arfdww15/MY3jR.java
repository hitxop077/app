package arfdww15;

import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR implements RkdvoZ {
    public final ByteBuffer eszJ2B0a;

    public MY3jR(ByteBuffer byteBuffer) {
        this.eszJ2B0a = byteBuffer.slice();
    }

    @Override // arfdww15.RkdvoZ
    public final void eszJ2B0a(MessageDigest[] messageDigestArr, long j10, int i10) {
        ByteBuffer byteBufferSlice;
        synchronized (this.eszJ2B0a) {
            int i11 = (int) j10;
            this.eszJ2B0a.position(i11);
            this.eszJ2B0a.limit(i11 + i10);
            byteBufferSlice = this.eszJ2B0a.slice();
        }
        for (MessageDigest messageDigest : messageDigestArr) {
            byteBufferSlice.position(0);
            messageDigest.update(byteBufferSlice);
        }
    }

    @Override // arfdww15.RkdvoZ
    public final long zza() {
        return this.eszJ2B0a.capacity();
    }
}
