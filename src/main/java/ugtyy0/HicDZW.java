package ugtyy0;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.places.internal.zzb;
import com.google.android.gms.location.places.internal.zzc;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public final class HicDZW implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        String strRJCQt16 = null;
        ArrayList arrayListQ1ORKN = null;
        String strRJCQt17 = null;
        ArrayList arrayListN84TFkA9 = null;
        String strRJCQt18 = null;
        ArrayList arrayListN84TFkA10 = null;
        String strRJCQt19 = null;
        ArrayList arrayListN84TFkA11 = null;
        int iZ3luKc = 0;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            switch (yp21t1.MY3jR.sMxPLer(iGA0EO)) {
                case 1:
                    strRJCQt17 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 2:
                    strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 3:
                    arrayListQ1ORKN = yp21t1.MY3jR.q1ORKN(parcel, iGA0EO);
                    break;
                case 4:
                    arrayListN84TFkA9 = yp21t1.MY3jR.n84TFkA9(parcel, iGA0EO, zzb.CREATOR);
                    break;
                case 5:
                    iZ3luKc = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 6:
                    strRJCQt18 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 7:
                    arrayListN84TFkA10 = yp21t1.MY3jR.n84TFkA9(parcel, iGA0EO, zzb.CREATOR);
                    break;
                case 8:
                    strRJCQt19 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 9:
                    arrayListN84TFkA11 = yp21t1.MY3jR.n84TFkA9(parcel, iGA0EO, zzb.CREATOR);
                    break;
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new zzc(strRJCQt16, arrayListQ1ORKN, iZ3luKc, strRJCQt17, arrayListN84TFkA9, strRJCQt18, arrayListN84TFkA10, strRJCQt19, arrayListN84TFkA11);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzc[i10];
    }
}
