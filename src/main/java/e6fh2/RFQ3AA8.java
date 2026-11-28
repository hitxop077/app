package e6fh2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.stats.WakeLockEvent;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        int iZ3luKc = 0;
        int iZ3luKc2 = 0;
        int iZ3luKc3 = 0;
        int iZ3luKc4 = 0;
        boolean zC1pvtY = false;
        String strRJCQt16 = null;
        ArrayList arrayListRtsRj = null;
        String strRJCQt17 = null;
        String strRJCQt18 = null;
        String strRJCQt19 = null;
        String strRJCQt110 = null;
        long jD3penA = 0;
        long jD3penA2 = 0;
        long jD3penA3 = 0;
        float fWtGiK9b = 0.0f;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            switch (yp21t1.MY3jR.sMxPLer(iGA0EO)) {
                case 1:
                    iZ3luKc = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 2:
                    jD3penA = yp21t1.MY3jR.d3penA(parcel, iGA0EO);
                    break;
                case 3:
                case 7:
                case 9:
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
                case 4:
                    strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 5:
                    iZ3luKc3 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 6:
                    arrayListRtsRj = yp21t1.MY3jR.rtsRj(parcel, iGA0EO);
                    break;
                case 8:
                    jD3penA2 = yp21t1.MY3jR.d3penA(parcel, iGA0EO);
                    break;
                case 10:
                    strRJCQt18 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 11:
                    iZ3luKc2 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 12:
                    strRJCQt17 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 13:
                    strRJCQt19 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 14:
                    iZ3luKc4 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 15:
                    fWtGiK9b = yp21t1.MY3jR.wtGiK9b(parcel, iGA0EO);
                    break;
                case 16:
                    jD3penA3 = yp21t1.MY3jR.d3penA(parcel, iGA0EO);
                    break;
                case 17:
                    strRJCQt110 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 18:
                    zC1pvtY = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new WakeLockEvent(iZ3luKc, jD3penA, iZ3luKc2, strRJCQt16, iZ3luKc3, arrayListRtsRj, strRJCQt17, jD3penA2, iZ3luKc4, strRJCQt18, strRJCQt19, fWtGiK9b, jD3penA3, strRJCQt110, zC1pvtY);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new WakeLockEvent[i10];
    }
}
