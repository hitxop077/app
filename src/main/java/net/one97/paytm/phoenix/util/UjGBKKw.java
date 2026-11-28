package net.one97.paytm.phoenix.util;

import android.util.Base64;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class UjGBKKw {
    public static final MY3jR uYRSwDm = new MY3jR(null);
    public static final int yxejkub = 8;
    public final Lazy aXYSYCVY;
    public final Lazy dUI84;
    public final Lazy eLbhX59K;
    public final String eszJ2B0a;
    public final Lazy ivfTYNl;
    public final Lazy oZ7qYn;
    public final String osx7Pl0E;
    public final String q1ORKN;
    public final Lazy qLLw0g;
    public final Lazy rjljd6i;
    public final Lazy uTIfLNK0;
    public final String zDWsfFRp;
    public final Lazy zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean aXYSYCVY(String str) {
            return (str == null || str.length() == 0 || !StringsKt.startsWith$default(str, "paytmmp://mini-app?", false, 2, (Object) null)) ? false : true;
        }

        public final UjGBKKw eszJ2B0a(String str) {
            try {
                if (!aXYSYCVY(str)) {
                    return null;
                }
                Intrinsics.checkNotNull(str);
                return new UjGBKKw(str);
            } catch (Exception e10) {
                YcaGN.eszJ2B0a.eLbhX59K("PhoenixDeeplinkDataSource", "PhoenixDeeplinkDataSource", e10);
                return null;
            }
        }

        public MY3jR() {
        }
    }

    public UjGBKKw(String deeplink) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        this.eszJ2B0a = deeplink;
        this.aXYSYCVY = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.util.AliKj1I
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UjGBKKw.q1ORKN(this.njNibPNp);
            }
        });
        this.eLbhX59K = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.util.ItX6BnZf
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UjGBKKw.nyeBEo(this.njNibPNp);
            }
        });
        this.zDWsfFRp = "aId=";
        this.ivfTYNl = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.util.GMtmhHQ
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UjGBKKw.zPJpxWz(this.njNibPNp);
            }
        });
        this.osx7Pl0E = "data=";
        this.dUI84 = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.util.ZKBAd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UjGBKKw.qLLw0g(this.njNibPNp);
            }
        });
        this.oZ7qYn = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.util.EY5bX
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UjGBKKw.eTQUrp(this.njNibPNp);
            }
        });
        this.rjljd6i = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.util.Qq2TyU2J
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UjGBKKw.mK94T(this.njNibPNp);
            }
        });
        this.zPJpxWz = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.util.AfGFIA
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UjGBKKw.jdF33N(this.njNibPNp);
            }
        });
        this.qLLw0g = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.util.RNKsLmd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UjGBKKw.wtGiK9b(this.njNibPNp);
            }
        });
        this.q1ORKN = p497q7.SFMiYa.DEEPLINK_URL_PREFIX;
        this.uTIfLNK0 = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.util.I1KGSb0S
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UjGBKKw.gA0EO(this.njNibPNp);
            }
        });
    }

    public static final String eTQUrp(UjGBKKw ujGBKKw) {
        JSONObject jSONObjectYxejkub = ujGBKKw.yxejkub();
        if (jSONObjectYxejkub != null) {
            return jSONObjectYxejkub.optString("params");
        }
        return null;
    }

    public static final String gA0EO(UjGBKKw ujGBKKw) {
        return ujGBKKw.c1pvtY();
    }

    public static final String jdF33N(UjGBKKw ujGBKKw) {
        JSONObject jSONObjectYxejkub = ujGBKKw.yxejkub();
        if (jSONObjectYxejkub != null) {
            return jSONObjectYxejkub.optString("sparams");
        }
        return null;
    }

    public static final String mK94T(UjGBKKw ujGBKKw) {
        JSONObject jSONObjectYxejkub = ujGBKKw.yxejkub();
        if (jSONObjectYxejkub != null) {
            return jSONObjectYxejkub.optString("path");
        }
        return null;
    }

    public static final List nyeBEo(UjGBKKw ujGBKKw) {
        List listSplit$default = StringsKt.split$default((CharSequence) ujGBKKw.rJCQt16(), new String[]{"&"}, false, 0, 6, (Object) null);
        Intrinsics.checkNotNull(listSplit$default, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.String>");
        return TypeIntrinsics.asMutableList(listSplit$default);
    }

    public static final String q1ORKN(UjGBKKw ujGBKKw) {
        return StringsKt.replace$default(ujGBKKw.eszJ2B0a, "paytmmp://mini-app?", "", false, 4, (Object) null);
    }

    public static final JSONObject qLLw0g(UjGBKKw ujGBKKw) {
        return ujGBKKw.mTWLV();
    }

    public static final JSONObject wtGiK9b(UjGBKKw ujGBKKw) {
        try {
            return new JSONObject(ujGBKKw.bsO5Vo());
        } catch (Exception unused) {
            return null;
        }
    }

    public static final String zPJpxWz(UjGBKKw ujGBKKw) {
        return ujGBKKw.uTIfLNK0();
    }

    public final String bsO5Vo() {
        return (String) this.zPJpxWz.getValue();
    }

    public final String c1pvtY() {
        Object next;
        String strRemovePrefix;
        Iterator it2 = oyaOvpOs().iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!StringsKt.startsWith$default((String) next, this.q1ORKN, false, 2, (Object) null));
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

    public final String eImdmIyv() {
        return (String) this.uTIfLNK0.getValue();
    }

    public final String jAM6dcNA() {
        return (String) this.rjljd6i.getValue();
    }

    public final JSONObject mTWLV() {
        Object next;
        try {
            Iterator it2 = oyaOvpOs().iterator();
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

    public final boolean n84TFkA9(String key, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        JSONObject jSONObjectSMxPLer = sMxPLer();
        return jSONObjectSMxPLer != null ? jSONObjectSMxPLer.optBoolean(key, z10) : z10;
    }

    public final List oyaOvpOs() {
        return (List) this.eLbhX59K.getValue();
    }

    public final String rJCQt16() {
        return (String) this.aXYSYCVY.getValue();
    }

    public final String rtsRj() {
        return (String) this.oZ7qYn.getValue();
    }

    public final JSONObject sMxPLer() {
        return (JSONObject) this.qLLw0g.getValue();
    }

    public final String uTIfLNK0() {
        Object next;
        String strRemovePrefix;
        Iterator it2 = oyaOvpOs().iterator();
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

    public final String uYRSwDm() {
        return (String) this.ivfTYNl.getValue();
    }

    public final JSONObject yxejkub() {
        return (JSONObject) this.dUI84.getValue();
    }
}
