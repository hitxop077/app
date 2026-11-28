package com.paytm.android.pd.tomobilenew.usecase;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.LV4CzgpJ;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.view.customviews.bonusextension.BonusExtensionDefaults;
import p524r4.QueryRule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AXWzg4r implements O5Z56VT6 {
    public final com.paytm.android.pd.tomobilenew.reminders.usecase.MY3jR aXYSYCVY;
    public final AfGFIA eLbhX59K;
    public final com.paytm.android.pd.common.repo.MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AXWzg4r.this.eszJ2B0a(null, null, 0, null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((BgOcqi) obj).aXYSYCVY().ordinal()), Integer.valueOf(((BgOcqi) obj2).aXYSYCVY().ordinal()));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(((CWlPQz9u) obj).eszJ2B0a(), ((CWlPQz9u) obj2).eszJ2B0a());
        }
    }

    public AXWzg4r(com.paytm.android.pd.common.repo.MY3jR pdRepo, com.paytm.android.pd.tomobilenew.reminders.usecase.MY3jR constructDeeplinkUseCase, AfGFIA perfTracesUseCase) {
        Intrinsics.checkNotNullParameter(pdRepo, "pdRepo");
        Intrinsics.checkNotNullParameter(constructDeeplinkUseCase, "constructDeeplinkUseCase");
        Intrinsics.checkNotNullParameter(perfTracesUseCase, "perfTracesUseCase");
        this.eszJ2B0a = pdRepo;
        this.aXYSYCVY = constructDeeplinkUseCase;
        this.eLbhX59K = perfTracesUseCase;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    public final List aXYSYCVY(List list) {
        com.paytm.android.pd.tomobilenew.reminders.N1vNRFSd n1vNRFSd;
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String lowerCase = StringsKt.trim((CharSequence) it2.next()).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            switch (lowerCase) {
                case "due today":
                    n1vNRFSd = com.paytm.android.pd.tomobilenew.reminders.N1vNRFSd.DUE_TODAY;
                    break;
                case "overdue":
                    n1vNRFSd = com.paytm.android.pd.tomobilenew.reminders.N1vNRFSd.OVERDUE;
                    break;
                case "already paid":
                    n1vNRFSd = com.paytm.android.pd.tomobilenew.reminders.N1vNRFSd.ALREADY_PAID;
                    break;
                case "none":
                    n1vNRFSd = com.paytm.android.pd.tomobilenew.reminders.N1vNRFSd.NONE;
                    break;
                case "upcoming":
                    n1vNRFSd = com.paytm.android.pd.tomobilenew.reminders.N1vNRFSd.UPCOMING;
                    break;
                default:
                    n1vNRFSd = null;
                    break;
            }
            if (n1vNRFSd != null) {
                arrayList.add(n1vNRFSd);
            }
        }
        return arrayList;
    }

    public final List dUI84(Integer num, List list) {
        if (num == null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            p584t4.MY3jR mY3jR = (p584t4.MY3jR) obj;
            if (mY3jR.eImdmIyv() != null && mY3jR.eImdmIyv().intValue() >= num.intValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final List eLbhX59K(Integer num, List list) {
        if (num == null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual(((p584t4.MY3jR) obj).c1pvtY(), num)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:141:0x0771  */
    /* JADX WARN: Code duplicated, block: B:144:0x0779  */
    /* JADX WARN: Code duplicated, block: B:146:0x0780  */
    /* JADX WARN: Code duplicated, block: B:149:0x0789  */
    /* JADX WARN: Code duplicated, block: B:150:0x078c  */
    /* JADX WARN: Code duplicated, block: B:163:0x07c2 A[PHI: r8
  0x07c2: PHI (r8v19 java.lang.String) = 
  (r8v18 java.lang.String)
  (r8v21 java.lang.String)
  (r8v22 java.lang.String)
  (r8v23 java.lang.String)
  (r8v24 java.lang.String)
 binds: [B:152:0x0796, B:154:0x079c, B:156:0x07a2, B:158:0x07a8, B:160:0x07ae] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:171:0x07df  */
    /* JADX WARN: Code duplicated, block: B:174:0x0817  */
    /* JADX WARN: Code duplicated, block: B:176:0x081c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0027  */
    @Override // com.paytm.android.pd.tomobilenew.usecase.O5Z56VT6
    public Object eszJ2B0a(String str, List list, int i10, String str2, String str3, Long l10, VX4rr vX4rr, Continuation continuation) throws Exception {
        AAnYcst aAnYcst;
        List list2;
        Object objOyaOvpOs;
        int i11;
        String str4;
        String str5;
        List list3;
        String str6;
        List list4;
        AXWzg4r aXWzg4r;
        Long l11;
        VX4rr vX4rr2;
        VX4rr vX4rr3;
        VX4rr vX4rr4;
        List list5;
        List listTake;
        VX4rr vX4rr5;
        Date date;
        String str7;
        String str8;
        Iterator it2;
        String str9;
        String str10;
        String viewHistoryDeepLink;
        String ruleID;
        Integer weight;
        int iIntValue;
        String source;
        String str11;
        String strRtsRj;
        String strJAM6dcNA;
        String strZDWsfFRp;
        String ruleID2;
        String str12;
        Date date2;
        String str13 = p524r4.HicDZW.KEY_TXN_CATEGORY;
        String str14 = p524r4.HicDZW.FEATURE_TYPE_START_EXISTING_CHAT;
        String str15 = "name";
        String str16 = p524r4.HicDZW.FEATURE_TYPE_START_CHAT;
        String str17 = "_";
        String str18 = p497q7.SFMiYa.INSURANCE_VARIENT;
        String str19 = "vertical";
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i12 = aAnYcst.label;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i12 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        Object obj = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i13 = aAnYcst.label;
        if (i13 == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            com.paytm.android.pd.common.repo.MY3jR mY3jR = this.eszJ2B0a;
            aAnYcst.L$0 = this;
            aAnYcst.L$1 = str;
            list2 = list;
            aAnYcst.L$2 = list2;
            aAnYcst.L$3 = str2;
            aAnYcst.L$4 = str3;
            aAnYcst.L$5 = l10;
            aAnYcst.L$6 = vX4rr;
            aAnYcst.L$7 = arrayList;
            aAnYcst.L$8 = arrayList2;
            aAnYcst.I$0 = i10;
            aAnYcst.label = 1;
            objOyaOvpOs = mY3jR.oyaOvpOs(aAnYcst);
            if (objOyaOvpOs == coroutine_suspended) {
                return coroutine_suspended;
            }
            i11 = i10;
            str4 = str2;
            str5 = str3;
            list3 = arrayList2;
            str6 = str;
            list4 = arrayList;
            aXWzg4r = this;
            l11 = l10;
            vX4rr2 = vX4rr;
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i14 = aAnYcst.I$0;
            List list6 = (List) aAnYcst.L$8;
            List list7 = (List) aAnYcst.L$7;
            VX4rr vX4rr6 = (VX4rr) aAnYcst.L$6;
            l11 = (Long) aAnYcst.L$5;
            String str20 = (String) aAnYcst.L$4;
            String str21 = (String) aAnYcst.L$3;
            List list8 = (List) aAnYcst.L$2;
            String str22 = (String) aAnYcst.L$1;
            AXWzg4r aXWzg4r2 = (AXWzg4r) aAnYcst.L$0;
            ResultKt.throwOnFailure(obj);
            str4 = str21;
            str6 = str22;
            list3 = list6;
            list4 = list7;
            vX4rr2 = vX4rr6;
            objOyaOvpOs = obj;
            list2 = list8;
            aXWzg4r = aXWzg4r2;
            str5 = str20;
            i11 = i14;
        }
        List list9 = (List) objOyaOvpOs;
        List list10 = list2;
        List list11 = list4;
        String str23 = "SendMoney";
        D7.RFQ3AA8 rfq3aa8EszJ2B0a = aXWzg4r.eLbhX59K.eszJ2B0a("SendMoney", "Fetch_Data_For_Suggestions");
        Iterator it3 = list10.iterator();
        while (true) {
            String str24 = str13;
            String str25 = str14;
            if (!it3.hasNext()) {
                List list12 = list3;
                String str26 = str19;
                List list13 = list11;
                aXWzg4r.eLbhX59K.aXYSYCVY(rfq3aa8EszJ2B0a, MapsKt.hashMapOf(TuplesKt.to("hasItems", String.valueOf(!CollectionsKt.plus((Collection) list13, (Iterable) list12).isEmpty())), TuplesKt.to("experimentId", str6), TuplesKt.to(str26, "reminder"), TuplesKt.to("source", str4), TuplesKt.to(str18, str5)));
                return new FtRxP0tp(list13, list12);
            }
            String str27 = str15;
            QueryRule queryRule = (QueryRule) it3.next();
            if (aXWzg4r.zPJpxWz(queryRule)) {
                D7.RFQ3AA8 rfq3aa8 = rfq3aa8EszJ2B0a;
                String str28 = str16;
                Jg4Z0Io9.eLbhX59K("---------------------------------------", null, 2, null);
                Integer reminderType = queryRule.getReminderType();
                Integer minScore = queryRule.getMinScore();
                List<Integer> recurrance = queryRule.getRecurrance();
                String str29 = str17;
                Integer lastTxnDelta = queryRule.getLastTxnDelta();
                String str30 = str18;
                Integer type = queryRule.getType();
                Integer limit = queryRule.getLimit();
                String str31 = str5;
                int iIntValue2 = (limit != null ? limit.intValue() : 0) + i11;
                String str32 = str4;
                List<String> reminderStatus = queryRule.getReminderStatus();
                List<Integer> validOn = queryRule.getValidOn();
                String str33 = str19;
                Calendar calendar = Calendar.getInstance();
                if (l11 != null) {
                    calendar.setTimeInMillis(l11.longValue());
                    Unit unit = Unit.INSTANCE;
                }
                int i15 = calendar.get(5);
                List<Integer> list14 = validOn;
                if (list14 == null || list14.isEmpty() || validOn.contains(Boxing.boxInt(i15))) {
                    Jg4Z0Io9.eLbhX59K("Processing reminder rule (reminderType = " + reminderType + ", minScore = " + minScore + ", recurrence = " + recurrance + ", lastTxnDelta = " + lastTxnDelta + ", type = " + type + " limit = " + iIntValue2 + ")", null, 2, null);
                    Jg4Z0Io9.aXYSYCVY("---------------------------------------------", "Filter");
                    D7.RFQ3AA8 rfq3aa8EszJ2B0a2 = aXWzg4r.eLbhX59K.eszJ2B0a(str23, "FetchQueryRuleResult");
                    String str34 = str23;
                    VX4rr vX4rr7 = vX4rr2;
                    if (vX4rr7 == null) {
                        List listZDWsfFRp = aXWzg4r.zDWsfFRp(list9, type);
                        list5 = list9;
                        Jg4Z0Io9.aXYSYCVY("Filtered according to type size: " + listZDWsfFRp.size(), "Filter");
                        List listELbhX59K = aXWzg4r.eLbhX59K(reminderType, listZDWsfFRp);
                        Jg4Z0Io9.aXYSYCVY("Filtered according to reminder type size: " + listELbhX59K.size(), "Filter");
                        List listIvfTYNl = aXWzg4r.ivfTYNl(lastTxnDelta, listELbhX59K, l11);
                        Jg4Z0Io9.aXYSYCVY("Filtered according to last txn delta size: " + listIvfTYNl.size(), "Filter");
                        List listOsx7Pl0E = aXWzg4r.osx7Pl0E(recurrance, listIvfTYNl, l11);
                        Jg4Z0Io9.aXYSYCVY("Filtered according to recurrence size: " + listOsx7Pl0E.size(), "Filter");
                        List listDUI84 = aXWzg4r.dUI84(minScore, listOsx7Pl0E);
                        Jg4Z0Io9.aXYSYCVY("Filtered according to min score size: " + listDUI84.size(), "Filter");
                        List listOZ7qYn = aXWzg4r.oZ7qYn(reminderStatus, aXWzg4r.rjljd6i(listDUI84, l11));
                        Jg4Z0Io9.aXYSYCVY("Filtered according to reminder status size: " + listOZ7qYn.size(), "Filter");
                        List<BgOcqi> list15 = listOZ7qYn;
                        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list15, 10));
                        for (BgOcqi bgOcqi : list15) {
                            arrayList3.add(bgOcqi.aXYSYCVY() + " -> " + bgOcqi.eszJ2B0a().jAM6dcNA());
                        }
                        Jg4Z0Io9.aXYSYCVY("Filtered according to reminder status: " + arrayList3, "Filter");
                        Jg4Z0Io9.aXYSYCVY("---------------------------------------------", "Filter");
                        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list15, 10));
                        for (BgOcqi bgOcqi2 : list15) {
                            p584t4.MY3jR mY3jREszJ2B0a = bgOcqi2.eszJ2B0a();
                            if (mY3jREszJ2B0a.bsO5Vo() != null) {
                                com.paytm.android.pd.tomobilenew.reminders.XbU7b xbU7b = com.paytm.android.pd.tomobilenew.reminders.XbU7b.eszJ2B0a;
                                int iIntValue3 = mY3jREszJ2B0a.bsO5Vo().intValue();
                                Long lZPJpxWz = mY3jREszJ2B0a.zPJpxWz();
                                Long lOsx7Pl0E = mY3jREszJ2B0a.osx7Pl0E();
                                date2 = com.paytm.android.pd.tomobilenew.reminders.XbU7b.zDWsfFRp(xbU7b, iIntValue3, lZPJpxWz, lOsx7Pl0E != null ? lOsx7Pl0E.longValue() : System.currentTimeMillis(), null, 8, null);
                            } else {
                                date2 = new Date();
                            }
                            arrayList4.add(new CWlPQz9u(bgOcqi2.eszJ2B0a(), date2));
                        }
                        List listSortedWith = CollectionsKt.sortedWith(arrayList4, new RFQ3AA8());
                        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
                        Iterator it4 = listSortedWith.iterator();
                        while (it4.hasNext()) {
                            arrayList5.add(((CWlPQz9u) it4.next()).aXYSYCVY());
                        }
                        listTake = CollectionsKt.take(arrayList5, iIntValue2);
                        vX4rr5 = vX4rr7;
                    } else {
                        List list16 = list9;
                        String ruleID3 = queryRule.getRuleID();
                        String str35 = ruleID3 == null ? "" : ruleID3;
                        String verticalID = queryRule.getVerticalID();
                        long jOsx7Pl0E = vX4rr7.osx7Pl0E();
                        String str36 = str35;
                        vX4rr7.aXYSYCVY(new ZnYtB8l(str35 + "_start", str6, str36, verticalID, null, null, null, null, false, 496, null));
                        try {
                            List listZDWsfFRp2 = aXWzg4r.zDWsfFRp(list16, type);
                            list5 = list16;
                            try {
                                Jg4Z0Io9.aXYSYCVY("Filtered according to type size: " + listZDWsfFRp2.size(), "Filter");
                                List listELbhX59K2 = aXWzg4r.eLbhX59K(reminderType, listZDWsfFRp2);
                                Jg4Z0Io9.aXYSYCVY("Filtered according to reminder type size: " + listELbhX59K2.size(), "Filter");
                                List listIvfTYNl2 = aXWzg4r.ivfTYNl(lastTxnDelta, listELbhX59K2, l11);
                                Jg4Z0Io9.aXYSYCVY("Filtered according to last txn delta size: " + listIvfTYNl2.size(), "Filter");
                                List listOsx7Pl0E2 = aXWzg4r.osx7Pl0E(recurrance, listIvfTYNl2, l11);
                                Jg4Z0Io9.aXYSYCVY("Filtered according to recurrence size: " + listOsx7Pl0E2.size(), "Filter");
                                List listDUI85 = aXWzg4r.dUI84(minScore, listOsx7Pl0E2);
                                Jg4Z0Io9.aXYSYCVY("Filtered according to min score size: " + listDUI85.size(), "Filter");
                                List listOZ7qYn2 = aXWzg4r.oZ7qYn(reminderStatus, aXWzg4r.rjljd6i(listDUI85, l11));
                                Jg4Z0Io9.aXYSYCVY("Filtered according to reminder status size: " + listOZ7qYn2.size(), "Filter");
                                List<BgOcqi> list17 = listOZ7qYn2;
                                ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list17, 10));
                                for (BgOcqi bgOcqi3 : list17) {
                                    arrayList6.add(bgOcqi3.aXYSYCVY() + " -> " + bgOcqi3.eszJ2B0a().jAM6dcNA());
                                }
                                Jg4Z0Io9.aXYSYCVY("Filtered according to reminder status: " + arrayList6, "Filter");
                                Jg4Z0Io9.aXYSYCVY("---------------------------------------------", "Filter");
                                List<BgOcqi> list18 = listOZ7qYn2;
                                ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list18, 10));
                                for (BgOcqi bgOcqi4 : list18) {
                                    p584t4.MY3jR mY3jREszJ2B0a2 = bgOcqi4.eszJ2B0a();
                                    if (mY3jREszJ2B0a2.bsO5Vo() != null) {
                                        com.paytm.android.pd.tomobilenew.reminders.XbU7b xbU7b2 = com.paytm.android.pd.tomobilenew.reminders.XbU7b.eszJ2B0a;
                                        int iIntValue4 = mY3jREszJ2B0a2.bsO5Vo().intValue();
                                        Long lZPJpxWz2 = mY3jREszJ2B0a2.zPJpxWz();
                                        Long lOsx7Pl0E2 = mY3jREszJ2B0a2.osx7Pl0E();
                                        date = com.paytm.android.pd.tomobilenew.reminders.XbU7b.zDWsfFRp(xbU7b2, iIntValue4, lZPJpxWz2, lOsx7Pl0E2 != null ? lOsx7Pl0E2.longValue() : System.currentTimeMillis(), null, 8, null);
                                    } else {
                                        date = new Date();
                                    }
                                    arrayList7.add(new CWlPQz9u(bgOcqi4.eszJ2B0a(), date));
                                }
                                List listSortedWith2 = CollectionsKt.sortedWith(arrayList7, new RFQ3AA8());
                                ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith2, 10));
                                Iterator it5 = listSortedWith2.iterator();
                                while (it5.hasNext()) {
                                    arrayList8.add(((CWlPQz9u) it5.next()).aXYSYCVY());
                                }
                                listTake = CollectionsKt.take(arrayList8, iIntValue2);
                                vX4rr5 = vX4rr7;
                                vX4rr5.aXYSYCVY(new ZnYtB8l(str36 + "_end", str6, str36, verticalID, null, null, Boxing.boxLong(vX4rr7.eszJ2B0a(jOsx7Pl0E)), Boxing.boxLong(listTake.size()), false, 304, null));
                            } catch (CancellationException e10) {
                                e = e10;
                                vX4rr4 = vX4rr7;
                                if (e instanceof LV4CzgpJ) {
                                    vX4rr4.aXYSYCVY(new ZnYtB8l(str36 + "_timedout", str6, str36, verticalID, null, "timeout", Boxing.boxLong(vX4rr4.eszJ2B0a(jOsx7Pl0E)), null, true, 144, null));
                                }
                                throw e;
                            } catch (Exception e11) {
                                e = e11;
                                vX4rr3 = vX4rr7;
                                vX4rr3.aXYSYCVY(new ZnYtB8l(str36 + "_failure", str6, str36, verticalID, null, DrXCNOo9.eLbhX59K(e), Boxing.boxLong(vX4rr3.eszJ2B0a(jOsx7Pl0E)), null, true, 144, null));
                                throw e;
                            }
                        } catch (CancellationException e12) {
                            e = e12;
                            vX4rr4 = vX4rr7;
                        } catch (Exception e13) {
                            e = e13;
                            vX4rr3 = vX4rr7;
                        }
                    }
                    Pair pair = TuplesKt.to("hasItems", String.valueOf(!listTake.isEmpty()));
                    String ruleID4 = queryRule.getRuleID();
                    if (ruleID4 == null) {
                        ruleID4 = "";
                    }
                    Pair pair2 = TuplesKt.to("ruleId", ruleID4);
                    Pair pair3 = TuplesKt.to("experimentId", str6);
                    String verticalID2 = queryRule.getVerticalID();
                    if (verticalID2 == null) {
                        verticalID2 = r9;
                    }
                    String str37 = str30;
                    aXWzg4r.eLbhX59K.aXYSYCVY(rfq3aa8EszJ2B0a2, MapsKt.hashMapOf(pair, pair2, pair3, TuplesKt.to(str33, verticalID2), TuplesKt.to("source", str32), TuplesKt.to(str37, str31)));
                    List list19 = listTake;
                    ArrayList arrayList9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list19, 10));
                    Iterator it6 = list19.iterator();
                    while (it6.hasNext()) {
                        p584t4.MY3jR mY3jR2 = (p584t4.MY3jR) it6.next();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(str6);
                        String str38 = str29;
                        sb2.append(str38);
                        sb2.append(queryRule.getRuleID());
                        sb2.append(str38);
                        sb2.append(queryRule.getSource());
                        linkedHashMap.put("source", sb2.toString());
                        if (mY3jR2.rtsRj() != null) {
                            str7 = str6;
                            linkedHashMap.put("featuretype", str28);
                            linkedHashMap.put("userType", "CUSTOMER");
                            linkedHashMap.put("custId", mY3jR2.rtsRj());
                            it2 = it6;
                            str10 = str24;
                            str9 = str25;
                            str8 = str27;
                        } else {
                            str7 = str6;
                            String str39 = str28;
                            if (mY3jR2.mTWLV() != null) {
                                linkedHashMap.put("featuretype", str39);
                                linkedHashMap.put("userType", "MERCHANT");
                                linkedHashMap.put("mid", mY3jR2.mTWLV());
                                String strJAM6dcNA2 = mY3jR2.jAM6dcNA();
                                if (strJAM6dcNA2 == null) {
                                    strJAM6dcNA2 = "";
                                }
                                String str40 = str27;
                                linkedHashMap.put(str40, strJAM6dcNA2);
                                str28 = str39;
                                it2 = it6;
                                str8 = str40;
                                str10 = str24;
                                str9 = str25;
                            } else {
                                str28 = str39;
                                str8 = str27;
                                if (mY3jR2.uYRSwDm() != null) {
                                    it2 = it6;
                                    str9 = str25;
                                    linkedHashMap.put("featuretype", str9);
                                    linkedHashMap.put("userType", SDKConstants.TYPE_BANK);
                                    linkedHashMap.put(p524r4.HicDZW.KEY_ACC_REF_ID, mY3jR2.uYRSwDm());
                                    String strJAM6dcNA3 = mY3jR2.jAM6dcNA();
                                    if (strJAM6dcNA3 == null) {
                                        strJAM6dcNA3 = "";
                                    }
                                    linkedHashMap.put(str8, strJAM6dcNA3);
                                    str10 = str24;
                                } else {
                                    it2 = it6;
                                    str9 = str25;
                                    if (mY3jR2.oyaOvpOs() != null) {
                                        linkedHashMap.put("featuretype", str9);
                                        linkedHashMap.put("userType", "VPA");
                                        linkedHashMap.put("vpa", mY3jR2.oyaOvpOs());
                                        try {
                                            str10 = str24;
                                            try {
                                                String queryParameter = Uri.parse(com.paytm.android.pd.tomobilenew.reminders.XbU7b.eszJ2B0a.aXYSYCVY(mY3jR2.dUI84()).getViewHistoryDeepLink()).getQueryParameter(str10);
                                                if (queryParameter != null) {
                                                    linkedHashMap.put(str10, queryParameter);
                                                    Unit unit2 = Unit.INSTANCE;
                                                }
                                            } catch (Exception e14) {
                                                e = e14;
                                                e.getMessage();
                                            }
                                        } catch (Exception e15) {
                                            e = e15;
                                            str10 = str24;
                                        }
                                    } else {
                                        str10 = str24;
                                        viewHistoryDeepLink = com.paytm.android.pd.tomobilenew.reminders.XbU7b.eszJ2B0a.aXYSYCVY(mY3jR2.dUI84()).getViewHistoryDeepLink();
                                    }
                                    String str41 = viewHistoryDeepLink;
                                    ruleID = queryRule.getRuleID();
                                    if (ruleID == null) {
                                        ruleID = "";
                                    }
                                    weight = queryRule.getWeight();
                                    if (weight != null) {
                                        iIntValue = weight.intValue();
                                    } else {
                                        iIntValue = 1000;
                                    }
                                    int i16 = iIntValue;
                                    source = queryRule.getSource();
                                    if (source == null) {
                                        str11 = "";
                                    } else {
                                        str11 = source;
                                    }
                                    String strRjljd6i = mY3jR2.rjljd6i();
                                    strRtsRj = mY3jR2.rtsRj();
                                    if (strRtsRj != null && (strRtsRj = mY3jR2.mTWLV()) == null && (strRtsRj = mY3jR2.uYRSwDm()) == null && (strRtsRj = mY3jR2.oyaOvpOs()) == null && (strRtsRj = mY3jR2.rJCQt16()) == null) {
                                        strRtsRj = UUID.randomUUID().toString();
                                        Intrinsics.checkNotNullExpressionValue(strRtsRj, "toString(...)");
                                    }
                                    String str42 = strRtsRj;
                                    strJAM6dcNA = mY3jR2.jAM6dcNA();
                                    if (strJAM6dcNA == null && (strJAM6dcNA = mY3jR2.rJCQt16()) == null) {
                                        strJAM6dcNA = "UPI User";
                                    }
                                    String str43 = strJAM6dcNA;
                                    String strRJCQt16 = mY3jR2.rJCQt16();
                                    strZDWsfFRp = mY3jR2.zDWsfFRp();
                                    if (strZDWsfFRp == null) {
                                        strZDWsfFRp = mY3jR2.ivfTYNl();
                                    }
                                    String str44 = strZDWsfFRp;
                                    Integer numC1pvtY = mY3jR2.c1pvtY();
                                    int iJdF33N = mY3jR2.jdF33N();
                                    Integer numBsO5Vo = mY3jR2.bsO5Vo();
                                    Integer numSMxPLer = mY3jR2.sMxPLer();
                                    Double dELbhX59K = mY3jR2.eLbhX59K();
                                    String strOyaOvpOs = mY3jR2.oyaOvpOs();
                                    String strUYRSwDm = mY3jR2.uYRSwDm();
                                    String strMTWLV = mY3jR2.mTWLV();
                                    Long lQ1ORKN = mY3jR2.q1ORKN();
                                    Long lUTIfLNK0 = mY3jR2.uTIfLNK0();
                                    Integer numEImdmIyv = mY3jR2.eImdmIyv();
                                    ruleID2 = queryRule.getRuleID();
                                    if (ruleID2 == null) {
                                        str12 = "";
                                    } else {
                                        str12 = ruleID2;
                                    }
                                    String str45 = str37;
                                    String str46 = str7;
                                    arrayList9.add(new p524r4.HicDZW(str46, ruleID, i16, str11, str42, str41, str12, str43, strRJCQt16, str44, null, null, null, null, null, null, null, strRjljd6i, numC1pvtY, Boxing.boxInt(iJdF33N), numBsO5Vo, numSMxPLer, dELbhX59K, strOyaOvpOs, strUYRSwDm, strMTWLV, lQ1ORKN, lUTIfLNK0, numEImdmIyv, null, null, null, "reminder", -536740864, 0, null));
                                    str27 = str8;
                                    str25 = str9;
                                    str37 = str45;
                                    str29 = str38;
                                    str24 = str10;
                                    str6 = str46;
                                    it6 = it2;
                                }
                            }
                        }
                        viewHistoryDeepLink = aXWzg4r.aXYSYCVY.eszJ2B0a(linkedHashMap);
                        String str47 = viewHistoryDeepLink;
                        ruleID = queryRule.getRuleID();
                        if (ruleID == null) {
                            ruleID = "";
                        }
                        weight = queryRule.getWeight();
                        if (weight != null) {
                            iIntValue = weight.intValue();
                        } else {
                            iIntValue = 1000;
                        }
                        int i17 = iIntValue;
                        source = queryRule.getSource();
                        if (source == null) {
                            str11 = "";
                        } else {
                            str11 = source;
                        }
                        String strRjljd6i2 = mY3jR2.rjljd6i();
                        strRtsRj = mY3jR2.rtsRj();
                        if (strRtsRj != null) {
                        }
                        String str48 = strRtsRj;
                        strJAM6dcNA = mY3jR2.jAM6dcNA();
                        if (strJAM6dcNA == null) {
                            strJAM6dcNA = "UPI User";
                        }
                        String str49 = strJAM6dcNA;
                        String strRJCQt17 = mY3jR2.rJCQt16();
                        strZDWsfFRp = mY3jR2.zDWsfFRp();
                        if (strZDWsfFRp == null) {
                            strZDWsfFRp = mY3jR2.ivfTYNl();
                        }
                        String str410 = strZDWsfFRp;
                        Integer numC1pvtY2 = mY3jR2.c1pvtY();
                        int iJdF33N2 = mY3jR2.jdF33N();
                        Integer numBsO5Vo2 = mY3jR2.bsO5Vo();
                        Integer numSMxPLer2 = mY3jR2.sMxPLer();
                        Double dELbhX59K2 = mY3jR2.eLbhX59K();
                        String strOyaOvpOs2 = mY3jR2.oyaOvpOs();
                        String strUYRSwDm2 = mY3jR2.uYRSwDm();
                        String strMTWLV2 = mY3jR2.mTWLV();
                        Long lQ1ORKN2 = mY3jR2.q1ORKN();
                        Long lUTIfLNK1 = mY3jR2.uTIfLNK0();
                        Integer numEImdmIyv2 = mY3jR2.eImdmIyv();
                        ruleID2 = queryRule.getRuleID();
                        if (ruleID2 == null) {
                            str12 = "";
                        } else {
                            str12 = ruleID2;
                        }
                        String str411 = str37;
                        String str412 = str7;
                        arrayList9.add(new p524r4.HicDZW(str412, ruleID, i17, str11, str48, str47, str12, str49, strRJCQt17, str410, null, null, null, null, null, null, null, strRjljd6i2, numC1pvtY2, Boxing.boxInt(iJdF33N2), numBsO5Vo2, numSMxPLer2, dELbhX59K2, strOyaOvpOs2, strUYRSwDm2, strMTWLV2, lQ1ORKN2, lUTIfLNK1, numEImdmIyv2, null, null, null, "reminder", -536740864, 0, null));
                        str27 = str8;
                        str25 = str9;
                        str37 = str411;
                        str29 = str38;
                        str24 = str10;
                        str6 = str412;
                        it6 = it2;
                    }
                    str6 = str6;
                    str18 = str37;
                    String str50 = str24;
                    String str51 = str25;
                    String str52 = str27;
                    String str53 = str29;
                    for (Iterator it7 = arrayList9.iterator(); it7.hasNext(); it7 = it7) {
                        Jg4Z0Io9.aXYSYCVY("Reminder suggestion: " + ((p524r4.HicDZW) it7.next()).getDisplayName() + " -> limit: " + queryRule.getLimit(), "ReminderSuggestion");
                    }
                    Integer limit2 = queryRule.getLimit();
                    List list20 = list11;
                    list20.addAll(CollectionsKt.take(arrayList9, limit2 != null ? limit2.intValue() : i11));
                    Integer limit3 = queryRule.getLimit();
                    List listDrop = CollectionsKt.drop(arrayList9, limit3 != null ? limit3.intValue() : i11);
                    List list21 = list3;
                    list21.addAll(listDrop);
                    vX4rr2 = vX4rr5;
                    str4 = str32;
                    str15 = str52;
                    str13 = str50;
                    str5 = str31;
                    rfq3aa8EszJ2B0a = rfq3aa8;
                    list3 = list21;
                    str14 = str51;
                    list11 = list20;
                    str17 = str53;
                    str19 = str33;
                    str16 = str28;
                    list9 = list5;
                    str23 = str34;
                } else {
                    rfq3aa8EszJ2B0a = rfq3aa8;
                    str13 = str24;
                    str14 = str25;
                    str15 = str27;
                    str16 = str28;
                    str17 = str29;
                    str18 = str30;
                    str5 = str31;
                    str4 = str32;
                    str19 = str33;
                }
            } else {
                vX4rr2 = vX4rr2;
                str4 = str4;
                str13 = str24;
                str14 = str25;
                str15 = str27;
                rfq3aa8EszJ2B0a = rfq3aa8EszJ2B0a;
            }
        }
    }

    public final List ivfTYNl(Integer num, List list, Long l10) {
        if (num == null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            p584t4.MY3jR mY3jR = (p584t4.MY3jR) obj;
            long jLongValue = (l10 != null ? l10.longValue() : System.currentTimeMillis()) - (((long) num.intValue()) * BonusExtensionDefaults.MILLIS_PER_DAY);
            Long lZPJpxWz = mY3jR.zPJpxWz();
            if (lZPJpxWz == null || lZPJpxWz.longValue() < jLongValue) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final List oZ7qYn(List list, List list2) {
        List list3 = list;
        if (list3 == null || list3.isEmpty()) {
            return list2;
        }
        List listAXYSYCVY = aXYSYCVY(list);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (listAXYSYCVY.contains(((BgOcqi) obj).aXYSYCVY())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final List osx7Pl0E(List list, List list2, Long l10) {
        List list3 = list;
        if (list3 == null || list3.isEmpty()) {
            return list2;
        }
        try {
            int iIntValue = ((Number) list.get(0)).intValue();
            int iIntValue2 = ((Number) list.get(1)).intValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                p584t4.MY3jR mY3jR = (p584t4.MY3jR) obj;
                Integer numBsO5Vo = mY3jR.bsO5Vo();
                if (numBsO5Vo != null) {
                    int iIntValue3 = numBsO5Vo.intValue();
                    Calendar calendar = Calendar.getInstance();
                    if (l10 != null) {
                        calendar.setTimeInMillis(l10.longValue());
                    }
                    Object objClone = calendar.clone();
                    Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type java.util.Calendar");
                    Calendar calendar2 = (Calendar) objClone;
                    calendar2.add(5, iIntValue);
                    Object objClone2 = calendar.clone();
                    Intrinsics.checkNotNull(objClone2, "null cannot be cast to non-null type java.util.Calendar");
                    Calendar calendar3 = (Calendar) objClone2;
                    calendar3.add(5, iIntValue2);
                    Object objClone3 = calendar.clone();
                    Intrinsics.checkNotNull(objClone3, "null cannot be cast to non-null type java.util.Calendar");
                    Calendar calendar4 = (Calendar) objClone3;
                    calendar4.set(5, RangesKt.coerceAtMost(iIntValue3, calendar4.getActualMaximum(5)));
                    com.paytm.android.pd.tomobilenew.reminders.XbU7b xbU7b = com.paytm.android.pd.tomobilenew.reminders.XbU7b.eszJ2B0a;
                    Long lZPJpxWz = mY3jR.zPJpxWz();
                    Long lOsx7Pl0E = mY3jR.osx7Pl0E();
                    Date dateZDWsfFRp = com.paytm.android.pd.tomobilenew.reminders.XbU7b.zDWsfFRp(xbU7b, iIntValue3, lZPJpxWz, lOsx7Pl0E != null ? lOsx7Pl0E.longValue() : System.currentTimeMillis(), null, 8, null);
                    Jg4Z0Io9.aXYSYCVY("Reminder due Date: should be in between " + calendar2.getTime() + " and " + calendar3.getTime(), "RangeCalc");
                    Jg4Z0Io9.aXYSYCVY("Reminder Date for " + mY3jR.jAM6dcNA() + " -> " + dateZDWsfFRp, "RangeCalc");
                    Date time = calendar2.getTime();
                    Date time2 = calendar3.getTime();
                    Intrinsics.checkNotNullExpressionValue(time2, "getTime(...)");
                    if (dateZDWsfFRp.compareTo(time2) <= 0 && dateZDWsfFRp.compareTo(time) >= 0) {
                        arrayList.add(obj);
                    }
                }
            }
            return arrayList;
        } catch (Exception unused) {
            return list2;
        }
    }

    public final List rjljd6i(List list, Long l10) {
        Date date = l10 != null ? new Date(l10.longValue()) : null;
        List<p584t4.MY3jR> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (p584t4.MY3jR mY3jR : list2) {
            arrayList.add(mY3jR.bsO5Vo() == null ? new BgOcqi(mY3jR, com.paytm.android.pd.tomobilenew.reminders.N1vNRFSd.NONE) : new BgOcqi(mY3jR, com.paytm.android.pd.tomobilenew.reminders.XbU7b.eszJ2B0a.ivfTYNl(mY3jR.bsO5Vo().intValue(), mY3jR.zPJpxWz(), date)));
        }
        return CollectionsKt.sortedWith(arrayList, new MY3jR());
    }

    public final List zDWsfFRp(List list, Integer num) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            int iJdF33N = ((p584t4.MY3jR) obj).jdF33N();
            if (num != null && iJdF33N == num.intValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean zPJpxWz(QueryRule queryRule) {
        List<Integer> recurrance = queryRule.getRecurrance();
        Integer limit = queryRule.getLimit();
        Integer type = queryRule.getType();
        if (limit != null && limit.intValue() == 0) {
            Jg4Z0Io9.aXYSYCVY("Limit is 0 for rule id: " + queryRule.getRuleID(), "RuleValidation");
            return false;
        }
        if (type == null) {
            Jg4Z0Io9.aXYSYCVY("Type is null for rule id: " + queryRule.getRuleID(), "RuleValidation");
            return false;
        }
        if (recurrance != null) {
            if (recurrance.size() != 2) {
                Jg4Z0Io9.aXYSYCVY("Recurrence size is not 2 for rule id: " + queryRule.getRuleID(), "RuleValidation");
                return false;
            }
            if (recurrance.get(0).intValue() > recurrance.get(1).intValue()) {
                Jg4Z0Io9.aXYSYCVY("Recurrence start is greater than end for rule id: " + queryRule.getRuleID(), "RuleValidation");
                return false;
            }
            if (recurrance.get(0).intValue() > 0 || recurrance.get(1).intValue() < 0) {
                Jg4Z0Io9.aXYSYCVY("Recurrence start is greater than 0 or end is less than 0 for rule id: " + queryRule.getRuleID(), "RuleValidation");
                return false;
            }
        }
        return true;
    }
}
