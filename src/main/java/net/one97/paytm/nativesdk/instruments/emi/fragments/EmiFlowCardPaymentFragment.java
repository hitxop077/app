package net.one97.paytm.nativesdk.instruments.emi.fragments;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.Q5YIo;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.UtilsConstants;
import java.util.ArrayList;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ConvenienceFeeController;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.ViewKeyboardUtils;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.model.Body;
import net.one97.paytm.nativesdk.common.model.CardDetails;
import net.one97.paytm.nativesdk.common.model.FetchCardDetailsResponse;
import net.one97.paytm.nativesdk.common.model.PaymentIntent;
import net.one97.paytm.nativesdk.common.model.ResponseDataCarrier;
import net.one97.paytm.nativesdk.common.model.SavedInstruments;
import net.one97.paytm.nativesdk.common.model.applyOffer.UnifiedOfferBody;
import net.one97.paytm.nativesdk.databinding.FragmentNewCardPaymentBinding;
import net.one97.paytm.nativesdk.emi.EmiDetailsModel;
import net.one97.paytm.nativesdk.emi.adapter.EmiListNewCardModel;
import net.one97.paytm.nativesdk.emiSubvention.EMIConstants;
import net.one97.paytm.nativesdk.emiSubvention.models.BankData;
import net.one97.paytm.nativesdk.instruments.Instruments;
import net.one97.paytm.nativesdk.instruments.PaytmBaseView;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.model.BinDetail;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.model.BinResponse;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.view.DebitCreditCreditCardsView;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.viewmodel.GridBottomSheetViewModel;
import net.one97.paytm.nativesdk.instruments.emi.listeners.ConvenienceFeeFetchListener;
import net.one97.paytm.nativesdk.instruments.emi.listeners.EMINewCardAddedListener;
import net.one97.paytm.nativesdk.instruments.emi.listeners.NewCardCommunicator;
import net.one97.paytm.nativesdk.instruments.emi.savedCardList.listener.IBankFlowCommunicator;
import net.one97.paytm.nativesdk.instruments.emi.view.LoanBreakupView;
import net.one97.paytm.nativesdk.instruments.emi.viewmodel.EmiViewModel;
import net.one97.paytm.nativesdk.instruments.savedCard.view.SavedCardView;
import net.one97.storefront.utils.SFConstants;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p562sd.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 y2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001yB\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0006J-\u0010\u0010\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0016\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0006J\u001f\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010!\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"J-\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010$\u001a\u00020#2\b\u0010&\u001a\u0004\u0018\u00010%2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b(\u0010)J!\u0010+\u001a\u00020\u00072\u0006\u0010*\u001a\u00020'2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b+\u0010,J\u0019\u0010/\u001a\u00020\u00072\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b/\u00100J-\u00104\u001a\u00020\u00072\b\u00101\u001a\u0004\u0018\u00010\u00122\b\u0010.\u001a\u0004\u0018\u00010-2\b\u00103\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b4\u00105J-\u00108\u001a\u00020\u00072\b\u00101\u001a\u0004\u0018\u00010\u00122\b\u00106\u001a\u0004\u0018\u00010-2\b\u00107\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b8\u00109J7\u0010?\u001a\u00020\u00072\b\u00107\u001a\u0004\u0018\u00010\u00122\b\u0010:\u001a\u0004\u0018\u00010\u00122\b\u0010<\u001a\u0004\u0018\u00010;2\b\u0010>\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0004\b?\u0010@JG\u0010J\u001a\u00020\u00072\u001a\u0010D\u001a\u0016\u0012\u0004\u0012\u00020B\u0018\u00010Aj\n\u0012\u0004\u0012\u00020B\u0018\u0001`C2\u0006\u0010E\u001a\u00020\u00192\b\u0010G\u001a\u0004\u0018\u00010F2\b\u0010I\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\bJ\u0010KJ'\u0010O\u001a\u00020\u00072\u0006\u0010L\u001a\u00020\u00142\u0006\u0010M\u001a\u00020\u00142\u0006\u0010N\u001a\u00020\u0014H\u0016¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020\u0007H\u0016¢\u0006\u0004\bQ\u0010\u0006J\u0017\u0010S\u001a\u00020\u00072\u0006\u0010R\u001a\u00020\u0012H\u0016¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u00020\u0007H\u0016¢\u0006\u0004\bU\u0010\u0006J\u0017\u0010W\u001a\u00020\u00072\u0006\u0010V\u001a\u00020\u0019H\u0016¢\u0006\u0004\bW\u0010XJ\u0017\u0010[\u001a\u00020\u00072\u0006\u0010Z\u001a\u00020YH\u0016¢\u0006\u0004\b[\u0010\\R\u0016\u0010^\u001a\u00020]8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010`\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010bR\u0018\u0010c\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0018\u0010e\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010h\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010k\u001a\u0004\u0018\u00010j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0018\u0010n\u001a\u0004\u0018\u00010m8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0018\u0010q\u001a\u0004\u0018\u00010p8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0018\u0010G\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010sR\u0018\u0010u\u001a\u0004\u0018\u00010t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u0016\u0010w\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010x¨\u0006z"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/emi/fragments/EmiFlowCardPaymentFragment;", "Lsd/W7Cnq5;", "Lnet/one97/paytm/nativesdk/instruments/emi/listeners/NewCardCommunicator;", "Lnet/one97/paytm/nativesdk/instruments/emi/listeners/EMINewCardAddedListener;", "Lnet/one97/paytm/nativesdk/instruments/emi/listeners/ConvenienceFeeFetchListener;", "<init>", "()V", "", "addNewCard", "addSavedCard", "Lnet/one97/paytm/nativesdk/instruments/emi/viewmodel/EmiViewModel;", "emiViewModel", "Landroidx/lifecycle/Q5YIo;", "implViewModel", "Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/listener/IBankFlowCommunicator;", "communicator", "setNecessaryObjects", "(Lnet/one97/paytm/nativesdk/instruments/emi/viewmodel/EmiViewModel;Landroidx/lifecycle/Q5YIo;Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/listener/IBankFlowCommunicator;)V", "", "errorMessage", "", "hasRetry", "handleError", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "checkShowKfs", "", SDKConstants.KEY_PAYABLE_AMOUNT, "Lnet/one97/paytm/nativesdk/common/model/applyOffer/UnifiedOfferBody;", "unifiedOfferBody", "fetchConvenienceFee", "(DLnet/one97/paytm/nativesdk/common/model/applyOffer/UnifiedOfferBody;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/model/BinResponse;", "binDetails", "onBinFetched", "(Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/model/BinResponse;)V", SDKConstants.CARD_NUMBER, "Lnet/one97/paytm/nativesdk/common/model/FetchCardDetailsResponse;", "cardDetailsResponse", "onCardDetailsFetch", "(Ljava/lang/String;Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/model/BinResponse;Lnet/one97/paytm/nativesdk/common/model/FetchCardDetailsResponse;)V", "binResponse", "cardInfo", "onProceedButtonClicked", "(Ljava/lang/String;Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/model/BinResponse;Ljava/lang/String;)V", "cardHash", "Lnet/one97/paytm/nativesdk/common/model/CardDetails;", "cardDetail", "Lnet/one97/paytm/nativesdk/emiSubvention/models/BankData;", "emiBankData", "onNewCardAdded", "(Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/nativesdk/common/model/CardDetails;Lnet/one97/paytm/nativesdk/emiSubvention/models/BankData;)V", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/common/model/PaymentIntent;", "Lkotlin/collections/ArrayList;", EMIConstants.PAYMENT_INTENT, "instrumentConvenienceFee", "Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;", "emiDetailsModel", "Lnet/one97/paytm/nativesdk/common/Requester/TransactionProcessor;", "txnProcessor", "setBankOfferCFDetails", "(Ljava/util/ArrayList;DLnet/one97/paytm/nativesdk/emi/EmiDetailsModel;Lnet/one97/paytm/nativesdk/common/Requester/TransactionProcessor;)V", "isToSaveCard", "isEligibleForCoFT", "isCoFTConsentGiven", "setCoFTData", "(ZZZ)V", "goBackDueToCoftUnavailability", "tillEnteredNumber", "onCardNumberChanged", "(Ljava/lang/String;)V", "onDestroy", "totalConvenienceFee", "onConvenienceFeeFetched", "(D)V", "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$ApiResponseError;", AddMoneyConstants.THIRD_PARTY_ERROR, "onConvenienceFeeError", "(Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$ApiResponseError;)V", "Lnet/one97/paytm/nativesdk/databinding/FragmentNewCardPaymentBinding;", "viewBinding", "Lnet/one97/paytm/nativesdk/databinding/FragmentNewCardPaymentBinding;", "mImplViewModel", "Landroidx/lifecycle/Q5YIo;", "Lnet/one97/paytm/nativesdk/instruments/emi/viewmodel/EmiViewModel;", "listener", "Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/listener/IBankFlowCommunicator;", "mFetchCardDetailsResponse", "Lnet/one97/paytm/nativesdk/common/model/FetchCardDetailsResponse;", "Lnet/one97/paytm/nativesdk/instruments/emi/fragments/EmiFlowCardPaymentFragment$Companion$CARDKIND;", EmiFlowCardPaymentFragment.KEY_CARD_KIND, "Lnet/one97/paytm/nativesdk/instruments/emi/fragments/EmiFlowCardPaymentFragment$Companion$CARDKIND;", "Lnet/one97/paytm/nativesdk/common/model/SavedInstruments;", EmiFlowCardPaymentFragment.KEY_SAVED_INSTRUMENT, "Lnet/one97/paytm/nativesdk/common/model/SavedInstruments;", "Lnet/one97/paytm/nativesdk/instruments/PaytmBaseView;", "debitCreditCardView", "Lnet/one97/paytm/nativesdk/instruments/PaytmBaseView;", "Lnet/one97/paytm/nativesdk/instruments/savedCard/view/SavedCardView;", "savedCardView", "Lnet/one97/paytm/nativesdk/instruments/savedCard/view/SavedCardView;", "Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;", "Lnet/one97/paytm/nativesdk/emi/adapter/EmiListNewCardModel;", EmiFlowCardPaymentFragment.KEY_NEW_CARD_DETAILS, "Lnet/one97/paytm/nativesdk/emi/adapter/EmiListNewCardModel;", "isKfsShown", "Z", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmiFlowCardPaymentFragment extends W7Cnq5 implements NewCardCommunicator, EMINewCardAddedListener, ConvenienceFeeFetchListener {
    private static final String KEY_CARD_KIND = "cardKind";
    private static final String KEY_EMI_DETAILS_MODEL = "emiDetails";
    private static final String KEY_NEW_CARD_DETAILS = "newCardDetails";
    private static final String KEY_SAVED_INSTRUMENT = "savedInstrument";
    private static final String TAG = "EmiFlowCardPaymentFragment";
    private Companion.CARDKIND cardKind;
    private PaytmBaseView debitCreditCardView;
    private EmiDetailsModel emiDetailsModel;
    private EmiViewModel emiViewModel;
    private boolean isKfsShown;
    private IBankFlowCommunicator listener;
    private FetchCardDetailsResponse mFetchCardDetailsResponse;
    private Q5YIo mImplViewModel;
    private EmiListNewCardModel newCardDetails;
    private SavedCardView savedCardView;
    private SavedInstruments savedInstrument;
    private FragmentNewCardPaymentBinding viewBinding;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u001fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ5\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000f\u0010\u0010J?\u0010\u000f\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000f\u0010\u0013J?\u0010\u0016\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00188\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00188\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u00188\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001a¨\u0006 "}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/emi/fragments/EmiFlowCardPaymentFragment$Companion;", "", "<init>", "()V", "Lnet/one97/paytm/nativesdk/instruments/emi/viewmodel/EmiViewModel;", "emiViewModel", "Landroidx/lifecycle/Q5YIo;", "implViewModel", "Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/listener/IBankFlowCommunicator;", "communicator", "Lnet/one97/paytm/nativesdk/instruments/emi/fragments/EmiFlowCardPaymentFragment;", "newInstance", "(Lnet/one97/paytm/nativesdk/instruments/emi/viewmodel/EmiViewModel;Landroidx/lifecycle/Q5YIo;Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/listener/IBankFlowCommunicator;)Lnet/one97/paytm/nativesdk/instruments/emi/fragments/EmiFlowCardPaymentFragment;", "Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;", "emiDetailsModel", "getInstanceForNewCard", "(Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;Lnet/one97/paytm/nativesdk/instruments/emi/viewmodel/EmiViewModel;Landroidx/lifecycle/Q5YIo;Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/listener/IBankFlowCommunicator;)Lnet/one97/paytm/nativesdk/instruments/emi/fragments/EmiFlowCardPaymentFragment;", "Lnet/one97/paytm/nativesdk/emi/adapter/EmiListNewCardModel;", EmiFlowCardPaymentFragment.KEY_NEW_CARD_DETAILS, "(Lnet/one97/paytm/nativesdk/emi/adapter/EmiListNewCardModel;Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;Lnet/one97/paytm/nativesdk/instruments/emi/viewmodel/EmiViewModel;Landroidx/lifecycle/Q5YIo;Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/listener/IBankFlowCommunicator;)Lnet/one97/paytm/nativesdk/instruments/emi/fragments/EmiFlowCardPaymentFragment;", "Lnet/one97/paytm/nativesdk/common/model/SavedInstruments;", "savedInstruments", "getInstanceForSavedCard", "(Lnet/one97/paytm/nativesdk/common/model/SavedInstruments;Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;Lnet/one97/paytm/nativesdk/instruments/emi/viewmodel/EmiViewModel;Landroidx/lifecycle/Q5YIo;Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/listener/IBankFlowCommunicator;)Lnet/one97/paytm/nativesdk/instruments/emi/fragments/EmiFlowCardPaymentFragment;", "", RkpDetection.RKP_TAG, "Ljava/lang/String;", "KEY_CARD_KIND", "KEY_SAVED_INSTRUMENT", "KEY_EMI_DETAILS_MODEL", "KEY_NEW_CARD_DETAILS", "CARDKIND", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/emi/fragments/EmiFlowCardPaymentFragment$Companion$CARDKIND;", "", "<init>", "(Ljava/lang/String;I)V", UtilsConstants.SAVED_CARD, "NEW_CARD", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public enum CARDKIND {
            SAVED_CARD,
            NEW_CARD;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            public static EnumEntries<CARDKIND> getEntries() {
                return $ENTRIES;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final EmiFlowCardPaymentFragment newInstance(EmiViewModel emiViewModel, Q5YIo implViewModel, IBankFlowCommunicator communicator) {
            EmiFlowCardPaymentFragment emiFlowCardPaymentFragment = new EmiFlowCardPaymentFragment(null);
            emiFlowCardPaymentFragment.setNecessaryObjects(emiViewModel, implViewModel, communicator);
            return emiFlowCardPaymentFragment;
        }

        public final EmiFlowCardPaymentFragment getInstanceForNewCard(EmiDetailsModel emiDetailsModel, EmiViewModel emiViewModel, Q5YIo implViewModel, IBankFlowCommunicator communicator) {
            Bundle bundle = new Bundle();
            EmiFlowCardPaymentFragment emiFlowCardPaymentFragmentNewInstance = EmiFlowCardPaymentFragment.INSTANCE.newInstance(emiViewModel, implViewModel, communicator);
            bundle.putString(EmiFlowCardPaymentFragment.KEY_CARD_KIND, "NEW_CARD");
            if (emiDetailsModel != null) {
                bundle.putParcelable(EmiFlowCardPaymentFragment.KEY_EMI_DETAILS_MODEL, emiDetailsModel);
            }
            emiFlowCardPaymentFragmentNewInstance.setArguments(bundle);
            return emiFlowCardPaymentFragmentNewInstance;
        }

        public final EmiFlowCardPaymentFragment getInstanceForSavedCard(SavedInstruments savedInstruments, EmiDetailsModel emiDetailsModel, EmiViewModel emiViewModel, Q5YIo implViewModel, IBankFlowCommunicator communicator) {
            Bundle bundle = new Bundle();
            bundle.putString(EmiFlowCardPaymentFragment.KEY_CARD_KIND, UtilsConstants.SAVED_CARD);
            bundle.putSerializable(EmiFlowCardPaymentFragment.KEY_SAVED_INSTRUMENT, savedInstruments);
            bundle.putParcelable(EmiFlowCardPaymentFragment.KEY_EMI_DETAILS_MODEL, emiDetailsModel);
            EmiFlowCardPaymentFragment emiFlowCardPaymentFragmentNewInstance = EmiFlowCardPaymentFragment.INSTANCE.newInstance(emiViewModel, implViewModel, communicator);
            emiFlowCardPaymentFragmentNewInstance.setArguments(bundle);
            return emiFlowCardPaymentFragmentNewInstance;
        }

        private Companion() {
        }

        public final EmiFlowCardPaymentFragment getInstanceForNewCard(EmiListNewCardModel newCardDetails, EmiDetailsModel emiDetailsModel, EmiViewModel emiViewModel, Q5YIo implViewModel, IBankFlowCommunicator communicator) {
            Bundle bundle = new Bundle();
            bundle.putString(EmiFlowCardPaymentFragment.KEY_CARD_KIND, "NEW_CARD");
            if (newCardDetails != null) {
                bundle.putParcelable(EmiFlowCardPaymentFragment.KEY_NEW_CARD_DETAILS, newCardDetails);
            }
            if (emiDetailsModel != null) {
                bundle.putParcelable(EmiFlowCardPaymentFragment.KEY_EMI_DETAILS_MODEL, emiDetailsModel);
            }
            EmiFlowCardPaymentFragment emiFlowCardPaymentFragmentNewInstance = EmiFlowCardPaymentFragment.INSTANCE.newInstance(emiViewModel, implViewModel, communicator);
            emiFlowCardPaymentFragmentNewInstance.setArguments(bundle);
            return emiFlowCardPaymentFragmentNewInstance;
        }
    }

    public /* synthetic */ EmiFlowCardPaymentFragment(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final void addNewCard() {
        String strPriceWithDecimal;
        PaytmBaseView paytmBaseView = this.debitCreditCardView;
        FragmentNewCardPaymentBinding fragmentNewCardPaymentBinding = null;
        if (paytmBaseView != null) {
            paytmBaseView.closeView();
            this.debitCreditCardView = null;
        }
        Context context = getContext();
        EmiViewModel emiViewModel = this.emiViewModel;
        PaytmBaseView newDebitCreditCardsView = new DebitCreditCreditCardsView(context, false, true, null, emiViewModel != null ? emiViewModel.getSelectedBankData() : null).getNewDebitCreditCardsView(this.mImplViewModel);
        this.debitCreditCardView = newDebitCreditCardsView;
        Intrinsics.checkNotNull(newDebitCreditCardsView, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.debitCreditcard.view.DebitCreditCreditCardsView");
        ((DebitCreditCreditCardsView) newDebitCreditCardsView).setNewCardCommunicator(this);
        PaytmBaseView paytmBaseView2 = this.debitCreditCardView;
        Intrinsics.checkNotNull(paytmBaseView2, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.debitCreditcard.view.DebitCreditCreditCardsView");
        DebitCreditCreditCardsView debitCreditCreditCardsView = (DebitCreditCreditCardsView) paytmBaseView2;
        EmiViewModel emiViewModel2 = this.emiViewModel;
        debitCreditCreditCardsView.setEmiBankData(emiViewModel2 != null ? emiViewModel2.getSelectedBankData() : null);
        EmiListNewCardModel emiListNewCardModel = this.newCardDetails;
        if (emiListNewCardModel != null) {
            PaytmBaseView paytmBaseView3 = this.debitCreditCardView;
            Intrinsics.checkNotNull(paytmBaseView3, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.debitCreditcard.view.DebitCreditCreditCardsView");
            DebitCreditCreditCardsView debitCreditCreditCardsView2 = (DebitCreditCreditCardsView) paytmBaseView3;
            String cardId = emiListNewCardModel.getCardId();
            BinResponse binResponse = emiListNewCardModel.getBinResponse();
            FetchCardDetailsResponse fetchCardDetailsResponse = emiListNewCardModel.getFetchCardDetailsResponse();
            EmiDetailsModel emiDetailsModel = this.emiDetailsModel;
            if (emiDetailsModel == null || (strPriceWithDecimal = ExtensionsKt.priceWithDecimal(Double.valueOf(emiDetailsModel.getPayableAmount()))) == null) {
                strPriceWithDecimal = "";
            }
            debitCreditCreditCardsView2.seedDataFromEmiView(cardId, binResponse, fetchCardDetailsResponse, strPriceWithDecimal);
        }
        PaytmBaseView paytmBaseView4 = this.debitCreditCardView;
        Intrinsics.checkNotNull(paytmBaseView4, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.debitCreditcard.view.DebitCreditCreditCardsView");
        ((DebitCreditCreditCardsView) paytmBaseView4).openAutoInstrument(false);
        FragmentNewCardPaymentBinding fragmentNewCardPaymentBinding2 = this.viewBinding;
        if (fragmentNewCardPaymentBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentNewCardPaymentBinding2 = null;
        }
        fragmentNewCardPaymentBinding2.cardContainer.removeAllViews();
        FragmentNewCardPaymentBinding fragmentNewCardPaymentBinding3 = this.viewBinding;
        if (fragmentNewCardPaymentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            fragmentNewCardPaymentBinding = fragmentNewCardPaymentBinding3;
        }
        FrameLayout frameLayout = fragmentNewCardPaymentBinding.cardContainer;
        PaytmBaseView paytmBaseView5 = this.debitCreditCardView;
        Intrinsics.checkNotNull(paytmBaseView5);
        frameLayout.addView(paytmBaseView5.getView());
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void addSavedCard() {
        if (this.savedInstrument == null) {
            return;
        }
        SavedCardView savedCardView = this.savedCardView;
        FragmentNewCardPaymentBinding fragmentNewCardPaymentBinding = null;
        if (savedCardView != null) {
            savedCardView.closeView();
            this.savedCardView = null;
        }
        FragmentNewCardPaymentBinding fragmentNewCardPaymentBinding2 = this.viewBinding;
        if (fragmentNewCardPaymentBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentNewCardPaymentBinding2 = null;
        }
        fragmentNewCardPaymentBinding2.cardContainer.removeAllViews();
        Instruments instruments = new Instruments();
        Context context = getContext();
        SavedInstruments savedInstruments = this.savedInstrument;
        Intrinsics.checkNotNull(savedInstruments);
        PaytmBaseView savedCardView2 = instruments.getSavedCardView(context, savedInstruments, true, null);
        Intrinsics.checkNotNull(savedCardView2, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.savedCard.view.SavedCardView");
        SavedCardView savedCardView3 = (SavedCardView) savedCardView2;
        this.savedCardView = savedCardView3;
        if (savedCardView3 != null) {
            FragmentNewCardPaymentBinding fragmentNewCardPaymentBinding3 = this.viewBinding;
            if (fragmentNewCardPaymentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                fragmentNewCardPaymentBinding3 = null;
            }
            fragmentNewCardPaymentBinding3.cardContainer.addView(savedCardView3.getView());
            savedCardView3.setEmiNewCardListener(this);
            savedCardView3.openAutoInstrument(false);
            EmiViewModel emiViewModel = this.emiViewModel;
            if (emiViewModel != null) {
                emiViewModel.setEmiSelectedSavedCard(this.savedInstrument);
            }
        }
        EmiDetailsModel emiDetailsModel = this.emiDetailsModel;
        if (emiDetailsModel != null) {
            if (!emiDetailsModel.getAppliedOffer()) {
                IBankFlowCommunicator iBankFlowCommunicator = this.listener;
                if (iBankFlowCommunicator != null) {
                    iBankFlowCommunicator.showLoaderEmiBankFlow();
                }
                EmiViewModel emiViewModel2 = this.emiViewModel;
                if (emiViewModel2 == null || emiViewModel2 == null) {
                    return;
                }
                SavedInstruments savedInstruments2 = this.savedInstrument;
                EmiDetailsModel emiDetailsModel2 = this.emiDetailsModel;
                emiViewModel2.callOfferApplyApiWithSelectedOffer(emiViewModel2.buildPaymentOptionForSelectedTenure(savedInstruments2, emiDetailsModel2 != null ? ExtensionsKt.getTenure(emiDetailsModel2) : null), this.emiDetailsModel, new Consumer() { // from class: net.one97.paytm.nativesdk.instruments.emi.fragments.AAnYcst
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        EmiFlowCardPaymentFragment.addSavedCard$lambda$13$lambda$12$lambda$11(this.eszJ2B0a, (ResponseDataCarrier) obj);
                    }
                });
                return;
            }
            FragmentNewCardPaymentBinding fragmentNewCardPaymentBinding4 = this.viewBinding;
            if (fragmentNewCardPaymentBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                fragmentNewCardPaymentBinding4 = null;
            }
            fragmentNewCardPaymentBinding4.newCardLoanBreakupView.setVisibility(0);
            FragmentNewCardPaymentBinding fragmentNewCardPaymentBinding5 = this.viewBinding;
            if (fragmentNewCardPaymentBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                fragmentNewCardPaymentBinding = fragmentNewCardPaymentBinding5;
            }
            LoanBreakupView.setData$default(fragmentNewCardPaymentBinding.newCardLoanBreakupView, emiDetailsModel, true, 0.0d, 0.0d, 12, null);
            fetchConvenienceFee(emiDetailsModel.getPayableAmount(), emiDetailsModel.getUnifiedOffersBody());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addSavedCard$lambda$13$lambda$12$lambda$11(EmiFlowCardPaymentFragment emiFlowCardPaymentFragment, ResponseDataCarrier responseDataCarrier) {
        if (!responseDataCarrier.hasError() && responseDataCarrier.getData() != null) {
            emiFlowCardPaymentFragment.emiDetailsModel = (EmiDetailsModel) responseDataCarrier.getData();
            FragmentNewCardPaymentBinding fragmentNewCardPaymentBinding = emiFlowCardPaymentFragment.viewBinding;
            FragmentNewCardPaymentBinding fragmentNewCardPaymentBinding2 = null;
            if (fragmentNewCardPaymentBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                fragmentNewCardPaymentBinding = null;
            }
            fragmentNewCardPaymentBinding.newCardLoanBreakupView.setVisibility(0);
            FragmentNewCardPaymentBinding fragmentNewCardPaymentBinding3 = emiFlowCardPaymentFragment.viewBinding;
            if (fragmentNewCardPaymentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                fragmentNewCardPaymentBinding2 = fragmentNewCardPaymentBinding3;
            }
            LoanBreakupView loanBreakupView = fragmentNewCardPaymentBinding2.newCardLoanBreakupView;
            EmiDetailsModel emiDetailsModel = emiFlowCardPaymentFragment.emiDetailsModel;
            Intrinsics.checkNotNull(emiDetailsModel);
            LoanBreakupView.setData$default(loanBreakupView, emiDetailsModel, true, 0.0d, 0.0d, 12, null);
            EmiDetailsModel emiDetailsModel2 = emiFlowCardPaymentFragment.emiDetailsModel;
            if (emiDetailsModel2 != null) {
                emiFlowCardPaymentFragment.fetchConvenienceFee(emiDetailsModel2.getPayableAmount(), emiDetailsModel2.getUnifiedOffersBody());
            }
        } else if (!responseDataCarrier.isErrorHandled()) {
            emiFlowCardPaymentFragment.handleError(responseDataCarrier.errorMessage(), responseDataCarrier.hasRetry());
        }
        IBankFlowCommunicator iBankFlowCommunicator = emiFlowCardPaymentFragment.listener;
        if (iBankFlowCommunicator != null) {
            iBankFlowCommunicator.hideLoaderEmiBankFlow();
        }
    }

    private final void checkShowKfs() {
        String strPriceWithDecimal;
        PaytmBaseView paytmBaseView = this.debitCreditCardView;
        if (paytmBaseView == null || !(paytmBaseView instanceof DebitCreditCreditCardsView)) {
            return;
        }
        Intrinsics.checkNotNull(paytmBaseView, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.debitCreditcard.view.DebitCreditCreditCardsView");
        DebitCreditCreditCardsView debitCreditCreditCardsView = (DebitCreditCreditCardsView) paytmBaseView;
        EmiDetailsModel emiDetailsModel = this.emiDetailsModel;
        if (emiDetailsModel == null || (strPriceWithDecimal = ExtensionsKt.priceWithDecimal(Double.valueOf(emiDetailsModel.getPayableAmount()))) == null) {
            strPriceWithDecimal = "";
        }
        debitCreditCreditCardsView.setEmiPaySecurelyText(strPriceWithDecimal);
        EmiDetailsModel emiDetailsModel2 = this.emiDetailsModel;
        FragmentNewCardPaymentBinding fragmentNewCardPaymentBinding = null;
        if (!(emiDetailsModel2 != null ? emiDetailsModel2.getShowKfsLink() : false) || this.emiViewModel == null) {
            FragmentNewCardPaymentBinding fragmentNewCardPaymentBinding2 = this.viewBinding;
            if (fragmentNewCardPaymentBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                fragmentNewCardPaymentBinding = fragmentNewCardPaymentBinding2;
            }
            TextView tvKfsText2 = fragmentNewCardPaymentBinding.tvKfsText2;
            Intrinsics.checkNotNullExpressionValue(tvKfsText2, "tvKfsText2");
            ExtensionsKt.gone(tvKfsText2);
            EmiViewModel emiViewModel = this.emiViewModel;
            if (emiViewModel != null) {
                emiViewModel.updateProceedButtonState(false);
                return;
            }
            return;
        }
        FragmentNewCardPaymentBinding fragmentNewCardPaymentBinding3 = this.viewBinding;
        if (fragmentNewCardPaymentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            fragmentNewCardPaymentBinding = fragmentNewCardPaymentBinding3;
        }
        TextView tvKfsText3 = fragmentNewCardPaymentBinding.tvKfsText2;
        Intrinsics.checkNotNullExpressionValue(tvKfsText3, "tvKfsText2");
        ExtensionsKt.visible(tvKfsText3);
        EmiViewModel emiViewModel2 = this.emiViewModel;
        if (emiViewModel2 != null) {
            emiViewModel2.updateProceedButtonState(true);
        }
    }

    private final void fetchConvenienceFee(double payableAmount, UnifiedOfferBody unifiedOfferBody) {
        if (ConvenienceFeeController.INSTANCE.getInstance().isConvenienceFeeEnabled()) {
            IBankFlowCommunicator iBankFlowCommunicator = this.listener;
            if (iBankFlowCommunicator != null) {
                iBankFlowCommunicator.showLoaderEmiBankFlow();
            }
            EmiViewModel emiViewModel = this.emiViewModel;
            if (emiViewModel != null) {
                emiViewModel.fetchConvenienceFee(payableAmount, unifiedOfferBody, this);
            }
        }
    }

    private final void handleError(String errorMessage, Boolean hasRetry) {
        IBankFlowCommunicator iBankFlowCommunicator = this.listener;
        if (iBankFlowCommunicator != null) {
            iBankFlowCommunicator.onErrorOccurred(errorMessage);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCardDetailsFetch$lambda$16$lambda$15(EmiFlowCardPaymentFragment emiFlowCardPaymentFragment, ResponseDataCarrier responseDataCarrier) {
        IBankFlowCommunicator iBankFlowCommunicator = emiFlowCardPaymentFragment.listener;
        if (iBankFlowCommunicator != null) {
            iBankFlowCommunicator.hideLoaderEmiBankFlow();
        }
        if (responseDataCarrier.hasError() || responseDataCarrier.getData() == null) {
            if (responseDataCarrier.isErrorHandled()) {
                return;
            }
            emiFlowCardPaymentFragment.handleError(responseDataCarrier.errorMessage(), responseDataCarrier.hasRetry());
            return;
        }
        emiFlowCardPaymentFragment.emiDetailsModel = (EmiDetailsModel) responseDataCarrier.getData();
        FragmentNewCardPaymentBinding fragmentNewCardPaymentBinding = emiFlowCardPaymentFragment.viewBinding;
        FragmentNewCardPaymentBinding fragmentNewCardPaymentBinding2 = null;
        if (fragmentNewCardPaymentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentNewCardPaymentBinding = null;
        }
        LoanBreakupView newCardLoanBreakupView = fragmentNewCardPaymentBinding.newCardLoanBreakupView;
        Intrinsics.checkNotNullExpressionValue(newCardLoanBreakupView, "newCardLoanBreakupView");
        ExtensionsKt.visible(newCardLoanBreakupView);
        FragmentNewCardPaymentBinding fragmentNewCardPaymentBinding3 = emiFlowCardPaymentFragment.viewBinding;
        if (fragmentNewCardPaymentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            fragmentNewCardPaymentBinding2 = fragmentNewCardPaymentBinding3;
        }
        LoanBreakupView loanBreakupView = fragmentNewCardPaymentBinding2.newCardLoanBreakupView;
        EmiDetailsModel emiDetailsModel = emiFlowCardPaymentFragment.emiDetailsModel;
        Intrinsics.checkNotNull(emiDetailsModel);
        LoanBreakupView.setData$default(loanBreakupView, emiDetailsModel, true, 0.0d, 0.0d, 12, null);
        emiFlowCardPaymentFragment.checkShowKfs();
        EmiDetailsModel emiDetailsModel2 = emiFlowCardPaymentFragment.emiDetailsModel;
        if (emiDetailsModel2 != null) {
            emiFlowCardPaymentFragment.fetchConvenienceFee(emiDetailsModel2.getPayableAmount(), emiDetailsModel2.getUnifiedOffersBody());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$3(EmiFlowCardPaymentFragment emiFlowCardPaymentFragment, View view) {
        EmiDetailsModel emiDetailsModel = emiFlowCardPaymentFragment.emiDetailsModel;
        if (emiDetailsModel == null || !emiDetailsModel.isItemBasedOffer()) {
            return;
        }
        EmiDetailsModel emiDetailsModel2 = emiFlowCardPaymentFragment.emiDetailsModel;
        Intrinsics.checkNotNull(emiDetailsModel2);
        boolean z10 = emiDetailsModel2.getShowKfsLink() && !emiFlowCardPaymentFragment.isKfsShown;
        IBankFlowCommunicator iBankFlowCommunicator = emiFlowCardPaymentFragment.listener;
        if (iBankFlowCommunicator != null) {
            iBankFlowCommunicator.openItemInfoBottomSheet(emiDetailsModel, true, z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$5$lambda$4(EmiFlowCardPaymentFragment emiFlowCardPaymentFragment) {
        try {
            FragmentNewCardPaymentBinding fragmentNewCardPaymentBinding = emiFlowCardPaymentFragment.viewBinding;
            FragmentNewCardPaymentBinding fragmentNewCardPaymentBinding2 = null;
            if (fragmentNewCardPaymentBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                fragmentNewCardPaymentBinding = null;
            }
            NestedScrollView nestedScrollView = fragmentNewCardPaymentBinding.nstdScroolView;
            FragmentNewCardPaymentBinding fragmentNewCardPaymentBinding3 = emiFlowCardPaymentFragment.viewBinding;
            if (fragmentNewCardPaymentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                fragmentNewCardPaymentBinding2 = fragmentNewCardPaymentBinding3;
            }
            nestedScrollView.m7KrVcu(0, fragmentNewCardPaymentBinding2.tvKfsText2.getBottom());
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setNecessaryObjects(EmiViewModel emiViewModel, Q5YIo implViewModel, IBankFlowCommunicator communicator) {
        this.mImplViewModel = implViewModel;
        this.emiViewModel = emiViewModel;
        this.listener = communicator;
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.listeners.EMINewCardAddedListener
    public void goBackDueToCoftUnavailability() {
        IBankFlowCommunicator iBankFlowCommunicator = this.listener;
        if (iBankFlowCommunicator != null) {
            iBankFlowCommunicator.popBackStack();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // net.one97.paytm.nativesdk.instruments.emi.listeners.NewCardCommunicator
    public void onCardDetailsFetch(String cardNumber, BinResponse binDetails, FetchCardDetailsResponse cardDetailsResponse) {
        if (cardDetailsResponse == null || cardNumber == null || cardNumber.length() == 0 || binDetails == null) {
            return;
        }
        this.mFetchCardDetailsResponse = cardDetailsResponse;
        EmiViewModel emiViewModel = this.emiViewModel;
        Intrinsics.checkNotNull(emiViewModel);
        BankData selectedBankData = emiViewModel.getSelectedBankData();
        Intrinsics.checkNotNullExpressionValue(selectedBankData, "getSelectedBankData(...)");
        FetchCardDetailsResponse fetchCardDetailsResponse = this.mFetchCardDetailsResponse;
        Intrinsics.checkNotNull(fetchCardDetailsResponse);
        EmiViewModel emiViewModel2 = this.emiViewModel;
        Intrinsics.checkNotNull(emiViewModel2);
        EmiListNewCardModel emiListNewCardModel = new EmiListNewCardModel(cardNumber, selectedBankData, binDetails, fetchCardDetailsResponse, emiViewModel2.getCardDetail(cardNumber));
        EmiDetailsModel emiDetailsModel = this.emiDetailsModel;
        FragmentNewCardPaymentBinding fragmentNewCardPaymentBinding = null;
        if (emiDetailsModel != null && !emiDetailsModel.getAppliedOffer()) {
            IBankFlowCommunicator iBankFlowCommunicator = this.listener;
            if (iBankFlowCommunicator != null) {
                iBankFlowCommunicator.showLoaderEmiBankFlow();
            }
            EmiViewModel emiViewModel3 = this.emiViewModel;
            if (emiViewModel3 != null) {
                if (emiViewModel3 != null) {
                    emiViewModel3.setEmiSelectedNewCard(emiListNewCardModel);
                }
                EmiDetailsModel emiDetailsModel2 = this.emiDetailsModel;
                emiViewModel3.callOfferApplyApiWithSelectedOffer(emiViewModel3.buildPaymentOptionForSelectedTenure(emiListNewCardModel, emiDetailsModel2 != null ? ExtensionsKt.getTenure(emiDetailsModel2) : null), this.emiDetailsModel, new Consumer() { // from class: net.one97.paytm.nativesdk.instruments.emi.fragments.MY3jR
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        EmiFlowCardPaymentFragment.onCardDetailsFetch$lambda$16$lambda$15(this.eszJ2B0a, (ResponseDataCarrier) obj);
                    }
                });
                return;
            }
            return;
        }
        if (this.emiDetailsModel != null) {
            FragmentNewCardPaymentBinding fragmentNewCardPaymentBinding2 = this.viewBinding;
            if (fragmentNewCardPaymentBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                fragmentNewCardPaymentBinding2 = null;
            }
            LoanBreakupView newCardLoanBreakupView = fragmentNewCardPaymentBinding2.newCardLoanBreakupView;
            Intrinsics.checkNotNullExpressionValue(newCardLoanBreakupView, "newCardLoanBreakupView");
            ExtensionsKt.visible(newCardLoanBreakupView);
            FragmentNewCardPaymentBinding fragmentNewCardPaymentBinding3 = this.viewBinding;
            if (fragmentNewCardPaymentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                fragmentNewCardPaymentBinding = fragmentNewCardPaymentBinding3;
            }
            LoanBreakupView loanBreakupView = fragmentNewCardPaymentBinding.newCardLoanBreakupView;
            EmiDetailsModel emiDetailsModel3 = this.emiDetailsModel;
            Intrinsics.checkNotNull(emiDetailsModel3);
            LoanBreakupView.setData$default(loanBreakupView, emiDetailsModel3, true, 0.0d, 0.0d, 12, null);
            checkShowKfs();
            EmiDetailsModel emiDetailsModel4 = this.emiDetailsModel;
            Intrinsics.checkNotNull(emiDetailsModel4);
            double payableAmount = emiDetailsModel4.getPayableAmount();
            EmiDetailsModel emiDetailsModel5 = this.emiDetailsModel;
            Intrinsics.checkNotNull(emiDetailsModel5);
            fetchConvenienceFee(payableAmount, emiDetailsModel5.getUnifiedOffersBody());
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.listeners.NewCardCommunicator
    public void onCardNumberChanged(String tillEnteredNumber) {
        Intrinsics.checkNotNullParameter(tillEnteredNumber, "tillEnteredNumber");
        FragmentNewCardPaymentBinding fragmentNewCardPaymentBinding = this.viewBinding;
        if (fragmentNewCardPaymentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentNewCardPaymentBinding = null;
        }
        LoanBreakupView newCardLoanBreakupView = fragmentNewCardPaymentBinding.newCardLoanBreakupView;
        Intrinsics.checkNotNullExpressionValue(newCardLoanBreakupView, "newCardLoanBreakupView");
        ExtensionsKt.gone(newCardLoanBreakupView);
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.listeners.ConvenienceFeeFetchListener
    public void onConvenienceFeeError(PaytmSDKRequestClient.ApiResponseError error) {
        IBankFlowCommunicator iBankFlowCommunicator;
        Intrinsics.checkNotNullParameter(error, "error");
        if (getContext() == null || (iBankFlowCommunicator = this.listener) == null) {
            return;
        }
        iBankFlowCommunicator.showProceedButton(true, true);
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.listeners.ConvenienceFeeFetchListener
    public void onConvenienceFeeFetched(double totalConvenienceFee) {
        if (getContext() != null) {
            IBankFlowCommunicator iBankFlowCommunicator = this.listener;
            if (iBankFlowCommunicator != null) {
                iBankFlowCommunicator.hideLoaderEmiBankFlow();
            }
            FragmentNewCardPaymentBinding fragmentNewCardPaymentBinding = null;
            if (totalConvenienceFee <= 0.0d) {
                FragmentNewCardPaymentBinding fragmentNewCardPaymentBinding2 = this.viewBinding;
                if (fragmentNewCardPaymentBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                } else {
                    fragmentNewCardPaymentBinding = fragmentNewCardPaymentBinding2;
                }
                fragmentNewCardPaymentBinding.newCardLoanBreakupView.hideConvenienceFeeText();
                return;
            }
            FragmentNewCardPaymentBinding fragmentNewCardPaymentBinding3 = this.viewBinding;
            if (fragmentNewCardPaymentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                fragmentNewCardPaymentBinding3 = null;
            }
            fragmentNewCardPaymentBinding3.newCardLoanBreakupView.showConvenienceFeeText(getContext(), totalConvenienceFee);
            EmiViewModel emiViewModel = this.emiViewModel;
            if (emiViewModel != null) {
                FragmentNewCardPaymentBinding fragmentNewCardPaymentBinding4 = this.viewBinding;
                if (fragmentNewCardPaymentBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                } else {
                    fragmentNewCardPaymentBinding = fragmentNewCardPaymentBinding4;
                }
                TextView tvKfsText2 = fragmentNewCardPaymentBinding.tvKfsText2;
                Intrinsics.checkNotNullExpressionValue(tvKfsText2, "tvKfsText2");
                boolean z10 = tvKfsText2.getVisibility() == 0;
                EmiDetailsModel emiDetailsModel = this.emiDetailsModel;
                Intrinsics.checkNotNull(emiDetailsModel);
                emiViewModel.updateProceedButtonEmiAmount(z10, emiDetailsModel.getPayableAmount());
            }
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        SavedInstruments savedInstruments;
        Object serializable;
        EmiListNewCardModel emiListNewCardModel;
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        EmiDetailsModel emiDetailsModel = null;
        String string = arguments != null ? arguments.getString(KEY_CARD_KIND) : null;
        if (Intrinsics.areEqual(string, "NEW_CARD")) {
            this.cardKind = Companion.CARDKIND.NEW_CARD;
            Bundle arguments2 = getArguments();
            if (arguments2 != null && arguments2.containsKey(KEY_NEW_CARD_DETAILS)) {
                Bundle arguments3 = getArguments();
                if (arguments3 != null) {
                    emiListNewCardModel = (EmiListNewCardModel) (Build.VERSION.SDK_INT >= 33 ? (Parcelable) arguments3.getParcelable(KEY_NEW_CARD_DETAILS, EmiListNewCardModel.class) : arguments3.getParcelable(KEY_NEW_CARD_DETAILS));
                } else {
                    emiListNewCardModel = null;
                }
                this.newCardDetails = emiListNewCardModel;
            }
        } else if (Intrinsics.areEqual(string, UtilsConstants.SAVED_CARD)) {
            this.cardKind = Companion.CARDKIND.SAVED_CARD;
            Bundle arguments4 = getArguments();
            if (arguments4 != null) {
                if (Build.VERSION.SDK_INT >= 33) {
                    serializable = arguments4.getSerializable(KEY_SAVED_INSTRUMENT, SavedInstruments.class);
                } else {
                    Object serializable2 = arguments4.getSerializable(KEY_SAVED_INSTRUMENT);
                    if (serializable2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type net.one97.paytm.nativesdk.common.model.SavedInstruments");
                    }
                    serializable = (SavedInstruments) serializable2;
                }
                savedInstruments = (SavedInstruments) serializable;
            } else {
                savedInstruments = null;
            }
            this.savedInstrument = savedInstruments;
        }
        Bundle arguments5 = getArguments();
        if (arguments5 == null || !arguments5.containsKey(KEY_EMI_DETAILS_MODEL)) {
            return;
        }
        Bundle arguments6 = getArguments();
        if (arguments6 != null) {
            emiDetailsModel = (EmiDetailsModel) (Build.VERSION.SDK_INT >= 33 ? (Parcelable) arguments6.getParcelable(KEY_EMI_DETAILS_MODEL, EmiDetailsModel.class) : arguments6.getParcelable(KEY_EMI_DETAILS_MODEL));
        }
        this.emiDetailsModel = emiDetailsModel;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateView(inflater, container, savedInstanceState);
        FragmentNewCardPaymentBinding fragmentNewCardPaymentBinding = (FragmentNewCardPaymentBinding) androidx.databinding.W7Cnq5.oZ7qYn(inflater, R.layout.fragment_new_card_payment, container, false);
        this.viewBinding = fragmentNewCardPaymentBinding;
        if (fragmentNewCardPaymentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentNewCardPaymentBinding = null;
        }
        return fragmentNewCardPaymentBinding.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        SavedCardView savedCardView = this.savedCardView;
        if (savedCardView != null) {
            savedCardView.setSelected(false);
            savedCardView.closeView();
        }
        this.savedCardView = null;
        PaytmBaseView paytmBaseView = this.debitCreditCardView;
        if (paytmBaseView != null) {
            paytmBaseView.setSelected(false);
            paytmBaseView.closeView();
        }
        this.debitCreditCardView = null;
        EmiViewModel emiViewModel = this.emiViewModel;
        if (emiViewModel != null) {
            emiViewModel.invalidateNewCardSelection();
        }
        EmiViewModel emiViewModel2 = this.emiViewModel;
        if (emiViewModel2 != null) {
            emiViewModel2.nullifyConvenienceFeeListener();
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.listeners.EMINewCardAddedListener
    public void onNewCardAdded(String cardInfo, String cardHash, CardDetails cardDetail, BankData emiBankData) {
        EmiViewModel emiViewModel = this.emiViewModel;
        if (emiViewModel != null) {
            emiViewModel.setCardInfo(cardInfo);
            emiViewModel.setEmiSelectedSavedCard(this.savedInstrument);
            IBankFlowCommunicator iBankFlowCommunicator = this.listener;
            if (iBankFlowCommunicator != null) {
                SavedInstruments savedInstruments = this.savedInstrument;
                Intrinsics.checkNotNull(savedInstruments);
                EmiDetailsModel emiDetailsModel = this.emiDetailsModel;
                Intrinsics.checkNotNull(emiDetailsModel);
                iBankFlowCommunicator.proceedForPayment(savedInstruments, emiDetailsModel);
            }
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.listeners.NewCardCommunicator
    public void onProceedButtonClicked(String cardNumber, BinResponse binResponse, String cardInfo) {
        IBankFlowCommunicator iBankFlowCommunicator;
        if (cardNumber == null || cardNumber.length() == 0 || binResponse == null || this.mFetchCardDetailsResponse == null || this.emiViewModel == null) {
            return;
        }
        EmiViewModel emiViewModel = this.emiViewModel;
        Intrinsics.checkNotNull(emiViewModel);
        BankData selectedBankData = emiViewModel.getSelectedBankData();
        Intrinsics.checkNotNullExpressionValue(selectedBankData, "getSelectedBankData(...)");
        FetchCardDetailsResponse fetchCardDetailsResponse = this.mFetchCardDetailsResponse;
        Intrinsics.checkNotNull(fetchCardDetailsResponse);
        EmiViewModel emiViewModel2 = this.emiViewModel;
        Intrinsics.checkNotNull(emiViewModel2);
        EmiListNewCardModel emiListNewCardModel = new EmiListNewCardModel(cardNumber, selectedBankData, binResponse, fetchCardDetailsResponse, emiViewModel2.getCardDetail(cardNumber));
        EmiViewModel emiViewModel3 = this.emiViewModel;
        if (emiViewModel3 != null) {
            emiViewModel3.setCardInfo(cardInfo);
        }
        EmiViewModel emiViewModel4 = this.emiViewModel;
        if (emiViewModel4 != null) {
            emiViewModel4.setEmiSelectedNewCard(emiListNewCardModel);
        }
        EmiDetailsModel emiDetailsModel = this.emiDetailsModel;
        if (emiDetailsModel == null || (iBankFlowCommunicator = this.listener) == null) {
            return;
        }
        iBankFlowCommunicator.proceedForPayment(emiListNewCardModel, emiDetailsModel);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        BinResponse binResponse;
        Body body;
        BinDetail binDetail;
        String issuingBankRegional;
        BinResponse binResponse2;
        Body body2;
        BinDetail binDetail2;
        String paymentMode;
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.emiViewModel == null) {
            super.onViewCreated(view, savedInstanceState);
            return;
        }
        super.onViewCreated(view, savedInstanceState);
        Companion.CARDKIND cardkind = this.cardKind;
        if (cardkind == Companion.CARDKIND.NEW_CARD) {
            addNewCard();
        } else if (cardkind == Companion.CARDKIND.SAVED_CARD) {
            addSavedCard();
        }
        IBankFlowCommunicator iBankFlowCommunicator = this.listener;
        if (iBankFlowCommunicator != null) {
            iBankFlowCommunicator.showProceedButton(true, false);
        }
        if ((this.mImplViewModel instanceof GridBottomSheetViewModel) && getContext() != null) {
            if (this.savedInstrument != null) {
                IBankFlowCommunicator iBankFlowCommunicator2 = this.listener;
                if (iBankFlowCommunicator2 != null) {
                    String string2 = requireContext().getString(R.string.pg_enter_cvv_emi_plan_confirm_title_new);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    iBankFlowCommunicator2.setBottomSheetTitleFromFragments(string2);
                }
            } else if (this.newCardDetails != null) {
                String string3 = requireContext().getString(R.string.pg_enter_your_card_details);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                EmiListNewCardModel emiListNewCardModel = this.newCardDetails;
                if (emiListNewCardModel != null && (binResponse2 = emiListNewCardModel.getBinResponse()) != null && (body2 = binResponse2.getBody()) != null && (binDetail2 = body2.getBinDetail()) != null && (paymentMode = binDetail2.getPaymentMode()) != null) {
                    if (Intrinsics.areEqual(paymentMode, "CREDIT_CARD")) {
                        string = requireContext().getString(R.string.pg_enter_card_debit_details, "Credit Card");
                    } else {
                        string = Intrinsics.areEqual(paymentMode, "DEBIT_CARD") ? requireContext().getString(R.string.pg_enter_card_debit_details, "Debit Card") : string3;
                    }
                    if (string != null) {
                        string3 = string;
                    }
                }
                IBankFlowCommunicator iBankFlowCommunicator3 = this.listener;
                if (iBankFlowCommunicator3 != null) {
                    iBankFlowCommunicator3.setBottomSheetTitleFromFragments(string3);
                }
            }
        }
        FragmentNewCardPaymentBinding fragmentNewCardPaymentBinding = this.viewBinding;
        FragmentNewCardPaymentBinding fragmentNewCardPaymentBinding2 = null;
        if (fragmentNewCardPaymentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentNewCardPaymentBinding = null;
        }
        TextView tvBankName = fragmentNewCardPaymentBinding.tvBankName;
        Intrinsics.checkNotNullExpressionValue(tvBankName, "tvBankName");
        ExtensionsKt.gone(tvBankName);
        EmiListNewCardModel emiListNewCardModel2 = this.newCardDetails;
        if (emiListNewCardModel2 != null && emiListNewCardModel2 != null && (binResponse = emiListNewCardModel2.getBinResponse()) != null && (body = binResponse.getBody()) != null && (binDetail = body.getBinDetail()) != null && (issuingBankRegional = binDetail.getIssuingBankRegional()) != null) {
            FragmentNewCardPaymentBinding fragmentNewCardPaymentBinding3 = this.viewBinding;
            if (fragmentNewCardPaymentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                fragmentNewCardPaymentBinding3 = null;
            }
            TextView tvBankName2 = fragmentNewCardPaymentBinding3.tvBankName;
            Intrinsics.checkNotNullExpressionValue(tvBankName2, "tvBankName");
            ExtensionsKt.visible(tvBankName2);
            FragmentNewCardPaymentBinding fragmentNewCardPaymentBinding4 = this.viewBinding;
            if (fragmentNewCardPaymentBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                fragmentNewCardPaymentBinding4 = null;
            }
            fragmentNewCardPaymentBinding4.tvBankName.setText(issuingBankRegional);
        }
        FragmentNewCardPaymentBinding fragmentNewCardPaymentBinding5 = this.viewBinding;
        if (fragmentNewCardPaymentBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            fragmentNewCardPaymentBinding5 = null;
        }
        fragmentNewCardPaymentBinding5.newCardLoanBreakupView.setLoanBreakupViewInfoOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.emi.fragments.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                EmiFlowCardPaymentFragment.onViewCreated$lambda$3(this.njNibPNp, view2);
            }
        });
        EmiDetailsModel emiDetailsModel = this.emiDetailsModel;
        if (emiDetailsModel != null) {
            Intrinsics.checkNotNull(emiDetailsModel);
            if (!emiDetailsModel.getShowKfsLink() || this.emiViewModel == null) {
                FragmentNewCardPaymentBinding fragmentNewCardPaymentBinding6 = this.viewBinding;
                if (fragmentNewCardPaymentBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    fragmentNewCardPaymentBinding6 = null;
                }
                TextView tvKfsText2 = fragmentNewCardPaymentBinding6.tvKfsText2;
                Intrinsics.checkNotNullExpressionValue(tvKfsText2, "tvKfsText2");
                ExtensionsKt.gone(tvKfsText2);
            } else {
                EmiDetailsModel emiDetailsModel2 = this.emiDetailsModel;
                Intrinsics.checkNotNull(emiDetailsModel2);
                boolean showLendingConsent = emiDetailsModel2.getShowLendingConsent();
                if (getContext() != null) {
                    EmiViewModel emiViewModel = this.emiViewModel;
                    Intrinsics.checkNotNull(emiViewModel);
                    emiViewModel.updateProceedButtonState(true);
                    FragmentNewCardPaymentBinding fragmentNewCardPaymentBinding7 = this.viewBinding;
                    if (fragmentNewCardPaymentBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                        fragmentNewCardPaymentBinding7 = null;
                    }
                    TextView tvKfsText3 = fragmentNewCardPaymentBinding7.tvKfsText2;
                    Intrinsics.checkNotNullExpressionValue(tvKfsText3, "tvKfsText2");
                    ExtensionsKt.visible(tvKfsText3);
                    EmiDetailsModel emiDetailsModel3 = this.emiDetailsModel;
                    Intrinsics.checkNotNull(emiDetailsModel3);
                    String strValueOf = String.valueOf(emiDetailsModel3.getPayableAmount());
                    Context contextRequireContext = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    SpannableStringBuilder kfsSpannableString = ViewKeyboardUtils.getKfsSpannableString(showLendingConsent, contextRequireContext, new EmiFlowCardPaymentFragment$onViewCreated$4$kfsCharSequence$1(this, strValueOf, showLendingConsent));
                    FragmentNewCardPaymentBinding fragmentNewCardPaymentBinding8 = this.viewBinding;
                    if (fragmentNewCardPaymentBinding8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                        fragmentNewCardPaymentBinding8 = null;
                    }
                    fragmentNewCardPaymentBinding8.tvKfsText2.setText(kfsSpannableString);
                    FragmentNewCardPaymentBinding fragmentNewCardPaymentBinding9 = this.viewBinding;
                    if (fragmentNewCardPaymentBinding9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                        fragmentNewCardPaymentBinding9 = null;
                    }
                    fragmentNewCardPaymentBinding9.tvKfsText2.setMovementMethod(LinkMovementMethod.getInstance());
                    new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.instruments.emi.fragments.LNd998w
                        @Override // java.lang.Runnable
                        public final void run() {
                            EmiFlowCardPaymentFragment.onViewCreated$lambda$5$lambda$4(this.njNibPNp);
                        }
                    }, 1000L);
                }
            }
        }
        if (this.newCardDetails == null) {
            FragmentNewCardPaymentBinding fragmentNewCardPaymentBinding10 = this.viewBinding;
            if (fragmentNewCardPaymentBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                fragmentNewCardPaymentBinding2 = fragmentNewCardPaymentBinding10;
            }
            TextView tvKfsText4 = fragmentNewCardPaymentBinding2.tvKfsText2;
            Intrinsics.checkNotNullExpressionValue(tvKfsText4, "tvKfsText2");
            ExtensionsKt.gone(tvKfsText4);
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.listeners.NewCardCommunicator, net.one97.paytm.nativesdk.instruments.emi.listeners.EMINewCardAddedListener
    public void setCoFTData(boolean isToSaveCard, boolean isEligibleForCoFT, boolean isCoFTConsentGiven) {
        EmiViewModel emiViewModel = this.emiViewModel;
        if (emiViewModel != null) {
            emiViewModel.isToSaveCard = isToSaveCard;
        }
        if (emiViewModel != null) {
            emiViewModel.isEligibleForCoFT = isEligibleForCoFT;
        }
        if (emiViewModel != null) {
            emiViewModel.isCoFTConsentGiven = isCoFTConsentGiven;
        }
    }

    private EmiFlowCardPaymentFragment() {
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.listeners.NewCardCommunicator
    public void onBinFetched(BinResponse binDetails) {
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.listeners.EMINewCardAddedListener
    public void setBankOfferCFDetails(ArrayList<PaymentIntent> paymentIntent, double instrumentConvenienceFee, EmiDetailsModel emiDetailsModel, TransactionProcessor txnProcessor) {
    }
}
