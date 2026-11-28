package y43rtgh;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.credentials.Credential;
import com.google.android.gms.auth.api.credentials.IdToken;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        String strRJCQt16 = null;
        String strRJCQt17 = null;
        Uri uri = null;
        ArrayList arrayListN84TFkA9 = null;
        String strRJCQt18 = null;
        String strRJCQt19 = null;
        String strRJCQt110 = null;
        String strRJCQt111 = null;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            switch (yp21t1.MY3jR.sMxPLer(iGA0EO)) {
                case 1:
                    strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 2:
                    strRJCQt17 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 3:
                    uri = (Uri) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, Uri.CREATOR);
                    break;
                case 4:
                    arrayListN84TFkA9 = yp21t1.MY3jR.n84TFkA9(parcel, iGA0EO, IdToken.CREATOR);
                    break;
                case 5:
                    strRJCQt18 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 6:
                    strRJCQt19 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 7:
                case 8:
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
                case 9:
                    strRJCQt110 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 10:
                    strRJCQt111 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new Credential(strRJCQt16, strRJCQt17, uri, arrayListN84TFkA9, strRJCQt18, strRJCQt19, strRJCQt110, strRJCQt111);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new Credential[i10];
    }
}
