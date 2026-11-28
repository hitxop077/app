package net.one97.paytm.scannerV2.fastscan;

import android.graphics.Point;
import android.text.TextUtils;
import androidx.lifecycle.AfGFIA;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.FtzTzIH2;
import kotlinx.coroutines.HUx1xD;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.RNKsLmd;
import net.one97.paytm.scanner.fastscan.I1KGSb0S;
import net.one97.paytm.scanner.fastscan.LksRT6;
import net.one97.paytm.scanner.models.CameraAttribute;
import net.one97.paytm.scanner.models.QrData;
import net.one97.paytm.scanner.models.QrScanSessionLogger;
import net.one97.paytm.scanner.utils.Gyx10a;
import net.one97.paytm.scanner.utils.H8UuVVi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class Lx1jI implements D6.AAnYcst, R6.MY3jR {
    public volatile int aXYSYCVY;
    public final AfGFIA dUI84;
    public final AtomicReference eLbhX59K;
    public volatile int eszJ2B0a;
    public final AfGFIA ivfTYNl;
    public final QLaNltKD mTWLV;
    public AfGFIA oZ7qYn;
    public final AliKj1I osx7Pl0E;
    public boolean q1ORKN;
    public Long qLLw0g;
    public IDClkQ0 rJCQt16;
    public boolean rjljd6i;
    public String uTIfLNK0;
    public volatile boolean uYRSwDm;
    public volatile MY3jR yxejkub;
    public final AliKj1I zDWsfFRp;
    public long zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Lx1jI.this.rJCQt16(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        int label;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Lx1jI.this.new LNd998w(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
        
            if (r6.rJCQt16(r5) == r0) goto L15;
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
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r6)
                goto L37
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L2c
            L1e:
                kotlin.ResultKt.throwOnFailure(r6)
                r5.label = r3
                r3 = 100
                java.lang.Object r6 = kotlinx.coroutines.VX4rr.aXYSYCVY(r3, r5)
                if (r6 != r0) goto L2c
                goto L36
            L2c:
                net.one97.paytm.scannerV2.fastscan.Lx1jI r6 = net.one97.paytm.scannerV2.fastscan.Lx1jI.this
                r5.label = r2
                java.lang.Object r6 = net.one97.paytm.scannerV2.fastscan.Lx1jI.rjljd6i(r6, r5)
                if (r6 != r0) goto L37
            L36:
                return r0
            L37:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.scannerV2.fastscan.Lx1jI.LNd998w.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        INITIAL,
        SCANNED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isScanosaurScanner;
        final /* synthetic */ Function1<Am.MY3jR, Unit> $onGalleryQrFound;
        final /* synthetic */ J6.LNd998w $result;
        int label;
        final /* synthetic */ Lx1jI this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public N1vNRFSd(J6.LNd998w lNd998w, Lx1jI lx1jI, Function1<? super Am.MY3jR, Unit> function1, boolean z10, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$result = lNd998w;
            this.this$0 = lx1jI;
            this.$onGalleryQrFound = function1;
            this.$isScanosaurScanner = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new N1vNRFSd(this.$result, this.this$0, this.$onGalleryQrFound, this.$isScanosaurScanner, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List listAXYSYCVY = this.$result.aXYSYCVY();
            Lx1jI lx1jI = this.this$0;
            J6.LNd998w lNd998w = this.$result;
            Function1<Am.MY3jR, Unit> function1 = this.$onGalleryQrFound;
            boolean z10 = this.$isScanosaurScanner;
            Iterator it2 = listAXYSYCVY.iterator();
            while (it2.hasNext()) {
                I1KGSb0S i1KGSb0S = new I1KGSb0S(StringsKt.trim((CharSequence) ((J6.MY3jR) it2.next()).aXYSYCVY()).toString(), 1, 1, null, lx1jI.mTWLV(lNd998w.eszJ2B0a()), 8, null);
                i1KGSb0S.rJCQt16(z10);
                boolean z11 = true;
                if (lNd998w.aXYSYCVY().size() <= 1) {
                    z11 = false;
                }
                i1KGSb0S.uYRSwDm(z11);
                i1KGSb0S.uTIfLNK0(null);
                i1KGSb0S.q1ORKN(Boxing.boxFloat(p769zc.MY3jR.gmzPK.eszJ2B0a()));
                lx1jI.nyeBEo(i1KGSb0S, function1);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Lx1jI.this.rtsRj(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ I1KGSb0S $qrData;
        final /* synthetic */ String $triggerPoint;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(I1KGSb0S i1KGSb0S, String str, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$qrData = i1KGSb0S;
            this.$triggerPoint = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Lx1jI.this.new XbU7b(this.$qrData, this.$triggerPoint, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Object obj2 = Lx1jI.this.eLbhX59K.get();
            Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
            I1KGSb0S i1KGSb0S = this.$qrData;
            Lx1jI lx1jI = Lx1jI.this;
            String str = this.$triggerPoint;
            for (I1KGSb0S i1KGSb0S2 : (Iterable) obj2) {
                lx1jI.ceTXybVl(i1KGSb0S2, StringsKt.equals(i1KGSb0S.ivfTYNl(), i1KGSb0S2.ivfTYNl(), true), str);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public Lx1jI(AfGFIA operationLiveData) {
        Intrinsics.checkNotNullParameter(operationLiveData, "operationLiveData");
        kotlinx.coroutines.channels.MY3jR mY3jR = kotlinx.coroutines.channels.MY3jR.DROP_OLDEST;
        this.zDWsfFRp = RNKsLmd.aXYSYCVY(0, 1, mY3jR, 1, null);
        this.ivfTYNl = new AfGFIA();
        this.osx7Pl0E = RNKsLmd.aXYSYCVY(0, 1, mY3jR, 1, null);
        this.dUI84 = new AfGFIA(Boolean.FALSE);
        this.oZ7qYn = operationLiveData;
        this.rjljd6i = true;
        this.zPJpxWz = System.currentTimeMillis();
        MY3jR mY3jR2 = MY3jR.INITIAL;
        this.yxejkub = mY3jR2;
        this.mTWLV = YcaGN.eszJ2B0a(Q5YIo.eszJ2B0a().plus(S104V.aXYSYCVY(null, 1, null)));
        this.yxejkub = mY3jR2;
        this.uYRSwDm = false;
        this.eLbhX59K = new AtomicReference(new HashSet());
        jAM6dcNA();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ceTXybVl(I1KGSb0S i1KGSb0S, boolean z10, String str) {
        Long lOZ7qYn = i1KGSb0S.oZ7qYn();
        if (lOZ7qYn != null) {
            net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a.aXYSYCVY(i1KGSb0S.ivfTYNl(), z10, lOZ7qYn.longValue(), this.uTIfLNK0, str);
        }
    }

    private final void d3penA(I1KGSb0S i1KGSb0S) {
        net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a.eLbhX59K(true, i1KGSb0S.ivfTYNl(), this.qLLw0g, System.currentTimeMillis() - this.zPJpxWz, ((Set) this.eLbhX59K.get()).size(), this.uTIfLNK0);
    }

    private final void eImdmIyv(I1KGSb0S i1KGSb0S) {
        Object objM429constructorimpl;
        Objects.toString(this.eLbhX59K);
        Set set = (Set) this.eLbhX59K.get();
        Objects.toString(set);
        if (set.contains(i1KGSb0S)) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            String strIvfTYNl = i1KGSb0S.ivfTYNl();
            objM429constructorimpl = Result.m429constructorimpl(Boolean.valueOf(strIvfTYNl != null ? Pm.MY3jR.eszJ2B0a.eLbhX59K(strIvfTYNl) : false));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            Ac.HicDZW.zDWsfFRp(thM432exceptionOrNullimpl);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = bool;
        }
        Boolean bool2 = (Boolean) objM429constructorimpl;
        bool2.booleanValue();
        i1KGSb0S.ivfTYNl();
        boolean zBooleanValue = bool2.booleanValue();
        if (zBooleanValue) {
            IDClkQ0 iDClkQ0 = this.rJCQt16;
            if (iDClkQ0 != null) {
                IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
            }
            if (set.contains(i1KGSb0S)) {
                return;
            }
            uYRSwDm(this.eLbhX59K, i1KGSb0S);
            i1KGSb0S.jAM6dcNA(Long.valueOf(System.currentTimeMillis() - this.zPJpxWz));
            i1KGSb0S.mTWLV(Long.valueOf(System.currentTimeMillis() - i1KGSb0S.zDWsfFRp()));
            i1KGSb0S.rtsRj("Paytm QR");
            f4bPf(i1KGSb0S, "isPaytmIssuedQR");
            fk0tr(this, i1KGSb0S, false, null, 4, null);
        } else if (Pm.MY3jR.eszJ2B0a.zDWsfFRp(i1KGSb0S.ivfTYNl())) {
            IDClkQ0 iDClkQ1 = this.rJCQt16;
            if (iDClkQ1 != null) {
                IDClkQ0.MY3jR.eszJ2B0a(iDClkQ1, null, 1, null);
            }
            if (set.contains(i1KGSb0S)) {
                return;
            }
            uYRSwDm(this.eLbhX59K, i1KGSb0S);
            i1KGSb0S.jAM6dcNA(Long.valueOf(System.currentTimeMillis() - this.zPJpxWz));
            i1KGSb0S.mTWLV(Long.valueOf(System.currentTimeMillis() - i1KGSb0S.zDWsfFRp()));
            f4bPf(i1KGSb0S, "third condition");
            fk0tr(this, i1KGSb0S, false, null, 4, null);
        } else {
            if (this.q1ORKN || set.contains(i1KGSb0S)) {
                return;
            }
            i1KGSb0S.rtsRj("Non-Paytm QR");
            uYRSwDm(this.eLbhX59K, i1KGSb0S);
            i1KGSb0S.jAM6dcNA(Long.valueOf(System.currentTimeMillis() - this.zPJpxWz));
        }
        if (zBooleanValue) {
            return;
        }
        IDClkQ0 iDClkQ2 = this.rJCQt16;
        if (iDClkQ2 == null || !(iDClkQ2 == null || iDClkQ2.isActive())) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(this.mTWLV, null, null, new LNd998w(null), 3, null);
        }
    }

    private final void eTQUrp(I1KGSb0S i1KGSb0S) {
        i1KGSb0S.ivfTYNl();
        if (this.rjljd6i) {
            QrScanSessionLogger.getInstance().onQrFound(i1KGSb0S.eLbhX59K().eszJ2B0a());
            QrScanSessionLogger.getInstance().setAnalysisMetadata(i1KGSb0S.eLbhX59K());
            this.qLLw0g = Long.valueOf(System.currentTimeMillis() - this.zPJpxWz);
            if (!((Set) this.eLbhX59K.get()).contains(i1KGSb0S)) {
                i1KGSb0S.yxejkub(System.currentTimeMillis());
            }
            eImdmIyv(i1KGSb0S);
            if (this.uYRSwDm || i1KGSb0S.qLLw0g() == null) {
                return;
            }
            this.uYRSwDm = true;
            QrScanSessionLogger.getInstance().onQRProcessed(i1KGSb0S);
        }
    }

    public static final CharSequence egsKh(Point p10) {
        Intrinsics.checkNotNullParameter(p10, "p");
        return "(" + p10.x + "," + p10.y + ")";
    }

    private final void f4bPf(I1KGSb0S i1KGSb0S, String str) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.mTWLV, Q5YIo.aXYSYCVY(), null, new XbU7b(i1KGSb0S, str, null), 2, null);
    }

    public static /* synthetic */ void fk0tr(Lx1jI lx1jI, I1KGSb0S i1KGSb0S, boolean z10, Function1 function1, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            function1 = new Function1() { // from class: net.one97.paytm.scannerV2.fastscan.HicDZW
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Lx1jI.z3luKc((Am.MY3jR) obj2);
                }
            };
        }
        lx1jI.gA0EO(i1KGSb0S, z10, function1);
    }

    private final void jAM6dcNA() {
        this.q1ORKN = false;
    }

    private final void mK94T(I1KGSb0S i1KGSb0S) {
        if (H8UuVVi.aXYSYCVY()) {
            net.one97.paytm.scanner.QRHandler.HicDZW.eszJ2B0a.gA0EO(Boolean.valueOf(i1KGSb0S.eLbhX59K().qLLw0g()));
        } else {
            net.one97.paytm.scanner.QRHandler.HicDZW hicDZW = net.one97.paytm.scanner.QRHandler.HicDZW.eszJ2B0a;
            hicDZW.gA0EO(Boolean.valueOf(i1KGSb0S.eLbhX59K().qLLw0g()));
            hicDZW.jdF33N(i1KGSb0S.dUI84());
        }
        QrScanSessionLogger.getInstance().sendScanCompletedPulseEvent(i1KGSb0S.ivfTYNl(), i1KGSb0S.dUI84(), i1KGSb0S.osx7Pl0E(), this.uTIfLNK0, i1KGSb0S.qLLw0g());
        QrScanSessionLogger.getInstance().sendScanResolvedHawkeyeEvent(i1KGSb0S.ivfTYNl(), i1KGSb0S.dUI84(), i1KGSb0S.osx7Pl0E(), this.uTIfLNK0, true, i1KGSb0S.eLbhX59K(), this.eLbhX59K);
        myMyVU(i1KGSb0S, Fm.AAnYcst.eszJ2B0a.eLbhX59K());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final J6.AAnYcst.MY3jR mTWLV(long j10) {
        return new J6.AAnYcst.MY3jR(j10, new J6.AAnYcst.RFQ3AA8(0, 0), null, 0, null, 0L, 0, 1, false, null, null);
    }

    private final void myMyVU(I1KGSb0S i1KGSb0S, CameraAttribute cameraAttribute) {
        if (H8UuVVi.aXYSYCVY()) {
            Q6.N1vNRFSd n1vNRFSdOsx7Pl0E = i1KGSb0S.eLbhX59K().osx7Pl0E();
            if (n1vNRFSdOsx7Pl0E != null) {
                net.one97.paytm.scanner.QRHandler.HicDZW hicDZW = net.one97.paytm.scanner.QRHandler.HicDZW.eszJ2B0a;
                hicDZW.nyeBEo(n1vNRFSdOsx7Pl0E.eszJ2B0a());
                hicDZW.wtGiK9b(n1vNRFSdOsx7Pl0E.aXYSYCVY());
            }
            net.one97.paytm.scanner.QRHandler.HicDZW.eszJ2B0a.eTQUrp(i1KGSb0S.eLbhX59K().oZ7qYn().eszJ2B0a());
        } else {
            Q6.N1vNRFSd n1vNRFSdOsx7Pl0E2 = i1KGSb0S.eLbhX59K().osx7Pl0E();
            if (n1vNRFSdOsx7Pl0E2 != null) {
                net.one97.paytm.scanner.QRHandler.HicDZW hicDZW2 = net.one97.paytm.scanner.QRHandler.HicDZW.eszJ2B0a;
                hicDZW2.nyeBEo(n1vNRFSdOsx7Pl0E2.eszJ2B0a());
                hicDZW2.wtGiK9b(n1vNRFSdOsx7Pl0E2.aXYSYCVY());
            }
            net.one97.paytm.scanner.QRHandler.HicDZW.eszJ2B0a.eTQUrp(i1KGSb0S.eLbhX59K().oZ7qYn().eszJ2B0a());
        }
        net.one97.paytm.scanner.QRHandler.HicDZW hicDZW3 = net.one97.paytm.scanner.QRHandler.HicDZW.eszJ2B0a;
        hicDZW3.mTWLV(i1KGSb0S.ivfTYNl(), i1KGSb0S.qLLw0g(), i1KGSb0S.osx7Pl0E(), i1KGSb0S.dUI84());
        if (cameraAttribute != null) {
            String strIvfTYNl = i1KGSb0S.ivfTYNl();
            Long lOsx7Pl0E = i1KGSb0S.osx7Pl0E();
            Object obj = this.eLbhX59K.get();
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            hicDZW3.c1pvtY(strIvfTYNl, lOsx7Pl0E, (Set) obj, cameraAttribute);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object rJCQt16(Continuation continuation) {
        AAnYcst aAnYcst;
        Lx1jI lx1jI;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i10 = aAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        Object objRtsRj = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objRtsRj);
            ((Set) this.eLbhX59K.get()).size();
            aAnYcst.L$0 = this;
            aAnYcst.label = 1;
            objRtsRj = rtsRj(aAnYcst);
            if (objRtsRj == coroutine_suspended) {
                return coroutine_suspended;
            }
            lx1jI = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Lx1jI lx1jI2 = (Lx1jI) aAnYcst.L$0;
            ResultKt.throwOnFailure(objRtsRj);
            lx1jI = lx1jI2;
        }
        I1KGSb0S i1KGSb0S = (I1KGSb0S) objRtsRj;
        if (i1KGSb0S == null) {
            lx1jI.fIz14cTt();
        } else {
            FtzTzIH2.uTIfLNK0(aAnYcst.get$context());
            lx1jI.q1ORKN = true;
            i1KGSb0S.mTWLV(Boxing.boxLong(System.currentTimeMillis() - i1KGSb0S.zDWsfFRp()));
            lx1jI.f4bPf(i1KGSb0S, "findAndPostBestAppropriateQR");
            fk0tr(lx1jI, i1KGSb0S, false, null, 4, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object rtsRj(Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa8 = (RFQ3AA8) continuation;
            int i10 = rfq3aa8.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rfq3aa8.label = i10 - Integer.MIN_VALUE;
            } else {
                rfq3aa8 = new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa8 = new RFQ3AA8(continuation);
        }
        Object objSMxPLer = rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa8.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objSMxPLer);
            rfq3aa8.label = 1;
            objSMxPLer = sMxPLer(rfq3aa8);
            if (objSMxPLer == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objSMxPLer);
        }
        I1KGSb0S i1KGSb0S = (I1KGSb0S) objSMxPLer;
        if (TextUtils.isEmpty(i1KGSb0S != null ? i1KGSb0S.ivfTYNl() : null)) {
            return null;
        }
        return i1KGSb0S;
    }

    private final Object sMxPLer(Continuation continuation) {
        Object obj = this.eLbhX59K.get();
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        I1KGSb0S i1KGSb0S = null;
        i1KGSb0S = null;
        for (I1KGSb0S i1KGSb0S2 : (Iterable) obj) {
            FtzTzIH2.uTIfLNK0(continuation.get$context());
            if (p497q7.Lx1jI.xtQACAHT(i1KGSb0S2.ivfTYNl())) {
                return i1KGSb0S2;
            }
            if (p454op.MY3jR.bsO5Vo(i1KGSb0S2.ivfTYNl())) {
                i1KGSb0S = i1KGSb0S2;
            }
        }
        return !TextUtils.isEmpty(i1KGSb0S != null ? i1KGSb0S.ivfTYNl() : null) ? i1KGSb0S : i1KGSb0S2;
    }

    private final void sgXstV(String str, Long l10, String str2) {
        QrData qrData = new QrData();
        qrData.setViewVersion(QrData.UiMode.CORE_MODULE_REVAMP);
        qrData.setEventName("qrScanWinnerCode");
        qrData.setAction("qrScanWinnerCode");
        qrData.setQrPayload(str);
        qrData.setTrigger_point(str2);
        qrData.setIsMultiQREnabled("true");
        qrData.setFlow("true");
        if (l10 != null) {
            qrData.setScanDuration(Long.valueOf(l10.longValue()));
        }
        qrData.setScanSessionId(this.uTIfLNK0);
        qrData.setScannedCount(String.valueOf(((Set) this.eLbhX59K.get()).size()));
        qrData.setFailReason(this.eLbhX59K.toString());
        qrData.toString();
        Ec.MY3jR.eszJ2B0a().pushScanSessionHawkeyeEvent(net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a.eszJ2B0a(), qrData);
    }

    private final void uYRSwDm(AtomicReference atomicReference, I1KGSb0S i1KGSb0S) {
        Object obj;
        AtomicReference atomicReference2 = this.eLbhX59K;
        do {
            obj = atomicReference2.get();
        } while (!androidx.camera.view.H8UuVVi.eszJ2B0a(atomicReference2, obj, SetsKt.plus((Set<? extends I1KGSb0S>) obj, i1KGSb0S)));
    }

    public static final Unit z3luKc(Am.MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Unit.INSTANCE;
    }

    public final void aNB31q(String scanSessionId) {
        Intrinsics.checkNotNullParameter(scanSessionId, "scanSessionId");
        this.uTIfLNK0 = scanSessionId;
    }

    public final AfGFIA bsO5Vo() {
        return this.ivfTYNl;
    }

    public final AfGFIA c1pvtY() {
        return this.dUI84;
    }

    @Override // D6.AAnYcst, R6.MY3jR
    public void eLbhX59K() {
        this.osx7Pl0E.eLbhX59K(Unit.INSTANCE);
        QrScanSessionLogger.getInstance().onFirstFrameRender();
        QrScanSessionLogger.getInstance().onQrFirstFrameRender();
        QrScanSessionLogger.getInstance().onScanInitialised();
    }

    @Override // R6.MY3jR
    public void eszJ2B0a(Z6.AAnYcst data) {
        Intrinsics.checkNotNullParameter(data, "data");
        data.eszJ2B0a().size();
        for (Z6.MY3jR mY3jR : data.eszJ2B0a()) {
            boolean z10 = true;
            Point[] pointArrEszJ2B0a = data.eszJ2B0a().size() == 1 ? mY3jR.eszJ2B0a() : null;
            I1KGSb0S i1KGSb0S = new I1KGSb0S(StringsKt.trim((CharSequence) mY3jR.eLbhX59K()).toString(), mY3jR.aXYSYCVY().ordinal(), 0, null, data.aXYSYCVY(), 8, null);
            i1KGSb0S.rJCQt16(true);
            if (data.eszJ2B0a().size() <= 1) {
                z10 = false;
            }
            i1KGSb0S.uYRSwDm(z10);
            i1KGSb0S.uTIfLNK0(pointArrEszJ2B0a);
            i1KGSb0S.q1ORKN(Float.valueOf(p769zc.MY3jR.gmzPK.eszJ2B0a()));
            eTQUrp(i1KGSb0S);
        }
    }

    public final void fIz14cTt() {
        jAM6dcNA();
        this.yxejkub = MY3jR.INITIAL;
        this.uYRSwDm = false;
        IDClkQ0 iDClkQ0 = this.rJCQt16;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.rJCQt16 = null;
    }

    public final synchronized void gA0EO(I1KGSb0S i1KGSb0S, boolean z10, Function1 function1) {
        Point[] pointArrSVizei;
        try {
            i1KGSb0S.ivfTYNl();
            Objects.toString(this.yxejkub);
            if (this.yxejkub == MY3jR.INITIAL) {
                this.yxejkub = MY3jR.SCANNED;
                if (!z10) {
                    if (i1KGSb0S.zPJpxWz()) {
                        QrScanSessionLogger.getInstance().setScannedQrData(i1KGSb0S);
                    }
                    QrScanSessionLogger.getInstance().setAnalysisMetadata(i1KGSb0S.eLbhX59K());
                    QrScanSessionLogger.getInstance().onQrResolutionCameraX(i1KGSb0S, ((Set) this.eLbhX59K.get()).size(), this.uTIfLNK0);
                    d3penA(i1KGSb0S);
                    Gyx10a.eszJ2B0a().zDWsfFRp(Gyx10a.MY3jR.Tscan, System.currentTimeMillis(), "");
                    QrScanSessionLogger.getInstance().startQr2EasMeasure();
                }
                if (z10) {
                    long scannerOpenTime = net.one97.paytm.common.utils.LNd998w.getScannerOpenTime(Ec.MY3jR.eszJ2B0a().getContext());
                    Long lEszJ2B0a = Gyx10a.eszJ2B0a().eszJ2B0a();
                    Intrinsics.checkNotNullExpressionValue(lEszJ2B0a, "getPayClickTimeStamp(...)");
                    Am.W7Cnq5 w7Cnq5 = new Am.W7Cnq5(scannerOpenTime, lEszJ2B0a.longValue());
                    if (i1KGSb0S.ivfTYNl() != null) {
                        function1.invoke(new Am.MY3jR(i1KGSb0S.ivfTYNl(), null, i1KGSb0S.rjljd6i(), i1KGSb0S.aXYSYCVY(), w7Cnq5, i1KGSb0S.eszJ2B0a(), i1KGSb0S.zPJpxWz() ? "1" : "2"));
                    }
                } else {
                    Point[] pointArrAXYSYCVY = i1KGSb0S.aXYSYCVY();
                    int iAXYSYCVY = i1KGSb0S.eLbhX59K().oZ7qYn().aXYSYCVY();
                    int iEszJ2B0a = i1KGSb0S.eLbhX59K().oZ7qYn().eszJ2B0a();
                    if (pointArrAXYSYCVY != null && iAXYSYCVY > 0 && iEszJ2B0a > 0 && (pointArrSVizei = sVizei(pointArrAXYSYCVY, iAXYSYCVY, iEszJ2B0a)) != null) {
                        i1KGSb0S.uTIfLNK0(pointArrSVizei);
                        ArraysKt.joinToString$default(pointArrSVizei, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: net.one97.paytm.scannerV2.fastscan.JQAVH
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Lx1jI.egsKh((Point) obj);
                            }
                        }, 31, (Object) null);
                    }
                    this.oZ7qYn.postValue(i1KGSb0S);
                }
                sgXstV(i1KGSb0S.ivfTYNl(), i1KGSb0S.osx7Pl0E(), i1KGSb0S.qLLw0g());
                IDClkQ0 iDClkQ0 = this.rJCQt16;
                if (iDClkQ0 != null) {
                    IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
                }
                this.rJCQt16 = null;
                mK94T(i1KGSb0S);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // D6.AAnYcst, R6.MY3jR
    public void ivfTYNl(float f10) {
        QrScanSessionLogger.getInstance().setZoomCameraByAutoZoom(f10);
    }

    public final void jdF33N(J6.LNd998w result, boolean z10, Function1 onGalleryQrFound, Function0 onGalleryQrNotFound) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(onGalleryQrFound, "onGalleryQrFound");
        Intrinsics.checkNotNullParameter(onGalleryQrNotFound, "onGalleryQrNotFound");
        if (!result.aXYSYCVY().isEmpty()) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(this.mTWLV, null, null, new N1vNRFSd(result, this, onGalleryQrFound, z10, null), 3, null);
        } else {
            onGalleryQrNotFound.invoke();
            wtGiK9b();
        }
    }

    public final void m7KrVcu(int i10, int i11) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
    }

    public final AliKj1I n84TFkA9() {
        return this.zDWsfFRp;
    }

    public final void nyeBEo(I1KGSb0S i1KGSb0S, Function1 function1) {
        LksRT6 lksRT6 = LksRT6.eszJ2B0a;
        lksRT6.eLbhX59K(true);
        lksRT6.aXYSYCVY(true);
        this.ivfTYNl.postValue(Boolean.TRUE);
        gA0EO(i1KGSb0S, true, function1);
    }

    @Override // D6.AAnYcst
    public void osx7Pl0E(J6.AAnYcst data) {
        Intrinsics.checkNotNullParameter(data, "data");
        data.eszJ2B0a().size();
        for (J6.MY3jR mY3jR : data.eszJ2B0a()) {
            I1KGSb0S i1KGSb0S = new I1KGSb0S(StringsKt.trim((CharSequence) mY3jR.aXYSYCVY()).toString(), 1, 0, null, data.aXYSYCVY(), 8, null);
            i1KGSb0S.uYRSwDm(data.eszJ2B0a().size() > 1);
            i1KGSb0S.uTIfLNK0(!i1KGSb0S.rjljd6i() ? mY3jR.eszJ2B0a() : null);
            i1KGSb0S.q1ORKN(Float.valueOf(p769zc.MY3jR.gmzPK.eszJ2B0a()));
            eTQUrp(i1KGSb0S);
        }
    }

    public final AliKj1I oyaOvpOs() {
        return this.osx7Pl0E;
    }

    public final Point[] sVizei(Point[] pointArr, int i10, int i11) {
        if (this.eszJ2B0a <= 0 || this.aXYSYCVY <= 0) {
            return null;
        }
        float f10 = i10;
        float f11 = this.aXYSYCVY / f10;
        int i12 = (int) ((this.eszJ2B0a - (i11 * f11)) / 2.0f);
        int i13 = (int) ((this.aXYSYCVY - (f10 * f11)) / 2.0f);
        ArrayList arrayList = new ArrayList(pointArr.length);
        for (Point point : pointArr) {
            arrayList.add(new Point(((int) (point.x * f11)) + i12, ((int) (point.y * f11)) + i13));
        }
        return (Point[]) arrayList.toArray(new Point[0]);
    }

    public final void wtGiK9b() {
        LksRT6.eszJ2B0a.eLbhX59K(true);
        this.zDWsfFRp.eLbhX59K(Unit.INSTANCE);
    }

    public final void ydGaB1bU(long j10) {
        this.zPJpxWz = j10;
    }

    public final void yxejkub() {
        this.eLbhX59K.set(new HashSet());
        HUx1xD.zPJpxWz(this.mTWLV.getCoroutineContext(), null, 1, null);
    }

    @Override // D6.AAnYcst, R6.MY3jR
    public void zDWsfFRp() {
        this.dUI84.postValue(Boolean.TRUE);
        QrScanSessionLogger.getInstance().incrementDarkFrames();
    }
}
