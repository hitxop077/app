package com.paytmbank.ppssdk.model.ppsEnum;

import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/paytmbank/ppssdk/model/ppsEnum/BankPPSCTAAction;", "", "<init>", "()V", "CHECK_BALANCE_CTA_ACTION", "", "RAISE_CTA_ACTION", "REENTER_PIN_CTA_ACTION", "SET_MPIN_CTA_ACTION", "RESET_MPIN_CTA_ACTION", "ADD_ACCOUNT_CTA_ACTION", "RETRY_CTA_ACTION", "SEND_MONEY_USING_IMPS_CTA_ACTION", "PAY_FROM_OTHER_ACCOUNT_CTA_ACTION", "REPEAT_PAYMENT_CTA_ACTION", BankPPSCTAAction.RETRY_PAYMENT_FD_REDEMPTION_ACTION, "SHARE_RECEIPT_CTA_ACTION", "DONE_CTA_ACTION", BankPPSCTAAction.NEED_HELP, "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankPPSCTAAction {
    public static final int $stable = 0;
    public static final String ADD_ACCOUNT_CTA_ACTION = "ADD_OTHER_ACCOUNT";
    public static final String CHECK_BALANCE_CTA_ACTION = "CHECK_BALANCE";
    public static final String DONE_CTA_ACTION = "DONE";
    public static final BankPPSCTAAction INSTANCE = new BankPPSCTAAction();
    public static final String NEED_HELP = "NEED_HELP";
    public static final String PAY_FROM_OTHER_ACCOUNT_CTA_ACTION = "PAY_FROM_OTHER_ACCOUNT";
    public static final String RAISE_CTA_ACTION = "RAISE_COMPLAINT";
    public static final String REENTER_PIN_CTA_ACTION = "REENTER_PIN";
    public static final String REPEAT_PAYMENT_CTA_ACTION = "REPEAT_PAYMENT";
    public static final String RESET_MPIN_CTA_ACTION = "RESET_MPIN";
    public static final String RETRY_CTA_ACTION = "RETRY";
    public static final String RETRY_PAYMENT_FD_REDEMPTION_ACTION = "RETRY_PAYMENT_FD_REDEMPTION_ACTION";
    public static final String SEND_MONEY_USING_IMPS_CTA_ACTION = "SEND_MONEY_USING_IMPS";
    public static final String SET_MPIN_CTA_ACTION = "SET_MPIN";
    public static final String SHARE_RECEIPT_CTA_ACTION = "SHARE_RECEIPT";

    private BankPPSCTAAction() {
    }
}
