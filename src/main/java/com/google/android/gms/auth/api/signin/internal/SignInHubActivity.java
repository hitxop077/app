package com.google.android.gms.auth.api.signin.internal;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.view.accessibility.AccessibilityEvent;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.common.api.Status;
import vdo29.H8UuVVi;
import vdo29.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class SignInHubActivity extends FragmentActivity {
    public static boolean fdmP9GD = false;
    public boolean gmzPK;
    public boolean njNibPNp = false;
    public SignInConfiguration vo5p9AUA;
    public Intent xINpNt2d;
    public int zYD7SXW6;

    public final void aVvcBYIN() {
        getSupportLoaderManager().zDWsfFRp(0, null, new H8UuVVi(this, null));
        fdmP9GD = false;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return true;
    }

    public final void mHsPVeZ1(String str) {
        Intent intent = new Intent(str);
        if (str.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN")) {
            intent.setPackage("com.google.android.gms");
        } else {
            intent.setPackage(getPackageName());
        }
        intent.putExtra("config", this.vo5p9AUA);
        try {
            startActivityForResult(intent, 40962);
        } catch (ActivityNotFoundException unused) {
            this.njNibPNp = true;
            uahdTd(17);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i10, int i11, Intent intent) {
        if (this.njNibPNp) {
            return;
        }
        setResult(0);
        if (i10 != 40962) {
            return;
        }
        if (intent != null) {
            SignInAccount signInAccount = (SignInAccount) intent.getParcelableExtra("signInAccount");
            if (signInAccount != null && signInAccount.qLLw0g() != null) {
                GoogleSignInAccount googleSignInAccountQLLw0g = signInAccount.qLLw0g();
                U080F u080fAXYSYCVY = U080F.aXYSYCVY(this);
                GoogleSignInOptions googleSignInOptionsQLLw0g = this.vo5p9AUA.qLLw0g();
                googleSignInAccountQLLw0g.getClass();
                u080fAXYSYCVY.zDWsfFRp(googleSignInOptionsQLLw0g, googleSignInAccountQLLw0g);
                intent.removeExtra("signInAccount");
                intent.putExtra("googleSignInAccount", googleSignInAccountQLLw0g);
                this.gmzPK = true;
                this.zYD7SXW6 = i11;
                this.xINpNt2d = intent;
                aVvcBYIN();
                return;
            }
            if (intent.hasExtra("errorCode")) {
                int intExtra = intent.getIntExtra("errorCode", 8);
                if (intExtra == 13) {
                    intExtra = 12501;
                }
                uahdTd(intExtra);
                return;
            }
        }
        uahdTd(8);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        String action = intent.getAction();
        action.getClass();
        if ("com.google.android.gms.auth.NO_IMPL".equals(action)) {
            uahdTd(12500);
            return;
        }
        if (!action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN") && !action.equals("com.google.android.gms.auth.APPAUTH_SIGN_IN")) {
            "Unknown action: ".concat(String.valueOf(intent.getAction()));
            finish();
            return;
        }
        Bundle bundleExtra = intent.getBundleExtra("config");
        bundleExtra.getClass();
        SignInConfiguration signInConfiguration = (SignInConfiguration) bundleExtra.getParcelable("config");
        if (signInConfiguration == null) {
            setResult(0);
            finish();
            return;
        }
        this.vo5p9AUA = signInConfiguration;
        if (bundle == null) {
            if (fdmP9GD) {
                setResult(0);
                uahdTd(12502);
                return;
            } else {
                fdmP9GD = true;
                mHsPVeZ1(action);
                return;
            }
        }
        boolean z10 = bundle.getBoolean("signingInGoogleApiClients");
        this.gmzPK = z10;
        if (z10) {
            this.zYD7SXW6 = bundle.getInt("signInResultCode");
            Intent intent2 = (Intent) bundle.getParcelable("signInResultData");
            intent2.getClass();
            this.xINpNt2d = intent2;
            aVvcBYIN();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        fdmP9GD = false;
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("signingInGoogleApiClients", this.gmzPK);
        if (this.gmzPK) {
            bundle.putInt("signInResultCode", this.zYD7SXW6);
            bundle.putParcelable("signInResultData", this.xINpNt2d);
        }
    }

    public final void uahdTd(int i10) {
        Status status = new Status(i10);
        Intent intent = new Intent();
        intent.putExtra("googleSignInStatus", status);
        setResult(0, intent);
        finish();
        fdmP9GD = false;
    }
}
