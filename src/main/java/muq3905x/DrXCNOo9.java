package muq3905x;

import android.os.Bundle;
import com.google.android.exoplayer2.LzHtV;
import com.google.common.collect.UhFXwfhx;
import com.google.common.collect.XVd5q;
import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class DrXCNOo9 implements com.google.android.exoplayer2.NUIvmoc {
    public static final com.google.android.exoplayer2.NUIvmoc.MY3jR xINpNt2d = new com.google.android.exoplayer2.NUIvmoc.MY3jR() { // from class: muq3905x.ZnYtB8l
        @Override // com.google.android.exoplayer2.NUIvmoc.MY3jR
        public final com.google.android.exoplayer2.NUIvmoc eszJ2B0a(Bundle bundle) {
            return DrXCNOo9.eszJ2B0a(bundle);
        }
    };
    public final LzHtV[] gmzPK;
    public final int njNibPNp;
    public final String vo5p9AUA;
    public int zYD7SXW6;

    public DrXCNOo9(LzHtV... lzHtVArr) {
        this("", lzHtVArr);
    }

    public static String dUI84(String str) {
        return (str == null || str.equals("und")) ? "" : str;
    }

    public static /* synthetic */ DrXCNOo9 eszJ2B0a(Bundle bundle) {
        return new DrXCNOo9(bundle.getString(ivfTYNl(1), ""), (LzHtV[]) t3jmd7k.RFQ3AA8.eLbhX59K(LzHtV.gWHlGdCk, bundle.getParcelableArrayList(ivfTYNl(0)), UhFXwfhx.of()).toArray(new LzHtV[0]));
    }

    private static String ivfTYNl(int i10) {
        return Integer.toString(i10, 36);
    }

    public static int oZ7qYn(int i10) {
        return i10 | p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
    }

    public static void osx7Pl0E(String str, String str2, String str3, int i10) {
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 78 + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb2.append("Different ");
        sb2.append(str);
        sb2.append(" combined in one TrackGroup: '");
        sb2.append(str2);
        sb2.append("' (track 0) and '");
        sb2.append(str3);
        sb2.append("' (track ");
        sb2.append(i10);
        sb2.append(")");
        t3jmd7k.O5Z56VT6.zDWsfFRp("TrackGroup", "", new IllegalStateException(sb2.toString()));
    }

    public DrXCNOo9 aXYSYCVY(String str) {
        return new DrXCNOo9(str, this.gmzPK);
    }

    public LzHtV eLbhX59K(int i10) {
        return this.gmzPK[i10];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && DrXCNOo9.class == obj.getClass()) {
            DrXCNOo9 drXCNOo9 = (DrXCNOo9) obj;
            if (this.njNibPNp == drXCNOo9.njNibPNp && this.vo5p9AUA.equals(drXCNOo9.vo5p9AUA) && Arrays.equals(this.gmzPK, drXCNOo9.gmzPK)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.zYD7SXW6 == 0) {
            this.zYD7SXW6 = ((527 + this.vo5p9AUA.hashCode()) * 31) + Arrays.hashCode(this.gmzPK);
        }
        return this.zYD7SXW6;
    }

    public final void rjljd6i() {
        String strDUI84 = dUI84(this.gmzPK[0].gmzPK);
        int iOZ7qYn = oZ7qYn(this.gmzPK[0].xINpNt2d);
        int i10 = 1;
        while (true) {
            LzHtV[] lzHtVArr = this.gmzPK;
            if (i10 >= lzHtVArr.length) {
                return;
            }
            if (!strDUI84.equals(dUI84(lzHtVArr[i10].gmzPK))) {
                LzHtV[] lzHtVArr2 = this.gmzPK;
                osx7Pl0E("languages", lzHtVArr2[0].gmzPK, lzHtVArr2[i10].gmzPK, i10);
                return;
            } else {
                if (iOZ7qYn != oZ7qYn(this.gmzPK[i10].xINpNt2d)) {
                    osx7Pl0E("role flags", Integer.toBinaryString(this.gmzPK[0].xINpNt2d), Integer.toBinaryString(this.gmzPK[i10].xINpNt2d), i10);
                    return;
                }
                i10++;
            }
        }
    }

    @Override // com.google.android.exoplayer2.NUIvmoc
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(ivfTYNl(0), t3jmd7k.RFQ3AA8.dUI84(XVd5q.qLLw0g(this.gmzPK)));
        bundle.putString(ivfTYNl(1), this.vo5p9AUA);
        return bundle;
    }

    public int zDWsfFRp(LzHtV lzHtV) {
        int i10 = 0;
        while (true) {
            LzHtV[] lzHtVArr = this.gmzPK;
            if (i10 >= lzHtVArr.length) {
                return -1;
            }
            if (lzHtV == lzHtVArr[i10]) {
                return i10;
            }
            i10++;
        }
    }

    public DrXCNOo9(String str, LzHtV... lzHtVArr) {
        t3jmd7k.MY3jR.eszJ2B0a(lzHtVArr.length > 0);
        this.vo5p9AUA = str;
        this.gmzPK = lzHtVArr;
        this.njNibPNp = lzHtVArr.length;
        rjljd6i();
    }
}
