package com.google.android.gms.internal.time;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class DbVfpSJ implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        zzg zzgVar = null;
        zzi zziVar = null;
        zzo zzoVar = null;
        ArrayList arrayListN84TFkA9 = null;
        ArrayList arrayListN84TFkA10 = null;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            int iSMxPLer = yp21t1.MY3jR.sMxPLer(iGA0EO);
            if (iSMxPLer == 1) {
                zzgVar = (zzg) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzg.CREATOR);
            } else if (iSMxPLer == 2) {
                zziVar = (zzi) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzi.CREATOR);
            } else if (iSMxPLer == 3) {
                zzoVar = (zzo) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzo.CREATOR);
            } else if (iSMxPLer == 4) {
                arrayListN84TFkA9 = yp21t1.MY3jR.n84TFkA9(parcel, iGA0EO, zzm.CREATOR);
            } else if (iSMxPLer != 5) {
                yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
            } else {
                arrayListN84TFkA10 = yp21t1.MY3jR.n84TFkA9(parcel, iGA0EO, zzm.CREATOR);
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new zzq(zzgVar, zziVar, zzoVar, arrayListN84TFkA9, arrayListN84TFkA10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzq[i10];
    }
}
