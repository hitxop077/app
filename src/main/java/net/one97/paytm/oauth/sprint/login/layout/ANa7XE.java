package net.one97.paytm.oauth.sprint.login.layout;

import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.runtime.WEiZIW;
import com.paytm.sprint.sdk.sdui.actions.Action;
import com.paytm.sprint.sdk.sdui.actions.ActionEvent;
import com.paytm.sprint.sdk.sdui.actions.ActionParser;
import com.paytm.sprint.sdk.sdui.engine.BindsValue;
import com.paytm.sprint.sdk.sdui.engine.CustomNodeParams;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class ANa7XE {
    public static final float eLbhX59K;
    public static final float osx7Pl0E;
    public static final float zDWsfFRp;
    public static final ANa7XE eszJ2B0a = new ANa7XE();
    public static final float aXYSYCVY = fxz8mb.GU39Hcg.qLLw0g(32);
    public static final float ivfTYNl = fxz8mb.GU39Hcg.qLLw0g(8);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ List<Action> $clickActions;
        final /* synthetic */ CustomNodeParams $params;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(List<? extends Action> list, CustomNodeParams customNodeParams, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$clickActions = list;
            this.$params = customNodeParams;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$clickActions, this.$params, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0034  */
        /* JADX WARN: Code duplicated, block: B:15:0x0058 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:20:0x0041 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:22:? A[LOOP:0: B:9:0x002e->B:22:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0056 -> B:16:0x0059). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                r13 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r13.label
                r2 = 1
                if (r1 == 0) goto L1f
                if (r1 != r2) goto L17
                java.lang.Object r1 = r13.L$1
                java.util.Iterator r1 = (java.util.Iterator) r1
                java.lang.Object r3 = r13.L$0
                com.paytm.sprint.sdk.sdui.engine.CustomNodeParams r3 = (com.paytm.sprint.sdk.sdui.engine.CustomNodeParams) r3
                kotlin.ResultKt.throwOnFailure(r14)
                goto L59
            L17:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r0)
                throw r14
            L1f:
                kotlin.ResultKt.throwOnFailure(r14)
                java.util.List<com.paytm.sprint.sdk.sdui.actions.Action> r14 = r13.$clickActions
                java.lang.Iterable r14 = (java.lang.Iterable) r14
                com.paytm.sprint.sdk.sdui.engine.CustomNodeParams r1 = r13.$params
                java.util.Iterator r14 = r14.iterator()
                r3 = r1
                r1 = r14
            L2e:
                boolean r14 = r1.hasNext()
                if (r14 == 0) goto L5c
                java.lang.Object r14 = r1.next()
                r5 = r14
                com.paytm.sprint.sdk.sdui.actions.Action r5 = (com.paytm.sprint.sdk.sdui.actions.Action) r5
                com.paytm.sprint.sdk.sdui.actions.ActionDispatcher r4 = r3.getActionDispatcher()
                if (r4 == 0) goto L2e
                com.paytm.sprint.sdk.sdui.engine.BindsValue r9 = r3.getBindsValue()
                r13.L$0 = r3
                r13.L$1 = r1
                r13.label = r2
                r6 = 0
                r7 = 0
                r8 = 0
                r11 = 14
                r12 = 0
                r10 = r13
                java.lang.Object r14 = com.paytm.sprint.sdk.sdui.actions.ActionDispatcher.dispatch$default(r4, r5, r6, r7, r8, r9, r10, r11, r12)
                if (r14 != r0) goto L59
                return r0
            L59:
                com.paytm.sprint.sdk.sdui.actions.ActionResult r14 = (com.paytm.sprint.sdk.sdui.actions.ActionResult) r14
                goto L2e
            L5c:
                kotlin.Unit r14 = kotlin.Unit.INSTANCE
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.oauth.sprint.login.layout.ANa7XE.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        float f10 = 16;
        eLbhX59K = fxz8mb.GU39Hcg.qLLw0g(f10);
        zDWsfFRp = fxz8mb.GU39Hcg.qLLw0g(f10);
        osx7Pl0E = fxz8mb.GU39Hcg.qLLw0g(f10);
    }

    public static final long dUI84(QwG7ExJ qwG7ExJ) {
        return ((Number) qwG7ExJ.getValue()).longValue();
    }

    public static final Unit ivfTYNl(ANa7XE aNa7XE, CustomNodeParams customNodeParams, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        aNa7XE.zDWsfFRp(customNodeParams, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit oZ7qYn(CustomNodeParams customNodeParams, List list) {
        kotlinx.coroutines.QLaNltKD coroutineScope = customNodeParams.getCoroutineScope();
        if (coroutineScope != null) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(coroutineScope, null, null, new MY3jR(list, customNodeParams, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    public static final long osx7Pl0E(QwG7ExJ qwG7ExJ) {
        return ((Number) qwG7ExJ.getValue()).longValue();
    }

    public static final Unit rjljd6i(ANa7XE aNa7XE, CustomNodeParams customNodeParams, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        aNa7XE.zDWsfFRp(customNodeParams, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public final Function3 qLLw0g() {
        return W7Cnq5.eszJ2B0a.eszJ2B0a();
    }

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
    public final void zDWsfFRp(final CustomNodeParams customNodeParams, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.ui.JQAVH jqavhZDWsfFRp;
        Integer intOrNull;
        Integer intOrNull2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-2003433703);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? sFMiYaMK94T.mTWLV(customNodeParams) : sFMiYaMK94T.aNB31q(customNodeParams) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(this) ? 32 : 16;
        }
        int i12 = i11;
        if ((i12 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-2003433703, i12, -1, "net.one97.paytm.oauth.sprint.login.layout.LoginSprintLanguageChipNode.Render (LoginSprintLanguageChipNode.kt:59)");
            }
            String str = customNodeParams.getData().get("label");
            if (str == null) {
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.oauth.sprint.login.layout.MCUSO
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ANa7XE.ivfTYNl(this.njNibPNp, customNodeParams, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            String str2 = (String) sFMiYaMK94T.gA0EO(p565sg.AAnYcst.eLbhX59K());
            BindsValue bindsValue = customNodeParams.getBindsValue();
            QwG7ExJ qwG7ExJEszJ2B0a = SvaBAkIt.eszJ2B0a(bindsValue.observationForKey("languageLabel"), 0L, null, sFMiYaMK94T, 48, 2);
            QwG7ExJ qwG7ExJEszJ2B0a2 = SvaBAkIt.eszJ2B0a(bindsValue.observationForKey("localeCopyEpoch"), 0L, null, sFMiYaMK94T, 48, 2);
            long jOsx7Pl0E = osx7Pl0E(qwG7ExJEszJ2B0a);
            long jDUI84 = dUI84(qwG7ExJEszJ2B0a2);
            sFMiYaMK94T.rJCQt16(1063249325);
            boolean zMTWLV = sFMiYaMK94T.mTWLV(str) | sFMiYaMK94T.mTWLV(str2) | sFMiYaMK94T.bsO5Vo(jOsx7Pl0E) | sFMiYaMK94T.bsO5Vo(jDUI84);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = bindsValue.resolveString(str);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            String str3 = (String) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            p714xg.MY3jR mY3jR = p714xg.MY3jR.eszJ2B0a;
            BindsValue bindsValue2 = customNodeParams.getBindsValue();
            String str4 = customNodeParams.getData().get("labelColor");
            if (str4 == null) {
                str4 = "token:text.neutralStrong";
            }
            int i13 = BindsValue.$stable;
            long jAXYSYCVY = mY3jR.aXYSYCVY(bindsValue2, str4, 0L, sFMiYaMK94T, i13 | 3072, 4);
            BindsValue bindsValue3 = customNodeParams.getBindsValue();
            String str5 = customNodeParams.getData().get("chipBackground");
            if (str5 == null) {
                str5 = "token:background.surface1";
            }
            long jAXYSYCVY2 = mY3jR.aXYSYCVY(bindsValue3, str5, 0L, sFMiYaMK94T, i13 | 3072, 4);
            JsonElement eventActions = customNodeParams.getComponent().getEventActions();
            sFMiYaMK94T.rJCQt16(1063268362);
            boolean zMTWLV2 = sFMiYaMK94T.mTWLV(eventActions);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zMTWLV2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                List<Action> listEmptyList = ActionParser.INSTANCE.parseEventActions(customNodeParams.getComponent().getEventActions()).get(ActionEvent.ON_CLICK);
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                objSgXstV2 = listEmptyList;
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            final List list = (List) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(customNodeParams.getModifier(), aXYSYCVY), r11p5ikb.GU39Hcg.ivfTYNl(eLbhX59K)), jAXYSYCVY2, null, 2, null);
            sFMiYaMK94T.rJCQt16(1063282373);
            if (list.isEmpty() || customNodeParams.getActionDispatcher() == null) {
                jqavhZDWsfFRp = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(1063285730);
                boolean zANB31q = ((i12 & 14) == 4 || ((i12 & 8) != 0 && sFMiYaMK94T.aNB31q(customNodeParams))) | sFMiYaMK94T.aNB31q(list);
                Object objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zANB31q || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.oauth.sprint.login.layout.HUwff
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ANa7XE.oZ7qYn(customNodeParams, list);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                jqavhZDWsfFRp = androidx.compose.foundation.SFMiYa.zDWsfFRp(mY3jR2, false, null, null, (Function0) objSgXstV3, 7, null);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(jqavhZDWsfFRp2.ivfTYNl(jqavhZDWsfFRp), zDWsfFRp, 0.0f, ivfTYNl, 0.0f, 10, null);
            String str6 = customNodeParams.getData().get("fontSize");
            int iIntValue = (str6 == null || (intOrNull2 = StringsKt.toIntOrNull(str6)) == null) ? 12 : intOrNull2.intValue();
            String str7 = customNodeParams.getData().get("lineHeight");
            int iIntValue2 = (str7 == null || (intOrNull = StringsKt.toIntOrNull(str7)) == null) ? 16 : intOrNull.intValue();
            CpUzy cpUzy = CpUzy.eszJ2B0a;
            int i14 = iIntValue;
            BindsValue bindsValue4 = customNodeParams.getBindsValue();
            String str8 = customNodeParams.getData().get("fontFamily");
            Integer numValueOf = Integer.valueOf(i14);
            Integer numValueOf2 = Integer.valueOf(iIntValue2);
            String str9 = customNodeParams.getData().get("fontWeight");
            if (str9 == null) {
                str9 = "semibold";
            }
            androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl = androidx.compose.ui.text.ZTkvew3.ivfTYNl(cpUzy.aXYSYCVY(bindsValue4, str8, numValueOf, numValueOf2, str9, customNodeParams.getData().get("labelColor"), null, p714xg.XbU7b.eszJ2B0a.aXYSYCVY(), sFMiYaMK94T, i13 | 113246208, 64), 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, new androidx.compose.ui.text.style.GU39Hcg(androidx.compose.ui.text.style.GU39Hcg.MY3jR.eszJ2B0a.eszJ2B0a(), androidx.compose.ui.text.style.GU39Hcg.RFQ3AA8.eszJ2B0a.aXYSYCVY(), null), 0, 0, null, 15728639, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.yxejkub(fxz8mb.GU39Hcg.qLLw0g(0)), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 54);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(str3, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3IvfTYNl, sFMiYaMK94T, 0, 0, 65534);
            androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(p261ig.U080F.oauth_login_language_dropdown, sFMiYaMK94T, 0), null, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.ui.JQAVH.eszJ2B0a, osx7Pl0E), null, null, 0.0f, androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, jAXYSYCVY, 0, 2, null), sFMiYaMK94T, 432, 56);
            sFMiYaMK94T = sFMiYaMK94T;
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo2 = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo2 != null) {
            oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.oauth.sprint.login.layout.LzHtV
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ANa7XE.rjljd6i(this.njNibPNp, customNodeParams, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
