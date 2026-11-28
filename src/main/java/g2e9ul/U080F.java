package g2e9ul;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationSettingsRequest;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class U080F implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        boolean zC1pvtY = false;
        ArrayList arrayListN84TFkA9 = null;
        boolean zC1pvtY2 = false;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            int iSMxPLer = yp21t1.MY3jR.sMxPLer(iGA0EO);
            if (iSMxPLer == 1) {
                arrayListN84TFkA9 = yp21t1.MY3jR.n84TFkA9(parcel, iGA0EO, LocationRequest.CREATOR);
            } else if (iSMxPLer == 2) {
                zC1pvtY = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
            } else if (iSMxPLer != 3) {
                yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
            } else {
                zC1pvtY2 = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new LocationSettingsRequest(arrayListN84TFkA9, zC1pvtY, zC1pvtY2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new LocationSettingsRequest[i10];
    }
}
