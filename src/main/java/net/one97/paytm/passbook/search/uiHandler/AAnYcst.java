package net.one97.paytm.passbook.search.uiHandler;

import Fh.U080F;
import Z1.RXa.UMYqOM;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import java.util.ArrayList;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.paytm.passbook.search.activity.SearchTransactionHistory;
import net.one97.paytm.passbook.utility.BgOcqi;
import net.one97.paytm.passbook.utility.CuakH3s9;
import net.one97.paytm.passbook.utility.NUIvmoc;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AAnYcst {
    public final MY3jR aXYSYCVY;
    public RecyclerView dUI84;
    public net.one97.paytm.passbook.caching.db.searchSuggestions.MY3jR eLbhX59K;
    public final SearchTransactionHistory eszJ2B0a;
    public List ivfTYNl;
    public Group oZ7qYn;
    public final QLaNltKD osx7Pl0E;
    public ComposeView q1ORKN;
    public ShimmerFrameLayout qLLw0g;
    public RecyclerView rjljd6i;
    public final Lazy uTIfLNK0;
    public net.one97.paytm.passbook.caching.db.upiSearchSuggestions.AAnYcst zDWsfFRp;
    public LottieAnimationView zPJpxWz;

    /* JADX INFO: renamed from: net.one97.paytm.passbook.search.uiHandler.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1758AAnYcst extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C1758AAnYcst(Continuation<? super C1758AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.rjljd6i(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isFromAutoComplete;
        final /* synthetic */ String $queryString;
        final /* synthetic */ String $sanitizedNumber;
        final /* synthetic */ String $searchFields;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(String str, boolean z10, String str2, String str3, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$queryString = str;
            this.$isFromAutoComplete = z10;
            this.$sanitizedNumber = str2;
            this.$searchFields = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            LNd998w lNd998w = AAnYcst.this.new LNd998w(this.$queryString, this.$isFromAutoComplete, this.$sanitizedNumber, this.$searchFields, continuation);
            lNd998w.L$0 = obj;
            return lNd998w;
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x00bb, code lost:
        
            if (r13.zDWsfFRp(r4, r14) == r0) goto L35;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00e5, code lost:
        
            if (r15.eLbhX59K(r4, r14) == r0) goto L35;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00e7, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instruction units count: 235
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.search.uiHandler.AAnYcst.LNd998w.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void aXYSYCVY();

        void eszJ2B0a(String str, boolean z10, String str2, String str3);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements U080F.MY3jR {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Xg.RFQ3AA8 $data;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ AAnYcst this$0;

            /* JADX INFO: renamed from: net.one97.paytm.passbook.search.uiHandler.AAnYcst$N1vNRFSd$MY3jR$AAnYcst, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1759AAnYcst extends SuspendLambda implements Function2 {
                final /* synthetic */ Xg.RFQ3AA8 $data;
                int label;
                final /* synthetic */ AAnYcst this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C1759AAnYcst(AAnYcst aAnYcst, Xg.RFQ3AA8 rfq3aa8, Continuation<? super C1759AAnYcst> continuation) {
                    super(2, continuation);
                    this.this$0 = aAnYcst;
                    this.$data = rfq3aa8;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C1759AAnYcst(this.this$0, this.$data, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        net.one97.paytm.passbook.caching.db.searchSuggestions.MY3jR mY3jR = this.this$0.eLbhX59K;
                        if (mY3jR == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mCacheRules");
                            mY3jR = null;
                        }
                        Xg.RFQ3AA8 rfq3aa8 = this.$data;
                        Intrinsics.checkNotNull(rfq3aa8, "null cannot be cast to non-null type net.one97.paytm.passbook.caching.db.searchSuggestions.SearchSuggestionsCache");
                        this.label = 1;
                        if (mY3jR.zDWsfFRp((net.one97.paytm.passbook.caching.db.searchSuggestions.AAnYcst) rfq3aa8, this) == coroutine_suspended) {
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
                    return ((C1759AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: renamed from: net.one97.paytm.passbook.search.uiHandler.AAnYcst$N1vNRFSd$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1760MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ Xg.RFQ3AA8 $data;
                int label;
                final /* synthetic */ AAnYcst this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C1760MY3jR(AAnYcst aAnYcst, Xg.RFQ3AA8 rfq3aa8, Continuation<? super C1760MY3jR> continuation) {
                    super(2, continuation);
                    this.this$0 = aAnYcst;
                    this.$data = rfq3aa8;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C1760MY3jR(this.this$0, this.$data, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((C1760MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 != 0) {
                        if (i10 == 1) {
                            ResultKt.throwOnFailure(obj);
                        } else {
                            throw new IllegalStateException(UMYqOM.tqcsRblVfi);
                        }
                    } else {
                        ResultKt.throwOnFailure(obj);
                        net.one97.paytm.passbook.caching.db.upiSearchSuggestions.AAnYcst aAnYcst = this.this$0.zDWsfFRp;
                        if (aAnYcst == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("upiCacheRules");
                            aAnYcst = null;
                        }
                        net.one97.paytm.passbook.caching.db.upiSearchSuggestions.MY3jR mY3jR = (net.one97.paytm.passbook.caching.db.upiSearchSuggestions.MY3jR) this.$data;
                        this.label = 1;
                        if (aAnYcst.aXYSYCVY(mY3jR, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Xg.RFQ3AA8 rfq3aa8, AAnYcst aAnYcst, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$data = rfq3aa8;
                this.this$0 = aAnYcst;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.$data, this.this$0, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            /* JADX WARN: Code restructure failed: missing block: B:20:0x0072, code lost:
            
                if (r12.rjljd6i(r11) == r0) goto L21;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                /*
                    r11 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r11.label
                    r2 = 3
                    r3 = 2
                    r4 = 1
                    if (r1 == 0) goto L21
                    if (r1 == r4) goto L1d
                    if (r1 == r3) goto L1d
                    if (r1 != r2) goto L15
                    kotlin.ResultKt.throwOnFailure(r12)
                    goto L75
                L15:
                    java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r12.<init>(r0)
                    throw r12
                L1d:
                    kotlin.ResultKt.throwOnFailure(r12)
                    goto L6a
                L21:
                    kotlin.ResultKt.throwOnFailure(r12)
                    java.lang.Object r12 = r11.L$0
                    r5 = r12
                    kotlinx.coroutines.QLaNltKD r5 = (kotlinx.coroutines.QLaNltKD) r5
                    Xg.RFQ3AA8 r12 = r11.$data
                    boolean r12 = r12 instanceof net.one97.paytm.passbook.caching.db.upiSearchSuggestions.MY3jR
                    r1 = 0
                    if (r12 == 0) goto L4d
                    kotlinx.coroutines.UjGBKKw r6 = kotlinx.coroutines.Q5YIo.aXYSYCVY()
                    net.one97.paytm.passbook.search.uiHandler.AAnYcst$N1vNRFSd$MY3jR$MY3jR r8 = new net.one97.paytm.passbook.search.uiHandler.AAnYcst$N1vNRFSd$MY3jR$MY3jR
                    net.one97.paytm.passbook.search.uiHandler.AAnYcst r12 = r11.this$0
                    Xg.RFQ3AA8 r3 = r11.$data
                    r8.<init>(r12, r3, r1)
                    r9 = 2
                    r10 = 0
                    r7 = 0
                    kotlinx.coroutines.ZTkvew3 r12 = kotlinx.coroutines.HicDZW.aXYSYCVY(r5, r6, r7, r8, r9, r10)
                    r11.label = r4
                    java.lang.Object r12 = r12.rjljd6i(r11)
                    if (r12 != r0) goto L6a
                    goto L74
                L4d:
                    kotlinx.coroutines.UjGBKKw r6 = kotlinx.coroutines.Q5YIo.aXYSYCVY()
                    net.one97.paytm.passbook.search.uiHandler.AAnYcst$N1vNRFSd$MY3jR$AAnYcst r8 = new net.one97.paytm.passbook.search.uiHandler.AAnYcst$N1vNRFSd$MY3jR$AAnYcst
                    net.one97.paytm.passbook.search.uiHandler.AAnYcst r12 = r11.this$0
                    Xg.RFQ3AA8 r4 = r11.$data
                    r8.<init>(r12, r4, r1)
                    r9 = 2
                    r10 = 0
                    r7 = 0
                    kotlinx.coroutines.ZTkvew3 r12 = kotlinx.coroutines.HicDZW.aXYSYCVY(r5, r6, r7, r8, r9, r10)
                    r11.label = r3
                    java.lang.Object r12 = r12.rjljd6i(r11)
                    if (r12 != r0) goto L6a
                    goto L74
                L6a:
                    net.one97.paytm.passbook.search.uiHandler.AAnYcst r12 = r11.this$0
                    r11.label = r2
                    java.lang.Object r12 = r12.rjljd6i(r11)
                    if (r12 != r0) goto L75
                L74:
                    return r0
                L75:
                    kotlin.Unit r12 = kotlin.Unit.INSTANCE
                    return r12
                */
                throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.search.uiHandler.AAnYcst.N1vNRFSd.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public N1vNRFSd() {
        }

        @Override // Fh.U080F.MY3jR
        public void aXYSYCVY(Xg.RFQ3AA8 data) {
            Intrinsics.checkNotNullParameter(data, "data");
            AAnYcst.this.rJCQt16(data);
            CuakH3s9.eszJ2B0a.eszJ2B0a(AAnYcst.this.eszJ2B0a, AAnYcst.this.eszJ2B0a.getMSearchTransactionHistoryViewModel().getPulseCategory(), "uth_search_triggered_recents", CollectionsKt.arrayListOf(data.eszJ2B0a()), null, "/uth_search_filter", (64 & 64) != 0 ? BgOcqi.eszJ2B0a.ivfTYNl().value : null);
        }

        @Override // Fh.U080F.MY3jR
        public void eszJ2B0a(Xg.RFQ3AA8 data) {
            Intrinsics.checkNotNullParameter(data, "data");
            Lx1jI.zDWsfFRp(AAnYcst.this.osx7Pl0E, null, null, new MY3jR(data, AAnYcst.this, null), 3, null);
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
            return AAnYcst.this.zPJpxWz(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isSearchTriggered;
        int label;
        final /* synthetic */ AAnYcst this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(boolean z10, AAnYcst aAnYcst, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$isSearchTriggered = z10;
            this.this$0 = aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new XbU7b(this.$isSearchTriggered, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$isSearchTriggered) {
                    AAnYcst aAnYcst = this.this$0;
                    this.label = 1;
                    if (aAnYcst.rjljd6i(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    Group group = this.this$0.oZ7qYn;
                    if (group == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("recentSuggestionsGroup");
                        group = null;
                    }
                    NUIvmoc.jAM6dcNA(group);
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
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public AAnYcst(SearchTransactionHistory searchActivity, MY3jR callback) {
        Intrinsics.checkNotNullParameter(searchActivity, "searchActivity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.eszJ2B0a = searchActivity;
        this.aXYSYCVY = callback;
        this.ivfTYNl = new ArrayList();
        this.osx7Pl0E = YcaGN.eszJ2B0a(Q5YIo.eLbhX59K());
        this.uTIfLNK0 = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.passbook.search.uiHandler.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AAnYcst.mTWLV(this.njNibPNp);
            }
        });
    }

    public static final U080F mTWLV(AAnYcst aAnYcst) {
        return new U080F(new ArrayList(), aAnYcst.new N1vNRFSd());
    }

    public final void jAM6dcNA(boolean z10) {
        RecyclerView recyclerView = this.dUI84;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recentSearchesRV");
            recyclerView = null;
        }
        NUIvmoc.nyeBEo(recyclerView, q1ORKN());
        this.eLbhX59K = new net.one97.paytm.passbook.caching.db.searchSuggestions.MY3jR(this.eszJ2B0a);
        this.zDWsfFRp = new net.one97.paytm.passbook.caching.db.upiSearchSuggestions.AAnYcst(this.eszJ2B0a);
        Lx1jI.zDWsfFRp(this.osx7Pl0E, null, null, new XbU7b(z10, this, null), 3, null);
    }

    public final U080F q1ORKN() {
        return (U080F) this.uTIfLNK0.getValue();
    }

    public final List qLLw0g() {
        return this.ivfTYNl;
    }

    public final void rJCQt16(Xg.RFQ3AA8 rfq3aa8) {
        if (rfq3aa8 instanceof net.one97.paytm.passbook.caching.db.upiSearchSuggestions.MY3jR) {
            net.one97.paytm.passbook.caching.db.upiSearchSuggestions.MY3jR mY3jR = (net.one97.paytm.passbook.caching.db.upiSearchSuggestions.MY3jR) rfq3aa8;
            this.aXYSYCVY.eszJ2B0a(mY3jR.ivfTYNl(), mY3jR.dUI84(), mY3jR.aXYSYCVY(), mY3jR.zDWsfFRp());
        } else if (rfq3aa8 instanceof net.one97.paytm.passbook.caching.db.searchSuggestions.AAnYcst) {
            net.one97.paytm.passbook.caching.db.searchSuggestions.AAnYcst aAnYcst = (net.one97.paytm.passbook.caching.db.searchSuggestions.AAnYcst) rfq3aa8;
            this.aXYSYCVY.eszJ2B0a(aAnYcst.ivfTYNl(), aAnYcst.osx7Pl0E(), aAnYcst.aXYSYCVY(), aAnYcst.zDWsfFRp());
        }
        Group group = this.oZ7qYn;
        if (group == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recentSuggestionsGroup");
            group = null;
        }
        NUIvmoc.jAM6dcNA(group);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object rjljd6i(Continuation continuation) {
        C1758AAnYcst c1758AAnYcst;
        AAnYcst aAnYcst;
        AAnYcst aAnYcst2;
        if (continuation instanceof C1758AAnYcst) {
            c1758AAnYcst = (C1758AAnYcst) continuation;
            int i10 = c1758AAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1758AAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                c1758AAnYcst = new C1758AAnYcst(continuation);
            }
        } else {
            c1758AAnYcst = new C1758AAnYcst(continuation);
        }
        Object objZPJpxWz = c1758AAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c1758AAnYcst.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objZPJpxWz);
            c1758AAnYcst.L$0 = this;
            c1758AAnYcst.L$1 = this;
            c1758AAnYcst.label = 1;
            objZPJpxWz = zPJpxWz(c1758AAnYcst);
            if (objZPJpxWz == coroutine_suspended) {
                return coroutine_suspended;
            }
            aAnYcst = this;
            aAnYcst2 = aAnYcst;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aAnYcst2 = (AAnYcst) c1758AAnYcst.L$1;
            aAnYcst = (AAnYcst) c1758AAnYcst.L$0;
            ResultKt.throwOnFailure(objZPJpxWz);
        }
        aAnYcst2.ivfTYNl = (List) objZPJpxWz;
        List list = aAnYcst.ivfTYNl;
        ComposeView composeView = null;
        if (list == null || list.isEmpty()) {
            Group group = aAnYcst.oZ7qYn;
            if (group == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recentSuggestionsGroup");
                group = null;
            }
            NUIvmoc.jAM6dcNA(group);
            RecyclerView recyclerView = aAnYcst.rjljd6i;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchListRV");
                recyclerView = null;
            }
            NUIvmoc.jAM6dcNA(recyclerView);
            ShimmerFrameLayout shimmerFrameLayout = aAnYcst.qLLw0g;
            if (shimmerFrameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shimmerLayout");
                shimmerFrameLayout = null;
            }
            NUIvmoc.jAM6dcNA(shimmerFrameLayout);
            LottieAnimationView lottieAnimationView = aAnYcst.zPJpxWz;
            if (lottieAnimationView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loaderBottom");
                lottieAnimationView = null;
            }
            NUIvmoc.jAM6dcNA(lottieAnimationView);
            ComposeView composeView2 = aAnYcst.q1ORKN;
            if (composeView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("errorComposeView");
            } else {
                composeView = composeView2;
            }
            NUIvmoc.jAM6dcNA(composeView);
        } else {
            RecyclerView recyclerView2 = aAnYcst.rjljd6i;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchListRV");
                recyclerView2 = null;
            }
            NUIvmoc.jAM6dcNA(recyclerView2);
            ShimmerFrameLayout shimmerFrameLayout2 = aAnYcst.qLLw0g;
            if (shimmerFrameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shimmerLayout");
                shimmerFrameLayout2 = null;
            }
            NUIvmoc.jAM6dcNA(shimmerFrameLayout2);
            LottieAnimationView lottieAnimationView2 = aAnYcst.zPJpxWz;
            if (lottieAnimationView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loaderBottom");
                lottieAnimationView2 = null;
            }
            NUIvmoc.jAM6dcNA(lottieAnimationView2);
            ComposeView composeView3 = aAnYcst.q1ORKN;
            if (composeView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("errorComposeView");
                composeView3 = null;
            }
            NUIvmoc.jAM6dcNA(composeView3);
            Group group2 = aAnYcst.oZ7qYn;
            if (group2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recentSuggestionsGroup");
                group2 = null;
            }
            NUIvmoc.eImdmIyv(group2, false, 1, null);
            List arrayList = aAnYcst.ivfTYNl;
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            aAnYcst.rtsRj(arrayList);
        }
        aAnYcst.aXYSYCVY.aXYSYCVY();
        return Unit.INSTANCE;
    }

    public final void rtsRj(List list) {
        q1ORKN().updateList(list);
    }

    public final void uTIfLNK0(String queryString, String str, boolean z10, String str2) {
        Intrinsics.checkNotNullParameter(queryString, "queryString");
        Lx1jI.zDWsfFRp(this.osx7Pl0E, null, null, new LNd998w(queryString, z10, str, str2, null), 3, null);
    }

    public final void uYRSwDm(ConstraintLayout constraintLayout) {
        this.dUI84 = (RecyclerView) constraintLayout.findViewById(net.one97.paytm.passbook.U080F.recentSearchesRV);
        this.oZ7qYn = (Group) constraintLayout.findViewById(net.one97.paytm.passbook.U080F.recentSuggestionsGroup);
        this.qLLw0g = (ShimmerFrameLayout) constraintLayout.findViewById(net.one97.paytm.passbook.U080F.paymentHistoryShimmerLayout);
        this.zPJpxWz = (LottieAnimationView) constraintLayout.findViewById(net.one97.paytm.passbook.U080F.loaderBottom);
        this.rjljd6i = (RecyclerView) constraintLayout.findViewById(net.one97.paytm.passbook.U080F.transactionsRV);
        this.q1ORKN = (ComposeView) constraintLayout.findViewById(net.one97.paytm.passbook.U080F.errorComposeView);
    }

    public final void yxejkub(ConstraintLayout rootViewCL, boolean z10) {
        Intrinsics.checkNotNullParameter(rootViewCL, "rootViewCL");
        uYRSwDm(rootViewCL);
        jAM6dcNA(z10);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00aa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00be, code lost:
    
        if (r8 == r1) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object zPJpxWz(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof net.one97.paytm.passbook.search.uiHandler.AAnYcst.RFQ3AA8
            if (r0 == 0) goto L13
            r0 = r8
            net.one97.paytm.passbook.search.uiHandler.AAnYcst$RFQ3AA8 r0 = (net.one97.paytm.passbook.search.uiHandler.AAnYcst.RFQ3AA8) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            net.one97.paytm.passbook.search.uiHandler.AAnYcst$RFQ3AA8 r0 = new net.one97.paytm.passbook.search.uiHandler.AAnYcst$RFQ3AA8
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            kotlin.ResultKt.throwOnFailure(r8)
            goto Lc1
        L2e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L36:
            java.lang.Object r2 = r0.L$0
            net.one97.paytm.passbook.search.uiHandler.AAnYcst r2 = (net.one97.paytm.passbook.search.uiHandler.AAnYcst) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto La2
        L3e:
            kotlin.ResultKt.throwOnFailure(r8)
            net.one97.paytm.passbook.search.activity.SearchTransactionHistory r8 = r7.eszJ2B0a
            net.one97.paytm.passbook.search.viewmodel.SearchTransactionHistoryViewModel r8 = r8.getMSearchTransactionHistoryViewModel()
            Mj.AXWzg4r r8 = r8.getMBankAccountDetails()
            if (r8 == 0) goto Lab
            net.one97.paytm.passbook.search.activity.SearchTransactionHistory r2 = r7.eszJ2B0a
            net.one97.paytm.passbook.search.viewmodel.SearchTransactionHistoryViewModel r2 = r2.getMSearchTransactionHistoryViewModel()
            boolean r2 = r2.getMIsUpiCCPassbook()
            if (r2 == 0) goto L5e
            java.lang.String r8 = r8.getMaskedAccountNumber()
            goto L83
        L5e:
            java.lang.String r2 = r8.getMaskedAccountNumber()
            if (r2 == 0) goto L6a
            r6 = 4
            java.lang.String r2 = kotlin.text.StringsKt.takeLast(r2, r6)
            goto L6b
        L6a:
            r2 = r5
        L6b:
            java.lang.String r8 = r8.getIfsc()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r2)
            java.lang.String r2 = "_"
            r6.append(r2)
            r6.append(r8)
            java.lang.String r8 = r6.toString()
        L83:
            if (r8 == 0) goto La5
            int r2 = r8.length()
            if (r2 != 0) goto L8c
            goto La5
        L8c:
            net.one97.paytm.passbook.caching.db.upiSearchSuggestions.AAnYcst r2 = r7.zDWsfFRp
            if (r2 != 0) goto L96
            java.lang.String r2 = "upiCacheRules"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r2 = r5
        L96:
            r0.L$0 = r7
            r0.label = r4
            java.lang.Object r8 = r2.eLbhX59K(r8, r0)
            if (r8 != r1) goto La1
            goto Lc0
        La1:
            r2 = r7
        La2:
            java.util.List r8 = (java.util.List) r8
            goto La7
        La5:
            r2 = r7
            r8 = r5
        La7:
            if (r8 != 0) goto Laa
            goto Lac
        Laa:
            return r8
        Lab:
            r2 = r7
        Lac:
            net.one97.paytm.passbook.caching.db.searchSuggestions.MY3jR r8 = r2.eLbhX59K
            if (r8 != 0) goto Lb6
            java.lang.String r8 = "mCacheRules"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r8)
            r8 = r5
        Lb6:
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r8 = r8.aXYSYCVY(r0)
            if (r8 != r1) goto Lc1
        Lc0:
            return r1
        Lc1:
            java.util.List r8 = (java.util.List) r8
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.search.uiHandler.AAnYcst.zPJpxWz(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
