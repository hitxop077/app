package com.paytm.eventflux.sdk;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.Qq2TyU2J;
import kotlinx.coroutines.flow.RNKsLmd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd {
    public static final AliKj1I aXYSYCVY;
    public static final Lazy dUI84;
    public static final Qq2TyU2J eLbhX59K;
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();
    public static XbU7b ivfTYNl;
    public static p525r5.XbU7b osx7Pl0E;
    public static final HashMap zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ com.paytm.eventflux.sdk.MY3jR $event;
        final /* synthetic */ JQAVH $publisher;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(com.paytm.eventflux.sdk.MY3jR mY3jR, JQAVH jqavh, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$event = mY3jR;
            this.$publisher = jqavh;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$event, this.$publisher, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            JQAVH jqavh;
            com.paytm.eventflux.sdk.MY3jR mY3jR;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.paytm.eventflux.sdk.MY3jR mY3jR2 = this.$event;
                if (mY3jR2 != null) {
                    jqavh = this.$publisher;
                    AliKj1I aliKj1I = N1vNRFSd.aXYSYCVY;
                    this.L$0 = jqavh;
                    this.L$1 = mY3jR2;
                    this.label = 1;
                    if (aliKj1I.emit(mY3jR2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mY3jR = mY3jR2;
                }
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mY3jR = (com.paytm.eventflux.sdk.MY3jR) this.L$1;
            jqavh = (JQAVH) this.L$0;
            ResultKt.throwOnFailure(obj);
            p525r5.XbU7b xbU7b = N1vNRFSd.osx7Pl0E;
            if (xbU7b != null) {
                xbU7b.ivfTYNl(jqavh.getPublisherName(), mY3jR.eLbhX59K());
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ String $jsonString;
        final /* synthetic */ JQAVH $publisher;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(JQAVH jqavh, String str, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$publisher = jqavh;
            this.$jsonString = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$publisher, this.$jsonString, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            com.paytm.eventflux.sdk.MY3jR mY3jR;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.paytm.eventflux.sdk.MY3jR mY3jRIvfTYNl = W7Cnq5.eszJ2B0a.ivfTYNl(this.$publisher, this.$jsonString, N1vNRFSd.ivfTYNl, N1vNRFSd.zDWsfFRp, N1vNRFSd.osx7Pl0E);
                if (mY3jRIvfTYNl != null) {
                    AliKj1I aliKj1I = N1vNRFSd.aXYSYCVY;
                    this.L$0 = mY3jRIvfTYNl;
                    this.label = 1;
                    if (aliKj1I.emit(mY3jRIvfTYNl, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mY3jR = mY3jRIvfTYNl;
                }
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mY3jR = (com.paytm.eventflux.sdk.MY3jR) this.L$0;
            ResultKt.throwOnFailure(obj);
            p525r5.XbU7b xbU7b = N1vNRFSd.osx7Pl0E;
            if (xbU7b != null) {
                xbU7b.ivfTYNl(this.$publisher.getPublisherName(), mY3jR.eLbhX59K());
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<com.paytm.eventflux.sdk.MY3jR, Boolean> $collect;
        final /* synthetic */ List<HicDZW> $eventTypes;
        final /* synthetic */ Function1<com.paytm.eventflux.sdk.MY3jR, Boolean> $filter;
        final /* synthetic */ Lx1jI $subscriber;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements kotlinx.coroutines.flow.HicDZW {
            public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;
            public final /* synthetic */ Lx1jI vo5p9AUA;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;
                public final /* synthetic */ Lx1jI vo5p9AUA;

                /* JADX INFO: renamed from: com.paytm.eventflux.sdk.N1vNRFSd$RFQ3AA8$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
                public static final class C1170MY3jR extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public C1170MY3jR(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return MY3jR.this.emit(null, this);
                    }
                }

                public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh, Lx1jI lx1jI) {
                    this.njNibPNp = jqavh;
                    this.vo5p9AUA = lx1jI;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.JQAVH
                public final Object emit(Object obj, Continuation continuation) {
                    C1170MY3jR c1170MY3jR;
                    if (continuation instanceof C1170MY3jR) {
                        c1170MY3jR = (C1170MY3jR) continuation;
                        int i10 = c1170MY3jR.label;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c1170MY3jR.label = i10 - Integer.MIN_VALUE;
                        } else {
                            c1170MY3jR = new C1170MY3jR(continuation);
                        }
                    } else {
                        c1170MY3jR = new C1170MY3jR(continuation);
                    }
                    Object obj2 = c1170MY3jR.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i11 = c1170MY3jR.label;
                    if (i11 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                        com.paytm.eventflux.sdk.MY3jR mY3jR = (com.paytm.eventflux.sdk.MY3jR) obj;
                        if (Intrinsics.areEqual(mY3jR.aXYSYCVY().getPublisherName(), this.vo5p9AUA.getSubscriberName())) {
                            p525r5.XbU7b xbU7b = N1vNRFSd.osx7Pl0E;
                            if (xbU7b != null) {
                                xbU7b.eLbhX59K(mY3jR.aXYSYCVY().getPublisherName(), this.vo5p9AUA.getSubscriberName(), mY3jR.eLbhX59K());
                            }
                        } else {
                            c1170MY3jR.label = 1;
                            if (jqavh.emit(obj, c1170MY3jR) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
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

            public AAnYcst(kotlinx.coroutines.flow.HicDZW hicDZW, Lx1jI lx1jI) {
                this.njNibPNp = hicDZW;
                this.vo5p9AUA = lx1jI;
            }

            @Override // kotlinx.coroutines.flow.HicDZW
            public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
                Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh, this.vo5p9AUA), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w implements kotlinx.coroutines.flow.HicDZW {
            public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;
            public final /* synthetic */ Function1 vo5p9AUA;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;
                public final /* synthetic */ Function1 vo5p9AUA;

                /* JADX INFO: renamed from: com.paytm.eventflux.sdk.N1vNRFSd$RFQ3AA8$LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
                public static final class C1171MY3jR extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public C1171MY3jR(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return MY3jR.this.emit(null, this);
                    }
                }

                public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh, Function1 function1) {
                    this.njNibPNp = jqavh;
                    this.vo5p9AUA = function1;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.JQAVH
                public final Object emit(Object obj, Continuation continuation) {
                    C1171MY3jR c1171MY3jR;
                    if (continuation instanceof C1171MY3jR) {
                        c1171MY3jR = (C1171MY3jR) continuation;
                        int i10 = c1171MY3jR.label;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c1171MY3jR.label = i10 - Integer.MIN_VALUE;
                        } else {
                            c1171MY3jR = new C1171MY3jR(continuation);
                        }
                    } else {
                        c1171MY3jR = new C1171MY3jR(continuation);
                    }
                    Object obj2 = c1171MY3jR.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i11 = c1171MY3jR.label;
                    if (i11 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                        if (((Boolean) this.vo5p9AUA.invoke((com.paytm.eventflux.sdk.MY3jR) obj)).booleanValue()) {
                            c1171MY3jR.label = 1;
                            if (jqavh.emit(obj, c1171MY3jR) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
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

            public LNd998w(kotlinx.coroutines.flow.HicDZW hicDZW, Function1 function1) {
                this.njNibPNp = hicDZW;
                this.vo5p9AUA = function1;
            }

            @Override // kotlinx.coroutines.flow.HicDZW
            public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
                Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh, this.vo5p9AUA), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ Function1 njNibPNp;
            public final /* synthetic */ Lx1jI vo5p9AUA;

            public MY3jR(Function1 function1, Lx1jI lx1jI) {
                this.njNibPNp = function1;
                this.vo5p9AUA = lx1jI;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(com.paytm.eventflux.sdk.MY3jR mY3jR, Continuation continuation) {
                boolean zBooleanValue = ((Boolean) this.njNibPNp.invoke(mY3jR)).booleanValue();
                p525r5.XbU7b xbU7b = N1vNRFSd.osx7Pl0E;
                if (xbU7b != null) {
                    xbU7b.zDWsfFRp(this.vo5p9AUA.getSubscriberName(), mY3jR.aXYSYCVY().getPublisherName(), mY3jR.eLbhX59K(), zBooleanValue);
                }
                mY3jR.eLbhX59K().getValue();
                this.vo5p9AUA.getSubscriberName();
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.paytm.eventflux.sdk.N1vNRFSd$RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1172RFQ3AA8 implements kotlinx.coroutines.flow.HicDZW {
            public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;
            public final /* synthetic */ List vo5p9AUA;

            /* JADX INFO: renamed from: com.paytm.eventflux.sdk.N1vNRFSd$RFQ3AA8$RFQ3AA8$MY3jR */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;
                public final /* synthetic */ List vo5p9AUA;

                /* JADX INFO: renamed from: com.paytm.eventflux.sdk.N1vNRFSd$RFQ3AA8$RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
                public static final class C1173MY3jR extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public C1173MY3jR(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return MY3jR.this.emit(null, this);
                    }
                }

                public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh, List list) {
                    this.njNibPNp = jqavh;
                    this.vo5p9AUA = list;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.JQAVH
                public final Object emit(Object obj, Continuation continuation) {
                    C1173MY3jR c1173MY3jR;
                    Object next;
                    if (continuation instanceof C1173MY3jR) {
                        c1173MY3jR = (C1173MY3jR) continuation;
                        int i10 = c1173MY3jR.label;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c1173MY3jR.label = i10 - Integer.MIN_VALUE;
                        } else {
                            c1173MY3jR = new C1173MY3jR(continuation);
                        }
                    } else {
                        c1173MY3jR = new C1173MY3jR(continuation);
                    }
                    Object obj2 = c1173MY3jR.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i11 = c1173MY3jR.label;
                    if (i11 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                        com.paytm.eventflux.sdk.MY3jR mY3jR = (com.paytm.eventflux.sdk.MY3jR) obj;
                        Iterator it2 = this.vo5p9AUA.iterator();
                        do {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                        } while (((HicDZW) next).getValue() != mY3jR.eLbhX59K().getValue());
                        if (next != null) {
                            c1173MY3jR.label = 1;
                            if (jqavh.emit(obj, c1173MY3jR) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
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

            public C1172RFQ3AA8(kotlinx.coroutines.flow.HicDZW hicDZW, List list) {
                this.njNibPNp = hicDZW;
                this.vo5p9AUA = list;
            }

            @Override // kotlinx.coroutines.flow.HicDZW
            public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
                Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh, this.vo5p9AUA), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RFQ3AA8(Lx1jI lx1jI, List<? extends HicDZW> list, Function1<? super com.paytm.eventflux.sdk.MY3jR, Boolean> function1, Function1<? super com.paytm.eventflux.sdk.MY3jR, Boolean> function2, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$subscriber = lx1jI;
            this.$eventTypes = list;
            this.$filter = function1;
            this.$collect = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$subscriber, this.$eventTypes, this.$filter, this.$collect, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                LNd998w lNd998w = new LNd998w(new C1172RFQ3AA8(new AAnYcst(N1vNRFSd.eLbhX59K, this.$subscriber), this.$eventTypes), this.$filter);
                MY3jR mY3jR = new MY3jR(this.$collect, this.$subscriber);
                this.label = 1;
                if (lNd998w.collect(mY3jR, this) == coroutine_suspended) {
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
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        AliKj1I aliKj1IAXYSYCVY = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        aXYSYCVY = aliKj1IAXYSYCVY;
        eLbhX59K = kotlinx.coroutines.flow.Lx1jI.eszJ2B0a(aliKj1IAXYSYCVY);
        zDWsfFRp = new HashMap();
        dUI84 = LazyKt.lazy(new Function0() { // from class: com.paytm.eventflux.sdk.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return N1vNRFSd.rjljd6i();
            }
        });
    }

    public static /* synthetic */ IDClkQ0 jAM6dcNA(N1vNRFSd n1vNRFSd, Lx1jI lx1jI, HicDZW hicDZW, Function1 function1, Function1 function2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            function1 = new Function1() { // from class: com.paytm.eventflux.sdk.LNd998w
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(N1vNRFSd.oyaOvpOs((MY3jR) obj2));
                }
            };
        }
        return n1vNRFSd.mTWLV(lx1jI, hicDZW, function1, function2);
    }

    public static final boolean n84TFkA9(com.paytm.eventflux.sdk.MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return true;
    }

    public static final boolean oyaOvpOs(com.paytm.eventflux.sdk.MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return true;
    }

    public static final QLaNltKD rjljd6i() {
        return YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY());
    }

    public static /* synthetic */ IDClkQ0 rtsRj(N1vNRFSd n1vNRFSd, Lx1jI lx1jI, List list, Function1 function1, Function1 function2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            function1 = new Function1() { // from class: com.paytm.eventflux.sdk.RFQ3AA8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(N1vNRFSd.n84TFkA9((MY3jR) obj2));
                }
            };
        }
        return n1vNRFSd.rJCQt16(lx1jI, list, function1, function2);
    }

    public final synchronized void bsO5Vo(JQAVH publisher) {
        Intrinsics.checkNotNullParameter(publisher, "publisher");
        q1ORKN();
        zDWsfFRp.remove(Integer.valueOf(publisher.hashCode()));
    }

    public final synchronized IDClkQ0 mTWLV(Lx1jI subscriber, HicDZW eventType, Function1 filter, Function1 collect) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(collect, "collect");
        return rJCQt16(subscriber, CollectionsKt.listOf(eventType), filter, collect);
    }

    public final void q1ORKN() {
        if (ivfTYNl == null) {
            throw new RuntimeException("Eventflux SDK is not initialized!");
        }
    }

    public final synchronized void qLLw0g(XbU7b provider, p525r5.MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        ivfTYNl = provider;
        osx7Pl0E = new p525r5.XbU7b(mY3jR);
    }

    public final synchronized IDClkQ0 rJCQt16(Lx1jI subscriber, List eventTypes, Function1 filter, Function1 collect) {
        try {
            Intrinsics.checkNotNullParameter(subscriber, "subscriber");
            Intrinsics.checkNotNullParameter(eventTypes, "eventTypes");
            Intrinsics.checkNotNullParameter(filter, "filter");
            Intrinsics.checkNotNullParameter(collect, "collect");
            q1ORKN();
            p525r5.XbU7b xbU7b = osx7Pl0E;
            if (xbU7b != null) {
                xbU7b.zPJpxWz(subscriber.getSubscriberName(), eventTypes);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return kotlinx.coroutines.Lx1jI.zDWsfFRp(zPJpxWz(), null, null, new RFQ3AA8(subscriber, eventTypes, filter, collect, null), 3, null);
    }

    public final synchronized void uTIfLNK0(JQAVH publisher, HicDZW eventType, GU39Hcg gU39Hcg) {
        Intrinsics.checkNotNullParameter(publisher, "publisher");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        q1ORKN();
        W7Cnq5 w7Cnq5 = W7Cnq5.eszJ2B0a;
        HashMap map = zDWsfFRp;
        if (w7Cnq5.aXYSYCVY(publisher, map)) {
            if (w7Cnq5.eLbhX59K(publisher, map, eventType)) {
                if (w7Cnq5.zDWsfFRp(eventType, gU39Hcg, ivfTYNl)) {
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(zPJpxWz(), null, null, new AAnYcst(new com.paytm.eventflux.sdk.MY3jR(eventType, gU39Hcg, publisher), publisher, null), 3, null);
                }
            }
        }
    }

    public final synchronized void uYRSwDm(JQAVH publisher, String jsonString) {
        Intrinsics.checkNotNullParameter(publisher, "publisher");
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        q1ORKN();
        if (W7Cnq5.eszJ2B0a.aXYSYCVY(publisher, zDWsfFRp)) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(zPJpxWz(), null, null, new MY3jR(publisher, jsonString, null), 3, null);
        }
    }

    public final synchronized void yxejkub(JQAVH publisher, List eventTypes) {
        Intrinsics.checkNotNullParameter(publisher, "publisher");
        Intrinsics.checkNotNullParameter(eventTypes, "eventTypes");
        q1ORKN();
        HashMap map = zDWsfFRp;
        map.containsKey(Integer.valueOf(publisher.hashCode()));
        map.put(Integer.valueOf(publisher.hashCode()), eventTypes);
        p525r5.XbU7b xbU7b = osx7Pl0E;
        if (xbU7b != null) {
            xbU7b.oZ7qYn(publisher.getPublisherName(), eventTypes);
        }
    }

    public final QLaNltKD zPJpxWz() {
        return (QLaNltKD) dUI84.getValue();
    }
}
