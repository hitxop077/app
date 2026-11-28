package p3rp13dp;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.BitmapTeleporter;
import com.google.android.gms.location.places.PlacePhotoResult;

/* JADX INFO: loaded from: classes8.dex */
public final class GU39Hcg implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        Status status = null;
        BitmapTeleporter bitmapTeleporter = null;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            int iSMxPLer = yp21t1.MY3jR.sMxPLer(iGA0EO);
            if (iSMxPLer == 1) {
                status = (Status) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, Status.CREATOR);
            } else if (iSMxPLer != 2) {
                yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
            } else {
                bitmapTeleporter = (BitmapTeleporter) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, BitmapTeleporter.CREATOR);
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new PlacePhotoResult(status, bitmapTeleporter);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new PlacePhotoResult[i10];
    }
}
