package p7ui0u6;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import com.google.android.exoplayer2.NUIvmoc;
import java.util.ArrayList;
import java.util.Arrays;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 implements NUIvmoc {
    public final MY3jR[] fdmP9GD;
    public final long gmzPK;
    public final Object njNibPNp;
    public final int vo5p9AUA;
    public final int xINpNt2d;
    public final long zYD7SXW6;
    public static final RFQ3AA8 vskcqLTQ = new RFQ3AA8(null, new MY3jR[0], 0, -9223372036854775807L, 0);
    public static final MY3jR pz7TsV = new MY3jR(0).zPJpxWz(0);
    public static final NUIvmoc.MY3jR dNE3s = new NUIvmoc.MY3jR() { // from class: p7ui0u6.MY3jR
        @Override // com.google.android.exoplayer2.NUIvmoc.MY3jR
        public final NUIvmoc eszJ2B0a(Bundle bundle) {
            return RFQ3AA8.aXYSYCVY(bundle);
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements NUIvmoc {
        public static final NUIvmoc.MY3jR pz7TsV = new NUIvmoc.MY3jR() { // from class: p7ui0u6.AAnYcst
            @Override // com.google.android.exoplayer2.NUIvmoc.MY3jR
            public final NUIvmoc eszJ2B0a(Bundle bundle) {
                return RFQ3AA8.MY3jR.zDWsfFRp(bundle);
            }
        };
        public final long fdmP9GD;
        public final Uri[] gmzPK;
        public final long njNibPNp;
        public final int vo5p9AUA;
        public final boolean vskcqLTQ;
        public final long[] xINpNt2d;
        public final int[] zYD7SXW6;

        public MY3jR(long j10) {
            this(j10, -1, new int[0], new Uri[0], new long[0], 0L, false);
        }

        public static long[] aXYSYCVY(long[] jArr, int i10) {
            int length = jArr.length;
            int iMax = Math.max(i10, length);
            long[] jArrCopyOf = Arrays.copyOf(jArr, iMax);
            Arrays.fill(jArrCopyOf, length, iMax, -9223372036854775807L);
            return jArrCopyOf;
        }

        public static int[] eLbhX59K(int[] iArr, int i10) {
            int length = iArr.length;
            int iMax = Math.max(i10, length);
            int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
            Arrays.fill(iArrCopyOf, length, iMax, 0);
            return iArrCopyOf;
        }

        private static String oZ7qYn(int i10) {
            return Integer.toString(i10, 36);
        }

        public static MY3jR zDWsfFRp(Bundle bundle) {
            long j10 = bundle.getLong(oZ7qYn(0));
            int i10 = bundle.getInt(oZ7qYn(1), -1);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(oZ7qYn(2));
            int[] intArray = bundle.getIntArray(oZ7qYn(3));
            long[] longArray = bundle.getLongArray(oZ7qYn(4));
            long j11 = bundle.getLong(oZ7qYn(5));
            boolean z10 = bundle.getBoolean(oZ7qYn(6));
            int[] iArr = intArray;
            if (iArr == null) {
                iArr = new int[0];
            }
            Uri[] uriArr = parcelableArrayList == null ? new Uri[0] : (Uri[]) parcelableArrayList.toArray(new Uri[0]);
            if (longArray == null) {
                longArray = new long[0];
            }
            return new MY3jR(j10, i10, iArr, uriArr, longArray, j11, z10);
        }

        public boolean dUI84() {
            if (this.vo5p9AUA == -1) {
                return true;
            }
            for (int i10 = 0; i10 < this.vo5p9AUA; i10++) {
                int i11 = this.zYD7SXW6[i10];
                if (i11 == 0 || i11 == 1) {
                    return true;
                }
            }
            return false;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && MY3jR.class == obj.getClass()) {
                MY3jR mY3jR = (MY3jR) obj;
                if (this.njNibPNp == mY3jR.njNibPNp && this.vo5p9AUA == mY3jR.vo5p9AUA && Arrays.equals(this.gmzPK, mY3jR.gmzPK) && Arrays.equals(this.zYD7SXW6, mY3jR.zYD7SXW6) && Arrays.equals(this.xINpNt2d, mY3jR.xINpNt2d) && this.fdmP9GD == mY3jR.fdmP9GD && this.vskcqLTQ == mY3jR.vskcqLTQ) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i10 = this.vo5p9AUA * 31;
            long j10 = this.njNibPNp;
            int iHashCode = (((((((i10 + ((int) (j10 ^ (j10 >>> 32)))) * 31) + Arrays.hashCode(this.gmzPK)) * 31) + Arrays.hashCode(this.zYD7SXW6)) * 31) + Arrays.hashCode(this.xINpNt2d)) * 31;
            long j11 = this.fdmP9GD;
            return ((iHashCode + ((int) (j11 ^ (j11 >>> 32)))) * 31) + (this.vskcqLTQ ? 1 : 0);
        }

        public int ivfTYNl() {
            return osx7Pl0E(-1);
        }

        public int osx7Pl0E(int i10) {
            int i11;
            int i12 = i10 + 1;
            while (true) {
                int[] iArr = this.zYD7SXW6;
                if (i12 >= iArr.length || this.vskcqLTQ || (i11 = iArr[i12]) == 0 || i11 == 1) {
                    break;
                }
                i12++;
            }
            return i12;
        }

        public boolean rjljd6i() {
            return this.vo5p9AUA == -1 || ivfTYNl() < this.vo5p9AUA;
        }

        @Override // com.google.android.exoplayer2.NUIvmoc
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putLong(oZ7qYn(0), this.njNibPNp);
            bundle.putInt(oZ7qYn(1), this.vo5p9AUA);
            bundle.putParcelableArrayList(oZ7qYn(2), new ArrayList<>(Arrays.asList(this.gmzPK)));
            bundle.putIntArray(oZ7qYn(3), this.zYD7SXW6);
            bundle.putLongArray(oZ7qYn(4), this.xINpNt2d);
            bundle.putLong(oZ7qYn(5), this.fdmP9GD);
            bundle.putBoolean(oZ7qYn(6), this.vskcqLTQ);
            return bundle;
        }

        public MY3jR zPJpxWz(int i10) {
            int[] iArrELbhX59K = eLbhX59K(this.zYD7SXW6, i10);
            long[] jArrAXYSYCVY = aXYSYCVY(this.xINpNt2d, i10);
            return new MY3jR(this.njNibPNp, i10, iArrELbhX59K, (Uri[]) Arrays.copyOf(this.gmzPK, i10), jArrAXYSYCVY, this.fdmP9GD, this.vskcqLTQ);
        }

        public MY3jR(long j10, int i10, int[] iArr, Uri[] uriArr, long[] jArr, long j11, boolean z10) {
            t3jmd7k.MY3jR.eszJ2B0a(iArr.length == uriArr.length);
            this.njNibPNp = j10;
            this.vo5p9AUA = i10;
            this.zYD7SXW6 = iArr;
            this.gmzPK = uriArr;
            this.xINpNt2d = jArr;
            this.fdmP9GD = j11;
            this.vskcqLTQ = z10;
        }
    }

    public RFQ3AA8(Object obj, MY3jR[] mY3jRArr, long j10, long j11, int i10) {
        this.njNibPNp = obj;
        this.gmzPK = j10;
        this.zYD7SXW6 = j11;
        this.vo5p9AUA = mY3jRArr.length + i10;
        this.fdmP9GD = mY3jRArr;
        this.xINpNt2d = i10;
    }

    public static RFQ3AA8 aXYSYCVY(Bundle bundle) {
        MY3jR[] mY3jRArr;
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(dUI84(1));
        if (parcelableArrayList == null) {
            mY3jRArr = new MY3jR[0];
        } else {
            MY3jR[] mY3jRArr2 = new MY3jR[parcelableArrayList.size()];
            for (int i10 = 0; i10 < parcelableArrayList.size(); i10++) {
                mY3jRArr2[i10] = (MY3jR) MY3jR.pz7TsV.eszJ2B0a((Bundle) parcelableArrayList.get(i10));
            }
            mY3jRArr = mY3jRArr2;
        }
        return new RFQ3AA8(null, mY3jRArr, bundle.getLong(dUI84(2), 0L), bundle.getLong(dUI84(3), -9223372036854775807L), bundle.getInt(dUI84(4)));
    }

    private static String dUI84(int i10) {
        return Integer.toString(i10, 36);
    }

    public MY3jR eLbhX59K(int i10) {
        int i11 = this.xINpNt2d;
        return i10 < i11 ? pz7TsV : this.fdmP9GD[i10 - i11];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && RFQ3AA8.class == obj.getClass()) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            if (YcaGN.eLbhX59K(this.njNibPNp, rfq3aa8.njNibPNp) && this.vo5p9AUA == rfq3aa8.vo5p9AUA && this.gmzPK == rfq3aa8.gmzPK && this.zYD7SXW6 == rfq3aa8.zYD7SXW6 && this.xINpNt2d == rfq3aa8.xINpNt2d && Arrays.equals(this.fdmP9GD, rfq3aa8.fdmP9GD)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = this.vo5p9AUA * 31;
        Object obj = this.njNibPNp;
        return ((((((((i10 + (obj == null ? 0 : obj.hashCode())) * 31) + ((int) this.gmzPK)) * 31) + ((int) this.zYD7SXW6)) * 31) + this.xINpNt2d) * 31) + Arrays.hashCode(this.fdmP9GD);
    }

    public int ivfTYNl(long j10, long j11) {
        int i10 = this.vo5p9AUA - 1;
        while (i10 >= 0) {
            long j12 = j10;
            long j13 = j11;
            if (!osx7Pl0E(j12, j13, i10)) {
                break;
            }
            i10--;
            j10 = j12;
            j11 = j13;
        }
        if (i10 < 0 || !eLbhX59K(i10).dUI84()) {
            return -1;
        }
        return i10;
    }

    public final boolean osx7Pl0E(long j10, long j11, int i10) {
        if (j10 == Long.MIN_VALUE) {
            return false;
        }
        long j12 = eLbhX59K(i10).njNibPNp;
        if (j12 == Long.MIN_VALUE) {
            return j11 == -9223372036854775807L || j10 < j11;
        }
        return j10 < j12;
    }

    @Override // com.google.android.exoplayer2.NUIvmoc
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        for (MY3jR mY3jR : this.fdmP9GD) {
            arrayList.add(mY3jR.toBundle());
        }
        bundle.putParcelableArrayList(dUI84(1), arrayList);
        bundle.putLong(dUI84(2), this.gmzPK);
        bundle.putLong(dUI84(3), this.zYD7SXW6);
        bundle.putInt(dUI84(4), this.xINpNt2d);
        return bundle;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("AdPlaybackState(adsId=");
        sb2.append(this.njNibPNp);
        sb2.append(", adResumePositionUs=");
        sb2.append(this.gmzPK);
        sb2.append(", adGroups=[");
        for (int i10 = 0; i10 < this.fdmP9GD.length; i10++) {
            sb2.append("adGroup(timeUs=");
            sb2.append(this.fdmP9GD[i10].njNibPNp);
            sb2.append(", ads=[");
            for (int i11 = 0; i11 < this.fdmP9GD[i10].zYD7SXW6.length; i11++) {
                sb2.append("ad(state=");
                int i12 = this.fdmP9GD[i10].zYD7SXW6[i11];
                if (i12 == 0) {
                    sb2.append('_');
                } else if (i12 == 1) {
                    sb2.append('R');
                } else if (i12 == 2) {
                    sb2.append('S');
                } else if (i12 == 3) {
                    sb2.append('P');
                } else if (i12 != 4) {
                    sb2.append('?');
                } else {
                    sb2.append('!');
                }
                sb2.append(", durationUs=");
                sb2.append(this.fdmP9GD[i10].xINpNt2d[i11]);
                sb2.append(')');
                if (i11 < this.fdmP9GD[i10].zYD7SXW6.length - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append("])");
            if (i10 < this.fdmP9GD.length - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("])");
        return sb2.toString();
    }

    public int zDWsfFRp(long j10, long j11) {
        if (j10 != Long.MIN_VALUE && (j11 == -9223372036854775807L || j10 < j11)) {
            int i10 = this.xINpNt2d;
            while (i10 < this.vo5p9AUA && ((eLbhX59K(i10).njNibPNp != Long.MIN_VALUE && eLbhX59K(i10).njNibPNp <= j10) || !eLbhX59K(i10).rjljd6i())) {
                i10++;
            }
            if (i10 < this.vo5p9AUA) {
                return i10;
            }
        }
        return -1;
    }
}
