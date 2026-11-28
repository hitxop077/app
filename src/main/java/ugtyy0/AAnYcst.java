package ugtyy0;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.places.internal.zzai;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        ArrayList arrayListQ1ORKN = null;
        String strRJCQt16 = null;
        Uri uri = null;
        float fWtGiK9b = 0.0f;
        int iZ3luKc = 0;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            int iSMxPLer = yp21t1.MY3jR.sMxPLer(iGA0EO);
            if (iSMxPLer == 1) {
                arrayListQ1ORKN = yp21t1.MY3jR.q1ORKN(parcel, iGA0EO);
            } else if (iSMxPLer == 2) {
                strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
            } else if (iSMxPLer == 3) {
                uri = (Uri) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, Uri.CREATOR);
            } else if (iSMxPLer == 4) {
                fWtGiK9b = yp21t1.MY3jR.wtGiK9b(parcel, iGA0EO);
            } else if (iSMxPLer != 5) {
                yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
            } else {
                iZ3luKc = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new zzai(arrayListQ1ORKN, strRJCQt16, uri, fWtGiK9b, iZ3luKc);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzai[i10];
    }
}
