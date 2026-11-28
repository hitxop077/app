package net.one97.paytm.phoenix.api;

import Y.N1vNRFSd;
import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.google.firebase.perf.metrics.Trace;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONObject;
import p183g.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u00104\u001a\u0004\u0018\u000101J\b\u00105\u001a\u0004\u0018\u000103J\u000e\u00106\u001a\u0002072\u0006\u00108\u001a\u000201J\u0010\u00109\u001a\u0002072\b\u0010:\u001a\u0004\u0018\u000103J\u000f\u0010;\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0002\b<J\b\u0010=\u001a\u000207H\u0007J\b\u0010>\u001a\u000207H\u0007J\u000e\u0010?\u001a\u0002072\u0006\u0010@\u001a\u00020\u0003J\u0006\u0010A\u001a\u00020BJ\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010G\u001a\u00020\tHÆ\u0003JC\u0010H\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010I\u001a\u00020\t2\b\u0010J\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010K\u001a\u00020BHÖ\u0001J\t\u0010L\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001e\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0013\"\u0004\b \u0010\u0015R\u001c\u0010!\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0013\"\u0004\b#\u0010\u0015R\u001c\u0010$\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0013\"\u0004\b&\u0010\u0015R\u001a\u0010'\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0019\"\u0004\b(\u0010\u001bR\u001a\u0010)\u001a\u00020*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0018\u0010/\u001a\f\u0012\u0006\u0012\u0004\u0018\u000101\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u00102\u001a\f\u0012\u0006\u0012\u0004\u0018\u000103\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006M"}, d2 = {"Lnet/one97/paytm/phoenix/api/H5Event;", "", "bridgeName", "", "msgType", "params", "Lorg/json/JSONObject;", "callbackId", "keepCallback", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;Ljava/lang/String;Z)V", "getBridgeName", "()Ljava/lang/String;", "setBridgeName", "(Ljava/lang/String;)V", "getMsgType", "setMsgType", "getParams", "()Lorg/json/JSONObject;", "setParams", "(Lorg/json/JSONObject;)V", "getCallbackId", "setCallbackId", "getKeepCallback", "()Z", "setKeepCallback", "(Z)V", "trace", "Lcom/google/firebase/perf/metrics/Trace;", "responseMetaData", "getResponseMetaData", "setResponseMetaData", "jsAction", "getJsAction", "setJsAction", "requestMetaData", "getRequestMetaData", "setRequestMetaData", "isLatestVersionCalled", "setLatestVersionCalled", "bridgeStartTime", "", "getBridgeStartTime", "()J", "setBridgeStartTime", "(J)V", "activityReference", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "phoenixFragment", "Landroidx/fragment/app/Fragment;", "getActivity", "getPhoenixFragment", "setActivity", "", "activity", "setFragment", "fragment", "getAction", "getAction$phoenix_release", "startTrace", "stopTrace", "setResultAttribute", "result", "getRequestedBridgeVersion", "", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class H5Event {
    public static final int $stable = 8;
    private transient WeakReference<Activity> activityReference;
    private String bridgeName;
    private long bridgeStartTime;
    private String callbackId;
    private boolean isLatestVersionCalled;
    private JSONObject jsAction;
    private boolean keepCallback;
    private String msgType;
    private JSONObject params;
    private transient WeakReference<Fragment> phoenixFragment;
    private JSONObject requestMetaData;
    private JSONObject responseMetaData;
    private Trace trace;

    public H5Event() {
        this(null, null, null, null, false, 31, null);
    }

    public static /* synthetic */ H5Event copy$default(H5Event h5Event, String str, String str2, JSONObject jSONObject, String str3, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = h5Event.bridgeName;
        }
        if ((i10 & 2) != 0) {
            str2 = h5Event.msgType;
        }
        if ((i10 & 4) != 0) {
            jSONObject = h5Event.params;
        }
        if ((i10 & 8) != 0) {
            str3 = h5Event.callbackId;
        }
        if ((i10 & 16) != 0) {
            z10 = h5Event.keepCallback;
        }
        boolean z11 = z10;
        JSONObject jSONObject2 = jSONObject;
        return h5Event.copy(str, str2, jSONObject2, str3, z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBridgeName() {
        return this.bridgeName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMsgType() {
        return this.msgType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final JSONObject getParams() {
        return this.params;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCallbackId() {
        return this.callbackId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getKeepCallback() {
        return this.keepCallback;
    }

    public final H5Event copy(String bridgeName, String msgType, JSONObject params, String callbackId, boolean keepCallback) {
        return new H5Event(bridgeName, msgType, params, callbackId, keepCallback);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof H5Event)) {
            return false;
        }
        H5Event h5Event = (H5Event) other;
        return Intrinsics.areEqual(this.bridgeName, h5Event.bridgeName) && Intrinsics.areEqual(this.msgType, h5Event.msgType) && Intrinsics.areEqual(this.params, h5Event.params) && Intrinsics.areEqual(this.callbackId, h5Event.callbackId) && this.keepCallback == h5Event.keepCallback;
    }

    public final String getAction$phoenix_release() {
        return this.bridgeName;
    }

    public final Activity getActivity() {
        WeakReference<Activity> weakReference = this.activityReference;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final String getBridgeName() {
        return this.bridgeName;
    }

    public final long getBridgeStartTime() {
        return this.bridgeStartTime;
    }

    public final String getCallbackId() {
        return this.callbackId;
    }

    public final JSONObject getJsAction() {
        return this.jsAction;
    }

    public final boolean getKeepCallback() {
        return this.keepCallback;
    }

    public final String getMsgType() {
        return this.msgType;
    }

    public final JSONObject getParams() {
        return this.params;
    }

    public final Fragment getPhoenixFragment() {
        WeakReference<Fragment> weakReference = this.phoenixFragment;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final JSONObject getRequestMetaData() {
        return this.requestMetaData;
    }

    public final int getRequestedBridgeVersion() {
        JSONObject jSONObject = this.requestMetaData;
        return Math.max(jSONObject != null ? jSONObject.optInt("version", 1) : 1, 1);
    }

    public final JSONObject getResponseMetaData() {
        return this.responseMetaData;
    }

    public int hashCode() {
        String str = this.bridgeName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.msgType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        JSONObject jSONObject = this.params;
        int iHashCode3 = (iHashCode2 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        String str3 = this.callbackId;
        return ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + Boolean.hashCode(this.keepCallback);
    }

    /* JADX INFO: renamed from: isLatestVersionCalled, reason: from getter */
    public final boolean getIsLatestVersionCalled() {
        return this.isLatestVersionCalled;
    }

    public final void setActivity(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activityReference = new WeakReference<>(activity);
    }

    public final void setBridgeName(String str) {
        this.bridgeName = str;
    }

    public final void setBridgeStartTime(long j10) {
        this.bridgeStartTime = j10;
    }

    public final void setCallbackId(String str) {
        this.callbackId = str;
    }

    public final void setFragment(Fragment fragment) {
        this.phoenixFragment = new WeakReference<>(fragment);
    }

    public final void setJsAction(JSONObject jSONObject) {
        this.jsAction = jSONObject;
    }

    public final void setKeepCallback(boolean z10) {
        this.keepCallback = z10;
    }

    public final void setLatestVersionCalled(boolean z10) {
        this.isLatestVersionCalled = z10;
    }

    public final void setMsgType(String str) {
        this.msgType = str;
    }

    public final void setParams(JSONObject jSONObject) {
        this.params = jSONObject;
    }

    public final void setRequestMetaData(JSONObject jSONObject) {
        this.requestMetaData = jSONObject;
    }

    public final void setResponseMetaData(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<set-?>");
        this.responseMetaData = jSONObject;
    }

    public final void setResultAttribute(String result) {
        Intrinsics.checkNotNullParameter(result, "result");
        Trace trace = this.trace;
        if (trace != null) {
            trace.putAttribute("result", result);
        }
    }

    public final void startTrace() {
        if (getActivity() != null) {
            Activity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            if (W7Cnq5.uTIfLNK0(activity).isEmpty()) {
                return;
            }
        }
        Trace traceIvfTYNl = N1vNRFSd.eLbhX59K().ivfTYNl("phoenix_bridge_execution_trace");
        Intrinsics.checkNotNullExpressionValue(traceIvfTYNl, "newTrace(...)");
        this.trace = traceIvfTYNl;
        if (traceIvfTYNl != null) {
            traceIvfTYNl.start();
        }
    }

    public final void stopTrace() {
        Trace trace;
        if (getActivity() != null) {
            Activity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            if (W7Cnq5.uTIfLNK0(activity).isEmpty()) {
                return;
            }
        }
        String str = this.bridgeName;
        if (str != null && str.length() != 0 && (trace = this.trace) != null) {
            String str2 = this.bridgeName;
            Intrinsics.checkNotNull(str2);
            trace.putAttribute("bridgeName", str2);
        }
        Trace trace2 = this.trace;
        if (trace2 != null) {
            trace2.stop();
        }
        this.trace = null;
    }

    public String toString() {
        return "H5Event(bridgeName=" + this.bridgeName + ", msgType=" + this.msgType + ", params=" + this.params + ", callbackId=" + this.callbackId + ", keepCallback=" + this.keepCallback + ")";
    }

    public H5Event(String str, String str2, JSONObject jSONObject, String str3, boolean z10) {
        this.bridgeName = str;
        this.msgType = str2;
        this.params = jSONObject;
        this.callbackId = str3;
        this.keepCallback = z10;
        this.responseMetaData = new JSONObject("{version: 1}");
        this.isLatestVersionCalled = true;
    }

    public /* synthetic */ H5Event(String str, String str2, JSONObject jSONObject, String str3, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : jSONObject, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? false : z10);
    }
}
