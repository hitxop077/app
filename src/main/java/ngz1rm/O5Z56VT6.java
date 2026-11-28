package ngz1rm;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.StreetViewPanoramaCamera;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class O5Z56VT6 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        float fWtGiK9b = 0.0f;
        float fWtGiK9b2 = 0.0f;
        float fWtGiK9b3 = 0.0f;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            int iSMxPLer = yp21t1.MY3jR.sMxPLer(iGA0EO);
            if (iSMxPLer == 2) {
                fWtGiK9b = yp21t1.MY3jR.wtGiK9b(parcel, iGA0EO);
            } else if (iSMxPLer == 3) {
                fWtGiK9b2 = yp21t1.MY3jR.wtGiK9b(parcel, iGA0EO);
            } else if (iSMxPLer != 4) {
                yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
            } else {
                fWtGiK9b3 = yp21t1.MY3jR.wtGiK9b(parcel, iGA0EO);
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new StreetViewPanoramaCamera(fWtGiK9b, fWtGiK9b2, fWtGiK9b3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new StreetViewPanoramaCamera[i10];
    }
}
