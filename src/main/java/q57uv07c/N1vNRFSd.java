package q57uv07c;

import android.media.AudioAttributes;
import android.os.Bundle;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd implements com.google.android.exoplayer2.NUIvmoc {
    public AudioAttributes fdmP9GD;
    public final int gmzPK;
    public final int njNibPNp;
    public final int vo5p9AUA;
    public final int xINpNt2d;
    public final int zYD7SXW6;
    public static final N1vNRFSd vskcqLTQ = new LNd998w().eszJ2B0a();
    public static final com.google.android.exoplayer2.NUIvmoc.MY3jR pz7TsV = new com.google.android.exoplayer2.NUIvmoc.MY3jR() { // from class: q57uv07c.LNd998w
        @Override // com.google.android.exoplayer2.NUIvmoc.MY3jR
        public final com.google.android.exoplayer2.NUIvmoc eszJ2B0a(Bundle bundle) {
            return N1vNRFSd.eszJ2B0a(bundle);
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public static void eszJ2B0a(AudioAttributes.Builder builder, int i10) {
            builder.setAllowedCapturePolicy(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public int eszJ2B0a = 0;
        public int aXYSYCVY = 0;
        public int eLbhX59K = 1;
        public int zDWsfFRp = 1;
        public int ivfTYNl = 0;

        public LNd998w aXYSYCVY(int i10) {
            this.zDWsfFRp = i10;
            return this;
        }

        public LNd998w eLbhX59K(int i10) {
            this.eszJ2B0a = i10;
            return this;
        }

        public N1vNRFSd eszJ2B0a() {
            return new N1vNRFSd(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl);
        }

        public LNd998w ivfTYNl(int i10) {
            this.ivfTYNl = i10;
            return this;
        }

        public LNd998w osx7Pl0E(int i10) {
            this.eLbhX59K = i10;
            return this;
        }

        public LNd998w zDWsfFRp(int i10) {
            this.aXYSYCVY = i10;
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public static void eszJ2B0a(AudioAttributes.Builder builder, int i10) {
            try {
                builder.getClass().getMethod("setSpatializationBehavior", Integer.TYPE).invoke(builder, Integer.valueOf(i10));
            } catch (Exception unused) {
            }
        }
    }

    private static String eLbhX59K(int i10) {
        return Integer.toString(i10, 36);
    }

    public static /* synthetic */ N1vNRFSd eszJ2B0a(Bundle bundle) {
        LNd998w lNd998w = new LNd998w();
        if (bundle.containsKey(eLbhX59K(0))) {
            lNd998w.eLbhX59K(bundle.getInt(eLbhX59K(0)));
        }
        if (bundle.containsKey(eLbhX59K(1))) {
            lNd998w.zDWsfFRp(bundle.getInt(eLbhX59K(1)));
        }
        if (bundle.containsKey(eLbhX59K(2))) {
            lNd998w.osx7Pl0E(bundle.getInt(eLbhX59K(2)));
        }
        if (bundle.containsKey(eLbhX59K(3))) {
            lNd998w.aXYSYCVY(bundle.getInt(eLbhX59K(3)));
        }
        if (bundle.containsKey(eLbhX59K(4))) {
            lNd998w.ivfTYNl(bundle.getInt(eLbhX59K(4)));
        }
        return lNd998w.eszJ2B0a();
    }

    public AudioAttributes aXYSYCVY() {
        if (this.fdmP9GD == null) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(this.njNibPNp).setFlags(this.vo5p9AUA).setUsage(this.gmzPK);
            int i10 = t3jmd7k.YcaGN.eszJ2B0a;
            if (i10 >= 29) {
                AAnYcst.eszJ2B0a(usage, this.zYD7SXW6);
            }
            if (i10 >= 32) {
                RFQ3AA8.eszJ2B0a(usage, this.xINpNt2d);
            }
            this.fdmP9GD = usage.build();
        }
        return this.fdmP9GD;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && N1vNRFSd.class == obj.getClass()) {
            N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
            if (this.njNibPNp == n1vNRFSd.njNibPNp && this.vo5p9AUA == n1vNRFSd.vo5p9AUA && this.gmzPK == n1vNRFSd.gmzPK && this.zYD7SXW6 == n1vNRFSd.zYD7SXW6 && this.xINpNt2d == n1vNRFSd.xINpNt2d) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((527 + this.njNibPNp) * 31) + this.vo5p9AUA) * 31) + this.gmzPK) * 31) + this.zYD7SXW6) * 31) + this.xINpNt2d;
    }

    @Override // com.google.android.exoplayer2.NUIvmoc
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(eLbhX59K(0), this.njNibPNp);
        bundle.putInt(eLbhX59K(1), this.vo5p9AUA);
        bundle.putInt(eLbhX59K(2), this.gmzPK);
        bundle.putInt(eLbhX59K(3), this.zYD7SXW6);
        bundle.putInt(eLbhX59K(4), this.xINpNt2d);
        return bundle;
    }

    public N1vNRFSd(int i10, int i11, int i12, int i13, int i14) {
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
        this.gmzPK = i12;
        this.zYD7SXW6 = i13;
        this.xINpNt2d = i14;
    }
}
