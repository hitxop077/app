package androidx.paging;

import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class B7egvu {
    public final Function3 aXYSYCVY;
    public LksRT6 dUI84;
    public final List eLbhX59K;
    public final KpPYc30 eszJ2B0a;
    public boolean ivfTYNl;
    public int oZ7qYn;
    public final GMtmhHQ osx7Pl0E;
    public boolean qLLw0g;
    public int rjljd6i;
    public boolean zDWsfFRp;
    public boolean zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ IntRange $pageOffsetsToDrop;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(IntRange intRange) {
            super(1);
            this.$pageOffsetsToDrop = intRange;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(FtRxP0tp stash) {
            Intrinsics.checkNotNullParameter(stash, "stash");
            int[] iArrIvfTYNl = stash.ivfTYNl();
            IntRange intRange = this.$pageOffsetsToDrop;
            boolean z10 = false;
            for (int i10 : iArrIvfTYNl) {
                if (intRange.contains(i10)) {
                    z10 = true;
                    break;
                }
            }
            return Boolean.valueOf(z10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return B7egvu.this.zDWsfFRp(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[KpPYc30.values().length];
            try {
                iArr[KpPYc30.FULLY_COMPLETE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KpPYc30.SOURCE_COMPLETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return B7egvu.this.osx7Pl0E(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return B7egvu.this.eLbhX59K(null, this);
        }
    }

    public B7egvu(KpPYc30 terminalSeparatorType, Function3 generator) {
        Intrinsics.checkNotNullParameter(terminalSeparatorType, "terminalSeparatorType");
        Intrinsics.checkNotNullParameter(generator, "generator");
        this.eszJ2B0a = terminalSeparatorType;
        this.aXYSYCVY = generator;
        this.eLbhX59K = new ArrayList();
        this.osx7Pl0E = new GMtmhHQ();
    }

    public final RNKsLmd.MY3jR aXYSYCVY(RNKsLmd.MY3jR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.osx7Pl0E.eLbhX59K(event.ivfTYNl(), H8UuVVi.RFQ3AA8.aXYSYCVY.aXYSYCVY());
        RkdvoZ rkdvoZIvfTYNl = event.ivfTYNl();
        RkdvoZ rkdvoZ = RkdvoZ.PREPEND;
        if (rkdvoZIvfTYNl == rkdvoZ) {
            this.oZ7qYn = event.rjljd6i();
            this.qLLw0g = false;
        } else if (event.ivfTYNl() == RkdvoZ.APPEND) {
            this.rjljd6i = event.rjljd6i();
            this.zPJpxWz = false;
        }
        if (this.eLbhX59K.isEmpty()) {
            if (event.ivfTYNl() == rkdvoZ) {
                this.ivfTYNl = false;
            } else {
                this.zDWsfFRp = false;
            }
        }
        CollectionsKt.removeAll(this.eLbhX59K, (Function1) new AAnYcst(new IntRange(event.dUI84(), event.osx7Pl0E())));
        return event;
    }

    public final boolean dUI84(RNKsLmd.AAnYcst aAnYcst, KpPYc30 terminalSeparatorType) {
        H8UuVVi h8UuVViZDWsfFRp;
        Intrinsics.checkNotNullParameter(aAnYcst, "<this>");
        Intrinsics.checkNotNullParameter(terminalSeparatorType, "terminalSeparatorType");
        if (aAnYcst.oZ7qYn() == RkdvoZ.PREPEND) {
            return this.zDWsfFRp;
        }
        int i10 = MY3jR.eszJ2B0a[terminalSeparatorType.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                return aAnYcst.uTIfLNK0().zDWsfFRp().eszJ2B0a();
            }
            throw new NoWhenBranchMatchedException();
        }
        if (!aAnYcst.uTIfLNK0().zDWsfFRp().eszJ2B0a()) {
            return false;
        }
        LksRT6 lksRT6Rjljd6i = aAnYcst.rjljd6i();
        return lksRT6Rjljd6i == null || (h8UuVViZDWsfFRp = lksRT6Rjljd6i.zDWsfFRp()) == null || h8UuVViZDWsfFRp.eszJ2B0a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eLbhX59K(RNKsLmd rNKsLmd, Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        B7egvu b7egvu;
        Object objAXYSYCVY;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa8 = (RFQ3AA8) continuation;
            int i10 = rfq3aa8.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rfq3aa8.label = i10 - Integer.MIN_VALUE;
            } else {
                rfq3aa8 = new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa8 = new RFQ3AA8(continuation);
        }
        Object objOsx7Pl0E = rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa8.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objOsx7Pl0E);
            if (rNKsLmd instanceof RNKsLmd.AAnYcst) {
                rfq3aa8.L$0 = this;
                rfq3aa8.label = 1;
                objOsx7Pl0E = zDWsfFRp((RNKsLmd.AAnYcst) rNKsLmd, rfq3aa8);
                if (objOsx7Pl0E != coroutine_suspended) {
                    b7egvu = this;
                    objAXYSYCVY = (RNKsLmd) objOsx7Pl0E;
                }
            } else if (rNKsLmd instanceof RNKsLmd.MY3jR) {
                objAXYSYCVY = aXYSYCVY((RNKsLmd.MY3jR) rNKsLmd);
                b7egvu = this;
            } else if (rNKsLmd instanceof RNKsLmd.RFQ3AA8) {
                rfq3aa8.L$0 = this;
                rfq3aa8.label = 2;
                objOsx7Pl0E = ivfTYNl((RNKsLmd.RFQ3AA8) rNKsLmd, rfq3aa8);
                if (objOsx7Pl0E != coroutine_suspended) {
                    b7egvu = this;
                    objAXYSYCVY = (RNKsLmd) objOsx7Pl0E;
                }
            } else {
                if (!(rNKsLmd instanceof RNKsLmd.LNd998w)) {
                    throw new NoWhenBranchMatchedException();
                }
                rfq3aa8.L$0 = this;
                rfq3aa8.label = 3;
                objOsx7Pl0E = osx7Pl0E((RNKsLmd.LNd998w) rNKsLmd, rfq3aa8);
                if (objOsx7Pl0E != coroutine_suspended) {
                    b7egvu = this;
                    objAXYSYCVY = (RNKsLmd) objOsx7Pl0E;
                }
            }
            return coroutine_suspended;
        }
        if (i11 == 1) {
            b7egvu = (B7egvu) rfq3aa8.L$0;
            ResultKt.throwOnFailure(objOsx7Pl0E);
            objAXYSYCVY = (RNKsLmd) objOsx7Pl0E;
        } else if (i11 == 2) {
            b7egvu = (B7egvu) rfq3aa8.L$0;
            ResultKt.throwOnFailure(objOsx7Pl0E);
            objAXYSYCVY = (RNKsLmd) objOsx7Pl0E;
        } else {
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            b7egvu = (B7egvu) rfq3aa8.L$0;
            ResultKt.throwOnFailure(objOsx7Pl0E);
            objAXYSYCVY = (RNKsLmd) objOsx7Pl0E;
        }
        if (b7egvu.zDWsfFRp && !b7egvu.eLbhX59K.isEmpty()) {
            throw new IllegalStateException("deferred endTerm, page stash should be empty");
        }
        if (!b7egvu.ivfTYNl || b7egvu.eLbhX59K.isEmpty()) {
            return objAXYSYCVY;
        }
        throw new IllegalStateException("deferred startTerm, page stash should be empty");
    }

    public final RNKsLmd.AAnYcst eszJ2B0a(RNKsLmd.AAnYcst aAnYcst) {
        Intrinsics.checkNotNullParameter(aAnYcst, "<this>");
        return aAnYcst;
    }

    public final Object ivfTYNl(RNKsLmd.RFQ3AA8 rfq3aa8, Continuation continuation) {
        LksRT6 lksRT6 = this.dUI84;
        if (Intrinsics.areEqual(this.osx7Pl0E.zDWsfFRp(), rfq3aa8.osx7Pl0E()) && Intrinsics.areEqual(lksRT6, rfq3aa8.ivfTYNl())) {
            Intrinsics.checkNotNull(rfq3aa8, "null cannot be cast to non-null type androidx.paging.PageEvent<R of androidx.paging.SeparatorState>");
            return rfq3aa8;
        }
        this.osx7Pl0E.aXYSYCVY(rfq3aa8.osx7Pl0E());
        this.dUI84 = rfq3aa8.ivfTYNl();
        if (rfq3aa8.ivfTYNl() != null && rfq3aa8.ivfTYNl().ivfTYNl().eszJ2B0a()) {
            if (!Intrinsics.areEqual(lksRT6 != null ? lksRT6.ivfTYNl() : null, rfq3aa8.ivfTYNl().ivfTYNl())) {
                return zDWsfFRp(RNKsLmd.AAnYcst.dUI84.aXYSYCVY(CollectionsKt.emptyList(), this.oZ7qYn, rfq3aa8.osx7Pl0E(), rfq3aa8.ivfTYNl()), continuation);
            }
        }
        if (rfq3aa8.ivfTYNl() != null && rfq3aa8.ivfTYNl().zDWsfFRp().eszJ2B0a()) {
            if (!Intrinsics.areEqual(lksRT6 != null ? lksRT6.zDWsfFRp() : null, rfq3aa8.ivfTYNl().zDWsfFRp())) {
                return zDWsfFRp(RNKsLmd.AAnYcst.dUI84.eszJ2B0a(CollectionsKt.emptyList(), this.rjljd6i, rfq3aa8.osx7Pl0E(), rfq3aa8.ivfTYNl()), continuation);
            }
        }
        Intrinsics.checkNotNull(rfq3aa8, "null cannot be cast to non-null type androidx.paging.PageEvent<R of androidx.paging.SeparatorState>");
        return rfq3aa8;
    }

    public final boolean oZ7qYn(RNKsLmd.AAnYcst aAnYcst, KpPYc30 terminalSeparatorType) {
        H8UuVVi h8UuVViIvfTYNl;
        Intrinsics.checkNotNullParameter(aAnYcst, "<this>");
        Intrinsics.checkNotNullParameter(terminalSeparatorType, "terminalSeparatorType");
        if (aAnYcst.oZ7qYn() == RkdvoZ.APPEND) {
            return this.ivfTYNl;
        }
        int i10 = MY3jR.eszJ2B0a[terminalSeparatorType.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                return aAnYcst.uTIfLNK0().ivfTYNl().eszJ2B0a();
            }
            throw new NoWhenBranchMatchedException();
        }
        if (!aAnYcst.uTIfLNK0().ivfTYNl().eszJ2B0a()) {
            return false;
        }
        LksRT6 lksRT6Rjljd6i = aAnYcst.rjljd6i();
        return lksRT6Rjljd6i == null || (h8UuVViIvfTYNl = lksRT6Rjljd6i.ivfTYNl()) == null || h8UuVViIvfTYNl.eszJ2B0a();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0084 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0085  */
    /* JADX WARN: Code duplicated, block: B:22:0x008a  */
    /* JADX WARN: Code duplicated, block: B:24:0x008f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0094  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0085 -> B:21:0x0088). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object osx7Pl0E(androidx.paging.RNKsLmd.LNd998w r11, kotlin.coroutines.Continuation r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof androidx.paging.B7egvu.N1vNRFSd
            if (r0 == 0) goto L13
            r0 = r12
            androidx.paging.B7egvu$N1vNRFSd r0 = (androidx.paging.B7egvu.N1vNRFSd) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.paging.B7egvu$N1vNRFSd r0 = new androidx.paging.B7egvu$N1vNRFSd
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L47
            if (r2 != r3) goto L3f
            int r11 = r0.I$1
            int r2 = r0.I$0
            java.lang.Object r4 = r0.L$3
            java.lang.Object r5 = r0.L$2
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r6 = r0.L$1
            androidx.paging.RNKsLmd$LNd998w r6 = (androidx.paging.RNKsLmd.LNd998w) r6
            java.lang.Object r7 = r0.L$0
            androidx.paging.B7egvu r7 = (androidx.paging.B7egvu) r7
            kotlin.ResultKt.throwOnFailure(r12)
            r9 = r4
            r4 = r11
            r11 = r6
            r6 = r9
            goto L88
        L3f:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L47:
            kotlin.ResultKt.throwOnFailure(r12)
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            java.util.List r2 = r11.ivfTYNl()
            int r2 = r2.size()
            if (r2 < 0) goto L9a
            r4 = 0
            r7 = r10
            r5 = r12
        L5c:
            java.util.List r12 = r11.ivfTYNl()
            int r6 = r4 + (-1)
            java.lang.Object r12 = kotlin.collections.CollectionsKt.getOrNull(r12, r6)
            java.util.List r6 = r11.ivfTYNl()
            java.lang.Object r6 = kotlin.collections.CollectionsKt.getOrNull(r6, r4)
            kotlin.jvm.functions.Function3 r8 = r7.aXYSYCVY
            r0.L$0 = r7
            r0.L$1 = r11
            r0.L$2 = r5
            r0.L$3 = r6
            r0.I$0 = r4
            r0.I$1 = r2
            r0.label = r3
            java.lang.Object r12 = r8.invoke(r12, r6, r0)
            if (r12 != r1) goto L85
            return r1
        L85:
            r9 = r4
            r4 = r2
            r2 = r9
        L88:
            if (r12 == 0) goto L8d
            r5.add(r12)
        L8d:
            if (r6 == 0) goto L92
            r5.add(r6)
        L92:
            if (r2 == r4) goto L99
            int r12 = r2 + 1
            r2 = r4
            r4 = r12
            goto L5c
        L99:
            r12 = r5
        L9a:
            androidx.paging.RNKsLmd$LNd998w r0 = new androidx.paging.RNKsLmd$LNd998w
            androidx.paging.LksRT6 r1 = r11.dUI84()
            androidx.paging.LksRT6 r11 = r11.osx7Pl0E()
            r0.<init>(r12, r1, r11)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.B7egvu.osx7Pl0E(androidx.paging.RNKsLmd$LNd998w, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final FtRxP0tp rjljd6i(FtRxP0tp ftRxP0tp) {
        int[] iArrIvfTYNl = ftRxP0tp.ivfTYNl();
        List listListOf = CollectionsKt.listOf(CollectionsKt.first(ftRxP0tp.aXYSYCVY()), CollectionsKt.last(ftRxP0tp.aXYSYCVY()));
        int iZDWsfFRp = ftRxP0tp.zDWsfFRp();
        List listELbhX59K = ftRxP0tp.eLbhX59K();
        Integer numValueOf = Integer.valueOf(listELbhX59K != null ? ((Number) CollectionsKt.first(listELbhX59K)).intValue() : 0);
        List listELbhX59K2 = ftRxP0tp.eLbhX59K();
        return new FtRxP0tp(iArrIvfTYNl, listListOf, iZDWsfFRp, CollectionsKt.listOf((Object[]) new Integer[]{numValueOf, Integer.valueOf(listELbhX59K2 != null ? ((Number) CollectionsKt.last(listELbhX59K2)).intValue() : CollectionsKt.getLastIndex(ftRxP0tp.aXYSYCVY()))}));
    }

    /* JADX WARN: Code duplicated, block: B:135:0x043a  */
    /* JADX WARN: Code duplicated, block: B:138:0x0470  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:138:0x0470 -> B:139:0x0477). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:193:0x0670 -> B:17:0x00d1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:217:0x0754 -> B:218:0x0755). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object zDWsfFRp(androidx.paging.RNKsLmd.AAnYcst r29, kotlin.coroutines.Continuation r30) {
        /*
            Method dump skipped, instruction units count: 2112
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.B7egvu.zDWsfFRp(androidx.paging.RNKsLmd$AAnYcst, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
