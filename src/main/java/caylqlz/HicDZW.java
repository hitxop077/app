package caylqlz;

import com.google.android.exoplayer2.LzHtV;
import java.nio.ByteBuffer;
import kotlin.UByte;
import q57uv07c.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HicDZW {
    public long aXYSYCVY;
    public boolean eLbhX59K;
    public long eszJ2B0a;

    public long aXYSYCVY(LzHtV lzHtV) {
        return eszJ2B0a(lzHtV.unpHX);
    }

    public void eLbhX59K() {
        this.eszJ2B0a = 0L;
        this.aXYSYCVY = 0L;
        this.eLbhX59K = false;
    }

    public final long eszJ2B0a(long j10) {
        return this.eszJ2B0a + Math.max(0L, ((this.aXYSYCVY - 529) * 1000000) / j10);
    }

    public long zDWsfFRp(LzHtV lzHtV, btej7.W7Cnq5 w7Cnq5) {
        if (this.aXYSYCVY == 0) {
            this.eszJ2B0a = w7Cnq5.xINpNt2d;
        }
        if (this.eLbhX59K) {
            return w7Cnq5.xINpNt2d;
        }
        ByteBuffer byteBuffer = (ByteBuffer) t3jmd7k.MY3jR.ivfTYNl(w7Cnq5.gmzPK);
        int i10 = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            i10 = (i10 << 8) | (byteBuffer.get(i11) & UByte.MAX_VALUE);
        }
        int iUTIfLNK0 = QLaNltKD.uTIfLNK0(i10);
        if (iUTIfLNK0 != -1) {
            long jEszJ2B0a = eszJ2B0a(lzHtV.unpHX);
            this.aXYSYCVY += (long) iUTIfLNK0;
            return jEszJ2B0a;
        }
        this.eLbhX59K = true;
        this.aXYSYCVY = 0L;
        this.eszJ2B0a = w7Cnq5.xINpNt2d;
        t3jmd7k.O5Z56VT6.rjljd6i("C2Mp3TimestampTracker", "MPEG audio header is invalid.");
        return w7Cnq5.xINpNt2d;
    }
}
