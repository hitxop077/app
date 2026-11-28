package com.paytm.contactsSdk.database.daos;

import androidx.collection.Jg4Z0Io9;
import androidx.room.CWlPQz9u;
import androidx.room.FsJiNjAN;
import androidx.room.GU39Hcg;
import androidx.room.JQAVH;
import androidx.room.util.Gyx10a;
import androidx.room.util.VVpVRy;
import com.paytm.contactsSdk.constant.ContactsConstant;
import com.paytm.contactsSdk.database.ContactsDatabase_Impl;
import com.paytm.contactsSdk.database.daos.ContactsDao_Impl;
import com.paytm.contactsSdk.models.Contact;
import com.paytm.contactsSdk.models.ContactModel;
import com.paytm.contactsSdk.models.ContactPhone;
import com.paytm.contactsSdk.models.ContactWithPhones;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import net.one97.paytm.scanner.database.PaytmDbTables$ContactLogColumns;
import p524r4.HicDZW;
import pg42gf77.MY3jR;
import q202qs6s.PH.pJAFbdR;
import subv8.AAnYcst;
import subv8.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class ContactsDao_Impl extends ContactsDao {
    public final ContactsDatabase_Impl __db;
    public final AnonymousClass1 __insertAdapterOfContact = new JQAVH() { // from class: com.paytm.contactsSdk.database.daos.ContactsDao_Impl.1
        @Override // androidx.room.JQAVH
        public final void bind(LNd998w lNd998w, Object obj) {
            Contact contact = (Contact) obj;
            lNd998w.sMxPLer(1, contact.getId());
            if (contact.getName() == null) {
                lNd998w.eImdmIyv(2);
            } else {
                lNd998w.mdZSo(2, contact.getName());
            }
            lNd998w.sMxPLer(3, contact.getStarred());
            lNd998w.sMxPLer(4, contact.getSyncType());
            if (contact.getInitials() == null) {
                lNd998w.eImdmIyv(5);
            } else {
                lNd998w.mdZSo(5, contact.getInitials());
            }
            if (contact.getNameBgColor() == null) {
                lNd998w.eImdmIyv(6);
            } else {
                lNd998w.mdZSo(6, contact.getNameBgColor());
            }
            if (contact.getPhotoUri() == null) {
                lNd998w.eImdmIyv(7);
            } else {
                lNd998w.mdZSo(7, contact.getPhotoUri());
            }
        }

        @Override // androidx.room.JQAVH
        public final String createQuery() {
            return "INSERT OR REPLACE INTO `contacts` (`id`,`name`,`starred`,`syncType`,`initials`,`nameBgColor`,`photoUri`) VALUES (?,?,?,?,?,?,?)";
        }
    };
    public final AnonymousClass2 __updateAdapterOfContact = new GU39Hcg() { // from class: com.paytm.contactsSdk.database.daos.ContactsDao_Impl.2
        @Override // androidx.room.GU39Hcg
        public final void bind(LNd998w lNd998w, Object obj) {
            Contact contact = (Contact) obj;
            lNd998w.sMxPLer(1, contact.getId());
            if (contact.getName() == null) {
                lNd998w.eImdmIyv(2);
            } else {
                lNd998w.mdZSo(2, contact.getName());
            }
            lNd998w.sMxPLer(3, contact.getStarred());
            lNd998w.sMxPLer(4, contact.getSyncType());
            if (contact.getInitials() == null) {
                lNd998w.eImdmIyv(5);
            } else {
                lNd998w.mdZSo(5, contact.getInitials());
            }
            if (contact.getNameBgColor() == null) {
                lNd998w.eImdmIyv(6);
            } else {
                lNd998w.mdZSo(6, contact.getNameBgColor());
            }
            if (contact.getPhotoUri() == null) {
                lNd998w.eImdmIyv(7);
            } else {
                lNd998w.mdZSo(7, contact.getPhotoUri());
            }
            lNd998w.sMxPLer(8, contact.getId());
        }

        @Override // androidx.room.GU39Hcg
        public final String createQuery() {
            return "UPDATE OR ABORT `contacts` SET `id` = ?,`name` = ?,`starred` = ?,`syncType` = ?,`initials` = ?,`nameBgColor` = ?,`photoUri` = ? WHERE `id` = ?";
        }
    };

    /* JADX WARN: Type inference failed for: r1v1, types: [com.paytm.contactsSdk.database.daos.ContactsDao_Impl$1] */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.paytm.contactsSdk.database.daos.ContactsDao_Impl$2] */
    public ContactsDao_Impl(ContactsDatabase_Impl contactsDatabase_Impl) {
        this.__db = contactsDatabase_Impl;
    }

    public static /* synthetic */ Object lambda$deleteContacts$19(String str, List list, AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB(str);
        try {
            Iterator it2 = list.iterator();
            int i10 = 1;
            while (it2.hasNext()) {
                Integer num = (Integer) it2.next();
                if (num == null) {
                    lNd998wIqeJCB.eImdmIyv(i10);
                } else {
                    lNd998wIqeJCB.sMxPLer(i10, num.intValue());
                }
                i10++;
            }
            lNd998wIqeJCB.iQJlO();
            return null;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Object lambda$deleteContactsTable$18(AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("Delete From contacts");
        try {
            lNd998wIqeJCB.iQJlO();
            return null;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ List lambda$getContactIds$9(int i10, int i11, AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT id FROM contacts WHERE syncType = ? LIMIT ?");
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            lNd998wIqeJCB.sMxPLer(2, i11);
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                arrayList.add(lNd998wIqeJCB.isNull(0) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(0)));
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ List lambda$getContacts$2(AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM contacts");
        try {
            int iZDWsfFRp = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "id");
            int iZDWsfFRp2 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "name");
            int iZDWsfFRp3 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "starred");
            int iZDWsfFRp4 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "syncType");
            int iZDWsfFRp5 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "initials");
            int iZDWsfFRp6 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "nameBgColor");
            int iZDWsfFRp7 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "photoUri");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                arrayList.add(new Contact((int) lNd998wIqeJCB.getLong(iZDWsfFRp), lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2), (int) lNd998wIqeJCB.getLong(iZDWsfFRp3), (int) lNd998wIqeJCB.getLong(iZDWsfFRp4), lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5), lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6), lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7)));
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ List lambda$getContacts$5(String str, List list, AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB(str);
        try {
            Iterator it2 = list.iterator();
            int i10 = 1;
            while (it2.hasNext()) {
                Integer num = (Integer) it2.next();
                if (num == null) {
                    lNd998wIqeJCB.eImdmIyv(i10);
                } else {
                    lNd998wIqeJCB.sMxPLer(i10, num.intValue());
                }
                i10++;
            }
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                arrayList.add(new ContactModel((int) lNd998wIqeJCB.getLong(0), lNd998wIqeJCB.isNull(1) ? null : lNd998wIqeJCB.xtQACAHT(1), (int) lNd998wIqeJCB.getLong(2), (int) lNd998wIqeJCB.getLong(3), lNd998wIqeJCB.isNull(4) ? null : lNd998wIqeJCB.xtQACAHT(4), lNd998wIqeJCB.isNull(5) ? null : lNd998wIqeJCB.xtQACAHT(5), lNd998wIqeJCB.isNull(8) ? null : lNd998wIqeJCB.xtQACAHT(8), lNd998wIqeJCB.isNull(7) ? null : lNd998wIqeJCB.xtQACAHT(7), lNd998wIqeJCB.isNull(6) ? null : lNd998wIqeJCB.xtQACAHT(6), lNd998wIqeJCB.isNull(9) ? null : lNd998wIqeJCB.xtQACAHT(9), null, null, null));
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ List lambda$getContactsByPhoneNumbers$26(String str, CWlPQz9u cWlPQz9u, AAnYcst aAnYcst) {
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

    public static /* synthetic */ Long lambda$getContactsCount$6(AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT COUNT(*) FROM contacts");
        try {
            return Long.valueOf(lNd998wIqeJCB.iQJlO() ? lNd998wIqeJCB.getLong(0) : 0L);
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Long lambda$getContactsCount$7(int i10, AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT COUNT(*) FROM contacts WHERE syncType =?");
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            return Long.valueOf(lNd998wIqeJCB.iQJlO() ? lNd998wIqeJCB.getLong(0) : 0L);
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Integer lambda$getStarredCount$14(AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT COUNT(*) FROM contacts WHERE contacts.starred IN (1)");
        try {
            return Integer.valueOf(lNd998wIqeJCB.iQJlO() ? (int) lNd998wIqeJCB.getLong(0) : 0);
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Object lambda$setColor$16(String str, String str2, AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("UPDATE contacts set nameBgColor=? WHERE  name IN (?)");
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
            lNd998wIqeJCB.iQJlO();
            lNd998wIqeJCB.close();
            return null;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public static /* synthetic */ Object lambda$setInitials$15(String str, String str2, AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("UPDATE contacts set initials=? WHERE  name IN (?)");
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
            lNd998wIqeJCB.iQJlO();
            lNd998wIqeJCB.close();
            return null;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public static /* synthetic */ List lambda$subscribeAllContactWithEnrichmentData$25(String str, CWlPQz9u cWlPQz9u, AAnYcst aAnYcst) {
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

    public static /* synthetic */ List lambda$subscribeContactWithEnrichmentData$24(String str, CWlPQz9u cWlPQz9u, AAnYcst aAnYcst) {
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

    public static /* synthetic */ Object lambda$updateAllContactsSyncType$20(int i10, AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("Update contacts set syncType = ?");
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            lNd998wIqeJCB.iQJlO();
            return null;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Object lambda$updateContactPhotoURI$17(String str, int i10, AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("UPDATE contacts SET photoUri = ? WHERE id =?");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            lNd998wIqeJCB.sMxPLer(2, i10);
            lNd998wIqeJCB.iQJlO();
            lNd998wIqeJCB.close();
            return null;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public static /* synthetic */ Object lambda$updateContactSyncType$22(String str, int i10, List list, AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB(str);
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            Iterator it2 = list.iterator();
            int i11 = 2;
            while (it2.hasNext()) {
                Integer num = (Integer) it2.next();
                if (num == null) {
                    lNd998wIqeJCB.eImdmIyv(i11);
                } else {
                    lNd998wIqeJCB.sMxPLer(i11, num.intValue());
                }
                i11++;
            }
            lNd998wIqeJCB.iQJlO();
            return null;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public final void __fetchRelationshipcontactsPhonesAscomPaytmContactsSdkModelsContactPhone(final AAnYcst aAnYcst, Jg4Z0Io9 jg4Z0Io9) {
        if (jg4Z0Io9.osx7Pl0E()) {
            return;
        }
        if (jg4Z0Io9.mTWLV() > 999) {
            androidx.room.util.HicDZW.eLbhX59K(jg4Z0Io9, true, new Function1() { // from class: S4.GU39Hcg
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return this.njNibPNp.lambda$__fetchRelationshipcontactsPhonesAscomPaytmContactsSdkModelsContactPhone$27(aAnYcst, (androidx.collection.Jg4Z0Io9) obj);
                }
            });
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SELECT `id`,`contact_id`,`phone`,`sanitisedNumber`,`isPrimary`,`profileSynced`,`hasWhatsapp` FROM `contacts_phones` WHERE `contact_id` IN (");
        Gyx10a.eszJ2B0a(sb2, jg4Z0Io9.mTWLV());
        sb2.append(")");
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB(sb2.toString());
        int i10 = 1;
        for (int i11 = 0; i11 < jg4Z0Io9.mTWLV(); i11++) {
            lNd998wIqeJCB.sMxPLer(i10, jg4Z0Io9.oZ7qYn(i11));
            i10++;
        }
        try {
            int iELbhX59K = VVpVRy.eLbhX59K(lNd998wIqeJCB, PaytmDbTables$ContactLogColumns.CONTACT_ID);
            if (iELbhX59K == -1) {
                return;
            }
            while (lNd998wIqeJCB.iQJlO()) {
                ArrayList arrayList = (ArrayList) jg4Z0Io9.zDWsfFRp(lNd998wIqeJCB.getLong(iELbhX59K));
                if (arrayList != null) {
                    arrayList.add(new ContactPhone((int) lNd998wIqeJCB.getLong(0), (int) lNd998wIqeJCB.getLong(1), lNd998wIqeJCB.isNull(2) ? null : lNd998wIqeJCB.xtQACAHT(2), lNd998wIqeJCB.isNull(3) ? null : lNd998wIqeJCB.xtQACAHT(3), ((int) lNd998wIqeJCB.getLong(4)) != 0, (int) lNd998wIqeJCB.getLong(5), (int) lNd998wIqeJCB.getLong(6)));
                }
            }
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    @Override // com.paytm.contactsSdk.database.daos.ContactsDao
    public final void deleteContacts(final List list) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Delete From contacts WHERE id in (");
        Gyx10a.eszJ2B0a(sb2, list.size());
        sb2.append(")");
        final String string = sb2.toString();
        androidx.room.util.AAnYcst.zDWsfFRp(this.__db, false, true, new Function1() { // from class: S4.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContactsDao_Impl.lambda$deleteContacts$19(string, list, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // com.paytm.contactsSdk.database.daos.ContactsDao
    public final void deleteContactsTable() {
        androidx.room.util.AAnYcst.zDWsfFRp(this.__db, false, true, new Function1() { // from class: S4.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContactsDao_Impl.lambda$deleteContactsTable$18((subv8.AAnYcst) obj);
            }
        });
    }

    @Override // com.paytm.contactsSdk.database.daos.ContactsDao
    public final List getContactIds(final int i10, final int i11) {
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.__db, true, false, new Function1() { // from class: S4.AXWzg4r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContactsDao_Impl.lambda$getContactIds$9(i10, i11, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // com.paytm.contactsSdk.database.daos.ContactsDao
    public final List getContactWithEnrichmentData(MY3jR mY3jR) {
        final CWlPQz9u cWlPQz9uUTIfLNK0 = FsJiNjAN.zPJpxWz(mY3jR).uTIfLNK0();
        final String strZDWsfFRp = cWlPQz9uUTIfLNK0.zDWsfFRp();
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.__db, true, false, new Function1() { // from class: S4.Bv3FS
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContactsDao_Impl.lambda$getContactWithEnrichmentData$23(strZDWsfFRp, cWlPQz9uUTIfLNK0, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // com.paytm.contactsSdk.database.daos.ContactsDao
    public final List getContacts() {
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.__db, true, false, new Function1() { // from class: S4.JmXmcSi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContactsDao_Impl.lambda$getContacts$2((subv8.AAnYcst) obj);
            }
        });
    }

    @Override // com.paytm.contactsSdk.database.daos.ContactsDao
    public final List getContactsByPhoneNumbers(MY3jR mY3jR) {
        final CWlPQz9u cWlPQz9uUTIfLNK0 = FsJiNjAN.zPJpxWz(mY3jR).uTIfLNK0();
        final String strZDWsfFRp = cWlPQz9uUTIfLNK0.zDWsfFRp();
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.__db, true, false, new Function1() { // from class: S4.W7Cnq5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContactsDao_Impl.lambda$getContactsByPhoneNumbers$26(strZDWsfFRp, cWlPQz9uUTIfLNK0, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // com.paytm.contactsSdk.database.daos.ContactsDao
    public final long getContactsCount() {
        return ((Long) androidx.room.util.AAnYcst.zDWsfFRp(this.__db, true, false, new Function1() { // from class: S4.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContactsDao_Impl.lambda$getContactsCount$6((subv8.AAnYcst) obj);
            }
        })).longValue();
    }

    @Override // com.paytm.contactsSdk.database.daos.ContactsDao
    public final List getContactsWithPhones() {
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.__db, true, true, new Function1() { // from class: S4.NUIvmoc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.lambda$getContactsWithPhones$10((subv8.AAnYcst) obj);
            }
        });
    }

    @Override // com.paytm.contactsSdk.database.daos.ContactsDao
    public final int getStarredCount() {
        return ((Integer) androidx.room.util.AAnYcst.zDWsfFRp(this.__db, true, false, new Function1() { // from class: S4.U080F
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContactsDao_Impl.lambda$getStarredCount$14((subv8.AAnYcst) obj);
            }
        })).intValue();
    }

    @Override // com.paytm.contactsSdk.database.daos.ContactsDao
    public final long[] insertContacts(final ArrayList arrayList) {
        arrayList.getClass();
        return (long[]) androidx.room.util.AAnYcst.zDWsfFRp(this.__db, false, true, new Function1() { // from class: S4.Jg4Z0Io9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.lambda$insertContacts$0(arrayList, (subv8.AAnYcst) obj);
            }
        });
    }

    public final /* synthetic */ Unit lambda$__fetchRelationshipcontactsPhonesAscomPaytmContactsSdkModelsContactPhone$27(AAnYcst aAnYcst, Jg4Z0Io9 jg4Z0Io9) {
        __fetchRelationshipcontactsPhonesAscomPaytmContactsSdkModelsContactPhone(aAnYcst, jg4Z0Io9);
        return Unit.INSTANCE;
    }

    public final /* synthetic */ List lambda$getContacts$4(int i10, int i11, AAnYcst aAnYcst) throws Throwable {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM contacts WHERE syncType = ? LIMIT ?");
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            lNd998wIqeJCB.sMxPLer(2, i11);
            int iZDWsfFRp = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "id");
            int iZDWsfFRp2 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "name");
            int iZDWsfFRp3 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "starred");
            int iZDWsfFRp4 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "syncType");
            int iZDWsfFRp5 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "initials");
            int iZDWsfFRp6 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "nameBgColor");
            int iZDWsfFRp7 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "photoUri");
            Jg4Z0Io9 jg4Z0Io9 = new Jg4Z0Io9();
            while (lNd998wIqeJCB.iQJlO()) {
                long j10 = lNd998wIqeJCB.getLong(iZDWsfFRp);
                if (!jg4Z0Io9.eLbhX59K(j10)) {
                    jg4Z0Io9.rjljd6i(j10, new ArrayList());
                }
            }
            lNd998wIqeJCB.reset();
            try {
                __fetchRelationshipcontactsPhonesAscomPaytmContactsSdkModelsContactPhone(aAnYcst, jg4Z0Io9);
                ArrayList arrayList = new ArrayList();
                while (lNd998wIqeJCB.iQJlO()) {
                    arrayList.add(new ContactWithPhones(new Contact((int) lNd998wIqeJCB.getLong(iZDWsfFRp), lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2), (int) lNd998wIqeJCB.getLong(iZDWsfFRp3), (int) lNd998wIqeJCB.getLong(iZDWsfFRp4), lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5), lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6), lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7)), (ArrayList) jg4Z0Io9.zDWsfFRp(lNd998wIqeJCB.getLong(iZDWsfFRp))));
                }
                lNd998wIqeJCB.close();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                lNd998wIqeJCB.close();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final /* synthetic */ List lambda$getContactsWithPhones$10(AAnYcst aAnYcst) throws Throwable {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM contacts");
        try {
            int iZDWsfFRp = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "id");
            int iZDWsfFRp2 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "name");
            int iZDWsfFRp3 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "starred");
            int iZDWsfFRp4 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "syncType");
            int iZDWsfFRp5 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "initials");
            int iZDWsfFRp6 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "nameBgColor");
            int iZDWsfFRp7 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "photoUri");
            Jg4Z0Io9 jg4Z0Io9 = new Jg4Z0Io9();
            while (lNd998wIqeJCB.iQJlO()) {
                long j10 = lNd998wIqeJCB.getLong(iZDWsfFRp);
                if (!jg4Z0Io9.eLbhX59K(j10)) {
                    jg4Z0Io9.rjljd6i(j10, new ArrayList());
                }
            }
            lNd998wIqeJCB.reset();
            try {
                __fetchRelationshipcontactsPhonesAscomPaytmContactsSdkModelsContactPhone(aAnYcst, jg4Z0Io9);
                ArrayList arrayList = new ArrayList();
                while (lNd998wIqeJCB.iQJlO()) {
                    arrayList.add(new ContactWithPhones(new Contact((int) lNd998wIqeJCB.getLong(iZDWsfFRp), lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2), (int) lNd998wIqeJCB.getLong(iZDWsfFRp3), (int) lNd998wIqeJCB.getLong(iZDWsfFRp4), lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5), lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6), lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7)), (ArrayList) jg4Z0Io9.zDWsfFRp(lNd998wIqeJCB.getLong(iZDWsfFRp))));
                }
                lNd998wIqeJCB.close();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                lNd998wIqeJCB.close();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final /* synthetic */ long[] lambda$insertContacts$0(List list, AAnYcst aAnYcst) {
        return insertAndReturnIdsArray(aAnYcst, list);
    }

    public final /* synthetic */ Integer lambda$updateContacts$1(List list, AAnYcst aAnYcst) {
        return Integer.valueOf(handleMultiple(aAnYcst, list));
    }

    @Override // com.paytm.contactsSdk.database.daos.ContactsDao
    public final void setColor(final String str, final String str2) {
        androidx.room.util.AAnYcst.zDWsfFRp(this.__db, false, true, new Function1() { // from class: S4.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContactsDao_Impl.lambda$setColor$16(str, str2, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // com.paytm.contactsSdk.database.daos.ContactsDao
    public final void setInitials(final String str, final String str2) {
        androidx.room.util.AAnYcst.zDWsfFRp(this.__db, false, true, new Function1() { // from class: S4.Gyx10a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContactsDao_Impl.lambda$setInitials$15(str, str2, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // com.paytm.contactsSdk.database.daos.ContactsDao
    public final kotlinx.coroutines.flow.HicDZW subscribeAllContactWithEnrichmentData(MY3jR mY3jR) {
        final CWlPQz9u cWlPQz9uUTIfLNK0 = FsJiNjAN.zPJpxWz(mY3jR).uTIfLNK0();
        final String strZDWsfFRp = cWlPQz9uUTIfLNK0.zDWsfFRp();
        return androidx.room.coroutines.JQAVH.eszJ2B0a(this.__db, false, new String[]{"contacts", "contacts_phones", "enrichment_data"}, new Function1() { // from class: S4.Lx1jI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContactsDao_Impl.lambda$subscribeAllContactWithEnrichmentData$25(strZDWsfFRp, cWlPQz9uUTIfLNK0, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // com.paytm.contactsSdk.database.daos.ContactsDao
    public final kotlinx.coroutines.flow.HicDZW subscribeContactWithEnrichmentData(MY3jR mY3jR) {
        final CWlPQz9u cWlPQz9uUTIfLNK0 = FsJiNjAN.zPJpxWz(mY3jR).uTIfLNK0();
        final String strZDWsfFRp = cWlPQz9uUTIfLNK0.zDWsfFRp();
        return androidx.room.coroutines.JQAVH.eszJ2B0a(this.__db, false, new String[]{"contacts", "contacts_phones", "enrichment_data"}, new Function1() { // from class: S4.SFMiYa
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContactsDao_Impl.lambda$subscribeContactWithEnrichmentData$24(strZDWsfFRp, cWlPQz9uUTIfLNK0, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // com.paytm.contactsSdk.database.daos.ContactsDao
    public final void updateAllContactsSyncType(final int i10) {
        androidx.room.util.AAnYcst.zDWsfFRp(this.__db, false, true, new Function1() { // from class: S4.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContactsDao_Impl.lambda$updateAllContactsSyncType$20(i10, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // com.paytm.contactsSdk.database.daos.ContactsDao
    public final void updateContactPhotoURI(final String str, final int i10) {
        androidx.room.util.AAnYcst.zDWsfFRp(this.__db, false, true, new Function1() { // from class: S4.VVpVRy
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContactsDao_Impl.lambda$updateContactPhotoURI$17(str, i10, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // com.paytm.contactsSdk.database.daos.ContactsDao
    public final void updateContactSyncType(final int i10, final List list) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Update contacts set  syncType = ? where id In (");
        Gyx10a.eszJ2B0a(sb2, list.size());
        sb2.append(")");
        final String string = sb2.toString();
        androidx.room.util.AAnYcst.zDWsfFRp(this.__db, false, true, new Function1() { // from class: S4.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContactsDao_Impl.lambda$updateContactSyncType$22(string, i10, list, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // com.paytm.contactsSdk.database.daos.ContactsDao
    public final int updateContacts(final ArrayList arrayList) {
        arrayList.getClass();
        return ((Integer) androidx.room.util.AAnYcst.zDWsfFRp(this.__db, false, true, new Function1() { // from class: S4.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.lambda$updateContacts$1(arrayList, (subv8.AAnYcst) obj);
            }
        })).intValue();
    }

    public static /* synthetic */ List lambda$getContactWithEnrichmentData$23(String str, CWlPQz9u cWlPQz9u, AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB(str);
        try {
            cWlPQz9u.eLbhX59K().invoke(lNd998wIqeJCB);
            int iELbhX59K = VVpVRy.eLbhX59K(lNd998wIqeJCB, "id");
            int iELbhX59K2 = VVpVRy.eLbhX59K(lNd998wIqeJCB, "name");
            int iELbhX59K3 = VVpVRy.eLbhX59K(lNd998wIqeJCB, "starred");
            int iELbhX59K4 = VVpVRy.eLbhX59K(lNd998wIqeJCB, "hasWhatsapp");
            int iELbhX59K5 = VVpVRy.eLbhX59K(lNd998wIqeJCB, HicDZW.KEY_PHONE);
            int iELbhX59K6 = VVpVRy.eLbhX59K(lNd998wIqeJCB, "sanitisedNumber");
            int iELbhX59K7 = VVpVRy.eLbhX59K(lNd998wIqeJCB, pJAFbdR.tksvyU);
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

    @Override // com.paytm.contactsSdk.database.daos.ContactsDao
    public final List getContacts(final int i10, final int i11) {
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.__db, true, false, new Function1() { // from class: S4.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.lambda$getContacts$4(i10, i11, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // com.paytm.contactsSdk.database.daos.ContactsDao
    public final long getContactsCount(final int i10) {
        return ((Long) androidx.room.util.AAnYcst.zDWsfFRp(this.__db, true, false, new Function1() { // from class: S4.O5Z56VT6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContactsDao_Impl.lambda$getContactsCount$7(i10, (subv8.AAnYcst) obj);
            }
        })).longValue();
    }

    @Override // com.paytm.contactsSdk.database.daos.ContactsDao
    public final List getContacts(final List list) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SELECT contacts.id, name,contacts.starred,contacts_phones.hasWhatsapp, phone,sanitisedNumber,contacts.nameBgColor,contacts.initials,photoUri,featureJson FROM contacts INNER JOIN contacts_phones ON contacts.id == contacts_phones.contact_id LEFT JOIN enrichment_data on phoneNumber == phone WHERE contacts.id IN (");
        Gyx10a.eszJ2B0a(sb2, list.size());
        sb2.append(")");
        final String string = sb2.toString();
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.__db, true, false, new Function1() { // from class: S4.VI3TfJlk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContactsDao_Impl.lambda$getContacts$5(string, list, (subv8.AAnYcst) obj);
            }
        });
    }
}
