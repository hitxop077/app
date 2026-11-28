package Zi;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import net.one97.paytm.phoenix.util.YcaGN;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class SFMiYa {
    public final Lazy aXYSYCVY;
    public final Lazy dUI84;
    public final Lazy eLbhX59K;
    public final String eszJ2B0a;
    public final Lazy ivfTYNl;
    public final Lazy oZ7qYn;
    public final String osx7Pl0E;
    public final Lazy q1ORKN;
    public final Lazy qLLw0g;
    public final Lazy rjljd6i;
    public final String uTIfLNK0;
    public final Lazy uYRSwDm;
    public final String zDWsfFRp;
    public final Lazy zPJpxWz;

    public SFMiYa(String deeplink) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        this.eszJ2B0a = deeplink;
        this.aXYSYCVY = LazyKt.lazy(new Function0() { // from class: Zi.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SFMiYa.uTIfLNK0(this.njNibPNp);
            }
        });
        this.eLbhX59K = LazyKt.lazy(new Function0() { // from class: Zi.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SFMiYa.wtGiK9b(this.njNibPNp);
            }
        });
        this.zDWsfFRp = "aId=";
        this.ivfTYNl = LazyKt.lazy(new Function0() { // from class: Zi.XbU7b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SFMiYa.qLLw0g(this.njNibPNp);
            }
        });
        this.osx7Pl0E = "data=";
        this.dUI84 = LazyKt.lazy(new Function0() { // from class: Zi.W7Cnq5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SFMiYa.q1ORKN(this.njNibPNp);
            }
        });
        this.oZ7qYn = LazyKt.lazy(new Function0() { // from class: Zi.GU39Hcg
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SFMiYa.nyeBEo(this.njNibPNp);
            }
        });
        this.rjljd6i = LazyKt.lazy(new Function0() { // from class: Zi.HicDZW
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SFMiYa.eTQUrp(this.njNibPNp);
            }
        });
        this.zPJpxWz = LazyKt.lazy(new Function0() { // from class: Zi.JQAVH
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SFMiYa.gA0EO(this.njNibPNp);
            }
        });
        this.qLLw0g = LazyKt.lazy(new Function0() { // from class: Zi.Lx1jI
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SFMiYa.mK94T(this.njNibPNp);
            }
        });
        this.q1ORKN = LazyKt.lazy(new Function0() { // from class: Zi.Bv3FS
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SFMiYa.jdF33N(this.njNibPNp);
            }
        });
        this.uTIfLNK0 = p497q7.SFMiYa.DEEPLINK_URL_PREFIX;
        this.uYRSwDm = LazyKt.lazy(new Function0() { // from class: Zi.VVpVRy
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SFMiYa.fk0tr(this.njNibPNp);
            }
        });
    }

    public static final String eTQUrp(SFMiYa sFMiYa) {
        JSONObject jSONObjectMTWLV = sFMiYa.mTWLV();
        if (jSONObjectMTWLV != null) {
            return jSONObjectMTWLV.optString("path");
        }
        return null;
    }

    public static final String fk0tr(SFMiYa sFMiYa) {
        return sFMiYa.eImdmIyv();
    }

    public static final String gA0EO(SFMiYa sFMiYa) {
        JSONObject jSONObjectMTWLV = sFMiYa.mTWLV();
        if (jSONObjectMTWLV != null) {
            return jSONObjectMTWLV.optString("sparams");
        }
        return null;
    }

    public static final JSONObject jdF33N(SFMiYa sFMiYa) {
        try {
            return new JSONObject(sFMiYa.sMxPLer());
        } catch (Exception unused) {
            return null;
        }
    }

    public static final Map mK94T(SFMiYa sFMiYa) {
        return sFMiYa.yxejkub();
    }

    public static final String nyeBEo(SFMiYa sFMiYa) {
        JSONObject jSONObjectMTWLV = sFMiYa.mTWLV();
        if (jSONObjectMTWLV != null) {
            return jSONObjectMTWLV.optString("params");
        }
        return null;
    }

    public static final JSONObject q1ORKN(SFMiYa sFMiYa) {
        return sFMiYa.rJCQt16();
    }

    public static final String qLLw0g(SFMiYa sFMiYa) {
        return sFMiYa.uYRSwDm();
    }

    public static final String uTIfLNK0(SFMiYa sFMiYa) {
        return StringsKt.replace$default(sFMiYa.eszJ2B0a, "paytmmp://mini-app?", "", false, 4, (Object) null);
    }

    public static final List wtGiK9b(SFMiYa sFMiYa) {
        List listSplit$default = StringsKt.split$default((CharSequence) sFMiYa.jAM6dcNA(), new String[]{"&"}, false, 0, 6, (Object) null);
        Intrinsics.checkNotNull(listSplit$default, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.String>");
        return TypeIntrinsics.asMutableList(listSplit$default);
    }

    public final List bsO5Vo() {
        return (List) this.eLbhX59K.getValue();
    }

    public final JSONObject c1pvtY() {
        return (JSONObject) this.q1ORKN.getValue();
    }

    public final String eImdmIyv() {
        Object next;
        String strRemovePrefix;
        Iterator it2 = bsO5Vo().iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!StringsKt.startsWith$default((String) next, this.uTIfLNK0, false, 2, (Object) null));
        String str = (String) next;
        if (str != null) {
            String strSubstring = str.substring(4, str.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            if (strSubstring != null && (strRemovePrefix = StringsKt.removePrefix(strSubstring, (CharSequence) "\"")) != null) {
                return StringsKt.removeSuffix(strRemovePrefix, (CharSequence) "\"");
            }
        }
        return null;
    }

    public final String jAM6dcNA() {
        return (String) this.aXYSYCVY.getValue();
    }

    public final JSONObject mTWLV() {
        return (JSONObject) this.dUI84.getValue();
    }

    public final String n84TFkA9() {
        return !TextUtils.isEmpty(this.eszJ2B0a) ? PhoenixCommonUtils.eszJ2B0a.jNLC3lHE(this.eszJ2B0a) : "";
    }

    public final String oyaOvpOs() {
        return (String) this.oZ7qYn.getValue();
    }

    public final JSONObject rJCQt16() {
        Object next;
        try {
            Iterator it2 = bsO5Vo().iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!StringsKt.startsWith$default((String) next, this.osx7Pl0E, false, 2, (Object) null));
            String str = (String) next;
            if (str == null) {
                return null;
            }
            String strSubstring = str.substring(5, str.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            byte[] bArrDecode = Base64.decode(StringsKt.removeSuffix(StringsKt.removePrefix(strSubstring, (CharSequence) "\""), (CharSequence) "\""), 0);
            Intrinsics.checkNotNull(bArrDecode);
            Charset charsetForName = Charset.forName("UTF-8");
            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
            Object objNextValue = new JSONTokener(new String(bArrDecode, charsetForName)).nextValue();
            Intrinsics.checkNotNull(objNextValue, "null cannot be cast to non-null type org.json.JSONObject");
            return (JSONObject) objNextValue;
        } catch (Exception e10) {
            YcaGN.eszJ2B0a.eLbhX59K("PhoenixDeeplinkDataSource", "encoded data extraction " + this.eszJ2B0a, e10);
            return null;
        }
    }

    public final String rtsRj() {
        return (String) this.rjljd6i.getValue();
    }

    public final String sMxPLer() {
        return (String) this.zPJpxWz.getValue();
    }

    public final String uYRSwDm() {
        Object next;
        String strRemovePrefix;
        Iterator it2 = bsO5Vo().iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!StringsKt.startsWith$default((String) next, this.zDWsfFRp, false, 2, (Object) null));
        String str = (String) next;
        if (str != null) {
            String strSubstring = str.substring(4, str.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            if (strSubstring != null && (strRemovePrefix = StringsKt.removePrefix(strSubstring, (CharSequence) "\"")) != null) {
                return StringsKt.removeSuffix(strRemovePrefix, (CharSequence) "\"");
            }
        }
        return null;
    }

    public final Map yxejkub() {
        Uri uri = Uri.parse(this.eszJ2B0a);
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : queryParameterNames) {
            String str = (String) obj;
            if (!Intrinsics.areEqual(str, "aId") && !Intrinsics.areEqual(str, "data")) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (String str2 : arrayList) {
            String queryParameter = uri.getQueryParameter(str2);
            Pair pair = queryParameter != null ? TuplesKt.to(str2, queryParameter) : null;
            if (pair != null) {
                arrayList2.add(pair);
            }
        }
        return MapsKt.toMap(arrayList2);
    }
}
