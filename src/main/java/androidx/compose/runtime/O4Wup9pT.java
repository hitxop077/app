package androidx.compose.runtime;

import java.util.Collection;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class O4Wup9pT {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Function0<Object> $block;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX INFO: renamed from: androidx.compose.runtime.O4Wup9pT$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0491AAnYcst extends Lambda implements Function2 {
            final /* synthetic */ kotlinx.coroutines.channels.W7Cnq5 $appliedChanges;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0491AAnYcst(kotlinx.coroutines.channels.W7Cnq5 w7Cnq5) {
                super(2);
                this.$appliedChanges = w7Cnq5;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Set<? extends Object>) obj, (androidx.compose.runtime.snapshots.Lx1jI) obj2);
                return Unit.INSTANCE;
            }

            public final void invoke(Set<? extends Object> set, androidx.compose.runtime.snapshots.Lx1jI lx1jI) {
                if (!(set instanceof androidx.compose.runtime.collection.LNd998w)) {
                    Set<? extends Object> set2 = set;
                    if ((set2 instanceof Collection) && set2.isEmpty()) {
                        return;
                    }
                    for (Object obj : set2) {
                        if (!(obj instanceof androidx.compose.runtime.snapshots.Qq2TyU2J) || ((androidx.compose.runtime.snapshots.Qq2TyU2J) obj).jdF33N(androidx.compose.runtime.snapshots.W7Cnq5.eszJ2B0a(4))) {
                        }
                    }
                    return;
                }
                androidx.collection.ECK8f eCK8fELbhX59K = ((androidx.compose.runtime.collection.LNd998w) set).eLbhX59K();
                Object[] objArr = eCK8fELbhX59K.aXYSYCVY;
                long[] jArr = eCK8fELbhX59K.eszJ2B0a;
                int length = jArr.length - 2;
                if (length < 0) {
                    return;
                }
                int i10 = 0;
                loop0: while (true) {
                    long j10 = jArr[i10];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j10) < 128) {
                                Object obj2 = objArr[(i10 << 3) + i12];
                                if (!(obj2 instanceof androidx.compose.runtime.snapshots.Qq2TyU2J) || ((androidx.compose.runtime.snapshots.Qq2TyU2J) obj2).jdF33N(androidx.compose.runtime.snapshots.W7Cnq5.eszJ2B0a(4))) {
                                    break loop0;
                                }
                            }
                            j10 >>= 8;
                        }
                        if (i11 != 8) {
                            return;
                        }
                    }
                    if (i10 == length) {
                        return;
                    } else {
                        i10++;
                    }
                }
                this.$appliedChanges.eLbhX59K(set);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            final /* synthetic */ androidx.collection.UjGBKKw $readSet;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(androidx.collection.UjGBKKw ujGBKKw) {
                super(1);
                this.$readSet = ujGBKKw;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m179invoke(obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m179invoke(Object obj) {
                if (obj instanceof androidx.compose.runtime.snapshots.Qq2TyU2J) {
                    ((androidx.compose.runtime.snapshots.Qq2TyU2J) obj).gA0EO(androidx.compose.runtime.snapshots.W7Cnq5.eszJ2B0a(4));
                }
                this.$readSet.oZ7qYn(obj);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Function0<Object> function0, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$block = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$block, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        /* JADX WARN: Code duplicated, block: B:31:0x00d7  */
        /* JADX WARN: Code duplicated, block: B:34:0x00e2 A[Catch: all -> 0x0055, TryCatch #3 {all -> 0x0055, blocks: (B:32:0x00de, B:34:0x00e2, B:39:0x00ec, B:42:0x00fa, B:46:0x0110, B:48:0x0119, B:56:0x0135, B:57:0x0138, B:15:0x0050, B:43:0x0105, B:45:0x010d, B:54:0x0131, B:55:0x0134), top: B:74:0x0050, inners: #5 }] */
        /* JADX WARN: Code duplicated, block: B:38:0x00eb  */
        /* JADX WARN: Code duplicated, block: B:42:0x00fa A[Catch: all -> 0x0055, TRY_LEAVE, TryCatch #3 {all -> 0x0055, blocks: (B:32:0x00de, B:34:0x00e2, B:39:0x00ec, B:42:0x00fa, B:46:0x0110, B:48:0x0119, B:56:0x0135, B:57:0x0138, B:15:0x0050, B:43:0x0105, B:45:0x010d, B:54:0x0131, B:55:0x0134), top: B:74:0x0050, inners: #5 }] */
        /* JADX WARN: Code duplicated, block: B:48:0x0119 A[Catch: all -> 0x0055, TRY_LEAVE, TryCatch #3 {all -> 0x0055, blocks: (B:32:0x00de, B:34:0x00e2, B:39:0x00ec, B:42:0x00fa, B:46:0x0110, B:48:0x0119, B:56:0x0135, B:57:0x0138, B:15:0x0050, B:43:0x0105, B:45:0x010d, B:54:0x0131, B:55:0x0134), top: B:74:0x0050, inners: #5 }] */
        /* JADX WARN: Code duplicated, block: B:59:0x013a  */
        /* JADX WARN: Path cross not found for [B:42:0x00fa, B:58:0x0139], limit reached: 75 */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 335
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.O4Wup9pT.AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ CoroutineContext $context;
        final /* synthetic */ kotlinx.coroutines.flow.HicDZW $this_collectAsState;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ IGmZk $$this$produceState;
            final /* synthetic */ kotlinx.coroutines.flow.HicDZW $this_collectAsState;
            int label;

            /* JADX INFO: renamed from: androidx.compose.runtime.O4Wup9pT$MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0492MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ IGmZk njNibPNp;

                public C0492MY3jR(IGmZk iGmZk) {
                    this.njNibPNp = iGmZk;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                public final Object emit(Object obj, Continuation continuation) {
                    this.njNibPNp.setValue(obj);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(kotlinx.coroutines.flow.HicDZW hicDZW, IGmZk iGmZk, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.$this_collectAsState = hicDZW;
                this.$$this$produceState = iGmZk;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AAnYcst(this.$this_collectAsState, this.$$this$produceState, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.flow.HicDZW hicDZW = this.$this_collectAsState;
                    C0492MY3jR c0492MY3jR = new C0492MY3jR(this.$$this$produceState);
                    this.label = 1;
                    if (hicDZW.collect(c0492MY3jR, this) == coroutine_suspended) {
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
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: androidx.compose.runtime.O4Wup9pT$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0493MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ IGmZk njNibPNp;

            public C0493MY3jR(IGmZk iGmZk) {
                this.njNibPNp = iGmZk;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                this.njNibPNp.setValue(obj);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(CoroutineContext coroutineContext, kotlinx.coroutines.flow.HicDZW hicDZW, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$context = coroutineContext;
            this.$this_collectAsState = hicDZW;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = new MY3jR(this.$context, this.$this_collectAsState, continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(IGmZk iGmZk, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(iGmZk, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0039, code lost:
        
            if (r1.collect(r2, r6) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x004c, code lost:
        
            if (kotlinx.coroutines.HicDZW.dUI84(r1, r3, r6) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x004e, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L17:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L4f
            L1b:
                kotlin.ResultKt.throwOnFailure(r7)
                java.lang.Object r7 = r6.L$0
                androidx.compose.runtime.IGmZk r7 = (androidx.compose.runtime.IGmZk) r7
                kotlin.coroutines.CoroutineContext r1 = r6.$context
                kotlin.coroutines.EmptyCoroutineContext r4 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
                if (r1 == 0) goto L3c
                kotlinx.coroutines.flow.HicDZW r1 = r6.$this_collectAsState
                androidx.compose.runtime.O4Wup9pT$MY3jR$MY3jR r2 = new androidx.compose.runtime.O4Wup9pT$MY3jR$MY3jR
                r2.<init>(r7)
                r6.label = r3
                java.lang.Object r7 = r1.collect(r2, r6)
                if (r7 != r0) goto L4f
                goto L4e
            L3c:
                kotlin.coroutines.CoroutineContext r1 = r6.$context
                androidx.compose.runtime.O4Wup9pT$MY3jR$AAnYcst r3 = new androidx.compose.runtime.O4Wup9pT$MY3jR$AAnYcst
                kotlinx.coroutines.flow.HicDZW r4 = r6.$this_collectAsState
                r5 = 0
                r3.<init>(r4, r7, r5)
                r6.label = r2
                java.lang.Object r7 = kotlinx.coroutines.HicDZW.dUI84(r1, r3, r6)
                if (r7 != r0) goto L4f
            L4e:
                return r0
            L4f:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.O4Wup9pT.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final QwG7ExJ aXYSYCVY(kotlinx.coroutines.flow.HicDZW hicDZW, Object obj, CoroutineContext coroutineContext, SFMiYa sFMiYa, int i10, int i11) {
        if ((i11 & 2) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        CoroutineContext coroutineContext2 = coroutineContext;
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-606625098, i10, -1, "androidx.compose.runtime.collectAsState (SnapshotFlow.kt:65)");
        }
        boolean zANB31q = sFMiYa.aNB31q(coroutineContext2) | sFMiYa.aNB31q(hicDZW);
        Object objSgXstV = sFMiYa.sgXstV();
        if (zANB31q || objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new MY3jR(coroutineContext2, hicDZW, null);
            sFMiYa.z3luKc(objSgXstV);
        }
        QwG7ExJ qwG7ExJUTIfLNK0 = SvaBAkIt.uTIfLNK0(obj, hicDZW, coroutineContext2, (Function2) objSgXstV, sFMiYa, ((i10 >> 3) & 14) | ((i10 << 3) & 112) | (i10 & 896));
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        return qwG7ExJUTIfLNK0;
    }

    public static final QwG7ExJ eLbhX59K(kotlinx.coroutines.flow.CWlPQz9u cWlPQz9u, CoroutineContext coroutineContext, SFMiYa sFMiYa, int i10, int i11) {
        if ((i11 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        CoroutineContext coroutineContext2 = coroutineContext;
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-1439883919, i10, -1, "androidx.compose.runtime.collectAsState (SnapshotFlow.kt:49)");
        }
        QwG7ExJ qwG7ExJEszJ2B0a = SvaBAkIt.eszJ2B0a(cWlPQz9u, cWlPQz9u.getValue(), coroutineContext2, sFMiYa, (i10 & 14) | ((i10 << 3) & 896), 0);
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        return qwG7ExJEszJ2B0a;
    }

    public static final kotlinx.coroutines.flow.HicDZW ivfTYNl(Function0 function0) {
        return kotlinx.coroutines.flow.Lx1jI.egsKh(new AAnYcst(function0, null));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0043 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0045 A[LOOP:0: B:5:0x000b->B:18:0x0045, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x0048 A[SYNTHETIC] */
    public static final boolean zDWsfFRp(androidx.collection.UjGBKKw ujGBKKw, Set set) {
        Object[] objArr = ujGBKKw.aXYSYCVY;
        long[] jArr = ujGBKKw.eszJ2B0a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128 && set.contains(objArr[(i10 << 3) + i12])) {
                            return true;
                        }
                        j10 >>= 8;
                    }
                    if (i11 == 8) {
                        if (i10 != length) {
                            i10++;
                        }
                    }
                } else if (i10 != length) {
                    i10++;
                }
            }
        }
        return false;
    }
}
