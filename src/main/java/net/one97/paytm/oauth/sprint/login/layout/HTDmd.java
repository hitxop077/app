package net.one97.paytm.oauth.sprint.login.layout;

import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.runtime.WEiZIW;
import com.paytm.sprint.sdk.sdui.actions.Action;
import com.paytm.sprint.sdk.sdui.actions.ActionDispatcher;
import com.paytm.sprint.sdk.sdui.actions.DefaultStateProvider;
import com.paytm.sprint.sdk.sdui.actions.DelegateScope;
import com.paytm.sprint.sdk.sdui.engine.BindsValue;
import com.paytm.sprint.sdk.sdui.engine.CustomNodeParams;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class HTDmd {
    public static final float aXYSYCVY;
    public static final float q1ORKN;
    public static final float qLLw0g;
    public static final float rjljd6i;
    public static final float zPJpxWz;
    public static final HTDmd eszJ2B0a = new HTDmd();
    public static final float eLbhX59K = fxz8mb.GU39Hcg.qLLw0g(46);
    public static final float zDWsfFRp = fxz8mb.GU39Hcg.qLLw0g(5);
    public static final float ivfTYNl = fxz8mb.GU39Hcg.qLLw0g(2);
    public static final float osx7Pl0E = fxz8mb.GU39Hcg.qLLw0g((float) 26.67d);
    public static final float dUI84 = fxz8mb.GU39Hcg.qLLw0g(20);
    public static final float oZ7qYn = fxz8mb.GU39Hcg.qLLw0g(16);
    public static final float uTIfLNK0 = fxz8mb.GU39Hcg.qLLw0g((float) 0.7d);
    public static final float uYRSwDm = fxz8mb.GU39Hcg.qLLw0g(1);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ BindsValue $binds;
        final /* synthetic */ String $displayText;
        final /* synthetic */ boolean $fromKeyBoard;
        final /* synthetic */ CustomNodeParams $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(CustomNodeParams customNodeParams, BindsValue bindsValue, String str, boolean z10, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$params = customNodeParams;
            this.$binds = bindsValue;
            this.$displayText = str;
            this.$fromKeyBoard = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$params, this.$binds, this.$displayText, this.$fromKeyBoard, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                HTDmd hTDmd = HTDmd.eszJ2B0a;
                ActionDispatcher actionDispatcher = this.$params.getActionDispatcher();
                BindsValue bindsValue = this.$binds;
                String str = this.$displayText;
                boolean z10 = this.$fromKeyBoard;
                this.label = 1;
                if (hTDmd.egsKh(actionDispatcher, bindsValue, str, z10, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ List<Action> $actions;
        final /* synthetic */ BindsValue $binds;
        final /* synthetic */ ActionDispatcher $d;
        final /* synthetic */ String $mobileValue;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LNd998w(List<? extends Action> list, String str, ActionDispatcher actionDispatcher, BindsValue bindsValue, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$actions = list;
            this.$mobileValue = str;
            this.$d = actionDispatcher;
            this.$binds = bindsValue;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(this.$actions, this.$mobileValue, this.$d, this.$binds, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0048  */
        /* JADX WARN: Code duplicated, block: B:13:0x0050  */
        /* JADX WARN: Code duplicated, block: B:18:0x0093 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0091 -> B:19:0x0094). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x0048
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r25) {
            /*
                r24 = this;
                r6 = r24
                java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r6.label
                r10 = 1
                if (r0 == 0) goto L2d
                if (r0 != r10) goto L25
                java.lang.Object r0 = r6.L$3
                java.util.Iterator r0 = (java.util.Iterator) r0
                java.lang.Object r1 = r6.L$2
                com.paytm.sprint.sdk.sdui.engine.BindsValue r1 = (com.paytm.sprint.sdk.sdui.engine.BindsValue) r1
                java.lang.Object r2 = r6.L$1
                com.paytm.sprint.sdk.sdui.actions.ActionDispatcher r2 = (com.paytm.sprint.sdk.sdui.actions.ActionDispatcher) r2
                java.lang.Object r3 = r6.L$0
                java.lang.String r3 = (java.lang.String) r3
                kotlin.ResultKt.throwOnFailure(r25)
                r11 = r0
                r5 = r1
                r0 = r2
                r12 = r3
                goto L94
            L25:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L2d:
                kotlin.ResultKt.throwOnFailure(r25)
                java.util.List<com.paytm.sprint.sdk.sdui.actions.Action> r0 = r6.$actions
                java.lang.Iterable r0 = (java.lang.Iterable) r0
                java.lang.String r1 = r6.$mobileValue
                com.paytm.sprint.sdk.sdui.actions.ActionDispatcher r2 = r6.$d
                com.paytm.sprint.sdk.sdui.engine.BindsValue r3 = r6.$binds
                java.util.Iterator r0 = r0.iterator()
                r11 = r0
                r12 = r1
                r0 = r2
                r5 = r3
            L42:
                boolean r1 = r11.hasNext()
                if (r1 == 0) goto L97
                java.lang.Object r1 = r11.next()
                com.paytm.sprint.sdk.sdui.actions.Action r1 = (com.paytm.sprint.sdk.sdui.actions.Action) r1
                if (r12 == 0) goto L7d
                boolean r2 = r1 instanceof com.paytm.sprint.sdk.sdui.actions.Action.CustomSprintAction
                if (r2 == 0) goto L7d
                r13 = r1
                com.paytm.sprint.sdk.sdui.actions.Action$CustomSprintAction r13 = (com.paytm.sprint.sdk.sdui.actions.Action.CustomSprintAction) r13
                java.util.Map r1 = r13.getArgs()
                java.lang.String r2 = "value"
                kotlin.Pair r2 = kotlin.TuplesKt.to(r2, r12)
                java.util.Map r2 = kotlin.collections.MapsKt.mapOf(r2)
                java.util.Map r16 = kotlin.collections.MapsKt.plus(r1, r2)
                r22 = 251(0xfb, float:3.52E-43)
                r23 = 0
                r14 = 0
                r15 = 0
                r17 = 0
                r18 = 0
                r19 = 0
                r20 = 0
                r21 = 0
                com.paytm.sprint.sdk.sdui.actions.Action$CustomSprintAction r1 = com.paytm.sprint.sdk.sdui.actions.Action.CustomSprintAction.copy$default(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            L7d:
                r6.L$0 = r12
                r6.L$1 = r0
                r6.L$2 = r5
                r6.L$3 = r11
                r6.label = r10
                r2 = 0
                r3 = 0
                r4 = 0
                r7 = 14
                r8 = 0
                java.lang.Object r1 = com.paytm.sprint.sdk.sdui.actions.ActionDispatcher.dispatch$default(r0, r1, r2, r3, r4, r5, r6, r7, r8)
                if (r1 != r9) goto L94
                return r9
            L94:
                r6 = r24
                goto L42
            L97:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.oauth.sprint.login.layout.HTDmd.LNd998w.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ String $countryIso;
        final /* synthetic */ String $displayFromExternal;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $fieldFocused$delegate;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $fieldValue$delegate;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $lastSyncedCountryIso$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, String str2, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.runtime.FjjWA4N fjjWA4N2, androidx.compose.runtime.FjjWA4N fjjWA4N3, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$countryIso = str;
            this.$displayFromExternal = str2;
            this.$lastSyncedCountryIso$delegate = fjjWA4N;
            this.$fieldFocused$delegate = fjjWA4N2;
            this.$fieldValue$delegate = fjjWA4N3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$countryIso, this.$displayFromExternal, this.$lastSyncedCountryIso$delegate, this.$fieldFocused$delegate, this.$fieldValue$delegate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            boolean zAreEqual = Intrinsics.areEqual(this.$countryIso, HTDmd.zPJpxWz(this.$lastSyncedCountryIso$delegate));
            HTDmd.qLLw0g(this.$lastSyncedCountryIso$delegate, this.$countryIso);
            if (zAreEqual && HTDmd.oyaOvpOs(this.$fieldFocused$delegate)) {
                return Unit.INSTANCE;
            }
            if (Intrinsics.areEqual(this.$displayFromExternal, HTDmd.jAM6dcNA(this.$fieldValue$delegate).oZ7qYn())) {
                return Unit.INSTANCE;
            }
            HTDmd.rtsRj(this.$fieldValue$delegate, new androidx.compose.ui.text.input.CWlPQz9u(this.$displayFromExternal, androidx.compose.ui.text.ECK8f.eszJ2B0a(RangesKt.coerceIn(p596tg.HicDZW.eszJ2B0a.aXYSYCVY(HTDmd.jAM6dcNA(this.$fieldValue$delegate).oZ7qYn(), androidx.compose.ui.text.Kuh1mAB7.rjljd6i(HTDmd.jAM6dcNA(this.$fieldValue$delegate).dUI84()), this.$displayFromExternal), 0, this.$displayFromExternal.length())), (androidx.compose.ui.text.Kuh1mAB7) null, 4, (DefaultConstructorMarker) null));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Function3 {
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N gmzPK;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ androidx.compose.ui.text.ZTkvew3 vo5p9AUA;

        public RFQ3AA8(String str, androidx.compose.ui.text.ZTkvew3 zTkvew3, androidx.compose.runtime.FjjWA4N fjjWA4N) {
            this.njNibPNp = str;
            this.vo5p9AUA = zTkvew3;
            this.gmzPK = fjjWA4N;
        }

        public final void eszJ2B0a(Function2 inner, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            int i11;
            int i12;
            androidx.compose.runtime.SFMiYa sFMiYa2 = sFMiYa;
            Intrinsics.checkNotNullParameter(inner, "inner");
            if ((i10 & 6) == 0) {
                i11 = i10 | (sFMiYa2.aNB31q(inner) ? 4 : 2);
            } else {
                i11 = i10;
            }
            if ((i11 & 19) == 18 && sFMiYa2.aXYSYCVY()) {
                sFMiYa2.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1372413730, i11, -1, "net.one97.paytm.oauth.sprint.login.layout.LoginSprintMobileFieldNode.Render.<anonymous>.<anonymous> (LoginSprintMobileFieldNode.kt:361)");
            }
            androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.foundation.layout.Wg91SLQ.aXYSYCVY(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, HTDmd.eLbhX59K, 1, null);
            androidx.compose.ui.RFQ3AA8 rfq3aa8OZ7qYn = androidx.compose.ui.RFQ3AA8.eszJ2B0a.oZ7qYn();
            String str = this.njNibPNp;
            androidx.compose.ui.text.ZTkvew3 zTkvew3 = this.vo5p9AUA;
            androidx.compose.runtime.FjjWA4N fjjWA4N = this.gmzPK;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(rfq3aa8OZ7qYn, false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhAXYSYCVY);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
            if (sFMiYa2.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa2.rjljd6i();
            if (sFMiYa2.eImdmIyv()) {
                sFMiYa2.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYa2.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa2);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            sFMiYa2.rJCQt16(54032232);
            if (HTDmd.jAM6dcNA(fjjWA4N).oZ7qYn().length() == 0) {
                i12 = i11;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, zTkvew3, sFMiYa, 0, SDKConstants.REQUEST_CODE_SECURITY_SHIELD, 53246);
                sFMiYa2 = sFMiYa;
            } else {
                i12 = i11;
            }
            sFMiYa2.uYRSwDm();
            inner.invoke(sFMiYa2, Integer.valueOf(i12 & 14));
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((Function2) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    static {
        float f10 = 12;
        aXYSYCVY = fxz8mb.GU39Hcg.qLLw0g(f10);
        float f11 = 8;
        rjljd6i = fxz8mb.GU39Hcg.qLLw0g(f11);
        zPJpxWz = fxz8mb.GU39Hcg.qLLw0g(f10);
        qLLw0g = fxz8mb.GU39Hcg.qLLw0g(f10);
        q1ORKN = fxz8mb.GU39Hcg.qLLw0g(f11);
    }

    public static final Map d3penA(QwG7ExJ qwG7ExJ) {
        return (Map) qwG7ExJ.getValue();
    }

    public static final void dUI84(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    public static final androidx.compose.ui.text.input.CWlPQz9u jAM6dcNA(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return (androidx.compose.ui.text.input.CWlPQz9u) fjjWA4N.getValue();
    }

    public static final Unit mTWLV(p596tg.W7Cnq5 w7Cnq5, boolean z10, kotlinx.coroutines.QLaNltKD qLaNltKD, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.runtime.FjjWA4N fjjWA4N2, CustomNodeParams customNodeParams, BindsValue bindsValue, androidx.compose.ui.text.input.CWlPQz9u incoming) throws IOException {
        Intrinsics.checkNotNullParameter(incoming, "incoming");
        boolean zEszJ2B0a = p596tg.SFMiYa.eszJ2B0a.eszJ2B0a(jAM6dcNA(fjjWA4N).oZ7qYn(), incoming.oZ7qYn(), w7Cnq5, z10);
        androidx.compose.ui.text.input.CWlPQz9u cWlPQz9uEszJ2B0a = p596tg.JQAVH.eszJ2B0a.eszJ2B0a(incoming, jAM6dcNA(fjjWA4N), w7Cnq5, z10);
        if (Intrinsics.areEqual(cWlPQz9uEszJ2B0a, jAM6dcNA(fjjWA4N))) {
            return Unit.INSTANCE;
        }
        rtsRj(fjjWA4N, cWlPQz9uEszJ2B0a);
        String strOZ7qYn = cWlPQz9uEszJ2B0a.oZ7qYn();
        kotlinx.coroutines.IDClkQ0 iDClkQ0OZ7qYn = oZ7qYn(fjjWA4N2);
        if (iDClkQ0OZ7qYn != null) {
            kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0OZ7qYn, null, 1, null);
        }
        rjljd6i(fjjWA4N2, kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new AAnYcst(customNodeParams, bindsValue, strOZ7qYn, zEszJ2B0a, null), 3, null));
        return Unit.INSTANCE;
    }

    public static final kotlinx.coroutines.IDClkQ0 oZ7qYn(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return (kotlinx.coroutines.IDClkQ0) fjjWA4N.getValue();
    }

    public static final boolean oyaOvpOs(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    public static final Unit q1ORKN(CustomNodeParams customNodeParams, kotlinx.coroutines.QLaNltKD qLaNltKD, BindsValue bindsValue, List list) {
        z3luKc(eszJ2B0a, customNodeParams.getActionDispatcher(), qLaNltKD, bindsValue, list, null, 16, null);
        return Unit.INSTANCE;
    }

    public static final void qLLw0g(androidx.compose.runtime.FjjWA4N fjjWA4N, String str) {
        fjjWA4N.setValue(str);
    }

    public static final Unit rJCQt16(HTDmd hTDmd, CustomNodeParams customNodeParams, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        hTDmd.osx7Pl0E(customNodeParams, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final void rjljd6i(androidx.compose.runtime.FjjWA4N fjjWA4N, kotlinx.coroutines.IDClkQ0 iDClkQ0) {
        fjjWA4N.setValue(iDClkQ0);
    }

    public static final void rtsRj(androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u) {
        fjjWA4N.setValue(cWlPQz9u);
    }

    public static final long uTIfLNK0(QwG7ExJ qwG7ExJ) {
        return ((Number) qwG7ExJ.getValue()).longValue();
    }

    public static final Unit uYRSwDm(CustomNodeParams customNodeParams, kotlinx.coroutines.QLaNltKD qLaNltKD, BindsValue bindsValue, List list, androidx.compose.foundation.text.LksRT6 KeyboardActions) {
        Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
        z3luKc(eszJ2B0a, customNodeParams.getActionDispatcher(), qLaNltKD, bindsValue, list, null, 16, null);
        return Unit.INSTANCE;
    }

    public static final Unit yxejkub(androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.ui.focus.ItX6BnZf it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        dUI84(fjjWA4N, it2.isFocused());
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void z3luKc(HTDmd hTDmd, ActionDispatcher actionDispatcher, kotlinx.coroutines.QLaNltKD qLaNltKD, BindsValue bindsValue, List list, String str, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            str = null;
        }
        hTDmd.fk0tr(actionDispatcher, qLaNltKD, bindsValue, list, str);
    }

    public static final String zPJpxWz(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return (String) fjjWA4N.getValue();
    }

    public final Map ceTXybVl(DefaultStateProvider defaultStateProvider, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(-1409958598);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-1409958598, i10, -1, "net.one97.paytm.oauth.sprint.login.layout.LoginSprintMobileFieldNode.rememberExternalStateMap (LoginSprintMobileFieldNode.kt:437)");
        }
        if (defaultStateProvider == null) {
            Map mapEmptyMap = MapsKt.emptyMap();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return mapEmptyMap;
        }
        Map mapD3penA = d3penA(SvaBAkIt.aXYSYCVY(defaultStateProvider.getStateFlow(), null, sFMiYa, 0, 1));
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return mapD3penA;
    }

    public final Object egsKh(ActionDispatcher actionDispatcher, BindsValue bindsValue, String str, boolean z10, Continuation continuation) {
        if (actionDispatcher == null) {
            return Unit.INSTANCE;
        }
        Object objDispatch$default = ActionDispatcher.dispatch$default(actionDispatcher, gA0EO(str, z10), null, null, null, bindsValue, continuation, 14, null);
        return objDispatch$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDispatch$default : Unit.INSTANCE;
    }

    public final long f4bPf(BindsValue bindsValue, String str, long j10, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        sFMiYa.rJCQt16(-434366898);
        if ((i11 & 4) != 0) {
            j10 = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.osx7Pl0E();
        }
        long j11 = j10;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-434366898, i10, -1, "net.one97.paytm.oauth.sprint.login.layout.LoginSprintMobileFieldNode.resolveColorToken (LoginSprintMobileFieldNode.kt:448)");
        }
        long jAXYSYCVY = p714xg.MY3jR.eszJ2B0a.aXYSYCVY(bindsValue, str, j11, sFMiYa, BindsValue.$stable | 3072 | (i10 & 14) | (i10 & 112) | (i10 & 896), 0);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return jAXYSYCVY;
    }

    public final void fk0tr(ActionDispatcher actionDispatcher, kotlinx.coroutines.QLaNltKD qLaNltKD, BindsValue bindsValue, List list, String str) {
        if (actionDispatcher == null) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new LNd998w(list, str, actionDispatcher, bindsValue, null), 3, null);
    }

    public final Action.CustomSprintAction gA0EO(String str, boolean z10) {
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.put("value", str);
        if (z10) {
            mapCreateMapBuilder.put("fromKeyBoard", "true");
        }
        Unit unit = Unit.INSTANCE;
        return new Action.CustomSprintAction("oauthLogin", "mobileChanged", MapsKt.build(mapCreateMapBuilder), "", "", CollectionsKt.emptyList(), CollectionsKt.emptyList(), DelegateScope.Local);
    }

    public final Function3 jdF33N() {
        return GU39Hcg.eszJ2B0a.eszJ2B0a();
    }

    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v37, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v62 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r14v2 java.lang.Object
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    public final void osx7Pl0E(final com.paytm.sprint.sdk.sdui.engine.CustomNodeParams r84, androidx.compose.runtime.SFMiYa r85, final int r86) {
        /*
            Method dump skipped, instruction units count: 2641
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.oauth.sprint.login.layout.HTDmd.osx7Pl0E(com.paytm.sprint.sdk.sdui.engine.CustomNodeParams, androidx.compose.runtime.SFMiYa, int):void");
    }

    public final androidx.compose.ui.text.ZTkvew3 wtGiK9b(androidx.compose.ui.text.ZTkvew3 zTkvew3, long j10, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(1904411931);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1904411931, i10, -1, "net.one97.paytm.oauth.sprint.login.layout.LoginSprintMobileFieldNode.buildPlaceholderInkStyle (LoginSprintMobileFieldNode.kt:456)");
        }
        androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl = androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3, j10, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, new androidx.compose.ui.text.style.GU39Hcg(androidx.compose.ui.text.style.GU39Hcg.MY3jR.eszJ2B0a.eszJ2B0a(), androidx.compose.ui.text.style.GU39Hcg.RFQ3AA8.eszJ2B0a.aXYSYCVY(), null), 0, 0, null, 15728638, null);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return zTkvew3IvfTYNl;
    }
}
