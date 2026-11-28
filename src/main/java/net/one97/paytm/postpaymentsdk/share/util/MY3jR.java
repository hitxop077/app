package net.one97.paytm.postpaymentsdk.share.util;

import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.postpaymentsdk.util.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static final String[] aXYSYCVY = {"", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"};
    public static final String[] eLbhX59K = {"", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"};
    public static final int zDWsfFRp = 8;

    public final String aXYSYCVY(String str) {
        String strCeTXybVl;
        String string;
        String strELbhX59K;
        if (str != null && str.length() > 0 && (strCeTXybVl = O5Z56VT6.ceTXybVl(O5Z56VT6.eszJ2B0a.yRhi0ouT(str))) != null) {
            if (StringsKt.indexOf$default((CharSequence) strCeTXybVl, ".", 0, false, 6, (Object) null) != -1) {
                String strSubstring = strCeTXybVl.substring(0, StringsKt.indexOf$default((CharSequence) strCeTXybVl, ".", 0, false, 6, (Object) null));
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String strSubstring2 = strCeTXybVl.substring(StringsKt.indexOf$default((CharSequence) strCeTXybVl, ".", 0, false, 6, (Object) null));
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                String strEszJ2B0a = (strSubstring == null || strSubstring.length() == 0) ? "" : eszJ2B0a.eszJ2B0a(Long.parseLong(strSubstring));
                if (StringsKt.equals(".", strSubstring2, true) || strSubstring2 == null || strSubstring2.length() == 0) {
                    strELbhX59K = "";
                } else {
                    String strSubstring3 = strSubstring2.substring(StringsKt.indexOf$default((CharSequence) strSubstring2, ".", 0, false, 6, (Object) null) + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                    if (strSubstring3.length() == 1) {
                        strSubstring3 = strSubstring3 + "0";
                    }
                    strELbhX59K = eszJ2B0a.eLbhX59K(Long.parseLong(strSubstring3));
                    if (strELbhX59K != null && strELbhX59K.length() != 0) {
                        strELbhX59K = "and " + strELbhX59K + " Paise";
                    }
                }
                if (strELbhX59K.length() != 0) {
                    strEszJ2B0a = StringsKt.trimEnd((CharSequence) strEszJ2B0a).toString() + " " + strELbhX59K;
                }
                int length = strEszJ2B0a.length() - 1;
                int i10 = 0;
                boolean z10 = false;
                while (i10 <= length) {
                    boolean z11 = Intrinsics.compare((int) strEszJ2B0a.charAt(!z10 ? i10 : length), 32) <= 0;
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
                string = strEszJ2B0a.subSequence(i10, length + 1).toString();
            } else {
                String strEszJ2B0a2 = eszJ2B0a.eszJ2B0a(Long.parseLong(strCeTXybVl));
                int length2 = strEszJ2B0a2.length() - 1;
                int i11 = 0;
                boolean z12 = false;
                while (i11 <= length2) {
                    boolean z13 = Intrinsics.compare((int) strEszJ2B0a2.charAt(!z12 ? i11 : length2), 32) <= 0;
                    if (z12) {
                        if (!z13) {
                            break;
                        }
                        length2--;
                    } else if (z13) {
                        i11++;
                    } else {
                        z12 = true;
                    }
                }
                string = strEszJ2B0a2.subSequence(i11, length2 + 1).toString();
            }
            if (string != null) {
                return string;
            }
        }
        return "";
    }

    public final String eLbhX59K(long j10) {
        if (j10 < 0) {
            return "Minus " + eszJ2B0a(-j10);
        }
        if (j10 < 20) {
            return aXYSYCVY[(int) j10];
        }
        if (j10 >= 100) {
            long j11 = 100;
            return aXYSYCVY[(int) (j10 / j11)] + " Hundred" + eszJ2B0a(j10 % j11);
        }
        long j12 = 10;
        String str = eLbhX59K[(int) (j10 / j12)];
        long j13 = j10 % j12;
        return str + (j13 != 0 ? " " : "") + aXYSYCVY[(int) j13];
    }

    public final String eszJ2B0a(long j10) {
        if (j10 < 0) {
            return "Minus " + eszJ2B0a(-j10);
        }
        if (j10 < 20) {
            return aXYSYCVY[(int) j10];
        }
        if (j10 < 100) {
            long j11 = 10;
            String str = eLbhX59K[(int) (j10 / j11)];
            long j12 = j10 % j11;
            return str + (j12 == 0 ? "" : " ") + aXYSYCVY[(int) j12];
        }
        if (j10 < 1000) {
            long j13 = 100;
            String str2 = aXYSYCVY[(int) (j10 / j13)];
            long j14 = j10 % j13;
            return str2 + " Hundred" + (j14 == 0 ? "" : " ") + eszJ2B0a(j14);
        }
        if (j10 < 100000) {
            long j15 = 1000;
            return eszJ2B0a(j10 / j15) + " Thousand" + (j10 % ((long) ModuleDescriptor.MODULE_VERSION) == 0 ? "" : " ") + eszJ2B0a(j10 % j15);
        }
        if (j10 >= 10000000) {
            long j16 = 10000000;
            return eszJ2B0a(j10 / j16) + " Crore" + eszJ2B0a(j10 % j16);
        }
        long j17 = 100000;
        String strEszJ2B0a = eszJ2B0a(j10 / j17);
        long j18 = j10 % j17;
        return strEszJ2B0a + " Lakh" + (j18 == 0 ? "" : " ") + eszJ2B0a(j18);
    }
}
