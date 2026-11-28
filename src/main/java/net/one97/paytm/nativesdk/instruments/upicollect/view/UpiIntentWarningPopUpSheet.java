package net.one97.paytm.nativesdk.instruments.upicollect.view;

import android.view.View;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0002\u0011\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\u0013"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/upicollect/view/UpiIntentWarningPopUpSheet;", "Lnet/one97/paytm/nativesdk/orflow/BaseBottomSheetDialogFragment;", "<init>", "()V", "cancelButton", "Landroid/widget/TextView;", "getCancelButton", "()Landroid/widget/TextView;", "setCancelButton", "(Landroid/widget/TextView;)V", "proceedButton", "getProceedButton", "setProceedButton", "getLayoutId", "", "initView", "", "Companion", "UpiIntentWarningPopUp", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiIntentWarningPopUpSheet extends BaseBottomSheetDialogFragment {
    private static UpiIntentWarningPopUp listener;
    public TextView cancelButton;
    public TextView proceedButton;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005H\u0007R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/upicollect/view/UpiIntentWarningPopUpSheet$Companion;", "", "<init>", "()V", "listener", "Lnet/one97/paytm/nativesdk/instruments/upicollect/view/UpiIntentWarningPopUpSheet$UpiIntentWarningPopUp;", "getListener", "()Lnet/one97/paytm/nativesdk/instruments/upicollect/view/UpiIntentWarningPopUpSheet$UpiIntentWarningPopUp;", "setListener", "(Lnet/one97/paytm/nativesdk/instruments/upicollect/view/UpiIntentWarningPopUpSheet$UpiIntentWarningPopUp;)V", "getInstance", "Lnet/one97/paytm/nativesdk/instruments/upicollect/view/UpiIntentWarningPopUpSheet;", "upiIntentWarningPopUp", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final UpiIntentWarningPopUpSheet getInstance(UpiIntentWarningPopUp upiIntentWarningPopUp) {
            Intrinsics.checkNotNullParameter(upiIntentWarningPopUp, "upiIntentWarningPopUp");
            UpiIntentWarningPopUpSheet upiIntentWarningPopUpSheet = new UpiIntentWarningPopUpSheet();
            setListener(upiIntentWarningPopUp);
            return upiIntentWarningPopUpSheet;
        }

        public final UpiIntentWarningPopUp getListener() {
            return UpiIntentWarningPopUpSheet.listener;
        }

        public final void setListener(UpiIntentWarningPopUp upiIntentWarningPopUp) {
            UpiIntentWarningPopUpSheet.listener = upiIntentWarningPopUp;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/upicollect/view/UpiIntentWarningPopUpSheet$UpiIntentWarningPopUp;", "", SFMiYa.PUSH_GOLD_PROCEED, "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface UpiIntentWarningPopUp {
        void proceed();
    }

    @JvmStatic
    public static final UpiIntentWarningPopUpSheet getInstance(UpiIntentWarningPopUp upiIntentWarningPopUp) {
        return INSTANCE.getInstance(upiIntentWarningPopUp);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(UpiIntentWarningPopUpSheet upiIntentWarningPopUpSheet, View view) {
        UpiIntentWarningPopUp upiIntentWarningPopUp = listener;
        if (upiIntentWarningPopUp != null) {
            upiIntentWarningPopUp.proceed();
        }
        upiIntentWarningPopUpSheet.dismissAllowingStateLoss();
    }

    public final TextView getCancelButton() {
        TextView textView = this.cancelButton;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cancelButton");
        return null;
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public int getLayoutId() {
        return R.layout.upi_warning_pop_up_sheet;
    }

    public final TextView getProceedButton() {
        TextView textView = this.proceedButton;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("proceedButton");
        return null;
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public void initView() {
        setCancelButton((TextView) getMView().findViewById(R.id.bt_cancel));
        setProceedButton((TextView) getMView().findViewById(R.id.bt_proceed));
        getCancelButton().setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.upicollect.view.GU39Hcg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.dismissAllowingStateLoss();
            }
        });
        getProceedButton().setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.upicollect.view.HicDZW
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UpiIntentWarningPopUpSheet.initView$lambda$1(this.njNibPNp, view);
            }
        });
    }

    public final void setCancelButton(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.cancelButton = textView;
    }

    public final void setProceedButton(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.proceedButton = textView;
    }
}
