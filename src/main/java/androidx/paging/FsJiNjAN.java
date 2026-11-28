package androidx.paging;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class FsJiNjAN {
    public final CoroutineContext aXYSYCVY;
    public final CopyOnWriteArrayList dUI84;
    public JmXmcSi eLbhX59K;
    public final Bv3FS eszJ2B0a;
    public O0DWnU ivfTYNl;
    public final IJQvNt oZ7qYn;
    public final ItX6BnZf osx7Pl0E;
    public final kotlinx.coroutines.flow.CWlPQz9u q1ORKN;
    public final N1vNRFSd qLLw0g;
    public volatile boolean rjljd6i;
    public final kotlinx.coroutines.flow.AliKj1I uTIfLNK0;
    public PNhZ1c zDWsfFRp;
    public volatile int zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function1 {
        final /* synthetic */ CWlPQz9u $pagingData;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ FsJiNjAN njNibPNp;
            public final /* synthetic */ CWlPQz9u vo5p9AUA;

            /* JADX INFO: renamed from: androidx.paging.FsJiNjAN$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0642MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ RNKsLmd $event;
                final /* synthetic */ CWlPQz9u $pagingData;
                int label;
                final /* synthetic */ FsJiNjAN this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0642MY3jR(RNKsLmd rNKsLmd, FsJiNjAN fsJiNjAN, CWlPQz9u cWlPQz9u, Continuation<? super C0642MY3jR> continuation) {
                    super(2, continuation);
                    this.$event = rNKsLmd;
                    this.this$0 = fsJiNjAN;
                    this.$pagingData = cWlPQz9u;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0642MY3jR(this.$event, this.this$0, this.$pagingData, continuation);
                }

                /* JADX WARN: Code duplicated, block: B:35:0x00eb  */
                /* JADX WARN: Code duplicated, block: B:38:0x00f6  */
                /* JADX WARN: Code duplicated, block: B:40:0x0108  */
                /* JADX WARN: Code duplicated, block: B:41:0x010d  */
                /* JADX WARN: Code duplicated, block: B:43:0x0110  */
                /* JADX WARN: Code duplicated, block: B:57:0x0158  */
                /* JADX WARN: Code duplicated, block: B:60:0x0162  */
                /* JADX WARN: Code duplicated, block: B:64:0x0175  */
                /* JADX WARN: Code duplicated, block: B:65:0x017b  */
                /* JADX WARN: Code duplicated, block: B:68:0x0185 A[DONT_INVERT] */
                /* JADX WARN: Code duplicated, block: B:69:0x0187  */
                /* JADX WARN: Code duplicated, block: B:75:0x01bd  */
                /* JADX WARN: Code duplicated, block: B:77:0x01c5  */
                /* JADX WARN: Code duplicated, block: B:78:0x01d9  */
                /* JADX WARN: Code duplicated, block: B:93:0x0172 A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:94:? A[LOOP:0: B:58:0x015c->B:94:?, LOOP_END, SYNTHETIC] */
                /* JADX WARN: Code restructure failed: missing block: B:16:0x0070, code lost:
                
                    if (r0.mK94T(r1, r2, r4, true, r5, r6, r7, r10) == r9) goto L32;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:26:0x00c0, code lost:
                
                    if (r0.mK94T(r1, 0, 0, r4, r5, r6, r7, r10) == r9) goto L32;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:31:0x00d1, code lost:
                
                    if (kotlinx.coroutines.DfHk7.eszJ2B0a(r10) == r9) goto L32;
                 */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                    /*
                        Method dump skipped, instruction units count: 524
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.paging.FsJiNjAN.AAnYcst.MY3jR.C0642MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((C0642MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            public MY3jR(FsJiNjAN fsJiNjAN, CWlPQz9u cWlPQz9u) {
                this.njNibPNp = fsJiNjAN;
                this.vo5p9AUA = cWlPQz9u;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(RNKsLmd rNKsLmd, Continuation continuation) {
                IMpOqqn iMpOqqnEszJ2B0a = PGzD6265.eszJ2B0a();
                if (iMpOqqnEszJ2B0a != null && iMpOqqnEszJ2B0a.isLoggable(2)) {
                    iMpOqqnEszJ2B0a.eszJ2B0a(2, "Collected " + rNKsLmd, null);
                }
                Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(this.njNibPNp.aXYSYCVY, new C0642MY3jR(rNKsLmd, this.njNibPNp, this.vo5p9AUA, null), continuation);
                return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(CWlPQz9u cWlPQz9u, Continuation<? super AAnYcst> continuation) {
            super(1, continuation);
            this.$pagingData = cWlPQz9u;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return FsJiNjAN.this.new AAnYcst(this.$pagingData, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                FsJiNjAN.this.zDWsfFRp = this.$pagingData.osx7Pl0E();
                kotlinx.coroutines.flow.HicDZW hicDZWZDWsfFRp = this.$pagingData.zDWsfFRp();
                MY3jR mY3jR = new MY3jR(FsJiNjAN.this, this.$pagingData);
                this.label = 1;
                if (hicDZWZDWsfFRp.collect(mY3jR, this) == coroutine_suspended) {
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

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function0 {
        final /* synthetic */ LksRT6 $mediatorLoadStates;
        final /* synthetic */ JmXmcSi $newHintReceiver;
        final /* synthetic */ O0DWnU $newPresenter;
        final /* synthetic */ Ref.BooleanRef $onListPresentableCalled;
        final /* synthetic */ List<FtRxP0tp> $pages;
        final /* synthetic */ int $placeholdersAfter;
        final /* synthetic */ int $placeholdersBefore;
        final /* synthetic */ LksRT6 $sourceLoadStates;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(O0DWnU o0DWnU, Ref.BooleanRef booleanRef, JmXmcSi jmXmcSi, LksRT6 lksRT6, List<FtRxP0tp> list, int i10, int i11, LksRT6 lksRT7) {
            super(0);
            this.$newPresenter = o0DWnU;
            this.$onListPresentableCalled = booleanRef;
            this.$newHintReceiver = jmXmcSi;
            this.$mediatorLoadStates = lksRT6;
            this.$pages = list;
            this.$placeholdersBefore = i10;
            this.$placeholdersAfter = i11;
            this.$sourceLoadStates = lksRT7;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m296invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m296invoke() {
            List listAXYSYCVY;
            List listAXYSYCVY2;
            FsJiNjAN.this.ivfTYNl = this.$newPresenter;
            this.$onListPresentableCalled.element = true;
            FsJiNjAN.this.eLbhX59K = this.$newHintReceiver;
            LksRT6 lksRT6 = this.$mediatorLoadStates;
            List<FtRxP0tp> list = this.$pages;
            int i10 = this.$placeholdersBefore;
            int i11 = this.$placeholdersAfter;
            JmXmcSi jmXmcSi = this.$newHintReceiver;
            LksRT6 lksRT7 = this.$sourceLoadStates;
            IMpOqqn iMpOqqnEszJ2B0a = PGzD6265.eszJ2B0a();
            if (iMpOqqnEszJ2B0a == null || !iMpOqqnEszJ2B0a.isLoggable(3)) {
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Presenting data:\n                            |   first item: ");
            FtRxP0tp ftRxP0tp = (FtRxP0tp) CollectionsKt.firstOrNull((List) list);
            sb2.append((ftRxP0tp == null || (listAXYSYCVY2 = ftRxP0tp.aXYSYCVY()) == null) ? null : CollectionsKt.firstOrNull(listAXYSYCVY2));
            sb2.append("\n                            |   last item: ");
            FtRxP0tp ftRxP0tp2 = (FtRxP0tp) CollectionsKt.lastOrNull((List) list);
            sb2.append((ftRxP0tp2 == null || (listAXYSYCVY = ftRxP0tp2.aXYSYCVY()) == null) ? null : CollectionsKt.lastOrNull(listAXYSYCVY));
            sb2.append("\n                            |   placeholdersBefore: ");
            sb2.append(i10);
            sb2.append("\n                            |   placeholdersAfter: ");
            sb2.append(i11);
            sb2.append("\n                            |   hintReceiver: ");
            sb2.append(jmXmcSi);
            sb2.append("\n                            |   sourceLoadStates: ");
            sb2.append(lksRT7);
            sb2.append("\n                        ");
            String string = sb2.toString();
            if (lksRT6 != null) {
                string = string + "|   mediatorLoadStates: " + lksRT6 + '\n';
            }
            iMpOqqnEszJ2B0a.eszJ2B0a(3, StringsKt.trimMargin$default(string + "|)", null, 1, null), null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m297invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m297invoke() {
            FsJiNjAN.this.uTIfLNK0.eLbhX59K(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements O0DWnU.AAnYcst {
        public N1vNRFSd() {
        }

        @Override // androidx.paging.O0DWnU.AAnYcst
        public void aXYSYCVY(int i10, int i11) {
            FsJiNjAN.this.eszJ2B0a.aXYSYCVY(i10, i11);
        }

        @Override // androidx.paging.O0DWnU.AAnYcst
        public void eLbhX59K(int i10, int i11) {
            FsJiNjAN.this.eszJ2B0a.eLbhX59K(i10, i11);
        }

        @Override // androidx.paging.O0DWnU.AAnYcst
        public void eszJ2B0a(int i10, int i11) {
            FsJiNjAN.this.eszJ2B0a.eszJ2B0a(i10, i11);
        }

        @Override // androidx.paging.O0DWnU.AAnYcst
        public void ivfTYNl(LksRT6 source, LksRT6 lksRT6) {
            Intrinsics.checkNotNullParameter(source, "source");
            FsJiNjAN.this.rtsRj(source, lksRT6);
        }

        @Override // androidx.paging.O0DWnU.AAnYcst
        public void zDWsfFRp(RkdvoZ loadType, boolean z10, H8UuVVi loadState) {
            Intrinsics.checkNotNullParameter(loadType, "loadType");
            Intrinsics.checkNotNullParameter(loadState, "loadState");
            FsJiNjAN.this.osx7Pl0E.rjljd6i(loadType, z10, loadState);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FsJiNjAN.this.mK94T(null, 0, 0, false, null, null, null, this);
        }
    }

    public FsJiNjAN(Bv3FS differCallback, CoroutineContext mainContext, CWlPQz9u cWlPQz9u) {
        RNKsLmd.AAnYcst aAnYcstELbhX59K;
        Intrinsics.checkNotNullParameter(differCallback, "differCallback");
        Intrinsics.checkNotNullParameter(mainContext, "mainContext");
        this.eszJ2B0a = differCallback;
        this.aXYSYCVY = mainContext;
        DefaultConstructorMarker defaultConstructorMarker = null;
        this.ivfTYNl = O0DWnU.ivfTYNl.eszJ2B0a(cWlPQz9u != null ? cWlPQz9u.eLbhX59K() : null);
        ItX6BnZf itX6BnZf = new ItX6BnZf();
        if (cWlPQz9u != null && (aAnYcstELbhX59K = cWlPQz9u.eLbhX59K()) != null) {
            itX6BnZf.oZ7qYn(aAnYcstELbhX59K.uTIfLNK0(), aAnYcstELbhX59K.rjljd6i());
        }
        this.osx7Pl0E = itX6BnZf;
        this.dUI84 = new CopyOnWriteArrayList();
        this.oZ7qYn = new IJQvNt(false, 1, defaultConstructorMarker);
        this.qLLw0g = new N1vNRFSd();
        this.q1ORKN = itX6BnZf.osx7Pl0E();
        this.uTIfLNK0 = kotlinx.coroutines.flow.RNKsLmd.eszJ2B0a(0, 64, kotlinx.coroutines.channels.MY3jR.DROP_OLDEST);
        rJCQt16(new MY3jR());
    }

    public final kotlinx.coroutines.flow.HicDZW bsO5Vo() {
        return kotlinx.coroutines.flow.Lx1jI.eszJ2B0a(this.uTIfLNK0);
    }

    public boolean c1pvtY() {
        return false;
    }

    public abstract Object eImdmIyv(EY5bX eY5bX, EY5bX eY5bX2, int i10, Function0 function0, Continuation continuation);

    public final void eTQUrp(Function1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.osx7Pl0E.dUI84(listener);
    }

    public final Object jAM6dcNA(CWlPQz9u cWlPQz9u, Continuation continuation) {
        Object objELbhX59K = IJQvNt.eLbhX59K(this.oZ7qYn, 0, new AAnYcst(cWlPQz9u, null), continuation, 1, null);
        return objELbhX59K == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objELbhX59K : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object mK94T(List list, int i10, int i11, boolean z10, LksRT6 lksRT6, LksRT6 lksRT7, JmXmcSi jmXmcSi, Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        LksRT6 lksRT8;
        LksRT6 lksRT9;
        FsJiNjAN fsJiNjAN;
        O0DWnU o0DWnU;
        Ref.BooleanRef booleanRef;
        boolean z11 = z10;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa8 = (RFQ3AA8) continuation;
            int i12 = rfq3aa8.label;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                rfq3aa8.label = i12 - Integer.MIN_VALUE;
            } else {
                rfq3aa8 = new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa8 = new RFQ3AA8(continuation);
        }
        RFQ3AA8 rfq3aa9 = rfq3aa8;
        Object objEImdmIyv = rfq3aa9.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i13 = rfq3aa9.label;
        if (i13 == 0) {
            ResultKt.throwOnFailure(objEImdmIyv);
            if (z11 && lksRT6 == null) {
                throw new IllegalArgumentException("Cannot dispatch LoadStates in PagingDataDiffer without source LoadStates set.");
            }
            this.rjljd6i = false;
            O0DWnU o0DWnU2 = new O0DWnU(list, i10, i11);
            Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            O0DWnU o0DWnU3 = this.ivfTYNl;
            int i14 = this.zPJpxWz;
            lksRT8 = lksRT6;
            LNd998w lNd998w = new LNd998w(o0DWnU2, booleanRef2, jmXmcSi, lksRT7, list, i10, i11, lksRT8);
            rfq3aa9.L$0 = this;
            rfq3aa9.L$1 = lksRT8;
            lksRT9 = lksRT7;
            rfq3aa9.L$2 = lksRT9;
            rfq3aa9.L$3 = o0DWnU2;
            rfq3aa9.L$4 = booleanRef2;
            rfq3aa9.Z$0 = z11;
            rfq3aa9.label = 1;
            objEImdmIyv = eImdmIyv(o0DWnU3, o0DWnU2, i14, lNd998w, rfq3aa9);
            if (objEImdmIyv == coroutine_suspended) {
                return coroutine_suspended;
            }
            fsJiNjAN = this;
            o0DWnU = o0DWnU2;
            booleanRef = booleanRef2;
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z12 = rfq3aa9.Z$0;
            booleanRef = (Ref.BooleanRef) rfq3aa9.L$4;
            o0DWnU = (O0DWnU) rfq3aa9.L$3;
            LksRT6 lksRT10 = (LksRT6) rfq3aa9.L$2;
            LksRT6 lksRT11 = (LksRT6) rfq3aa9.L$1;
            FsJiNjAN fsJiNjAN2 = (FsJiNjAN) rfq3aa9.L$0;
            ResultKt.throwOnFailure(objEImdmIyv);
            z11 = z12;
            lksRT8 = lksRT11;
            fsJiNjAN = fsJiNjAN2;
            lksRT9 = lksRT10;
        }
        Integer num = (Integer) objEImdmIyv;
        if (!booleanRef.element) {
            throw new IllegalStateException("Missing call to onListPresentable after new list was presented. If you are seeing\n this exception, it is generally an indication of an issue with Paging.\n Please file a bug so we can fix it at:\n https://issuetracker.google.com/issues/new?component=413106");
        }
        if (z11) {
            Intrinsics.checkNotNull(lksRT8);
            fsJiNjAN.rtsRj(lksRT8, lksRT9);
        }
        if (num == null) {
            JmXmcSi jmXmcSi2 = fsJiNjAN.eLbhX59K;
            if (jmXmcSi2 != null) {
                jmXmcSi2.eszJ2B0a(o0DWnU.yxejkub());
            }
        } else {
            fsJiNjAN.zPJpxWz = num.intValue();
            JmXmcSi jmXmcSi3 = fsJiNjAN.eLbhX59K;
            if (jmXmcSi3 != null) {
                jmXmcSi3.eszJ2B0a(o0DWnU.dUI84(num.intValue()));
            }
        }
        return Unit.INSTANCE;
    }

    public final void mTWLV(Function1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.osx7Pl0E.aXYSYCVY(listener);
    }

    public final kotlinx.coroutines.flow.CWlPQz9u n84TFkA9() {
        return this.q1ORKN;
    }

    public final XR9Xco nyeBEo() {
        return this.ivfTYNl.jAM6dcNA();
    }

    public final Object oyaOvpOs(int i10) {
        this.rjljd6i = true;
        this.zPJpxWz = i10;
        IMpOqqn iMpOqqnEszJ2B0a = PGzD6265.eszJ2B0a();
        if (iMpOqqnEszJ2B0a != null && iMpOqqnEszJ2B0a.isLoggable(2)) {
            iMpOqqnEszJ2B0a.eszJ2B0a(2, "Accessing item index[" + i10 + ']', null);
        }
        JmXmcSi jmXmcSi = this.eLbhX59K;
        if (jmXmcSi != null) {
            jmXmcSi.eszJ2B0a(this.ivfTYNl.dUI84(i10));
        }
        return this.ivfTYNl.q1ORKN(i10);
    }

    public final void rJCQt16(Function0 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.dUI84.add(listener);
    }

    public final void rtsRj(LksRT6 source, LksRT6 lksRT6) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.osx7Pl0E.oZ7qYn(source, lksRT6);
    }

    public final int sMxPLer() {
        return this.ivfTYNl.aXYSYCVY();
    }

    public /* synthetic */ FsJiNjAN(Bv3FS bv3FS, CoroutineContext coroutineContext, CWlPQz9u cWlPQz9u, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(bv3FS, (i10 & 2) != 0 ? kotlinx.coroutines.Q5YIo.eLbhX59K() : coroutineContext, (i10 & 4) != 0 ? null : cWlPQz9u);
    }
}
