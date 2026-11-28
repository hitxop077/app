package net.one97.paytm.passbook.caching.db.uthListing;

import X7.bmQ.LXsi;
import Z1.RXa.UMYqOM;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import net.one97.paytm.passbook.beans.uth.IdentifierCount;
import net.one97.paytm.passbook.beans.uth.MonthlyHeaderSpendTotals;
import net.one97.paytm.passbook.beans.uth.MonthlyTagSpend;
import net.one97.paytm.passbook.beans.uth.TotalExpenses;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import p184g0.JD.AKXHYEfN;
import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class PNhZ1c implements net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 {
    public final androidx.room.Qq2TyU2J eszJ2B0a;
    public final androidx.room.JQAVH aXYSYCVY = new MY3jR();
    public final androidx.room.JQAVH eLbhX59K = new AAnYcst();
    public final androidx.room.GU39Hcg zDWsfFRp = new RFQ3AA8();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public class AAnYcst extends androidx.room.JQAVH {
        public AAnYcst() {
        }

        @Override // androidx.room.JQAVH
        public String createQuery() {
            return "INSERT OR REPLACE INTO `UthListingEntity` (`txnId`,`sourceTxnId`,`amount`,`txnIndicator`,`identifier`,`countryCode`,`mobileNumber`,`secondPartyInfo`,`statusKey`,`narration`,`streamSource`,`txnCategory`,`maskAmount`,`docUpdatedDate`,`txnDate`,`ctasMap`,`txnActionLabel`,`userInstrumentInfo`,`searchableStrings`,`txnTag`,`isHiddenTxn`,`remarks`,`errorCode`,`repeatPaymentUrl`,`txnType`,`isSelfTransfer`,`txnMode`,`dedupeCategory`,`localTxnValidity`,`transactionInstrument`,`firstPartyInfo`,`message`,`verticalId`,`metaData`,`instrumentResId`,`metaData_info_1`,`metaData_info_2`,`boolFlag_1`,`boolFlag_2`,`shortIntValue_1`,`shortIntValue_2`,`longIntValue_1`,`longIntValue_2`,`modelData_1`,`modelData_2`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void bind(subv8.LNd998w lNd998w, ROakya rOakya) {
            if (rOakya.f4bPf() == null) {
                lNd998w.eImdmIyv(1);
            } else {
                lNd998w.mdZSo(1, rOakya.f4bPf());
            }
            if (rOakya.jdF33N() == null) {
                lNd998w.eImdmIyv(2);
            } else {
                lNd998w.mdZSo(2, rOakya.jdF33N());
            }
            if (rOakya.eszJ2B0a() == null) {
                lNd998w.eImdmIyv(3);
            } else {
                lNd998w.fk0tr(3, rOakya.eszJ2B0a().doubleValue());
            }
            if (rOakya.myMyVU() == null) {
                lNd998w.eImdmIyv(4);
            } else {
                lNd998w.sMxPLer(4, rOakya.myMyVU().intValue());
            }
            if (rOakya.zPJpxWz() == null) {
                lNd998w.eImdmIyv(5);
            } else {
                lNd998w.mdZSo(5, rOakya.zPJpxWz());
            }
            if (rOakya.zDWsfFRp() == null) {
                lNd998w.eImdmIyv(6);
            } else {
                lNd998w.mdZSo(6, rOakya.zDWsfFRp());
            }
            if (rOakya.oyaOvpOs() == null) {
                lNd998w.eImdmIyv(7);
            } else {
                lNd998w.mdZSo(7, rOakya.oyaOvpOs());
            }
            if (rOakya.eTQUrp() == null) {
                lNd998w.eImdmIyv(8);
            } else {
                lNd998w.mdZSo(8, rOakya.eTQUrp());
            }
            if (rOakya.gA0EO() == null) {
                lNd998w.eImdmIyv(9);
            } else {
                lNd998w.sMxPLer(9, rOakya.gA0EO().intValue());
            }
            if (rOakya.sMxPLer() == null) {
                lNd998w.eImdmIyv(10);
            } else {
                lNd998w.mdZSo(10, rOakya.sMxPLer());
            }
            if (rOakya.fk0tr() == null) {
                lNd998w.eImdmIyv(11);
            } else {
                lNd998w.mdZSo(11, rOakya.fk0tr());
            }
            if (rOakya.ceTXybVl() == null) {
                lNd998w.eImdmIyv(12);
            } else {
                lNd998w.sMxPLer(12, rOakya.ceTXybVl().intValue());
            }
            Integer numValueOf = rOakya.yxejkub() == null ? null : Integer.valueOf(rOakya.yxejkub().booleanValue() ? 1 : 0);
            if (numValueOf == null) {
                lNd998w.eImdmIyv(13);
            } else {
                lNd998w.sMxPLer(13, numValueOf.intValue());
            }
            if (rOakya.dUI84() == null) {
                lNd998w.eImdmIyv(14);
            } else {
                lNd998w.sMxPLer(14, rOakya.dUI84().longValue());
            }
            lNd998w.sMxPLer(15, rOakya.d3penA());
            if (rOakya.ivfTYNl() == null) {
                lNd998w.eImdmIyv(16);
            } else {
                lNd998w.mdZSo(16, rOakya.ivfTYNl());
            }
            if (rOakya.egsKh() == null) {
                lNd998w.eImdmIyv(17);
            } else {
                lNd998w.mdZSo(17, rOakya.egsKh());
            }
            if (rOakya.fIz14cTt() == null) {
                lNd998w.eImdmIyv(18);
            } else {
                lNd998w.mdZSo(18, rOakya.fIz14cTt());
            }
            if (rOakya.mK94T() == null) {
                lNd998w.eImdmIyv(19);
            } else {
                lNd998w.mdZSo(19, rOakya.mK94T());
            }
            if (rOakya.ydGaB1bU() == null) {
                lNd998w.eImdmIyv(20);
            } else {
                lNd998w.mdZSo(20, rOakya.ydGaB1bU());
            }
            Integer numValueOf2 = rOakya.m7KrVcu() == null ? null : Integer.valueOf(rOakya.m7KrVcu().booleanValue() ? 1 : 0);
            if (numValueOf2 == null) {
                lNd998w.eImdmIyv(21);
            } else {
                lNd998w.sMxPLer(21, numValueOf2.intValue());
            }
            if (rOakya.c1pvtY() == null) {
                lNd998w.eImdmIyv(22);
            } else {
                lNd998w.mdZSo(22, rOakya.c1pvtY());
            }
            if (rOakya.oZ7qYn() == null) {
                lNd998w.eImdmIyv(23);
            } else {
                lNd998w.mdZSo(23, rOakya.oZ7qYn());
            }
            if (rOakya.eImdmIyv() == null) {
                lNd998w.eImdmIyv(24);
            } else {
                lNd998w.mdZSo(24, rOakya.eImdmIyv());
            }
            if (rOakya.aNB31q() == null) {
                lNd998w.eImdmIyv(25);
            } else {
                lNd998w.sMxPLer(25, rOakya.aNB31q().intValue());
            }
            Integer numValueOf3 = rOakya.rrOpSI() == null ? null : Integer.valueOf(rOakya.rrOpSI().booleanValue() ? 1 : 0);
            if (numValueOf3 == null) {
                lNd998w.eImdmIyv(26);
            } else {
                lNd998w.sMxPLer(26, numValueOf3.intValue());
            }
            lNd998w.sMxPLer(27, rOakya.sgXstV());
            lNd998w.sMxPLer(28, rOakya.osx7Pl0E());
            if (rOakya.q1ORKN() == null) {
                lNd998w.eImdmIyv(29);
            } else {
                lNd998w.sMxPLer(29, rOakya.q1ORKN().intValue());
            }
            if (rOakya.z3luKc() == null) {
                lNd998w.eImdmIyv(30);
            } else {
                lNd998w.mdZSo(30, rOakya.z3luKc());
            }
            if (rOakya.rjljd6i() == null) {
                lNd998w.eImdmIyv(31);
            } else {
                lNd998w.mdZSo(31, rOakya.rjljd6i());
            }
            if (rOakya.mTWLV() == null) {
                lNd998w.eImdmIyv(32);
            } else {
                lNd998w.mdZSo(32, rOakya.mTWLV());
            }
            if (rOakya.sVizei() == null) {
                lNd998w.eImdmIyv(33);
            } else {
                lNd998w.mdZSo(33, rOakya.sVizei());
            }
            if (rOakya.rJCQt16() == null) {
                lNd998w.eImdmIyv(34);
            } else {
                lNd998w.mdZSo(34, rOakya.rJCQt16());
            }
            if (rOakya.qLLw0g() == null) {
                lNd998w.eImdmIyv(35);
            } else {
                lNd998w.sMxPLer(35, rOakya.qLLw0g().intValue());
            }
            if (rOakya.jAM6dcNA() == null) {
                lNd998w.eImdmIyv(36);
            } else {
                lNd998w.mdZSo(36, rOakya.jAM6dcNA());
            }
            if (rOakya.rtsRj() == null) {
                lNd998w.eImdmIyv(37);
            } else {
                lNd998w.mdZSo(37, rOakya.rtsRj());
            }
            Integer numValueOf4 = rOakya.aXYSYCVY() == null ? null : Integer.valueOf(rOakya.aXYSYCVY().booleanValue() ? 1 : 0);
            if (numValueOf4 == null) {
                lNd998w.eImdmIyv(38);
            } else {
                lNd998w.sMxPLer(38, numValueOf4.intValue());
            }
            Integer numValueOf5 = rOakya.eLbhX59K() != null ? Integer.valueOf(rOakya.eLbhX59K().booleanValue() ? 1 : 0) : null;
            if (numValueOf5 == null) {
                lNd998w.eImdmIyv(39);
            } else {
                lNd998w.sMxPLer(39, numValueOf5.intValue());
            }
            if (rOakya.nyeBEo() == null) {
                lNd998w.eImdmIyv(40);
            } else {
                lNd998w.sMxPLer(40, rOakya.nyeBEo().intValue());
            }
            if (rOakya.wtGiK9b() == null) {
                lNd998w.eImdmIyv(41);
            } else {
                lNd998w.sMxPLer(41, rOakya.wtGiK9b().intValue());
            }
            if (rOakya.uTIfLNK0() == null) {
                lNd998w.eImdmIyv(42);
            } else {
                lNd998w.sMxPLer(42, rOakya.uTIfLNK0().longValue());
            }
            if (rOakya.uYRSwDm() == null) {
                lNd998w.eImdmIyv(43);
            } else {
                lNd998w.sMxPLer(43, rOakya.uYRSwDm().longValue());
            }
            if (rOakya.n84TFkA9() == null) {
                lNd998w.eImdmIyv(44);
            } else {
                lNd998w.mdZSo(44, rOakya.n84TFkA9());
            }
            if (rOakya.bsO5Vo() == null) {
                lNd998w.eImdmIyv(45);
            } else {
                lNd998w.mdZSo(45, rOakya.bsO5Vo());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public class LNd998w implements Function1 {
        public final /* synthetic */ boolean njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public LNd998w(boolean z10, String str) {
            this.njNibPNp = z10;
            this.vo5p9AUA = str;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Unit invoke(subv8.LNd998w lNd998w) {
            lNd998w.sMxPLer(1, this.njNibPNp ? 1L : 0L);
            lNd998w.sMxPLer(2, this.njNibPNp ? 1L : 0L);
            String str = this.vo5p9AUA;
            if (str == null) {
                lNd998w.eImdmIyv(3);
            } else {
                lNd998w.mdZSo(3, str);
            }
            String str2 = this.vo5p9AUA;
            if (str2 == null) {
                lNd998w.eImdmIyv(4);
            } else {
                lNd998w.mdZSo(4, str2);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public class MY3jR extends androidx.room.JQAVH {
        public MY3jR() {
        }

        @Override // androidx.room.JQAVH
        public String createQuery() {
            return "INSERT OR REPLACE INTO `UthInstrumentEntity` (`sourceTxnId`,`instrumentType`,`subInstrumentType`,`identifier`,`accountType`,`logoUrl`,`instrumentName`,`id`) VALUES (?,?,?,?,?,?,?,nullif(?, 0))";
        }

        @Override // androidx.room.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void bind(subv8.LNd998w lNd998w, UthInstrumentEntity uthInstrumentEntity) {
            if (uthInstrumentEntity.getSourceTxnId() == null) {
                lNd998w.eImdmIyv(1);
            } else {
                lNd998w.mdZSo(1, uthInstrumentEntity.getSourceTxnId());
            }
            if (uthInstrumentEntity.getInstrumentType() == null) {
                lNd998w.eImdmIyv(2);
            } else {
                lNd998w.sMxPLer(2, uthInstrumentEntity.getInstrumentType().intValue());
            }
            if (uthInstrumentEntity.getSubInstrumentType() == null) {
                lNd998w.eImdmIyv(3);
            } else {
                lNd998w.sMxPLer(3, uthInstrumentEntity.getSubInstrumentType().intValue());
            }
            if (uthInstrumentEntity.getIdentifier() == null) {
                lNd998w.eImdmIyv(4);
            } else {
                lNd998w.mdZSo(4, uthInstrumentEntity.getIdentifier());
            }
            if (uthInstrumentEntity.getAccountType() == null) {
                lNd998w.eImdmIyv(5);
            } else {
                lNd998w.mdZSo(5, uthInstrumentEntity.getAccountType());
            }
            if (uthInstrumentEntity.getLogoUrl() == null) {
                lNd998w.eImdmIyv(6);
            } else {
                lNd998w.mdZSo(6, uthInstrumentEntity.getLogoUrl());
            }
            if (uthInstrumentEntity.getInstrumentName() == null) {
                lNd998w.eImdmIyv(7);
            } else {
                lNd998w.mdZSo(7, uthInstrumentEntity.getInstrumentName());
            }
            lNd998w.sMxPLer(8, uthInstrumentEntity.getId());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public class N1vNRFSd extends androidx.room.paging.RFQ3AA8 {
        public N1vNRFSd(androidx.room.CWlPQz9u cWlPQz9u, androidx.room.Qq2TyU2J qq2TyU2J, String... strArr) {
            super(cWlPQz9u, qq2TyU2J, strArr);
        }

        public static /* synthetic */ List uYRSwDm(androidx.room.CWlPQz9u cWlPQz9u, subv8.AAnYcst aAnYcst) {
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Boolean boolValueOf3;
            Boolean boolValueOf4;
            Boolean boolValueOf5;
            subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB(cWlPQz9u.zDWsfFRp());
            cWlPQz9u.eLbhX59K().invoke(lNd998wIqeJCB);
            try {
                int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnId");
                int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sourceTxnId");
                int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "amount");
                int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnIndicator");
                int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "identifier");
                int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "countryCode");
                int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mobileNumber");
                int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "secondPartyInfo");
                int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "statusKey");
                int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "narration");
                int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TxnTagBottomSheetV3.STREAM_SOURCE);
                int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p524r4.HicDZW.KEY_TXN_CATEGORY);
                int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "maskAmount");
                int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "docUpdatedDate");
                int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnDate");
                int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "ctasMap");
                int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnActionLabel");
                int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "userInstrumentInfo");
                int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "searchableStrings");
                int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnTag");
                int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isHiddenTxn");
                int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "remarks");
                int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "errorCode");
                int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "repeatPaymentUrl");
                int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnType");
                int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isSelfTransfer");
                int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnMode");
                int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dedupeCategory");
                int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localTxnValidity");
                int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "transactionInstrument");
                int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "firstPartyInfo");
                int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "message");
                int iZDWsfFRp33 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
                int iZDWsfFRp34 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData");
                int iZDWsfFRp35 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "instrumentResId");
                int iZDWsfFRp36 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_1");
                int iZDWsfFRp37 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_2");
                int iZDWsfFRp38 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_1");
                int iZDWsfFRp39 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_2");
                int iZDWsfFRp40 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_1");
                int iZDWsfFRp41 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_2");
                int iZDWsfFRp42 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_1");
                int iZDWsfFRp43 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_2");
                int iZDWsfFRp44 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_1");
                int iZDWsfFRp45 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_2");
                ArrayList arrayList = new ArrayList();
                while (lNd998wIqeJCB.iQJlO()) {
                    String strXtQACAHT = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                    String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                    Double dValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(iZDWsfFRp3));
                    Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp4));
                    String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5);
                    String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                    String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                    String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                    Integer numValueOf2 = lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp9));
                    String strXtQACAHT7 = lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10);
                    String strXtQACAHT8 = lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11);
                    Integer numValueOf3 = lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp12));
                    Integer numValueOf4 = lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp13));
                    if (numValueOf4 == null) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(numValueOf4.intValue() != 0);
                    }
                    Long lValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp14));
                    int i10 = iZDWsfFRp15;
                    long j10 = lNd998wIqeJCB.getLong(i10);
                    int i11 = iZDWsfFRp16;
                    String strXtQACAHT9 = lNd998wIqeJCB.isNull(i11) ? null : lNd998wIqeJCB.xtQACAHT(i11);
                    int i12 = iZDWsfFRp;
                    int i13 = iZDWsfFRp17;
                    String strXtQACAHT10 = lNd998wIqeJCB.isNull(i13) ? null : lNd998wIqeJCB.xtQACAHT(i13);
                    iZDWsfFRp17 = i13;
                    int i14 = iZDWsfFRp18;
                    String strXtQACAHT11 = lNd998wIqeJCB.isNull(i14) ? null : lNd998wIqeJCB.xtQACAHT(i14);
                    iZDWsfFRp18 = i14;
                    int i15 = iZDWsfFRp19;
                    String strXtQACAHT12 = lNd998wIqeJCB.isNull(i15) ? null : lNd998wIqeJCB.xtQACAHT(i15);
                    iZDWsfFRp19 = i15;
                    int i16 = iZDWsfFRp20;
                    String strXtQACAHT13 = lNd998wIqeJCB.isNull(i16) ? null : lNd998wIqeJCB.xtQACAHT(i16);
                    iZDWsfFRp20 = i16;
                    int i17 = iZDWsfFRp21;
                    Integer numValueOf5 = lNd998wIqeJCB.isNull(i17) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i17));
                    if (numValueOf5 == null) {
                        boolValueOf2 = null;
                    } else {
                        boolValueOf2 = Boolean.valueOf(numValueOf5.intValue() != 0);
                    }
                    int i18 = iZDWsfFRp22;
                    String strXtQACAHT14 = lNd998wIqeJCB.isNull(i18) ? null : lNd998wIqeJCB.xtQACAHT(i18);
                    int i19 = iZDWsfFRp23;
                    String strXtQACAHT15 = lNd998wIqeJCB.isNull(i19) ? null : lNd998wIqeJCB.xtQACAHT(i19);
                    int i20 = iZDWsfFRp24;
                    String strXtQACAHT16 = lNd998wIqeJCB.isNull(i20) ? null : lNd998wIqeJCB.xtQACAHT(i20);
                    iZDWsfFRp24 = i20;
                    int i21 = iZDWsfFRp25;
                    Integer numValueOf6 = lNd998wIqeJCB.isNull(i21) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i21));
                    int i22 = iZDWsfFRp26;
                    Integer numValueOf7 = lNd998wIqeJCB.isNull(i22) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i22));
                    if (numValueOf7 == null) {
                        boolValueOf3 = null;
                    } else {
                        boolValueOf3 = Boolean.valueOf(numValueOf7.intValue() != 0);
                    }
                    int i23 = iZDWsfFRp27;
                    int i24 = iZDWsfFRp5;
                    int i25 = (int) lNd998wIqeJCB.getLong(i23);
                    int i26 = iZDWsfFRp28;
                    int i27 = (int) lNd998wIqeJCB.getLong(i26);
                    int i28 = iZDWsfFRp29;
                    Integer numValueOf8 = lNd998wIqeJCB.isNull(i28) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i28));
                    int i29 = iZDWsfFRp30;
                    String strXtQACAHT17 = lNd998wIqeJCB.isNull(i29) ? null : lNd998wIqeJCB.xtQACAHT(i29);
                    int i30 = iZDWsfFRp31;
                    String strXtQACAHT18 = lNd998wIqeJCB.isNull(i30) ? null : lNd998wIqeJCB.xtQACAHT(i30);
                    int i31 = iZDWsfFRp32;
                    String strXtQACAHT19 = lNd998wIqeJCB.isNull(i31) ? null : lNd998wIqeJCB.xtQACAHT(i31);
                    iZDWsfFRp32 = i31;
                    int i32 = iZDWsfFRp33;
                    String strXtQACAHT20 = lNd998wIqeJCB.isNull(i32) ? null : lNd998wIqeJCB.xtQACAHT(i32);
                    iZDWsfFRp33 = i32;
                    int i33 = iZDWsfFRp34;
                    String strXtQACAHT21 = lNd998wIqeJCB.isNull(i33) ? null : lNd998wIqeJCB.xtQACAHT(i33);
                    iZDWsfFRp34 = i33;
                    int i34 = iZDWsfFRp35;
                    Integer numValueOf9 = lNd998wIqeJCB.isNull(i34) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i34));
                    iZDWsfFRp36 = iZDWsfFRp36;
                    String strXtQACAHT22 = lNd998wIqeJCB.isNull(iZDWsfFRp36) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp36);
                    iZDWsfFRp37 = iZDWsfFRp37;
                    String strXtQACAHT23 = lNd998wIqeJCB.isNull(iZDWsfFRp37) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp37);
                    iZDWsfFRp35 = i34;
                    int i35 = iZDWsfFRp38;
                    Integer numValueOf10 = lNd998wIqeJCB.isNull(i35) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i35));
                    if (numValueOf10 == null) {
                        boolValueOf4 = null;
                    } else {
                        boolValueOf4 = Boolean.valueOf(numValueOf10.intValue() != 0);
                    }
                    int i36 = iZDWsfFRp39;
                    Integer numValueOf11 = lNd998wIqeJCB.isNull(i36) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i36));
                    if (numValueOf11 == null) {
                        boolValueOf5 = null;
                    } else {
                        boolValueOf5 = Boolean.valueOf(numValueOf11.intValue() != 0);
                    }
                    iZDWsfFRp40 = iZDWsfFRp40;
                    Integer numValueOf12 = lNd998wIqeJCB.isNull(iZDWsfFRp40) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp40));
                    int i37 = iZDWsfFRp41;
                    Integer numValueOf13 = lNd998wIqeJCB.isNull(i37) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i37));
                    int i38 = iZDWsfFRp42;
                    Long lValueOf2 = lNd998wIqeJCB.isNull(i38) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i38));
                    int i39 = iZDWsfFRp43;
                    Long lValueOf3 = lNd998wIqeJCB.isNull(i39) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i39));
                    int i40 = iZDWsfFRp44;
                    String strXtQACAHT24 = lNd998wIqeJCB.isNull(i40) ? null : lNd998wIqeJCB.xtQACAHT(i40);
                    iZDWsfFRp44 = i40;
                    int i41 = iZDWsfFRp45;
                    iZDWsfFRp45 = i41;
                    arrayList.add(new ROakya(strXtQACAHT, strXtQACAHT2, dValueOf, numValueOf, strXtQACAHT3, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, numValueOf2, strXtQACAHT7, strXtQACAHT8, numValueOf3, boolValueOf, lValueOf, j10, strXtQACAHT9, strXtQACAHT10, strXtQACAHT11, strXtQACAHT12, strXtQACAHT13, boolValueOf2, strXtQACAHT14, strXtQACAHT15, strXtQACAHT16, numValueOf6, boolValueOf3, i25, i27, numValueOf8, strXtQACAHT17, strXtQACAHT18, strXtQACAHT19, strXtQACAHT20, strXtQACAHT21, numValueOf9, strXtQACAHT22, strXtQACAHT23, boolValueOf4, boolValueOf5, numValueOf12, numValueOf13, lValueOf2, lValueOf3, strXtQACAHT24, lNd998wIqeJCB.isNull(i41) ? null : lNd998wIqeJCB.xtQACAHT(i41)));
                    iZDWsfFRp = i12;
                    iZDWsfFRp42 = i38;
                    iZDWsfFRp43 = i39;
                    iZDWsfFRp15 = i10;
                    iZDWsfFRp21 = i17;
                    iZDWsfFRp22 = i18;
                    iZDWsfFRp23 = i19;
                    iZDWsfFRp25 = i21;
                    iZDWsfFRp30 = i29;
                    iZDWsfFRp38 = i35;
                    iZDWsfFRp2 = iZDWsfFRp2;
                    iZDWsfFRp3 = iZDWsfFRp3;
                    iZDWsfFRp16 = i11;
                    iZDWsfFRp41 = i37;
                    iZDWsfFRp4 = iZDWsfFRp4;
                    iZDWsfFRp26 = i22;
                    iZDWsfFRp28 = i26;
                    iZDWsfFRp29 = i28;
                    iZDWsfFRp31 = i30;
                    iZDWsfFRp39 = i36;
                    iZDWsfFRp5 = i24;
                    iZDWsfFRp27 = i23;
                }
                return arrayList;
            } finally {
                lNd998wIqeJCB.close();
            }
        }

        @Override // androidx.room.paging.RFQ3AA8
        public Object rjljd6i(final androidx.room.CWlPQz9u cWlPQz9u, int i10, Continuation continuation) {
            return androidx.room.util.AAnYcst.osx7Pl0E(PNhZ1c.this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.VaiTyLF
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PNhZ1c.N1vNRFSd.uYRSwDm(cWlPQz9u, (subv8.AAnYcst) obj);
                }
            }, continuation);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public class RFQ3AA8 extends androidx.room.GU39Hcg {
        public RFQ3AA8() {
        }

        @Override // androidx.room.GU39Hcg
        public String createQuery() {
            return "DELETE FROM `UthListingEntity` WHERE `sourceTxnId` = ?";
        }

        @Override // androidx.room.GU39Hcg
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void bind(subv8.LNd998w lNd998w, ROakya rOakya) {
            if (rOakya.jdF33N() == null) {
                lNd998w.eImdmIyv(1);
            } else {
                lNd998w.mdZSo(1, rOakya.jdF33N());
            }
        }
    }

    public PNhZ1c(androidx.room.Qq2TyU2J qq2TyU2J) {
        this.eszJ2B0a = qq2TyU2J;
    }

    public static /* synthetic */ List aB0u11(String str, long j10, long j11, List list, int i10, List list2, int i11, List list3, int i12, List list4, int i13, int i14, int i15, int i16, int i17, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB(str);
        try {
            lNd998wIqeJCB.sMxPLer(1, j10);
            lNd998wIqeJCB.sMxPLer(2, j11);
            Iterator it2 = list.iterator();
            int i18 = 3;
            while (it2.hasNext()) {
                String str2 = (String) it2.next();
                if (str2 == null) {
                    lNd998wIqeJCB.eImdmIyv(i18);
                } else {
                    lNd998wIqeJCB.mdZSo(i18, str2);
                }
                i18++;
            }
            int i19 = i10 + 3;
            Iterator it3 = list2.iterator();
            int i20 = i19;
            while (it3.hasNext()) {
                String str3 = (String) it3.next();
                if (str3 == null) {
                    lNd998wIqeJCB.eImdmIyv(i20);
                } else {
                    lNd998wIqeJCB.mdZSo(i20, str3);
                }
                i20++;
            }
            int i21 = i19 + i11;
            Iterator it4 = list3.iterator();
            int i22 = i21;
            while (it4.hasNext()) {
                String str4 = (String) it4.next();
                if (str4 == null) {
                    lNd998wIqeJCB.eImdmIyv(i22);
                } else {
                    lNd998wIqeJCB.mdZSo(i22, str4);
                }
                i22++;
            }
            int i23 = i21 + i12;
            Iterator it5 = list4.iterator();
            int i24 = i23;
            while (it5.hasNext()) {
                String str5 = (String) it5.next();
                if (str5 == null) {
                    lNd998wIqeJCB.eImdmIyv(i24);
                } else {
                    lNd998wIqeJCB.mdZSo(i24, str5);
                }
                i24++;
            }
            lNd998wIqeJCB.sMxPLer(i23 + i13, i14);
            lNd998wIqeJCB.sMxPLer(i10 + 4 + i11 + i12 + i13, i15);
            lNd998wIqeJCB.sMxPLer(i10 + 5 + i11 + i12 + i13, i16);
            lNd998wIqeJCB.sMxPLer(i10 + 6 + i11 + i12 + i13, i17);
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                arrayList.add(new TagSpendAggregate(lNd998wIqeJCB.isNull(0) ? null : lNd998wIqeJCB.xtQACAHT(0), lNd998wIqeJCB.getDouble(1), lNd998wIqeJCB.getDouble(2), (int) lNd998wIqeJCB.getLong(3), (int) lNd998wIqeJCB.getLong(4)));
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ List ajI4U(String str, int i10, Integer num, Integer num2, List list, int i11, int i12, subv8.AAnYcst aAnYcst) throws Throwable {
        subv8.LNd998w lNd998w;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB(str);
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            if (num == null) {
                lNd998wIqeJCB.eImdmIyv(2);
            } else {
                lNd998wIqeJCB.sMxPLer(2, num.intValue());
            }
            if (num2 == null) {
                lNd998wIqeJCB.eImdmIyv(3);
            } else {
                lNd998wIqeJCB.sMxPLer(3, num2.intValue());
            }
            Iterator it2 = list.iterator();
            int i13 = 4;
            while (it2.hasNext()) {
                Integer num3 = (Integer) it2.next();
                if (num3 == null) {
                    lNd998wIqeJCB.eImdmIyv(i13);
                } else {
                    lNd998wIqeJCB.sMxPLer(i13, num3.intValue());
                }
                i13++;
            }
            lNd998wIqeJCB.sMxPLer(i11 + 4, i12);
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnId");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sourceTxnId");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "amount");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnIndicator");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "identifier");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "countryCode");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mobileNumber");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "secondPartyInfo");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "statusKey");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "narration");
            int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TxnTagBottomSheetV3.STREAM_SOURCE);
            int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p524r4.HicDZW.KEY_TXN_CATEGORY);
            int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "maskAmount");
            int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "docUpdatedDate");
            int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnDate");
            int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "ctasMap");
            int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnActionLabel");
            int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "userInstrumentInfo");
            int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "searchableStrings");
            int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnTag");
            int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isHiddenTxn");
            int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "remarks");
            int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "errorCode");
            int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "repeatPaymentUrl");
            int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnType");
            int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isSelfTransfer");
            int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnMode");
            int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dedupeCategory");
            int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localTxnValidity");
            int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "transactionInstrument");
            int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "firstPartyInfo");
            int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "message");
            int iZDWsfFRp33 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
            int iZDWsfFRp34 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData");
            int iZDWsfFRp35 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "instrumentResId");
            int iZDWsfFRp36 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_1");
            int iZDWsfFRp37 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_2");
            int iZDWsfFRp38 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_1");
            int iZDWsfFRp39 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_2");
            int iZDWsfFRp40 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_1");
            int iZDWsfFRp41 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_2");
            int iZDWsfFRp42 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_1");
            int iZDWsfFRp43 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_2");
            int iZDWsfFRp44 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_1");
            int iZDWsfFRp45 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_2");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                Double dValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(iZDWsfFRp3));
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp4));
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5);
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                Integer numValueOf2 = lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp9));
                String strXtQACAHT7 = lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10);
                String strXtQACAHT8 = lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11);
                Integer numValueOf3 = lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp12));
                Integer numValueOf4 = lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp13));
                if (numValueOf4 == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf4.intValue() != 0);
                }
                Long lValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp14));
                int i14 = iZDWsfFRp15;
                long j10 = lNd998wIqeJCB.getLong(i14);
                int i15 = iZDWsfFRp16;
                String strXtQACAHT9 = lNd998wIqeJCB.isNull(i15) ? null : lNd998wIqeJCB.xtQACAHT(i15);
                int i16 = iZDWsfFRp17;
                String strXtQACAHT10 = lNd998wIqeJCB.isNull(i16) ? null : lNd998wIqeJCB.xtQACAHT(i16);
                iZDWsfFRp17 = i16;
                int i17 = iZDWsfFRp18;
                String strXtQACAHT11 = lNd998wIqeJCB.isNull(i17) ? null : lNd998wIqeJCB.xtQACAHT(i17);
                iZDWsfFRp18 = i17;
                int i18 = iZDWsfFRp19;
                String strXtQACAHT12 = lNd998wIqeJCB.isNull(i18) ? null : lNd998wIqeJCB.xtQACAHT(i18);
                iZDWsfFRp19 = i18;
                int i19 = iZDWsfFRp20;
                String strXtQACAHT13 = lNd998wIqeJCB.isNull(i19) ? null : lNd998wIqeJCB.xtQACAHT(i19);
                iZDWsfFRp20 = i19;
                int i20 = iZDWsfFRp21;
                Integer numValueOf5 = lNd998wIqeJCB.isNull(i20) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i20));
                if (numValueOf5 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf5.intValue() != 0);
                }
                int i21 = iZDWsfFRp22;
                String strXtQACAHT14 = lNd998wIqeJCB.isNull(i21) ? null : lNd998wIqeJCB.xtQACAHT(i21);
                int i22 = iZDWsfFRp23;
                String strXtQACAHT15 = lNd998wIqeJCB.isNull(i22) ? null : lNd998wIqeJCB.xtQACAHT(i22);
                int i23 = iZDWsfFRp24;
                String strXtQACAHT16 = lNd998wIqeJCB.isNull(i23) ? null : lNd998wIqeJCB.xtQACAHT(i23);
                iZDWsfFRp24 = i23;
                int i24 = iZDWsfFRp25;
                Integer numValueOf6 = lNd998wIqeJCB.isNull(i24) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i24));
                int i25 = iZDWsfFRp26;
                Integer numValueOf7 = lNd998wIqeJCB.isNull(i25) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i25));
                if (numValueOf7 == null) {
                    boolValueOf3 = null;
                } else {
                    boolValueOf3 = Boolean.valueOf(numValueOf7.intValue() != 0);
                }
                int i26 = iZDWsfFRp27;
                int i27 = (int) lNd998wIqeJCB.getLong(i26);
                int i28 = iZDWsfFRp28;
                int i29 = (int) lNd998wIqeJCB.getLong(i28);
                int i30 = iZDWsfFRp29;
                Integer numValueOf8 = lNd998wIqeJCB.isNull(i30) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i30));
                int i31 = iZDWsfFRp30;
                String strXtQACAHT17 = lNd998wIqeJCB.isNull(i31) ? null : lNd998wIqeJCB.xtQACAHT(i31);
                iZDWsfFRp31 = iZDWsfFRp31;
                String strXtQACAHT18 = lNd998wIqeJCB.isNull(iZDWsfFRp31) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp31);
                iZDWsfFRp30 = i31;
                int i32 = iZDWsfFRp32;
                String strXtQACAHT19 = lNd998wIqeJCB.isNull(i32) ? null : lNd998wIqeJCB.xtQACAHT(i32);
                iZDWsfFRp32 = i32;
                int i33 = iZDWsfFRp33;
                String strXtQACAHT20 = lNd998wIqeJCB.isNull(i33) ? null : lNd998wIqeJCB.xtQACAHT(i33);
                iZDWsfFRp33 = i33;
                int i34 = iZDWsfFRp34;
                String strXtQACAHT21 = lNd998wIqeJCB.isNull(i34) ? null : lNd998wIqeJCB.xtQACAHT(i34);
                iZDWsfFRp34 = i34;
                int i35 = iZDWsfFRp35;
                Integer numValueOf9 = lNd998wIqeJCB.isNull(i35) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i35));
                iZDWsfFRp36 = iZDWsfFRp36;
                String strXtQACAHT22 = lNd998wIqeJCB.isNull(iZDWsfFRp36) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp36);
                iZDWsfFRp37 = iZDWsfFRp37;
                String strXtQACAHT23 = lNd998wIqeJCB.isNull(iZDWsfFRp37) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp37);
                iZDWsfFRp35 = i35;
                int i36 = iZDWsfFRp38;
                Integer numValueOf10 = lNd998wIqeJCB.isNull(i36) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i36));
                if (numValueOf10 == null) {
                    boolValueOf4 = null;
                } else {
                    boolValueOf4 = Boolean.valueOf(numValueOf10.intValue() != 0);
                }
                iZDWsfFRp39 = iZDWsfFRp39;
                Integer numValueOf11 = lNd998wIqeJCB.isNull(iZDWsfFRp39) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp39));
                if (numValueOf11 == null) {
                    boolValueOf5 = null;
                } else {
                    boolValueOf5 = Boolean.valueOf(numValueOf11.intValue() != 0);
                }
                iZDWsfFRp40 = iZDWsfFRp40;
                Integer numValueOf12 = lNd998wIqeJCB.isNull(iZDWsfFRp40) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp40));
                int i37 = iZDWsfFRp41;
                Integer numValueOf13 = lNd998wIqeJCB.isNull(i37) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i37));
                int i38 = iZDWsfFRp42;
                Long lValueOf2 = lNd998wIqeJCB.isNull(i38) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i38));
                int i39 = iZDWsfFRp43;
                Long lValueOf3 = lNd998wIqeJCB.isNull(i39) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i39));
                iZDWsfFRp41 = i37;
                int i40 = iZDWsfFRp44;
                String strXtQACAHT24 = lNd998wIqeJCB.isNull(i40) ? null : lNd998wIqeJCB.xtQACAHT(i40);
                iZDWsfFRp44 = i40;
                int i41 = iZDWsfFRp45;
                lNd998w = lNd998wIqeJCB;
                try {
                    arrayList.add(new ROakya(strXtQACAHT, strXtQACAHT2, dValueOf, numValueOf, strXtQACAHT3, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, numValueOf2, strXtQACAHT7, strXtQACAHT8, numValueOf3, boolValueOf, lValueOf, j10, strXtQACAHT9, strXtQACAHT10, strXtQACAHT11, strXtQACAHT12, strXtQACAHT13, boolValueOf2, strXtQACAHT14, strXtQACAHT15, strXtQACAHT16, numValueOf6, boolValueOf3, i27, i29, numValueOf8, strXtQACAHT17, strXtQACAHT18, strXtQACAHT19, strXtQACAHT20, strXtQACAHT21, numValueOf9, strXtQACAHT22, strXtQACAHT23, boolValueOf4, boolValueOf5, numValueOf12, numValueOf13, lValueOf2, lValueOf3, strXtQACAHT24, lNd998wIqeJCB.isNull(i41) ? null : lNd998wIqeJCB.xtQACAHT(i41)));
                    iZDWsfFRp38 = i36;
                    iZDWsfFRp4 = iZDWsfFRp4;
                    iZDWsfFRp26 = i25;
                    iZDWsfFRp27 = i26;
                    iZDWsfFRp28 = i28;
                    iZDWsfFRp29 = i30;
                    iZDWsfFRp15 = i14;
                    iZDWsfFRp45 = i41;
                    iZDWsfFRp43 = i39;
                    lNd998wIqeJCB = lNd998w;
                    iZDWsfFRp = iZDWsfFRp;
                    iZDWsfFRp16 = i15;
                    iZDWsfFRp3 = iZDWsfFRp3;
                    iZDWsfFRp42 = i38;
                    iZDWsfFRp21 = i20;
                    iZDWsfFRp22 = i21;
                    iZDWsfFRp23 = i22;
                    iZDWsfFRp2 = iZDWsfFRp2;
                    iZDWsfFRp25 = i24;
                } catch (Throwable th2) {
                    th = th2;
                    lNd998w.close();
                    throw th;
                }
            }
            lNd998wIqeJCB.close();
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
            lNd998w = lNd998wIqeJCB;
        }
    }

    public static /* synthetic */ TotalExpenses asrpyB(long j10, long j11, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("\n        SELECT\n        SUM(CASE WHEN txnIndicator = 1 THEN amount ELSE 0 END) AS totalReceived,\n        SUM(CASE WHEN txnIndicator = 2 THEN amount ELSE 0 END) AS totalSent,\n        COUNT(CASE WHEN txnIndicator = 1 THEN 1 END) AS receivedCount,\n        COUNT(CASE WHEN txnIndicator = 2 THEN 1 END) AS sentCount\n        FROM UthListingEntity\n        WHERE txnDate BETWEEN ? AND ?\n        AND statusKey = 2\n        AND isHiddenTxn != 1;\n    ");
        try {
            lNd998wIqeJCB.sMxPLer(1, j10);
            lNd998wIqeJCB.sMxPLer(2, j11);
            TotalExpenses totalExpenses = null;
            Integer numValueOf = null;
            if (lNd998wIqeJCB.iQJlO()) {
                Double dValueOf = lNd998wIqeJCB.isNull(0) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(0));
                Double dValueOf2 = lNd998wIqeJCB.isNull(1) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(1));
                Integer numValueOf2 = lNd998wIqeJCB.isNull(2) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(2));
                if (!lNd998wIqeJCB.isNull(3)) {
                    numValueOf = Integer.valueOf((int) lNd998wIqeJCB.getLong(3));
                }
                totalExpenses = new TotalExpenses(dValueOf, dValueOf2, numValueOf2, numValueOf);
            }
            return totalExpenses;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Integer ax4dV(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("\n        SELECT COUNT(*)\n        FROM UthListingEntity\n        WHERE verticalId != 'TPAP_PASSBOOK' AND statusKey = 3 COLLATE NOCASE\n    ");
        try {
            Integer numValueOf = null;
            if (lNd998wIqeJCB.iQJlO() && !lNd998wIqeJCB.isNull(0)) {
                numValueOf = Integer.valueOf((int) lNd998wIqeJCB.getLong(0));
            }
            return numValueOf;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Long bJd1xA(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT MAX(txnDate) FROM UthListingEntity");
        try {
            Long lValueOf = null;
            if (lNd998wIqeJCB.iQJlO() && !lNd998wIqeJCB.isNull(0)) {
                lValueOf = Long.valueOf(lNd998wIqeJCB.getLong(0));
            }
            return lValueOf;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ List bYzRfh(String str, int i10, Integer num, long j10, List list, int i11, int i12, subv8.AAnYcst aAnYcst) throws Throwable {
        subv8.LNd998w lNd998w;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB(str);
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            if (num == null) {
                lNd998wIqeJCB.eImdmIyv(2);
            } else {
                lNd998wIqeJCB.sMxPLer(2, num.intValue());
            }
            lNd998wIqeJCB.sMxPLer(3, j10);
            Iterator it2 = list.iterator();
            int i13 = 4;
            while (it2.hasNext()) {
                Integer num2 = (Integer) it2.next();
                if (num2 == null) {
                    lNd998wIqeJCB.eImdmIyv(i13);
                } else {
                    lNd998wIqeJCB.sMxPLer(i13, num2.intValue());
                }
                i13++;
            }
            lNd998wIqeJCB.sMxPLer(i11 + 4, i12);
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnId");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sourceTxnId");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "amount");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnIndicator");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "identifier");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "countryCode");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mobileNumber");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "secondPartyInfo");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "statusKey");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "narration");
            int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TxnTagBottomSheetV3.STREAM_SOURCE);
            int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p524r4.HicDZW.KEY_TXN_CATEGORY);
            int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "maskAmount");
            int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "docUpdatedDate");
            int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnDate");
            int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "ctasMap");
            int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnActionLabel");
            int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "userInstrumentInfo");
            int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "searchableStrings");
            int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnTag");
            int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isHiddenTxn");
            int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "remarks");
            int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "errorCode");
            int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "repeatPaymentUrl");
            int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnType");
            int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isSelfTransfer");
            int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnMode");
            int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dedupeCategory");
            int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localTxnValidity");
            int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "transactionInstrument");
            int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "firstPartyInfo");
            int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "message");
            int iZDWsfFRp33 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
            int iZDWsfFRp34 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData");
            int iZDWsfFRp35 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "instrumentResId");
            int iZDWsfFRp36 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_1");
            int iZDWsfFRp37 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_2");
            int iZDWsfFRp38 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_1");
            int iZDWsfFRp39 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_2");
            int iZDWsfFRp40 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_1");
            int iZDWsfFRp41 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_2");
            int iZDWsfFRp42 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_1");
            int iZDWsfFRp43 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_2");
            int iZDWsfFRp44 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_1");
            int iZDWsfFRp45 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_2");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                Double dValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(iZDWsfFRp3));
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp4));
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5);
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                Integer numValueOf2 = lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp9));
                String strXtQACAHT7 = lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10);
                String strXtQACAHT8 = lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11);
                Integer numValueOf3 = lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp12));
                Integer numValueOf4 = lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp13));
                if (numValueOf4 == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf4.intValue() != 0);
                }
                Long lValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp14));
                int i14 = iZDWsfFRp15;
                long j11 = lNd998wIqeJCB.getLong(i14);
                int i15 = iZDWsfFRp16;
                String strXtQACAHT9 = lNd998wIqeJCB.isNull(i15) ? null : lNd998wIqeJCB.xtQACAHT(i15);
                int i16 = iZDWsfFRp17;
                String strXtQACAHT10 = lNd998wIqeJCB.isNull(i16) ? null : lNd998wIqeJCB.xtQACAHT(i16);
                iZDWsfFRp17 = i16;
                int i17 = iZDWsfFRp18;
                String strXtQACAHT11 = lNd998wIqeJCB.isNull(i17) ? null : lNd998wIqeJCB.xtQACAHT(i17);
                iZDWsfFRp18 = i17;
                int i18 = iZDWsfFRp19;
                String strXtQACAHT12 = lNd998wIqeJCB.isNull(i18) ? null : lNd998wIqeJCB.xtQACAHT(i18);
                iZDWsfFRp19 = i18;
                int i19 = iZDWsfFRp20;
                String strXtQACAHT13 = lNd998wIqeJCB.isNull(i19) ? null : lNd998wIqeJCB.xtQACAHT(i19);
                iZDWsfFRp20 = i19;
                int i20 = iZDWsfFRp21;
                Integer numValueOf5 = lNd998wIqeJCB.isNull(i20) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i20));
                if (numValueOf5 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf5.intValue() != 0);
                }
                iZDWsfFRp22 = iZDWsfFRp22;
                String strXtQACAHT14 = lNd998wIqeJCB.isNull(iZDWsfFRp22) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp22);
                int i21 = iZDWsfFRp23;
                String strXtQACAHT15 = lNd998wIqeJCB.isNull(i21) ? null : lNd998wIqeJCB.xtQACAHT(i21);
                int i22 = iZDWsfFRp24;
                String strXtQACAHT16 = lNd998wIqeJCB.isNull(i22) ? null : lNd998wIqeJCB.xtQACAHT(i22);
                iZDWsfFRp24 = i22;
                int i23 = iZDWsfFRp25;
                Integer numValueOf6 = lNd998wIqeJCB.isNull(i23) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i23));
                int i24 = iZDWsfFRp26;
                Integer numValueOf7 = lNd998wIqeJCB.isNull(i24) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i24));
                if (numValueOf7 == null) {
                    boolValueOf3 = null;
                } else {
                    boolValueOf3 = Boolean.valueOf(numValueOf7.intValue() != 0);
                }
                int i25 = iZDWsfFRp27;
                int i26 = (int) lNd998wIqeJCB.getLong(i25);
                int i27 = iZDWsfFRp28;
                int i28 = (int) lNd998wIqeJCB.getLong(i27);
                int i29 = iZDWsfFRp29;
                Integer numValueOf8 = lNd998wIqeJCB.isNull(i29) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i29));
                int i30 = iZDWsfFRp30;
                String strXtQACAHT17 = lNd998wIqeJCB.isNull(i30) ? null : lNd998wIqeJCB.xtQACAHT(i30);
                iZDWsfFRp31 = iZDWsfFRp31;
                String strXtQACAHT18 = lNd998wIqeJCB.isNull(iZDWsfFRp31) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp31);
                iZDWsfFRp30 = i30;
                int i31 = iZDWsfFRp32;
                String strXtQACAHT19 = lNd998wIqeJCB.isNull(i31) ? null : lNd998wIqeJCB.xtQACAHT(i31);
                iZDWsfFRp32 = i31;
                int i32 = iZDWsfFRp33;
                String strXtQACAHT20 = lNd998wIqeJCB.isNull(i32) ? null : lNd998wIqeJCB.xtQACAHT(i32);
                iZDWsfFRp33 = i32;
                int i33 = iZDWsfFRp34;
                String strXtQACAHT21 = lNd998wIqeJCB.isNull(i33) ? null : lNd998wIqeJCB.xtQACAHT(i33);
                iZDWsfFRp34 = i33;
                int i34 = iZDWsfFRp35;
                Integer numValueOf9 = lNd998wIqeJCB.isNull(i34) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i34));
                iZDWsfFRp36 = iZDWsfFRp36;
                String strXtQACAHT22 = lNd998wIqeJCB.isNull(iZDWsfFRp36) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp36);
                iZDWsfFRp37 = iZDWsfFRp37;
                String strXtQACAHT23 = lNd998wIqeJCB.isNull(iZDWsfFRp37) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp37);
                iZDWsfFRp35 = i34;
                int i35 = iZDWsfFRp38;
                Integer numValueOf10 = lNd998wIqeJCB.isNull(i35) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i35));
                if (numValueOf10 == null) {
                    boolValueOf4 = null;
                } else {
                    boolValueOf4 = Boolean.valueOf(numValueOf10.intValue() != 0);
                }
                iZDWsfFRp39 = iZDWsfFRp39;
                Integer numValueOf11 = lNd998wIqeJCB.isNull(iZDWsfFRp39) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp39));
                if (numValueOf11 == null) {
                    boolValueOf5 = null;
                } else {
                    boolValueOf5 = Boolean.valueOf(numValueOf11.intValue() != 0);
                }
                iZDWsfFRp40 = iZDWsfFRp40;
                Integer numValueOf12 = lNd998wIqeJCB.isNull(iZDWsfFRp40) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp40));
                int i36 = iZDWsfFRp41;
                Integer numValueOf13 = lNd998wIqeJCB.isNull(i36) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i36));
                int i37 = iZDWsfFRp42;
                Long lValueOf2 = lNd998wIqeJCB.isNull(i37) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i37));
                int i38 = iZDWsfFRp43;
                Long lValueOf3 = lNd998wIqeJCB.isNull(i38) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i38));
                iZDWsfFRp41 = i36;
                int i39 = iZDWsfFRp44;
                String strXtQACAHT24 = lNd998wIqeJCB.isNull(i39) ? null : lNd998wIqeJCB.xtQACAHT(i39);
                iZDWsfFRp44 = i39;
                int i40 = iZDWsfFRp45;
                lNd998w = lNd998wIqeJCB;
                try {
                    arrayList.add(new ROakya(strXtQACAHT, strXtQACAHT2, dValueOf, numValueOf, strXtQACAHT3, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, numValueOf2, strXtQACAHT7, strXtQACAHT8, numValueOf3, boolValueOf, lValueOf, j11, strXtQACAHT9, strXtQACAHT10, strXtQACAHT11, strXtQACAHT12, strXtQACAHT13, boolValueOf2, strXtQACAHT14, strXtQACAHT15, strXtQACAHT16, numValueOf6, boolValueOf3, i26, i28, numValueOf8, strXtQACAHT17, strXtQACAHT18, strXtQACAHT19, strXtQACAHT20, strXtQACAHT21, numValueOf9, strXtQACAHT22, strXtQACAHT23, boolValueOf4, boolValueOf5, numValueOf12, numValueOf13, lValueOf2, lValueOf3, strXtQACAHT24, lNd998wIqeJCB.isNull(i40) ? null : lNd998wIqeJCB.xtQACAHT(i40)));
                    iZDWsfFRp38 = i35;
                    iZDWsfFRp4 = iZDWsfFRp4;
                    iZDWsfFRp26 = i24;
                    iZDWsfFRp27 = i25;
                    iZDWsfFRp28 = i27;
                    iZDWsfFRp29 = i29;
                    iZDWsfFRp15 = i14;
                    iZDWsfFRp45 = i40;
                    iZDWsfFRp43 = i38;
                    lNd998wIqeJCB = lNd998w;
                    iZDWsfFRp = iZDWsfFRp;
                    iZDWsfFRp16 = i15;
                    iZDWsfFRp3 = iZDWsfFRp3;
                    iZDWsfFRp42 = i37;
                    iZDWsfFRp21 = i20;
                    iZDWsfFRp23 = i21;
                    iZDWsfFRp2 = iZDWsfFRp2;
                    iZDWsfFRp25 = i23;
                } catch (Throwable th2) {
                    th = th2;
                    lNd998w.close();
                    throw th;
                }
            }
            lNd998wIqeJCB.close();
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
            lNd998w = lNd998wIqeJCB;
        }
    }

    public static /* synthetic */ List cNOKsX(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("\n        SELECT i.identifier, COUNT(i.identifier) as count FROM UthInstrumentEntity i\n        WHERE i.sourceTxnId IN (SELECT u.sourceTxnId FROM UthListingEntity u ORDER BY u.txnDate DESC LIMIT 100)\n        GROUP BY i.identifier ORDER BY count DESC LIMIT 3\n    ");
        try {
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                Integer numValueOf = null;
                String strXtQACAHT = lNd998wIqeJCB.isNull(0) ? null : lNd998wIqeJCB.xtQACAHT(0);
                if (!lNd998wIqeJCB.isNull(1)) {
                    numValueOf = Integer.valueOf((int) lNd998wIqeJCB.getLong(1));
                }
                arrayList.add(new IdentifierCount(strXtQACAHT, numValueOf));
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ List cSo0B(String str, List list, int i10, List list2, int i11, int i12, int i13, subv8.AAnYcst aAnYcst) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB(str);
        try {
            Iterator it2 = list.iterator();
            int i14 = 1;
            while (it2.hasNext()) {
                String str2 = (String) it2.next();
                if (str2 == null) {
                    lNd998wIqeJCB.eImdmIyv(i14);
                } else {
                    lNd998wIqeJCB.mdZSo(i14, str2);
                }
                i14++;
            }
            int i15 = i10 + 1;
            Iterator it3 = list2.iterator();
            int i16 = i15;
            while (it3.hasNext()) {
                String str3 = (String) it3.next();
                if (str3 == null) {
                    lNd998wIqeJCB.eImdmIyv(i16);
                } else {
                    lNd998wIqeJCB.mdZSo(i16, str3);
                }
                i16++;
            }
            lNd998wIqeJCB.sMxPLer(i15 + i11, i12);
            lNd998wIqeJCB.sMxPLer(i10 + 2 + i11, i13);
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnId");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sourceTxnId");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "amount");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnIndicator");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "identifier");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "countryCode");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mobileNumber");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "secondPartyInfo");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "statusKey");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "narration");
            int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TxnTagBottomSheetV3.STREAM_SOURCE);
            int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p524r4.HicDZW.KEY_TXN_CATEGORY);
            int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "maskAmount");
            int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "docUpdatedDate");
            int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnDate");
            int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "ctasMap");
            int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnActionLabel");
            int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "userInstrumentInfo");
            int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "searchableStrings");
            int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnTag");
            int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isHiddenTxn");
            int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "remarks");
            int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "errorCode");
            int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "repeatPaymentUrl");
            int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnType");
            int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isSelfTransfer");
            int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnMode");
            int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dedupeCategory");
            int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localTxnValidity");
            int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "transactionInstrument");
            int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "firstPartyInfo");
            int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "message");
            int iZDWsfFRp33 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
            int iZDWsfFRp34 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData");
            int iZDWsfFRp35 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "instrumentResId");
            int iZDWsfFRp36 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_1");
            int iZDWsfFRp37 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_2");
            int iZDWsfFRp38 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_1");
            int iZDWsfFRp39 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_2");
            int iZDWsfFRp40 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_1");
            int iZDWsfFRp41 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_2");
            int iZDWsfFRp42 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_1");
            int iZDWsfFRp43 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_2");
            int iZDWsfFRp44 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_1");
            int iZDWsfFRp45 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_2");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                Double dValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(iZDWsfFRp3));
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp4));
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5);
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                Integer numValueOf2 = lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp9));
                String strXtQACAHT7 = lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10);
                String strXtQACAHT8 = lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11);
                Integer numValueOf3 = lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp12));
                Integer numValueOf4 = lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp13));
                if (numValueOf4 == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf4.intValue() != 0);
                }
                Long lValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp14));
                int i17 = iZDWsfFRp15;
                long j10 = lNd998wIqeJCB.getLong(i17);
                int i18 = iZDWsfFRp16;
                String strXtQACAHT9 = lNd998wIqeJCB.isNull(i18) ? null : lNd998wIqeJCB.xtQACAHT(i18);
                int i19 = iZDWsfFRp;
                int i20 = iZDWsfFRp17;
                String strXtQACAHT10 = lNd998wIqeJCB.isNull(i20) ? null : lNd998wIqeJCB.xtQACAHT(i20);
                iZDWsfFRp17 = i20;
                int i21 = iZDWsfFRp18;
                String strXtQACAHT11 = lNd998wIqeJCB.isNull(i21) ? null : lNd998wIqeJCB.xtQACAHT(i21);
                iZDWsfFRp18 = i21;
                int i22 = iZDWsfFRp19;
                String strXtQACAHT12 = lNd998wIqeJCB.isNull(i22) ? null : lNd998wIqeJCB.xtQACAHT(i22);
                iZDWsfFRp19 = i22;
                int i23 = iZDWsfFRp20;
                String strXtQACAHT13 = lNd998wIqeJCB.isNull(i23) ? null : lNd998wIqeJCB.xtQACAHT(i23);
                iZDWsfFRp20 = i23;
                int i24 = iZDWsfFRp21;
                Integer numValueOf5 = lNd998wIqeJCB.isNull(i24) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i24));
                if (numValueOf5 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf5.intValue() != 0);
                }
                int i25 = iZDWsfFRp22;
                String strXtQACAHT14 = lNd998wIqeJCB.isNull(i25) ? null : lNd998wIqeJCB.xtQACAHT(i25);
                int i26 = iZDWsfFRp23;
                String strXtQACAHT15 = lNd998wIqeJCB.isNull(i26) ? null : lNd998wIqeJCB.xtQACAHT(i26);
                int i27 = iZDWsfFRp24;
                String strXtQACAHT16 = lNd998wIqeJCB.isNull(i27) ? null : lNd998wIqeJCB.xtQACAHT(i27);
                iZDWsfFRp24 = i27;
                int i28 = iZDWsfFRp25;
                Integer numValueOf6 = lNd998wIqeJCB.isNull(i28) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i28));
                int i29 = iZDWsfFRp26;
                Integer numValueOf7 = lNd998wIqeJCB.isNull(i29) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i29));
                if (numValueOf7 == null) {
                    boolValueOf3 = null;
                } else {
                    boolValueOf3 = Boolean.valueOf(numValueOf7.intValue() != 0);
                }
                int i30 = iZDWsfFRp27;
                int i31 = iZDWsfFRp5;
                int i32 = (int) lNd998wIqeJCB.getLong(i30);
                int i33 = iZDWsfFRp28;
                int i34 = (int) lNd998wIqeJCB.getLong(i33);
                int i35 = iZDWsfFRp29;
                Integer numValueOf8 = lNd998wIqeJCB.isNull(i35) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i35));
                int i36 = iZDWsfFRp30;
                String strXtQACAHT17 = lNd998wIqeJCB.isNull(i36) ? null : lNd998wIqeJCB.xtQACAHT(i36);
                int i37 = iZDWsfFRp31;
                String strXtQACAHT18 = lNd998wIqeJCB.isNull(i37) ? null : lNd998wIqeJCB.xtQACAHT(i37);
                int i38 = iZDWsfFRp32;
                String strXtQACAHT19 = lNd998wIqeJCB.isNull(i38) ? null : lNd998wIqeJCB.xtQACAHT(i38);
                iZDWsfFRp32 = i38;
                int i39 = iZDWsfFRp33;
                String strXtQACAHT20 = lNd998wIqeJCB.isNull(i39) ? null : lNd998wIqeJCB.xtQACAHT(i39);
                iZDWsfFRp33 = i39;
                int i40 = iZDWsfFRp34;
                String strXtQACAHT21 = lNd998wIqeJCB.isNull(i40) ? null : lNd998wIqeJCB.xtQACAHT(i40);
                iZDWsfFRp34 = i40;
                int i41 = iZDWsfFRp35;
                Integer numValueOf9 = lNd998wIqeJCB.isNull(i41) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i41));
                iZDWsfFRp36 = iZDWsfFRp36;
                String strXtQACAHT22 = lNd998wIqeJCB.isNull(iZDWsfFRp36) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp36);
                iZDWsfFRp37 = iZDWsfFRp37;
                String strXtQACAHT23 = lNd998wIqeJCB.isNull(iZDWsfFRp37) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp37);
                iZDWsfFRp35 = i41;
                int i42 = iZDWsfFRp38;
                Integer numValueOf10 = lNd998wIqeJCB.isNull(i42) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i42));
                if (numValueOf10 == null) {
                    boolValueOf4 = null;
                } else {
                    boolValueOf4 = Boolean.valueOf(numValueOf10.intValue() != 0);
                }
                int i43 = iZDWsfFRp39;
                Integer numValueOf11 = lNd998wIqeJCB.isNull(i43) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i43));
                if (numValueOf11 == null) {
                    boolValueOf5 = null;
                } else {
                    boolValueOf5 = Boolean.valueOf(numValueOf11.intValue() != 0);
                }
                iZDWsfFRp40 = iZDWsfFRp40;
                Integer numValueOf12 = lNd998wIqeJCB.isNull(iZDWsfFRp40) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp40));
                int i44 = iZDWsfFRp41;
                Integer numValueOf13 = lNd998wIqeJCB.isNull(i44) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i44));
                int i45 = iZDWsfFRp42;
                Long lValueOf2 = lNd998wIqeJCB.isNull(i45) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i45));
                int i46 = iZDWsfFRp43;
                Long lValueOf3 = lNd998wIqeJCB.isNull(i46) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i46));
                int i47 = iZDWsfFRp44;
                String strXtQACAHT24 = lNd998wIqeJCB.isNull(i47) ? null : lNd998wIqeJCB.xtQACAHT(i47);
                iZDWsfFRp44 = i47;
                int i48 = iZDWsfFRp45;
                iZDWsfFRp45 = i48;
                arrayList.add(new ROakya(strXtQACAHT, strXtQACAHT2, dValueOf, numValueOf, strXtQACAHT3, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, numValueOf2, strXtQACAHT7, strXtQACAHT8, numValueOf3, boolValueOf, lValueOf, j10, strXtQACAHT9, strXtQACAHT10, strXtQACAHT11, strXtQACAHT12, strXtQACAHT13, boolValueOf2, strXtQACAHT14, strXtQACAHT15, strXtQACAHT16, numValueOf6, boolValueOf3, i32, i34, numValueOf8, strXtQACAHT17, strXtQACAHT18, strXtQACAHT19, strXtQACAHT20, strXtQACAHT21, numValueOf9, strXtQACAHT22, strXtQACAHT23, boolValueOf4, boolValueOf5, numValueOf12, numValueOf13, lValueOf2, lValueOf3, strXtQACAHT24, lNd998wIqeJCB.isNull(i48) ? null : lNd998wIqeJCB.xtQACAHT(i48)));
                iZDWsfFRp = i19;
                iZDWsfFRp15 = i17;
                iZDWsfFRp42 = i45;
                iZDWsfFRp43 = i46;
                iZDWsfFRp21 = i24;
                iZDWsfFRp22 = i25;
                iZDWsfFRp23 = i26;
                iZDWsfFRp25 = i28;
                iZDWsfFRp30 = i36;
                iZDWsfFRp38 = i42;
                iZDWsfFRp2 = iZDWsfFRp2;
                iZDWsfFRp3 = iZDWsfFRp3;
                iZDWsfFRp16 = i18;
                iZDWsfFRp41 = i44;
                iZDWsfFRp4 = iZDWsfFRp4;
                iZDWsfFRp26 = i29;
                iZDWsfFRp28 = i33;
                iZDWsfFRp29 = i35;
                iZDWsfFRp31 = i37;
                iZDWsfFRp39 = i43;
                iZDWsfFRp5 = i31;
                iZDWsfFRp27 = i30;
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Integer cn2fu(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("DELETE FROM UthListingEntity WHERE verticalId != 'TPAP_PASSBOOK'");
        try {
            lNd998wIqeJCB.iQJlO();
            return Integer.valueOf(androidx.room.util.Bv3FS.aXYSYCVY(aAnYcst));
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Integer e0iijGfH(int i10, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("\n        DELETE FROM UthListingEntity WHERE txnDate NOT IN (SELECT txnDate FROM UthListingEntity ORDER BY txnDate DESC\n        LIMIT ?)\n        ");
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            lNd998wIqeJCB.iQJlO();
            return Integer.valueOf(androidx.room.util.Bv3FS.aXYSYCVY(aAnYcst));
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ List e13FQ6(int i10, Integer num, long j10, int i11, subv8.AAnYcst aAnYcst) throws Throwable {
        subv8.LNd998w lNd998w;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("\n        SELECT * FROM UthListingEntity where sourceTxnId IN (SELECT sourceTxnId FROM UthInstrumentEntity WHERE\n        instrumentType = ? AND subInstrumentType IS ?) AND txnDate >= ?\n        ORDER BY txnDate DESC LIMIT ?\n        ");
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            if (num == null) {
                lNd998wIqeJCB.eImdmIyv(2);
            } else {
                lNd998wIqeJCB.sMxPLer(2, num.intValue());
            }
            lNd998wIqeJCB.sMxPLer(3, j10);
            lNd998wIqeJCB.sMxPLer(4, i11);
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnId");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sourceTxnId");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "amount");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnIndicator");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "identifier");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "countryCode");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mobileNumber");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "secondPartyInfo");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "statusKey");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "narration");
            int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TxnTagBottomSheetV3.STREAM_SOURCE);
            int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p524r4.HicDZW.KEY_TXN_CATEGORY);
            int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "maskAmount");
            int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "docUpdatedDate");
            int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnDate");
            int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "ctasMap");
            int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnActionLabel");
            int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "userInstrumentInfo");
            int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "searchableStrings");
            int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnTag");
            int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isHiddenTxn");
            int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "remarks");
            int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "errorCode");
            int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "repeatPaymentUrl");
            int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnType");
            int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isSelfTransfer");
            int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnMode");
            int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dedupeCategory");
            int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localTxnValidity");
            int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "transactionInstrument");
            int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "firstPartyInfo");
            int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "message");
            int iZDWsfFRp33 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
            int iZDWsfFRp34 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData");
            int iZDWsfFRp35 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "instrumentResId");
            int iZDWsfFRp36 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_1");
            int iZDWsfFRp37 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_2");
            int iZDWsfFRp38 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_1");
            int iZDWsfFRp39 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_2");
            int iZDWsfFRp40 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_1");
            int iZDWsfFRp41 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_2");
            int iZDWsfFRp42 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_1");
            int iZDWsfFRp43 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_2");
            int iZDWsfFRp44 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_1");
            int iZDWsfFRp45 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_2");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                Double dValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(iZDWsfFRp3));
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp4));
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5);
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                Integer numValueOf2 = lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp9));
                String strXtQACAHT7 = lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10);
                String strXtQACAHT8 = lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11);
                Integer numValueOf3 = lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp12));
                Integer numValueOf4 = lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp13));
                if (numValueOf4 == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf4.intValue() != 0);
                }
                Long lValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp14));
                int i12 = iZDWsfFRp15;
                long j11 = lNd998wIqeJCB.getLong(i12);
                int i13 = iZDWsfFRp16;
                String strXtQACAHT9 = lNd998wIqeJCB.isNull(i13) ? null : lNd998wIqeJCB.xtQACAHT(i13);
                int i14 = iZDWsfFRp17;
                String strXtQACAHT10 = lNd998wIqeJCB.isNull(i14) ? null : lNd998wIqeJCB.xtQACAHT(i14);
                iZDWsfFRp17 = i14;
                int i15 = iZDWsfFRp18;
                String strXtQACAHT11 = lNd998wIqeJCB.isNull(i15) ? null : lNd998wIqeJCB.xtQACAHT(i15);
                iZDWsfFRp18 = i15;
                int i16 = iZDWsfFRp19;
                String strXtQACAHT12 = lNd998wIqeJCB.isNull(i16) ? null : lNd998wIqeJCB.xtQACAHT(i16);
                iZDWsfFRp19 = i16;
                int i17 = iZDWsfFRp20;
                String strXtQACAHT13 = lNd998wIqeJCB.isNull(i17) ? null : lNd998wIqeJCB.xtQACAHT(i17);
                iZDWsfFRp20 = i17;
                int i18 = iZDWsfFRp21;
                Integer numValueOf5 = lNd998wIqeJCB.isNull(i18) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i18));
                if (numValueOf5 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf5.intValue() != 0);
                }
                int i19 = iZDWsfFRp22;
                String strXtQACAHT14 = lNd998wIqeJCB.isNull(i19) ? null : lNd998wIqeJCB.xtQACAHT(i19);
                int i20 = iZDWsfFRp23;
                String strXtQACAHT15 = lNd998wIqeJCB.isNull(i20) ? null : lNd998wIqeJCB.xtQACAHT(i20);
                int i21 = iZDWsfFRp24;
                String strXtQACAHT16 = lNd998wIqeJCB.isNull(i21) ? null : lNd998wIqeJCB.xtQACAHT(i21);
                iZDWsfFRp24 = i21;
                int i22 = iZDWsfFRp25;
                Integer numValueOf6 = lNd998wIqeJCB.isNull(i22) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i22));
                int i23 = iZDWsfFRp26;
                Integer numValueOf7 = lNd998wIqeJCB.isNull(i23) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i23));
                if (numValueOf7 == null) {
                    boolValueOf3 = null;
                } else {
                    boolValueOf3 = Boolean.valueOf(numValueOf7.intValue() != 0);
                }
                int i24 = iZDWsfFRp27;
                int i25 = (int) lNd998wIqeJCB.getLong(i24);
                int i26 = iZDWsfFRp28;
                int i27 = (int) lNd998wIqeJCB.getLong(i26);
                int i28 = iZDWsfFRp29;
                Integer numValueOf8 = lNd998wIqeJCB.isNull(i28) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i28));
                int i29 = iZDWsfFRp30;
                String strXtQACAHT17 = lNd998wIqeJCB.isNull(i29) ? null : lNd998wIqeJCB.xtQACAHT(i29);
                iZDWsfFRp31 = iZDWsfFRp31;
                String strXtQACAHT18 = lNd998wIqeJCB.isNull(iZDWsfFRp31) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp31);
                iZDWsfFRp30 = i29;
                int i30 = iZDWsfFRp32;
                String strXtQACAHT19 = lNd998wIqeJCB.isNull(i30) ? null : lNd998wIqeJCB.xtQACAHT(i30);
                iZDWsfFRp32 = i30;
                int i31 = iZDWsfFRp33;
                String strXtQACAHT20 = lNd998wIqeJCB.isNull(i31) ? null : lNd998wIqeJCB.xtQACAHT(i31);
                iZDWsfFRp33 = i31;
                int i32 = iZDWsfFRp34;
                String strXtQACAHT21 = lNd998wIqeJCB.isNull(i32) ? null : lNd998wIqeJCB.xtQACAHT(i32);
                iZDWsfFRp34 = i32;
                int i33 = iZDWsfFRp35;
                Integer numValueOf9 = lNd998wIqeJCB.isNull(i33) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i33));
                iZDWsfFRp36 = iZDWsfFRp36;
                String strXtQACAHT22 = lNd998wIqeJCB.isNull(iZDWsfFRp36) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp36);
                iZDWsfFRp37 = iZDWsfFRp37;
                String strXtQACAHT23 = lNd998wIqeJCB.isNull(iZDWsfFRp37) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp37);
                iZDWsfFRp35 = i33;
                int i34 = iZDWsfFRp38;
                Integer numValueOf10 = lNd998wIqeJCB.isNull(i34) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i34));
                if (numValueOf10 == null) {
                    boolValueOf4 = null;
                } else {
                    boolValueOf4 = Boolean.valueOf(numValueOf10.intValue() != 0);
                }
                iZDWsfFRp39 = iZDWsfFRp39;
                Integer numValueOf11 = lNd998wIqeJCB.isNull(iZDWsfFRp39) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp39));
                if (numValueOf11 == null) {
                    boolValueOf5 = null;
                } else {
                    boolValueOf5 = Boolean.valueOf(numValueOf11.intValue() != 0);
                }
                iZDWsfFRp40 = iZDWsfFRp40;
                Integer numValueOf12 = lNd998wIqeJCB.isNull(iZDWsfFRp40) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp40));
                int i35 = iZDWsfFRp41;
                Integer numValueOf13 = lNd998wIqeJCB.isNull(i35) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i35));
                int i36 = iZDWsfFRp42;
                Long lValueOf2 = lNd998wIqeJCB.isNull(i36) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i36));
                int i37 = iZDWsfFRp43;
                Long lValueOf3 = lNd998wIqeJCB.isNull(i37) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i37));
                iZDWsfFRp41 = i35;
                int i38 = iZDWsfFRp44;
                String strXtQACAHT24 = lNd998wIqeJCB.isNull(i38) ? null : lNd998wIqeJCB.xtQACAHT(i38);
                iZDWsfFRp44 = i38;
                int i39 = iZDWsfFRp45;
                lNd998w = lNd998wIqeJCB;
                try {
                    arrayList.add(new ROakya(strXtQACAHT, strXtQACAHT2, dValueOf, numValueOf, strXtQACAHT3, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, numValueOf2, strXtQACAHT7, strXtQACAHT8, numValueOf3, boolValueOf, lValueOf, j11, strXtQACAHT9, strXtQACAHT10, strXtQACAHT11, strXtQACAHT12, strXtQACAHT13, boolValueOf2, strXtQACAHT14, strXtQACAHT15, strXtQACAHT16, numValueOf6, boolValueOf3, i25, i27, numValueOf8, strXtQACAHT17, strXtQACAHT18, strXtQACAHT19, strXtQACAHT20, strXtQACAHT21, numValueOf9, strXtQACAHT22, strXtQACAHT23, boolValueOf4, boolValueOf5, numValueOf12, numValueOf13, lValueOf2, lValueOf3, strXtQACAHT24, lNd998wIqeJCB.isNull(i39) ? null : lNd998wIqeJCB.xtQACAHT(i39)));
                    iZDWsfFRp38 = i34;
                    iZDWsfFRp4 = iZDWsfFRp4;
                    iZDWsfFRp26 = i23;
                    iZDWsfFRp27 = i24;
                    iZDWsfFRp28 = i26;
                    iZDWsfFRp29 = i28;
                    iZDWsfFRp15 = i12;
                    iZDWsfFRp45 = i39;
                    iZDWsfFRp43 = i37;
                    iZDWsfFRp3 = iZDWsfFRp3;
                    iZDWsfFRp21 = i18;
                    iZDWsfFRp22 = i19;
                    iZDWsfFRp23 = i20;
                    lNd998wIqeJCB = lNd998w;
                    iZDWsfFRp = iZDWsfFRp;
                    iZDWsfFRp16 = i13;
                    iZDWsfFRp25 = i22;
                    iZDWsfFRp42 = i36;
                    iZDWsfFRp2 = iZDWsfFRp2;
                } catch (Throwable th2) {
                    th = th2;
                    lNd998w.close();
                    throw th;
                }
            }
            lNd998wIqeJCB.close();
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
            lNd998w = lNd998wIqeJCB;
        }
    }

    public static /* synthetic */ Integer elpzZmY(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT COUNT(*) FROM UthListingEntity");
        try {
            Integer numValueOf = null;
            if (lNd998wIqeJCB.iQJlO() && !lNd998wIqeJCB.isNull(0)) {
                numValueOf = Integer.valueOf((int) lNd998wIqeJCB.getLong(0));
            }
            return numValueOf;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ String fDw2PHn(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("\n        SELECT sourceTxnId\n        FROM UthListingEntity\n        WHERE verticalId != 'TPAP_PASSBOOK' AND statusKey = 3 COLLATE NOCASE\n        ORDER BY txnDate DESC\n        LIMIT 1\n    ");
        try {
            String strXtQACAHT = null;
            if (lNd998wIqeJCB.iQJlO() && !lNd998wIqeJCB.isNull(0)) {
                strXtQACAHT = lNd998wIqeJCB.xtQACAHT(0);
            }
            return strXtQACAHT;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ ROakya fJF5ikJ(subv8.AAnYcst aAnYcst) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM UthListingEntity WHERE txnDate = (SELECT MIN(txnDate) FROM UthListingEntity)");
        try {
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnId");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sourceTxnId");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "amount");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnIndicator");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "identifier");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "countryCode");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mobileNumber");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "secondPartyInfo");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "statusKey");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "narration");
            int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TxnTagBottomSheetV3.STREAM_SOURCE);
            int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p524r4.HicDZW.KEY_TXN_CATEGORY);
            int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "maskAmount");
            int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "docUpdatedDate");
            int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnDate");
            int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "ctasMap");
            int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnActionLabel");
            int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "userInstrumentInfo");
            int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "searchableStrings");
            int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnTag");
            int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isHiddenTxn");
            int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "remarks");
            int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "errorCode");
            int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "repeatPaymentUrl");
            int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnType");
            int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isSelfTransfer");
            int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnMode");
            int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dedupeCategory");
            int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localTxnValidity");
            int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "transactionInstrument");
            int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "firstPartyInfo");
            int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "message");
            int iZDWsfFRp33 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
            int iZDWsfFRp34 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData");
            int iZDWsfFRp35 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "instrumentResId");
            int iZDWsfFRp36 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_1");
            int iZDWsfFRp37 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_2");
            int iZDWsfFRp38 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_1");
            int iZDWsfFRp39 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_2");
            int iZDWsfFRp40 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_1");
            int iZDWsfFRp41 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_2");
            int iZDWsfFRp42 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_1");
            int iZDWsfFRp43 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_2");
            int iZDWsfFRp44 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_1");
            int iZDWsfFRp45 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_2");
            ROakya rOakya = null;
            if (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                Double dValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(iZDWsfFRp3));
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp4));
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5);
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                Integer numValueOf2 = lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp9));
                String strXtQACAHT7 = lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10);
                String strXtQACAHT8 = lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11);
                Integer numValueOf3 = lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp12));
                Integer numValueOf4 = lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp13));
                if (numValueOf4 == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf4.intValue() != 0);
                }
                Long lValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp14));
                long j10 = lNd998wIqeJCB.getLong(iZDWsfFRp15);
                String strXtQACAHT9 = lNd998wIqeJCB.isNull(iZDWsfFRp16) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp16);
                String strXtQACAHT10 = lNd998wIqeJCB.isNull(iZDWsfFRp17) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp17);
                String strXtQACAHT11 = lNd998wIqeJCB.isNull(iZDWsfFRp18) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp18);
                String strXtQACAHT12 = lNd998wIqeJCB.isNull(iZDWsfFRp19) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp19);
                String strXtQACAHT13 = lNd998wIqeJCB.isNull(iZDWsfFRp20) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp20);
                Integer numValueOf5 = lNd998wIqeJCB.isNull(iZDWsfFRp21) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp21));
                if (numValueOf5 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf5.intValue() != 0);
                }
                String strXtQACAHT14 = lNd998wIqeJCB.isNull(iZDWsfFRp22) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp22);
                String strXtQACAHT15 = lNd998wIqeJCB.isNull(iZDWsfFRp23) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp23);
                String strXtQACAHT16 = lNd998wIqeJCB.isNull(iZDWsfFRp24) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp24);
                Integer numValueOf6 = lNd998wIqeJCB.isNull(iZDWsfFRp25) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp25));
                Integer numValueOf7 = lNd998wIqeJCB.isNull(iZDWsfFRp26) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp26));
                if (numValueOf7 == null) {
                    boolValueOf3 = null;
                } else {
                    boolValueOf3 = Boolean.valueOf(numValueOf7.intValue() != 0);
                }
                int i10 = (int) lNd998wIqeJCB.getLong(iZDWsfFRp27);
                int i11 = (int) lNd998wIqeJCB.getLong(iZDWsfFRp28);
                Integer numValueOf8 = lNd998wIqeJCB.isNull(iZDWsfFRp29) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp29));
                String strXtQACAHT17 = lNd998wIqeJCB.isNull(iZDWsfFRp30) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp30);
                String strXtQACAHT18 = lNd998wIqeJCB.isNull(iZDWsfFRp31) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp31);
                String strXtQACAHT19 = lNd998wIqeJCB.isNull(iZDWsfFRp32) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp32);
                String strXtQACAHT20 = lNd998wIqeJCB.isNull(iZDWsfFRp33) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp33);
                String strXtQACAHT21 = lNd998wIqeJCB.isNull(iZDWsfFRp34) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp34);
                Integer numValueOf9 = lNd998wIqeJCB.isNull(iZDWsfFRp35) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp35));
                String strXtQACAHT22 = lNd998wIqeJCB.isNull(iZDWsfFRp36) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp36);
                String strXtQACAHT23 = lNd998wIqeJCB.isNull(iZDWsfFRp37) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp37);
                Integer numValueOf10 = lNd998wIqeJCB.isNull(iZDWsfFRp38) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp38));
                if (numValueOf10 == null) {
                    boolValueOf4 = null;
                } else {
                    boolValueOf4 = Boolean.valueOf(numValueOf10.intValue() != 0);
                }
                Integer numValueOf11 = lNd998wIqeJCB.isNull(iZDWsfFRp39) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp39));
                if (numValueOf11 == null) {
                    boolValueOf5 = null;
                } else {
                    boolValueOf5 = Boolean.valueOf(numValueOf11.intValue() != 0);
                }
                rOakya = new ROakya(strXtQACAHT, strXtQACAHT2, dValueOf, numValueOf, strXtQACAHT3, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, numValueOf2, strXtQACAHT7, strXtQACAHT8, numValueOf3, boolValueOf, lValueOf, j10, strXtQACAHT9, strXtQACAHT10, strXtQACAHT11, strXtQACAHT12, strXtQACAHT13, boolValueOf2, strXtQACAHT14, strXtQACAHT15, strXtQACAHT16, numValueOf6, boolValueOf3, i10, i11, numValueOf8, strXtQACAHT17, strXtQACAHT18, strXtQACAHT19, strXtQACAHT20, strXtQACAHT21, numValueOf9, strXtQACAHT22, strXtQACAHT23, boolValueOf4, boolValueOf5, lNd998wIqeJCB.isNull(iZDWsfFRp40) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp40)), lNd998wIqeJCB.isNull(iZDWsfFRp41) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp41)), lNd998wIqeJCB.isNull(iZDWsfFRp42) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp42)), lNd998wIqeJCB.isNull(iZDWsfFRp43) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp43)), lNd998wIqeJCB.isNull(iZDWsfFRp44) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp44), lNd998wIqeJCB.isNull(iZDWsfFRp45) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp45));
            }
            return rOakya;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ ROakya g6RGH0(String str, subv8.AAnYcst aAnYcst) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT *  FROM UthListingEntity WHERE verticalId != 'TPAP_PASSBOOK' AND sourceTxnId=?");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnId");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sourceTxnId");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "amount");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnIndicator");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "identifier");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "countryCode");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mobileNumber");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "secondPartyInfo");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "statusKey");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "narration");
            int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TxnTagBottomSheetV3.STREAM_SOURCE);
            int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p524r4.HicDZW.KEY_TXN_CATEGORY);
            int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "maskAmount");
            int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "docUpdatedDate");
            int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnDate");
            int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "ctasMap");
            int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnActionLabel");
            int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "userInstrumentInfo");
            int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "searchableStrings");
            int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnTag");
            int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isHiddenTxn");
            int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "remarks");
            int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "errorCode");
            int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "repeatPaymentUrl");
            int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnType");
            int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isSelfTransfer");
            int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnMode");
            int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dedupeCategory");
            int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localTxnValidity");
            int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "transactionInstrument");
            int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "firstPartyInfo");
            int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "message");
            int iZDWsfFRp33 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
            int iZDWsfFRp34 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData");
            int iZDWsfFRp35 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "instrumentResId");
            int iZDWsfFRp36 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_1");
            int iZDWsfFRp37 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_2");
            int iZDWsfFRp38 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_1");
            int iZDWsfFRp39 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_2");
            int iZDWsfFRp40 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_1");
            int iZDWsfFRp41 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_2");
            int iZDWsfFRp42 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_1");
            int iZDWsfFRp43 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_2");
            int iZDWsfFRp44 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_1");
            int iZDWsfFRp45 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_2");
            ROakya rOakya = null;
            if (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                Double dValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(iZDWsfFRp3));
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp4));
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5);
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                Integer numValueOf2 = lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp9));
                String strXtQACAHT7 = lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10);
                String strXtQACAHT8 = lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11);
                Integer numValueOf3 = lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp12));
                Integer numValueOf4 = lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp13));
                if (numValueOf4 == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf4.intValue() != 0);
                }
                Long lValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp14));
                long j10 = lNd998wIqeJCB.getLong(iZDWsfFRp15);
                String strXtQACAHT9 = lNd998wIqeJCB.isNull(iZDWsfFRp16) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp16);
                String strXtQACAHT10 = lNd998wIqeJCB.isNull(iZDWsfFRp17) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp17);
                String strXtQACAHT11 = lNd998wIqeJCB.isNull(iZDWsfFRp18) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp18);
                String strXtQACAHT12 = lNd998wIqeJCB.isNull(iZDWsfFRp19) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp19);
                String strXtQACAHT13 = lNd998wIqeJCB.isNull(iZDWsfFRp20) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp20);
                Integer numValueOf5 = lNd998wIqeJCB.isNull(iZDWsfFRp21) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp21));
                if (numValueOf5 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf5.intValue() != 0);
                }
                String strXtQACAHT14 = lNd998wIqeJCB.isNull(iZDWsfFRp22) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp22);
                String strXtQACAHT15 = lNd998wIqeJCB.isNull(iZDWsfFRp23) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp23);
                String strXtQACAHT16 = lNd998wIqeJCB.isNull(iZDWsfFRp24) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp24);
                Integer numValueOf6 = lNd998wIqeJCB.isNull(iZDWsfFRp25) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp25));
                Integer numValueOf7 = lNd998wIqeJCB.isNull(iZDWsfFRp26) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp26));
                if (numValueOf7 == null) {
                    boolValueOf3 = null;
                } else {
                    boolValueOf3 = Boolean.valueOf(numValueOf7.intValue() != 0);
                }
                int i10 = (int) lNd998wIqeJCB.getLong(iZDWsfFRp27);
                int i11 = (int) lNd998wIqeJCB.getLong(iZDWsfFRp28);
                Integer numValueOf8 = lNd998wIqeJCB.isNull(iZDWsfFRp29) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp29));
                String strXtQACAHT17 = lNd998wIqeJCB.isNull(iZDWsfFRp30) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp30);
                String strXtQACAHT18 = lNd998wIqeJCB.isNull(iZDWsfFRp31) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp31);
                String strXtQACAHT19 = lNd998wIqeJCB.isNull(iZDWsfFRp32) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp32);
                String strXtQACAHT20 = lNd998wIqeJCB.isNull(iZDWsfFRp33) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp33);
                String strXtQACAHT21 = lNd998wIqeJCB.isNull(iZDWsfFRp34) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp34);
                Integer numValueOf9 = lNd998wIqeJCB.isNull(iZDWsfFRp35) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp35));
                String strXtQACAHT22 = lNd998wIqeJCB.isNull(iZDWsfFRp36) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp36);
                String strXtQACAHT23 = lNd998wIqeJCB.isNull(iZDWsfFRp37) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp37);
                Integer numValueOf10 = lNd998wIqeJCB.isNull(iZDWsfFRp38) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp38));
                if (numValueOf10 == null) {
                    boolValueOf4 = null;
                } else {
                    boolValueOf4 = Boolean.valueOf(numValueOf10.intValue() != 0);
                }
                Integer numValueOf11 = lNd998wIqeJCB.isNull(iZDWsfFRp39) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp39));
                if (numValueOf11 == null) {
                    boolValueOf5 = null;
                } else {
                    boolValueOf5 = Boolean.valueOf(numValueOf11.intValue() != 0);
                }
                rOakya = new ROakya(strXtQACAHT, strXtQACAHT2, dValueOf, numValueOf, strXtQACAHT3, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, numValueOf2, strXtQACAHT7, strXtQACAHT8, numValueOf3, boolValueOf, lValueOf, j10, strXtQACAHT9, strXtQACAHT10, strXtQACAHT11, strXtQACAHT12, strXtQACAHT13, boolValueOf2, strXtQACAHT14, strXtQACAHT15, strXtQACAHT16, numValueOf6, boolValueOf3, i10, i11, numValueOf8, strXtQACAHT17, strXtQACAHT18, strXtQACAHT19, strXtQACAHT20, strXtQACAHT21, numValueOf9, strXtQACAHT22, strXtQACAHT23, boolValueOf4, boolValueOf5, lNd998wIqeJCB.isNull(iZDWsfFRp40) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp40)), lNd998wIqeJCB.isNull(iZDWsfFRp41) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp41)), lNd998wIqeJCB.isNull(iZDWsfFRp42) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp42)), lNd998wIqeJCB.isNull(iZDWsfFRp43) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp43)), lNd998wIqeJCB.isNull(iZDWsfFRp44) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp44), lNd998wIqeJCB.isNull(iZDWsfFRp45) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp45));
            }
            lNd998wIqeJCB.close();
            return rOakya;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public static /* synthetic */ List h50zL1N(String str, Integer num, List list, int i10, int i11, subv8.AAnYcst aAnYcst) throws Throwable {
        subv8.LNd998w lNd998w;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB(str);
        try {
            if (num == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.sMxPLer(1, num.intValue());
            }
            Iterator it2 = list.iterator();
            int i12 = 2;
            while (it2.hasNext()) {
                Integer num2 = (Integer) it2.next();
                if (num2 == null) {
                    lNd998wIqeJCB.eImdmIyv(i12);
                } else {
                    lNd998wIqeJCB.sMxPLer(i12, num2.intValue());
                }
                i12++;
            }
            lNd998wIqeJCB.sMxPLer(i10 + 2, i11);
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnId");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sourceTxnId");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "amount");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnIndicator");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "identifier");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "countryCode");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mobileNumber");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "secondPartyInfo");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "statusKey");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "narration");
            int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TxnTagBottomSheetV3.STREAM_SOURCE);
            int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p524r4.HicDZW.KEY_TXN_CATEGORY);
            int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "maskAmount");
            int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "docUpdatedDate");
            int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnDate");
            int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "ctasMap");
            int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnActionLabel");
            int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "userInstrumentInfo");
            int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "searchableStrings");
            int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnTag");
            int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isHiddenTxn");
            int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "remarks");
            int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "errorCode");
            int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "repeatPaymentUrl");
            int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnType");
            int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isSelfTransfer");
            int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnMode");
            int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dedupeCategory");
            int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localTxnValidity");
            int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "transactionInstrument");
            int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "firstPartyInfo");
            int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "message");
            int iZDWsfFRp33 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
            int iZDWsfFRp34 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData");
            int iZDWsfFRp35 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "instrumentResId");
            int iZDWsfFRp36 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_1");
            int iZDWsfFRp37 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_2");
            int iZDWsfFRp38 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_1");
            int iZDWsfFRp39 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_2");
            int iZDWsfFRp40 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_1");
            int iZDWsfFRp41 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_2");
            int iZDWsfFRp42 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_1");
            int iZDWsfFRp43 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_2");
            int iZDWsfFRp44 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_1");
            int iZDWsfFRp45 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_2");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                Double dValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(iZDWsfFRp3));
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp4));
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5);
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                Integer numValueOf2 = lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp9));
                String strXtQACAHT7 = lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10);
                String strXtQACAHT8 = lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11);
                Integer numValueOf3 = lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp12));
                Integer numValueOf4 = lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp13));
                if (numValueOf4 == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf4.intValue() != 0);
                }
                Long lValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp14));
                int i13 = iZDWsfFRp15;
                long j10 = lNd998wIqeJCB.getLong(i13);
                int i14 = iZDWsfFRp16;
                String strXtQACAHT9 = lNd998wIqeJCB.isNull(i14) ? null : lNd998wIqeJCB.xtQACAHT(i14);
                int i15 = iZDWsfFRp17;
                String strXtQACAHT10 = lNd998wIqeJCB.isNull(i15) ? null : lNd998wIqeJCB.xtQACAHT(i15);
                iZDWsfFRp17 = i15;
                int i16 = iZDWsfFRp18;
                String strXtQACAHT11 = lNd998wIqeJCB.isNull(i16) ? null : lNd998wIqeJCB.xtQACAHT(i16);
                iZDWsfFRp18 = i16;
                int i17 = iZDWsfFRp19;
                String strXtQACAHT12 = lNd998wIqeJCB.isNull(i17) ? null : lNd998wIqeJCB.xtQACAHT(i17);
                iZDWsfFRp19 = i17;
                int i18 = iZDWsfFRp20;
                String strXtQACAHT13 = lNd998wIqeJCB.isNull(i18) ? null : lNd998wIqeJCB.xtQACAHT(i18);
                iZDWsfFRp20 = i18;
                int i19 = iZDWsfFRp21;
                Integer numValueOf5 = lNd998wIqeJCB.isNull(i19) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i19));
                if (numValueOf5 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf5.intValue() != 0);
                }
                int i20 = iZDWsfFRp22;
                String strXtQACAHT14 = lNd998wIqeJCB.isNull(i20) ? null : lNd998wIqeJCB.xtQACAHT(i20);
                int i21 = iZDWsfFRp23;
                String strXtQACAHT15 = lNd998wIqeJCB.isNull(i21) ? null : lNd998wIqeJCB.xtQACAHT(i21);
                int i22 = iZDWsfFRp24;
                String strXtQACAHT16 = lNd998wIqeJCB.isNull(i22) ? null : lNd998wIqeJCB.xtQACAHT(i22);
                iZDWsfFRp24 = i22;
                int i23 = iZDWsfFRp25;
                Integer numValueOf6 = lNd998wIqeJCB.isNull(i23) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i23));
                int i24 = iZDWsfFRp26;
                Integer numValueOf7 = lNd998wIqeJCB.isNull(i24) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i24));
                if (numValueOf7 == null) {
                    boolValueOf3 = null;
                } else {
                    boolValueOf3 = Boolean.valueOf(numValueOf7.intValue() != 0);
                }
                int i25 = iZDWsfFRp27;
                int i26 = (int) lNd998wIqeJCB.getLong(i25);
                int i27 = iZDWsfFRp28;
                int i28 = (int) lNd998wIqeJCB.getLong(i27);
                int i29 = iZDWsfFRp29;
                Integer numValueOf8 = lNd998wIqeJCB.isNull(i29) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i29));
                int i30 = iZDWsfFRp30;
                String strXtQACAHT17 = lNd998wIqeJCB.isNull(i30) ? null : lNd998wIqeJCB.xtQACAHT(i30);
                iZDWsfFRp31 = iZDWsfFRp31;
                String strXtQACAHT18 = lNd998wIqeJCB.isNull(iZDWsfFRp31) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp31);
                iZDWsfFRp30 = i30;
                int i31 = iZDWsfFRp32;
                String strXtQACAHT19 = lNd998wIqeJCB.isNull(i31) ? null : lNd998wIqeJCB.xtQACAHT(i31);
                iZDWsfFRp32 = i31;
                int i32 = iZDWsfFRp33;
                String strXtQACAHT20 = lNd998wIqeJCB.isNull(i32) ? null : lNd998wIqeJCB.xtQACAHT(i32);
                iZDWsfFRp33 = i32;
                int i33 = iZDWsfFRp34;
                String strXtQACAHT21 = lNd998wIqeJCB.isNull(i33) ? null : lNd998wIqeJCB.xtQACAHT(i33);
                iZDWsfFRp34 = i33;
                int i34 = iZDWsfFRp35;
                Integer numValueOf9 = lNd998wIqeJCB.isNull(i34) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i34));
                iZDWsfFRp36 = iZDWsfFRp36;
                String strXtQACAHT22 = lNd998wIqeJCB.isNull(iZDWsfFRp36) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp36);
                iZDWsfFRp37 = iZDWsfFRp37;
                String strXtQACAHT23 = lNd998wIqeJCB.isNull(iZDWsfFRp37) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp37);
                iZDWsfFRp35 = i34;
                int i35 = iZDWsfFRp38;
                Integer numValueOf10 = lNd998wIqeJCB.isNull(i35) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i35));
                if (numValueOf10 == null) {
                    boolValueOf4 = null;
                } else {
                    boolValueOf4 = Boolean.valueOf(numValueOf10.intValue() != 0);
                }
                iZDWsfFRp39 = iZDWsfFRp39;
                Integer numValueOf11 = lNd998wIqeJCB.isNull(iZDWsfFRp39) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp39));
                if (numValueOf11 == null) {
                    boolValueOf5 = null;
                } else {
                    boolValueOf5 = Boolean.valueOf(numValueOf11.intValue() != 0);
                }
                iZDWsfFRp40 = iZDWsfFRp40;
                Integer numValueOf12 = lNd998wIqeJCB.isNull(iZDWsfFRp40) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp40));
                int i36 = iZDWsfFRp41;
                Integer numValueOf13 = lNd998wIqeJCB.isNull(i36) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i36));
                int i37 = iZDWsfFRp42;
                Long lValueOf2 = lNd998wIqeJCB.isNull(i37) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i37));
                int i38 = iZDWsfFRp43;
                Long lValueOf3 = lNd998wIqeJCB.isNull(i38) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i38));
                iZDWsfFRp41 = i36;
                int i39 = iZDWsfFRp44;
                String strXtQACAHT24 = lNd998wIqeJCB.isNull(i39) ? null : lNd998wIqeJCB.xtQACAHT(i39);
                iZDWsfFRp44 = i39;
                int i40 = iZDWsfFRp45;
                lNd998w = lNd998wIqeJCB;
                try {
                    arrayList.add(new ROakya(strXtQACAHT, strXtQACAHT2, dValueOf, numValueOf, strXtQACAHT3, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, numValueOf2, strXtQACAHT7, strXtQACAHT8, numValueOf3, boolValueOf, lValueOf, j10, strXtQACAHT9, strXtQACAHT10, strXtQACAHT11, strXtQACAHT12, strXtQACAHT13, boolValueOf2, strXtQACAHT14, strXtQACAHT15, strXtQACAHT16, numValueOf6, boolValueOf3, i26, i28, numValueOf8, strXtQACAHT17, strXtQACAHT18, strXtQACAHT19, strXtQACAHT20, strXtQACAHT21, numValueOf9, strXtQACAHT22, strXtQACAHT23, boolValueOf4, boolValueOf5, numValueOf12, numValueOf13, lValueOf2, lValueOf3, strXtQACAHT24, lNd998wIqeJCB.isNull(i40) ? null : lNd998wIqeJCB.xtQACAHT(i40)));
                    iZDWsfFRp38 = i35;
                    iZDWsfFRp4 = iZDWsfFRp4;
                    iZDWsfFRp26 = i24;
                    iZDWsfFRp27 = i25;
                    iZDWsfFRp28 = i27;
                    iZDWsfFRp29 = i29;
                    iZDWsfFRp15 = i13;
                    iZDWsfFRp45 = i40;
                    iZDWsfFRp43 = i38;
                    iZDWsfFRp3 = iZDWsfFRp3;
                    iZDWsfFRp21 = i19;
                    iZDWsfFRp22 = i20;
                    iZDWsfFRp23 = i21;
                    lNd998wIqeJCB = lNd998w;
                    iZDWsfFRp = iZDWsfFRp;
                    iZDWsfFRp16 = i14;
                    iZDWsfFRp25 = i23;
                    iZDWsfFRp42 = i37;
                    iZDWsfFRp2 = iZDWsfFRp2;
                } catch (Throwable th2) {
                    th = th2;
                    lNd998w.close();
                    throw th;
                }
            }
            lNd998wIqeJCB.close();
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
            lNd998w = lNd998wIqeJCB;
        }
    }

    public static /* synthetic */ Unit hFmLjv(boolean z10, String str, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("UPDATE UthListingEntity SET isHiddenTxn=? WHERE sourceTxnId=?");
        try {
            lNd998wIqeJCB.sMxPLer(1, z10 ? 1L : 0L);
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(2);
            } else {
                lNd998wIqeJCB.mdZSo(2, str);
            }
            lNd998wIqeJCB.iQJlO();
            return Unit.INSTANCE;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ List iQJlO(String str, int i10, Integer num, List list, int i11, int i12, subv8.AAnYcst aAnYcst) throws Throwable {
        subv8.LNd998w lNd998w;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB(str);
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            if (num == null) {
                lNd998wIqeJCB.eImdmIyv(2);
            } else {
                lNd998wIqeJCB.sMxPLer(2, num.intValue());
            }
            Iterator it2 = list.iterator();
            int i13 = 3;
            while (it2.hasNext()) {
                Integer num2 = (Integer) it2.next();
                if (num2 == null) {
                    lNd998wIqeJCB.eImdmIyv(i13);
                } else {
                    lNd998wIqeJCB.sMxPLer(i13, num2.intValue());
                }
                i13++;
            }
            lNd998wIqeJCB.sMxPLer(i11 + 3, i12);
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnId");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sourceTxnId");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "amount");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnIndicator");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "identifier");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "countryCode");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mobileNumber");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "secondPartyInfo");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "statusKey");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "narration");
            int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TxnTagBottomSheetV3.STREAM_SOURCE);
            int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p524r4.HicDZW.KEY_TXN_CATEGORY);
            int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "maskAmount");
            int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "docUpdatedDate");
            int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnDate");
            int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "ctasMap");
            int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnActionLabel");
            int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "userInstrumentInfo");
            int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "searchableStrings");
            int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnTag");
            int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isHiddenTxn");
            int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "remarks");
            int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "errorCode");
            int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "repeatPaymentUrl");
            int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnType");
            int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isSelfTransfer");
            int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnMode");
            int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dedupeCategory");
            int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localTxnValidity");
            int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "transactionInstrument");
            int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "firstPartyInfo");
            int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "message");
            int iZDWsfFRp33 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
            int iZDWsfFRp34 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData");
            int iZDWsfFRp35 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "instrumentResId");
            int iZDWsfFRp36 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_1");
            int iZDWsfFRp37 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_2");
            int iZDWsfFRp38 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_1");
            int iZDWsfFRp39 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_2");
            int iZDWsfFRp40 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_1");
            int iZDWsfFRp41 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_2");
            int iZDWsfFRp42 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_1");
            int iZDWsfFRp43 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_2");
            int iZDWsfFRp44 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_1");
            int iZDWsfFRp45 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_2");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                Double dValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(iZDWsfFRp3));
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp4));
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5);
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                Integer numValueOf2 = lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp9));
                String strXtQACAHT7 = lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10);
                String strXtQACAHT8 = lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11);
                Integer numValueOf3 = lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp12));
                Integer numValueOf4 = lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp13));
                if (numValueOf4 == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf4.intValue() != 0);
                }
                Long lValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp14));
                int i14 = iZDWsfFRp15;
                long j10 = lNd998wIqeJCB.getLong(i14);
                int i15 = iZDWsfFRp16;
                String strXtQACAHT9 = lNd998wIqeJCB.isNull(i15) ? null : lNd998wIqeJCB.xtQACAHT(i15);
                int i16 = iZDWsfFRp17;
                String strXtQACAHT10 = lNd998wIqeJCB.isNull(i16) ? null : lNd998wIqeJCB.xtQACAHT(i16);
                iZDWsfFRp17 = i16;
                int i17 = iZDWsfFRp18;
                String strXtQACAHT11 = lNd998wIqeJCB.isNull(i17) ? null : lNd998wIqeJCB.xtQACAHT(i17);
                iZDWsfFRp18 = i17;
                int i18 = iZDWsfFRp19;
                String strXtQACAHT12 = lNd998wIqeJCB.isNull(i18) ? null : lNd998wIqeJCB.xtQACAHT(i18);
                iZDWsfFRp19 = i18;
                int i19 = iZDWsfFRp20;
                String strXtQACAHT13 = lNd998wIqeJCB.isNull(i19) ? null : lNd998wIqeJCB.xtQACAHT(i19);
                iZDWsfFRp20 = i19;
                int i20 = iZDWsfFRp21;
                Integer numValueOf5 = lNd998wIqeJCB.isNull(i20) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i20));
                if (numValueOf5 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf5.intValue() != 0);
                }
                int i21 = iZDWsfFRp22;
                String strXtQACAHT14 = lNd998wIqeJCB.isNull(i21) ? null : lNd998wIqeJCB.xtQACAHT(i21);
                int i22 = iZDWsfFRp23;
                String strXtQACAHT15 = lNd998wIqeJCB.isNull(i22) ? null : lNd998wIqeJCB.xtQACAHT(i22);
                int i23 = iZDWsfFRp24;
                String strXtQACAHT16 = lNd998wIqeJCB.isNull(i23) ? null : lNd998wIqeJCB.xtQACAHT(i23);
                iZDWsfFRp24 = i23;
                int i24 = iZDWsfFRp25;
                Integer numValueOf6 = lNd998wIqeJCB.isNull(i24) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i24));
                int i25 = iZDWsfFRp26;
                Integer numValueOf7 = lNd998wIqeJCB.isNull(i25) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i25));
                if (numValueOf7 == null) {
                    boolValueOf3 = null;
                } else {
                    boolValueOf3 = Boolean.valueOf(numValueOf7.intValue() != 0);
                }
                int i26 = iZDWsfFRp27;
                int i27 = (int) lNd998wIqeJCB.getLong(i26);
                int i28 = iZDWsfFRp28;
                int i29 = (int) lNd998wIqeJCB.getLong(i28);
                int i30 = iZDWsfFRp29;
                Integer numValueOf8 = lNd998wIqeJCB.isNull(i30) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i30));
                int i31 = iZDWsfFRp30;
                String strXtQACAHT17 = lNd998wIqeJCB.isNull(i31) ? null : lNd998wIqeJCB.xtQACAHT(i31);
                iZDWsfFRp31 = iZDWsfFRp31;
                String strXtQACAHT18 = lNd998wIqeJCB.isNull(iZDWsfFRp31) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp31);
                iZDWsfFRp30 = i31;
                int i32 = iZDWsfFRp32;
                String strXtQACAHT19 = lNd998wIqeJCB.isNull(i32) ? null : lNd998wIqeJCB.xtQACAHT(i32);
                iZDWsfFRp32 = i32;
                int i33 = iZDWsfFRp33;
                String strXtQACAHT20 = lNd998wIqeJCB.isNull(i33) ? null : lNd998wIqeJCB.xtQACAHT(i33);
                iZDWsfFRp33 = i33;
                int i34 = iZDWsfFRp34;
                String strXtQACAHT21 = lNd998wIqeJCB.isNull(i34) ? null : lNd998wIqeJCB.xtQACAHT(i34);
                iZDWsfFRp34 = i34;
                int i35 = iZDWsfFRp35;
                Integer numValueOf9 = lNd998wIqeJCB.isNull(i35) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i35));
                iZDWsfFRp36 = iZDWsfFRp36;
                String strXtQACAHT22 = lNd998wIqeJCB.isNull(iZDWsfFRp36) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp36);
                iZDWsfFRp37 = iZDWsfFRp37;
                String strXtQACAHT23 = lNd998wIqeJCB.isNull(iZDWsfFRp37) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp37);
                iZDWsfFRp35 = i35;
                int i36 = iZDWsfFRp38;
                Integer numValueOf10 = lNd998wIqeJCB.isNull(i36) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i36));
                if (numValueOf10 == null) {
                    boolValueOf4 = null;
                } else {
                    boolValueOf4 = Boolean.valueOf(numValueOf10.intValue() != 0);
                }
                iZDWsfFRp39 = iZDWsfFRp39;
                Integer numValueOf11 = lNd998wIqeJCB.isNull(iZDWsfFRp39) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp39));
                if (numValueOf11 == null) {
                    boolValueOf5 = null;
                } else {
                    boolValueOf5 = Boolean.valueOf(numValueOf11.intValue() != 0);
                }
                iZDWsfFRp40 = iZDWsfFRp40;
                Integer numValueOf12 = lNd998wIqeJCB.isNull(iZDWsfFRp40) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp40));
                int i37 = iZDWsfFRp41;
                Integer numValueOf13 = lNd998wIqeJCB.isNull(i37) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i37));
                int i38 = iZDWsfFRp42;
                Long lValueOf2 = lNd998wIqeJCB.isNull(i38) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i38));
                int i39 = iZDWsfFRp43;
                Long lValueOf3 = lNd998wIqeJCB.isNull(i39) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i39));
                iZDWsfFRp41 = i37;
                int i40 = iZDWsfFRp44;
                String strXtQACAHT24 = lNd998wIqeJCB.isNull(i40) ? null : lNd998wIqeJCB.xtQACAHT(i40);
                iZDWsfFRp44 = i40;
                int i41 = iZDWsfFRp45;
                lNd998w = lNd998wIqeJCB;
                try {
                    arrayList.add(new ROakya(strXtQACAHT, strXtQACAHT2, dValueOf, numValueOf, strXtQACAHT3, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, numValueOf2, strXtQACAHT7, strXtQACAHT8, numValueOf3, boolValueOf, lValueOf, j10, strXtQACAHT9, strXtQACAHT10, strXtQACAHT11, strXtQACAHT12, strXtQACAHT13, boolValueOf2, strXtQACAHT14, strXtQACAHT15, strXtQACAHT16, numValueOf6, boolValueOf3, i27, i29, numValueOf8, strXtQACAHT17, strXtQACAHT18, strXtQACAHT19, strXtQACAHT20, strXtQACAHT21, numValueOf9, strXtQACAHT22, strXtQACAHT23, boolValueOf4, boolValueOf5, numValueOf12, numValueOf13, lValueOf2, lValueOf3, strXtQACAHT24, lNd998wIqeJCB.isNull(i41) ? null : lNd998wIqeJCB.xtQACAHT(i41)));
                    iZDWsfFRp38 = i36;
                    iZDWsfFRp4 = iZDWsfFRp4;
                    iZDWsfFRp26 = i25;
                    iZDWsfFRp27 = i26;
                    iZDWsfFRp28 = i28;
                    iZDWsfFRp29 = i30;
                    iZDWsfFRp15 = i14;
                    iZDWsfFRp45 = i41;
                    iZDWsfFRp43 = i39;
                    iZDWsfFRp3 = iZDWsfFRp3;
                    iZDWsfFRp21 = i20;
                    iZDWsfFRp22 = i21;
                    iZDWsfFRp23 = i22;
                    lNd998wIqeJCB = lNd998w;
                    iZDWsfFRp = iZDWsfFRp;
                    iZDWsfFRp16 = i15;
                    iZDWsfFRp25 = i24;
                    iZDWsfFRp42 = i38;
                    iZDWsfFRp2 = iZDWsfFRp2;
                } catch (Throwable th2) {
                    th = th2;
                    lNd998w.close();
                    throw th;
                }
            }
            lNd998wIqeJCB.close();
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
            lNd998w = lNd998wIqeJCB;
        }
    }

    public static /* synthetic */ Integer iQPti(String str, List list, int i10, List list2, int i11, List list3, int i12, List list4, int i13, int i14, int i15, int i16, int i17, long j10, String str2, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB(str);
        try {
            Iterator it2 = list.iterator();
            int i18 = 1;
            while (it2.hasNext()) {
                String str3 = (String) it2.next();
                if (str3 == null) {
                    lNd998wIqeJCB.eImdmIyv(i18);
                } else {
                    lNd998wIqeJCB.mdZSo(i18, str3);
                }
                i18++;
            }
            int i19 = i10 + 1;
            Iterator it3 = list2.iterator();
            int i20 = i19;
            while (it3.hasNext()) {
                String str4 = (String) it3.next();
                if (str4 == null) {
                    lNd998wIqeJCB.eImdmIyv(i20);
                } else {
                    lNd998wIqeJCB.mdZSo(i20, str4);
                }
                i20++;
            }
            int i21 = i19 + i11;
            Iterator it4 = list3.iterator();
            int i22 = i21;
            while (it4.hasNext()) {
                String str5 = (String) it4.next();
                if (str5 == null) {
                    lNd998wIqeJCB.eImdmIyv(i22);
                } else {
                    lNd998wIqeJCB.mdZSo(i22, str5);
                }
                i22++;
            }
            int i23 = i21 + i12;
            Iterator it5 = list4.iterator();
            int i24 = i23;
            while (it5.hasNext()) {
                String str6 = (String) it5.next();
                if (str6 == null) {
                    lNd998wIqeJCB.eImdmIyv(i24);
                } else {
                    lNd998wIqeJCB.mdZSo(i24, str6);
                }
                i24++;
            }
            lNd998wIqeJCB.sMxPLer(i23 + i13, i14);
            lNd998wIqeJCB.sMxPLer(i10 + 2 + i11 + i12 + i13, i15);
            lNd998wIqeJCB.sMxPLer(i10 + 3 + i11 + i12 + i13, i16);
            lNd998wIqeJCB.sMxPLer(i10 + 4 + i11 + i12 + i13, i17);
            lNd998wIqeJCB.sMxPLer(i10 + 5 + i11 + i12 + i13, j10);
            int i25 = i10 + 6 + i11 + i12 + i13;
            if (str2 == null) {
                lNd998wIqeJCB.eImdmIyv(i25);
            } else {
                lNd998wIqeJCB.mdZSo(i25, str2);
            }
            int i26 = i10 + 7 + i11 + i12 + i13;
            if (str2 == null) {
                lNd998wIqeJCB.eImdmIyv(i26);
            } else {
                lNd998wIqeJCB.mdZSo(i26, str2);
            }
            Integer numValueOf = null;
            if (lNd998wIqeJCB.iQJlO() && !lNd998wIqeJCB.isNull(0)) {
                numValueOf = Integer.valueOf((int) lNd998wIqeJCB.getLong(0));
            }
            return numValueOf;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Integer iqeJCB(String str, String str2, String str3, String str4, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("\n        UPDATE UthListingEntity\n        SET statusKey = ?, message = ?, errorCode = ?\n        WHERE verticalId != 'TPAP_PASSBOOK' AND sourceTxnId = ? AND statusKey = 3 COLLATE NOCASE\n    ");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            if (str2 == null) {
                lNd998wIqeJCB.eImdmIyv(2);
            } else {
                lNd998wIqeJCB.mdZSo(2, str2);
            }
            if (str3 == null) {
                lNd998wIqeJCB.eImdmIyv(3);
            } else {
                lNd998wIqeJCB.mdZSo(3, str3);
            }
            if (str4 == null) {
                lNd998wIqeJCB.eImdmIyv(4);
            } else {
                lNd998wIqeJCB.mdZSo(4, str4);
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

    public static /* synthetic */ List ixFdeR(String str, long j10, Integer num, List list, int i10, int i11, subv8.AAnYcst aAnYcst) throws Throwable {
        subv8.LNd998w lNd998w;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB(str);
        try {
            lNd998wIqeJCB.sMxPLer(1, j10);
            if (num == null) {
                lNd998wIqeJCB.eImdmIyv(2);
            } else {
                lNd998wIqeJCB.sMxPLer(2, num.intValue());
            }
            Iterator it2 = list.iterator();
            int i12 = 3;
            while (it2.hasNext()) {
                Integer num2 = (Integer) it2.next();
                if (num2 == null) {
                    lNd998wIqeJCB.eImdmIyv(i12);
                } else {
                    lNd998wIqeJCB.sMxPLer(i12, num2.intValue());
                }
                i12++;
            }
            lNd998wIqeJCB.sMxPLer(i10 + 3, i11);
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnId");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sourceTxnId");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "amount");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnIndicator");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "identifier");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "countryCode");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mobileNumber");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "secondPartyInfo");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "statusKey");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "narration");
            int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TxnTagBottomSheetV3.STREAM_SOURCE);
            int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p524r4.HicDZW.KEY_TXN_CATEGORY);
            int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "maskAmount");
            int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "docUpdatedDate");
            int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnDate");
            int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "ctasMap");
            int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnActionLabel");
            int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "userInstrumentInfo");
            int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "searchableStrings");
            int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnTag");
            int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isHiddenTxn");
            int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "remarks");
            int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "errorCode");
            int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "repeatPaymentUrl");
            int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnType");
            int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isSelfTransfer");
            int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnMode");
            int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dedupeCategory");
            int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localTxnValidity");
            int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "transactionInstrument");
            int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "firstPartyInfo");
            int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "message");
            int iZDWsfFRp33 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
            int iZDWsfFRp34 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData");
            int iZDWsfFRp35 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "instrumentResId");
            int iZDWsfFRp36 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_1");
            int iZDWsfFRp37 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_2");
            int iZDWsfFRp38 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_1");
            int iZDWsfFRp39 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_2");
            int iZDWsfFRp40 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_1");
            int iZDWsfFRp41 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_2");
            int iZDWsfFRp42 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_1");
            int iZDWsfFRp43 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_2");
            int iZDWsfFRp44 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_1");
            int iZDWsfFRp45 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_2");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                Double dValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(iZDWsfFRp3));
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp4));
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5);
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                Integer numValueOf2 = lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp9));
                String strXtQACAHT7 = lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10);
                String strXtQACAHT8 = lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11);
                Integer numValueOf3 = lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp12));
                Integer numValueOf4 = lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp13));
                if (numValueOf4 == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf4.intValue() != 0);
                }
                Long lValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp14));
                int i13 = iZDWsfFRp15;
                long j11 = lNd998wIqeJCB.getLong(i13);
                int i14 = iZDWsfFRp16;
                String strXtQACAHT9 = lNd998wIqeJCB.isNull(i14) ? null : lNd998wIqeJCB.xtQACAHT(i14);
                int i15 = iZDWsfFRp17;
                String strXtQACAHT10 = lNd998wIqeJCB.isNull(i15) ? null : lNd998wIqeJCB.xtQACAHT(i15);
                iZDWsfFRp17 = i15;
                int i16 = iZDWsfFRp18;
                String strXtQACAHT11 = lNd998wIqeJCB.isNull(i16) ? null : lNd998wIqeJCB.xtQACAHT(i16);
                iZDWsfFRp18 = i16;
                int i17 = iZDWsfFRp19;
                String strXtQACAHT12 = lNd998wIqeJCB.isNull(i17) ? null : lNd998wIqeJCB.xtQACAHT(i17);
                iZDWsfFRp19 = i17;
                int i18 = iZDWsfFRp20;
                String strXtQACAHT13 = lNd998wIqeJCB.isNull(i18) ? null : lNd998wIqeJCB.xtQACAHT(i18);
                iZDWsfFRp20 = i18;
                int i19 = iZDWsfFRp21;
                Integer numValueOf5 = lNd998wIqeJCB.isNull(i19) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i19));
                if (numValueOf5 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf5.intValue() != 0);
                }
                int i20 = iZDWsfFRp22;
                String strXtQACAHT14 = lNd998wIqeJCB.isNull(i20) ? null : lNd998wIqeJCB.xtQACAHT(i20);
                int i21 = iZDWsfFRp23;
                String strXtQACAHT15 = lNd998wIqeJCB.isNull(i21) ? null : lNd998wIqeJCB.xtQACAHT(i21);
                int i22 = iZDWsfFRp24;
                String strXtQACAHT16 = lNd998wIqeJCB.isNull(i22) ? null : lNd998wIqeJCB.xtQACAHT(i22);
                iZDWsfFRp24 = i22;
                int i23 = iZDWsfFRp25;
                Integer numValueOf6 = lNd998wIqeJCB.isNull(i23) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i23));
                int i24 = iZDWsfFRp26;
                Integer numValueOf7 = lNd998wIqeJCB.isNull(i24) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i24));
                if (numValueOf7 == null) {
                    boolValueOf3 = null;
                } else {
                    boolValueOf3 = Boolean.valueOf(numValueOf7.intValue() != 0);
                }
                int i25 = iZDWsfFRp27;
                int i26 = (int) lNd998wIqeJCB.getLong(i25);
                int i27 = iZDWsfFRp28;
                int i28 = (int) lNd998wIqeJCB.getLong(i27);
                int i29 = iZDWsfFRp29;
                Integer numValueOf8 = lNd998wIqeJCB.isNull(i29) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i29));
                int i30 = iZDWsfFRp30;
                String strXtQACAHT17 = lNd998wIqeJCB.isNull(i30) ? null : lNd998wIqeJCB.xtQACAHT(i30);
                iZDWsfFRp31 = iZDWsfFRp31;
                String strXtQACAHT18 = lNd998wIqeJCB.isNull(iZDWsfFRp31) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp31);
                iZDWsfFRp30 = i30;
                int i31 = iZDWsfFRp32;
                String strXtQACAHT19 = lNd998wIqeJCB.isNull(i31) ? null : lNd998wIqeJCB.xtQACAHT(i31);
                iZDWsfFRp32 = i31;
                int i32 = iZDWsfFRp33;
                String strXtQACAHT20 = lNd998wIqeJCB.isNull(i32) ? null : lNd998wIqeJCB.xtQACAHT(i32);
                iZDWsfFRp33 = i32;
                int i33 = iZDWsfFRp34;
                String strXtQACAHT21 = lNd998wIqeJCB.isNull(i33) ? null : lNd998wIqeJCB.xtQACAHT(i33);
                iZDWsfFRp34 = i33;
                int i34 = iZDWsfFRp35;
                Integer numValueOf9 = lNd998wIqeJCB.isNull(i34) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i34));
                iZDWsfFRp36 = iZDWsfFRp36;
                String strXtQACAHT22 = lNd998wIqeJCB.isNull(iZDWsfFRp36) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp36);
                iZDWsfFRp37 = iZDWsfFRp37;
                String strXtQACAHT23 = lNd998wIqeJCB.isNull(iZDWsfFRp37) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp37);
                iZDWsfFRp35 = i34;
                int i35 = iZDWsfFRp38;
                Integer numValueOf10 = lNd998wIqeJCB.isNull(i35) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i35));
                if (numValueOf10 == null) {
                    boolValueOf4 = null;
                } else {
                    boolValueOf4 = Boolean.valueOf(numValueOf10.intValue() != 0);
                }
                iZDWsfFRp39 = iZDWsfFRp39;
                Integer numValueOf11 = lNd998wIqeJCB.isNull(iZDWsfFRp39) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp39));
                if (numValueOf11 == null) {
                    boolValueOf5 = null;
                } else {
                    boolValueOf5 = Boolean.valueOf(numValueOf11.intValue() != 0);
                }
                iZDWsfFRp40 = iZDWsfFRp40;
                Integer numValueOf12 = lNd998wIqeJCB.isNull(iZDWsfFRp40) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp40));
                int i36 = iZDWsfFRp41;
                Integer numValueOf13 = lNd998wIqeJCB.isNull(i36) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i36));
                int i37 = iZDWsfFRp42;
                Long lValueOf2 = lNd998wIqeJCB.isNull(i37) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i37));
                int i38 = iZDWsfFRp43;
                Long lValueOf3 = lNd998wIqeJCB.isNull(i38) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i38));
                iZDWsfFRp41 = i36;
                int i39 = iZDWsfFRp44;
                String strXtQACAHT24 = lNd998wIqeJCB.isNull(i39) ? null : lNd998wIqeJCB.xtQACAHT(i39);
                iZDWsfFRp44 = i39;
                int i40 = iZDWsfFRp45;
                lNd998w = lNd998wIqeJCB;
                try {
                    arrayList.add(new ROakya(strXtQACAHT, strXtQACAHT2, dValueOf, numValueOf, strXtQACAHT3, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, numValueOf2, strXtQACAHT7, strXtQACAHT8, numValueOf3, boolValueOf, lValueOf, j11, strXtQACAHT9, strXtQACAHT10, strXtQACAHT11, strXtQACAHT12, strXtQACAHT13, boolValueOf2, strXtQACAHT14, strXtQACAHT15, strXtQACAHT16, numValueOf6, boolValueOf3, i26, i28, numValueOf8, strXtQACAHT17, strXtQACAHT18, strXtQACAHT19, strXtQACAHT20, strXtQACAHT21, numValueOf9, strXtQACAHT22, strXtQACAHT23, boolValueOf4, boolValueOf5, numValueOf12, numValueOf13, lValueOf2, lValueOf3, strXtQACAHT24, lNd998wIqeJCB.isNull(i40) ? null : lNd998wIqeJCB.xtQACAHT(i40)));
                    iZDWsfFRp38 = i35;
                    iZDWsfFRp4 = iZDWsfFRp4;
                    iZDWsfFRp26 = i24;
                    iZDWsfFRp27 = i25;
                    iZDWsfFRp28 = i27;
                    iZDWsfFRp29 = i29;
                    iZDWsfFRp15 = i13;
                    iZDWsfFRp45 = i40;
                    iZDWsfFRp43 = i38;
                    lNd998wIqeJCB = lNd998w;
                    iZDWsfFRp = iZDWsfFRp;
                    iZDWsfFRp16 = i14;
                    iZDWsfFRp3 = iZDWsfFRp3;
                    iZDWsfFRp42 = i37;
                    iZDWsfFRp21 = i19;
                    iZDWsfFRp22 = i20;
                    iZDWsfFRp23 = i21;
                    iZDWsfFRp2 = iZDWsfFRp2;
                    iZDWsfFRp25 = i23;
                } catch (Throwable th2) {
                    th = th2;
                    lNd998w.close();
                    throw th;
                }
            }
            lNd998wIqeJCB.close();
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
            lNd998w = lNd998wIqeJCB;
        }
    }

    public static /* synthetic */ List jQ1un5PA(String str, List list, int i10, int i11, subv8.AAnYcst aAnYcst) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB(str);
        try {
            Iterator it2 = list.iterator();
            int i12 = 1;
            while (it2.hasNext()) {
                Integer num = (Integer) it2.next();
                if (num == null) {
                    lNd998wIqeJCB.eImdmIyv(i12);
                } else {
                    lNd998wIqeJCB.sMxPLer(i12, num.intValue());
                }
                i12++;
            }
            lNd998wIqeJCB.sMxPLer(i10 + 1, i11);
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnId");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sourceTxnId");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "amount");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnIndicator");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "identifier");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "countryCode");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mobileNumber");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "secondPartyInfo");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "statusKey");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "narration");
            int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TxnTagBottomSheetV3.STREAM_SOURCE);
            int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p524r4.HicDZW.KEY_TXN_CATEGORY);
            int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "maskAmount");
            int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "docUpdatedDate");
            int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnDate");
            int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "ctasMap");
            int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnActionLabel");
            int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "userInstrumentInfo");
            int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "searchableStrings");
            int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnTag");
            int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isHiddenTxn");
            int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "remarks");
            int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "errorCode");
            int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "repeatPaymentUrl");
            int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnType");
            int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isSelfTransfer");
            int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnMode");
            int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dedupeCategory");
            int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localTxnValidity");
            int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "transactionInstrument");
            int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "firstPartyInfo");
            int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "message");
            int iZDWsfFRp33 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
            int iZDWsfFRp34 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData");
            int iZDWsfFRp35 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "instrumentResId");
            int iZDWsfFRp36 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_1");
            int iZDWsfFRp37 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_2");
            int iZDWsfFRp38 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_1");
            int iZDWsfFRp39 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_2");
            int iZDWsfFRp40 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_1");
            int iZDWsfFRp41 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_2");
            int iZDWsfFRp42 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_1");
            int iZDWsfFRp43 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_2");
            int iZDWsfFRp44 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_1");
            int iZDWsfFRp45 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_2");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                Double dValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(iZDWsfFRp3));
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp4));
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5);
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                Integer numValueOf2 = lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp9));
                String strXtQACAHT7 = lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10);
                String strXtQACAHT8 = lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11);
                Integer numValueOf3 = lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp12));
                Integer numValueOf4 = lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp13));
                if (numValueOf4 == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf4.intValue() != 0);
                }
                Long lValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp14));
                int i13 = iZDWsfFRp15;
                long j10 = lNd998wIqeJCB.getLong(i13);
                int i14 = iZDWsfFRp16;
                String strXtQACAHT9 = lNd998wIqeJCB.isNull(i14) ? null : lNd998wIqeJCB.xtQACAHT(i14);
                int i15 = iZDWsfFRp;
                int i16 = iZDWsfFRp17;
                String strXtQACAHT10 = lNd998wIqeJCB.isNull(i16) ? null : lNd998wIqeJCB.xtQACAHT(i16);
                iZDWsfFRp17 = i16;
                int i17 = iZDWsfFRp18;
                String strXtQACAHT11 = lNd998wIqeJCB.isNull(i17) ? null : lNd998wIqeJCB.xtQACAHT(i17);
                iZDWsfFRp18 = i17;
                int i18 = iZDWsfFRp19;
                String strXtQACAHT12 = lNd998wIqeJCB.isNull(i18) ? null : lNd998wIqeJCB.xtQACAHT(i18);
                iZDWsfFRp19 = i18;
                int i19 = iZDWsfFRp20;
                String strXtQACAHT13 = lNd998wIqeJCB.isNull(i19) ? null : lNd998wIqeJCB.xtQACAHT(i19);
                iZDWsfFRp20 = i19;
                int i20 = iZDWsfFRp21;
                Integer numValueOf5 = lNd998wIqeJCB.isNull(i20) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i20));
                if (numValueOf5 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf5.intValue() != 0);
                }
                int i21 = iZDWsfFRp22;
                String strXtQACAHT14 = lNd998wIqeJCB.isNull(i21) ? null : lNd998wIqeJCB.xtQACAHT(i21);
                int i22 = iZDWsfFRp23;
                String strXtQACAHT15 = lNd998wIqeJCB.isNull(i22) ? null : lNd998wIqeJCB.xtQACAHT(i22);
                int i23 = iZDWsfFRp24;
                String strXtQACAHT16 = lNd998wIqeJCB.isNull(i23) ? null : lNd998wIqeJCB.xtQACAHT(i23);
                iZDWsfFRp24 = i23;
                int i24 = iZDWsfFRp25;
                Integer numValueOf6 = lNd998wIqeJCB.isNull(i24) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i24));
                int i25 = iZDWsfFRp26;
                Integer numValueOf7 = lNd998wIqeJCB.isNull(i25) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i25));
                if (numValueOf7 == null) {
                    boolValueOf3 = null;
                } else {
                    boolValueOf3 = Boolean.valueOf(numValueOf7.intValue() != 0);
                }
                int i26 = iZDWsfFRp27;
                int i27 = iZDWsfFRp5;
                int i28 = (int) lNd998wIqeJCB.getLong(i26);
                int i29 = iZDWsfFRp28;
                int i30 = (int) lNd998wIqeJCB.getLong(i29);
                int i31 = iZDWsfFRp29;
                Integer numValueOf8 = lNd998wIqeJCB.isNull(i31) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i31));
                int i32 = iZDWsfFRp30;
                String strXtQACAHT17 = lNd998wIqeJCB.isNull(i32) ? null : lNd998wIqeJCB.xtQACAHT(i32);
                int i33 = iZDWsfFRp31;
                String strXtQACAHT18 = lNd998wIqeJCB.isNull(i33) ? null : lNd998wIqeJCB.xtQACAHT(i33);
                int i34 = iZDWsfFRp32;
                String strXtQACAHT19 = lNd998wIqeJCB.isNull(i34) ? null : lNd998wIqeJCB.xtQACAHT(i34);
                iZDWsfFRp32 = i34;
                int i35 = iZDWsfFRp33;
                String strXtQACAHT20 = lNd998wIqeJCB.isNull(i35) ? null : lNd998wIqeJCB.xtQACAHT(i35);
                iZDWsfFRp33 = i35;
                int i36 = iZDWsfFRp34;
                String strXtQACAHT21 = lNd998wIqeJCB.isNull(i36) ? null : lNd998wIqeJCB.xtQACAHT(i36);
                iZDWsfFRp34 = i36;
                int i37 = iZDWsfFRp35;
                Integer numValueOf9 = lNd998wIqeJCB.isNull(i37) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i37));
                iZDWsfFRp36 = iZDWsfFRp36;
                String strXtQACAHT22 = lNd998wIqeJCB.isNull(iZDWsfFRp36) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp36);
                iZDWsfFRp37 = iZDWsfFRp37;
                String strXtQACAHT23 = lNd998wIqeJCB.isNull(iZDWsfFRp37) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp37);
                iZDWsfFRp35 = i37;
                int i38 = iZDWsfFRp38;
                Integer numValueOf10 = lNd998wIqeJCB.isNull(i38) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i38));
                if (numValueOf10 == null) {
                    boolValueOf4 = null;
                } else {
                    boolValueOf4 = Boolean.valueOf(numValueOf10.intValue() != 0);
                }
                int i39 = iZDWsfFRp39;
                Integer numValueOf11 = lNd998wIqeJCB.isNull(i39) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i39));
                if (numValueOf11 == null) {
                    boolValueOf5 = null;
                } else {
                    boolValueOf5 = Boolean.valueOf(numValueOf11.intValue() != 0);
                }
                iZDWsfFRp40 = iZDWsfFRp40;
                Integer numValueOf12 = lNd998wIqeJCB.isNull(iZDWsfFRp40) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp40));
                int i40 = iZDWsfFRp41;
                Integer numValueOf13 = lNd998wIqeJCB.isNull(i40) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i40));
                int i41 = iZDWsfFRp42;
                Long lValueOf2 = lNd998wIqeJCB.isNull(i41) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i41));
                int i42 = iZDWsfFRp43;
                Long lValueOf3 = lNd998wIqeJCB.isNull(i42) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i42));
                int i43 = iZDWsfFRp44;
                String strXtQACAHT24 = lNd998wIqeJCB.isNull(i43) ? null : lNd998wIqeJCB.xtQACAHT(i43);
                iZDWsfFRp44 = i43;
                int i44 = iZDWsfFRp45;
                iZDWsfFRp45 = i44;
                arrayList.add(new ROakya(strXtQACAHT, strXtQACAHT2, dValueOf, numValueOf, strXtQACAHT3, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, numValueOf2, strXtQACAHT7, strXtQACAHT8, numValueOf3, boolValueOf, lValueOf, j10, strXtQACAHT9, strXtQACAHT10, strXtQACAHT11, strXtQACAHT12, strXtQACAHT13, boolValueOf2, strXtQACAHT14, strXtQACAHT15, strXtQACAHT16, numValueOf6, boolValueOf3, i28, i30, numValueOf8, strXtQACAHT17, strXtQACAHT18, strXtQACAHT19, strXtQACAHT20, strXtQACAHT21, numValueOf9, strXtQACAHT22, strXtQACAHT23, boolValueOf4, boolValueOf5, numValueOf12, numValueOf13, lValueOf2, lValueOf3, strXtQACAHT24, lNd998wIqeJCB.isNull(i44) ? null : lNd998wIqeJCB.xtQACAHT(i44)));
                iZDWsfFRp = i15;
                iZDWsfFRp42 = i41;
                iZDWsfFRp43 = i42;
                iZDWsfFRp15 = i13;
                iZDWsfFRp21 = i20;
                iZDWsfFRp22 = i21;
                iZDWsfFRp23 = i22;
                iZDWsfFRp25 = i24;
                iZDWsfFRp30 = i32;
                iZDWsfFRp38 = i38;
                iZDWsfFRp2 = iZDWsfFRp2;
                iZDWsfFRp3 = iZDWsfFRp3;
                iZDWsfFRp16 = i14;
                iZDWsfFRp41 = i40;
                iZDWsfFRp4 = iZDWsfFRp4;
                iZDWsfFRp26 = i25;
                iZDWsfFRp28 = i29;
                iZDWsfFRp29 = i31;
                iZDWsfFRp31 = i33;
                iZDWsfFRp39 = i39;
                iZDWsfFRp5 = i27;
                iZDWsfFRp27 = i26;
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ List jwHWK(int i10, Integer num, String str, String str2, long j10, Integer num2, int i11, subv8.AAnYcst aAnYcst) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("\n        SELECT * FROM UthListingEntity where sourceTxnId IN (SELECT sourceTxnId FROM UthInstrumentEntity WHERE\n        instrumentType = ? AND subInstrumentType IS ? AND identifier = ? AND\n        accountType IS ?) AND txnDate >= ? AND txnIndicator = ? ORDER BY txnDate\n        DESC LIMIT ?\n        ");
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            if (num == null) {
                lNd998wIqeJCB.eImdmIyv(2);
            } else {
                lNd998wIqeJCB.sMxPLer(2, num.intValue());
            }
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(3);
            } else {
                lNd998wIqeJCB.mdZSo(3, str);
            }
            if (str2 == null) {
                lNd998wIqeJCB.eImdmIyv(4);
            } else {
                lNd998wIqeJCB.mdZSo(4, str2);
            }
            lNd998wIqeJCB.sMxPLer(5, j10);
            if (num2 == null) {
                lNd998wIqeJCB.eImdmIyv(6);
            } else {
                lNd998wIqeJCB.sMxPLer(6, num2.intValue());
            }
            lNd998wIqeJCB.sMxPLer(7, i11);
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnId");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sourceTxnId");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "amount");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnIndicator");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "identifier");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "countryCode");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mobileNumber");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "secondPartyInfo");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "statusKey");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "narration");
            int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TxnTagBottomSheetV3.STREAM_SOURCE);
            int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p524r4.HicDZW.KEY_TXN_CATEGORY);
            int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "maskAmount");
            int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "docUpdatedDate");
            int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnDate");
            int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "ctasMap");
            int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnActionLabel");
            int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "userInstrumentInfo");
            int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "searchableStrings");
            int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnTag");
            int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isHiddenTxn");
            int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "remarks");
            int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, AKXHYEfN.BjspGVD);
            int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "repeatPaymentUrl");
            int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnType");
            int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isSelfTransfer");
            int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnMode");
            int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dedupeCategory");
            int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localTxnValidity");
            int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "transactionInstrument");
            int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "firstPartyInfo");
            int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "message");
            int iZDWsfFRp33 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
            int iZDWsfFRp34 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData");
            int iZDWsfFRp35 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "instrumentResId");
            int iZDWsfFRp36 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_1");
            int iZDWsfFRp37 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_2");
            int iZDWsfFRp38 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_1");
            int iZDWsfFRp39 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_2");
            int iZDWsfFRp40 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_1");
            int iZDWsfFRp41 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_2");
            int iZDWsfFRp42 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_1");
            int iZDWsfFRp43 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_2");
            int iZDWsfFRp44 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_1");
            int iZDWsfFRp45 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_2");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                Double dValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(iZDWsfFRp3));
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp4));
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5);
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                Integer numValueOf2 = lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp9));
                String strXtQACAHT7 = lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10);
                String strXtQACAHT8 = lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11);
                Integer numValueOf3 = lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp12));
                Integer numValueOf4 = lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp13));
                if (numValueOf4 == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf4.intValue() != 0);
                }
                Long lValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp14));
                int i12 = iZDWsfFRp15;
                long j11 = lNd998wIqeJCB.getLong(i12);
                int i13 = iZDWsfFRp16;
                String strXtQACAHT9 = lNd998wIqeJCB.isNull(i13) ? null : lNd998wIqeJCB.xtQACAHT(i13);
                int i14 = iZDWsfFRp17;
                String strXtQACAHT10 = lNd998wIqeJCB.isNull(i14) ? null : lNd998wIqeJCB.xtQACAHT(i14);
                iZDWsfFRp17 = i14;
                int i15 = iZDWsfFRp18;
                String strXtQACAHT11 = lNd998wIqeJCB.isNull(i15) ? null : lNd998wIqeJCB.xtQACAHT(i15);
                iZDWsfFRp18 = i15;
                int i16 = iZDWsfFRp19;
                String strXtQACAHT12 = lNd998wIqeJCB.isNull(i16) ? null : lNd998wIqeJCB.xtQACAHT(i16);
                iZDWsfFRp19 = i16;
                int i17 = iZDWsfFRp20;
                String strXtQACAHT13 = lNd998wIqeJCB.isNull(i17) ? null : lNd998wIqeJCB.xtQACAHT(i17);
                iZDWsfFRp20 = i17;
                int i18 = iZDWsfFRp21;
                Integer numValueOf5 = lNd998wIqeJCB.isNull(i18) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i18));
                if (numValueOf5 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf5.intValue() != 0);
                }
                iZDWsfFRp22 = iZDWsfFRp22;
                String strXtQACAHT14 = lNd998wIqeJCB.isNull(iZDWsfFRp22) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp22);
                int i19 = iZDWsfFRp23;
                String strXtQACAHT15 = lNd998wIqeJCB.isNull(i19) ? null : lNd998wIqeJCB.xtQACAHT(i19);
                int i20 = iZDWsfFRp24;
                String strXtQACAHT16 = lNd998wIqeJCB.isNull(i20) ? null : lNd998wIqeJCB.xtQACAHT(i20);
                iZDWsfFRp24 = i20;
                int i21 = iZDWsfFRp25;
                Integer numValueOf6 = lNd998wIqeJCB.isNull(i21) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i21));
                int i22 = iZDWsfFRp26;
                Integer numValueOf7 = lNd998wIqeJCB.isNull(i22) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i22));
                if (numValueOf7 == null) {
                    boolValueOf3 = null;
                } else {
                    boolValueOf3 = Boolean.valueOf(numValueOf7.intValue() != 0);
                }
                int i23 = iZDWsfFRp27;
                int i24 = (int) lNd998wIqeJCB.getLong(i23);
                int i25 = iZDWsfFRp28;
                int i26 = (int) lNd998wIqeJCB.getLong(i25);
                int i27 = iZDWsfFRp29;
                Integer numValueOf8 = lNd998wIqeJCB.isNull(i27) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i27));
                iZDWsfFRp30 = iZDWsfFRp30;
                String strXtQACAHT17 = lNd998wIqeJCB.isNull(iZDWsfFRp30) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp30);
                iZDWsfFRp31 = iZDWsfFRp31;
                String strXtQACAHT18 = lNd998wIqeJCB.isNull(iZDWsfFRp31) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp31);
                int i28 = iZDWsfFRp32;
                String strXtQACAHT19 = lNd998wIqeJCB.isNull(i28) ? null : lNd998wIqeJCB.xtQACAHT(i28);
                iZDWsfFRp32 = i28;
                int i29 = iZDWsfFRp33;
                String strXtQACAHT20 = lNd998wIqeJCB.isNull(i29) ? null : lNd998wIqeJCB.xtQACAHT(i29);
                iZDWsfFRp33 = i29;
                int i30 = iZDWsfFRp34;
                String strXtQACAHT21 = lNd998wIqeJCB.isNull(i30) ? null : lNd998wIqeJCB.xtQACAHT(i30);
                iZDWsfFRp34 = i30;
                int i31 = iZDWsfFRp35;
                Integer numValueOf9 = lNd998wIqeJCB.isNull(i31) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i31));
                iZDWsfFRp36 = iZDWsfFRp36;
                String strXtQACAHT22 = lNd998wIqeJCB.isNull(iZDWsfFRp36) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp36);
                iZDWsfFRp37 = iZDWsfFRp37;
                String strXtQACAHT23 = lNd998wIqeJCB.isNull(iZDWsfFRp37) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp37);
                iZDWsfFRp35 = i31;
                iZDWsfFRp38 = iZDWsfFRp38;
                Integer numValueOf10 = lNd998wIqeJCB.isNull(iZDWsfFRp38) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp38));
                if (numValueOf10 == null) {
                    boolValueOf4 = null;
                } else {
                    boolValueOf4 = Boolean.valueOf(numValueOf10.intValue() != 0);
                }
                iZDWsfFRp39 = iZDWsfFRp39;
                Integer numValueOf11 = lNd998wIqeJCB.isNull(iZDWsfFRp39) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp39));
                if (numValueOf11 == null) {
                    boolValueOf5 = null;
                } else {
                    boolValueOf5 = Boolean.valueOf(numValueOf11.intValue() != 0);
                }
                iZDWsfFRp40 = iZDWsfFRp40;
                Integer numValueOf12 = lNd998wIqeJCB.isNull(iZDWsfFRp40) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp40));
                int i32 = iZDWsfFRp41;
                Integer numValueOf13 = lNd998wIqeJCB.isNull(i32) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i32));
                int i33 = iZDWsfFRp42;
                Long lValueOf2 = lNd998wIqeJCB.isNull(i33) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i33));
                int i34 = iZDWsfFRp43;
                Long lValueOf3 = lNd998wIqeJCB.isNull(i34) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i34));
                iZDWsfFRp42 = i33;
                int i35 = iZDWsfFRp44;
                String strXtQACAHT24 = lNd998wIqeJCB.isNull(i35) ? null : lNd998wIqeJCB.xtQACAHT(i35);
                iZDWsfFRp44 = i35;
                int i36 = iZDWsfFRp45;
                iZDWsfFRp45 = i36;
                arrayList.add(new ROakya(strXtQACAHT, strXtQACAHT2, dValueOf, numValueOf, strXtQACAHT3, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, numValueOf2, strXtQACAHT7, strXtQACAHT8, numValueOf3, boolValueOf, lValueOf, j11, strXtQACAHT9, strXtQACAHT10, strXtQACAHT11, strXtQACAHT12, strXtQACAHT13, boolValueOf2, strXtQACAHT14, strXtQACAHT15, strXtQACAHT16, numValueOf6, boolValueOf3, i24, i26, numValueOf8, strXtQACAHT17, strXtQACAHT18, strXtQACAHT19, strXtQACAHT20, strXtQACAHT21, numValueOf9, strXtQACAHT22, strXtQACAHT23, boolValueOf4, boolValueOf5, numValueOf12, numValueOf13, lValueOf2, lValueOf3, strXtQACAHT24, lNd998wIqeJCB.isNull(i36) ? null : lNd998wIqeJCB.xtQACAHT(i36)));
                iZDWsfFRp15 = i12;
                iZDWsfFRp43 = i34;
                iZDWsfFRp41 = i32;
                iZDWsfFRp16 = i13;
                iZDWsfFRp27 = i23;
                iZDWsfFRp28 = i25;
                iZDWsfFRp = iZDWsfFRp;
                iZDWsfFRp2 = iZDWsfFRp2;
                iZDWsfFRp3 = iZDWsfFRp3;
                iZDWsfFRp29 = i27;
                iZDWsfFRp21 = i18;
                iZDWsfFRp23 = i19;
                iZDWsfFRp25 = i21;
                iZDWsfFRp4 = iZDWsfFRp4;
                iZDWsfFRp26 = i22;
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Integer k1RnCK1W(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("\n        DELETE FROM UthListingEntity WHERE verticalId='TPAP_PASSBOOK' OR (verticalId != 'TPAP_PASSBOOK' AND statusKey\n        IN (0,2) )\n        ");
        try {
            lNd998wIqeJCB.iQJlO();
            return Integer.valueOf(androidx.room.util.Bv3FS.aXYSYCVY(aAnYcst));
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Integer k3b39g5(long j10, long j11, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("\n        SELECT count(*) FROM UthListingEntity WHERE verticalId = 'TPAP_PASSBOOK' AND isHiddenTxn = 1 AND\n        docUpdatedDate BETWEEN ? AND ?\n        ");
        try {
            lNd998wIqeJCB.sMxPLer(1, j10);
            lNd998wIqeJCB.sMxPLer(2, j11);
            Integer numValueOf = null;
            if (lNd998wIqeJCB.iQJlO() && !lNd998wIqeJCB.isNull(0)) {
                numValueOf = Integer.valueOf((int) lNd998wIqeJCB.getLong(0));
            }
            return numValueOf;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ List k85yoboL(int i10, Integer num, String str, String str2, int i11, subv8.AAnYcst aAnYcst) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("\n        SELECT * FROM UthListingEntity where sourceTxnId IN (SELECT sourceTxnId FROM UthInstrumentEntity WHERE\n        instrumentType = ? AND subInstrumentType IS ? AND identifier = ? AND\n        accountType IS ?) ORDER BY txnDate DESC LIMIT ?\n        ");
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            if (num == null) {
                lNd998wIqeJCB.eImdmIyv(2);
            } else {
                lNd998wIqeJCB.sMxPLer(2, num.intValue());
            }
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(3);
            } else {
                lNd998wIqeJCB.mdZSo(3, str);
            }
            if (str2 == null) {
                lNd998wIqeJCB.eImdmIyv(4);
            } else {
                lNd998wIqeJCB.mdZSo(4, str2);
            }
            lNd998wIqeJCB.sMxPLer(5, i11);
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnId");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sourceTxnId");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "amount");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnIndicator");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "identifier");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "countryCode");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mobileNumber");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "secondPartyInfo");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "statusKey");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "narration");
            int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TxnTagBottomSheetV3.STREAM_SOURCE);
            int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p524r4.HicDZW.KEY_TXN_CATEGORY);
            int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "maskAmount");
            int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "docUpdatedDate");
            int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnDate");
            int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "ctasMap");
            int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnActionLabel");
            int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "userInstrumentInfo");
            int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "searchableStrings");
            int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnTag");
            int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isHiddenTxn");
            int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "remarks");
            int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "errorCode");
            int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "repeatPaymentUrl");
            int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnType");
            int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isSelfTransfer");
            int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnMode");
            int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dedupeCategory");
            int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localTxnValidity");
            int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "transactionInstrument");
            int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "firstPartyInfo");
            int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "message");
            int iZDWsfFRp33 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
            int iZDWsfFRp34 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData");
            int iZDWsfFRp35 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "instrumentResId");
            int iZDWsfFRp36 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_1");
            int iZDWsfFRp37 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_2");
            int iZDWsfFRp38 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_1");
            int iZDWsfFRp39 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_2");
            int iZDWsfFRp40 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_1");
            int iZDWsfFRp41 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_2");
            int iZDWsfFRp42 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_1");
            int iZDWsfFRp43 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_2");
            int iZDWsfFRp44 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_1");
            int iZDWsfFRp45 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_2");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                Double dValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(iZDWsfFRp3));
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp4));
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5);
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                Integer numValueOf2 = lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp9));
                String strXtQACAHT7 = lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10);
                String strXtQACAHT8 = lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11);
                Integer numValueOf3 = lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp12));
                Integer numValueOf4 = lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp13));
                if (numValueOf4 == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf4.intValue() != 0);
                }
                Long lValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp14));
                int i12 = iZDWsfFRp15;
                long j10 = lNd998wIqeJCB.getLong(i12);
                int i13 = iZDWsfFRp16;
                String strXtQACAHT9 = lNd998wIqeJCB.isNull(i13) ? null : lNd998wIqeJCB.xtQACAHT(i13);
                int i14 = iZDWsfFRp17;
                String strXtQACAHT10 = lNd998wIqeJCB.isNull(i14) ? null : lNd998wIqeJCB.xtQACAHT(i14);
                iZDWsfFRp17 = i14;
                int i15 = iZDWsfFRp18;
                String strXtQACAHT11 = lNd998wIqeJCB.isNull(i15) ? null : lNd998wIqeJCB.xtQACAHT(i15);
                iZDWsfFRp18 = i15;
                int i16 = iZDWsfFRp19;
                String strXtQACAHT12 = lNd998wIqeJCB.isNull(i16) ? null : lNd998wIqeJCB.xtQACAHT(i16);
                iZDWsfFRp19 = i16;
                int i17 = iZDWsfFRp20;
                String strXtQACAHT13 = lNd998wIqeJCB.isNull(i17) ? null : lNd998wIqeJCB.xtQACAHT(i17);
                iZDWsfFRp20 = i17;
                int i18 = iZDWsfFRp21;
                Integer numValueOf5 = lNd998wIqeJCB.isNull(i18) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i18));
                if (numValueOf5 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf5.intValue() != 0);
                }
                int i19 = iZDWsfFRp22;
                String strXtQACAHT14 = lNd998wIqeJCB.isNull(i19) ? null : lNd998wIqeJCB.xtQACAHT(i19);
                int i20 = iZDWsfFRp23;
                String strXtQACAHT15 = lNd998wIqeJCB.isNull(i20) ? null : lNd998wIqeJCB.xtQACAHT(i20);
                int i21 = iZDWsfFRp24;
                String strXtQACAHT16 = lNd998wIqeJCB.isNull(i21) ? null : lNd998wIqeJCB.xtQACAHT(i21);
                iZDWsfFRp24 = i21;
                int i22 = iZDWsfFRp25;
                Integer numValueOf6 = lNd998wIqeJCB.isNull(i22) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i22));
                int i23 = iZDWsfFRp26;
                Integer numValueOf7 = lNd998wIqeJCB.isNull(i23) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i23));
                if (numValueOf7 == null) {
                    boolValueOf3 = null;
                } else {
                    boolValueOf3 = Boolean.valueOf(numValueOf7.intValue() != 0);
                }
                int i24 = iZDWsfFRp27;
                int i25 = (int) lNd998wIqeJCB.getLong(i24);
                int i26 = iZDWsfFRp28;
                int i27 = (int) lNd998wIqeJCB.getLong(i26);
                int i28 = iZDWsfFRp29;
                Integer numValueOf8 = lNd998wIqeJCB.isNull(i28) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i28));
                iZDWsfFRp30 = iZDWsfFRp30;
                String strXtQACAHT17 = lNd998wIqeJCB.isNull(iZDWsfFRp30) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp30);
                iZDWsfFRp31 = iZDWsfFRp31;
                String strXtQACAHT18 = lNd998wIqeJCB.isNull(iZDWsfFRp31) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp31);
                int i29 = iZDWsfFRp32;
                String strXtQACAHT19 = lNd998wIqeJCB.isNull(i29) ? null : lNd998wIqeJCB.xtQACAHT(i29);
                iZDWsfFRp32 = i29;
                int i30 = iZDWsfFRp33;
                String strXtQACAHT20 = lNd998wIqeJCB.isNull(i30) ? null : lNd998wIqeJCB.xtQACAHT(i30);
                iZDWsfFRp33 = i30;
                int i31 = iZDWsfFRp34;
                String strXtQACAHT21 = lNd998wIqeJCB.isNull(i31) ? null : lNd998wIqeJCB.xtQACAHT(i31);
                iZDWsfFRp34 = i31;
                int i32 = iZDWsfFRp35;
                Integer numValueOf9 = lNd998wIqeJCB.isNull(i32) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i32));
                iZDWsfFRp36 = iZDWsfFRp36;
                String strXtQACAHT22 = lNd998wIqeJCB.isNull(iZDWsfFRp36) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp36);
                iZDWsfFRp37 = iZDWsfFRp37;
                String strXtQACAHT23 = lNd998wIqeJCB.isNull(iZDWsfFRp37) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp37);
                iZDWsfFRp35 = i32;
                iZDWsfFRp38 = iZDWsfFRp38;
                Integer numValueOf10 = lNd998wIqeJCB.isNull(iZDWsfFRp38) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp38));
                if (numValueOf10 == null) {
                    boolValueOf4 = null;
                } else {
                    boolValueOf4 = Boolean.valueOf(numValueOf10.intValue() != 0);
                }
                iZDWsfFRp39 = iZDWsfFRp39;
                Integer numValueOf11 = lNd998wIqeJCB.isNull(iZDWsfFRp39) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp39));
                if (numValueOf11 == null) {
                    boolValueOf5 = null;
                } else {
                    boolValueOf5 = Boolean.valueOf(numValueOf11.intValue() != 0);
                }
                iZDWsfFRp40 = iZDWsfFRp40;
                Integer numValueOf12 = lNd998wIqeJCB.isNull(iZDWsfFRp40) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp40));
                int i33 = iZDWsfFRp41;
                Integer numValueOf13 = lNd998wIqeJCB.isNull(i33) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i33));
                int i34 = iZDWsfFRp42;
                Long lValueOf2 = lNd998wIqeJCB.isNull(i34) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i34));
                int i35 = iZDWsfFRp43;
                Long lValueOf3 = lNd998wIqeJCB.isNull(i35) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i35));
                iZDWsfFRp42 = i34;
                int i36 = iZDWsfFRp44;
                String strXtQACAHT24 = lNd998wIqeJCB.isNull(i36) ? null : lNd998wIqeJCB.xtQACAHT(i36);
                iZDWsfFRp44 = i36;
                int i37 = iZDWsfFRp45;
                iZDWsfFRp45 = i37;
                arrayList.add(new ROakya(strXtQACAHT, strXtQACAHT2, dValueOf, numValueOf, strXtQACAHT3, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, numValueOf2, strXtQACAHT7, strXtQACAHT8, numValueOf3, boolValueOf, lValueOf, j10, strXtQACAHT9, strXtQACAHT10, strXtQACAHT11, strXtQACAHT12, strXtQACAHT13, boolValueOf2, strXtQACAHT14, strXtQACAHT15, strXtQACAHT16, numValueOf6, boolValueOf3, i25, i27, numValueOf8, strXtQACAHT17, strXtQACAHT18, strXtQACAHT19, strXtQACAHT20, strXtQACAHT21, numValueOf9, strXtQACAHT22, strXtQACAHT23, boolValueOf4, boolValueOf5, numValueOf12, numValueOf13, lValueOf2, lValueOf3, strXtQACAHT24, lNd998wIqeJCB.isNull(i37) ? null : lNd998wIqeJCB.xtQACAHT(i37)));
                iZDWsfFRp15 = i12;
                iZDWsfFRp43 = i35;
                iZDWsfFRp41 = i33;
                iZDWsfFRp3 = iZDWsfFRp3;
                iZDWsfFRp21 = i18;
                iZDWsfFRp22 = i19;
                iZDWsfFRp23 = i20;
                iZDWsfFRp25 = i22;
                iZDWsfFRp16 = i13;
                iZDWsfFRp27 = i24;
                iZDWsfFRp28 = i26;
                iZDWsfFRp = iZDWsfFRp;
                iZDWsfFRp2 = iZDWsfFRp2;
                iZDWsfFRp26 = i23;
                iZDWsfFRp29 = i28;
                iZDWsfFRp4 = iZDWsfFRp4;
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Integer kuaYnerb(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("DELETE FROM UthListingEntity");
        try {
            lNd998wIqeJCB.iQJlO();
            return Integer.valueOf(androidx.room.util.Bv3FS.aXYSYCVY(aAnYcst));
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ List nCkWf(String str, int i10, Integer num, String str2, String str3, List list, int i11, int i12, subv8.AAnYcst aAnYcst) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB(str);
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            if (num == null) {
                lNd998wIqeJCB.eImdmIyv(2);
            } else {
                lNd998wIqeJCB.sMxPLer(2, num.intValue());
            }
            if (str2 == null) {
                lNd998wIqeJCB.eImdmIyv(3);
            } else {
                lNd998wIqeJCB.mdZSo(3, str2);
            }
            if (str3 == null) {
                lNd998wIqeJCB.eImdmIyv(4);
            } else {
                lNd998wIqeJCB.mdZSo(4, str3);
            }
            Iterator it2 = list.iterator();
            int i13 = 5;
            while (it2.hasNext()) {
                Integer num2 = (Integer) it2.next();
                if (num2 == null) {
                    lNd998wIqeJCB.eImdmIyv(i13);
                } else {
                    lNd998wIqeJCB.sMxPLer(i13, num2.intValue());
                }
                i13++;
            }
            lNd998wIqeJCB.sMxPLer(i11 + 5, i12);
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnId");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sourceTxnId");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "amount");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnIndicator");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "identifier");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "countryCode");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mobileNumber");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "secondPartyInfo");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "statusKey");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "narration");
            int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TxnTagBottomSheetV3.STREAM_SOURCE);
            int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p524r4.HicDZW.KEY_TXN_CATEGORY);
            int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "maskAmount");
            int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "docUpdatedDate");
            int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnDate");
            int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "ctasMap");
            int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnActionLabel");
            int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "userInstrumentInfo");
            int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "searchableStrings");
            int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnTag");
            int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isHiddenTxn");
            int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "remarks");
            int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "errorCode");
            int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "repeatPaymentUrl");
            int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnType");
            int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isSelfTransfer");
            int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnMode");
            int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dedupeCategory");
            int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localTxnValidity");
            int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "transactionInstrument");
            int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "firstPartyInfo");
            int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "message");
            int iZDWsfFRp33 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
            int iZDWsfFRp34 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData");
            int iZDWsfFRp35 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "instrumentResId");
            int iZDWsfFRp36 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_1");
            int iZDWsfFRp37 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_2");
            int iZDWsfFRp38 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_1");
            int iZDWsfFRp39 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_2");
            int iZDWsfFRp40 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_1");
            int iZDWsfFRp41 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_2");
            int iZDWsfFRp42 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_1");
            int iZDWsfFRp43 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_2");
            int iZDWsfFRp44 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_1");
            int iZDWsfFRp45 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_2");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                Double dValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(iZDWsfFRp3));
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp4));
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5);
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                Integer numValueOf2 = lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp9));
                String strXtQACAHT7 = lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10);
                String strXtQACAHT8 = lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11);
                Integer numValueOf3 = lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp12));
                Integer numValueOf4 = lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp13));
                if (numValueOf4 == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf4.intValue() != 0);
                }
                Long lValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp14));
                int i14 = iZDWsfFRp15;
                long j10 = lNd998wIqeJCB.getLong(i14);
                int i15 = iZDWsfFRp16;
                String strXtQACAHT9 = lNd998wIqeJCB.isNull(i15) ? null : lNd998wIqeJCB.xtQACAHT(i15);
                int i16 = iZDWsfFRp17;
                String strXtQACAHT10 = lNd998wIqeJCB.isNull(i16) ? null : lNd998wIqeJCB.xtQACAHT(i16);
                iZDWsfFRp17 = i16;
                int i17 = iZDWsfFRp18;
                String strXtQACAHT11 = lNd998wIqeJCB.isNull(i17) ? null : lNd998wIqeJCB.xtQACAHT(i17);
                iZDWsfFRp18 = i17;
                int i18 = iZDWsfFRp19;
                String strXtQACAHT12 = lNd998wIqeJCB.isNull(i18) ? null : lNd998wIqeJCB.xtQACAHT(i18);
                iZDWsfFRp19 = i18;
                int i19 = iZDWsfFRp20;
                String strXtQACAHT13 = lNd998wIqeJCB.isNull(i19) ? null : lNd998wIqeJCB.xtQACAHT(i19);
                iZDWsfFRp20 = i19;
                int i20 = iZDWsfFRp21;
                Integer numValueOf5 = lNd998wIqeJCB.isNull(i20) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i20));
                if (numValueOf5 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf5.intValue() != 0);
                }
                iZDWsfFRp22 = iZDWsfFRp22;
                String strXtQACAHT14 = lNd998wIqeJCB.isNull(iZDWsfFRp22) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp22);
                int i21 = iZDWsfFRp23;
                String strXtQACAHT15 = lNd998wIqeJCB.isNull(i21) ? null : lNd998wIqeJCB.xtQACAHT(i21);
                int i22 = iZDWsfFRp24;
                String strXtQACAHT16 = lNd998wIqeJCB.isNull(i22) ? null : lNd998wIqeJCB.xtQACAHT(i22);
                iZDWsfFRp24 = i22;
                int i23 = iZDWsfFRp25;
                Integer numValueOf6 = lNd998wIqeJCB.isNull(i23) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i23));
                int i24 = iZDWsfFRp26;
                Integer numValueOf7 = lNd998wIqeJCB.isNull(i24) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i24));
                if (numValueOf7 == null) {
                    boolValueOf3 = null;
                } else {
                    boolValueOf3 = Boolean.valueOf(numValueOf7.intValue() != 0);
                }
                int i25 = iZDWsfFRp27;
                int i26 = (int) lNd998wIqeJCB.getLong(i25);
                int i27 = iZDWsfFRp28;
                int i28 = (int) lNd998wIqeJCB.getLong(i27);
                int i29 = iZDWsfFRp29;
                Integer numValueOf8 = lNd998wIqeJCB.isNull(i29) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i29));
                iZDWsfFRp30 = iZDWsfFRp30;
                String strXtQACAHT17 = lNd998wIqeJCB.isNull(iZDWsfFRp30) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp30);
                iZDWsfFRp31 = iZDWsfFRp31;
                String strXtQACAHT18 = lNd998wIqeJCB.isNull(iZDWsfFRp31) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp31);
                int i30 = iZDWsfFRp32;
                String strXtQACAHT19 = lNd998wIqeJCB.isNull(i30) ? null : lNd998wIqeJCB.xtQACAHT(i30);
                iZDWsfFRp32 = i30;
                int i31 = iZDWsfFRp33;
                String strXtQACAHT20 = lNd998wIqeJCB.isNull(i31) ? null : lNd998wIqeJCB.xtQACAHT(i31);
                iZDWsfFRp33 = i31;
                int i32 = iZDWsfFRp34;
                String strXtQACAHT21 = lNd998wIqeJCB.isNull(i32) ? null : lNd998wIqeJCB.xtQACAHT(i32);
                iZDWsfFRp34 = i32;
                int i33 = iZDWsfFRp35;
                Integer numValueOf9 = lNd998wIqeJCB.isNull(i33) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i33));
                iZDWsfFRp36 = iZDWsfFRp36;
                String strXtQACAHT22 = lNd998wIqeJCB.isNull(iZDWsfFRp36) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp36);
                iZDWsfFRp37 = iZDWsfFRp37;
                String strXtQACAHT23 = lNd998wIqeJCB.isNull(iZDWsfFRp37) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp37);
                iZDWsfFRp35 = i33;
                iZDWsfFRp38 = iZDWsfFRp38;
                Integer numValueOf10 = lNd998wIqeJCB.isNull(iZDWsfFRp38) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp38));
                if (numValueOf10 == null) {
                    boolValueOf4 = null;
                } else {
                    boolValueOf4 = Boolean.valueOf(numValueOf10.intValue() != 0);
                }
                iZDWsfFRp39 = iZDWsfFRp39;
                Integer numValueOf11 = lNd998wIqeJCB.isNull(iZDWsfFRp39) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp39));
                if (numValueOf11 == null) {
                    boolValueOf5 = null;
                } else {
                    boolValueOf5 = Boolean.valueOf(numValueOf11.intValue() != 0);
                }
                iZDWsfFRp40 = iZDWsfFRp40;
                Integer numValueOf12 = lNd998wIqeJCB.isNull(iZDWsfFRp40) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp40));
                int i34 = iZDWsfFRp41;
                Integer numValueOf13 = lNd998wIqeJCB.isNull(i34) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i34));
                int i35 = iZDWsfFRp42;
                Long lValueOf2 = lNd998wIqeJCB.isNull(i35) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i35));
                int i36 = iZDWsfFRp43;
                Long lValueOf3 = lNd998wIqeJCB.isNull(i36) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i36));
                iZDWsfFRp42 = i35;
                int i37 = iZDWsfFRp44;
                String strXtQACAHT24 = lNd998wIqeJCB.isNull(i37) ? null : lNd998wIqeJCB.xtQACAHT(i37);
                iZDWsfFRp44 = i37;
                int i38 = iZDWsfFRp45;
                iZDWsfFRp45 = i38;
                arrayList.add(new ROakya(strXtQACAHT, strXtQACAHT2, dValueOf, numValueOf, strXtQACAHT3, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, numValueOf2, strXtQACAHT7, strXtQACAHT8, numValueOf3, boolValueOf, lValueOf, j10, strXtQACAHT9, strXtQACAHT10, strXtQACAHT11, strXtQACAHT12, strXtQACAHT13, boolValueOf2, strXtQACAHT14, strXtQACAHT15, strXtQACAHT16, numValueOf6, boolValueOf3, i26, i28, numValueOf8, strXtQACAHT17, strXtQACAHT18, strXtQACAHT19, strXtQACAHT20, strXtQACAHT21, numValueOf9, strXtQACAHT22, strXtQACAHT23, boolValueOf4, boolValueOf5, numValueOf12, numValueOf13, lValueOf2, lValueOf3, strXtQACAHT24, lNd998wIqeJCB.isNull(i38) ? null : lNd998wIqeJCB.xtQACAHT(i38)));
                iZDWsfFRp15 = i14;
                iZDWsfFRp43 = i36;
                iZDWsfFRp41 = i34;
                iZDWsfFRp16 = i15;
                iZDWsfFRp27 = i25;
                iZDWsfFRp28 = i27;
                iZDWsfFRp = iZDWsfFRp;
                iZDWsfFRp2 = iZDWsfFRp2;
                iZDWsfFRp3 = iZDWsfFRp3;
                iZDWsfFRp29 = i29;
                iZDWsfFRp21 = i20;
                iZDWsfFRp23 = i21;
                iZDWsfFRp25 = i23;
                iZDWsfFRp4 = iZDWsfFRp4;
                iZDWsfFRp26 = i24;
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ List o2Yc6s8(String str, int i10, Integer num, String str2, String str3, long j10, Integer num2, List list, int i11, int i12, subv8.AAnYcst aAnYcst) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB(str);
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            if (num == null) {
                lNd998wIqeJCB.eImdmIyv(2);
            } else {
                lNd998wIqeJCB.sMxPLer(2, num.intValue());
            }
            if (str2 == null) {
                lNd998wIqeJCB.eImdmIyv(3);
            } else {
                lNd998wIqeJCB.mdZSo(3, str2);
            }
            if (str3 == null) {
                lNd998wIqeJCB.eImdmIyv(4);
            } else {
                lNd998wIqeJCB.mdZSo(4, str3);
            }
            lNd998wIqeJCB.sMxPLer(5, j10);
            if (num2 == null) {
                lNd998wIqeJCB.eImdmIyv(6);
            } else {
                lNd998wIqeJCB.sMxPLer(6, num2.intValue());
            }
            Iterator it2 = list.iterator();
            int i13 = 7;
            while (it2.hasNext()) {
                Integer num3 = (Integer) it2.next();
                if (num3 == null) {
                    lNd998wIqeJCB.eImdmIyv(i13);
                } else {
                    lNd998wIqeJCB.sMxPLer(i13, num3.intValue());
                }
                i13++;
            }
            lNd998wIqeJCB.sMxPLer(i11 + 7, i12);
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnId");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sourceTxnId");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "amount");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnIndicator");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "identifier");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "countryCode");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mobileNumber");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "secondPartyInfo");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "statusKey");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "narration");
            int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TxnTagBottomSheetV3.STREAM_SOURCE);
            int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p524r4.HicDZW.KEY_TXN_CATEGORY);
            int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "maskAmount");
            int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "docUpdatedDate");
            int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnDate");
            int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "ctasMap");
            int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnActionLabel");
            int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "userInstrumentInfo");
            int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "searchableStrings");
            int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnTag");
            int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isHiddenTxn");
            int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "remarks");
            int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "errorCode");
            int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "repeatPaymentUrl");
            int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnType");
            int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isSelfTransfer");
            int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnMode");
            int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dedupeCategory");
            int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localTxnValidity");
            int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "transactionInstrument");
            int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "firstPartyInfo");
            int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "message");
            int iZDWsfFRp33 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
            int iZDWsfFRp34 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData");
            int iZDWsfFRp35 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "instrumentResId");
            int iZDWsfFRp36 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_1");
            int iZDWsfFRp37 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_2");
            int iZDWsfFRp38 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_1");
            int iZDWsfFRp39 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_2");
            int iZDWsfFRp40 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_1");
            int iZDWsfFRp41 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_2");
            int iZDWsfFRp42 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_1");
            int iZDWsfFRp43 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_2");
            int iZDWsfFRp44 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_1");
            int iZDWsfFRp45 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_2");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                Double dValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(iZDWsfFRp3));
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp4));
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5);
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                Integer numValueOf2 = lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp9));
                String strXtQACAHT7 = lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10);
                String strXtQACAHT8 = lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11);
                Integer numValueOf3 = lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp12));
                Integer numValueOf4 = lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp13));
                if (numValueOf4 == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf4.intValue() != 0);
                }
                Long lValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp14));
                int i14 = iZDWsfFRp15;
                long j11 = lNd998wIqeJCB.getLong(i14);
                int i15 = iZDWsfFRp16;
                String strXtQACAHT9 = lNd998wIqeJCB.isNull(i15) ? null : lNd998wIqeJCB.xtQACAHT(i15);
                int i16 = iZDWsfFRp17;
                String strXtQACAHT10 = lNd998wIqeJCB.isNull(i16) ? null : lNd998wIqeJCB.xtQACAHT(i16);
                iZDWsfFRp17 = i16;
                int i17 = iZDWsfFRp18;
                String strXtQACAHT11 = lNd998wIqeJCB.isNull(i17) ? null : lNd998wIqeJCB.xtQACAHT(i17);
                iZDWsfFRp18 = i17;
                int i18 = iZDWsfFRp19;
                String strXtQACAHT12 = lNd998wIqeJCB.isNull(i18) ? null : lNd998wIqeJCB.xtQACAHT(i18);
                iZDWsfFRp19 = i18;
                int i19 = iZDWsfFRp20;
                String strXtQACAHT13 = lNd998wIqeJCB.isNull(i19) ? null : lNd998wIqeJCB.xtQACAHT(i19);
                iZDWsfFRp20 = i19;
                int i20 = iZDWsfFRp21;
                Integer numValueOf5 = lNd998wIqeJCB.isNull(i20) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i20));
                if (numValueOf5 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf5.intValue() != 0);
                }
                int i21 = iZDWsfFRp22;
                String strXtQACAHT14 = lNd998wIqeJCB.isNull(i21) ? null : lNd998wIqeJCB.xtQACAHT(i21);
                int i22 = iZDWsfFRp23;
                String strXtQACAHT15 = lNd998wIqeJCB.isNull(i22) ? null : lNd998wIqeJCB.xtQACAHT(i22);
                int i23 = iZDWsfFRp24;
                String strXtQACAHT16 = lNd998wIqeJCB.isNull(i23) ? null : lNd998wIqeJCB.xtQACAHT(i23);
                iZDWsfFRp24 = i23;
                int i24 = iZDWsfFRp25;
                Integer numValueOf6 = lNd998wIqeJCB.isNull(i24) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i24));
                int i25 = iZDWsfFRp26;
                Integer numValueOf7 = lNd998wIqeJCB.isNull(i25) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i25));
                if (numValueOf7 == null) {
                    boolValueOf3 = null;
                } else {
                    boolValueOf3 = Boolean.valueOf(numValueOf7.intValue() != 0);
                }
                int i26 = iZDWsfFRp27;
                int i27 = (int) lNd998wIqeJCB.getLong(i26);
                int i28 = iZDWsfFRp28;
                int i29 = (int) lNd998wIqeJCB.getLong(i28);
                int i30 = iZDWsfFRp29;
                Integer numValueOf8 = lNd998wIqeJCB.isNull(i30) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i30));
                iZDWsfFRp30 = iZDWsfFRp30;
                String strXtQACAHT17 = lNd998wIqeJCB.isNull(iZDWsfFRp30) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp30);
                iZDWsfFRp31 = iZDWsfFRp31;
                String strXtQACAHT18 = lNd998wIqeJCB.isNull(iZDWsfFRp31) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp31);
                int i31 = iZDWsfFRp32;
                String strXtQACAHT19 = lNd998wIqeJCB.isNull(i31) ? null : lNd998wIqeJCB.xtQACAHT(i31);
                iZDWsfFRp32 = i31;
                int i32 = iZDWsfFRp33;
                String strXtQACAHT20 = lNd998wIqeJCB.isNull(i32) ? null : lNd998wIqeJCB.xtQACAHT(i32);
                iZDWsfFRp33 = i32;
                int i33 = iZDWsfFRp34;
                String strXtQACAHT21 = lNd998wIqeJCB.isNull(i33) ? null : lNd998wIqeJCB.xtQACAHT(i33);
                iZDWsfFRp34 = i33;
                int i34 = iZDWsfFRp35;
                Integer numValueOf9 = lNd998wIqeJCB.isNull(i34) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i34));
                iZDWsfFRp36 = iZDWsfFRp36;
                String strXtQACAHT22 = lNd998wIqeJCB.isNull(iZDWsfFRp36) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp36);
                iZDWsfFRp37 = iZDWsfFRp37;
                String strXtQACAHT23 = lNd998wIqeJCB.isNull(iZDWsfFRp37) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp37);
                iZDWsfFRp35 = i34;
                iZDWsfFRp38 = iZDWsfFRp38;
                Integer numValueOf10 = lNd998wIqeJCB.isNull(iZDWsfFRp38) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp38));
                if (numValueOf10 == null) {
                    boolValueOf4 = null;
                } else {
                    boolValueOf4 = Boolean.valueOf(numValueOf10.intValue() != 0);
                }
                iZDWsfFRp39 = iZDWsfFRp39;
                Integer numValueOf11 = lNd998wIqeJCB.isNull(iZDWsfFRp39) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp39));
                if (numValueOf11 == null) {
                    boolValueOf5 = null;
                } else {
                    boolValueOf5 = Boolean.valueOf(numValueOf11.intValue() != 0);
                }
                iZDWsfFRp40 = iZDWsfFRp40;
                Integer numValueOf12 = lNd998wIqeJCB.isNull(iZDWsfFRp40) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp40));
                int i35 = iZDWsfFRp41;
                Integer numValueOf13 = lNd998wIqeJCB.isNull(i35) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i35));
                int i36 = iZDWsfFRp42;
                Long lValueOf2 = lNd998wIqeJCB.isNull(i36) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i36));
                int i37 = iZDWsfFRp43;
                Long lValueOf3 = lNd998wIqeJCB.isNull(i37) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i37));
                iZDWsfFRp42 = i36;
                int i38 = iZDWsfFRp44;
                String strXtQACAHT24 = lNd998wIqeJCB.isNull(i38) ? null : lNd998wIqeJCB.xtQACAHT(i38);
                iZDWsfFRp44 = i38;
                int i39 = iZDWsfFRp45;
                iZDWsfFRp45 = i39;
                arrayList.add(new ROakya(strXtQACAHT, strXtQACAHT2, dValueOf, numValueOf, strXtQACAHT3, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, numValueOf2, strXtQACAHT7, strXtQACAHT8, numValueOf3, boolValueOf, lValueOf, j11, strXtQACAHT9, strXtQACAHT10, strXtQACAHT11, strXtQACAHT12, strXtQACAHT13, boolValueOf2, strXtQACAHT14, strXtQACAHT15, strXtQACAHT16, numValueOf6, boolValueOf3, i27, i29, numValueOf8, strXtQACAHT17, strXtQACAHT18, strXtQACAHT19, strXtQACAHT20, strXtQACAHT21, numValueOf9, strXtQACAHT22, strXtQACAHT23, boolValueOf4, boolValueOf5, numValueOf12, numValueOf13, lValueOf2, lValueOf3, strXtQACAHT24, lNd998wIqeJCB.isNull(i39) ? null : lNd998wIqeJCB.xtQACAHT(i39)));
                iZDWsfFRp15 = i14;
                iZDWsfFRp43 = i37;
                iZDWsfFRp41 = i35;
                iZDWsfFRp16 = i15;
                iZDWsfFRp27 = i26;
                iZDWsfFRp28 = i28;
                iZDWsfFRp = iZDWsfFRp;
                iZDWsfFRp2 = iZDWsfFRp2;
                iZDWsfFRp3 = iZDWsfFRp3;
                iZDWsfFRp21 = i20;
                iZDWsfFRp22 = i21;
                iZDWsfFRp23 = i22;
                iZDWsfFRp29 = i30;
                iZDWsfFRp25 = i24;
                iZDWsfFRp4 = iZDWsfFRp4;
                iZDWsfFRp26 = i25;
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ List oG3PNj(int i10, int i11, subv8.AAnYcst aAnYcst) throws Throwable {
        subv8.LNd998w lNd998w;
        Boolean boolValueOf;
        int i12;
        String strXtQACAHT;
        int i13;
        String str;
        int i14;
        String str2;
        int i15;
        String str3;
        int i16;
        String str4;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM UthListingEntity WHERE isHiddenTxn = 1 ORDER BY txnDate DESC LIMIT ? OFFSET ?");
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            lNd998wIqeJCB.sMxPLer(2, i11);
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnId");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sourceTxnId");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "amount");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnIndicator");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "identifier");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "countryCode");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mobileNumber");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "secondPartyInfo");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "statusKey");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "narration");
            int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TxnTagBottomSheetV3.STREAM_SOURCE);
            int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p524r4.HicDZW.KEY_TXN_CATEGORY);
            int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "maskAmount");
            int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "docUpdatedDate");
            int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnDate");
            int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "ctasMap");
            int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnActionLabel");
            int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "userInstrumentInfo");
            int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "searchableStrings");
            int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnTag");
            int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isHiddenTxn");
            int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "remarks");
            int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "errorCode");
            int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "repeatPaymentUrl");
            int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnType");
            int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isSelfTransfer");
            int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnMode");
            int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dedupeCategory");
            int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localTxnValidity");
            int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "transactionInstrument");
            int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "firstPartyInfo");
            int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "message");
            int iZDWsfFRp33 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
            int iZDWsfFRp34 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData");
            int iZDWsfFRp35 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "instrumentResId");
            int iZDWsfFRp36 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_1");
            int iZDWsfFRp37 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_2");
            int iZDWsfFRp38 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_1");
            int iZDWsfFRp39 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_2");
            int iZDWsfFRp40 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_1");
            int iZDWsfFRp41 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_2");
            int iZDWsfFRp42 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_1");
            int iZDWsfFRp43 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_2");
            int iZDWsfFRp44 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_1");
            int iZDWsfFRp45 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_2");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                Double dValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(iZDWsfFRp3));
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp4));
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                String strXtQACAHT7 = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                Integer numValueOf2 = lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp9));
                String strXtQACAHT8 = lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10);
                String strXtQACAHT9 = lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11);
                Integer numValueOf3 = lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp12));
                Integer numValueOf4 = lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp13));
                if (numValueOf4 == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf4.intValue() != 0);
                }
                Long lValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp14));
                int i17 = iZDWsfFRp15;
                long j10 = lNd998wIqeJCB.getLong(i17);
                int i18 = iZDWsfFRp16;
                if (lNd998wIqeJCB.isNull(i18)) {
                    i12 = iZDWsfFRp17;
                    strXtQACAHT = null;
                } else {
                    i12 = iZDWsfFRp17;
                    strXtQACAHT = lNd998wIqeJCB.xtQACAHT(i18);
                }
                if (lNd998wIqeJCB.isNull(i12)) {
                    i13 = iZDWsfFRp18;
                    str = null;
                } else {
                    String strXtQACAHT10 = lNd998wIqeJCB.xtQACAHT(i12);
                    i13 = iZDWsfFRp18;
                    str = strXtQACAHT10;
                }
                if (lNd998wIqeJCB.isNull(i13)) {
                    i14 = iZDWsfFRp19;
                    str2 = null;
                } else {
                    String strXtQACAHT11 = lNd998wIqeJCB.xtQACAHT(i13);
                    i14 = iZDWsfFRp19;
                    str2 = strXtQACAHT11;
                }
                if (lNd998wIqeJCB.isNull(i14)) {
                    i15 = iZDWsfFRp20;
                    str3 = null;
                } else {
                    String strXtQACAHT12 = lNd998wIqeJCB.xtQACAHT(i14);
                    i15 = iZDWsfFRp20;
                    str3 = strXtQACAHT12;
                }
                if (lNd998wIqeJCB.isNull(i15)) {
                    i16 = iZDWsfFRp21;
                    str4 = null;
                } else {
                    String strXtQACAHT13 = lNd998wIqeJCB.xtQACAHT(i15);
                    i16 = iZDWsfFRp21;
                    str4 = strXtQACAHT13;
                }
                Integer numValueOf5 = lNd998wIqeJCB.isNull(i16) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i16));
                if (numValueOf5 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf5.intValue() != 0);
                }
                int i19 = iZDWsfFRp22;
                String strXtQACAHT14 = lNd998wIqeJCB.isNull(i19) ? null : lNd998wIqeJCB.xtQACAHT(i19);
                int i20 = iZDWsfFRp23;
                String strXtQACAHT15 = lNd998wIqeJCB.isNull(i20) ? null : lNd998wIqeJCB.xtQACAHT(i20);
                int i21 = i16;
                int i22 = iZDWsfFRp24;
                String strXtQACAHT16 = lNd998wIqeJCB.isNull(i22) ? null : lNd998wIqeJCB.xtQACAHT(i22);
                iZDWsfFRp24 = i22;
                int i23 = iZDWsfFRp25;
                Integer numValueOf6 = lNd998wIqeJCB.isNull(i23) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i23));
                int i24 = iZDWsfFRp26;
                Integer numValueOf7 = lNd998wIqeJCB.isNull(i24) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i24));
                if (numValueOf7 == null) {
                    boolValueOf3 = null;
                } else {
                    boolValueOf3 = Boolean.valueOf(numValueOf7.intValue() != 0);
                }
                int i25 = iZDWsfFRp27;
                int i26 = (int) lNd998wIqeJCB.getLong(i25);
                int i27 = iZDWsfFRp28;
                int i28 = (int) lNd998wIqeJCB.getLong(i27);
                int i29 = iZDWsfFRp29;
                Integer numValueOf8 = lNd998wIqeJCB.isNull(i29) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i29));
                int i30 = iZDWsfFRp30;
                String strXtQACAHT17 = lNd998wIqeJCB.isNull(i30) ? null : lNd998wIqeJCB.xtQACAHT(i30);
                iZDWsfFRp31 = iZDWsfFRp31;
                String strXtQACAHT18 = lNd998wIqeJCB.isNull(iZDWsfFRp31) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp31);
                iZDWsfFRp30 = i30;
                int i31 = iZDWsfFRp32;
                String strXtQACAHT19 = lNd998wIqeJCB.isNull(i31) ? null : lNd998wIqeJCB.xtQACAHT(i31);
                iZDWsfFRp32 = i31;
                int i32 = iZDWsfFRp33;
                String strXtQACAHT20 = lNd998wIqeJCB.isNull(i32) ? null : lNd998wIqeJCB.xtQACAHT(i32);
                iZDWsfFRp33 = i32;
                int i33 = iZDWsfFRp34;
                String strXtQACAHT21 = lNd998wIqeJCB.isNull(i33) ? null : lNd998wIqeJCB.xtQACAHT(i33);
                iZDWsfFRp34 = i33;
                int i34 = iZDWsfFRp35;
                Integer numValueOf9 = lNd998wIqeJCB.isNull(i34) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i34));
                iZDWsfFRp36 = iZDWsfFRp36;
                String strXtQACAHT22 = lNd998wIqeJCB.isNull(iZDWsfFRp36) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp36);
                iZDWsfFRp37 = iZDWsfFRp37;
                String strXtQACAHT23 = lNd998wIqeJCB.isNull(iZDWsfFRp37) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp37);
                iZDWsfFRp35 = i34;
                int i35 = iZDWsfFRp38;
                Integer numValueOf10 = lNd998wIqeJCB.isNull(i35) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i35));
                if (numValueOf10 == null) {
                    boolValueOf4 = null;
                } else {
                    boolValueOf4 = Boolean.valueOf(numValueOf10.intValue() != 0);
                }
                iZDWsfFRp39 = iZDWsfFRp39;
                Integer numValueOf11 = lNd998wIqeJCB.isNull(iZDWsfFRp39) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp39));
                if (numValueOf11 == null) {
                    boolValueOf5 = null;
                } else {
                    boolValueOf5 = Boolean.valueOf(numValueOf11.intValue() != 0);
                }
                iZDWsfFRp40 = iZDWsfFRp40;
                Integer numValueOf12 = lNd998wIqeJCB.isNull(iZDWsfFRp40) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp40));
                int i36 = iZDWsfFRp41;
                Integer numValueOf13 = lNd998wIqeJCB.isNull(i36) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i36));
                int i37 = iZDWsfFRp42;
                Long lValueOf2 = lNd998wIqeJCB.isNull(i37) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i37));
                int i38 = iZDWsfFRp43;
                Long lValueOf3 = lNd998wIqeJCB.isNull(i38) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i38));
                iZDWsfFRp41 = i36;
                int i39 = iZDWsfFRp44;
                String strXtQACAHT24 = lNd998wIqeJCB.isNull(i39) ? null : lNd998wIqeJCB.xtQACAHT(i39);
                iZDWsfFRp44 = i39;
                int i40 = iZDWsfFRp45;
                lNd998w = lNd998wIqeJCB;
                try {
                    arrayList.add(new ROakya(strXtQACAHT2, strXtQACAHT3, dValueOf, numValueOf, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, strXtQACAHT7, numValueOf2, strXtQACAHT8, strXtQACAHT9, numValueOf3, boolValueOf, lValueOf, j10, strXtQACAHT, str, str2, str3, str4, boolValueOf2, strXtQACAHT14, strXtQACAHT15, strXtQACAHT16, numValueOf6, boolValueOf3, i26, i28, numValueOf8, strXtQACAHT17, strXtQACAHT18, strXtQACAHT19, strXtQACAHT20, strXtQACAHT21, numValueOf9, strXtQACAHT22, strXtQACAHT23, boolValueOf4, boolValueOf5, numValueOf12, numValueOf13, lValueOf2, lValueOf3, strXtQACAHT24, lNd998wIqeJCB.isNull(i40) ? null : lNd998wIqeJCB.xtQACAHT(i40)));
                    iZDWsfFRp38 = i35;
                    iZDWsfFRp4 = iZDWsfFRp4;
                    iZDWsfFRp26 = i24;
                    iZDWsfFRp27 = i25;
                    iZDWsfFRp28 = i27;
                    iZDWsfFRp29 = i29;
                    iZDWsfFRp45 = i40;
                    iZDWsfFRp43 = i38;
                    iZDWsfFRp15 = i17;
                    iZDWsfFRp17 = i12;
                    iZDWsfFRp18 = i13;
                    iZDWsfFRp19 = i14;
                    iZDWsfFRp20 = i15;
                    iZDWsfFRp21 = i21;
                    iZDWsfFRp22 = i19;
                    iZDWsfFRp23 = i20;
                    lNd998wIqeJCB = lNd998w;
                    iZDWsfFRp = iZDWsfFRp;
                    iZDWsfFRp25 = i23;
                    iZDWsfFRp3 = iZDWsfFRp3;
                    iZDWsfFRp42 = i37;
                    iZDWsfFRp2 = iZDWsfFRp2;
                    iZDWsfFRp16 = i18;
                } catch (Throwable th2) {
                    th = th2;
                    lNd998w.close();
                    throw th;
                }
            }
            lNd998wIqeJCB.close();
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
            lNd998w = lNd998wIqeJCB;
        }
    }

    public static /* synthetic */ Integer oZuW0(boolean z10, String str, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("\n        SELECT COUNT(*)\n        FROM UthListingEntity\n        WHERE (\n            (? = 1 AND isSelfTransfer = 1)\n            OR\n            (? = 0 AND ? IS NOT NULL AND LOWER(identifier) = ?)\n        )\n        AND isHiddenTxn != 1\n        ");
        long j10 = z10 ? 1L : 0L;
        try {
            lNd998wIqeJCB.sMxPLer(1, j10);
            lNd998wIqeJCB.sMxPLer(2, j10);
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(3);
            } else {
                lNd998wIqeJCB.mdZSo(3, str);
            }
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(4);
            } else {
                lNd998wIqeJCB.mdZSo(4, str);
            }
            Integer numValueOf = null;
            if (lNd998wIqeJCB.iQJlO() && !lNd998wIqeJCB.isNull(0)) {
                numValueOf = Integer.valueOf((int) lNd998wIqeJCB.getLong(0));
            }
            return numValueOf;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ List pGHyP(long j10, long j11, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("\n        SELECT txnTag AS tag, SUM(amount) AS totalAmount, COUNT(*) AS txnCount\n        FROM UthListingEntity\n        WHERE txnDate BETWEEN ? AND ?\n        AND txnIndicator = 2\n        AND statusKey = 2\n        AND isHiddenTxn != 1\n        AND txnTag IS NOT NULL AND TRIM(txnTag) != ''\n        GROUP BY txnTag\n        ORDER BY totalAmount DESC\n    ");
        try {
            lNd998wIqeJCB.sMxPLer(1, j10);
            lNd998wIqeJCB.sMxPLer(2, j11);
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                Double dValueOf = null;
                String strXtQACAHT = lNd998wIqeJCB.isNull(0) ? null : lNd998wIqeJCB.xtQACAHT(0);
                if (!lNd998wIqeJCB.isNull(1)) {
                    dValueOf = Double.valueOf(lNd998wIqeJCB.getDouble(1));
                }
                arrayList.add(new MonthlyTagSpend(strXtQACAHT, dValueOf, (int) lNd998wIqeJCB.getLong(2)));
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ List pIeOLUO0(subv8.AAnYcst aAnYcst) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM UthListingEntity WHERE verticalId != 'TPAP_PASSBOOK'");
        try {
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnId");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sourceTxnId");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "amount");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnIndicator");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "identifier");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "countryCode");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mobileNumber");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "secondPartyInfo");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "statusKey");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "narration");
            int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TxnTagBottomSheetV3.STREAM_SOURCE);
            int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p524r4.HicDZW.KEY_TXN_CATEGORY);
            int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "maskAmount");
            int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "docUpdatedDate");
            int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnDate");
            int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "ctasMap");
            int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnActionLabel");
            int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "userInstrumentInfo");
            int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "searchableStrings");
            int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnTag");
            int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isHiddenTxn");
            int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "remarks");
            int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "errorCode");
            int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "repeatPaymentUrl");
            int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnType");
            int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isSelfTransfer");
            int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnMode");
            int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dedupeCategory");
            int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localTxnValidity");
            int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "transactionInstrument");
            int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "firstPartyInfo");
            int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "message");
            int iZDWsfFRp33 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
            int iZDWsfFRp34 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData");
            int iZDWsfFRp35 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "instrumentResId");
            int iZDWsfFRp36 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_1");
            int iZDWsfFRp37 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_2");
            int iZDWsfFRp38 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_1");
            int iZDWsfFRp39 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_2");
            int iZDWsfFRp40 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_1");
            int iZDWsfFRp41 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_2");
            int iZDWsfFRp42 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_1");
            int iZDWsfFRp43 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_2");
            int iZDWsfFRp44 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_1");
            int iZDWsfFRp45 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_2");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                Double dValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(iZDWsfFRp3));
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp4));
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5);
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                Integer numValueOf2 = lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp9));
                String strXtQACAHT7 = lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10);
                String strXtQACAHT8 = lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11);
                Integer numValueOf3 = lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp12));
                Integer numValueOf4 = lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp13));
                if (numValueOf4 == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf4.intValue() != 0);
                }
                Long lValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp14));
                int i10 = iZDWsfFRp15;
                long j10 = lNd998wIqeJCB.getLong(i10);
                int i11 = iZDWsfFRp16;
                String strXtQACAHT9 = lNd998wIqeJCB.isNull(i11) ? null : lNd998wIqeJCB.xtQACAHT(i11);
                int i12 = iZDWsfFRp;
                int i13 = iZDWsfFRp17;
                String strXtQACAHT10 = lNd998wIqeJCB.isNull(i13) ? null : lNd998wIqeJCB.xtQACAHT(i13);
                iZDWsfFRp17 = i13;
                int i14 = iZDWsfFRp18;
                String strXtQACAHT11 = lNd998wIqeJCB.isNull(i14) ? null : lNd998wIqeJCB.xtQACAHT(i14);
                iZDWsfFRp18 = i14;
                int i15 = iZDWsfFRp19;
                String strXtQACAHT12 = lNd998wIqeJCB.isNull(i15) ? null : lNd998wIqeJCB.xtQACAHT(i15);
                iZDWsfFRp19 = i15;
                int i16 = iZDWsfFRp20;
                String strXtQACAHT13 = lNd998wIqeJCB.isNull(i16) ? null : lNd998wIqeJCB.xtQACAHT(i16);
                iZDWsfFRp20 = i16;
                int i17 = iZDWsfFRp21;
                Integer numValueOf5 = lNd998wIqeJCB.isNull(i17) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i17));
                if (numValueOf5 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf5.intValue() != 0);
                }
                int i18 = iZDWsfFRp22;
                String strXtQACAHT14 = lNd998wIqeJCB.isNull(i18) ? null : lNd998wIqeJCB.xtQACAHT(i18);
                int i19 = iZDWsfFRp23;
                String strXtQACAHT15 = lNd998wIqeJCB.isNull(i19) ? null : lNd998wIqeJCB.xtQACAHT(i19);
                int i20 = iZDWsfFRp24;
                String strXtQACAHT16 = lNd998wIqeJCB.isNull(i20) ? null : lNd998wIqeJCB.xtQACAHT(i20);
                iZDWsfFRp24 = i20;
                int i21 = iZDWsfFRp25;
                Integer numValueOf6 = lNd998wIqeJCB.isNull(i21) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i21));
                int i22 = iZDWsfFRp26;
                Integer numValueOf7 = lNd998wIqeJCB.isNull(i22) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i22));
                if (numValueOf7 == null) {
                    boolValueOf3 = null;
                } else {
                    boolValueOf3 = Boolean.valueOf(numValueOf7.intValue() != 0);
                }
                int i23 = iZDWsfFRp27;
                int i24 = iZDWsfFRp5;
                int i25 = (int) lNd998wIqeJCB.getLong(i23);
                int i26 = iZDWsfFRp28;
                int i27 = (int) lNd998wIqeJCB.getLong(i26);
                int i28 = iZDWsfFRp29;
                Integer numValueOf8 = lNd998wIqeJCB.isNull(i28) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i28));
                int i29 = iZDWsfFRp30;
                String strXtQACAHT17 = lNd998wIqeJCB.isNull(i29) ? null : lNd998wIqeJCB.xtQACAHT(i29);
                int i30 = iZDWsfFRp31;
                String strXtQACAHT18 = lNd998wIqeJCB.isNull(i30) ? null : lNd998wIqeJCB.xtQACAHT(i30);
                int i31 = iZDWsfFRp32;
                String strXtQACAHT19 = lNd998wIqeJCB.isNull(i31) ? null : lNd998wIqeJCB.xtQACAHT(i31);
                iZDWsfFRp32 = i31;
                int i32 = iZDWsfFRp33;
                String strXtQACAHT20 = lNd998wIqeJCB.isNull(i32) ? null : lNd998wIqeJCB.xtQACAHT(i32);
                iZDWsfFRp33 = i32;
                int i33 = iZDWsfFRp34;
                String strXtQACAHT21 = lNd998wIqeJCB.isNull(i33) ? null : lNd998wIqeJCB.xtQACAHT(i33);
                iZDWsfFRp34 = i33;
                int i34 = iZDWsfFRp35;
                Integer numValueOf9 = lNd998wIqeJCB.isNull(i34) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i34));
                iZDWsfFRp36 = iZDWsfFRp36;
                String strXtQACAHT22 = lNd998wIqeJCB.isNull(iZDWsfFRp36) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp36);
                iZDWsfFRp37 = iZDWsfFRp37;
                String strXtQACAHT23 = lNd998wIqeJCB.isNull(iZDWsfFRp37) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp37);
                iZDWsfFRp35 = i34;
                int i35 = iZDWsfFRp38;
                Integer numValueOf10 = lNd998wIqeJCB.isNull(i35) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i35));
                if (numValueOf10 == null) {
                    boolValueOf4 = null;
                } else {
                    boolValueOf4 = Boolean.valueOf(numValueOf10.intValue() != 0);
                }
                int i36 = iZDWsfFRp39;
                Integer numValueOf11 = lNd998wIqeJCB.isNull(i36) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i36));
                if (numValueOf11 == null) {
                    boolValueOf5 = null;
                } else {
                    boolValueOf5 = Boolean.valueOf(numValueOf11.intValue() != 0);
                }
                iZDWsfFRp40 = iZDWsfFRp40;
                Integer numValueOf12 = lNd998wIqeJCB.isNull(iZDWsfFRp40) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp40));
                int i37 = iZDWsfFRp41;
                Integer numValueOf13 = lNd998wIqeJCB.isNull(i37) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i37));
                int i38 = iZDWsfFRp42;
                Long lValueOf2 = lNd998wIqeJCB.isNull(i38) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i38));
                int i39 = iZDWsfFRp43;
                Long lValueOf3 = lNd998wIqeJCB.isNull(i39) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i39));
                int i40 = iZDWsfFRp44;
                String strXtQACAHT24 = lNd998wIqeJCB.isNull(i40) ? null : lNd998wIqeJCB.xtQACAHT(i40);
                iZDWsfFRp44 = i40;
                int i41 = iZDWsfFRp45;
                iZDWsfFRp45 = i41;
                arrayList.add(new ROakya(strXtQACAHT, strXtQACAHT2, dValueOf, numValueOf, strXtQACAHT3, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, numValueOf2, strXtQACAHT7, strXtQACAHT8, numValueOf3, boolValueOf, lValueOf, j10, strXtQACAHT9, strXtQACAHT10, strXtQACAHT11, strXtQACAHT12, strXtQACAHT13, boolValueOf2, strXtQACAHT14, strXtQACAHT15, strXtQACAHT16, numValueOf6, boolValueOf3, i25, i27, numValueOf8, strXtQACAHT17, strXtQACAHT18, strXtQACAHT19, strXtQACAHT20, strXtQACAHT21, numValueOf9, strXtQACAHT22, strXtQACAHT23, boolValueOf4, boolValueOf5, numValueOf12, numValueOf13, lValueOf2, lValueOf3, strXtQACAHT24, lNd998wIqeJCB.isNull(i41) ? null : lNd998wIqeJCB.xtQACAHT(i41)));
                iZDWsfFRp42 = i38;
                iZDWsfFRp43 = i39;
                iZDWsfFRp = i12;
                iZDWsfFRp15 = i10;
                iZDWsfFRp21 = i17;
                iZDWsfFRp22 = i18;
                iZDWsfFRp23 = i19;
                iZDWsfFRp25 = i21;
                iZDWsfFRp30 = i29;
                iZDWsfFRp38 = i35;
                iZDWsfFRp2 = iZDWsfFRp2;
                iZDWsfFRp3 = iZDWsfFRp3;
                iZDWsfFRp16 = i11;
                iZDWsfFRp41 = i37;
                iZDWsfFRp4 = iZDWsfFRp4;
                iZDWsfFRp26 = i22;
                iZDWsfFRp28 = i26;
                iZDWsfFRp29 = i28;
                iZDWsfFRp31 = i30;
                iZDWsfFRp39 = i36;
                iZDWsfFRp5 = i24;
                iZDWsfFRp27 = i23;
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Long pe41HzYS(long j10, int i10, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("\n        SELECT docUpdatedDate FROM UthListingEntity WHERE verticalId = 'TPAP_PASSBOOK' AND\n        docUpdatedDate<=? ORDER by docUpdatedDate DESC LIMIT ?\n        ");
        try {
            lNd998wIqeJCB.sMxPLer(1, j10);
            lNd998wIqeJCB.sMxPLer(2, i10);
            Long lValueOf = null;
            if (lNd998wIqeJCB.iQJlO() && !lNd998wIqeJCB.isNull(0)) {
                lValueOf = Long.valueOf(lNd998wIqeJCB.getLong(0));
            }
            return lValueOf;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ List pfHToxF(String str, long j10, List list, int i10, int i11, subv8.AAnYcst aAnYcst) throws Throwable {
        subv8.LNd998w lNd998w;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB(str);
        try {
            lNd998wIqeJCB.sMxPLer(1, j10);
            Iterator it2 = list.iterator();
            int i12 = 2;
            while (it2.hasNext()) {
                Integer num = (Integer) it2.next();
                if (num == null) {
                    lNd998wIqeJCB.eImdmIyv(i12);
                } else {
                    lNd998wIqeJCB.sMxPLer(i12, num.intValue());
                }
                i12++;
            }
            lNd998wIqeJCB.sMxPLer(i10 + 2, i11);
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnId");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sourceTxnId");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "amount");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnIndicator");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "identifier");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "countryCode");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mobileNumber");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "secondPartyInfo");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "statusKey");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "narration");
            int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TxnTagBottomSheetV3.STREAM_SOURCE);
            int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p524r4.HicDZW.KEY_TXN_CATEGORY);
            int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "maskAmount");
            int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "docUpdatedDate");
            int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnDate");
            int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "ctasMap");
            int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnActionLabel");
            int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "userInstrumentInfo");
            int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "searchableStrings");
            int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnTag");
            int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isHiddenTxn");
            int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "remarks");
            int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "errorCode");
            int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "repeatPaymentUrl");
            int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnType");
            int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isSelfTransfer");
            int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnMode");
            int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dedupeCategory");
            int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localTxnValidity");
            int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "transactionInstrument");
            int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, LXsi.riuGpnllsoF);
            int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "message");
            int iZDWsfFRp33 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
            int iZDWsfFRp34 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData");
            int iZDWsfFRp35 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "instrumentResId");
            int iZDWsfFRp36 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_1");
            int iZDWsfFRp37 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_2");
            int iZDWsfFRp38 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_1");
            int iZDWsfFRp39 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_2");
            int iZDWsfFRp40 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_1");
            int iZDWsfFRp41 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_2");
            int iZDWsfFRp42 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_1");
            int iZDWsfFRp43 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_2");
            int iZDWsfFRp44 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_1");
            int iZDWsfFRp45 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_2");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                Double dValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(iZDWsfFRp3));
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp4));
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5);
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                Integer numValueOf2 = lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp9));
                String strXtQACAHT7 = lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10);
                String strXtQACAHT8 = lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11);
                Integer numValueOf3 = lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp12));
                Integer numValueOf4 = lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp13));
                if (numValueOf4 == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf4.intValue() != 0);
                }
                Long lValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp14));
                int i13 = iZDWsfFRp15;
                long j11 = lNd998wIqeJCB.getLong(i13);
                int i14 = iZDWsfFRp16;
                String strXtQACAHT9 = lNd998wIqeJCB.isNull(i14) ? null : lNd998wIqeJCB.xtQACAHT(i14);
                int i15 = iZDWsfFRp17;
                String strXtQACAHT10 = lNd998wIqeJCB.isNull(i15) ? null : lNd998wIqeJCB.xtQACAHT(i15);
                iZDWsfFRp17 = i15;
                int i16 = iZDWsfFRp18;
                String strXtQACAHT11 = lNd998wIqeJCB.isNull(i16) ? null : lNd998wIqeJCB.xtQACAHT(i16);
                iZDWsfFRp18 = i16;
                int i17 = iZDWsfFRp19;
                String strXtQACAHT12 = lNd998wIqeJCB.isNull(i17) ? null : lNd998wIqeJCB.xtQACAHT(i17);
                iZDWsfFRp19 = i17;
                int i18 = iZDWsfFRp20;
                String strXtQACAHT13 = lNd998wIqeJCB.isNull(i18) ? null : lNd998wIqeJCB.xtQACAHT(i18);
                iZDWsfFRp20 = i18;
                int i19 = iZDWsfFRp21;
                Integer numValueOf5 = lNd998wIqeJCB.isNull(i19) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i19));
                if (numValueOf5 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf5.intValue() != 0);
                }
                int i20 = iZDWsfFRp22;
                String strXtQACAHT14 = lNd998wIqeJCB.isNull(i20) ? null : lNd998wIqeJCB.xtQACAHT(i20);
                int i21 = iZDWsfFRp23;
                String strXtQACAHT15 = lNd998wIqeJCB.isNull(i21) ? null : lNd998wIqeJCB.xtQACAHT(i21);
                int i22 = iZDWsfFRp24;
                String strXtQACAHT16 = lNd998wIqeJCB.isNull(i22) ? null : lNd998wIqeJCB.xtQACAHT(i22);
                iZDWsfFRp24 = i22;
                int i23 = iZDWsfFRp25;
                Integer numValueOf6 = lNd998wIqeJCB.isNull(i23) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i23));
                int i24 = iZDWsfFRp26;
                Integer numValueOf7 = lNd998wIqeJCB.isNull(i24) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i24));
                if (numValueOf7 == null) {
                    boolValueOf3 = null;
                } else {
                    boolValueOf3 = Boolean.valueOf(numValueOf7.intValue() != 0);
                }
                int i25 = iZDWsfFRp27;
                int i26 = (int) lNd998wIqeJCB.getLong(i25);
                int i27 = iZDWsfFRp28;
                int i28 = (int) lNd998wIqeJCB.getLong(i27);
                int i29 = iZDWsfFRp29;
                Integer numValueOf8 = lNd998wIqeJCB.isNull(i29) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i29));
                int i30 = iZDWsfFRp30;
                String strXtQACAHT17 = lNd998wIqeJCB.isNull(i30) ? null : lNd998wIqeJCB.xtQACAHT(i30);
                iZDWsfFRp31 = iZDWsfFRp31;
                String strXtQACAHT18 = lNd998wIqeJCB.isNull(iZDWsfFRp31) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp31);
                iZDWsfFRp30 = i30;
                int i31 = iZDWsfFRp32;
                String strXtQACAHT19 = lNd998wIqeJCB.isNull(i31) ? null : lNd998wIqeJCB.xtQACAHT(i31);
                iZDWsfFRp32 = i31;
                int i32 = iZDWsfFRp33;
                String strXtQACAHT20 = lNd998wIqeJCB.isNull(i32) ? null : lNd998wIqeJCB.xtQACAHT(i32);
                iZDWsfFRp33 = i32;
                int i33 = iZDWsfFRp34;
                String strXtQACAHT21 = lNd998wIqeJCB.isNull(i33) ? null : lNd998wIqeJCB.xtQACAHT(i33);
                iZDWsfFRp34 = i33;
                int i34 = iZDWsfFRp35;
                Integer numValueOf9 = lNd998wIqeJCB.isNull(i34) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i34));
                iZDWsfFRp36 = iZDWsfFRp36;
                String strXtQACAHT22 = lNd998wIqeJCB.isNull(iZDWsfFRp36) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp36);
                iZDWsfFRp37 = iZDWsfFRp37;
                String strXtQACAHT23 = lNd998wIqeJCB.isNull(iZDWsfFRp37) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp37);
                iZDWsfFRp35 = i34;
                int i35 = iZDWsfFRp38;
                Integer numValueOf10 = lNd998wIqeJCB.isNull(i35) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i35));
                if (numValueOf10 == null) {
                    boolValueOf4 = null;
                } else {
                    boolValueOf4 = Boolean.valueOf(numValueOf10.intValue() != 0);
                }
                iZDWsfFRp39 = iZDWsfFRp39;
                Integer numValueOf11 = lNd998wIqeJCB.isNull(iZDWsfFRp39) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp39));
                if (numValueOf11 == null) {
                    boolValueOf5 = null;
                } else {
                    boolValueOf5 = Boolean.valueOf(numValueOf11.intValue() != 0);
                }
                iZDWsfFRp40 = iZDWsfFRp40;
                Integer numValueOf12 = lNd998wIqeJCB.isNull(iZDWsfFRp40) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp40));
                int i36 = iZDWsfFRp41;
                Integer numValueOf13 = lNd998wIqeJCB.isNull(i36) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i36));
                int i37 = iZDWsfFRp42;
                Long lValueOf2 = lNd998wIqeJCB.isNull(i37) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i37));
                int i38 = iZDWsfFRp43;
                Long lValueOf3 = lNd998wIqeJCB.isNull(i38) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i38));
                iZDWsfFRp41 = i36;
                int i39 = iZDWsfFRp44;
                String strXtQACAHT24 = lNd998wIqeJCB.isNull(i39) ? null : lNd998wIqeJCB.xtQACAHT(i39);
                iZDWsfFRp44 = i39;
                int i40 = iZDWsfFRp45;
                lNd998w = lNd998wIqeJCB;
                try {
                    arrayList.add(new ROakya(strXtQACAHT, strXtQACAHT2, dValueOf, numValueOf, strXtQACAHT3, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, numValueOf2, strXtQACAHT7, strXtQACAHT8, numValueOf3, boolValueOf, lValueOf, j11, strXtQACAHT9, strXtQACAHT10, strXtQACAHT11, strXtQACAHT12, strXtQACAHT13, boolValueOf2, strXtQACAHT14, strXtQACAHT15, strXtQACAHT16, numValueOf6, boolValueOf3, i26, i28, numValueOf8, strXtQACAHT17, strXtQACAHT18, strXtQACAHT19, strXtQACAHT20, strXtQACAHT21, numValueOf9, strXtQACAHT22, strXtQACAHT23, boolValueOf4, boolValueOf5, numValueOf12, numValueOf13, lValueOf2, lValueOf3, strXtQACAHT24, lNd998wIqeJCB.isNull(i40) ? null : lNd998wIqeJCB.xtQACAHT(i40)));
                    iZDWsfFRp38 = i35;
                    iZDWsfFRp4 = iZDWsfFRp4;
                    iZDWsfFRp26 = i24;
                    iZDWsfFRp27 = i25;
                    iZDWsfFRp28 = i27;
                    iZDWsfFRp29 = i29;
                    iZDWsfFRp15 = i13;
                    iZDWsfFRp45 = i40;
                    iZDWsfFRp43 = i38;
                    iZDWsfFRp3 = iZDWsfFRp3;
                    iZDWsfFRp21 = i19;
                    iZDWsfFRp22 = i20;
                    iZDWsfFRp23 = i21;
                    lNd998wIqeJCB = lNd998w;
                    iZDWsfFRp = iZDWsfFRp;
                    iZDWsfFRp16 = i14;
                    iZDWsfFRp25 = i23;
                    iZDWsfFRp42 = i37;
                    iZDWsfFRp2 = iZDWsfFRp2;
                } catch (Throwable th2) {
                    th = th2;
                    lNd998w.close();
                    throw th;
                }
            }
            lNd998wIqeJCB.close();
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
            lNd998w = lNd998wIqeJCB;
        }
    }

    public static /* synthetic */ Integer pjLCAo(long j10, long j11, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT count(*) FROM UthListingEntity WHERE docUpdatedDate BETWEEN ? AND ?");
        try {
            lNd998wIqeJCB.sMxPLer(1, j10);
            lNd998wIqeJCB.sMxPLer(2, j11);
            Integer numValueOf = null;
            if (lNd998wIqeJCB.iQJlO() && !lNd998wIqeJCB.isNull(0)) {
                numValueOf = Integer.valueOf((int) lNd998wIqeJCB.getLong(0));
            }
            return numValueOf;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ List pv6OM(int i10, Integer num, long j10, Integer num2, int i11, subv8.AAnYcst aAnYcst) throws Throwable {
        subv8.LNd998w lNd998w;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("\n        SELECT * FROM UthListingEntity where sourceTxnId IN (SELECT sourceTxnId FROM UthInstrumentEntity WHERE\n        instrumentType = ? AND subInstrumentType IS ?) AND txnDate >= ?\n        AND txnIndicator = ? ORDER BY txnDate DESC LIMIT ?\n        ");
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            if (num == null) {
                lNd998wIqeJCB.eImdmIyv(2);
            } else {
                lNd998wIqeJCB.sMxPLer(2, num.intValue());
            }
            lNd998wIqeJCB.sMxPLer(3, j10);
            if (num2 == null) {
                lNd998wIqeJCB.eImdmIyv(4);
            } else {
                lNd998wIqeJCB.sMxPLer(4, num2.intValue());
            }
            lNd998wIqeJCB.sMxPLer(5, i11);
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnId");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sourceTxnId");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "amount");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnIndicator");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "identifier");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "countryCode");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mobileNumber");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "secondPartyInfo");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "statusKey");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "narration");
            int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TxnTagBottomSheetV3.STREAM_SOURCE);
            int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p524r4.HicDZW.KEY_TXN_CATEGORY);
            int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "maskAmount");
            int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "docUpdatedDate");
            int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnDate");
            int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "ctasMap");
            int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnActionLabel");
            int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "userInstrumentInfo");
            int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "searchableStrings");
            int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnTag");
            int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isHiddenTxn");
            int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "remarks");
            int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "errorCode");
            int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "repeatPaymentUrl");
            int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnType");
            int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isSelfTransfer");
            int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnMode");
            int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dedupeCategory");
            int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localTxnValidity");
            int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "transactionInstrument");
            int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "firstPartyInfo");
            int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "message");
            int iZDWsfFRp33 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
            int iZDWsfFRp34 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData");
            int iZDWsfFRp35 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "instrumentResId");
            int iZDWsfFRp36 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_1");
            int iZDWsfFRp37 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_2");
            int iZDWsfFRp38 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_1");
            int iZDWsfFRp39 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_2");
            int iZDWsfFRp40 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_1");
            int iZDWsfFRp41 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_2");
            int iZDWsfFRp42 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_1");
            int iZDWsfFRp43 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_2");
            int iZDWsfFRp44 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_1");
            int iZDWsfFRp45 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_2");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                Double dValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(iZDWsfFRp3));
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp4));
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5);
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                Integer numValueOf2 = lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp9));
                String strXtQACAHT7 = lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10);
                String strXtQACAHT8 = lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11);
                Integer numValueOf3 = lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp12));
                Integer numValueOf4 = lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp13));
                if (numValueOf4 == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf4.intValue() != 0);
                }
                Long lValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp14));
                int i12 = iZDWsfFRp15;
                long j11 = lNd998wIqeJCB.getLong(i12);
                int i13 = iZDWsfFRp16;
                String strXtQACAHT9 = lNd998wIqeJCB.isNull(i13) ? null : lNd998wIqeJCB.xtQACAHT(i13);
                int i14 = iZDWsfFRp17;
                String strXtQACAHT10 = lNd998wIqeJCB.isNull(i14) ? null : lNd998wIqeJCB.xtQACAHT(i14);
                iZDWsfFRp17 = i14;
                int i15 = iZDWsfFRp18;
                String strXtQACAHT11 = lNd998wIqeJCB.isNull(i15) ? null : lNd998wIqeJCB.xtQACAHT(i15);
                iZDWsfFRp18 = i15;
                int i16 = iZDWsfFRp19;
                String strXtQACAHT12 = lNd998wIqeJCB.isNull(i16) ? null : lNd998wIqeJCB.xtQACAHT(i16);
                iZDWsfFRp19 = i16;
                int i17 = iZDWsfFRp20;
                String strXtQACAHT13 = lNd998wIqeJCB.isNull(i17) ? null : lNd998wIqeJCB.xtQACAHT(i17);
                iZDWsfFRp20 = i17;
                int i18 = iZDWsfFRp21;
                Integer numValueOf5 = lNd998wIqeJCB.isNull(i18) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i18));
                if (numValueOf5 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf5.intValue() != 0);
                }
                int i19 = iZDWsfFRp22;
                String strXtQACAHT14 = lNd998wIqeJCB.isNull(i19) ? null : lNd998wIqeJCB.xtQACAHT(i19);
                int i20 = iZDWsfFRp23;
                String strXtQACAHT15 = lNd998wIqeJCB.isNull(i20) ? null : lNd998wIqeJCB.xtQACAHT(i20);
                int i21 = iZDWsfFRp24;
                String strXtQACAHT16 = lNd998wIqeJCB.isNull(i21) ? null : lNd998wIqeJCB.xtQACAHT(i21);
                iZDWsfFRp24 = i21;
                int i22 = iZDWsfFRp25;
                Integer numValueOf6 = lNd998wIqeJCB.isNull(i22) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i22));
                int i23 = iZDWsfFRp26;
                Integer numValueOf7 = lNd998wIqeJCB.isNull(i23) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i23));
                if (numValueOf7 == null) {
                    boolValueOf3 = null;
                } else {
                    boolValueOf3 = Boolean.valueOf(numValueOf7.intValue() != 0);
                }
                int i24 = iZDWsfFRp27;
                int i25 = (int) lNd998wIqeJCB.getLong(i24);
                int i26 = iZDWsfFRp28;
                int i27 = (int) lNd998wIqeJCB.getLong(i26);
                int i28 = iZDWsfFRp29;
                Integer numValueOf8 = lNd998wIqeJCB.isNull(i28) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i28));
                int i29 = iZDWsfFRp30;
                String strXtQACAHT17 = lNd998wIqeJCB.isNull(i29) ? null : lNd998wIqeJCB.xtQACAHT(i29);
                iZDWsfFRp31 = iZDWsfFRp31;
                String strXtQACAHT18 = lNd998wIqeJCB.isNull(iZDWsfFRp31) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp31);
                iZDWsfFRp30 = i29;
                int i30 = iZDWsfFRp32;
                String strXtQACAHT19 = lNd998wIqeJCB.isNull(i30) ? null : lNd998wIqeJCB.xtQACAHT(i30);
                iZDWsfFRp32 = i30;
                int i31 = iZDWsfFRp33;
                String strXtQACAHT20 = lNd998wIqeJCB.isNull(i31) ? null : lNd998wIqeJCB.xtQACAHT(i31);
                iZDWsfFRp33 = i31;
                int i32 = iZDWsfFRp34;
                String strXtQACAHT21 = lNd998wIqeJCB.isNull(i32) ? null : lNd998wIqeJCB.xtQACAHT(i32);
                iZDWsfFRp34 = i32;
                int i33 = iZDWsfFRp35;
                Integer numValueOf9 = lNd998wIqeJCB.isNull(i33) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i33));
                iZDWsfFRp36 = iZDWsfFRp36;
                String strXtQACAHT22 = lNd998wIqeJCB.isNull(iZDWsfFRp36) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp36);
                iZDWsfFRp37 = iZDWsfFRp37;
                String strXtQACAHT23 = lNd998wIqeJCB.isNull(iZDWsfFRp37) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp37);
                iZDWsfFRp35 = i33;
                int i34 = iZDWsfFRp38;
                Integer numValueOf10 = lNd998wIqeJCB.isNull(i34) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i34));
                if (numValueOf10 == null) {
                    boolValueOf4 = null;
                } else {
                    boolValueOf4 = Boolean.valueOf(numValueOf10.intValue() != 0);
                }
                iZDWsfFRp39 = iZDWsfFRp39;
                Integer numValueOf11 = lNd998wIqeJCB.isNull(iZDWsfFRp39) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp39));
                if (numValueOf11 == null) {
                    boolValueOf5 = null;
                } else {
                    boolValueOf5 = Boolean.valueOf(numValueOf11.intValue() != 0);
                }
                iZDWsfFRp40 = iZDWsfFRp40;
                Integer numValueOf12 = lNd998wIqeJCB.isNull(iZDWsfFRp40) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp40));
                int i35 = iZDWsfFRp41;
                Integer numValueOf13 = lNd998wIqeJCB.isNull(i35) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i35));
                int i36 = iZDWsfFRp42;
                Long lValueOf2 = lNd998wIqeJCB.isNull(i36) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i36));
                int i37 = iZDWsfFRp43;
                Long lValueOf3 = lNd998wIqeJCB.isNull(i37) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i37));
                iZDWsfFRp41 = i35;
                int i38 = iZDWsfFRp44;
                String strXtQACAHT24 = lNd998wIqeJCB.isNull(i38) ? null : lNd998wIqeJCB.xtQACAHT(i38);
                iZDWsfFRp44 = i38;
                int i39 = iZDWsfFRp45;
                lNd998w = lNd998wIqeJCB;
                try {
                    arrayList.add(new ROakya(strXtQACAHT, strXtQACAHT2, dValueOf, numValueOf, strXtQACAHT3, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, numValueOf2, strXtQACAHT7, strXtQACAHT8, numValueOf3, boolValueOf, lValueOf, j11, strXtQACAHT9, strXtQACAHT10, strXtQACAHT11, strXtQACAHT12, strXtQACAHT13, boolValueOf2, strXtQACAHT14, strXtQACAHT15, strXtQACAHT16, numValueOf6, boolValueOf3, i25, i27, numValueOf8, strXtQACAHT17, strXtQACAHT18, strXtQACAHT19, strXtQACAHT20, strXtQACAHT21, numValueOf9, strXtQACAHT22, strXtQACAHT23, boolValueOf4, boolValueOf5, numValueOf12, numValueOf13, lValueOf2, lValueOf3, strXtQACAHT24, lNd998wIqeJCB.isNull(i39) ? null : lNd998wIqeJCB.xtQACAHT(i39)));
                    iZDWsfFRp38 = i34;
                    iZDWsfFRp4 = iZDWsfFRp4;
                    iZDWsfFRp26 = i23;
                    iZDWsfFRp27 = i24;
                    iZDWsfFRp28 = i26;
                    iZDWsfFRp29 = i28;
                    iZDWsfFRp15 = i12;
                    iZDWsfFRp45 = i39;
                    iZDWsfFRp43 = i37;
                    iZDWsfFRp3 = iZDWsfFRp3;
                    iZDWsfFRp21 = i18;
                    iZDWsfFRp22 = i19;
                    iZDWsfFRp23 = i20;
                    lNd998wIqeJCB = lNd998w;
                    iZDWsfFRp = iZDWsfFRp;
                    iZDWsfFRp16 = i13;
                    iZDWsfFRp25 = i22;
                    iZDWsfFRp42 = i36;
                    iZDWsfFRp2 = iZDWsfFRp2;
                } catch (Throwable th2) {
                    th = th2;
                    lNd998w.close();
                    throw th;
                }
            }
            lNd998wIqeJCB.close();
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
            lNd998w = lNd998wIqeJCB;
        }
    }

    public static /* synthetic */ List pwNLHN6(Integer num, int i10, subv8.AAnYcst aAnYcst) throws Throwable {
        subv8.LNd998w lNd998w;
        Boolean boolValueOf;
        int i11;
        String strXtQACAHT;
        int i12;
        String str;
        int i13;
        String str2;
        int i14;
        String str3;
        int i15;
        String str4;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM UthListingEntity WHERE txnIndicator = ? ORDER BY txnDate DESC LIMIT ?");
        try {
            if (num == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.sMxPLer(1, num.intValue());
            }
            lNd998wIqeJCB.sMxPLer(2, i10);
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnId");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sourceTxnId");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "amount");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnIndicator");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "identifier");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "countryCode");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mobileNumber");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "secondPartyInfo");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "statusKey");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "narration");
            int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TxnTagBottomSheetV3.STREAM_SOURCE);
            int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p524r4.HicDZW.KEY_TXN_CATEGORY);
            int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "maskAmount");
            int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "docUpdatedDate");
            int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnDate");
            int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "ctasMap");
            int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnActionLabel");
            int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "userInstrumentInfo");
            int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "searchableStrings");
            int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnTag");
            int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isHiddenTxn");
            int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "remarks");
            int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "errorCode");
            int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "repeatPaymentUrl");
            int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnType");
            int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isSelfTransfer");
            int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnMode");
            int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dedupeCategory");
            int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localTxnValidity");
            int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "transactionInstrument");
            int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "firstPartyInfo");
            int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "message");
            int iZDWsfFRp33 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
            int iZDWsfFRp34 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData");
            int iZDWsfFRp35 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "instrumentResId");
            int iZDWsfFRp36 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_1");
            int iZDWsfFRp37 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_2");
            int iZDWsfFRp38 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_1");
            int iZDWsfFRp39 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_2");
            int iZDWsfFRp40 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_1");
            int iZDWsfFRp41 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_2");
            int iZDWsfFRp42 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_1");
            int iZDWsfFRp43 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_2");
            int iZDWsfFRp44 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_1");
            int iZDWsfFRp45 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_2");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                Double dValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(iZDWsfFRp3));
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp4));
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                String strXtQACAHT7 = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                Integer numValueOf2 = lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp9));
                String strXtQACAHT8 = lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10);
                String strXtQACAHT9 = lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11);
                Integer numValueOf3 = lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp12));
                Integer numValueOf4 = lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp13));
                if (numValueOf4 == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf4.intValue() != 0);
                }
                Long lValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp14));
                int i16 = iZDWsfFRp15;
                long j10 = lNd998wIqeJCB.getLong(i16);
                int i17 = iZDWsfFRp16;
                if (lNd998wIqeJCB.isNull(i17)) {
                    i11 = iZDWsfFRp17;
                    strXtQACAHT = null;
                } else {
                    i11 = iZDWsfFRp17;
                    strXtQACAHT = lNd998wIqeJCB.xtQACAHT(i17);
                }
                if (lNd998wIqeJCB.isNull(i11)) {
                    i12 = iZDWsfFRp18;
                    str = null;
                } else {
                    String strXtQACAHT10 = lNd998wIqeJCB.xtQACAHT(i11);
                    i12 = iZDWsfFRp18;
                    str = strXtQACAHT10;
                }
                if (lNd998wIqeJCB.isNull(i12)) {
                    i13 = iZDWsfFRp19;
                    str2 = null;
                } else {
                    String strXtQACAHT11 = lNd998wIqeJCB.xtQACAHT(i12);
                    i13 = iZDWsfFRp19;
                    str2 = strXtQACAHT11;
                }
                if (lNd998wIqeJCB.isNull(i13)) {
                    i14 = iZDWsfFRp20;
                    str3 = null;
                } else {
                    String strXtQACAHT12 = lNd998wIqeJCB.xtQACAHT(i13);
                    i14 = iZDWsfFRp20;
                    str3 = strXtQACAHT12;
                }
                if (lNd998wIqeJCB.isNull(i14)) {
                    i15 = iZDWsfFRp21;
                    str4 = null;
                } else {
                    String strXtQACAHT13 = lNd998wIqeJCB.xtQACAHT(i14);
                    i15 = iZDWsfFRp21;
                    str4 = strXtQACAHT13;
                }
                Integer numValueOf5 = lNd998wIqeJCB.isNull(i15) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i15));
                if (numValueOf5 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf5.intValue() != 0);
                }
                int i18 = iZDWsfFRp22;
                String strXtQACAHT14 = lNd998wIqeJCB.isNull(i18) ? null : lNd998wIqeJCB.xtQACAHT(i18);
                int i19 = iZDWsfFRp23;
                String strXtQACAHT15 = lNd998wIqeJCB.isNull(i19) ? null : lNd998wIqeJCB.xtQACAHT(i19);
                int i20 = i15;
                int i21 = iZDWsfFRp24;
                String strXtQACAHT16 = lNd998wIqeJCB.isNull(i21) ? null : lNd998wIqeJCB.xtQACAHT(i21);
                iZDWsfFRp24 = i21;
                int i22 = iZDWsfFRp25;
                Integer numValueOf6 = lNd998wIqeJCB.isNull(i22) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i22));
                int i23 = iZDWsfFRp26;
                Integer numValueOf7 = lNd998wIqeJCB.isNull(i23) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i23));
                if (numValueOf7 == null) {
                    boolValueOf3 = null;
                } else {
                    boolValueOf3 = Boolean.valueOf(numValueOf7.intValue() != 0);
                }
                int i24 = iZDWsfFRp27;
                int i25 = (int) lNd998wIqeJCB.getLong(i24);
                int i26 = iZDWsfFRp28;
                int i27 = (int) lNd998wIqeJCB.getLong(i26);
                int i28 = iZDWsfFRp29;
                Integer numValueOf8 = lNd998wIqeJCB.isNull(i28) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i28));
                int i29 = iZDWsfFRp30;
                String strXtQACAHT17 = lNd998wIqeJCB.isNull(i29) ? null : lNd998wIqeJCB.xtQACAHT(i29);
                iZDWsfFRp31 = iZDWsfFRp31;
                String strXtQACAHT18 = lNd998wIqeJCB.isNull(iZDWsfFRp31) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp31);
                iZDWsfFRp30 = i29;
                int i30 = iZDWsfFRp32;
                String strXtQACAHT19 = lNd998wIqeJCB.isNull(i30) ? null : lNd998wIqeJCB.xtQACAHT(i30);
                iZDWsfFRp32 = i30;
                int i31 = iZDWsfFRp33;
                String strXtQACAHT20 = lNd998wIqeJCB.isNull(i31) ? null : lNd998wIqeJCB.xtQACAHT(i31);
                iZDWsfFRp33 = i31;
                int i32 = iZDWsfFRp34;
                String strXtQACAHT21 = lNd998wIqeJCB.isNull(i32) ? null : lNd998wIqeJCB.xtQACAHT(i32);
                iZDWsfFRp34 = i32;
                int i33 = iZDWsfFRp35;
                Integer numValueOf9 = lNd998wIqeJCB.isNull(i33) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i33));
                iZDWsfFRp36 = iZDWsfFRp36;
                String strXtQACAHT22 = lNd998wIqeJCB.isNull(iZDWsfFRp36) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp36);
                iZDWsfFRp37 = iZDWsfFRp37;
                String strXtQACAHT23 = lNd998wIqeJCB.isNull(iZDWsfFRp37) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp37);
                iZDWsfFRp35 = i33;
                int i34 = iZDWsfFRp38;
                Integer numValueOf10 = lNd998wIqeJCB.isNull(i34) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i34));
                if (numValueOf10 == null) {
                    boolValueOf4 = null;
                } else {
                    boolValueOf4 = Boolean.valueOf(numValueOf10.intValue() != 0);
                }
                iZDWsfFRp39 = iZDWsfFRp39;
                Integer numValueOf11 = lNd998wIqeJCB.isNull(iZDWsfFRp39) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp39));
                if (numValueOf11 == null) {
                    boolValueOf5 = null;
                } else {
                    boolValueOf5 = Boolean.valueOf(numValueOf11.intValue() != 0);
                }
                iZDWsfFRp40 = iZDWsfFRp40;
                Integer numValueOf12 = lNd998wIqeJCB.isNull(iZDWsfFRp40) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp40));
                int i35 = iZDWsfFRp41;
                Integer numValueOf13 = lNd998wIqeJCB.isNull(i35) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i35));
                int i36 = iZDWsfFRp42;
                Long lValueOf2 = lNd998wIqeJCB.isNull(i36) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i36));
                int i37 = iZDWsfFRp43;
                Long lValueOf3 = lNd998wIqeJCB.isNull(i37) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i37));
                iZDWsfFRp41 = i35;
                int i38 = iZDWsfFRp44;
                String strXtQACAHT24 = lNd998wIqeJCB.isNull(i38) ? null : lNd998wIqeJCB.xtQACAHT(i38);
                iZDWsfFRp44 = i38;
                int i39 = iZDWsfFRp45;
                lNd998w = lNd998wIqeJCB;
                try {
                    arrayList.add(new ROakya(strXtQACAHT2, strXtQACAHT3, dValueOf, numValueOf, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, strXtQACAHT7, numValueOf2, strXtQACAHT8, strXtQACAHT9, numValueOf3, boolValueOf, lValueOf, j10, strXtQACAHT, str, str2, str3, str4, boolValueOf2, strXtQACAHT14, strXtQACAHT15, strXtQACAHT16, numValueOf6, boolValueOf3, i25, i27, numValueOf8, strXtQACAHT17, strXtQACAHT18, strXtQACAHT19, strXtQACAHT20, strXtQACAHT21, numValueOf9, strXtQACAHT22, strXtQACAHT23, boolValueOf4, boolValueOf5, numValueOf12, numValueOf13, lValueOf2, lValueOf3, strXtQACAHT24, lNd998wIqeJCB.isNull(i39) ? null : lNd998wIqeJCB.xtQACAHT(i39)));
                    iZDWsfFRp38 = i34;
                    iZDWsfFRp4 = iZDWsfFRp4;
                    iZDWsfFRp26 = i23;
                    iZDWsfFRp27 = i24;
                    iZDWsfFRp28 = i26;
                    iZDWsfFRp29 = i28;
                    iZDWsfFRp45 = i39;
                    iZDWsfFRp43 = i37;
                    iZDWsfFRp15 = i16;
                    iZDWsfFRp17 = i11;
                    iZDWsfFRp18 = i12;
                    iZDWsfFRp19 = i13;
                    iZDWsfFRp20 = i14;
                    iZDWsfFRp21 = i20;
                    iZDWsfFRp22 = i18;
                    iZDWsfFRp23 = i19;
                    lNd998wIqeJCB = lNd998w;
                    iZDWsfFRp = iZDWsfFRp;
                    iZDWsfFRp25 = i22;
                    iZDWsfFRp3 = iZDWsfFRp3;
                    iZDWsfFRp42 = i36;
                    iZDWsfFRp2 = iZDWsfFRp2;
                    iZDWsfFRp16 = i17;
                } catch (Throwable th2) {
                    th = th2;
                    lNd998w.close();
                    throw th;
                }
            }
            lNd998wIqeJCB.close();
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
            lNd998w = lNd998wIqeJCB;
        }
    }

    public static /* synthetic */ List qCP0O(String str, int i10, Integer num, long j10, Integer num2, List list, int i11, int i12, subv8.AAnYcst aAnYcst) throws Throwable {
        subv8.LNd998w lNd998w;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        int i13;
        String strXtQACAHT;
        int i14;
        String str2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB(str);
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            if (num == null) {
                lNd998wIqeJCB.eImdmIyv(2);
            } else {
                lNd998wIqeJCB.sMxPLer(2, num.intValue());
            }
            lNd998wIqeJCB.sMxPLer(3, j10);
            if (num2 == null) {
                lNd998wIqeJCB.eImdmIyv(4);
            } else {
                lNd998wIqeJCB.sMxPLer(4, num2.intValue());
            }
            Iterator it2 = list.iterator();
            int i15 = 5;
            while (it2.hasNext()) {
                Integer num3 = (Integer) it2.next();
                if (num3 == null) {
                    lNd998wIqeJCB.eImdmIyv(i15);
                } else {
                    lNd998wIqeJCB.sMxPLer(i15, num3.intValue());
                }
                i15++;
            }
            lNd998wIqeJCB.sMxPLer(i11 + 5, i12);
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnId");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sourceTxnId");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "amount");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnIndicator");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "identifier");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "countryCode");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mobileNumber");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "secondPartyInfo");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "statusKey");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "narration");
            int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TxnTagBottomSheetV3.STREAM_SOURCE);
            int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p524r4.HicDZW.KEY_TXN_CATEGORY);
            int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "maskAmount");
            int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "docUpdatedDate");
            int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnDate");
            int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "ctasMap");
            int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnActionLabel");
            int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "userInstrumentInfo");
            int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "searchableStrings");
            int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnTag");
            int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isHiddenTxn");
            int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "remarks");
            int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "errorCode");
            int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "repeatPaymentUrl");
            int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnType");
            int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isSelfTransfer");
            int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnMode");
            int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dedupeCategory");
            int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localTxnValidity");
            int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "transactionInstrument");
            int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "firstPartyInfo");
            int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "message");
            int iZDWsfFRp33 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
            int iZDWsfFRp34 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData");
            int iZDWsfFRp35 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "instrumentResId");
            int iZDWsfFRp36 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_1");
            int iZDWsfFRp37 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_2");
            int iZDWsfFRp38 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_1");
            int iZDWsfFRp39 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_2");
            int iZDWsfFRp40 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_1");
            int iZDWsfFRp41 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_2");
            int iZDWsfFRp42 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_1");
            int iZDWsfFRp43 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_2");
            int iZDWsfFRp44 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_1");
            int iZDWsfFRp45 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_2");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                Double dValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(iZDWsfFRp3));
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp4));
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                String strXtQACAHT7 = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                Integer numValueOf2 = lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp9));
                String strXtQACAHT8 = lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10);
                String strXtQACAHT9 = lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11);
                Integer numValueOf3 = lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp12));
                Integer numValueOf4 = lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp13));
                if (numValueOf4 == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf4.intValue() != 0);
                }
                Long lValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp14));
                int i16 = iZDWsfFRp15;
                long j11 = lNd998wIqeJCB.getLong(i16);
                int i17 = iZDWsfFRp16;
                String strXtQACAHT10 = lNd998wIqeJCB.isNull(i17) ? null : lNd998wIqeJCB.xtQACAHT(i17);
                int i18 = iZDWsfFRp17;
                String strXtQACAHT11 = lNd998wIqeJCB.isNull(i18) ? null : lNd998wIqeJCB.xtQACAHT(i18);
                iZDWsfFRp17 = i18;
                int i19 = iZDWsfFRp18;
                String strXtQACAHT12 = lNd998wIqeJCB.isNull(i19) ? null : lNd998wIqeJCB.xtQACAHT(i19);
                iZDWsfFRp18 = i19;
                int i20 = iZDWsfFRp19;
                String strXtQACAHT13 = lNd998wIqeJCB.isNull(i20) ? null : lNd998wIqeJCB.xtQACAHT(i20);
                iZDWsfFRp19 = i20;
                int i21 = iZDWsfFRp20;
                String strXtQACAHT14 = lNd998wIqeJCB.isNull(i21) ? null : lNd998wIqeJCB.xtQACAHT(i21);
                iZDWsfFRp20 = i21;
                int i22 = iZDWsfFRp21;
                Integer numValueOf5 = lNd998wIqeJCB.isNull(i22) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i22));
                if (numValueOf5 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf5.intValue() != 0);
                }
                iZDWsfFRp22 = iZDWsfFRp22;
                String strXtQACAHT15 = lNd998wIqeJCB.isNull(iZDWsfFRp22) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp22);
                iZDWsfFRp23 = iZDWsfFRp23;
                if (lNd998wIqeJCB.isNull(iZDWsfFRp23)) {
                    i13 = iZDWsfFRp24;
                    strXtQACAHT = null;
                } else {
                    i13 = iZDWsfFRp24;
                    strXtQACAHT = lNd998wIqeJCB.xtQACAHT(iZDWsfFRp23);
                }
                if (lNd998wIqeJCB.isNull(i13)) {
                    i14 = iZDWsfFRp25;
                    str2 = null;
                } else {
                    String strXtQACAHT16 = lNd998wIqeJCB.xtQACAHT(i13);
                    i14 = iZDWsfFRp25;
                    str2 = strXtQACAHT16;
                }
                Integer numValueOf6 = lNd998wIqeJCB.isNull(i14) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i14));
                int i23 = iZDWsfFRp26;
                Integer numValueOf7 = lNd998wIqeJCB.isNull(i23) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i23));
                if (numValueOf7 == null) {
                    boolValueOf3 = null;
                } else {
                    boolValueOf3 = Boolean.valueOf(numValueOf7.intValue() != 0);
                }
                int i24 = i14;
                int i25 = iZDWsfFRp27;
                int i26 = (int) lNd998wIqeJCB.getLong(i25);
                int i27 = iZDWsfFRp28;
                int i28 = (int) lNd998wIqeJCB.getLong(i27);
                int i29 = iZDWsfFRp29;
                Integer numValueOf8 = lNd998wIqeJCB.isNull(i29) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i29));
                int i30 = iZDWsfFRp30;
                String strXtQACAHT17 = lNd998wIqeJCB.isNull(i30) ? null : lNd998wIqeJCB.xtQACAHT(i30);
                iZDWsfFRp31 = iZDWsfFRp31;
                String strXtQACAHT18 = lNd998wIqeJCB.isNull(iZDWsfFRp31) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp31);
                iZDWsfFRp30 = i30;
                int i31 = iZDWsfFRp32;
                String strXtQACAHT19 = lNd998wIqeJCB.isNull(i31) ? null : lNd998wIqeJCB.xtQACAHT(i31);
                iZDWsfFRp32 = i31;
                int i32 = iZDWsfFRp33;
                String strXtQACAHT20 = lNd998wIqeJCB.isNull(i32) ? null : lNd998wIqeJCB.xtQACAHT(i32);
                iZDWsfFRp33 = i32;
                int i33 = iZDWsfFRp34;
                String strXtQACAHT21 = lNd998wIqeJCB.isNull(i33) ? null : lNd998wIqeJCB.xtQACAHT(i33);
                iZDWsfFRp34 = i33;
                int i34 = iZDWsfFRp35;
                Integer numValueOf9 = lNd998wIqeJCB.isNull(i34) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i34));
                iZDWsfFRp36 = iZDWsfFRp36;
                String strXtQACAHT22 = lNd998wIqeJCB.isNull(iZDWsfFRp36) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp36);
                iZDWsfFRp37 = iZDWsfFRp37;
                String strXtQACAHT23 = lNd998wIqeJCB.isNull(iZDWsfFRp37) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp37);
                iZDWsfFRp35 = i34;
                int i35 = iZDWsfFRp38;
                Integer numValueOf10 = lNd998wIqeJCB.isNull(i35) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i35));
                if (numValueOf10 == null) {
                    boolValueOf4 = null;
                } else {
                    boolValueOf4 = Boolean.valueOf(numValueOf10.intValue() != 0);
                }
                iZDWsfFRp39 = iZDWsfFRp39;
                Integer numValueOf11 = lNd998wIqeJCB.isNull(iZDWsfFRp39) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp39));
                if (numValueOf11 == null) {
                    boolValueOf5 = null;
                } else {
                    boolValueOf5 = Boolean.valueOf(numValueOf11.intValue() != 0);
                }
                iZDWsfFRp40 = iZDWsfFRp40;
                Integer numValueOf12 = lNd998wIqeJCB.isNull(iZDWsfFRp40) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp40));
                int i36 = iZDWsfFRp41;
                Integer numValueOf13 = lNd998wIqeJCB.isNull(i36) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i36));
                int i37 = iZDWsfFRp42;
                Long lValueOf2 = lNd998wIqeJCB.isNull(i37) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i37));
                int i38 = iZDWsfFRp43;
                Long lValueOf3 = lNd998wIqeJCB.isNull(i38) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i38));
                iZDWsfFRp41 = i36;
                int i39 = iZDWsfFRp44;
                String strXtQACAHT24 = lNd998wIqeJCB.isNull(i39) ? null : lNd998wIqeJCB.xtQACAHT(i39);
                iZDWsfFRp44 = i39;
                int i40 = iZDWsfFRp45;
                lNd998w = lNd998wIqeJCB;
                try {
                    arrayList.add(new ROakya(strXtQACAHT2, strXtQACAHT3, dValueOf, numValueOf, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, strXtQACAHT7, numValueOf2, strXtQACAHT8, strXtQACAHT9, numValueOf3, boolValueOf, lValueOf, j11, strXtQACAHT10, strXtQACAHT11, strXtQACAHT12, strXtQACAHT13, strXtQACAHT14, boolValueOf2, strXtQACAHT15, strXtQACAHT, str2, numValueOf6, boolValueOf3, i26, i28, numValueOf8, strXtQACAHT17, strXtQACAHT18, strXtQACAHT19, strXtQACAHT20, strXtQACAHT21, numValueOf9, strXtQACAHT22, strXtQACAHT23, boolValueOf4, boolValueOf5, numValueOf12, numValueOf13, lValueOf2, lValueOf3, strXtQACAHT24, lNd998wIqeJCB.isNull(i40) ? null : lNd998wIqeJCB.xtQACAHT(i40)));
                    iZDWsfFRp38 = i35;
                    iZDWsfFRp4 = iZDWsfFRp4;
                    iZDWsfFRp26 = i23;
                    iZDWsfFRp27 = i25;
                    iZDWsfFRp28 = i27;
                    iZDWsfFRp29 = i29;
                    iZDWsfFRp15 = i16;
                    iZDWsfFRp45 = i40;
                    iZDWsfFRp43 = i38;
                    lNd998wIqeJCB = lNd998w;
                    iZDWsfFRp = iZDWsfFRp;
                    iZDWsfFRp16 = i17;
                    iZDWsfFRp3 = iZDWsfFRp3;
                    iZDWsfFRp42 = i37;
                    iZDWsfFRp21 = i22;
                    iZDWsfFRp24 = i13;
                    iZDWsfFRp2 = iZDWsfFRp2;
                    iZDWsfFRp25 = i24;
                } catch (Throwable th2) {
                    th = th2;
                    lNd998w.close();
                    throw th;
                }
            }
            lNd998wIqeJCB.close();
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
            lNd998w = lNd998wIqeJCB;
        }
    }

    public static List qTUhfZ() {
        return Collections.EMPTY_LIST;
    }

    public static /* synthetic */ List r1Qlf(long j10, int i10, subv8.AAnYcst aAnYcst) throws Throwable {
        subv8.LNd998w lNd998w;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM UthListingEntity where txnDate >= ? ORDER BY txnDate DESC LIMIT ?");
        try {
            lNd998wIqeJCB.sMxPLer(1, j10);
            lNd998wIqeJCB.sMxPLer(2, i10);
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnId");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sourceTxnId");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "amount");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnIndicator");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "identifier");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "countryCode");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mobileNumber");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "secondPartyInfo");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "statusKey");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "narration");
            int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TxnTagBottomSheetV3.STREAM_SOURCE);
            int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p524r4.HicDZW.KEY_TXN_CATEGORY);
            int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "maskAmount");
            int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "docUpdatedDate");
            int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnDate");
            int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "ctasMap");
            int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnActionLabel");
            int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "userInstrumentInfo");
            int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "searchableStrings");
            int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnTag");
            int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isHiddenTxn");
            int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "remarks");
            int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "errorCode");
            int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "repeatPaymentUrl");
            int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnType");
            int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isSelfTransfer");
            int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnMode");
            int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dedupeCategory");
            int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localTxnValidity");
            int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "transactionInstrument");
            int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "firstPartyInfo");
            int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "message");
            int iZDWsfFRp33 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
            int iZDWsfFRp34 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData");
            int iZDWsfFRp35 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "instrumentResId");
            int iZDWsfFRp36 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_1");
            int iZDWsfFRp37 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_2");
            int iZDWsfFRp38 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_1");
            int iZDWsfFRp39 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_2");
            int iZDWsfFRp40 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_1");
            int iZDWsfFRp41 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_2");
            int iZDWsfFRp42 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_1");
            int iZDWsfFRp43 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_2");
            int iZDWsfFRp44 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_1");
            int iZDWsfFRp45 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_2");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                Double dValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(iZDWsfFRp3));
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp4));
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5);
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                Integer numValueOf2 = lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp9));
                String strXtQACAHT7 = lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10);
                String strXtQACAHT8 = lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11);
                Integer numValueOf3 = lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp12));
                Integer numValueOf4 = lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp13));
                if (numValueOf4 == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf4.intValue() != 0);
                }
                Long lValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp14));
                int i11 = iZDWsfFRp15;
                long j11 = lNd998wIqeJCB.getLong(i11);
                int i12 = iZDWsfFRp16;
                String strXtQACAHT9 = lNd998wIqeJCB.isNull(i12) ? null : lNd998wIqeJCB.xtQACAHT(i12);
                int i13 = iZDWsfFRp17;
                String strXtQACAHT10 = lNd998wIqeJCB.isNull(i13) ? null : lNd998wIqeJCB.xtQACAHT(i13);
                iZDWsfFRp17 = i13;
                int i14 = iZDWsfFRp18;
                String strXtQACAHT11 = lNd998wIqeJCB.isNull(i14) ? null : lNd998wIqeJCB.xtQACAHT(i14);
                iZDWsfFRp18 = i14;
                int i15 = iZDWsfFRp19;
                String strXtQACAHT12 = lNd998wIqeJCB.isNull(i15) ? null : lNd998wIqeJCB.xtQACAHT(i15);
                iZDWsfFRp19 = i15;
                int i16 = iZDWsfFRp20;
                String strXtQACAHT13 = lNd998wIqeJCB.isNull(i16) ? null : lNd998wIqeJCB.xtQACAHT(i16);
                iZDWsfFRp20 = i16;
                int i17 = iZDWsfFRp21;
                Integer numValueOf5 = lNd998wIqeJCB.isNull(i17) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i17));
                if (numValueOf5 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf5.intValue() != 0);
                }
                int i18 = iZDWsfFRp22;
                String strXtQACAHT14 = lNd998wIqeJCB.isNull(i18) ? null : lNd998wIqeJCB.xtQACAHT(i18);
                int i19 = iZDWsfFRp23;
                String strXtQACAHT15 = lNd998wIqeJCB.isNull(i19) ? null : lNd998wIqeJCB.xtQACAHT(i19);
                int i20 = iZDWsfFRp24;
                String strXtQACAHT16 = lNd998wIqeJCB.isNull(i20) ? null : lNd998wIqeJCB.xtQACAHT(i20);
                iZDWsfFRp24 = i20;
                int i21 = iZDWsfFRp25;
                Integer numValueOf6 = lNd998wIqeJCB.isNull(i21) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i21));
                int i22 = iZDWsfFRp26;
                Integer numValueOf7 = lNd998wIqeJCB.isNull(i22) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i22));
                if (numValueOf7 == null) {
                    boolValueOf3 = null;
                } else {
                    boolValueOf3 = Boolean.valueOf(numValueOf7.intValue() != 0);
                }
                int i23 = iZDWsfFRp27;
                int i24 = (int) lNd998wIqeJCB.getLong(i23);
                int i25 = iZDWsfFRp28;
                int i26 = (int) lNd998wIqeJCB.getLong(i25);
                int i27 = iZDWsfFRp29;
                Integer numValueOf8 = lNd998wIqeJCB.isNull(i27) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i27));
                int i28 = iZDWsfFRp30;
                String strXtQACAHT17 = lNd998wIqeJCB.isNull(i28) ? null : lNd998wIqeJCB.xtQACAHT(i28);
                iZDWsfFRp31 = iZDWsfFRp31;
                String strXtQACAHT18 = lNd998wIqeJCB.isNull(iZDWsfFRp31) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp31);
                iZDWsfFRp30 = i28;
                int i29 = iZDWsfFRp32;
                String strXtQACAHT19 = lNd998wIqeJCB.isNull(i29) ? null : lNd998wIqeJCB.xtQACAHT(i29);
                iZDWsfFRp32 = i29;
                int i30 = iZDWsfFRp33;
                String strXtQACAHT20 = lNd998wIqeJCB.isNull(i30) ? null : lNd998wIqeJCB.xtQACAHT(i30);
                iZDWsfFRp33 = i30;
                int i31 = iZDWsfFRp34;
                String strXtQACAHT21 = lNd998wIqeJCB.isNull(i31) ? null : lNd998wIqeJCB.xtQACAHT(i31);
                iZDWsfFRp34 = i31;
                int i32 = iZDWsfFRp35;
                Integer numValueOf9 = lNd998wIqeJCB.isNull(i32) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i32));
                iZDWsfFRp36 = iZDWsfFRp36;
                String strXtQACAHT22 = lNd998wIqeJCB.isNull(iZDWsfFRp36) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp36);
                iZDWsfFRp37 = iZDWsfFRp37;
                String strXtQACAHT23 = lNd998wIqeJCB.isNull(iZDWsfFRp37) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp37);
                iZDWsfFRp35 = i32;
                int i33 = iZDWsfFRp38;
                Integer numValueOf10 = lNd998wIqeJCB.isNull(i33) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i33));
                if (numValueOf10 == null) {
                    boolValueOf4 = null;
                } else {
                    boolValueOf4 = Boolean.valueOf(numValueOf10.intValue() != 0);
                }
                iZDWsfFRp39 = iZDWsfFRp39;
                Integer numValueOf11 = lNd998wIqeJCB.isNull(iZDWsfFRp39) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp39));
                if (numValueOf11 == null) {
                    boolValueOf5 = null;
                } else {
                    boolValueOf5 = Boolean.valueOf(numValueOf11.intValue() != 0);
                }
                iZDWsfFRp40 = iZDWsfFRp40;
                Integer numValueOf12 = lNd998wIqeJCB.isNull(iZDWsfFRp40) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp40));
                int i34 = iZDWsfFRp41;
                Integer numValueOf13 = lNd998wIqeJCB.isNull(i34) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i34));
                int i35 = iZDWsfFRp42;
                Long lValueOf2 = lNd998wIqeJCB.isNull(i35) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i35));
                int i36 = iZDWsfFRp43;
                Long lValueOf3 = lNd998wIqeJCB.isNull(i36) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i36));
                iZDWsfFRp41 = i34;
                int i37 = iZDWsfFRp44;
                String strXtQACAHT24 = lNd998wIqeJCB.isNull(i37) ? null : lNd998wIqeJCB.xtQACAHT(i37);
                iZDWsfFRp44 = i37;
                int i38 = iZDWsfFRp45;
                lNd998w = lNd998wIqeJCB;
                try {
                    arrayList.add(new ROakya(strXtQACAHT, strXtQACAHT2, dValueOf, numValueOf, strXtQACAHT3, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, numValueOf2, strXtQACAHT7, strXtQACAHT8, numValueOf3, boolValueOf, lValueOf, j11, strXtQACAHT9, strXtQACAHT10, strXtQACAHT11, strXtQACAHT12, strXtQACAHT13, boolValueOf2, strXtQACAHT14, strXtQACAHT15, strXtQACAHT16, numValueOf6, boolValueOf3, i24, i26, numValueOf8, strXtQACAHT17, strXtQACAHT18, strXtQACAHT19, strXtQACAHT20, strXtQACAHT21, numValueOf9, strXtQACAHT22, strXtQACAHT23, boolValueOf4, boolValueOf5, numValueOf12, numValueOf13, lValueOf2, lValueOf3, strXtQACAHT24, lNd998wIqeJCB.isNull(i38) ? null : lNd998wIqeJCB.xtQACAHT(i38)));
                    iZDWsfFRp38 = i33;
                    iZDWsfFRp4 = iZDWsfFRp4;
                    iZDWsfFRp26 = i22;
                    iZDWsfFRp27 = i23;
                    iZDWsfFRp28 = i25;
                    iZDWsfFRp29 = i27;
                    iZDWsfFRp15 = i11;
                    iZDWsfFRp45 = i38;
                    iZDWsfFRp43 = i36;
                    iZDWsfFRp3 = iZDWsfFRp3;
                    iZDWsfFRp21 = i17;
                    iZDWsfFRp22 = i18;
                    iZDWsfFRp23 = i19;
                    lNd998wIqeJCB = lNd998w;
                    iZDWsfFRp = iZDWsfFRp;
                    iZDWsfFRp16 = i12;
                    iZDWsfFRp25 = i21;
                    iZDWsfFRp42 = i35;
                    iZDWsfFRp2 = iZDWsfFRp2;
                } catch (Throwable th2) {
                    th = th2;
                    lNd998w.close();
                    throw th;
                }
            }
            lNd998wIqeJCB.close();
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
            lNd998w = lNd998wIqeJCB;
        }
    }

    public static /* synthetic */ List r5PETn(int i10, Integer num, int i11, subv8.AAnYcst aAnYcst) throws Throwable {
        subv8.LNd998w lNd998w;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("\n        SELECT * FROM UthListingEntity where sourceTxnId IN (SELECT sourceTxnId FROM UthInstrumentEntity WHERE\n        instrumentType = ? AND subInstrumentType IS ?) ORDER BY txnDate DESC LIMIT\n        ?\n        ");
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            if (num == null) {
                lNd998wIqeJCB.eImdmIyv(2);
            } else {
                lNd998wIqeJCB.sMxPLer(2, num.intValue());
            }
            lNd998wIqeJCB.sMxPLer(3, i11);
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnId");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sourceTxnId");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "amount");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnIndicator");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "identifier");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "countryCode");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mobileNumber");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "secondPartyInfo");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "statusKey");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "narration");
            int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TxnTagBottomSheetV3.STREAM_SOURCE);
            int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p524r4.HicDZW.KEY_TXN_CATEGORY);
            int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "maskAmount");
            int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "docUpdatedDate");
            int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnDate");
            int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "ctasMap");
            int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnActionLabel");
            int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "userInstrumentInfo");
            int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "searchableStrings");
            int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnTag");
            int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isHiddenTxn");
            int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "remarks");
            int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "errorCode");
            int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "repeatPaymentUrl");
            int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnType");
            int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isSelfTransfer");
            int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnMode");
            int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dedupeCategory");
            int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localTxnValidity");
            int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "transactionInstrument");
            int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "firstPartyInfo");
            int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "message");
            int iZDWsfFRp33 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
            int iZDWsfFRp34 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData");
            int iZDWsfFRp35 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "instrumentResId");
            int iZDWsfFRp36 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_1");
            int iZDWsfFRp37 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_2");
            int iZDWsfFRp38 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_1");
            int iZDWsfFRp39 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_2");
            int iZDWsfFRp40 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_1");
            int iZDWsfFRp41 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_2");
            int iZDWsfFRp42 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_1");
            int iZDWsfFRp43 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_2");
            int iZDWsfFRp44 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_1");
            int iZDWsfFRp45 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_2");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                Double dValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(iZDWsfFRp3));
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp4));
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5);
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                Integer numValueOf2 = lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp9));
                String strXtQACAHT7 = lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10);
                String strXtQACAHT8 = lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11);
                Integer numValueOf3 = lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp12));
                Integer numValueOf4 = lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp13));
                if (numValueOf4 == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf4.intValue() != 0);
                }
                Long lValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp14));
                int i12 = iZDWsfFRp15;
                long j10 = lNd998wIqeJCB.getLong(i12);
                int i13 = iZDWsfFRp16;
                String strXtQACAHT9 = lNd998wIqeJCB.isNull(i13) ? null : lNd998wIqeJCB.xtQACAHT(i13);
                int i14 = iZDWsfFRp17;
                String strXtQACAHT10 = lNd998wIqeJCB.isNull(i14) ? null : lNd998wIqeJCB.xtQACAHT(i14);
                iZDWsfFRp17 = i14;
                int i15 = iZDWsfFRp18;
                String strXtQACAHT11 = lNd998wIqeJCB.isNull(i15) ? null : lNd998wIqeJCB.xtQACAHT(i15);
                iZDWsfFRp18 = i15;
                int i16 = iZDWsfFRp19;
                String strXtQACAHT12 = lNd998wIqeJCB.isNull(i16) ? null : lNd998wIqeJCB.xtQACAHT(i16);
                iZDWsfFRp19 = i16;
                int i17 = iZDWsfFRp20;
                String strXtQACAHT13 = lNd998wIqeJCB.isNull(i17) ? null : lNd998wIqeJCB.xtQACAHT(i17);
                iZDWsfFRp20 = i17;
                int i18 = iZDWsfFRp21;
                Integer numValueOf5 = lNd998wIqeJCB.isNull(i18) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i18));
                if (numValueOf5 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf5.intValue() != 0);
                }
                int i19 = iZDWsfFRp22;
                String strXtQACAHT14 = lNd998wIqeJCB.isNull(i19) ? null : lNd998wIqeJCB.xtQACAHT(i19);
                int i20 = iZDWsfFRp23;
                String strXtQACAHT15 = lNd998wIqeJCB.isNull(i20) ? null : lNd998wIqeJCB.xtQACAHT(i20);
                int i21 = iZDWsfFRp24;
                String strXtQACAHT16 = lNd998wIqeJCB.isNull(i21) ? null : lNd998wIqeJCB.xtQACAHT(i21);
                iZDWsfFRp24 = i21;
                int i22 = iZDWsfFRp25;
                Integer numValueOf6 = lNd998wIqeJCB.isNull(i22) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i22));
                int i23 = iZDWsfFRp26;
                Integer numValueOf7 = lNd998wIqeJCB.isNull(i23) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i23));
                if (numValueOf7 == null) {
                    boolValueOf3 = null;
                } else {
                    boolValueOf3 = Boolean.valueOf(numValueOf7.intValue() != 0);
                }
                int i24 = iZDWsfFRp27;
                int i25 = (int) lNd998wIqeJCB.getLong(i24);
                int i26 = iZDWsfFRp28;
                int i27 = (int) lNd998wIqeJCB.getLong(i26);
                int i28 = iZDWsfFRp29;
                Integer numValueOf8 = lNd998wIqeJCB.isNull(i28) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i28));
                int i29 = iZDWsfFRp30;
                String strXtQACAHT17 = lNd998wIqeJCB.isNull(i29) ? null : lNd998wIqeJCB.xtQACAHT(i29);
                iZDWsfFRp31 = iZDWsfFRp31;
                String strXtQACAHT18 = lNd998wIqeJCB.isNull(iZDWsfFRp31) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp31);
                iZDWsfFRp30 = i29;
                int i30 = iZDWsfFRp32;
                String strXtQACAHT19 = lNd998wIqeJCB.isNull(i30) ? null : lNd998wIqeJCB.xtQACAHT(i30);
                iZDWsfFRp32 = i30;
                int i31 = iZDWsfFRp33;
                String strXtQACAHT20 = lNd998wIqeJCB.isNull(i31) ? null : lNd998wIqeJCB.xtQACAHT(i31);
                iZDWsfFRp33 = i31;
                int i32 = iZDWsfFRp34;
                String strXtQACAHT21 = lNd998wIqeJCB.isNull(i32) ? null : lNd998wIqeJCB.xtQACAHT(i32);
                iZDWsfFRp34 = i32;
                int i33 = iZDWsfFRp35;
                Integer numValueOf9 = lNd998wIqeJCB.isNull(i33) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i33));
                iZDWsfFRp36 = iZDWsfFRp36;
                String strXtQACAHT22 = lNd998wIqeJCB.isNull(iZDWsfFRp36) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp36);
                iZDWsfFRp37 = iZDWsfFRp37;
                String strXtQACAHT23 = lNd998wIqeJCB.isNull(iZDWsfFRp37) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp37);
                iZDWsfFRp35 = i33;
                int i34 = iZDWsfFRp38;
                Integer numValueOf10 = lNd998wIqeJCB.isNull(i34) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i34));
                if (numValueOf10 == null) {
                    boolValueOf4 = null;
                } else {
                    boolValueOf4 = Boolean.valueOf(numValueOf10.intValue() != 0);
                }
                iZDWsfFRp39 = iZDWsfFRp39;
                Integer numValueOf11 = lNd998wIqeJCB.isNull(iZDWsfFRp39) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp39));
                if (numValueOf11 == null) {
                    boolValueOf5 = null;
                } else {
                    boolValueOf5 = Boolean.valueOf(numValueOf11.intValue() != 0);
                }
                iZDWsfFRp40 = iZDWsfFRp40;
                Integer numValueOf12 = lNd998wIqeJCB.isNull(iZDWsfFRp40) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp40));
                int i35 = iZDWsfFRp41;
                Integer numValueOf13 = lNd998wIqeJCB.isNull(i35) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i35));
                int i36 = iZDWsfFRp42;
                Long lValueOf2 = lNd998wIqeJCB.isNull(i36) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i36));
                int i37 = iZDWsfFRp43;
                Long lValueOf3 = lNd998wIqeJCB.isNull(i37) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i37));
                iZDWsfFRp41 = i35;
                int i38 = iZDWsfFRp44;
                String strXtQACAHT24 = lNd998wIqeJCB.isNull(i38) ? null : lNd998wIqeJCB.xtQACAHT(i38);
                iZDWsfFRp44 = i38;
                int i39 = iZDWsfFRp45;
                lNd998w = lNd998wIqeJCB;
                try {
                    arrayList.add(new ROakya(strXtQACAHT, strXtQACAHT2, dValueOf, numValueOf, strXtQACAHT3, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, numValueOf2, strXtQACAHT7, strXtQACAHT8, numValueOf3, boolValueOf, lValueOf, j10, strXtQACAHT9, strXtQACAHT10, strXtQACAHT11, strXtQACAHT12, strXtQACAHT13, boolValueOf2, strXtQACAHT14, strXtQACAHT15, strXtQACAHT16, numValueOf6, boolValueOf3, i25, i27, numValueOf8, strXtQACAHT17, strXtQACAHT18, strXtQACAHT19, strXtQACAHT20, strXtQACAHT21, numValueOf9, strXtQACAHT22, strXtQACAHT23, boolValueOf4, boolValueOf5, numValueOf12, numValueOf13, lValueOf2, lValueOf3, strXtQACAHT24, lNd998wIqeJCB.isNull(i39) ? null : lNd998wIqeJCB.xtQACAHT(i39)));
                    iZDWsfFRp38 = i34;
                    iZDWsfFRp4 = iZDWsfFRp4;
                    iZDWsfFRp26 = i23;
                    iZDWsfFRp27 = i24;
                    iZDWsfFRp28 = i26;
                    iZDWsfFRp29 = i28;
                    iZDWsfFRp15 = i12;
                    iZDWsfFRp45 = i39;
                    iZDWsfFRp43 = i37;
                    iZDWsfFRp3 = iZDWsfFRp3;
                    iZDWsfFRp21 = i18;
                    iZDWsfFRp22 = i19;
                    iZDWsfFRp23 = i20;
                    lNd998wIqeJCB = lNd998w;
                    iZDWsfFRp = iZDWsfFRp;
                    iZDWsfFRp16 = i13;
                    iZDWsfFRp25 = i22;
                    iZDWsfFRp42 = i36;
                    iZDWsfFRp2 = iZDWsfFRp2;
                } catch (Throwable th2) {
                    th = th2;
                    lNd998w.close();
                    throw th;
                }
            }
            lNd998wIqeJCB.close();
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
            lNd998w = lNd998wIqeJCB;
        }
    }

    public static /* synthetic */ List rCZ0V(int i10, Integer num, String str, String str2, Integer num2, int i11, subv8.AAnYcst aAnYcst) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("\n        SELECT * FROM UthListingEntity where sourceTxnId IN (SELECT sourceTxnId FROM UthInstrumentEntity WHERE\n        instrumentType = ? AND subInstrumentType IS ? AND identifier = ? AND\n        accountType IS ?) AND txnIndicator = ? ORDER BY txnDate DESC LIMIT ?\n        ");
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            if (num == null) {
                lNd998wIqeJCB.eImdmIyv(2);
            } else {
                lNd998wIqeJCB.sMxPLer(2, num.intValue());
            }
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(3);
            } else {
                lNd998wIqeJCB.mdZSo(3, str);
            }
            if (str2 == null) {
                lNd998wIqeJCB.eImdmIyv(4);
            } else {
                lNd998wIqeJCB.mdZSo(4, str2);
            }
            if (num2 == null) {
                lNd998wIqeJCB.eImdmIyv(5);
            } else {
                lNd998wIqeJCB.sMxPLer(5, num2.intValue());
            }
            lNd998wIqeJCB.sMxPLer(6, i11);
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnId");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sourceTxnId");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "amount");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnIndicator");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "identifier");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "countryCode");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mobileNumber");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "secondPartyInfo");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "statusKey");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "narration");
            int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TxnTagBottomSheetV3.STREAM_SOURCE);
            int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p524r4.HicDZW.KEY_TXN_CATEGORY);
            int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "maskAmount");
            int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, pJAFbdR.parNTsdqBUwz);
            int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnDate");
            int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "ctasMap");
            int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnActionLabel");
            int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "userInstrumentInfo");
            int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "searchableStrings");
            int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnTag");
            int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isHiddenTxn");
            int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "remarks");
            int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "errorCode");
            int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "repeatPaymentUrl");
            int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnType");
            int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isSelfTransfer");
            int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnMode");
            int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dedupeCategory");
            int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localTxnValidity");
            int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "transactionInstrument");
            int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "firstPartyInfo");
            int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "message");
            int iZDWsfFRp33 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
            int iZDWsfFRp34 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData");
            int iZDWsfFRp35 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "instrumentResId");
            int iZDWsfFRp36 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_1");
            int iZDWsfFRp37 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_2");
            int iZDWsfFRp38 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_1");
            int iZDWsfFRp39 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_2");
            int iZDWsfFRp40 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_1");
            int iZDWsfFRp41 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_2");
            int iZDWsfFRp42 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_1");
            int iZDWsfFRp43 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_2");
            int iZDWsfFRp44 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_1");
            int iZDWsfFRp45 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_2");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                Double dValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(iZDWsfFRp3));
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp4));
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5);
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                Integer numValueOf2 = lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp9));
                String strXtQACAHT7 = lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10);
                String strXtQACAHT8 = lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11);
                Integer numValueOf3 = lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp12));
                Integer numValueOf4 = lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp13));
                if (numValueOf4 == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf4.intValue() != 0);
                }
                Long lValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp14));
                int i12 = iZDWsfFRp15;
                long j10 = lNd998wIqeJCB.getLong(i12);
                int i13 = iZDWsfFRp16;
                String strXtQACAHT9 = lNd998wIqeJCB.isNull(i13) ? null : lNd998wIqeJCB.xtQACAHT(i13);
                int i14 = iZDWsfFRp17;
                String strXtQACAHT10 = lNd998wIqeJCB.isNull(i14) ? null : lNd998wIqeJCB.xtQACAHT(i14);
                iZDWsfFRp17 = i14;
                int i15 = iZDWsfFRp18;
                String strXtQACAHT11 = lNd998wIqeJCB.isNull(i15) ? null : lNd998wIqeJCB.xtQACAHT(i15);
                iZDWsfFRp18 = i15;
                int i16 = iZDWsfFRp19;
                String strXtQACAHT12 = lNd998wIqeJCB.isNull(i16) ? null : lNd998wIqeJCB.xtQACAHT(i16);
                iZDWsfFRp19 = i16;
                int i17 = iZDWsfFRp20;
                String strXtQACAHT13 = lNd998wIqeJCB.isNull(i17) ? null : lNd998wIqeJCB.xtQACAHT(i17);
                iZDWsfFRp20 = i17;
                int i18 = iZDWsfFRp21;
                Integer numValueOf5 = lNd998wIqeJCB.isNull(i18) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i18));
                if (numValueOf5 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf5.intValue() != 0);
                }
                int i19 = iZDWsfFRp22;
                String strXtQACAHT14 = lNd998wIqeJCB.isNull(i19) ? null : lNd998wIqeJCB.xtQACAHT(i19);
                int i20 = iZDWsfFRp23;
                String strXtQACAHT15 = lNd998wIqeJCB.isNull(i20) ? null : lNd998wIqeJCB.xtQACAHT(i20);
                int i21 = iZDWsfFRp24;
                String strXtQACAHT16 = lNd998wIqeJCB.isNull(i21) ? null : lNd998wIqeJCB.xtQACAHT(i21);
                iZDWsfFRp24 = i21;
                int i22 = iZDWsfFRp25;
                Integer numValueOf6 = lNd998wIqeJCB.isNull(i22) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i22));
                int i23 = iZDWsfFRp26;
                Integer numValueOf7 = lNd998wIqeJCB.isNull(i23) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i23));
                if (numValueOf7 == null) {
                    boolValueOf3 = null;
                } else {
                    boolValueOf3 = Boolean.valueOf(numValueOf7.intValue() != 0);
                }
                int i24 = iZDWsfFRp27;
                int i25 = (int) lNd998wIqeJCB.getLong(i24);
                int i26 = iZDWsfFRp28;
                int i27 = (int) lNd998wIqeJCB.getLong(i26);
                int i28 = iZDWsfFRp29;
                Integer numValueOf8 = lNd998wIqeJCB.isNull(i28) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i28));
                iZDWsfFRp30 = iZDWsfFRp30;
                String strXtQACAHT17 = lNd998wIqeJCB.isNull(iZDWsfFRp30) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp30);
                iZDWsfFRp31 = iZDWsfFRp31;
                String strXtQACAHT18 = lNd998wIqeJCB.isNull(iZDWsfFRp31) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp31);
                int i29 = iZDWsfFRp32;
                String strXtQACAHT19 = lNd998wIqeJCB.isNull(i29) ? null : lNd998wIqeJCB.xtQACAHT(i29);
                iZDWsfFRp32 = i29;
                int i30 = iZDWsfFRp33;
                String strXtQACAHT20 = lNd998wIqeJCB.isNull(i30) ? null : lNd998wIqeJCB.xtQACAHT(i30);
                iZDWsfFRp33 = i30;
                int i31 = iZDWsfFRp34;
                String strXtQACAHT21 = lNd998wIqeJCB.isNull(i31) ? null : lNd998wIqeJCB.xtQACAHT(i31);
                iZDWsfFRp34 = i31;
                int i32 = iZDWsfFRp35;
                Integer numValueOf9 = lNd998wIqeJCB.isNull(i32) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i32));
                iZDWsfFRp36 = iZDWsfFRp36;
                String strXtQACAHT22 = lNd998wIqeJCB.isNull(iZDWsfFRp36) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp36);
                iZDWsfFRp37 = iZDWsfFRp37;
                String strXtQACAHT23 = lNd998wIqeJCB.isNull(iZDWsfFRp37) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp37);
                iZDWsfFRp35 = i32;
                iZDWsfFRp38 = iZDWsfFRp38;
                Integer numValueOf10 = lNd998wIqeJCB.isNull(iZDWsfFRp38) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp38));
                if (numValueOf10 == null) {
                    boolValueOf4 = null;
                } else {
                    boolValueOf4 = Boolean.valueOf(numValueOf10.intValue() != 0);
                }
                iZDWsfFRp39 = iZDWsfFRp39;
                Integer numValueOf11 = lNd998wIqeJCB.isNull(iZDWsfFRp39) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp39));
                if (numValueOf11 == null) {
                    boolValueOf5 = null;
                } else {
                    boolValueOf5 = Boolean.valueOf(numValueOf11.intValue() != 0);
                }
                iZDWsfFRp40 = iZDWsfFRp40;
                Integer numValueOf12 = lNd998wIqeJCB.isNull(iZDWsfFRp40) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp40));
                int i33 = iZDWsfFRp41;
                Integer numValueOf13 = lNd998wIqeJCB.isNull(i33) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i33));
                int i34 = iZDWsfFRp42;
                Long lValueOf2 = lNd998wIqeJCB.isNull(i34) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i34));
                int i35 = iZDWsfFRp43;
                Long lValueOf3 = lNd998wIqeJCB.isNull(i35) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i35));
                iZDWsfFRp42 = i34;
                int i36 = iZDWsfFRp44;
                String strXtQACAHT24 = lNd998wIqeJCB.isNull(i36) ? null : lNd998wIqeJCB.xtQACAHT(i36);
                iZDWsfFRp44 = i36;
                int i37 = iZDWsfFRp45;
                iZDWsfFRp45 = i37;
                arrayList.add(new ROakya(strXtQACAHT, strXtQACAHT2, dValueOf, numValueOf, strXtQACAHT3, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, numValueOf2, strXtQACAHT7, strXtQACAHT8, numValueOf3, boolValueOf, lValueOf, j10, strXtQACAHT9, strXtQACAHT10, strXtQACAHT11, strXtQACAHT12, strXtQACAHT13, boolValueOf2, strXtQACAHT14, strXtQACAHT15, strXtQACAHT16, numValueOf6, boolValueOf3, i25, i27, numValueOf8, strXtQACAHT17, strXtQACAHT18, strXtQACAHT19, strXtQACAHT20, strXtQACAHT21, numValueOf9, strXtQACAHT22, strXtQACAHT23, boolValueOf4, boolValueOf5, numValueOf12, numValueOf13, lValueOf2, lValueOf3, strXtQACAHT24, lNd998wIqeJCB.isNull(i37) ? null : lNd998wIqeJCB.xtQACAHT(i37)));
                iZDWsfFRp15 = i12;
                iZDWsfFRp43 = i35;
                iZDWsfFRp41 = i33;
                iZDWsfFRp3 = iZDWsfFRp3;
                iZDWsfFRp21 = i18;
                iZDWsfFRp22 = i19;
                iZDWsfFRp23 = i20;
                iZDWsfFRp25 = i22;
                iZDWsfFRp16 = i13;
                iZDWsfFRp27 = i24;
                iZDWsfFRp28 = i26;
                iZDWsfFRp = iZDWsfFRp;
                iZDWsfFRp2 = iZDWsfFRp2;
                iZDWsfFRp26 = i23;
                iZDWsfFRp29 = i28;
                iZDWsfFRp4 = iZDWsfFRp4;
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ List rE2D9ww(int i10, Integer num, String str, String str2, long j10, int i11, subv8.AAnYcst aAnYcst) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("\n        SELECT * FROM UthListingEntity where sourceTxnId IN (SELECT sourceTxnId FROM UthInstrumentEntity WHERE\n        instrumentType = ? AND subInstrumentType IS ? AND identifier = ? AND\n        accountType IS ?) AND txnDate >= ? ORDER BY txnDate DESC LIMIT ?\n        ");
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            if (num == null) {
                lNd998wIqeJCB.eImdmIyv(2);
            } else {
                lNd998wIqeJCB.sMxPLer(2, num.intValue());
            }
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(3);
            } else {
                lNd998wIqeJCB.mdZSo(3, str);
            }
            if (str2 == null) {
                lNd998wIqeJCB.eImdmIyv(4);
            } else {
                lNd998wIqeJCB.mdZSo(4, str2);
            }
            lNd998wIqeJCB.sMxPLer(5, j10);
            lNd998wIqeJCB.sMxPLer(6, i11);
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnId");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sourceTxnId");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "amount");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnIndicator");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "identifier");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "countryCode");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mobileNumber");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "secondPartyInfo");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "statusKey");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "narration");
            int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TxnTagBottomSheetV3.STREAM_SOURCE);
            int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p524r4.HicDZW.KEY_TXN_CATEGORY);
            int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "maskAmount");
            int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "docUpdatedDate");
            int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnDate");
            int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "ctasMap");
            int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnActionLabel");
            int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "userInstrumentInfo");
            int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "searchableStrings");
            int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnTag");
            int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isHiddenTxn");
            int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "remarks");
            int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "errorCode");
            int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "repeatPaymentUrl");
            int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnType");
            int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isSelfTransfer");
            int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnMode");
            int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dedupeCategory");
            int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localTxnValidity");
            int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "transactionInstrument");
            int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "firstPartyInfo");
            int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "message");
            int iZDWsfFRp33 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
            int iZDWsfFRp34 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData");
            int iZDWsfFRp35 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "instrumentResId");
            int iZDWsfFRp36 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_1");
            int iZDWsfFRp37 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_2");
            int iZDWsfFRp38 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_1");
            int iZDWsfFRp39 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_2");
            int iZDWsfFRp40 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_1");
            int iZDWsfFRp41 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_2");
            int iZDWsfFRp42 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_1");
            int iZDWsfFRp43 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_2");
            int iZDWsfFRp44 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_1");
            int iZDWsfFRp45 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_2");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                Double dValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(iZDWsfFRp3));
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp4));
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5);
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                Integer numValueOf2 = lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp9));
                String strXtQACAHT7 = lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10);
                String strXtQACAHT8 = lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11);
                Integer numValueOf3 = lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp12));
                Integer numValueOf4 = lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp13));
                if (numValueOf4 == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf4.intValue() != 0);
                }
                Long lValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp14));
                int i12 = iZDWsfFRp15;
                long j11 = lNd998wIqeJCB.getLong(i12);
                int i13 = iZDWsfFRp16;
                String strXtQACAHT9 = lNd998wIqeJCB.isNull(i13) ? null : lNd998wIqeJCB.xtQACAHT(i13);
                int i14 = iZDWsfFRp17;
                String strXtQACAHT10 = lNd998wIqeJCB.isNull(i14) ? null : lNd998wIqeJCB.xtQACAHT(i14);
                iZDWsfFRp17 = i14;
                int i15 = iZDWsfFRp18;
                String strXtQACAHT11 = lNd998wIqeJCB.isNull(i15) ? null : lNd998wIqeJCB.xtQACAHT(i15);
                iZDWsfFRp18 = i15;
                int i16 = iZDWsfFRp19;
                String strXtQACAHT12 = lNd998wIqeJCB.isNull(i16) ? null : lNd998wIqeJCB.xtQACAHT(i16);
                iZDWsfFRp19 = i16;
                int i17 = iZDWsfFRp20;
                String strXtQACAHT13 = lNd998wIqeJCB.isNull(i17) ? null : lNd998wIqeJCB.xtQACAHT(i17);
                iZDWsfFRp20 = i17;
                int i18 = iZDWsfFRp21;
                Integer numValueOf5 = lNd998wIqeJCB.isNull(i18) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i18));
                if (numValueOf5 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf5.intValue() != 0);
                }
                int i19 = iZDWsfFRp22;
                String strXtQACAHT14 = lNd998wIqeJCB.isNull(i19) ? null : lNd998wIqeJCB.xtQACAHT(i19);
                int i20 = iZDWsfFRp23;
                String strXtQACAHT15 = lNd998wIqeJCB.isNull(i20) ? null : lNd998wIqeJCB.xtQACAHT(i20);
                int i21 = iZDWsfFRp24;
                String strXtQACAHT16 = lNd998wIqeJCB.isNull(i21) ? null : lNd998wIqeJCB.xtQACAHT(i21);
                iZDWsfFRp24 = i21;
                int i22 = iZDWsfFRp25;
                Integer numValueOf6 = lNd998wIqeJCB.isNull(i22) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i22));
                int i23 = iZDWsfFRp26;
                Integer numValueOf7 = lNd998wIqeJCB.isNull(i23) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i23));
                if (numValueOf7 == null) {
                    boolValueOf3 = null;
                } else {
                    boolValueOf3 = Boolean.valueOf(numValueOf7.intValue() != 0);
                }
                int i24 = iZDWsfFRp27;
                int i25 = (int) lNd998wIqeJCB.getLong(i24);
                int i26 = iZDWsfFRp28;
                int i27 = (int) lNd998wIqeJCB.getLong(i26);
                int i28 = iZDWsfFRp29;
                Integer numValueOf8 = lNd998wIqeJCB.isNull(i28) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i28));
                iZDWsfFRp30 = iZDWsfFRp30;
                String strXtQACAHT17 = lNd998wIqeJCB.isNull(iZDWsfFRp30) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp30);
                iZDWsfFRp31 = iZDWsfFRp31;
                String strXtQACAHT18 = lNd998wIqeJCB.isNull(iZDWsfFRp31) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp31);
                int i29 = iZDWsfFRp32;
                String strXtQACAHT19 = lNd998wIqeJCB.isNull(i29) ? null : lNd998wIqeJCB.xtQACAHT(i29);
                iZDWsfFRp32 = i29;
                int i30 = iZDWsfFRp33;
                String strXtQACAHT20 = lNd998wIqeJCB.isNull(i30) ? null : lNd998wIqeJCB.xtQACAHT(i30);
                iZDWsfFRp33 = i30;
                int i31 = iZDWsfFRp34;
                String strXtQACAHT21 = lNd998wIqeJCB.isNull(i31) ? null : lNd998wIqeJCB.xtQACAHT(i31);
                iZDWsfFRp34 = i31;
                int i32 = iZDWsfFRp35;
                Integer numValueOf9 = lNd998wIqeJCB.isNull(i32) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i32));
                iZDWsfFRp36 = iZDWsfFRp36;
                String strXtQACAHT22 = lNd998wIqeJCB.isNull(iZDWsfFRp36) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp36);
                iZDWsfFRp37 = iZDWsfFRp37;
                String strXtQACAHT23 = lNd998wIqeJCB.isNull(iZDWsfFRp37) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp37);
                iZDWsfFRp35 = i32;
                iZDWsfFRp38 = iZDWsfFRp38;
                Integer numValueOf10 = lNd998wIqeJCB.isNull(iZDWsfFRp38) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp38));
                if (numValueOf10 == null) {
                    boolValueOf4 = null;
                } else {
                    boolValueOf4 = Boolean.valueOf(numValueOf10.intValue() != 0);
                }
                iZDWsfFRp39 = iZDWsfFRp39;
                Integer numValueOf11 = lNd998wIqeJCB.isNull(iZDWsfFRp39) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp39));
                if (numValueOf11 == null) {
                    boolValueOf5 = null;
                } else {
                    boolValueOf5 = Boolean.valueOf(numValueOf11.intValue() != 0);
                }
                iZDWsfFRp40 = iZDWsfFRp40;
                Integer numValueOf12 = lNd998wIqeJCB.isNull(iZDWsfFRp40) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp40));
                int i33 = iZDWsfFRp41;
                Integer numValueOf13 = lNd998wIqeJCB.isNull(i33) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i33));
                int i34 = iZDWsfFRp42;
                Long lValueOf2 = lNd998wIqeJCB.isNull(i34) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i34));
                int i35 = iZDWsfFRp43;
                Long lValueOf3 = lNd998wIqeJCB.isNull(i35) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i35));
                iZDWsfFRp42 = i34;
                int i36 = iZDWsfFRp44;
                String strXtQACAHT24 = lNd998wIqeJCB.isNull(i36) ? null : lNd998wIqeJCB.xtQACAHT(i36);
                iZDWsfFRp44 = i36;
                int i37 = iZDWsfFRp45;
                iZDWsfFRp45 = i37;
                arrayList.add(new ROakya(strXtQACAHT, strXtQACAHT2, dValueOf, numValueOf, strXtQACAHT3, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, numValueOf2, strXtQACAHT7, strXtQACAHT8, numValueOf3, boolValueOf, lValueOf, j11, strXtQACAHT9, strXtQACAHT10, strXtQACAHT11, strXtQACAHT12, strXtQACAHT13, boolValueOf2, strXtQACAHT14, strXtQACAHT15, strXtQACAHT16, numValueOf6, boolValueOf3, i25, i27, numValueOf8, strXtQACAHT17, strXtQACAHT18, strXtQACAHT19, strXtQACAHT20, strXtQACAHT21, numValueOf9, strXtQACAHT22, strXtQACAHT23, boolValueOf4, boolValueOf5, numValueOf12, numValueOf13, lValueOf2, lValueOf3, strXtQACAHT24, lNd998wIqeJCB.isNull(i37) ? null : lNd998wIqeJCB.xtQACAHT(i37)));
                iZDWsfFRp15 = i12;
                iZDWsfFRp43 = i35;
                iZDWsfFRp41 = i33;
                iZDWsfFRp16 = i13;
                iZDWsfFRp27 = i24;
                iZDWsfFRp28 = i26;
                iZDWsfFRp = iZDWsfFRp;
                iZDWsfFRp2 = iZDWsfFRp2;
                iZDWsfFRp3 = iZDWsfFRp3;
                iZDWsfFRp29 = i28;
                iZDWsfFRp21 = i18;
                iZDWsfFRp22 = i19;
                iZDWsfFRp23 = i20;
                iZDWsfFRp25 = i22;
                iZDWsfFRp4 = iZDWsfFRp4;
                iZDWsfFRp26 = i23;
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Integer rxiMtKDl(String str, List list, subv8.AAnYcst aAnYcst) {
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

    public static /* synthetic */ ROakya sgCXktTD(subv8.AAnYcst aAnYcst) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM UthListingEntity WHERE txnDate = (SELECT MIN(txnDate) FROM UthListingEntity)");
        try {
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnId");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sourceTxnId");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "amount");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnIndicator");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "identifier");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "countryCode");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mobileNumber");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "secondPartyInfo");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "statusKey");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "narration");
            int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TxnTagBottomSheetV3.STREAM_SOURCE);
            int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p524r4.HicDZW.KEY_TXN_CATEGORY);
            int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "maskAmount");
            int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "docUpdatedDate");
            int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnDate");
            int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "ctasMap");
            int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnActionLabel");
            int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "userInstrumentInfo");
            int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "searchableStrings");
            int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnTag");
            int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isHiddenTxn");
            int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "remarks");
            int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "errorCode");
            int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "repeatPaymentUrl");
            int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnType");
            int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isSelfTransfer");
            int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnMode");
            int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dedupeCategory");
            int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localTxnValidity");
            int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "transactionInstrument");
            int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "firstPartyInfo");
            int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "message");
            int iZDWsfFRp33 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
            int iZDWsfFRp34 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData");
            int iZDWsfFRp35 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "instrumentResId");
            int iZDWsfFRp36 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_1");
            int iZDWsfFRp37 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_2");
            int iZDWsfFRp38 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_1");
            int iZDWsfFRp39 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_2");
            int iZDWsfFRp40 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_1");
            int iZDWsfFRp41 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_2");
            int iZDWsfFRp42 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_1");
            int iZDWsfFRp43 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_2");
            int iZDWsfFRp44 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_1");
            int iZDWsfFRp45 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_2");
            ROakya rOakya = null;
            if (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                Double dValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(iZDWsfFRp3));
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp4));
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5);
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                Integer numValueOf2 = lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp9));
                String strXtQACAHT7 = lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10);
                String strXtQACAHT8 = lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11);
                Integer numValueOf3 = lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp12));
                Integer numValueOf4 = lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp13));
                if (numValueOf4 == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf4.intValue() != 0);
                }
                Long lValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp14));
                long j10 = lNd998wIqeJCB.getLong(iZDWsfFRp15);
                String strXtQACAHT9 = lNd998wIqeJCB.isNull(iZDWsfFRp16) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp16);
                String strXtQACAHT10 = lNd998wIqeJCB.isNull(iZDWsfFRp17) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp17);
                String strXtQACAHT11 = lNd998wIqeJCB.isNull(iZDWsfFRp18) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp18);
                String strXtQACAHT12 = lNd998wIqeJCB.isNull(iZDWsfFRp19) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp19);
                String strXtQACAHT13 = lNd998wIqeJCB.isNull(iZDWsfFRp20) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp20);
                Integer numValueOf5 = lNd998wIqeJCB.isNull(iZDWsfFRp21) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp21));
                if (numValueOf5 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf5.intValue() != 0);
                }
                String strXtQACAHT14 = lNd998wIqeJCB.isNull(iZDWsfFRp22) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp22);
                String strXtQACAHT15 = lNd998wIqeJCB.isNull(iZDWsfFRp23) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp23);
                String strXtQACAHT16 = lNd998wIqeJCB.isNull(iZDWsfFRp24) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp24);
                Integer numValueOf6 = lNd998wIqeJCB.isNull(iZDWsfFRp25) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp25));
                Integer numValueOf7 = lNd998wIqeJCB.isNull(iZDWsfFRp26) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp26));
                if (numValueOf7 == null) {
                    boolValueOf3 = null;
                } else {
                    boolValueOf3 = Boolean.valueOf(numValueOf7.intValue() != 0);
                }
                int i10 = (int) lNd998wIqeJCB.getLong(iZDWsfFRp27);
                int i11 = (int) lNd998wIqeJCB.getLong(iZDWsfFRp28);
                Integer numValueOf8 = lNd998wIqeJCB.isNull(iZDWsfFRp29) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp29));
                String strXtQACAHT17 = lNd998wIqeJCB.isNull(iZDWsfFRp30) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp30);
                String strXtQACAHT18 = lNd998wIqeJCB.isNull(iZDWsfFRp31) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp31);
                String strXtQACAHT19 = lNd998wIqeJCB.isNull(iZDWsfFRp32) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp32);
                String strXtQACAHT20 = lNd998wIqeJCB.isNull(iZDWsfFRp33) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp33);
                String strXtQACAHT21 = lNd998wIqeJCB.isNull(iZDWsfFRp34) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp34);
                Integer numValueOf9 = lNd998wIqeJCB.isNull(iZDWsfFRp35) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp35));
                String strXtQACAHT22 = lNd998wIqeJCB.isNull(iZDWsfFRp36) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp36);
                String strXtQACAHT23 = lNd998wIqeJCB.isNull(iZDWsfFRp37) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp37);
                Integer numValueOf10 = lNd998wIqeJCB.isNull(iZDWsfFRp38) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp38));
                if (numValueOf10 == null) {
                    boolValueOf4 = null;
                } else {
                    boolValueOf4 = Boolean.valueOf(numValueOf10.intValue() != 0);
                }
                Integer numValueOf11 = lNd998wIqeJCB.isNull(iZDWsfFRp39) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp39));
                if (numValueOf11 == null) {
                    boolValueOf5 = null;
                } else {
                    boolValueOf5 = Boolean.valueOf(numValueOf11.intValue() != 0);
                }
                rOakya = new ROakya(strXtQACAHT, strXtQACAHT2, dValueOf, numValueOf, strXtQACAHT3, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, numValueOf2, strXtQACAHT7, strXtQACAHT8, numValueOf3, boolValueOf, lValueOf, j10, strXtQACAHT9, strXtQACAHT10, strXtQACAHT11, strXtQACAHT12, strXtQACAHT13, boolValueOf2, strXtQACAHT14, strXtQACAHT15, strXtQACAHT16, numValueOf6, boolValueOf3, i10, i11, numValueOf8, strXtQACAHT17, strXtQACAHT18, strXtQACAHT19, strXtQACAHT20, strXtQACAHT21, numValueOf9, strXtQACAHT22, strXtQACAHT23, boolValueOf4, boolValueOf5, lNd998wIqeJCB.isNull(iZDWsfFRp40) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp40)), lNd998wIqeJCB.isNull(iZDWsfFRp41) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp41)), lNd998wIqeJCB.isNull(iZDWsfFRp42) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp42)), lNd998wIqeJCB.isNull(iZDWsfFRp43) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp43)), lNd998wIqeJCB.isNull(iZDWsfFRp44) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp44), lNd998wIqeJCB.isNull(iZDWsfFRp45) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp45));
            }
            return rOakya;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Integer supclA(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("\n        SELECT COUNT(*)\n        FROM UthListingEntity\n        WHERE txnType IS NULL AND verticalId = 'TPAP_PASSBOOK'\n    ");
        try {
            Integer numValueOf = null;
            if (lNd998wIqeJCB.iQJlO() && !lNd998wIqeJCB.isNull(0)) {
                numValueOf = Integer.valueOf((int) lNd998wIqeJCB.getLong(0));
            }
            return numValueOf;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ MonthlyHeaderSpendTotals sxIF4R1(String str, long j10, long j11, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("\n        SELECT\n          SUM(CASE WHEN txnIndicator = 2 AND (isSelfTransfer IS NULL OR isSelfTransfer != 1)\n                    AND TRIM(txnTag) != ? THEN amount ELSE 0 END) AS totalSpent,\n          SUM(CASE WHEN txnIndicator = 2 AND (isSelfTransfer IS NULL OR isSelfTransfer != 1)\n                    AND TRIM(txnTag) = ? THEN amount ELSE 0 END) AS totalInvested,\n          SUM(CASE WHEN (txnIndicator IN (0, 1) OR isSelfTransfer = 1)\n                    AND TRIM(txnTag) != ? THEN amount ELSE 0 END) AS totalReceived\n        FROM UthListingEntity\n        WHERE txnDate BETWEEN ? AND ?\n          AND statusKey = 2\n          AND isHiddenTxn != 1\n          AND txnTag IS NOT NULL AND TRIM(txnTag) != ''\n        ");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(2);
            } else {
                lNd998wIqeJCB.mdZSo(2, str);
            }
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(3);
            } else {
                lNd998wIqeJCB.mdZSo(3, str);
            }
            lNd998wIqeJCB.sMxPLer(4, j10);
            lNd998wIqeJCB.sMxPLer(5, j11);
            MonthlyHeaderSpendTotals monthlyHeaderSpendTotals = null;
            Double dValueOf = null;
            if (lNd998wIqeJCB.iQJlO()) {
                Double dValueOf2 = lNd998wIqeJCB.isNull(0) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(0));
                Double dValueOf3 = lNd998wIqeJCB.isNull(1) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(1));
                if (!lNd998wIqeJCB.isNull(2)) {
                    dValueOf = Double.valueOf(lNd998wIqeJCB.getDouble(2));
                }
                monthlyHeaderSpendTotals = new MonthlyHeaderSpendTotals(dValueOf2, dValueOf3, dValueOf);
            }
            lNd998wIqeJCB.close();
            return monthlyHeaderSpendTotals;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public static /* synthetic */ List tF6en9aP(String str, int i10, Integer num, String str2, String str3, Integer num2, List list, int i11, int i12, subv8.AAnYcst aAnYcst) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        int i13;
        String strXtQACAHT;
        int i14;
        String str4;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB(str);
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            if (num == null) {
                lNd998wIqeJCB.eImdmIyv(2);
            } else {
                lNd998wIqeJCB.sMxPLer(2, num.intValue());
            }
            if (str2 == null) {
                lNd998wIqeJCB.eImdmIyv(3);
            } else {
                lNd998wIqeJCB.mdZSo(3, str2);
            }
            if (str3 == null) {
                lNd998wIqeJCB.eImdmIyv(4);
            } else {
                lNd998wIqeJCB.mdZSo(4, str3);
            }
            if (num2 == null) {
                lNd998wIqeJCB.eImdmIyv(5);
            } else {
                lNd998wIqeJCB.sMxPLer(5, num2.intValue());
            }
            Iterator it2 = list.iterator();
            int i15 = 6;
            while (it2.hasNext()) {
                Integer num3 = (Integer) it2.next();
                if (num3 == null) {
                    lNd998wIqeJCB.eImdmIyv(i15);
                } else {
                    lNd998wIqeJCB.sMxPLer(i15, num3.intValue());
                }
                i15++;
            }
            lNd998wIqeJCB.sMxPLer(i11 + 6, i12);
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnId");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sourceTxnId");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "amount");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnIndicator");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "identifier");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "countryCode");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mobileNumber");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "secondPartyInfo");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "statusKey");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "narration");
            int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TxnTagBottomSheetV3.STREAM_SOURCE);
            int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p524r4.HicDZW.KEY_TXN_CATEGORY);
            int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "maskAmount");
            int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "docUpdatedDate");
            int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnDate");
            int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "ctasMap");
            int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnActionLabel");
            int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "userInstrumentInfo");
            int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "searchableStrings");
            int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnTag");
            int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isHiddenTxn");
            int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "remarks");
            int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "errorCode");
            int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "repeatPaymentUrl");
            int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnType");
            int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isSelfTransfer");
            int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnMode");
            int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dedupeCategory");
            int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localTxnValidity");
            int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "transactionInstrument");
            int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "firstPartyInfo");
            int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "message");
            int iZDWsfFRp33 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
            int iZDWsfFRp34 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData");
            int iZDWsfFRp35 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "instrumentResId");
            int iZDWsfFRp36 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_1");
            int iZDWsfFRp37 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_2");
            int iZDWsfFRp38 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_1");
            int iZDWsfFRp39 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_2");
            int iZDWsfFRp40 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_1");
            int iZDWsfFRp41 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_2");
            int iZDWsfFRp42 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_1");
            int iZDWsfFRp43 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_2");
            int iZDWsfFRp44 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_1");
            int iZDWsfFRp45 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_2");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                Double dValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(iZDWsfFRp3));
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp4));
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                String strXtQACAHT7 = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                Integer numValueOf2 = lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp9));
                String strXtQACAHT8 = lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10);
                String strXtQACAHT9 = lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11);
                Integer numValueOf3 = lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp12));
                Integer numValueOf4 = lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp13));
                if (numValueOf4 == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf4.intValue() != 0);
                }
                Long lValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp14));
                int i16 = iZDWsfFRp15;
                long j10 = lNd998wIqeJCB.getLong(i16);
                int i17 = iZDWsfFRp16;
                String strXtQACAHT10 = lNd998wIqeJCB.isNull(i17) ? null : lNd998wIqeJCB.xtQACAHT(i17);
                int i18 = iZDWsfFRp17;
                String strXtQACAHT11 = lNd998wIqeJCB.isNull(i18) ? null : lNd998wIqeJCB.xtQACAHT(i18);
                iZDWsfFRp17 = i18;
                int i19 = iZDWsfFRp18;
                String strXtQACAHT12 = lNd998wIqeJCB.isNull(i19) ? null : lNd998wIqeJCB.xtQACAHT(i19);
                iZDWsfFRp18 = i19;
                int i20 = iZDWsfFRp19;
                String strXtQACAHT13 = lNd998wIqeJCB.isNull(i20) ? null : lNd998wIqeJCB.xtQACAHT(i20);
                iZDWsfFRp19 = i20;
                int i21 = iZDWsfFRp20;
                String strXtQACAHT14 = lNd998wIqeJCB.isNull(i21) ? null : lNd998wIqeJCB.xtQACAHT(i21);
                iZDWsfFRp20 = i21;
                int i22 = iZDWsfFRp21;
                Integer numValueOf5 = lNd998wIqeJCB.isNull(i22) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i22));
                if (numValueOf5 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf5.intValue() != 0);
                }
                iZDWsfFRp22 = iZDWsfFRp22;
                String strXtQACAHT15 = lNd998wIqeJCB.isNull(iZDWsfFRp22) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp22);
                iZDWsfFRp23 = iZDWsfFRp23;
                if (lNd998wIqeJCB.isNull(iZDWsfFRp23)) {
                    i13 = iZDWsfFRp24;
                    strXtQACAHT = null;
                } else {
                    i13 = iZDWsfFRp24;
                    strXtQACAHT = lNd998wIqeJCB.xtQACAHT(iZDWsfFRp23);
                }
                if (lNd998wIqeJCB.isNull(i13)) {
                    i14 = iZDWsfFRp25;
                    str4 = null;
                } else {
                    String strXtQACAHT16 = lNd998wIqeJCB.xtQACAHT(i13);
                    i14 = iZDWsfFRp25;
                    str4 = strXtQACAHT16;
                }
                Integer numValueOf6 = lNd998wIqeJCB.isNull(i14) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i14));
                int i23 = iZDWsfFRp26;
                Integer numValueOf7 = lNd998wIqeJCB.isNull(i23) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i23));
                if (numValueOf7 == null) {
                    boolValueOf3 = null;
                } else {
                    boolValueOf3 = Boolean.valueOf(numValueOf7.intValue() != 0);
                }
                int i24 = iZDWsfFRp27;
                int i25 = (int) lNd998wIqeJCB.getLong(i24);
                int i26 = iZDWsfFRp28;
                int i27 = (int) lNd998wIqeJCB.getLong(i26);
                int i28 = iZDWsfFRp29;
                Integer numValueOf8 = lNd998wIqeJCB.isNull(i28) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i28));
                iZDWsfFRp30 = iZDWsfFRp30;
                String strXtQACAHT17 = lNd998wIqeJCB.isNull(iZDWsfFRp30) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp30);
                iZDWsfFRp31 = iZDWsfFRp31;
                String strXtQACAHT18 = lNd998wIqeJCB.isNull(iZDWsfFRp31) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp31);
                int i29 = iZDWsfFRp32;
                String strXtQACAHT19 = lNd998wIqeJCB.isNull(i29) ? null : lNd998wIqeJCB.xtQACAHT(i29);
                iZDWsfFRp32 = i29;
                int i30 = iZDWsfFRp33;
                String strXtQACAHT20 = lNd998wIqeJCB.isNull(i30) ? null : lNd998wIqeJCB.xtQACAHT(i30);
                iZDWsfFRp33 = i30;
                int i31 = iZDWsfFRp34;
                String strXtQACAHT21 = lNd998wIqeJCB.isNull(i31) ? null : lNd998wIqeJCB.xtQACAHT(i31);
                iZDWsfFRp34 = i31;
                int i32 = iZDWsfFRp35;
                Integer numValueOf9 = lNd998wIqeJCB.isNull(i32) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i32));
                iZDWsfFRp36 = iZDWsfFRp36;
                String strXtQACAHT22 = lNd998wIqeJCB.isNull(iZDWsfFRp36) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp36);
                iZDWsfFRp37 = iZDWsfFRp37;
                String strXtQACAHT23 = lNd998wIqeJCB.isNull(iZDWsfFRp37) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp37);
                iZDWsfFRp35 = i32;
                iZDWsfFRp38 = iZDWsfFRp38;
                Integer numValueOf10 = lNd998wIqeJCB.isNull(iZDWsfFRp38) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp38));
                if (numValueOf10 == null) {
                    boolValueOf4 = null;
                } else {
                    boolValueOf4 = Boolean.valueOf(numValueOf10.intValue() != 0);
                }
                iZDWsfFRp39 = iZDWsfFRp39;
                Integer numValueOf11 = lNd998wIqeJCB.isNull(iZDWsfFRp39) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp39));
                if (numValueOf11 == null) {
                    boolValueOf5 = null;
                } else {
                    boolValueOf5 = Boolean.valueOf(numValueOf11.intValue() != 0);
                }
                iZDWsfFRp40 = iZDWsfFRp40;
                Integer numValueOf12 = lNd998wIqeJCB.isNull(iZDWsfFRp40) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp40));
                int i33 = iZDWsfFRp41;
                Integer numValueOf13 = lNd998wIqeJCB.isNull(i33) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i33));
                int i34 = iZDWsfFRp42;
                Long lValueOf2 = lNd998wIqeJCB.isNull(i34) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i34));
                int i35 = iZDWsfFRp43;
                Long lValueOf3 = lNd998wIqeJCB.isNull(i35) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i35));
                iZDWsfFRp42 = i34;
                int i36 = iZDWsfFRp44;
                String strXtQACAHT24 = lNd998wIqeJCB.isNull(i36) ? null : lNd998wIqeJCB.xtQACAHT(i36);
                iZDWsfFRp44 = i36;
                int i37 = iZDWsfFRp45;
                iZDWsfFRp45 = i37;
                arrayList.add(new ROakya(strXtQACAHT2, strXtQACAHT3, dValueOf, numValueOf, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, strXtQACAHT7, numValueOf2, strXtQACAHT8, strXtQACAHT9, numValueOf3, boolValueOf, lValueOf, j10, strXtQACAHT10, strXtQACAHT11, strXtQACAHT12, strXtQACAHT13, strXtQACAHT14, boolValueOf2, strXtQACAHT15, strXtQACAHT, str4, numValueOf6, boolValueOf3, i25, i27, numValueOf8, strXtQACAHT17, strXtQACAHT18, strXtQACAHT19, strXtQACAHT20, strXtQACAHT21, numValueOf9, strXtQACAHT22, strXtQACAHT23, boolValueOf4, boolValueOf5, numValueOf12, numValueOf13, lValueOf2, lValueOf3, strXtQACAHT24, lNd998wIqeJCB.isNull(i37) ? null : lNd998wIqeJCB.xtQACAHT(i37)));
                iZDWsfFRp15 = i16;
                iZDWsfFRp43 = i35;
                iZDWsfFRp41 = i33;
                iZDWsfFRp16 = i17;
                iZDWsfFRp27 = i24;
                iZDWsfFRp28 = i26;
                iZDWsfFRp = iZDWsfFRp;
                iZDWsfFRp2 = iZDWsfFRp2;
                iZDWsfFRp3 = iZDWsfFRp3;
                iZDWsfFRp29 = i28;
                iZDWsfFRp21 = i22;
                iZDWsfFRp24 = i13;
                iZDWsfFRp25 = i14;
                iZDWsfFRp4 = iZDWsfFRp4;
                iZDWsfFRp26 = i23;
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ List tV9jQB5(String str, int i10, Integer num, String str2, String str3, long j10, List list, int i11, int i12, subv8.AAnYcst aAnYcst) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB(str);
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            if (num == null) {
                lNd998wIqeJCB.eImdmIyv(2);
            } else {
                lNd998wIqeJCB.sMxPLer(2, num.intValue());
            }
            if (str2 == null) {
                lNd998wIqeJCB.eImdmIyv(3);
            } else {
                lNd998wIqeJCB.mdZSo(3, str2);
            }
            if (str3 == null) {
                lNd998wIqeJCB.eImdmIyv(4);
            } else {
                lNd998wIqeJCB.mdZSo(4, str3);
            }
            lNd998wIqeJCB.sMxPLer(5, j10);
            Iterator it2 = list.iterator();
            int i13 = 6;
            while (it2.hasNext()) {
                Integer num2 = (Integer) it2.next();
                if (num2 == null) {
                    lNd998wIqeJCB.eImdmIyv(i13);
                } else {
                    lNd998wIqeJCB.sMxPLer(i13, num2.intValue());
                }
                i13++;
            }
            lNd998wIqeJCB.sMxPLer(i11 + 6, i12);
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnId");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sourceTxnId");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "amount");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnIndicator");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "identifier");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "countryCode");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mobileNumber");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "secondPartyInfo");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "statusKey");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "narration");
            int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TxnTagBottomSheetV3.STREAM_SOURCE);
            int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p524r4.HicDZW.KEY_TXN_CATEGORY);
            int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "maskAmount");
            int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "docUpdatedDate");
            int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnDate");
            int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "ctasMap");
            int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnActionLabel");
            int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "userInstrumentInfo");
            int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "searchableStrings");
            int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnTag");
            int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isHiddenTxn");
            int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "remarks");
            int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "errorCode");
            int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "repeatPaymentUrl");
            int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnType");
            int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isSelfTransfer");
            int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnMode");
            int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dedupeCategory");
            int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localTxnValidity");
            int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "transactionInstrument");
            int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "firstPartyInfo");
            int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "message");
            int iZDWsfFRp33 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
            int iZDWsfFRp34 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData");
            int iZDWsfFRp35 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "instrumentResId");
            int iZDWsfFRp36 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_1");
            int iZDWsfFRp37 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_2");
            int iZDWsfFRp38 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_1");
            int iZDWsfFRp39 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_2");
            int iZDWsfFRp40 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_1");
            int iZDWsfFRp41 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_2");
            int iZDWsfFRp42 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_1");
            int iZDWsfFRp43 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_2");
            int iZDWsfFRp44 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_1");
            int iZDWsfFRp45 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_2");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                Double dValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(iZDWsfFRp3));
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp4));
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5);
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                Integer numValueOf2 = lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp9));
                String strXtQACAHT7 = lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10);
                String strXtQACAHT8 = lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11);
                Integer numValueOf3 = lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp12));
                Integer numValueOf4 = lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp13));
                if (numValueOf4 == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf4.intValue() != 0);
                }
                Long lValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp14));
                int i14 = iZDWsfFRp15;
                long j11 = lNd998wIqeJCB.getLong(i14);
                int i15 = iZDWsfFRp16;
                String strXtQACAHT9 = lNd998wIqeJCB.isNull(i15) ? null : lNd998wIqeJCB.xtQACAHT(i15);
                int i16 = iZDWsfFRp17;
                String strXtQACAHT10 = lNd998wIqeJCB.isNull(i16) ? null : lNd998wIqeJCB.xtQACAHT(i16);
                iZDWsfFRp17 = i16;
                int i17 = iZDWsfFRp18;
                String strXtQACAHT11 = lNd998wIqeJCB.isNull(i17) ? null : lNd998wIqeJCB.xtQACAHT(i17);
                iZDWsfFRp18 = i17;
                int i18 = iZDWsfFRp19;
                String strXtQACAHT12 = lNd998wIqeJCB.isNull(i18) ? null : lNd998wIqeJCB.xtQACAHT(i18);
                iZDWsfFRp19 = i18;
                int i19 = iZDWsfFRp20;
                String strXtQACAHT13 = lNd998wIqeJCB.isNull(i19) ? null : lNd998wIqeJCB.xtQACAHT(i19);
                iZDWsfFRp20 = i19;
                int i20 = iZDWsfFRp21;
                Integer numValueOf5 = lNd998wIqeJCB.isNull(i20) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i20));
                if (numValueOf5 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf5.intValue() != 0);
                }
                int i21 = iZDWsfFRp22;
                String strXtQACAHT14 = lNd998wIqeJCB.isNull(i21) ? null : lNd998wIqeJCB.xtQACAHT(i21);
                iZDWsfFRp23 = iZDWsfFRp23;
                String strXtQACAHT15 = lNd998wIqeJCB.isNull(iZDWsfFRp23) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp23);
                int i22 = iZDWsfFRp24;
                String strXtQACAHT16 = lNd998wIqeJCB.isNull(i22) ? null : lNd998wIqeJCB.xtQACAHT(i22);
                iZDWsfFRp24 = i22;
                int i23 = iZDWsfFRp25;
                Integer numValueOf6 = lNd998wIqeJCB.isNull(i23) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i23));
                int i24 = iZDWsfFRp26;
                Integer numValueOf7 = lNd998wIqeJCB.isNull(i24) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i24));
                if (numValueOf7 == null) {
                    boolValueOf3 = null;
                } else {
                    boolValueOf3 = Boolean.valueOf(numValueOf7.intValue() != 0);
                }
                int i25 = iZDWsfFRp27;
                int i26 = (int) lNd998wIqeJCB.getLong(i25);
                int i27 = iZDWsfFRp28;
                int i28 = (int) lNd998wIqeJCB.getLong(i27);
                int i29 = iZDWsfFRp29;
                Integer numValueOf8 = lNd998wIqeJCB.isNull(i29) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i29));
                iZDWsfFRp30 = iZDWsfFRp30;
                String strXtQACAHT17 = lNd998wIqeJCB.isNull(iZDWsfFRp30) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp30);
                iZDWsfFRp31 = iZDWsfFRp31;
                String strXtQACAHT18 = lNd998wIqeJCB.isNull(iZDWsfFRp31) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp31);
                int i30 = iZDWsfFRp32;
                String strXtQACAHT19 = lNd998wIqeJCB.isNull(i30) ? null : lNd998wIqeJCB.xtQACAHT(i30);
                iZDWsfFRp32 = i30;
                int i31 = iZDWsfFRp33;
                String strXtQACAHT20 = lNd998wIqeJCB.isNull(i31) ? null : lNd998wIqeJCB.xtQACAHT(i31);
                iZDWsfFRp33 = i31;
                int i32 = iZDWsfFRp34;
                String strXtQACAHT21 = lNd998wIqeJCB.isNull(i32) ? null : lNd998wIqeJCB.xtQACAHT(i32);
                iZDWsfFRp34 = i32;
                int i33 = iZDWsfFRp35;
                Integer numValueOf9 = lNd998wIqeJCB.isNull(i33) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i33));
                iZDWsfFRp36 = iZDWsfFRp36;
                String strXtQACAHT22 = lNd998wIqeJCB.isNull(iZDWsfFRp36) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp36);
                iZDWsfFRp37 = iZDWsfFRp37;
                String strXtQACAHT23 = lNd998wIqeJCB.isNull(iZDWsfFRp37) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp37);
                iZDWsfFRp35 = i33;
                iZDWsfFRp38 = iZDWsfFRp38;
                Integer numValueOf10 = lNd998wIqeJCB.isNull(iZDWsfFRp38) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp38));
                if (numValueOf10 == null) {
                    boolValueOf4 = null;
                } else {
                    boolValueOf4 = Boolean.valueOf(numValueOf10.intValue() != 0);
                }
                iZDWsfFRp39 = iZDWsfFRp39;
                Integer numValueOf11 = lNd998wIqeJCB.isNull(iZDWsfFRp39) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp39));
                if (numValueOf11 == null) {
                    boolValueOf5 = null;
                } else {
                    boolValueOf5 = Boolean.valueOf(numValueOf11.intValue() != 0);
                }
                iZDWsfFRp40 = iZDWsfFRp40;
                Integer numValueOf12 = lNd998wIqeJCB.isNull(iZDWsfFRp40) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp40));
                int i34 = iZDWsfFRp41;
                Integer numValueOf13 = lNd998wIqeJCB.isNull(i34) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i34));
                int i35 = iZDWsfFRp42;
                Long lValueOf2 = lNd998wIqeJCB.isNull(i35) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i35));
                int i36 = iZDWsfFRp43;
                Long lValueOf3 = lNd998wIqeJCB.isNull(i36) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i36));
                iZDWsfFRp42 = i35;
                int i37 = iZDWsfFRp44;
                String strXtQACAHT24 = lNd998wIqeJCB.isNull(i37) ? null : lNd998wIqeJCB.xtQACAHT(i37);
                iZDWsfFRp44 = i37;
                int i38 = iZDWsfFRp45;
                iZDWsfFRp45 = i38;
                arrayList.add(new ROakya(strXtQACAHT, strXtQACAHT2, dValueOf, numValueOf, strXtQACAHT3, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, numValueOf2, strXtQACAHT7, strXtQACAHT8, numValueOf3, boolValueOf, lValueOf, j11, strXtQACAHT9, strXtQACAHT10, strXtQACAHT11, strXtQACAHT12, strXtQACAHT13, boolValueOf2, strXtQACAHT14, strXtQACAHT15, strXtQACAHT16, numValueOf6, boolValueOf3, i26, i28, numValueOf8, strXtQACAHT17, strXtQACAHT18, strXtQACAHT19, strXtQACAHT20, strXtQACAHT21, numValueOf9, strXtQACAHT22, strXtQACAHT23, boolValueOf4, boolValueOf5, numValueOf12, numValueOf13, lValueOf2, lValueOf3, strXtQACAHT24, lNd998wIqeJCB.isNull(i38) ? null : lNd998wIqeJCB.xtQACAHT(i38)));
                iZDWsfFRp15 = i14;
                iZDWsfFRp43 = i36;
                iZDWsfFRp41 = i34;
                iZDWsfFRp16 = i15;
                iZDWsfFRp27 = i25;
                iZDWsfFRp28 = i27;
                iZDWsfFRp = iZDWsfFRp;
                iZDWsfFRp2 = iZDWsfFRp2;
                iZDWsfFRp3 = iZDWsfFRp3;
                iZDWsfFRp21 = i20;
                iZDWsfFRp29 = i29;
                iZDWsfFRp22 = i21;
                iZDWsfFRp25 = i23;
                iZDWsfFRp4 = iZDWsfFRp4;
                iZDWsfFRp26 = i24;
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Long u4hrVG5i(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT MIN(txnDate) FROM UthListingEntity");
        try {
            Long lValueOf = null;
            if (lNd998wIqeJCB.iQJlO() && !lNd998wIqeJCB.isNull(0)) {
                lValueOf = Long.valueOf(lNd998wIqeJCB.getLong(0));
            }
            return lValueOf;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ List wzitIAJ8(String str, List list, int i10, List list2, int i11, List list3, int i12, List list4, int i13, int i14, int i15, int i16, int i17, List list5, int i18, int i19, List list6, int i20, int i21, String str2, String str3, Long l10, Long l11, String str4, long j10, int i22, int i23, int i24, subv8.AAnYcst aAnYcst) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB(str);
        try {
            Iterator it2 = list.iterator();
            int i25 = 1;
            while (it2.hasNext()) {
                String str5 = (String) it2.next();
                if (str5 == null) {
                    lNd998wIqeJCB.eImdmIyv(i25);
                } else {
                    lNd998wIqeJCB.mdZSo(i25, str5);
                }
                i25++;
            }
            int i26 = i10 + 1;
            Iterator it3 = list2.iterator();
            int i27 = i26;
            while (it3.hasNext()) {
                String str6 = (String) it3.next();
                if (str6 == null) {
                    lNd998wIqeJCB.eImdmIyv(i27);
                } else {
                    lNd998wIqeJCB.mdZSo(i27, str6);
                }
                i27++;
            }
            int i28 = i26 + i11;
            Iterator it4 = list3.iterator();
            int i29 = i28;
            while (it4.hasNext()) {
                String str7 = (String) it4.next();
                if (str7 == null) {
                    lNd998wIqeJCB.eImdmIyv(i29);
                } else {
                    lNd998wIqeJCB.mdZSo(i29, str7);
                }
                i29++;
            }
            int i30 = i28 + i12;
            Iterator it5 = list4.iterator();
            int i31 = i30;
            while (it5.hasNext()) {
                String str8 = (String) it5.next();
                if (str8 == null) {
                    lNd998wIqeJCB.eImdmIyv(i31);
                } else {
                    lNd998wIqeJCB.mdZSo(i31, str8);
                }
                i31++;
            }
            lNd998wIqeJCB.sMxPLer(i30 + i13, i14);
            lNd998wIqeJCB.sMxPLer(i10 + 2 + i11 + i12 + i13, i15);
            lNd998wIqeJCB.sMxPLer(i10 + 3 + i11 + i12 + i13, i16);
            lNd998wIqeJCB.sMxPLer(i10 + 4 + i11 + i12 + i13, i17);
            int i32 = i10 + 5 + i11 + i12 + i13;
            Iterator it6 = list5.iterator();
            int i33 = i32;
            while (it6.hasNext()) {
                String str9 = (String) it6.next();
                if (str9 == null) {
                    lNd998wIqeJCB.eImdmIyv(i33);
                } else {
                    lNd998wIqeJCB.mdZSo(i33, str9);
                }
                i33++;
            }
            lNd998wIqeJCB.sMxPLer(i32 + i18, i19);
            int i34 = i10 + 6 + i11 + i12 + i13 + i18;
            Iterator it7 = list6.iterator();
            int i35 = i34;
            while (it7.hasNext()) {
                String str10 = (String) it7.next();
                if (str10 == null) {
                    lNd998wIqeJCB.eImdmIyv(i35);
                } else {
                    lNd998wIqeJCB.mdZSo(i35, str10);
                }
                i35++;
            }
            lNd998wIqeJCB.sMxPLer(i34 + i20, i21);
            int i36 = i10 + 7 + i11 + i12 + i13 + i18 + i20;
            if (str2 == null) {
                lNd998wIqeJCB.eImdmIyv(i36);
            } else {
                lNd998wIqeJCB.mdZSo(i36, str2);
            }
            int i37 = i10 + 8 + i11 + i12 + i13 + i18 + i20;
            if (str3 == null) {
                lNd998wIqeJCB.eImdmIyv(i37);
            } else {
                lNd998wIqeJCB.mdZSo(i37, str3);
            }
            int i38 = i10 + 9 + i11 + i12 + i13 + i18 + i20;
            if (l10 == null) {
                lNd998wIqeJCB.eImdmIyv(i38);
            } else {
                lNd998wIqeJCB.sMxPLer(i38, l10.longValue());
            }
            int i39 = i10 + 10 + i11 + i12 + i13 + i18 + i20;
            if (l11 == null) {
                lNd998wIqeJCB.eImdmIyv(i39);
            } else {
                lNd998wIqeJCB.sMxPLer(i39, l11.longValue());
            }
            int i40 = i10 + 11 + i11 + i12 + i13 + i18 + i20;
            if (str4 == null) {
                lNd998wIqeJCB.eImdmIyv(i40);
            } else {
                lNd998wIqeJCB.mdZSo(i40, str4);
            }
            int i41 = i10 + 12 + i11 + i12 + i13 + i18 + i20;
            if (str4 == null) {
                lNd998wIqeJCB.eImdmIyv(i41);
            } else {
                lNd998wIqeJCB.mdZSo(i41, str4);
            }
            lNd998wIqeJCB.sMxPLer(i10 + 13 + i11 + i12 + i13 + i18 + i20, j10);
            lNd998wIqeJCB.sMxPLer(i10 + 14 + i11 + i12 + i13 + i18 + i20, i22);
            lNd998wIqeJCB.sMxPLer(i10 + 15 + i11 + i12 + i13 + i18 + i20, i23);
            lNd998wIqeJCB.sMxPLer(i10 + 16 + i11 + i12 + i13 + i18 + i20, i24);
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnId");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sourceTxnId");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "amount");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnIndicator");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "identifier");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "countryCode");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mobileNumber");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "secondPartyInfo");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "statusKey");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "narration");
            int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TxnTagBottomSheetV3.STREAM_SOURCE);
            int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p524r4.HicDZW.KEY_TXN_CATEGORY);
            int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "maskAmount");
            int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "docUpdatedDate");
            int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnDate");
            int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "ctasMap");
            int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnActionLabel");
            int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "userInstrumentInfo");
            int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "searchableStrings");
            int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnTag");
            int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isHiddenTxn");
            int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "remarks");
            int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "errorCode");
            int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "repeatPaymentUrl");
            int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnType");
            int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isSelfTransfer");
            int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnMode");
            int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dedupeCategory");
            int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localTxnValidity");
            int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "transactionInstrument");
            int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "firstPartyInfo");
            int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "message");
            int iZDWsfFRp33 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
            int iZDWsfFRp34 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData");
            int iZDWsfFRp35 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "instrumentResId");
            int iZDWsfFRp36 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_1");
            int iZDWsfFRp37 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_2");
            int iZDWsfFRp38 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_1");
            int iZDWsfFRp39 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_2");
            int iZDWsfFRp40 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_1");
            int iZDWsfFRp41 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_2");
            int iZDWsfFRp42 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_1");
            int iZDWsfFRp43 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_2");
            int iZDWsfFRp44 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_1");
            int iZDWsfFRp45 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_2");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                Double dValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(iZDWsfFRp3));
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp4));
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5);
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                Integer numValueOf2 = lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp9));
                String strXtQACAHT7 = lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10);
                String strXtQACAHT8 = lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11);
                Integer numValueOf3 = lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp12));
                Integer numValueOf4 = lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp13));
                if (numValueOf4 == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf4.intValue() != 0);
                }
                Long lValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp14));
                int i42 = iZDWsfFRp15;
                long j11 = lNd998wIqeJCB.getLong(i42);
                int i43 = iZDWsfFRp16;
                String strXtQACAHT9 = lNd998wIqeJCB.isNull(i43) ? null : lNd998wIqeJCB.xtQACAHT(i43);
                int i44 = iZDWsfFRp17;
                String strXtQACAHT10 = lNd998wIqeJCB.isNull(i44) ? null : lNd998wIqeJCB.xtQACAHT(i44);
                iZDWsfFRp17 = i44;
                int i45 = iZDWsfFRp18;
                String strXtQACAHT11 = lNd998wIqeJCB.isNull(i45) ? null : lNd998wIqeJCB.xtQACAHT(i45);
                iZDWsfFRp18 = i45;
                int i46 = iZDWsfFRp19;
                String strXtQACAHT12 = lNd998wIqeJCB.isNull(i46) ? null : lNd998wIqeJCB.xtQACAHT(i46);
                iZDWsfFRp19 = i46;
                int i47 = iZDWsfFRp20;
                String strXtQACAHT13 = lNd998wIqeJCB.isNull(i47) ? null : lNd998wIqeJCB.xtQACAHT(i47);
                iZDWsfFRp20 = i47;
                int i48 = iZDWsfFRp21;
                Integer numValueOf5 = lNd998wIqeJCB.isNull(i48) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i48));
                if (numValueOf5 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf5.intValue() != 0);
                }
                int i49 = iZDWsfFRp22;
                String strXtQACAHT14 = lNd998wIqeJCB.isNull(i49) ? null : lNd998wIqeJCB.xtQACAHT(i49);
                int i50 = iZDWsfFRp23;
                String strXtQACAHT15 = lNd998wIqeJCB.isNull(i50) ? null : lNd998wIqeJCB.xtQACAHT(i50);
                int i51 = iZDWsfFRp24;
                String strXtQACAHT16 = lNd998wIqeJCB.isNull(i51) ? null : lNd998wIqeJCB.xtQACAHT(i51);
                iZDWsfFRp24 = i51;
                int i52 = iZDWsfFRp25;
                Integer numValueOf6 = lNd998wIqeJCB.isNull(i52) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i52));
                int i53 = iZDWsfFRp26;
                Integer numValueOf7 = lNd998wIqeJCB.isNull(i53) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i53));
                if (numValueOf7 == null) {
                    boolValueOf3 = null;
                } else {
                    boolValueOf3 = Boolean.valueOf(numValueOf7.intValue() != 0);
                }
                int i54 = (int) lNd998wIqeJCB.getLong(iZDWsfFRp27);
                int i55 = iZDWsfFRp28;
                int i56 = iZDWsfFRp27;
                int i57 = (int) lNd998wIqeJCB.getLong(i55);
                int i58 = iZDWsfFRp29;
                Integer numValueOf8 = lNd998wIqeJCB.isNull(i58) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i58));
                int i59 = iZDWsfFRp30;
                String strXtQACAHT17 = lNd998wIqeJCB.isNull(i59) ? null : lNd998wIqeJCB.xtQACAHT(i59);
                int i60 = iZDWsfFRp31;
                String strXtQACAHT18 = lNd998wIqeJCB.isNull(i60) ? null : lNd998wIqeJCB.xtQACAHT(i60);
                iZDWsfFRp30 = i59;
                int i61 = iZDWsfFRp32;
                String strXtQACAHT19 = lNd998wIqeJCB.isNull(i61) ? null : lNd998wIqeJCB.xtQACAHT(i61);
                iZDWsfFRp32 = i61;
                int i62 = iZDWsfFRp33;
                String strXtQACAHT20 = lNd998wIqeJCB.isNull(i62) ? null : lNd998wIqeJCB.xtQACAHT(i62);
                iZDWsfFRp33 = i62;
                int i63 = iZDWsfFRp34;
                String strXtQACAHT21 = lNd998wIqeJCB.isNull(i63) ? null : lNd998wIqeJCB.xtQACAHT(i63);
                iZDWsfFRp34 = i63;
                int i64 = iZDWsfFRp35;
                Integer numValueOf9 = lNd998wIqeJCB.isNull(i64) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i64));
                int i65 = iZDWsfFRp36;
                String strXtQACAHT22 = lNd998wIqeJCB.isNull(i65) ? null : lNd998wIqeJCB.xtQACAHT(i65);
                int i66 = iZDWsfFRp37;
                String strXtQACAHT23 = lNd998wIqeJCB.isNull(i66) ? null : lNd998wIqeJCB.xtQACAHT(i66);
                int i67 = iZDWsfFRp38;
                Integer numValueOf10 = lNd998wIqeJCB.isNull(i67) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i67));
                if (numValueOf10 == null) {
                    boolValueOf4 = null;
                } else {
                    boolValueOf4 = Boolean.valueOf(numValueOf10.intValue() != 0);
                }
                iZDWsfFRp39 = iZDWsfFRp39;
                Integer numValueOf11 = lNd998wIqeJCB.isNull(iZDWsfFRp39) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp39));
                if (numValueOf11 == null) {
                    boolValueOf5 = null;
                } else {
                    boolValueOf5 = Boolean.valueOf(numValueOf11.intValue() != 0);
                }
                int i68 = iZDWsfFRp40;
                Integer numValueOf12 = lNd998wIqeJCB.isNull(i68) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i68));
                int i69 = iZDWsfFRp41;
                Integer numValueOf13 = lNd998wIqeJCB.isNull(i69) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i69));
                int i70 = iZDWsfFRp42;
                Long lValueOf2 = lNd998wIqeJCB.isNull(i70) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i70));
                int i71 = iZDWsfFRp43;
                Long lValueOf3 = lNd998wIqeJCB.isNull(i71) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i71));
                iZDWsfFRp41 = i69;
                int i72 = iZDWsfFRp44;
                String strXtQACAHT24 = lNd998wIqeJCB.isNull(i72) ? null : lNd998wIqeJCB.xtQACAHT(i72);
                iZDWsfFRp44 = i72;
                int i73 = iZDWsfFRp45;
                iZDWsfFRp45 = i73;
                arrayList.add(new ROakya(strXtQACAHT, strXtQACAHT2, dValueOf, numValueOf, strXtQACAHT3, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, numValueOf2, strXtQACAHT7, strXtQACAHT8, numValueOf3, boolValueOf, lValueOf, j11, strXtQACAHT9, strXtQACAHT10, strXtQACAHT11, strXtQACAHT12, strXtQACAHT13, boolValueOf2, strXtQACAHT14, strXtQACAHT15, strXtQACAHT16, numValueOf6, boolValueOf3, i54, i57, numValueOf8, strXtQACAHT17, strXtQACAHT18, strXtQACAHT19, strXtQACAHT20, strXtQACAHT21, numValueOf9, strXtQACAHT22, strXtQACAHT23, boolValueOf4, boolValueOf5, numValueOf12, numValueOf13, lValueOf2, lValueOf3, strXtQACAHT24, lNd998wIqeJCB.isNull(i73) ? null : lNd998wIqeJCB.xtQACAHT(i73)));
                iZDWsfFRp6 = iZDWsfFRp6;
                iZDWsfFRp31 = i60;
                iZDWsfFRp35 = i64;
                iZDWsfFRp36 = i65;
                iZDWsfFRp37 = i66;
                iZDWsfFRp38 = i67;
                iZDWsfFRp42 = i70;
                iZDWsfFRp43 = i71;
                iZDWsfFRp40 = i68;
                iZDWsfFRp = iZDWsfFRp;
                iZDWsfFRp2 = iZDWsfFRp2;
                iZDWsfFRp3 = iZDWsfFRp3;
                iZDWsfFRp21 = i48;
                iZDWsfFRp22 = i49;
                iZDWsfFRp23 = i50;
                iZDWsfFRp5 = iZDWsfFRp5;
                iZDWsfFRp26 = i53;
                iZDWsfFRp27 = i56;
                iZDWsfFRp28 = i55;
                iZDWsfFRp25 = i52;
                iZDWsfFRp29 = i58;
                iZDWsfFRp15 = i42;
                iZDWsfFRp16 = i43;
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ List xtDvlagA(long j10, Integer num, int i10, subv8.AAnYcst aAnYcst) throws Throwable {
        subv8.LNd998w lNd998w;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("\n        SELECT * FROM UthListingEntity where txnDate >= ? AND txnIndicator = ? ORDER BY\n        txnDate DESC LIMIT ?\n        ");
        try {
            lNd998wIqeJCB.sMxPLer(1, j10);
            if (num == null) {
                lNd998wIqeJCB.eImdmIyv(2);
            } else {
                lNd998wIqeJCB.sMxPLer(2, num.intValue());
            }
            lNd998wIqeJCB.sMxPLer(3, i10);
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnId");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sourceTxnId");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "amount");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnIndicator");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "identifier");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "countryCode");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mobileNumber");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "secondPartyInfo");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "statusKey");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "narration");
            int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TxnTagBottomSheetV3.STREAM_SOURCE);
            int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p524r4.HicDZW.KEY_TXN_CATEGORY);
            int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "maskAmount");
            int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "docUpdatedDate");
            int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnDate");
            int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "ctasMap");
            int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnActionLabel");
            int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "userInstrumentInfo");
            int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "searchableStrings");
            int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnTag");
            int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isHiddenTxn");
            int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "remarks");
            int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "errorCode");
            int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "repeatPaymentUrl");
            int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnType");
            int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isSelfTransfer");
            int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnMode");
            int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dedupeCategory");
            int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localTxnValidity");
            int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "transactionInstrument");
            int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "firstPartyInfo");
            int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "message");
            int iZDWsfFRp33 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
            int iZDWsfFRp34 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData");
            int iZDWsfFRp35 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "instrumentResId");
            int iZDWsfFRp36 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_1");
            int iZDWsfFRp37 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_2");
            int iZDWsfFRp38 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_1");
            int iZDWsfFRp39 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_2");
            int iZDWsfFRp40 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_1");
            int iZDWsfFRp41 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_2");
            int iZDWsfFRp42 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_1");
            int iZDWsfFRp43 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_2");
            int iZDWsfFRp44 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_1");
            int iZDWsfFRp45 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_2");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                Double dValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(iZDWsfFRp3));
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp4));
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5);
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                Integer numValueOf2 = lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp9));
                String strXtQACAHT7 = lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10);
                String strXtQACAHT8 = lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11);
                Integer numValueOf3 = lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp12));
                Integer numValueOf4 = lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp13));
                if (numValueOf4 == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf4.intValue() != 0);
                }
                Long lValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp14));
                int i11 = iZDWsfFRp15;
                long j11 = lNd998wIqeJCB.getLong(i11);
                int i12 = iZDWsfFRp16;
                String strXtQACAHT9 = lNd998wIqeJCB.isNull(i12) ? null : lNd998wIqeJCB.xtQACAHT(i12);
                int i13 = iZDWsfFRp17;
                String strXtQACAHT10 = lNd998wIqeJCB.isNull(i13) ? null : lNd998wIqeJCB.xtQACAHT(i13);
                iZDWsfFRp17 = i13;
                int i14 = iZDWsfFRp18;
                String strXtQACAHT11 = lNd998wIqeJCB.isNull(i14) ? null : lNd998wIqeJCB.xtQACAHT(i14);
                iZDWsfFRp18 = i14;
                int i15 = iZDWsfFRp19;
                String strXtQACAHT12 = lNd998wIqeJCB.isNull(i15) ? null : lNd998wIqeJCB.xtQACAHT(i15);
                iZDWsfFRp19 = i15;
                int i16 = iZDWsfFRp20;
                String strXtQACAHT13 = lNd998wIqeJCB.isNull(i16) ? null : lNd998wIqeJCB.xtQACAHT(i16);
                iZDWsfFRp20 = i16;
                int i17 = iZDWsfFRp21;
                Integer numValueOf5 = lNd998wIqeJCB.isNull(i17) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i17));
                if (numValueOf5 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf5.intValue() != 0);
                }
                int i18 = iZDWsfFRp22;
                String strXtQACAHT14 = lNd998wIqeJCB.isNull(i18) ? null : lNd998wIqeJCB.xtQACAHT(i18);
                int i19 = iZDWsfFRp23;
                String strXtQACAHT15 = lNd998wIqeJCB.isNull(i19) ? null : lNd998wIqeJCB.xtQACAHT(i19);
                int i20 = iZDWsfFRp24;
                String strXtQACAHT16 = lNd998wIqeJCB.isNull(i20) ? null : lNd998wIqeJCB.xtQACAHT(i20);
                iZDWsfFRp24 = i20;
                int i21 = iZDWsfFRp25;
                Integer numValueOf6 = lNd998wIqeJCB.isNull(i21) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i21));
                int i22 = iZDWsfFRp26;
                Integer numValueOf7 = lNd998wIqeJCB.isNull(i22) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i22));
                if (numValueOf7 == null) {
                    boolValueOf3 = null;
                } else {
                    boolValueOf3 = Boolean.valueOf(numValueOf7.intValue() != 0);
                }
                int i23 = iZDWsfFRp27;
                int i24 = (int) lNd998wIqeJCB.getLong(i23);
                int i25 = iZDWsfFRp28;
                int i26 = (int) lNd998wIqeJCB.getLong(i25);
                int i27 = iZDWsfFRp29;
                Integer numValueOf8 = lNd998wIqeJCB.isNull(i27) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i27));
                int i28 = iZDWsfFRp30;
                String strXtQACAHT17 = lNd998wIqeJCB.isNull(i28) ? null : lNd998wIqeJCB.xtQACAHT(i28);
                iZDWsfFRp31 = iZDWsfFRp31;
                String strXtQACAHT18 = lNd998wIqeJCB.isNull(iZDWsfFRp31) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp31);
                iZDWsfFRp30 = i28;
                int i29 = iZDWsfFRp32;
                String strXtQACAHT19 = lNd998wIqeJCB.isNull(i29) ? null : lNd998wIqeJCB.xtQACAHT(i29);
                iZDWsfFRp32 = i29;
                int i30 = iZDWsfFRp33;
                String strXtQACAHT20 = lNd998wIqeJCB.isNull(i30) ? null : lNd998wIqeJCB.xtQACAHT(i30);
                iZDWsfFRp33 = i30;
                int i31 = iZDWsfFRp34;
                String strXtQACAHT21 = lNd998wIqeJCB.isNull(i31) ? null : lNd998wIqeJCB.xtQACAHT(i31);
                iZDWsfFRp34 = i31;
                int i32 = iZDWsfFRp35;
                Integer numValueOf9 = lNd998wIqeJCB.isNull(i32) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i32));
                iZDWsfFRp36 = iZDWsfFRp36;
                String strXtQACAHT22 = lNd998wIqeJCB.isNull(iZDWsfFRp36) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp36);
                iZDWsfFRp37 = iZDWsfFRp37;
                String strXtQACAHT23 = lNd998wIqeJCB.isNull(iZDWsfFRp37) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp37);
                iZDWsfFRp35 = i32;
                int i33 = iZDWsfFRp38;
                Integer numValueOf10 = lNd998wIqeJCB.isNull(i33) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i33));
                if (numValueOf10 == null) {
                    boolValueOf4 = null;
                } else {
                    boolValueOf4 = Boolean.valueOf(numValueOf10.intValue() != 0);
                }
                iZDWsfFRp39 = iZDWsfFRp39;
                Integer numValueOf11 = lNd998wIqeJCB.isNull(iZDWsfFRp39) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp39));
                if (numValueOf11 == null) {
                    boolValueOf5 = null;
                } else {
                    boolValueOf5 = Boolean.valueOf(numValueOf11.intValue() != 0);
                }
                iZDWsfFRp40 = iZDWsfFRp40;
                Integer numValueOf12 = lNd998wIqeJCB.isNull(iZDWsfFRp40) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp40));
                int i34 = iZDWsfFRp41;
                Integer numValueOf13 = lNd998wIqeJCB.isNull(i34) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i34));
                int i35 = iZDWsfFRp42;
                Long lValueOf2 = lNd998wIqeJCB.isNull(i35) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i35));
                int i36 = iZDWsfFRp43;
                Long lValueOf3 = lNd998wIqeJCB.isNull(i36) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i36));
                iZDWsfFRp41 = i34;
                int i37 = iZDWsfFRp44;
                String strXtQACAHT24 = lNd998wIqeJCB.isNull(i37) ? null : lNd998wIqeJCB.xtQACAHT(i37);
                iZDWsfFRp44 = i37;
                int i38 = iZDWsfFRp45;
                lNd998w = lNd998wIqeJCB;
                try {
                    arrayList.add(new ROakya(strXtQACAHT, strXtQACAHT2, dValueOf, numValueOf, strXtQACAHT3, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, numValueOf2, strXtQACAHT7, strXtQACAHT8, numValueOf3, boolValueOf, lValueOf, j11, strXtQACAHT9, strXtQACAHT10, strXtQACAHT11, strXtQACAHT12, strXtQACAHT13, boolValueOf2, strXtQACAHT14, strXtQACAHT15, strXtQACAHT16, numValueOf6, boolValueOf3, i24, i26, numValueOf8, strXtQACAHT17, strXtQACAHT18, strXtQACAHT19, strXtQACAHT20, strXtQACAHT21, numValueOf9, strXtQACAHT22, strXtQACAHT23, boolValueOf4, boolValueOf5, numValueOf12, numValueOf13, lValueOf2, lValueOf3, strXtQACAHT24, lNd998wIqeJCB.isNull(i38) ? null : lNd998wIqeJCB.xtQACAHT(i38)));
                    iZDWsfFRp38 = i33;
                    iZDWsfFRp4 = iZDWsfFRp4;
                    iZDWsfFRp26 = i22;
                    iZDWsfFRp27 = i23;
                    iZDWsfFRp28 = i25;
                    iZDWsfFRp29 = i27;
                    iZDWsfFRp15 = i11;
                    iZDWsfFRp45 = i38;
                    iZDWsfFRp43 = i36;
                    iZDWsfFRp3 = iZDWsfFRp3;
                    iZDWsfFRp21 = i17;
                    iZDWsfFRp22 = i18;
                    iZDWsfFRp23 = i19;
                    lNd998wIqeJCB = lNd998w;
                    iZDWsfFRp = iZDWsfFRp;
                    iZDWsfFRp16 = i12;
                    iZDWsfFRp25 = i21;
                    iZDWsfFRp42 = i35;
                    iZDWsfFRp2 = iZDWsfFRp2;
                } catch (Throwable th2) {
                    th = th2;
                    lNd998w.close();
                    throw th;
                }
            }
            lNd998wIqeJCB.close();
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
            lNd998w = lNd998wIqeJCB;
        }
    }

    public static /* synthetic */ List yRR2N(subv8.AAnYcst aAnYcst) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM UthListingEntity WHERE verticalId != 'TPAP_PASSBOOK' AND statusKey=1");
        try {
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnId");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sourceTxnId");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "amount");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnIndicator");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "identifier");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "countryCode");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mobileNumber");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "secondPartyInfo");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "statusKey");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "narration");
            int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TxnTagBottomSheetV3.STREAM_SOURCE);
            int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p524r4.HicDZW.KEY_TXN_CATEGORY);
            int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "maskAmount");
            int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "docUpdatedDate");
            int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnDate");
            int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "ctasMap");
            int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnActionLabel");
            int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "userInstrumentInfo");
            int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "searchableStrings");
            int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnTag");
            int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isHiddenTxn");
            int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "remarks");
            int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "errorCode");
            int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "repeatPaymentUrl");
            int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnType");
            int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isSelfTransfer");
            int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnMode");
            int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dedupeCategory");
            int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localTxnValidity");
            int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "transactionInstrument");
            int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "firstPartyInfo");
            int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "message");
            int iZDWsfFRp33 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
            int iZDWsfFRp34 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData");
            int iZDWsfFRp35 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "instrumentResId");
            int iZDWsfFRp36 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_1");
            int iZDWsfFRp37 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_2");
            int iZDWsfFRp38 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_1");
            int iZDWsfFRp39 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_2");
            int iZDWsfFRp40 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_1");
            int iZDWsfFRp41 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_2");
            int iZDWsfFRp42 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_1");
            int iZDWsfFRp43 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_2");
            int iZDWsfFRp44 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_1");
            int iZDWsfFRp45 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_2");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                Double dValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(iZDWsfFRp3));
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp4));
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5);
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                Integer numValueOf2 = lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp9));
                String strXtQACAHT7 = lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10);
                String strXtQACAHT8 = lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11);
                Integer numValueOf3 = lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp12));
                Integer numValueOf4 = lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp13));
                if (numValueOf4 == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf4.intValue() != 0);
                }
                Long lValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp14));
                int i10 = iZDWsfFRp15;
                long j10 = lNd998wIqeJCB.getLong(i10);
                int i11 = iZDWsfFRp16;
                String strXtQACAHT9 = lNd998wIqeJCB.isNull(i11) ? null : lNd998wIqeJCB.xtQACAHT(i11);
                int i12 = iZDWsfFRp;
                int i13 = iZDWsfFRp17;
                String strXtQACAHT10 = lNd998wIqeJCB.isNull(i13) ? null : lNd998wIqeJCB.xtQACAHT(i13);
                iZDWsfFRp17 = i13;
                int i14 = iZDWsfFRp18;
                String strXtQACAHT11 = lNd998wIqeJCB.isNull(i14) ? null : lNd998wIqeJCB.xtQACAHT(i14);
                iZDWsfFRp18 = i14;
                int i15 = iZDWsfFRp19;
                String strXtQACAHT12 = lNd998wIqeJCB.isNull(i15) ? null : lNd998wIqeJCB.xtQACAHT(i15);
                iZDWsfFRp19 = i15;
                int i16 = iZDWsfFRp20;
                String strXtQACAHT13 = lNd998wIqeJCB.isNull(i16) ? null : lNd998wIqeJCB.xtQACAHT(i16);
                iZDWsfFRp20 = i16;
                int i17 = iZDWsfFRp21;
                Integer numValueOf5 = lNd998wIqeJCB.isNull(i17) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i17));
                if (numValueOf5 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf5.intValue() != 0);
                }
                int i18 = iZDWsfFRp22;
                String strXtQACAHT14 = lNd998wIqeJCB.isNull(i18) ? null : lNd998wIqeJCB.xtQACAHT(i18);
                int i19 = iZDWsfFRp23;
                String strXtQACAHT15 = lNd998wIqeJCB.isNull(i19) ? null : lNd998wIqeJCB.xtQACAHT(i19);
                int i20 = iZDWsfFRp24;
                String strXtQACAHT16 = lNd998wIqeJCB.isNull(i20) ? null : lNd998wIqeJCB.xtQACAHT(i20);
                iZDWsfFRp24 = i20;
                int i21 = iZDWsfFRp25;
                Integer numValueOf6 = lNd998wIqeJCB.isNull(i21) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i21));
                int i22 = iZDWsfFRp26;
                Integer numValueOf7 = lNd998wIqeJCB.isNull(i22) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i22));
                if (numValueOf7 == null) {
                    boolValueOf3 = null;
                } else {
                    boolValueOf3 = Boolean.valueOf(numValueOf7.intValue() != 0);
                }
                int i23 = iZDWsfFRp27;
                int i24 = iZDWsfFRp5;
                int i25 = (int) lNd998wIqeJCB.getLong(i23);
                int i26 = iZDWsfFRp28;
                int i27 = (int) lNd998wIqeJCB.getLong(i26);
                int i28 = iZDWsfFRp29;
                Integer numValueOf8 = lNd998wIqeJCB.isNull(i28) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i28));
                int i29 = iZDWsfFRp30;
                String strXtQACAHT17 = lNd998wIqeJCB.isNull(i29) ? null : lNd998wIqeJCB.xtQACAHT(i29);
                int i30 = iZDWsfFRp31;
                String strXtQACAHT18 = lNd998wIqeJCB.isNull(i30) ? null : lNd998wIqeJCB.xtQACAHT(i30);
                int i31 = iZDWsfFRp32;
                String strXtQACAHT19 = lNd998wIqeJCB.isNull(i31) ? null : lNd998wIqeJCB.xtQACAHT(i31);
                iZDWsfFRp32 = i31;
                int i32 = iZDWsfFRp33;
                String strXtQACAHT20 = lNd998wIqeJCB.isNull(i32) ? null : lNd998wIqeJCB.xtQACAHT(i32);
                iZDWsfFRp33 = i32;
                int i33 = iZDWsfFRp34;
                String strXtQACAHT21 = lNd998wIqeJCB.isNull(i33) ? null : lNd998wIqeJCB.xtQACAHT(i33);
                iZDWsfFRp34 = i33;
                int i34 = iZDWsfFRp35;
                Integer numValueOf9 = lNd998wIqeJCB.isNull(i34) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i34));
                iZDWsfFRp36 = iZDWsfFRp36;
                String strXtQACAHT22 = lNd998wIqeJCB.isNull(iZDWsfFRp36) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp36);
                iZDWsfFRp37 = iZDWsfFRp37;
                String strXtQACAHT23 = lNd998wIqeJCB.isNull(iZDWsfFRp37) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp37);
                iZDWsfFRp35 = i34;
                int i35 = iZDWsfFRp38;
                Integer numValueOf10 = lNd998wIqeJCB.isNull(i35) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i35));
                if (numValueOf10 == null) {
                    boolValueOf4 = null;
                } else {
                    boolValueOf4 = Boolean.valueOf(numValueOf10.intValue() != 0);
                }
                int i36 = iZDWsfFRp39;
                Integer numValueOf11 = lNd998wIqeJCB.isNull(i36) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i36));
                if (numValueOf11 == null) {
                    boolValueOf5 = null;
                } else {
                    boolValueOf5 = Boolean.valueOf(numValueOf11.intValue() != 0);
                }
                iZDWsfFRp40 = iZDWsfFRp40;
                Integer numValueOf12 = lNd998wIqeJCB.isNull(iZDWsfFRp40) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp40));
                int i37 = iZDWsfFRp41;
                Integer numValueOf13 = lNd998wIqeJCB.isNull(i37) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i37));
                int i38 = iZDWsfFRp42;
                Long lValueOf2 = lNd998wIqeJCB.isNull(i38) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i38));
                int i39 = iZDWsfFRp43;
                Long lValueOf3 = lNd998wIqeJCB.isNull(i39) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i39));
                int i40 = iZDWsfFRp44;
                String strXtQACAHT24 = lNd998wIqeJCB.isNull(i40) ? null : lNd998wIqeJCB.xtQACAHT(i40);
                iZDWsfFRp44 = i40;
                int i41 = iZDWsfFRp45;
                iZDWsfFRp45 = i41;
                arrayList.add(new ROakya(strXtQACAHT, strXtQACAHT2, dValueOf, numValueOf, strXtQACAHT3, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, numValueOf2, strXtQACAHT7, strXtQACAHT8, numValueOf3, boolValueOf, lValueOf, j10, strXtQACAHT9, strXtQACAHT10, strXtQACAHT11, strXtQACAHT12, strXtQACAHT13, boolValueOf2, strXtQACAHT14, strXtQACAHT15, strXtQACAHT16, numValueOf6, boolValueOf3, i25, i27, numValueOf8, strXtQACAHT17, strXtQACAHT18, strXtQACAHT19, strXtQACAHT20, strXtQACAHT21, numValueOf9, strXtQACAHT22, strXtQACAHT23, boolValueOf4, boolValueOf5, numValueOf12, numValueOf13, lValueOf2, lValueOf3, strXtQACAHT24, lNd998wIqeJCB.isNull(i41) ? null : lNd998wIqeJCB.xtQACAHT(i41)));
                iZDWsfFRp42 = i38;
                iZDWsfFRp43 = i39;
                iZDWsfFRp = i12;
                iZDWsfFRp15 = i10;
                iZDWsfFRp21 = i17;
                iZDWsfFRp22 = i18;
                iZDWsfFRp23 = i19;
                iZDWsfFRp25 = i21;
                iZDWsfFRp30 = i29;
                iZDWsfFRp38 = i35;
                iZDWsfFRp2 = iZDWsfFRp2;
                iZDWsfFRp3 = iZDWsfFRp3;
                iZDWsfFRp16 = i11;
                iZDWsfFRp41 = i37;
                iZDWsfFRp4 = iZDWsfFRp4;
                iZDWsfFRp26 = i22;
                iZDWsfFRp28 = i26;
                iZDWsfFRp29 = i28;
                iZDWsfFRp31 = i30;
                iZDWsfFRp39 = i36;
                iZDWsfFRp5 = i24;
                iZDWsfFRp27 = i23;
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ ROakya yeAakhkZ(String str, subv8.AAnYcst aAnYcst) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT *  FROM UthListingEntity WHERE sourceTxnId=?");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnId");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sourceTxnId");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "amount");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnIndicator");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "identifier");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "countryCode");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mobileNumber");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "secondPartyInfo");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "statusKey");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "narration");
            int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TxnTagBottomSheetV3.STREAM_SOURCE);
            int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p524r4.HicDZW.KEY_TXN_CATEGORY);
            int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "maskAmount");
            int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "docUpdatedDate");
            int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnDate");
            int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "ctasMap");
            int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnActionLabel");
            int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "userInstrumentInfo");
            int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "searchableStrings");
            int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnTag");
            int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isHiddenTxn");
            int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "remarks");
            int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "errorCode");
            int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "repeatPaymentUrl");
            int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnType");
            int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isSelfTransfer");
            int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnMode");
            int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dedupeCategory");
            int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localTxnValidity");
            int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "transactionInstrument");
            int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "firstPartyInfo");
            int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "message");
            int iZDWsfFRp33 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
            int iZDWsfFRp34 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData");
            int iZDWsfFRp35 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "instrumentResId");
            int iZDWsfFRp36 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_1");
            int iZDWsfFRp37 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_2");
            int iZDWsfFRp38 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_1");
            int iZDWsfFRp39 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_2");
            int iZDWsfFRp40 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_1");
            int iZDWsfFRp41 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_2");
            int iZDWsfFRp42 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_1");
            int iZDWsfFRp43 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_2");
            int iZDWsfFRp44 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_1");
            int iZDWsfFRp45 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_2");
            ROakya rOakya = null;
            if (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                Double dValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(iZDWsfFRp3));
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp4));
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5);
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                Integer numValueOf2 = lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp9));
                String strXtQACAHT7 = lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10);
                String strXtQACAHT8 = lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11);
                Integer numValueOf3 = lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp12));
                Integer numValueOf4 = lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp13));
                if (numValueOf4 == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf4.intValue() != 0);
                }
                Long lValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp14));
                long j10 = lNd998wIqeJCB.getLong(iZDWsfFRp15);
                String strXtQACAHT9 = lNd998wIqeJCB.isNull(iZDWsfFRp16) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp16);
                String strXtQACAHT10 = lNd998wIqeJCB.isNull(iZDWsfFRp17) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp17);
                String strXtQACAHT11 = lNd998wIqeJCB.isNull(iZDWsfFRp18) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp18);
                String strXtQACAHT12 = lNd998wIqeJCB.isNull(iZDWsfFRp19) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp19);
                String strXtQACAHT13 = lNd998wIqeJCB.isNull(iZDWsfFRp20) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp20);
                Integer numValueOf5 = lNd998wIqeJCB.isNull(iZDWsfFRp21) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp21));
                if (numValueOf5 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf5.intValue() != 0);
                }
                String strXtQACAHT14 = lNd998wIqeJCB.isNull(iZDWsfFRp22) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp22);
                String strXtQACAHT15 = lNd998wIqeJCB.isNull(iZDWsfFRp23) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp23);
                String strXtQACAHT16 = lNd998wIqeJCB.isNull(iZDWsfFRp24) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp24);
                Integer numValueOf6 = lNd998wIqeJCB.isNull(iZDWsfFRp25) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp25));
                Integer numValueOf7 = lNd998wIqeJCB.isNull(iZDWsfFRp26) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp26));
                if (numValueOf7 == null) {
                    boolValueOf3 = null;
                } else {
                    boolValueOf3 = Boolean.valueOf(numValueOf7.intValue() != 0);
                }
                int i10 = (int) lNd998wIqeJCB.getLong(iZDWsfFRp27);
                int i11 = (int) lNd998wIqeJCB.getLong(iZDWsfFRp28);
                Integer numValueOf8 = lNd998wIqeJCB.isNull(iZDWsfFRp29) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp29));
                String strXtQACAHT17 = lNd998wIqeJCB.isNull(iZDWsfFRp30) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp30);
                String strXtQACAHT18 = lNd998wIqeJCB.isNull(iZDWsfFRp31) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp31);
                String strXtQACAHT19 = lNd998wIqeJCB.isNull(iZDWsfFRp32) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp32);
                String strXtQACAHT20 = lNd998wIqeJCB.isNull(iZDWsfFRp33) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp33);
                String strXtQACAHT21 = lNd998wIqeJCB.isNull(iZDWsfFRp34) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp34);
                Integer numValueOf9 = lNd998wIqeJCB.isNull(iZDWsfFRp35) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp35));
                String strXtQACAHT22 = lNd998wIqeJCB.isNull(iZDWsfFRp36) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp36);
                String strXtQACAHT23 = lNd998wIqeJCB.isNull(iZDWsfFRp37) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp37);
                Integer numValueOf10 = lNd998wIqeJCB.isNull(iZDWsfFRp38) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp38));
                if (numValueOf10 == null) {
                    boolValueOf4 = null;
                } else {
                    boolValueOf4 = Boolean.valueOf(numValueOf10.intValue() != 0);
                }
                Integer numValueOf11 = lNd998wIqeJCB.isNull(iZDWsfFRp39) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp39));
                if (numValueOf11 == null) {
                    boolValueOf5 = null;
                } else {
                    boolValueOf5 = Boolean.valueOf(numValueOf11.intValue() != 0);
                }
                rOakya = new ROakya(strXtQACAHT, strXtQACAHT2, dValueOf, numValueOf, strXtQACAHT3, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, numValueOf2, strXtQACAHT7, strXtQACAHT8, numValueOf3, boolValueOf, lValueOf, j10, strXtQACAHT9, strXtQACAHT10, strXtQACAHT11, strXtQACAHT12, strXtQACAHT13, boolValueOf2, strXtQACAHT14, strXtQACAHT15, strXtQACAHT16, numValueOf6, boolValueOf3, i10, i11, numValueOf8, strXtQACAHT17, strXtQACAHT18, strXtQACAHT19, strXtQACAHT20, strXtQACAHT21, numValueOf9, strXtQACAHT22, strXtQACAHT23, boolValueOf4, boolValueOf5, lNd998wIqeJCB.isNull(iZDWsfFRp40) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp40)), lNd998wIqeJCB.isNull(iZDWsfFRp41) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp41)), lNd998wIqeJCB.isNull(iZDWsfFRp42) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp42)), lNd998wIqeJCB.isNull(iZDWsfFRp43) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp43)), lNd998wIqeJCB.isNull(iZDWsfFRp44) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp44), lNd998wIqeJCB.isNull(iZDWsfFRp45) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp45));
            }
            lNd998wIqeJCB.close();
            return rOakya;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public static /* synthetic */ List zgyCN88q(int i10, Integer num, Integer num2, int i11, subv8.AAnYcst aAnYcst) throws Throwable {
        subv8.LNd998w lNd998w;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("\n        SELECT * FROM UthListingEntity where sourceTxnId IN (SELECT sourceTxnId FROM UthInstrumentEntity WHERE\n        instrumentType = ? AND subInstrumentType IS ?) AND txnIndicator = ?\n        ORDER BY txnDate DESC LIMIT ?\n        ");
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            if (num == null) {
                lNd998wIqeJCB.eImdmIyv(2);
            } else {
                lNd998wIqeJCB.sMxPLer(2, num.intValue());
            }
            if (num2 == null) {
                lNd998wIqeJCB.eImdmIyv(3);
            } else {
                lNd998wIqeJCB.sMxPLer(3, num2.intValue());
            }
            lNd998wIqeJCB.sMxPLer(4, i11);
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnId");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sourceTxnId");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "amount");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnIndicator");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "identifier");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "countryCode");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mobileNumber");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "secondPartyInfo");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "statusKey");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "narration");
            int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TxnTagBottomSheetV3.STREAM_SOURCE);
            int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p524r4.HicDZW.KEY_TXN_CATEGORY);
            int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "maskAmount");
            int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "docUpdatedDate");
            int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnDate");
            int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "ctasMap");
            int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnActionLabel");
            int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "userInstrumentInfo");
            int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "searchableStrings");
            int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnTag");
            int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isHiddenTxn");
            int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "remarks");
            int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "errorCode");
            int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "repeatPaymentUrl");
            int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnType");
            int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isSelfTransfer");
            int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnMode");
            int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dedupeCategory");
            int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localTxnValidity");
            int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "transactionInstrument");
            int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "firstPartyInfo");
            int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "message");
            int iZDWsfFRp33 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
            int iZDWsfFRp34 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData");
            int iZDWsfFRp35 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "instrumentResId");
            int iZDWsfFRp36 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_1");
            int iZDWsfFRp37 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_2");
            int iZDWsfFRp38 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_1");
            int iZDWsfFRp39 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_2");
            int iZDWsfFRp40 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_1");
            int iZDWsfFRp41 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_2");
            int iZDWsfFRp42 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_1");
            int iZDWsfFRp43 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_2");
            int iZDWsfFRp44 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_1");
            int iZDWsfFRp45 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_2");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                Double dValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(iZDWsfFRp3));
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp4));
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5);
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                Integer numValueOf2 = lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp9));
                String strXtQACAHT7 = lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10);
                String strXtQACAHT8 = lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11);
                Integer numValueOf3 = lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp12));
                Integer numValueOf4 = lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp13));
                if (numValueOf4 == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf4.intValue() != 0);
                }
                Long lValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp14));
                int i12 = iZDWsfFRp15;
                long j10 = lNd998wIqeJCB.getLong(i12);
                int i13 = iZDWsfFRp16;
                String strXtQACAHT9 = lNd998wIqeJCB.isNull(i13) ? null : lNd998wIqeJCB.xtQACAHT(i13);
                int i14 = iZDWsfFRp17;
                String strXtQACAHT10 = lNd998wIqeJCB.isNull(i14) ? null : lNd998wIqeJCB.xtQACAHT(i14);
                iZDWsfFRp17 = i14;
                int i15 = iZDWsfFRp18;
                String strXtQACAHT11 = lNd998wIqeJCB.isNull(i15) ? null : lNd998wIqeJCB.xtQACAHT(i15);
                iZDWsfFRp18 = i15;
                int i16 = iZDWsfFRp19;
                String strXtQACAHT12 = lNd998wIqeJCB.isNull(i16) ? null : lNd998wIqeJCB.xtQACAHT(i16);
                iZDWsfFRp19 = i16;
                int i17 = iZDWsfFRp20;
                String strXtQACAHT13 = lNd998wIqeJCB.isNull(i17) ? null : lNd998wIqeJCB.xtQACAHT(i17);
                iZDWsfFRp20 = i17;
                int i18 = iZDWsfFRp21;
                Integer numValueOf5 = lNd998wIqeJCB.isNull(i18) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i18));
                if (numValueOf5 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf5.intValue() != 0);
                }
                int i19 = iZDWsfFRp22;
                String strXtQACAHT14 = lNd998wIqeJCB.isNull(i19) ? null : lNd998wIqeJCB.xtQACAHT(i19);
                int i20 = iZDWsfFRp23;
                String strXtQACAHT15 = lNd998wIqeJCB.isNull(i20) ? null : lNd998wIqeJCB.xtQACAHT(i20);
                int i21 = iZDWsfFRp24;
                String strXtQACAHT16 = lNd998wIqeJCB.isNull(i21) ? null : lNd998wIqeJCB.xtQACAHT(i21);
                iZDWsfFRp24 = i21;
                int i22 = iZDWsfFRp25;
                Integer numValueOf6 = lNd998wIqeJCB.isNull(i22) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i22));
                int i23 = iZDWsfFRp26;
                Integer numValueOf7 = lNd998wIqeJCB.isNull(i23) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i23));
                if (numValueOf7 == null) {
                    boolValueOf3 = null;
                } else {
                    boolValueOf3 = Boolean.valueOf(numValueOf7.intValue() != 0);
                }
                int i24 = iZDWsfFRp27;
                int i25 = (int) lNd998wIqeJCB.getLong(i24);
                int i26 = iZDWsfFRp28;
                int i27 = (int) lNd998wIqeJCB.getLong(i26);
                int i28 = iZDWsfFRp29;
                Integer numValueOf8 = lNd998wIqeJCB.isNull(i28) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i28));
                int i29 = iZDWsfFRp30;
                String strXtQACAHT17 = lNd998wIqeJCB.isNull(i29) ? null : lNd998wIqeJCB.xtQACAHT(i29);
                iZDWsfFRp31 = iZDWsfFRp31;
                String strXtQACAHT18 = lNd998wIqeJCB.isNull(iZDWsfFRp31) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp31);
                iZDWsfFRp30 = i29;
                int i30 = iZDWsfFRp32;
                String strXtQACAHT19 = lNd998wIqeJCB.isNull(i30) ? null : lNd998wIqeJCB.xtQACAHT(i30);
                iZDWsfFRp32 = i30;
                int i31 = iZDWsfFRp33;
                String strXtQACAHT20 = lNd998wIqeJCB.isNull(i31) ? null : lNd998wIqeJCB.xtQACAHT(i31);
                iZDWsfFRp33 = i31;
                int i32 = iZDWsfFRp34;
                String strXtQACAHT21 = lNd998wIqeJCB.isNull(i32) ? null : lNd998wIqeJCB.xtQACAHT(i32);
                iZDWsfFRp34 = i32;
                int i33 = iZDWsfFRp35;
                Integer numValueOf9 = lNd998wIqeJCB.isNull(i33) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i33));
                iZDWsfFRp36 = iZDWsfFRp36;
                String strXtQACAHT22 = lNd998wIqeJCB.isNull(iZDWsfFRp36) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp36);
                iZDWsfFRp37 = iZDWsfFRp37;
                String strXtQACAHT23 = lNd998wIqeJCB.isNull(iZDWsfFRp37) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp37);
                iZDWsfFRp35 = i33;
                int i34 = iZDWsfFRp38;
                Integer numValueOf10 = lNd998wIqeJCB.isNull(i34) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i34));
                if (numValueOf10 == null) {
                    boolValueOf4 = null;
                } else {
                    boolValueOf4 = Boolean.valueOf(numValueOf10.intValue() != 0);
                }
                iZDWsfFRp39 = iZDWsfFRp39;
                Integer numValueOf11 = lNd998wIqeJCB.isNull(iZDWsfFRp39) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp39));
                if (numValueOf11 == null) {
                    boolValueOf5 = null;
                } else {
                    boolValueOf5 = Boolean.valueOf(numValueOf11.intValue() != 0);
                }
                iZDWsfFRp40 = iZDWsfFRp40;
                Integer numValueOf12 = lNd998wIqeJCB.isNull(iZDWsfFRp40) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp40));
                int i35 = iZDWsfFRp41;
                Integer numValueOf13 = lNd998wIqeJCB.isNull(i35) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i35));
                int i36 = iZDWsfFRp42;
                Long lValueOf2 = lNd998wIqeJCB.isNull(i36) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i36));
                int i37 = iZDWsfFRp43;
                Long lValueOf3 = lNd998wIqeJCB.isNull(i37) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i37));
                iZDWsfFRp41 = i35;
                int i38 = iZDWsfFRp44;
                String strXtQACAHT24 = lNd998wIqeJCB.isNull(i38) ? null : lNd998wIqeJCB.xtQACAHT(i38);
                iZDWsfFRp44 = i38;
                int i39 = iZDWsfFRp45;
                lNd998w = lNd998wIqeJCB;
                try {
                    arrayList.add(new ROakya(strXtQACAHT, strXtQACAHT2, dValueOf, numValueOf, strXtQACAHT3, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, numValueOf2, strXtQACAHT7, strXtQACAHT8, numValueOf3, boolValueOf, lValueOf, j10, strXtQACAHT9, strXtQACAHT10, strXtQACAHT11, strXtQACAHT12, strXtQACAHT13, boolValueOf2, strXtQACAHT14, strXtQACAHT15, strXtQACAHT16, numValueOf6, boolValueOf3, i25, i27, numValueOf8, strXtQACAHT17, strXtQACAHT18, strXtQACAHT19, strXtQACAHT20, strXtQACAHT21, numValueOf9, strXtQACAHT22, strXtQACAHT23, boolValueOf4, boolValueOf5, numValueOf12, numValueOf13, lValueOf2, lValueOf3, strXtQACAHT24, lNd998wIqeJCB.isNull(i39) ? null : lNd998wIqeJCB.xtQACAHT(i39)));
                    iZDWsfFRp38 = i34;
                    iZDWsfFRp4 = iZDWsfFRp4;
                    iZDWsfFRp26 = i23;
                    iZDWsfFRp27 = i24;
                    iZDWsfFRp28 = i26;
                    iZDWsfFRp29 = i28;
                    iZDWsfFRp15 = i12;
                    iZDWsfFRp45 = i39;
                    iZDWsfFRp43 = i37;
                    iZDWsfFRp3 = iZDWsfFRp3;
                    iZDWsfFRp21 = i18;
                    iZDWsfFRp22 = i19;
                    iZDWsfFRp23 = i20;
                    lNd998wIqeJCB = lNd998w;
                    iZDWsfFRp = iZDWsfFRp;
                    iZDWsfFRp16 = i13;
                    iZDWsfFRp25 = i22;
                    iZDWsfFRp42 = i36;
                    iZDWsfFRp2 = iZDWsfFRp2;
                } catch (Throwable th2) {
                    th = th2;
                    lNd998w.close();
                    throw th;
                }
            }
            lNd998wIqeJCB.close();
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
            lNd998w = lNd998wIqeJCB;
        }
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object aNB31q(Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.Db8eU7XV
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.fDw2PHn((subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object aXYSYCVY(final long j10, final long j11, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.VVpVRy
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.asrpyB(j10, j11, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object akPTh9t(final int i10, final int i11, final Integer num, final String str, final Integer num2, final String str2, final List list, Continuation continuation) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SELECT * FROM UthListingEntity WHERE sourceTxnId IN (SELECT sourceTxnId FROM UthInstrumentEntity WHERE instrumentType = ");
        sb2.append("?");
        sb2.append(" AND subInstrumentType IS ");
        sb2.append("?");
        sb2.append(" AND identifier = ");
        sb2.append("?");
        sb2.append(" AND accountType IS ");
        sb2.append("?");
        sb2.append(") AND txnIndicator = ");
        sb2.append("?");
        sb2.append(" AND txnType IN (");
        final int size = list.size();
        androidx.room.util.Gyx10a.eszJ2B0a(sb2, size);
        sb2.append(") ORDER BY txnDate DESC LIMIT ");
        sb2.append("?");
        final String string = sb2.toString();
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.UjGBKKw
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.tF6en9aP(string, i11, num, str, str2, num2, list, size, i10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object baBvqf(final long j10, final long j11, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.IMpOqqn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.k3b39g5(j10, j11, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object bsO5Vo(final List list, final int i10, final List list2, final int i11, final List list3, final int i12, final List list4, final int i13, final List list5, final int i14, final List list6, final int i15, final Long l10, final Long l11, final String str, final String str2, final int i16, final int i17, final String str3, final long j10, final int i18, Continuation continuation) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\n");
        sb2.append("        SELECT u.*");
        sb2.append("\n");
        sb2.append("        FROM UthListingEntity u");
        sb2.append("\n");
        sb2.append("        JOIN (");
        sb2.append("\n");
        sb2.append("            SELECT DISTINCT sourceTxnId");
        sb2.append("\n");
        sb2.append("            FROM UthInstrumentEntity");
        sb2.append("\n");
        sb2.append("            WHERE (");
        sb2.append("\n");
        sb2.append("                (instrumentType IN (");
        final int size = list.size();
        androidx.room.util.Gyx10a.eszJ2B0a(sb2, size);
        sb2.append("))");
        sb2.append("\n");
        sb2.append("                OR (subInstrumentType IN (");
        final int size2 = list2.size();
        androidx.room.util.Gyx10a.eszJ2B0a(sb2, size2);
        sb2.append("))");
        sb2.append("\n");
        sb2.append("                OR (identifier IN (");
        final int size3 = list4.size();
        androidx.room.util.Gyx10a.eszJ2B0a(sb2, size3);
        sb2.append("))");
        sb2.append("\n");
        sb2.append("                OR (SUBSTR(identifier, 3) IN (");
        final int size4 = list3.size();
        androidx.room.util.Gyx10a.eszJ2B0a(sb2, size4);
        sb2.append("))");
        sb2.append("\n");
        sb2.append("                OR ((");
        sb2.append("?");
        sb2.append("=0) AND (");
        sb2.append("?");
        sb2.append("=0) AND (");
        sb2.append("?");
        sb2.append("=0) AND (");
        sb2.append("?");
        sb2.append("=0))");
        sb2.append("\n");
        sb2.append("            )");
        sb2.append("\n");
        sb2.append("        ) i");
        sb2.append("\n");
        sb2.append("        ON u.sourceTxnId = i.sourceTxnId");
        sb2.append("\n");
        sb2.append("        WHERE (");
        sb2.append("\n");
        sb2.append("            ((u.txnCategory IS NOT NULL AND LOWER(u.txnCategory) IN (");
        final int size5 = list5.size();
        androidx.room.util.Gyx10a.eszJ2B0a(sb2, size5);
        sb2.append(")) OR (");
        sb2.append("?");
        sb2.append("=0))");
        sb2.append("\n");
        sb2.append("        )");
        sb2.append("\n");
        sb2.append("        AND ((u.statusKey IN (");
        final int size6 = list6.size();
        androidx.room.util.Gyx10a.eszJ2B0a(sb2, size6);
        sb2.append(")) OR (");
        sb2.append("?");
        sb2.append("=0))");
        sb2.append("\n");
        sb2.append("        AND (");
        sb2.append("\n");
        sb2.append("            u.amount BETWEEN COALESCE(CAST(");
        sb2.append("?");
        sb2.append(" as DOUBLE), CAST(u.amount as DOUBLE))");
        sb2.append("\n");
        sb2.append("            AND COALESCE(CAST(");
        sb2.append("?");
        sb2.append(" as DOUBLE), u.amount)");
        sb2.append("\n");
        sb2.append("        )");
        sb2.append("\n");
        sb2.append("        AND (u.txnDate BETWEEN COALESCE(");
        sb2.append("?");
        sb2.append(", u.txnDate) AND COALESCE(");
        sb2.append("?");
        sb2.append(", u.txnDate))");
        sb2.append("\n");
        sb2.append("        AND (");
        sb2.append("?");
        sb2.append(" IS NULL OR ','||u.searchableStrings||',' LIKE ");
        sb2.append("?");
        sb2.append(")");
        sb2.append("\n");
        sb2.append("        AND (u.txnDate >= ");
        sb2.append("?");
        sb2.append(")");
        sb2.append("\n");
        sb2.append("        AND (u.isHiddenTxn != ");
        sb2.append("?");
        sb2.append(")");
        sb2.append("\n");
        sb2.append("        ORDER BY u.txnDate DESC");
        sb2.append("\n");
        sb2.append("        LIMIT ");
        sb2.append("?");
        sb2.append(" OFFSET ");
        sb2.append("?");
        sb2.append("\n");
        sb2.append("        ");
        final String string = sb2.toString();
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.SFMiYa
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.wzitIAJ8(string, list, size, list2, size2, list4, size3, list3, size4, i10, i11, i13, i12, list5, size5, i14, list6, size6, i15, str, str2, l10, l11, str3, j10, i18, i16, i17, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object bzHsCEa(final int i10, final int i11, final long j10, final Integer num, final Integer num2, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.AliKj1I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.pv6OM(i11, num, j10, num2, i10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object c1pvtY(final int i10, final long j10, final Integer num, final List list, Continuation continuation) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SELECT * FROM UthListingEntity WHERE txnDate >= ");
        sb2.append("?");
        sb2.append(" AND txnIndicator = ");
        sb2.append("?");
        sb2.append(" AND txnType IN (");
        final int size = list.size();
        androidx.room.util.Gyx10a.eszJ2B0a(sb2, size);
        sb2.append(") ORDER BY txnDate DESC LIMIT ");
        sb2.append("?");
        final String string = sb2.toString();
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.EY5bX
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.ixFdeR(string, j10, num, list, size, i10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object ceTXybVl(final int i10, final int i11, final Integer num, final String str, final long j10, final Integer num2, final String str2, final List list, Continuation continuation) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SELECT * FROM UthListingEntity WHERE sourceTxnId IN (SELECT sourceTxnId FROM UthInstrumentEntity WHERE instrumentType = ");
        sb2.append("?");
        sb2.append(" AND subInstrumentType IS ");
        sb2.append("?");
        sb2.append(" AND identifier = ");
        sb2.append("?");
        sb2.append(" AND accountType IS ");
        sb2.append("?");
        sb2.append(") AND txnDate >= ");
        sb2.append("?");
        sb2.append(" AND txnIndicator = ");
        sb2.append("?");
        sb2.append(" AND txnType IN (");
        final int size = list.size();
        androidx.room.util.Gyx10a.eszJ2B0a(sb2, size);
        sb2.append(") ORDER BY txnDate DESC LIMIT ");
        sb2.append("?");
        final String string = sb2.toString();
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.QLaNltKD
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.o2Yc6s8(string, i11, num, str, str2, j10, num2, list, size, i10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object d3penA(final int i10, final Integer num, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.GMtmhHQ
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.pwNLHN6(num, i10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    public final /* synthetic */ Integer dSqtT(ROakya rOakya, subv8.AAnYcst aAnYcst) {
        return Integer.valueOf(this.zDWsfFRp.handle(aAnYcst, rOakya));
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object dUI84(final long j10, final long j11, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.Kuh1mAB7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.pGHyP(j10, j11, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object dhljW(final int i10, final long j10, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.ZKBAd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.r1Qlf(j10, i10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object eImdmIyv(final String str, final boolean z10, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.AXWzg4r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.oZuW0(z10, str, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object eLbhX59K(Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.W7Cnq5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.bJd1xA((subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    public final /* synthetic */ List eS7gMnr(List list, subv8.AAnYcst aAnYcst) {
        return this.eLbhX59K.insertAndReturnIdsList(aAnYcst, list);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object eTQUrp(final long j10, final long j11, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.JmXmcSi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.pjLCAo(j10, j11, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object egsKh(final String str, final boolean z10, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.NUIvmoc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.hFmLjv(z10, str, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object eszJ2B0a(Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.Jg4Z0Io9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.supclA((subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object f4bPf(final int i10, final int i11, final long j10, final Integer num, final List list, Continuation continuation) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SELECT * FROM UthListingEntity WHERE sourceTxnId IN (SELECT sourceTxnId FROM UthInstrumentEntity WHERE instrumentType = ");
        sb2.append("?");
        sb2.append(" AND subInstrumentType IS ");
        sb2.append("?");
        sb2.append(") AND txnDate >= ");
        sb2.append("?");
        sb2.append(" AND txnType IN (");
        final int size = list.size();
        androidx.room.util.Gyx10a.eszJ2B0a(sb2, size);
        sb2.append(") ORDER BY txnDate DESC LIMIT ");
        sb2.append("?");
        final String string = sb2.toString();
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.YcaGN
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.bYzRfh(string, i11, num, j10, list, size, i10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object fIz14cTt(Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.UvR31Td
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.ax4dV((subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object fk0tr(Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.yRR2N((subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object gA0EO(final List list, Continuation continuation) {
        list.getClass();
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.O5Z56VT6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.pCNha(list, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object gOqrBax(final int i10, final int i11, final Integer num, final String str, final long j10, final Integer num2, final String str2, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.B7egvu
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.jwHWK(i11, num, str, str2, j10, num2, i10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object gbFHS2(final int i10, final int i11, final long j10, final Integer num, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.QChIE25g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.e13FQ6(i11, num, j10, i10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object hOK23P5(final int i10, final int i11, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.U080F
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.oG3PNj(i10, i11, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object htsFy(final int i10, final List list, Continuation continuation) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SELECT * FROM UthListingEntity WHERE txnType IN (");
        final int size = list.size();
        androidx.room.util.Gyx10a.eszJ2B0a(sb2, size);
        sb2.append(") ORDER BY txnDate DESC LIMIT ");
        sb2.append("?");
        final String string = sb2.toString();
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.AL02fFI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.jQ1un5PA(string, list, size, i10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object ivfTYNl(Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.VI3TfJlk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.u4hrVG5i((subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object jAM6dcNA(final int i10, final long j10, final Integer num, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.ZTkvew3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.xtDvlagA(j10, num, i10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object jNLC3lHE(Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.kuaYnerb((subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object jdF33N(final int i10, final int i11, final long j10, final Integer num, final Integer num2, final List list, Continuation continuation) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SELECT * FROM UthListingEntity WHERE sourceTxnId IN (SELECT sourceTxnId FROM UthInstrumentEntity WHERE instrumentType = ");
        sb2.append("?");
        sb2.append(" AND subInstrumentType IS ");
        sb2.append("?");
        sb2.append(") AND txnDate >= ");
        sb2.append("?");
        sb2.append(" AND txnIndicator = ");
        sb2.append("?");
        sb2.append(" AND txnType IN (");
        final int size = list.size();
        androidx.room.util.Gyx10a.eszJ2B0a(sb2, size);
        sb2.append(") ORDER BY txnDate DESC LIMIT ");
        sb2.append("?");
        final String string = sb2.toString();
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.VX4rr
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.qCP0O(string, i11, num, j10, num2, list, size, i10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object kOOHmYh(final String str, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.g6RGH0(str, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object m7KrVcu(final int i10, final int i11, final Integer num, final Integer num2, final List list, Continuation continuation) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SELECT * FROM UthListingEntity WHERE sourceTxnId IN (SELECT sourceTxnId FROM UthInstrumentEntity WHERE instrumentType = ");
        sb2.append("?");
        sb2.append(" AND subInstrumentType IS ");
        sb2.append("?");
        sb2.append(") AND txnIndicator = ");
        sb2.append("?");
        sb2.append(" AND txnType IN (");
        final int size = list.size();
        androidx.room.util.Gyx10a.eszJ2B0a(sb2, size);
        sb2.append(") ORDER BY txnDate DESC LIMIT ");
        sb2.append("?");
        final String string = sb2.toString();
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.ZnYtB8l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.ajI4U(string, i11, num, num2, list, size, i10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object mK94T(final int i10, final int i11, final Integer num, final String str, final String str2, final List list, Continuation continuation) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SELECT * FROM UthListingEntity WHERE sourceTxnId IN (SELECT sourceTxnId FROM UthInstrumentEntity WHERE instrumentType = ");
        sb2.append("?");
        sb2.append(" AND subInstrumentType IS ");
        sb2.append("?");
        sb2.append(" AND identifier = ");
        sb2.append("?");
        sb2.append(" AND accountType IS ");
        sb2.append("?");
        sb2.append(") AND txnType IN (");
        final int size = list.size();
        androidx.room.util.Gyx10a.eszJ2B0a(sb2, size);
        sb2.append(") ORDER BY txnDate DESC LIMIT ");
        sb2.append("?");
        final String string = sb2.toString();
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.O0DWnU
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.nCkWf(string, i11, num, str, str2, list, size, i10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object mTWLV(final String str, final String str2, final String str3, final String str4, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.Q5YIo
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.iqeJCB(str2, str3, str4, str, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object myMyVU(final long j10, final int i10, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.LksRT6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.pe41HzYS(j10, i10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object n84TFkA9(Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.I1KGSb0S
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.cn2fu((subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object nyeBEo(final String str, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.yeAakhkZ(str, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object oFBLnx7(final int i10, final int i11, final Integer num, final String str, final Integer num2, final String str2, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.RNKsLmd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.rCZ0V(i11, num, str, str2, num2, i10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object oZ7qYn(Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.CuakH3s9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.sgCXktTD((subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object oqgjooY(final int i10, final Integer num, final List list, Continuation continuation) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\n");
        sb2.append("        SELECT * FROM UthListingEntity WHERE txnIndicator = ");
        sb2.append("?");
        sb2.append(" AND txnType IN (");
        final int size = list.size();
        androidx.room.util.Gyx10a.eszJ2B0a(sb2, size);
        sb2.append(") ORDER BY txnDate");
        sb2.append("\n");
        sb2.append("        DESC LIMIT ");
        sb2.append("?");
        sb2.append("\n");
        sb2.append("        ");
        final String string = sb2.toString();
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.PGzD6265
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.h50zL1N(string, num, list, size, i10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object osx7Pl0E(Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.KpPYc30
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.k1RnCK1W((subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object oyaOvpOs(final List list, final int i10, final List list2, final int i11, Continuation continuation) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\n");
        sb2.append("        SELECT u.*");
        sb2.append("\n");
        sb2.append("        FROM UthListingEntity u");
        sb2.append("\n");
        sb2.append("        JOIN (");
        sb2.append("\n");
        sb2.append("            SELECT DISTINCT sourceTxnId");
        sb2.append("\n");
        sb2.append("            FROM UthInstrumentEntity");
        sb2.append("\n");
        sb2.append("            WHERE (");
        sb2.append("\n");
        sb2.append("                (identifier IN (");
        final int size = list2.size();
        androidx.room.util.Gyx10a.eszJ2B0a(sb2, size);
        sb2.append("))");
        sb2.append("\n");
        sb2.append("                OR (SUBSTR(identifier, 3) IN (");
        final int size2 = list.size();
        androidx.room.util.Gyx10a.eszJ2B0a(sb2, size2);
        sb2.append("))");
        sb2.append("\n");
        sb2.append("                OR ((");
        sb2.append("?");
        sb2.append("=0) AND (");
        sb2.append("?");
        sb2.append("=0))");
        sb2.append("\n");
        sb2.append("            )");
        sb2.append("\n");
        sb2.append("        ) i");
        sb2.append("\n");
        sb2.append("        ON u.sourceTxnId = i.sourceTxnId");
        sb2.append("\n");
        sb2.append("        WHERE verticalId != 'TPAP_PASSBOOK'");
        sb2.append("\n");
        sb2.append("        ");
        final String string = sb2.toString();
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.ECK8f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.cSo0B(string, list2, size, list, size2, i11, i10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    public final /* synthetic */ List pCNha(List list, subv8.AAnYcst aAnYcst) {
        return this.aXYSYCVY.insertAndReturnIdsList(aAnYcst, list);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object pXVfQS(final int i10, final int i11, final Integer num, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.Qq2TyU2J
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.r5PETn(i11, num, i10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object q1ORKN(final List list, Continuation continuation) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("DELETE FROM UthListingEntity WHERE sourceTxnId IN (");
        androidx.room.util.Gyx10a.eszJ2B0a(sb2, list.size());
        sb2.append(")");
        final String string = sb2.toString();
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.RkdvoZ
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.rxiMtKDl(string, list, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object qLLw0g(final int i10, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.TPlO3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.e0iijGfH(i10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object rJCQt16(final ROakya rOakya, Continuation continuation) {
        rOakya.getClass();
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.D4KLUvX
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.dSqtT(rOakya, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object rjljd6i(Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.FtRxP0tp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.elpzZmY((subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object rrOpSI(final ROakya rOakya, Continuation continuation) {
        rOakya.getClass();
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.H8UuVVi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.tLvuDX9(rOakya, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object rtsRj(final int i10, final int i11, final Integer num, final Integer num2, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.ItX6BnZf
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.zgyCN88q(i11, num, num2, i10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object sMxPLer(final int i10, final int i11, final Integer num, final String str, final long j10, final String str2, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.FsJiNjAN
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.rE2D9ww(i11, num, str, str2, j10, i10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object sVizei(final int i10, final int i11, final Integer num, final String str, final String str2, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.CWlPQz9u
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.k85yoboL(i11, num, str, str2, i10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object sgXstV(final long j10, final long j11, final List list, final int i10, final List list2, final int i11, final List list3, final int i12, final List list4, final int i13, Continuation continuation) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\n");
        sb2.append("        SELECT");
        sb2.append("\n");
        sb2.append("          u.txnTag AS tag,");
        sb2.append("\n");
        sb2.append("          SUM(CASE WHEN u.txnIndicator = 2 AND (u.isSelfTransfer IS NULL OR u.isSelfTransfer != 1) THEN u.amount ELSE 0 END) AS spentAmt,");
        sb2.append("\n");
        sb2.append("          SUM(CASE WHEN u.txnIndicator IN (0, 1) OR u.isSelfTransfer = 1 THEN u.amount ELSE 0 END) AS receivedAmt,");
        sb2.append("\n");
        sb2.append("          COUNT(CASE WHEN u.txnIndicator = 2 AND (u.isSelfTransfer IS NULL OR u.isSelfTransfer != 1) THEN 1 END) AS spentTxnCount,");
        sb2.append("\n");
        sb2.append("          COUNT(CASE WHEN u.txnIndicator IN (0, 1) OR u.isSelfTransfer = 1 THEN 1 END) AS receivedTxnCount");
        sb2.append("\n");
        sb2.append("        FROM UthListingEntity u");
        sb2.append("\n");
        sb2.append("        WHERE u.txnDate BETWEEN ");
        sb2.append("?");
        sb2.append(" AND ");
        sb2.append("?");
        sb2.append("\n");
        sb2.append("          AND u.statusKey = 2");
        sb2.append("\n");
        sb2.append("          AND u.isHiddenTxn != 1");
        sb2.append("\n");
        sb2.append("          AND u.txnTag IS NOT NULL AND TRIM(u.txnTag) != ''");
        sb2.append("\n");
        sb2.append("          AND u.sourceTxnId IN (");
        sb2.append("\n");
        sb2.append("            SELECT DISTINCT sourceTxnId FROM UthInstrumentEntity WHERE (");
        sb2.append("\n");
        sb2.append("                (instrumentType IN (");
        final int size = list.size();
        androidx.room.util.Gyx10a.eszJ2B0a(sb2, size);
        sb2.append("))");
        sb2.append("\n");
        sb2.append("                OR (subInstrumentType IN (");
        final int size2 = list2.size();
        androidx.room.util.Gyx10a.eszJ2B0a(sb2, size2);
        sb2.append("))");
        sb2.append("\n");
        sb2.append("                OR (identifier IN (");
        final int size3 = list4.size();
        androidx.room.util.Gyx10a.eszJ2B0a(sb2, size3);
        sb2.append("))");
        sb2.append("\n");
        sb2.append("                OR (SUBSTR(identifier, 3) IN (");
        final int size4 = list3.size();
        androidx.room.util.Gyx10a.eszJ2B0a(sb2, size4);
        sb2.append("))");
        sb2.append("\n");
        sb2.append("                OR ((");
        sb2.append("?");
        sb2.append("=0) AND (");
        sb2.append("?");
        sb2.append("=0) AND (");
        sb2.append("?");
        sb2.append("=0) AND (");
        sb2.append("?");
        sb2.append("=0))");
        sb2.append("\n");
        sb2.append("            )");
        sb2.append("\n");
        sb2.append("          )");
        sb2.append("\n");
        sb2.append("        GROUP BY u.txnTag");
        sb2.append("\n");
        sb2.append("        ");
        final String string = sb2.toString();
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.Gyx10a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.aB0u11(string, j10, j11, list, size, list2, size2, list4, size3, list3, size4, i10, i11, i13, i12, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    public final /* synthetic */ Long tLvuDX9(ROakya rOakya, subv8.AAnYcst aAnYcst) {
        return Long.valueOf(this.eLbhX59K.insertAndReturnId(aAnYcst, rOakya));
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object uTIfLNK0(final List list, final int i10, final List list2, final int i11, final List list3, final int i12, final List list4, final int i13, final long j10, final String str, Continuation continuation) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\n");
        sb2.append("        SELECT COUNT(*)");
        sb2.append("\n");
        sb2.append("        FROM UthListingEntity u");
        sb2.append("\n");
        sb2.append("        JOIN (");
        sb2.append("\n");
        sb2.append("            SELECT DISTINCT sourceTxnId");
        sb2.append("\n");
        sb2.append("            FROM UthInstrumentEntity");
        sb2.append("\n");
        sb2.append("            WHERE (");
        sb2.append("\n");
        sb2.append("                (instrumentType IN (");
        final int size = list.size();
        androidx.room.util.Gyx10a.eszJ2B0a(sb2, size);
        sb2.append("))");
        sb2.append("\n");
        sb2.append("                OR (subInstrumentType IN (");
        final int size2 = list2.size();
        androidx.room.util.Gyx10a.eszJ2B0a(sb2, size2);
        sb2.append("))");
        sb2.append("\n");
        sb2.append("                OR (identifier IN (");
        final int size3 = list4.size();
        androidx.room.util.Gyx10a.eszJ2B0a(sb2, size3);
        sb2.append("))");
        sb2.append("\n");
        sb2.append("                OR (SUBSTR(identifier, 3) IN (");
        final int size4 = list3.size();
        androidx.room.util.Gyx10a.eszJ2B0a(sb2, size4);
        sb2.append("))");
        sb2.append("\n");
        sb2.append("                OR ((");
        sb2.append("?");
        sb2.append("=0) AND (");
        sb2.append("?");
        sb2.append("=0) AND (");
        sb2.append("?");
        sb2.append("=0) AND (");
        sb2.append("?");
        sb2.append("=0))");
        sb2.append("\n");
        sb2.append("            )");
        sb2.append("\n");
        sb2.append("        ) i");
        sb2.append("\n");
        sb2.append("        ON u.sourceTxnId = i.sourceTxnId");
        sb2.append("\n");
        sb2.append("        WHERE u.txnDate >= ");
        sb2.append("?");
        sb2.append("\n");
        sb2.append("        AND u.isHiddenTxn != 1");
        sb2.append("\n");
        sb2.append("        AND (");
        sb2.append("?");
        sb2.append(" IS NULL OR u.verticalId=");
        sb2.append("?");
        sb2.append(")");
        sb2.append("\n");
        sb2.append("        ");
        final String string = sb2.toString();
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.iQPti(string, list, size, list2, size2, list4, size3, list3, size4, i10, i11, i13, i12, j10, str, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object uYRSwDm(final int i10, final int i11, final Integer num, final List list, Continuation continuation) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SELECT * FROM UthListingEntity WHERE sourceTxnId IN (SELECT sourceTxnId FROM UthInstrumentEntity WHERE instrumentType = ");
        sb2.append("?");
        sb2.append(" AND subInstrumentType IS ");
        sb2.append("?");
        sb2.append(") AND txnType IN (");
        final int size = list.size();
        androidx.room.util.Gyx10a.eszJ2B0a(sb2, size);
        sb2.append(") ORDER BY txnDate DESC LIMIT ");
        sb2.append("?");
        final String string = sb2.toString();
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.ZQB7k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.iQJlO(string, i11, num, list, size, i10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object wZvYQ(Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.IJQvNt
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.cNOKsX((subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object wtGiK9b(final int i10, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.AfGFIA
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.nZaGFW(i10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object ydGaB1bU(Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.Lx1jI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.fJF5ikJ((subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object yiLiUsMh(final int i10, final int i11, final Integer num, final String str, final long j10, final String str2, final List list, Continuation continuation) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SELECT * FROM UthListingEntity WHERE sourceTxnId IN (SELECT sourceTxnId FROM UthInstrumentEntity WHERE instrumentType = ");
        sb2.append("?");
        sb2.append(" AND subInstrumentType IS ");
        sb2.append("?");
        sb2.append(" AND identifier = ");
        sb2.append("?");
        sb2.append(" AND accountType IS ");
        sb2.append("?");
        sb2.append(") AND txnDate >= ");
        sb2.append("?");
        sb2.append(" AND txnType IN (");
        final int size = list.size();
        androidx.room.util.Gyx10a.eszJ2B0a(sb2, size);
        sb2.append(") ORDER BY txnDate DESC LIMIT ");
        sb2.append("?");
        final String string = sb2.toString();
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.BgOcqi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.tV9jQB5(string, i11, num, str, str2, j10, list, size, i10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public androidx.paging.ECK8f yxejkub(String str, boolean z10) {
        return new N1vNRFSd(new androidx.room.CWlPQz9u("\n        SELECT * FROM UthListingEntity\n        WHERE (\n            (? = 1 AND isSelfTransfer = 1)\n            OR\n            (? = 0 AND ? IS NOT NULL AND LOWER(identifier) = ?)\n        )\n        AND isHiddenTxn != 1\n        ORDER BY txnDate DESC\n        ", new LNd998w(z10, str)), this.eszJ2B0a, "UthListingEntity");
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object z3luKc(final int i10, final long j10, final List list, Continuation continuation) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\n");
        sb2.append("        SELECT * FROM UthListingEntity WHERE txnDate >= ");
        sb2.append("?");
        sb2.append(" AND txnType IN (");
        final int size = list.size();
        androidx.room.util.Gyx10a.eszJ2B0a(sb2, size);
        sb2.append(") ORDER BY txnDate");
        sb2.append("\n");
        sb2.append("        DESC LIMIT ");
        sb2.append("?");
        sb2.append("\n");
        sb2.append("        ");
        final String string = sb2.toString();
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.DrXCNOo9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.pfHToxF(string, j10, list, size, i10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object zDWsfFRp(Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.GU39Hcg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.pIeOLUO0((subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object zPJpxWz(final long j10, final long j11, final String str, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.XR9Xco
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PNhZ1c.sxIF4R1(str, j10, j11, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8
    public Object zlPyDfl(final List list, Continuation continuation) {
        list.getClass();
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthListing.Bv3FS
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.eS7gMnr(list, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    public static /* synthetic */ List nZaGFW(int i10, subv8.AAnYcst aAnYcst) throws Throwable {
        subv8.LNd998w lNd998w;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM UthListingEntity ORDER BY txnDate DESC LIMIT ?");
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnId");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sourceTxnId");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, UMYqOM.nsQrVuIJmjgA);
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnIndicator");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "identifier");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "countryCode");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mobileNumber");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "secondPartyInfo");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "statusKey");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "narration");
            int iZDWsfFRp11 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, TxnTagBottomSheetV3.STREAM_SOURCE);
            int iZDWsfFRp12 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p524r4.HicDZW.KEY_TXN_CATEGORY);
            int iZDWsfFRp13 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "maskAmount");
            int iZDWsfFRp14 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "docUpdatedDate");
            int iZDWsfFRp15 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnDate");
            int iZDWsfFRp16 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "ctasMap");
            int iZDWsfFRp17 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnActionLabel");
            int iZDWsfFRp18 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "userInstrumentInfo");
            int iZDWsfFRp19 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "searchableStrings");
            int iZDWsfFRp20 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnTag");
            int iZDWsfFRp21 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isHiddenTxn");
            int iZDWsfFRp22 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "remarks");
            int iZDWsfFRp23 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "errorCode");
            int iZDWsfFRp24 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "repeatPaymentUrl");
            int iZDWsfFRp25 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnType");
            int iZDWsfFRp26 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isSelfTransfer");
            int iZDWsfFRp27 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnMode");
            int iZDWsfFRp28 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "dedupeCategory");
            int iZDWsfFRp29 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localTxnValidity");
            int iZDWsfFRp30 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "transactionInstrument");
            int iZDWsfFRp31 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "firstPartyInfo");
            int iZDWsfFRp32 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "message");
            int iZDWsfFRp33 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
            int iZDWsfFRp34 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData");
            int iZDWsfFRp35 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "instrumentResId");
            int iZDWsfFRp36 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_1");
            int iZDWsfFRp37 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "metaData_info_2");
            int iZDWsfFRp38 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_1");
            int iZDWsfFRp39 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "boolFlag_2");
            int iZDWsfFRp40 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_1");
            int iZDWsfFRp41 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "shortIntValue_2");
            int iZDWsfFRp42 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_1");
            int iZDWsfFRp43 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longIntValue_2");
            int iZDWsfFRp44 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_1");
            int iZDWsfFRp45 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "modelData_2");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                Double dValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(iZDWsfFRp3));
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp4));
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5);
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                Integer numValueOf2 = lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp9));
                String strXtQACAHT7 = lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10);
                String strXtQACAHT8 = lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11);
                Integer numValueOf3 = lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp12));
                Integer numValueOf4 = lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp13));
                if (numValueOf4 == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf4.intValue() != 0);
                }
                Long lValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp14));
                int i11 = iZDWsfFRp15;
                long j10 = lNd998wIqeJCB.getLong(i11);
                int i12 = iZDWsfFRp16;
                String strXtQACAHT9 = lNd998wIqeJCB.isNull(i12) ? null : lNd998wIqeJCB.xtQACAHT(i12);
                int i13 = iZDWsfFRp17;
                String strXtQACAHT10 = lNd998wIqeJCB.isNull(i13) ? null : lNd998wIqeJCB.xtQACAHT(i13);
                iZDWsfFRp17 = i13;
                int i14 = iZDWsfFRp18;
                String strXtQACAHT11 = lNd998wIqeJCB.isNull(i14) ? null : lNd998wIqeJCB.xtQACAHT(i14);
                iZDWsfFRp18 = i14;
                int i15 = iZDWsfFRp19;
                String strXtQACAHT12 = lNd998wIqeJCB.isNull(i15) ? null : lNd998wIqeJCB.xtQACAHT(i15);
                iZDWsfFRp19 = i15;
                int i16 = iZDWsfFRp20;
                String strXtQACAHT13 = lNd998wIqeJCB.isNull(i16) ? null : lNd998wIqeJCB.xtQACAHT(i16);
                iZDWsfFRp20 = i16;
                int i17 = iZDWsfFRp21;
                Integer numValueOf5 = lNd998wIqeJCB.isNull(i17) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i17));
                if (numValueOf5 == null) {
                    boolValueOf2 = null;
                } else {
                    boolValueOf2 = Boolean.valueOf(numValueOf5.intValue() != 0);
                }
                int i18 = iZDWsfFRp22;
                String strXtQACAHT14 = lNd998wIqeJCB.isNull(i18) ? null : lNd998wIqeJCB.xtQACAHT(i18);
                int i19 = iZDWsfFRp23;
                String strXtQACAHT15 = lNd998wIqeJCB.isNull(i19) ? null : lNd998wIqeJCB.xtQACAHT(i19);
                int i20 = iZDWsfFRp24;
                String strXtQACAHT16 = lNd998wIqeJCB.isNull(i20) ? null : lNd998wIqeJCB.xtQACAHT(i20);
                iZDWsfFRp24 = i20;
                int i21 = iZDWsfFRp25;
                Integer numValueOf6 = lNd998wIqeJCB.isNull(i21) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i21));
                int i22 = iZDWsfFRp26;
                Integer numValueOf7 = lNd998wIqeJCB.isNull(i22) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i22));
                if (numValueOf7 == null) {
                    boolValueOf3 = null;
                } else {
                    boolValueOf3 = Boolean.valueOf(numValueOf7.intValue() != 0);
                }
                int i23 = iZDWsfFRp27;
                int i24 = (int) lNd998wIqeJCB.getLong(i23);
                int i25 = iZDWsfFRp28;
                int i26 = (int) lNd998wIqeJCB.getLong(i25);
                int i27 = iZDWsfFRp29;
                Integer numValueOf8 = lNd998wIqeJCB.isNull(i27) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i27));
                int i28 = iZDWsfFRp30;
                String strXtQACAHT17 = lNd998wIqeJCB.isNull(i28) ? null : lNd998wIqeJCB.xtQACAHT(i28);
                iZDWsfFRp31 = iZDWsfFRp31;
                String strXtQACAHT18 = lNd998wIqeJCB.isNull(iZDWsfFRp31) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp31);
                iZDWsfFRp30 = i28;
                int i29 = iZDWsfFRp32;
                String strXtQACAHT19 = lNd998wIqeJCB.isNull(i29) ? null : lNd998wIqeJCB.xtQACAHT(i29);
                iZDWsfFRp32 = i29;
                int i30 = iZDWsfFRp33;
                String strXtQACAHT20 = lNd998wIqeJCB.isNull(i30) ? null : lNd998wIqeJCB.xtQACAHT(i30);
                iZDWsfFRp33 = i30;
                int i31 = iZDWsfFRp34;
                String strXtQACAHT21 = lNd998wIqeJCB.isNull(i31) ? null : lNd998wIqeJCB.xtQACAHT(i31);
                iZDWsfFRp34 = i31;
                int i32 = iZDWsfFRp35;
                Integer numValueOf9 = lNd998wIqeJCB.isNull(i32) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i32));
                iZDWsfFRp36 = iZDWsfFRp36;
                String strXtQACAHT22 = lNd998wIqeJCB.isNull(iZDWsfFRp36) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp36);
                iZDWsfFRp37 = iZDWsfFRp37;
                String strXtQACAHT23 = lNd998wIqeJCB.isNull(iZDWsfFRp37) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp37);
                iZDWsfFRp35 = i32;
                int i33 = iZDWsfFRp38;
                Integer numValueOf10 = lNd998wIqeJCB.isNull(i33) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i33));
                if (numValueOf10 == null) {
                    boolValueOf4 = null;
                } else {
                    boolValueOf4 = Boolean.valueOf(numValueOf10.intValue() != 0);
                }
                iZDWsfFRp39 = iZDWsfFRp39;
                Integer numValueOf11 = lNd998wIqeJCB.isNull(iZDWsfFRp39) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp39));
                if (numValueOf11 == null) {
                    boolValueOf5 = null;
                } else {
                    boolValueOf5 = Boolean.valueOf(numValueOf11.intValue() != 0);
                }
                iZDWsfFRp40 = iZDWsfFRp40;
                Integer numValueOf12 = lNd998wIqeJCB.isNull(iZDWsfFRp40) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp40));
                int i34 = iZDWsfFRp41;
                Integer numValueOf13 = lNd998wIqeJCB.isNull(i34) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i34));
                int i35 = iZDWsfFRp42;
                Long lValueOf2 = lNd998wIqeJCB.isNull(i35) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i35));
                int i36 = iZDWsfFRp43;
                Long lValueOf3 = lNd998wIqeJCB.isNull(i36) ? null : Long.valueOf(lNd998wIqeJCB.getLong(i36));
                iZDWsfFRp41 = i34;
                int i37 = iZDWsfFRp44;
                String strXtQACAHT24 = lNd998wIqeJCB.isNull(i37) ? null : lNd998wIqeJCB.xtQACAHT(i37);
                iZDWsfFRp44 = i37;
                int i38 = iZDWsfFRp45;
                lNd998w = lNd998wIqeJCB;
                try {
                    arrayList.add(new ROakya(strXtQACAHT, strXtQACAHT2, dValueOf, numValueOf, strXtQACAHT3, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, numValueOf2, strXtQACAHT7, strXtQACAHT8, numValueOf3, boolValueOf, lValueOf, j10, strXtQACAHT9, strXtQACAHT10, strXtQACAHT11, strXtQACAHT12, strXtQACAHT13, boolValueOf2, strXtQACAHT14, strXtQACAHT15, strXtQACAHT16, numValueOf6, boolValueOf3, i24, i26, numValueOf8, strXtQACAHT17, strXtQACAHT18, strXtQACAHT19, strXtQACAHT20, strXtQACAHT21, numValueOf9, strXtQACAHT22, strXtQACAHT23, boolValueOf4, boolValueOf5, numValueOf12, numValueOf13, lValueOf2, lValueOf3, strXtQACAHT24, lNd998wIqeJCB.isNull(i38) ? null : lNd998wIqeJCB.xtQACAHT(i38)));
                    iZDWsfFRp38 = i33;
                    iZDWsfFRp4 = iZDWsfFRp4;
                    iZDWsfFRp26 = i22;
                    iZDWsfFRp27 = i23;
                    iZDWsfFRp28 = i25;
                    iZDWsfFRp29 = i27;
                    lNd998wIqeJCB = lNd998w;
                    iZDWsfFRp45 = i38;
                    iZDWsfFRp42 = i35;
                    iZDWsfFRp43 = i36;
                    iZDWsfFRp15 = i11;
                    iZDWsfFRp3 = iZDWsfFRp3;
                    iZDWsfFRp21 = i17;
                    iZDWsfFRp22 = i18;
                    iZDWsfFRp23 = i19;
                    iZDWsfFRp = iZDWsfFRp;
                    iZDWsfFRp2 = iZDWsfFRp2;
                    iZDWsfFRp16 = i12;
                    iZDWsfFRp25 = i21;
                } catch (Throwable th2) {
                    th = th2;
                    lNd998w.close();
                    throw th;
                }
            }
            lNd998wIqeJCB.close();
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
            lNd998w = lNd998wIqeJCB;
        }
    }
}
