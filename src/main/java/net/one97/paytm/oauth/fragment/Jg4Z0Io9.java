package net.one97.paytm.oauth.fragment;

import android.R;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.UvR31Td;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.activity.OauthWebViewActivity;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u0000  2\u00020\u00012\u00020\u0002:\u0001!B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0019\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0012\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0004R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lnet/one97/paytm/oauth/fragment/Jg4Z0Io9;", "Lnet/one97/paytm/oauth/fragment/BaseBottomSheetDialogFragment;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "", "initView", "setListeners", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Lmg/JQAVH;", "njNibPNp", "Lmg/JQAVH;", "binding", "", "vo5p9AUA", "Z", "isErrorCase", "gmzPK", "MY3jR", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Jg4Z0Io9 extends BaseBottomSheetDialogFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int zYD7SXW6 = 8;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public p385mg.JQAVH binding;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public boolean isErrorCase;

    /* JADX INFO: renamed from: net.one97.paytm.oauth.fragment.Jg4Z0Io9$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void zDWsfFRp(Companion companion, FragmentManager fragmentManager, boolean z10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            companion.eLbhX59K(fragmentManager, z10);
        }

        public final void aXYSYCVY(FragmentManager fragmentManager) {
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            zDWsfFRp(this, fragmentManager, false, 2, null);
        }

        public final void eLbhX59K(FragmentManager fragmentManager, boolean z10) {
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            Bundle bundle = new Bundle();
            bundle.putBoolean("is_error_case", z10);
            Jg4Z0Io9 jg4Z0Io9EszJ2B0a = eszJ2B0a(bundle);
            UvR31Td uvR31TdRtsRj = fragmentManager.rtsRj();
            Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
            uvR31TdRtsRj.ivfTYNl(jg4Z0Io9EszJ2B0a, Jg4Z0Io9.class.getName());
            uvR31TdRtsRj.qLLw0g();
        }

        public final Jg4Z0Io9 eszJ2B0a(Bundle bundle) {
            Jg4Z0Io9 jg4Z0Io9 = new Jg4Z0Io9();
            jg4Z0Io9.setArguments(bundle);
            return jg4Z0Io9;
        }

        public Companion() {
        }
    }

    public static final void dxmdhl6(FragmentManager fragmentManager) {
        INSTANCE.aXYSYCVY(fragmentManager);
    }

    private final void initView() {
        p385mg.JQAVH jqavh;
        AppCompatImageView appCompatImageView;
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        AppCompatTextView appCompatTextView3;
        Bundle arguments = getArguments();
        boolean z10 = arguments != null ? arguments.getBoolean("is_error_case") : false;
        this.isErrorCase = z10;
        if (z10) {
            p385mg.JQAVH jqavh2 = this.binding;
            if (jqavh2 != null && (appCompatTextView3 = jqavh2.gmzPK) != null) {
                appCompatTextView3.setText(getString(p261ig.NUIvmoc.txt_learn_more));
            }
            p385mg.JQAVH jqavh3 = this.binding;
            if (jqavh3 != null && (appCompatTextView2 = jqavh3.sRtu3PUY) != null) {
                appCompatTextView2.setText(getString(p261ig.NUIvmoc.txt_server_issue_description));
            }
            p385mg.JQAVH jqavh4 = this.binding;
            if (jqavh4 != null && (appCompatTextView = jqavh4.xnFvJEz) != null) {
                appCompatTextView.setText(getString(p261ig.NUIvmoc.txt_server_err_what_to_do_desc));
            }
        }
        if (!p261ig.LNd998w.bsO5Vo().eImdmIyv().booleanValue() || (jqavh = this.binding) == null || (appCompatImageView = jqavh.pz7TsV) == null) {
            return;
        }
        appCompatImageView.setVisibility(8);
    }

    public static final void oXxpXY(FragmentManager fragmentManager, boolean z10) {
        INSTANCE.eLbhX59K(fragmentManager, z10);
    }

    private final void setListeners() {
        AppCompatTextView appCompatTextView;
        AppCompatImageView appCompatImageView;
        p385mg.JQAVH jqavh = this.binding;
        if (jqavh != null && (appCompatImageView = jqavh.pz7TsV) != null) {
            appCompatImageView.setOnClickListener(this);
        }
        p385mg.JQAVH jqavh2 = this.binding;
        if (jqavh2 == null || (appCompatTextView = jqavh2.gmzPK) == null) {
            return;
        }
        appCompatTextView.setOnClickListener(this);
    }

    public static final void wPmIc(DialogInterface dialogInterface) {
        View viewFindViewById;
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogInterface;
        Window window = bottomSheetDialog.getWindow();
        if (window != null && (viewFindViewById = window.findViewById(g13xi.W7Cnq5.design_bottom_sheet)) != null) {
            viewFindViewById.setBackgroundResource(R.color.transparent);
        }
        View viewFindViewById2 = bottomSheetDialog.findViewById(g13xi.W7Cnq5.design_bottom_sheet);
        if (viewFindViewById2 != null) {
            BottomSheetBehavior.from(viewFindViewById2).setState(3);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        Integer numValueOf = v10 != null ? Integer.valueOf(v10.getId()) : null;
        int i10 = p261ig.VI3TfJlk.btLearnMore;
        if (numValueOf == null || numValueOf.intValue() != i10) {
            int i11 = p261ig.VI3TfJlk.ivCross;
            if (numValueOf != null && numValueOf.intValue() == i11) {
                dismissAllowingStateLoss();
                return;
            }
            return;
        }
        if (isAdded()) {
            Intent intent = new Intent(getContext(), (Class<?>) OauthWebViewActivity.class);
            intent.putExtra("webview_url", "https://paytm.com/blog/engineering/blocking-app-access-for-rooted-or-jailbroken-devices-to-safeguard-users/");
            intent.putExtra("webview_title", getResources().getString(p261ig.NUIvmoc.txt_learn_more));
            startActivity(intent);
            if (p261ig.LNd998w.bsO5Vo().mK94T().booleanValue()) {
                p261ig.N1vNRFSd n1vNRFSdUTIfLNK0 = OauthModule.uTIfLNK0();
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                n1vNRFSdUTIfLNK0.onLogout(fragmentActivityRequireActivity, false, null);
            }
        }
        if (p261ig.LNd998w.bsO5Vo().eImdmIyv().booleanValue()) {
            return;
        }
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        setCancelable(false);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: net.one97.paytm.oauth.fragment.JmXmcSi
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    Jg4Z0Io9.wPmIc(dialogInterface);
                }
            });
        }
        p385mg.JQAVH jqavhELbhX59K = p385mg.JQAVH.eLbhX59K(inflater, container, false);
        this.binding = jqavhELbhX59K;
        if (jqavhELbhX59K != null) {
            return jqavhELbhX59K.getRoot();
        }
        return null;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initView();
        setListeners();
        ArrayList arrayList = new ArrayList();
        arrayList.add("");
        String str = this.isErrorCase ? "4XX_5XX" : "device_integrity_check_fail";
        String str2 = "isDialogMandatory: " + p261ig.LNd998w.bsO5Vo().eImdmIyv();
        String str3 = "isLogoutOnLearnMore: " + p261ig.LNd998w.bsO5Vo().mK94T();
        arrayList.add(str);
        arrayList.add(str2);
        arrayList.add(str3);
        OauthModule.uTIfLNK0().sendGAMultipleLabelEvent(requireContext(), "login", "device_integrity_dialog_shown", arrayList, null, null, "oauth", null);
        OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("play_integrity_flow", "", str2 + " " + str3, str, "device_integrity_dialog_shown", 200, "oauth"));
    }
}
