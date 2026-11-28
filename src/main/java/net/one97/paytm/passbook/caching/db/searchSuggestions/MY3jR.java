package net.one97.paytm.passbook.caching.db.searchSuggestions;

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
public final class MY3jR {
    public PassbookCacheDB aXYSYCVY;
    public QLaNltKD eLbhX59K;
    public Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ net.one97.paytm.passbook.caching.db.searchSuggestions.AAnYcst $searchSuggestionsCache;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(net.one97.paytm.passbook.caching.db.searchSuggestions.AAnYcst aAnYcst, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$searchSuggestionsCache = aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new AAnYcst(this.$searchSuggestionsCache, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PassbookCacheDB passbookCacheDB;
            net.one97.paytm.passbook.caching.db.searchSuggestions.RFQ3AA8 rfq3aa8SMxPLer;
            net.one97.paytm.passbook.caching.db.searchSuggestions.RFQ3AA8 rfq3aa8SMxPLer2;
            net.one97.paytm.passbook.caching.db.searchSuggestions.RFQ3AA8 rfq3aa8SMxPLer3;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                PassbookCacheDB passbookCacheDB2 = MY3jR.this.aXYSYCVY;
                if (passbookCacheDB2 != null && (rfq3aa8SMxPLer3 = passbookCacheDB2.sMxPLer()) != null) {
                    rfq3aa8SMxPLer3.eszJ2B0a(this.$searchSuggestionsCache);
                }
                PassbookCacheDB passbookCacheDB3 = MY3jR.this.aXYSYCVY;
                if (((passbookCacheDB3 == null || (rfq3aa8SMxPLer2 = passbookCacheDB3.sMxPLer()) == null) ? 0 : rfq3aa8SMxPLer2.zDWsfFRp()) > 5 && (passbookCacheDB = MY3jR.this.aXYSYCVY) != null && (rfq3aa8SMxPLer = passbookCacheDB.sMxPLer()) != null) {
                    rfq3aa8SMxPLer.eLbhX59K();
                }
            } catch (Exception e10) {
                Ac.HicDZW.zDWsfFRp(e10);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.passbook.caching.db.searchSuggestions.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1730MY3jR extends SuspendLambda implements Function2 {
        int label;

        public C1730MY3jR(Continuation<? super C1730MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new C1730MY3jR(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            net.one97.paytm.passbook.caching.db.searchSuggestions.RFQ3AA8 rfq3aa8SMxPLer;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PassbookCacheDB passbookCacheDB = MY3jR.this.aXYSYCVY;
            if (passbookCacheDB == null || (rfq3aa8SMxPLer = passbookCacheDB.sMxPLer()) == null) {
                return null;
            }
            return rfq3aa8SMxPLer.ivfTYNl();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super List<net.one97.paytm.passbook.caching.db.searchSuggestions.AAnYcst>> continuation) {
            return ((C1730MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Xg.RFQ3AA8 $searchSuggestionsCache;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Xg.RFQ3AA8 rfq3aa8, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$searchSuggestionsCache = rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new RFQ3AA8(this.$searchSuggestionsCache, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            net.one97.paytm.passbook.caching.db.searchSuggestions.RFQ3AA8 rfq3aa8SMxPLer;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PassbookCacheDB passbookCacheDB = MY3jR.this.aXYSYCVY;
            if (passbookCacheDB == null || (rfq3aa8SMxPLer = passbookCacheDB.sMxPLer()) == null) {
                return null;
            }
            Xg.RFQ3AA8 rfq3aa8 = this.$searchSuggestionsCache;
            Intrinsics.checkNotNull(rfq3aa8, "null cannot be cast to non-null type net.one97.paytm.passbook.caching.db.searchSuggestions.SearchSuggestionsCache");
            rfq3aa8SMxPLer.aXYSYCVY(((net.one97.paytm.passbook.caching.db.searchSuggestions.AAnYcst) rfq3aa8).eLbhX59K());
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public MY3jR(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
        this.aXYSYCVY = PassbookCacheDB.INSTANCE.eLbhX59K(context);
        this.eLbhX59K = YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY());
    }

    public final Object aXYSYCVY(Continuation continuation) {
        return Lx1jI.aXYSYCVY(this.eLbhX59K, null, null, new C1730MY3jR(null), 3, null).rjljd6i(continuation);
    }

    public final Object eLbhX59K(net.one97.paytm.passbook.caching.db.searchSuggestions.AAnYcst aAnYcst, Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new AAnYcst(aAnYcst, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final Object zDWsfFRp(Xg.RFQ3AA8 rfq3aa8, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new RFQ3AA8(rfq3aa8, null), continuation);
    }
}
