package ngz1rm;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VVpVRy implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        LatLng latLng = null;
        String strRJCQt16 = null;
        String strRJCQt17 = null;
        IBinder iBinderFk0tr = null;
        float fWtGiK9b = 0.0f;
        float fWtGiK9b2 = 0.0f;
        float fWtGiK9b3 = 0.0f;
        float fWtGiK9b4 = 0.0f;
        float fWtGiK9b5 = 0.0f;
        boolean zC1pvtY = false;
        boolean zC1pvtY2 = false;
        boolean zC1pvtY3 = false;
        float fWtGiK9b6 = 0.5f;
        float fWtGiK9b7 = 1.0f;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            switch (yp21t1.MY3jR.sMxPLer(iGA0EO)) {
                case 2:
                    latLng = (LatLng) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, LatLng.CREATOR);
                    break;
                case 3:
                    strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 4:
                    strRJCQt17 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 5:
                    iBinderFk0tr = yp21t1.MY3jR.fk0tr(parcel, iGA0EO);
                    break;
                case 6:
                    fWtGiK9b = yp21t1.MY3jR.wtGiK9b(parcel, iGA0EO);
                    break;
                case 7:
                    fWtGiK9b2 = yp21t1.MY3jR.wtGiK9b(parcel, iGA0EO);
                    break;
                case 8:
                    zC1pvtY = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 9:
                    zC1pvtY2 = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 10:
                    zC1pvtY3 = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 11:
                    fWtGiK9b3 = yp21t1.MY3jR.wtGiK9b(parcel, iGA0EO);
                    break;
                case 12:
                    fWtGiK9b6 = yp21t1.MY3jR.wtGiK9b(parcel, iGA0EO);
                    break;
                case 13:
                    fWtGiK9b4 = yp21t1.MY3jR.wtGiK9b(parcel, iGA0EO);
                    break;
                case 14:
                    fWtGiK9b7 = yp21t1.MY3jR.wtGiK9b(parcel, iGA0EO);
                    break;
                case 15:
                    fWtGiK9b5 = yp21t1.MY3jR.wtGiK9b(parcel, iGA0EO);
                    break;
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new MarkerOptions(latLng, strRJCQt16, strRJCQt17, iBinderFk0tr, fWtGiK9b, fWtGiK9b2, zC1pvtY, zC1pvtY2, zC1pvtY3, fWtGiK9b3, fWtGiK9b6, fWtGiK9b4, fWtGiK9b7, fWtGiK9b5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new MarkerOptions[i10];
    }
}
