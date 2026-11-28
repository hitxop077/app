package com.google.android.gms.internal.time;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MwFCYRl implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        zzg zzgVar = null;
        zzg zzgVar2 = null;
        zzg zzgVar3 = null;
        zzg zzgVar4 = null;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            int iSMxPLer = yp21t1.MY3jR.sMxPLer(iGA0EO);
            if (iSMxPLer == 1) {
                zzgVar = (zzg) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzg.CREATOR);
            } else if (iSMxPLer == 2) {
                zzgVar2 = (zzg) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzg.CREATOR);
            } else if (iSMxPLer == 3) {
                zzgVar3 = (zzg) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzg.CREATOR);
            } else if (iSMxPLer != 4) {
                yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
            } else {
                zzgVar4 = (zzg) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzg.CREATOR);
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new zzm(zzgVar, zzgVar2, zzgVar3, zzgVar4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzm[i10];
    }
}
