package Pj;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Pj.LNd998w, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\n\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\f\"\u0004\b\u001f\u0010 R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b!\u0010\n\"\u0004\b\"\u0010\u001c¨\u0006#"}, d2 = {"LPj/LNd998w;", "Ljava/io/Serializable;", "", "screenName", "", "timeTaken", "actionEvent", "<init>", "(Ljava/lang/String;JLjava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()J", "component3", "copy", "(Ljava/lang/String;JLjava/lang/String;)LPj/LNd998w;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getScreenName", "setScreenName", "(Ljava/lang/String;)V", "J", "getTimeTaken", "setTimeTaken", "(J)V", "getActionEvent", "setActionEvent", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LayerItem implements Serializable {
    public static final int $stable = 8;

    @SerializedName("actionEvent")
    private String actionEvent;

    @SerializedName("screenName")
    private String screenName;

    @SerializedName("timeTaken")
    private long timeTaken;

    public LayerItem(String screenName, long j10, String actionEvent) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(actionEvent, "actionEvent");
        this.screenName = screenName;
        this.timeTaken = j10;
        this.actionEvent = actionEvent;
    }

    public static /* synthetic */ LayerItem copy$default(LayerItem layerItem, String str, long j10, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = layerItem.screenName;
        }
        if ((i10 & 2) != 0) {
            j10 = layerItem.timeTaken;
        }
        if ((i10 & 4) != 0) {
            str2 = layerItem.actionEvent;
        }
        return layerItem.copy(str, j10, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getScreenName() {
        return this.screenName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getTimeTaken() {
        return this.timeTaken;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getActionEvent() {
        return this.actionEvent;
    }

    public final LayerItem copy(String screenName, long timeTaken, String actionEvent) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(actionEvent, "actionEvent");
        return new LayerItem(screenName, timeTaken, actionEvent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LayerItem)) {
            return false;
        }
        LayerItem layerItem = (LayerItem) other;
        return Intrinsics.areEqual(this.screenName, layerItem.screenName) && this.timeTaken == layerItem.timeTaken && Intrinsics.areEqual(this.actionEvent, layerItem.actionEvent);
    }

    public final String getActionEvent() {
        return this.actionEvent;
    }

    public final String getScreenName() {
        return this.screenName;
    }

    public final long getTimeTaken() {
        return this.timeTaken;
    }

    public int hashCode() {
        return (((this.screenName.hashCode() * 31) + Long.hashCode(this.timeTaken)) * 31) + this.actionEvent.hashCode();
    }

    public final void setActionEvent(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.actionEvent = str;
    }

    public final void setScreenName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.screenName = str;
    }

    public final void setTimeTaken(long j10) {
        this.timeTaken = j10;
    }

    public String toString() {
        return "LayerItem(screenName=" + this.screenName + ", timeTaken=" + this.timeTaken + ", actionEvent=" + this.actionEvent + ")";
    }
}
