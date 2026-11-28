package A7;

import B7.Lx1jI;
import android.net.Uri;
import com.paytm.utility.imagelib.PaytmLibraryGlideModule;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import wjevkne.N1vNRFSd;
import wjevkne.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR implements p706x7.AAnYcst {
    public final Map aXYSYCVY;
    public final boolean eLbhX59K;
    public Uri eszJ2B0a;
    public int ivfTYNl;
    public final String zDWsfFRp;

    public MY3jR(Uri imageUri, Map map, boolean z10) {
        Intrinsics.checkNotNullParameter(imageUri, "imageUri");
        this.eszJ2B0a = imageUri;
        this.aXYSYCVY = map;
        this.eLbhX59K = z10;
        String string = imageUri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.zDWsfFRp = string;
    }

    @Override // p706x7.AAnYcst
    public String aXYSYCVY(int i10) {
        PaytmLibraryGlideModule.Companion companion = PaytmLibraryGlideModule.INSTANCE;
        if (!companion.aXYSYCVY() || !this.eLbhX59K) {
            return this.zDWsfFRp;
        }
        if (StringsKt.equals$default(this.eszJ2B0a.getHost(), "assetscdn1.paytm.com", false, 2, null) || StringsKt.equals$default(this.eszJ2B0a.getHost(), "assetscdn.paytm.com", false, 2, null)) {
            Uri uri = this.eszJ2B0a;
            Lx1jI lx1jI = Lx1jI.IM_WIDTH;
            if (uri.getQueryParameter(lx1jI.getParam()) == null) {
                Uri uri2 = this.eszJ2B0a;
                Lx1jI lx1jI2 = Lx1jI.IM_POLICY;
                if (uri2.getQueryParameter(lx1jI2.getParam()) == null) {
                    Uri uri3 = this.eszJ2B0a;
                    Lx1jI lx1jI3 = Lx1jI.IM_FORMAT;
                    if (uri3.getQueryParameter(lx1jI3.getParam()) == null) {
                        Uri.Builder builderBuildUpon = this.eszJ2B0a.buildUpon();
                        if (i10 > 0) {
                            builderBuildUpon.appendQueryParameter(lx1jI.getParam(), String.valueOf(i10));
                        }
                        int iZDWsfFRp = companion.zDWsfFRp();
                        if (iZDWsfFRp == B7.MY3jR.HQ.ordinal()) {
                            builderBuildUpon.appendQueryParameter(lx1jI2.getParam(), "hq");
                        } else if (iZDWsfFRp == B7.MY3jR.HQ_CHORME.ordinal()) {
                            builderBuildUpon.appendQueryParameter(lx1jI2.getParam(), "hq");
                            builderBuildUpon.appendQueryParameter(lx1jI3.getParam(), "chrome");
                        } else if (iZDWsfFRp == B7.MY3jR.LQ_60.ordinal()) {
                            builderBuildUpon.appendQueryParameter(lx1jI2.getParam(), "lq_60");
                        } else if (iZDWsfFRp == B7.MY3jR.LQ_60_CHROME.ordinal()) {
                            builderBuildUpon.appendQueryParameter(lx1jI2.getParam(), "lq_60");
                            builderBuildUpon.appendQueryParameter(lx1jI3.getParam(), "chrome");
                        } else if (iZDWsfFRp == B7.MY3jR.LQ.ordinal()) {
                            builderBuildUpon.appendQueryParameter(lx1jI2.getParam(), "lq");
                        } else if (iZDWsfFRp == B7.MY3jR.LQ_CHROME.ordinal()) {
                            builderBuildUpon.appendQueryParameter(lx1jI2.getParam(), "lq");
                            builderBuildUpon.appendQueryParameter(lx1jI3.getParam(), "chrome");
                        }
                        this.eszJ2B0a = builderBuildUpon.build();
                    }
                }
            }
            return this.zDWsfFRp;
        }
        String string = this.eszJ2B0a.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (obj instanceof MY3jR) {
            MY3jR mY3jR = (MY3jR) obj;
            if ((Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) || Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp)) && Intrinsics.areEqual(eszJ2B0a(), mY3jR.eszJ2B0a())) {
                return true;
            }
        }
        return false;
    }

    @Override // p706x7.AAnYcst
    public RFQ3AA8 eszJ2B0a() {
        if (this.aXYSYCVY == null) {
            return null;
        }
        N1vNRFSd.MY3jR mY3jR = new N1vNRFSd.MY3jR();
        for (Map.Entry entry : this.aXYSYCVY.entrySet()) {
            mY3jR.eszJ2B0a((String) entry.getKey(), (String) entry.getValue());
        }
        return mY3jR.eLbhX59K();
    }

    public int hashCode() {
        if (this.ivfTYNl == 0) {
            int iHashCode = this.eszJ2B0a.hashCode();
            this.ivfTYNl = iHashCode;
            int i10 = iHashCode * 31;
            RFQ3AA8 rfq3aa8EszJ2B0a = eszJ2B0a();
            this.ivfTYNl = i10 + (rfq3aa8EszJ2B0a != null ? rfq3aa8EszJ2B0a.hashCode() : 0);
        }
        return this.ivfTYNl;
    }

    public String toString() {
        String string = this.eszJ2B0a.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
