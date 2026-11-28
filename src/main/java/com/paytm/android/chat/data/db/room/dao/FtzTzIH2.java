package com.paytm.android.chat.data.db.room.dao;

import com.paytm.android.chat.bean.mapper.MapperMessage;
import com.paytm.android.chat.data.models.sync.base.CPCSyncState;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import p012a8.QSF.unxpZGuGQEiNMG;
import p184g0.JD.AKXHYEfN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class FtzTzIH2 extends PNhZ1c {
    public final androidx.room.JQAVH aXYSYCVY = new MY3jR();
    public final androidx.room.GU39Hcg eLbhX59K = new AAnYcst();
    public final androidx.room.Qq2TyU2J eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public class AAnYcst extends androidx.room.GU39Hcg {
        public AAnYcst() {
        }

        @Override // androidx.room.GU39Hcg
        public String createQuery() {
            return "UPDATE OR REPLACE `ChatMessageEntity` SET `id` = ?,`syncState` = ?,`uniqueIdentifier` = ?,`messageId` = ?,`localUUID` = ?,`uniqueKey` = ?,`dHash` = ?,`messageType` = ?,`requestId` = ?,`channelUrl` = ?,`senderId` = ?,`senderName` = ?,`messageCustomType` = ?,`createdAt` = ?,`updatedAt` = ?,`messageState` = ?,`readEngageEventSent` = ?,`rawMessage` = ?,`showAnim` = ?,`messageContent` = ?,`isOperatorMessage` = ?,`channelType` = ?,`customType` = ?,`data` = ?,`errorCode` = ?,`isSilent` = ?,`mentionType` = ?,`sender` = ?,`parentMessageId` = ?,`parentMessageText` = ?,`type` = ?,`fileUrl` = ?,`fileName` = ?,`fileDownloadManagerId` = ?,`fileUriString` = ?,`downloadProgress` = ?,`isAdmin` = ?,`localPayStatus` = ?,`isFromNotificationReply` = ?,`mention_message_template` = ?,`fileSize` = ?,`thumbnail` = ?,`fileType` = ?,`paymentStatus` = ?,`isHidden` = ? WHERE `id` = ?";
        }

        @Override // androidx.room.GU39Hcg
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void bind(subv8.LNd998w lNd998w, p552s2.MY3jR mY3jR) {
            lNd998w.sMxPLer(1, mY3jR.getId());
            lNd998w.mdZSo(2, FtzTzIH2.this.m7KrVcu(mY3jR.getSyncState()));
            if (mY3jR.getUniqueIdentifier() == null) {
                lNd998w.eImdmIyv(3);
            } else {
                lNd998w.mdZSo(3, mY3jR.getUniqueIdentifier());
            }
            lNd998w.sMxPLer(4, mY3jR.getMessageId());
            if (mY3jR.getLocalUUID() == null) {
                lNd998w.eImdmIyv(5);
            } else {
                lNd998w.mdZSo(5, mY3jR.getLocalUUID());
            }
            if (mY3jR.getUniqueKey() == null) {
                lNd998w.eImdmIyv(6);
            } else {
                lNd998w.mdZSo(6, mY3jR.getUniqueKey());
            }
            if (mY3jR.getDHash() == null) {
                lNd998w.eImdmIyv(7);
            } else {
                lNd998w.mdZSo(7, mY3jR.getDHash());
            }
            if (mY3jR.getMessageType() == null) {
                lNd998w.eImdmIyv(8);
            } else {
                lNd998w.mdZSo(8, mY3jR.getMessageType());
            }
            if (mY3jR.getRequestId() == null) {
                lNd998w.eImdmIyv(9);
            } else {
                lNd998w.mdZSo(9, mY3jR.getRequestId());
            }
            if (mY3jR.getChannelUrl() == null) {
                lNd998w.eImdmIyv(10);
            } else {
                lNd998w.mdZSo(10, mY3jR.getChannelUrl());
            }
            if (mY3jR.getSenderId() == null) {
                lNd998w.eImdmIyv(11);
            } else {
                lNd998w.mdZSo(11, mY3jR.getSenderId());
            }
            if (mY3jR.getSenderName() == null) {
                lNd998w.eImdmIyv(12);
            } else {
                lNd998w.mdZSo(12, mY3jR.getSenderName());
            }
            if (mY3jR.getMessageCustomType() == null) {
                lNd998w.eImdmIyv(13);
            } else {
                lNd998w.mdZSo(13, mY3jR.getMessageCustomType());
            }
            if (mY3jR.getCreatedAt() == null) {
                lNd998w.eImdmIyv(14);
            } else {
                lNd998w.sMxPLer(14, mY3jR.getCreatedAt().longValue());
            }
            if (mY3jR.getUpdatedAt() == null) {
                lNd998w.eImdmIyv(15);
            } else {
                lNd998w.sMxPLer(15, mY3jR.getUpdatedAt().longValue());
            }
            lNd998w.sMxPLer(16, mY3jR.getMessageState());
            lNd998w.sMxPLer(17, mY3jR.getReadEngageEventSent() ? 1L : 0L);
            if (mY3jR.getRawMessage() == null) {
                lNd998w.eImdmIyv(18);
            } else {
                lNd998w.c1pvtY(18, mY3jR.getRawMessage());
            }
            Integer numValueOf = mY3jR.getShowAnim() == null ? null : Integer.valueOf(mY3jR.getShowAnim().booleanValue() ? 1 : 0);
            if (numValueOf == null) {
                lNd998w.eImdmIyv(19);
            } else {
                lNd998w.sMxPLer(19, numValueOf.intValue());
            }
            if (mY3jR.getMessageContent() == null) {
                lNd998w.eImdmIyv(20);
            } else {
                lNd998w.mdZSo(20, mY3jR.getMessageContent());
            }
            lNd998w.sMxPLer(21, mY3jR.isOperatorMessage() ? 1L : 0L);
            if (mY3jR.getChannelType() == null) {
                lNd998w.eImdmIyv(22);
            } else {
                lNd998w.mdZSo(22, mY3jR.getChannelType());
            }
            if (mY3jR.getCustomType() == null) {
                lNd998w.eImdmIyv(23);
            } else {
                lNd998w.mdZSo(23, mY3jR.getCustomType());
            }
            if (mY3jR.getData() == null) {
                lNd998w.eImdmIyv(24);
            } else {
                lNd998w.mdZSo(24, mY3jR.getData());
            }
            lNd998w.sMxPLer(25, mY3jR.getErrorCode());
            lNd998w.sMxPLer(26, mY3jR.isSilent() ? 1L : 0L);
            if (mY3jR.getMentionType() == null) {
                lNd998w.eImdmIyv(27);
            } else {
                lNd998w.mdZSo(27, mY3jR.getMentionType());
            }
            if (mY3jR.getSender() == null) {
                lNd998w.eImdmIyv(28);
            } else {
                lNd998w.c1pvtY(28, mY3jR.getSender());
            }
            if (mY3jR.getParentMessageId() == null) {
                lNd998w.eImdmIyv(29);
            } else {
                lNd998w.sMxPLer(29, mY3jR.getParentMessageId().longValue());
            }
            if (mY3jR.getParentMessageText() == null) {
                lNd998w.eImdmIyv(30);
            } else {
                lNd998w.mdZSo(30, mY3jR.getParentMessageText());
            }
            if (mY3jR.getType() == null) {
                lNd998w.eImdmIyv(31);
            } else {
                lNd998w.mdZSo(31, mY3jR.getType());
            }
            if (mY3jR.getFileUrl() == null) {
                lNd998w.eImdmIyv(32);
            } else {
                lNd998w.mdZSo(32, mY3jR.getFileUrl());
            }
            if (mY3jR.getFileName() == null) {
                lNd998w.eImdmIyv(33);
            } else {
                lNd998w.mdZSo(33, mY3jR.getFileName());
            }
            if (mY3jR.getFileDownloadManagerId() == null) {
                lNd998w.eImdmIyv(34);
            } else {
                lNd998w.sMxPLer(34, mY3jR.getFileDownloadManagerId().longValue());
            }
            if (mY3jR.getFileUriString() == null) {
                lNd998w.eImdmIyv(35);
            } else {
                lNd998w.mdZSo(35, mY3jR.getFileUriString());
            }
            if (mY3jR.getDownloadProgress() == null) {
                lNd998w.eImdmIyv(36);
            } else {
                lNd998w.sMxPLer(36, mY3jR.getDownloadProgress().intValue());
            }
            lNd998w.sMxPLer(37, mY3jR.isAdmin() ? 1L : 0L);
            lNd998w.sMxPLer(38, mY3jR.getLocalPayStatus() ? 1L : 0L);
            Integer numValueOf2 = mY3jR.isFromNotificationReply() == null ? null : Integer.valueOf(mY3jR.isFromNotificationReply().booleanValue() ? 1 : 0);
            if (numValueOf2 == null) {
                lNd998w.eImdmIyv(39);
            } else {
                lNd998w.sMxPLer(39, numValueOf2.intValue());
            }
            if (mY3jR.getMentionMessageTemplateText() == null) {
                lNd998w.eImdmIyv(40);
            } else {
                lNd998w.mdZSo(40, mY3jR.getMentionMessageTemplateText());
            }
            if (mY3jR.getFileSize() == null) {
                lNd998w.eImdmIyv(41);
            } else {
                lNd998w.sMxPLer(41, mY3jR.getFileSize().intValue());
            }
            if (mY3jR.getThumbnail() == null) {
                lNd998w.eImdmIyv(42);
            } else {
                lNd998w.mdZSo(42, mY3jR.getThumbnail());
            }
            if (mY3jR.getFileType() == null) {
                lNd998w.eImdmIyv(43);
            } else {
                lNd998w.mdZSo(43, mY3jR.getFileType());
            }
            if (mY3jR.getPaymentStatus() == null) {
                lNd998w.eImdmIyv(44);
            } else {
                lNd998w.sMxPLer(44, mY3jR.getPaymentStatus().intValue());
            }
            Integer numValueOf3 = mY3jR.isHidden() != null ? Integer.valueOf(mY3jR.isHidden().booleanValue() ? 1 : 0) : null;
            if (numValueOf3 == null) {
                lNd998w.eImdmIyv(45);
            } else {
                lNd998w.sMxPLer(45, numValueOf3.intValue());
            }
            lNd998w.sMxPLer(46, mY3jR.getId());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public class LNd998w extends androidx.room.paging.RFQ3AA8 {
        public LNd998w(androidx.room.CWlPQz9u cWlPQz9u, androidx.room.Qq2TyU2J qq2TyU2J, String... strArr) {
            super(cWlPQz9u, qq2TyU2J, strArr);
        }

        public static /* synthetic */ List uYRSwDm(LNd998w lNd998w, androidx.room.CWlPQz9u cWlPQz9u, subv8.AAnYcst aAnYcst) {
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Boolean boolValueOf3;
            lNd998w.getClass();
            subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB(cWlPQz9u.zDWsfFRp());
            cWlPQz9u.eLbhX59K().invoke(lNd998wIqeJCB);
            try {
                int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "id");
                int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "syncState");
                int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "uniqueIdentifier");
                int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "messageId");
                int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localUUID");
                int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "uniqueKey");
                int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dHash");
                int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "messageType");
                int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "requestId");
                int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "channelUrl");
                int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "senderId");
                int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "senderName");
                int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "messageCustomType");
                int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, PayUtility.CREATED_AT);
                int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "updatedAt");
                int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "messageState");
                int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "readEngageEventSent");
                int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "rawMessage");
                int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "showAnim");
                int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "messageContent");
                int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isOperatorMessage");
                int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "channelType");
                int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "customType");
                int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "data");
                int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "errorCode");
                int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isSilent");
                int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mentionType");
                int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sender");
                int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "parentMessageId");
                int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "parentMessageText");
                int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "type");
                int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "fileUrl");
                int iZDWsfFRp33 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, HawkEyeUtils.FILE_NAME);
                int iZDWsfFRp34 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "fileDownloadManagerId");
                int iZDWsfFRp35 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "fileUriString");
                int iZDWsfFRp36 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "downloadProgress");
                int iZDWsfFRp37 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isAdmin");
                int iZDWsfFRp38 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localPayStatus");
                int iZDWsfFRp39 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isFromNotificationReply");
                int iZDWsfFRp40 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mention_message_template");
                int iZDWsfFRp41 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "fileSize");
                int iZDWsfFRp42 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "thumbnail");
                int iZDWsfFRp43 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "fileType");
                int iZDWsfFRp44 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, SDKConstants.CUI_KEY_PAYMENT_STATUS);
                int iZDWsfFRp45 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isHidden");
                ArrayList arrayList = new ArrayList();
                while (lNd998wIqeJCB.iQJlO()) {
                    ArrayList arrayList2 = arrayList;
                    p552s2.MY3jR mY3jR = new p552s2.MY3jR();
                    int i10 = iZDWsfFRp13;
                    int i11 = iZDWsfFRp14;
                    mY3jR.setId(lNd998wIqeJCB.getLong(iZDWsfFRp));
                    int i12 = iZDWsfFRp;
                    mY3jR.setSyncState(FtzTzIH2.this.rrOpSI(lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2)));
                    mY3jR.setUniqueIdentifier(lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp3));
                    int i13 = iZDWsfFRp2;
                    int i14 = iZDWsfFRp3;
                    mY3jR.setMessageId(lNd998wIqeJCB.getLong(iZDWsfFRp4));
                    mY3jR.setLocalUUID(lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5));
                    mY3jR.setUniqueKey(lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6));
                    mY3jR.setDHash(lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7));
                    mY3jR.setMessageType(lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8));
                    mY3jR.setRequestId(lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp9));
                    mY3jR.setChannelUrl(lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10));
                    mY3jR.setSenderId(lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11));
                    mY3jR.setSenderName(lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp12));
                    mY3jR.setMessageCustomType(lNd998wIqeJCB.isNull(i10) ? null : lNd998wIqeJCB.xtQACAHT(i10));
                    mY3jR.setCreatedAt(lNd998wIqeJCB.isNull(i11) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i11)));
                    int i15 = iZDWsfFRp15;
                    mY3jR.setUpdatedAt(lNd998wIqeJCB.isNull(i15) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i15)));
                    int i16 = iZDWsfFRp16;
                    mY3jR.setMessageState((int) lNd998wIqeJCB.getLong(i16));
                    int i17 = iZDWsfFRp4;
                    int i18 = iZDWsfFRp17;
                    mY3jR.setReadEngageEventSent(((int) lNd998wIqeJCB.getLong(i18)) != 0);
                    int i19 = iZDWsfFRp18;
                    mY3jR.setRawMessage(lNd998wIqeJCB.isNull(i19) ? null : lNd998wIqeJCB.getBlob(i19));
                    int i20 = iZDWsfFRp19;
                    Integer numValueOf = lNd998wIqeJCB.isNull(i20) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i20));
                    if (numValueOf == null) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                    }
                    mY3jR.setShowAnim(boolValueOf);
                    int i21 = iZDWsfFRp20;
                    mY3jR.setMessageContent(lNd998wIqeJCB.isNull(i21) ? null : lNd998wIqeJCB.xtQACAHT(i21));
                    int i22 = iZDWsfFRp5;
                    int i23 = iZDWsfFRp21;
                    mY3jR.setOperatorMessage(((int) lNd998wIqeJCB.getLong(i23)) != 0);
                    int i24 = iZDWsfFRp22;
                    mY3jR.setChannelType(lNd998wIqeJCB.isNull(i24) ? null : lNd998wIqeJCB.xtQACAHT(i24));
                    int i25 = iZDWsfFRp23;
                    mY3jR.setCustomType(lNd998wIqeJCB.isNull(i25) ? null : lNd998wIqeJCB.xtQACAHT(i25));
                    iZDWsfFRp24 = iZDWsfFRp24;
                    mY3jR.setData(lNd998wIqeJCB.isNull(iZDWsfFRp24) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp24));
                    int i26 = iZDWsfFRp25;
                    mY3jR.setErrorCode((int) lNd998wIqeJCB.getLong(i26));
                    int i27 = iZDWsfFRp26;
                    mY3jR.setSilent(((int) lNd998wIqeJCB.getLong(i27)) != 0);
                    int i28 = iZDWsfFRp27;
                    mY3jR.setMentionType(lNd998wIqeJCB.isNull(i28) ? null : lNd998wIqeJCB.xtQACAHT(i28));
                    int i29 = iZDWsfFRp28;
                    mY3jR.setSender(lNd998wIqeJCB.isNull(i29) ? null : lNd998wIqeJCB.getBlob(i29));
                    iZDWsfFRp29 = iZDWsfFRp29;
                    mY3jR.setParentMessageId(lNd998wIqeJCB.isNull(iZDWsfFRp29) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp29)));
                    iZDWsfFRp30 = iZDWsfFRp30;
                    mY3jR.setParentMessageText(lNd998wIqeJCB.isNull(iZDWsfFRp30) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp30));
                    iZDWsfFRp31 = iZDWsfFRp31;
                    mY3jR.setType(lNd998wIqeJCB.isNull(iZDWsfFRp31) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp31));
                    iZDWsfFRp32 = iZDWsfFRp32;
                    mY3jR.setFileUrl(lNd998wIqeJCB.isNull(iZDWsfFRp32) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp32));
                    iZDWsfFRp33 = iZDWsfFRp33;
                    mY3jR.setFileName(lNd998wIqeJCB.isNull(iZDWsfFRp33) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp33));
                    iZDWsfFRp34 = iZDWsfFRp34;
                    mY3jR.setFileDownloadManagerId(lNd998wIqeJCB.isNull(iZDWsfFRp34) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp34)));
                    iZDWsfFRp35 = iZDWsfFRp35;
                    mY3jR.setFileUriString(lNd998wIqeJCB.isNull(iZDWsfFRp35) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp35));
                    int i30 = iZDWsfFRp36;
                    mY3jR.setDownloadProgress(lNd998wIqeJCB.isNull(i30) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i30)));
                    int i31 = iZDWsfFRp37;
                    mY3jR.setAdmin(((int) lNd998wIqeJCB.getLong(i31)) != 0);
                    int i32 = iZDWsfFRp38;
                    mY3jR.setLocalPayStatus(((int) lNd998wIqeJCB.getLong(i32)) != 0);
                    int i33 = iZDWsfFRp39;
                    Integer numValueOf2 = lNd998wIqeJCB.isNull(i33) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i33));
                    if (numValueOf2 == null) {
                        boolValueOf2 = null;
                    } else {
                        boolValueOf2 = Boolean.valueOf(numValueOf2.intValue() != 0);
                    }
                    mY3jR.setFromNotificationReply(boolValueOf2);
                    int i34 = iZDWsfFRp40;
                    mY3jR.setMentionMessageTemplateText(lNd998wIqeJCB.isNull(i34) ? null : lNd998wIqeJCB.xtQACAHT(i34));
                    int i35 = iZDWsfFRp41;
                    mY3jR.setFileSize(lNd998wIqeJCB.isNull(i35) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i35)));
                    int i36 = iZDWsfFRp42;
                    mY3jR.setThumbnail(lNd998wIqeJCB.isNull(i36) ? null : lNd998wIqeJCB.xtQACAHT(i36));
                    int i37 = iZDWsfFRp43;
                    mY3jR.setFileType(lNd998wIqeJCB.isNull(i37) ? null : lNd998wIqeJCB.xtQACAHT(i37));
                    int i38 = iZDWsfFRp44;
                    mY3jR.setPaymentStatus(lNd998wIqeJCB.isNull(i38) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i38)));
                    int i39 = iZDWsfFRp45;
                    Integer numValueOf3 = lNd998wIqeJCB.isNull(i39) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i39));
                    if (numValueOf3 == null) {
                        boolValueOf3 = null;
                    } else {
                        boolValueOf3 = Boolean.valueOf(numValueOf3.intValue() != 0);
                    }
                    mY3jR.setHidden(boolValueOf3);
                    arrayList2.add(mY3jR);
                    iZDWsfFRp43 = i37;
                    iZDWsfFRp5 = i22;
                    iZDWsfFRp20 = i21;
                    iZDWsfFRp22 = i24;
                    iZDWsfFRp26 = i27;
                    iZDWsfFRp27 = i28;
                    iZDWsfFRp36 = i30;
                    iZDWsfFRp4 = i17;
                    arrayList = arrayList2;
                    iZDWsfFRp17 = i18;
                    iZDWsfFRp18 = i19;
                    iZDWsfFRp19 = i20;
                    iZDWsfFRp16 = i16;
                    iZDWsfFRp21 = i23;
                    iZDWsfFRp25 = i26;
                    iZDWsfFRp28 = i29;
                    iZDWsfFRp23 = i25;
                    iZDWsfFRp38 = i32;
                    iZDWsfFRp39 = i33;
                    iZDWsfFRp37 = i31;
                    iZDWsfFRp40 = i34;
                    iZDWsfFRp41 = i35;
                    iZDWsfFRp42 = i36;
                    iZDWsfFRp13 = i10;
                    iZDWsfFRp3 = i14;
                    iZDWsfFRp44 = i38;
                    iZDWsfFRp45 = i39;
                    iZDWsfFRp = i12;
                    iZDWsfFRp2 = i13;
                    iZDWsfFRp15 = i15;
                    iZDWsfFRp14 = i11;
                }
                return arrayList;
            } finally {
                lNd998wIqeJCB.close();
            }
        }

        @Override // androidx.room.paging.RFQ3AA8
        public Object rjljd6i(final androidx.room.CWlPQz9u cWlPQz9u, int i10, Continuation continuation) {
            return androidx.room.util.AAnYcst.osx7Pl0E(FtzTzIH2.this.eszJ2B0a, true, false, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.HUx1xD
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FtzTzIH2.LNd998w.uYRSwDm(this.njNibPNp, cWlPQz9u, (subv8.AAnYcst) obj);
                }
            }, continuation);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public class MY3jR extends androidx.room.JQAVH {
        public MY3jR() {
        }

        @Override // androidx.room.JQAVH
        public String createQuery() {
            return "INSERT OR REPLACE INTO `ChatMessageEntity` (`id`,`syncState`,`uniqueIdentifier`,`messageId`,`localUUID`,`uniqueKey`,`dHash`,`messageType`,`requestId`,`channelUrl`,`senderId`,`senderName`,`messageCustomType`,`createdAt`,`updatedAt`,`messageState`,`readEngageEventSent`,`rawMessage`,`showAnim`,`messageContent`,`isOperatorMessage`,`channelType`,`customType`,`data`,`errorCode`,`isSilent`,`mentionType`,`sender`,`parentMessageId`,`parentMessageText`,`type`,`fileUrl`,`fileName`,`fileDownloadManagerId`,`fileUriString`,`downloadProgress`,`isAdmin`,`localPayStatus`,`isFromNotificationReply`,`mention_message_template`,`fileSize`,`thumbnail`,`fileType`,`paymentStatus`,`isHidden`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void bind(subv8.LNd998w lNd998w, p552s2.MY3jR mY3jR) {
            lNd998w.sMxPLer(1, mY3jR.getId());
            lNd998w.mdZSo(2, FtzTzIH2.this.m7KrVcu(mY3jR.getSyncState()));
            if (mY3jR.getUniqueIdentifier() == null) {
                lNd998w.eImdmIyv(3);
            } else {
                lNd998w.mdZSo(3, mY3jR.getUniqueIdentifier());
            }
            lNd998w.sMxPLer(4, mY3jR.getMessageId());
            if (mY3jR.getLocalUUID() == null) {
                lNd998w.eImdmIyv(5);
            } else {
                lNd998w.mdZSo(5, mY3jR.getLocalUUID());
            }
            if (mY3jR.getUniqueKey() == null) {
                lNd998w.eImdmIyv(6);
            } else {
                lNd998w.mdZSo(6, mY3jR.getUniqueKey());
            }
            if (mY3jR.getDHash() == null) {
                lNd998w.eImdmIyv(7);
            } else {
                lNd998w.mdZSo(7, mY3jR.getDHash());
            }
            if (mY3jR.getMessageType() == null) {
                lNd998w.eImdmIyv(8);
            } else {
                lNd998w.mdZSo(8, mY3jR.getMessageType());
            }
            if (mY3jR.getRequestId() == null) {
                lNd998w.eImdmIyv(9);
            } else {
                lNd998w.mdZSo(9, mY3jR.getRequestId());
            }
            if (mY3jR.getChannelUrl() == null) {
                lNd998w.eImdmIyv(10);
            } else {
                lNd998w.mdZSo(10, mY3jR.getChannelUrl());
            }
            if (mY3jR.getSenderId() == null) {
                lNd998w.eImdmIyv(11);
            } else {
                lNd998w.mdZSo(11, mY3jR.getSenderId());
            }
            if (mY3jR.getSenderName() == null) {
                lNd998w.eImdmIyv(12);
            } else {
                lNd998w.mdZSo(12, mY3jR.getSenderName());
            }
            if (mY3jR.getMessageCustomType() == null) {
                lNd998w.eImdmIyv(13);
            } else {
                lNd998w.mdZSo(13, mY3jR.getMessageCustomType());
            }
            if (mY3jR.getCreatedAt() == null) {
                lNd998w.eImdmIyv(14);
            } else {
                lNd998w.sMxPLer(14, mY3jR.getCreatedAt().longValue());
            }
            if (mY3jR.getUpdatedAt() == null) {
                lNd998w.eImdmIyv(15);
            } else {
                lNd998w.sMxPLer(15, mY3jR.getUpdatedAt().longValue());
            }
            lNd998w.sMxPLer(16, mY3jR.getMessageState());
            lNd998w.sMxPLer(17, mY3jR.getReadEngageEventSent() ? 1L : 0L);
            if (mY3jR.getRawMessage() == null) {
                lNd998w.eImdmIyv(18);
            } else {
                lNd998w.c1pvtY(18, mY3jR.getRawMessage());
            }
            Integer numValueOf = mY3jR.getShowAnim() == null ? null : Integer.valueOf(mY3jR.getShowAnim().booleanValue() ? 1 : 0);
            if (numValueOf == null) {
                lNd998w.eImdmIyv(19);
            } else {
                lNd998w.sMxPLer(19, numValueOf.intValue());
            }
            if (mY3jR.getMessageContent() == null) {
                lNd998w.eImdmIyv(20);
            } else {
                lNd998w.mdZSo(20, mY3jR.getMessageContent());
            }
            lNd998w.sMxPLer(21, mY3jR.isOperatorMessage() ? 1L : 0L);
            if (mY3jR.getChannelType() == null) {
                lNd998w.eImdmIyv(22);
            } else {
                lNd998w.mdZSo(22, mY3jR.getChannelType());
            }
            if (mY3jR.getCustomType() == null) {
                lNd998w.eImdmIyv(23);
            } else {
                lNd998w.mdZSo(23, mY3jR.getCustomType());
            }
            if (mY3jR.getData() == null) {
                lNd998w.eImdmIyv(24);
            } else {
                lNd998w.mdZSo(24, mY3jR.getData());
            }
            lNd998w.sMxPLer(25, mY3jR.getErrorCode());
            lNd998w.sMxPLer(26, mY3jR.isSilent() ? 1L : 0L);
            if (mY3jR.getMentionType() == null) {
                lNd998w.eImdmIyv(27);
            } else {
                lNd998w.mdZSo(27, mY3jR.getMentionType());
            }
            if (mY3jR.getSender() == null) {
                lNd998w.eImdmIyv(28);
            } else {
                lNd998w.c1pvtY(28, mY3jR.getSender());
            }
            if (mY3jR.getParentMessageId() == null) {
                lNd998w.eImdmIyv(29);
            } else {
                lNd998w.sMxPLer(29, mY3jR.getParentMessageId().longValue());
            }
            if (mY3jR.getParentMessageText() == null) {
                lNd998w.eImdmIyv(30);
            } else {
                lNd998w.mdZSo(30, mY3jR.getParentMessageText());
            }
            if (mY3jR.getType() == null) {
                lNd998w.eImdmIyv(31);
            } else {
                lNd998w.mdZSo(31, mY3jR.getType());
            }
            if (mY3jR.getFileUrl() == null) {
                lNd998w.eImdmIyv(32);
            } else {
                lNd998w.mdZSo(32, mY3jR.getFileUrl());
            }
            if (mY3jR.getFileName() == null) {
                lNd998w.eImdmIyv(33);
            } else {
                lNd998w.mdZSo(33, mY3jR.getFileName());
            }
            if (mY3jR.getFileDownloadManagerId() == null) {
                lNd998w.eImdmIyv(34);
            } else {
                lNd998w.sMxPLer(34, mY3jR.getFileDownloadManagerId().longValue());
            }
            if (mY3jR.getFileUriString() == null) {
                lNd998w.eImdmIyv(35);
            } else {
                lNd998w.mdZSo(35, mY3jR.getFileUriString());
            }
            if (mY3jR.getDownloadProgress() == null) {
                lNd998w.eImdmIyv(36);
            } else {
                lNd998w.sMxPLer(36, mY3jR.getDownloadProgress().intValue());
            }
            lNd998w.sMxPLer(37, mY3jR.isAdmin() ? 1L : 0L);
            lNd998w.sMxPLer(38, mY3jR.getLocalPayStatus() ? 1L : 0L);
            Integer numValueOf2 = mY3jR.isFromNotificationReply() == null ? null : Integer.valueOf(mY3jR.isFromNotificationReply().booleanValue() ? 1 : 0);
            if (numValueOf2 == null) {
                lNd998w.eImdmIyv(39);
            } else {
                lNd998w.sMxPLer(39, numValueOf2.intValue());
            }
            if (mY3jR.getMentionMessageTemplateText() == null) {
                lNd998w.eImdmIyv(40);
            } else {
                lNd998w.mdZSo(40, mY3jR.getMentionMessageTemplateText());
            }
            if (mY3jR.getFileSize() == null) {
                lNd998w.eImdmIyv(41);
            } else {
                lNd998w.sMxPLer(41, mY3jR.getFileSize().intValue());
            }
            if (mY3jR.getThumbnail() == null) {
                lNd998w.eImdmIyv(42);
            } else {
                lNd998w.mdZSo(42, mY3jR.getThumbnail());
            }
            if (mY3jR.getFileType() == null) {
                lNd998w.eImdmIyv(43);
            } else {
                lNd998w.mdZSo(43, mY3jR.getFileType());
            }
            if (mY3jR.getPaymentStatus() == null) {
                lNd998w.eImdmIyv(44);
            } else {
                lNd998w.sMxPLer(44, mY3jR.getPaymentStatus().intValue());
            }
            Integer numValueOf3 = mY3jR.isHidden() != null ? Integer.valueOf(mY3jR.isHidden().booleanValue() ? 1 : 0) : null;
            if (numValueOf3 == null) {
                lNd998w.eImdmIyv(45);
            } else {
                lNd998w.sMxPLer(45, numValueOf3.intValue());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static /* synthetic */ class N1vNRFSd {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[CPCSyncState.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[CPCSyncState.UNSYNCED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[CPCSyncState.SYNCED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public class RFQ3AA8 implements Function1 {
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public RFQ3AA8(String str, String str2) {
            this.njNibPNp = str;
            this.vo5p9AUA = str2;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Unit invoke(subv8.LNd998w lNd998w) {
            String str = this.njNibPNp;
            if (str == null) {
                lNd998w.eImdmIyv(1);
            } else {
                lNd998w.mdZSo(1, str);
            }
            String str2 = this.vo5p9AUA;
            if (str2 == null) {
                lNd998w.eImdmIyv(2);
            } else {
                lNd998w.mdZSo(2, str2);
            }
            String str3 = this.vo5p9AUA;
            if (str3 == null) {
                lNd998w.eImdmIyv(3);
            } else {
                lNd998w.mdZSo(3, str3);
            }
            return Unit.INSTANCE;
        }
    }

    public FtzTzIH2(androidx.room.Qq2TyU2J qq2TyU2J) {
        this.eszJ2B0a = qq2TyU2J;
    }

    public static /* synthetic */ List bsO5Vo(String str, List list, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB(str);
        try {
            Iterator it2 = list.iterator();
            int i10 = 1;
            while (it2.hasNext()) {
                String str2 = (String) it2.next();
                if (str2 == null) {
                    lNd998wIqeJCB.eImdmIyv(i10);
                } else {
                    lNd998wIqeJCB.mdZSo(i10, str2);
                }
                i10++;
            }
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = null;
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(0) ? null : lNd998wIqeJCB.xtQACAHT(0);
                if (!lNd998wIqeJCB.isNull(1)) {
                    strXtQACAHT = lNd998wIqeJCB.xtQACAHT(1);
                }
                arrayList.add(new p402n2.LNd998w(strXtQACAHT2, strXtQACAHT));
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Unit c1pvtY(Long l10, long j10, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("Update ChatMessageEntity SET fileDownloadManagerId = ?, downloadProgress = CASE WHEN ? is NULL THEN NULL ELSE downloadProgress END  WHERE messageId = ?");
        try {
            if (l10 == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.sMxPLer(1, l10.longValue());
            }
            if (l10 == null) {
                lNd998wIqeJCB.eImdmIyv(2);
            } else {
                lNd998wIqeJCB.sMxPLer(2, l10.longValue());
            }
            lNd998wIqeJCB.sMxPLer(3, j10);
            lNd998wIqeJCB.iQJlO();
            Unit unit = Unit.INSTANCE;
            lNd998wIqeJCB.close();
            return unit;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public static /* synthetic */ List d3penA(FtzTzIH2 ftzTzIH2, String str, int i10, subv8.AAnYcst aAnYcst) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        ftzTzIH2.getClass();
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM ChatMessageEntity WHERE channelUrl = ? AND messageType == 'file' GROUP BY uniqueIdentifier ORDER BY createdAt DESC LIMIT ?");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            lNd998wIqeJCB.sMxPLer(2, i10);
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "id");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "syncState");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "uniqueIdentifier");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "messageId");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localUUID");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "uniqueKey");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dHash");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "messageType");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "requestId");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "channelUrl");
            int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "senderId");
            int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "senderName");
            int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "messageCustomType");
            int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, PayUtility.CREATED_AT);
            int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "updatedAt");
            int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "messageState");
            int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "readEngageEventSent");
            int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "rawMessage");
            int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "showAnim");
            int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "messageContent");
            int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isOperatorMessage");
            int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "channelType");
            int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "customType");
            int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "data");
            int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "errorCode");
            int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isSilent");
            int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mentionType");
            int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sender");
            int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "parentMessageId");
            int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "parentMessageText");
            int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "type");
            int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "fileUrl");
            int iZDWsfFRp33 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, HawkEyeUtils.FILE_NAME);
            int iZDWsfFRp34 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "fileDownloadManagerId");
            int iZDWsfFRp35 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "fileUriString");
            int iZDWsfFRp36 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "downloadProgress");
            int iZDWsfFRp37 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isAdmin");
            int iZDWsfFRp38 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localPayStatus");
            int iZDWsfFRp39 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isFromNotificationReply");
            int iZDWsfFRp40 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mention_message_template");
            int iZDWsfFRp41 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "fileSize");
            int iZDWsfFRp42 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "thumbnail");
            int iZDWsfFRp43 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "fileType");
            int iZDWsfFRp44 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, SDKConstants.CUI_KEY_PAYMENT_STATUS);
            int iZDWsfFRp45 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isHidden");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                ArrayList arrayList2 = arrayList;
                p552s2.MY3jR mY3jR = new p552s2.MY3jR();
                int i11 = iZDWsfFRp13;
                int i12 = iZDWsfFRp14;
                mY3jR.setId(lNd998wIqeJCB.getLong(iZDWsfFRp));
                mY3jR.setSyncState(ftzTzIH2.rrOpSI(lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2)));
                Boolean boolValueOf3 = null;
                mY3jR.setUniqueIdentifier(lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp3));
                int i13 = iZDWsfFRp2;
                int i14 = iZDWsfFRp3;
                mY3jR.setMessageId(lNd998wIqeJCB.getLong(iZDWsfFRp4));
                mY3jR.setLocalUUID(lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5));
                mY3jR.setUniqueKey(lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6));
                mY3jR.setDHash(lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7));
                mY3jR.setMessageType(lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8));
                mY3jR.setRequestId(lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp9));
                mY3jR.setChannelUrl(lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10));
                mY3jR.setSenderId(lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11));
                mY3jR.setSenderName(lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp12));
                mY3jR.setMessageCustomType(lNd998wIqeJCB.isNull(i11) ? null : lNd998wIqeJCB.xtQACAHT(i11));
                mY3jR.setCreatedAt(lNd998wIqeJCB.isNull(i12) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i12)));
                iZDWsfFRp15 = iZDWsfFRp15;
                mY3jR.setUpdatedAt(lNd998wIqeJCB.isNull(iZDWsfFRp15) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp15)));
                int i15 = iZDWsfFRp16;
                mY3jR.setMessageState((int) lNd998wIqeJCB.getLong(i15));
                int i16 = iZDWsfFRp4;
                iZDWsfFRp17 = iZDWsfFRp17;
                mY3jR.setReadEngageEventSent(((int) lNd998wIqeJCB.getLong(iZDWsfFRp17)) != 0);
                int i17 = iZDWsfFRp18;
                mY3jR.setRawMessage(lNd998wIqeJCB.isNull(i17) ? null : lNd998wIqeJCB.getBlob(i17));
                int i18 = iZDWsfFRp19;
                Integer numValueOf = lNd998wIqeJCB.isNull(i18) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i18));
                if (numValueOf == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                mY3jR.setShowAnim(boolValueOf);
                int i19 = iZDWsfFRp20;
                mY3jR.setMessageContent(lNd998wIqeJCB.isNull(i19) ? null : lNd998wIqeJCB.xtQACAHT(i19));
                int i20 = iZDWsfFRp5;
                int i21 = iZDWsfFRp21;
                mY3jR.setOperatorMessage(((int) lNd998wIqeJCB.getLong(i21)) != 0);
                int i22 = iZDWsfFRp22;
                mY3jR.setChannelType(lNd998wIqeJCB.isNull(i22) ? null : lNd998wIqeJCB.xtQACAHT(i22));
                int i23 = iZDWsfFRp23;
                mY3jR.setCustomType(lNd998wIqeJCB.isNull(i23) ? null : lNd998wIqeJCB.xtQACAHT(i23));
                iZDWsfFRp24 = iZDWsfFRp24;
                mY3jR.setData(lNd998wIqeJCB.isNull(iZDWsfFRp24) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp24));
                int i24 = iZDWsfFRp25;
                mY3jR.setErrorCode((int) lNd998wIqeJCB.getLong(i24));
                int i25 = iZDWsfFRp26;
                mY3jR.setSilent(((int) lNd998wIqeJCB.getLong(i25)) != 0);
                int i26 = iZDWsfFRp27;
                mY3jR.setMentionType(lNd998wIqeJCB.isNull(i26) ? null : lNd998wIqeJCB.xtQACAHT(i26));
                int i27 = iZDWsfFRp28;
                mY3jR.setSender(lNd998wIqeJCB.isNull(i27) ? null : lNd998wIqeJCB.getBlob(i27));
                iZDWsfFRp29 = iZDWsfFRp29;
                mY3jR.setParentMessageId(lNd998wIqeJCB.isNull(iZDWsfFRp29) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp29)));
                iZDWsfFRp30 = iZDWsfFRp30;
                mY3jR.setParentMessageText(lNd998wIqeJCB.isNull(iZDWsfFRp30) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp30));
                iZDWsfFRp31 = iZDWsfFRp31;
                mY3jR.setType(lNd998wIqeJCB.isNull(iZDWsfFRp31) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp31));
                iZDWsfFRp32 = iZDWsfFRp32;
                mY3jR.setFileUrl(lNd998wIqeJCB.isNull(iZDWsfFRp32) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp32));
                iZDWsfFRp33 = iZDWsfFRp33;
                mY3jR.setFileName(lNd998wIqeJCB.isNull(iZDWsfFRp33) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp33));
                iZDWsfFRp34 = iZDWsfFRp34;
                mY3jR.setFileDownloadManagerId(lNd998wIqeJCB.isNull(iZDWsfFRp34) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp34)));
                iZDWsfFRp35 = iZDWsfFRp35;
                mY3jR.setFileUriString(lNd998wIqeJCB.isNull(iZDWsfFRp35) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp35));
                int i28 = iZDWsfFRp36;
                mY3jR.setDownloadProgress(lNd998wIqeJCB.isNull(i28) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i28)));
                int i29 = iZDWsfFRp37;
                mY3jR.setAdmin(((int) lNd998wIqeJCB.getLong(i29)) != 0);
                int i30 = iZDWsfFRp38;
                mY3jR.setLocalPayStatus(((int) lNd998wIqeJCB.getLong(i30)) != 0);
                int i31 = iZDWsfFRp39;
                Integer numValueOf2 = lNd998wIqeJCB.isNull(i31) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i31));
                if (numValueOf2 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf2.intValue() != 0);
                }
                mY3jR.setFromNotificationReply(boolValueOf2);
                int i32 = iZDWsfFRp40;
                mY3jR.setMentionMessageTemplateText(lNd998wIqeJCB.isNull(i32) ? null : lNd998wIqeJCB.xtQACAHT(i32));
                int i33 = iZDWsfFRp41;
                mY3jR.setFileSize(lNd998wIqeJCB.isNull(i33) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i33)));
                int i34 = iZDWsfFRp42;
                mY3jR.setThumbnail(lNd998wIqeJCB.isNull(i34) ? null : lNd998wIqeJCB.xtQACAHT(i34));
                int i35 = iZDWsfFRp43;
                mY3jR.setFileType(lNd998wIqeJCB.isNull(i35) ? null : lNd998wIqeJCB.xtQACAHT(i35));
                int i36 = iZDWsfFRp44;
                mY3jR.setPaymentStatus(lNd998wIqeJCB.isNull(i36) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i36)));
                int i37 = iZDWsfFRp45;
                Integer numValueOf3 = lNd998wIqeJCB.isNull(i37) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i37));
                if (numValueOf3 != null) {
                    boolValueOf3 = Boolean.valueOf(numValueOf3.intValue() != 0);
                }
                mY3jR.setHidden(boolValueOf3);
                arrayList2.add(mY3jR);
                iZDWsfFRp43 = i35;
                iZDWsfFRp5 = i20;
                iZDWsfFRp20 = i19;
                iZDWsfFRp22 = i22;
                iZDWsfFRp26 = i25;
                iZDWsfFRp27 = i26;
                iZDWsfFRp36 = i28;
                iZDWsfFRp4 = i16;
                arrayList = arrayList2;
                iZDWsfFRp18 = i17;
                iZDWsfFRp19 = i18;
                iZDWsfFRp16 = i15;
                iZDWsfFRp21 = i21;
                iZDWsfFRp25 = i24;
                iZDWsfFRp28 = i27;
                iZDWsfFRp23 = i23;
                iZDWsfFRp38 = i30;
                iZDWsfFRp39 = i31;
                iZDWsfFRp37 = i29;
                iZDWsfFRp40 = i32;
                iZDWsfFRp41 = i33;
                iZDWsfFRp42 = i34;
                iZDWsfFRp3 = i14;
                iZDWsfFRp14 = i12;
                iZDWsfFRp44 = i36;
                iZDWsfFRp45 = i37;
                iZDWsfFRp2 = i13;
                iZDWsfFRp13 = i11;
                iZDWsfFRp = iZDWsfFRp;
            }
            ArrayList arrayList3 = arrayList;
            lNd998wIqeJCB.close();
            return arrayList3;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public static /* synthetic */ Unit eImdmIyv(boolean z10, long j10, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("Update ChatMessageEntity SET showAnim = ? WHERE messageId = ?");
        try {
            lNd998wIqeJCB.sMxPLer(1, z10 ? 1L : 0L);
            lNd998wIqeJCB.sMxPLer(2, j10);
            lNd998wIqeJCB.iQJlO();
            return Unit.INSTANCE;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Unit egsKh(String str, long j10, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("Update ChatMessageEntity SET fileUriString = ?, downloadProgress = CASE WHEN ? is NULL THEN NULL ELSE downloadProgress END WHERE messageId = ?");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(2);
            } else {
                lNd998wIqeJCB.mdZSo(2, str);
            }
            lNd998wIqeJCB.sMxPLer(3, j10);
            lNd998wIqeJCB.iQJlO();
            Unit unit = Unit.INSTANCE;
            lNd998wIqeJCB.close();
            return unit;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public static /* synthetic */ Unit f4bPf(boolean z10, long j10, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("Update ChatMessageEntity SET localPayStatus = ? WHERE messageId = ?");
        try {
            lNd998wIqeJCB.sMxPLer(1, z10 ? 1L : 0L);
            lNd998wIqeJCB.sMxPLer(2, j10);
            lNd998wIqeJCB.iQJlO();
            return Unit.INSTANCE;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ List fk0tr(FtzTzIH2 ftzTzIH2, long j10, subv8.AAnYcst aAnYcst) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        ftzTzIH2.getClass();
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM ChatMessageEntity WHERE (updatedAt != null AND updatedAt >= ?) OR createdAt >= ? GROUP BY uniqueIdentifier ORDER BY updatedAt,createdAt");
        try {
            lNd998wIqeJCB.sMxPLer(1, j10);
            lNd998wIqeJCB.sMxPLer(2, j10);
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "id");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "syncState");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "uniqueIdentifier");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "messageId");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localUUID");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "uniqueKey");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dHash");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "messageType");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "requestId");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "channelUrl");
            int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "senderId");
            int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "senderName");
            int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "messageCustomType");
            int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, PayUtility.CREATED_AT);
            int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "updatedAt");
            int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "messageState");
            int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "readEngageEventSent");
            int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "rawMessage");
            int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "showAnim");
            int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "messageContent");
            int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isOperatorMessage");
            int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "channelType");
            int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "customType");
            int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "data");
            int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "errorCode");
            int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isSilent");
            int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mentionType");
            int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sender");
            int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "parentMessageId");
            int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "parentMessageText");
            int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "type");
            int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "fileUrl");
            int iZDWsfFRp33 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, HawkEyeUtils.FILE_NAME);
            int iZDWsfFRp34 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "fileDownloadManagerId");
            int iZDWsfFRp35 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "fileUriString");
            int iZDWsfFRp36 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "downloadProgress");
            int iZDWsfFRp37 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isAdmin");
            int iZDWsfFRp38 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localPayStatus");
            int iZDWsfFRp39 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isFromNotificationReply");
            int iZDWsfFRp40 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mention_message_template");
            int iZDWsfFRp41 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "fileSize");
            int iZDWsfFRp42 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "thumbnail");
            int iZDWsfFRp43 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "fileType");
            int iZDWsfFRp44 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, SDKConstants.CUI_KEY_PAYMENT_STATUS);
            int iZDWsfFRp45 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isHidden");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                ArrayList arrayList2 = arrayList;
                p552s2.MY3jR mY3jR = new p552s2.MY3jR();
                int i10 = iZDWsfFRp13;
                int i11 = iZDWsfFRp14;
                mY3jR.setId(lNd998wIqeJCB.getLong(iZDWsfFRp));
                mY3jR.setSyncState(ftzTzIH2.rrOpSI(lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2)));
                Boolean boolValueOf3 = null;
                mY3jR.setUniqueIdentifier(lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp3));
                int i12 = iZDWsfFRp;
                int i13 = iZDWsfFRp2;
                mY3jR.setMessageId(lNd998wIqeJCB.getLong(iZDWsfFRp4));
                mY3jR.setLocalUUID(lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5));
                mY3jR.setUniqueKey(lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6));
                mY3jR.setDHash(lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7));
                mY3jR.setMessageType(lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8));
                mY3jR.setRequestId(lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp9));
                mY3jR.setChannelUrl(lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10));
                mY3jR.setSenderId(lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11));
                mY3jR.setSenderName(lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp12));
                mY3jR.setMessageCustomType(lNd998wIqeJCB.isNull(i10) ? null : lNd998wIqeJCB.xtQACAHT(i10));
                mY3jR.setCreatedAt(lNd998wIqeJCB.isNull(i11) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i11)));
                iZDWsfFRp15 = iZDWsfFRp15;
                mY3jR.setUpdatedAt(lNd998wIqeJCB.isNull(iZDWsfFRp15) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp15)));
                int i14 = iZDWsfFRp16;
                int i15 = iZDWsfFRp3;
                int i16 = iZDWsfFRp4;
                mY3jR.setMessageState((int) lNd998wIqeJCB.getLong(i14));
                int i17 = iZDWsfFRp17;
                mY3jR.setReadEngageEventSent(((int) lNd998wIqeJCB.getLong(i17)) != 0);
                int i18 = iZDWsfFRp18;
                mY3jR.setRawMessage(lNd998wIqeJCB.isNull(i18) ? null : lNd998wIqeJCB.getBlob(i18));
                int i19 = iZDWsfFRp19;
                Integer numValueOf = lNd998wIqeJCB.isNull(i19) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i19));
                if (numValueOf == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                mY3jR.setShowAnim(boolValueOf);
                int i20 = iZDWsfFRp20;
                mY3jR.setMessageContent(lNd998wIqeJCB.isNull(i20) ? null : lNd998wIqeJCB.xtQACAHT(i20));
                int i21 = iZDWsfFRp21;
                mY3jR.setOperatorMessage(((int) lNd998wIqeJCB.getLong(i21)) != 0);
                int i22 = iZDWsfFRp22;
                mY3jR.setChannelType(lNd998wIqeJCB.isNull(i22) ? null : lNd998wIqeJCB.xtQACAHT(i22));
                int i23 = iZDWsfFRp23;
                mY3jR.setCustomType(lNd998wIqeJCB.isNull(i23) ? null : lNd998wIqeJCB.xtQACAHT(i23));
                iZDWsfFRp24 = iZDWsfFRp24;
                mY3jR.setData(lNd998wIqeJCB.isNull(iZDWsfFRp24) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp24));
                int i24 = iZDWsfFRp25;
                mY3jR.setErrorCode((int) lNd998wIqeJCB.getLong(i24));
                int i25 = iZDWsfFRp26;
                mY3jR.setSilent(((int) lNd998wIqeJCB.getLong(i25)) != 0);
                int i26 = iZDWsfFRp27;
                mY3jR.setMentionType(lNd998wIqeJCB.isNull(i26) ? null : lNd998wIqeJCB.xtQACAHT(i26));
                int i27 = iZDWsfFRp28;
                mY3jR.setSender(lNd998wIqeJCB.isNull(i27) ? null : lNd998wIqeJCB.getBlob(i27));
                iZDWsfFRp29 = iZDWsfFRp29;
                mY3jR.setParentMessageId(lNd998wIqeJCB.isNull(iZDWsfFRp29) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp29)));
                iZDWsfFRp30 = iZDWsfFRp30;
                mY3jR.setParentMessageText(lNd998wIqeJCB.isNull(iZDWsfFRp30) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp30));
                iZDWsfFRp31 = iZDWsfFRp31;
                mY3jR.setType(lNd998wIqeJCB.isNull(iZDWsfFRp31) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp31));
                iZDWsfFRp32 = iZDWsfFRp32;
                mY3jR.setFileUrl(lNd998wIqeJCB.isNull(iZDWsfFRp32) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp32));
                iZDWsfFRp33 = iZDWsfFRp33;
                mY3jR.setFileName(lNd998wIqeJCB.isNull(iZDWsfFRp33) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp33));
                iZDWsfFRp34 = iZDWsfFRp34;
                mY3jR.setFileDownloadManagerId(lNd998wIqeJCB.isNull(iZDWsfFRp34) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp34)));
                iZDWsfFRp35 = iZDWsfFRp35;
                mY3jR.setFileUriString(lNd998wIqeJCB.isNull(iZDWsfFRp35) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp35));
                int i28 = iZDWsfFRp36;
                mY3jR.setDownloadProgress(lNd998wIqeJCB.isNull(i28) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i28)));
                int i29 = iZDWsfFRp37;
                mY3jR.setAdmin(((int) lNd998wIqeJCB.getLong(i29)) != 0);
                int i30 = iZDWsfFRp38;
                mY3jR.setLocalPayStatus(((int) lNd998wIqeJCB.getLong(i30)) != 0);
                int i31 = iZDWsfFRp39;
                Integer numValueOf2 = lNd998wIqeJCB.isNull(i31) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i31));
                if (numValueOf2 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf2.intValue() != 0);
                }
                mY3jR.setFromNotificationReply(boolValueOf2);
                int i32 = iZDWsfFRp40;
                mY3jR.setMentionMessageTemplateText(lNd998wIqeJCB.isNull(i32) ? null : lNd998wIqeJCB.xtQACAHT(i32));
                int i33 = iZDWsfFRp41;
                mY3jR.setFileSize(lNd998wIqeJCB.isNull(i33) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i33)));
                iZDWsfFRp42 = iZDWsfFRp42;
                mY3jR.setThumbnail(lNd998wIqeJCB.isNull(iZDWsfFRp42) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp42));
                int i34 = iZDWsfFRp43;
                mY3jR.setFileType(lNd998wIqeJCB.isNull(i34) ? null : lNd998wIqeJCB.xtQACAHT(i34));
                int i35 = iZDWsfFRp44;
                mY3jR.setPaymentStatus(lNd998wIqeJCB.isNull(i35) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i35)));
                int i36 = iZDWsfFRp45;
                Integer numValueOf3 = lNd998wIqeJCB.isNull(i36) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i36));
                if (numValueOf3 != null) {
                    boolValueOf3 = Boolean.valueOf(numValueOf3.intValue() != 0);
                }
                mY3jR.setHidden(boolValueOf3);
                arrayList2.add(mY3jR);
                iZDWsfFRp3 = i15;
                iZDWsfFRp16 = i14;
                iZDWsfFRp17 = i17;
                iZDWsfFRp18 = i18;
                iZDWsfFRp20 = i20;
                iZDWsfFRp22 = i22;
                iZDWsfFRp23 = i23;
                iZDWsfFRp36 = i28;
                iZDWsfFRp37 = i29;
                iZDWsfFRp39 = i31;
                iZDWsfFRp40 = i32;
                iZDWsfFRp43 = i34;
                iZDWsfFRp44 = i35;
                iZDWsfFRp45 = i36;
                arrayList = arrayList2;
                iZDWsfFRp = i12;
                iZDWsfFRp14 = i11;
                iZDWsfFRp19 = i19;
                iZDWsfFRp21 = i21;
                iZDWsfFRp25 = i24;
                iZDWsfFRp26 = i25;
                iZDWsfFRp27 = i26;
                iZDWsfFRp28 = i27;
                iZDWsfFRp38 = i30;
                iZDWsfFRp13 = i10;
                iZDWsfFRp2 = i13;
                iZDWsfFRp41 = i33;
                iZDWsfFRp4 = i16;
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Unit gA0EO(String str, List list, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB(str);
        try {
            Iterator it2 = list.iterator();
            int i10 = 1;
            while (it2.hasNext()) {
                String str2 = (String) it2.next();
                if (str2 == null) {
                    lNd998wIqeJCB.eImdmIyv(i10);
                } else {
                    lNd998wIqeJCB.mdZSo(i10, str2);
                }
                i10++;
            }
            lNd998wIqeJCB.iQJlO();
            return Unit.INSTANCE;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Object jdF33N(FtzTzIH2 ftzTzIH2, List list, Continuation continuation) {
        ftzTzIH2.getClass();
        return super.eszJ2B0a(list, continuation);
    }

    public static /* synthetic */ Unit mK94T(boolean z10, long j10, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("UPDATE ChatMessageEntity SET readEngageEventSent = ? WHERE messageId = ?");
        try {
            lNd998wIqeJCB.sMxPLer(1, z10 ? 1L : 0L);
            lNd998wIqeJCB.sMxPLer(2, j10);
            lNd998wIqeJCB.iQJlO();
            return Unit.INSTANCE;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Unit myMyVU(int i10, long j10, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("Update ChatMessageEntity SET downloadProgress = ? WHERE messageId = ?");
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            lNd998wIqeJCB.sMxPLer(2, j10);
            lNd998wIqeJCB.iQJlO();
            return Unit.INSTANCE;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ p552s2.MY3jR nyeBEo(FtzTzIH2 ftzTzIH2, String str, subv8.AAnYcst aAnYcst) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        ftzTzIH2.getClass();
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM ChatMessageEntity WHERE uniqueIdentifier = ?");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "id");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "syncState");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "uniqueIdentifier");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "messageId");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localUUID");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "uniqueKey");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dHash");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "messageType");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "requestId");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "channelUrl");
            int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "senderId");
            int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "senderName");
            int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "messageCustomType");
            int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, PayUtility.CREATED_AT);
            int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "updatedAt");
            int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "messageState");
            int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "readEngageEventSent");
            int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "rawMessage");
            int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "showAnim");
            int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "messageContent");
            int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isOperatorMessage");
            int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "channelType");
            int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "customType");
            int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "data");
            int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "errorCode");
            int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isSilent");
            int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mentionType");
            int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sender");
            int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "parentMessageId");
            int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "parentMessageText");
            int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "type");
            int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "fileUrl");
            int iZDWsfFRp33 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, HawkEyeUtils.FILE_NAME);
            int iZDWsfFRp34 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "fileDownloadManagerId");
            int iZDWsfFRp35 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "fileUriString");
            int iZDWsfFRp36 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "downloadProgress");
            int iZDWsfFRp37 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isAdmin");
            int iZDWsfFRp38 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localPayStatus");
            int iZDWsfFRp39 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isFromNotificationReply");
            int iZDWsfFRp40 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mention_message_template");
            int iZDWsfFRp41 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "fileSize");
            int iZDWsfFRp42 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "thumbnail");
            int iZDWsfFRp43 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "fileType");
            int iZDWsfFRp44 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, SDKConstants.CUI_KEY_PAYMENT_STATUS);
            int iZDWsfFRp45 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isHidden");
            p552s2.MY3jR mY3jR = null;
            Boolean boolValueOf3 = null;
            if (lNd998wIqeJCB.iQJlO()) {
                p552s2.MY3jR mY3jR2 = new p552s2.MY3jR();
                mY3jR2.setId(lNd998wIqeJCB.getLong(iZDWsfFRp));
                mY3jR2.setSyncState(ftzTzIH2.rrOpSI(lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2)));
                mY3jR2.setUniqueIdentifier(lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp3));
                mY3jR2.setMessageId(lNd998wIqeJCB.getLong(iZDWsfFRp4));
                mY3jR2.setLocalUUID(lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5));
                mY3jR2.setUniqueKey(lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6));
                mY3jR2.setDHash(lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7));
                mY3jR2.setMessageType(lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8));
                mY3jR2.setRequestId(lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp9));
                mY3jR2.setChannelUrl(lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10));
                mY3jR2.setSenderId(lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11));
                mY3jR2.setSenderName(lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp12));
                mY3jR2.setMessageCustomType(lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp13));
                mY3jR2.setCreatedAt(lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp14)));
                mY3jR2.setUpdatedAt(lNd998wIqeJCB.isNull(iZDWsfFRp15) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp15)));
                mY3jR2.setMessageState((int) lNd998wIqeJCB.getLong(iZDWsfFRp16));
                mY3jR2.setReadEngageEventSent(((int) lNd998wIqeJCB.getLong(iZDWsfFRp17)) != 0);
                mY3jR2.setRawMessage(lNd998wIqeJCB.isNull(iZDWsfFRp18) ? null : lNd998wIqeJCB.getBlob(iZDWsfFRp18));
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp19) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp19));
                if (numValueOf == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                mY3jR2.setShowAnim(boolValueOf);
                mY3jR2.setMessageContent(lNd998wIqeJCB.isNull(iZDWsfFRp20) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp20));
                mY3jR2.setOperatorMessage(((int) lNd998wIqeJCB.getLong(iZDWsfFRp21)) != 0);
                mY3jR2.setChannelType(lNd998wIqeJCB.isNull(iZDWsfFRp22) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp22));
                mY3jR2.setCustomType(lNd998wIqeJCB.isNull(iZDWsfFRp23) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp23));
                mY3jR2.setData(lNd998wIqeJCB.isNull(iZDWsfFRp24) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp24));
                mY3jR2.setErrorCode((int) lNd998wIqeJCB.getLong(iZDWsfFRp25));
                mY3jR2.setSilent(((int) lNd998wIqeJCB.getLong(iZDWsfFRp26)) != 0);
                mY3jR2.setMentionType(lNd998wIqeJCB.isNull(iZDWsfFRp27) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp27));
                mY3jR2.setSender(lNd998wIqeJCB.isNull(iZDWsfFRp28) ? null : lNd998wIqeJCB.getBlob(iZDWsfFRp28));
                mY3jR2.setParentMessageId(lNd998wIqeJCB.isNull(iZDWsfFRp29) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp29)));
                mY3jR2.setParentMessageText(lNd998wIqeJCB.isNull(iZDWsfFRp30) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp30));
                mY3jR2.setType(lNd998wIqeJCB.isNull(iZDWsfFRp31) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp31));
                mY3jR2.setFileUrl(lNd998wIqeJCB.isNull(iZDWsfFRp32) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp32));
                mY3jR2.setFileName(lNd998wIqeJCB.isNull(iZDWsfFRp33) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp33));
                mY3jR2.setFileDownloadManagerId(lNd998wIqeJCB.isNull(iZDWsfFRp34) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp34)));
                mY3jR2.setFileUriString(lNd998wIqeJCB.isNull(iZDWsfFRp35) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp35));
                mY3jR2.setDownloadProgress(lNd998wIqeJCB.isNull(iZDWsfFRp36) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp36)));
                mY3jR2.setAdmin(((int) lNd998wIqeJCB.getLong(iZDWsfFRp37)) != 0);
                mY3jR2.setLocalPayStatus(((int) lNd998wIqeJCB.getLong(iZDWsfFRp38)) != 0);
                Integer numValueOf2 = lNd998wIqeJCB.isNull(iZDWsfFRp39) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp39));
                if (numValueOf2 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf2.intValue() != 0);
                }
                mY3jR2.setFromNotificationReply(boolValueOf2);
                mY3jR2.setMentionMessageTemplateText(lNd998wIqeJCB.isNull(iZDWsfFRp40) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp40));
                mY3jR2.setFileSize(lNd998wIqeJCB.isNull(iZDWsfFRp41) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp41)));
                mY3jR2.setThumbnail(lNd998wIqeJCB.isNull(iZDWsfFRp42) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp42));
                mY3jR2.setFileType(lNd998wIqeJCB.isNull(iZDWsfFRp43) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp43));
                mY3jR2.setPaymentStatus(lNd998wIqeJCB.isNull(iZDWsfFRp44) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp44)));
                Integer numValueOf3 = lNd998wIqeJCB.isNull(iZDWsfFRp45) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp45));
                if (numValueOf3 != null) {
                    boolValueOf3 = Boolean.valueOf(numValueOf3.intValue() != 0);
                }
                mY3jR2.setHidden(boolValueOf3);
                mY3jR = mY3jR2;
            }
            lNd998wIqeJCB.close();
            return mY3jR;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public static /* synthetic */ List sMxPLer(FtzTzIH2 ftzTzIH2, String str, int i10, subv8.AAnYcst aAnYcst) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        ftzTzIH2.getClass();
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM ChatMessageEntity WHERE channelUrl = ? GROUP BY uniqueIdentifier ORDER BY createdAt DESC LIMIT ?");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            lNd998wIqeJCB.sMxPLer(2, i10);
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "id");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "syncState");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "uniqueIdentifier");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "messageId");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localUUID");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "uniqueKey");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dHash");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "messageType");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "requestId");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "channelUrl");
            int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "senderId");
            int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "senderName");
            int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "messageCustomType");
            int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, PayUtility.CREATED_AT);
            int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "updatedAt");
            int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "messageState");
            int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "readEngageEventSent");
            int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "rawMessage");
            int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "showAnim");
            int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "messageContent");
            int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isOperatorMessage");
            int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "channelType");
            int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "customType");
            int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "data");
            int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "errorCode");
            int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isSilent");
            int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mentionType");
            int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sender");
            int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "parentMessageId");
            int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "parentMessageText");
            int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "type");
            int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "fileUrl");
            int iZDWsfFRp33 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, HawkEyeUtils.FILE_NAME);
            int iZDWsfFRp34 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "fileDownloadManagerId");
            int iZDWsfFRp35 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "fileUriString");
            int iZDWsfFRp36 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "downloadProgress");
            int iZDWsfFRp37 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isAdmin");
            int iZDWsfFRp38 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localPayStatus");
            int iZDWsfFRp39 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isFromNotificationReply");
            int iZDWsfFRp40 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mention_message_template");
            int iZDWsfFRp41 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "fileSize");
            int iZDWsfFRp42 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "thumbnail");
            int iZDWsfFRp43 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "fileType");
            int iZDWsfFRp44 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, SDKConstants.CUI_KEY_PAYMENT_STATUS);
            int iZDWsfFRp45 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isHidden");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                ArrayList arrayList2 = arrayList;
                p552s2.MY3jR mY3jR = new p552s2.MY3jR();
                int i11 = iZDWsfFRp13;
                int i12 = iZDWsfFRp14;
                mY3jR.setId(lNd998wIqeJCB.getLong(iZDWsfFRp));
                mY3jR.setSyncState(ftzTzIH2.rrOpSI(lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2)));
                Boolean boolValueOf3 = null;
                mY3jR.setUniqueIdentifier(lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp3));
                int i13 = iZDWsfFRp2;
                int i14 = iZDWsfFRp3;
                mY3jR.setMessageId(lNd998wIqeJCB.getLong(iZDWsfFRp4));
                mY3jR.setLocalUUID(lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5));
                mY3jR.setUniqueKey(lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6));
                mY3jR.setDHash(lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7));
                mY3jR.setMessageType(lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8));
                mY3jR.setRequestId(lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp9));
                mY3jR.setChannelUrl(lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10));
                mY3jR.setSenderId(lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11));
                mY3jR.setSenderName(lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp12));
                mY3jR.setMessageCustomType(lNd998wIqeJCB.isNull(i11) ? null : lNd998wIqeJCB.xtQACAHT(i11));
                mY3jR.setCreatedAt(lNd998wIqeJCB.isNull(i12) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i12)));
                iZDWsfFRp15 = iZDWsfFRp15;
                mY3jR.setUpdatedAt(lNd998wIqeJCB.isNull(iZDWsfFRp15) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp15)));
                int i15 = iZDWsfFRp16;
                mY3jR.setMessageState((int) lNd998wIqeJCB.getLong(i15));
                int i16 = iZDWsfFRp4;
                iZDWsfFRp17 = iZDWsfFRp17;
                mY3jR.setReadEngageEventSent(((int) lNd998wIqeJCB.getLong(iZDWsfFRp17)) != 0);
                int i17 = iZDWsfFRp18;
                mY3jR.setRawMessage(lNd998wIqeJCB.isNull(i17) ? null : lNd998wIqeJCB.getBlob(i17));
                int i18 = iZDWsfFRp19;
                Integer numValueOf = lNd998wIqeJCB.isNull(i18) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i18));
                if (numValueOf == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                mY3jR.setShowAnim(boolValueOf);
                int i19 = iZDWsfFRp20;
                mY3jR.setMessageContent(lNd998wIqeJCB.isNull(i19) ? null : lNd998wIqeJCB.xtQACAHT(i19));
                int i20 = iZDWsfFRp5;
                int i21 = iZDWsfFRp21;
                mY3jR.setOperatorMessage(((int) lNd998wIqeJCB.getLong(i21)) != 0);
                int i22 = iZDWsfFRp22;
                mY3jR.setChannelType(lNd998wIqeJCB.isNull(i22) ? null : lNd998wIqeJCB.xtQACAHT(i22));
                int i23 = iZDWsfFRp23;
                mY3jR.setCustomType(lNd998wIqeJCB.isNull(i23) ? null : lNd998wIqeJCB.xtQACAHT(i23));
                iZDWsfFRp24 = iZDWsfFRp24;
                mY3jR.setData(lNd998wIqeJCB.isNull(iZDWsfFRp24) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp24));
                int i24 = iZDWsfFRp25;
                mY3jR.setErrorCode((int) lNd998wIqeJCB.getLong(i24));
                int i25 = iZDWsfFRp26;
                mY3jR.setSilent(((int) lNd998wIqeJCB.getLong(i25)) != 0);
                int i26 = iZDWsfFRp27;
                mY3jR.setMentionType(lNd998wIqeJCB.isNull(i26) ? null : lNd998wIqeJCB.xtQACAHT(i26));
                int i27 = iZDWsfFRp28;
                mY3jR.setSender(lNd998wIqeJCB.isNull(i27) ? null : lNd998wIqeJCB.getBlob(i27));
                iZDWsfFRp29 = iZDWsfFRp29;
                mY3jR.setParentMessageId(lNd998wIqeJCB.isNull(iZDWsfFRp29) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp29)));
                iZDWsfFRp30 = iZDWsfFRp30;
                mY3jR.setParentMessageText(lNd998wIqeJCB.isNull(iZDWsfFRp30) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp30));
                iZDWsfFRp31 = iZDWsfFRp31;
                mY3jR.setType(lNd998wIqeJCB.isNull(iZDWsfFRp31) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp31));
                iZDWsfFRp32 = iZDWsfFRp32;
                mY3jR.setFileUrl(lNd998wIqeJCB.isNull(iZDWsfFRp32) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp32));
                iZDWsfFRp33 = iZDWsfFRp33;
                mY3jR.setFileName(lNd998wIqeJCB.isNull(iZDWsfFRp33) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp33));
                iZDWsfFRp34 = iZDWsfFRp34;
                mY3jR.setFileDownloadManagerId(lNd998wIqeJCB.isNull(iZDWsfFRp34) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp34)));
                iZDWsfFRp35 = iZDWsfFRp35;
                mY3jR.setFileUriString(lNd998wIqeJCB.isNull(iZDWsfFRp35) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp35));
                int i28 = iZDWsfFRp36;
                mY3jR.setDownloadProgress(lNd998wIqeJCB.isNull(i28) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i28)));
                int i29 = iZDWsfFRp37;
                mY3jR.setAdmin(((int) lNd998wIqeJCB.getLong(i29)) != 0);
                int i30 = iZDWsfFRp38;
                mY3jR.setLocalPayStatus(((int) lNd998wIqeJCB.getLong(i30)) != 0);
                int i31 = iZDWsfFRp39;
                Integer numValueOf2 = lNd998wIqeJCB.isNull(i31) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i31));
                if (numValueOf2 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf2.intValue() != 0);
                }
                mY3jR.setFromNotificationReply(boolValueOf2);
                int i32 = iZDWsfFRp40;
                mY3jR.setMentionMessageTemplateText(lNd998wIqeJCB.isNull(i32) ? null : lNd998wIqeJCB.xtQACAHT(i32));
                int i33 = iZDWsfFRp41;
                mY3jR.setFileSize(lNd998wIqeJCB.isNull(i33) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i33)));
                int i34 = iZDWsfFRp42;
                mY3jR.setThumbnail(lNd998wIqeJCB.isNull(i34) ? null : lNd998wIqeJCB.xtQACAHT(i34));
                int i35 = iZDWsfFRp43;
                mY3jR.setFileType(lNd998wIqeJCB.isNull(i35) ? null : lNd998wIqeJCB.xtQACAHT(i35));
                int i36 = iZDWsfFRp44;
                mY3jR.setPaymentStatus(lNd998wIqeJCB.isNull(i36) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i36)));
                int i37 = iZDWsfFRp45;
                Integer numValueOf3 = lNd998wIqeJCB.isNull(i37) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i37));
                if (numValueOf3 != null) {
                    boolValueOf3 = Boolean.valueOf(numValueOf3.intValue() != 0);
                }
                mY3jR.setHidden(boolValueOf3);
                arrayList2.add(mY3jR);
                iZDWsfFRp43 = i35;
                iZDWsfFRp5 = i20;
                iZDWsfFRp20 = i19;
                iZDWsfFRp22 = i22;
                iZDWsfFRp26 = i25;
                iZDWsfFRp27 = i26;
                iZDWsfFRp36 = i28;
                iZDWsfFRp4 = i16;
                arrayList = arrayList2;
                iZDWsfFRp18 = i17;
                iZDWsfFRp19 = i18;
                iZDWsfFRp16 = i15;
                iZDWsfFRp21 = i21;
                iZDWsfFRp25 = i24;
                iZDWsfFRp28 = i27;
                iZDWsfFRp23 = i23;
                iZDWsfFRp38 = i30;
                iZDWsfFRp39 = i31;
                iZDWsfFRp37 = i29;
                iZDWsfFRp40 = i32;
                iZDWsfFRp41 = i33;
                iZDWsfFRp42 = i34;
                iZDWsfFRp3 = i14;
                iZDWsfFRp14 = i12;
                iZDWsfFRp44 = i36;
                iZDWsfFRp45 = i37;
                iZDWsfFRp2 = i13;
                iZDWsfFRp13 = i11;
                iZDWsfFRp = iZDWsfFRp;
            }
            ArrayList arrayList3 = arrayList;
            lNd998wIqeJCB.close();
            return arrayList3;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public static /* synthetic */ Unit sgXstV(FtzTzIH2 ftzTzIH2, p552s2.MY3jR mY3jR, subv8.AAnYcst aAnYcst) {
        ftzTzIH2.aXYSYCVY.insert(aAnYcst, mY3jR);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ List wtGiK9b(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT messageId, createdAt, channelUrl FROM ChatMessageEntity WHERE customType = 'GENERIC_NOTIF' AND syncState = 'UNSYNCED' ORDER BY createdAt ASC");
        try {
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                long j10 = lNd998wIqeJCB.getLong(0);
                String strXtQACAHT = null;
                Long lValueOf = lNd998wIqeJCB.isNull(1) ? null : Long.valueOf(lNd998wIqeJCB.getLong(1));
                if (!lNd998wIqeJCB.isNull(2)) {
                    strXtQACAHT = lNd998wIqeJCB.xtQACAHT(2);
                }
                arrayList.add(new MapperMessage(j10, lValueOf, strXtQACAHT));
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Unit ydGaB1bU(long j10, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("DELETE FROM ChatMessageEntity WHERE messageId = ?");
        try {
            lNd998wIqeJCB.sMxPLer(1, j10);
            lNd998wIqeJCB.iQJlO();
            return Unit.INSTANCE;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static List yiLiUsMh() {
        return Collections.EMPTY_LIST;
    }

    public static /* synthetic */ Unit z3luKc(String str, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("DELETE FROM ChatMessageEntity WHERE channelUrl = ?");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            lNd998wIqeJCB.iQJlO();
            Unit unit = Unit.INSTANCE;
            lNd998wIqeJCB.close();
            return unit;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    @Override // com.paytm.android.chat.data.db.room.dao.PNhZ1c
    public Object dUI84(Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.PI2oT3rO
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FtzTzIH2.wtGiK9b((subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // com.paytm.android.chat.data.db.room.dao.PNhZ1c
    public Object eLbhX59K(final long j10, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.LzHtV
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FtzTzIH2.ydGaB1bU(j10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // com.paytm.android.chat.data.db.room.dao.PNhZ1c
    public Object eszJ2B0a(final List list, Continuation continuation) {
        return androidx.room.util.AAnYcst.ivfTYNl(this.eszJ2B0a, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.IGmZk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FtzTzIH2.jdF33N(this.njNibPNp, list, (Continuation) obj);
            }
        }, continuation);
    }

    @Override // com.paytm.android.chat.data.db.room.dao.PNhZ1c
    public Object ivfTYNl(final List list, Continuation continuation) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SELECT channelUrl, GROUP_CONCAT(uniqueKey) AS uniqueKeys FROM ChatMessageEntity WHERE uniqueKey IN (");
        androidx.room.util.Gyx10a.eszJ2B0a(sb2, list.size());
        sb2.append(") GROUP BY channelUrl");
        final String string = sb2.toString();
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.CpUzy
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FtzTzIH2.bsO5Vo(string, list, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // com.paytm.android.chat.data.db.room.dao.PNhZ1c
    public Object jAM6dcNA(final long j10, final Long l10, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.AjKBk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FtzTzIH2.c1pvtY(l10, j10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    public final String m7KrVcu(CPCSyncState cPCSyncState) {
        int i10 = N1vNRFSd.eszJ2B0a[cPCSyncState.ordinal()];
        if (i10 == 1) {
            return "UNSYNCED";
        }
        if (i10 == 2) {
            return "SYNCED";
        }
        throw new IllegalArgumentException("Can't convert enum to string, unknown enum value: " + cPCSyncState);
    }

    @Override // com.paytm.android.chat.data.db.room.dao.PNhZ1c
    public Object mTWLV(final List list, Continuation continuation) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("DELETE FROM ChatMessageEntity WHERE syncState = 'UNSYNCED' AND uniqueKey in (");
        androidx.room.util.Gyx10a.eszJ2B0a(sb2, list.size());
        sb2.append(")");
        final String string = sb2.toString();
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.VaiTyLF
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FtzTzIH2.gA0EO(string, list, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // com.paytm.android.chat.data.db.room.dao.PNhZ1c
    public Object n84TFkA9(final long j10, final boolean z10, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.CPitRVD
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FtzTzIH2.f4bPf(z10, j10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // com.paytm.android.chat.data.db.room.dao.PNhZ1c
    public Object oZ7qYn(final String str, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.ANa7XE
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FtzTzIH2.nyeBEo(this.njNibPNp, str, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // com.paytm.android.chat.data.db.room.dao.PNhZ1c
    public kotlinx.coroutines.flow.HicDZW osx7Pl0E(final String str, final int i10) {
        return androidx.room.coroutines.JQAVH.eszJ2B0a(this.eszJ2B0a, false, new String[]{"ChatMessageEntity"}, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.IDClkQ0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FtzTzIH2.d3penA(this.njNibPNp, str, i10, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // com.paytm.android.chat.data.db.room.dao.PNhZ1c
    public Object oyaOvpOs(final long j10, final String str, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.ZIAa4n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FtzTzIH2.egsKh(str, j10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // com.paytm.android.chat.data.db.room.dao.PNhZ1c
    public Object q1ORKN(final String str, final int i10, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.IvVqPzQ
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FtzTzIH2.sMxPLer(this.njNibPNp, str, i10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // com.paytm.android.chat.data.db.room.dao.PNhZ1c
    public Object qLLw0g(final long j10, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.OhhnIqrf
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FtzTzIH2.fk0tr(this.njNibPNp, j10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // com.paytm.android.chat.data.db.room.dao.PNhZ1c
    public Object rJCQt16(final long j10, final boolean z10, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.ROakya
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FtzTzIH2.eImdmIyv(z10, j10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // com.paytm.android.chat.data.db.room.dao.PNhZ1c
    public kotlinx.coroutines.flow.HicDZW rjljd6i(final String str, final String str2) {
        return androidx.room.coroutines.JQAVH.eszJ2B0a(this.eszJ2B0a, false, new String[]{"ChatMessageEntity"}, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.HUwff
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FtzTzIH2.ceTXybVl(this.njNibPNp, str, str2, (subv8.AAnYcst) obj);
            }
        });
    }

    public final CPCSyncState rrOpSI(String str) {
        str.getClass();
        if (str.equals("SYNCED")) {
            return CPCSyncState.SYNCED;
        }
        if (str.equals("UNSYNCED")) {
            return CPCSyncState.UNSYNCED;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + str);
    }

    @Override // com.paytm.android.chat.data.db.room.dao.PNhZ1c
    public Object rtsRj(final long j10, final int i10, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.FjjWA4N
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FtzTzIH2.myMyVU(i10, j10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // com.paytm.android.chat.data.db.room.dao.PNhZ1c
    public Object uTIfLNK0(final p552s2.MY3jR mY3jR, Continuation continuation) {
        mY3jR.getClass();
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.Ctz0A
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FtzTzIH2.sgXstV(this.njNibPNp, mY3jR, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // com.paytm.android.chat.data.db.room.dao.PNhZ1c
    public Object uYRSwDm(final long j10, final boolean z10, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.BcXKTU
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FtzTzIH2.mK94T(z10, j10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // com.paytm.android.chat.data.db.room.dao.PNhZ1c
    public kotlinx.coroutines.flow.HicDZW yxejkub(final String str) {
        return androidx.room.coroutines.JQAVH.eszJ2B0a(this.eszJ2B0a, false, new String[]{"ChatMessageEntity"}, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.MCUSO
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FtzTzIH2.eTQUrp(this.njNibPNp, str, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // com.paytm.android.chat.data.db.room.dao.PNhZ1c
    public Object zDWsfFRp(final String str, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.Wg91SLQ
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FtzTzIH2.z3luKc(str, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // com.paytm.android.chat.data.db.room.dao.PNhZ1c
    public androidx.paging.ECK8f zPJpxWz(String str, String str2) {
        return new LNd998w(new androidx.room.CWlPQz9u("SELECT * FROM ChatMessageEntity WHERE channelUrl = ? OR (? IS NOT NULL AND dHash = ?) GROUP BY uniqueIdentifier ORDER BY createdAt DESC", new RFQ3AA8(str, str2)), this.eszJ2B0a, "ChatMessageEntity");
    }

    public static /* synthetic */ List ceTXybVl(FtzTzIH2 ftzTzIH2, String str, String str2, subv8.AAnYcst aAnYcst) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        ftzTzIH2.getClass();
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM ChatMessageEntity WHERE channelUrl = ? OR (? IS NOT NULL AND dHash = ?) GROUP BY uniqueIdentifier ORDER BY createdAt DESC");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            if (str2 == null) {
                lNd998wIqeJCB.eImdmIyv(2);
            } else {
                lNd998wIqeJCB.mdZSo(2, str2);
            }
            if (str2 == null) {
                lNd998wIqeJCB.eImdmIyv(3);
            } else {
                lNd998wIqeJCB.mdZSo(3, str2);
            }
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "id");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "syncState");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "uniqueIdentifier");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "messageId");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localUUID");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "uniqueKey");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dHash");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "messageType");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "requestId");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "channelUrl");
            int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "senderId");
            int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "senderName");
            int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "messageCustomType");
            int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, PayUtility.CREATED_AT);
            int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "updatedAt");
            int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "messageState");
            int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "readEngageEventSent");
            int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, AKXHYEfN.oTCknkfbOKUrGxU);
            int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "showAnim");
            int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "messageContent");
            int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isOperatorMessage");
            int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "channelType");
            int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "customType");
            int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "data");
            int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "errorCode");
            int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isSilent");
            int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mentionType");
            int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sender");
            int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "parentMessageId");
            int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "parentMessageText");
            int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "type");
            int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "fileUrl");
            int iZDWsfFRp33 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, HawkEyeUtils.FILE_NAME);
            int iZDWsfFRp34 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "fileDownloadManagerId");
            int iZDWsfFRp35 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "fileUriString");
            int iZDWsfFRp36 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "downloadProgress");
            int iZDWsfFRp37 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isAdmin");
            int iZDWsfFRp38 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localPayStatus");
            int iZDWsfFRp39 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isFromNotificationReply");
            int iZDWsfFRp40 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mention_message_template");
            int iZDWsfFRp41 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "fileSize");
            int iZDWsfFRp42 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "thumbnail");
            int iZDWsfFRp43 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "fileType");
            int iZDWsfFRp44 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, SDKConstants.CUI_KEY_PAYMENT_STATUS);
            int iZDWsfFRp45 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isHidden");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                ArrayList arrayList2 = arrayList;
                p552s2.MY3jR mY3jR = new p552s2.MY3jR();
                int i10 = iZDWsfFRp13;
                int i11 = iZDWsfFRp14;
                mY3jR.setId(lNd998wIqeJCB.getLong(iZDWsfFRp));
                mY3jR.setSyncState(ftzTzIH2.rrOpSI(lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2)));
                Boolean boolValueOf3 = null;
                mY3jR.setUniqueIdentifier(lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp3));
                int i12 = iZDWsfFRp;
                int i13 = iZDWsfFRp2;
                mY3jR.setMessageId(lNd998wIqeJCB.getLong(iZDWsfFRp4));
                mY3jR.setLocalUUID(lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5));
                mY3jR.setUniqueKey(lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6));
                mY3jR.setDHash(lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7));
                mY3jR.setMessageType(lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8));
                mY3jR.setRequestId(lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp9));
                mY3jR.setChannelUrl(lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10));
                mY3jR.setSenderId(lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11));
                mY3jR.setSenderName(lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp12));
                mY3jR.setMessageCustomType(lNd998wIqeJCB.isNull(i10) ? null : lNd998wIqeJCB.xtQACAHT(i10));
                mY3jR.setCreatedAt(lNd998wIqeJCB.isNull(i11) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i11)));
                iZDWsfFRp15 = iZDWsfFRp15;
                mY3jR.setUpdatedAt(lNd998wIqeJCB.isNull(iZDWsfFRp15) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp15)));
                int i14 = iZDWsfFRp16;
                int i15 = iZDWsfFRp3;
                int i16 = iZDWsfFRp4;
                mY3jR.setMessageState((int) lNd998wIqeJCB.getLong(i14));
                int i17 = iZDWsfFRp17;
                mY3jR.setReadEngageEventSent(((int) lNd998wIqeJCB.getLong(i17)) != 0);
                int i18 = iZDWsfFRp18;
                mY3jR.setRawMessage(lNd998wIqeJCB.isNull(i18) ? null : lNd998wIqeJCB.getBlob(i18));
                int i19 = iZDWsfFRp19;
                Integer numValueOf = lNd998wIqeJCB.isNull(i19) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i19));
                if (numValueOf == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                mY3jR.setShowAnim(boolValueOf);
                int i20 = iZDWsfFRp20;
                mY3jR.setMessageContent(lNd998wIqeJCB.isNull(i20) ? null : lNd998wIqeJCB.xtQACAHT(i20));
                int i21 = iZDWsfFRp21;
                mY3jR.setOperatorMessage(((int) lNd998wIqeJCB.getLong(i21)) != 0);
                int i22 = iZDWsfFRp22;
                mY3jR.setChannelType(lNd998wIqeJCB.isNull(i22) ? null : lNd998wIqeJCB.xtQACAHT(i22));
                int i23 = iZDWsfFRp23;
                mY3jR.setCustomType(lNd998wIqeJCB.isNull(i23) ? null : lNd998wIqeJCB.xtQACAHT(i23));
                iZDWsfFRp24 = iZDWsfFRp24;
                mY3jR.setData(lNd998wIqeJCB.isNull(iZDWsfFRp24) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp24));
                int i24 = iZDWsfFRp25;
                mY3jR.setErrorCode((int) lNd998wIqeJCB.getLong(i24));
                int i25 = iZDWsfFRp26;
                mY3jR.setSilent(((int) lNd998wIqeJCB.getLong(i25)) != 0);
                int i26 = iZDWsfFRp27;
                mY3jR.setMentionType(lNd998wIqeJCB.isNull(i26) ? null : lNd998wIqeJCB.xtQACAHT(i26));
                int i27 = iZDWsfFRp28;
                mY3jR.setSender(lNd998wIqeJCB.isNull(i27) ? null : lNd998wIqeJCB.getBlob(i27));
                iZDWsfFRp29 = iZDWsfFRp29;
                mY3jR.setParentMessageId(lNd998wIqeJCB.isNull(iZDWsfFRp29) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp29)));
                iZDWsfFRp30 = iZDWsfFRp30;
                mY3jR.setParentMessageText(lNd998wIqeJCB.isNull(iZDWsfFRp30) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp30));
                iZDWsfFRp31 = iZDWsfFRp31;
                mY3jR.setType(lNd998wIqeJCB.isNull(iZDWsfFRp31) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp31));
                iZDWsfFRp32 = iZDWsfFRp32;
                mY3jR.setFileUrl(lNd998wIqeJCB.isNull(iZDWsfFRp32) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp32));
                iZDWsfFRp33 = iZDWsfFRp33;
                mY3jR.setFileName(lNd998wIqeJCB.isNull(iZDWsfFRp33) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp33));
                iZDWsfFRp34 = iZDWsfFRp34;
                mY3jR.setFileDownloadManagerId(lNd998wIqeJCB.isNull(iZDWsfFRp34) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp34)));
                iZDWsfFRp35 = iZDWsfFRp35;
                mY3jR.setFileUriString(lNd998wIqeJCB.isNull(iZDWsfFRp35) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp35));
                int i28 = iZDWsfFRp36;
                mY3jR.setDownloadProgress(lNd998wIqeJCB.isNull(i28) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i28)));
                int i29 = iZDWsfFRp37;
                mY3jR.setAdmin(((int) lNd998wIqeJCB.getLong(i29)) != 0);
                int i30 = iZDWsfFRp38;
                mY3jR.setLocalPayStatus(((int) lNd998wIqeJCB.getLong(i30)) != 0);
                int i31 = iZDWsfFRp39;
                Integer numValueOf2 = lNd998wIqeJCB.isNull(i31) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i31));
                if (numValueOf2 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf2.intValue() != 0);
                }
                mY3jR.setFromNotificationReply(boolValueOf2);
                int i32 = iZDWsfFRp40;
                mY3jR.setMentionMessageTemplateText(lNd998wIqeJCB.isNull(i32) ? null : lNd998wIqeJCB.xtQACAHT(i32));
                int i33 = iZDWsfFRp41;
                mY3jR.setFileSize(lNd998wIqeJCB.isNull(i33) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i33)));
                iZDWsfFRp42 = iZDWsfFRp42;
                mY3jR.setThumbnail(lNd998wIqeJCB.isNull(iZDWsfFRp42) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp42));
                int i34 = iZDWsfFRp43;
                mY3jR.setFileType(lNd998wIqeJCB.isNull(i34) ? null : lNd998wIqeJCB.xtQACAHT(i34));
                int i35 = iZDWsfFRp44;
                mY3jR.setPaymentStatus(lNd998wIqeJCB.isNull(i35) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i35)));
                int i36 = iZDWsfFRp45;
                Integer numValueOf3 = lNd998wIqeJCB.isNull(i36) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i36));
                if (numValueOf3 != null) {
                    boolValueOf3 = Boolean.valueOf(numValueOf3.intValue() != 0);
                }
                mY3jR.setHidden(boolValueOf3);
                arrayList2.add(mY3jR);
                iZDWsfFRp3 = i15;
                iZDWsfFRp16 = i14;
                iZDWsfFRp17 = i17;
                iZDWsfFRp18 = i18;
                iZDWsfFRp20 = i20;
                iZDWsfFRp22 = i22;
                iZDWsfFRp23 = i23;
                iZDWsfFRp36 = i28;
                iZDWsfFRp37 = i29;
                iZDWsfFRp39 = i31;
                iZDWsfFRp40 = i32;
                iZDWsfFRp43 = i34;
                iZDWsfFRp44 = i35;
                iZDWsfFRp45 = i36;
                arrayList = arrayList2;
                iZDWsfFRp = i12;
                iZDWsfFRp14 = i11;
                iZDWsfFRp19 = i19;
                iZDWsfFRp21 = i21;
                iZDWsfFRp25 = i24;
                iZDWsfFRp26 = i25;
                iZDWsfFRp27 = i26;
                iZDWsfFRp28 = i27;
                iZDWsfFRp38 = i30;
                iZDWsfFRp13 = i10;
                iZDWsfFRp2 = i13;
                iZDWsfFRp41 = i33;
                iZDWsfFRp4 = i16;
            }
            ArrayList arrayList3 = arrayList;
            lNd998wIqeJCB.close();
            return arrayList3;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public static /* synthetic */ p552s2.MY3jR eTQUrp(FtzTzIH2 ftzTzIH2, String str, subv8.AAnYcst aAnYcst) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        ftzTzIH2.getClass();
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM ChatMessageEntity WHERE uniqueIdentifier = ?");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "id");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "syncState");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "uniqueIdentifier");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "messageId");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localUUID");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "uniqueKey");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dHash");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "messageType");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "requestId");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "channelUrl");
            int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "senderId");
            int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "senderName");
            int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "messageCustomType");
            int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, PayUtility.CREATED_AT);
            int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "updatedAt");
            int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "messageState");
            int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "readEngageEventSent");
            int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "rawMessage");
            int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "showAnim");
            int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "messageContent");
            int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isOperatorMessage");
            int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, jGfEYZZVjlBl.GxOONimgAtGWk);
            int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "customType");
            int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "data");
            int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "errorCode");
            int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isSilent");
            int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mentionType");
            int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sender");
            int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, unxpZGuGQEiNMG.UWh);
            int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "parentMessageText");
            int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "type");
            int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "fileUrl");
            int iZDWsfFRp33 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, HawkEyeUtils.FILE_NAME);
            int iZDWsfFRp34 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "fileDownloadManagerId");
            int iZDWsfFRp35 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "fileUriString");
            int iZDWsfFRp36 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "downloadProgress");
            int iZDWsfFRp37 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isAdmin");
            int iZDWsfFRp38 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localPayStatus");
            int iZDWsfFRp39 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isFromNotificationReply");
            int iZDWsfFRp40 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mention_message_template");
            int iZDWsfFRp41 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "fileSize");
            int iZDWsfFRp42 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "thumbnail");
            int iZDWsfFRp43 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "fileType");
            int iZDWsfFRp44 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, SDKConstants.CUI_KEY_PAYMENT_STATUS);
            int iZDWsfFRp45 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isHidden");
            p552s2.MY3jR mY3jR = null;
            Boolean boolValueOf3 = null;
            if (lNd998wIqeJCB.iQJlO()) {
                p552s2.MY3jR mY3jR2 = new p552s2.MY3jR();
                mY3jR2.setId(lNd998wIqeJCB.getLong(iZDWsfFRp));
                mY3jR2.setSyncState(ftzTzIH2.rrOpSI(lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2)));
                mY3jR2.setUniqueIdentifier(lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp3));
                mY3jR2.setMessageId(lNd998wIqeJCB.getLong(iZDWsfFRp4));
                mY3jR2.setLocalUUID(lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5));
                mY3jR2.setUniqueKey(lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6));
                mY3jR2.setDHash(lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7));
                mY3jR2.setMessageType(lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8));
                mY3jR2.setRequestId(lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp9));
                mY3jR2.setChannelUrl(lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10));
                mY3jR2.setSenderId(lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11));
                mY3jR2.setSenderName(lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp12));
                mY3jR2.setMessageCustomType(lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp13));
                mY3jR2.setCreatedAt(lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp14)));
                mY3jR2.setUpdatedAt(lNd998wIqeJCB.isNull(iZDWsfFRp15) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp15)));
                mY3jR2.setMessageState((int) lNd998wIqeJCB.getLong(iZDWsfFRp16));
                mY3jR2.setReadEngageEventSent(((int) lNd998wIqeJCB.getLong(iZDWsfFRp17)) != 0);
                mY3jR2.setRawMessage(lNd998wIqeJCB.isNull(iZDWsfFRp18) ? null : lNd998wIqeJCB.getBlob(iZDWsfFRp18));
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp19) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp19));
                if (numValueOf == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                mY3jR2.setShowAnim(boolValueOf);
                mY3jR2.setMessageContent(lNd998wIqeJCB.isNull(iZDWsfFRp20) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp20));
                mY3jR2.setOperatorMessage(((int) lNd998wIqeJCB.getLong(iZDWsfFRp21)) != 0);
                mY3jR2.setChannelType(lNd998wIqeJCB.isNull(iZDWsfFRp22) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp22));
                mY3jR2.setCustomType(lNd998wIqeJCB.isNull(iZDWsfFRp23) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp23));
                mY3jR2.setData(lNd998wIqeJCB.isNull(iZDWsfFRp24) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp24));
                mY3jR2.setErrorCode((int) lNd998wIqeJCB.getLong(iZDWsfFRp25));
                mY3jR2.setSilent(((int) lNd998wIqeJCB.getLong(iZDWsfFRp26)) != 0);
                mY3jR2.setMentionType(lNd998wIqeJCB.isNull(iZDWsfFRp27) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp27));
                mY3jR2.setSender(lNd998wIqeJCB.isNull(iZDWsfFRp28) ? null : lNd998wIqeJCB.getBlob(iZDWsfFRp28));
                mY3jR2.setParentMessageId(lNd998wIqeJCB.isNull(iZDWsfFRp29) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp29)));
                mY3jR2.setParentMessageText(lNd998wIqeJCB.isNull(iZDWsfFRp30) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp30));
                mY3jR2.setType(lNd998wIqeJCB.isNull(iZDWsfFRp31) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp31));
                mY3jR2.setFileUrl(lNd998wIqeJCB.isNull(iZDWsfFRp32) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp32));
                mY3jR2.setFileName(lNd998wIqeJCB.isNull(iZDWsfFRp33) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp33));
                mY3jR2.setFileDownloadManagerId(lNd998wIqeJCB.isNull(iZDWsfFRp34) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp34)));
                mY3jR2.setFileUriString(lNd998wIqeJCB.isNull(iZDWsfFRp35) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp35));
                mY3jR2.setDownloadProgress(lNd998wIqeJCB.isNull(iZDWsfFRp36) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp36)));
                mY3jR2.setAdmin(((int) lNd998wIqeJCB.getLong(iZDWsfFRp37)) != 0);
                mY3jR2.setLocalPayStatus(((int) lNd998wIqeJCB.getLong(iZDWsfFRp38)) != 0);
                Integer numValueOf2 = lNd998wIqeJCB.isNull(iZDWsfFRp39) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp39));
                if (numValueOf2 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf2.intValue() != 0);
                }
                mY3jR2.setFromNotificationReply(boolValueOf2);
                mY3jR2.setMentionMessageTemplateText(lNd998wIqeJCB.isNull(iZDWsfFRp40) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp40));
                mY3jR2.setFileSize(lNd998wIqeJCB.isNull(iZDWsfFRp41) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp41)));
                mY3jR2.setThumbnail(lNd998wIqeJCB.isNull(iZDWsfFRp42) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp42));
                mY3jR2.setFileType(lNd998wIqeJCB.isNull(iZDWsfFRp43) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp43));
                mY3jR2.setPaymentStatus(lNd998wIqeJCB.isNull(iZDWsfFRp44) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp44)));
                Integer numValueOf3 = lNd998wIqeJCB.isNull(iZDWsfFRp45) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp45));
                if (numValueOf3 != null) {
                    boolValueOf3 = Boolean.valueOf(numValueOf3.intValue() != 0);
                }
                mY3jR2.setHidden(boolValueOf3);
                mY3jR = mY3jR2;
            }
            lNd998wIqeJCB.close();
            return mY3jR;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }
}
