package net.one97.paytm.oauth.sdk;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.ProgressBar;
import com.google.android.gms.common.data.kSd.tqdchUKWAvwgVj;
import com.paytm.network.utils.ErrorUtility;
import com.paytm.sprint.sdk.analytics.SprintAnalyticsParams;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.Observable;
import java.util.Observer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.HUx1xD;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.activity.OAuthBaseActivity;
import net.one97.paytm.oauth.h5.AliKj1I;
import net.one97.paytm.oauth.h5.Qq2TyU2J;
import net.one97.paytm.oauth.models.OAuthResponse;
import net.one97.paytm.oauth.utils.CuakH3s9;
import net.one97.paytm.oauth.utils.OAuthPreferenceHelper;
import net.one97.paytm.oauth.utils.OAuthUtils;
import net.one97.paytm.oauth.utils.ZKBAd;
import p261ig.NUIvmoc;
import p497q7.AXWzg4r;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u001e\u0010\rJ\u000f\u0010\u001f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001f\u0010\u0003R\u0014\u0010\"\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010/\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010!R\u0016\u00101\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010%R\u0016\u00103\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010%R\u0016\u00105\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010%R\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108¨\u0006:"}, d2 = {"Lnet/one97/paytm/oauth/sdk/ClientLoginAndRefreshTokenActivity;", "Lnet/one97/paytm/oauth/activity/OAuthBaseActivity;", "<init>", "()V", "Lq7/N1vNRFSd;", "data", "", "c7YX1WU9", "(Lq7/N1vNRFSd;)Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "onActivityResult", "(IILandroid/content/Intent;)V", "onResume", "onDestroy", "nhkrxQ", "jac3rpKK", "tEbMphw", SFMiYa.KEY_SOCIAL_LOGIN_TYPE, "rNBr2J6", "(Ljava/lang/String;)V", "message", "qfNLGfG", "xDFeab8G", "unpHX", "gmzPK", "Ljava/lang/String;", "extraShowCircularProgress", "", "zYD7SXW6", "Z", "enableProgress", "Lmg/LNd998w;", "xINpNt2d", "Lmg/LNd998w;", "binding", "fdmP9GD", "I", "requestCodeModule", "vskcqLTQ", "flowType", "pz7TsV", "hasCallBackReceivedFromH5", "dNE3s", "isRedirectedToH5Page", "i2VlO", "finishActivity", "Lkotlinx/coroutines/QChIE25g;", "zigsCJW", "Lkotlinx/coroutines/QChIE25g;", "exceptionHandler", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ClientLoginAndRefreshTokenActivity extends OAuthBaseActivity {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public boolean isRedirectedToH5Page;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public String flowType;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public p385mg.LNd998w binding;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final String extraShowCircularProgress = "extra_show_circular_progress";

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public boolean enableProgress = true;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final int requestCodeModule = 1001;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public boolean hasCallBackReceivedFromH5 = true;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public boolean finishActivity = true;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final QChIE25g exceptionHandler = new RFQ3AA8(QChIE25g.mK94T);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements p497q7.XbU7b {
            public final /* synthetic */ ClientLoginAndRefreshTokenActivity eszJ2B0a;

            /* JADX INFO: renamed from: net.one97.paytm.oauth.sdk.ClientLoginAndRefreshTokenActivity$AAnYcst$MY3jR$AAnYcst, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1701AAnYcst extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ ClientLoginAndRefreshTokenActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C1701AAnYcst(ClientLoginAndRefreshTokenActivity clientLoginAndRefreshTokenActivity, Continuation<? super C1701AAnYcst> continuation) {
                    super(2, continuation);
                    this.this$0 = clientLoginAndRefreshTokenActivity;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C1701AAnYcst(this.this$0, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    p385mg.LNd998w lNd998w = this.this$0.binding;
                    if (lNd998w == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        lNd998w = null;
                    }
                    ProgressBar progressBarCircular = lNd998w.vo5p9AUA;
                    Intrinsics.checkNotNullExpressionValue(progressBarCircular, "progressBarCircular");
                    ZKBAd.aXYSYCVY(progressBarCircular);
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((C1701AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: renamed from: net.one97.paytm.oauth.sdk.ClientLoginAndRefreshTokenActivity$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1702MY3jR extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ ClientLoginAndRefreshTokenActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C1702MY3jR(ClientLoginAndRefreshTokenActivity clientLoginAndRefreshTokenActivity, Continuation<? super C1702MY3jR> continuation) {
                    super(2, continuation);
                    this.this$0 = clientLoginAndRefreshTokenActivity;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C1702MY3jR(this.this$0, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    p385mg.LNd998w lNd998w = this.this$0.binding;
                    if (lNd998w == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        lNd998w = null;
                    }
                    ProgressBar progressBarCircular = lNd998w.vo5p9AUA;
                    Intrinsics.checkNotNullExpressionValue(progressBarCircular, "progressBarCircular");
                    ZKBAd.aXYSYCVY(progressBarCircular);
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((C1702MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            public MY3jR(ClientLoginAndRefreshTokenActivity clientLoginAndRefreshTokenActivity) {
                this.eszJ2B0a = clientLoginAndRefreshTokenActivity;
            }

            public static final void ivfTYNl(ClientLoginAndRefreshTokenActivity clientLoginAndRefreshTokenActivity, DialogInterface dialogInterface) {
                clientLoginAndRefreshTokenActivity.qfNLGfG("REFRESH_TOKEN_NO_INTERNET_POPUP_DISMISSED");
                clientLoginAndRefreshTokenActivity.finish();
            }

            public static final void osx7Pl0E(ClientLoginAndRefreshTokenActivity clientLoginAndRefreshTokenActivity) {
                clientLoginAndRefreshTokenActivity.qfNLGfG("ERROR_429_POPUP_DISMISSED");
                clientLoginAndRefreshTokenActivity.finish();
            }

            public static final void zDWsfFRp(ClientLoginAndRefreshTokenActivity clientLoginAndRefreshTokenActivity, DialogInterface dialogInterface, int i10) {
                clientLoginAndRefreshTokenActivity.nhkrxQ();
            }

            @Override // p497q7.XbU7b
            public void onFailure(p497q7.N1vNRFSd data) {
                Intrinsics.checkNotNullParameter(data, "data");
                if (data.aXYSYCVY()) {
                    Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.eLbhX59K()), null, null, new C1702MY3jR(this.eszJ2B0a, null), 3, null);
                    OauthModule.uTIfLNK0().clearData(this.eszJ2B0a);
                    this.eszJ2B0a.unpHX();
                    OauthModule.ivfTYNl();
                    return;
                }
                if (data.eszJ2B0a() != -1) {
                    ClientLoginAndRefreshTokenActivity clientLoginAndRefreshTokenActivity = this.eszJ2B0a;
                    String string = clientLoginAndRefreshTokenActivity.getString(NUIvmoc.error_429_title);
                    String strC7YX1WU9 = this.eszJ2B0a.c7YX1WU9(data);
                    String string2 = this.eszJ2B0a.getString(NUIvmoc.error_429_cta);
                    final ClientLoginAndRefreshTokenActivity clientLoginAndRefreshTokenActivity2 = this.eszJ2B0a;
                    AXWzg4r.uYRSwDm(clientLoginAndRefreshTokenActivity, string, strC7YX1WU9, string2, new AXWzg4r.U080F() { // from class: net.one97.paytm.oauth.sdk.W7Cnq5
                        @Override // q7.AXWzg4r.U080F
                        public final void onDialogDismissed() {
                            ClientLoginAndRefreshTokenActivity.AAnYcst.MY3jR.osx7Pl0E(clientLoginAndRefreshTokenActivity2);
                        }
                    });
                    return;
                }
                if (p497q7.Lx1jI.eGN7m5(this.eszJ2B0a)) {
                    return;
                }
                String string3 = this.eszJ2B0a.getString(NUIvmoc.no_connection);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                String string4 = this.eszJ2B0a.getString(NUIvmoc.no_internet);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                final ClientLoginAndRefreshTokenActivity clientLoginAndRefreshTokenActivity3 = this.eszJ2B0a;
                DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: net.one97.paytm.oauth.sdk.N1vNRFSd
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i10) {
                        ClientLoginAndRefreshTokenActivity.AAnYcst.MY3jR.zDWsfFRp(clientLoginAndRefreshTokenActivity3, dialogInterface, i10);
                    }
                };
                final ClientLoginAndRefreshTokenActivity clientLoginAndRefreshTokenActivity4 = this.eszJ2B0a;
                OAuthUtils.gOqrBax(clientLoginAndRefreshTokenActivity3, string3, string4, onClickListener, new DialogInterface.OnCancelListener() { // from class: net.one97.paytm.oauth.sdk.XbU7b
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        ClientLoginAndRefreshTokenActivity.AAnYcst.MY3jR.ivfTYNl(clientLoginAndRefreshTokenActivity4, dialogInterface);
                    }
                });
            }

            @Override // p497q7.XbU7b
            public void onSuccess(boolean z10) {
                Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.eLbhX59K()), null, null, new C1701AAnYcst(this.eszJ2B0a, null), 3, null);
                this.eszJ2B0a.getIntent().putExtra("isTokenRefreshed", z10);
                ClientLoginAndRefreshTokenActivity clientLoginAndRefreshTokenActivity = this.eszJ2B0a;
                clientLoginAndRefreshTokenActivity.setResult(-1, clientLoginAndRefreshTokenActivity.getIntent());
                this.eszJ2B0a.finish();
            }
        }

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ClientLoginAndRefreshTokenActivity.this.new AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CuakH3s9.zPJpxWz(CuakH3s9.eszJ2B0a, new MY3jR(ClientLoginAndRefreshTokenActivity.this), ErrorUtility.AUTH, null, false, 4, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ClientLoginAndRefreshTokenActivity.this.new MY3jR(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            p385mg.LNd998w lNd998w = ClientLoginAndRefreshTokenActivity.this.binding;
            if (lNd998w == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                lNd998w = null;
            }
            lNd998w.vo5p9AUA.setVisibility(ClientLoginAndRefreshTokenActivity.this.enableProgress ? 0 : 8);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends AbstractCoroutineContextElement implements QChIE25g {
        public RFQ3AA8(QChIE25g.MY3jR mY3jR) {
            super(mY3jR);
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
            th2.getLocalizedMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String c7YX1WU9(p497q7.N1vNRFSd data) {
        return (data == null || data.eszJ2B0a() != 429) ? getString(NUIvmoc.error_akamai_403_text) : getString(NUIvmoc.error_429_text);
    }

    public static final void gWHlGdCk(ClientLoginAndRefreshTokenActivity clientLoginAndRefreshTokenActivity, String str) {
        String strIQPti = p497q7.Lx1jI.iQPti(OauthModule.uTIfLNK0().getApplicationContext());
        if (strIQPti == null) {
            strIQPti = "";
        }
        AliKj1I.n84TFkA9(clientLoginAndRefreshTokenActivity, false, "", false, str, strIQPti, !OauthModule.q1ORKN().mTWLV(), "", "", "", null, null, null, 7168, null);
        clientLoginAndRefreshTokenActivity.tEbMphw();
    }

    public static final void jjhZYMmG(ClientLoginAndRefreshTokenActivity clientLoginAndRefreshTokenActivity) {
        clientLoginAndRefreshTokenActivity.qfNLGfG("LOGIN_SKIPPED_OR_CANCELLED");
        clientLoginAndRefreshTokenActivity.finish();
    }

    public static final void tsE7SX(ClientLoginAndRefreshTokenActivity clientLoginAndRefreshTokenActivity, Bundle bundle) {
        clientLoginAndRefreshTokenActivity.hasCallBackReceivedFromH5 = true;
        String string = bundle.getString("redirectionType", "");
        if (Intrinsics.areEqual(string, "h5_login_failure")) {
            String string2 = bundle.getString(SprintAnalyticsParams.ERROR_TYPE);
            if (string2 == null || !StringsKt.equals(string2, "close_pop_up", true)) {
                clientLoginAndRefreshTokenActivity.qfNLGfG("LOGIN_SKIPPED_OR_CANCELLED");
            } else {
                clientLoginAndRefreshTokenActivity.qfNLGfG("LOGIN_POPUP_CLOSED");
            }
            clientLoginAndRefreshTokenActivity.finish();
            Qq2TyU2J.ivfTYNl().deleteObservers();
            return;
        }
        if (Intrinsics.areEqual(string, "h5_login_success")) {
            if (Intrinsics.areEqual(clientLoginAndRefreshTokenActivity.flowType, "login") || Intrinsics.areEqual(clientLoginAndRefreshTokenActivity.flowType, "session_login")) {
                clientLoginAndRefreshTokenActivity.xDFeab8G(bundle);
            } else {
                OAuthPreferenceHelper.eszJ2B0a.pXVfQS(false);
                clientLoginAndRefreshTokenActivity.setResult(-1, clientLoginAndRefreshTokenActivity.getIntent());
                clientLoginAndRefreshTokenActivity.finish();
            }
            Qq2TyU2J.ivfTYNl().deleteObservers();
        }
    }

    public static final void vzUOf(final ClientLoginAndRefreshTokenActivity clientLoginAndRefreshTokenActivity, Observable observable, Object obj) {
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.os.Bundle");
        final Bundle bundle = (Bundle) obj;
        clientLoginAndRefreshTokenActivity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.oauth.sdk.LNd998w
            @Override // java.lang.Runnable
            public final void run() {
                ClientLoginAndRefreshTokenActivity.tsE7SX(this.njNibPNp, bundle);
            }
        });
    }

    public final void jac3rpKK() {
        rNBr2J6("fullscreen_login");
    }

    public final void nhkrxQ() {
        Intent intent = getIntent();
        Bundle bundleExtra = intent != null ? intent.getBundleExtra("resultant activity_bundle") : null;
        if (bundleExtra != null) {
            this.enableProgress = bundleExtra.getBoolean(this.extraShowCircularProgress, true);
        }
        Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.eLbhX59K()), this.exceptionHandler, null, new MY3jR(null), 2, null);
        Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(HUx1xD.aXYSYCVY(null, 1, null).plus(Q5YIo.aXYSYCVY())), this.exceptionHandler, null, new AAnYcst(null), 2, null);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == this.requestCodeModule) {
            this.hasCallBackReceivedFromH5 = true;
            if (resultCode == -1 && data != null) {
                xDFeab8G(data.getExtras());
            } else {
                qfNLGfG("LOGIN_SKIPPED_OR_CANCELLED");
                finish();
            }
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        p385mg.LNd998w lNd998wELbhX59K = p385mg.LNd998w.eLbhX59K(getLayoutInflater());
        this.binding = lNd998wELbhX59K;
        if (lNd998wELbhX59K == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            lNd998wELbhX59K = null;
        }
        setContentView(lNd998wELbhX59K.getRoot());
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("flow_type") : null;
        this.flowType = stringExtra;
        this.finishActivity = false;
        if (stringExtra != null && Intrinsics.areEqual(stringExtra, "login")) {
            jac3rpKK();
        } else if (Intrinsics.areEqual(this.flowType, "refreshToken")) {
            nhkrxQ();
        } else {
            unpHX();
        }
    }

    @Override // net.one97.paytm.oauth.activity.OAuthBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Qq2TyU2J.ivfTYNl().deleteObservers();
    }

    public final void qfNLGfG(String message) {
        Intent intent = new Intent();
        intent.putExtra("error_msg", message);
        setResult(0, intent);
    }

    public final void rNBr2J6(final String loginType) {
        this.isRedirectedToH5Page = true;
        OAuthUtils.q1ORKN(this, new OAuthUtils.XbU7b() { // from class: net.one97.paytm.oauth.sdk.MY3jR
            @Override // net.one97.paytm.oauth.utils.OAuthUtils.XbU7b
            public final void eszJ2B0a() {
                ClientLoginAndRefreshTokenActivity.gWHlGdCk(this.eszJ2B0a, loginType);
            }
        }, new OAuthUtils.W7Cnq5() { // from class: net.one97.paytm.oauth.sdk.AAnYcst
            @Override // net.one97.paytm.oauth.utils.OAuthUtils.W7Cnq5
            public final void eszJ2B0a() {
                ClientLoginAndRefreshTokenActivity.jjhZYMmG(this.eszJ2B0a);
            }
        });
    }

    public final void tEbMphw() {
        Qq2TyU2J.ivfTYNl().deleteObservers();
        Qq2TyU2J.ivfTYNl().addObserver(new Observer() { // from class: net.one97.paytm.oauth.sdk.RFQ3AA8
            @Override // java.util.Observer
            public final void update(Observable observable, Object obj) {
                ClientLoginAndRefreshTokenActivity.vzUOf(this.eszJ2B0a, observable, obj);
            }
        });
    }

    public final void unpHX() {
        rNBr2J6("session_login");
    }

    public final void xDFeab8G(Bundle data) {
        String string;
        Intent intent = new Intent();
        OAuthResponse oAuthResponse = data != null ? (OAuthResponse) data.getParcelable("oauth_response") : null;
        String sSOToken = OauthModule.uTIfLNK0().getSSOToken();
        boolean z10 = data != null ? data.getBoolean("is_new_signup") : false;
        String str = "";
        String string2 = data != null ? data.getString("previous_screen", "") : null;
        net.one97.paytm.oauth.utils.Qq2TyU2J qq2TyU2J = z10 ? net.one97.paytm.oauth.utils.Qq2TyU2J.SIGNUP : net.one97.paytm.oauth.utils.Qq2TyU2J.LOGIN;
        intent.putExtra("token", sSOToken);
        intent.putExtra("auth_flow", qq2TyU2J);
        intent.putExtra("is_new_signup", z10);
        if (oAuthResponse != null) {
            intent.putExtra("oauth_response", oAuthResponse);
        }
        intent.putExtra("previous_screen", string2);
        if (data != null && (string = data.getString("login_mobile")) != null) {
            str = string;
        }
        if (!TextUtils.isEmpty(str)) {
            intent.putExtra("login_mobile", str);
        }
        setResult(-1, intent);
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (OAuthUtils.fk0tr() && this.finishActivity) {
            Intent intent = new Intent();
            intent.putExtra("auth_login_error", tqdchUKWAvwgVj.FNAGrRr);
            setResult(0, intent);
            finish();
        } else if (this.isRedirectedToH5Page && !this.hasCallBackReceivedFromH5) {
            setResult(0, new Intent().putExtra("is_back_pressed", true));
            finish();
        }
        this.hasCallBackReceivedFromH5 = false;
    }
}
