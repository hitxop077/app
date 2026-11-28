package p137ee;

import android.content.Intent;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.FragmentActivity;
import bvyou.JQAVH;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.tasks.Task;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.VI3TfJlk;
import p167fe.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst {
    public Continuation aXYSYCVY;
    public by9d0b1.AAnYcst eLbhX59K;
    public final FragmentActivity eszJ2B0a;
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public static final int ivfTYNl = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public AAnYcst(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
    }

    public static final void dUI84(AAnYcst aAnYcst, ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_CODE java.lang.String() == -1) {
            Task taskZDWsfFRp = com.google.android.gms.auth.api.signin.MY3jR.zDWsfFRp(result.getData());
            Intrinsics.checkNotNullExpressionValue(taskZDWsfFRp, "getSignedInAccountFromIntent(...)");
            try {
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) taskZDWsfFRp.yxejkub(ApiException.class);
                p167fe.MY3jR mY3jRAXYSYCVY = RFQ3AA8.eszJ2B0a.aXYSYCVY();
                if (mY3jRAXYSYCVY != null) {
                    mY3jRAXYSYCVY.zPJpxWz("GoogleSignInHandler", "GoogleSignIn Result - email: " + googleSignInAccount.q1ORKN() + ", id: " + googleSignInAccount.fIz14cTt() + ", displayName: " + googleSignInAccount.qLLw0g() + ", authCode: " + googleSignInAccount.mtvoSHYx());
                }
                Continuation continuation = aAnYcst.aXYSYCVY;
                if (continuation != null) {
                    String strQ1ORKN = googleSignInAccount.q1ORKN();
                    String str = "";
                    if (strQ1ORKN == null) {
                        strQ1ORKN = "";
                    }
                    String strQLLw0g = googleSignInAccount.qLLw0g();
                    if (strQLLw0g == null) {
                        strQLLw0g = "";
                    }
                    String strFIz14cTt = googleSignInAccount.fIz14cTt();
                    String strMtvoSHYx = googleSignInAccount.mtvoSHYx();
                    if (strMtvoSHYx != null) {
                        str = strMtvoSHYx;
                    }
                    continuation.resumeWith(Result.m429constructorimpl(new p107de.AAnYcst(strQ1ORKN, strQLLw0g, strFIz14cTt, str)));
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Exception e10) {
                p167fe.MY3jR mY3jRAXYSYCVY2 = RFQ3AA8.eszJ2B0a.aXYSYCVY();
                if (mY3jRAXYSYCVY2 != null) {
                    mY3jRAXYSYCVY2.zPJpxWz("GoogleSignInHandler", "GoogleSignIn Error - " + e10.getMessage());
                }
                Continuation continuation2 = aAnYcst.aXYSYCVY;
                if (continuation2 != null) {
                    Result.Companion companion = Result.INSTANCE;
                    continuation2.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(e10)));
                    Unit unit2 = Unit.INSTANCE;
                }
            }
        } else {
            p167fe.MY3jR mY3jRAXYSYCVY3 = RFQ3AA8.eszJ2B0a.aXYSYCVY();
            if (mY3jRAXYSYCVY3 != null) {
                mY3jRAXYSYCVY3.zPJpxWz("GoogleSignInHandler", "GoogleSignIn Cancelled - resultCode: " + result.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_CODE java.lang.String());
            }
            Continuation continuation3 = aAnYcst.aXYSYCVY;
            if (continuation3 != null) {
                continuation3.resumeWith(Result.m429constructorimpl(null));
            }
        }
        aAnYcst.aXYSYCVY = null;
    }

    public final Object ivfTYNl(Continuation continuation) throws Throwable {
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        p167fe.MY3jR mY3jRAXYSYCVY = RFQ3AA8.eszJ2B0a.aXYSYCVY();
        if (mY3jRAXYSYCVY != null) {
            mY3jRAXYSYCVY.zPJpxWz("GoogleSignInHandler", "handleContinueClick: launching gmail activity");
        }
        FragmentActivity fragmentActivity = this.eszJ2B0a;
        if (fragmentActivity == null) {
            fragmentActivity = null;
        }
        if (fragmentActivity == null) {
            throw new IllegalStateException("PlatformContext must be a ComponentActivity");
        }
        this.aXYSYCVY = vI3TfJlk;
        GoogleSignInOptions googleSignInOptionsEszJ2B0a = new GoogleSignInOptions.MY3jR(GoogleSignInOptions.ca3iT).aXYSYCVY().dUI84(defpackage.MY3jR.eszJ2B0a.aXYSYCVY(), true).ivfTYNl(new Scope("https://www.googleapis.com/auth/gmail.readonly"), new Scope[0]).eszJ2B0a();
        Intrinsics.checkNotNullExpressionValue(googleSignInOptionsEszJ2B0a, "build(...)");
        sfw1o.AAnYcst aAnYcstEszJ2B0a = com.google.android.gms.auth.api.signin.MY3jR.eszJ2B0a(fragmentActivity, googleSignInOptionsEszJ2B0a);
        Intrinsics.checkNotNullExpressionValue(aAnYcstEszJ2B0a, "getClient(...)");
        by9d0b1.AAnYcst aAnYcstZDWsfFRp = zDWsfFRp();
        if (aAnYcstZDWsfFRp == null) {
            throw new IllegalStateException("Launcher not registered — call registerLauncher() in onCreate() first.");
        }
        Intent intentZ3luKc = aAnYcstEszJ2B0a.z3luKc();
        Intrinsics.checkNotNullExpressionValue(intentZ3luKc, "getSignInIntent(...)");
        aAnYcstZDWsfFRp.aXYSYCVY(intentZ3luKc);
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    public final void osx7Pl0E(ComponentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.eLbhX59K = activity.registerForActivityResult(new JQAVH(), new by9d0b1.MY3jR() { // from class: ee.MY3jR
            @Override // by9d0b1.MY3jR
            public final void eszJ2B0a(Object obj) {
                AAnYcst.dUI84(this.eszJ2B0a, (ActivityResult) obj);
            }
        });
    }

    public final by9d0b1.AAnYcst zDWsfFRp() {
        return this.eLbhX59K;
    }
}
