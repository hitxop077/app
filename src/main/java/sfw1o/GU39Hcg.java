package sfw1o;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GU39Hcg implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        ArrayList arrayListN84TFkA9 = null;
        Account account = null;
        String strRJCQt16 = null;
        String strRJCQt17 = null;
        ArrayList arrayListN84TFkA10 = null;
        String strRJCQt18 = null;
        int iZ3luKc = 0;
        boolean zC1pvtY = false;
        boolean zC1pvtY2 = false;
        boolean zC1pvtY3 = false;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            switch (yp21t1.MY3jR.sMxPLer(iGA0EO)) {
                case 1:
                    iZ3luKc = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 2:
                    arrayListN84TFkA9 = yp21t1.MY3jR.n84TFkA9(parcel, iGA0EO, Scope.CREATOR);
                    break;
                case 3:
                    account = (Account) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, Account.CREATOR);
                    break;
                case 4:
                    zC1pvtY = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 5:
                    zC1pvtY2 = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 6:
                    zC1pvtY3 = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 7:
                    strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 8:
                    strRJCQt17 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 9:
                    arrayListN84TFkA10 = yp21t1.MY3jR.n84TFkA9(parcel, iGA0EO, GoogleSignInOptionsExtensionParcelable.CREATOR);
                    break;
                case 10:
                    strRJCQt18 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new GoogleSignInOptions(iZ3luKc, arrayListN84TFkA9, account, zC1pvtY, zC1pvtY2, zC1pvtY3, strRJCQt16, strRJCQt17, arrayListN84TFkA10, strRJCQt18);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new GoogleSignInOptions[i10];
    }
}
