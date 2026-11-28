package net.one97.paytm.nativesdk.emi.mapper;

import android.content.Context;
import com.paytm.network.utils.CJRNetworkConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.ApiSession;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.Utils.OfferPromoUtils;
import net.one97.paytm.nativesdk.common.helpers.AppliedOfferHelper;
import net.one97.paytm.nativesdk.common.helpers.ItemWiseDiscountHelper;
import net.one97.paytm.nativesdk.common.model.Body;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.applyOffer.UnifiedOfferBody;
import net.one97.paytm.nativesdk.common.model.simplifiedUnified.SimplifiedUnifiedOffers;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.BankOfferDetail;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.EmiOfferDetails;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.Gratification;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.ItemOfferDetails;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.Tenure;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.TenureDetail;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.UnifiedOffer;
import net.one97.paytm.nativesdk.common.model.unifiedOffers.unifiedGratificationDetails.UnifiedGratifications;
import net.one97.paytm.nativesdk.emi.EmiDetailsModel;
import net.one97.paytm.nativesdk.emiSubvention.models.EmiItemWiseDetailsModel;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rJ&\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0011J \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\nJ(\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J,\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0002J2\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u00142\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0002J\u0012\u0010\u0018\u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\rH\u0002J0\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u001c0\u001bj\b\u0012\u0004\u0012\u00020\u001c`\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00052\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!J\b\u0010\"\u001a\u00020#H\u0002¨\u0006$"}, d2 = {"Lnet/one97/paytm/nativesdk/emi/mapper/Mapper;", "", "<init>", "()V", "mapDiscovery", "", "Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;", "unifiedOffersBody", "Lnet/one97/paytm/nativesdk/common/model/applyOffer/UnifiedOfferBody;", "fromDiscovery", "", "emiBankFilter", "emiBankCode", "", "emiType", "mapOrFlow", "orFlowCashBackOffer", "", Item.CTA_URL_TYPE_MAP, "getUnifiedOfferFromList", "Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/UnifiedOffer;", "unifiedOffers", "map2", "unifiedOffer", "getSubventionTypeKeyForUi", "subventionTypeFromApi", "getItemDetailsList", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/emiSubvention/models/EmiItemWiseDetailsModel;", "Lkotlin/collections/ArrayList;", "itemList", "Lnet/one97/paytm/nativesdk/common/model/unifiedOffers/Item;", "context", "Landroid/content/Context;", "createProductIdMap", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Mapper {
    public static final int $stable = 0;
    public static final Mapper INSTANCE = new Mapper();

    private Mapper() {
    }

    private final void createProductIdMap() {
        CJPayMethodResponse cjPayMethodResponse;
        Body body;
        SimplifiedUnifiedOffers simplifiedUnifiedOffers;
        ArrayList<SimplifiedUnifiedOffers.Item> items;
        if (!ApiSession.getInstance().getProductMap().isEmpty() || (cjPayMethodResponse = DirectPaymentBL.getInstance().getCjPayMethodResponse()) == null || (body = cjPayMethodResponse.getBody()) == null || (simplifiedUnifiedOffers = body.getSimplifiedUnifiedOffers()) == null || (items = simplifiedUnifiedOffers.getItems()) == null) {
            return;
        }
        for (SimplifiedUnifiedOffers.Item item : items) {
            if (ExtensionsKt.isNotNullNotBlank(item.getId()) && ExtensionsKt.isNotNullNotBlank(item.getProductId())) {
                Map<String, String> productMap = ApiSession.getInstance().getProductMap();
                Intrinsics.checkNotNullExpressionValue(productMap, "getProductMap(...)");
                String id2 = item.getId();
                Intrinsics.checkNotNull(id2);
                String productId = item.getProductId();
                Intrinsics.checkNotNull(productId);
                productMap.put(id2, productId);
            }
        }
    }

    public static /* synthetic */ ArrayList getItemDetailsList$default(Mapper mapper, List list, Context context, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            context = PaytmSDK.getAppContext();
        }
        return mapper.getItemDetailsList(list, context);
    }

    private final String getSubventionTypeKeyForUi(String subventionTypeFromApi) {
        if (ExtensionsKt.equalsIgnoringCase(SDKConstants.KEY_NO_COST, subventionTypeFromApi) || ExtensionsKt.equalsIgnoringCase("ZERO_COST", subventionTypeFromApi)) {
            return SDKConstants.KEY_NO_COST;
        }
        return ExtensionsKt.equalsIgnoringCase("LOW_COST", subventionTypeFromApi) ? "LOW_COST" : "";
    }

    private final UnifiedOffer getUnifiedOfferFromList(List<UnifiedOffer> unifiedOffers, boolean emiBankFilter, String emiBankCode) {
        Object obj = null;
        if (!emiBankFilter) {
            if (unifiedOffers != null) {
                return (UnifiedOffer) CollectionsKt.firstOrNull((List) unifiedOffers);
            }
            return null;
        }
        if (unifiedOffers == null) {
            return null;
        }
        boolean z10 = false;
        Object obj2 = null;
        for (Object obj3 : unifiedOffers) {
            if (Intrinsics.areEqual(((UnifiedOffer) obj3).getIssuingBank(), emiBankCode)) {
                if (z10) {
                    return (UnifiedOffer) obj;
                }
                z10 = true;
                obj2 = obj3;
            }
        }
        if (z10) {
            obj = obj2;
        }
        return (UnifiedOffer) obj;
    }

    public static /* synthetic */ List map$default(Mapper mapper, UnifiedOfferBody unifiedOfferBody, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return mapper.map(unifiedOfferBody, z10);
    }

    private final List<EmiDetailsModel> map2(UnifiedOffer unifiedOffer, boolean fromDiscovery, UnifiedOfferBody unifiedOffersBody, double orFlowCashBackOffer) {
        List<TenureDetail> tenureDetails;
        List<UnifiedGratifications.UnifiedGratificationBankOfferDetail> bankOfferDetails;
        List<UnifiedGratifications.UnifiedGratificationEmiOfferDetail> emiOfferDetails;
        Double roi;
        Integer value;
        ArrayList arrayList = new ArrayList();
        if (unifiedOffer != null && (tenureDetails = unifiedOffer.getTenureDetails()) != null) {
            Iterator it2 = tenureDetails.iterator();
            while (it2.hasNext()) {
                TenureDetail tenureDetail = (TenureDetail) it2.next();
                String planId = tenureDetail.getPlanId();
                if (planId == null) {
                    planId = "";
                }
                String str = planId;
                Tenure tenure = tenureDetail.getTenure();
                int iIntValue = (tenure == null || (value = tenure.getValue()) == null) ? 0 : value.intValue();
                Tenure tenure2 = tenureDetail.getTenure();
                double dDoubleValue = (tenure2 == null || (roi = tenure2.getRoi()) == null) ? 0.0d : roi.doubleValue();
                Double totalEmiAmount = tenureDetail.getTotalEmiAmount();
                double dDoubleValue2 = totalEmiAmount != null ? totalEmiAmount.doubleValue() : 0.0d;
                Double totalPayableAmount = tenureDetail.getTotalPayableAmount();
                double dDoubleValue3 = totalPayableAmount != null ? totalPayableAmount.doubleValue() : 0.0d;
                Double payableAmount = tenureDetail.getPayableAmount();
                double dDoubleValue4 = payableAmount != null ? payableAmount.doubleValue() : 0.0d;
                Double effectiveAmount = tenureDetail.getEffectiveAmount();
                double dDoubleValue5 = (effectiveAmount != null ? effectiveAmount.doubleValue() : 0.0d) - orFlowCashBackOffer;
                Double loanAmount = tenureDetail.getLoanAmount();
                double dDoubleValue6 = loanAmount != null ? loanAmount.doubleValue() : 0.0d;
                Double originalAmount = tenureDetail.getOriginalAmount();
                double dDoubleValue7 = originalAmount != null ? originalAmount.doubleValue() : 0.0d;
                String processingFee = tenureDetail.getProcessingFee();
                if (processingFee == null) {
                    processingFee = CJRNetworkConstants.LOCATION_DEFAULT_VALUE;
                }
                String str2 = processingFee;
                Double apr = tenureDetail.getApr();
                double dDoubleValue8 = apr != null ? apr.doubleValue() : 0.0d;
                Iterator it3 = it2;
                boolean zEquals = StringsKt.equals(SDKConstants.SUBVENTION, tenureDetail.getUnifiedEmiType(), true);
                String subventionTypeKeyForUi = INSTANCE.getSubventionTypeKeyForUi(tenureDetail.getSubventionType());
                Double totalEmiInterest = tenureDetail.getTotalEmiInterest();
                double dDoubleValue9 = totalEmiInterest != null ? totalEmiInterest.doubleValue() : 0.0d;
                boolean z10 = !fromDiscovery;
                boolean zIsNotNullNotEmpty = ExtensionsKt.isNotNullNotEmpty(OfferPromoUtils.getItemsListFromFpo());
                Boolean showKFSLink = unifiedOffer.getShowKFSLink();
                boolean zBooleanValue = showKFSLink != null ? showKFSLink.booleanValue() : false;
                Boolean showLendingConsent = unifiedOffer.getShowLendingConsent();
                EmiDetailsModel emiDetailsModel = new EmiDetailsModel(str, iIntValue, dDoubleValue, dDoubleValue9, dDoubleValue2, dDoubleValue3, dDoubleValue4, dDoubleValue6, dDoubleValue7, str2, dDoubleValue8, null, Double.valueOf(dDoubleValue5), zEquals, subventionTypeKeyForUi, 0.0d, 0.0d, 0.0d, 0.0d, tenureDetail, 0.0d, 0.0d, false, false, false, z10, null, zIsNotNullNotEmpty, unifiedOffersBody, zBooleanValue, showLendingConsent != null ? showLendingConsent.booleanValue() : false, null, -2047375360, null);
                UnifiedGratifications unifiedGratifications = tenureDetail.getUnifiedGratifications();
                if (unifiedGratifications != null && (emiOfferDetails = unifiedGratifications.getEmiOfferDetails()) != null) {
                    for (UnifiedGratifications.UnifiedGratificationEmiOfferDetail unifiedGratificationEmiOfferDetail : emiOfferDetails) {
                        if (StringsKt.equals("discount", unifiedGratificationEmiOfferDetail.getOfferType(), true)) {
                            double emiGratificationDiscountAmount = emiDetailsModel.getEmiGratificationDiscountAmount();
                            Double value2 = unifiedGratificationEmiOfferDetail.getValue();
                            emiDetailsModel.setEmiGratificationDiscountAmount(emiGratificationDiscountAmount + (value2 != null ? value2.doubleValue() : 0.0d));
                        } else if (StringsKt.equals("cashback", unifiedGratificationEmiOfferDetail.getOfferType(), true)) {
                            double emiGratificationCashbackAmount = emiDetailsModel.getEmiGratificationCashbackAmount();
                            Double value3 = unifiedGratificationEmiOfferDetail.getValue();
                            emiDetailsModel.setEmiGratificationCashbackAmount(emiGratificationCashbackAmount + (value3 != null ? value3.doubleValue() : 0.0d));
                        }
                    }
                }
                UnifiedGratifications unifiedGratifications2 = tenureDetail.getUnifiedGratifications();
                if (unifiedGratifications2 != null && (bankOfferDetails = unifiedGratifications2.getBankOfferDetails()) != null) {
                    for (UnifiedGratifications.UnifiedGratificationBankOfferDetail unifiedGratificationBankOfferDetail : bankOfferDetails) {
                        if (StringsKt.equals("discount", unifiedGratificationBankOfferDetail.getOfferType(), true)) {
                            double bankOfferGratificationDiscountAmount = emiDetailsModel.getBankOfferGratificationDiscountAmount();
                            Double value4 = unifiedGratificationBankOfferDetail.getValue();
                            emiDetailsModel.setBankOfferGratificationDiscountAmount(bankOfferGratificationDiscountAmount + (value4 != null ? value4.doubleValue() : 0.0d));
                        } else if (StringsKt.equals("cashback", unifiedGratificationBankOfferDetail.getOfferType(), true)) {
                            double bankOfferGratificationCashbackAmount = emiDetailsModel.getBankOfferGratificationCashbackAmount();
                            Double value5 = unifiedGratificationBankOfferDetail.getValue();
                            emiDetailsModel.setBankOfferGratificationCashbackAmount(bankOfferGratificationCashbackAmount + (value5 != null ? value5.doubleValue() : 0.0d));
                        }
                    }
                }
                emiDetailsModel.setVoucherOffers(AppliedOfferHelper.INSTANCE.extractVoucherOffers(tenureDetail.getItems()));
                if (ExtensionsKt.isNotNullNotEmpty(tenureDetail.getItems())) {
                    Mapper mapper = INSTANCE;
                    List<net.one97.paytm.nativesdk.common.model.unifiedOffers.Item> items = tenureDetail.getItems();
                    Intrinsics.checkNotNull(items);
                    ArrayList itemDetailsList$default = getItemDetailsList$default(mapper, items, null, 2, null);
                    if (!itemDetailsList$default.isEmpty()) {
                        emiDetailsModel.setItemWiseDetails(new ArrayList<>(itemDetailsList$default));
                    }
                }
                arrayList.add(emiDetailsModel);
                it2 = it3;
            }
        }
        return arrayList;
    }

    public static /* synthetic */ List map2$default(Mapper mapper, UnifiedOffer unifiedOffer, boolean z10, UnifiedOfferBody unifiedOfferBody, double d10, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            d10 = 0.0d;
        }
        return mapper.map2(unifiedOffer, z10, unifiedOfferBody, d10);
    }

    public static /* synthetic */ List mapDiscovery$default(Mapper mapper, UnifiedOfferBody unifiedOfferBody, boolean z10, boolean z11, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return mapper.mapDiscovery(unifiedOfferBody, z10, z11, str, str2);
    }

    public final ArrayList<EmiItemWiseDetailsModel> getItemDetailsList(List<net.one97.paytm.nativesdk.common.model.unifiedOffers.Item> itemList, Context context) {
        List<BankOfferDetail> bankOfferDetail;
        double dDoubleValue;
        double dDoubleValue2;
        Iterator it2;
        SDKConstants.EmiSubventionType emiSubventionType;
        double d10;
        double dDoubleValue3;
        SDKConstants.EmiSubventionType emiSubventionType2;
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        createProductIdMap();
        ArrayList<EmiItemWiseDetailsModel> arrayList = new ArrayList<>();
        Iterator it3 = itemList.iterator();
        int i10 = 0;
        while (it3.hasNext()) {
            net.one97.paytm.nativesdk.common.model.unifiedOffers.Item item = (net.one97.paytm.nativesdk.common.model.unifiedOffers.Item) it3.next();
            i10++;
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            SDKConstants.EmiType emiType = SDKConstants.EmiType.STANDARD;
            if (item.getBankOfferDetails() != null) {
                bankOfferDetail = item.getBankOfferDetails();
            } else {
                ItemOfferDetails itemOfferDetails = item.getItemOfferDetails();
                bankOfferDetail = (itemOfferDetails != null ? itemOfferDetails.getBankOfferDetail() : null) != null ? item.getItemOfferDetails().getBankOfferDetail() : null;
            }
            if (bankOfferDetail != null) {
                dDoubleValue = 0.0d;
                dDoubleValue2 = 0.0d;
                for (BankOfferDetail bankOfferDetail2 : bankOfferDetail) {
                    List<Gratification> gratifications = bankOfferDetail2.getGratifications();
                    if (gratifications != null) {
                        for (Gratification gratification : gratifications) {
                            if (StringsKt.equals("discount", gratification.getType(), true)) {
                                Double value = gratification.getValue();
                                dDoubleValue += value != null ? value.doubleValue() : 0.0d;
                            } else if (StringsKt.equals("cashback", gratification.getType(), true)) {
                                Double value2 = gratification.getValue();
                                dDoubleValue2 += value2 != null ? value2.doubleValue() : 0.0d;
                            }
                        }
                    }
                    if (ExtensionsKt.isNotNullNotBlank(bankOfferDetail2.getOfferId())) {
                        String offerId = bankOfferDetail2.getOfferId();
                        Intrinsics.checkNotNull(offerId);
                        arrayList2.add(offerId);
                    }
                }
            } else {
                dDoubleValue = 0.0d;
                dDoubleValue2 = 0.0d;
            }
            ItemOfferDetails itemOfferDetails2 = item.getItemOfferDetails();
            if (itemOfferDetails2 != null) {
                List<EmiOfferDetails> emiOfferDetails = itemOfferDetails2.getEmiOfferDetails();
                if (emiOfferDetails != null) {
                    emiSubventionType2 = null;
                    double dDoubleValue4 = 0.0d;
                    dDoubleValue3 = 0.0d;
                    for (EmiOfferDetails emiOfferDetails2 : emiOfferDetails) {
                        if (StringsKt.equals(SDKConstants.SUBVENTION, emiOfferDetails2.getEmiType(), true)) {
                            emiType = SDKConstants.EmiType.SUBVENTION;
                        }
                        if (StringsKt.equals("LOW_COST", emiOfferDetails2.getSubventionType(), true)) {
                            emiSubventionType2 = SDKConstants.EmiSubventionType.LOW_COST;
                        } else if (StringsKt.equals("ZERO_COST", emiOfferDetails2.getSubventionType(), true)) {
                            emiSubventionType2 = SDKConstants.EmiSubventionType.ZERO_COST;
                        }
                        List<Gratification> gratifications2 = emiOfferDetails2.getGratifications();
                        if (gratifications2 != null) {
                            for (Gratification gratification2 : gratifications2) {
                                Iterator it4 = it3;
                                if (StringsKt.equals("discount", gratification2.getType(), true)) {
                                    Double value3 = gratification2.getValue();
                                    dDoubleValue4 += value3 != null ? value3.doubleValue() : 0.0d;
                                } else if (StringsKt.equals("cashback", gratification2.getType(), true)) {
                                    Double value4 = gratification2.getValue();
                                    dDoubleValue3 += value4 != null ? value4.doubleValue() : 0.0d;
                                }
                                it3 = it4;
                            }
                        }
                        Iterator it5 = it3;
                        if (ExtensionsKt.isNotNullNotBlank(emiOfferDetails2.getOfferId())) {
                            String offerId2 = emiOfferDetails2.getOfferId();
                            Intrinsics.checkNotNull(offerId2);
                            arrayList3.add(offerId2);
                        }
                        it3 = it5;
                    }
                    d10 = dDoubleValue4;
                } else {
                    emiSubventionType2 = null;
                    d10 = 0.0d;
                    dDoubleValue3 = 0.0d;
                }
                it2 = it3;
                emiSubventionType = emiSubventionType2;
            } else {
                it2 = it3;
                emiSubventionType = null;
                d10 = 0.0d;
                dDoubleValue3 = 0.0d;
            }
            SDKConstants.EmiType emiType2 = emiType;
            String id2 = item.getId();
            String str = id2 != null ? ApiSession.getInstance().getProductMap().get(id2) : null;
            Context appContext = context == null ? PaytmSDK.getAppContext() : context;
            String strBuildItemTitle = appContext != null ? ItemWiseDiscountHelper.INSTANCE.buildItemTitle(appContext, i10, item.getId(), str) : null;
            if (strBuildItemTitle == null) {
                strBuildItemTitle = "";
            }
            arrayList.add(new EmiItemWiseDetailsModel(strBuildItemTitle, ExtensionsKt.priceWithDecimal(item.getOriginalAmount()), ExtensionsKt.priceWithDecimal(item.getPayableAmount()), emiType2, emiSubventionType, Double.valueOf(dDoubleValue), Double.valueOf(dDoubleValue2), Double.valueOf(d10), Double.valueOf(dDoubleValue3), arrayList3, arrayList2, ExtensionsKt.priceWithDecimal(item.getEffectiveAmount())));
            it3 = it2;
        }
        return arrayList;
    }

    public final List<EmiDetailsModel> map(UnifiedOfferBody unifiedOffersBody, boolean fromDiscovery) {
        return map(unifiedOffersBody, fromDiscovery, 0.0d);
    }

    public final List<EmiDetailsModel> mapDiscovery(UnifiedOfferBody unifiedOffersBody, boolean fromDiscovery, boolean emiBankFilter, String emiBankCode, String emiType) {
        UnifiedOffer next;
        Intrinsics.checkNotNullParameter(unifiedOffersBody, "unifiedOffersBody");
        ArrayList arrayList = new ArrayList();
        if (unifiedOffersBody.getUnifiedOffer() != null) {
            if (emiBankFilter) {
                Iterator<UnifiedOffer> it2 = unifiedOffersBody.getUnifiedOffer().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    if (Intrinsics.areEqual(next.getIssuingBank(), emiBankCode) && Intrinsics.areEqual(next.getPayMethod(), emiType)) {
                        break;
                    }
                }
            } else {
                next = (UnifiedOffer) CollectionsKt.firstOrNull((List) unifiedOffersBody.getUnifiedOffer());
            }
            UnifiedOffer unifiedOffer = next;
            if (unifiedOffer != null) {
                arrayList.addAll(map2$default(this, unifiedOffer, fromDiscovery, new UnifiedOfferBody(unifiedOffersBody.getUnifiedOffersToken(), CollectionsKt.listOf(unifiedOffer)), 0.0d, 8, null));
            }
        }
        return arrayList;
    }

    public final List<EmiDetailsModel> mapOrFlow(UnifiedOfferBody unifiedOffersBody, boolean fromDiscovery, double orFlowCashBackOffer) {
        return map(unifiedOffersBody, fromDiscovery, orFlowCashBackOffer);
    }

    private final List<EmiDetailsModel> map(UnifiedOfferBody unifiedOffersBody, boolean fromDiscovery, double orFlowCashBackOffer) {
        List<UnifiedOffer> unifiedOffer;
        UnifiedOffer unifiedOffer2;
        ArrayList arrayList = new ArrayList();
        if (unifiedOffersBody != null && (unifiedOffer = unifiedOffersBody.getUnifiedOffer()) != null && (unifiedOffer2 = (UnifiedOffer) CollectionsKt.firstOrNull((List) unifiedOffer)) != null) {
            arrayList.addAll(INSTANCE.map2(unifiedOffer2, fromDiscovery, unifiedOffersBody, orFlowCashBackOffer));
        }
        return arrayList;
    }
}
