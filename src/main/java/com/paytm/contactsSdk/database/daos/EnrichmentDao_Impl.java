package com.paytm.contactsSdk.database.daos;

import androidx.room.CWlPQz9u;
import androidx.room.FsJiNjAN;
import androidx.room.JQAVH;
import androidx.room.util.VVpVRy;
import com.paytm.contactsSdk.constant.ContactsConstant;
import com.paytm.contactsSdk.database.ContactsDatabase_Impl;
import com.paytm.contactsSdk.database.daos.EnrichmentDao_Impl;
import com.paytm.contactsSdk.models.ContactModel;
import com.paytm.contactsSdk.models.EnrichmentData;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p524r4.HicDZW;
import pg42gf77.XbU7b;
import subv8.AAnYcst;
import subv8.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class EnrichmentDao_Impl implements EnrichmentDao {
    public final ContactsDatabase_Impl __db;
    public final AnonymousClass1 __insertAdapterOfEnrichmentData = new JQAVH() { // from class: com.paytm.contactsSdk.database.daos.EnrichmentDao_Impl.1
        @Override // androidx.room.JQAVH
        public final void bind(LNd998w lNd998w, Object obj) {
            EnrichmentData enrichmentData = (EnrichmentData) obj;
            if (enrichmentData.getPhoneNumber() == null) {
                lNd998w.eImdmIyv(1);
            } else {
                lNd998w.mdZSo(1, enrichmentData.getPhoneNumber());
            }
            lNd998w.sMxPLer(2, enrichmentData.getEnrichmentBitCodeCol_0());
            lNd998w.sMxPLer(3, enrichmentData.getEnrichmentBitCodeCol_1());
            lNd998w.sMxPLer(4, enrichmentData.getEnrichmentBitCodeCol_2());
            lNd998w.sMxPLer(5, enrichmentData.getEnrichmentBitCodeCol_3());
            if (enrichmentData.getFeatureJson() == null) {
                lNd998w.eImdmIyv(6);
            } else {
                lNd998w.mdZSo(6, enrichmentData.getFeatureJson());
            }
        }

        @Override // androidx.room.JQAVH
        public final String createQuery() {
            return "INSERT OR REPLACE INTO `enrichment_data` (`phoneNumber`,`enrichmentBitCodeCol_0`,`enrichmentBitCodeCol_1`,`enrichmentBitCodeCol_2`,`enrichmentBitCodeCol_3`,`featureJson`) VALUES (?,?,?,?,?,?)";
        }
    };

    /* JADX WARN: Type inference failed for: r1v1, types: [com.paytm.contactsSdk.database.daos.EnrichmentDao_Impl$1] */
    public EnrichmentDao_Impl(ContactsDatabase_Impl contactsDatabase_Impl) {
        this.__db = contactsDatabase_Impl;
    }

    public static EnrichmentData __entityStatementConverter_comPaytmContactsSdkModelsEnrichmentData(LNd998w lNd998w) {
        int iELbhX59K = VVpVRy.eLbhX59K(lNd998w, "phoneNumber");
        int iELbhX59K2 = VVpVRy.eLbhX59K(lNd998w, "enrichmentBitCodeCol_0");
        int iELbhX59K3 = VVpVRy.eLbhX59K(lNd998w, "enrichmentBitCodeCol_1");
        int iELbhX59K4 = VVpVRy.eLbhX59K(lNd998w, "enrichmentBitCodeCol_2");
        int iELbhX59K5 = VVpVRy.eLbhX59K(lNd998w, "enrichmentBitCodeCol_3");
        int iELbhX59K6 = VVpVRy.eLbhX59K(lNd998w, "featureJson");
        String strXtQACAHT = null;
        String strXtQACAHT2 = (iELbhX59K == -1 || lNd998w.isNull(iELbhX59K)) ? null : lNd998w.xtQACAHT(iELbhX59K);
        long j10 = iELbhX59K2 == -1 ? 0L : lNd998w.getLong(iELbhX59K2);
        long j11 = iELbhX59K3 == -1 ? 0L : lNd998w.getLong(iELbhX59K3);
        long j12 = iELbhX59K4 == -1 ? 0L : lNd998w.getLong(iELbhX59K4);
        long j13 = iELbhX59K5 != -1 ? lNd998w.getLong(iELbhX59K5) : 0L;
        if (iELbhX59K6 != -1 && !lNd998w.isNull(iELbhX59K6)) {
            strXtQACAHT = lNd998w.xtQACAHT(iELbhX59K6);
        }
        return new EnrichmentData(strXtQACAHT2, j10, j11, j12, j13, strXtQACAHT);
    }

    public static /* synthetic */ Object lambda$deletedAllData$2(AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("DELETE FROM enrichment_data");
        try {
            lNd998wIqeJCB.iQJlO();
            return null;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ List lambda$getEnrichedContacts$4(String str, CWlPQz9u cWlPQz9u, AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB(str);
        try {
            cWlPQz9u.eLbhX59K().invoke(lNd998wIqeJCB);
            int iELbhX59K = VVpVRy.eLbhX59K(lNd998wIqeJCB, "id");
            int iELbhX59K2 = VVpVRy.eLbhX59K(lNd998wIqeJCB, "name");
            int iELbhX59K3 = VVpVRy.eLbhX59K(lNd998wIqeJCB, "starred");
            int iELbhX59K4 = VVpVRy.eLbhX59K(lNd998wIqeJCB, "hasWhatsapp");
            int iELbhX59K5 = VVpVRy.eLbhX59K(lNd998wIqeJCB, HicDZW.KEY_PHONE);
            int iELbhX59K6 = VVpVRy.eLbhX59K(lNd998wIqeJCB, "sanitisedNumber");
            int iELbhX59K7 = VVpVRy.eLbhX59K(lNd998wIqeJCB, "photoUri");
            int iELbhX59K8 = VVpVRy.eLbhX59K(lNd998wIqeJCB, "initials");
            int iELbhX59K9 = VVpVRy.eLbhX59K(lNd998wIqeJCB, "nameBgColor");
            int iELbhX59K10 = VVpVRy.eLbhX59K(lNd998wIqeJCB, "featureJson");
            int iELbhX59K11 = VVpVRy.eLbhX59K(lNd998wIqeJCB, "keyword");
            int iELbhX59K12 = VVpVRy.eLbhX59K(lNd998wIqeJCB, "custId");
            int iELbhX59K13 = VVpVRy.eLbhX59K(lNd998wIqeJCB, ContactsConstant.SCORE);
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                iELbhX59K13 = iELbhX59K13;
                ArrayList arrayList2 = arrayList;
                arrayList2.add(new ContactModel(iELbhX59K == -1 ? 0 : (int) lNd998wIqeJCB.getLong(iELbhX59K), (iELbhX59K2 == -1 || lNd998wIqeJCB.isNull(iELbhX59K2)) ? null : lNd998wIqeJCB.xtQACAHT(iELbhX59K2), iELbhX59K3 == -1 ? 0 : (int) lNd998wIqeJCB.getLong(iELbhX59K3), iELbhX59K4 == -1 ? 0 : (int) lNd998wIqeJCB.getLong(iELbhX59K4), (iELbhX59K5 == -1 || lNd998wIqeJCB.isNull(iELbhX59K5)) ? null : lNd998wIqeJCB.xtQACAHT(iELbhX59K5), (iELbhX59K6 == -1 || lNd998wIqeJCB.isNull(iELbhX59K6)) ? null : lNd998wIqeJCB.xtQACAHT(iELbhX59K6), (iELbhX59K7 == -1 || lNd998wIqeJCB.isNull(iELbhX59K7)) ? null : lNd998wIqeJCB.xtQACAHT(iELbhX59K7), (iELbhX59K8 == -1 || lNd998wIqeJCB.isNull(iELbhX59K8)) ? null : lNd998wIqeJCB.xtQACAHT(iELbhX59K8), (iELbhX59K9 == -1 || lNd998wIqeJCB.isNull(iELbhX59K9)) ? null : lNd998wIqeJCB.xtQACAHT(iELbhX59K9), (iELbhX59K10 == -1 || lNd998wIqeJCB.isNull(iELbhX59K10)) ? null : lNd998wIqeJCB.xtQACAHT(iELbhX59K10), (iELbhX59K11 == -1 || lNd998wIqeJCB.isNull(iELbhX59K11)) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iELbhX59K11)), (iELbhX59K12 == -1 || lNd998wIqeJCB.isNull(iELbhX59K12)) ? null : lNd998wIqeJCB.xtQACAHT(iELbhX59K12), (iELbhX59K13 == -1 || lNd998wIqeJCB.isNull(iELbhX59K13)) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(iELbhX59K13))));
                arrayList = arrayList2;
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ List lambda$getEnrichedContactsPaginated$5(String str, CWlPQz9u cWlPQz9u, AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB(str);
        try {
            cWlPQz9u.eLbhX59K().invoke(lNd998wIqeJCB);
            int iELbhX59K = VVpVRy.eLbhX59K(lNd998wIqeJCB, "id");
            int iELbhX59K2 = VVpVRy.eLbhX59K(lNd998wIqeJCB, "name");
            int iELbhX59K3 = VVpVRy.eLbhX59K(lNd998wIqeJCB, "starred");
            int iELbhX59K4 = VVpVRy.eLbhX59K(lNd998wIqeJCB, "hasWhatsapp");
            int iELbhX59K5 = VVpVRy.eLbhX59K(lNd998wIqeJCB, HicDZW.KEY_PHONE);
            int iELbhX59K6 = VVpVRy.eLbhX59K(lNd998wIqeJCB, "sanitisedNumber");
            int iELbhX59K7 = VVpVRy.eLbhX59K(lNd998wIqeJCB, "photoUri");
            int iELbhX59K8 = VVpVRy.eLbhX59K(lNd998wIqeJCB, "initials");
            int iELbhX59K9 = VVpVRy.eLbhX59K(lNd998wIqeJCB, "nameBgColor");
            int iELbhX59K10 = VVpVRy.eLbhX59K(lNd998wIqeJCB, "featureJson");
            int iELbhX59K11 = VVpVRy.eLbhX59K(lNd998wIqeJCB, "keyword");
            int iELbhX59K12 = VVpVRy.eLbhX59K(lNd998wIqeJCB, "custId");
            int iELbhX59K13 = VVpVRy.eLbhX59K(lNd998wIqeJCB, ContactsConstant.SCORE);
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                iELbhX59K13 = iELbhX59K13;
                ArrayList arrayList2 = arrayList;
                arrayList2.add(new ContactModel(iELbhX59K == -1 ? 0 : (int) lNd998wIqeJCB.getLong(iELbhX59K), (iELbhX59K2 == -1 || lNd998wIqeJCB.isNull(iELbhX59K2)) ? null : lNd998wIqeJCB.xtQACAHT(iELbhX59K2), iELbhX59K3 == -1 ? 0 : (int) lNd998wIqeJCB.getLong(iELbhX59K3), iELbhX59K4 == -1 ? 0 : (int) lNd998wIqeJCB.getLong(iELbhX59K4), (iELbhX59K5 == -1 || lNd998wIqeJCB.isNull(iELbhX59K5)) ? null : lNd998wIqeJCB.xtQACAHT(iELbhX59K5), (iELbhX59K6 == -1 || lNd998wIqeJCB.isNull(iELbhX59K6)) ? null : lNd998wIqeJCB.xtQACAHT(iELbhX59K6), (iELbhX59K7 == -1 || lNd998wIqeJCB.isNull(iELbhX59K7)) ? null : lNd998wIqeJCB.xtQACAHT(iELbhX59K7), (iELbhX59K8 == -1 || lNd998wIqeJCB.isNull(iELbhX59K8)) ? null : lNd998wIqeJCB.xtQACAHT(iELbhX59K8), (iELbhX59K9 == -1 || lNd998wIqeJCB.isNull(iELbhX59K9)) ? null : lNd998wIqeJCB.xtQACAHT(iELbhX59K9), (iELbhX59K10 == -1 || lNd998wIqeJCB.isNull(iELbhX59K10)) ? null : lNd998wIqeJCB.xtQACAHT(iELbhX59K10), (iELbhX59K11 == -1 || lNd998wIqeJCB.isNull(iELbhX59K11)) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iELbhX59K11)), (iELbhX59K12 == -1 || lNd998wIqeJCB.isNull(iELbhX59K12)) ? null : lNd998wIqeJCB.xtQACAHT(iELbhX59K12), (iELbhX59K13 == -1 || lNd998wIqeJCB.isNull(iELbhX59K13)) ? null : Double.valueOf(lNd998wIqeJCB.getDouble(iELbhX59K13))));
                arrayList = arrayList2;
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Long lambda$getEnrichmentCount$1(AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT COUNT(*) FROM enrichment_data");
        try {
            return Long.valueOf(lNd998wIqeJCB.iQJlO() ? lNd998wIqeJCB.getLong(0) : 0L);
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    @Override // com.paytm.contactsSdk.database.daos.EnrichmentDao
    public final void deletedAllData() {
        androidx.room.util.AAnYcst.zDWsfFRp(this.__db, false, true, new Function1() { // from class: S4.QLaNltKD
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EnrichmentDao_Impl.lambda$deletedAllData$2((subv8.AAnYcst) obj);
            }
        });
    }

    @Override // com.paytm.contactsSdk.database.daos.EnrichmentDao
    public final List getEnrichedContacts(XbU7b xbU7b) {
        final CWlPQz9u cWlPQz9uUTIfLNK0 = FsJiNjAN.zPJpxWz(xbU7b).uTIfLNK0();
        final String strZDWsfFRp = cWlPQz9uUTIfLNK0.zDWsfFRp();
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.__db, true, false, new Function1() { // from class: S4.O0DWnU
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EnrichmentDao_Impl.lambda$getEnrichedContacts$4(strZDWsfFRp, cWlPQz9uUTIfLNK0, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // com.paytm.contactsSdk.database.daos.EnrichmentDao
    public final List getEnrichedContactsPaginated(XbU7b xbU7b) {
        final CWlPQz9u cWlPQz9uUTIfLNK0 = FsJiNjAN.zPJpxWz(xbU7b).uTIfLNK0();
        final String strZDWsfFRp = cWlPQz9uUTIfLNK0.zDWsfFRp();
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.__db, true, false, new Function1() { // from class: S4.I1KGSb0S
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EnrichmentDao_Impl.lambda$getEnrichedContactsPaginated$5(strZDWsfFRp, cWlPQz9uUTIfLNK0, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // com.paytm.contactsSdk.database.daos.EnrichmentDao
    public final long getEnrichmentCount() {
        return ((Long) androidx.room.util.AAnYcst.zDWsfFRp(this.__db, true, false, new Function1() { // from class: S4.QChIE25g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EnrichmentDao_Impl.lambda$getEnrichmentCount$1((subv8.AAnYcst) obj);
            }
        })).longValue();
    }

    @Override // com.paytm.contactsSdk.database.daos.EnrichmentDao
    public final List getEnrichmentData(XbU7b xbU7b) {
        final CWlPQz9u cWlPQz9uUTIfLNK0 = FsJiNjAN.zPJpxWz(xbU7b).uTIfLNK0();
        final String strZDWsfFRp = cWlPQz9uUTIfLNK0.zDWsfFRp();
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.__db, true, false, new Function1() { // from class: S4.UjGBKKw
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.lambda$getEnrichmentData$3(strZDWsfFRp, cWlPQz9uUTIfLNK0, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // com.paytm.contactsSdk.database.daos.EnrichmentDao
    public final void insertEnrichmentData(final List list) {
        list.getClass();
        androidx.room.util.AAnYcst.zDWsfFRp(this.__db, false, true, new Function1() { // from class: S4.UvR31Td
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.lambda$insertEnrichmentData$0(list, (subv8.AAnYcst) obj);
            }
        });
    }

    public final /* synthetic */ List lambda$getEnrichmentData$3(String str, CWlPQz9u cWlPQz9u, AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB(str);
        try {
            cWlPQz9u.eLbhX59K().invoke(lNd998wIqeJCB);
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                arrayList.add(__entityStatementConverter_comPaytmContactsSdkModelsEnrichmentData(lNd998wIqeJCB));
            }
            lNd998wIqeJCB.close();
            return arrayList;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public final /* synthetic */ Object lambda$insertEnrichmentData$0(List list, AAnYcst aAnYcst) {
        insert(aAnYcst, (Iterable<Object>) list);
        return null;
    }
}
