package ngz1rm;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.TileOverlayOptions;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        IBinder iBinderFk0tr = null;
        boolean zC1pvtY = false;
        float fWtGiK9b = 0.0f;
        float fWtGiK9b2 = 0.0f;
        boolean zC1pvtY2 = true;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            int iSMxPLer = yp21t1.MY3jR.sMxPLer(iGA0EO);
            if (iSMxPLer == 2) {
                iBinderFk0tr = yp21t1.MY3jR.fk0tr(parcel, iGA0EO);
            } else if (iSMxPLer == 3) {
                zC1pvtY = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
            } else if (iSMxPLer == 4) {
                fWtGiK9b = yp21t1.MY3jR.wtGiK9b(parcel, iGA0EO);
            } else if (iSMxPLer == 5) {
                zC1pvtY2 = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
            } else if (iSMxPLer != 6) {
                yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
            } else {
                fWtGiK9b2 = yp21t1.MY3jR.wtGiK9b(parcel, iGA0EO);
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new TileOverlayOptions(iBinderFk0tr, zC1pvtY, fWtGiK9b, zC1pvtY2, fWtGiK9b2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new TileOverlayOptions[i10];
    }
}
