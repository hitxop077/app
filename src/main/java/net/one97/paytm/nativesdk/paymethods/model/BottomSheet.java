package net.one97.paytm.nativesdk.paymethods.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR(\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/BottomSheet;", "Ljava/io/Serializable;", "message", "Lnet/one97/paytm/nativesdk/paymethods/model/Message;", "cta", "", "Lnet/one97/paytm/nativesdk/paymethods/model/Cta;", "<init>", "(Lnet/one97/paytm/nativesdk/paymethods/model/Message;Ljava/util/List;)V", "getMessage", "()Lnet/one97/paytm/nativesdk/paymethods/model/Message;", "setMessage", "(Lnet/one97/paytm/nativesdk/paymethods/model/Message;)V", "getCta", "()Ljava/util/List;", "setCta", "(Ljava/util/List;)V", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BottomSheet implements Serializable {
    public static final int $stable = 8;

    @SerializedName("cta")
    private List<Cta> cta;

    @SerializedName("message")
    private Message message;

    public BottomSheet(Message message, List<Cta> list) {
        this.message = message;
        this.cta = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BottomSheet copy$default(BottomSheet bottomSheet, Message message, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            message = bottomSheet.message;
        }
        if ((i10 & 2) != 0) {
            list = bottomSheet.cta;
        }
        return bottomSheet.copy(message, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Message getMessage() {
        return this.message;
    }

    public final List<Cta> component2() {
        return this.cta;
    }

    public final BottomSheet copy(Message message, List<Cta> cta) {
        return new BottomSheet(message, cta);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BottomSheet)) {
            return false;
        }
        BottomSheet bottomSheet = (BottomSheet) other;
        return Intrinsics.areEqual(this.message, bottomSheet.message) && Intrinsics.areEqual(this.cta, bottomSheet.cta);
    }

    public final List<Cta> getCta() {
        return this.cta;
    }

    public final Message getMessage() {
        return this.message;
    }

    public int hashCode() {
        Message message = this.message;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        List<Cta> list = this.cta;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final void setCta(List<Cta> list) {
        this.cta = list;
    }

    public final void setMessage(Message message) {
        this.message = message;
    }

    public String toString() {
        return "BottomSheet(message=" + this.message + ", cta=" + this.cta + ")";
    }
}
