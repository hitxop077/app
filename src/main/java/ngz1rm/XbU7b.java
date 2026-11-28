package ngz1rm;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.VisibleRegion;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        LatLng latLng = null;
        LatLng latLng2 = null;
        LatLng latLng3 = null;
        LatLng latLng4 = null;
        LatLngBounds latLngBounds = null;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            int iSMxPLer = yp21t1.MY3jR.sMxPLer(iGA0EO);
            if (iSMxPLer == 2) {
                latLng = (LatLng) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, LatLng.CREATOR);
            } else if (iSMxPLer == 3) {
                latLng2 = (LatLng) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, LatLng.CREATOR);
            } else if (iSMxPLer == 4) {
                latLng3 = (LatLng) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, LatLng.CREATOR);
            } else if (iSMxPLer == 5) {
                latLng4 = (LatLng) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, LatLng.CREATOR);
            } else if (iSMxPLer != 6) {
                yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
            } else {
                latLngBounds = (LatLngBounds) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, LatLngBounds.CREATOR);
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new VisibleRegion(latLng, latLng2, latLng3, latLng4, latLngBounds);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new VisibleRegion[i10];
    }
}
