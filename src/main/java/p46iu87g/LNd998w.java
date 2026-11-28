package p46iu87g;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.StreetViewPanoramaOptions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.StreetViewPanoramaCamera;
import com.google.android.gms.maps.model.StreetViewSource;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        StreetViewPanoramaCamera streetViewPanoramaCamera = null;
        String strRJCQt16 = null;
        LatLng latLng = null;
        Integer numEgsKh = null;
        StreetViewSource streetViewSource = null;
        byte bMK94T = 0;
        byte bMK94T2 = 0;
        byte bMK94T3 = 0;
        byte bMK94T4 = 0;
        byte bMK94T5 = 0;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            switch (yp21t1.MY3jR.sMxPLer(iGA0EO)) {
                case 2:
                    streetViewPanoramaCamera = (StreetViewPanoramaCamera) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, StreetViewPanoramaCamera.CREATOR);
                    break;
                case 3:
                    strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 4:
                    latLng = (LatLng) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, LatLng.CREATOR);
                    break;
                case 5:
                    numEgsKh = yp21t1.MY3jR.egsKh(parcel, iGA0EO);
                    break;
                case 6:
                    bMK94T = yp21t1.MY3jR.mK94T(parcel, iGA0EO);
                    break;
                case 7:
                    bMK94T2 = yp21t1.MY3jR.mK94T(parcel, iGA0EO);
                    break;
                case 8:
                    bMK94T3 = yp21t1.MY3jR.mK94T(parcel, iGA0EO);
                    break;
                case 9:
                    bMK94T4 = yp21t1.MY3jR.mK94T(parcel, iGA0EO);
                    break;
                case 10:
                    bMK94T5 = yp21t1.MY3jR.mK94T(parcel, iGA0EO);
                    break;
                case 11:
                    streetViewSource = (StreetViewSource) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, StreetViewSource.CREATOR);
                    break;
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new StreetViewPanoramaOptions(streetViewPanoramaCamera, strRJCQt16, latLng, numEgsKh, bMK94T, bMK94T2, bMK94T3, bMK94T4, bMK94T5, streetViewSource);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new StreetViewPanoramaOptions[i10];
    }
}
