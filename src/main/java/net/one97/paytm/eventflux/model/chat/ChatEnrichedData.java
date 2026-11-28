package net.one97.paytm.eventflux.model.chat;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\bHÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003J\t\u0010(\u001a\u00020\bHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010*\u001a\u00020\rHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\bHÆ\u0003Js\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010.\u001a\u00020\r2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u001dR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0011\u0010!\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\"\u0010\u0019¨\u00063"}, d2 = {"Lnet/one97/paytm/eventflux/model/chat/ChatEnrichedData;", "", "eventType", "Lnet/one97/paytm/eventflux/model/chat/ChatEventType;", "eventCreationTimestamp", "", "eventExpiryTimestamp", "channelURL", "", "id", "name", "logo", "isCurrentUserSender", "", "paymentEventEnrichData", "Lnet/one97/paytm/eventflux/model/chat/ChatPaymentEventEnrichData;", "deeplink", "<init>", "(Lnet/one97/paytm/eventflux/model/chat/ChatEventType;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLnet/one97/paytm/eventflux/model/chat/ChatPaymentEventEnrichData;Ljava/lang/String;)V", "getEventType", "()Lnet/one97/paytm/eventflux/model/chat/ChatEventType;", "getEventCreationTimestamp", "()J", "getEventExpiryTimestamp", "getChannelURL", "()Ljava/lang/String;", "getId", "getName", "getLogo", "()Z", "getPaymentEventEnrichData", "()Lnet/one97/paytm/eventflux/model/chat/ChatPaymentEventEnrichData;", "getDeeplink", "nameInitials", "getNameInitials", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ChatEnrichedData {
    private final String channelURL;
    private final String deeplink;
    private final long eventCreationTimestamp;
    private final long eventExpiryTimestamp;
    private final ChatEventType eventType;
    private final String id;
    private final boolean isCurrentUserSender;
    private final String logo;
    private final String name;
    private final ChatPaymentEventEnrichData paymentEventEnrichData;

    public ChatEnrichedData(ChatEventType eventType, long j10, long j11, String channelURL, String id2, String name, String str, boolean z10, ChatPaymentEventEnrichData chatPaymentEventEnrichData, String str2) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(channelURL, "channelURL");
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        this.eventType = eventType;
        this.eventCreationTimestamp = j10;
        this.eventExpiryTimestamp = j11;
        this.channelURL = channelURL;
        this.id = id2;
        this.name = name;
        this.logo = str;
        this.isCurrentUserSender = z10;
        this.paymentEventEnrichData = chatPaymentEventEnrichData;
        this.deeplink = str2;
    }

    public static /* synthetic */ ChatEnrichedData copy$default(ChatEnrichedData chatEnrichedData, ChatEventType chatEventType, long j10, long j11, String str, String str2, String str3, String str4, boolean z10, ChatPaymentEventEnrichData chatPaymentEventEnrichData, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            chatEventType = chatEnrichedData.eventType;
        }
        if ((i10 & 2) != 0) {
            j10 = chatEnrichedData.eventCreationTimestamp;
        }
        if ((i10 & 4) != 0) {
            j11 = chatEnrichedData.eventExpiryTimestamp;
        }
        if ((i10 & 8) != 0) {
            str = chatEnrichedData.channelURL;
        }
        if ((i10 & 16) != 0) {
            str2 = chatEnrichedData.id;
        }
        if ((i10 & 32) != 0) {
            str3 = chatEnrichedData.name;
        }
        if ((i10 & 64) != 0) {
            str4 = chatEnrichedData.logo;
        }
        if ((i10 & 128) != 0) {
            z10 = chatEnrichedData.isCurrentUserSender;
        }
        if ((i10 & 256) != 0) {
            chatPaymentEventEnrichData = chatEnrichedData.paymentEventEnrichData;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            str5 = chatEnrichedData.deeplink;
        }
        ChatPaymentEventEnrichData chatPaymentEventEnrichData2 = chatPaymentEventEnrichData;
        String str6 = str5;
        boolean z11 = z10;
        String str7 = str3;
        String str8 = str;
        long j12 = j11;
        return chatEnrichedData.copy(chatEventType, j10, j12, str8, str2, str7, str4, z11, chatPaymentEventEnrichData2, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ChatEventType getEventType() {
        return this.eventType;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getDeeplink() {
        return this.deeplink;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getEventCreationTimestamp() {
        return this.eventCreationTimestamp;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getEventExpiryTimestamp() {
        return this.eventExpiryTimestamp;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getChannelURL() {
        return this.channelURL;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLogo() {
        return this.logo;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsCurrentUserSender() {
        return this.isCurrentUserSender;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final ChatPaymentEventEnrichData getPaymentEventEnrichData() {
        return this.paymentEventEnrichData;
    }

    public final ChatEnrichedData copy(ChatEventType eventType, long eventCreationTimestamp, long eventExpiryTimestamp, String channelURL, String id2, String name, String logo, boolean isCurrentUserSender, ChatPaymentEventEnrichData paymentEventEnrichData, String deeplink) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(channelURL, "channelURL");
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        return new ChatEnrichedData(eventType, eventCreationTimestamp, eventExpiryTimestamp, channelURL, id2, name, logo, isCurrentUserSender, paymentEventEnrichData, deeplink);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatEnrichedData)) {
            return false;
        }
        ChatEnrichedData chatEnrichedData = (ChatEnrichedData) other;
        return this.eventType == chatEnrichedData.eventType && this.eventCreationTimestamp == chatEnrichedData.eventCreationTimestamp && this.eventExpiryTimestamp == chatEnrichedData.eventExpiryTimestamp && Intrinsics.areEqual(this.channelURL, chatEnrichedData.channelURL) && Intrinsics.areEqual(this.id, chatEnrichedData.id) && Intrinsics.areEqual(this.name, chatEnrichedData.name) && Intrinsics.areEqual(this.logo, chatEnrichedData.logo) && this.isCurrentUserSender == chatEnrichedData.isCurrentUserSender && Intrinsics.areEqual(this.paymentEventEnrichData, chatEnrichedData.paymentEventEnrichData) && Intrinsics.areEqual(this.deeplink, chatEnrichedData.deeplink);
    }

    public final String getChannelURL() {
        return this.channelURL;
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final long getEventCreationTimestamp() {
        return this.eventCreationTimestamp;
    }

    public final long getEventExpiryTimestamp() {
        return this.eventExpiryTimestamp;
    }

    public final ChatEventType getEventType() {
        return this.eventType;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLogo() {
        return this.logo;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNameInitials() {
        String strYeAakhkZ = Lx1jI.yeAakhkZ(this.name);
        Intrinsics.checkNotNullExpressionValue(strYeAakhkZ, "getNameInitials(...)");
        return strYeAakhkZ;
    }

    public final ChatPaymentEventEnrichData getPaymentEventEnrichData() {
        return this.paymentEventEnrichData;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.eventType.hashCode() * 31) + Long.hashCode(this.eventCreationTimestamp)) * 31) + Long.hashCode(this.eventExpiryTimestamp)) * 31) + this.channelURL.hashCode()) * 31) + this.id.hashCode()) * 31) + this.name.hashCode()) * 31;
        String str = this.logo;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isCurrentUserSender)) * 31;
        ChatPaymentEventEnrichData chatPaymentEventEnrichData = this.paymentEventEnrichData;
        int iHashCode3 = (iHashCode2 + (chatPaymentEventEnrichData == null ? 0 : chatPaymentEventEnrichData.hashCode())) * 31;
        String str2 = this.deeplink;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final boolean isCurrentUserSender() {
        return this.isCurrentUserSender;
    }

    public String toString() {
        return "ChatEnrichedData(eventType=" + this.eventType + ", eventCreationTimestamp=" + this.eventCreationTimestamp + ", eventExpiryTimestamp=" + this.eventExpiryTimestamp + ", channelURL=" + this.channelURL + ", id=" + this.id + ", name=" + this.name + ", logo=" + this.logo + ", isCurrentUserSender=" + this.isCurrentUserSender + ", paymentEventEnrichData=" + this.paymentEventEnrichData + ", deeplink=" + this.deeplink + ")";
    }
}
