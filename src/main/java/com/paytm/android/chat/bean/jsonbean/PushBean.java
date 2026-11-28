package com.paytm.android.chat.bean.jsonbean;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: renamed from: com.paytm.android.chat.bean.jsonbean.GU39Hcg, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b$\n\u0002\u0010\u0000\n\u0002\b=\b\u0087\b\u0018\u00002\u00020\u0001Bí\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a\u0012\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001a\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010#J\u0010\u0010%\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b)\u0010(J\u0012\u0010*\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b*\u0010#J\u0012\u0010+\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b+\u0010#J\u0012\u0010,\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b,\u0010#J\u0010\u0010-\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b-\u0010.J\u0012\u0010/\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b/\u0010#J\u0010\u00100\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b0\u00101J\u0012\u00102\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b2\u0010#J\u0012\u00103\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b3\u00104J\u0010\u00105\u001a\u00020\u0015HÆ\u0003¢\u0006\u0004\b5\u00106J\u0012\u00107\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b7\u0010#J\u0012\u00108\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b8\u0010#J\u0012\u00109\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b9\u0010#J\u0018\u0010:\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aHÆ\u0003¢\u0006\u0004\b:\u0010;J\u0016\u0010<\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001aHÆ\u0003¢\u0006\u0004\b<\u0010;J\u0010\u0010=\u001a\u00020\u001eHÆ\u0003¢\u0006\u0004\b=\u0010>Jü\u0001\u0010?\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a2\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001a2\b\b\u0002\u0010\u001f\u001a\u00020\u001eHÆ\u0001¢\u0006\u0004\b?\u0010@J\u0010\u0010A\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bA\u0010#J\u0010\u0010B\u001a\u00020\rHÖ\u0001¢\u0006\u0004\bB\u0010.J\u001a\u0010E\u001a\u00020\u001e2\b\u0010D\u001a\u0004\u0018\u00010CHÖ\u0003¢\u0006\u0004\bE\u0010FR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010G\u001a\u0004\bH\u0010#\"\u0004\bI\u0010JR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010G\u001a\u0004\bK\u0010#\"\u0004\bL\u0010JR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010M\u001a\u0004\bN\u0010&\"\u0004\bO\u0010PR\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010Q\u001a\u0004\bR\u0010(\"\u0004\bS\u0010TR\"\u0010\t\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010Q\u001a\u0004\bU\u0010(\"\u0004\bV\u0010TR$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010G\u001a\u0004\bW\u0010#\"\u0004\bX\u0010JR$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010G\u001a\u0004\bY\u0010#\"\u0004\bZ\u0010JR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010G\u001a\u0004\b[\u0010#\"\u0004\b\\\u0010JR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010]\u001a\u0004\b^\u0010.\"\u0004\b_\u0010`R$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010G\u001a\u0004\ba\u0010#\"\u0004\bb\u0010JR\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010c\u001a\u0004\bd\u00101\"\u0004\be\u0010fR$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010G\u001a\u0004\bg\u0010#\"\u0004\bh\u0010JR$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010i\u001a\u0004\bj\u00104\"\u0004\bk\u0010lR\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010m\u001a\u0004\bn\u00106\"\u0004\bo\u0010pR$\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010G\u001a\u0004\bq\u0010#\"\u0004\br\u0010JR$\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010G\u001a\u0004\bs\u0010#\"\u0004\bt\u0010JR$\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010G\u001a\u0004\bu\u0010#\"\u0004\bv\u0010JR*\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010w\u001a\u0004\bx\u0010;\"\u0004\by\u0010zR(\u0010\u001d\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010w\u001a\u0004\b{\u0010;\"\u0004\b|\u0010zR\"\u0010\u001f\u001a\u00020\u001e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010}\u001a\u0004\b\u001f\u0010>\"\u0004\b~\u0010\u007f¨\u0006\u0080\u0001"}, d2 = {"Lcom/paytm/android/chat/bean/jsonbean/GU39Hcg;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "data", "customType", "Lcom/paytm/android/chat/bean/jsonbean/AAnYcst;", "channel", "", PayUtility.CREATED_AT, "messageId", "pushAlert", "message", "type", "", "unreadMessageCount", "audienceType", "Lcom/paytm/android/chat/bean/jsonbean/Lx1jI;", "sender", "pushSound", "Lcom/paytm/android/chat/bean/jsonbean/Bv3FS;", "translations", "Lcom/paytm/android/chat/bean/jsonbean/HicDZW;", "recipient", "category", "channelType", "appId", "", "Lcom/paytm/android/chat/bean/jsonbean/LNd998w;", "files", "mentionedUsers", "", "isLocalReplyMsg", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/paytm/android/chat/bean/jsonbean/AAnYcst;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lcom/paytm/android/chat/bean/jsonbean/Lx1jI;Ljava/lang/String;Lcom/paytm/android/chat/bean/jsonbean/Bv3FS;Lcom/paytm/android/chat/bean/jsonbean/HicDZW;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lcom/paytm/android/chat/bean/jsonbean/AAnYcst;", "component4", "()J", "component5", "component6", "component7", "component8", "component9", "()I", "component10", "component11", "()Lcom/paytm/android/chat/bean/jsonbean/Lx1jI;", "component12", "component13", "()Lcom/paytm/android/chat/bean/jsonbean/Bv3FS;", "component14", "()Lcom/paytm/android/chat/bean/jsonbean/HicDZW;", "component15", "component16", "component17", "component18", "()Ljava/util/List;", "component19", "component20", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/paytm/android/chat/bean/jsonbean/AAnYcst;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lcom/paytm/android/chat/bean/jsonbean/Lx1jI;Ljava/lang/String;Lcom/paytm/android/chat/bean/jsonbean/Bv3FS;Lcom/paytm/android/chat/bean/jsonbean/HicDZW;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Z)Lcom/paytm/android/chat/bean/jsonbean/GU39Hcg;", "toString", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getData", "setData", "(Ljava/lang/String;)V", "getCustomType", "setCustomType", "Lcom/paytm/android/chat/bean/jsonbean/AAnYcst;", "getChannel", "setChannel", "(Lcom/paytm/android/chat/bean/jsonbean/AAnYcst;)V", "J", "getCreatedAt", "setCreatedAt", "(J)V", "getMessageId", "setMessageId", "getPushAlert", "setPushAlert", "getMessage", "setMessage", "getType", "setType", "I", "getUnreadMessageCount", "setUnreadMessageCount", "(I)V", "getAudienceType", "setAudienceType", "Lcom/paytm/android/chat/bean/jsonbean/Lx1jI;", "getSender", "setSender", "(Lcom/paytm/android/chat/bean/jsonbean/Lx1jI;)V", "getPushSound", "setPushSound", "Lcom/paytm/android/chat/bean/jsonbean/Bv3FS;", "getTranslations", "setTranslations", "(Lcom/paytm/android/chat/bean/jsonbean/Bv3FS;)V", "Lcom/paytm/android/chat/bean/jsonbean/HicDZW;", "getRecipient", "setRecipient", "(Lcom/paytm/android/chat/bean/jsonbean/HicDZW;)V", "getCategory", "setCategory", "getChannelType", "setChannelType", "getAppId", "setAppId", "Ljava/util/List;", "getFiles", "setFiles", "(Ljava/util/List;)V", "getMentionedUsers", "setMentionedUsers", "Z", "setLocalReplyMsg", "(Z)V", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PushBean implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("app_id")
    private String appId;

    @SerializedName("audience_type")
    private String audienceType;

    @SerializedName("category")
    private String category;

    @SerializedName("channel")
    private ChannelBean channel;

    @SerializedName("channel_type")
    private String channelType;

    @SerializedName("created_at")
    private long createdAt;

    @SerializedName("custom_type")
    private String customType;

    @SerializedName("data")
    private String data;

    @SerializedName("files")
    private List<LNd998w> files;

    @SerializedName("isLocalReplyMsg")
    private boolean isLocalReplyMsg;

    @SerializedName("mentioned_users")
    private List<?> mentionedUsers;

    @SerializedName("message")
    private String message;

    @SerializedName("message_id")
    private long messageId;

    @SerializedName("push_alert")
    private String pushAlert;

    @SerializedName("push_sound")
    private String pushSound;

    @SerializedName("recipient")
    private RecipientBean recipient;

    @SerializedName("sender")
    private SenderBean sender;

    @SerializedName("translations")
    private TranslationsBean translations;

    @SerializedName("type")
    private String type;

    @SerializedName("unread_message_count")
    private int unreadMessageCount;

    public PushBean(String str, String str2, ChannelBean channel, long j10, long j11, String str3, String str4, String str5, int i10, String str6, SenderBean sender, String str7, TranslationsBean translationsBean, RecipientBean recipient, String str8, String str9, String str10, List<LNd998w> list, List<?> list2, boolean z10) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(recipient, "recipient");
        this.data = str;
        this.customType = str2;
        this.channel = channel;
        this.createdAt = j10;
        this.messageId = j11;
        this.pushAlert = str3;
        this.message = str4;
        this.type = str5;
        this.unreadMessageCount = i10;
        this.audienceType = str6;
        this.sender = sender;
        this.pushSound = str7;
        this.translations = translationsBean;
        this.recipient = recipient;
        this.category = str8;
        this.channelType = str9;
        this.appId = str10;
        this.files = list;
        this.mentionedUsers = list2;
        this.isLocalReplyMsg = z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PushBean copy$default(PushBean pushBean, String str, String str2, ChannelBean channelBean, long j10, long j11, String str3, String str4, String str5, int i10, String str6, SenderBean senderBean, String str7, TranslationsBean translationsBean, RecipientBean recipientBean, String str8, String str9, String str10, List list, List list2, boolean z10, int i11, Object obj) {
        boolean z11;
        List list3;
        String str11 = (i11 & 1) != 0 ? pushBean.data : str;
        String str12 = (i11 & 2) != 0 ? pushBean.customType : str2;
        ChannelBean channelBean2 = (i11 & 4) != 0 ? pushBean.channel : channelBean;
        long j12 = (i11 & 8) != 0 ? pushBean.createdAt : j10;
        long j13 = (i11 & 16) != 0 ? pushBean.messageId : j11;
        String str13 = (i11 & 32) != 0 ? pushBean.pushAlert : str3;
        String str14 = (i11 & 64) != 0 ? pushBean.message : str4;
        String str15 = (i11 & 128) != 0 ? pushBean.type : str5;
        int i12 = (i11 & 256) != 0 ? pushBean.unreadMessageCount : i10;
        String str16 = (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? pushBean.audienceType : str6;
        SenderBean senderBean2 = (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? pushBean.sender : senderBean;
        String str17 = (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? pushBean.pushSound : str7;
        String str18 = str11;
        TranslationsBean translationsBean2 = (i11 & 4096) != 0 ? pushBean.translations : translationsBean;
        RecipientBean recipientBean2 = (i11 & 8192) != 0 ? pushBean.recipient : recipientBean;
        String str19 = (i11 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? pushBean.category : str8;
        String str20 = (i11 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? pushBean.channelType : str9;
        String str21 = (i11 & 65536) != 0 ? pushBean.appId : str10;
        List list4 = (i11 & 131072) != 0 ? pushBean.files : list;
        List list5 = (i11 & 262144) != 0 ? pushBean.mentionedUsers : list2;
        if ((i11 & 524288) != 0) {
            list3 = list5;
            z11 = pushBean.isLocalReplyMsg;
        } else {
            z11 = z10;
            list3 = list5;
        }
        return pushBean.copy(str18, str12, channelBean2, j12, j13, str13, str14, str15, i12, str16, senderBean2, str17, translationsBean2, recipientBean2, str19, str20, str21, list4, list3, z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getAudienceType() {
        return this.audienceType;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final SenderBean getSender() {
        return this.sender;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getPushSound() {
        return this.pushSound;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final TranslationsBean getTranslations() {
        return this.translations;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final RecipientBean getRecipient() {
        return this.recipient;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getChannelType() {
        return this.channelType;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getAppId() {
        return this.appId;
    }

    public final List<LNd998w> component18() {
        return this.files;
    }

    public final List<?> component19() {
        return this.mentionedUsers;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCustomType() {
        return this.customType;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final boolean getIsLocalReplyMsg() {
        return this.isLocalReplyMsg;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ChannelBean getChannel() {
        return this.channel;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getMessageId() {
        return this.messageId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPushAlert() {
        return this.pushAlert;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getUnreadMessageCount() {
        return this.unreadMessageCount;
    }

    public final PushBean copy(String data, String customType, ChannelBean channel, long createdAt, long messageId, String pushAlert, String message, String type, int unreadMessageCount, String audienceType, SenderBean sender, String pushSound, TranslationsBean translations, RecipientBean recipient, String category, String channelType, String appId, List<LNd998w> files, List<?> mentionedUsers, boolean isLocalReplyMsg) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(recipient, "recipient");
        return new PushBean(data, customType, channel, createdAt, messageId, pushAlert, message, type, unreadMessageCount, audienceType, sender, pushSound, translations, recipient, category, channelType, appId, files, mentionedUsers, isLocalReplyMsg);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PushBean)) {
            return false;
        }
        PushBean pushBean = (PushBean) other;
        return Intrinsics.areEqual(this.data, pushBean.data) && Intrinsics.areEqual(this.customType, pushBean.customType) && Intrinsics.areEqual(this.channel, pushBean.channel) && this.createdAt == pushBean.createdAt && this.messageId == pushBean.messageId && Intrinsics.areEqual(this.pushAlert, pushBean.pushAlert) && Intrinsics.areEqual(this.message, pushBean.message) && Intrinsics.areEqual(this.type, pushBean.type) && this.unreadMessageCount == pushBean.unreadMessageCount && Intrinsics.areEqual(this.audienceType, pushBean.audienceType) && Intrinsics.areEqual(this.sender, pushBean.sender) && Intrinsics.areEqual(this.pushSound, pushBean.pushSound) && Intrinsics.areEqual(this.translations, pushBean.translations) && Intrinsics.areEqual(this.recipient, pushBean.recipient) && Intrinsics.areEqual(this.category, pushBean.category) && Intrinsics.areEqual(this.channelType, pushBean.channelType) && Intrinsics.areEqual(this.appId, pushBean.appId) && Intrinsics.areEqual(this.files, pushBean.files) && Intrinsics.areEqual(this.mentionedUsers, pushBean.mentionedUsers) && this.isLocalReplyMsg == pushBean.isLocalReplyMsg;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getAudienceType() {
        return this.audienceType;
    }

    public final String getCategory() {
        return this.category;
    }

    public final ChannelBean getChannel() {
        return this.channel;
    }

    public final String getChannelType() {
        return this.channelType;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final String getCustomType() {
        return this.customType;
    }

    public final String getData() {
        return this.data;
    }

    public final List<LNd998w> getFiles() {
        return this.files;
    }

    public final List<?> getMentionedUsers() {
        return this.mentionedUsers;
    }

    public final String getMessage() {
        return this.message;
    }

    public final long getMessageId() {
        return this.messageId;
    }

    public final String getPushAlert() {
        return this.pushAlert;
    }

    public final String getPushSound() {
        return this.pushSound;
    }

    public final RecipientBean getRecipient() {
        return this.recipient;
    }

    public final SenderBean getSender() {
        return this.sender;
    }

    public final TranslationsBean getTranslations() {
        return this.translations;
    }

    public final String getType() {
        return this.type;
    }

    public final int getUnreadMessageCount() {
        return this.unreadMessageCount;
    }

    public int hashCode() {
        String str = this.data;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.customType;
        int iHashCode2 = (((((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.channel.hashCode()) * 31) + Long.hashCode(this.createdAt)) * 31) + Long.hashCode(this.messageId)) * 31;
        String str3 = this.pushAlert;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.message;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.type;
        int iHashCode5 = (((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + Integer.hashCode(this.unreadMessageCount)) * 31;
        String str6 = this.audienceType;
        int iHashCode6 = (((iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.sender.hashCode()) * 31;
        String str7 = this.pushSound;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        TranslationsBean translationsBean = this.translations;
        int iHashCode8 = (((iHashCode7 + (translationsBean == null ? 0 : translationsBean.hashCode())) * 31) + this.recipient.hashCode()) * 31;
        String str8 = this.category;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.channelType;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.appId;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        List<LNd998w> list = this.files;
        int iHashCode12 = (iHashCode11 + (list == null ? 0 : list.hashCode())) * 31;
        List<?> list2 = this.mentionedUsers;
        return ((iHashCode12 + (list2 != null ? list2.hashCode() : 0)) * 31) + Boolean.hashCode(this.isLocalReplyMsg);
    }

    public final boolean isLocalReplyMsg() {
        return this.isLocalReplyMsg;
    }

    public final void setAppId(String str) {
        this.appId = str;
    }

    public final void setAudienceType(String str) {
        this.audienceType = str;
    }

    public final void setCategory(String str) {
        this.category = str;
    }

    public final void setChannel(ChannelBean channelBean) {
        Intrinsics.checkNotNullParameter(channelBean, "<set-?>");
        this.channel = channelBean;
    }

    public final void setChannelType(String str) {
        this.channelType = str;
    }

    public final void setCreatedAt(long j10) {
        this.createdAt = j10;
    }

    public final void setCustomType(String str) {
        this.customType = str;
    }

    public final void setData(String str) {
        this.data = str;
    }

    public final void setFiles(List<LNd998w> list) {
        this.files = list;
    }

    public final void setLocalReplyMsg(boolean z10) {
        this.isLocalReplyMsg = z10;
    }

    public final void setMentionedUsers(List<?> list) {
        this.mentionedUsers = list;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setMessageId(long j10) {
        this.messageId = j10;
    }

    public final void setPushAlert(String str) {
        this.pushAlert = str;
    }

    public final void setPushSound(String str) {
        this.pushSound = str;
    }

    public final void setRecipient(RecipientBean recipientBean) {
        Intrinsics.checkNotNullParameter(recipientBean, "<set-?>");
        this.recipient = recipientBean;
    }

    public final void setSender(SenderBean senderBean) {
        Intrinsics.checkNotNullParameter(senderBean, "<set-?>");
        this.sender = senderBean;
    }

    public final void setTranslations(TranslationsBean translationsBean) {
        this.translations = translationsBean;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final void setUnreadMessageCount(int i10) {
        this.unreadMessageCount = i10;
    }

    public String toString() {
        return "PushBean(data=" + this.data + ", customType=" + this.customType + ", channel=" + this.channel + ", createdAt=" + this.createdAt + ", messageId=" + this.messageId + ", pushAlert=" + this.pushAlert + ", message=" + this.message + ", type=" + this.type + ", unreadMessageCount=" + this.unreadMessageCount + ", audienceType=" + this.audienceType + ", sender=" + this.sender + ", pushSound=" + this.pushSound + ", translations=" + this.translations + ", recipient=" + this.recipient + ", category=" + this.category + ", channelType=" + this.channelType + ", appId=" + this.appId + ", files=" + this.files + ", mentionedUsers=" + this.mentionedUsers + ", isLocalReplyMsg=" + this.isLocalReplyMsg + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PushBean(String str, String str2, ChannelBean channelBean, long j10, long j11, String str3, String str4, String str5, int i10, String str6, SenderBean senderBean, String str7, TranslationsBean translationsBean, RecipientBean recipientBean, String str8, String str9, String str10, List list, List list2, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z11;
        long j12;
        String str11 = (i11 & 1) != 0 ? null : str;
        String str12 = (i11 & 2) != 0 ? null : str2;
        long j13 = (i11 & 8) != 0 ? 0L : j10;
        long j14 = (i11 & 16) == 0 ? j11 : 0L;
        String str13 = (i11 & 32) != 0 ? null : str3;
        String str14 = (i11 & 64) != 0 ? null : str4;
        String str15 = (i11 & 128) != 0 ? null : str5;
        int i12 = (i11 & 256) != 0 ? 0 : i10;
        String str16 = (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str6;
        String str17 = (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str7;
        TranslationsBean translationsBean2 = (i11 & 4096) != 0 ? null : translationsBean;
        String str18 = (i11 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str8;
        String str19 = (32768 & i11) != 0 ? null : str9;
        String str20 = (65536 & i11) != 0 ? null : str10;
        List list3 = (131072 & i11) != 0 ? null : list;
        List list4 = (262144 & i11) != 0 ? null : list2;
        if ((i11 & 524288) != 0) {
            z11 = false;
            j12 = j13;
        } else {
            z11 = z10;
            j12 = j13;
        }
        this(str11, str12, channelBean, j12, j14, str13, str14, str15, i12, str16, senderBean, str17, translationsBean2, recipientBean, str18, str19, str20, list3, list4, z11);
    }
}
