package l1vhbl;

import com.google.android.exoplayer2.LzHtV;
import java.util.Arrays;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public interface LksRT6 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final byte[] aXYSYCVY;
        public final int eLbhX59K;
        public final int eszJ2B0a;
        public final int zDWsfFRp;

        public MY3jR(int i10, byte[] bArr, int i11, int i12) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = bArr;
            this.eLbhX59K = i11;
            this.zDWsfFRp = i12;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && MY3jR.class == obj.getClass()) {
                MY3jR mY3jR = (MY3jR) obj;
                if (this.eszJ2B0a == mY3jR.eszJ2B0a && this.eLbhX59K == mY3jR.eLbhX59K && this.zDWsfFRp == mY3jR.zDWsfFRp && Arrays.equals(this.aXYSYCVY, mY3jR.aXYSYCVY)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((((this.eszJ2B0a * 31) + Arrays.hashCode(this.aXYSYCVY)) * 31) + this.eLbhX59K) * 31) + this.zDWsfFRp;
        }
    }

    void aXYSYCVY(LzHtV lzHtV);

    default void eLbhX59K(ZKBAd zKBAd, int i10) {
        zDWsfFRp(zKBAd, i10, 0);
    }

    int eszJ2B0a(ay2txtgj.Bv3FS bv3FS, int i10, boolean z10, int i11);

    default int ivfTYNl(ay2txtgj.Bv3FS bv3FS, int i10, boolean z10) {
        return eszJ2B0a(bv3FS, i10, z10, 0);
    }

    void osx7Pl0E(long j10, int i10, int i11, int i12, MY3jR mY3jR);

    void zDWsfFRp(ZKBAd zKBAd, int i10, int i11);
}
