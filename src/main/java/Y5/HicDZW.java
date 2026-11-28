package Y5;

import androidx.room.Qq2TyU2J;
import com.paytm.notification.models.db.NotificationData;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class HicDZW implements Y5.MY3jR {
    public final androidx.room.JQAVH aXYSYCVY = new MY3jR();
    public final Qq2TyU2J eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends androidx.room.JQAVH {
        public MY3jR() {
        }

        @Override // androidx.room.JQAVH
        public String createQuery() {
            return "INSERT OR REPLACE INTO `NotificationData` (`date`,`priority`,`status_push`,`status_flash`,`display_time`,`campaignId`,`pushId`,`type`,`title`,`message`,`deep_link`,`extras`,`channelId`,`receiveTime`,`expiry`,`notificationId`,`subtext`,`largeIconUrl`,`deep_link_type`,`rich_push`,`server_receive_time`,`messageId`,`senderId`,`sendTime`,`notificationClient`,`campaign_type`,`cohort`,`key_1`,`key_2`,`key_3`,`push_context`,`push_group_id`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void bind(subv8.LNd998w lNd998w, NotificationData notificationData) {
            lNd998w.sMxPLer(1, notificationData.getDate());
            if (notificationData.getPriority() == null) {
                lNd998w.eImdmIyv(2);
            } else {
                lNd998w.sMxPLer(2, notificationData.getPriority().intValue());
            }
            lNd998w.sMxPLer(3, notificationData.getStatusPush());
            lNd998w.sMxPLer(4, notificationData.getStatusFlash());
            lNd998w.sMxPLer(5, notificationData.getDisplayTime());
            if (notificationData.getCampaignId() == null) {
                lNd998w.eImdmIyv(6);
            } else {
                lNd998w.mdZSo(6, notificationData.getCampaignId());
            }
            if (notificationData.getPushId() == null) {
                lNd998w.eImdmIyv(7);
            } else {
                lNd998w.mdZSo(7, notificationData.getPushId());
            }
            if (notificationData.getType() == null) {
                lNd998w.eImdmIyv(8);
            } else {
                lNd998w.mdZSo(8, notificationData.getType());
            }
            if (notificationData.getTitle() == null) {
                lNd998w.eImdmIyv(9);
            } else {
                lNd998w.mdZSo(9, notificationData.getTitle());
            }
            if (notificationData.getMessage() == null) {
                lNd998w.eImdmIyv(10);
            } else {
                lNd998w.mdZSo(10, notificationData.getMessage());
            }
            if (notificationData.getDeepLink() == null) {
                lNd998w.eImdmIyv(11);
            } else {
                lNd998w.mdZSo(11, notificationData.getDeepLink());
            }
            if (notificationData.getExtras() == null) {
                lNd998w.eImdmIyv(12);
            } else {
                lNd998w.mdZSo(12, notificationData.getExtras());
            }
            if (notificationData.getChannelId() == null) {
                lNd998w.eImdmIyv(13);
            } else {
                lNd998w.mdZSo(13, notificationData.getChannelId());
            }
            if (notificationData.getReceiveTime() == null) {
                lNd998w.eImdmIyv(14);
            } else {
                lNd998w.sMxPLer(14, notificationData.getReceiveTime().longValue());
            }
            lNd998w.sMxPLer(15, notificationData.getExpiry());
            lNd998w.sMxPLer(16, notificationData.getNotificationId());
            if (notificationData.getSubText() == null) {
                lNd998w.eImdmIyv(17);
            } else {
                lNd998w.mdZSo(17, notificationData.getSubText());
            }
            if (notificationData.getLargeIconUrl() == null) {
                lNd998w.eImdmIyv(18);
            } else {
                lNd998w.mdZSo(18, notificationData.getLargeIconUrl());
            }
            if (notificationData.getDeepLinkType() == null) {
                lNd998w.eImdmIyv(19);
            } else {
                lNd998w.mdZSo(19, notificationData.getDeepLinkType());
            }
            lNd998w.sMxPLer(20, notificationData.getIsRichPush() ? 1L : 0L);
            lNd998w.sMxPLer(21, notificationData.getServerReceiveTime());
            if (notificationData.getMessageId() == null) {
                lNd998w.eImdmIyv(22);
            } else {
                lNd998w.mdZSo(22, notificationData.getMessageId());
            }
            if (notificationData.getSenderId() == null) {
                lNd998w.eImdmIyv(23);
            } else {
                lNd998w.mdZSo(23, notificationData.getSenderId());
            }
            if (notificationData.getSendTime() == null) {
                lNd998w.eImdmIyv(24);
            } else {
                lNd998w.sMxPLer(24, notificationData.getSendTime().longValue());
            }
            if (notificationData.getNotificationClient() == null) {
                lNd998w.eImdmIyv(25);
            } else {
                lNd998w.mdZSo(25, notificationData.getNotificationClient());
            }
            if (notificationData.getCampaignType() == null) {
                lNd998w.eImdmIyv(26);
            } else {
                lNd998w.mdZSo(26, notificationData.getCampaignType());
            }
            if (notificationData.getCohort() == null) {
                lNd998w.eImdmIyv(27);
            } else {
                lNd998w.mdZSo(27, notificationData.getCohort());
            }
            if (notificationData.getKey1() == null) {
                lNd998w.eImdmIyv(28);
            } else {
                lNd998w.mdZSo(28, notificationData.getKey1());
            }
            if (notificationData.getKey2() == null) {
                lNd998w.eImdmIyv(29);
            } else {
                lNd998w.mdZSo(29, notificationData.getKey2());
            }
            if (notificationData.getKey3() == null) {
                lNd998w.eImdmIyv(30);
            } else {
                lNd998w.mdZSo(30, notificationData.getKey3());
            }
            if (notificationData.getPushContext() == null) {
                lNd998w.eImdmIyv(31);
            } else {
                lNd998w.mdZSo(31, notificationData.getPushContext());
            }
            if (notificationData.getPushGroupId() == null) {
                lNd998w.eImdmIyv(32);
            } else {
                lNd998w.mdZSo(32, notificationData.getPushGroupId());
            }
        }
    }

    public HicDZW(Qq2TyU2J qq2TyU2J) {
        this.eszJ2B0a = qq2TyU2J;
    }

    public static /* synthetic */ List dUI84(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM NotificationData");
        try {
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "date");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "priority");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "status_push");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "status_flash");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "display_time");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "campaignId");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "pushId");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "type");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "title");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "message");
            int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "deep_link");
            int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.EXTRAS);
            int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "channelId");
            int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "receiveTime");
            int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "expiry");
            int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "notificationId");
            int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "subtext");
            int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "largeIconUrl");
            int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "deep_link_type");
            int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "rich_push");
            int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "server_receive_time");
            int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "messageId");
            int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "senderId");
            int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sendTime");
            int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "notificationClient");
            int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "campaign_type");
            int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "cohort");
            int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "key_1");
            int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "key_2");
            int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "key_3");
            int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "push_context");
            int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "push_group_id");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                ArrayList arrayList2 = arrayList;
                NotificationData notificationData = new NotificationData();
                int i10 = iZDWsfFRp13;
                int i11 = iZDWsfFRp14;
                notificationData.setDate(lNd998wIqeJCB.getLong(iZDWsfFRp));
                notificationData.setPriority(lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp2)));
                notificationData.setStatusPush((int) lNd998wIqeJCB.getLong(iZDWsfFRp3));
                notificationData.setStatusFlash((int) lNd998wIqeJCB.getLong(iZDWsfFRp4));
                notificationData.setDisplayTime(lNd998wIqeJCB.getLong(iZDWsfFRp5));
                notificationData.setCampaignId(lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6));
                notificationData.setPushId(lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7));
                notificationData.setType(lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8));
                notificationData.setTitle(lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp9));
                notificationData.setMessage(lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10));
                notificationData.setDeepLink(lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11));
                notificationData.setExtras(lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp12));
                notificationData.setChannelId(lNd998wIqeJCB.isNull(i10) ? null : lNd998wIqeJCB.xtQACAHT(i10));
                notificationData.setReceiveTime(lNd998wIqeJCB.isNull(i11) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i11)));
                int i12 = iZDWsfFRp15;
                int i13 = iZDWsfFRp2;
                int i14 = iZDWsfFRp3;
                notificationData.setExpiry(lNd998wIqeJCB.getLong(i12));
                int i15 = iZDWsfFRp16;
                int i16 = iZDWsfFRp4;
                notificationData.setNotificationId((int) lNd998wIqeJCB.getLong(i15));
                int i17 = iZDWsfFRp17;
                notificationData.setSubText(lNd998wIqeJCB.isNull(i17) ? null : lNd998wIqeJCB.xtQACAHT(i17));
                int i18 = iZDWsfFRp18;
                notificationData.setLargeIconUrl(lNd998wIqeJCB.isNull(i18) ? null : lNd998wIqeJCB.xtQACAHT(i18));
                iZDWsfFRp19 = iZDWsfFRp19;
                notificationData.setDeepLinkType(lNd998wIqeJCB.isNull(iZDWsfFRp19) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp19));
                int i19 = iZDWsfFRp20;
                notificationData.setRichPush(((int) lNd998wIqeJCB.getLong(i19)) != 0);
                int i20 = iZDWsfFRp21;
                notificationData.setServerReceiveTime(lNd998wIqeJCB.getLong(i20));
                int i21 = iZDWsfFRp22;
                notificationData.setMessageId(lNd998wIqeJCB.isNull(i21) ? null : lNd998wIqeJCB.xtQACAHT(i21));
                int i22 = iZDWsfFRp23;
                notificationData.setSenderId(lNd998wIqeJCB.isNull(i22) ? null : lNd998wIqeJCB.xtQACAHT(i22));
                iZDWsfFRp24 = iZDWsfFRp24;
                notificationData.setSendTime(lNd998wIqeJCB.isNull(iZDWsfFRp24) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp24)));
                iZDWsfFRp25 = iZDWsfFRp25;
                notificationData.setNotificationClient(lNd998wIqeJCB.isNull(iZDWsfFRp25) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp25));
                iZDWsfFRp26 = iZDWsfFRp26;
                notificationData.setCampaignType(lNd998wIqeJCB.isNull(iZDWsfFRp26) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp26));
                iZDWsfFRp27 = iZDWsfFRp27;
                notificationData.setCohort(lNd998wIqeJCB.isNull(iZDWsfFRp27) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp27));
                iZDWsfFRp28 = iZDWsfFRp28;
                notificationData.setKey1(lNd998wIqeJCB.isNull(iZDWsfFRp28) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp28));
                iZDWsfFRp29 = iZDWsfFRp29;
                notificationData.setKey2(lNd998wIqeJCB.isNull(iZDWsfFRp29) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp29));
                iZDWsfFRp30 = iZDWsfFRp30;
                notificationData.setKey3(lNd998wIqeJCB.isNull(iZDWsfFRp30) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp30));
                iZDWsfFRp31 = iZDWsfFRp31;
                notificationData.setPushContext(lNd998wIqeJCB.isNull(iZDWsfFRp31) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp31));
                iZDWsfFRp32 = iZDWsfFRp32;
                notificationData.setPushGroupId(lNd998wIqeJCB.isNull(iZDWsfFRp32) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp32));
                arrayList2.add(notificationData);
                iZDWsfFRp2 = i13;
                iZDWsfFRp15 = i12;
                iZDWsfFRp18 = i18;
                iZDWsfFRp21 = i20;
                iZDWsfFRp23 = i22;
                iZDWsfFRp4 = i16;
                iZDWsfFRp16 = i15;
                iZDWsfFRp17 = i17;
                iZDWsfFRp20 = i19;
                iZDWsfFRp22 = i21;
                iZDWsfFRp13 = i10;
                iZDWsfFRp14 = i11;
                iZDWsfFRp3 = i14;
                arrayList = arrayList2;
                iZDWsfFRp = iZDWsfFRp;
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Object oZ7qYn(int i10, int i11, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("Update NotificationData SET status_push = ? WHERE notificationId = ?");
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            lNd998wIqeJCB.sMxPLer(2, i11);
            lNd998wIqeJCB.iQJlO();
            return null;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ NotificationData q1ORKN(int i10, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM NotificationData WHERE notificationId = ?");
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "date");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "priority");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "status_push");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "status_flash");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "display_time");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "campaignId");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "pushId");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "type");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "title");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "message");
            int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "deep_link");
            int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.EXTRAS);
            int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "channelId");
            int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "receiveTime");
            int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "expiry");
            int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "notificationId");
            int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "subtext");
            int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "largeIconUrl");
            int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "deep_link_type");
            int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "rich_push");
            int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "server_receive_time");
            int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "messageId");
            int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "senderId");
            int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sendTime");
            int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "notificationClient");
            int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "campaign_type");
            int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "cohort");
            int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "key_1");
            int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "key_2");
            int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "key_3");
            int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "push_context");
            int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "push_group_id");
            NotificationData notificationData = null;
            if (lNd998wIqeJCB.iQJlO()) {
                NotificationData notificationData2 = new NotificationData();
                notificationData2.setDate(lNd998wIqeJCB.getLong(iZDWsfFRp));
                notificationData2.setPriority(lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp2)));
                notificationData2.setStatusPush((int) lNd998wIqeJCB.getLong(iZDWsfFRp3));
                notificationData2.setStatusFlash((int) lNd998wIqeJCB.getLong(iZDWsfFRp4));
                notificationData2.setDisplayTime(lNd998wIqeJCB.getLong(iZDWsfFRp5));
                notificationData2.setCampaignId(lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6));
                notificationData2.setPushId(lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7));
                notificationData2.setType(lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8));
                notificationData2.setTitle(lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp9));
                notificationData2.setMessage(lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10));
                notificationData2.setDeepLink(lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11));
                notificationData2.setExtras(lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp12));
                notificationData2.setChannelId(lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp13));
                notificationData2.setReceiveTime(lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp14)));
                notificationData2.setExpiry(lNd998wIqeJCB.getLong(iZDWsfFRp15));
                notificationData2.setNotificationId((int) lNd998wIqeJCB.getLong(iZDWsfFRp16));
                notificationData2.setSubText(lNd998wIqeJCB.isNull(iZDWsfFRp17) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp17));
                notificationData2.setLargeIconUrl(lNd998wIqeJCB.isNull(iZDWsfFRp18) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp18));
                notificationData2.setDeepLinkType(lNd998wIqeJCB.isNull(iZDWsfFRp19) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp19));
                notificationData2.setRichPush(((int) lNd998wIqeJCB.getLong(iZDWsfFRp20)) != 0);
                notificationData2.setServerReceiveTime(lNd998wIqeJCB.getLong(iZDWsfFRp21));
                notificationData2.setMessageId(lNd998wIqeJCB.isNull(iZDWsfFRp22) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp22));
                notificationData2.setSenderId(lNd998wIqeJCB.isNull(iZDWsfFRp23) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp23));
                notificationData2.setSendTime(lNd998wIqeJCB.isNull(iZDWsfFRp24) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp24)));
                notificationData2.setNotificationClient(lNd998wIqeJCB.isNull(iZDWsfFRp25) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp25));
                notificationData2.setCampaignType(lNd998wIqeJCB.isNull(iZDWsfFRp26) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp26));
                notificationData2.setCohort(lNd998wIqeJCB.isNull(iZDWsfFRp27) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp27));
                notificationData2.setKey1(lNd998wIqeJCB.isNull(iZDWsfFRp28) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp28));
                notificationData2.setKey2(lNd998wIqeJCB.isNull(iZDWsfFRp29) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp29));
                notificationData2.setKey3(lNd998wIqeJCB.isNull(iZDWsfFRp30) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp30));
                notificationData2.setPushContext(lNd998wIqeJCB.isNull(iZDWsfFRp31) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp31));
                notificationData2.setPushGroupId(lNd998wIqeJCB.isNull(iZDWsfFRp32) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp32));
                notificationData = notificationData2;
            }
            return notificationData;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Object qLLw0g(int i10, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("Delete FROM NotificationData WHERE notificationId = ?");
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            lNd998wIqeJCB.iQJlO();
            return null;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Object rjljd6i(long j10, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("Delete FROM NotificationData WHERE receiveTime <= ? ");
        try {
            lNd998wIqeJCB.sMxPLer(1, j10);
            lNd998wIqeJCB.iQJlO();
            return null;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ NotificationData uTIfLNK0(String str, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM NotificationData WHERE push_group_id = ?");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "date");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "priority");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "status_push");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "status_flash");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "display_time");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "campaignId");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "pushId");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "type");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "title");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "message");
            int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "deep_link");
            int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.EXTRAS);
            int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "channelId");
            int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "receiveTime");
            int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "expiry");
            int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "notificationId");
            int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "subtext");
            int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "largeIconUrl");
            int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "deep_link_type");
            int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "rich_push");
            int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "server_receive_time");
            int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "messageId");
            int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "senderId");
            int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sendTime");
            int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "notificationClient");
            int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "campaign_type");
            int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "cohort");
            int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "key_1");
            int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "key_2");
            int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "key_3");
            int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "push_context");
            int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "push_group_id");
            NotificationData notificationData = null;
            if (lNd998wIqeJCB.iQJlO()) {
                NotificationData notificationData2 = new NotificationData();
                notificationData2.setDate(lNd998wIqeJCB.getLong(iZDWsfFRp));
                notificationData2.setPriority(lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp2)));
                notificationData2.setStatusPush((int) lNd998wIqeJCB.getLong(iZDWsfFRp3));
                notificationData2.setStatusFlash((int) lNd998wIqeJCB.getLong(iZDWsfFRp4));
                notificationData2.setDisplayTime(lNd998wIqeJCB.getLong(iZDWsfFRp5));
                notificationData2.setCampaignId(lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6));
                notificationData2.setPushId(lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7));
                notificationData2.setType(lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8));
                notificationData2.setTitle(lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp9));
                notificationData2.setMessage(lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10));
                notificationData2.setDeepLink(lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11));
                notificationData2.setExtras(lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp12));
                notificationData2.setChannelId(lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp13));
                notificationData2.setReceiveTime(lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp14)));
                notificationData2.setExpiry(lNd998wIqeJCB.getLong(iZDWsfFRp15));
                notificationData2.setNotificationId((int) lNd998wIqeJCB.getLong(iZDWsfFRp16));
                notificationData2.setSubText(lNd998wIqeJCB.isNull(iZDWsfFRp17) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp17));
                notificationData2.setLargeIconUrl(lNd998wIqeJCB.isNull(iZDWsfFRp18) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp18));
                notificationData2.setDeepLinkType(lNd998wIqeJCB.isNull(iZDWsfFRp19) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp19));
                notificationData2.setRichPush(((int) lNd998wIqeJCB.getLong(iZDWsfFRp20)) != 0);
                notificationData2.setServerReceiveTime(lNd998wIqeJCB.getLong(iZDWsfFRp21));
                notificationData2.setMessageId(lNd998wIqeJCB.isNull(iZDWsfFRp22) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp22));
                notificationData2.setSenderId(lNd998wIqeJCB.isNull(iZDWsfFRp23) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp23));
                notificationData2.setSendTime(lNd998wIqeJCB.isNull(iZDWsfFRp24) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp24)));
                notificationData2.setNotificationClient(lNd998wIqeJCB.isNull(iZDWsfFRp25) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp25));
                notificationData2.setCampaignType(lNd998wIqeJCB.isNull(iZDWsfFRp26) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp26));
                notificationData2.setCohort(lNd998wIqeJCB.isNull(iZDWsfFRp27) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp27));
                notificationData2.setKey1(lNd998wIqeJCB.isNull(iZDWsfFRp28) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp28));
                notificationData2.setKey2(lNd998wIqeJCB.isNull(iZDWsfFRp29) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp29));
                notificationData2.setKey3(lNd998wIqeJCB.isNull(iZDWsfFRp30) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp30));
                notificationData2.setPushContext(lNd998wIqeJCB.isNull(iZDWsfFRp31) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp31));
                notificationData2.setPushGroupId(lNd998wIqeJCB.isNull(iZDWsfFRp32) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp32));
                notificationData = notificationData2;
            }
            lNd998wIqeJCB.close();
            return notificationData;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public static List uYRSwDm() {
        return Collections.EMPTY_LIST;
    }

    @Override // Y5.MY3jR
    public void aXYSYCVY(final NotificationData notificationData) {
        notificationData.getClass();
        androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, false, true, new Function1() { // from class: Y5.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.yxejkub(notificationData, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // Y5.MY3jR
    public void eLbhX59K(final int i10, final int i11) {
        androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, false, true, new Function1() { // from class: Y5.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HicDZW.oZ7qYn(i11, i10, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // Y5.MY3jR
    public NotificationData eszJ2B0a(final String str) {
        return (NotificationData) androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, true, false, new Function1() { // from class: Y5.W7Cnq5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HicDZW.uTIfLNK0(str, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // Y5.MY3jR
    public List get() {
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, true, false, new Function1() { // from class: Y5.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HicDZW.dUI84((subv8.AAnYcst) obj);
            }
        });
    }

    @Override // Y5.MY3jR
    public NotificationData ivfTYNl(final int i10) {
        return (NotificationData) androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, true, false, new Function1() { // from class: Y5.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HicDZW.q1ORKN(i10, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // Y5.MY3jR
    public void osx7Pl0E(final int i10) {
        androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, false, true, new Function1() { // from class: Y5.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HicDZW.qLLw0g(i10, (subv8.AAnYcst) obj);
            }
        });
    }

    public final /* synthetic */ Object yxejkub(NotificationData notificationData, subv8.AAnYcst aAnYcst) {
        this.aXYSYCVY.insert(aAnYcst, notificationData);
        return null;
    }

    @Override // Y5.MY3jR
    public void zDWsfFRp(final long j10) {
        androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, false, true, new Function1() { // from class: Y5.GU39Hcg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HicDZW.rjljd6i(j10, (subv8.AAnYcst) obj);
            }
        });
    }
}
