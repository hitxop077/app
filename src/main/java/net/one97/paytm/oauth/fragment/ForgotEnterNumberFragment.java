package net.one97.paytm.oauth.fragment;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.BgOcqi;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.textfield.TextInputLayout;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.common.entity.auth.WebLogin;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.activity.OAuthBaseActivity;
import net.one97.paytm.oauth.utils.B7egvu;
import net.one97.paytm.oauth.utils.O0DWnU;
import net.one97.paytm.oauth.utils.OAuthUtils;
import net.one97.paytm.oauth.utils.UjGBKKw;
import net.one97.paytm.oauth.view.MobilePrefixEditText;
import net.one97.paytm.oauth.view.ProgressViewButton;
import net.one97.paytm.oauth.viewmodel.ForgotPwdViewModel;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 I2\u00020\u00012\u00020\u0002:\u0001JB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0010\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u00020\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\"\u0010#J\u001d\u0010%\u001a\u00020\u00052\u0006\u0010!\u001a\u00020$2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0005H\u0016¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010(\u001a\u00020\u0005H\u0002¢\u0006\u0004\b(\u0010\u0004J\u0017\u0010)\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b)\u0010\fJ\u0018\u0010,\u001a\u00020+2\u0006\u0010*\u001a\u00020\tH\u0082@¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\tH\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020\u00052\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\tH\u0002¢\u0006\u0004\b4\u0010/R\u001b\u0010:\u001a\u0002058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0018\u0010=\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010@\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006K"}, d2 = {"Lnet/one97/paytm/oauth/fragment/ForgotEnterNumberFragment;", "Lnet/one97/paytm/oauth/fragment/N1vNRFSd;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "", "tGEOvI2", "initViews", "setListeners", "", "mobileNo", "ncaY0ovd", "(Ljava/lang/String;)V", "action", "Ljava/util/ArrayList;", "labels", "rVUZ0kT", "(Ljava/lang/String;Ljava/util/ArrayList;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", SFConstants.VIEW, "onClick", "(Landroid/view/View;)V", "Lcom/paytm/network/model/IJRPaytmDataModel;", "model", "y2LsG", "(Lcom/paytm/network/model/IJRPaytmDataModel;Ljava/lang/String;)V", "Lpg/U080F;", "sxFvHXY", "(Lpg/U080F;Ljava/lang/String;)V", "onDestroyView", "yhZm6", "bPMWP", "mobile", "", "kizXFy", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "nZA6mbkU", "()Ljava/lang/String;", "", "visibility", "k5jtefQd", "(I)V", "eKMa02P", "Lnet/one97/paytm/oauth/viewmodel/ForgotPwdViewModel;", "vskcqLTQ", "Lkotlin/Lazy;", "awwDYus", "()Lnet/one97/paytm/oauth/viewmodel/ForgotPwdViewModel;", "viewModel", "pz7TsV", "Ljava/lang/String;", "mobileNumber", "dNE3s", "I", "apiRetryCount", "Lmg/Bv3FS;", "i2VlO", "Lmg/Bv3FS;", "binding", "Lkotlinx/coroutines/QChIE25g;", "zigsCJW", "Lkotlinx/coroutines/QChIE25g;", "exceptionHandler", "ca3iT", "MY3jR", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ForgotEnterNumberFragment extends net.one97.paytm.oauth.fragment.N1vNRFSd implements View.OnClickListener {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public int apiRetryCount;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public p385mg.Bv3FS binding;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public String mobileNumber;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final QChIE25g exceptionHandler;
    public static final int bBHqyf = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Runnable {
        public AAnYcst() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ProgressViewButton progressViewButton;
            p385mg.Bv3FS bv3FS = ForgotEnterNumberFragment.this.binding;
            if (bv3FS != null && (progressViewButton = bv3FS.vo5p9AUA) != null) {
                progressViewButton.q1ORKN();
            }
            p497q7.Lx1jI.iu8f9oI(ForgotEnterNumberFragment.this.requireContext(), null, ForgotEnterNumberFragment.this.getString(p261ig.NUIvmoc.some_went_wrong));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ String $mobile;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(String str, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$mobile = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(this.$mobile, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(O0DWnU.ivfTYNl(O0DWnU.eszJ2B0a, this.$mobile, null, 2, null));
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Boolean> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends AbstractCoroutineContextElement implements QChIE25g {
        public final /* synthetic */ ForgotEnterNumberFragment njNibPNp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(QChIE25g.MY3jR mY3jR, ForgotEnterNumberFragment forgotEnterNumberFragment) {
            super(mY3jR);
            this.njNibPNp = forgotEnterNumberFragment;
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
            th2.getLocalizedMessage();
            FragmentActivity activity = this.njNibPNp.getActivity();
            if (activity != null) {
                activity.runOnUiThread(this.njNibPNp.new AAnYcst());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $mobileNo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String str, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$mobileNo = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ForgotEnterNumberFragment.this.new RFQ3AA8(this.$mobileNo, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ForgotEnterNumberFragment forgotEnterNumberFragment = ForgotEnterNumberFragment.this;
                String str = this.$mobileNo;
                this.label = 1;
                obj = forgotEnterNumberFragment.kizXFy(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                ForgotEnterNumberFragment.this.awwDYus().mdZSo(this.$mobileNo, p497q7.SFMiYa.KEY_VAL_OTP);
            } else if (ForgotEnterNumberFragment.this.isVisible()) {
                p416ng.AAnYcst.rjljd6i(ForgotEnterNumberFragment.this.requireContext(), ForgotEnterNumberFragment.this.getString(p261ig.NUIvmoc.some_went_wrong), new View.OnClickListener() { // from class: net.one97.paytm.oauth.fragment.Bv3FS
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ForgotEnterNumberFragment.RFQ3AA8.invokeSuspend$lambda$0(view);
                    }
                });
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(View view) {
        }
    }

    public ForgotEnterNumberFragment() {
        Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new net.one97.paytm.oauth.utils.H8UuVVi(new net.one97.paytm.oauth.utils.PGzD6265(this)));
        this.viewModel = new B7egvu(BgOcqi.aXYSYCVY(this, Reflection.getOrCreateKotlinClass(ForgotPwdViewModel.class), new net.one97.paytm.oauth.utils.LksRT6(lazy), new net.one97.paytm.oauth.utils.RkdvoZ(null, lazy), new net.one97.paytm.oauth.utils.IMpOqqn(this, lazy)));
        this.mobileNumber = "";
        this.exceptionHandler = new N1vNRFSd(QChIE25g.mK94T, this);
    }

    public static final boolean cHqesYC(ForgotEnterNumberFragment forgotEnterNumberFragment, TextView textView, int i10, KeyEvent keyEvent) {
        if (i10 != 6) {
            return false;
        }
        forgotEnterNumberFragment.yhZm6();
        return true;
    }

    public static final void eYV4OT(ForgotEnterNumberFragment forgotEnterNumberFragment, DialogInterface dialogInterface, int i10) {
        forgotEnterNumberFragment.yhZm6();
    }

    private final void initViews() {
        ProgressViewButton progressViewButton;
        TextInputLayout textInputLayout;
        MobilePrefixEditText mobilePrefixEditText;
        MobilePrefixEditText mobilePrefixEditText2;
        p385mg.Bv3FS bv3FS;
        MobilePrefixEditText mobilePrefixEditText3;
        MobilePrefixEditText mobilePrefixEditText4;
        Bundle extras = requireActivity().getIntent().getExtras();
        this.mobileNumber = extras != null ? extras.getString("login_mobile", "") : null;
        Bundle extras2 = requireActivity().getIntent().getExtras();
        String string = extras2 != null ? extras2.getString(p497q7.SFMiYa.OAUTH_EXTRA_PREVIOUS_SCREEN_NAME, "") : null;
        rVUZ0kT("forgot_password_phone_number_screen_loaded", CollectionsKt.arrayListOf(string != null ? string : ""));
        if (TextUtils.isEmpty(this.mobileNumber) && !TextUtils.isEmpty(p497q7.Lx1jI.iQPti(getContext()))) {
            this.mobileNumber = p497q7.Lx1jI.iQPti(getContext());
        }
        String str = "+91 " + OAuthUtils.n84TFkA9(this.mobileNumber);
        p385mg.Bv3FS bv3FS2 = this.binding;
        if (bv3FS2 != null && (mobilePrefixEditText4 = bv3FS2.zYD7SXW6) != null) {
            mobilePrefixEditText4.setText(str);
        }
        if (str.length() <= 15 && (bv3FS = this.binding) != null && (mobilePrefixEditText3 = bv3FS.zYD7SXW6) != null) {
            mobilePrefixEditText3.setSelection(str.length());
        }
        p385mg.Bv3FS bv3FS3 = this.binding;
        if (bv3FS3 != null && (mobilePrefixEditText2 = bv3FS3.zYD7SXW6) != null) {
            mobilePrefixEditText2.setTextChangedListener(new MobilePrefixEditText.AAnYcst() { // from class: net.one97.paytm.oauth.fragment.HicDZW
                @Override // net.one97.paytm.oauth.view.MobilePrefixEditText.AAnYcst
                public final void afterTextChanged(Editable editable) {
                    ForgotEnterNumberFragment.xdu68(this.eszJ2B0a, editable);
                }
            });
        }
        p385mg.Bv3FS bv3FS4 = this.binding;
        if (bv3FS4 != null && (mobilePrefixEditText = bv3FS4.zYD7SXW6) != null) {
            mobilePrefixEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: net.one97.paytm.oauth.fragment.JQAVH
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
                    return ForgotEnterNumberFragment.cHqesYC(this.eszJ2B0a, textView, i10, keyEvent);
                }
            });
        }
        p385mg.Bv3FS bv3FS5 = this.binding;
        if (bv3FS5 != null && (textInputLayout = bv3FS5.dNE3s) != null) {
            textInputLayout.setHint(getString(p261ig.NUIvmoc.oauth_mobile_number));
        }
        p385mg.Bv3FS bv3FS6 = this.binding;
        if (bv3FS6 != null && (progressViewButton = bv3FS6.vo5p9AUA) != null) {
            progressViewButton.setButtonText(getString(p261ig.NUIvmoc.oauth_login_securely));
        }
        if (getActivity() instanceof OAuthBaseActivity) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.oauth.activity.OAuthBaseActivity");
            OAuthBaseActivity oAuthBaseActivity = (OAuthBaseActivity) activity;
            p385mg.Bv3FS bv3FS7 = this.binding;
            oAuthBaseActivity.kbvYIwF(bv3FS7 != null ? bv3FS7.i2VlO : null, false);
        }
    }

    private final void ncaY0ovd(String mobileNo) {
        ProgressViewButton progressViewButton;
        OAuthUtils.bsO5Vo(requireActivity());
        p385mg.Bv3FS bv3FS = this.binding;
        if (bv3FS != null && (progressViewButton = bv3FS.vo5p9AUA) != null) {
            progressViewButton.qLLw0g();
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.eLbhX59K().plus(this.exceptionHandler), null, new RFQ3AA8(mobileNo, null), 2, null);
    }

    private final void rVUZ0kT(String action, ArrayList labels) {
        p261ig.N1vNRFSd.aXYSYCVY(OauthModule.uTIfLNK0(), OauthModule.uTIfLNK0().getApplicationContext(), "forgot_password", action, labels, null, "/forgot_password_phone_number", "oauth", null, 128, null);
    }

    private final void setListeners() {
        p385mg.JmXmcSi jmXmcSi;
        AppCompatTextView appCompatTextView;
        p385mg.JmXmcSi jmXmcSi2;
        AppCompatTextView appCompatTextView2;
        ProgressViewButton progressViewButton;
        p385mg.Bv3FS bv3FS = this.binding;
        if (bv3FS != null && (progressViewButton = bv3FS.vo5p9AUA) != null) {
            progressViewButton.setOnClickListener(this);
        }
        p385mg.Bv3FS bv3FS2 = this.binding;
        if (bv3FS2 != null && (jmXmcSi2 = bv3FS2.fdmP9GD) != null && (appCompatTextView2 = jmXmcSi2.zYD7SXW6) != null) {
            appCompatTextView2.setOnClickListener(this);
        }
        p385mg.Bv3FS bv3FS3 = this.binding;
        if (bv3FS3 == null || (jmXmcSi = bv3FS3.fdmP9GD) == null || (appCompatTextView = jmXmcSi.xINpNt2d) == null) {
            return;
        }
        appCompatTextView.setOnClickListener(this);
    }

    private final void tGEOvI2() {
        awwDYus().getForgotPasswordLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.oauth.fragment.GU39Hcg
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                ForgotEnterNumberFragment.zQo6G(this.njNibPNp, (p261ig.JmXmcSi) obj);
            }
        });
    }

    public static final void xdu68(ForgotEnterNumberFragment forgotEnterNumberFragment, Editable editable) {
        TextInputLayout textInputLayout;
        TextInputLayout textInputLayout2;
        p385mg.Bv3FS bv3FS = forgotEnterNumberFragment.binding;
        if (bv3FS != null && (textInputLayout2 = bv3FS.dNE3s) != null) {
            textInputLayout2.setError(null);
        }
        p385mg.Bv3FS bv3FS2 = forgotEnterNumberFragment.binding;
        if (bv3FS2 == null || (textInputLayout = bv3FS2.dNE3s) == null) {
            return;
        }
        textInputLayout.setErrorEnabled(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void zQo6G(ForgotEnterNumberFragment forgotEnterNumberFragment, p261ig.JmXmcSi jmXmcSi) {
        p261ig.JmXmcSi jmXmcSiELbhX59K;
        ProgressViewButton progressViewButton;
        if (jmXmcSi == null || (jmXmcSiELbhX59K = jmXmcSi.eLbhX59K()) == null) {
            return;
        }
        p385mg.Bv3FS bv3FS = forgotEnterNumberFragment.binding;
        if (bv3FS != null && (progressViewButton = bv3FS.vo5p9AUA) != null) {
            progressViewButton.q1ORKN();
        }
        if (jmXmcSiELbhX59K.eszJ2B0a == 101) {
            forgotEnterNumberFragment.y2LsG((IJRPaytmDataModel) jmXmcSiELbhX59K.aXYSYCVY, forgotEnterNumberFragment.eKMa02P());
            return;
        }
        T t10 = jmXmcSiELbhX59K.aXYSYCVY;
        Intrinsics.checkNotNull(t10, "null cannot be cast to non-null type net.one97.paytm.oauth.models.ErrorModel");
        forgotEnterNumberFragment.sxFvHXY((p475pg.U080F) t10, forgotEnterNumberFragment.eKMa02P());
    }

    public final ForgotPwdViewModel awwDYus() {
        return (ForgotPwdViewModel) this.viewModel.getValue();
    }

    public final void bPMWP(String mobileNo) {
        ProgressViewButton progressViewButton;
        ProgressViewButton progressViewButton2;
        p385mg.Bv3FS bv3FS = this.binding;
        if (bv3FS != null && (progressViewButton2 = bv3FS.vo5p9AUA) != null) {
            progressViewButton2.qLLw0g();
        }
        O0DWnU.uYRSwDm(O0DWnU.eszJ2B0a, mobileNo, null, 2, null);
        if (this.apiRetryCount < 2) {
            ncaY0ovd(mobileNo);
            this.apiRetryCount++;
            return;
        }
        this.apiRetryCount = 0;
        p385mg.Bv3FS bv3FS2 = this.binding;
        if (bv3FS2 != null && (progressViewButton = bv3FS2.vo5p9AUA) != null) {
            progressViewButton.q1ORKN();
        }
        p497q7.Lx1jI.iu8f9oI(requireContext(), getString(p261ig.NUIvmoc.oauth_error), getString(p261ig.NUIvmoc.some_went_wrong));
    }

    public final String eKMa02P() {
        MobilePrefixEditText mobilePrefixEditText;
        MobilePrefixEditText mobilePrefixEditText2;
        p385mg.Bv3FS bv3FS = this.binding;
        Editable text = null;
        if (TextUtils.isEmpty(String.valueOf((bv3FS == null || (mobilePrefixEditText2 = bv3FS.zYD7SXW6) == null) ? null : mobilePrefixEditText2.getText()))) {
            return "";
        }
        p385mg.Bv3FS bv3FS2 = this.binding;
        if (bv3FS2 != null && (mobilePrefixEditText = bv3FS2.zYD7SXW6) != null) {
            text = mobilePrefixEditText.getText();
        }
        return new Regex("\\s+").replace(StringsKt.replace$default(String.valueOf(text), "+91 ", "", false, 4, (Object) null), "");
    }

    public final void k5jtefQd(int visibility) {
        p385mg.JmXmcSi jmXmcSi;
        Group group;
        AppCompatTextView appCompatTextView;
        AppCompatImageView appCompatImageView;
        p385mg.Bv3FS bv3FS = this.binding;
        if (bv3FS != null && (appCompatImageView = bv3FS.xINpNt2d) != null) {
            appCompatImageView.setVisibility(visibility);
        }
        p385mg.Bv3FS bv3FS2 = this.binding;
        if (bv3FS2 != null && (appCompatTextView = bv3FS2.gmzPK) != null) {
            appCompatTextView.setVisibility(visibility);
        }
        p385mg.Bv3FS bv3FS3 = this.binding;
        if (bv3FS3 == null || (jmXmcSi = bv3FS3.fdmP9GD) == null || (group = jmXmcSi.vo5p9AUA) == null) {
            return;
        }
        group.setVisibility(visibility);
    }

    public final Object kizXFy(String str, Continuation continuation) {
        return kotlinx.coroutines.Lx1jI.aXYSYCVY(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY().plus(this.exceptionHandler), null, new LNd998w(str, null), 2, null).rjljd6i(continuation);
    }

    public final String nZA6mbkU() {
        return Intrinsics.areEqual(eKMa02P(), this.mobileNumber) ? "same_mobile_number" : "diff_mobile_number";
    }

    @Override // net.one97.paytm.oauth.fragment.N1vNRFSd, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        Window window;
        super.onActivityCreated(savedInstanceState);
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setSoftInputMode(32);
        }
        p261ig.N1vNRFSd n1vNRFSdUTIfLNK0 = OauthModule.uTIfLNK0();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        n1vNRFSdUTIfLNK0.sendOpenScreenWithDeviceInfo("/forgot_password_phone_number", "oauth", contextRequireContext);
        initViews();
        tGEOvI2();
        setListeners();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i10 = p261ig.VI3TfJlk.btnProceedSecurely;
        if (numValueOf != null && numValueOf.intValue() == i10) {
            yhZm6();
            return;
        }
        int i11 = p261ig.VI3TfJlk.lblUnableOtp;
        if (numValueOf == null || numValueOf.intValue() != i11) {
            int i12 = p261ig.VI3TfJlk.lblResetPwd;
            if (numValueOf == null || numValueOf.intValue() != i12) {
                return;
            }
        }
        OAuthUtils.rrOpSI(getFragmentManager(), eKMa02P());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        p385mg.Bv3FS bv3FSELbhX59K = p385mg.Bv3FS.eLbhX59K(inflater, container, false);
        this.binding = bv3FSELbhX59K;
        if (bv3FSELbhX59K != null) {
            return bv3FSELbhX59K.getRoot();
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    public final void sxFvHXY(p475pg.U080F model, String mobileNo) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(mobileNo, "mobileNo");
        if (OAuthUtils.jdF33N(getActivity(), this, model.getCustomError())) {
            return;
        }
        if (UjGBKKw.oZ7qYn(model)) {
            bPMWP(mobileNo);
            return;
        }
        if (model.getStatus() == -1) {
            String string = getString(p261ig.NUIvmoc.no_connection);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = getString(p261ig.NUIvmoc.no_internet);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            OAuthUtils.yiLiUsMh(requireContext(), string, string2, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.oauth.fragment.Lx1jI
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    ForgotEnterNumberFragment.eYV4OT(this.njNibPNp, dialogInterface, i10);
                }
            });
            return;
        }
        if (model.getCustomError() == null) {
            p497q7.Lx1jI.iu8f9oI(requireContext(), getString(p261ig.NUIvmoc.oauth_error), getString(p261ig.NUIvmoc.some_went_wrong));
            return;
        }
        byte[] bArr = model.getCustomError().networkResponse.data;
        if (bArr != null) {
            try {
                JSONObject jSONObject = new JSONObject(new String(bArr, Charsets.UTF_8));
                String string3 = jSONObject.getString("message");
                String string4 = jSONObject.getString("responseCode");
                rVUZ0kT("proceed_clicked", CollectionsKt.arrayListOf(nZA6mbkU(), string3, "api", string4));
                int status = model.getStatus();
                Integer num = net.one97.paytm.oauth.utils.QChIE25g.ivfTYNl;
                if (num != null && status == num.intValue() && Intrinsics.areEqual("BE1423003", string4)) {
                    bPMWP(mobileNo);
                } else {
                    p497q7.Lx1jI.iu8f9oI(requireContext(), getString(p261ig.NUIvmoc.oauth_error), string3);
                }
            } catch (JSONException unused) {
                p497q7.Lx1jI.iu8f9oI(requireContext(), getString(p261ig.NUIvmoc.oauth_error), getString(p261ig.NUIvmoc.some_went_wrong));
            }
        }
    }

    public final void y2LsG(IJRPaytmDataModel model, String mobileNo) {
        Intrinsics.checkNotNullParameter(mobileNo, "mobileNo");
        if (model instanceof p475pg.AliKj1I) {
            p475pg.AliKj1I aliKj1I = (p475pg.AliKj1I) model;
            String responseCode = aliKj1I.getResponseCode();
            if (responseCode != null) {
                int iHashCode = responseCode.hashCode();
                if (iHashCode != 1537) {
                    if (iHashCode != 54399) {
                        if (iHashCode == 2080801056 && responseCode.equals("FP_115")) {
                            rVUZ0kT("proceed_clicked", CollectionsKt.arrayListOf(nZA6mbkU(), aliKj1I.getMessage(), "api", aliKj1I.getResponseCode()));
                            OAuthUtils.rrOpSI(getFragmentManager(), eKMa02P());
                            return;
                        }
                    } else if (responseCode.equals("708")) {
                        k5jtefQd(0);
                        return;
                    }
                } else if (responseCode.equals(WebLogin.RESPONSE_CODE_SUCCESS)) {
                    rVUZ0kT("proceed_clicked", CollectionsKt.arrayListOf(nZA6mbkU()));
                    VVpVRy.MY3jR mY3jREszJ2B0a = VVpVRy.eszJ2B0a();
                    Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a, "navActionEnterOtp(...)");
                    mY3jREszJ2B0a.zDWsfFRp(mobileNo);
                    String stateToken = aliKj1I.getStateToken();
                    if (stateToken == null) {
                        stateToken = "";
                    }
                    mY3jREszJ2B0a.ivfTYNl(stateToken);
                    androidx.navigation.fragment.MY3jR.eszJ2B0a(this).egsKh(mY3jREszJ2B0a);
                    return;
                }
            }
            p497q7.Lx1jI.iu8f9oI(requireContext(), getString(p261ig.NUIvmoc.oauth_error), aliKj1I.getMessage());
        }
    }

    public final void yhZm6() {
        TextInputLayout textInputLayout;
        TextInputLayout textInputLayout2;
        TextInputLayout textInputLayout3;
        TextInputLayout textInputLayout4;
        ProgressViewButton progressViewButton;
        p385mg.Bv3FS bv3FS = this.binding;
        if (bv3FS == null || (progressViewButton = bv3FS.vo5p9AUA) == null || !progressViewButton.getIsProgressShowing()) {
            k5jtefQd(8);
            String strEKMa02P = eKMa02P();
            if (OAuthUtils.z3luKc(strEKMa02P)) {
                p385mg.Bv3FS bv3FS2 = this.binding;
                if (bv3FS2 != null && (textInputLayout2 = bv3FS2.dNE3s) != null) {
                    textInputLayout2.setErrorEnabled(false);
                }
                p385mg.Bv3FS bv3FS3 = this.binding;
                if (bv3FS3 != null && (textInputLayout = bv3FS3.dNE3s) != null) {
                    textInputLayout.setError(null);
                }
                ncaY0ovd(strEKMa02P);
                return;
            }
            p385mg.Bv3FS bv3FS4 = this.binding;
            if (bv3FS4 != null && (textInputLayout4 = bv3FS4.dNE3s) != null) {
                textInputLayout4.setErrorEnabled(true);
            }
            p385mg.Bv3FS bv3FS5 = this.binding;
            if (bv3FS5 != null && (textInputLayout3 = bv3FS5.dNE3s) != null) {
                textInputLayout3.setError(getString(p261ig.NUIvmoc.msg_invalid_mobile));
            }
            rVUZ0kT("proceed_clicked", CollectionsKt.arrayListOf(nZA6mbkU(), getString(p261ig.NUIvmoc.msg_invalid_mobile), CJRConstants.APP));
        }
    }
}
