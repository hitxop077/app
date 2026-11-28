package net.one97.paytm.landingpage.activity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class HomeLifecycleObserver_LifecycleAdapter implements androidx.lifecycle.VVpVRy {
    public final TPlO3 eszJ2B0a;

    public HomeLifecycleObserver_LifecycleAdapter(TPlO3 tPlO3) {
        this.eszJ2B0a = tPlO3;
    }

    @Override // androidx.lifecycle.VVpVRy
    public void eszJ2B0a(androidx.lifecycle.RkdvoZ rkdvoZ, androidx.lifecycle.VI3TfJlk.MY3jR mY3jR, boolean z10, androidx.lifecycle.Qq2TyU2J qq2TyU2J) {
        boolean z11 = qq2TyU2J != null;
        if (z10) {
            return;
        }
        if (mY3jR == androidx.lifecycle.VI3TfJlk.MY3jR.ON_START) {
            if (!z11 || qq2TyU2J.eszJ2B0a("onStart", 1)) {
                this.eszJ2B0a.onStart();
                return;
            }
            return;
        }
        if (mY3jR == androidx.lifecycle.VI3TfJlk.MY3jR.ON_RESUME) {
            if (!z11 || qq2TyU2J.eszJ2B0a("onResume", 1)) {
                this.eszJ2B0a.onResume();
                return;
            }
            return;
        }
        if (mY3jR == androidx.lifecycle.VI3TfJlk.MY3jR.ON_PAUSE) {
            if (!z11 || qq2TyU2J.eszJ2B0a("onPause", 1)) {
                this.eszJ2B0a.onPause();
                return;
            }
            return;
        }
        if (mY3jR == androidx.lifecycle.VI3TfJlk.MY3jR.ON_STOP) {
            if (!z11 || qq2TyU2J.eszJ2B0a("onStop", 1)) {
                this.eszJ2B0a.onStop();
                return;
            }
            return;
        }
        if (mY3jR == androidx.lifecycle.VI3TfJlk.MY3jR.ON_DESTROY) {
            if (!z11 || qq2TyU2J.eszJ2B0a("onDestroy", 1)) {
                this.eszJ2B0a.onDestroy();
            }
        }
    }
}
