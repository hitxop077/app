package uchv3v;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.zzr;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class EY5bX implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        long jD3penA = -1;
        boolean zC1pvtY = false;
        int iZ3luKc = 0;
        int iZ3luKc2 = 0;
        String strRJCQt16 = null;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            int iSMxPLer = yp21t1.MY3jR.sMxPLer(iGA0EO);
            if (iSMxPLer == 1) {
                zC1pvtY = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
            } else if (iSMxPLer == 2) {
                strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
            } else if (iSMxPLer == 3) {
                iZ3luKc = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
            } else if (iSMxPLer == 4) {
                iZ3luKc2 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
            } else if (iSMxPLer != 5) {
                yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
            } else {
                jD3penA = yp21t1.MY3jR.d3penA(parcel, iGA0EO);
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new zzr(zC1pvtY, strRJCQt16, iZ3luKc, iZ3luKc2, jD3penA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzr[i10];
    }
}
