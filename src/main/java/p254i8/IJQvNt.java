package p254i8;

import androidx.room.util.Gyx10a;
import androidx.room.util.VVpVRy;
import com.paytmbank.erroranalytics.data.datasource.dao.sqlite.PBHawkEyeAppDataBase_Impl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import net.one97.storefront.utils.GAUtil;
import p497q7.SFMiYa;
import subv8.AAnYcst;
import subv8.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class IJQvNt implements ZnYtB8l {
    public final DrXCNOo9 aXYSYCVY = new DrXCNOo9();
    public final PBHawkEyeAppDataBase_Impl eszJ2B0a;

    public IJQvNt(PBHawkEyeAppDataBase_Impl pBHawkEyeAppDataBase_Impl) {
        this.eszJ2B0a = pBHawkEyeAppDataBase_Impl;
    }

    public static /* synthetic */ Integer aXYSYCVY(AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT COUNT (*) FROM PBHawkEyeEvent ");
        try {
            return Integer.valueOf(lNd998wIqeJCB.iQJlO() ? (int) lNd998wIqeJCB.getLong(0) : 0);
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static List osx7Pl0E(int i10, AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM PBHawkEyeEvent Limit ?");
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            int iZDWsfFRp = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "id");
            int iZDWsfFRp2 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, GAUtil.EVENT_TYPE);
            int iZDWsfFRp3 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "device_id");
            int iZDWsfFRp4 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, SFMiYa.CUSTOMER_ID_KEY);
            int iZDWsfFRp5 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "event_data");
            int iZDWsfFRp6 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "filter_dimensions");
            int iZDWsfFRp7 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longitude");
            int iZDWsfFRp8 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "latitude");
            int iZDWsfFRp9 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "default_location");
            int iZDWsfFRp10 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "priority");
            int iZDWsfFRp11 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "date_time");
            int iZDWsfFRp12 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "event_log_time");
            int iZDWsfFRp13 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "network_type");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                VX4rr vX4rr = new VX4rr();
                int i11 = iZDWsfFRp13;
                ArrayList arrayList2 = arrayList;
                vX4rr.eszJ2B0a = lNd998wIqeJCB.getLong(iZDWsfFRp);
                String strXtQACAHT = null;
                vX4rr.aXYSYCVY = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                vX4rr.eLbhX59K = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp3);
                vX4rr.zDWsfFRp = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp4);
                vX4rr.ivfTYNl = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5);
                int i12 = iZDWsfFRp;
                int i13 = iZDWsfFRp2;
                vX4rr.osx7Pl0E = ((int) lNd998wIqeJCB.getLong(iZDWsfFRp6)) != 0;
                vX4rr.dUI84 = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                vX4rr.oZ7qYn = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                int i14 = iZDWsfFRp3;
                vX4rr.rjljd6i = ((int) lNd998wIqeJCB.getLong(iZDWsfFRp9)) != 0;
                vX4rr.zPJpxWz = (int) lNd998wIqeJCB.getLong(iZDWsfFRp10);
                vX4rr.qLLw0g = lNd998wIqeJCB.getLong(iZDWsfFRp11);
                vX4rr.q1ORKN = lNd998wIqeJCB.getLong(iZDWsfFRp12);
                if (!lNd998wIqeJCB.isNull(i11)) {
                    strXtQACAHT = lNd998wIqeJCB.xtQACAHT(i11);
                }
                vX4rr.uTIfLNK0 = strXtQACAHT;
                arrayList2.add(vX4rr);
                arrayList = arrayList2;
                iZDWsfFRp3 = i14;
                iZDWsfFRp = i12;
                iZDWsfFRp13 = i11;
                iZDWsfFRp2 = i13;
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Object zDWsfFRp(String str, List list, AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB(str);
        int i10 = 1;
        try {
            if (list == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    Long l10 = (Long) it2.next();
                    if (l10 == null) {
                        lNd998wIqeJCB.eImdmIyv(i10);
                    } else {
                        lNd998wIqeJCB.sMxPLer(i10, l10.longValue());
                    }
                    i10++;
                }
            }
            lNd998wIqeJCB.iQJlO();
            lNd998wIqeJCB.close();
            return null;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public static /* synthetic */ List zPJpxWz(int i10, AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT id FROM PBHawkEyeEvent ORDER BY event_log_time ASC Limit ?");
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                arrayList.add(lNd998wIqeJCB.isNull(0) ? null : Long.valueOf(lNd998wIqeJCB.getLong(0)));
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public final void dUI84(final VX4rr vX4rr) {
        androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, false, true, new Function1() { // from class: i8.Db8eU7XV
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.eLbhX59K(vX4rr, (AAnYcst) obj);
            }
        });
    }

    public final /* synthetic */ Object eLbhX59K(VX4rr vX4rr, AAnYcst aAnYcst) {
        this.aXYSYCVY.insert(aAnYcst, vX4rr);
        return null;
    }

    public final int eszJ2B0a() {
        return ((Integer) androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, true, false, new Function1() { // from class: i8.Q5YIo
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IJQvNt.aXYSYCVY((AAnYcst) obj);
            }
        })).intValue();
    }

    public final List ivfTYNl(final int i10) {
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, true, false, new Function1() { // from class: i8.TPlO3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IJQvNt.osx7Pl0E(i10, (AAnYcst) obj);
            }
        });
    }

    public final void oZ7qYn(final List list) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("DELETE FROM PBHawkEyeEvent where id IN (");
        Gyx10a.eszJ2B0a(sb2, list == null ? 1 : list.size());
        sb2.append(")");
        final String string = sb2.toString();
        androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, false, true, new Function1() { // from class: i8.B7egvu
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IJQvNt.zDWsfFRp(string, list, (AAnYcst) obj);
            }
        });
    }

    public final List rjljd6i(final int i10) {
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, true, false, new Function1() { // from class: i8.CuakH3s9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IJQvNt.zPJpxWz(i10, (AAnYcst) obj);
            }
        });
    }
}
