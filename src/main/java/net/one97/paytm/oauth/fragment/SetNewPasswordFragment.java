package net.one97.paytm.oauth.fragment;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.CheckBox;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.BgOcqi;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.textfield.TextInputLayout;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.auth.WebLogin;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.utils.B7egvu;
import net.one97.paytm.oauth.utils.Db8eU7XV;
import net.one97.paytm.oauth.utils.O0DWnU;
import net.one97.paytm.oauth.utils.OAuthUtils;
import net.one97.paytm.oauth.utils.QChIE25g;
import net.one97.paytm.oauth.view.PasswordStrengthLayout;
import net.one97.paytm.oauth.viewmodel.ForgotPwdViewModel;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 A2\u00020\u00012\u00020\u0002:\u0001BB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\u0004J1\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0018\b\u0002\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\r0\u000fj\b\u0012\u0004\u0012\u00020\r`\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010 \u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00052\b\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\u00020\u00052\u0006\u0010#\u001a\u00020&¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0005H\u0016¢\u0006\u0004\b)\u0010\u0004J\u000f\u0010*\u001a\u00020\u0005H\u0002¢\u0006\u0004\b*\u0010\u0004J\u0017\u0010,\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\rH\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0005H\u0002¢\u0006\u0004\b.\u0010\u0004R\u0018\u00101\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00103\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00100R\u0016\u00106\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u001b\u0010<\u001a\u0002078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006E²\u0006\f\u0010D\u001a\u00020C8\nX\u008a\u0084\u0002"}, d2 = {"Lnet/one97/paytm/oauth/fragment/SetNewPasswordFragment;", "Lnet/one97/paytm/oauth/fragment/N1vNRFSd;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "", "oBgel", "initViews", "setListeners", "", "nZA6mbkU", "()Z", "awwDYus", "", "action", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "labels", "sxFvHXY", "(Ljava/lang/String;Ljava/util/ArrayList;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", SFConstants.VIEW, "onClick", "(Landroid/view/View;)V", "Lcom/paytm/network/model/IJRPaytmDataModel;", "model", "onApiSuccess", "(Lcom/paytm/network/model/IJRPaytmDataModel;)V", "Lpg/U080F;", "ncaY0ovd", "(Lpg/U080F;)V", "onDestroyView", "tGEOvI2", "password", "zQo6G", "(Ljava/lang/String;)V", "xdu68", "vskcqLTQ", "Ljava/lang/String;", "stateToken", "pz7TsV", "mobileNo", "dNE3s", "Z", "isLogOutAllDevices", "Lnet/one97/paytm/oauth/viewmodel/ForgotPwdViewModel;", "i2VlO", "Lkotlin/Lazy;", "yhZm6", "()Lnet/one97/paytm/oauth/viewmodel/ForgotPwdViewModel;", "viewModel", "Lmg/VI3TfJlk;", "zigsCJW", "Lmg/VI3TfJlk;", "binding", "ca3iT", "MY3jR", "Lnet/one97/paytm/oauth/fragment/ItX6BnZf;", "args", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SetNewPasswordFragment extends N1vNRFSd implements View.OnClickListener {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public boolean isLogOutAllDevices = true;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public String mobileNo;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public String stateToken;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public p385mg.VI3TfJlk binding;
    public static final int bBHqyf = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function0 {
        public final /* synthetic */ Fragment njNibPNp;

        public AAnYcst(Fragment fragment) {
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements DialogInterface.OnClickListener {
        public LNd998w() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            SetNewPasswordFragment.this.awwDYus();
            SetNewPasswordFragment.this.requireActivity().setResult(-1, new Intent().putExtra(p497q7.SFMiYa.OAUTH_EXTRA_FORGOT_PWD, true));
            SetNewPasswordFragment.this.requireActivity().finish();
        }
    }

    public SetNewPasswordFragment() {
        Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new net.one97.paytm.oauth.utils.H8UuVVi(new net.one97.paytm.oauth.utils.PGzD6265(this)));
        this.viewModel = new B7egvu(BgOcqi.aXYSYCVY(this, Reflection.getOrCreateKotlinClass(ForgotPwdViewModel.class), new net.one97.paytm.oauth.utils.LksRT6(lazy), new net.one97.paytm.oauth.utils.RkdvoZ(null, lazy), new net.one97.paytm.oauth.utils.IMpOqqn(this, lazy)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void awwDYus() {
        ArrayList arrayList = new ArrayList();
        if (this.isLogOutAllDevices) {
            if (OAuthUtils.fk0tr()) {
                O0DWnU o0DWnU = O0DWnU.eszJ2B0a;
                String str = this.mobileNo;
                if (str == null) {
                    str = "";
                }
                O0DWnU.uYRSwDm(o0DWnU, str, null, 2, null);
            }
            p261ig.N1vNRFSd n1vNRFSdUTIfLNK0 = OauthModule.uTIfLNK0();
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            n1vNRFSdUTIfLNK0.onLogout(fragmentActivityRequireActivity, false, null);
            p261ig.N1vNRFSd n1vNRFSdUTIfLNK1 = OauthModule.uTIfLNK0();
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            p261ig.N1vNRFSd.eszJ2B0a(n1vNRFSdUTIfLNK1, contextRequireContext, true, "/forgot_password_set_new", true, null, 16, null);
            arrayList.add("logout_all");
        } else {
            if (OAuthUtils.fk0tr()) {
                p261ig.N1vNRFSd n1vNRFSdUTIfLNK2 = OauthModule.uTIfLNK0();
                Context contextRequireContext2 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                p261ig.N1vNRFSd.eszJ2B0a(n1vNRFSdUTIfLNK2, contextRequireContext2, true, "/forgot_password_set_new", false, null, 16, null);
            } else {
                p261ig.N1vNRFSd n1vNRFSdUTIfLNK3 = OauthModule.uTIfLNK0();
                Context contextRequireContext3 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
                p261ig.N1vNRFSd.eszJ2B0a(n1vNRFSdUTIfLNK3, contextRequireContext3, true, "/forgot_password_set_new", true, null, 16, null);
            }
            arrayList.add("logout_none");
        }
        sxFvHXY("password_set_success", arrayList);
    }

    public static final ItX6BnZf eKMa02P(u7rjw8k1.AXWzg4r aXWzg4r) {
        return (ItX6BnZf) aXWzg4r.getValue();
    }

    public static /* synthetic */ void eYV4OT(SetNewPasswordFragment setNewPasswordFragment, String str, ArrayList arrayList, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            arrayList = new ArrayList();
        }
        setNewPasswordFragment.sxFvHXY(str, arrayList);
    }

    private final void initViews() {
        CheckBox checkBox;
        CheckBox checkBox2;
        TextInputLayout textInputLayout;
        TextInputLayout textInputLayout2;
        AppCompatTextView appCompatTextView;
        tGEOvI2();
        u7rjw8k1.AXWzg4r aXWzg4r = new u7rjw8k1.AXWzg4r(Reflection.getOrCreateKotlinClass(ItX6BnZf.class), new AAnYcst(this));
        this.mobileNo = eKMa02P(aXWzg4r).eszJ2B0a();
        this.stateToken = eKMa02P(aXWzg4r).aXYSYCVY();
        p385mg.VI3TfJlk vI3TfJlk = this.binding;
        if (vI3TfJlk != null && (appCompatTextView = vI3TfJlk.vskcqLTQ) != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = getString(p261ig.NUIvmoc.lbl_for_account_linked_to);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{OAuthUtils.n84TFkA9(this.mobileNo)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            appCompatTextView.setText(str);
        }
        p385mg.VI3TfJlk vI3TfJlk2 = this.binding;
        if (vI3TfJlk2 != null && (textInputLayout2 = vI3TfJlk2.i2VlO) != null) {
            textInputLayout2.setHint(getString(p261ig.NUIvmoc.lbl_enter_new_paytm_password));
        }
        p385mg.VI3TfJlk vI3TfJlk3 = this.binding;
        if (vI3TfJlk3 != null && (textInputLayout = vI3TfJlk3.zigsCJW) != null) {
            textInputLayout.setHint(getString(p261ig.NUIvmoc.lbl_re_enter_new_paytm_password));
        }
        this.isLogOutAllDevices = p261ig.LNd998w.bsO5Vo().xtDvlagA();
        p385mg.VI3TfJlk vI3TfJlk4 = this.binding;
        if (vI3TfJlk4 != null && (checkBox2 = vI3TfJlk4.gmzPK) != null) {
            String string2 = getString(p261ig.NUIvmoc.check_box_log_out_heading);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String string3 = getString(p261ig.NUIvmoc.check_box_log_out_subheading);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            net.one97.paytm.oauth.utils.ZKBAd.zDWsfFRp(checkBox2, string2, string3);
        }
        p385mg.VI3TfJlk vI3TfJlk5 = this.binding;
        if (vI3TfJlk5 == null || (checkBox = vI3TfJlk5.gmzPK) == null) {
            return;
        }
        checkBox.setChecked(p261ig.LNd998w.bsO5Vo().xtDvlagA());
    }

    public static final void kizXFy(SetNewPasswordFragment setNewPasswordFragment, DialogInterface dialogInterface, int i10) {
        AppCompatEditText appCompatEditText;
        p385mg.VI3TfJlk vI3TfJlk = setNewPasswordFragment.binding;
        setNewPasswordFragment.zQo6G(StringsKt.trim((CharSequence) String.valueOf((vI3TfJlk == null || (appCompatEditText = vI3TfJlk.zYD7SXW6) == null) ? null : appCompatEditText.getText())).toString());
    }

    private final boolean nZA6mbkU() {
        String string;
        AppCompatEditText appCompatEditText;
        AppCompatEditText appCompatEditText2;
        p385mg.VI3TfJlk vI3TfJlk = this.binding;
        Editable text = null;
        String string2 = StringsKt.trim((CharSequence) String.valueOf((vI3TfJlk == null || (appCompatEditText2 = vI3TfJlk.zYD7SXW6) == null) ? null : appCompatEditText2.getText())).toString();
        p385mg.VI3TfJlk vI3TfJlk2 = this.binding;
        if (vI3TfJlk2 != null && (appCompatEditText = vI3TfJlk2.xINpNt2d) != null) {
            text = appCompatEditText.getText();
        }
        String string3 = StringsKt.trim((CharSequence) String.valueOf(text)).toString();
        if (TextUtils.isEmpty(string2) || TextUtils.isEmpty(string3)) {
            string = getString(p261ig.NUIvmoc.fill_all_fields);
        } else if (string2.length() < Db8eU7XV.Companion.zPJpxWz()) {
            string = getString(p261ig.NUIvmoc.lbl_error_new_pwd_less_five);
        } else {
            string = !Intrinsics.areEqual(string2, string3) ? getString(p261ig.NUIvmoc.password_do_not_match) : "";
        }
        if (TextUtils.isEmpty(string)) {
            return true;
        }
        p497q7.Lx1jI.iu8f9oI(requireContext(), "", string);
        sxFvHXY("set_new_password_save_clicked", CollectionsKt.arrayListOf(string));
        return false;
    }

    private final void oBgel() {
        yhZm6().getSetNewPasswordLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.oauth.fragment.PGzD6265
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) throws JSONException {
                SetNewPasswordFragment.zECWbFJ(this.njNibPNp, (p261ig.JmXmcSi) obj);
            }
        });
    }

    private final void setListeners() {
        AppCompatEditText appCompatEditText;
        CheckBox checkBox;
        AppCompatTextView appCompatTextView;
        p385mg.VI3TfJlk vI3TfJlk = this.binding;
        if (vI3TfJlk != null && (appCompatTextView = vI3TfJlk.vo5p9AUA) != null) {
            appCompatTextView.setOnClickListener(this);
        }
        p385mg.VI3TfJlk vI3TfJlk2 = this.binding;
        if (vI3TfJlk2 != null && (checkBox = vI3TfJlk2.gmzPK) != null) {
            checkBox.setOnClickListener(this);
        }
        p385mg.VI3TfJlk vI3TfJlk3 = this.binding;
        if (vI3TfJlk3 == null || (appCompatEditText = vI3TfJlk3.zYD7SXW6) == null) {
            return;
        }
        appCompatEditText.addTextChangedListener(new RFQ3AA8());
    }

    private final void sxFvHXY(String action, ArrayList labels) {
        p261ig.N1vNRFSd.aXYSYCVY(OauthModule.uTIfLNK0(), OauthModule.uTIfLNK0().getApplicationContext(), "forgot_password", action, labels, null, "/forgot_password_set_new", "oauth", null, 128, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void zECWbFJ(SetNewPasswordFragment setNewPasswordFragment, p261ig.JmXmcSi jmXmcSi) throws JSONException {
        p261ig.JmXmcSi jmXmcSiELbhX59K;
        if (jmXmcSi == null || (jmXmcSiELbhX59K = jmXmcSi.eLbhX59K()) == null) {
            return;
        }
        p385mg.VI3TfJlk vI3TfJlk = setNewPasswordFragment.binding;
        OAuthUtils.akPTh9t(vI3TfJlk != null ? vI3TfJlk.dNE3s : null);
        if (jmXmcSiELbhX59K.eszJ2B0a == 101) {
            setNewPasswordFragment.onApiSuccess((IJRPaytmDataModel) jmXmcSiELbhX59K.aXYSYCVY);
            return;
        }
        T t10 = jmXmcSiELbhX59K.aXYSYCVY;
        Intrinsics.checkNotNull(t10, "null cannot be cast to non-null type net.one97.paytm.oauth.models.ErrorModel");
        setNewPasswordFragment.ncaY0ovd((p475pg.U080F) t10);
    }

    public final void ncaY0ovd(p475pg.U080F model) throws JSONException {
        Intrinsics.checkNotNullParameter(model, "model");
        if (OAuthUtils.jdF33N(getActivity(), this, model.getCustomError())) {
            return;
        }
        if (model.getStatus() == -1) {
            String string = getString(p261ig.NUIvmoc.no_connection);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = getString(p261ig.NUIvmoc.no_internet);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            OAuthUtils.yiLiUsMh(requireContext(), string, string2, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.oauth.fragment.AliKj1I
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    SetNewPasswordFragment.kizXFy(this.njNibPNp, dialogInterface, i10);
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
            JSONObject jSONObject = new JSONObject(new String(bArr, Charsets.UTF_8));
            String string3 = jSONObject.getString("message");
            String string4 = jSONObject.getString("responseCode");
            int status = model.getStatus();
            Integer num = QChIE25g.ivfTYNl;
            if (num == null || status != num.intValue() || !Intrinsics.areEqual("BE1423003", string4)) {
                OAuthUtils.uYRSwDm(requireActivity(), string3);
                return;
            }
            p261ig.N1vNRFSd n1vNRFSdUTIfLNK0 = OauthModule.uTIfLNK0();
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            n1vNRFSdUTIfLNK0.handleSessionTimeOut((AppCompatActivity) fragmentActivityRequireActivity, model.getCustomError(), null, null, true, false);
        }
    }

    @Override // net.one97.paytm.oauth.fragment.N1vNRFSd, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        Window window;
        super.onActivityCreated(savedInstanceState);
        p261ig.N1vNRFSd n1vNRFSdUTIfLNK0 = OauthModule.uTIfLNK0();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        n1vNRFSdUTIfLNK0.sendOpenScreenWithDeviceInfo("/forgot_password_set_new", "oauth", contextRequireContext);
        Bundle extras = requireActivity().getIntent().getExtras();
        String string = extras != null ? extras.getString(p497q7.SFMiYa.OAUTH_EXTRA_PREVIOUS_SCREEN_NAME, "") : null;
        sxFvHXY("forgot_password_set_new_loaded", CollectionsKt.arrayListOf(string != null ? string : ""));
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setSoftInputMode(16);
        }
        initViews();
        oBgel();
        setListeners();
    }

    public final void onApiSuccess(IJRPaytmDataModel model) {
        if (model instanceof p475pg.AliKj1I) {
            p475pg.AliKj1I aliKj1I = (p475pg.AliKj1I) model;
            if (!Intrinsics.areEqual(aliKj1I.getResponseCode(), WebLogin.RESPONSE_CODE_SUCCESS)) {
                p497q7.Lx1jI.iu8f9oI(requireContext(), getString(p261ig.NUIvmoc.oauth_error), aliKj1I.getMessage());
            } else {
                xdu68();
                p497q7.Lx1jI.bxY7oY(OauthModule.uTIfLNK0().getApplicationContext(), this.mobileNo);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        CheckBox checkBox;
        AppCompatEditText appCompatEditText;
        Editable text = null;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i10 = p261ig.VI3TfJlk.btnSave;
        if (numValueOf != null && numValueOf.intValue() == i10) {
            if (nZA6mbkU()) {
                eYV4OT(this, "set_new_password_save_clicked", null, 2, null);
                p385mg.VI3TfJlk vI3TfJlk = this.binding;
                if (vI3TfJlk != null && (appCompatEditText = vI3TfJlk.zYD7SXW6) != null) {
                    text = appCompatEditText.getText();
                }
                zQo6G(StringsKt.trim((CharSequence) String.valueOf(text)).toString());
                return;
            }
            return;
        }
        int i11 = p261ig.VI3TfJlk.checkboxLogOutAllDevices;
        if (numValueOf != null && numValueOf.intValue() == i11) {
            boolean z10 = !this.isLogOutAllDevices;
            this.isLogOutAllDevices = z10;
            p385mg.VI3TfJlk vI3TfJlk2 = this.binding;
            if (vI3TfJlk2 == null || (checkBox = vI3TfJlk2.gmzPK) == null) {
                return;
            }
            checkBox.setChecked(z10);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        p385mg.VI3TfJlk vI3TfJlkELbhX59K = p385mg.VI3TfJlk.eLbhX59K(inflater, container, false);
        this.binding = vI3TfJlkELbhX59K;
        if (vI3TfJlkELbhX59K != null) {
            return vI3TfJlkELbhX59K.getRoot();
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    public final void tGEOvI2() {
        TextInputLayout textInputLayout;
        TextInputLayout textInputLayout2;
        if (OauthModule.q1ORKN().dUI84() > 0) {
            p385mg.VI3TfJlk vI3TfJlk = this.binding;
            if (vI3TfJlk != null && (textInputLayout2 = vI3TfJlk.i2VlO) != null) {
                textInputLayout2.setPasswordVisibilityToggleDrawable(OauthModule.q1ORKN().dUI84());
            }
            p385mg.VI3TfJlk vI3TfJlk2 = this.binding;
            if (vI3TfJlk2 == null || (textInputLayout = vI3TfJlk2.zigsCJW) == null) {
                return;
            }
            textInputLayout.setPasswordVisibilityToggleDrawable(OauthModule.q1ORKN().dUI84());
        }
    }

    public final void xdu68() {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        builder.setCancelable(false);
        builder.setMessage(p261ig.NUIvmoc.msg_password_changed_from_profile);
        builder.setPositiveButton(p261ig.NUIvmoc.f3836ok, new LNd998w());
        builder.show();
    }

    public final ForgotPwdViewModel yhZm6() {
        return (ForgotPwdViewModel) this.viewModel.getValue();
    }

    public final void zQo6G(String password) {
        OAuthUtils.bsO5Vo(requireActivity());
        p385mg.VI3TfJlk vI3TfJlk = this.binding;
        OAuthUtils.wZvYQ(vI3TfJlk != null ? vI3TfJlk.dNE3s : null);
        yhZm6().pRC4y(this.stateToken, password, this.isLogOutAllDevices);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements TextWatcher {
        public RFQ3AA8() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            PasswordStrengthLayout passwordStrengthLayout;
            p385mg.VI3TfJlk vI3TfJlk = SetNewPasswordFragment.this.binding;
            if (vI3TfJlk == null || (passwordStrengthLayout = vI3TfJlk.fdmP9GD) == null) {
                return;
            }
            passwordStrengthLayout.zPJpxWz(String.valueOf(editable));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
