package Xo;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.upi.databinding.AliKj1I;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0018\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u0011¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u0003J\u0017\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00042\u0006\u0010'\u001a\u00020#H\u0002¢\u0006\u0004\b(\u0010&J\u000f\u0010)\u001a\u00020\u0004H\u0002¢\u0006\u0004\b)\u0010\u0003R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00100\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00107\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106¨\u00068"}, d2 = {"LXo/AXWzg4r;", "LSj/AAnYcst;", "<init>", "()V", "", "initViews", "dismissSheet", "zQo6G", "", "wPmIc", "()I", "Landroid/view/View;", SFConstants.VIEW, "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "merchantName", "awwDYus", "(Ljava/lang/String;)V", "Landroidx/fragment/app/FragmentManager;", "manager", Item.KEY_TAG, "kizXFy", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V", "onDestroyView", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Landroid/content/DialogInterface$OnDismissListener;", "dismissListener", "nZA6mbkU", "(Landroid/content/DialogInterface$OnDismissListener;)V", "", "timeToStart", "sxFvHXY", "(J)V", "timer", "xdu68", "eYV4OT", "Lnet/one97/paytm/upi/databinding/AliKj1I;", "gmzPK", "Lnet/one97/paytm/upi/databinding/AliKj1I;", "mMerchantRedirectBottomSheetBinding", "zYD7SXW6", "Ljava/lang/String;", "mMerchantName", "Landroid/os/CountDownTimer;", "xINpNt2d", "Landroid/os/CountDownTimer;", "mCountDownTimer", "fdmP9GD", "Landroid/content/DialogInterface$OnDismissListener;", "dismissCallBackListner", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AXWzg4r extends Sj.AAnYcst {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public DialogInterface.OnDismissListener dismissCallBackListner;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public AliKj1I mMerchantRedirectBottomSheetBinding;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public CountDownTimer mCountDownTimer;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String mMerchantName;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends CountDownTimer {
        public final /* synthetic */ AXWzg4r eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(long j10, AXWzg4r aXWzg4r) {
            super(j10, 1000L);
            this.eszJ2B0a = aXWzg4r;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            O0DWnU.eszJ2B0a(">>>>>>>>>>>>>>>>>>>>>>", ">>>>>>>>>>>>>");
            O0DWnU.eszJ2B0a("count down", "finish");
            O0DWnU.eszJ2B0a(">>>>>>>>>>>>>>>>>>>>>>", ">>>>>>>>>>>>>");
            this.eszJ2B0a.dismissSheet();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
            O0DWnU.eszJ2B0a(">>>>>>>>>>>>>>>>>>>>>>", ">>>>>>>>>>>>>");
            this.eszJ2B0a.xdu68(j10 / ((long) 1000));
            O0DWnU.eszJ2B0a(">>>>>>>>>>>>>>>>>>>>>>", ">>>>>>>>>>>>>");
        }
    }

    public AXWzg4r() {
        super(true, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dismissSheet() {
        DialogInterface.OnDismissListener onDismissListener = this.dismissCallBackListner;
        if (onDismissListener != null) {
            if (onDismissListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dismissCallBackListner");
                onDismissListener = null;
            }
            onDismissListener.onDismiss(getDialog());
        }
        dismissAllowingStateLoss();
    }

    public static /* synthetic */ void eKMa02P(AXWzg4r aXWzg4r, FragmentManager fragmentManager, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = AXWzg4r.class.getSimpleName();
        }
        aXWzg4r.kizXFy(fragmentManager, str);
    }

    private final void initViews() {
        if (this.mMerchantRedirectBottomSheetBinding == null || this.mMerchantName == null) {
            return;
        }
        eYV4OT();
        AliKj1I aliKj1I = this.mMerchantRedirectBottomSheetBinding;
        AliKj1I aliKj1I2 = null;
        if (aliKj1I == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMerchantRedirectBottomSheetBinding");
            aliKj1I = null;
        }
        TextView textView = aliKj1I.dNE3s;
        int i10 = net.one97.paytm.upi.Gyx10a.mandate_redirect_header;
        String str = this.mMerchantName;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMerchantName");
            str = null;
        }
        textView.setText(getString(i10, str));
        long jK85yoboL = UpiGTMLoader.pv6OM().k85yoboL();
        if (jK85yoboL != -1) {
            AliKj1I aliKj1I3 = this.mMerchantRedirectBottomSheetBinding;
            if (aliKj1I3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMerchantRedirectBottomSheetBinding");
                aliKj1I3 = null;
            }
            TextView textView2 = aliKj1I3.i2VlO;
            int i11 = net.one97.paytm.upi.Gyx10a.mandate_redirect_subheading;
            String str2 = this.mMerchantName;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMerchantName");
                str2 = null;
            }
            String string = getString(i11, str2, String.valueOf(jK85yoboL / 1000.0d));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            textView2.setText(ExtensionsKt.f4bPf(string));
            AliKj1I aliKj1I4 = this.mMerchantRedirectBottomSheetBinding;
            if (aliKj1I4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMerchantRedirectBottomSheetBinding");
                aliKj1I4 = null;
            }
            Button btBack = aliKj1I4.vo5p9AUA;
            Intrinsics.checkNotNullExpressionValue(btBack, "btBack");
            ZKBAd.eszJ2B0a(btBack);
            sxFvHXY(jK85yoboL);
        } else {
            AliKj1I aliKj1I5 = this.mMerchantRedirectBottomSheetBinding;
            if (aliKj1I5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMerchantRedirectBottomSheetBinding");
                aliKj1I5 = null;
            }
            TextView textView3 = aliKj1I5.i2VlO;
            int i12 = net.one97.paytm.upi.Gyx10a.mandate_redirect_subheading_without_time;
            String str3 = this.mMerchantName;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMerchantName");
                str3 = null;
            }
            String string2 = getString(i12, str3);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            textView3.setText(ExtensionsKt.f4bPf(string2));
            AliKj1I aliKj1I6 = this.mMerchantRedirectBottomSheetBinding;
            if (aliKj1I6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMerchantRedirectBottomSheetBinding");
                aliKj1I6 = null;
            }
            Button btBack2 = aliKj1I6.vo5p9AUA;
            Intrinsics.checkNotNullExpressionValue(btBack2, "btBack");
            ZKBAd.eszJ2B0a(btBack2);
        }
        AliKj1I aliKj1I7 = this.mMerchantRedirectBottomSheetBinding;
        if (aliKj1I7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMerchantRedirectBottomSheetBinding");
            aliKj1I7 = null;
        }
        aliKj1I7.gmzPK.setOnClickListener(new View.OnClickListener() { // from class: Xo.NUIvmoc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AXWzg4r.yhZm6(this.njNibPNp, view);
            }
        });
        AliKj1I aliKj1I8 = this.mMerchantRedirectBottomSheetBinding;
        if (aliKj1I8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMerchantRedirectBottomSheetBinding");
        } else {
            aliKj1I2 = aliKj1I8;
        }
        aliKj1I2.vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: Xo.O5Z56VT6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AXWzg4r.ncaY0ovd(this.njNibPNp, view);
            }
        });
    }

    public static final void ncaY0ovd(AXWzg4r aXWzg4r, View view) {
        aXWzg4r.zQo6G();
        aXWzg4r.dismissSheet();
    }

    public static final void yhZm6(AXWzg4r aXWzg4r, View view) {
        aXWzg4r.zQo6G();
        aXWzg4r.dismissSheet();
    }

    private final void zQo6G() {
        CountDownTimer countDownTimer = this.mCountDownTimer;
        if (countDownTimer != null) {
            if (countDownTimer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCountDownTimer");
                countDownTimer = null;
            }
            countDownTimer.cancel();
        }
    }

    public final void awwDYus(String merchantName) {
        Intrinsics.checkNotNullParameter(merchantName, "merchantName");
        this.mMerchantName = merchantName;
    }

    public final void eYV4OT() {
        AliKj1I aliKj1I = this.mMerchantRedirectBottomSheetBinding;
        AliKj1I aliKj1I2 = null;
        if (aliKj1I == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMerchantRedirectBottomSheetBinding");
            aliKj1I = null;
        }
        aliKj1I.xINpNt2d.setVisibility(0);
        AliKj1I aliKj1I3 = this.mMerchantRedirectBottomSheetBinding;
        if (aliKj1I3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMerchantRedirectBottomSheetBinding");
            aliKj1I3 = null;
        }
        aliKj1I3.xINpNt2d.setAnimation(net.one97.paytm.upi.VI3TfJlk.app_redirection);
        AliKj1I aliKj1I4 = this.mMerchantRedirectBottomSheetBinding;
        if (aliKj1I4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMerchantRedirectBottomSheetBinding");
            aliKj1I4 = null;
        }
        aliKj1I4.xINpNt2d.setRepeatCount(-1);
        AliKj1I aliKj1I5 = this.mMerchantRedirectBottomSheetBinding;
        if (aliKj1I5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMerchantRedirectBottomSheetBinding");
        } else {
            aliKj1I2 = aliKj1I5;
        }
        aliKj1I2.xINpNt2d.playAnimation();
    }

    public final void kizXFy(FragmentManager manager, String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (manager != null) {
            show(manager, tag);
        }
    }

    public final void nZA6mbkU(DialogInterface.OnDismissListener dismissListener) {
        Intrinsics.checkNotNullParameter(dismissListener, "dismissListener");
        this.dismissCallBackListner = dismissListener;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onDestroyView() {
        zQo6G();
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        zQo6G();
        super.onDismiss(dialog);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.mMerchantRedirectBottomSheetBinding = AliKj1I.eszJ2B0a(view);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(false);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCanceledOnTouchOutside(false);
        }
        initViews();
    }

    public final void sxFvHXY(long timeToStart) {
        if (this.mCountDownTimer == null) {
            MY3jR mY3jR = new MY3jR(timeToStart, this);
            this.mCountDownTimer = mY3jR;
            mY3jR.start();
        }
    }

    @Override // Sj.AAnYcst
    public int wPmIc() {
        return net.one97.paytm.upi.SFMiYa.fragment_merchant_redirect_bottom_sheet;
    }

    public final void xdu68(long timer) {
        AliKj1I aliKj1I = this.mMerchantRedirectBottomSheetBinding;
        if (aliKj1I == null || this.mMerchantName == null) {
            return;
        }
        String str = null;
        if (aliKj1I == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMerchantRedirectBottomSheetBinding");
            aliKj1I = null;
        }
        TextView textView = aliKj1I.i2VlO;
        int i10 = net.one97.paytm.upi.Gyx10a.mandate_redirect_subheading;
        String str2 = this.mMerchantName;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMerchantName");
        } else {
            str = str2;
        }
        String string = getString(i10, str, String.valueOf(timer));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        textView.setText(ExtensionsKt.f4bPf(string));
    }
}
