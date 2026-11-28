package com.paytm.notification;

import androidx.navigation.internal.BX.meAnPBps;
import androidx.room.UvR31Td;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class PushAppDatabase_Impl extends PushAppDatabase {
    public volatile Y5.JQAVH qLLw0g;
    public volatile Y5.MY3jR zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes2.dex */
    public class MY3jR extends UvR31Td {
        public MY3jR(int i10, String str, String str2) {
            super(i10, str, str2);
        }

        @Override // androidx.room.UvR31Td
        public void createAllTables(subv8.AAnYcst aAnYcst) {
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS `NotificationData` (`date` INTEGER NOT NULL, `priority` INTEGER, `status_push` INTEGER NOT NULL, `status_flash` INTEGER NOT NULL, `display_time` INTEGER NOT NULL, `campaignId` TEXT, `pushId` TEXT, `type` TEXT NOT NULL, `title` TEXT, `message` TEXT, `deep_link` TEXT, `extras` TEXT, `channelId` TEXT, `receiveTime` INTEGER, `expiry` INTEGER NOT NULL, `notificationId` INTEGER NOT NULL, `subtext` TEXT, `largeIconUrl` TEXT, `deep_link_type` TEXT, `rich_push` INTEGER NOT NULL, `server_receive_time` INTEGER NOT NULL, `messageId` TEXT, `senderId` TEXT, `sendTime` INTEGER, `notificationClient` TEXT, `campaign_type` TEXT, `cohort` TEXT, `key_1` TEXT, `key_2` TEXT, `key_3` TEXT, `push_context` TEXT, `push_group_id` TEXT, PRIMARY KEY(`notificationId`))");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS `PushData` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `pushIdentifier` TEXT, `expiry` INTEGER NOT NULL)");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '160a26ad900f1c6c600022583e6e5507')");
        }

        @Override // androidx.room.UvR31Td
        public void dropAllTables(subv8.AAnYcst aAnYcst) {
            subv8.MY3jR.eszJ2B0a(aAnYcst, "DROP TABLE IF EXISTS `NotificationData`");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "DROP TABLE IF EXISTS `PushData`");
        }

        @Override // androidx.room.UvR31Td
        public void onOpen(subv8.AAnYcst aAnYcst) {
            PushAppDatabase_Impl.this.internalInitInvalidationTracker(aAnYcst);
        }

        @Override // androidx.room.UvR31Td
        public void onPreMigrate(subv8.AAnYcst aAnYcst) {
            androidx.room.util.AAnYcst.aXYSYCVY(aAnYcst);
        }

        @Override // androidx.room.UvR31Td
        public UvR31Td.MY3jR onValidateSchema(subv8.AAnYcst aAnYcst) {
            HashMap map = new HashMap(32);
            map.put("date", new androidx.room.util.NUIvmoc.MY3jR("date", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map.put("priority", new androidx.room.util.NUIvmoc.MY3jR("priority", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map.put("status_push", new androidx.room.util.NUIvmoc.MY3jR("status_push", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map.put("status_flash", new androidx.room.util.NUIvmoc.MY3jR("status_flash", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map.put("display_time", new androidx.room.util.NUIvmoc.MY3jR("display_time", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map.put("campaignId", new androidx.room.util.NUIvmoc.MY3jR("campaignId", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("pushId", new androidx.room.util.NUIvmoc.MY3jR("pushId", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("type", new androidx.room.util.NUIvmoc.MY3jR("type", SFConstants.TEXT_FORMAT, true, 0, null, 1));
            map.put("title", new androidx.room.util.NUIvmoc.MY3jR("title", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("message", new androidx.room.util.NUIvmoc.MY3jR("message", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("deep_link", new androidx.room.util.NUIvmoc.MY3jR("deep_link", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put(p497q7.SFMiYa.EXTRAS, new androidx.room.util.NUIvmoc.MY3jR(p497q7.SFMiYa.EXTRAS, SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("channelId", new androidx.room.util.NUIvmoc.MY3jR("channelId", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("receiveTime", new androidx.room.util.NUIvmoc.MY3jR("receiveTime", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map.put("expiry", new androidx.room.util.NUIvmoc.MY3jR("expiry", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map.put("notificationId", new androidx.room.util.NUIvmoc.MY3jR("notificationId", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 1, null, 1));
            map.put("subtext", new androidx.room.util.NUIvmoc.MY3jR("subtext", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("largeIconUrl", new androidx.room.util.NUIvmoc.MY3jR("largeIconUrl", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("deep_link_type", new androidx.room.util.NUIvmoc.MY3jR("deep_link_type", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("rich_push", new androidx.room.util.NUIvmoc.MY3jR("rich_push", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map.put("server_receive_time", new androidx.room.util.NUIvmoc.MY3jR("server_receive_time", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map.put("messageId", new androidx.room.util.NUIvmoc.MY3jR("messageId", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("senderId", new androidx.room.util.NUIvmoc.MY3jR("senderId", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put(meAnPBps.xlTxuDSACKQ, new androidx.room.util.NUIvmoc.MY3jR(meAnPBps.xlTxuDSACKQ, p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map.put("notificationClient", new androidx.room.util.NUIvmoc.MY3jR("notificationClient", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("campaign_type", new androidx.room.util.NUIvmoc.MY3jR("campaign_type", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("cohort", new androidx.room.util.NUIvmoc.MY3jR("cohort", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("key_1", new androidx.room.util.NUIvmoc.MY3jR("key_1", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("key_2", new androidx.room.util.NUIvmoc.MY3jR("key_2", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("key_3", new androidx.room.util.NUIvmoc.MY3jR("key_3", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("push_context", new androidx.room.util.NUIvmoc.MY3jR("push_context", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("push_group_id", new androidx.room.util.NUIvmoc.MY3jR("push_group_id", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            androidx.room.util.NUIvmoc nUIvmoc = new androidx.room.util.NUIvmoc("NotificationData", map, new HashSet(0), new HashSet(0));
            androidx.room.util.NUIvmoc nUIvmocAXYSYCVY = androidx.room.util.NUIvmoc.aXYSYCVY(aAnYcst, "NotificationData");
            if (!nUIvmoc.equals(nUIvmocAXYSYCVY)) {
                return new UvR31Td.MY3jR(false, "NotificationData(com.paytm.notification.models.db.NotificationData).\n Expected:\n" + nUIvmoc + "\n Found:\n" + nUIvmocAXYSYCVY);
            }
            HashMap map2 = new HashMap(3);
            map2.put("id", new androidx.room.util.NUIvmoc.MY3jR("id", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 1, null, 1));
            map2.put("pushIdentifier", new androidx.room.util.NUIvmoc.MY3jR("pushIdentifier", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map2.put("expiry", new androidx.room.util.NUIvmoc.MY3jR("expiry", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            androidx.room.util.NUIvmoc nUIvmoc2 = new androidx.room.util.NUIvmoc("PushData", map2, new HashSet(0), new HashSet(0));
            androidx.room.util.NUIvmoc nUIvmocAXYSYCVY2 = androidx.room.util.NUIvmoc.aXYSYCVY(aAnYcst, "PushData");
            if (nUIvmoc2.equals(nUIvmocAXYSYCVY2)) {
                return new UvR31Td.MY3jR(true, null);
            }
            return new UvR31Td.MY3jR(false, "PushData(com.paytm.notification.models.db.PushData).\n Expected:\n" + nUIvmoc2 + "\n Found:\n" + nUIvmocAXYSYCVY2);
        }

        @Override // androidx.room.UvR31Td
        public void onCreate(subv8.AAnYcst aAnYcst) {
        }

        @Override // androidx.room.UvR31Td
        public void onPostMigrate(subv8.AAnYcst aAnYcst) {
        }
    }

    @Override // androidx.room.Qq2TyU2J
    public void clearAllTables() {
        super.performClear(false, "NotificationData", "PushData");
    }

    @Override // androidx.room.Qq2TyU2J
    public androidx.room.NUIvmoc createInvalidationTracker() {
        return new androidx.room.NUIvmoc(this, new HashMap(0), new HashMap(0), "NotificationData", "PushData");
    }

    @Override // com.paytm.notification.PushAppDatabase
    public Y5.MY3jR eImdmIyv() {
        Y5.MY3jR mY3jR;
        if (this.zPJpxWz != null) {
            return this.zPJpxWz;
        }
        synchronized (this) {
            try {
                if (this.zPJpxWz == null) {
                    this.zPJpxWz = new Y5.HicDZW(this);
                }
                mY3jR = this.zPJpxWz;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return mY3jR;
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
        map.put(Y5.MY3jR.class, Y5.HicDZW.uYRSwDm());
        map.put(Y5.JQAVH.class, Y5.VI3TfJlk.qLLw0g());
        return map;
    }

    @Override // com.paytm.notification.PushAppDatabase
    public Y5.JQAVH mK94T() {
        Y5.JQAVH jqavh;
        if (this.qLLw0g != null) {
            return this.qLLw0g;
        }
        synchronized (this) {
            try {
                if (this.qLLw0g == null) {
                    this.qLLw0g = new Y5.VI3TfJlk(this);
                }
                jqavh = this.qLLw0g;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return jqavh;
    }

    @Override // androidx.room.Qq2TyU2J
    public UvR31Td createOpenDelegate() {
        return new MY3jR(11, "160a26ad900f1c6c600022583e6e5507", "dd136eb46d5a83f3c04d6efd1fb4f137");
    }
}
