package R0;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.UByte;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w {
    public static final String[] aXYSYCVY = {Ac.RFQ3AA8.GTM_KEY_BUS_SEAT_SELECTION_SCREEN_UPPER, Ac.RFQ3AA8.GTM_KEY_BUS_SEAT_SELECTION_SCREEN_LOWER, "DIGIT", "MIXED", "PUNCT"};
    public static final int[][] eLbhX59K = {new int[]{0, 327708, 327710, 327709, 656318}, new int[]{590318, 0, 327710, 327709, 656318}, new int[]{262158, 590300, 0, 590301, 932798}, new int[]{327709, 327708, 656318, 0, 327710}, new int[]{327711, 656380, 656382, 656381, 0}};
    public static final int[][] ivfTYNl;
    public static final int[][] zDWsfFRp;
    public final byte[] eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Comparator {
        public MY3jR() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public int compare(XbU7b xbU7b, XbU7b xbU7b2) {
            return xbU7b.zDWsfFRp() - xbU7b2.zDWsfFRp();
        }
    }

    static {
        Class cls = Integer.TYPE;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) cls, 5, 256);
        zDWsfFRp = iArr;
        iArr[0][32] = 1;
        for (int i10 = 65; i10 <= 90; i10++) {
            zDWsfFRp[0][i10] = i10 - 63;
        }
        zDWsfFRp[1][32] = 1;
        for (int i11 = 97; i11 <= 122; i11++) {
            zDWsfFRp[1][i11] = i11 - 95;
        }
        zDWsfFRp[2][32] = 1;
        for (int i12 = 48; i12 <= 57; i12++) {
            zDWsfFRp[2][i12] = i12 - 46;
        }
        int[] iArr2 = zDWsfFRp[2];
        iArr2[44] = 12;
        iArr2[46] = 13;
        int[] iArr3 = {0, 32, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 27, 28, 29, 30, 31, 64, 92, 94, 95, 96, 124, 126, 127};
        for (int i13 = 0; i13 < 28; i13++) {
            zDWsfFRp[3][iArr3[i13]] = i13;
        }
        int[] iArr4 = {0, 13, 0, 0, 0, 0, 33, 39, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 58, 59, 60, 61, 62, 63, 91, 93, 123, 125};
        for (int i14 = 0; i14 < 31; i14++) {
            int i15 = iArr4[i14];
            if (i15 > 0) {
                zDWsfFRp[4][i15] = i14;
            }
        }
        int[][] iArr5 = (int[][]) Array.newInstance((Class<?>) cls, 6, 6);
        ivfTYNl = iArr5;
        for (int[] iArr6 : iArr5) {
            Arrays.fill(iArr6, -1);
        }
        int[][] iArr7 = ivfTYNl;
        iArr7[0][4] = 0;
        int[] iArr8 = iArr7[1];
        iArr8[4] = 0;
        iArr8[0] = 28;
        iArr7[3][4] = 0;
        int[] iArr9 = iArr7[2];
        iArr9[4] = 0;
        iArr9[0] = 15;
    }

    public LNd998w(byte[] bArr) {
        this.eszJ2B0a = bArr;
    }

    public static Collection aXYSYCVY(Iterable iterable) {
        LinkedList linkedList = new LinkedList();
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            XbU7b xbU7b = (XbU7b) it2.next();
            Iterator it3 = linkedList.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    linkedList.add(xbU7b);
                    break;
                }
                XbU7b xbU7b2 = (XbU7b) it3.next();
                if (xbU7b2.osx7Pl0E(xbU7b)) {
                    break;
                }
                if (xbU7b.osx7Pl0E(xbU7b2)) {
                    it3.remove();
                }
            }
        }
        return linkedList;
    }

    public static Collection osx7Pl0E(Iterable iterable, int i10, int i11) {
        LinkedList linkedList = new LinkedList();
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            zDWsfFRp((XbU7b) it2.next(), i10, i11, linkedList);
        }
        return aXYSYCVY(linkedList);
    }

    public static void zDWsfFRp(XbU7b xbU7b, int i10, int i11, Collection collection) {
        XbU7b xbU7bAXYSYCVY = xbU7b.aXYSYCVY(i10);
        collection.add(xbU7bAXYSYCVY.dUI84(4, i11));
        if (xbU7b.ivfTYNl() != 4) {
            collection.add(xbU7bAXYSYCVY.oZ7qYn(4, i11));
        }
        if (i11 == 3 || i11 == 4) {
            collection.add(xbU7bAXYSYCVY.dUI84(2, 16 - i11).dUI84(2, 1));
        }
        if (xbU7b.eLbhX59K() > 0) {
            collection.add(xbU7b.eszJ2B0a(i10).eszJ2B0a(i10 + 1));
        }
    }

    public final void eLbhX59K(XbU7b xbU7b, int i10, Collection collection) {
        char c10 = (char) (this.eszJ2B0a[i10] & UByte.MAX_VALUE);
        boolean z10 = zDWsfFRp[xbU7b.ivfTYNl()][c10] > 0;
        XbU7b xbU7bAXYSYCVY = null;
        for (int i11 = 0; i11 <= 4; i11++) {
            int i12 = zDWsfFRp[i11][c10];
            if (i12 > 0) {
                if (xbU7bAXYSYCVY == null) {
                    xbU7bAXYSYCVY = xbU7b.aXYSYCVY(i10);
                }
                if (!z10 || i11 == xbU7b.ivfTYNl() || i11 == 2) {
                    collection.add(xbU7bAXYSYCVY.dUI84(i11, i12));
                }
                if (!z10 && ivfTYNl[xbU7b.ivfTYNl()][i11] >= 0) {
                    collection.add(xbU7bAXYSYCVY.oZ7qYn(i11, i12));
                }
            }
        }
        if (xbU7b.eLbhX59K() > 0 || zDWsfFRp[xbU7b.ivfTYNl()][c10] == 0) {
            collection.add(xbU7b.eszJ2B0a(i10));
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002a  */
    public p095d1.MY3jR eszJ2B0a() {
        int i10;
        Collection collectionSingletonList = Collections.singletonList(XbU7b.ivfTYNl);
        int i11 = 0;
        while (true) {
            byte[] bArr = this.eszJ2B0a;
            if (i11 >= bArr.length) {
                return ((XbU7b) Collections.min(collectionSingletonList, new MY3jR())).rjljd6i(this.eszJ2B0a);
            }
            int i12 = i11 + 1;
            byte b10 = i12 < bArr.length ? bArr[i12] : (byte) 0;
            byte b11 = bArr[i11];
            if (b11 != 13) {
                if (b11 != 44) {
                    if (b11 != 46) {
                        if (b11 == 58 && b10 == 32) {
                            i10 = 5;
                        } else {
                            i10 = 0;
                        }
                    } else if (b10 == 32) {
                        i10 = 3;
                    } else {
                        i10 = 0;
                    }
                } else if (b10 == 32) {
                    i10 = 4;
                } else {
                    i10 = 0;
                }
            } else if (b10 == 10) {
                i10 = 2;
            } else {
                i10 = 0;
            }
            if (i10 > 0) {
                collectionSingletonList = osx7Pl0E(collectionSingletonList, i11, i10);
                i11 = i12;
            } else {
                collectionSingletonList = ivfTYNl(collectionSingletonList, i11);
            }
            i11++;
        }
    }

    public final Collection ivfTYNl(Iterable iterable, int i10) {
        LinkedList linkedList = new LinkedList();
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            eLbhX59K((XbU7b) it2.next(), i10, linkedList);
        }
        return aXYSYCVY(linkedList);
    }
}
