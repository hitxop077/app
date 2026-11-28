package com.paytm.android.chat.bean.jsonbean;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: com.paytm.android.chat.bean.jsonbean.XbU7b, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/paytm/android/chat/bean/jsonbean/XbU7b;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "Lcom/paytm/android/chat/bean/jsonbean/W7Cnq5;", "chats", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lcom/paytm/android/chat/bean/jsonbean/XbU7b;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getChats", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PinnedChannelRequest extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("chats")
    private final List<PinnedChat> chats;

    public PinnedChannelRequest(List<PinnedChat> chats) {
        Intrinsics.checkNotNullParameter(chats, "chats");
        this.chats = chats;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PinnedChannelRequest copy$default(PinnedChannelRequest pinnedChannelRequest, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = pinnedChannelRequest.chats;
        }
        return pinnedChannelRequest.copy(list);
    }

    public final List<PinnedChat> component1() {
        return this.chats;
    }

    public final PinnedChannelRequest copy(List<PinnedChat> chats) {
        Intrinsics.checkNotNullParameter(chats, "chats");
        return new PinnedChannelRequest(chats);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PinnedChannelRequest) && Intrinsics.areEqual(this.chats, ((PinnedChannelRequest) other).chats);
    }

    public final List<PinnedChat> getChats() {
        return this.chats;
    }

    public int hashCode() {
        return this.chats.hashCode();
    }

    public String toString() {
        return "PinnedChannelRequest(chats=" + this.chats + ")";
    }
}
