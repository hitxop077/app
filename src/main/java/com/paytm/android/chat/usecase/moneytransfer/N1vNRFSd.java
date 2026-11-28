package com.paytm.android.chat.usecase.moneytransfer;

import android.content.Context;
import java.util.HashMap;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatUserType;
import net.one97.paytm.common.entity.chat.moneytransfer.MTPaymentTransactionMode;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKTransferDetail;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class N1vNRFSd implements LNd998w {
    public final com.paytm.android.chat.AAnYcst eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[ChatUserType.values().length];
            try {
                iArr[ChatUserType.VPA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ChatUserType.BANK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ChatUserType.CUSTOMER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ChatUserType.MERCHANT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ChatUserType.MOBILE_NUMBER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            eszJ2B0a = iArr;
        }
    }

    public N1vNRFSd(com.paytm.android.chat.AAnYcst communicator) {
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        this.eszJ2B0a = communicator;
    }

    @Override // com.paytm.android.chat.usecase.moneytransfer.LNd998w
    public Triple aXYSYCVY(Context context, QLaNltKD scope, MTSDKTransferDetail transferDetails, HashMap map, boolean z10) {
        Pair pair;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(transferDetails, "transferDetails");
        int transferMode = transferDetails.getTransferMode();
        if (transferMode == 1) {
            pair = TuplesKt.to(ChatUserType.CUSTOMER, transferDetails.getCustomerId());
        } else if (transferMode == 2) {
            pair = TuplesKt.to(ChatUserType.BANK, transferDetails.getAccRefId());
        } else if (transferMode == 3) {
            pair = TuplesKt.to(ChatUserType.MOBILE_NUMBER, transferDetails.getMobileNumber());
        } else if (transferMode == 4) {
            pair = TuplesKt.to(ChatUserType.VPA, transferDetails.getVpa());
        } else {
            if (transferMode != 5) {
                throw new IllegalStateException("Cannot generate type and identifier with transfer mode " + transferDetails.getTransferMode());
            }
            pair = TuplesKt.to(ChatUserType.MERCHANT, transferDetails.getMerchantId());
        }
        ChatUserType chatUserType = (ChatUserType) pair.component1();
        String str = (String) pair.component2();
        Objects.toString(chatUserType);
        if (str != null) {
            return new Triple(this.eszJ2B0a.jdF33N(scope, eLbhX59K(chatUserType, str, transferDetails.getUserType(), z10), map, z10), chatUserType, str);
        }
        throw new IllegalStateException("Identifier is null for type " + chatUserType);
    }

    public final MTPaymentTransactionMode eLbhX59K(ChatUserType chatUserType, String str, String str2, boolean z10) {
        int i10 = MY3jR.eszJ2B0a[chatUserType.ordinal()];
        if (i10 == 1) {
            return new MTPaymentTransactionMode.VPA(str, z10, str2);
        }
        if (i10 == 2) {
            return new MTPaymentTransactionMode.BankAccountWithAccRefId(str, str2);
        }
        if (i10 == 3) {
            return new MTPaymentTransactionMode.CustomerID(str, str2);
        }
        if (i10 == 4) {
            return new MTPaymentTransactionMode.Merchant(str);
        }
        if (i10 == 5) {
            return new MTPaymentTransactionMode.MobileNumber(str, str2);
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.paytm.android.chat.usecase.moneytransfer.LNd998w
    public Triple eszJ2B0a(Context context, QLaNltKD scope, ChatUserType type, String identifier, String str, HashMap map, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Objects.toString(type);
        return new Triple(this.eszJ2B0a.jdF33N(scope, eLbhX59K(type, identifier, str, z10), map, z10), type, identifier);
    }
}
