package sfw1o;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.SignInAccount;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Lx1jI implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        String strRJCQt16 = "";
        GoogleSignInAccount googleSignInAccount = null;
        String strRJCQt17 = "";
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            int iSMxPLer = yp21t1.MY3jR.sMxPLer(iGA0EO);
            if (iSMxPLer == 4) {
                strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
            } else if (iSMxPLer == 7) {
                googleSignInAccount = (GoogleSignInAccount) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, GoogleSignInAccount.CREATOR);
            } else if (iSMxPLer != 8) {
                yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
            } else {
                strRJCQt17 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new SignInAccount(strRJCQt16, googleSignInAccount, strRJCQt17);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new SignInAccount[i10];
    }
}
