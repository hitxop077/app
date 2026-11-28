package tbabm;

import android.os.Bundle;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RkdvoZ implements com.google.android.exoplayer2.NUIvmoc {
    public final int gmzPK;
    public final int njNibPNp;
    public final int vo5p9AUA;
    public final float zYD7SXW6;
    public static final RkdvoZ xINpNt2d = new RkdvoZ(0, 0);
    public static final com.google.android.exoplayer2.NUIvmoc.MY3jR fdmP9GD = new com.google.android.exoplayer2.NUIvmoc.MY3jR() { // from class: tbabm.LksRT6
        @Override // com.google.android.exoplayer2.NUIvmoc.MY3jR
        public final com.google.android.exoplayer2.NUIvmoc eszJ2B0a(Bundle bundle) {
            return RkdvoZ.eszJ2B0a(bundle);
        }
    };

    public RkdvoZ(int i10, int i11) {
        this(i10, i11, 0, 1.0f);
    }

    private static String aXYSYCVY(int i10) {
        return Integer.toString(i10, 36);
    }

    public static /* synthetic */ RkdvoZ eszJ2B0a(Bundle bundle) {
        return new RkdvoZ(bundle.getInt(aXYSYCVY(0), 0), bundle.getInt(aXYSYCVY(1), 0), bundle.getInt(aXYSYCVY(2), 0), bundle.getFloat(aXYSYCVY(3), 1.0f));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RkdvoZ) {
            RkdvoZ rkdvoZ = (RkdvoZ) obj;
            if (this.njNibPNp == rkdvoZ.njNibPNp && this.vo5p9AUA == rkdvoZ.vo5p9AUA && this.gmzPK == rkdvoZ.gmzPK && this.zYD7SXW6 == rkdvoZ.zYD7SXW6) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((217 + this.njNibPNp) * 31) + this.vo5p9AUA) * 31) + this.gmzPK) * 31) + Float.floatToRawIntBits(this.zYD7SXW6);
    }

    @Override // com.google.android.exoplayer2.NUIvmoc
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(aXYSYCVY(0), this.njNibPNp);
        bundle.putInt(aXYSYCVY(1), this.vo5p9AUA);
        bundle.putInt(aXYSYCVY(2), this.gmzPK);
        bundle.putFloat(aXYSYCVY(3), this.zYD7SXW6);
        return bundle;
    }

    public RkdvoZ(int i10, int i11, int i12, float f10) {
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
        this.gmzPK = i12;
        this.zYD7SXW6 = f10;
    }
}
