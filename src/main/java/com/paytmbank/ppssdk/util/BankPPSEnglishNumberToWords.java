package com.paytmbank.ppssdk.util;

import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0002R\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/paytmbank/ppssdk/util/BankPPSEnglishNumberToWords;", "", "<init>", "()V", "units", "", "", "[Ljava/lang/String;", "tens", "convert", "amountString", "n", "", "convertAfterDecimalValue", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankPPSEnglishNumberToWords {
    public static final BankPPSEnglishNumberToWords INSTANCE = new BankPPSEnglishNumberToWords();
    private static final String[] units = {"", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"};
    private static final String[] tens = {"", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"};
    public static final int $stable = 8;

    private BankPPSEnglishNumberToWords() {
    }

    private final String convertAfterDecimalValue(long n10) {
        if (n10 < 0) {
            return "Minus " + convert(-n10);
        }
        if (n10 < 20) {
            return units[(int) n10];
        }
        if (n10 >= 100) {
            long j10 = 100;
            return units[(int) (n10 / j10)] + " Hundred" + convert(n10 % j10);
        }
        long j11 = 10;
        String str = tens[(int) (n10 / j11)];
        long j12 = n10 % j11;
        return str + (j12 != 0 ? " " : "") + units[(int) j12];
    }

    public final String convert(String amountString) {
        String strConvertToTwoPlaces;
        String string;
        String strConvertAfterDecimalValue;
        StringBuilder sb2;
        if (amountString != null && amountString.length() > 0 && (strConvertToTwoPlaces = BankMTPpsUtils.convertToTwoPlaces(BankMTPpsUtils.INSTANCE.getCleanString(amountString))) != null) {
            if (StringsKt.indexOf$default((CharSequence) strConvertToTwoPlaces, ".", 0, false, 6, (Object) null) != -1) {
                String strSubstring = strConvertToTwoPlaces.substring(0, StringsKt.indexOf$default((CharSequence) strConvertToTwoPlaces, ".", 0, false, 6, (Object) null));
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String strSubstring2 = strConvertToTwoPlaces.substring(StringsKt.indexOf$default((CharSequence) strConvertToTwoPlaces, ".", 0, false, 6, (Object) null));
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                String strConvert = (strSubstring == null || strSubstring.length() == 0) ? "" : INSTANCE.convert(Long.parseLong(strSubstring));
                if (StringsKt.equals(".", strSubstring2, true) || strSubstring2 == null || strSubstring2.length() == 0) {
                    strConvertAfterDecimalValue = "";
                } else {
                    String strSubstring3 = strSubstring2.substring(StringsKt.indexOf$default((CharSequence) strSubstring2, ".", 0, false, 6, (Object) null) + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                    if (strSubstring3.length() == 1) {
                        strSubstring3 = strSubstring3 + "0";
                    }
                    strConvertAfterDecimalValue = INSTANCE.convertAfterDecimalValue(Long.parseLong(strSubstring3));
                    if (strConvertAfterDecimalValue != null && strConvertAfterDecimalValue.length() != 0) {
                        strConvertAfterDecimalValue = "and " + strConvertAfterDecimalValue + " Paise";
                    }
                }
                if (strConvertAfterDecimalValue.length() != 0) {
                    if (StringsKt.contains$default((CharSequence) strConvert, (CharSequence) "Thousand", false, 2, (Object) null)) {
                        sb2 = new StringBuilder();
                    } else {
                        sb2 = new StringBuilder();
                        sb2.append(strConvert);
                        strConvert = " ";
                    }
                    sb2.append(strConvert);
                    sb2.append(strConvertAfterDecimalValue);
                    strConvert = sb2.toString();
                }
                int length = strConvert.length() - 1;
                int i10 = 0;
                boolean z10 = false;
                while (i10 <= length) {
                    boolean z11 = Intrinsics.compare((int) strConvert.charAt(!z10 ? i10 : length), 32) <= 0;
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
                string = strConvert.subSequence(i10, length + 1).toString();
            } else {
                String strConvert2 = INSTANCE.convert(Long.parseLong(strConvertToTwoPlaces));
                int length2 = strConvert2.length() - 1;
                int i11 = 0;
                boolean z12 = false;
                while (i11 <= length2) {
                    boolean z13 = Intrinsics.compare((int) strConvert2.charAt(!z12 ? i11 : length2), 32) <= 0;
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
                string = strConvert2.subSequence(i11, length2 + 1).toString();
            }
            if (string != null) {
                return string;
            }
        }
        return "";
    }

    private final String convert(long n10) {
        if (n10 < 0) {
            return "Minus " + convert(-n10);
        }
        if (n10 < 20) {
            return units[(int) n10];
        }
        if (n10 < 100) {
            long j10 = 10;
            String str = tens[(int) (n10 / j10)];
            long j11 = n10 % j10;
            return str + (j11 == 0 ? "" : " ") + units[(int) j11];
        }
        if (n10 < 1000) {
            long j12 = 100;
            String str2 = units[(int) (n10 / j12)];
            long j13 = n10 % j12;
            return str2 + " Hundred" + (j13 == 0 ? "" : " ") + convert(j13);
        }
        if (n10 < 100000) {
            long j14 = 1000;
            return convert(n10 / j14) + " Thousand" + (n10 % ((long) ModuleDescriptor.MODULE_VERSION) == 0 ? "" : " ") + convert(n10 % j14);
        }
        if (n10 < 10000000) {
            long j15 = 100000;
            String strConvert = convert(n10 / j15);
            long j16 = n10 % j15;
            return strConvert + " Lakh" + (j16 == 0 ? "" : " ") + convert(j16);
        }
        long j17 = 10000000;
        return convert(n10 / j17) + " Crore" + convert(n10 % j17);
    }
}
