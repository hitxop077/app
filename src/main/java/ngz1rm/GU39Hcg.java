package ngz1rm;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.CircleOptions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.PatternItem;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GU39Hcg implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        LatLng latLng = null;
        ArrayList arrayListN84TFkA9 = null;
        double dETQUrp = 0.0d;
        float fWtGiK9b = 0.0f;
        float fWtGiK9b2 = 0.0f;
        int iZ3luKc = 0;
        int iZ3luKc2 = 0;
        boolean zC1pvtY = false;
        boolean zC1pvtY2 = false;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            switch (yp21t1.MY3jR.sMxPLer(iGA0EO)) {
                case 2:
                    latLng = (LatLng) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, LatLng.CREATOR);
                    break;
                case 3:
                    dETQUrp = yp21t1.MY3jR.eTQUrp(parcel, iGA0EO);
                    break;
                case 4:
                    fWtGiK9b = yp21t1.MY3jR.wtGiK9b(parcel, iGA0EO);
                    break;
                case 5:
                    iZ3luKc = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 6:
                    iZ3luKc2 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 7:
                    fWtGiK9b2 = yp21t1.MY3jR.wtGiK9b(parcel, iGA0EO);
                    break;
                case 8:
                    zC1pvtY = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 9:
                    zC1pvtY2 = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 10:
                    arrayListN84TFkA9 = yp21t1.MY3jR.n84TFkA9(parcel, iGA0EO, PatternItem.CREATOR);
                    break;
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new CircleOptions(latLng, dETQUrp, fWtGiK9b, iZ3luKc, iZ3luKc2, fWtGiK9b2, zC1pvtY, zC1pvtY2, arrayListN84TFkA9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new CircleOptions[i10];
    }
}
