package net.one97.storefront.room;

import androidx.room.Qq2TyU2J;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import net.one97.storefront.modal.SFCacheItem;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class CacheItemDao_Impl implements CacheItemDao {
    private final Qq2TyU2J __db;
    private final androidx.room.JQAVH __insertAdapterOfSFCacheItem = new androidx.room.JQAVH() { // from class: net.one97.storefront.room.CacheItemDao_Impl.1
        @Override // androidx.room.JQAVH
        public String createQuery() {
            return "INSERT OR REPLACE INTO `cache_item_table` (`item`,`pageId`,`eventPriority`,`uniqueId`,`dueDate`,`expiryDate`,`value1`,`value2`,`value3`) VALUES (?,?,?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.JQAVH
        public void bind(subv8.LNd998w lNd998w, SFCacheItem sFCacheItem) {
            String strFromItemToString = Converters.fromItemToString(sFCacheItem.getItem());
            if (strFromItemToString == null) {
                lNd998w.eImdmIyv(1);
            } else {
                lNd998w.mdZSo(1, strFromItemToString);
            }
            if (sFCacheItem.getPageId() == null) {
                lNd998w.eImdmIyv(2);
            } else {
                lNd998w.mdZSo(2, sFCacheItem.getPageId());
            }
            lNd998w.sMxPLer(3, sFCacheItem.getEventPriority());
            if (sFCacheItem.getUniqueId() == null) {
                lNd998w.eImdmIyv(4);
            } else {
                lNd998w.mdZSo(4, sFCacheItem.getUniqueId());
            }
            Long lFromDate = Converters.fromDate(sFCacheItem.getDueDate());
            if (lFromDate == null) {
                lNd998w.eImdmIyv(5);
            } else {
                lNd998w.sMxPLer(5, lFromDate.longValue());
            }
            Long lFromDate2 = Converters.fromDate(sFCacheItem.getExpiryDate());
            if (lFromDate2 == null) {
                lNd998w.eImdmIyv(6);
            } else {
                lNd998w.sMxPLer(6, lFromDate2.longValue());
            }
            if (sFCacheItem.getValue1() == null) {
                lNd998w.eImdmIyv(7);
            } else {
                lNd998w.mdZSo(7, sFCacheItem.getValue1());
            }
            if (sFCacheItem.getValue2() == null) {
                lNd998w.eImdmIyv(8);
            } else {
                lNd998w.mdZSo(8, sFCacheItem.getValue2());
            }
            if (sFCacheItem.getValue3() == null) {
                lNd998w.eImdmIyv(9);
            } else {
                lNd998w.mdZSo(9, sFCacheItem.getValue3());
            }
        }
    };

    public CacheItemDao_Impl(Qq2TyU2J qq2TyU2J) {
        this.__db = qq2TyU2J;
    }

    public static /* synthetic */ Object aXYSYCVY(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("DELETE FROM cache_item_table");
        try {
            lNd998wIqeJCB.iQJlO();
            return null;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ List dUI84(String str, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM cache_item_table WHERE pageId = ? ORDER BY expiryDate DESC LIMIT 1");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TooltipItemAddressModel.TYPE_ITEM);
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, SFConstants.PAGE_ID);
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "eventPriority");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "uniqueId");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dueDate");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE);
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "value1");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "value2");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "value3");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = null;
                SFCacheItem sFCacheItem = new SFCacheItem(Converters.fromStringToItem(lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp)), lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2), (int) lNd998wIqeJCB.getLong(iZDWsfFRp3));
                sFCacheItem.setUniqueId(lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp4));
                sFCacheItem.setDueDate(Converters.toDate(lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp5))));
                sFCacheItem.setExpiryDate(Converters.toDate(lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp6))));
                sFCacheItem.setValue1(lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7));
                sFCacheItem.setValue2(lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8));
                if (!lNd998wIqeJCB.isNull(iZDWsfFRp9)) {
                    strXtQACAHT = lNd998wIqeJCB.xtQACAHT(iZDWsfFRp9);
                }
                sFCacheItem.setValue3(strXtQACAHT);
                arrayList.add(sFCacheItem);
            }
            lNd998wIqeJCB.close();
            return arrayList;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public static /* synthetic */ List eLbhX59K(long j10, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM cache_item_table WHERE expiryDate >= ?");
        try {
            lNd998wIqeJCB.sMxPLer(1, j10);
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TooltipItemAddressModel.TYPE_ITEM);
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, SFConstants.PAGE_ID);
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "eventPriority");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "uniqueId");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dueDate");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE);
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "value1");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "value2");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "value3");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = null;
                SFCacheItem sFCacheItem = new SFCacheItem(Converters.fromStringToItem(lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp)), lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2), (int) lNd998wIqeJCB.getLong(iZDWsfFRp3));
                sFCacheItem.setUniqueId(lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp4));
                sFCacheItem.setDueDate(Converters.toDate(lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp5))));
                sFCacheItem.setExpiryDate(Converters.toDate(lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp6))));
                sFCacheItem.setValue1(lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7));
                sFCacheItem.setValue2(lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8));
                if (!lNd998wIqeJCB.isNull(iZDWsfFRp9)) {
                    strXtQACAHT = lNd998wIqeJCB.xtQACAHT(iZDWsfFRp9);
                }
                sFCacheItem.setValue3(strXtQACAHT);
                arrayList.add(sFCacheItem);
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Integer eszJ2B0a(String str, List list, subv8.AAnYcst aAnYcst) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insertItem$0(SFCacheItem sFCacheItem, subv8.AAnYcst aAnYcst) {
        return Long.valueOf(this.__insertAdapterOfSFCacheItem.insertAndReturnId(aAnYcst, sFCacheItem));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$insertItems$1(List list, subv8.AAnYcst aAnYcst) {
        return this.__insertAdapterOfSFCacheItem.insertAndReturnIdsList(aAnYcst, list);
    }

    public static /* synthetic */ Object oZ7qYn(String str, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("DELETE FROM cache_item_table WHERE uniqueId = ?");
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

    public static /* synthetic */ SFCacheItem osx7Pl0E(String str, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM cache_item_table WHERE uniqueId = ?");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TooltipItemAddressModel.TYPE_ITEM);
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, SFConstants.PAGE_ID);
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "eventPriority");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "uniqueId");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dueDate");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE);
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "value1");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "value2");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "value3");
            SFCacheItem sFCacheItem = null;
            String strXtQACAHT = null;
            if (lNd998wIqeJCB.iQJlO()) {
                SFCacheItem sFCacheItem2 = new SFCacheItem(Converters.fromStringToItem(lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp)), lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2), (int) lNd998wIqeJCB.getLong(iZDWsfFRp3));
                sFCacheItem2.setUniqueId(lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp4));
                sFCacheItem2.setDueDate(Converters.toDate(lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp5))));
                sFCacheItem2.setExpiryDate(Converters.toDate(lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp6))));
                sFCacheItem2.setValue1(lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7));
                sFCacheItem2.setValue2(lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8));
                if (!lNd998wIqeJCB.isNull(iZDWsfFRp9)) {
                    strXtQACAHT = lNd998wIqeJCB.xtQACAHT(iZDWsfFRp9);
                }
                sFCacheItem2.setValue3(strXtQACAHT);
                sFCacheItem = sFCacheItem2;
            }
            lNd998wIqeJCB.close();
            return sFCacheItem;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public static /* synthetic */ List rjljd6i(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM cache_item_table WHERE pageId is null or pageId = '' ORDER BY expiryDate DESC LIMIT 1");
        try {
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TooltipItemAddressModel.TYPE_ITEM);
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, SFConstants.PAGE_ID);
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "eventPriority");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "uniqueId");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dueDate");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE);
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "value1");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "value2");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "value3");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = null;
                SFCacheItem sFCacheItem = new SFCacheItem(Converters.fromStringToItem(lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp)), lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2), (int) lNd998wIqeJCB.getLong(iZDWsfFRp3));
                sFCacheItem.setUniqueId(lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp4));
                sFCacheItem.setDueDate(Converters.toDate(lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp5))));
                sFCacheItem.setExpiryDate(Converters.toDate(lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp6))));
                sFCacheItem.setValue1(lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7));
                sFCacheItem.setValue2(lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8));
                if (!lNd998wIqeJCB.isNull(iZDWsfFRp9)) {
                    strXtQACAHT = lNd998wIqeJCB.xtQACAHT(iZDWsfFRp9);
                }
                sFCacheItem.setValue3(strXtQACAHT);
                arrayList.add(sFCacheItem);
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Object zDWsfFRp(long j10, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("DELETE FROM cache_item_table WHERE expiryDate < ?");
        try {
            lNd998wIqeJCB.sMxPLer(1, j10);
            lNd998wIqeJCB.iQJlO();
            return null;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    @Override // net.one97.storefront.room.CacheItemDao, net.one97.storefront.room.CacheItemCurdOperation
    public void deleteAllItem() {
        androidx.room.util.AAnYcst.zDWsfFRp(this.__db, false, true, new Function1() { // from class: net.one97.storefront.room.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CacheItemDao_Impl.aXYSYCVY((subv8.AAnYcst) obj);
            }
        });
    }

    @Override // net.one97.storefront.room.CacheItemDao, net.one97.storefront.room.CacheItemCurdOperation
    public int deleteByItemsByUniqueIds(final List<String> list) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("DELETE FROM cache_item_table WHERE uniqueId IN (");
        androidx.room.util.Gyx10a.eszJ2B0a(sb2, list.size());
        sb2.append(")");
        final String string = sb2.toString();
        return ((Integer) androidx.room.util.AAnYcst.zDWsfFRp(this.__db, false, true, new Function1() { // from class: net.one97.storefront.room.W7Cnq5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CacheItemDao_Impl.eszJ2B0a(string, list, (subv8.AAnYcst) obj);
            }
        })).intValue();
    }

    @Override // net.one97.storefront.room.CacheItemDao, net.one97.storefront.room.CacheItemCurdOperation
    public void deleteByUniqueId(final String str) {
        androidx.room.util.AAnYcst.zDWsfFRp(this.__db, false, true, new Function1() { // from class: net.one97.storefront.room.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CacheItemDao_Impl.oZ7qYn(str, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // net.one97.storefront.room.CacheItemDao, net.one97.storefront.room.CacheItemCurdOperation
    public void deleteExpiredItem(final long j10) {
        androidx.room.util.AAnYcst.zDWsfFRp(this.__db, false, true, new Function1() { // from class: net.one97.storefront.room.VVpVRy
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CacheItemDao_Impl.zDWsfFRp(j10, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // net.one97.storefront.room.CacheItemDao, net.one97.storefront.room.CacheItemCurdOperation
    public List<SFCacheItem> getAllCacheItem(final long j10) {
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.__db, true, false, new Function1() { // from class: net.one97.storefront.room.SFMiYa
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CacheItemDao_Impl.eLbhX59K(j10, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // net.one97.storefront.room.CacheItemDao, net.one97.storefront.room.CacheItemCurdOperation
    public SFCacheItem getCacheItemByUniqueId(final String str) {
        return (SFCacheItem) androidx.room.util.AAnYcst.zDWsfFRp(this.__db, true, false, new Function1() { // from class: net.one97.storefront.room.Bv3FS
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CacheItemDao_Impl.osx7Pl0E(str, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // net.one97.storefront.room.CacheItemDao, net.one97.storefront.room.CacheItemCurdOperation
    public List<SFCacheItem> getMaxExpireDate(final String str) {
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.__db, true, false, new Function1() { // from class: net.one97.storefront.room.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CacheItemDao_Impl.dUI84(str, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // net.one97.storefront.room.CacheItemDao, net.one97.storefront.room.CacheItemCurdOperation
    public List<SFCacheItem> getMaxExpireDateNull() {
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.__db, true, false, new Function1() { // from class: net.one97.storefront.room.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CacheItemDao_Impl.rjljd6i((subv8.AAnYcst) obj);
            }
        });
    }

    @Override // net.one97.storefront.room.CacheItemDao, net.one97.storefront.room.CacheItemCurdOperation
    public long insertItem(final SFCacheItem sFCacheItem) {
        sFCacheItem.getClass();
        return ((Long) androidx.room.util.AAnYcst.zDWsfFRp(this.__db, false, true, new Function1() { // from class: net.one97.storefront.room.Lx1jI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.lambda$insertItem$0(sFCacheItem, (subv8.AAnYcst) obj);
            }
        })).longValue();
    }

    @Override // net.one97.storefront.room.CacheItemDao, net.one97.storefront.room.CacheItemCurdOperation
    public List<Long> insertItems(final List<SFCacheItem> list) {
        list.getClass();
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.__db, false, true, new Function1() { // from class: net.one97.storefront.room.GU39Hcg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.lambda$insertItems$1(list, (subv8.AAnYcst) obj);
            }
        });
    }
}
