package net.one97.paytm.nativesdk.instruments.emi.savedCardList;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.ZKBAd;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.nativesdk.ConvenienceFeeController;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.CardEmiUtils;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.common.model.ApplyPromoRequest;
import net.one97.paytm.nativesdk.common.model.CardDetails;
import net.one97.paytm.nativesdk.common.model.ResponseDataCarrier;
import net.one97.paytm.nativesdk.common.model.SavedInstruments;
import net.one97.paytm.nativesdk.common.model.applyOffer.UnifiedOfferBody;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.databinding.FragmentBankFlowEmiSavedCardListBinding;
import net.one97.paytm.nativesdk.emi.EmiDetailsModel;
import net.one97.paytm.nativesdk.emi.adapter.EmiListNewCardModel;
import net.one97.paytm.nativesdk.emiSubvention.models.BankData;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.viewmodel.GridBottomSheetViewModel;
import net.one97.paytm.nativesdk.instruments.emi.fragments.EmiFlowCardPaymentFragment;
import net.one97.paytm.nativesdk.instruments.emi.listeners.ConvenienceFeeFetchListener;
import net.one97.paytm.nativesdk.instruments.emi.savedCardList.adapter.BankFlowCardListItem;
import net.one97.paytm.nativesdk.instruments.emi.savedCardList.adapter.EmiSavedCardListAdapter2;
import net.one97.paytm.nativesdk.instruments.emi.savedCardList.listener.IBankFlowCommunicator;
import net.one97.paytm.nativesdk.instruments.emi.savedCardList.listener.OpenItemBreakupBottomSheetListener;
import net.one97.paytm.nativesdk.instruments.emi.viewmodel.EmiViewModel;
import net.one97.storefront.utils.SFConstants;
import p562sd.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \\2\u00020\u00012\u00020\u0002:\u0001\\B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000e\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001e\u001a\u00020\u00072\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\"\u001a\u00020\u00072\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J-\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010%\u001a\u00020$2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b)\u0010*J!\u0010,\u001a\u00020\u00072\u0006\u0010+\u001a\u00020(2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020\u00072\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J'\u00108\u001a\u00020\u00072\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u0002042\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u00072\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b:\u00101R\"\u0010<\u001a\u00020;8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u0018\u0010C\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010F\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR$\u0010J\u001a\u0012\u0012\u0004\u0012\u0002020Hj\b\u0012\u0004\u0012\u000202`I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010M\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010OR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010PR\u0018\u0010Q\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u001e\u0010S\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010U\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010X\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR*\u0010[\u001a\u0016\u0012\u0004\u0012\u00020Z\u0018\u00010Hj\n\u0012\u0004\u0012\u00020Z\u0018\u0001`I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010K¨\u0006]"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/BankFlowEmiSavedCardListFragment;", "Lsd/W7Cnq5;", "Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/adapter/EmiSavedCardListAdapter2$OnItemClickListener;", "<init>", "()V", "Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/adapter/BankFlowCardListItem$EmiSavedCardListItem;", "cardItem", "", "handlePayment", "(Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/adapter/BankFlowCardListItem$EmiSavedCardListItem;)V", "", "errorMessage", "", "hasRetry", "handleError", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/listener/IBankFlowCommunicator;", "listener", "setListener", "(Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/listener/IBankFlowCommunicator;)V", "Lnet/one97/paytm/nativesdk/instruments/emi/viewmodel/EmiViewModel;", "emiViewModel", "setViewModel", "(Lnet/one97/paytm/nativesdk/instruments/emi/viewmodel/EmiViewModel;)V", "Landroidx/lifecycle/Q5YIo;", "viewModel", "setImplViewModel", "(Landroidx/lifecycle/Q5YIo;)V", "Landroidx/lifecycle/ZKBAd;", "controller", "setProgressBarController", "(Landroidx/lifecycle/ZKBAd;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "position", "onItemClicked", "(I)V", "Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/adapter/BankFlowCardListItem;", BaseViewModel.PaymentType.CARD, "", "finalTxnAmount", "Lnet/one97/paytm/nativesdk/common/model/applyOffer/UnifiedOfferBody;", "unifiedOfferBody", "fetchConvFee", "(Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/adapter/BankFlowCardListItem;DLnet/one97/paytm/nativesdk/common/model/applyOffer/UnifiedOfferBody;)V", "onProceedButtonClicked", "Lnet/one97/paytm/nativesdk/databinding/FragmentBankFlowEmiSavedCardListBinding;", "binding", "Lnet/one97/paytm/nativesdk/databinding/FragmentBankFlowEmiSavedCardListBinding;", "getBinding", "()Lnet/one97/paytm/nativesdk/databinding/FragmentBankFlowEmiSavedCardListBinding;", "setBinding", "(Lnet/one97/paytm/nativesdk/databinding/FragmentBankFlowEmiSavedCardListBinding;)V", "Lnet/one97/paytm/nativesdk/emiSubvention/models/BankData;", BankFlowEmiSavedCardListFragment.BANK_DATA, "Lnet/one97/paytm/nativesdk/emiSubvention/models/BankData;", "Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;", "emiDetailsModel", "Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "savedCardItemList", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/adapter/EmiSavedCardListAdapter2;", "adapter", "Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/adapter/EmiSavedCardListAdapter2;", "Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/listener/IBankFlowCommunicator;", "Lnet/one97/paytm/nativesdk/instruments/emi/viewmodel/EmiViewModel;", "mImplViewModel", "Landroidx/lifecycle/Q5YIo;", "progressBarController2", "Landroidx/lifecycle/ZKBAd;", "currentSelectedPosition", "I", "Ljava/util/concurrent/atomic/AtomicBoolean;", "callInProgress", "Ljava/util/concurrent/atomic/AtomicBoolean;", "", "allCachedAndSavedCards", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankFlowEmiSavedCardListFragment extends W7Cnq5 implements EmiSavedCardListAdapter2.OnItemClickListener {
    private static final String ALL_CARDS = "allCards";
    private static final String BANK_DATA = "bankData";
    private static final String EMI_DETAILS = "emiDetails";
    private EmiSavedCardListAdapter2 adapter;
    private ArrayList<Object> allCachedAndSavedCards;
    private BankData bankData;
    public FragmentBankFlowEmiSavedCardListBinding binding;
    private final AtomicBoolean callInProgress;
    private int currentSelectedPosition;
    private EmiDetailsModel emiDetailsModel;
    private EmiViewModel emiViewModel;
    private IBankFlowCommunicator listener;
    private Q5YIo mImplViewModel;
    private ZKBAd progressBarController2;
    private final ArrayList<BankFlowCardListItem> savedCardItemList;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jk\u0010\u0015\u001a\u00020\u00142\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u001a\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u0012¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019¨\u0006\u001c"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/BankFlowEmiSavedCardListFragment$Companion;", "", "<init>", "()V", "Lnet/one97/paytm/nativesdk/emiSubvention/models/BankData;", BankFlowEmiSavedCardListFragment.BANK_DATA, "Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;", "emiDetailsModel", "Lnet/one97/paytm/nativesdk/instruments/emi/viewmodel/EmiViewModel;", "emiViewModel", "Landroidx/lifecycle/Q5YIo;", "mImplViewModel", "Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/listener/IBankFlowCommunicator;", "communicator", "Landroidx/lifecycle/ZKBAd;", "", "emiProceedButtonProgressBarController", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "allCachedAndSavedCards", "Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/BankFlowEmiSavedCardListFragment;", "newInstance", "(Lnet/one97/paytm/nativesdk/emiSubvention/models/BankData;Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;Lnet/one97/paytm/nativesdk/instruments/emi/viewmodel/EmiViewModel;Landroidx/lifecycle/Q5YIo;Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/listener/IBankFlowCommunicator;Landroidx/lifecycle/ZKBAd;Ljava/util/ArrayList;)Lnet/one97/paytm/nativesdk/instruments/emi/savedCardList/BankFlowEmiSavedCardListFragment;", "", "BANK_DATA", "Ljava/lang/String;", "EMI_DETAILS", "ALL_CARDS", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final BankFlowEmiSavedCardListFragment newInstance(BankData bankData, EmiDetailsModel emiDetailsModel, EmiViewModel emiViewModel, Q5YIo mImplViewModel, IBankFlowCommunicator communicator, ZKBAd emiProceedButtonProgressBarController, ArrayList<Object> allCachedAndSavedCards) {
            BankFlowEmiSavedCardListFragment bankFlowEmiSavedCardListFragment = new BankFlowEmiSavedCardListFragment(null);
            if (bankData != null) {
                Bundle bundle = new Bundle();
                bundle.putParcelable(BankFlowEmiSavedCardListFragment.BANK_DATA, bankData);
                bundle.putParcelable(BankFlowEmiSavedCardListFragment.EMI_DETAILS, emiDetailsModel);
                if (allCachedAndSavedCards != null) {
                    bundle.putSerializable(BankFlowEmiSavedCardListFragment.ALL_CARDS, allCachedAndSavedCards);
                }
                bankFlowEmiSavedCardListFragment.setArguments(bundle);
                if (emiViewModel != null) {
                    bankFlowEmiSavedCardListFragment.setViewModel(emiViewModel);
                }
                if (mImplViewModel != null) {
                    bankFlowEmiSavedCardListFragment.setImplViewModel(mImplViewModel);
                }
                if (communicator != null) {
                    bankFlowEmiSavedCardListFragment.setListener(communicator);
                }
                if (emiProceedButtonProgressBarController != null) {
                    bankFlowEmiSavedCardListFragment.setProgressBarController(emiProceedButtonProgressBarController);
                }
            }
            return bankFlowEmiSavedCardListFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.instruments.emi.savedCardList.BankFlowEmiSavedCardListFragment$onCreate$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.paytm.nativesdk.instruments.emi.savedCardList.BankFlowEmiSavedCardListFragment$onCreate$2", f = "BankFlowEmiSavedCardListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: net.one97.paytm.nativesdk.instruments.emi.savedCardList.BankFlowEmiSavedCardListFragment$onCreate$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "net.one97.paytm.nativesdk.instruments.emi.savedCardList.BankFlowEmiSavedCardListFragment$onCreate$2$3", f = "BankFlowEmiSavedCardListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass3 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ BankFlowEmiSavedCardListFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(BankFlowEmiSavedCardListFragment bankFlowEmiSavedCardListFragment, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.this$0 = bankFlowEmiSavedCardListFragment;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0(BankFlowEmiSavedCardListFragment bankFlowEmiSavedCardListFragment, Boolean bool) {
                if (bankFlowEmiSavedCardListFragment.currentSelectedPosition >= 0 && bankFlowEmiSavedCardListFragment.currentSelectedPosition < bankFlowEmiSavedCardListFragment.savedCardItemList.size() && (bankFlowEmiSavedCardListFragment.savedCardItemList.get(bankFlowEmiSavedCardListFragment.currentSelectedPosition) instanceof BankFlowCardListItem.EmiSavedCardListItem)) {
                    Object obj = bankFlowEmiSavedCardListFragment.savedCardItemList.get(bankFlowEmiSavedCardListFragment.currentSelectedPosition);
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.emi.savedCardList.adapter.BankFlowCardListItem.EmiSavedCardListItem");
                    ((BankFlowCardListItem.EmiSavedCardListItem) obj).setShowProgress(bool.booleanValue());
                    EmiSavedCardListAdapter2 emiSavedCardListAdapter2 = bankFlowEmiSavedCardListFragment.adapter;
                    if (emiSavedCardListAdapter2 != null) {
                        emiSavedCardListAdapter2.notifyItemChanged(bankFlowEmiSavedCardListFragment.currentSelectedPosition);
                    }
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ZKBAd zKBAd = this.this$0.progressBarController2;
                if (zKBAd != null) {
                    final BankFlowEmiSavedCardListFragment bankFlowEmiSavedCardListFragment = this.this$0;
                    zKBAd.observe(bankFlowEmiSavedCardListFragment, new BankFlowEmiSavedCardListFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: net.one97.paytm.nativesdk.instruments.emi.savedCardList.LNd998w
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return BankFlowEmiSavedCardListFragment.AnonymousClass2.AnonymousClass3.invokeSuspend$lambda$0(bankFlowEmiSavedCardListFragment, (Boolean) obj2);
                        }
                    }));
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((AnonymousClass3) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BankFlowEmiSavedCardListFragment.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String lastFourDigit;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BankFlowEmiSavedCardListFragment.this.savedCardItemList.clear();
            if (ExtensionsKt.isNotNullNotEmpty(BankFlowEmiSavedCardListFragment.this.allCachedAndSavedCards)) {
                ArrayList arrayList = BankFlowEmiSavedCardListFragment.this.allCachedAndSavedCards;
                if (arrayList != null) {
                    BankFlowEmiSavedCardListFragment bankFlowEmiSavedCardListFragment = BankFlowEmiSavedCardListFragment.this;
                    for (Object obj2 : arrayList) {
                        if (obj2 instanceof SavedInstruments) {
                            ArrayList arrayList2 = bankFlowEmiSavedCardListFragment.savedCardItemList;
                            SavedInstruments savedInstruments = (SavedInstruments) obj2;
                            String lastFourDigit2 = savedInstruments.getCardDetails().getLastFourDigit();
                            Intrinsics.checkNotNullExpressionValue(lastFourDigit2, "getLastFourDigit(...)");
                            String bankNameRegional = savedInstruments.getBankNameRegional();
                            Intrinsics.checkNotNullExpressionValue(bankNameRegional, "getBankNameRegional(...)");
                            String strGenerateUrlForSavedInstruments = ExtensionsKt.isNotNullNotBlank(savedInstruments.getbankLogoUrl()) ? savedInstruments.getbankLogoUrl() : NetworkUrlUtils.generateUrlForSavedInstruments(savedInstruments.getIssuingBankCode());
                            Intrinsics.checkNotNull(strGenerateUrlForSavedInstruments);
                            String cardTypeRegional = savedInstruments.getCardTypeRegional();
                            Intrinsics.checkNotNullExpressionValue(cardTypeRegional, "getCardTypeRegional(...)");
                            arrayList2.add(new BankFlowCardListItem.EmiSavedCardListItem(lastFourDigit2, bankNameRegional, strGenerateUrlForSavedInstruments, cardTypeRegional, savedInstruments.getCardDetails().isCvvRequired(), bankFlowEmiSavedCardListFragment.emiDetailsModel, savedInstruments, false, false, 384, null));
                        } else if (obj2 instanceof EmiListNewCardModel) {
                            ArrayList arrayList3 = bankFlowEmiSavedCardListFragment.savedCardItemList;
                            EmiListNewCardModel emiListNewCardModel = (EmiListNewCardModel) obj2;
                            CardDetails cardDetails = emiListNewCardModel.getCardDetails();
                            if (cardDetails == null || (lastFourDigit = cardDetails.getLastFourDigit()) == null) {
                                lastFourDigit = "";
                            }
                            String str = lastFourDigit;
                            String bankNameRegional2 = emiListNewCardModel.getBankData().getBankNameRegional();
                            Intrinsics.checkNotNullExpressionValue(bankNameRegional2, "getBankNameRegional(...)");
                            String bankLogoUrl = ExtensionsKt.isNotNullNotBlank(emiListNewCardModel.getBankData().getBankLogoUrl()) ? emiListNewCardModel.getBankData().getBankLogoUrl() : NetworkUrlUtils.generateUrlForSavedInstruments(emiListNewCardModel.getBankData().getBankCode());
                            Intrinsics.checkNotNull(bankLogoUrl);
                            String cardType = emiListNewCardModel.getBankData().getCardType();
                            Intrinsics.checkNotNullExpressionValue(cardType, "getCardType(...)");
                            arrayList3.add(new BankFlowCardListItem.EmiNewCardListItem(str, bankNameRegional2, bankLogoUrl, cardType, bankFlowEmiSavedCardListFragment.emiDetailsModel, emiListNewCardModel, false, 64, null));
                        }
                    }
                }
            } else {
                BankData bankData = BankFlowEmiSavedCardListFragment.this.bankData;
                String bankCode = bankData != null ? bankData.getBankCode() : null;
                BankData bankData2 = BankFlowEmiSavedCardListFragment.this.bankData;
                List<SavedInstruments> emiEnabledCardListOfBank = CardEmiUtils.getEmiEnabledCardListOfBank(bankCode, bankData2 != null ? bankData2.getCardType() : null);
                BankFlowEmiSavedCardListFragment bankFlowEmiSavedCardListFragment2 = BankFlowEmiSavedCardListFragment.this;
                for (SavedInstruments savedInstruments2 : emiEnabledCardListOfBank) {
                    ArrayList arrayList4 = bankFlowEmiSavedCardListFragment2.savedCardItemList;
                    String lastFourDigit3 = savedInstruments2.getCardDetails().getLastFourDigit();
                    Intrinsics.checkNotNullExpressionValue(lastFourDigit3, "getLastFourDigit(...)");
                    String bankNameRegional3 = savedInstruments2.getBankNameRegional();
                    Intrinsics.checkNotNullExpressionValue(bankNameRegional3, "getBankNameRegional(...)");
                    String strGenerateUrlForSavedInstruments2 = ExtensionsKt.isNotNullNotBlank(savedInstruments2.getbankLogoUrl()) ? savedInstruments2.getbankLogoUrl() : NetworkUrlUtils.generateUrlForSavedInstruments(savedInstruments2.getIssuingBankCode());
                    Intrinsics.checkNotNull(strGenerateUrlForSavedInstruments2);
                    String cardTypeRegional2 = savedInstruments2.getCardTypeRegional();
                    Intrinsics.checkNotNullExpressionValue(cardTypeRegional2, "getCardTypeRegional(...)");
                    arrayList4.add(new BankFlowCardListItem.EmiSavedCardListItem(lastFourDigit3, bankNameRegional3, strGenerateUrlForSavedInstruments2, cardTypeRegional2, savedInstruments2.getCardDetails().isCvvRequired(), bankFlowEmiSavedCardListFragment2.emiDetailsModel, savedInstruments2, false, false, 384, null));
                }
            }
            BankFlowEmiSavedCardListFragment.this.savedCardItemList.add(new BankFlowCardListItem.BankFlowEmiNewCardItem(BankFlowEmiSavedCardListFragment.this.emiDetailsModel));
            Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.eLbhX59K()), null, null, new AnonymousClass3(BankFlowEmiSavedCardListFragment.this, null), 3, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public /* synthetic */ BankFlowEmiSavedCardListFragment(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final void handleError(String errorMessage, Boolean hasRetry) {
        IBankFlowCommunicator iBankFlowCommunicator = this.listener;
        if (iBankFlowCommunicator != null) {
            iBankFlowCommunicator.onErrorOccurred(errorMessage);
        }
    }

    private final void handlePayment(BankFlowCardListItem.EmiSavedCardListItem cardItem) {
        IBankFlowCommunicator iBankFlowCommunicator;
        SavedInstruments savedInstruments = cardItem.getSavedInstruments();
        if (savedInstruments != null) {
            if (cardItem.isCvvRequired()) {
                EmiFlowCardPaymentFragment instanceForSavedCard = EmiFlowCardPaymentFragment.INSTANCE.getInstanceForSavedCard(savedInstruments, cardItem.getEmiDetailsModel(), this.emiViewModel, this.mImplViewModel, this.listener);
                IBankFlowCommunicator iBankFlowCommunicator2 = this.listener;
                if (iBankFlowCommunicator2 != null) {
                    String name = EmiFlowCardPaymentFragment.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    iBankFlowCommunicator2.addFragmentEmibankFlow(instanceForSavedCard, name);
                    return;
                }
                return;
            }
            EmiViewModel emiViewModel = this.emiViewModel;
            if (emiViewModel != null) {
                emiViewModel.setCardInfo(CardEmiUtils.generateCardInfo(savedInstruments, ""));
            }
            EmiViewModel emiViewModel2 = this.emiViewModel;
            if (emiViewModel2 != null) {
                emiViewModel2.setEmiSelectedSavedCard(savedInstruments);
            }
            if (cardItem.getSavedInstruments() == null || cardItem.getEmiDetailsModel() == null || (iBankFlowCommunicator = this.listener) == null) {
                return;
            }
            SavedInstruments savedInstruments2 = cardItem.getSavedInstruments();
            Intrinsics.checkNotNull(savedInstruments2);
            EmiDetailsModel emiDetailsModel = cardItem.getEmiDetailsModel();
            Intrinsics.checkNotNull(emiDetailsModel);
            iBankFlowCommunicator.proceedForPayment(savedInstruments2, emiDetailsModel);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onItemClicked$lambda$3$lambda$2(BankFlowEmiSavedCardListFragment bankFlowEmiSavedCardListFragment, EmiViewModel emiViewModel, ResponseDataCarrier responseDataCarrier) {
        bankFlowEmiSavedCardListFragment.callInProgress.set(false);
        BankFlowCardListItem bankFlowCardListItem = bankFlowEmiSavedCardListFragment.savedCardItemList.get(bankFlowEmiSavedCardListFragment.currentSelectedPosition);
        Intrinsics.checkNotNull(bankFlowCardListItem, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.emi.savedCardList.adapter.BankFlowCardListItem.EmiSavedCardListItem");
        BankFlowCardListItem.EmiSavedCardListItem emiSavedCardListItem = (BankFlowCardListItem.EmiSavedCardListItem) bankFlowCardListItem;
        if (!responseDataCarrier.hasError() && responseDataCarrier.getData() != null) {
            emiSavedCardListItem.setEmiDetailsModel((EmiDetailsModel) responseDataCarrier.getData());
            emiSavedCardListItem.setExpanded(true);
            EmiSavedCardListAdapter2 emiSavedCardListAdapter2 = bankFlowEmiSavedCardListFragment.adapter;
            if (emiSavedCardListAdapter2 != null) {
                emiSavedCardListAdapter2.notifyItemChanged(bankFlowEmiSavedCardListFragment.currentSelectedPosition);
            }
            emiViewModel.singleEmiDetailsModelLiveData.removeObservers(bankFlowEmiSavedCardListFragment);
        } else if (!responseDataCarrier.isErrorHandled()) {
            bankFlowEmiSavedCardListFragment.handleError(responseDataCarrier.errorMessage(), responseDataCarrier.hasRetry());
        }
        emiSavedCardListItem.setShowProgress(false);
        EmiSavedCardListAdapter2 emiSavedCardListAdapter3 = bankFlowEmiSavedCardListFragment.adapter;
        if (emiSavedCardListAdapter3 != null) {
            emiSavedCardListAdapter3.notifyItemChanged(bankFlowEmiSavedCardListFragment.currentSelectedPosition);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onProceedButtonClicked$lambda$4(BankFlowEmiSavedCardListFragment bankFlowEmiSavedCardListFragment, BankFlowCardListItem bankFlowCardListItem, ResponseDataCarrier responseData) {
        Intrinsics.checkNotNullParameter(responseData, "responseData");
        if (responseData.getData() != null) {
            bankFlowEmiSavedCardListFragment.handlePayment((BankFlowCardListItem.EmiSavedCardListItem) bankFlowCardListItem);
        } else if (responseData.errorMessage() != null) {
            Toast.makeText(bankFlowEmiSavedCardListFragment.getContext(), responseData.errorMessage(), 1).show();
        } else {
            Toast.makeText(bankFlowEmiSavedCardListFragment.getContext(), "Something went wrong", 1).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(BankFlowEmiSavedCardListFragment bankFlowEmiSavedCardListFragment, Integer effectivePriceAdapterPotision) {
        Intrinsics.checkNotNullParameter(effectivePriceAdapterPotision, "effectivePriceAdapterPotision");
        IBankFlowCommunicator iBankFlowCommunicator = bankFlowEmiSavedCardListFragment.listener;
        if (iBankFlowCommunicator != null) {
            OpenItemBreakupBottomSheetListener.openItemInfoBottomSheet$default(iBankFlowCommunicator, bankFlowEmiSavedCardListFragment.savedCardItemList.get(effectivePriceAdapterPotision.intValue()).get_emiDetailsModel(), false, false, 6, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setImplViewModel(Q5YIo viewModel) {
        this.mImplViewModel = viewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setListener(IBankFlowCommunicator listener) {
        this.listener = listener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setProgressBarController(ZKBAd controller) {
        this.progressBarController2 = controller;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setViewModel(EmiViewModel emiViewModel) {
        this.emiViewModel = emiViewModel;
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.savedCardList.adapter.EmiSavedCardListAdapter2.OnItemClickListener
    public void fetchConvFee(final BankFlowCardListItem card, double finalTxnAmount, UnifiedOfferBody unifiedOfferBody) {
        EmiViewModel emiViewModel;
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(unifiedOfferBody, "unifiedOfferBody");
        if (ConvenienceFeeController.INSTANCE.getInstance().isConvenienceFeeEnabled()) {
            EmiSavedCardListAdapter2 emiSavedCardListAdapter2 = this.adapter;
            if (emiSavedCardListAdapter2 != null) {
                emiSavedCardListAdapter2.startConvFeeLoader(card);
            }
            if ((card instanceof BankFlowCardListItem.EmiSavedCardListItem) && (emiViewModel = this.emiViewModel) != null) {
                emiViewModel.setEmiSelectedSavedCard(((BankFlowCardListItem.EmiSavedCardListItem) card).getSavedInstruments());
            }
            EmiViewModel emiViewModel2 = this.emiViewModel;
            if (emiViewModel2 != null) {
                emiViewModel2.fetchConvenienceFee(finalTxnAmount, unifiedOfferBody, new ConvenienceFeeFetchListener() { // from class: net.one97.paytm.nativesdk.instruments.emi.savedCardList.BankFlowEmiSavedCardListFragment.fetchConvFee.1
                    @Override // net.one97.paytm.nativesdk.instruments.emi.listeners.ConvenienceFeeFetchListener
                    public void onConvenienceFeeError(PaytmSDKRequestClient.ApiResponseError error) {
                        Intrinsics.checkNotNullParameter(error, "error");
                        EmiSavedCardListAdapter2 emiSavedCardListAdapter3 = BankFlowEmiSavedCardListFragment.this.adapter;
                        if (emiSavedCardListAdapter3 != null) {
                            emiSavedCardListAdapter3.errorFetchingConvFee(card);
                        }
                        EmiSavedCardListAdapter2 emiSavedCardListAdapter4 = BankFlowEmiSavedCardListFragment.this.adapter;
                        if (emiSavedCardListAdapter4 != null) {
                            emiSavedCardListAdapter4.stopConvFeeLoader(card);
                        }
                    }

                    @Override // net.one97.paytm.nativesdk.instruments.emi.listeners.ConvenienceFeeFetchListener
                    public void onConvenienceFeeFetched(double totalConvenienceFee) {
                        EmiSavedCardListAdapter2 emiSavedCardListAdapter3 = BankFlowEmiSavedCardListFragment.this.adapter;
                        if (emiSavedCardListAdapter3 != null) {
                            emiSavedCardListAdapter3.setConvenienceFee(card, totalConvenienceFee);
                        }
                        EmiSavedCardListAdapter2 emiSavedCardListAdapter4 = BankFlowEmiSavedCardListFragment.this.adapter;
                        if (emiSavedCardListAdapter4 != null) {
                            emiSavedCardListAdapter4.stopConvFeeLoader(card);
                        }
                    }
                });
            }
        }
    }

    public final FragmentBankFlowEmiSavedCardListBinding getBinding() {
        FragmentBankFlowEmiSavedCardListBinding fragmentBankFlowEmiSavedCardListBinding = this.binding;
        if (fragmentBankFlowEmiSavedCardListBinding != null) {
            return fragmentBankFlowEmiSavedCardListBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        Object serializable;
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            int i10 = Build.VERSION.SDK_INT;
            this.bankData = (BankData) (i10 >= 33 ? (Parcelable) arguments.getParcelable(BANK_DATA, BankData.class) : arguments.getParcelable(BANK_DATA));
            this.emiDetailsModel = (EmiDetailsModel) (i10 >= 33 ? (Parcelable) arguments.getParcelable(EMI_DETAILS, EmiDetailsModel.class) : arguments.getParcelable(EMI_DETAILS));
            if (arguments.containsKey(ALL_CARDS)) {
                if (i10 >= 33) {
                    serializable = arguments.getSerializable(ALL_CARDS, ArrayList.class);
                } else {
                    Object serializable2 = arguments.getSerializable(ALL_CARDS);
                    if (serializable2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.util.ArrayList<kotlin.Any>");
                    }
                    serializable = (ArrayList) serializable2;
                }
                this.allCachedAndSavedCards = (ArrayList) serializable;
            }
        }
        if (this.bankData == null || this.emiDetailsModel == null) {
            return;
        }
        Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new AnonymousClass2(null), 3, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateView(inflater, container, savedInstanceState);
        setBinding((FragmentBankFlowEmiSavedCardListBinding) androidx.databinding.W7Cnq5.oZ7qYn(inflater, R.layout.fragment_bank_flow_emi_saved_card_list, container, false));
        return getBinding().getRoot();
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.savedCardList.adapter.EmiSavedCardListAdapter2.OnItemClickListener
    public void onItemClicked(int position) {
        String string;
        if (this.callInProgress.get()) {
            return;
        }
        this.callInProgress.set(true);
        this.currentSelectedPosition = position;
        BankFlowCardListItem bankFlowCardListItem = this.savedCardItemList.get(position);
        if (bankFlowCardListItem instanceof BankFlowCardListItem.BankFlowEmiNewCardItem) {
            IBankFlowCommunicator iBankFlowCommunicator = this.listener;
            if (iBankFlowCommunicator != null) {
                Context context = getContext();
                if (context == null || (string = context.getString(R.string.pg_new_card_title_emi_view_new)) == null) {
                    string = "";
                }
                iBankFlowCommunicator.setBottomSheetTitleFromFragments(string);
            }
            EmiFlowCardPaymentFragment.Companion companion = EmiFlowCardPaymentFragment.INSTANCE;
            BankFlowCardListItem bankFlowCardListItem2 = this.savedCardItemList.get(this.currentSelectedPosition);
            Intrinsics.checkNotNull(bankFlowCardListItem2, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.emi.savedCardList.adapter.BankFlowCardListItem.BankFlowEmiNewCardItem");
            EmiFlowCardPaymentFragment instanceForNewCard = companion.getInstanceForNewCard(((BankFlowCardListItem.BankFlowEmiNewCardItem) bankFlowCardListItem2).getEmiDetailsModel(), this.emiViewModel, this.mImplViewModel, this.listener);
            IBankFlowCommunicator iBankFlowCommunicator2 = this.listener;
            if (iBankFlowCommunicator2 != null) {
                String name = EmiFlowCardPaymentFragment.class.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                iBankFlowCommunicator2.addFragmentEmibankFlow(instanceForNewCard, name);
            }
            this.callInProgress.set(false);
            return;
        }
        if (!(bankFlowCardListItem instanceof BankFlowCardListItem.EmiSavedCardListItem)) {
            if (!(bankFlowCardListItem instanceof BankFlowCardListItem.EmiNewCardListItem)) {
                throw new NoWhenBranchMatchedException();
            }
            return;
        }
        BankFlowCardListItem bankFlowCardListItem3 = this.savedCardItemList.get(this.currentSelectedPosition);
        Intrinsics.checkNotNull(bankFlowCardListItem3, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.emi.savedCardList.adapter.BankFlowCardListItem.EmiSavedCardListItem");
        if (((BankFlowCardListItem.EmiSavedCardListItem) bankFlowCardListItem3).getEmiDetailsModel() != null) {
            BankFlowCardListItem bankFlowCardListItem4 = this.savedCardItemList.get(this.currentSelectedPosition);
            Intrinsics.checkNotNull(bankFlowCardListItem4, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.emi.savedCardList.adapter.BankFlowCardListItem.EmiSavedCardListItem");
            EmiDetailsModel emiDetailsModel = ((BankFlowCardListItem.EmiSavedCardListItem) bankFlowCardListItem4).getEmiDetailsModel();
            if (emiDetailsModel != null && emiDetailsModel.getAppliedOffer()) {
                BankFlowCardListItem bankFlowCardListItem5 = this.savedCardItemList.get(this.currentSelectedPosition);
                Intrinsics.checkNotNull(bankFlowCardListItem5, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.emi.savedCardList.adapter.BankFlowCardListItem.EmiSavedCardListItem");
                BankFlowCardListItem bankFlowCardListItem6 = this.savedCardItemList.get(this.currentSelectedPosition);
                Intrinsics.checkNotNull(bankFlowCardListItem6, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.emi.savedCardList.adapter.BankFlowCardListItem.EmiSavedCardListItem");
                ((BankFlowCardListItem.EmiSavedCardListItem) bankFlowCardListItem5).setExpanded(!((BankFlowCardListItem.EmiSavedCardListItem) bankFlowCardListItem6).getExpanded());
                EmiSavedCardListAdapter2 emiSavedCardListAdapter2 = this.adapter;
                if (emiSavedCardListAdapter2 != null) {
                    emiSavedCardListAdapter2.notifyItemChanged(this.currentSelectedPosition);
                }
                this.callInProgress.set(false);
                return;
            }
        }
        final EmiViewModel emiViewModel = this.emiViewModel;
        if (emiViewModel != null) {
            BankFlowCardListItem bankFlowCardListItem7 = this.savedCardItemList.get(this.currentSelectedPosition);
            Intrinsics.checkNotNull(bankFlowCardListItem7, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.emi.savedCardList.adapter.BankFlowCardListItem.EmiSavedCardListItem");
            ((BankFlowCardListItem.EmiSavedCardListItem) bankFlowCardListItem7).setShowProgress(true);
            EmiSavedCardListAdapter2 emiSavedCardListAdapter3 = this.adapter;
            if (emiSavedCardListAdapter3 != null) {
                emiSavedCardListAdapter3.notifyItemChanged(this.currentSelectedPosition);
            }
            BankFlowCardListItem bankFlowCardListItem8 = this.savedCardItemList.get(this.currentSelectedPosition);
            Intrinsics.checkNotNull(bankFlowCardListItem8, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.emi.savedCardList.adapter.BankFlowCardListItem.EmiSavedCardListItem");
            SavedInstruments savedInstruments = ((BankFlowCardListItem.EmiSavedCardListItem) bankFlowCardListItem8).getSavedInstruments();
            BankFlowCardListItem bankFlowCardListItem9 = this.savedCardItemList.get(this.currentSelectedPosition);
            Intrinsics.checkNotNull(bankFlowCardListItem9, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.emi.savedCardList.adapter.BankFlowCardListItem.EmiSavedCardListItem");
            emiViewModel.callOfferApplyApiWithSelectedOffer(emiViewModel.buildPaymentOptionForSelectedTenure(savedInstruments, ExtensionsKt.getTenure((BankFlowCardListItem.EmiSavedCardListItem) bankFlowCardListItem9)), this.emiDetailsModel, new Consumer() { // from class: net.one97.paytm.nativesdk.instruments.emi.savedCardList.RFQ3AA8
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    BankFlowEmiSavedCardListFragment.onItemClicked$lambda$3$lambda$2(this.eszJ2B0a, emiViewModel, (ResponseDataCarrier) obj);
                }
            });
        }
    }

    @Override // net.one97.paytm.nativesdk.instruments.emi.savedCardList.adapter.EmiSavedCardListAdapter2.OnItemClickListener
    public void onProceedButtonClicked(int position) {
        this.currentSelectedPosition = position;
        BankFlowCardListItem bankFlowCardListItem = this.savedCardItemList.get(position);
        Intrinsics.checkNotNullExpressionValue(bankFlowCardListItem, "get(...)");
        final BankFlowCardListItem bankFlowCardListItem2 = bankFlowCardListItem;
        if (bankFlowCardListItem2 instanceof BankFlowCardListItem.EmiSavedCardListItem) {
            BankFlowCardListItem.EmiSavedCardListItem emiSavedCardListItem = (BankFlowCardListItem.EmiSavedCardListItem) bankFlowCardListItem2;
            if (emiSavedCardListItem.getSavedInstruments() != null) {
                EmiViewModel emiViewModel = this.emiViewModel;
                ApplyPromoRequest.PaymentOption paymentOptionBuildPaymentOptionForSelectedTenure = emiViewModel != null ? emiViewModel.buildPaymentOptionForSelectedTenure(emiSavedCardListItem.getSavedInstruments(), ExtensionsKt.getTenure(emiSavedCardListItem)) : null;
                if (paymentOptionBuildPaymentOptionForSelectedTenure != null) {
                    EmiViewModel emiViewModel2 = this.emiViewModel;
                    Intrinsics.checkNotNull(emiViewModel2);
                    emiViewModel2.callOfferApplyApiWithSelectedOffer(paymentOptionBuildPaymentOptionForSelectedTenure, emiSavedCardListItem.getEmiDetailsModel(), new Consumer() { // from class: net.one97.paytm.nativesdk.instruments.emi.savedCardList.AAnYcst
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            BankFlowEmiSavedCardListFragment.onProceedButtonClicked$lambda$4(this.eszJ2B0a, bankFlowCardListItem2, (ResponseDataCarrier) obj);
                        }
                    });
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        if (this.bankData == null || this.emiDetailsModel == null || this.emiViewModel == null || this.mImplViewModel == null || this.progressBarController2 == null) {
            return;
        }
        LinearLayout savedCardContainer = getBinding().savedCardContainer;
        Intrinsics.checkNotNullExpressionValue(savedCardContainer, "savedCardContainer");
        ExtensionsKt.visible(savedCardContainer);
        IBankFlowCommunicator iBankFlowCommunicator = this.listener;
        if (iBankFlowCommunicator != null) {
            Context context = getContext();
            if (context == null || (string = context.getString(R.string.pg_select_from_saved_cards)) == null) {
                string = "";
            }
            iBankFlowCommunicator.setBottomSheetTitleFromFragments(string);
        }
        if ((this.mImplViewModel instanceof GridBottomSheetViewModel) && getContext() != null) {
            Q5YIo q5YIo = this.mImplViewModel;
            Intrinsics.checkNotNull(q5YIo, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.debitCreditcard.viewmodel.GridBottomSheetViewModel");
            String string2 = requireContext().getString(R.string.pg_select_from_saved_cards);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            ((GridBottomSheetViewModel) q5YIo).setTitleText(string2);
        }
        this.adapter = new EmiSavedCardListAdapter2(this.savedCardItemList, this, new Consumer() { // from class: net.one97.paytm.nativesdk.instruments.emi.savedCardList.MY3jR
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                BankFlowEmiSavedCardListFragment.onViewCreated$lambda$1(this.eszJ2B0a, (Integer) obj);
            }
        });
        getBinding().savedCardList.setHasFixedSize(false);
        getBinding().savedCardList.setAdapter(this.adapter);
    }

    public final void setBinding(FragmentBankFlowEmiSavedCardListBinding fragmentBankFlowEmiSavedCardListBinding) {
        Intrinsics.checkNotNullParameter(fragmentBankFlowEmiSavedCardListBinding, "<set-?>");
        this.binding = fragmentBankFlowEmiSavedCardListBinding;
    }

    private BankFlowEmiSavedCardListFragment() {
        this.savedCardItemList = new ArrayList<>();
        this.currentSelectedPosition = -1;
        this.callInProgress = new AtomicBoolean(false);
        this.allCachedAndSavedCards = new ArrayList<>();
    }
}
