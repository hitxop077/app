package p459p;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.appindexing.internal.zzac;
import yp21t1.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LksRT6 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = MY3jR.aNB31q(parcel);
        boolean zC1pvtY = false;
        int iZ3luKc = 0;
        String strRJCQt16 = null;
        Bundle bundleOsx7Pl0E = null;
        Bundle bundleOsx7Pl0E2 = null;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = MY3jR.gA0EO(parcel);
            int iSMxPLer = MY3jR.sMxPLer(iGA0EO);
            if (iSMxPLer == 1) {
                zC1pvtY = MY3jR.c1pvtY(parcel, iGA0EO);
            } else if (iSMxPLer == 2) {
                iZ3luKc = MY3jR.z3luKc(parcel, iGA0EO);
            } else if (iSMxPLer == 3) {
                strRJCQt16 = MY3jR.rJCQt16(parcel, iGA0EO);
            } else if (iSMxPLer == 4) {
                bundleOsx7Pl0E = MY3jR.osx7Pl0E(parcel, iGA0EO);
            } else if (iSMxPLer != 5) {
                MY3jR.ydGaB1bU(parcel, iGA0EO);
            } else {
                bundleOsx7Pl0E2 = MY3jR.osx7Pl0E(parcel, iGA0EO);
            }
        }
        MY3jR.bsO5Vo(parcel, iANB31q);
        return new zzac(zC1pvtY, iZ3luKc, strRJCQt16, bundleOsx7Pl0E, bundleOsx7Pl0E2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int i10) {
        return new zzac[i10];
    }
}
