package M8;

import android.content.Context;
import androidx.compose.ui.platform.ComposeView;
import com.paytmbank.ppssdk.R0;
import com.paytmbank.ppssdk.model.BankPPSCTA;
import com.paytmbank.ppssdk.model.BankPPSPostTransactionUIDataModel;
import com.paytmbank.ppssdk.util.BankMTPpsConstants;
import com.paytmbank.ppssdk.util.BankMTPpsUtils;
import com.paytmbank.ppssdk.view.fragments.BankPPSMinimalisticBottomSheetDialogFragment;
import com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnEventSharedViewModelBankPPS;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class Jg4Z0Io9 implements FgkUs1 {
    public final /* synthetic */ ComposeView aXYSYCVY;
    public final /* synthetic */ BankPPSPostTxnEventSharedViewModelBankPPS eLbhX59K;
    public final /* synthetic */ BankPPSMinimalisticBottomSheetDialogFragment eszJ2B0a;

    public Jg4Z0Io9(BankPPSMinimalisticBottomSheetDialogFragment bankPPSMinimalisticBottomSheetDialogFragment, ComposeView composeView, BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS) {
        this.eszJ2B0a = bankPPSMinimalisticBottomSheetDialogFragment;
        this.aXYSYCVY = composeView;
        this.eLbhX59K = bankPPSPostTxnEventSharedViewModelBankPPS;
    }

    public final void aXYSYCVY(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = this.eszJ2B0a.eventViewModel;
        if (bankPPSPostTxnEventSharedViewModelBankPPS != null) {
            bankPPSPostTxnEventSharedViewModelBankPPS.copyTextToClipBoard(info, true);
        }
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = this.eszJ2B0a.postUiModel;
        if (bankPPSPostTransactionUIDataModel != null) {
            bankPPSPostTransactionUIDataModel.getBankPPSTxnStatus();
        }
        BankPPSMinimalisticBottomSheetDialogFragment bankPPSMinimalisticBottomSheetDialogFragment = this.eszJ2B0a;
        ComposeView composeView = this.aXYSYCVY;
        if (bankPPSMinimalisticBottomSheetDialogFragment.analyticsViewModel != null) {
            Context context = composeView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel2 = bankPPSMinimalisticBottomSheetDialogFragment.postUiModel;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter("umn_copied", "eventDescription");
            Ctz0A ctz0AELbhX59K = new Ctz0A("umn_copied").eLbhX59K("event_action", "umn_copied").eLbhX59K("screenName", "mt_post_txn_screen_sdk");
            BankMTPpsUtils bankMTPpsUtils = BankMTPpsUtils.INSTANCE;
            ctz0AELbhX59K.eLbhX59K("event_category", bankMTPpsUtils.getEventCategory(bankPPSPostTransactionUIDataModel2)).eszJ2B0a(BankMTPpsConstants.INSTANCE.getVerticalName(bankPPSPostTransactionUIDataModel2 != null ? bankPPSPostTransactionUIDataModel2.getSource() : null)).aXYSYCVY(bankMTPpsUtils.getPaymentMode(bankPPSPostTransactionUIDataModel2), 1).aXYSYCVY(bankMTPpsUtils.getPaymentCategory(bankPPSPostTransactionUIDataModel2), 2).aXYSYCVY(bankMTPpsUtils.getPaymentStatus(bankPPSPostTransactionUIDataModel2), 3).aXYSYCVY(bankMTPpsUtils.getTxnType(bankPPSPostTransactionUIDataModel2), 4).aXYSYCVY(bankMTPpsUtils.getErrorCode(bankPPSPostTransactionUIDataModel2), 5);
        }
    }

    public final void eLbhX59K(String str, BankPPSCTA bankPPSCTA) {
        Intrinsics.checkNotNullParameter(bankPPSCTA, "bankPPSCTA");
        String deeplink = bankPPSCTA.getDeeplink();
        if (deeplink == null || deeplink.length() == 0) {
            eszJ2B0a();
            return;
        }
        if (!Intrinsics.areEqual(bankPPSCTA.getDeeplink(), "CHECK_BALANCE")) {
            BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = this.eszJ2B0a.postUiModel;
            if (bankPPSPostTransactionUIDataModel != null) {
                bankPPSPostTransactionUIDataModel.getBankPPSTxnStatus();
            }
            BankPPSMinimalisticBottomSheetDialogFragment bankPPSMinimalisticBottomSheetDialogFragment = this.eszJ2B0a;
            ComposeView composeView = this.aXYSYCVY;
            if (bankPPSMinimalisticBottomSheetDialogFragment.analyticsViewModel != null) {
                Context context = composeView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel2 = bankPPSMinimalisticBottomSheetDialogFragment.postUiModel;
                if (str == null) {
                    str = "bottomsheet_timeline_cta_clicked";
                }
                R0.pRC4y(bankPPSCTA, context, bankPPSPostTransactionUIDataModel2, str);
            }
            this.eLbhX59K.ctaClicked(bankPPSCTA);
            return;
        }
        bankPPSCTA.toString();
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel3 = this.eszJ2B0a.postUiModel;
        if (bankPPSPostTransactionUIDataModel3 != null) {
            bankPPSPostTransactionUIDataModel3.getBankPPSTxnStatus();
        }
        BankPPSMinimalisticBottomSheetDialogFragment bankPPSMinimalisticBottomSheetDialogFragment2 = this.eszJ2B0a;
        ComposeView composeView2 = this.aXYSYCVY;
        if (bankPPSMinimalisticBottomSheetDialogFragment2.analyticsViewModel != null) {
            Context context2 = composeView2.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            R0.pRC4y(bankPPSCTA, context2, bankPPSMinimalisticBottomSheetDialogFragment2.postUiModel, "bottomsheet_timeline_cta_clicked");
        }
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = this.eszJ2B0a.eventViewModel;
        if (bankPPSPostTxnEventSharedViewModelBankPPS != null) {
            bankPPSPostTxnEventSharedViewModelBankPPS.ctaClicked(bankPPSCTA);
        }
    }

    public final void eszJ2B0a() {
        if (this.eszJ2B0a.analyticsViewModel != null) {
            Context context = this.aXYSYCVY.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = this.eszJ2B0a.postUiModel;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter("bottomsheet_close_clicked", "eventDescription");
            Ctz0A ctz0AEszJ2B0a = new Ctz0A("bottomsheet_close_clicked").eLbhX59K("event_action", "bottomsheet_close_clicked").eLbhX59K("screenName", "mt_post_txn_screen_sdk").eszJ2B0a(BankMTPpsConstants.INSTANCE.getVerticalName(bankPPSPostTransactionUIDataModel != null ? bankPPSPostTransactionUIDataModel.getSource() : null));
            BankMTPpsUtils bankMTPpsUtils = BankMTPpsUtils.INSTANCE;
            ctz0AEszJ2B0a.eLbhX59K("event_category", bankMTPpsUtils.getEventCategory(bankPPSPostTransactionUIDataModel)).aXYSYCVY(bankMTPpsUtils.getPaymentMode(bankPPSPostTransactionUIDataModel), 1).aXYSYCVY(bankMTPpsUtils.getPaymentCategory(bankPPSPostTransactionUIDataModel), 2).aXYSYCVY(bankMTPpsUtils.getPaymentStatus(bankPPSPostTransactionUIDataModel), 3).aXYSYCVY(bankMTPpsUtils.getTxnType(bankPPSPostTransactionUIDataModel), 4).aXYSYCVY(bankMTPpsUtils.getErrorCode(bankPPSPostTransactionUIDataModel), 5);
        }
        this.eszJ2B0a.dismiss();
    }
}
