package u60zgr;

import com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst {
    public final List aXYSYCVY;
    public final long eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final String aXYSYCVY;
        public final long eLbhX59K;
        public final String eszJ2B0a;
        public final long zDWsfFRp;

        public MY3jR(String str, String str2, long j10, long j11) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = str2;
            this.eLbhX59K = j10;
            this.zDWsfFRp = j11;
        }
    }

    public AAnYcst(long j10, List list) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = list;
    }

    public MotionPhotoMetadata eszJ2B0a(long j10) {
        long j11;
        if (this.aXYSYCVY.size() < 2) {
            return null;
        }
        long j12 = j10;
        long j13 = -1;
        long j14 = -1;
        long j15 = -1;
        long j16 = -1;
        boolean z10 = false;
        for (int size = this.aXYSYCVY.size() - 1; size >= 0; size--) {
            MY3jR mY3jR = (MY3jR) this.aXYSYCVY.get(size);
            boolean zEquals = "video/mp4".equals(mY3jR.eszJ2B0a) | z10;
            if (size == 0) {
                j12 -= mY3jR.zDWsfFRp;
                j11 = 0;
            } else {
                j11 = j12 - mY3jR.eLbhX59K;
            }
            long j17 = j11;
            long j18 = j12;
            j12 = j17;
            if (!zEquals || j12 == j18) {
                z10 = zEquals;
            } else {
                j16 = j18 - j12;
                j15 = j12;
                z10 = false;
            }
            if (size == 0) {
                j13 = j12;
                j14 = j18;
            }
        }
        if (j15 == -1 || j16 == -1 || j13 == -1 || j14 == -1) {
            return null;
        }
        return new MotionPhotoMetadata(j13, j14, this.eszJ2B0a, j15, j16);
    }
}
