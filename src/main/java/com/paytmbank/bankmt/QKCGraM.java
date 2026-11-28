package com.paytmbank.bankmt;

import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.oauth.utils.Oyh.RMYshdd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class QKCGraM {

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[S104V.values().length];
            try {
                iArr[S104V.PROCESSING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[S104V.PENDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[S104V.DEEMED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[S104V.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
        }
    }

    public static final CharSequence eLbhX59K(String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return StringsKt.capitalize(it2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0021, code lost:
    
        if (r4.equals("TXN_SUCCESS") == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
    
        if (r4.equals("PENDING") == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
    
        if (r4.equals("FAILURE") == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0038, code lost:
    
        return com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus.FAILURE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003f, code lost:
    
        if (r4.equals("SUCCESS") == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0044, code lost:
    
        return com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus.SUCCESS;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004b, code lost:
    
        if (r4.equals(com.paytm.android.chat.bean.jsonbean.TxNotifyData.PAYMENT_STATUS_TXN_PENDING) == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x006d, code lost:
    
        r4 = com.paytmbank.bankmt.QKCGraM.MY3jR.eszJ2B0a[r5.ordinal()];
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0075, code lost:
    
        if (r4 == 1) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0077, code lost:
    
        if (r4 == 2) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0079, code lost:
    
        if (r4 == 3) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x007d, code lost:
    
        return com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus.DEEMED;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0080, code lost:
    
        return com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus.DEEMED;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0083, code lost:
    
        return com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus.PENDING;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0086, code lost:
    
        return com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus.PROCESSING;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        if (r4.equals("TXN_FAILURE") == false) goto L28;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus eszJ2B0a(java.lang.String r4, com.paytmbank.bankmt.S104V r5) {
        /*
            java.lang.String r0 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            if (r4 == 0) goto L87
            int r0 = r4.hashCode()
            r1 = 3
            r2 = 2
            r3 = 1
            switch(r0) {
                case -1882253182: goto L45;
                case -1149187101: goto L39;
                case -368591510: goto L2d;
                case 35394935: goto L24;
                case 1228132078: goto L1b;
                case 2008727669: goto L12;
                default: goto L11;
            }
        L11:
            goto L4d
        L12:
            java.lang.String r0 = "TXN_FAILURE"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L36
            goto L4d
        L1b:
            java.lang.String r0 = "TXN_SUCCESS"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L42
            goto L4d
        L24:
            java.lang.String r0 = "PENDING"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L6d
            goto L4d
        L2d:
            java.lang.String r0 = "FAILURE"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L36
            goto L4d
        L36:
            com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus r4 = com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus.FAILURE
            return r4
        L39:
            java.lang.String r0 = "SUCCESS"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L42
            goto L4d
        L42:
            com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus r4 = com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus.SUCCESS
            return r4
        L45:
            java.lang.String r0 = "TXN_PENDING"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L6d
        L4d:
            int[] r4 = com.paytmbank.bankmt.QKCGraM.MY3jR.eszJ2B0a
            int r5 = r5.ordinal()
            r4 = r4[r5]
            if (r4 == r3) goto L6a
            if (r4 == r2) goto L67
            if (r4 == r1) goto L64
            r5 = 4
            if (r4 == r5) goto L61
            com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus r4 = com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus.FAILURE
            return r4
        L61:
            com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus r4 = com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus.FAILURE
            return r4
        L64:
            com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus r4 = com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus.DEEMED
            return r4
        L67:
            com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus r4 = com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus.PENDING
            return r4
        L6a:
            com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus r4 = com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus.PROCESSING
            return r4
        L6d:
            int[] r4 = com.paytmbank.bankmt.QKCGraM.MY3jR.eszJ2B0a
            int r5 = r5.ordinal()
            r4 = r4[r5]
            if (r4 == r3) goto L84
            if (r4 == r2) goto L81
            if (r4 == r1) goto L7e
            com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus r4 = com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus.DEEMED
            return r4
        L7e:
            com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus r4 = com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus.DEEMED
            return r4
        L81:
            com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus r4 = com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus.PENDING
            return r4
        L84:
            com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus r4 = com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus.PROCESSING
            return r4
        L87:
            com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus r4 = com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus.PROCESSING
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytmbank.bankmt.QKCGraM.eszJ2B0a(java.lang.String, com.paytmbank.bankmt.S104V):com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus");
    }

    public static final String aXYSYCVY(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return str;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, RMYshdd.xsYjNWoCeisCDeM);
        return CollectionsKt.joinToString$default(new Regex("\\s+").split(StringsKt.trim((CharSequence) lowerCase).toString(), 0), " ", null, null, 0, null, new Function1() { // from class: com.paytmbank.bankmt.C0PPI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return QKCGraM.eLbhX59K((String) obj);
            }
        }, 30, null);
    }
}
