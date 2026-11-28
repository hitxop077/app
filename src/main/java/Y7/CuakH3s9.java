package Y7;

import com.paytmbank.commontools.appmanager.api.local.db.BankAppManagerDatabase_Impl;
import com.paytmbank.commontools.appmanager.model.KeyValueModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class CuakH3s9 implements ZnYtB8l {
    public final BankAppManagerDatabase_Impl eszJ2B0a;

    public CuakH3s9(BankAppManagerDatabase_Impl bankAppManagerDatabase_Impl) {
        this.eszJ2B0a = bankAppManagerDatabase_Impl;
        new Db8eU7XV();
    }

    public static /* synthetic */ KeyValueModel aXYSYCVY(String str, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM bankAppManagerTable WHERE key == ?");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "key");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "value");
            KeyValueModel keyValueModel = null;
            String strXtQACAHT = null;
            if (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                if (!lNd998wIqeJCB.isNull(iZDWsfFRp2)) {
                    strXtQACAHT = lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                }
                keyValueModel = new KeyValueModel(strXtQACAHT2, strXtQACAHT);
            }
            lNd998wIqeJCB.close();
            return keyValueModel;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public static /* synthetic */ List zDWsfFRp(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM bankAppManagerTable");
        try {
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "key");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "value");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = null;
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                if (!lNd998wIqeJCB.isNull(iZDWsfFRp2)) {
                    strXtQACAHT = lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                }
                arrayList.add(new KeyValueModel(strXtQACAHT2, strXtQACAHT));
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public final Object eLbhX59K(ZKBAd zKBAd) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: Y7.Q5YIo
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CuakH3s9.zDWsfFRp((subv8.AAnYcst) obj);
            }
        }, zKBAd);
    }

    public final KeyValueModel eszJ2B0a(final String str) {
        return (KeyValueModel) androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, true, false, new Function1() { // from class: Y7.TPlO3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CuakH3s9.aXYSYCVY(str, (subv8.AAnYcst) obj);
            }
        });
    }
}
