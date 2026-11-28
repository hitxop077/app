package n6gcj6;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.LaunchOptions;
import com.google.android.gms.cast.framework.CastOptions;
import com.google.android.gms.cast.framework.media.CastMediaOptions;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JmXmcSi implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        String strRJCQt16 = null;
        ArrayList arrayListRtsRj = null;
        LaunchOptions launchOptions = null;
        CastMediaOptions castMediaOptions = null;
        boolean zC1pvtY = false;
        boolean zC1pvtY2 = false;
        boolean zC1pvtY3 = false;
        boolean zC1pvtY4 = false;
        boolean zC1pvtY5 = false;
        boolean zC1pvtY6 = false;
        double dETQUrp = 0.0d;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            switch (yp21t1.MY3jR.sMxPLer(iGA0EO)) {
                case 2:
                    strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 3:
                    arrayListRtsRj = yp21t1.MY3jR.rtsRj(parcel, iGA0EO);
                    break;
                case 4:
                    zC1pvtY = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 5:
                    launchOptions = (LaunchOptions) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, LaunchOptions.CREATOR);
                    break;
                case 6:
                    zC1pvtY2 = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 7:
                    castMediaOptions = (CastMediaOptions) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, CastMediaOptions.CREATOR);
                    break;
                case 8:
                    zC1pvtY3 = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 9:
                    dETQUrp = yp21t1.MY3jR.eTQUrp(parcel, iGA0EO);
                    break;
                case 10:
                    zC1pvtY4 = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 11:
                    zC1pvtY5 = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 12:
                    zC1pvtY6 = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new CastOptions(strRJCQt16, arrayListRtsRj, zC1pvtY, launchOptions, zC1pvtY2, castMediaOptions, zC1pvtY3, dETQUrp, zC1pvtY4, zC1pvtY5, zC1pvtY6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new CastOptions[i10];
    }
}
