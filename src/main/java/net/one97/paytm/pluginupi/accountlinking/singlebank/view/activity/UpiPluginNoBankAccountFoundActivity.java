package net.one97.paytm.pluginupi.accountlinking.singlebank.view.activity;

import Uj.N1vNRFSd;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.D4KLUvX;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.PNhZ1c;
import androidx.lifecycle.RNKsLmd;
import androidx.recyclerview.widget.GridLayoutManager;
import com.paytm.utility.imagelib.VVpVRy;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.UpiPluginNoBankAccountViewModel;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import p363lp.GU39Hcg;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 (2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001=B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0016\u0010\u0005J\u001f\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u0005J\u000f\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\u0005J\u0019\u0010!\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010\u0005J\u000f\u0010$\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010\u0005J7\u0010(\u001a\u0012\u0012\u0004\u0012\u00020\u00190%j\b\u0012\u0004\u0012\u00020\u0019`&2\u0016\u0010'\u001a\u0012\u0012\u0004\u0012\u00020\u00190%j\b\u0012\u0004\u0012\u00020\u0019`&H\u0002¢\u0006\u0004\b(\u0010)J\u001d\u0010+\u001a\u00020\u00062\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00190*H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b/\u0010\rR\u0016\u00102\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u001b\u00106\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u00104\u001a\u0004\b0\u00105R\u0016\u00109\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\b\u00108R\u0018\u0010<\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006>"}, d2 = {"Lnet/one97/paytm/pluginupi/accountlinking/singlebank/view/activity/UpiPluginNoBankAccountFoundActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "Ltj/LNd998w$MY3jR;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "", "setListeners", "gmzPK", "", "responseCode", "", "sRtu3PUY", "(Ljava/lang/String;)Z", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "", "position", "Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$MY3jR;", "bankProvider", "zJbzlQN", "(ILnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$MY3jR;)V", "cOkM2", "rjEcYLh", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "fdmP9GD", "i2VlO", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "list", "xINpNt2d", "(Ljava/util/ArrayList;)Ljava/util/ArrayList;", "", "xnFvJEz", "(Ljava/util/List;)V", "vo5p9AUA", "(Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$MY3jR;)V", "ytgMq", "njNibPNp", "Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$MY3jR;", "provider", "Lnet/one97/paytm/pluginupi/accountlinking/singlebank/viewmodel/UpiPluginNoBankAccountViewModel;", "Lkotlin/Lazy;", "()Lnet/one97/paytm/pluginupi/accountlinking/singlebank/viewmodel/UpiPluginNoBankAccountViewModel;", "viewModel", "Lmp/AAnYcst;", "Lmp/AAnYcst;", "viewBinding", "zYD7SXW6", "Ljava/lang/String;", "errorCode", "MY3jR", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiPluginNoBankAccountFoundActivity extends PaytmActivity implements tj.LNd998w.MY3jR, View.OnClickListener {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public p394mp.AAnYcst viewBinding;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR provider;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Lazy viewModel = new D4KLUvX(Reflection.getOrCreateKotlinClass(UpiPluginNoBankAccountViewModel.class), new RFQ3AA8(this), new Function0() { // from class: net.one97.paytm.pluginupi.accountlinking.singlebank.view.activity.RFQ3AA8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UpiPluginNoBankAccountFoundActivity.qLTwSRg(this.njNibPNp);
        }
    }, new LNd998w(null, this));

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String errorCode = "";
    public static final int fdmP9GD = 8;
    public static final String vskcqLTQ = "NoBankAccountFoundActivity";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RNKsLmd {
        public AAnYcst() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List t10) {
            Intrinsics.checkNotNullParameter(t10, "t");
            UpiPluginNoBankAccountFoundActivity upiPluginNoBankAccountFoundActivity = UpiPluginNoBankAccountFoundActivity.this;
            ArrayList arrayListXINpNt2d = upiPluginNoBankAccountFoundActivity.xINpNt2d((ArrayList) t10);
            if (arrayListXINpNt2d.size() > 0) {
                upiPluginNoBankAccountFoundActivity.xnFvJEz(arrayListXINpNt2d);
                p394mp.AAnYcst aAnYcst = upiPluginNoBankAccountFoundActivity.viewBinding;
                if (aAnYcst == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    aAnYcst = null;
                }
                TextView textView = aAnYcst.dNE3s;
                if (textView != null) {
                    textView.setVisibility(0);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function0 {
        final /* synthetic */ Function0 $extrasProducer;
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(Function0 function0, ComponentActivity componentActivity) {
            super(0);
            this.$extrasProducer = function0;
            this.$this_viewModels = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final giothpj5.MY3jR invoke() {
            giothpj5.MY3jR mY3jR;
            Function0 function0 = this.$extrasProducer;
            return (function0 == null || (mY3jR = (giothpj5.MY3jR) function0.invoke()) == null) ? this.$this_viewModels.getDefaultViewModelCreationExtras() : mY3jR;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function0 {
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(ComponentActivity componentActivity) {
            super(0);
            this.$this_viewModels = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final PNhZ1c invoke() {
            return this.$this_viewModels.getViewModelStore();
        }
    }

    private final void gmzPK() {
        Fragment fragmentIQPti = getSupportFragmentManager().iQPti("NewRegisterationBottomSheetFragment");
        if (fragmentIQPti != null && fragmentIQPti.isAdded() && (fragmentIQPti instanceof N1vNRFSd)) {
            O0DWnU.eszJ2B0a("UPI", "NewRegisterationBottomSheetFragment:: dialog exist, dismiss it.");
            ((N1vNRFSd) fragmentIQPti).dismissAllowingStateLoss();
            fragmentIQPti = null;
        }
        if (fragmentIQPti == null) {
            N1vNRFSd.INSTANCE.eszJ2B0a().showNow(getSupportFragmentManager(), "NewRegisterationBottomSheetFragment");
        }
        Qq2TyU2J.aXYSYCVY(this, "mt_onb_new_v2_onb", "bank_linking_single_failed_cta_clicked", "donot_have_account_clicked", this.errorCode, "", "/bank_linking_failure_screen_single_bank", "TPAP_UPI");
    }

    public static final KpPYc30.RFQ3AA8 qLTwSRg(UpiPluginNoBankAccountFoundActivity upiPluginNoBankAccountFoundActivity) {
        Ak.MY3jR mY3jREszJ2B0a = Ak.MY3jR.eLbhX59K.eszJ2B0a(upiPluginNoBankAccountFoundActivity);
        net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSdELbhX59K = net.one97.paytm.pluginupi.common.repository.N1vNRFSd.MY3jR.eLbhX59K(net.one97.paytm.pluginupi.common.repository.N1vNRFSd.q1ORKN, upiPluginNoBankAccountFoundActivity, null, 2, null);
        Application application = upiPluginNoBankAccountFoundActivity.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        return new p659vj.AAnYcst(mY3jREszJ2B0a, n1vNRFSdELbhX59K, application);
    }

    private final boolean sRtu3PUY(String responseCode) {
        List listCC1u7 = UpiGTMLoader.pv6OM().cC1u7();
        return listCC1u7.isEmpty() || !listCC1u7.contains(responseCode);
    }

    private final void setListeners() {
        p394mp.AAnYcst aAnYcst = this.viewBinding;
        p394mp.AAnYcst aAnYcst2 = null;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            aAnYcst = null;
        }
        aAnYcst.cOkM2.setOnClickListener(this);
        p394mp.AAnYcst aAnYcst3 = this.viewBinding;
        if (aAnYcst3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            aAnYcst3 = null;
        }
        aAnYcst3.bBHqyf.setOnClickListener(this);
        p394mp.AAnYcst aAnYcst4 = this.viewBinding;
        if (aAnYcst4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            aAnYcst4 = null;
        }
        aAnYcst4.zYD7SXW6.setOnClickListener(this);
        p394mp.AAnYcst aAnYcst5 = this.viewBinding;
        if (aAnYcst5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            aAnYcst5 = null;
        }
        aAnYcst5.gmzPK.getRoot().setOnClickListener(this);
        p394mp.AAnYcst aAnYcst6 = this.viewBinding;
        if (aAnYcst6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            aAnYcst2 = aAnYcst6;
        }
        aAnYcst2.zigsCJW.getRoot().setOnClickListener(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
        if (mY3jR.osx7Pl0E() == null) {
            super.attachBaseContext(newBase);
            return;
        }
        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = mY3jR.osx7Pl0E();
        ContextWrapper contextWrapperIvfTYNl = rfq3aa8Osx7Pl0E != null ? rfq3aa8Osx7Pl0E.ivfTYNl(newBase) : null;
        if (contextWrapperIvfTYNl != null) {
            super.attachBaseContext(contextWrapperIvfTYNl);
        } else {
            super.attachBaseContext(newBase);
        }
    }

    @Override // tj.LNd998w.MY3jR
    public void cOkM2() {
        setResult(1111);
        finish();
    }

    public final void fdmP9GD() {
        p394mp.AAnYcst aAnYcst = this.viewBinding;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            aAnYcst = null;
        }
        TextView textView = aAnYcst.gmzPK.vo5p9AUA;
        int i10 = GU39Hcg.upi_account_change_bottom_bar_text;
        Gyx10a gyx10a = Gyx10a.eszJ2B0a;
        textView.setText(getString(i10, gyx10a.eImdmIyv(this)));
        String stringExtra = getIntent().getStringExtra("EXTRA_ERROR_MESSAGE");
        boolean booleanExtra = getIntent().getBooleanExtra("upi_plugin_extra_is_User_Restricted_For_OB", false);
        boolean booleanExtra2 = getIntent().hasExtra("AUTO_BANK_LINKING") ? getIntent().getBooleanExtra("AUTO_BANK_LINKING", false) : false;
        if (booleanExtra) {
            p394mp.AAnYcst aAnYcst2 = this.viewBinding;
            if (aAnYcst2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                aAnYcst2 = null;
            }
            aAnYcst2.bBHqyf.setText(getString(GU39Hcg.upi_link_error_without_consent_primary_btn));
            p394mp.AAnYcst aAnYcst3 = this.viewBinding;
            if (aAnYcst3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                aAnYcst3 = null;
            }
            aAnYcst3.cOkM2.setVisibility(8);
            p394mp.AAnYcst aAnYcst4 = this.viewBinding;
            if (aAnYcst4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                aAnYcst4 = null;
            }
            aAnYcst4.vskcqLTQ.setVisibility(0);
            p394mp.AAnYcst aAnYcst5 = this.viewBinding;
            if (aAnYcst5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                aAnYcst5 = null;
            }
            aAnYcst5.fdmP9GD.setText(getString(GU39Hcg.upi_plugin_restricted_user_error_msg_primary));
            p394mp.AAnYcst aAnYcst6 = this.viewBinding;
            if (aAnYcst6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                aAnYcst6 = null;
            }
            aAnYcst6.vskcqLTQ.setText(getString(GU39Hcg.upi_plugin_restricted_user_error_msg_secondary));
        } else {
            if (booleanExtra2) {
                p394mp.AAnYcst aAnYcst7 = this.viewBinding;
                if (aAnYcst7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    aAnYcst7 = null;
                }
                aAnYcst7.bBHqyf.setText(getString(GU39Hcg.upi_link_error_without_consent_primary_btn));
                p394mp.AAnYcst aAnYcst8 = this.viewBinding;
                if (aAnYcst8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    aAnYcst8 = null;
                }
                aAnYcst8.cOkM2.setText(getString(GU39Hcg.upi_try_again_now));
                p394mp.AAnYcst aAnYcst9 = this.viewBinding;
                if (aAnYcst9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    aAnYcst9 = null;
                }
                aAnYcst9.vskcqLTQ.setVisibility(0);
                p394mp.AAnYcst aAnYcst10 = this.viewBinding;
                if (aAnYcst10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    aAnYcst10 = null;
                }
                AppCompatTextView appCompatTextView = aAnYcst10.vskcqLTQ;
                int i11 = GU39Hcg.upi_bank_auto_linking_message_without_consent;
                net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR = this.provider;
                if (c1889MY3jR == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("provider");
                    c1889MY3jR = null;
                }
                appCompatTextView.setText(getString(i11, c1889MY3jR.accountProvider));
            } else {
                p394mp.AAnYcst aAnYcst11 = this.viewBinding;
                if (aAnYcst11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    aAnYcst11 = null;
                }
                aAnYcst11.bBHqyf.setText(getString(GU39Hcg.upi_i_will_link_my_bank_later));
                p394mp.AAnYcst aAnYcst12 = this.viewBinding;
                if (aAnYcst12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    aAnYcst12 = null;
                }
                aAnYcst12.cOkM2.setText(getString(GU39Hcg.retry));
                p394mp.AAnYcst aAnYcst13 = this.viewBinding;
                if (aAnYcst13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    aAnYcst13 = null;
                }
                aAnYcst13.vskcqLTQ.setVisibility(8);
            }
            if (!TextUtils.isEmpty(getIntent().getStringExtra("EXTRA_ERROR_CODE"))) {
                this.errorCode = getIntent().getStringExtra("EXTRA_ERROR_CODE");
            }
            String str = this.errorCode;
            if (str != null) {
                p394mp.AAnYcst aAnYcst14 = this.viewBinding;
                if (aAnYcst14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    aAnYcst14 = null;
                }
                aAnYcst14.zigsCJW.getRoot().setVisibility(ytgMq(str) ? 0 : 8);
                p394mp.AAnYcst aAnYcst15 = this.viewBinding;
                if (aAnYcst15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    aAnYcst15 = null;
                }
                aAnYcst15.gmzPK.getRoot().setVisibility(sRtu3PUY(str) ? 0 : 8);
            }
            if (stringExtra == null || stringExtra.length() == 0) {
                p394mp.AAnYcst aAnYcst16 = this.viewBinding;
                if (aAnYcst16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    aAnYcst16 = null;
                }
                AppCompatTextView appCompatTextView2 = aAnYcst16.fdmP9GD;
                int i12 = GU39Hcg.we_could_not_find_any_account;
                net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR2 = this.provider;
                if (c1889MY3jR2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("provider");
                    c1889MY3jR2 = null;
                }
                appCompatTextView2.setText(getString(i12, c1889MY3jR2.accountProvider, gyx10a.eImdmIyv(this)));
            } else {
                p394mp.AAnYcst aAnYcst17 = this.viewBinding;
                if (aAnYcst17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    aAnYcst17 = null;
                }
                aAnYcst17.fdmP9GD.setText(stringExtra);
            }
        }
        VVpVRy.MY3jR.C1237MY3jR c1237MY3jRBJd1xA = VVpVRy.dhljW.eszJ2B0a(this).bJd1xA("TPAP_UPI", "/bank_account_not_found");
        net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR3 = this.provider;
        if (c1889MY3jR3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("provider");
            c1889MY3jR3 = null;
        }
        VVpVRy.MY3jR.C1237MY3jR c1237MY3jRAB0u11 = VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jRBJd1xA, c1889MY3jR3.bankLogoUrl, null, 2, null).aB0u11(Integer.valueOf(p363lp.LNd998w.ic_bank_saving_account));
        p394mp.AAnYcst aAnYcst18 = this.viewBinding;
        if (aAnYcst18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            aAnYcst18 = null;
        }
        VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRAB0u11, aAnYcst18.xINpNt2d.gmzPK, null, 2, null);
    }

    public final void i2VlO() {
        njNibPNp().q621agW();
        njNibPNp().wsnPLH().observe(this, new AAnYcst());
    }

    public final UpiPluginNoBankAccountViewModel njNibPNp() {
        return (UpiPluginNoBankAccountViewModel) this.viewModel.getValue();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        p394mp.AAnYcst aAnYcst = null;
        p394mp.AAnYcst aAnYcst2 = null;
        net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR = null;
        Integer numValueOf = v10 != null ? Integer.valueOf(v10.getId()) : null;
        p394mp.AAnYcst aAnYcst3 = this.viewBinding;
        if (aAnYcst3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            aAnYcst3 = null;
        }
        int id2 = aAnYcst3.zYD7SXW6.getId();
        if (numValueOf == null || numValueOf.intValue() != id2) {
            p394mp.AAnYcst aAnYcst4 = this.viewBinding;
            if (aAnYcst4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                aAnYcst4 = null;
            }
            int id3 = aAnYcst4.bBHqyf.getId();
            if (numValueOf == null || numValueOf.intValue() != id3) {
                p394mp.AAnYcst aAnYcst5 = this.viewBinding;
                if (aAnYcst5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    aAnYcst5 = null;
                }
                int id4 = aAnYcst5.gmzPK.getRoot().getId();
                if (numValueOf != null && numValueOf.intValue() == id4) {
                    gmzPK();
                    return;
                }
                p394mp.AAnYcst aAnYcst6 = this.viewBinding;
                if (aAnYcst6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    aAnYcst6 = null;
                }
                int id5 = aAnYcst6.cOkM2.getId();
                if (numValueOf != null && numValueOf.intValue() == id5) {
                    net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR2 = this.provider;
                    if (c1889MY3jR2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("provider");
                    } else {
                        c1889MY3jR = c1889MY3jR2;
                    }
                    vo5p9AUA(c1889MY3jR);
                    Qq2TyU2J.aXYSYCVY(this, "mt_onb_new_v2_onb", "bank_linking_single_failed_cta_clicked", "retry_clicked", this.errorCode, "", "/bank_linking_failure_screen_single_bank", "TPAP_UPI");
                    return;
                }
                p394mp.AAnYcst aAnYcst7 = this.viewBinding;
                if (aAnYcst7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                } else {
                    aAnYcst = aAnYcst7;
                }
                int id6 = aAnYcst.zigsCJW.getRoot().getId();
                if (numValueOf != null && numValueOf.intValue() == id6) {
                    String strEeLOeo0r = UpiGTMLoader.pv6OM().eeLOeo0r();
                    O0DWnU.eszJ2B0a("UPI_Deeplink_Opened", strEeLOeo0r);
                    net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().egsKh(this, strEeLOeo0r);
                    return;
                }
                return;
            }
        }
        int id7 = v10.getId();
        p394mp.AAnYcst aAnYcst8 = this.viewBinding;
        if (aAnYcst8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            aAnYcst2 = aAnYcst8;
        }
        if (id7 == aAnYcst2.bBHqyf.getId()) {
            Qq2TyU2J.aXYSYCVY(this, "mt_onb_new_v2_onb", "bank_linking_single_failed_cta_clicked", "link_later_clicked", this.errorCode, "", "/bank_linking_failure_screen_single_bank", "TPAP_UPI");
            setResult(1113);
        }
        finish();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Boolean boolE13FQ6 = p497q7.LNd998w.e13FQ6();
        Intrinsics.checkNotNullExpressionValue(boolE13FQ6, "isUltraModeEnabled(...)");
        Uc.AAnYcst.zPJpxWz(this, boolE13FQ6.booleanValue(), true);
        net.one97.paytm.pluginupi.common.utils.VVpVRy.hOK23P5(this);
        super.onCreate(savedInstanceState);
        p394mp.AAnYcst aAnYcstELbhX59K = p394mp.AAnYcst.eLbhX59K(getLayoutInflater());
        this.viewBinding = aAnYcstELbhX59K;
        if (aAnYcstELbhX59K == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            aAnYcstELbhX59K = null;
        }
        setContentView(aAnYcstELbhX59K.getRoot());
        Intent intent = getIntent();
        Serializable serializableExtra = intent != null ? intent.getSerializableExtra("account_provider") : null;
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type net.one97.paytm.pluginupi.selectbank.data.models.AccountProviderBody.AccountProvider");
        this.provider = (net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) serializableExtra;
        Qq2TyU2J.aXYSYCVY(this, "mt_onb_new_v2_onb", "screen_open", "", "", "", "/bank_linking_failure_screen_single_bank", "TPAP_UPI");
        fdmP9GD();
        setListeners();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        i2VlO();
    }

    public final void vo5p9AUA(net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR bankProvider) {
        Intent intent = new Intent();
        intent.putExtra("account_provider", bankProvider);
        setResult(1112, intent);
        finish();
    }

    public final ArrayList xINpNt2d(ArrayList list) {
        Iterator it2 = list.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (it2.hasNext()) {
            net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR = (net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) it2.next();
            String iin = c1889MY3jR.getIin();
            net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR2 = this.provider;
            if (c1889MY3jR2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("provider");
                c1889MY3jR2 = null;
            }
            if (!Intrinsics.areEqual(iin, c1889MY3jR2.getIin())) {
                if (i10 >= 4) {
                    break;
                }
                arrayList.add(c1889MY3jR);
                i10++;
            }
        }
        net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR3 = new net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR();
        c1889MY3jR3.accountProvider = getString(GU39Hcg.upi_others);
        arrayList.add(c1889MY3jR3);
        return arrayList;
    }

    public final void xnFvJEz(List list) {
        p394mp.AAnYcst aAnYcst = this.viewBinding;
        p394mp.AAnYcst aAnYcst2 = null;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            aAnYcst = null;
        }
        aAnYcst.pz7TsV.setLayoutManager(new GridLayoutManager(this, 5));
        p394mp.AAnYcst aAnYcst3 = this.viewBinding;
        if (aAnYcst3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            aAnYcst2 = aAnYcst3;
        }
        aAnYcst2.pz7TsV.setAdapter(new p599tj.LNd998w(list, this));
    }

    public final boolean ytgMq(String responseCode) {
        List listIu8f9oI = UpiGTMLoader.pv6OM().iu8f9oI();
        return listIu8f9oI.isEmpty() || !listIu8f9oI.contains(responseCode);
    }

    @Override // tj.LNd998w.MY3jR
    public void zJbzlQN(int position, net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR bankProvider) {
        Intrinsics.checkNotNullParameter(bankProvider, "bankProvider");
        Qq2TyU2J.aXYSYCVY(this, "mt_onb_new_v2_onb", "bank_linking_single_failed_cta_clicked", Ac.RFQ3AA8.GTM_EVENT_ACTION_BANK_SELECTED, this.errorCode, "", "/bank_linking_failure_screen_single_bank", "TPAP_UPI");
        vo5p9AUA(bankProvider);
    }

    @Override // tj.LNd998w.MY3jR
    public void rjEcYLh() {
    }
}
