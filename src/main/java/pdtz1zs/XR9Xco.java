package pdtz1zs;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaError;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XR9Xco implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iGA0EO;
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        String strRJCQt16 = null;
        long jD3penA = 0;
        String strRJCQt17 = null;
        Integer numEgsKh = null;
        String strRJCQt18 = null;
        while (true) {
            long j10 = jD3penA;
            while (true) {
                if (parcel.dataPosition() >= iANB31q) {
                    yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
                    return new MediaError(strRJCQt17, j10, numEgsKh, strRJCQt18, mo6arccs.MY3jR.eszJ2B0a(strRJCQt16));
                }
                iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
                int iSMxPLer = yp21t1.MY3jR.sMxPLer(iGA0EO);
                if (iSMxPLer == 2) {
                    strRJCQt17 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                } else if (iSMxPLer != 3) {
                    if (iSMxPLer == 4) {
                        numEgsKh = yp21t1.MY3jR.egsKh(parcel, iGA0EO);
                    } else if (iSMxPLer == 5) {
                        strRJCQt18 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    } else if (iSMxPLer != 6) {
                        yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    } else {
                        strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    }
                }
            }
            jD3penA = yp21t1.MY3jR.d3penA(parcel, iGA0EO);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new MediaError[i10];
    }
}
