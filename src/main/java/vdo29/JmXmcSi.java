package vdo29;

import android.content.Context;
import android.os.Binder;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JmXmcSi extends VI3TfJlk {
    public final Context njNibPNp;

    public JmXmcSi(Context context) {
        this.njNibPNp = context;
    }

    @Override // vdo29.Gyx10a
    public final void bsO5Vo() {
        ouycaSm();
        U080F.aXYSYCVY(this.njNibPNp).eLbhX59K();
    }

    @Override // vdo29.Gyx10a
    public final void jdF33N() {
        ouycaSm();
        AAnYcst aAnYcstAXYSYCVY = AAnYcst.aXYSYCVY(this.njNibPNp);
        GoogleSignInAccount googleSignInAccountELbhX59K = aAnYcstAXYSYCVY.eLbhX59K();
        GoogleSignInOptions googleSignInOptionsZDWsfFRp = GoogleSignInOptions.ca3iT;
        if (googleSignInAccountELbhX59K != null) {
            googleSignInOptionsZDWsfFRp = aAnYcstAXYSYCVY.zDWsfFRp();
        }
        sfw1o.AAnYcst aAnYcstAXYSYCVY2 = com.google.android.gms.auth.api.signin.MY3jR.aXYSYCVY(this.njNibPNp, googleSignInOptionsZDWsfFRp);
        if (googleSignInAccountELbhX59K != null) {
            aAnYcstAXYSYCVY2.egsKh();
        } else {
            aAnYcstAXYSYCVY2.ceTXybVl();
        }
    }

    public final void ouycaSm() {
        if (an89d.O5Z56VT6.eszJ2B0a(this.njNibPNp, Binder.getCallingUid())) {
            return;
        }
        throw new SecurityException("Calling UID " + Binder.getCallingUid() + " is not Google Play services.");
    }
}
