package net.one97.paytm.oauth.fragment;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.oauth.OauthModule;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 #2\u00020\u00012\u00020\u0002:\u0001$B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J1\u0010\r\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0018\b\u0002\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\b0\nj\b\u0012\u0004\u0012\u00020\b`\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001e\u0010\u0004R\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006%"}, d2 = {"Lnet/one97/paytm/oauth/fragment/RNKsLmd;", "Lsd/W7Cnq5;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "", "initViews", "setListeners", "", "action", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "labels", "dxmdhl6", "(Ljava/lang/String;Ljava/util/ArrayList;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", SFConstants.VIEW, "onClick", "(Landroid/view/View;)V", "onDestroy", "onDestroyView", "Lmg/Gyx10a;", "njNibPNp", "Lmg/Gyx10a;", "binding", "vo5p9AUA", "MY3jR", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RNKsLmd extends p562sd.W7Cnq5 implements View.OnClickListener {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public p385mg.Gyx10a binding;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int gmzPK = 8;

    /* JADX INFO: renamed from: net.one97.paytm.oauth.fragment.RNKsLmd$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RNKsLmd eszJ2B0a() {
            return new RNKsLmd();
        }

        public Companion() {
        }
    }

    private final void dxmdhl6(String action, ArrayList labels) {
        p261ig.N1vNRFSd.aXYSYCVY(OauthModule.uTIfLNK0(), OauthModule.uTIfLNK0().getApplicationContext(), "sim_card_change", action, labels, null, "/sim_card_change", "oauth", null, 128, null);
    }

    public static /* synthetic */ void oXxpXY(RNKsLmd rNKsLmd, String str, ArrayList arrayList, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            arrayList = new ArrayList();
        }
        rNKsLmd.dxmdhl6(str, arrayList);
    }

    private final void setListeners() {
        TextView textView;
        TextView textView2;
        ImageView imageView;
        p385mg.Gyx10a gyx10a = this.binding;
        if (gyx10a != null && (imageView = gyx10a.gmzPK) != null) {
            imageView.setOnClickListener(this);
        }
        p385mg.Gyx10a gyx10a2 = this.binding;
        if (gyx10a2 != null && (textView2 = gyx10a2.vo5p9AUA) != null) {
            textView2.setOnClickListener(this);
        }
        p385mg.Gyx10a gyx10a3 = this.binding;
        if (gyx10a3 == null || (textView = gyx10a3.fdmP9GD) == null) {
            return;
        }
        textView.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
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

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        Context context = getContext();
        if (context != null) {
            OauthModule.uTIfLNK0().sendOpenScreenWithDeviceInfo("/sim_card_change", "oauth", context);
        }
        oXxpXY(this, "sim_card_changed_popup_loaded", null, 2, null);
        initViews();
        setListeners();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i10 = p261ig.VI3TfJlk.imgCross;
        if (numValueOf != null && numValueOf.intValue() == i10) {
            oXxpXY(this, "sim_card_changed_popup_cancelled", null, 2, null);
            dismissAllowingStateLoss();
            return;
        }
        int i11 = p261ig.VI3TfJlk.lblUpdateLater;
        if (numValueOf != null && numValueOf.intValue() == i11) {
            oXxpXY(this, "update_later_from_profile_clicked", null, 2, null);
            net.one97.paytm.oauth.utils.helper.JQAVH.eszJ2B0a.uYRSwDm(getActivity());
            dismissAllowingStateLoss();
            return;
        }
        int i12 = p261ig.VI3TfJlk.btnProceed;
        if (numValueOf != null && numValueOf.intValue() == i12) {
            oXxpXY(this, "proceed_to_update_number_clicked", null, 2, null);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                OauthModule.uTIfLNK0().openProfileActivity(activity);
            }
            dismissAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: net.one97.paytm.oauth.fragment.AfGFIA
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    RNKsLmd.wPmIc(dialogInterface);
                }
            });
        }
        p385mg.Gyx10a gyx10aELbhX59K = p385mg.Gyx10a.eLbhX59K(inflater, container, false);
        this.binding = gyx10aELbhX59K;
        if (gyx10aELbhX59K != null) {
            return gyx10aELbhX59K.getRoot();
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        M7.U080F.eszJ2B0a.n84TFkA9();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    private final void initViews() {
    }
}
