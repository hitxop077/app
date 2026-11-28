package net.one97.paytm.common.entity.chat.content.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.LastMessage;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\"\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B©\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0014\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0019\u001a\u00020\u0012¢\u0006\u0004\b\u001a\u0010\u001bJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\t\u0010+\u001a\u00020\u0012HÆ\u0003J\t\u0010,\u001a\u00020\u0014HÆ\u0003J\t\u0010-\u001a\u00020\u0014HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0014HÆ\u0003J\u0010\u00100\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u00101J\t\u00102\u001a\u00020\u0012HÆ\u0003JÔ\u0001\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00142\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0019\u001a\u00020\u0012HÆ\u0001¢\u0006\u0002\u00104J\u0013\u00105\u001a\u00020\u00142\b\u00106\u001a\u0004\u0018\u000107HÖ\u0003J\t\u00108\u001a\u00020\bHÖ\u0001J\t\u00109\u001a\u00020\u0003HÖ\u0001R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\u0004\n\u0002\u0010\u001cR\u0010\u0010\u0019\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001d\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006:"}, d2 = {"Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "channelUrl", "", "channelName", "channelImageUrl", "customType", "unreadCount", "", "contactName", "contactImgUri", "phoneNumber", "subtitle", "userPaymentInfo", "Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatPayeeUser;", "lastMessage", "Lnet/one97/paytm/common/entity/chat/moneytransfer/LastMessage;", "uniqueId", "", "isPinned", "", "isMute", "verifiedName", "isGroupChannel", "fishnetTs", PayUtility.CREATED_AT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatPayeeUser;Lnet/one97/paytm/common/entity/chat/moneytransfer/LastMessage;JZZLjava/lang/String;ZLjava/lang/Long;J)V", "Ljava/lang/Long;", "initials", "getInitials", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "()Ljava/lang/Long;", "component18", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatPayeeUser;Lnet/one97/paytm/common/entity/chat/moneytransfer/LastMessage;JZZLjava/lang/String;ZLjava/lang/Long;J)Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MPCChatChannel implements IJRDataModel {

    @SerializedName("channelImageUrl")
    public final String channelImageUrl;

    @SerializedName("channelName")
    public final String channelName;

    @SerializedName("channelUrl")
    public final String channelUrl;

    @SerializedName("contactImageUri")
    public final String contactImgUri;

    @SerializedName("contactName")
    public final String contactName;

    @SerializedName(PayUtility.CREATED_AT)
    public final long createdAt;

    @SerializedName("customType")
    public final String customType;

    @SerializedName("fishnetTs")
    public final Long fishnetTs;

    @SerializedName("isGroupChannel")
    public final boolean isGroupChannel;

    @SerializedName("isMute")
    public final boolean isMute;

    @SerializedName("isPinned")
    public final boolean isPinned;

    @SerializedName("lastMessage")
    public final LastMessage lastMessage;

    @SerializedName("phoneNumber")
    public final String phoneNumber;

    @SerializedName("subtitle")
    public final String subtitle;

    @SerializedName("uniqueId")
    public final long uniqueId;

    @SerializedName("unreadCount")
    public final int unreadCount;

    @SerializedName("userPaymentInfo")
    public final ChatPayeeUser userPaymentInfo;

    @SerializedName("verifiedName")
    public final String verifiedName;

    public MPCChatChannel(String channelUrl, String channelName, String str, String customType, int i10, String str2, String str3, String str4, String str5, ChatPayeeUser chatPayeeUser, LastMessage lastMessage, long j10, boolean z10, boolean z11, String str6, boolean z12, Long l10, long j11) {
        Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        Intrinsics.checkNotNullParameter(customType, "customType");
        this.channelUrl = channelUrl;
        this.channelName = channelName;
        this.channelImageUrl = str;
        this.customType = customType;
        this.unreadCount = i10;
        this.contactName = str2;
        this.contactImgUri = str3;
        this.phoneNumber = str4;
        this.subtitle = str5;
        this.userPaymentInfo = chatPayeeUser;
        this.lastMessage = lastMessage;
        this.uniqueId = j10;
        this.isPinned = z10;
        this.isMute = z11;
        this.verifiedName = str6;
        this.isGroupChannel = z12;
        this.fishnetTs = l10;
        this.createdAt = j11;
    }

    public static /* synthetic */ MPCChatChannel copy$default(MPCChatChannel mPCChatChannel, String str, String str2, String str3, String str4, int i10, String str5, String str6, String str7, String str8, ChatPayeeUser chatPayeeUser, LastMessage lastMessage, long j10, boolean z10, boolean z11, String str9, boolean z12, Long l10, long j11, int i11, Object obj) {
        long j12;
        Long l11;
        String str10;
        String str11 = (i11 & 1) != 0 ? mPCChatChannel.channelUrl : str;
        String str12 = (i11 & 2) != 0 ? mPCChatChannel.channelName : str2;
        String str13 = (i11 & 4) != 0 ? mPCChatChannel.channelImageUrl : str3;
        String str14 = (i11 & 8) != 0 ? mPCChatChannel.customType : str4;
        int i12 = (i11 & 16) != 0 ? mPCChatChannel.unreadCount : i10;
        String str15 = (i11 & 32) != 0 ? mPCChatChannel.contactName : str5;
        String str16 = (i11 & 64) != 0 ? mPCChatChannel.contactImgUri : str6;
        String str17 = (i11 & 128) != 0 ? mPCChatChannel.phoneNumber : str7;
        String str18 = (i11 & 256) != 0 ? mPCChatChannel.subtitle : str8;
        ChatPayeeUser chatPayeeUser2 = (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? mPCChatChannel.userPaymentInfo : chatPayeeUser;
        LastMessage lastMessage2 = (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? mPCChatChannel.lastMessage : lastMessage;
        long j13 = (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? mPCChatChannel.uniqueId : j10;
        boolean z13 = (i11 & 4096) != 0 ? mPCChatChannel.isPinned : z10;
        String str19 = str11;
        boolean z14 = (i11 & 8192) != 0 ? mPCChatChannel.isMute : z11;
        String str20 = (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? mPCChatChannel.verifiedName : str9;
        boolean z15 = (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? mPCChatChannel.isGroupChannel : z12;
        Long l12 = (i11 & 65536) != 0 ? mPCChatChannel.fishnetTs : l10;
        if ((i11 & 131072) != 0) {
            str10 = str20;
            l11 = l12;
            j12 = mPCChatChannel.createdAt;
        } else {
            j12 = j11;
            l11 = l12;
            str10 = str20;
        }
        return mPCChatChannel.copy(str19, str12, str13, str14, i12, str15, str16, str17, str18, chatPayeeUser2, lastMessage2, j13, z13, z14, str10, z15, l11, j12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChannelUrl() {
        return this.channelUrl;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ChatPayeeUser getUserPaymentInfo() {
        return this.userPaymentInfo;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final LastMessage getLastMessage() {
        return this.lastMessage;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final long getUniqueId() {
        return this.uniqueId;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getIsPinned() {
        return this.isPinned;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getIsMute() {
        return this.isMute;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getVerifiedName() {
        return this.verifiedName;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getIsGroupChannel() {
        return this.isGroupChannel;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Long getFishnetTs() {
        return this.fishnetTs;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getChannelName() {
        return this.channelName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getChannelImageUrl() {
        return this.channelImageUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCustomType() {
        return this.customType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getUnreadCount() {
        return this.unreadCount;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getContactName() {
        return this.contactName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getContactImgUri() {
        return this.contactImgUri;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    public final MPCChatChannel copy(String channelUrl, String channelName, String channelImageUrl, String customType, int unreadCount, String contactName, String contactImgUri, String phoneNumber, String subtitle, ChatPayeeUser userPaymentInfo, LastMessage lastMessage, long uniqueId, boolean isPinned, boolean isMute, String verifiedName, boolean isGroupChannel, Long fishnetTs, long createdAt) {
        Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        Intrinsics.checkNotNullParameter(customType, "customType");
        return new MPCChatChannel(channelUrl, channelName, channelImageUrl, customType, unreadCount, contactName, contactImgUri, phoneNumber, subtitle, userPaymentInfo, lastMessage, uniqueId, isPinned, isMute, verifiedName, isGroupChannel, fishnetTs, createdAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MPCChatChannel)) {
            return false;
        }
        MPCChatChannel mPCChatChannel = (MPCChatChannel) other;
        return Intrinsics.areEqual(this.channelUrl, mPCChatChannel.channelUrl) && Intrinsics.areEqual(this.channelName, mPCChatChannel.channelName) && Intrinsics.areEqual(this.channelImageUrl, mPCChatChannel.channelImageUrl) && Intrinsics.areEqual(this.customType, mPCChatChannel.customType) && this.unreadCount == mPCChatChannel.unreadCount && Intrinsics.areEqual(this.contactName, mPCChatChannel.contactName) && Intrinsics.areEqual(this.contactImgUri, mPCChatChannel.contactImgUri) && Intrinsics.areEqual(this.phoneNumber, mPCChatChannel.phoneNumber) && Intrinsics.areEqual(this.subtitle, mPCChatChannel.subtitle) && Intrinsics.areEqual(this.userPaymentInfo, mPCChatChannel.userPaymentInfo) && Intrinsics.areEqual(this.lastMessage, mPCChatChannel.lastMessage) && this.uniqueId == mPCChatChannel.uniqueId && this.isPinned == mPCChatChannel.isPinned && this.isMute == mPCChatChannel.isMute && Intrinsics.areEqual(this.verifiedName, mPCChatChannel.verifiedName) && this.isGroupChannel == mPCChatChannel.isGroupChannel && Intrinsics.areEqual(this.fishnetTs, mPCChatChannel.fishnetTs) && this.createdAt == mPCChatChannel.createdAt;
    }

    public final String getInitials() {
        String strYeAakhkZ = Lx1jI.yeAakhkZ(this.channelName);
        Intrinsics.checkNotNullExpressionValue(strYeAakhkZ, "getNameInitials(...)");
        return strYeAakhkZ;
    }

    public int hashCode() {
        int iHashCode = ((this.channelUrl.hashCode() * 31) + this.channelName.hashCode()) * 31;
        String str = this.channelImageUrl;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.customType.hashCode()) * 31) + Integer.hashCode(this.unreadCount)) * 31;
        String str2 = this.contactName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.contactImgUri;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.phoneNumber;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.subtitle;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        ChatPayeeUser chatPayeeUser = this.userPaymentInfo;
        int iHashCode7 = (iHashCode6 + (chatPayeeUser == null ? 0 : chatPayeeUser.hashCode())) * 31;
        LastMessage lastMessage = this.lastMessage;
        int iHashCode8 = (((((((iHashCode7 + (lastMessage == null ? 0 : lastMessage.hashCode())) * 31) + Long.hashCode(this.uniqueId)) * 31) + Boolean.hashCode(this.isPinned)) * 31) + Boolean.hashCode(this.isMute)) * 31;
        String str6 = this.verifiedName;
        int iHashCode9 = (((iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31) + Boolean.hashCode(this.isGroupChannel)) * 31;
        Long l10 = this.fishnetTs;
        return ((iHashCode9 + (l10 != null ? l10.hashCode() : 0)) * 31) + Long.hashCode(this.createdAt);
    }

    public String toString() {
        return "MPCChatChannel(channelUrl=" + this.channelUrl + ", channelName=" + this.channelName + ", channelImageUrl=" + this.channelImageUrl + ", customType=" + this.customType + ", unreadCount=" + this.unreadCount + ", contactName=" + this.contactName + ", contactImgUri=" + this.contactImgUri + ", phoneNumber=" + this.phoneNumber + ", subtitle=" + this.subtitle + ", userPaymentInfo=" + this.userPaymentInfo + ", lastMessage=" + this.lastMessage + ", uniqueId=" + this.uniqueId + ", isPinned=" + this.isPinned + ", isMute=" + this.isMute + ", verifiedName=" + this.verifiedName + ", isGroupChannel=" + this.isGroupChannel + ", fishnetTs=" + this.fishnetTs + ", createdAt=" + this.createdAt + ")";
    }
}
