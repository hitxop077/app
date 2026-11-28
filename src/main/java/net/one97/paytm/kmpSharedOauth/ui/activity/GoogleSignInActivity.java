package net.one97.paytm.kmpSharedOauth.ui.activity;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.material3.ZQB7k;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.RkdvoZ;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.graphics.IvVqPzQ;
import androidx.compose.ui.layout.UvR31Td;
import androidx.compose.ui.platform.ComposeView;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.kmpSharedOauth.ui.XR9Xco;
import org.json.JSONException;
import org.json.JSONObject;
import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0013\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00150\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00150\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00150\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001cR\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lnet/one97/paytm/kmpSharedOauth/ui/activity/GoogleSignInActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "Landroidx/compose/ui/platform/ComposeView;", "composeView", "Lnet/one97/paytm/kmpSharedOauth/viewmodel/AAnYcst;", "viewModel", "Lde/AAnYcst;", "result", "vX83xAS8", "(Landroidx/compose/ui/platform/ComposeView;Lnet/one97/paytm/kmpSharedOauth/viewmodel/AAnYcst;Lde/AAnYcst;)V", "", "emailConnected", "", "jeZdGEk", "(Z)Ljava/lang/String;", "Landroidx/compose/runtime/FjjWA4N;", "njNibPNp", "Landroidx/compose/runtime/FjjWA4N;", "showConnectEmailScreen", "vo5p9AUA", "isLoading", "gmzPK", "signInInProgress", "Lee/AAnYcst;", "zYD7SXW6", "Lee/AAnYcst;", "googleSignInHandler", "kmp-shared-oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GoogleSignInActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final FjjWA4N signInInProgress;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final FjjWA4N showConnectEmailScreen;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final FjjWA4N isLoading;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public p137ee.AAnYcst googleSignInHandler;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function2 {
        public final /* synthetic */ net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst gmzPK;
        public final /* synthetic */ ComposeView vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ ComposeView $composeView;
            final /* synthetic */ net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst $viewModel;
            int label;
            final /* synthetic */ GoogleSignInActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(GoogleSignInActivity googleSignInActivity, ComposeView composeView, net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst aAnYcst, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = googleSignInActivity;
                this.$composeView = composeView;
                this.$viewModel = aAnYcst;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void invokeSuspend$lambda$0(GoogleSignInActivity googleSignInActivity) {
                FjjWA4N fjjWA4N = googleSignInActivity.signInInProgress;
                Boolean bool = Boolean.TRUE;
                fjjWA4N.setValue(bool);
                googleSignInActivity.isLoading.setValue(bool);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void invokeSuspend$lambda$1(GoogleSignInActivity googleSignInActivity) {
                googleSignInActivity.isLoading.setValue(Boolean.FALSE);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void invokeSuspend$lambda$2(GoogleSignInActivity googleSignInActivity) {
                googleSignInActivity.signInInProgress.setValue(Boolean.FALSE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$composeView, this.$viewModel, continuation);
            }

            /* JADX WARN: Code duplicated, block: B:23:0x0056 A[Catch: all -> 0x0011, TryCatch #0 {all -> 0x0011, blocks: (B:5:0x000d, B:20:0x0050, B:23:0x0056, B:25:0x005e, B:26:0x006c, B:28:0x0072, B:32:0x007c, B:33:0x007f, B:34:0x0089, B:36:0x009b, B:37:0x00a9, B:39:0x00af, B:40:0x00b9, B:12:0x0029, B:14:0x0031, B:15:0x003f, B:17:0x0047), top: B:45:0x0009 }] */
            /* JADX WARN: Code duplicated, block: B:25:0x005e A[Catch: all -> 0x0011, TryCatch #0 {all -> 0x0011, blocks: (B:5:0x000d, B:20:0x0050, B:23:0x0056, B:25:0x005e, B:26:0x006c, B:28:0x0072, B:32:0x007c, B:33:0x007f, B:34:0x0089, B:36:0x009b, B:37:0x00a9, B:39:0x00af, B:40:0x00b9, B:12:0x0029, B:14:0x0031, B:15:0x003f, B:17:0x0047), top: B:45:0x0009 }] */
            /* JADX WARN: Code duplicated, block: B:28:0x0072 A[Catch: all -> 0x0011, TryCatch #0 {all -> 0x0011, blocks: (B:5:0x000d, B:20:0x0050, B:23:0x0056, B:25:0x005e, B:26:0x006c, B:28:0x0072, B:32:0x007c, B:33:0x007f, B:34:0x0089, B:36:0x009b, B:37:0x00a9, B:39:0x00af, B:40:0x00b9, B:12:0x0029, B:14:0x0031, B:15:0x003f, B:17:0x0047), top: B:45:0x0009 }] */
            /* JADX WARN: Code duplicated, block: B:30:0x007a  */
            /* JADX WARN: Code duplicated, block: B:31:0x007b  */
            /* JADX WARN: Code duplicated, block: B:34:0x0089 A[Catch: all -> 0x0011, TryCatch #0 {all -> 0x0011, blocks: (B:5:0x000d, B:20:0x0050, B:23:0x0056, B:25:0x005e, B:26:0x006c, B:28:0x0072, B:32:0x007c, B:33:0x007f, B:34:0x0089, B:36:0x009b, B:37:0x00a9, B:39:0x00af, B:40:0x00b9, B:12:0x0029, B:14:0x0031, B:15:0x003f, B:17:0x0047), top: B:45:0x0009 }] */
            /* JADX WARN: Code duplicated, block: B:36:0x009b A[Catch: all -> 0x0011, TryCatch #0 {all -> 0x0011, blocks: (B:5:0x000d, B:20:0x0050, B:23:0x0056, B:25:0x005e, B:26:0x006c, B:28:0x0072, B:32:0x007c, B:33:0x007f, B:34:0x0089, B:36:0x009b, B:37:0x00a9, B:39:0x00af, B:40:0x00b9, B:12:0x0029, B:14:0x0031, B:15:0x003f, B:17:0x0047), top: B:45:0x0009 }] */
            /* JADX WARN: Code duplicated, block: B:39:0x00af A[Catch: all -> 0x0011, TryCatch #0 {all -> 0x0011, blocks: (B:5:0x000d, B:20:0x0050, B:23:0x0056, B:25:0x005e, B:26:0x006c, B:28:0x0072, B:32:0x007c, B:33:0x007f, B:34:0x0089, B:36:0x009b, B:37:0x00a9, B:39:0x00af, B:40:0x00b9, B:12:0x0029, B:14:0x0031, B:15:0x003f, B:17:0x0047), top: B:45:0x0009 }] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                p107de.AAnYcst aAnYcst;
                p167fe.MY3jR mY3jRAXYSYCVY;
                p167fe.MY3jR mY3jRAXYSYCVY2;
                p167fe.MY3jR mY3jRAXYSYCVY3;
                p167fe.MY3jR mY3jRAXYSYCVY4;
                String strAXYSYCVY;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                String str = "";
                try {
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        final GoogleSignInActivity googleSignInActivity = this.this$0;
                        googleSignInActivity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.kmpSharedOauth.ui.activity.SFMiYa
                            @Override // java.lang.Runnable
                            public final void run() {
                                GoogleSignInActivity.AAnYcst.MY3jR.invokeSuspend$lambda$0(googleSignInActivity);
                            }
                        });
                        p167fe.MY3jR mY3jRAXYSYCVY5 = p167fe.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                        if (mY3jRAXYSYCVY5 != null) {
                            mY3jRAXYSYCVY5.eLbhX59K(defpackage.RFQ3AA8.eszJ2B0a.aXYSYCVY(), new ArrayList(), "", "");
                        }
                        p137ee.AAnYcst aAnYcst2 = this.this$0.googleSignInHandler;
                        if (aAnYcst2 != null) {
                            this.label = 1;
                            obj = aAnYcst2.ivfTYNl(this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            aAnYcst = null;
                        }
                        if (aAnYcst != null) {
                            p167fe.RFQ3AA8 rfq3aa8 = p167fe.RFQ3AA8.eszJ2B0a;
                            mY3jRAXYSYCVY3 = rfq3aa8.aXYSYCVY();
                            if (mY3jRAXYSYCVY3 != null) {
                                mY3jRAXYSYCVY3.eLbhX59K(defpackage.RFQ3AA8.eszJ2B0a.osx7Pl0E(), new ArrayList(), "", "");
                            }
                            mY3jRAXYSYCVY4 = rfq3aa8.aXYSYCVY();
                            if (mY3jRAXYSYCVY4 != null) {
                                strAXYSYCVY = aAnYcst.aXYSYCVY();
                                if (strAXYSYCVY == null) {
                                    str = strAXYSYCVY;
                                }
                                mY3jRAXYSYCVY4.zPJpxWz("CA-277583", str);
                            }
                            this.this$0.vX83xAS8(this.$composeView, this.$viewModel, aAnYcst);
                        } else {
                            final GoogleSignInActivity googleSignInActivity2 = this.this$0;
                            googleSignInActivity2.runOnUiThread(new Runnable() { // from class: net.one97.paytm.kmpSharedOauth.ui.activity.U080F
                                @Override // java.lang.Runnable
                                public final void run() {
                                    GoogleSignInActivity.AAnYcst.MY3jR.invokeSuspend$lambda$1(googleSignInActivity2);
                                }
                            });
                            p167fe.RFQ3AA8 rfq3aa9 = p167fe.RFQ3AA8.eszJ2B0a;
                            mY3jRAXYSYCVY = rfq3aa9.aXYSYCVY();
                            if (mY3jRAXYSYCVY != null) {
                                mY3jRAXYSYCVY.eLbhX59K(defpackage.RFQ3AA8.eszJ2B0a.dUI84(), new ArrayList(), "", "");
                            }
                            mY3jRAXYSYCVY2 = rfq3aa9.aXYSYCVY();
                            if (mY3jRAXYSYCVY2 != null) {
                                mY3jRAXYSYCVY2.aXYSYCVY(this.this$0.jeZdGEk(false));
                            }
                            this.this$0.finish();
                        }
                        final GoogleSignInActivity googleSignInActivity3 = this.this$0;
                        googleSignInActivity3.runOnUiThread(new Runnable() { // from class: net.one97.paytm.kmpSharedOauth.ui.activity.VI3TfJlk
                            @Override // java.lang.Runnable
                            public final void run() {
                                GoogleSignInActivity.AAnYcst.MY3jR.invokeSuspend$lambda$2(googleSignInActivity3);
                            }
                        });
                        return Unit.INSTANCE;
                    }
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    aAnYcst = (p107de.AAnYcst) obj;
                    if (aAnYcst != null) {
                        p167fe.RFQ3AA8 rfq3aa10 = p167fe.RFQ3AA8.eszJ2B0a;
                        mY3jRAXYSYCVY3 = rfq3aa10.aXYSYCVY();
                        if (mY3jRAXYSYCVY3 != null) {
                            mY3jRAXYSYCVY3.eLbhX59K(defpackage.RFQ3AA8.eszJ2B0a.osx7Pl0E(), new ArrayList(), "", "");
                        }
                        mY3jRAXYSYCVY4 = rfq3aa10.aXYSYCVY();
                        if (mY3jRAXYSYCVY4 != null) {
                            strAXYSYCVY = aAnYcst.aXYSYCVY();
                            if (strAXYSYCVY == null) {
                                str = strAXYSYCVY;
                            }
                            mY3jRAXYSYCVY4.zPJpxWz("CA-277583", str);
                        }
                        this.this$0.vX83xAS8(this.$composeView, this.$viewModel, aAnYcst);
                    } else {
                        final GoogleSignInActivity googleSignInActivity4 = this.this$0;
                        googleSignInActivity4.runOnUiThread(new Runnable() { // from class: net.one97.paytm.kmpSharedOauth.ui.activity.U080F
                            @Override // java.lang.Runnable
                            public final void run() {
                                GoogleSignInActivity.AAnYcst.MY3jR.invokeSuspend$lambda$1(googleSignInActivity4);
                            }
                        });
                        p167fe.RFQ3AA8 rfq3aa11 = p167fe.RFQ3AA8.eszJ2B0a;
                        mY3jRAXYSYCVY = rfq3aa11.aXYSYCVY();
                        if (mY3jRAXYSYCVY != null) {
                            mY3jRAXYSYCVY.eLbhX59K(defpackage.RFQ3AA8.eszJ2B0a.dUI84(), new ArrayList(), "", "");
                        }
                        mY3jRAXYSYCVY2 = rfq3aa11.aXYSYCVY();
                        if (mY3jRAXYSYCVY2 != null) {
                            mY3jRAXYSYCVY2.aXYSYCVY(this.this$0.jeZdGEk(false));
                        }
                        this.this$0.finish();
                    }
                    final GoogleSignInActivity googleSignInActivity5 = this.this$0;
                    googleSignInActivity5.runOnUiThread(new Runnable() { // from class: net.one97.paytm.kmpSharedOauth.ui.activity.VI3TfJlk
                        @Override // java.lang.Runnable
                        public final void run() {
                            GoogleSignInActivity.AAnYcst.MY3jR.invokeSuspend$lambda$2(googleSignInActivity5);
                        }
                    });
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    final GoogleSignInActivity googleSignInActivity6 = this.this$0;
                    googleSignInActivity6.runOnUiThread(new Runnable() { // from class: net.one97.paytm.kmpSharedOauth.ui.activity.VI3TfJlk
                        @Override // java.lang.Runnable
                        public final void run() {
                            GoogleSignInActivity.AAnYcst.MY3jR.invokeSuspend$lambda$2(googleSignInActivity6);
                        }
                    });
                    throw th2;
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public AAnYcst(ComposeView composeView, net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst aAnYcst) {
            this.vo5p9AUA = composeView;
            this.gmzPK = aAnYcst;
        }

        public static final Unit dUI84(GoogleSignInActivity googleSignInActivity, ComposeView composeView, net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst aAnYcst) {
            if (((Boolean) googleSignInActivity.signInInProgress.getValue()).booleanValue() || ((Boolean) googleSignInActivity.isLoading.getValue()).booleanValue()) {
                return Unit.INSTANCE;
            }
            kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new MY3jR(googleSignInActivity, composeView, aAnYcst, null), 3, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit oZ7qYn() {
            p167fe.RFQ3AA8 rfq3aa8 = p167fe.RFQ3AA8.eszJ2B0a;
            p167fe.MY3jR mY3jRAXYSYCVY = rfq3aa8.aXYSYCVY();
            if (mY3jRAXYSYCVY != null) {
                mY3jRAXYSYCVY.eLbhX59K(defpackage.RFQ3AA8.eszJ2B0a.qLLw0g(), new ArrayList(), "", "");
            }
            p167fe.MY3jR mY3jRAXYSYCVY2 = rfq3aa8.aXYSYCVY();
            String strOZ7qYn = mY3jRAXYSYCVY2 != null ? mY3jRAXYSYCVY2.oZ7qYn("gSignInTncUrl") : null;
            if (strOZ7qYn == null || strOZ7qYn.length() == 0) {
                strOZ7qYn = "https://paytm.com/company/terms-and-conditions?company=one97&tab=terms";
            }
            p167fe.MY3jR mY3jRAXYSYCVY3 = rfq3aa8.aXYSYCVY();
            if (mY3jRAXYSYCVY3 != null) {
                mY3jRAXYSYCVY3.eszJ2B0a(strOZ7qYn, "Terms and Conditions");
            }
            return Unit.INSTANCE;
        }

        public static final Unit osx7Pl0E(GoogleSignInActivity googleSignInActivity) {
            googleSignInActivity.showConnectEmailScreen.setValue(Boolean.FALSE);
            p167fe.MY3jR mY3jRAXYSYCVY = p167fe.RFQ3AA8.eszJ2B0a.aXYSYCVY();
            if (mY3jRAXYSYCVY != null) {
                mY3jRAXYSYCVY.eLbhX59K(defpackage.RFQ3AA8.eszJ2B0a.oZ7qYn(), new ArrayList(), "", "");
            }
            googleSignInActivity.finish();
            return Unit.INSTANCE;
        }

        public static final Unit rjljd6i() {
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            ivfTYNl((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void ivfTYNl(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-1122665094, i10, -1, "net.one97.paytm.kmpSharedOauth.ui.activity.GoogleSignInActivity.onCreate.<anonymous> (GoogleSignInActivity.kt:68)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = Wg91SLQ.osx7Pl0E(mY3jR, 0.0f, 1, null);
            final GoogleSignInActivity googleSignInActivity = GoogleSignInActivity.this;
            final ComposeView composeView = this.vo5p9AUA;
            final net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst aAnYcst = this.gmzPK;
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhOsx7Pl0E);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR3.eszJ2B0a();
            if (sFMiYa.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa.rjljd6i();
            if (sFMiYa.eImdmIyv()) {
                sFMiYa.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYa.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            boolean zBooleanValue = ((Boolean) googleSignInActivity.showConnectEmailScreen.getValue()).booleanValue();
            sFMiYa.rJCQt16(-533919395);
            boolean zANB31q = sFMiYa.aNB31q(googleSignInActivity);
            Object objSgXstV = sFMiYa.sgXstV();
            if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: net.one97.paytm.kmpSharedOauth.ui.activity.JQAVH
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return GoogleSignInActivity.AAnYcst.osx7Pl0E(googleSignInActivity);
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            Function0 function0 = (Function0) objSgXstV;
            sFMiYa.uYRSwDm();
            sFMiYa.rJCQt16(-533908140);
            boolean zANB31q2 = sFMiYa.aNB31q(googleSignInActivity) | sFMiYa.aNB31q(composeView) | sFMiYa.aNB31q(aAnYcst);
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (zANB31q2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new Function0() { // from class: net.one97.paytm.kmpSharedOauth.ui.activity.Lx1jI
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return GoogleSignInActivity.AAnYcst.dUI84(googleSignInActivity, composeView, aAnYcst);
                    }
                };
                sFMiYa.z3luKc(objSgXstV2);
            }
            Function0 function1 = (Function0) objSgXstV2;
            sFMiYa.uYRSwDm();
            sFMiYa.rJCQt16(-533849960);
            Object objSgXstV3 = sFMiYa.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR4 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV3 == mY3jR4.eszJ2B0a()) {
                objSgXstV3 = new Function0() { // from class: net.one97.paytm.kmpSharedOauth.ui.activity.Bv3FS
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return GoogleSignInActivity.AAnYcst.oZ7qYn();
                    }
                };
                sFMiYa.z3luKc(objSgXstV3);
            }
            sFMiYa.uYRSwDm();
            net.one97.paytm.kmpSharedOauth.ui.Lx1jI.yxejkub(zBooleanValue, function0, function1, (Function0) objSgXstV3, null, aAnYcst, sFMiYa, 3072, 16);
            sFMiYa.rJCQt16(-533830869);
            if (((Boolean) googleSignInActivity.isLoading.getValue()).booleanValue()) {
                androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(Wg91SLQ.osx7Pl0E(mY3jR, 0.0f, 1, null), IvVqPzQ.aXYSYCVY(855638016), null, 2, null);
                sFMiYa.rJCQt16(-533822083);
                Object objSgXstV4 = sFMiYa.sgXstV();
                if (objSgXstV4 == mY3jR4.eszJ2B0a()) {
                    objSgXstV4 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    sFMiYa.z3luKc(objSgXstV4);
                }
                androidx.compose.foundation.interaction.VVpVRy vVpVRy = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV4;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(-533818212);
                Object objSgXstV5 = sFMiYa.sgXstV();
                if (objSgXstV5 == mY3jR4.eszJ2B0a()) {
                    objSgXstV5 = new Function0() { // from class: net.one97.paytm.kmpSharedOauth.ui.activity.VVpVRy
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return GoogleSignInActivity.AAnYcst.rjljd6i();
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV5);
                }
                sFMiYa.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhZDWsfFRp, vVpVRy, null, false, null, null, (Function0) objSgXstV5, 28, null);
                UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
                RkdvoZ rkdvoZZDWsfFRp2 = sFMiYa.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhAXYSYCVY);
                Function0 function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
                if (sFMiYa.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa.rjljd6i();
                if (sFMiYa.eImdmIyv()) {
                    sFMiYa.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYa.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYa);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn2, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
                Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
                ZQB7k.aXYSYCVY(null, 0L, 0.0f, 0L, 0, sFMiYa, 0, 31);
                sFMiYa.dUI84();
            }
            sFMiYa.uYRSwDm();
            sFMiYa.dUI84();
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements p107de.MY3jR {
        public final /* synthetic */ GoogleSignInActivity aXYSYCVY;
        public final /* synthetic */ ComposeView eLbhX59K;
        public final /* synthetic */ p107de.AAnYcst eszJ2B0a;
        public final /* synthetic */ net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst zDWsfFRp;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements Function2 {
            public final /* synthetic */ GoogleSignInActivity njNibPNp;

            public AAnYcst(GoogleSignInActivity googleSignInActivity) {
                this.njNibPNp = googleSignInActivity;
            }

            public static final Unit ivfTYNl(GoogleSignInActivity googleSignInActivity) {
                googleSignInActivity.finish();
                return Unit.INSTANCE;
            }

            public static final Unit zDWsfFRp(GoogleSignInActivity googleSignInActivity) {
                googleSignInActivity.finish();
                return Unit.INSTANCE;
            }

            public final void eLbhX59K(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(-1104180594, i10, -1, "net.one97.paytm.kmpSharedOauth.ui.activity.GoogleSignInActivity.callTokenExchangeApi.<no name provided>.onSuccess.<anonymous>.<anonymous> (GoogleSignInActivity.kt:165)");
                }
                androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = Wg91SLQ.osx7Pl0E(mY3jR, 0.0f, 1, null);
                final GoogleSignInActivity googleSignInActivity = this.njNibPNp;
                UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
                RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhOsx7Pl0E);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                if (sFMiYa.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa.rjljd6i();
                if (sFMiYa.eImdmIyv()) {
                    sFMiYa.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYa.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR2.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR2.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                sFMiYa.rJCQt16(904158845);
                boolean zANB31q = sFMiYa.aNB31q(googleSignInActivity);
                Object objSgXstV = sFMiYa.sgXstV();
                if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.kmpSharedOauth.ui.activity.GU39Hcg
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return GoogleSignInActivity.MY3jR.AAnYcst.zDWsfFRp(googleSignInActivity);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                Function0 function0 = (Function0) objSgXstV;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(904162877);
                boolean zANB31q2 = sFMiYa.aNB31q(googleSignInActivity);
                Object objSgXstV2 = sFMiYa.sgXstV();
                if (zANB31q2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function0() { // from class: net.one97.paytm.kmpSharedOauth.ui.activity.HicDZW
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return GoogleSignInActivity.MY3jR.AAnYcst.ivfTYNl(googleSignInActivity);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV2);
                }
                sFMiYa.uYRSwDm();
                net.one97.paytm.kmpSharedOauth.ui.VI3TfJlk.eLbhX59K(function0, mY3jR, (Function0) objSgXstV2, sFMiYa, 48, 0);
                sFMiYa.dUI84();
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                eLbhX59K((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.kmpSharedOauth.ui.activity.GoogleSignInActivity$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1640MY3jR implements Function2 {
            public final /* synthetic */ net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst gmzPK;
            public final /* synthetic */ GoogleSignInActivity njNibPNp;
            public final /* synthetic */ ComposeView vo5p9AUA;
            public final /* synthetic */ p107de.AAnYcst zYD7SXW6;

            public C1640MY3jR(GoogleSignInActivity googleSignInActivity, ComposeView composeView, net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst aAnYcst, p107de.AAnYcst aAnYcst2) {
                this.njNibPNp = googleSignInActivity;
                this.vo5p9AUA = composeView;
                this.gmzPK = aAnYcst;
                this.zYD7SXW6 = aAnYcst2;
            }

            public static final Unit dUI84(GoogleSignInActivity googleSignInActivity) {
                googleSignInActivity.finish();
                return Unit.INSTANCE;
            }

            public static final Unit ivfTYNl(final GoogleSignInActivity googleSignInActivity, ComposeView composeView, net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst aAnYcst, p107de.AAnYcst aAnYcst2) {
                p167fe.MY3jR mY3jRAXYSYCVY = p167fe.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                if (mY3jRAXYSYCVY != null) {
                    mY3jRAXYSYCVY.eLbhX59K(defpackage.RFQ3AA8.eszJ2B0a.uYRSwDm(), new ArrayList(), "", "");
                }
                googleSignInActivity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.kmpSharedOauth.ui.activity.W7Cnq5
                    @Override // java.lang.Runnable
                    public final void run() {
                        GoogleSignInActivity.MY3jR.C1640MY3jR.osx7Pl0E(googleSignInActivity);
                    }
                });
                googleSignInActivity.vX83xAS8(composeView, aAnYcst, aAnYcst2);
                return Unit.INSTANCE;
            }

            public static final void osx7Pl0E(GoogleSignInActivity googleSignInActivity) {
                FjjWA4N fjjWA4N = googleSignInActivity.isLoading;
                Boolean bool = Boolean.TRUE;
                fjjWA4N.setValue(bool);
                googleSignInActivity.signInInProgress.setValue(bool);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                zDWsfFRp((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void zDWsfFRp(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(-1964293577, i10, -1, "net.one97.paytm.kmpSharedOauth.ui.activity.GoogleSignInActivity.callTokenExchangeApi.<no name provided>.onFailure.<anonymous>.<anonymous> (GoogleSignInActivity.kt:191)");
                }
                androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = Wg91SLQ.osx7Pl0E(mY3jR, 0.0f, 1, null);
                final GoogleSignInActivity googleSignInActivity = this.njNibPNp;
                final ComposeView composeView = this.vo5p9AUA;
                final net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst aAnYcst = this.gmzPK;
                final p107de.AAnYcst aAnYcst2 = this.zYD7SXW6;
                UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
                RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhOsx7Pl0E);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                if (sFMiYa.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa.rjljd6i();
                if (sFMiYa.eImdmIyv()) {
                    sFMiYa.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYa.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR2.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR2.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                sFMiYa.rJCQt16(942787848);
                boolean zANB31q = sFMiYa.aNB31q(googleSignInActivity) | sFMiYa.aNB31q(composeView) | sFMiYa.aNB31q(aAnYcst) | sFMiYa.mTWLV(aAnYcst2);
                Object objSgXstV = sFMiYa.sgXstV();
                if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.kmpSharedOauth.ui.activity.N1vNRFSd
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return GoogleSignInActivity.MY3jR.C1640MY3jR.ivfTYNl(googleSignInActivity, composeView, aAnYcst, aAnYcst2);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                Function0 function0 = (Function0) objSgXstV;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(942810148);
                boolean zANB31q2 = sFMiYa.aNB31q(googleSignInActivity);
                Object objSgXstV2 = sFMiYa.sgXstV();
                if (zANB31q2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function0() { // from class: net.one97.paytm.kmpSharedOauth.ui.activity.XbU7b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return GoogleSignInActivity.MY3jR.C1640MY3jR.dUI84(googleSignInActivity);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV2);
                }
                sFMiYa.uYRSwDm();
                XR9Xco.zDWsfFRp(true, function0, (Function0) objSgXstV2, mY3jR, ((Boolean) googleSignInActivity.isLoading.getValue()).booleanValue(), sFMiYa, 3078, 0);
                sFMiYa.dUI84();
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
            }
        }

        public MY3jR(p107de.AAnYcst aAnYcst, GoogleSignInActivity googleSignInActivity, ComposeView composeView, net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst aAnYcst2) {
            this.eszJ2B0a = aAnYcst;
            this.aXYSYCVY = googleSignInActivity;
            this.eLbhX59K = composeView;
            this.zDWsfFRp = aAnYcst2;
        }

        public static final void dUI84(GoogleSignInActivity googleSignInActivity, ComposeView composeView) {
            googleSignInActivity.isLoading.setValue(Boolean.FALSE);
            googleSignInActivity.showConnectEmailScreen.setValue(Boolean.TRUE);
            p167fe.MY3jR mY3jRAXYSYCVY = p167fe.RFQ3AA8.eszJ2B0a.aXYSYCVY();
            if (mY3jRAXYSYCVY != null) {
                mY3jRAXYSYCVY.aXYSYCVY(googleSignInActivity.jeZdGEk(true));
            }
            if (composeView != null) {
                composeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1104180594, true, new AAnYcst(googleSignInActivity)));
            }
        }

        public static final void ivfTYNl(GoogleSignInActivity googleSignInActivity, ComposeView composeView, net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst aAnYcst, p107de.AAnYcst aAnYcst2) {
            googleSignInActivity.isLoading.setValue(Boolean.FALSE);
            if (composeView != null) {
                composeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1964293577, true, new C1640MY3jR(googleSignInActivity, composeView, aAnYcst, aAnYcst2)));
            }
        }

        public static final void osx7Pl0E(GoogleSignInActivity googleSignInActivity) {
            googleSignInActivity.isLoading.setValue(Boolean.FALSE);
        }

        @Override // p107de.MY3jR
        public void eszJ2B0a(String rawResponse, String headers) {
            String strAXYSYCVY;
            Intrinsics.checkNotNullParameter(rawResponse, "rawResponse");
            Intrinsics.checkNotNullParameter(headers, "headers");
            p167fe.RFQ3AA8 rfq3aa8 = p167fe.RFQ3AA8.eszJ2B0a;
            p167fe.MY3jR mY3jRAXYSYCVY = rfq3aa8.aXYSYCVY();
            if (mY3jRAXYSYCVY != null) {
                mY3jRAXYSYCVY.eLbhX59K(defpackage.RFQ3AA8.eszJ2B0a.uTIfLNK0(), new ArrayList(), "", "");
            }
            p167fe.MY3jR mY3jRAXYSYCVY2 = rfq3aa8.aXYSYCVY();
            if (mY3jRAXYSYCVY2 != null) {
                String strIvfTYNl = defpackage.LNd998w.eszJ2B0a.ivfTYNl();
                p107de.AAnYcst aAnYcst = this.eszJ2B0a;
                if (aAnYcst == null || (strAXYSYCVY = aAnYcst.aXYSYCVY()) == null) {
                    strAXYSYCVY = "";
                }
                mY3jRAXYSYCVY2.rjljd6i(strIvfTYNl, strAXYSYCVY);
            }
            p167fe.MY3jR mY3jRAXYSYCVY3 = rfq3aa8.aXYSYCVY();
            if (mY3jRAXYSYCVY3 != null) {
                mY3jRAXYSYCVY3.rjljd6i(defpackage.LNd998w.eszJ2B0a.zDWsfFRp(), String.valueOf(defpackage.AAnYcst.eszJ2B0a.eLbhX59K()));
            }
            p167fe.MY3jR mY3jRAXYSYCVY4 = rfq3aa8.aXYSYCVY();
            if (mY3jRAXYSYCVY4 != null) {
                mY3jRAXYSYCVY4.eLbhX59K(defpackage.RFQ3AA8.eszJ2B0a.ivfTYNl(), new ArrayList(), "", "");
            }
            final GoogleSignInActivity googleSignInActivity = this.aXYSYCVY;
            final ComposeView composeView = this.eLbhX59K;
            googleSignInActivity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.kmpSharedOauth.ui.activity.LNd998w
                @Override // java.lang.Runnable
                public final void run() {
                    GoogleSignInActivity.MY3jR.dUI84(googleSignInActivity, composeView);
                }
            });
        }

        @Override // p107de.MY3jR
        public void onFailure(String rawResponse) {
            int iAXYSYCVY;
            Intrinsics.checkNotNullParameter(rawResponse, "rawResponse");
            p167fe.RFQ3AA8 rfq3aa8 = p167fe.RFQ3AA8.eszJ2B0a;
            p167fe.MY3jR mY3jRAXYSYCVY = rfq3aa8.aXYSYCVY();
            if (mY3jRAXYSYCVY != null) {
                mY3jRAXYSYCVY.rjljd6i(defpackage.LNd998w.eszJ2B0a.zDWsfFRp(), String.valueOf(defpackage.AAnYcst.eszJ2B0a.aXYSYCVY()));
            }
            p167fe.MY3jR mY3jRAXYSYCVY2 = rfq3aa8.aXYSYCVY();
            int iOsx7Pl0E = mY3jRAXYSYCVY2 != null ? mY3jRAXYSYCVY2.osx7Pl0E(defpackage.LNd998w.eszJ2B0a.eszJ2B0a(), 0) : 0;
            p167fe.MY3jR mY3jRAXYSYCVY3 = rfq3aa8.aXYSYCVY();
            if (mY3jRAXYSYCVY3 != null) {
                defpackage.LNd998w lNd998w = defpackage.LNd998w.eszJ2B0a;
                iAXYSYCVY = mY3jRAXYSYCVY3.qLLw0g(lNd998w.eszJ2B0a(), lNd998w.aXYSYCVY());
            } else {
                iAXYSYCVY = 0;
            }
            if (iAXYSYCVY == 0) {
                iAXYSYCVY = defpackage.LNd998w.eszJ2B0a.aXYSYCVY();
            }
            p167fe.MY3jR mY3jRAXYSYCVY4 = rfq3aa8.aXYSYCVY();
            if (mY3jRAXYSYCVY4 != null) {
                mY3jRAXYSYCVY4.eLbhX59K(defpackage.RFQ3AA8.eszJ2B0a.q1ORKN(), CollectionsKt.arrayListOf(String.valueOf(rawResponse)), "", "");
            }
            if (iOsx7Pl0E >= iAXYSYCVY) {
                final GoogleSignInActivity googleSignInActivity = this.aXYSYCVY;
                googleSignInActivity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.kmpSharedOauth.ui.activity.RFQ3AA8
                    @Override // java.lang.Runnable
                    public final void run() {
                        GoogleSignInActivity.MY3jR.osx7Pl0E(googleSignInActivity);
                    }
                });
                p167fe.MY3jR mY3jRAXYSYCVY5 = rfq3aa8.aXYSYCVY();
                if (mY3jRAXYSYCVY5 != null) {
                    mY3jRAXYSYCVY5.aXYSYCVY(this.aXYSYCVY.jeZdGEk(false));
                }
                this.aXYSYCVY.finish();
                return;
            }
            p167fe.MY3jR mY3jRAXYSYCVY6 = rfq3aa8.aXYSYCVY();
            if (mY3jRAXYSYCVY6 != null) {
                mY3jRAXYSYCVY6.dUI84(defpackage.LNd998w.eszJ2B0a.eszJ2B0a(), iOsx7Pl0E + 1);
            }
            final GoogleSignInActivity googleSignInActivity2 = this.aXYSYCVY;
            final ComposeView composeView = this.eLbhX59K;
            final net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst aAnYcst = this.zDWsfFRp;
            final p107de.AAnYcst aAnYcst2 = this.eszJ2B0a;
            googleSignInActivity2.runOnUiThread(new Runnable() { // from class: net.one97.paytm.kmpSharedOauth.ui.activity.AAnYcst
                @Override // java.lang.Runnable
                public final void run() {
                    GoogleSignInActivity.MY3jR.ivfTYNl(googleSignInActivity2, composeView, aAnYcst, aAnYcst2);
                }
            });
        }
    }

    public GoogleSignInActivity() {
        Boolean bool = Boolean.FALSE;
        this.showConnectEmailScreen = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
        this.isLoading = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
        this.signInInProgress = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
    }

    public static final void dalcauvV(GoogleSignInActivity googleSignInActivity) {
        googleSignInActivity.isLoading.setValue(Boolean.TRUE);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        super.attachBaseContext(newBase);
    }

    public final String jeZdGEk(boolean emailConnected) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("data", "email_connected:" + emailConnected);
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void vX83xAS8(ComposeView composeView, net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst viewModel, p107de.AAnYcst result) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(result, "result");
        runOnUiThread(new Runnable() { // from class: net.one97.paytm.kmpSharedOauth.ui.activity.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                GoogleSignInActivity.dalcauvV(this.njNibPNp);
            }
        });
        String strEszJ2B0a = result.eszJ2B0a();
        if (strEszJ2B0a == null) {
            strEszJ2B0a = "";
        }
        String strAXYSYCVY = result.aXYSYCVY();
        viewModel.zDWsfFRp(strEszJ2B0a, strAXYSYCVY != null ? strAXYSYCVY : "", new MY3jR(result, this, composeView, viewModel));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        p167fe.RFQ3AA8 rfq3aa8 = p167fe.RFQ3AA8.eszJ2B0a;
        p167fe.MY3jR mY3jRAXYSYCVY = rfq3aa8.aXYSYCVY();
        if (mY3jRAXYSYCVY != null) {
            mY3jRAXYSYCVY.zPJpxWz(pJAFbdR.fxqyjqqiYWXZyW, "ONcREATE:GoogleSignInActivity");
        }
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        getWindow().clearFlags(2);
        getWindow().addFlags(ConstantsKt.MINIMUM_BLOCK_SIZE);
        getWindow().clearFlags(201326592);
        setContentView(p047be.RFQ3AA8.activity_google_sign_in);
        p167fe.MY3jR mY3jRAXYSYCVY2 = rfq3aa8.aXYSYCVY();
        if (mY3jRAXYSYCVY2 != null) {
            mY3jRAXYSYCVY2.dUI84(defpackage.LNd998w.eszJ2B0a.eszJ2B0a(), 0);
        }
        p137ee.AAnYcst aAnYcst = new p137ee.AAnYcst(this);
        this.googleSignInHandler = aAnYcst;
        aAnYcst.osx7Pl0E(this);
        net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst aAnYcst2 = new net.one97.paytm.kmpSharedOauth.viewmodel.AAnYcst(new p198ge.MY3jR(rfq3aa8.aXYSYCVY()), YcaGN.eszJ2B0a(Q5YIo.eszJ2B0a()));
        this.showConnectEmailScreen.setValue(Boolean.TRUE);
        ComposeView composeView = (ComposeView) findViewById(p047be.AAnYcst.composeView);
        composeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1122665094, true, new AAnYcst(composeView, aAnYcst2)));
    }
}
