package net.one97.paytm.pluginupi.selectbank.view.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytm.utility.RoboTextView;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.selectbank.viewmodel.UpiPluginZeroAccountCautionViewModel;
import net.one97.storefront.utils.SFConstants;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 12\u00020\u0001:\u000223B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b\t\u0010\nJ+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010\u0003J\u000f\u0010\"\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010\u0003J\u0017\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00064"}, d2 = {"Lnet/one97/paytm/pluginupi/selectbank/view/fragment/EY5bX;", "Lsd/W7Cnq5;", "<init>", "()V", "", "initViewModel", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lnet/one97/paytm/pluginupi/selectbank/view/fragment/EY5bX$AAnYcst;", "callback", "bPMWP", "(Lnet/one97/paytm/pluginupi/selectbank/view/fragment/EY5bX$AAnYcst;)V", "", "invocationPage", "cHqesYC", "(Ljava/lang/String;)V", "", "isBackPressed", "y2LsG", "(Z)V", "xdu68", "eYV4OT", "", "ctaType", "sxFvHXY", "(I)V", "njNibPNp", "Lnet/one97/paytm/pluginupi/selectbank/view/fragment/EY5bX$AAnYcst;", "vo5p9AUA", "Z", "Lnet/one97/paytm/pluginupi/selectbank/viewmodel/UpiPluginZeroAccountCautionViewModel;", "gmzPK", "Lnet/one97/paytm/pluginupi/selectbank/viewmodel/UpiPluginZeroAccountCautionViewModel;", "viewModel", "zYD7SXW6", "Ljava/lang/String;", "xINpNt2d", "MY3jR", "AAnYcst", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EY5bX extends p562sd.W7Cnq5 {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public UpiPluginZeroAccountCautionViewModel viewModel;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public AAnYcst callback;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public boolean isBackPressed = true;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String invocationPage = "NA";
    public static final int fdmP9GD = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void lLajV96G(boolean z10);

        void supclA();
    }

    public static final void awwDYus(DialogInterface dialogInterface) {
        dialogInterface.dismiss();
    }

    public static final void eKMa02P(EY5bX eY5bX) {
        eY5bX.dismissAllowingStateLoss();
    }

    private final void initViewModel() {
        Ak.MY3jR.C0004MY3jR c0004MY3jR = Ak.MY3jR.eLbhX59K;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.viewModel = (UpiPluginZeroAccountCautionViewModel) new KpPYc30(this, new Hk.AAnYcst(c0004MY3jR.eszJ2B0a(contextRequireContext))).eszJ2B0a(UpiPluginZeroAccountCautionViewModel.class);
    }

    public static final void kizXFy(final EY5bX eY5bX, View view) {
        AAnYcst aAnYcst = null;
        if (eY5bX.getActivity() != null) {
            FragmentActivity activity = eY5bX.getActivity();
            Boolean boolValueOf = activity != null ? Boolean.valueOf(activity.isFinishing()) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (!boolValueOf.booleanValue() && eY5bX.isAdded() && eY5bX.isVisible()) {
                eY5bX.sxFvHXY(2);
                try {
                    eY5bX.requireActivity().runOnUiThread(new Runnable() { // from class: net.one97.paytm.pluginupi.selectbank.view.fragment.ItX6BnZf
                        @Override // java.lang.Runnable
                        public final void run() {
                            EY5bX.eKMa02P(this.njNibPNp);
                        }
                    });
                } catch (Exception e10) {
                    O0DWnU.aXYSYCVY("UPI", "Exception is " + e10.getMessage());
                }
            }
        }
        AAnYcst aAnYcst2 = eY5bX.callback;
        if (aAnYcst2 != null) {
            if (aAnYcst2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("callback");
            } else {
                aAnYcst = aAnYcst2;
            }
            aAnYcst.lLajV96G(eY5bX.isBackPressed);
            return;
        }
        FragmentActivity activity2 = eY5bX.getActivity();
        if (activity2 != null) {
            activity2.finish();
        }
    }

    public static final boolean nZA6mbkU(EY5bX eY5bX, final DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        if (i10 != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        eY5bX.eYV4OT();
        try {
            eY5bX.requireActivity().runOnUiThread(new Runnable() { // from class: net.one97.paytm.pluginupi.selectbank.view.fragment.ZKBAd
                @Override // java.lang.Runnable
                public final void run() {
                    EY5bX.awwDYus(dialogInterface);
                }
            });
        } catch (Exception e10) {
            O0DWnU.aXYSYCVY("UPI", "Exception is " + e10.getMessage());
        }
        return true;
    }

    public static final void ncaY0ovd(EY5bX eY5bX) {
        eY5bX.dismissAllowingStateLoss();
    }

    public static final void yhZm6(final EY5bX eY5bX, View view) {
        if (eY5bX.getActivity() != null) {
            FragmentActivity activity = eY5bX.getActivity();
            AAnYcst aAnYcst = null;
            Boolean boolValueOf = activity != null ? Boolean.valueOf(activity.isFinishing()) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (!boolValueOf.booleanValue() && eY5bX.isAdded() && eY5bX.isVisible()) {
                eY5bX.sxFvHXY(1);
                try {
                    eY5bX.requireActivity().runOnUiThread(new Runnable() { // from class: net.one97.paytm.pluginupi.selectbank.view.fragment.GMtmhHQ
                        @Override // java.lang.Runnable
                        public final void run() {
                            EY5bX.ncaY0ovd(this.njNibPNp);
                        }
                    });
                } catch (Exception e10) {
                    O0DWnU.aXYSYCVY("UPI", "Exception is " + e10.getMessage());
                }
                AAnYcst aAnYcst2 = eY5bX.callback;
                if (aAnYcst2 != null) {
                    if (aAnYcst2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("callback");
                    } else {
                        aAnYcst = aAnYcst2;
                    }
                    aAnYcst.supclA();
                }
            }
        }
    }

    public static final void zQo6G(EY5bX eY5bX, DialogInterface dialogInterface) {
        BottomSheetDialog bottomSheetDialog = dialogInterface instanceof BottomSheetDialog ? (BottomSheetDialog) dialogInterface : null;
        View viewFindViewById = bottomSheetDialog != null ? bottomSheetDialog.findViewById(p363lp.N1vNRFSd.design_bottom_sheet) : null;
        FrameLayout frameLayout = viewFindViewById instanceof FrameLayout ? (FrameLayout) viewFindViewById : null;
        if (frameLayout != null) {
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout);
            Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
            Context context = eY5bX.getContext();
            if (context != null) {
                frameLayout.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, p363lp.AAnYcst.transparent));
            }
            bottomSheetBehaviorFrom.setState(3);
            bottomSheetBehaviorFrom.setPeekHeight(200);
            bottomSheetBehaviorFrom.setDraggable(false);
        }
    }

    public final void bPMWP(AAnYcst callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
    }

    public final void cHqesYC(String invocationPage) {
        Intrinsics.checkNotNullParameter(invocationPage, "invocationPage");
        this.invocationPage = invocationPage;
    }

    public final void eYV4OT() {
        Qq2TyU2J.aXYSYCVY(getContext(), "upi_bank_linking_new", "popup_dismissed", this.invocationPage, "", "", "/no_bank_linked_caution_popup", "TPAP_UPI");
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        xdu68();
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: net.one97.paytm.pluginupi.selectbank.view.fragment.AliKj1I
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                EY5bX.zQo6G(this.eszJ2B0a, dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        p394mp.LNd998w lNd998wELbhX59K = p394mp.LNd998w.eLbhX59K(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(lNd998wELbhX59K, "inflate(...)");
        if (StringsKt.equals(this.invocationPage, "Benefit page", true)) {
            lNd998wELbhX59K.xINpNt2d.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), p363lp.AAnYcst.white));
            RoboTextView roboTextView = lNd998wELbhX59K.vo5p9AUA;
            Context contextRequireContext = requireContext();
            int i10 = p363lp.AAnYcst.color_101010;
            roboTextView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(contextRequireContext, i10));
            lNd998wELbhX59K.fdmP9GD.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), i10));
            lNd998wELbhX59K.gmzPK.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), p363lp.AAnYcst.color_00b8f5));
        } else {
            LinearLayout linearLayout = lNd998wELbhX59K.xINpNt2d;
            Yc.XbU7b xbU7b = Yc.XbU7b.eszJ2B0a;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            linearLayout.setBackgroundColor(xbU7b.eszJ2B0a(fragmentActivityRequireActivity, p363lp.MY3jR.surface1, fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), p363lp.AAnYcst.white)));
            RoboTextView roboTextView2 = lNd998wELbhX59K.vo5p9AUA;
            FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
            int i11 = p363lp.MY3jR.textNeutralStrong;
            Context contextRequireContext2 = requireContext();
            int i12 = p363lp.AAnYcst.color_101010;
            roboTextView2.setTextColor(xbU7b.eszJ2B0a(fragmentActivityRequireActivity2, i11, fc6oya3h.RFQ3AA8.eLbhX59K(contextRequireContext2, i12)));
            RoboTextView roboTextView3 = lNd998wELbhX59K.fdmP9GD;
            FragmentActivity fragmentActivityRequireActivity3 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
            roboTextView3.setTextColor(xbU7b.eszJ2B0a(fragmentActivityRequireActivity3, i11, fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), i12)));
            RoboTextView roboTextView4 = lNd998wELbhX59K.gmzPK;
            FragmentActivity fragmentActivityRequireActivity4 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity4, "requireActivity(...)");
            roboTextView4.setTextColor(xbU7b.eszJ2B0a(fragmentActivityRequireActivity4, p363lp.MY3jR.backgroundPrimaryStrong, fc6oya3h.RFQ3AA8.eLbhX59K(requireContext(), p363lp.AAnYcst.color_00b8f5)));
        }
        lNd998wELbhX59K.zYD7SXW6.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.pluginupi.selectbank.view.fragment.RkdvoZ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EY5bX.yhZm6(this.njNibPNp, view);
            }
        });
        lNd998wELbhX59K.gmzPK.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.pluginupi.selectbank.view.fragment.IMpOqqn
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EY5bX.kizXFy(this.njNibPNp, view);
            }
        });
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
        }
        initViewModel();
        LinearLayout root = lNd998wELbhX59K.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: net.one97.paytm.pluginupi.selectbank.view.fragment.PGzD6265
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
                    return EY5bX.nZA6mbkU(this.njNibPNp, dialogInterface, i10, keyEvent);
                }
            });
        }
    }

    public final void sxFvHXY(int ctaType) {
        String str;
        Context context = getContext();
        String str2 = this.invocationPage;
        if (ctaType != 1) {
            str = ctaType != 2 ? "NA" : "will_do_later";
        } else {
            str = "link_bank_now";
        }
        Qq2TyU2J.aXYSYCVY(context, "upi_bank_linking_new", "cta_selected", str2, str, "", "/no_bank_linked_caution_popup", "TPAP_UPI");
    }

    public final void xdu68() {
        Qq2TyU2J.eszJ2B0a.osx7Pl0E(getContext(), "upi_bank_linking_new", "caution_popup_loaded", CollectionsKt.arrayListOf(this.invocationPage), "", "/no_bank_linked_caution_popup", "TPAP_UPI");
    }

    public final void y2LsG(boolean isBackPressed) {
        this.isBackPressed = isBackPressed;
    }
}
