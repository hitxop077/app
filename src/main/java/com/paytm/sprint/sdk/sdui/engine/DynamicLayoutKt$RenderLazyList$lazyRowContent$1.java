package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.SprintScreenStateHolder;
import com.paytm.sprint.sdk.analytics.AnalyticsEngine;
import com.paytm.sprint.sdk.sdui.actions.Action;
import com.paytm.sprint.sdk.sdui.actions.ActionDispatcher;
import com.paytm.sprint.sdk.sdui.actions.ActionEvent;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class DynamicLayoutKt$RenderLazyList$lazyRowContent$1 implements Function3<fxz8mb.GU39Hcg, androidx.compose.runtime.SFMiYa, Integer, Unit> {
    final /* synthetic */ ActionDispatcher $actionDispatcher;
    final /* synthetic */ AnalyticsEngine $analyticsEngine;
    final /* synthetic */ BindsValue $bindValue;
    final /* synthetic */ LayoutComponent.LazyList $component;
    final /* synthetic */ String $componentPath;
    final /* synthetic */ kotlinx.coroutines.QLaNltKD $coroutineScope;
    final /* synthetic */ boolean $hasItemClick;
    final /* synthetic */ boolean $hasItemLongPress;
    final /* synthetic */ androidx.compose.runtime.QwG7ExJ $items$delegate;
    final /* synthetic */ androidx.compose.runtime.QwG7ExJ $keptOriginalIndices$delegate;
    final /* synthetic */ Map<ActionEvent, List<Action>> $listEventActions;
    final /* synthetic */ androidx.compose.foundation.lazy.PGzD6265 $listState;
    final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
    final /* synthetic */ Function1<String, Unit> $onClickHandler;
    final /* synthetic */ androidx.compose.runtime.QwG7ExJ $paginationLoading$delegate;
    final /* synthetic */ float $spacing;
    final /* synthetic */ SprintScreenStateHolder $stateHolder;

    /* JADX WARN: Multi-variable type inference failed */
    public DynamicLayoutKt$RenderLazyList$lazyRowContent$1(androidx.compose.ui.JQAVH jqavh, androidx.compose.foundation.lazy.PGzD6265 pGzD6265, float f10, androidx.compose.runtime.QwG7ExJ qwG7ExJ, LayoutComponent.LazyList lazyList, BindsValue bindsValue, androidx.compose.runtime.QwG7ExJ qwG7ExJ2, boolean z10, boolean z11, Map<ActionEvent, ? extends List<? extends Action>> map, Function1<? super String, Unit> function1, ActionDispatcher actionDispatcher, kotlinx.coroutines.QLaNltKD qLaNltKD, String str, SprintScreenStateHolder sprintScreenStateHolder, AnalyticsEngine analyticsEngine, androidx.compose.runtime.QwG7ExJ qwG7ExJ3) {
        this.$modifier = jqavh;
        this.$listState = pGzD6265;
        this.$spacing = f10;
        this.$items$delegate = qwG7ExJ;
        this.$component = lazyList;
        this.$bindValue = bindsValue;
        this.$keptOriginalIndices$delegate = qwG7ExJ2;
        this.$hasItemClick = z10;
        this.$hasItemLongPress = z11;
        this.$listEventActions = map;
        this.$onClickHandler = function1;
        this.$actionDispatcher = actionDispatcher;
        this.$coroutineScope = qLaNltKD;
        this.$componentPath = str;
        this.$stateHolder = sprintScreenStateHolder;
        this.$analyticsEngine = analyticsEngine;
        this.$paginationLoading$delegate = qwG7ExJ3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke_rCkNIVA$lambda$3$lambda$2(final LayoutComponent.LazyList lazyList, final androidx.compose.runtime.QwG7ExJ qwG7ExJ, final BindsValue bindsValue, final fxz8mb.GU39Hcg gU39Hcg, final androidx.compose.foundation.lazy.PGzD6265 pGzD6265, final boolean z10, final boolean z11, final Map map, final Function1 function1, final ActionDispatcher actionDispatcher, final kotlinx.coroutines.QLaNltKD qLaNltKD, final String str, final SprintScreenStateHolder sprintScreenStateHolder, final AnalyticsEngine analyticsEngine, final androidx.compose.runtime.QwG7ExJ qwG7ExJ2, androidx.compose.runtime.QwG7ExJ qwG7ExJ3, androidx.compose.foundation.lazy.LksRT6 LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        LazyRow.rjljd6i(DynamicLayoutKt.RenderLazyList$lambda$332(qwG7ExJ).size(), new Function1() { // from class: com.paytm.sprint.sdk.sdui.engine.IstGFG
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DynamicLayoutKt$RenderLazyList$lazyRowContent$1.invoke_rCkNIVA$lambda$3$lambda$2$lambda$0(qwG7ExJ, ((Integer) obj).intValue());
            }
        }, new Function1() { // from class: com.paytm.sprint.sdk.sdui.engine.UUkLID
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DynamicLayoutKt$RenderLazyList$lazyRowContent$1.invoke_rCkNIVA$lambda$3$lambda$2$lambda$1(lazyList, bindsValue, qwG7ExJ, ((Integer) obj).intValue());
            }
        }, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(980857124, true, new Function4<androidx.compose.foundation.lazy.RFQ3AA8, Integer, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderLazyList$lazyRowContent$1$1$1$3
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.lazy.RFQ3AA8 rfq3aa8, Integer num, androidx.compose.runtime.SFMiYa sFMiYa, Integer num2) {
                invoke(rfq3aa8, num.intValue(), sFMiYa, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(final androidx.compose.foundation.lazy.RFQ3AA8 items, final int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
                int i12;
                Intrinsics.checkNotNullParameter(items, "$this$items");
                if ((i11 & 6) == 0) {
                    i12 = i11 | (sFMiYa.mTWLV(items) ? 4 : 2);
                } else {
                    i12 = i11;
                }
                if ((i11 & 48) == 0) {
                    i12 |= sFMiYa.n84TFkA9(i10) ? 32 : 16;
                }
                if ((i12 & 147) == 146 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(980857124, i12, -1, "com.paytm.sprint.sdk.sdui.engine.RenderLazyList.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DynamicLayout.kt:3966)");
                }
                final JsonElement jsonElement = (JsonElement) DynamicLayoutKt.RenderLazyList$lambda$332(qwG7ExJ).get(i10);
                final LayoutComponent layoutComponent = (LayoutComponent) DynamicLayoutKt.resolveMultiTemplateItem(lazyList.getItemTemplates(), lazyList.getItemTypeKey(), lazyList.getItemTypeExpr(), lazyList.getItemTemplate(), jsonElement, bindsValue).component1();
                if (layoutComponent != null) {
                    fxz8mb.GU39Hcg gU39Hcg2 = gU39Hcg;
                    androidx.compose.ui.JQAVH jqavhSMxPLer = gU39Hcg2 != null ? androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, gU39Hcg2.rJCQt16()) : androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.foundation.lazy.PGzD6265 pGzD6266 = pGzD6265;
                    int i13 = i12;
                    final LayoutComponent.LazyList lazyList2 = lazyList;
                    final BindsValue bindsValue2 = bindsValue;
                    final boolean z12 = z10;
                    final boolean z13 = z11;
                    final Map<ActionEvent, List<Action>> map2 = map;
                    final Function1<String, Unit> function2 = function1;
                    final ActionDispatcher actionDispatcher2 = actionDispatcher;
                    final kotlinx.coroutines.QLaNltKD qLaNltKD2 = qLaNltKD;
                    final String str2 = str;
                    final SprintScreenStateHolder sprintScreenStateHolder2 = sprintScreenStateHolder;
                    final AnalyticsEngine analyticsEngine2 = analyticsEngine;
                    final androidx.compose.runtime.QwG7ExJ qwG7ExJ4 = qwG7ExJ2;
                    final androidx.compose.runtime.QwG7ExJ qwG7ExJ5 = qwG7ExJ;
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                    int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhSMxPLer);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
                    Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
                    if (sFMiYa.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYa.rjljd6i();
                    if (sFMiYa.eImdmIyv()) {
                        sFMiYa.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYa.ivfTYNl();
                    }
                    androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
                    Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    DynamicLayoutKt.LazyListItemVisibilityScope(pGzD6266, i10, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1259997971, true, new Function2<androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderLazyList$lazyRowContent$1$1$1$3$1$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa2, int i14) {
                            if ((i14 & 3) == 2 && sFMiYa2.aXYSYCVY()) {
                                sFMiYa2.qLLw0g();
                                return;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1259997971, i14, -1, "com.paytm.sprint.sdk.sdui.engine.RenderLazyList.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DynamicLayout.kt:3979)");
                            }
                            List listRenderLazyList$lambda$328 = DynamicLayoutKt.RenderLazyList$lambda$328(qwG7ExJ4);
                            int i15 = i10;
                            DynamicLayoutKt.RenderLazyListItemBody(layoutComponent, jsonElement, i10, DynamicLayoutKt.RenderLazyList$lambda$332(qwG7ExJ5).size(), bindsValue2, lazyList2, lazyList2.getItems(), z12, z13, map2, function2, actionDispatcher2, qLaNltKD2, str2, sprintScreenStateHolder2, analyticsEngine2, DynamicLayoutKt.buildLazyFillModifier(items, layoutComponent.getModifier()), ((Number) ((i15 < 0 || i15 >= listRenderLazyList$lambda$328.size()) ? Integer.valueOf(i15) : listRenderLazyList$lambda$328.get(i15))).intValue(), sFMiYa2, 0, 0, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYa, 54), sFMiYa, (i13 & 112) | 384);
                    sFMiYa.dUI84();
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }));
        boolean zRenderLazyList$lambda$364 = DynamicLayoutKt.RenderLazyList$lambda$364(qwG7ExJ3);
        LayoutComponent.PaginationConfig pagination = lazyList.getPagination();
        DynamicLayoutKt.sprintPaginationFooter(LazyRow, zRenderLazyList$lambda$364, pagination != null ? pagination.getLoadingFooter() : null, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(548359053, true, new Function3<LayoutComponent, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderLazyList$lazyRowContent$1$1$1$4
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(LayoutComponent layoutComponent, androidx.compose.runtime.SFMiYa sFMiYa, Integer num) {
                invoke(layoutComponent, sFMiYa, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LayoutComponent footer, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                int i11;
                Intrinsics.checkNotNullParameter(footer, "footer");
                if ((i10 & 6) == 0) {
                    i11 = (sFMiYa.mTWLV(footer) ? 4 : 2) | i10;
                } else {
                    i11 = i10;
                }
                if ((i11 & 19) == 18 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(548359053, i11, -1, "com.paytm.sprint.sdk.sdui.engine.RenderLazyList.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DynamicLayout.kt:4004)");
                }
                int i12 = i11;
                DynamicLayoutKt.RenderComponent(footer, bindsValue, function1, actionDispatcher, qLaNltKD, androidx.compose.ui.JQAVH.eszJ2B0a, str + "/lazyList/footer", sprintScreenStateHolder, analyticsEngine, sFMiYa, (i12 & 14) | 196608, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object invoke_rCkNIVA$lambda$3$lambda$2$lambda$0(androidx.compose.runtime.QwG7ExJ qwG7ExJ, int i10) {
        String string;
        JsonElement jsonElement;
        Object orNull = CollectionsKt.getOrNull(DynamicLayoutKt.RenderLazyList$lambda$332(qwG7ExJ), i10);
        JsonObject jsonObject = orNull instanceof JsonObject ? (JsonObject) orNull : null;
        if (jsonObject == null || (jsonElement = (JsonElement) jsonObject.get("id")) == null || (string = jsonElement.toString()) == null) {
            string = "";
        }
        return i10 + "_" + string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object invoke_rCkNIVA$lambda$3$lambda$2$lambda$1(LayoutComponent.LazyList lazyList, BindsValue bindsValue, androidx.compose.runtime.QwG7ExJ qwG7ExJ, int i10) {
        return DynamicLayoutKt.resolveMultiTemplateItem(lazyList.getItemTemplates(), lazyList.getItemTypeKey(), lazyList.getItemTypeExpr(), lazyList.getItemTemplate(), (JsonElement) DynamicLayoutKt.RenderLazyList$lambda$332(qwG7ExJ).get(i10), bindsValue).getSecond();
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(fxz8mb.GU39Hcg gU39Hcg, androidx.compose.runtime.SFMiYa sFMiYa, Integer num) {
        m370invokerCkNIVA(gU39Hcg, sFMiYa, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke-rCkNIVA, reason: not valid java name */
    public final void m370invokerCkNIVA(final fxz8mb.GU39Hcg gU39Hcg, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        int i11;
        Object obj;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        if ((i10 & 6) == 0) {
            i11 = i10 | (sFMiYa.mTWLV(gU39Hcg) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i11 & 19) == 18 && sFMiYa.aXYSYCVY()) {
            sFMiYa.qLLw0g();
            return;
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1969027311, i11, -1, "com.paytm.sprint.sdk.sdui.engine.RenderLazyList.<anonymous> (DynamicLayout.kt:3944)");
        }
        androidx.compose.ui.JQAVH jqavh = gU39Hcg != null ? androidx.compose.ui.JQAVH.eszJ2B0a : this.$modifier;
        androidx.compose.foundation.lazy.PGzD6265 pGzD6265 = this.$listState;
        androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bYxejkub = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.yxejkub(this.$spacing);
        sFMiYa.rJCQt16(245886640);
        boolean zMTWLV = ((i11 & 14) == 4) | sFMiYa.mTWLV(this.$items$delegate) | sFMiYa.mTWLV(this.$component) | sFMiYa.aNB31q(this.$bindValue) | sFMiYa.mTWLV(this.$listState) | sFMiYa.mTWLV(this.$keptOriginalIndices$delegate) | sFMiYa.rtsRj(this.$hasItemClick) | sFMiYa.rtsRj(this.$hasItemLongPress) | sFMiYa.aNB31q(this.$listEventActions) | sFMiYa.mTWLV(this.$onClickHandler) | sFMiYa.aNB31q(this.$actionDispatcher) | sFMiYa.aNB31q(this.$coroutineScope) | sFMiYa.mTWLV(this.$componentPath) | sFMiYa.aNB31q(this.$stateHolder) | sFMiYa.aNB31q(this.$analyticsEngine) | sFMiYa.mTWLV(this.$paginationLoading$delegate);
        final LayoutComponent.LazyList lazyList = this.$component;
        final androidx.compose.runtime.QwG7ExJ qwG7ExJ = this.$items$delegate;
        final BindsValue bindsValue = this.$bindValue;
        final androidx.compose.foundation.lazy.PGzD6265 pGzD6266 = this.$listState;
        final boolean z10 = this.$hasItemClick;
        final boolean z11 = this.$hasItemLongPress;
        final Map<ActionEvent, List<Action>> map = this.$listEventActions;
        final Function1<String, Unit> function1 = this.$onClickHandler;
        final ActionDispatcher actionDispatcher = this.$actionDispatcher;
        final kotlinx.coroutines.QLaNltKD qLaNltKD = this.$coroutineScope;
        final String str = this.$componentPath;
        final SprintScreenStateHolder sprintScreenStateHolder = this.$stateHolder;
        final AnalyticsEngine analyticsEngine = this.$analyticsEngine;
        final androidx.compose.runtime.QwG7ExJ qwG7ExJ2 = this.$keptOriginalIndices$delegate;
        final androidx.compose.runtime.QwG7ExJ qwG7ExJ3 = this.$paginationLoading$delegate;
        Object objSgXstV = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            sFMiYa2 = sFMiYa;
            obj = new Function1() { // from class: com.paytm.sprint.sdk.sdui.engine.BlcPEwBI
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return DynamicLayoutKt$RenderLazyList$lazyRowContent$1.invoke_rCkNIVA$lambda$3$lambda$2(lazyList, qwG7ExJ, bindsValue, gU39Hcg, pGzD6266, z10, z11, map, function1, actionDispatcher, qLaNltKD, str, sprintScreenStateHolder, analyticsEngine, qwG7ExJ2, qwG7ExJ3, (androidx.compose.foundation.lazy.LksRT6) obj2);
                }
            };
            sFMiYa2.z3luKc(obj);
        } else {
            obj = objSgXstV;
            sFMiYa2 = sFMiYa;
        }
        sFMiYa2.uYRSwDm();
        androidx.compose.foundation.lazy.AAnYcst.aXYSYCVY(jqavh, pGzD6265, null, false, xbU7bYxejkub, null, null, false, (Function1) obj, sFMiYa2, 0, 236);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
    }
}
