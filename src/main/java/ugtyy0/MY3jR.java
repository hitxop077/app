package ugtyy0;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.places.internal.PlaceEntity;
import com.google.android.gms.location.places.internal.zzai;
import com.google.android.gms.location.places.internal.zzal;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        String strRJCQt16 = null;
        ArrayList arrayListQ1ORKN = null;
        String strRJCQt17 = null;
        String strRJCQt18 = null;
        String strRJCQt19 = null;
        ArrayList arrayListRtsRj = null;
        LatLng latLng = null;
        LatLngBounds latLngBounds = null;
        String strRJCQt110 = null;
        Uri uri = null;
        zzal zzalVar = null;
        zzai zzaiVar = null;
        String strRJCQt111 = null;
        float fWtGiK9b = 0.0f;
        float fWtGiK9b2 = 0.0f;
        boolean zC1pvtY = false;
        int iZ3luKc = 0;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            switch (yp21t1.MY3jR.sMxPLer(iGA0EO)) {
                case 1:
                    strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 2:
                case 3:
                case 12:
                case 13:
                case 16:
                case 18:
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
                case 4:
                    latLng = (LatLng) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, LatLng.CREATOR);
                    break;
                case 5:
                    fWtGiK9b = yp21t1.MY3jR.wtGiK9b(parcel, iGA0EO);
                    break;
                case 6:
                    latLngBounds = (LatLngBounds) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, LatLngBounds.CREATOR);
                    break;
                case 7:
                    strRJCQt110 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 8:
                    uri = (Uri) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, Uri.CREATOR);
                    break;
                case 9:
                    zC1pvtY = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 10:
                    fWtGiK9b2 = yp21t1.MY3jR.wtGiK9b(parcel, iGA0EO);
                    break;
                case 11:
                    iZ3luKc = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 14:
                    strRJCQt18 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 15:
                    strRJCQt19 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 17:
                    arrayListRtsRj = yp21t1.MY3jR.rtsRj(parcel, iGA0EO);
                    break;
                case 19:
                    strRJCQt17 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 20:
                    arrayListQ1ORKN = yp21t1.MY3jR.q1ORKN(parcel, iGA0EO);
                    break;
                case 21:
                    zzalVar = (zzal) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzal.CREATOR);
                    break;
                case 22:
                    zzaiVar = (zzai) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzai.CREATOR);
                    break;
                case 23:
                    strRJCQt111 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new PlaceEntity(strRJCQt16, arrayListQ1ORKN, strRJCQt17, strRJCQt18, strRJCQt19, arrayListRtsRj, latLng, fWtGiK9b, latLngBounds, strRJCQt110, uri, zC1pvtY, fWtGiK9b2, iZ3luKc, zzalVar, zzaiVar, strRJCQt111);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new PlaceEntity[i10];
    }
}
