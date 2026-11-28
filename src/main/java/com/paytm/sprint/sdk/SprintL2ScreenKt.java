package com.paytm.sprint.sdk;

import androidx.compose.runtime.OTtpwH;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.delegates.SprintCustomActionables;
import com.paytm.sprint.sdk.delegates.SprintDataProvider;
import com.paytm.sprint.sdk.monitoring.NoOpMonitor;
import com.paytm.sprint.sdk.monitoring.SprintScreenMonitor;
import com.paytm.sprint.sdk.sdui.actions.Action;
import com.paytm.sprint.sdk.sdui.actions.ActionDispatcher;
import com.paytm.sprint.sdk.sdui.actions.DefaultStateProvider;
import com.paytm.sprint.sdk.sdui.actions.StateProvider;
import com.paytm.sprint.sdk.sdui.dependencies.SprintScreenDependencies;
import com.paytm.sprint.sdk.sdui.engine.CustomNodeParams;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0093\u0002\u0010&\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r2\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0018\u00010\r2\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u00122\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00022$\b\u0002\u0010$\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u000b0\rj\u0002`#0!2\u0010\b\u0002\u0010%\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0007¢\u0006\u0004\b&\u0010'\u001aK\u0010+\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcom/paytm/sprint/sdk/SprintModel;", "model", "", "resultKey", "Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;", "parentStateProvider", "Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;", "parentActionDispatcher", "Lkotlinx/coroutines/QLaNltKD;", "callbackScope", "Lkotlin/Function0;", "", "onDismiss", "Lkotlin/Function1;", "", "onSheetContentHeight", "Lcom/paytm/sprint/sdk/SprintScreenHostApi;", "onSprintHostReady", "", "Lcom/paytm/sprint/sdk/delegates/SprintCustomActionables;", "localCustomActionables", "Lcom/paytm/sprint/sdk/sdui/actions/Action;", "", "onActionHandler", "Lcom/paytm/sprint/sdk/monitoring/SprintScreenMonitor;", "monitor", "Lcom/paytm/sprint/sdk/sdui/dependencies/SprintScreenDependencies;", "dependencies", "Landroidx/compose/ui/JQAVH;", "modifier", "Lcom/paytm/sprint/sdk/delegates/SprintDataProvider;", "localDataProviders", "localDataProviderScopeId", "", "Lcom/paytm/sprint/sdk/sdui/engine/CustomNodeParams;", "Lcom/paytm/sprint/sdk/sdui/engine/CustomNodeComposable;", "localCustomNodes", "loadingContent", "SprintL2Screen", "(Lcom/paytm/sprint/sdk/SprintModel;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;Lkotlinx/coroutines/QLaNltKD;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lcom/paytm/sprint/sdk/monitoring/SprintScreenMonitor;Lcom/paytm/sprint/sdk/sdui/dependencies/SprintScreenDependencies;Landroidx/compose/ui/JQAVH;Ljava/util/List;Ljava/lang/String;Ljava/util/Map;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/SFMiYa;III)V", "Lcom/paytm/sprint/sdk/sdui/actions/Action$SubmitDialog;", "action", "l2StateProvider", "handleSubmitDialog", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$SubmitDialog;Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;Lcom/paytm/sprint/sdk/sdui/actions/ActionDispatcher;Lkotlinx/coroutines/QLaNltKD;Lkotlin/jvm/functions/Function0;)V", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SprintL2ScreenKt {

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintL2ScreenKt$handleSubmitDialog$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.sprint.sdk.SprintL2ScreenKt$handleSubmitDialog$2", f = "SprintL2Screen.kt", i = {}, l = {136}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ Action.SubmitDialog $action;
        final /* synthetic */ ActionDispatcher $parentActionDispatcher;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Action.SubmitDialog submitDialog, ActionDispatcher actionDispatcher, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$action = submitDialog;
            this.$parentActionDispatcher = actionDispatcher;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$action, this.$parentActionDispatcher, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ActionDispatcher actionDispatcher;
            Iterator it2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                List<Action> actions = this.$action.getActions();
                actionDispatcher = this.$parentActionDispatcher;
                it2 = actions.iterator();
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it2 = (Iterator) this.L$1;
                actionDispatcher = (ActionDispatcher) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            while (it2.hasNext()) {
                Action action = (Action) it2.next();
                this.L$0 = actionDispatcher;
                this.L$1 = it2;
                this.label = 1;
                if (ActionDispatcher.dispatch$default(actionDispatcher, action, null, null, null, null, this, 30, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0141  */
    /* JADX WARN: Code duplicated, block: B:102:0x0145  */
    /* JADX WARN: Code duplicated, block: B:104:0x0149  */
    /* JADX WARN: Code duplicated, block: B:105:0x014e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0154  */
    /* JADX WARN: Code duplicated, block: B:108:0x0157  */
    /* JADX WARN: Code duplicated, block: B:110:0x015c  */
    /* JADX WARN: Code duplicated, block: B:113:0x0162  */
    /* JADX WARN: Code duplicated, block: B:122:0x017c  */
    /* JADX WARN: Code duplicated, block: B:125:0x0185  */
    /* JADX WARN: Code duplicated, block: B:126:0x0188  */
    /* JADX WARN: Code duplicated, block: B:128:0x018e  */
    /* JADX WARN: Code duplicated, block: B:130:0x0196  */
    /* JADX WARN: Code duplicated, block: B:132:0x019d  */
    /* JADX WARN: Code duplicated, block: B:135:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:136:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:138:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:140:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:143:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:146:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:148:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:150:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:152:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:156:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:157:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:159:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:161:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:162:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:166:0x0206  */
    /* JADX WARN: Code duplicated, block: B:167:0x020b  */
    /* JADX WARN: Code duplicated, block: B:169:0x0211  */
    /* JADX WARN: Code duplicated, block: B:171:0x0217  */
    /* JADX WARN: Code duplicated, block: B:172:0x021a  */
    /* JADX WARN: Code duplicated, block: B:176:0x022a  */
    /* JADX WARN: Code duplicated, block: B:182:0x0255  */
    /* JADX WARN: Code duplicated, block: B:184:0x025c  */
    /* JADX WARN: Code duplicated, block: B:191:0x0283  */
    /* JADX WARN: Code duplicated, block: B:193:0x0287  */
    /* JADX WARN: Code duplicated, block: B:194:0x0289  */
    /* JADX WARN: Code duplicated, block: B:196:0x028d  */
    /* JADX WARN: Code duplicated, block: B:198:0x0290  */
    /* JADX WARN: Code duplicated, block: B:200:0x0293  */
    /* JADX WARN: Code duplicated, block: B:201:0x0295  */
    /* JADX WARN: Code duplicated, block: B:203:0x0299  */
    /* JADX WARN: Code duplicated, block: B:204:0x029c  */
    /* JADX WARN: Code duplicated, block: B:207:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:208:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:210:0x02af  */
    /* JADX WARN: Code duplicated, block: B:211:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:213:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:214:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:216:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:217:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:219:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:220:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:223:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:225:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:228:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:231:0x0302  */
    /* JADX WARN: Code duplicated, block: B:234:0x0322  */
    /* JADX WARN: Code duplicated, block: B:235:0x0325  */
    /* JADX WARN: Code duplicated, block: B:238:0x0330  */
    /* JADX WARN: Code duplicated, block: B:239:0x0333  */
    /* JADX WARN: Code duplicated, block: B:242:0x0344  */
    /* JADX WARN: Code duplicated, block: B:243:0x0347  */
    /* JADX WARN: Code duplicated, block: B:246:0x0353  */
    /* JADX WARN: Code duplicated, block: B:250:0x035d  */
    /* JADX WARN: Code duplicated, block: B:253:0x0371  */
    /* JADX WARN: Code duplicated, block: B:257:0x037c  */
    /* JADX WARN: Code duplicated, block: B:260:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:264:0x0403  */
    /* JADX WARN: Code duplicated, block: B:266:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x013e  */
    public static final void SprintL2Screen(final SprintModel model, final String resultKey, final StateProvider parentStateProvider, final ActionDispatcher parentActionDispatcher, final kotlinx.coroutines.QLaNltKD callbackScope, final Function0<Unit> onDismiss, Function1<? super Double, Unit> function1, Function1<? super SprintScreenHostApi, Unit> function2, List<? extends SprintCustomActionables> list, Function1<? super Action, Boolean> function3, SprintScreenMonitor sprintScreenMonitor, SprintScreenDependencies sprintScreenDependencies, androidx.compose.ui.JQAVH jqavh, List<? extends SprintDataProvider> list2, String str, Map<String, ? extends Function3<? super CustomNodeParams, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit>> map, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function4, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11, final int i12) {
        int i13;
        Function1<? super SprintScreenHostApi, Unit> function5;
        List<? extends SprintCustomActionables> list3;
        int i14;
        int i15;
        boolean zANB31q;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        Function1<? super Double, Unit> function6;
        Function1<? super Action, Boolean> function7;
        SprintScreenMonitor sprintScreenMonitor2;
        SprintScreenDependencies sprintScreenDependenciesM357default;
        androidx.compose.ui.JQAVH jqavh2;
        List<? extends SprintDataProvider> list4;
        String str2;
        Map<String, ? extends Function3<? super CustomNodeParams, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit>> mapEmptyMap;
        Function1<? super SprintScreenHostApi, Unit> function8;
        List<? extends SprintDataProvider> list5;
        String str3;
        Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function9;
        Function1<? super Double, Unit> function10;
        int i29;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        final DefaultStateProvider defaultStateProvider;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean zANB31q2;
        Object objSgXstV2;
        Function1<? super Action, Boolean> function11;
        DefaultStateProvider defaultStateProvider2;
        final List<? extends SprintDataProvider> list6;
        final String str4;
        final List<? extends SprintCustomActionables> list7;
        final Map<String, ? extends Function3<? super CustomNodeParams, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit>> map2;
        final Function1<? super Action, Boolean> function12;
        final androidx.compose.ui.JQAVH jqavh3;
        final SprintScreenMonitor sprintScreenMonitor3;
        final Function1<? super SprintScreenHostApi, Unit> function13;
        final Function1<? super Double, Unit> function14;
        final Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function15;
        final SprintScreenDependencies sprintScreenDependencies2;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(resultKey, "resultKey");
        Intrinsics.checkNotNullParameter(parentStateProvider, "parentStateProvider");
        Intrinsics.checkNotNullParameter(parentActionDispatcher, "parentActionDispatcher");
        Intrinsics.checkNotNullParameter(callbackScope, "callbackScope");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(737407828);
        if ((i12 & 1) != 0) {
            i13 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i13 = (sFMiYaMK94T.aNB31q(model) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
        } else if ((i10 & 48) == 0) {
            i13 |= sFMiYaMK94T.mTWLV(resultKey) ? 32 : 16;
        }
        if ((i12 & 4) != 0) {
            i13 |= 384;
        } else if ((i10 & 384) == 0) {
            i13 |= (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 0 ? sFMiYaMK94T.mTWLV(parentStateProvider) : sFMiYaMK94T.aNB31q(parentStateProvider) ? 256 : 128;
        }
        int i30 = i12 & 8;
        int i31 = RedirectTrail.MAX_SERIALIZED_LEN;
        if (i30 != 0) {
            i13 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i13 |= sFMiYaMK94T.aNB31q(parentActionDispatcher) ? 2048 : 1024;
        }
        if ((i12 & 16) != 0) {
            i13 |= 24576;
        } else if ((i10 & 24576) == 0) {
            i13 |= sFMiYaMK94T.aNB31q(callbackScope) ? 16384 : 8192;
        }
        if ((i12 & 32) != 0) {
            i13 |= 196608;
        } else if ((i10 & 196608) == 0) {
            i13 |= sFMiYaMK94T.aNB31q(onDismiss) ? 131072 : 65536;
        }
        int i32 = i12 & 128;
        if (i32 != 0) {
            i13 |= 12582912;
            function5 = function2;
        } else {
            function5 = function2;
            if ((i10 & 12582912) == 0) {
                i13 |= sFMiYaMK94T.aNB31q(function5) ? 8388608 : 4194304;
            }
        }
        int i33 = i12 & 256;
        if (i33 != 0) {
            i13 |= 100663296;
            list3 = list;
        } else {
            list3 = list;
            if ((i10 & 100663296) == 0) {
                i13 |= sFMiYaMK94T.aNB31q(list3) ? 67108864 : 33554432;
            }
        }
        int i34 = i12 & ConstantsKt.MINIMUM_BLOCK_SIZE;
        if (i34 == 0) {
            if ((i10 & 805306368) == 0) {
                i13 |= sFMiYaMK94T.aNB31q(function3) ? 536870912 : 268435456;
            }
            i14 = i12 & RedirectTrail.MAX_SERIALIZED_LEN;
            if (i14 != 0) {
                i15 = i11 | 6;
            } else if ((i11 & 6) == 0) {
                if ((i11 & 8) == 0) {
                    zANB31q = sFMiYaMK94T.mTWLV(sprintScreenMonitor);
                } else {
                    zANB31q = sFMiYaMK94T.aNB31q(sprintScreenMonitor);
                }
                if (zANB31q) {
                    i16 = 4;
                } else {
                    i16 = 2;
                }
                i15 = i11 | i16;
            } else {
                i15 = i11;
            }
            if ((i11 & 48) != 0) {
                i15 |= ((i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) == 0 || !sFMiYaMK94T.aNB31q(sprintScreenDependencies)) ? 16 : 32;
            }
            i17 = i15;
            i18 = i12 & 4096;
            if (i18 != 0) {
                i19 = i17 | 384;
            } else if ((i11 & 384) == 0) {
                i19 = i17 | (sFMiYaMK94T.mTWLV(jqavh) ? 256 : 128);
            } else {
                i19 = i17;
            }
            i20 = i12 & 8192;
            if (i20 != 0) {
                i22 = i19 | 3072;
            } else {
                i21 = i19;
                if ((i11 & 3072) != 0) {
                    if (sFMiYaMK94T.aNB31q(list2)) {
                        i31 = 2048;
                    }
                    i21 |= i31;
                }
                i22 = i21;
            }
            i23 = i12 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
            if (i23 != 0) {
                i24 = i22;
                if ((i11 & 24576) == 0) {
                    i24 |= sFMiYaMK94T.mTWLV(str) ? 16384 : 8192;
                }
                i25 = i12 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE;
                if (i25 != 0) {
                    i24 |= 196608;
                } else if ((i11 & 196608) == 0) {
                    if (sFMiYaMK94T.aNB31q(map)) {
                        i26 = 131072;
                    } else {
                        i26 = 65536;
                    }
                    i24 |= i26;
                }
                i27 = i12 & 65536;
                if (i27 != 0) {
                    i24 |= 1572864;
                } else if ((i11 & 1572864) == 0) {
                    if (sFMiYaMK94T.aNB31q(function4)) {
                        i28 = 1048576;
                    } else {
                        i28 = 524288;
                    }
                    i24 |= i28;
                }
                if ((i13 & 306259091) != 306259090 && (i24 & 599187) == 599186 && sFMiYaMK94T.aXYSYCVY()) {
                    sFMiYaMK94T.qLLw0g();
                    function14 = function1;
                    function12 = function3;
                    sprintScreenMonitor3 = sprintScreenMonitor;
                    list6 = list2;
                    map2 = map;
                    function15 = function4;
                    function13 = function5;
                    list7 = list3;
                    sprintScreenDependencies2 = sprintScreenDependencies;
                    jqavh3 = jqavh;
                    str4 = str;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0 || sFMiYaMK94T.q1ORKN()) {
                        if ((i12 & 64) != 0) {
                            function6 = null;
                        } else {
                            function6 = function1;
                        }
                        if (i32 != 0) {
                            function5 = null;
                        }
                        if (i33 != 0) {
                            list3 = null;
                        }
                        if (i34 != 0) {
                            function7 = null;
                        } else {
                            function7 = function3;
                        }
                        if (i14 != 0) {
                            sprintScreenMonitor2 = NoOpMonitor.INSTANCE;
                        } else {
                            sprintScreenMonitor2 = sprintScreenMonitor;
                        }
                        if ((i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                            sprintScreenDependenciesM357default = SprintScreenDependencies.INSTANCE.m357default();
                            i24 &= -113;
                        } else {
                            sprintScreenDependenciesM357default = sprintScreenDependencies;
                        }
                        if (i18 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh2 = jqavh;
                        }
                        if (i20 != 0) {
                            list4 = null;
                        } else {
                            list4 = list2;
                        }
                        if (i23 != 0) {
                            str2 = null;
                        } else {
                            str2 = str;
                        }
                        if (i25 != 0) {
                            mapEmptyMap = MapsKt.emptyMap();
                        } else {
                            mapEmptyMap = map;
                        }
                        function8 = function5;
                        list5 = list4;
                        str3 = str2;
                        if (i27 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        function10 = function6;
                        i29 = i24;
                    } else {
                        sFMiYaMK94T.qLLw0g();
                        if ((i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                            i24 &= -113;
                        }
                        function10 = function1;
                        function7 = function3;
                        sprintScreenMonitor2 = sprintScreenMonitor;
                        sprintScreenDependenciesM357default = sprintScreenDependencies;
                        jqavh2 = jqavh;
                        list5 = list2;
                        str3 = str;
                        mapEmptyMap = map;
                        function8 = function5;
                        i29 = i24;
                        function9 = function4;
                    }
                    sFMiYaMK94T.egsKh();
                    SprintScreenDependencies sprintScreenDependencies3 = sprintScreenDependenciesM357default;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(737407828, i13, i29, "com.paytm.sprint.sdk.SprintL2Screen (SprintL2Screen.kt:62)");
                    }
                    sFMiYaMK94T.rJCQt16(1910211229);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    int i35 = i29;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = new DefaultStateProvider();
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    defaultStateProvider = (DefaultStateProvider) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(1910230417);
                    z10 = false;
                    if ((1879048192 & i13) == 536870912) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    boolean z14 = z11;
                    if ((458752 & i13) == 131072) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    boolean zANB31q3 = z14 | z12 | sFMiYaMK94T.aNB31q(defaultStateProvider);
                    if ((i13 & 112) == 32) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    boolean z15 = zANB31q3 | z13;
                    if ((i13 & 896) != 256 || ((i13 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 && sFMiYaMK94T.aNB31q(parentStateProvider))) {
                        z10 = true;
                    }
                    zANB31q2 = z15 | z10 | sFMiYaMK94T.aNB31q(parentActionDispatcher) | sFMiYaMK94T.aNB31q(callbackScope);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (!zANB31q2 || objSgXstV2 == mY3jR.eszJ2B0a()) {
                        final Function1<? super Action, Boolean> function16 = function7;
                        objSgXstV2 = new Function1() { // from class: com.paytm.sprint.sdk.Qq2TyU2J
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(SprintL2ScreenKt.SprintL2Screen$lambda$2$lambda$1(function16, onDismiss, defaultStateProvider, resultKey, parentStateProvider, parentActionDispatcher, callbackScope, (Action) obj));
                            }
                        };
                        function11 = function16;
                        defaultStateProvider2 = defaultStateProvider;
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    } else {
                        defaultStateProvider2 = defaultStateProvider;
                        function11 = function7;
                    }
                    Function1 function17 = (Function1) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    int i36 = i35 << 12;
                    int i37 = (i13 & 14) | ((i35 >> 3) & 112) | ((i13 >> 9) & 896) | (57344 & i36) | (i36 & 458752) | (29360128 & i13);
                    int i38 = i35 << 15;
                    int i39 = i37 | (234881024 & i38) | (i38 & 1879048192);
                    int i40 = i35 >> 12;
                    int i41 = ((i13 >> 24) & 14) | (i40 & 112) | (i40 & 896);
                    List<? extends SprintCustomActionables> list8 = list3;
                    androidx.compose.ui.JQAVH jqavh4 = jqavh2;
                    SprintScreenMonitor sprintScreenMonitor4 = sprintScreenMonitor2;
                    Map<String, ? extends Function3<? super CustomNodeParams, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit>> map3 = mapEmptyMap;
                    SprintScreenKt.SprintScreen(model, jqavh4, onDismiss, function17, sprintScreenMonitor4, sprintScreenDependencies3, defaultStateProvider2, function8, list5, str3, list8, map3, function9, sFMiYaMK94T, i39, i41, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    list6 = list5;
                    str4 = str3;
                    list7 = list8;
                    map2 = map3;
                    function12 = function11;
                    jqavh3 = jqavh4;
                    sprintScreenMonitor3 = sprintScreenMonitor4;
                    function13 = function8;
                    function14 = function10;
                    function15 = function9;
                    sprintScreenDependencies2 = sprintScreenDependencies3;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.sprint.sdk.AfGFIA
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SprintL2ScreenKt.SprintL2Screen$lambda$3(model, resultKey, parentStateProvider, parentActionDispatcher, callbackScope, onDismiss, function14, function13, list7, function12, sprintScreenMonitor3, sprintScreenDependencies2, jqavh3, list6, str4, map2, function15, i10, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i24 = i22 | 24576;
            i25 = i12 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE;
            if (i25 != 0) {
                i24 |= 196608;
            } else if ((i11 & 196608) == 0) {
                if (sFMiYaMK94T.aNB31q(map)) {
                    i26 = 131072;
                } else {
                    i26 = 65536;
                }
                i24 |= i26;
            }
            i27 = i12 & 65536;
            if (i27 != 0) {
                i24 |= 1572864;
            } else if ((i11 & 1572864) == 0) {
                if (sFMiYaMK94T.aNB31q(function4)) {
                    i28 = 1048576;
                } else {
                    i28 = 524288;
                }
                i24 |= i28;
            }
            if ((i13 & 306259091) != 306259090) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if ((i12 & 64) != 0) {
                        function6 = null;
                    } else {
                        function6 = function1;
                    }
                    if (i32 != 0) {
                        function5 = null;
                    }
                    if (i33 != 0) {
                        list3 = null;
                    }
                    if (i34 != 0) {
                        function7 = null;
                    } else {
                        function7 = function3;
                    }
                    if (i14 != 0) {
                        sprintScreenMonitor2 = NoOpMonitor.INSTANCE;
                    } else {
                        sprintScreenMonitor2 = sprintScreenMonitor;
                    }
                    if ((i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                        sprintScreenDependenciesM357default = SprintScreenDependencies.INSTANCE.m357default();
                        i24 &= -113;
                    } else {
                        sprintScreenDependenciesM357default = sprintScreenDependencies;
                    }
                    if (i18 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i20 != 0) {
                        list4 = null;
                    } else {
                        list4 = list2;
                    }
                    if (i23 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (i25 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    function8 = function5;
                    list5 = list4;
                    str3 = str2;
                    if (i27 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    function10 = function6;
                    i29 = i24;
                } else {
                    if ((i12 & 64) != 0) {
                        function6 = null;
                    } else {
                        function6 = function1;
                    }
                    if (i32 != 0) {
                        function5 = null;
                    }
                    if (i33 != 0) {
                        list3 = null;
                    }
                    if (i34 != 0) {
                        function7 = null;
                    } else {
                        function7 = function3;
                    }
                    if (i14 != 0) {
                        sprintScreenMonitor2 = NoOpMonitor.INSTANCE;
                    } else {
                        sprintScreenMonitor2 = sprintScreenMonitor;
                    }
                    if ((i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                        sprintScreenDependenciesM357default = SprintScreenDependencies.INSTANCE.m357default();
                        i24 &= -113;
                    } else {
                        sprintScreenDependenciesM357default = sprintScreenDependencies;
                    }
                    if (i18 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i20 != 0) {
                        list4 = null;
                    } else {
                        list4 = list2;
                    }
                    if (i23 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (i25 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    function8 = function5;
                    list5 = list4;
                    str3 = str2;
                    if (i27 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    function10 = function6;
                    i29 = i24;
                }
                sFMiYaMK94T.egsKh();
                SprintScreenDependencies sprintScreenDependencies4 = sprintScreenDependenciesM357default;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(737407828, i13, i29, "com.paytm.sprint.sdk.SprintL2Screen (SprintL2Screen.kt:62)");
                }
                sFMiYaMK94T.rJCQt16(1910211229);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                int i310 = i29;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = new DefaultStateProvider();
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                defaultStateProvider = (DefaultStateProvider) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1910230417);
                z10 = false;
                if ((1879048192 & i13) == 536870912) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z16 = z11;
                if ((458752 & i13) == 131072) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean zANB31q4 = z16 | z12 | sFMiYaMK94T.aNB31q(defaultStateProvider);
                if ((i13 & 112) == 32) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                boolean z17 = zANB31q4 | z13;
                if ((i13 & 896) != 256) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                zANB31q2 = z17 | z10 | sFMiYaMK94T.aNB31q(parentActionDispatcher) | sFMiYaMK94T.aNB31q(callbackScope);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zANB31q2) {
                    final Function1 function18 = function7;
                    objSgXstV2 = new Function1() { // from class: com.paytm.sprint.sdk.Qq2TyU2J
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(SprintL2ScreenKt.SprintL2Screen$lambda$2$lambda$1(function18, onDismiss, defaultStateProvider, resultKey, parentStateProvider, parentActionDispatcher, callbackScope, (Action) obj));
                        }
                    };
                    function11 = function18;
                    defaultStateProvider2 = defaultStateProvider;
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    final Function1 function19 = function7;
                    objSgXstV2 = new Function1() { // from class: com.paytm.sprint.sdk.Qq2TyU2J
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(SprintL2ScreenKt.SprintL2Screen$lambda$2$lambda$1(function19, onDismiss, defaultStateProvider, resultKey, parentStateProvider, parentActionDispatcher, callbackScope, (Action) obj));
                        }
                    };
                    function11 = function19;
                    defaultStateProvider2 = defaultStateProvider;
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                Function1 function110 = (Function1) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                int i311 = i310 << 12;
                int i312 = (i13 & 14) | ((i310 >> 3) & 112) | ((i13 >> 9) & 896) | (57344 & i311) | (i311 & 458752) | (29360128 & i13);
                int i313 = i310 << 15;
                int i314 = i312 | (234881024 & i313) | (i313 & 1879048192);
                int i42 = i310 >> 12;
                int i43 = ((i13 >> 24) & 14) | (i42 & 112) | (i42 & 896);
                List<? extends SprintCustomActionables> list9 = list3;
                androidx.compose.ui.JQAVH jqavh5 = jqavh2;
                SprintScreenMonitor sprintScreenMonitor5 = sprintScreenMonitor2;
                Map<String, ? extends Function3<? super CustomNodeParams, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit>> map4 = mapEmptyMap;
                SprintScreenKt.SprintScreen(model, jqavh5, onDismiss, function110, sprintScreenMonitor5, sprintScreenDependencies4, defaultStateProvider2, function8, list5, str3, list9, map4, function9, sFMiYaMK94T, i314, i43, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                list6 = list5;
                str4 = str3;
                list7 = list9;
                map2 = map4;
                function12 = function11;
                jqavh3 = jqavh5;
                sprintScreenMonitor3 = sprintScreenMonitor5;
                function13 = function8;
                function14 = function10;
                function15 = function9;
                sprintScreenDependencies2 = sprintScreenDependencies4;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if ((i12 & 64) != 0) {
                        function6 = null;
                    } else {
                        function6 = function1;
                    }
                    if (i32 != 0) {
                        function5 = null;
                    }
                    if (i33 != 0) {
                        list3 = null;
                    }
                    if (i34 != 0) {
                        function7 = null;
                    } else {
                        function7 = function3;
                    }
                    if (i14 != 0) {
                        sprintScreenMonitor2 = NoOpMonitor.INSTANCE;
                    } else {
                        sprintScreenMonitor2 = sprintScreenMonitor;
                    }
                    if ((i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                        sprintScreenDependenciesM357default = SprintScreenDependencies.INSTANCE.m357default();
                        i24 &= -113;
                    } else {
                        sprintScreenDependenciesM357default = sprintScreenDependencies;
                    }
                    if (i18 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i20 != 0) {
                        list4 = null;
                    } else {
                        list4 = list2;
                    }
                    if (i23 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (i25 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    function8 = function5;
                    list5 = list4;
                    str3 = str2;
                    if (i27 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    function10 = function6;
                    i29 = i24;
                } else {
                    if ((i12 & 64) != 0) {
                        function6 = null;
                    } else {
                        function6 = function1;
                    }
                    if (i32 != 0) {
                        function5 = null;
                    }
                    if (i33 != 0) {
                        list3 = null;
                    }
                    if (i34 != 0) {
                        function7 = null;
                    } else {
                        function7 = function3;
                    }
                    if (i14 != 0) {
                        sprintScreenMonitor2 = NoOpMonitor.INSTANCE;
                    } else {
                        sprintScreenMonitor2 = sprintScreenMonitor;
                    }
                    if ((i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                        sprintScreenDependenciesM357default = SprintScreenDependencies.INSTANCE.m357default();
                        i24 &= -113;
                    } else {
                        sprintScreenDependenciesM357default = sprintScreenDependencies;
                    }
                    if (i18 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i20 != 0) {
                        list4 = null;
                    } else {
                        list4 = list2;
                    }
                    if (i23 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (i25 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    function8 = function5;
                    list5 = list4;
                    str3 = str2;
                    if (i27 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    function10 = function6;
                    i29 = i24;
                }
                sFMiYaMK94T.egsKh();
                SprintScreenDependencies sprintScreenDependencies5 = sprintScreenDependenciesM357default;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(737407828, i13, i29, "com.paytm.sprint.sdk.SprintL2Screen (SprintL2Screen.kt:62)");
                }
                sFMiYaMK94T.rJCQt16(1910211229);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                int i315 = i29;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = new DefaultStateProvider();
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                defaultStateProvider = (DefaultStateProvider) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1910230417);
                z10 = false;
                if ((1879048192 & i13) == 536870912) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z18 = z11;
                if ((458752 & i13) == 131072) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean zANB31q5 = z18 | z12 | sFMiYaMK94T.aNB31q(defaultStateProvider);
                if ((i13 & 112) == 32) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                boolean z19 = zANB31q5 | z13;
                if ((i13 & 896) != 256) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                zANB31q2 = z19 | z10 | sFMiYaMK94T.aNB31q(parentActionDispatcher) | sFMiYaMK94T.aNB31q(callbackScope);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zANB31q2) {
                    final Function1 function111 = function7;
                    objSgXstV2 = new Function1() { // from class: com.paytm.sprint.sdk.Qq2TyU2J
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(SprintL2ScreenKt.SprintL2Screen$lambda$2$lambda$1(function111, onDismiss, defaultStateProvider, resultKey, parentStateProvider, parentActionDispatcher, callbackScope, (Action) obj));
                        }
                    };
                    function11 = function111;
                    defaultStateProvider2 = defaultStateProvider;
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    final Function1 function112 = function7;
                    objSgXstV2 = new Function1() { // from class: com.paytm.sprint.sdk.Qq2TyU2J
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(SprintL2ScreenKt.SprintL2Screen$lambda$2$lambda$1(function112, onDismiss, defaultStateProvider, resultKey, parentStateProvider, parentActionDispatcher, callbackScope, (Action) obj));
                        }
                    };
                    function11 = function112;
                    defaultStateProvider2 = defaultStateProvider;
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                Function1 function113 = (Function1) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                int i316 = i315 << 12;
                int i317 = (i13 & 14) | ((i315 >> 3) & 112) | ((i13 >> 9) & 896) | (57344 & i316) | (i316 & 458752) | (29360128 & i13);
                int i318 = i315 << 15;
                int i319 = i317 | (234881024 & i318) | (i318 & 1879048192);
                int i44 = i315 >> 12;
                int i45 = ((i13 >> 24) & 14) | (i44 & 112) | (i44 & 896);
                List<? extends SprintCustomActionables> list10 = list3;
                androidx.compose.ui.JQAVH jqavh6 = jqavh2;
                SprintScreenMonitor sprintScreenMonitor6 = sprintScreenMonitor2;
                Map<String, ? extends Function3<? super CustomNodeParams, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit>> map5 = mapEmptyMap;
                SprintScreenKt.SprintScreen(model, jqavh6, onDismiss, function113, sprintScreenMonitor6, sprintScreenDependencies5, defaultStateProvider2, function8, list5, str3, list10, map5, function9, sFMiYaMK94T, i319, i45, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                list6 = list5;
                str4 = str3;
                list7 = list10;
                map2 = map5;
                function12 = function11;
                jqavh3 = jqavh6;
                sprintScreenMonitor3 = sprintScreenMonitor6;
                function13 = function8;
                function14 = function10;
                function15 = function9;
                sprintScreenDependencies2 = sprintScreenDependencies5;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.sprint.sdk.AfGFIA
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SprintL2ScreenKt.SprintL2Screen$lambda$3(model, resultKey, parentStateProvider, parentActionDispatcher, callbackScope, onDismiss, function14, function13, list7, function12, sprintScreenMonitor3, sprintScreenDependencies2, jqavh3, list6, str4, map2, function15, i10, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i13 |= 805306368;
        i14 = i12 & RedirectTrail.MAX_SERIALIZED_LEN;
        if (i14 != 0) {
            i15 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            if ((i11 & 8) == 0) {
                zANB31q = sFMiYaMK94T.mTWLV(sprintScreenMonitor);
            } else {
                zANB31q = sFMiYaMK94T.aNB31q(sprintScreenMonitor);
            }
            if (zANB31q) {
                i16 = 4;
            } else {
                i16 = 2;
            }
            i15 = i11 | i16;
        } else {
            i15 = i11;
        }
        if ((i11 & 48) != 0) {
            i15 |= ((i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) == 0 || !sFMiYaMK94T.aNB31q(sprintScreenDependencies)) ? 16 : 32;
        }
        i17 = i15;
        i18 = i12 & 4096;
        if (i18 != 0) {
            i19 = i17 | 384;
        } else if ((i11 & 384) == 0) {
            i19 = i17 | (sFMiYaMK94T.mTWLV(jqavh) ? 256 : 128);
        } else {
            i19 = i17;
        }
        i20 = i12 & 8192;
        if (i20 != 0) {
            i22 = i19 | 3072;
        } else {
            i21 = i19;
            if ((i11 & 3072) != 0) {
                if (sFMiYaMK94T.aNB31q(list2)) {
                    i31 = 2048;
                }
                i21 |= i31;
            }
            i22 = i21;
        }
        i23 = i12 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
        if (i23 != 0) {
            i24 = i22;
            if ((i11 & 24576) == 0) {
                i24 |= sFMiYaMK94T.mTWLV(str) ? 16384 : 8192;
            }
            i25 = i12 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE;
            if (i25 != 0) {
                i24 |= 196608;
            } else if ((i11 & 196608) == 0) {
                if (sFMiYaMK94T.aNB31q(map)) {
                    i26 = 131072;
                } else {
                    i26 = 65536;
                }
                i24 |= i26;
            }
            i27 = i12 & 65536;
            if (i27 != 0) {
                i24 |= 1572864;
            } else if ((i11 & 1572864) == 0) {
                if (sFMiYaMK94T.aNB31q(function4)) {
                    i28 = 1048576;
                } else {
                    i28 = 524288;
                }
                i24 |= i28;
            }
            if ((i13 & 306259091) != 306259090) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if ((i12 & 64) != 0) {
                        function6 = null;
                    } else {
                        function6 = function1;
                    }
                    if (i32 != 0) {
                        function5 = null;
                    }
                    if (i33 != 0) {
                        list3 = null;
                    }
                    if (i34 != 0) {
                        function7 = null;
                    } else {
                        function7 = function3;
                    }
                    if (i14 != 0) {
                        sprintScreenMonitor2 = NoOpMonitor.INSTANCE;
                    } else {
                        sprintScreenMonitor2 = sprintScreenMonitor;
                    }
                    if ((i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                        sprintScreenDependenciesM357default = SprintScreenDependencies.INSTANCE.m357default();
                        i24 &= -113;
                    } else {
                        sprintScreenDependenciesM357default = sprintScreenDependencies;
                    }
                    if (i18 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i20 != 0) {
                        list4 = null;
                    } else {
                        list4 = list2;
                    }
                    if (i23 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (i25 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    function8 = function5;
                    list5 = list4;
                    str3 = str2;
                    if (i27 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    function10 = function6;
                    i29 = i24;
                } else {
                    if ((i12 & 64) != 0) {
                        function6 = null;
                    } else {
                        function6 = function1;
                    }
                    if (i32 != 0) {
                        function5 = null;
                    }
                    if (i33 != 0) {
                        list3 = null;
                    }
                    if (i34 != 0) {
                        function7 = null;
                    } else {
                        function7 = function3;
                    }
                    if (i14 != 0) {
                        sprintScreenMonitor2 = NoOpMonitor.INSTANCE;
                    } else {
                        sprintScreenMonitor2 = sprintScreenMonitor;
                    }
                    if ((i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                        sprintScreenDependenciesM357default = SprintScreenDependencies.INSTANCE.m357default();
                        i24 &= -113;
                    } else {
                        sprintScreenDependenciesM357default = sprintScreenDependencies;
                    }
                    if (i18 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i20 != 0) {
                        list4 = null;
                    } else {
                        list4 = list2;
                    }
                    if (i23 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (i25 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    function8 = function5;
                    list5 = list4;
                    str3 = str2;
                    if (i27 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    function10 = function6;
                    i29 = i24;
                }
                sFMiYaMK94T.egsKh();
                SprintScreenDependencies sprintScreenDependencies6 = sprintScreenDependenciesM357default;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(737407828, i13, i29, "com.paytm.sprint.sdk.SprintL2Screen (SprintL2Screen.kt:62)");
                }
                sFMiYaMK94T.rJCQt16(1910211229);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                int i3110 = i29;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = new DefaultStateProvider();
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                defaultStateProvider = (DefaultStateProvider) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1910230417);
                z10 = false;
                if ((1879048192 & i13) == 536870912) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z110 = z11;
                if ((458752 & i13) == 131072) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean zANB31q6 = z110 | z12 | sFMiYaMK94T.aNB31q(defaultStateProvider);
                if ((i13 & 112) == 32) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                boolean z111 = zANB31q6 | z13;
                if ((i13 & 896) != 256) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                zANB31q2 = z111 | z10 | sFMiYaMK94T.aNB31q(parentActionDispatcher) | sFMiYaMK94T.aNB31q(callbackScope);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zANB31q2) {
                    final Function1 function114 = function7;
                    objSgXstV2 = new Function1() { // from class: com.paytm.sprint.sdk.Qq2TyU2J
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(SprintL2ScreenKt.SprintL2Screen$lambda$2$lambda$1(function114, onDismiss, defaultStateProvider, resultKey, parentStateProvider, parentActionDispatcher, callbackScope, (Action) obj));
                        }
                    };
                    function11 = function114;
                    defaultStateProvider2 = defaultStateProvider;
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    final Function1 function115 = function7;
                    objSgXstV2 = new Function1() { // from class: com.paytm.sprint.sdk.Qq2TyU2J
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(SprintL2ScreenKt.SprintL2Screen$lambda$2$lambda$1(function115, onDismiss, defaultStateProvider, resultKey, parentStateProvider, parentActionDispatcher, callbackScope, (Action) obj));
                        }
                    };
                    function11 = function115;
                    defaultStateProvider2 = defaultStateProvider;
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                Function1 function116 = (Function1) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                int i3111 = i3110 << 12;
                int i3112 = (i13 & 14) | ((i3110 >> 3) & 112) | ((i13 >> 9) & 896) | (57344 & i3111) | (i3111 & 458752) | (29360128 & i13);
                int i3113 = i3110 << 15;
                int i3114 = i3112 | (234881024 & i3113) | (i3113 & 1879048192);
                int i46 = i3110 >> 12;
                int i47 = ((i13 >> 24) & 14) | (i46 & 112) | (i46 & 896);
                List<? extends SprintCustomActionables> list11 = list3;
                androidx.compose.ui.JQAVH jqavh7 = jqavh2;
                SprintScreenMonitor sprintScreenMonitor7 = sprintScreenMonitor2;
                Map<String, ? extends Function3<? super CustomNodeParams, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit>> map6 = mapEmptyMap;
                SprintScreenKt.SprintScreen(model, jqavh7, onDismiss, function116, sprintScreenMonitor7, sprintScreenDependencies6, defaultStateProvider2, function8, list5, str3, list11, map6, function9, sFMiYaMK94T, i3114, i47, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                list6 = list5;
                str4 = str3;
                list7 = list11;
                map2 = map6;
                function12 = function11;
                jqavh3 = jqavh7;
                sprintScreenMonitor3 = sprintScreenMonitor7;
                function13 = function8;
                function14 = function10;
                function15 = function9;
                sprintScreenDependencies2 = sprintScreenDependencies6;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if ((i12 & 64) != 0) {
                        function6 = null;
                    } else {
                        function6 = function1;
                    }
                    if (i32 != 0) {
                        function5 = null;
                    }
                    if (i33 != 0) {
                        list3 = null;
                    }
                    if (i34 != 0) {
                        function7 = null;
                    } else {
                        function7 = function3;
                    }
                    if (i14 != 0) {
                        sprintScreenMonitor2 = NoOpMonitor.INSTANCE;
                    } else {
                        sprintScreenMonitor2 = sprintScreenMonitor;
                    }
                    if ((i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                        sprintScreenDependenciesM357default = SprintScreenDependencies.INSTANCE.m357default();
                        i24 &= -113;
                    } else {
                        sprintScreenDependenciesM357default = sprintScreenDependencies;
                    }
                    if (i18 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i20 != 0) {
                        list4 = null;
                    } else {
                        list4 = list2;
                    }
                    if (i23 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (i25 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    function8 = function5;
                    list5 = list4;
                    str3 = str2;
                    if (i27 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    function10 = function6;
                    i29 = i24;
                } else {
                    if ((i12 & 64) != 0) {
                        function6 = null;
                    } else {
                        function6 = function1;
                    }
                    if (i32 != 0) {
                        function5 = null;
                    }
                    if (i33 != 0) {
                        list3 = null;
                    }
                    if (i34 != 0) {
                        function7 = null;
                    } else {
                        function7 = function3;
                    }
                    if (i14 != 0) {
                        sprintScreenMonitor2 = NoOpMonitor.INSTANCE;
                    } else {
                        sprintScreenMonitor2 = sprintScreenMonitor;
                    }
                    if ((i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                        sprintScreenDependenciesM357default = SprintScreenDependencies.INSTANCE.m357default();
                        i24 &= -113;
                    } else {
                        sprintScreenDependenciesM357default = sprintScreenDependencies;
                    }
                    if (i18 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i20 != 0) {
                        list4 = null;
                    } else {
                        list4 = list2;
                    }
                    if (i23 != 0) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    if (i25 != 0) {
                        mapEmptyMap = MapsKt.emptyMap();
                    } else {
                        mapEmptyMap = map;
                    }
                    function8 = function5;
                    list5 = list4;
                    str3 = str2;
                    if (i27 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    function10 = function6;
                    i29 = i24;
                }
                sFMiYaMK94T.egsKh();
                SprintScreenDependencies sprintScreenDependencies7 = sprintScreenDependenciesM357default;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(737407828, i13, i29, "com.paytm.sprint.sdk.SprintL2Screen (SprintL2Screen.kt:62)");
                }
                sFMiYaMK94T.rJCQt16(1910211229);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                int i3115 = i29;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = new DefaultStateProvider();
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                defaultStateProvider = (DefaultStateProvider) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(1910230417);
                z10 = false;
                if ((1879048192 & i13) == 536870912) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z112 = z11;
                if ((458752 & i13) == 131072) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean zANB31q7 = z112 | z12 | sFMiYaMK94T.aNB31q(defaultStateProvider);
                if ((i13 & 112) == 32) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                boolean z113 = zANB31q7 | z13;
                if ((i13 & 896) != 256) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                zANB31q2 = z113 | z10 | sFMiYaMK94T.aNB31q(parentActionDispatcher) | sFMiYaMK94T.aNB31q(callbackScope);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zANB31q2) {
                    final Function1 function117 = function7;
                    objSgXstV2 = new Function1() { // from class: com.paytm.sprint.sdk.Qq2TyU2J
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(SprintL2ScreenKt.SprintL2Screen$lambda$2$lambda$1(function117, onDismiss, defaultStateProvider, resultKey, parentStateProvider, parentActionDispatcher, callbackScope, (Action) obj));
                        }
                    };
                    function11 = function117;
                    defaultStateProvider2 = defaultStateProvider;
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    final Function1 function118 = function7;
                    objSgXstV2 = new Function1() { // from class: com.paytm.sprint.sdk.Qq2TyU2J
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(SprintL2ScreenKt.SprintL2Screen$lambda$2$lambda$1(function118, onDismiss, defaultStateProvider, resultKey, parentStateProvider, parentActionDispatcher, callbackScope, (Action) obj));
                        }
                    };
                    function11 = function118;
                    defaultStateProvider2 = defaultStateProvider;
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                Function1 function119 = (Function1) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                int i3116 = i3115 << 12;
                int i3117 = (i13 & 14) | ((i3115 >> 3) & 112) | ((i13 >> 9) & 896) | (57344 & i3116) | (i3116 & 458752) | (29360128 & i13);
                int i3118 = i3115 << 15;
                int i3119 = i3117 | (234881024 & i3118) | (i3118 & 1879048192);
                int i48 = i3115 >> 12;
                int i49 = ((i13 >> 24) & 14) | (i48 & 112) | (i48 & 896);
                List<? extends SprintCustomActionables> list12 = list3;
                androidx.compose.ui.JQAVH jqavh8 = jqavh2;
                SprintScreenMonitor sprintScreenMonitor8 = sprintScreenMonitor2;
                Map<String, ? extends Function3<? super CustomNodeParams, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit>> map7 = mapEmptyMap;
                SprintScreenKt.SprintScreen(model, jqavh8, onDismiss, function119, sprintScreenMonitor8, sprintScreenDependencies7, defaultStateProvider2, function8, list5, str3, list12, map7, function9, sFMiYaMK94T, i3119, i49, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                list6 = list5;
                str4 = str3;
                list7 = list12;
                map2 = map7;
                function12 = function11;
                jqavh3 = jqavh8;
                sprintScreenMonitor3 = sprintScreenMonitor8;
                function13 = function8;
                function14 = function10;
                function15 = function9;
                sprintScreenDependencies2 = sprintScreenDependencies7;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.sprint.sdk.AfGFIA
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SprintL2ScreenKt.SprintL2Screen$lambda$3(model, resultKey, parentStateProvider, parentActionDispatcher, callbackScope, onDismiss, function14, function13, list7, function12, sprintScreenMonitor3, sprintScreenDependencies2, jqavh3, list6, str4, map2, function15, i10, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i24 = i22 | 24576;
        i25 = i12 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE;
        if (i25 != 0) {
            i24 |= 196608;
        } else if ((i11 & 196608) == 0) {
            if (sFMiYaMK94T.aNB31q(map)) {
                i26 = 131072;
            } else {
                i26 = 65536;
            }
            i24 |= i26;
        }
        i27 = i12 & 65536;
        if (i27 != 0) {
            i24 |= 1572864;
        } else if ((i11 & 1572864) == 0) {
            if (sFMiYaMK94T.aNB31q(function4)) {
                i28 = 1048576;
            } else {
                i28 = 524288;
            }
            i24 |= i28;
        }
        if ((i13 & 306259091) != 306259090) {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if ((i12 & 64) != 0) {
                    function6 = null;
                } else {
                    function6 = function1;
                }
                if (i32 != 0) {
                    function5 = null;
                }
                if (i33 != 0) {
                    list3 = null;
                }
                if (i34 != 0) {
                    function7 = null;
                } else {
                    function7 = function3;
                }
                if (i14 != 0) {
                    sprintScreenMonitor2 = NoOpMonitor.INSTANCE;
                } else {
                    sprintScreenMonitor2 = sprintScreenMonitor;
                }
                if ((i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                    sprintScreenDependenciesM357default = SprintScreenDependencies.INSTANCE.m357default();
                    i24 &= -113;
                } else {
                    sprintScreenDependenciesM357default = sprintScreenDependencies;
                }
                if (i18 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh2 = jqavh;
                }
                if (i20 != 0) {
                    list4 = null;
                } else {
                    list4 = list2;
                }
                if (i23 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if (i25 != 0) {
                    mapEmptyMap = MapsKt.emptyMap();
                } else {
                    mapEmptyMap = map;
                }
                function8 = function5;
                list5 = list4;
                str3 = str2;
                if (i27 != 0) {
                    function9 = null;
                } else {
                    function9 = function4;
                }
                function10 = function6;
                i29 = i24;
            } else {
                if ((i12 & 64) != 0) {
                    function6 = null;
                } else {
                    function6 = function1;
                }
                if (i32 != 0) {
                    function5 = null;
                }
                if (i33 != 0) {
                    list3 = null;
                }
                if (i34 != 0) {
                    function7 = null;
                } else {
                    function7 = function3;
                }
                if (i14 != 0) {
                    sprintScreenMonitor2 = NoOpMonitor.INSTANCE;
                } else {
                    sprintScreenMonitor2 = sprintScreenMonitor;
                }
                if ((i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                    sprintScreenDependenciesM357default = SprintScreenDependencies.INSTANCE.m357default();
                    i24 &= -113;
                } else {
                    sprintScreenDependenciesM357default = sprintScreenDependencies;
                }
                if (i18 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh2 = jqavh;
                }
                if (i20 != 0) {
                    list4 = null;
                } else {
                    list4 = list2;
                }
                if (i23 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if (i25 != 0) {
                    mapEmptyMap = MapsKt.emptyMap();
                } else {
                    mapEmptyMap = map;
                }
                function8 = function5;
                list5 = list4;
                str3 = str2;
                if (i27 != 0) {
                    function9 = null;
                } else {
                    function9 = function4;
                }
                function10 = function6;
                i29 = i24;
            }
            sFMiYaMK94T.egsKh();
            SprintScreenDependencies sprintScreenDependencies8 = sprintScreenDependenciesM357default;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(737407828, i13, i29, "com.paytm.sprint.sdk.SprintL2Screen (SprintL2Screen.kt:62)");
            }
            sFMiYaMK94T.rJCQt16(1910211229);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            int i31110 = i29;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = new DefaultStateProvider();
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            defaultStateProvider = (DefaultStateProvider) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1910230417);
            z10 = false;
            if ((1879048192 & i13) == 536870912) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean z114 = z11;
            if ((458752 & i13) == 131072) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean zANB31q8 = z114 | z12 | sFMiYaMK94T.aNB31q(defaultStateProvider);
            if ((i13 & 112) == 32) {
                z13 = true;
            } else {
                z13 = false;
            }
            boolean z115 = zANB31q8 | z13;
            if ((i13 & 896) != 256) {
                z10 = true;
            } else {
                z10 = true;
            }
            zANB31q2 = z115 | z10 | sFMiYaMK94T.aNB31q(parentActionDispatcher) | sFMiYaMK94T.aNB31q(callbackScope);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zANB31q2) {
                final Function1 function1110 = function7;
                objSgXstV2 = new Function1() { // from class: com.paytm.sprint.sdk.Qq2TyU2J
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(SprintL2ScreenKt.SprintL2Screen$lambda$2$lambda$1(function1110, onDismiss, defaultStateProvider, resultKey, parentStateProvider, parentActionDispatcher, callbackScope, (Action) obj));
                    }
                };
                function11 = function1110;
                defaultStateProvider2 = defaultStateProvider;
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                final Function1 function1111 = function7;
                objSgXstV2 = new Function1() { // from class: com.paytm.sprint.sdk.Qq2TyU2J
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(SprintL2ScreenKt.SprintL2Screen$lambda$2$lambda$1(function1111, onDismiss, defaultStateProvider, resultKey, parentStateProvider, parentActionDispatcher, callbackScope, (Action) obj));
                    }
                };
                function11 = function1111;
                defaultStateProvider2 = defaultStateProvider;
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            Function1 function1112 = (Function1) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            int i31111 = i31110 << 12;
            int i31112 = (i13 & 14) | ((i31110 >> 3) & 112) | ((i13 >> 9) & 896) | (57344 & i31111) | (i31111 & 458752) | (29360128 & i13);
            int i31113 = i31110 << 15;
            int i31114 = i31112 | (234881024 & i31113) | (i31113 & 1879048192);
            int i410 = i31110 >> 12;
            int i411 = ((i13 >> 24) & 14) | (i410 & 112) | (i410 & 896);
            List<? extends SprintCustomActionables> list13 = list3;
            androidx.compose.ui.JQAVH jqavh9 = jqavh2;
            SprintScreenMonitor sprintScreenMonitor9 = sprintScreenMonitor2;
            Map<String, ? extends Function3<? super CustomNodeParams, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit>> map8 = mapEmptyMap;
            SprintScreenKt.SprintScreen(model, jqavh9, onDismiss, function1112, sprintScreenMonitor9, sprintScreenDependencies8, defaultStateProvider2, function8, list5, str3, list13, map8, function9, sFMiYaMK94T, i31114, i411, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            list6 = list5;
            str4 = str3;
            list7 = list13;
            map2 = map8;
            function12 = function11;
            jqavh3 = jqavh9;
            sprintScreenMonitor3 = sprintScreenMonitor9;
            function13 = function8;
            function14 = function10;
            function15 = function9;
            sprintScreenDependencies2 = sprintScreenDependencies8;
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if ((i12 & 64) != 0) {
                    function6 = null;
                } else {
                    function6 = function1;
                }
                if (i32 != 0) {
                    function5 = null;
                }
                if (i33 != 0) {
                    list3 = null;
                }
                if (i34 != 0) {
                    function7 = null;
                } else {
                    function7 = function3;
                }
                if (i14 != 0) {
                    sprintScreenMonitor2 = NoOpMonitor.INSTANCE;
                } else {
                    sprintScreenMonitor2 = sprintScreenMonitor;
                }
                if ((i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                    sprintScreenDependenciesM357default = SprintScreenDependencies.INSTANCE.m357default();
                    i24 &= -113;
                } else {
                    sprintScreenDependenciesM357default = sprintScreenDependencies;
                }
                if (i18 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh2 = jqavh;
                }
                if (i20 != 0) {
                    list4 = null;
                } else {
                    list4 = list2;
                }
                if (i23 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if (i25 != 0) {
                    mapEmptyMap = MapsKt.emptyMap();
                } else {
                    mapEmptyMap = map;
                }
                function8 = function5;
                list5 = list4;
                str3 = str2;
                if (i27 != 0) {
                    function9 = null;
                } else {
                    function9 = function4;
                }
                function10 = function6;
                i29 = i24;
            } else {
                if ((i12 & 64) != 0) {
                    function6 = null;
                } else {
                    function6 = function1;
                }
                if (i32 != 0) {
                    function5 = null;
                }
                if (i33 != 0) {
                    list3 = null;
                }
                if (i34 != 0) {
                    function7 = null;
                } else {
                    function7 = function3;
                }
                if (i14 != 0) {
                    sprintScreenMonitor2 = NoOpMonitor.INSTANCE;
                } else {
                    sprintScreenMonitor2 = sprintScreenMonitor;
                }
                if ((i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                    sprintScreenDependenciesM357default = SprintScreenDependencies.INSTANCE.m357default();
                    i24 &= -113;
                } else {
                    sprintScreenDependenciesM357default = sprintScreenDependencies;
                }
                if (i18 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh2 = jqavh;
                }
                if (i20 != 0) {
                    list4 = null;
                } else {
                    list4 = list2;
                }
                if (i23 != 0) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if (i25 != 0) {
                    mapEmptyMap = MapsKt.emptyMap();
                } else {
                    mapEmptyMap = map;
                }
                function8 = function5;
                list5 = list4;
                str3 = str2;
                if (i27 != 0) {
                    function9 = null;
                } else {
                    function9 = function4;
                }
                function10 = function6;
                i29 = i24;
            }
            sFMiYaMK94T.egsKh();
            SprintScreenDependencies sprintScreenDependencies9 = sprintScreenDependenciesM357default;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(737407828, i13, i29, "com.paytm.sprint.sdk.SprintL2Screen (SprintL2Screen.kt:62)");
            }
            sFMiYaMK94T.rJCQt16(1910211229);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            int i31115 = i29;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = new DefaultStateProvider();
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            defaultStateProvider = (DefaultStateProvider) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1910230417);
            z10 = false;
            if ((1879048192 & i13) == 536870912) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean z116 = z11;
            if ((458752 & i13) == 131072) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean zANB31q9 = z116 | z12 | sFMiYaMK94T.aNB31q(defaultStateProvider);
            if ((i13 & 112) == 32) {
                z13 = true;
            } else {
                z13 = false;
            }
            boolean z117 = zANB31q9 | z13;
            if ((i13 & 896) != 256) {
                z10 = true;
            } else {
                z10 = true;
            }
            zANB31q2 = z117 | z10 | sFMiYaMK94T.aNB31q(parentActionDispatcher) | sFMiYaMK94T.aNB31q(callbackScope);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zANB31q2) {
                final Function1 function1113 = function7;
                objSgXstV2 = new Function1() { // from class: com.paytm.sprint.sdk.Qq2TyU2J
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(SprintL2ScreenKt.SprintL2Screen$lambda$2$lambda$1(function1113, onDismiss, defaultStateProvider, resultKey, parentStateProvider, parentActionDispatcher, callbackScope, (Action) obj));
                    }
                };
                function11 = function1113;
                defaultStateProvider2 = defaultStateProvider;
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                final Function1 function1114 = function7;
                objSgXstV2 = new Function1() { // from class: com.paytm.sprint.sdk.Qq2TyU2J
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(SprintL2ScreenKt.SprintL2Screen$lambda$2$lambda$1(function1114, onDismiss, defaultStateProvider, resultKey, parentStateProvider, parentActionDispatcher, callbackScope, (Action) obj));
                    }
                };
                function11 = function1114;
                defaultStateProvider2 = defaultStateProvider;
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            Function1 function1115 = (Function1) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            int i31116 = i31115 << 12;
            int i31117 = (i13 & 14) | ((i31115 >> 3) & 112) | ((i13 >> 9) & 896) | (57344 & i31116) | (i31116 & 458752) | (29360128 & i13);
            int i31118 = i31115 << 15;
            int i31119 = i31117 | (234881024 & i31118) | (i31118 & 1879048192);
            int i412 = i31115 >> 12;
            int i413 = ((i13 >> 24) & 14) | (i412 & 112) | (i412 & 896);
            List<? extends SprintCustomActionables> list14 = list3;
            androidx.compose.ui.JQAVH jqavh10 = jqavh2;
            SprintScreenMonitor sprintScreenMonitor10 = sprintScreenMonitor2;
            Map<String, ? extends Function3<? super CustomNodeParams, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit>> map9 = mapEmptyMap;
            SprintScreenKt.SprintScreen(model, jqavh10, onDismiss, function1115, sprintScreenMonitor10, sprintScreenDependencies9, defaultStateProvider2, function8, list5, str3, list14, map9, function9, sFMiYaMK94T, i31119, i413, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            list6 = list5;
            str4 = str3;
            list7 = list14;
            map2 = map9;
            function12 = function11;
            jqavh3 = jqavh10;
            sprintScreenMonitor3 = sprintScreenMonitor10;
            function13 = function8;
            function14 = function10;
            function15 = function9;
            sprintScreenDependencies2 = sprintScreenDependencies9;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.sprint.sdk.AfGFIA
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SprintL2ScreenKt.SprintL2Screen$lambda$3(model, resultKey, parentStateProvider, parentActionDispatcher, callbackScope, onDismiss, function14, function13, list7, function12, sprintScreenMonitor3, sprintScreenDependencies2, jqavh3, list6, str4, map2, function15, i10, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SprintL2Screen$lambda$2$lambda$1(Function1 function1, Function0 function0, DefaultStateProvider defaultStateProvider, String str, StateProvider stateProvider, ActionDispatcher actionDispatcher, kotlinx.coroutines.QLaNltKD qLaNltKD, Action action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (function1 != null && ((Boolean) function1.invoke(action)).booleanValue()) {
            return true;
        }
        if (action instanceof Action.GoBack) {
            function0.invoke();
            return true;
        }
        if (!(action instanceof Action.SubmitDialog)) {
            return false;
        }
        handleSubmitDialog((Action.SubmitDialog) action, defaultStateProvider, str, stateProvider, actionDispatcher, qLaNltKD, function0);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SprintL2Screen$lambda$3(SprintModel sprintModel, String str, StateProvider stateProvider, ActionDispatcher actionDispatcher, kotlinx.coroutines.QLaNltKD qLaNltKD, Function0 function0, Function1 function1, Function1 function2, List list, Function1 function3, SprintScreenMonitor sprintScreenMonitor, SprintScreenDependencies sprintScreenDependencies, androidx.compose.ui.JQAVH jqavh, List list2, String str2, Map map, Function2 function4, int i10, int i11, int i12, androidx.compose.runtime.SFMiYa sFMiYa, int i13) {
        SprintL2Screen(sprintModel, str, stateProvider, actionDispatcher, qLaNltKD, function0, function1, function2, list, function3, sprintScreenMonitor, sprintScreenDependencies, jqavh, list2, str2, map, function4, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), androidx.compose.runtime.FOuNY.eszJ2B0a(i11), i12);
        return Unit.INSTANCE;
    }

    public static final void handleSubmitDialog(Action.SubmitDialog action, StateProvider l2StateProvider, String resultKey, StateProvider parentStateProvider, ActionDispatcher parentActionDispatcher, kotlinx.coroutines.QLaNltKD callbackScope, Function0<Unit> onDismiss) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(l2StateProvider, "l2StateProvider");
        Intrinsics.checkNotNullParameter(resultKey, "resultKey");
        Intrinsics.checkNotNullParameter(parentStateProvider, "parentStateProvider");
        Intrinsics.checkNotNullParameter(parentActionDispatcher, "parentActionDispatcher");
        Intrinsics.checkNotNullParameter(callbackScope, "callbackScope");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Map<String, Object> formData = action.getFormId() != null ? l2StateProvider.getFormData(action.getFormId()) : MapsKt.emptyMap();
        Map<String, String> data = action.getData();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(data.size()));
        Iterator<T> it2 = data.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            linkedHashMap.put(entry.getKey(), (String) entry.getValue());
        }
        Map map = MapsKt.toMap(MapsKt.plus(formData, linkedHashMap));
        if (!map.isEmpty()) {
            for (Map.Entry entry2 : map.entrySet()) {
                String str = (String) entry2.getKey();
                parentStateProvider.setValue(resultKey + "." + str, entry2.getValue());
            }
        }
        parentStateProvider.setValue(resultKey + ".data", map);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(callbackScope, null, null, new AnonymousClass2(action, parentActionDispatcher, null), 3, null);
        onDismiss.invoke();
    }
}
