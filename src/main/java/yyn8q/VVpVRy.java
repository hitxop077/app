package yyn8q;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.fido.fido2.api.common.AuthenticationExtensions;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialDescriptor;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRequestOptions;
import com.google.android.gms.fido.fido2.api.common.TokenBinding;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VVpVRy implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        byte[] bArrDUI84 = null;
        Double dNyeBEo = null;
        String strRJCQt16 = null;
        ArrayList arrayListN84TFkA9 = null;
        Integer numEgsKh = null;
        TokenBinding tokenBinding = null;
        String strRJCQt17 = null;
        AuthenticationExtensions authenticationExtensions = null;
        Long lF4bPf = null;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            switch (yp21t1.MY3jR.sMxPLer(iGA0EO)) {
                case 2:
                    bArrDUI84 = yp21t1.MY3jR.dUI84(parcel, iGA0EO);
                    break;
                case 3:
                    dNyeBEo = yp21t1.MY3jR.nyeBEo(parcel, iGA0EO);
                    break;
                case 4:
                    strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 5:
                    arrayListN84TFkA9 = yp21t1.MY3jR.n84TFkA9(parcel, iGA0EO, PublicKeyCredentialDescriptor.CREATOR);
                    break;
                case 6:
                    numEgsKh = yp21t1.MY3jR.egsKh(parcel, iGA0EO);
                    break;
                case 7:
                    tokenBinding = (TokenBinding) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, TokenBinding.CREATOR);
                    break;
                case 8:
                    strRJCQt17 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 9:
                    authenticationExtensions = (AuthenticationExtensions) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, AuthenticationExtensions.CREATOR);
                    break;
                case 10:
                    lF4bPf = yp21t1.MY3jR.f4bPf(parcel, iGA0EO);
                    break;
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new PublicKeyCredentialRequestOptions(bArrDUI84, dNyeBEo, strRJCQt16, arrayListN84TFkA9, numEgsKh, tokenBinding, strRJCQt17, authenticationExtensions, lF4bPf);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new PublicKeyCredentialRequestOptions[i10];
    }
}
