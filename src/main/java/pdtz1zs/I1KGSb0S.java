package pdtz1zs;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaLoadRequestData;
import com.google.android.gms.cast.SessionState;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class I1KGSb0S implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        MediaLoadRequestData mediaLoadRequestData = null;
        String strRJCQt16 = null;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            int iSMxPLer = yp21t1.MY3jR.sMxPLer(iGA0EO);
            if (iSMxPLer == 2) {
                mediaLoadRequestData = (MediaLoadRequestData) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, MediaLoadRequestData.CREATOR);
            } else if (iSMxPLer != 3) {
                yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
            } else {
                strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new SessionState(mediaLoadRequestData, mo6arccs.MY3jR.eszJ2B0a(strRJCQt16));
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new SessionState[i10];
    }
}
