package com.paytmbank.contactDiscovery;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.ContactsContract;
import android.text.TextUtils;
import com.paytmbank.contactDiscovery.VVpVRy;
import com.paytmbank.contactDiscovery.contact.communicator.ContactCommManager;
import com.paytmbank.contactDiscovery.contact.communicator.ContactInterface;
import com.paytmbank.contactDiscovery.contacts.db.PBContactDatabase;
import com.paytmbank.walletnew.utilitycommon.common.model.ContactDetail;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.TreeSet;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.scanner.database.PaytmDbTables$ContactLogColumns;
import p072c8.ANdw3bYe;
import p072c8.AjKBk;
import p072c8.CWlPQz9u;
import p072c8.EfnyevO;
import p072c8.FOuNY;
import p072c8.IDClkQ0;
import p072c8.IvVqPzQ;
import p072c8.PxxW8Q1;
import p072c8.QeEV5ji;
import p072c8.RNKsLmd;
import p072c8.SvaBAkIt;
import p072c8.TPlO3;
import p072c8.Wl27nX2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class VVpVRy {
    public static Comparator dUI84;
    public static final ArrayList eLbhX59K;
    public static boolean ivfTYNl;
    public static Comparator oZ7qYn;
    public static HashMap osx7Pl0E;
    public static final QChIE25g rjljd6i;
    public static int zDWsfFRp;
    public static Pair[] zPJpxWz;
    public static final VVpVRy eszJ2B0a = new VVpVRy();
    public static final String[] aXYSYCVY = {PaytmDbTables$ContactLogColumns.CONTACT_ID, "has_phone_number", "display_name", "data1", "version", "photo_uri"};

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public LinkedHashSet aXYSYCVY;
        public LinkedHashSet eLbhX59K;
        public LinkedHashSet eszJ2B0a;
        public List zDWsfFRp;

        public AAnYcst(LinkedHashSet payee, LinkedHashSet metaList, LinkedHashSet instrumentList, List deletedId, RNKsLmd rNKsLmd) {
            Intrinsics.checkNotNullParameter(payee, "payee");
            Intrinsics.checkNotNullParameter(metaList, "metaList");
            Intrinsics.checkNotNullParameter(instrumentList, "instrumentList");
            Intrinsics.checkNotNullParameter(deletedId, "deletedId");
            this.eszJ2B0a = payee;
            this.aXYSYCVY = metaList;
            this.eLbhX59K = instrumentList;
            this.zDWsfFRp = deletedId;
        }

        public final List aXYSYCVY() {
            return this.zDWsfFRp;
        }

        public final LinkedHashSet eLbhX59K() {
            return this.eLbhX59K;
        }

        public final RNKsLmd eszJ2B0a() {
            return null;
        }

        public final LinkedHashSet ivfTYNl() {
            return this.eszJ2B0a;
        }

        public final LinkedHashSet zDWsfFRp() {
            return this.aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1813a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Context f1814b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ List f1815c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(Context context, List list, Continuation continuation) {
            super(2, continuation);
            this.f1814b = context;
            this.f1815c = list;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new LNd998w(this.f1814b, this.f1815c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.f1813a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ANdw3bYe aNdw3bYeMK94T = PBContactDatabase.INSTANCE.eLbhX59K(this.f1814b).mK94T();
                List list = this.f1815c;
                this.f1813a = 1;
                if (aNdw3bYeMK94T.aXYSYCVY(list, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public HashSet aXYSYCVY;
        public int eLbhX59K;
        public IvVqPzQ eszJ2B0a;
        public HashSet zDWsfFRp;

        public MY3jR(IvVqPzQ payee, HashSet metaList, int i10, HashSet hashSet) {
            Intrinsics.checkNotNullParameter(payee, "payee");
            Intrinsics.checkNotNullParameter(metaList, "metaList");
            this.eszJ2B0a = payee;
            this.aXYSYCVY = metaList;
            this.eLbhX59K = i10;
            this.zDWsfFRp = hashSet;
        }

        public final HashSet aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final IvVqPzQ eLbhX59K() {
            return this.eszJ2B0a;
        }

        public final HashSet eszJ2B0a() {
            return this.zDWsfFRp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends AbstractCoroutineContextElement implements QChIE25g {
        public N1vNRFSd(QChIE25g.MY3jR mY3jR) {
            super(mY3jR);
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
            Objects.toString(th2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1816a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Context f1817b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Context context, Continuation continuation) {
            super(2, continuation);
            this.f1817b = context;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new RFQ3AA8(this.f1817b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f1816a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return PBContactDatabase.INSTANCE.eLbhX59K(this.f1817b).mK94T().a();
        }
    }

    static {
        ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf("#2cce86", "#6c7cff", "#ffa400", "#b069ec", "#40cdd8", "#fd5c7f", "#f2c110", "#f36bb4", "#3ab6f4", "#a6b7be");
        eLbhX59K = arrayListArrayListOf;
        zDWsfFRp = arrayListArrayListOf.size();
        osx7Pl0E = new HashMap();
        dUI84 = new Comparator() { // from class: c8.ANa7XE
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return VVpVRy.aXYSYCVY((ContactDetail) obj, (ContactDetail) obj2);
            }
        };
        oZ7qYn = new Comparator() { // from class: c8.CpUzy
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return VVpVRy.eszJ2B0a((IvVqPzQ) obj, (IvVqPzQ) obj2);
            }
        };
        rjljd6i = new N1vNRFSd(QChIE25g.mK94T);
        zPJpxWz = new Pair[]{new Pair("avatar_teal_300", "#FF56CCDE"), new Pair("avatar_teal_500", "#FF29B7CF"), new Pair("avatar_teal_700", "#FF2192A3"), new Pair("avatar_teal_900", "#FF145C60"), new Pair("avatar_green_200", "#FF9AD6AE"), new Pair("avatar_green_400", "#FF4FBA77"), new Pair("avatar_green_600", "#FF1F9F55"), new Pair("avatar_green_800", "#FF097C3E"), new Pair("avatar_gold_yellow_200", "#FFE5C97C"), new Pair("avatar_gold_yellow_400", "#FFD6A71D"), new Pair("avatar_gold_yellow_600", "#FFCF8E00"), new Pair("avatar_gold_yellow_800", "#FFCD6D00"), new Pair("avatar_gold_yellow_900", "#FFCB4F00"), new Pair("avatar_yellow_600", "#FFFED533"), new Pair("avatar_yellow_800", "#FFF9A525"), new Pair("avatar_yellow_900", "#FFF57C19"), new Pair("avatar_pink_200", "#FFF495E3"), new Pair("avatar_pink_400", "#FFE13FC9"), new Pair("avatar_pink_600", "#FFC800B8"), new Pair("avatar_pink_900", "#FF8300A0"), new Pair("avatar_red_200", "#FFEC9C9D"), new Pair("avatar_red_400", "#FFEB5757"), new Pair("avatar_red_600", "#FFE13F3D"), new Pair("avatar_red_800", "#FFC22F30"), new Pair("avatar_maroon_300", "#FFE46A93"), new Pair("avatar_maroon_500", "#FFDA3A67"), new Pair("avatar_maroon_700", "#FFB3325D"), new Pair("avatar_maroon_900", "#FF77284D"), new Pair("avatar_dark_blue_200", "#FF99A4C2"), new Pair("avatar_dark_blue_400", "#FF556698"), new Pair("avatar_dark_blue_600", "#FF314680"), new Pair("avatar_dark_blue_800", "#FF223368"), new Pair("avatar_blue_200", "#FF91C7FF"), new Pair("avatar_blue_400", "#FF45A0FE"), new Pair("avatar_blue_600", "#FF2F81ED"), new Pair("avatar_blue_800", "#FF2C5EC7")};
    }

    public static final int aXYSYCVY(ContactDetail contactDetail, ContactDetail contactDetail2) {
        boolean zIsLetter;
        boolean zIsLetter2 = false;
        if (TextUtils.isEmpty(contactDetail.getContactName())) {
            zIsLetter = false;
        } else {
            String contactName = contactDetail.getContactName();
            Intrinsics.checkNotNull(contactName);
            zIsLetter = Character.isLetter(contactName.charAt(0));
        }
        if (!TextUtils.isEmpty(contactDetail2.getContactName())) {
            String contactName2 = contactDetail2.getContactName();
            Intrinsics.checkNotNull(contactName2);
            zIsLetter2 = Character.isLetter(contactName2.charAt(0));
        }
        if (!(zIsLetter && zIsLetter2) && (zIsLetter || zIsLetter2)) {
            return zIsLetter ? -1 : 1;
        }
        String contactName3 = contactDetail.getContactName();
        Intrinsics.checkNotNull(contactName3);
        String contactName4 = contactDetail2.getContactName();
        Intrinsics.checkNotNull(contactName4);
        return StringsKt.compareTo(contactName3, contactName4, true);
    }

    public static /* synthetic */ void bsO5Vo(VVpVRy vVpVRy, Context context, HashSet hashSet, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z11 = false;
        }
        vVpVRy.n84TFkA9(context, hashSet, z10, z11);
    }

    public static final int eszJ2B0a(IvVqPzQ ivVqPzQ, IvVqPzQ ivVqPzQ2) {
        return Intrinsics.compare(Integer.parseInt(ivVqPzQ.c()), Integer.parseInt(ivVqPzQ2.c()));
    }

    public static /* synthetic */ LinkedHashSet uYRSwDm(VVpVRy vVpVRy, Context context, int i10, int i11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            i11 = -1;
        }
        return vVpVRy.qLLw0g(context, i10, i11);
    }

    public final void c1pvtY(ContactDetail contactDetail, String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            contactDetail.setDisplayImageUrl(str);
            contactDetail.setImageSource(ContactDetail.ImageSource.OAUTH);
        } else {
            if (str2 == null || StringsKt.isBlank(str2)) {
                return;
            }
            contactDetail.setDisplayImageUrl(str2);
            contactDetail.setImageSource(ContactDetail.ImageSource.PHONEBOOK);
        }
    }

    public final ArrayList dUI84(int i10, Context context, ArrayList phoneList) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(phoneList, "phoneList");
        if (!phoneList.isEmpty()) {
            SvaBAkIt svaBAkIt = new SvaBAkIt();
            if (i10 != O5Z56VT6.LNd998w.CONTACT_ONLY_WITH_RESULT.b()) {
                if (i10 == O5Z56VT6.LNd998w.PAY.b()) {
                    svaBAkIt.a(context.getString(CWlPQz9u.bank_contact_scan_header));
                } else if (i10 != O5Z56VT6.LNd998w.MONEY_TRANSFER_GROUPED_SEARCH.b()) {
                    svaBAkIt.a(context.getString(CWlPQz9u.bank_contact_to_scan_search_contact_label));
                }
                svaBAkIt.a(3);
                phoneList.add(0, svaBAkIt);
            }
        }
        return phoneList;
    }

    public final long eImdmIyv(String str) {
        int length = str.length();
        long jCharAt = 5381;
        for (int i10 = 0; i10 < length; i10++) {
            jCharAt = ((long) str.charAt(i10)) + (jCharAt << 5) + jCharAt;
        }
        return jCharAt;
    }

    public final Object eLbhX59K(Context context, List list, Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new LNd998w(context, list, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final void eTQUrp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        System.currentTimeMillis();
        LinkedHashSet linkedHashSetQ1ORKN = q1ORKN(context, true, false);
        System.currentTimeMillis();
        System.currentTimeMillis();
        if (linkedHashSetQ1ORKN != null && !linkedHashSetQ1ORKN.isEmpty()) {
            n84TFkA9(context, linkedHashSetQ1ORKN, true, true);
        }
        System.currentTimeMillis();
    }

    public final void gA0EO(Context context, HashSet hashSet) {
        HashSet hashSet2 = new HashSet();
        Iterator it2 = hashSet.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            List listYxejkub = yxejkub(context, ((IvVqPzQ) next).c(), false);
            if (listYxejkub != null) {
                hashSet2.addAll(listYxejkub);
            }
        }
        if (hashSet2.isEmpty()) {
            return;
        }
        bsO5Vo(this, context, hashSet2, false, false, 8, null);
    }

    public final Object ivfTYNl(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return zPJpxWz[(int) (Math.abs(eImdmIyv(str)) % ((long) zPJpxWz.length))].getSecond();
    }

    public final QChIE25g jAM6dcNA() {
        return rjljd6i;
    }

    public final void jdF33N(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        TreeSet treeSet = new TreeSet(oZ7qYn);
        List listA = PBContactDatabase.INSTANCE.eLbhX59K(context).sMxPLer().a(O5Z56VT6.AAnYcst.PHONEBOOK.b());
        if (listA != null) {
            treeSet.addAll(new ArrayList(listA));
        }
        if (treeSet.isEmpty()) {
            eTQUrp(context);
            return;
        }
        System.currentTimeMillis();
        LinkedHashSet linkedHashSetZPJpxWz = zPJpxWz(context);
        System.currentTimeMillis();
        if (linkedHashSetZPJpxWz == null || linkedHashSetZPJpxWz.isEmpty()) {
            return;
        }
        System.currentTimeMillis();
        Triple tripleRJCQt16 = rJCQt16(linkedHashSetZPJpxWz, new LinkedHashSet(treeSet));
        System.currentTimeMillis();
        System.currentTimeMillis();
        if (!ivfTYNl) {
            Collection collection = (Collection) tripleRJCQt16.getFirst();
            ivfTYNl = !(collection == null || collection.isEmpty());
        }
        nyeBEo(context, (HashSet) tripleRJCQt16.getFirst());
        System.currentTimeMillis();
        System.currentTimeMillis();
        if (!ivfTYNl) {
            Collection collection2 = (Collection) tripleRJCQt16.getSecond();
            ivfTYNl = !(collection2 == null || collection2.isEmpty());
        }
        oyaOvpOs(context, (HashSet) tripleRJCQt16.getSecond());
        System.currentTimeMillis();
        System.currentTimeMillis();
        if (!ivfTYNl) {
            Collection collection3 = (Collection) tripleRJCQt16.getThird();
            ivfTYNl = !(collection3 == null || collection3.isEmpty());
        }
        gA0EO(context, (HashSet) tripleRJCQt16.getThird());
        System.currentTimeMillis();
    }

    public final HashMap mK94T() {
        return osx7Pl0E;
    }

    public final Pair mTWLV(ContactDetail contactDetail, boolean z10) {
        Context context;
        Context context2;
        Context context3;
        Context context4;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        HashSet<String> allPhoneNumberList = contactDetail.getAllPhoneNumberList();
        List<Wl27nX2> listA = null;
        if (allPhoneNumberList == null || allPhoneNumberList.isEmpty()) {
            String primaryPhoneNumber = contactDetail.getPrimaryPhoneNumber();
            if (primaryPhoneNumber != null) {
                if (z10) {
                    String contactId = contactDetail.getContactId();
                    if (contactId != null) {
                        linkedHashSet.add(new FOuNY(0L, contactId, contactDetail.getContactId() + contactDetail.getPrimaryPhoneNumber(), contactDetail.getPrimaryPhoneNumber(), contactDetail.getContactName(), contactDetail.getContactNickName(), contactDetail.getImageUrl(), contactDetail.getLocalImageUrl(), contactDetail.getContactType(), contactDetail.getContactStatus(), true, Boolean.FALSE, contactDetail.getContactNewAddedTimeLocal(), contactDetail.getContactNewTime(), Integer.valueOf(!contactDetail.getIsPaytmUser() ? 1 : 0), null, 1, null));
                    }
                } else {
                    ContactInterface contactInterfaceAXYSYCVY = PxxW8Q1.aXYSYCVY();
                    List listB = (contactInterfaceAXYSYCVY == null || (context2 = contactInterfaceAXYSYCVY.getContext()) == null) ? null : PBContactDatabase.INSTANCE.eLbhX59K(context2).c1pvtY().b(primaryPhoneNumber);
                    if (listB == null || listB.isEmpty()) {
                        String contactId2 = contactDetail.getContactId();
                        if (contactId2 != null) {
                            linkedHashSet.add(new FOuNY(0L, contactId2, contactDetail.getContactId() + contactDetail.getPrimaryPhoneNumber(), contactDetail.getPrimaryPhoneNumber(), contactDetail.getContactName(), contactDetail.getContactNickName(), contactDetail.getImageUrl(), contactDetail.getLocalImageUrl(), contactDetail.getContactType(), contactDetail.getContactStatus(), true, Boolean.FALSE, contactDetail.getContactNewAddedTimeLocal(), contactDetail.getContactNewTime(), Integer.valueOf(!contactDetail.getIsPaytmUser() ? 1 : 0), null, 1, null));
                        }
                    } else {
                        Object obj = listB.get(0);
                        String contactId3 = contactDetail.getContactId();
                        if (contactId3 != null) {
                            FOuNY fOuNY = (FOuNY) obj;
                            linkedHashSet.add(new FOuNY(0L, contactId3, contactDetail.getContactId() + contactDetail.getPrimaryPhoneNumber(), contactDetail.getPrimaryPhoneNumber(), contactDetail.getContactName(), fOuNY.i(), fOuNY.c(), contactDetail.getLocalImageUrl(), contactDetail.getContactType(), fOuNY.m(), true, Boolean.FALSE, fOuNY.g(), fOuNY.h(), fOuNY.d(), fOuNY.a(), 1, null));
                        }
                        String strK = ((FOuNY) obj).k();
                        if (strK != null) {
                            ContactInterface contactInterfaceAXYSYCVY2 = PxxW8Q1.aXYSYCVY();
                            if (contactInterfaceAXYSYCVY2 != null && (context = contactInterfaceAXYSYCVY2.getContext()) != null) {
                                listA = PBContactDatabase.INSTANCE.eLbhX59K(context).eImdmIyv().a(strK);
                            }
                            if (listA != null) {
                                for (Wl27nX2 wl27nX2 : listA) {
                                    wl27nX2.a(contactDetail.getContactId());
                                    wl27nX2.b(contactDetail.getContactId() + primaryPhoneNumber);
                                    linkedHashSet2.add(wl27nX2);
                                }
                            }
                        }
                    }
                }
            }
        } else {
            HashSet<String> allPhoneNumberList2 = contactDetail.getAllPhoneNumberList();
            if (allPhoneNumberList2 != null) {
                Iterator<String> it2 = allPhoneNumberList2.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    String next = it2.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    String str = next;
                    if (z10) {
                        String contactId4 = contactDetail.getContactId();
                        if (contactId4 != null) {
                            linkedHashSet.add(new FOuNY(0L, contactId4, contactDetail.getContactId() + str, str, contactDetail.getContactName(), contactDetail.getContactNickName(), contactDetail.getImageUrl(), contactDetail.getLocalImageUrl(), contactDetail.getContactType(), contactDetail.getContactStatus(), true, Boolean.FALSE, contactDetail.getContactNewAddedTimeLocal(), contactDetail.getContactNewTime(), Integer.valueOf(!contactDetail.getIsPaytmUser() ? 1 : 0), null, 1, null));
                        }
                    } else {
                        ContactInterface contactInterfaceAXYSYCVY3 = PxxW8Q1.aXYSYCVY();
                        List listB2 = (contactInterfaceAXYSYCVY3 == null || (context4 = contactInterfaceAXYSYCVY3.getContext()) == null) ? null : PBContactDatabase.INSTANCE.eLbhX59K(context4).c1pvtY().b(str);
                        if (listB2 == null || listB2.isEmpty()) {
                            String contactId5 = contactDetail.getContactId();
                            if (contactId5 != null) {
                                linkedHashSet.add(new FOuNY(0L, contactId5, contactDetail.getContactId() + str, str, contactDetail.getContactName(), contactDetail.getContactNickName(), contactDetail.getImageUrl(), contactDetail.getLocalImageUrl(), contactDetail.getContactType(), contactDetail.getContactStatus(), true, Boolean.FALSE, contactDetail.getContactNewAddedTimeLocal(), contactDetail.getContactNewTime(), Integer.valueOf(!contactDetail.getIsPaytmUser() ? 1 : 0), null, 1, null));
                            }
                        } else {
                            Object obj2 = listB2.get(0);
                            String contactId6 = contactDetail.getContactId();
                            if (contactId6 != null) {
                                FOuNY fOuNY2 = (FOuNY) obj2;
                                linkedHashSet.add(new FOuNY(0L, contactId6, contactDetail.getContactId() + str, str, contactDetail.getContactName(), fOuNY2.i(), fOuNY2.c(), contactDetail.getLocalImageUrl(), contactDetail.getContactType(), fOuNY2.m(), true, Boolean.FALSE, fOuNY2.g(), fOuNY2.h(), fOuNY2.d(), fOuNY2.a(), 1, null));
                            }
                            String strK2 = ((FOuNY) obj2).k();
                            if (strK2 != null) {
                                ContactInterface contactInterfaceAXYSYCVY4 = PxxW8Q1.aXYSYCVY();
                                List<Wl27nX2> listA2 = (contactInterfaceAXYSYCVY4 == null || (context3 = contactInterfaceAXYSYCVY4.getContext()) == null) ? null : PBContactDatabase.INSTANCE.eLbhX59K(context3).eImdmIyv().a(strK2);
                                if (listA2 != null) {
                                    for (Wl27nX2 wl27nX3 : listA2) {
                                        wl27nX3.a(contactDetail.getContactId());
                                        wl27nX3.b(contactDetail.getContactId() + str);
                                        linkedHashSet2.add(wl27nX3);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return new Pair(linkedHashSet, linkedHashSet2);
    }

    public final void n84TFkA9(Context context, HashSet hashSet, boolean z10, boolean z11) {
        IvVqPzQ ivVqPzQ;
        IvVqPzQ ivVqPzQ2;
        if (z10) {
            Iterator it2 = hashSet.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                Object next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                ContactDetail contactDetail = (ContactDetail) next;
                String contactId = contactDetail.getContactId();
                if (contactId != null) {
                    ivVqPzQ2 = new IvVqPzQ(0L, contactId, contactDetail.isDirty(), Boolean.FALSE, Integer.valueOf(contactDetail.getContactType()), contactDetail.getContactNewAddedTimeLocal(), contactDetail.getVersion(), 1, null);
                } else {
                    ivVqPzQ2 = null;
                }
                Pair pairMTWLV = mTWLV(contactDetail, z11);
                if (ivVqPzQ2 != null) {
                    PBContactDatabase.INSTANCE.eLbhX59K(context).n84TFkA9().zDWsfFRp(new MY3jR(ivVqPzQ2, (HashSet) pairMTWLV.getFirst(), contactDetail.getContactType(), (HashSet) pairMTWLV.getSecond()));
                }
            }
            return;
        }
        Iterator it3 = hashSet.iterator();
        Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
        while (it3.hasNext()) {
            Object next2 = it3.next();
            Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
            ContactDetail contactDetail2 = (ContactDetail) next2;
            ArrayList arrayList = new ArrayList();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            LinkedHashSet linkedHashSet3 = new LinkedHashSet();
            if (!TextUtils.isEmpty(contactDetail2.getContactId())) {
                String contactId2 = contactDetail2.getContactId();
                if (contactId2 != null) {
                    arrayList.add(contactId2);
                }
                String contactId3 = contactDetail2.getContactId();
                if (contactId3 != null) {
                    ivVqPzQ = new IvVqPzQ(0L, contactId3, contactDetail2.isDirty(), Boolean.FALSE, Integer.valueOf(contactDetail2.getContactType()), contactDetail2.getContactNewAddedTimeLocal(), contactDetail2.getVersion(), 1, null);
                } else {
                    ivVqPzQ = null;
                }
                if (ivVqPzQ != null) {
                    linkedHashSet.add(ivVqPzQ);
                }
                Pair pairMTWLV2 = mTWLV(contactDetail2, z11);
                linkedHashSet2.addAll((Collection) pairMTWLV2.getFirst());
                linkedHashSet3.addAll((Collection) pairMTWLV2.getSecond());
                PBContactDatabase.INSTANCE.eLbhX59K(context).n84TFkA9().eLbhX59K(new AAnYcst(linkedHashSet, linkedHashSet2, linkedHashSet3, arrayList, null));
            }
        }
    }

    public final void nyeBEo(Context context, HashSet hashSet) {
        int size = hashSet.size();
        if (size == 0) {
            return;
        }
        double dCeil = Math.ceil(size / 100);
        if (dCeil == 0.0d) {
            dCeil = size;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = hashSet.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            arrayList.add(((IvVqPzQ) next).c());
        }
        while (((int) dCeil) != 0) {
            if (100 >= arrayList.size()) {
                List listSubList = new ArrayList(arrayList).subList(0, arrayList.size());
                Intrinsics.checkNotNullExpressionValue(listSubList, "subList(...)");
                arrayList.removeAll(listSubList);
                PBContactDatabase.Companion aAnYcst = PBContactDatabase.INSTANCE;
                aAnYcst.eLbhX59K(context).sMxPLer().dhljW(O5Z56VT6.AAnYcst.PHONEBOOK.b(), 1, listSubList);
                List<FOuNY> listEszJ2B0a = aAnYcst.eLbhX59K(context).c1pvtY().eszJ2B0a(listSubList);
                ArrayList arrayList2 = new ArrayList();
                if (listEszJ2B0a != null && !listEszJ2B0a.isEmpty()) {
                    for (FOuNY fOuNY : listEszJ2B0a) {
                        arrayList2.add(new TPlO3(0L, fOuNY.j(), Integer.valueOf(fOuNY.n()), fOuNY.l(), 1, null));
                    }
                }
                PBContactDatabase.Companion aAnYcst2 = PBContactDatabase.INSTANCE;
                aAnYcst2.eLbhX59K(context).bsO5Vo().aXYSYCVY(arrayList2);
                aAnYcst2.eLbhX59K(context).c1pvtY().aXYSYCVY(listSubList);
            } else {
                List listSubList2 = new ArrayList(arrayList).subList(0, 100);
                Intrinsics.checkNotNullExpressionValue(listSubList2, "subList(...)");
                arrayList.removeAll(listSubList2);
                PBContactDatabase.Companion aAnYcst3 = PBContactDatabase.INSTANCE;
                aAnYcst3.eLbhX59K(context).sMxPLer().dhljW(O5Z56VT6.AAnYcst.PHONEBOOK.b(), 1, listSubList2);
                List<FOuNY> listEszJ2B0a2 = aAnYcst3.eLbhX59K(context).c1pvtY().eszJ2B0a(listSubList2);
                ArrayList arrayList3 = new ArrayList();
                if (listEszJ2B0a2 != null && !listEszJ2B0a2.isEmpty()) {
                    for (FOuNY fOuNY2 : listEszJ2B0a2) {
                        arrayList3.add(new TPlO3(0L, fOuNY2.j(), Integer.valueOf(fOuNY2.n()), fOuNY2.l(), 1, null));
                    }
                }
                PBContactDatabase.Companion aAnYcst4 = PBContactDatabase.INSTANCE;
                aAnYcst4.eLbhX59K(context).bsO5Vo().aXYSYCVY(arrayList3);
                aAnYcst4.eLbhX59K(context).c1pvtY().aXYSYCVY(listSubList2);
            }
            dCeil -= 1.0d;
        }
    }

    public final ArrayList oZ7qYn(Context context, int i10, int i11, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        if (i10 == O5Z56VT6.AAnYcst.PAY_RECENTS_WITH_PHONEBOOK.b()) {
            ArrayList arrayListDUI84 = dUI84(i11, context, rjljd6i(context, i11, z10));
            if (arrayListDUI84 != null && !arrayListDUI84.isEmpty()) {
                arrayList.addAll(arrayListDUI84);
            }
        } else {
            ArrayList arrayListDUI85 = dUI84(i11, context, rjljd6i(context, i11, z10));
            if (arrayListDUI85 != null && !arrayListDUI85.isEmpty()) {
                arrayList.addAll(arrayListDUI85);
            }
        }
        return arrayList;
    }

    public final String osx7Pl0E(int i10) {
        Object obj = eLbhX59K.get(i10 % zDWsfFRp);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (String) obj;
    }

    public final void oyaOvpOs(Context context, HashSet hashSet) {
        HashSet hashSet2 = new HashSet();
        Iterator it2 = hashSet.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            List listYxejkub = yxejkub(context, ((IvVqPzQ) next).c(), true);
            if (listYxejkub != null) {
                hashSet2.addAll(listYxejkub);
            }
        }
        if (hashSet2.isEmpty()) {
            return;
        }
        bsO5Vo(this, context, hashSet2, true, false, 8, null);
    }

    public final LinkedHashSet q1ORKN(Context context, boolean z10, boolean z11) {
        int i10;
        String strAXYSYCVY;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ContentResolver contentResolver = context != null ? context.getContentResolver() : null;
        Cursor cursorQuery = contentResolver != null ? contentResolver.query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, aXYSYCVY, null, null, "display_name ASC") : null;
        int i11 = 0;
        if (cursorQuery != null) {
            linkedHashSet = new LinkedHashSet(cursorQuery.getCount());
            if (cursorQuery.moveToFirst()) {
                while (true) {
                    i10 = i11 + 1;
                    HashSet<String> hashSet = new HashSet<>();
                    HashSet<String> hashSet2 = new HashSet<>();
                    String string = cursorQuery.getString(cursorQuery.getColumnIndex(PaytmDbTables$ContactLogColumns.CONTACT_ID));
                    String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("data1"));
                    if (!TextUtils.isEmpty(string2) && string2.length() >= 10 && (strAXYSYCVY = AjKBk.eszJ2B0a.aXYSYCVY(context, string2)) != null && HicDZW.eszJ2B0a.ivfTYNl(strAXYSYCVY)) {
                        hashSet.add(strAXYSYCVY);
                    }
                    if (!z11 || hashSet.size() != 0) {
                        String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("display_name"));
                        String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("version"));
                        String string5 = cursorQuery.getString(cursorQuery.getColumnIndex("photo_uri"));
                        if (!TextUtils.isEmpty(string2)) {
                            O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
                            Intrinsics.checkNotNull(string2);
                            string2 = o5z56vt6.rjljd6i(string2);
                        }
                        ContactDetail contactDetail = new ContactDetail(null, null, null, null, null, null, null, 0, null, null, null, 2047, null);
                        contactDetail.setContactName(string3);
                        contactDetail.setContactNickName(string3);
                        contactDetail.setAllPhoneNumberList(hashSet);
                        contactDetail.setEmailIdList(hashSet2);
                        contactDetail.setContactId(string);
                        contactDetail.setPrimaryPhoneNumber(string2);
                        contactDetail.setContactType(O5Z56VT6.AAnYcst.PHONEBOOK.b());
                        contactDetail.setVersion(string4);
                        contactDetail.setDirty(Boolean.TRUE);
                        contactDetail.setEmailIdList(hashSet2);
                        contactDetail.setUId(string + string2);
                        VVpVRy vVpVRy = eszJ2B0a;
                        contactDetail.setDisplayProfileHex(vVpVRy.osx7Pl0E(i11));
                        contactDetail.setLocalImageUrl(string5);
                        contactDetail.setDisplayName(contactDetail.getContactName());
                        vVpVRy.c1pvtY(contactDetail, contactDetail.getImageUrl(), contactDetail.getLocalImageUrl());
                        vVpVRy.sMxPLer(contactDetail);
                        vVpVRy.wtGiK9b(contactDetail);
                        linkedHashSet.add(contactDetail);
                    }
                    if (!cursorQuery.moveToNext()) {
                        break;
                    }
                    i11 = i10;
                }
                i11 = i10;
            }
        }
        String.valueOf(i11);
        if (cursorQuery != null) {
            PxxW8Q1.ivfTYNl(cursorQuery);
        }
        return linkedHashSet;
    }

    public final LinkedHashSet qLLw0g(Context context, int i10, int i11) {
        List listA;
        Object objIvfTYNl;
        Intrinsics.checkNotNullParameter(context, "context");
        String.valueOf(System.currentTimeMillis());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (i10 == O5Z56VT6.AAnYcst.PHONEBOOK.b()) {
            LinkedList linkedList = new LinkedList();
            LinkedList linkedList2 = new LinkedList();
            try {
                listA = PBContactDatabase.INSTANCE.eLbhX59K(context).c1pvtY().a();
            } catch (Exception unused) {
                listA = null;
            }
            if ((listA == null || listA.isEmpty()) && fc6oya3h.RFQ3AA8.eszJ2B0a(context, "android.permission.READ_CONTACTS") == 0) {
                linkedHashSet.addAll(q1ORKN(context, true, true));
            } else {
                ContactInterface contactDiscoveryCommunicator = ContactCommManager.getContactDiscoveryCommunicator();
                Integer numValueOf = contactDiscoveryCommunicator != null ? Integer.valueOf(contactDiscoveryCommunicator.getIntegerFromGTM("pbNewContactVisiblityHrsV1")) : null;
                if (listA != null && !listA.isEmpty()) {
                    for (Object obj : listA) {
                        Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
                        FOuNY fOuNY = (FOuNY) obj;
                        String strAXYSYCVY = AjKBk.eszJ2B0a.aXYSYCVY(context, fOuNY.l());
                        if (strAXYSYCVY != null && strAXYSYCVY.length() != 0 && HicDZW.eszJ2B0a.ivfTYNl(strAXYSYCVY)) {
                            ContactDetail contactDetail = new ContactDetail(null, null, null, null, null, null, null, 0, null, null, null, 2047, null);
                            contactDetail.setContactId(fOuNY.j());
                            contactDetail.setContactNickName(fOuNY.i());
                            contactDetail.setContactType(fOuNY.n());
                            contactDetail.setImageUrl(fOuNY.c());
                            contactDetail.setLocalImageUrl(fOuNY.e());
                            contactDetail.setPrimaryPhoneNumber(fOuNY.l());
                            String strA = fOuNY.a();
                            if (strA != null && strA.length() != 0 && !StringsKt.equals(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL, fOuNY.a(), true)) {
                                contactDetail.setCustomerId(fOuNY.a());
                            }
                            if (TextUtils.isEmpty(fOuNY.f())) {
                                contactDetail.setContactName(fOuNY.l());
                            } else {
                                contactDetail.setContactName(fOuNY.f());
                            }
                            String contactName = contactDetail.getContactName();
                            if (contactName == null || (objIvfTYNl = eszJ2B0a.ivfTYNl(contactName)) == null) {
                                objIvfTYNl = "#56CCDE";
                            }
                            contactDetail.setDisplayProfileHex(objIvfTYNl.toString());
                            osx7Pl0E.put(String.valueOf(contactDetail.getPrimaryPhoneNumber()), String.valueOf(contactDetail.getDisplayProfileHex()));
                            contactDetail.setContactNickName(fOuNY.f());
                            String strH = fOuNY.h();
                            if (!TextUtils.isEmpty(strH) && TextUtils.isDigitsOnly(strH)) {
                                Long lValueOf = strH != null ? Long.valueOf(Long.parseLong(strH)) : null;
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                if (lValueOf != null && lValueOf.longValue() - jCurrentTimeMillis > 0) {
                                    contactDetail.setContactNewTime(strH);
                                }
                            }
                            contactDetail.setContactDisplayDetail(fOuNY.l());
                            Integer numD = fOuNY.d();
                            contactDetail.setPaytmUser(numD == null || numD.intValue() != 1);
                            if (numValueOf != null && numValueOf.intValue() > 0) {
                                contactDetail.setContactNewAddedTimeLocal(fOuNY.g());
                            }
                            contactDetail.setUId(fOuNY.j() + fOuNY.l());
                            contactDetail.setDisplayName(contactDetail.getContactName());
                            c1pvtY(contactDetail, fOuNY.c(), fOuNY.e());
                            if (!TextUtils.isEmpty(contactDetail.getContactNewAddedTimeLocal())) {
                                linkedList.add(contactDetail);
                            } else if (TextUtils.isEmpty(contactDetail.getContactNewTime()) || StringsKt.equals("0", contactDetail.getContactNewTime(), true)) {
                                linkedList2.add(contactDetail);
                            } else {
                                linkedList.add(contactDetail);
                            }
                            wtGiK9b(contactDetail);
                            sMxPLer(contactDetail);
                        }
                    }
                }
                if (!linkedList.isEmpty()) {
                    Collections.sort(linkedList, dUI84);
                }
                if (!linkedList2.isEmpty()) {
                    Collections.sort(linkedList2, dUI84);
                }
                linkedHashSet.addAll(linkedList);
                linkedHashSet.addAll(linkedList2);
            }
        }
        String.valueOf(System.currentTimeMillis());
        return linkedHashSet;
    }

    public final Triple rJCQt16(HashSet hashSet, HashSet hashSet2) {
        Objects.toString(hashSet);
        Objects.toString(hashSet2);
        Object[] array = hashSet.toArray();
        Object[] array2 = hashSet2.toArray();
        int size = hashSet.size();
        int size2 = hashSet2.size();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i10 = 0;
        int i11 = 0;
        while (i10 < size) {
            if (i11 >= size2) {
                Object obj = array[i10];
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.paytmbank.contactDiscovery.contacts.entities.db_entities.PBPayeeInfoDetails");
                arrayList.add((IvVqPzQ) obj);
                i10++;
            }
            while (i11 < size2) {
                if (i10 >= size) {
                    Object obj2 = array2[i11];
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.paytmbank.contactDiscovery.contacts.entities.db_entities.PBPayeeInfoDetails");
                    arrayList2.add((IvVqPzQ) obj2);
                } else {
                    Object obj3 = array[i10];
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.paytmbank.contactDiscovery.contacts.entities.db_entities.PBPayeeInfoDetails");
                    int i12 = Integer.parseInt(((IvVqPzQ) obj3).c());
                    Object obj4 = array2[i11];
                    Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type com.paytmbank.contactDiscovery.contacts.entities.db_entities.PBPayeeInfoDetails");
                    int i13 = Integer.parseInt(((IvVqPzQ) obj4).c());
                    if (i12 == i13) {
                        Object obj5 = array[i10];
                        Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type com.paytmbank.contactDiscovery.contacts.entities.db_entities.PBPayeeInfoDetails");
                        String strE = ((IvVqPzQ) obj5).e();
                        Object obj6 = array2[i11];
                        Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type com.paytmbank.contactDiscovery.contacts.entities.db_entities.PBPayeeInfoDetails");
                        if (!Intrinsics.areEqual(strE, ((IvVqPzQ) obj6).e())) {
                            Object obj7 = array[i10];
                            Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type com.paytmbank.contactDiscovery.contacts.entities.db_entities.PBPayeeInfoDetails");
                            arrayList3.add((IvVqPzQ) obj7);
                        }
                        i10++;
                    } else if (i12 < i13) {
                        Object obj8 = array[i10];
                        Intrinsics.checkNotNull(obj8, "null cannot be cast to non-null type com.paytmbank.contactDiscovery.contacts.entities.db_entities.PBPayeeInfoDetails");
                        arrayList.add((IvVqPzQ) obj8);
                        i10++;
                    } else if (i12 > i13) {
                        Object obj9 = array2[i11];
                        Intrinsics.checkNotNull(obj9, "null cannot be cast to non-null type com.paytmbank.contactDiscovery.contacts.entities.db_entities.PBPayeeInfoDetails");
                        arrayList2.add((IvVqPzQ) obj9);
                    }
                }
                i11++;
            }
        }
        return new Triple(new HashSet(arrayList2), new HashSet(arrayList), new HashSet(arrayList3));
    }

    public final ArrayList rjljd6i(Context context, int i10, boolean z10) {
        LinkedHashSet linkedHashSetUTIfLNK0;
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        if (fc6oya3h.RFQ3AA8.eszJ2B0a(context, "android.permission.READ_CONTACTS") == 0 && (linkedHashSetUTIfLNK0 = uTIfLNK0(context, true, true, z10)) != null && linkedHashSetUTIfLNK0.size() > 0) {
            arrayList.addAll(linkedHashSetUTIfLNK0);
        }
        return arrayList;
    }

    public final void rtsRj(Context context, HicDZW.RFQ3AA8 syncListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(syncListener, "syncListener");
        PBContactDatabase.Companion aAnYcst = PBContactDatabase.INSTANCE;
        IDClkQ0 iDClkQ0SMxPLer = aAnYcst.eLbhX59K(context).sMxPLer();
        O5Z56VT6.AAnYcst aAnYcst2 = O5Z56VT6.AAnYcst.PHONEBOOK;
        if (iDClkQ0SMxPLer.aXYSYCVY(CollectionsKt.arrayListOf(Integer.valueOf(aAnYcst2.b()))) == 0) {
            eTQUrp(context);
        } else {
            jdF33N(context);
        }
        int iAXYSYCVY = aAnYcst.eLbhX59K(context).sMxPLer().aXYSYCVY(CollectionsKt.arrayListOf(Integer.valueOf(aAnYcst2.b())));
        if (iAXYSYCVY == 0) {
            syncListener.ivfTYNl(false, ivfTYNl);
        } else {
            String.valueOf(iAXYSYCVY);
            syncListener.ivfTYNl(true, ivfTYNl);
        }
        ivfTYNl = false;
    }

    public final void sMxPLer(ContactDetail contactDetail) {
        String primaryPhoneNumber = contactDetail.getPrimaryPhoneNumber();
        String str = null;
        String strEszJ2B0a = primaryPhoneNumber != null ? HicDZW.eszJ2B0a.eszJ2B0a(primaryPhoneNumber) : null;
        if (strEszJ2B0a != null) {
            str = "+91 " + strEszJ2B0a;
        }
        contactDetail.setMobileWithCountryCode(str);
    }

    public final LinkedHashSet uTIfLNK0(Context context, boolean z10, boolean z11, boolean z12) {
        Context context2;
        LinkedHashSet linkedHashSetEszJ2B0a;
        Intrinsics.checkNotNullParameter(context, "context");
        if (z12 && (linkedHashSetEszJ2B0a = EfnyevO.eszJ2B0a.eszJ2B0a()) != null && !linkedHashSetEszJ2B0a.isEmpty()) {
            return linkedHashSetEszJ2B0a;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (Intrinsics.areEqual(QeEV5ji.eszJ2B0a.eLbhX59K(), Boolean.TRUE)) {
            context2 = context;
            linkedHashSet = uYRSwDm(this, context2, O5Z56VT6.AAnYcst.PHONEBOOK.b(), 0, 4, null);
        } else {
            context2 = context;
        }
        if ((linkedHashSet == null || linkedHashSet.isEmpty()) && fc6oya3h.RFQ3AA8.eszJ2B0a(context2, "android.permission.READ_CONTACTS") == 0) {
            linkedHashSet = q1ORKN(context2, z10, z11);
        }
        EfnyevO.eszJ2B0a.aXYSYCVY(linkedHashSet);
        return linkedHashSet;
    }

    public final void wtGiK9b(ContactDetail contactDetail) {
        Long longOrNull;
        String contactNewTime = contactDetail.getContactNewTime();
        String contactNewAddedTimeLocal = (contactNewTime == null || contactNewTime.length() == 0) ? contactDetail.getContactNewAddedTimeLocal() : contactDetail.getContactNewTime();
        if (contactNewAddedTimeLocal == null || (longOrNull = StringsKt.toLongOrNull(contactNewAddedTimeLocal)) == null) {
            return;
        }
        contactDetail.setNewFlagVisible(longOrNull.longValue() - System.currentTimeMillis() > 0);
    }

    public final List yxejkub(Context context, String str, boolean z10) {
        String str2;
        Cursor cursorQuery;
        HashSet<String> hashSet;
        List list = null;
        ContentResolver contentResolver = context != null ? context.getContentResolver() : null;
        ArrayList arrayList = new ArrayList();
        HashSet<String> hashSet2 = new HashSet<>();
        if (contentResolver != null) {
            Uri uri = ContactsContract.CommonDataKinds.Phone.CONTENT_URI;
            String[] strArr = aXYSYCVY;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("contact_id = ");
            str2 = str;
            sb2.append(str2);
            cursorQuery = contentResolver.query(uri, strArr, sb2.toString(), null, null);
        } else {
            str2 = str;
            cursorQuery = null;
        }
        if (cursorQuery != null && cursorQuery.moveToFirst()) {
            while (true) {
                String string = cursorQuery.getString(cursorQuery.getColumnIndex("display_name"));
                String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("data1"));
                HashSet hashSet3 = new HashSet();
                String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("version"));
                String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("photo_uri"));
                if (!TextUtils.isEmpty(string2) && string2.length() >= 10) {
                    O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
                    Intrinsics.checkNotNull(string2);
                    hashSet2.add(o5z56vt6.rjljd6i(string2));
                }
                if (hashSet2.isEmpty()) {
                    return list;
                }
                if (arrayList.isEmpty()) {
                    O5Z56VT6 o5z56vt7 = O5Z56VT6.eszJ2B0a;
                    Intrinsics.checkNotNull(string2);
                    hashSet = hashSet2;
                    ContactDetail contactDetail = new ContactDetail(string, string, hashSet, hashSet3, null, str2, o5z56vt7.rjljd6i(string2), O5Z56VT6.AAnYcst.PHONEBOOK.b(), null, string3, Boolean.TRUE, 272, null);
                    contactDetail.setLocalImageUrl(string4);
                    if (z10) {
                        ContactInterface contactDiscoveryCommunicator = ContactCommManager.getContactDiscoveryCommunicator();
                        int integerFromGTM = contactDiscoveryCommunicator != null ? contactDiscoveryCommunicator.getIntegerFromGTM("pbNewContactVisiblityHrsV1") : 0;
                        if (integerFromGTM > 0) {
                            contactDetail.setContactNewAddedTimeLocal(String.valueOf(System.currentTimeMillis() + ((long) (integerFromGTM * 3600000))));
                            list = null;
                        } else {
                            list = null;
                            contactDetail.setContactNewAddedTimeLocal(null);
                        }
                    } else {
                        list = null;
                    }
                    VVpVRy vVpVRy = eszJ2B0a;
                    vVpVRy.sMxPLer(contactDetail);
                    vVpVRy.wtGiK9b(contactDetail);
                    arrayList.add(contactDetail);
                } else {
                    ContactDetail contactDetail2 = (ContactDetail) arrayList.get(0);
                    contactDetail2.setLocalImageUrl(string4);
                    contactDetail2.setAllPhoneNumberList(hashSet2);
                    hashSet = hashSet2;
                }
                if (!cursorQuery.moveToNext()) {
                    break;
                }
                str2 = str;
                hashSet2 = hashSet;
            }
        }
        if (cursorQuery != null) {
            PxxW8Q1.ivfTYNl(cursorQuery);
        }
        return arrayList;
    }

    public final Object zDWsfFRp(Context context, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new RFQ3AA8(context, null), continuation);
    }

    public final LinkedHashSet zPJpxWz(Context context) {
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ContentResolver contentResolver = context != null ? context.getContentResolver() : null;
        Cursor cursorQuery = contentResolver != null ? contentResolver.query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, aXYSYCVY, null, null, "contact_id ASC") : null;
        int i10 = 0;
        if (cursorQuery != null) {
            if (cursorQuery.moveToFirst()) {
                do {
                    i10++;
                    String string = cursorQuery.getString(cursorQuery.getColumnIndex(PaytmDbTables$ContactLogColumns.CONTACT_ID));
                    String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("version"));
                    String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("data1"));
                    if (!TextUtils.isEmpty(string3)) {
                        String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("display_name"));
                        Intrinsics.checkNotNull(string);
                        int iB = O5Z56VT6.AAnYcst.PHONEBOOK.b();
                        Boolean bool = Boolean.FALSE;
                        IvVqPzQ ivVqPzQ = new IvVqPzQ(0L, string, bool, bool, Integer.valueOf(iB), null, string2, 1, null);
                        String str = string4 + string3;
                        if (!linkedHashMap.containsKey(str)) {
                            linkedHashMap.put(str, ivVqPzQ);
                        }
                    }
                } while (cursorQuery.moveToNext());
            }
            arrayList = new ArrayList(linkedHashMap.values());
            Collections.sort(arrayList, oZ7qYn);
        }
        String.valueOf(i10);
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return new LinkedHashSet(arrayList);
    }
}
