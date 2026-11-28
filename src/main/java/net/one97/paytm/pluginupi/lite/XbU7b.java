package net.one97.paytm.pluginupi.lite;

import Mj.UpiLrnDetails;
import android.content.Context;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class XbU7b {
    public static final XbU7b eszJ2B0a = new XbU7b();
    public static final Lazy aXYSYCVY = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.pluginupi.lite.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return XbU7b.rjljd6i();
        }
    });
    public static final int eLbhX59K = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2<Boolean, net.one97.paytm.pluginupi.common.network.N1vNRFSd, Unit> $callback;
        final /* synthetic */ Context $context;
        final /* synthetic */ String $responseCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(Context context, String str, Function2<? super Boolean, ? super net.one97.paytm.pluginupi.common.network.N1vNRFSd, Unit> function2, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$responseCode = str;
            this.$callback = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(Context context, String str, Function2 function2, net.one97.paytm.pluginupi.common.utils.GMtmhHQ gMtmhHQ) {
            if (gMtmhHQ instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.MY3jR) {
                net.one97.paytm.pluginupi.common.utils.GMtmhHQ.MY3jR mY3jR = (net.one97.paytm.pluginupi.common.utils.GMtmhHQ.MY3jR) gMtmhHQ;
                net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = (net.one97.paytm.pluginupi.common.network.N1vNRFSd) mY3jR.eLbhX59K();
                if (n1vNRFSd != null) {
                    n1vNRFSd.getAlertMessage();
                }
                XbU7b xbU7b = XbU7b.eszJ2B0a;
                net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd2 = (net.one97.paytm.pluginupi.common.network.N1vNRFSd) mY3jR.eLbhX59K();
                xbU7b.uTIfLNK0(context, str, false, "Failed to get LRN details: " + (n1vNRFSd2 != null ? n1vNRFSd2.getAlertMessage() : null));
                if (function2 != null) {
                    function2.invoke(Boolean.FALSE, mY3jR.eLbhX59K());
                }
            } else {
                if (!(gMtmhHQ instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst)) {
                    throw new NoWhenBranchMatchedException();
                }
                XbU7b.eszJ2B0a.qLLw0g(context, str, (UpiLrnDetails) ((net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) gMtmhHQ).eLbhX59K(), function2);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$context, this.$responseCode, this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                net.one97.paytm.pluginupi.AAnYcst aAnYcst = new net.one97.paytm.pluginupi.AAnYcst("LiteKeyRecovery", "LITE_KEY_RECOVERY", null, null, null, null, 60, null);
                net.one97.paytm.pluginupi.GU39Hcg gU39Hcg = net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a;
                final Context context = this.$context;
                final String str = this.$responseCode;
                final Function2<Boolean, net.one97.paytm.pluginupi.common.network.N1vNRFSd, Unit> function2 = this.$callback;
                gU39Hcg.oyaOvpOs(context, aAnYcst, new Function1() { // from class: net.one97.paytm.pluginupi.lite.N1vNRFSd
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return XbU7b.MY3jR.invokeSuspend$lambda$0(context, str, function2, (net.one97.paytm.pluginupi.common.utils.GMtmhHQ) obj2);
                    }
                });
            } catch (Exception e10) {
                e10.getMessage();
                XbU7b.eszJ2B0a.uTIfLNK0(this.$context, this.$responseCode, false, "Exception: " + e10.getMessage());
                Function2<Boolean, net.one97.paytm.pluginupi.common.network.N1vNRFSd, Unit> function3 = this.$callback;
                if (function3 != null) {
                    function3.invoke(Boxing.boxBoolean(false), null);
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v8 java.util.List, still in use, count: 1, list:
          (r2v8 java.util.List) from 0x003a: MOVE (r2v9 java.util.List) = (r2v8 java.util.List) A[Catch: Exception -> 0x004a] (LINE:59)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.simplifyMoveInsns(CodeShrinkVisitor.java:288)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkMethod(CodeShrinkVisitor.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.processForceInlineInsns(RegionMakerVisitor.java:43)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:29)
        */
    public static final void dUI84(android.content.Context r1, boolean r2, java.lang.String r3, java.lang.String r4, kotlin.jvm.functions.Function2 r5) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            if (r2 != 0) goto L8
            return
        L8:
            net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader r2 = net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader.pv6OM()     // Catch: java.lang.Exception -> L4a
            boolean r2 = r2.c7h0nDNJ(r1)     // Catch: java.lang.Exception -> L4a
            if (r2 != 0) goto L13
            return
        L13:
            java.lang.String r2 = "FAILURE"
            r0 = 1
            boolean r2 = kotlin.text.StringsKt.equals(r2, r3, r0)     // Catch: java.lang.Exception -> L4a
            if (r2 != 0) goto L1d
            return
        L1d:
            if (r4 == 0) goto L6c
            int r2 = r4.length()     // Catch: java.lang.Exception -> L4a
            if (r2 != 0) goto L26
            goto L6c
        L26:
            net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader r2 = net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader.pv6OM()     // Catch: java.lang.Exception -> L4a
            java.util.List r2 = r2.xAepMXB()     // Catch: java.lang.Exception -> L4a
            r3 = r2
            java.util.Collection r3 = (java.util.Collection) r3     // Catch: java.lang.Exception -> L4a
            if (r3 == 0) goto L6c
            boolean r3 = r3.isEmpty()     // Catch: java.lang.Exception -> L4a
            if (r3 == 0) goto L3a
            goto L6c
        L3a:
            java.lang.Iterable r2 = (java.lang.Iterable) r2     // Catch: java.lang.Exception -> L4a
            boolean r3 = r2 instanceof java.util.Collection     // Catch: java.lang.Exception -> L4a
            if (r3 == 0) goto L4c
            r3 = r2
            java.util.Collection r3 = (java.util.Collection) r3     // Catch: java.lang.Exception -> L4a
            boolean r3 = r3.isEmpty()     // Catch: java.lang.Exception -> L4a
            if (r3 == 0) goto L4c
            goto L6c
        L4a:
            r1 = move-exception
            goto L6d
        L4c:
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Exception -> L4a
        L50:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Exception -> L4a
            if (r3 == 0) goto L6c
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Exception -> L4a
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Exception -> L4a
            if (r3 == 0) goto L50
            boolean r3 = kotlin.text.StringsKt.equals(r3, r4, r0)     // Catch: java.lang.Exception -> L4a
            if (r3 != r0) goto L50
            net.one97.paytm.pluginupi.lite.XbU7b r2 = net.one97.paytm.pluginupi.lite.XbU7b.eszJ2B0a     // Catch: java.lang.Exception -> L4a
            r2.yxejkub(r1, r4)     // Catch: java.lang.Exception -> L4a
            rJCQt16(r1, r4, r5)     // Catch: java.lang.Exception -> L4a
        L6c:
            return
        L6d:
            r1.getMessage()
            if (r5 == 0) goto L78
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r2 = 0
            r5.invoke(r1, r2)
        L78:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.pluginupi.lite.XbU7b.dUI84(android.content.Context, boolean, java.lang.String, java.lang.String, kotlin.jvm.functions.Function2):void");
    }

    public static final void mTWLV(String str, Context context) {
        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
        if (rfq3aa8Osx7Pl0E != null) {
            rfq3aa8Osx7Pl0E.ceTXybVl("Lite Key Recovery Triggered", p746yj.Lx1jI.eszJ2B0a.osx7Pl0E(), p746yj.GU39Hcg.eszJ2B0a.yxejkub(), "TPAP_MONEYTRANSFER", "LiteKeyRecovery", str, "LITE_KEY_RECOVERY");
        }
        p688wj.O5Z56VT6.dUI84(p688wj.O5Z56VT6.eszJ2B0a, context, p688wj.HicDZW.LOCAL, p688wj.GU39Hcg.ImplicitEvent, "LiteKeyRecovery", p688wj.N1vNRFSd.SUCCESS, new p688wj.Lx1jI("LiteKeyRecoveryTriggered", "responseCode: " + str + ", flow: LITE_KEY_RECOVERY"), new p688wj.JQAVH("LITE_KEY_RECOVERY"), null, null, null, "LITE_KEY_RECOVERY", 896, null);
    }

    public static /* synthetic */ void oZ7qYn(Context context, boolean z10, String str, String str2, Function2 function2, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            function2 = null;
        }
        dUI84(context, z10, str, str2, function2);
    }

    public static final Unit q1ORKN(Context context, String str, Function2 function2, boolean z10, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        if (z10) {
            eszJ2B0a.uTIfLNK0(context, str, true, null);
        } else {
            if (n1vNRFSd != null) {
                n1vNRFSd.getAlertMessage();
            }
            eszJ2B0a.uTIfLNK0(context, str, false, "CreateLRN failed: " + (n1vNRFSd != null ? n1vNRFSd.getAlertMessage() : null));
        }
        if (function2 != null) {
            function2.invoke(Boolean.valueOf(z10), n1vNRFSd);
        }
        return Unit.INSTANCE;
    }

    public static final void rJCQt16(Context context, String str, Function2 function2) {
        Intrinsics.checkNotNullParameter(context, "context");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new MY3jR(context, str, function2, null), 3, null);
    }

    public static final ExecutorService rjljd6i() {
        return Executors.newCachedThreadPool();
    }

    public static final void uYRSwDm(boolean z10, String str, String str2, Context context) {
        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
        if (rfq3aa8Osx7Pl0E != null) {
            String strOsx7Pl0E = p746yj.Lx1jI.eszJ2B0a.osx7Pl0E();
            p746yj.GU39Hcg gU39Hcg = p746yj.GU39Hcg.eszJ2B0a;
            String strUYRSwDm = z10 ? gU39Hcg.uYRSwDm() : gU39Hcg.uTIfLNK0();
            String strValueOf = String.valueOf(z10);
            String str3 = "";
            String str4 = str == null ? "" : str;
            if (z10) {
                str3 = "Recovery successful";
            } else if (str2 != null) {
                str3 = str2;
            }
            rfq3aa8Osx7Pl0E.ceTXybVl("Lite Key Recovery Result", strOsx7Pl0E, strUYRSwDm, "TPAP_MONEYTRANSFER", "LiteKeyRecovery", strValueOf, str4, str3);
        }
        p688wj.O5Z56VT6.dUI84(p688wj.O5Z56VT6.eszJ2B0a, context, p688wj.HicDZW.LOCAL, p688wj.GU39Hcg.ImplicitEvent, "LiteKeyRecovery", z10 ? p688wj.N1vNRFSd.SUCCESS : p688wj.N1vNRFSd.FAIL, new p688wj.Lx1jI("LiteKeyRecoveryResult", "isSuccess: " + z10 + ", responseCode: " + str + ", errorReason: " + str2), new p688wj.JQAVH("LITE_KEY_RECOVERY"), null, null, null, null, 1920, null);
    }

    public final void qLLw0g(final Context context, final String str, UpiLrnDetails upiLrnDetails, final Function2 function2) {
        try {
            UpiPluginUPILiteInteractor.eszJ2B0a.iQJlO(upiLrnDetails, new Function2() { // from class: net.one97.paytm.pluginupi.lite.LNd998w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return XbU7b.q1ORKN(context, str, function2, ((Boolean) obj).booleanValue(), (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj2);
                }
            });
        } catch (Exception e10) {
            e10.getMessage();
            uTIfLNK0(context, str, false, "Exception: " + e10.getMessage());
            if (function2 != null) {
                function2.invoke(Boolean.FALSE, null);
            }
        }
    }

    public final void uTIfLNK0(final Context context, final String str, final boolean z10, final String str2) {
        try {
            zPJpxWz().execute(new Runnable() { // from class: net.one97.paytm.pluginupi.lite.RFQ3AA8
                @Override // java.lang.Runnable
                public final void run() {
                    XbU7b.uYRSwDm(z10, str, str2, context);
                }
            });
        } catch (Exception e10) {
            net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
        }
    }

    public final void yxejkub(final Context context, final String str) {
        try {
            zPJpxWz().execute(new Runnable() { // from class: net.one97.paytm.pluginupi.lite.AAnYcst
                @Override // java.lang.Runnable
                public final void run() {
                    XbU7b.mTWLV(str, context);
                }
            });
        } catch (Exception e10) {
            net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
        }
    }

    public final ExecutorService zPJpxWz() {
        Object value = aXYSYCVY.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ExecutorService) value;
    }
}
