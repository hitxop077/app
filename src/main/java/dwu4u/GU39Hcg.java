package dwu4u;

import android.net.Uri;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GU39Hcg {
    public static final MY3jR mK94T = new MY3jR(null);
    public final String aXYSYCVY;
    public final Map bsO5Vo;
    public final JSONArray c1pvtY;
    public final boolean dUI84;
    public final JSONArray eImdmIyv;
    public final boolean eLbhX59K;
    public final boolean eszJ2B0a;
    public final EnumSet ivfTYNl;
    public final String jAM6dcNA;
    public final boolean mTWLV;
    public final JSONArray n84TFkA9;
    public final dwu4u.AAnYcst oZ7qYn;
    public final Map osx7Pl0E;
    public final JSONArray oyaOvpOs;
    public final boolean q1ORKN;
    public final boolean qLLw0g;
    public final String rJCQt16;
    public final String rjljd6i;
    public final String rtsRj;
    public final JSONArray sMxPLer;
    public final JSONArray uTIfLNK0;
    public final String uYRSwDm;
    public final boolean yxejkub;
    public final int zDWsfFRp;
    public final String zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class AAnYcst {
        public static final MY3jR ivfTYNl = new MY3jR(null);
        public final String aXYSYCVY;
        public final Uri eLbhX59K;
        public final String eszJ2B0a;
        public final int[] zDWsfFRp;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final int[] aXYSYCVY(JSONArray jSONArray) {
                if (jSONArray == null) {
                    return null;
                }
                int length = jSONArray.length();
                int[] iArr = new int[length];
                if (length > 0) {
                    int i10 = 0;
                    while (true) {
                        int i11 = i10 + 1;
                        int i12 = -1;
                        int iOptInt = jSONArray.optInt(i10, -1);
                        if (iOptInt == -1) {
                            String versionString = jSONArray.optString(i10);
                            if (!RkdvoZ.bzHsCEa(versionString)) {
                                try {
                                    Intrinsics.checkNotNullExpressionValue(versionString, "versionString");
                                    i12 = Integer.parseInt(versionString);
                                } catch (NumberFormatException e10) {
                                    RkdvoZ.wZvYQ("FacebookSDK", e10);
                                }
                                iOptInt = i12;
                            }
                        }
                        iArr[i10] = iOptInt;
                        if (i11 >= length) {
                            break;
                        }
                        i10 = i11;
                    }
                }
                return iArr;
            }

            public final AAnYcst eszJ2B0a(JSONObject dialogConfigJSON) {
                Intrinsics.checkNotNullParameter(dialogConfigJSON, "dialogConfigJSON");
                String dialogNameWithFeature = dialogConfigJSON.optString("name");
                if (RkdvoZ.bzHsCEa(dialogNameWithFeature)) {
                    return null;
                }
                Intrinsics.checkNotNullExpressionValue(dialogNameWithFeature, "dialogNameWithFeature");
                List listSplit$default = StringsKt.split$default((CharSequence) dialogNameWithFeature, new String[]{"|"}, false, 0, 6, (Object) null);
                if (listSplit$default.size() != 2) {
                    return null;
                }
                String str = (String) CollectionsKt.first(listSplit$default);
                String str2 = (String) CollectionsKt.last(listSplit$default);
                if (RkdvoZ.bzHsCEa(str) || RkdvoZ.bzHsCEa(str2)) {
                    return null;
                }
                String strOptString = dialogConfigJSON.optString("url");
                return new AAnYcst(str, str2, RkdvoZ.bzHsCEa(strOptString) ? null : Uri.parse(strOptString), aXYSYCVY(dialogConfigJSON.optJSONArray("versions")), null);
            }

            public MY3jR() {
            }
        }

        public /* synthetic */ AAnYcst(String str, String str2, Uri uri, int[] iArr, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, uri, iArr);
        }

        public final String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public AAnYcst(String str, String str2, Uri uri, int[] iArr) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = str2;
            this.eLbhX59K = uri;
            this.zDWsfFRp = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public GU39Hcg(boolean z10, String nuxContent, boolean z11, int i10, EnumSet smartLoginOptions, Map dialogConfigurations, boolean z12, dwu4u.AAnYcst errorClassification, String smartLoginBookmarkIconURL, String smartLoginMenuIconURL, boolean z13, boolean z14, JSONArray jSONArray, String sdkUpdateMessage, boolean z15, boolean z16, String str, String str2, String str3, JSONArray jSONArray2, JSONArray jSONArray3, Map map, JSONArray jSONArray4, JSONArray jSONArray5, JSONArray jSONArray6) {
        Intrinsics.checkNotNullParameter(nuxContent, "nuxContent");
        Intrinsics.checkNotNullParameter(smartLoginOptions, "smartLoginOptions");
        Intrinsics.checkNotNullParameter(dialogConfigurations, "dialogConfigurations");
        Intrinsics.checkNotNullParameter(errorClassification, "errorClassification");
        Intrinsics.checkNotNullParameter(smartLoginBookmarkIconURL, "smartLoginBookmarkIconURL");
        Intrinsics.checkNotNullParameter(smartLoginMenuIconURL, "smartLoginMenuIconURL");
        Intrinsics.checkNotNullParameter(sdkUpdateMessage, "sdkUpdateMessage");
        this.eszJ2B0a = z10;
        this.aXYSYCVY = nuxContent;
        this.eLbhX59K = z11;
        this.zDWsfFRp = i10;
        this.ivfTYNl = smartLoginOptions;
        this.osx7Pl0E = dialogConfigurations;
        this.dUI84 = z12;
        this.oZ7qYn = errorClassification;
        this.rjljd6i = smartLoginBookmarkIconURL;
        this.zPJpxWz = smartLoginMenuIconURL;
        this.qLLw0g = z13;
        this.q1ORKN = z14;
        this.uTIfLNK0 = jSONArray;
        this.uYRSwDm = sdkUpdateMessage;
        this.yxejkub = z15;
        this.mTWLV = z16;
        this.rJCQt16 = str;
        this.jAM6dcNA = str2;
        this.rtsRj = str3;
        this.oyaOvpOs = jSONArray2;
        this.n84TFkA9 = jSONArray3;
        this.bsO5Vo = map;
        this.sMxPLer = jSONArray4;
        this.c1pvtY = jSONArray5;
        this.eImdmIyv = jSONArray6;
    }

    public final JSONArray aXYSYCVY() {
        return this.sMxPLer;
    }

    public final JSONArray dUI84() {
        return this.n84TFkA9;
    }

    public final boolean eLbhX59K() {
        return this.q1ORKN;
    }

    public final boolean eszJ2B0a() {
        return this.dUI84;
    }

    public final JSONArray ivfTYNl() {
        return this.uTIfLNK0;
    }

    public final boolean mTWLV() {
        return this.eszJ2B0a;
    }

    public final JSONArray oZ7qYn() {
        return this.oyaOvpOs;
    }

    public final boolean osx7Pl0E() {
        return this.qLLw0g;
    }

    public final String q1ORKN() {
        return this.uYRSwDm;
    }

    public final String qLLw0g() {
        return this.rtsRj;
    }

    public final String rjljd6i() {
        return this.rJCQt16;
    }

    public final JSONArray uTIfLNK0() {
        return this.eImdmIyv;
    }

    public final int uYRSwDm() {
        return this.zDWsfFRp;
    }

    public final String yxejkub() {
        return this.jAM6dcNA;
    }

    public final dwu4u.AAnYcst zDWsfFRp() {
        return this.oZ7qYn;
    }

    public final JSONArray zPJpxWz() {
        return this.c1pvtY;
    }
}
