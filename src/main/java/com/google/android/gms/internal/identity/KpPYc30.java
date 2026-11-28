package com.google.android.gms.internal.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import java.util.ArrayList;
import yp21t1.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class KpPYc30 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = MY3jR.aNB31q(parcel);
        String strRJCQt16 = null;
        String strRJCQt17 = null;
        String strRJCQt18 = null;
        ArrayList arrayListN84TFkA9 = null;
        ClientIdentity clientIdentity = null;
        int iZ3luKc = 0;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = MY3jR.gA0EO(parcel);
            int iSMxPLer = MY3jR.sMxPLer(iGA0EO);
            if (iSMxPLer == 1) {
                iZ3luKc = MY3jR.z3luKc(parcel, iGA0EO);
            } else if (iSMxPLer == 3) {
                strRJCQt16 = MY3jR.rJCQt16(parcel, iGA0EO);
            } else if (iSMxPLer == 4) {
                strRJCQt17 = MY3jR.rJCQt16(parcel, iGA0EO);
            } else if (iSMxPLer == 6) {
                strRJCQt18 = MY3jR.rJCQt16(parcel, iGA0EO);
            } else if (iSMxPLer == 7) {
                clientIdentity = (ClientIdentity) MY3jR.mTWLV(parcel, iGA0EO, ClientIdentity.CREATOR);
            } else if (iSMxPLer != 8) {
                MY3jR.ydGaB1bU(parcel, iGA0EO);
            } else {
                arrayListN84TFkA9 = MY3jR.n84TFkA9(parcel, iGA0EO, Feature.CREATOR);
            }
        }
        MY3jR.bsO5Vo(parcel, iANB31q);
        return new ClientIdentity(iZ3luKc, strRJCQt16, strRJCQt17, strRJCQt18, arrayListN84TFkA9, clientIdentity);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new ClientIdentity[i10];
    }
}
