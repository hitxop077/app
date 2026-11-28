package com.google.android.gms.internal.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import yp21t1.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class CPitRVD implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = MY3jR.aNB31q(parcel);
        Status status = null;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = MY3jR.gA0EO(parcel);
            if (MY3jR.sMxPLer(iGA0EO) != 1) {
                MY3jR.ydGaB1bU(parcel, iGA0EO);
            } else {
                status = (Status) MY3jR.mTWLV(parcel, iGA0EO, Status.CREATOR);
            }
        }
        MY3jR.bsO5Vo(parcel, iANB31q);
        return new zzl(status);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzl[i10];
    }
}
