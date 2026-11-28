package oflgh;

import com.google.android.gms.common.data.kSd.tqdchUKWAvwgVj;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR extends com.google.android.gms.common.api.AAnYcst {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final String aXYSYCVY(int i10) {
        switch (i10) {
            case 53001:
                return tqdchUKWAvwgVj.DzDyFH;
            case 53002:
                return "ERROR_REASON_IN_EMERGENCY_CALL";
            case 53003:
                return "API_NOT_AVAILABLE";
            case 53004:
                return "ERROR_REASON_RATE_LIMIT_REACHED";
            case 53005:
                return "TELEPHONY_FEATURE_UNAVAILABLE";
            case 53006:
                return "INVALID_PHONE_NUMBER_RANGE";
            case 53007:
                return "USER_CONSENT_DENIED";
            case 53008:
                return "FAILURE_OTHER";
            default:
                String strEszJ2B0a = com.google.android.gms.common.api.AAnYcst.eszJ2B0a(i10);
                Intrinsics.checkNotNullExpressionValue(strEszJ2B0a, "getStatusCodeString(...)");
                return strEszJ2B0a;
        }
    }
}
