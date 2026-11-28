package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import oa53b.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class IconCompatParcelizer {
    public static IconCompat read(AAnYcst aAnYcst) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.eszJ2B0a = aAnYcst.mTWLV(iconCompat.eszJ2B0a, 1);
        iconCompat.eLbhX59K = aAnYcst.zPJpxWz(iconCompat.eLbhX59K, 2);
        iconCompat.zDWsfFRp = aAnYcst.jAM6dcNA(iconCompat.zDWsfFRp, 3);
        iconCompat.ivfTYNl = aAnYcst.mTWLV(iconCompat.ivfTYNl, 4);
        iconCompat.osx7Pl0E = aAnYcst.mTWLV(iconCompat.osx7Pl0E, 5);
        iconCompat.dUI84 = (ColorStateList) aAnYcst.jAM6dcNA(iconCompat.dUI84, 6);
        iconCompat.rjljd6i = aAnYcst.oyaOvpOs(iconCompat.rjljd6i, 7);
        iconCompat.zPJpxWz = aAnYcst.oyaOvpOs(iconCompat.zPJpxWz, 8);
        iconCompat.rtsRj();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, AAnYcst aAnYcst) {
        aAnYcst.c1pvtY(true, true);
        iconCompat.oyaOvpOs(aAnYcst.osx7Pl0E());
        int i10 = iconCompat.eszJ2B0a;
        if (-1 != i10) {
            aAnYcst.fk0tr(i10, 1);
        }
        byte[] bArr = iconCompat.eLbhX59K;
        if (bArr != null) {
            aAnYcst.nyeBEo(bArr, 2);
        }
        Parcelable parcelable = iconCompat.zDWsfFRp;
        if (parcelable != null) {
            aAnYcst.egsKh(parcelable, 3);
        }
        int i11 = iconCompat.ivfTYNl;
        if (i11 != 0) {
            aAnYcst.fk0tr(i11, 4);
        }
        int i12 = iconCompat.osx7Pl0E;
        if (i12 != 0) {
            aAnYcst.fk0tr(i12, 5);
        }
        ColorStateList colorStateList = iconCompat.dUI84;
        if (colorStateList != null) {
            aAnYcst.egsKh(colorStateList, 6);
        }
        String str = iconCompat.rjljd6i;
        if (str != null) {
            aAnYcst.d3penA(str, 7);
        }
        String str2 = iconCompat.zPJpxWz;
        if (str2 != null) {
            aAnYcst.d3penA(str2, 8);
        }
    }
}
