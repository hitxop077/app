package net.one97.paytm.postpaymentsdk.view.fragments;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener;
import net.one97.paytm.postpaymentsdk.helper.PostPaymentAppCommunicator;
import net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentAnalyticsViewModel;
import net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentEventSharedViewModel;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 32\u00020\u0001:\u00014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u0003J\u0019\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00162\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\u0003R\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010+\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00102\u001a\u0004\u0018\u00010,8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u00101¨\u00065"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/view/fragments/VVpVRy;", "Lcom/google/android/material/bottomsheet/RFQ3AA8;", "<init>", "()V", "", "getIntentData", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "onStart", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;", "njNibPNp", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;", "postUiModel", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentEventSharedViewModel;", "vo5p9AUA", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentEventSharedViewModel;", "eventViewModel", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentAnalyticsViewModel;", "gmzPK", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentAnalyticsViewModel;", "analyticsViewModel", "zYD7SXW6", "Landroid/content/Context;", "mContext", "LTk/Gyx10a;", "xINpNt2d", "LTk/Gyx10a;", "_binding", "zECWbFJ", "()LTk/Gyx10a;", "binding", "fdmP9GD", "MY3jR", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VVpVRy extends com.google.android.material.bottomsheet.RFQ3AA8 {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public PostPaymentAnalyticsViewModel analyticsViewModel;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public PostPaymentTransactionUIDataModel postUiModel;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public PostPaymentEventSharedViewModel eventViewModel;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public Tk.Gyx10a _binding;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public Context mContext;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int vskcqLTQ = 8;
    public static final String pz7TsV = "POST_UI_MODEL";

    /* JADX INFO: renamed from: net.one97.paytm.postpaymentsdk.view.fragments.VVpVRy$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final VVpVRy eszJ2B0a(PostPaymentTransactionUIDataModel data) {
            Intrinsics.checkNotNullParameter(data, "data");
            VVpVRy vVpVRy = new VVpVRy();
            Bundle bundle = new Bundle();
            bundle.putParcelable(VVpVRy.pz7TsV, data);
            vVpVRy.setArguments(bundle);
            return vVpVRy;
        }

        public Companion() {
        }
    }

    private final void getIntentData() throws wndzh.MY3jR {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.postUiModel = (PostPaymentTransactionUIDataModel) p4g65ppv.RFQ3AA8.eszJ2B0a(arguments, pz7TsV, PostPaymentTransactionUIDataModel.class);
            PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = this.analyticsViewModel;
            if (postPaymentAnalyticsViewModel != null) {
                PostPaymentAnalyticsViewModel.vZ7b2(postPaymentAnalyticsViewModel, getContext(), PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_PUSH_NOTIFICATION_ALERT_BS, "NotificationAlertBSDialogFragment Opened", null, null, this.postUiModel, 48, null);
            }
        }
    }

    public static final void ncaY0ovd(VVpVRy vVpVRy, View view) {
        FragmentActivity activity;
        IPostPaymentListener ppsListener;
        PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = vVpVRy.analyticsViewModel;
        if (postPaymentAnalyticsViewModel != null) {
            Context context = vVpVRy.mContext;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context = null;
            }
            postPaymentAnalyticsViewModel.lAA5v0F(context, vVpVRy.postUiModel, "enable_notification");
        }
        String strDhljW = Wk.MY3jR.eszJ2B0a.dhljW();
        if (net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a.n40GqHTQ(strDhljW) && (activity = vVpVRy.getActivity()) != null && PostPaymentAppCommunicator.INSTANCE != null && (ppsListener = PostPaymentAppCommunicator.getPpsListener()) != null) {
            ppsListener.checkDeepLinking(activity, strDhljW);
        }
        vVpVRy.dismissAllowingStateLoss();
    }

    public static final void tGEOvI2(VVpVRy vVpVRy, DialogInterface dialogInterface) {
        if (vVpVRy.isAdded()) {
            Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
            FrameLayout frameLayout = (FrameLayout) ((BottomSheetDialog) dialogInterface).findViewById(g13xi.W7Cnq5.design_bottom_sheet);
            if (frameLayout != null) {
                if (vVpVRy.getContext() != null) {
                    frameLayout.setBackgroundColor(p205gl.O5Z56VT6.cn2fu());
                }
                BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout);
                Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
                bottomSheetBehaviorFrom.setState(3);
                bottomSheetBehaviorFrom.setFitToContents(true);
                bottomSheetBehaviorFrom.setHideable(true);
                bottomSheetBehaviorFrom.setSkipCollapsed(true);
                bottomSheetBehaviorFrom.setDraggable(false);
                vVpVRy.setCancelable(false);
            }
        }
    }

    public static final void yhZm6(VVpVRy vVpVRy, View view) {
        PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = vVpVRy.analyticsViewModel;
        if (postPaymentAnalyticsViewModel != null) {
            Context context = vVpVRy.mContext;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context = null;
            }
            postPaymentAnalyticsViewModel.lAA5v0F(context, vVpVRy.postUiModel, "skip_now");
        }
        vVpVRy.dismissAllowingStateLoss();
    }

    public static final void zQo6G(VVpVRy vVpVRy, View view) {
        PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = vVpVRy.analyticsViewModel;
        if (postPaymentAnalyticsViewModel != null) {
            Context context = vVpVRy.mContext;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context = null;
            }
            postPaymentAnalyticsViewModel.lAA5v0F(context, vVpVRy.postUiModel, "close_icon");
        }
        vVpVRy.dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.mContext = context;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.eventViewModel = (PostPaymentEventSharedViewModel) new androidx.lifecycle.KpPYc30(fragmentActivityRequireActivity).eszJ2B0a(PostPaymentEventSharedViewModel.class);
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
        this.analyticsViewModel = (PostPaymentAnalyticsViewModel) new androidx.lifecycle.KpPYc30(fragmentActivityRequireActivity2).eszJ2B0a(PostPaymentAnalyticsViewModel.class);
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) throws wndzh.MY3jR {
        super.onCreate(savedInstanceState);
        setCancelable(false);
        getIntentData();
        p297jl.XbU7b xbU7b = p297jl.XbU7b.eszJ2B0a;
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.postUiModel;
        xbU7b.aXYSYCVY(postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getMandateInfo() : null);
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: net.one97.paytm.postpaymentsdk.view.fragments.HicDZW
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                VVpVRy.tGEOvI2(this.eszJ2B0a, dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = Tk.Gyx10a.eLbhX59K(inflater.cloneInContext(new ContextThemeWrapper(requireContext(), Kc.Lx1jI.Theme_Paytm_Pro_Light_NoActionBar)), container, false);
        Tk.Gyx10a gyx10a = get_binding();
        if (gyx10a != null) {
            return gyx10a.getRoot();
        }
        return null;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        TextView textView;
        TextView textView2;
        ImageView imageView;
        TextView textView3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Tk.Gyx10a gyx10a = get_binding();
        if (gyx10a != null && (textView3 = gyx10a.vskcqLTQ) != null) {
            net.one97.paytm.postpaymentsdk.util.O5Z56VT6 o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            textView3.setText(o5z56vt6.buildNotificationSubtitle(contextRequireContext, this.postUiModel), TextView.BufferType.SPANNABLE);
        }
        net.one97.paytm.postpaymentsdk.util.O5Z56VT6 o5z56vt7 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
        Context context = this.mContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context = null;
        }
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.postUiModel;
        Tk.Gyx10a gyx10a2 = get_binding();
        o5z56vt7.loadSubscriptionLogoIntoView(context, postPaymentTransactionUIDataModel, gyx10a2 != null ? gyx10a2.gmzPK : null, Sk.LNd998w.ic_autopay);
        Tk.Gyx10a gyx10a3 = get_binding();
        if (gyx10a3 != null && (imageView = gyx10a3.vo5p9AUA) != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.postpaymentsdk.view.fragments.JQAVH
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    VVpVRy.zQo6G(this.njNibPNp, view2);
                }
            });
        }
        Tk.Gyx10a gyx10a4 = get_binding();
        if (gyx10a4 != null && (textView2 = gyx10a4.fdmP9GD) != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.postpaymentsdk.view.fragments.Lx1jI
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    VVpVRy.yhZm6(this.njNibPNp, view2);
                }
            });
        }
        Tk.Gyx10a gyx10a5 = get_binding();
        if (gyx10a5 == null || (textView = gyx10a5.xINpNt2d) == null) {
            return;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.postpaymentsdk.view.fragments.Bv3FS
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VVpVRy.ncaY0ovd(this.njNibPNp, view2);
            }
        });
    }

    /* JADX INFO: renamed from: zECWbFJ, reason: from getter */
    public final Tk.Gyx10a get_binding() {
        return this._binding;
    }
}
