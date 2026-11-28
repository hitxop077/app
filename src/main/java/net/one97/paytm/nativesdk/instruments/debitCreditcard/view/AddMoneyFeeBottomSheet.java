package net.one97.paytm.nativesdk.instruments.debitCreditcard.view;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u0000 '2\u00020\u0001:\u0002('B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u0015R\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010#R\u0018\u0010%\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010#R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010&¨\u0006)"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/AddMoneyFeeBottomSheet;", "Lsd/W7Cnq5;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "dialog", "", "style", "", "setupDialog", "(Landroid/app/Dialog;I)V", "Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/AddMoneyFeeBottomSheet$AddMoneyBottomSheetListener;", "listener", "setCallbackListener", "(Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/AddMoneyFeeBottomSheet$AddMoneyBottomSheetListener;)V", "Landroid/widget/TextView;", "tvTitle", "Landroid/widget/TextView;", "tvDesc", "tvBaseAmt", "tvChargesamt", "tvNetPayableAmt", "tvChargesText", "Landroid/widget/RelativeLayout;", "tvProceed", "Landroid/widget/RelativeLayout;", "Landroid/widget/ImageView;", "ivClose", "Landroid/widget/ImageView;", "", "feePercent", "Ljava/lang/String;", "riskReason", "payMode", "Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/AddMoneyFeeBottomSheet$AddMoneyBottomSheetListener;", "Companion", "AddMoneyBottomSheetListener", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AddMoneyFeeBottomSheet extends p562sd.W7Cnq5 {
    public static final String TAG = "AddMoneyFeeBottomSheet";
    private String feePercent;
    private ImageView ivClose;
    private AddMoneyBottomSheetListener listener;
    private String payMode;
    private String riskReason;
    private TextView tvBaseAmt;
    private TextView tvChargesText;
    private TextView tvChargesamt;
    private TextView tvDesc;
    private TextView tvNetPayableAmt;
    private RelativeLayout tvProceed;
    private TextView tvTitle;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/AddMoneyFeeBottomSheet$AddMoneyBottomSheetListener;", "", "onAddMoneyProceedClicked", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface AddMoneyBottomSheetListener {
        void onAddMoneyProceedClicked();
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/AddMoneyFeeBottomSheet$Companion;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "getInstance", "Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/AddMoneyFeeBottomSheet;", "feePercent", "reason", "payMode", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AddMoneyFeeBottomSheet getInstance(String feePercent, String reason, String payMode) {
            Intrinsics.checkNotNullParameter(feePercent, "feePercent");
            AddMoneyFeeBottomSheet addMoneyFeeBottomSheet = new AddMoneyFeeBottomSheet();
            Bundle bundle = new Bundle();
            bundle.putString(SDKConstants.KEY_RISK_CC_FEES, feePercent);
            bundle.putString(SDKConstants.KEY_RISK_REASON, reason);
            bundle.putString(SDKConstants.KEY_PAYMODE, payMode);
            addMoneyFeeBottomSheet.setArguments(bundle);
            return addMoneyFeeBottomSheet;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$0(DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        FrameLayout frameLayout = (FrameLayout) ((BottomSheetDialog) dialogInterface).findViewById(g13xi.W7Cnq5.design_bottom_sheet);
        Intrinsics.checkNotNull(frameLayout);
        BottomSheetBehavior.from(frameLayout).setState(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupDialog$lambda$2(AddMoneyFeeBottomSheet addMoneyFeeBottomSheet, View view) {
        AddMoneyBottomSheetListener addMoneyBottomSheetListener = addMoneyFeeBottomSheet.listener;
        if (addMoneyBottomSheetListener != null) {
            addMoneyBottomSheetListener.onAddMoneyProceedClicked();
        }
        addMoneyFeeBottomSheet.dismissAllowingStateLoss();
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.RFQ3AA8
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                AddMoneyFeeBottomSheet.onCreateDialog$lambda$0(dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    public final void setCallbackListener(AddMoneyBottomSheetListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    @Override // androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public void setupDialog(Dialog dialog, int style) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.setupDialog(dialog, style);
        TextView textView = null;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.fragment_add_money_fees, (ViewGroup) null, false);
        this.tvBaseAmt = (TextView) viewInflate.findViewById(R.id.tvBaseAmt);
        this.tvTitle = (TextView) viewInflate.findViewById(R.id.tvTitle);
        this.tvDesc = (TextView) viewInflate.findViewById(R.id.tvDesc);
        this.tvChargesamt = (TextView) viewInflate.findViewById(R.id.tvChargesAmt);
        this.tvNetPayableAmt = (TextView) viewInflate.findViewById(R.id.tvNetPayableAmt);
        this.tvProceed = (RelativeLayout) viewInflate.findViewById(R.id.tvProceed);
        this.tvChargesText = (TextView) viewInflate.findViewById(R.id.tvChargesText);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.ivClose);
        this.ivClose = imageView;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
            imageView = null;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.dismissAllowingStateLoss();
            }
        });
        RelativeLayout relativeLayout = this.tvProceed;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvProceed");
            relativeLayout = null;
        }
        relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddMoneyFeeBottomSheet.setupDialog$lambda$2(this.njNibPNp, view);
            }
        });
        Bundle arguments = getArguments();
        this.feePercent = arguments != null ? arguments.getString(SDKConstants.KEY_RISK_CC_FEES) : null;
        Bundle arguments2 = getArguments();
        this.riskReason = arguments2 != null ? arguments2.getString(SDKConstants.KEY_RISK_REASON) : null;
        Bundle arguments3 = getArguments();
        this.payMode = arguments3 != null ? arguments3.getString(SDKConstants.KEY_PAYMODE) : null;
        TextView textView2 = this.tvTitle;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            textView2 = null;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = getString(R.string.pg_add_money_risk_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{this.feePercent}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView2.setText(str);
        TextView textView3 = this.tvChargesText;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvChargesText");
            textView3 = null;
        }
        String string2 = getString(R.string.pg_add_money_charges);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{this.feePercent}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        textView3.setText(str2);
        String str3 = this.riskReason;
        if (str3 != null) {
            TextView textView4 = this.tvDesc;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvDesc");
                textView4 = null;
            }
            textView4.setText(str3);
        }
        String amount = MerchantBL.getMerchantInstance().getAmount();
        String riskConvenienceFeeAmount = DirectPaymentBL.getInstance().getRiskConvenienceFeeAmount(this.payMode);
        String strPriceWithDecimal = AmountFormatUtils.priceWithDecimal(amount);
        String strPriceWithDecimal2 = AmountFormatUtils.priceWithDecimal(riskConvenienceFeeAmount);
        TextView textView5 = this.tvBaseAmt;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvBaseAmt");
            textView5 = null;
        }
        int i10 = R.string.pg_nativesdk_amount;
        textView5.setText(getString(i10, strPriceWithDecimal));
        TextView textView6 = this.tvChargesamt;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvChargesamt");
            textView6 = null;
        }
        textView6.setText(getString(i10, strPriceWithDecimal2));
        String strPriceWithDecimal3 = AmountFormatUtils.priceWithDecimal(MerchantBL.getMerchantInstance().getWithoutDoubleAmount(AmountFormatUtils.parseDouble(amount) + AmountFormatUtils.parseDouble(riskConvenienceFeeAmount)));
        TextView textView7 = this.tvNetPayableAmt;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvNetPayableAmt");
        } else {
            textView = textView7;
        }
        textView.setText(getString(i10, strPriceWithDecimal3));
        dialog.setContentView(viewInflate);
        Object parent = viewInflate.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        ((View) parent).setBackgroundResource(R.drawable.native_top_round_corner);
    }
}
