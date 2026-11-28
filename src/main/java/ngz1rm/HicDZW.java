package ngz1rm;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.GroundOverlayOptions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HicDZW implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        IBinder iBinderFk0tr = null;
        LatLng latLng = null;
        LatLngBounds latLngBounds = null;
        float fWtGiK9b = 0.0f;
        float fWtGiK9b2 = 0.0f;
        float fWtGiK9b3 = 0.0f;
        float fWtGiK9b4 = 0.0f;
        float fWtGiK9b5 = 0.0f;
        float fWtGiK9b6 = 0.0f;
        float fWtGiK9b7 = 0.0f;
        boolean zC1pvtY = false;
        boolean zC1pvtY2 = false;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            switch (yp21t1.MY3jR.sMxPLer(iGA0EO)) {
                case 2:
                    iBinderFk0tr = yp21t1.MY3jR.fk0tr(parcel, iGA0EO);
                    break;
                case 3:
                    latLng = (LatLng) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, LatLng.CREATOR);
                    break;
                case 4:
                    fWtGiK9b = yp21t1.MY3jR.wtGiK9b(parcel, iGA0EO);
                    break;
                case 5:
                    fWtGiK9b2 = yp21t1.MY3jR.wtGiK9b(parcel, iGA0EO);
                    break;
                case 6:
                    latLngBounds = (LatLngBounds) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, LatLngBounds.CREATOR);
                    break;
                case 7:
                    fWtGiK9b3 = yp21t1.MY3jR.wtGiK9b(parcel, iGA0EO);
                    break;
                case 8:
                    fWtGiK9b4 = yp21t1.MY3jR.wtGiK9b(parcel, iGA0EO);
                    break;
                case 9:
                    zC1pvtY = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 10:
                    fWtGiK9b5 = yp21t1.MY3jR.wtGiK9b(parcel, iGA0EO);
                    break;
                case 11:
                    fWtGiK9b6 = yp21t1.MY3jR.wtGiK9b(parcel, iGA0EO);
                    break;
                case 12:
                    fWtGiK9b7 = yp21t1.MY3jR.wtGiK9b(parcel, iGA0EO);
                    break;
                case 13:
                    zC1pvtY2 = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new GroundOverlayOptions(iBinderFk0tr, latLng, fWtGiK9b, fWtGiK9b2, latLngBounds, fWtGiK9b3, fWtGiK9b4, zC1pvtY, fWtGiK9b5, fWtGiK9b6, fWtGiK9b7, zC1pvtY2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new GroundOverlayOptions[i10];
    }
}
