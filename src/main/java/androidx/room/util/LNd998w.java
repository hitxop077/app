package androidx.room.util;

import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.AL02fFI;
import androidx.room.AfGFIA;
import androidx.room.B7egvu;
import androidx.room.DrXCNOo9;
import androidx.room.Qq2TyU2J;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class LNd998w {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class AAnYcst extends SuspendLambda implements Function1 {
        final /* synthetic */ Function1<Continuation<Object>, Object> $block;
        final /* synthetic */ Qq2TyU2J $db;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Function1 $block$inlined;
            final /* synthetic */ boolean $inTransaction;
            final /* synthetic */ boolean $isReadOnly;
            final /* synthetic */ Qq2TyU2J $this_internalPerform;
            /* synthetic */ Object L$0;
            Object L$1;
            int label;

            /* JADX INFO: renamed from: androidx.room.util.LNd998w$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0704MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ Function1 $block$inlined;
                private /* synthetic */ Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0704MY3jR(Continuation continuation, Function1 function1) {
                    super(2, continuation);
                    this.$block$inlined = function1;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0704MY3jR c0704MY3jR = new C0704MY3jR(continuation, this.$block$inlined);
                    c0704MY3jR.L$0 = obj;
                    return c0704MY3jR;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(DrXCNOo9 drXCNOo9, Continuation<Object> continuation) {
                    return ((C0704MY3jR) create(drXCNOo9, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 != 0) {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    ResultKt.throwOnFailure(obj);
                    Function1 function1 = this.$block$inlined;
                    this.label = 1;
                    InlineMarker.mark(6);
                    Object objInvoke = function1.invoke(this);
                    InlineMarker.mark(7);
                    return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(boolean z10, boolean z11, Qq2TyU2J qq2TyU2J, Continuation continuation, Function1 function1) {
                super(2, continuation);
                this.$inTransaction = z10;
                this.$isReadOnly = z11;
                this.$this_internalPerform = qq2TyU2J;
                this.$block$inlined = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.$inTransaction, this.$isReadOnly, this.$this_internalPerform, continuation, this.$block$inlined);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(B7egvu b7egvu, Continuation<Object> continuation) {
                return ((MY3jR) create(b7egvu, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:38:0x00a8 A[PHI: r1 r9
  0x00a8: PHI (r1v12 androidx.room.B7egvu) = (r1v9 androidx.room.B7egvu), (r1v19 androidx.room.B7egvu) binds: [B:36:0x00a5, B:14:0x002a] A[DONT_GENERATE, DONT_INLINE]
  0x00a8: PHI (r9v14 java.lang.Object) = (r9v13 java.lang.Object), (r9v0 java.lang.Object) binds: [B:36:0x00a5, B:14:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:40:0x00ac  */
            /* JADX WARN: Code duplicated, block: B:43:0x00b7  */
            /* JADX WARN: Code duplicated, block: B:46:0x00c1  */
            /* JADX WARN: Code duplicated, block: B:48:0x00cb A[RETURN] */
            /* JADX WARN: Code restructure failed: missing block: B:31:0x008b, code lost:
            
                if (r9.fk0tr(r8) == r0) goto L51;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                /*
                    Method dump skipped, instruction units count: 224
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.room.util.LNd998w.AAnYcst.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(Qq2TyU2J qq2TyU2J, Function1<? super Continuation<Object>, ? extends Object> function1, Continuation<? super AAnYcst> continuation) {
            super(1, continuation);
            this.$db = qq2TyU2J;
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AAnYcst(this.$db, this.$block, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Qq2TyU2J qq2TyU2J = this.$db;
            MY3jR mY3jR = new MY3jR(true, false, qq2TyU2J, null, this.$block);
            this.label = 1;
            Object objUseConnection$room_runtime_release = qq2TyU2J.useConnection$room_runtime_release(false, mY3jR, this);
            return objUseConnection$room_runtime_release == coroutine_suspended ? coroutine_suspended : objUseConnection$room_runtime_release;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<Object> continuation) {
            return ((AAnYcst) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: androidx.room.util.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0705LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1 $block$inlined;
        final /* synthetic */ Qq2TyU2J $db$inlined;
        final /* synthetic */ boolean $inTransaction$inlined;
        final /* synthetic */ boolean $isReadOnly$inlined;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0705LNd998w(Continuation continuation, Qq2TyU2J qq2TyU2J, boolean z10, boolean z11, Function1 function1) {
            super(2, continuation);
            this.$db$inlined = qq2TyU2J;
            this.$isReadOnly$inlined = z10;
            this.$inTransaction$inlined = z11;
            this.$block$inlined = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0705LNd998w(continuation, this.$db$inlined, this.$isReadOnly$inlined, this.$inTransaction$inlined, this.$block$inlined);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Qq2TyU2J qq2TyU2J = this.$db$inlined;
            boolean z10 = this.$isReadOnly$inlined;
            XbU7b xbU7b = new XbU7b(this.$inTransaction$inlined, z10, qq2TyU2J, null, this.$block$inlined);
            this.label = 1;
            Object objUseConnection$room_runtime_release = qq2TyU2J.useConnection$room_runtime_release(z10, xbU7b, this);
            return objUseConnection$room_runtime_release == coroutine_suspended ? coroutine_suspended : objUseConnection$room_runtime_release;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<Object> continuation) {
            return ((C0705LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<subv8.AAnYcst, Object> $block;
        final /* synthetic */ Qq2TyU2J $db;
        final /* synthetic */ boolean $inTransaction;
        final /* synthetic */ boolean $isReadOnly;
        int label;

        /* JADX INFO: renamed from: androidx.room.util.LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0706MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Function1 $block$inlined;
            final /* synthetic */ boolean $inTransaction;
            final /* synthetic */ boolean $isReadOnly;
            final /* synthetic */ Qq2TyU2J $this_internalPerform;
            /* synthetic */ Object L$0;
            Object L$1;
            int label;

            /* JADX INFO: renamed from: androidx.room.util.LNd998w$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0707MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ Function1 $block$inlined;
                private /* synthetic */ Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0707MY3jR(Continuation continuation, Function1 function1) {
                    super(2, continuation);
                    this.$block$inlined = function1;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0707MY3jR c0707MY3jR = new C0707MY3jR(continuation, this.$block$inlined);
                    c0707MY3jR.L$0 = obj;
                    return c0707MY3jR;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(DrXCNOo9 drXCNOo9, Continuation<Object> continuation) {
                    return ((C0707MY3jR) create(drXCNOo9, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    DrXCNOo9 drXCNOo9 = (DrXCNOo9) this.L$0;
                    Intrinsics.checkNotNull(drXCNOo9, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                    return this.$block$inlined.invoke(((androidx.room.coroutines.VVpVRy) drXCNOo9).eszJ2B0a());
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0706MY3jR(boolean z10, boolean z11, Qq2TyU2J qq2TyU2J, Continuation continuation, Function1 function1) {
                super(2, continuation);
                this.$inTransaction = z10;
                this.$isReadOnly = z11;
                this.$this_internalPerform = qq2TyU2J;
                this.$block$inlined = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0706MY3jR c0706MY3jR = new C0706MY3jR(this.$inTransaction, this.$isReadOnly, this.$this_internalPerform, continuation, this.$block$inlined);
                c0706MY3jR.L$0 = obj;
                return c0706MY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(B7egvu b7egvu, Continuation<Object> continuation) {
                return ((C0706MY3jR) create(b7egvu, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:37:0x00a2 A[PHI: r1 r8
  0x00a2: PHI (r1v11 androidx.room.B7egvu) = (r1v8 androidx.room.B7egvu), (r1v18 androidx.room.B7egvu) binds: [B:35:0x009f, B:11:0x0023] A[DONT_GENERATE, DONT_INLINE]
  0x00a2: PHI (r8v15 java.lang.Object) = (r8v14 java.lang.Object), (r8v0 java.lang.Object) binds: [B:35:0x009f, B:11:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:39:0x00a6  */
            /* JADX WARN: Code duplicated, block: B:42:0x00b1  */
            /* JADX WARN: Code duplicated, block: B:45:0x00bb  */
            /* JADX WARN: Code duplicated, block: B:47:0x00c5 A[RETURN] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                B7egvu.MY3jR mY3jR;
                B7egvu b7egvu;
                B7egvu b7egvu2;
                B7egvu.MY3jR mY3jR2;
                B7egvu b7egvu3;
                Object objZDWsfFRp;
                Object obj2;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    B7egvu b7egvu4 = (B7egvu) this.L$0;
                    if (!this.$inTransaction) {
                        Intrinsics.checkNotNull(b7egvu4, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                        return this.$block$inlined.invoke(((androidx.room.coroutines.VVpVRy) b7egvu4).eszJ2B0a());
                    }
                    boolean z10 = this.$isReadOnly;
                    mY3jR = z10 ? B7egvu.MY3jR.DEFERRED : B7egvu.MY3jR.IMMEDIATE;
                    if (z10) {
                        b7egvu = b7egvu4;
                        C0707MY3jR c0707MY3jR = new C0707MY3jR(null, this.$block$inlined);
                        this.L$0 = b7egvu;
                        this.L$1 = null;
                        this.label = 3;
                        obj = b7egvu.eLbhX59K(mY3jR, c0707MY3jR, this);
                        if (obj != coroutine_suspended) {
                            if (this.$isReadOnly) {
                                return obj;
                            }
                            this.L$0 = obj;
                            this.label = 4;
                            objZDWsfFRp = b7egvu.zDWsfFRp(this);
                            if (objZDWsfFRp != coroutine_suspended) {
                                obj2 = obj;
                                obj = objZDWsfFRp;
                                if (!((Boolean) obj).booleanValue()) {
                                    this.$this_internalPerform.getInvalidationTracker().mK94T();
                                }
                                return obj2;
                            }
                        }
                    } else {
                        this.L$0 = b7egvu4;
                        this.L$1 = mY3jR;
                        this.label = 1;
                        Object objZDWsfFRp2 = b7egvu4.zDWsfFRp(this);
                        if (objZDWsfFRp2 != coroutine_suspended) {
                            b7egvu2 = b7egvu4;
                            obj = objZDWsfFRp2;
                            mY3jR2 = mY3jR;
                        }
                    }
                    return coroutine_suspended;
                }
                if (i10 == 1) {
                    mY3jR2 = (B7egvu.MY3jR) this.L$1;
                    b7egvu2 = (B7egvu) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i10 == 2) {
                        mY3jR2 = (B7egvu.MY3jR) this.L$1;
                        b7egvu3 = (B7egvu) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        mY3jR = mY3jR2;
                        b7egvu = b7egvu3;
                        C0707MY3jR c0707MY3jR2 = new C0707MY3jR(null, this.$block$inlined);
                        this.L$0 = b7egvu;
                        this.L$1 = null;
                        this.label = 3;
                        obj = b7egvu.eLbhX59K(mY3jR, c0707MY3jR2, this);
                        if (obj != coroutine_suspended) {
                            if (this.$isReadOnly) {
                                return obj;
                            }
                            this.L$0 = obj;
                            this.label = 4;
                            objZDWsfFRp = b7egvu.zDWsfFRp(this);
                            if (objZDWsfFRp != coroutine_suspended) {
                                obj2 = obj;
                                obj = objZDWsfFRp;
                            }
                        }
                        return coroutine_suspended;
                    }
                    if (i10 == 3) {
                        b7egvu = (B7egvu) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        if (this.$isReadOnly) {
                            return obj;
                        }
                        this.L$0 = obj;
                        this.label = 4;
                        objZDWsfFRp = b7egvu.zDWsfFRp(this);
                        if (objZDWsfFRp != coroutine_suspended) {
                            obj2 = obj;
                            obj = objZDWsfFRp;
                        }
                        return coroutine_suspended;
                    }
                    if (i10 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj2 = this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                if (!((Boolean) obj).booleanValue()) {
                    this.$this_internalPerform.getInvalidationTracker().mK94T();
                }
                return obj2;
                if (((Boolean) obj).booleanValue()) {
                    mY3jR = mY3jR2;
                    b7egvu = b7egvu2;
                    C0707MY3jR c0707MY3jR3 = new C0707MY3jR(null, this.$block$inlined);
                    this.L$0 = b7egvu;
                    this.L$1 = null;
                    this.label = 3;
                    obj = b7egvu.eLbhX59K(mY3jR, c0707MY3jR3, this);
                    if (obj != coroutine_suspended) {
                        if (this.$isReadOnly) {
                            return obj;
                        }
                        this.L$0 = obj;
                        this.label = 4;
                        objZDWsfFRp = b7egvu.zDWsfFRp(this);
                        if (objZDWsfFRp != coroutine_suspended) {
                            obj2 = obj;
                            obj = objZDWsfFRp;
                            if (!((Boolean) obj).booleanValue()) {
                                this.$this_internalPerform.getInvalidationTracker().mK94T();
                            }
                            return obj2;
                        }
                    }
                } else {
                    androidx.room.NUIvmoc invalidationTracker = this.$this_internalPerform.getInvalidationTracker();
                    this.L$0 = b7egvu2;
                    this.L$1 = mY3jR2;
                    this.label = 2;
                    if (invalidationTracker.fk0tr(this) != coroutine_suspended) {
                        b7egvu3 = b7egvu2;
                        mY3jR = mY3jR2;
                        b7egvu = b7egvu3;
                        C0707MY3jR c0707MY3jR4 = new C0707MY3jR(null, this.$block$inlined);
                        this.L$0 = b7egvu;
                        this.L$1 = null;
                        this.label = 3;
                        obj = b7egvu.eLbhX59K(mY3jR, c0707MY3jR4, this);
                        if (obj != coroutine_suspended) {
                            if (this.$isReadOnly) {
                                return obj;
                            }
                            this.L$0 = obj;
                            this.label = 4;
                            objZDWsfFRp = b7egvu.zDWsfFRp(this);
                            if (objZDWsfFRp != coroutine_suspended) {
                                obj2 = obj;
                                obj = objZDWsfFRp;
                                if (!((Boolean) obj).booleanValue()) {
                                    this.$this_internalPerform.getInvalidationTracker().mK94T();
                                }
                                return obj2;
                            }
                        }
                    }
                }
                return coroutine_suspended;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(Qq2TyU2J qq2TyU2J, boolean z10, boolean z11, Function1<? super subv8.AAnYcst, Object> function1, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$db = qq2TyU2J;
            this.$inTransaction = z10;
            this.$isReadOnly = z11;
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$db, this.$inTransaction, this.$isReadOnly, this.$block, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            boolean z10 = !(this.$db.inCompatibilityMode$room_runtime_release() && this.$db.inTransaction()) && this.$inTransaction;
            Qq2TyU2J qq2TyU2J = this.$db;
            boolean z11 = this.$isReadOnly;
            C0706MY3jR c0706MY3jR = new C0706MY3jR(z10, z11, qq2TyU2J, null, this.$block);
            this.label = 1;
            Object objUseConnection$room_runtime_release = qq2TyU2J.useConnection$room_runtime_release(z11, c0706MY3jR, this);
            return objUseConnection$room_runtime_release == coroutine_suspended ? coroutine_suspended : objUseConnection$room_runtime_release;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<Object> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return androidx.room.util.AAnYcst.osx7Pl0E(null, false, false, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<Continuation<Object>, Object> $block;
        final /* synthetic */ Qq2TyU2J $db;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Function1 $block$inlined;
            final /* synthetic */ boolean $inTransaction;
            final /* synthetic */ boolean $isReadOnly;
            final /* synthetic */ Qq2TyU2J $this_internalPerform;
            /* synthetic */ Object L$0;
            Object L$1;
            int label;

            /* JADX INFO: renamed from: androidx.room.util.LNd998w$RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0708MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ Function1 $block$inlined;
                private /* synthetic */ Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0708MY3jR(Continuation continuation, Function1 function1) {
                    super(2, continuation);
                    this.$block$inlined = function1;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0708MY3jR c0708MY3jR = new C0708MY3jR(continuation, this.$block$inlined);
                    c0708MY3jR.L$0 = obj;
                    return c0708MY3jR;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(DrXCNOo9 drXCNOo9, Continuation<Object> continuation) {
                    return ((C0708MY3jR) create(drXCNOo9, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 != 0) {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    ResultKt.throwOnFailure(obj);
                    Function1 function1 = this.$block$inlined;
                    this.label = 1;
                    InlineMarker.mark(6);
                    Object objInvoke = function1.invoke(this);
                    InlineMarker.mark(7);
                    return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(boolean z10, boolean z11, Qq2TyU2J qq2TyU2J, Continuation continuation, Function1 function1) {
                super(2, continuation);
                this.$inTransaction = z10;
                this.$isReadOnly = z11;
                this.$this_internalPerform = qq2TyU2J;
                this.$block$inlined = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.$inTransaction, this.$isReadOnly, this.$this_internalPerform, continuation, this.$block$inlined);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(B7egvu b7egvu, Continuation<Object> continuation) {
                return ((MY3jR) create(b7egvu, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:38:0x00a8 A[PHI: r1 r9
  0x00a8: PHI (r1v12 androidx.room.B7egvu) = (r1v9 androidx.room.B7egvu), (r1v19 androidx.room.B7egvu) binds: [B:36:0x00a5, B:14:0x002a] A[DONT_GENERATE, DONT_INLINE]
  0x00a8: PHI (r9v14 java.lang.Object) = (r9v13 java.lang.Object), (r9v0 java.lang.Object) binds: [B:36:0x00a5, B:14:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:40:0x00ac  */
            /* JADX WARN: Code duplicated, block: B:43:0x00b7  */
            /* JADX WARN: Code duplicated, block: B:46:0x00c1  */
            /* JADX WARN: Code duplicated, block: B:48:0x00cb A[RETURN] */
            /* JADX WARN: Code restructure failed: missing block: B:31:0x008b, code lost:
            
                if (r9.fk0tr(r8) == r0) goto L51;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                /*
                    Method dump skipped, instruction units count: 224
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.room.util.LNd998w.RFQ3AA8.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RFQ3AA8(Qq2TyU2J qq2TyU2J, Function1<? super Continuation<Object>, ? extends Object> function1, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$db = qq2TyU2J;
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$db, this.$block, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Qq2TyU2J qq2TyU2J = this.$db;
            MY3jR mY3jR = new MY3jR(true, false, qq2TyU2J, null, this.$block);
            this.label = 1;
            Object objUseConnection$room_runtime_release = qq2TyU2J.useConnection$room_runtime_release(false, mY3jR, this);
            return objUseConnection$room_runtime_release == coroutine_suspended ? coroutine_suspended : objUseConnection$room_runtime_release;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<Object> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1 $block$inlined;
        final /* synthetic */ boolean $inTransaction;
        final /* synthetic */ boolean $isReadOnly;
        final /* synthetic */ Qq2TyU2J $this_internalPerform;
        /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes7.dex */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Function1 $block$inlined;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Continuation continuation, Function1 function1) {
                super(2, continuation);
                this.$block$inlined = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(continuation, this.$block$inlined);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(DrXCNOo9 drXCNOo9, Continuation<Object> continuation) {
                return ((MY3jR) create(drXCNOo9, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                DrXCNOo9 drXCNOo9 = (DrXCNOo9) this.L$0;
                Intrinsics.checkNotNull(drXCNOo9, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                return this.$block$inlined.invoke(((androidx.room.coroutines.VVpVRy) drXCNOo9).eszJ2B0a());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(boolean z10, boolean z11, Qq2TyU2J qq2TyU2J, Continuation continuation, Function1 function1) {
            super(2, continuation);
            this.$inTransaction = z10;
            this.$isReadOnly = z11;
            this.$this_internalPerform = qq2TyU2J;
            this.$block$inlined = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            XbU7b xbU7b = new XbU7b(this.$inTransaction, this.$isReadOnly, this.$this_internalPerform, continuation, this.$block$inlined);
            xbU7b.L$0 = obj;
            return xbU7b;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B7egvu b7egvu, Continuation<Object> continuation) {
            return ((XbU7b) create(b7egvu, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:37:0x00a2 A[PHI: r1 r8
  0x00a2: PHI (r1v11 androidx.room.B7egvu) = (r1v8 androidx.room.B7egvu), (r1v18 androidx.room.B7egvu) binds: [B:35:0x009f, B:11:0x0023] A[DONT_GENERATE, DONT_INLINE]
  0x00a2: PHI (r8v15 java.lang.Object) = (r8v14 java.lang.Object), (r8v0 java.lang.Object) binds: [B:35:0x009f, B:11:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:39:0x00a6  */
        /* JADX WARN: Code duplicated, block: B:42:0x00b1  */
        /* JADX WARN: Code duplicated, block: B:45:0x00bb  */
        /* JADX WARN: Code duplicated, block: B:47:0x00c5 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            B7egvu.MY3jR mY3jR;
            B7egvu b7egvu;
            B7egvu b7egvu2;
            B7egvu.MY3jR mY3jR2;
            B7egvu b7egvu3;
            Object objZDWsfFRp;
            Object obj2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                B7egvu b7egvu4 = (B7egvu) this.L$0;
                if (!this.$inTransaction) {
                    Intrinsics.checkNotNull(b7egvu4, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                    return this.$block$inlined.invoke(((androidx.room.coroutines.VVpVRy) b7egvu4).eszJ2B0a());
                }
                boolean z10 = this.$isReadOnly;
                mY3jR = z10 ? B7egvu.MY3jR.DEFERRED : B7egvu.MY3jR.IMMEDIATE;
                if (z10) {
                    b7egvu = b7egvu4;
                    MY3jR mY3jR3 = new MY3jR(null, this.$block$inlined);
                    this.L$0 = b7egvu;
                    this.L$1 = null;
                    this.label = 3;
                    obj = b7egvu.eLbhX59K(mY3jR, mY3jR3, this);
                    if (obj != coroutine_suspended) {
                        if (this.$isReadOnly) {
                            return obj;
                        }
                        this.L$0 = obj;
                        this.label = 4;
                        objZDWsfFRp = b7egvu.zDWsfFRp(this);
                        if (objZDWsfFRp != coroutine_suspended) {
                            obj2 = obj;
                            obj = objZDWsfFRp;
                            if (!((Boolean) obj).booleanValue()) {
                                this.$this_internalPerform.getInvalidationTracker().mK94T();
                            }
                            return obj2;
                        }
                    }
                } else {
                    this.L$0 = b7egvu4;
                    this.L$1 = mY3jR;
                    this.label = 1;
                    Object objZDWsfFRp2 = b7egvu4.zDWsfFRp(this);
                    if (objZDWsfFRp2 != coroutine_suspended) {
                        b7egvu2 = b7egvu4;
                        obj = objZDWsfFRp2;
                        mY3jR2 = mY3jR;
                    }
                }
                return coroutine_suspended;
            }
            if (i10 == 1) {
                mY3jR2 = (B7egvu.MY3jR) this.L$1;
                b7egvu2 = (B7egvu) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i10 == 2) {
                    mY3jR2 = (B7egvu.MY3jR) this.L$1;
                    b7egvu3 = (B7egvu) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    mY3jR = mY3jR2;
                    b7egvu = b7egvu3;
                    MY3jR mY3jR4 = new MY3jR(null, this.$block$inlined);
                    this.L$0 = b7egvu;
                    this.L$1 = null;
                    this.label = 3;
                    obj = b7egvu.eLbhX59K(mY3jR, mY3jR4, this);
                    if (obj != coroutine_suspended) {
                        if (this.$isReadOnly) {
                            return obj;
                        }
                        this.L$0 = obj;
                        this.label = 4;
                        objZDWsfFRp = b7egvu.zDWsfFRp(this);
                        if (objZDWsfFRp != coroutine_suspended) {
                            obj2 = obj;
                            obj = objZDWsfFRp;
                        }
                    }
                    return coroutine_suspended;
                }
                if (i10 == 3) {
                    b7egvu = (B7egvu) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    if (this.$isReadOnly) {
                        return obj;
                    }
                    this.L$0 = obj;
                    this.label = 4;
                    objZDWsfFRp = b7egvu.zDWsfFRp(this);
                    if (objZDWsfFRp != coroutine_suspended) {
                        obj2 = obj;
                        obj = objZDWsfFRp;
                    }
                    return coroutine_suspended;
                }
                if (i10 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                this.$this_internalPerform.getInvalidationTracker().mK94T();
            }
            return obj2;
            if (((Boolean) obj).booleanValue()) {
                mY3jR = mY3jR2;
                b7egvu = b7egvu2;
                MY3jR mY3jR5 = new MY3jR(null, this.$block$inlined);
                this.L$0 = b7egvu;
                this.L$1 = null;
                this.label = 3;
                obj = b7egvu.eLbhX59K(mY3jR, mY3jR5, this);
                if (obj != coroutine_suspended) {
                    if (this.$isReadOnly) {
                        return obj;
                    }
                    this.L$0 = obj;
                    this.label = 4;
                    objZDWsfFRp = b7egvu.zDWsfFRp(this);
                    if (objZDWsfFRp != coroutine_suspended) {
                        obj2 = obj;
                        obj = objZDWsfFRp;
                        if (!((Boolean) obj).booleanValue()) {
                            this.$this_internalPerform.getInvalidationTracker().mK94T();
                        }
                        return obj2;
                    }
                }
            } else {
                androidx.room.NUIvmoc invalidationTracker = this.$this_internalPerform.getInvalidationTracker();
                this.L$0 = b7egvu2;
                this.L$1 = mY3jR2;
                this.label = 2;
                if (invalidationTracker.fk0tr(this) != coroutine_suspended) {
                    b7egvu3 = b7egvu2;
                    mY3jR = mY3jR2;
                    b7egvu = b7egvu3;
                    MY3jR mY3jR6 = new MY3jR(null, this.$block$inlined);
                    this.L$0 = b7egvu;
                    this.L$1 = null;
                    this.label = 3;
                    obj = b7egvu.eLbhX59K(mY3jR, mY3jR6, this);
                    if (obj != coroutine_suspended) {
                        if (this.$isReadOnly) {
                            return obj;
                        }
                        this.L$0 = obj;
                        this.label = 4;
                        objZDWsfFRp = b7egvu.zDWsfFRp(this);
                        if (objZDWsfFRp != coroutine_suspended) {
                            obj2 = obj;
                            obj = objZDWsfFRp;
                            if (!((Boolean) obj).booleanValue()) {
                                this.$this_internalPerform.getInvalidationTracker().mK94T();
                            }
                            return obj2;
                        }
                    }
                }
            }
            return coroutine_suspended;
        }
    }

    public static final Object aXYSYCVY(Qq2TyU2J qq2TyU2J, boolean z10, Continuation continuation) {
        ContinuationInterceptor continuationInterceptorELbhX59K;
        CoroutineContext coroutineContextPlus;
        if (!qq2TyU2J.inCompatibilityMode$room_runtime_release()) {
            return qq2TyU2J.getCoroutineScope().getCoroutineContext();
        }
        AL02fFI aL02fFI = (AL02fFI) continuation.get$context().get(AL02fFI.gmzPK);
        if (aL02fFI == null || (continuationInterceptorELbhX59K = aL02fFI.eLbhX59K()) == null || (coroutineContextPlus = qq2TyU2J.getQueryContext().plus(continuationInterceptorELbhX59K)) == null) {
            return z10 ? qq2TyU2J.getTransactionContext$room_runtime_release() : qq2TyU2J.getQueryContext();
        }
        return coroutineContextPlus;
    }

    public static final int dUI84(File databaseFile) {
        Intrinsics.checkNotNullParameter(databaseFile, "databaseFile");
        FileChannel channel = new FileInputStream(databaseFile).getChannel();
        try {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            channel.tryLock(60L, 4L, true);
            channel.position(60L);
            if (channel.read(byteBufferAllocate) != 4) {
                throw new IOException("Bad database header, unable to read 4 bytes at offset 60");
            }
            byteBufferAllocate.rewind();
            int i10 = byteBufferAllocate.getInt();
            CloseableKt.closeFinally(channel, null);
            return i10;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                CloseableKt.closeFinally(channel, th2);
                throw th3;
            }
        }
    }

    public static final Object eLbhX59K(Qq2TyU2J db2, boolean z10, boolean z11, Function1 block) {
        Intrinsics.checkNotNullParameter(db2, "db");
        Intrinsics.checkNotNullParameter(block, "block");
        db2.assertNotMainThread();
        db2.assertNotSuspendingTransaction();
        return androidx.room.coroutines.SFMiYa.eszJ2B0a(new MY3jR(db2, z11, z10, block, null));
    }

    public static final void eszJ2B0a(pg42gf77.RFQ3AA8 db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        androidx.room.util.AAnYcst.aXYSYCVY(new androidx.room.driver.MY3jR(db2));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public static final Object ivfTYNl(Qq2TyU2J qq2TyU2J, boolean z10, boolean z11, Function1 function1, Continuation continuation) {
        N1vNRFSd n1vNRFSd;
        Qq2TyU2J qq2TyU2J2;
        boolean z12;
        Function1 function2;
        if (continuation instanceof N1vNRFSd) {
            n1vNRFSd = (N1vNRFSd) continuation;
            int i10 = n1vNRFSd.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                n1vNRFSd.label = i10 - Integer.MIN_VALUE;
            } else {
                n1vNRFSd = new N1vNRFSd(continuation);
            }
        } else {
            n1vNRFSd = new N1vNRFSd(continuation);
        }
        N1vNRFSd n1vNRFSd2 = n1vNRFSd;
        Object obj = n1vNRFSd2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = n1vNRFSd2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            if (qq2TyU2J.inCompatibilityMode$room_runtime_release() && qq2TyU2J.isOpenInternal() && qq2TyU2J.inTransaction()) {
                XbU7b xbU7b = new XbU7b(z11, z10, qq2TyU2J, null, function1);
                n1vNRFSd2.label = 1;
                Object objUseConnection$room_runtime_release = qq2TyU2J.useConnection$room_runtime_release(z10, xbU7b, n1vNRFSd2);
                if (objUseConnection$room_runtime_release != coroutine_suspended) {
                    return objUseConnection$room_runtime_release;
                }
            } else {
                n1vNRFSd2.L$0 = qq2TyU2J;
                n1vNRFSd2.L$1 = function1;
                n1vNRFSd2.Z$0 = z10;
                n1vNRFSd2.Z$1 = z11;
                n1vNRFSd2.label = 2;
                Object objELbhX59K = androidx.room.util.AAnYcst.eLbhX59K(qq2TyU2J, z11, n1vNRFSd2);
                if (objELbhX59K != coroutine_suspended) {
                    qq2TyU2J2 = qq2TyU2J;
                    obj = objELbhX59K;
                    z12 = z11;
                    function2 = function1;
                }
            }
        }
        if (i11 == 1) {
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        if (i11 != 2) {
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        boolean z13 = n1vNRFSd2.Z$1;
        z10 = n1vNRFSd2.Z$0;
        Function1 function3 = (Function1) n1vNRFSd2.L$1;
        Qq2TyU2J qq2TyU2J3 = (Qq2TyU2J) n1vNRFSd2.L$0;
        ResultKt.throwOnFailure(obj);
        z12 = z13;
        function2 = function3;
        qq2TyU2J2 = qq2TyU2J3;
        C0705LNd998w c0705LNd998w = new C0705LNd998w(null, qq2TyU2J2, z10, z12, function2);
        n1vNRFSd2.L$0 = null;
        n1vNRFSd2.L$1 = null;
        n1vNRFSd2.label = 3;
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84((CoroutineContext) obj, c0705LNd998w, n1vNRFSd2);
        return objDUI84 == coroutine_suspended ? coroutine_suspended : objDUI84;
    }

    public static final Cursor osx7Pl0E(Qq2TyU2J db2, pg42gf77.XbU7b sqLiteQuery, boolean z10, CancellationSignal cancellationSignal) {
        Intrinsics.checkNotNullParameter(db2, "db");
        Intrinsics.checkNotNullParameter(sqLiteQuery, "sqLiteQuery");
        Cursor cursorQuery = db2.query(sqLiteQuery, cancellationSignal);
        if (!z10 || !(cursorQuery instanceof AbstractWindowedCursor)) {
            return cursorQuery;
        }
        AbstractWindowedCursor abstractWindowedCursor = (AbstractWindowedCursor) cursorQuery;
        int count = abstractWindowedCursor.getCount();
        return (abstractWindowedCursor.hasWindow() ? abstractWindowedCursor.getWindow().getNumRows() : count) < count ? androidx.room.util.MY3jR.eszJ2B0a(cursorQuery) : cursorQuery;
    }

    public static final Object zDWsfFRp(Qq2TyU2J qq2TyU2J, Function1 function1, Continuation continuation) {
        return qq2TyU2J.inCompatibilityMode$room_runtime_release() ? AfGFIA.osx7Pl0E(qq2TyU2J, new AAnYcst(qq2TyU2J, function1, null), continuation) : kotlinx.coroutines.HicDZW.dUI84(qq2TyU2J.getCoroutineScope().getCoroutineContext(), new RFQ3AA8(qq2TyU2J, function1, null), continuation);
    }
}
