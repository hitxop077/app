package yyn8q;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.fido.fido2.api.common.AuthenticationExtensions;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorSelectionCriteria;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialDescriptor;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialParameters;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRpEntity;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialUserEntity;
import com.google.android.gms.fido.fido2.api.common.TokenBinding;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HicDZW implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        PublicKeyCredentialRpEntity publicKeyCredentialRpEntity = null;
        PublicKeyCredentialUserEntity publicKeyCredentialUserEntity = null;
        byte[] bArrDUI84 = null;
        ArrayList arrayListN84TFkA9 = null;
        Double dNyeBEo = null;
        ArrayList arrayListN84TFkA10 = null;
        AuthenticatorSelectionCriteria authenticatorSelectionCriteria = null;
        Integer numEgsKh = null;
        TokenBinding tokenBinding = null;
        String strRJCQt16 = null;
        AuthenticationExtensions authenticationExtensions = null;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            switch (yp21t1.MY3jR.sMxPLer(iGA0EO)) {
                case 2:
                    publicKeyCredentialRpEntity = (PublicKeyCredentialRpEntity) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, PublicKeyCredentialRpEntity.CREATOR);
                    break;
                case 3:
                    publicKeyCredentialUserEntity = (PublicKeyCredentialUserEntity) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, PublicKeyCredentialUserEntity.CREATOR);
                    break;
                case 4:
                    bArrDUI84 = yp21t1.MY3jR.dUI84(parcel, iGA0EO);
                    break;
                case 5:
                    arrayListN84TFkA9 = yp21t1.MY3jR.n84TFkA9(parcel, iGA0EO, PublicKeyCredentialParameters.CREATOR);
                    break;
                case 6:
                    dNyeBEo = yp21t1.MY3jR.nyeBEo(parcel, iGA0EO);
                    break;
                case 7:
                    arrayListN84TFkA10 = yp21t1.MY3jR.n84TFkA9(parcel, iGA0EO, PublicKeyCredentialDescriptor.CREATOR);
                    break;
                case 8:
                    authenticatorSelectionCriteria = (AuthenticatorSelectionCriteria) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, AuthenticatorSelectionCriteria.CREATOR);
                    break;
                case 9:
                    numEgsKh = yp21t1.MY3jR.egsKh(parcel, iGA0EO);
                    break;
                case 10:
                    tokenBinding = (TokenBinding) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, TokenBinding.CREATOR);
                    break;
                case 11:
                    strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 12:
                    authenticationExtensions = (AuthenticationExtensions) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, AuthenticationExtensions.CREATOR);
                    break;
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new PublicKeyCredentialCreationOptions(publicKeyCredentialRpEntity, publicKeyCredentialUserEntity, bArrDUI84, arrayListN84TFkA9, dNyeBEo, arrayListN84TFkA10, authenticatorSelectionCriteria, numEgsKh, tokenBinding, strRJCQt16, authenticationExtensions);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new PublicKeyCredentialCreationOptions[i10];
    }
}
