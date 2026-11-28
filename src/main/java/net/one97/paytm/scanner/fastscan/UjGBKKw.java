package net.one97.paytm.scanner.fastscan;

import android.content.Context;
import android.text.TextUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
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
import net.one97.paytm.scanner.models.CameraAttribute;
import net.one97.paytm.scanner.models.QrData;
import net.one97.paytm.scanner.models.QrScanSessionLogger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class UjGBKKw implements D6.AAnYcst, R6.MY3jR {
    public final kotlinx.coroutines.flow.AliKj1I aXYSYCVY;
    public boolean dUI84;
    public final androidx.lifecycle.AfGFIA eLbhX59K;
    public final AtomicReference eszJ2B0a;
    public final androidx.lifecycle.AfGFIA ivfTYNl;
    public long oZ7qYn;
    public androidx.lifecycle.AfGFIA osx7Pl0E;
    public volatile MY3jR q1ORKN;
    public String qLLw0g;
    public Long rjljd6i;
    public final QLaNltKD uTIfLNK0;
    public IDClkQ0 uYRSwDm;
    public final kotlinx.coroutines.flow.AliKj1I zDWsfFRp;
    public boolean zPJpxWz;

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
            return UjGBKKw.this.uYRSwDm(this);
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
            return UjGBKKw.this.new LNd998w(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
        
            if (r6.uYRSwDm(r5) == r0) goto L15;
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
                net.one97.paytm.scanner.fastscan.UjGBKKw r6 = net.one97.paytm.scanner.fastscan.UjGBKKw.this
                r5.label = r2
                java.lang.Object r6 = net.one97.paytm.scanner.fastscan.UjGBKKw.dUI84(r6, r5)
                if (r6 != r0) goto L37
            L36:
                return r0
            L37:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.scanner.fastscan.UjGBKKw.LNd998w.invokeSuspend(java.lang.Object):java.lang.Object");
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
        final /* synthetic */ J6.LNd998w $result;
        int label;
        final /* synthetic */ UjGBKKw this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(J6.LNd998w lNd998w, UjGBKKw ujGBKKw, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$result = lNd998w;
            this.this$0 = ujGBKKw;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new N1vNRFSd(this.$result, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List listAXYSYCVY = this.$result.aXYSYCVY();
            UjGBKKw ujGBKKw = this.this$0;
            J6.LNd998w lNd998w = this.$result;
            Iterator it2 = listAXYSYCVY.iterator();
            while (it2.hasNext()) {
                ujGBKKw.eImdmIyv(new I1KGSb0S(StringsKt.trim((CharSequence) ((J6.MY3jR) it2.next()).aXYSYCVY()).toString(), 1, 1, null, ujGBKKw.uTIfLNK0(lNd998w.eszJ2B0a()), 8, null));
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
            return UjGBKKw.this.mTWLV(this);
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
            return UjGBKKw.this.new XbU7b(this.$qrData, this.$triggerPoint, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Object obj2 = UjGBKKw.this.eszJ2B0a.get();
            Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
            I1KGSb0S i1KGSb0S = this.$qrData;
            UjGBKKw ujGBKKw = UjGBKKw.this;
            String str = this.$triggerPoint;
            for (I1KGSb0S i1KGSb0S2 : (Iterable) obj2) {
                ujGBKKw.wtGiK9b(i1KGSb0S2, StringsKt.equals(i1KGSb0S.ivfTYNl(), i1KGSb0S2.ivfTYNl(), true), str);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public UjGBKKw(androidx.lifecycle.AfGFIA afGFIA) {
        kotlinx.coroutines.channels.MY3jR mY3jR = kotlinx.coroutines.channels.MY3jR.DROP_OLDEST;
        this.aXYSYCVY = kotlinx.coroutines.flow.RNKsLmd.aXYSYCVY(0, 1, mY3jR, 1, null);
        this.eLbhX59K = new androidx.lifecycle.AfGFIA();
        this.zDWsfFRp = kotlinx.coroutines.flow.RNKsLmd.aXYSYCVY(0, 1, mY3jR, 1, null);
        this.ivfTYNl = new androidx.lifecycle.AfGFIA(Boolean.FALSE);
        this.osx7Pl0E = afGFIA;
        this.dUI84 = true;
        this.oZ7qYn = System.currentTimeMillis();
        MY3jR mY3jR2 = MY3jR.INITIAL;
        this.q1ORKN = mY3jR2;
        this.uTIfLNK0 = YcaGN.eszJ2B0a(Q5YIo.eszJ2B0a().plus(S104V.aXYSYCVY(null, 1, null)));
        this.q1ORKN = mY3jR2;
        this.eszJ2B0a = new AtomicReference(new HashSet());
        yxejkub();
    }

    public final void bsO5Vo(I1KGSb0S i1KGSb0S) {
        Object objM429constructorimpl;
        Objects.toString(this.eszJ2B0a);
        Set set = (Set) this.eszJ2B0a.get();
        Objects.toString(set);
        if (set.contains(i1KGSb0S)) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            String strIvfTYNl = i1KGSb0S.ivfTYNl();
            objM429constructorimpl = Result.m429constructorimpl(Boolean.valueOf(strIvfTYNl != null ? Em.MY3jR.eszJ2B0a.eszJ2B0a(strIvfTYNl) : false));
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
            IDClkQ0 iDClkQ0 = this.uYRSwDm;
            if (iDClkQ0 != null) {
                IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
            }
            if (set.contains(i1KGSb0S)) {
                return;
            }
            qLLw0g(this.eszJ2B0a, i1KGSb0S);
            i1KGSb0S.jAM6dcNA(Long.valueOf(System.currentTimeMillis() - this.oZ7qYn));
            i1KGSb0S.mTWLV(Long.valueOf(System.currentTimeMillis() - i1KGSb0S.zDWsfFRp()));
            i1KGSb0S.rtsRj("Paytm QR");
            gA0EO(i1KGSb0S, "isPaytmIssuedQR");
            nyeBEo(i1KGSb0S, false);
        } else if (p454op.MY3jR.sMxPLer(i1KGSb0S.ivfTYNl())) {
            IDClkQ0 iDClkQ1 = this.uYRSwDm;
            if (iDClkQ1 != null) {
                IDClkQ0.MY3jR.eszJ2B0a(iDClkQ1, null, 1, null);
            }
            if (set.contains(i1KGSb0S)) {
                return;
            }
            qLLw0g(this.eszJ2B0a, i1KGSb0S);
            i1KGSb0S.jAM6dcNA(Long.valueOf(System.currentTimeMillis() - this.oZ7qYn));
            i1KGSb0S.mTWLV(Long.valueOf(System.currentTimeMillis() - i1KGSb0S.zDWsfFRp()));
            gA0EO(i1KGSb0S, "third condition");
            nyeBEo(i1KGSb0S, false);
        } else {
            if (this.zPJpxWz || set.contains(i1KGSb0S)) {
                return;
            }
            i1KGSb0S.rtsRj("Non-Paytm QR");
            qLLw0g(this.eszJ2B0a, i1KGSb0S);
            i1KGSb0S.jAM6dcNA(Long.valueOf(System.currentTimeMillis() - this.oZ7qYn));
        }
        if (zBooleanValue) {
            return;
        }
        IDClkQ0 iDClkQ2 = this.uYRSwDm;
        if (iDClkQ2 == null || !(iDClkQ2 == null || iDClkQ2.isActive())) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(this.uTIfLNK0, null, null, new LNd998w(null), 3, null);
        }
    }

    public final void c1pvtY(I1KGSb0S qrData) {
        Intrinsics.checkNotNullParameter(qrData, "qrData");
        if (this.dUI84) {
            qrData.ivfTYNl();
            QrScanSessionLogger.getInstance().onQrFound(qrData.eLbhX59K().eszJ2B0a());
            QrScanSessionLogger.getInstance().setAnalysisMetadata(qrData.eLbhX59K());
            this.rjljd6i = Long.valueOf(System.currentTimeMillis() - this.oZ7qYn);
            if (!((Set) this.eszJ2B0a.get()).contains(qrData)) {
                qrData.yxejkub(System.currentTimeMillis());
            }
            bsO5Vo(qrData);
            QrScanSessionLogger.getInstance().onQRProcessed(qrData);
        }
    }

    public final void ceTXybVl(String scanSessionId) {
        Intrinsics.checkNotNullParameter(scanSessionId, "scanSessionId");
        this.qLLw0g = scanSessionId;
    }

    public final void d3penA() {
        yxejkub();
        this.q1ORKN = MY3jR.INITIAL;
        IDClkQ0 iDClkQ0 = this.uYRSwDm;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.uYRSwDm = null;
    }

    public final void eImdmIyv(I1KGSb0S qrData) {
        Intrinsics.checkNotNullParameter(qrData, "qrData");
        LksRT6 lksRT6 = LksRT6.eszJ2B0a;
        lksRT6.eLbhX59K(true);
        lksRT6.aXYSYCVY(true);
        this.eLbhX59K.postValue(Boolean.TRUE);
        nyeBEo(qrData, true);
    }

    @Override // D6.AAnYcst, R6.MY3jR
    public void eLbhX59K() {
        this.zDWsfFRp.eLbhX59K(Unit.INSTANCE);
        QrScanSessionLogger.getInstance().onFirstFrameRender();
        QrScanSessionLogger.getInstance().onQrFirstFrameRender();
        QrScanSessionLogger.getInstance().onScanInitialised();
    }

    public final void eTQUrp(J6.LNd998w result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.aXYSYCVY().isEmpty()) {
            mK94T();
        } else {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(this.uTIfLNK0, null, null, new N1vNRFSd(result, this, null), 3, null);
        }
    }

    public final void egsKh(long j10) {
        this.oZ7qYn = j10;
    }

    @Override // R6.MY3jR
    public void eszJ2B0a(Z6.AAnYcst data) {
        Intrinsics.checkNotNullParameter(data, "data");
        data.eszJ2B0a().size();
        for (Z6.MY3jR mY3jR : data.eszJ2B0a()) {
            I1KGSb0S i1KGSb0S = new I1KGSb0S(StringsKt.trim((CharSequence) mY3jR.eLbhX59K()).toString(), mY3jR.aXYSYCVY().ordinal(), 0, null, data.aXYSYCVY(), 8, null);
            i1KGSb0S.rJCQt16(true);
            c1pvtY(i1KGSb0S);
        }
    }

    public final void fk0tr(I1KGSb0S i1KGSb0S, CameraAttribute cameraAttribute) {
        if (net.one97.paytm.scanner.utils.H8UuVVi.aXYSYCVY()) {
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
            Object obj = this.eszJ2B0a.get();
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            hicDZW3.c1pvtY(strIvfTYNl, lOsx7Pl0E, (Set) obj, cameraAttribute);
        }
    }

    public final void gA0EO(I1KGSb0S i1KGSb0S, String str) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.uTIfLNK0, Q5YIo.aXYSYCVY(), null, new XbU7b(i1KGSb0S, str, null), 2, null);
    }

    @Override // D6.AAnYcst, R6.MY3jR
    public void ivfTYNl(float f10) {
        QrScanSessionLogger.getInstance().setZoomCameraByAutoZoom(f10);
    }

    public final kotlinx.coroutines.flow.AliKj1I jAM6dcNA() {
        return this.aXYSYCVY;
    }

    public final void jdF33N(I1KGSb0S i1KGSb0S) {
        net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a.eLbhX59K(true, i1KGSb0S.ivfTYNl(), this.rjljd6i, System.currentTimeMillis() - this.oZ7qYn, ((Set) this.eszJ2B0a.get()).size(), this.qLLw0g);
    }

    public final void mK94T() {
        LksRT6.eszJ2B0a.eLbhX59K(true);
        this.aXYSYCVY.eLbhX59K(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object mTWLV(Continuation continuation) {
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
        Object objOyaOvpOs = rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa8.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objOyaOvpOs);
            rfq3aa8.label = 1;
            objOyaOvpOs = oyaOvpOs(rfq3aa8);
            if (objOyaOvpOs == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objOyaOvpOs);
        }
        I1KGSb0S i1KGSb0S = (I1KGSb0S) objOyaOvpOs;
        if (TextUtils.isEmpty(i1KGSb0S != null ? i1KGSb0S.ivfTYNl() : null)) {
            return null;
        }
        return i1KGSb0S;
    }

    public final androidx.lifecycle.AfGFIA n84TFkA9() {
        return this.ivfTYNl;
    }

    public final synchronized void nyeBEo(I1KGSb0S i1KGSb0S, boolean z10) {
        try {
            i1KGSb0S.ivfTYNl();
            if (this.q1ORKN == MY3jR.INITIAL) {
                this.q1ORKN = MY3jR.SCANNED;
                Mm.RFQ3AA8.eszJ2B0a.eLbhX59K();
                if (!z10) {
                    if (i1KGSb0S.zPJpxWz()) {
                        QrScanSessionLogger.getInstance().setScannedQrData(i1KGSb0S);
                    }
                    QrScanSessionLogger.getInstance().setAnalysisMetadata(i1KGSb0S.eLbhX59K());
                    QrScanSessionLogger.getInstance().onQrResolutionCameraX(i1KGSb0S, ((Set) this.eszJ2B0a.get()).size(), this.qLLw0g);
                    jdF33N(i1KGSb0S);
                    net.one97.paytm.scanner.utils.Gyx10a.eszJ2B0a().zDWsfFRp(net.one97.paytm.scanner.utils.Gyx10a.MY3jR.Tscan, System.currentTimeMillis(), "");
                    QrScanSessionLogger.getInstance().startQr2EasMeasure();
                }
                net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a.n84TFkA9(z10);
                Context context = Ec.MY3jR.eszJ2B0a().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                net.one97.paytm.scanner.QRHandler.XbU7b xbU7bEszJ2B0a = new net.one97.paytm.scanner.QRHandler.RFQ3AA8(context, Ec.MY3jR.eszJ2B0a()).eszJ2B0a(i1KGSb0S.ivfTYNl(), true, null, null);
                if (xbU7bEszJ2B0a != null) {
                    xbU7bEszJ2B0a.zDWsfFRp(Long.valueOf(System.currentTimeMillis()));
                }
                if (xbU7bEszJ2B0a != null) {
                    xbU7bEszJ2B0a.eLbhX59K(true);
                }
                if (xbU7bEszJ2B0a != null) {
                    i1KGSb0S.ivfTYNl();
                    androidx.lifecycle.AfGFIA afGFIA = this.osx7Pl0E;
                    if (afGFIA != null) {
                        afGFIA.postValue(new Pair(i1KGSb0S, xbU7bEszJ2B0a));
                    }
                }
                z3luKc(i1KGSb0S.ivfTYNl(), i1KGSb0S.osx7Pl0E(), i1KGSb0S.qLLw0g());
                IDClkQ0 iDClkQ0 = this.uYRSwDm;
                if (iDClkQ0 != null) {
                    IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
                }
                this.uYRSwDm = null;
                sMxPLer(i1KGSb0S);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // D6.AAnYcst
    public void osx7Pl0E(J6.AAnYcst data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Iterator it2 = data.eszJ2B0a().iterator();
        while (it2.hasNext()) {
            c1pvtY(new I1KGSb0S(StringsKt.trim((CharSequence) ((J6.MY3jR) it2.next()).aXYSYCVY()).toString(), 1, 0, null, data.aXYSYCVY(), 8, null));
        }
    }

    public final Object oyaOvpOs(Continuation continuation) {
        Object obj = this.eszJ2B0a.get();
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

    public final void q1ORKN() {
        this.eszJ2B0a.set(new HashSet());
        HUx1xD.zPJpxWz(this.uTIfLNK0.getCoroutineContext(), null, 1, null);
    }

    public final void qLLw0g(AtomicReference atomicReference, I1KGSb0S i1KGSb0S) {
        Object obj;
        AtomicReference atomicReference2 = this.eszJ2B0a;
        do {
            obj = atomicReference2.get();
        } while (!androidx.camera.view.H8UuVVi.eszJ2B0a(atomicReference2, obj, SetsKt.plus((Set<? extends I1KGSb0S>) obj, i1KGSb0S)));
    }

    public final kotlinx.coroutines.flow.AliKj1I rJCQt16() {
        return this.zDWsfFRp;
    }

    public final androidx.lifecycle.AfGFIA rtsRj() {
        return this.eLbhX59K;
    }

    public final void sMxPLer(I1KGSb0S i1KGSb0S) {
        if (net.one97.paytm.scanner.utils.H8UuVVi.aXYSYCVY()) {
            net.one97.paytm.scanner.QRHandler.HicDZW.eszJ2B0a.gA0EO(Boolean.valueOf(i1KGSb0S.eLbhX59K().qLLw0g()));
        } else {
            net.one97.paytm.scanner.QRHandler.HicDZW hicDZW = net.one97.paytm.scanner.QRHandler.HicDZW.eszJ2B0a;
            hicDZW.gA0EO(Boolean.valueOf(i1KGSb0S.eLbhX59K().qLLw0g()));
            hicDZW.jdF33N(i1KGSb0S.dUI84());
        }
        QrScanSessionLogger.getInstance().sendScanCompletedPulseEvent(i1KGSb0S.ivfTYNl(), i1KGSb0S.dUI84(), i1KGSb0S.osx7Pl0E(), this.qLLw0g, i1KGSb0S.qLLw0g());
        QrScanSessionLogger.getInstance().sendScanResolvedHawkeyeEvent(i1KGSb0S.ivfTYNl(), i1KGSb0S.dUI84(), i1KGSb0S.osx7Pl0E(), this.qLLw0g, true, i1KGSb0S.eLbhX59K(), this.eszJ2B0a);
        fk0tr(i1KGSb0S, Fm.AAnYcst.eszJ2B0a.eLbhX59K());
    }

    public final J6.AAnYcst.MY3jR uTIfLNK0(long j10) {
        return new J6.AAnYcst.MY3jR(j10, new J6.AAnYcst.RFQ3AA8(0, 0), null, 0, null, 0L, 0, 1, false, null, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object uYRSwDm(Continuation continuation) {
        AAnYcst aAnYcst;
        UjGBKKw ujGBKKw;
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
        Object objMTWLV = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objMTWLV);
            ((Set) this.eszJ2B0a.get()).size();
            aAnYcst.L$0 = this;
            aAnYcst.label = 1;
            objMTWLV = mTWLV(aAnYcst);
            if (objMTWLV == coroutine_suspended) {
                return coroutine_suspended;
            }
            ujGBKKw = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ujGBKKw = (UjGBKKw) aAnYcst.L$0;
            ResultKt.throwOnFailure(objMTWLV);
        }
        I1KGSb0S i1KGSb0S = (I1KGSb0S) objMTWLV;
        if (i1KGSb0S == null) {
            ujGBKKw.d3penA();
        } else {
            FtzTzIH2.uTIfLNK0(aAnYcst.get$context());
            ujGBKKw.zPJpxWz = true;
            i1KGSb0S.mTWLV(Boxing.boxLong(System.currentTimeMillis() - i1KGSb0S.zDWsfFRp()));
            ujGBKKw.gA0EO(i1KGSb0S, "findAndPostBestAppropriateQR");
            ujGBKKw.nyeBEo(i1KGSb0S, false);
        }
        return Unit.INSTANCE;
    }

    public final void wtGiK9b(I1KGSb0S i1KGSb0S, boolean z10, String str) {
        Long lOZ7qYn = i1KGSb0S.oZ7qYn();
        if (lOZ7qYn != null) {
            net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a.aXYSYCVY(i1KGSb0S.ivfTYNl(), z10, lOZ7qYn.longValue(), this.qLLw0g, str);
        }
    }

    public final void yxejkub() {
        this.zPJpxWz = false;
    }

    public final void z3luKc(String str, Long l10, String str2) {
        QrData qrData = new QrData();
        qrData.setEventName("qrScanWinnerCode");
        qrData.setAction("qrScanWinnerCode");
        qrData.setQrPayload(str);
        qrData.setTrigger_point(str2);
        qrData.setIsMultiQREnabled("true");
        qrData.setFlow("true");
        if (l10 != null) {
            qrData.setScanDuration(Long.valueOf(l10.longValue()));
        }
        qrData.setScanSessionId(this.qLLw0g);
        qrData.setScannedCount(String.valueOf(((Set) this.eszJ2B0a.get()).size()));
        qrData.setFailReason(this.eszJ2B0a.toString());
        qrData.toString();
        Ec.MY3jR.eszJ2B0a().pushScanSessionHawkeyeEvent(net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a.eszJ2B0a(), qrData);
    }

    @Override // D6.AAnYcst, R6.MY3jR
    public void zDWsfFRp() {
        this.ivfTYNl.postValue(Boolean.TRUE);
        QrScanSessionLogger.getInstance().incrementDarkFrames();
    }
}
