package com.paytm.android.chat.managers.syncing;

import G2.VI3TfJlk;
import com.paytm.android.chat.contact.GU39Hcg;
import com.paytm.android.chat.data.db.room.entry.DBUserEntry;
import com.paytm.android.chat.managers.connectivity.HicDZW;
import com.paytm.android.chat.managers.connectivity.SFMiYa;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.IMpOqqn;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.JQAVH;
import kotlinx.coroutines.flow.Lx1jI;
import kotlinx.coroutines.flow.RNKsLmd;
import p672w2.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public static final C0996MY3jR nyeBEo = new C0996MY3jR(null);
    public static final int wtGiK9b = 8;
    public final HicDZW aXYSYCVY;
    public final String bsO5Vo;
    public final String c1pvtY;
    public final com.paytm.android.chat.usecase.messaging.LNd998w dUI84;
    public final String eImdmIyv;
    public final com.paytm.android.chat.managers.syncing.LNd998w eLbhX59K;
    public IDClkQ0 eTQUrp;
    public final com.paytm.android.chat.data.repository.RFQ3AA8 eszJ2B0a;
    public final com.paytm.android.chat.work.MY3jR.AAnYcst ivfTYNl;
    public final AliKj1I jAM6dcNA;
    public IDClkQ0 mK94T;
    public IDClkQ0 mTWLV;
    public final kotlinx.coroutines.flow.HicDZW n84TFkA9;
    public final com.paytm.android.chat.managers.file.MY3jR oZ7qYn;
    public final com.paytm.android.chat.data.MY3jR osx7Pl0E;
    public final kotlinx.coroutines.flow.HicDZW oyaOvpOs;
    public final IMpOqqn q1ORKN;
    public final UjGBKKw qLLw0g;
    public IDClkQ0 rJCQt16;
    public final S2.MY3jR rjljd6i;
    public final AliKj1I rtsRj;
    public final String sMxPLer;
    public final QLaNltKD uTIfLNK0;
    public IDClkQ0 uYRSwDm;
    public IDClkQ0 yxejkub;
    public final GU39Hcg zDWsfFRp;
    public final com.paytm.android.chat.usecase.messaging.MY3jR zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.paytm.android.chat.managers.syncing.MY3jR$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0991AAnYcst implements JQAVH {
            public final /* synthetic */ MY3jR njNibPNp;

            public C0991AAnYcst(MY3jR mY3jR) {
                this.njNibPNp = mY3jR;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(SFMiYa sFMiYa, Continuation continuation) {
                if (sFMiYa instanceof SFMiYa.AAnYcst) {
                    this.njNibPNp.uYRSwDm();
                    this.njNibPNp.eLbhX59K.mTWLV();
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.paytm.android.chat.managers.syncing.MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0992MY3jR extends SuspendLambda implements Function3 {
            int label;

            public C0992MY3jR(Continuation<? super C0992MY3jR> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(JQAVH jqavh, Throwable th2, Continuation<? super Unit> continuation) {
                return new C0992MY3jR(continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWDUI84 = Lx1jI.dUI84(MY3jR.this.aXYSYCVY.ivfTYNl(), new C0992MY3jR(null));
                C0991AAnYcst c0991AAnYcst = new C0991AAnYcst(MY3jR.this);
                this.label = 1;
                if (hicDZWDUI84.collect(c0991AAnYcst, this) == coroutine_suspended) {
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
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements JQAVH {
            public final /* synthetic */ MY3jR njNibPNp;

            /* JADX INFO: renamed from: com.paytm.android.chat.managers.syncing.MY3jR$LNd998w$AAnYcst$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0993MY3jR extends com.paytm.android.chat.managers.syncing.RFQ3AA8 {
                public final String aXYSYCVY;
                public final /* synthetic */ MY3jR eLbhX59K;
                public final String eszJ2B0a;
                public final /* synthetic */ U080F zDWsfFRp;

                /* JADX INFO: renamed from: com.paytm.android.chat.managers.syncing.MY3jR$LNd998w$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C0994MY3jR extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public C0994MY3jR(Continuation<? super C0994MY3jR> continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C0993MY3jR.this.aXYSYCVY(this);
                    }
                }

                public C0993MY3jR(MY3jR mY3jR, U080F u080f) {
                    this.eLbhX59K = mY3jR;
                    this.zDWsfFRp = u080f;
                    this.eszJ2B0a = mY3jR.bsO5Vo;
                    this.aXYSYCVY = u080f.nZaGFW();
                }

                /* JADX WARN: Code duplicated, block: B:55:0x00e4  */
                /* JADX WARN: Code duplicated, block: B:66:0x011a  */
                /* JADX WARN: Code duplicated, block: B:68:0x0127  */
                /* JADX WARN: Code duplicated, block: B:69:0x012c  */
                /* JADX WARN: Code duplicated, block: B:71:0x012f  */
                /* JADX WARN: Code duplicated, block: B:74:0x014d A[PHI: r0 r11
  0x014d: PHI (r0v26 java.lang.Object) = (r0v21 java.lang.Object), (r0v1 java.lang.Object) binds: [B:72:0x014a, B:18:0x0042] A[DONT_GENERATE, DONT_INLINE]
  0x014d: PHI (r11v6 com.paytm.android.chat.managers.syncing.MY3jR$LNd998w$AAnYcst$MY3jR$MY3jR) = 
  (r11v4 com.paytm.android.chat.managers.syncing.MY3jR$LNd998w$AAnYcst$MY3jR$MY3jR)
  (r11v9 com.paytm.android.chat.managers.syncing.MY3jR$LNd998w$AAnYcst$MY3jR$MY3jR)
 binds: [B:72:0x014a, B:18:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Code duplicated, block: B:76:0x015b  */
                /* JADX WARN: Code duplicated, block: B:8:0x0018  */
                /* JADX WARN: Code restructure failed: missing block: B:77:0x0174, code lost:
                
                    if (r3.emit(r5, r11) == r2) goto L78;
                 */
                @Override // com.paytm.android.chat.managers.syncing.RFQ3AA8
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public java.lang.Object aXYSYCVY(kotlin.coroutines.Continuation r18) {
                    /*
                        Method dump skipped, instruction units count: 381
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.managers.syncing.MY3jR.LNd998w.AAnYcst.C0993MY3jR.aXYSYCVY(kotlin.coroutines.Continuation):java.lang.Object");
                }

                @Override // com.paytm.android.chat.managers.syncing.RFQ3AA8
                public boolean eszJ2B0a() {
                    return this.eLbhX59K.mTWLV();
                }

                @Override // com.paytm.android.chat.managers.syncing.RFQ3AA8
                public String ivfTYNl() {
                    return this.aXYSYCVY;
                }

                @Override // com.paytm.android.chat.managers.syncing.RFQ3AA8
                public String zDWsfFRp() {
                    return this.eszJ2B0a;
                }
            }

            public AAnYcst(MY3jR mY3jR) {
                this.njNibPNp = mY3jR;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List list, Continuation continuation) {
                String unused = this.njNibPNp.bsO5Vo;
                list.size();
                MY3jR mY3jR = this.njNibPNp;
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    com.paytm.android.chat.managers.syncing.LNd998w.uTIfLNK0(mY3jR.eLbhX59K, new C0993MY3jR(mY3jR, (U080F) it2.next()), null, true, 2, null);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.paytm.android.chat.managers.syncing.MY3jR$LNd998w$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0995MY3jR extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            int label;

            public C0995MY3jR(Continuation<? super C0995MY3jR> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ((Throwable) this.L$0).printStackTrace();
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(JQAVH jqavh, Throwable th2, Continuation<? super Unit> continuation) {
                C0995MY3jR c0995MY3jR = new C0995MY3jR(continuation);
                c0995MY3jR.L$0 = th2;
                return c0995MY3jR.invokeSuspend(Unit.INSTANCE);
            }
        }

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new LNd998w(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWDUI84 = Lx1jI.dUI84(Lx1jI.yxejkub(Lx1jI.rJCQt16(MY3jR.this.eszJ2B0a.jNLC3lHE()), 1000L), new C0995MY3jR(null));
                AAnYcst aAnYcst = new AAnYcst(MY3jR.this);
                this.label = 1;
                if (hicDZWDUI84.collect(aAnYcst, this) == coroutine_suspended) {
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
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.chat.managers.syncing.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0996MY3jR {
        public /* synthetic */ C0996MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0996MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.paytm.android.chat.managers.syncing.MY3jR$N1vNRFSd$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0997MY3jR implements JQAVH {
            public final /* synthetic */ MY3jR njNibPNp;

            public C0997MY3jR(MY3jR mY3jR) {
                this.njNibPNp = mY3jR;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List list, Continuation continuation) {
                List list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList.add(VI3TfJlk.sVizei.aXYSYCVY((DBUserEntry) it2.next()));
                }
                Object objGbFHS2 = this.njNibPNp.eszJ2B0a.gbFHS2(arrayList, continuation);
                return objGbFHS2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objGbFHS2 : Unit.INSTANCE;
            }
        }

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new N1vNRFSd(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWELbhX59K = Lx1jI.eLbhX59K(MY3jR.this.eszJ2B0a.fIz14cTt(), 1, kotlinx.coroutines.channels.MY3jR.DROP_OLDEST);
                C0997MY3jR c0997MY3jR = new C0997MY3jR(MY3jR.this);
                this.label = 1;
                if (hicDZWELbhX59K.collect(c0997MY3jR, this) == coroutine_suspended) {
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
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ kotlinx.coroutines.flow.HicDZW $this_transform;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ MY3jR this$0;

            /* JADX INFO: renamed from: com.paytm.android.chat.managers.syncing.MY3jR$W7Cnq5$AAnYcst$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0998MY3jR implements JQAVH {
                public final /* synthetic */ JQAVH njNibPNp;
                public final /* synthetic */ MY3jR vo5p9AUA;

                /* JADX INFO: renamed from: com.paytm.android.chat.managers.syncing.MY3jR$W7Cnq5$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
                public static final class C0999MY3jR extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public C0999MY3jR(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C0998MY3jR.this.emit(null, this);
                    }
                }

                public C0998MY3jR(JQAVH jqavh, MY3jR mY3jR) {
                    this.vo5p9AUA = mY3jR;
                    this.njNibPNp = jqavh;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                /* JADX WARN: Code restructure failed: missing block: B:50:0x00cb, code lost:
                
                    if (r10.emit(r11, r0) == r1) goto L51;
                 */
                @Override // kotlinx.coroutines.flow.JQAVH
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object emit(java.lang.Object r10, kotlin.coroutines.Continuation r11) {
                    /*
                        Method dump skipped, instruction units count: 209
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.managers.syncing.MY3jR.W7Cnq5.AAnYcst.C0998MY3jR.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(kotlinx.coroutines.flow.HicDZW hicDZW, Continuation continuation, MY3jR mY3jR) {
                super(2, continuation);
                this.$this_transform = hicDZW;
                this.this$0 = mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AAnYcst aAnYcst = new AAnYcst(this.$this_transform, continuation, this.this$0);
                aAnYcst.L$0 = obj;
                return aAnYcst;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    JQAVH jqavh = (JQAVH) this.L$0;
                    kotlinx.coroutines.flow.HicDZW hicDZW = this.$this_transform;
                    C0998MY3jR c0998MY3jR = new C0998MY3jR(jqavh, this.this$0);
                    this.label = 1;
                    if (hicDZW.collect(c0998MY3jR, this) == coroutine_suspended) {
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
            public final Object invoke(JQAVH jqavh, Continuation<? super Unit> continuation) {
                return ((AAnYcst) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.paytm.android.chat.managers.syncing.MY3jR$W7Cnq5$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1000MY3jR implements JQAVH {
            public int njNibPNp;
            public final /* synthetic */ MY3jR vo5p9AUA;

            public C1000MY3jR(MY3jR mY3jR) {
                this.vo5p9AUA = mY3jR;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            public Object emit(Object obj, Continuation continuation) {
                int i10 = this.njNibPNp;
                this.njNibPNp = i10 + 1;
                if (i10 < 0) {
                    throw new ArithmeticException("Index overflow has happened");
                }
                Map map = (Map) obj;
                com.paytm.android.chat.managers.syncing.LNd998w.uTIfLNK0(this.vo5p9AUA.eLbhX59K, this.vo5p9AUA.ivfTYNl.eszJ2B0a(map), null, false, 6, null);
                Objects.toString(map.keySet());
                return Unit.INSTANCE;
            }
        }

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new W7Cnq5(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWEgsKh = Lx1jI.egsKh(new AAnYcst(Lx1jI.yxejkub(Lx1jI.rJCQt16(MY3jR.this.eszJ2B0a.aNB31q()), 1000L), null, MY3jR.this));
                C1000MY3jR c1000MY3jR = new C1000MY3jR(MY3jR.this);
                this.label = 1;
                if (hicDZWEgsKh.collect(c1000MY3jR, this) == coroutine_suspended) {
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
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            XbU7b xbU7b = MY3jR.this.new XbU7b(continuation);
            xbU7b.L$0 = obj;
            return xbU7b;
        }

        /* JADX WARN: Code duplicated, block: B:34:0x00d1  */
        /* JADX WARN: Code duplicated, block: B:36:0x00e5  */
        /* JADX WARN: Code duplicated, block: B:55:0x014a  */
        /* JADX WARN: Code duplicated, block: B:61:0x0169  */
        /* JADX WARN: Code duplicated, block: B:64:0x0183 A[PHI: r1 r6 r8 r9 r10
  0x0183: PHI (r1v5 java.lang.Object) = (r1v8 java.lang.Object), (r1v8 java.lang.Object), (r1v20 java.lang.Object) binds: [B:60:0x0167, B:62:0x0180, B:12:0x0036] A[DONT_GENERATE, DONT_INLINE]
  0x0183: PHI (r6v9 java.lang.String) = (r6v12 java.lang.String), (r6v12 java.lang.String), (r6v27 java.lang.String) binds: [B:60:0x0167, B:62:0x0180, B:12:0x0036] A[DONT_GENERATE, DONT_INLINE]
  0x0183: PHI (r8v2 java.util.Iterator) = (r8v5 java.util.Iterator), (r8v5 java.util.Iterator), (r8v21 java.util.Iterator) binds: [B:60:0x0167, B:62:0x0180, B:12:0x0036] A[DONT_GENERATE, DONT_INLINE]
  0x0183: PHI (r9v2 com.paytm.android.chat.managers.syncing.MY3jR) = 
  (r9v6 com.paytm.android.chat.managers.syncing.MY3jR)
  (r9v6 com.paytm.android.chat.managers.syncing.MY3jR)
  (r9v17 com.paytm.android.chat.managers.syncing.MY3jR)
 binds: [B:60:0x0167, B:62:0x0180, B:12:0x0036] A[DONT_GENERATE, DONT_INLINE]
  0x0183: PHI (r10v1 kotlinx.coroutines.QLaNltKD) = (r10v2 kotlinx.coroutines.QLaNltKD), (r10v2 kotlinx.coroutines.QLaNltKD), (r10v18 kotlinx.coroutines.QLaNltKD) binds: [B:60:0x0167, B:62:0x0180, B:12:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:66:0x018b  */
        /* JADX WARN: Code duplicated, block: B:69:0x01a2  */
        /* JADX WARN: Code duplicated, block: B:71:0x01a6 A[PHI: r6 r8 r10
  0x01a6: PHI (r6v18 com.paytm.android.chat.managers.syncing.MY3jR) = (r6v10 com.paytm.android.chat.managers.syncing.MY3jR), (r6v20 com.paytm.android.chat.managers.syncing.MY3jR) binds: [B:65:0x0189, B:70:0x01a4] A[DONT_GENERATE, DONT_INLINE]
  0x01a6: PHI (r8v11 java.util.Iterator) = (r8v2 java.util.Iterator), (r8v14 java.util.Iterator) binds: [B:65:0x0189, B:70:0x01a4] A[DONT_GENERATE, DONT_INLINE]
  0x01a6: PHI (r10v15 kotlinx.coroutines.QLaNltKD) = (r10v1 kotlinx.coroutines.QLaNltKD), (r10v16 kotlinx.coroutines.QLaNltKD) binds: [B:65:0x0189, B:70:0x01a4] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:72:0x01ac  */
        /* JADX WARN: Code duplicated, block: B:75:0x01c3  */
        /* JADX WARN: Code duplicated, block: B:82:0x01cb A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:84:0x01c2 A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x0189 -> B:71:0x01a6). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x01a2 -> B:70:0x01a4). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 462
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.managers.syncing.MY3jR.XbU7b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public MY3jR(com.paytm.android.chat.data.repository.RFQ3AA8 repository, HicDZW nexusManager, com.paytm.android.chat.managers.syncing.LNd998w workScheduler, GU39Hcg contactsManager, com.paytm.android.chat.work.MY3jR.AAnYcst contactSyncWorkerFactory, com.paytm.android.chat.data.MY3jR configStore, com.paytm.android.chat.usecase.messaging.LNd998w localTransferMessageUseCase, com.paytm.android.chat.managers.file.MY3jR fileManager, S2.MY3jR sessionManager, com.paytm.android.chat.usecase.messaging.MY3jR daakRolloutUseCase, UjGBKKw ioDispatcher) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(nexusManager, "nexusManager");
        Intrinsics.checkNotNullParameter(workScheduler, "workScheduler");
        Intrinsics.checkNotNullParameter(contactsManager, "contactsManager");
        Intrinsics.checkNotNullParameter(contactSyncWorkerFactory, "contactSyncWorkerFactory");
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(localTransferMessageUseCase, "localTransferMessageUseCase");
        Intrinsics.checkNotNullParameter(fileManager, "fileManager");
        Intrinsics.checkNotNullParameter(sessionManager, "sessionManager");
        Intrinsics.checkNotNullParameter(daakRolloutUseCase, "daakRolloutUseCase");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.eszJ2B0a = repository;
        this.aXYSYCVY = nexusManager;
        this.eLbhX59K = workScheduler;
        this.zDWsfFRp = contactsManager;
        this.ivfTYNl = contactSyncWorkerFactory;
        this.osx7Pl0E = configStore;
        this.dUI84 = localTransferMessageUseCase;
        this.oZ7qYn = fileManager;
        this.rjljd6i = sessionManager;
        this.zPJpxWz = daakRolloutUseCase;
        this.qLLw0g = ioDispatcher;
        IMpOqqn iMpOqqnAXYSYCVY = S104V.aXYSYCVY(null, 1, null);
        this.q1ORKN = iMpOqqnAXYSYCVY;
        this.uTIfLNK0 = YcaGN.eszJ2B0a(ioDispatcher.plus(iMpOqqnAXYSYCVY).plus(new RFQ3AA8(QChIE25g.mK94T)));
        AliKj1I aliKj1IAXYSYCVY = RNKsLmd.aXYSYCVY(1, 0, null, 6, null);
        this.jAM6dcNA = aliKj1IAXYSYCVY;
        AliKj1I aliKj1IAXYSYCVY2 = RNKsLmd.aXYSYCVY(1, 0, null, 6, null);
        this.rtsRj = aliKj1IAXYSYCVY2;
        kotlinx.coroutines.channels.MY3jR mY3jR = kotlinx.coroutines.channels.MY3jR.DROP_OLDEST;
        this.oyaOvpOs = Lx1jI.rJCQt16(kotlinx.coroutines.flow.U080F.aXYSYCVY(aliKj1IAXYSYCVY2, 0, mY3jR, 1, null));
        this.n84TFkA9 = kotlinx.coroutines.flow.U080F.aXYSYCVY(aliKj1IAXYSYCVY, 0, mY3jR, 1, null);
        this.bsO5Vo = "ZEUS_PIPE2";
        this.sMxPLer = "ZEUS_PIPE3";
        this.c1pvtY = "ZEUS_PIPE_U2S";
        this.eImdmIyv = "ZEUS_PIPE_TXN";
    }

    public final void c1pvtY() {
        com.paytm.android.chat.managers.syncing.LNd998w.uTIfLNK0(this.eLbhX59K, com.paytm.android.chat.work.MY3jR.AAnYcst.C1066MY3jR.eszJ2B0a(this.ivfTYNl, null, 1, null), null, true, 2, null);
    }

    public final void eImdmIyv() {
        IDClkQ0 iDClkQ0 = this.mK94T;
        if (iDClkQ0 == null || (iDClkQ0 != null && iDClkQ0.yxejkub())) {
            if (this.zDWsfFRp.zPJpxWz()) {
                this.mK94T = kotlinx.coroutines.Lx1jI.zDWsfFRp(this.uTIfLNK0, null, null, new W7Cnq5(null), 3, null);
                return;
            }
            IDClkQ0 iDClkQ1 = this.mK94T;
            if (iDClkQ1 != null) {
                IDClkQ0.MY3jR.eszJ2B0a(iDClkQ1, null, 1, null);
            }
        }
    }

    public final void jAM6dcNA() {
        uYRSwDm();
        IDClkQ0 iDClkQ0 = this.rJCQt16;
        if (iDClkQ0 == null || (iDClkQ0 != null && iDClkQ0.yxejkub())) {
            this.rJCQt16 = kotlinx.coroutines.Lx1jI.zDWsfFRp(this.uTIfLNK0, this.qLLw0g, null, new AAnYcst(null), 2, null);
        }
    }

    public final boolean mTWLV() {
        return this.aXYSYCVY.zDWsfFRp();
    }

    public final void n84TFkA9() {
        IDClkQ0 iDClkQ0 = this.uYRSwDm;
        if (iDClkQ0 == null || (iDClkQ0 != null && iDClkQ0.yxejkub())) {
            this.uYRSwDm = kotlinx.coroutines.Lx1jI.zDWsfFRp(this.uTIfLNK0, null, null, new N1vNRFSd(null), 3, null);
        }
    }

    public final void oyaOvpOs() {
        IDClkQ0 iDClkQ0 = this.yxejkub;
        if (iDClkQ0 == null || (iDClkQ0 != null && iDClkQ0.yxejkub())) {
            new ArrayList();
            this.yxejkub = kotlinx.coroutines.Lx1jI.zDWsfFRp(this.uTIfLNK0, null, null, new LNd998w(null), 3, null);
        }
    }

    public final kotlinx.coroutines.flow.HicDZW q1ORKN() {
        return this.n84TFkA9;
    }

    public final kotlinx.coroutines.flow.HicDZW qLLw0g() {
        return this.oyaOvpOs;
    }

    public final boolean rJCQt16() {
        return this.aXYSYCVY.eszJ2B0a();
    }

    public final void rtsRj() {
        this.eLbhX59K.eszJ2B0a("Logout", true);
        IDClkQ0 iDClkQ0 = this.uYRSwDm;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        IDClkQ0 iDClkQ1 = this.yxejkub;
        if (iDClkQ1 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ1, null, 1, null);
        }
        IDClkQ0 iDClkQ2 = this.mTWLV;
        if (iDClkQ2 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ2, null, 1, null);
        }
        IDClkQ0 iDClkQ3 = this.mK94T;
        if (iDClkQ3 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ3, null, 1, null);
        }
    }

    public final void sMxPLer() {
        if (this.eTQUrp == null) {
            this.eTQUrp = kotlinx.coroutines.Lx1jI.zDWsfFRp(this.uTIfLNK0, null, null, new XbU7b(null), 3, null);
        }
    }

    public final String uTIfLNK0() {
        return this.c1pvtY;
    }

    public final void uYRSwDm() {
        n84TFkA9();
        oyaOvpOs();
        bsO5Vo();
        eImdmIyv();
        sMxPLer();
    }

    public final boolean yxejkub() {
        return this.aXYSYCVY.osx7Pl0E();
    }

    public final void bsO5Vo() {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends AbstractCoroutineContextElement implements QChIE25g {
        public RFQ3AA8(QChIE25g.MY3jR mY3jR) {
            super(mY3jR);
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
        }
    }
}
