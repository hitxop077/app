package g2e9ul;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.zzal;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Lx1jI implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        boolean zC1pvtY = false;
        zzal[] zzalVarArr = null;
        long jD3penA = 0;
        int iZ3luKc = 1;
        int iZ3luKc2 = 1;
        int iZ3luKc3 = 1000;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            switch (yp21t1.MY3jR.sMxPLer(iGA0EO)) {
                case 1:
                    iZ3luKc = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 2:
                    iZ3luKc2 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 3:
                    jD3penA = yp21t1.MY3jR.d3penA(parcel, iGA0EO);
                    break;
                case 4:
                    iZ3luKc3 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 5:
                    zzalVarArr = (zzal[]) yp21t1.MY3jR.oyaOvpOs(parcel, iGA0EO, zzal.CREATOR);
                    break;
                case 6:
                    zC1pvtY = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new LocationAvailability(iZ3luKc3, iZ3luKc, iZ3luKc2, jD3penA, zzalVarArr, zC1pvtY);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new LocationAvailability[i10];
    }
}
