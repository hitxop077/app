package bcbyb2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.measurement.internal.zzp;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class OS88cG implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        String strRJCQt16 = null;
        String strRJCQt17 = null;
        String strRJCQt18 = null;
        String strRJCQt19 = null;
        String strRJCQt110 = null;
        String strRJCQt111 = null;
        String strRJCQt112 = null;
        Boolean boolEImdmIyv = null;
        ArrayList arrayListRtsRj = null;
        String strRJCQt113 = null;
        String strRJCQt114 = null;
        String strRJCQt115 = null;
        long jD3penA = 0;
        long jD3penA2 = 0;
        long jD3penA3 = 0;
        long jD3penA4 = 0;
        long jD3penA5 = 0;
        long jD3penA6 = 0;
        long jD3penA7 = 0;
        boolean zC1pvtY = true;
        boolean zC1pvtY2 = true;
        boolean zC1pvtY3 = false;
        int iZ3luKc = 0;
        boolean zC1pvtY4 = false;
        boolean zC1pvtY5 = false;
        int iZ3luKc2 = 0;
        long jD3penA8 = -2147483648L;
        String strRJCQt116 = "";
        String strRJCQt117 = strRJCQt116;
        String strRJCQt118 = strRJCQt117;
        String strRJCQt119 = strRJCQt118;
        int iZ3luKc3 = 100;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            switch (yp21t1.MY3jR.sMxPLer(iGA0EO)) {
                case 2:
                    strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 3:
                    strRJCQt17 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 4:
                    strRJCQt18 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 5:
                    strRJCQt19 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 6:
                    jD3penA = yp21t1.MY3jR.d3penA(parcel, iGA0EO);
                    break;
                case 7:
                    jD3penA2 = yp21t1.MY3jR.d3penA(parcel, iGA0EO);
                    break;
                case 8:
                    strRJCQt110 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 9:
                    zC1pvtY = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 10:
                    zC1pvtY3 = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 11:
                    jD3penA8 = yp21t1.MY3jR.d3penA(parcel, iGA0EO);
                    break;
                case 12:
                    strRJCQt111 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 13:
                    jD3penA3 = yp21t1.MY3jR.d3penA(parcel, iGA0EO);
                    break;
                case 14:
                    jD3penA4 = yp21t1.MY3jR.d3penA(parcel, iGA0EO);
                    break;
                case 15:
                    iZ3luKc = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 16:
                    zC1pvtY2 = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 17:
                case 20:
                case 33:
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
                case 18:
                    zC1pvtY4 = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 19:
                    strRJCQt112 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 21:
                    boolEImdmIyv = yp21t1.MY3jR.eImdmIyv(parcel, iGA0EO);
                    break;
                case 22:
                    jD3penA5 = yp21t1.MY3jR.d3penA(parcel, iGA0EO);
                    break;
                case 23:
                    arrayListRtsRj = yp21t1.MY3jR.rtsRj(parcel, iGA0EO);
                    break;
                case 24:
                    strRJCQt113 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 25:
                    strRJCQt116 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 26:
                    strRJCQt117 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 27:
                    strRJCQt114 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 28:
                    zC1pvtY5 = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 29:
                    jD3penA6 = yp21t1.MY3jR.d3penA(parcel, iGA0EO);
                    break;
                case 30:
                    iZ3luKc3 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 31:
                    strRJCQt118 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 32:
                    iZ3luKc2 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 34:
                    jD3penA7 = yp21t1.MY3jR.d3penA(parcel, iGA0EO);
                    break;
                case 35:
                    strRJCQt115 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 36:
                    strRJCQt119 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new zzp(strRJCQt16, strRJCQt17, strRJCQt18, strRJCQt19, jD3penA, jD3penA2, strRJCQt110, zC1pvtY, zC1pvtY3, jD3penA8, strRJCQt111, jD3penA3, jD3penA4, iZ3luKc, zC1pvtY2, zC1pvtY4, strRJCQt112, boolEImdmIyv, jD3penA5, arrayListRtsRj, strRJCQt113, strRJCQt116, strRJCQt117, strRJCQt114, zC1pvtY5, jD3penA6, iZ3luKc3, strRJCQt118, iZ3luKc2, jD3penA7, strRJCQt115, strRJCQt119);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzp[i10];
    }
}
