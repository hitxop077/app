package net.one97.paytm.nativesdk.payment;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.Utils.LastUsedPaymode;
import net.one97.paytm.nativesdk.Utils.LastUsedPaymodeHelper;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.model.Body;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.CardDetails;
import net.one97.paytm.nativesdk.common.model.GroupPayOptionsPriorities;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.paytm.nativesdk.instruments.upipush.model.SourceMeta;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.instruments.upipush.upiUtility.LastUpiTxnHelper;
import net.one97.paytm.nativesdk.orflow.promo.utils.Constants;
import net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 ;2\u00020\u0001:\u0001;B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J^\u0010\u0010\u001a*\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0011j\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013`\u00152.\u0010\u0016\u001a*\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0011j\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013`\u0015J`\u0010\u0017\u001a*\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0011j\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013`\u00152.\u0010\u0018\u001a*\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0011j\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013`\u0015H\u0002J\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002J`\u0010\u001b\u001a*\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0011j\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013`\u00152.\u0010\u0018\u001a*\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0011j\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013`\u0015H\u0002J\u001a\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002J\u0012\u0010\u001f\u001a\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010!H\u0002J`\u0010\"\u001a*\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0011j\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013`\u00152.\u0010\u0018\u001a*\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0011j\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013`\u0015H\u0002Jh\u0010#\u001a*\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0011j\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013`\u00152.\u0010\u0018\u001a*\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0011j\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013`\u00152\u0006\u0010$\u001a\u00020\u001eH\u0002J\u0010\u0010%\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\u0014H\u0002J\\\u0010'\u001a&\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130)0(2.\u0010\u0018\u001a*\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0011j\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013`\u0015H\u0002J\u0010\u0010*\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020\u0014H\u0002JN\u0010,\u001a\u00020-2.\u0010.\u001a*\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0011j\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013`\u00152\u0006\u0010/\u001a\u00020\u00122\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002Jh\u00100\u001a\u00020-2.\u00101\u001a*\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0011j\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013`\u00152.\u0010.\u001a*\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0011j\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013`\u0015H\u0002J\u0010\u00102\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020\u0014H\u0002J\u0010\u00103\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020\u0014H\u0002J`\u00104\u001a*\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0011j\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013`\u00152.\u0010\u0018\u001a*\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0011j\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013`\u0015H\u0002J\u0010\u00105\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020\u0014H\u0002J\u0018\u00106\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020\u00142\b\u00107\u001a\u0004\u0018\u00010\fJ\u0018\u00108\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020\u00142\u0006\u00109\u001a\u00020\fH\u0002J\u0018\u0010:\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020\u00142\u0006\u00109\u001a\u00020\fH\u0002R#\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\u000b\u001a\u0004\u0018\u00010\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000e¨\u0006<"}, d2 = {"Lnet/one97/paytm/nativesdk/payment/PaymentOptionOrderingManager;", "", "<init>", "()V", "merchantBL", "Lnet/one97/paytm/nativesdk/MerchantBL;", "kotlin.jvm.PlatformType", "getMerchantBL", "()Lnet/one97/paytm/nativesdk/MerchantBL;", "merchantBL$delegate", "Lkotlin/Lazy;", "cachedLastUsedPaymode", "Lnet/one97/paytm/nativesdk/Utils/LastUsedPaymode;", "getCachedLastUsedPaymode", "()Lnet/one97/paytm/nativesdk/Utils/LastUsedPaymode;", "cachedLastUsedPaymode$delegate", "applyBossPreferenceOrdering", "Ljava/util/LinkedHashMap;", "", "", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView;", "Lkotlin/collections/LinkedHashMap;", "linkedHashMap", "preprocessCategories", SFMiYa.EXTRA_CATERGORY, "reorderDisabledUpiInstrumentsAboveOnboarding", "instruments", "applyOrderingBasedOnPreferences", "getBossPreferences", "Lkotlin/Triple;", "", "isPaytmFeaturedFirstBlock", "fpoResponse", "Lnet/one97/paytm/nativesdk/common/model/CJPayMethodResponse;", "reorderWithLastUsedOnTop", "reorderWithDefaultLastUsed", "ppiOnTop", "isDisabled", "instrumentView", "extractLastUsedInstruments", "Lkotlin/Pair;", "", "isGlobalLastUsedUpi", "instrument", "addCategoryIfNotEmpty", "", "result", "category", "addRemainingCategories", "originalCategories", "isPostpaid", "isPostpaidUpiCreditline", "maybeMoveCoBrandedInstrumentsToPaytmFeatured", "isLastUsed", "isInstrumentLastUsedFromPrefs", "lastUsedPaymode", "checkUpiLastUsed", "lastUsed", "checkSavedCardLastUsed", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaymentOptionOrderingManager {
    private static final String TAG = "PGPaymentOptionOrderingManager";
    public static final int $stable = 8;

    /* JADX INFO: renamed from: merchantBL$delegate, reason: from kotlin metadata */
    private final Lazy merchantBL = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.nativesdk.payment.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MerchantBL.getMerchantInstance();
        }
    });

    /* JADX INFO: renamed from: cachedLastUsedPaymode$delegate, reason: from kotlin metadata */
    private final Lazy cachedLastUsedPaymode = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.nativesdk.payment.AAnYcst
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PaymentOptionOrderingManager.cachedLastUsedPaymode_delegate$lambda$2(this.njNibPNp);
        }
    });

    /* JADX WARN: Multi-variable type inference failed */
    private final void addCategoryIfNotEmpty(LinkedHashMap<String, List<PaymentInstrumentView>> result, String category, List<? extends PaymentInstrumentView> instruments) {
        if (instruments.isEmpty()) {
            return;
        }
        result.put(category, instruments);
    }

    private final void addRemainingCategories(LinkedHashMap<String, List<PaymentInstrumentView>> originalCategories, LinkedHashMap<String, List<PaymentInstrumentView>> result) {
        Set of2 = SetsKt.setOf((Object[]) new String[]{Constants.KEY_PAYTM_FEATURED, "Saved Cards", Constants.KEY_UPI_LINKED_BANK_ACCOUNTS});
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, List<PaymentInstrumentView>> entry : originalCategories.entrySet()) {
            if (!of2.contains(entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            addCategoryIfNotEmpty(result, (String) entry2.getKey(), (List) entry2.getValue());
        }
    }

    private final LinkedHashMap<String, List<PaymentInstrumentView>> applyOrderingBasedOnPreferences(LinkedHashMap<String, List<PaymentInstrumentView>> categories) {
        Triple<Boolean, Boolean, Boolean> bossPreferences = getBossPreferences();
        boolean zBooleanValue = bossPreferences.component1().booleanValue();
        boolean zBooleanValue2 = bossPreferences.component2().booleanValue();
        boolean zBooleanValue3 = bossPreferences.component3().booleanValue();
        LogUtility.d(TAG, "BOSS Preferences - DISABLE_LAST_USED: " + zBooleanValue + ", LAST_USED_ALWAYS_ON_TOP: " + zBooleanValue2 + ", PPI_ON_TOP: " + zBooleanValue3);
        if (zBooleanValue) {
            LogUtility.d(TAG, "Last Used disabled");
            return categories;
        }
        if (zBooleanValue2) {
            LogUtility.d(TAG, "Last Used always on top");
            return reorderWithLastUsedOnTop(categories);
        }
        LogUtility.d(TAG, "Default Last Used behavior");
        return reorderWithDefaultLastUsed(categories, zBooleanValue3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LastUsedPaymode cachedLastUsedPaymode_delegate$lambda$2(PaymentOptionOrderingManager paymentOptionOrderingManager) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            String mid = paymentOptionOrderingManager.getMerchantBL().getMid();
            Intrinsics.checkNotNull(mid);
            objM429constructorimpl = Result.m429constructorimpl(!StringsKt.isBlank(mid) ? LastUsedPaymodeHelper.INSTANCE.getLastUsedPaymodeForMerchant(mid) : null);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        return (LastUsedPaymode) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
    }

    private final boolean checkSavedCardLastUsed(PaymentInstrumentView instrument, LastUsedPaymode lastUsed) {
        String cardType;
        PaymentInstrumentView.SavedCardView savedCardView = instrument instanceof PaymentInstrumentView.SavedCardView ? (PaymentInstrumentView.SavedCardView) instrument : null;
        if (savedCardView != null) {
            CardDetails cardDetails = savedCardView.getSavedInstrument().getCardDetails();
            if (Intrinsics.areEqual(lastUsed.getPaymode(), BaseViewModel.PaymentType.CARD)) {
                if (Intrinsics.areEqual(lastUsed.getAccountNumber(), cardDetails != null ? cardDetails.getLastFourDigit() : null)) {
                    if (Intrinsics.areEqual(lastUsed.getAccountType(), (cardDetails == null || (cardType = cardDetails.getCardType()) == null || !StringsKt.contains$default((CharSequence) cardType, (CharSequence) "CREDIT_CARD", false, 2, (Object) null)) ? "DC" : "CC")) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private final boolean checkUpiLastUsed(PaymentInstrumentView instrument, LastUsedPaymode lastUsed) {
        PaymentInstrumentView.UPIPushView uPIPushView = instrument instanceof PaymentInstrumentView.UPIPushView ? (PaymentInstrumentView.UPIPushView) instrument : null;
        if (uPIPushView != null) {
            VpaBankAccountDetail vpaDetails = uPIPushView.getVpaDetails();
            if (Intrinsics.areEqual(lastUsed.getPaymode(), BaseViewModel.PaymentType.UPI_PUSH) && Intrinsics.areEqual(lastUsed.getAccountNumber(), vpaDetails.getMaskedAccountNumber()) && Intrinsics.areEqual(lastUsed.getIfsc(), vpaDetails.getIfsc()) && Intrinsics.areEqual(lastUsed.getAccountType(), vpaDetails.getAccountType())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:37:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:43:0x010b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0118 A[LOOP:5: B:44:0x0112->B:46:0x0118, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:62:0x00ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00e9 A[SYNTHETIC] */
    private final Pair<List<PaymentInstrumentView>, Map<String, List<PaymentInstrumentView>>> extractLastUsedInstruments(LinkedHashMap<String, List<PaymentInstrumentView>> categories) {
        List listEmptyList;
        ArrayList arrayList;
        ArrayList arrayList2;
        List list;
        List list2;
        List list3;
        Iterator it2;
        List<String> listListOf = CollectionsKt.listOf((Object[]) new String[]{Constants.KEY_PAYTM_FEATURED, "Saved Cards", Constants.KEY_UPI_LINKED_BANK_ACCOUNTS});
        ArrayList arrayList3 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : listListOf) {
            List<PaymentInstrumentView> listEmptyList2 = categories.get(str);
            if (listEmptyList2 == null) {
                listEmptyList2 = CollectionsKt.emptyList();
            }
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            for (Object obj : listEmptyList2) {
                if (isLastUsed((PaymentInstrumentView) obj)) {
                    arrayList4.add(obj);
                } else {
                    arrayList5.add(obj);
                }
            }
            Pair pair = new Pair(arrayList4, arrayList5);
            List list4 = (List) pair.component1();
            List list5 = (List) pair.component2();
            Iterator it3 = list4.iterator();
            while (it3.hasNext()) {
                ((PaymentInstrumentView) it3.next()).setLastUsed(true);
            }
            arrayList3.addAll(list4);
            linkedHashMap.put(str, list5);
        }
        if (arrayList3.isEmpty() || arrayList3.isEmpty()) {
            listEmptyList = (List) linkedHashMap.get(Constants.KEY_UPI_LINKED_BANK_ACCOUNTS);
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            arrayList = new ArrayList();
            arrayList2 = new ArrayList();
            for (Object obj2 : listEmptyList) {
                if (isGlobalLastUsedUpi((PaymentInstrumentView) obj2)) {
                    arrayList.add(obj2);
                } else {
                    arrayList2.add(obj2);
                }
            }
            Pair pair2 = new Pair(arrayList, arrayList2);
            list = (List) pair2.component1();
            list2 = (List) pair2.component2();
            list3 = list;
            if (!list3.isEmpty()) {
                it2 = list.iterator();
                while (it2.hasNext()) {
                    ((PaymentInstrumentView) it2.next()).setLastUsed(true);
                }
                arrayList3.addAll(list3);
                linkedHashMap.put(Constants.KEY_UPI_LINKED_BANK_ACCOUNTS, list2);
                LogUtility.d(TAG, "Found " + list.size() + " global UPI last used instruments and value is " + list);
            }
        } else {
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                if (!isPostpaid((PaymentInstrumentView) it4.next())) {
                }
            }
            listEmptyList = (List) linkedHashMap.get(Constants.KEY_UPI_LINKED_BANK_ACCOUNTS);
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            arrayList = new ArrayList();
            arrayList2 = new ArrayList();
            while (r0.hasNext()) {
                if (isGlobalLastUsedUpi((PaymentInstrumentView) obj2)) {
                    arrayList.add(obj2);
                } else {
                    arrayList2.add(obj2);
                }
            }
            Pair pair3 = new Pair(arrayList, arrayList2);
            list = (List) pair3.component1();
            list2 = (List) pair3.component2();
            list3 = list;
            if (!list3.isEmpty()) {
                it2 = list.iterator();
                while (it2.hasNext()) {
                    ((PaymentInstrumentView) it2.next()).setLastUsed(true);
                }
                arrayList3.addAll(list3);
                linkedHashMap.put(Constants.KEY_UPI_LINKED_BANK_ACCOUNTS, list2);
                LogUtility.d(TAG, "Found " + list.size() + " global UPI last used instruments and value is " + list);
            }
        }
        LogUtility.d(TAG, "Extracted " + arrayList3.size() + " last used instruments from " + categories.size() + " categories");
        return TuplesKt.to(arrayList3, linkedHashMap);
    }

    private final Triple<Boolean, Boolean, Boolean> getBossPreferences() {
        return new Triple<>(Boolean.valueOf(getMerchantBL().getBossPreference(SDKConstants.DISABLE_LAST_USED, false)), Boolean.valueOf(getMerchantBL().getBossPreference(SDKConstants.LAST_USED_ALWAYS_ON_TOP, false)), Boolean.valueOf(getMerchantBL().getBossPreference(SDKConstants.PPI_ON_TOP, false)));
    }

    private final LastUsedPaymode getCachedLastUsedPaymode() {
        return (LastUsedPaymode) this.cachedLastUsedPaymode.getValue();
    }

    private final MerchantBL getMerchantBL() {
        return (MerchantBL) this.merchantBL.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isDisabled(PaymentInstrumentView instrumentView) {
        return instrumentView instanceof PaymentInstrumentView.UPIPushView ? Intrinsics.areEqual(((PaymentInstrumentView.UPIPushView) instrumentView).getVpaDetails().getPaymentInstrumentStatus(), SDKConstants.UPI_DISABLED) : instrumentView.getIsDisabled();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    private final boolean isGlobalLastUsedUpi(PaymentInstrumentView instrument) {
        Object objM429constructorimpl;
        boolean z10;
        try {
            Result.Companion companion = Result.INSTANCE;
            if (instrument instanceof PaymentInstrumentView.UPIPushView) {
                LastUpiTxnHelper lastUpiTxnHelper = LastUpiTxnHelper.INSTANCE;
                if (lastUpiTxnHelper.checkIfLastUsedUpi(lastUpiTxnHelper.getLastUsedUpi(), ((PaymentInstrumentView.UPIPushView) instrument).getVpaDetails())) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            objM429constructorimpl = Result.m429constructorimpl(Boolean.valueOf(z10));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = bool;
        }
        return ((Boolean) objM429constructorimpl).booleanValue();
    }

    private final boolean isLastUsed(PaymentInstrumentView instrument) {
        return isInstrumentLastUsedFromPrefs(instrument, getCachedLastUsedPaymode());
    }

    private final boolean isPaytmFeaturedFirstBlock(CJPayMethodResponse fpoResponse) {
        Body body;
        GroupPayOptionsPriorities groupPayOptionsPriorities;
        Integer paytmFeatured;
        return (fpoResponse == null || (body = fpoResponse.getBody()) == null || (groupPayOptionsPriorities = body.getGroupPayOptionsPriorities()) == null || (paytmFeatured = groupPayOptionsPriorities.getPaytmFeatured()) == null || paytmFeatured.intValue() != 1) ? false : true;
    }

    private final boolean isPostpaid(PaymentInstrumentView instrument) {
        SourceMeta sourceMeta;
        return Intrinsics.areEqual(instrument.getPaymentMode(), "PAYTM_DIGITAL_CREDIT") || ((instrument instanceof PaymentInstrumentView.UPIPushView) && (sourceMeta = ((PaymentInstrumentView.UPIPushView) instrument).getVpaDetails().getSourceMeta()) != null && sourceMeta.isPostpaidUser());
    }

    private final boolean isPostpaidUpiCreditline(PaymentInstrumentView instrument) {
        if (!(instrument instanceof PaymentInstrumentView.UPIPushView)) {
            return false;
        }
        PaymentInstrumentView.UPIPushView uPIPushView = (PaymentInstrumentView.UPIPushView) instrument;
        SourceMeta sourceMeta = uPIPushView.getVpaDetails().getSourceMeta();
        return sourceMeta != null && sourceMeta.isPostpaidUser() && Intrinsics.areEqual(uPIPushView.getVpaDetails().isUpiCreditLine(), Boolean.TRUE);
    }

    private final LinkedHashMap<String, List<PaymentInstrumentView>> maybeMoveCoBrandedInstrumentsToPaytmFeatured(LinkedHashMap<String, List<PaymentInstrumentView>> categories) {
        Collection<List<PaymentInstrumentView>> collectionValues = categories.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Collection<List<PaymentInstrumentView>> collection = collectionValues;
        if (!collection.isEmpty()) {
            Iterator<T> it2 = collection.iterator();
            while (it2.hasNext()) {
                List list = (List) it2.next();
                Intrinsics.checkNotNull(list);
                List list2 = list;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it3 = list2.iterator();
                    while (it3.hasNext()) {
                        if (isPostpaid((PaymentInstrumentView) it3.next())) {
                            return categories;
                        }
                    }
                }
            }
        }
        return PaymentOptionOrderingRules.INSTANCE.movePreferredCoBrandedToPaytmFeatured(categories);
    }

    private final LinkedHashMap<String, List<PaymentInstrumentView>> preprocessCategories(LinkedHashMap<String, List<PaymentInstrumentView>> categories) {
        List<PaymentInstrumentView> listEmptyList = categories.get(Constants.KEY_UPI_LINKED_BANK_ACCOUNTS);
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        if (!listEmptyList.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listEmptyList) {
                if (isPostpaidUpiCreditline((PaymentInstrumentView) obj)) {
                    arrayList.add(obj);
                } else {
                    arrayList2.add(obj);
                }
            }
            Pair pair = new Pair(arrayList, arrayList2);
            List<PaymentInstrumentView> list = (List) pair.component1();
            List<PaymentInstrumentView> listReorderDisabledUpiInstrumentsAboveOnboarding = reorderDisabledUpiInstrumentsAboveOnboarding((List) pair.component2());
            if (!list.isEmpty() || !Intrinsics.areEqual(listReorderDisabledUpiInstrumentsAboveOnboarding, listEmptyList)) {
                LinkedHashMap<String, List<PaymentInstrumentView>> linkedHashMap = new LinkedHashMap<>();
                List<PaymentInstrumentView> listEmptyList2 = categories.get(Constants.KEY_PAYTM_FEATURED);
                if (listEmptyList2 == null) {
                    listEmptyList2 = CollectionsKt.emptyList();
                }
                for (Map.Entry<String, List<PaymentInstrumentView>> entry : categories.entrySet()) {
                    String key = entry.getKey();
                    List<PaymentInstrumentView> value = entry.getValue();
                    if (Intrinsics.areEqual(key, Constants.KEY_PAYTM_FEATURED)) {
                        List<PaymentInstrumentView> listPlus = !list.isEmpty() ? CollectionsKt.plus((Collection) listEmptyList2, (Iterable) list) : listEmptyList2;
                        if (!listPlus.isEmpty()) {
                            linkedHashMap.put(key, listPlus);
                        }
                    } else if (Intrinsics.areEqual(key, Constants.KEY_UPI_LINKED_BANK_ACCOUNTS)) {
                        if (!listReorderDisabledUpiInstrumentsAboveOnboarding.isEmpty()) {
                            linkedHashMap.put(key, listReorderDisabledUpiInstrumentsAboveOnboarding);
                        }
                    } else if (!value.isEmpty()) {
                        linkedHashMap.put(key, value);
                    }
                }
                if (!linkedHashMap.containsKey(Constants.KEY_PAYTM_FEATURED) && !list.isEmpty()) {
                    linkedHashMap.put(Constants.KEY_PAYTM_FEATURED, list);
                }
                if (!list.isEmpty()) {
                    LogUtility.d(TAG, "Moved " + list.size() + " postpaid UPI creditline instruments to Paytm Featured");
                }
                return linkedHashMap;
            }
        }
        return categories;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<PaymentInstrumentView> reorderDisabledUpiInstrumentsAboveOnboarding(List<? extends PaymentInstrumentView> instruments) {
        List<? extends PaymentInstrumentView> list = instruments;
        if ((list instanceof Collection) && list.isEmpty()) {
            return instruments;
        }
        for (PaymentInstrumentView paymentInstrumentView : list) {
            if ((paymentInstrumentView instanceof PaymentInstrumentView.UpiOnboardingView) || (paymentInstrumentView instanceof PaymentInstrumentView.UpiCCOnboardingView)) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    PaymentInstrumentView paymentInstrumentView2 = (PaymentInstrumentView) obj;
                    if (!(paymentInstrumentView2 instanceof PaymentInstrumentView.UpiOnboardingView) && !(paymentInstrumentView2 instanceof PaymentInstrumentView.UpiCCOnboardingView)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list) {
                    PaymentInstrumentView paymentInstrumentView3 = (PaymentInstrumentView) obj2;
                    if ((paymentInstrumentView3 instanceof PaymentInstrumentView.UpiOnboardingView) || (paymentInstrumentView3 instanceof PaymentInstrumentView.UpiCCOnboardingView)) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (Object obj3 : arrayList) {
                    PaymentInstrumentView paymentInstrumentView4 = (PaymentInstrumentView) obj3;
                    if (paymentInstrumentView4 instanceof PaymentInstrumentView.UPIPushView ? paymentInstrumentView4.getIsDisabled() || Intrinsics.areEqual(((PaymentInstrumentView.UPIPushView) paymentInstrumentView4).getVpaDetails().getPaymentInstrumentStatus(), SDKConstants.UPI_DISABLED) : isDisabled(paymentInstrumentView4)) {
                        arrayList3.add(obj3);
                    } else {
                        arrayList4.add(obj3);
                    }
                }
                Pair pair = new Pair(arrayList3, arrayList4);
                return CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) pair.component2(), (Iterable) pair.component1()), (Iterable) arrayList2);
            }
        }
        return instruments;
    }

    private final LinkedHashMap<String, List<PaymentInstrumentView>> reorderWithDefaultLastUsed(LinkedHashMap<String, List<PaymentInstrumentView>> categories, boolean ppiOnTop) {
        LinkedHashMap<String, List<PaymentInstrumentView>> linkedHashMap = new LinkedHashMap<>();
        Pair<List<PaymentInstrumentView>, Map<String, List<PaymentInstrumentView>>> pairExtractLastUsedInstruments = extractLastUsedInstruments(categories);
        List<PaymentInstrumentView> listComponent1 = pairExtractLastUsedInstruments.component1();
        Map<String, List<PaymentInstrumentView>> mapComponent2 = pairExtractLastUsedInstruments.component2();
        List<PaymentInstrumentView> listEmptyList = mapComponent2.get(Constants.KEY_PAYTM_FEATURED);
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        addCategoryIfNotEmpty(linkedHashMap, Constants.KEY_PAYTM_FEATURED, PaymentOptionOrderingRules.INSTANCE.pinCoBrandedCardsToBottom(!ppiOnTop ? CollectionsKt.sortedWith(CollectionsKt.plus((Collection) listComponent1, (Iterable) listEmptyList), new Comparator() { // from class: net.one97.paytm.nativesdk.payment.PaymentOptionOrderingManager$reorderWithDefaultLastUsed$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                return ComparisonsKt.compareValues(Boolean.valueOf(this.this$0.isDisabled((PaymentInstrumentView) t10)), Boolean.valueOf(this.this$0.isDisabled((PaymentInstrumentView) t11)));
            }
        }) : CollectionsKt.sortedWith(CollectionsKt.plus((Collection) listEmptyList, (Iterable) listComponent1), new Comparator() { // from class: net.one97.paytm.nativesdk.payment.PaymentOptionOrderingManager$reorderWithDefaultLastUsed$$inlined$sortedBy$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                return ComparisonsKt.compareValues(Boolean.valueOf(this.this$0.isDisabled((PaymentInstrumentView) t10)), Boolean.valueOf(this.this$0.isDisabled((PaymentInstrumentView) t11)));
            }
        })));
        List<PaymentInstrumentView> listEmptyList2 = mapComponent2.get("Saved Cards");
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        addCategoryIfNotEmpty(linkedHashMap, "Saved Cards", listEmptyList2);
        List<PaymentInstrumentView> listEmptyList3 = mapComponent2.get(Constants.KEY_UPI_LINKED_BANK_ACCOUNTS);
        if (listEmptyList3 == null) {
            listEmptyList3 = CollectionsKt.emptyList();
        }
        addCategoryIfNotEmpty(linkedHashMap, Constants.KEY_UPI_LINKED_BANK_ACCOUNTS, listEmptyList3);
        addRemainingCategories(categories, linkedHashMap);
        return linkedHashMap;
    }

    private final LinkedHashMap<String, List<PaymentInstrumentView>> reorderWithLastUsedOnTop(LinkedHashMap<String, List<PaymentInstrumentView>> categories) {
        LinkedHashMap<String, List<PaymentInstrumentView>> linkedHashMap = new LinkedHashMap<>();
        Pair<List<PaymentInstrumentView>, Map<String, List<PaymentInstrumentView>>> pairExtractLastUsedInstruments = extractLastUsedInstruments(categories);
        List<PaymentInstrumentView> listComponent1 = pairExtractLastUsedInstruments.component1();
        Map<String, List<PaymentInstrumentView>> mapComponent2 = pairExtractLastUsedInstruments.component2();
        List<PaymentInstrumentView> list = listComponent1;
        List<PaymentInstrumentView> listEmptyList = mapComponent2.get(Constants.KEY_PAYTM_FEATURED);
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        addCategoryIfNotEmpty(linkedHashMap, Constants.KEY_PAYTM_FEATURED, CollectionsKt.sortedWith(CollectionsKt.plus((Collection) list, (Iterable) listEmptyList), new Comparator() { // from class: net.one97.paytm.nativesdk.payment.PaymentOptionOrderingManager$reorderWithLastUsedOnTop$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                return ComparisonsKt.compareValues(Boolean.valueOf(this.this$0.isDisabled((PaymentInstrumentView) t10)), Boolean.valueOf(this.this$0.isDisabled((PaymentInstrumentView) t11)));
            }
        }));
        List<PaymentInstrumentView> listEmptyList2 = mapComponent2.get("Saved Cards");
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        addCategoryIfNotEmpty(linkedHashMap, "Saved Cards", listEmptyList2);
        List<PaymentInstrumentView> listEmptyList3 = mapComponent2.get(Constants.KEY_UPI_LINKED_BANK_ACCOUNTS);
        if (listEmptyList3 == null) {
            listEmptyList3 = CollectionsKt.emptyList();
        }
        addCategoryIfNotEmpty(linkedHashMap, Constants.KEY_UPI_LINKED_BANK_ACCOUNTS, listEmptyList3);
        addRemainingCategories(categories, linkedHashMap);
        return linkedHashMap;
    }

    public final LinkedHashMap<String, List<PaymentInstrumentView>> applyBossPreferenceOrdering(LinkedHashMap<String, List<PaymentInstrumentView>> linkedHashMap) {
        Object objM429constructorimpl;
        Intrinsics.checkNotNullParameter(linkedHashMap, "linkedHashMap");
        if (linkedHashMap.isEmpty()) {
            return linkedHashMap;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            LinkedHashMap<String, List<PaymentInstrumentView>> linkedHashMapPreprocessCategories = preprocessCategories(linkedHashMap);
            if (isPaytmFeaturedFirstBlock(DirectPaymentBL.getInstance().getCjPayMethodResponse()) && GTMLoader.getBoolean(SDKConstants.GTM_KEY_ENABLE_PAYMODE_ORDERING, true)) {
                objM429constructorimpl = Result.m429constructorimpl(applyOrderingBasedOnPreferences(maybeMoveCoBrandedInstrumentsToPaytmFeatured(linkedHashMapPreprocessCategories)));
                Object obj = linkedHashMap;
                if (!Result.m435isFailureimpl(objM429constructorimpl)) {
                    obj = objM429constructorimpl;
                }
                return (LinkedHashMap) obj;
            }
            LogUtility.d(TAG, "Paytm Featured is not first block, skipping ordering");
            return linkedHashMapPreprocessCategories;
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final boolean isInstrumentLastUsedFromPrefs(PaymentInstrumentView instrument, LastUsedPaymode lastUsedPaymode) {
        Object objM429constructorimpl;
        Intrinsics.checkNotNullParameter(instrument, "instrument");
        boolean zAreEqual = false;
        if (lastUsedPaymode == null) {
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            if (instrument instanceof PaymentInstrumentView.SavedCardView) {
                zAreEqual = checkSavedCardLastUsed(instrument, lastUsedPaymode);
            } else if (instrument instanceof PaymentInstrumentView.UPIPushView) {
                zAreEqual = isPostpaid(instrument) ? Intrinsics.areEqual(lastUsedPaymode.isPaytmPostpaid(), Boolean.TRUE) : checkUpiLastUsed(instrument, lastUsedPaymode);
            } else if (instrument instanceof PaymentInstrumentView.UPICircleView) {
                zAreEqual = Intrinsics.areEqual(lastUsedPaymode.isUpiCircle(), Boolean.TRUE);
            } else if (instrument instanceof PaymentInstrumentView.UPIWalletView) {
                zAreEqual = Intrinsics.areEqual(lastUsedPaymode.getPaymode(), "UPI_LITE");
            } else if ((instrument instanceof PaymentInstrumentView.PaytmBankView) || (instrument instanceof PaymentInstrumentView.PostpaidView)) {
                zAreEqual = Intrinsics.areEqual(lastUsedPaymode.isPaytmPostpaid(), Boolean.TRUE);
            }
            objM429constructorimpl = Result.m429constructorimpl(Boolean.valueOf(zAreEqual));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = bool;
        }
        return ((Boolean) objM429constructorimpl).booleanValue();
    }
}
