package pdtz1zs;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.TextTrackStyle;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class UjGBKKw implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        float fWtGiK9b = 0.0f;
        int iZ3luKc = 0;
        int iZ3luKc2 = 0;
        int iZ3luKc3 = 0;
        int iZ3luKc4 = 0;
        int iZ3luKc5 = 0;
        int iZ3luKc6 = 0;
        int iZ3luKc7 = 0;
        int iZ3luKc8 = 0;
        int iZ3luKc9 = 0;
        String strRJCQt16 = null;
        String strRJCQt17 = null;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            switch (yp21t1.MY3jR.sMxPLer(iGA0EO)) {
                case 2:
                    fWtGiK9b = yp21t1.MY3jR.wtGiK9b(parcel, iGA0EO);
                    break;
                case 3:
                    iZ3luKc = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 4:
                    iZ3luKc2 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 5:
                    iZ3luKc3 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 6:
                    iZ3luKc4 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 7:
                    iZ3luKc5 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 8:
                    iZ3luKc6 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 9:
                    iZ3luKc7 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 10:
                    strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 11:
                    iZ3luKc8 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 12:
                    iZ3luKc9 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 13:
                    strRJCQt17 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new TextTrackStyle(fWtGiK9b, iZ3luKc, iZ3luKc2, iZ3luKc3, iZ3luKc4, iZ3luKc5, iZ3luKc6, iZ3luKc7, strRJCQt16, iZ3luKc8, iZ3luKc9, strRJCQt17);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new TextTrackStyle[i10];
    }
}
