package f5zilcb;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.zav;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class QChIE25g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        int iZ3luKc = 0;
        boolean zC1pvtY = false;
        boolean zC1pvtY2 = false;
        IBinder iBinderFk0tr = null;
        ConnectionResult connectionResult = null;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            int iSMxPLer = yp21t1.MY3jR.sMxPLer(iGA0EO);
            if (iSMxPLer == 1) {
                iZ3luKc = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
            } else if (iSMxPLer == 2) {
                iBinderFk0tr = yp21t1.MY3jR.fk0tr(parcel, iGA0EO);
            } else if (iSMxPLer == 3) {
                connectionResult = (ConnectionResult) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, ConnectionResult.CREATOR);
            } else if (iSMxPLer == 4) {
                zC1pvtY = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
            } else if (iSMxPLer != 5) {
                yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
            } else {
                zC1pvtY2 = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new zav(iZ3luKc, iBinderFk0tr, connectionResult, zC1pvtY, zC1pvtY2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zav[i10];
    }
}
