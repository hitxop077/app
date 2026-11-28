package Qq;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import p090cr.GU39Hcg;
import p090cr.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class LNd998w {
    public static final LNd998w eszJ2B0a = new LNd998w();
    public static final String aXYSYCVY = "xn--";
    public static final GU39Hcg eLbhX59K = GU39Hcg.Companion.zDWsfFRp("xn--");

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [char] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    public final List aXYSYCVY(String str, int i10, int i11) {
        ArrayList arrayList = new ArrayList();
        while (i10 < i11) {
            int iCharAt = str.charAt(i10);
            if (CharsKt.isSurrogate(iCharAt)) {
                int i12 = i10 + 1;
                char cCharAt = i12 < i11 ? str.charAt(i12) : (char) 0;
                if (Character.isLowSurrogate(iCharAt) || !Character.isLowSurrogate(cCharAt)) {
                    iCharAt = 63;
                } else {
                    iCharAt = 65536 + (((iCharAt & 1023) << 10) | (cCharAt & 1023));
                    i10 = i12;
                }
            }
            arrayList.add(Integer.valueOf(iCharAt));
            i10++;
        }
        return arrayList;
    }

    public final int dUI84(int i10) {
        if (i10 < 26) {
            return i10 + 97;
        }
        if (i10 < 36) {
            return i10 + 22;
        }
        throw new IllegalStateException(("unexpected digit: " + i10).toString());
    }

    public final String eLbhX59K(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        int length = string.length();
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        int i10 = 0;
        while (i10 < length) {
            String str = string;
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, '.', i10, false, 4, (Object) null);
            if (iIndexOf$default == -1) {
                iIndexOf$default = length;
            }
            if (!zDWsfFRp(str, i10, iIndexOf$default, n1vNRFSd)) {
                return null;
            }
            if (iIndexOf$default >= length) {
                break;
            }
            n1vNRFSd.bJd1xA(46);
            i10 = iIndexOf$default + 1;
            string = str;
        }
        return n1vNRFSd.jdF33N();
    }

    public final int eszJ2B0a(int i10, int i11, boolean z10) {
        int i12 = z10 ? i10 / 700 : i10 / 2;
        int i13 = i12 + (i12 / i11);
        int i14 = 0;
        while (i13 > 455) {
            i13 /= 35;
            i14 += 36;
        }
        return i14 + ((i13 * 36) / (i13 + 38));
    }

    public final String ivfTYNl(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        int length = string.length();
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        int i10 = 0;
        while (i10 < length) {
            String str = string;
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, '.', i10, false, 4, (Object) null);
            if (iIndexOf$default == -1) {
                iIndexOf$default = length;
            }
            if (!osx7Pl0E(str, i10, iIndexOf$default, n1vNRFSd)) {
                return null;
            }
            if (iIndexOf$default >= length) {
                break;
            }
            n1vNRFSd.bJd1xA(46);
            i10 = iIndexOf$default + 1;
            string = str;
        }
        return n1vNRFSd.jdF33N();
    }

    public final boolean oZ7qYn(String str, int i10, int i11) {
        while (i10 < i11) {
            if (str.charAt(i10) >= 128) {
                return true;
            }
            i10++;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean osx7Pl0E(String str, int i10, int i11, N1vNRFSd n1vNRFSd) {
        int i12;
        int i13;
        int i14;
        int i15 = 1;
        if (!oZ7qYn(str, i10, i11)) {
            n1vNRFSd.supclA(str, i10, i11);
            return true;
        }
        n1vNRFSd.kuaYnerb(eLbhX59K);
        List listAXYSYCVY = aXYSYCVY(str, i10, i11);
        Iterator it2 = listAXYSYCVY.iterator();
        int i16 = 0;
        while (true) {
            i12 = 128;
            if (!it2.hasNext()) {
                break;
            }
            int iIntValue = ((Number) it2.next()).intValue();
            if (iIntValue < 128) {
                n1vNRFSd.bJd1xA(iIntValue);
                i16++;
            }
        }
        if (i16 > 0) {
            n1vNRFSd.bJd1xA(45);
        }
        int iEszJ2B0a = 72;
        int i17 = 0;
        int i18 = i16;
        while (i18 < listAXYSYCVY.size()) {
            Iterator it3 = listAXYSYCVY.iterator();
            if (!it3.hasNext()) {
                throw new NoSuchElementException();
            }
            Object next = it3.next();
            if (it3.hasNext()) {
                int iIntValue2 = ((Number) next).intValue();
                if (iIntValue2 < i12) {
                    iIntValue2 = Integer.MAX_VALUE;
                }
                do {
                    Object next2 = it3.next();
                    int iIntValue3 = ((Number) next2).intValue();
                    if (iIntValue3 < i12) {
                        iIntValue3 = Integer.MAX_VALUE;
                    }
                    if (iIntValue2 > iIntValue3) {
                        next = next2;
                        iIntValue2 = iIntValue3;
                    }
                } while (it3.hasNext());
            }
            int iIntValue4 = ((Number) next).intValue();
            int i19 = (iIntValue4 - i12) * (i18 + 1);
            if (i17 > IntCompanionObject.MAX_VALUE - i19) {
                return false;
            }
            int i20 = i17 + i19;
            Iterator it4 = listAXYSYCVY.iterator();
            while (it4.hasNext()) {
                int iIntValue5 = ((Number) it4.next()).intValue();
                if (iIntValue5 < iIntValue4) {
                    if (i20 == Integer.MAX_VALUE) {
                        return false;
                    }
                    i20++;
                } else if (iIntValue5 == iIntValue4) {
                    IntProgression intProgressionStep = RangesKt.step(RangesKt.until(36, IntCompanionObject.MAX_VALUE), 36);
                    int first = intProgressionStep.getFirst();
                    int last = intProgressionStep.getLast();
                    int step = intProgressionStep.getStep();
                    if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                        i14 = i20;
                        while (true) {
                            if (first <= iEszJ2B0a) {
                                i13 = i15;
                            } else {
                                i13 = i15;
                                i15 = first >= iEszJ2B0a + 26 ? 26 : first - iEszJ2B0a;
                            }
                            if (i14 < i15) {
                                break;
                            }
                            int i21 = i14 - i15;
                            int i22 = 36 - i15;
                            n1vNRFSd.bJd1xA(dUI84(i15 + (i21 % i22)));
                            i14 = i21 / i22;
                            if (first == last) {
                                break;
                            }
                            first += step;
                            i15 = i13;
                        }
                    } else {
                        i13 = i15;
                        i14 = i20;
                    }
                    n1vNRFSd.bJd1xA(dUI84(i14));
                    int i23 = i18 + 1;
                    iEszJ2B0a = eszJ2B0a(i20, i23, i18 == i16 ? i13 : false);
                    i18 = i23;
                    i20 = 0;
                    i15 = i13;
                }
            }
            i17 = i20 + 1;
            i12 = iIntValue4 + 1;
        }
        return i15;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean zDWsfFRp(String str, int i10, int i11, N1vNRFSd n1vNRFSd) {
        int i12;
        int i13;
        int i14;
        int i15 = 1;
        if (!StringsKt.regionMatches(str, i10, aXYSYCVY, 0, 4, true)) {
            n1vNRFSd.supclA(str, i10, i11);
            return true;
        }
        int i16 = i10 + 4;
        ArrayList arrayList = new ArrayList();
        int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) str, '-', i11, false, 4, (Object) null);
        char c10 = '0';
        char c11 = '[';
        char c12 = '{';
        boolean z10 = false;
        if (iLastIndexOf$default >= i16) {
            while (i16 < iLastIndexOf$default) {
                int i17 = i16 + 1;
                char cCharAt = str.charAt(i16);
                if (('a' > cCharAt || cCharAt >= '{') && (('A' > cCharAt || cCharAt >= '[') && (('0' > cCharAt || cCharAt >= ':') && cCharAt != '-'))) {
                    return false;
                }
                arrayList.add(Integer.valueOf(cCharAt));
                i16 = i17;
            }
            i16++;
        }
        int i18 = 128;
        int iEszJ2B0a = 72;
        int i19 = 0;
        while (i16 < i11) {
            int i20 = i15;
            boolean z11 = z10;
            IntProgression intProgressionStep = RangesKt.step(RangesKt.until(36, IntCompanionObject.MAX_VALUE), 36);
            int first = intProgressionStep.getFirst();
            int last = intProgressionStep.getLast();
            int step = intProgressionStep.getStep();
            if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                i12 = i19;
                int i21 = i20;
                while (i16 != i11) {
                    int i22 = i16 + 1;
                    char cCharAt2 = str.charAt(i16);
                    if ('a' <= cCharAt2 && cCharAt2 < c12) {
                        i13 = cCharAt2 - 'a';
                    } else if ('A' <= cCharAt2 && cCharAt2 < c11) {
                        i13 = cCharAt2 - 'A';
                    } else {
                        if (c10 > cCharAt2 || cCharAt2 >= ':') {
                            return z11;
                        }
                        i13 = cCharAt2 - 22;
                    }
                    int i23 = i21;
                    int i24 = i13 * i23;
                    int i25 = i12;
                    if (i25 > IntCompanionObject.MAX_VALUE - i24) {
                        return z11;
                    }
                    i12 = i25 + i24;
                    if (first <= iEszJ2B0a) {
                        i14 = i20;
                    } else {
                        i14 = first >= iEszJ2B0a + 26 ? 26 : first - iEszJ2B0a;
                    }
                    if (i13 >= i14) {
                        int i26 = 36 - i14;
                        if (i23 > IntCompanionObject.MAX_VALUE / i26) {
                            return z11;
                        }
                        i21 = i23 * i26;
                        if (first != last) {
                            first += step;
                            i16 = i22;
                            c10 = '0';
                            c11 = '[';
                            c12 = '{';
                        }
                    }
                    i16 = i22;
                }
                return z11;
            }
            i12 = i19;
            iEszJ2B0a = eszJ2B0a(i12 - i19, arrayList.size() + 1, i19 == 0 ? i20 : z11);
            int size = i12 / (arrayList.size() + 1);
            if (i18 > IntCompanionObject.MAX_VALUE - size) {
                return z11;
            }
            i18 += size;
            int size2 = i12 % (arrayList.size() + 1);
            if (i18 > 1114111) {
                return z11;
            }
            arrayList.add(size2, Integer.valueOf(i18));
            i19 = size2 + 1;
            z10 = z11;
            i15 = i20;
            c10 = '0';
            c11 = '[';
            c12 = '{';
        }
        boolean z12 = i15;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            n1vNRFSd.tLvuDX9(((Number) it2.next()).intValue());
        }
        return z12;
    }
}
