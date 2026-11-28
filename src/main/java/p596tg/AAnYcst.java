package p596tg;

import android.content.Context;
import android.os.Build;
import android.telephony.TelephonyManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    public final String aXYSYCVY(Context context, List countries) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(countries, "countries");
        Object systemService = context.getSystemService(HicDZW.KEY_PHONE);
        String upperCase = null;
        TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
        if (telephonyManager == null) {
            return "IN";
        }
        String simCountryIso = telephonyManager.getSimCountryIso();
        if (simCountryIso != null && (string = StringsKt.trim((CharSequence) simCountryIso).toString()) != null) {
            upperCase = string.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        }
        if (upperCase == null) {
            upperCase = "";
        }
        return eLbhX59K(upperCase, eszJ2B0a(telephonyManager, 0), eszJ2B0a(telephonyManager, 1), countries);
    }

    public final String eLbhX59K(String simIso, String networkIso1, String networkIso2, List countries) {
        Object obj;
        Object next;
        String strZDWsfFRp;
        Intrinsics.checkNotNullParameter(simIso, "simIso");
        Intrinsics.checkNotNullParameter(networkIso1, "networkIso1");
        Intrinsics.checkNotNullParameter(networkIso2, "networkIso2");
        Intrinsics.checkNotNullParameter(countries, "countries");
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{simIso, networkIso1, networkIso2});
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listListOf) {
            if (!StringsKt.isBlank((String) obj2)) {
                arrayList.add(obj2);
            }
        }
        Iterator it2 = arrayList.iterator();
        do {
            obj = null;
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (StringsKt.equals((String) next, "IN", true));
        String str = (String) next;
        if (str == null) {
            if (StringsKt.isBlank(simIso)) {
                simIso = "IN";
            }
            str = simIso;
        }
        for (Object obj3 : countries) {
            if (StringsKt.equals(((W7Cnq5) obj3).zDWsfFRp(), str, true)) {
                obj = obj3;
                break;
            }
        }
        W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
        return (w7Cnq5 == null || (strZDWsfFRp = w7Cnq5.zDWsfFRp()) == null) ? "IN" : strZDWsfFRp;
    }

    public final String eszJ2B0a(TelephonyManager telephonyManager, int i10) {
        String upperCase;
        String string;
        if (i10 == 1) {
            try {
                if (Build.VERSION.SDK_INT >= 30) {
                    String networkCountryIso = telephonyManager.getNetworkCountryIso(i10);
                    Intrinsics.checkNotNullExpressionValue(networkCountryIso, "getNetworkCountryIso(...)");
                    String upperCase2 = StringsKt.trim((CharSequence) networkCountryIso).toString().toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                    return upperCase2;
                }
            } catch (IllegalArgumentException unused) {
            }
            return "";
        }
        if (Build.VERSION.SDK_INT >= 30) {
            String networkCountryIso2 = telephonyManager.getNetworkCountryIso(0);
            Intrinsics.checkNotNullExpressionValue(networkCountryIso2, "getNetworkCountryIso(...)");
            String upperCase3 = StringsKt.trim((CharSequence) networkCountryIso2).toString().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase3, "toUpperCase(...)");
            return upperCase3;
        }
        String networkCountryIso3 = telephonyManager.getNetworkCountryIso();
        if (networkCountryIso3 == null || (string = StringsKt.trim((CharSequence) networkCountryIso3).toString()) == null) {
            upperCase = null;
        } else {
            upperCase = string.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        }
        return upperCase == null ? "" : upperCase;
    }
}
