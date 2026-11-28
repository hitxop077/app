package net.one97.paytm.scanner.fastscan.delegates;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.scanner.fastscan.ScanConfigStore;
import net.one97.paytm.scanner.fastscan.recents.BottomRecentsViewController;
import net.one97.paytm.scanner.fastscan.view.ScanViewDelegate;
import net.one97.paytm.scanner.viewmodel.PaySendWalletViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class NUIvmoc {
    public final p349lb.MY3jR aXYSYCVY;
    public final net.one97.paytm.scanner.fastscan.AXWzg4r eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: net.one97.paytm.scanner.fastscan.delegates.NUIvmoc$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1971MY3jR extends SuspendLambda implements Function2 {
            Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ NUIvmoc this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1971MY3jR(NUIvmoc nUIvmoc, Continuation<? super C1971MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = nUIvmoc;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final ScanViewDelegate invokeSuspend$lambda$3$lambda$0(NUIvmoc nUIvmoc) {
                return nUIvmoc.eszJ2B0a.zLvhw();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final PaySendWalletViewModel invokeSuspend$lambda$3$lambda$1(NUIvmoc nUIvmoc) {
                return nUIvmoc.eszJ2B0a.gPR8wSDL();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$3$lambda$2(NUIvmoc nUIvmoc) {
                nUIvmoc.eszJ2B0a.odQfI1();
                return Unit.INSTANCE;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1971MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                p349lb.MY3jR mY3jR;
                final NUIvmoc nUIvmoc;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    mY3jR = this.this$0.aXYSYCVY;
                    NUIvmoc nUIvmoc2 = this.this$0;
                    this.L$0 = mY3jR;
                    this.L$1 = nUIvmoc2;
                    this.label = 1;
                    if (mY3jR.osx7Pl0E(null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    nUIvmoc = nUIvmoc2;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    nUIvmoc = (NUIvmoc) this.L$1;
                    mY3jR = (p349lb.MY3jR) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                try {
                    if (nUIvmoc.eszJ2B0a.eeNMl() == null) {
                        BottomRecentsViewController bottomRecentsViewController = new BottomRecentsViewController(nUIvmoc.eszJ2B0a.k3ZBqHt3(), nUIvmoc.eszJ2B0a, new p134eb.MY3jR() { // from class: net.one97.paytm.scanner.fastscan.delegates.U080F
                            @Override // p134eb.MY3jR
                            public final Object get() {
                                return NUIvmoc.MY3jR.C1971MY3jR.invokeSuspend$lambda$3$lambda$0(nUIvmoc);
                            }
                        }, new p134eb.MY3jR() { // from class: net.one97.paytm.scanner.fastscan.delegates.VI3TfJlk
                            @Override // p134eb.MY3jR
                            public final Object get() {
                                return NUIvmoc.MY3jR.C1971MY3jR.invokeSuspend$lambda$3$lambda$1(nUIvmoc);
                            }
                        }, new Function0() { // from class: net.one97.paytm.scanner.fastscan.delegates.Gyx10a
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NUIvmoc.MY3jR.C1971MY3jR.invokeSuspend$lambda$3$lambda$2(nUIvmoc);
                            }
                        });
                        nUIvmoc.eszJ2B0a.lgDOB(bottomRecentsViewController);
                        bottomRecentsViewController.bsO5Vo();
                    }
                    Unit unit = Unit.INSTANCE;
                    return Unit.INSTANCE;
                } finally {
                    mY3jR.dUI84(null);
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C1971MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NUIvmoc.this.new MY3jR(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0058, code lost:
        
            if (kotlinx.coroutines.HicDZW.dUI84(r6, r1, r5) == r0) goto L22;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L25
                if (r1 == r4) goto L21
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L15
                kotlin.ResultKt.throwOnFailure(r6)
                goto L5b
            L15:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1d:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L46
            L21:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L3d
            L25:
                kotlin.ResultKt.throwOnFailure(r6)
                net.one97.paytm.scanner.fastscan.delegates.NUIvmoc r6 = net.one97.paytm.scanner.fastscan.delegates.NUIvmoc.this
                net.one97.paytm.scanner.fastscan.AXWzg4r r6 = net.one97.paytm.scanner.fastscan.delegates.NUIvmoc.eszJ2B0a(r6)
                net.one97.paytm.scanner.fastscan.BaseScanViewModel r6 = r6.yx4qN1St()
                if (r6 == 0) goto L3d
                r5.label = r4
                java.lang.Object r6 = r6.q621agW(r5)
                if (r6 != r0) goto L3d
                goto L5a
            L3d:
                r5.label = r3
                java.lang.Object r6 = kotlinx.coroutines.DfHk7.eszJ2B0a(r5)
                if (r6 != r0) goto L46
                goto L5a
            L46:
                kotlinx.coroutines.UjGBKKw r6 = kotlinx.coroutines.Q5YIo.aXYSYCVY()
                net.one97.paytm.scanner.fastscan.delegates.NUIvmoc$MY3jR$MY3jR r1 = new net.one97.paytm.scanner.fastscan.delegates.NUIvmoc$MY3jR$MY3jR
                net.one97.paytm.scanner.fastscan.delegates.NUIvmoc r3 = net.one97.paytm.scanner.fastscan.delegates.NUIvmoc.this
                r4 = 0
                r1.<init>(r3, r4)
                r5.label = r2
                java.lang.Object r6 = kotlinx.coroutines.HicDZW.dUI84(r6, r1, r5)
                if (r6 != r0) goto L5b
            L5a:
                return r0
            L5b:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.scanner.fastscan.delegates.NUIvmoc.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public NUIvmoc(net.one97.paytm.scanner.fastscan.AXWzg4r fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.eszJ2B0a = fragment;
        this.aXYSYCVY = p349lb.W7Cnq5.aXYSYCVY(false, 1, null);
    }

    public final void eLbhX59K() {
        if (!ScanConfigStore.INSTANCE.isRecentsEnabled()) {
            this.eszJ2B0a.gPR8wSDL().mnnFu();
            return;
        }
        androidx.lifecycle.RkdvoZ viewLifecycleOwner = this.eszJ2B0a.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner), null, null, new MY3jR(null), 3, null);
    }
}
