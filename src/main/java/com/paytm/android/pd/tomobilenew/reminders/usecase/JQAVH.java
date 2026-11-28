package com.paytm.android.pd.tomobilenew.reminders.usecase;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatUserType;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class JQAVH implements Lx1jI {
    public final com.paytm.android.pd.common.repo.MY3jR aXYSYCVY;
    public final UjGBKKw eLbhX59K;
    public final O3.RFQ3AA8 eszJ2B0a;
    public final QLaNltKD zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.reminders.usecase.JQAVH$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1137MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ JQAVH njNibPNp;

            /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.reminders.usecase.JQAVH$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            /* JADX INFO: loaded from: classes9.dex */
            public static final class C1138MY3jR extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;

                public C1138MY3jR(Continuation<? super C1138MY3jR> continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C1137MY3jR.this.emit(null, this);
                }
            }

            public C1137MY3jR(JQAVH jqavh) {
                this.njNibPNp = jqavh;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:39:0x00c0, code lost:
            
                if (r7.f4bPf(r8, r0) == r1) goto L40;
             */
            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object emit(O3.MY3jR r7, kotlin.coroutines.Continuation r8) {
                /*
                    Method dump skipped, instruction units count: 201
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.pd.tomobilenew.reminders.usecase.JQAVH.MY3jR.C1137MY3jR.emit(O3.MY3jR, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return JQAVH.this.new MY3jR(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWZgyCN88q = JQAVH.this.eszJ2B0a.zgyCN88q();
                C1137MY3jR c1137MY3jR = new C1137MY3jR(JQAVH.this);
                this.label = 1;
                if (hicDZWZgyCN88q.collect(c1137MY3jR, this) == coroutine_suspended) {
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

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public JQAVH(O3.RFQ3AA8 communicator, com.paytm.android.pd.common.repo.MY3jR repo, UjGBKKw ioDispatcher) {
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        Intrinsics.checkNotNullParameter(repo, "repo");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.eszJ2B0a = communicator;
        this.aXYSYCVY = repo;
        this.eLbhX59K = ioDispatcher;
        this.zDWsfFRp = YcaGN.eszJ2B0a(ioDispatcher);
    }

    @Override // com.paytm.android.pd.tomobilenew.reminders.usecase.Lx1jI
    public void invoke() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.zDWsfFRp, null, null, new MY3jR(null), 3, null);
    }

    public final String zDWsfFRp(String str) {
        if (str != null && str.length() != 0) {
            try {
                return ChatUserType.valueOf(str).name();
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
