package com.paytm.android.chat.usecase.channel;

import com.paytm.android.chat.utils.AppUtilKt;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.FsJiNjAN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class O0DWnU implements UvR31Td {
    public static final AAnYcst q1ORKN = new AAnYcst(null);
    public static final int uTIfLNK0 = 8;
    public final S2.MY3jR aXYSYCVY;
    public final R2.N1vNRFSd dUI84;
    public final com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR eLbhX59K;
    public final com.paytm.android.chat.data.repository.RFQ3AA8 eszJ2B0a;
    public final Qq2TyU2J ivfTYNl;
    public final com.paytm.android.chat.utils.coroutine.MY3jR oZ7qYn;
    public final com.paytm.android.chat.usecase.messaging.MY3jR osx7Pl0E;
    public final kotlinx.coroutines.flow.CWlPQz9u qLLw0g;
    public volatile boolean rjljd6i;
    public final com.paytm.android.chat.data.MY3jR zDWsfFRp;
    public final kotlinx.coroutines.flow.ItX6BnZf zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class GU39Hcg extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public GU39Hcg(Continuation<? super GU39Hcg> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return O0DWnU.this.yxejkub(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class HicDZW extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return O0DWnU.this.jAM6dcNA(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        int label;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return O0DWnU.this.new LNd998w(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                O0DWnU o0DWnU = O0DWnU.this;
                this.label = 1;
                obj = O0DWnU.uYRSwDm(o0DWnU, false, this, 1, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            O0DWnU o0DWnU2 = O0DWnU.this;
            o0DWnU2.aXYSYCVY.zPJpxWz();
            o0DWnU2.aXYSYCVY.yxejkub(false);
            return obj;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super UjGBKKw> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static abstract class MY3jR {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends MY3jR {
            public final List eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(List channels) {
                super(null);
                Intrinsics.checkNotNullParameter(channels, "channels");
                this.eszJ2B0a = channels;
            }

            public final List eszJ2B0a() {
                return this.eszJ2B0a;
            }
        }

        /* JADX INFO: renamed from: com.paytm.android.chat.usecase.channel.O0DWnU$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1016MY3jR extends MY3jR {
            public static final C1016MY3jR eszJ2B0a = new C1016MY3jR();

            public C1016MY3jR() {
                super(null);
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class N1vNRFSd implements kotlinx.coroutines.flow.JQAVH {
        public final /* synthetic */ Ref.IntRef gmzPK;
        public final /* synthetic */ Ref.ObjectRef njNibPNp;
        public final /* synthetic */ O0DWnU vo5p9AUA;
        public final /* synthetic */ int zYD7SXW6;

        public static final class MY3jR extends ContinuationImpl {
            Object L$0;
            Object L$1;
            int label;
            /* synthetic */ Object result;

            public MY3jR(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return N1vNRFSd.this.emit(null, this);
            }
        }

        public N1vNRFSd(Ref.ObjectRef objectRef, O0DWnU o0DWnU, Ref.IntRef intRef, int i10) {
            this.njNibPNp = objectRef;
            this.vo5p9AUA = o0DWnU;
            this.gmzPK = intRef;
            this.zYD7SXW6 = i10;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0017  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlinx.coroutines.flow.JQAVH
        public final Object emit(Object obj, Continuation continuation) {
            MY3jR mY3jR;
            Ref.ObjectRef objectRef;
            List list;
            T aAnYcst;
            Ref.ObjectRef objectRef2;
            List list2;
            kotlinx.coroutines.flow.ItX6BnZf itX6BnZf;
            Object value;
            if (continuation instanceof MY3jR) {
                mY3jR = (MY3jR) continuation;
                int i10 = mY3jR.label;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    mY3jR.label = i10 - Integer.MIN_VALUE;
                } else {
                    mY3jR = new MY3jR(continuation);
                }
            } else {
                mY3jR = new MY3jR(continuation);
            }
            Object obj2 = mY3jR.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = mY3jR.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj2);
                Ref.ObjectRef objectRef3 = this.njNibPNp;
                p217h2.UjGBKKw ujGBKKw = (p217h2.UjGBKKw) obj;
                MY3jR mY3jR2 = (MY3jR) objectRef3.element;
                if (Intrinsics.areEqual(mY3jR2, MY3jR.C1016MY3jR.eszJ2B0a)) {
                    List listEszJ2B0a = ujGBKKw.eszJ2B0a();
                    com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = this.vo5p9AUA.eszJ2B0a;
                    mY3jR.L$0 = objectRef3;
                    mY3jR.L$1 = listEszJ2B0a;
                    mY3jR.label = 1;
                    if (rfq3aa8.jwHWK(listEszJ2B0a, mY3jR) != coroutine_suspended) {
                        objectRef2 = objectRef3;
                        list2 = listEszJ2B0a;
                        this.gmzPK.element += list2.size();
                        itX6BnZf = this.vo5p9AUA.zPJpxWz;
                        do {
                            value = itX6BnZf.getValue();
                        } while (!itX6BnZf.compareAndSet(value, QChIE25g.aXYSYCVY((QChIE25g) value, false, false, false, 0, false, null, true, 63, null)));
                        Objects.toString(this.vo5p9AUA.aXYSYCVY().getValue());
                        objectRef = objectRef2;
                        aAnYcst = new MY3jR.AAnYcst(CollectionsKt.emptyList());
                    }
                } else {
                    if (!(mY3jR2 instanceof MY3jR.AAnYcst)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    MY3jR.AAnYcst aAnYcst2 = (MY3jR.AAnYcst) mY3jR2;
                    if (aAnYcst2.eszJ2B0a().size() >= this.zYD7SXW6 || ujGBKKw.aXYSYCVY()) {
                        List listPlus = CollectionsKt.plus((Collection) aAnYcst2.eszJ2B0a(), (Iterable) ujGBKKw.eszJ2B0a());
                        com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa9 = this.vo5p9AUA.eszJ2B0a;
                        mY3jR.L$0 = objectRef3;
                        mY3jR.L$1 = listPlus;
                        mY3jR.label = 2;
                        if (rfq3aa9.jwHWK(listPlus, mY3jR) != coroutine_suspended) {
                            objectRef = objectRef3;
                            list = listPlus;
                            this.gmzPK.element += list.size();
                            aAnYcst = new MY3jR.AAnYcst(CollectionsKt.emptyList());
                        }
                    } else {
                        objectRef = objectRef3;
                        aAnYcst = new MY3jR.AAnYcst(CollectionsKt.plus((Collection) aAnYcst2.eszJ2B0a(), (Iterable) ujGBKKw.eszJ2B0a()));
                    }
                }
                return coroutine_suspended;
            }
            if (i11 == 1) {
                list2 = (List) mY3jR.L$1;
                Ref.ObjectRef objectRef4 = (Ref.ObjectRef) mY3jR.L$0;
                ResultKt.throwOnFailure(obj2);
                objectRef2 = objectRef4;
                this.gmzPK.element += list2.size();
                itX6BnZf = this.vo5p9AUA.zPJpxWz;
                do {
                    value = itX6BnZf.getValue();
                } while (!itX6BnZf.compareAndSet(value, QChIE25g.aXYSYCVY((QChIE25g) value, false, false, false, 0, false, null, true, 63, null)));
                Objects.toString(this.vo5p9AUA.aXYSYCVY().getValue());
                objectRef = objectRef2;
                aAnYcst = new MY3jR.AAnYcst(CollectionsKt.emptyList());
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) mY3jR.L$1;
                objectRef = (Ref.ObjectRef) mY3jR.L$0;
                ResultKt.throwOnFailure(obj2);
                this.gmzPK.element += list.size();
                aAnYcst = new MY3jR.AAnYcst(CollectionsKt.emptyList());
            }
            objectRef.element = aAnYcst;
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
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
            return O0DWnU.this.q1ORKN(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class W7Cnq5 implements kotlinx.coroutines.flow.JQAVH {
        public final /* synthetic */ Ref.IntRef gmzPK;
        public final /* synthetic */ Ref.ObjectRef njNibPNp;
        public final /* synthetic */ O0DWnU vo5p9AUA;
        public final /* synthetic */ int zYD7SXW6;

        public static final class MY3jR extends ContinuationImpl {
            Object L$0;
            Object L$1;
            int label;
            /* synthetic */ Object result;

            public MY3jR(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return W7Cnq5.this.emit(null, this);
            }
        }

        public W7Cnq5(Ref.ObjectRef objectRef, O0DWnU o0DWnU, Ref.IntRef intRef, int i10) {
            this.njNibPNp = objectRef;
            this.vo5p9AUA = o0DWnU;
            this.gmzPK = intRef;
            this.zYD7SXW6 = i10;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0017  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlinx.coroutines.flow.JQAVH
        public final Object emit(Object obj, Continuation continuation) {
            MY3jR mY3jR;
            Ref.ObjectRef objectRef;
            List list;
            MY3jR.AAnYcst aAnYcst;
            Ref.ObjectRef objectRef2;
            List list2;
            kotlinx.coroutines.flow.ItX6BnZf itX6BnZf;
            Object value;
            T aAnYcst2;
            if (continuation instanceof MY3jR) {
                mY3jR = (MY3jR) continuation;
                int i10 = mY3jR.label;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    mY3jR.label = i10 - Integer.MIN_VALUE;
                } else {
                    mY3jR = new MY3jR(continuation);
                }
            } else {
                mY3jR = new MY3jR(continuation);
            }
            Object obj2 = mY3jR.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = mY3jR.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj2);
                Ref.ObjectRef objectRef3 = this.njNibPNp;
                p217h2.UjGBKKw ujGBKKw = (p217h2.UjGBKKw) obj;
                MY3jR mY3jR2 = (MY3jR) objectRef3.element;
                if (Intrinsics.areEqual(mY3jR2, MY3jR.C1016MY3jR.eszJ2B0a)) {
                    List listEszJ2B0a = ujGBKKw.eszJ2B0a();
                    com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = this.vo5p9AUA.eszJ2B0a;
                    mY3jR.L$0 = objectRef3;
                    mY3jR.L$1 = listEszJ2B0a;
                    mY3jR.label = 1;
                    if (rfq3aa8.jwHWK(listEszJ2B0a, mY3jR) != coroutine_suspended) {
                        objectRef2 = objectRef3;
                        list2 = listEszJ2B0a;
                        this.gmzPK.element += list2.size();
                        itX6BnZf = this.vo5p9AUA.zPJpxWz;
                        do {
                            value = itX6BnZf.getValue();
                        } while (!itX6BnZf.compareAndSet(value, QChIE25g.aXYSYCVY((QChIE25g) value, false, false, false, 0, false, null, true, 63, null)));
                        aAnYcst2 = new MY3jR.AAnYcst(CollectionsKt.emptyList());
                    }
                } else {
                    if (!(mY3jR2 instanceof MY3jR.AAnYcst)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    MY3jR.AAnYcst aAnYcst3 = (MY3jR.AAnYcst) mY3jR2;
                    if (aAnYcst3.eszJ2B0a().size() >= this.zYD7SXW6 || ujGBKKw.aXYSYCVY()) {
                        List listPlus = CollectionsKt.plus((Collection) aAnYcst3.eszJ2B0a(), (Iterable) ujGBKKw.eszJ2B0a());
                        com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa9 = this.vo5p9AUA.eszJ2B0a;
                        mY3jR.L$0 = objectRef3;
                        mY3jR.L$1 = listPlus;
                        mY3jR.label = 2;
                        if (rfq3aa9.jwHWK(listPlus, mY3jR) != coroutine_suspended) {
                            objectRef = objectRef3;
                            list = listPlus;
                            this.gmzPK.element += list.size();
                            aAnYcst = new MY3jR.AAnYcst(CollectionsKt.emptyList());
                        }
                    } else {
                        objectRef = objectRef3;
                        aAnYcst = new MY3jR.AAnYcst(CollectionsKt.plus((Collection) aAnYcst3.eszJ2B0a(), (Iterable) ujGBKKw.eszJ2B0a()));
                    }
                    objectRef2 = objectRef;
                    aAnYcst2 = aAnYcst;
                }
                return coroutine_suspended;
            }
            if (i11 == 1) {
                list2 = (List) mY3jR.L$1;
                Ref.ObjectRef objectRef4 = (Ref.ObjectRef) mY3jR.L$0;
                ResultKt.throwOnFailure(obj2);
                objectRef2 = objectRef4;
                this.gmzPK.element += list2.size();
                itX6BnZf = this.vo5p9AUA.zPJpxWz;
                do {
                    value = itX6BnZf.getValue();
                } while (!itX6BnZf.compareAndSet(value, QChIE25g.aXYSYCVY((QChIE25g) value, false, false, false, 0, false, null, true, 63, null)));
                aAnYcst2 = new MY3jR.AAnYcst(CollectionsKt.emptyList());
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) mY3jR.L$1;
                objectRef = (Ref.ObjectRef) mY3jR.L$0;
                ResultKt.throwOnFailure(obj2);
                this.gmzPK.element += list.size();
                aAnYcst = new MY3jR.AAnYcst(CollectionsKt.emptyList());
                objectRef2 = objectRef;
                aAnYcst2 = aAnYcst;
            }
            objectRef2.element = aAnYcst2;
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class XbU7b extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return O0DWnU.this.uTIfLNK0(false, this);
        }
    }

    public O0DWnU(com.paytm.android.chat.data.repository.RFQ3AA8 repository, S2.MY3jR sessionManager, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR sharedPrefs, com.paytm.android.chat.data.MY3jR configStore, Qq2TyU2J channelDataService, com.paytm.android.chat.usecase.messaging.MY3jR daakRolloutUseCase, R2.N1vNRFSd analyticsManager) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(sessionManager, "sessionManager");
        Intrinsics.checkNotNullParameter(sharedPrefs, "sharedPrefs");
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(channelDataService, "channelDataService");
        Intrinsics.checkNotNullParameter(daakRolloutUseCase, "daakRolloutUseCase");
        Intrinsics.checkNotNullParameter(analyticsManager, "analyticsManager");
        this.eszJ2B0a = repository;
        this.aXYSYCVY = sessionManager;
        this.eLbhX59K = sharedPrefs;
        this.zDWsfFRp = configStore;
        this.ivfTYNl = channelDataService;
        this.osx7Pl0E = daakRolloutUseCase;
        this.dUI84 = analyticsManager;
        this.oZ7qYn = new com.paytm.android.chat.utils.coroutine.MY3jR();
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a(QChIE25g.oZ7qYn.eszJ2B0a());
        this.zPJpxWz = itX6BnZfEszJ2B0a;
        this.qLLw0g = kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a);
    }

    public static /* synthetic */ Object uYRSwDm(O0DWnU o0DWnU, boolean z10, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return o0DWnU.uTIfLNK0(z10, continuation);
    }

    @Override // com.paytm.android.chat.usecase.channel.UvR31Td
    public kotlinx.coroutines.flow.CWlPQz9u aXYSYCVY() {
        return this.qLLw0g;
    }

    @Override // com.paytm.android.chat.usecase.channel.UvR31Td
    public Object eszJ2B0a(Continuation continuation) {
        return this.oZ7qYn.osx7Pl0E(new LNd998w(null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006f, code lost:
    
        if (r8.oG3PNj(r7, r0) == r1) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object jAM6dcNA(kotlin.Triple r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.paytm.android.chat.usecase.channel.O0DWnU.HicDZW
            if (r0 == 0) goto L13
            r0 = r8
            com.paytm.android.chat.usecase.channel.O0DWnU$HicDZW r0 = (com.paytm.android.chat.usecase.channel.O0DWnU.HicDZW) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.paytm.android.chat.usecase.channel.O0DWnU$HicDZW r0 = new com.paytm.android.chat.usecase.channel.O0DWnU$HicDZW
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r8)
            goto L72
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            java.lang.Object r7 = r0.L$0
            java.util.List r7 = (java.util.List) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L64
        L3c:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r8 = r7.component1()
            java.util.List r8 = (java.util.List) r8
            java.lang.Object r2 = r7.component2()
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r7 = r7.component3()
            java.lang.String r7 = (java.lang.String) r7
            com.paytm.android.chat.usecase.channel.Qq2TyU2J r5 = r6.ivfTYNl
            r5.eszJ2B0a(r7)
            com.paytm.android.chat.data.repository.RFQ3AA8 r7 = r6.eszJ2B0a
            r0.L$0 = r2
            r0.label = r4
            java.lang.Object r7 = r7.jwHWK(r8, r0)
            if (r7 != r1) goto L63
            goto L71
        L63:
            r7 = r2
        L64:
            com.paytm.android.chat.data.repository.RFQ3AA8 r8 = r6.eszJ2B0a
            r2 = 0
            r0.L$0 = r2
            r0.label = r3
            java.lang.Object r7 = r8.oG3PNj(r7, r0)
            if (r7 != r1) goto L72
        L71:
            return r1
        L72:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.usecase.channel.O0DWnU.jAM6dcNA(kotlin.Triple, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void mTWLV() {
        this.eLbhX59K.dUI84("last_refresh_channel_time", com.paytm.android.chat.utils.SFMiYa.eszJ2B0a());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0078, code lost:
    
        if (r8 == r1) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object q1ORKN(java.lang.Throwable r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.paytm.android.chat.usecase.channel.O0DWnU.RFQ3AA8
            if (r0 == 0) goto L13
            r0 = r8
            com.paytm.android.chat.usecase.channel.O0DWnU$RFQ3AA8 r0 = (com.paytm.android.chat.usecase.channel.O0DWnU.RFQ3AA8) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.paytm.android.chat.usecase.channel.O0DWnU$RFQ3AA8 r0 = new com.paytm.android.chat.usecase.channel.O0DWnU$RFQ3AA8
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3f
            if (r2 == r5) goto L37
            if (r2 != r4) goto L2f
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L2d
            goto L7b
        L2d:
            r7 = move-exception
            goto L7e
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L37:
            java.lang.Object r7 = r0.L$0
            U2.MY3jR r7 = (U2.MY3jR) r7
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L2d
            goto L5f
        L3f:
            kotlin.ResultKt.throwOnFailure(r8)
            boolean r8 = r6.rjljd6i
            if (r8 == 0) goto L4c
            com.paytm.android.chat.usecase.channel.UjGBKKw$MY3jR r7 = new com.paytm.android.chat.usecase.channel.UjGBKKw$MY3jR
            r7.<init>(r5)
            return r7
        L4c:
            r6.rjljd6i = r5
            U2.MY3jR r7 = com.paytm.android.chat.utils.AppUtilKt.dUI84(r7)     // Catch: java.lang.Throwable -> L2d
            com.paytm.android.chat.usecase.channel.Qq2TyU2J r8 = r6.ivfTYNl     // Catch: java.lang.Throwable -> L2d
            r0.L$0 = r7     // Catch: java.lang.Throwable -> L2d
            r0.label = r5     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r8 = r8.ivfTYNl(r0)     // Catch: java.lang.Throwable -> L2d
            if (r8 != r1) goto L5f
            goto L7a
        L5f:
            com.paytm.android.chat.usecase.channel.Qq2TyU2J r8 = r6.ivfTYNl     // Catch: java.lang.Throwable -> L2d
            r8.eLbhX59K()     // Catch: java.lang.Throwable -> L2d
            r8 = 0
            if (r7 == 0) goto L6c
            java.lang.Long r7 = r7.getPurgeResyncTimestamp()     // Catch: java.lang.Throwable -> L2d
            goto L6d
        L6c:
            r7 = r8
        L6d:
            r6.zPJpxWz(r7)     // Catch: java.lang.Throwable -> L2d
            r0.L$0 = r8     // Catch: java.lang.Throwable -> L2d
            r0.label = r4     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r8 = r6.yxejkub(r0)     // Catch: java.lang.Throwable -> L2d
            if (r8 != r1) goto L7b
        L7a:
            return r1
        L7b:
            r6.rjljd6i = r3
            return r8
        L7e:
            r6.rjljd6i = r3
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.usecase.channel.O0DWnU.q1ORKN(java.lang.Throwable, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Long qLLw0g() {
        Long lValueOf = Long.valueOf(this.eLbhX59K.getLong("last_refresh_channel_time", -1L));
        if (lValueOf.longValue() != -1) {
            return lValueOf;
        }
        return null;
    }

    public final boolean rJCQt16(Throwable th2) {
        U2.MY3jR mY3jRDUI84 = AppUtilKt.dUI84(th2);
        if (mY3jRDUI84 == null || mY3jRDUI84.getErrorCode() != 410) {
            return false;
        }
        String changelogApiStatusCode = mY3jRDUI84.getChangelogApiStatusCode();
        return changelogApiStatusCode == null || Intrinsics.areEqual(changelogApiStatusCode, "PURGE_REQUIRED");
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0248 A[Catch: Exception -> 0x0200, TryCatch #8 {Exception -> 0x0200, blocks: (B:86:0x01e5, B:88:0x01eb, B:94:0x0205, B:99:0x020e, B:100:0x0210, B:102:0x0234, B:103:0x0248, B:104:0x024a, B:106:0x0267, B:110:0x0279), top: B:227:0x01e5 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0276  */
    /* JADX WARN: Code duplicated, block: B:109:0x0278  */
    /* JADX WARN: Code duplicated, block: B:118:0x029f  */
    /* JADX WARN: Code duplicated, block: B:126:0x02b1 A[Catch: Exception -> 0x038e, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x038e, blocks: (B:113:0x0281, B:126:0x02b1, B:130:0x02bb), top: B:216:0x0281 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:138:0x02de  */
    /* JADX WARN: Code duplicated, block: B:141:0x02e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:142:0x02e8 A[Catch: Exception -> 0x02f0, TryCatch #0 {Exception -> 0x02f0, blocks: (B:158:0x032c, B:159:0x032e, B:139:0x02e1, B:142:0x02e8, B:146:0x02f3, B:148:0x02f7, B:152:0x0300, B:155:0x0314), top: B:212:0x02e1 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:148:0x02f7 A[Catch: Exception -> 0x02f0, TryCatch #0 {Exception -> 0x02f0, blocks: (B:158:0x032c, B:159:0x032e, B:139:0x02e1, B:142:0x02e8, B:146:0x02f3, B:148:0x02f7, B:152:0x0300, B:155:0x0314), top: B:212:0x02e1 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:154:0x0312 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:157:0x032a  */
    /* JADX WARN: Code duplicated, block: B:162:0x033f  */
    /* JADX WARN: Code duplicated, block: B:163:0x0342  */
    /* JADX WARN: Code duplicated, block: B:165:0x0346  */
    /* JADX WARN: Code duplicated, block: B:166:0x0349  */
    /* JADX WARN: Code duplicated, block: B:172:0x0370 A[Catch: Exception -> 0x037d, TryCatch #11 {Exception -> 0x037d, blocks: (B:168:0x0357, B:170:0x0361, B:172:0x0370, B:174:0x0378, B:181:0x0385), top: B:232:0x0357 }] */
    /* JADX WARN: Code duplicated, block: B:177:0x037f  */
    /* JADX WARN: Code duplicated, block: B:179:0x0382  */
    /* JADX WARN: Code duplicated, block: B:180:0x0384  */
    /* JADX WARN: Code duplicated, block: B:193:0x039f A[Catch: Exception -> 0x03b2, TryCatch #7 {Exception -> 0x03b2, blocks: (B:191:0x0399, B:193:0x039f, B:198:0x03b5), top: B:226:0x0399 }] */
    /* JADX WARN: Code duplicated, block: B:195:0x03b0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:196:0x03b1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:202:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:203:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:208:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:211:0x03f4 A[LOOP:5: B:58:0x00f2->B:211:0x03f4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:216:0x0281 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x0287 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x0399 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:0x01e5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:230:0x0127 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:250:0x011a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:66:0x0160  */
    /* JADX WARN: Code duplicated, block: B:70:0x0180  */
    /* JADX WARN: Code duplicated, block: B:73:0x0194  */
    /* JADX WARN: Code duplicated, block: B:76:0x019d  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:88:0x01eb A[Catch: Exception -> 0x0200, TryCatch #8 {Exception -> 0x0200, blocks: (B:86:0x01e5, B:88:0x01eb, B:94:0x0205, B:99:0x020e, B:100:0x0210, B:102:0x0234, B:103:0x0248, B:104:0x024a, B:106:0x0267, B:110:0x0279), top: B:227:0x01e5 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ff A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:96:0x0209  */
    /* JADX WARN: Code duplicated, block: B:97:0x020b  */
    /* JADX WARN: Code duplicated, block: B:99:0x020e A[Catch: Exception -> 0x0200, TryCatch #8 {Exception -> 0x0200, blocks: (B:86:0x01e5, B:88:0x01eb, B:94:0x0205, B:99:0x020e, B:100:0x0210, B:102:0x0234, B:103:0x0248, B:104:0x024a, B:106:0x0267, B:110:0x0279), top: B:227:0x01e5 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v47 */
    /* JADX WARN: Type inference failed for: r10v48 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r31v0, types: [com.paytm.android.chat.usecase.channel.O0DWnU] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [T, com.paytm.android.chat.usecase.channel.O0DWnU$MY3jR$MY3jR, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1, types: [int] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15, types: [int] */
    /* JADX WARN: Type inference failed for: r8v16, types: [int] */
    /* JADX WARN: Type inference failed for: r8v17, types: [int] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24, types: [int] */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v35 */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v39 */
    /* JADX WARN: Type inference failed for: r8v40 */
    /* JADX WARN: Type inference failed for: r8v41 */
    /* JADX WARN: Type inference failed for: r8v42 */
    /* JADX WARN: Type inference failed for: r8v43 */
    /* JADX WARN: Type inference failed for: r8v44 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19, types: [int] */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [int] */
    /* JADX WARN: Type inference failed for: r9v9 */
    public final Object uTIfLNK0(boolean z10, Continuation continuation) {
        XbU7b xbU7b;
        int i10;
        int i11;
        ?? r10;
        Ref.IntRef intRef;
        boolean z11;
        ?? r11;
        Object objQ1ORKN;
        boolean z12;
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf;
        Object value;
        boolean z13;
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf2;
        Object value2;
        QChIE25g qChIE25g;
        boolean z14;
        ?? r12;
        int i12;
        ?? r13;
        ?? r14;
        Object objQ1ORKN2;
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf3;
        Object value3;
        QChIE25g qChIE25g2;
        ?? r20;
        boolean z15;
        long jLongValue;
        ?? r15;
        String strOsx7Pl0E;
        Long lQLLw0g;
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf4;
        Object value4;
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf5;
        kotlinx.coroutines.flow.HicDZW hicDZWAXYSYCVY;
        Ref.ObjectRef objectRef;
        N1vNRFSd n1vNRFSd;
        Ref.IntRef intRef2;
        Ref.ObjectRef objectRef2;
        ?? r16;
        ?? r17;
        ?? r18;
        ?? r19;
        boolean z16;
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf6;
        Object value5;
        QChIE25g qChIE25g3;
        int i13;
        int i14;
        Triple triple;
        Triple triple2;
        ?? r21;
        ?? r22;
        int i15;
        com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR mY3jR;
        List list;
        List list2;
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf7;
        Object value6;
        QChIE25g qChIE25g4;
        int iOsx7Pl0E;
        boolean z17;
        boolean z18;
        int size;
        boolean z19;
        List list3;
        if (continuation instanceof XbU7b) {
            xbU7b = (XbU7b) continuation;
            int i16 = xbU7b.label;
            if ((i16 & Integer.MIN_VALUE) != 0) {
                xbU7b.label = i16 - Integer.MIN_VALUE;
            } else {
                xbU7b = new XbU7b(continuation);
            }
        } else {
            xbU7b = new XbU7b(continuation);
        }
        Object objPXVfQS = xbU7b.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i17 = xbU7b.label;
        try {
            try {
                switch (i17) {
                    case 0:
                        ResultKt.throwOnFailure(objPXVfQS);
                        Qq2TyU2J qq2TyU2J = this.ivfTYNl;
                        z15 = z10;
                        xbU7b.Z$0 = z15;
                        xbU7b.label = 1;
                        objPXVfQS = qq2TyU2J.pXVfQS(xbU7b);
                        if (objPXVfQS != coroutine_suspended) {
                            jLongValue = ((Number) objPXVfQS).longValue();
                            if (jLongValue != 0) {
                                r15 = 1;
                            } else {
                                r15 = 0;
                            }
                            strOsx7Pl0E = this.ivfTYNl.osx7Pl0E();
                            lQLLw0g = qLLw0g();
                            itX6BnZf4 = this.zPJpxWz;
                            while (true) {
                                value4 = itX6BnZf4.getValue();
                                itX6BnZf5 = itX6BnZf4;
                                if (itX6BnZf5.compareAndSet(value4, QChIE25g.aXYSYCVY((QChIE25g) value4, false, r15, false, 0, false, lQLLw0g, false, 89, null))) {
                                    Objects.toString(aXYSYCVY().getValue());
                                    if (r15 == 0) {
                                        try {
                                            intRef = new Ref.IntRef();
                                            int iUYRSwDm = this.zDWsfFRp.uYRSwDm();
                                            try {
                                                hicDZWAXYSYCVY = this.ivfTYNl.aXYSYCVY();
                                                ?? r23 = MY3jR.C1016MY3jR.eszJ2B0a;
                                                Intrinsics.checkNotNull(r23, "null cannot be cast to non-null type com.paytm.android.chat.usecase.channel.RefreshChannelUseCaseImpl.ChannelAcc");
                                                objectRef = new Ref.ObjectRef();
                                                objectRef.element = r23;
                                                n1vNRFSd = new N1vNRFSd(objectRef, this, intRef, iUYRSwDm);
                                                xbU7b.L$0 = intRef;
                                                xbU7b.L$1 = objectRef;
                                                xbU7b.Z$0 = z15;
                                                xbU7b.I$0 = r15;
                                                xbU7b.I$1 = 0;
                                                xbU7b.label = 2;
                                                if (hicDZWAXYSYCVY.collect(n1vNRFSd, xbU7b) != coroutine_suspended) {
                                                    z11 = z15;
                                                    i17 = 0;
                                                    intRef2 = intRef;
                                                    objectRef2 = objectRef;
                                                    r11 = r15;
                                                    Object obj = objectRef2.element;
                                                    Qq2TyU2J qq2TyU2J2 = this.ivfTYNl;
                                                    xbU7b.L$0 = intRef2;
                                                    xbU7b.L$1 = null;
                                                    xbU7b.Z$0 = z11;
                                                    xbU7b.I$0 = r11;
                                                    xbU7b.I$1 = i17;
                                                    xbU7b.label = 3;
                                                    objPXVfQS = Qq2TyU2J.MY3jR.eszJ2B0a(qq2TyU2J2, null, xbU7b, 1, null);
                                                    if (objPXVfQS != coroutine_suspended) {
                                                        intRef = intRef2;
                                                        r19 = r11;
                                                        xbU7b.L$0 = intRef;
                                                        xbU7b.Z$0 = z11;
                                                        xbU7b.I$0 = r19;
                                                        xbU7b.I$1 = i17;
                                                        xbU7b.label = 4;
                                                        r11 = r19;
                                                        if (jAM6dcNA((Triple) objPXVfQS, xbU7b) == coroutine_suspended) {
                                                        }
                                                        mTWLV();
                                                        if (intRef.element > 0) {
                                                            z16 = true;
                                                        } else {
                                                            z16 = false;
                                                        }
                                                        itX6BnZf6 = this.zPJpxWz;
                                                        do {
                                                            value5 = itX6BnZf6.getValue();
                                                            qChIE25g3 = (QChIE25g) value5;
                                                        } while (!itX6BnZf6.compareAndSet(value5, QChIE25g.aXYSYCVY(qChIE25g3, false, z16, z16, qChIE25g3.osx7Pl0E() + 1, false, null, false, 112, null)));
                                                        Objects.toString(aXYSYCVY().getValue());
                                                        return new UjGBKKw.RFQ3AA8(intRef.element, false);
                                                    }
                                                }
                                            } catch (Exception e10) {
                                                e = e10;
                                                z11 = z15;
                                                i17 = 0;
                                                r11 = r15;
                                                if (z11) {
                                                    try {
                                                        if (rJCQt16(e)) {
                                                            xbU7b.L$0 = null;
                                                            xbU7b.L$1 = null;
                                                            xbU7b.I$0 = r11;
                                                            xbU7b.I$1 = i17;
                                                            xbU7b.label = 5;
                                                            objQ1ORKN = q1ORKN(e, xbU7b);
                                                            if (objQ1ORKN == coroutine_suspended) {
                                                                return objQ1ORKN;
                                                            }
                                                        }
                                                    } catch (Exception unused) {
                                                        i11 = i17;
                                                        r10 = r11;
                                                        i10 = 1;
                                                        r14 = r10;
                                                        itX6BnZf3 = this.zPJpxWz;
                                                        do {
                                                            value3 = itX6BnZf3.getValue();
                                                            qChIE25g2 = (QChIE25g) value3;
                                                            if (r14 == 0) {
                                                                r20 = i10;
                                                            } else {
                                                                r20 = 0;
                                                            }
                                                        } while (!itX6BnZf3.compareAndSet(value3, QChIE25g.aXYSYCVY(qChIE25g2, false, false, false, 0, r20, null, false, 110, null)));
                                                        Objects.toString(aXYSYCVY().getValue());
                                                        return new UjGBKKw.MY3jR(i11 != 0 ? i10 : 0);
                                                    }
                                                }
                                                if (intRef.element > 0) {
                                                    z12 = true;
                                                } else {
                                                    z12 = false;
                                                }
                                                if (z12) {
                                                    itX6BnZf2 = this.zPJpxWz;
                                                    do {
                                                        value2 = itX6BnZf2.getValue();
                                                        qChIE25g = (QChIE25g) value2;
                                                    } while (!itX6BnZf2.compareAndSet(value2, QChIE25g.aXYSYCVY(qChIE25g, false, z12, z12, qChIE25g.osx7Pl0E() + 1, false, null, false, 112, null)));
                                                    Objects.toString(aXYSYCVY().getValue());
                                                    return new UjGBKKw.AAnYcst(intRef.element);
                                                }
                                                itX6BnZf = this.zPJpxWz;
                                                do {
                                                    value = itX6BnZf.getValue();
                                                } while (!itX6BnZf.compareAndSet(value, QChIE25g.aXYSYCVY((QChIE25g) value, false, false, false, 0, true, null, false, 110, null)));
                                                Objects.toString(aXYSYCVY().getValue());
                                                if (i17 != 0) {
                                                    z13 = true;
                                                } else {
                                                    z13 = false;
                                                }
                                                return new UjGBKKw.MY3jR(z13);
                                            }
                                        } catch (Exception unused2) {
                                            i11 = 0;
                                            r10 = r15;
                                            i10 = 1;
                                            r14 = r10;
                                            itX6BnZf3 = this.zPJpxWz;
                                            do {
                                                value3 = itX6BnZf3.getValue();
                                                qChIE25g2 = (QChIE25g) value3;
                                                if (r14 == 0) {
                                                    r20 = i10;
                                                } else {
                                                    r20 = 0;
                                                }
                                            } while (!itX6BnZf3.compareAndSet(value3, QChIE25g.aXYSYCVY(qChIE25g2, false, false, false, 0, r20, null, false, 110, null)));
                                            Objects.toString(aXYSYCVY().getValue());
                                            return new UjGBKKw.MY3jR(i11 != 0 ? i10 : 0);
                                        }
                                    } else {
                                        try {
                                            if (strOsx7Pl0E.length() == 0) {
                                                try {
                                                    Qq2TyU2J qq2TyU2J3 = this.ivfTYNl;
                                                    Long lBoxLong = Boxing.boxLong(jLongValue);
                                                    xbU7b.Z$0 = z15;
                                                    xbU7b.I$0 = r15;
                                                    xbU7b.I$1 = 1;
                                                    xbU7b.label = 6;
                                                    objPXVfQS = qq2TyU2J3.zDWsfFRp(lBoxLong, xbU7b);
                                                    if (objPXVfQS != coroutine_suspended) {
                                                        z14 = z15;
                                                        r17 = r15;
                                                        i17 = 1;
                                                        try {
                                                            triple = (Triple) objPXVfQS;
                                                            r18 = r17;
                                                            xbU7b.L$0 = triple;
                                                            xbU7b.Z$0 = z14;
                                                            xbU7b.I$0 = r18;
                                                            xbU7b.I$1 = i17;
                                                            xbU7b.label = 8;
                                                            if (jAM6dcNA(triple, xbU7b) != coroutine_suspended) {
                                                                triple2 = triple;
                                                                r21 = r18;
                                                                r22 = r21;
                                                                i12 = i17;
                                                                try {
                                                                    mTWLV();
                                                                    if (r22 == 0) {
                                                                        i15 = 1;
                                                                    } else {
                                                                        if (triple2 != null) {
                                                                            list = (List) triple2.getFirst();
                                                                        } else {
                                                                            list = null;
                                                                        }
                                                                        list2 = list;
                                                                        if (list2 != null || list2.isEmpty()) {
                                                                            i15 = 0;
                                                                        } else {
                                                                            i15 = 1;
                                                                        }
                                                                    }
                                                                    int size2 = ((List) triple2.getFirst()).size();
                                                                    r22 = r22;
                                                                    r22 = r22;
                                                                    if (this.osx7Pl0E.eLbhX59K() && size2 > 0) {
                                                                        mY3jR = this.eLbhX59K;
                                                                        xbU7b.L$0 = triple2;
                                                                        xbU7b.Z$0 = z14;
                                                                        xbU7b.I$0 = r22;
                                                                        xbU7b.I$1 = i12;
                                                                        xbU7b.I$2 = i15;
                                                                        xbU7b.label = 9;
                                                                        r22 = r22;
                                                                        if (mY3jR.eLbhX59K(xbU7b) == coroutine_suspended) {
                                                                        }
                                                                    }
                                                                    itX6BnZf7 = this.zPJpxWz;
                                                                    do {
                                                                        value6 = itX6BnZf7.getValue();
                                                                        qChIE25g4 = (QChIE25g) value6;
                                                                        i10 = 1;
                                                                        iOsx7Pl0E = qChIE25g4.osx7Pl0E() + 1;
                                                                        if (i15 != 0) {
                                                                            z17 = true;
                                                                        } else {
                                                                            z17 = false;
                                                                        }
                                                                        if (i15 != 0) {
                                                                            z18 = true;
                                                                        } else {
                                                                            z18 = false;
                                                                        }
                                                                        try {
                                                                        } catch (Exception e11) {
                                                                            e = e11;
                                                                            r13 = r22;
                                                                            if (z14) {
                                                                                try {
                                                                                    if (rJCQt16(e)) {
                                                                                        xbU7b.L$0 = null;
                                                                                        xbU7b.I$0 = r13;
                                                                                        xbU7b.I$1 = i12;
                                                                                        xbU7b.label = 10;
                                                                                        objQ1ORKN2 = q1ORKN(e, xbU7b);
                                                                                        if (objQ1ORKN2 == coroutine_suspended) {
                                                                                            return coroutine_suspended;
                                                                                        }
                                                                                        return objQ1ORKN2;
                                                                                    }
                                                                                } catch (Exception unused3) {
                                                                                    i11 = i12;
                                                                                    r14 = r13;
                                                                                    itX6BnZf3 = this.zPJpxWz;
                                                                                    do {
                                                                                        value3 = itX6BnZf3.getValue();
                                                                                        qChIE25g2 = (QChIE25g) value3;
                                                                                        if (r14 == 0) {
                                                                                            r20 = i10;
                                                                                        } else {
                                                                                            r20 = 0;
                                                                                        }
                                                                                    } while (!itX6BnZf3.compareAndSet(value3, QChIE25g.aXYSYCVY(qChIE25g2, false, false, false, 0, r20, null, false, 110, null)));
                                                                                    Objects.toString(aXYSYCVY().getValue());
                                                                                    return new UjGBKKw.MY3jR(i11 != 0 ? i10 : 0);
                                                                                }
                                                                            }
                                                                            throw e;
                                                                        }
                                                                    } while (!itX6BnZf7.compareAndSet(value6, QChIE25g.aXYSYCVY(qChIE25g4, false, z17, z18, iOsx7Pl0E, false, null, false, 112, null)));
                                                                    Objects.toString(aXYSYCVY().getValue());
                                                                    if (triple2 != null || (list3 = (List) triple2.getFirst()) == null) {
                                                                        size = 0;
                                                                    } else {
                                                                        size = list3.size();
                                                                    }
                                                                    if (i12 != 0) {
                                                                        z19 = true;
                                                                    } else {
                                                                        z19 = false;
                                                                    }
                                                                    return new UjGBKKw.RFQ3AA8(size, z19);
                                                                } catch (Exception e12) {
                                                                    e = e12;
                                                                    r16 = r22;
                                                                    i10 = 1;
                                                                    r13 = r16;
                                                                    if (z14) {
                                                                        if (rJCQt16(e)) {
                                                                            xbU7b.L$0 = null;
                                                                            xbU7b.I$0 = r13;
                                                                            xbU7b.I$1 = i12;
                                                                            xbU7b.label = 10;
                                                                            objQ1ORKN2 = q1ORKN(e, xbU7b);
                                                                            if (objQ1ORKN2 == coroutine_suspended) {
                                                                                return coroutine_suspended;
                                                                            }
                                                                            return objQ1ORKN2;
                                                                        }
                                                                    }
                                                                    throw e;
                                                                }
                                                            }
                                                        } catch (Exception e13) {
                                                            e = e13;
                                                            r12 = r17;
                                                            i10 = 1;
                                                            i12 = i17;
                                                            r13 = r12;
                                                            if (z14) {
                                                                if (rJCQt16(e)) {
                                                                    xbU7b.L$0 = null;
                                                                    xbU7b.I$0 = r13;
                                                                    xbU7b.I$1 = i12;
                                                                    xbU7b.label = 10;
                                                                    objQ1ORKN2 = q1ORKN(e, xbU7b);
                                                                    if (objQ1ORKN2 == coroutine_suspended) {
                                                                        return coroutine_suspended;
                                                                    }
                                                                    return objQ1ORKN2;
                                                                }
                                                            }
                                                            throw e;
                                                        }
                                                    }
                                                } catch (Exception e14) {
                                                    e = e14;
                                                    z14 = z15;
                                                    r16 = r15;
                                                    i12 = 1;
                                                    i10 = 1;
                                                    r13 = r16;
                                                    if (z14) {
                                                        if (rJCQt16(e)) {
                                                            xbU7b.L$0 = null;
                                                            xbU7b.I$0 = r13;
                                                            xbU7b.I$1 = i12;
                                                            xbU7b.label = 10;
                                                            objQ1ORKN2 = q1ORKN(e, xbU7b);
                                                            if (objQ1ORKN2 == coroutine_suspended) {
                                                                return coroutine_suspended;
                                                            }
                                                            return objQ1ORKN2;
                                                        }
                                                    }
                                                    throw e;
                                                }
                                            } else {
                                                Qq2TyU2J qq2TyU2J4 = this.ivfTYNl;
                                                xbU7b.Z$0 = z15;
                                                xbU7b.I$0 = r15;
                                                try {
                                                    xbU7b.I$1 = 1;
                                                    xbU7b.label = 7;
                                                    objPXVfQS = qq2TyU2J4.oZ7qYn(strOsx7Pl0E, xbU7b);
                                                    if (objPXVfQS != coroutine_suspended) {
                                                        z14 = z15;
                                                        r18 = r15;
                                                        i17 = 1;
                                                        try {
                                                            triple = (Triple) objPXVfQS;
                                                            r18 = r18;
                                                            xbU7b.L$0 = triple;
                                                            xbU7b.Z$0 = z14;
                                                            xbU7b.I$0 = r18;
                                                            xbU7b.I$1 = i17;
                                                            xbU7b.label = 8;
                                                            if (jAM6dcNA(triple, xbU7b) != coroutine_suspended) {
                                                                triple2 = triple;
                                                                r21 = r18;
                                                                r22 = r21;
                                                                i12 = i17;
                                                                mTWLV();
                                                                if (r22 == 0) {
                                                                    i15 = 1;
                                                                } else {
                                                                    if (triple2 != null) {
                                                                        list = (List) triple2.getFirst();
                                                                    } else {
                                                                        list = null;
                                                                    }
                                                                    list2 = list;
                                                                    if (list2 != null) {
                                                                    }
                                                                    i15 = 0;
                                                                }
                                                                int size3 = ((List) triple2.getFirst()).size();
                                                                r22 = r22;
                                                                r22 = r22;
                                                                if (this.osx7Pl0E.eLbhX59K()) {
                                                                    mY3jR = this.eLbhX59K;
                                                                    xbU7b.L$0 = triple2;
                                                                    xbU7b.Z$0 = z14;
                                                                    xbU7b.I$0 = r22;
                                                                    xbU7b.I$1 = i12;
                                                                    xbU7b.I$2 = i15;
                                                                    xbU7b.label = 9;
                                                                    r22 = r22;
                                                                    if (mY3jR.eLbhX59K(xbU7b) == coroutine_suspended) {
                                                                    }
                                                                }
                                                                itX6BnZf7 = this.zPJpxWz;
                                                                do {
                                                                    value6 = itX6BnZf7.getValue();
                                                                    qChIE25g4 = (QChIE25g) value6;
                                                                    i10 = 1;
                                                                    iOsx7Pl0E = qChIE25g4.osx7Pl0E() + 1;
                                                                    if (i15 != 0) {
                                                                        z17 = true;
                                                                    } else {
                                                                        z17 = false;
                                                                    }
                                                                    if (i15 != 0) {
                                                                        z18 = true;
                                                                    } else {
                                                                        z18 = false;
                                                                    }
                                                                } while (!itX6BnZf7.compareAndSet(value6, QChIE25g.aXYSYCVY(qChIE25g4, false, z17, z18, iOsx7Pl0E, false, null, false, 112, null)));
                                                                Objects.toString(aXYSYCVY().getValue());
                                                                if (triple2 != null) {
                                                                    size = 0;
                                                                } else {
                                                                    size = 0;
                                                                }
                                                                if (i12 != 0) {
                                                                    z19 = true;
                                                                } else {
                                                                    z19 = false;
                                                                }
                                                                return new UjGBKKw.RFQ3AA8(size, z19);
                                                            }
                                                        } catch (Exception e15) {
                                                            e = e15;
                                                            i10 = 1;
                                                            r12 = r18;
                                                            i12 = i17;
                                                            r13 = r12;
                                                            if (z14) {
                                                                if (rJCQt16(e)) {
                                                                    xbU7b.L$0 = null;
                                                                    xbU7b.I$0 = r13;
                                                                    xbU7b.I$1 = i12;
                                                                    xbU7b.label = 10;
                                                                    objQ1ORKN2 = q1ORKN(e, xbU7b);
                                                                    if (objQ1ORKN2 == coroutine_suspended) {
                                                                        return coroutine_suspended;
                                                                    }
                                                                    return objQ1ORKN2;
                                                                }
                                                            }
                                                            throw e;
                                                        }
                                                    }
                                                } catch (Exception e16) {
                                                    e = e16;
                                                    i10 = 1;
                                                    z14 = z15;
                                                    r13 = r15;
                                                    i12 = i10;
                                                    if (z14) {
                                                        if (rJCQt16(e)) {
                                                            xbU7b.L$0 = null;
                                                            xbU7b.I$0 = r13;
                                                            xbU7b.I$1 = i12;
                                                            xbU7b.label = 10;
                                                            objQ1ORKN2 = q1ORKN(e, xbU7b);
                                                            if (objQ1ORKN2 == coroutine_suspended) {
                                                                return coroutine_suspended;
                                                            }
                                                            return objQ1ORKN2;
                                                        }
                                                    }
                                                    throw e;
                                                }
                                            }
                                        } catch (Exception e17) {
                                            e = e17;
                                            i10 = 1;
                                        }
                                    }
                                } else {
                                    itX6BnZf4 = itX6BnZf5;
                                }
                            }
                        }
                        return coroutine_suspended;
                    case 1:
                        z15 = xbU7b.Z$0;
                        ResultKt.throwOnFailure(objPXVfQS);
                        jLongValue = ((Number) objPXVfQS).longValue();
                        if (jLongValue != 0) {
                            r15 = 1;
                        } else {
                            r15 = 0;
                        }
                        strOsx7Pl0E = this.ivfTYNl.osx7Pl0E();
                        lQLLw0g = qLLw0g();
                        itX6BnZf4 = this.zPJpxWz;
                        while (true) {
                            value4 = itX6BnZf4.getValue();
                            itX6BnZf5 = itX6BnZf4;
                            if (itX6BnZf5.compareAndSet(value4, QChIE25g.aXYSYCVY((QChIE25g) value4, false, r15, false, 0, false, lQLLw0g, false, 89, null))) {
                                Objects.toString(aXYSYCVY().getValue());
                                if (r15 == 0) {
                                    intRef = new Ref.IntRef();
                                    int iUYRSwDm2 = this.zDWsfFRp.uYRSwDm();
                                    hicDZWAXYSYCVY = this.ivfTYNl.aXYSYCVY();
                                    ?? r24 = MY3jR.C1016MY3jR.eszJ2B0a;
                                    Intrinsics.checkNotNull(r24, "null cannot be cast to non-null type com.paytm.android.chat.usecase.channel.RefreshChannelUseCaseImpl.ChannelAcc");
                                    objectRef = new Ref.ObjectRef();
                                    objectRef.element = r24;
                                    n1vNRFSd = new N1vNRFSd(objectRef, this, intRef, iUYRSwDm2);
                                    xbU7b.L$0 = intRef;
                                    xbU7b.L$1 = objectRef;
                                    xbU7b.Z$0 = z15;
                                    xbU7b.I$0 = r15;
                                    xbU7b.I$1 = 0;
                                    xbU7b.label = 2;
                                    if (hicDZWAXYSYCVY.collect(n1vNRFSd, xbU7b) != coroutine_suspended) {
                                        z11 = z15;
                                        i17 = 0;
                                        intRef2 = intRef;
                                        objectRef2 = objectRef;
                                        r11 = r15;
                                        Object obj2 = objectRef2.element;
                                        Qq2TyU2J qq2TyU2J5 = this.ivfTYNl;
                                        xbU7b.L$0 = intRef2;
                                        xbU7b.L$1 = null;
                                        xbU7b.Z$0 = z11;
                                        xbU7b.I$0 = r11;
                                        xbU7b.I$1 = i17;
                                        xbU7b.label = 3;
                                        objPXVfQS = Qq2TyU2J.MY3jR.eszJ2B0a(qq2TyU2J5, null, xbU7b, 1, null);
                                        if (objPXVfQS != coroutine_suspended) {
                                            intRef = intRef2;
                                            r19 = r11;
                                            xbU7b.L$0 = intRef;
                                            xbU7b.Z$0 = z11;
                                            xbU7b.I$0 = r19;
                                            xbU7b.I$1 = i17;
                                            xbU7b.label = 4;
                                            r11 = r19;
                                            if (jAM6dcNA((Triple) objPXVfQS, xbU7b) == coroutine_suspended) {
                                            }
                                            mTWLV();
                                            if (intRef.element > 0) {
                                                z16 = true;
                                            } else {
                                                z16 = false;
                                            }
                                            itX6BnZf6 = this.zPJpxWz;
                                            do {
                                                value5 = itX6BnZf6.getValue();
                                                qChIE25g3 = (QChIE25g) value5;
                                            } while (!itX6BnZf6.compareAndSet(value5, QChIE25g.aXYSYCVY(qChIE25g3, false, z16, z16, qChIE25g3.osx7Pl0E() + 1, false, null, false, 112, null)));
                                            Objects.toString(aXYSYCVY().getValue());
                                            return new UjGBKKw.RFQ3AA8(intRef.element, false);
                                        }
                                    }
                                } else if (strOsx7Pl0E.length() == 0) {
                                    Qq2TyU2J qq2TyU2J6 = this.ivfTYNl;
                                    Long lBoxLong2 = Boxing.boxLong(jLongValue);
                                    xbU7b.Z$0 = z15;
                                    xbU7b.I$0 = r15;
                                    xbU7b.I$1 = 1;
                                    xbU7b.label = 6;
                                    objPXVfQS = qq2TyU2J6.zDWsfFRp(lBoxLong2, xbU7b);
                                    if (objPXVfQS != coroutine_suspended) {
                                        z14 = z15;
                                        r17 = r15;
                                        i17 = 1;
                                        triple = (Triple) objPXVfQS;
                                        r18 = r17;
                                        xbU7b.L$0 = triple;
                                        xbU7b.Z$0 = z14;
                                        xbU7b.I$0 = r18;
                                        xbU7b.I$1 = i17;
                                        xbU7b.label = 8;
                                        if (jAM6dcNA(triple, xbU7b) != coroutine_suspended) {
                                            triple2 = triple;
                                            r21 = r18;
                                            r22 = r21;
                                            i12 = i17;
                                            mTWLV();
                                            if (r22 == 0) {
                                                if (triple2 != null) {
                                                    list = (List) triple2.getFirst();
                                                } else {
                                                    list = null;
                                                }
                                                list2 = list;
                                                if (list2 != null) {
                                                }
                                                i15 = 0;
                                                break;
                                            } else {
                                                i15 = 1;
                                            }
                                            int size4 = ((List) triple2.getFirst()).size();
                                            r22 = r22;
                                            r22 = r22;
                                            if (this.osx7Pl0E.eLbhX59K()) {
                                                mY3jR = this.eLbhX59K;
                                                xbU7b.L$0 = triple2;
                                                xbU7b.Z$0 = z14;
                                                xbU7b.I$0 = r22;
                                                xbU7b.I$1 = i12;
                                                xbU7b.I$2 = i15;
                                                xbU7b.label = 9;
                                                r22 = r22;
                                                if (mY3jR.eLbhX59K(xbU7b) == coroutine_suspended) {
                                                }
                                            }
                                            itX6BnZf7 = this.zPJpxWz;
                                            do {
                                                value6 = itX6BnZf7.getValue();
                                                qChIE25g4 = (QChIE25g) value6;
                                                i10 = 1;
                                                iOsx7Pl0E = qChIE25g4.osx7Pl0E() + 1;
                                                if (i15 != 0) {
                                                    z17 = true;
                                                } else {
                                                    z17 = false;
                                                }
                                                if (i15 != 0) {
                                                    z18 = true;
                                                } else {
                                                    z18 = false;
                                                }
                                            } while (!itX6BnZf7.compareAndSet(value6, QChIE25g.aXYSYCVY(qChIE25g4, false, z17, z18, iOsx7Pl0E, false, null, false, 112, null)));
                                            Objects.toString(aXYSYCVY().getValue());
                                            if (triple2 != null) {
                                                size = 0;
                                            } else {
                                                size = 0;
                                            }
                                            if (i12 != 0) {
                                                z19 = true;
                                            } else {
                                                z19 = false;
                                            }
                                            return new UjGBKKw.RFQ3AA8(size, z19);
                                        }
                                    }
                                } else {
                                    Qq2TyU2J qq2TyU2J7 = this.ivfTYNl;
                                    xbU7b.Z$0 = z15;
                                    xbU7b.I$0 = r15;
                                    xbU7b.I$1 = 1;
                                    xbU7b.label = 7;
                                    objPXVfQS = qq2TyU2J7.oZ7qYn(strOsx7Pl0E, xbU7b);
                                    if (objPXVfQS != coroutine_suspended) {
                                        z14 = z15;
                                        r18 = r15;
                                        i17 = 1;
                                        triple = (Triple) objPXVfQS;
                                        r18 = r18;
                                        xbU7b.L$0 = triple;
                                        xbU7b.Z$0 = z14;
                                        xbU7b.I$0 = r18;
                                        xbU7b.I$1 = i17;
                                        xbU7b.label = 8;
                                        if (jAM6dcNA(triple, xbU7b) != coroutine_suspended) {
                                            triple2 = triple;
                                            r21 = r18;
                                            r22 = r21;
                                            i12 = i17;
                                            mTWLV();
                                            if (r22 == 0) {
                                                if (triple2 != null) {
                                                    list = (List) triple2.getFirst();
                                                } else {
                                                    list = null;
                                                }
                                                list2 = list;
                                                if (list2 != null) {
                                                }
                                                i15 = 0;
                                                break;
                                            } else {
                                                i15 = 1;
                                            }
                                            int size5 = ((List) triple2.getFirst()).size();
                                            r22 = r22;
                                            r22 = r22;
                                            if (this.osx7Pl0E.eLbhX59K()) {
                                                mY3jR = this.eLbhX59K;
                                                xbU7b.L$0 = triple2;
                                                xbU7b.Z$0 = z14;
                                                xbU7b.I$0 = r22;
                                                xbU7b.I$1 = i12;
                                                xbU7b.I$2 = i15;
                                                xbU7b.label = 9;
                                                r22 = r22;
                                                if (mY3jR.eLbhX59K(xbU7b) == coroutine_suspended) {
                                                }
                                            }
                                            itX6BnZf7 = this.zPJpxWz;
                                            do {
                                                value6 = itX6BnZf7.getValue();
                                                qChIE25g4 = (QChIE25g) value6;
                                                i10 = 1;
                                                iOsx7Pl0E = qChIE25g4.osx7Pl0E() + 1;
                                                if (i15 != 0) {
                                                    z17 = true;
                                                } else {
                                                    z17 = false;
                                                }
                                                if (i15 != 0) {
                                                    z18 = true;
                                                } else {
                                                    z18 = false;
                                                }
                                            } while (!itX6BnZf7.compareAndSet(value6, QChIE25g.aXYSYCVY(qChIE25g4, false, z17, z18, iOsx7Pl0E, false, null, false, 112, null)));
                                            Objects.toString(aXYSYCVY().getValue());
                                            if (triple2 != null) {
                                                size = 0;
                                            } else {
                                                size = 0;
                                            }
                                            if (i12 != 0) {
                                                z19 = true;
                                            } else {
                                                z19 = false;
                                            }
                                            return new UjGBKKw.RFQ3AA8(size, z19);
                                        }
                                    }
                                }
                                return coroutine_suspended;
                            }
                            itX6BnZf4 = itX6BnZf5;
                        }
                        break;
                    case 2:
                        i17 = xbU7b.I$1;
                        r11 = xbU7b.I$0;
                        z11 = xbU7b.Z$0;
                        objectRef2 = (Ref.ObjectRef) xbU7b.L$1;
                        intRef2 = (Ref.IntRef) xbU7b.L$0;
                        try {
                            ResultKt.throwOnFailure(objPXVfQS);
                            r11 = r11;
                            Object obj3 = objectRef2.element;
                            Qq2TyU2J qq2TyU2J8 = this.ivfTYNl;
                            xbU7b.L$0 = intRef2;
                            xbU7b.L$1 = null;
                            xbU7b.Z$0 = z11;
                            xbU7b.I$0 = r11;
                            xbU7b.I$1 = i17;
                            xbU7b.label = 3;
                            objPXVfQS = Qq2TyU2J.MY3jR.eszJ2B0a(qq2TyU2J8, null, xbU7b, 1, null);
                            if (objPXVfQS != coroutine_suspended) {
                                intRef = intRef2;
                                r19 = r11;
                                xbU7b.L$0 = intRef;
                                xbU7b.Z$0 = z11;
                                xbU7b.I$0 = r19;
                                xbU7b.I$1 = i17;
                                xbU7b.label = 4;
                                r11 = r19;
                                if (jAM6dcNA((Triple) objPXVfQS, xbU7b) == coroutine_suspended) {
                                }
                                mTWLV();
                                if (intRef.element > 0) {
                                    z16 = true;
                                } else {
                                    z16 = false;
                                }
                                itX6BnZf6 = this.zPJpxWz;
                                do {
                                    value5 = itX6BnZf6.getValue();
                                    qChIE25g3 = (QChIE25g) value5;
                                } while (!itX6BnZf6.compareAndSet(value5, QChIE25g.aXYSYCVY(qChIE25g3, false, z16, z16, qChIE25g3.osx7Pl0E() + 1, false, null, false, 112, null)));
                                Objects.toString(aXYSYCVY().getValue());
                                return new UjGBKKw.RFQ3AA8(intRef.element, false);
                            }
                        } catch (Exception e18) {
                            e = e18;
                            intRef = intRef2;
                            if (z11) {
                                if (rJCQt16(e)) {
                                    xbU7b.L$0 = null;
                                    xbU7b.L$1 = null;
                                    xbU7b.I$0 = r11;
                                    xbU7b.I$1 = i17;
                                    xbU7b.label = 5;
                                    objQ1ORKN = q1ORKN(e, xbU7b);
                                    if (objQ1ORKN == coroutine_suspended) {
                                        return objQ1ORKN;
                                    }
                                }
                            }
                            if (intRef.element > 0) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (z12) {
                                itX6BnZf2 = this.zPJpxWz;
                                do {
                                    value2 = itX6BnZf2.getValue();
                                    qChIE25g = (QChIE25g) value2;
                                } while (!itX6BnZf2.compareAndSet(value2, QChIE25g.aXYSYCVY(qChIE25g, false, z12, z12, qChIE25g.osx7Pl0E() + 1, false, null, false, 112, null)));
                                Objects.toString(aXYSYCVY().getValue());
                                return new UjGBKKw.AAnYcst(intRef.element);
                            }
                            itX6BnZf = this.zPJpxWz;
                            do {
                                value = itX6BnZf.getValue();
                            } while (!itX6BnZf.compareAndSet(value, QChIE25g.aXYSYCVY((QChIE25g) value, false, false, false, 0, true, null, false, 110, null)));
                            Objects.toString(aXYSYCVY().getValue());
                            if (i17 != 0) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            return new UjGBKKw.MY3jR(z13);
                        }
                        return coroutine_suspended;
                    case 3:
                        i17 = xbU7b.I$1;
                        int i18 = xbU7b.I$0;
                        z11 = xbU7b.Z$0;
                        intRef = (Ref.IntRef) xbU7b.L$0;
                        ResultKt.throwOnFailure(objPXVfQS);
                        r19 = i18;
                        xbU7b.L$0 = intRef;
                        xbU7b.Z$0 = z11;
                        xbU7b.I$0 = r19;
                        xbU7b.I$1 = i17;
                        xbU7b.label = 4;
                        r11 = r19;
                        if (jAM6dcNA((Triple) objPXVfQS, xbU7b) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mTWLV();
                        if (intRef.element > 0) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        itX6BnZf6 = this.zPJpxWz;
                        do {
                            value5 = itX6BnZf6.getValue();
                            qChIE25g3 = (QChIE25g) value5;
                        } while (!itX6BnZf6.compareAndSet(value5, QChIE25g.aXYSYCVY(qChIE25g3, false, z16, z16, qChIE25g3.osx7Pl0E() + 1, false, null, false, 112, null)));
                        Objects.toString(aXYSYCVY().getValue());
                        return new UjGBKKw.RFQ3AA8(intRef.element, false);
                    case 4:
                        i17 = xbU7b.I$1;
                        int i19 = xbU7b.I$0;
                        z11 = xbU7b.Z$0;
                        intRef = (Ref.IntRef) xbU7b.L$0;
                        ResultKt.throwOnFailure(objPXVfQS);
                        r11 = i19;
                        mTWLV();
                        if (intRef.element > 0) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        itX6BnZf6 = this.zPJpxWz;
                        do {
                            value5 = itX6BnZf6.getValue();
                            qChIE25g3 = (QChIE25g) value5;
                        } while (!itX6BnZf6.compareAndSet(value5, QChIE25g.aXYSYCVY(qChIE25g3, false, z16, z16, qChIE25g3.osx7Pl0E() + 1, false, null, false, 112, null)));
                        Objects.toString(aXYSYCVY().getValue());
                        return new UjGBKKw.RFQ3AA8(intRef.element, false);
                    case 5:
                        i13 = xbU7b.I$1;
                        i14 = xbU7b.I$0;
                        try {
                            ResultKt.throwOnFailure(objPXVfQS);
                            return objPXVfQS;
                        } catch (Exception unused4) {
                            r14 = i14;
                            i11 = i13;
                            i10 = 1;
                            itX6BnZf3 = this.zPJpxWz;
                            do {
                                value3 = itX6BnZf3.getValue();
                                qChIE25g2 = (QChIE25g) value3;
                                if (r14 == 0) {
                                    r20 = i10;
                                } else {
                                    r20 = 0;
                                }
                            } while (!itX6BnZf3.compareAndSet(value3, QChIE25g.aXYSYCVY(qChIE25g2, false, false, false, 0, r20, null, false, 110, null)));
                            Objects.toString(aXYSYCVY().getValue());
                            return new UjGBKKw.MY3jR(i11 != 0 ? i10 : 0);
                        }
                    case 6:
                        i17 = xbU7b.I$1;
                        int i20 = xbU7b.I$0;
                        z14 = xbU7b.Z$0;
                        ResultKt.throwOnFailure(objPXVfQS);
                        r17 = i20;
                        triple = (Triple) objPXVfQS;
                        r18 = r17;
                        xbU7b.L$0 = triple;
                        xbU7b.Z$0 = z14;
                        xbU7b.I$0 = r18;
                        xbU7b.I$1 = i17;
                        xbU7b.label = 8;
                        if (jAM6dcNA(triple, xbU7b) != coroutine_suspended) {
                            triple2 = triple;
                            r21 = r18;
                            r22 = r21;
                            i12 = i17;
                            mTWLV();
                            if (r22 == 0) {
                                if (triple2 != null) {
                                    list = (List) triple2.getFirst();
                                } else {
                                    list = null;
                                }
                                list2 = list;
                                if (list2 != null) {
                                }
                                i15 = 0;
                                break;
                            } else {
                                i15 = 1;
                            }
                            int size6 = ((List) triple2.getFirst()).size();
                            r22 = r22;
                            r22 = r22;
                            if (this.osx7Pl0E.eLbhX59K()) {
                                mY3jR = this.eLbhX59K;
                                xbU7b.L$0 = triple2;
                                xbU7b.Z$0 = z14;
                                xbU7b.I$0 = r22;
                                xbU7b.I$1 = i12;
                                xbU7b.I$2 = i15;
                                xbU7b.label = 9;
                                r22 = r22;
                                if (mY3jR.eLbhX59K(xbU7b) == coroutine_suspended) {
                                }
                            }
                            itX6BnZf7 = this.zPJpxWz;
                            do {
                                value6 = itX6BnZf7.getValue();
                                qChIE25g4 = (QChIE25g) value6;
                                i10 = 1;
                                iOsx7Pl0E = qChIE25g4.osx7Pl0E() + 1;
                                if (i15 != 0) {
                                    z17 = true;
                                } else {
                                    z17 = false;
                                }
                                if (i15 != 0) {
                                    z18 = true;
                                } else {
                                    z18 = false;
                                }
                            } while (!itX6BnZf7.compareAndSet(value6, QChIE25g.aXYSYCVY(qChIE25g4, false, z17, z18, iOsx7Pl0E, false, null, false, 112, null)));
                            Objects.toString(aXYSYCVY().getValue());
                            if (triple2 != null) {
                                size = 0;
                            } else {
                                size = 0;
                            }
                            if (i12 != 0) {
                                z19 = true;
                            } else {
                                z19 = false;
                            }
                            return new UjGBKKw.RFQ3AA8(size, z19);
                        }
                        return coroutine_suspended;
                    case 7:
                        i17 = xbU7b.I$1;
                        int i21 = xbU7b.I$0;
                        z14 = xbU7b.Z$0;
                        ResultKt.throwOnFailure(objPXVfQS);
                        r18 = i21;
                        triple = (Triple) objPXVfQS;
                        r18 = r18;
                        xbU7b.L$0 = triple;
                        xbU7b.Z$0 = z14;
                        xbU7b.I$0 = r18;
                        xbU7b.I$1 = i17;
                        xbU7b.label = 8;
                        if (jAM6dcNA(triple, xbU7b) != coroutine_suspended) {
                            triple2 = triple;
                            r21 = r18;
                            r22 = r21;
                            i12 = i17;
                            mTWLV();
                            if (r22 == 0) {
                                if (triple2 != null) {
                                    list = (List) triple2.getFirst();
                                } else {
                                    list = null;
                                }
                                list2 = list;
                                if (list2 != null) {
                                }
                                i15 = 0;
                                break;
                            } else {
                                i15 = 1;
                            }
                            int size7 = ((List) triple2.getFirst()).size();
                            r22 = r22;
                            r22 = r22;
                            if (this.osx7Pl0E.eLbhX59K()) {
                                mY3jR = this.eLbhX59K;
                                xbU7b.L$0 = triple2;
                                xbU7b.Z$0 = z14;
                                xbU7b.I$0 = r22;
                                xbU7b.I$1 = i12;
                                xbU7b.I$2 = i15;
                                xbU7b.label = 9;
                                r22 = r22;
                                if (mY3jR.eLbhX59K(xbU7b) == coroutine_suspended) {
                                }
                            }
                            itX6BnZf7 = this.zPJpxWz;
                            do {
                                value6 = itX6BnZf7.getValue();
                                qChIE25g4 = (QChIE25g) value6;
                                i10 = 1;
                                iOsx7Pl0E = qChIE25g4.osx7Pl0E() + 1;
                                if (i15 != 0) {
                                    z17 = true;
                                } else {
                                    z17 = false;
                                }
                                if (i15 != 0) {
                                    z18 = true;
                                } else {
                                    z18 = false;
                                }
                            } while (!itX6BnZf7.compareAndSet(value6, QChIE25g.aXYSYCVY(qChIE25g4, false, z17, z18, iOsx7Pl0E, false, null, false, 112, null)));
                            Objects.toString(aXYSYCVY().getValue());
                            if (triple2 != null) {
                                size = 0;
                            } else {
                                size = 0;
                            }
                            if (i12 != 0) {
                                z19 = true;
                            } else {
                                z19 = false;
                            }
                            return new UjGBKKw.RFQ3AA8(size, z19);
                        }
                        return coroutine_suspended;
                    case 8:
                        i17 = xbU7b.I$1;
                        int i22 = xbU7b.I$0;
                        z14 = xbU7b.Z$0;
                        Triple triple3 = (Triple) xbU7b.L$0;
                        ResultKt.throwOnFailure(objPXVfQS);
                        triple2 = triple3;
                        r21 = i22;
                        r22 = r21;
                        i12 = i17;
                        mTWLV();
                        if (r22 == 0) {
                            if (triple2 != null) {
                                list = (List) triple2.getFirst();
                            } else {
                                list = null;
                            }
                            list2 = list;
                            if (list2 != null) {
                            }
                            i15 = 0;
                            break;
                        } else {
                            i15 = 1;
                        }
                        int size8 = ((List) triple2.getFirst()).size();
                        r22 = r22;
                        r22 = r22;
                        if (this.osx7Pl0E.eLbhX59K()) {
                            mY3jR = this.eLbhX59K;
                            xbU7b.L$0 = triple2;
                            xbU7b.Z$0 = z14;
                            xbU7b.I$0 = r22;
                            xbU7b.I$1 = i12;
                            xbU7b.I$2 = i15;
                            xbU7b.label = 9;
                            r22 = r22;
                            if (mY3jR.eLbhX59K(xbU7b) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        itX6BnZf7 = this.zPJpxWz;
                        do {
                            value6 = itX6BnZf7.getValue();
                            qChIE25g4 = (QChIE25g) value6;
                            i10 = 1;
                            iOsx7Pl0E = qChIE25g4.osx7Pl0E() + 1;
                            if (i15 != 0) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            if (i15 != 0) {
                                z18 = true;
                            } else {
                                z18 = false;
                            }
                        } while (!itX6BnZf7.compareAndSet(value6, QChIE25g.aXYSYCVY(qChIE25g4, false, z17, z18, iOsx7Pl0E, false, null, false, 112, null)));
                        Objects.toString(aXYSYCVY().getValue());
                        if (triple2 != null) {
                            size = 0;
                        } else {
                            size = 0;
                        }
                        if (i12 != 0) {
                            z19 = true;
                        } else {
                            z19 = false;
                        }
                        return new UjGBKKw.RFQ3AA8(size, z19);
                    case 9:
                        i15 = xbU7b.I$2;
                        i12 = xbU7b.I$1;
                        int i23 = xbU7b.I$0;
                        z14 = xbU7b.Z$0;
                        triple2 = (Triple) xbU7b.L$0;
                        try {
                            ResultKt.throwOnFailure(objPXVfQS);
                            r22 = i23;
                            itX6BnZf7 = this.zPJpxWz;
                            do {
                                value6 = itX6BnZf7.getValue();
                                qChIE25g4 = (QChIE25g) value6;
                                i10 = 1;
                                iOsx7Pl0E = qChIE25g4.osx7Pl0E() + 1;
                                if (i15 != 0) {
                                    z17 = true;
                                } else {
                                    z17 = false;
                                }
                                if (i15 != 0) {
                                    z18 = true;
                                } else {
                                    z18 = false;
                                }
                            } while (!itX6BnZf7.compareAndSet(value6, QChIE25g.aXYSYCVY(qChIE25g4, false, z17, z18, iOsx7Pl0E, false, null, false, 112, null)));
                            Objects.toString(aXYSYCVY().getValue());
                            if (triple2 != null) {
                                size = 0;
                            } else {
                                size = 0;
                            }
                            if (i12 != 0) {
                                z19 = true;
                            } else {
                                z19 = false;
                            }
                            return new UjGBKKw.RFQ3AA8(size, z19);
                        } catch (Exception e19) {
                            e = e19;
                            i10 = 1;
                            r13 = i23;
                            if (z14) {
                                if (rJCQt16(e)) {
                                    xbU7b.L$0 = null;
                                    xbU7b.I$0 = r13;
                                    xbU7b.I$1 = i12;
                                    xbU7b.label = 10;
                                    objQ1ORKN2 = q1ORKN(e, xbU7b);
                                    if (objQ1ORKN2 == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return objQ1ORKN2;
                                }
                            }
                            throw e;
                        }
                    case 10:
                        i13 = xbU7b.I$1;
                        i14 = xbU7b.I$0;
                        ResultKt.throwOnFailure(objPXVfQS);
                        return objPXVfQS;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Exception e20) {
                e = e20;
                i10 = 1;
            }
        } catch (Exception e21) {
            e = e21;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00af  */
    /* JADX WARN: Code duplicated, block: B:37:0x00da  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r8v0, types: [T, com.paytm.android.chat.usecase.channel.O0DWnU$MY3jR$MY3jR, java.lang.Object] */
    public final Object yxejkub(Continuation continuation) {
        GU39Hcg gU39Hcg;
        Ref.IntRef intRef;
        Ref.ObjectRef objectRef;
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf;
        Object value;
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf2;
        Object value2;
        QChIE25g qChIE25g;
        Object value3;
        QChIE25g qChIE25g2;
        if (continuation instanceof GU39Hcg) {
            gU39Hcg = (GU39Hcg) continuation;
            int i10 = gU39Hcg.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gU39Hcg.label = i10 - Integer.MIN_VALUE;
            } else {
                gU39Hcg = new GU39Hcg(continuation);
            }
        } else {
            gU39Hcg = new GU39Hcg(continuation);
        }
        Object obj = gU39Hcg.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = gU39Hcg.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.IntRef intRef2 = new Ref.IntRef();
            int iUYRSwDm = this.zDWsfFRp.uYRSwDm();
            try {
                kotlinx.coroutines.flow.HicDZW hicDZWAXYSYCVY = this.ivfTYNl.aXYSYCVY();
                ?? r10 = MY3jR.C1016MY3jR.eszJ2B0a;
                Intrinsics.checkNotNull(r10, "null cannot be cast to non-null type com.paytm.android.chat.usecase.channel.RefreshChannelUseCaseImpl.ChannelAcc");
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                objectRef2.element = r10;
                W7Cnq5 w7Cnq5 = new W7Cnq5(objectRef2, this, intRef2, iUYRSwDm);
                gU39Hcg.L$0 = intRef2;
                gU39Hcg.L$1 = objectRef2;
                gU39Hcg.label = 1;
                if (hicDZWAXYSYCVY.collect(w7Cnq5, gU39Hcg) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                intRef = intRef2;
                objectRef = objectRef2;
            } catch (Exception unused) {
                intRef = intRef2;
                if (intRef.element > 0) {
                    itX6BnZf = this.zPJpxWz;
                    do {
                        value = itX6BnZf.getValue();
                    } while (!itX6BnZf.compareAndSet(value, QChIE25g.aXYSYCVY((QChIE25g) value, false, false, false, 0, true, null, false, 110, null)));
                    return new UjGBKKw.MY3jR(false);
                }
                itX6BnZf2 = this.zPJpxWz;
                do {
                    value2 = itX6BnZf2.getValue();
                    qChIE25g = (QChIE25g) value2;
                } while (!itX6BnZf2.compareAndSet(value2, QChIE25g.aXYSYCVY(qChIE25g, false, true, true, qChIE25g.osx7Pl0E() + 1, false, null, false, 112, null)));
                return new UjGBKKw.AAnYcst(intRef.element);
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) gU39Hcg.L$1;
            intRef = (Ref.IntRef) gU39Hcg.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Exception unused2) {
                if (intRef.element > 0) {
                    itX6BnZf = this.zPJpxWz;
                    do {
                        value = itX6BnZf.getValue();
                    } while (!itX6BnZf.compareAndSet(value, QChIE25g.aXYSYCVY((QChIE25g) value, false, false, false, 0, true, null, false, 110, null)));
                    return new UjGBKKw.MY3jR(false);
                }
                itX6BnZf2 = this.zPJpxWz;
                do {
                    value2 = itX6BnZf2.getValue();
                    qChIE25g = (QChIE25g) value2;
                } while (!itX6BnZf2.compareAndSet(value2, QChIE25g.aXYSYCVY(qChIE25g, false, true, true, qChIE25g.osx7Pl0E() + 1, false, null, false, 112, null)));
                return new UjGBKKw.AAnYcst(intRef.element);
            }
        }
        T t10 = objectRef.element;
        mTWLV();
        boolean z10 = intRef.element > 0;
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf3 = this.zPJpxWz;
        do {
            value3 = itX6BnZf3.getValue();
            qChIE25g2 = (QChIE25g) value3;
        } while (!itX6BnZf3.compareAndSet(value3, QChIE25g.aXYSYCVY(qChIE25g2, false, z10, z10, qChIE25g2.osx7Pl0E() + 1, false, null, false, 112, null)));
        return new UjGBKKw.RFQ3AA8(intRef.element, false);
    }

    public final void zPJpxWz(Long l10) {
        String string;
        R2.N1vNRFSd n1vNRFSd = this.dUI84;
        R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.DAAK_CHANNEL_CACHE_PURGED;
        if (l10 == null || (string = l10.toString()) == null) {
            string = "0";
        }
        n1vNRFSd.rjljd6i("chat-home-screen", w7Cnq5, "PURGE_REQUIRED", string);
    }
}
