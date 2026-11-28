package net.one97.paytm.network;

import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.utils.PI2oT3rO;
import p497q7.ZQB7k;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class LNd998w {
    public IDClkQ0 zDWsfFRp;
    public final String eszJ2B0a = "DataTrackerAndUpdaterInInterval";
    public final CopyOnWriteArrayList aXYSYCVY = new CopyOnWriteArrayList();
    public final ConcurrentLinkedQueue eLbhX59K = new ConcurrentLinkedQueue();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LNd998w.this.new MY3jR(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0034  */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0049, code lost:
        
            if (r7.uTIfLNK0(r6) == r0) goto L16;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0049 -> B:17:0x004c). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r7)
                goto L4c
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1a:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L34
            L1e:
                kotlin.ResultKt.throwOnFailure(r7)
            L21:
                net.one97.paytm.network.LNd998w r7 = net.one97.paytm.network.LNd998w.this
                net.one97.paytm.network.LNd998w.aXYSYCVY(r7)
                java.lang.System.currentTimeMillis()
                r6.label = r3
                r4 = 5000(0x1388, double:2.4703E-320)
                java.lang.Object r7 = kotlinx.coroutines.VX4rr.aXYSYCVY(r4, r6)
                if (r7 != r0) goto L34
                goto L4b
            L34:
                net.one97.paytm.network.LNd998w r7 = net.one97.paytm.network.LNd998w.this
                net.one97.paytm.network.LNd998w.aXYSYCVY(r7)
                java.lang.System.currentTimeMillis()
                net.one97.paytm.network.LNd998w r7 = net.one97.paytm.network.LNd998w.this
                net.one97.paytm.network.LNd998w.eLbhX59K(r7)
                net.one97.paytm.network.LNd998w r7 = net.one97.paytm.network.LNd998w.this
                r6.label = r2
                java.lang.Object r7 = net.one97.paytm.network.LNd998w.zDWsfFRp(r7, r6)
                if (r7 != r0) goto L4c
            L4b:
                return r0
            L4c:
                net.one97.paytm.network.LNd998w r7 = net.one97.paytm.network.LNd998w.this
                net.one97.paytm.network.N1vNRFSd r7 = net.one97.paytm.network.LNd998w.eszJ2B0a(r7)
                if (r7 != 0) goto L5c
                net.one97.paytm.network.LNd998w r7 = net.one97.paytm.network.LNd998w.this
                net.one97.paytm.network.LNd998w.aXYSYCVY(r7)
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            L5c:
                net.one97.paytm.network.LNd998w r7 = net.one97.paytm.network.LNd998w.this
                net.one97.paytm.network.LNd998w.aXYSYCVY(r7)
                java.lang.System.currentTimeMillis()
                goto L21
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.network.LNd998w.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void dUI84(RFQ3AA8 rfq3aa8) {
        this.aXYSYCVY.remove(rfq3aa8);
    }

    public final void ivfTYNl(RFQ3AA8 data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.aXYSYCVY.add(data);
    }

    public final void mTWLV() {
        IDClkQ0 iDClkQ0 = this.zDWsfFRp;
        if (iDClkQ0 == null || !iDClkQ0.isActive()) {
            this.zDWsfFRp = kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new MY3jR(null), 3, null);
        }
    }

    public final N1vNRFSd oZ7qYn() {
        return (N1vNRFSd) this.eLbhX59K.poll();
    }

    public final void osx7Pl0E(N1vNRFSd data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.eLbhX59K.add(data);
        mTWLV();
    }

    public final void q1ORKN() {
        while (true) {
            N1vNRFSd n1vNRFSdZPJpxWz = zPJpxWz();
            if (n1vNRFSdZPJpxWz == null || n1vNRFSdZPJpxWz.eLbhX59K() > ZQB7k.eszJ2B0a.ivfTYNl()) {
                n1vNRFSdZPJpxWz = null;
            }
            if (n1vNRFSdZPJpxWz == null) {
                return;
            }
            RFQ3AA8 rfq3aa8Rjljd6i = rjljd6i(n1vNRFSdZPJpxWz.zDWsfFRp());
            if (rfq3aa8Rjljd6i != null) {
                rJCQt16(n1vNRFSdZPJpxWz, rfq3aa8Rjljd6i);
                dUI84(rfq3aa8Rjljd6i);
            }
            yxejkub(n1vNRFSdZPJpxWz);
            oZ7qYn();
        }
    }

    public final Long qLLw0g() {
        RFQ3AA8 rfq3aa8UYRSwDm = uYRSwDm();
        if (rfq3aa8UYRSwDm != null) {
            return Long.valueOf(rfq3aa8UYRSwDm.eLbhX59K());
        }
        return null;
    }

    public final void rJCQt16(N1vNRFSd n1vNRFSd, RFQ3AA8 rfq3aa8) {
        String str = (String) rfq3aa8.eszJ2B0a().get(XbU7b.KEY1);
        if (str != null) {
            n1vNRFSd.ivfTYNl().zgyCN88q(str);
        }
        String str2 = (String) rfq3aa8.eszJ2B0a().get(XbU7b.KEY2);
        if (str2 != null) {
            n1vNRFSd.ivfTYNl().ax4dV(str2);
        }
    }

    public final RFQ3AA8 rjljd6i(String str) {
        Object next;
        Iterator it2 = this.aXYSYCVY.iterator();
        while (it2.hasNext()) {
            next = it2.next();
            if (Intrinsics.areEqual(((RFQ3AA8) next).aXYSYCVY(), str)) {
                return (RFQ3AA8) next;
            }
        }
        next = null;
        return (RFQ3AA8) next;
    }

    public final Object uTIfLNK0(Continuation continuation) {
        while (qLLw0g() != null) {
            Long lQLLw0g = qLLw0g();
            if ((lQLLw0g != null ? lQLLw0g.longValue() : ZQB7k.eszJ2B0a.ivfTYNl()) > ZQB7k.eszJ2B0a.ivfTYNl()) {
                break;
            }
            RFQ3AA8 rfq3aa8UYRSwDm = uYRSwDm();
            if (rfq3aa8UYRSwDm != null) {
                dUI84(rfq3aa8UYRSwDm);
            }
        }
        return Unit.INSTANCE;
    }

    public final RFQ3AA8 uYRSwDm() {
        if (this.aXYSYCVY.isEmpty()) {
            return null;
        }
        return (RFQ3AA8) this.aXYSYCVY.get(0);
    }

    public final void yxejkub(N1vNRFSd eventData) {
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        PI2oT3rO.qLLw0g(eventData.ivfTYNl(), eventData.aXYSYCVY(), eventData.eszJ2B0a());
    }

    public final N1vNRFSd zPJpxWz() {
        return (N1vNRFSd) this.eLbhX59K.peek();
    }
}
