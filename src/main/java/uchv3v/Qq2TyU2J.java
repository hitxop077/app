package uchv3v;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.zzt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Qq2TyU2J implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        boolean zC1pvtY = false;
        String strRJCQt16 = null;
        IBinder iBinderFk0tr = null;
        boolean zC1pvtY2 = false;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            int iSMxPLer = yp21t1.MY3jR.sMxPLer(iGA0EO);
            if (iSMxPLer == 1) {
                strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
            } else if (iSMxPLer == 2) {
                iBinderFk0tr = yp21t1.MY3jR.fk0tr(parcel, iGA0EO);
            } else if (iSMxPLer == 3) {
                zC1pvtY = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
            } else if (iSMxPLer != 4) {
                yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
            } else {
                zC1pvtY2 = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new zzt(strRJCQt16, iBinderFk0tr, zC1pvtY, zC1pvtY2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzt[i10];
    }
}
