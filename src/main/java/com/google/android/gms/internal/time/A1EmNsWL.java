package com.google.android.gms.internal.time;

import java.io.IOException;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Formattable;
import java.util.Formatter;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class A1EmNsWL {
    public static final Locale eszJ2B0a = Locale.ROOT;

    public static void aXYSYCVY(StringBuilder sb2, Number number, S9Hj6Bxi s9Hj6Bxi) {
        boolean zQLLw0g = s9Hj6Bxi.qLLw0g();
        long jLongValue = number.longValue();
        if (number instanceof Long) {
            osx7Pl0E(sb2, jLongValue, zQLLw0g);
            return;
        }
        if (number instanceof Integer) {
            osx7Pl0E(sb2, jLongValue & 4294967295L, zQLLw0g);
            return;
        }
        if (number instanceof Byte) {
            osx7Pl0E(sb2, jLongValue & 255, zQLLw0g);
            return;
        }
        if (number instanceof Short) {
            osx7Pl0E(sb2, jLongValue & 65535, zQLLw0g);
        } else {
            if (!(number instanceof BigInteger)) {
                throw new IllegalStateException("unsupported number type: ".concat(String.valueOf(number.getClass())));
            }
            String string = ((BigInteger) number).toString(16);
            if (zQLLw0g) {
                string = string.toUpperCase(eszJ2B0a);
            }
            sb2.append(string);
        }
    }

    public static void eLbhX59K(Formattable formattable, StringBuilder sb2, S9Hj6Bxi s9Hj6Bxi) {
        int iEszJ2B0a = s9Hj6Bxi.eszJ2B0a();
        int i10 = iEszJ2B0a & 162;
        if (i10 != 0) {
            i10 = ((iEszJ2B0a & 32) != 0 ? 1 : 0) | ((iEszJ2B0a & 128) != 0 ? 2 : 0) | ((iEszJ2B0a & 2) != 0 ? 4 : 0);
        }
        int length = sb2.length();
        Formatter formatter = new Formatter(sb2, eszJ2B0a);
        try {
            formattable.formatTo(formatter, i10, s9Hj6Bxi.eLbhX59K(), s9Hj6Bxi.aXYSYCVY());
        } catch (RuntimeException e10) {
            sb2.setLength(length);
            try {
                formatter.out().append(ivfTYNl(formattable, e10));
            } catch (IOException unused) {
            }
        }
    }

    public static String eszJ2B0a(Object obj) {
        if (obj == null) {
            return p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
        }
        try {
            if (!obj.getClass().isArray()) {
                String string = obj.toString();
                return string != null ? string : zDWsfFRp(obj, "toString() returned null");
            }
            if (obj instanceof int[]) {
                return Arrays.toString((int[]) obj);
            }
            if (obj instanceof long[]) {
                return Arrays.toString((long[]) obj);
            }
            if (obj instanceof byte[]) {
                return Arrays.toString((byte[]) obj);
            }
            if (obj instanceof char[]) {
                return Arrays.toString((char[]) obj);
            }
            if (obj instanceof short[]) {
                return Arrays.toString((short[]) obj);
            }
            if (obj instanceof float[]) {
                return Arrays.toString((float[]) obj);
            }
            if (obj instanceof double[]) {
                return Arrays.toString((double[]) obj);
            }
            return obj instanceof boolean[] ? Arrays.toString((boolean[]) obj) : Arrays.toString((Object[]) obj);
        } catch (RuntimeException e10) {
            return ivfTYNl(obj, e10);
        }
    }

    public static String ivfTYNl(Object obj, RuntimeException runtimeException) {
        String simpleName;
        try {
            simpleName = runtimeException.toString();
        } catch (RuntimeException e10) {
            simpleName = e10.getClass().getSimpleName();
        }
        return zDWsfFRp(obj, simpleName);
    }

    public static void osx7Pl0E(StringBuilder sb2, long j10, boolean z10) {
        if (j10 == 0) {
            sb2.append("0");
            return;
        }
        String str = true != z10 ? "0123456789abcdef" : "0123456789ABCDEF";
        for (int iNumberOfLeadingZeros = (63 - Long.numberOfLeadingZeros(j10)) & (-4); iNumberOfLeadingZeros >= 0; iNumberOfLeadingZeros -= 4) {
            sb2.append(str.charAt((int) ((j10 >>> iNumberOfLeadingZeros) & 15)));
        }
    }

    public static String zDWsfFRp(Object obj, String str) {
        return "{" + obj.getClass().getName() + "@" + System.identityHashCode(obj) + ": " + str + "}";
    }
}
