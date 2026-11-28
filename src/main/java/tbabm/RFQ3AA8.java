package tbabm;

import android.os.Bundle;
import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 implements com.google.android.exoplayer2.NUIvmoc {
    public static final com.google.android.exoplayer2.NUIvmoc.MY3jR fdmP9GD = new com.google.android.exoplayer2.NUIvmoc.MY3jR() { // from class: tbabm.AAnYcst
        @Override // com.google.android.exoplayer2.NUIvmoc.MY3jR
        public final com.google.android.exoplayer2.NUIvmoc eszJ2B0a(Bundle bundle) {
            return RFQ3AA8.eszJ2B0a(bundle);
        }
    };
    public final int gmzPK;
    public final int njNibPNp;
    public final int vo5p9AUA;
    public int xINpNt2d;
    public final byte[] zYD7SXW6;

    public RFQ3AA8(int i10, int i11, int i12, byte[] bArr) {
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
        this.gmzPK = i12;
        this.zYD7SXW6 = bArr;
    }

    public static int aXYSYCVY(int i10) {
        if (i10 == 1) {
            return 1;
        }
        if (i10 != 9) {
            return (i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? 2 : -1;
        }
        return 6;
    }

    public static int eLbhX59K(int i10) {
        if (i10 == 1) {
            return 3;
        }
        if (i10 == 16) {
            return 6;
        }
        if (i10 != 18) {
            return (i10 == 6 || i10 == 7) ? 3 : -1;
        }
        return 7;
    }

    public static /* synthetic */ RFQ3AA8 eszJ2B0a(Bundle bundle) {
        return new RFQ3AA8(bundle.getInt(zDWsfFRp(0), -1), bundle.getInt(zDWsfFRp(1), -1), bundle.getInt(zDWsfFRp(2), -1), bundle.getByteArray(zDWsfFRp(3)));
    }

    private static String zDWsfFRp(int i10) {
        return Integer.toString(i10, 36);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && RFQ3AA8.class == obj.getClass()) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            if (this.njNibPNp == rfq3aa8.njNibPNp && this.vo5p9AUA == rfq3aa8.vo5p9AUA && this.gmzPK == rfq3aa8.gmzPK && Arrays.equals(this.zYD7SXW6, rfq3aa8.zYD7SXW6)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.xINpNt2d == 0) {
            this.xINpNt2d = ((((((527 + this.njNibPNp) * 31) + this.vo5p9AUA) * 31) + this.gmzPK) * 31) + Arrays.hashCode(this.zYD7SXW6);
        }
        return this.xINpNt2d;
    }

    @Override // com.google.android.exoplayer2.NUIvmoc
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(zDWsfFRp(0), this.njNibPNp);
        bundle.putInt(zDWsfFRp(1), this.vo5p9AUA);
        bundle.putInt(zDWsfFRp(2), this.gmzPK);
        bundle.putByteArray(zDWsfFRp(3), this.zYD7SXW6);
        return bundle;
    }

    public String toString() {
        int i10 = this.njNibPNp;
        int i11 = this.vo5p9AUA;
        int i12 = this.gmzPK;
        boolean z10 = this.zYD7SXW6 != null;
        StringBuilder sb2 = new StringBuilder(55);
        sb2.append("ColorInfo(");
        sb2.append(i10);
        sb2.append(", ");
        sb2.append(i11);
        sb2.append(", ");
        sb2.append(i12);
        sb2.append(", ");
        sb2.append(z10);
        sb2.append(")");
        return sb2.toString();
    }
}
