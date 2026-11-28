package net.one97.paytm.passbook.caching.db.uthDetailsFeedback;

import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.HicDZW;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.passbook.caching.db.PassbookCacheDB;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class GU39Hcg {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final int eLbhX59K = 8;
    public static volatile GU39Hcg zDWsfFRp;
    public PassbookCacheDB eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ String $txnID;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String str, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$txnID = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GU39Hcg.this.new AAnYcst(this.$txnID, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            net.one97.paytm.passbook.caching.db.uthDetailsFeedback.MY3jR mY3jRN84TFkA9;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                PassbookCacheDB passbookCacheDBELbhX59K = GU39Hcg.this.eLbhX59K();
                if (passbookCacheDBELbhX59K == null || (mY3jRN84TFkA9 = passbookCacheDBELbhX59K.n84TFkA9()) == null) {
                    return null;
                }
                String str = this.$txnID;
                this.label = 1;
                obj = mY3jRN84TFkA9.zDWsfFRp(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return (W7Cnq5) obj;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super W7Cnq5> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GU39Hcg eszJ2B0a(PassbookCacheDB passbookCacheDB) {
            if (GU39Hcg.zDWsfFRp == null) {
                synchronized (Reflection.getOrCreateKotlinClass(net.one97.paytm.passbook.caching.db.uthListing.AAnYcst.class)) {
                    try {
                        if (GU39Hcg.zDWsfFRp == null) {
                            GU39Hcg.zDWsfFRp = new GU39Hcg(passbookCacheDB);
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            Objects.toString(GU39Hcg.zDWsfFRp);
            return GU39Hcg.zDWsfFRp;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $cacheCapacity;
        final /* synthetic */ W7Cnq5 $feedbackUthDetails;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(W7Cnq5 w7Cnq5, int i10, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$feedbackUthDetails = w7Cnq5;
            this.$cacheCapacity = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GU39Hcg.this.new RFQ3AA8(this.$feedbackUthDetails, this.$cacheCapacity, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x005f  */
        /* JADX WARN: Code duplicated, block: B:30:0x0064  */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0056, code lost:
        
            if (r6 == r0) goto L39;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x007d, code lost:
        
            if (r6.eszJ2B0a(r5) == r0) goto L39;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L26
                if (r1 == r4) goto L22
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                kotlin.ResultKt.throwOnFailure(r6)
                goto L80
            L16:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1e:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L59
            L22:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L42
            L26:
                kotlin.ResultKt.throwOnFailure(r6)
                net.one97.paytm.passbook.caching.db.uthDetailsFeedback.GU39Hcg r6 = net.one97.paytm.passbook.caching.db.uthDetailsFeedback.GU39Hcg.this
                net.one97.paytm.passbook.caching.db.PassbookCacheDB r6 = r6.eLbhX59K()
                if (r6 == 0) goto L42
                net.one97.paytm.passbook.caching.db.uthDetailsFeedback.MY3jR r6 = r6.n84TFkA9()
                if (r6 == 0) goto L42
                net.one97.paytm.passbook.caching.db.uthDetailsFeedback.W7Cnq5 r1 = r5.$feedbackUthDetails
                r5.label = r4
                java.lang.Object r6 = r6.aXYSYCVY(r1, r5)
                if (r6 != r0) goto L42
                goto L7f
            L42:
                net.one97.paytm.passbook.caching.db.uthDetailsFeedback.GU39Hcg r6 = net.one97.paytm.passbook.caching.db.uthDetailsFeedback.GU39Hcg.this
                net.one97.paytm.passbook.caching.db.PassbookCacheDB r6 = r6.eLbhX59K()
                if (r6 == 0) goto L5c
                net.one97.paytm.passbook.caching.db.uthDetailsFeedback.MY3jR r6 = r6.n84TFkA9()
                if (r6 == 0) goto L5c
                r5.label = r3
                java.lang.Object r6 = r6.eLbhX59K(r5)
                if (r6 != r0) goto L59
                goto L7f
            L59:
                java.lang.Integer r6 = (java.lang.Integer) r6
                goto L5d
            L5c:
                r6 = 0
            L5d:
                if (r6 == 0) goto L64
                int r6 = r6.intValue()
                goto L65
            L64:
                r6 = 0
            L65:
                int r1 = r5.$cacheCapacity
                if (r6 <= r1) goto L80
                net.one97.paytm.passbook.caching.db.uthDetailsFeedback.GU39Hcg r6 = net.one97.paytm.passbook.caching.db.uthDetailsFeedback.GU39Hcg.this
                net.one97.paytm.passbook.caching.db.PassbookCacheDB r6 = r6.eLbhX59K()
                if (r6 == 0) goto L80
                net.one97.paytm.passbook.caching.db.uthDetailsFeedback.MY3jR r6 = r6.n84TFkA9()
                if (r6 == 0) goto L80
                r5.label = r2
                java.lang.Object r6 = r6.eszJ2B0a(r5)
                if (r6 != r0) goto L80
            L7f:
                return r0
            L80:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.caching.db.uthDetailsFeedback.GU39Hcg.RFQ3AA8.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public GU39Hcg(PassbookCacheDB passbookCacheDB) {
        this.eszJ2B0a = passbookCacheDB;
    }

    public final PassbookCacheDB eLbhX59K() {
        return this.eszJ2B0a;
    }

    public final Object ivfTYNl(W7Cnq5 w7Cnq5, int i10, Continuation continuation) {
        Object objDUI84 = HicDZW.dUI84(Q5YIo.aXYSYCVY(), new RFQ3AA8(w7Cnq5, i10, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final Object zDWsfFRp(String str, Continuation continuation) {
        return HicDZW.dUI84(Q5YIo.aXYSYCVY(), new AAnYcst(str, null), continuation);
    }
}
