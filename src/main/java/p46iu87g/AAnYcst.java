package p46iu87g;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        byte bMK94T = -1;
        byte bMK94T2 = -1;
        byte bMK94T3 = -1;
        byte bMK94T4 = -1;
        byte bMK94T5 = -1;
        byte bMK94T6 = -1;
        byte bMK94T7 = -1;
        byte bMK94T8 = -1;
        byte bMK94T9 = -1;
        byte bMK94T10 = -1;
        byte bMK94T11 = -1;
        byte bMK94T12 = -1;
        int iZ3luKc = 0;
        CameraPosition cameraPosition = null;
        Float fJdF33N = null;
        Float fJdF33N2 = null;
        LatLngBounds latLngBounds = null;
        Integer numEgsKh = null;
        String strRJCQt16 = null;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            switch (yp21t1.MY3jR.sMxPLer(iGA0EO)) {
                case 2:
                    bMK94T = yp21t1.MY3jR.mK94T(parcel, iGA0EO);
                    break;
                case 3:
                    bMK94T2 = yp21t1.MY3jR.mK94T(parcel, iGA0EO);
                    break;
                case 4:
                    iZ3luKc = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 5:
                    cameraPosition = (CameraPosition) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, CameraPosition.CREATOR);
                    break;
                case 6:
                    bMK94T3 = yp21t1.MY3jR.mK94T(parcel, iGA0EO);
                    break;
                case 7:
                    bMK94T4 = yp21t1.MY3jR.mK94T(parcel, iGA0EO);
                    break;
                case 8:
                    bMK94T5 = yp21t1.MY3jR.mK94T(parcel, iGA0EO);
                    break;
                case 9:
                    bMK94T6 = yp21t1.MY3jR.mK94T(parcel, iGA0EO);
                    break;
                case 10:
                    bMK94T7 = yp21t1.MY3jR.mK94T(parcel, iGA0EO);
                    break;
                case 11:
                    bMK94T8 = yp21t1.MY3jR.mK94T(parcel, iGA0EO);
                    break;
                case 12:
                    bMK94T9 = yp21t1.MY3jR.mK94T(parcel, iGA0EO);
                    break;
                case 13:
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
                case 14:
                    bMK94T10 = yp21t1.MY3jR.mK94T(parcel, iGA0EO);
                    break;
                case 15:
                    bMK94T11 = yp21t1.MY3jR.mK94T(parcel, iGA0EO);
                    break;
                case 16:
                    fJdF33N = yp21t1.MY3jR.jdF33N(parcel, iGA0EO);
                    break;
                case 17:
                    fJdF33N2 = yp21t1.MY3jR.jdF33N(parcel, iGA0EO);
                    break;
                case 18:
                    latLngBounds = (LatLngBounds) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, LatLngBounds.CREATOR);
                    break;
                case 19:
                    bMK94T12 = yp21t1.MY3jR.mK94T(parcel, iGA0EO);
                    break;
                case 20:
                    numEgsKh = yp21t1.MY3jR.egsKh(parcel, iGA0EO);
                    break;
                case 21:
                    strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new GoogleMapOptions(bMK94T, bMK94T2, iZ3luKc, cameraPosition, bMK94T3, bMK94T4, bMK94T5, bMK94T6, bMK94T7, bMK94T8, bMK94T9, bMK94T10, bMK94T11, fJdF33N, fJdF33N2, latLngBounds, bMK94T12, numEgsKh, strRJCQt16);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new GoogleMapOptions[i10];
    }
}
