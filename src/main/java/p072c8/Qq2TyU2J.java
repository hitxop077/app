package p072c8;

import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class Qq2TyU2J {
    /* JADX WARN: Code duplicated, block: B:143:0x017f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x017c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x017a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:0x0178 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:0x0181 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a7 A[Catch: Exception -> 0x01df, TryCatch #0 {Exception -> 0x01df, blocks: (B:36:0x008f, B:39:0x0098, B:92:0x019d, B:97:0x01ab, B:104:0x01be, B:107:0x01c4, B:108:0x01c7, B:42:0x00a7, B:45:0x00b4, B:48:0x00bc, B:50:0x00c7, B:53:0x00e2, B:55:0x00ec, B:57:0x0105, B:63:0x0115, B:65:0x011f, B:67:0x0129, B:69:0x0133, B:74:0x015b, B:79:0x0169, B:86:0x017c, B:89:0x0182, B:90:0x0185, B:70:0x014b, B:72:0x0151, B:60:0x010e), top: B:129:0x008f }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00c7 A[Catch: Exception -> 0x01df, TryCatch #0 {Exception -> 0x01df, blocks: (B:36:0x008f, B:39:0x0098, B:92:0x019d, B:97:0x01ab, B:104:0x01be, B:107:0x01c4, B:108:0x01c7, B:42:0x00a7, B:45:0x00b4, B:48:0x00bc, B:50:0x00c7, B:53:0x00e2, B:55:0x00ec, B:57:0x0105, B:63:0x0115, B:65:0x011f, B:67:0x0129, B:69:0x0133, B:74:0x015b, B:79:0x0169, B:86:0x017c, B:89:0x0182, B:90:0x0185, B:70:0x014b, B:72:0x0151, B:60:0x010e), top: B:129:0x008f }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00de  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ec A[Catch: Exception -> 0x01df, TryCatch #0 {Exception -> 0x01df, blocks: (B:36:0x008f, B:39:0x0098, B:92:0x019d, B:97:0x01ab, B:104:0x01be, B:107:0x01c4, B:108:0x01c7, B:42:0x00a7, B:45:0x00b4, B:48:0x00bc, B:50:0x00c7, B:53:0x00e2, B:55:0x00ec, B:57:0x0105, B:63:0x0115, B:65:0x011f, B:67:0x0129, B:69:0x0133, B:74:0x015b, B:79:0x0169, B:86:0x017c, B:89:0x0182, B:90:0x0185, B:70:0x014b, B:72:0x0151, B:60:0x010e), top: B:129:0x008f }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0102  */
    /* JADX WARN: Code duplicated, block: B:60:0x010e A[Catch: Exception -> 0x01df, TryCatch #0 {Exception -> 0x01df, blocks: (B:36:0x008f, B:39:0x0098, B:92:0x019d, B:97:0x01ab, B:104:0x01be, B:107:0x01c4, B:108:0x01c7, B:42:0x00a7, B:45:0x00b4, B:48:0x00bc, B:50:0x00c7, B:53:0x00e2, B:55:0x00ec, B:57:0x0105, B:63:0x0115, B:65:0x011f, B:67:0x0129, B:69:0x0133, B:74:0x015b, B:79:0x0169, B:86:0x017c, B:89:0x0182, B:90:0x0185, B:70:0x014b, B:72:0x0151, B:60:0x010e), top: B:129:0x008f }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0114  */
    /* JADX WARN: Code duplicated, block: B:65:0x011f A[Catch: Exception -> 0x01df, TryCatch #0 {Exception -> 0x01df, blocks: (B:36:0x008f, B:39:0x0098, B:92:0x019d, B:97:0x01ab, B:104:0x01be, B:107:0x01c4, B:108:0x01c7, B:42:0x00a7, B:45:0x00b4, B:48:0x00bc, B:50:0x00c7, B:53:0x00e2, B:55:0x00ec, B:57:0x0105, B:63:0x0115, B:65:0x011f, B:67:0x0129, B:69:0x0133, B:74:0x015b, B:79:0x0169, B:86:0x017c, B:89:0x0182, B:90:0x0185, B:70:0x014b, B:72:0x0151, B:60:0x010e), top: B:129:0x008f }] */
    /* JADX WARN: Code duplicated, block: B:70:0x014b A[Catch: Exception -> 0x01df, TryCatch #0 {Exception -> 0x01df, blocks: (B:36:0x008f, B:39:0x0098, B:92:0x019d, B:97:0x01ab, B:104:0x01be, B:107:0x01c4, B:108:0x01c7, B:42:0x00a7, B:45:0x00b4, B:48:0x00bc, B:50:0x00c7, B:53:0x00e2, B:55:0x00ec, B:57:0x0105, B:63:0x0115, B:65:0x011f, B:67:0x0129, B:69:0x0133, B:74:0x015b, B:79:0x0169, B:86:0x017c, B:89:0x0182, B:90:0x0185, B:70:0x014b, B:72:0x0151, B:60:0x010e), top: B:129:0x008f }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0151 A[Catch: Exception -> 0x01df, TryCatch #0 {Exception -> 0x01df, blocks: (B:36:0x008f, B:39:0x0098, B:92:0x019d, B:97:0x01ab, B:104:0x01be, B:107:0x01c4, B:108:0x01c7, B:42:0x00a7, B:45:0x00b4, B:48:0x00bc, B:50:0x00c7, B:53:0x00e2, B:55:0x00ec, B:57:0x0105, B:63:0x0115, B:65:0x011f, B:67:0x0129, B:69:0x0133, B:74:0x015b, B:79:0x0169, B:86:0x017c, B:89:0x0182, B:90:0x0185, B:70:0x014b, B:72:0x0151, B:60:0x010e), top: B:129:0x008f }] */
    /* JADX WARN: Code duplicated, block: B:73:0x015a  */
    /* JADX WARN: Code duplicated, block: B:76:0x0164 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x0166  */
    /* JADX WARN: Code duplicated, block: B:78:0x0168  */
    /* JADX WARN: Code duplicated, block: B:81:0x0173  */
    /* JADX WARN: Code duplicated, block: B:82:0x0175  */
    /* JADX WARN: Code duplicated, block: B:89:0x0182 A[Catch: Exception -> 0x01df, TryCatch #0 {Exception -> 0x01df, blocks: (B:36:0x008f, B:39:0x0098, B:92:0x019d, B:97:0x01ab, B:104:0x01be, B:107:0x01c4, B:108:0x01c7, B:42:0x00a7, B:45:0x00b4, B:48:0x00bc, B:50:0x00c7, B:53:0x00e2, B:55:0x00ec, B:57:0x0105, B:63:0x0115, B:65:0x011f, B:67:0x0129, B:69:0x0133, B:74:0x015b, B:79:0x0169, B:86:0x017c, B:89:0x0182, B:90:0x0185, B:70:0x014b, B:72:0x0151, B:60:0x010e), top: B:129:0x008f }] */
    /* JADX WARN: Instruction removed from duplicated block: B:50:0x00c7, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:55:0x00ec, please report this as an issue */
    public final String aXYSYCVY(String str) {
        List listEmptyList;
        String str2;
        int i10;
        String str3;
        String str4;
        int i11;
        int i12;
        String str5;
        int i13;
        String str6;
        String strZDWsfFRp;
        int length;
        int i14;
        boolean z10;
        int i15;
        boolean z11;
        String strValueOf = "";
        if (str == null || str.length() == 0) {
            return "";
        }
        int length2 = str.length() - 1;
        int i16 = 0;
        boolean z12 = false;
        while (i16 <= length2) {
            boolean z13 = Intrinsics.compare((int) str.charAt(!z12 ? i16 : length2), 32) <= 0;
            if (z12) {
                if (!z13) {
                    break;
                }
                length2--;
            } else if (z13) {
                i16++;
            } else {
                z12 = true;
            }
        }
        String string = str.subSequence(i16, length2 + 1).toString();
        List<String> listSplit = new Regex("\\s+").split(string, 0);
        if (!listSplit.isEmpty()) {
            ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    listEmptyList = CollectionsKt.emptyList();
                    break;
                }
                if (listIterator.previous().length() != 0) {
                    listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                    break;
                }
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
            break;
        }
        String[] strArr = (String[]) listEmptyList.toArray(new String[0]);
        int length3 = strArr.length;
        if (length3 == 1) {
            try {
                if (strArr[0].length() != 0) {
                    strValueOf = String.valueOf(strArr[0].charAt(0));
                } else if (length3 >= 2) {
                    str2 = strArr[0];
                    i10 = length3 - 1;
                    str3 = strArr[i10];
                    if (str2.length() != 0 && str3.length() != 0) {
                        if (Character.isLetter(str2.charAt(0))) {
                            str4 = "" + str2.charAt(0);
                            i12 = 0;
                            i11 = -1;
                        } else {
                            str4 = "";
                            i11 = -1;
                            i12 = -1;
                        }
                        str5 = str4;
                        if (Character.isLetter(str3.charAt(0))) {
                            strValueOf = str4 + str3.charAt(0);
                            str6 = strValueOf;
                            i13 = i10;
                        } else {
                            i13 = i11;
                            str6 = "";
                            strValueOf = str4;
                        }
                        if (str5.length() != 0) {
                            if (str6.length() == 0) {
                            }
                        }
                        strZDWsfFRp = zDWsfFRp(strArr, str5, str6, i12, i13);
                        if (strZDWsfFRp.length() == 0) {
                            strValueOf = strZDWsfFRp;
                        } else if (!Character.isDigit(str2.charAt(0)) && Character.isDigit(str3.charAt(0))) {
                            char cCharAt = str2.charAt(0);
                            char cCharAt2 = str3.charAt(0);
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(cCharAt);
                            sb2.append(cCharAt2);
                            strValueOf = sb2.toString();
                        } else if (strValueOf.length() == 0) {
                            strValueOf = String.valueOf(str2.charAt(0));
                        }
                        length = strValueOf.length() - 1;
                        i14 = 0;
                        z10 = false;
                        while (i14 <= length) {
                            if (z10) {
                                i15 = length;
                            } else {
                                i15 = i14;
                            }
                            if (Intrinsics.compare((int) strValueOf.charAt(i15), 32) <= 0) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (z10) {
                                if (!z11) {
                                    break;
                                }
                                length--;
                            } else if (z11) {
                                i14++;
                            } else {
                                z10 = true;
                            }
                        }
                        String string2 = strValueOf.subSequence(i14, length + 1).toString();
                        Locale locale = Locale.getDefault();
                        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                        String upperCase = string2.toUpperCase(locale);
                        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                        return upperCase;
                    }
                }
            } catch (Exception unused) {
                String strValueOf2 = String.valueOf(string.charAt(0));
                int length4 = strValueOf2.length() - 1;
                int i17 = 0;
                boolean z14 = false;
                while (i17 <= length4) {
                    boolean z15 = Intrinsics.compare((int) strValueOf2.charAt(!z14 ? i17 : length4), 32) <= 0;
                    if (z14) {
                        if (!z15) {
                            break;
                        }
                        length4--;
                    } else if (z15) {
                        i17++;
                    } else {
                        z14 = true;
                    }
                }
                String string3 = strValueOf2.subSequence(i17, length4 + 1).toString();
                Locale locale2 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
                String upperCase2 = string3.toUpperCase(locale2);
                Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                return upperCase2;
            }
        } else if (length3 >= 2) {
            str2 = strArr[0];
            i10 = length3 - 1;
            str3 = strArr[i10];
            if (str2.length() != 0) {
                if (Character.isLetter(str2.charAt(0))) {
                    str4 = "" + str2.charAt(0);
                    i12 = 0;
                    i11 = -1;
                } else {
                    str4 = "";
                    i11 = -1;
                    i12 = -1;
                }
                str5 = str4;
                if (Character.isLetter(str3.charAt(0))) {
                    strValueOf = str4 + str3.charAt(0);
                    str6 = strValueOf;
                    i13 = i10;
                } else {
                    i13 = i11;
                    str6 = "";
                    strValueOf = str4;
                }
                if (str5.length() != 0) {
                    if (str6.length() == 0) {
                    }
                }
                strZDWsfFRp = zDWsfFRp(strArr, str5, str6, i12, i13);
                if (strZDWsfFRp.length() == 0) {
                    strValueOf = strZDWsfFRp;
                } else if (!Character.isDigit(str2.charAt(0))) {
                    if (strValueOf.length() == 0) {
                        strValueOf = String.valueOf(str2.charAt(0));
                    }
                } else if (strValueOf.length() == 0) {
                    strValueOf = String.valueOf(str2.charAt(0));
                }
                length = strValueOf.length() - 1;
                i14 = 0;
                z10 = false;
                while (i14 <= length) {
                    if (z10) {
                        i15 = i14;
                    } else {
                        i15 = length;
                    }
                    if (Intrinsics.compare((int) strValueOf.charAt(i15), 32) <= 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z10) {
                        if (z11) {
                            z10 = true;
                        } else {
                            i14++;
                        }
                    } else {
                        if (!z11) {
                            break;
                            break;
                        }
                        length--;
                    }
                }
                String string4 = strValueOf.subSequence(i14, length + 1).toString();
                Locale locale3 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale3, "getDefault(...)");
                String upperCase3 = string4.toUpperCase(locale3);
                Intrinsics.checkNotNullExpressionValue(upperCase3, "toUpperCase(...)");
                return upperCase3;
            }
        }
        int length5 = strValueOf.length() - 1;
        int i18 = 0;
        boolean z16 = false;
        while (i18 <= length5) {
            boolean z17 = Intrinsics.compare((int) strValueOf.charAt(!z16 ? i18 : length5), 32) <= 0;
            if (z16) {
                if (!z17) {
                    break;
                }
                length5--;
            } else if (z17) {
                i18++;
            } else {
                z16 = true;
            }
        }
        String string5 = strValueOf.subSequence(i18, length5 + 1).toString();
        Locale locale4 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale4, "getDefault(...)");
        String upperCase4 = string5.toUpperCase(locale4);
        Intrinsics.checkNotNullExpressionValue(upperCase4, "toUpperCase(...)");
        return upperCase4;
    }

    public final String eLbhX59K(String timestamp, String amount, Context context) {
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getResources().getString(CWlPQz9u.bank_contact_send_amount_formatted_text, amount, eszJ2B0a((long) Double.parseDouble(timestamp)));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final String eszJ2B0a(long j10) {
        try {
            String str = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(new Date(j10 < 1000000000000L ? ((long) 1000) * j10 : j10));
            Intrinsics.checkNotNull(str);
            return str;
        } catch (Exception e10) {
            e10.printStackTrace();
            return String.valueOf(j10);
        }
    }

    public final String zDWsfFRp(String[] nameArray, String start, String end, int i10, int i11) {
        Intrinsics.checkNotNullParameter(nameArray, "nameArray");
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        int length = nameArray.length;
        for (int i12 = 0; i12 < length; i12++) {
            if (Character.isLetter(nameArray[i12].charAt(0)) && (((i10 == -1 && i11 == -1) || i10 != i11) && i11 != i12 && start.length() == 0)) {
                start = String.valueOf(nameArray[i12].charAt(0));
                i10 = i12;
            }
            int i13 = (length - i12) - 1;
            if (Character.isLetter(nameArray[i13].charAt(0)) && (((i10 == -1 && i11 == -1) || i10 != i11) && i10 != i13 && end.length() == 0)) {
                end = String.valueOf(nameArray[i13].charAt(0));
                i11 = i13;
            }
            if (start.length() != 0 && end.length() != 0) {
                return start + end;
            }
        }
        if (start.length() == 0) {
            return end.length() == 0 ? "" : end;
        }
        return start;
    }
}
