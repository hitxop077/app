package ay2txtgj;

import com.google.android.exoplayer2.IGWlX;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class RkdvoZ implements ItX6BnZf {
    public final int eszJ2B0a;

    public RkdvoZ() {
        this(-1);
    }

    @Override // ay2txtgj.ItX6BnZf
    public int aXYSYCVY(int i10) {
        int i11 = this.eszJ2B0a;
        if (i11 == -1) {
            return i10 == 7 ? 6 : 3;
        }
        return i11;
    }

    @Override // ay2txtgj.ItX6BnZf
    public long eLbhX59K(ItX6BnZf.MY3jR mY3jR) {
        IOException iOException = mY3jR.eLbhX59K;
        if ((iOException instanceof IGWlX) || (iOException instanceof FileNotFoundException) || (iOException instanceof PGzD6265.MY3jR) || (iOException instanceof GMtmhHQ.GU39Hcg) || U080F.isCausedByPositionOutOfRange(iOException)) {
            return -9223372036854775807L;
        }
        return Math.min((mY3jR.zDWsfFRp - 1) * 1000, 5000);
    }

    public RkdvoZ(int i10) {
        this.eszJ2B0a = i10;
    }
}
