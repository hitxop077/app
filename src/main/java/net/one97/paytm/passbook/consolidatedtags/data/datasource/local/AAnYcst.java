package net.one97.paytm.passbook.consolidatedtags.data.datasource.local;

import android.content.Context;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.passbook.caching.db.PassbookCacheDB;
import net.one97.paytm.passbook.caching.db.uthListing.TagSpendAggregate;
import net.one97.paytm.passbook.consolidatedtags.domain.usecase.N1vNRFSd;
import net.one97.paytm.passbook.utility.GTMLoader;
import p170fh.UserTagAmountSummary;
import p170fh.UserTagSummary;
import p170fh.UserTagSummaryResponse;
import p170fh.UserTagsSummaryData;
import p477pi.HicDZW;
import p477pi.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class AAnYcst implements net.one97.paytm.passbook.consolidatedtags.data.datasource.local.MY3jR {
    public final Context eszJ2B0a;

    /* JADX INFO: renamed from: net.one97.paytm.passbook.consolidatedtags.data.datasource.local.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1738AAnYcst extends ContinuationImpl {
        long J$0;
        long J$1;
        int label;
        /* synthetic */ Object result;

        public C1738AAnYcst(Continuation<? super C1738AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.aXYSYCVY(0L, 0L, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.eszJ2B0a(0L, 0L, null, this);
        }
    }

    public AAnYcst(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // net.one97.paytm.passbook.consolidatedtags.data.datasource.local.MY3jR
    public Object aXYSYCVY(long j10, long j11, Continuation continuation) {
        C1738AAnYcst c1738AAnYcst;
        if (continuation instanceof C1738AAnYcst) {
            c1738AAnYcst = (C1738AAnYcst) continuation;
            int i10 = c1738AAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1738AAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                c1738AAnYcst = new C1738AAnYcst(continuation);
            }
        } else {
            c1738AAnYcst = new C1738AAnYcst(continuation);
        }
        Object objETQUrp = c1738AAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c1738AAnYcst.label;
        boolean z10 = false;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objETQUrp);
            net.one97.paytm.passbook.caching.db.uthListing.AAnYcst aAnYcstZDWsfFRp = zDWsfFRp();
            if (aAnYcstZDWsfFRp == null) {
                return Boxing.boxBoolean(false);
            }
            c1738AAnYcst.J$0 = j10;
            c1738AAnYcst.J$1 = j11;
            c1738AAnYcst.label = 1;
            objETQUrp = aAnYcstZDWsfFRp.eTQUrp(c1738AAnYcst);
            if (objETQUrp == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j11 = c1738AAnYcst.J$1;
            j10 = c1738AAnYcst.J$0;
            ResultKt.throwOnFailure(objETQUrp);
        }
        long jLongValue = ((Number) objETQUrp).longValue();
        if (jLongValue <= 0) {
            return Boxing.boxBoolean(false);
        }
        if (jLongValue < j10 || (j10 <= jLongValue && jLongValue <= j11 && HicDZW.eszJ2B0a.rtsRj() == null)) {
            z10 = true;
        }
        return Boxing.boxBoolean(z10);
    }

    public final UserTagSummaryResponse eLbhX59K(List list) {
        int receivedTxnCount;
        ArrayList<TagSpendAggregate> arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (true) {
            receivedTxnCount = 0;
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            String tag = ((TagSpendAggregate) next).getTag();
            if (((tag == null || StringsKt.isBlank(tag)) ? 1 : 0) == 0) {
                arrayList.add(next);
            }
        }
        List arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (TagSpendAggregate tagSpendAggregate : arrayList) {
            String tag2 = tagSpendAggregate.getTag();
            if (tag2 == null) {
                tag2 = "";
            }
            arrayList2.add(new UserTagSummary(tag2, tagSpendAggregate.getSpentTxnCount(), tagSpendAggregate.getReceivedTxnCount(), ivfTYNl(tagSpendAggregate.getSpentAmt()), ivfTYNl(tagSpendAggregate.getReceivedAmt()), null, null, 96, null));
        }
        if (arrayList2.isEmpty()) {
            arrayList2 = CollectionsKt.plus((Collection<? extends UserTagSummary>) arrayList2, new UserTagSummary(N1vNRFSd.eszJ2B0a.eszJ2B0a(), 0, 0, "0", "0", null, null, 96, null));
            break;
        }
        Iterator it3 = arrayList2.iterator();
        do {
            if (!it3.hasNext()) {
                arrayList2 = CollectionsKt.plus((Collection<? extends UserTagSummary>) arrayList2, new UserTagSummary(N1vNRFSd.eszJ2B0a.eszJ2B0a(), 0, 0, "0", "0", null, null, 96, null));
                break;
            }
        } while (!N1vNRFSd.eszJ2B0a.eLbhX59K(((UserTagSummary) it3.next()).getTag()));
        List list2 = arrayList2;
        Iterator it4 = arrayList.iterator();
        double receivedAmt = 0.0d;
        double spentAmt = 0.0d;
        while (it4.hasNext()) {
            spentAmt += ((TagSpendAggregate) it4.next()).getSpentAmt();
        }
        Double dValueOf = Double.valueOf(spentAmt);
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            receivedAmt += ((TagSpendAggregate) it5.next()).getReceivedAmt();
        }
        Double dValueOf2 = Double.valueOf(receivedAmt);
        Iterator it6 = arrayList.iterator();
        int spentTxnCount = 0;
        while (it6.hasNext()) {
            spentTxnCount += ((TagSpendAggregate) it6.next()).getSpentTxnCount();
        }
        Integer numValueOf = Integer.valueOf(spentTxnCount);
        Iterator it7 = arrayList.iterator();
        while (it7.hasNext()) {
            receivedTxnCount += ((TagSpendAggregate) it7.next()).getReceivedTxnCount();
        }
        return new UserTagSummaryResponse(null, null, null, new UserTagsSummaryData("", "", "", list2, null, new UserTagAmountSummary(dValueOf, dValueOf2, numValueOf, Integer.valueOf(receivedTxnCount), null), true), null, null, 55, null);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    @Override // net.one97.paytm.passbook.consolidatedtags.data.datasource.local.MY3jR
    public Object eszJ2B0a(long j10, long j11, List list, Continuation continuation) {
        MY3jR mY3jR;
        AAnYcst aAnYcst;
        if (continuation instanceof MY3jR) {
            mY3jR = (MY3jR) continuation;
            int i10 = mY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                mY3jR = new MY3jR(continuation);
            }
        } else {
            mY3jR = new MY3jR(continuation);
        }
        MY3jR mY3jR2 = mY3jR;
        Object objZ3luKc = mY3jR2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objZ3luKc);
            net.one97.paytm.passbook.caching.db.uthListing.AAnYcst aAnYcstZDWsfFRp = zDWsfFRp();
            if (aAnYcstZDWsfFRp == null) {
                return null;
            }
            HashMap map = new HashMap();
            if (!list.isEmpty()) {
                map.put("filterIdentifier", Lx1jI.eszJ2B0a.oZ7qYn(list));
            }
            boolean zDSqtT = GTMLoader.eszJ2B0a.dSqtT();
            mY3jR2.L$0 = this;
            mY3jR2.label = 1;
            objZ3luKc = aAnYcstZDWsfFRp.z3luKc(j10, j11, map, zDSqtT, mY3jR2);
            if (objZ3luKc == coroutine_suspended) {
                return coroutine_suspended;
            }
            aAnYcst = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aAnYcst = (AAnYcst) mY3jR2.L$0;
            ResultKt.throwOnFailure(objZ3luKc);
        }
        List list2 = (List) objZ3luKc;
        if (list2 == null) {
            return null;
        }
        return aAnYcst.eLbhX59K(list2);
    }

    public final String ivfTYNl(double d10) {
        String plainString = BigDecimal.valueOf(d10).toPlainString();
        Intrinsics.checkNotNullExpressionValue(plainString, "toPlainString(...)");
        return plainString;
    }

    public final net.one97.paytm.passbook.caching.db.uthListing.AAnYcst zDWsfFRp() {
        net.one97.paytm.passbook.caching.db.uthListing.AAnYcst.MY3jR mY3jR = net.one97.paytm.passbook.caching.db.uthListing.AAnYcst.aXYSYCVY;
        PassbookCacheDB.Companion companion = PassbookCacheDB.INSTANCE;
        Context applicationContext = this.eszJ2B0a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.eszJ2B0a(companion.eLbhX59K(applicationContext));
    }
}
