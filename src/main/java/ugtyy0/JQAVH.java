package ugtyy0;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.places.internal.zzan;
import com.google.android.gms.location.places.internal.zzao;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public final class JQAVH implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        int iZ3luKc = 0;
        int iZ3luKc2 = 0;
        int iZ3luKc3 = 0;
        int iZ3luKc4 = 0;
        int iZ3luKc5 = 0;
        int iZ3luKc6 = 0;
        ArrayList arrayListN84TFkA9 = null;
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
                    iZ3luKc3 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 4:
                    iZ3luKc4 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 5:
                    iZ3luKc5 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 6:
                    iZ3luKc6 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 7:
                    arrayListN84TFkA9 = yp21t1.MY3jR.n84TFkA9(parcel, iGA0EO, zzao.CREATOR);
                    break;
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new zzan(iZ3luKc, iZ3luKc2, iZ3luKc3, iZ3luKc4, iZ3luKc5, iZ3luKc6, arrayListN84TFkA9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzan[i10];
    }
}
