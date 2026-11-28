package vdo29;

import android.content.Context;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class U080F {
    public static U080F zDWsfFRp;
    public GoogleSignInAccount aXYSYCVY;
    public GoogleSignInOptions eLbhX59K;
    public final AAnYcst eszJ2B0a;

    public U080F(Context context) {
        AAnYcst aAnYcstAXYSYCVY = AAnYcst.aXYSYCVY(context);
        this.eszJ2B0a = aAnYcstAXYSYCVY;
        this.aXYSYCVY = aAnYcstAXYSYCVY.eLbhX59K();
        this.eLbhX59K = aAnYcstAXYSYCVY.zDWsfFRp();
    }

    public static synchronized U080F aXYSYCVY(Context context) {
        return ivfTYNl(context.getApplicationContext());
    }

    public static synchronized U080F ivfTYNl(Context context) {
        U080F u080f = zDWsfFRp;
        if (u080f != null) {
            return u080f;
        }
        U080F u080f2 = new U080F(context);
        zDWsfFRp = u080f2;
        return u080f2;
    }

    public final synchronized void eLbhX59K() {
        this.eszJ2B0a.eszJ2B0a();
        this.aXYSYCVY = null;
        this.eLbhX59K = null;
    }

    public final synchronized GoogleSignInAccount eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public final synchronized void zDWsfFRp(GoogleSignInOptions googleSignInOptions, GoogleSignInAccount googleSignInAccount) {
        this.eszJ2B0a.osx7Pl0E(googleSignInAccount, googleSignInOptions);
        this.aXYSYCVY = googleSignInAccount;
        this.eLbhX59K = googleSignInOptions;
    }
}
