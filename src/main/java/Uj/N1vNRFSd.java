package Uj;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p363lp.HicDZW;
import p363lp.XbU7b;
import p394mp.Lx1jI;
import p562sd.W7Cnq5;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u0003R\u0014\u0010\u001c\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"LUj/N1vNRFSd;", "Lsd/W7Cnq5;", "<init>", "()V", "", "ncaY0ovd", "", "label", "eKMa02P", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "kizXFy", "oBgel", "njNibPNp", "Ljava/lang/String;", "replaceAccountDeeplink", "vo5p9AUA", "MY3jR", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class N1vNRFSd extends W7Cnq5 {

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final String replaceAccountDeeplink = "paytmmp://profile";

    /* JADX INFO: renamed from: Uj.N1vNRFSd$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final N1vNRFSd eszJ2B0a() {
            return new N1vNRFSd();
        }

        public Companion() {
        }
    }

    private final void eKMa02P(String label) {
        Qq2TyU2J.aXYSYCVY(getContext(), "mt_onb_new_v1_onb", "bank_account_drop_up_action_clicked", label, "", "", "/bank_account_not_found_dropup_opened", "TPAP_UPI");
    }

    private final void ncaY0ovd() {
        if (isAdded()) {
            dismiss();
        }
    }

    public static final void tGEOvI2(N1vNRFSd n1vNRFSd, View view) {
        n1vNRFSd.ncaY0ovd();
    }

    public static final void yhZm6(N1vNRFSd n1vNRFSd, View view) {
        n1vNRFSd.oBgel();
    }

    public static final void zECWbFJ(N1vNRFSd n1vNRFSd, DialogInterface dialogInterface) {
        BottomSheetDialog bottomSheetDialog = dialogInterface instanceof BottomSheetDialog ? (BottomSheetDialog) dialogInterface : null;
        View viewFindViewById = bottomSheetDialog != null ? bottomSheetDialog.findViewById(p363lp.N1vNRFSd.design_bottom_sheet) : null;
        FrameLayout frameLayout = viewFindViewById instanceof FrameLayout ? (FrameLayout) viewFindViewById : null;
        if (frameLayout != null) {
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout);
            Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
            Context context = n1vNRFSd.getContext();
            if (context != null) {
                frameLayout.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, p363lp.AAnYcst.transparent));
            }
            bottomSheetBehaviorFrom.setState(3);
            bottomSheetBehaviorFrom.setPeekHeight(200);
            bottomSheetBehaviorFrom.setHideable(true);
            bottomSheetBehaviorFrom.setSkipCollapsed(true);
        }
    }

    public static final void zQo6G(N1vNRFSd n1vNRFSd, View view) {
        n1vNRFSd.kizXFy();
    }

    public final void kizXFy() {
        if (isAdded()) {
            net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().egsKh(getActivity(), this.replaceAccountDeeplink);
            dismissAllowingStateLoss();
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
            }
            eKMa02P("account_replace");
        }
    }

    public final void oBgel() {
        if (isAdded()) {
            net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().z3luKc(getActivity());
            dismiss();
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
            }
            eKMa02P("account_login");
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(0, HicDZW.MoneyTransferBottomSheetDialogStyle);
        Qq2TyU2J.aXYSYCVY(getContext(), "mt_onb_new_v1_onb", "screen_open", "", "", "", "/bank_account_not_found_dropup_opened", "TPAP_UPI");
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: Uj.LNd998w
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                N1vNRFSd.zECWbFJ(this.eszJ2B0a, dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(XbU7b.fragment_upi_plugin_registration, container, false);
        Lx1jI lx1jIEszJ2B0a = Lx1jI.eszJ2B0a(viewInflate);
        Intrinsics.checkNotNullExpressionValue(lx1jIEszJ2B0a, "bind(...)");
        lx1jIEszJ2B0a.vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: Uj.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                N1vNRFSd.tGEOvI2(this.njNibPNp, view);
            }
        });
        lx1jIEszJ2B0a.dNE3s.setOnClickListener(new View.OnClickListener() { // from class: Uj.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                N1vNRFSd.zQo6G(this.njNibPNp, view);
            }
        });
        lx1jIEszJ2B0a.zYD7SXW6.setOnClickListener(new View.OnClickListener() { // from class: Uj.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                N1vNRFSd.yhZm6(this.njNibPNp, view);
            }
        });
        return viewInflate;
    }
}
