package net.one97.paytm.recharge.common.utils;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Set;
import kotlin.Function;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.recharge.di.helper.GTMLoader;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class JQAVH {
    public static final Set eszJ2B0a = SetsKt.setOf((Object[]) new Character[]{'a', 'e', 'i', 'o', 'u'});

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements androidx.lifecycle.RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public MY3jR(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.lifecycle.RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    public static final boolean aXYSYCVY(String str) {
        return !TextUtils.isEmpty(str);
    }

    public static final Double dUI84(Object obj) {
        if (obj instanceof Double) {
            return (Double) obj;
        }
        if (obj instanceof Number) {
            return Double.valueOf(((Number) obj).doubleValue());
        }
        return null;
    }

    public static final void eLbhX59K(Function0 mocked, Function0 generic) {
        Intrinsics.checkNotNullParameter(mocked, "mocked");
        Intrinsics.checkNotNullParameter(generic, "generic");
        generic.invoke();
    }

    public static final String eszJ2B0a(String inContactNumber) {
        Intrinsics.checkNotNullParameter(inContactNumber, "inContactNumber");
        if (TextUtils.isEmpty(inContactNumber)) {
            return "";
        }
        int length = inContactNumber.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = Intrinsics.compare((int) inContactNumber.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        String strReplace = new Regex("[^\\d+]").replace(inContactNumber.subSequence(i10, length + 1).toString(), "");
        int i11 = 2;
        if (StringsKt.startsWith$default(strReplace, "+91", false, 2, (Object) null)) {
            i11 = 3;
        } else if (!StringsKt.startsWith$default(strReplace, "91", false, 2, (Object) null)) {
            i11 = StringsKt.startsWith$default(strReplace, "0", false, 2, (Object) null) ? 1 : 0;
        }
        String strSubstring = strReplace.substring(i11, strReplace.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        int length2 = strSubstring.length() - 1;
        int i12 = 0;
        boolean z12 = false;
        while (i12 <= length2) {
            boolean z13 = Intrinsics.compare((int) strSubstring.charAt(!z12 ? i12 : length2), 32) <= 0;
            if (z12) {
                if (!z13) {
                    break;
                }
                length2--;
            } else if (z13) {
                i12++;
            } else {
                z12 = true;
            }
        }
        return new Regex(" ").replace(strSubstring.subSequence(i12, length2 + 1).toString(), "");
    }

    public static final Double ivfTYNl(JSONObject jSONObject, String str, Double d10) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Double dDUI84 = dUI84(jSONObject.opt(str));
        return dDUI84 == null ? d10 : dDUI84;
    }

    public static final boolean oZ7qYn(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        try {
            if (StringsKt.equals("release", SDKConstants.KEY_STAGING_API, true)) {
                return true;
            }
            Object objFromJson = new Gson().fromJson(GTMLoader.eszJ2B0a.d3penA(), (Class<Object>) HashMap.class);
            HashMap map = objFromJson instanceof HashMap ? (HashMap) objFromJson : null;
            if (!TextUtils.isEmpty(str) && map != null && map.containsKey(str)) {
                Intrinsics.checkNotNull(map);
                if (AL02fFI.nyeBEo((String) map.get(str), context)) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static final String osx7Pl0E(String inContactNumber) {
        Intrinsics.checkNotNullParameter(inContactNumber, "inContactNumber");
        if (TextUtils.isEmpty(inContactNumber)) {
            return "";
        }
        int length = inContactNumber.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = Intrinsics.compare((int) inContactNumber.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        return new Regex(" ").replace(new Regex("[^\\d+]").replace(inContactNumber.subSequence(i10, length + 1).toString(), ""), "");
    }

    public static final boolean rjljd6i(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        CWlPQz9u.MY3jR mY3jR = CWlPQz9u.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        C6.AAnYcst aAnYcstAXYSYCVY = mY3jR.aXYSYCVY(applicationContext);
        if (aAnYcstAXYSYCVY.dUI84("debug.setting.recharge.post.os.revamp", false) && !aAnYcstAXYSYCVY.qLLw0g("debug.setting.recharge.post.os.revamp", true, false)) {
            return false;
        }
        try {
            Object objFromJson = new Gson().fromJson(GTMLoader.eszJ2B0a.ixFdeR(), (Class<Object>) HashMap.class);
            HashMap map = objFromJson instanceof HashMap ? (HashMap) objFromJson : null;
            if (StringsKt.equals(SDKConstants.KEY_STAGING_API, "release", true)) {
                if (map != null) {
                }
                if (map != null) {
                }
                if (map != null) {
                }
            }
            if (!TextUtils.isEmpty(str) && map != null && map.containsKey(str)) {
                Intrinsics.checkNotNull(map);
                if (AL02fFI.nyeBEo((String) map.get(str), context)) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static final void zDWsfFRp(androidx.lifecycle.RkdvoZ rkdvoZ, androidx.lifecycle.ZKBAd zKBAd, Function1 body) {
        Intrinsics.checkNotNullParameter(rkdvoZ, "<this>");
        Intrinsics.checkNotNullParameter(body, "body");
        if (zKBAd != null) {
            zKBAd.observe(rkdvoZ, new MY3jR(body));
        }
    }
}
