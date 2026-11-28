package net.one97.paytm.nativesdk.common.viewmodel;

import android.text.SpannableString;
import android.text.TextUtils;
import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.VX4rr;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import kotlinx.coroutines.flow.Lx1jI;
import net.one97.paytm.nativesdk.ConvenienceFeeController;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.FeesAndDiscountsManager;
import net.one97.paytm.nativesdk.Utils.OfferPromoUtils;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.Utils.VerticalFeeUtility;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.common.helpers.AppliedOfferHelper;
import net.one97.paytm.nativesdk.common.helpers.ConvenienceFeeHelper;
import net.one97.paytm.nativesdk.common.helpers.ItemWiseDiscountHelper;
import net.one97.paytm.nativesdk.common.helpers.OfferHelper;
import net.one97.paytm.nativesdk.common.listeners.ChargesAndOfferBottomListener;
import net.one97.paytm.nativesdk.common.listeners.ChargesAndOfferListener;
import net.one97.paytm.nativesdk.common.model.AppliedOfferDisplayItem;
import net.one97.paytm.nativesdk.common.model.ApplyPromoResponse;
import net.one97.paytm.nativesdk.common.model.PaymentIntent;
import net.one97.paytm.nativesdk.common.model.SuperCashOffer;
import net.one97.paytm.nativesdk.common.model.UPISubPayModeConvFee;
import net.one97.paytm.nativesdk.common.model.VerticalFeeDisplayModel;
import net.one97.paytm.nativesdk.common.model.applyOffer.UnifiedOfferBody;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.BankOfferDetail;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.Item;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.ItemOfferDetails;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.OfferDetail;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.UnifiedOffer;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.unifiedGratificationDetails.UnifiedGratifications;
import net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView;
import net.one97.paytm.nativesdk.emiSubvention.EMIConstants;
import net.one97.paytm.nativesdk.emiSubvention.models.EmiItemWiseDetailsModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010\fJ\u000f\u0010 \u001a\u00020\u000fH\u0002¢\u0006\u0004\b \u0010\u0011J%\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"2\u0006\u0010\u0013\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u000fH\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020&H\u0002¢\u0006\u0004\b'\u0010(J\u0019\u0010)\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b)\u0010\u001aJ\u000f\u0010*\u001a\u00020\nH\u0002¢\u0006\u0004\b*\u0010\fJ\u0011\u0010,\u001a\u0004\u0018\u00010+H\u0002¢\u0006\u0004\b,\u0010-J'\u00102\u001a\u00020\n2\u0016\u00101\u001a\u0012\u0012\u0004\u0012\u00020/0.j\b\u0012\u0004\u0012\u00020/`0H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\nH\u0002¢\u0006\u0004\b4\u0010\fJ\u000f\u00105\u001a\u00020\nH\u0002¢\u0006\u0004\b5\u0010\fJ\u000f\u00106\u001a\u00020\nH\u0002¢\u0006\u0004\b6\u0010\fJ\u0017\u00109\u001a\u0002072\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\nH\u0002¢\u0006\u0004\b;\u0010\fJ\u0019\u0010=\u001a\u00020\n2\b\u0010<\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b=\u0010\u001aJ\u000f\u0010>\u001a\u00020\nH\u0002¢\u0006\u0004\b>\u0010\fJ\u000f\u0010?\u001a\u00020\u000fH\u0002¢\u0006\u0004\b?\u0010\u0011J\u000f\u0010@\u001a\u00020\u000fH\u0002¢\u0006\u0004\b@\u0010\u0011J\u000f\u0010A\u001a\u00020\nH\u0002¢\u0006\u0004\bA\u0010\fJ\r\u0010B\u001a\u00020\n¢\u0006\u0004\bB\u0010\fJ\r\u0010C\u001a\u00020\n¢\u0006\u0004\bC\u0010\fJ\u0015\u0010E\u001a\u00020\u000f2\u0006\u0010D\u001a\u00020\u000f¢\u0006\u0004\bE\u0010FJ\r\u0010G\u001a\u000207¢\u0006\u0004\bG\u0010HR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010IR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010JR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010KR\u0018\u0010L\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010N\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010P\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010R\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010QR\u0016\u0010D\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010QR6\u0010T\u001a\u0016\u0012\u0004\u0012\u00020S\u0018\u00010.j\n\u0012\u0004\u0012\u00020S\u0018\u0001`08\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u00103R\"\u0010Y\u001a\u0002078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010H\"\u0004\b\\\u0010]R$\u0010^\u001a\u0004\u0018\u0001078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010Z\u001a\u0004\b_\u0010H\"\u0004\b`\u0010]R\u0016\u0010a\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010QR\u0016\u0010b\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010ZR\u0016\u0010c\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010QR\u0018\u0010e\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010h\u001a\u00020g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0016\u0010j\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010QR\u0016\u0010k\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010ZR\u0016\u0010l\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010QR\u0016\u0010m\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010QR\u0016\u0010n\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010ZR\u0016\u0010o\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010ZR\u0016\u0010p\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010QR\u0016\u0010q\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010ZR\u0016\u0010r\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010ZR\u0016\u0010s\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010QR\u0016\u0010t\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010ZR\u0016\u0010u\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010ZR\u0016\u0010v\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010QR\u0016\u0010w\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010ZR\u001c\u0010x\u001a\b\u0012\u0004\u0012\u00020S0\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0016\u0010z\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010ZR\u001c\u0010{\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010yR\u0016\u0010|\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010QR\u001b\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020~0}8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R#\u0010\u0082\u0001\u001a\t\u0012\u0004\u0012\u00020~0\u0081\u00018\u0006¢\u0006\u0010\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001¨\u0006\u0086\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/common/viewmodel/ChargesAndOfferDetailViewModel;", "", "Lnet/one97/paytm/nativesdk/common/listeners/ChargesAndOfferListener;", "chargesAndOfferListener", "Lnet/one97/paytm/nativesdk/common/view/ChargesAndOfferDetailView$ChargesAndOfferDataListener;", "listener", "Lnet/one97/paytm/nativesdk/common/listeners/ChargesAndOfferBottomListener;", "chargesAndOfferBottomListener", "<init>", "(Lnet/one97/paytm/nativesdk/common/listeners/ChargesAndOfferListener;Lnet/one97/paytm/nativesdk/common/view/ChargesAndOfferDetailView$ChargesAndOfferDataListener;Lnet/one97/paytm/nativesdk/common/listeners/ChargesAndOfferBottomListener;)V", "", "syncUiState", "()V", "setPlatformFee", "showAvailableOffer", "", "isShowOfferAvailable", "()Z", "fetchingOffer", "offer", "fetchingConvenienceFee", "(Ljava/lang/Object;)Z", "Lnet/one97/paytm/nativesdk/common/helpers/OfferHelper;", "getOfferHelper", "()Lnet/one97/paytm/nativesdk/common/helpers/OfferHelper;", "showOffer", "(Ljava/lang/Object;)V", "Lnet/one97/paytm/nativesdk/common/model/ApplyPromoResponse$PaymentOffer;", "showPromoOffer", "(Lnet/one97/paytm/nativesdk/common/model/ApplyPromoResponse$PaymentOffer;)V", "applyItemWiseDiscountStrip", "clearItemWiseDiscountStrip", "isVoucherPaymentMethod", "isVoucher", "", "Lnet/one97/paytm/nativesdk/common/model/AppliedOfferDisplayItem;", "extractAppliedOffers", "(Lnet/one97/paytm/nativesdk/common/model/ApplyPromoResponse$PaymentOffer;Z)Ljava/util/List;", "Lnet/one97/paytm/nativesdk/common/model/SuperCashOffer$Offer;", "showSuperCashOffer", "(Lnet/one97/paytm/nativesdk/common/model/SuperCashOffer$Offer;)V", "onOfferSuccess", "onOfferError", "Lnet/one97/paytm/nativesdk/common/helpers/ConvenienceFeeHelper;", "getConvenienceFeeHelper", "()Lnet/one97/paytm/nativesdk/common/helpers/ConvenienceFeeHelper;", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/common/model/PaymentIntent;", "Lkotlin/collections/ArrayList;", "paymentIntents", "showConvenienceFee", "(Ljava/util/ArrayList;)V", "showLoader", "hideLoader", "resetKeepLoader", "", "amount", "getAmountValue", "(Ljava/lang/String;)Ljava/lang/String;", "updateValidatePromoTextErrorUI", "message", "setCashbackOffer", "clearCashbackOffer", "showValidatePromoOffer", "isConvenienceFeeEnable", "checkPostValidations", "initialize", AddMoneyDeepLinkConstant.FEATURE_TYPE_RESET, "isPromoCheckNeeded", "checkValidatePromoText", "(Z)Z", "getPayMethod", "()Ljava/lang/String;", "Lnet/one97/paytm/nativesdk/common/listeners/ChargesAndOfferListener;", "Lnet/one97/paytm/nativesdk/common/view/ChargesAndOfferDetailView$ChargesAndOfferDataListener;", "Lnet/one97/paytm/nativesdk/common/listeners/ChargesAndOfferBottomListener;", "offerHelper", "Lnet/one97/paytm/nativesdk/common/helpers/OfferHelper;", "feeHelper", "Lnet/one97/paytm/nativesdk/common/helpers/ConvenienceFeeHelper;", "isPromoFailed", "Z", "isValidatedPromoError", "Lnet/one97/paytm/nativesdk/emiSubvention/models/EmiItemWiseDetailsModel;", "multiItemList", "Ljava/util/ArrayList;", "getMultiItemList", "()Ljava/util/ArrayList;", "setMultiItemList", "totalPayableAmount", "Ljava/lang/String;", "getTotalPayableAmount", "setTotalPayableAmount", "(Ljava/lang/String;)V", EMIConstants.EFFECTIVE_PRICE, "getEffectivePrice", "setEffectivePrice", "isLoaderVisible", "loaderMsgValue", "isCashbackVisible", "Landroid/text/SpannableString;", "cashbackMsgValue", "Landroid/text/SpannableString;", "", "offerIconResValue", "I", "isMultiItemStripVisible", "multiItemStripTextValue", "isViewDetailsVisible", "isPlatformFeeVisible", "platformFeeLabelValue", "platformFeeMsgValue", "isConvenienceFeeVisible", "convenienceFeeLabelValue", "convenienceFeeMsgValue", "isDiscountVisible", "discountLabelValue", "discountMsgValue", "showItemWiseDiscountStrip", "itemWiseDiscountTextValue", "itemWiseDetails", "Ljava/util/List;", "itemWiseEffectivePriceValue", "appliedOffers", "isVoucherPayment", "Lkotlinx/coroutines/flow/ItX6BnZf;", "Lnet/one97/paytm/nativesdk/common/viewmodel/ChargesAndOfferUiState;", "_uiState", "Lkotlinx/coroutines/flow/ItX6BnZf;", "Lkotlinx/coroutines/flow/CWlPQz9u;", "uiState", "Lkotlinx/coroutines/flow/CWlPQz9u;", "getUiState", "()Lkotlinx/coroutines/flow/CWlPQz9u;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChargesAndOfferDetailViewModel {
    public static final int $stable = 8;
    private final ItX6BnZf _uiState;
    private List<AppliedOfferDisplayItem> appliedOffers;
    private SpannableString cashbackMsgValue;
    private final ChargesAndOfferBottomListener chargesAndOfferBottomListener;
    private final ChargesAndOfferListener chargesAndOfferListener;
    private String convenienceFeeLabelValue;
    private String convenienceFeeMsgValue;
    private String discountLabelValue;
    private String discountMsgValue;
    private String effectivePrice;
    private ConvenienceFeeHelper feeHelper;
    private boolean isCashbackVisible;
    private boolean isConvenienceFeeVisible;
    private boolean isDiscountVisible;
    private boolean isLoaderVisible;
    private boolean isMultiItemStripVisible;
    private boolean isPlatformFeeVisible;
    private boolean isPromoCheckNeeded;
    private boolean isPromoFailed;
    private boolean isValidatedPromoError;
    private boolean isViewDetailsVisible;
    private boolean isVoucherPayment;
    private List<EmiItemWiseDetailsModel> itemWiseDetails;
    private String itemWiseDiscountTextValue;
    private String itemWiseEffectivePriceValue;
    private final ChargesAndOfferDetailView.ChargesAndOfferDataListener listener;
    private String loaderMsgValue;
    private ArrayList<EmiItemWiseDetailsModel> multiItemList;
    private String multiItemStripTextValue;
    private OfferHelper offerHelper;
    private int offerIconResValue;
    private String platformFeeLabelValue;
    private String platformFeeMsgValue;
    private boolean showItemWiseDiscountStrip;
    private String totalPayableAmount;
    private final CWlPQz9u uiState;

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.common.viewmodel.ChargesAndOfferDetailViewModel$initialize$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.paytm.nativesdk.common.viewmodel.ChargesAndOfferDetailViewModel$initialize$1", f = "ChargesAndOfferDetailViewModel.kt", i = {}, l = {144}, m = "invokeSuspend", n = {}, s = {})
    public static final class C26181 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        int label;

        public C26181(Continuation<? super C26181> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C26181(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (VX4rr.aXYSYCVY(500L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            DirectPaymentBL.getInstance().isShowMoreInstrumentClicked = false;
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C26181) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public ChargesAndOfferDetailViewModel(ChargesAndOfferListener chargesAndOfferListener, ChargesAndOfferDetailView.ChargesAndOfferDataListener listener, ChargesAndOfferBottomListener chargesAndOfferBottomListener) {
        Intrinsics.checkNotNullParameter(chargesAndOfferListener, "chargesAndOfferListener");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.chargesAndOfferListener = chargesAndOfferListener;
        this.listener = listener;
        this.chargesAndOfferBottomListener = chargesAndOfferBottomListener;
        this.isPromoCheckNeeded = true;
        this.totalPayableAmount = "";
        this.loaderMsgValue = "";
        this.multiItemStripTextValue = "";
        this.platformFeeLabelValue = "";
        this.platformFeeMsgValue = "";
        this.convenienceFeeLabelValue = "";
        this.convenienceFeeMsgValue = "";
        this.discountLabelValue = "";
        this.discountMsgValue = "";
        this.itemWiseDiscountTextValue = "";
        this.itemWiseDetails = CollectionsKt.emptyList();
        this.itemWiseEffectivePriceValue = "";
        this.appliedOffers = CollectionsKt.emptyList();
        ItX6BnZf itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a(new ChargesAndOfferUiState(false, null, false, null, 0, false, false, null, false, false, false, null, null, false, null, null, false, null, null, false, null, null, null, null, false, 33554431, null));
        this._uiState = itX6BnZfEszJ2B0a;
        this.uiState = Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a);
        initialize();
    }

    private final void applyItemWiseDiscountStrip(ApplyPromoResponse.PaymentOffer offer) {
        Double effectivePromoDeduction = offer.getEffectivePromoDeduction();
        String strPriceWithDecimal = AmountFormatUtils.priceWithDecimal(effectivePromoDeduction != null ? effectivePromoDeduction.doubleValue() : 0.0d);
        String bankOfferLabel = VerticalFeeUtility.INSTANCE.getBankOfferLabel(this.listener.getContext());
        FeesAndDiscountsManager.INSTANCE.setDiscount(strPriceWithDecimal, bankOfferLabel);
        this.discountLabelValue = bankOfferLabel;
        this.discountMsgValue = this.listener.getContext().getString(R.string.pg_discount_value, strPriceWithDecimal);
        this.isDiscountVisible = false;
        this.isMultiItemStripVisible = false;
        this.isCashbackVisible = false;
        this.showItemWiseDiscountStrip = true;
        this.isViewDetailsVisible = true;
        this.itemWiseDiscountTextValue = this.listener.getContext().getString(R.string.pg_discount_applied_strip, strPriceWithDecimal);
        List<EmiItemWiseDetailsModel> itemDetailsList = offer.getItemDetailsList();
        if (itemDetailsList == null) {
            itemDetailsList = CollectionsKt.emptyList();
        }
        this.itemWiseDetails = itemDetailsList;
        this.multiItemList = offer.getItemDetailsList();
        this.itemWiseEffectivePriceValue = ExtensionsKt.priceWithDecimal(offer.getTotalEffectivePrice());
        this.offerIconResValue = R.drawable.ic_offer_icon;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkPostValidations() {
        if (!this.listener.isSelected()) {
            reset();
        }
        if (this.isValidatedPromoError) {
            updateValidatePromoTextErrorUI();
        }
    }

    private final void clearCashbackOffer() {
        if (this.cashbackMsgValue == null || this.listener.isSelected() || this.listener.isDisable() || (!isShowOfferAvailable() && !showValidatePromoOffer())) {
            this.isCashbackVisible = false;
        }
        this.offerIconResValue = 0;
        syncUiState();
    }

    private final void clearItemWiseDiscountStrip() {
        this.showItemWiseDiscountStrip = false;
        this.isViewDetailsVisible = false;
        this.itemWiseDiscountTextValue = "";
        this.itemWiseDetails = CollectionsKt.emptyList();
        this.itemWiseEffectivePriceValue = "";
        this.multiItemList = null;
    }

    private final List<AppliedOfferDisplayItem> extractAppliedOffers(ApplyPromoResponse.PaymentOffer offer, boolean isVoucher) {
        List<Item> items;
        List<UnifiedGratifications.UnifiedGratificationBankOfferDetail> bankOfferDetails;
        String str;
        String string;
        List<BankOfferDetail> bankOfferDetails2;
        List<UnifiedOffer> unifiedOffer;
        UnifiedOffer unifiedOffer2;
        List<OfferDetail> offerDetails;
        UnifiedOfferBody unifiedOfferObject = offer.getUnifiedOfferObject();
        OfferDetail offerDetail = (unifiedOfferObject == null || (unifiedOffer = unifiedOfferObject.getUnifiedOffer()) == null || (unifiedOffer2 = (UnifiedOffer) CollectionsKt.firstOrNull((List) unifiedOffer)) == null || (offerDetails = unifiedOffer2.getOfferDetails()) == null) ? null : (OfferDetail) CollectionsKt.firstOrNull((List) offerDetails);
        if (offerDetail == null || (items = offerDetail.getItems()) == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        List<AppliedOfferDisplayItem> listExtractVoucherOffers = AppliedOfferHelper.INSTANCE.extractVoucherOffers(items);
        for (Item item : items) {
            ItemOfferDetails itemOfferDetails = item.getItemOfferDetails();
            if ((itemOfferDetails == null || (bankOfferDetails2 = itemOfferDetails.getBankOfferDetail()) == null) && (bankOfferDetails2 = item.getBankOfferDetails()) == null) {
                bankOfferDetails2 = CollectionsKt.emptyList();
            }
            for (BankOfferDetail bankOfferDetail : bankOfferDetails2) {
                String offerText = bankOfferDetail.getOfferText();
                if (offerText != null && !StringsKt.isBlank(offerText) && !bankOfferDetail.isVoucherOffer()) {
                    arrayList.add(new AppliedOfferDisplayItem(offerText, bankOfferDetail.getTnc(), false, false, 8, null));
                }
            }
        }
        UnifiedGratifications unifiedGratifications = offerDetail.getUnifiedGratifications();
        if (unifiedGratifications != null && (bankOfferDetails = unifiedGratifications.getBankOfferDetails()) != null) {
            for (UnifiedGratifications.UnifiedGratificationBankOfferDetail unifiedGratificationBankOfferDetail : bankOfferDetails) {
                String offerType = unifiedGratificationBankOfferDetail.getOfferType();
                Double value = unifiedGratificationBankOfferDetail.getValue();
                double dDoubleValue = value != null ? value.doubleValue() : 0.0d;
                if (dDoubleValue > 0.0d && offerType != null && !StringsKt.isBlank(offerType)) {
                    if (!StringsKt.equals("discount", offerType, true)) {
                        if (StringsKt.equals("cashback", offerType, true)) {
                            string = this.listener.getContext().getString(R.string.pg_cashback_promo_text, ExtensionsKt.priceWithDecimal(Double.valueOf(dDoubleValue)));
                        } else {
                            str = null;
                        }
                        if (str == null && !StringsKt.isBlank(str)) {
                            if (!arrayList.isEmpty()) {
                                Iterator it2 = arrayList.iterator();
                                do {
                                    if (it2.hasNext()) {
                                    }
                                } while (!Intrinsics.areEqual(((AppliedOfferDisplayItem) it2.next()).getOfferText(), str));
                            }
                            arrayList.add(new AppliedOfferDisplayItem(str, null, false, false, 8, null));
                            break;
                        }
                    } else {
                        string = this.listener.getContext().getString(R.string.pg_discount_promo_text, ExtensionsKt.priceWithDecimal(Double.valueOf(dDoubleValue)));
                    }
                    str = string;
                    if (str == null) {
                    }
                }
            }
        }
        return CollectionsKt.plus((Collection) arrayList, (Iterable) listExtractVoucherOffers);
    }

    private final boolean fetchingConvenienceFee(Object offer) {
        if (!isConvenienceFeeEnable() || this.listener.getPaymentIntent() == null) {
            return false;
        }
        ConvenienceFeeHelper convenienceFeeHelper = getConvenienceFeeHelper();
        if (convenienceFeeHelper == null) {
            return true;
        }
        convenienceFeeHelper.fetchConvenienceFee(offer);
        return true;
    }

    private final boolean fetchingOffer() {
        OfferHelper offerHelper;
        if (!OfferHelper.INSTANCE.isOfferApplicable(this.listener.getPayMethod()) || (offerHelper = getOfferHelper()) == null) {
            return false;
        }
        return offerHelper.fetchingOffer();
    }

    private final String getAmountValue(String amount) {
        String string = this.listener.getContext().getString(R.string.pg_charges_fee_value, AmountFormatUtils.priceWithDecimal(amount));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    private final ConvenienceFeeHelper getConvenienceFeeHelper() {
        if (this.feeHelper == null) {
            this.feeHelper = new ConvenienceFeeHelper(this.listener, new ConvenienceFeeHelper.OnConvenienceFeeCallback() { // from class: net.one97.paytm.nativesdk.common.viewmodel.ChargesAndOfferDetailViewModel.getConvenienceFeeHelper.1
                @Override // net.one97.paytm.nativesdk.common.helpers.ConvenienceFeeHelper.OnConvenienceFeeCallback
                public void onError(PaytmSDKRequestClient.ApiResponseError convFeeError) {
                    ChargesAndOfferDetailViewModel.this.hideLoader();
                    ChargesAndOfferDetailViewModel.this.setPlatformFee();
                    SDKUtility.handleVerticalError(convFeeError, ChargesAndOfferDetailViewModel.this.listener.getContext(), true);
                    ChargesAndOfferDetailViewModel.this.listener.enableDisableProceedButton(false);
                }

                @Override // net.one97.paytm.nativesdk.common.helpers.ConvenienceFeeHelper.OnConvenienceFeeCallback
                public void onSuccess(ArrayList<PaymentIntent> paymentIntents, Object offer) {
                    ChargesAndOfferDetailViewModel.this.reset();
                    if (offer != null) {
                        ChargesAndOfferDetailViewModel.this.showOffer(offer);
                    }
                    if (paymentIntents != null) {
                        ChargesAndOfferDetailViewModel.this.showConvenienceFee(paymentIntents);
                    }
                    ChargesAndOfferDetailViewModel.this.setPlatformFee();
                    ChargesAndOfferDetailViewModel.this.listener.onChargesAndOfferFetched();
                    ChargesAndOfferDetailViewModel.this.checkPostValidations();
                    ChargesAndOfferDetailViewModel.this.hideLoader();
                }
            });
        }
        return this.feeHelper;
    }

    private final OfferHelper getOfferHelper() {
        if (this.offerHelper == null) {
            this.offerHelper = new OfferHelper(this.listener, new OfferHelper.OnOfferCallback() { // from class: net.one97.paytm.nativesdk.common.viewmodel.ChargesAndOfferDetailViewModel.getOfferHelper.1
                @Override // net.one97.paytm.nativesdk.common.helpers.OfferHelper.OnOfferCallback
                public void onError() {
                    ChargesAndOfferDetailViewModel.this.isPromoFailed = true;
                    ChargesAndOfferDetailViewModel.this.onOfferError();
                }

                @Override // net.one97.paytm.nativesdk.common.helpers.OfferHelper.OnOfferCallback
                public void onSuccessPaymentOffer(ApplyPromoResponse.PaymentOffer offer) {
                    ChargesAndOfferDetailViewModel.this.isValidatedPromoError = false;
                    ChargesAndOfferDetailViewModel.this.isPromoFailed = false;
                    ChargesAndOfferDetailViewModel.this.onOfferSuccess(offer);
                }

                @Override // net.one97.paytm.nativesdk.common.helpers.OfferHelper.OnOfferCallback
                public void onSuccessSuperCashOffer(SuperCashOffer.Offer offer) {
                    ChargesAndOfferDetailViewModel.this.isPromoFailed = false;
                    ChargesAndOfferDetailViewModel.this.onOfferSuccess(offer);
                }

                @Override // net.one97.paytm.nativesdk.common.helpers.OfferHelper.OnOfferCallback
                public void onSuccess(UnifiedOfferBody unifiedOffers) {
                }
            });
        }
        return this.offerHelper;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideLoader() {
        FeesAndDiscountsManager.INSTANCE.setLoaderVisibility(false);
        this.isLoaderVisible = false;
        this.chargesAndOfferListener.stopLoaderAnimation();
        ChargesAndOfferBottomListener chargesAndOfferBottomListener = this.chargesAndOfferBottomListener;
        if (chargesAndOfferBottomListener != null) {
            chargesAndOfferBottomListener.loaderVisibility(false);
        }
        syncUiState();
    }

    private final boolean isConvenienceFeeEnable() {
        if (this.listener.isSelected() && ConvenienceFeeController.INSTANCE.getInstance().isConvenienceFeeEnabled()) {
            return (PaymentModeUtils.isWalletPaymode(this.listener.getPayMethod()) && PaymentCalcUtils.isHybridCase()) ? false : true;
        }
        return false;
    }

    private final boolean isShowOfferAvailable() {
        OfferHelper offerHelper = getOfferHelper();
        return offerHelper != null && offerHelper.isShowOfferApplicable();
    }

    private final boolean isVoucherPaymentMethod() {
        return StringsKt.equals(this.listener.getPayMethod(), "Gift Voucher", true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onOfferError() {
        if (fetchingConvenienceFee(null)) {
            return;
        }
        hideLoader();
        setPlatformFee();
        this.listener.onOfferNotApplicable();
        if (this.isPromoFailed) {
            checkValidatePromoText(this.isPromoCheckNeeded);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onOfferSuccess(Object offer) {
        if (offer instanceof ApplyPromoResponse.PaymentOffer) {
            ApplyPromoResponse.PaymentOffer paymentOffer = (ApplyPromoResponse.PaymentOffer) offer;
            if (OfferPromoUtils.isOfferValid(paymentOffer)) {
                ChargesAndOfferDetailView.ChargesAndOfferDataListener chargesAndOfferDataListener = this.listener;
                Double effectivePromoDeduction = paymentOffer.getEffectivePromoDeduction();
                chargesAndOfferDataListener.setTotalDiscount(effectivePromoDeduction != null ? effectivePromoDeduction.doubleValue() : 0.0d);
            }
        }
        if (!this.listener.isSelected()) {
            hideLoader();
            if (offer != null) {
                showOffer(offer);
                return;
            }
            return;
        }
        if (fetchingConvenienceFee(offer)) {
            return;
        }
        resetKeepLoader();
        if (offer != null) {
            showOffer(offer);
        }
        setPlatformFee();
        this.listener.onChargesAndOfferFetched();
        checkPostValidations();
        hideLoader();
    }

    private final void resetKeepLoader() {
        FeesAndDiscountsManager.INSTANCE.clearFees();
        ChargesAndOfferBottomListener chargesAndOfferBottomListener = this.chargesAndOfferBottomListener;
        if (chargesAndOfferBottomListener != null) {
            chargesAndOfferBottomListener.removeAll();
        }
        this.isPlatformFeeVisible = false;
        this.platformFeeLabelValue = "";
        this.platformFeeMsgValue = "";
        this.isConvenienceFeeVisible = false;
        this.convenienceFeeLabelValue = "";
        this.convenienceFeeMsgValue = "";
        this.isDiscountVisible = false;
        this.discountLabelValue = "";
        this.discountMsgValue = "";
        this.isMultiItemStripVisible = false;
        this.multiItemStripTextValue = "";
        clearItemWiseDiscountStrip();
        this.appliedOffers = CollectionsKt.emptyList();
        this.isVoucherPayment = false;
        clearCashbackOffer();
        syncUiState();
    }

    private final void setCashbackOffer(Object message) {
        SpannableString spannableString;
        if (message instanceof String) {
            spannableString = new SpannableString((CharSequence) message);
        } else {
            spannableString = message instanceof SpannableString ? (SpannableString) message : null;
        }
        if (TextUtils.isEmpty(spannableString)) {
            clearCashbackOffer();
        } else {
            this.cashbackMsgValue = spannableString;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPlatformFee() {
        VerticalFeeUtility verticalFeeUtility = VerticalFeeUtility.INSTANCE;
        if (verticalFeeUtility.isPlatformFeeApplicable() && this.listener.getPaymentIntent() != null) {
            if (PaymentCalcUtils.isHybridCase() && PaymentModeUtils.isWalletPaymode(this.listener.getPayMethod())) {
                return;
            }
            this.platformFeeLabelValue = verticalFeeUtility.getPlatformFeeLabel(this.listener.getContext());
            this.platformFeeMsgValue = getAmountValue(String.valueOf(verticalFeeUtility.getPlatformFee()));
            ChargesAndOfferBottomListener chargesAndOfferBottomListener = this.chargesAndOfferBottomListener;
            if (chargesAndOfferBottomListener != null) {
                chargesAndOfferBottomListener.showPlatformFeeLabel(this.platformFeeLabelValue);
            }
            ChargesAndOfferBottomListener chargesAndOfferBottomListener2 = this.chargesAndOfferBottomListener;
            if (chargesAndOfferBottomListener2 != null) {
                chargesAndOfferBottomListener2.showPlatformFee(AmountFormatUtils.priceWithDecimal(verticalFeeUtility.getPlatformFee()));
            }
            FeesAndDiscountsManager.INSTANCE.setPlatformFee(AmountFormatUtils.priceWithDecimal(verticalFeeUtility.getPlatformFee()), this.platformFeeLabelValue);
            this.isPlatformFeeVisible = true;
            syncUiState();
        }
    }

    private final void showAvailableOffer() {
        if (OfferHelper.INSTANCE.isOfferApplicable(this.listener.getPayMethod())) {
            OfferHelper offerHelper = getOfferHelper();
            if (offerHelper != null) {
                offerHelper.showAvailableOffer();
            }
            if (isShowOfferAvailable()) {
                checkValidatePromoText(this.isPromoCheckNeeded);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showConvenienceFee(ArrayList<PaymentIntent> paymentIntents) {
        UPISubPayModeConvFee upiSubPayModeConvFee;
        UPISubPayModeConvFee upiSubPayModeConvFee2;
        Iterator<PaymentIntent> it2 = paymentIntents.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        String offerMsg = null;
        double convFee = 0.0d;
        while (it2.hasNext()) {
            PaymentIntent next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            PaymentIntent paymentIntent = next;
            convFee += paymentIntent.getConvFee();
            if (DirectPaymentBL.getInstance().isAddMoney() && ExtensionsKt.isNotNullNotBlank(paymentIntent.getOfferMsg())) {
                offerMsg = paymentIntent.getOfferMsg();
            }
        }
        boolean zAreEqual = false;
        if (convFee <= 0.0d) {
            this.listener.setConvenienceFee(0.0d);
            VerticalFeeDisplayModel verticalFeeDisplayModel = MerchantBL.getMerchantInstance().getVerticalFeeDisplayModel();
            if (verticalFeeDisplayModel != null && (upiSubPayModeConvFee2 = verticalFeeDisplayModel.getUpiSubPayModeConvFee()) != null) {
                zAreEqual = Intrinsics.areEqual(upiSubPayModeConvFee2.isUpiSubModeFeeEnable(), Boolean.TRUE);
            }
            if (zAreEqual) {
                ChargesAndOfferBottomListener chargesAndOfferBottomListener = this.chargesAndOfferBottomListener;
                if (chargesAndOfferBottomListener != null) {
                    chargesAndOfferBottomListener.showAdditionalFeeMightApplied();
                }
                FeesAndDiscountsManager.INSTANCE.setAdditionalFee(true);
            }
            syncUiState();
            return;
        }
        VerticalFeeDisplayModel verticalFeeDisplayModel2 = MerchantBL.getMerchantInstance().getVerticalFeeDisplayModel();
        if (verticalFeeDisplayModel2 != null && (upiSubPayModeConvFee = verticalFeeDisplayModel2.getUpiSubPayModeConvFee()) != null) {
            zAreEqual = Intrinsics.areEqual(upiSubPayModeConvFee.isUpiSubModeFeeEnable(), Boolean.TRUE);
        }
        if (zAreEqual) {
            ChargesAndOfferBottomListener chargesAndOfferBottomListener2 = this.chargesAndOfferBottomListener;
            if (chargesAndOfferBottomListener2 != null) {
                chargesAndOfferBottomListener2.showAdditionalFeeMightApplied();
            }
            FeesAndDiscountsManager.INSTANCE.setAdditionalFee(true);
        } else {
            String convenienceFeeLabel = VerticalFeeUtility.INSTANCE.getConvenienceFeeLabel(this.listener.getContext(), this.listener.getPayMethod());
            this.convenienceFeeLabelValue = convenienceFeeLabel;
            ChargesAndOfferBottomListener chargesAndOfferBottomListener3 = this.chargesAndOfferBottomListener;
            if (chargesAndOfferBottomListener3 != null) {
                chargesAndOfferBottomListener3.showConvinienceFeeLabel(convenienceFeeLabel);
            }
            if (ExtensionsKt.isNotNullNotBlank(offerMsg) && this.listener.isSelected()) {
                setCashbackOffer(offerMsg);
                this.offerIconResValue = R.drawable.ic_offer_applied;
                this.isCashbackVisible = true;
            }
            this.convenienceFeeMsgValue = getAmountValue(String.valueOf(convFee));
            this.listener.setConvenienceFee(convFee);
            ChargesAndOfferBottomListener chargesAndOfferBottomListener4 = this.chargesAndOfferBottomListener;
            if (chargesAndOfferBottomListener4 != null) {
                chargesAndOfferBottomListener4.showConvinienceFee(AmountFormatUtils.priceWithDecimal(String.valueOf(convFee)));
            }
            FeesAndDiscountsManager.INSTANCE.setConvenienceFee(AmountFormatUtils.priceWithDecimal(String.valueOf(convFee)), this.convenienceFeeLabelValue);
            this.isConvenienceFeeVisible = true;
        }
        syncUiState();
    }

    private final void showLoader() {
        FeesAndDiscountsManager.INSTANCE.setLoaderVisibility(true);
        this.loaderMsgValue = this.listener.getContext().getString(R.string.pg_charges_loader_msg);
        this.isLoaderVisible = false;
        this.chargesAndOfferListener.startLoaderAnimation();
        ChargesAndOfferBottomListener chargesAndOfferBottomListener = this.chargesAndOfferBottomListener;
        if (chargesAndOfferBottomListener != null) {
            chargesAndOfferBottomListener.loaderVisibility(true);
        }
        ChargesAndOfferBottomListener chargesAndOfferBottomListener2 = this.chargesAndOfferBottomListener;
        if (chargesAndOfferBottomListener2 != null) {
            chargesAndOfferBottomListener2.loaderMsg(this.loaderMsgValue);
        }
        syncUiState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showOffer(Object offer) {
        if (isConvenienceFeeEnable() && this.listener.getPaymentIntent() == null) {
            return;
        }
        if (offer instanceof ApplyPromoResponse.PaymentOffer) {
            showPromoOffer((ApplyPromoResponse.PaymentOffer) offer);
        } else if (offer instanceof SuperCashOffer.Offer) {
            showSuperCashOffer((SuperCashOffer.Offer) offer);
        }
    }

    private final void showPromoOffer(ApplyPromoResponse.PaymentOffer offer) {
        if (this.isPromoFailed) {
            checkValidatePromoText(this.isPromoCheckNeeded);
            return;
        }
        OfferHelper offerHelper = getOfferHelper();
        if (offerHelper == null || offerHelper.isOfferValid(offer)) {
            this.chargesAndOfferListener.changeOfferTextBgColor(false);
            this.isVoucherPayment = isVoucherPaymentMethod();
            clearItemWiseDiscountStrip();
            if (this.listener.isSelected()) {
                this.listener.showOfferAnimation(false);
                List<AppliedOfferDisplayItem> listExtractAppliedOffers = extractAppliedOffers(offer, this.isVoucherPayment);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listExtractAppliedOffers) {
                    if (((AppliedOfferDisplayItem) obj).isVoucherOffer()) {
                        arrayList.add(obj);
                    }
                }
                boolean zIsEmpty = arrayList.isEmpty();
                if (ItemWiseDiscountHelper.INSTANCE.shouldShowItemWiseDiscountStrip(offer, this.listener.getPayMethod())) {
                    applyItemWiseDiscountStrip(offer);
                    if (zIsEmpty) {
                        this.appliedOffers = CollectionsKt.emptyList();
                    } else {
                        this.showItemWiseDiscountStrip = false;
                        ArrayList arrayList2 = new ArrayList();
                        String promotext = offer.getPromotext();
                        if (promotext != null && !StringsKt.isBlank(promotext)) {
                            arrayList2.add(new AppliedOfferDisplayItem(promotext, null, false, true));
                        }
                        arrayList2.addAll(arrayList);
                        this.appliedOffers = arrayList2;
                    }
                } else if (offer.isHasBothCashbackAndDiscount()) {
                    this.offerIconResValue = R.drawable.ic_offer_applied;
                    this.isCashbackVisible = false;
                    this.isMultiItemStripVisible = zIsEmpty;
                    String promotext2 = offer.getPromotext();
                    this.multiItemStripTextValue = promotext2 != null ? promotext2 : "";
                    if (zIsEmpty) {
                        this.appliedOffers = CollectionsKt.emptyList();
                    } else {
                        ArrayList arrayList3 = new ArrayList();
                        String promotext3 = offer.getPromotext();
                        if (promotext3 != null && !StringsKt.isBlank(promotext3)) {
                            arrayList3.add(new AppliedOfferDisplayItem(promotext3, null, false, false, 8, null));
                        }
                        arrayList3.addAll(arrayList);
                        this.appliedOffers = arrayList3;
                    }
                } else {
                    this.isMultiItemStripVisible = false;
                    if (OfferPromoUtils.hasCashBackOffer(offer)) {
                        this.offerIconResValue = R.drawable.ic_offer_applied;
                        String promotext4 = offer.getPromotext();
                        setCashbackOffer(promotext4 != null ? promotext4 : "");
                        this.isCashbackVisible = zIsEmpty;
                        if (zIsEmpty) {
                            this.appliedOffers = CollectionsKt.emptyList();
                        } else {
                            ArrayList arrayList4 = new ArrayList();
                            String promotext5 = offer.getPromotext();
                            if (promotext5 != null && !StringsKt.isBlank(promotext5)) {
                                arrayList4.add(new AppliedOfferDisplayItem(promotext5, null, false, false, 8, null));
                            }
                            arrayList4.addAll(arrayList);
                            this.appliedOffers = arrayList4;
                        }
                    } else if (OfferPromoUtils.hasDiscountOffer(offer)) {
                        Double effectivePromoDeduction = offer.getEffectivePromoDeduction();
                        double dDoubleValue = effectivePromoDeduction != null ? effectivePromoDeduction.doubleValue() : 0.0d;
                        String string = this.listener.getContext().getString(R.string.pg_discount_value, AmountFormatUtils.priceWithDecimal(dDoubleValue));
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        this.discountMsgValue = string;
                        String bankOfferLabel = VerticalFeeUtility.INSTANCE.getBankOfferLabel(this.listener.getContext());
                        FeesAndDiscountsManager.INSTANCE.setDiscount(AmountFormatUtils.priceWithDecimal(dDoubleValue), bankOfferLabel);
                        this.discountLabelValue = bankOfferLabel;
                        this.isDiscountVisible = zIsEmpty;
                        if (zIsEmpty) {
                            this.appliedOffers = CollectionsKt.emptyList();
                        } else {
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.add(new AppliedOfferDisplayItem(bankOfferLabel + " " + string, null, false, false, 8, null));
                            arrayList5.addAll(arrayList);
                            this.appliedOffers = arrayList5;
                        }
                    } else if (zIsEmpty) {
                        this.appliedOffers = CollectionsKt.emptyList();
                    } else {
                        this.appliedOffers = arrayList;
                    }
                }
            } else {
                this.appliedOffers = CollectionsKt.emptyList();
                this.isDiscountVisible = false;
                this.offerIconResValue = 0;
                this.isMultiItemStripVisible = false;
                clearItemWiseDiscountStrip();
                this.listener.showOfferAnimation(true);
                this.isCashbackVisible = false;
            }
            syncUiState();
        }
    }

    private final void showSuperCashOffer(SuperCashOffer.Offer offer) {
        this.isCashbackVisible = true;
        if (this.listener.isSelected()) {
            this.offerIconResValue = R.drawable.ic_offer_applied;
            OfferHelper offerHelper = getOfferHelper();
            setCashbackOffer(offerHelper != null ? offerHelper.getTermsSpannableString(offer.getDisplayText(), offer.getTnc()) : null);
        } else {
            this.offerIconResValue = 0;
            setCashbackOffer(offer.getDisplayText());
        }
        syncUiState();
    }

    private final boolean showValidatePromoOffer() {
        OfferHelper offerHelper;
        if (OfferPromoUtils.shouldShowValidatePromoError() && (offerHelper = getOfferHelper()) != null && offerHelper.showOfferAvailablePayMethod()) {
            return this.isValidatedPromoError;
        }
        return false;
    }

    private final void syncUiState() {
        ItX6BnZf itX6BnZf = this._uiState;
        boolean z10 = this.isLoaderVisible;
        String str = this.loaderMsgValue;
        boolean z11 = this.isCashbackVisible;
        SpannableString spannableString = this.cashbackMsgValue;
        String string = spannableString != null ? spannableString.toString() : null;
        if (string == null) {
            string = "";
        }
        itX6BnZf.setValue(new ChargesAndOfferUiState(z10, str, z11, string, this.offerIconResValue, this.isValidatedPromoError, this.isMultiItemStripVisible, this.multiItemStripTextValue, this.isViewDetailsVisible, false, this.isPlatformFeeVisible, this.platformFeeLabelValue, this.platformFeeMsgValue, this.isConvenienceFeeVisible, this.convenienceFeeLabelValue, this.convenienceFeeMsgValue, this.isDiscountVisible, this.discountLabelValue, this.discountMsgValue, this.showItemWiseDiscountStrip, this.itemWiseDiscountTextValue, this.itemWiseDetails, this.itemWiseEffectivePriceValue, this.appliedOffers, this.isVoucherPayment));
    }

    private final void updateValidatePromoTextErrorUI() {
        this.isCashbackVisible = true;
        this.offerIconResValue = 0;
        this.isPlatformFeeVisible = false;
        setCashbackOffer(this.listener.getContext().getString(R.string.pg_applied_promocode_not_valid));
        this.chargesAndOfferListener.changeOfferTextBgColor(true);
        this.listener.enableDisableProceedButton(false);
        syncUiState();
    }

    public final boolean checkValidatePromoText(boolean isPromoCheckNeeded) {
        this.isPromoCheckNeeded = isPromoCheckNeeded;
        if (OfferPromoUtils.shouldShowValidatePromoError() && (!isPromoCheckNeeded || this.isPromoFailed || Intrinsics.areEqual(DirectPaymentBL.getInstance().getPaymentFlowBankOffer(), "ADDANDPAY"))) {
            updateValidatePromoTextErrorUI();
            this.isValidatedPromoError = true;
            return true;
        }
        if (this.isValidatedPromoError) {
            this.isValidatedPromoError = false;
            initialize();
        }
        return false;
    }

    public final String getEffectivePrice() {
        return this.effectivePrice;
    }

    public final ArrayList<EmiItemWiseDetailsModel> getMultiItemList() {
        return this.multiItemList;
    }

    public final String getPayMethod() {
        return this.listener.getPayMethod();
    }

    public final String getTotalPayableAmount() {
        return this.totalPayableAmount;
    }

    public final CWlPQz9u getUiState() {
        return this.uiState;
    }

    public final void initialize() {
        if (DirectPaymentBL.getInstance().isShowMoreInstrumentClicked) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.eLbhX59K()), null, null, new C26181(null), 3, null);
        } else {
            reset();
        }
        if (this.listener.isDisable()) {
            return;
        }
        if (!this.listener.isSelected()) {
            ConvenienceFeeHelper convenienceFeeHelper = this.feeHelper;
            if (convenienceFeeHelper != null) {
                convenienceFeeHelper.setApiCallInProgress(false);
            }
            showAvailableOffer();
            return;
        }
        showLoader();
        if (fetchingOffer() || fetchingConvenienceFee(null)) {
            return;
        }
        hideLoader();
        setPlatformFee();
        checkPostValidations();
    }

    public final void reset() {
        hideLoader();
        resetKeepLoader();
    }

    public final void setEffectivePrice(String str) {
        this.effectivePrice = str;
    }

    public final void setMultiItemList(ArrayList<EmiItemWiseDetailsModel> arrayList) {
        this.multiItemList = arrayList;
    }

    public final void setTotalPayableAmount(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.totalPayableAmount = str;
    }
}
