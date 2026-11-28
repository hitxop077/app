package p771zf;

import Af.MY3jR;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class LNd998w {
    public static final String aXYSYCVY(String txnId, MY3jR source, String status, String str, String str2) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(status, "status");
        String string3 = StringsKt.trim((CharSequence) txnId).toString();
        String upperCase = StringsKt.trim((CharSequence) status).toString().toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        String str3 = null;
        if (str == null || (string = StringsKt.trim((CharSequence) str).toString()) == null || string.length() == 0) {
            string = null;
        }
        if (str2 != null && (string2 = StringsKt.trim((CharSequence) str2).toString()) != null && string2.length() != 0) {
            str3 = string2;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(string3);
        sb2.append('|');
        sb2.append(source.name());
        sb2.append('|');
        sb2.append(upperCase);
        sb2.append('|');
        if (string == null) {
            string = "_";
        }
        sb2.append(string);
        sb2.append('|');
        if (str3 == null) {
            str3 = "_";
        }
        sb2.append(str3);
        return sb2.toString();
    }

    public static final int eLbhX59K(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        String upperCase = StringsKt.trim((CharSequence) status).toString().toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        int iHashCode = upperCase.hashCode();
        if (iHashCode == -1149187101) {
            return !upperCase.equals("SUCCESS") ? 1 : 4;
        }
        if (iHashCode != -368591510) {
            return (iHashCode == 2012637000 && upperCase.equals("DEEMED")) ? 2 : 1;
        }
        return !upperCase.equals("FAILURE") ? 1 : 3;
    }

    public static final boolean eszJ2B0a(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        String upperCase = StringsKt.trim((CharSequence) status).toString().toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return Intrinsics.areEqual(upperCase, "SUCCESS") || Intrinsics.areEqual(upperCase, "FAILURE") || Intrinsics.areEqual(upperCase, "DEEMED");
    }
}
