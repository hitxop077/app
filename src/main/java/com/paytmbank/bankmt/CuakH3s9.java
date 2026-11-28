package com.paytmbank.bankmt;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class CuakH3s9 {
    public static final CuakH3s9 eszJ2B0a = new CuakH3s9();
    public static final Lazy aXYSYCVY = LazyKt.lazy(new Function0() { // from class: com.paytmbank.bankmt.ZQB7k
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CuakH3s9.dUI84();
        }
    });
    public static final Lazy eLbhX59K = LazyKt.lazy(new Function0() { // from class: com.paytmbank.bankmt.AL02fFI
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CuakH3s9.uYRSwDm();
        }
    });
    public static final Lazy zDWsfFRp = LazyKt.lazy(new Function0() { // from class: com.paytmbank.bankmt.VX4rr
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CuakH3s9.eszJ2B0a();
        }
    });
    public static final Lazy ivfTYNl = LazyKt.lazy(new Function0() { // from class: com.paytmbank.bankmt.ZnYtB8l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CuakH3s9.q1ORKN();
        }
    });
    public static final Lazy osx7Pl0E = LazyKt.lazy(new Function0() { // from class: com.paytmbank.bankmt.DrXCNOo9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CuakH3s9.oZ7qYn();
        }
    });
    public static final Lazy dUI84 = LazyKt.lazy(new Function0() { // from class: com.paytmbank.bankmt.B7egvu
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CuakH3s9.eLbhX59K();
        }
    });
    public static final Lazy oZ7qYn = LazyKt.lazy(new Function0() { // from class: com.paytmbank.bankmt.Db8eU7XV
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CuakH3s9.yxejkub();
        }
    });
    public static final Lazy rjljd6i = LazyKt.lazy(new Function0() { // from class: com.paytmbank.bankmt.TPlO3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CuakH3s9.uTIfLNK0();
        }
    });
    public static final Lazy zPJpxWz = LazyKt.lazy(new Function0() { // from class: com.paytmbank.bankmt.Q5YIo
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CuakH3s9.ivfTYNl();
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[MY3jR.values().length];
            try {
                iArr[MY3jR.GET_CUSTOMER_DETAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MY3jR.WALLET_LIMIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MY3jR.CHECK_USER_BALANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MY3jR.SEND_MONEY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        GET_CUSTOMER_DETAIL,
        WALLET_LIMIT,
        CHECK_USER_BALANCE,
        SEND_MONEY;


        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ EnumEntries f977f = EnumEntriesKt.enumEntries(a());
    }

    public static final String dUI84() {
        return "{\"GE_2\": \"Something went wrong. Please try again.\",\"OEC_1014\": \"The receiver doesn't have a Paytm Payments Bank wallet.\",\"GE_1006\": \"We could not get the requested details. Please try again.\",\"GE_1010\": \"We could not get the requested details. Please try again.\",\"OEC_1046\": \"Something went wrong. Please try again.\"}";
    }

    public static final String eLbhX59K() {
        return "android_bankMt_check_user_balance_error_codes_mapper";
    }

    public static final String eszJ2B0a() {
        return "{\"404\": \"You don't have a Paytm Payments Bank wallet.\",\"AM_1001\": \"Something went wrong. Please try again.\",\"GE_001\": \"Something went wrong. Please try again.\",\"CB_001\": \"Something went wrong. Please try again.\",\"400\": \"Something went wrong. Please try again.\"}";
    }

    public static final String ivfTYNl() {
        return "Something went wrong";
    }

    public static final String oZ7qYn() {
        return "android_bankMt_customer_details_error_codes_mapper";
    }

    public static final String q1ORKN() {
        return "{\"RWL_1001\": \"The receiver can't accept this amount in their wallet. Please try a smaller amount.\",\"RWL_3002\": \"The receiver doesn't have a Paytm Payments Bank wallet.\",\"RWL_2001\": \"This transaction isn't allowed as you'll exceed the debit transaction amount limit for your wallet.\",\"RWL_1000\": \"The receiver can't accept this amount in their wallet. Please try a smaller amount.\",\"RWL_0002\": \"This transaction isn't allowed as you've hit the debit transaction limit for your wallet.\",\"AL_0001\": \"You can't transfer an amount more than the configured monthly limit for this beneficiary.\",\"AL_0002\": \"You can't perform more number of transactions than the configured monthly limit for this beneficiary.\",\"P2P_1024\": \"The receiver doesn't have a Paytm Payments Bank wallet. Please ask them to register using their mobile number to receive money.\",\"RWL_0008\": \"The receiver can't accept money in their wallet.\",\"WA_1010\": \"You don't have an active wallet.\",\"P2P_1032\": \"The receiver can't accept money in their wallet.\",\"AL_0006\": \"You can't transfer an amount more than the configured monthly limit for a non-beneficiary.\",\"UDL_0006\": \"Daily limit for total amount of Send Money transactions will exceed. Please update limits in Wallet Settings and retry.\",\"UDL_0007\": \"Daily limit for number of Send Money transactions will exceed. Please update limits in Wallet Settings and retry.\",\"UDL_0008\": \"Monthly limit for total amount of Send Money transactions will exceed. Please update limits in Wallet Settings and retry.\",\"UDL_0009\": \"Monthly limit for number of Send Money transactions will exceed. Please update limits in Wallet Settings and retry.\",\"RWL_0016\": \"The receiver can't accept money in their wallet.\"}";
    }

    public static final String uTIfLNK0() {
        return "android_bankMt_send_money_error_codes_mapper";
    }

    public static final String uYRSwDm() {
        return "{\"RWL_1001\": \"The receiver can't accept this amount in their wallet. Please try a smaller amount.\",\"P2P_1032\": \"The receiver can't accept money in their wallet.\",\"RWL_3002\": \"The receiver doesn't have a Paytm Payments Bank wallet.\",\"RWL_2001\": \"This transaction isn't allowed as you'll exceed the debit transaction amount limit for your wallet.\",\"RWL_1000\": \"The receiver can't accept this amount in their wallet. Please try a smaller amount.\",\"RWL_3005\": \"This transaction isn't allowed. Please complete your KYC on wallet homepage to avail this service.\",\"RWL_0002\": \"This transaction isn't allowed as you've hit the debit transaction limit for your wallet.\",\"RWL_0004\": \"This transaction isn't allowed as you've hit the transaction limit for your wallet.\",\"RWL_0005\": \"This transaction isn't allowed as you'll exceed the transaction amount limit for your wallet.\",\"RWL_0006\": \"This transaction isn't allowed as you've hit the transaction limit for your wallet.\",\"RWL_0008\": \"The receiver can't accept money in their wallet.\",\"AL_0001\": \"You can't transfer an amount more than the configured monthly limit for this beneficiary.\",\"AL_0002\": \"You can't perform more number of transactions than the configured monthly limit for this beneficiary.\",\"AL_0006\": \"You can't transfer an amount more than the configured monthly limit for a non-beneficiary.\",\"UDL_0006\": \"Daily limit for total amount of Send Money transactions will exceed. Please update limits in Wallet Settings and retry.\",\"UDL_0007\": \"Daily limit for number of Send Money transactions will exceed. Please update limits in Wallet Settings and retry.\",\"UDL_0008\": \"Monthly limit for total amount of Send Money transactions will exceed. Please update limits in Wallet Settings and retry.\",\"UDL_0009\": \"Monthly limit for number of Send Money transactions will exceed. Please update limits in Wallet Settings and retry.\",\"UDL_0010\": \"Daily limit for total amount of Bank transfers will exceed. Please update limits in Wallet Settings and retry.\",\"UDL_0011\": \"Daily limit for number of Transfer to Bank transactions will exceed. Please update limits in Wallet Settings and retry.\",\"UDL_0012\": \"Monthly limit for total amount of Bank transfers will exceed. Please update limits in Wallet Settings and retry.\",\"UDL_0013\": \"Monthly limit for number of Transfer to Bank transactions will exceed. Please update limits in Wallet Settings and retry.\",\"UDL_0014\": \"Daily limit for total amount of Payment to Merchant transactions will exceed. Please update limits in Wallet Settings and retry.\",\"UDL_0015\": \"Daily limit for number of Payment to Merchant transactions will exceed. Please update limits in Wallet Settings and retry.\",\"UDL_0016\": \"Monthly limit for total amount of Payment to Merchant transactions will exceed. Please update limits in Wallet Settings and retry.\",\"UDL_0017\": \"Monthly limit for number of Payment to Merchant transactions will exceed. Please update limits in Wallet Settings and retry.\",\"OEC_1023\": \"The receiver doesn't have an active Paytm Payments Bank wallet.\",\"RWL_0016\": \"Your wallet is inactive. Kindly complete reactivation journey on wallet homepage and retry.\"}";
    }

    public static final String yxejkub() {
        return "android_bankMt_wallet_limit_error_codes_mapper";
    }

    public final String aXYSYCVY(String str, MY3jR mY3jR, String str2) {
        String strRjljd6i;
        int i10 = AAnYcst.eszJ2B0a[mY3jR.ordinal()];
        if (i10 == 1) {
            strRjljd6i = rjljd6i();
        } else if (i10 == 2) {
            strRjljd6i = qLLw0g();
        } else if (i10 == 3) {
            strRjljd6i = osx7Pl0E();
        } else {
            if (i10 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            strRjljd6i = zPJpxWz();
        }
        JSONObject jSONObject = strRjljd6i != null ? new JSONObject(strRjljd6i) : null;
        String strOptString = jSONObject != null ? jSONObject.optString(str) : null;
        return (strOptString == null || strOptString.length() == 0) ? str2 : strOptString;
    }

    public final String osx7Pl0E() {
        return (String) zDWsfFRp.getValue();
    }

    public final String qLLw0g() {
        return (String) eLbhX59K.getValue();
    }

    public final String rjljd6i() {
        return (String) aXYSYCVY.getValue();
    }

    public final String zDWsfFRp(String str, MY3jR api, String beErrorMessage) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(beErrorMessage, "beErrorMessage");
        return aXYSYCVY(str, api, beErrorMessage);
    }

    public final String zPJpxWz() {
        return (String) ivfTYNl.getValue();
    }
}
