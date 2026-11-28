package com.paytmbank.walletnew;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class XFqk1 {
    public static final XFqk1 eszJ2B0a = new XFqk1();

    public final String aXYSYCVY(String str, int i10) {
        return StringsKt.replace$default(str, String.valueOf(i10), new String[]{"Zero", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine"}[i10] + " ", false, 4, (Object) null);
    }

    public final String eszJ2B0a(String description) {
        Intrinsics.checkNotNullParameter(description, "description");
        String strAXYSYCVY = description;
        for (int i10 = 0; i10 < description.length(); i10++) {
            char cCharAt = description.charAt(i10);
            if (Character.isDigit(cCharAt)) {
                strAXYSYCVY = eszJ2B0a.aXYSYCVY(strAXYSYCVY, Integer.parseInt(String.valueOf(cCharAt)));
            }
        }
        return strAXYSYCVY;
    }
}
