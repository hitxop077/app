package yerlmh;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.TokenData;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        int iZ3luKc = 0;
        boolean zC1pvtY = false;
        boolean zC1pvtY2 = false;
        String strRJCQt16 = null;
        Long lF4bPf = null;
        ArrayList arrayListRtsRj = null;
        String strRJCQt17 = null;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            switch (yp21t1.MY3jR.sMxPLer(iGA0EO)) {
                case 1:
                    iZ3luKc = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 2:
                    strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 3:
                    lF4bPf = yp21t1.MY3jR.f4bPf(parcel, iGA0EO);
                    break;
                case 4:
                    zC1pvtY = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 5:
                    zC1pvtY2 = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 6:
                    arrayListRtsRj = yp21t1.MY3jR.rtsRj(parcel, iGA0EO);
                    break;
                case 7:
                    strRJCQt17 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new TokenData(iZ3luKc, strRJCQt16, lF4bPf, zC1pvtY, zC1pvtY2, arrayListRtsRj, strRJCQt17);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new TokenData[i10];
    }
}
