package net.one97.storefront.room;

import androidx.room.Qq2TyU2J;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;
import net.one97.storefront.client.SFVerticalCacheData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class SFVerticalCacheDataDao_Impl implements SFVerticalCacheDataDao {
    private final Qq2TyU2J __db;
    private final androidx.room.JQAVH __insertAdapterOfSFVerticalCacheData = new androidx.room.JQAVH() { // from class: net.one97.storefront.room.SFVerticalCacheDataDao_Impl.1
        @Override // androidx.room.JQAVH
        public String createQuery() {
            return "INSERT OR REPLACE INTO `sf_v_cache_table` (`dataKey`,`dataValue`,`isPersistent`) VALUES (?,?,?)";
        }

        @Override // androidx.room.JQAVH
        public void bind(subv8.LNd998w lNd998w, SFVerticalCacheData sFVerticalCacheData) {
            if (sFVerticalCacheData.getDataKey() == null) {
                lNd998w.eImdmIyv(1);
            } else {
                lNd998w.mdZSo(1, sFVerticalCacheData.getDataKey());
            }
            String strCacheDataTypeToString = Converters.cacheDataTypeToString(sFVerticalCacheData.getDataValue());
            if (strCacheDataTypeToString == null) {
                lNd998w.eImdmIyv(2);
            } else {
                lNd998w.mdZSo(2, strCacheDataTypeToString);
            }
            lNd998w.sMxPLer(3, sFVerticalCacheData.isPersistent() ? 1L : 0L);
        }
    };

    public SFVerticalCacheDataDao_Impl(Qq2TyU2J qq2TyU2J) {
        this.__db = qq2TyU2J;
    }

    public static /* synthetic */ Integer aXYSYCVY(String str, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("DELETE FROM sf_v_cache_table WHERE dataKey = ?");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            lNd998wIqeJCB.iQJlO();
            Integer numValueOf = Integer.valueOf(androidx.room.util.Bv3FS.aXYSYCVY(aAnYcst));
            lNd998wIqeJCB.close();
            return numValueOf;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public static /* synthetic */ Object eLbhX59K(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("DELETE FROM sf_v_cache_table");
        try {
            lNd998wIqeJCB.iQJlO();
            return null;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ List eszJ2B0a(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM sf_v_cache_table");
        try {
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dataKey");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dataValue");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isPersistent");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = null;
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                if (!lNd998wIqeJCB.isNull(iZDWsfFRp2)) {
                    strXtQACAHT = lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                }
                arrayList.add(new SFVerticalCacheData(strXtQACAHT2, Converters.stringToCacheDataType(strXtQACAHT), ((int) lNd998wIqeJCB.getLong(iZDWsfFRp3)) != 0));
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insertData$0(SFVerticalCacheData sFVerticalCacheData, subv8.AAnYcst aAnYcst) {
        return Long.valueOf(this.__insertAdapterOfSFVerticalCacheData.insertAndReturnId(aAnYcst, sFVerticalCacheData));
    }

    @Override // net.one97.storefront.room.SFVerticalCacheDataDao
    public void deleteAllItem() {
        androidx.room.util.AAnYcst.zDWsfFRp(this.__db, false, true, new Function1() { // from class: net.one97.storefront.room.ItX6BnZf
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SFVerticalCacheDataDao_Impl.eLbhX59K((subv8.AAnYcst) obj);
            }
        });
    }

    @Override // net.one97.storefront.room.SFVerticalCacheDataDao
    public int deleteItemForKey(final String str) {
        return ((Integer) androidx.room.util.AAnYcst.zDWsfFRp(this.__db, false, true, new Function1() { // from class: net.one97.storefront.room.PGzD6265
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SFVerticalCacheDataDao_Impl.aXYSYCVY(str, (subv8.AAnYcst) obj);
            }
        })).intValue();
    }

    @Override // net.one97.storefront.room.SFVerticalCacheDataDao
    public List<SFVerticalCacheData> getAllItems() {
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.__db, true, false, new Function1() { // from class: net.one97.storefront.room.IMpOqqn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SFVerticalCacheDataDao_Impl.eszJ2B0a((subv8.AAnYcst) obj);
            }
        });
    }

    @Override // net.one97.storefront.room.SFVerticalCacheDataDao
    public long insertData(final SFVerticalCacheData sFVerticalCacheData) {
        sFVerticalCacheData.getClass();
        return ((Long) androidx.room.util.AAnYcst.zDWsfFRp(this.__db, false, true, new Function1() { // from class: net.one97.storefront.room.AliKj1I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.lambda$insertData$0(sFVerticalCacheData, (subv8.AAnYcst) obj);
            }
        })).longValue();
    }
}
