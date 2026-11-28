package p507qi;

import Ac.HicDZW;
import Hg.CtasMap;
import Hg.SecondPartyBankDetail;
import Hg.SecondPartyInfo;
import Mg.Jg4Z0Io9;
import Mg.LNd998w;
import Mg.LksRT6;
import Mg.PaymentHistoryTransactionItems;
import com.google.firebase.remoteconfig.ktx.rt.DxFIWmn;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.passbook.caching.db.uthListing.ROakya;
import net.one97.paytm.passbook.caching.db.uthListing.UthInstrumentEntity;
import p141ei.AAnYcst;
import p141ei.N1vNRFSd;
import p141ei.XbU7b;
import p744yh.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final List aXYSYCVY(List txns) {
        Intrinsics.checkNotNullParameter(txns, "txns");
        Gson gson = new Gson();
        ArrayList arrayList = new ArrayList();
        Iterator it2 = txns.iterator();
        while (it2.hasNext()) {
            arrayList.add(eszJ2B0a.eszJ2B0a(gson, (ROakya) it2.next()));
        }
        return arrayList;
    }

    public final List eLbhX59K(List items) {
        String name;
        Intrinsics.checkNotNullParameter(items, "items");
        List<PaymentHistoryTransactionItems> list = items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (PaymentHistoryTransactionItems paymentHistoryTransactionItems : list) {
            Jg4Z0Io9 uthLocal = paymentHistoryTransactionItems.getUthLocal();
            Integer numUTIfLNK0 = null;
            Integer numOsx7Pl0E = uthLocal != null ? uthLocal.osx7Pl0E() : null;
            Jg4Z0Io9 uthLocal2 = paymentHistoryTransactionItems.getUthLocal();
            if (uthLocal2 == null || (name = uthLocal2.rjljd6i()) == null) {
                SecondPartyInfo secondPartyInfo = paymentHistoryTransactionItems.getSecondPartyInfo();
                name = secondPartyInfo != null ? secondPartyInfo.getName() : null;
            }
            Jg4Z0Io9 uthLocal3 = paymentHistoryTransactionItems.getUthLocal();
            String strOZ7qYn = uthLocal3 != null ? uthLocal3.oZ7qYn() : null;
            Jg4Z0Io9 uthLocal4 = paymentHistoryTransactionItems.getUthLocal();
            String strDUI84 = uthLocal4 != null ? uthLocal4.dUI84() : null;
            Jg4Z0Io9 uthLocal5 = paymentHistoryTransactionItems.getUthLocal();
            String strELbhX59K = uthLocal5 != null ? uthLocal5.eLbhX59K() : null;
            Jg4Z0Io9 uthLocal6 = paymentHistoryTransactionItems.getUthLocal();
            Integer numRJCQt16 = uthLocal6 != null ? uthLocal6.rJCQt16() : null;
            Jg4Z0Io9 uthLocal7 = paymentHistoryTransactionItems.getUthLocal();
            String strIvfTYNl = uthLocal7 != null ? uthLocal7.ivfTYNl() : null;
            Jg4Z0Io9 uthLocal8 = paymentHistoryTransactionItems.getUthLocal();
            Object objQ1ORKN = uthLocal8 != null ? uthLocal8.q1ORKN() : null;
            Jg4Z0Io9 uthLocal9 = paymentHistoryTransactionItems.getUthLocal();
            String strQLLw0g = uthLocal9 != null ? uthLocal9.qLLw0g() : null;
            Jg4Z0Io9 uthLocal10 = paymentHistoryTransactionItems.getUthLocal();
            LNd998w lNd998wZPJpxWz = uthLocal10 != null ? uthLocal10.zPJpxWz() : null;
            Jg4Z0Io9 uthLocal11 = paymentHistoryTransactionItems.getUthLocal();
            Boolean boolN84TFkA9 = uthLocal11 != null ? uthLocal11.n84TFkA9() : null;
            Jg4Z0Io9 uthLocal12 = paymentHistoryTransactionItems.getUthLocal();
            Integer numYxejkub = uthLocal12 != null ? uthLocal12.yxejkub() : null;
            Jg4Z0Io9 uthLocal13 = paymentHistoryTransactionItems.getUthLocal();
            Integer numUYRSwDm = uthLocal13 != null ? uthLocal13.uYRSwDm() : null;
            Jg4Z0Io9 uthLocal14 = paymentHistoryTransactionItems.getUthLocal();
            Integer numZDWsfFRp = uthLocal14 != null ? uthLocal14.zDWsfFRp() : null;
            Jg4Z0Io9 uthLocal15 = paymentHistoryTransactionItems.getUthLocal();
            String strOyaOvpOs = uthLocal15 != null ? uthLocal15.oyaOvpOs() : null;
            Jg4Z0Io9 uthLocal16 = paymentHistoryTransactionItems.getUthLocal();
            String strJAM6dcNA = uthLocal16 != null ? uthLocal16.jAM6dcNA() : null;
            Jg4Z0Io9 uthLocal17 = paymentHistoryTransactionItems.getUthLocal();
            List listRtsRj = uthLocal17 != null ? uthLocal17.rtsRj() : null;
            Jg4Z0Io9 uthLocal18 = paymentHistoryTransactionItems.getUthLocal();
            boolean zBsO5Vo = uthLocal18 != null ? uthLocal18.bsO5Vo() : false;
            CtasMap ctasMap = paymentHistoryTransactionItems.getCtasMap();
            String txnId = paymentHistoryTransactionItems.getTxnId();
            Boolean maskAmount = paymentHistoryTransactionItems.getMaskAmount();
            Jg4Z0Io9 uthLocal19 = paymentHistoryTransactionItems.getUthLocal();
            if (uthLocal19 != null) {
                numUTIfLNK0 = uthLocal19.uTIfLNK0();
            }
            arrayList.add(new RFQ3AA8(numOsx7Pl0E, name, strOZ7qYn, strDUI84, strELbhX59K, numRJCQt16, strIvfTYNl, objQ1ORKN, strQLLw0g, lNd998wZPJpxWz, boolN84TFkA9, numYxejkub, numUYRSwDm, numZDWsfFRp, strOyaOvpOs, strJAM6dcNA, listRtsRj, zBsO5Vo, false, ctasMap, txnId, maskAmount, numUTIfLNK0));
        }
        return arrayList;
    }

    public final N1vNRFSd zDWsfFRp(ROakya item, Gson gson) {
        AAnYcst aAnYcst;
        CtasMap ctasMap;
        ArrayList arrayList;
        List listAXYSYCVY;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Double dEszJ2B0a = item.eszJ2B0a();
        Integer numMyMyVU = item.myMyVU();
        String strETQUrp = item.eTQUrp();
        if (strETQUrp != null) {
            try {
                SecondPartyInfo secondPartyInfo = (SecondPartyInfo) gson.fromJson(strETQUrp, SecondPartyInfo.class);
                String logoUrl = secondPartyInfo.getLogoUrl();
                String identifier = secondPartyInfo.getIdentifier();
                String name = secondPartyInfo.getName();
                String mobileNumber = secondPartyInfo.getMobileNumber();
                String fallbackLogoUrl = secondPartyInfo.getFallbackLogoUrl();
                String reportedCustId = secondPartyInfo.getReportedCustId();
                SecondPartyBankDetail bankDetail = secondPartyInfo.getBankDetail();
                String logo = bankDetail != null ? bankDetail.getLogo() : null;
                SecondPartyBankDetail bankDetail2 = secondPartyInfo.getBankDetail();
                String name2 = bankDetail2 != null ? bankDetail2.getName() : null;
                SecondPartyBankDetail bankDetail3 = secondPartyInfo.getBankDetail();
                aAnYcst = new AAnYcst(logoUrl, identifier, name, mobileNumber, new p141ei.MY3jR(logo, name2, bankDetail3 != null ? bankDetail3.getAccountNumber() : null), fallbackLogoUrl, reportedCustId);
            } catch (Exception e10) {
                HicDZW.zDWsfFRp(e10);
                aAnYcst = null;
            }
        } else {
            aAnYcst = null;
        }
        Integer numGA0EO = item.gA0EO();
        AAnYcst aAnYcst2 = aAnYcst;
        String strSMxPLer = item.sMxPLer();
        String strYdGaB1bU = item.ydGaB1bU();
        String strF4bPf = item.f4bPf();
        String strJdF33N = item.jdF33N();
        Long lDUI84 = item.dUI84();
        String strFk0tr = item.fk0tr();
        Boolean boolYxejkub = item.yxejkub();
        String strIvfTYNl = item.ivfTYNl();
        if (strIvfTYNl != null) {
            try {
                ctasMap = (CtasMap) gson.fromJson(strIvfTYNl, CtasMap.class);
            } catch (Exception e11) {
                HicDZW.zDWsfFRp(e11);
                ctasMap = new CtasMap(null, null, null, null, null, null, null, null, 255, null);
            }
        } else {
            ctasMap = null;
        }
        long jD3penA = item.d3penA();
        String strEgsKh = item.egsKh();
        String strFIz14cTt = item.fIz14cTt();
        if (strFIz14cTt == null || (listAXYSYCVY = UthInstrumentEntity.INSTANCE.aXYSYCVY(strFIz14cTt)) == null) {
            arrayList = null;
        } else {
            List<LksRT6> list = listAXYSYCVY;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (LksRT6 lksRT6 : list) {
                arrayList.add(new XbU7b(lksRT6.getInstrumentType(), lksRT6.getIdentifier(), lksRT6.getAccountType(), lksRT6.getLogoUrl(), lksRT6.getInstrumentName(), lksRT6.getSubInstrumentType()));
            }
        }
        Integer numCeTXybVl = item.ceTXybVl();
        String strMK94T = item.mK94T();
        List listSplit$default = strMK94T != null ? StringsKt.split$default((CharSequence) strMK94T, new String[]{","}, false, 0, 6, (Object) null) : null;
        Boolean boolM7KrVcu = item.m7KrVcu();
        String strC1pvtY = item.c1pvtY();
        String strOZ7qYn = item.oZ7qYn();
        Integer numANB31q = item.aNB31q();
        String strEImdmIyv = item.eImdmIyv();
        String strSVizei = item.sVizei();
        Boolean boolRrOpSI = item.rrOpSI();
        return new N1vNRFSd(dEszJ2B0a, numMyMyVU, aAnYcst2, numGA0EO, strSMxPLer, strYdGaB1bU, strF4bPf, strJdF33N, lDUI84, strFk0tr, boolYxejkub, ctasMap, jD3penA, strEgsKh, arrayList, numCeTXybVl, listSplit$default, boolM7KrVcu, strC1pvtY, strOZ7qYn, numANB31q, strEImdmIyv, strSVizei, Boolean.valueOf(boolRrOpSI != null ? boolRrOpSI.booleanValue() : false));
    }

    public final PaymentHistoryTransactionItems eszJ2B0a(Gson gson, ROakya txn) {
        CtasMap ctasMap;
        SecondPartyInfo secondPartyInfo;
        Hg.HicDZW hicDZW;
        List arrayList;
        CtasMap ctasMap2;
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(txn, "txn");
        String strIvfTYNl = txn.ivfTYNl();
        if (strIvfTYNl == null || strIvfTYNl.length() == 0) {
            ctasMap = null;
        } else {
            try {
                ctasMap2 = (CtasMap) gson.fromJson(txn.ivfTYNl(), CtasMap.class);
            } catch (Exception e10) {
                HicDZW.zDWsfFRp(e10);
                ctasMap2 = null;
            }
            ctasMap = ctasMap2;
        }
        try {
            secondPartyInfo = (SecondPartyInfo) gson.fromJson(txn.eTQUrp(), SecondPartyInfo.class);
        } catch (Exception e11) {
            HicDZW.zDWsfFRp(e11);
            secondPartyInfo = null;
        }
        try {
            hicDZW = (Hg.HicDZW) gson.fromJson(txn.rjljd6i(), Hg.HicDZW.class);
        } catch (Exception e12) {
            HicDZW.zDWsfFRp(e12);
            hicDZW = null;
        }
        String strF4bPf = txn.f4bPf();
        long jD3penA = txn.d3penA();
        String strJdF33N = txn.jdF33N();
        Double dEszJ2B0a = txn.eszJ2B0a();
        Integer numMyMyVU = txn.myMyVU();
        Integer numGA0EO = txn.gA0EO();
        String strSMxPLer = txn.sMxPLer();
        String strFk0tr = txn.fk0tr();
        Boolean boolYxejkub = txn.yxejkub();
        Long lDUI84 = txn.dUI84();
        String strEgsKh = txn.egsKh();
        int iSgXstV = txn.sgXstV();
        String strZ3luKc = txn.z3luKc();
        String strMTWLV = txn.mTWLV();
        if (strMTWLV == null) {
            strMTWLV = DxFIWmn.YeoTE;
        }
        String str = strMTWLV;
        int iOsx7Pl0E = txn.osx7Pl0E();
        Integer numQ1ORKN = txn.q1ORKN();
        String strSVizei = txn.sVizei();
        Integer numQLLw0g = txn.qLLw0g();
        String strFIz14cTt = txn.fIz14cTt();
        if (strFIz14cTt == null || (arrayList = UthInstrumentEntity.INSTANCE.aXYSYCVY(strFIz14cTt)) == null) {
            arrayList = new ArrayList();
        }
        List list = arrayList;
        Integer numCeTXybVl = txn.ceTXybVl();
        String strRJCQt16 = txn.rJCQt16();
        String strYdGaB1bU = txn.ydGaB1bU();
        Boolean boolM7KrVcu = txn.m7KrVcu();
        boolean zBooleanValue = boolM7KrVcu != null ? boolM7KrVcu.booleanValue() : false;
        String strC1pvtY = txn.c1pvtY();
        String strEImdmIyv = txn.eImdmIyv();
        String strOZ7qYn = txn.oZ7qYn();
        Integer numANB31q = txn.aNB31q();
        Boolean boolRrOpSI = txn.rrOpSI();
        return new PaymentHistoryTransactionItems(dEszJ2B0a, numMyMyVU, secondPartyInfo, numGA0EO, strSMxPLer, strF4bPf, Long.valueOf(jD3penA), strJdF33N, strFk0tr, boolYxejkub, ctasMap, lDUI84, strEgsKh, list, numCeTXybVl, Boolean.valueOf(boolRrOpSI != null ? boolRrOpSI.booleanValue() : false), null, strYdGaB1bU, Boolean.valueOf(zBooleanValue), strEImdmIyv, numANB31q, strOZ7qYn, strC1pvtY, false, null, null, false, false, false, strZ3luKc, iOsx7Pl0E, numQ1ORKN, iSgXstV, hicDZW, str, null, numQLLw0g, strSVizei, strRJCQt16, false, 528547840, 136, null);
    }
}
