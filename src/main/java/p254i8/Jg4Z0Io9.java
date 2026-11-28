package p254i8;

import com.paytmbank.commontools.securesharedprefs.BankSharedPrefUtil;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class Jg4Z0Io9 {
    public static void eszJ2B0a(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        BankSharedPrefUtil bankSharedPrefUtil = BankSharedPrefUtil.INSTANCE;
        if (str == null) {
            str = "";
        }
        bankSharedPrefUtil.putStringInPref(key, str);
    }
}
