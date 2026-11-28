package kotlinx.coroutines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.ExceptionsKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import tggxc6x.FzJ.qYkcJkCHDCbfS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class GJpNs6 implements IDClkQ0, XR9Xco, B7jyquGm {
    public static final /* synthetic */ AtomicReferenceFieldUpdater njNibPNp = AtomicReferenceFieldUpdater.newUpdater(GJpNs6.class, Object.class, "_state$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater vo5p9AUA = AtomicReferenceFieldUpdater.newUpdater(GJpNs6.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class AAnYcst extends HTDmd {
        public final RFQ3AA8 fdmP9GD;
        public final Object pz7TsV;
        public final Jg4Z0Io9 vskcqLTQ;
        public final GJpNs6 xINpNt2d;

        public AAnYcst(GJpNs6 gJpNs6, RFQ3AA8 rfq3aa8, Jg4Z0Io9 jg4Z0Io9, Object obj) {
            this.xINpNt2d = gJpNs6;
            this.fdmP9GD = rfq3aa8;
            this.vskcqLTQ = jg4Z0Io9;
            this.pz7TsV = obj;
        }

        @Override // kotlinx.coroutines.HTDmd
        public void bsO5Vo(Throwable th2) {
            this.xINpNt2d.htsFy(this.fdmP9GD, this.vskcqLTQ, this.pz7TsV);
        }

        @Override // kotlinx.coroutines.HTDmd
        public boolean n84TFkA9() {
            return false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public /* synthetic */ class GU39Hcg extends FunctionReferenceImpl implements Function3 {
        public static final GU39Hcg INSTANCE = new GU39Hcg();

        public GU39Hcg() {
            super(3, GJpNs6.class, "onAwaitInternalProcessResFunc", "onAwaitInternalProcessResFunc(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(GJpNs6 gJpNs6, Object obj, Object obj2) {
            return gJpNs6.gGesuy64(obj, obj2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public /* synthetic */ class HicDZW extends FunctionReferenceImpl implements Function3 {
        public static final HicDZW INSTANCE = new HicDZW();

        public HicDZW() {
            super(3, GJpNs6.class, "registerSelectForOnJoin", "registerSelectForOnJoin(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((GJpNs6) obj, (kotlinx.coroutines.selects.Lx1jI) obj2, obj3);
            return Unit.INSTANCE;
        }

        public final void invoke(GJpNs6 gJpNs6, kotlinx.coroutines.selects.Lx1jI lx1jI, Object obj) {
            gJpNs6.oZuW0(lx1jI, obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public final class LNd998w extends HTDmd {
        public final kotlinx.coroutines.selects.Lx1jI xINpNt2d;

        public LNd998w(kotlinx.coroutines.selects.Lx1jI lx1jI) {
            this.xINpNt2d = lx1jI;
        }

        @Override // kotlinx.coroutines.HTDmd
        public void bsO5Vo(Throwable th2) {
            Object objYRhi0ouT = GJpNs6.this.yRhi0ouT();
            if (!(objYRhi0ouT instanceof AliKj1I)) {
                objYRhi0ouT = EfnyevO.oZ7qYn(objYRhi0ouT);
            }
            this.xINpNt2d.osx7Pl0E(GJpNs6.this, objYRhi0ouT);
        }

        @Override // kotlinx.coroutines.HTDmd
        public boolean n84TFkA9() {
            return false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class MY3jR extends VI3TfJlk {
        public final GJpNs6 dNE3s;

        public MY3jR(Continuation continuation, GJpNs6 gJpNs6) {
            super(continuation, 1);
            this.dNE3s = gJpNs6;
        }

        @Override // kotlinx.coroutines.VI3TfJlk
        public Throwable n84TFkA9(IDClkQ0 iDClkQ0) {
            Throwable thIvfTYNl;
            Object objYRhi0ouT = this.dNE3s.yRhi0ouT();
            if (!(objYRhi0ouT instanceof RFQ3AA8) || (thIvfTYNl = ((RFQ3AA8) objYRhi0ouT).ivfTYNl()) == null) {
                return objYRhi0ouT instanceof AliKj1I ? ((AliKj1I) objYRhi0ouT).eszJ2B0a : iDClkQ0.eTQUrp();
            }
            return thIvfTYNl;
        }

        @Override // kotlinx.coroutines.VI3TfJlk
        public String ydGaB1bU() {
            return "AwaitContinuation";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public final class N1vNRFSd extends HTDmd {
        public final kotlinx.coroutines.selects.Lx1jI xINpNt2d;

        public N1vNRFSd(kotlinx.coroutines.selects.Lx1jI lx1jI) {
            this.xINpNt2d = lx1jI;
        }

        @Override // kotlinx.coroutines.HTDmd
        public void bsO5Vo(Throwable th2) {
            this.xINpNt2d.osx7Pl0E(GJpNs6.this, Unit.INSTANCE);
        }

        @Override // kotlinx.coroutines.HTDmd
        public boolean n84TFkA9() {
            return false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class RFQ3AA8 implements HUwff {
        private volatile /* synthetic */ Object _exceptionsHolder$volatile;
        private volatile /* synthetic */ int _isCompleting$volatile;
        private volatile /* synthetic */ Object _rootCause$volatile;
        public final XaeRKn njNibPNp;
        public static final /* synthetic */ AtomicIntegerFieldUpdater vo5p9AUA = AtomicIntegerFieldUpdater.newUpdater(RFQ3AA8.class, "_isCompleting$volatile");
        public static final /* synthetic */ AtomicReferenceFieldUpdater gmzPK = AtomicReferenceFieldUpdater.newUpdater(RFQ3AA8.class, Object.class, "_rootCause$volatile");
        public static final /* synthetic */ AtomicReferenceFieldUpdater zYD7SXW6 = AtomicReferenceFieldUpdater.newUpdater(RFQ3AA8.class, Object.class, "_exceptionsHolder$volatile");

        public RFQ3AA8(XaeRKn xaeRKn, boolean z10, Throwable th2) {
            this.njNibPNp = xaeRKn;
            this._isCompleting$volatile = z10 ? 1 : 0;
            this._rootCause$volatile = th2;
        }

        @Override // kotlinx.coroutines.HUwff
        public XaeRKn aXYSYCVY() {
            return this.njNibPNp;
        }

        public final ArrayList eLbhX59K() {
            return new ArrayList(4);
        }

        public final void eszJ2B0a(Throwable th2) {
            Throwable thIvfTYNl = ivfTYNl();
            if (thIvfTYNl == null) {
                yxejkub(th2);
                return;
            }
            if (th2 == thIvfTYNl) {
                return;
            }
            Object objZDWsfFRp = zDWsfFRp();
            if (objZDWsfFRp == null) {
                uYRSwDm(th2);
                return;
            }
            if (objZDWsfFRp instanceof Throwable) {
                if (th2 == objZDWsfFRp) {
                    return;
                }
                ArrayList arrayListELbhX59K = eLbhX59K();
                arrayListELbhX59K.add(objZDWsfFRp);
                arrayListELbhX59K.add(th2);
                uYRSwDm(arrayListELbhX59K);
                return;
            }
            if (objZDWsfFRp instanceof ArrayList) {
                ((ArrayList) objZDWsfFRp).add(th2);
                return;
            }
            throw new IllegalStateException(("State is " + objZDWsfFRp).toString());
        }

        @Override // kotlinx.coroutines.HUwff
        public boolean isActive() {
            return ivfTYNl() == null;
        }

        public final Throwable ivfTYNl() {
            return (Throwable) gmzPK.get(this);
        }

        public final List q1ORKN(Throwable th2) {
            ArrayList arrayListELbhX59K;
            Object objZDWsfFRp = zDWsfFRp();
            if (objZDWsfFRp == null) {
                arrayListELbhX59K = eLbhX59K();
            } else if (objZDWsfFRp instanceof Throwable) {
                ArrayList arrayListELbhX59K2 = eLbhX59K();
                arrayListELbhX59K2.add(objZDWsfFRp);
                arrayListELbhX59K = arrayListELbhX59K2;
            } else {
                if (!(objZDWsfFRp instanceof ArrayList)) {
                    throw new IllegalStateException(("State is " + objZDWsfFRp).toString());
                }
                arrayListELbhX59K = (ArrayList) objZDWsfFRp;
            }
            Throwable thIvfTYNl = ivfTYNl();
            if (thIvfTYNl != null) {
                arrayListELbhX59K.add(0, thIvfTYNl);
            }
            if (th2 != null && !Intrinsics.areEqual(th2, thIvfTYNl)) {
                arrayListELbhX59K.add(th2);
            }
            uYRSwDm(EfnyevO.ivfTYNl);
            return arrayListELbhX59K;
        }

        public final boolean qLLw0g() {
            return zDWsfFRp() == EfnyevO.ivfTYNl;
        }

        public final boolean rjljd6i() {
            return ivfTYNl() != null;
        }

        public String toString() {
            return "Finishing[cancelling=" + rjljd6i() + ", completing=" + zPJpxWz() + ", rootCause=" + ivfTYNl() + ", exceptions=" + zDWsfFRp() + ", list=" + aXYSYCVY() + ']';
        }

        public final void uTIfLNK0(boolean z10) {
            vo5p9AUA.set(this, z10 ? 1 : 0);
        }

        public final void uYRSwDm(Object obj) {
            zYD7SXW6.set(this, obj);
        }

        public final void yxejkub(Throwable th2) {
            gmzPK.set(this, th2);
        }

        public final Object zDWsfFRp() {
            return zYD7SXW6.get(this);
        }

        public final boolean zPJpxWz() {
            return vo5p9AUA.get(this) == 1;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public /* synthetic */ class W7Cnq5 extends FunctionReferenceImpl implements Function3 {
        public static final W7Cnq5 INSTANCE = new W7Cnq5();

        public W7Cnq5() {
            super(3, GJpNs6.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((GJpNs6) obj, (kotlinx.coroutines.selects.Lx1jI) obj2, obj3);
            return Unit.INSTANCE;
        }

        public final void invoke(GJpNs6 gJpNs6, kotlinx.coroutines.selects.Lx1jI lx1jI, Object obj) {
            gJpNs6.jwHWK(lx1jI, obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class XbU7b extends RestrictedSuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            XbU7b xbU7b = GJpNs6.this.new XbU7b(continuation);
            xbU7b.L$0 = obj;
            return xbU7b;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0069  */
        /* JADX WARN: Code duplicated, block: B:24:0x006d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x006b -> B:27:0x0081). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007e -> B:27:0x0081). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2a
                if (r1 == r3) goto L26
                if (r1 != r2) goto L1e
                java.lang.Object r1 = r5.L$2
                ib.Gyx10a r1 = (p257ib.Gyx10a) r1
                java.lang.Object r3 = r5.L$1
                ib.VI3TfJlk r3 = (p257ib.VI3TfJlk) r3
                java.lang.Object r4 = r5.L$0
                kotlin.sequences.SequenceScope r4 = (kotlin.sequences.SequenceScope) r4
                kotlin.ResultKt.throwOnFailure(r6)
                goto L81
            L1e:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L26:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L86
            L2a:
                kotlin.ResultKt.throwOnFailure(r6)
                java.lang.Object r6 = r5.L$0
                kotlin.sequences.SequenceScope r6 = (kotlin.sequences.SequenceScope) r6
                kotlinx.coroutines.GJpNs6 r1 = kotlinx.coroutines.GJpNs6.this
                java.lang.Object r1 = r1.yRhi0ouT()
                boolean r4 = r1 instanceof kotlinx.coroutines.Jg4Z0Io9
                if (r4 == 0) goto L48
                kotlinx.coroutines.Jg4Z0Io9 r1 = (kotlinx.coroutines.Jg4Z0Io9) r1
                kotlinx.coroutines.XR9Xco r1 = r1.xINpNt2d
                r5.label = r3
                java.lang.Object r6 = r6.yield(r1, r5)
                if (r6 != r0) goto L86
                goto L80
            L48:
                boolean r3 = r1 instanceof kotlinx.coroutines.HUwff
                if (r3 == 0) goto L86
                kotlinx.coroutines.HUwff r1 = (kotlinx.coroutines.HUwff) r1
                kotlinx.coroutines.XaeRKn r1 = r1.aXYSYCVY()
                if (r1 == 0) goto L86
                java.lang.Object r3 = r1.zPJpxWz()
                java.lang.String r4 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r4)
                ib.Gyx10a r3 = (p257ib.Gyx10a) r3
                r4 = r3
                r3 = r1
                r1 = r4
                r4 = r6
            L63:
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
                if (r6 != 0) goto L86
                boolean r6 = r1 instanceof kotlinx.coroutines.Jg4Z0Io9
                if (r6 == 0) goto L81
                r6 = r1
                kotlinx.coroutines.Jg4Z0Io9 r6 = (kotlinx.coroutines.Jg4Z0Io9) r6
                kotlinx.coroutines.XR9Xco r6 = r6.xINpNt2d
                r5.L$0 = r4
                r5.L$1 = r3
                r5.L$2 = r1
                r5.label = r2
                java.lang.Object r6 = r4.yield(r6, r5)
                if (r6 != r0) goto L81
            L80:
                return r0
            L81:
                ib.Gyx10a r1 = r1.qLLw0g()
                goto L63
            L86:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.GJpNs6.XbU7b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SequenceScope<? super IDClkQ0> sequenceScope, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public GJpNs6(boolean z10) {
        this._state$volatile = z10 ? EfnyevO.dUI84 : EfnyevO.osx7Pl0E;
    }

    public static /* synthetic */ CancellationException sxIF4R1(GJpNs6 gJpNs6, Throwable th2, String str, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if ((i10 & 1) != 0) {
            str = null;
        }
        return gJpNs6.tV9jQB5(th2, str);
    }

    public final boolean aB0u11(Object obj) {
        Object objJQ1un5PA;
        do {
            objJQ1un5PA = jQ1un5PA(yRhi0ouT(), obj);
            if (objJQ1un5PA == EfnyevO.eszJ2B0a) {
                return false;
            }
            if (objJQ1un5PA == EfnyevO.aXYSYCVY) {
                return true;
            }
        } while (objJQ1un5PA == EfnyevO.eLbhX59K);
        fIz14cTt(objJQ1un5PA);
        return true;
    }

    public final void aNB31q(Throwable th2, List list) {
        if (list.size() <= 1) {
            return;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(list.size()));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Throwable th3 = (Throwable) it2.next();
            if (th3 != th2 && th3 != th2 && !(th3 instanceof CancellationException) && setNewSetFromMap.add(th3)) {
                ExceptionsKt.addSuppressed(th2, th3);
            }
        }
    }

    public final JmXmcSi ajI4U() {
        return (JmXmcSi) vo5p9AUA.get(this);
    }

    public boolean akPTh9t(Throwable th2) {
        if (th2 instanceof CancellationException) {
            return true;
        }
        return yiLiUsMh(th2) && gbFHS2();
    }

    public final IJQvNt asrpyB(boolean z10, HTDmd hTDmd) {
        boolean z11;
        boolean zELbhX59K;
        hTDmd.sMxPLer(this);
        while (true) {
            Object objYRhi0ouT = yRhi0ouT();
            z11 = true;
            if (!(objYRhi0ouT instanceof FtRxP0tp)) {
                if (!(objYRhi0ouT instanceof HUwff)) {
                    z11 = false;
                    break;
                }
                HUwff hUwff = (HUwff) objYRhi0ouT;
                XaeRKn xaeRKnAXYSYCVY = hUwff.aXYSYCVY();
                if (xaeRKnAXYSYCVY == null) {
                    Intrinsics.checkNotNull(objYRhi0ouT, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    bJd1xA((HTDmd) objYRhi0ouT);
                } else {
                    if (hTDmd.n84TFkA9()) {
                        RFQ3AA8 rfq3aa8 = hUwff instanceof RFQ3AA8 ? (RFQ3AA8) hUwff : null;
                        Throwable thIvfTYNl = rfq3aa8 != null ? rfq3aa8.ivfTYNl() : null;
                        if (thIvfTYNl != null) {
                            if (z10) {
                                hTDmd.bsO5Vo(thIvfTYNl);
                            }
                            return CadWAic.njNibPNp;
                        }
                        zELbhX59K = xaeRKnAXYSYCVY.eLbhX59K(hTDmd, 5);
                    } else {
                        zELbhX59K = xaeRKnAXYSYCVY.eLbhX59K(hTDmd, 1);
                    }
                    if (zELbhX59K) {
                        break;
                    }
                }
            } else {
                FtRxP0tp ftRxP0tp = (FtRxP0tp) objYRhi0ouT;
                if (!ftRxP0tp.isActive()) {
                    cSo0B(ftRxP0tp);
                } else if (androidx.concurrent.futures.AAnYcst.eszJ2B0a(njNibPNp, this, objYRhi0ouT, hTDmd)) {
                    break;
                }
            }
        }
        if (z11) {
            return hTDmd;
        }
        if (z10) {
            Object objYRhi0ouT2 = yRhi0ouT();
            AliKj1I aliKj1I = objYRhi0ouT2 instanceof AliKj1I ? (AliKj1I) objYRhi0ouT2 : null;
            hTDmd.bsO5Vo(aliKj1I != null ? aliKj1I.eszJ2B0a : null);
        }
        return CadWAic.njNibPNp;
    }

    public final void ax4dV(IDClkQ0 iDClkQ0) {
        if (iDClkQ0 == null) {
            pwNLHN6(CadWAic.njNibPNp);
            return;
        }
        iDClkQ0.start();
        JmXmcSi jmXmcSiBsO5Vo = iDClkQ0.bsO5Vo(this);
        pwNLHN6(jmXmcSiBsO5Vo);
        if (yxejkub()) {
            jmXmcSiBsO5Vo.dispose();
            pwNLHN6(CadWAic.njNibPNp);
        }
    }

    public final void bJd1xA(HTDmd hTDmd) {
        hTDmd.ivfTYNl(new XaeRKn());
        androidx.concurrent.futures.AAnYcst.eszJ2B0a(njNibPNp, this, hTDmd, hTDmd.qLLw0g());
    }

    public final Object baBvqf() throws Throwable {
        Object objYRhi0ouT = yRhi0ouT();
        if (objYRhi0ouT instanceof HUwff) {
            throw new IllegalStateException("This job has not completed yet");
        }
        if (objYRhi0ouT instanceof AliKj1I) {
            throw ((AliKj1I) objYRhi0ouT).eszJ2B0a;
        }
        return EfnyevO.oZ7qYn(objYRhi0ouT);
    }

    @Override // kotlinx.coroutines.IDClkQ0
    public final JmXmcSi bsO5Vo(XR9Xco xR9Xco) {
        Jg4Z0Io9 jg4Z0Io9 = new Jg4Z0Io9(xR9Xco);
        jg4Z0Io9.sMxPLer(this);
        while (true) {
            Object objYRhi0ouT = yRhi0ouT();
            if (objYRhi0ouT instanceof FtRxP0tp) {
                FtRxP0tp ftRxP0tp = (FtRxP0tp) objYRhi0ouT;
                if (!ftRxP0tp.isActive()) {
                    cSo0B(ftRxP0tp);
                } else if (androidx.concurrent.futures.AAnYcst.eszJ2B0a(njNibPNp, this, objYRhi0ouT, jg4Z0Io9)) {
                    return jg4Z0Io9;
                }
            } else {
                Throwable thIvfTYNl = null;
                if (!(objYRhi0ouT instanceof HUwff)) {
                    Object objYRhi0ouT2 = yRhi0ouT();
                    AliKj1I aliKj1I = objYRhi0ouT2 instanceof AliKj1I ? (AliKj1I) objYRhi0ouT2 : null;
                    jg4Z0Io9.bsO5Vo(aliKj1I != null ? aliKj1I.eszJ2B0a : null);
                    return CadWAic.njNibPNp;
                }
                XaeRKn xaeRKnAXYSYCVY = ((HUwff) objYRhi0ouT).aXYSYCVY();
                if (xaeRKnAXYSYCVY != null) {
                    if (!xaeRKnAXYSYCVY.eLbhX59K(jg4Z0Io9, 7)) {
                        boolean zELbhX59K = xaeRKnAXYSYCVY.eLbhX59K(jg4Z0Io9, 3);
                        Object objYRhi0ouT3 = yRhi0ouT();
                        if (objYRhi0ouT3 instanceof RFQ3AA8) {
                            thIvfTYNl = ((RFQ3AA8) objYRhi0ouT3).ivfTYNl();
                        } else {
                            AliKj1I aliKj1I2 = objYRhi0ouT3 instanceof AliKj1I ? (AliKj1I) objYRhi0ouT3 : null;
                            if (aliKj1I2 != null) {
                                thIvfTYNl = aliKj1I2.eszJ2B0a;
                            }
                        }
                        jg4Z0Io9.bsO5Vo(thIvfTYNl);
                        if (!zELbhX59K) {
                            return CadWAic.njNibPNp;
                        }
                    }
                    return jg4Z0Io9;
                }
                Intrinsics.checkNotNull(objYRhi0ouT, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                bJd1xA((HTDmd) objYRhi0ouT);
            }
        }
    }

    public void bzHsCEa(Throwable th2) throws Throwable {
        yiLiUsMh(th2);
    }

    public final Object cNOKsX(Continuation continuation) throws Throwable {
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        NUIvmoc.eszJ2B0a(vI3TfJlk, HUx1xD.rJCQt16(this, false, new Wl27nX2(vI3TfJlk), 1, null));
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSMxPLer : Unit.INSTANCE;
    }

    public final void cSo0B(FtRxP0tp ftRxP0tp) {
        XaeRKn xaeRKn = new XaeRKn();
        Object mcuso = xaeRKn;
        if (!ftRxP0tp.isActive()) {
            mcuso = new MCUSO(xaeRKn);
        }
        androidx.concurrent.futures.AAnYcst.eszJ2B0a(njNibPNp, this, ftRxP0tp, mcuso);
    }

    public boolean cn2fu() {
        return false;
    }

    @Override // kotlinx.coroutines.IDClkQ0
    public void dUI84(CancellationException cancellationException) throws Throwable {
        if (cancellationException == null) {
            cancellationException = new PI2oT3rO(wZvYQ(), null, this);
        }
        bzHsCEa(cancellationException);
    }

    public final Throwable dhljW(Object obj) {
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th2 = (Throwable) obj;
            return th2 == null ? new PI2oT3rO(wZvYQ(), null, this) : th2;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        return ((B7jyquGm) obj).z3luKc();
    }

    public IDClkQ0 e13FQ6() {
        JmXmcSi jmXmcSiAjI4U = ajI4U();
        if (jmXmcSiAjI4U != null) {
            return jmXmcSiAjI4U.getParent();
        }
        return null;
    }

    @Override // kotlinx.coroutines.IDClkQ0
    public final CancellationException eTQUrp() {
        Object objYRhi0ouT = yRhi0ouT();
        if (!(objYRhi0ouT instanceof RFQ3AA8)) {
            if (objYRhi0ouT instanceof HUwff) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (objYRhi0ouT instanceof AliKj1I) {
                return sxIF4R1(this, ((AliKj1I) objYRhi0ouT).eszJ2B0a, null, 1, null);
            }
            return new PI2oT3rO(FsJiNjAN.eszJ2B0a(this) + " has completed normally", null, this);
        }
        Throwable thIvfTYNl = ((RFQ3AA8) objYRhi0ouT).ivfTYNl();
        if (thIvfTYNl != null) {
            CancellationException cancellationExceptionTV9jQB5 = tV9jQB5(thIvfTYNl, FsJiNjAN.eszJ2B0a(this) + " is cancelling");
            if (cancellationExceptionTV9jQB5 != null) {
                return cancellationExceptionTV9jQB5;
            }
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    public final boolean elpzZmY(HUwff hUwff, Object obj) throws Throwable {
        if (!androidx.concurrent.futures.AAnYcst.eszJ2B0a(njNibPNp, this, hUwff, EfnyevO.dUI84(obj))) {
            return false;
        }
        r5PETn(null);
        pfHToxF(obj);
        oqgjooY(hUwff, obj);
        return true;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public Object fold(Object obj, Function2 function2) {
        return IDClkQ0.MY3jR.aXYSYCVY(this, obj, function2);
    }

    public final Object gGesuy64(Object obj, Object obj2) throws Throwable {
        if (obj2 instanceof AliKj1I) {
            throw ((AliKj1I) obj2).eszJ2B0a;
        }
        return obj2;
    }

    public boolean gbFHS2() {
        return true;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext.Element get(CoroutineContext.Key key) {
        return IDClkQ0.MY3jR.eLbhX59K(this, key);
    }

    @Override // kotlinx.coroutines.IDClkQ0
    public final Sequence getChildren() {
        return SequencesKt.sequence(new XbU7b(null));
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public final CoroutineContext.Key getKey() {
        return IDClkQ0.eTQUrp;
    }

    public final int h50zL1N(Object obj) {
        if (obj instanceof FtRxP0tp) {
            if (((FtRxP0tp) obj).isActive()) {
                return 0;
            }
            if (!androidx.concurrent.futures.AAnYcst.eszJ2B0a(njNibPNp, this, obj, EfnyevO.dUI84)) {
                return -1;
            }
            o2Yc6s8();
            return 1;
        }
        if (!(obj instanceof MCUSO)) {
            return 0;
        }
        if (!androidx.concurrent.futures.AAnYcst.eszJ2B0a(njNibPNp, this, obj, ((MCUSO) obj).aXYSYCVY())) {
            return -1;
        }
        o2Yc6s8();
        return 1;
    }

    public final String hFmLjv() {
        return pv6OM() + '{' + xAepMXB(yRhi0ouT()) + '}';
    }

    public final boolean hOK23P5(Throwable th2) {
        return yiLiUsMh(th2);
    }

    public final void htsFy(RFQ3AA8 rfq3aa8, Jg4Z0Io9 jg4Z0Io9, Object obj) {
        Jg4Z0Io9 jg4Z0Io9NZaGFW = nZaGFW(jg4Z0Io9);
        if (jg4Z0Io9NZaGFW == null || !pjLCAo(rfq3aa8, jg4Z0Io9NZaGFW, obj)) {
            rfq3aa8.aXYSYCVY().osx7Pl0E(2);
            Jg4Z0Io9 jg4Z0Io9NZaGFW2 = nZaGFW(jg4Z0Io9);
            if (jg4Z0Io9NZaGFW2 == null || !pjLCAo(rfq3aa8, jg4Z0Io9NZaGFW2, obj)) {
                fIz14cTt(pXVfQS(rfq3aa8, obj));
            }
        }
    }

    @Override // kotlinx.coroutines.IDClkQ0
    public boolean isActive() {
        Object objYRhi0ouT = yRhi0ouT();
        return (objYRhi0ouT instanceof HUwff) && ((HUwff) objYRhi0ouT).isActive();
    }

    @Override // kotlinx.coroutines.IDClkQ0
    public final boolean isCancelled() {
        Object objYRhi0ouT = yRhi0ouT();
        if (objYRhi0ouT instanceof AliKj1I) {
            return true;
        }
        return (objYRhi0ouT instanceof RFQ3AA8) && ((RFQ3AA8) objYRhi0ouT).rjljd6i();
    }

    public final Object jNLC3lHE(Object obj) {
        Object objJQ1un5PA;
        do {
            Object objYRhi0ouT = yRhi0ouT();
            if (!(objYRhi0ouT instanceof HUwff) || ((objYRhi0ouT instanceof RFQ3AA8) && ((RFQ3AA8) objYRhi0ouT).zPJpxWz())) {
                return EfnyevO.eszJ2B0a;
            }
            objJQ1un5PA = jQ1un5PA(objYRhi0ouT, new AliKj1I(dhljW(obj), false, 2, null));
        } while (objJQ1un5PA == EfnyevO.eLbhX59K);
        return objJQ1un5PA;
    }

    public final Object jQ1un5PA(Object obj, Object obj2) {
        if (!(obj instanceof HUwff)) {
            return EfnyevO.eszJ2B0a;
        }
        if ((!(obj instanceof FtRxP0tp) && !(obj instanceof HTDmd)) || (obj instanceof Jg4Z0Io9) || (obj2 instanceof AliKj1I)) {
            return k85yoboL((HUwff) obj, obj2);
        }
        return elpzZmY((HUwff) obj, obj2) ? obj2 : EfnyevO.eLbhX59K;
    }

    public final void jwHWK(kotlinx.coroutines.selects.Lx1jI lx1jI, Object obj) {
        Object objYRhi0ouT;
        do {
            objYRhi0ouT = yRhi0ouT();
            if (!(objYRhi0ouT instanceof HUwff)) {
                if (!(objYRhi0ouT instanceof AliKj1I)) {
                    objYRhi0ouT = EfnyevO.oZ7qYn(objYRhi0ouT);
                }
                lx1jI.eLbhX59K(objYRhi0ouT);
                return;
            }
        } while (h50zL1N(objYRhi0ouT) < 0);
        lx1jI.zDWsfFRp(HUx1xD.rJCQt16(this, false, new LNd998w(lx1jI), 1, null));
    }

    public boolean k1RnCK1W() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public final Object k85yoboL(HUwff hUwff, Object obj) throws Throwable {
        XaeRKn xaeRKnQCP0O = qCP0O(hUwff);
        if (xaeRKnQCP0O == null) {
            return EfnyevO.eLbhX59K;
        }
        RFQ3AA8 rfq3aa8 = hUwff instanceof RFQ3AA8 ? (RFQ3AA8) hUwff : null;
        if (rfq3aa8 == null) {
            rfq3aa8 = new RFQ3AA8(xaeRKnQCP0O, false, null);
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        synchronized (rfq3aa8) {
            if (rfq3aa8.zPJpxWz()) {
                return EfnyevO.eszJ2B0a;
            }
            rfq3aa8.uTIfLNK0(true);
            if (rfq3aa8 != hUwff && !androidx.concurrent.futures.AAnYcst.eszJ2B0a(njNibPNp, this, hUwff, rfq3aa8)) {
                return EfnyevO.eLbhX59K;
            }
            boolean zRjljd6i = rfq3aa8.rjljd6i();
            AliKj1I aliKj1I = obj instanceof AliKj1I ? (AliKj1I) obj : null;
            if (aliKj1I != null) {
                rfq3aa8.eszJ2B0a(aliKj1I.eszJ2B0a);
            }
            ?? IvfTYNl = zRjljd6i ? 0 : rfq3aa8.ivfTYNl();
            objectRef.element = IvfTYNl;
            Unit unit = Unit.INSTANCE;
            if (IvfTYNl != 0) {
                rE2D9ww(xaeRKnQCP0O, IvfTYNl);
            }
            Jg4Z0Io9 jg4Z0Io9NZaGFW = nZaGFW(xaeRKnQCP0O);
            if (jg4Z0Io9NZaGFW != null && pjLCAo(rfq3aa8, jg4Z0Io9NZaGFW, obj)) {
                return EfnyevO.aXYSYCVY;
            }
            xaeRKnQCP0O.osx7Pl0E(2);
            Jg4Z0Io9 jg4Z0Io9NZaGFW2 = nZaGFW(xaeRKnQCP0O);
            return (jg4Z0Io9NZaGFW2 == null || !pjLCAo(rfq3aa8, jg4Z0Io9NZaGFW2, obj)) ? pXVfQS(rfq3aa8, obj) : EfnyevO.aXYSYCVY;
        }
    }

    public final boolean kOOHmYh(Throwable th2) {
        if (k1RnCK1W()) {
            return true;
        }
        boolean z10 = th2 instanceof CancellationException;
        JmXmcSi jmXmcSiAjI4U = ajI4U();
        if (jmXmcSiAjI4U == null || jmXmcSiAjI4U == CadWAic.njNibPNp) {
            return z10;
        }
        return jmXmcSiAjI4U.eszJ2B0a(th2) || z10;
    }

    public final Object m7KrVcu(Continuation continuation) throws Throwable {
        MY3jR mY3jR = new MY3jR(IntrinsicsKt.intercepted(continuation), this);
        mY3jR.z3luKc();
        NUIvmoc.eszJ2B0a(mY3jR, HUx1xD.rJCQt16(this, false, new IGWlX(mY3jR), 1, null));
        Object objSMxPLer = mY3jR.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    @Override // kotlinx.coroutines.IDClkQ0
    public final IJQvNt mK94T(boolean z10, boolean z11, Function1 function1) {
        return asrpyB(z11, z10 ? new CpUzy(function1) : new IvVqPzQ(function1));
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.Key key) {
        return IDClkQ0.MY3jR.ivfTYNl(this, key);
    }

    public final Jg4Z0Io9 nZaGFW(p257ib.Gyx10a gyx10a) {
        while (gyx10a.mTWLV()) {
            gyx10a = gyx10a.q1ORKN();
        }
        while (true) {
            gyx10a = gyx10a.qLLw0g();
            if (!gyx10a.mTWLV()) {
                if (gyx10a instanceof Jg4Z0Io9) {
                    return (Jg4Z0Io9) gyx10a;
                }
                if (gyx10a instanceof XaeRKn) {
                    return null;
                }
            }
        }
    }

    public final Throwable oFBLnx7(RFQ3AA8 rfq3aa8, List list) {
        Object next;
        Object obj = null;
        if (list.isEmpty()) {
            if (rfq3aa8.rjljd6i()) {
                return new PI2oT3rO(wZvYQ(), null, this);
            }
            return null;
        }
        List list2 = list;
        Iterator it2 = list2.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (((Throwable) next) instanceof CancellationException);
        Throwable th2 = (Throwable) next;
        if (th2 != null) {
            return th2;
        }
        Throwable th3 = (Throwable) list.get(0);
        if (th3 instanceof LV4CzgpJ) {
            for (Object obj2 : list2) {
                Throwable th4 = (Throwable) obj2;
                if (th4 != th3 && (th4 instanceof LV4CzgpJ)) {
                    obj = obj2;
                    break;
                }
            }
            Throwable th5 = (Throwable) obj;
            if (th5 != null) {
                return th5;
            }
        }
        return th3;
    }

    public final void oG3PNj(XaeRKn xaeRKn, Throwable th2) throws Throwable {
        xaeRKn.osx7Pl0E(1);
        Object objZPJpxWz = xaeRKn.zPJpxWz();
        Intrinsics.checkNotNull(objZPJpxWz, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        ItX6BnZf itX6BnZf = null;
        for (p257ib.Gyx10a gyx10aQLLw0g = (p257ib.Gyx10a) objZPJpxWz; !Intrinsics.areEqual(gyx10aQLLw0g, xaeRKn); gyx10aQLLw0g = gyx10aQLLw0g.qLLw0g()) {
            if (gyx10aQLLw0g instanceof HTDmd) {
                try {
                    ((HTDmd) gyx10aQLLw0g).bsO5Vo(th2);
                } catch (Throwable th3) {
                    if (itX6BnZf != null) {
                        ExceptionsKt.addSuppressed(itX6BnZf, th3);
                    } else {
                        itX6BnZf = new ItX6BnZf("Exception in completion handler " + gyx10aQLLw0g + " for " + this, th3);
                        Unit unit = Unit.INSTANCE;
                    }
                }
            }
        }
        if (itX6BnZf != null) {
            zgyCN88q(itX6BnZf);
        }
    }

    public final void oZuW0(kotlinx.coroutines.selects.Lx1jI lx1jI, Object obj) {
        if (pIeOLUO0()) {
            lx1jI.zDWsfFRp(HUx1xD.rJCQt16(this, false, new N1vNRFSd(lx1jI), 1, null));
        } else {
            lx1jI.eLbhX59K(Unit.INSTANCE);
        }
    }

    public final void oqgjooY(HUwff hUwff, Object obj) throws Throwable {
        JmXmcSi jmXmcSiAjI4U = ajI4U();
        if (jmXmcSiAjI4U != null) {
            jmXmcSiAjI4U.dispose();
            pwNLHN6(CadWAic.njNibPNp);
        }
        AliKj1I aliKj1I = obj instanceof AliKj1I ? (AliKj1I) obj : null;
        Throwable th2 = aliKj1I != null ? aliKj1I.eszJ2B0a : null;
        if (!(hUwff instanceof HTDmd)) {
            XaeRKn xaeRKnAXYSYCVY = hUwff.aXYSYCVY();
            if (xaeRKnAXYSYCVY != null) {
                oG3PNj(xaeRKnAXYSYCVY, th2);
                return;
            }
            return;
        }
        try {
            ((HTDmd) hUwff).bsO5Vo(th2);
        } catch (Throwable th3) {
            zgyCN88q(new ItX6BnZf("Exception in completion handler " + hUwff + " for " + this, th3));
        }
    }

    public boolean pGHyP(Throwable th2) {
        return false;
    }

    public final boolean pIeOLUO0() {
        Object objYRhi0ouT;
        do {
            objYRhi0ouT = yRhi0ouT();
            if (!(objYRhi0ouT instanceof HUwff)) {
                return false;
            }
        } while (h50zL1N(objYRhi0ouT) < 0);
        return true;
    }

    public final Object pXVfQS(RFQ3AA8 rfq3aa8, Object obj) throws Throwable {
        boolean zRjljd6i;
        Throwable thOFBLnx7;
        AliKj1I aliKj1I = obj instanceof AliKj1I ? (AliKj1I) obj : null;
        Throwable th2 = aliKj1I != null ? aliKj1I.eszJ2B0a : null;
        synchronized (rfq3aa8) {
            zRjljd6i = rfq3aa8.rjljd6i();
            List listQ1ORKN = rfq3aa8.q1ORKN(th2);
            thOFBLnx7 = oFBLnx7(rfq3aa8, listQ1ORKN);
            if (thOFBLnx7 != null) {
                aNB31q(thOFBLnx7, listQ1ORKN);
            }
        }
        if (thOFBLnx7 != null && thOFBLnx7 != th2) {
            obj = new AliKj1I(thOFBLnx7, false, 2, null);
        }
        if (thOFBLnx7 != null && (kOOHmYh(thOFBLnx7) || pGHyP(thOFBLnx7))) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            ((AliKj1I) obj).eLbhX59K();
        }
        if (!zRjljd6i) {
            r5PETn(thOFBLnx7);
        }
        pfHToxF(obj);
        androidx.concurrent.futures.AAnYcst.eszJ2B0a(njNibPNp, this, rfq3aa8, EfnyevO.dUI84(obj));
        oqgjooY(rfq3aa8, obj);
        return obj;
    }

    public final boolean pjLCAo(RFQ3AA8 rfq3aa8, Jg4Z0Io9 jg4Z0Io9, Object obj) {
        while (FtzTzIH2.mTWLV(jg4Z0Io9.xINpNt2d, false, new AAnYcst(this, rfq3aa8, jg4Z0Io9, obj)) == CadWAic.njNibPNp) {
            jg4Z0Io9 = nZaGFW(jg4Z0Io9);
            if (jg4Z0Io9 == null) {
                return false;
            }
        }
        return true;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext coroutineContext) {
        return IDClkQ0.MY3jR.osx7Pl0E(this, coroutineContext);
    }

    public String pv6OM() {
        return FsJiNjAN.eszJ2B0a(this);
    }

    public final void pwNLHN6(JmXmcSi jmXmcSi) {
        vo5p9AUA.set(this, jmXmcSi);
    }

    @Override // kotlinx.coroutines.IDClkQ0
    public final IJQvNt q1ORKN(Function1 function1) {
        return asrpyB(true, new IvVqPzQ(function1));
    }

    public final XaeRKn qCP0O(HUwff hUwff) {
        XaeRKn xaeRKnAXYSYCVY = hUwff.aXYSYCVY();
        if (xaeRKnAXYSYCVY != null) {
            return xaeRKnAXYSYCVY;
        }
        if (hUwff instanceof FtRxP0tp) {
            return new XaeRKn();
        }
        if (hUwff instanceof HTDmd) {
            bJd1xA((HTDmd) hUwff);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + hUwff).toString());
    }

    public final void rD35B(HTDmd hTDmd) {
        Object objYRhi0ouT;
        do {
            objYRhi0ouT = yRhi0ouT();
            if (!(objYRhi0ouT instanceof HTDmd)) {
                if (!(objYRhi0ouT instanceof HUwff) || ((HUwff) objYRhi0ouT).aXYSYCVY() == null) {
                    return;
                }
                hTDmd.rJCQt16();
                return;
            }
            if (objYRhi0ouT != hTDmd) {
                return;
            }
        } while (!androidx.concurrent.futures.AAnYcst.eszJ2B0a(njNibPNp, this, objYRhi0ouT, EfnyevO.dUI84));
    }

    public final void rE2D9ww(XaeRKn xaeRKn, Throwable th2) throws Throwable {
        r5PETn(th2);
        xaeRKn.osx7Pl0E(4);
        Object objZPJpxWz = xaeRKn.zPJpxWz();
        Intrinsics.checkNotNull(objZPJpxWz, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        ItX6BnZf itX6BnZf = null;
        for (p257ib.Gyx10a gyx10aQLLw0g = (p257ib.Gyx10a) objZPJpxWz; !Intrinsics.areEqual(gyx10aQLLw0g, xaeRKn); gyx10aQLLw0g = gyx10aQLLw0g.qLLw0g()) {
            if ((gyx10aQLLw0g instanceof HTDmd) && ((HTDmd) gyx10aQLLw0g).n84TFkA9()) {
                try {
                    ((HTDmd) gyx10aQLLw0g).bsO5Vo(th2);
                } catch (Throwable th3) {
                    if (itX6BnZf != null) {
                        ExceptionsKt.addSuppressed(itX6BnZf, th3);
                    } else {
                        itX6BnZf = new ItX6BnZf("Exception in completion handler " + gyx10aQLLw0g + " for " + this, th3);
                        Unit unit = Unit.INSTANCE;
                    }
                }
            }
        }
        if (itX6BnZf != null) {
            zgyCN88q(itX6BnZf);
        }
        kOOHmYh(th2);
    }

    @Override // kotlinx.coroutines.IDClkQ0
    public final Object rrOpSI(Continuation continuation) throws Throwable {
        if (pIeOLUO0()) {
            Object objCNOKsX = cNOKsX(continuation);
            return objCNOKsX == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCNOKsX : Unit.INSTANCE;
        }
        FtzTzIH2.uTIfLNK0(continuation.get$context());
        return Unit.INSTANCE;
    }

    @Override // kotlinx.coroutines.IDClkQ0
    public final kotlinx.coroutines.selects.N1vNRFSd rtsRj() {
        HicDZW hicDZW = HicDZW.INSTANCE;
        Intrinsics.checkNotNull(hicDZW, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        return new kotlinx.coroutines.selects.XbU7b(this, (Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(hicDZW, 3), null, 4, null);
    }

    public final boolean rxiMtKDl(HUwff hUwff, Throwable th2) throws Throwable {
        XaeRKn xaeRKnQCP0O = qCP0O(hUwff);
        if (xaeRKnQCP0O == null) {
            return false;
        }
        if (!androidx.concurrent.futures.AAnYcst.eszJ2B0a(njNibPNp, this, hUwff, new RFQ3AA8(xaeRKnQCP0O, false, th2))) {
            return false;
        }
        rE2D9ww(xaeRKnQCP0O, th2);
        return true;
    }

    public final Object sVizei(Continuation continuation) throws Throwable {
        Object objYRhi0ouT;
        do {
            objYRhi0ouT = yRhi0ouT();
            if (!(objYRhi0ouT instanceof HUwff)) {
                if (objYRhi0ouT instanceof AliKj1I) {
                    throw ((AliKj1I) objYRhi0ouT).eszJ2B0a;
                }
                return EfnyevO.oZ7qYn(objYRhi0ouT);
            }
        } while (h50zL1N(objYRhi0ouT) < 0);
        return m7KrVcu(continuation);
    }

    public final Object sgCXktTD(Object obj) {
        Object objJQ1un5PA;
        do {
            objJQ1un5PA = jQ1un5PA(yRhi0ouT(), obj);
            if (objJQ1un5PA == EfnyevO.eszJ2B0a) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + obj, zlPyDfl(obj));
            }
        } while (objJQ1un5PA == EfnyevO.eLbhX59K);
        return objJQ1un5PA;
    }

    @Override // kotlinx.coroutines.IDClkQ0
    public final boolean start() {
        int iH50zL1N;
        do {
            iH50zL1N = h50zL1N(yRhi0ouT());
            if (iH50zL1N == 0) {
                return false;
            }
        } while (iH50zL1N != 1);
        return true;
    }

    public final kotlinx.coroutines.selects.W7Cnq5 supclA() {
        W7Cnq5 w7Cnq5 = W7Cnq5.INSTANCE;
        Intrinsics.checkNotNull(w7Cnq5, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        Function3 function3 = (Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(w7Cnq5, 3);
        GU39Hcg gU39Hcg = GU39Hcg.INSTANCE;
        Intrinsics.checkNotNull(gU39Hcg, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        return new kotlinx.coroutines.selects.GU39Hcg(this, function3, (Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(gU39Hcg, 3), null, 8, null);
    }

    public final CancellationException tV9jQB5(Throwable th2, String str) {
        CancellationException pI2oT3rO = th2 instanceof CancellationException ? (CancellationException) th2 : null;
        if (pI2oT3rO == null) {
            if (str == null) {
                str = wZvYQ();
            }
            pI2oT3rO = new PI2oT3rO(str, th2, this);
        }
        return pI2oT3rO;
    }

    public String toString() {
        return hFmLjv() + '@' + FsJiNjAN.aXYSYCVY(this);
    }

    public final Object u4hrVG5i(Object obj) throws Throwable {
        Throwable thDhljW = null;
        while (true) {
            Object objYRhi0ouT = yRhi0ouT();
            if (objYRhi0ouT instanceof RFQ3AA8) {
                synchronized (objYRhi0ouT) {
                    if (((RFQ3AA8) objYRhi0ouT).qLLw0g()) {
                        return EfnyevO.zDWsfFRp;
                    }
                    boolean zRjljd6i = ((RFQ3AA8) objYRhi0ouT).rjljd6i();
                    if (obj != null || !zRjljd6i) {
                        if (thDhljW == null) {
                            thDhljW = dhljW(obj);
                        }
                        ((RFQ3AA8) objYRhi0ouT).eszJ2B0a(thDhljW);
                    }
                    Throwable thIvfTYNl = zRjljd6i ? null : ((RFQ3AA8) objYRhi0ouT).ivfTYNl();
                    if (thIvfTYNl != null) {
                        rE2D9ww(((RFQ3AA8) objYRhi0ouT).aXYSYCVY(), thIvfTYNl);
                    }
                    return EfnyevO.eszJ2B0a;
                }
            }
            if (!(objYRhi0ouT instanceof HUwff)) {
                return EfnyevO.zDWsfFRp;
            }
            if (thDhljW == null) {
                thDhljW = dhljW(obj);
            }
            HUwff hUwff = (HUwff) objYRhi0ouT;
            if (!hUwff.isActive()) {
                Object objJQ1un5PA = jQ1un5PA(objYRhi0ouT, new AliKj1I(thDhljW, false, 2, null));
                if (objJQ1un5PA == EfnyevO.eszJ2B0a) {
                    throw new IllegalStateException(("Cannot happen in " + objYRhi0ouT).toString());
                }
                if (objJQ1un5PA != EfnyevO.eLbhX59K) {
                    return objJQ1un5PA;
                }
            } else if (rxiMtKDl(hUwff, thDhljW)) {
                return EfnyevO.eszJ2B0a;
            }
        }
    }

    public String wZvYQ() {
        return "Job was cancelled";
    }

    public final Object yRhi0ouT() {
        return njNibPNp.get(this);
    }

    public final boolean yiLiUsMh(Object obj) throws Throwable {
        Object objU4hrVG5i = EfnyevO.eszJ2B0a;
        if (cn2fu() && (objU4hrVG5i = jNLC3lHE(obj)) == EfnyevO.aXYSYCVY) {
            return true;
        }
        if (objU4hrVG5i == EfnyevO.eszJ2B0a) {
            objU4hrVG5i = u4hrVG5i(obj);
        }
        if (objU4hrVG5i == EfnyevO.eszJ2B0a || objU4hrVG5i == EfnyevO.aXYSYCVY) {
            return true;
        }
        if (objU4hrVG5i == EfnyevO.zDWsfFRp) {
            return false;
        }
        fIz14cTt(objU4hrVG5i);
        return true;
    }

    @Override // kotlinx.coroutines.IDClkQ0
    public final boolean yxejkub() {
        return !(yRhi0ouT() instanceof HUwff);
    }

    @Override // kotlinx.coroutines.B7jyquGm
    public CancellationException z3luKc() {
        Throwable thIvfTYNl;
        Object objYRhi0ouT = yRhi0ouT();
        if (objYRhi0ouT instanceof RFQ3AA8) {
            thIvfTYNl = ((RFQ3AA8) objYRhi0ouT).ivfTYNl();
        } else if (objYRhi0ouT instanceof AliKj1I) {
            thIvfTYNl = ((AliKj1I) objYRhi0ouT).eszJ2B0a;
        } else {
            if (objYRhi0ouT instanceof HUwff) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objYRhi0ouT).toString());
            }
            thIvfTYNl = null;
        }
        CancellationException cancellationException = thIvfTYNl instanceof CancellationException ? (CancellationException) thIvfTYNl : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        return new PI2oT3rO("Parent job is " + xAepMXB(objYRhi0ouT), thIvfTYNl, this);
    }

    @Override // kotlinx.coroutines.XR9Xco
    public final void zPJpxWz(B7jyquGm b7jyquGm) throws Throwable {
        yiLiUsMh(b7jyquGm);
    }

    public final Throwable zlPyDfl(Object obj) {
        AliKj1I aliKj1I = obj instanceof AliKj1I ? (AliKj1I) obj : null;
        if (aliKj1I != null) {
            return aliKj1I.eszJ2B0a;
        }
        return null;
    }

    public final String xAepMXB(Object obj) {
        boolean z10 = obj instanceof RFQ3AA8;
        String str = qYkcJkCHDCbfS.EzM;
        if (!z10) {
            if (obj instanceof HUwff) {
                return ((HUwff) obj).isActive() ? str : SDKConstants.GA_KEY_NEW;
            }
            return obj instanceof AliKj1I ? p497q7.SFMiYa.CST_MINIWIDGET_CANCELED : "Completed";
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
        if (rfq3aa8.rjljd6i()) {
            return "Cancelling";
        }
        return rfq3aa8.zPJpxWz() ? "Completing" : str;
    }

    public void o2Yc6s8() {
    }

    public void fIz14cTt(Object obj) {
    }

    public void pfHToxF(Object obj) {
    }

    public void r5PETn(Throwable th2) {
    }

    public void zgyCN88q(Throwable th2) throws Throwable {
        throw th2;
    }
}
