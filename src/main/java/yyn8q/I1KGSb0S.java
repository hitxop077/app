package yyn8q;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.fido.fido2.api.common.FidoCredentialDetails;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class I1KGSb0S implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        boolean zC1pvtY = false;
        boolean zC1pvtY2 = false;
        String strRJCQt16 = null;
        String strRJCQt17 = null;
        byte[] bArrDUI84 = null;
        byte[] bArrDUI85 = null;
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
                    bArrDUI84 = yp21t1.MY3jR.dUI84(parcel, iGA0EO);
                    break;
                case 4:
                    bArrDUI85 = yp21t1.MY3jR.dUI84(parcel, iGA0EO);
                    break;
                case 5:
                    zC1pvtY = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 6:
                    zC1pvtY2 = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new FidoCredentialDetails(strRJCQt16, strRJCQt17, bArrDUI84, bArrDUI85, zC1pvtY, zC1pvtY2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new FidoCredentialDetails[i10];
    }
}
