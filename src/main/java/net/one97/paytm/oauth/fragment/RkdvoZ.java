package net.one97.paytm.oauth.fragment;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.paytm.network.utils.CJRAppUtility;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.utils.OAuthUtils;
import net.one97.paytm.oauth.view.ProgressViewButton;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 12\u00020\u00012\u00020\u0002:\u00012B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J-\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0004J\u0017\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001f\u0010 J'\u0010!\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b!\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010&\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010#R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010,\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010)R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/¨\u00063"}, d2 = {"Lnet/one97/paytm/oauth/fragment/RkdvoZ;", "Lnet/one97/paytm/oauth/fragment/BaseBottomSheetDialogFragment;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "", "initView", "setListeners", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", SFConstants.VIEW, "onClick", "(Landroid/view/View;)V", "onStop", "onDestroyView", "wPmIc", "", "gaAction", "oBgel", "(Ljava/lang/String;)V", "screenName", "category", "zECWbFJ", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "oXxpXY", "njNibPNp", "Ljava/lang/String;", "flowTypeExtracted", "vo5p9AUA", "countryCode", "", "gmzPK", "Z", "isBot", "zYD7SXW6", "isButtonClicked", "Lmg/U080F;", "xINpNt2d", "Lmg/U080F;", "binding", "fdmP9GD", "MY3jR", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RkdvoZ extends BaseBottomSheetDialogFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int vskcqLTQ = 8;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public boolean isBot;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public String flowTypeExtracted;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String countryCode = "91";

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public p385mg.U080F binding;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public boolean isButtonClicked;

    /* JADX INFO: renamed from: net.one97.paytm.oauth.fragment.RkdvoZ$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RkdvoZ eszJ2B0a(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            RkdvoZ rkdvoZ = new RkdvoZ();
            rkdvoZ.setArguments(bundle);
            return rkdvoZ;
        }

        public Companion() {
        }
    }

    public static final void dxmdhl6(RkdvoZ rkdvoZ, DialogInterface dialogInterface, int i10) {
        rkdvoZ.wPmIc();
    }

    private final void initView() {
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        AppCompatTextView appCompatTextView3;
        AppCompatTextView appCompatTextView4;
        AppCompatTextView appCompatTextView5;
        AppCompatTextView appCompatTextView6;
        AppCompatTextView appCompatTextView7;
        AppCompatTextView appCompatTextView8;
        AppCompatTextView appCompatTextView9;
        AppCompatTextView appCompatTextView10;
        AppCompatTextView appCompatTextView11;
        AppCompatTextView appCompatTextView12;
        String str = this.flowTypeExtracted;
        net.one97.paytm.oauth.utils.VVpVRy vVpVRy = net.one97.paytm.oauth.utils.VVpVRy.ACCOUNT_CLAIM;
        if (Intrinsics.areEqual(str, vVpVRy.toString())) {
            p385mg.U080F u080f = this.binding;
            if (u080f != null && (appCompatTextView12 = u080f.xINpNt2d) != null) {
                appCompatTextView12.setText(getString(p261ig.NUIvmoc.header_claim_bottom_sheet));
            }
            p385mg.U080F u080f2 = this.binding;
            if (u080f2 != null && (appCompatTextView11 = u080f2.zYD7SXW6) != null) {
                appCompatTextView11.setText(getString(p261ig.NUIvmoc.content_claim_bottom_sheet));
            }
        } else if (Intrinsics.areEqual(str, vVpVRy.toString())) {
            p385mg.U080F u080f3 = this.binding;
            if (u080f3 != null && (appCompatTextView10 = u080f3.xINpNt2d) != null) {
                appCompatTextView10.setText(getString(p261ig.NUIvmoc.header_claim_bottom_sheet));
            }
            p385mg.U080F u080f4 = this.binding;
            if (u080f4 != null && (appCompatTextView9 = u080f4.zYD7SXW6) != null) {
                appCompatTextView9.setText(getString(p261ig.NUIvmoc.content_claim_bottom_sheet));
            }
        } else if (Intrinsics.areEqual(str, net.one97.paytm.oauth.utils.VVpVRy.UPDATE_PHONE_LOGGED_IN.toString())) {
            p385mg.U080F u080f5 = this.binding;
            if (u080f5 != null && (appCompatTextView8 = u080f5.xINpNt2d) != null) {
                appCompatTextView8.setText(getString(p261ig.NUIvmoc.header_update_phone_bottom_sheet));
            }
            p385mg.U080F u080f6 = this.binding;
            if (u080f6 != null && (appCompatTextView7 = u080f6.zYD7SXW6) != null) {
                appCompatTextView7.setText(getString(p261ig.NUIvmoc.content_update_phone_bottom_sheet));
            }
        } else if (Intrinsics.areEqual(str, net.one97.paytm.oauth.utils.VVpVRy.UPDATE_EMAIL.toString())) {
            p385mg.U080F u080f7 = this.binding;
            if (u080f7 != null && (appCompatTextView6 = u080f7.xINpNt2d) != null) {
                appCompatTextView6.setText(getString(p261ig.NUIvmoc.header_add_email_bottom_sheet));
            }
            p385mg.U080F u080f8 = this.binding;
            if (u080f8 != null && (appCompatTextView5 = u080f8.zYD7SXW6) != null) {
                appCompatTextView5.setText(getString(p261ig.NUIvmoc.content_add_email_bottom_sheet));
            }
        } else if (Intrinsics.areEqual(str, net.one97.paytm.oauth.utils.VVpVRy.ACCOUNT_UNBLOCK.toString())) {
            p385mg.U080F u080f9 = this.binding;
            if (u080f9 != null && (appCompatTextView4 = u080f9.xINpNt2d) != null) {
                appCompatTextView4.setText(getString(p261ig.NUIvmoc.header_account_unblock_bottom_sheet));
            }
            p385mg.U080F u080f10 = this.binding;
            if (u080f10 != null && (appCompatTextView3 = u080f10.zYD7SXW6) != null) {
                appCompatTextView3.setText(getString(p261ig.NUIvmoc.content_account_unblock_bottom_sheet));
            }
        } else if (Intrinsics.areEqual(str, net.one97.paytm.oauth.utils.VVpVRy.ACCOUNT_BLOCK_LOGGED_IN.toString())) {
            p385mg.U080F u080f11 = this.binding;
            if (u080f11 != null && (appCompatTextView2 = u080f11.xINpNt2d) != null) {
                appCompatTextView2.setText(getString(p261ig.NUIvmoc.header_account_block_bottom_sheet));
            }
            p385mg.U080F u080f12 = this.binding;
            if (u080f12 != null && (appCompatTextView = u080f12.zYD7SXW6) != null) {
                appCompatTextView.setText(getString(p261ig.NUIvmoc.content_account_block_bottom_sheet));
            }
        }
        if (Intrinsics.areEqual(this.flowTypeExtracted, net.one97.paytm.oauth.utils.VVpVRy.UPDATE_PHONE_LOGGED_IN.toString())) {
            oBgel("update_phone_disabled_loaded");
        } else {
            oBgel("popup_loaded");
        }
    }

    private final void setListeners() {
        AppCompatImageView appCompatImageView;
        ProgressViewButton progressViewButton;
        p385mg.U080F u080f = this.binding;
        if (u080f != null && (progressViewButton = u080f.vo5p9AUA) != null) {
            progressViewButton.setOnClickListener(this);
        }
        p385mg.U080F u080f2 = this.binding;
        if (u080f2 == null || (appCompatImageView = u080f2.gmzPK) == null) {
            return;
        }
        appCompatImageView.setOnClickListener(this);
    }

    public final void oBgel(String gaAction) {
        String str;
        String str2;
        String str3 = this.flowTypeExtracted;
        if (Intrinsics.areEqual(str3, net.one97.paytm.oauth.utils.VVpVRy.UPDATE_PHONE_LOGGED_IN.toString())) {
            str2 = "phone_update_login";
            str = "/update_phone_disabled";
        } else if (Intrinsics.areEqual(str3, net.one97.paytm.oauth.utils.VVpVRy.UPDATE_EMAIL.toString())) {
            str = "/update_email_disabled";
            str2 = "add_email";
        } else if (Intrinsics.areEqual(str3, net.one97.paytm.oauth.utils.VVpVRy.ACCOUNT_BLOCK_LOGGED_IN.toString())) {
            str = "/account_block_disabled";
            str2 = "diy_block_login";
        } else if (Intrinsics.areEqual(str3, net.one97.paytm.oauth.utils.VVpVRy.ACCOUNT_CLAIM.toString())) {
            str = "/claim_disabled_popup";
            str2 = "claim";
        } else {
            str = "";
            str2 = "";
        }
        if (Intrinsics.areEqual(str, "/update_phone_disabled")) {
            zECWbFJ(str, str2, gaAction);
        } else {
            oXxpXY(str, str2, gaAction);
        }
    }

    public final void oXxpXY(String screenName, String category, String gaAction) {
        String strWsnPLH = p497q7.Lx1jI.wsnPLH(OauthModule.uTIfLNK0().getApplicationContext());
        if (strWsnPLH == null) {
            strWsnPLH = String.valueOf(this.countryCode);
        }
        BaseBottomSheetDialogFragment.sendGAEvent$default(this, screenName, category, gaAction, CollectionsKt.arrayListOf("", "", "", "", "", "", strWsnPLH), null, 16, null);
    }

    @Override // net.one97.paytm.oauth.fragment.BaseBottomSheetDialogFragment, androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        String string;
        super.onActivityCreated(savedInstanceState);
        Bundle arguments = getArguments();
        this.flowTypeExtracted = arguments != null ? arguments.getString("diy_flow_type") : null;
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string = arguments2.getString("country_isd_code")) == null) {
            string = "91";
        }
        this.countryCode = string;
        Bundle arguments3 = getArguments();
        this.isBot = arguments3 != null ? arguments3.getBoolean("isBotFlow", false) : false;
        initView();
        setListeners();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.isButtonClicked = true;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i10 = p261ig.VI3TfJlk.btnForward;
        if (numValueOf != null && numValueOf.intValue() == i10) {
            if (Intrinsics.areEqual(this.flowTypeExtracted, net.one97.paytm.oauth.utils.VVpVRy.UPDATE_PHONE_LOGGED_IN.toString())) {
                oBgel("update_phone_disabled_support_clicked");
            } else {
                oBgel("cst_clicked");
            }
            wPmIc();
            return;
        }
        int i11 = p261ig.VI3TfJlk.imgCross_diy;
        if (numValueOf != null && numValueOf.intValue() == i11) {
            if (Intrinsics.areEqual(this.flowTypeExtracted, net.one97.paytm.oauth.utils.VVpVRy.UPDATE_PHONE_LOGGED_IN.toString())) {
                oBgel("update_phone_disabled_cancel_clicked");
            } else {
                oBgel("popup_closed");
            }
            dismissAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        p385mg.U080F u080fELbhX59K = p385mg.U080F.eLbhX59K(inflater, container, false);
        this.binding = u080fELbhX59K;
        if (u080fELbhX59K != null) {
            return u080fELbhX59K.getRoot();
        }
        return null;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        if (this.isButtonClicked || !Intrinsics.areEqual(this.flowTypeExtracted, net.one97.paytm.oauth.utils.VVpVRy.UPDATE_PHONE_LOGGED_IN.toString())) {
            return;
        }
        oBgel("update_phone_disabled_discarded");
    }

    public final void wPmIc() {
        if (CJRAppUtility.isNetworkAvailable(getContext())) {
            Context context = getContext();
            if (context != null) {
                OauthModule.uTIfLNK0().invokeCustomFlow(context, OAuthUtils.mTWLV("LOGIN_SIGNUP", "paytmmp://cst_flow?featuretype=vertical_detail&verticalId=15"));
                return;
            }
            return;
        }
        String string = getString(p261ig.NUIvmoc.no_connection);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(p261ig.NUIvmoc.no_internet);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        OAuthUtils.yiLiUsMh(getContext(), string, string2, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.oauth.fragment.LksRT6
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                RkdvoZ.dxmdhl6(this.njNibPNp, dialogInterface, i10);
            }
        });
    }

    public final void zECWbFJ(String screenName, String category, String gaAction) {
        String str = this.isBot ? "bot" : "profile";
        String strRxiMtKDl = p497q7.Lx1jI.rxiMtKDl(getActivity());
        Intrinsics.checkNotNullExpressionValue(strRxiMtKDl, "getMinKYCState(...)");
        BaseBottomSheetDialogFragment.sendGAEvent$default(this, screenName, category, gaAction, CollectionsKt.arrayListOf(StringsKt.equals(gaAction, "update_phone_disabled_loaded", false) ? str : "", "", "", "", str, StringsKt.contains$default((CharSequence) strRxiMtKDl, (CharSequence) CJRWalletConstants.PAYTM_PRIME_WALLET, false, 2, (Object) null) ? "FullKYC" : "not_FullKYC"), null, 16, null);
    }
}
