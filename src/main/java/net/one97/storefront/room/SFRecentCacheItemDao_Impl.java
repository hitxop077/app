package net.one97.storefront.room;

import androidx.room.Qq2TyU2J;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import net.one97.storefront.modal.SFCacheItem;
import net.one97.storefront.modal.SFRecentCacheItem;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class SFRecentCacheItemDao_Impl implements SFRecentCacheItemDao {
    private final Qq2TyU2J __db;
    private final androidx.room.JQAVH __insertAdapterOfSFRecentCacheItem = new androidx.room.JQAVH() { // from class: net.one97.storefront.room.SFRecentCacheItemDao_Impl.1
        @Override // androidx.room.JQAVH
        public String createQuery() {
            return "INSERT OR REPLACE INTO `sf_recent_cache_item_table` (`uniqueId`,`item`,`pageId`,`eventPriority`,`dueDate`,`expiryDate`,`value1`,`value2`,`value3`) VALUES (?,?,?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.JQAVH
        public void bind(subv8.LNd998w lNd998w, SFRecentCacheItem sFRecentCacheItem) {
            if (sFRecentCacheItem.getUniqueId() == null) {
                lNd998w.eImdmIyv(1);
            } else {
                lNd998w.mdZSo(1, sFRecentCacheItem.getUniqueId());
            }
            String strFromItemToString = Converters.fromItemToString(sFRecentCacheItem.getItem());
            if (strFromItemToString == null) {
                lNd998w.eImdmIyv(2);
            } else {
                lNd998w.mdZSo(2, strFromItemToString);
            }
            if (sFRecentCacheItem.getPageId() == null) {
                lNd998w.eImdmIyv(3);
            } else {
                lNd998w.mdZSo(3, sFRecentCacheItem.getPageId());
            }
            lNd998w.sMxPLer(4, sFRecentCacheItem.getEventPriority());
            Long lFromDate = Converters.fromDate(sFRecentCacheItem.getDueDate());
            if (lFromDate == null) {
                lNd998w.eImdmIyv(5);
            } else {
                lNd998w.sMxPLer(5, lFromDate.longValue());
            }
            Long lFromDate2 = Converters.fromDate(sFRecentCacheItem.getExpiryDate());
            if (lFromDate2 == null) {
                lNd998w.eImdmIyv(6);
            } else {
                lNd998w.sMxPLer(6, lFromDate2.longValue());
            }
            if (sFRecentCacheItem.getValue1() == null) {
                lNd998w.eImdmIyv(7);
            } else {
                lNd998w.mdZSo(7, sFRecentCacheItem.getValue1());
            }
            if (sFRecentCacheItem.getValue2() == null) {
                lNd998w.eImdmIyv(8);
            } else {
                lNd998w.mdZSo(8, sFRecentCacheItem.getValue2());
            }
            if (sFRecentCacheItem.getValue3() == null) {
                lNd998w.eImdmIyv(9);
            } else {
                lNd998w.mdZSo(9, sFRecentCacheItem.getValue3());
            }
        }
    };

    public SFRecentCacheItemDao_Impl(Qq2TyU2J qq2TyU2J) {
        this.__db = qq2TyU2J;
    }

    public static /* synthetic */ Object aXYSYCVY(long j10, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("DELETE FROM sf_recent_cache_item_table WHERE expiryDate < ?");
        try {
            lNd998wIqeJCB.sMxPLer(1, j10);
            lNd998wIqeJCB.iQJlO();
            return null;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Integer dUI84(String str, List list, subv8.AAnYcst aAnYcst) {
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
            return Integer.valueOf(androidx.room.util.Bv3FS.aXYSYCVY(aAnYcst));
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    public static /* synthetic */ List ivfTYNl(String str, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM sf_recent_cache_item_table WHERE pageId = ? ORDER BY expiryDate DESC LIMIT 1");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "uniqueId");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TooltipItemAddressModel.TYPE_ITEM);
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, SFConstants.PAGE_ID);
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "eventPriority");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dueDate");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE);
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "value1");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "value2");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "value3");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                arrayList.add(new SFRecentCacheItem(lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp), Converters.fromStringToItem(lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2)), lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp3), (int) lNd998wIqeJCB.getLong(iZDWsfFRp4), Converters.toDate(lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp5))), Converters.toDate(lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp6))), lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7), lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8), lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp9)));
            }
            lNd998wIqeJCB.close();
            return arrayList;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insertSFRecentCacheItem$0(SFRecentCacheItem sFRecentCacheItem, subv8.AAnYcst aAnYcst) {
        return Long.valueOf(this.__insertAdapterOfSFRecentCacheItem.insertAndReturnId(aAnYcst, sFRecentCacheItem));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$insertSFRecentCacheItems$1(List list, subv8.AAnYcst aAnYcst) {
        return this.__insertAdapterOfSFRecentCacheItem.insertAndReturnIdsList(aAnYcst, list);
    }

    public static /* synthetic */ List oZ7qYn(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM sf_recent_cache_item_table WHERE pageId is null or pageId = '' ORDER BY expiryDate DESC LIMIT 1");
        try {
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "uniqueId");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TooltipItemAddressModel.TYPE_ITEM);
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, SFConstants.PAGE_ID);
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "eventPriority");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dueDate");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE);
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "value1");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "value2");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "value3");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                arrayList.add(new SFRecentCacheItem(lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp), Converters.fromStringToItem(lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2)), lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp3), (int) lNd998wIqeJCB.getLong(iZDWsfFRp4), Converters.toDate(lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp5))), Converters.toDate(lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp6))), lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7), lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8), lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp9)));
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ SFRecentCacheItem osx7Pl0E(String str, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM sf_recent_cache_item_table WHERE uniqueId = ?");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "uniqueId");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TooltipItemAddressModel.TYPE_ITEM);
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, SFConstants.PAGE_ID);
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "eventPriority");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dueDate");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE);
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "value1");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "value2");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "value3");
            SFRecentCacheItem sFRecentCacheItem = null;
            if (lNd998wIqeJCB.iQJlO()) {
                sFRecentCacheItem = new SFRecentCacheItem(lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp), Converters.fromStringToItem(lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2)), lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp3), (int) lNd998wIqeJCB.getLong(iZDWsfFRp4), Converters.toDate(lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp5))), Converters.toDate(lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp6))), lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7), lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8), lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp9));
            }
            lNd998wIqeJCB.close();
            return sFRecentCacheItem;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public static /* synthetic */ List qLLw0g(long j10, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM sf_recent_cache_item_table WHERE expiryDate >= ?");
        try {
            lNd998wIqeJCB.sMxPLer(1, j10);
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "uniqueId");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TooltipItemAddressModel.TYPE_ITEM);
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, SFConstants.PAGE_ID);
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "eventPriority");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dueDate");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE);
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "value1");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "value2");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "value3");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                arrayList.add(new SFRecentCacheItem(lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp), Converters.fromStringToItem(lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2)), lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp3), (int) lNd998wIqeJCB.getLong(iZDWsfFRp4), Converters.toDate(lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp5))), Converters.toDate(lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp6))), lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7), lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8), lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp9)));
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Object rjljd6i(String str, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("DELETE FROM sf_recent_cache_item_table WHERE uniqueId = ?");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            lNd998wIqeJCB.iQJlO();
            lNd998wIqeJCB.close();
            return null;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public static /* synthetic */ Object zDWsfFRp(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("DELETE FROM sf_recent_cache_item_table");
        try {
            lNd998wIqeJCB.iQJlO();
            return null;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ List zPJpxWz(String str, long j10, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM sf_recent_cache_item_table WHERE pageId = ? AND expiryDate >= ? ORDER BY expiryDate DESC");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            lNd998wIqeJCB.sMxPLer(2, j10);
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "uniqueId");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TooltipItemAddressModel.TYPE_ITEM);
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, SFConstants.PAGE_ID);
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "eventPriority");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dueDate");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE);
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "value1");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "value2");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "value3");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                arrayList.add(new SFRecentCacheItem(lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp), Converters.fromStringToItem(lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2)), lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp3), (int) lNd998wIqeJCB.getLong(iZDWsfFRp4), Converters.toDate(lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp5))), Converters.toDate(lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp6))), lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7), lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8), lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp9)));
            }
            lNd998wIqeJCB.close();
            return arrayList;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    @Override // net.one97.storefront.room.SFRecentCacheItemDao, net.one97.storefront.room.CacheItemCurdOperation
    public void deleteAllItem() {
        androidx.room.util.AAnYcst.zDWsfFRp(this.__db, false, true, new Function1() { // from class: net.one97.storefront.room.LksRT6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SFRecentCacheItemDao_Impl.zDWsfFRp((subv8.AAnYcst) obj);
            }
        });
    }

    @Override // net.one97.storefront.room.SFRecentCacheItemDao, net.one97.storefront.room.CacheItemCurdOperation
    public int deleteByItemsByUniqueIds(final List<String> list) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("DELETE FROM sf_recent_cache_item_table WHERE uniqueId IN (");
        androidx.room.util.Gyx10a.eszJ2B0a(sb2, list.size());
        sb2.append(")");
        final String string = sb2.toString();
        return ((Integer) androidx.room.util.AAnYcst.zDWsfFRp(this.__db, false, true, new Function1() { // from class: net.one97.storefront.room.JmXmcSi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SFRecentCacheItemDao_Impl.dUI84(string, list, (subv8.AAnYcst) obj);
            }
        })).intValue();
    }

    @Override // net.one97.storefront.room.SFRecentCacheItemDao, net.one97.storefront.room.CacheItemCurdOperation
    public void deleteByUniqueId(final String str) {
        androidx.room.util.AAnYcst.zDWsfFRp(this.__db, false, true, new Function1() { // from class: net.one97.storefront.room.Jg4Z0Io9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SFRecentCacheItemDao_Impl.rjljd6i(str, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // net.one97.storefront.room.SFRecentCacheItemDao, net.one97.storefront.room.CacheItemCurdOperation
    public void deleteExpiredItem(final long j10) {
        androidx.room.util.AAnYcst.zDWsfFRp(this.__db, false, true, new Function1() { // from class: net.one97.storefront.room.RkdvoZ
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SFRecentCacheItemDao_Impl.aXYSYCVY(j10, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // net.one97.storefront.room.SFRecentCacheItemDao, net.one97.storefront.room.CacheItemCurdOperation
    public List<SFCacheItem> getAllCacheItem(long j10) {
        return SFRecentCacheItemDao.DefaultImpls.getAllCacheItem(this, j10);
    }

    @Override // net.one97.storefront.room.SFRecentCacheItemDao
    public List<SFCacheItem> getAllCacheItemByPageId(String str, long j10) {
        return SFRecentCacheItemDao.DefaultImpls.getAllCacheItemByPageId(this, str, j10);
    }

    @Override // net.one97.storefront.room.SFRecentCacheItemDao
    public List<SFRecentCacheItem> getAllSFRecentCacheItems(final long j10) {
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.__db, true, false, new Function1() { // from class: net.one97.storefront.room.O5Z56VT6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SFRecentCacheItemDao_Impl.qLLw0g(j10, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // net.one97.storefront.room.SFRecentCacheItemDao
    public List<SFRecentCacheItem> getAllSFRecentCacheItemsByPageId(final String str, final long j10) {
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.__db, true, false, new Function1() { // from class: net.one97.storefront.room.H8UuVVi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SFRecentCacheItemDao_Impl.zPJpxWz(str, j10, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // net.one97.storefront.room.SFRecentCacheItemDao, net.one97.storefront.room.CacheItemCurdOperation
    public SFCacheItem getCacheItemByUniqueId(String str) {
        return SFRecentCacheItemDao.DefaultImpls.getCacheItemByUniqueId(this, str);
    }

    @Override // net.one97.storefront.room.SFRecentCacheItemDao, net.one97.storefront.room.CacheItemCurdOperation
    public List<SFCacheItem> getMaxExpireDate(String str) {
        return SFRecentCacheItemDao.DefaultImpls.getMaxExpireDate(this, str);
    }

    @Override // net.one97.storefront.room.SFRecentCacheItemDao
    public List<SFRecentCacheItem> getMaxExpireDateItems(final String str) {
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.__db, true, false, new Function1() { // from class: net.one97.storefront.room.XR9Xco
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SFRecentCacheItemDao_Impl.ivfTYNl(str, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // net.one97.storefront.room.SFRecentCacheItemDao, net.one97.storefront.room.CacheItemCurdOperation
    public List<SFCacheItem> getMaxExpireDateNull() {
        return SFRecentCacheItemDao.DefaultImpls.getMaxExpireDateNull(this);
    }

    @Override // net.one97.storefront.room.SFRecentCacheItemDao
    public List<SFRecentCacheItem> getMaxExpireDateNullItems() {
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.__db, true, false, new Function1() { // from class: net.one97.storefront.room.AXWzg4r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SFRecentCacheItemDao_Impl.oZ7qYn((subv8.AAnYcst) obj);
            }
        });
    }

    @Override // net.one97.storefront.room.SFRecentCacheItemDao
    public SFRecentCacheItem getSFRecentCacheItemByUniqueId(final String str) {
        return (SFRecentCacheItem) androidx.room.util.AAnYcst.zDWsfFRp(this.__db, true, false, new Function1() { // from class: net.one97.storefront.room.VI3TfJlk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SFRecentCacheItemDao_Impl.osx7Pl0E(str, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // net.one97.storefront.room.SFRecentCacheItemDao, net.one97.storefront.room.CacheItemCurdOperation
    public long insertItem(SFCacheItem sFCacheItem) {
        return SFRecentCacheItemDao.DefaultImpls.insertItem(this, sFCacheItem);
    }

    @Override // net.one97.storefront.room.SFRecentCacheItemDao, net.one97.storefront.room.CacheItemCurdOperation
    public List<Long> insertItems(List<SFCacheItem> list) {
        return SFRecentCacheItemDao.DefaultImpls.insertItems(this, list);
    }

    @Override // net.one97.storefront.room.SFRecentCacheItemDao
    public long insertSFRecentCacheItem(final SFRecentCacheItem sFRecentCacheItem) {
        sFRecentCacheItem.getClass();
        return ((Long) androidx.room.util.AAnYcst.zDWsfFRp(this.__db, false, true, new Function1() { // from class: net.one97.storefront.room.Gyx10a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.lambda$insertSFRecentCacheItem$0(sFRecentCacheItem, (subv8.AAnYcst) obj);
            }
        })).longValue();
    }

    @Override // net.one97.storefront.room.SFRecentCacheItemDao
    public List<Long> insertSFRecentCacheItems(final List<SFRecentCacheItem> list) {
        list.getClass();
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.__db, false, true, new Function1() { // from class: net.one97.storefront.room.NUIvmoc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.lambda$insertSFRecentCacheItems$1(list, (subv8.AAnYcst) obj);
            }
        });
    }
}
