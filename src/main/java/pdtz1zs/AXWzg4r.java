package pdtz1zs;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.AdBreakInfo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AXWzg4r implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        long jD3penA = 0;
        long jD3penA2 = 0;
        String strRJCQt16 = null;
        String[] strArrJAM6dcNA = null;
        boolean zC1pvtY = false;
        boolean zC1pvtY2 = false;
        boolean zC1pvtY3 = false;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            switch (yp21t1.MY3jR.sMxPLer(iGA0EO)) {
                case 2:
                    jD3penA = yp21t1.MY3jR.d3penA(parcel, iGA0EO);
                    break;
                case 3:
                    strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 4:
                    jD3penA2 = yp21t1.MY3jR.d3penA(parcel, iGA0EO);
                    break;
                case 5:
                    zC1pvtY = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 6:
                    strArrJAM6dcNA = yp21t1.MY3jR.jAM6dcNA(parcel, iGA0EO);
                    break;
                case 7:
                    zC1pvtY2 = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 8:
                    zC1pvtY3 = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new AdBreakInfo(jD3penA, strRJCQt16, jD3penA2, zC1pvtY, strArrJAM6dcNA, zC1pvtY2, zC1pvtY3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new AdBreakInfo[i10];
    }
}
