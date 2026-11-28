package com.google.firebase.sessions;

import android.content.Context;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference2Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LksRT6 implements H8UuVVi {
    public final Context aXYSYCVY;
    public final CoroutineContext eLbhX59K;
    public final kotlinx.coroutines.flow.HicDZW ivfTYNl;
    public final AtomicReference zDWsfFRp;
    public static final RFQ3AA8 osx7Pl0E = new RFQ3AA8(null);
    public static final ReadOnlyProperty dUI84 = androidx.datastore.preferences.MY3jR.aXYSYCVY(XR9Xco.eszJ2B0a.eszJ2B0a(), new o13po.AAnYcst(AAnYcst.INSTANCE), null, null, 12, null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final androidx.datastore.preferences.core.XbU7b invoke(androidx.datastore.core.LNd998w ex) throws Throwable {
            Intrinsics.checkNotNullParameter(ex, "ex");
            Jg4Z0Io9.eszJ2B0a.ivfTYNl();
            return androidx.datastore.preferences.core.W7Cnq5.eszJ2B0a();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public static final LNd998w eszJ2B0a = new LNd998w();
        public static final androidx.datastore.preferences.core.XbU7b.MY3jR aXYSYCVY = androidx.datastore.preferences.core.HicDZW.dUI84(p497q7.SFMiYa.SESSION_ID);

        public final androidx.datastore.preferences.core.XbU7b.MY3jR eszJ2B0a() {
            return aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.google.firebase.sessions.LksRT6$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0890MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ LksRT6 njNibPNp;

            public C0890MY3jR(LksRT6 lksRT6) {
                this.njNibPNp = lksRT6;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Bv3FS bv3FS, Continuation continuation) {
                this.njNibPNp.zDWsfFRp.set(bv3FS);
                return Unit.INSTANCE;
            }
        }

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LksRT6.this.new MY3jR(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZW = LksRT6.this.ivfTYNl;
                C0890MY3jR c0890MY3jR = new C0890MY3jR(LksRT6.this);
                this.label = 1;
                if (hicDZW.collect(c0890MY3jR, this) == coroutine_suspended) {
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.JQAVH jqavh = (kotlinx.coroutines.flow.JQAVH) this.L$0;
                androidx.datastore.preferences.core.XbU7b xbU7bEszJ2B0a = androidx.datastore.preferences.core.W7Cnq5.eszJ2B0a();
                this.L$0 = null;
                this.label = 1;
                if (jqavh.emit(xbU7bEszJ2B0a, this) == coroutine_suspended) {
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

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Throwable th2, Continuation<? super Unit> continuation) {
            N1vNRFSd n1vNRFSd = new N1vNRFSd(continuation);
            n1vNRFSd.L$0 = jqavh;
            n1vNRFSd.L$1 = th2;
            return n1vNRFSd.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public static final /* synthetic */ KProperty[] eszJ2B0a = {Reflection.property2(new PropertyReference2Impl(RFQ3AA8.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0))};

        public /* synthetic */ RFQ3AA8(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final androidx.datastore.core.HicDZW aXYSYCVY(Context context) {
            return (androidx.datastore.core.HicDZW) LksRT6.dUI84.getValue(context, eszJ2B0a[0]);
        }

        public RFQ3AA8() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $sessionId;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ String $sessionId;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(String str, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$sessionId = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.$sessionId, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(androidx.datastore.preferences.core.RFQ3AA8 rfq3aa8, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(rfq3aa8, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ((androidx.datastore.preferences.core.RFQ3AA8) this.L$0).zPJpxWz(LNd998w.eszJ2B0a.eszJ2B0a(), this.$sessionId);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(String str, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$sessionId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LksRT6.this.new W7Cnq5(this.$sessionId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    androidx.datastore.core.HicDZW hicDZWAXYSYCVY = LksRT6.osx7Pl0E.aXYSYCVY(LksRT6.this.aXYSYCVY);
                    MY3jR mY3jR = new MY3jR(this.$sessionId, null);
                    this.label = 1;
                    if (androidx.datastore.preferences.core.JQAVH.eszJ2B0a(hicDZWAXYSYCVY, mY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (IOException e10) {
                e10.toString();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;
        public final /* synthetic */ LksRT6 vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;
            public final /* synthetic */ LksRT6 vo5p9AUA;

            /* JADX INFO: renamed from: com.google.firebase.sessions.LksRT6$XbU7b$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0891MY3jR extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;

                public C0891MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return MY3jR.this.emit(null, this);
                }
            }

            public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh, LksRT6 lksRT6) {
                this.njNibPNp = jqavh;
                this.vo5p9AUA = lksRT6;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                C0891MY3jR c0891MY3jR;
                if (continuation instanceof C0891MY3jR) {
                    c0891MY3jR = (C0891MY3jR) continuation;
                    int i10 = c0891MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0891MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c0891MY3jR = new C0891MY3jR(continuation);
                    }
                } else {
                    c0891MY3jR = new C0891MY3jR(continuation);
                }
                Object obj2 = c0891MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c0891MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                    Bv3FS bv3FSRjljd6i = this.vo5p9AUA.rjljd6i((androidx.datastore.preferences.core.XbU7b) obj);
                    c0891MY3jR.label = 1;
                    if (jqavh.emit(bv3FSRjljd6i, c0891MY3jR) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj2);
                }
                return Unit.INSTANCE;
            }
        }

        public XbU7b(kotlinx.coroutines.flow.HicDZW hicDZW, LksRT6 lksRT6) {
            this.njNibPNp = hicDZW;
            this.vo5p9AUA = lksRT6;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh, this.vo5p9AUA), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    public LksRT6(Context context, CoroutineContext backgroundDispatcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        this.aXYSYCVY = context;
        this.eLbhX59K = backgroundDispatcher;
        this.zDWsfFRp = new AtomicReference();
        this.ivfTYNl = new XbU7b(kotlinx.coroutines.flow.Lx1jI.dUI84(osx7Pl0E.aXYSYCVY(context).getData(), new N1vNRFSd(null)), this);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(backgroundDispatcher), null, null, new MY3jR(null), 3, null);
    }

    @Override // com.google.firebase.sessions.H8UuVVi
    public String aXYSYCVY() {
        Bv3FS bv3FS = (Bv3FS) this.zDWsfFRp.get();
        if (bv3FS != null) {
            return bv3FS.eszJ2B0a();
        }
        return null;
    }

    @Override // com.google.firebase.sessions.H8UuVVi
    public void eszJ2B0a(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(this.eLbhX59K), null, null, new W7Cnq5(sessionId, null), 3, null);
    }

    public final Bv3FS rjljd6i(androidx.datastore.preferences.core.XbU7b xbU7b) {
        return new Bv3FS((String) xbU7b.aXYSYCVY(LNd998w.eszJ2B0a.eszJ2B0a()));
    }
}
