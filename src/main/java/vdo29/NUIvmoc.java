package vdo29;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class NUIvmoc extends t1e0723.JQAVH implements O5Z56VT6 {
    public NUIvmoc() {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks");
    }

    @Override // t1e0723.JQAVH
    public final boolean m8rcW6(int i10, Parcel parcel, Parcel parcel2, int i11) {
        switch (i10) {
            case 101:
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) t1e0723.SFMiYa.eszJ2B0a(parcel, GoogleSignInAccount.CREATOR);
                Status status = (Status) t1e0723.SFMiYa.eszJ2B0a(parcel, Status.CREATOR);
                t1e0723.SFMiYa.aXYSYCVY(parcel);
                bYzRfh(googleSignInAccount, status);
                break;
            case 102:
                Status status2 = (Status) t1e0723.SFMiYa.eszJ2B0a(parcel, Status.CREATOR);
                t1e0723.SFMiYa.aXYSYCVY(parcel);
                asrpyB(status2);
                break;
            case 103:
                Status status3 = (Status) t1e0723.SFMiYa.eszJ2B0a(parcel, Status.CREATOR);
                t1e0723.SFMiYa.aXYSYCVY(parcel);
                iQPti(status3);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
