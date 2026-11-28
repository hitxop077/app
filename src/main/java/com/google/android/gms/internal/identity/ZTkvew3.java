package com.google.android.gms.internal.identity;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import yp21t1.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ZTkvew3 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = MY3jR.aNB31q(parcel);
        String strRJCQt16 = "";
        ArrayList arrayListRtsRj = null;
        PendingIntent pendingIntent = null;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = MY3jR.gA0EO(parcel);
            int iSMxPLer = MY3jR.sMxPLer(iGA0EO);
            if (iSMxPLer == 1) {
                arrayListRtsRj = MY3jR.rtsRj(parcel, iGA0EO);
            } else if (iSMxPLer == 2) {
                pendingIntent = (PendingIntent) MY3jR.mTWLV(parcel, iGA0EO, PendingIntent.CREATOR);
            } else if (iSMxPLer != 3) {
                MY3jR.ydGaB1bU(parcel, iGA0EO);
            } else {
                strRJCQt16 = MY3jR.rJCQt16(parcel, iGA0EO);
            }
        }
        MY3jR.bsO5Vo(parcel, iANB31q);
        return new zzem(arrayListRtsRj, pendingIntent, strRJCQt16);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzem[i10];
    }
}
