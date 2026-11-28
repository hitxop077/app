package net.one97.paytm.oauth.sprint.login.layout;

import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import com.paytm.sprint.sdk.sdui.actions.Action;
import com.paytm.sprint.sdk.sdui.actions.ActionEvent;
import com.paytm.sprint.sdk.sdui.actions.ActionParser;
import com.paytm.sprint.sdk.sdui.engine.BindsValue;
import com.paytm.sprint.sdk.sdui.engine.CustomNodeParams;
import java.util.List;
import java.util.Locale;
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
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class PNhZ1c {
    public static final PNhZ1c eszJ2B0a = new PNhZ1c();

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
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.oauth.sprint.login.layout.PNhZ1c.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final long dUI84(QwG7ExJ qwG7ExJ) {
        return ((Number) qwG7ExJ.getValue()).longValue();
    }

    public static final Unit oZ7qYn(PNhZ1c pNhZ1c, CustomNodeParams customNodeParams, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        pNhZ1c.ivfTYNl(customNodeParams, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit osx7Pl0E(PNhZ1c pNhZ1c, CustomNodeParams customNodeParams, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        pNhZ1c.ivfTYNl(customNodeParams, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit rjljd6i(CustomNodeParams customNodeParams, List list) {
        kotlinx.coroutines.QLaNltKD coroutineScope = customNodeParams.getCoroutineScope();
        if (coroutineScope != null) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(coroutineScope, null, null, new MY3jR(list, customNodeParams, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit zPJpxWz(PNhZ1c pNhZ1c, CustomNodeParams customNodeParams, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        pNhZ1c.ivfTYNl(customNodeParams, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:99:0x023f  */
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
    public final void ivfTYNl(final CustomNodeParams customNodeParams, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        int iOsx7Pl0E;
        androidx.compose.ui.JQAVH modifier;
        Float floatOrNull;
        Integer intOrNull;
        Integer intOrNull2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1381795461);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? sFMiYaMK94T.mTWLV(customNodeParams) : sFMiYaMK94T.aNB31q(customNodeParams) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1381795461, i11, -1, "net.one97.paytm.oauth.sprint.login.layout.LoginSprintFigmaTextNode.Render (LoginSprintFigmaTextNode.kt:39)");
            }
            String str = customNodeParams.getData().get("content");
            if (str == null) {
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.oauth.sprint.login.layout.IJQvNt
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PNhZ1c.osx7Pl0E(this.njNibPNp, customNodeParams, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            String str2 = (String) sFMiYaMK94T.gA0EO(p565sg.AAnYcst.eLbhX59K());
            BindsValue bindsValue = customNodeParams.getBindsValue();
            long jDUI84 = dUI84(SvaBAkIt.eszJ2B0a(bindsValue.observationForKey("localeCopyEpoch"), 0L, null, sFMiYaMK94T, 48, 2));
            sFMiYaMK94T.rJCQt16(1409302703);
            boolean zBsO5Vo = sFMiYaMK94T.bsO5Vo(jDUI84) | sFMiYaMK94T.mTWLV(str) | sFMiYaMK94T.mTWLV(str2);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (zBsO5Vo || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = bindsValue.resolveString(str);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            String str3 = (String) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            if (StringsKt.isBlank(str3)) {
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                OTtpwH oTtpwHNyeBEo2 = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo2 != null) {
                    oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.oauth.sprint.login.layout.D4KLUvX
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PNhZ1c.oZ7qYn(this.njNibPNp, customNodeParams, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            String str4 = customNodeParams.getData().get("fontSize");
            int iIntValue = (str4 == null || (intOrNull2 = StringsKt.toIntOrNull(str4)) == null) ? 14 : intOrNull2.intValue();
            String str5 = customNodeParams.getData().get("lineHeight");
            int iIntValue2 = (str5 == null || (intOrNull = StringsKt.toIntOrNull(str5)) == null) ? 20 : intOrNull.intValue();
            String str6 = customNodeParams.getData().get("letterSpacing");
            float fFloatValue = (str6 == null || (floatOrNull = StringsKt.toFloatOrNull(str6)) == null) ? 0.0f : floatOrNull.floatValue();
            androidx.compose.ui.text.ZTkvew3 zTkvew3ZDWsfFRp = iIntValue2 <= 16 ? p714xg.XbU7b.eszJ2B0a.zDWsfFRp() : p714xg.XbU7b.eszJ2B0a.osx7Pl0E();
            int i12 = iIntValue;
            CpUzy cpUzy = CpUzy.eszJ2B0a;
            int i13 = iIntValue2;
            BindsValue bindsValue2 = customNodeParams.getBindsValue();
            String str7 = customNodeParams.getData().get("fontFamily");
            if (str7 == null) {
                str7 = "roboto";
            }
            Integer numValueOf = Integer.valueOf(i12);
            Integer numValueOf2 = Integer.valueOf(i13);
            String str8 = customNodeParams.getData().get("fontWeight");
            if (str8 == null) {
                str8 = "medium";
            }
            String str9 = customNodeParams.getData().get("color");
            if (str9 == null) {
                str9 = "token:text.primaryStrong";
            }
            int i14 = i11;
            androidx.compose.ui.text.ZTkvew3 zTkvew3AXYSYCVY = cpUzy.aXYSYCVY(bindsValue2, str7, numValueOf, numValueOf2, str8, str9, Float.valueOf(fFloatValue), zTkvew3ZDWsfFRp, sFMiYaMK94T, BindsValue.$stable | 100663296, 0);
            String lowerCase = null;
            androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl = androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3AXYSYCVY, 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, new androidx.compose.ui.text.style.GU39Hcg(androidx.compose.ui.text.style.GU39Hcg.MY3jR.eszJ2B0a.eszJ2B0a(), androidx.compose.ui.text.style.GU39Hcg.RFQ3AA8.eszJ2B0a.eszJ2B0a(), null), 0, 0, null, 15728639, null);
            String str10 = customNodeParams.getData().get("textAlign");
            if (str10 != null) {
                lowerCase = str10.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            }
            if (lowerCase == null) {
                iOsx7Pl0E = androidx.compose.ui.text.style.JQAVH.aXYSYCVY.osx7Pl0E();
            } else {
                int iHashCode = lowerCase.hashCode();
                if (iHashCode != -1364013995) {
                    iOsx7Pl0E = iHashCode != 100571 ? androidx.compose.ui.text.style.JQAVH.aXYSYCVY.aXYSYCVY() : androidx.compose.ui.text.style.JQAVH.aXYSYCVY.aXYSYCVY();
                } else if (lowerCase.equals(SFConstants.CENTER)) {
                    iOsx7Pl0E = androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a();
                } else {
                    iOsx7Pl0E = androidx.compose.ui.text.style.JQAVH.aXYSYCVY.osx7Pl0E();
                }
            }
            JsonElement eventActions = customNodeParams.getComponent().getEventActions();
            sFMiYaMK94T.rJCQt16(1409355835);
            boolean zMTWLV = sFMiYaMK94T.mTWLV(eventActions);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                List<Action> listEmptyList = ActionParser.INSTANCE.parseEventActions(customNodeParams.getComponent().getEventActions()).get(ActionEvent.ON_CLICK);
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                objSgXstV2 = listEmptyList;
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            final List list = (List) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1409362492);
            if (list.isEmpty() || customNodeParams.getActionDispatcher() == null) {
                modifier = customNodeParams.getModifier();
            } else {
                androidx.compose.ui.JQAVH modifier2 = customNodeParams.getModifier();
                sFMiYaMK94T.rJCQt16(1409365835);
                boolean zANB31q = ((i14 & 14) == 4 || ((i14 & 8) != 0 && sFMiYaMK94T.aNB31q(customNodeParams))) | sFMiYaMK94T.aNB31q(list);
                Object objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zANB31q || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.oauth.sprint.login.layout.KpPYc30
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PNhZ1c.rjljd6i(customNodeParams, list);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                modifier = androidx.compose.foundation.SFMiYa.zDWsfFRp(modifier2, false, null, null, (Function0) objSgXstV3, 7, null);
            }
            androidx.compose.ui.JQAVH jqavh = modifier;
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(str3, jqavh, 0L, 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(iOsx7Pl0E), 0L, 0, false, 0, 0, null, zTkvew3IvfTYNl, sFMiYaMK94T, 0, 0, 65020);
            sFMiYaMK94T = sFMiYaMK94T;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo3 = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo3 != null) {
            oTtpwHNyeBEo3.eszJ2B0a(new Function2() { // from class: net.one97.paytm.oauth.sprint.login.layout.FtRxP0tp
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PNhZ1c.zPJpxWz(this.njNibPNp, customNodeParams, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final Function3 q1ORKN() {
        return N1vNRFSd.eszJ2B0a.eszJ2B0a();
    }
}
