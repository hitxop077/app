package net.one97.paytm.passbook.uthdetails;

import Hg.CtaMap;
import java.util.HashMap;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class O5Z56VT6 {
    public static final O5Z56VT6 eszJ2B0a = new O5Z56VT6();

    public final boolean eszJ2B0a(CtaMap ctaMap) {
        HashMap<String, String> value;
        if (ctaMap == null || (value = ctaMap.getValue()) == null) {
            return false;
        }
        if (!StringsKt.equals(ctaMap.getValueType(), "LINK", true)) {
            return true;
        }
        String str = value.get("deeplink");
        return !(str == null || StringsKt.isBlank(str));
    }
}
