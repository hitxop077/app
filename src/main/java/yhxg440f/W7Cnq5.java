package yhxg440f;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.identity.SaveAccountLinkingTokenRequest;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class W7Cnq5 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        int iZ3luKc = 0;
        PendingIntent pendingIntent = null;
        String strRJCQt16 = null;
        String strRJCQt17 = null;
        ArrayList arrayListRtsRj = null;
        String strRJCQt18 = null;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            switch (yp21t1.MY3jR.sMxPLer(iGA0EO)) {
                case 1:
                    pendingIntent = (PendingIntent) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, PendingIntent.CREATOR);
                    break;
                case 2:
                    strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 3:
                    strRJCQt17 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 4:
                    arrayListRtsRj = yp21t1.MY3jR.rtsRj(parcel, iGA0EO);
                    break;
                case 5:
                    strRJCQt18 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 6:
                    iZ3luKc = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new SaveAccountLinkingTokenRequest(pendingIntent, strRJCQt16, strRJCQt17, arrayListRtsRj, strRJCQt18, iZ3luKc);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new SaveAccountLinkingTokenRequest[i10];
    }
}
