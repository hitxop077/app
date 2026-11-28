package sfw1o;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.tasks.Task;
import f5zilcb.Bv3FS;
import jcwfs78.O5Z56VT6;
import vdo29.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AAnYcst extends com.google.android.gms.common.api.LNd998w {
    public static final JQAVH qLLw0g = new JQAVH(null);
    public static int q1ORKN = 1;

    public AAnYcst(Activity activity, GoogleSignInOptions googleSignInOptions) {
        super(activity, s0nd2hm0.MY3jR.eLbhX59K, (com.google.android.gms.common.api.MY3jR.LNd998w) googleSignInOptions, (O5Z56VT6) new jcwfs78.MY3jR());
    }

    public Task ceTXybVl() {
        return Bv3FS.aXYSYCVY(SFMiYa.osx7Pl0E(q1ORKN(), c1pvtY(), d3penA() == 3));
    }

    public final synchronized int d3penA() {
        int i10;
        try {
            i10 = q1ORKN;
            if (i10 == 1) {
                Context contextC1pvtY = c1pvtY();
                uchv3v.N1vNRFSd n1vNRFSdJAM6dcNA = uchv3v.N1vNRFSd.jAM6dcNA();
                int iZPJpxWz = n1vNRFSdJAM6dcNA.zPJpxWz(contextC1pvtY, 12451000);
                if (iZPJpxWz == 0) {
                    i10 = 4;
                    q1ORKN = 4;
                } else if (n1vNRFSdJAM6dcNA.zDWsfFRp(contextC1pvtY, iZPJpxWz, null) != null || DynamiteModule.eszJ2B0a(contextC1pvtY, "com.google.android.gms.auth.api.fallback") == 0) {
                    i10 = 2;
                    q1ORKN = 2;
                } else {
                    i10 = 3;
                    q1ORKN = 3;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return i10;
    }

    public Task egsKh() {
        return Bv3FS.aXYSYCVY(SFMiYa.ivfTYNl(q1ORKN(), c1pvtY(), d3penA() == 3));
    }

    public Intent z3luKc() {
        Context contextC1pvtY = c1pvtY();
        int iD3penA = d3penA();
        int i10 = iD3penA - 1;
        if (iD3penA == 0) {
            throw null;
        }
        if (i10 != 2) {
            return i10 != 3 ? SFMiYa.aXYSYCVY(contextC1pvtY, (GoogleSignInOptions) sMxPLer()) : SFMiYa.eLbhX59K(contextC1pvtY, (GoogleSignInOptions) sMxPLer());
        }
        return SFMiYa.eszJ2B0a(contextC1pvtY, (GoogleSignInOptions) sMxPLer());
    }

    public AAnYcst(Context context, GoogleSignInOptions googleSignInOptions) {
        super(context, s0nd2hm0.MY3jR.eLbhX59K, googleSignInOptions, new com.google.android.gms.common.api.LNd998w.MY3jR.C0846MY3jR().eLbhX59K(new jcwfs78.MY3jR()).eszJ2B0a());
    }
}
