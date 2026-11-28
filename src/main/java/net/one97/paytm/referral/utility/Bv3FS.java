package net.one97.paytm.referral.utility;

import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.net.URL;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class Bv3FS {
    public static final Bv3FS eszJ2B0a = new Bv3FS();

    public static final boolean aXYSYCVY(String str, String str2) {
        String host;
        if (str == null || StringsKt.isBlank(str)) {
            return false;
        }
        Bv3FS bv3FS = eszJ2B0a;
        Set setELbhX59K = bv3FS.eLbhX59K(str2);
        try {
            URL url = new URL(str);
            String protocol = url.getProtocol();
            Intrinsics.checkNotNullExpressionValue(protocol, "getProtocol(...)");
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = protocol.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if ((!Intrinsics.areEqual(lowerCase, "https") && (!Intrinsics.areEqual(lowerCase, "http") || !bv3FS.eszJ2B0a(url.getHost()))) || (host = url.getHost()) == null) {
                return false;
            }
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase2 = host.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (lowerCase2 == null) {
                return false;
            }
            Set<String> set = setELbhX59K;
            if ((set instanceof Collection) && set.isEmpty()) {
                return false;
            }
            for (String str3 : set) {
                if (!Intrinsics.areEqual(lowerCase2, str3)) {
                    if (StringsKt.endsWith$default(lowerCase2, "." + str3, false, 2, (Object) null)) {
                    }
                }
                return true;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public final Set eLbhX59K(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return SetsKt.emptySet();
        }
        try {
            JSONArray jSONArray = new JSONArray(StringsKt.trim((CharSequence) str).toString());
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                String strOptString = jSONArray.optString(i10, "");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String string = StringsKt.trim((CharSequence) strOptString).toString();
                if (string.length() > 0) {
                    Locale ROOT = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                    String lowerCase = string.toLowerCase(ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    linkedHashSet.add(lowerCase);
                }
            }
            return linkedHashSet;
        } catch (Exception unused) {
            return SetsKt.emptySet();
        }
    }

    public final boolean eszJ2B0a(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return false;
        }
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = str.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return Intrinsics.areEqual(lowerCase, "localhost") || Intrinsics.areEqual(lowerCase, CJRWalletConstants.WALLET_IP_ADDRESS_VALUE) || Intrinsics.areEqual(lowerCase, "[::1]");
    }
}
