package Sf;

import android.net.ParseException;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.deeplink.DeepLinkData;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class VVpVRy {
    public final HashMap aXYSYCVY;
    public final DeepLinkData eszJ2B0a;

    public VVpVRy(DeepLinkData deepLinkData, HashMap params) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        Intrinsics.checkNotNullParameter(params, "params");
        this.eszJ2B0a = deepLinkData;
        this.aXYSYCVY = params;
    }

    public Tf.MY3jR aXYSYCVY() {
        return new Tf.MY3jR.RFQ3AA8((String) this.aXYSYCVY.get("city"));
    }

    public Tf.MY3jR dUI84() {
        return new Tf.MY3jR.N1vNRFSd((String) this.aXYSYCVY.get("city"));
    }

    public Tf.MY3jR eLbhX59K() {
        String str = (String) this.aXYSYCVY.get("city");
        String str2 = (String) this.aXYSYCVY.get("code");
        return str2 != null ? new Tf.MY3jR.AAnYcst(str, str2) : new Tf.MY3jR.GU39Hcg(str);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0038 A[Catch: ParseException -> 0x003d, TRY_LEAVE, TryCatch #0 {ParseException -> 0x003d, blocks: (B:4:0x0010, B:6:0x001a, B:10:0x0032, B:9:0x0028, B:12:0x0038), top: B:19:0x0010 }] */
    public Tf.MY3jR eszJ2B0a() {
        String strSubstring;
        int i10;
        String str = (String) this.aXYSYCVY.get("actor_id");
        int i11 = -1;
        if (str != null) {
            try {
                if (StringsKt.contains$default((CharSequence) str, (CharSequence) Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, false, 2, (Object) null)) {
                    int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) str, '-', 0, false, 6, (Object) null);
                    if (iLastIndexOf$default == -1) {
                        strSubstring = str;
                    } else {
                        strSubstring = str.substring(iLastIndexOf$default + 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    }
                    i10 = Integer.parseInt(strSubstring);
                } else {
                    i10 = Integer.parseInt(str);
                }
            } catch (ParseException unused) {
            }
        } else {
            i10 = Integer.parseInt(str);
        }
        i11 = i10;
        return str != null ? new Tf.MY3jR.C0191MY3jR(String.valueOf(i11)) : new Tf.MY3jR.GU39Hcg(null, 1, null);
    }

    public Tf.MY3jR ivfTYNl() {
        String str = (String) this.aXYSYCVY.get("city");
        String str2 = (String) this.aXYSYCVY.get(SFMiYa.MOVIE_CONTENT_ID);
        return str2 != null ? new Tf.MY3jR.XbU7b(str2, str, 3) : new Tf.MY3jR.GU39Hcg(null, 1, null);
    }

    public Tf.MY3jR oZ7qYn() {
        String str = (String) this.aXYSYCVY.get("city");
        String str2 = (String) this.aXYSYCVY.get("code");
        String str3 = (String) this.aXYSYCVY.get("tab");
        int i10 = 1;
        if (str3 != null) {
            try {
                i10 = Integer.parseInt(str3);
            } catch (Exception unused) {
            }
        }
        return str2 != null ? new Tf.MY3jR.W7Cnq5(str2, str, i10) : new Tf.MY3jR.GU39Hcg(str);
    }

    public Tf.MY3jR osx7Pl0E() {
        return new Tf.MY3jR.LNd998w((String) this.aXYSYCVY.get("city"));
    }

    public Tf.MY3jR q1ORKN() {
        return new Tf.MY3jR.JQAVH((String) this.aXYSYCVY.get("city"), (String) this.aXYSYCVY.get(SFMiYa.PUSH_FILTER_DETAILS));
    }

    public Tf.MY3jR qLLw0g() {
        return new Tf.MY3jR.GU39Hcg((String) this.aXYSYCVY.get("city"));
    }

    public Tf.MY3jR rjljd6i() {
        String str = (String) this.aXYSYCVY.get("order_id");
        return str != null ? new Tf.MY3jR.HicDZW(str) : new Tf.MY3jR.GU39Hcg(null, 1, null);
    }

    public Tf.MY3jR zDWsfFRp() {
        int i10;
        String str = (String) this.aXYSYCVY.get("city");
        String str2 = (String) this.aXYSYCVY.get(SFMiYa.MOVIE_CONTENT_ID);
        String str3 = (String) this.aXYSYCVY.get("tab");
        if (str3 != null) {
            try {
                i10 = Integer.parseInt(str3);
            } catch (Exception unused) {
                i10 = 1;
            }
        } else {
            i10 = 1;
        }
        return str2 != null ? new Tf.MY3jR.XbU7b(str2, str, i10) : new Tf.MY3jR.GU39Hcg(null, 1, null);
    }

    public Tf.MY3jR zPJpxWz() {
        return Intrinsics.areEqual(this.aXYSYCVY.get("type"), SFMiYa.MOVIE_SUMMARY_MOVIE_CINEMA_NAME) ? eLbhX59K() : oZ7qYn();
    }
}
