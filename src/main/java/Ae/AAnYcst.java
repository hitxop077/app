package Ae;

import com.paytmbank.ppssdk.model.ppsEnum.BankPPSCTAAction;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();
    public static final Set aXYSYCVY = SetsKt.setOf((Object[]) new String[]{"CHECK_BALANCE", BankPPSCTAAction.REENTER_PIN_CTA_ACTION, BankPPSCTAAction.SET_MPIN_CTA_ACTION, BankPPSCTAAction.RESET_MPIN_CTA_ACTION, BankPPSCTAAction.ADD_ACCOUNT_CTA_ACTION, BankPPSCTAAction.PAY_FROM_OTHER_ACCOUNT_CTA_ACTION, "RETRY_TXN_STATUS_API", "RETRY_COMMON_PAY_API", BankPPSCTAAction.REPEAT_PAYMENT_CTA_ACTION, BankPPSCTAAction.RETRY_CTA_ACTION, "SHARE_RECEIPT", BankPPSCTAAction.DONE_CTA_ACTION, BankPPSCTAAction.RETRY_CTA_ACTION});
    public static final Set eLbhX59K = SetsKt.setOf((Object[]) new String[]{BankPPSCTAAction.REENTER_PIN_CTA_ACTION, BankPPSCTAAction.RETRY_CTA_ACTION, BankPPSCTAAction.PAY_FROM_OTHER_ACCOUNT_CTA_ACTION, "RETRY_TXN_STATUS_API", "RETRY_COMMON_PAY_API", BankPPSCTAAction.REPEAT_PAYMENT_CTA_ACTION, BankPPSCTAAction.RETRY_CTA_ACTION});
    public static final Lazy zDWsfFRp = LazyKt.lazy(new Function0() { // from class: Ae.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AAnYcst.aXYSYCVY();
        }
    });
    public static final String ivfTYNl = "[\n  {\n    \"label\": \"Pay Again\",\n    \"type\": \"BUTTON_SECONDARY\",\n    \"deeplink\": \"REPEAT_PAYMENT\",\n    \"position\": \"PRIMARY_CARD\",\n    \"extendedInfo\": {\n      \"logoURL\": \"https://pwebassets.paytm.com/ocl-upi/MT/animations/pps/pay_again.png\"\n    }\n  },\n  {\n    \"label\": \"Check Balance\",\n    \"type\": \"BUTTON_PRIMARY_WHITE\",\n    \"deeplink\": \"paytmmp://cash_wallet?featuretype=cash_ledger\",\n    \"position\": \"PRIMARY_LEFT\",\n    \"extendedInfo\": {\n      \"logoURL\": \"https://pwebassets.paytm.com/ocl-upi/MT/animations/pps/check_balance.png\"\n    }\n  },\n  {\n    \"label\": \"Share\",\n    \"type\": \"BUTTON_PRIMARY_GREEN\",\n    \"deeplink\": \"SHARE_RECEIPT\",\n    \"position\": \"PRIMARY_RIGHT\",\n    \"extendedInfo\": {\n      \"logoURL\": \"https://pwebassets.paytm.com/ocl-upi/MT/animations/pps/share.png\"\n    }\n  },\n  {\n    \"label\": \"Pay Again\",\n    \"type\": \"BUTTON_PRIMARY_WHITE\",\n    \"deeplink\": \"REPEAT_PAYMENT\",\n    \"position\": \"PRIMARY_CENTER\",\n    \"extendedInfo\": {\n      \"logoURL\": \"https://pwebassets.paytm.com/ocl-upi/MT/animations/pps/pay_again.png\"\n    }\n  }\n]";
    public static final String osx7Pl0E = "BIO_AUTH_INVITE";
    public static final String dUI84 = "BIO_AUTH_ACTIVE";
    public static final int oZ7qYn = 8;

    /* JADX INFO: renamed from: Ae.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public enum EnumC0002AAnYcst {
        INITIAL("initial"),
        MPIN(CJRPGTransactionRequestUtils.PAYER_UPI_MPIN),
        DS("DS");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String type;

        EnumC0002AAnYcst(String str) {
            this.type = str;
        }

        public static EnumEntries<EnumC0002AAnYcst> getEntries() {
            return $ENTRIES;
        }

        public final String getType() {
            return this.type;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum LNd998w {
        OAUTH("oauth"),
        PHONEBOOK("phonebook"),
        NONE("none");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String source;

        LNd998w(String str) {
            this.source = str;
        }

        public static EnumEntries<LNd998w> getEntries() {
            return $ENTRIES;
        }

        public final String getSource() {
            return this.source;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        ACCOUNT_NUMBER,
        VPA;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum N1vNRFSd {
        SHOW_LITE_BALANCE_SCREEN,
        SHOW_CHECK_BALANCE_SCREEN,
        SHOW_ACTIVATE_LITE_SCREEN;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<N1vNRFSd> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum RFQ3AA8 {
        SOMETHING_WENT_WRONG,
        PLEASE_ADD_BANK,
        CANNOT_TRANSFER_TO_SAME_ACC,
        NO_SIM;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<RFQ3AA8> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum XbU7b {
        SUCCESS("SUCCESS"),
        DEEMED("DEEMED"),
        PENDING("PENDING"),
        FAILURE("FAILURE");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String type;

        XbU7b(String str) {
            this.type = str;
        }

        public static EnumEntries<XbU7b> getEntries() {
            return $ENTRIES;
        }

        public final String getType() {
            return this.type;
        }
    }

    public static final List aXYSYCVY() {
        return CollectionsKt.listOf((Object[]) new String[]{"RECEIVER_BANK_HEALTH_RED", "ERROR", "RECEIVER_RISK_BLOCKED", "SENDER_BANK_HEALTH_RED", "RECEIVER_BANK_DETAILS_NOT_FOUND", "RETRY_DOWNSTREAM_ERROR"});
    }

    public final List eLbhX59K() {
        return (List) zDWsfFRp.getValue();
    }

    public final String ivfTYNl() {
        return osx7Pl0E;
    }

    public final String osx7Pl0E() {
        return ivfTYNl;
    }

    public final String zDWsfFRp() {
        return dUI84;
    }
}
