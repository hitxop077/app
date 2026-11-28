package g2e9ul;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.internal.identity.ClientIdentity;
import com.google.android.gms.location.LocationRequest;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class VVpVRy implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        WorkSource workSource = new WorkSource();
        ClientIdentity clientIdentity = null;
        boolean zC1pvtY = false;
        int iZ3luKc = 0;
        int iZ3luKc2 = 0;
        boolean zC1pvtY2 = false;
        long jD3penA = -1;
        float fWtGiK9b = 0.0f;
        int iZ3luKc3 = Integer.MAX_VALUE;
        long jD3penA2 = Long.MAX_VALUE;
        long jD3penA3 = Long.MAX_VALUE;
        long jD3penA4 = 0;
        long jD3penA5 = 600000;
        long jD3penA6 = 3600000;
        int iZ3luKc4 = 102;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            switch (yp21t1.MY3jR.sMxPLer(iGA0EO)) {
                case 1:
                    iZ3luKc4 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 2:
                    jD3penA6 = yp21t1.MY3jR.d3penA(parcel, iGA0EO);
                    break;
                case 3:
                    jD3penA5 = yp21t1.MY3jR.d3penA(parcel, iGA0EO);
                    break;
                case 4:
                case 14:
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
                case 5:
                    jD3penA2 = yp21t1.MY3jR.d3penA(parcel, iGA0EO);
                    break;
                case 6:
                    iZ3luKc3 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 7:
                    fWtGiK9b = yp21t1.MY3jR.wtGiK9b(parcel, iGA0EO);
                    break;
                case 8:
                    jD3penA4 = yp21t1.MY3jR.d3penA(parcel, iGA0EO);
                    break;
                case 9:
                    zC1pvtY = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 10:
                    jD3penA3 = yp21t1.MY3jR.d3penA(parcel, iGA0EO);
                    break;
                case 11:
                    jD3penA = yp21t1.MY3jR.d3penA(parcel, iGA0EO);
                    break;
                case 12:
                    iZ3luKc = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 13:
                    iZ3luKc2 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 15:
                    zC1pvtY2 = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 16:
                    workSource = (WorkSource) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, WorkSource.CREATOR);
                    break;
                case 17:
                    clientIdentity = (ClientIdentity) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, ClientIdentity.CREATOR);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new LocationRequest(iZ3luKc4, jD3penA6, jD3penA5, jD3penA4, jD3penA2, jD3penA3, iZ3luKc3, fWtGiK9b, zC1pvtY, jD3penA, iZ3luKc, iZ3luKc2, zC1pvtY2, workSource, clientIdentity);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new LocationRequest[i10];
    }
}
