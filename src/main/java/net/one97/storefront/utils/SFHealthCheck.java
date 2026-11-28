package net.one97.storefront.utils;

import android.os.Build;
import com.paytm.sprint.sdk.analytics.SprintAnalyticsParams;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONException;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007J\b\u0010\b\u001a\u00020\tH\u0002J\u0006\u0010\n\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lnet/one97/storefront/utils/SFHealthCheck;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "getStatus", "Lnet/one97/storefront/utils/SFHealthCheck$HealthStatus;", "checkCacheAvailability", "", "check", "HealthStatus", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFHealthCheck {
    public static final int $stable = 0;
    public static final SFHealthCheck INSTANCE = new SFHealthCheck();
    private static final String TAG = "SFHealthCheck";

    private SFHealthCheck() {
    }

    private final boolean checkCacheAvailability() {
        return true;
    }

    public final boolean check() throws JSONException {
        HealthStatus status = getStatus();
        LogUtils.d(TAG, "Health check: " + status.toJson());
        return Intrinsics.areEqual(status.getStatus(), "healthy");
    }

    public final HealthStatus getStatus() {
        try {
            return new HealthStatus("healthy", "SDK operational", MapsKt.mutableMapOf(TuplesKt.to("android_version", Integer.valueOf(Build.VERSION.SDK_INT)), TuplesKt.to("device_model", Build.MODEL), TuplesKt.to("cache_available", Boolean.valueOf(checkCacheAvailability()))));
        } catch (Exception e10) {
            LogUtils.e(TAG, "Health check failed: " + e10.getMessage());
            return new HealthStatus("unhealthy", "Health check error: " + e10.getMessage(), MapsKt.mapOf(TuplesKt.to(SprintAnalyticsParams.ERROR_TYPE, e10.getClass().getSimpleName())));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u000e\u001a\u00020\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0006HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lnet/one97/storefront/utils/SFHealthCheck$HealthStatus;", "", "status", "", "message", p497q7.SFMiYa.KEY_DETAILS, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getStatus", "()Ljava/lang/String;", "getMessage", "getDetails", "()Ljava/util/Map;", "toJson", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class HealthStatus {
        public static final int $stable = 8;
        private final Map<String, Object> details;
        private final String message;
        private final String status;

        public HealthStatus(String status, String message, Map<String, ? extends Object> details) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(details, "details");
            this.status = status;
            this.message = message;
            this.details = details;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ HealthStatus copy$default(HealthStatus healthStatus, String str, String str2, Map map, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = healthStatus.status;
            }
            if ((i10 & 2) != 0) {
                str2 = healthStatus.message;
            }
            if ((i10 & 4) != 0) {
                map = healthStatus.details;
            }
            return healthStatus.copy(str, str2, map);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final Map<String, Object> component3() {
            return this.details;
        }

        public final HealthStatus copy(String status, String message, Map<String, ? extends Object> details) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(details, "details");
            return new HealthStatus(status, message, details);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HealthStatus)) {
                return false;
            }
            HealthStatus healthStatus = (HealthStatus) other;
            return Intrinsics.areEqual(this.status, healthStatus.status) && Intrinsics.areEqual(this.message, healthStatus.message) && Intrinsics.areEqual(this.details, healthStatus.details);
        }

        public final Map<String, Object> getDetails() {
            return this.details;
        }

        public final String getMessage() {
            return this.message;
        }

        public final String getStatus() {
            return this.status;
        }

        public int hashCode() {
            return (((this.status.hashCode() * 31) + this.message.hashCode()) * 31) + this.details.hashCode();
        }

        public final String toJson() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", this.status);
            jSONObject.put("message", this.message);
            jSONObject.put(p497q7.SFMiYa.KEY_DETAILS, new JSONObject(this.details));
            jSONObject.put("timestamp", System.currentTimeMillis());
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        public String toString() {
            return "HealthStatus(status=" + this.status + ", message=" + this.message + ", details=" + this.details + ")";
        }

        public /* synthetic */ HealthStatus(String str, String str2, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i10 & 4) != 0 ? MapsKt.emptyMap() : map);
        }
    }
}
