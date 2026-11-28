package com.paytmbank.contactDiscovery;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p072c8.IvVqPzQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public interface RFQ3AA8 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static void aXYSYCVY(RFQ3AA8 rfq3aa8, VVpVRy.AAnYcst data) {
            Intrinsics.checkNotNullParameter(data, "data");
            Iterator it2 = data.aXYSYCVY().iterator();
            while (it2.hasNext()) {
                rfq3aa8.a((String) it2.next());
            }
            Iterator it3 = data.aXYSYCVY().iterator();
            while (it3.hasNext()) {
                rfq3aa8.b((String) it3.next());
            }
            Iterator it4 = data.ivfTYNl().iterator();
            Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
            while (it4.hasNext()) {
                Object next = it4.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                rfq3aa8.ivfTYNl((IvVqPzQ) next);
            }
            rfq3aa8.aXYSYCVY(new ArrayList(data.zDWsfFRp()));
            LinkedHashSet linkedHashSetELbhX59K = data.eLbhX59K();
            if (linkedHashSetELbhX59K != null && !linkedHashSetELbhX59K.isEmpty()) {
                rfq3aa8.eszJ2B0a(new ArrayList(data.eLbhX59K()));
            }
            data.eszJ2B0a();
        }

        public static void eszJ2B0a(RFQ3AA8 rfq3aa8, VVpVRy.MY3jR dbAddPhoneBook) {
            Intrinsics.checkNotNullParameter(dbAddPhoneBook, "dbAddPhoneBook");
            rfq3aa8.osx7Pl0E(dbAddPhoneBook.eLbhX59K());
            rfq3aa8.aXYSYCVY(new ArrayList(dbAddPhoneBook.aXYSYCVY()));
            HashSet hashSetEszJ2B0a = dbAddPhoneBook.eszJ2B0a();
            if (hashSetEszJ2B0a == null || hashSetEszJ2B0a.isEmpty()) {
                return;
            }
            rfq3aa8.eszJ2B0a(new ArrayList(dbAddPhoneBook.eszJ2B0a()));
        }
    }

    void a(String str);

    void aXYSYCVY(List list);

    void b(String str);

    void eLbhX59K(VVpVRy.AAnYcst aAnYcst);

    void eszJ2B0a(List list);

    void ivfTYNl(IvVqPzQ ivVqPzQ);

    void osx7Pl0E(IvVqPzQ ivVqPzQ);

    void zDWsfFRp(VVpVRy.MY3jR mY3jR);
}
