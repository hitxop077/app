package com.paytm.sprint.sdk.analytics;

import com.paytm.sprint.sdk.SprintConfig;
import com.paytm.sprint.sdk.SprintSDK;
import com.paytm.sprint.sdk.debug.AnalyticsTraceEntry;
import com.paytm.sprint.sdk.debug.SprintLogger;
import com.paytm.sprint.sdk.platform.TimeUtils_androidKt;
import com.paytm.sprint.sdk.sdui.actions.ActionEvent;
import com.paytm.sprint.sdk.sdui.actions.ExpressionEvaluator;
import com.paytm.sprint.sdk.sdui.actions.StateProvider;
import com.paytm.sprint.sdk.sdui.engine.BindsValue;
import com.paytm.sprint.sdk.sdui.engine.LayoutComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.serialization.json.JsonElement;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0000\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 q2\u00020\u0001:\u0001qBG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b¢\u0006\u0004\b\u000f\u0010\u0010B!\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u0015J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ4\u0010%\u001a\u00020$2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\b\u0010!\u001a\u0004\u0018\u00010\u00122\b\u0010#\u001a\u0004\u0018\u00010\"H\u0082@¢\u0006\u0004\b%\u0010&J3\u0010(\u001a\u00020'2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\b\u0010!\u001a\u0004\u0018\u00010\u00122\b\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020*2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\u00122\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100J+\u00104\u001a\u00020\t2\b\u00101\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001e\u001a\u00020\u001d2\b\u00103\u001a\u0004\u0018\u000102H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b6\u00107J/\u0010:\u001a\u00020\u00122\u0006\u00109\u001a\u0002082\u0006\u00106\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b:\u0010;J \u0010<\u001a\u00020\t2\u0006\u00109\u001a\u0002082\u0006\u0010\u0018\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b<\u0010=J3\u0010B\u001a\u00020\t2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00120>2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00120@2\u0006\u0010\u0018\u001a\u00020\u0012H\u0002¢\u0006\u0004\bB\u0010CJ\"\u0010D\u001a\u00020\r2\b\u00109\u001a\u0004\u0018\u0001082\u0006\u0010\u0018\u001a\u00020\u0012H\u0082@¢\u0006\u0004\bD\u0010=J'\u0010E\u001a\u00020\t2\u0006\u00106\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\bE\u0010FJ\u001f\u0010G\u001a\u00020\r2\u0006\u00106\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\bG\u0010HJ!\u0010K\u001a\u00020\t2\u0006\u00106\u001a\u00020\u00122\b\u0010J\u001a\u0004\u0018\u00010IH\u0002¢\u0006\u0004\bK\u0010LJU\u0010S\u001a\u00020\f2\u0006\u0010M\u001a\u00020I2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010N\u001a\u0004\u0018\u00010\u00122\u0006\u0010P\u001a\u00020O2\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010R\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\bS\u0010TJ\u0019\u0010V\u001a\u0004\u0018\u00010\u00122\u0006\u0010U\u001a\u00020$H\u0002¢\u0006\u0004\bV\u0010WJ<\u0010X\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"2\n\b\u0002\u00103\u001a\u0004\u0018\u000102H\u0086@¢\u0006\u0004\bX\u0010YJ\u001f\u0010[\u001a\u0004\u0018\u00010\u00122\u0006\u0010 \u001a\u00020Z2\u0006\u00103\u001a\u000202¢\u0006\u0004\b[\u0010\\J\u0018\u0010]\u001a\u00020\r2\u0006\u00106\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b]\u0010^J\u0010\u0010_\u001a\u00020\rH\u0086@¢\u0006\u0004\b_\u0010`R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010cR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010dR\"\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010eR \u0010g\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001a0f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u001a\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00120@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0014\u0010l\u001a\u00020k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u001a\u0010n\u001a\b\u0012\u0004\u0012\u00020\u00120>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u001a\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00120@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010j¨\u0006r"}, d2 = {"Lcom/paytm/sprint/sdk/analytics/AnalyticsEngine;", "", "Lcom/paytm/sprint/sdk/analytics/SprintAnalyticsDelegate;", "delegate", "Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;", "stateProvider", "Lkotlinx/coroutines/QLaNltKD;", "coroutineScope", "Lkotlin/Function0;", "", "isDebugActive", "Lkotlin/Function1;", "Lcom/paytm/sprint/sdk/debug/AnalyticsTraceEntry;", "", "debugSink", "<init>", "(Lcom/paytm/sprint/sdk/analytics/SprintAnalyticsDelegate;Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;Lkotlinx/coroutines/QLaNltKD;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "(Lcom/paytm/sprint/sdk/analytics/SprintAnalyticsDelegate;Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;Lkotlinx/coroutines/QLaNltKD;)V", "", "message", "log", "(Ljava/lang/String;)V", "evictOldestEntries", "()V", "key", "updateAccessOrder", "Lcom/paytm/sprint/sdk/analytics/ComponentState;", "getOrCreateComponentState", "(Ljava/lang/String;)Lcom/paytm/sprint/sdk/analytics/ComponentState;", "Lcom/paytm/sprint/sdk/analytics/AnalyticsState;", "state", "Lcom/paytm/sprint/sdk/analytics/EventConfig;", "config", "screenUrl", "Lkotlinx/serialization/json/JsonElement;", "pageContext", "Lcom/paytm/sprint/sdk/analytics/AnalyticsPayload;", "buildPayload", "(Lcom/paytm/sprint/sdk/analytics/AnalyticsState;Lcom/paytm/sprint/sdk/analytics/EventConfig;Ljava/lang/String;Lkotlinx/serialization/json/JsonElement;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/paytm/sprint/sdk/analytics/CustomPayloadContext;", "buildCustomPayloadContext", "(Lcom/paytm/sprint/sdk/analytics/AnalyticsState;Lcom/paytm/sprint/sdk/analytics/EventConfig;Ljava/lang/String;Lkotlinx/serialization/json/JsonElement;)Lcom/paytm/sprint/sdk/analytics/CustomPayloadContext;", "Lcom/paytm/sprint/sdk/analytics/InteractionData;", "buildInteractionData", "(Lcom/paytm/sprint/sdk/analytics/AnalyticsState;)Lcom/paytm/sprint/sdk/analytics/InteractionData;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "component", "getComponentTypeName", "(Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;)Ljava/lang/String;", "condition", "Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "bindValue", "evaluateCondition", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsState;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;)Z", "componentKey", "(Lcom/paytm/sprint/sdk/analytics/AnalyticsState;)Ljava/lang/String;", "Lcom/paytm/sprint/sdk/analytics/AnalyticsOnceScope;", "scope", "onceKey", "(Lcom/paytm/sprint/sdk/analytics/AnalyticsOnceScope;Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsState;Lcom/paytm/sprint/sdk/analytics/EventConfig;)Ljava/lang/String;", "claimOnceMarkerInternal", "(Lcom/paytm/sprint/sdk/analytics/AnalyticsOnceScope;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", CJRConstants.KEY_KEYS, "", "order", "claimInto", "(Ljava/util/Set;Ljava/util/List;Ljava/lang/String;)Z", "releaseOnceMarker", "checkThresholdInternal", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsState;Lcom/paytm/sprint/sdk/analytics/EventConfig;)Z", "updateComponentStateInternal", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/analytics/AnalyticsState;)V", "", "debounceMs", "checkDebounceInternal", "(Ljava/lang/String;Ljava/lang/Long;)Z", "timestampMs", "eventName", "Lcom/paytm/sprint/sdk/debug/AnalyticsTraceEntry$GateReason;", "reason", "emitKey", "conditionResult", "traceGated", "(JLcom/paytm/sprint/sdk/analytics/AnalyticsState;Ljava/lang/String;Lcom/paytm/sprint/sdk/debug/AnalyticsTraceEntry$GateReason;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/paytm/sprint/sdk/debug/AnalyticsTraceEntry;", "payload", "buildPayloadSummary", "(Lcom/paytm/sprint/sdk/analytics/AnalyticsPayload;)Ljava/lang/String;", "onInteraction", "(Lcom/paytm/sprint/sdk/analytics/AnalyticsState;Ljava/lang/String;Lkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;", "resolveEmitKey", "(Lcom/paytm/sprint/sdk/analytics/AnalyticsConfig;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;)Ljava/lang/String;", "clearState", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearAllStates", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/paytm/sprint/sdk/analytics/SprintAnalyticsDelegate;", "Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;", "Lkotlinx/coroutines/QLaNltKD;", "Lkotlin/jvm/functions/Function0;", "Lkotlin/jvm/functions/Function1;", "", "componentStates", "Ljava/util/Map;", "accessOrder", "Ljava/util/List;", "Llb/MY3jR;", "mutex", "Llb/MY3jR;", "onceKeys", "Ljava/util/Set;", "onceOrder", "Companion", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AnalyticsEngine {
    private static final int MAX_ONCE_MARKERS = 500;
    private static final int MAX_TRACKED_COMPONENTS = 100;
    private final List<String> accessOrder;
    private final Map<String, ComponentState> componentStates;
    private final QLaNltKD coroutineScope;
    private final Function1<AnalyticsTraceEntry, Unit> debugSink;
    private final SprintAnalyticsDelegate delegate;
    private final Function0<Boolean> isDebugActive;
    private final p349lb.MY3jR mutex;
    private final Set<String> onceKeys;
    private final List<String> onceOrder;
    private final StateProvider stateProvider;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Set<String> sessionOnceKeys = new LinkedHashSet();
    private static final List<String> sessionOnceOrder = new ArrayList();
    private static final p349lb.MY3jR sessionOnceMutex = p349lb.W7Cnq5.aXYSYCVY(false, 1, null);

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\tR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/paytm/sprint/sdk/analytics/AnalyticsEngine$Companion;", "", "<init>", "()V", "", "clearSessionOnceMarkers", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "MAX_TRACKED_COMPONENTS", "I", "MAX_ONCE_MARKERS", "", "", "sessionOnceKeys", "Ljava/util/Set;", "", "sessionOnceOrder", "Ljava/util/List;", "Llb/MY3jR;", "sessionOnceMutex", "Llb/MY3jR;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public final Object clearSessionOnceMarkers(Continuation<? super Unit> continuation) {
            AnalyticsEngine$Companion$clearSessionOnceMarkers$1 analyticsEngine$Companion$clearSessionOnceMarkers$1;
            p349lb.MY3jR mY3jR;
            if (continuation instanceof AnalyticsEngine$Companion$clearSessionOnceMarkers$1) {
                analyticsEngine$Companion$clearSessionOnceMarkers$1 = (AnalyticsEngine$Companion$clearSessionOnceMarkers$1) continuation;
                int i10 = analyticsEngine$Companion$clearSessionOnceMarkers$1.label;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    analyticsEngine$Companion$clearSessionOnceMarkers$1.label = i10 - Integer.MIN_VALUE;
                } else {
                    analyticsEngine$Companion$clearSessionOnceMarkers$1 = new AnalyticsEngine$Companion$clearSessionOnceMarkers$1(this, continuation);
                }
            } else {
                analyticsEngine$Companion$clearSessionOnceMarkers$1 = new AnalyticsEngine$Companion$clearSessionOnceMarkers$1(this, continuation);
            }
            Object obj = analyticsEngine$Companion$clearSessionOnceMarkers$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = analyticsEngine$Companion$clearSessionOnceMarkers$1.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                p349lb.MY3jR mY3jR2 = AnalyticsEngine.sessionOnceMutex;
                analyticsEngine$Companion$clearSessionOnceMarkers$1.L$0 = mY3jR2;
                analyticsEngine$Companion$clearSessionOnceMarkers$1.label = 1;
                if (mY3jR2.osx7Pl0E(null, analyticsEngine$Companion$clearSessionOnceMarkers$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mY3jR = mY3jR2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mY3jR = (p349lb.MY3jR) analyticsEngine$Companion$clearSessionOnceMarkers$1.L$0;
                ResultKt.throwOnFailure(obj);
            }
            try {
                AnalyticsEngine.sessionOnceKeys.clear();
                AnalyticsEngine.sessionOnceOrder.clear();
                Unit unit = Unit.INSTANCE;
                return Unit.INSTANCE;
            } finally {
                mY3jR.dUI84(null);
            }
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ActionEvent.values().length];
            try {
                iArr[ActionEvent.ON_CHANGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ActionEvent.ON_TOGGLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ActionEvent.ON_SCROLL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ActionEvent.ON_SWIPE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ActionEvent.ON_ITEM_CLICK.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[AnalyticsOnceScope.values().length];
            try {
                iArr2[AnalyticsOnceScope.RENDER_CYCLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[AnalyticsOnceScope.SCREEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[AnalyticsOnceScope.SESSION.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.analytics.AnalyticsEngine$buildPayload$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.analytics.AnalyticsEngine", f = "AnalyticsEngine.kt", i = {0}, l = {301}, m = "buildPayload", n = {"state"}, s = {"L$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnalyticsEngine.this.buildPayload(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.analytics.AnalyticsEngine$claimOnceMarkerInternal$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.analytics.AnalyticsEngine", f = "AnalyticsEngine.kt", i = {0, 0, 0}, l = {740}, m = "claimOnceMarkerInternal", n = {"this", "key", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2"})
    public static final class C24731 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C24731(Continuation<? super C24731> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnalyticsEngine.this.claimOnceMarkerInternal(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.analytics.AnalyticsEngine$clearAllStates$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.analytics.AnalyticsEngine", f = "AnalyticsEngine.kt", i = {0, 0}, l = {740}, m = "clearAllStates", n = {"this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"})
    public static final class C24741 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C24741(Continuation<? super C24741> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnalyticsEngine.this.clearAllStates(this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.analytics.AnalyticsEngine$clearState$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.analytics.AnalyticsEngine", f = "AnalyticsEngine.kt", i = {0, 0, 0}, l = {740}, m = "clearState", n = {"this", "componentKey", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2"})
    public static final class C24751 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C24751(Continuation<? super C24751> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnalyticsEngine.this.clearState(null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.analytics.AnalyticsEngine$onInteraction$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.analytics.AnalyticsEngine", f = "AnalyticsEngine.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5}, l = {741, 226, 247, 250, 253, 752}, m = "onInteraction", n = {"this", "state", "screenUrl", "pageContext", "trace", "config", "resolvedEventName", "componentKey", "onceScope", "onceKey", "gateReason", "$this$withLock_u24default$iv", "this", "state", "screenUrl", "pageContext", "trace", "config", "resolvedEventName", "componentKey", "onceScope", "onceKey", "gateReason", "$this$withLock_u24default$iv", "this", "state", "trace", "config", "resolvedEventName", "componentKey", "onceScope", "onceKey", "this", "e", "this", "state", "trace", "config", "resolvedEventName", "componentKey", "payload", "this", "componentKey", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2"})
    public static final class C24761 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        public C24761(Continuation<? super C24761> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnalyticsEngine.this.onInteraction(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.analytics.AnalyticsEngine$releaseOnceMarker$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.analytics.AnalyticsEngine", f = "AnalyticsEngine.kt", i = {0, 0, 1, 1, 1}, l = {740, 751}, m = "releaseOnceMarker", n = {"key", "$this$withLock_u24default$iv", "this", "key", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
    public static final class C24771 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C24771(Continuation<? super C24771> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnalyticsEngine.this.releaseOnceMarker(null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AnalyticsEngine(SprintAnalyticsDelegate delegate, StateProvider stateProvider, QLaNltKD coroutineScope, Function0<Boolean> isDebugActive, Function1<? super AnalyticsTraceEntry, Unit> function1) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(stateProvider, "stateProvider");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(isDebugActive, "isDebugActive");
        this.delegate = delegate;
        this.stateProvider = stateProvider;
        this.coroutineScope = coroutineScope;
        this.isDebugActive = isDebugActive;
        this.debugSink = function1;
        this.componentStates = new LinkedHashMap();
        this.accessOrder = new ArrayList();
        this.mutex = p349lb.W7Cnq5.aXYSYCVY(false, 1, null);
        this.onceKeys = new LinkedHashSet();
        this.onceOrder = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$1() {
        return true;
    }

    private final CustomPayloadContext buildCustomPayloadContext(AnalyticsState state, EventConfig config, String screenUrl, JsonElement pageContext) {
        String strName = state.getEventType().name();
        Locale locale = Locale.ROOT;
        String lowerCase = strName.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String strRemovePrefix = StringsKt.removePrefix(lowerCase, (CharSequence) "on_");
        String eventName = config.getEventName();
        if (eventName == null) {
            String lowerCase2 = getComponentTypeName(state.getComponent()).toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            eventName = lowerCase2 + "_" + strRemovePrefix;
        }
        String str = eventName;
        String customPayloadTag = config.getCustomPayloadTag();
        if (customPayloadTag == null) {
            customPayloadTag = "";
        }
        return new CustomPayloadContext(customPayloadTag, strRemovePrefix, str, TimeUtils_androidKt.currentTimeMillis(), state.getComponent().getId(), getComponentTypeName(state.getComponent()), state.getComponentPath(), buildInteractionData(state), state.getDataJson(), config.getProperties(), screenUrl, pageContext, state.getItemScope(), state);
    }

    private final InteractionData buildInteractionData(AnalyticsState state) {
        Map mapMapOf;
        String string;
        String lowerCase = state.getEventType().name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String strRemovePrefix = StringsKt.removePrefix(lowerCase, (CharSequence) "on_");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Integer itemIndex = state.getItemIndex();
        if (itemIndex != null) {
            linkedHashMap.put("itemIndex", Integer.valueOf(itemIndex.intValue()));
        }
        int i10 = WhenMappings.$EnumSwitchMapping$0[state.getEventType().ordinal()];
        if (i10 == 1) {
            Object interactionValue = state.getInteractionValue();
            Pair pair = TuplesKt.to("value", interactionValue != null ? interactionValue.toString() : null);
            Object interactionValue2 = state.getInteractionValue();
            mapMapOf = MapsKt.mapOf(pair, TuplesKt.to("characterCount", Integer.valueOf((interactionValue2 == null || (string = interactionValue2.toString()) == null) ? 0 : string.length())));
        } else if (i10 == 2) {
            Object interactionValue3 = state.getInteractionValue();
            Object obj = interactionValue3 instanceof Boolean ? (Boolean) interactionValue3 : null;
            if (obj == null && state.getInteractionValue() != null) {
                log("Expected Boolean for toggle value but got " + Reflection.getOrCreateKotlinClass(state.getInteractionValue().getClass()).getSimpleName());
            }
            mapMapOf = MapsKt.mapOf(TuplesKt.to("value", obj));
        } else if (i10 == 3) {
            Object interactionValue4 = state.getInteractionValue();
            Map map = interactionValue4 instanceof Map ? (Map) interactionValue4 : null;
            if (map == null && state.getInteractionValue() != null) {
                log("Expected Map for scroll data but got " + Reflection.getOrCreateKotlinClass(state.getInteractionValue().getClass()).getSimpleName());
            }
            mapMapOf = MapsKt.mapOf(TuplesKt.to("position", map != null ? map.get("position") : null), TuplesKt.to("delta", map != null ? map.get("delta") : null));
        } else if (i10 != 4) {
            mapMapOf = i10 != 5 ? MapsKt.emptyMap() : MapsKt.mapOf(TuplesKt.to(TooltipItemAddressModel.TYPE_ITEM, state.getDataJson()));
        } else {
            Object interactionValue5 = state.getInteractionValue();
            Map map2 = interactionValue5 instanceof Map ? (Map) interactionValue5 : null;
            if (map2 == null && state.getInteractionValue() != null) {
                log("Expected Map for swipe data but got " + Reflection.getOrCreateKotlinClass(state.getInteractionValue().getClass()).getSimpleName());
            }
            mapMapOf = MapsKt.mapOf(TuplesKt.to("direction", map2 != null ? map2.get("direction") : null), TuplesKt.to("distance", map2 != null ? map2.get("distance") : null));
        }
        return new InteractionData(strRemovePrefix, MapsKt.plus(linkedHashMap, mapMapOf));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object buildPayload(AnalyticsState analyticsState, EventConfig eventConfig, String str, JsonElement jsonElement, Continuation<? super AnalyticsPayload> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objBuildPayload = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objBuildPayload);
            String customPayloadTag = eventConfig.getCustomPayloadTag();
            SprintConfig config = SprintSDK.INSTANCE.getConfig();
            SprintCustomPayloadBuilder customPayloadBuilder = config != null ? config.getCustomPayloadBuilder() : null;
            if (customPayloadTag != null && !StringsKt.isBlank(customPayloadTag) && customPayloadBuilder != null) {
                CustomPayloadContext customPayloadContextBuildCustomPayloadContext = buildCustomPayloadContext(analyticsState, eventConfig, str, jsonElement);
                anonymousClass1.L$0 = analyticsState;
                anonymousClass1.label = 1;
                objBuildPayload = customPayloadBuilder.buildPayload(customPayloadContextBuildCustomPayloadContext, anonymousClass1);
                if (objBuildPayload == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return AnalyticsPayloadBuilder.INSTANCE.buildPayload(analyticsState);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        analyticsState = (AnalyticsState) anonymousClass1.L$0;
        ResultKt.throwOnFailure(objBuildPayload);
        AnalyticsPayload analyticsPayload = (AnalyticsPayload) objBuildPayload;
        if (analyticsPayload != null) {
            return analyticsPayload;
        }
        return AnalyticsPayloadBuilder.INSTANCE.buildPayload(analyticsState);
    }

    private final String buildPayloadSummary(AnalyticsPayload payload) {
        Map<String, String> properties = payload.getProperties();
        if (properties.isEmpty()) {
            return null;
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(properties.entrySet(), " ", null, null, 0, null, new Function1() { // from class: com.paytm.sprint.sdk.analytics.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AnalyticsEngine.buildPayloadSummary$lambda$23((Map.Entry) obj);
            }
        }, 30, null);
        if (strJoinToString$default.length() <= 200) {
            return strJoinToString$default;
        }
        return StringsKt.take(strJoinToString$default, 197) + "…";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence buildPayloadSummary$lambda$23(Map.Entry entry) {
        Intrinsics.checkNotNullParameter(entry, "<destruct>");
        return ((String) entry.getKey()) + p497q7.SFMiYa.EQUAL_TO + ((String) entry.getValue());
    }

    private final boolean checkDebounceInternal(String componentKey, Long debounceMs) {
        if (debounceMs == null || debounceMs.longValue() <= 0) {
            return true;
        }
        return TimeUtils_androidKt.currentTimeMillis() - getOrCreateComponentState(componentKey).getLastFireTime() >= debounceMs.longValue();
    }

    private final boolean checkThresholdInternal(String componentKey, AnalyticsState state, EventConfig config) {
        Integer threshold = config.getThreshold();
        if (threshold == null) {
            return true;
        }
        int iIntValue = threshold.intValue();
        ComponentState orCreateComponentState = getOrCreateComponentState(componentKey);
        int i10 = WhenMappings.$EnumSwitchMapping$0[state.getEventType().ordinal()];
        if (i10 == 1) {
            return orCreateComponentState.getTypingCount() >= iIntValue;
        }
        if (i10 != 3) {
            return orCreateComponentState.getChangeCount() >= iIntValue;
        }
        return orCreateComponentState.getScrollPosition() >= iIntValue;
    }

    private final boolean claimInto(Set<String> keys, List<String> order, String key) {
        if (!keys.add(key)) {
            return false;
        }
        order.add(key);
        while (order.size() > 500) {
            keys.remove(order.remove(0));
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object claimOnceMarkerInternal(AnalyticsOnceScope analyticsOnceScope, String str, Continuation<? super Boolean> continuation) {
        C24731 c24731;
        p349lb.MY3jR mY3jR;
        AnalyticsEngine analyticsEngine;
        if (continuation instanceof C24731) {
            c24731 = (C24731) continuation;
            int i10 = c24731.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24731.label = i10 - Integer.MIN_VALUE;
            } else {
                c24731 = new C24731(continuation);
            }
        } else {
            c24731 = new C24731(continuation);
        }
        Object obj = c24731.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c24731.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            if (analyticsOnceScope != AnalyticsOnceScope.SESSION) {
                return Boxing.boxBoolean(claimInto(this.onceKeys, this.onceOrder, str));
            }
            mY3jR = sessionOnceMutex;
            c24731.L$0 = this;
            c24731.L$1 = str;
            c24731.L$2 = mY3jR;
            c24731.label = 1;
            if (mY3jR.osx7Pl0E(null, c24731) == coroutine_suspended) {
                return coroutine_suspended;
            }
            analyticsEngine = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mY3jR = (p349lb.MY3jR) c24731.L$2;
            str = (String) c24731.L$1;
            analyticsEngine = (AnalyticsEngine) c24731.L$0;
            ResultKt.throwOnFailure(obj);
        }
        try {
            return Boxing.boxBoolean(analyticsEngine.claimInto(sessionOnceKeys, sessionOnceOrder, str));
        } finally {
            mY3jR.dUI84(null);
        }
    }

    private final String componentKey(AnalyticsState state) {
        String componentPath;
        String id2 = state.getComponent().getId();
        if (id2 == null || StringsKt.isBlank(id2)) {
            componentPath = state.getComponentPath();
        } else {
            componentPath = id2 + "@" + state.getComponentPath();
        }
        Integer itemIndex = state.getItemIndex();
        if (itemIndex == null) {
            AnalyticsItemScope itemScope = state.getItemScope();
            itemIndex = itemScope != null ? itemScope.getItemIndex() : null;
        }
        AnalyticsItemScope itemScope2 = state.getItemScope();
        Integer parentItemIndex = itemScope2 != null ? itemScope2.getParentItemIndex() : null;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(componentPath);
        if (parentItemIndex != null) {
            sb2.append("#p" + parentItemIndex);
        }
        if (itemIndex != null) {
            sb2.append("#i" + itemIndex);
        }
        return sb2.toString();
    }

    private final boolean evaluateCondition(String condition, AnalyticsState state, BindsValue bindValue) {
        SprintConfig config;
        String strResolveTemplatesWithStateFallback;
        if (condition == null || StringsKt.isBlank(condition)) {
            return true;
        }
        Object interactionValue = state.getInteractionValue();
        String string = interactionValue != null ? interactionValue.toString() : null;
        boolean zEvaluateWithStateFallback = bindValue != null ? ExpressionEvaluator.INSTANCE.evaluateWithStateFallback(condition, bindValue, this.stateProvider, string) : ExpressionEvaluator.INSTANCE.evaluate(condition, this.stateProvider, string);
        if (!zEvaluateWithStateFallback && (config = SprintSDK.INSTANCE.getConfig()) != null && config.getEnableLogging()) {
            try {
                strResolveTemplatesWithStateFallback = bindValue != null ? ExpressionEvaluator.INSTANCE.resolveTemplatesWithStateFallback(condition, bindValue, this.stateProvider, string) : ExpressionEvaluator.INSTANCE.resolveTemplates(condition, this.stateProvider, string);
            } catch (Exception e10) {
                strResolveTemplatesWithStateFallback = "<unresolvable: " + e10.getMessage() + ">";
            }
            log("SUPPRESSED by condition: " + state.getComponentPath() + " " + state.getEventType().name() + " - '" + condition + "' resolved to '" + strResolveTemplatesWithStateFallback + "'");
        }
        return zEvaluateWithStateFallback;
    }

    private final void evictOldestEntries() {
        while (this.componentStates.size() > 100 && !this.accessOrder.isEmpty()) {
            this.componentStates.remove(this.accessOrder.remove(0));
        }
    }

    private final String getComponentTypeName(LayoutComponent component) {
        if (component instanceof LayoutComponent.Column) {
            return "Column";
        }
        if (component instanceof LayoutComponent.Row) {
            return "Row";
        }
        if (component instanceof LayoutComponent.Box) {
            return "Box";
        }
        if (component instanceof LayoutComponent.Text) {
            return "Text";
        }
        if (component instanceof LayoutComponent.RichText) {
            return "RichText";
        }
        if (component instanceof LayoutComponent.Button) {
            return "Button";
        }
        if (component instanceof LayoutComponent.Card) {
            return "Card";
        }
        if (component instanceof LayoutComponent.Image) {
            return SFConstants.IMAGE;
        }
        if (component instanceof LayoutComponent.Rive) {
            return "Rive";
        }
        if (component instanceof LayoutComponent.Spacer) {
            return "Spacer";
        }
        if (component instanceof LayoutComponent.LazyList) {
            return "LazyList";
        }
        if (component instanceof LayoutComponent.LazyGrid) {
            return "LazyGrid";
        }
        if (component instanceof LayoutComponent.Divider) {
            return "Divider";
        }
        if (component instanceof LayoutComponent.Icon) {
            return "Icon";
        }
        if (component instanceof LayoutComponent.TextField) {
            return "TextField";
        }
        if (component instanceof LayoutComponent.SearchBar) {
            return "SearchBar";
        }
        if (component instanceof LayoutComponent.Checkbox) {
            return "Checkbox";
        }
        if (component instanceof LayoutComponent.Switch) {
            return "Switch";
        }
        if (component instanceof LayoutComponent.LinearProgress) {
            return "LinearProgress";
        }
        if (component instanceof LayoutComponent.CircularProgress) {
            return "CircularProgress";
        }
        if (component instanceof LayoutComponent.Custom) {
            String type = ((LayoutComponent.Custom) component).getType();
            return type.length() == 0 ? "Custom" : type;
        }
        if (component instanceof LayoutComponent.RefNode) {
            return "TemplateBundleRef";
        }
        if (component instanceof LayoutComponent.Dialog) {
            return "Dialog";
        }
        if (component instanceof LayoutComponent.BottomSheet) {
            return "BottomSheet";
        }
        if (component instanceof LayoutComponent.Tabs) {
            return "Tabs";
        }
        if (component instanceof LayoutComponent.CollapsingLayout) {
            return "CollapsingLayout";
        }
        if (component instanceof LayoutComponent.TopBar) {
            return "TopBar";
        }
        if (component instanceof LayoutComponent.Lottie) {
            return "Lottie";
        }
        throw new NoWhenBranchMatchedException();
    }

    private final ComponentState getOrCreateComponentState(String key) {
        ComponentState componentState = this.componentStates.get(key);
        if (componentState != null) {
            updateAccessOrder(key);
            return componentState;
        }
        ComponentState componentState2 = new ComponentState(0, 0, 0, 0L, null, 31, null);
        this.componentStates.put(key, componentState2);
        this.accessOrder.add(key);
        evictOldestEntries();
        return componentState2;
    }

    private final void log(String message) {
        SprintLogger.INSTANCE.d("AnalyticsEngine", message);
    }

    public static /* synthetic */ Object onInteraction$default(AnalyticsEngine analyticsEngine, AnalyticsState analyticsState, String str, JsonElement jsonElement, BindsValue bindsValue, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            jsonElement = null;
        }
        if ((i10 & 8) != 0) {
            bindsValue = null;
        }
        return analyticsEngine.onInteraction(analyticsState, str, jsonElement, bindsValue, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005c  */
    private final String onceKey(AnalyticsOnceScope scope, String componentKey, AnalyticsState state, EventConfig config) {
        String string;
        String str;
        int i10 = WhenMappings.$EnumSwitchMapping$1[scope.ordinal()];
        if (i10 == 1) {
            Object value = this.stateProvider.getValue("sprintuistate.renderSource");
            if (value == null || (string = value.toString()) == null) {
                string = SDKConstants.UNKNOWN;
            }
        } else if (i10 == 2) {
            string = "screen";
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            string = "session";
        }
        String eventName = config.getEventName();
        if (eventName == null && (eventName = config.getCustomPayloadTag()) == null) {
            eventName = state.getEventType().name();
        }
        String emitKeyGeneration = state.getEmitKeyGeneration();
        if (emitKeyGeneration != null) {
            str = "|" + emitKeyGeneration;
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        return scope.name() + "|" + string + "|" + componentKey + "|" + state.getEventType().name() + "|" + eventName + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0065, code lost:
    
        if (r7.osx7Pl0E(null, r0) == r1) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object releaseOnceMarker(com.paytm.sprint.sdk.analytics.AnalyticsOnceScope r7, java.lang.String r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.paytm.sprint.sdk.analytics.AnalyticsEngine.C24771
            if (r0 == 0) goto L13
            r0 = r9
            com.paytm.sprint.sdk.analytics.AnalyticsEngine$releaseOnceMarker$1 r0 = (com.paytm.sprint.sdk.analytics.AnalyticsEngine.C24771) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.paytm.sprint.sdk.analytics.AnalyticsEngine$releaseOnceMarker$1 r0 = new com.paytm.sprint.sdk.analytics.AnalyticsEngine$releaseOnceMarker$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L4d
            if (r2 == r4) goto L41
            if (r2 != r3) goto L39
            java.lang.Object r7 = r0.L$2
            lb.MY3jR r7 = (p349lb.MY3jR) r7
            java.lang.Object r8 = r0.L$1
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r0 = r0.L$0
            com.paytm.sprint.sdk.analytics.AnalyticsEngine r0 = (com.paytm.sprint.sdk.analytics.AnalyticsEngine) r0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L8f
        L39:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L41:
            java.lang.Object r7 = r0.L$1
            lb.MY3jR r7 = (p349lb.MY3jR) r7
            java.lang.Object r8 = r0.L$0
            java.lang.String r8 = (java.lang.String) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L68
        L4d:
            kotlin.ResultKt.throwOnFailure(r9)
            if (r7 != 0) goto L55
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L55:
            com.paytm.sprint.sdk.analytics.AnalyticsOnceScope r9 = com.paytm.sprint.sdk.analytics.AnalyticsOnceScope.SESSION
            if (r7 != r9) goto L7d
            lb.MY3jR r7 = com.paytm.sprint.sdk.analytics.AnalyticsEngine.sessionOnceMutex
            r0.L$0 = r8
            r0.L$1 = r7
            r0.label = r4
            java.lang.Object r9 = r7.osx7Pl0E(r5, r0)
            if (r9 != r1) goto L68
            goto L8d
        L68:
            java.util.Set<java.lang.String> r9 = com.paytm.sprint.sdk.analytics.AnalyticsEngine.sessionOnceKeys     // Catch: java.lang.Throwable -> L78
            r9.remove(r8)     // Catch: java.lang.Throwable -> L78
            java.util.List<java.lang.String> r9 = com.paytm.sprint.sdk.analytics.AnalyticsEngine.sessionOnceOrder     // Catch: java.lang.Throwable -> L78
            r9.remove(r8)     // Catch: java.lang.Throwable -> L78
            r7.dUI84(r5)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L78:
            r8 = move-exception
            r7.dUI84(r5)
            throw r8
        L7d:
            lb.MY3jR r7 = r6.mutex
            r0.L$0 = r6
            r0.L$1 = r8
            r0.L$2 = r7
            r0.label = r3
            java.lang.Object r9 = r7.osx7Pl0E(r5, r0)
            if (r9 != r1) goto L8e
        L8d:
            return r1
        L8e:
            r0 = r6
        L8f:
            java.util.Set<java.lang.String> r9 = r0.onceKeys     // Catch: java.lang.Throwable -> L9f
            r9.remove(r8)     // Catch: java.lang.Throwable -> L9f
            java.util.List<java.lang.String> r9 = r0.onceOrder     // Catch: java.lang.Throwable -> L9f
            r9.remove(r8)     // Catch: java.lang.Throwable -> L9f
            r7.dUI84(r5)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L9f:
            r8 = move-exception
            r7.dUI84(r5)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.analytics.AnalyticsEngine.releaseOnceMarker(com.paytm.sprint.sdk.analytics.AnalyticsOnceScope, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String resolveEmitKey$lambda$9(BindsValue bindsValue, AnalyticsEngine analyticsEngine, String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        String strResolveTemplatesWithStateFallback$default = ExpressionEvaluator.resolveTemplatesWithStateFallback$default(ExpressionEvaluator.INSTANCE, raw, bindsValue, analyticsEngine.stateProvider, null, 8, null);
        return StringsKt.contains$default((CharSequence) strResolveTemplatesWithStateFallback$default, '{', false, 2, (Object) null) ? bindsValue.resolveString(strResolveTemplatesWithStateFallback$default) : strResolveTemplatesWithStateFallback$default;
    }

    private final AnalyticsTraceEntry traceGated(long timestampMs, AnalyticsState state, String eventName, AnalyticsTraceEntry.GateReason reason, String emitKey, String condition, Boolean conditionResult) {
        return new AnalyticsTraceEntry(timestampMs, state.getComponentPath(), state.getEventType().name(), eventName, AnalyticsTraceEntry.Outcome.GATED, reason, 0, emitKey, condition, conditionResult, false, null, 3136, null);
    }

    public static /* synthetic */ AnalyticsTraceEntry traceGated$default(AnalyticsEngine analyticsEngine, long j10, AnalyticsState analyticsState, String str, AnalyticsTraceEntry.GateReason gateReason, String str2, String str3, Boolean bool, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            str2 = null;
        }
        if ((i10 & 32) != 0) {
            str3 = null;
        }
        if ((i10 & 64) != 0) {
            bool = null;
        }
        return analyticsEngine.traceGated(j10, analyticsState, str, gateReason, str2, str3, bool);
    }

    private final void updateAccessOrder(String key) {
        this.accessOrder.remove(key);
        this.accessOrder.add(key);
    }

    private final void updateComponentStateInternal(String componentKey, AnalyticsState state) {
        String string;
        ComponentState orCreateComponentState = getOrCreateComponentState(componentKey);
        int i10 = WhenMappings.$EnumSwitchMapping$0[state.getEventType().ordinal()];
        if (i10 == 1) {
            Object interactionValue = state.getInteractionValue();
            if (interactionValue == null || (string = interactionValue.toString()) == null) {
                string = "";
            }
            orCreateComponentState.setTypingCount(string.length());
            return;
        }
        if (i10 == 2) {
            Object interactionValue2 = state.getInteractionValue();
            Boolean bool = interactionValue2 instanceof Boolean ? (Boolean) interactionValue2 : null;
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            Boolean previousToggleValue = orCreateComponentState.getPreviousToggleValue();
            if (previousToggleValue == null) {
                previousToggleValue = Boolean.valueOf(!zBooleanValue);
            }
            orCreateComponentState.setPreviousToggleValue(previousToggleValue);
            return;
        }
        if (i10 != 3) {
            orCreateComponentState.setChangeCount(orCreateComponentState.getChangeCount() + 1);
            return;
        }
        Object interactionValue3 = state.getInteractionValue();
        Map map = interactionValue3 instanceof Map ? (Map) interactionValue3 : null;
        Object obj = map != null ? map.get("position") : null;
        Number number = obj instanceof Number ? (Number) obj : null;
        orCreateComponentState.setScrollPosition(number != null ? number.intValue() : 0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object clearAllStates(Continuation<? super Unit> continuation) {
        C24741 c24741;
        AnalyticsEngine analyticsEngine;
        p349lb.MY3jR mY3jR;
        if (continuation instanceof C24741) {
            c24741 = (C24741) continuation;
            int i10 = c24741.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24741.label = i10 - Integer.MIN_VALUE;
            } else {
                c24741 = new C24741(continuation);
            }
        } else {
            c24741 = new C24741(continuation);
        }
        Object obj = c24741.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c24741.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            p349lb.MY3jR mY3jR2 = this.mutex;
            c24741.L$0 = this;
            c24741.L$1 = mY3jR2;
            c24741.label = 1;
            if (mY3jR2.osx7Pl0E(null, c24741) == coroutine_suspended) {
                return coroutine_suspended;
            }
            analyticsEngine = this;
            mY3jR = mY3jR2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mY3jR = (p349lb.MY3jR) c24741.L$1;
            analyticsEngine = (AnalyticsEngine) c24741.L$0;
            ResultKt.throwOnFailure(obj);
        }
        try {
            analyticsEngine.componentStates.clear();
            analyticsEngine.accessOrder.clear();
            analyticsEngine.onceKeys.clear();
            analyticsEngine.onceOrder.clear();
            Unit unit = Unit.INSTANCE;
            return Unit.INSTANCE;
        } finally {
            mY3jR.dUI84(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object clearState(String str, Continuation<? super Unit> continuation) {
        C24751 c24751;
        p349lb.MY3jR mY3jR;
        AnalyticsEngine analyticsEngine;
        if (continuation instanceof C24751) {
            c24751 = (C24751) continuation;
            int i10 = c24751.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24751.label = i10 - Integer.MIN_VALUE;
            } else {
                c24751 = new C24751(continuation);
            }
        } else {
            c24751 = new C24751(continuation);
        }
        Object obj = c24751.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c24751.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            mY3jR = this.mutex;
            c24751.L$0 = this;
            c24751.L$1 = str;
            c24751.L$2 = mY3jR;
            c24751.label = 1;
            if (mY3jR.osx7Pl0E(null, c24751) == coroutine_suspended) {
                return coroutine_suspended;
            }
            analyticsEngine = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p349lb.MY3jR mY3jR2 = (p349lb.MY3jR) c24751.L$2;
            String str2 = (String) c24751.L$1;
            analyticsEngine = (AnalyticsEngine) c24751.L$0;
            ResultKt.throwOnFailure(obj);
            mY3jR = mY3jR2;
            str = str2;
        }
        try {
            String str3 = str + "@";
            Set<String> setKeySet = analyticsEngine.componentStates.keySet();
            ArrayList<String> arrayList = new ArrayList();
            for (Object obj2 : setKeySet) {
                String str4 = (String) obj2;
                if (Intrinsics.areEqual(str4, str) || StringsKt.startsWith$default(str4, str3, false, 2, (Object) null)) {
                    arrayList.add(obj2);
                }
            }
            for (String str5 : arrayList) {
                analyticsEngine.componentStates.remove(str5);
                analyticsEngine.accessOrder.remove(str5);
            }
            Set<String> set = analyticsEngine.onceKeys;
            ArrayList<String> arrayList2 = new ArrayList();
            for (Object obj3 : set) {
                String str6 = (String) obj3;
                if (!arrayList.isEmpty()) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        if (StringsKt.contains$default((CharSequence) str6, (CharSequence) ("|" + ((String) it2.next()) + "|"), false, 2, (Object) null)) {
                            arrayList2.add(obj3);
                            break;
                        }
                    }
                }
            }
            for (String str7 : arrayList2) {
                analyticsEngine.onceKeys.remove(str7);
                analyticsEngine.onceOrder.remove(str7);
            }
            Unit unit = Unit.INSTANCE;
            return Unit.INSTANCE;
        } finally {
            mY3jR.dUI84(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:104:0x02d1 A[PHI: r0 r3 r5 r6 r7 r9 r10 r11 r12 r13 r14 r15
  0x02d1: PHI (r0v20 kotlin.jvm.functions.Function1<com.paytm.sprint.sdk.debug.AnalyticsTraceEntry, kotlin.Unit>) = 
  (r0v13 kotlin.jvm.functions.Function1<com.paytm.sprint.sdk.debug.AnalyticsTraceEntry, kotlin.Unit>)
  (r0v33 kotlin.jvm.functions.Function1<com.paytm.sprint.sdk.debug.AnalyticsTraceEntry, kotlin.Unit>)
 binds: [B:88:0x0225, B:103:0x02c4] A[DONT_GENERATE, DONT_INLINE]
  0x02d1: PHI (r3v15 lb.MY3jR) = (r3v11 lb.MY3jR), (r3v25 lb.MY3jR) binds: [B:88:0x0225, B:103:0x02c4] A[DONT_GENERATE, DONT_INLINE]
  0x02d1: PHI (r5v8 kotlin.jvm.internal.Ref$ObjectRef) = (r5v3 kotlin.jvm.internal.Ref$ObjectRef), (r5v13 kotlin.jvm.internal.Ref$ObjectRef) binds: [B:88:0x0225, B:103:0x02c4] A[DONT_GENERATE, DONT_INLINE]
  0x02d1: PHI (r6v10 java.lang.String) = (r6v4 java.lang.String), (r6v15 java.lang.String) binds: [B:88:0x0225, B:103:0x02c4] A[DONT_GENERATE, DONT_INLINE]
  0x02d1: PHI (r7v16 com.paytm.sprint.sdk.analytics.AnalyticsOnceScope) = (r7v10 com.paytm.sprint.sdk.analytics.AnalyticsOnceScope), (r7v21 com.paytm.sprint.sdk.analytics.AnalyticsOnceScope) binds: [B:88:0x0225, B:103:0x02c4] A[DONT_GENERATE, DONT_INLINE]
  0x02d1: PHI (r9v12 com.paytm.sprint.sdk.analytics.EventConfig) = (r9v5 com.paytm.sprint.sdk.analytics.EventConfig), (r9v17 com.paytm.sprint.sdk.analytics.EventConfig) binds: [B:88:0x0225, B:103:0x02c4] A[DONT_GENERATE, DONT_INLINE]
  0x02d1: PHI (r10v8 java.lang.String) = (r10v3 java.lang.String), (r10v10 java.lang.String) binds: [B:88:0x0225, B:103:0x02c4] A[DONT_GENERATE, DONT_INLINE]
  0x02d1: PHI (r11v7 java.lang.String) = (r11v3 java.lang.String), (r11v10 java.lang.String) binds: [B:88:0x0225, B:103:0x02c4] A[DONT_GENERATE, DONT_INLINE]
  0x02d1: PHI (r12v6 java.lang.String) = (r12v1 java.lang.String), (r12v9 java.lang.String) binds: [B:88:0x0225, B:103:0x02c4] A[DONT_GENERATE, DONT_INLINE]
  0x02d1: PHI (r13v8 kotlinx.serialization.json.JsonElement) = (r13v1 kotlinx.serialization.json.JsonElement), (r13v12 kotlinx.serialization.json.JsonElement) binds: [B:88:0x0225, B:103:0x02c4] A[DONT_GENERATE, DONT_INLINE]
  0x02d1: PHI (r14v10 com.paytm.sprint.sdk.analytics.AnalyticsState) = (r14v5 com.paytm.sprint.sdk.analytics.AnalyticsState), (r14v15 com.paytm.sprint.sdk.analytics.AnalyticsState) binds: [B:88:0x0225, B:103:0x02c4] A[DONT_GENERATE, DONT_INLINE]
  0x02d1: PHI (r15v6 ??) = (r15v11 ??), (r15v8 ??) binds: [B:88:0x0225, B:103:0x02c4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:107:0x02e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x02e7 A[Catch: Exception -> 0x031c, TRY_LEAVE, TryCatch #11 {Exception -> 0x031c, blocks: (B:105:0x02e0, B:108:0x02e7, B:116:0x0312), top: B:190:0x02e0 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x0302  */
    /* JADX WARN: Code duplicated, block: B:115:0x0310  */
    /* JADX WARN: Code duplicated, block: B:121:0x0321  */
    /* JADX WARN: Code duplicated, block: B:124:0x0326  */
    /* JADX WARN: Code duplicated, block: B:128:0x0351  */
    /* JADX WARN: Code duplicated, block: B:132:0x0378  */
    /* JADX WARN: Code duplicated, block: B:133:0x037a  */
    /* JADX WARN: Code duplicated, block: B:135:0x037f A[Catch: Exception -> 0x014c, TryCatch #4 {Exception -> 0x014c, blocks: (B:146:0x03ed, B:148:0x03f3, B:149:0x03f7, B:135:0x037f, B:137:0x03a1, B:139:0x03ac, B:140:0x03c2, B:160:0x0428, B:130:0x035c, B:155:0x0401, B:161:0x0429, B:162:0x042c, B:48:0x013b, B:57:0x0157, B:58:0x0170, B:65:0x018c, B:66:0x01a6, B:71:0x01b6, B:144:0x03df), top: B:180:0x0026, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x03a1 A[Catch: Exception -> 0x014c, TryCatch #4 {Exception -> 0x014c, blocks: (B:146:0x03ed, B:148:0x03f3, B:149:0x03f7, B:135:0x037f, B:137:0x03a1, B:139:0x03ac, B:140:0x03c2, B:160:0x0428, B:130:0x035c, B:155:0x0401, B:161:0x0429, B:162:0x042c, B:48:0x013b, B:57:0x0157, B:58:0x0170, B:65:0x018c, B:66:0x01a6, B:71:0x01b6, B:144:0x03df), top: B:180:0x0026, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:143:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:155:0x0401 A[Catch: Exception -> 0x014c, TryCatch #4 {Exception -> 0x014c, blocks: (B:146:0x03ed, B:148:0x03f3, B:149:0x03f7, B:135:0x037f, B:137:0x03a1, B:139:0x03ac, B:140:0x03c2, B:160:0x0428, B:130:0x035c, B:155:0x0401, B:161:0x0429, B:162:0x042c, B:48:0x013b, B:57:0x0157, B:58:0x0170, B:65:0x018c, B:66:0x01a6, B:71:0x01b6, B:144:0x03df), top: B:180:0x0026, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x0424  */
    /* JADX WARN: Code duplicated, block: B:167:0x0450  */
    /* JADX WARN: Code duplicated, block: B:200:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x01fd A[Catch: all -> 0x0212, TryCatch #8 {all -> 0x0212, blocks: (B:78:0x01f4, B:80:0x01fd, B:85:0x0216, B:87:0x0220, B:89:0x0227), top: B:187:0x01f4 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0216 A[Catch: all -> 0x0212, TryCatch #8 {all -> 0x0212, blocks: (B:78:0x01f4, B:80:0x01fd, B:85:0x0216, B:87:0x0220, B:89:0x0227), top: B:187:0x01f4 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0220 A[Catch: all -> 0x0212, TryCatch #8 {all -> 0x0212, blocks: (B:78:0x01f4, B:80:0x01fd, B:85:0x0216, B:87:0x0220, B:89:0x0227), top: B:187:0x01f4 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0225 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0227 A[Catch: all -> 0x0212, TRY_LEAVE, TryCatch #8 {all -> 0x0212, blocks: (B:78:0x01f4, B:80:0x01fd, B:85:0x0216, B:87:0x0220, B:89:0x0227), top: B:187:0x01f4 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:92:0x024a  */
    /* JADX WARN: Code duplicated, block: B:95:0x025c A[Catch: all -> 0x02bf, TRY_LEAVE, TryCatch #15 {all -> 0x02bf, blocks: (B:93:0x0254, B:95:0x025c), top: B:198:0x0254 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v41, types: [T, com.paytm.sprint.sdk.debug.AnalyticsTraceEntry$GateReason] */
    /* JADX WARN: Type inference failed for: r12v11, types: [com.paytm.sprint.sdk.analytics.AnalyticsEngine] */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8, types: [com.paytm.sprint.sdk.analytics.AnalyticsEngine] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v2, types: [com.paytm.sprint.sdk.analytics.AnalyticsEngine, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3, types: [com.paytm.sprint.sdk.analytics.AnalyticsEngine] */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.paytm.sprint.sdk.analytics.AnalyticsEngine, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v25, types: [com.paytm.sprint.sdk.analytics.AnalyticsEngine, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v26, types: [com.paytm.sprint.sdk.analytics.AnalyticsEngine, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.paytm.sprint.sdk.analytics.AnalyticsEngine] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31, types: [com.paytm.sprint.sdk.analytics.AnalyticsEngine, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34, types: [com.paytm.sprint.sdk.analytics.AnalyticsEngine] */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20, types: [com.paytm.sprint.sdk.analytics.AnalyticsEngine, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v55 */
    /* JADX WARN: Type inference failed for: r4v11, types: [T, com.paytm.sprint.sdk.debug.AnalyticsTraceEntry$GateReason] */
    /* JADX WARN: Type inference failed for: r4v9, types: [T, com.paytm.sprint.sdk.debug.AnalyticsTraceEntry$GateReason] */
    public final Object onInteraction(AnalyticsState analyticsState, String str, JsonElement jsonElement, BindsValue bindsValue, Continuation<? super Unit> continuation) {
        C24761 c24761;
        SprintConfig config;
        boolean z10;
        Function1<AnalyticsTraceEntry, Unit> function1;
        EventConfig eventConfig;
        String str2;
        JsonElement jsonElement2;
        AnalyticsOnceScope analyticsOnceScope;
        p349lb.MY3jR mY3jR;
        String str3;
        Ref.ObjectRef objectRef;
        String str4;
        String str5;
        ?? r15;
        AnalyticsState analyticsState2;
        boolean zCheckDebounceInternal;
        Object objClaimOnceMarkerInternal;
        Function1<AnalyticsTraceEntry, Unit> function2;
        String str6;
        ?? r12;
        JsonElement jsonElement3;
        EventConfig eventConfig2;
        AnalyticsState analyticsState3;
        AnalyticsOnceScope analyticsOnceScope2;
        JsonElement jsonElement4;
        boolean z11;
        String str7;
        String str8;
        String str9;
        AnalyticsState analyticsState4;
        ?? r17;
        Object obj;
        ?? r16;
        ?? r18;
        ?? r10;
        AnalyticsState analyticsState5;
        String str10;
        String str11;
        ?? r11;
        AnalyticsOnceScope analyticsOnceScope3;
        EventConfig eventConfig3;
        Object objBuildPayload;
        ?? r13;
        Function1<AnalyticsTraceEntry, Unit> function3;
        EventConfig eventConfig4;
        String str12;
        AnalyticsState analyticsState6;
        Boolean boolBoxBoolean;
        p349lb.MY3jR mY3jR2;
        Exception exc;
        ?? r14;
        AnalyticsPayload analyticsPayload;
        SprintAnalyticsDelegate sprintAnalyticsDelegate;
        AnalyticsPayload analyticsPayload2;
        ?? r19;
        String str13;
        p349lb.MY3jR mY3jR3;
        p349lb.MY3jR mY3jR4;
        String str14;
        Boolean boolBoxBoolean2;
        ?? r20 = this;
        if (continuation instanceof C24761) {
            c24761 = (C24761) continuation;
            int i10 = c24761.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24761.label = i10 - Integer.MIN_VALUE;
            } else {
                c24761 = new C24761(continuation);
            }
        } else {
            c24761 = new C24761(continuation);
        }
        C24761 c24762 = c24761;
        Object obj2 = c24762.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r21 = c24762.label;
        try {
            try {
                switch (r21) {
                    case 0:
                        z10 = false;
                        ResultKt.throwOnFailure(obj2);
                        try {
                            function1 = r20.debugSink;
                            if (function1 == null || !r20.isDebugActive.invoke().booleanValue()) {
                                function1 = null;
                            }
                            EventConfig analyticsConfig = analyticsState.getAnalyticsConfig();
                            if (analyticsConfig == null) {
                                if (function1 != null) {
                                    function1.invoke(traceGated$default(r20, TimeUtils_androidKt.currentTimeMillis(), analyticsState, null, AnalyticsTraceEntry.GateReason.NO_CONFIG, analyticsState.getEmitKeyGeneration(), null, null, 96, null));
                                }
                                return Unit.INSTANCE;
                            }
                            String eventName = analyticsConfig.getEventName();
                            String strComponentKey = componentKey(analyticsState);
                            if (!r20.evaluateCondition(analyticsConfig.getCondition(), analyticsState, bindsValue)) {
                                if (function1 != null) {
                                    function1.invoke(r20.traceGated(TimeUtils_androidKt.currentTimeMillis(), analyticsState, eventName, AnalyticsTraceEntry.GateReason.CONDITION_FALSE, analyticsState.getEmitKeyGeneration(), analyticsConfig.getCondition(), Boxing.boxBoolean(false)));
                                }
                                return Unit.INSTANCE;
                            }
                            eventConfig = analyticsConfig;
                            AnalyticsOnceScope analyticsOnceScopeFrom = AnalyticsOnceScope.INSTANCE.from(eventConfig.getOnce());
                            String strOnceKey = analyticsOnceScopeFrom != null ? r20.onceKey(analyticsOnceScopeFrom, strComponentKey, analyticsState, eventConfig) : null;
                            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                            p349lb.MY3jR mY3jR5 = r20.mutex;
                            c24762.L$0 = r20;
                            c24762.L$1 = analyticsState;
                            str2 = str;
                            c24762.L$2 = str2;
                            jsonElement2 = jsonElement;
                            c24762.L$3 = jsonElement2;
                            c24762.L$4 = function1;
                            c24762.L$5 = eventConfig;
                            c24762.L$6 = eventName;
                            c24762.L$7 = strComponentKey;
                            c24762.L$8 = analyticsOnceScopeFrom;
                            c24762.L$9 = strOnceKey;
                            c24762.L$10 = objectRef2;
                            c24762.L$11 = mY3jR5;
                            c24762.label = 1;
                            if (mY3jR5.osx7Pl0E(null, c24762) != coroutine_suspended) {
                                String str15 = strOnceKey;
                                analyticsOnceScope = analyticsOnceScopeFrom;
                                mY3jR = mY3jR5;
                                str3 = eventName;
                                objectRef = objectRef2;
                                str4 = strComponentKey;
                                str5 = str15;
                                r15 = r20;
                                analyticsState2 = analyticsState;
                                try {
                                    r15.updateComponentStateInternal(str4, analyticsState2);
                                    try {
                                        if (!r15.checkThresholdInternal(str4, analyticsState2, eventConfig)) {
                                            zCheckDebounceInternal = r15.checkDebounceInternal(str4, eventConfig.getDebounceMs());
                                            r16 = r15;
                                            if (!zCheckDebounceInternal) {
                                                objectRef.element = AnalyticsTraceEntry.GateReason.DEBOUNCE;
                                            } else if (str5 == null) {
                                                c24762.L$0 = r15;
                                                c24762.L$1 = analyticsState2;
                                                c24762.L$2 = str2;
                                                c24762.L$3 = jsonElement2;
                                                c24762.L$4 = function1;
                                                c24762.L$5 = eventConfig;
                                                c24762.L$6 = str3;
                                                c24762.L$7 = str4;
                                                c24762.L$8 = analyticsOnceScope;
                                                c24762.L$9 = str5;
                                                c24762.L$10 = objectRef;
                                                c24762.L$11 = mY3jR;
                                                c24762.label = 2;
                                                objClaimOnceMarkerInternal = r15.claimOnceMarkerInternal(analyticsOnceScope, str5, c24762);
                                                if (objClaimOnceMarkerInternal != coroutine_suspended) {
                                                    AnalyticsState analyticsState7 = analyticsState2;
                                                    function2 = function1;
                                                    obj2 = objClaimOnceMarkerInternal;
                                                    str6 = str2;
                                                    r12 = r15;
                                                    jsonElement3 = jsonElement2;
                                                    eventConfig2 = eventConfig;
                                                    analyticsState3 = analyticsState7;
                                                    try {
                                                        if (((Boolean) obj2).booleanValue()) {
                                                            function1 = function2;
                                                            analyticsState2 = analyticsState3;
                                                            eventConfig = eventConfig2;
                                                            jsonElement2 = jsonElement3;
                                                            r16 = r12;
                                                            str2 = str6;
                                                            EventConfig eventConfig5 = eventConfig;
                                                            analyticsOnceScope2 = analyticsOnceScope;
                                                            jsonElement4 = jsonElement2;
                                                            eventConfig2 = eventConfig5;
                                                            str7 = str5;
                                                            str8 = str3;
                                                            str9 = str2;
                                                            analyticsState4 = analyticsState2;
                                                            r17 = r16;
                                                            z11 = true;
                                                            obj = null;
                                                            r18 = r17;
                                                        } else {
                                                            String once = eventConfig2.getOnce();
                                                            String componentPath = analyticsState3.getComponentPath();
                                                            mY3jR2 = mY3jR;
                                                            try {
                                                                String strName = analyticsState3.getEventType().name();
                                                                String str16 = str6;
                                                                StringBuilder sb2 = new StringBuilder();
                                                                AnalyticsOnceScope analyticsOnceScope4 = analyticsOnceScope;
                                                                sb2.append("SUPPRESSED by once=");
                                                                sb2.append(once);
                                                                sb2.append(": ");
                                                                sb2.append(componentPath);
                                                                sb2.append(" ");
                                                                sb2.append(strName);
                                                                sb2.append(" - marker '");
                                                                sb2.append(str5);
                                                                sb2.append("'");
                                                                r12.log(sb2.toString());
                                                                objectRef.element = AnalyticsTraceEntry.GateReason.ONCE_SCOPE;
                                                                mY3jR = mY3jR2;
                                                                z11 = z10;
                                                                str7 = str5;
                                                                analyticsState4 = analyticsState3;
                                                                str8 = str3;
                                                                r18 = r12;
                                                                function1 = function2;
                                                                jsonElement4 = jsonElement3;
                                                                obj = null;
                                                                str9 = str16;
                                                                analyticsOnceScope2 = analyticsOnceScope4;
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                mY3jR = mY3jR2;
                                                                mY3jR.dUI84(null);
                                                                throw th;
                                                            }
                                                        }
                                                        mY3jR.dUI84(obj);
                                                        if (!z11) {
                                                            if (function1 != null) {
                                                                long jCurrentTimeMillis = TimeUtils_androidKt.currentTimeMillis();
                                                                Object obj3 = objectRef.element;
                                                                Intrinsics.checkNotNull(obj3);
                                                                AnalyticsTraceEntry.GateReason gateReason = (AnalyticsTraceEntry.GateReason) obj3;
                                                                String emitKeyGeneration = analyticsState4.getEmitKeyGeneration();
                                                                String condition = eventConfig2.getCondition();
                                                                if (eventConfig2.getCondition() != null) {
                                                                    try {
                                                                        boolBoxBoolean = Boxing.boxBoolean(true);
                                                                    } catch (Exception e10) {
                                                                        e = e10;
                                                                        r20 = r18;
                                                                    }
                                                                } else {
                                                                    boolBoxBoolean = null;
                                                                }
                                                                function1.invoke(r18.traceGated(jCurrentTimeMillis, analyticsState4, str8, gateReason, emitKeyGeneration, condition, boolBoxBoolean));
                                                            }
                                                            return Unit.INSTANCE;
                                                        }
                                                        r10 = r18;
                                                        analyticsState5 = analyticsState4;
                                                        str10 = str8;
                                                        try {
                                                            c24762.L$0 = r10;
                                                            c24762.L$1 = analyticsState5;
                                                            c24762.L$2 = function1;
                                                            c24762.L$3 = eventConfig2;
                                                            c24762.L$4 = str10;
                                                            c24762.L$5 = str4;
                                                            c24762.L$6 = analyticsOnceScope2;
                                                            c24762.L$7 = str7;
                                                            c24762.L$8 = null;
                                                            c24762.L$9 = null;
                                                            c24762.L$10 = null;
                                                            c24762.L$11 = null;
                                                            c24762.label = 3;
                                                            eventConfig3 = eventConfig2;
                                                            objBuildPayload = r10.buildPayload(analyticsState5, eventConfig3, str9, jsonElement4, c24762);
                                                            if (objBuildPayload != coroutine_suspended) {
                                                                str11 = str7;
                                                                r13 = r10;
                                                                function3 = function1;
                                                                obj2 = objBuildPayload;
                                                                eventConfig4 = eventConfig3;
                                                                str12 = str10;
                                                                analyticsState6 = analyticsState5;
                                                                analyticsOnceScope3 = analyticsOnceScope2;
                                                                try {
                                                                    analyticsPayload = (AnalyticsPayload) obj2;
                                                                    sprintAnalyticsDelegate = r13.delegate;
                                                                    c24762.L$0 = r13;
                                                                    c24762.L$1 = analyticsState6;
                                                                    c24762.L$2 = function3;
                                                                    c24762.L$3 = eventConfig4;
                                                                    c24762.L$4 = str12;
                                                                    c24762.L$5 = str4;
                                                                    c24762.L$6 = analyticsPayload;
                                                                    c24762.L$7 = null;
                                                                    c24762.label = 5;
                                                                    if (sprintAnalyticsDelegate.trackEvent(analyticsPayload, c24762) == coroutine_suspended) {
                                                                        analyticsPayload2 = analyticsPayload;
                                                                        r19 = r13;
                                                                        str13 = str12;
                                                                        if (function3 != null) {
                                                                            long jCurrentTimeMillis2 = TimeUtils_androidKt.currentTimeMillis();
                                                                            String componentPath2 = analyticsState6.getComponentPath();
                                                                            String strName2 = analyticsState6.getEventType().name();
                                                                            AnalyticsTraceEntry.Outcome outcome = AnalyticsTraceEntry.Outcome.EMITTED;
                                                                            String emitKeyGeneration2 = analyticsState6.getEmitKeyGeneration();
                                                                            String condition2 = eventConfig4.getCondition();
                                                                            if (eventConfig4.getCondition() != null) {
                                                                                boolBoxBoolean2 = Boxing.boxBoolean(true);
                                                                            } else {
                                                                                boolBoxBoolean2 = null;
                                                                            }
                                                                            function3.invoke(new AnalyticsTraceEntry(jCurrentTimeMillis2, componentPath2, strName2, str13, outcome, null, 0, emitKeyGeneration2, condition2, boolBoxBoolean2, false, r19.buildPayloadSummary(analyticsPayload2), 1120, null));
                                                                        }
                                                                        mY3jR3 = r19.mutex;
                                                                        c24762.L$0 = r19;
                                                                        c24762.L$1 = str4;
                                                                        c24762.L$2 = mY3jR3;
                                                                        c24762.L$3 = null;
                                                                        c24762.L$4 = null;
                                                                        c24762.L$5 = null;
                                                                        c24762.L$6 = null;
                                                                        c24762.label = 6;
                                                                        if (mY3jR3.osx7Pl0E(null, c24762) != coroutine_suspended) {
                                                                            mY3jR4 = mY3jR3;
                                                                            str14 = str4;
                                                                            r20 = r19;
                                                                            try {
                                                                                r20.getOrCreateComponentState(str14).setLastFireTime(TimeUtils_androidKt.currentTimeMillis());
                                                                                Unit unit = Unit.INSTANCE;
                                                                                Object obj4 = null;
                                                                                return Unit.INSTANCE;
                                                                            } finally {
                                                                                mY3jR4.dUI84(null);
                                                                            }
                                                                        }
                                                                    }
                                                                } catch (Exception e11) {
                                                                    e = e11;
                                                                    r11 = r13;
                                                                    if (str11 == null) {
                                                                        throw e;
                                                                    }
                                                                    c24762.L$0 = r11;
                                                                    c24762.L$1 = e;
                                                                    c24762.L$2 = null;
                                                                    c24762.L$3 = null;
                                                                    c24762.L$4 = null;
                                                                    c24762.L$5 = null;
                                                                    c24762.L$6 = null;
                                                                    c24762.L$7 = null;
                                                                    c24762.L$8 = null;
                                                                    c24762.L$9 = null;
                                                                    c24762.L$10 = null;
                                                                    c24762.L$11 = null;
                                                                    c24762.label = 4;
                                                                    if (r11.releaseOnceMarker(analyticsOnceScope3, str11, c24762) != coroutine_suspended) {
                                                                        exc = e;
                                                                        r14 = r11;
                                                                        throw exc;
                                                                    }
                                                                }
                                                            }
                                                        } catch (Exception e12) {
                                                            e = e12;
                                                            str11 = str7;
                                                            r11 = r10;
                                                            analyticsOnceScope3 = analyticsOnceScope2;
                                                            if (str11 == null) {
                                                                throw e;
                                                            }
                                                            c24762.L$0 = r11;
                                                            c24762.L$1 = e;
                                                            c24762.L$2 = null;
                                                            c24762.L$3 = null;
                                                            c24762.L$4 = null;
                                                            c24762.L$5 = null;
                                                            c24762.L$6 = null;
                                                            c24762.L$7 = null;
                                                            c24762.L$8 = null;
                                                            c24762.L$9 = null;
                                                            c24762.L$10 = null;
                                                            c24762.L$11 = null;
                                                            c24762.label = 4;
                                                            if (r11.releaseOnceMarker(analyticsOnceScope3, str11, c24762) != coroutine_suspended) {
                                                                exc = e;
                                                                r14 = r11;
                                                                throw exc;
                                                            }
                                                            return coroutine_suspended;
                                                        }
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                    }
                                                }
                                            } else {
                                                EventConfig eventConfig6 = eventConfig;
                                                analyticsOnceScope2 = analyticsOnceScope;
                                                jsonElement4 = jsonElement2;
                                                eventConfig2 = eventConfig6;
                                                str7 = str5;
                                                str8 = str3;
                                                str9 = str2;
                                                analyticsState4 = analyticsState2;
                                                r17 = r16;
                                                z11 = true;
                                                obj = null;
                                                r18 = r17;
                                                mY3jR.dUI84(obj);
                                                if (!z11) {
                                                    if (function1 != null) {
                                                        long jCurrentTimeMillis3 = TimeUtils_androidKt.currentTimeMillis();
                                                        Object obj5 = objectRef.element;
                                                        Intrinsics.checkNotNull(obj5);
                                                        AnalyticsTraceEntry.GateReason gateReason2 = (AnalyticsTraceEntry.GateReason) obj5;
                                                        String emitKeyGeneration3 = analyticsState4.getEmitKeyGeneration();
                                                        String condition3 = eventConfig2.getCondition();
                                                        if (eventConfig2.getCondition() != null) {
                                                            boolBoxBoolean = Boxing.boxBoolean(true);
                                                        } else {
                                                            boolBoxBoolean = null;
                                                        }
                                                        function1.invoke(r18.traceGated(jCurrentTimeMillis3, analyticsState4, str8, gateReason2, emitKeyGeneration3, condition3, boolBoxBoolean));
                                                    }
                                                    return Unit.INSTANCE;
                                                }
                                                r10 = r18;
                                                analyticsState5 = analyticsState4;
                                                str10 = str8;
                                                c24762.L$0 = r10;
                                                c24762.L$1 = analyticsState5;
                                                c24762.L$2 = function1;
                                                c24762.L$3 = eventConfig2;
                                                c24762.L$4 = str10;
                                                c24762.L$5 = str4;
                                                c24762.L$6 = analyticsOnceScope2;
                                                c24762.L$7 = str7;
                                                c24762.L$8 = null;
                                                c24762.L$9 = null;
                                                c24762.L$10 = null;
                                                c24762.L$11 = null;
                                                c24762.label = 3;
                                                eventConfig3 = eventConfig2;
                                                objBuildPayload = r10.buildPayload(analyticsState5, eventConfig3, str9, jsonElement4, c24762);
                                                if (objBuildPayload != coroutine_suspended) {
                                                    str11 = str7;
                                                    r13 = r10;
                                                    function3 = function1;
                                                    obj2 = objBuildPayload;
                                                    eventConfig4 = eventConfig3;
                                                    str12 = str10;
                                                    analyticsState6 = analyticsState5;
                                                    analyticsOnceScope3 = analyticsOnceScope2;
                                                    analyticsPayload = (AnalyticsPayload) obj2;
                                                    sprintAnalyticsDelegate = r13.delegate;
                                                    c24762.L$0 = r13;
                                                    c24762.L$1 = analyticsState6;
                                                    c24762.L$2 = function3;
                                                    c24762.L$3 = eventConfig4;
                                                    c24762.L$4 = str12;
                                                    c24762.L$5 = str4;
                                                    c24762.L$6 = analyticsPayload;
                                                    c24762.L$7 = null;
                                                    c24762.label = 5;
                                                    if (sprintAnalyticsDelegate.trackEvent(analyticsPayload, c24762) == coroutine_suspended) {
                                                        analyticsPayload2 = analyticsPayload;
                                                        r19 = r13;
                                                        str13 = str12;
                                                        if (function3 != null) {
                                                            long jCurrentTimeMillis4 = TimeUtils_androidKt.currentTimeMillis();
                                                            String componentPath3 = analyticsState6.getComponentPath();
                                                            String strName3 = analyticsState6.getEventType().name();
                                                            AnalyticsTraceEntry.Outcome outcome2 = AnalyticsTraceEntry.Outcome.EMITTED;
                                                            String emitKeyGeneration4 = analyticsState6.getEmitKeyGeneration();
                                                            String condition4 = eventConfig4.getCondition();
                                                            if (eventConfig4.getCondition() != null) {
                                                                boolBoxBoolean2 = Boxing.boxBoolean(true);
                                                            } else {
                                                                boolBoxBoolean2 = null;
                                                            }
                                                            function3.invoke(new AnalyticsTraceEntry(jCurrentTimeMillis4, componentPath3, strName3, str13, outcome2, null, 0, emitKeyGeneration4, condition4, boolBoxBoolean2, false, r19.buildPayloadSummary(analyticsPayload2), 1120, null));
                                                        }
                                                        mY3jR3 = r19.mutex;
                                                        c24762.L$0 = r19;
                                                        c24762.L$1 = str4;
                                                        c24762.L$2 = mY3jR3;
                                                        c24762.L$3 = null;
                                                        c24762.L$4 = null;
                                                        c24762.L$5 = null;
                                                        c24762.L$6 = null;
                                                        c24762.label = 6;
                                                        if (mY3jR3.osx7Pl0E(null, c24762) != coroutine_suspended) {
                                                            mY3jR4 = mY3jR3;
                                                            str14 = str4;
                                                            r20 = r19;
                                                            r20.getOrCreateComponentState(str14).setLastFireTime(TimeUtils_androidKt.currentTimeMillis());
                                                            Unit unit2 = Unit.INSTANCE;
                                                            Object obj6 = null;
                                                            return Unit.INSTANCE;
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            objectRef.element = AnalyticsTraceEntry.GateReason.THRESHOLD_NOT_MET;
                                        }
                                        mY3jR.dUI84(obj);
                                        if (!z11) {
                                            if (function1 != null) {
                                                long jCurrentTimeMillis5 = TimeUtils_androidKt.currentTimeMillis();
                                                Object obj7 = objectRef.element;
                                                Intrinsics.checkNotNull(obj7);
                                                AnalyticsTraceEntry.GateReason gateReason3 = (AnalyticsTraceEntry.GateReason) obj7;
                                                String emitKeyGeneration5 = analyticsState4.getEmitKeyGeneration();
                                                String condition5 = eventConfig2.getCondition();
                                                if (eventConfig2.getCondition() != null) {
                                                    boolBoxBoolean = Boxing.boxBoolean(true);
                                                } else {
                                                    boolBoxBoolean = null;
                                                }
                                                function1.invoke(r18.traceGated(jCurrentTimeMillis5, analyticsState4, str8, gateReason3, emitKeyGeneration5, condition5, boolBoxBoolean));
                                            }
                                            return Unit.INSTANCE;
                                        }
                                        r10 = r18;
                                        analyticsState5 = analyticsState4;
                                        str10 = str8;
                                        c24762.L$0 = r10;
                                        c24762.L$1 = analyticsState5;
                                        c24762.L$2 = function1;
                                        c24762.L$3 = eventConfig2;
                                        c24762.L$4 = str10;
                                        c24762.L$5 = str4;
                                        c24762.L$6 = analyticsOnceScope2;
                                        c24762.L$7 = str7;
                                        c24762.L$8 = null;
                                        c24762.L$9 = null;
                                        c24762.L$10 = null;
                                        c24762.L$11 = null;
                                        c24762.label = 3;
                                        eventConfig3 = eventConfig2;
                                        objBuildPayload = r10.buildPayload(analyticsState5, eventConfig3, str9, jsonElement4, c24762);
                                        if (objBuildPayload != coroutine_suspended) {
                                            str11 = str7;
                                            r13 = r10;
                                            function3 = function1;
                                            obj2 = objBuildPayload;
                                            eventConfig4 = eventConfig3;
                                            str12 = str10;
                                            analyticsState6 = analyticsState5;
                                            analyticsOnceScope3 = analyticsOnceScope2;
                                            analyticsPayload = (AnalyticsPayload) obj2;
                                            sprintAnalyticsDelegate = r13.delegate;
                                            c24762.L$0 = r13;
                                            c24762.L$1 = analyticsState6;
                                            c24762.L$2 = function3;
                                            c24762.L$3 = eventConfig4;
                                            c24762.L$4 = str12;
                                            c24762.L$5 = str4;
                                            c24762.L$6 = analyticsPayload;
                                            c24762.L$7 = null;
                                            c24762.label = 5;
                                            if (sprintAnalyticsDelegate.trackEvent(analyticsPayload, c24762) == coroutine_suspended) {
                                                analyticsPayload2 = analyticsPayload;
                                                r19 = r13;
                                                str13 = str12;
                                                if (function3 != null) {
                                                    long jCurrentTimeMillis6 = TimeUtils_androidKt.currentTimeMillis();
                                                    String componentPath4 = analyticsState6.getComponentPath();
                                                    String strName4 = analyticsState6.getEventType().name();
                                                    AnalyticsTraceEntry.Outcome outcome3 = AnalyticsTraceEntry.Outcome.EMITTED;
                                                    String emitKeyGeneration6 = analyticsState6.getEmitKeyGeneration();
                                                    String condition6 = eventConfig4.getCondition();
                                                    if (eventConfig4.getCondition() != null) {
                                                        boolBoxBoolean2 = Boxing.boxBoolean(true);
                                                    } else {
                                                        boolBoxBoolean2 = null;
                                                    }
                                                    function3.invoke(new AnalyticsTraceEntry(jCurrentTimeMillis6, componentPath4, strName4, str13, outcome3, null, 0, emitKeyGeneration6, condition6, boolBoxBoolean2, false, r19.buildPayloadSummary(analyticsPayload2), 1120, null));
                                                }
                                                mY3jR3 = r19.mutex;
                                                c24762.L$0 = r19;
                                                c24762.L$1 = str4;
                                                c24762.L$2 = mY3jR3;
                                                c24762.L$3 = null;
                                                c24762.L$4 = null;
                                                c24762.L$5 = null;
                                                c24762.L$6 = null;
                                                c24762.label = 6;
                                                if (mY3jR3.osx7Pl0E(null, c24762) != coroutine_suspended) {
                                                    mY3jR4 = mY3jR3;
                                                    str14 = str4;
                                                    r20 = r19;
                                                    r20.getOrCreateComponentState(str14).setLastFireTime(TimeUtils_androidKt.currentTimeMillis());
                                                    Unit unit3 = Unit.INSTANCE;
                                                    Object obj8 = null;
                                                    return Unit.INSTANCE;
                                                }
                                            }
                                        }
                                    } catch (Exception e13) {
                                        e = e13;
                                        r21 = r18;
                                        r20 = r21;
                                    }
                                    EventConfig eventConfig7 = eventConfig;
                                    analyticsOnceScope2 = analyticsOnceScope;
                                    jsonElement4 = jsonElement2;
                                    eventConfig2 = eventConfig7;
                                    z11 = z10;
                                    str7 = str5;
                                    str8 = str3;
                                    str9 = str2;
                                    analyticsState4 = analyticsState2;
                                    r17 = r15;
                                    obj = null;
                                    r18 = r17;
                                } catch (Throwable th4) {
                                    th = th4;
                                    mY3jR.dUI84(null);
                                    throw th;
                                }
                            }
                            return coroutine_suspended;
                        } catch (Exception e14) {
                            e = e14;
                            r20 = this;
                        }
                        r20.log("Error processing analytics state: " + e.getMessage());
                        config = SprintSDK.INSTANCE.getConfig();
                        if (config != null && config.getEnableLogging()) {
                            e.printStackTrace();
                        }
                        return Unit.INSTANCE;
                    case 1:
                        z10 = false;
                        mY3jR = (p349lb.MY3jR) c24762.L$11;
                        Ref.ObjectRef objectRef3 = (Ref.ObjectRef) c24762.L$10;
                        String str17 = (String) c24762.L$9;
                        AnalyticsOnceScope analyticsOnceScope5 = (AnalyticsOnceScope) c24762.L$8;
                        String str18 = (String) c24762.L$7;
                        String str19 = (String) c24762.L$6;
                        EventConfig eventConfig8 = (EventConfig) c24762.L$5;
                        Function1<AnalyticsTraceEntry, Unit> function4 = (Function1) c24762.L$4;
                        JsonElement jsonElement5 = (JsonElement) c24762.L$3;
                        String str20 = (String) c24762.L$2;
                        analyticsState2 = (AnalyticsState) c24762.L$1;
                        AnalyticsEngine analyticsEngine = (AnalyticsEngine) c24762.L$0;
                        try {
                            ResultKt.throwOnFailure(obj2);
                            jsonElement2 = jsonElement5;
                            str2 = str20;
                            function1 = function4;
                            str3 = str19;
                            eventConfig = eventConfig8;
                            str4 = str18;
                            analyticsOnceScope = analyticsOnceScope5;
                            str5 = str17;
                            objectRef = objectRef3;
                            r15 = analyticsEngine;
                            r15.updateComponentStateInternal(str4, analyticsState2);
                            if (!r15.checkThresholdInternal(str4, analyticsState2, eventConfig)) {
                                zCheckDebounceInternal = r15.checkDebounceInternal(str4, eventConfig.getDebounceMs());
                                r16 = r15;
                                if (!zCheckDebounceInternal) {
                                    objectRef.element = AnalyticsTraceEntry.GateReason.DEBOUNCE;
                                } else {
                                    if (str5 == null) {
                                        EventConfig eventConfig9 = eventConfig;
                                        analyticsOnceScope2 = analyticsOnceScope;
                                        jsonElement4 = jsonElement2;
                                        eventConfig2 = eventConfig9;
                                        str7 = str5;
                                        str8 = str3;
                                        str9 = str2;
                                        analyticsState4 = analyticsState2;
                                        r17 = r16;
                                        z11 = true;
                                        obj = null;
                                        r18 = r17;
                                        mY3jR.dUI84(obj);
                                        if (!z11) {
                                            if (function1 != null) {
                                                long jCurrentTimeMillis7 = TimeUtils_androidKt.currentTimeMillis();
                                                Object obj9 = objectRef.element;
                                                Intrinsics.checkNotNull(obj9);
                                                AnalyticsTraceEntry.GateReason gateReason4 = (AnalyticsTraceEntry.GateReason) obj9;
                                                String emitKeyGeneration7 = analyticsState4.getEmitKeyGeneration();
                                                String condition7 = eventConfig2.getCondition();
                                                if (eventConfig2.getCondition() != null) {
                                                    boolBoxBoolean = Boxing.boxBoolean(true);
                                                } else {
                                                    boolBoxBoolean = null;
                                                }
                                                function1.invoke(r18.traceGated(jCurrentTimeMillis7, analyticsState4, str8, gateReason4, emitKeyGeneration7, condition7, boolBoxBoolean));
                                            }
                                            return Unit.INSTANCE;
                                        }
                                        r10 = r18;
                                        analyticsState5 = analyticsState4;
                                        str10 = str8;
                                        c24762.L$0 = r10;
                                        c24762.L$1 = analyticsState5;
                                        c24762.L$2 = function1;
                                        c24762.L$3 = eventConfig2;
                                        c24762.L$4 = str10;
                                        c24762.L$5 = str4;
                                        c24762.L$6 = analyticsOnceScope2;
                                        c24762.L$7 = str7;
                                        c24762.L$8 = null;
                                        c24762.L$9 = null;
                                        c24762.L$10 = null;
                                        c24762.L$11 = null;
                                        c24762.label = 3;
                                        eventConfig3 = eventConfig2;
                                        objBuildPayload = r10.buildPayload(analyticsState5, eventConfig3, str9, jsonElement4, c24762);
                                        if (objBuildPayload != coroutine_suspended) {
                                            str11 = str7;
                                            r13 = r10;
                                            function3 = function1;
                                            obj2 = objBuildPayload;
                                            eventConfig4 = eventConfig3;
                                            str12 = str10;
                                            analyticsState6 = analyticsState5;
                                            analyticsOnceScope3 = analyticsOnceScope2;
                                            analyticsPayload = (AnalyticsPayload) obj2;
                                            sprintAnalyticsDelegate = r13.delegate;
                                            c24762.L$0 = r13;
                                            c24762.L$1 = analyticsState6;
                                            c24762.L$2 = function3;
                                            c24762.L$3 = eventConfig4;
                                            c24762.L$4 = str12;
                                            c24762.L$5 = str4;
                                            c24762.L$6 = analyticsPayload;
                                            c24762.L$7 = null;
                                            c24762.label = 5;
                                            if (sprintAnalyticsDelegate.trackEvent(analyticsPayload, c24762) == coroutine_suspended) {
                                                analyticsPayload2 = analyticsPayload;
                                                r19 = r13;
                                                str13 = str12;
                                                if (function3 != null) {
                                                    long jCurrentTimeMillis8 = TimeUtils_androidKt.currentTimeMillis();
                                                    String componentPath5 = analyticsState6.getComponentPath();
                                                    String strName5 = analyticsState6.getEventType().name();
                                                    AnalyticsTraceEntry.Outcome outcome4 = AnalyticsTraceEntry.Outcome.EMITTED;
                                                    String emitKeyGeneration8 = analyticsState6.getEmitKeyGeneration();
                                                    String condition8 = eventConfig4.getCondition();
                                                    if (eventConfig4.getCondition() != null) {
                                                        boolBoxBoolean2 = Boxing.boxBoolean(true);
                                                    } else {
                                                        boolBoxBoolean2 = null;
                                                    }
                                                    function3.invoke(new AnalyticsTraceEntry(jCurrentTimeMillis8, componentPath5, strName5, str13, outcome4, null, 0, emitKeyGeneration8, condition8, boolBoxBoolean2, false, r19.buildPayloadSummary(analyticsPayload2), 1120, null));
                                                }
                                                mY3jR3 = r19.mutex;
                                                c24762.L$0 = r19;
                                                c24762.L$1 = str4;
                                                c24762.L$2 = mY3jR3;
                                                c24762.L$3 = null;
                                                c24762.L$4 = null;
                                                c24762.L$5 = null;
                                                c24762.L$6 = null;
                                                c24762.label = 6;
                                                if (mY3jR3.osx7Pl0E(null, c24762) != coroutine_suspended) {
                                                    mY3jR4 = mY3jR3;
                                                    str14 = str4;
                                                    r20 = r19;
                                                    r20.getOrCreateComponentState(str14).setLastFireTime(TimeUtils_androidKt.currentTimeMillis());
                                                    Unit unit4 = Unit.INSTANCE;
                                                    Object obj10 = null;
                                                    return Unit.INSTANCE;
                                                }
                                            }
                                        }
                                        r20.log("Error processing analytics state: " + e.getMessage());
                                        config = SprintSDK.INSTANCE.getConfig();
                                        if (config != null) {
                                            e.printStackTrace();
                                        }
                                        return Unit.INSTANCE;
                                    }
                                    c24762.L$0 = r15;
                                    c24762.L$1 = analyticsState2;
                                    c24762.L$2 = str2;
                                    c24762.L$3 = jsonElement2;
                                    c24762.L$4 = function1;
                                    c24762.L$5 = eventConfig;
                                    c24762.L$6 = str3;
                                    c24762.L$7 = str4;
                                    c24762.L$8 = analyticsOnceScope;
                                    c24762.L$9 = str5;
                                    c24762.L$10 = objectRef;
                                    c24762.L$11 = mY3jR;
                                    c24762.label = 2;
                                    objClaimOnceMarkerInternal = r15.claimOnceMarkerInternal(analyticsOnceScope, str5, c24762);
                                    if (objClaimOnceMarkerInternal != coroutine_suspended) {
                                        AnalyticsState analyticsState8 = analyticsState2;
                                        function2 = function1;
                                        obj2 = objClaimOnceMarkerInternal;
                                        str6 = str2;
                                        r12 = r15;
                                        jsonElement3 = jsonElement2;
                                        eventConfig2 = eventConfig;
                                        analyticsState3 = analyticsState8;
                                        if (((Boolean) obj2).booleanValue()) {
                                            String once2 = eventConfig2.getOnce();
                                            String componentPath6 = analyticsState3.getComponentPath();
                                            mY3jR2 = mY3jR;
                                            String strName6 = analyticsState3.getEventType().name();
                                            String str110 = str6;
                                            StringBuilder sb3 = new StringBuilder();
                                            AnalyticsOnceScope analyticsOnceScope6 = analyticsOnceScope;
                                            sb3.append("SUPPRESSED by once=");
                                            sb3.append(once2);
                                            sb3.append(": ");
                                            sb3.append(componentPath6);
                                            sb3.append(" ");
                                            sb3.append(strName6);
                                            sb3.append(" - marker '");
                                            sb3.append(str5);
                                            sb3.append("'");
                                            r12.log(sb3.toString());
                                            objectRef.element = AnalyticsTraceEntry.GateReason.ONCE_SCOPE;
                                            mY3jR = mY3jR2;
                                            z11 = z10;
                                            str7 = str5;
                                            analyticsState4 = analyticsState3;
                                            str8 = str3;
                                            r18 = r12;
                                            function1 = function2;
                                            jsonElement4 = jsonElement3;
                                            obj = null;
                                            str9 = str110;
                                            analyticsOnceScope2 = analyticsOnceScope6;
                                        } else {
                                            function1 = function2;
                                            analyticsState2 = analyticsState3;
                                            eventConfig = eventConfig2;
                                            jsonElement2 = jsonElement3;
                                            r16 = r12;
                                            str2 = str6;
                                            EventConfig eventConfig10 = eventConfig;
                                            analyticsOnceScope2 = analyticsOnceScope;
                                            jsonElement4 = jsonElement2;
                                            eventConfig2 = eventConfig10;
                                            str7 = str5;
                                            str8 = str3;
                                            str9 = str2;
                                            analyticsState4 = analyticsState2;
                                            r17 = r16;
                                            z11 = true;
                                            obj = null;
                                            r18 = r17;
                                        }
                                        mY3jR.dUI84(obj);
                                        if (!z11) {
                                            if (function1 != null) {
                                                long jCurrentTimeMillis9 = TimeUtils_androidKt.currentTimeMillis();
                                                Object obj11 = objectRef.element;
                                                Intrinsics.checkNotNull(obj11);
                                                AnalyticsTraceEntry.GateReason gateReason5 = (AnalyticsTraceEntry.GateReason) obj11;
                                                String emitKeyGeneration9 = analyticsState4.getEmitKeyGeneration();
                                                String condition9 = eventConfig2.getCondition();
                                                if (eventConfig2.getCondition() != null) {
                                                    boolBoxBoolean = Boxing.boxBoolean(true);
                                                } else {
                                                    boolBoxBoolean = null;
                                                }
                                                function1.invoke(r18.traceGated(jCurrentTimeMillis9, analyticsState4, str8, gateReason5, emitKeyGeneration9, condition9, boolBoxBoolean));
                                            }
                                            return Unit.INSTANCE;
                                        }
                                        r10 = r18;
                                        analyticsState5 = analyticsState4;
                                        str10 = str8;
                                        c24762.L$0 = r10;
                                        c24762.L$1 = analyticsState5;
                                        c24762.L$2 = function1;
                                        c24762.L$3 = eventConfig2;
                                        c24762.L$4 = str10;
                                        c24762.L$5 = str4;
                                        c24762.L$6 = analyticsOnceScope2;
                                        c24762.L$7 = str7;
                                        c24762.L$8 = null;
                                        c24762.L$9 = null;
                                        c24762.L$10 = null;
                                        c24762.L$11 = null;
                                        c24762.label = 3;
                                        eventConfig3 = eventConfig2;
                                        objBuildPayload = r10.buildPayload(analyticsState5, eventConfig3, str9, jsonElement4, c24762);
                                        if (objBuildPayload != coroutine_suspended) {
                                            str11 = str7;
                                            r13 = r10;
                                            function3 = function1;
                                            obj2 = objBuildPayload;
                                            eventConfig4 = eventConfig3;
                                            str12 = str10;
                                            analyticsState6 = analyticsState5;
                                            analyticsOnceScope3 = analyticsOnceScope2;
                                            analyticsPayload = (AnalyticsPayload) obj2;
                                            sprintAnalyticsDelegate = r13.delegate;
                                            c24762.L$0 = r13;
                                            c24762.L$1 = analyticsState6;
                                            c24762.L$2 = function3;
                                            c24762.L$3 = eventConfig4;
                                            c24762.L$4 = str12;
                                            c24762.L$5 = str4;
                                            c24762.L$6 = analyticsPayload;
                                            c24762.L$7 = null;
                                            c24762.label = 5;
                                            if (sprintAnalyticsDelegate.trackEvent(analyticsPayload, c24762) == coroutine_suspended) {
                                                analyticsPayload2 = analyticsPayload;
                                                r19 = r13;
                                                str13 = str12;
                                                if (function3 != null) {
                                                    long jCurrentTimeMillis10 = TimeUtils_androidKt.currentTimeMillis();
                                                    String componentPath7 = analyticsState6.getComponentPath();
                                                    String strName7 = analyticsState6.getEventType().name();
                                                    AnalyticsTraceEntry.Outcome outcome5 = AnalyticsTraceEntry.Outcome.EMITTED;
                                                    String emitKeyGeneration10 = analyticsState6.getEmitKeyGeneration();
                                                    String condition10 = eventConfig4.getCondition();
                                                    if (eventConfig4.getCondition() != null) {
                                                        boolBoxBoolean2 = Boxing.boxBoolean(true);
                                                    } else {
                                                        boolBoxBoolean2 = null;
                                                    }
                                                    function3.invoke(new AnalyticsTraceEntry(jCurrentTimeMillis10, componentPath7, strName7, str13, outcome5, null, 0, emitKeyGeneration10, condition10, boolBoxBoolean2, false, r19.buildPayloadSummary(analyticsPayload2), 1120, null));
                                                }
                                                mY3jR3 = r19.mutex;
                                                c24762.L$0 = r19;
                                                c24762.L$1 = str4;
                                                c24762.L$2 = mY3jR3;
                                                c24762.L$3 = null;
                                                c24762.L$4 = null;
                                                c24762.L$5 = null;
                                                c24762.L$6 = null;
                                                c24762.label = 6;
                                                if (mY3jR3.osx7Pl0E(null, c24762) != coroutine_suspended) {
                                                    mY3jR4 = mY3jR3;
                                                    str14 = str4;
                                                    r20 = r19;
                                                    r20.getOrCreateComponentState(str14).setLastFireTime(TimeUtils_androidKt.currentTimeMillis());
                                                    Unit unit5 = Unit.INSTANCE;
                                                    Object obj12 = null;
                                                    return Unit.INSTANCE;
                                                }
                                            }
                                        }
                                        r20.log("Error processing analytics state: " + e.getMessage());
                                        config = SprintSDK.INSTANCE.getConfig();
                                        if (config != null) {
                                            e.printStackTrace();
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }
                                return coroutine_suspended;
                            }
                            objectRef.element = AnalyticsTraceEntry.GateReason.THRESHOLD_NOT_MET;
                            EventConfig eventConfig11 = eventConfig;
                            analyticsOnceScope2 = analyticsOnceScope;
                            jsonElement4 = jsonElement2;
                            eventConfig2 = eventConfig11;
                            z11 = z10;
                            str7 = str5;
                            str8 = str3;
                            str9 = str2;
                            analyticsState4 = analyticsState2;
                            r17 = r15;
                            obj = null;
                            r18 = r17;
                            mY3jR.dUI84(obj);
                            if (!z11) {
                                if (function1 != null) {
                                    long jCurrentTimeMillis11 = TimeUtils_androidKt.currentTimeMillis();
                                    Object obj13 = objectRef.element;
                                    Intrinsics.checkNotNull(obj13);
                                    AnalyticsTraceEntry.GateReason gateReason6 = (AnalyticsTraceEntry.GateReason) obj13;
                                    String emitKeyGeneration11 = analyticsState4.getEmitKeyGeneration();
                                    String condition11 = eventConfig2.getCondition();
                                    if (eventConfig2.getCondition() != null) {
                                        boolBoxBoolean = Boxing.boxBoolean(true);
                                    } else {
                                        boolBoxBoolean = null;
                                    }
                                    function1.invoke(r18.traceGated(jCurrentTimeMillis11, analyticsState4, str8, gateReason6, emitKeyGeneration11, condition11, boolBoxBoolean));
                                }
                                return Unit.INSTANCE;
                            }
                            r10 = r18;
                            analyticsState5 = analyticsState4;
                            str10 = str8;
                            c24762.L$0 = r10;
                            c24762.L$1 = analyticsState5;
                            c24762.L$2 = function1;
                            c24762.L$3 = eventConfig2;
                            c24762.L$4 = str10;
                            c24762.L$5 = str4;
                            c24762.L$6 = analyticsOnceScope2;
                            c24762.L$7 = str7;
                            c24762.L$8 = null;
                            c24762.L$9 = null;
                            c24762.L$10 = null;
                            c24762.L$11 = null;
                            c24762.label = 3;
                            eventConfig3 = eventConfig2;
                            objBuildPayload = r10.buildPayload(analyticsState5, eventConfig3, str9, jsonElement4, c24762);
                            if (objBuildPayload != coroutine_suspended) {
                                str11 = str7;
                                r13 = r10;
                                function3 = function1;
                                obj2 = objBuildPayload;
                                eventConfig4 = eventConfig3;
                                str12 = str10;
                                analyticsState6 = analyticsState5;
                                analyticsOnceScope3 = analyticsOnceScope2;
                                analyticsPayload = (AnalyticsPayload) obj2;
                                sprintAnalyticsDelegate = r13.delegate;
                                c24762.L$0 = r13;
                                c24762.L$1 = analyticsState6;
                                c24762.L$2 = function3;
                                c24762.L$3 = eventConfig4;
                                c24762.L$4 = str12;
                                c24762.L$5 = str4;
                                c24762.L$6 = analyticsPayload;
                                c24762.L$7 = null;
                                c24762.label = 5;
                                if (sprintAnalyticsDelegate.trackEvent(analyticsPayload, c24762) == coroutine_suspended) {
                                    analyticsPayload2 = analyticsPayload;
                                    r19 = r13;
                                    str13 = str12;
                                    if (function3 != null) {
                                        long jCurrentTimeMillis12 = TimeUtils_androidKt.currentTimeMillis();
                                        String componentPath8 = analyticsState6.getComponentPath();
                                        String strName8 = analyticsState6.getEventType().name();
                                        AnalyticsTraceEntry.Outcome outcome6 = AnalyticsTraceEntry.Outcome.EMITTED;
                                        String emitKeyGeneration12 = analyticsState6.getEmitKeyGeneration();
                                        String condition12 = eventConfig4.getCondition();
                                        if (eventConfig4.getCondition() != null) {
                                            boolBoxBoolean2 = Boxing.boxBoolean(true);
                                        } else {
                                            boolBoxBoolean2 = null;
                                        }
                                        function3.invoke(new AnalyticsTraceEntry(jCurrentTimeMillis12, componentPath8, strName8, str13, outcome6, null, 0, emitKeyGeneration12, condition12, boolBoxBoolean2, false, r19.buildPayloadSummary(analyticsPayload2), 1120, null));
                                    }
                                    mY3jR3 = r19.mutex;
                                    c24762.L$0 = r19;
                                    c24762.L$1 = str4;
                                    c24762.L$2 = mY3jR3;
                                    c24762.L$3 = null;
                                    c24762.L$4 = null;
                                    c24762.L$5 = null;
                                    c24762.L$6 = null;
                                    c24762.label = 6;
                                    if (mY3jR3.osx7Pl0E(null, c24762) != coroutine_suspended) {
                                        mY3jR4 = mY3jR3;
                                        str14 = str4;
                                        r20 = r19;
                                        r20.getOrCreateComponentState(str14).setLastFireTime(TimeUtils_androidKt.currentTimeMillis());
                                        Unit unit6 = Unit.INSTANCE;
                                        Object obj14 = null;
                                        return Unit.INSTANCE;
                                    }
                                }
                            }
                            return coroutine_suspended;
                        } catch (Exception e15) {
                            e = e15;
                            r20 = analyticsEngine;
                        }
                        r20.log("Error processing analytics state: " + e.getMessage());
                        config = SprintSDK.INSTANCE.getConfig();
                        if (config != null) {
                            e.printStackTrace();
                        }
                        return Unit.INSTANCE;
                    case 2:
                        mY3jR = (p349lb.MY3jR) c24762.L$11;
                        objectRef = (Ref.ObjectRef) c24762.L$10;
                        str5 = (String) c24762.L$9;
                        analyticsOnceScope = (AnalyticsOnceScope) c24762.L$8;
                        str4 = (String) c24762.L$7;
                        str3 = (String) c24762.L$6;
                        eventConfig2 = (EventConfig) c24762.L$5;
                        function2 = (Function1) c24762.L$4;
                        jsonElement3 = (JsonElement) c24762.L$3;
                        z10 = false;
                        str6 = (String) c24762.L$2;
                        analyticsState3 = (AnalyticsState) c24762.L$1;
                        r12 = (AnalyticsEngine) c24762.L$0;
                        try {
                            ResultKt.throwOnFailure(obj2);
                            r12 = r12;
                            if (((Boolean) obj2).booleanValue()) {
                                String once3 = eventConfig2.getOnce();
                                String componentPath9 = analyticsState3.getComponentPath();
                                mY3jR2 = mY3jR;
                                String strName9 = analyticsState3.getEventType().name();
                                String str111 = str6;
                                StringBuilder sb4 = new StringBuilder();
                                AnalyticsOnceScope analyticsOnceScope7 = analyticsOnceScope;
                                sb4.append("SUPPRESSED by once=");
                                sb4.append(once3);
                                sb4.append(": ");
                                sb4.append(componentPath9);
                                sb4.append(" ");
                                sb4.append(strName9);
                                sb4.append(" - marker '");
                                sb4.append(str5);
                                sb4.append("'");
                                r12.log(sb4.toString());
                                objectRef.element = AnalyticsTraceEntry.GateReason.ONCE_SCOPE;
                                mY3jR = mY3jR2;
                                z11 = z10;
                                str7 = str5;
                                analyticsState4 = analyticsState3;
                                str8 = str3;
                                r18 = r12;
                                function1 = function2;
                                jsonElement4 = jsonElement3;
                                obj = null;
                                str9 = str111;
                                analyticsOnceScope2 = analyticsOnceScope7;
                            } else {
                                function1 = function2;
                                analyticsState2 = analyticsState3;
                                eventConfig = eventConfig2;
                                jsonElement2 = jsonElement3;
                                r16 = r12;
                                str2 = str6;
                                EventConfig eventConfig12 = eventConfig;
                                analyticsOnceScope2 = analyticsOnceScope;
                                jsonElement4 = jsonElement2;
                                eventConfig2 = eventConfig12;
                                str7 = str5;
                                str8 = str3;
                                str9 = str2;
                                analyticsState4 = analyticsState2;
                                r17 = r16;
                                z11 = true;
                                obj = null;
                                r18 = r17;
                            }
                            mY3jR.dUI84(obj);
                            if (!z11) {
                                if (function1 != null) {
                                    long jCurrentTimeMillis13 = TimeUtils_androidKt.currentTimeMillis();
                                    Object obj15 = objectRef.element;
                                    Intrinsics.checkNotNull(obj15);
                                    AnalyticsTraceEntry.GateReason gateReason7 = (AnalyticsTraceEntry.GateReason) obj15;
                                    String emitKeyGeneration13 = analyticsState4.getEmitKeyGeneration();
                                    String condition13 = eventConfig2.getCondition();
                                    if (eventConfig2.getCondition() != null) {
                                        boolBoxBoolean = Boxing.boxBoolean(true);
                                    } else {
                                        boolBoxBoolean = null;
                                    }
                                    function1.invoke(r18.traceGated(jCurrentTimeMillis13, analyticsState4, str8, gateReason7, emitKeyGeneration13, condition13, boolBoxBoolean));
                                }
                                return Unit.INSTANCE;
                            }
                            r10 = r18;
                            analyticsState5 = analyticsState4;
                            str10 = str8;
                            c24762.L$0 = r10;
                            c24762.L$1 = analyticsState5;
                            c24762.L$2 = function1;
                            c24762.L$3 = eventConfig2;
                            c24762.L$4 = str10;
                            c24762.L$5 = str4;
                            c24762.L$6 = analyticsOnceScope2;
                            c24762.L$7 = str7;
                            c24762.L$8 = null;
                            c24762.L$9 = null;
                            c24762.L$10 = null;
                            c24762.L$11 = null;
                            c24762.label = 3;
                            eventConfig3 = eventConfig2;
                            objBuildPayload = r10.buildPayload(analyticsState5, eventConfig3, str9, jsonElement4, c24762);
                            if (objBuildPayload != coroutine_suspended) {
                                str11 = str7;
                                r13 = r10;
                                function3 = function1;
                                obj2 = objBuildPayload;
                                eventConfig4 = eventConfig3;
                                str12 = str10;
                                analyticsState6 = analyticsState5;
                                analyticsOnceScope3 = analyticsOnceScope2;
                                analyticsPayload = (AnalyticsPayload) obj2;
                                sprintAnalyticsDelegate = r13.delegate;
                                c24762.L$0 = r13;
                                c24762.L$1 = analyticsState6;
                                c24762.L$2 = function3;
                                c24762.L$3 = eventConfig4;
                                c24762.L$4 = str12;
                                c24762.L$5 = str4;
                                c24762.L$6 = analyticsPayload;
                                c24762.L$7 = null;
                                c24762.label = 5;
                                if (sprintAnalyticsDelegate.trackEvent(analyticsPayload, c24762) == coroutine_suspended) {
                                    analyticsPayload2 = analyticsPayload;
                                    r19 = r13;
                                    str13 = str12;
                                    if (function3 != null) {
                                        long jCurrentTimeMillis14 = TimeUtils_androidKt.currentTimeMillis();
                                        String componentPath10 = analyticsState6.getComponentPath();
                                        String strName10 = analyticsState6.getEventType().name();
                                        AnalyticsTraceEntry.Outcome outcome7 = AnalyticsTraceEntry.Outcome.EMITTED;
                                        String emitKeyGeneration14 = analyticsState6.getEmitKeyGeneration();
                                        String condition14 = eventConfig4.getCondition();
                                        if (eventConfig4.getCondition() != null) {
                                            boolBoxBoolean2 = Boxing.boxBoolean(true);
                                        } else {
                                            boolBoxBoolean2 = null;
                                        }
                                        function3.invoke(new AnalyticsTraceEntry(jCurrentTimeMillis14, componentPath10, strName10, str13, outcome7, null, 0, emitKeyGeneration14, condition14, boolBoxBoolean2, false, r19.buildPayloadSummary(analyticsPayload2), 1120, null));
                                    }
                                    mY3jR3 = r19.mutex;
                                    c24762.L$0 = r19;
                                    c24762.L$1 = str4;
                                    c24762.L$2 = mY3jR3;
                                    c24762.L$3 = null;
                                    c24762.L$4 = null;
                                    c24762.L$5 = null;
                                    c24762.L$6 = null;
                                    c24762.label = 6;
                                    if (mY3jR3.osx7Pl0E(null, c24762) != coroutine_suspended) {
                                        mY3jR4 = mY3jR3;
                                        str14 = str4;
                                        r20 = r19;
                                        r20.getOrCreateComponentState(str14).setLastFireTime(TimeUtils_androidKt.currentTimeMillis());
                                        Unit unit7 = Unit.INSTANCE;
                                        Object obj16 = null;
                                        return Unit.INSTANCE;
                                    }
                                }
                            }
                            return coroutine_suspended;
                            return Unit.INSTANCE;
                        } catch (Throwable th5) {
                            th = th5;
                            mY3jR.dUI84(null);
                            throw th;
                        }
                        r20.log("Error processing analytics state: " + e.getMessage());
                        config = SprintSDK.INSTANCE.getConfig();
                        if (config != null) {
                            e.printStackTrace();
                        }
                    case 3:
                        str11 = (String) c24762.L$7;
                        analyticsOnceScope3 = (AnalyticsOnceScope) c24762.L$6;
                        String str21 = (String) c24762.L$5;
                        String str22 = (String) c24762.L$4;
                        EventConfig eventConfig13 = (EventConfig) c24762.L$3;
                        Function1<AnalyticsTraceEntry, Unit> function5 = (Function1) c24762.L$2;
                        analyticsState6 = (AnalyticsState) c24762.L$1;
                        AnalyticsEngine analyticsEngine2 = (AnalyticsEngine) c24762.L$0;
                        try {
                            ResultKt.throwOnFailure(obj2);
                            str4 = str21;
                            str12 = str22;
                            eventConfig4 = eventConfig13;
                            function3 = function5;
                            r13 = analyticsEngine2;
                            analyticsPayload = (AnalyticsPayload) obj2;
                            sprintAnalyticsDelegate = r13.delegate;
                            c24762.L$0 = r13;
                            c24762.L$1 = analyticsState6;
                            c24762.L$2 = function3;
                            c24762.L$3 = eventConfig4;
                            c24762.L$4 = str12;
                            c24762.L$5 = str4;
                            c24762.L$6 = analyticsPayload;
                            c24762.L$7 = null;
                            c24762.label = 5;
                            if (sprintAnalyticsDelegate.trackEvent(analyticsPayload, c24762) == coroutine_suspended) {
                                analyticsPayload2 = analyticsPayload;
                                r19 = r13;
                                str13 = str12;
                                if (function3 != null) {
                                    long jCurrentTimeMillis15 = TimeUtils_androidKt.currentTimeMillis();
                                    String componentPath11 = analyticsState6.getComponentPath();
                                    String strName11 = analyticsState6.getEventType().name();
                                    AnalyticsTraceEntry.Outcome outcome8 = AnalyticsTraceEntry.Outcome.EMITTED;
                                    String emitKeyGeneration15 = analyticsState6.getEmitKeyGeneration();
                                    String condition15 = eventConfig4.getCondition();
                                    if (eventConfig4.getCondition() != null) {
                                        boolBoxBoolean2 = Boxing.boxBoolean(true);
                                    } else {
                                        boolBoxBoolean2 = null;
                                    }
                                    function3.invoke(new AnalyticsTraceEntry(jCurrentTimeMillis15, componentPath11, strName11, str13, outcome8, null, 0, emitKeyGeneration15, condition15, boolBoxBoolean2, false, r19.buildPayloadSummary(analyticsPayload2), 1120, null));
                                }
                                mY3jR3 = r19.mutex;
                                c24762.L$0 = r19;
                                c24762.L$1 = str4;
                                c24762.L$2 = mY3jR3;
                                c24762.L$3 = null;
                                c24762.L$4 = null;
                                c24762.L$5 = null;
                                c24762.L$6 = null;
                                c24762.label = 6;
                                if (mY3jR3.osx7Pl0E(null, c24762) != coroutine_suspended) {
                                    mY3jR4 = mY3jR3;
                                    str14 = str4;
                                    r20 = r19;
                                    r20.getOrCreateComponentState(str14).setLastFireTime(TimeUtils_androidKt.currentTimeMillis());
                                    Unit unit8 = Unit.INSTANCE;
                                    Object obj17 = null;
                                    return Unit.INSTANCE;
                                }
                            }
                        } catch (Exception e16) {
                            e = e16;
                            r11 = analyticsEngine2;
                            if (str11 == null) {
                                throw e;
                            }
                            c24762.L$0 = r11;
                            c24762.L$1 = e;
                            c24762.L$2 = null;
                            c24762.L$3 = null;
                            c24762.L$4 = null;
                            c24762.L$5 = null;
                            c24762.L$6 = null;
                            c24762.L$7 = null;
                            c24762.L$8 = null;
                            c24762.L$9 = null;
                            c24762.L$10 = null;
                            c24762.L$11 = null;
                            c24762.label = 4;
                            if (r11.releaseOnceMarker(analyticsOnceScope3, str11, c24762) != coroutine_suspended) {
                                exc = e;
                                r14 = r11;
                                throw exc;
                            }
                            return coroutine_suspended;
                        }
                        return coroutine_suspended;
                    case 4:
                        exc = (Exception) c24762.L$1;
                        AnalyticsEngine analyticsEngine3 = (AnalyticsEngine) c24762.L$0;
                        ResultKt.throwOnFailure(obj2);
                        r14 = analyticsEngine3;
                        throw exc;
                    case 5:
                        analyticsPayload2 = (AnalyticsPayload) c24762.L$6;
                        String str23 = (String) c24762.L$5;
                        str12 = (String) c24762.L$4;
                        eventConfig4 = (EventConfig) c24762.L$3;
                        function3 = (Function1) c24762.L$2;
                        AnalyticsState analyticsState9 = (AnalyticsState) c24762.L$1;
                        AnalyticsEngine analyticsEngine4 = (AnalyticsEngine) c24762.L$0;
                        try {
                            ResultKt.throwOnFailure(obj2);
                            r19 = analyticsEngine4;
                            analyticsState6 = analyticsState9;
                            str4 = str23;
                            str13 = str12;
                            if (function3 != null) {
                                long jCurrentTimeMillis16 = TimeUtils_androidKt.currentTimeMillis();
                                String componentPath12 = analyticsState6.getComponentPath();
                                String strName12 = analyticsState6.getEventType().name();
                                AnalyticsTraceEntry.Outcome outcome9 = AnalyticsTraceEntry.Outcome.EMITTED;
                                String emitKeyGeneration16 = analyticsState6.getEmitKeyGeneration();
                                String condition16 = eventConfig4.getCondition();
                                if (eventConfig4.getCondition() != null) {
                                    boolBoxBoolean2 = Boxing.boxBoolean(true);
                                } else {
                                    boolBoxBoolean2 = null;
                                }
                                function3.invoke(new AnalyticsTraceEntry(jCurrentTimeMillis16, componentPath12, strName12, str13, outcome9, null, 0, emitKeyGeneration16, condition16, boolBoxBoolean2, false, r19.buildPayloadSummary(analyticsPayload2), 1120, null));
                            }
                            mY3jR3 = r19.mutex;
                            c24762.L$0 = r19;
                            c24762.L$1 = str4;
                            c24762.L$2 = mY3jR3;
                            c24762.L$3 = null;
                            c24762.L$4 = null;
                            c24762.L$5 = null;
                            c24762.L$6 = null;
                            c24762.label = 6;
                            if (mY3jR3.osx7Pl0E(null, c24762) != coroutine_suspended) {
                                mY3jR4 = mY3jR3;
                                str14 = str4;
                                r20 = r19;
                                r20.getOrCreateComponentState(str14).setLastFireTime(TimeUtils_androidKt.currentTimeMillis());
                                Unit unit9 = Unit.INSTANCE;
                                Object obj18 = null;
                                return Unit.INSTANCE;
                            }
                            return coroutine_suspended;
                        } catch (Exception e17) {
                            e = e17;
                            r20 = analyticsEngine4;
                            r20.log("Error processing analytics state: " + e.getMessage());
                            config = SprintSDK.INSTANCE.getConfig();
                            if (config != null) {
                                e.printStackTrace();
                            }
                        }
                        break;
                    case 6:
                        mY3jR4 = (p349lb.MY3jR) c24762.L$2;
                        str14 = (String) c24762.L$1;
                        AnalyticsEngine analyticsEngine5 = (AnalyticsEngine) c24762.L$0;
                        try {
                            ResultKt.throwOnFailure(obj2);
                            r20 = analyticsEngine5;
                            r20.getOrCreateComponentState(str14).setLastFireTime(TimeUtils_androidKt.currentTimeMillis());
                            Unit unit10 = Unit.INSTANCE;
                            Object obj19 = null;
                        } catch (Exception e18) {
                            e = e18;
                            r20 = analyticsEngine5;
                            r20.log("Error processing analytics state: " + e.getMessage());
                            config = SprintSDK.INSTANCE.getConfig();
                            if (config != null) {
                                e.printStackTrace();
                            }
                        }
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Exception e19) {
                e = e19;
            }
        } catch (Exception e20) {
            e = e20;
        }
    }

    public final String resolveEmitKey(AnalyticsConfig config, final BindsValue bindValue) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(bindValue, "bindValue");
        String strBuildEmitKeyGeneration$sprint_sdk_release = AnalyticsEmitter.INSTANCE.buildEmitKeyGeneration$sprint_sdk_release(config.getEmitKey(), new Function1() { // from class: com.paytm.sprint.sdk.analytics.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AnalyticsEngine.resolveEmitKey$lambda$9(bindValue, this, (String) obj);
            }
        });
        if (strBuildEmitKeyGeneration$sprint_sdk_release == null) {
            return null;
        }
        log("emitKey generation: '" + strBuildEmitKeyGeneration$sprint_sdk_release + "' (from " + config.getEmitKey() + ")");
        return strBuildEmitKeyGeneration$sprint_sdk_release;
    }

    public /* synthetic */ AnalyticsEngine(SprintAnalyticsDelegate sprintAnalyticsDelegate, StateProvider stateProvider, QLaNltKD qLaNltKD, Function0 function0, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(sprintAnalyticsDelegate, stateProvider, qLaNltKD, (i10 & 8) != 0 ? new Function0() { // from class: com.paytm.sprint.sdk.analytics.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(AnalyticsEngine._init_$lambda$0());
            }
        } : function0, (i10 & 16) != 0 ? null : function1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility only")
    public /* synthetic */ AnalyticsEngine(SprintAnalyticsDelegate delegate, StateProvider stateProvider, QLaNltKD coroutineScope) {
        this(delegate, stateProvider, coroutineScope, new Function0() { // from class: com.paytm.sprint.sdk.analytics.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(AnalyticsEngine._init_$lambda$1());
            }
        }, null);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(stateProvider, "stateProvider");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
    }
}
