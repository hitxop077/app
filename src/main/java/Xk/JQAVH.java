package Xk;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentSDKUITheme;
import net.one97.paytm.postpaymentsdk.model.p002enum.TransactionStatus;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class JQAVH {
    public static final JQAVH eszJ2B0a = new JQAVH();

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[TransactionStatus.values().length];
            try {
                iArr[TransactionStatus.FAILURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TransactionStatus.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TransactionStatus.PROCESSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TransactionStatus.PENDING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TransactionStatus.DEEMED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            eszJ2B0a = iArr;
        }
    }

    public final PostPaymentSDKUITheme aXYSYCVY(TransactionStatus status, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(status, "status");
        int i10 = MY3jR.eszJ2B0a[status.ordinal()];
        if (i10 == 1) {
            return z11 ? PostPaymentSDKUITheme.MINIMILISTIC : PostPaymentSDKUITheme.UNIFIEDCARD;
        }
        if (i10 == 2 || i10 == 3) {
            return PostPaymentSDKUITheme.UNIFIEDSHEET;
        }
        if (i10 != 4) {
            return i10 != 5 ? PostPaymentSDKUITheme.UNIFIEDSHEET : PostPaymentSDKUITheme.UNIFIEDCARD;
        }
        return z10 ? PostPaymentSDKUITheme.UNIFIEDSHEET : PostPaymentSDKUITheme.UNIFIEDCARD;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x003e A[PHI: r6
  0x003e: PHI (r6v3 java.lang.String) = (r6v1 java.lang.String), (r6v4 java.lang.String) binds: [B:34:0x004a, B:26:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:9:0x0014  */
    public final Pair eszJ2B0a(TransactionStatus status, boolean z10, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(status, "status");
        String str4 = "";
        if (str2 == null) {
            str2 = "";
        } else {
            if (StringsKt.isBlank(str2)) {
                str2 = null;
            }
            if (str2 == null) {
                str2 = "";
            }
        }
        if (MY3jR.eszJ2B0a[status.ordinal()] == 1) {
            if (z10) {
                if (str3 != null) {
                    if (StringsKt.isBlank(str3)) {
                        str3 = null;
                    }
                    if (str3 != null) {
                        str4 = str3;
                    }
                }
            } else if (str != null) {
                if (StringsKt.isBlank(str)) {
                    str = null;
                }
                if (str != null) {
                    str4 = str;
                }
            }
        } else if (str != null) {
            if (StringsKt.isBlank(str)) {
                str = null;
            }
            if (str != null) {
                str4 = str;
            }
        }
        return new Pair(str2, str4);
    }
}
