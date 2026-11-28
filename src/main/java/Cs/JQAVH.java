package Cs;

/* JADX INFO: loaded from: classes5.dex */
public abstract class JQAVH {
    public static void aXYSYCVY(int[] iArr, int[] iArr2) {
        XbU7b.jdF33N(iArr, iArr2);
        XbU7b.wtGiK9b(iArr, 6, iArr2, 12);
        int iZDWsfFRp = XbU7b.zDWsfFRp(iArr2, 6, iArr2, 12);
        int iELbhX59K = iZDWsfFRp + XbU7b.eLbhX59K(iArr2, 18, iArr2, 12, XbU7b.eLbhX59K(iArr2, 0, iArr2, 6, 0) + iZDWsfFRp);
        int[] iArrOZ7qYn = XbU7b.oZ7qYn();
        XbU7b.q1ORKN(iArr, 6, iArr, 0, iArrOZ7qYn, 0);
        int[] iArrZPJpxWz = XbU7b.zPJpxWz();
        XbU7b.jdF33N(iArrOZ7qYn, iArrZPJpxWz);
        SFMiYa.osx7Pl0E(24, iELbhX59K + SFMiYa.yiLiUsMh(12, iArrZPJpxWz, 0, iArr2, 6), iArr2, 18);
    }

    public static void eszJ2B0a(int[] iArr, int[] iArr2, int[] iArr3) {
        XbU7b.c1pvtY(iArr, iArr2, iArr3);
        XbU7b.sMxPLer(iArr, 6, iArr2, 6, iArr3, 12);
        int iZDWsfFRp = XbU7b.zDWsfFRp(iArr3, 6, iArr3, 12);
        int iELbhX59K = iZDWsfFRp + XbU7b.eLbhX59K(iArr3, 18, iArr3, 12, XbU7b.eLbhX59K(iArr3, 0, iArr3, 6, 0) + iZDWsfFRp);
        int[] iArrOZ7qYn = XbU7b.oZ7qYn();
        int[] iArrOZ7qYn2 = XbU7b.oZ7qYn();
        boolean z10 = XbU7b.q1ORKN(iArr, 6, iArr, 0, iArrOZ7qYn, 0) != XbU7b.q1ORKN(iArr2, 6, iArr2, 0, iArrOZ7qYn2, 0);
        int[] iArrZPJpxWz = XbU7b.zPJpxWz();
        XbU7b.c1pvtY(iArrOZ7qYn, iArrOZ7qYn2, iArrZPJpxWz);
        SFMiYa.osx7Pl0E(24, iELbhX59K + (z10 ? SFMiYa.zDWsfFRp(12, iArrZPJpxWz, 0, iArr3, 6) : SFMiYa.yiLiUsMh(12, iArrZPJpxWz, 0, iArr3, 6)), iArr3, 18);
    }
}
