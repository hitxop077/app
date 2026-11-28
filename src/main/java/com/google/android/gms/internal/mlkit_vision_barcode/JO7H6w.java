package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JO7H6w implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        zzxw zzxwVar = null;
        String strRJCQt16 = null;
        String strRJCQt17 = null;
        zzxx[] zzxxVarArr = null;
        zzxu[] zzxuVarArr = null;
        String[] strArrJAM6dcNA = null;
        zzxp[] zzxpVarArr = null;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            switch (yp21t1.MY3jR.sMxPLer(iGA0EO)) {
                case 1:
                    zzxwVar = (zzxw) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzxw.CREATOR);
                    break;
                case 2:
                    strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 3:
                    strRJCQt17 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 4:
                    zzxxVarArr = (zzxx[]) yp21t1.MY3jR.oyaOvpOs(parcel, iGA0EO, zzxx.CREATOR);
                    break;
                case 5:
                    zzxuVarArr = (zzxu[]) yp21t1.MY3jR.oyaOvpOs(parcel, iGA0EO, zzxu.CREATOR);
                    break;
                case 6:
                    strArrJAM6dcNA = yp21t1.MY3jR.jAM6dcNA(parcel, iGA0EO);
                    break;
                case 7:
                    zzxpVarArr = (zzxp[]) yp21t1.MY3jR.oyaOvpOs(parcel, iGA0EO, zzxp.CREATOR);
                    break;
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new zzxs(zzxwVar, strRJCQt16, strRJCQt17, zzxxVarArr, zzxuVarArr, strArrJAM6dcNA, zzxpVarArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzxs[i10];
    }
}
