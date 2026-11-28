package p596tg;

import android.app.PendingIntent;
import android.content.IntentSender;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.VI3TfJlk;
import bvyou.Lx1jI;
import by9d0b1.AAnYcst;
import com.google.android.gms.auth.api.credentials.HintRequest;
import com.google.android.gms.auth.api.identity.GetPhoneNumberHintIntentRequest;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.oauth.utils.OAuthUtils;
import p261ig.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class XR9Xco {
    public final WeakReference aXYSYCVY;
    public final AAnYcst eLbhX59K;
    public final Function2 eszJ2B0a;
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

    public XR9Xco(Fragment fragment, Function2 onResult) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        this.eszJ2B0a = onResult;
        this.aXYSYCVY = new WeakReference(fragment);
        AAnYcst aAnYcstRegisterForActivityResult = fragment.registerForActivityResult(new Lx1jI(), new by9d0b1.MY3jR() { // from class: tg.O5Z56VT6
            @Override // by9d0b1.MY3jR
            public final void eszJ2B0a(Object obj) {
                XR9Xco.ivfTYNl(this.eszJ2B0a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(aAnYcstRegisterForActivityResult, "registerForActivityResult(...)");
        this.eLbhX59K = aAnYcstRegisterForActivityResult;
    }

    public static final void ivfTYNl(XR9Xco xR9Xco, ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        xR9Xco.eszJ2B0a.invoke(Integer.valueOf(result.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_CODE java.lang.String()), result.getData());
    }

    public static final void qLLw0g(Function0 function0, XR9Xco xR9Xco, Exception error) {
        Intrinsics.checkNotNullParameter(error, "error");
        error.getMessage();
        p685wg.MY3jR mY3jR = p685wg.MY3jR.eszJ2B0a;
        String message = error.getMessage();
        if (message == null) {
            message = "";
        }
        mY3jR.qLLw0g(message);
        function0.invoke();
        xR9Xco.eszJ2B0a.invoke(0, null);
    }

    public static final Unit rjljd6i(Function0 function0, XR9Xco xR9Xco, Function0 function1, PendingIntent pendingIntent) {
        IntentSender intentSender = pendingIntent.getIntentSender();
        Intrinsics.checkNotNullExpressionValue(intentSender, "getIntentSender(...)");
        p685wg.MY3jR.eszJ2B0a.q1ORKN();
        xR9Xco.q1ORKN(intentSender, function1, function0);
        return Unit.INSTANCE;
    }

    public static final void zPJpxWz(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    public final void dUI84(FragmentActivity fragmentActivity, Function0 function0, Function0 function1) {
        HintRequest hintRequestEszJ2B0a = new HintRequest.MY3jR().eLbhX59K(true).eszJ2B0a();
        Intrinsics.checkNotNullExpressionValue(hintRequestEszJ2B0a, "build(...)");
        PendingIntent pendingIntentZ3luKc = y43rtgh.MY3jR.eszJ2B0a(fragmentActivity).z3luKc(hintRequestEszJ2B0a);
        Intrinsics.checkNotNullExpressionValue(pendingIntentZ3luKc, "getHintPickerIntent(...)");
        IntentSender intentSender = pendingIntentZ3luKc.getIntentSender();
        if (intentSender != null) {
            p685wg.MY3jR.eszJ2B0a.q1ORKN();
            q1ORKN(intentSender, function0, function1);
        } else {
            p685wg.MY3jR.oZ7qYn(p685wg.MY3jR.eszJ2B0a, null, 1, null);
            function1.invoke();
            this.eszJ2B0a.invoke(0, null);
        }
    }

    public final void oZ7qYn(FragmentActivity fragmentActivity, final Function0 function0, final Function0 function1) {
        GetPhoneNumberHintIntentRequest getPhoneNumberHintIntentRequestEszJ2B0a = GetPhoneNumberHintIntentRequest.qLLw0g().eszJ2B0a();
        Intrinsics.checkNotNullExpressionValue(getPhoneNumberHintIntentRequestEszJ2B0a, "build(...)");
        Task taskZPJpxWz = yhxg440f.MY3jR.eszJ2B0a(fragmentActivity).zPJpxWz(getPhoneNumberHintIntentRequestEszJ2B0a);
        final Function1 function2 = new Function1() { // from class: tg.AXWzg4r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return XR9Xco.rjljd6i(function1, this, function0, (PendingIntent) obj);
            }
        };
        taskZPJpxWz.oZ7qYn(new OnSuccessListener() { // from class: tg.JmXmcSi
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                XR9Xco.zPJpxWz(function2, obj);
            }
        }).ivfTYNl(new OnFailureListener() { // from class: tg.Jg4Z0Io9
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                XR9Xco.qLLw0g(function1, this, exc);
            }
        });
    }

    public final void osx7Pl0E(FragmentActivity activity, Function0 onPickerShown, Function0 onStartFailed) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onPickerShown, "onPickerShown");
        Intrinsics.checkNotNullParameter(onStartFailed, "onStartFailed");
        if (!LNd998w.bsO5Vo().iQJlO()) {
            onStartFailed.invoke();
        } else if (OAuthUtils.gA0EO().booleanValue()) {
            dUI84(activity, onPickerShown, onStartFailed);
        } else {
            oZ7qYn(activity, onPickerShown, onStartFailed);
        }
    }

    public final void q1ORKN(IntentSender sender, Function0 onPickerShown, Function0 onStartFailed) {
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(onPickerShown, "onPickerShown");
        Intrinsics.checkNotNullParameter(onStartFailed, "onStartFailed");
        Fragment fragment = (Fragment) this.aXYSYCVY.get();
        if (fragment != null && fragment.isAdded() && fragment.getLifecycle().aXYSYCVY().isAtLeast(VI3TfJlk.AAnYcst.STARTED)) {
            onPickerShown.invoke();
            p685wg.MY3jR.eszJ2B0a.rjljd6i();
            this.eLbhX59K.aXYSYCVY(new IntentSenderRequest.MY3jR(sender).eszJ2B0a());
        } else {
            p685wg.MY3jR.eszJ2B0a.dUI84("host_not_started");
            onStartFailed.invoke();
            this.eszJ2B0a.invoke(0, null);
        }
    }
}
