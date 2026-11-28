package com.paytmbank.walletnew.walletforMT;

import Ac.RFQ3AA8;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import com.paytmbank.walletnew.walletforMT.WalletAPIConstant;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\bS\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u001b\u0010\r\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u000e\u0010\u0007R\u001b\u0010\u0010\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\t\u001a\u0004\b\u0011\u0010\u0007R\u001b\u0010\u0013\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\t\u001a\u0004\b\u0014\u0010\u0007R\u001b\u0010\u0016\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\t\u001a\u0004\b\u0017\u0010\u0007R\u001b\u0010\u0019\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\t\u001a\u0004\b\u001a\u0010\u0007R\u001b\u0010\u001c\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\t\u001a\u0004\b\u001d\u0010\u0007R\u001b\u0010\u001f\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\t\u001a\u0004\b \u0010\u0007R\u001b\u0010\"\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\t\u001a\u0004\b#\u0010\u0007R\u001b\u0010%\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\t\u001a\u0004\b&\u0010\u0007R\u001b\u0010(\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\t\u001a\u0004\b)\u0010\u0007R\u001b\u0010+\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b-\u0010\t\u001a\u0004\b,\u0010\u0007R\u001b\u0010.\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b0\u0010\t\u001a\u0004\b/\u0010\u0007R\u001b\u00101\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b3\u0010\t\u001a\u0004\b2\u0010\u0007R\u001b\u00104\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b6\u0010\t\u001a\u0004\b5\u0010\u0007R\u001b\u00107\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b9\u0010\t\u001a\u0004\b8\u0010\u0007R\u001b\u0010:\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b<\u0010\t\u001a\u0004\b;\u0010\u0007R\u001b\u0010=\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b?\u0010\t\u001a\u0004\b>\u0010\u0007R\u001b\u0010@\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bB\u0010\t\u001a\u0004\bA\u0010\u0007R\u001b\u0010C\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bE\u0010\t\u001a\u0004\bD\u0010\u0007R\u001b\u0010F\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bH\u0010\t\u001a\u0004\bG\u0010\u0007R\u001b\u0010I\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bK\u0010\t\u001a\u0004\bJ\u0010\u0007R\u001b\u0010L\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bN\u0010\t\u001a\u0004\bM\u0010\u0007R\u001b\u0010O\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010\t\u001a\u0004\bP\u0010\u0007R\u001b\u0010R\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bT\u0010\t\u001a\u0004\bS\u0010\u0007R\u001b\u0010U\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bW\u0010\t\u001a\u0004\bV\u0010\u0007¨\u0006X"}, d2 = {"Lcom/paytmbank/walletnew/walletforMT/WalletAPIConstant;", "", "<init>", "()V", "X_KEY", "", "getX_KEY", "()Ljava/lang/String;", "X_KEY$delegate", "Lkotlin/Lazy;", "INIT_VECTOR", "getINIT_VECTOR", "INIT_VECTOR$delegate", SFMiYa.ORDER_SUMMARY_P2P_TRANSFER, "getP2P_TRANSFER", "P2P_TRANSFER$delegate", SFMiYa.RTB_FILTERED_USER_TXN_HISTORY, "getFILTERED_USER_TXN_HISTORY", "FILTERED_USER_TXN_HISTORY$delegate", "VALUE_IPADDRESS", "getVALUE_IPADDRESS", "VALUE_IPADDRESS$delegate", "GET_USER_DETAILS", "getGET_USER_DETAILS", "GET_USER_DETAILS$delegate", "VALUE_PLATFORM", "getVALUE_PLATFORM", "VALUE_PLATFORM$delegate", "TWO_FA_REQUIRED", "getTWO_FA_REQUIRED", "TWO_FA_REQUIRED$delegate", "IS_TO_VERIFY", "getIS_TO_VERIFY", "IS_TO_VERIFY$delegate", "IS_LIMIT_APPLICABLE", "getIS_LIMIT_APPLICABLE", "IS_LIMIT_APPLICABLE$delegate", "PAYEE_PHONE_NUMBER", "getPAYEE_PHONE_NUMBER", "PAYEE_PHONE_NUMBER$delegate", "PC_FAIL", "getPC_FAIL", "PC_FAIL$delegate", RFQ3AA8.GTM_KEY_AMOUNT, "getAMOUNT", "AMOUNT$delegate", "CURRENCY_CODE", "getCURRENCY_CODE", "CURRENCY_CODE$delegate", "COMMENT", "getCOMMENT", "COMMENT$delegate", "MODE", "getMODE", "MODE$delegate", "SKIP_2FA_IN_FALLBACK_P2P_FLOW", "getSKIP_2FA_IN_FALLBACK_P2P_FLOW", "SKIP_2FA_IN_FALLBACK_P2P_FLOW$delegate", CJRPGTransactionRequestUtils.TOKEN_TYPE, "getTOKEN_TYPE", "TOKEN_TYPE$delegate", "OAUTH", "getOAUTH", "OAUTH$delegate", "PROFILE", "getPROFILE", "PROFILE$delegate", "STAGING", "getSTAGING", "STAGING$delegate", "PASSCODE_TOKEN", "getPASSCODE_TOKEN", "PASSCODE_TOKEN$delegate", "IS_DETAIL_INFO", "getIS_DETAIL_INFO", "IS_DETAIL_INFO$delegate", "USER_WALLET_FREEZE_DETAIL_REQUIRED", "getUSER_WALLET_FREEZE_DETAIL_REQUIRED", "USER_WALLET_FREEZE_DETAIL_REQUIRED$delegate", "IS_2FA_DETAILS_REQUIRED", "getIS_2FA_DETAILS_REQUIRED", "IS_2FA_DETAILS_REQUIRED$delegate", "TXN_TYPE", "getTXN_TYPE", "TXN_TYPE$delegate", "COMPUTE_ADDABLE_AMOUNT", "getCOMPUTE_ADDABLE_AMOUNT", "COMPUTE_ADDABLE_AMOUNT$delegate", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WalletAPIConstant {
    public static final WalletAPIConstant INSTANCE = new WalletAPIConstant();

    /* JADX INFO: renamed from: X_KEY$delegate, reason: from kotlin metadata */
    private static final Lazy X_KEY = LazyKt.lazy(new Function0() { // from class: s9.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WalletAPIConstant.X_KEY_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: INIT_VECTOR$delegate, reason: from kotlin metadata */
    private static final Lazy INIT_VECTOR = LazyKt.lazy(new Function0() { // from class: s9.RFQ3AA8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WalletAPIConstant.INIT_VECTOR_delegate$lambda$1();
        }
    });

    /* JADX INFO: renamed from: P2P_TRANSFER$delegate, reason: from kotlin metadata */
    private static final Lazy P2P_TRANSFER = LazyKt.lazy(new Function0() { // from class: s9.Lx1jI
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return p497q7.SFMiYa.ORDER_SUMMARY_P2P_TRANSFER;
        }
    });

    /* JADX INFO: renamed from: FILTERED_USER_TXN_HISTORY$delegate, reason: from kotlin metadata */
    private static final Lazy FILTERED_USER_TXN_HISTORY = LazyKt.lazy(new Function0() { // from class: s9.VVpVRy
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return p497q7.SFMiYa.RTB_FILTERED_USER_TXN_HISTORY;
        }
    });

    /* JADX INFO: renamed from: VALUE_IPADDRESS$delegate, reason: from kotlin metadata */
    private static final Lazy VALUE_IPADDRESS = LazyKt.lazy(new Function0() { // from class: s9.SFMiYa
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CJRWalletConstants.WALLET_IP_ADDRESS_VALUE;
        }
    });

    /* JADX INFO: renamed from: GET_USER_DETAILS$delegate, reason: from kotlin metadata */
    private static final Lazy GET_USER_DETAILS = LazyKt.lazy(new Function0() { // from class: s9.U080F
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WalletAPIConstant.GET_USER_DETAILS_delegate$lambda$5();
        }
    });

    /* JADX INFO: renamed from: VALUE_PLATFORM$delegate, reason: from kotlin metadata */
    private static final Lazy VALUE_PLATFORM = LazyKt.lazy(new Function0() { // from class: s9.VI3TfJlk
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WalletAPIConstant.VALUE_PLATFORM_delegate$lambda$6();
        }
    });

    /* JADX INFO: renamed from: TWO_FA_REQUIRED$delegate, reason: from kotlin metadata */
    private static final Lazy TWO_FA_REQUIRED = LazyKt.lazy(new Function0() { // from class: s9.Gyx10a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WalletAPIConstant.TWO_FA_REQUIRED_delegate$lambda$7();
        }
    });

    /* JADX INFO: renamed from: IS_TO_VERIFY$delegate, reason: from kotlin metadata */
    private static final Lazy IS_TO_VERIFY = LazyKt.lazy(new Function0() { // from class: s9.NUIvmoc
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WalletAPIConstant.IS_TO_VERIFY_delegate$lambda$8();
        }
    });

    /* JADX INFO: renamed from: IS_LIMIT_APPLICABLE$delegate, reason: from kotlin metadata */
    private static final Lazy IS_LIMIT_APPLICABLE = LazyKt.lazy(new Function0() { // from class: s9.O5Z56VT6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WalletAPIConstant.IS_LIMIT_APPLICABLE_delegate$lambda$9();
        }
    });

    /* JADX INFO: renamed from: PAYEE_PHONE_NUMBER$delegate, reason: from kotlin metadata */
    private static final Lazy PAYEE_PHONE_NUMBER = LazyKt.lazy(new Function0() { // from class: s9.Bv3FS
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WalletAPIConstant.PAYEE_PHONE_NUMBER_delegate$lambda$10();
        }
    });

    /* JADX INFO: renamed from: PC_FAIL$delegate, reason: from kotlin metadata */
    private static final Lazy PC_FAIL = LazyKt.lazy(new Function0() { // from class: s9.AXWzg4r
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WalletAPIConstant.PC_FAIL_delegate$lambda$11();
        }
    });

    /* JADX INFO: renamed from: AMOUNT$delegate, reason: from kotlin metadata */
    private static final Lazy AMOUNT = LazyKt.lazy(new Function0() { // from class: s9.JmXmcSi
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WalletAPIConstant.AMOUNT_delegate$lambda$12();
        }
    });

    /* JADX INFO: renamed from: CURRENCY_CODE$delegate, reason: from kotlin metadata */
    private static final Lazy CURRENCY_CODE = LazyKt.lazy(new Function0() { // from class: s9.Jg4Z0Io9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WalletAPIConstant.CURRENCY_CODE_delegate$lambda$13();
        }
    });

    /* JADX INFO: renamed from: COMMENT$delegate, reason: from kotlin metadata */
    private static final Lazy COMMENT = LazyKt.lazy(new Function0() { // from class: s9.XR9Xco
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WalletAPIConstant.COMMENT_delegate$lambda$14();
        }
    });

    /* JADX INFO: renamed from: MODE$delegate, reason: from kotlin metadata */
    private static final Lazy MODE = LazyKt.lazy(new Function0() { // from class: s9.H8UuVVi
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WalletAPIConstant.MODE_delegate$lambda$15();
        }
    });

    /* JADX INFO: renamed from: SKIP_2FA_IN_FALLBACK_P2P_FLOW$delegate, reason: from kotlin metadata */
    private static final Lazy SKIP_2FA_IN_FALLBACK_P2P_FLOW = LazyKt.lazy(new Function0() { // from class: s9.LksRT6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WalletAPIConstant.SKIP_2FA_IN_FALLBACK_P2P_FLOW_delegate$lambda$16();
        }
    });

    /* JADX INFO: renamed from: TOKEN_TYPE$delegate, reason: from kotlin metadata */
    private static final Lazy TOKEN_TYPE = LazyKt.lazy(new Function0() { // from class: s9.RkdvoZ
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WalletAPIConstant.TOKEN_TYPE_delegate$lambda$17();
        }
    });

    /* JADX INFO: renamed from: OAUTH$delegate, reason: from kotlin metadata */
    private static final Lazy OAUTH = LazyKt.lazy(new Function0() { // from class: s9.IMpOqqn
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WalletAPIConstant.OAUTH_delegate$lambda$18();
        }
    });

    /* JADX INFO: renamed from: PROFILE$delegate, reason: from kotlin metadata */
    private static final Lazy PROFILE = LazyKt.lazy(new Function0() { // from class: s9.AAnYcst
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WalletAPIConstant.PROFILE_delegate$lambda$19();
        }
    });

    /* JADX INFO: renamed from: STAGING$delegate, reason: from kotlin metadata */
    private static final Lazy STAGING = LazyKt.lazy(new Function0() { // from class: s9.LNd998w
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SDKConstants.KEY_STAGING_API;
        }
    });

    /* JADX INFO: renamed from: PASSCODE_TOKEN$delegate, reason: from kotlin metadata */
    private static final Lazy PASSCODE_TOKEN = LazyKt.lazy(new Function0() { // from class: s9.N1vNRFSd
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SDKConstants.PASSCODE_TOKEN;
        }
    });

    /* JADX INFO: renamed from: IS_DETAIL_INFO$delegate, reason: from kotlin metadata */
    private static final Lazy IS_DETAIL_INFO = LazyKt.lazy(new Function0() { // from class: s9.XbU7b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WalletAPIConstant.IS_DETAIL_INFO_delegate$lambda$22();
        }
    });

    /* JADX INFO: renamed from: USER_WALLET_FREEZE_DETAIL_REQUIRED$delegate, reason: from kotlin metadata */
    private static final Lazy USER_WALLET_FREEZE_DETAIL_REQUIRED = LazyKt.lazy(new Function0() { // from class: s9.W7Cnq5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WalletAPIConstant.USER_WALLET_FREEZE_DETAIL_REQUIRED_delegate$lambda$23();
        }
    });

    /* JADX INFO: renamed from: IS_2FA_DETAILS_REQUIRED$delegate, reason: from kotlin metadata */
    private static final Lazy IS_2FA_DETAILS_REQUIRED = LazyKt.lazy(new Function0() { // from class: s9.GU39Hcg
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WalletAPIConstant.IS_2FA_DETAILS_REQUIRED_delegate$lambda$24();
        }
    });

    /* JADX INFO: renamed from: TXN_TYPE$delegate, reason: from kotlin metadata */
    private static final Lazy TXN_TYPE = LazyKt.lazy(new Function0() { // from class: s9.HicDZW
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WalletAPIConstant.TXN_TYPE_delegate$lambda$25();
        }
    });

    /* JADX INFO: renamed from: COMPUTE_ADDABLE_AMOUNT$delegate, reason: from kotlin metadata */
    private static final Lazy COMPUTE_ADDABLE_AMOUNT = LazyKt.lazy(new Function0() { // from class: s9.JQAVH
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WalletAPIConstant.COMPUTE_ADDABLE_AMOUNT_delegate$lambda$26();
        }
    });

    private WalletAPIConstant() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AMOUNT_delegate$lambda$12() {
        return "amount";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String COMMENT_delegate$lambda$14() {
        return "comment";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String COMPUTE_ADDABLE_AMOUNT_delegate$lambda$26() {
        return "computeAddableAmount";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String CURRENCY_CODE_delegate$lambda$13() {
        return "currencyCode";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String GET_USER_DETAILS_delegate$lambda$5() {
        return "GET_USER_DETAILS";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String INIT_VECTOR_delegate$lambda$1() {
        return "x-initvector";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String IS_2FA_DETAILS_REQUIRED_delegate$lambda$24() {
        return "is2faDetailsRequired";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String IS_DETAIL_INFO_delegate$lambda$22() {
        return "isDetailInfo";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String IS_LIMIT_APPLICABLE_delegate$lambda$9() {
        return "isLimitApplicable";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String IS_TO_VERIFY_delegate$lambda$8() {
        return "isToVerify";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String MODE_delegate$lambda$15() {
        return "mode";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String OAUTH_delegate$lambda$18() {
        return "OAUTH";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PAYEE_PHONE_NUMBER_delegate$lambda$10() {
        return "payeePhoneNumber";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PC_FAIL_delegate$lambda$11() {
        return "pcFail";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PROFILE_delegate$lambda$19() {
        return "profile";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SKIP_2FA_IN_FALLBACK_P2P_FLOW_delegate$lambda$16() {
        return "skip2FAInFallBackP2PFlow";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String TOKEN_TYPE_delegate$lambda$17() {
        return "tokentype";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String TWO_FA_REQUIRED_delegate$lambda$7() {
        return "twoFaRequired";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String TXN_TYPE_delegate$lambda$25() {
        return "txnType";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String USER_WALLET_FREEZE_DETAIL_REQUIRED_delegate$lambda$23() {
        return "userWalletFreezeDetailsRequired";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String VALUE_PLATFORM_delegate$lambda$6() {
        return "PayTM";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String X_KEY_delegate$lambda$0() {
        return "x-key";
    }

    public final String getAMOUNT() {
        return (String) AMOUNT.getValue();
    }

    public final String getCOMMENT() {
        return (String) COMMENT.getValue();
    }

    public final String getCOMPUTE_ADDABLE_AMOUNT() {
        return (String) COMPUTE_ADDABLE_AMOUNT.getValue();
    }

    public final String getCURRENCY_CODE() {
        return (String) CURRENCY_CODE.getValue();
    }

    public final String getFILTERED_USER_TXN_HISTORY() {
        return (String) FILTERED_USER_TXN_HISTORY.getValue();
    }

    public final String getGET_USER_DETAILS() {
        return (String) GET_USER_DETAILS.getValue();
    }

    public final String getINIT_VECTOR() {
        return (String) INIT_VECTOR.getValue();
    }

    public final String getIS_2FA_DETAILS_REQUIRED() {
        return (String) IS_2FA_DETAILS_REQUIRED.getValue();
    }

    public final String getIS_DETAIL_INFO() {
        return (String) IS_DETAIL_INFO.getValue();
    }

    public final String getIS_LIMIT_APPLICABLE() {
        return (String) IS_LIMIT_APPLICABLE.getValue();
    }

    public final String getIS_TO_VERIFY() {
        return (String) IS_TO_VERIFY.getValue();
    }

    public final String getMODE() {
        return (String) MODE.getValue();
    }

    public final String getOAUTH() {
        return (String) OAUTH.getValue();
    }

    public final String getP2P_TRANSFER() {
        return (String) P2P_TRANSFER.getValue();
    }

    public final String getPASSCODE_TOKEN() {
        return (String) PASSCODE_TOKEN.getValue();
    }

    public final String getPAYEE_PHONE_NUMBER() {
        return (String) PAYEE_PHONE_NUMBER.getValue();
    }

    public final String getPC_FAIL() {
        return (String) PC_FAIL.getValue();
    }

    public final String getPROFILE() {
        return (String) PROFILE.getValue();
    }

    public final String getSKIP_2FA_IN_FALLBACK_P2P_FLOW() {
        return (String) SKIP_2FA_IN_FALLBACK_P2P_FLOW.getValue();
    }

    public final String getSTAGING() {
        return (String) STAGING.getValue();
    }

    public final String getTOKEN_TYPE() {
        return (String) TOKEN_TYPE.getValue();
    }

    public final String getTWO_FA_REQUIRED() {
        return (String) TWO_FA_REQUIRED.getValue();
    }

    public final String getTXN_TYPE() {
        return (String) TXN_TYPE.getValue();
    }

    public final String getUSER_WALLET_FREEZE_DETAIL_REQUIRED() {
        return (String) USER_WALLET_FREEZE_DETAIL_REQUIRED.getValue();
    }

    public final String getVALUE_IPADDRESS() {
        return (String) VALUE_IPADDRESS.getValue();
    }

    public final String getVALUE_PLATFORM() {
        return (String) VALUE_PLATFORM.getValue();
    }

    public final String getX_KEY() {
        return (String) X_KEY.getValue();
    }
}
