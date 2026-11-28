package Lc;

import Kc.GU39Hcg;
import Kc.JQAVH;
import Kc.W7Cnq5;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.CompoundButton;
import androidx.fragment.app.VVpVRy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.design.element.PaytmButton;
import net.one97.paytm.design.element.PaytmCheckBox;
import net.one97.paytm.design.element.PaytmTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0007\u0018\u0000 Q2\u00020\u0001:\u0001RB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J'\u0010\r\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0011J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u0011J\u0015\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\t¢\u0006\u0004\b\u001c\u0010\u0011J\u0015\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\t¢\u0006\u0004\b\u001d\u0010\u0011J\u001d\u0010 \u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u000b¢\u0006\u0004\b \u0010!J\u001d\u0010#\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u000b¢\u0006\u0004\b#\u0010!J\r\u0010%\u001a\u00020$¢\u0006\u0004\b%\u0010&J\u001b\u0010)\u001a\u00020\u00042\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040'¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u0004¢\u0006\u0004\b+\u0010\u0003R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00105\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00102R\u0016\u00107\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00102R\u0016\u0010;\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010>\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010@\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010=R\u0016\u0010B\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010=R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010F\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010=R\u0018\u0010\"\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010DR\u0016\u0010I\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010=R\u0016\u0010L\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010N\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010KR\u0016\u0010P\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010K¨\u0006S"}, d2 = {"LLc/RFQ3AA8;", "Landroidx/fragment/app/VVpVRy;", "<init>", "()V", "", "initUI", "nZA6mbkU", "", "whichButton", "", "text", "Landroid/view/View$OnClickListener;", "listener", "wPmIc", "(ILjava/lang/CharSequence;Landroid/view/View$OnClickListener;)V", "titleText", "eKMa02P", "(Ljava/lang/CharSequence;)V", "messageText", "zECWbFJ", "dxmdhl6", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "value", "kizXFy", "oBgel", "oXxpXY", "", "positiveButtonClickListener", "ncaY0ovd", "(Ljava/lang/String;Landroid/view/View$OnClickListener;)V", "negativeButtonClickListener", "tGEOvI2", "", "lF33E", "()Z", "Lkotlin/Function0;", "onDismissListener", "zQo6G", "(Lkotlin/jvm/functions/Function0;)V", "mEx3H", "Lnet/one97/paytm/design/element/PaytmButton;", "njNibPNp", "Lnet/one97/paytm/design/element/PaytmButton;", "btnPositive", "Lnet/one97/paytm/design/element/PaytmTextView;", "vo5p9AUA", "Lnet/one97/paytm/design/element/PaytmTextView;", "btnNegative", "gmzPK", "titleTextView", "zYD7SXW6", "messageTextView", "Lnet/one97/paytm/design/element/PaytmCheckBox;", "xINpNt2d", "Lnet/one97/paytm/design/element/PaytmCheckBox;", "checkBox", "fdmP9GD", "Ljava/lang/CharSequence;", "title", "vskcqLTQ", "message", "pz7TsV", "positiveButtonText", "dNE3s", "Landroid/view/View$OnClickListener;", "i2VlO", "negativeButtonText", "zigsCJW", "ca3iT", "checkBoxLableText", "bBHqyf", "Z", "shouldHideTitle", "xnFvJEz", "shouldHideMessage", "cOkM2", "isCheckboxChecked", "sRtu3PUY", "MY3jR", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RFQ3AA8 extends VVpVRy {
    public static final int ytgMq = 8;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public boolean shouldHideTitle;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public View.OnClickListener positiveButtonClickListener;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public PaytmTextView titleTextView;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public PaytmButton btnPositive;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public PaytmTextView btnNegative;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public PaytmCheckBox checkBox;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public boolean shouldHideMessage;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public PaytmTextView messageTextView;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public View.OnClickListener negativeButtonClickListener;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public CharSequence title = "";

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public CharSequence message = "";

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public CharSequence positiveButtonText = "";

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public CharSequence negativeButtonText = "";

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public CharSequence checkBoxLableText = "";

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public boolean isCheckboxChecked = true;

    public static final void awwDYus(RFQ3AA8 rfq3aa8, CompoundButton compoundButton, boolean z10) {
        rfq3aa8.isCheckboxChecked = z10;
    }

    private final void dxmdhl6(CharSequence text) {
        PaytmCheckBox paytmCheckBox = this.checkBox;
        if (paytmCheckBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checkBox");
            paytmCheckBox = null;
        }
        paytmCheckBox.setText(text);
    }

    private final void eKMa02P(CharSequence titleText) {
        PaytmTextView paytmTextView = null;
        if (this.shouldHideTitle) {
            PaytmTextView paytmTextView2 = this.titleTextView;
            if (paytmTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleTextView");
            } else {
                paytmTextView = paytmTextView2;
            }
            paytmTextView.setVisibility(8);
            return;
        }
        PaytmTextView paytmTextView3 = this.titleTextView;
        if (paytmTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleTextView");
        } else {
            paytmTextView = paytmTextView3;
        }
        if (TextUtils.isEmpty(titleText)) {
            titleText = getString(JQAVH.alert);
            Intrinsics.checkNotNull(titleText);
        }
        paytmTextView.setText(titleText);
    }

    private final void initUI() {
        if (this.checkBoxLableText.length() > 0) {
            nZA6mbkU();
        } else {
            eKMa02P(this.title);
        }
        zECWbFJ(this.message);
        View.OnClickListener onClickListener = this.positiveButtonClickListener;
        if (onClickListener != null && this.positiveButtonText.length() > 0) {
            wPmIc(-1, this.positiveButtonText, onClickListener);
        }
        View.OnClickListener onClickListener2 = this.negativeButtonClickListener;
        if (onClickListener2 == null || this.negativeButtonText.length() <= 0) {
            return;
        }
        wPmIc(-2, this.negativeButtonText, onClickListener2);
    }

    private final void nZA6mbkU() {
        PaytmTextView paytmTextView = this.titleTextView;
        PaytmCheckBox paytmCheckBox = null;
        if (paytmTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleTextView");
            paytmTextView = null;
        }
        paytmTextView.setVisibility(8);
        dxmdhl6(this.checkBoxLableText);
        PaytmCheckBox paytmCheckBox2 = this.checkBox;
        if (paytmCheckBox2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checkBox");
            paytmCheckBox2 = null;
        }
        paytmCheckBox2.setVisibility(0);
        PaytmCheckBox paytmCheckBox3 = this.checkBox;
        if (paytmCheckBox3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checkBox");
        } else {
            paytmCheckBox = paytmCheckBox3;
        }
        paytmCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: Lc.MY3jR
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                RFQ3AA8.awwDYus(this.njNibPNp, compoundButton, z10);
            }
        });
    }

    private final void wPmIc(int whichButton, CharSequence text, View.OnClickListener listener) {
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

    public static final void yhZm6(Function0 function0, DialogInterface dialogInterface) {
        function0.invoke();
    }

    private final void zECWbFJ(CharSequence messageText) {
        PaytmTextView paytmTextView = null;
        if (this.shouldHideMessage || (messageText.length() == 0)) {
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
        } else {
            paytmTextView = paytmTextView3;
        }
        paytmTextView.setText(messageText);
    }

    public final void kizXFy(CharSequence value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.title = value;
    }

    /* JADX INFO: renamed from: lF33E, reason: from getter */
    public final boolean getIsCheckboxChecked() {
        return this.isCheckboxChecked;
    }

    public final void mEx3H() {
        this.shouldHideTitle = true;
    }

    public final void ncaY0ovd(String value, View.OnClickListener positiveButtonClickListener) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(positiveButtonClickListener, "positiveButtonClickListener");
        this.positiveButtonText = value;
        this.positiveButtonClickListener = positiveButtonClickListener;
    }

    public final void oBgel(CharSequence value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.message = value;
    }

    public final void oXxpXY(CharSequence value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.checkBoxLableText = value;
    }

    @Override // androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ContextThemeWrapper contextThemeWrapperELbhX59K = Uc.AAnYcst.eLbhX59K(contextRequireContext);
        androidx.appcompat.app.AAnYcst.MY3jR mY3jR = new androidx.appcompat.app.AAnYcst.MY3jR(contextThemeWrapperELbhX59K);
        View viewInflate = LayoutInflater.from(contextThemeWrapperELbhX59K).inflate(GU39Hcg.layout_paytm_alert_dialog, (ViewGroup) null);
        this.btnPositive = (PaytmButton) viewInflate.findViewById(W7Cnq5.paytm_alert_dialog_btn_positive);
        this.btnNegative = (PaytmTextView) viewInflate.findViewById(W7Cnq5.paytm_alert_dialog_btn_negative);
        this.titleTextView = (PaytmTextView) viewInflate.findViewById(W7Cnq5.paytm_alert_dialog_title);
        this.messageTextView = (PaytmTextView) viewInflate.findViewById(W7Cnq5.paytm_alert_dialog_message);
        this.checkBox = (PaytmCheckBox) viewInflate.findViewById(W7Cnq5.paytm_alert_dialog_checkbox);
        initUI();
        mY3jR.setView(viewInflate);
        androidx.appcompat.app.AAnYcst aAnYcstCreate = mY3jR.create();
        Intrinsics.checkNotNullExpressionValue(aAnYcstCreate, "create(...)");
        aAnYcstCreate.requestWindowFeature(1);
        Window window = aAnYcstCreate.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        return aAnYcstCreate;
    }

    public final void tGEOvI2(String value, View.OnClickListener negativeButtonClickListener) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(negativeButtonClickListener, "negativeButtonClickListener");
        this.negativeButtonText = value;
        this.negativeButtonClickListener = negativeButtonClickListener;
    }

    public final void zQo6G(final Function0 onDismissListener) {
        Intrinsics.checkNotNullParameter(onDismissListener, "onDismissListener");
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: Lc.AAnYcst
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    RFQ3AA8.yhZm6(onDismissListener, dialogInterface);
                }
            });
        }
    }
}
