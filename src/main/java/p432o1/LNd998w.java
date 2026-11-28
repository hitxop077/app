package p432o1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import p095d1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w extends O5Z56VT6 {

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        UNCODABLE,
        ONE_DIGIT,
        TWO_DIGITS,
        FNC_1
    }

    public static MY3jR dUI84(CharSequence charSequence, int i10) {
        int length = charSequence.length();
        if (i10 >= length) {
            return MY3jR.UNCODABLE;
        }
        char cCharAt = charSequence.charAt(i10);
        if (cCharAt == 241) {
            return MY3jR.FNC_1;
        }
        if (cCharAt < '0' || cCharAt > '9') {
            return MY3jR.UNCODABLE;
        }
        int i11 = i10 + 1;
        if (i11 >= length) {
            return MY3jR.ONE_DIGIT;
        }
        char cCharAt2 = charSequence.charAt(i11);
        return (cCharAt2 < '0' || cCharAt2 > '9') ? MY3jR.ONE_DIGIT : MY3jR.TWO_DIGITS;
    }

    public static int osx7Pl0E(CharSequence charSequence, int i10, int i11) {
        MY3jR mY3jRDUI84;
        MY3jR mY3jRDUI85;
        char cCharAt;
        MY3jR mY3jRDUI86 = dUI84(charSequence, i10);
        MY3jR mY3jR = MY3jR.ONE_DIGIT;
        if (mY3jRDUI86 == mY3jR) {
            return 100;
        }
        MY3jR mY3jR2 = MY3jR.UNCODABLE;
        if (mY3jRDUI86 == mY3jR2) {
            return (i10 >= charSequence.length() || ((cCharAt = charSequence.charAt(i10)) >= ' ' && (i11 != 101 || cCharAt >= '`'))) ? 100 : 101;
        }
        if (i11 == 99) {
            return 99;
        }
        if (i11 != 100) {
            if (mY3jRDUI86 == MY3jR.FNC_1) {
                mY3jRDUI86 = dUI84(charSequence, i10 + 1);
            }
            return mY3jRDUI86 == MY3jR.TWO_DIGITS ? 99 : 100;
        }
        MY3jR mY3jR3 = MY3jR.FNC_1;
        if (mY3jRDUI86 == mY3jR3 || (mY3jRDUI84 = dUI84(charSequence, i10 + 2)) == mY3jR2 || mY3jRDUI84 == mY3jR) {
            return 100;
        }
        if (mY3jRDUI84 == mY3jR3) {
            return dUI84(charSequence, i10 + 3) == MY3jR.TWO_DIGITS ? 99 : 100;
        }
        int i12 = i10 + 4;
        while (true) {
            mY3jRDUI85 = dUI84(charSequence, i12);
            if (mY3jRDUI85 != MY3jR.TWO_DIGITS) {
                break;
            }
            i12 += 2;
        }
        return mY3jRDUI85 == MY3jR.ONE_DIGIT ? 100 : 99;
    }

    @Override // p432o1.O5Z56VT6
    public boolean[] eLbhX59K(String str) {
        int length = str.length();
        if (length <= 0 || length > 80) {
            throw new IllegalArgumentException("Contents length should be between 1 and 80 characters, but got ".concat(String.valueOf(length)));
        }
        int iAXYSYCVY = 0;
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            switch (cCharAt) {
                case 241:
                case 242:
                case 243:
                case 244:
                    break;
                default:
                    if (cCharAt > 127) {
                        throw new IllegalArgumentException("Bad character in input: ".concat(String.valueOf(cCharAt)));
                    }
                    break;
                    break;
            }
        }
        ArrayList<int[]> arrayList = new ArrayList();
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 1;
        while (true) {
            int i15 = 103;
            if (i11 >= length) {
                int[][] iArr = RFQ3AA8.eszJ2B0a;
                arrayList.add(iArr[i12 % 103]);
                arrayList.add(iArr[106]);
                int i16 = 0;
                for (int[] iArr2 : arrayList) {
                    for (int i17 : iArr2) {
                        i16 += i17;
                    }
                }
                boolean[] zArr = new boolean[i16];
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    iAXYSYCVY += O5Z56VT6.aXYSYCVY(zArr, iAXYSYCVY, (int[]) it2.next(), true);
                }
                return zArr;
            }
            int iOsx7Pl0E = osx7Pl0E(str, i11, i13);
            int iCharAt = 100;
            if (iOsx7Pl0E == i13) {
                switch (str.charAt(i11)) {
                    case 241:
                        iCharAt = 102;
                        break;
                    case 242:
                        iCharAt = 97;
                        break;
                    case 243:
                        iCharAt = 96;
                        break;
                    case 244:
                        if (i13 == 101) {
                            iCharAt = 101;
                        }
                        break;
                    default:
                        if (i13 == 100) {
                            iCharAt = str.charAt(i11) - ' ';
                        } else if (i13 != 101) {
                            iCharAt = Integer.parseInt(str.substring(i11, i11 + 2));
                            i11++;
                        } else {
                            char cCharAt2 = str.charAt(i11);
                            iCharAt = cCharAt2 - ' ';
                            if (iCharAt < 0) {
                                iCharAt = cCharAt2 + '@';
                            }
                        }
                        break;
                }
                i11++;
            } else {
                if (i13 != 0) {
                    i15 = iOsx7Pl0E;
                } else if (iOsx7Pl0E == 100) {
                    i15 = 104;
                } else if (iOsx7Pl0E != 101) {
                    i15 = 105;
                }
                iCharAt = i15;
                i13 = iOsx7Pl0E;
            }
            arrayList.add(RFQ3AA8.eszJ2B0a[iCharAt]);
            i12 += iCharAt * i14;
            if (i11 != 0) {
                i14++;
            }
        }
    }

    @Override // p432o1.O5Z56VT6, com.google.zxing.AXWzg4r
    public AAnYcst eszJ2B0a(String str, com.google.zxing.MY3jR mY3jR, int i10, int i11, Map map) {
        if (mY3jR == com.google.zxing.MY3jR.CODE_128) {
            return super.eszJ2B0a(str, mY3jR, i10, i11, map);
        }
        throw new IllegalArgumentException("Can only encode CODE_128, but got ".concat(String.valueOf(mY3jR)));
    }
}
