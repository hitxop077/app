package net.one97.paytm.design.element;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0007\u0018\u0000 g2\u00020\u0001:\u0001hB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J-\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001d\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001e\u0010\u001cJ\u001d\u0010\"\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u001d\u0010%\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020 ¢\u0006\u0004\b%\u0010#J\r\u0010'\u001a\u00020&¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\u00042\b\b\u0001\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,J\u001b\u0010/\u001a\u00020\u00042\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00040-¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0004H\u0002¢\u0006\u0004\b1\u0010\u0003J'\u00105\u001a\u00020\u00042\u0006\u00102\u001a\u00020)2\u0006\u00103\u001a\u00020\u00192\u0006\u00104\u001a\u00020 H\u0002¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\u00042\u0006\u00107\u001a\u00020\u0019H\u0002¢\u0006\u0004\b8\u0010\u001cJ\u0017\u0010:\u001a\u00020\u00042\u0006\u00109\u001a\u00020\u0019H\u0002¢\u0006\u0004\b:\u0010\u001cJ\u0017\u0010;\u001a\u00020\u00042\u0006\u00103\u001a\u00020\u0019H\u0002¢\u0006\u0004\b;\u0010\u001cJ\u000f\u0010<\u001a\u00020\u0004H\u0002¢\u0006\u0004\b<\u0010\u0003R\u0016\u0010@\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010D\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010F\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010CR\u0016\u0010H\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010CR\u0016\u0010L\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010P\u001a\u00020M8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010S\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010U\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010RR\u0016\u0010W\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010RR\u0018\u0010!\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010[\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010RR\u0018\u0010$\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010YR\u0016\u0010^\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010RR\u0016\u0010a\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u001e\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0018\u0010f\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bd\u0010e¨\u0006i"}, d2 = {"Lnet/one97/paytm/design/element/VaiTyLF;", "Lnet/one97/paytm/design/element/SUkpKn2;", "<init>", "()V", "", "initUI", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "onCreateDialog", "(Landroid/os/Bundle;)Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "", "value", "nZA6mbkU", "(Ljava/lang/CharSequence;)V", "zQo6G", "tGEOvI2", "", "Landroid/view/View$OnClickListener;", "positiveButtonClickListener", "eKMa02P", "(Ljava/lang/String;Landroid/view/View$OnClickListener;)V", "negativeButtonClickListener", "ncaY0ovd", "", "dxmdhl6", "()Z", "", "resId", "sxFvHXY", "(I)V", "Lkotlin/Function0;", "onDismissListener", "kizXFy", "(Lkotlin/jvm/functions/Function0;)V", "eYV4OT", "whichButton", "text", "listener", "oBgel", "(ILjava/lang/CharSequence;Landroid/view/View$OnClickListener;)V", "titleText", "awwDYus", "messageText", "yhZm6", "zECWbFJ", "cHqesYC", "Lnet/one97/paytm/design/element/PaytmButton;", "njNibPNp", "Lnet/one97/paytm/design/element/PaytmButton;", "btnPositive", "Lnet/one97/paytm/design/element/PaytmTextView;", "vo5p9AUA", "Lnet/one97/paytm/design/element/PaytmTextView;", "btnNegative", "gmzPK", "titleTextView", "zYD7SXW6", "messageTextView", "Lnet/one97/paytm/design/element/PaytmCheckBox;", "xINpNt2d", "Lnet/one97/paytm/design/element/PaytmCheckBox;", "checkBox", "Landroid/widget/ImageView;", "fdmP9GD", "Landroid/widget/ImageView;", "topIcon", "vskcqLTQ", "Ljava/lang/CharSequence;", "title", "pz7TsV", "message", "dNE3s", "positiveButtonText", "i2VlO", "Landroid/view/View$OnClickListener;", "zigsCJW", "negativeButtonText", "ca3iT", "bBHqyf", "checkBoxLableText", "xnFvJEz", "Z", "isCheckboxChecked", "cOkM2", "Lkotlin/jvm/functions/Function0;", "sRtu3PUY", "Ljava/lang/Integer;", "topIconResId", "ytgMq", "MY3jR", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VaiTyLF extends SUkpKn2 {

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public Function0 onDismissListener;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public View.OnClickListener negativeButtonClickListener;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public ImageView topIcon;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public PaytmTextView titleTextView;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public View.OnClickListener positiveButtonClickListener;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public PaytmButton btnPositive;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public Integer topIconResId;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public PaytmTextView btnNegative;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public PaytmCheckBox checkBox;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public boolean isCheckboxChecked;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public PaytmTextView messageTextView;
    public static final int lw3QOa = 8;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public CharSequence title = "";

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public CharSequence message = "";

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public CharSequence positiveButtonText = "";

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public CharSequence negativeButtonText = "";

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public CharSequence checkBoxLableText = "";

    private final void initUI() {
        ImageView imageView = null;
        if (this.checkBoxLableText.length() > 0) {
            eYV4OT();
        } else {
            PaytmCheckBox paytmCheckBox = this.checkBox;
            if (paytmCheckBox == null) {
                Intrinsics.throwUninitializedPropertyAccessException("checkBox");
                paytmCheckBox = null;
            }
            paytmCheckBox.setVisibility(8);
        }
        awwDYus(this.title);
        yhZm6(this.message);
        if (this.positiveButtonText.length() == 0) {
            PaytmButton paytmButton = this.btnPositive;
            if (paytmButton == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnPositive");
                paytmButton = null;
            }
            paytmButton.setVisibility(8);
        }
        if (this.negativeButtonText.length() == 0) {
            PaytmTextView paytmTextView = this.btnNegative;
            if (paytmTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnNegative");
                paytmTextView = null;
            }
            paytmTextView.setVisibility(8);
        }
        View.OnClickListener onClickListener = this.positiveButtonClickListener;
        if (onClickListener != null && this.positiveButtonText.length() > 0) {
            oBgel(-1, this.positiveButtonText, onClickListener);
        }
        View.OnClickListener onClickListener2 = this.negativeButtonClickListener;
        if (onClickListener2 != null && this.negativeButtonText.length() > 0) {
            oBgel(-2, this.negativeButtonText, onClickListener2);
        }
        Integer num = this.topIconResId;
        if (num != null) {
            int iIntValue = num.intValue();
            cHqesYC();
            ImageView imageView2 = this.topIcon;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topIcon");
                imageView2 = null;
            }
            imageView2.setImageResource(iIntValue);
            ImageView imageView3 = this.topIcon;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topIcon");
            } else {
                imageView = imageView3;
            }
            imageView.setVisibility(0);
        }
    }

    public static final void oXxpXY(VaiTyLF vaiTyLF, View view) {
        vaiTyLF.dismiss();
    }

    public static final void xdu68(VaiTyLF vaiTyLF, CompoundButton compoundButton, boolean z10) {
        vaiTyLF.isCheckboxChecked = z10;
    }

    public final void awwDYus(CharSequence titleText) {
        PaytmTextView paytmTextView = this.titleTextView;
        PaytmTextView paytmTextView2 = null;
        if (paytmTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleTextView");
            paytmTextView = null;
        }
        if (TextUtils.isEmpty(titleText)) {
            titleText = getString(Kc.JQAVH.alert);
            Intrinsics.checkNotNull(titleText);
        }
        paytmTextView.setText(titleText);
        if (this.topIconResId != null) {
            PaytmTextView paytmTextView3 = this.titleTextView;
            if (paytmTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleTextView");
            } else {
                paytmTextView2 = paytmTextView3;
            }
            paytmTextView2.setGravity(1);
        }
    }

    public final void cHqesYC() {
        View view = getView();
        ConstraintLayout constraintLayout = view != null ? (ConstraintLayout) view.findViewById(Kc.W7Cnq5.cl_topContainer) : null;
        if (constraintLayout != null) {
            androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8 = new androidx.constraintlayout.widget.RFQ3AA8();
            rfq3aa8.mTWLV(constraintLayout);
            if (this.topIconResId != null) {
                rfq3aa8.rtsRj(Kc.W7Cnq5.paytm_alert_dialog_title, 7, 0, 7);
            } else {
                rfq3aa8.rtsRj(Kc.W7Cnq5.paytm_alert_dialog_title, 7, Kc.W7Cnq5.icon_cross, 6);
            }
            rfq3aa8.rjljd6i(constraintLayout);
        }
    }

    /* JADX INFO: renamed from: dxmdhl6, reason: from getter */
    public final boolean getIsCheckboxChecked() {
        return this.isCheckboxChecked;
    }

    public final void eKMa02P(String value, View.OnClickListener positiveButtonClickListener) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(positiveButtonClickListener, "positiveButtonClickListener");
        this.positiveButtonText = value;
        this.positiveButtonClickListener = positiveButtonClickListener;
    }

    public final void eYV4OT() {
        zECWbFJ(this.checkBoxLableText);
        PaytmCheckBox paytmCheckBox = this.checkBox;
        PaytmCheckBox paytmCheckBox2 = null;
        if (paytmCheckBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checkBox");
            paytmCheckBox = null;
        }
        paytmCheckBox.setVisibility(0);
        PaytmCheckBox paytmCheckBox3 = this.checkBox;
        if (paytmCheckBox3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checkBox");
        } else {
            paytmCheckBox2 = paytmCheckBox3;
        }
        paytmCheckBox2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: net.one97.paytm.design.element.PNhZ1c
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                VaiTyLF.xdu68(this.njNibPNp, compoundButton, z10);
            }
        });
    }

    public final void kizXFy(Function0 onDismissListener) {
        Intrinsics.checkNotNullParameter(onDismissListener, "onDismissListener");
        this.onDismissListener = onDismissListener;
    }

    public final void nZA6mbkU(CharSequence value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.title = value;
    }

    public final void ncaY0ovd(String value, View.OnClickListener negativeButtonClickListener) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(negativeButtonClickListener, "negativeButtonClickListener");
        this.negativeButtonText = value;
        this.negativeButtonClickListener = negativeButtonClickListener;
    }

    public final void oBgel(int whichButton, CharSequence text, View.OnClickListener listener) {
        View view = null;
        if (whichButton == -2) {
            PaytmTextView paytmTextView = this.btnNegative;
            if (paytmTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnNegative");
                paytmTextView = null;
            }
            paytmTextView.setText(text);
            PaytmTextView paytmTextView2 = this.btnNegative;
            if (paytmTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnNegative");
                paytmTextView2 = null;
            }
            paytmTextView2.setOnClickListener(listener);
            PaytmTextView paytmTextView3 = this.btnNegative;
            if (paytmTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnNegative");
            } else {
                view = paytmTextView3;
            }
            view.setVisibility(0);
            return;
        }
        if (whichButton != -1) {
            return;
        }
        PaytmButton paytmButton = this.btnPositive;
        if (paytmButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnPositive");
            paytmButton = null;
        }
        paytmButton.setText(text);
        PaytmButton paytmButton2 = this.btnPositive;
        if (paytmButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnPositive");
            paytmButton2 = null;
        }
        paytmButton2.setOnClickListener(listener);
        PaytmButton paytmButton3 = this.btnPositive;
        if (paytmButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnPositive");
        } else {
            view = paytmButton3;
        }
        view.setVisibility(0);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return inflater.cloneInContext(Uc.AAnYcst.eLbhX59K(contextRequireContext)).inflate(Kc.GU39Hcg.paytm_consent_bottom_sheet, container, false);
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        Function0 function0 = this.onDismissListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.btnPositive = (PaytmButton) view.findViewById(Kc.W7Cnq5.paytm_alert_dialog_btn_positive);
        this.btnNegative = (PaytmTextView) view.findViewById(Kc.W7Cnq5.paytm_alert_dialog_btn_negative);
        this.titleTextView = (PaytmTextView) view.findViewById(Kc.W7Cnq5.paytm_alert_dialog_title);
        this.messageTextView = (PaytmTextView) view.findViewById(Kc.W7Cnq5.paytm_alert_dialog_message);
        this.checkBox = (PaytmCheckBox) view.findViewById(Kc.W7Cnq5.paytm_alert_dialog_checkbox);
        this.topIcon = (ImageView) view.findViewById(Kc.W7Cnq5.iv_topIcon);
        ((ImageView) view.findViewById(Kc.W7Cnq5.icon_cross)).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.design.element.FtRxP0tp
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VaiTyLF.oXxpXY(this.njNibPNp, view2);
            }
        });
        initUI();
    }

    public final void sxFvHXY(int resId) {
        this.topIconResId = Integer.valueOf(resId);
    }

    public final void tGEOvI2(CharSequence value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.checkBoxLableText = value;
    }

    public final void yhZm6(CharSequence messageText) {
        PaytmTextView paytmTextView = null;
        if (messageText.length() == 0) {
            PaytmTextView paytmTextView2 = this.messageTextView;
            if (paytmTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("messageTextView");
            } else {
                paytmTextView = paytmTextView2;
            }
            paytmTextView.setVisibility(8);
            return;
        }
        PaytmTextView paytmTextView3 = this.messageTextView;
        if (paytmTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageTextView");
            paytmTextView3 = null;
        }
        paytmTextView3.setText(messageText);
        PaytmTextView paytmTextView4 = this.messageTextView;
        if (paytmTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageTextView");
            paytmTextView4 = null;
        }
        paytmTextView4.setMovementMethod(LinkMovementMethod.getInstance());
        if (this.topIconResId != null) {
            PaytmTextView paytmTextView5 = this.messageTextView;
            if (paytmTextView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("messageTextView");
            } else {
                paytmTextView = paytmTextView5;
            }
            paytmTextView.setGravity(1);
        }
    }

    public final void zECWbFJ(CharSequence text) {
        PaytmCheckBox paytmCheckBox = this.checkBox;
        if (paytmCheckBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checkBox");
            paytmCheckBox = null;
        }
        paytmCheckBox.setText(text);
    }

    public final void zQo6G(CharSequence value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.message = value;
    }

    @Override // net.one97.paytm.design.element.SUkpKn2, com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public BottomSheetDialog onCreateDialog(Bundle savedInstanceState) {
        BottomSheetDialog bottomSheetDialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        bottomSheetDialogOnCreateDialog.setCanceledOnTouchOutside(false);
        return bottomSheetDialogOnCreateDialog;
    }
}
