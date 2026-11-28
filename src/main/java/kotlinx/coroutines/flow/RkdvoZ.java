package kotlinx.coroutines.flow;

import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.IDClkQ0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class RkdvoZ {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Object $initialValue;
        final /* synthetic */ AliKj1I $shared;
        final /* synthetic */ UvR31Td $started;
        final /* synthetic */ HicDZW $upstream;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ Object $initialValue;
            final /* synthetic */ AliKj1I $shared;
            final /* synthetic */ HicDZW $upstream;
            /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.RkdvoZ$MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public /* synthetic */ class C1518MY3jR {
                public static final /* synthetic */ int[] eszJ2B0a;

                static {
                    int[] iArr = new int[UjGBKKw.values().length];
                    try {
                        iArr[UjGBKKw.START.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[UjGBKKw.STOP.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[UjGBKKw.STOP_AND_RESET_REPLAY_CACHE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    eszJ2B0a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(HicDZW hicDZW, AliKj1I aliKj1I, Object obj, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.$upstream = hicDZW;
                this.$shared = aliKj1I;
                this.$initialValue = obj;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AAnYcst aAnYcst = new AAnYcst(this.$upstream, this.$shared, this.$initialValue, continuation);
                aAnYcst.L$0 = obj;
                return aAnYcst;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    int i11 = C1518MY3jR.eszJ2B0a[((UjGBKKw) this.L$0).ordinal()];
                    if (i11 == 1) {
                        HicDZW hicDZW = this.$upstream;
                        AliKj1I aliKj1I = this.$shared;
                        this.label = 1;
                        if (hicDZW.collect(aliKj1I, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else if (i11 != 2) {
                        if (i11 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        Object obj2 = this.$initialValue;
                        if (obj2 == RNKsLmd.eszJ2B0a) {
                            this.$shared.aXYSYCVY();
                        } else {
                            Boxing.boxBoolean(this.$shared.eLbhX59K(obj2));
                        }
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
            public final Object invoke(UjGBKKw ujGBKKw, Continuation<? super Unit> continuation) {
                return ((AAnYcst) create(ujGBKKw, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.RkdvoZ$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1519MY3jR extends SuspendLambda implements Function2 {
            /* synthetic */ int I$0;
            int label;

            public C1519MY3jR(Continuation<? super C1519MY3jR> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C1519MY3jR c1519MY3jR = new C1519MY3jR(continuation);
                c1519MY3jR.I$0 = ((Number) obj).intValue();
                return c1519MY3jR;
            }

            public final Object invoke(int i10, Continuation<? super Boolean> continuation) {
                return ((C1519MY3jR) create(Integer.valueOf(i10), continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(this.I$0 > 0);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Number) obj).intValue(), (Continuation<? super Boolean>) obj2);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(UvR31Td uvR31Td, HicDZW hicDZW, AliKj1I aliKj1I, Object obj, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$started = uvR31Td;
            this.$upstream = hicDZW;
            this.$shared = aliKj1I;
            this.$initialValue = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$started, this.$upstream, this.$shared, this.$initialValue, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
        
            if (r8.collect(r1, r7) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0066, code lost:
        
            if (r8.collect(r1, r7) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x008a, code lost:
        
            if (kotlinx.coroutines.flow.Lx1jI.qLLw0g(r8, r1, r7) == r0) goto L28;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L25
                if (r1 == r5) goto L21
                if (r1 == r4) goto L1d
                if (r1 == r3) goto L21
                if (r1 != r2) goto L15
                goto L21
            L15:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1d:
                kotlin.ResultKt.throwOnFailure(r8)
                goto L5c
            L21:
                kotlin.ResultKt.throwOnFailure(r8)
                goto L8d
            L25:
                kotlin.ResultKt.throwOnFailure(r8)
                kotlinx.coroutines.flow.UvR31Td r8 = r7.$started
                kotlinx.coroutines.flow.UvR31Td$MY3jR r1 = kotlinx.coroutines.flow.UvR31Td.eszJ2B0a
                kotlinx.coroutines.flow.UvR31Td r6 = r1.eLbhX59K()
                if (r8 != r6) goto L3f
                kotlinx.coroutines.flow.HicDZW r8 = r7.$upstream
                kotlinx.coroutines.flow.AliKj1I r1 = r7.$shared
                r7.label = r5
                java.lang.Object r8 = r8.collect(r1, r7)
                if (r8 != r0) goto L8d
                goto L8c
            L3f:
                kotlinx.coroutines.flow.UvR31Td r8 = r7.$started
                kotlinx.coroutines.flow.UvR31Td r1 = r1.zDWsfFRp()
                r5 = 0
                if (r8 != r1) goto L69
                kotlinx.coroutines.flow.AliKj1I r8 = r7.$shared
                kotlinx.coroutines.flow.CWlPQz9u r8 = r8.zDWsfFRp()
                kotlinx.coroutines.flow.RkdvoZ$MY3jR$MY3jR r1 = new kotlinx.coroutines.flow.RkdvoZ$MY3jR$MY3jR
                r1.<init>(r5)
                r7.label = r4
                java.lang.Object r8 = kotlinx.coroutines.flow.Lx1jI.eTQUrp(r8, r1, r7)
                if (r8 != r0) goto L5c
                goto L8c
            L5c:
                kotlinx.coroutines.flow.HicDZW r8 = r7.$upstream
                kotlinx.coroutines.flow.AliKj1I r1 = r7.$shared
                r7.label = r3
                java.lang.Object r8 = r8.collect(r1, r7)
                if (r8 != r0) goto L8d
                goto L8c
            L69:
                kotlinx.coroutines.flow.UvR31Td r8 = r7.$started
                kotlinx.coroutines.flow.AliKj1I r1 = r7.$shared
                kotlinx.coroutines.flow.CWlPQz9u r1 = r1.zDWsfFRp()
                kotlinx.coroutines.flow.HicDZW r8 = r8.eszJ2B0a(r1)
                kotlinx.coroutines.flow.HicDZW r8 = kotlinx.coroutines.flow.Lx1jI.rJCQt16(r8)
                kotlinx.coroutines.flow.RkdvoZ$MY3jR$AAnYcst r1 = new kotlinx.coroutines.flow.RkdvoZ$MY3jR$AAnYcst
                kotlinx.coroutines.flow.HicDZW r3 = r7.$upstream
                kotlinx.coroutines.flow.AliKj1I r4 = r7.$shared
                java.lang.Object r6 = r7.$initialValue
                r1.<init>(r3, r4, r6, r5)
                r7.label = r2
                java.lang.Object r8 = kotlinx.coroutines.flow.Lx1jI.qLLw0g(r8, r1, r7)
                if (r8 != r0) goto L8d
            L8c:
                return r0
            L8d:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.RkdvoZ.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final CWlPQz9u aXYSYCVY(ItX6BnZf itX6BnZf) {
        return new ZKBAd(itX6BnZf, null);
    }

    public static final CWlPQz9u dUI84(HicDZW hicDZW, kotlinx.coroutines.QLaNltKD qLaNltKD, UvR31Td uvR31Td, Object obj) {
        QChIE25g qChIE25gELbhX59K = eLbhX59K(hicDZW, 1);
        ItX6BnZf itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a(obj);
        return new ZKBAd(itX6BnZfEszJ2B0a, zDWsfFRp(qLaNltKD, qChIE25gELbhX59K.zDWsfFRp, qChIE25gELbhX59K.eszJ2B0a, itX6BnZfEszJ2B0a, uvR31Td, obj));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f  */
    public static final QChIE25g eLbhX59K(HicDZW hicDZW, int i10) {
        kotlinx.coroutines.flow.internal.N1vNRFSd n1vNRFSd;
        HicDZW hicDZWZPJpxWz;
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i10, kotlinx.coroutines.channels.W7Cnq5.nyeBEo.eszJ2B0a()) - i10;
        if (!(hicDZW instanceof kotlinx.coroutines.flow.internal.N1vNRFSd) || (hicDZWZPJpxWz = (n1vNRFSd = (kotlinx.coroutines.flow.internal.N1vNRFSd) hicDZW).zPJpxWz()) == null) {
            return new QChIE25g(hicDZW, iCoerceAtLeast, kotlinx.coroutines.channels.MY3jR.SUSPEND, EmptyCoroutineContext.INSTANCE);
        }
        int i11 = n1vNRFSd.vo5p9AUA;
        if (i11 != -3 && i11 != -2 && i11 != 0) {
            iCoerceAtLeast = i11;
        } else if (n1vNRFSd.gmzPK == kotlinx.coroutines.channels.MY3jR.SUSPEND) {
            if (i11 == 0) {
                iCoerceAtLeast = 0;
            }
        } else if (i10 == 0) {
            iCoerceAtLeast = 1;
        } else {
            iCoerceAtLeast = 0;
        }
        return new QChIE25g(hicDZWZPJpxWz, iCoerceAtLeast, n1vNRFSd.gmzPK, n1vNRFSd.njNibPNp);
    }

    public static final Qq2TyU2J eszJ2B0a(AliKj1I aliKj1I) {
        return new GMtmhHQ(aliKj1I, null);
    }

    public static final Qq2TyU2J ivfTYNl(Qq2TyU2J qq2TyU2J, Function2 function2) {
        return new ZTkvew3(qq2TyU2J, function2);
    }

    public static final Qq2TyU2J osx7Pl0E(HicDZW hicDZW, kotlinx.coroutines.QLaNltKD qLaNltKD, UvR31Td uvR31Td, int i10) {
        QChIE25g qChIE25gELbhX59K = eLbhX59K(hicDZW, i10);
        AliKj1I aliKj1IEszJ2B0a = RNKsLmd.eszJ2B0a(i10, qChIE25gELbhX59K.aXYSYCVY, qChIE25gELbhX59K.eLbhX59K);
        return new GMtmhHQ(aliKj1IEszJ2B0a, zDWsfFRp(qLaNltKD, qChIE25gELbhX59K.zDWsfFRp, qChIE25gELbhX59K.eszJ2B0a, aliKj1IEszJ2B0a, uvR31Td, RNKsLmd.eszJ2B0a));
    }

    public static final IDClkQ0 zDWsfFRp(kotlinx.coroutines.QLaNltKD qLaNltKD, CoroutineContext coroutineContext, HicDZW hicDZW, AliKj1I aliKj1I, UvR31Td uvR31Td, Object obj) {
        return kotlinx.coroutines.HicDZW.eLbhX59K(qLaNltKD, coroutineContext, Intrinsics.areEqual(uvR31Td, UvR31Td.eszJ2B0a.eLbhX59K()) ? kotlinx.coroutines.CWlPQz9u.DEFAULT : kotlinx.coroutines.CWlPQz9u.UNDISPATCHED, new MY3jR(uvR31Td, hicDZW, aliKj1I, obj, null));
    }
}
