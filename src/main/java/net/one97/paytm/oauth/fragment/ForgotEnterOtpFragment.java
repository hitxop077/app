package net.one97.paytm.oauth.fragment;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.BgOcqi;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkResponse;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Charsets;
import net.one97.paytm.common.entity.auth.WebLogin;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.utils.B7egvu;
import net.one97.paytm.oauth.utils.OAuthUtils;
import net.one97.paytm.oauth.utils.QChIE25g;
import net.one97.paytm.oauth.view.OtpView;
import net.one97.paytm.oauth.viewmodel.ForgotPwdViewModel;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 E2\u00020\u00012\u00020\u0002:\u0001FB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J1\u0010\u000e\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0018\b\u0002\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\t0\u000bj\b\u0012\u0004\u0012\u00020\t`\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001b\u0010\u0004J\u0019\u0010\u001d\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020\u00052\u0006\u0010 \u001a\u00020#¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\tH\u0014¢\u0006\u0004\b'\u0010(J\u001f\u0010-\u001a\u00020\u00052\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+H\u0014¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0005H\u0016¢\u0006\u0004\b/\u0010\u0004J\u0017\u00101\u001a\u00020\u00052\u0006\u00100\u001a\u00020\tH\u0002¢\u0006\u0004\b1\u0010(J\u000f\u00102\u001a\u00020\u0005H\u0002¢\u0006\u0004\b2\u0010\u0004R\u0018\u00105\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00100\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00104R\u001b\u0010<\u001a\u0002078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0016\u0010@\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006I²\u0006\f\u0010H\u001a\u00020G8\nX\u008a\u0084\u0002"}, d2 = {"Lnet/one97/paytm/oauth/fragment/ForgotEnterOtpFragment;", "Lnet/one97/paytm/oauth/fragment/W7Cnq5;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "", "eYV4OT", "initViews", "setListeners", "", "action", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "labels", "l67YuttP", "(Ljava/lang/String;Ljava/util/ArrayList;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "onStart", SFConstants.VIEW, "onClick", "(Landroid/view/View;)V", "Lcom/paytm/network/model/IJRPaytmDataModel;", "model", "onApiSuccess", "(Lcom/paytm/network/model/IJRPaytmDataModel;)V", "Lpg/U080F;", "k5jtefQd", "(Lpg/U080F;)V", "otp", "tGEOvI2", "(Ljava/lang/String;)V", "Lnet/one97/paytm/oauth/fragment/W7Cnq5$MY3jR;", "state", "", "millisUntilFinished", "zQo6G", "(Lnet/one97/paytm/oauth/fragment/W7Cnq5$MY3jR;J)V", "onDestroyView", "mobileNo", "y2LsG", "bPMWP", "xnFvJEz", "Ljava/lang/String;", "stateToken", "cOkM2", "Lnet/one97/paytm/oauth/viewmodel/ForgotPwdViewModel;", "sRtu3PUY", "Lkotlin/Lazy;", "rVUZ0kT", "()Lnet/one97/paytm/oauth/viewmodel/ForgotPwdViewModel;", "viewModel", "", "ytgMq", "Z", "isResendOtp", "Lmg/VVpVRy;", "lw3QOa", "Lmg/VVpVRy;", "binding", "qLTwSRg", "MY3jR", "Lnet/one97/paytm/oauth/fragment/NUIvmoc;", "args", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ForgotEnterOtpFragment extends W7Cnq5 implements View.OnClickListener {

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public String mobileNo;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public p385mg.VVpVRy binding;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public String stateToken;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public boolean isResendOtp;
    public static final int kEFka3 = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[W7Cnq5.MY3jR.values().length];
            try {
                iArr[W7Cnq5.MY3jR.STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[W7Cnq5.MY3jR.UPDATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[W7Cnq5.MY3jR.FINISHED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements OtpView.MY3jR {
        public LNd998w() {
        }

        @Override // net.one97.paytm.oauth.view.OtpView.MY3jR
        public void eszJ2B0a(Editable s10, boolean z10) {
            AppCompatTextView appCompatTextView;
            Intrinsics.checkNotNullParameter(s10, "s");
            p385mg.VVpVRy vVpVRy = ForgotEnterOtpFragment.this.binding;
            if (vVpVRy == null || (appCompatTextView = vVpVRy.zYD7SXW6) == null) {
                return;
            }
            appCompatTextView.setVisibility(8);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Function0 {
        public final /* synthetic */ Fragment njNibPNp;

        public RFQ3AA8(Fragment fragment) {
            this.njNibPNp = fragment;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final Bundle invoke() {
            Bundle arguments = this.njNibPNp.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this.njNibPNp + " has null arguments");
        }
    }

    public ForgotEnterOtpFragment() {
        Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new net.one97.paytm.oauth.utils.H8UuVVi(new net.one97.paytm.oauth.utils.PGzD6265(this)));
        this.viewModel = new B7egvu(BgOcqi.aXYSYCVY(this, Reflection.getOrCreateKotlinClass(ForgotPwdViewModel.class), new net.one97.paytm.oauth.utils.LksRT6(lazy), new net.one97.paytm.oauth.utils.RkdvoZ(null, lazy), new net.one97.paytm.oauth.utils.IMpOqqn(this, lazy)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void cHqesYC(ForgotEnterOtpFragment forgotEnterOtpFragment, p261ig.JmXmcSi jmXmcSi) {
        p261ig.JmXmcSi jmXmcSiELbhX59K;
        if (jmXmcSi != null && (jmXmcSiELbhX59K = jmXmcSi.eLbhX59K()) != null) {
            p385mg.VVpVRy vVpVRy = forgotEnterOtpFragment.binding;
            OAuthUtils.akPTh9t(vVpVRy != null ? vVpVRy.i2VlO : null);
            if (jmXmcSiELbhX59K.eszJ2B0a == 101) {
                forgotEnterOtpFragment.onApiSuccess((IJRPaytmDataModel) jmXmcSiELbhX59K.aXYSYCVY);
            } else {
                T t10 = jmXmcSiELbhX59K.aXYSYCVY;
                Intrinsics.checkNotNull(t10, "null cannot be cast to non-null type net.one97.paytm.oauth.models.ErrorModel");
                forgotEnterOtpFragment.k5jtefQd((p475pg.U080F) t10);
            }
        }
        forgotEnterOtpFragment.isResendOtp = false;
    }

    public static /* synthetic */ void dtqdTx(ForgotEnterOtpFragment forgotEnterOtpFragment, String str, ArrayList arrayList, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            arrayList = new ArrayList();
        }
        forgotEnterOtpFragment.l67YuttP(str, arrayList);
    }

    private final void eYV4OT() {
        rVUZ0kT().getValidateOtpV4LiveData().observe(this, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.oauth.fragment.U080F
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                ForgotEnterOtpFragment.xdu68(this.njNibPNp, (p261ig.JmXmcSi) obj);
            }
        });
        rVUZ0kT().getForgotPasswordLiveData().observe(this, new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.oauth.fragment.VI3TfJlk
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                ForgotEnterOtpFragment.cHqesYC(this.njNibPNp, (p261ig.JmXmcSi) obj);
            }
        });
    }

    private final void initViews() {
        AppCompatTextView appCompatTextView;
        u7rjw8k1.AXWzg4r aXWzg4r = new u7rjw8k1.AXWzg4r(Reflection.getOrCreateKotlinClass(NUIvmoc.class), new RFQ3AA8(this));
        this.mobileNo = verQq(aXWzg4r).eszJ2B0a();
        this.stateToken = verQq(aXWzg4r).aXYSYCVY();
        p385mg.VVpVRy vVpVRy = this.binding;
        if (vVpVRy == null || (appCompatTextView = vVpVRy.vskcqLTQ) == null) {
            return;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = getString(p261ig.NUIvmoc.lbl_verify_your_mobile_number);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{OAuthUtils.n84TFkA9(this.mobileNo)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        appCompatTextView.setText(str);
    }

    private final void l67YuttP(String action, ArrayList labels) {
        p261ig.N1vNRFSd.aXYSYCVY(OauthModule.uTIfLNK0(), OauthModule.uTIfLNK0().getApplicationContext(), "forgot_password", action, labels, null, "/forgot_password_sms", "oauth", null, 128, null);
    }

    public static final void oTNo2(ForgotEnterOtpFragment forgotEnterOtpFragment, DialogInterface dialogInterface, int i10) {
        forgotEnterOtpFragment.bPMWP();
    }

    private final void setListeners() {
        p385mg.JmXmcSi jmXmcSi;
        AppCompatTextView appCompatTextView;
        p385mg.JmXmcSi jmXmcSi2;
        AppCompatTextView appCompatTextView2;
        AppCompatTextView appCompatTextView3;
        AppCompatTextView appCompatTextView4;
        OtpView otpView;
        p385mg.VVpVRy vVpVRy = this.binding;
        if (vVpVRy != null && (otpView = vVpVRy.zigsCJW) != null) {
            otpView.setOtpTextChangeListener(new LNd998w());
        }
        p385mg.VVpVRy vVpVRy2 = this.binding;
        if (vVpVRy2 != null && (appCompatTextView4 = vVpVRy2.gmzPK) != null) {
            appCompatTextView4.setOnClickListener(this);
        }
        p385mg.VVpVRy vVpVRy3 = this.binding;
        if (vVpVRy3 != null && (appCompatTextView3 = vVpVRy3.ca3iT) != null) {
            appCompatTextView3.setOnClickListener(this);
        }
        p385mg.VVpVRy vVpVRy4 = this.binding;
        if (vVpVRy4 != null && (jmXmcSi2 = vVpVRy4.fdmP9GD) != null && (appCompatTextView2 = jmXmcSi2.zYD7SXW6) != null) {
            appCompatTextView2.setOnClickListener(this);
        }
        p385mg.VVpVRy vVpVRy5 = this.binding;
        if (vVpVRy5 == null || (jmXmcSi = vVpVRy5.fdmP9GD) == null || (appCompatTextView = jmXmcSi.xINpNt2d) == null) {
            return;
        }
        appCompatTextView.setOnClickListener(this);
    }

    public static final NUIvmoc verQq(u7rjw8k1.AXWzg4r aXWzg4r) {
        return (NUIvmoc) aXWzg4r.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void xdu68(ForgotEnterOtpFragment forgotEnterOtpFragment, p261ig.JmXmcSi jmXmcSi) {
        p261ig.JmXmcSi jmXmcSiELbhX59K;
        p385mg.VVpVRy vVpVRy = forgotEnterOtpFragment.binding;
        OAuthUtils.akPTh9t(vVpVRy != null ? vVpVRy.i2VlO : null);
        if (jmXmcSi == null || (jmXmcSiELbhX59K = jmXmcSi.eLbhX59K()) == null) {
            return;
        }
        if (jmXmcSiELbhX59K.eszJ2B0a == 101) {
            forgotEnterOtpFragment.onApiSuccess((IJRPaytmDataModel) jmXmcSiELbhX59K.aXYSYCVY);
            return;
        }
        T t10 = jmXmcSiELbhX59K.aXYSYCVY;
        Intrinsics.checkNotNull(t10, "null cannot be cast to non-null type net.one97.paytm.oauth.models.ErrorModel");
        forgotEnterOtpFragment.k5jtefQd((p475pg.U080F) t10);
    }

    public final void bPMWP() {
        OtpView otpView;
        String otp;
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        p385mg.VVpVRy vVpVRy = this.binding;
        if (vVpVRy == null || (otpView = vVpVRy.zigsCJW) == null || (otp = otpView.getOtp()) == null) {
            return;
        }
        String strOBgel = oBgel(otp);
        if (TextUtils.isEmpty(strOBgel)) {
            OAuthUtils.bsO5Vo(requireActivity());
            p385mg.VVpVRy vVpVRy2 = this.binding;
            OAuthUtils.wZvYQ(vVpVRy2 != null ? vVpVRy2.i2VlO : null);
            rVUZ0kT().n40GqHTQ(otp, this.stateToken);
            return;
        }
        l67YuttP("confirm_clicked", CollectionsKt.arrayListOf("otp", strOBgel, CJRConstants.APP));
        p385mg.VVpVRy vVpVRy3 = this.binding;
        if (vVpVRy3 != null && (appCompatTextView2 = vVpVRy3.zYD7SXW6) != null) {
            appCompatTextView2.setVisibility(0);
        }
        p385mg.VVpVRy vVpVRy4 = this.binding;
        if (vVpVRy4 == null || (appCompatTextView = vVpVRy4.zYD7SXW6) == null) {
            return;
        }
        appCompatTextView.setText(strOBgel);
    }

    public final void k5jtefQd(p475pg.U080F model) {
        byte[] bArr;
        Intrinsics.checkNotNullParameter(model, "model");
        if (OAuthUtils.jdF33N(getActivity(), this, model.getCustomError())) {
            return;
        }
        if (model.getStatus() == -1) {
            String string = getString(p261ig.NUIvmoc.no_connection);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = getString(p261ig.NUIvmoc.no_internet);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            OAuthUtils.yiLiUsMh(requireContext(), string, string2, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.oauth.fragment.Gyx10a
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    ForgotEnterOtpFragment.oTNo2(this.njNibPNp, dialogInterface, i10);
                }
            });
            return;
        }
        if (model.getCustomError() == null) {
            p497q7.Lx1jI.iu8f9oI(requireContext(), getString(p261ig.NUIvmoc.oauth_error), getString(p261ig.NUIvmoc.some_went_wrong));
            return;
        }
        NetworkResponse networkResponse = model.getCustomError().networkResponse;
        if (networkResponse == null || (bArr = networkResponse.data) == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(bArr, Charsets.UTF_8));
            String string3 = jSONObject.getString("message");
            String string4 = jSONObject.getString("responseCode");
            int status = model.getStatus();
            Integer num = QChIE25g.ivfTYNl;
            if (num != null && status == num.intValue() && Intrinsics.areEqual("BE1423003", string4)) {
                p261ig.N1vNRFSd n1vNRFSdUTIfLNK0 = OauthModule.uTIfLNK0();
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                n1vNRFSdUTIfLNK0.handleSessionTimeOut((AppCompatActivity) fragmentActivityRequireActivity, model.getCustomError(), null, null, true, false);
            } else {
                OAuthUtils.uYRSwDm(requireActivity(), string3);
            }
        } catch (JSONException unused) {
            p497q7.Lx1jI.iu8f9oI(requireContext(), getString(p261ig.NUIvmoc.oauth_error), getString(p261ig.NUIvmoc.some_went_wrong));
        }
    }

    @Override // net.one97.paytm.oauth.fragment.W7Cnq5, net.one97.paytm.oauth.fragment.N1vNRFSd, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        Bundle extras = requireActivity().getIntent().getExtras();
        String string = extras != null ? extras.getString(p497q7.SFMiYa.OAUTH_EXTRA_PREVIOUS_SCREEN_NAME, "") : null;
        l67YuttP("forgot_password_sms_screen_loaded", CollectionsKt.arrayListOf(string != null ? string : ""));
        p261ig.N1vNRFSd n1vNRFSdUTIfLNK0 = OauthModule.uTIfLNK0();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        n1vNRFSdUTIfLNK0.sendOpenScreenWithDeviceInfo("/forgot_password_sms", "oauth", contextRequireContext);
        initViews();
        eYV4OT();
        setListeners();
    }

    public final void onApiSuccess(IJRPaytmDataModel model) {
        String state;
        String responseCode;
        String message;
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        p385mg.JmXmcSi jmXmcSi;
        Group group;
        AppCompatTextView appCompatTextView3;
        AppCompatTextView appCompatTextView4;
        AppCompatTextView appCompatTextView5;
        AppCompatImageView appCompatImageView;
        AppCompatTextView appCompatTextView6;
        if (model instanceof p475pg.AliKj1I) {
            p475pg.AliKj1I aliKj1I = (p475pg.AliKj1I) model;
            responseCode = aliKj1I.getResponseCode();
            message = aliKj1I.getMessage();
            state = aliKj1I.getStateToken();
        } else if (model instanceof p475pg.AfGFIA) {
            p475pg.AfGFIA afGFIA = (p475pg.AfGFIA) model;
            responseCode = afGFIA.getResponseCode();
            message = afGFIA.getMessage();
            state = afGFIA.getState();
        } else {
            state = "";
            responseCode = state;
            message = responseCode;
        }
        if (responseCode != null) {
            int iHashCode = responseCode.hashCode();
            if (iHashCode != 1537) {
                if (iHashCode != 51511) {
                    if (iHashCode != 54399) {
                        if (iHashCode == 2080801056 && responseCode.equals("FP_115")) {
                            l67YuttP("confirm_clicked", CollectionsKt.arrayListOf("otp"));
                            OAuthUtils.rrOpSI(getFragmentManager(), this.mobileNo);
                            return;
                        }
                    } else if (responseCode.equals("708")) {
                        p385mg.VVpVRy vVpVRy = this.binding;
                        if (vVpVRy != null && (appCompatTextView6 = vVpVRy.ca3iT) != null) {
                            appCompatTextView6.setVisibility(8);
                        }
                        p385mg.VVpVRy vVpVRy2 = this.binding;
                        if (vVpVRy2 != null && (appCompatImageView = vVpVRy2.xINpNt2d) != null) {
                            appCompatImageView.setVisibility(0);
                        }
                        p385mg.VVpVRy vVpVRy3 = this.binding;
                        if (vVpVRy3 != null && (appCompatTextView5 = vVpVRy3.zYD7SXW6) != null) {
                            appCompatTextView5.setVisibility(0);
                        }
                        p385mg.VVpVRy vVpVRy4 = this.binding;
                        if (vVpVRy4 != null && (appCompatTextView4 = vVpVRy4.zYD7SXW6) != null) {
                            appCompatTextView4.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), p261ig.VVpVRy.color_ffad00));
                        }
                        p385mg.VVpVRy vVpVRy5 = this.binding;
                        if (vVpVRy5 != null && (appCompatTextView3 = vVpVRy5.zYD7SXW6) != null) {
                            appCompatTextView3.setText(getString(p261ig.NUIvmoc.lbl_otp_limit_reached));
                        }
                        p385mg.VVpVRy vVpVRy6 = this.binding;
                        if (vVpVRy6 == null || (jmXmcSi = vVpVRy6.fdmP9GD) == null || (group = jmXmcSi.vo5p9AUA) == null) {
                            return;
                        }
                        group.setVisibility(0);
                        return;
                    }
                } else if (responseCode.equals("403")) {
                    p385mg.VVpVRy vVpVRy7 = this.binding;
                    if (vVpVRy7 != null && (appCompatTextView2 = vVpVRy7.zYD7SXW6) != null) {
                        appCompatTextView2.setVisibility(0);
                    }
                    p385mg.VVpVRy vVpVRy8 = this.binding;
                    if (vVpVRy8 == null || (appCompatTextView = vVpVRy8.zYD7SXW6) == null) {
                        return;
                    }
                    appCompatTextView.setText(message);
                    return;
                }
            } else if (responseCode.equals(WebLogin.RESPONSE_CODE_SUCCESS)) {
                if (this.isResendOtp) {
                    this.stateToken = state;
                    N1vNRFSd.mEx3H(this, false, false, null, 7, null);
                    ncaY0ovd(p261ig.LNd998w.bsO5Vo().gbFHS2() * 1000);
                    kizXFy();
                    return;
                }
                l67YuttP("confirm_clicked", CollectionsKt.arrayListOf("otp"));
                O5Z56VT6.MY3jR mY3jREszJ2B0a = O5Z56VT6.eszJ2B0a();
                Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a, "navActionSetPassword(...)");
                mY3jREszJ2B0a.zDWsfFRp(this.mobileNo);
                mY3jREszJ2B0a.ivfTYNl(state != null ? state : "");
                u7rjw8k1.B7egvu b7egvuJAM6dcNA = androidx.navigation.fragment.MY3jR.eszJ2B0a(this).jAM6dcNA();
                if (b7egvuJAM6dcNA == null || b7egvuJAM6dcNA.eImdmIyv() != mY3jREszJ2B0a.eszJ2B0a()) {
                    androidx.navigation.fragment.MY3jR.eszJ2B0a(this).egsKh(mY3jREszJ2B0a);
                    return;
                }
                return;
            }
        }
        p497q7.Lx1jI.iu8f9oI(requireContext(), getString(p261ig.NUIvmoc.oauth_error), message);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i10 = p261ig.VI3TfJlk.btnConfirm;
        if (numValueOf != null && numValueOf.intValue() == i10) {
            bPMWP();
            return;
        }
        int i11 = p261ig.VI3TfJlk.requestOtp;
        if (numValueOf != null && numValueOf.intValue() == i11) {
            String str = this.mobileNo;
            if (str != null) {
                dtqdTx(this, "forgot_password_resend_otp", null, 2, null);
                y2LsG(str);
                return;
            }
            return;
        }
        int i12 = p261ig.VI3TfJlk.lblUnableOtp;
        if (numValueOf == null || numValueOf.intValue() != i12) {
            int i13 = p261ig.VI3TfJlk.lblResetPwd;
            if (numValueOf == null || numValueOf.intValue() != i13) {
                return;
            }
        }
        OAuthUtils.rrOpSI(getFragmentManager(), this.mobileNo);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        p385mg.VVpVRy vVpVRyELbhX59K = p385mg.VVpVRy.eLbhX59K(inflater, container, false);
        this.binding = vVpVRyELbhX59K;
        if (vVpVRyELbhX59K != null) {
            return vVpVRyELbhX59K.getRoot();
        }
        return null;
    }

    @Override // net.one97.paytm.oauth.fragment.W7Cnq5, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    @Override // net.one97.paytm.oauth.fragment.W7Cnq5, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (getMillisInFuture() > 0) {
            kizXFy();
        }
    }

    public final ForgotPwdViewModel rVUZ0kT() {
        return (ForgotPwdViewModel) this.viewModel.getValue();
    }

    @Override // net.one97.paytm.oauth.fragment.W7Cnq5
    public void tGEOvI2(String otp) {
        OtpView otpView;
        Intrinsics.checkNotNullParameter(otp, "otp");
        l67YuttP("otp_autofilled", CollectionsKt.arrayListOf("otp"));
        l67YuttP("proceed_auto", CollectionsKt.arrayListOf("otp"));
        p385mg.VVpVRy vVpVRy = this.binding;
        if (vVpVRy != null && (otpView = vVpVRy.zigsCJW) != null) {
            otpView.setOtp(otp);
        }
        bPMWP();
    }

    public final void y2LsG(String mobileNo) {
        OtpView otpView;
        p385mg.VVpVRy vVpVRy = this.binding;
        OAuthUtils.wZvYQ(vVpVRy != null ? vVpVRy.i2VlO : null);
        p385mg.VVpVRy vVpVRy2 = this.binding;
        if (vVpVRy2 != null && (otpView = vVpVRy2.zigsCJW) != null) {
            otpView.uTIfLNK0();
        }
        this.isResendOtp = true;
        rVUZ0kT().mdZSo(mobileNo, p497q7.SFMiYa.KEY_VAL_OTP);
    }

    @Override // net.one97.paytm.oauth.fragment.W7Cnq5
    public void zQo6G(W7Cnq5.MY3jR state, long millisUntilFinished) {
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        AppCompatTextView appCompatTextView3;
        AppCompatTextView appCompatTextView4;
        AppCompatTextView appCompatTextView5;
        Intrinsics.checkNotNullParameter(state, "state");
        int i10 = AAnYcst.eszJ2B0a[state.ordinal()];
        if (i10 == 1) {
            p385mg.VVpVRy vVpVRy = this.binding;
            if (vVpVRy != null && (appCompatTextView2 = vVpVRy.xnFvJEz) != null) {
                appCompatTextView2.setVisibility(0);
            }
            p385mg.VVpVRy vVpVRy2 = this.binding;
            if (vVpVRy2 == null || (appCompatTextView = vVpVRy2.ca3iT) == null) {
                return;
            }
            appCompatTextView.setVisibility(8);
            return;
        }
        if (i10 == 2) {
            String string = getString(p261ig.NUIvmoc.lbl_resend_otp_in_seconds, Long.valueOf(millisUntilFinished / ((long) 1000)));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            p385mg.VVpVRy vVpVRy3 = this.binding;
            if (vVpVRy3 == null || (appCompatTextView3 = vVpVRy3.xnFvJEz) == null) {
                return;
            }
            appCompatTextView3.setText(string);
            return;
        }
        if (i10 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        p385mg.VVpVRy vVpVRy4 = this.binding;
        if (vVpVRy4 != null && (appCompatTextView5 = vVpVRy4.xnFvJEz) != null) {
            appCompatTextView5.setVisibility(8);
        }
        p385mg.VVpVRy vVpVRy5 = this.binding;
        if (vVpVRy5 == null || (appCompatTextView4 = vVpVRy5.ca3iT) == null) {
            return;
        }
        appCompatTextView4.setVisibility(0);
    }
}
