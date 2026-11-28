package com.paytm.android.chat.data.models.messages;

import android.text.SpannableString;
import android.text.TextUtils;
import com.google.firebase.remoteconfig.ktx.rt.DxFIWmn;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytm.android.chat.bean.jsonbean.AdminMessageBean;
import com.paytm.android.chat.data.models.sync.base.CPCSyncState;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.android.chat.utils.ChatMessageState;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import net.one97.paytm.scanner.database.PaytmDbTables$ContactLogColumns;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONObject;
import p217h2.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class ChatMessageDataModel implements Comparable, Cloneable {
    public String bck;
    public String bcv;
    public String campaignId;
    public String channelUrl;
    public Long createdAt;
    public String customType;
    public Integer downloadProgress;
    public Long fileDownloadManagerId;
    public String fileName;
    public String fileType;
    public String fileUrl;
    public Boolean isCardActive;
    public boolean isForward;
    public boolean isOlderPayment;
    public boolean isReadReceiptAllowed;
    public boolean isReplyAllowed;
    public boolean isSelected;
    public boolean isTappable;
    public String localFileUri;
    public String localUUID;
    public String m_a_ver;
    private String memberNameInGroup;
    public String mentionTemplateMessage;
    public SpannableString message;
    public String messageId;
    public ChatMessageState messageState;
    public String messageType;
    public String previewText;
    public Long ptt;
    public String rawStatus;
    public String receiver_preview_text;
    private O5Z56VT6 replyModel;
    private AXWzg4r replyUIModel;
    public String requestId;
    public String sendId;
    public String senderName;
    public String sender_preview_text;
    public Boolean shouldShowPillCta;
    public boolean shouldShowShareBtn;
    public boolean showAnim;
    public boolean showStore;
    public MY3jR state;
    public String successTransferCardCtaText;
    public CPCSyncState syncState;
    public long time;
    public SpannableString title;
    public String uniqueIdentifier;
    public String uniqueKey;
    public Long updatedAt;
    public boolean showQuickReply = false;
    public boolean readEngageEventSent = false;
    public MessagePaymentStatus paymentStatus = MessagePaymentStatus.IDLE;
    public Boolean isLocallyMarkedAsPaid = Boolean.FALSE;
    public int viewType = -1;
    private boolean isFirstDate = false;
    private boolean isMessageFirstInTheDay = false;
    private boolean isMessageSentBySameUserAsAbove = false;

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        NONE,
        PENDING,
        FAILED,
        SUCCEEDED
    }

    public static ChatMessageDataModel constructFromDatabaseEntry(p552s2.MY3jR mY3jR, Boolean bool, String str) {
        return constructFromDatabaseEntry(mY3jR, bool, str, false);
    }

    public static /* synthetic */ HashMap eszJ2B0a(Bv3FS bv3FS, Type type) {
        return (HashMap) AppUtilKt.sMxPLer().fromJson(bv3FS.bean.getInstrument(), type);
    }

    public Object clone() {
        try {
            return (ChatMessageDataModel) super.clone();
        } catch (CloneNotSupportedException unused) {
            ChatMessageDataModel chatMessageDataModel = new ChatMessageDataModel();
            clone(chatMessageDataModel);
            return chatMessageDataModel;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ChatMessageDataModel) {
            return osx7Pl0E((ChatMessageDataModel) obj);
        }
        return false;
    }

    public String getLocalUUID() {
        return this.localUUID;
    }

    public String getMemberNameInGroup() {
        return this.memberNameInGroup;
    }

    public String getMentionTemplateMessage() {
        return this.mentionTemplateMessage;
    }

    public O5Z56VT6 getReplyModel() {
        return this.replyModel;
    }

    public AXWzg4r getReplyUIModel() {
        return null;
    }

    public String getSuccessTransferCardCtaText() {
        return this.successTransferCardCtaText;
    }

    public CPCSyncState getSyncState() {
        return this.syncState;
    }

    public String getUniqueIdentifier() {
        return this.uniqueIdentifier;
    }

    public String getUniqueKey() {
        return this.uniqueKey;
    }

    public int hashCode() {
        return Objects.hash(this.sendId, this.requestId);
    }

    public boolean isFirstDate() {
        return this.isFirstDate;
    }

    public boolean isMessageFirstInTheDay() {
        return this.isMessageFirstInTheDay;
    }

    public boolean isMessageSentBySameUserAsAbove() {
        return this.isMessageSentBySameUserAsAbove;
    }

    public boolean isOlderPayment() {
        return this.isOlderPayment;
    }

    public boolean isReadReceiptAllowed() {
        return this.isReadReceiptAllowed;
    }

    public boolean isReplyAllowed() {
        return this.isReplyAllowed;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public boolean isTappable() {
        return this.isTappable;
    }

    public final boolean osx7Pl0E(ChatMessageDataModel chatMessageDataModel) {
        if (!TextUtils.isEmpty(this.requestId) && !TextUtils.isEmpty(chatMessageDataModel.requestId) && this.requestId.equals(chatMessageDataModel.requestId)) {
            return true;
        }
        if (this.messageId == chatMessageDataModel.messageId && this.time == chatMessageDataModel.time) {
            return this.customType.equals(chatMessageDataModel.customType);
        }
        return false;
    }

    public void setFirstDate(boolean z10) {
        this.isFirstDate = z10;
    }

    public void setIsReadReceiptAllowed(boolean z10) {
        this.isReadReceiptAllowed = z10;
    }

    public void setLocalUUID(String str) {
        this.localUUID = str;
    }

    public void setMemberNameInGroup(String str) {
        this.memberNameInGroup = str;
    }

    public void setMessageFirstInTheDay(boolean z10) {
        this.isMessageFirstInTheDay = z10;
    }

    public void setMessageSentBySameUserAsAbove(boolean z10) {
        this.isMessageSentBySameUserAsAbove = z10;
    }

    public void setOlderPayment(boolean z10) {
        this.isOlderPayment = z10;
    }

    public void setReplyAllowed(boolean z10) {
        this.isReplyAllowed = z10;
    }

    public void setReplyModel(O5Z56VT6 o5z56vt6) {
        this.replyModel = o5z56vt6;
    }

    public void setSelected(boolean z10) {
        this.isSelected = z10;
    }

    public void setSuccessTransferCardCtaText(String str) {
        this.successTransferCardCtaText = str;
    }

    public void setSyncState(CPCSyncState cPCSyncState) {
        this.syncState = cPCSyncState;
    }

    public void setTappable(boolean z10) {
        this.isTappable = z10;
    }

    public void setUniqueIdentifier(String str) {
        this.uniqueIdentifier = str;
    }

    public void setUniqueKey(String str) {
        this.uniqueKey = str;
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0336  */
    /* JADX WARN: Code duplicated, block: B:184:0x048e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:185:0x0490  */
    /* JADX WARN: Code duplicated, block: B:186:0x0493  */
    /* JADX WARN: Code duplicated, block: B:190:0x04be  */
    /* JADX WARN: Code duplicated, block: B:191:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:193:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:194:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:196:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:197:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:200:0x04e6  */
    public static ChatMessageDataModel constructFromDatabaseEntry(p552s2.MY3jR mY3jR, Boolean bool, String str, boolean z10) {
        String str2;
        String str3;
        AdminMessageBean adminMessageBeanUTIfLNK0;
        ChatMessageDataModel chatMessageDataModel;
        ChatMessageDataModel chatMessageDataModel2;
        boolean z11;
        ChatMessageDataModel chatMessageDataModel3;
        ChatMessageDataModel chatMessageDataModel4;
        int i10;
        int i11;
        ChatMessageDataModel chatMessageDataModel5;
        ChatMessageDataModel chatMessageDataModel6;
        ChatMessageDataModel chatMessageDataModel7;
        com.paytm.android.chat.bean.jsonbean.SFMiYa reply;
        ChatMessageDataModel chatMessageDataModel8;
        int messageState;
        int i12;
        ChatMessageDataModel chatMessageDataModel9;
        com.paytm.android.chat.bean.jsonbean.SFMiYa reply2;
        new ChatMessageDataModel();
        String customType = mY3jR.getCustomType();
        String data = mY3jR.getData();
        String senderId = !TextUtils.isEmpty(mY3jR.getSenderId()) ? mY3jR.getSenderId() : str;
        boolean zEquals = str.equals(senderId);
        if (PaytmDbTables$ContactLogColumns.USER.equalsIgnoreCase(mY3jR.getMessageType())) {
            if ("UPI_REQUEST".equals(customType)) {
                VVpVRy vVpVRy = new VVpVRy();
                vVpVRy.rjljd6i((Lx1jI) AppUtilKt.sMxPLer().fromJson(data, Lx1jI.class));
                Lx1jI lx1jIOZ7qYn = vVpVRy.oZ7qYn();
                if (lx1jIOZ7qYn != null && (reply2 = lx1jIOZ7qYn.getReply()) != null) {
                    vVpVRy.setReplyModel(new O5Z56VT6(reply2.getMessageId(), reply2.getTitle(), reply2.getContent(), reply2.isLocalContent(), reply2.getUrl(), reply2.getUserId(), Integer.valueOf(reply2.getType()), Boolean.valueOf(reply2.isForward()), reply2.getSenderReplyText(), reply2.getReceiverReplyText()));
                }
                vVpVRy.customType = customType;
                vVpVRy.viewType = zEquals ? 29 : 30;
                str2 = "ptt";
                chatMessageDataModel9 = vVpVRy;
            } else {
                if ("UPI_RESPONSE".equals(customType)) {
                    SFMiYa sFMiYa = new SFMiYa();
                    sFMiYa.rjljd6i((Lx1jI) AppUtilKt.sMxPLer().fromJson(data, Lx1jI.class));
                    Lx1jI lx1jIOZ7qYn2 = sFMiYa.oZ7qYn();
                    if (lx1jIOZ7qYn2 != null && (reply = lx1jIOZ7qYn2.getReply()) != null) {
                        sFMiYa.setReplyModel(new O5Z56VT6(reply.getMessageId(), reply.getTitle(), reply.getContent(), reply.isLocalContent(), reply.getUrl(), reply.getUserId(), Integer.valueOf(reply.getType()), Boolean.valueOf(reply.isForward()), reply.getSenderReplyText(), reply.getReceiverReplyText()));
                    }
                    if (data == null || !"FAILURE".equals(sFMiYa.oZ7qYn().getMsgStatus())) {
                        sFMiYa.viewType = zEquals ? 31 : 32;
                        z11 = false;
                    } else {
                        sFMiYa.viewType = zEquals ? 25 : 26;
                        z11 = !AppUtilKt.aNB31q(zEquals, sFMiYa.oZ7qYn().getCardVisibleStatus(), customType);
                    }
                    sFMiYa.customType = customType;
                    str2 = "ptt";
                    str3 = "r_sts";
                    chatMessageDataModel7 = sFMiYa;
                } else if ("GENERIC_NOTIF".equals(customType)) {
                    LNd998w lNd998w = new LNd998w();
                    if (TextUtils.isEmpty(data)) {
                        str2 = "ptt";
                    } else {
                        str2 = "ptt";
                        lNd998w.setData((LNd998w.MY3jR) AppUtilKt.sMxPLer().fromJson(data, LNd998w.MY3jR.class));
                        if (lNd998w.getData() != null) {
                            String category = lNd998w.getData().getCategory();
                            boolean z12 = (category == null || "".equals(category)) ? false : true;
                            if (z12 && com.paytm.android.chat.utils.W7Cnq5.aXYSYCVY(category)) {
                                lNd998w.viewType = 901;
                            } else if (z12 && "generic_notif_v2".equals(category)) {
                                lNd998w.viewType = 902;
                            } else if (zEquals) {
                                lNd998w.viewType = 28;
                            } else {
                                lNd998w.viewType = 33;
                            }
                        }
                    }
                    lNd998w.customType = customType;
                    chatMessageDataModel9 = lNd998w;
                } else {
                    str2 = "ptt";
                    if ("MINI_APP_BASIC_NOTIFICATION".equals(customType)) {
                        Gyx10a gyx10a = new Gyx10a();
                        if (!TextUtils.isEmpty(data)) {
                            gyx10a.setNotifData((NUIvmoc) AppUtilKt.sMxPLer().fromJson(data, NUIvmoc.class));
                        }
                        gyx10a.viewType = 27;
                        gyx10a.customType = customType;
                        chatMessageDataModel9 = gyx10a;
                    } else {
                        if (p497q7.SFMiYa.CONTACT_MSG.equals(customType)) {
                            AAnYcst aAnYcst = new AAnYcst();
                            if (!TextUtils.isEmpty(data)) {
                                List list = (List) AppUtilKt.sMxPLer().fromJson(data, new TypeToken<List<QLaNltKD>>() { // from class: com.paytm.android.chat.data.models.messages.ChatMessageDataModel.1
                                }.getType());
                                if (list != null && list.size() > 0) {
                                    aAnYcst.isForward = ((QLaNltKD) list.get(0)).isForward;
                                }
                                aAnYcst.njNibPNp = list;
                                aAnYcst.vo5p9AUA = mY3jR.getData();
                            }
                            aAnYcst.viewType = zEquals ? 18 : 19;
                            aAnYcst.customType = customType;
                            chatMessageDataModel9 = aAnYcst;
                        } else if ("TRANSFER".equals(customType)) {
                            try {
                                final Bv3FS bv3FS = new Bv3FS();
                                bv3FS.isTransferFailed = false;
                                if (TextUtils.isEmpty(data)) {
                                    str3 = "r_sts";
                                    z11 = false;
                                } else {
                                    p433o2.MY3jR mY3jR2 = (p433o2.MY3jR) AppUtilKt.sMxPLer().fromJson(data, p433o2.MY3jR.class);
                                    bv3FS.bean = mY3jR2;
                                    if (mY3jR2 != null) {
                                        if (mY3jR2.getStatus() == 1) {
                                            bv3FS.viewType = zEquals ? 23 : 24;
                                            bv3FS.isTransferFailed = true;
                                            if (bool.booleanValue()) {
                                                str3 = "r_sts";
                                                z11 = false;
                                            } else {
                                                z11 = !AppUtilKt.ydGaB1bU(zEquals, bv3FS.bean.getCardVisibleStatus(), customType);
                                                str3 = "r_sts";
                                            }
                                        } else {
                                            if (mY3jR2.getStatus() == 0) {
                                                final Type type = new TypeToken<HashMap<String, String>>() { // from class: com.paytm.android.chat.data.models.messages.ChatMessageDataModel.2
                                                }.getType();
                                                str3 = "r_sts";
                                                bv3FS.bean.setInstrumentData((HashMap) AppUtilKt.kOOHmYh(null, new Function0() { // from class: com.paytm.android.chat.data.models.messages.GU39Hcg
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final Object invoke() {
                                                        return ChatMessageDataModel.eszJ2B0a(bv3FS, type);
                                                    }
                                                }));
                                                bv3FS.viewType = zEquals ? 21 : 22;
                                            } else {
                                                str3 = "r_sts";
                                                if (mY3jR2.getStatus() == 2) {
                                                    bv3FS.viewType = zEquals ? 21 : 22;
                                                    if (!bool.booleanValue()) {
                                                        z11 = !AppUtilKt.aNB31q(zEquals, mY3jR2.getCardVisibleStatus(), customType);
                                                    }
                                                }
                                            }
                                            z11 = false;
                                        }
                                        com.paytm.android.chat.bean.jsonbean.SFMiYa reply3 = mY3jR2.getReply();
                                        if (reply3 != null) {
                                            bv3FS.setReplyModel(new O5Z56VT6(reply3.getMessageId(), reply3.getTitle(), reply3.getContent(), reply3.isLocalContent(), reply3.getUrl(), reply3.getUserId(), Integer.valueOf(reply3.getType()), Boolean.valueOf(reply3.isForward()), reply3.getSenderReplyText(), reply3.getReceiverReplyText()));
                                        }
                                        mY3jR2.setDeeplinkUrl(AppUtilKt.supclA(mY3jR2.getDeeplinkUrl(), mY3jR.getCreatedAt()));
                                    } else {
                                        str3 = "r_sts";
                                        z11 = false;
                                    }
                                }
                                bv3FS.customType = customType;
                                chatMessageDataModel7 = bv3FS;
                            } catch (Exception e10) {
                                e10.getLocalizedMessage();
                                return null;
                            }
                        } else {
                            str3 = "r_sts";
                            if ("TRANSFER_FAIL".equals(customType)) {
                                try {
                                    Bv3FS bv3FS2 = new Bv3FS();
                                    bv3FS2.isTransferFailed = true;
                                    if (!TextUtils.isEmpty(data)) {
                                        bv3FS2.bean = (p433o2.MY3jR) AppUtilKt.sMxPLer().fromJson(data, p433o2.MY3jR.class);
                                    }
                                    bv3FS2.viewType = zEquals ? 23 : 24;
                                    p433o2.MY3jR mY3jR3 = bv3FS2.bean;
                                    if (mY3jR3 != null) {
                                        z11 = !bool.booleanValue() ? !AppUtilKt.aNB31q(zEquals, mY3jR3.getCardVisibleStatus(), customType) : false;
                                        mY3jR3.setDeeplinkUrl(AppUtilKt.supclA(mY3jR3.getDeeplinkUrl(), mY3jR.getCreatedAt()));
                                    } else {
                                        z11 = false;
                                    }
                                    bv3FS2.customType = customType;
                                    chatMessageDataModel7 = bv3FS2;
                                } catch (Exception unused) {
                                    return null;
                                }
                            } else {
                                if ("SPLIT".equals(customType)) {
                                    Jg4Z0Io9 jg4Z0Io9 = new Jg4Z0Io9();
                                    try {
                                        jg4Z0Io9.zPJpxWz(mY3jR.getChannelType());
                                        Gson gsonSMxPLer = AppUtilKt.sMxPLer();
                                        String data2 = mY3jR.getData();
                                        i10 = zEquals ? 1 : 0;
                                        SplitDataBean splitDataBean = (SplitDataBean) gsonSMxPLer.fromJson(data2, SplitDataBean.class);
                                        jg4Z0Io9.rjljd6i(splitDataBean);
                                        if (i10 != 0) {
                                            jg4Z0Io9.viewType = 906;
                                        } else {
                                            String s_data = splitDataBean.getS_data();
                                            HashMap mapZDWsfFRp = (s_data == null || "".equals(s_data)) ? null : SplitDataBean.MY3jR.zDWsfFRp(s_data);
                                            SplitDataBean.MY3jR mY3jR4 = mapZDWsfFRp != null ? (SplitDataBean.MY3jR) mapZDWsfFRp.get(str) : null;
                                            if (mapZDWsfFRp == null || mapZDWsfFRp.isEmpty() || mY3jR4 == null) {
                                                jg4Z0Io9.viewType = 907;
                                            } else {
                                                jg4Z0Io9.uTIfLNK0(mY3jR4.eszJ2B0a());
                                                jg4Z0Io9.uYRSwDm(mY3jR4.eLbhX59K().getValue());
                                                jg4Z0Io9.viewType = 905;
                                            }
                                        }
                                        jg4Z0Io9.customType = customType;
                                        chatMessageDataModel5 = jg4Z0Io9;
                                    } catch (Exception unused2) {
                                        return null;
                                    }
                                } else {
                                    i10 = zEquals ? 1 : 0;
                                    com.paytm.android.chat.bean.jsonbean.SFMiYa sFMiYa2 = (com.paytm.android.chat.bean.jsonbean.SFMiYa) AppUtilKt.sMxPLer().fromJson(data, com.paytm.android.chat.bean.jsonbean.SFMiYa.class);
                                    U080F u080f = new U080F();
                                    if (sFMiYa2 != null) {
                                        u080f.setReplyModel(new O5Z56VT6(sFMiYa2.getMessageId(), sFMiYa2.getTitle(), sFMiYa2.getContent(), sFMiYa2.isLocalContent(), sFMiYa2.getUrl(), sFMiYa2.getUserId(), Integer.valueOf(sFMiYa2.getType()), Boolean.valueOf(sFMiYa2.isForward()), sFMiYa2.getSenderReplyText(), sFMiYa2.getReceiverReplyText()));
                                        u080f.isForward = sFMiYa2.isForward();
                                    }
                                    u080f.customType = customType;
                                    if ("reply".equals(customType) || "text".equals(u080f.customType)) {
                                        if (i10 != 0) {
                                            i11 = 10;
                                        } else {
                                            i11 = 11;
                                        }
                                        u080f.viewType = i11;
                                        chatMessageDataModel5 = u080f;
                                    } else {
                                        boolean zIsEmpty = u080f.customType.isEmpty();
                                        chatMessageDataModel5 = u080f;
                                        if (zIsEmpty) {
                                            if (i10 != 0) {
                                                i11 = 10;
                                            } else {
                                                i11 = 11;
                                            }
                                            u080f.viewType = i11;
                                            chatMessageDataModel5 = u080f;
                                        }
                                    }
                                }
                                chatMessageDataModel6 = chatMessageDataModel5;
                            }
                        }
                        z11 = false;
                        chatMessageDataModel8 = chatMessageDataModel6;
                        chatMessageDataModel8.messageType = PaytmDbTables$ContactLogColumns.USER;
                        chatMessageDataModel8.sendId = senderId;
                        chatMessageDataModel8.message = SpannableString.valueOf(mY3jR.getMessageContent());
                        chatMessageDataModel8.mentionTemplateMessage = mY3jR.getMentionMessageTemplateText();
                        chatMessageDataModel8.requestId = mY3jR.getRequestId();
                        messageState = mY3jR.getMessageState();
                        if (messageState == ChatMessageState.FAILED.getValue()) {
                            chatMessageDataModel8.state = MY3jR.FAILED;
                        } else if (messageState == ChatMessageState.SENT.getValue()) {
                            chatMessageDataModel8.state = MY3jR.SUCCEEDED;
                        } else if (messageState == ChatMessageState.SENDING.getValue()) {
                            chatMessageDataModel8.state = MY3jR.PENDING;
                        } else {
                            chatMessageDataModel8.state = MY3jR.NONE;
                        }
                        i12 = chatMessageDataModel8.viewType;
                        chatMessageDataModel4 = chatMessageDataModel8;
                        if (i12 == -1) {
                            chatMessageDataModel8.viewType = i10 ^ 1;
                            chatMessageDataModel4 = chatMessageDataModel8;
                        }
                    }
                }
                i10 = zEquals ? 1 : 0;
                chatMessageDataModel8 = chatMessageDataModel7;
                chatMessageDataModel8.messageType = PaytmDbTables$ContactLogColumns.USER;
                chatMessageDataModel8.sendId = senderId;
                chatMessageDataModel8.message = SpannableString.valueOf(mY3jR.getMessageContent());
                chatMessageDataModel8.mentionTemplateMessage = mY3jR.getMentionMessageTemplateText();
                chatMessageDataModel8.requestId = mY3jR.getRequestId();
                messageState = mY3jR.getMessageState();
                if (messageState == ChatMessageState.FAILED.getValue()) {
                    chatMessageDataModel8.state = MY3jR.FAILED;
                } else if (messageState == ChatMessageState.SENT.getValue()) {
                    chatMessageDataModel8.state = MY3jR.SUCCEEDED;
                } else if (messageState == ChatMessageState.SENDING.getValue()) {
                    chatMessageDataModel8.state = MY3jR.PENDING;
                } else {
                    chatMessageDataModel8.state = MY3jR.NONE;
                }
                i12 = chatMessageDataModel8.viewType;
                chatMessageDataModel4 = chatMessageDataModel8;
                if (i12 == -1) {
                    chatMessageDataModel8.viewType = i10 ^ 1;
                    chatMessageDataModel4 = chatMessageDataModel8;
                }
            }
            str3 = "r_sts";
            i10 = zEquals ? 1 : 0;
            chatMessageDataModel6 = chatMessageDataModel9;
            z11 = false;
            chatMessageDataModel8 = chatMessageDataModel6;
            chatMessageDataModel8.messageType = PaytmDbTables$ContactLogColumns.USER;
            chatMessageDataModel8.sendId = senderId;
            chatMessageDataModel8.message = SpannableString.valueOf(mY3jR.getMessageContent());
            chatMessageDataModel8.mentionTemplateMessage = mY3jR.getMentionMessageTemplateText();
            chatMessageDataModel8.requestId = mY3jR.getRequestId();
            messageState = mY3jR.getMessageState();
            if (messageState == ChatMessageState.FAILED.getValue()) {
                chatMessageDataModel8.state = MY3jR.FAILED;
            } else if (messageState == ChatMessageState.SENT.getValue()) {
                chatMessageDataModel8.state = MY3jR.SUCCEEDED;
            } else if (messageState == ChatMessageState.SENDING.getValue()) {
                chatMessageDataModel8.state = MY3jR.PENDING;
            } else {
                chatMessageDataModel8.state = MY3jR.NONE;
            }
            i12 = chatMessageDataModel8.viewType;
            chatMessageDataModel4 = chatMessageDataModel8;
            if (i12 == -1) {
                chatMessageDataModel8.viewType = i10 ^ 1;
                chatMessageDataModel4 = chatMessageDataModel8;
            }
        } else {
            str2 = "ptt";
            str3 = "r_sts";
            if ("file".equalsIgnoreCase(mY3jR.getMessageType())) {
                com.paytm.android.chat.bean.jsonbean.RFQ3AA8 rfq3aa8 = !TextUtils.isEmpty(data) ? (com.paytm.android.chat.bean.jsonbean.RFQ3AA8) AppUtilKt.sMxPLer().fromJson(data, com.paytm.android.chat.bean.jsonbean.RFQ3AA8.class) : null;
                if ("Audio".equals(customType)) {
                    com.paytm.android.chat.data.models.messages.MY3jR mY3jR5 = new com.paytm.android.chat.data.models.messages.MY3jR();
                    mY3jR5.viewType = zEquals ? 16 : 17;
                    chatMessageDataModel3 = mY3jR5;
                } else if (SFConstants.IMAGE.equals(customType)) {
                    XbU7b xbU7b = new XbU7b();
                    if (rfq3aa8 != null) {
                        xbU7b.gmzPK = rfq3aa8.message;
                        xbU7b.njNibPNp = rfq3aa8.path;
                    }
                    xbU7b.vo5p9AUA = mY3jR.getThumbnail();
                    xbU7b.viewType = zEquals ? 14 : 15;
                    chatMessageDataModel3 = xbU7b;
                } else {
                    RFQ3AA8 rfq3aa9 = new RFQ3AA8();
                    rfq3aa9.njNibPNp = mY3jR.getFileSize().intValue();
                    rfq3aa9.viewType = zEquals ? 12 : 13;
                    chatMessageDataModel3 = rfq3aa9;
                }
                if (rfq3aa8 != null) {
                    chatMessageDataModel3.isForward = rfq3aa8.isForward;
                }
                chatMessageDataModel3.requestId = mY3jR.getRequestId();
                chatMessageDataModel3.messageType = "file";
                chatMessageDataModel3.fileUrl = mY3jR.getFileUrl();
                chatMessageDataModel3.fileName = mY3jR.getFileName();
                chatMessageDataModel3.sendId = mY3jR.getSenderId();
                int messageState2 = mY3jR.getMessageState();
                if (messageState2 == ChatMessageState.FAILED.getValue()) {
                    chatMessageDataModel3.state = MY3jR.FAILED;
                } else if (messageState2 == ChatMessageState.SENT.getValue()) {
                    chatMessageDataModel3.state = MY3jR.SUCCEEDED;
                } else if (messageState2 == ChatMessageState.SENDING.getValue()) {
                    chatMessageDataModel3.state = MY3jR.PENDING;
                } else {
                    chatMessageDataModel3.state = MY3jR.NONE;
                }
                chatMessageDataModel3.fileType = mY3jR.getType();
                if (chatMessageDataModel3.viewType == -1) {
                    chatMessageDataModel3.viewType = !zEquals ? 1 : 0;
                }
                chatMessageDataModel2 = chatMessageDataModel3;
            } else if ("admin".equalsIgnoreCase(mY3jR.getMessageType())) {
                if (customType == null || !customType.equals("GROUP_ADMM")) {
                    if (bool.booleanValue()) {
                        adminMessageBeanUTIfLNK0 = AppUtilKt.uTIfLNK0(mY3jR);
                    } else {
                        AdminMessageBean adminMessageBeanFk0tr = AppUtilKt.fk0tr(mY3jR.getMessageType(), mY3jR.getCustomType(), mY3jR.getData(), mY3jR.getMessageId(), mY3jR.getCreatedAt());
                        adminMessageBeanUTIfLNK0 = adminMessageBeanFk0tr;
                        if (adminMessageBeanFk0tr == null) {
                            return null;
                        }
                    }
                    if (DxFIWmn.baAXHCtEGjdvHjd.equals(customType)) {
                        adminMessageBeanUTIfLNK0.viewType = 20;
                        chatMessageDataModel = adminMessageBeanUTIfLNK0;
                    } else {
                        chatMessageDataModel = adminMessageBeanUTIfLNK0;
                        if (!"metadata_update".equals(customType)) {
                            adminMessageBeanUTIfLNK0.viewType = 1;
                            chatMessageDataModel = adminMessageBeanUTIfLNK0;
                        }
                    }
                } else {
                    ChatMessageDataModel chatMessageDataModel10 = (ChatMessageDataModel) AppUtilKt.sMxPLer().fromJson(data, N1vNRFSd.class);
                    chatMessageDataModel10.viewType = 904;
                    chatMessageDataModel = chatMessageDataModel10;
                }
                chatMessageDataModel.messageType = "admin";
                chatMessageDataModel2 = chatMessageDataModel;
            } else {
                ChatMessageDataModel chatMessageDataModel11 = new ChatMessageDataModel();
                chatMessageDataModel11.viewType = !zEquals ? 1 : 0;
                chatMessageDataModel2 = chatMessageDataModel11;
            }
            z11 = false;
            chatMessageDataModel4 = chatMessageDataModel2;
        }
        chatMessageDataModel4.uniqueIdentifier = mY3jR.getUniqueIdentifier();
        chatMessageDataModel4.fileDownloadManagerId = mY3jR.getFileDownloadManagerId();
        chatMessageDataModel4.syncState = mY3jR.getSyncState();
        chatMessageDataModel4.localFileUri = mY3jR.getFileUriString();
        chatMessageDataModel4.downloadProgress = mY3jR.getDownloadProgress();
        chatMessageDataModel4.customType = customType;
        chatMessageDataModel4.messageId = String.valueOf(mY3jR.getMessageId());
        chatMessageDataModel4.time = mY3jR.getCreatedAt().longValue();
        chatMessageDataModel4.createdAt = mY3jR.getCreatedAt();
        chatMessageDataModel4.updatedAt = mY3jR.getUpdatedAt();
        chatMessageDataModel4.senderName = mY3jR.getSenderName();
        chatMessageDataModel4.channelUrl = mY3jR.getChannelUrl();
        chatMessageDataModel4.messageState = ChatMessageState.intToEnum(Integer.valueOf(mY3jR.getMessageState()));
        if (data != null) {
            try {
                JSONObject jSONObject = new JSONObject(data);
                chatMessageDataModel4.campaignId = jSONObject.optString("campaignId");
                if (jSONObject.has("m_a_ver")) {
                    chatMessageDataModel4.m_a_ver = jSONObject.getString("m_a_ver");
                }
                if (jSONObject.has("sender_preview_text")) {
                    chatMessageDataModel4.sender_preview_text = jSONObject.getString("sender_preview_text");
                }
                if (jSONObject.has("receiver_preview_text")) {
                    chatMessageDataModel4.receiver_preview_text = jSONObject.getString("receiver_preview_text");
                }
                if (jSONObject.has("preview_text")) {
                    chatMessageDataModel4.previewText = jSONObject.getString("preview_text");
                }
                if (jSONObject.has("bcK")) {
                    chatMessageDataModel4.bck = jSONObject.getString("bcK");
                }
                if (jSONObject.has("bcV")) {
                    chatMessageDataModel4.bcv = jSONObject.getString("bcV");
                }
                String str4 = str3;
                if (jSONObject.has(str4)) {
                    chatMessageDataModel4.rawStatus = jSONObject.getString(str4);
                }
                String str5 = str2;
                if (jSONObject.has(str5)) {
                    chatMessageDataModel4.ptt = Long.valueOf(jSONObject.getLong(str5));
                }
                if (TextUtils.isEmpty(chatMessageDataModel4.uniqueIdentifier)) {
                    if (jSONObject.has("uniqueKey")) {
                        chatMessageDataModel4.uniqueIdentifier = jSONObject.getString("uniqueKey");
                    } else if (jSONObject.has("localUUID")) {
                        chatMessageDataModel4.uniqueIdentifier = jSONObject.getString("localUUID");
                    } else if (mY3jR.getMessageId() != 0) {
                        chatMessageDataModel4.uniqueIdentifier = String.valueOf(mY3jR.getMessageId());
                    } else if (mY3jR.getRequestId() != null) {
                        chatMessageDataModel4.uniqueIdentifier = mY3jR.getRequestId();
                    }
                }
            } catch (Exception unused3) {
            }
        }
        if (!z11 || z10) {
            return chatMessageDataModel4;
        }
        return null;
    }

    @Override // java.lang.Comparable
    public int compareTo(ChatMessageDataModel chatMessageDataModel) {
        return (int) (this.time - chatMessageDataModel.time);
    }

    public void clone(ChatMessageDataModel chatMessageDataModel) {
        chatMessageDataModel.messageType = this.messageType;
        chatMessageDataModel.sendId = this.sendId;
        chatMessageDataModel.messageId = this.messageId;
        chatMessageDataModel.uniqueIdentifier = this.uniqueIdentifier;
        chatMessageDataModel.localUUID = this.localUUID;
        chatMessageDataModel.uniqueKey = this.uniqueKey;
        chatMessageDataModel.time = this.time;
        chatMessageDataModel.customType = this.customType;
        chatMessageDataModel.state = this.state;
        chatMessageDataModel.isForward = this.isForward;
        chatMessageDataModel.fileUrl = this.fileUrl;
        chatMessageDataModel.fileName = this.fileName;
        chatMessageDataModel.message = this.message;
        chatMessageDataModel.previewText = this.previewText;
        chatMessageDataModel.fileType = this.fileType;
        chatMessageDataModel.requestId = this.requestId;
        chatMessageDataModel.showQuickReply = this.showQuickReply;
        chatMessageDataModel.readEngageEventSent = this.readEngageEventSent;
        chatMessageDataModel.campaignId = this.campaignId;
        chatMessageDataModel.showAnim = this.showAnim;
        chatMessageDataModel.showStore = this.showStore;
        chatMessageDataModel.createdAt = this.createdAt;
        chatMessageDataModel.updatedAt = this.updatedAt;
        chatMessageDataModel.messageState = this.messageState;
        chatMessageDataModel.fileDownloadManagerId = this.fileDownloadManagerId;
        chatMessageDataModel.localFileUri = this.localFileUri;
        chatMessageDataModel.downloadProgress = this.downloadProgress;
        chatMessageDataModel.m_a_ver = this.m_a_ver;
        chatMessageDataModel.sender_preview_text = this.sender_preview_text;
        chatMessageDataModel.receiver_preview_text = this.receiver_preview_text;
        chatMessageDataModel.paymentStatus = this.paymentStatus;
        chatMessageDataModel.isLocallyMarkedAsPaid = this.isLocallyMarkedAsPaid;
        chatMessageDataModel.syncState = this.syncState;
        chatMessageDataModel.viewType = this.viewType;
        chatMessageDataModel.isFirstDate = this.isFirstDate;
        chatMessageDataModel.isMessageFirstInTheDay = this.isMessageFirstInTheDay;
        chatMessageDataModel.isMessageSentBySameUserAsAbove = this.isMessageSentBySameUserAsAbove;
        chatMessageDataModel.replyModel = this.replyModel;
        chatMessageDataModel.isReadReceiptAllowed = this.isReadReceiptAllowed;
        chatMessageDataModel.isReplyAllowed = this.isReplyAllowed;
        chatMessageDataModel.isOlderPayment = this.isOlderPayment;
    }

    public void setReplyUIModel(AXWzg4r aXWzg4r) {
    }
}
