package com.paytmbank.walletnew.provider;

import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b]\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u001b\u0010\r\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u000e\u0010\u0007R\u001b\u0010\u0010\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\t\u001a\u0004\b\u0011\u0010\u0007R\u001b\u0010\u0013\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\t\u001a\u0004\b\u0014\u0010\u0007R\u001b\u0010\u0016\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\t\u001a\u0004\b\u0017\u0010\u0007R\u001b\u0010\u0019\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\t\u001a\u0004\b\u001a\u0010\u0007R\u001b\u0010\u001c\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\t\u001a\u0004\b\u001d\u0010\u0007R\u001b\u0010\u001f\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\t\u001a\u0004\b \u0010\u0007R\u001b\u0010\"\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\t\u001a\u0004\b#\u0010\u0007R\u001b\u0010%\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\t\u001a\u0004\b&\u0010\u0007R\u001b\u0010(\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\t\u001a\u0004\b)\u0010\u0007R\u001b\u0010+\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b-\u0010\t\u001a\u0004\b,\u0010\u0007R\u001b\u0010.\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b0\u0010\t\u001a\u0004\b/\u0010\u0007R\u000e\u00101\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006b"}, d2 = {"Lcom/paytmbank/walletnew/provider/AddMoneyDeepLinkConstant;", "", "<init>", "()V", "WALLET_TAB", "", "getWALLET_TAB", "()Ljava/lang/String;", "WALLET_TAB$delegate", "Lkotlin/Lazy;", "GV_TAB", "getGV_TAB", "GV_TAB$delegate", "AM_H5_AAM_DEEP_LINK", "getAM_H5_AAM_DEEP_LINK", "AM_H5_AAM_DEEP_LINK$delegate", "AM_H5_AAM_ULTIMATE_DEEP_LINK", "getAM_H5_AAM_ULTIMATE_DEEP_LINK", "AM_H5_AAM_ULTIMATE_DEEP_LINK$delegate", "ADD_MONEY_WALLET", "getADD_MONEY_WALLET", "ADD_MONEY_WALLET$delegate", "ADD_MONEY_WALLET_WITHOUT_AMOUNT", "getADD_MONEY_WALLET_WITHOUT_AMOUNT", "ADD_MONEY_WALLET_WITHOUT_AMOUNT$delegate", "AM_H5_AAM_DEFAULT_DEEP_LINK", "getAM_H5_AAM_DEFAULT_DEEP_LINK", "AM_H5_AAM_DEFAULT_DEEP_LINK$delegate", "AM_H5_AAM_ULTIMATE_DEFAULT_DEEP_LINK", "getAM_H5_AAM_ULTIMATE_DEFAULT_DEEP_LINK", "AM_H5_AAM_ULTIMATE_DEFAULT_DEEP_LINK$delegate", "WALLET_FEATURE_TYPE_ADD_MONEY", "getWALLET_FEATURE_TYPE_ADD_MONEY", "WALLET_FEATURE_TYPE_ADD_MONEY$delegate", "WALLET_FEATURE_TYPE_UNIVERSAL_ADD_MONEY", "getWALLET_FEATURE_TYPE_UNIVERSAL_ADD_MONEY", "WALLET_FEATURE_TYPE_UNIVERSAL_ADD_MONEY$delegate", "WALLET_FEATURE_TYPE_BANK_LANDING", "getWALLET_FEATURE_TYPE_BANK_LANDING", "WALLET_FEATURE_TYPE_BANK_LANDING$delegate", "NEARBY_ADDMONEY_FEATURE_TYPE", "getNEARBY_ADDMONEY_FEATURE_TYPE", "NEARBY_ADDMONEY_FEATURE_TYPE$delegate", "ADD_MONEY_WALLET_STATEMENT_FEATURE_TYPE", "getADD_MONEY_WALLET_STATEMENT_FEATURE_TYPE", "ADD_MONEY_WALLET_STATEMENT_FEATURE_TYPE$delegate", "ADD_MONEY_GIFT_PAYTM_CASH", "getADD_MONEY_GIFT_PAYTM_CASH", "ADD_MONEY_GIFT_PAYTM_CASH$delegate", "URL_TYPE_TRANSACTION_DETAIL", "URL_TYPE_CASH_WALLET", "URL_TYPE_REDEEM_GV", "URL_TYPE_PASSBOOK", "KEY_SYSTEM", "KEY_WALLET", "FEATURE_TYPE_STATEMENT", "FEATURE_TYPE_SPEND_ANALYTICS", "FEATURE_TYPE_CASH_LEDGER", "QUERY_TAB", "QUERY_PARAMETER_BLOCKER", "QUERY_PARAMETER_HIDE_ISA_FD", "TAB_AUTOMATIC_ADD_MONEY", "QUERY_PREPAID_WALLET", "QUERY_GIFT_VOUCHER", "QUERY_FAST_TAG", "QUERY_MANAGE_FAST_TAG", "QUERY_SUB_WALLET", "QUERY_SLFD_FROM_PASSBOOK", "FEATURE_TYPE_MY_ORDER", "FEATURE_TYPE_SEND_MONEY_BANK", "FEATURE_TYPE_WALLET_TO_PPB", "FEATURE_TYPE_ACTIVE_WALLET", "FEATURE_TYPE_PASSBOOK", "FEATURE_TYPE_RESET", "PARAM_AMOUNT", "PARAM_SOURCE", "FEATURE_TYPE_TXN_DETAILS", "FEATURE_TYPE_GV_TXN_DETAILS", "FEATURE_TYPE_WALLET_ADD_MONEY", "QUERY_PARAMETER_ORDER_ID", "QUERY_PARAMETER_ORDER_DETAIL", "QUERY_PARAMETER_TARGET_MOBILE", "QUERY_PARAMETER_DESTINATION", "DESTINATION_TO_WALLET", "DESTINATION_TO_BANK", "HEADER_TITLE", "IS_FOR_FRIENDS", "QUERY_PARAMETER_ID", "QUERY_PARAMETER_TYPE", "KEY_CALLING_FRAGMENT", "QUERY_PARAMETER_SUB_WALLET_TYPE", "QUERY_PARAMETER_WALLET_ID", "QUERY_PARAMETER_ISSUER_ID", "QUERY_PARAMETER_CTA_TYPE", "PAYMENT_LIMIT", "DL_OPEN_PB_WALLET", "EXTRA_DEEP_LINK_DATA", "ACTION_SLFD_FROM_PASSBOOK", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AddMoneyDeepLinkConstant {
    public static final String ACTION_SLFD_FROM_PASSBOOK = "slfd_from_passbook";
    public static final String DESTINATION_TO_BANK = "toBank";
    public static final String DESTINATION_TO_WALLET = "toWallet";
    public static final String DL_OPEN_PB_WALLET = "paytmmp://cash_wallet?featuretype=cash_ledger&tab=prepaid_wallet";
    public static final String EXTRA_DEEP_LINK_DATA = "EXTRA_DEEP_LINK_DATA";
    public static final String FEATURE_TYPE_ACTIVE_WALLET = "activate_wallet";
    public static final String FEATURE_TYPE_CASH_LEDGER = "cash_ledger";
    public static final String FEATURE_TYPE_GV_TXN_DETAILS = "gvTxnDetail";
    public static final String FEATURE_TYPE_MY_ORDER = "myorder";
    public static final String FEATURE_TYPE_PASSBOOK = "passbook";
    public static final String FEATURE_TYPE_RESET = "reset";
    public static final String FEATURE_TYPE_SEND_MONEY_BANK = "send_money_bank";
    public static final String FEATURE_TYPE_SPEND_ANALYTICS = "spend_analytics";
    public static final String FEATURE_TYPE_STATEMENT = "statement";
    public static final String FEATURE_TYPE_TXN_DETAILS = "txnDetail";
    public static final String FEATURE_TYPE_WALLET_ADD_MONEY = "wallet-addmoney";
    public static final String FEATURE_TYPE_WALLET_TO_PPB = "wallet_to_ppb";
    public static final String HEADER_TITLE = "header_title";
    public static final String IS_FOR_FRIENDS = "isForFriends";
    public static final String KEY_CALLING_FRAGMENT = "CallingFragment";
    public static final String KEY_SYSTEM = "system";
    public static final String KEY_WALLET = "wallet";
    public static final String PARAM_AMOUNT = "amount";
    public static final String PARAM_SOURCE = "source";
    public static final String PAYMENT_LIMIT = "payment_limit";
    public static final String QUERY_FAST_TAG = "fastag";
    public static final String QUERY_GIFT_VOUCHER = "gift_voucher";
    public static final String QUERY_MANAGE_FAST_TAG = "manage_fastag";
    public static final String QUERY_PARAMETER_BLOCKER = "blocker";
    public static final String QUERY_PARAMETER_CTA_TYPE = "cta_type";
    public static final String QUERY_PARAMETER_DESTINATION = "destination";
    public static final String QUERY_PARAMETER_HIDE_ISA_FD = "hide_isa_fd";
    public static final String QUERY_PARAMETER_ID = "id";
    public static final String QUERY_PARAMETER_ISSUER_ID = "issuerId";
    public static final String QUERY_PARAMETER_ORDER_DETAIL = "orderDetail";
    public static final String QUERY_PARAMETER_ORDER_ID = "orderId";
    public static final String QUERY_PARAMETER_SUB_WALLET_TYPE = "subWalletType";
    public static final String QUERY_PARAMETER_TARGET_MOBILE = "targetMobile";
    public static final String QUERY_PARAMETER_TYPE = "type";
    public static final String QUERY_PARAMETER_WALLET_ID = "walletId";
    public static final String QUERY_PREPAID_WALLET = "prepaid_wallet";
    public static final String QUERY_SLFD_FROM_PASSBOOK = "slfd_from_passbook";
    public static final String QUERY_SUB_WALLET = "subwallet";
    public static final String QUERY_TAB = "tab";
    public static final String TAB_AUTOMATIC_ADD_MONEY = "automatic_add_money";
    public static final String URL_TYPE_CASH_WALLET = "cash_wallet";
    public static final String URL_TYPE_PASSBOOK = "passbook";
    public static final String URL_TYPE_REDEEM_GV = "redeem_gv";
    public static final String URL_TYPE_TRANSACTION_DETAIL = "transaction_detail";
    public static final AddMoneyDeepLinkConstant INSTANCE = new AddMoneyDeepLinkConstant();

    /* JADX INFO: renamed from: WALLET_TAB$delegate, reason: from kotlin metadata */
    private static final Lazy WALLET_TAB = LazyKt.lazy(new Function0() { // from class: n9.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AddMoneyDeepLinkConstant.WALLET_TAB_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: GV_TAB$delegate, reason: from kotlin metadata */
    private static final Lazy GV_TAB = LazyKt.lazy(new Function0() { // from class: n9.JQAVH
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AddMoneyConstants.GIFT_VOUCHER;
        }
    });

    /* JADX INFO: renamed from: AM_H5_AAM_DEEP_LINK$delegate, reason: from kotlin metadata */
    private static final Lazy AM_H5_AAM_DEEP_LINK = LazyKt.lazy(new Function0() { // from class: n9.Lx1jI
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AddMoneyDeepLinkConstant.AM_H5_AAM_DEEP_LINK_delegate$lambda$2();
        }
    });

    /* JADX INFO: renamed from: AM_H5_AAM_ULTIMATE_DEEP_LINK$delegate, reason: from kotlin metadata */
    private static final Lazy AM_H5_AAM_ULTIMATE_DEEP_LINK = LazyKt.lazy(new Function0() { // from class: n9.Bv3FS
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AddMoneyDeepLinkConstant.AM_H5_AAM_ULTIMATE_DEEP_LINK_delegate$lambda$3();
        }
    });

    /* JADX INFO: renamed from: ADD_MONEY_WALLET$delegate, reason: from kotlin metadata */
    private static final Lazy ADD_MONEY_WALLET = LazyKt.lazy(new Function0() { // from class: n9.VVpVRy
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AddMoneyDeepLinkConstant.ADD_MONEY_WALLET_delegate$lambda$4();
        }
    });

    /* JADX INFO: renamed from: ADD_MONEY_WALLET_WITHOUT_AMOUNT$delegate, reason: from kotlin metadata */
    private static final Lazy ADD_MONEY_WALLET_WITHOUT_AMOUNT = LazyKt.lazy(new Function0() { // from class: n9.SFMiYa
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AddMoneyDeepLinkConstant.ADD_MONEY_WALLET_WITHOUT_AMOUNT_delegate$lambda$5();
        }
    });

    /* JADX INFO: renamed from: AM_H5_AAM_DEFAULT_DEEP_LINK$delegate, reason: from kotlin metadata */
    private static final Lazy AM_H5_AAM_DEFAULT_DEEP_LINK = LazyKt.lazy(new Function0() { // from class: n9.AAnYcst
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AddMoneyDeepLinkConstant.AM_H5_AAM_DEFAULT_DEEP_LINK_delegate$lambda$6();
        }
    });

    /* JADX INFO: renamed from: AM_H5_AAM_ULTIMATE_DEFAULT_DEEP_LINK$delegate, reason: from kotlin metadata */
    private static final Lazy AM_H5_AAM_ULTIMATE_DEFAULT_DEEP_LINK = LazyKt.lazy(new Function0() { // from class: n9.RFQ3AA8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AddMoneyDeepLinkConstant.AM_H5_AAM_ULTIMATE_DEFAULT_DEEP_LINK_delegate$lambda$7();
        }
    });

    /* JADX INFO: renamed from: WALLET_FEATURE_TYPE_ADD_MONEY$delegate, reason: from kotlin metadata */
    private static final Lazy WALLET_FEATURE_TYPE_ADD_MONEY = LazyKt.lazy(new Function0() { // from class: n9.LNd998w
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AddMoneyDeepLinkConstant.WALLET_FEATURE_TYPE_ADD_MONEY_delegate$lambda$8();
        }
    });

    /* JADX INFO: renamed from: WALLET_FEATURE_TYPE_UNIVERSAL_ADD_MONEY$delegate, reason: from kotlin metadata */
    private static final Lazy WALLET_FEATURE_TYPE_UNIVERSAL_ADD_MONEY = LazyKt.lazy(new Function0() { // from class: n9.N1vNRFSd
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SFMiYa.WALLET_FEATURE_TYPE_UNIVERSAL_ADD_MONEY;
        }
    });

    /* JADX INFO: renamed from: WALLET_FEATURE_TYPE_BANK_LANDING$delegate, reason: from kotlin metadata */
    private static final Lazy WALLET_FEATURE_TYPE_BANK_LANDING = LazyKt.lazy(new Function0() { // from class: n9.XbU7b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AddMoneyDeepLinkConstant.WALLET_FEATURE_TYPE_BANK_LANDING_delegate$lambda$10();
        }
    });

    /* JADX INFO: renamed from: NEARBY_ADDMONEY_FEATURE_TYPE$delegate, reason: from kotlin metadata */
    private static final Lazy NEARBY_ADDMONEY_FEATURE_TYPE = LazyKt.lazy(new Function0() { // from class: n9.W7Cnq5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AddMoneyDeepLinkConstant.NEARBY_ADDMONEY_FEATURE_TYPE_delegate$lambda$11();
        }
    });

    /* JADX INFO: renamed from: ADD_MONEY_WALLET_STATEMENT_FEATURE_TYPE$delegate, reason: from kotlin metadata */
    private static final Lazy ADD_MONEY_WALLET_STATEMENT_FEATURE_TYPE = LazyKt.lazy(new Function0() { // from class: n9.GU39Hcg
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AddMoneyDeepLinkConstant.ADD_MONEY_WALLET_STATEMENT_FEATURE_TYPE_delegate$lambda$12();
        }
    });

    /* JADX INFO: renamed from: ADD_MONEY_GIFT_PAYTM_CASH$delegate, reason: from kotlin metadata */
    private static final Lazy ADD_MONEY_GIFT_PAYTM_CASH = LazyKt.lazy(new Function0() { // from class: n9.HicDZW
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AddMoneyDeepLinkConstant.ADD_MONEY_GIFT_PAYTM_CASH_delegate$lambda$13();
        }
    });

    private AddMoneyDeepLinkConstant() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ADD_MONEY_GIFT_PAYTM_CASH_delegate$lambda$13() {
        return "gift_paytm_cash";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ADD_MONEY_WALLET_STATEMENT_FEATURE_TYPE_delegate$lambda$12() {
        return "statement_download";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ADD_MONEY_WALLET_WITHOUT_AMOUNT_delegate$lambda$5() {
        return "paytmmp://cash_wallet?featuretype=add_money&tab=wallet";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ADD_MONEY_WALLET_delegate$lambda$4() {
        return "paytmmp://cash_wallet?featuretype=add_money&tab=wallet";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AM_H5_AAM_DEEP_LINK_delegate$lambda$2() {
        return "amH5AAMDeepLink";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AM_H5_AAM_DEFAULT_DEEP_LINK_delegate$lambda$6() {
        return "paytmmp://mini-app?aId=6195710ba5cb4f33827ababc67f1de5c&data=eyJzcGFyYW1zIjp7InNob3dUaXRsZUJhciI6ZmFsc2V9LCJwYXJhbXMiOiI/ZmVhdHVyZXR5cGU9Y29tbW9uX21pbmkmb3Blbl9zY3JlZW49YWFtIn0=";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AM_H5_AAM_ULTIMATE_DEEP_LINK_delegate$lambda$3() {
        return "amH5AAMUltimateDeepLink";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AM_H5_AAM_ULTIMATE_DEFAULT_DEEP_LINK_delegate$lambda$7() {
        return "paytmmp://mini-app?aId=6195710ba5cb4f33827ababc67f1de5c&data=eyJzcGFyYW1zIjp7InNob3dUaXRsZUJhciI6ZmFsc2V9LCJwYXJhbXMiOiI/ZmVhdHVyZXR5cGU9Y29tbW9uX21pbmkmb3Blbl9zY3JlZW49YWFtJnB1bHNlX3NvdXJjZT1hbmRyb2lkX2ZhbGxiYWNrIn0=";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String NEARBY_ADDMONEY_FEATURE_TYPE_delegate$lambda$11() {
        return "nearbyAddMoney";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String WALLET_FEATURE_TYPE_ADD_MONEY_delegate$lambda$8() {
        return "add_money";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String WALLET_FEATURE_TYPE_BANK_LANDING_delegate$lambda$10() {
        return "bank_landing";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String WALLET_TAB_delegate$lambda$0() {
        return "wallet";
    }

    public final String getADD_MONEY_GIFT_PAYTM_CASH() {
        return (String) ADD_MONEY_GIFT_PAYTM_CASH.getValue();
    }

    public final String getADD_MONEY_WALLET() {
        return (String) ADD_MONEY_WALLET.getValue();
    }

    public final String getADD_MONEY_WALLET_STATEMENT_FEATURE_TYPE() {
        return (String) ADD_MONEY_WALLET_STATEMENT_FEATURE_TYPE.getValue();
    }

    public final String getADD_MONEY_WALLET_WITHOUT_AMOUNT() {
        return (String) ADD_MONEY_WALLET_WITHOUT_AMOUNT.getValue();
    }

    public final String getAM_H5_AAM_DEEP_LINK() {
        return (String) AM_H5_AAM_DEEP_LINK.getValue();
    }

    public final String getAM_H5_AAM_DEFAULT_DEEP_LINK() {
        return (String) AM_H5_AAM_DEFAULT_DEEP_LINK.getValue();
    }

    public final String getAM_H5_AAM_ULTIMATE_DEEP_LINK() {
        return (String) AM_H5_AAM_ULTIMATE_DEEP_LINK.getValue();
    }

    public final String getAM_H5_AAM_ULTIMATE_DEFAULT_DEEP_LINK() {
        return (String) AM_H5_AAM_ULTIMATE_DEFAULT_DEEP_LINK.getValue();
    }

    public final String getGV_TAB() {
        return (String) GV_TAB.getValue();
    }

    public final String getNEARBY_ADDMONEY_FEATURE_TYPE() {
        return (String) NEARBY_ADDMONEY_FEATURE_TYPE.getValue();
    }

    public final String getWALLET_FEATURE_TYPE_ADD_MONEY() {
        return (String) WALLET_FEATURE_TYPE_ADD_MONEY.getValue();
    }

    public final String getWALLET_FEATURE_TYPE_BANK_LANDING() {
        return (String) WALLET_FEATURE_TYPE_BANK_LANDING.getValue();
    }

    public final String getWALLET_FEATURE_TYPE_UNIVERSAL_ADD_MONEY() {
        return (String) WALLET_FEATURE_TYPE_UNIVERSAL_ADD_MONEY.getValue();
    }

    public final String getWALLET_TAB() {
        return (String) WALLET_TAB.getValue();
    }
}
