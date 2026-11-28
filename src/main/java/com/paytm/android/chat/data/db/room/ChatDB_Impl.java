package com.paytm.android.chat.data.db.room;

import X7.bmQ.LXsi;
import androidx.room.UvR31Td;
import androidx.room.util.NUIvmoc;
import com.paytm.android.chat.data.db.room.dao.A1EmNsWL;
import com.paytm.android.chat.data.db.room.dao.DuA2vx;
import com.paytm.android.chat.data.db.room.dao.EfnyevO;
import com.paytm.android.chat.data.db.room.dao.FOuNY;
import com.paytm.android.chat.data.db.room.dao.FtRxP0tp;
import com.paytm.android.chat.data.db.room.dao.FtzTzIH2;
import com.paytm.android.chat.data.db.room.dao.Gyx10a;
import com.paytm.android.chat.data.db.room.dao.HTDmd;
import com.paytm.android.chat.data.db.room.dao.I8loLBkM;
import com.paytm.android.chat.data.db.room.dao.IJQvNt;
import com.paytm.android.chat.data.db.room.dao.KPH7ZX6;
import com.paytm.android.chat.data.db.room.dao.KeEzd6Yp;
import com.paytm.android.chat.data.db.room.dao.MHwrO;
import com.paytm.android.chat.data.db.room.dao.PNhZ1c;
import com.paytm.android.chat.data.db.room.dao.SiyNFU;
import com.paytm.android.chat.data.db.room.dao.TPlO3;
import com.paytm.android.chat.data.db.room.dao.XbU7b;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import easypay.manager.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import n6gcj6.sMYe.vCeOCsg;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;
import p524r4.HicDZW;
import subv8.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ChatDB_Impl extends ChatDB {
    public volatile Gyx10a dUI84;
    public volatile SiyNFU ivfTYNl;
    public volatile FOuNY oZ7qYn;
    public volatile PNhZ1c osx7Pl0E;
    public volatile IJQvNt q1ORKN;
    public volatile HTDmd qLLw0g;
    public volatile KeEzd6Yp rjljd6i;
    public volatile DuA2vx uTIfLNK0;
    public volatile com.paytm.android.chat.data.db.room.dao.MY3jR zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes2.dex */
    public class MY3jR extends UvR31Td {
        public MY3jR(int i10, String str, String str2) {
            super(i10, str, str2);
        }

        @Override // androidx.room.UvR31Td
        public void dropAllTables(AAnYcst aAnYcst) {
            subv8.MY3jR.eszJ2B0a(aAnYcst, "DROP TABLE IF EXISTS `SendbirdNotification`");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "DROP TABLE IF EXISTS `ChatMessageEntity`");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "DROP TABLE IF EXISTS `TBL_CHANNELS`");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "DROP TABLE IF EXISTS `TBL_USERS`");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "DROP TABLE IF EXISTS `TBL_ROLE`");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "DROP TABLE IF EXISTS `DBChannelUserEntryCrossRef`");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "DROP TABLE IF EXISTS `TBL_MESSAGE_HISTORY`");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "DROP TABLE IF EXISTS `ChatMentionUserEntity`");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "DROP TABLE IF EXISTS `TBL_MEMBERSHIP_STATE`");
        }

        @Override // androidx.room.UvR31Td
        public void onOpen(AAnYcst aAnYcst) {
            ChatDB_Impl.this.internalInitInvalidationTracker(aAnYcst);
        }

        @Override // androidx.room.UvR31Td
        public void onPreMigrate(AAnYcst aAnYcst) {
            androidx.room.util.AAnYcst.aXYSYCVY(aAnYcst);
        }

        @Override // androidx.room.UvR31Td
        public UvR31Td.MY3jR onValidateSchema(AAnYcst aAnYcst) {
            HashMap map = new HashMap(4);
            map.put("id", new NUIvmoc.MY3jR("id", SFConstants.TEXT_FORMAT, true, 1, null, 1));
            map.put("channel_url", new NUIvmoc.MY3jR("channel_url", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("payload", new NUIvmoc.MY3jR("payload", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("timestamp", new NUIvmoc.MY3jR("timestamp", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            NUIvmoc nUIvmoc = new NUIvmoc("SendbirdNotification", map, new HashSet(0), new HashSet(0));
            NUIvmoc nUIvmocAXYSYCVY = NUIvmoc.aXYSYCVY(aAnYcst, "SendbirdNotification");
            if (!nUIvmoc.equals(nUIvmocAXYSYCVY)) {
                return new UvR31Td.MY3jR(false, "SendbirdNotification(com.paytm.android.chat.data.db.room.db_entities.SendbirdNotificationEntity).\n Expected:\n" + nUIvmoc + "\n Found:\n" + nUIvmocAXYSYCVY);
            }
            HashMap map2 = new HashMap(45);
            map2.put("id", new NUIvmoc.MY3jR("id", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 1, null, 1));
            map2.put("syncState", new NUIvmoc.MY3jR("syncState", SFConstants.TEXT_FORMAT, true, 0, null, 1));
            map2.put("uniqueIdentifier", new NUIvmoc.MY3jR("uniqueIdentifier", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map2.put("messageId", new NUIvmoc.MY3jR("messageId", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map2.put("localUUID", new NUIvmoc.MY3jR("localUUID", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map2.put("uniqueKey", new NUIvmoc.MY3jR("uniqueKey", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map2.put("dHash", new NUIvmoc.MY3jR("dHash", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map2.put("messageType", new NUIvmoc.MY3jR("messageType", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map2.put("requestId", new NUIvmoc.MY3jR("requestId", SFConstants.TEXT_FORMAT, true, 0, null, 1));
            map2.put("channelUrl", new NUIvmoc.MY3jR("channelUrl", SFConstants.TEXT_FORMAT, true, 0, null, 1));
            map2.put("senderId", new NUIvmoc.MY3jR("senderId", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map2.put("senderName", new NUIvmoc.MY3jR("senderName", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map2.put("messageCustomType", new NUIvmoc.MY3jR("messageCustomType", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map2.put(PayUtility.CREATED_AT, new NUIvmoc.MY3jR(PayUtility.CREATED_AT, SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map2.put("updatedAt", new NUIvmoc.MY3jR("updatedAt", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map2.put("messageState", new NUIvmoc.MY3jR("messageState", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map2.put("readEngageEventSent", new NUIvmoc.MY3jR("readEngageEventSent", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map2.put("rawMessage", new NUIvmoc.MY3jR("rawMessage", "BLOB", false, 0, null, 1));
            map2.put("showAnim", new NUIvmoc.MY3jR("showAnim", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map2.put("messageContent", new NUIvmoc.MY3jR("messageContent", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map2.put("isOperatorMessage", new NUIvmoc.MY3jR("isOperatorMessage", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map2.put("channelType", new NUIvmoc.MY3jR("channelType", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map2.put("customType", new NUIvmoc.MY3jR("customType", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map2.put("data", new NUIvmoc.MY3jR("data", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map2.put("errorCode", new NUIvmoc.MY3jR("errorCode", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map2.put("isSilent", new NUIvmoc.MY3jR("isSilent", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map2.put("mentionType", new NUIvmoc.MY3jR("mentionType", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map2.put("sender", new NUIvmoc.MY3jR("sender", "BLOB", false, 0, null, 1));
            map2.put("parentMessageId", new NUIvmoc.MY3jR("parentMessageId", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map2.put("parentMessageText", new NUIvmoc.MY3jR("parentMessageText", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map2.put("type", new NUIvmoc.MY3jR("type", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map2.put("fileUrl", new NUIvmoc.MY3jR("fileUrl", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map2.put(HawkEyeUtils.FILE_NAME, new NUIvmoc.MY3jR(HawkEyeUtils.FILE_NAME, SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map2.put("fileDownloadManagerId", new NUIvmoc.MY3jR("fileDownloadManagerId", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map2.put("fileUriString", new NUIvmoc.MY3jR("fileUriString", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map2.put("downloadProgress", new NUIvmoc.MY3jR("downloadProgress", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map2.put("isAdmin", new NUIvmoc.MY3jR("isAdmin", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map2.put("localPayStatus", new NUIvmoc.MY3jR("localPayStatus", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map2.put("isFromNotificationReply", new NUIvmoc.MY3jR("isFromNotificationReply", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map2.put("mention_message_template", new NUIvmoc.MY3jR("mention_message_template", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map2.put("fileSize", new NUIvmoc.MY3jR("fileSize", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map2.put("thumbnail", new NUIvmoc.MY3jR("thumbnail", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map2.put("fileType", new NUIvmoc.MY3jR("fileType", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map2.put(SDKConstants.CUI_KEY_PAYMENT_STATUS, new NUIvmoc.MY3jR(SDKConstants.CUI_KEY_PAYMENT_STATUS, SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map2.put("isHidden", new NUIvmoc.MY3jR("isHidden", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            NUIvmoc nUIvmoc2 = new NUIvmoc("ChatMessageEntity", map2, new HashSet(0), new HashSet(0));
            NUIvmoc nUIvmocAXYSYCVY2 = NUIvmoc.aXYSYCVY(aAnYcst, "ChatMessageEntity");
            if (!nUIvmoc2.equals(nUIvmocAXYSYCVY2)) {
                return new UvR31Td.MY3jR(false, "ChatMessageEntity(com.paytm.android.chat.data.db.room.db_entities.ChatMessageEntity).\n Expected:\n" + nUIvmoc2 + "\n Found:\n" + nUIvmocAXYSYCVY2);
            }
            HashMap map3 = new HashMap(87);
            map3.put("uniqueIdentifier", new NUIvmoc.MY3jR("uniqueIdentifier", SFConstants.TEXT_FORMAT, true, 0, null, 1));
            map3.put("channelUrl", new NUIvmoc.MY3jR("channelUrl", SFConstants.TEXT_FORMAT, true, 1, null, 1));
            map3.put("syncState", new NUIvmoc.MY3jR("syncState", SFConstants.TEXT_FORMAT, true, 0, null, 1));
            map3.put("version", new NUIvmoc.MY3jR("version", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map3.put("membership", new NUIvmoc.MY3jR("membership", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("dhash", new NUIvmoc.MY3jR("dhash", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("uuid", new NUIvmoc.MY3jR("uuid", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("isFake", new NUIvmoc.MY3jR("isFake", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map3.put("name", new NUIvmoc.MY3jR("name", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("coverUrl", new NUIvmoc.MY3jR("coverUrl", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put(PayUtility.CREATED_AT, new NUIvmoc.MY3jR(PayUtility.CREATED_AT, SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map3.put("isPinned", new NUIvmoc.MY3jR("isPinned", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map3.put("draftMessage", new NUIvmoc.MY3jR("draftMessage", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("rawChannel", new NUIvmoc.MY3jR("rawChannel", "BLOB", false, 0, null, 1));
            map3.put("memberCount", new NUIvmoc.MY3jR("memberCount", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map3.put("myLastRead", new NUIvmoc.MY3jR("myLastRead", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map3.put("unreadMessageCount", new NUIvmoc.MY3jR("unreadMessageCount", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map3.put("unreadMentionCount", new NUIvmoc.MY3jR("unreadMentionCount", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map3.put("data", new NUIvmoc.MY3jR("data", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("createdBy", new NUIvmoc.MY3jR("createdBy", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("isBroadcast", new NUIvmoc.MY3jR("isBroadcast", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map3.put("customType", new NUIvmoc.MY3jR("customType", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("invitedAt", new NUIvmoc.MY3jR("invitedAt", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map3.put("inviter", new NUIvmoc.MY3jR("inviter", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("isDiscoverable", new NUIvmoc.MY3jR("isDiscoverable", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map3.put("isDistinct", new NUIvmoc.MY3jR("isDistinct", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map3.put("isHidden", new NUIvmoc.MY3jR("isHidden", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map3.put("isPublic", new NUIvmoc.MY3jR("isPublic", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map3.put("isPushEnabled", new NUIvmoc.MY3jR("isPushEnabled", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map3.put("joinedMemberCount", new NUIvmoc.MY3jR("joinedMemberCount", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map3.put("payAllowed", new NUIvmoc.MY3jR("payAllowed", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map3.put("requestAllowed", new NUIvmoc.MY3jR("requestAllowed", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map3.put("replyStatus", new NUIvmoc.MY3jR("replyStatus", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map3.put("isValidChannel", new NUIvmoc.MY3jR("isValidChannel", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map3.put("lastFileMessagesUpdatedAt", new NUIvmoc.MY3jR("lastFileMessagesUpdatedAt", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map3.put("channelPinnedAt", new NUIvmoc.MY3jR("channelPinnedAt", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map3.put("messageReadAt", new NUIvmoc.MY3jR("messageReadAt", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map3.put("messageDeliveredAt", new NUIvmoc.MY3jR("messageDeliveredAt", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map3.put("accRefIDType", new NUIvmoc.MY3jR("accRefIDType", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map3.put("markAsReadUpdateState", new NUIvmoc.MY3jR("markAsReadUpdateState", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("fishnetTs", new NUIvmoc.MY3jR("fishnetTs", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map3.put("messageChangeLogToken", new NUIvmoc.MY3jR("messageChangeLogToken", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("isVirtualChannel", new NUIvmoc.MY3jR("isVirtualChannel", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map3.put("messagePreview_msgId", new NUIvmoc.MY3jR("messagePreview_msgId", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map3.put("messagePreview_msgIdStr", new NUIvmoc.MY3jR("messagePreview_msgIdStr", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("messagePreview_customType", new NUIvmoc.MY3jR("messagePreview_customType", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("messagePreview_senderId", new NUIvmoc.MY3jR("messagePreview_senderId", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("messagePreview_status", new NUIvmoc.MY3jR("messagePreview_status", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("messagePreview_previewText", new NUIvmoc.MY3jR("messagePreview_previewText", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("messagePreview_previewDrawable", new NUIvmoc.MY3jR("messagePreview_previewDrawable", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("messagePreview_msgPreviewTimeStamp", new NUIvmoc.MY3jR("messagePreview_msgPreviewTimeStamp", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map3.put("messagePreview_updatedAt", new NUIvmoc.MY3jR("messagePreview_updatedAt", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map3.put("messagePreview_messagePayStatus", new NUIvmoc.MY3jR("messagePreview_messagePayStatus", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("messagePreview_isMessageHidden", new NUIvmoc.MY3jR("messagePreview_isMessageHidden", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map3.put("messagePreview_upiMsgStatus", new NUIvmoc.MY3jR("messagePreview_upiMsgStatus", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("messagePreview_amount", new NUIvmoc.MY3jR("messagePreview_amount", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put(vCeOCsg.wdMTFMrqq, new NUIvmoc.MY3jR(vCeOCsg.wdMTFMrqq, SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map3.put("lastPinnedMessage_msgId", new NUIvmoc.MY3jR("lastPinnedMessage_msgId", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map3.put("lastPinnedMessage_msgIdStr", new NUIvmoc.MY3jR("lastPinnedMessage_msgIdStr", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("lastPinnedMessage_customType", new NUIvmoc.MY3jR("lastPinnedMessage_customType", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("lastPinnedMessage_senderId", new NUIvmoc.MY3jR("lastPinnedMessage_senderId", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("lastPinnedMessage_status", new NUIvmoc.MY3jR("lastPinnedMessage_status", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("lastPinnedMessage_previewText", new NUIvmoc.MY3jR("lastPinnedMessage_previewText", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("lastPinnedMessage_previewDrawable", new NUIvmoc.MY3jR("lastPinnedMessage_previewDrawable", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("lastPinnedMessage_msgPreviewTimeStamp", new NUIvmoc.MY3jR("lastPinnedMessage_msgPreviewTimeStamp", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map3.put("lastPinnedMessage_updatedAt", new NUIvmoc.MY3jR("lastPinnedMessage_updatedAt", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map3.put("lastPinnedMessage_messagePayStatus", new NUIvmoc.MY3jR("lastPinnedMessage_messagePayStatus", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("lastPinnedMessage_isMessageHidden", new NUIvmoc.MY3jR("lastPinnedMessage_isMessageHidden", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map3.put("lastPinnedMessage_upiMsgStatus", new NUIvmoc.MY3jR("lastPinnedMessage_upiMsgStatus", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("lastPinnedMessage_amount", new NUIvmoc.MY3jR("lastPinnedMessage_amount", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("lastPinnedMessage_txnStatus", new NUIvmoc.MY3jR("lastPinnedMessage_txnStatus", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map3.put("channelMeta_chatType", new NUIvmoc.MY3jR("channelMeta_chatType", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("channelMeta_version", new NUIvmoc.MY3jR("channelMeta_version", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map3.put("channelMeta_membership", new NUIvmoc.MY3jR("channelMeta_membership", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("channelMeta_channelName", new NUIvmoc.MY3jR("channelMeta_channelName", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("channelMeta_minSupportVersion", new NUIvmoc.MY3jR("channelMeta_minSupportVersion", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("channelMeta_channelDefaultName", new NUIvmoc.MY3jR("channelMeta_channelDefaultName", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("channelMeta_behaviourType", new NUIvmoc.MY3jR("channelMeta_behaviourType", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("channelMeta_namingBehaviour", new NUIvmoc.MY3jR("channelMeta_namingBehaviour", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("channelMeta_hasSiteIdFilter", new NUIvmoc.MY3jR("channelMeta_hasSiteIdFilter", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map3.put("channelMeta_filterKey", new NUIvmoc.MY3jR("channelMeta_filterKey", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("channelMeta_filterValue", new NUIvmoc.MY3jR("channelMeta_filterValue", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("channelMeta_channelAllowedToShow", new NUIvmoc.MY3jR("channelMeta_channelAllowedToShow", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map3.put("channelMeta_channelPayStatus", new NUIvmoc.MY3jR("channelMeta_channelPayStatus", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("channelMeta_userPhoneHash", new NUIvmoc.MY3jR("channelMeta_userPhoneHash", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("channelMeta_inviteSmartLink", new NUIvmoc.MY3jR("channelMeta_inviteSmartLink", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("channelMeta_inviteSmartLinkCreatedAt", new NUIvmoc.MY3jR("channelMeta_inviteSmartLinkCreatedAt", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            HashSet hashSet = new HashSet(0);
            HashSet hashSet2 = new HashSet(2);
            hashSet2.add(new NUIvmoc.LNd998w("index_TBL_CHANNELS_uniqueIdentifier", true, Arrays.asList("uniqueIdentifier"), Arrays.asList("ASC")));
            hashSet2.add(new NUIvmoc.LNd998w("index_TBL_CHANNELS_channelUrl", false, Arrays.asList("channelUrl"), Arrays.asList("ASC")));
            NUIvmoc nUIvmoc3 = new NUIvmoc("TBL_CHANNELS", map3, hashSet, hashSet2);
            NUIvmoc nUIvmocAXYSYCVY3 = NUIvmoc.aXYSYCVY(aAnYcst, "TBL_CHANNELS");
            if (!nUIvmoc3.equals(nUIvmocAXYSYCVY3)) {
                return new UvR31Td.MY3jR(false, "TBL_CHANNELS(com.paytm.android.chat.data.db.room.entry.DBChannelEntry).\n Expected:\n" + nUIvmoc3 + "\n Found:\n" + nUIvmocAXYSYCVY3);
            }
            HashMap map4 = new HashMap(73);
            map4.put("uniqueIdentifier", new NUIvmoc.MY3jR("uniqueIdentifier", SFConstants.TEXT_FORMAT, true, 0, null, 1));
            map4.put("sendbirdUserId", new NUIvmoc.MY3jR("sendbirdUserId", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("identifier", new NUIvmoc.MY3jR("identifier", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("userPrimaryKey", new NUIvmoc.MY3jR("userPrimaryKey", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 1, null, 1));
            map4.put("isMe", new NUIvmoc.MY3jR("isMe", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map4.put("syncState", new NUIvmoc.MY3jR("syncState", SFConstants.TEXT_FORMAT, true, 0, null, 1));
            map4.put("lastSyncInfo", new NUIvmoc.MY3jR("lastSyncInfo", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("type", new NUIvmoc.MY3jR("type", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("avatarUrl", new NUIvmoc.MY3jR("avatarUrl", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("isUserFake", new NUIvmoc.MY3jR("isUserFake", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, "0", 1));
            map4.put("sendbirdUserName", new NUIvmoc.MY3jR("sendbirdUserName", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("mtDisplayName", new NUIvmoc.MY3jR("mtDisplayName", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("mtDisplayPic", new NUIvmoc.MY3jR("mtDisplayPic", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("mtDisplayColorHex", new NUIvmoc.MY3jR("mtDisplayColorHex", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("lastSeenAt", new NUIvmoc.MY3jR("lastSeenAt", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("isActive", new NUIvmoc.MY3jR("isActive", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map4.put("friendName", new NUIvmoc.MY3jR("friendName", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("friendDiscoveryKey", new NUIvmoc.MY3jR("friendDiscoveryKey", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("isBlockingMe", new NUIvmoc.MY3jR("isBlockingMe", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map4.put("isBlockedByMe", new NUIvmoc.MY3jR("isBlockedByMe", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map4.put("connectionStatus", new NUIvmoc.MY3jR("connectionStatus", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("isMuted", new NUIvmoc.MY3jR("isMuted", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map4.put("rawMember", new NUIvmoc.MY3jR("rawMember", "BLOB", false, 0, null, 1));
            map4.put("countryCode", new NUIvmoc.MY3jR("countryCode", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("phoneNumber", new NUIvmoc.MY3jR("phoneNumber", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("phoneHash", new NUIvmoc.MY3jR("phoneHash", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("contactId", new NUIvmoc.MY3jR("contactId", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("paymentIdentifier", new NUIvmoc.MY3jR("paymentIdentifier", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("paymentIdentifierType", new NUIvmoc.MY3jR("paymentIdentifierType", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("shouldShowUnmaskedMobileNo", new NUIvmoc.MY3jR("shouldShowUnmaskedMobileNo", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map4.put("contact_updated_at", new NUIvmoc.MY3jR("contact_updated_at", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map4.put("bank_subtitle", new NUIvmoc.MY3jR("bank_subtitle", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("pay_status", new NUIvmoc.MY3jR("pay_status", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("master_pay_status", new NUIvmoc.MY3jR("master_pay_status", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("shouldPersistUnMaskedPhoneNo", new NUIvmoc.MY3jR("shouldPersistUnMaskedPhoneNo", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map4.put("accRefIDType", new NUIvmoc.MY3jR("accRefIDType", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map4.put("localSync", new NUIvmoc.MY3jR("localSync", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("sendbirdSync", new NUIvmoc.MY3jR("sendbirdSync", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("mtSync", new NUIvmoc.MY3jR("mtSync", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("contactSync", new NUIvmoc.MY3jR("contactSync", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("getInfoSync", new NUIvmoc.MY3jR("getInfoSync", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("getPaymentInfoSync", new NUIvmoc.MY3jR("getPaymentInfoSync", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("pushSync", new NUIvmoc.MY3jR("pushSync", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("userMeta_name", new NUIvmoc.MY3jR("userMeta_name", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("userMeta_userType", new NUIvmoc.MY3jR("userMeta_userType", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("userMeta_locationString", new NUIvmoc.MY3jR("userMeta_locationString", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("userMeta_logoUrl", new NUIvmoc.MY3jR("userMeta_logoUrl", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("userMeta_addressString", new NUIvmoc.MY3jR("userMeta_addressString", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("userMeta_paytmChannelId", new NUIvmoc.MY3jR("userMeta_paytmChannelId", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("userMeta_registrationStatus", new NUIvmoc.MY3jR("userMeta_registrationStatus", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("userMeta_isNameMigrated", new NUIvmoc.MY3jR("userMeta_isNameMigrated", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map4.put("verifiedName", new NUIvmoc.MY3jR("verifiedName", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("verifiedNameTimeStamp", new NUIvmoc.MY3jR("verifiedNameTimeStamp", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map4.put("user_bank_model_primaryBankName", new NUIvmoc.MY3jR("user_bank_model_primaryBankName", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("name", new NUIvmoc.MY3jR("name", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put(Constants.EVENTS_BANK_NAME, new NUIvmoc.MY3jR(Constants.EVENTS_BANK_NAME, SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put(HicDZW.KEY_ACC_REF_ID, new NUIvmoc.MY3jR(HicDZW.KEY_ACC_REF_ID, SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("mobileNo", new NUIvmoc.MY3jR("mobileNo", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("mid", new NUIvmoc.MY3jR("mid", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put(HicDZW.KEY_TXN_CATEGORY, new NUIvmoc.MY3jR(HicDZW.KEY_TXN_CATEGORY, SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("vpa", new NUIvmoc.MY3jR("vpa", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("isVerifiedMerchant", new NUIvmoc.MY3jR("isVerifiedMerchant", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map4.put("bankLogoUrl", new NUIvmoc.MY3jR("bankLogoUrl", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("ifsc", new NUIvmoc.MY3jR("ifsc", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("displayName", new NUIvmoc.MY3jR("displayName", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("displayPicture", new NUIvmoc.MY3jR("displayPicture", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("displayColorHex", new NUIvmoc.MY3jR("displayColorHex", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("maskedAccNo", new NUIvmoc.MY3jR("maskedAccNo", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("user_contact_id", new NUIvmoc.MY3jR("user_contact_id", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("user_contact_name", new NUIvmoc.MY3jR("user_contact_name", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("user_contact_phoneNumber", new NUIvmoc.MY3jR("user_contact_phoneNumber", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("user_contact_profileImageUri", new NUIvmoc.MY3jR("user_contact_profileImageUri", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("user_contact_featureJson", new NUIvmoc.MY3jR("user_contact_featureJson", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            HashSet hashSet3 = new HashSet(0);
            HashSet hashSet4 = new HashSet(3);
            hashSet4.add(new NUIvmoc.LNd998w("index_TBL_USERS_uniqueIdentifier", true, Arrays.asList("uniqueIdentifier"), Arrays.asList("ASC")));
            hashSet4.add(new NUIvmoc.LNd998w("index_TBL_USERS_sendbirdUserId", false, Arrays.asList("sendbirdUserId"), Arrays.asList("ASC")));
            hashSet4.add(new NUIvmoc.LNd998w("index_TBL_USERS_identifier", false, Arrays.asList("identifier"), Arrays.asList("ASC")));
            NUIvmoc nUIvmoc4 = new NUIvmoc("TBL_USERS", map4, hashSet3, hashSet4);
            NUIvmoc nUIvmocAXYSYCVY4 = NUIvmoc.aXYSYCVY(aAnYcst, "TBL_USERS");
            if (!nUIvmoc4.equals(nUIvmocAXYSYCVY4)) {
                return new UvR31Td.MY3jR(false, "TBL_USERS(com.paytm.android.chat.data.db.room.entry.DBUserEntry).\n Expected:\n" + nUIvmoc4 + "\n Found:\n" + nUIvmocAXYSYCVY4);
            }
            HashMap map5 = new HashMap(4);
            map5.put("channelUrl", new NUIvmoc.MY3jR("channelUrl", SFConstants.TEXT_FORMAT, true, 1, null, 1));
            map5.put("sendBirdId", new NUIvmoc.MY3jR("sendBirdId", SFConstants.TEXT_FORMAT, true, 2, null, 1));
            map5.put("userRole", new NUIvmoc.MY3jR("userRole", SFConstants.TEXT_FORMAT, true, 0, null, 1));
            map5.put("misc", new NUIvmoc.MY3jR("misc", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            NUIvmoc nUIvmoc5 = new NUIvmoc("TBL_ROLE", map5, new HashSet(0), new HashSet(0));
            NUIvmoc nUIvmocAXYSYCVY5 = NUIvmoc.aXYSYCVY(aAnYcst, "TBL_ROLE");
            if (!nUIvmoc5.equals(nUIvmocAXYSYCVY5)) {
                return new UvR31Td.MY3jR(false, "TBL_ROLE(com.paytm.android.chat.data.db.room.db_entities.UserRoleEntity).\n Expected:\n" + nUIvmoc5 + "\n Found:\n" + nUIvmocAXYSYCVY5);
            }
            HashMap map6 = new HashMap(2);
            map6.put("channelUrl", new NUIvmoc.MY3jR("channelUrl", SFConstants.TEXT_FORMAT, true, 1, null, 1));
            map6.put("userPrimaryKey", new NUIvmoc.MY3jR("userPrimaryKey", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 2, null, 1));
            HashSet hashSet5 = new HashSet(0);
            HashSet hashSet6 = new HashSet(2);
            hashSet6.add(new NUIvmoc.LNd998w("index_DBChannelUserEntryCrossRef_channelUrl", false, Arrays.asList("channelUrl"), Arrays.asList("ASC")));
            hashSet6.add(new NUIvmoc.LNd998w("index_DBChannelUserEntryCrossRef_userPrimaryKey", false, Arrays.asList("userPrimaryKey"), Arrays.asList("ASC")));
            NUIvmoc nUIvmoc6 = new NUIvmoc("DBChannelUserEntryCrossRef", map6, hashSet5, hashSet6);
            NUIvmoc nUIvmocAXYSYCVY6 = NUIvmoc.aXYSYCVY(aAnYcst, "DBChannelUserEntryCrossRef");
            if (!nUIvmoc6.equals(nUIvmocAXYSYCVY6)) {
                return new UvR31Td.MY3jR(false, "DBChannelUserEntryCrossRef(com.paytm.android.chat.data.db.room.entry.DBChannelUserEntryCrossRef).\n Expected:\n" + nUIvmoc6 + "\n Found:\n" + nUIvmocAXYSYCVY6);
            }
            HashMap map7 = new HashMap(5);
            map7.put("channelUrl", new NUIvmoc.MY3jR("channelUrl", SFConstants.TEXT_FORMAT, true, 1, null, 1));
            map7.put("latestMessageId", new NUIvmoc.MY3jR("latestMessageId", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map7.put("latestMessageTs", new NUIvmoc.MY3jR("latestMessageTs", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map7.put("oldestMessageId", new NUIvmoc.MY3jR("oldestMessageId", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map7.put("oldestMessageTs", new NUIvmoc.MY3jR("oldestMessageTs", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            NUIvmoc nUIvmoc7 = new NUIvmoc("TBL_MESSAGE_HISTORY", map7, new HashSet(0), new HashSet(0));
            NUIvmoc nUIvmocAXYSYCVY7 = NUIvmoc.aXYSYCVY(aAnYcst, "TBL_MESSAGE_HISTORY");
            if (!nUIvmoc7.equals(nUIvmocAXYSYCVY7)) {
                return new UvR31Td.MY3jR(false, "TBL_MESSAGE_HISTORY(com.paytm.android.chat.data.db.room.db_entities.ChatMessageHistoryEntity).\n Expected:\n" + nUIvmoc7 + "\n Found:\n" + nUIvmocAXYSYCVY7);
            }
            HashMap map8 = new HashMap(2);
            map8.put("sbId", new NUIvmoc.MY3jR("sbId", SFConstants.TEXT_FORMAT, true, 1, null, 1));
            map8.put("sbName", new NUIvmoc.MY3jR("sbName", SFConstants.TEXT_FORMAT, true, 0, null, 1));
            NUIvmoc nUIvmoc8 = new NUIvmoc("ChatMentionUserEntity", map8, new HashSet(0), new HashSet(0));
            NUIvmoc nUIvmocAXYSYCVY8 = NUIvmoc.aXYSYCVY(aAnYcst, "ChatMentionUserEntity");
            if (!nUIvmoc8.equals(nUIvmocAXYSYCVY8)) {
                return new UvR31Td.MY3jR(false, "ChatMentionUserEntity(com.paytm.android.chat.data.db.room.db_entities.ChatUsersEntity).\n Expected:\n" + nUIvmoc8 + "\n Found:\n" + nUIvmocAXYSYCVY8);
            }
            HashMap map9 = new HashMap(3);
            map9.put("channelUrl", new NUIvmoc.MY3jR("channelUrl", SFConstants.TEXT_FORMAT, true, 1, null, 1));
            map9.put("sendBirdId", new NUIvmoc.MY3jR("sendBirdId", SFConstants.TEXT_FORMAT, true, 2, null, 1));
            map9.put("memberState", new NUIvmoc.MY3jR("memberState", SFConstants.TEXT_FORMAT, true, 0, null, 1));
            NUIvmoc nUIvmoc9 = new NUIvmoc("TBL_MEMBERSHIP_STATE", map9, new HashSet(0), new HashSet(0));
            NUIvmoc nUIvmocAXYSYCVY9 = NUIvmoc.aXYSYCVY(aAnYcst, "TBL_MEMBERSHIP_STATE");
            if (nUIvmoc9.equals(nUIvmocAXYSYCVY9)) {
                return new UvR31Td.MY3jR(true, null);
            }
            return new UvR31Td.MY3jR(false, "TBL_MEMBERSHIP_STATE(com.paytm.android.chat.data.db.room.db_entities.MemberShipStateEntity).\n Expected:\n" + nUIvmoc9 + "\n Found:\n" + nUIvmocAXYSYCVY9);
        }

        @Override // androidx.room.UvR31Td
        public void createAllTables(AAnYcst aAnYcst) {
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS `SendbirdNotification` (`id` TEXT NOT NULL, `channel_url` TEXT, `payload` TEXT, `timestamp` INTEGER, PRIMARY KEY(`id`))");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS `ChatMessageEntity` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `syncState` TEXT NOT NULL, `uniqueIdentifier` TEXT, `messageId` INTEGER NOT NULL, `localUUID` TEXT, `uniqueKey` TEXT, `dHash` TEXT, `messageType` TEXT, `requestId` TEXT NOT NULL, `channelUrl` TEXT NOT NULL, `senderId` TEXT, `senderName` TEXT, `messageCustomType` TEXT, `createdAt` INTEGER, `updatedAt` INTEGER, `messageState` INTEGER NOT NULL, `readEngageEventSent` INTEGER NOT NULL, `rawMessage` BLOB, `showAnim` INTEGER, `messageContent` TEXT, `isOperatorMessage` INTEGER NOT NULL, `channelType` TEXT, `customType` TEXT, `data` TEXT, `errorCode` INTEGER NOT NULL, `isSilent` INTEGER NOT NULL, `mentionType` TEXT, `sender` BLOB, `parentMessageId` INTEGER, `parentMessageText` TEXT, `type` TEXT, `fileUrl` TEXT, `fileName` TEXT, `fileDownloadManagerId` INTEGER, `fileUriString` TEXT, `downloadProgress` INTEGER, `isAdmin` INTEGER NOT NULL, `localPayStatus` INTEGER NOT NULL, `isFromNotificationReply` INTEGER, `mention_message_template` TEXT, `fileSize` INTEGER, `thumbnail` TEXT, `fileType` TEXT, `paymentStatus` INTEGER, `isHidden` INTEGER)");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS `TBL_CHANNELS` (`uniqueIdentifier` TEXT NOT NULL, `channelUrl` TEXT NOT NULL, `syncState` TEXT NOT NULL, `version` INTEGER NOT NULL, `membership` TEXT, `dhash` TEXT, `uuid` TEXT, `isFake` INTEGER NOT NULL, `name` TEXT, `coverUrl` TEXT, `createdAt` INTEGER, `isPinned` INTEGER NOT NULL, `draftMessage` TEXT, `rawChannel` BLOB, `memberCount` INTEGER NOT NULL, `myLastRead` INTEGER NOT NULL, `unreadMessageCount` INTEGER NOT NULL, `unreadMentionCount` INTEGER NOT NULL, `data` TEXT, `createdBy` TEXT, `isBroadcast` INTEGER NOT NULL, `customType` TEXT, `invitedAt` INTEGER NOT NULL, `inviter` TEXT, `isDiscoverable` INTEGER NOT NULL, `isDistinct` INTEGER NOT NULL, `isHidden` INTEGER NOT NULL, `isPublic` INTEGER NOT NULL, `isPushEnabled` INTEGER NOT NULL, `joinedMemberCount` INTEGER NOT NULL, `payAllowed` INTEGER NOT NULL, `requestAllowed` INTEGER NOT NULL, `replyStatus` INTEGER NOT NULL, `isValidChannel` INTEGER NOT NULL, `lastFileMessagesUpdatedAt` INTEGER, `channelPinnedAt` INTEGER, `messageReadAt` INTEGER, `messageDeliveredAt` INTEGER, `accRefIDType` INTEGER, `markAsReadUpdateState` TEXT, `fishnetTs` INTEGER, `messageChangeLogToken` TEXT, `isVirtualChannel` INTEGER, `messagePreview_msgId` INTEGER, `messagePreview_msgIdStr` TEXT, `messagePreview_customType` TEXT, `messagePreview_senderId` TEXT, `messagePreview_status` TEXT, `messagePreview_previewText` TEXT, `messagePreview_previewDrawable` TEXT, `messagePreview_msgPreviewTimeStamp` INTEGER, `messagePreview_updatedAt` INTEGER, `messagePreview_messagePayStatus` TEXT, `messagePreview_isMessageHidden` INTEGER, `messagePreview_upiMsgStatus` TEXT, `messagePreview_amount` TEXT, `messagePreview_txnStatus` INTEGER, `lastPinnedMessage_msgId` INTEGER, `lastPinnedMessage_msgIdStr` TEXT, `lastPinnedMessage_customType` TEXT, `lastPinnedMessage_senderId` TEXT, `lastPinnedMessage_status` TEXT, `lastPinnedMessage_previewText` TEXT, `lastPinnedMessage_previewDrawable` TEXT, `lastPinnedMessage_msgPreviewTimeStamp` INTEGER, `lastPinnedMessage_updatedAt` INTEGER, `lastPinnedMessage_messagePayStatus` TEXT, `lastPinnedMessage_isMessageHidden` INTEGER, `lastPinnedMessage_upiMsgStatus` TEXT, `lastPinnedMessage_amount` TEXT, `lastPinnedMessage_txnStatus` INTEGER, `channelMeta_chatType` TEXT, `channelMeta_version` INTEGER, `channelMeta_membership` TEXT, `channelMeta_channelName` TEXT, `channelMeta_minSupportVersion` TEXT, `channelMeta_channelDefaultName` TEXT, `channelMeta_behaviourType` TEXT, `channelMeta_namingBehaviour` TEXT, `channelMeta_hasSiteIdFilter` INTEGER, `channelMeta_filterKey` TEXT, `channelMeta_filterValue` TEXT, `channelMeta_channelAllowedToShow` INTEGER, `channelMeta_channelPayStatus` TEXT, `channelMeta_userPhoneHash` TEXT, `channelMeta_inviteSmartLink` TEXT, `channelMeta_inviteSmartLinkCreatedAt` INTEGER, PRIMARY KEY(`channelUrl`))");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE UNIQUE INDEX IF NOT EXISTS `index_TBL_CHANNELS_uniqueIdentifier` ON `TBL_CHANNELS` (`uniqueIdentifier`)");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE INDEX IF NOT EXISTS `index_TBL_CHANNELS_channelUrl` ON `TBL_CHANNELS` (`channelUrl`)");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS `TBL_USERS` (`uniqueIdentifier` TEXT NOT NULL, `sendbirdUserId` TEXT, `identifier` TEXT, `userPrimaryKey` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `isMe` INTEGER NOT NULL, `syncState` TEXT NOT NULL, `lastSyncInfo` TEXT, `type` TEXT, `avatarUrl` TEXT, `isUserFake` INTEGER NOT NULL DEFAULT 0, `sendbirdUserName` TEXT, `mtDisplayName` TEXT, `mtDisplayPic` TEXT, `mtDisplayColorHex` TEXT, `lastSeenAt` TEXT, `isActive` INTEGER, `friendName` TEXT, `friendDiscoveryKey` TEXT, `isBlockingMe` INTEGER NOT NULL, `isBlockedByMe` INTEGER NOT NULL, `connectionStatus` TEXT, `isMuted` INTEGER NOT NULL, `rawMember` BLOB, `countryCode` TEXT, `phoneNumber` TEXT, `phoneHash` TEXT, `contactId` TEXT, `paymentIdentifier` TEXT, `paymentIdentifierType` TEXT, `shouldShowUnmaskedMobileNo` INTEGER, `contact_updated_at` INTEGER, `bank_subtitle` TEXT, `pay_status` TEXT, `master_pay_status` TEXT, `shouldPersistUnMaskedPhoneNo` INTEGER, `accRefIDType` INTEGER, `localSync` TEXT, `sendbirdSync` TEXT, `mtSync` TEXT, `contactSync` TEXT, `getInfoSync` TEXT, `getPaymentInfoSync` TEXT, `pushSync` TEXT, `userMeta_name` TEXT, `userMeta_userType` TEXT, `userMeta_locationString` TEXT, `userMeta_logoUrl` TEXT, `userMeta_addressString` TEXT, `userMeta_paytmChannelId` TEXT, `userMeta_registrationStatus` TEXT, `userMeta_isNameMigrated` INTEGER, `verifiedName` TEXT, `verifiedNameTimeStamp` INTEGER, `user_bank_model_primaryBankName` TEXT, `name` TEXT, `bankName` TEXT, `accRefId` TEXT, `mobileNo` TEXT, `mid` TEXT, `txnCategory` TEXT, `vpa` TEXT, `isVerifiedMerchant` INTEGER, `bankLogoUrl` TEXT, `ifsc` TEXT, `displayName` TEXT, `displayPicture` TEXT, `displayColorHex` TEXT, `maskedAccNo` TEXT, `user_contact_id` TEXT, `user_contact_name` TEXT, `user_contact_phoneNumber` TEXT, `user_contact_profileImageUri` TEXT, `user_contact_featureJson` TEXT)");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE UNIQUE INDEX IF NOT EXISTS `index_TBL_USERS_uniqueIdentifier` ON `TBL_USERS` (`uniqueIdentifier`)");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE INDEX IF NOT EXISTS `index_TBL_USERS_sendbirdUserId` ON `TBL_USERS` (`sendbirdUserId`)");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE INDEX IF NOT EXISTS `index_TBL_USERS_identifier` ON `TBL_USERS` (`identifier`)");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS `TBL_ROLE` (`channelUrl` TEXT NOT NULL, `sendBirdId` TEXT NOT NULL, `userRole` TEXT NOT NULL, `misc` TEXT, PRIMARY KEY(`channelUrl`, `sendBirdId`))");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS `DBChannelUserEntryCrossRef` (`channelUrl` TEXT NOT NULL, `userPrimaryKey` INTEGER NOT NULL, PRIMARY KEY(`channelUrl`, `userPrimaryKey`))");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE INDEX IF NOT EXISTS `index_DBChannelUserEntryCrossRef_channelUrl` ON `DBChannelUserEntryCrossRef` (`channelUrl`)");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE INDEX IF NOT EXISTS `index_DBChannelUserEntryCrossRef_userPrimaryKey` ON `DBChannelUserEntryCrossRef` (`userPrimaryKey`)");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS `TBL_MESSAGE_HISTORY` (`channelUrl` TEXT NOT NULL, `latestMessageId` INTEGER, `latestMessageTs` INTEGER, `oldestMessageId` INTEGER, `oldestMessageTs` INTEGER, PRIMARY KEY(`channelUrl`))");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS `ChatMentionUserEntity` (`sbId` TEXT NOT NULL, `sbName` TEXT NOT NULL, PRIMARY KEY(`sbId`))");
            subv8.MY3jR.eszJ2B0a(aAnYcst, LXsi.Won);
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '795698b33a794c696d6d47d4e6997676')");
        }

        @Override // androidx.room.UvR31Td
        public void onCreate(AAnYcst aAnYcst) {
        }

        @Override // androidx.room.UvR31Td
        public void onPostMigrate(AAnYcst aAnYcst) {
        }
    }

    @Override // com.paytm.android.chat.data.db.room.ChatDB
    public PNhZ1c bsO5Vo() {
        PNhZ1c pNhZ1c;
        if (this.osx7Pl0E != null) {
            return this.osx7Pl0E;
        }
        synchronized (this) {
            try {
                if (this.osx7Pl0E == null) {
                    this.osx7Pl0E = new FtzTzIH2(this);
                }
                pNhZ1c = this.osx7Pl0E;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return pNhZ1c;
    }

    @Override // com.paytm.android.chat.data.db.room.ChatDB
    public FOuNY c1pvtY() {
        FOuNY fOuNY;
        if (this.oZ7qYn != null) {
            return this.oZ7qYn;
        }
        synchronized (this) {
            try {
                if (this.oZ7qYn == null) {
                    this.oZ7qYn = new MHwrO(this);
                }
                fOuNY = this.oZ7qYn;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return fOuNY;
    }

    @Override // androidx.room.Qq2TyU2J
    public void clearAllTables() {
        super.performClear(false, "SendbirdNotification", "ChatMessageEntity", "TBL_CHANNELS", "TBL_USERS", "TBL_ROLE", "DBChannelUserEntryCrossRef", "TBL_MESSAGE_HISTORY", "ChatMentionUserEntity", "TBL_MEMBERSHIP_STATE");
    }

    @Override // androidx.room.Qq2TyU2J
    public androidx.room.NUIvmoc createInvalidationTracker() {
        return new androidx.room.NUIvmoc(this, new HashMap(0), new HashMap(0), "SendbirdNotification", "ChatMessageEntity", "TBL_CHANNELS", "TBL_USERS", "TBL_ROLE", "DBChannelUserEntryCrossRef", "TBL_MESSAGE_HISTORY", "ChatMentionUserEntity", "TBL_MEMBERSHIP_STATE");
    }

    @Override // com.paytm.android.chat.data.db.room.ChatDB
    public com.paytm.android.chat.data.db.room.dao.MY3jR eImdmIyv() {
        com.paytm.android.chat.data.db.room.dao.MY3jR mY3jR;
        if (this.zPJpxWz != null) {
            return this.zPJpxWz;
        }
        synchronized (this) {
            try {
                if (this.zPJpxWz == null) {
                    this.zPJpxWz = new XbU7b(this);
                }
                mY3jR = this.zPJpxWz;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return mY3jR;
    }

    @Override // com.paytm.android.chat.data.db.room.ChatDB
    public IJQvNt eTQUrp() {
        IJQvNt iJQvNt;
        if (this.q1ORKN != null) {
            return this.q1ORKN;
        }
        synchronized (this) {
            try {
                if (this.q1ORKN == null) {
                    this.q1ORKN = new FtRxP0tp(this);
                }
                iJQvNt = this.q1ORKN;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return iJQvNt;
    }

    @Override // androidx.room.Qq2TyU2J
    public List getAutoMigrations(Map map) {
        return new ArrayList();
    }

    @Override // androidx.room.Qq2TyU2J
    public Set getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.Qq2TyU2J
    public Map getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(SiyNFU.class, KPH7ZX6.dUI84());
        map.put(PNhZ1c.class, FtzTzIH2.yiLiUsMh());
        map.put(Gyx10a.class, TPlO3.bYzRfh());
        map.put(FOuNY.class, MHwrO.rrOpSI());
        map.put(KeEzd6Yp.class, A1EmNsWL.q1ORKN());
        map.put(com.paytm.android.chat.data.db.room.dao.MY3jR.class, XbU7b.c1pvtY());
        map.put(HTDmd.class, EfnyevO.eLbhX59K());
        map.put(IJQvNt.class, FtRxP0tp.ivfTYNl());
        map.put(DuA2vx.class, I8loLBkM.zPJpxWz());
        return map;
    }

    @Override // com.paytm.android.chat.data.db.room.ChatDB
    public KeEzd6Yp jdF33N() {
        KeEzd6Yp keEzd6Yp;
        if (this.rjljd6i != null) {
            return this.rjljd6i;
        }
        synchronized (this) {
            try {
                if (this.rjljd6i == null) {
                    this.rjljd6i = new A1EmNsWL(this);
                }
                keEzd6Yp = this.rjljd6i;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return keEzd6Yp;
    }

    @Override // com.paytm.android.chat.data.db.room.ChatDB
    public DuA2vx mK94T() {
        DuA2vx duA2vx;
        if (this.uTIfLNK0 != null) {
            return this.uTIfLNK0;
        }
        synchronized (this) {
            try {
                if (this.uTIfLNK0 == null) {
                    this.uTIfLNK0 = new I8loLBkM(this);
                }
                duA2vx = this.uTIfLNK0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return duA2vx;
    }

    @Override // com.paytm.android.chat.data.db.room.ChatDB
    public Gyx10a n84TFkA9() {
        Gyx10a gyx10a;
        if (this.dUI84 != null) {
            return this.dUI84;
        }
        synchronized (this) {
            try {
                if (this.dUI84 == null) {
                    this.dUI84 = new TPlO3(this);
                }
                gyx10a = this.dUI84;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return gyx10a;
    }

    @Override // com.paytm.android.chat.data.db.room.ChatDB
    public HTDmd sMxPLer() {
        HTDmd hTDmd;
        if (this.qLLw0g != null) {
            return this.qLLw0g;
        }
        synchronized (this) {
            try {
                if (this.qLLw0g == null) {
                    this.qLLw0g = new EfnyevO(this);
                }
                hTDmd = this.qLLw0g;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return hTDmd;
    }

    @Override // com.paytm.android.chat.data.db.room.ChatDB
    public SiyNFU wtGiK9b() {
        SiyNFU siyNFU;
        if (this.ivfTYNl != null) {
            return this.ivfTYNl;
        }
        synchronized (this) {
            try {
                if (this.ivfTYNl == null) {
                    this.ivfTYNl = new KPH7ZX6(this);
                }
                siyNFU = this.ivfTYNl;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return siyNFU;
    }

    @Override // androidx.room.Qq2TyU2J
    public UvR31Td createOpenDelegate() {
        return new MY3jR(33, "795698b33a794c696d6d47d4e6997676", "22bc49e3b5b4dca97d7ff2db7f5e63f3");
    }
}
