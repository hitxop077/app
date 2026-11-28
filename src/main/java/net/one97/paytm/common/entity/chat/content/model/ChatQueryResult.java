package net.one97.paytm.common.entity.chat.content.model;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lnet/one97/paytm/common/entity/chat/content/model/ChatQueryResult;", "", "<init>", "()V", "Syncing", "ChatChannels", "Failure", "Lnet/one97/paytm/common/entity/chat/content/model/ChatQueryResult$ChatChannels;", "Lnet/one97/paytm/common/entity/chat/content/model/ChatQueryResult$Failure;", "Lnet/one97/paytm/common/entity/chat/content/model/ChatQueryResult$Syncing;", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ChatQueryResult {

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/common/entity/chat/content/model/ChatQueryResult$ChatChannels;", "Lnet/one97/paytm/common/entity/chat/content/model/ChatQueryResult;", "channels", "", "Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;", "<init>", "(Ljava/util/List;)V", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ChatChannels extends ChatQueryResult {
        public final List<MPCChatChannel> channels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChatChannels(List<MPCChatChannel> channels) {
            super(null);
            Intrinsics.checkNotNullParameter(channels, "channels");
            this.channels = channels;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ChatChannels copy$default(ChatChannels chatChannels, List list, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                list = chatChannels.channels;
            }
            return chatChannels.copy(list);
        }

        public final List<MPCChatChannel> component1() {
            return this.channels;
        }

        public final ChatChannels copy(List<MPCChatChannel> channels) {
            Intrinsics.checkNotNullParameter(channels, "channels");
            return new ChatChannels(channels);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ChatChannels) && Intrinsics.areEqual(this.channels, ((ChatChannels) other).channels);
        }

        public int hashCode() {
            return this.channels.hashCode();
        }

        public String toString() {
            return "ChatChannels(channels=" + this.channels + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lnet/one97/paytm/common/entity/chat/content/model/ChatQueryResult$Failure;", "Lnet/one97/paytm/common/entity/chat/content/model/ChatQueryResult;", AddMoneyConstants.THIRD_PARTY_ERROR, "", "<init>", "(Ljava/lang/Throwable;)V", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Failure extends ChatQueryResult {
        public final Throwable error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failure(Throwable error) {
            super(null);
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/common/entity/chat/content/model/ChatQueryResult$Syncing;", "Lnet/one97/paytm/common/entity/chat/content/model/ChatQueryResult;", "<init>", "()V", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Syncing extends ChatQueryResult {
        public static final Syncing INSTANCE = new Syncing();

        private Syncing() {
            super(null);
        }
    }

    public /* synthetic */ ChatQueryResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ChatQueryResult() {
    }
}
