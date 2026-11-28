package com.paytm.android.chat.data.db.room.dao;

import com.paytm.android.chat.data.models.channels.membersdata.ChannelMemberState;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class I8loLBkM implements DuA2vx {
    public final androidx.room.JQAVH aXYSYCVY = new MY3jR();
    public final androidx.room.Qq2TyU2J eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[ChannelMemberState.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[ChannelMemberState.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[ChannelMemberState.INVITED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[ChannelMemberState.JOINED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[ChannelMemberState.LEFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends androidx.room.JQAVH {
        public MY3jR() {
        }

        @Override // androidx.room.JQAVH
        public String createQuery() {
            return "INSERT OR REPLACE INTO `TBL_MEMBERSHIP_STATE` (`channelUrl`,`sendBirdId`,`memberState`) VALUES (?,?,?)";
        }

        @Override // androidx.room.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void bind(subv8.LNd998w lNd998w, p552s2.LNd998w lNd998w2) {
            if (lNd998w2.eszJ2B0a() == null) {
                lNd998w.eImdmIyv(1);
            } else {
                lNd998w.mdZSo(1, lNd998w2.eszJ2B0a());
            }
            if (lNd998w2.eLbhX59K() == null) {
                lNd998w.eImdmIyv(2);
            } else {
                lNd998w.mdZSo(2, lNd998w2.eLbhX59K());
            }
            lNd998w.mdZSo(3, I8loLBkM.this.oZ7qYn(lNd998w2.aXYSYCVY()));
        }
    }

    public I8loLBkM(androidx.room.Qq2TyU2J qq2TyU2J) {
        this.eszJ2B0a = qq2TyU2J;
    }

    public static /* synthetic */ Unit eLbhX59K(I8loLBkM i8loLBkM, List list, subv8.AAnYcst aAnYcst) {
        i8loLBkM.aXYSYCVY.insert(aAnYcst, (Iterable<Object>) list);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ List ivfTYNl(I8loLBkM i8loLBkM, String str, subv8.AAnYcst aAnYcst) {
        i8loLBkM.getClass();
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * from TBL_MEMBERSHIP_STATE where channelUrl = ?");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "channelUrl");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sendBirdId");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "memberState");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = null;
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                if (!lNd998wIqeJCB.isNull(iZDWsfFRp2)) {
                    strXtQACAHT = lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                }
                arrayList.add(new p552s2.LNd998w(strXtQACAHT2, strXtQACAHT, i8loLBkM.rjljd6i(lNd998wIqeJCB.xtQACAHT(iZDWsfFRp3))));
            }
            lNd998wIqeJCB.close();
            return arrayList;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public static /* synthetic */ Unit osx7Pl0E(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("DELETE FROM TBL_MEMBERSHIP_STATE");
        try {
            lNd998wIqeJCB.iQJlO();
            return Unit.INSTANCE;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static List zPJpxWz() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.paytm.android.chat.data.db.room.dao.DuA2vx
    public Object aXYSYCVY(Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.ANdw3bYe
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return I8loLBkM.osx7Pl0E((subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // com.paytm.android.chat.data.db.room.dao.DuA2vx
    public Object eszJ2B0a(final List list, Continuation continuation) {
        list.getClass();
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.EzDLb
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return I8loLBkM.eLbhX59K(this.njNibPNp, list, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    public final String oZ7qYn(ChannelMemberState channelMemberState) {
        int i10 = AAnYcst.eszJ2B0a[channelMemberState.ordinal()];
        if (i10 == 1) {
            return "NONE";
        }
        if (i10 == 2) {
            return "INVITED";
        }
        if (i10 == 3) {
            return "JOINED";
        }
        if (i10 == 4) {
            return "LEFT";
        }
        throw new IllegalArgumentException("Can't convert enum to string, unknown enum value: " + channelMemberState);
    }

    public final ChannelMemberState rjljd6i(String str) {
        str.getClass();
        switch (str) {
            case "JOINED":
                return ChannelMemberState.JOINED;
            case "INVITED":
                return ChannelMemberState.INVITED;
            case "LEFT":
                return ChannelMemberState.LEFT;
            case "NONE":
                return ChannelMemberState.NONE;
            default:
                throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + str);
        }
    }

    @Override // com.paytm.android.chat.data.db.room.dao.DuA2vx
    public Object zDWsfFRp(final String str, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.ArqY6z
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return I8loLBkM.ivfTYNl(this.njNibPNp, str, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }
}
