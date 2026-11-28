package net.one97.paytm.nativesdk.Utils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public enum PayMethodType {
    CREDIT_CARD(1),
    DEBIT_CARD(2),
    NET_BANKING(3),
    EMI(4),
    UPI(5),
    BALANCE(6),
    PAYTM_DIGITAL_CREDIT(7),
    PPBL(8),
    WALLET(10),
    GIFT_VOUCHER(11),
    BANK_MANDATE(12),
    UPI_LITE(13),
    UPI_CIRCLE(14),
    STORE_CASH(15),
    PAYTM_EMI(16),
    WALLETTP(17),
    EMI_CARDLESS(18),
    NBFC(19);

    int value;

    PayMethodType(int i10) {
        this.value = i10;
    }
}
