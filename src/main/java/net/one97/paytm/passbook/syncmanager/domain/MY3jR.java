package net.one97.paytm.passbook.syncmanager.domain;

import Mg.PaymentHistoryTransactionItems;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class MY3jR {
    public final net.one97.paytm.passbook.caching.db.uthListing.AAnYcst aXYSYCVY;
    public final p325ki.MY3jR eszJ2B0a;

    /* JADX INFO: renamed from: net.one97.paytm.passbook.syncmanager.domain.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1763MY3jR extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C1763MY3jR(Continuation<? super C1763MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.eLbhX59K(null, this);
        }
    }

    public MY3jR(p325ki.MY3jR repository, net.one97.paytm.passbook.caching.db.uthListing.AAnYcst uthListingCacheRules) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(uthListingCacheRules, "uthListingCacheRules");
        this.eszJ2B0a = repository;
        this.aXYSYCVY = uthListingCacheRules;
    }

    public final Object aXYSYCVY(Continuation continuation) {
        return this.aXYSYCVY.myMyVU(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eLbhX59K(ArrayList arrayList, Continuation continuation) {
        C1763MY3jR c1763MY3jR;
        if (continuation instanceof C1763MY3jR) {
            c1763MY3jR = (C1763MY3jR) continuation;
            int i10 = c1763MY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1763MY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                c1763MY3jR = new C1763MY3jR(continuation);
            }
        } else {
            c1763MY3jR = new C1763MY3jR(continuation);
        }
        Object objSgXstV = c1763MY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c1763MY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objSgXstV);
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                PaymentHistoryTransactionItems paymentHistoryTransactionItems = (PaymentHistoryTransactionItems) it2.next();
                arrayList2.add(Zg.AAnYcst.eszJ2B0a.eszJ2B0a(paymentHistoryTransactionItems));
                arrayList3.addAll(Zg.MY3jR.eszJ2B0a.eszJ2B0a(paymentHistoryTransactionItems));
            }
            net.one97.paytm.passbook.caching.db.uthListing.AAnYcst aAnYcst = this.aXYSYCVY;
            c1763MY3jR.label = 1;
            objSgXstV = aAnYcst.sgXstV(arrayList2, arrayList3, c1763MY3jR);
            if (objSgXstV == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objSgXstV);
        }
        List list = (List) objSgXstV;
        if (list != null) {
            return Boxing.boxInt(list.size());
        }
        return null;
    }

    public final Object eszJ2B0a(Continuation continuation) {
        return this.aXYSYCVY.n84TFkA9(continuation);
    }
}
