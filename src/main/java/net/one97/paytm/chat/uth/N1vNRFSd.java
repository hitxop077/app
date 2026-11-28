package net.one97.paytm.chat.uth;

import com.google.android.gms.internal.measurement.JQAVH;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.stream.Collectors;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class N1vNRFSd {
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();

    public final String aXYSYCVY(String amount) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        if (StringsKt.isBlank(amount)) {
            return amount;
        }
        String plainString = JQAVH.eszJ2B0a(new BigDecimal(StringsKt.replace$default(amount, ",", "", false, 4, (Object) null))).toPlainString();
        Intrinsics.checkNotNullExpressionValue(plainString, "toPlainString(...)");
        return plainString;
    }

    public final String eszJ2B0a(String amount) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        if (StringsKt.isBlank(amount)) {
            return null;
        }
        String strAXYSYCVY = aXYSYCVY(amount);
        ArrayList arrayList = new ArrayList();
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) strAXYSYCVY, ".", 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            iIndexOf$default = strAXYSYCVY.length();
        } else {
            int length = strAXYSYCVY.length() - 1;
            int i10 = iIndexOf$default + 1;
            if (i10 <= length) {
                while (true) {
                    arrayList.add(String.valueOf(strAXYSYCVY.charAt(length)));
                    if (length == i10) {
                        break;
                    }
                    length--;
                }
            }
            arrayList.add(".");
        }
        int i11 = iIndexOf$default - 1;
        int i12 = 0;
        while (i11 >= 0) {
            if (i12 > 2 && i12 % 2 == 1) {
                arrayList.add(",");
            }
            arrayList.add(String.valueOf(strAXYSYCVY.charAt(i11)));
            i11--;
            i12++;
        }
        Collections.reverse(arrayList);
        return (String) arrayList.stream().collect(Collectors.joining(""));
    }
}
