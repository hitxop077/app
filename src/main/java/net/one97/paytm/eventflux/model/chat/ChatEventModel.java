package net.one97.paytm.eventflux.model.chat;

import com.paytm.eventflux.sdk.GU39Hcg;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000fJ\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u000fJ\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u000fJZ\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000fJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u000fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b%\u0010\u000fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b'\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b)\u0010\u0014R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b*\u0010\u000fR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b+\u0010\u000fR\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010#\u001a\u0004\b,\u0010\u000f¨\u0006-"}, d2 = {"Lnet/one97/paytm/eventflux/model/chat/ChatEventModel;", "Lcom/paytm/eventflux/sdk/GU39Hcg;", "", "bck", "bcv", "Lnet/one97/paytm/eventflux/model/chat/ChatEnrichedData;", "enrichedData", "Lnet/one97/paytm/eventflux/model/chat/MessageSenderType;", "messageSenderType", "messageCustomType", AddMoneyConstants.KEY_UID, "source", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/eventflux/model/chat/ChatEnrichedData;Lnet/one97/paytm/eventflux/model/chat/MessageSenderType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lnet/one97/paytm/eventflux/model/chat/ChatEnrichedData;", "component4", "()Lnet/one97/paytm/eventflux/model/chat/MessageSenderType;", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/eventflux/model/chat/ChatEnrichedData;Lnet/one97/paytm/eventflux/model/chat/MessageSenderType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lnet/one97/paytm/eventflux/model/chat/ChatEventModel;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getBck", "getBcv", "Lnet/one97/paytm/eventflux/model/chat/ChatEnrichedData;", "getEnrichedData", "Lnet/one97/paytm/eventflux/model/chat/MessageSenderType;", "getMessageSenderType", "getMessageCustomType", "getUid", "getSource", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ChatEventModel extends GU39Hcg {
    private final String bck;
    private final String bcv;
    private final ChatEnrichedData enrichedData;
    private final String messageCustomType;
    private final MessageSenderType messageSenderType;
    private final String source;
    private final String uid;

    public ChatEventModel(String bck, String str, ChatEnrichedData chatEnrichedData, MessageSenderType messageSenderType, String messageCustomType, String uid, String source) {
        Intrinsics.checkNotNullParameter(bck, "bck");
        Intrinsics.checkNotNullParameter(messageSenderType, "messageSenderType");
        Intrinsics.checkNotNullParameter(messageCustomType, "messageCustomType");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(source, "source");
        this.bck = bck;
        this.bcv = str;
        this.enrichedData = chatEnrichedData;
        this.messageSenderType = messageSenderType;
        this.messageCustomType = messageCustomType;
        this.uid = uid;
        this.source = source;
    }

    public static /* synthetic */ ChatEventModel copy$default(ChatEventModel chatEventModel, String str, String str2, ChatEnrichedData chatEnrichedData, MessageSenderType messageSenderType, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = chatEventModel.bck;
        }
        if ((i10 & 2) != 0) {
            str2 = chatEventModel.bcv;
        }
        if ((i10 & 4) != 0) {
            chatEnrichedData = chatEventModel.enrichedData;
        }
        if ((i10 & 8) != 0) {
            messageSenderType = chatEventModel.messageSenderType;
        }
        if ((i10 & 16) != 0) {
            str3 = chatEventModel.messageCustomType;
        }
        if ((i10 & 32) != 0) {
            str4 = chatEventModel.uid;
        }
        if ((i10 & 64) != 0) {
            str5 = chatEventModel.source;
        }
        String str6 = str4;
        String str7 = str5;
        String str8 = str3;
        ChatEnrichedData chatEnrichedData2 = chatEnrichedData;
        return chatEventModel.copy(str, str2, chatEnrichedData2, messageSenderType, str8, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBck() {
        return this.bck;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBcv() {
        return this.bcv;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ChatEnrichedData getEnrichedData() {
        return this.enrichedData;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MessageSenderType getMessageSenderType() {
        return this.messageSenderType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMessageCustomType() {
        return this.messageCustomType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getUid() {
        return this.uid;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    public final ChatEventModel copy(String bck, String bcv, ChatEnrichedData enrichedData, MessageSenderType messageSenderType, String messageCustomType, String uid, String source) {
        Intrinsics.checkNotNullParameter(bck, "bck");
        Intrinsics.checkNotNullParameter(messageSenderType, "messageSenderType");
        Intrinsics.checkNotNullParameter(messageCustomType, "messageCustomType");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(source, "source");
        return new ChatEventModel(bck, bcv, enrichedData, messageSenderType, messageCustomType, uid, source);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatEventModel)) {
            return false;
        }
        ChatEventModel chatEventModel = (ChatEventModel) other;
        return Intrinsics.areEqual(this.bck, chatEventModel.bck) && Intrinsics.areEqual(this.bcv, chatEventModel.bcv) && Intrinsics.areEqual(this.enrichedData, chatEventModel.enrichedData) && this.messageSenderType == chatEventModel.messageSenderType && Intrinsics.areEqual(this.messageCustomType, chatEventModel.messageCustomType) && Intrinsics.areEqual(this.uid, chatEventModel.uid) && Intrinsics.areEqual(this.source, chatEventModel.source);
    }

    public final String getBck() {
        return this.bck;
    }

    public final String getBcv() {
        return this.bcv;
    }

    public final ChatEnrichedData getEnrichedData() {
        return this.enrichedData;
    }

    public final String getMessageCustomType() {
        return this.messageCustomType;
    }

    public final MessageSenderType getMessageSenderType() {
        return this.messageSenderType;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getUid() {
        return this.uid;
    }

    public int hashCode() {
        int iHashCode = this.bck.hashCode() * 31;
        String str = this.bcv;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ChatEnrichedData chatEnrichedData = this.enrichedData;
        return ((((((((iHashCode2 + (chatEnrichedData != null ? chatEnrichedData.hashCode() : 0)) * 31) + this.messageSenderType.hashCode()) * 31) + this.messageCustomType.hashCode()) * 31) + this.uid.hashCode()) * 31) + this.source.hashCode();
    }

    public String toString() {
        return "ChatEventModel(bck=" + this.bck + ", bcv=" + this.bcv + ", enrichedData=" + this.enrichedData + ", messageSenderType=" + this.messageSenderType + ", messageCustomType=" + this.messageCustomType + ", uid=" + this.uid + ", source=" + this.source + ")";
    }
}
