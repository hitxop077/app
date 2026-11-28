package net.one97.paytm.passbook.hideunhidetxn.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.B7egvu;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.utility.UvR31Td;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 A2\u00020\u0001:\u0002BCB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\u0003J+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u0003R$\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010,\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010)R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00102\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u0010)R\u0016\u00104\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u0010)R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010<\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006D"}, d2 = {"Lnet/one97/paytm/passbook/hideunhidetxn/ui/RkdvoZ;", "Lnet/one97/paytm/passbook/base/RFQ3AA8;", "<init>", "()V", "", "getTheme", "()I", "", "onDestroyView", "onDestroy", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "oBgel", "(Landroid/view/View;)V", "zECWbFJ", "oXxpXY", "Lkotlin/Function1;", "Lnet/one97/paytm/passbook/hideunhidetxn/ui/GU39Hcg;", "njNibPNp", "Lkotlin/jvm/functions/Function1;", "callBackCTAActionHandler", "Landroidx/constraintlayout/widget/ConstraintLayout;", "vo5p9AUA", "Landroidx/constraintlayout/widget/ConstraintLayout;", "mBsMain", "Landroid/widget/TextView;", "gmzPK", "Landroid/widget/TextView;", "mTvTitle", "zYD7SXW6", "mTvMsg", "Landroid/widget/ImageView;", "xINpNt2d", "Landroid/widget/ImageView;", "mIvClose", "fdmP9GD", "mBtnHideTxn", "vskcqLTQ", "mBtnCancel", "Lcom/airbnb/lottie/LottieAnimationView;", "pz7TsV", "Lcom/airbnb/lottie/LottieAnimationView;", "mLoaderSaveButton", "", "dNE3s", "Z", "mStartProgress", "Landroid/widget/FrameLayout;", "i2VlO", "Landroid/widget/FrameLayout;", "mBottomSheet", "zigsCJW", "AAnYcst", "MY3jR", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RkdvoZ extends net.one97.paytm.passbook.base.RFQ3AA8 {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public boolean mStartProgress;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public TextView mBtnHideTxn;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public TextView mTvTitle;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public FrameLayout mBottomSheet;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Function1 callBackCTAActionHandler;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public LottieAnimationView mLoaderSaveButton;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public ConstraintLayout mBsMain;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public TextView mBtnCancel;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public ImageView mIvClose;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public TextView mTvMsg;
    public static final int ca3iT = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends androidx.core.view.MY3jR {
        @Override // androidx.core.view.MY3jR
        public void onInitializeAccessibilityNodeInfo(View host, n61oxo9k.LksRT6 info) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(info, "info");
            super.onInitializeAccessibilityNodeInfo(host, info);
            info.cNOKsX(Button.class.getName());
            info.aXYSYCVY(n61oxo9k.LksRT6.MY3jR.rjljd6i);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public Function1 aXYSYCVY;
        public RkdvoZ eLbhX59K;
        public final Bundle eszJ2B0a = new Bundle();

        public final void aXYSYCVY(Function1 callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.aXYSYCVY = callback;
        }

        public final void dUI84(boolean z10) {
            this.eszJ2B0a.putBoolean("startProgress", z10);
        }

        public final void eLbhX59K(boolean z10) {
            this.eszJ2B0a.putBoolean(p497q7.SFMiYa.WEEX_VIEW_VISIBLE_KEY, z10);
        }

        public final RkdvoZ eszJ2B0a() {
            RkdvoZ rkdvoZ = new RkdvoZ();
            this.eLbhX59K = rkdvoZ;
            rkdvoZ.setArguments(this.eszJ2B0a);
            Function1 function1 = this.aXYSYCVY;
            if (function1 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("callback");
                function1 = null;
            }
            rkdvoZ.callBackCTAActionHandler = function1;
            return rkdvoZ;
        }

        public final void ivfTYNl(String ctaLabel) {
            Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
            this.eszJ2B0a.putString("ctaLabel", ctaLabel);
        }

        public final void osx7Pl0E(String title, String msg) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(msg, "msg");
            this.eszJ2B0a.putString("title", title);
            this.eszJ2B0a.putString("msg", msg);
        }

        public final void zDWsfFRp() {
            RkdvoZ rkdvoZ = this.eLbhX59K;
            if (rkdvoZ != null) {
                rkdvoZ.dismissAllowingStateLoss();
            }
            this.eLbhX59K = null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends androidx.core.view.MY3jR {
        @Override // androidx.core.view.MY3jR
        public void onInitializeAccessibilityNodeInfo(View host, n61oxo9k.LksRT6 info) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(info, "info");
            super.onInitializeAccessibilityNodeInfo(host, info);
            info.cNOKsX(Button.class.getName());
            info.aXYSYCVY(n61oxo9k.LksRT6.MY3jR.rjljd6i);
        }
    }

    public static final void tGEOvI2(RkdvoZ rkdvoZ, View view) {
        LottieAnimationView lottieAnimationView = rkdvoZ.mLoaderSaveButton;
        TextView textView = null;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoaderSaveButton");
            lottieAnimationView = null;
        }
        UvR31Td.eLbhX59K(lottieAnimationView, true);
        TextView textView2 = rkdvoZ.mBtnHideTxn;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBtnHideTxn");
            textView2 = null;
        }
        textView2.setText("");
        TextView textView3 = rkdvoZ.mBtnCancel;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBtnCancel");
            textView3 = null;
        }
        textView3.setClickable(false);
        Context context = rkdvoZ.getContext();
        if (context != null) {
            int iDUI84 = UvR31Td.dUI84(context, net.one97.paytm.passbook.Bv3FS.textNeutralWeak);
            TextView textView4 = rkdvoZ.mBtnCancel;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBtnCancel");
            } else {
                textView = textView4;
            }
            textView.setTextColor(iDUI84);
        }
        Function1 function1 = rkdvoZ.callBackCTAActionHandler;
        if (function1 != null) {
            function1.invoke(GU39Hcg.AAnYcst.eszJ2B0a);
        }
    }

    public static final void zQo6G(RkdvoZ rkdvoZ, View view) {
        Function1 function1 = rkdvoZ.callBackCTAActionHandler;
        if (function1 != null) {
            function1.invoke(GU39Hcg.MY3jR.eszJ2B0a);
        }
        rkdvoZ.dismiss();
    }

    @Override // net.one97.paytm.passbook.base.RFQ3AA8, androidx.fragment.app.VVpVRy
    public int getTheme() {
        return net.one97.paytm.passbook.NUIvmoc.PassbookMaterialBottomSheetDialogTheme;
    }

    public final void oBgel(View view) {
        Window window;
        this.mBsMain = (ConstraintLayout) view.findViewById(net.one97.paytm.passbook.U080F.bs_main);
        this.mTvTitle = (TextView) view.findViewById(net.one97.paytm.passbook.U080F.tv_title);
        this.mTvMsg = (TextView) view.findViewById(net.one97.paytm.passbook.U080F.tv_msg);
        this.mIvClose = (ImageView) view.findViewById(net.one97.paytm.passbook.U080F.iv_close);
        this.mBtnHideTxn = (TextView) view.findViewById(net.one97.paytm.passbook.U080F.bt_hide_txn);
        this.mBtnCancel = (TextView) view.findViewById(net.one97.paytm.passbook.U080F.bt_cancel);
        this.mLoaderSaveButton = (LottieAnimationView) view.findViewById(net.one97.paytm.passbook.U080F.loader_save_button);
        TextView textView = this.mBtnHideTxn;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBtnHideTxn");
            textView = null;
        }
        B7egvu.iQPti(textView, new RFQ3AA8());
        TextView textView3 = this.mBtnCancel;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBtnCancel");
        } else {
            textView2 = textView3;
        }
        B7egvu.iQPti(textView2, new LNd998w());
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setSoftInputMode(16);
        }
        zECWbFJ();
    }

    public final void oXxpXY() {
        Bundle arguments = getArguments();
        TextView textView = null;
        if (arguments != null) {
            TextView textView2 = this.mTvTitle;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvTitle");
                textView2 = null;
            }
            textView2.setText(arguments.getString("title"));
            TextView textView3 = this.mTvMsg;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTvMsg");
                textView3 = null;
            }
            textView3.setText(arguments.getString("msg", ""));
            if (arguments.getString("ctaLabel") != null) {
                TextView textView4 = this.mBtnHideTxn;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBtnHideTxn");
                    textView4 = null;
                }
                textView4.setText(arguments.getString("ctaLabel"));
            }
            this.mStartProgress = arguments.getBoolean("startProgress");
            TextView textView5 = this.mBtnCancel;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBtnCancel");
                textView5 = null;
            }
            textView5.setVisibility(arguments.getBoolean(p497q7.SFMiYa.WEEX_VIEW_VISIBLE_KEY, true) ? 0 : 8);
        }
        if (this.mStartProgress) {
            TextView textView6 = this.mBtnHideTxn;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBtnHideTxn");
            } else {
                textView = textView6;
            }
            textView.performClick();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(net.one97.paytm.passbook.VI3TfJlk.pass_bottomsheet_hide_txn, container, false);
        Intrinsics.checkNotNull(viewInflate);
        oBgel(viewInflate);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.callBackCTAActionHandler = null;
        this.mBottomSheet = null;
        dismissAllowingStateLoss();
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        oXxpXY();
    }

    public final void zECWbFJ() {
        TextView textView = this.mBtnHideTxn;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBtnHideTxn");
            textView = null;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.passbook.hideunhidetxn.ui.H8UuVVi
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RkdvoZ.tGEOvI2(this.njNibPNp, view);
            }
        });
        TextView textView3 = this.mBtnCancel;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBtnCancel");
        } else {
            textView2 = textView3;
        }
        textView2.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.passbook.hideunhidetxn.ui.LksRT6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RkdvoZ.zQo6G(this.njNibPNp, view);
            }
        });
    }
}
