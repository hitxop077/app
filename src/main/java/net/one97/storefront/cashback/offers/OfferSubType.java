package net.one97.storefront.cashback.offers;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lnet/one97/storefront/cashback/offers/OfferSubType;", "", "name", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "MoneyTransfer", "BillPayment", "None", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum OfferSubType {
    MoneyTransfer("Money Transfer and Bank Offers"),
    BillPayment("Recharge and Bill payment Offers"),
    None("none");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    OfferSubType(String str) {
    }

    public static EnumEntries<OfferSubType> getEntries() {
        return $ENTRIES;
    }
}
