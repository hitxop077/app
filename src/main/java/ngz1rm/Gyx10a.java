package ngz1rm;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.Cap;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.PatternItem;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.android.gms.maps.model.StyleSpan;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Gyx10a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        ArrayList arrayListN84TFkA9 = null;
        Cap cap = null;
        Cap cap2 = null;
        ArrayList arrayListN84TFkA10 = null;
        ArrayList arrayListN84TFkA11 = null;
        float fWtGiK9b = 0.0f;
        float fWtGiK9b2 = 0.0f;
        int iZ3luKc = 0;
        boolean zC1pvtY = false;
        boolean zC1pvtY2 = false;
        boolean zC1pvtY3 = false;
        int iZ3luKc2 = 0;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            switch (yp21t1.MY3jR.sMxPLer(iGA0EO)) {
                case 2:
                    arrayListN84TFkA9 = yp21t1.MY3jR.n84TFkA9(parcel, iGA0EO, LatLng.CREATOR);
                    break;
                case 3:
                    fWtGiK9b = yp21t1.MY3jR.wtGiK9b(parcel, iGA0EO);
                    break;
                case 4:
                    iZ3luKc = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 5:
                    fWtGiK9b2 = yp21t1.MY3jR.wtGiK9b(parcel, iGA0EO);
                    break;
                case 6:
                    zC1pvtY = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 7:
                    zC1pvtY2 = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 8:
                    zC1pvtY3 = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 9:
                    cap = (Cap) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, Cap.CREATOR);
                    break;
                case 10:
                    cap2 = (Cap) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, Cap.CREATOR);
                    break;
                case 11:
                    iZ3luKc2 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 12:
                    arrayListN84TFkA10 = yp21t1.MY3jR.n84TFkA9(parcel, iGA0EO, PatternItem.CREATOR);
                    break;
                case 13:
                    arrayListN84TFkA11 = yp21t1.MY3jR.n84TFkA9(parcel, iGA0EO, StyleSpan.CREATOR);
                    break;
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new PolylineOptions(arrayListN84TFkA9, fWtGiK9b, iZ3luKc, fWtGiK9b2, zC1pvtY, zC1pvtY2, zC1pvtY3, cap, cap2, iZ3luKc2, arrayListN84TFkA10, arrayListN84TFkA11);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new PolylineOptions[i10];
    }
}
