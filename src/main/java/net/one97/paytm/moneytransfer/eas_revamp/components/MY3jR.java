package net.one97.paytm.moneytransfer.eas_revamp.components;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class MY3jR {
    public static final String aXYSYCVY(boolean z10, boolean z11) {
        if (z11) {
            return SDKConstants.PG_GA_EVENT_DISABLED;
        }
        return z10 ? "Selected" : "Not selected";
    }

    public static final String eLbhX59K(String keySymbol) {
        Intrinsics.checkNotNullParameter(keySymbol, "keySymbol");
        int iHashCode = keySymbol.hashCode();
        if (iHashCode != 43) {
            if (iHashCode != 46) {
                if (iHashCode == 1353507967 && keySymbol.equals("backspace")) {
                    return "Delete";
                }
            } else if (keySymbol.equals(".")) {
                return "Decimal";
            }
        } else if (keySymbol.equals(ku.XbU7b.ANY_NON_NULL_MARKER)) {
            return "Plus";
        }
        return keySymbol;
    }

    public static final String eszJ2B0a(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return StringsKt.isBlank(value) ? "0" : value;
    }
}
