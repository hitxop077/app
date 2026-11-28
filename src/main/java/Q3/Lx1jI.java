package Q3;

import androidx.room.CWlPQz9u;
import androidx.room.FsJiNjAN;
import androidx.room.Qq2TyU2J;
import androidx.room.util.VVpVRy;
import com.paytm.contactsSdk.constant.ContactsConstant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import net.one97.paytm.homepage.fragment.CP.aOrlEQzSQza;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class Lx1jI extends Q3.MY3jR {
    public final androidx.room.JQAVH aXYSYCVY = new MY3jR();
    public final Qq2TyU2J eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public class MY3jR extends androidx.room.JQAVH {
        public MY3jR() {
        }

        @Override // androidx.room.JQAVH
        public String createQuery() {
            return "INSERT OR REPLACE INTO `TBL_REMINDERS` (`identifier`,`recPayId`,`recurrenceDay`,`recurrenceType`,`amount`,`payeeName`,`payeeUserId`,`payeeMobileNo`,`payeeVpa`,`payeeAccountRefId`,`payeeMid`,`txnType`,`ctas`,`tags`,`lastTxnAmount`,`lastTxnTimeMillis`,`markPaidAtMillis`,`payeeLogoUrl`,`status`,`reminderType`,`score`,`sourceType`,`expiryTimeMillis`,`type`,`contactUri`,`contactUrl`,`createdOn`,`updatedOn`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void bind(subv8.LNd998w lNd998w, p584t4.MY3jR mY3jR) {
            if (mY3jR.rjljd6i() == null) {
                lNd998w.eImdmIyv(1);
            } else {
                lNd998w.mdZSo(1, mY3jR.rjljd6i());
            }
            if (mY3jR.n84TFkA9() == null) {
                lNd998w.eImdmIyv(2);
            } else {
                lNd998w.mdZSo(2, mY3jR.n84TFkA9());
            }
            if (mY3jR.bsO5Vo() == null) {
                lNd998w.eImdmIyv(3);
            } else {
                lNd998w.sMxPLer(3, mY3jR.bsO5Vo().intValue());
            }
            if (mY3jR.sMxPLer() == null) {
                lNd998w.eImdmIyv(4);
            } else {
                lNd998w.sMxPLer(4, mY3jR.sMxPLer().intValue());
            }
            if (mY3jR.eLbhX59K() == null) {
                lNd998w.eImdmIyv(5);
            } else {
                lNd998w.fk0tr(5, mY3jR.eLbhX59K().doubleValue());
            }
            if (mY3jR.jAM6dcNA() == null) {
                lNd998w.eImdmIyv(6);
            } else {
                lNd998w.mdZSo(6, mY3jR.jAM6dcNA());
            }
            if (mY3jR.rtsRj() == null) {
                lNd998w.eImdmIyv(7);
            } else {
                lNd998w.mdZSo(7, mY3jR.rtsRj());
            }
            if (mY3jR.rJCQt16() == null) {
                lNd998w.eImdmIyv(8);
            } else {
                lNd998w.mdZSo(8, mY3jR.rJCQt16());
            }
            if (mY3jR.oyaOvpOs() == null) {
                lNd998w.eImdmIyv(9);
            } else {
                lNd998w.mdZSo(9, mY3jR.oyaOvpOs());
            }
            if (mY3jR.uYRSwDm() == null) {
                lNd998w.eImdmIyv(10);
            } else {
                lNd998w.mdZSo(10, mY3jR.uYRSwDm());
            }
            if (mY3jR.mTWLV() == null) {
                lNd998w.eImdmIyv(11);
            } else {
                lNd998w.mdZSo(11, mY3jR.mTWLV());
            }
            if (mY3jR.wtGiK9b() == null) {
                lNd998w.eImdmIyv(12);
            } else {
                lNd998w.mdZSo(12, mY3jR.wtGiK9b());
            }
            if (mY3jR.dUI84() == null) {
                lNd998w.eImdmIyv(13);
            } else {
                lNd998w.mdZSo(13, mY3jR.dUI84());
            }
            if (mY3jR.nyeBEo() == null) {
                lNd998w.eImdmIyv(14);
            } else {
                lNd998w.mdZSo(14, mY3jR.nyeBEo());
            }
            if (mY3jR.qLLw0g() == null) {
                lNd998w.eImdmIyv(15);
            } else {
                lNd998w.fk0tr(15, mY3jR.qLLw0g().doubleValue());
            }
            if (mY3jR.q1ORKN() == null) {
                lNd998w.eImdmIyv(16);
            } else {
                lNd998w.sMxPLer(16, mY3jR.q1ORKN().longValue());
            }
            if (mY3jR.uTIfLNK0() == null) {
                lNd998w.eImdmIyv(17);
            } else {
                lNd998w.sMxPLer(17, mY3jR.uTIfLNK0().longValue());
            }
            if (mY3jR.yxejkub() == null) {
                lNd998w.eImdmIyv(18);
            } else {
                lNd998w.mdZSo(18, mY3jR.yxejkub());
            }
            if (mY3jR.eTQUrp() == null) {
                lNd998w.eImdmIyv(19);
            } else {
                lNd998w.sMxPLer(19, mY3jR.eTQUrp().intValue());
            }
            if (mY3jR.c1pvtY() == null) {
                lNd998w.eImdmIyv(20);
            } else {
                lNd998w.sMxPLer(20, mY3jR.c1pvtY().intValue());
            }
            if (mY3jR.eImdmIyv() == null) {
                lNd998w.eImdmIyv(21);
            } else {
                lNd998w.sMxPLer(21, mY3jR.eImdmIyv().intValue());
            }
            if (mY3jR.mK94T() == null) {
                lNd998w.eImdmIyv(22);
            } else {
                lNd998w.sMxPLer(22, mY3jR.mK94T().intValue());
            }
            if (mY3jR.oZ7qYn() == null) {
                lNd998w.eImdmIyv(23);
            } else {
                lNd998w.sMxPLer(23, mY3jR.oZ7qYn().longValue());
            }
            lNd998w.sMxPLer(24, mY3jR.jdF33N());
            if (mY3jR.zDWsfFRp() == null) {
                lNd998w.eImdmIyv(25);
            } else {
                lNd998w.mdZSo(25, mY3jR.zDWsfFRp());
            }
            if (mY3jR.ivfTYNl() == null) {
                lNd998w.eImdmIyv(26);
            } else {
                lNd998w.mdZSo(26, mY3jR.ivfTYNl());
            }
            if (mY3jR.osx7Pl0E() == null) {
                lNd998w.eImdmIyv(27);
            } else {
                lNd998w.sMxPLer(27, mY3jR.osx7Pl0E().longValue());
            }
            if (mY3jR.gA0EO() == null) {
                lNd998w.eImdmIyv(28);
            } else {
                lNd998w.sMxPLer(28, mY3jR.gA0EO().longValue());
            }
        }
    }

    public Lx1jI(Qq2TyU2J qq2TyU2J) {
        this.eszJ2B0a = qq2TyU2J;
    }

    public static List bsO5Vo() {
        return Collections.EMPTY_LIST;
    }

    public static /* synthetic */ List jAM6dcNA(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM TBL_REMINDERS WHERE reminderType = 2");
        try {
            int iZDWsfFRp = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "identifier");
            int iZDWsfFRp2 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "recPayId");
            int iZDWsfFRp3 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "recurrenceDay");
            int iZDWsfFRp4 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "recurrenceType");
            int iZDWsfFRp5 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "amount");
            int iZDWsfFRp6 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "payeeName");
            int iZDWsfFRp7 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "payeeUserId");
            int iZDWsfFRp8 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "payeeMobileNo");
            int iZDWsfFRp9 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, SDKConstants.PAYEE_VPA);
            int iZDWsfFRp10 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "payeeAccountRefId");
            int iZDWsfFRp11 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "payeeMid");
            int iZDWsfFRp12 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnType");
            int iZDWsfFRp13 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "ctas");
            int iZDWsfFRp14 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "tags");
            int iZDWsfFRp15 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "lastTxnAmount");
            int iZDWsfFRp16 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "lastTxnTimeMillis");
            int iZDWsfFRp17 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "markPaidAtMillis");
            int iZDWsfFRp18 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "payeeLogoUrl");
            int iZDWsfFRp19 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "status");
            int iZDWsfFRp20 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "reminderType");
            int iZDWsfFRp21 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, ContactsConstant.SCORE);
            int iZDWsfFRp22 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sourceType");
            int iZDWsfFRp23 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "expiryTimeMillis");
            int iZDWsfFRp24 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "type");
            int iZDWsfFRp25 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "contactUri");
            int iZDWsfFRp26 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "contactUrl");
            int iZDWsfFRp27 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "createdOn");
            int iZDWsfFRp28 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "updatedOn");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp3));
                Integer numValueOf2 = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp4));
                Double dValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(iZDWsfFRp5));
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp9);
                String strXtQACAHT7 = lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10);
                String strXtQACAHT8 = lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11);
                String strXtQACAHT9 = lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp12);
                String strXtQACAHT10 = lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp13);
                iZDWsfFRp14 = iZDWsfFRp14;
                String strXtQACAHT11 = lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp14);
                int i10 = iZDWsfFRp15;
                Double dValueOf2 = lNd998wIqeJCB.isNull(i10) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(i10));
                int i11 = iZDWsfFRp;
                int i12 = iZDWsfFRp16;
                Long lValueOf = lNd998wIqeJCB.isNull(i12) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i12));
                iZDWsfFRp16 = i12;
                int i13 = iZDWsfFRp17;
                Long lValueOf2 = lNd998wIqeJCB.isNull(i13) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i13));
                iZDWsfFRp17 = i13;
                int i14 = iZDWsfFRp18;
                String strXtQACAHT12 = lNd998wIqeJCB.isNull(i14) ? null : lNd998wIqeJCB.xtQACAHT(i14);
                iZDWsfFRp18 = i14;
                int i15 = iZDWsfFRp19;
                Integer numValueOf3 = lNd998wIqeJCB.isNull(i15) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i15));
                int i16 = iZDWsfFRp20;
                Integer numValueOf4 = lNd998wIqeJCB.isNull(i16) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i16));
                int i17 = iZDWsfFRp21;
                Integer numValueOf5 = lNd998wIqeJCB.isNull(i17) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i17));
                int i18 = iZDWsfFRp22;
                Integer numValueOf6 = lNd998wIqeJCB.isNull(i18) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i18));
                int i19 = iZDWsfFRp23;
                Long lValueOf3 = lNd998wIqeJCB.isNull(i19) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i19));
                int i20 = iZDWsfFRp24;
                int i21 = (int) lNd998wIqeJCB.getLong(i20);
                int i22 = iZDWsfFRp25;
                String strXtQACAHT13 = lNd998wIqeJCB.isNull(i22) ? null : lNd998wIqeJCB.xtQACAHT(i22);
                int i23 = iZDWsfFRp26;
                String strXtQACAHT14 = lNd998wIqeJCB.isNull(i23) ? null : lNd998wIqeJCB.xtQACAHT(i23);
                iZDWsfFRp26 = i23;
                int i24 = iZDWsfFRp27;
                Long lValueOf4 = lNd998wIqeJCB.isNull(i24) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i24));
                iZDWsfFRp27 = i24;
                int i25 = iZDWsfFRp28;
                Long lValueOf5 = lNd998wIqeJCB.isNull(i25) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i25));
                iZDWsfFRp28 = i25;
                ArrayList arrayList2 = arrayList;
                arrayList2.add(new p584t4.MY3jR(strXtQACAHT, strXtQACAHT2, numValueOf, numValueOf2, dValueOf, strXtQACAHT3, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, strXtQACAHT7, strXtQACAHT8, strXtQACAHT9, strXtQACAHT10, strXtQACAHT11, dValueOf2, lValueOf, lValueOf2, strXtQACAHT12, numValueOf3, numValueOf4, numValueOf5, numValueOf6, lValueOf3, i21, strXtQACAHT13, strXtQACAHT14, lValueOf4, lValueOf5));
                iZDWsfFRp = i11;
                iZDWsfFRp15 = i10;
                arrayList = arrayList2;
                iZDWsfFRp23 = i19;
                iZDWsfFRp2 = iZDWsfFRp2;
                iZDWsfFRp19 = i15;
                iZDWsfFRp25 = i22;
                iZDWsfFRp5 = iZDWsfFRp5;
                iZDWsfFRp21 = i17;
                iZDWsfFRp22 = i18;
                iZDWsfFRp4 = iZDWsfFRp4;
                iZDWsfFRp20 = i16;
                iZDWsfFRp24 = i20;
                iZDWsfFRp3 = iZDWsfFRp3;
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Unit mTWLV(long j10, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("DELETE FROM TBL_REMINDERS WHERE expiryTimeMillis IS NOT NULL AND expiryTimeMillis < ?");
        try {
            lNd998wIqeJCB.sMxPLer(1, j10);
            lNd998wIqeJCB.iQJlO();
            return Unit.INSTANCE;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ List oyaOvpOs(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM TBL_REMINDERS");
        try {
            int iZDWsfFRp = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "identifier");
            int iZDWsfFRp2 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "recPayId");
            int iZDWsfFRp3 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "recurrenceDay");
            int iZDWsfFRp4 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "recurrenceType");
            int iZDWsfFRp5 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "amount");
            int iZDWsfFRp6 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "payeeName");
            int iZDWsfFRp7 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "payeeUserId");
            int iZDWsfFRp8 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "payeeMobileNo");
            int iZDWsfFRp9 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, SDKConstants.PAYEE_VPA);
            int iZDWsfFRp10 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "payeeAccountRefId");
            int iZDWsfFRp11 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "payeeMid");
            int iZDWsfFRp12 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnType");
            int iZDWsfFRp13 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "ctas");
            int iZDWsfFRp14 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "tags");
            int iZDWsfFRp15 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "lastTxnAmount");
            int iZDWsfFRp16 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "lastTxnTimeMillis");
            int iZDWsfFRp17 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "markPaidAtMillis");
            int iZDWsfFRp18 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "payeeLogoUrl");
            int iZDWsfFRp19 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "status");
            int iZDWsfFRp20 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "reminderType");
            int iZDWsfFRp21 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, ContactsConstant.SCORE);
            int iZDWsfFRp22 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sourceType");
            int iZDWsfFRp23 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "expiryTimeMillis");
            int iZDWsfFRp24 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "type");
            int iZDWsfFRp25 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "contactUri");
            int iZDWsfFRp26 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "contactUrl");
            int iZDWsfFRp27 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "createdOn");
            int iZDWsfFRp28 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "updatedOn");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp3));
                Integer numValueOf2 = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp4));
                Double dValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(iZDWsfFRp5));
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp9);
                String strXtQACAHT7 = lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10);
                String strXtQACAHT8 = lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11);
                String strXtQACAHT9 = lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp12);
                String strXtQACAHT10 = lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp13);
                iZDWsfFRp14 = iZDWsfFRp14;
                String strXtQACAHT11 = lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp14);
                int i10 = iZDWsfFRp15;
                Double dValueOf2 = lNd998wIqeJCB.isNull(i10) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(i10));
                int i11 = iZDWsfFRp;
                int i12 = iZDWsfFRp16;
                Long lValueOf = lNd998wIqeJCB.isNull(i12) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i12));
                iZDWsfFRp16 = i12;
                int i13 = iZDWsfFRp17;
                Long lValueOf2 = lNd998wIqeJCB.isNull(i13) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i13));
                iZDWsfFRp17 = i13;
                int i14 = iZDWsfFRp18;
                String strXtQACAHT12 = lNd998wIqeJCB.isNull(i14) ? null : lNd998wIqeJCB.xtQACAHT(i14);
                iZDWsfFRp18 = i14;
                int i15 = iZDWsfFRp19;
                Integer numValueOf3 = lNd998wIqeJCB.isNull(i15) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i15));
                int i16 = iZDWsfFRp20;
                Integer numValueOf4 = lNd998wIqeJCB.isNull(i16) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i16));
                int i17 = iZDWsfFRp21;
                Integer numValueOf5 = lNd998wIqeJCB.isNull(i17) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i17));
                int i18 = iZDWsfFRp22;
                Integer numValueOf6 = lNd998wIqeJCB.isNull(i18) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i18));
                int i19 = iZDWsfFRp23;
                Long lValueOf3 = lNd998wIqeJCB.isNull(i19) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i19));
                int i20 = iZDWsfFRp24;
                int i21 = (int) lNd998wIqeJCB.getLong(i20);
                int i22 = iZDWsfFRp25;
                String strXtQACAHT13 = lNd998wIqeJCB.isNull(i22) ? null : lNd998wIqeJCB.xtQACAHT(i22);
                int i23 = iZDWsfFRp26;
                String strXtQACAHT14 = lNd998wIqeJCB.isNull(i23) ? null : lNd998wIqeJCB.xtQACAHT(i23);
                iZDWsfFRp26 = i23;
                int i24 = iZDWsfFRp27;
                Long lValueOf4 = lNd998wIqeJCB.isNull(i24) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i24));
                iZDWsfFRp27 = i24;
                int i25 = iZDWsfFRp28;
                Long lValueOf5 = lNd998wIqeJCB.isNull(i25) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i25));
                iZDWsfFRp28 = i25;
                ArrayList arrayList2 = arrayList;
                arrayList2.add(new p584t4.MY3jR(strXtQACAHT, strXtQACAHT2, numValueOf, numValueOf2, dValueOf, strXtQACAHT3, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, strXtQACAHT7, strXtQACAHT8, strXtQACAHT9, strXtQACAHT10, strXtQACAHT11, dValueOf2, lValueOf, lValueOf2, strXtQACAHT12, numValueOf3, numValueOf4, numValueOf5, numValueOf6, lValueOf3, i21, strXtQACAHT13, strXtQACAHT14, lValueOf4, lValueOf5));
                iZDWsfFRp = i11;
                iZDWsfFRp15 = i10;
                arrayList = arrayList2;
                iZDWsfFRp23 = i19;
                iZDWsfFRp2 = iZDWsfFRp2;
                iZDWsfFRp19 = i15;
                iZDWsfFRp25 = i22;
                iZDWsfFRp5 = iZDWsfFRp5;
                iZDWsfFRp21 = i17;
                iZDWsfFRp22 = i18;
                iZDWsfFRp4 = iZDWsfFRp4;
                iZDWsfFRp20 = i16;
                iZDWsfFRp24 = i20;
                iZDWsfFRp3 = iZDWsfFRp3;
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Unit q1ORKN(String str, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("DELETE FROM TBL_REMINDERS WHERE recPayId = ?");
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

    public static /* synthetic */ Unit rJCQt16(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("DELETE FROM TBL_REMINDERS WHERE type = 2");
        try {
            lNd998wIqeJCB.iQJlO();
            return Unit.INSTANCE;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ List uYRSwDm(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM TBL_REMINDERS WHERE reminderType = 1");
        try {
            int iZDWsfFRp = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "identifier");
            int iZDWsfFRp2 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "recPayId");
            int iZDWsfFRp3 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "recurrenceDay");
            int iZDWsfFRp4 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "recurrenceType");
            int iZDWsfFRp5 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "amount");
            int iZDWsfFRp6 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "payeeName");
            int iZDWsfFRp7 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "payeeUserId");
            int iZDWsfFRp8 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "payeeMobileNo");
            int iZDWsfFRp9 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, SDKConstants.PAYEE_VPA);
            int iZDWsfFRp10 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "payeeAccountRefId");
            int iZDWsfFRp11 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "payeeMid");
            int iZDWsfFRp12 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnType");
            int iZDWsfFRp13 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "ctas");
            int iZDWsfFRp14 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "tags");
            int iZDWsfFRp15 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "lastTxnAmount");
            int iZDWsfFRp16 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "lastTxnTimeMillis");
            int iZDWsfFRp17 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "markPaidAtMillis");
            int iZDWsfFRp18 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "payeeLogoUrl");
            int iZDWsfFRp19 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "status");
            int iZDWsfFRp20 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "reminderType");
            int iZDWsfFRp21 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, ContactsConstant.SCORE);
            int iZDWsfFRp22 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sourceType");
            int iZDWsfFRp23 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "expiryTimeMillis");
            int iZDWsfFRp24 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "type");
            int iZDWsfFRp25 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "contactUri");
            int iZDWsfFRp26 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "contactUrl");
            int iZDWsfFRp27 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "createdOn");
            int iZDWsfFRp28 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "updatedOn");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp3));
                Integer numValueOf2 = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp4));
                Double dValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(iZDWsfFRp5));
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp9);
                String strXtQACAHT7 = lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10);
                String strXtQACAHT8 = lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11);
                String strXtQACAHT9 = lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp12);
                String strXtQACAHT10 = lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp13);
                iZDWsfFRp14 = iZDWsfFRp14;
                String strXtQACAHT11 = lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp14);
                int i10 = iZDWsfFRp15;
                Double dValueOf2 = lNd998wIqeJCB.isNull(i10) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(i10));
                int i11 = iZDWsfFRp;
                int i12 = iZDWsfFRp16;
                Long lValueOf = lNd998wIqeJCB.isNull(i12) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i12));
                iZDWsfFRp16 = i12;
                int i13 = iZDWsfFRp17;
                Long lValueOf2 = lNd998wIqeJCB.isNull(i13) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i13));
                iZDWsfFRp17 = i13;
                int i14 = iZDWsfFRp18;
                String strXtQACAHT12 = lNd998wIqeJCB.isNull(i14) ? null : lNd998wIqeJCB.xtQACAHT(i14);
                iZDWsfFRp18 = i14;
                int i15 = iZDWsfFRp19;
                Integer numValueOf3 = lNd998wIqeJCB.isNull(i15) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i15));
                int i16 = iZDWsfFRp20;
                Integer numValueOf4 = lNd998wIqeJCB.isNull(i16) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i16));
                int i17 = iZDWsfFRp21;
                Integer numValueOf5 = lNd998wIqeJCB.isNull(i17) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i17));
                int i18 = iZDWsfFRp22;
                Integer numValueOf6 = lNd998wIqeJCB.isNull(i18) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i18));
                int i19 = iZDWsfFRp23;
                Long lValueOf3 = lNd998wIqeJCB.isNull(i19) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i19));
                int i20 = iZDWsfFRp24;
                int i21 = (int) lNd998wIqeJCB.getLong(i20);
                int i22 = iZDWsfFRp25;
                String strXtQACAHT13 = lNd998wIqeJCB.isNull(i22) ? null : lNd998wIqeJCB.xtQACAHT(i22);
                int i23 = iZDWsfFRp26;
                String strXtQACAHT14 = lNd998wIqeJCB.isNull(i23) ? null : lNd998wIqeJCB.xtQACAHT(i23);
                iZDWsfFRp26 = i23;
                int i24 = iZDWsfFRp27;
                Long lValueOf4 = lNd998wIqeJCB.isNull(i24) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i24));
                iZDWsfFRp27 = i24;
                int i25 = iZDWsfFRp28;
                Long lValueOf5 = lNd998wIqeJCB.isNull(i25) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i25));
                iZDWsfFRp28 = i25;
                ArrayList arrayList2 = arrayList;
                arrayList2.add(new p584t4.MY3jR(strXtQACAHT, strXtQACAHT2, numValueOf, numValueOf2, dValueOf, strXtQACAHT3, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, strXtQACAHT7, strXtQACAHT8, strXtQACAHT9, strXtQACAHT10, strXtQACAHT11, dValueOf2, lValueOf, lValueOf2, strXtQACAHT12, numValueOf3, numValueOf4, numValueOf5, numValueOf6, lValueOf3, i21, strXtQACAHT13, strXtQACAHT14, lValueOf4, lValueOf5));
                iZDWsfFRp = i11;
                iZDWsfFRp15 = i10;
                arrayList = arrayList2;
                iZDWsfFRp23 = i19;
                iZDWsfFRp2 = iZDWsfFRp2;
                iZDWsfFRp19 = i15;
                iZDWsfFRp25 = i22;
                iZDWsfFRp5 = iZDWsfFRp5;
                iZDWsfFRp21 = i17;
                iZDWsfFRp22 = i18;
                iZDWsfFRp4 = iZDWsfFRp4;
                iZDWsfFRp20 = i16;
                iZDWsfFRp24 = i20;
                iZDWsfFRp3 = iZDWsfFRp3;
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    @Override // Q3.MY3jR
    public Object aXYSYCVY(final long j10, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: Q3.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Lx1jI.mTWLV(j10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    public final /* synthetic */ Unit c1pvtY(List list, subv8.AAnYcst aAnYcst) {
        this.aXYSYCVY.insert(aAnYcst, (Iterable<Object>) list);
        return Unit.INSTANCE;
    }

    @Override // Q3.MY3jR
    public List dUI84() {
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, true, false, new Function1() { // from class: Q3.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Lx1jI.yxejkub((subv8.AAnYcst) obj);
            }
        });
    }

    @Override // Q3.MY3jR
    public Object eLbhX59K(final String str, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: Q3.GU39Hcg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Lx1jI.q1ORKN(str, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // Q3.MY3jR
    public Object eszJ2B0a(Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: Q3.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Lx1jI.rJCQt16((subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // Q3.MY3jR
    public Object ivfTYNl(Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: Q3.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Lx1jI.oyaOvpOs((subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    public final p584t4.MY3jR n84TFkA9(subv8.LNd998w lNd998w) {
        int iELbhX59K = VVpVRy.eLbhX59K(lNd998w, "identifier");
        int iELbhX59K2 = VVpVRy.eLbhX59K(lNd998w, "recPayId");
        int iELbhX59K3 = VVpVRy.eLbhX59K(lNd998w, "recurrenceDay");
        int iELbhX59K4 = VVpVRy.eLbhX59K(lNd998w, "recurrenceType");
        int iELbhX59K5 = VVpVRy.eLbhX59K(lNd998w, "amount");
        int iELbhX59K6 = VVpVRy.eLbhX59K(lNd998w, "payeeName");
        int iELbhX59K7 = VVpVRy.eLbhX59K(lNd998w, "payeeUserId");
        int iELbhX59K8 = VVpVRy.eLbhX59K(lNd998w, "payeeMobileNo");
        int iELbhX59K9 = VVpVRy.eLbhX59K(lNd998w, SDKConstants.PAYEE_VPA);
        int iELbhX59K10 = VVpVRy.eLbhX59K(lNd998w, "payeeAccountRefId");
        int iELbhX59K11 = VVpVRy.eLbhX59K(lNd998w, "payeeMid");
        int iELbhX59K12 = VVpVRy.eLbhX59K(lNd998w, "txnType");
        int iELbhX59K13 = VVpVRy.eLbhX59K(lNd998w, "ctas");
        int iELbhX59K14 = VVpVRy.eLbhX59K(lNd998w, "tags");
        int iELbhX59K15 = VVpVRy.eLbhX59K(lNd998w, "lastTxnAmount");
        int iELbhX59K16 = VVpVRy.eLbhX59K(lNd998w, "lastTxnTimeMillis");
        int iELbhX59K17 = VVpVRy.eLbhX59K(lNd998w, "markPaidAtMillis");
        int iELbhX59K18 = VVpVRy.eLbhX59K(lNd998w, "payeeLogoUrl");
        int iELbhX59K19 = VVpVRy.eLbhX59K(lNd998w, "status");
        int iELbhX59K20 = VVpVRy.eLbhX59K(lNd998w, "reminderType");
        int iELbhX59K21 = VVpVRy.eLbhX59K(lNd998w, ContactsConstant.SCORE);
        int iELbhX59K22 = VVpVRy.eLbhX59K(lNd998w, "sourceType");
        int iELbhX59K23 = VVpVRy.eLbhX59K(lNd998w, "expiryTimeMillis");
        int iELbhX59K24 = VVpVRy.eLbhX59K(lNd998w, "type");
        int iELbhX59K25 = VVpVRy.eLbhX59K(lNd998w, "contactUri");
        int iELbhX59K26 = VVpVRy.eLbhX59K(lNd998w, "contactUrl");
        int iELbhX59K27 = VVpVRy.eLbhX59K(lNd998w, "createdOn");
        int iELbhX59K28 = VVpVRy.eLbhX59K(lNd998w, "updatedOn");
        Long lValueOf = null;
        String strXtQACAHT = (iELbhX59K == -1 || lNd998w.isNull(iELbhX59K)) ? null : lNd998w.xtQACAHT(iELbhX59K);
        String strXtQACAHT2 = (iELbhX59K2 == -1 || lNd998w.isNull(iELbhX59K2)) ? null : lNd998w.xtQACAHT(iELbhX59K2);
        Integer numValueOf = (iELbhX59K3 == -1 || lNd998w.isNull(iELbhX59K3)) ? null : Integer.valueOf((int) lNd998w.getLong(iELbhX59K3));
        Integer numValueOf2 = (iELbhX59K4 == -1 || lNd998w.isNull(iELbhX59K4)) ? null : Integer.valueOf((int) lNd998w.getLong(iELbhX59K4));
        Double dValueOf = (iELbhX59K5 == -1 || lNd998w.isNull(iELbhX59K5)) ? null : Double.valueOf(lNd998w.getDouble(iELbhX59K5));
        String strXtQACAHT3 = (iELbhX59K6 == -1 || lNd998w.isNull(iELbhX59K6)) ? null : lNd998w.xtQACAHT(iELbhX59K6);
        String strXtQACAHT4 = (iELbhX59K7 == -1 || lNd998w.isNull(iELbhX59K7)) ? null : lNd998w.xtQACAHT(iELbhX59K7);
        String strXtQACAHT5 = (iELbhX59K8 == -1 || lNd998w.isNull(iELbhX59K8)) ? null : lNd998w.xtQACAHT(iELbhX59K8);
        String strXtQACAHT6 = (iELbhX59K9 == -1 || lNd998w.isNull(iELbhX59K9)) ? null : lNd998w.xtQACAHT(iELbhX59K9);
        String strXtQACAHT7 = (iELbhX59K10 == -1 || lNd998w.isNull(iELbhX59K10)) ? null : lNd998w.xtQACAHT(iELbhX59K10);
        String strXtQACAHT8 = (iELbhX59K11 == -1 || lNd998w.isNull(iELbhX59K11)) ? null : lNd998w.xtQACAHT(iELbhX59K11);
        String strXtQACAHT9 = (iELbhX59K12 == -1 || lNd998w.isNull(iELbhX59K12)) ? null : lNd998w.xtQACAHT(iELbhX59K12);
        String strXtQACAHT10 = (iELbhX59K13 == -1 || lNd998w.isNull(iELbhX59K13)) ? null : lNd998w.xtQACAHT(iELbhX59K13);
        String strXtQACAHT11 = (iELbhX59K14 == -1 || lNd998w.isNull(iELbhX59K14)) ? null : lNd998w.xtQACAHT(iELbhX59K14);
        Double dValueOf2 = (
        /*  JADX ERROR: Method code generation error
            jadx.core.utils.exceptions.CodegenException: Error generate insn: ?: TERNARY (r46v1 'dValueOf2' java.lang.Double) = (((r16v0 int) == (-1 ??[int, short, byte, float]) || (wrap boolean:0x01de: INVOKE (r61v0 'lNd998w' subv8.LNd998w), (r16v0 int) INTERFACE call: subv8.LNd998w.isNull(int):boolean A[MD:(int):boolean (m), WRAPPED] (LINE:479)) == true)) ? (null java.lang.Double) : (wrap ??:0x01ed: INVOKE 
              (wrap double:0x01e5: INVOKE (r61v0 'lNd998w' subv8.LNd998w), (r15v1 'iELbhX59K15' int) INTERFACE call: subv8.LNd998w.getDouble(int):double A[MD:(int):double (m), WRAPPED] (LINE:486))
             STATIC call: java.lang.Double.valueOf(double):java.lang.Double A[MD:(double):java.lang.Double (c), WRAPPED] (LINE:490)) in method: Q3.Lx1jI.n84TFkA9(subv8.LNd998w):t4.MY3jR, file: classes2.dex
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.dex.regions.Region.generate(Region.java:35)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r16v0 int
            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
            */
        /*
            Method dump skipped, instruction units count: 815
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Q3.Lx1jI.n84TFkA9(subv8.LNd998w):t4.MY3jR");
    }

    @Override // Q3.MY3jR
    public kotlinx.coroutines.flow.HicDZW osx7Pl0E() {
        return androidx.room.coroutines.JQAVH.eszJ2B0a(this.eszJ2B0a, false, new String[]{"TBL_REMINDERS"}, new Function1() { // from class: Q3.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Lx1jI.uYRSwDm((subv8.AAnYcst) obj);
            }
        });
    }

    @Override // Q3.MY3jR
    public Object qLLw0g(final List list, Continuation continuation) {
        list.getClass();
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: Q3.W7Cnq5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.c1pvtY(list, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    public final /* synthetic */ p584t4.MY3jR sMxPLer(String str, CWlPQz9u cWlPQz9u, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB(str);
        try {
            cWlPQz9u.eLbhX59K().invoke(lNd998wIqeJCB);
            return lNd998wIqeJCB.iQJlO() ? n84TFkA9(lNd998wIqeJCB) : null;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    @Override // Q3.MY3jR
    public kotlinx.coroutines.flow.HicDZW zDWsfFRp() {
        return androidx.room.coroutines.JQAVH.eszJ2B0a(this.eszJ2B0a, false, new String[]{"TBL_REMINDERS"}, new Function1() { // from class: Q3.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Lx1jI.jAM6dcNA((subv8.AAnYcst) obj);
            }
        });
    }

    @Override // Q3.MY3jR
    public Object zPJpxWz(pg42gf77.MY3jR mY3jR, Continuation continuation) {
        final CWlPQz9u cWlPQz9uUTIfLNK0 = FsJiNjAN.zPJpxWz(mY3jR).uTIfLNK0();
        final String strZDWsfFRp = cWlPQz9uUTIfLNK0.zDWsfFRp();
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: Q3.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.sMxPLer(strZDWsfFRp, cWlPQz9uUTIfLNK0, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    public static /* synthetic */ List yxejkub(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM TBL_REMINDERS WHERE reminderType = 2");
        try {
            int iZDWsfFRp = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "identifier");
            int iZDWsfFRp2 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "recPayId");
            int iZDWsfFRp3 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, aOrlEQzSQza.HBwU);
            int iZDWsfFRp4 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "recurrenceType");
            int iZDWsfFRp5 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "amount");
            int iZDWsfFRp6 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "payeeName");
            int iZDWsfFRp7 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "payeeUserId");
            int iZDWsfFRp8 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "payeeMobileNo");
            int iZDWsfFRp9 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, SDKConstants.PAYEE_VPA);
            int iZDWsfFRp10 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "payeeAccountRefId");
            int iZDWsfFRp11 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "payeeMid");
            int iZDWsfFRp12 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnType");
            int iZDWsfFRp13 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "ctas");
            int iZDWsfFRp14 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "tags");
            int iZDWsfFRp15 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "lastTxnAmount");
            int iZDWsfFRp16 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "lastTxnTimeMillis");
            int iZDWsfFRp17 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "markPaidAtMillis");
            int iZDWsfFRp18 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "payeeLogoUrl");
            int iZDWsfFRp19 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "status");
            int iZDWsfFRp20 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "reminderType");
            int iZDWsfFRp21 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, ContactsConstant.SCORE);
            int iZDWsfFRp22 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sourceType");
            int iZDWsfFRp23 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "expiryTimeMillis");
            int iZDWsfFRp24 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "type");
            int iZDWsfFRp25 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "contactUri");
            int iZDWsfFRp26 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "contactUrl");
            int iZDWsfFRp27 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "createdOn");
            int iZDWsfFRp28 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "updatedOn");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp3));
                Integer numValueOf2 = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp4));
                Double dValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(iZDWsfFRp5));
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp9);
                String strXtQACAHT7 = lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10);
                String strXtQACAHT8 = lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11);
                String strXtQACAHT9 = lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp12);
                String strXtQACAHT10 = lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp13);
                iZDWsfFRp14 = iZDWsfFRp14;
                String strXtQACAHT11 = lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp14);
                int i10 = iZDWsfFRp15;
                Double dValueOf2 = lNd998wIqeJCB.isNull(i10) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(i10));
                int i11 = iZDWsfFRp;
                int i12 = iZDWsfFRp16;
                Long lValueOf = lNd998wIqeJCB.isNull(i12) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i12));
                iZDWsfFRp16 = i12;
                int i13 = iZDWsfFRp17;
                Long lValueOf2 = lNd998wIqeJCB.isNull(i13) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i13));
                iZDWsfFRp17 = i13;
                int i14 = iZDWsfFRp18;
                String strXtQACAHT12 = lNd998wIqeJCB.isNull(i14) ? null : lNd998wIqeJCB.xtQACAHT(i14);
                iZDWsfFRp18 = i14;
                int i15 = iZDWsfFRp19;
                Integer numValueOf3 = lNd998wIqeJCB.isNull(i15) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i15));
                int i16 = iZDWsfFRp20;
                Integer numValueOf4 = lNd998wIqeJCB.isNull(i16) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i16));
                int i17 = iZDWsfFRp21;
                Integer numValueOf5 = lNd998wIqeJCB.isNull(i17) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i17));
                int i18 = iZDWsfFRp22;
                Integer numValueOf6 = lNd998wIqeJCB.isNull(i18) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i18));
                int i19 = iZDWsfFRp23;
                Long lValueOf3 = lNd998wIqeJCB.isNull(i19) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i19));
                int i20 = iZDWsfFRp24;
                int i21 = (int) lNd998wIqeJCB.getLong(i20);
                int i22 = iZDWsfFRp25;
                String strXtQACAHT13 = lNd998wIqeJCB.isNull(i22) ? null : lNd998wIqeJCB.xtQACAHT(i22);
                int i23 = iZDWsfFRp26;
                String strXtQACAHT14 = lNd998wIqeJCB.isNull(i23) ? null : lNd998wIqeJCB.xtQACAHT(i23);
                iZDWsfFRp26 = i23;
                int i24 = iZDWsfFRp27;
                Long lValueOf4 = lNd998wIqeJCB.isNull(i24) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i24));
                iZDWsfFRp27 = i24;
                int i25 = iZDWsfFRp28;
                Long lValueOf5 = lNd998wIqeJCB.isNull(i25) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i25));
                iZDWsfFRp28 = i25;
                ArrayList arrayList2 = arrayList;
                arrayList2.add(new p584t4.MY3jR(strXtQACAHT, strXtQACAHT2, numValueOf, numValueOf2, dValueOf, strXtQACAHT3, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, strXtQACAHT7, strXtQACAHT8, strXtQACAHT9, strXtQACAHT10, strXtQACAHT11, dValueOf2, lValueOf, lValueOf2, strXtQACAHT12, numValueOf3, numValueOf4, numValueOf5, numValueOf6, lValueOf3, i21, strXtQACAHT13, strXtQACAHT14, lValueOf4, lValueOf5));
                iZDWsfFRp = i11;
                iZDWsfFRp15 = i10;
                arrayList = arrayList2;
                iZDWsfFRp23 = i19;
                iZDWsfFRp2 = iZDWsfFRp2;
                iZDWsfFRp19 = i15;
                iZDWsfFRp25 = i22;
                iZDWsfFRp5 = iZDWsfFRp5;
                iZDWsfFRp21 = i17;
                iZDWsfFRp22 = i18;
                iZDWsfFRp4 = iZDWsfFRp4;
                iZDWsfFRp20 = i16;
                iZDWsfFRp24 = i20;
                iZDWsfFRp3 = iZDWsfFRp3;
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }
}
