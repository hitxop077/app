package net.one97.paytm.nativesdk.instruments.upicircle.view;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.compose.material3.I1KGSb0S;
import androidx.compose.runtime.ANdw3bYe;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.AjKBk;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.ZKBAd;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.FeesAndDiscountsManager;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView;
import net.one97.paytm.nativesdk.instruments.Instruments;
import net.one97.paytm.nativesdk.instruments.PGBaseView;
import net.one97.paytm.nativesdk.instruments.PaytmBaseView;
import net.one97.paytm.nativesdk.instruments.ProceedButtonInfo;
import net.one97.paytm.nativesdk.instruments.upicircle.callbacks.SetOnUpiCircleListener;
import net.one97.paytm.nativesdk.instruments.upicircle.viewmodel.UpiCircleInstrumentUiState;
import net.one97.paytm.nativesdk.instruments.upicircle.viewmodel.UpiCircleViewModel;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0016\n\u0002\u0010\t\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\rJ\u000f\u0010\u0015\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\rJ\u000f\u0010\u0016\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\rJ\u0015\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0010¢\u0006\u0004\b\u0018\u0010\u0013J\u0015\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001e\u0010\u0013J\u0017\u0010 \u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u0010H\u0016¢\u0006\u0004\b \u0010\u0013J\u000f\u0010!\u001a\u00020\u000bH\u0016¢\u0006\u0004\b!\u0010\rJ\u000f\u0010\"\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\"\u0010\rJ\u000f\u0010#\u001a\u00020\u000bH\u0016¢\u0006\u0004\b#\u0010\rJ\u000f\u0010$\u001a\u00020\u000bH\u0016¢\u0006\u0004\b$\u0010\rJ\u000f\u0010%\u001a\u00020\u000bH\u0016¢\u0006\u0004\b%\u0010\rJ\u000f\u0010&\u001a\u00020\u000bH\u0016¢\u0006\u0004\b&\u0010\rJ\u000f\u0010'\u001a\u00020\u000bH\u0016¢\u0006\u0004\b'\u0010\rJ\u0011\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u000bH\u0016¢\u0006\u0004\b+\u0010\rJ\u0017\u0010.\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J)\u00105\u001a\u00020\u000b2\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u0002002\b\u00104\u001a\u0004\u0018\u000103H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u000bH\u0016¢\u0006\u0004\b7\u0010\rJ\u000f\u00108\u001a\u00020\u000bH\u0016¢\u0006\u0004\b8\u0010\rJ\u000f\u00109\u001a\u00020\u000bH\u0016¢\u0006\u0004\b9\u0010\rR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010:R\"\u0010<\u001a\u00020;8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u0016\u0010C\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u001e\u0010G\u001a\n\u0012\u0004\u0012\u00020F\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR+\u0010P\u001a\u0002002\u0006\u0010I\u001a\u0002008B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR+\u0010V\u001a\u00020\u00102\u0006\u0010I\u001a\u00020\u00108B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010\u0013R+\u0010Z\u001a\u00020\u00102\u0006\u0010I\u001a\u00020\u00108@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bW\u0010R\u001a\u0004\bX\u0010T\"\u0004\bY\u0010\u0013R\u0016\u0010[\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010^\u001a\u00020]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_¨\u0006`"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/upicircle/view/UpiCircleView;", "Lnet/one97/paytm/nativesdk/instruments/PGBaseView;", "Lnet/one97/paytm/nativesdk/instruments/upicircle/callbacks/SetOnUpiCircleListener;", "Landroid/content/Context;", "context", "Lnet/one97/paytm/nativesdk/instruments/Instruments;", "instruments", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;", "instrumentDetail", "<init>", "(Landroid/content/Context;Lnet/one97/paytm/nativesdk/instruments/Instruments;Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;)V", "", "invalidateComposeContent", "()V", "openNextInstrumentBroadcast", "syncInstrumentDisabledStateAndMaybeMoveSelection", "", "fromRefresh", "clickOnLayout", "(Z)V", "setAmountIfNeeded", "registerTotalAmountObserver", "unregisterTotalAmountObserver", "lastUsed", "setLastUsed", "Lnet/one97/paytm/nativesdk/common/model/PaymentModes;", "paymentModes", "getUpiCircleView", "(Lnet/one97/paytm/nativesdk/common/model/PaymentModes;)Lnet/one97/paytm/nativesdk/instruments/upicircle/view/UpiCircleView;", SDKConstants.SELECTED, "setSelected", "isDefaultSelection", "openAutoInstrument", "closeView", "clearAllSelection", "selectedView", "updateAvailableLimitLayout", "hasSufficientBalance", "enableProceedButton", "disableProceedButton", "", "getVerifyResponseModel", "()Ljava/lang/Object;", "refreshLayout", "Lnet/one97/paytm/nativesdk/instruments/ProceedButtonInfo;", "proceedButtonInfo", "onProceedButtonClicked", "(Lnet/one97/paytm/nativesdk/instruments/ProceedButtonInfo;)V", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onResume", "onPause", "onDestroy", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;", "Lnet/one97/paytm/nativesdk/instruments/upicircle/viewmodel/UpiCircleViewModel;", "model", "Lnet/one97/paytm/nativesdk/instruments/upicircle/viewmodel/UpiCircleViewModel;", "getModel", "()Lnet/one97/paytm/nativesdk/instruments/upicircle/viewmodel/UpiCircleViewModel;", "setModel", "(Lnet/one97/paytm/nativesdk/instruments/upicircle/viewmodel/UpiCircleViewModel;)V", "Landroidx/compose/ui/platform/ComposeView;", "composeView", "Landroidx/compose/ui/platform/ComposeView;", "Landroidx/lifecycle/RNKsLmd;", "", "totalAmountObserver", "Landroidx/lifecycle/RNKsLmd;", "<set-?>", "contentRevision$delegate", "Landroidx/compose/runtime/AjKBk;", "getContentRevision", "()I", "setContentRevision", "(I)V", "contentRevision", "showLastUsed$delegate", "Landroidx/compose/runtime/FjjWA4N;", "getShowLastUsed", "()Z", "setShowLastUsed", "showLastUsed", "bhimIconVisible$delegate", "getBhimIconVisible$nativesdk_release", "setBhimIconVisible$nativesdk_release", "bhimIconVisible", "isLayoutManuallyClicked", "Z", "", "lastProceedClickTimeMs", "J", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiCircleView extends PGBaseView implements SetOnUpiCircleListener {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: bhimIconVisible$delegate, reason: from kotlin metadata */
    private final FjjWA4N bhimIconVisible;
    private ComposeView composeView;

    /* JADX INFO: renamed from: contentRevision$delegate, reason: from kotlin metadata */
    private final AjKBk contentRevision;
    private VpaBankAccountDetail instrumentDetail;
    private boolean isLayoutManuallyClicked;
    private long lastProceedClickTimeMs;
    public UpiCircleViewModel model;

    /* JADX INFO: renamed from: showLastUsed$delegate, reason: from kotlin metadata */
    private final FjjWA4N showLastUsed;
    private RNKsLmd totalAmountObserver;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpiCircleView(Context context, Instruments instruments, VpaBankAccountDetail vpaBankAccountDetail) {
        super(instruments, context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.instrumentDetail = vpaBankAccountDetail;
        this.contentRevision = ANdw3bYe.eszJ2B0a(0);
        Boolean bool = Boolean.FALSE;
        this.showLastUsed = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
        this.bhimIconVisible = AWBQ0Hz.ivfTYNl(bool, null, 2, null);
        this.isLayoutManuallyClicked = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clickOnLayout(boolean fromRefresh) {
        if (((Boolean) getModel().isLimitExhaust().first).booleanValue() || getModel().getInstrumentBlockingUi().getSelectionDisabled()) {
            return;
        }
        if (isSelected() && DirectPaymentBL.getInstance().getPaytmBaseView() == this) {
            getModel().fetchChargesAndOffer();
            return;
        }
        setSelected(true);
        DirectPaymentBL.getInstance().closeOpnedView();
        selectedView();
        setAmountIfNeeded();
        if (this.isLayoutManuallyClicked && !fromRefresh) {
            PayUtility.sendDefaultPaymodeGAEvent();
            PaymentModeUtils.updatePaymentOptionChangedHashmap(DirectPaymentBL.getInstance().getPaytmBaseView(), SDKConstants.GA_KEY_SAVED_CARDS);
            PayUtility.sendPaymentOptionChangedGAEvent(DirectPaymentBL.getInstance().getPaytmBaseView(), SDKConstants.GA_KEY_SAVED_CARDS);
        }
        getModel().onRowSelected();
        this.isLayoutManuallyClicked = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getContentRevision() {
        return this.contentRevision.zDWsfFRp();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getShowLastUsed() {
        return ((Boolean) this.showLastUsed.getValue()).booleanValue();
    }

    private final void invalidateComposeContent() {
        setContentRevision(getContentRevision() + 1);
        syncInstrumentDisabledStateAndMaybeMoveSelection();
    }

    private final void openNextInstrumentBroadcast() {
        Intent intent = new Intent();
        intent.setAction(SDKConstants.OPEN_AUTO_INSTRUMENT_PPB_POSTPAID);
        intent.putExtra(SDKConstants.IS_POSTPAID, false);
        aedbszp.MY3jR.aXYSYCVY(this.context.getApplicationContext()).zDWsfFRp(intent);
    }

    private final void registerTotalAmountObserver() {
        if (this.totalAmountObserver != null) {
            return;
        }
        this.totalAmountObserver = new RNKsLmd() { // from class: net.one97.paytm.nativesdk.instruments.upicircle.view.O5Z56VT6
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                UpiCircleView.registerTotalAmountObserver$lambda$3(this.njNibPNp, ((Double) obj).doubleValue());
            }
        };
        ZKBAd totalAmount = FeesAndDiscountsManager.getTotalAmount();
        RNKsLmd rNKsLmd = this.totalAmountObserver;
        Intrinsics.checkNotNull(rNKsLmd);
        totalAmount.observeForever(rNKsLmd);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerTotalAmountObserver$lambda$3(UpiCircleView upiCircleView, double d10) {
        if (upiCircleView.model == null || !upiCircleView.isSelected()) {
            return;
        }
        upiCircleView.invalidateComposeContent();
    }

    private final void setAmountIfNeeded() {
        getModel().setPaySecurelyText();
    }

    private final void setContentRevision(int i10) {
        this.contentRevision.dUI84(i10);
    }

    private final void setShowLastUsed(boolean z10) {
        this.showLastUsed.setValue(Boolean.valueOf(z10));
    }

    private final void syncInstrumentDisabledStateAndMaybeMoveSelection() {
        if (this.model == null) {
            return;
        }
        boolean selectionDisabled = getModel().getInstrumentBlockingUi().getSelectionDisabled();
        setDisabled(selectionDisabled);
        if (selectionDisabled && isSelected()) {
            openNextInstrumentBroadcast();
        }
    }

    private final void unregisterTotalAmountObserver() {
        RNKsLmd rNKsLmd = this.totalAmountObserver;
        if (rNKsLmd != null) {
            FeesAndDiscountsManager.getTotalAmount().removeObserver(rNKsLmd);
        }
        this.totalAmountObserver = null;
    }

    @Override // net.one97.paytm.nativesdk.instruments.upicircle.callbacks.SetOnUpiCircleListener
    public void clearAllSelection() {
        getModel().setSelected(false);
        this.isDefaultSelect = false;
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void closeView() {
        setSelected(false);
        clearAllSelection();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView, net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void disableProceedButton() {
        getModel().updateProceedButtonState(true);
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView, net.one97.paytm.nativesdk.common.listeners.BaseViewActions
    public void enableProceedButton() {
        getModel().updateProceedButtonState(false);
    }

    public final boolean getBhimIconVisible$nativesdk_release() {
        return ((Boolean) this.bhimIconVisible.getValue()).booleanValue();
    }

    public final UpiCircleViewModel getModel() {
        UpiCircleViewModel upiCircleViewModel = this.model;
        if (upiCircleViewModel != null) {
            return upiCircleViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("model");
        return null;
    }

    public final UpiCircleView getUpiCircleView(PaymentModes paymentModes) {
        Intrinsics.checkNotNullParameter(paymentModes, "paymentModes");
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        setModel(new UpiCircleViewModel(context, this.instrumentDetail, paymentModes, this));
        LinearLayout linearLayout = new LinearLayout(this.context);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        Context context2 = this.context;
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        ComposeView composeView = new ComposeView(context2, null, 0, 6, null);
        composeView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        this.composeView = composeView;
        linearLayout.addView(composeView);
        View viewInflate = LayoutInflater.from(this.context).inflate(R.layout.upi_circle_charges_stub, (ViewGroup) linearLayout, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView");
        ChargesAndOfferDetailView chargesAndOfferDetailView = (ChargesAndOfferDetailView) viewInflate;
        linearLayout.addView(chargesAndOfferDetailView);
        PGBaseView.initializeChargesAndOfferDetailView$default(this, chargesAndOfferDetailView, getModel().getChangesAndOfferDataListener(), ViewKeyboardUtils.getChargesAndOfferBottomView(), false, 8, null);
        ComposeView composeView2 = this.composeView;
        if (composeView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("composeView");
            composeView2 = null;
        }
        composeView2.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-304613924, true, new Function2<androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.instruments.upicircle.view.UpiCircleView.getUpiCircleView.2

            /* JADX INFO: renamed from: net.one97.paytm.nativesdk.instruments.upicircle.view.UpiCircleView$getUpiCircleView$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: Obfuscated */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass1 implements Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> {
                final /* synthetic */ UpiCircleView this$0;

                public AnonymousClass1(UpiCircleView upiCircleView) {
                    this.this$0 = upiCircleView;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$1$lambda$0(UpiCircleView upiCircleView) {
                    upiCircleView.clickOnLayout(false);
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa, Integer num) {
                    invoke(sFMiYa, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                    if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                        sFMiYa.qLLw0g();
                        return;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-456563320, i10, -1, "net.one97.paytm.nativesdk.instruments.upicircle.view.UpiCircleView.getUpiCircleView.<anonymous>.<anonymous> (UpiCircleView.kt:104)");
                    }
                    sFMiYa.sVizei(-1098327838, Integer.valueOf(this.this$0.getContentRevision()));
                    UpiCircleInstrumentUiState instrumentComposeUiState = this.this$0.getModel().getInstrumentComposeUiState();
                    boolean showLastUsed = this.this$0.getShowLastUsed();
                    boolean showLastUsed2 = this.this$0.getShowLastUsed();
                    sFMiYa.rJCQt16(-1098317742);
                    boolean zANB31q = sFMiYa.aNB31q(this.this$0);
                    final UpiCircleView upiCircleView = this.this$0;
                    Object objSgXstV = sFMiYa.sgXstV();
                    if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: net.one97.paytm.nativesdk.instruments.upicircle.view.AXWzg4r
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return UpiCircleView.AnonymousClass2.AnonymousClass1.invoke$lambda$1$lambda$0(upiCircleView);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV);
                    }
                    sFMiYa.uYRSwDm();
                    UpiCircleInstrumentComposeKt.UpiCircleInstrumentSection(instrumentComposeUiState, (Function0) objSgXstV, showLastUsed, showLastUsed2, sFMiYa, 0, 0);
                    sFMiYa.gOqrBax();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa, Integer num) {
                invoke(sFMiYa, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-304613924, i10, -1, "net.one97.paytm.nativesdk.instruments.upicircle.view.UpiCircleView.getUpiCircleView.<anonymous> (UpiCircleView.kt:103)");
                }
                I1KGSb0S.eszJ2B0a(null, null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-456563320, true, new AnonymousClass1(UpiCircleView.this), sFMiYa, 54), sFMiYa, 3072, 7);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }));
        this.view = linearLayout;
        invalidateComposeContent();
        registerTotalAmountObserver();
        return this;
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public Object getVerifyResponseModel() {
        return getModel().getVerifyResponseModel();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1 && requestCode == 2026) {
            getModel().startUpiCirclePtcAndMtCommonPay(new TransactionProcessor(this.context, this));
        } else {
            onProgressStop();
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView, net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void onDestroy() {
        unregisterTotalAmountObserver();
        super.onDestroy();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void onPause() {
        super.onPause();
        unregisterTotalAmountObserver();
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView
    public void onProceedButtonClicked(ProceedButtonInfo proceedButtonInfo) {
        Intrinsics.checkNotNullParameter(proceedButtonInfo, "proceedButtonInfo");
        if (getModel().checkValidatePromoText()) {
            return;
        }
        getModel().onProceedClicked(proceedButtonInfo.getTransactionProcessor());
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void onResume() {
        super.onResume();
        if (this.totalAmountObserver == null) {
            registerTotalAmountObserver();
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void openAutoInstrument(boolean isDefaultSelection) {
        this.isLayoutManuallyClicked = false;
        this.isDefaultSelect = isDefaultSelection;
        boolean selectionDisabled = getModel().getInstrumentBlockingUi().getSelectionDisabled();
        setDisabled(selectionDisabled);
        if (selectionDisabled) {
            openNextInstrumentBroadcast();
        } else {
            setSelected(true);
            clickOnLayout(false);
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView, net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void refreshLayout() {
        syncInstrumentDisabledStateAndMaybeMoveSelection();
        if (getModel().isSelected && !getModel().getInstrumentBlockingUi().getSelectionDisabled()) {
            getModel().fetchChargesAndOffer();
        }
        updateAvailableLimitLayout();
    }

    @Override // net.one97.paytm.nativesdk.instruments.upicircle.callbacks.SetOnUpiCircleListener
    public void selectedView() {
        DirectPaymentBL.getInstance().setPaytmBaseView(this);
        checkForScrollTo(this.view);
        PaytmBaseView.isOnceClicked = true;
    }

    public final void setBhimIconVisible$nativesdk_release(boolean z10) {
        this.bhimIconVisible.setValue(Boolean.valueOf(z10));
    }

    public final void setLastUsed(boolean lastUsed) {
        setShowLastUsed(lastUsed);
    }

    public final void setModel(UpiCircleViewModel upiCircleViewModel) {
        Intrinsics.checkNotNullParameter(upiCircleViewModel, "<set-?>");
        this.model = upiCircleViewModel;
    }

    @Override // net.one97.paytm.nativesdk.instruments.PGBaseView, net.one97.paytm.nativesdk.instruments.PaytmBaseView
    public void setSelected(boolean selected) {
        if (!selected || this.model == null || !getModel().getInstrumentBlockingUi().getSelectionDisabled()) {
            super.setSelected(selected);
            if (this.model != null) {
                getModel().setInstrumentComposeRowSelected$nativesdk_release(selected);
                return;
            }
            return;
        }
        setDisabled(true);
        super.setSelected(true);
        openNextInstrumentBroadcast();
        super.setSelected(false);
        getModel().setInstrumentComposeRowSelected$nativesdk_release(false);
    }

    @Override // net.one97.paytm.nativesdk.instruments.upicircle.callbacks.SetOnUpiCircleListener
    public void updateAvailableLimitLayout() {
        invalidateComposeContent();
    }

    @Override // net.one97.paytm.nativesdk.instruments.upicircle.callbacks.SetOnUpiCircleListener
    public void hasSufficientBalance() {
    }
}
