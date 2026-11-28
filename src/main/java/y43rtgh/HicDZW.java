package y43rtgh;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.credentials.CredentialPickerConfig;
import com.google.android.gms.auth.api.credentials.HintRequest;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HicDZW implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        CredentialPickerConfig credentialPickerConfig = null;
        String[] strArrJAM6dcNA = null;
        String strRJCQt16 = null;
        String strRJCQt17 = null;
        int iZ3luKc = 0;
        boolean zC1pvtY = false;
        boolean zC1pvtY2 = false;
        boolean zC1pvtY3 = false;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            int iSMxPLer = yp21t1.MY3jR.sMxPLer(iGA0EO);
            if (iSMxPLer != 1000) {
                switch (iSMxPLer) {
                    case 1:
                        credentialPickerConfig = (CredentialPickerConfig) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, CredentialPickerConfig.CREATOR);
                        break;
                    case 2:
                        zC1pvtY = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                        break;
                    case 3:
                        zC1pvtY2 = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                        break;
                    case 4:
                        strArrJAM6dcNA = yp21t1.MY3jR.jAM6dcNA(parcel, iGA0EO);
                        break;
                    case 5:
                        zC1pvtY3 = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                        break;
                    case 6:
                        strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                        break;
                    case 7:
                        strRJCQt17 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                        break;
                    default:
                        yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                        break;
                }
            } else {
                iZ3luKc = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new HintRequest(iZ3luKc, credentialPickerConfig, zC1pvtY, zC1pvtY2, strArrJAM6dcNA, zC1pvtY3, strRJCQt16, strRJCQt17);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new HintRequest[i10];
    }
}
