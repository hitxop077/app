package bcbyb2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.measurement.internal.zznk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ZEKVV implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        String strRJCQt16 = null;
        long jD3penA = 0;
        int iZ3luKc = 0;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            int iSMxPLer = yp21t1.MY3jR.sMxPLer(iGA0EO);
            if (iSMxPLer == 1) {
                strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
            } else if (iSMxPLer == 2) {
                jD3penA = yp21t1.MY3jR.d3penA(parcel, iGA0EO);
            } else if (iSMxPLer != 3) {
                yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
            } else {
                iZ3luKc = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new zznk(strRJCQt16, jD3penA, iZ3luKc);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zznk[i10];
    }
}
