package p713xf;

import Ac.RFQ3AA8;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import p684wf.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class XbU7b {
    public static final String aXYSYCVY(long j10) {
        return eLbhX59K(j10, 500, 2, 10, 120000L);
    }

    public static final String eLbhX59K(long j10, int i10, int i11, int i12, long j11) {
        if (j10 > j11) {
            return j11 + ku.XbU7b.ANY_NON_NULL_MARKER;
        }
        long j12 = i10;
        long j13 = 0;
        while (j13 <= j11) {
            long j14 = (((long) i12) * j12) + j13;
            if (j10 <= Math.min(j14 - 1, j11)) {
                long j15 = j13 + (((long) ((int) ((j10 - j13) / j12))) * j12);
                return j15 + RFQ3AA8.GTM_CONSTANTS_SEPERATER + Math.min((j12 + j15) - 1, j11);
            }
            j12 *= (long) i11;
            j13 = j14;
        }
        return j11 + ku.XbU7b.ANY_NON_NULL_MARKER;
    }

    /* JADX WARN: Code duplicated, block: B:140:0x016f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x016c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x016a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x0171 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x0168 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a3 A[Catch: Exception -> 0x01c6, TryCatch #0 {Exception -> 0x01c6, blocks: (B:35:0x008c, B:37:0x0094, B:88:0x0189, B:93:0x0197, B:100:0x01aa, B:103:0x01b0, B:104:0x01b3, B:40:0x00a3, B:42:0x00ae, B:44:0x00b4, B:46:0x00bf, B:49:0x00d8, B:51:0x00e2, B:53:0x00f8, B:58:0x0105, B:60:0x010f, B:62:0x0119, B:64:0x0123, B:69:0x014b, B:74:0x0159, B:81:0x016c, B:84:0x0172, B:85:0x0175, B:65:0x013b, B:67:0x0141, B:56:0x00ff), top: B:125:0x008c }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00bf A[Catch: Exception -> 0x01c6, TryCatch #0 {Exception -> 0x01c6, blocks: (B:35:0x008c, B:37:0x0094, B:88:0x0189, B:93:0x0197, B:100:0x01aa, B:103:0x01b0, B:104:0x01b3, B:40:0x00a3, B:42:0x00ae, B:44:0x00b4, B:46:0x00bf, B:49:0x00d8, B:51:0x00e2, B:53:0x00f8, B:58:0x0105, B:60:0x010f, B:62:0x0119, B:64:0x0123, B:69:0x014b, B:74:0x0159, B:81:0x016c, B:84:0x0172, B:85:0x0175, B:65:0x013b, B:67:0x0141, B:56:0x00ff), top: B:125:0x008c }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e2 A[Catch: Exception -> 0x01c6, TryCatch #0 {Exception -> 0x01c6, blocks: (B:35:0x008c, B:37:0x0094, B:88:0x0189, B:93:0x0197, B:100:0x01aa, B:103:0x01b0, B:104:0x01b3, B:40:0x00a3, B:42:0x00ae, B:44:0x00b4, B:46:0x00bf, B:49:0x00d8, B:51:0x00e2, B:53:0x00f8, B:58:0x0105, B:60:0x010f, B:62:0x0119, B:64:0x0123, B:69:0x014b, B:74:0x0159, B:81:0x016c, B:84:0x0172, B:85:0x0175, B:65:0x013b, B:67:0x0141, B:56:0x00ff), top: B:125:0x008c }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:60:0x010f A[Catch: Exception -> 0x01c6, TryCatch #0 {Exception -> 0x01c6, blocks: (B:35:0x008c, B:37:0x0094, B:88:0x0189, B:93:0x0197, B:100:0x01aa, B:103:0x01b0, B:104:0x01b3, B:40:0x00a3, B:42:0x00ae, B:44:0x00b4, B:46:0x00bf, B:49:0x00d8, B:51:0x00e2, B:53:0x00f8, B:58:0x0105, B:60:0x010f, B:62:0x0119, B:64:0x0123, B:69:0x014b, B:74:0x0159, B:81:0x016c, B:84:0x0172, B:85:0x0175, B:65:0x013b, B:67:0x0141, B:56:0x00ff), top: B:125:0x008c }] */
    /* JADX WARN: Code duplicated, block: B:65:0x013b A[Catch: Exception -> 0x01c6, TryCatch #0 {Exception -> 0x01c6, blocks: (B:35:0x008c, B:37:0x0094, B:88:0x0189, B:93:0x0197, B:100:0x01aa, B:103:0x01b0, B:104:0x01b3, B:40:0x00a3, B:42:0x00ae, B:44:0x00b4, B:46:0x00bf, B:49:0x00d8, B:51:0x00e2, B:53:0x00f8, B:58:0x0105, B:60:0x010f, B:62:0x0119, B:64:0x0123, B:69:0x014b, B:74:0x0159, B:81:0x016c, B:84:0x0172, B:85:0x0175, B:65:0x013b, B:67:0x0141, B:56:0x00ff), top: B:125:0x008c }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0141 A[Catch: Exception -> 0x01c6, TryCatch #0 {Exception -> 0x01c6, blocks: (B:35:0x008c, B:37:0x0094, B:88:0x0189, B:93:0x0197, B:100:0x01aa, B:103:0x01b0, B:104:0x01b3, B:40:0x00a3, B:42:0x00ae, B:44:0x00b4, B:46:0x00bf, B:49:0x00d8, B:51:0x00e2, B:53:0x00f8, B:58:0x0105, B:60:0x010f, B:62:0x0119, B:64:0x0123, B:69:0x014b, B:74:0x0159, B:81:0x016c, B:84:0x0172, B:85:0x0175, B:65:0x013b, B:67:0x0141, B:56:0x00ff), top: B:125:0x008c }] */
    /* JADX WARN: Code duplicated, block: B:68:0x014a  */
    /* JADX WARN: Code duplicated, block: B:71:0x0154 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x0156  */
    /* JADX WARN: Code duplicated, block: B:73:0x0158  */
    /* JADX WARN: Code duplicated, block: B:76:0x0163  */
    /* JADX WARN: Code duplicated, block: B:77:0x0165  */
    /* JADX WARN: Code duplicated, block: B:84:0x0172 A[Catch: Exception -> 0x01c6, TryCatch #0 {Exception -> 0x01c6, blocks: (B:35:0x008c, B:37:0x0094, B:88:0x0189, B:93:0x0197, B:100:0x01aa, B:103:0x01b0, B:104:0x01b3, B:40:0x00a3, B:42:0x00ae, B:44:0x00b4, B:46:0x00bf, B:49:0x00d8, B:51:0x00e2, B:53:0x00f8, B:58:0x0105, B:60:0x010f, B:62:0x0119, B:64:0x0123, B:69:0x014b, B:74:0x0159, B:81:0x016c, B:84:0x0172, B:85:0x0175, B:65:0x013b, B:67:0x0141, B:56:0x00ff), top: B:125:0x008c }] */
    /* JADX WARN: Instruction removed from duplicated block: B:46:0x00bf, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x00e2, please report this as an issue */
    public static final String eszJ2B0a(String str) {
        List listEmptyList;
        String str2;
        int i10;
        String str3;
        String strValueOf;
        int i11;
        String str4;
        String strZDWsfFRp;
        int length;
        int i12;
        boolean z10;
        int i13;
        boolean z11;
        String strValueOf2 = "";
        if (str == null || str.length() <= 0) {
            return "";
        }
        int length2 = str.length() - 1;
        int i14 = 0;
        boolean z12 = false;
        while (i14 <= length2) {
            boolean z13 = Intrinsics.compare((int) str.charAt(!z12 ? i14 : length2), 32) <= 0;
            if (z12) {
                if (!z13) {
                    break;
                }
                length2--;
            } else if (z13) {
                i14++;
            } else {
                z12 = true;
            }
        }
        String string = str.subSequence(i14, length2 + 1).toString();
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
                if (strArr[0].length() > 0) {
                    strValueOf2 = String.valueOf(strArr[0].charAt(0));
                } else if (length3 >= 2) {
                    str2 = strArr[0];
                    i10 = length3 - 1;
                    str3 = strArr[i10];
                    if (str2.length() > 0 && str3.length() > 0) {
                        if (Character.isLetter(str2.charAt(0))) {
                            strValueOf = "" + str2.charAt(0);
                            i11 = 0;
                        } else {
                            strValueOf = "";
                            i11 = -1;
                        }
                        str4 = strValueOf;
                        if (Character.isLetter(str3.charAt(0))) {
                            strValueOf2 = strValueOf + str3.charAt(0);
                            strValueOf = strValueOf2;
                        } else {
                            i10 = -1;
                        }
                        if (str4.length() != 0 && strValueOf2.length() != 0) {
                            strValueOf2 = strValueOf;
                        }
                        strZDWsfFRp = zDWsfFRp(strArr, str4, strValueOf2, i11, i10);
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
                        i12 = 0;
                        z10 = false;
                        while (i12 <= length) {
                            if (z10) {
                                i13 = length;
                            } else {
                                i13 = i12;
                            }
                            if (Intrinsics.compare((int) strValueOf.charAt(i13), 32) <= 0) {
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
                                i12++;
                            } else {
                                z10 = true;
                            }
                        }
                        String upperCase = strValueOf.subSequence(i12, length + 1).toString().toUpperCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                        return upperCase;
                    }
                }
            } catch (Exception unused) {
                String strValueOf3 = String.valueOf(string.charAt(0));
                int length4 = strValueOf3.length() - 1;
                int i15 = 0;
                boolean z14 = false;
                while (i15 <= length4) {
                    boolean z15 = Intrinsics.compare((int) strValueOf3.charAt(!z14 ? i15 : length4), 32) <= 0;
                    if (z14) {
                        if (!z15) {
                            break;
                        }
                        length4--;
                    } else if (z15) {
                        i15++;
                    } else {
                        z14 = true;
                    }
                }
                String upperCase2 = strValueOf3.subSequence(i15, length4 + 1).toString().toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                return upperCase2;
            }
        } else if (length3 >= 2) {
            str2 = strArr[0];
            i10 = length3 - 1;
            str3 = strArr[i10];
            if (str2.length() > 0) {
                if (Character.isLetter(str2.charAt(0))) {
                    strValueOf = "" + str2.charAt(0);
                    i11 = 0;
                } else {
                    strValueOf = "";
                    i11 = -1;
                }
                str4 = strValueOf;
                if (Character.isLetter(str3.charAt(0))) {
                    strValueOf2 = strValueOf + str3.charAt(0);
                    strValueOf = strValueOf2;
                } else {
                    i10 = -1;
                }
                if (str4.length() != 0) {
                    strValueOf2 = strValueOf;
                }
                strZDWsfFRp = zDWsfFRp(strArr, str4, strValueOf2, i11, i10);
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
                i12 = 0;
                z10 = false;
                while (i12 <= length) {
                    if (z10) {
                        i13 = i12;
                    } else {
                        i13 = length;
                    }
                    if (Intrinsics.compare((int) strValueOf.charAt(i13), 32) <= 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z10) {
                        if (z11) {
                            z10 = true;
                        } else {
                            i12++;
                        }
                    } else {
                        if (!z11) {
                            break;
                            break;
                        }
                        length--;
                    }
                }
                String upperCase3 = strValueOf.subSequence(i12, length + 1).toString().toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase3, "toUpperCase(...)");
                return upperCase3;
            }
        }
        int length5 = strValueOf2.length() - 1;
        int i16 = 0;
        boolean z16 = false;
        while (i16 <= length5) {
            boolean z17 = Intrinsics.compare((int) strValueOf2.charAt(!z16 ? i16 : length5), 32) <= 0;
            if (z16) {
                if (!z17) {
                    break;
                }
                length5--;
            } else if (z17) {
                i16++;
            } else {
                z16 = true;
            }
        }
        String upperCase4 = strValueOf2.subSequence(i16, length5 + 1).toString().toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase4, "toUpperCase(...)");
        return upperCase4;
    }

    public static final boolean ivfTYNl(String str) {
        String strELbhX59K = MY3jR.eszJ2B0a.eLbhX59K("vpa_regex", "^.+@.+$");
        if (strELbhX59K == null) {
            return true;
        }
        Regex regex = new Regex(strELbhX59K);
        if (str == null || StringsKt.isBlank(str)) {
            return false;
        }
        return regex.matches(StringsKt.trim((CharSequence) str).toString());
    }

    public static final String osx7Pl0E(String str) {
        if (str == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        List<String> listSplit = new Regex(" ").split(str, 0);
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : listSplit) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        for (String str2 : arrayList) {
            sb2.append(Character.toUpperCase(str2.charAt(0)));
            String strSubstring = str2.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String lowerCase = strSubstring.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            sb2.append(lowerCase);
            sb2.append(" ");
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt.trim((CharSequence) string).toString();
    }

    public static final String zDWsfFRp(String[] strArr, String str, String str2, int i10, int i11) {
        int length = strArr.length;
        for (int i12 = 0; i12 < length; i12++) {
            if (strArr[i12].length() > 0 && Character.isLetter(strArr[i12].charAt(0)) && (((i10 == -1 && i11 == -1) || i10 != i11) && i11 != i12 && str.length() == 0)) {
                str = String.valueOf(strArr[i12].charAt(0));
                i10 = i12;
            }
            int i13 = (length - i12) - 1;
            if (strArr[i13].length() > 0 && Character.isLetter(strArr[i13].charAt(0)) && (((i10 == -1 && i11 == -1) || i10 != i11) && i10 != i13 && str2.length() == 0)) {
                str2 = String.valueOf(strArr[i13].charAt(0));
                i11 = i13;
            }
            if (str.length() > 0 && str2.length() > 0) {
                return str + str2;
            }
        }
        if (str.length() > 0) {
            return str;
        }
        return str2.length() > 0 ? str2 : "";
    }
}
