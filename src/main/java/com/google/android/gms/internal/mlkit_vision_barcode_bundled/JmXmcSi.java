package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JmXmcSi implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        zzat zzatVar = null;
        String strRJCQt16 = null;
        String strRJCQt17 = null;
        zzau[] zzauVarArr = null;
        zzar[] zzarVarArr = null;
        String[] strArrJAM6dcNA = null;
        zzam[] zzamVarArr = null;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            switch (yp21t1.MY3jR.sMxPLer(iGA0EO)) {
                case 1:
                    zzatVar = (zzat) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzat.CREATOR);
                    break;
                case 2:
                    strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 3:
                    strRJCQt17 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 4:
                    zzauVarArr = (zzau[]) yp21t1.MY3jR.oyaOvpOs(parcel, iGA0EO, zzau.CREATOR);
                    break;
                case 5:
                    zzarVarArr = (zzar[]) yp21t1.MY3jR.oyaOvpOs(parcel, iGA0EO, zzar.CREATOR);
                    break;
                case 6:
                    strArrJAM6dcNA = yp21t1.MY3jR.jAM6dcNA(parcel, iGA0EO);
                    break;
                case 7:
                    zzamVarArr = (zzam[]) yp21t1.MY3jR.oyaOvpOs(parcel, iGA0EO, zzam.CREATOR);
                    break;
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new zzap(zzatVar, strRJCQt16, strRJCQt17, zzauVarArr, zzarVarArr, strArrJAM6dcNA, zzamVarArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzap[i10];
    }
}
