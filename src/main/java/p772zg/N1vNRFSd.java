package p772zg;

import android.app.Activity;
import android.os.Build;
import androidx.biometric.LNd998w;
import androidx.fragment.app.FragmentActivity;
import fc6oya3h.RFQ3AA8;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class N1vNRFSd {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends androidx.biometric.N1vNRFSd.MY3jR {
        public final /* synthetic */ AtomicBoolean aXYSYCVY;
        public final /* synthetic */ Function1 eLbhX59K;
        public final /* synthetic */ AtomicInteger eszJ2B0a;

        public AAnYcst(AtomicInteger atomicInteger, AtomicBoolean atomicBoolean, Function1 function1) {
            this.eszJ2B0a = atomicInteger;
            this.aXYSYCVY = atomicBoolean;
            this.eLbhX59K = function1;
        }

        @Override // androidx.biometric.N1vNRFSd.MY3jR
        public void onAuthenticationError(int i10, CharSequence errString) {
            Intrinsics.checkNotNullParameter(errString, "errString");
            MY3jR mY3jR = N1vNRFSd.eszJ2B0a;
            String strZDWsfFRp = mY3jR.zDWsfFRp(i10);
            mY3jR.osx7Pl0E("onAuthenticationError: code=" + i10 + " name=" + strZDWsfFRp + " errStringLen=" + errString.length() + " transientBefore=" + this.eszJ2B0a.get() + " terminalAlready=" + this.aXYSYCVY.get());
            if (!this.aXYSYCVY.compareAndSet(false, true)) {
                mY3jR.osx7Pl0E("onAuthenticationError: ignored — terminal already fired code=" + i10 + " name=" + strZDWsfFRp);
                return;
            }
            p772zg.AAnYcst aAnYcstEszJ2B0a = RFQ3AA8.eszJ2B0a.eszJ2B0a(i10, errString);
            mY3jR.osx7Pl0E("onAuthenticationError: emitting " + mY3jR.ivfTYNl(aAnYcstEszJ2B0a));
            this.eLbhX59K.invoke(aAnYcstEszJ2B0a);
        }

        @Override // androidx.biometric.N1vNRFSd.MY3jR
        public void onAuthenticationFailed() {
            int iIncrementAndGet = this.eszJ2B0a.incrementAndGet();
            N1vNRFSd.eszJ2B0a.osx7Pl0E("onAuthenticationFailed: transient #" + iIncrementAndGet + " — prompt stays open terminalAlready=" + this.aXYSYCVY.get());
            this.eLbhX59K.invoke(zg.AAnYcst.RFQ3AA8.eszJ2B0a);
        }

        @Override // androidx.biometric.N1vNRFSd.MY3jR
        public void onAuthenticationSucceeded(androidx.biometric.N1vNRFSd.AAnYcst result) {
            Intrinsics.checkNotNullParameter(result, "result");
            boolean z10 = result.aXYSYCVY() != null;
            int iEszJ2B0a = result.eszJ2B0a();
            String strAXYSYCVY = LNd998w.eszJ2B0a.aXYSYCVY(iEszJ2B0a);
            MY3jR mY3jR = N1vNRFSd.eszJ2B0a;
            mY3jR.osx7Pl0E("onAuthenticationSucceeded: rawType=" + iEszJ2B0a + " authType=" + strAXYSYCVY + " cryptoObject=" + z10 + " transientBefore=" + this.eszJ2B0a.get() + " terminalAlready=" + this.aXYSYCVY.get());
            if (!this.aXYSYCVY.compareAndSet(false, true)) {
                mY3jR.osx7Pl0E("onAuthenticationSucceeded: ignored — terminal already fired (OEM double-dispatch)");
            } else {
                mY3jR.osx7Pl0E("onAuthenticationSucceeded: emitting Success authApi=biometric");
                this.eLbhX59K.invoke(p772zg.AAnYcst.C2400AAnYcst.eszJ2B0a);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int dUI84(Activity activity, int i10) {
            try {
                return LNd998w.oZ7qYn(activity).aXYSYCVY(i10);
            } catch (Exception unused) {
                return Integer.MIN_VALUE;
            }
        }

        public final String eLbhX59K(int i10) {
            if (i10 == Integer.MIN_VALUE) {
                return "PROBE_FAILED";
            }
            if (i10 == 15) {
                return "BIOMETRIC_ERROR_SECURITY_UPDATE_REQUIRED";
            }
            if (i10 == -2) {
                return "BIOMETRIC_ERROR_UNSUPPORTED";
            }
            if (i10 == -1) {
                return "BIOMETRIC_STATUS_UNKNOWN";
            }
            if (i10 == 0) {
                return "BIOMETRIC_SUCCESS";
            }
            if (i10 == 1) {
                return "BIOMETRIC_ERROR_HW_UNAVAILABLE";
            }
            if (i10 == 11) {
                return "BIOMETRIC_ERROR_NONE_ENROLLED";
            }
            if (i10 == 12) {
                return "BIOMETRIC_ERROR_NO_HARDWARE";
            }
            return "UNKNOWN(" + i10 + ")";
        }

        public final String ivfTYNl(p772zg.AAnYcst result) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (result instanceof p772zg.AAnYcst.C2400AAnYcst) {
                return "Success";
            }
            if (result instanceof zg.AAnYcst.LNd998w) {
                return "UserCancelled";
            }
            if (result instanceof zg.AAnYcst.RFQ3AA8) {
                return "TransientFailure";
            }
            if (!(result instanceof zg.AAnYcst.MY3jR)) {
                throw new NoWhenBranchMatchedException();
            }
            zg.AAnYcst.MY3jR mY3jR = (zg.AAnYcst.MY3jR) result;
            return "Error(code=" + mY3jR.eszJ2B0a() + ", lockout=" + mY3jR.zDWsfFRp() + ", enroll=" + mY3jR.eLbhX59K() + ")";
        }

        public final String zDWsfFRp(int i10) {
            switch (i10) {
                case 1:
                    return "ERROR_HW_UNAVAILABLE";
                case 2:
                    return "ERROR_UNABLE_TO_PROCESS";
                case 3:
                    return "ERROR_TIMEOUT";
                case 4:
                    return "ERROR_NO_SPACE";
                case 5:
                    return "ERROR_CANCELED";
                case 6:
                default:
                    return "UNKNOWN(" + i10 + ")";
                case 7:
                    return "ERROR_LOCKOUT";
                case 8:
                    return "ERROR_VENDOR";
                case 9:
                    return "ERROR_LOCKOUT_PERMANENT";
                case 10:
                    return "ERROR_USER_CANCELED";
                case 11:
                    return "ERROR_NO_BIOMETRICS";
                case 12:
                    return "ERROR_HW_NOT_PRESENT";
                case 13:
                    return "ERROR_NEGATIVE_BUTTON";
                case 14:
                    return "ERROR_NO_DEVICE_CREDENTIAL";
                case 15:
                    return "ERROR_SECURITY_UPDATE_REQUIRED";
            }
        }

        public MY3jR() {
        }

        public final void osx7Pl0E(String str) {
        }
    }

    public final androidx.biometric.N1vNRFSd.MY3jR aXYSYCVY(Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        AtomicInteger atomicInteger = new AtomicInteger(0);
        eszJ2B0a.osx7Pl0E("buildCallback: latch initialized terminalFired=false");
        return new AAnYcst(atomicInteger, atomicBoolean, callback);
    }

    public final androidx.biometric.N1vNRFSd.LNd998w eLbhX59K(p772zg.MY3jR request) {
        Intrinsics.checkNotNullParameter(request, "request");
        eszJ2B0a.osx7Pl0E("buildPromptInfo: titleLen=" + request.eLbhX59K().length() + " subtitleLen=" + request.aXYSYCVY().length() + " legacyReq=" + request.eszJ2B0a());
        androidx.biometric.N1vNRFSd.LNd998w lNd998wEszJ2B0a = new androidx.biometric.N1vNRFSd.LNd998w.MY3jR().dUI84(request.eLbhX59K()).osx7Pl0E(request.aXYSYCVY()).aXYSYCVY(33023).eszJ2B0a();
        Intrinsics.checkNotNullExpressionValue(lNd998wEszJ2B0a, "build(...)");
        return lNd998wEszJ2B0a;
    }

    public void eszJ2B0a(Activity activity, p772zg.MY3jR request, Function1 callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        MY3jR mY3jR = eszJ2B0a;
        String simpleName = activity.getClass().getSimpleName();
        int i10 = Build.VERSION.SDK_INT;
        mY3jR.osx7Pl0E("authenticate: enter host=" + simpleName + " sdk=" + i10 + " finishing=" + activity.isFinishing() + " destroyed=" + activity.isDestroyed() + " legacyReq=" + request.eszJ2B0a() + " titleLen=" + request.eLbhX59K().length() + " subtitleLen=" + request.aXYSYCVY().length());
        FragmentActivity fragmentActivity = activity instanceof FragmentActivity ? (FragmentActivity) activity : null;
        if (fragmentActivity == null) {
            callback.invoke(new zg.AAnYcst.MY3jR(-1, "Host activity is not a FragmentActivity", false, false, 12, null));
            return;
        }
        mY3jR.osx7Pl0E("authenticate: showing BiometricPrompt authenticators=BIOMETRIC_WEAK|DEVICE_CREDENTIAL(33023) canAuthenticate=" + mY3jR.eLbhX59K(mY3jR.dUI84(activity, 33023)) + " sdk=" + i10);
        try {
            androidx.biometric.N1vNRFSd.LNd998w lNd998wELbhX59K = eLbhX59K(request);
            int iEszJ2B0a = lNd998wELbhX59K.eszJ2B0a();
            CharSequence charSequenceELbhX59K = lNd998wELbhX59K.eLbhX59K();
            String string = charSequenceELbhX59K != null ? charSequenceELbhX59K.toString() : null;
            if (string == null) {
                string = "";
            }
            boolean z10 = string.length() == 0;
            mY3jR.osx7Pl0E("authenticate: PromptInfo ready allowedAuthenticators=" + iEszJ2B0a + " negativeButtonEmpty=" + z10 + " confirmationRequired=" + lNd998wELbhX59K.osx7Pl0E());
            try {
                Executor executorRjljd6i = RFQ3AA8.rjljd6i(activity);
                Intrinsics.checkNotNullExpressionValue(executorRjljd6i, "getMainExecutor(...)");
                androidx.biometric.N1vNRFSd n1vNRFSd = new androidx.biometric.N1vNRFSd(fragmentActivity, executorRjljd6i, aXYSYCVY(callback));
                mY3jR.osx7Pl0E("authenticate: BiometricPrompt.authenticate() invoked");
                n1vNRFSd.aXYSYCVY(lNd998wELbhX59K);
                mY3jR.osx7Pl0E("authenticate: BiometricPrompt.authenticate() returned (dialog is system-hosted)");
            } catch (Exception unused) {
                callback.invoke(new zg.AAnYcst.MY3jR(-3, "BiometricPrompt.authenticate failed", false, false, 12, null));
            }
        } catch (Exception unused2) {
            callback.invoke(new zg.AAnYcst.MY3jR(-2, "PromptInfo build failed", false, false, 12, null));
        }
    }
}
