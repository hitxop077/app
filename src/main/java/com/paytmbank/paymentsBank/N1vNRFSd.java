package com.paytmbank.paymentsBank;

import G8.C7hy1o;
import G8.YcaGN;
import G8.ZIAa4n;
import android.app.Activity;
import android.app.Application;
import android.app.ProgressDialog;
import android.content.Intent;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import com.paytmbank.paymentsBank.customView.BankDebitCardViewHandler;
import com.paytmbank.paymentsBank.customView.DebitCardState;
import com.paytmbank.paymentsBank.utils.PaymentsBankHelper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.phoenix.api.H5Event;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class N1vNRFSd extends net.one97.paytm.phoenix.core.AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1950a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Bv3FS f1951b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Activity f1952c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Fi.RFQ3AA8 f1953d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ H5Event f1954e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ N1vNRFSd f1955f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Bv3FS bv3FS, Activity activity, Fi.RFQ3AA8 rfq3aa8, H5Event h5Event, N1vNRFSd n1vNRFSd, Continuation continuation) {
            super(2, continuation);
            this.f1951b = bv3FS;
            this.f1952c = activity;
            this.f1953d = rfq3aa8;
            this.f1954e = h5Event;
            this.f1955f = n1vNRFSd;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new MY3jR(this.f1951b, this.f1952c, this.f1953d, this.f1954e, this.f1955f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.f1950a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Bv3FS bv3FS = this.f1951b;
                this.f1950a = 1;
                obj = bv3FS.eszJ2B0a("LogoutPlugin", this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            aedbszp.MY3jR.aXYSYCVY(this.f1952c).zDWsfFRp(new Intent(PaymentBankConstants.TEMP_LOGOUT));
            C7hy1o.eszJ2B0a = false;
            this.f1953d.zDWsfFRp(this.f1954e, this.f1955f.mTWLV("true"));
            return Unit.INSTANCE;
        }
    }

    public N1vNRFSd() {
        super(p497q7.SFMiYa.OAUTH_LOGOUT);
    }

    public static final void rJCQt16(Activity activity, ProgressDialog progressDialog, boolean z10, Application application) {
        if (activity == null || activity.isFinishing() || activity.isDestroyed() || progressDialog == null) {
            return;
        }
        if (!z10) {
            if (progressDialog.isShowing()) {
                progressDialog.dismiss();
            }
        } else {
            if (progressDialog.isShowing()) {
                return;
            }
            progressDialog.setTitle("");
            progressDialog.setMessage(application.getString(YcaGN.pb_please_wait_progress_msg));
            progressDialog.setIndeterminate(true);
            progressDialog.show();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, android.app.ProgressDialog] */
    public static final void rtsRj(Ref.ObjectRef objectRef, Activity activity) {
        objectRef.element = new ProgressDialog(activity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) {
        final Activity activity;
        Application application;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidEvent(event, bridgeContext) || (activity = event.getActivity()) == null || (application = activity.getApplication()) == null) {
            return false;
        }
        BankDebitCardViewHandler.setCurrentCardState(DebitCardState.MASKED_CARD);
        BankDebitCardViewHandler.cancelTimer();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        activity.runOnUiThread(new Runnable() { // from class: G8.TPlO3
            @Override // java.lang.Runnable
            public final void run() {
                com.paytmbank.paymentsBank.N1vNRFSd.rtsRj(objectRef, activity);
            }
        });
        if (ZIAa4n.uTIfLNK0().uYRSwDm().booleanValue()) {
            Bv3FS bv3FSAXYSYCVY = Bv3FS.eLbhX59K.aXYSYCVY(JQAVH.aXYSYCVY.eszJ2B0a(application), Lx1jI.aXYSYCVY.eszJ2B0a(application));
            jAM6dcNA((ProgressDialog) objectRef.element, true, application, activity);
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new MY3jR(bv3FSAXYSYCVY, activity, bridgeContext, event, this, null), 3, null);
            jAM6dcNA((ProgressDialog) objectRef.element, false, application, activity);
        } else {
            C7hy1o.eszJ2B0a = false;
            aedbszp.MY3jR.aXYSYCVY(activity).zDWsfFRp(new Intent(PaymentBankConstants.TEMP_LOGOUT));
            bridgeContext.zDWsfFRp(event, mTWLV("true"));
        }
        PaymentsBankHelper.getImplListener().navigateToLogoutScreen(activity);
        return true;
    }

    public final void jAM6dcNA(final ProgressDialog progressDialog, final boolean z10, final Application application, final Activity activity) {
        if (activity != null) {
            activity.runOnUiThread(new Runnable() { // from class: G8.Q5YIo
                @Override // java.lang.Runnable
                public final void run() {
                    com.paytmbank.paymentsBank.N1vNRFSd.rJCQt16(activity, progressDialog, z10, application);
                }
            });
        }
    }

    public final JSONObject mTWLV(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(p497q7.SFMiYa.OAUTH_LOGOUT, str);
        return jSONObject;
    }
}
