package com.paytm.sprint.sdk;

import com.paytm.sprint.sdk.sdui.actions.Action;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00042\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0019\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020#0\"¢\u0006\u0004\b$\u0010%J\u001c\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\"H\u0086@¢\u0006\u0004\b&\u0010'J$\u0010)\u001a\u00020\n2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020#0\"H\u0086@¢\u0006\u0004\b)\u0010*J$\u0010,\u001a\u00020\n2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\"H\u0086@¢\u0006\u0004\b,\u0010*J\r\u0010-\u001a\u00020\n¢\u0006\u0004\b-\u0010\u0003J\u0015\u0010.\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b.\u0010\u001dJ\u001d\u00100\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u0004¢\u0006\u0004\b0\u00101J\u0018\u00104\u001a\u00020\n2\u0006\u00103\u001a\u000202H\u0086@¢\u0006\u0004\b4\u00105R \u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R \u00109\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00108R \u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00108R \u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0010068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00108R \u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0013068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00108R,\u0010=\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u0018068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00108R\u0018\u0010>\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006@"}, d2 = {"Lcom/paytm/sprint/sdk/SprintScreenStateHolder;", "", "<init>", "()V", "", "componentId", "Landroidx/compose/foundation/lazy/PGzD6265;", "state", "", "isVertical", "", "registerScrollState", "(Ljava/lang/String;Landroidx/compose/foundation/lazy/PGzD6265;Z)V", "Landroidx/compose/foundation/lazy/grid/AfGFIA;", "registerGridState", "(Ljava/lang/String;Landroidx/compose/foundation/lazy/grid/AfGFIA;)V", "Landroidx/compose/foundation/CPitRVD;", "registerColumnScrollState", "(Ljava/lang/String;Landroidx/compose/foundation/CPitRVD;)V", "Landroidx/compose/ui/focus/LksRT6;", "requester", "registerFocusRequester", "(Ljava/lang/String;Landroidx/compose/ui/focus/LksRT6;)V", "stateKey", "Lkotlin/Function1;", "notify", "registerOnChangeNotifier", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "unregisterOnChangeNotifier", "(Ljava/lang/String;)V", "Lfxz8mb/LNd998w;", "d", "setDensity", "(Lfxz8mb/LNd998w;)V", "", "", "captureScrollPositions", "()Ljava/util/Map;", "captureFocusStates", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "positions", "restoreScrollPositions", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "focusStates", "restoreFocusStates", "clear", "requestFocus", "currentValue", "fireOnChange", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/paytm/sprint/sdk/sdui/actions/Action$ScrollTo;", "action", "scrollTo", "(Lcom/paytm/sprint/sdk/sdui/actions/Action$ScrollTo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "scrollStates", "Ljava/util/Map;", "scrollStateOrientations", "gridStates", "columnScrollStates", "focusRequesters", "onChangeNotifiers", "density", "Lfxz8mb/LNd998w;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SprintScreenStateHolder {
    public static final int $stable = 8;
    private fxz8mb.LNd998w density;
    private final Map<String, androidx.compose.foundation.lazy.PGzD6265> scrollStates = new LinkedHashMap();
    private final Map<String, Boolean> scrollStateOrientations = new LinkedHashMap();
    private final Map<String, androidx.compose.foundation.lazy.grid.AfGFIA> gridStates = new LinkedHashMap();
    private final Map<String, androidx.compose.foundation.CPitRVD> columnScrollStates = new LinkedHashMap();
    private final Map<String, androidx.compose.ui.focus.LksRT6> focusRequesters = new LinkedHashMap();
    private final Map<String, Function1<String, Unit>> onChangeNotifiers = new LinkedHashMap();

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.SprintScreenStateHolder$restoreScrollPositions$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenStateHolder", f = "SprintScreenStateHolder.kt", i = {0, 0, 0, 1}, l = {82, 87}, m = "restoreScrollPositions", n = {"this", "id", "index", "this"}, s = {"L$0", "L$2", "I$0", "L$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SprintScreenStateHolder.this.restoreScrollPositions(null, this);
        }
    }

    public static /* synthetic */ void registerScrollState$default(SprintScreenStateHolder sprintScreenStateHolder, String str, androidx.compose.foundation.lazy.PGzD6265 pGzD6265, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        sprintScreenStateHolder.registerScrollState(str, pGzD6265, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float scrollTo$lambda$6(SprintScreenStateHolder sprintScreenStateHolder, Float f10) {
        if (f10 == null) {
            return 0.0f;
        }
        float fFloatValue = f10.floatValue();
        fxz8mb.LNd998w lNd998w = sprintScreenStateHolder.density;
        return fFloatValue * (lNd998w != null ? lNd998w.getDensity() : 1.0f);
    }

    public final Object captureFocusStates(Continuation<? super Map<String, Boolean>> continuation) {
        return MapsKt.emptyMap();
    }

    public final Map<String, Integer> captureScrollPositions() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, androidx.compose.foundation.lazy.PGzD6265> entry : this.scrollStates.entrySet()) {
            String key = entry.getKey();
            androidx.compose.foundation.lazy.PGzD6265 value = entry.getValue();
            if (value.c1pvtY().dUI84() > 0) {
                linkedHashMap.put(key, Integer.valueOf(value.rtsRj()));
            }
        }
        for (Map.Entry<String, androidx.compose.foundation.lazy.grid.AfGFIA> entry2 : this.gridStates.entrySet()) {
            String key2 = entry2.getKey();
            androidx.compose.foundation.lazy.grid.AfGFIA value2 = entry2.getValue();
            if (value2.bsO5Vo().dUI84() > 0) {
                linkedHashMap.put(key2, Integer.valueOf(value2.jAM6dcNA()));
            }
        }
        return linkedHashMap;
    }

    public final void clear() {
        this.scrollStates.clear();
        this.scrollStateOrientations.clear();
        this.gridStates.clear();
        this.columnScrollStates.clear();
        this.focusRequesters.clear();
        this.onChangeNotifiers.clear();
    }

    public final void fireOnChange(String stateKey, String currentValue) {
        Intrinsics.checkNotNullParameter(stateKey, "stateKey");
        Intrinsics.checkNotNullParameter(currentValue, "currentValue");
        Function1<String, Unit> function1 = this.onChangeNotifiers.get(stateKey);
        if (function1 != null) {
            function1.invoke(currentValue);
        }
    }

    public final void registerColumnScrollState(String componentId, androidx.compose.foundation.CPitRVD state) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(state, "state");
        this.columnScrollStates.put(componentId, state);
    }

    public final void registerFocusRequester(String componentId, androidx.compose.ui.focus.LksRT6 requester) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(requester, "requester");
        this.focusRequesters.put(componentId, requester);
    }

    public final void registerGridState(String componentId, androidx.compose.foundation.lazy.grid.AfGFIA state) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(state, "state");
        this.gridStates.put(componentId, state);
    }

    public final void registerOnChangeNotifier(String stateKey, Function1<? super String, Unit> notify) {
        Intrinsics.checkNotNullParameter(stateKey, "stateKey");
        Intrinsics.checkNotNullParameter(notify, "notify");
        this.onChangeNotifiers.put(stateKey, notify);
    }

    public final void registerScrollState(String componentId, androidx.compose.foundation.lazy.PGzD6265 state, boolean isVertical) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(state, "state");
        this.scrollStates.put(componentId, state);
        this.scrollStateOrientations.put(componentId, Boolean.valueOf(isVertical));
    }

    public final void requestFocus(String componentId) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        androidx.compose.ui.focus.LksRT6 lksRT6 = this.focusRequesters.get(componentId);
        if (lksRT6 == null) {
            return;
        }
        lksRT6.dUI84();
    }

    public final Object restoreFocusStates(Map<String, Boolean> map, Continuation<? super Unit> continuation) {
        androidx.compose.ui.focus.LksRT6 lksRT6;
        for (Map.Entry<String, Boolean> entry : map.entrySet()) {
            String key = entry.getKey();
            if (entry.getValue().booleanValue() && (lksRT6 = this.focusRequesters.get(key)) != null) {
                lksRT6.dUI84();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0062  */
    /* JADX WARN: Code duplicated, block: B:21:0x0083 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:31:0x00b9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00b7 -> B:39:0x00da). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00b9 -> B:39:0x00da). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00c3 -> B:39:0x00da). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00d8 -> B:38:0x00d9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object restoreScrollPositions(java.util.Map<java.lang.String, java.lang.Integer> r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            Method dump skipped, instruction units count: 223
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.SprintScreenStateHolder.restoreScrollPositions(java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object scrollTo(Action.ScrollTo scrollTo, Continuation<? super Unit> continuation) {
        Object objELbhX59K;
        Object objELbhX59K2;
        String target = scrollTo.getTarget();
        Function1 function1 = new Function1() { // from class: com.paytm.sprint.sdk.FtzTzIH2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Float.valueOf(SprintScreenStateHolder.scrollTo$lambda$6(this.njNibPNp, (Float) obj));
            }
        };
        androidx.compose.foundation.CPitRVD cPitRVD = this.columnScrollStates.get(target);
        int iUYRSwDm = 0;
        if (cPitRVD != null) {
            if (scrollTo.getIndex() == null) {
                if (scrollTo.getDx() != null || scrollTo.getDy() != null) {
                    float fFloatValue = ((Number) function1.invoke(scrollTo.getDy())).floatValue();
                    if (fFloatValue != 0.0f) {
                        if (scrollTo.getAnimate()) {
                            Object objAnimateScrollBy = SprintScreenStateHolderKt.animateScrollBy(cPitRVD, fFloatValue, continuation);
                            if (objAnimateScrollBy == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                return objAnimateScrollBy;
                            }
                            Unit unit = Unit.INSTANCE;
                        } else {
                            Object objELbhX59K3 = androidx.compose.foundation.gestures.EY5bX.eLbhX59K(cPitRVD, fFloatValue, continuation);
                            if (objELbhX59K3 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                return objELbhX59K3;
                            }
                        }
                    }
                } else if (scrollTo.getDirection() != null) {
                    String lowerCase = scrollTo.getDirection().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (!Intrinsics.areEqual(lowerCase, SFConstants.TOP)) {
                        if (!Intrinsics.areEqual(lowerCase, "bottom")) {
                            return Unit.INSTANCE;
                        }
                        iUYRSwDm = cPitRVD.uYRSwDm();
                    }
                    int i10 = iUYRSwDm;
                    if (scrollTo.getAnimate()) {
                        Object objQ1ORKN = androidx.compose.foundation.CPitRVD.q1ORKN(cPitRVD, i10, null, continuation, 2, null);
                        if (objQ1ORKN == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return objQ1ORKN;
                        }
                        Unit unit2 = Unit.INSTANCE;
                    } else {
                        Object objMTWLV = cPitRVD.mTWLV(i10, continuation);
                        if (objMTWLV == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return objMTWLV;
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }
        androidx.compose.foundation.lazy.PGzD6265 pGzD6265 = this.scrollStates.get(target);
        if (pGzD6265 == null) {
            androidx.compose.foundation.lazy.grid.AfGFIA afGFIA = this.gridStates.get(target);
            if (afGFIA == null) {
                return Unit.INSTANCE;
            }
            if (scrollTo.getIndex() != null) {
                int iDUI84 = afGFIA.bsO5Vo().dUI84();
                if (iDUI84 <= 0) {
                    return Unit.INSTANCE;
                }
                int iCoerceIn = RangesKt.coerceIn(scrollTo.getIndex().intValue(), 0, iDUI84 - 1);
                int iFloatValue = (int) ((Number) function1.invoke(scrollTo.getOffset())).floatValue();
                if (scrollTo.getAnimate()) {
                    Object objQLLw0g = afGFIA.qLLw0g(iCoerceIn, iFloatValue, continuation);
                    if (objQLLw0g == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return objQLLw0g;
                    }
                } else {
                    Object objCeTXybVl = afGFIA.ceTXybVl(iCoerceIn, iFloatValue, continuation);
                    if (objCeTXybVl == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return objCeTXybVl;
                    }
                }
            } else if (scrollTo.getDx() != null || scrollTo.getDy() != null) {
                float fFloatValue2 = ((Number) function1.invoke(scrollTo.getDy())).floatValue();
                if (fFloatValue2 != 0.0f && (objELbhX59K = androidx.compose.foundation.gestures.EY5bX.eLbhX59K(afGFIA, fFloatValue2, continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objELbhX59K;
                }
            } else if (scrollTo.getDirection() != null) {
                int iDUI85 = afGFIA.bsO5Vo().dUI84();
                if (iDUI85 <= 0) {
                    return Unit.INSTANCE;
                }
                String lowerCase2 = scrollTo.getDirection().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (!Intrinsics.areEqual(lowerCase2, SFConstants.TOP)) {
                    if (!Intrinsics.areEqual(lowerCase2, "bottom")) {
                        return Unit.INSTANCE;
                    }
                    iUYRSwDm = iDUI85 - 1;
                }
                int i11 = iUYRSwDm;
                if (scrollTo.getAnimate()) {
                    Object objQ1ORKN2 = androidx.compose.foundation.lazy.grid.AfGFIA.q1ORKN(afGFIA, i11, 0, continuation, 2, null);
                    if (objQ1ORKN2 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return objQ1ORKN2;
                    }
                } else {
                    Object objD3penA = androidx.compose.foundation.lazy.grid.AfGFIA.d3penA(afGFIA, i11, 0, continuation, 2, null);
                    if (objD3penA == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return objD3penA;
                    }
                }
            }
            return Unit.INSTANCE;
        }
        Boolean bool = this.scrollStateOrientations.get(target);
        boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
        if (scrollTo.getIndex() != null) {
            int iDUI86 = pGzD6265.c1pvtY().dUI84();
            if (iDUI86 <= 0) {
                return Unit.INSTANCE;
            }
            int iCoerceIn2 = RangesKt.coerceIn(scrollTo.getIndex().intValue(), 0, iDUI86 - 1);
            int iFloatValue2 = (int) ((Number) function1.invoke(scrollTo.getOffset())).floatValue();
            if (scrollTo.getAnimate()) {
                Object objQ1ORKN3 = pGzD6265.q1ORKN(iCoerceIn2, iFloatValue2, continuation);
                if (objQ1ORKN3 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objQ1ORKN3;
                }
            } else {
                Object objF4bPf = pGzD6265.f4bPf(iCoerceIn2, iFloatValue2, continuation);
                if (objF4bPf == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objF4bPf;
                }
            }
        } else if (scrollTo.getDx() != null || scrollTo.getDy() != null) {
            float fFloatValue3 = ((Number) function1.invoke(zBooleanValue ? scrollTo.getDy() : scrollTo.getDx())).floatValue();
            if (fFloatValue3 != 0.0f && (objELbhX59K2 = androidx.compose.foundation.gestures.EY5bX.eLbhX59K(pGzD6265, fFloatValue3, continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objELbhX59K2;
            }
        } else if (scrollTo.getDirection() != null) {
            String lowerCase3 = scrollTo.getDirection().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
            int iDUI87 = pGzD6265.c1pvtY().dUI84();
            if (iDUI87 <= 0) {
                return Unit.INSTANCE;
            }
            if (!zBooleanValue || !Intrinsics.areEqual(lowerCase3, SFConstants.TOP)) {
                if (zBooleanValue && Intrinsics.areEqual(lowerCase3, "bottom")) {
                    iUYRSwDm = iDUI87 - 1;
                } else if (zBooleanValue || !Intrinsics.areEqual(lowerCase3, SFConstants.LEFT)) {
                    if (zBooleanValue || !Intrinsics.areEqual(lowerCase3, SFConstants.RIGHT)) {
                        return Unit.INSTANCE;
                    }
                    iUYRSwDm = iDUI87 - 1;
                }
            }
            int i12 = iUYRSwDm;
            if (scrollTo.getAnimate()) {
                Object objUTIfLNK0 = androidx.compose.foundation.lazy.PGzD6265.uTIfLNK0(pGzD6265, i12, 0, continuation, 2, null);
                if (objUTIfLNK0 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objUTIfLNK0;
                }
            } else {
                Object objMyMyVU = androidx.compose.foundation.lazy.PGzD6265.myMyVU(pGzD6265, i12, 0, continuation, 2, null);
                if (objMyMyVU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objMyMyVU;
                }
            }
        }
        return Unit.INSTANCE;
    }

    public final void setDensity(fxz8mb.LNd998w d10) {
        Intrinsics.checkNotNullParameter(d10, "d");
        this.density = d10;
    }

    public final void unregisterOnChangeNotifier(String stateKey) {
        Intrinsics.checkNotNullParameter(stateKey, "stateKey");
        this.onChangeNotifiers.remove(stateKey);
    }
}
