package arfdww15;

import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ZnYtB8l implements RkdvoZ {
    public final long aXYSYCVY;
    public final long eLbhX59K;
    public final FileChannel eszJ2B0a;

    public ZnYtB8l(FileChannel fileChannel, long j10, long j11) {
        this.eszJ2B0a = fileChannel;
        this.aXYSYCVY = j10;
        this.eLbhX59K = j11;
    }

    @Override // arfdww15.RkdvoZ
    public final void eszJ2B0a(MessageDigest[] messageDigestArr, long j10, int i10) throws IOException {
        MappedByteBuffer map = this.eszJ2B0a.map(FileChannel.MapMode.READ_ONLY, this.aXYSYCVY + j10, i10);
        map.load();
        for (MessageDigest messageDigest : messageDigestArr) {
            map.position(0);
            messageDigest.update(map);
        }
    }

    @Override // arfdww15.RkdvoZ
    public final long zza() {
        return this.eLbhX59K;
    }
}
