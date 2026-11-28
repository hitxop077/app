package net.one97.paytm.passbook.uthlisting.domain.usercase;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.caching.db.uthListing.ROakya;
import net.one97.paytm.passbook.utility.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class MY3jR {
    public final net.one97.paytm.passbook.caching.db.uthListing.AAnYcst eszJ2B0a;

    /* JADX INFO: renamed from: net.one97.paytm.passbook.uthlisting.domain.usercase.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1787MY3jR extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C1787MY3jR(Continuation<? super C1787MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.eszJ2B0a(this);
        }
    }

    public MY3jR(net.one97.paytm.passbook.caching.db.uthListing.AAnYcst uthListingCacheRules) {
        Intrinsics.checkNotNullParameter(uthListingCacheRules, "uthListingCacheRules");
        this.eszJ2B0a = uthListingCacheRules;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eszJ2B0a(Continuation continuation) {
        C1787MY3jR c1787MY3jR;
        MY3jR mY3jR;
        List list;
        if (continuation instanceof C1787MY3jR) {
            c1787MY3jR = (C1787MY3jR) continuation;
            int i10 = c1787MY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1787MY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                c1787MY3jR = new C1787MY3jR(continuation);
            }
        } else {
            c1787MY3jR = new C1787MY3jR(continuation);
        }
        Object objZPJpxWz = c1787MY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c1787MY3jR.label;
        if (i11 != 0) {
            if (i11 == 1) {
                mY3jR = (MY3jR) c1787MY3jR.L$0;
                ResultKt.throwOnFailure(objZPJpxWz);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) c1787MY3jR.L$0;
                ResultKt.throwOnFailure(objZPJpxWz);
            }
            if (!list.isEmpty()) {
                net.one97.paytm.passbook.AAnYcst.aXYSYCVY().publishDeletedOfflineTxn(list);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(objZPJpxWz);
        if (!GTMLoader.eszJ2B0a.o8XBpFs()) {
            return Unit.INSTANCE;
        }
        net.one97.paytm.passbook.caching.db.uthListing.AAnYcst aAnYcst = this.eszJ2B0a;
        c1787MY3jR.L$0 = this;
        c1787MY3jR.label = 1;
        objZPJpxWz = aAnYcst.zPJpxWz(c1787MY3jR);
        if (objZPJpxWz != coroutine_suspended) {
            mY3jR = this;
        }
        return coroutine_suspended;
        List listEmptyList = (List) objZPJpxWz;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        if (listEmptyList.isEmpty()) {
            return Unit.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = listEmptyList.iterator();
        while (it2.hasNext()) {
            String strJdF33N = ((ROakya) it2.next()).jdF33N();
            if (strJdF33N.length() <= 0) {
                strJdF33N = null;
            }
            if (strJdF33N != null) {
                arrayList.add(strJdF33N);
            }
        }
        net.one97.paytm.passbook.caching.db.uthListing.AAnYcst aAnYcst2 = mY3jR.eszJ2B0a;
        c1787MY3jR.L$0 = arrayList;
        c1787MY3jR.label = 2;
        if (aAnYcst2.zDWsfFRp(c1787MY3jR) != coroutine_suspended) {
            list = arrayList;
            if (!list.isEmpty()) {
                net.one97.paytm.passbook.AAnYcst.aXYSYCVY().publishDeletedOfflineTxn(list);
            }
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }
}
