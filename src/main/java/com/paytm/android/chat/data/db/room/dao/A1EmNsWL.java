package com.paytm.android.chat.data.db.room.dao;

import com.paytm.android.chat.data.models.UserRole;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class A1EmNsWL implements KeEzd6Yp {
    public final androidx.room.JQAVH aXYSYCVY = new MY3jR();
    public final androidx.room.Qq2TyU2J eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[UserRole.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[UserRole.ADMIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[UserRole.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[UserRole.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends androidx.room.JQAVH {
        public MY3jR() {
        }

        @Override // androidx.room.JQAVH
        public String createQuery() {
            return "INSERT OR REPLACE INTO `TBL_ROLE` (`channelUrl`,`sendBirdId`,`userRole`,`misc`) VALUES (?,?,?,?)";
        }

        @Override // androidx.room.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void bind(subv8.LNd998w lNd998w, p552s2.XbU7b xbU7b) {
            if (xbU7b.eszJ2B0a() == null) {
                lNd998w.eImdmIyv(1);
            } else {
                lNd998w.mdZSo(1, xbU7b.eszJ2B0a());
            }
            if (xbU7b.eLbhX59K() == null) {
                lNd998w.eImdmIyv(2);
            } else {
                lNd998w.mdZSo(2, xbU7b.eLbhX59K());
            }
            lNd998w.mdZSo(3, A1EmNsWL.this.zPJpxWz(xbU7b.zDWsfFRp()));
            if (xbU7b.aXYSYCVY() == null) {
                lNd998w.eImdmIyv(4);
            } else {
                lNd998w.mdZSo(4, xbU7b.aXYSYCVY());
            }
        }
    }

    public A1EmNsWL(androidx.room.Qq2TyU2J qq2TyU2J) {
        this.eszJ2B0a = qq2TyU2J;
    }

    public static /* synthetic */ Unit dUI84(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("DELETE FROM TBL_ROLE");
        try {
            lNd998wIqeJCB.iQJlO();
            return Unit.INSTANCE;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Unit ivfTYNl(String str, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("DELETE from TBL_ROLE where channelUrl = ?");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            lNd998wIqeJCB.iQJlO();
            Unit unit = Unit.INSTANCE;
            lNd998wIqeJCB.close();
            return unit;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public static /* synthetic */ List oZ7qYn(A1EmNsWL a1EmNsWL, String str, UserRole userRole, subv8.AAnYcst aAnYcst) {
        a1EmNsWL.getClass();
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * from TBL_ROLE where channelUrl = ? AND userRole = ?");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            lNd998wIqeJCB.mdZSo(2, a1EmNsWL.zPJpxWz(userRole));
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "channelUrl");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sendBirdId");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "userRole");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "misc");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = null;
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                UserRole userRoleQLLw0g = a1EmNsWL.qLLw0g(lNd998wIqeJCB.xtQACAHT(iZDWsfFRp3));
                if (!lNd998wIqeJCB.isNull(iZDWsfFRp4)) {
                    strXtQACAHT = lNd998wIqeJCB.xtQACAHT(iZDWsfFRp4);
                }
                arrayList.add(new p552s2.XbU7b(strXtQACAHT2, strXtQACAHT3, userRoleQLLw0g, strXtQACAHT));
            }
            lNd998wIqeJCB.close();
            return arrayList;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public static /* synthetic */ Unit osx7Pl0E(A1EmNsWL a1EmNsWL, List list, subv8.AAnYcst aAnYcst) {
        a1EmNsWL.aXYSYCVY.insert(aAnYcst, (Iterable<Object>) list);
        return Unit.INSTANCE;
    }

    public static List q1ORKN() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.paytm.android.chat.data.db.room.dao.KeEzd6Yp
    public Object aXYSYCVY(Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.JnxaAci
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return A1EmNsWL.dUI84((subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // com.paytm.android.chat.data.db.room.dao.KeEzd6Yp
    public Object eLbhX59K(final String str, final UserRole userRole, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.SvaBAkIt
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return A1EmNsWL.oZ7qYn(this.njNibPNp, str, userRole, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // com.paytm.android.chat.data.db.room.dao.KeEzd6Yp
    public Object eszJ2B0a(final String str, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.DfHk7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return A1EmNsWL.ivfTYNl(str, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    public final UserRole qLLw0g(String str) {
        str.getClass();
        switch (str) {
            case "NONE":
                return UserRole.NONE;
            case "ADMIN":
                return UserRole.ADMIN;
            case "UNKNOWN":
                return UserRole.UNKNOWN;
            default:
                throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + str);
        }
    }

    @Override // com.paytm.android.chat.data.db.room.dao.KeEzd6Yp
    public Object zDWsfFRp(final List list, Continuation continuation) {
        list.getClass();
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.O4Wup9pT
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return A1EmNsWL.osx7Pl0E(this.njNibPNp, list, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    public final String zPJpxWz(UserRole userRole) {
        int i10 = AAnYcst.eszJ2B0a[userRole.ordinal()];
        if (i10 == 1) {
            return "ADMIN";
        }
        if (i10 == 2) {
            return "NONE";
        }
        if (i10 == 3) {
            return "UNKNOWN";
        }
        throw new IllegalArgumentException("Can't convert enum to string, unknown enum value: " + userRole);
    }
}
