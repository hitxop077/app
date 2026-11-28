package p685wg;

import android.content.Context;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.oauth.OauthModule;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public enum RFQ3AA8 {
    LOGIN_MOBILE_PICKER("LOGIN_MOBILE_PICKER", new JSONObject("{\"caller\":\"login.AutoPickNumber\",\"api\":\"MOBILE_NUMBER_PICKER\",\"path\":\"paytmOauthShowMobileNumberPicker\"}")),
    LOGIN_PROCEED("LOGIN_PROCEED", new JSONObject("{\"caller\":\"login.onProceedClicked\",\"api\":\"LOGIN_PROCEED\",\"path\":\"login/proceed\"}"));

    private static volatile Boolean detectionSupportedOverride;
    private final JSONObject callSite;
    private final String wireName;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    public static final MY3jR Companion = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean aXYSYCVY(Context context) {
            Object objM429constructorimpl;
            Intrinsics.checkNotNullParameter(context, "context");
            Boolean boolEszJ2B0a = eszJ2B0a();
            if (boolEszJ2B0a != null) {
                return boolEszJ2B0a.booleanValue();
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                objM429constructorimpl = null;
            }
            return p596tg.MY3jR.eszJ2B0a.aXYSYCVY((String) objM429constructorimpl, "10.84.2");
        }

        public final void eLbhX59K() {
            zDWsfFRp(null);
        }

        public final Boolean eszJ2B0a() {
            return RFQ3AA8.detectionSupportedOverride;
        }

        public final void zDWsfFRp(Boolean bool) {
            RFQ3AA8.detectionSupportedOverride = bool;
        }

        public MY3jR() {
        }
    }

    RFQ3AA8(String str, JSONObject jSONObject) {
        this.wireName = str;
        this.callSite = jSONObject;
    }

    public static EnumEntries<RFQ3AA8> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    public static final void resetForTests() {
        Companion.eLbhX59K();
    }

    public final String getWireName() {
        return this.wireName;
    }

    public final boolean isThreatDetected(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!Companion.aXYSYCVY(context)) {
            return false;
        }
        LNd998w nativeLoginThreatDetectionSnapshot = OauthModule.uTIfLNK0().getNativeLoginThreatDetectionSnapshot();
        if (!nativeLoginThreatDetectionSnapshot.eLbhX59K() || !nativeLoginThreatDetectionSnapshot.zDWsfFRp()) {
            return false;
        }
        p685wg.MY3jR.eszJ2B0a.aXYSYCVY(this.wireName, this.callSite, nativeLoginThreatDetectionSnapshot);
        return true;
    }
}
