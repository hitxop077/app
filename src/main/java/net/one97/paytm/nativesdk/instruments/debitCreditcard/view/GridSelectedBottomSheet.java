package net.one97.paytm.nativesdk.instruments.debitCreditcard.view;

import android.animation.LayoutTransition;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.UvR31Td;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ConvenienceFeeController;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.PayMethodType;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.bank_mandate.view.BankMandateView;
import net.one97.paytm.nativesdk.common.view.proceedButton.InstrumentProceedButton;
import net.one97.paytm.nativesdk.common.view.proceedButton.ProceedButtonViewModel;
import net.one97.paytm.nativesdk.databinding.GridBottomsheetBinding;
import net.one97.paytm.nativesdk.instruments.PaytmBaseView;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.viewmodel.GridBottomSheetViewModel;
import net.one97.paytm.nativesdk.instruments.emi.view.EmiView;
import net.one97.paytm.nativesdk.instruments.netbanking.view.NetBankingProvidersFragment;
import net.one97.paytm.nativesdk.instruments.netbanking.view.NetBankingView;
import net.one97.paytm.nativesdk.instruments.upicollect.view.UpiCollectViewNew;
import net.one97.paytm.nativesdk.paymethods.views.fragments.BaseInstrumentSheet;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.nativesdk.transcation.view.TransactionProcessingBottomSheet;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000£\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0005*\u0001b\b\u0007\u0018\u0000 e2\u00020\u0001:\u0001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J-\u0010\u0015\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\u0003J\r\u0010\u001d\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u0003J\u001d\u0010\"\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u00042\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J'\u0010\"\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 2\u0006\u0010(\u001a\u00020 2\b\u0010*\u001a\u0004\u0018\u00010)¢\u0006\u0004\b\"\u0010+J\r\u0010,\u001a\u00020\u0004¢\u0006\u0004\b,\u0010\u0003J\r\u0010-\u001a\u00020\u0004¢\u0006\u0004\b-\u0010\u0003J\r\u0010.\u001a\u00020\u0004¢\u0006\u0004\b.\u0010\u0003J\r\u0010/\u001a\u00020\u0004¢\u0006\u0004\b/\u0010\u0003J\r\u00100\u001a\u00020\u0004¢\u0006\u0004\b0\u0010\u0003R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00103R\u0016\u00105\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u00107\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00106R$\u00109\u001a\u0004\u0018\u0001088\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u0016\u0010@\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010C\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010E\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010DR\u0016\u0010G\u001a\u00020F8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010J\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010M\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010O\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010NR\u0016\u0010P\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010R\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010U\u001a\u00020T8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010W\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u00103R\u0016\u0010X\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u00106R\u0016\u0010Y\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u00106R\u0016\u0010[\u001a\u00020Z8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010^\u001a\u00020]8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010`\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0014\u0010c\u001a\u00020b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010d¨\u0006f"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/GridSelectedBottomSheet;", "Lsd/HicDZW;", "<init>", "()V", "", "registerBroadcast", "Landroid/view/View;", "mView", "initUI", "(Landroid/view/View;)V", "onImageCancelClick", "addViewInSheet", "getBottomsheetTypeGAEvent", "disableStickyPayButton", "enableStickyPayButton", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onCreate", "(Landroid/os/Bundle;)V", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroy", "hidePaymentsLoader", "", "status", "", CJRWalletConstants.REQUEST_CODE, "updateActivityResult", "(Ljava/lang/String;I)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "(IILandroid/content/Intent;)V", "closeBottomSheet", "onBackPressed", "finishBottomSheet", "onTransactionStart", "onTransactionStop", "", "isUpiEncouragementStrip", "Z", "isNachSheetOpened", "mInstrumentType", "Ljava/lang/String;", "debitCreditHeader", "Lnet/one97/paytm/nativesdk/instruments/PaytmBaseView;", "baseView", "Lnet/one97/paytm/nativesdk/instruments/PaytmBaseView;", "getBaseView", "()Lnet/one97/paytm/nativesdk/instruments/PaytmBaseView;", "setBaseView", "(Lnet/one97/paytm/nativesdk/instruments/PaytmBaseView;)V", "Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/viewmodel/GridBottomSheetViewModel;", "gridBottomSheetViewModel", "Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/viewmodel/GridBottomSheetViewModel;", "Landroid/widget/LinearLayout;", "linearLayoutContainer", "Landroid/widget/LinearLayout;", "mainLayout", "Lnet/one97/paytm/nativesdk/common/view/proceedButton/InstrumentProceedButton;", "instrumentProceedButton", "Lnet/one97/paytm/nativesdk/common/view/proceedButton/InstrumentProceedButton;", "Lnet/one97/paytm/nativesdk/common/view/proceedButton/ProceedButtonViewModel;", "proceedButtonViewModel", "Lnet/one97/paytm/nativesdk/common/view/proceedButton/ProceedButtonViewModel;", "Landroid/widget/TextView;", "mTvTitle", "Landroid/widget/TextView;", "mTvSubTitle", "mGridPayButton", "Landroid/view/View;", "mContext", "Landroid/content/Context;", "Landroid/graphics/drawable/TransitionDrawable;", "transition", "Landroid/graphics/drawable/TransitionDrawable;", "isTransactionInProcess", "payOptionText", "intentSubTitleText", "Landroidx/core/widget/NestedScrollView;", "rootScrollView", "Landroidx/core/widget/NestedScrollView;", "Lnet/one97/paytm/nativesdk/databinding/GridBottomsheetBinding;", "binding", "Lnet/one97/paytm/nativesdk/databinding/GridBottomsheetBinding;", "cardShortcutBundle", "Landroid/os/Bundle;", "net/one97/paytm/nativesdk/instruments/debitCreditcard/view/GridSelectedBottomSheet$receiver$1", "receiver", "Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/GridSelectedBottomSheet$receiver$1;", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GridSelectedBottomSheet extends p562sd.HicDZW {
    private static final String ARG_INSTRUMENT_TYPE = "ARG_INSTRUMENT_TYPE";
    private static final String CARD_SHORTCUT_BUNDLE = "CARD_SHORTCUT_BUNDLE";
    private static final String DEBIT_CREDIT_CARD_HEADER = "DEBIT_CREDIT_CARD_HEADER";
    private PaytmBaseView baseView;
    private GridBottomsheetBinding binding;
    private Bundle cardShortcutBundle;
    private String debitCreditHeader;
    private GridBottomSheetViewModel gridBottomSheetViewModel;
    private InstrumentProceedButton instrumentProceedButton;
    private boolean isNachSheetOpened;
    private boolean isTransactionInProcess;
    private boolean isUpiEncouragementStrip;
    private LinearLayout linearLayoutContainer;
    private Context mContext;
    private View mGridPayButton;
    private String mInstrumentType;
    private TextView mTvSubTitle;
    private TextView mTvTitle;
    private LinearLayout mainLayout;
    private ProceedButtonViewModel proceedButtonViewModel;
    private NestedScrollView rootScrollView;
    private TransitionDrawable transition;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private String payOptionText = "";
    private String intentSubTitleText = "";
    private final GridSelectedBottomSheet$receiver$1 receiver = new BroadcastReceiver() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.GridSelectedBottomSheet$receiver$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (Intrinsics.areEqual(SDKConstants.CLOSE_BOTTOMSHEET, intent != null ? intent.getAction() : null)) {
                this.this$0.isUpiEncouragementStrip = intent.getBooleanExtra(SDKConstants.UPI_ENCOURAGEMENT_STRIP_SELECTION, false);
                this.this$0.closeBottomSheet();
                return;
            }
            if (Intrinsics.areEqual(SDKConstants.ENABLE_PAY_BOTTOMSHEET, intent != null ? intent.getAction() : null)) {
                this.this$0.enableStickyPayButton();
                return;
            }
            if (Intrinsics.areEqual(SDKConstants.DISABLE_PAY_BOTTOMSHEET, intent != null ? intent.getAction() : null)) {
                this.this$0.disableStickyPayButton();
            }
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/GridSelectedBottomSheet$Companion;", "", "<init>", "()V", GridSelectedBottomSheet.ARG_INSTRUMENT_TYPE, "", GridSelectedBottomSheet.DEBIT_CREDIT_CARD_HEADER, GridSelectedBottomSheet.CARD_SHORTCUT_BUNDLE, "newInstance", "Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/GridSelectedBottomSheet;", "instrumentType", "debitCreditHeader", "cardShortcutBundle", "Landroid/os/Bundle;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ GridSelectedBottomSheet newInstance$default(Companion companion, String str, String str2, Bundle bundle, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                str2 = null;
            }
            if ((i10 & 4) != 0) {
                bundle = null;
            }
            return companion.newInstance(str, str2, bundle);
        }

        @JvmStatic
        public final GridSelectedBottomSheet newInstance(String instrumentType, String debitCreditHeader, Bundle cardShortcutBundle) {
            Intrinsics.checkNotNullParameter(instrumentType, "instrumentType");
            GridSelectedBottomSheet gridSelectedBottomSheet = new GridSelectedBottomSheet();
            Bundle bundle = new Bundle();
            bundle.putString(GridSelectedBottomSheet.ARG_INSTRUMENT_TYPE, instrumentType);
            bundle.putString(GridSelectedBottomSheet.DEBIT_CREDIT_CARD_HEADER, debitCreditHeader);
            bundle.putBundle(GridSelectedBottomSheet.CARD_SHORTCUT_BUNDLE, cardShortcutBundle);
            gridSelectedBottomSheet.setArguments(bundle);
            return gridSelectedBottomSheet;
        }

        private Companion() {
        }
    }

    private final void addViewInSheet() {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setAnimateParentHierarchy(false);
        LinearLayout linearLayout = this.linearLayoutContainer;
        InstrumentProceedButton instrumentProceedButton = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linearLayoutContainer");
            linearLayout = null;
        }
        linearLayout.setLayoutTransition(layoutTransition);
        String str = this.mInstrumentType;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInstrumentType");
            str = null;
        }
        if (Intrinsics.areEqual(str, DebitCreditCreditCardsView.class.getSimpleName())) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.setCOFTGenericEvents(SDKConstants.SAVED_CARDS_CHECKOUT, SDKConstants.COFT_USER_CONSENT_POPUP, SDKConstants.USER_ADDS_NEWCARD));
            this.baseView = new DebitCreditCreditCardsView(this.mContext, null, this.debitCreditHeader, this.cardShortcutBundle).getNewDebitCreditCardsView(this, GridBottomSheetViewModel.class);
            TextView textView = this.mTvTitle;
            if (textView != null) {
                Context context = getContext();
                textView.setText(context != null ? context.getString(R.string.pg_enter_pc_dc_cc_details) : null);
            }
            GridBottomsheetBinding gridBottomsheetBinding = this.binding;
            if (gridBottomsheetBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                gridBottomsheetBinding = null;
            }
            ImageView imageView = gridBottomsheetBinding.imgCancel;
            Context context2 = getContext();
            if (context2 != null) {
                int i10 = R.string.pg_close_bottomsheet;
                Context context3 = getContext();
                String string6 = context3 != null ? context3.getString(R.string.pg_debit_and_credit) : null;
                Context context4 = getContext();
                string5 = context2.getString(i10, string6 + (context4 != null ? context4.getString(R.string.pg_cards) : null));
            } else {
                string5 = null;
            }
            imageView.setContentDescription(string5);
        } else if (Intrinsics.areEqual(str, EmiView.class.getSimpleName())) {
            this.baseView = new EmiView(this.mContext, null, getChildFragmentManager()).getEmiView(this, GridBottomSheetViewModel.class);
            GridBottomsheetBinding gridBottomsheetBinding2 = this.binding;
            if (gridBottomsheetBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                gridBottomsheetBinding2 = null;
            }
            ImageView imageView2 = gridBottomsheetBinding2.imgCancel;
            Context context5 = getContext();
            if (context5 != null) {
                int i11 = R.string.pg_close_bottomsheet;
                Context context6 = getContext();
                string4 = context5.getString(i11, context6 != null ? context6.getString(R.string.pg_accessibility_emi) : null);
            } else {
                string4 = null;
            }
            imageView2.setContentDescription(string4);
            PaytmBaseView paytmBaseView = this.baseView;
            Intrinsics.checkNotNull(paytmBaseView, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.emi.view.EmiView");
            EmiView emiView = (EmiView) paytmBaseView;
            NestedScrollView nestedScrollView = this.rootScrollView;
            if (nestedScrollView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootScrollView");
                nestedScrollView = null;
            }
            emiView.setRootScrollView(nestedScrollView);
        } else if (Intrinsics.areEqual(str, NetBankingView.class.getSimpleName())) {
            this.baseView = new NetBankingView(this.mContext, null, getChildFragmentManager()).getNetBankingView(this, GridBottomSheetViewModel.class);
            GridBottomsheetBinding gridBottomsheetBinding3 = this.binding;
            if (gridBottomsheetBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                gridBottomsheetBinding3 = null;
            }
            ImageView imageView3 = gridBottomsheetBinding3.imgCancel;
            Context context7 = getContext();
            if (context7 != null) {
                int i12 = R.string.pg_close_bottomsheet;
                Context context8 = getContext();
                string3 = context7.getString(i12, context8 != null ? context8.getString(R.string.pg_net_banking) : null);
            } else {
                string3 = null;
            }
            imageView3.setContentDescription(string3);
        } else if (Intrinsics.areEqual(str, UpiCollectViewNew.class.getSimpleName())) {
            View view = this.mGridPayButton;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mGridPayButton");
                view = null;
            }
            view.setVisibility(8);
            this.baseView = new UpiCollectViewNew(getContext(), null, DirectPaymentBL.getInstance().getInstrument(PayMethodType.UPI)).getUpiCollectView(this, GridBottomSheetViewModel.class);
            GridBottomsheetBinding gridBottomsheetBinding4 = this.binding;
            if (gridBottomsheetBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                gridBottomsheetBinding4 = null;
            }
            ImageView imageView4 = gridBottomsheetBinding4.imgCancel;
            Context context9 = getContext();
            if (context9 != null) {
                int i13 = R.string.pg_close_bottomsheet;
                Context context10 = getContext();
                string2 = context9.getString(i13, context10 != null ? context10.getString(R.string.pg_bhim_upi_new) : null);
            } else {
                string2 = null;
            }
            imageView4.setContentDescription(string2);
        } else if (Intrinsics.areEqual(str, BankMandateView.class.getSimpleName())) {
            this.baseView = new BankMandateView(this.mContext, null, getChildFragmentManager()).getBankMandateView(this, GridBottomSheetViewModel.class);
            this.isNachSheetOpened = true;
            GridBottomsheetBinding gridBottomsheetBinding5 = this.binding;
            if (gridBottomsheetBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                gridBottomsheetBinding5 = null;
            }
            ImageView imageView5 = gridBottomsheetBinding5.imgCancel;
            Context context11 = getContext();
            if (context11 != null) {
                int i14 = R.string.pg_close_bottomsheet;
                Context context12 = getContext();
                string = context11.getString(i14, context12 != null ? context12.getString(R.string.pg_subs_e_nach_grid_label) : null);
            } else {
                string = null;
            }
            imageView5.setContentDescription(string);
        }
        PaytmBaseView paytmBaseView2 = this.baseView;
        if (paytmBaseView2 != null) {
            LinearLayout linearLayout2 = this.linearLayoutContainer;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linearLayoutContainer");
                linearLayout2 = null;
            }
            linearLayout2.addView(paytmBaseView2.getView());
            if (this.baseView instanceof EmiView) {
                paytmBaseView2.openAutoInstrument(true);
            } else {
                paytmBaseView2.openAutoInstrument(false);
            }
        }
        PaytmBaseView paytmBaseView3 = this.baseView;
        if (paytmBaseView3 != null) {
            InstrumentProceedButton instrumentProceedButton2 = this.instrumentProceedButton;
            if (instrumentProceedButton2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("instrumentProceedButton");
            } else {
                instrumentProceedButton = instrumentProceedButton2;
            }
            paytmBaseView3.setProceedButton(instrumentProceedButton);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void disableStickyPayButton() {
        View view = this.mGridPayButton;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGridPayButton");
            view = null;
        }
        view.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void enableStickyPayButton() {
        new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.RkdvoZ
            @Override // java.lang.Runnable
            public final void run() {
                GridSelectedBottomSheet.enableStickyPayButton$lambda$13(this.njNibPNp);
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enableStickyPayButton$lambda$13(GridSelectedBottomSheet gridSelectedBottomSheet) {
        View view = gridSelectedBottomSheet.mGridPayButton;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGridPayButton");
            view = null;
        }
        view.setVisibility(0);
    }

    private final void getBottomsheetTypeGAEvent() {
        String str = this.mInstrumentType;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInstrumentType");
            str = null;
        }
        if (Intrinsics.areEqual(str, DebitCreditCreditCardsView.class.getSimpleName())) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getAllInOneEventParams(SDKConstants.CARD_BOTTOM_SHEET_CLOSE, ""));
            return;
        }
        if (Intrinsics.areEqual(str, EmiView.class.getSimpleName())) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getAllInOneEventParams(SDKConstants.EMI_BOTTOM_SHEET_CLOSE, ""));
        } else if (Intrinsics.areEqual(str, NetBankingView.class.getSimpleName())) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getAllInOneEventParams(SDKConstants.NB_BOTTOM_SHEET_CLOSE, ""));
        } else if (Intrinsics.areEqual(str, UpiCollectViewNew.class.getSimpleName())) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getAllInOneEventParams(SDKConstants.UPI_BOTTOM_SHEET_CLOSE, ""));
        }
    }

    private final void initUI(View mView) {
        DirectPaymentBL.getInstance().setNeedToAddOneRupee(false);
        ConvenienceFeeController.INSTANCE.getInstance().resetCurrentConvFee();
        View view = getView();
        GridBottomSheetViewModel gridBottomSheetViewModel = null;
        this.mTvTitle = view != null ? (TextView) view.findViewById(R.id.tv_ncb_title) : null;
        View view2 = getView();
        this.mTvSubTitle = view2 != null ? (TextView) view2.findViewById(R.id.tv_ncb_sub_title) : null;
        this.mGridPayButton = mView.findViewById(R.id.gridPayButton);
        this.rootScrollView = (NestedScrollView) mView.findViewById(R.id.bottomsheetRootNestedScrollView);
        View view3 = this.mGridPayButton;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGridPayButton");
            view3 = null;
        }
        InstrumentProceedButton instrumentProceedButton = (InstrumentProceedButton) view3.findViewById(R.id.proceed_button);
        this.instrumentProceedButton = instrumentProceedButton;
        if (instrumentProceedButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("instrumentProceedButton");
            instrumentProceedButton = null;
        }
        instrumentProceedButton.registerProceedButtonLifecycle(this);
        GridBottomsheetBinding gridBottomsheetBinding = this.binding;
        if (gridBottomsheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            gridBottomsheetBinding = null;
        }
        this.mainLayout = gridBottomsheetBinding.mainLayout;
        this.gridBottomSheetViewModel = (GridBottomSheetViewModel) new KpPYc30(this).eszJ2B0a(GridBottomSheetViewModel.class);
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.lifecycle.ViewModelStoreOwner");
        this.proceedButtonViewModel = (ProceedButtonViewModel) new KpPYc30(activity).eszJ2B0a(ProceedButtonViewModel.class);
        GridBottomsheetBinding gridBottomsheetBinding2 = this.binding;
        if (gridBottomsheetBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            gridBottomsheetBinding2 = null;
        }
        this.linearLayoutContainer = gridBottomsheetBinding2.llNcPaymentInstrument;
        LinearLayout linearLayout = this.mainLayout;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainLayout");
            linearLayout = null;
        }
        Drawable background = linearLayout.getBackground();
        Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.TransitionDrawable");
        TransitionDrawable transitionDrawable = (TransitionDrawable) background;
        this.transition = transitionDrawable;
        if (transitionDrawable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transition");
            transitionDrawable = null;
        }
        transitionDrawable.startTransition(500);
        GridBottomsheetBinding gridBottomsheetBinding3 = this.binding;
        if (gridBottomsheetBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            gridBottomsheetBinding3 = null;
        }
        gridBottomsheetBinding3.imgCancel.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.H8UuVVi
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                this.njNibPNp.onImageCancelClick();
            }
        });
        addViewInSheet();
        GridBottomSheetViewModel gridBottomSheetViewModel2 = this.gridBottomSheetViewModel;
        if (gridBottomSheetViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gridBottomSheetViewModel");
        } else {
            gridBottomSheetViewModel = gridBottomSheetViewModel2;
        }
        gridBottomSheetViewModel.getMTitleTextVisibility().observe(getViewLifecycleOwner(), new RNKsLmd() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.LksRT6
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                GridSelectedBottomSheet.initUI$lambda$7(this.njNibPNp, (Pair) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initUI$lambda$7(GridSelectedBottomSheet gridSelectedBottomSheet, Pair pair) {
        if (!DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
            TextView textView = gridSelectedBottomSheet.mTvTitle;
            if (textView != null) {
                textView.setText((CharSequence) pair.getSecond());
            }
            TextView textView2 = gridSelectedBottomSheet.mTvTitle;
            if (textView2 != null) {
                textView2.setContentDescription(SDKUtility.wordInAString((String) pair.getSecond(), "EMI"));
            }
            TextView textView3 = gridSelectedBottomSheet.mTvTitle;
            if (textView3 != null) {
                textView3.setVisibility(((Number) pair.getFirst()).intValue());
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(DirectPaymentBL.getInstance().getSelectedPaymentMode(), "ADDANDPAY") && DirectPaymentBL.getInstance().isPaytmOtpValidated()) {
            String strPriceWithDecimal = AmountFormatUtils.priceWithDecimal(AmountFormatUtils.parseDouble(String.valueOf(PaymentCalcUtils.getDiffAmount())));
            TextView textView4 = gridSelectedBottomSheet.mTvSubTitle;
            Intrinsics.checkNotNull(textView4);
            ExtensionsKt.visible(textView4);
            PayUtility.setRenewMsg(gridSelectedBottomSheet.mTvSubTitle, gridSelectedBottomSheet.mContext);
            Context context = gridSelectedBottomSheet.getContext();
            String str = (context != null ? context.getString(R.string.pg_subs_add_money_grid_header) : null) + strPriceWithDecimal;
            TextView textView5 = gridSelectedBottomSheet.mTvTitle;
            if (textView5 != null) {
                ExtensionsKt.visible(textView5);
                textView5.setText(str);
                String string = textView5.getText().toString();
                String string2 = textView5.getContext().getString(R.string.pg_rupee_symbol);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String string3 = textView5.getContext().getString(R.string.pg_rupees);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                textView5.setContentDescription(StringsKt.replace$default(string, string2, string3, false, 4, (Object) null));
                return;
            }
            return;
        }
        String str2 = gridSelectedBottomSheet.mInstrumentType;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInstrumentType");
            str2 = null;
        }
        if (!Intrinsics.areEqual(str2, UpiCollectViewNew.class.getSimpleName())) {
            TextView textView6 = gridSelectedBottomSheet.mTvTitle;
            if (textView6 != null) {
                textView6.setText((CharSequence) pair.getSecond());
            }
            TextView textView7 = gridSelectedBottomSheet.mTvTitle;
            if (textView7 != null) {
                textView7.setContentDescription(SDKUtility.wordInAString((String) pair.getSecond(), "EMI"));
            }
            TextView textView8 = gridSelectedBottomSheet.mTvTitle;
            if (textView8 != null) {
                textView8.setVisibility(((Number) pair.getFirst()).intValue());
                return;
            }
            return;
        }
        Context context2 = gridSelectedBottomSheet.getContext();
        String textFromMerchantConfigMap = SDKUtility.setTextFromMerchantConfigMap(SDKConstants.KEY_SELECT_OPTION_TO_SETUP_SUBS, String.valueOf(context2 != null ? context2.getString(R.string.pg_select_pay_option_subs) : null));
        Intrinsics.checkNotNull(textFromMerchantConfigMap);
        gridSelectedBottomSheet.payOptionText = textFromMerchantConfigMap;
        Context context3 = gridSelectedBottomSheet.getContext();
        String textFromMerchantConfigMap2 = SDKUtility.setTextFromMerchantConfigMap(SDKConstants.KEY_UPI_LIMIT, String.valueOf(context3 != null ? context3.getString(R.string.pg_subs_intent_sub_title) : null));
        Intrinsics.checkNotNull(textFromMerchantConfigMap2);
        gridSelectedBottomSheet.intentSubTitleText = textFromMerchantConfigMap2;
        TextView textView9 = gridSelectedBottomSheet.mTvTitle;
        if (textView9 != null) {
            textView9.setVisibility(((Number) pair.getFirst()).intValue());
            textView9.setText(gridSelectedBottomSheet.payOptionText);
            textView9.setTextSize(2, 18.0f);
        }
        TextView textView10 = gridSelectedBottomSheet.mTvSubTitle;
        if (textView10 != null) {
            ExtensionsKt.visible(textView10);
            textView10.setText(gridSelectedBottomSheet.intentSubTitleText);
        }
    }

    @JvmStatic
    public static final GridSelectedBottomSheet newInstance(String str, String str2, Bundle bundle) {
        return INSTANCE.newInstance(str, str2, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onImageCancelClick() {
        PaytmBaseView paytmBaseView = this.baseView;
        if (paytmBaseView != null && (paytmBaseView instanceof BankMandateView)) {
            Intrinsics.checkNotNull(paytmBaseView, "null cannot be cast to non-null type net.one97.paytm.nativesdk.bank_mandate.view.BankMandateView");
            ((BankMandateView) paytmBaseView).checkIfBankMandateFormOpen();
        } else if (paytmBaseView == null || !(paytmBaseView instanceof EmiView)) {
            closeBottomSheet();
        } else {
            Intrinsics.checkNotNull(paytmBaseView, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.emi.view.EmiView");
            ((EmiView) paytmBaseView).onCrossClicked();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onTransactionStop$lambda$14(GridSelectedBottomSheet gridSelectedBottomSheet) {
        GridBottomsheetBinding gridBottomsheetBinding = gridSelectedBottomSheet.binding;
        if (gridBottomsheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            gridBottomsheetBinding = null;
        }
        ImageView imageView = gridBottomsheetBinding.imgCancel;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
    }

    private final void registerBroadcast() {
        Context applicationContext;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(SDKConstants.CLOSE_BOTTOMSHEET);
        intentFilter.addAction(SDKConstants.ENABLE_PAY_BOTTOMSHEET);
        intentFilter.addAction(SDKConstants.DISABLE_PAY_BOTTOMSHEET);
        Context context = getContext();
        if (context == null || (applicationContext = context.getApplicationContext()) == null) {
            return;
        }
        aedbszp.MY3jR.aXYSYCVY(applicationContext).eLbhX59K(this.receiver, intentFilter);
    }

    public final void closeBottomSheet() {
        TransactionProcessingBottomSheet transactionProcessingBottomSheetFragment;
        if (this.isTransactionInProcess) {
            return;
        }
        enableStickyPayButton();
        PaytmBaseView paytmBaseView = this.baseView;
        if (paytmBaseView != null) {
            if (Intrinsics.areEqual(DirectPaymentBL.getInstance().getPaytmBaseView(), paytmBaseView)) {
                paytmBaseView.closeView();
            }
            if ((paytmBaseView instanceof EmiView) && (DirectPaymentBL.getInstance().getPaytmBaseView() instanceof DebitCreditCreditCardsView)) {
                DirectPaymentBL.getInstance().getPaytmBaseView().setSelected(false);
            }
            if ((paytmBaseView instanceof DebitCreditCreditCardsView) && (transactionProcessingBottomSheetFragment = ((DebitCreditCreditCardsView) paytmBaseView).getTransactionProcessingBottomSheetFragment()) != null) {
                transactionProcessingBottomSheetFragment.dismissAllowingStateLoss();
            }
        }
        if (this.isNachSheetOpened) {
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getGenericSubsEventParams("Select Back/ Cancel", "App_Select_Cancel_ENACH_" + DirectPaymentBL.getInstance().getMandateFlowStage(), "ENACH_" + DirectPaymentBL.getInstance().getMandateFlowStage()));
        }
        TransitionDrawable transitionDrawable = this.transition;
        if (transitionDrawable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transition");
            transitionDrawable = null;
        }
        transitionDrawable.reverseTransition(300);
        finishBottomSheet();
    }

    public final void finishBottomSheet() {
        LinearLayout linearLayout;
        FragmentManager supportFragmentManager;
        UvR31Td uvR31TdRtsRj;
        UvR31Td uvR31TdRtsRj2;
        FragmentManager supportFragmentManager2;
        if (this.isTransactionInProcess) {
            return;
        }
        if (SDKUtility.isAppInvokeFlow()) {
            getBottomsheetTypeGAEvent();
        }
        Iterator<String> it2 = SDKConstants.TAGARRAY_INSTRUMENT_FRAG.iterator();
        while (true) {
            linearLayout = null;
            fragmentIQPti = null;
            Fragment fragmentIQPti = null;
            if (!it2.hasNext()) {
                break;
            }
            String next = it2.next();
            FragmentActivity activity = getActivity();
            if (activity != null && (supportFragmentManager2 = activity.getSupportFragmentManager()) != null) {
                fragmentIQPti = supportFragmentManager2.iQPti(next);
            }
            if (fragmentIQPti != null && (fragmentIQPti instanceof BaseInstrumentSheet)) {
                BaseInstrumentSheet baseInstrumentSheet = (BaseInstrumentSheet) fragmentIQPti;
                baseInstrumentSheet.onBottomSheetClose();
                if (!this.isUpiEncouragementStrip && (!PaymentCalcUtils.isHybridSupported() || !(this.baseView instanceof EmiView))) {
                    baseInstrumentSheet.selectNextInstrument$nativesdk_release();
                }
            }
        }
        LinearLayout linearLayout2 = this.mainLayout;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainLayout");
        } else {
            linearLayout = linearLayout2;
        }
        linearLayout.setVisibility(8);
        if (getActivity() != null) {
            ViewKeyboardUtils.hideKeyboard(getActivity());
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 == null || (supportFragmentManager = activity2.getSupportFragmentManager()) == null || (uvR31TdRtsRj = supportFragmentManager.rtsRj()) == null || (uvR31TdRtsRj2 = uvR31TdRtsRj.rtsRj(this)) == null) {
            return;
        }
        uvR31TdRtsRj2.qLLw0g();
    }

    public final PaytmBaseView getBaseView() {
        return this.baseView;
    }

    public final void hidePaymentsLoader() {
        PaytmBaseView paytmBaseView = this.baseView;
        if (paytmBaseView != null) {
            paytmBaseView.hidePaymentsLoader();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.mContext = context;
    }

    public final void onBackPressed() {
        if (this.isTransactionInProcess) {
            return;
        }
        PaytmBaseView paytmBaseView = this.baseView;
        if (paytmBaseView != null && (paytmBaseView instanceof EmiView)) {
            Intrinsics.checkNotNull(paytmBaseView, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.emi.view.EmiView");
            ((EmiView) paytmBaseView).onCrossClicked();
            return;
        }
        enableStickyPayButton();
        Fragment fragmentIQPti = getChildFragmentManager().iQPti(EmiDetailsBottomSheetParent.class.getSimpleName());
        if (fragmentIQPti instanceof EmiDetailsBottomSheetParent) {
            ((EmiDetailsBottomSheetParent) fragmentIQPti).onBackPressed();
        } else {
            getChildFragmentManager().iQPti(NetBankingProvidersFragment.class.getSimpleName());
            finishBottomSheet();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.mInstrumentType = String.valueOf(arguments.getString(ARG_INSTRUMENT_TYPE));
            this.debitCreditHeader = arguments.getString(DEBIT_CREDIT_CARD_HEADER);
            this.cardShortcutBundle = arguments.getBundle(CARD_SHORTCUT_BUNDLE);
        }
        k09j3zn.RkdvoZ rkdvoZELbhX59K = k09j3zn.RkdvoZ.eLbhX59K(requireContext());
        Intrinsics.checkNotNullExpressionValue(rkdvoZELbhX59K, "from(...)");
        setEnterTransition(rkdvoZELbhX59K.ivfTYNl(R.transition.slide_up_enter));
        setExitTransition(rkdvoZELbhX59K.ivfTYNl(R.transition.slide_down_exit));
        registerBroadcast();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        GridBottomsheetBinding gridBottomsheetBindingInflate = GridBottomsheetBinding.inflate(inflater, container, false);
        this.binding = gridBottomsheetBindingInflate;
        if (gridBottomsheetBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            gridBottomsheetBindingInflate = null;
        }
        return gridBottomsheetBindingInflate.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        Context applicationContext;
        super.onDestroy();
        Context context = getContext();
        if (context != null && (applicationContext = context.getApplicationContext()) != null) {
            aedbszp.MY3jR.aXYSYCVY(applicationContext).osx7Pl0E(this.receiver);
        }
        PaytmBaseView paytmBaseView = this.baseView;
        if (paytmBaseView != null) {
            if (Intrinsics.areEqual(DirectPaymentBL.getInstance().getPaytmBaseView(), paytmBaseView)) {
                paytmBaseView.closeView();
            }
            paytmBaseView.onDestroy();
        }
    }

    public final void onTransactionStart() {
        this.isTransactionInProcess = true;
        GridBottomsheetBinding gridBottomsheetBinding = this.binding;
        if (gridBottomsheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            gridBottomsheetBinding = null;
        }
        ImageView imageView = gridBottomsheetBinding.imgCancel;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    public final void onTransactionStop() {
        this.isTransactionInProcess = false;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.IMpOqqn
                @Override // java.lang.Runnable
                public final void run() {
                    GridSelectedBottomSheet.onTransactionStop$lambda$14(this.njNibPNp);
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initUI(view);
    }

    public final void setBaseView(PaytmBaseView paytmBaseView) {
        this.baseView = paytmBaseView;
    }

    public final void updateActivityResult(String status, int requestCode) {
        Intrinsics.checkNotNullParameter(status, "status");
        PaytmBaseView paytmBaseView = this.baseView;
        UpiCollectViewNew upiCollectViewNew = paytmBaseView instanceof UpiCollectViewNew ? (UpiCollectViewNew) paytmBaseView : null;
        if (upiCollectViewNew != null) {
            upiCollectViewNew.onActivityResult(status, requestCode);
        }
    }

    public final void updateActivityResult(int requestCode, int resultCode, Intent data) {
        PaytmBaseView paytmBaseView = this.baseView;
        UpiCollectViewNew upiCollectViewNew = paytmBaseView instanceof UpiCollectViewNew ? (UpiCollectViewNew) paytmBaseView : null;
        if (upiCollectViewNew != null) {
            upiCollectViewNew.onActivityResult(requestCode, resultCode, data);
        }
    }
}
