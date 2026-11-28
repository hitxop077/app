package com.paytm.sprint.sdk.sdui.render;

import com.paytm.sprint.sdk.sdui.engine.ComponentModifier;
import com.paytm.sprint.sdk.sdui.engine.LayoutComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0001\u001a\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0002\u001a(\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\n\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\nH\u0002\u001a\n\u0010\u000e\u001a\u00020\r*\u00020\u0002\u001a\u0010\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\n*\u00020\r\u001a\u0012\u0010\u0010\u001a\u00020\r*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0001¨\u0006\u0011"}, d2 = {"stableIdForPath", "", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "path", "childWeight", "", "modifier", "Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "computeWeighted", "Lkotlin/Pair;", "", "", "childrenIr", "Lcom/paytm/sprint/sdk/sdui/render/UiRenderNode;", "toUiRenderRoot", "directChildren", "toUiRenderNode", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UiRenderMapperKt {
    private static final float childWeight(ComponentModifier componentModifier) {
        Float weight;
        if (componentModifier != null && (weight = componentModifier.getWeight()) != null) {
            float fFloatValue = weight.floatValue();
            if (fFloatValue > 0.0f) {
                return fFloatValue;
            }
        }
        return 0.0f;
    }

    private static final Pair<List<Float>, Boolean> computeWeighted(List<? extends UiRenderNode> list) {
        List<? extends UiRenderNode> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList.add(Float.valueOf(childWeight(((UiRenderNode) it2.next()).getSource().getModifier())));
        }
        boolean z10 = false;
        if (!arrayList.isEmpty()) {
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                if (((Number) it3.next()).floatValue() > 0.0f) {
                    z10 = true;
                    break;
                }
            }
        }
        return TuplesKt.to(arrayList, Boolean.valueOf(z10));
    }

    public static final List<UiRenderNode> directChildren(UiRenderNode uiRenderNode) {
        Intrinsics.checkNotNullParameter(uiRenderNode, "<this>");
        if (uiRenderNode instanceof UiRenderNode.Column) {
            return ((UiRenderNode.Column) uiRenderNode).getChildrenIr();
        }
        if (uiRenderNode instanceof UiRenderNode.Row) {
            return ((UiRenderNode.Row) uiRenderNode).getChildrenIr();
        }
        if (uiRenderNode instanceof UiRenderNode.Box) {
            return ((UiRenderNode.Box) uiRenderNode).getChildrenIr();
        }
        return uiRenderNode instanceof UiRenderNode.Card ? ((UiRenderNode.Card) uiRenderNode).getChildrenIr() : CollectionsKt.emptyList();
    }

    public static final String stableIdForPath(LayoutComponent layoutComponent, String path) {
        Intrinsics.checkNotNullParameter(layoutComponent, "<this>");
        Intrinsics.checkNotNullParameter(path, "path");
        String id2 = layoutComponent.getId();
        String string = id2 != null ? StringsKt.trim((CharSequence) id2).toString() : null;
        if (string != null && string.length() != 0) {
            return string;
        }
        return String.valueOf((path + "_" + Reflection.getOrCreateKotlinClass(layoutComponent.getClass()).getSimpleName()).hashCode());
    }

    public static final UiRenderNode toUiRenderNode(LayoutComponent layoutComponent, String path) {
        LayoutComponent content;
        Intrinsics.checkNotNullParameter(layoutComponent, "<this>");
        Intrinsics.checkNotNullParameter(path, "path");
        String strStableIdForPath = stableIdForPath(layoutComponent, path);
        int i10 = 0;
        if (layoutComponent instanceof LayoutComponent.Column) {
            LayoutComponent.Column column = (LayoutComponent.Column) layoutComponent;
            List<LayoutComponent> children = column.getChildren();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(children, 10));
            for (Object obj : children) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                arrayList.add(toUiRenderNode((LayoutComponent) obj, path + "/column[" + i10 + "]"));
                i10 = i11;
            }
            Pair<List<Float>, Boolean> pairComputeWeighted = computeWeighted(arrayList);
            return new UiRenderNode.Column(strStableIdForPath, column, arrayList, pairComputeWeighted.component1(), pairComputeWeighted.component2().booleanValue());
        }
        if (layoutComponent instanceof LayoutComponent.Row) {
            LayoutComponent.Row row = (LayoutComponent.Row) layoutComponent;
            List<LayoutComponent> children2 = row.getChildren();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(children2, 10));
            for (Object obj2 : children2) {
                int i12 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                arrayList2.add(toUiRenderNode((LayoutComponent) obj2, path + "/row[" + i10 + "]"));
                i10 = i12;
            }
            Pair<List<Float>, Boolean> pairComputeWeighted2 = computeWeighted(arrayList2);
            return new UiRenderNode.Row(strStableIdForPath, row, arrayList2, pairComputeWeighted2.component1(), pairComputeWeighted2.component2().booleanValue());
        }
        if (layoutComponent instanceof LayoutComponent.Box) {
            LayoutComponent.Box box = (LayoutComponent.Box) layoutComponent;
            List<LayoutComponent> children3 = box.getChildren();
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(children3, 10));
            for (Object obj3 : children3) {
                int i13 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                arrayList3.add(toUiRenderNode((LayoutComponent) obj3, path + "/box[" + i10 + "]"));
                i10 = i13;
            }
            return new UiRenderNode.Box(strStableIdForPath, box, arrayList3);
        }
        if (layoutComponent instanceof LayoutComponent.Text) {
            return new UiRenderNode.Text(strStableIdForPath, (LayoutComponent.Text) layoutComponent);
        }
        if (layoutComponent instanceof LayoutComponent.RichText) {
            return new UiRenderNode.RichText(strStableIdForPath, (LayoutComponent.RichText) layoutComponent);
        }
        if (layoutComponent instanceof LayoutComponent.Button) {
            return new UiRenderNode.Button(strStableIdForPath, (LayoutComponent.Button) layoutComponent);
        }
        if (layoutComponent instanceof LayoutComponent.Card) {
            LayoutComponent.Card card = (LayoutComponent.Card) layoutComponent;
            List<LayoutComponent> children4 = card.getChildren();
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(children4, 10));
            for (Object obj4 : children4) {
                int i14 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                arrayList4.add(toUiRenderNode((LayoutComponent) obj4, path + "/card[" + i10 + "]"));
                i10 = i14;
            }
            return new UiRenderNode.Card(strStableIdForPath, card, arrayList4);
        }
        if (layoutComponent instanceof LayoutComponent.Image) {
            return new UiRenderNode.Image(strStableIdForPath, (LayoutComponent.Image) layoutComponent);
        }
        UiRenderNode uiRenderNode = null;
        if (layoutComponent instanceof LayoutComponent.Rive) {
            LayoutComponent.Rive rive = (LayoutComponent.Rive) layoutComponent;
            LayoutComponent fallback = rive.getFallback();
            return new UiRenderNode.Rive(strStableIdForPath, rive, fallback != null ? toUiRenderNode(fallback, path + "/rive_fallback") : null);
        }
        if (layoutComponent instanceof LayoutComponent.Lottie) {
            LayoutComponent.Lottie lottie = (LayoutComponent.Lottie) layoutComponent;
            LayoutComponent fallback2 = lottie.getFallback();
            return new UiRenderNode.Lottie(strStableIdForPath, lottie, fallback2 != null ? toUiRenderNode(fallback2, path + "/lottie_fallback") : null);
        }
        if (layoutComponent instanceof LayoutComponent.Spacer) {
            return new UiRenderNode.Spacer(strStableIdForPath, (LayoutComponent.Spacer) layoutComponent);
        }
        if (layoutComponent instanceof LayoutComponent.LazyList) {
            LayoutComponent.LazyList lazyList = (LayoutComponent.LazyList) layoutComponent;
            LayoutComponent itemTemplate = lazyList.getItemTemplate();
            UiRenderNode uiRenderNode2 = itemTemplate != null ? toUiRenderNode(itemTemplate, path + "/lazyList/itemTemplate") : null;
            Map<String, LayoutComponent> itemTemplates = lazyList.getItemTemplates();
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(itemTemplates.size()));
            Iterator<T> it2 = itemTemplates.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                linkedHashMap.put(entry.getKey(), toUiRenderNode((LayoutComponent) entry.getValue(), path + "/lazyList/template[" + ((String) entry.getKey()) + "]"));
            }
            LayoutComponent emptyView = lazyList.getEmptyView();
            UiRenderNode uiRenderNode3 = emptyView != null ? toUiRenderNode(emptyView, path + "/lazyList/empty") : null;
            LayoutComponent loadingView = lazyList.getLoadingView();
            UiRenderNode uiRenderNode4 = loadingView != null ? toUiRenderNode(loadingView, path + "/lazyList/loading") : null;
            LayoutComponent.LazyListScrollIndicator scrollIndicator = lazyList.getScrollIndicator();
            if (scrollIndicator != null && (content = scrollIndicator.getContent()) != null) {
                uiRenderNode = toUiRenderNode(content, path + "/lazyList/scrollIndicator");
            }
            return new UiRenderNode.LazyList(strStableIdForPath, lazyList, uiRenderNode2, linkedHashMap, uiRenderNode3, uiRenderNode4, uiRenderNode);
        }
        if (layoutComponent instanceof LayoutComponent.LazyGrid) {
            LayoutComponent.LazyGrid lazyGrid = (LayoutComponent.LazyGrid) layoutComponent;
            LayoutComponent itemTemplate2 = lazyGrid.getItemTemplate();
            UiRenderNode uiRenderNode5 = itemTemplate2 != null ? toUiRenderNode(itemTemplate2, path + "/lazyGrid/itemTemplate") : null;
            Map<String, LayoutComponent> itemTemplates2 = lazyGrid.getItemTemplates();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(itemTemplates2.size()));
            Iterator<T> it3 = itemTemplates2.entrySet().iterator();
            while (it3.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it3.next();
                linkedHashMap2.put(entry2.getKey(), toUiRenderNode((LayoutComponent) entry2.getValue(), path + "/lazyGrid/template[" + ((String) entry2.getKey()) + "]"));
            }
            LayoutComponent emptyView2 = lazyGrid.getEmptyView();
            UiRenderNode uiRenderNode6 = emptyView2 != null ? toUiRenderNode(emptyView2, path + "/lazyGrid/empty") : null;
            LayoutComponent loadingView2 = lazyGrid.getLoadingView();
            return new UiRenderNode.LazyGrid(strStableIdForPath, lazyGrid, uiRenderNode5, linkedHashMap2, uiRenderNode6, loadingView2 != null ? toUiRenderNode(loadingView2, path + "/lazyGrid/loading") : null);
        }
        if (layoutComponent instanceof LayoutComponent.Divider) {
            return new UiRenderNode.Divider(strStableIdForPath, (LayoutComponent.Divider) layoutComponent);
        }
        if (layoutComponent instanceof LayoutComponent.Icon) {
            return new UiRenderNode.Icon(strStableIdForPath, (LayoutComponent.Icon) layoutComponent);
        }
        if (layoutComponent instanceof LayoutComponent.TextField) {
            return new UiRenderNode.TextField(strStableIdForPath, (LayoutComponent.TextField) layoutComponent);
        }
        if (layoutComponent instanceof LayoutComponent.SearchBar) {
            return new UiRenderNode.SearchBar(strStableIdForPath, (LayoutComponent.SearchBar) layoutComponent);
        }
        if (layoutComponent instanceof LayoutComponent.Checkbox) {
            return new UiRenderNode.Checkbox(strStableIdForPath, (LayoutComponent.Checkbox) layoutComponent);
        }
        if (layoutComponent instanceof LayoutComponent.Switch) {
            return new UiRenderNode.SwitchNode(strStableIdForPath, (LayoutComponent.Switch) layoutComponent);
        }
        if (layoutComponent instanceof LayoutComponent.LinearProgress) {
            return new UiRenderNode.LinearProgress(strStableIdForPath, (LayoutComponent.LinearProgress) layoutComponent);
        }
        if (layoutComponent instanceof LayoutComponent.CircularProgress) {
            return new UiRenderNode.CircularProgress(strStableIdForPath, (LayoutComponent.CircularProgress) layoutComponent);
        }
        if (layoutComponent instanceof LayoutComponent.Custom) {
            return new UiRenderNode.Custom(strStableIdForPath, (LayoutComponent.Custom) layoutComponent);
        }
        if (layoutComponent instanceof LayoutComponent.RefNode) {
            return new UiRenderNode.RefNode(strStableIdForPath, (LayoutComponent.RefNode) layoutComponent);
        }
        if (layoutComponent instanceof LayoutComponent.Dialog) {
            LayoutComponent.Dialog dialog = (LayoutComponent.Dialog) layoutComponent;
            LayoutComponent content2 = dialog.getContent();
            return new UiRenderNode.Dialog(strStableIdForPath, dialog, content2 != null ? toUiRenderNode(content2, path + "/dialog/content") : null);
        }
        if (layoutComponent instanceof LayoutComponent.BottomSheet) {
            LayoutComponent.BottomSheet bottomSheet = (LayoutComponent.BottomSheet) layoutComponent;
            LayoutComponent content3 = bottomSheet.getContent();
            return new UiRenderNode.BottomSheet(strStableIdForPath, bottomSheet, content3 != null ? toUiRenderNode(content3, path + "/bottomSheet/content") : null);
        }
        if (layoutComponent instanceof LayoutComponent.Tabs) {
            LayoutComponent.Tabs tabs = (LayoutComponent.Tabs) layoutComponent;
            List<LayoutComponent> content4 = tabs.getContent();
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(content4, 10));
            for (Object obj5 : content4) {
                int i15 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                arrayList5.add(toUiRenderNode((LayoutComponent) obj5, path + "/tabs[" + i10 + "]"));
                i10 = i15;
            }
            return new UiRenderNode.Tabs(strStableIdForPath, tabs, arrayList5);
        }
        if (layoutComponent instanceof LayoutComponent.CollapsingLayout) {
            LayoutComponent.CollapsingLayout collapsingLayout = (LayoutComponent.CollapsingLayout) layoutComponent;
            UiRenderNode uiRenderNode7 = toUiRenderNode(collapsingLayout.getTopBar(), path + "/collapsingLayout/topBar");
            UiRenderNode uiRenderNode8 = toUiRenderNode(collapsingLayout.getContent(), path + "/collapsingLayout/content");
            LayoutComponent pinnedSlot = collapsingLayout.getPinnedSlot();
            return new UiRenderNode.CollapsingLayout(strStableIdForPath, collapsingLayout, uiRenderNode7, uiRenderNode8, pinnedSlot != null ? toUiRenderNode(pinnedSlot, path + "/collapsingLayout/pinned") : null);
        }
        if (!(layoutComponent instanceof LayoutComponent.TopBar)) {
            throw new NoWhenBranchMatchedException();
        }
        LayoutComponent.TopBar topBar = (LayoutComponent.TopBar) layoutComponent;
        LayoutComponent navigationIcon = topBar.getNavigationIcon();
        uiRenderNode = navigationIcon != null ? toUiRenderNode(navigationIcon, path + "/topBar/nav") : null;
        List<LayoutComponent> toolbarActions = topBar.getToolbarActions();
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(toolbarActions, 10));
        for (Object obj6 : toolbarActions) {
            int i16 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList6.add(toUiRenderNode((LayoutComponent) obj6, path + "/topBar/actions[" + i10 + "]"));
            i10 = i16;
        }
        return new UiRenderNode.TopBar(strStableIdForPath, topBar, uiRenderNode, arrayList6, toUiRenderNode(topBar.getContent(), path + "/topBar/content"));
    }

    public static final UiRenderNode toUiRenderRoot(LayoutComponent layoutComponent) {
        Intrinsics.checkNotNullParameter(layoutComponent, "<this>");
        return toUiRenderNode(layoutComponent, "root");
    }
}
