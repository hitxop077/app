package g2e9ul;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.DeviceOrientation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RNKsLmd implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        float fWtGiK9b = 0.0f;
        float fWtGiK9b2 = 0.0f;
        float fWtGiK9b3 = 0.0f;
        float fWtGiK9b4 = 0.0f;
        byte bMK94T = 0;
        long jD3penA = 0;
        float[] fArrZPJpxWz = null;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            int iSMxPLer = yp21t1.MY3jR.sMxPLer(iGA0EO);
            if (iSMxPLer != 1) {
                switch (iSMxPLer) {
                    case 4:
                        fWtGiK9b = yp21t1.MY3jR.wtGiK9b(parcel, iGA0EO);
                        break;
                    case 5:
                        fWtGiK9b2 = yp21t1.MY3jR.wtGiK9b(parcel, iGA0EO);
                        break;
                    case 6:
                        jD3penA = yp21t1.MY3jR.d3penA(parcel, iGA0EO);
                        break;
                    case 7:
                        bMK94T = yp21t1.MY3jR.mK94T(parcel, iGA0EO);
                        break;
                    case 8:
                        fWtGiK9b3 = yp21t1.MY3jR.wtGiK9b(parcel, iGA0EO);
                        break;
                    case 9:
                        fWtGiK9b4 = yp21t1.MY3jR.wtGiK9b(parcel, iGA0EO);
                        break;
                    default:
                        yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                        break;
                }
            } else {
                fArrZPJpxWz = yp21t1.MY3jR.zPJpxWz(parcel, iGA0EO);
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new DeviceOrientation(fArrZPJpxWz, fWtGiK9b, fWtGiK9b2, jD3penA, bMK94T, fWtGiK9b3, fWtGiK9b4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new DeviceOrientation[i10];
    }
}
