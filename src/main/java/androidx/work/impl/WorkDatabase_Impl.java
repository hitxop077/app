package androidx.work.impl;

import Jk.lHPv.dmEsJK;
import hby71.NwCF.cGjUweLtXwkulA;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class WorkDatabase_Impl extends WorkDatabase {
    public volatile weea2.Jg4Z0Io9 aXYSYCVY;
    public volatile weea2.NUIvmoc dUI84;
    public volatile weea2.AAnYcst eLbhX59K;
    public volatile weea2.JQAVH ivfTYNl;
    public volatile weea2.N1vNRFSd oZ7qYn;
    public volatile weea2.U080F osx7Pl0E;
    public volatile weea2.PGzD6265 zDWsfFRp;

    @Override // androidx.work.impl.WorkDatabase
    public weea2.Jg4Z0Io9 bsO5Vo() {
        weea2.Jg4Z0Io9 jg4Z0Io9;
        if (this.aXYSYCVY != null) {
            return this.aXYSYCVY;
        }
        synchronized (this) {
            try {
                if (this.aXYSYCVY == null) {
                    this.aXYSYCVY = new weea2.LksRT6(this);
                }
                jg4Z0Io9 = this.aXYSYCVY;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return jg4Z0Io9;
    }

    @Override // androidx.room.Qq2TyU2J
    public void clearAllTables() {
        super.assertNotMainThread();
        pg42gf77.RFQ3AA8 rfq3aa8ElpzZmY = super.getOpenHelper().elpzZmY();
        try {
            super.beginTransaction();
            rfq3aa8ElpzZmY.qTUhfZ("PRAGMA defer_foreign_keys = TRUE");
            rfq3aa8ElpzZmY.qTUhfZ("DELETE FROM `Dependency`");
            rfq3aa8ElpzZmY.qTUhfZ("DELETE FROM `WorkSpec`");
            rfq3aa8ElpzZmY.qTUhfZ("DELETE FROM `WorkTag`");
            rfq3aa8ElpzZmY.qTUhfZ("DELETE FROM `SystemIdInfo`");
            rfq3aa8ElpzZmY.qTUhfZ("DELETE FROM `WorkName`");
            rfq3aa8ElpzZmY.qTUhfZ("DELETE FROM `WorkProgress`");
            rfq3aa8ElpzZmY.qTUhfZ("DELETE FROM `Preference`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            rfq3aa8ElpzZmY.mnnFu("PRAGMA wal_checkpoint(FULL)").close();
            if (!rfq3aa8ElpzZmY.jG8vLKI()) {
                rfq3aa8ElpzZmY.qTUhfZ("VACUUM");
            }
        }
    }

    @Override // androidx.room.Qq2TyU2J
    public androidx.room.NUIvmoc createInvalidationTracker() {
        return new androidx.room.NUIvmoc(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // androidx.room.Qq2TyU2J
    public pg42gf77.LNd998w createOpenHelper(androidx.room.XbU7b xbU7b) {
        return xbU7b.eLbhX59K.eszJ2B0a(pg42gf77.LNd998w.AAnYcst.eszJ2B0a(xbU7b.eszJ2B0a).zDWsfFRp(xbU7b.aXYSYCVY).eLbhX59K(new androidx.room.QLaNltKD(xbU7b, new MY3jR(23), "86254750241babac4b8d52996a675549", "1cbd3130fa23b59692c061c594c16cc0")).aXYSYCVY());
    }

    @Override // androidx.room.Qq2TyU2J
    public List getAutoMigrations(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new UjGBKKw());
        arrayList.add(new QChIE25g());
        arrayList.add(new UvR31Td());
        arrayList.add(new O0DWnU());
        arrayList.add(new QLaNltKD());
        arrayList.add(new YcaGN());
        arrayList.add(new CWlPQz9u());
        arrayList.add(new BgOcqi());
        return arrayList;
    }

    @Override // androidx.room.Qq2TyU2J
    public Set getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.Qq2TyU2J
    public Map getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(weea2.Jg4Z0Io9.class, weea2.LksRT6.aNB31q());
        map.put(weea2.AAnYcst.class, weea2.RFQ3AA8.ivfTYNl());
        map.put(weea2.PGzD6265.class, weea2.AliKj1I.ivfTYNl());
        map.put(weea2.JQAVH.class, weea2.Lx1jI.oZ7qYn());
        map.put(weea2.U080F.class, weea2.VI3TfJlk.eLbhX59K());
        map.put(weea2.NUIvmoc.class, weea2.O5Z56VT6.eLbhX59K());
        map.put(weea2.N1vNRFSd.class, weea2.XbU7b.eLbhX59K());
        map.put(weea2.W7Cnq5.class, weea2.GU39Hcg.eszJ2B0a());
        return map;
    }

    @Override // androidx.work.impl.WorkDatabase
    public weea2.N1vNRFSd jAM6dcNA() {
        weea2.N1vNRFSd n1vNRFSd;
        if (this.oZ7qYn != null) {
            return this.oZ7qYn;
        }
        synchronized (this) {
            try {
                if (this.oZ7qYn == null) {
                    this.oZ7qYn = new weea2.XbU7b(this);
                }
                n1vNRFSd = this.oZ7qYn;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return n1vNRFSd;
    }

    @Override // androidx.work.impl.WorkDatabase
    public weea2.NUIvmoc n84TFkA9() {
        weea2.NUIvmoc nUIvmoc;
        if (this.dUI84 != null) {
            return this.dUI84;
        }
        synchronized (this) {
            try {
                if (this.dUI84 == null) {
                    this.dUI84 = new weea2.O5Z56VT6(this);
                }
                nUIvmoc = this.dUI84;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return nUIvmoc;
    }

    @Override // androidx.work.impl.WorkDatabase
    public weea2.U080F oyaOvpOs() {
        weea2.U080F u080f;
        if (this.osx7Pl0E != null) {
            return this.osx7Pl0E;
        }
        synchronized (this) {
            try {
                if (this.osx7Pl0E == null) {
                    this.osx7Pl0E = new weea2.VI3TfJlk(this);
                }
                u080f = this.osx7Pl0E;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return u080f;
    }

    @Override // androidx.work.impl.WorkDatabase
    public weea2.AAnYcst rJCQt16() {
        weea2.AAnYcst aAnYcst;
        if (this.eLbhX59K != null) {
            return this.eLbhX59K;
        }
        synchronized (this) {
            try {
                if (this.eLbhX59K == null) {
                    this.eLbhX59K = new weea2.RFQ3AA8(this);
                }
                aAnYcst = this.eLbhX59K;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return aAnYcst;
    }

    @Override // androidx.work.impl.WorkDatabase
    public weea2.JQAVH rtsRj() {
        weea2.JQAVH jqavh;
        if (this.ivfTYNl != null) {
            return this.ivfTYNl;
        }
        synchronized (this) {
            try {
                if (this.ivfTYNl == null) {
                    this.ivfTYNl = new weea2.Lx1jI(this);
                }
                jqavh = this.ivfTYNl;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return jqavh;
    }

    @Override // androidx.work.impl.WorkDatabase
    public weea2.PGzD6265 sMxPLer() {
        weea2.PGzD6265 pGzD6265;
        if (this.zDWsfFRp != null) {
            return this.zDWsfFRp;
        }
        synchronized (this) {
            try {
                if (this.zDWsfFRp == null) {
                    this.zDWsfFRp = new weea2.AliKj1I(this);
                }
                pGzD6265 = this.zDWsfFRp;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return pGzD6265;
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes2.dex */
    public class MY3jR extends androidx.room.QLaNltKD.AAnYcst {
        public MY3jR(int i10) {
            super(i10);
        }

        @Override // androidx.room.QLaNltKD.AAnYcst
        public void createAllTables(pg42gf77.RFQ3AA8 rfq3aa8) {
            rfq3aa8.qTUhfZ("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            rfq3aa8.qTUhfZ("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
            rfq3aa8.qTUhfZ("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
            rfq3aa8.qTUhfZ("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL DEFAULT -1, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807, `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0, `stop_reason` INTEGER NOT NULL DEFAULT -256, `trace_tag` TEXT, `required_network_type` INTEGER NOT NULL, `required_network_request` BLOB NOT NULL DEFAULT x'', `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
            rfq3aa8.qTUhfZ("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
            rfq3aa8.qTUhfZ("CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
            rfq3aa8.qTUhfZ("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            rfq3aa8.qTUhfZ("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
            rfq3aa8.qTUhfZ("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            rfq3aa8.qTUhfZ("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            rfq3aa8.qTUhfZ("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
            rfq3aa8.qTUhfZ("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            rfq3aa8.qTUhfZ("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
            rfq3aa8.qTUhfZ("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            rfq3aa8.qTUhfZ("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '86254750241babac4b8d52996a675549')");
        }

        @Override // androidx.room.QLaNltKD.AAnYcst
        public void dropAllTables(pg42gf77.RFQ3AA8 rfq3aa8) {
            rfq3aa8.qTUhfZ("DROP TABLE IF EXISTS `Dependency`");
            rfq3aa8.qTUhfZ("DROP TABLE IF EXISTS `WorkSpec`");
            rfq3aa8.qTUhfZ("DROP TABLE IF EXISTS `WorkTag`");
            rfq3aa8.qTUhfZ("DROP TABLE IF EXISTS `SystemIdInfo`");
            rfq3aa8.qTUhfZ("DROP TABLE IF EXISTS `WorkName`");
            rfq3aa8.qTUhfZ("DROP TABLE IF EXISTS `WorkProgress`");
            rfq3aa8.qTUhfZ("DROP TABLE IF EXISTS `Preference`");
            List list = ((androidx.room.Qq2TyU2J) WorkDatabase_Impl.this).mCallbacks;
            if (list != null) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    ((androidx.room.Qq2TyU2J.AAnYcst) it2.next()).onDestructiveMigration(rfq3aa8);
                }
            }
        }

        @Override // androidx.room.QLaNltKD.AAnYcst
        public void onCreate(pg42gf77.RFQ3AA8 rfq3aa8) {
            List list = ((androidx.room.Qq2TyU2J) WorkDatabase_Impl.this).mCallbacks;
            if (list != null) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    ((androidx.room.Qq2TyU2J.AAnYcst) it2.next()).onCreate(rfq3aa8);
                }
            }
        }

        @Override // androidx.room.QLaNltKD.AAnYcst
        public void onOpen(pg42gf77.RFQ3AA8 rfq3aa8) {
            ((androidx.room.Qq2TyU2J) WorkDatabase_Impl.this).mDatabase = rfq3aa8;
            rfq3aa8.qTUhfZ("PRAGMA foreign_keys = ON");
            WorkDatabase_Impl.this.internalInitInvalidationTracker(rfq3aa8);
            List list = ((androidx.room.Qq2TyU2J) WorkDatabase_Impl.this).mCallbacks;
            if (list != null) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    ((androidx.room.Qq2TyU2J.AAnYcst) it2.next()).onOpen(rfq3aa8);
                }
            }
        }

        @Override // androidx.room.QLaNltKD.AAnYcst
        public void onPreMigrate(pg42gf77.RFQ3AA8 rfq3aa8) {
            androidx.room.util.AAnYcst.eszJ2B0a(rfq3aa8);
        }

        @Override // androidx.room.QLaNltKD.AAnYcst
        public androidx.room.QLaNltKD.RFQ3AA8 onValidateSchema(pg42gf77.RFQ3AA8 rfq3aa8) {
            HashMap map = new HashMap(2);
            map.put("work_spec_id", new androidx.room.util.NUIvmoc.MY3jR("work_spec_id", SFConstants.TEXT_FORMAT, true, 1, null, 1));
            map.put("prerequisite_id", new androidx.room.util.NUIvmoc.MY3jR("prerequisite_id", SFConstants.TEXT_FORMAT, true, 2, null, 1));
            HashSet hashSet = new HashSet(2);
            List listAsList = Arrays.asList("work_spec_id");
            String str = dmEsJK.cPiRegaa;
            hashSet.add(new androidx.room.util.NUIvmoc.RFQ3AA8("WorkSpec", "CASCADE", "CASCADE", listAsList, Arrays.asList(str)));
            hashSet.add(new androidx.room.util.NUIvmoc.RFQ3AA8("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList(str)));
            HashSet hashSet2 = new HashSet(2);
            hashSet2.add(new androidx.room.util.NUIvmoc.LNd998w("index_Dependency_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
            hashSet2.add(new androidx.room.util.NUIvmoc.LNd998w("index_Dependency_prerequisite_id", false, Arrays.asList("prerequisite_id"), Arrays.asList("ASC")));
            androidx.room.util.NUIvmoc nUIvmoc = new androidx.room.util.NUIvmoc("Dependency", map, hashSet, hashSet2);
            androidx.room.util.NUIvmoc nUIvmocEszJ2B0a = androidx.room.util.NUIvmoc.eszJ2B0a(rfq3aa8, "Dependency");
            if (!nUIvmoc.equals(nUIvmocEszJ2B0a)) {
                return new androidx.room.QLaNltKD.RFQ3AA8(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + nUIvmoc + "\n Found:\n" + nUIvmocEszJ2B0a);
            }
            HashMap map2 = new HashMap(32);
            map2.put(str, new androidx.room.util.NUIvmoc.MY3jR(dmEsJK.cPiRegaa, SFConstants.TEXT_FORMAT, true, 1, null, 1));
            map2.put("state", new androidx.room.util.NUIvmoc.MY3jR("state", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map2.put("worker_class_name", new androidx.room.util.NUIvmoc.MY3jR("worker_class_name", SFConstants.TEXT_FORMAT, true, 0, null, 1));
            map2.put("input_merger_class_name", new androidx.room.util.NUIvmoc.MY3jR("input_merger_class_name", SFConstants.TEXT_FORMAT, true, 0, null, 1));
            map2.put("input", new androidx.room.util.NUIvmoc.MY3jR("input", "BLOB", true, 0, null, 1));
            map2.put("output", new androidx.room.util.NUIvmoc.MY3jR("output", "BLOB", true, 0, null, 1));
            map2.put("initial_delay", new androidx.room.util.NUIvmoc.MY3jR("initial_delay", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map2.put("interval_duration", new androidx.room.util.NUIvmoc.MY3jR("interval_duration", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map2.put("flex_duration", new androidx.room.util.NUIvmoc.MY3jR("flex_duration", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map2.put("run_attempt_count", new androidx.room.util.NUIvmoc.MY3jR("run_attempt_count", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map2.put("backoff_policy", new androidx.room.util.NUIvmoc.MY3jR("backoff_policy", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map2.put("backoff_delay_duration", new androidx.room.util.NUIvmoc.MY3jR("backoff_delay_duration", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map2.put("last_enqueue_time", new androidx.room.util.NUIvmoc.MY3jR("last_enqueue_time", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, "-1", 1));
            map2.put("minimum_retention_duration", new androidx.room.util.NUIvmoc.MY3jR("minimum_retention_duration", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map2.put("schedule_requested_at", new androidx.room.util.NUIvmoc.MY3jR("schedule_requested_at", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map2.put("run_in_foreground", new androidx.room.util.NUIvmoc.MY3jR("run_in_foreground", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map2.put("out_of_quota_policy", new androidx.room.util.NUIvmoc.MY3jR("out_of_quota_policy", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map2.put("period_count", new androidx.room.util.NUIvmoc.MY3jR("period_count", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, "0", 1));
            map2.put("generation", new androidx.room.util.NUIvmoc.MY3jR("generation", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, "0", 1));
            map2.put("next_schedule_time_override", new androidx.room.util.NUIvmoc.MY3jR("next_schedule_time_override", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, "9223372036854775807", 1));
            map2.put("next_schedule_time_override_generation", new androidx.room.util.NUIvmoc.MY3jR("next_schedule_time_override_generation", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, "0", 1));
            map2.put("stop_reason", new androidx.room.util.NUIvmoc.MY3jR("stop_reason", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, "-256", 1));
            map2.put("trace_tag", new androidx.room.util.NUIvmoc.MY3jR("trace_tag", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map2.put(cGjUweLtXwkulA.IVvWH, new androidx.room.util.NUIvmoc.MY3jR(cGjUweLtXwkulA.IVvWH, p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map2.put("required_network_request", new androidx.room.util.NUIvmoc.MY3jR("required_network_request", "BLOB", true, 0, "x''", 1));
            map2.put("requires_charging", new androidx.room.util.NUIvmoc.MY3jR("requires_charging", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map2.put("requires_device_idle", new androidx.room.util.NUIvmoc.MY3jR("requires_device_idle", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map2.put("requires_battery_not_low", new androidx.room.util.NUIvmoc.MY3jR("requires_battery_not_low", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map2.put("requires_storage_not_low", new androidx.room.util.NUIvmoc.MY3jR("requires_storage_not_low", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map2.put("trigger_content_update_delay", new androidx.room.util.NUIvmoc.MY3jR("trigger_content_update_delay", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map2.put("trigger_max_content_delay", new androidx.room.util.NUIvmoc.MY3jR("trigger_max_content_delay", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map2.put("content_uri_triggers", new androidx.room.util.NUIvmoc.MY3jR("content_uri_triggers", "BLOB", true, 0, null, 1));
            HashSet hashSet3 = new HashSet(0);
            HashSet hashSet4 = new HashSet(2);
            hashSet4.add(new androidx.room.util.NUIvmoc.LNd998w("index_WorkSpec_schedule_requested_at", false, Arrays.asList("schedule_requested_at"), Arrays.asList("ASC")));
            hashSet4.add(new androidx.room.util.NUIvmoc.LNd998w("index_WorkSpec_last_enqueue_time", false, Arrays.asList("last_enqueue_time"), Arrays.asList("ASC")));
            androidx.room.util.NUIvmoc nUIvmoc2 = new androidx.room.util.NUIvmoc("WorkSpec", map2, hashSet3, hashSet4);
            androidx.room.util.NUIvmoc nUIvmocEszJ2B0a2 = androidx.room.util.NUIvmoc.eszJ2B0a(rfq3aa8, "WorkSpec");
            if (!nUIvmoc2.equals(nUIvmocEszJ2B0a2)) {
                return new androidx.room.QLaNltKD.RFQ3AA8(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + nUIvmoc2 + "\n Found:\n" + nUIvmocEszJ2B0a2);
            }
            HashMap map3 = new HashMap(2);
            map3.put(Item.KEY_TAG, new androidx.room.util.NUIvmoc.MY3jR(Item.KEY_TAG, SFConstants.TEXT_FORMAT, true, 1, null, 1));
            map3.put("work_spec_id", new androidx.room.util.NUIvmoc.MY3jR("work_spec_id", SFConstants.TEXT_FORMAT, true, 2, null, 1));
            HashSet hashSet5 = new HashSet(1);
            hashSet5.add(new androidx.room.util.NUIvmoc.RFQ3AA8("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList(str)));
            HashSet hashSet6 = new HashSet(1);
            hashSet6.add(new androidx.room.util.NUIvmoc.LNd998w("index_WorkTag_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
            androidx.room.util.NUIvmoc nUIvmoc3 = new androidx.room.util.NUIvmoc("WorkTag", map3, hashSet5, hashSet6);
            androidx.room.util.NUIvmoc nUIvmocEszJ2B0a3 = androidx.room.util.NUIvmoc.eszJ2B0a(rfq3aa8, "WorkTag");
            if (!nUIvmoc3.equals(nUIvmocEszJ2B0a3)) {
                return new androidx.room.QLaNltKD.RFQ3AA8(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + nUIvmoc3 + "\n Found:\n" + nUIvmocEszJ2B0a3);
            }
            HashMap map4 = new HashMap(3);
            map4.put("work_spec_id", new androidx.room.util.NUIvmoc.MY3jR("work_spec_id", SFConstants.TEXT_FORMAT, true, 1, null, 1));
            map4.put("generation", new androidx.room.util.NUIvmoc.MY3jR("generation", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 2, "0", 1));
            map4.put("system_id", new androidx.room.util.NUIvmoc.MY3jR("system_id", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            HashSet hashSet7 = new HashSet(1);
            hashSet7.add(new androidx.room.util.NUIvmoc.RFQ3AA8("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList(str)));
            androidx.room.util.NUIvmoc nUIvmoc4 = new androidx.room.util.NUIvmoc("SystemIdInfo", map4, hashSet7, new HashSet(0));
            androidx.room.util.NUIvmoc nUIvmocEszJ2B0a4 = androidx.room.util.NUIvmoc.eszJ2B0a(rfq3aa8, "SystemIdInfo");
            if (!nUIvmoc4.equals(nUIvmocEszJ2B0a4)) {
                return new androidx.room.QLaNltKD.RFQ3AA8(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + nUIvmoc4 + "\n Found:\n" + nUIvmocEszJ2B0a4);
            }
            HashMap map5 = new HashMap(2);
            map5.put("name", new androidx.room.util.NUIvmoc.MY3jR("name", SFConstants.TEXT_FORMAT, true, 1, null, 1));
            map5.put("work_spec_id", new androidx.room.util.NUIvmoc.MY3jR("work_spec_id", SFConstants.TEXT_FORMAT, true, 2, null, 1));
            HashSet hashSet8 = new HashSet(1);
            hashSet8.add(new androidx.room.util.NUIvmoc.RFQ3AA8("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList(str)));
            HashSet hashSet9 = new HashSet(1);
            hashSet9.add(new androidx.room.util.NUIvmoc.LNd998w("index_WorkName_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
            androidx.room.util.NUIvmoc nUIvmoc5 = new androidx.room.util.NUIvmoc("WorkName", map5, hashSet8, hashSet9);
            androidx.room.util.NUIvmoc nUIvmocEszJ2B0a5 = androidx.room.util.NUIvmoc.eszJ2B0a(rfq3aa8, "WorkName");
            if (!nUIvmoc5.equals(nUIvmocEszJ2B0a5)) {
                return new androidx.room.QLaNltKD.RFQ3AA8(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + nUIvmoc5 + "\n Found:\n" + nUIvmocEszJ2B0a5);
            }
            HashMap map6 = new HashMap(2);
            map6.put("work_spec_id", new androidx.room.util.NUIvmoc.MY3jR("work_spec_id", SFConstants.TEXT_FORMAT, true, 1, null, 1));
            map6.put("progress", new androidx.room.util.NUIvmoc.MY3jR("progress", "BLOB", true, 0, null, 1));
            HashSet hashSet10 = new HashSet(1);
            hashSet10.add(new androidx.room.util.NUIvmoc.RFQ3AA8("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList(str)));
            androidx.room.util.NUIvmoc nUIvmoc6 = new androidx.room.util.NUIvmoc("WorkProgress", map6, hashSet10, new HashSet(0));
            androidx.room.util.NUIvmoc nUIvmocEszJ2B0a6 = androidx.room.util.NUIvmoc.eszJ2B0a(rfq3aa8, "WorkProgress");
            if (!nUIvmoc6.equals(nUIvmocEszJ2B0a6)) {
                return new androidx.room.QLaNltKD.RFQ3AA8(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + nUIvmoc6 + "\n Found:\n" + nUIvmocEszJ2B0a6);
            }
            HashMap map7 = new HashMap(2);
            map7.put("key", new androidx.room.util.NUIvmoc.MY3jR("key", SFConstants.TEXT_FORMAT, true, 1, null, 1));
            map7.put("long_value", new androidx.room.util.NUIvmoc.MY3jR("long_value", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            androidx.room.util.NUIvmoc nUIvmoc7 = new androidx.room.util.NUIvmoc("Preference", map7, new HashSet(0), new HashSet(0));
            androidx.room.util.NUIvmoc nUIvmocEszJ2B0a7 = androidx.room.util.NUIvmoc.eszJ2B0a(rfq3aa8, "Preference");
            if (nUIvmoc7.equals(nUIvmocEszJ2B0a7)) {
                return new androidx.room.QLaNltKD.RFQ3AA8(true, null);
            }
            return new androidx.room.QLaNltKD.RFQ3AA8(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + nUIvmoc7 + "\n Found:\n" + nUIvmocEszJ2B0a7);
        }

        @Override // androidx.room.QLaNltKD.AAnYcst
        public void onPostMigrate(pg42gf77.RFQ3AA8 rfq3aa8) {
        }
    }
}
