package net.one97.paytm.passbook.caching.db.upiSearchSuggestions;

import android.content.Context;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.passbook.caching.db.PassbookCacheDB;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class AAnYcst {
    public PassbookCacheDB aXYSYCVY;
    public QLaNltKD eLbhX59K;
    public Context eszJ2B0a;

    /* JADX INFO: renamed from: net.one97.paytm.passbook.caching.db.upiSearchSuggestions.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1731AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ String $upiIdentifier;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1731AAnYcst(String str, Continuation<? super C1731AAnYcst> continuation) {
            super(2, continuation);
            this.$upiIdentifier = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new C1731AAnYcst(this.$upiIdentifier, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            net.one97.paytm.passbook.caching.db.upiSearchSuggestions.RFQ3AA8 rfq3aa8C1pvtY;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PassbookCacheDB passbookCacheDB = AAnYcst.this.aXYSYCVY;
            if (passbookCacheDB == null || (rfq3aa8C1pvtY = passbookCacheDB.c1pvtY()) == null) {
                return null;
            }
            return rfq3aa8C1pvtY.eszJ2B0a(this.$upiIdentifier);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super List<net.one97.paytm.passbook.caching.db.upiSearchSuggestions.MY3jR>> continuation) {
            return ((C1731AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ net.one97.paytm.passbook.caching.db.upiSearchSuggestions.MY3jR $searchSuggestionsCache;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(net.one97.paytm.passbook.caching.db.upiSearchSuggestions.MY3jR mY3jR, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$searchSuggestionsCache = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new MY3jR(this.$searchSuggestionsCache, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            net.one97.paytm.passbook.caching.db.upiSearchSuggestions.RFQ3AA8 rfq3aa8C1pvtY;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PassbookCacheDB passbookCacheDB = AAnYcst.this.aXYSYCVY;
            if (passbookCacheDB == null || (rfq3aa8C1pvtY = passbookCacheDB.c1pvtY()) == null) {
                return null;
            }
            rfq3aa8C1pvtY.aXYSYCVY(this.$searchSuggestionsCache.eLbhX59K());
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ net.one97.paytm.passbook.caching.db.upiSearchSuggestions.MY3jR $searchSuggestionsCache;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(net.one97.paytm.passbook.caching.db.upiSearchSuggestions.MY3jR mY3jR, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$searchSuggestionsCache = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new RFQ3AA8(this.$searchSuggestionsCache, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PassbookCacheDB passbookCacheDB;
            net.one97.paytm.passbook.caching.db.upiSearchSuggestions.RFQ3AA8 rfq3aa8C1pvtY;
            net.one97.paytm.passbook.caching.db.upiSearchSuggestions.RFQ3AA8 rfq3aa8C1pvtY2;
            net.one97.paytm.passbook.caching.db.upiSearchSuggestions.RFQ3AA8 rfq3aa8C1pvtY3;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PassbookCacheDB passbookCacheDB2 = AAnYcst.this.aXYSYCVY;
            if (passbookCacheDB2 != null && (rfq3aa8C1pvtY3 = passbookCacheDB2.c1pvtY()) != null) {
                rfq3aa8C1pvtY3.ivfTYNl(this.$searchSuggestionsCache);
            }
            PassbookCacheDB passbookCacheDB3 = AAnYcst.this.aXYSYCVY;
            if (((passbookCacheDB3 == null || (rfq3aa8C1pvtY2 = passbookCacheDB3.c1pvtY()) == null) ? 0 : rfq3aa8C1pvtY2.eLbhX59K(this.$searchSuggestionsCache.osx7Pl0E())) > 5 && (passbookCacheDB = AAnYcst.this.aXYSYCVY) != null && (rfq3aa8C1pvtY = passbookCacheDB.c1pvtY()) != null) {
                rfq3aa8C1pvtY.zDWsfFRp(this.$searchSuggestionsCache.osx7Pl0E());
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public AAnYcst(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
        this.aXYSYCVY = PassbookCacheDB.INSTANCE.eLbhX59K(context);
        this.eLbhX59K = YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY());
    }

    public final Object aXYSYCVY(net.one97.paytm.passbook.caching.db.upiSearchSuggestions.MY3jR mY3jR, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new MY3jR(mY3jR, null), continuation);
    }

    public final Object eLbhX59K(String str, Continuation continuation) {
        return Lx1jI.aXYSYCVY(this.eLbhX59K, null, null, new C1731AAnYcst(str, null), 3, null).rjljd6i(continuation);
    }

    public final Object zDWsfFRp(net.one97.paytm.passbook.caching.db.upiSearchSuggestions.MY3jR mY3jR, Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new RFQ3AA8(mY3jR, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }
}
