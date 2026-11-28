package g2e9ul;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.LocationSettingsResult;
import com.google.android.gms.location.LocationSettingsStates;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VI3TfJlk implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        Status status = null;
        LocationSettingsStates locationSettingsStates = null;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            int iSMxPLer = yp21t1.MY3jR.sMxPLer(iGA0EO);
            if (iSMxPLer == 1) {
                status = (Status) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, Status.CREATOR);
            } else if (iSMxPLer != 2) {
                yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
            } else {
                locationSettingsStates = (LocationSettingsStates) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, LocationSettingsStates.CREATOR);
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new LocationSettingsResult(status, locationSettingsStates);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new LocationSettingsResult[i10];
    }
}
