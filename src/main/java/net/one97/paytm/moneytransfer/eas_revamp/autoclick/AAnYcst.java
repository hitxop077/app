package net.one97.paytm.moneytransfer.eas_revamp.autoclick;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst {
    public final Function0 aXYSYCVY;
    public String dUI84;
    public final long eLbhX59K;
    public final QLaNltKD eszJ2B0a;
    public final CWlPQz9u ivfTYNl;
    public final Set oZ7qYn;
    public IDClkQ0 osx7Pl0E;
    public net.one97.paytm.moneytransfer.eas_revamp.autoclick.MY3jR rjljd6i;
    public final ItX6BnZf zDWsfFRp;
    public static final MY3jR zPJpxWz = new MY3jR(null);
    public static final int qLLw0g = 8;

    /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.eas_revamp.autoclick.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1652AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ long $countdownDurationMs;
        final /* synthetic */ boolean $showFingerprint;
        final /* synthetic */ long $startDelayMs;
        final /* synthetic */ String $transactionId;
        long J$0;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ AAnYcst this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1652AAnYcst(long j10, AAnYcst aAnYcst, boolean z10, long j11, String str, Continuation<? super C1652AAnYcst> continuation) {
            super(2, continuation);
            this.$startDelayMs = j10;
            this.this$0 = aAnYcst;
            this.$showFingerprint = z10;
            this.$countdownDurationMs = j11;
            this.$transactionId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C1652AAnYcst c1652AAnYcst = new C1652AAnYcst(this.$startDelayMs, this.this$0, this.$showFingerprint, this.$countdownDurationMs, this.$transactionId, continuation);
            c1652AAnYcst.L$0 = obj;
            return c1652AAnYcst;
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0041, code lost:
        
            if (kotlinx.coroutines.VX4rr.aXYSYCVY(r7, r10) == r0) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0077, code lost:
        
            if (kotlinx.coroutines.VX4rr.aXYSYCVY(r6, r10) == r0) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0079, code lost:
        
            return r0;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0077 -> B:23:0x007a). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r10.label
                r2 = 0
                r3 = 0
                r5 = 2
                r6 = 1
                if (r1 == 0) goto L2b
                if (r1 == r6) goto L23
                if (r1 != r5) goto L1b
                long r3 = r10.J$0
                java.lang.Object r1 = r10.L$0
                kotlinx.coroutines.QLaNltKD r1 = (kotlinx.coroutines.QLaNltKD) r1
                kotlin.ResultKt.throwOnFailure(r11)
                goto L7a
            L1b:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L23:
                java.lang.Object r1 = r10.L$0
                kotlinx.coroutines.QLaNltKD r1 = (kotlinx.coroutines.QLaNltKD) r1
                kotlin.ResultKt.throwOnFailure(r11)
                goto L44
            L2b:
                kotlin.ResultKt.throwOnFailure(r11)
                java.lang.Object r11 = r10.L$0
                r1 = r11
                kotlinx.coroutines.QLaNltKD r1 = (kotlinx.coroutines.QLaNltKD) r1
                long r7 = r10.$startDelayMs
                int r11 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
                if (r11 <= 0) goto L44
                r10.L$0 = r1
                r10.label = r6
                java.lang.Object r11 = kotlinx.coroutines.VX4rr.aXYSYCVY(r7, r10)
                if (r11 != r0) goto L44
                goto L79
            L44:
                net.one97.paytm.moneytransfer.eas_revamp.autoclick.AAnYcst r11 = r10.this$0
                kotlinx.coroutines.flow.ItX6BnZf r11 = net.one97.paytm.moneytransfer.eas_revamp.autoclick.AAnYcst.zDWsfFRp(r11)
                net.one97.paytm.moneytransfer.eas_revamp.autoclick.VI3TfJlk$MY3jR r6 = new net.one97.paytm.moneytransfer.eas_revamp.autoclick.VI3TfJlk$MY3jR
                boolean r7 = r10.$showFingerprint
                r6.<init>(r2, r7)
                r11.setValue(r6)
            L54:
                long r6 = r10.$countdownDurationMs
                int r11 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
                if (r11 >= 0) goto L9d
                boolean r11 = kotlinx.coroutines.YcaGN.rjljd6i(r1)
                if (r11 == 0) goto L9d
                net.one97.paytm.moneytransfer.eas_revamp.autoclick.AAnYcst r11 = r10.this$0
                long r6 = net.one97.paytm.moneytransfer.eas_revamp.autoclick.AAnYcst.eLbhX59K(r11)
                long r8 = r10.$countdownDurationMs
                long r8 = r8 - r3
                long r6 = kotlin.ranges.RangesKt.coerceAtMost(r6, r8)
                r10.L$0 = r1
                r10.J$0 = r3
                r10.label = r5
                java.lang.Object r11 = kotlinx.coroutines.VX4rr.aXYSYCVY(r6, r10)
                if (r11 != r0) goto L7a
            L79:
                return r0
            L7a:
                net.one97.paytm.moneytransfer.eas_revamp.autoclick.AAnYcst r11 = r10.this$0
                long r6 = net.one97.paytm.moneytransfer.eas_revamp.autoclick.AAnYcst.eLbhX59K(r11)
                long r3 = r3 + r6
                float r11 = (float) r3
                long r6 = r10.$countdownDurationMs
                float r6 = (float) r6
                float r11 = r11 / r6
                r6 = 1065353216(0x3f800000, float:1.0)
                float r11 = kotlin.ranges.RangesKt.coerceIn(r11, r2, r6)
                net.one97.paytm.moneytransfer.eas_revamp.autoclick.AAnYcst r6 = r10.this$0
                kotlinx.coroutines.flow.ItX6BnZf r6 = net.one97.paytm.moneytransfer.eas_revamp.autoclick.AAnYcst.zDWsfFRp(r6)
                net.one97.paytm.moneytransfer.eas_revamp.autoclick.VI3TfJlk$MY3jR r7 = new net.one97.paytm.moneytransfer.eas_revamp.autoclick.VI3TfJlk$MY3jR
                boolean r8 = r10.$showFingerprint
                r7.<init>(r11, r8)
                r6.setValue(r7)
                goto L54
            L9d:
                net.one97.paytm.moneytransfer.eas_revamp.autoclick.AAnYcst r11 = r10.this$0
                java.util.Set r11 = net.one97.paytm.moneytransfer.eas_revamp.autoclick.AAnYcst.aXYSYCVY(r11)
                java.util.Collection r11 = (java.util.Collection) r11
                java.lang.String r0 = r10.$transactionId
                r11.add(r0)
                net.one97.paytm.moneytransfer.eas_revamp.autoclick.AAnYcst r11 = r10.this$0
                r0 = 0
                net.one97.paytm.moneytransfer.eas_revamp.autoclick.AAnYcst.ivfTYNl(r11, r0)
                net.one97.paytm.moneytransfer.eas_revamp.autoclick.AAnYcst r11 = r10.this$0
                kotlinx.coroutines.flow.ItX6BnZf r11 = net.one97.paytm.moneytransfer.eas_revamp.autoclick.AAnYcst.zDWsfFRp(r11)
                net.one97.paytm.moneytransfer.eas_revamp.autoclick.VI3TfJlk$AAnYcst r0 = net.one97.paytm.moneytransfer.eas_revamp.autoclick.VI3TfJlk.AAnYcst.eszJ2B0a
                r11.setValue(r0)
                net.one97.paytm.moneytransfer.eas_revamp.autoclick.AAnYcst r11 = r10.this$0
                kotlin.jvm.functions.Function0 r11 = net.one97.paytm.moneytransfer.eas_revamp.autoclick.AAnYcst.eszJ2B0a(r11)
                r11.invoke()
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.moneytransfer.eas_revamp.autoclick.AAnYcst.C1652AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C1652AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public AAnYcst(QLaNltKD scope, Function0 onFire, long j10) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(onFire, "onFire");
        this.eszJ2B0a = scope;
        this.aXYSYCVY = onFire;
        this.eLbhX59K = j10;
        ItX6BnZf itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a(VI3TfJlk.AAnYcst.eszJ2B0a);
        this.zDWsfFRp = itX6BnZfEszJ2B0a;
        this.ivfTYNl = kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a);
        this.oZ7qYn = new LinkedHashSet();
    }

    public final void dUI84(net.one97.paytm.moneytransfer.eas_revamp.autoclick.MY3jR reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        String str = this.dUI84;
        IDClkQ0 iDClkQ0 = this.osx7Pl0E;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.osx7Pl0E = null;
        if (str != null) {
            this.oZ7qYn.add(str);
        }
        this.dUI84 = null;
        this.zDWsfFRp.setValue(VI3TfJlk.AAnYcst.eszJ2B0a);
        this.rjljd6i = reason;
    }

    public final CWlPQz9u oZ7qYn() {
        return this.ivfTYNl;
    }

    public final void osx7Pl0E(String transactionId, long j10, long j11, boolean z10) {
        Intrinsics.checkNotNullParameter(transactionId, "transactionId");
        if (this.oZ7qYn.contains(transactionId) || zPJpxWz() || j11 <= 0) {
            return;
        }
        this.dUI84 = transactionId;
        this.zDWsfFRp.setValue(VI3TfJlk.RFQ3AA8.eszJ2B0a);
        this.osx7Pl0E = kotlinx.coroutines.Lx1jI.zDWsfFRp(this.eszJ2B0a, null, null, new C1652AAnYcst(j10, this, z10, j11, transactionId, null), 3, null);
    }

    public final boolean rjljd6i(String transactionId) {
        Intrinsics.checkNotNullParameter(transactionId, "transactionId");
        return this.oZ7qYn.contains(transactionId);
    }

    public final boolean zPJpxWz() {
        IDClkQ0 iDClkQ0 = this.osx7Pl0E;
        return iDClkQ0 != null && iDClkQ0.isActive();
    }

    public /* synthetic */ AAnYcst(QLaNltKD qLaNltKD, Function0 function0, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(qLaNltKD, function0, (i10 & 4) != 0 ? 16L : j10);
    }
}
