package vdo29;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AAnYcst {
    public static final Lock eLbhX59K = new ReentrantLock();
    public static AAnYcst zDWsfFRp;
    public final SharedPreferences aXYSYCVY;
    public final Lock eszJ2B0a = new ReentrantLock();

    public AAnYcst(Context context) {
        this.aXYSYCVY = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    public static AAnYcst aXYSYCVY(Context context) {
        f5zilcb.VVpVRy.uTIfLNK0(context);
        eLbhX59K.lock();
        try {
            if (zDWsfFRp == null) {
                zDWsfFRp = new AAnYcst(context.getApplicationContext());
            }
            return zDWsfFRp;
        } finally {
            eLbhX59K.unlock();
        }
    }

    public static final String rjljd6i(String str, String str2) {
        return str + p497q7.SFMiYa.COLON + str2;
    }

    public final String dUI84(String str) {
        this.eszJ2B0a.lock();
        try {
            return this.aXYSYCVY.getString(str, null);
        } finally {
            this.eszJ2B0a.unlock();
        }
    }

    public GoogleSignInAccount eLbhX59K() {
        String strDUI84;
        String strDUI85 = dUI84("defaultGoogleSignInAccount");
        if (!TextUtils.isEmpty(strDUI85) && (strDUI84 = dUI84(rjljd6i("googleSignInAccount", strDUI85))) != null) {
            try {
                return GoogleSignInAccount.kD6QDVn(strDUI84);
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    public void eszJ2B0a() {
        this.eszJ2B0a.lock();
        try {
            this.aXYSYCVY.edit().clear().apply();
        } finally {
            this.eszJ2B0a.unlock();
        }
    }

    public String ivfTYNl() {
        return dUI84("refreshToken");
    }

    public final void oZ7qYn(String str, String str2) {
        this.eszJ2B0a.lock();
        try {
            this.aXYSYCVY.edit().putString(str, str2).apply();
        } finally {
            this.eszJ2B0a.unlock();
        }
    }

    public void osx7Pl0E(GoogleSignInAccount googleSignInAccount, GoogleSignInOptions googleSignInOptions) {
        f5zilcb.VVpVRy.uTIfLNK0(googleSignInAccount);
        f5zilcb.VVpVRy.uTIfLNK0(googleSignInOptions);
        oZ7qYn("defaultGoogleSignInAccount", googleSignInAccount.m9CVKvQy());
        f5zilcb.VVpVRy.uTIfLNK0(googleSignInAccount);
        f5zilcb.VVpVRy.uTIfLNK0(googleSignInOptions);
        String strM9CVKvQy = googleSignInAccount.m9CVKvQy();
        oZ7qYn(rjljd6i("googleSignInAccount", strM9CVKvQy), googleSignInAccount.sjlceay());
        oZ7qYn(rjljd6i("googleSignInOptions", strM9CVKvQy), googleSignInOptions.c8t6q());
    }

    public GoogleSignInOptions zDWsfFRp() {
        String strDUI84;
        String strDUI85 = dUI84("defaultGoogleSignInAccount");
        if (!TextUtils.isEmpty(strDUI85) && (strDUI84 = dUI84(rjljd6i("googleSignInOptions", strDUI85))) != null) {
            try {
                return GoogleSignInOptions.hLnhOuCL(strDUI84);
            } catch (JSONException unused) {
            }
        }
        return null;
    }
}
