package vklebu;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        String strRJCQt16 = null;
        String strRJCQt17 = null;
        String strRJCQt18 = null;
        String strRJCQt19 = null;
        String strRJCQt110 = null;
        String strRJCQt111 = null;
        String strRJCQt112 = null;
        String strRJCQt113 = null;
        String strRJCQt114 = null;
        String strRJCQt115 = null;
        String strRJCQt116 = null;
        String strRJCQt117 = null;
        String strRJCQt118 = null;
        String strRJCQt119 = null;
        boolean zC1pvtY = false;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            switch (yp21t1.MY3jR.sMxPLer(iGA0EO)) {
                case 2:
                    strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 3:
                    strRJCQt17 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 4:
                    strRJCQt18 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 5:
                    strRJCQt19 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 6:
                    strRJCQt110 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 7:
                    strRJCQt111 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 8:
                    strRJCQt112 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 9:
                    strRJCQt113 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 10:
                    strRJCQt114 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 11:
                    strRJCQt115 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 12:
                    strRJCQt116 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 13:
                    strRJCQt117 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 14:
                    zC1pvtY = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 15:
                    strRJCQt118 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 16:
                    strRJCQt119 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new UserAddress(strRJCQt16, strRJCQt17, strRJCQt18, strRJCQt19, strRJCQt110, strRJCQt111, strRJCQt112, strRJCQt113, strRJCQt114, strRJCQt115, strRJCQt116, strRJCQt117, zC1pvtY, strRJCQt118, strRJCQt119);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int i10) {
        return new UserAddress[i10];
    }
}
