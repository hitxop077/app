package com.google.android.gms.internal.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.location.LocationRequest;
import java.util.ArrayList;
import yp21t1.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class FsJiNjAN implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = MY3jR.aNB31q(parcel);
        long jD3penA = Long.MAX_VALUE;
        LocationRequest locationRequest = null;
        ArrayList arrayListN84TFkA9 = null;
        String strRJCQt16 = null;
        boolean zC1pvtY = false;
        boolean zC1pvtY2 = false;
        boolean zC1pvtY3 = false;
        boolean zC1pvtY4 = false;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = MY3jR.gA0EO(parcel);
            int iSMxPLer = MY3jR.sMxPLer(iGA0EO);
            if (iSMxPLer == 1) {
                locationRequest = (LocationRequest) MY3jR.mTWLV(parcel, iGA0EO, LocationRequest.CREATOR);
            } else if (iSMxPLer == 5) {
                arrayListN84TFkA9 = MY3jR.n84TFkA9(parcel, iGA0EO, ClientIdentity.CREATOR);
            } else if (iSMxPLer == 8) {
                zC1pvtY = MY3jR.c1pvtY(parcel, iGA0EO);
            } else if (iSMxPLer != 9) {
                switch (iSMxPLer) {
                    case 11:
                        zC1pvtY3 = MY3jR.c1pvtY(parcel, iGA0EO);
                        break;
                    case 12:
                        zC1pvtY4 = MY3jR.c1pvtY(parcel, iGA0EO);
                        break;
                    case 13:
                        strRJCQt16 = MY3jR.rJCQt16(parcel, iGA0EO);
                        break;
                    case 14:
                        jD3penA = MY3jR.d3penA(parcel, iGA0EO);
                        break;
                    default:
                        MY3jR.ydGaB1bU(parcel, iGA0EO);
                        break;
                }
            } else {
                zC1pvtY2 = MY3jR.c1pvtY(parcel, iGA0EO);
            }
        }
        MY3jR.bsO5Vo(parcel, iANB31q);
        return new zzeg(locationRequest, arrayListN84TFkA9, zC1pvtY, zC1pvtY2, zC1pvtY3, zC1pvtY4, strRJCQt16, jD3penA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzeg[i10];
    }
}
