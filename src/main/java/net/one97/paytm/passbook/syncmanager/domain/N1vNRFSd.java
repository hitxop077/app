package net.one97.paytm.passbook.syncmanager.domain;

import Hg.PaymentHistoryResponse;
import Jg.UthSearchFilterMetaDataModel;
import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.io.File;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.passbook.syncmanager.app.UTHSyncManagerWorker;
import net.one97.paytm.passbook.uthlisting.domain.usercase.JQAVH;
import net.one97.paytm.passbook.utility.BgOcqi;
import net.one97.paytm.passbook.utility.GTMLoader;
import net.one97.paytm.passbook.utility.NUIvmoc;
import p477pi.HicDZW;
import p477pi.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class N1vNRFSd {
    public final net.one97.paytm.passbook.syncmanager.domain.MY3jR aXYSYCVY;
    public String dUI84;
    public final JQAVH eLbhX59K;
    public final net.one97.paytm.passbook.syncmanager.domain.AAnYcst eszJ2B0a;
    public final Context ivfTYNl;
    public long oZ7qYn;
    public String osx7Pl0E;
    public int rjljd6i;
    public final UjGBKKw zDWsfFRp;
    public UTHSyncManagerWorker zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        Object L$0;
        Object L$1;
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return N1vNRFSd.this.new AAnYcst(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x007d  */
        /* JADX WARN: Code duplicated, block: B:29:0x009f A[PHI: r12
  0x009f: PHI (r12v14 java.lang.Object) = (r12v13 java.lang.Object), (r12v0 java.lang.Object) binds: [B:27:0x009c, B:13:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:32:0x00af A[PHI: r1 r12
  0x00af: PHI (r1v10 java.util.HashMap) = (r1v9 java.util.HashMap), (r1v16 java.util.HashMap) binds: [B:30:0x00ac, B:12:0x0025] A[DONT_GENERATE, DONT_INLINE]
  0x00af: PHI (r12v17 java.lang.Object) = (r12v16 java.lang.Object), (r12v0 java.lang.Object) binds: [B:30:0x00ac, B:12:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:34:0x00b7  */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00c1, code lost:
        
            if (r12.c1pvtY(r1, r11) == r0) goto L36;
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
                r2 = 5
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 1
                r7 = 0
                if (r1 == 0) goto L47
                if (r1 == r6) goto L3f
                if (r1 == r5) goto L33
                if (r1 == r4) goto L2e
                if (r1 == r3) goto L25
                if (r1 != r2) goto L1d
                kotlin.ResultKt.throwOnFailure(r12)
                goto Lc4
            L1d:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L25:
                java.lang.Object r1 = r11.L$0
                java.util.HashMap r1 = (java.util.HashMap) r1
                kotlin.ResultKt.throwOnFailure(r12)
                goto Laf
            L2e:
                kotlin.ResultKt.throwOnFailure(r12)
                goto L9f
            L33:
                java.lang.Object r1 = r11.L$1
                java.lang.Integer r1 = (java.lang.Integer) r1
                java.lang.Object r5 = r11.L$0
                Kh.MY3jR r5 = (Kh.MY3jR) r5
                kotlin.ResultKt.throwOnFailure(r12)
                goto L81
            L3f:
                java.lang.Object r1 = r11.L$0
                Kh.MY3jR r1 = (Kh.MY3jR) r1
                kotlin.ResultKt.throwOnFailure(r12)
                goto L68
            L47:
                kotlin.ResultKt.throwOnFailure(r12)
                net.one97.paytm.passbook.syncmanager.domain.N1vNRFSd r12 = net.one97.paytm.passbook.syncmanager.domain.N1vNRFSd.this
                boolean r12 = net.one97.paytm.passbook.syncmanager.domain.N1vNRFSd.zDWsfFRp(r12)
                if (r12 == 0) goto Lc4
                Kh.MY3jR r12 = Kh.MY3jR.eszJ2B0a
                net.one97.paytm.passbook.syncmanager.domain.N1vNRFSd r1 = net.one97.paytm.passbook.syncmanager.domain.N1vNRFSd.this
                net.one97.paytm.passbook.syncmanager.domain.MY3jR r1 = r1.rJCQt16()
                r11.L$0 = r12
                r11.label = r6
                java.lang.Object r1 = r1.aXYSYCVY(r11)
                if (r1 != r0) goto L65
                goto Lc3
            L65:
                r10 = r1
                r1 = r12
                r12 = r10
            L68:
                java.lang.Integer r12 = (java.lang.Integer) r12
                net.one97.paytm.passbook.syncmanager.domain.N1vNRFSd r6 = net.one97.paytm.passbook.syncmanager.domain.N1vNRFSd.this
                net.one97.paytm.passbook.syncmanager.domain.MY3jR r6 = r6.rJCQt16()
                r11.L$0 = r1
                r11.L$1 = r12
                r11.label = r5
                java.lang.Object r5 = r6.eszJ2B0a(r11)
                if (r5 != r0) goto L7d
                goto Lc3
            L7d:
                r10 = r1
                r1 = r12
                r12 = r5
                r5 = r10
            L81:
                java.lang.Number r12 = (java.lang.Number) r12
                long r8 = r12.longValue()
                net.one97.paytm.passbook.syncmanager.domain.N1vNRFSd r12 = net.one97.paytm.passbook.syncmanager.domain.N1vNRFSd.this
                int r12 = net.one97.paytm.passbook.syncmanager.domain.N1vNRFSd.osx7Pl0E(r12)
                r5.eszJ2B0a(r1, r8, r12)
                net.one97.paytm.passbook.syncmanager.domain.N1vNRFSd r12 = net.one97.paytm.passbook.syncmanager.domain.N1vNRFSd.this
                r11.L$0 = r7
                r11.L$1 = r7
                r11.label = r4
                java.lang.Object r12 = net.one97.paytm.passbook.syncmanager.domain.N1vNRFSd.ivfTYNl(r12, r11)
                if (r12 != r0) goto L9f
                goto Lc3
            L9f:
                r1 = r12
                java.util.HashMap r1 = (java.util.HashMap) r1
                net.one97.paytm.passbook.syncmanager.domain.N1vNRFSd r12 = net.one97.paytm.passbook.syncmanager.domain.N1vNRFSd.this
                r11.L$0 = r1
                r11.label = r3
                java.lang.Object r12 = net.one97.paytm.passbook.syncmanager.domain.N1vNRFSd.eLbhX59K(r12, r11)
                if (r12 != r0) goto Laf
                goto Lc3
            Laf:
                java.lang.Boolean r12 = (java.lang.Boolean) r12
                boolean r12 = r12.booleanValue()
                if (r12 == 0) goto Lc4
                net.one97.paytm.passbook.syncmanager.domain.N1vNRFSd r12 = net.one97.paytm.passbook.syncmanager.domain.N1vNRFSd.this
                r11.L$0 = r7
                r11.label = r2
                java.lang.Object r12 = net.one97.paytm.passbook.syncmanager.domain.N1vNRFSd.dUI84(r12, r1, r11)
                if (r12 != r0) goto Lc4
            Lc3:
                return r0
            Lc4:
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.syncmanager.domain.N1vNRFSd.AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return N1vNRFSd.this.c1pvtY(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return N1vNRFSd.this.q1ORKN(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return N1vNRFSd.this.n84TFkA9(this);
        }
    }

    public N1vNRFSd(net.one97.paytm.passbook.syncmanager.domain.AAnYcst fetchPaymentHistoryBackgroundUseCase, net.one97.paytm.passbook.syncmanager.domain.MY3jR cachePaymentHistoryUseCase, JQAVH metadataUseCase, UjGBKKw dispatcherIo, Context context) {
        Intrinsics.checkNotNullParameter(fetchPaymentHistoryBackgroundUseCase, "fetchPaymentHistoryBackgroundUseCase");
        Intrinsics.checkNotNullParameter(cachePaymentHistoryUseCase, "cachePaymentHistoryUseCase");
        Intrinsics.checkNotNullParameter(metadataUseCase, "metadataUseCase");
        Intrinsics.checkNotNullParameter(dispatcherIo, "dispatcherIo");
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = fetchPaymentHistoryBackgroundUseCase;
        this.aXYSYCVY = cachePaymentHistoryUseCase;
        this.eLbhX59K = metadataUseCase;
        this.zDWsfFRp = dispatcherIo;
        this.ivfTYNl = context;
    }

    public static final Unit uTIfLNK0(UthSearchFilterMetaDataModel it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Unit.INSTANCE;
    }

    public static final Unit uYRSwDm() {
        return Unit.INSTANCE;
    }

    public final void bsO5Vo(JsonObject jsonObject) {
        if (jsonObject == null) {
            com.paytm.taskpilot.JQAVH.eszJ2B0a.eszJ2B0a(net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext()).eLbhX59K("UTH_SYNC_MGR");
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005f A[PHI: r2 r12 r13
  0x005f: PHI (r2v5 net.one97.paytm.passbook.syncmanager.domain.N1vNRFSd) = 
  (r2v8 net.one97.paytm.passbook.syncmanager.domain.N1vNRFSd)
  (r2v13 net.one97.paytm.passbook.syncmanager.domain.N1vNRFSd)
 binds: [B:28:0x0096, B:18:0x0054] A[DONT_GENERATE, DONT_INLINE]
  0x005f: PHI (r12v13 java.util.HashMap) = (r12v16 java.util.HashMap), (r12v21 java.util.HashMap) binds: [B:28:0x0096, B:18:0x0054] A[DONT_GENERATE, DONT_INLINE]
  0x005f: PHI (r13v7 java.lang.Object) = (r13v18 java.lang.Object), (r13v1 java.lang.Object) binds: [B:28:0x0096, B:18:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x0080 A[PHI: r2 r12 r13
  0x0080: PHI (r2v8 net.one97.paytm.passbook.syncmanager.domain.N1vNRFSd) = 
  (r2v9 net.one97.paytm.passbook.syncmanager.domain.N1vNRFSd)
  (r2v11 net.one97.paytm.passbook.syncmanager.domain.N1vNRFSd)
 binds: [B:23:0x007c, B:20:0x0062] A[DONT_GENERATE, DONT_INLINE]
  0x0080: PHI (r12v16 java.util.HashMap) = (r12v17 java.util.HashMap), (r12v19 java.util.HashMap) binds: [B:23:0x007c, B:20:0x0062] A[DONT_GENERATE, DONT_INLINE]
  0x0080: PHI (r13v14 java.lang.Object) = (r13v19 java.lang.Object), (r13v1 java.lang.Object) binds: [B:23:0x007c, B:20:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x0088  */
    /* JADX WARN: Code duplicated, block: B:32:0x009f  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:45:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x00fe -> B:22:0x0072). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c1pvtY(java.util.HashMap r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.syncmanager.domain.N1vNRFSd.c1pvtY(java.util.HashMap, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final JsonObject jAM6dcNA() {
        return HicDZW.eszJ2B0a.zPJpxWz(net.one97.paytm.passbook.uthlisting.ui.view.MY3jR.PASSBOOK_HOME);
    }

    public final String mTWLV(HashMap map) {
        String strEszJ2B0a;
        return (map == null || (strEszJ2B0a = XbU7b.eszJ2B0a.eszJ2B0a(map)) == null) ? GTMLoader.eszJ2B0a.vtWRdB6() : strEszJ2B0a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n84TFkA9(Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        Kh.MY3jR mY3jR;
        N1vNRFSd n1vNRFSd;
        Integer num;
        N1vNRFSd n1vNRFSd2;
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
        Object obj = rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa8.label;
        boolean z10 = false;
        if (i11 != 0) {
            if (i11 == 1) {
                mY3jR = (Kh.MY3jR) rfq3aa8.L$1;
                n1vNRFSd = (N1vNRFSd) rfq3aa8.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                num = (Integer) rfq3aa8.L$2;
                mY3jR = (Kh.MY3jR) rfq3aa8.L$1;
                n1vNRFSd2 = (N1vNRFSd) rfq3aa8.L$0;
                ResultKt.throwOnFailure(obj);
            }
            mY3jR.aXYSYCVY(num, ((Number) obj).longValue(), n1vNRFSd2.rjljd6i);
            n1vNRFSd2.rjljd6i = 0;
            net.one97.paytm.passbook.AAnYcst.aXYSYCVY().cancelPassbookSyncWorker();
            return Boxing.boxBoolean(z10);
        }
        ResultKt.throwOnFailure(obj);
        UTHSyncManagerWorker uTHSyncManagerWorker = this.zPJpxWz;
        if (uTHSyncManagerWorker == null || !uTHSyncManagerWorker.isStopped()) {
            BgOcqi bgOcqi = BgOcqi.eszJ2B0a;
            long jEszJ2B0a = bgOcqi.eszJ2B0a() - this.oZ7qYn;
            GTMLoader gTMLoader = GTMLoader.eszJ2B0a;
            if (jEszJ2B0a < gTMLoader.tF6en9aP() - gTMLoader.rjljd6i()) {
                if (HicDZW.eszJ2B0a.eImdmIyv()) {
                    bgOcqi.eszJ2B0a();
                    Kh.MY3jR mY3jR2 = Kh.MY3jR.eszJ2B0a;
                    net.one97.paytm.passbook.syncmanager.domain.MY3jR mY3jR3 = this.aXYSYCVY;
                    rfq3aa8.L$0 = this;
                    rfq3aa8.L$1 = mY3jR2;
                    rfq3aa8.label = 1;
                    Object objAXYSYCVY = mY3jR3.aXYSYCVY(rfq3aa8);
                    if (objAXYSYCVY != coroutine_suspended) {
                        mY3jR = mY3jR2;
                        obj = objAXYSYCVY;
                        n1vNRFSd = this;
                    }
                    return coroutine_suspended;
                }
                z10 = true;
            }
        }
        return Boxing.boxBoolean(z10);
        Integer num2 = (Integer) obj;
        net.one97.paytm.passbook.syncmanager.domain.MY3jR mY3jR4 = n1vNRFSd.aXYSYCVY;
        rfq3aa8.L$0 = n1vNRFSd;
        rfq3aa8.L$1 = mY3jR;
        rfq3aa8.L$2 = num2;
        rfq3aa8.label = 2;
        Object objEszJ2B0a = mY3jR4.eszJ2B0a(rfq3aa8);
        if (objEszJ2B0a != coroutine_suspended) {
            num = num2;
            obj = objEszJ2B0a;
            n1vNRFSd2 = n1vNRFSd;
            mY3jR.aXYSYCVY(num, ((Number) obj).longValue(), n1vNRFSd2.rjljd6i);
            n1vNRFSd2.rjljd6i = 0;
            net.one97.paytm.passbook.AAnYcst.aXYSYCVY().cancelPassbookSyncWorker();
            return Boxing.boxBoolean(z10);
        }
        return coroutine_suspended;
    }

    public final Object oZ7qYn(Continuation continuation) {
        try {
            if (HicDZW.eszJ2B0a.oyaOvpOs() == null) {
                p263ii.AAnYcst.aXYSYCVY(p263ii.AAnYcst.eszJ2B0a, p263ii.MY3jR.BG_SYNC_NO_DELTA_PREF, false, null, null, 14, null);
                net.one97.paytm.passbook.AAnYcst.aXYSYCVY().deleteUthCacheData(true);
            }
            return Boxing.boxBoolean(true);
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            return Boxing.boxBoolean(false);
        }
    }

    public final Object oyaOvpOs(UTHSyncManagerWorker uTHSyncManagerWorker, Continuation continuation) {
        this.zPJpxWz = uTHSyncManagerWorker;
        this.oZ7qYn = BgOcqi.eszJ2B0a.eszJ2B0a();
        Object objRjljd6i = Lx1jI.aXYSYCVY(YcaGN.eszJ2B0a(this.zDWsfFRp), null, null, new AAnYcst(null), 3, null).rjljd6i(continuation);
        return objRjljd6i == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRjljd6i : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object q1ORKN(Continuation continuation) {
        MY3jR mY3jR;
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
        MY3jR mY3jR2 = mY3jR;
        Object objZPJpxWz = mY3jR2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objZPJpxWz);
            String str = this.osx7Pl0E;
            if (str != null) {
                net.one97.paytm.passbook.metadata.RFQ3AA8 rfq3aa8 = net.one97.paytm.passbook.metadata.RFQ3AA8.eszJ2B0a;
                Function1 function1 = new Function1() { // from class: net.one97.paytm.passbook.syncmanager.domain.RFQ3AA8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return N1vNRFSd.uTIfLNK0((UthSearchFilterMetaDataModel) obj);
                    }
                };
                Function0 function0 = new Function0() { // from class: net.one97.paytm.passbook.syncmanager.domain.LNd998w
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return N1vNRFSd.uYRSwDm();
                    }
                };
                UjGBKKw ujGBKKw = this.zDWsfFRp;
                JQAVH jqavh = this.eLbhX59K;
                String str2 = this.dUI84;
                mY3jR2.label = 1;
                objZPJpxWz = rfq3aa8.zPJpxWz(function1, function0, ujGBKKw, jqavh, false, false, str, str2, false, false, mY3jR2);
                if (objZPJpxWz == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return null;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objZPJpxWz);
        UthSearchFilterMetaDataModel uthSearchFilterMetaDataModel = (UthSearchFilterMetaDataModel) objZPJpxWz;
        if (uthSearchFilterMetaDataModel != null) {
            return uthSearchFilterMetaDataModel.getRoutingInfo();
        }
        return null;
    }

    public final boolean qLLw0g() {
        return rjljd6i() && zPJpxWz();
    }

    public final net.one97.paytm.passbook.syncmanager.domain.MY3jR rJCQt16() {
        return this.aXYSYCVY;
    }

    public final boolean rjljd6i() {
        File dataDirectory = Environment.getDataDirectory();
        Intrinsics.checkNotNullExpressionValue(dataDirectory, "getDataDirectory(...)");
        StatFs statFs = new StatFs(dataDirectory.getPath());
        long blockSizeLong = statFs.getBlockSizeLong();
        long availableBlocksLong = statFs.getAvailableBlocksLong();
        long blockCountLong = statFs.getBlockCountLong();
        Kh.AAnYcst aAnYcst = Kh.AAnYcst.eszJ2B0a;
        long jEszJ2B0a = aAnYcst.eszJ2B0a(availableBlocksLong * blockSizeLong);
        aAnYcst.eszJ2B0a(blockCountLong * blockSizeLong);
        return jEszJ2B0a >= ((long) GTMLoader.eszJ2B0a.k85yoboL());
    }

    public final JsonObject rtsRj() {
        JsonObject jsonObjectJAM6dcNA = jAM6dcNA();
        if (jsonObjectJAM6dcNA == null) {
            jsonObjectJAM6dcNA = new JsonObject();
            jsonObjectJAM6dcNA.addProperty(CJRConstants.PAGE_NO, (Number) 1);
        }
        jsonObjectJAM6dcNA.addProperty("invalidateVersion", Integer.valueOf(HicDZW.eszJ2B0a.rJCQt16()));
        return jsonObjectJAM6dcNA;
    }

    public final void sMxPLer(PaymentHistoryResponse paymentHistoryResponse) {
        HicDZW hicDZW = HicDZW.eszJ2B0a;
        hicDZW.fk0tr(net.one97.paytm.passbook.uthlisting.ui.view.MY3jR.PASSBOOK_HOME, paymentHistoryResponse);
        JsonElement paginationParams = paymentHistoryResponse != null ? paymentHistoryResponse.getPaginationParams() : null;
        JsonObject jsonObject = paginationParams instanceof JsonObject ? (JsonObject) paginationParams : null;
        JsonElement extendedInfo = paymentHistoryResponse != null ? paymentHistoryResponse.getExtendedInfo() : null;
        hicDZW.sgXstV(jsonObject, extendedInfo instanceof JsonObject ? (JsonObject) extendedInfo : null);
    }

    public final Object yxejkub(String str, Continuation continuation) {
        String str2;
        this.rjljd6i++;
        String str3 = this.osx7Pl0E;
        if (str3 == null || (str2 = this.dUI84) == null) {
            return null;
        }
        Object objEszJ2B0a = this.eszJ2B0a.eszJ2B0a(rtsRj(), str3, str, str2, "bg_app_sync", continuation);
        return objEszJ2B0a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEszJ2B0a : (PaymentHistoryResponse) objEszJ2B0a;
    }

    public final boolean zPJpxWz() {
        String str;
        this.dUI84 = NUIvmoc.uTIfLNK0(this.ivfTYNl);
        String strQ1ORKN = NUIvmoc.q1ORKN(this.ivfTYNl);
        this.osx7Pl0E = strQ1ORKN;
        return (strQ1ORKN == null || strQ1ORKN.length() == 0 || (str = this.dUI84) == null || str.length() == 0) ? false : true;
    }
}
