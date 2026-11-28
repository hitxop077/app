package net.one97.paytm.oauth.sprint.login.layout;

import androidx.compose.runtime.OTtpwH;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.sdui.actions.Action;
import com.paytm.sprint.sdk.sdui.actions.ActionDispatcher;
import com.paytm.sprint.sdk.sdui.actions.DefaultStateProvider;
import com.paytm.sprint.sdk.sdui.engine.BindsValue;
import com.paytm.sprint.sdk.sdui.engine.CustomNodeParams;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class YcaGN {
    public static final YcaGN eszJ2B0a = new YcaGN();
    public static final Set aXYSYCVY = SetsKt.setOf((Object[]) new String[]{"ups_short", "ups_expanded"});
    public static final Db.AAnYcst eLbhX59K = Db.Jg4Z0Io9.aXYSYCVY(null, new Function1() { // from class: net.one97.paytm.oauth.sprint.login.layout.AfGFIA
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return YcaGN.mK94T((Db.N1vNRFSd) obj);
        }
    }, 1, null);
    public static final int zDWsfFRp = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ List<Action> $actions;
        final /* synthetic */ DefaultStateProvider $externalStateProvider;
        final /* synthetic */ CustomNodeParams $params;
        final /* synthetic */ String $profile;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(CustomNodeParams customNodeParams, List<? extends Action> list, DefaultStateProvider defaultStateProvider, String str, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$params = customNodeParams;
            this.$actions = list;
            this.$externalStateProvider = defaultStateProvider;
            this.$profile = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$params, this.$actions, this.$externalStateProvider, this.$profile, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CustomNodeParams customNodeParams;
            Iterator it2;
            ActionDispatcher actionDispatcher;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ActionDispatcher actionDispatcher2 = this.$params.getActionDispatcher();
                if (actionDispatcher2 != null) {
                    List<Action> list = this.$actions;
                    customNodeParams = this.$params;
                    it2 = list.iterator();
                    actionDispatcher = actionDispatcher2;
                } else {
                    YcaGN.eszJ2B0a.bsO5Vo(this.$externalStateProvider, this.$profile);
                }
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it2 = (Iterator) this.L$2;
            customNodeParams = (CustomNodeParams) this.L$1;
            actionDispatcher = (ActionDispatcher) this.L$0;
            ResultKt.throwOnFailure(obj);
            while (it2.hasNext()) {
                Action action = (Action) it2.next();
                BindsValue bindsValue = customNodeParams.getBindsValue();
                this.L$0 = actionDispatcher;
                this.L$1 = customNodeParams;
                this.L$2 = it2;
                this.label = 1;
                if (ActionDispatcher.dispatch$default(actionDispatcher, action, null, null, null, bindsValue, this, 14, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final Unit mK94T(Db.N1vNRFSd Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.osx7Pl0E(true);
        return Unit.INSTANCE;
    }

    public static final Unit mTWLV(YcaGN ycaGN, CustomNodeParams customNodeParams, Map map, androidx.compose.ui.JQAVH jqavh, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        ycaGN.zPJpxWz(customNodeParams, map, jqavh, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final void q1ORKN(CustomNodeParams customNodeParams, List list, DefaultStateProvider defaultStateProvider, String str, androidx.compose.ui.text.Bv3FS it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        kotlinx.coroutines.QLaNltKD coroutineScope = customNodeParams.getCoroutineScope();
        if (coroutineScope != null) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(coroutineScope, null, null, new MY3jR(customNodeParams, list, defaultStateProvider, str, null), 3, null);
        }
    }

    public static final Unit qLLw0g(YcaGN ycaGN, CustomNodeParams customNodeParams, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        ycaGN.rjljd6i(customNodeParams, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit rJCQt16(YcaGN ycaGN, CustomNodeParams customNodeParams, Map map, androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        ycaGN.jAM6dcNA(customNodeParams, map, jqavh, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit uTIfLNK0(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
        return Unit.INSTANCE;
    }

    public static final Unit uYRSwDm(YcaGN ycaGN, CustomNodeParams customNodeParams, Map map, androidx.compose.ui.JQAVH jqavh, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        ycaGN.zPJpxWz(customNodeParams, map, jqavh, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit yxejkub(YcaGN ycaGN, CustomNodeParams customNodeParams, Map map, androidx.compose.ui.JQAVH jqavh, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        ycaGN.zPJpxWz(customNodeParams, map, jqavh, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public final void bsO5Vo(DefaultStateProvider defaultStateProvider, String str) {
        if (defaultStateProvider == null) {
            return;
        }
        if (Intrinsics.areEqual(str, "ups_short")) {
            defaultStateProvider.setValue("upsConsentExpanded", "true");
        } else if (Intrinsics.areEqual(str, "ups_expanded")) {
            defaultStateProvider.setValue("upsConsentExpanded", SDKConstants.FALSE);
        }
    }

    public final JsonElement c1pvtY(String str) {
        return eLbhX59K.oZ7qYn(str);
    }

    public final long eImdmIyv(BindsValue bindsValue, String str, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(605480161);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(605480161, i10, -1, "net.one97.paytm.oauth.sprint.login.layout.LoginSprintConsentRichTextNode.resolveColorToken (LoginSprintConsentRichTextNode.kt:298)");
        }
        long jAXYSYCVY = p714xg.MY3jR.eszJ2B0a.aXYSYCVY(bindsValue, str, androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.osx7Pl0E(), sFMiYa, BindsValue.$stable | SDKConstants.REQUEST_CODE_SECURITY_SHIELD | (i10 & 14) | (i10 & 112), 0);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return jAXYSYCVY;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final JsonElement eTQUrp(String str) {
        switch (str.hashCode()) {
            case -1579621707:
                if (str.equals("ups_short")) {
                    return c1pvtY("{\"more\":{\"onClick\":[\n  {\"type\":\"customSprintAction\",\"params\":{\"delegate\":\"oauthLogin\",\"delegateScope\":\"local\",\"method\":\"consentUpsExpand\"}},\n  {\"type\":\"setState\",\"key\":\"upsConsentExpanded\",\"value\":\"true\"}\n]}}");
                }
                return null;
            case -1352291591:
                if (str.equals(Ac.RFQ3AA8.GTM_EVENT_LABEL_PAYMENT_OPTION_CREDIT)) {
                    return c1pvtY("{\"tnc\":{\"onClick\":[{\"type\":\"customSprintAction\",\"params\":{\"delegate\":\"oauthLogin\",\"delegateScope\":\"local\",\"method\":\"consentBureauLink\"}}]}}");
                }
                return null;
            case -1268861541:
                if (str.equals("footer")) {
                    return c1pvtY("{\n  \"terms\":{\"onClick\":[{\"type\":\"customSprintAction\",\"params\":{\"delegate\":\"oauthLogin\",\"delegateScope\":\"local\",\"method\":\"footerTermsLink\"}}]},\n  \"privacy\":{\"onClick\":[{\"type\":\"customSprintAction\",\"params\":{\"delegate\":\"oauthLogin\",\"delegateScope\":\"local\",\"method\":\"footerPrivacyLink\"}}]}\n}");
                }
                return null;
            case -150112288:
                if (str.equals("ups_expanded")) {
                    return c1pvtY("{\"less\":{\"onClick\":[\n  {\"type\":\"customSprintAction\",\"params\":{\"delegate\":\"oauthLogin\",\"delegateScope\":\"local\",\"method\":\"consentUpsCollapse\"}},\n  {\"type\":\"setState\",\"key\":\"upsConsentExpanded\",\"value\":\"false\"}\n]}}");
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:65:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d7  */
    public final void jAM6dcNA(final CustomNodeParams params, final Map data, androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        int i13;
        androidx.compose.ui.JQAVH modifier;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(data, "data");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1615974400);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = ((i10 & 8) == 0 ? sFMiYaMK94T.mTWLV(params) : sFMiYaMK94T.aNB31q(params) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(data) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i12 |= ((i11 & 4) == 0 && sFMiYaMK94T.mTWLV(jqavh)) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(this) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i12 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            modifier = jqavh;
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) == 0 || sFMiYaMK94T.q1ORKN()) {
                if ((i11 & 4) != 0) {
                    i13 = i12 & (-897);
                    modifier = params.getModifier();
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1615974400, i13, -1, "net.one97.paytm.oauth.sprint.login.layout.LoginSprintConsentRichTextNode.RenderWithData (LoginSprintConsentRichTextNode.kt:72)");
                }
                zPJpxWz(params, data, modifier, sFMiYaMK94T, (i13 & 7168) | CustomNodeParams.$stable | (i13 & 14) | (i13 & 112) | (i13 & 896));
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            } else {
                sFMiYaMK94T.qLLw0g();
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                }
            }
            i13 = i12;
            modifier = jqavh;
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1615974400, i13, -1, "net.one97.paytm.oauth.sprint.login.layout.LoginSprintConsentRichTextNode.RenderWithData (LoginSprintConsentRichTextNode.kt:72)");
            }
            zPJpxWz(params, data, modifier, sFMiYaMK94T, (i13 & 7168) | CustomNodeParams.$stable | (i13 & 14) | (i13 & 112) | (i13 & 896));
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            final androidx.compose.ui.JQAVH jqavh2 = modifier;
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.oauth.sprint.login.layout.I1KGSb0S
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return YcaGN.rJCQt16(this.njNibPNp, params, data, jqavh2, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final Function3 n84TFkA9() {
        return RFQ3AA8.eszJ2B0a.eszJ2B0a();
    }

    public final void rjljd6i(CustomNodeParams customNodeParams, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        final CustomNodeParams customNodeParams2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(373924489);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? sFMiYaMK94T.mTWLV(customNodeParams) : sFMiYaMK94T.aNB31q(customNodeParams) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(this) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            customNodeParams2 = customNodeParams;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(373924489, i11, -1, "net.one97.paytm.oauth.sprint.login.layout.LoginSprintConsentRichTextNode.Render (LoginSprintConsentRichTextNode.kt:77)");
            }
            customNodeParams2 = customNodeParams;
            zPJpxWz(customNodeParams2, customNodeParams.getComponent().getData(), customNodeParams.getModifier(), sFMiYaMK94T, CustomNodeParams.$stable | (i11 & 14) | ((i11 << 6) & 7168));
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.oauth.sprint.login.layout.RNKsLmd
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return YcaGN.qLLw0g(this.njNibPNp, customNodeParams2, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final String sMxPLer(String str) {
        return str == null ? "token:text.primaryStrong" : str;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x04cd */
    /* JADX WARN: Code duplicated, block: B:122:0x02af  */
    /* JADX WARN: Code duplicated, block: B:125:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:127:0x02df  */
    /* JADX WARN: Code duplicated, block: B:220:0x0566  */
    /* JADX WARN: Code duplicated, block: B:260:0x02e3 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [boolean, int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zPJpxWz(final com.paytm.sprint.sdk.sdui.engine.CustomNodeParams r85, final java.util.Map r86, final androidx.compose.ui.JQAVH r87, androidx.compose.runtime.SFMiYa r88, final int r89) {
        /*
            Method dump skipped, instruction units count: 1729
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.oauth.sprint.login.layout.YcaGN.zPJpxWz(com.paytm.sprint.sdk.sdui.engine.CustomNodeParams, java.util.Map, androidx.compose.ui.JQAVH, androidx.compose.runtime.SFMiYa, int):void");
    }
}
