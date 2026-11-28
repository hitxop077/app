package net.one97.storefront.room;

import androidx.room.Qq2TyU2J;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class CTItemDao_Impl implements CTItemDao {
    private final Qq2TyU2J __db;
    private final androidx.room.JQAVH __insertAdapterOfCTItem = new androidx.room.JQAVH() { // from class: net.one97.storefront.room.CTItemDao_Impl.1
        @Override // androidx.room.JQAVH
        public String createQuery() {
            return "INSERT OR REPLACE INTO `sf_ct_item_table` (`pageid`,`items`) VALUES (?,?)";
        }

        @Override // androidx.room.JQAVH
        public void bind(subv8.LNd998w lNd998w, CTItem cTItem) {
            lNd998w.sMxPLer(1, cTItem.getPageid());
            String strFromItemList = Converters.fromItemList(cTItem.getItems());
            if (strFromItemList == null) {
                lNd998w.eImdmIyv(2);
            } else {
                lNd998w.mdZSo(2, strFromItemList);
            }
        }
    };

    public CTItemDao_Impl(Qq2TyU2J qq2TyU2J) {
        this.__db = qq2TyU2J;
    }

    public static /* synthetic */ Object eLbhX59K(Long l10, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("DELETE FROM sf_ct_item_table WHERE pageId = ?");
        try {
            if (l10 == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.sMxPLer(1, l10.longValue());
            }
            lNd998wIqeJCB.iQJlO();
            lNd998wIqeJCB.close();
            return null;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public static /* synthetic */ Object eszJ2B0a(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("DELETE FROM sf_ct_item_table");
        try {
            lNd998wIqeJCB.iQJlO();
            return null;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$insertRecent$0(CTItem cTItem, subv8.AAnYcst aAnYcst) {
        this.__insertAdapterOfCTItem.insert(aAnYcst, cTItem);
        return null;
    }

    public static /* synthetic */ List zDWsfFRp(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM sf_ct_item_table");
        try {
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "pageid");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "items");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                arrayList.add(new CTItem(lNd998wIqeJCB.getLong(iZDWsfFRp), Converters.toItemList(lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2))));
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    @Override // net.one97.storefront.room.CTItemDao
    public void deleteAllItem() {
        androidx.room.util.AAnYcst.zDWsfFRp(this.__db, false, true, new Function1() { // from class: net.one97.storefront.room.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CTItemDao_Impl.eszJ2B0a((subv8.AAnYcst) obj);
            }
        });
    }

    @Override // net.one97.storefront.room.CTItemDao
    public void deleteItemForPageId(final Long l10) {
        androidx.room.util.AAnYcst.zDWsfFRp(this.__db, false, true, new Function1() { // from class: net.one97.storefront.room.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CTItemDao_Impl.eLbhX59K(l10, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // net.one97.storefront.room.CTItemDao
    public List<CTItem> getAllCTItems() {
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.__db, true, false, new Function1() { // from class: net.one97.storefront.room.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CTItemDao_Impl.zDWsfFRp((subv8.AAnYcst) obj);
            }
        });
    }

    @Override // net.one97.storefront.room.CTItemDao
    public void insertRecent(final CTItem cTItem) {
        cTItem.getClass();
        androidx.room.util.AAnYcst.zDWsfFRp(this.__db, false, true, new Function1() { // from class: net.one97.storefront.room.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.lambda$insertRecent$0(cTItem, (subv8.AAnYcst) obj);
            }
        });
    }
}
