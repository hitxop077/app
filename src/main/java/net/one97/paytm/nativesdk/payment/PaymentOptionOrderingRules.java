package net.one97.paytm.nativesdk.payment;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Utils.CoBrandedUpiRuPayHelper;
import net.one97.paytm.nativesdk.common.model.SavedInstruments;
import net.one97.paytm.nativesdk.orflow.promo.utils.Constants;
import net.one97.paytm.nativesdk.paymethods.model.PaymentInstrumentView;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J^\u0010\u0004\u001a*\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005j\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007`\t2.\u0010\n\u001a*\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005j\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007`\tJ6\u0010\u000b\u001a\u00020\f2.\u0010\n\u001a*\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005j\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007`\tJ^\u0010\r\u001a*\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005j\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007`\t2.\u0010\n\u001a*\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005j\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007`\tJ^\u0010\u000e\u001a*\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005j\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007`\t2.\u0010\n\u001a*\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005j\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007`\tJ\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\bH\u0002J\u0010\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\bH\u0002¨\u0006\u0014"}, d2 = {"Lnet/one97/paytm/nativesdk/payment/PaymentOptionOrderingRules;", "", "<init>", "()V", "movePreferredCoBrandedToPaytmFeatured", "Ljava/util/LinkedHashMap;", "", "", "Lnet/one97/paytm/nativesdk/paymethods/model/PaymentInstrumentView;", "Lkotlin/collections/LinkedHashMap;", SFMiYa.EXTRA_CATERGORY, "hasCoBrandedUpiRuPayCc", "", "moveCoBrandedSavedCardsToPaytmFeatured", "moveCoBrandedUpiRuPayCcToPaytmFeatured", "pinCoBrandedCardsToBottom", "instruments", "isCoBrandedSavedCard", "instrument", "isCoBrandedUpiRuPayCc", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaymentOptionOrderingRules {
    public static final int $stable = 0;
    public static final PaymentOptionOrderingRules INSTANCE = new PaymentOptionOrderingRules();

    private PaymentOptionOrderingRules() {
    }

    private final boolean isCoBrandedSavedCard(PaymentInstrumentView instrument) {
        SavedInstruments savedInstrument;
        PaymentInstrumentView.SavedCardView savedCardView = instrument instanceof PaymentInstrumentView.SavedCardView ? (PaymentInstrumentView.SavedCardView) instrument : null;
        return (savedCardView == null || (savedInstrument = savedCardView.getSavedInstrument()) == null || !savedInstrument.isCardCoBranded()) ? false : true;
    }

    private final boolean isCoBrandedUpiRuPayCc(PaymentInstrumentView instrument) {
        PaymentInstrumentView.UPIPushView uPIPushView = instrument instanceof PaymentInstrumentView.UPIPushView ? (PaymentInstrumentView.UPIPushView) instrument : null;
        if (uPIPushView == null) {
            return false;
        }
        return CoBrandedUpiRuPayHelper.isPaytmCoBrandedUpiRuPayCc(uPIPushView.getVpaDetails());
    }

    public final boolean hasCoBrandedUpiRuPayCc(LinkedHashMap<String, List<PaymentInstrumentView>> categories) {
        Intrinsics.checkNotNullParameter(categories, "categories");
        List<PaymentInstrumentView> listEmptyList = categories.get(Constants.KEY_UPI_LINKED_BANK_ACCOUNTS);
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List<PaymentInstrumentView> list = listEmptyList;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            if (INSTANCE.isCoBrandedUpiRuPayCc((PaymentInstrumentView) it2.next())) {
                return true;
            }
        }
        return false;
    }

    public final LinkedHashMap<String, List<PaymentInstrumentView>> moveCoBrandedSavedCardsToPaytmFeatured(LinkedHashMap<String, List<PaymentInstrumentView>> categories) {
        Intrinsics.checkNotNullParameter(categories, "categories");
        List<PaymentInstrumentView> listEmptyList = categories.get("Saved Cards");
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listEmptyList) {
            if (INSTANCE.isCoBrandedSavedCard((PaymentInstrumentView) obj)) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        Pair pair = new Pair(arrayList, arrayList2);
        List list = (List) pair.component1();
        List<PaymentInstrumentView> list2 = (List) pair.component2();
        if (list.isEmpty()) {
            return categories;
        }
        List<PaymentInstrumentView> listEmptyList2 = categories.get(Constants.KEY_PAYTM_FEATURED);
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        List<PaymentInstrumentView> listPlus = CollectionsKt.plus((Collection) listEmptyList2, (Iterable) list);
        LinkedHashMap<String, List<PaymentInstrumentView>> linkedHashMap = new LinkedHashMap<>(categories);
        linkedHashMap.put(Constants.KEY_PAYTM_FEATURED, listPlus);
        if (list2.isEmpty()) {
            linkedHashMap.remove("Saved Cards");
            return linkedHashMap;
        }
        linkedHashMap.put("Saved Cards", list2);
        return linkedHashMap;
    }

    public final LinkedHashMap<String, List<PaymentInstrumentView>> moveCoBrandedUpiRuPayCcToPaytmFeatured(LinkedHashMap<String, List<PaymentInstrumentView>> categories) {
        Intrinsics.checkNotNullParameter(categories, "categories");
        List<PaymentInstrumentView> listEmptyList = categories.get(Constants.KEY_UPI_LINKED_BANK_ACCOUNTS);
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listEmptyList) {
            if (INSTANCE.isCoBrandedUpiRuPayCc((PaymentInstrumentView) obj)) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        Pair pair = new Pair(arrayList, arrayList2);
        List list = (List) pair.component1();
        List<PaymentInstrumentView> list2 = (List) pair.component2();
        if (list.isEmpty()) {
            return categories;
        }
        List<PaymentInstrumentView> listEmptyList2 = categories.get(Constants.KEY_PAYTM_FEATURED);
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        List<PaymentInstrumentView> listPlus = CollectionsKt.plus((Collection) listEmptyList2, (Iterable) list);
        LinkedHashMap<String, List<PaymentInstrumentView>> linkedHashMap = new LinkedHashMap<>(categories);
        linkedHashMap.put(Constants.KEY_PAYTM_FEATURED, listPlus);
        if (list2.isEmpty()) {
            linkedHashMap.remove(Constants.KEY_UPI_LINKED_BANK_ACCOUNTS);
            return linkedHashMap;
        }
        linkedHashMap.put(Constants.KEY_UPI_LINKED_BANK_ACCOUNTS, list2);
        return linkedHashMap;
    }

    public final LinkedHashMap<String, List<PaymentInstrumentView>> movePreferredCoBrandedToPaytmFeatured(LinkedHashMap<String, List<PaymentInstrumentView>> categories) {
        Intrinsics.checkNotNullParameter(categories, "categories");
        return hasCoBrandedUpiRuPayCc(categories) ? moveCoBrandedUpiRuPayCcToPaytmFeatured(categories) : moveCoBrandedSavedCardsToPaytmFeatured(categories);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<PaymentInstrumentView> pinCoBrandedCardsToBottom(List<? extends PaymentInstrumentView> instruments) {
        Intrinsics.checkNotNullParameter(instruments, "instruments");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : instruments) {
            PaymentInstrumentView paymentInstrumentView = (PaymentInstrumentView) obj;
            PaymentOptionOrderingRules paymentOptionOrderingRules = INSTANCE;
            if (paymentOptionOrderingRules.isCoBrandedSavedCard(paymentInstrumentView) || paymentOptionOrderingRules.isCoBrandedUpiRuPayCc(paymentInstrumentView)) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        Pair pair = new Pair(arrayList, arrayList2);
        List list = (List) pair.component1();
        return list.isEmpty() ? instruments : CollectionsKt.plus((Collection) pair.component2(), (Iterable) list);
    }
}
