package net.one97.paytm.recharge;

import Jq.nWf.npHpAFFKC;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.view.autofill.AutofillManager;
import com.google.android.exoplayer2.WRf.SMGb;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.auth.WebLogin;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AliKj1I {
    public static final AliKj1I eszJ2B0a = new AliKj1I();
    public static final Gson aXYSYCVY = new Gson();
    public static final int eLbhX59K = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        SUCCESS("00", "Autofill Service Set to Google GMS Autofill"),
        FAILURE_INTERNAL_ERROR(WebLogin.RESPONSE_CODE_SUCCESS, "An internal error occurred"),
        FAILURE_SERVICE_NOT_SET_BY_USER("02", "Autofill Service not set to Google GMS Autofill by user"),
        FAILURE_ANDROID_VERSION("03", "Android Version must be greater than Oreo."),
        FAILURE_SYSTEM_FEATURE_NOT_FOUND("04", "Autofill Feature not found"),
        FAILURE_SERVICE_NOT_FOUND("05", "Autofill Service not found"),
        FAILURE_AUTOFILL_NOT_SUPPORTED("06", "Autofill not supported"),
        FAILURE_AUTOFILL_DISABLED("07", "Autofill is disabled"),
        FAILURE_AUTOFILL_NOT_CONFIGURE_PROPERLY("08", "Autofill Service is NOT Set to Google GMS Autofill");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String statusCode;
        private final String statusMessage;

        AAnYcst(String str, String str2) {
            this.statusCode = str;
            this.statusMessage = str2;
        }

        public static EnumEntries<AAnYcst> getEntries() {
            return $ENTRIES;
        }

        public final String getStatusCode() {
            return this.statusCode;
        }

        public final String getStatusMessage() {
            return this.statusMessage;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0010\u0011B-\b\u0004\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u000f\u0010\u000e\u0082\u0001\u0002\u0012\u0013¨\u0006\u0014"}, d2 = {"Lnet/one97/paytm/recharge/AliKj1I$MY3jR;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "status", "", "message", "statusCode", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/Boolean;", "getStatus", "()Ljava/lang/Boolean;", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "getStatusCode", "AAnYcst", "MY3jR", "Lnet/one97/paytm/recharge/AliKj1I$MY3jR$MY3jR;", "Lnet/one97/paytm/recharge/AliKj1I$MY3jR$AAnYcst;", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class MY3jR implements IJRDataModel {
        public static final int $stable = 0;

        @SerializedName("message")
        private final String message;

        @SerializedName("status")
        private final Boolean status;

        @SerializedName("statusCode")
        private final String statusCode;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends MY3jR {
            public static final int $stable = 0;
            public static final AAnYcst INSTANCE = new AAnYcst();

            /* JADX WARN: Illegal instructions before constructor call */
            private AAnYcst() {
                Boolean bool = Boolean.TRUE;
                AAnYcst aAnYcst = AAnYcst.SUCCESS;
                super(bool, aAnYcst.getStatusMessage(), aAnYcst.getStatusCode(), null);
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.recharge.AliKj1I$MY3jR$MY3jR, reason: collision with other inner class name and from toString */
        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÂ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018¨\u0006\u0019"}, d2 = {"Lnet/one97/paytm/recharge/AliKj1I$MY3jR$MY3jR;", "Lnet/one97/paytm/recharge/AliKj1I$MY3jR;", "Lnet/one97/paytm/recharge/AliKj1I$AAnYcst;", "reason", "", "customMessage", "<init>", "(Lnet/one97/paytm/recharge/AliKj1I$AAnYcst;Ljava/lang/String;)V", "component1", "()Lnet/one97/paytm/recharge/AliKj1I$AAnYcst;", "component2", "()Ljava/lang/String;", "copy", "(Lnet/one97/paytm/recharge/AliKj1I$AAnYcst;Ljava/lang/String;)Lnet/one97/paytm/recharge/AliKj1I$MY3jR$MY3jR;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Lnet/one97/paytm/recharge/AliKj1I$AAnYcst;", "Ljava/lang/String;", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Failure extends MY3jR {
            public static final int $stable = 0;
            private final String customMessage;

            @SerializedName("reason")
            private final AAnYcst reason;

            public /* synthetic */ Failure(AAnYcst aAnYcst, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this(aAnYcst, (i10 & 2) != 0 ? null : str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            private final AAnYcst getReason() {
                return this.reason;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            private final String getCustomMessage() {
                return this.customMessage;
            }

            public static /* synthetic */ Failure copy$default(Failure failure, AAnYcst aAnYcst, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    aAnYcst = failure.reason;
                }
                if ((i10 & 2) != 0) {
                    str = failure.customMessage;
                }
                return failure.copy(aAnYcst, str);
            }

            public final Failure copy(AAnYcst reason, String customMessage) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                return new Failure(reason, customMessage);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Failure)) {
                    return false;
                }
                Failure failure = (Failure) other;
                return this.reason == failure.reason && Intrinsics.areEqual(this.customMessage, failure.customMessage);
            }

            public int hashCode() {
                int iHashCode = this.reason.hashCode() * 31;
                String str = this.customMessage;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                return "Failure(reason=" + this.reason + ", customMessage=" + this.customMessage + ")";
            }

            /* JADX WARN: Illegal instructions before constructor call */
            public Failure(AAnYcst reason, String str) {
                String statusMessage;
                Intrinsics.checkNotNullParameter(reason, "reason");
                Boolean bool = Boolean.FALSE;
                if (str != null) {
                    statusMessage = reason.getStatusMessage() + ": " + str;
                } else {
                    statusMessage = reason.getStatusMessage();
                }
                super(bool, statusMessage, reason.getStatusCode(), null);
                this.reason = reason;
                this.customMessage = str;
            }
        }

        public /* synthetic */ MY3jR(Boolean bool, String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
            this(bool, str, str2);
        }

        public final String getMessage() {
            return this.message;
        }

        public final Boolean getStatus() {
            return this.status;
        }

        public final String getStatusCode() {
            return this.statusCode;
        }

        private MY3jR(Boolean bool, String str, String str2) {
            this.status = bool;
            this.message = str;
            this.statusCode = str2;
        }

        public /* synthetic */ MY3jR(Boolean bool, String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? Boolean.FALSE : bool, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, null);
        }
    }

    public final JSONObject aXYSYCVY(Activity activity) {
        return ivfTYNl(eszJ2B0a(activity));
    }

    public final boolean osx7Pl0E(boolean z10) {
        eLbhX59K("Autofill Setting Result received = " + z10);
        return z10;
    }

    public final boolean zDWsfFRp(Ni.MY3jR activityRequestHandler, String actionName) {
        Intrinsics.checkNotNullParameter(activityRequestHandler, "activityRequestHandler");
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        try {
            eLbhX59K("Checking Android version...");
            if (Build.VERSION.SDK_INT < 26) {
                eLbhX59K("Android version less than Oreo");
                return false;
            }
            eLbhX59K("Android version greater than Oreo");
            activityRequestHandler.eszJ2B0a(2018, actionName);
            eLbhX59K("Launching Intent: android.settings.REQUEST_SET_AUTOFILL_SERVICE");
            Intent intent = new Intent("android.settings.REQUEST_SET_AUTOFILL_SERVICE");
            intent.setData(Uri.parse("package:com.google.android.gms/com.google.android.gms.autofill.service.AutofillService"));
            activityRequestHandler.yxejkub(intent, 2018, actionName);
            return true;
        } catch (Exception e10) {
            e10.getMessage();
            return false;
        }
    }

    public final MY3jR eszJ2B0a(Activity activity) {
        PackageManager packageManager;
        eLbhX59K("Checking Android version...");
        int i10 = Build.VERSION.SDK_INT;
        int i11 = 2;
        String str = null;
        byte b10 = 0;
        byte b11 = 0;
        byte b12 = 0;
        byte b13 = 0;
        byte b14 = 0;
        byte b15 = 0;
        byte b16 = 0;
        byte b17 = 0;
        byte b18 = 0;
        byte b19 = 0;
        byte b20 = 0;
        if (i10 < 26) {
            eLbhX59K("Android version less than Oreo");
            return new MY3jR.Failure(AAnYcst.FAILURE_ANDROID_VERSION, str, i11, b20 == true ? 1 : 0);
        }
        eLbhX59K("Android version greater than Oreo");
        if (activity == null || (packageManager = activity.getPackageManager()) == null || !packageManager.hasSystemFeature("android.software.autofill")) {
            eLbhX59K("Package Manager hasSystemFeature(android.software.autofill) = false");
            return new MY3jR.Failure(AAnYcst.FAILURE_SYSTEM_FEATURE_NOT_FOUND, b11 == true ? 1 : 0, i11, b10 == true ? 1 : 0);
        }
        eLbhX59K("Package Manager hasSystemFeature(android.software.autofill) = true");
        AutofillManager autofillManagerEszJ2B0a = xl5xlb0t.AAnYcst.eszJ2B0a(activity.getSystemService(xl5xlb0t.MY3jR.eszJ2B0a()));
        if (autofillManagerEszJ2B0a == null) {
            eLbhX59K("Autofill Manager Service is null");
            return new MY3jR.Failure(AAnYcst.FAILURE_SERVICE_NOT_FOUND, b19 == true ? 1 : 0, i11, b18 == true ? 1 : 0);
        }
        eLbhX59K("Autofill Manager Service is NOT null");
        if (!autofillManagerEszJ2B0a.isAutofillSupported()) {
            eLbhX59K("Autofill Manager isAutofillSupported = false");
            return new MY3jR.Failure(AAnYcst.FAILURE_AUTOFILL_NOT_SUPPORTED, b17 == true ? 1 : 0, i11, b16 == true ? 1 : 0);
        }
        eLbhX59K("Autofill Manager isAutofillSupported = true");
        if (!autofillManagerEszJ2B0a.isEnabled()) {
            eLbhX59K("Autofill Manager isEnabled = false");
            return new MY3jR.Failure(AAnYcst.FAILURE_AUTOFILL_DISABLED, b15 == true ? 1 : 0, i11, b14 == true ? 1 : 0);
        }
        eLbhX59K("Autofill Manager isEnabled = true");
        if (i10 < 28) {
            eLbhX59K("Returning success for O(26) and O_MR1(27)");
            return MY3jR.AAnYcst.INSTANCE;
        }
        ComponentName autofillServiceComponentName = autofillManagerEszJ2B0a.getAutofillServiceComponentName();
        String className = autofillServiceComponentName != null ? autofillServiceComponentName.getClassName() : null;
        eLbhX59K(npHpAFFKC.zCOXt + className);
        if (className == null || !StringsKt.equals(className, "com.google.android.gms.autofill.service.AutofillService", true)) {
            eLbhX59K("Autofill Service Class Name DOES NOT match");
            return new MY3jR.Failure(AAnYcst.FAILURE_AUTOFILL_NOT_CONFIGURE_PROPERLY, b13 == true ? 1 : 0, i11, b12 == true ? 1 : 0);
        }
        eLbhX59K("Autofill Service Class Name DOES match the GMS Service Class Name");
        eLbhX59K("Returning success");
        return MY3jR.AAnYcst.INSTANCE;
    }

    public final JSONObject ivfTYNl(MY3jR mY3jR) throws JSONException {
        try {
            return new JSONObject(aXYSYCVY.toJson(mY3jR));
        } catch (Exception e10) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", false);
            AAnYcst aAnYcst = AAnYcst.FAILURE_INTERNAL_ERROR;
            jSONObject.putOpt("message", aAnYcst.getStatusMessage() + SMGb.RDOiZHgiSSiZU + e10.getMessage());
            jSONObject.put("statusCode", aAnYcst.getStatusCode());
            return jSONObject;
        }
    }

    public final void eLbhX59K(String str) {
    }
}
