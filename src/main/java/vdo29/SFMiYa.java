package vdo29;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import com.google.android.gms.common.api.Status;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class SFMiYa {
    public static final zcvq5i.MY3jR eszJ2B0a = new zcvq5i.MY3jR("GoogleSignInCommon", new String[0]);

    public static Intent aXYSYCVY(Context context, GoogleSignInOptions googleSignInOptions) {
        eszJ2B0a.eszJ2B0a("getNoImplementationSignInIntent()", new Object[0]);
        Intent intentELbhX59K = eLbhX59K(context, googleSignInOptions);
        intentELbhX59K.setAction("com.google.android.gms.auth.NO_IMPL");
        return intentELbhX59K;
    }

    public static void dUI84(Context context) {
        U080F.aXYSYCVY(context).eLbhX59K();
        Iterator it2 = com.google.android.gms.common.api.N1vNRFSd.rjljd6i().iterator();
        while (it2.hasNext()) {
            ((com.google.android.gms.common.api.N1vNRFSd) it2.next()).yxejkub();
        }
        jcwfs78.XbU7b.eszJ2B0a();
    }

    public static Intent eLbhX59K(Context context, GoogleSignInOptions googleSignInOptions) {
        eszJ2B0a.eszJ2B0a("getSignInIntent()", new Object[0]);
        SignInConfiguration signInConfiguration = new SignInConfiguration(context.getPackageName(), googleSignInOptions);
        Intent intent = new Intent("com.google.android.gms.auth.GOOGLE_SIGN_IN");
        intent.setPackage(context.getPackageName());
        intent.setClass(context, SignInHubActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("config", signInConfiguration);
        intent.putExtra("config", bundle);
        return intent;
    }

    public static Intent eszJ2B0a(Context context, GoogleSignInOptions googleSignInOptions) {
        eszJ2B0a.eszJ2B0a("getFallbackSignInIntent()", new Object[0]);
        Intent intentELbhX59K = eLbhX59K(context, googleSignInOptions);
        intentELbhX59K.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
        return intentELbhX59K;
    }

    public static com.google.android.gms.common.api.W7Cnq5 ivfTYNl(com.google.android.gms.common.api.N1vNRFSd n1vNRFSd, Context context, boolean z10) {
        eszJ2B0a.eszJ2B0a("Revoking access", new Object[0]);
        String strIvfTYNl = AAnYcst.aXYSYCVY(context).ivfTYNl();
        dUI84(context);
        return z10 ? N1vNRFSd.eszJ2B0a(strIvfTYNl) : n1vNRFSd.oZ7qYn(new Bv3FS(n1vNRFSd));
    }

    public static com.google.android.gms.common.api.W7Cnq5 osx7Pl0E(com.google.android.gms.common.api.N1vNRFSd n1vNRFSd, Context context, boolean z10) {
        eszJ2B0a.eszJ2B0a("Signing out", new Object[0]);
        dUI84(context);
        return z10 ? com.google.android.gms.common.api.GU39Hcg.aXYSYCVY(Status.fdmP9GD, n1vNRFSd) : n1vNRFSd.oZ7qYn(new JQAVH(n1vNRFSd));
    }

    public static sfw1o.RFQ3AA8 zDWsfFRp(Intent intent) {
        if (intent == null) {
            return new sfw1o.RFQ3AA8(null, Status.pz7TsV);
        }
        Status status = (Status) intent.getParcelableExtra("googleSignInStatus");
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) intent.getParcelableExtra("googleSignInAccount");
        if (googleSignInAccount != null) {
            return new sfw1o.RFQ3AA8(googleSignInAccount, Status.fdmP9GD);
        }
        if (status == null) {
            status = Status.pz7TsV;
        }
        return new sfw1o.RFQ3AA8(null, status);
    }
}
