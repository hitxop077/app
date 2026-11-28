package com.google.android.gms.internal.icing;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JnxaAci implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        String strRJCQt16 = null;
        String strRJCQt17 = null;
        String strRJCQt18 = null;
        zzm[] zzmVarArr = null;
        String strRJCQt19 = null;
        zzu zzuVar = null;
        boolean zC1pvtY = false;
        boolean zC1pvtY2 = false;
        int iZ3luKc = 1;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            int iSMxPLer = yp21t1.MY3jR.sMxPLer(iGA0EO);
            if (iSMxPLer == 11) {
                strRJCQt19 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
            } else if (iSMxPLer != 12) {
                switch (iSMxPLer) {
                    case 1:
                        strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                        break;
                    case 2:
                        strRJCQt17 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                        break;
                    case 3:
                        zC1pvtY = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                        break;
                    case 4:
                        iZ3luKc = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                        break;
                    case 5:
                        zC1pvtY2 = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                        break;
                    case 6:
                        strRJCQt18 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                        break;
                    case 7:
                        zzmVarArr = (zzm[]) yp21t1.MY3jR.oyaOvpOs(parcel, iGA0EO, zzm.CREATOR);
                        break;
                    default:
                        yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                        break;
                }
            } else {
                zzuVar = (zzu) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzu.CREATOR);
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new zzs(strRJCQt16, strRJCQt17, zC1pvtY, iZ3luKc, zC1pvtY2, strRJCQt18, zzmVarArr, strRJCQt19, zzuVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int i10) {
        return new zzs[i10];
    }
}
