package com.google.android.gms.internal.icing;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class O4Wup9pT implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        zzi zziVar = null;
        String strRJCQt16 = null;
        zzg zzgVar = null;
        String strRJCQt17 = null;
        long jD3penA = 0;
        int iZ3luKc = 0;
        boolean zC1pvtY = false;
        int iZ3luKc2 = 0;
        int iZ3luKc3 = -1;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            switch (yp21t1.MY3jR.sMxPLer(iGA0EO)) {
                case 1:
                    zziVar = (zzi) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzi.CREATOR);
                    break;
                case 2:
                    jD3penA = yp21t1.MY3jR.d3penA(parcel, iGA0EO);
                    break;
                case 3:
                    iZ3luKc = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 4:
                    strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 5:
                    zzgVar = (zzg) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzg.CREATOR);
                    break;
                case 6:
                    zC1pvtY = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 7:
                    iZ3luKc3 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 8:
                    iZ3luKc2 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 9:
                    strRJCQt17 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new zzx(zziVar, jD3penA, iZ3luKc, strRJCQt16, zzgVar, zC1pvtY, iZ3luKc3, iZ3luKc2, strRJCQt17);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int i10) {
        return new zzx[i10];
    }
}
