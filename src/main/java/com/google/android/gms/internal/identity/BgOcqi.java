package com.google.android.gms.internal.identity;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import yp21t1.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class BgOcqi implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = MY3jR.aNB31q(parcel);
        IBinder iBinderFk0tr = null;
        IBinder iBinderFk0tr2 = null;
        PendingIntent pendingIntent = null;
        String strRJCQt16 = null;
        int iZ3luKc = 0;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = MY3jR.gA0EO(parcel);
            int iSMxPLer = MY3jR.sMxPLer(iGA0EO);
            if (iSMxPLer == 1) {
                iZ3luKc = MY3jR.z3luKc(parcel, iGA0EO);
            } else if (iSMxPLer == 2) {
                iBinderFk0tr = MY3jR.fk0tr(parcel, iGA0EO);
            } else if (iSMxPLer == 3) {
                iBinderFk0tr2 = MY3jR.fk0tr(parcel, iGA0EO);
            } else if (iSMxPLer == 4) {
                pendingIntent = (PendingIntent) MY3jR.mTWLV(parcel, iGA0EO, PendingIntent.CREATOR);
            } else if (iSMxPLer != 6) {
                MY3jR.ydGaB1bU(parcel, iGA0EO);
            } else {
                strRJCQt16 = MY3jR.rJCQt16(parcel, iGA0EO);
            }
        }
        MY3jR.bsO5Vo(parcel, iANB31q);
        return new zzee(iZ3luKc, iBinderFk0tr, iBinderFk0tr2, pendingIntent, strRJCQt16);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzee[i10];
    }
}
