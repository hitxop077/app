package p459p;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.appindexing.internal.Thing;
import com.google.firebase.appindexing.internal.zzac;
import yp21t1.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = MY3jR.aNB31q(parcel);
        int iZ3luKc = 0;
        Bundle bundleOsx7Pl0E = null;
        zzac zzacVar = null;
        String strRJCQt16 = null;
        String strRJCQt17 = null;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = MY3jR.gA0EO(parcel);
            int iSMxPLer = MY3jR.sMxPLer(iGA0EO);
            if (iSMxPLer == 1) {
                bundleOsx7Pl0E = MY3jR.osx7Pl0E(parcel, iGA0EO);
            } else if (iSMxPLer == 2) {
                zzacVar = (zzac) MY3jR.mTWLV(parcel, iGA0EO, zzac.CREATOR);
            } else if (iSMxPLer == 3) {
                strRJCQt16 = MY3jR.rJCQt16(parcel, iGA0EO);
            } else if (iSMxPLer == 4) {
                strRJCQt17 = MY3jR.rJCQt16(parcel, iGA0EO);
            } else if (iSMxPLer != 1000) {
                MY3jR.ydGaB1bU(parcel, iGA0EO);
            } else {
                iZ3luKc = MY3jR.z3luKc(parcel, iGA0EO);
            }
        }
        MY3jR.bsO5Vo(parcel, iANB31q);
        return new Thing(iZ3luKc, bundleOsx7Pl0E, zzacVar, strRJCQt16, strRJCQt17);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int i10) {
        return new Thing[i10];
    }
}
