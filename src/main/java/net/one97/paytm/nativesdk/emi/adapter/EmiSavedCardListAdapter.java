package net.one97.paytm.nativesdk.emi.adapter;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import easypay.manager.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ConvenienceFeeController;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.CardEmiUtils;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.common.listeners.EmiBottomSheetToEmiViewCommunicator;
import net.one97.paytm.nativesdk.common.listeners.OnPlanSelectionListener;
import net.one97.paytm.nativesdk.common.listeners.SetOnEmiPlanRetryListener;
import net.one97.paytm.nativesdk.common.model.ApplyPromoResponse;
import net.one97.paytm.nativesdk.common.model.Body;
import net.one97.paytm.nativesdk.common.model.CardDetails;
import net.one97.paytm.nativesdk.common.model.PaymentIntent;
import net.one97.paytm.nativesdk.common.model.SavedInstruments;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.databinding.ItemSavedCardInEmiBinding;
import net.one97.paytm.nativesdk.emi.EmiDetailsModel;
import net.one97.paytm.nativesdk.emi.listeners.SavedCardPlanSelectionLister;
import net.one97.paytm.nativesdk.emiSubvention.EMIConstants;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.model.BinDetail;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.view.EmiDetailsBottomSheet;
import net.one97.paytm.nativesdk.instruments.emi.listeners.FetchConvenienceFeeForNoCvvCardCallback;
import net.one97.paytm.nativesdk.util.ImageLoaderHelper;
import net.one97.paytm.nativesdk.widget.RoboTextView;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0004~\u007f\u0080\u0001B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\u001d2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b \u0010!J\u001d\u0010$\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\u000f¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u001d2\b\u0010&\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u001d2\b\u0010)\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b*\u0010(J\u0017\u0010,\u001a\u00020+2\b\u0010)\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020+¢\u0006\u0004\b.\u0010/J1\u00106\u001a\u00020+2\f\u00102\u001a\b\u0012\u0004\u0012\u000201002\f\u00104\u001a\b\u0012\u0004\u0012\u000203002\u0006\u00105\u001a\u00020\u0014¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020+2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b8\u00109J\u001f\u0010:\u001a\u00020+2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010#\u001a\u00020\u000f¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020+2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b<\u00109J\u001f\u0010=\u001a\u00020+2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010#\u001a\u00020\u000f¢\u0006\u0004\b=\u0010;J'\u0010@\u001a\u00020+2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010?\u001a\u00020>¢\u0006\u0004\b@\u0010AJ'\u0010C\u001a\u00020+2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010B\u001a\u00020\u0014¢\u0006\u0004\bC\u0010DJ\u0015\u0010F\u001a\u00020+2\u0006\u0010E\u001a\u000203¢\u0006\u0004\bF\u0010GJ\u0015\u0010I\u001a\u00020+2\u0006\u0010H\u001a\u00020\u0014¢\u0006\u0004\bI\u0010JJ;\u0010R\u001a\u00020+2\u0006\u0010K\u001a\u00020\u001d2\f\u0010M\u001a\b\u0012\u0004\u0012\u00020L002\u0016\u0010Q\u001a\u0012\u0012\u0004\u0012\u00020O0Nj\b\u0012\u0004\u0012\u00020O`P¢\u0006\u0004\bR\u0010SJ%\u0010V\u001a\u00020+2\u0006\u0010K\u001a\u00020\u001d2\u0006\u0010T\u001a\u00020\u000f2\u0006\u0010U\u001a\u00020\u0014¢\u0006\u0004\bV\u0010WJ#\u0010[\u001a\u00060\u0002R\u00020\u00002\u0006\u0010Y\u001a\u00020X2\u0006\u0010Z\u001a\u00020\u001dH\u0016¢\u0006\u0004\b[\u0010\\J#\u0010_\u001a\u00020+2\n\u0010]\u001a\u00060\u0002R\u00020\u00002\u0006\u0010^\u001a\u00020\u001dH\u0016¢\u0006\u0004\b_\u0010`J\u001f\u0010b\u001a\u00020+2\u0006\u0010K\u001a\u00020\u001d2\b\b\u0002\u0010a\u001a\u00020\u0014¢\u0006\u0004\bb\u0010cJ\u000f\u0010d\u001a\u00020\u001dH\u0016¢\u0006\u0004\bd\u0010\u001fR\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010eR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010fR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010gR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010hR\u0016\u0010K\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010iR\u001d\u0010k\u001a\b\u0012\u0004\u0012\u00020\u00170j8\u0006¢\u0006\f\n\u0004\bk\u0010l\u001a\u0004\bm\u0010nR\"\u0010o\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010JR\u0016\u0010H\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010pR\"\u0010u\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00140t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u0016\u0010w\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0016\u0010y\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010pR\u0014\u0010{\u001a\u00020z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010|R \u0010}\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010v¨\u0006\u0081\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/emi/adapter/EmiSavedCardListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$GU39Hcg;", "Lnet/one97/paytm/nativesdk/emi/adapter/EmiSavedCardListAdapter$EmiSavedCardListViewHolder;", "Lnet/one97/paytm/nativesdk/emi/adapter/EmiSavedCardListAdapter$CardSelectionChangeListener;", "cardSelectionListener", "Lnet/one97/paytm/nativesdk/emi/listeners/SavedCardPlanSelectionLister;", "planSelectionLister", "Lnet/one97/paytm/nativesdk/instruments/emi/listeners/FetchConvenienceFeeForNoCvvCardCallback;", "fetchConvenienceFeeForNoCvvCardCallback", "Lnet/one97/paytm/nativesdk/common/listeners/EmiBottomSheetToEmiViewCommunicator;", "bottomSheetCommunicator", "<init>", "(Lnet/one97/paytm/nativesdk/emi/adapter/EmiSavedCardListAdapter$CardSelectionChangeListener;Lnet/one97/paytm/nativesdk/emi/listeners/SavedCardPlanSelectionLister;Lnet/one97/paytm/nativesdk/instruments/emi/listeners/FetchConvenienceFeeForNoCvvCardCallback;Lnet/one97/paytm/nativesdk/common/listeners/EmiBottomSheetToEmiViewCommunicator;)V", "", BaseViewModel.PaymentType.CARD, "", "getSavedCardListCardId", "(Ljava/lang/Object;)Ljava/lang/String;", "card1", "card2", "", "ifCardsMatches", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "Lnet/one97/paytm/nativesdk/emi/adapter/EmiCardListData;", "currentCard", "", "tempList", "getOldCardOrElse", "(Lnet/one97/paytm/nativesdk/emi/adapter/EmiCardListData;Ljava/util/Map;)Lnet/one97/paytm/nativesdk/emi/adapter/EmiCardListData;", "", "getSelectedPosition", "()I", "getPositionOf", "(Ljava/lang/Object;)I", "cardIndex", "planId", "getPlanIdPosition", "(ILjava/lang/String;)I", "cardHash", "checkIfCardExistAsSavedCard", "(Ljava/lang/String;)I", SDKConstants.CARD_NUMBER, "checkIfCardIsAddedAsNewCard", "", "selectThisCard", "(Ljava/lang/String;)V", "anotherPaymodeSelected", "()V", "", "Lnet/one97/paytm/nativesdk/common/model/SavedInstruments;", "savedCards", "Lnet/one97/paytm/nativesdk/emi/adapter/EmiListNewCardModel;", "newCards", "preselectFirstNewCard", "setSavedCardsList", "(Ljava/util/List;Ljava/util/List;Z)V", "startButtonLoading", "(Ljava/lang/Object;)V", "startConvFeeLoading", "(Ljava/lang/Object;Ljava/lang/String;)V", "stopButtonLoading", "stopConvFeeLoading", "", "convenienceFee", "setConvenienceFee", "(Ljava/lang/Object;Ljava/lang/String;D)V", "disable", "errorFetchingConvFee", "(Ljava/lang/Object;Ljava/lang/String;Z)V", "newCardModel", "addNewCard", "(Lnet/one97/paytm/nativesdk/emi/adapter/EmiListNewCardModel;)V", "preselectFirstCard", "setPreSelectFirstCard", "(Z)V", "selectedPosition", "Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;", "emiDetailsModels", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/common/model/PaymentIntent;", "Lkotlin/collections/ArrayList;", EMIConstants.PAYMENT_INTENT, "updateEmiPlansListOfSelectedCard", "(ILjava/util/List;Ljava/util/ArrayList;)V", "errorMessage", "retryAvailable", "updateEmiPlanError", "(ILjava/lang/String;Z)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lnet/one97/paytm/nativesdk/emi/adapter/EmiSavedCardListAdapter$EmiSavedCardListViewHolder;", "holder", "position", "onBindViewHolder", "(Lnet/one97/paytm/nativesdk/emi/adapter/EmiSavedCardListAdapter$EmiSavedCardListViewHolder;I)V", "isNewCard", "onItemSelected", "(IZ)V", "getItemCount", "Lnet/one97/paytm/nativesdk/emi/adapter/EmiSavedCardListAdapter$CardSelectionChangeListener;", "Lnet/one97/paytm/nativesdk/emi/listeners/SavedCardPlanSelectionLister;", "Lnet/one97/paytm/nativesdk/instruments/emi/listeners/FetchConvenienceFeeForNoCvvCardCallback;", "Lnet/one97/paytm/nativesdk/common/listeners/EmiBottomSheetToEmiViewCommunicator;", "I", "", "cardItemList", "Ljava/util/List;", "getCardItemList", "()Ljava/util/List;", "closeOpenEmiDetails", "Z", "getCloseOpenEmiDetails", "()Z", "setCloseOpenEmiDetails", "", "openPlanDetailsMap", "Ljava/util/Map;", "subventionEmiLabel", "Ljava/lang/String;", "cardClickLocked", "Landroid/os/Handler;", "lockRelease", "Landroid/os/Handler;", "cardsStateMachine", "EmiSavedCardListViewHolder", "CardSelectionChangeListener", "GetOfferBySelectedTenureListener", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmiSavedCardListAdapter extends RecyclerView.GU39Hcg {
    public static final int $stable = 8;
    private final EmiBottomSheetToEmiViewCommunicator bottomSheetCommunicator;
    private boolean cardClickLocked;
    private final List<EmiCardListData> cardItemList;
    private CardSelectionChangeListener cardSelectionListener;
    private final Map<EmiCardListData, EmiCardListData> cardsStateMachine;
    private boolean closeOpenEmiDetails;
    private final FetchConvenienceFeeForNoCvvCardCallback fetchConvenienceFeeForNoCvvCardCallback;
    private final Handler lockRelease;
    private Map<Integer, Boolean> openPlanDetailsMap;
    private final SavedCardPlanSelectionLister planSelectionLister;
    private boolean preselectFirstCard;
    private int selectedPosition;
    private String subventionEmiLabel;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/emi/adapter/EmiSavedCardListAdapter$CardSelectionChangeListener;", "", "onCardSelected", "", BaseViewModel.PaymentType.CARD, "position", "", "hasEmiDetails", "", "onPayModeSelectionChanged", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface CardSelectionChangeListener {
        void onCardSelected(Object card, int position, boolean hasEmiDetails);

        void onPayModeSelectionChanged();
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010#\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\r2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u00020\n2\u0006\u0010%\u001a\u00020\r¢\u0006\u0004\b&\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lnet/one97/paytm/nativesdk/emi/adapter/EmiSavedCardListAdapter$EmiSavedCardListViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "Lnet/one97/paytm/nativesdk/databinding/ItemSavedCardInEmiBinding;", "itemViewBinding", "<init>", "(Lnet/one97/paytm/nativesdk/emi/adapter/EmiSavedCardListAdapter;Lnet/one97/paytm/nativesdk/databinding/ItemSavedCardInEmiBinding;)V", "", "cardType", "Lnet/one97/paytm/nativesdk/common/model/CardDetails;", "cardDetails", "", "setCardHeader", "(Ljava/lang/String;Lnet/one97/paytm/nativesdk/common/model/CardDetails;)V", "", "show", "showNoCvvRequired", "(Z)V", "showNoCvvKnowMore", Constants.EVENTS_BANK_NAME, "setBankName", "(Ljava/lang/String;)V", "channelCode", "issuingBank", "loadImages", "(Ljava/lang/String;Ljava/lang/String;)V", "Lnet/one97/paytm/nativesdk/common/model/SavedInstruments;", BaseViewModel.PaymentType.CARD, "getCoftCardPaymentInfo", "(Lnet/one97/paytm/nativesdk/common/model/SavedInstruments;)Z", "getCardNumberMasked", "(Lnet/one97/paytm/nativesdk/common/model/CardDetails;)Ljava/lang/String;", "", "isSelected", "", "position", "seedData", "(Ljava/lang/Object;ZI)V", "hide", "hideDivider", "Lnet/one97/paytm/nativesdk/databinding/ItemSavedCardInEmiBinding;", "getItemViewBinding", "()Lnet/one97/paytm/nativesdk/databinding/ItemSavedCardInEmiBinding;", "Landroid/content/Context;", "context", "Landroid/content/Context;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class EmiSavedCardListViewHolder extends RecyclerView.GMtmhHQ {
        private final Context context;
        private final ItemSavedCardInEmiBinding itemViewBinding;
        final /* synthetic */ EmiSavedCardListAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EmiSavedCardListViewHolder(EmiSavedCardListAdapter emiSavedCardListAdapter, ItemSavedCardInEmiBinding itemViewBinding) {
            super(itemViewBinding.getRoot());
            Intrinsics.checkNotNullParameter(itemViewBinding, "itemViewBinding");
            this.this$0 = emiSavedCardListAdapter;
            this.itemViewBinding = itemViewBinding;
            Context context = itemViewBinding.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.context = context;
        }

        private final String getCardNumberMasked(CardDetails cardDetails) {
            return "- " + cardDetails.getLastFourDigit();
        }

        private final boolean getCoftCardPaymentInfo(SavedInstruments card) {
            return card == null || !card.isCardCoFT() || card.isCoFTPaymentSupported();
        }

        private final void loadImages(String channelCode, String issuingBank) {
            ImageLoaderHelper.Companion companion = ImageLoaderHelper.INSTANCE;
            companion.with(this.context).load(Integer.valueOf(CardEmiUtils.getCardImage(channelCode))).cacheType(B7.AAnYcst.ALL).into(this.itemViewBinding.ivSavedCardLogo);
            companion.with(this.context).load(NetworkUrlUtils.generateUrlForSavedInstruments(issuingBank)).placeholder(Integer.valueOf(R.drawable.ic_bank_default_icon)).cacheType(B7.AAnYcst.AUTOMATIC).into(this.itemViewBinding.ivBankIcon);
        }

        private final void setBankName(String bankName) {
            this.itemViewBinding.tvSavedBankName.setText(bankName);
        }

        private final void setCardHeader(String cardType, CardDetails cardDetails) {
            if (cardDetails != null) {
                RoboTextView roboTextView = this.itemViewBinding.tvSavedCardNumber;
                Context context = this.context;
                int i10 = R.string.pg_emi_saved_card_title;
                roboTextView.setText(context.getString(i10, cardType, getCardNumberMasked(cardDetails)));
                this.itemViewBinding.tvSavedCardNumber.setContentDescription(this.context.getString(i10, cardType, SDKUtility.wordInAString(getCardNumberMasked(cardDetails), cardDetails.getLastFourDigit())));
            }
        }

        private final void showNoCvvKnowMore(boolean show) {
            if (show) {
                this.itemViewBinding.cvvLessKnowMore.setVisibility(0);
            } else {
                this.itemViewBinding.cvvLessKnowMore.setVisibility(8);
            }
        }

        private final void showNoCvvRequired(boolean show) {
            if (show) {
                this.itemViewBinding.tvCvvLessTextEmi.setVisibility(0);
            } else {
                this.itemViewBinding.tvCvvLessTextEmi.setVisibility(8);
            }
        }

        public final ItemSavedCardInEmiBinding getItemViewBinding() {
            return this.itemViewBinding;
        }

        public final void hideDivider(boolean hide) {
            if (hide) {
                this.itemViewBinding.lineEndLine.setVisibility(4);
            } else {
                this.itemViewBinding.lineEndLine.setVisibility(0);
            }
        }

        /* JADX WARN: Code duplicated, block: B:27:0x00d4  */
        /* JADX WARN: Code duplicated, block: B:28:0x00dd  */
        /* JADX WARN: Code duplicated, block: B:31:0x010e  */
        /* JADX WARN: Code duplicated, block: B:36:0x017e  */
        /* JADX WARN: Code duplicated, block: B:37:0x0184  */
        /* JADX WARN: Code duplicated, block: B:39:0x01a3  */
        /* JADX WARN: Code duplicated, block: B:45:0x01d8  */
        /* JADX WARN: Code duplicated, block: B:49:0x01e8  */
        /* JADX WARN: Code duplicated, block: B:50:0x01f3  */
        /* JADX WARN: Code duplicated, block: B:57:0x0230  */
        public final void seedData(Object card, boolean isSelected, int position) {
            boolean zIsCvvRequired;
            BinDetail binDetail;
            boolean z10;
            boolean z11;
            BinDetail binDetail2;
            BinDetail binDetail3;
            RoboTextView roboTextView;
            Typeface typefaceCreate;
            float rotation;
            List<EmiDetailsModel> emiDetailsList;
            Intrinsics.checkNotNullParameter(card, "card");
            int i10 = 8;
            if (card instanceof SavedInstruments) {
                SavedInstruments savedInstruments = (SavedInstruments) card;
                String cardType = savedInstruments.getCardType();
                Intrinsics.checkNotNullExpressionValue(cardType, "getCardType(...)");
                setCardHeader(cardType, savedInstruments.getCardDetails());
                String bankName = savedInstruments.getBankName();
                Intrinsics.checkNotNullExpressionValue(bankName, "getBankName(...)");
                setBankName(bankName);
                zIsCvvRequired = savedInstruments.getCardDetails().isCvvRequired();
                String channelCode = savedInstruments.getChannelCode();
                Intrinsics.checkNotNullExpressionValue(channelCode, "getChannelCode(...)");
                String issuingBank = savedInstruments.getIssuingBank();
                Intrinsics.checkNotNullExpressionValue(issuingBank, "getIssuingBank(...)");
                loadImages(channelCode, issuingBank);
            } else {
                if (card instanceof EmiListNewCardModel) {
                    EmiListNewCardModel emiListNewCardModel = (EmiListNewCardModel) card;
                    Body body = emiListNewCardModel.getBinResponse().getBody();
                    if (body != null && (binDetail = body.getBinDetail()) != null) {
                        setCardHeader(CardEmiUtils.getCardType(binDetail.getPaymentMode()), emiListNewCardModel.getCardDetails());
                        String issuingBank2 = binDetail.getIssuingBank();
                        Intrinsics.checkNotNullExpressionValue(issuingBank2, "getIssuingBank(...)");
                        setBankName(issuingBank2);
                        this.itemViewBinding.tvCvvLessTextEmi.setVisibility(8);
                        Body body2 = emiListNewCardModel.getBinResponse().getBody();
                        String expiryRequired = null;
                        boolean z12 = Boolean.parseBoolean((body2 == null || (binDetail3 = body2.getBinDetail()) == null) ? null : binDetail3.getCvvRequired());
                        Body body3 = emiListNewCardModel.getBinResponse().getBody();
                        if (body3 != null && (binDetail2 = body3.getBinDetail()) != null) {
                            expiryRequired = binDetail2.getExpiryRequired();
                        }
                        z10 = Boolean.parseBoolean(expiryRequired);
                        String channelCode2 = binDetail.getChannelCode();
                        Intrinsics.checkNotNullExpressionValue(channelCode2, "getChannelCode(...)");
                        String issuingBankCode = binDetail.getIssuingBankCode();
                        Intrinsics.checkNotNullExpressionValue(issuingBankCode, "getIssuingBankCode(...)");
                        loadImages(channelCode2, issuingBankCode);
                        zIsCvvRequired = z12;
                        z11 = true;
                    }
                    roboTextView = this.itemViewBinding.tvSavedCardNumber;
                    if (isSelected) {
                        typefaceCreate = Typeface.create(roboTextView.getTypeface(), 1);
                    } else {
                        typefaceCreate = Typeface.create(roboTextView.getTypeface(), 0);
                    }
                    roboTextView.setTypeface(typefaceCreate);
                    this.itemViewBinding.rbSavedCardNumber.setChecked(isSelected);
                    this.itemViewBinding.emiPlanDetailsView.onCardSelectionChanged(isSelected);
                    if (this.this$0.getCardItemList().get(position).isExpanded()) {
                        this.itemViewBinding.ivArrowIcon.setRotation(180.0f);
                        this.itemViewBinding.ivArrowIcon.setContentDescription(SDKUtility.wordInAString(this.context.getString(R.string.pg_emi_accordian_arrow_up), "EMI"));
                        EmiDetailsBottomSheet emiPlanDetailsView = this.itemViewBinding.emiPlanDetailsView;
                        Intrinsics.checkNotNullExpressionValue(emiPlanDetailsView, "emiPlanDetailsView");
                        ExtensionsKt.visible(emiPlanDetailsView);
                        EmiDetailsBottomSheet emiDetailsBottomSheet = this.itemViewBinding.emiPlanDetailsView;
                        EmiCardListData emiCardListData = this.this$0.getCardItemList().get(position);
                        final EmiSavedCardListAdapter emiSavedCardListAdapter = this.this$0;
                        SetOnEmiPlanRetryListener setOnEmiPlanRetryListener = new SetOnEmiPlanRetryListener() { // from class: net.one97.paytm.nativesdk.emi.adapter.EmiSavedCardListAdapter$EmiSavedCardListViewHolder$seedData$4
                            @Override // net.one97.paytm.nativesdk.common.listeners.SetOnEmiPlanRetryListener
                            public void onRetryRequested() {
                                EmiSavedCardListAdapter emiSavedCardListAdapter2 = emiSavedCardListAdapter;
                                EmiSavedCardListAdapter.onItemSelected$default(emiSavedCardListAdapter2, emiSavedCardListAdapter2.selectedPosition, false, 2, null);
                            }
                        };
                        final EmiSavedCardListAdapter emiSavedCardListAdapter2 = this.this$0;
                        emiDetailsBottomSheet.setEmiPlansList(emiCardListData, isSelected, setOnEmiPlanRetryListener, new OnPlanSelectionListener() { // from class: net.one97.paytm.nativesdk.emi.adapter.EmiSavedCardListAdapter$EmiSavedCardListViewHolder$seedData$5
                            @Override // net.one97.paytm.nativesdk.common.listeners.OnPlanSelectionListener
                            public void onPlanSelected(EmiDetailsModel emiDetailsModel, int position2) {
                                Intrinsics.checkNotNullParameter(emiDetailsModel, "emiDetailsModel");
                                if (emiSavedCardListAdapter2.selectedPosition == -1 || emiSavedCardListAdapter2.selectedPosition >= emiSavedCardListAdapter2.getCardItemList().size()) {
                                    return;
                                }
                                emiSavedCardListAdapter2.getCardItemList().get(emiSavedCardListAdapter2.selectedPosition).setSelectedPlanPosition(position2);
                            }
                        }, this.this$0.bottomSheetCommunicator);
                        this.itemViewBinding.tvCvvLessTextEmi.setVisibility(8);
                        this.itemViewBinding.cvvExpiryNotRequiredNote.setVisibility(8);
                        this.itemViewBinding.cvvLessKnowMore.setVisibility(8);
                        if (z11 || zIsCvvRequired || z10) {
                            showNoCvvKnowMore(!zIsCvvRequired);
                        } else {
                            this.itemViewBinding.cvvExpiryNotRequiredNote.setVisibility(0);
                        }
                    } else {
                        rotation = this.itemViewBinding.ivArrowIcon.getRotation();
                        this.itemViewBinding.ivArrowIcon.setContentDescription(SDKUtility.wordInAString(this.context.getString(R.string.pg_emi_accordian_arrow_down), "EMI"));
                        if (rotation == 180.0f) {
                            this.itemViewBinding.ivArrowIcon.setRotation(0.0f);
                        }
                        EmiDetailsBottomSheet emiPlanDetailsView2 = this.itemViewBinding.emiPlanDetailsView;
                        Intrinsics.checkNotNullExpressionValue(emiPlanDetailsView2, "emiPlanDetailsView");
                        ExtensionsKt.gone(emiPlanDetailsView2);
                        this.itemViewBinding.cvvLessKnowMore.setVisibility(8);
                        this.itemViewBinding.cvvExpiryNotRequiredNote.setVisibility(8);
                        this.itemViewBinding.tvCvvLessTextEmi.setVisibility(8);
                        if (z11 || zIsCvvRequired || z10) {
                            showNoCvvRequired(!zIsCvvRequired);
                        } else {
                            this.itemViewBinding.cvvExpiryNotRequiredNote.setVisibility(0);
                        }
                        this.itemViewBinding.emiPlanDetailsView.removeKfsText();
                    }
                    if (isSelected) {
                        View unselectedCardClickReceiver = this.itemViewBinding.unselectedCardClickReceiver;
                        Intrinsics.checkNotNullExpressionValue(unselectedCardClickReceiver, "unselectedCardClickReceiver");
                        ExtensionsKt.gone(unselectedCardClickReceiver);
                    } else {
                        View unselectedCardClickReceiver2 = this.itemViewBinding.unselectedCardClickReceiver;
                        Intrinsics.checkNotNullExpressionValue(unselectedCardClickReceiver2, "unselectedCardClickReceiver");
                        ExtensionsKt.visible(unselectedCardClickReceiver2);
                    }
                    EmiDetailsBottomSheet emiDetailsBottomSheet2 = this.itemViewBinding.emiPlanDetailsView;
                    if (isSelected && this.this$0.getCardItemList().get(position).getEmiDetailsList() != null) {
                        emiDetailsList = this.this$0.getCardItemList().get(position).getEmiDetailsList();
                        Intrinsics.checkNotNull(emiDetailsList);
                        if (!emiDetailsList.isEmpty()) {
                            i10 = 0;
                        }
                    }
                    emiDetailsBottomSheet2.setProceedButtonVisibility(i10);
                    this.itemViewBinding.emiPlanDetailsView.setTnCLayoutVisibility(isSelected);
                }
                zIsCvvRequired = true;
            }
            z10 = false;
            z11 = false;
            roboTextView = this.itemViewBinding.tvSavedCardNumber;
            if (isSelected) {
                typefaceCreate = Typeface.create(roboTextView.getTypeface(), 1);
            } else {
                typefaceCreate = Typeface.create(roboTextView.getTypeface(), 0);
            }
            roboTextView.setTypeface(typefaceCreate);
            this.itemViewBinding.rbSavedCardNumber.setChecked(isSelected);
            this.itemViewBinding.emiPlanDetailsView.onCardSelectionChanged(isSelected);
            if (this.this$0.getCardItemList().get(position).isExpanded()) {
                this.itemViewBinding.ivArrowIcon.setRotation(180.0f);
                this.itemViewBinding.ivArrowIcon.setContentDescription(SDKUtility.wordInAString(this.context.getString(R.string.pg_emi_accordian_arrow_up), "EMI"));
                EmiDetailsBottomSheet emiPlanDetailsView3 = this.itemViewBinding.emiPlanDetailsView;
                Intrinsics.checkNotNullExpressionValue(emiPlanDetailsView3, "emiPlanDetailsView");
                ExtensionsKt.visible(emiPlanDetailsView3);
                EmiDetailsBottomSheet emiDetailsBottomSheet3 = this.itemViewBinding.emiPlanDetailsView;
                EmiCardListData emiCardListData2 = this.this$0.getCardItemList().get(position);
                final EmiSavedCardListAdapter emiSavedCardListAdapter3 = this.this$0;
                SetOnEmiPlanRetryListener setOnEmiPlanRetryListener2 = new SetOnEmiPlanRetryListener() { // from class: net.one97.paytm.nativesdk.emi.adapter.EmiSavedCardListAdapter$EmiSavedCardListViewHolder$seedData$4
                    @Override // net.one97.paytm.nativesdk.common.listeners.SetOnEmiPlanRetryListener
                    public void onRetryRequested() {
                        EmiSavedCardListAdapter emiSavedCardListAdapter4 = emiSavedCardListAdapter3;
                        EmiSavedCardListAdapter.onItemSelected$default(emiSavedCardListAdapter4, emiSavedCardListAdapter4.selectedPosition, false, 2, null);
                    }
                };
                final EmiSavedCardListAdapter emiSavedCardListAdapter4 = this.this$0;
                emiDetailsBottomSheet3.setEmiPlansList(emiCardListData2, isSelected, setOnEmiPlanRetryListener2, new OnPlanSelectionListener() { // from class: net.one97.paytm.nativesdk.emi.adapter.EmiSavedCardListAdapter$EmiSavedCardListViewHolder$seedData$5
                    @Override // net.one97.paytm.nativesdk.common.listeners.OnPlanSelectionListener
                    public void onPlanSelected(EmiDetailsModel emiDetailsModel, int position2) {
                        Intrinsics.checkNotNullParameter(emiDetailsModel, "emiDetailsModel");
                        if (emiSavedCardListAdapter4.selectedPosition == -1 || emiSavedCardListAdapter4.selectedPosition >= emiSavedCardListAdapter4.getCardItemList().size()) {
                            return;
                        }
                        emiSavedCardListAdapter4.getCardItemList().get(emiSavedCardListAdapter4.selectedPosition).setSelectedPlanPosition(position2);
                    }
                }, this.this$0.bottomSheetCommunicator);
                this.itemViewBinding.tvCvvLessTextEmi.setVisibility(8);
                this.itemViewBinding.cvvExpiryNotRequiredNote.setVisibility(8);
                this.itemViewBinding.cvvLessKnowMore.setVisibility(8);
                if (z11) {
                    showNoCvvKnowMore(!zIsCvvRequired);
                } else {
                    showNoCvvKnowMore(!zIsCvvRequired);
                }
            } else {
                rotation = this.itemViewBinding.ivArrowIcon.getRotation();
                this.itemViewBinding.ivArrowIcon.setContentDescription(SDKUtility.wordInAString(this.context.getString(R.string.pg_emi_accordian_arrow_down), "EMI"));
                if (rotation == 180.0f) {
                    this.itemViewBinding.ivArrowIcon.setRotation(0.0f);
                }
                EmiDetailsBottomSheet emiPlanDetailsView4 = this.itemViewBinding.emiPlanDetailsView;
                Intrinsics.checkNotNullExpressionValue(emiPlanDetailsView4, "emiPlanDetailsView");
                ExtensionsKt.gone(emiPlanDetailsView4);
                this.itemViewBinding.cvvLessKnowMore.setVisibility(8);
                this.itemViewBinding.cvvExpiryNotRequiredNote.setVisibility(8);
                this.itemViewBinding.tvCvvLessTextEmi.setVisibility(8);
                if (z11) {
                    showNoCvvRequired(!zIsCvvRequired);
                } else {
                    showNoCvvRequired(!zIsCvvRequired);
                }
                this.itemViewBinding.emiPlanDetailsView.removeKfsText();
            }
            if (isSelected) {
                View unselectedCardClickReceiver3 = this.itemViewBinding.unselectedCardClickReceiver;
                Intrinsics.checkNotNullExpressionValue(unselectedCardClickReceiver3, "unselectedCardClickReceiver");
                ExtensionsKt.gone(unselectedCardClickReceiver3);
            } else {
                View unselectedCardClickReceiver4 = this.itemViewBinding.unselectedCardClickReceiver;
                Intrinsics.checkNotNullExpressionValue(unselectedCardClickReceiver4, "unselectedCardClickReceiver");
                ExtensionsKt.visible(unselectedCardClickReceiver4);
            }
            EmiDetailsBottomSheet emiDetailsBottomSheet4 = this.itemViewBinding.emiPlanDetailsView;
            if (isSelected) {
                emiDetailsList = this.this$0.getCardItemList().get(position).getEmiDetailsList();
                Intrinsics.checkNotNull(emiDetailsList);
                if (!emiDetailsList.isEmpty()) {
                    i10 = 0;
                }
            }
            emiDetailsBottomSheet4.setProceedButtonVisibility(i10);
            this.itemViewBinding.emiPlanDetailsView.setTnCLayoutVisibility(isSelected);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/emi/adapter/EmiSavedCardListAdapter$GetOfferBySelectedTenureListener;", "", "getOfferByTenure", "Lnet/one97/paytm/nativesdk/common/model/ApplyPromoResponse$PaymentOffer;", SDKConstants.KEY_TENURE, "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface GetOfferBySelectedTenureListener {
        ApplyPromoResponse.PaymentOffer getOfferByTenure(String tenure);
    }

    public EmiSavedCardListAdapter(CardSelectionChangeListener cardSelectionListener, SavedCardPlanSelectionLister planSelectionLister, FetchConvenienceFeeForNoCvvCardCallback fetchConvenienceFeeForNoCvvCardCallback, EmiBottomSheetToEmiViewCommunicator bottomSheetCommunicator) {
        Intrinsics.checkNotNullParameter(cardSelectionListener, "cardSelectionListener");
        Intrinsics.checkNotNullParameter(planSelectionLister, "planSelectionLister");
        Intrinsics.checkNotNullParameter(fetchConvenienceFeeForNoCvvCardCallback, "fetchConvenienceFeeForNoCvvCardCallback");
        Intrinsics.checkNotNullParameter(bottomSheetCommunicator, "bottomSheetCommunicator");
        this.cardSelectionListener = cardSelectionListener;
        this.planSelectionLister = planSelectionLister;
        this.fetchConvenienceFeeForNoCvvCardCallback = fetchConvenienceFeeForNoCvvCardCallback;
        this.bottomSheetCommunicator = bottomSheetCommunicator;
        this.selectedPosition = -1;
        this.cardItemList = new ArrayList();
        this.openPlanDetailsMap = new LinkedHashMap();
        this.subventionEmiLabel = "";
        this.lockRelease = new Handler();
        this.cardsStateMachine = new LinkedHashMap();
    }

    private final EmiCardListData getOldCardOrElse(EmiCardListData currentCard, Map<EmiCardListData, EmiCardListData> tempList) {
        EmiCardListData emiCardListData = tempList.get(currentCard);
        return emiCardListData == null ? currentCard : emiCardListData;
    }

    private final String getSavedCardListCardId(Object card) {
        if (card instanceof SavedInstruments) {
            String cardId = ((SavedInstruments) card).getCardDetails().getCardId();
            return cardId == null ? String.valueOf(card.hashCode()) : cardId;
        }
        if (card instanceof EmiListNewCardModel) {
            return ((EmiListNewCardModel) card).getCardId();
        }
        return null;
    }

    private final boolean ifCardsMatches(Object card1, Object card2) {
        String savedCardListCardId = getSavedCardListCardId(card1);
        String savedCardListCardId2 = getSavedCardListCardId(card2);
        if (savedCardListCardId == null || savedCardListCardId.length() == 0 || savedCardListCardId2 == null || savedCardListCardId2.length() == 0) {
            return false;
        }
        return Intrinsics.areEqual(savedCardListCardId, savedCardListCardId2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$16(final EmiSavedCardListAdapter emiSavedCardListAdapter, EmiSavedCardListViewHolder emiSavedCardListViewHolder, View view) {
        if (emiSavedCardListAdapter.cardClickLocked) {
            return;
        }
        emiSavedCardListAdapter.cardClickLocked = true;
        emiSavedCardListAdapter.lockRelease.postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.emi.adapter.RFQ3AA8
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.cardClickLocked = false;
            }
        }, SFConstants.SF_INFO_BAR_SWITCHING_DELAY);
        if (emiSavedCardListAdapter.selectedPosition != emiSavedCardListViewHolder.getAdapterPosition()) {
            onItemSelected$default(emiSavedCardListAdapter, emiSavedCardListViewHolder.getAdapterPosition(), false, 2, null);
        } else if (emiSavedCardListAdapter.cardItemList.get(emiSavedCardListViewHolder.getAdapterPosition()).getEmiDetailsList() == null) {
            onItemSelected$default(emiSavedCardListAdapter, emiSavedCardListViewHolder.getAdapterPosition(), false, 2, null);
        } else {
            emiSavedCardListAdapter.cardItemList.get(emiSavedCardListViewHolder.getAdapterPosition()).setExpanded(true ^ emiSavedCardListAdapter.cardItemList.get(emiSavedCardListViewHolder.getAdapterPosition()).isExpanded());
            emiSavedCardListAdapter.notifyItemChanged(emiSavedCardListViewHolder.getAdapterPosition());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$17(EmiSavedCardListAdapter emiSavedCardListAdapter, EmiSavedCardListViewHolder emiSavedCardListViewHolder, View view) {
        if (emiSavedCardListAdapter.cardItemList.get(emiSavedCardListViewHolder.getAdapterPosition()).getEmiDetailsList() == null) {
            onItemSelected$default(emiSavedCardListAdapter, emiSavedCardListViewHolder.getAdapterPosition(), false, 2, null);
        } else {
            emiSavedCardListAdapter.cardItemList.get(emiSavedCardListViewHolder.getAdapterPosition()).setExpanded(!emiSavedCardListAdapter.cardItemList.get(emiSavedCardListViewHolder.getAdapterPosition()).isExpanded());
            emiSavedCardListAdapter.notifyItemChanged(emiSavedCardListViewHolder.getAdapterPosition());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$18(EmiSavedCardListViewHolder emiSavedCardListViewHolder, View view) {
        emiSavedCardListViewHolder.getItemViewBinding().getRoot().performClick();
    }

    public static /* synthetic */ void onItemSelected$default(EmiSavedCardListAdapter emiSavedCardListAdapter, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        emiSavedCardListAdapter.onItemSelected(i10, z10);
    }

    public final void addNewCard(EmiListNewCardModel newCardModel) {
        Intrinsics.checkNotNullParameter(newCardModel, "newCardModel");
        EmiCardListData emiCardListData = new EmiCardListData(newCardModel, null, false, false, null, false, false, 0, null, null, false, false, 4094, null);
        this.cardItemList.add(0, emiCardListData);
        onItemSelected(this.cardItemList.indexOf(emiCardListData), true);
    }

    public final void anotherPaymodeSelected() {
        int i10 = this.selectedPosition;
        if (i10 != -1) {
            this.selectedPosition = -1;
            notifyItemChanged(i10);
        }
    }

    public final int checkIfCardExistAsSavedCard(String cardHash) {
        List<EmiCardListData> list = this.cardItemList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((EmiCardListData) obj).getCard() instanceof SavedInstruments) {
                arrayList.add(obj);
            }
        }
        int iIndexOf = -1;
        int i10 = 0;
        for (Object obj2 : arrayList) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            EmiCardListData emiCardListData = (EmiCardListData) obj2;
            Object card = emiCardListData.getCard();
            Intrinsics.checkNotNull(card, "null cannot be cast to non-null type net.one97.paytm.nativesdk.common.model.SavedInstruments");
            if (Intrinsics.areEqual(((SavedInstruments) card).getCardDetails().getCardHash(), cardHash)) {
                iIndexOf = this.cardItemList.indexOf(emiCardListData);
            }
            i10 = i11;
        }
        return iIndexOf;
    }

    public final int checkIfCardIsAddedAsNewCard(String cardNumber) {
        if (cardNumber != null && cardNumber.length() != 0) {
            List<EmiCardListData> list = this.cardItemList;
            ArrayList<EmiCardListData> arrayList = new ArrayList();
            for (Object obj : list) {
                if (((EmiCardListData) obj).getCard() instanceof EmiListNewCardModel) {
                    arrayList.add(obj);
                }
            }
            for (EmiCardListData emiCardListData : arrayList) {
                Object card = emiCardListData.getCard();
                Intrinsics.checkNotNull(card, "null cannot be cast to non-null type net.one97.paytm.nativesdk.emi.adapter.EmiListNewCardModel");
                String string = SDKConstants.cardNumberSpace.toString();
                if (Intrinsics.areEqual(StringsKt.replace$default(StringsKt.trim((CharSequence) ((EmiListNewCardModel) card).getCardId()).toString(), string, "", false, 4, (Object) null), StringsKt.replace$default(StringsKt.trim((CharSequence) cardNumber).toString(), string, "", false, 4, (Object) null))) {
                    return this.cardItemList.indexOf(emiCardListData);
                }
            }
        }
        return -1;
    }

    public final void errorFetchingConvFee(Object card, String planId, boolean disable) {
        Intrinsics.checkNotNullParameter(planId, "planId");
        if (card == null) {
            return;
        }
        int positionOf = getPositionOf(card);
        EmiCardListData emiCardListData = this.cardItemList.get(positionOf);
        emiCardListData.setProceedButtonDisabled(disable);
        int planIdPosition = getPlanIdPosition(positionOf, planId);
        if (planIdPosition != -1) {
            List<EmiDetailsModel> emiDetailsList = emiCardListData.getEmiDetailsList();
            EmiDetailsModel emiDetailsModel = emiDetailsList != null ? emiDetailsList.get(planIdPosition) : null;
            if (emiDetailsModel != null) {
                emiDetailsModel.setConvFeeError(true);
            }
        }
        notifyItemChanged(positionOf);
    }

    public final List<EmiCardListData> getCardItemList() {
        return this.cardItemList;
    }

    public final boolean getCloseOpenEmiDetails() {
        return this.closeOpenEmiDetails;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.cardItemList.size();
    }

    public final int getPlanIdPosition(int cardIndex, String planId) {
        Intrinsics.checkNotNullParameter(planId, "planId");
        int i10 = -1;
        if (cardIndex == -1) {
            return -1;
        }
        List<EmiDetailsModel> emiDetailsList = this.cardItemList.get(cardIndex).getEmiDetailsList();
        if (emiDetailsList != null) {
            int i11 = 0;
            for (Object obj : emiDetailsList) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (Intrinsics.areEqual(((EmiDetailsModel) obj).getPlanId(), planId)) {
                    i10 = i11;
                }
                i11 = i12;
            }
        }
        return i10;
    }

    public final int getPositionOf(Object card) {
        Intrinsics.checkNotNullParameter(card, "card");
        int i10 = -1;
        int i11 = 0;
        for (Object obj : this.cardItemList) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (ifCardsMatches(((EmiCardListData) obj).getCard(), card)) {
                i10 = i11;
            }
            i11 = i12;
        }
        return i10;
    }

    public final int getSelectedPosition() {
        return this.selectedPosition;
    }

    public final void onItemSelected(int selectedPosition, boolean isNewCard) {
        int i10;
        if (isNewCard && (i10 = this.selectedPosition + 1) >= 0 && i10 <= this.cardItemList.size() - 1 && this.selectedPosition != i10) {
            notifyItemRangeChanged(i10, this.cardItemList.size() - 1);
        }
        if (this.cardItemList.get(selectedPosition).getEmiDetailsList() == null) {
            this.cardSelectionListener.onCardSelected(this.cardItemList.get(selectedPosition).getCard(), selectedPosition, false);
            return;
        }
        this.cardSelectionListener.onPayModeSelectionChanged();
        this.cardSelectionListener.onCardSelected(this.cardItemList.get(selectedPosition).getCard(), selectedPosition, true);
        if (!this.cardItemList.get(selectedPosition).isExpanded()) {
            this.cardItemList.get(selectedPosition).setExpanded(true);
        }
        int i11 = this.selectedPosition;
        if (i11 == selectedPosition) {
            notifyItemChanged(i11);
            return;
        }
        this.selectedPosition = selectedPosition;
        if (i11 != -1) {
            notifyItemChanged(i11);
        }
        int i12 = this.selectedPosition;
        if (i12 != -1) {
            notifyItemChanged(i12);
        }
    }

    public final void selectThisCard(String cardNumber) {
        if (cardNumber == null || cardNumber.length() == 0) {
            return;
        }
        List<EmiCardListData> list = this.cardItemList;
        ArrayList<EmiCardListData> arrayList = new ArrayList();
        for (Object obj : list) {
            if (((EmiCardListData) obj).getCard() instanceof EmiListNewCardModel) {
                arrayList.add(obj);
            }
        }
        for (EmiCardListData emiCardListData : arrayList) {
            Object card = emiCardListData.getCard();
            Intrinsics.checkNotNull(card, "null cannot be cast to non-null type net.one97.paytm.nativesdk.emi.adapter.EmiListNewCardModel");
            String string = SDKConstants.cardNumberSpace.toString();
            if (Intrinsics.areEqual(StringsKt.replace$default(StringsKt.trim((CharSequence) ((EmiListNewCardModel) card).getCardId()).toString(), string, "", false, 4, (Object) null), StringsKt.replace$default(StringsKt.trim((CharSequence) cardNumber).toString(), string, "", false, 4, (Object) null))) {
                onItemSelected$default(this, this.cardItemList.indexOf(emiCardListData), false, 2, null);
            }
        }
    }

    public final void setCloseOpenEmiDetails(boolean z10) {
        this.closeOpenEmiDetails = z10;
    }

    public final void setConvenienceFee(Object card, String planId, double convenienceFee) {
        int positionOf;
        int planIdPosition;
        Intrinsics.checkNotNullParameter(planId, "planId");
        if (card == null || (planIdPosition = getPlanIdPosition((positionOf = getPositionOf(card)), planId)) == -1) {
            return;
        }
        List<EmiDetailsModel> emiDetailsList = this.cardItemList.get(positionOf).getEmiDetailsList();
        EmiDetailsModel emiDetailsModel = emiDetailsList != null ? emiDetailsList.get(planIdPosition) : null;
        if (emiDetailsModel != null) {
            emiDetailsModel.setConvFee(convenienceFee);
        }
        if (emiDetailsModel != null) {
            emiDetailsModel.setConvFeeFetched(true);
        }
        notifyItemChanged(positionOf);
    }

    public final void setPreSelectFirstCard(boolean preselectFirstCard) {
        this.preselectFirstCard = preselectFirstCard;
    }

    public final void setSavedCardsList(List<? extends SavedInstruments> savedCards, List<EmiListNewCardModel> newCards, boolean preselectFirstNewCard) {
        Intrinsics.checkNotNullParameter(savedCards, "savedCards");
        Intrinsics.checkNotNullParameter(newCards, "newCards");
        for (EmiCardListData emiCardListData : this.cardItemList) {
            this.cardsStateMachine.put(emiCardListData, emiCardListData);
        }
        this.cardItemList.clear();
        EmiListNewCardModel emiListNewCardModel = null;
        for (EmiListNewCardModel emiListNewCardModel2 : CollectionsKt.reversed(newCards)) {
            if (emiListNewCardModel == null) {
                emiListNewCardModel = emiListNewCardModel2;
            }
            this.cardItemList.add(getOldCardOrElse(new EmiCardListData(emiListNewCardModel2, null, false, false, null, false, false, 0, null, null, false, false, 4094, null), this.cardsStateMachine));
        }
        Iterator<T> it2 = savedCards.iterator();
        while (it2.hasNext()) {
            this.cardItemList.add(getOldCardOrElse(new EmiCardListData((SavedInstruments) it2.next(), null, false, false, null, false, false, 0, null, null, false, false, 4094, null), this.cardsStateMachine));
        }
        if (!preselectFirstNewCard) {
            if (savedCards.isEmpty() || !this.preselectFirstCard) {
                notifyDataSetChanged();
                return;
            } else {
                onItemSelected$default(this, 0, false, 2, null);
                return;
            }
        }
        if (emiListNewCardModel != null) {
            this.selectedPosition = 0;
            onItemSelected(0, true);
        } else if (savedCards.isEmpty() || !this.preselectFirstCard) {
            notifyDataSetChanged();
        } else {
            onItemSelected$default(this, 0, false, 2, null);
        }
    }

    public final void startButtonLoading(Object card) {
        int positionOf;
        if (card == null || (positionOf = getPositionOf(card)) == -1) {
            return;
        }
        this.cardItemList.get(positionOf).setLoading(true);
        notifyItemChanged(positionOf);
    }

    public final void startConvFeeLoading(Object card, String planId) {
        int positionOf;
        int planIdPosition;
        Intrinsics.checkNotNullParameter(planId, "planId");
        if (card == null || (planIdPosition = getPlanIdPosition((positionOf = getPositionOf(card)), planId)) == -1) {
            return;
        }
        EmiCardListData emiCardListData = this.cardItemList.get(positionOf);
        emiCardListData.setLoading(true);
        List<EmiDetailsModel> emiDetailsList = emiCardListData.getEmiDetailsList();
        EmiDetailsModel emiDetailsModel = emiDetailsList != null ? emiDetailsList.get(planIdPosition) : null;
        if (emiDetailsModel != null) {
            emiDetailsModel.setConvFeeFetching(true);
        }
        notifyItemChanged(positionOf);
    }

    public final void stopButtonLoading(Object card) {
        int positionOf;
        if (card == null || (positionOf = getPositionOf(card)) == -1) {
            return;
        }
        this.cardItemList.get(positionOf).setLoading(false);
        notifyItemChanged(positionOf);
    }

    public final void stopConvFeeLoading(Object card, String planId) {
        int positionOf;
        int planIdPosition;
        Intrinsics.checkNotNullParameter(planId, "planId");
        if (card == null || (planIdPosition = getPlanIdPosition((positionOf = getPositionOf(card)), planId)) == -1) {
            return;
        }
        EmiCardListData emiCardListData = this.cardItemList.get(positionOf);
        emiCardListData.setLoading(false);
        List<EmiDetailsModel> emiDetailsList = emiCardListData.getEmiDetailsList();
        EmiDetailsModel emiDetailsModel = emiDetailsList != null ? emiDetailsList.get(planIdPosition) : null;
        if (emiDetailsModel != null) {
            emiDetailsModel.setConvFeeFetching(false);
        }
        notifyItemChanged(positionOf);
    }

    public final void updateEmiPlanError(int selectedPosition, String errorMessage, boolean retryAvailable) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        if (selectedPosition < this.cardItemList.size()) {
            this.openPlanDetailsMap.put(Integer.valueOf(selectedPosition), Boolean.TRUE);
            int i10 = this.selectedPosition;
            this.selectedPosition = selectedPosition;
            if (i10 != selectedPosition) {
                notifyItemChanged(i10);
            }
            this.cardItemList.set(selectedPosition, new EmiCardListData(this.cardItemList.get(selectedPosition).getCard(), null, true, retryAvailable, errorMessage, true, false, 0, null, null, false, false, 4032, null));
            notifyItemChanged(selectedPosition);
        }
    }

    public final void updateEmiPlansListOfSelectedCard(int selectedPosition, List<EmiDetailsModel> emiDetailsModels, ArrayList<PaymentIntent> paymentIntent) {
        Intrinsics.checkNotNullParameter(emiDetailsModels, "emiDetailsModels");
        Intrinsics.checkNotNullParameter(paymentIntent, "paymentIntent");
        if (selectedPosition < this.cardItemList.size()) {
            this.openPlanDetailsMap.put(Integer.valueOf(selectedPosition), Boolean.TRUE);
            int i10 = this.selectedPosition;
            this.selectedPosition = selectedPosition;
            if (i10 != selectedPosition) {
                notifyItemChanged(i10);
            }
            this.cardItemList.set(selectedPosition, EmiCardListData.copy$default(this.cardItemList.get(selectedPosition), null, emiDetailsModels, false, false, null, true, false, 0, null, paymentIntent, false, false, 3521, null));
            notifyItemChanged(selectedPosition);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(final EmiSavedCardListViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.getItemViewBinding().emiPlanDetailsView.getContext();
        holder.getItemViewBinding().emiPlanDetailsView.setFetchConvenienceFeeForNoCvvCardCallback(this.fetchConvenienceFeeForNoCvvCardCallback);
        holder.getItemViewBinding().emiPlanDetailsView.setSavedCardPlanSelectionListener(this.planSelectionLister);
        holder.seedData(this.cardItemList.get(position).getCard(), this.selectedPosition == position, position);
        holder.getItemViewBinding().getRoot().setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.emi.adapter.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EmiSavedCardListAdapter.onBindViewHolder$lambda$16(this.njNibPNp, holder, view);
            }
        });
        holder.getItemViewBinding().ivArrowIcon.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.emi.adapter.N1vNRFSd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EmiSavedCardListAdapter.onBindViewHolder$lambda$17(this.njNibPNp, holder, view);
            }
        });
        holder.getItemViewBinding().unselectedCardClickReceiver.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.emi.adapter.XbU7b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EmiSavedCardListAdapter.onBindViewHolder$lambda$18(holder, view);
            }
        });
        holder.hideDivider(position == this.cardItemList.size() - 1);
        if (position == this.cardItemList.size() - 1) {
            this.closeOpenEmiDetails = false;
        }
        if (ConvenienceFeeController.INSTANCE.getInstance().isConvenienceFeeEnabled() && this.cardItemList.get(position).isExpanded()) {
            TextView tvConvFeeApplyLabel = holder.getItemViewBinding().tvConvFeeApplyLabel;
            Intrinsics.checkNotNullExpressionValue(tvConvFeeApplyLabel, "tvConvFeeApplyLabel");
            ExtensionsKt.visible(tvConvFeeApplyLabel);
        } else {
            TextView tvConvFeeApplyLabel2 = holder.getItemViewBinding().tvConvFeeApplyLabel;
            Intrinsics.checkNotNullExpressionValue(tvConvFeeApplyLabel2, "tvConvFeeApplyLabel");
            ExtensionsKt.gone(tvConvFeeApplyLabel2);
        }
        if (this.cardItemList.get(position).getProceedButtonDisabled()) {
            holder.getItemViewBinding().emiPlanDetailsView.disableProceedButton();
        } else {
            holder.getItemViewBinding().emiPlanDetailsView.enableProceedButton();
        }
        if (this.cardItemList.get(position).getLoading()) {
            holder.getItemViewBinding().emiPlanDetailsView.startLoading();
        } else {
            holder.getItemViewBinding().emiPlanDetailsView.stopLoading();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public EmiSavedCardListViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        VI3TfJlk vI3TfJlkOZ7qYn = W7Cnq5.oZ7qYn(LayoutInflater.from(parent.getContext()), R.layout.item_saved_card_in_emi, parent, false);
        Intrinsics.checkNotNullExpressionValue(vI3TfJlkOZ7qYn, "inflate(...)");
        return new EmiSavedCardListViewHolder(this, (ItemSavedCardInEmiBinding) vI3TfJlkOZ7qYn);
    }
}
