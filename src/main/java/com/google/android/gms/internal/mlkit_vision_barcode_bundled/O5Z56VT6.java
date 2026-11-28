package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class O5Z56VT6 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        String strRJCQt16 = null;
        int iZ3luKc = 0;
        int iZ3luKc2 = 0;
        int iZ3luKc3 = 0;
        int iZ3luKc4 = 0;
        int iZ3luKc5 = 0;
        int iZ3luKc6 = 0;
        boolean zC1pvtY = false;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            switch (yp21t1.MY3jR.sMxPLer(iGA0EO)) {
                case 1:
                    iZ3luKc = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 2:
                    iZ3luKc2 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 3:
                    iZ3luKc3 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 4:
                    iZ3luKc4 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 5:
                    iZ3luKc5 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 6:
                    iZ3luKc6 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 7:
                    zC1pvtY = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 8:
                    strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new zzan(iZ3luKc, iZ3luKc2, iZ3luKc3, iZ3luKc4, iZ3luKc5, iZ3luKc6, zC1pvtY, strRJCQt16);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzan[i10];
    }
}
