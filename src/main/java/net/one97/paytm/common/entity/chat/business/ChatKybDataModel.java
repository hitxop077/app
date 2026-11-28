package net.one97.paytm.common.entity.chat.business;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/common/entity/chat/business/ChatKybDataModel;", "", "results", "Lnet/one97/paytm/common/entity/chat/business/Results;", "<init>", "(Lnet/one97/paytm/common/entity/chat/business/Results;)V", "getResults", "()Lnet/one97/paytm/common/entity/chat/business/Results;", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ChatKybDataModel {
    private final Results results;

    public ChatKybDataModel(Results results) {
        this.results = results;
    }

    public static /* synthetic */ ChatKybDataModel copy$default(ChatKybDataModel chatKybDataModel, Results results, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            results = chatKybDataModel.results;
        }
        return chatKybDataModel.copy(results);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Results getResults() {
        return this.results;
    }

    public final ChatKybDataModel copy(Results results) {
        return new ChatKybDataModel(results);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ChatKybDataModel) && Intrinsics.areEqual(this.results, ((ChatKybDataModel) other).results);
    }

    public final Results getResults() {
        return this.results;
    }

    public int hashCode() {
        Results results = this.results;
        if (results == null) {
            return 0;
        }
        return results.hashCode();
    }

    public String toString() {
        return "ChatKybDataModel(results=" + this.results + ")";
    }
}
