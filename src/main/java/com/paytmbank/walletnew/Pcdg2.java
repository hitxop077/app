package com.paytmbank.walletnew;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 82\u00060\u0001j\u0002`\u0002:\u00019B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0016\u001a\u00020\u00072\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u00020\u00182\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u001c\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00070\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010'\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010$R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00107\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106¨\u0006:"}, d2 = {"Lcom/paytmbank/walletnew/Pcdg2;", "Lcom/paytmbank/walletnew/OkJT6HP;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankBottomSheetDialogFragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lkotlin/Function0;", "listener", "dxmdhl6", "(Lkotlin/jvm/functions/Function0;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "", "mShow", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "(Z)V", "njNibPNp", "Lkotlin/jvm/functions/Function0;", "mConfirmListener", "Landroid/widget/TextView;", "vo5p9AUA", "Landroid/widget/TextView;", "tvTitle", "gmzPK", "tvSubTitle", "Landroid/widget/Button;", "zYD7SXW6", "Landroid/widget/Button;", "btnConfirm", "Landroid/widget/ImageView;", "xINpNt2d", "Landroid/widget/ImageView;", "ivClose", "Landroid/widget/RelativeLayout;", "fdmP9GD", "Landroid/widget/RelativeLayout;", "bsLoaderContainer", "Lcom/airbnb/lottie/LottieAnimationView;", "vskcqLTQ", "Lcom/airbnb/lottie/LottieAnimationView;", "viewLoader", "pz7TsV", "MY3jR", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Pcdg2 extends OkJT6HP {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public RelativeLayout bsLoaderContainer;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public TextView tvSubTitle;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Function0 mConfirmListener;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public TextView tvTitle;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public LottieAnimationView viewLoader;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public ImageView ivClose;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public Button btnConfirm;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String dNE3s = "alertTitle";
    public static final String i2VlO = "alertDesc";
    public static final String zigsCJW = "buttonText";

    /* JADX INFO: renamed from: com.paytmbank.walletnew.Pcdg2$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Pcdg2 eszJ2B0a(String title, String subtitle, String buttonTitle) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(buttonTitle, "buttonTitle");
            Pcdg2 pcdg2 = new Pcdg2();
            Bundle bundle = new Bundle();
            bundle.putString(Pcdg2.dNE3s, title);
            bundle.putString(Pcdg2.i2VlO, subtitle);
            bundle.putString(Pcdg2.zigsCJW, buttonTitle);
            pcdg2.setArguments(bundle);
            return pcdg2;
        }

        public Companion() {
        }
    }

    public static final void lF33E(DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogInterface;
        bottomSheetDialog.setCancelable(false);
        View viewFindViewById = bottomSheetDialog.findViewById(g13xi.W7Cnq5.design_bottom_sheet);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
        BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from((FrameLayout) viewFindViewById);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
        bottomSheetBehaviorFrom.setState(3);
        bottomSheetBehaviorFrom.setPeekHeight(500);
        bottomSheetBehaviorFrom.setHideable(true);
        bottomSheetBehaviorFrom.setSkipCollapsed(false);
    }

    public static final void oXxpXY(Pcdg2 pcdg2, View view) {
        Function0 function0 = pcdg2.mConfirmListener;
        if (function0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfirmListener");
            function0 = null;
        }
        pcdg2.a(true);
        function0.invoke();
    }

    public static final void wPmIc(Pcdg2 pcdg2, View view) {
        pcdg2.dismiss();
    }

    public final void a(boolean mShow) {
        if (mShow) {
            Button button = this.btnConfirm;
            if (button != null) {
                button.setVisibility(4);
            }
            RelativeLayout relativeLayout = this.bsLoaderContainer;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            net.one97.paytm.common.widgets.MY3jR.eszJ2B0a(this.viewLoader);
            return;
        }
        Button button2 = this.btnConfirm;
        if (button2 != null) {
            button2.setVisibility(0);
        }
        RelativeLayout relativeLayout2 = this.bsLoaderContainer;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(8);
        }
        net.one97.paytm.common.widgets.MY3jR.aXYSYCVY(this.viewLoader);
    }

    public final void dxmdhl6(Function0 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mConfirmListener = listener;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(0, G3aFYR0.p2bAppBottomSheetDialogTheme);
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.paytmbank.walletnew.XgF5KhJB
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                Pcdg2.lF33E(dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(UpCEL.layout_bs_alert, container, false);
        this.tvTitle = (TextView) viewInflate.findViewById(IN53Wicu.tv_title);
        this.tvSubTitle = (TextView) viewInflate.findViewById(IN53Wicu.tv_subtitle);
        this.btnConfirm = (Button) viewInflate.findViewById(IN53Wicu.btn_confirm);
        this.ivClose = (ImageView) viewInflate.findViewById(IN53Wicu.iv_close);
        this.bsLoaderContainer = (RelativeLayout) viewInflate.findViewById(IN53Wicu.bs_loader_container);
        this.viewLoader = (LottieAnimationView) viewInflate.findViewById(IN53Wicu.view_loader);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        String string;
        Button button;
        String string2;
        TextView textView;
        String string3;
        TextView textView2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null && (string3 = arguments.getString(dNE3s)) != null && (textView2 = this.tvTitle) != null) {
            textView2.setText(string3);
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null && (string2 = arguments2.getString(i2VlO)) != null && (textView = this.tvSubTitle) != null) {
            textView.setText(string2);
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null && (string = arguments3.getString(zigsCJW)) != null && (button = this.btnConfirm) != null) {
            button.setText(string);
        }
        ImageView imageView = this.ivClose;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.FZuAE74
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    Pcdg2.wPmIc(this.njNibPNp, view2);
                }
            });
        }
        Button button2 = this.btnConfirm;
        if (button2 != null) {
            button2.setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.AywBeq
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    Pcdg2.oXxpXY(this.njNibPNp, view2);
                }
            });
        }
    }
}
