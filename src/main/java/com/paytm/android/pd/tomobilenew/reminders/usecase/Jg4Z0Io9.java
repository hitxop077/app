package com.paytm.android.pd.tomobilenew.reminders.usecase;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Jg4Z0Io9 implements JmXmcSi {
    public final UjGBKKw aXYSYCVY;
    public final com.paytm.android.pd.common.repo.MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ List<p584t4.MY3jR> $reminderEntries;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        final /* synthetic */ Jg4Z0Io9 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(List<p584t4.MY3jR> list, Jg4Z0Io9 jg4Z0Io9, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$reminderEntries = list;
            this.this$0 = jg4Z0Io9;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$reminderEntries, this.this$0, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:45:0x0185  */
        /* JADX WARN: Code duplicated, block: B:47:0x01b8  */
        /* JADX WARN: Code duplicated, block: B:50:0x01d6  */
        /* JADX WARN: Code duplicated, block: B:53:0x01e0  */
        /* JADX WARN: Code duplicated, block: B:54:0x01e7  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x01d6 -> B:11:0x0048). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x022c -> B:57:0x022e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r44) {
            /*
                Method dump skipped, instruction units count: 636
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.pd.tomobilenew.reminders.usecase.Jg4Z0Io9.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public Jg4Z0Io9(com.paytm.android.pd.common.repo.MY3jR repo, UjGBKKw ioDispatcher) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.eszJ2B0a = repo;
        this.aXYSYCVY = ioDispatcher;
    }

    @Override // com.paytm.android.pd.tomobilenew.reminders.usecase.JmXmcSi
    public Object eszJ2B0a(List list, Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(this.aXYSYCVY, new MY3jR(list, this, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }
}
