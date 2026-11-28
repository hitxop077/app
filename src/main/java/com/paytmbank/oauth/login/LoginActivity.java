package com.paytmbank.oauth.login;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.ZKBAd;
import by9d0b1.MY3jR;
import com.paytm.utility.permission.VVpVRy;
import com.paytmbank.oauth.activity.EnterMobileActivity;
import com.paytmbank.oauth.activity.PPBLOauthBaseActivity;
import com.paytmbank.oauth.login.LoginActivity;
import com.paytmbank.oauth.utils.OAuthUtils;
import com.paytmbank.oauth.view.LoginInputEditText;
import com.paytmbank.oauth.viewmodel.LoginViewModel;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 >2\u00020\u0001:\u0001?B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J#\u0010\f\u001a\u00020\u00042\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u0016J\u0017\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010 \u001a\u00020\u0004H\u0002¢\u0006\u0004\b \u0010\u0003J\u000f\u0010!\u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010\u0003J\u000f\u0010\"\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010\u0003J#\u0010#\u001a\u00020\u00042\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\tH\u0002¢\u0006\u0004\b#\u0010\rJ\u001f\u0010$\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0002¢\u0006\u0004\b$\u0010%J\u0019\u0010(\u001a\u00020\u00042\b\u0010'\u001a\u0004\u0018\u00010&H\u0014¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0004H\u0014¢\u0006\u0004\b*\u0010\u0003R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010\u0014\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u00108R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020:098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006@"}, d2 = {"Lcom/paytmbank/oauth/login/LoginActivity;", "Lcom/paytmbank/oauth/activity/PPBLOauthBaseActivity;", "<init>", "()V", "", "init", "tEbMphw", "i2VlO", "jjhZYMmG", "Lkotlin/Function1;", "", "onPermission", "vzUOf", "(Lkotlin/jvm/functions/Function1;)V", "qfNLGfG", "isLoading", "ytgMq", "(Z)V", "", "userName", "password", "qLTwSRg", "(Ljava/lang/String;Ljava/lang/String;)V", "errorCode", "errorMessage", "sRtu3PUY", "message", "pLwVUFgf", "(Ljava/lang/String;)V", "xnFvJEz", "xDFeab8G", "gWHlGdCk", "rIHX3", "rVVCuD", "utI2b6", "fdmP9GD", "tsE7SX", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "Lu8/AAnYcst;", "vo5p9AUA", "Lu8/AAnYcst;", "binding", "Lcom/paytmbank/oauth/viewmodel/LoginViewModel;", "gmzPK", "Lcom/paytmbank/oauth/viewmodel/LoginViewModel;", "viewModel", "Landroid/content/ClipboardManager;", "zYD7SXW6", "Landroid/content/ClipboardManager;", "clipService", "xINpNt2d", "Ljava/lang/String;", "Lby9d0b1/AAnYcst;", "Landroid/content/Intent;", "vskcqLTQ", "Lby9d0b1/AAnYcst;", "launchForDeBResult", "pz7TsV", "MY3jR", "oauth_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LoginActivity extends PPBLOauthBaseActivity {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public LoginViewModel viewModel;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public p619u8.AAnYcst binding;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public ClipboardManager clipService;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String userName = "";

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public String password = "";

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final by9d0b1.AAnYcst launchForDeBResult = registerForActivityResult(new bvyou.JQAVH(), new MY3jR() { // from class: y8.GU39Hcg
        @Override // by9d0b1.MY3jR
        public final void eszJ2B0a(Object obj) {
            LoginActivity.rNBr2J6(this.eszJ2B0a, (ActivityResult) obj);
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends com.paytm.utility.permission.JQAVH {
        public final /* synthetic */ Function1 eszJ2B0a;

        public AAnYcst(Function1 function1) {
            this.eszJ2B0a = function1;
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onCancelled() {
            super.onCancelled();
            this.eszJ2B0a.invoke(Boolean.FALSE);
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onDenied(Context context, ArrayList deniedPermissions) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(deniedPermissions, "deniedPermissions");
            super.onDenied(context, deniedPermissions);
            Objects.toString(deniedPermissions);
            this.eszJ2B0a.invoke(Boolean.FALSE);
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onGranted(Context context, ArrayList grantedPermissions) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(grantedPermissions, "grantedPermissions");
            this.eszJ2B0a.invoke(Boolean.TRUE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends ClickableSpan {
        public GU39Hcg() {
        }

        public static final Unit eszJ2B0a(LoginActivity loginActivity, boolean z10) {
            if (z10) {
                C8.RFQ3AA8.zDWsfFRp(C8.RFQ3AA8.eszJ2B0a, "deeplink [paytmpb://payment_bank?featuretype=without_pass&open_screen=activate_user&flow_type=reset_username]", null, null, "LoginActivity | openPageByDeeplink", 6, null);
            }
            return Unit.INSTANCE;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            Intrinsics.checkNotNullParameter(widget, "widget");
            final LoginActivity loginActivity = LoginActivity.this;
            loginActivity.vzUOf(new Function1() { // from class: y8.Bv3FS
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LoginActivity.GU39Hcg.eszJ2B0a(loginActivity, ((Boolean) obj).booleanValue());
                }
            });
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            Intrinsics.checkNotNullParameter(ds2, "ds");
            super.updateDrawState(ds2);
            ds2.setColor(fc6oya3h.RFQ3AA8.eLbhX59K(LoginActivity.this, p498q8.LNd998w.paytmbank_blue));
            ds2.setTypeface(Typeface.DEFAULT_BOLD);
            ds2.setUnderlineText(false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends ClickableSpan {
        public HicDZW() {
        }

        public static final Unit eszJ2B0a(LoginActivity loginActivity, boolean z10) {
            if (z10) {
                C8.RFQ3AA8.zDWsfFRp(C8.RFQ3AA8.eszJ2B0a, "deeplink [paytmpb://payment_bank?featuretype=without_pass&open_screen=activate_user&flow_type=reset_password]", null, null, "LoginActivity | openPageByDeeplink", 6, null);
            }
            return Unit.INSTANCE;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            Intrinsics.checkNotNullParameter(widget, "widget");
            final LoginActivity loginActivity = LoginActivity.this;
            loginActivity.vzUOf(new Function1() { // from class: y8.VVpVRy
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LoginActivity.HicDZW.eszJ2B0a(loginActivity, ((Boolean) obj).booleanValue());
                }
            });
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            Intrinsics.checkNotNullParameter(ds2, "ds");
            super.updateDrawState(ds2);
            ds2.setColor(fc6oya3h.RFQ3AA8.eLbhX59K(LoginActivity.this, p498q8.LNd998w.paytmbank_blue));
            ds2.setTypeface(Typeface.DEFAULT_BOLD);
            ds2.setUnderlineText(false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends ClickableSpan {
        public JQAVH() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) throws UnsupportedEncodingException {
            Intrinsics.checkNotNullParameter(widget, "widget");
            String str = "paytmpb://embed?url=" + URLEncoder.encode(p498q8.AAnYcst.eszJ2B0a.eszJ2B0a().rJCQt16(), "UTF-8");
            C8.RFQ3AA8.zDWsfFRp(C8.RFQ3AA8.eszJ2B0a, "deeplink [" + str + "]", null, null, "LoginActivity | openPageByDeeplink", 6, null);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            Intrinsics.checkNotNullParameter(ds2, "ds");
            super.updateDrawState(ds2);
            ds2.setColor(fc6oya3h.RFQ3AA8.eLbhX59K(LoginActivity.this, p498q8.LNd998w.paytmbank_blue));
            ds2.setUnderlineText(false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends ClickableSpan {
        public Lx1jI() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) throws UnsupportedEncodingException {
            Intrinsics.checkNotNullParameter(widget, "widget");
            String str = "paytmpb://embed?url=" + URLEncoder.encode(p498q8.AAnYcst.eszJ2B0a.eszJ2B0a().oyaOvpOs(), "UTF-8");
            C8.RFQ3AA8.zDWsfFRp(C8.RFQ3AA8.eszJ2B0a, "deeplink [" + str + "]", null, null, "LoginActivity | openPageByDeeplink", 6, null);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            Intrinsics.checkNotNullParameter(ds2, "ds");
            super.updateDrawState(ds2);
            ds2.setColor(fc6oya3h.RFQ3AA8.eLbhX59K(LoginActivity.this, p498q8.LNd998w.paytmbank_blue));
            ds2.setUnderlineText(false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        public int label;

        public N1vNRFSd(Continuation continuation) {
            super(2, continuation);
        }

        public static final Unit invokeSuspend$lambda$0(LoginActivity loginActivity, LoginViewModel.AAnYcst aAnYcst) {
            Objects.toString(aAnYcst);
            if (aAnYcst instanceof LoginViewModel.AAnYcst.C1274AAnYcst) {
                loginActivity.ytgMq(((LoginViewModel.AAnYcst.C1274AAnYcst) aAnYcst).eszJ2B0a());
            } else if (aAnYcst instanceof LoginViewModel.AAnYcst.MY3jR) {
                C8.RFQ3AA8 rfq3aa8 = C8.RFQ3AA8.eszJ2B0a;
                LoginViewModel.AAnYcst.MY3jR mY3jR = (LoginViewModel.AAnYcst.MY3jR) aAnYcst;
                C8.RFQ3AA8.zDWsfFRp(rfq3aa8, "errorCode [" + mY3jR.eszJ2B0a() + "] | responseMessage [" + mY3jR.aXYSYCVY() + "]", null, null, "bank-oauth/ext/v1/workflow/initiate | handleErrorCode", 6, null);
                loginActivity.sRtu3PUY(mY3jR.eszJ2B0a(), mY3jR.aXYSYCVY());
                C8.RFQ3AA8.zDWsfFRp(rfq3aa8, "errorCode [" + mY3jR.eszJ2B0a() + "] | responseMessage [" + mY3jR.aXYSYCVY() + "]", null, null, "bank-oauth/ext/v1/workflow/initiate | handleErrorCode", 6, null);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return LoginActivity.this.new N1vNRFSd(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ZKBAd zKBAdI8UtiT;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LoginViewModel loginViewModel = LoginActivity.this.viewModel;
            if (loginViewModel != null && (zKBAdI8UtiT = loginViewModel.i8UtiT()) != null) {
                final LoginActivity loginActivity = LoginActivity.this;
                zKBAdI8UtiT.observe(loginActivity, new XbU7b(new Function1() { // from class: y8.JQAVH
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return LoginActivity.N1vNRFSd.invokeSuspend$lambda$0(loginActivity, (LoginViewModel.AAnYcst) obj2);
                    }
                }));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends ClickableSpan {
        public W7Cnq5() {
        }

        public static final Unit eszJ2B0a(LoginActivity loginActivity, boolean z10) {
            return Unit.INSTANCE;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            Intrinsics.checkNotNullParameter(widget, "widget");
            final LoginActivity loginActivity = LoginActivity.this;
            loginActivity.vzUOf(new Function1() { // from class: y8.Lx1jI
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LoginActivity.W7Cnq5.eszJ2B0a(loginActivity, ((Boolean) obj).booleanValue());
                }
            });
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            Intrinsics.checkNotNullParameter(ds2, "ds");
            super.updateDrawState(ds2);
            ds2.setColor(fc6oya3h.RFQ3AA8.eLbhX59K(LoginActivity.this, p498q8.LNd998w.paytmbank_blue));
            ds2.setTypeface(Typeface.DEFAULT_BOLD);
            ds2.setUnderlineText(false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public XbU7b(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    public static final boolean c7YX1WU9(LoginActivity loginActivity, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 1) {
            return false;
        }
        loginActivity.i2VlO();
        return false;
    }

    public static final Unit dUMDR3(LoginActivity loginActivity, LoginViewModel.RFQ3AA8 rfq3aa8) {
        if (rfq3aa8 instanceof LoginViewModel.RFQ3AA8.AAnYcst) {
            loginActivity.ytgMq(((LoginViewModel.RFQ3AA8.AAnYcst) rfq3aa8).eszJ2B0a());
        } else if (rfq3aa8 instanceof LoginViewModel.RFQ3AA8.C1275RFQ3AA8) {
            LoginViewModel loginViewModel = loginActivity.viewModel;
            if (loginViewModel != null) {
                loginViewModel.vY04b();
            }
        } else if (rfq3aa8 instanceof LoginViewModel.RFQ3AA8.MY3jR) {
            C8.RFQ3AA8 rfq3aa9 = C8.RFQ3AA8.eszJ2B0a;
            LoginViewModel.RFQ3AA8.MY3jR mY3jR = (LoginViewModel.RFQ3AA8.MY3jR) rfq3aa8;
            C8.RFQ3AA8.zDWsfFRp(rfq3aa9, "errorCode [" + mY3jR.eszJ2B0a() + "] | responseMessage [" + mY3jR.aXYSYCVY() + "]", null, null, "bank-oauth/ext/v2/client/token | handleErrorCode", 6, null);
            loginActivity.sRtu3PUY(mY3jR.eszJ2B0a(), mY3jR.aXYSYCVY());
            C8.RFQ3AA8.zDWsfFRp(rfq3aa9, "errorCode [" + mY3jR.eszJ2B0a() + "] | responseMessage [" + mY3jR.aXYSYCVY() + "]", null, null, "bank-oauth/ext/v2/client/token | handleErrorCode", 6, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit iKLSkMU1(LoginActivity loginActivity, LoginViewModel.LNd998w lNd998w) {
        if (lNd998w instanceof LoginViewModel.LNd998w.AAnYcst) {
            loginActivity.ytgMq(((LoginViewModel.LNd998w.AAnYcst) lNd998w).eszJ2B0a());
        } else if (lNd998w instanceof LoginViewModel.LNd998w.RFQ3AA8) {
            loginActivity.xDFeab8G();
        } else if (lNd998w instanceof LoginViewModel.LNd998w.MY3jR) {
            C8.RFQ3AA8 rfq3aa8 = C8.RFQ3AA8.eszJ2B0a;
            LoginViewModel.LNd998w.MY3jR mY3jR = (LoginViewModel.LNd998w.MY3jR) lNd998w;
            C8.RFQ3AA8.zDWsfFRp(rfq3aa8, "errorCode [" + mY3jR.eszJ2B0a() + "] | responseMessage [" + mY3jR.aXYSYCVY() + "]", null, null, "bank-oauth/ext/v2/user | handleErrorCode", 6, null);
            loginActivity.sRtu3PUY(mY3jR.eszJ2B0a(), mY3jR.aXYSYCVY());
            C8.RFQ3AA8.zDWsfFRp(rfq3aa8, "errorCode [" + mY3jR.eszJ2B0a() + "] | responseMessage [" + mY3jR.aXYSYCVY() + "]", null, null, "bank-oauth/ext/v2/user | handleErrorCode", 6, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit jac3rpKK(LoginActivity loginActivity, boolean z10) {
        if (z10) {
            loginActivity.jjhZYMmG();
        }
        return Unit.INSTANCE;
    }

    public static final boolean nhkrxQ(LoginActivity loginActivity, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 1) {
            return false;
        }
        loginActivity.i2VlO();
        return false;
    }

    public static final void rNBr2J6(LoginActivity loginActivity, ActivityResult result) {
        String stringExtra;
        Intrinsics.checkNotNullParameter(result, "result");
        int i10 = result.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_CODE java.lang.String();
        if (i10 == -1) {
            C8.RFQ3AA8 rfq3aa8 = C8.RFQ3AA8.eszJ2B0a;
            C8.RFQ3AA8.zDWsfFRp(rfq3aa8, "proceedForLogin", null, null, "LoginActivity | launchForDeBResult | RESULT_OK", 6, null);
            C8.RFQ3AA8.zDWsfFRp(rfq3aa8, "proceedForLogin", null, null, "LoginActivity | launchForDeBResult | RESULT_OK", 6, null);
            loginActivity.jjhZYMmG();
            return;
        }
        if (i10 != 0) {
            return;
        }
        Intent data = result.getData();
        if (data == null || (stringExtra = data.getStringExtra("deb_error_type")) == null) {
            stringExtra = "";
        }
        Intent data2 = result.getData();
        boolean booleanExtra = data2 != null ? data2.getBooleanExtra("deb_user_canceled", false) : false;
        C8.RFQ3AA8 rfq3aa9 = C8.RFQ3AA8.eszJ2B0a;
        C8.RFQ3AA8.zDWsfFRp(rfq3aa9, "errorType [" + stringExtra + "] | isUserCancelled [" + booleanExtra + "]", null, null, "LoginActivity | launchForDeBResult | RESULT_CANCELED", 6, null);
        C8.RFQ3AA8.zDWsfFRp(rfq3aa9, "errorType [" + stringExtra + "] | isUserCancelled [" + booleanExtra + "]", null, null, "LoginActivity | launchForDeBResult | RESULT_CANCELED", 6, null);
    }

    public static final void unpHX(p619u8.AAnYcst aAnYcst, final LoginActivity loginActivity, View view) {
        aAnYcst.zigsCJW.setVisibility(8);
        loginActivity.userName = String.valueOf(aAnYcst.gmzPK.getText());
        loginActivity.password = String.valueOf(aAnYcst.vo5p9AUA.getText());
        loginActivity.vzUOf(new Function1() { // from class: y8.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginActivity.jac3rpKK(this.njNibPNp, ((Boolean) obj).booleanValue());
            }
        });
    }

    public final void fdmP9GD(Function1 onPermission) {
        VVpVRy.rjljd6i(this, Build.VERSION.SDK_INT >= 33 ? new String[]{"android.permission.READ_PHONE_STATE", "android.permission.POST_NOTIFICATIONS"} : new String[]{"android.permission.READ_PHONE_STATE"}, VVpVRy.MY3jR.GROUPED, "PPBL", "", "", new AAnYcst(onPermission));
    }

    public final void i2VlO() {
        ClipDescription primaryClipDescription;
        ClipboardManager clipboardManager = this.clipService;
        if (clipboardManager == null || clipboardManager == null || !clipboardManager.hasPrimaryClip()) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT < 28) {
                clipboardManager.setPrimaryClip(ClipData.newPlainText(null, null));
            } else if (clipboardManager.hasPrimaryClip() && (primaryClipDescription = clipboardManager.getPrimaryClipDescription()) != null && primaryClipDescription.hasMimeType("text/plain")) {
                clipboardManager.clearPrimaryClip();
            }
        } catch (Exception e10) {
            if (p498q8.MY3jR.eszJ2B0a) {
                e10.printStackTrace();
            }
        }
    }

    public final void init() {
        final p619u8.AAnYcst aAnYcst = this.binding;
        p619u8.AAnYcst aAnYcst2 = null;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aAnYcst = null;
        }
        tEbMphw();
        rIHX3();
        rVVCuD();
        utI2b6();
        p619u8.AAnYcst aAnYcst3 = this.binding;
        if (aAnYcst3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aAnYcst3 = null;
        }
        aAnYcst3.zYD7SXW6.setBackgroundResource(p498q8.XbU7b.bg_rect_light_blue_8dp_disable);
        p619u8.AAnYcst aAnYcst4 = this.binding;
        if (aAnYcst4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aAnYcst2 = aAnYcst4;
        }
        aAnYcst2.zYD7SXW6.setEnabled(false);
        aAnYcst.gmzPK.setOnTouchListener(new View.OnTouchListener() { // from class: y8.N1vNRFSd
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return LoginActivity.nhkrxQ(this.njNibPNp, view, motionEvent);
            }
        });
        aAnYcst.vo5p9AUA.setOnTouchListener(new View.OnTouchListener() { // from class: y8.XbU7b
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return LoginActivity.c7YX1WU9(this.njNibPNp, view, motionEvent);
            }
        });
        if (Build.VERSION.SDK_INT >= 26) {
            aAnYcst.gmzPK.setImportantForAutofill(8);
            aAnYcst.vo5p9AUA.setImportantForAutofill(8);
        }
        aAnYcst.zYD7SXW6.setOnClickListener(new View.OnClickListener() { // from class: y8.W7Cnq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginActivity.unpHX(aAnYcst, this, view);
            }
        });
        LoginInputEditText etLoginUserName = aAnYcst.gmzPK;
        Intrinsics.checkNotNullExpressionValue(etLoginUserName, "etLoginUserName");
        etLoginUserName.addTextChangedListener(new RFQ3AA8(aAnYcst, this));
        LoginInputEditText etLoginPassword = aAnYcst.vo5p9AUA;
        Intrinsics.checkNotNullExpressionValue(etLoginPassword, "etLoginPassword");
        etLoginPassword.addTextChangedListener(new LNd998w(aAnYcst, this));
    }

    public final void jjhZYMmG() {
        String strTsE7SX = tsE7SX(this.userName, this.password);
        C8.RFQ3AA8.zDWsfFRp(C8.RFQ3AA8.eszJ2B0a, "validationMsg [" + (strTsE7SX.length() == 0 ? "valid input" : "invalid input") + "]", null, null, "LoginActivity | proceedForLogin", 6, null);
        if (strTsE7SX.length() != 0) {
            pLwVUFgf(strTsE7SX);
            return;
        }
        p619u8.AAnYcst aAnYcst = this.binding;
        p619u8.AAnYcst aAnYcst2 = null;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aAnYcst = null;
        }
        aAnYcst.zYD7SXW6.setBackgroundResource(p498q8.XbU7b.bg_rect_light_blue_8dp_disable);
        p619u8.AAnYcst aAnYcst3 = this.binding;
        if (aAnYcst3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aAnYcst2 = aAnYcst3;
        }
        aAnYcst2.zYD7SXW6.setEnabled(false);
        qLTwSRg(this.userName, this.password);
    }

    @Override // com.paytmbank.oauth.activity.PPBLOauthBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        p619u8.AAnYcst aAnYcstELbhX59K = p619u8.AAnYcst.eLbhX59K(getLayoutInflater());
        this.binding = aAnYcstELbhX59K;
        if (aAnYcstELbhX59K == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aAnYcstELbhX59K = null;
        }
        setContentView(aAnYcstELbhX59K.getRoot());
        this.viewModel = (LoginViewModel) new KpPYc30(this, new E8.AAnYcst()).eszJ2B0a(LoginViewModel.class);
        init();
        qfNLGfG();
    }

    @Override // com.paytmbank.oauth.activity.PPBLOauthBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        i2VlO();
    }

    public final void pLwVUFgf(String message) {
        if (this.binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        p619u8.AAnYcst aAnYcst = this.binding;
        p619u8.AAnYcst aAnYcst2 = null;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aAnYcst = null;
        }
        aAnYcst.zigsCJW.setVisibility(0);
        p619u8.AAnYcst aAnYcst3 = this.binding;
        if (aAnYcst3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aAnYcst2 = aAnYcst3;
        }
        TextView textView = aAnYcst2.zigsCJW;
        if (message.length() == 0) {
            message = getString(p498q8.JQAVH.some_went_wrong);
            Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
        }
        textView.setText(message);
    }

    public final void qLTwSRg(String userName, String password) {
        LoginViewModel loginViewModel = this.viewModel;
        if (loginViewModel != null) {
            loginViewModel.ueK9oLv(this, userName, password);
        }
    }

    public final void qfNLGfG() {
        ZKBAd zKBAdHk3cm;
        ZKBAd zKBAdVZ7b2;
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new N1vNRFSd(null), 3, null);
        LoginViewModel loginViewModel = this.viewModel;
        if (loginViewModel != null && (zKBAdVZ7b2 = loginViewModel.vZ7b2()) != null) {
            zKBAdVZ7b2.observe(this, new XbU7b(new Function1() { // from class: y8.RFQ3AA8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LoginActivity.dUMDR3(this.njNibPNp, (LoginViewModel.RFQ3AA8) obj);
                }
            }));
        }
        LoginViewModel loginViewModel2 = this.viewModel;
        if (loginViewModel2 == null || (zKBAdHk3cm = loginViewModel2.hk3cm()) == null) {
            return;
        }
        zKBAdHk3cm.observe(this, new XbU7b(new Function1() { // from class: y8.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LoginActivity.iKLSkMU1(this.njNibPNp, (LoginViewModel.LNd998w) obj);
            }
        }));
    }

    public final void rIHX3() {
        try {
            String string = getString(p498q8.JQAVH.forgot_your_username_or_password);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) string, "Username", 0, false, 6, (Object) null);
            int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) string, "Password", 0, false, 6, (Object) null);
            SpannableString spannableString = new SpannableString(string);
            spannableString.setSpan(new GU39Hcg(), iIndexOf$default, iIndexOf$default + 8, 18);
            spannableString.setSpan(new HicDZW(), iIndexOf$default2, string.length(), 18);
            p619u8.AAnYcst aAnYcst = this.binding;
            p619u8.AAnYcst aAnYcst2 = null;
            if (aAnYcst == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aAnYcst = null;
            }
            aAnYcst.ca3iT.setHighlightColor(0);
            p619u8.AAnYcst aAnYcst3 = this.binding;
            if (aAnYcst3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aAnYcst3 = null;
            }
            aAnYcst3.ca3iT.setMovementMethod(LinkMovementMethod.getInstance());
            p619u8.AAnYcst aAnYcst4 = this.binding;
            if (aAnYcst4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aAnYcst4 = null;
            }
            aAnYcst4.ca3iT.setText(spannableString, TextView.BufferType.SPANNABLE);
            p619u8.AAnYcst aAnYcst5 = this.binding;
            if (aAnYcst5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                aAnYcst2 = aAnYcst5;
            }
            aAnYcst2.ca3iT.setText(spannableString);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public final void rVVCuD() {
        try {
            String string = getString(p498q8.JQAVH.login_TC_user);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) string, "Terms & Conditions", 0, false, 6, (Object) null);
            int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) string, "Privacy", 0, false, 6, (Object) null);
            SpannableString spannableString = new SpannableString(string);
            spannableString.setSpan(new JQAVH(), iIndexOf$default, iIndexOf$default + 18, 18);
            spannableString.setSpan(new Lx1jI(), iIndexOf$default2, string.length(), 18);
            p619u8.AAnYcst aAnYcst = this.binding;
            p619u8.AAnYcst aAnYcst2 = null;
            if (aAnYcst == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aAnYcst = null;
            }
            aAnYcst.xnFvJEz.setHighlightColor(0);
            p619u8.AAnYcst aAnYcst3 = this.binding;
            if (aAnYcst3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aAnYcst3 = null;
            }
            aAnYcst3.xnFvJEz.setMovementMethod(LinkMovementMethod.getInstance());
            p619u8.AAnYcst aAnYcst4 = this.binding;
            if (aAnYcst4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aAnYcst4 = null;
            }
            aAnYcst4.xnFvJEz.setText(spannableString, TextView.BufferType.SPANNABLE);
            p619u8.AAnYcst aAnYcst5 = this.binding;
            if (aAnYcst5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                aAnYcst2 = aAnYcst5;
            }
            aAnYcst2.xnFvJEz.setText(spannableString);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public final void sRtu3PUY(String errorCode, String errorMessage) {
        p619u8.AAnYcst aAnYcst = this.binding;
        p619u8.AAnYcst aAnYcst2 = null;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aAnYcst = null;
        }
        aAnYcst.zYD7SXW6.setEnabled(true);
        p619u8.AAnYcst aAnYcst3 = this.binding;
        if (aAnYcst3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aAnYcst2 = aAnYcst3;
        }
        aAnYcst2.zYD7SXW6.setBackgroundResource(p498q8.XbU7b.bg_rect_light_blue_8dp);
        if (Intrinsics.areEqual(errorCode, "4051")) {
            xnFvJEz();
        } else {
            pLwVUFgf(errorMessage);
        }
    }

    public final void tEbMphw() {
        ClipboardManager clipboardManager = null;
        try {
            Object systemService = getSystemService("clipboard");
            if (systemService instanceof ClipboardManager) {
                clipboardManager = (ClipboardManager) systemService;
            }
        } catch (Exception e10) {
            if (p498q8.MY3jR.eszJ2B0a) {
                e10.printStackTrace();
            }
        }
        this.clipService = clipboardManager;
    }

    public final String tsE7SX(String userName, String password) {
        if (userName.length() != 0 && userName.length() >= 6 && userName.length() <= 15) {
            return (password.length() != 0 && password.length() >= 6 && password.length() <= 15) ? "" : getString(p498q8.JQAVH.incorrect_cred_error_text);
        }
        return getString(p498q8.JQAVH.incorrect_cred_error_text);
    }

    public final void utI2b6() {
        try {
            String string = getString(p498q8.JQAVH.login_create_user);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) string, "Create Now", 0, false, 6, (Object) null);
            SpannableString spannableString = new SpannableString(string);
            spannableString.setSpan(new W7Cnq5(), iIndexOf$default, string.length(), 18);
            p619u8.AAnYcst aAnYcst = this.binding;
            p619u8.AAnYcst aAnYcst2 = null;
            if (aAnYcst == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aAnYcst = null;
            }
            aAnYcst.i2VlO.setHighlightColor(0);
            p619u8.AAnYcst aAnYcst3 = this.binding;
            if (aAnYcst3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aAnYcst3 = null;
            }
            aAnYcst3.i2VlO.setMovementMethod(LinkMovementMethod.getInstance());
            p619u8.AAnYcst aAnYcst4 = this.binding;
            if (aAnYcst4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aAnYcst4 = null;
            }
            aAnYcst4.i2VlO.setText(spannableString, TextView.BufferType.SPANNABLE);
            p619u8.AAnYcst aAnYcst5 = this.binding;
            if (aAnYcst5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                aAnYcst2 = aAnYcst5;
            }
            aAnYcst2.i2VlO.setText(spannableString);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public final void vzUOf(Function1 onPermission) {
        if (VVpVRy.zDWsfFRp(this, Build.VERSION.SDK_INT >= 33 ? CollectionsKt.mutableListOf("android.permission.READ_PHONE_STATE", "android.permission.POST_NOTIFICATIONS") : CollectionsKt.mutableListOf("android.permission.READ_PHONE_STATE"))) {
            C8.RFQ3AA8.zDWsfFRp(C8.RFQ3AA8.eszJ2B0a, "isPermissionAvailable [true]", null, null, "LoginActivity | isRequiredPermissionAvailable", 6, null);
            onPermission.invoke(Boolean.TRUE);
        } else {
            C8.RFQ3AA8.zDWsfFRp(C8.RFQ3AA8.eszJ2B0a, "isRequiredPermissionAvailable [false]", null, null, "LoginActivity | isRequiredPermissionAvailable | askForPermission", 6, null);
            fdmP9GD(onPermission);
            onPermission.invoke(Boolean.FALSE);
        }
    }

    public final void xDFeab8G() {
        gWHlGdCk();
    }

    public final void xnFvJEz() {
        this.launchForDeBResult.aXYSYCVY(new Intent(this, (Class<?>) EnterMobileActivity.class));
    }

    public final void ytgMq(boolean isLoading) {
        p619u8.AAnYcst aAnYcst = this.binding;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aAnYcst = null;
        }
        if (isLoading) {
            OAuthUtils.q1ORKN(aAnYcst.pz7TsV);
        } else {
            OAuthUtils.uTIfLNK0(aAnYcst.pz7TsV);
        }
    }

    public final void gWHlGdCk() {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements TextWatcher {
        public final /* synthetic */ p619u8.AAnYcst njNibPNp;
        public final /* synthetic */ LoginActivity vo5p9AUA;

        public LNd998w(p619u8.AAnYcst aAnYcst, LoginActivity loginActivity) {
            this.njNibPNp = aAnYcst;
            this.vo5p9AUA = loginActivity;
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            if (this.njNibPNp.zigsCJW.getVisibility() == 0) {
                this.njNibPNp.zigsCJW.setVisibility(8);
            }
            p619u8.AAnYcst aAnYcst = null;
            if (String.valueOf(this.njNibPNp.gmzPK.getText()).length() <= 0 || String.valueOf(this.njNibPNp.vo5p9AUA.getText()).length() <= 0) {
                p619u8.AAnYcst aAnYcst2 = this.vo5p9AUA.binding;
                if (aAnYcst2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    aAnYcst2 = null;
                }
                aAnYcst2.zYD7SXW6.setBackgroundResource(p498q8.XbU7b.bg_rect_light_blue_8dp_disable);
                p619u8.AAnYcst aAnYcst3 = this.vo5p9AUA.binding;
                if (aAnYcst3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    aAnYcst = aAnYcst3;
                }
                aAnYcst.zYD7SXW6.setEnabled(false);
                return;
            }
            p619u8.AAnYcst aAnYcst4 = this.vo5p9AUA.binding;
            if (aAnYcst4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aAnYcst4 = null;
            }
            aAnYcst4.zYD7SXW6.setBackgroundResource(p498q8.XbU7b.bg_rect_light_blue_8dp);
            p619u8.AAnYcst aAnYcst5 = this.vo5p9AUA.binding;
            if (aAnYcst5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                aAnYcst = aAnYcst5;
            }
            aAnYcst.zYD7SXW6.setEnabled(true);
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements TextWatcher {
        public final /* synthetic */ p619u8.AAnYcst njNibPNp;
        public final /* synthetic */ LoginActivity vo5p9AUA;

        public RFQ3AA8(p619u8.AAnYcst aAnYcst, LoginActivity loginActivity) {
            this.njNibPNp = aAnYcst;
            this.vo5p9AUA = loginActivity;
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            if (this.njNibPNp.zigsCJW.getVisibility() == 0) {
                this.njNibPNp.zigsCJW.setVisibility(8);
            }
            p619u8.AAnYcst aAnYcst = null;
            if (String.valueOf(this.njNibPNp.gmzPK.getText()).length() <= 0 || String.valueOf(this.njNibPNp.vo5p9AUA.getText()).length() <= 0) {
                p619u8.AAnYcst aAnYcst2 = this.vo5p9AUA.binding;
                if (aAnYcst2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    aAnYcst2 = null;
                }
                aAnYcst2.zYD7SXW6.setBackgroundResource(p498q8.XbU7b.bg_rect_light_blue_8dp_disable);
                p619u8.AAnYcst aAnYcst3 = this.vo5p9AUA.binding;
                if (aAnYcst3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    aAnYcst = aAnYcst3;
                }
                aAnYcst.zYD7SXW6.setEnabled(false);
                return;
            }
            p619u8.AAnYcst aAnYcst4 = this.vo5p9AUA.binding;
            if (aAnYcst4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aAnYcst4 = null;
            }
            aAnYcst4.zYD7SXW6.setBackgroundResource(p498q8.XbU7b.bg_rect_light_blue_8dp);
            p619u8.AAnYcst aAnYcst5 = this.vo5p9AUA.binding;
            if (aAnYcst5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                aAnYcst = aAnYcst5;
            }
            aAnYcst.zYD7SXW6.setEnabled(true);
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
