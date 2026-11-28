package p692wn;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: wn.N1vNRFSd, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ.\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\nR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\f¨\u0006\u001e"}, d2 = {"Lwn/N1vNRFSd;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Lwn/MY3jR;", "notification", "", "Lwn/AAnYcst;", "parameterRegex", "<init>", "(Lwn/MY3jR;Ljava/util/List;)V", "component1", "()Lwn/MY3jR;", "component2", "()Ljava/util/List;", "copy", "(Lwn/MY3jR;Ljava/util/List;)Lwn/N1vNRFSd;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Lwn/MY3jR;", "getNotification", "Ljava/util/List;", "getParameterRegex", "smssdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Template extends IJRPaytmDataModel {

    @SerializedName("notification")
    private final NotificationTemplate notification;

    @SerializedName("parameterRegex")
    private final List<ParameterRegex> parameterRegex;

    public Template() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Template copy$default(Template template, NotificationTemplate mY3jR, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            mY3jR = template.notification;
        }
        if ((i10 & 2) != 0) {
            list = template.parameterRegex;
        }
        return template.copy(mY3jR, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final NotificationTemplate getNotification() {
        return this.notification;
    }

    public final List<ParameterRegex> component2() {
        return this.parameterRegex;
    }

    public final Template copy(NotificationTemplate notification, List<ParameterRegex> parameterRegex) {
        return new Template(notification, parameterRegex);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Template)) {
            return false;
        }
        Template template = (Template) other;
        return Intrinsics.areEqual(this.notification, template.notification) && Intrinsics.areEqual(this.parameterRegex, template.parameterRegex);
    }

    public final NotificationTemplate getNotification() {
        return this.notification;
    }

    public final List<ParameterRegex> getParameterRegex() {
        return this.parameterRegex;
    }

    public int hashCode() {
        NotificationTemplate mY3jR = this.notification;
        int iHashCode = (mY3jR == null ? 0 : mY3jR.hashCode()) * 31;
        List<ParameterRegex> list = this.parameterRegex;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "Template(notification=" + this.notification + ", parameterRegex=" + this.parameterRegex + ")";
    }

    public /* synthetic */ Template(NotificationTemplate mY3jR, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : mY3jR, (i10 & 2) != 0 ? null : list);
    }

    public Template(NotificationTemplate mY3jR, List<ParameterRegex> list) {
        this.notification = mY3jR;
        this.parameterRegex = list;
    }
}
