package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Ccdi8Piu implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        zzp zzpVar = null;
        String strRJCQt16 = null;
        String strRJCQt17 = null;
        zzq[] zzqVarArr = null;
        zzn[] zznVarArr = null;
        String[] strArrJAM6dcNA = null;
        zzi[] zziVarArr = null;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            switch (yp21t1.MY3jR.sMxPLer(iGA0EO)) {
                case 2:
                    zzpVar = (zzp) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzp.CREATOR);
                    break;
                case 3:
                    strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 4:
                    strRJCQt17 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 5:
                    zzqVarArr = (zzq[]) yp21t1.MY3jR.oyaOvpOs(parcel, iGA0EO, zzq.CREATOR);
                    break;
                case 6:
                    zznVarArr = (zzn[]) yp21t1.MY3jR.oyaOvpOs(parcel, iGA0EO, zzn.CREATOR);
                    break;
                case 7:
                    strArrJAM6dcNA = yp21t1.MY3jR.jAM6dcNA(parcel, iGA0EO);
                    break;
                case 8:
                    zziVarArr = (zzi[]) yp21t1.MY3jR.oyaOvpOs(parcel, iGA0EO, zzi.CREATOR);
                    break;
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new zzl(zzpVar, strRJCQt16, strRJCQt17, zzqVarArr, zznVarArr, strArrJAM6dcNA, zziVarArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzl[i10];
    }
}
