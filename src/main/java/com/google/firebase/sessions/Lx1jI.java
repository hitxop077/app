package com.google.firebase.sessions;

import android.app.Application;
import android.content.Context;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Lx1jI {
    public static final AAnYcst eLbhX59K = new AAnYcst(null);
    public final com.google.firebase.sessions.settings.XbU7b aXYSYCVY;
    public final p183g.W7Cnq5 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ CoroutineContext $backgroundDispatcher;
        final /* synthetic */ AfGFIA $lifecycleServiceBinder;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(CoroutineContext coroutineContext, AfGFIA afGFIA, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$backgroundDispatcher = coroutineContext;
            this.$lifecycleServiceBinder = afGFIA;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Lx1jI.this.new MY3jR(this.$backgroundDispatcher, this.$lifecycleServiceBinder, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x0064, code lost:
        
            if (r5.dUI84(r4) == r0) goto L25;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r5)
                goto L67
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L2c
            L1e:
                kotlin.ResultKt.throwOnFailure(r5)
                com.google.firebase.sessions.api.MY3jR r5 = com.google.firebase.sessions.api.MY3jR.eszJ2B0a
                r4.label = r3
                java.lang.Object r5 = r5.eLbhX59K(r4)
                if (r5 != r0) goto L2c
                goto L66
            L2c:
                java.util.Map r5 = (java.util.Map) r5
                java.util.Collection r5 = r5.values()
                java.lang.Iterable r5 = (java.lang.Iterable) r5
                boolean r1 = r5 instanceof java.util.Collection
                if (r1 == 0) goto L42
                r1 = r5
                java.util.Collection r1 = (java.util.Collection) r1
                boolean r1 = r1.isEmpty()
                if (r1 == 0) goto L42
                goto L93
            L42:
                java.util.Iterator r5 = r5.iterator()
            L46:
                boolean r1 = r5.hasNext()
                if (r1 == 0) goto L93
                java.lang.Object r1 = r5.next()
                com.google.firebase.sessions.api.AAnYcst r1 = (com.google.firebase.sessions.api.AAnYcst) r1
                boolean r1 = r1.eszJ2B0a()
                if (r1 == 0) goto L46
                com.google.firebase.sessions.Lx1jI r5 = com.google.firebase.sessions.Lx1jI.this
                com.google.firebase.sessions.settings.XbU7b r5 = com.google.firebase.sessions.Lx1jI.aXYSYCVY(r5)
                r4.label = r2
                java.lang.Object r5 = r5.dUI84(r4)
                if (r5 != r0) goto L67
            L66:
                return r0
            L67:
                com.google.firebase.sessions.Lx1jI r5 = com.google.firebase.sessions.Lx1jI.this
                com.google.firebase.sessions.settings.XbU7b r5 = com.google.firebase.sessions.Lx1jI.aXYSYCVY(r5)
                boolean r5 = r5.zDWsfFRp()
                if (r5 != 0) goto L74
                goto L93
            L74:
                com.google.firebase.sessions.EY5bX r5 = new com.google.firebase.sessions.EY5bX
                kotlin.coroutines.CoroutineContext r0 = r4.$backgroundDispatcher
                r5.<init>(r0)
                com.google.firebase.sessions.AfGFIA r0 = r4.$lifecycleServiceBinder
                r5.rjljd6i(r0)
                com.google.firebase.sessions.I1KGSb0S r0 = com.google.firebase.sessions.I1KGSb0S.njNibPNp
                r0.zDWsfFRp(r5)
                com.google.firebase.sessions.Lx1jI r5 = com.google.firebase.sessions.Lx1jI.this
                g.W7Cnq5 r5 = com.google.firebase.sessions.Lx1jI.eszJ2B0a(r5)
                com.google.firebase.sessions.JQAVH r0 = new com.google.firebase.sessions.JQAVH
                r0.<init>()
                r5.oZ7qYn(r0)
            L93:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.sessions.Lx1jI.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public Lx1jI(p183g.W7Cnq5 firebaseApp, com.google.firebase.sessions.settings.XbU7b settings, CoroutineContext backgroundDispatcher, AfGFIA lifecycleServiceBinder) {
        Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(lifecycleServiceBinder, "lifecycleServiceBinder");
        this.eszJ2B0a = firebaseApp;
        this.aXYSYCVY = settings;
        Context applicationContext = firebaseApp.q1ORKN().getApplicationContext();
        if (!(applicationContext instanceof Application)) {
            applicationContext.getClass().toString();
        } else {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(I1KGSb0S.njNibPNp);
            kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(backgroundDispatcher), null, null, new MY3jR(backgroundDispatcher, lifecycleServiceBinder, null), 3, null);
        }
    }
}
