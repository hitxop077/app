package y43rtgh;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.credentials.CredentialPickerConfig;
import com.google.android.gms.auth.api.credentials.CredentialRequest;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class W7Cnq5 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        int iZ3luKc = 0;
        boolean zC1pvtY = false;
        boolean zC1pvtY2 = false;
        boolean zC1pvtY3 = false;
        String[] strArrJAM6dcNA = null;
        CredentialPickerConfig credentialPickerConfig = null;
        CredentialPickerConfig credentialPickerConfig2 = null;
        String strRJCQt16 = null;
        String strRJCQt17 = null;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            int iSMxPLer = yp21t1.MY3jR.sMxPLer(iGA0EO);
            if (iSMxPLer != 1000) {
                switch (iSMxPLer) {
                    case 1:
                        zC1pvtY = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                        break;
                    case 2:
                        strArrJAM6dcNA = yp21t1.MY3jR.jAM6dcNA(parcel, iGA0EO);
                        break;
                    case 3:
                        credentialPickerConfig = (CredentialPickerConfig) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, CredentialPickerConfig.CREATOR);
                        break;
                    case 4:
                        credentialPickerConfig2 = (CredentialPickerConfig) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, CredentialPickerConfig.CREATOR);
                        break;
                    case 5:
                        zC1pvtY2 = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                        break;
                    case 6:
                        strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                        break;
                    case 7:
                        strRJCQt17 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                        break;
                    case 8:
                        zC1pvtY3 = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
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
        return new CredentialRequest(iZ3luKc, zC1pvtY, strArrJAM6dcNA, credentialPickerConfig, credentialPickerConfig2, zC1pvtY2, strRJCQt16, strRJCQt17, zC1pvtY3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new CredentialRequest[i10];
    }
}
