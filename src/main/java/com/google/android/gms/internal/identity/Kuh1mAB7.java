package com.google.android.gms.internal.identity;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import yp21t1.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Kuh1mAB7 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = MY3jR.aNB31q(parcel);
        zzeg zzegVar = null;
        IBinder iBinderFk0tr = null;
        IBinder iBinderFk0tr2 = null;
        PendingIntent pendingIntent = null;
        IBinder iBinderFk0tr3 = null;
        String strRJCQt16 = null;
        int iZ3luKc = 1;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = MY3jR.gA0EO(parcel);
            switch (MY3jR.sMxPLer(iGA0EO)) {
                case 1:
                    iZ3luKc = MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 2:
                    zzegVar = (zzeg) MY3jR.mTWLV(parcel, iGA0EO, zzeg.CREATOR);
                    break;
                case 3:
                    iBinderFk0tr = MY3jR.fk0tr(parcel, iGA0EO);
                    break;
                case 4:
                    pendingIntent = (PendingIntent) MY3jR.mTWLV(parcel, iGA0EO, PendingIntent.CREATOR);
                    break;
                case 5:
                    iBinderFk0tr2 = MY3jR.fk0tr(parcel, iGA0EO);
                    break;
                case 6:
                    iBinderFk0tr3 = MY3jR.fk0tr(parcel, iGA0EO);
                    break;
                case 7:
                default:
                    MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
                case 8:
                    strRJCQt16 = MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
            }
        }
        MY3jR.bsO5Vo(parcel, iANB31q);
        return new zzei(iZ3luKc, zzegVar, iBinderFk0tr, iBinderFk0tr2, pendingIntent, iBinderFk0tr3, strRJCQt16);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzei[i10];
    }
}
