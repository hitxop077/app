package p284j8;

import androidx.room.UvR31Td;
import androidx.room.util.NUIvmoc;
import com.paytmbank.erroranalytics.data.datasource.dao.sqlite.PBHawkEyeAppDataBase_Impl;
import java.util.HashMap;
import java.util.HashSet;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;
import subv8.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst extends UvR31Td {
    public final /* synthetic */ PBHawkEyeAppDataBase_Impl eszJ2B0a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AAnYcst(PBHawkEyeAppDataBase_Impl pBHawkEyeAppDataBase_Impl) {
        super(1, "f4fd092ec7d8456e4c9fdf8c6173d546", "b94cc7f9a8b7d4f9f646c1e4d70e5f41");
        this.eszJ2B0a = pBHawkEyeAppDataBase_Impl;
    }

    @Override // androidx.room.UvR31Td
    public final void createAllTables(subv8.AAnYcst aAnYcst) {
        MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS `PBHawkEyeEvent` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `event_type` TEXT, `device_id` TEXT, `customer_id` TEXT, `event_data` TEXT, `filter_dimensions` INTEGER NOT NULL, `longitude` TEXT, `latitude` TEXT, `default_location` INTEGER NOT NULL, `priority` INTEGER NOT NULL, `date_time` INTEGER NOT NULL, `event_log_time` INTEGER NOT NULL, `network_type` TEXT)");
        MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        MY3jR.eszJ2B0a(aAnYcst, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'f4fd092ec7d8456e4c9fdf8c6173d546')");
    }

    @Override // androidx.room.UvR31Td
    public final void dropAllTables(subv8.AAnYcst aAnYcst) {
        MY3jR.eszJ2B0a(aAnYcst, "DROP TABLE IF EXISTS `PBHawkEyeEvent`");
    }

    @Override // androidx.room.UvR31Td
    public final void onOpen(subv8.AAnYcst aAnYcst) {
        this.eszJ2B0a.internalInitInvalidationTracker(aAnYcst);
    }

    @Override // androidx.room.UvR31Td
    public final void onPreMigrate(subv8.AAnYcst aAnYcst) {
        androidx.room.util.AAnYcst.aXYSYCVY(aAnYcst);
    }

    @Override // androidx.room.UvR31Td
    public final UvR31Td.MY3jR onValidateSchema(subv8.AAnYcst aAnYcst) {
        HashMap map = new HashMap(13);
        map.put("id", new NUIvmoc.MY3jR("id", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 1, null, 1));
        map.put(GAUtil.EVENT_TYPE, new NUIvmoc.MY3jR(GAUtil.EVENT_TYPE, SFConstants.TEXT_FORMAT, false, 0, null, 1));
        map.put("device_id", new NUIvmoc.MY3jR("device_id", SFConstants.TEXT_FORMAT, false, 0, null, 1));
        map.put(SFMiYa.CUSTOMER_ID_KEY, new NUIvmoc.MY3jR(SFMiYa.CUSTOMER_ID_KEY, SFConstants.TEXT_FORMAT, false, 0, null, 1));
        map.put("event_data", new NUIvmoc.MY3jR("event_data", SFConstants.TEXT_FORMAT, false, 0, null, 1));
        map.put("filter_dimensions", new NUIvmoc.MY3jR("filter_dimensions", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
        map.put("longitude", new NUIvmoc.MY3jR("longitude", SFConstants.TEXT_FORMAT, false, 0, null, 1));
        map.put("latitude", new NUIvmoc.MY3jR("latitude", SFConstants.TEXT_FORMAT, false, 0, null, 1));
        map.put("default_location", new NUIvmoc.MY3jR("default_location", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
        map.put("priority", new NUIvmoc.MY3jR("priority", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
        map.put("date_time", new NUIvmoc.MY3jR("date_time", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
        map.put("event_log_time", new NUIvmoc.MY3jR("event_log_time", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
        map.put("network_type", new NUIvmoc.MY3jR("network_type", SFConstants.TEXT_FORMAT, false, 0, null, 1));
        NUIvmoc nUIvmoc = new NUIvmoc("PBHawkEyeEvent", map, new HashSet(0), new HashSet(0));
        NUIvmoc nUIvmocAXYSYCVY = NUIvmoc.aXYSYCVY(aAnYcst, "PBHawkEyeEvent");
        if (nUIvmoc.equals(nUIvmocAXYSYCVY)) {
            return new UvR31Td.MY3jR(true, null);
        }
        return new UvR31Td.MY3jR(false, "PBHawkEyeEvent(com.paytmbank.erroranalytics.models.storemodels.PBHawkEyeEvent).\n Expected:\n" + nUIvmoc + "\n Found:\n" + nUIvmocAXYSYCVY);
    }

    @Override // androidx.room.UvR31Td
    public final void onCreate(subv8.AAnYcst aAnYcst) {
    }

    @Override // androidx.room.UvR31Td
    public final void onPostMigrate(subv8.AAnYcst aAnYcst) {
    }
}
