package com.google.android.gms.internal.mlkit_vision_text_common;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VAi7Yi implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        int iZ3luKc = 0;
        boolean zC1pvtY = false;
        int iZ3luKc2 = 0;
        int iZ3luKc3 = 0;
        zzr[] zzrVarArr = null;
        zzf zzfVar = null;
        zzf zzfVar2 = null;
        zzf zzfVar3 = null;
        String strRJCQt16 = null;
        String strRJCQt17 = null;
        float fWtGiK9b = 0.0f;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            switch (yp21t1.MY3jR.sMxPLer(iGA0EO)) {
                case 2:
                    zzrVarArr = (zzr[]) yp21t1.MY3jR.oyaOvpOs(parcel, iGA0EO, zzr.CREATOR);
                    break;
                case 3:
                    zzfVar = (zzf) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzf.CREATOR);
                    break;
                case 4:
                    zzfVar2 = (zzf) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzf.CREATOR);
                    break;
                case 5:
                    zzfVar3 = (zzf) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzf.CREATOR);
                    break;
                case 6:
                    strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 7:
                    fWtGiK9b = yp21t1.MY3jR.wtGiK9b(parcel, iGA0EO);
                    break;
                case 8:
                    strRJCQt17 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 9:
                    iZ3luKc = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 10:
                    zC1pvtY = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 11:
                    iZ3luKc2 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 12:
                    iZ3luKc3 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new zzl(zzrVarArr, zzfVar, zzfVar2, zzfVar3, strRJCQt16, fWtGiK9b, strRJCQt17, iZ3luKc, zC1pvtY, iZ3luKc2, iZ3luKc3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzl[i10];
    }
}
