package net.one97.paytm.nativesdk.common.helpers;

import android.content.Context;
import android.content.DialogInterface;
import com.android.volley.VolleyError;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.ApiSession;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.Utils.DialogUtility;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.OfferPromoUtils;
import net.one97.paytm.nativesdk.common.model.ApplyPromoRequest;
import net.one97.paytm.nativesdk.common.model.ApplyPromoResponse;
import net.one97.paytm.nativesdk.common.model.applyOffer.ApplyOfferResponse;
import net.one97.paytm.nativesdk.common.model.applyOffer.Body;
import net.one97.paytm.nativesdk.common.model.applyOffer.UnifiedOfferBody;
import net.one97.paytm.nativesdk.common.model.simplifiedUnified.SimplifiedUnifiedOffers;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.Item;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.ItemOfferDetails;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.OfferDetail;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.UnifiedOffer;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.unifiedGratificationDetails.UnifiedGratifications;
import net.one97.paytm.nativesdk.common.view.ChargesAndOfferDetailView;
import net.one97.paytm.nativesdk.emi.mapper.Mapper;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\r\u001a\u00020\u000eH\u0002J\u0006\u0010\f\u001a\u00020\tJ\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0011\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u0010\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0015\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u0018\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u001a\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0012\u001a\u00020\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lnet/one97/paytm/nativesdk/common/helpers/BankOfferHelper;", "", "listener", "Lnet/one97/paytm/nativesdk/common/view/ChargesAndOfferDetailView$ChargesAndOfferDataListener;", "offerCallback", "Lnet/one97/paytm/nativesdk/common/helpers/OfferHelper$OnOfferCallback;", "<init>", "(Lnet/one97/paytm/nativesdk/common/view/ChargesAndOfferDetailView$ChargesAndOfferDataListener;Lnet/one97/paytm/nativesdk/common/helpers/OfferHelper$OnOfferCallback;)V", "isApiCallInProgress", "", SDKConstants.KEY_BANK_CODE, "", "isShowOfferAvailable", "getContext", "Landroid/content/Context;", "fetchBankOffer", "", "showIfAvailableOffer", "paymentOption", "Lnet/one97/paytm/nativesdk/common/model/ApplyPromoRequest$PaymentOption;", "callOfferApi", "isOfferValid", "offer", "Lnet/one97/paytm/nativesdk/common/model/ApplyPromoResponse$PaymentOffer;", "setPaymentOfferData", "sendSuccessCallback", "unifiedOfferBody", "Lnet/one97/paytm/nativesdk/common/model/applyOffer/UnifiedOfferBody;", "getPaymentOffers", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankOfferHelper {
    private String bankCode;
    private boolean isApiCallInProgress;
    private boolean isShowOfferAvailable;
    private ChargesAndOfferDetailView.ChargesAndOfferDataListener listener;
    private OfferHelper.OnOfferCallback offerCallback;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static boolean isMultiItemOffer = ExtensionsKt.isNotNullNotEmpty(OfferPromoUtils.getItemsListFromFpo());

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\b\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lnet/one97/paytm/nativesdk/common/helpers/BankOfferHelper$Companion;", "", "<init>", "()V", "isMultiItemOffer", "", "applyPromoBulkOffer", "", "context", "Landroid/content/Context;", "unifiedOffers", "", "Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/UnifiedOffer;", SDKConstants.PAY_METHOD, "", "paymentOption", "Lnet/one97/paytm/nativesdk/common/model/ApplyPromoRequest$PaymentOption;", "unifiedOfferToUIModelMapper", "Lnet/one97/paytm/nativesdk/common/model/ApplyPromoResponse$PaymentOffer;", "unifiedOffersBody", "Lnet/one97/paytm/nativesdk/common/model/applyOffer/UnifiedOfferBody;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ApplyPromoResponse.PaymentOffer unifiedOfferToUIModelMapper(Context context, UnifiedOfferBody unifiedOffersBody) {
            List<UnifiedOffer> unifiedOffer;
            UnifiedOffer unifiedOffer2;
            List<OfferDetail> offerDetails;
            OfferDetail offerDetail;
            double dDoubleValue;
            double dDoubleValue2;
            String string;
            List<UnifiedGratifications.UnifiedGratificationBankOfferDetail> bankOfferDetails;
            if (unifiedOffersBody == null || (unifiedOffer = unifiedOffersBody.getUnifiedOffer()) == null || (unifiedOffer2 = (UnifiedOffer) CollectionsKt.firstOrNull((List) unifiedOffer)) == null || (offerDetails = unifiedOffer2.getOfferDetails()) == null || (offerDetail = (OfferDetail) CollectionsKt.firstOrNull((List) offerDetails)) == null) {
                return null;
            }
            UnifiedGratifications unifiedGratifications = offerDetail.getUnifiedGratifications();
            if (unifiedGratifications == null || (bankOfferDetails = unifiedGratifications.getBankOfferDetails()) == null) {
                dDoubleValue = 0.0d;
                dDoubleValue2 = 0.0d;
            } else {
                dDoubleValue = 0.0d;
                dDoubleValue2 = 0.0d;
                for (UnifiedGratifications.UnifiedGratificationBankOfferDetail unifiedGratificationBankOfferDetail : bankOfferDetails) {
                    if (ExtensionsKt.equalsIgnoringCase("discount", unifiedGratificationBankOfferDetail.getOfferType())) {
                        Double value = unifiedGratificationBankOfferDetail.getValue();
                        dDoubleValue += value != null ? value.doubleValue() : 0.0d;
                    } else if (ExtensionsKt.equalsIgnoringCase("cashback", unifiedGratificationBankOfferDetail.getOfferType())) {
                        Double value2 = unifiedGratificationBankOfferDetail.getValue();
                        dDoubleValue2 += value2 != null ? value2.doubleValue() : 0.0d;
                    }
                }
            }
            if (dDoubleValue2 > 0.0d && dDoubleValue > 0.0d) {
                string = context.getString(R.string.pg_cashback_and_discount_promo_text, ExtensionsKt.priceWithDecimal(Double.valueOf(dDoubleValue)), ExtensionsKt.priceWithDecimal(Double.valueOf(dDoubleValue2)));
            } else if (dDoubleValue2 > 0.0d) {
                string = context.getString(R.string.pg_cashback_promo_text, ExtensionsKt.priceWithDecimal(Double.valueOf(dDoubleValue2)));
            } else {
                string = dDoubleValue > 0.0d ? context.getString(R.string.pg_discount_promo_text, ExtensionsKt.priceWithDecimal(Double.valueOf(dDoubleValue))) : "";
            }
            Intrinsics.checkNotNull(string);
            ApplyPromoResponse.PaymentOffer paymentOffer = new ApplyPromoResponse.PaymentOffer();
            paymentOffer.setEffectivePromoDeduction(Double.valueOf(dDoubleValue));
            paymentOffer.setEffectivePromoSaving(Double.valueOf(dDoubleValue2 + dDoubleValue));
            paymentOffer.setTotalInstantDiscount(AmountFormatUtils.priceWithDecimal(dDoubleValue));
            paymentOffer.setTotalCashbackAmount(AmountFormatUtils.priceWithDecimal(dDoubleValue2));
            paymentOffer.setPromotext(string);
            ArrayList<ApplyPromoResponse.OfferBreakup> arrayList = new ArrayList<>();
            ApplyPromoResponse.OfferBreakup offerBreakup = new ApplyPromoResponse.OfferBreakup();
            offerBreakup.setCashbackAmount(AmountFormatUtils.priceWithDecimal(dDoubleValue2));
            offerBreakup.setInstantDiscount(AmountFormatUtils.priceWithDecimal(dDoubleValue));
            offerBreakup.setPayMethod(unifiedOffer2.getPayMethod());
            offerBreakup.setPromotext(string);
            offerBreakup.setPromoVisibility("true");
            arrayList.add(offerBreakup);
            paymentOffer.setOfferBreakup(arrayList);
            paymentOffer.setPrePromoText(offerDetail.getPrePromoText());
            String prePromoText = paymentOffer.getPrePromoText();
            if (prePromoText == null || prePromoText.length() == 0) {
                if (dDoubleValue > 0.0d && dDoubleValue2 > 0.0d) {
                    paymentOffer.setPrePromoText(context.getString(R.string.pg_offer_available));
                } else if (dDoubleValue > 0.0d) {
                    paymentOffer.setPrePromoText(context.getString(R.string.pg_instant_discount_applicable_tap_to_view));
                } else if (dDoubleValue2 > 0.0d) {
                    paymentOffer.setPrePromoText(context.getString(R.string.pg_cashback_applicable_tap_to_view));
                }
            }
            paymentOffer.setStatus(1);
            paymentOffer.setPayMethod(unifiedOffer2.getPayMethod());
            paymentOffer.setTotalPayableAmount(offerDetail.getPayableAmount());
            paymentOffer.setTotalEffectivePrice(offerDetail.getEffectiveAmount());
            paymentOffer.setUnifiedOfferObject(unifiedOffersBody);
            paymentOffer.setUnifiedOffer(true);
            paymentOffer.setItemBasedOffer(ExtensionsKt.isNotNullNotEmpty(OfferPromoUtils.getItemsListFromFpo()));
            if (dDoubleValue2 > 0.0d && dDoubleValue > 0.0d) {
                paymentOffer.setHasBothCashbackAndDiscount(true);
            }
            ArrayList<SimplifiedUnifiedOffers.Item> itemsListFromFpo = OfferPromoUtils.getItemsListFromFpo();
            if (ExtensionsKt.isNotNullNotEmpty(itemsListFromFpo)) {
                paymentOffer.setMultiItem((itemsListFromFpo != null ? itemsListFromFpo.size() : 0) > 1);
                Mapper mapper = Mapper.INSTANCE;
                List<Item> items = offerDetail.getItems();
                Intrinsics.checkNotNull(items);
                paymentOffer.setItemDetailsList(mapper.getItemDetailsList(items, context));
            }
            return paymentOffer;
        }

        public final void applyPromoBulkOffer(Context context, List<UnifiedOffer> unifiedOffers, String payMethod, ApplyPromoRequest.PaymentOption paymentOption) {
            ApplyPromoResponse.PaymentOffer paymentOfferUnifiedOfferToUIModelMapper;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(payMethod, "payMethod");
            if (unifiedOffers == null || paymentOption == null || unifiedOffers.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : unifiedOffers) {
                if (Intrinsics.areEqual(((UnifiedOffer) obj).getPayMethod(), payMethod)) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty() && ApiSession.getInstance().getPaymentOffer(paymentOption) == null) {
                UnifiedOfferBody unifiedOfferBody = new UnifiedOfferBody(((UnifiedOffer) arrayList.get(0)).getUnifiedOffersToken(), arrayList);
                if (((UnifiedOffer) CollectionsKt.firstOrNull((List) arrayList)) == null || (paymentOfferUnifiedOfferToUIModelMapper = BankOfferHelper.INSTANCE.unifiedOfferToUIModelMapper(context, unifiedOfferBody)) == null) {
                    return;
                }
                String payMethod2 = paymentOfferUnifiedOfferToUIModelMapper.getPayMethod();
                if (payMethod2 == null || StringsKt.isBlank(payMethod2)) {
                    paymentOfferUnifiedOfferToUIModelMapper.setPayMethod(payMethod);
                }
                ApiSession.getInstance().setPaymentOffer(paymentOption, paymentOfferUnifiedOfferToUIModelMapper);
            }
        }

        private Companion() {
        }
    }

    private final void callOfferApi(final ApplyPromoRequest.PaymentOption paymentOption) {
        if (Intrinsics.areEqual(this.listener.getPayMethod(), "NET_BANKING")) {
            String str = this.bankCode;
            if (str != null && Intrinsics.areEqual(str, paymentOption.getBankCode()) && this.isApiCallInProgress) {
                return;
            } else {
                this.bankCode = paymentOption.getBankCode();
            }
        } else if (this.isApiCallInProgress) {
            return;
        }
        if (!NetworkUrlUtils.isNetworkAvailable(this.listener.getContext())) {
            DialogUtility.showNoInternetDialog(this.listener.getContext(), new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.common.helpers.MY3jR
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    BankOfferHelper.callOfferApi$lambda$0(dialogInterface, i10);
                }
            });
            this.listener.enableDisableProceedButton(false);
            return;
        }
        paymentOption.setApplyBankOffer(OfferPromoUtils.applyBankOffer());
        ArrayList<ApplyPromoRequest.PaymentOption> arrayList = new ArrayList<>();
        arrayList.add(paymentOption);
        this.isApiCallInProgress = true;
        NativeSDKRepository.INSTANCE.getInstance().applyOffer(true, arrayList, MerchantBL.getMerchantInstance().getAppInvokePromoCode(), null, new NativeSDKRepository.Callback<ApplyOfferResponse>() { // from class: net.one97.paytm.nativesdk.common.helpers.BankOfferHelper.callOfferApi.2
            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onErrorResponse(VolleyError error, ApplyOfferResponse errorInfo) {
                this.offerCallback.onError();
                DirectPaymentBL.getInstance().setPromoCodeBankOfferAI("");
                this.isApiCallInProgress = false;
            }

            @Override // net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository.Callback
            public void onResponse(ApplyOfferResponse response) {
                List<OfferDetail> offerDetails;
                OfferDetail offerDetail;
                List<Item> items;
                Item item;
                List<UnifiedOffer> paymentDetails;
                Body body;
                List<UnifiedOffer> paymentDetails2;
                DirectPaymentBL.getInstance().setPromoCodeBankOfferAI("");
                UnifiedOffer unifiedOffer = (response == null || (body = response.getBody()) == null || (paymentDetails2 = body.getPaymentDetails()) == null) ? null : (UnifiedOffer) CollectionsKt.firstOrNull((List) paymentDetails2);
                if (Intrinsics.areEqual(paymentOption.getPayMethod(), "EMI")) {
                    if (unifiedOffer != null) {
                        ApplyPromoRequest.PaymentOption paymentOption2 = paymentOption;
                        BankOfferHelper bankOfferHelper = this;
                        Body body2 = response.getBody();
                        String unifiedOffersToken = body2 != null ? body2.getUnifiedOffersToken() : null;
                        Body body3 = response.getBody();
                        paymentDetails = body3 != null ? body3.getPaymentDetails() : null;
                        Intrinsics.checkNotNull(paymentDetails);
                        UnifiedOfferBody unifiedOfferBody = new UnifiedOfferBody(unifiedOffersToken, paymentDetails);
                        ApiSession.getInstance().setUnifiedOffer(paymentOption2, unifiedOfferBody);
                        bankOfferHelper.sendSuccessCallback(paymentOption2, unifiedOfferBody);
                        bankOfferHelper.isApiCallInProgress = false;
                        return;
                    }
                } else if (unifiedOffer != null && (offerDetails = unifiedOffer.getOfferDetails()) != null && (offerDetail = (OfferDetail) CollectionsKt.firstOrNull((List) offerDetails)) != null && (items = offerDetail.getItems()) != null && (item = (Item) CollectionsKt.firstOrNull((List) items)) != null) {
                    BankOfferHelper bankOfferHelper2 = this;
                    ApplyPromoRequest.PaymentOption paymentOption3 = paymentOption;
                    ItemOfferDetails itemOfferDetails = item.getItemOfferDetails();
                    item.setBankOfferDetails(itemOfferDetails != null ? itemOfferDetails.getBankOfferDetail() : null);
                    Body body4 = response.getBody();
                    String unifiedOffersToken2 = body4 != null ? body4.getUnifiedOffersToken() : null;
                    Body body5 = response.getBody();
                    paymentDetails = body5 != null ? body5.getPaymentDetails() : null;
                    Intrinsics.checkNotNull(paymentDetails);
                    bankOfferHelper2.sendSuccessCallback(paymentOption3, new UnifiedOfferBody(unifiedOffersToken2, paymentDetails));
                    bankOfferHelper2.isApiCallInProgress = false;
                    return;
                }
                this.isApiCallInProgress = false;
                this.offerCallback.onError();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void callOfferApi$lambda$0(DialogInterface dialogInterface, int i10) {
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
    }

    private final Context getContext() {
        return this.listener.getContext();
    }

    private final ApplyPromoResponse.PaymentOffer getPaymentOffers(ApplyPromoRequest.PaymentOption paymentOption) {
        return ApiSession.getInstance().getPaymentOffer(paymentOption);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendSuccessCallback(ApplyPromoRequest.PaymentOption paymentOption, UnifiedOfferBody unifiedOfferBody) {
        ApplyPromoResponse.PaymentOffer paymentOfferUnifiedOfferToUIModelMapper = INSTANCE.unifiedOfferToUIModelMapper(this.listener.getContext(), unifiedOfferBody);
        if (paymentOfferUnifiedOfferToUIModelMapper != null) {
            setPaymentOfferData(paymentOption, paymentOfferUnifiedOfferToUIModelMapper);
            OfferPromoUtils.setPromoCodeFromApplyPromoResponse(paymentOfferUnifiedOfferToUIModelMapper.getPromoCode());
        }
        if (Intrinsics.areEqual(this.listener.getPayMethod(), "NET_BANKING")) {
            if (Intrinsics.areEqual(this.bankCode, paymentOption.getBankCode())) {
                this.offerCallback.onSuccessPaymentOffer(paymentOfferUnifiedOfferToUIModelMapper);
            }
        } else if (Intrinsics.areEqual(this.listener.getPayMethod(), "EMI")) {
            this.offerCallback.onSuccess(unifiedOfferBody);
        } else {
            this.offerCallback.onSuccessPaymentOffer(paymentOfferUnifiedOfferToUIModelMapper);
        }
    }

    private final void setPaymentOfferData(ApplyPromoRequest.PaymentOption paymentOption, ApplyPromoResponse.PaymentOffer offer) {
        ApiSession.getInstance().setPaymentOffer(paymentOption, offer);
    }

    public final void fetchBankOffer() {
        ApplyPromoRequest.PaymentOption paymentOption = this.listener.getPaymentOption();
        if (paymentOption == null || showIfAvailableOffer(paymentOption)) {
            return;
        }
        callOfferApi(paymentOption);
    }

    public final boolean isOfferValid(ApplyPromoResponse.PaymentOffer offer) {
        return offer != null && offer.getStatus() == 1 && OfferPromoUtils.isOfferValid(offer);
    }

    /* JADX INFO: renamed from: isShowOfferAvailable, reason: from getter */
    public final boolean getIsShowOfferAvailable() {
        return this.isShowOfferAvailable;
    }

    public final boolean showIfAvailableOffer(ApplyPromoRequest.PaymentOption paymentOption) {
        ApplyPromoResponse.PaymentOffer paymentOffers;
        this.isShowOfferAvailable = false;
        if (paymentOption == null || (paymentOffers = getPaymentOffers(paymentOption)) == null) {
            return false;
        }
        if (Intrinsics.areEqual(this.listener.getPayMethod(), "NET_BANKING")) {
            this.bankCode = paymentOption.getBankCode();
        }
        this.isShowOfferAvailable = true;
        if (isOfferValid(paymentOffers)) {
            this.offerCallback.onSuccessPaymentOffer(paymentOffers);
        } else {
            this.offerCallback.onError();
        }
        return true;
    }

    public BankOfferHelper(ChargesAndOfferDetailView.ChargesAndOfferDataListener chargesAndOfferDataListener, OfferHelper.OnOfferCallback offerCallback) {
        Intrinsics.checkNotNullParameter(chargesAndOfferDataListener, gVZkz.ZQh);
        Intrinsics.checkNotNullParameter(offerCallback, "offerCallback");
        this.listener = chargesAndOfferDataListener;
        this.offerCallback = offerCallback;
    }
}
