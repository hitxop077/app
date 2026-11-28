package net.one97.paytm.nativesdk.instruments.debitCreditcard.view;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001d\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u0014X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001f"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/CoFTConsentPopUpSheet;", "Lnet/one97/paytm/nativesdk/orflow/BaseBottomSheetDialogFragment;", "<init>", "()V", "closeButton", "Landroid/widget/ImageView;", "getCloseButton", "()Landroid/widget/ImageView;", "setCloseButton", "(Landroid/widget/ImageView;)V", "agreeButton", "Landroid/widget/Button;", "getAgreeButton", "()Landroid/widget/Button;", "setAgreeButton", "(Landroid/widget/Button;)V", "doLaterButton", "getDoLaterButton", "setDoLaterButton", "saveCardTitleText", "Landroid/widget/TextView;", "getSaveCardTitleText", "()Landroid/widget/TextView;", "setSaveCardTitleText", "(Landroid/widget/TextView;)V", "getLayoutId", "", "initView", "", "Companion", "ICoFTConsentPopUp", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CoFTConsentPopUpSheet extends BaseBottomSheetDialogFragment {
    private static ICoFTConsentPopUp coFTConsentPopUp;
    public Button agreeButton;
    public ImageView closeButton;
    public Button doLaterButton;
    public TextView saveCardTitleText;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static boolean onClickingKnowMore = true;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0005H\u0007R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/CoFTConsentPopUpSheet$Companion;", "", "<init>", "()V", "coFTConsentPopUp", "Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/CoFTConsentPopUpSheet$ICoFTConsentPopUp;", "getCoFTConsentPopUp", "()Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/CoFTConsentPopUpSheet$ICoFTConsentPopUp;", "setCoFTConsentPopUp", "(Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/CoFTConsentPopUpSheet$ICoFTConsentPopUp;)V", "onClickingKnowMore", "", "getOnClickingKnowMore", "()Z", "setOnClickingKnowMore", "(Z)V", "getInstance", "Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/CoFTConsentPopUpSheet;", "knowMoreClicked", "coftConsentPopUp", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ICoFTConsentPopUp getCoFTConsentPopUp() {
            return CoFTConsentPopUpSheet.coFTConsentPopUp;
        }

        @JvmStatic
        public final CoFTConsentPopUpSheet getInstance(boolean knowMoreClicked, ICoFTConsentPopUp coftConsentPopUp) {
            Intrinsics.checkNotNullParameter(coftConsentPopUp, "coftConsentPopUp");
            CoFTConsentPopUpSheet coFTConsentPopUpSheet = new CoFTConsentPopUpSheet();
            setOnClickingKnowMore(knowMoreClicked);
            setCoFTConsentPopUp(coftConsentPopUp);
            return coFTConsentPopUpSheet;
        }

        public final boolean getOnClickingKnowMore() {
            return CoFTConsentPopUpSheet.onClickingKnowMore;
        }

        public final void setCoFTConsentPopUp(ICoFTConsentPopUp iCoFTConsentPopUp) {
            CoFTConsentPopUpSheet.coFTConsentPopUp = iCoFTConsentPopUp;
        }

        public final void setOnClickingKnowMore(boolean z10) {
            CoFTConsentPopUpSheet.onClickingKnowMore = z10;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/CoFTConsentPopUpSheet$ICoFTConsentPopUp;", "", "doItLater", "", "acceptProceedToPay", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface ICoFTConsentPopUp {
        void acceptProceedToPay();

        void doItLater();
    }

    @JvmStatic
    public static final CoFTConsentPopUpSheet getInstance(boolean z10, ICoFTConsentPopUp iCoFTConsentPopUp) {
        return INSTANCE.getInstance(z10, iCoFTConsentPopUp);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$0(CoFTConsentPopUpSheet coFTConsentPopUpSheet, View view) {
        AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEvents(SDKConstants.SAVED_CARDS_CHECKOUT, SDKConstants.COFT_USER_CONSENT_POPUP, SDKConstants.USER_MINIMIZES_POPUP));
        coFTConsentPopUpSheet.dismissAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(CoFTConsentPopUpSheet coFTConsentPopUpSheet, View view) {
        ICoFTConsentPopUp iCoFTConsentPopUp = coFTConsentPopUp;
        if (iCoFTConsentPopUp != null) {
            iCoFTConsentPopUp.doItLater();
        }
        coFTConsentPopUpSheet.dismissAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$2(CoFTConsentPopUpSheet coFTConsentPopUpSheet, View view) {
        ICoFTConsentPopUp iCoFTConsentPopUp = coFTConsentPopUp;
        if (iCoFTConsentPopUp != null) {
            iCoFTConsentPopUp.acceptProceedToPay();
        }
        coFTConsentPopUpSheet.dismissAllowingStateLoss();
    }

    public final Button getAgreeButton() {
        Button button = this.agreeButton;
        if (button != null) {
            return button;
        }
        Intrinsics.throwUninitializedPropertyAccessException("agreeButton");
        return null;
    }

    public final ImageView getCloseButton() {
        ImageView imageView = this.closeButton;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("closeButton");
        return null;
    }

    public final Button getDoLaterButton() {
        Button button = this.doLaterButton;
        if (button != null) {
            return button;
        }
        Intrinsics.throwUninitializedPropertyAccessException("doLaterButton");
        return null;
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public int getLayoutId() {
        return R.layout.coft_consent_pop_up_sheet;
    }

    public final TextView getSaveCardTitleText() {
        TextView textView = this.saveCardTitleText;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("saveCardTitleText");
        return null;
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public void initView() {
        setCloseButton((ImageView) getMView().findViewById(R.id.iv_cross_logo));
        ImageView closeButton = getCloseButton();
        Context context = getContext();
        closeButton.setContentDescription(context != null ? context.getString(R.string.pg_close_popup_bottomsheet) : null);
        setDoLaterButton((Button) getMView().findViewById(R.id.bt_i_do_it_later));
        setAgreeButton((Button) getMView().findViewById(R.id.bt_agree_proceed_to_pay));
        setSaveCardTitleText((TextView) getMView().findViewById(R.id.tv_save_card_title));
        if (onClickingKnowMore) {
            getDoLaterButton().setVisibility(8);
            getAgreeButton().setVisibility(8);
            getSaveCardTitleText().setText(getString(R.string.pg_coft_your_saved_card_payment_secured));
        }
        getCloseButton().setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.GU39Hcg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CoFTConsentPopUpSheet.initView$lambda$0(this.njNibPNp, view);
            }
        });
        getDoLaterButton().setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.HicDZW
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CoFTConsentPopUpSheet.initView$lambda$1(this.njNibPNp, view);
            }
        });
        getAgreeButton().setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.JQAVH
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CoFTConsentPopUpSheet.initView$lambda$2(this.njNibPNp, view);
            }
        });
    }

    public final void setAgreeButton(Button button) {
        Intrinsics.checkNotNullParameter(button, "<set-?>");
        this.agreeButton = button;
    }

    public final void setCloseButton(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.closeButton = imageView;
    }

    public final void setDoLaterButton(Button button) {
        Intrinsics.checkNotNullParameter(button, "<set-?>");
        this.doLaterButton = button;
    }

    public final void setSaveCardTitleText(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.saveCardTitleText = textView;
    }
}
