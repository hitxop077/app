package com.google.android.gms.internal.identity;

import android.os.Parcel;
import android.os.Parcelable;
import yp21t1.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ECK8f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = MY3jR.aNB31q(parcel);
        int iZ3luKc = -1;
        int iZ3luKc2 = 0;
        short sMyMyVU = 0;
        int iZ3luKc3 = 0;
        long jD3penA = 0;
        float fWtGiK9b = 0.0f;
        double dETQUrp = 0.0d;
        double dETQUrp2 = 0.0d;
        String strRJCQt16 = null;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = MY3jR.gA0EO(parcel);
            switch (MY3jR.sMxPLer(iGA0EO)) {
                case 1:
                    strRJCQt16 = MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 2:
                    jD3penA = MY3jR.d3penA(parcel, iGA0EO);
                    break;
                case 3:
                    sMyMyVU = MY3jR.myMyVU(parcel, iGA0EO);
                    break;
                case 4:
                    dETQUrp = MY3jR.eTQUrp(parcel, iGA0EO);
                    break;
                case 5:
                    dETQUrp2 = MY3jR.eTQUrp(parcel, iGA0EO);
                    break;
                case 6:
                    fWtGiK9b = MY3jR.wtGiK9b(parcel, iGA0EO);
                    break;
                case 7:
                    iZ3luKc2 = MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 8:
                    iZ3luKc3 = MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 9:
                    iZ3luKc = MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                default:
                    MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
            }
        }
        MY3jR.bsO5Vo(parcel, iANB31q);
        return new zzek(strRJCQt16, iZ3luKc2, sMyMyVU, dETQUrp, dETQUrp2, fWtGiK9b, jD3penA, iZ3luKc3, iZ3luKc);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzek[i10];
    }
}
