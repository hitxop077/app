package com.paytm.android.chat.bean;

import com.paytm.android.chat.data.models.channels.membership.CPCMembership;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u001c\b\u0007\u0018\u00002\u00020\u0001B\u0099\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u0014\u001a\u00020\u0011\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b%\u0010#R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b,\u0010#R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b-\u0010#R\u0011\u0010\u0014\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b.\u0010+R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b/\u0010#R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b0\u0010#R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b1\u0010#R\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\n\n\u0002\u00104\u001a\u0004\b2\u00103¨\u00065"}, d2 = {"Lcom/paytm/android/chat/bean/ChannelMetaData;", "", "chatType", "Lcom/paytm/android/chat/bean/ChatType;", "version", "", "membership", "Lcom/paytm/android/chat/data/models/channels/membership/CPCMembership;", "channelName", "", "minSupportVersion", "channelDefaultName", "behaviourType", "Lcom/paytm/android/chat/bean/BehaviourType;", "namingBehaviour", "Lcom/paytm/android/chat/bean/NamingBehaviour;", "hasSiteIdFilter", "", "filterKey", "filterValue", "channelAllowedToShow", "channelPayStatus", "userPhoneHash", "inviteSmartLink", "inviteSmartLinkCreatedAt", "", "<init>", "(Lcom/paytm/android/chat/bean/ChatType;ILcom/paytm/android/chat/data/models/channels/membership/CPCMembership;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/paytm/android/chat/bean/BehaviourType;Lcom/paytm/android/chat/bean/NamingBehaviour;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "getChatType", "()Lcom/paytm/android/chat/bean/ChatType;", "getVersion", "()I", "getMembership", "()Lcom/paytm/android/chat/data/models/channels/membership/CPCMembership;", "getChannelName", "()Ljava/lang/String;", "getMinSupportVersion", "getChannelDefaultName", "getBehaviourType", "()Lcom/paytm/android/chat/bean/BehaviourType;", "getNamingBehaviour", "()Lcom/paytm/android/chat/bean/NamingBehaviour;", "getHasSiteIdFilter", "()Z", "getFilterKey", "getFilterValue", "getChannelAllowedToShow", "getChannelPayStatus", "getUserPhoneHash", "getInviteSmartLink", "getInviteSmartLinkCreatedAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChannelMetaData {
    public static final int $stable = 0;
    private final BehaviourType behaviourType;
    private final boolean channelAllowedToShow;
    private final String channelDefaultName;
    private final String channelName;
    private final String channelPayStatus;
    private final ChatType chatType;
    private final String filterKey;
    private final String filterValue;
    private final boolean hasSiteIdFilter;
    private final String inviteSmartLink;
    private final Long inviteSmartLinkCreatedAt;
    private final CPCMembership membership;
    private final String minSupportVersion;
    private final NamingBehaviour namingBehaviour;
    private final String userPhoneHash;
    private final int version;

    public ChannelMetaData(ChatType chatType, int i10, CPCMembership cPCMembership, String channelName, String str, String str2, BehaviourType behaviourType, NamingBehaviour namingBehaviour, boolean z10, String str3, String str4, boolean z11, String str5, String str6, String str7, Long l10) {
        Intrinsics.checkNotNullParameter(chatType, "chatType");
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        Intrinsics.checkNotNullParameter(behaviourType, "behaviourType");
        Intrinsics.checkNotNullParameter(namingBehaviour, "namingBehaviour");
        this.chatType = chatType;
        this.version = i10;
        this.membership = cPCMembership;
        this.channelName = channelName;
        this.minSupportVersion = str;
        this.channelDefaultName = str2;
        this.behaviourType = behaviourType;
        this.namingBehaviour = namingBehaviour;
        this.hasSiteIdFilter = z10;
        this.filterKey = str3;
        this.filterValue = str4;
        this.channelAllowedToShow = z11;
        this.channelPayStatus = str5;
        this.userPhoneHash = str6;
        this.inviteSmartLink = str7;
        this.inviteSmartLinkCreatedAt = l10;
    }

    public final BehaviourType getBehaviourType() {
        return this.behaviourType;
    }

    public final boolean getChannelAllowedToShow() {
        return this.channelAllowedToShow;
    }

    public final String getChannelDefaultName() {
        return this.channelDefaultName;
    }

    public final String getChannelName() {
        return this.channelName;
    }

    public final String getChannelPayStatus() {
        return this.channelPayStatus;
    }

    public final ChatType getChatType() {
        return this.chatType;
    }

    public final String getFilterKey() {
        return this.filterKey;
    }

    public final String getFilterValue() {
        return this.filterValue;
    }

    public final boolean getHasSiteIdFilter() {
        return this.hasSiteIdFilter;
    }

    public final String getInviteSmartLink() {
        return this.inviteSmartLink;
    }

    public final Long getInviteSmartLinkCreatedAt() {
        return this.inviteSmartLinkCreatedAt;
    }

    public final CPCMembership getMembership() {
        return this.membership;
    }

    public final String getMinSupportVersion() {
        return this.minSupportVersion;
    }

    public final NamingBehaviour getNamingBehaviour() {
        return this.namingBehaviour;
    }

    public final String getUserPhoneHash() {
        return this.userPhoneHash;
    }

    public final int getVersion() {
        return this.version;
    }
}
