package com.paytm.sprint.sdk.template;

import Db.JQAVH;
import com.paytm.sprint.sdk.sdui.engine.LayoutComponent;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nJ(\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u000fH\u0002JP\u0010\u0010\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\b2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0015\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u000fH\u0002J\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002¨\u0006\u0019"}, d2 = {"Lcom/paytm/sprint/sdk/template/BundleDiscovery;", "", "<init>", "()V", "collectRefBundles", "", "", SFMiYa.FILTER_TYPE_TREE, "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "data", "Lkotlinx/serialization/json/JsonElement;", "walk", "", "component", "needed", "", "walkIterator", "itemTemplate", "itemTemplates", "", "itemTypeKey", "itemsPath", "resolveItemsArray", "Lkotlinx/serialization/json/JsonArray;", "itemsExpr", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BundleDiscovery {
    public static final int $stable = 0;
    public static final BundleDiscovery INSTANCE = new BundleDiscovery();

    private BundleDiscovery() {
    }

    private final JsonArray resolveItemsArray(String itemsExpr, JsonElement data) {
        if (!(data instanceof JsonObject)) {
            return null;
        }
        String string = StringsKt.trim((CharSequence) itemsExpr).toString();
        if (string.length() != 0 && StringsKt.startsWith$default(string, "{", false, 2, (Object) null) && StringsKt.endsWith$default(string, "}", false, 2, (Object) null)) {
            String strSubstring = string.substring(1, string.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strRemovePrefix = StringsKt.removePrefix(StringsKt.removePrefix(StringsKt.trim((CharSequence) strSubstring).toString(), (CharSequence) "$."), (CharSequence) "$");
            if (strRemovePrefix.length() == 0) {
                if (data instanceof JsonArray) {
                    return (JsonArray) data;
                }
                return null;
            }
            for (int i10 = 0; i10 < strRemovePrefix.length(); i10++) {
                char cCharAt = strRemovePrefix.charAt(i10);
                if (cCharAt != '.' && cCharAt != '_' && !Character.isLetterOrDigit(cCharAt)) {
                    return null;
                }
            }
            for (String str : StringsKt.split$default((CharSequence) strRemovePrefix, new char[]{'.'}, false, 0, 6, (Object) null)) {
                if (str.length() == 0) {
                    return null;
                }
                JsonObject jsonObject = data instanceof JsonObject ? (JsonObject) data : null;
                if (jsonObject == null || (data = (JsonElement) jsonObject.get(str)) == null) {
                    return null;
                }
            }
            if (data instanceof JsonArray) {
                return (JsonArray) data;
            }
        }
        return null;
    }

    private final void walk(LayoutComponent component, JsonElement data, Set<String> needed) {
        LayoutComponent content;
        if (component instanceof LayoutComponent.RefNode) {
            needed.add(((LayoutComponent.RefNode) component).getBundle());
            return;
        }
        if (component instanceof LayoutComponent.LazyList) {
            LayoutComponent.LazyList lazyList = (LayoutComponent.LazyList) component;
            walkIterator(lazyList.getItemTemplate(), lazyList.getItemTemplates(), lazyList.getItemTypeKey(), lazyList.getItems(), data, needed);
            LayoutComponent emptyView = lazyList.getEmptyView();
            if (emptyView != null) {
                INSTANCE.walk(emptyView, data, needed);
            }
            LayoutComponent loadingView = lazyList.getLoadingView();
            if (loadingView != null) {
                INSTANCE.walk(loadingView, data, needed);
            }
            LayoutComponent.LazyListScrollIndicator scrollIndicator = lazyList.getScrollIndicator();
            if (scrollIndicator == null || (content = scrollIndicator.getContent()) == null) {
                return;
            }
            INSTANCE.walk(content, data, needed);
            return;
        }
        if (component instanceof LayoutComponent.LazyGrid) {
            LayoutComponent.LazyGrid lazyGrid = (LayoutComponent.LazyGrid) component;
            walkIterator(lazyGrid.getItemTemplate(), lazyGrid.getItemTemplates(), lazyGrid.getItemTypeKey(), lazyGrid.getItems(), data, needed);
            LayoutComponent emptyView2 = lazyGrid.getEmptyView();
            if (emptyView2 != null) {
                INSTANCE.walk(emptyView2, data, needed);
            }
            LayoutComponent loadingView2 = lazyGrid.getLoadingView();
            if (loadingView2 != null) {
                INSTANCE.walk(loadingView2, data, needed);
                return;
            }
            return;
        }
        if (component instanceof LayoutComponent.Column) {
            Iterator<T> it2 = ((LayoutComponent.Column) component).getChildren().iterator();
            while (it2.hasNext()) {
                INSTANCE.walk((LayoutComponent) it2.next(), data, needed);
            }
            return;
        }
        if (component instanceof LayoutComponent.Row) {
            Iterator<T> it3 = ((LayoutComponent.Row) component).getChildren().iterator();
            while (it3.hasNext()) {
                INSTANCE.walk((LayoutComponent) it3.next(), data, needed);
            }
            return;
        }
        if (component instanceof LayoutComponent.Box) {
            Iterator<T> it4 = ((LayoutComponent.Box) component).getChildren().iterator();
            while (it4.hasNext()) {
                INSTANCE.walk((LayoutComponent) it4.next(), data, needed);
            }
            return;
        }
        if (component instanceof LayoutComponent.Card) {
            Iterator<T> it5 = ((LayoutComponent.Card) component).getChildren().iterator();
            while (it5.hasNext()) {
                INSTANCE.walk((LayoutComponent) it5.next(), data, needed);
            }
            return;
        }
        if (component instanceof LayoutComponent.CollapsingLayout) {
            LayoutComponent.CollapsingLayout collapsingLayout = (LayoutComponent.CollapsingLayout) component;
            walk(collapsingLayout.getTopBar(), data, needed);
            walk(collapsingLayout.getContent(), data, needed);
            LayoutComponent pinnedSlot = collapsingLayout.getPinnedSlot();
            if (pinnedSlot != null) {
                INSTANCE.walk(pinnedSlot, data, needed);
                return;
            }
            return;
        }
        if (component instanceof LayoutComponent.Tabs) {
            Iterator<T> it6 = ((LayoutComponent.Tabs) component).getContent().iterator();
            while (it6.hasNext()) {
                INSTANCE.walk((LayoutComponent) it6.next(), data, needed);
            }
            return;
        }
        if (component instanceof LayoutComponent.Dialog) {
            LayoutComponent content2 = ((LayoutComponent.Dialog) component).getContent();
            if (content2 != null) {
                INSTANCE.walk(content2, data, needed);
                return;
            }
            return;
        }
        if (component instanceof LayoutComponent.BottomSheet) {
            LayoutComponent content3 = ((LayoutComponent.BottomSheet) component).getContent();
            if (content3 != null) {
                INSTANCE.walk(content3, data, needed);
                return;
            }
            return;
        }
        if (component instanceof LayoutComponent.TopBar) {
            LayoutComponent.TopBar topBar = (LayoutComponent.TopBar) component;
            LayoutComponent navigationIcon = topBar.getNavigationIcon();
            if (navigationIcon != null) {
                INSTANCE.walk(navigationIcon, data, needed);
            }
            Iterator<T> it7 = topBar.getToolbarActions().iterator();
            while (it7.hasNext()) {
                INSTANCE.walk((LayoutComponent) it7.next(), data, needed);
            }
            walk(topBar.getContent(), data, needed);
            return;
        }
        if (!(component instanceof LayoutComponent.Text) && !(component instanceof LayoutComponent.RichText) && !(component instanceof LayoutComponent.Button) && !(component instanceof LayoutComponent.Image) && !(component instanceof LayoutComponent.Icon) && !(component instanceof LayoutComponent.Divider) && !(component instanceof LayoutComponent.Spacer) && !(component instanceof LayoutComponent.Rive) && !(component instanceof LayoutComponent.Lottie) && !(component instanceof LayoutComponent.LinearProgress) && !(component instanceof LayoutComponent.CircularProgress) && !(component instanceof LayoutComponent.TextField) && !(component instanceof LayoutComponent.SearchBar) && !(component instanceof LayoutComponent.Checkbox) && !(component instanceof LayoutComponent.Switch) && !(component instanceof LayoutComponent.Custom)) {
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0076  */
    private final void walkIterator(LayoutComponent itemTemplate, Map<String, ? extends LayoutComponent> itemTemplates, String itemTypeKey, String itemsPath, JsonElement data, Set<String> needed) {
        String strDUI84;
        JsonElement jsonElement;
        if (itemTemplate != null) {
            INSTANCE.walk(itemTemplate, data, needed);
        }
        if (itemTemplates.isEmpty()) {
            return;
        }
        JsonArray<JsonElement> jsonArrayResolveItemsArray = resolveItemsArray(itemsPath, data);
        if (jsonArrayResolveItemsArray == null) {
            Iterator<T> it2 = itemTemplates.values().iterator();
            while (it2.hasNext()) {
                INSTANCE.walk((LayoutComponent) it2.next(), data, needed);
            }
            return;
        }
        if (itemTypeKey == null) {
            itemTypeKey = "viewType";
        } else {
            if (StringsKt.isBlank(itemTypeKey)) {
                itemTypeKey = null;
            }
            if (itemTypeKey == null) {
                itemTypeKey = "viewType";
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (JsonElement jsonElement2 : jsonArrayResolveItemsArray) {
            JsonObject jsonObject = jsonElement2 instanceof JsonObject ? (JsonObject) jsonElement2 : null;
            if (jsonObject == null || (jsonElement = (JsonElement) jsonObject.get(itemTypeKey)) == null) {
                strDUI84 = null;
            } else {
                JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
                if (jsonPrimitive != null) {
                    strDUI84 = JQAVH.dUI84(jsonPrimitive);
                } else {
                    strDUI84 = null;
                }
            }
            if (strDUI84 != null && !StringsKt.isBlank(strDUI84)) {
                linkedHashSet.add(strDUI84);
            }
        }
        if (linkedHashSet.isEmpty()) {
            Iterator<T> it3 = itemTemplates.values().iterator();
            while (it3.hasNext()) {
                INSTANCE.walk((LayoutComponent) it3.next(), data, needed);
            }
            return;
        }
        Iterator it4 = linkedHashSet.iterator();
        Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
        while (it4.hasNext()) {
            Object next = it4.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            LayoutComponent layoutComponent = itemTemplates.get((String) next);
            if (layoutComponent != null) {
                walk(layoutComponent, data, needed);
            }
        }
    }

    public final Set<String> collectRefBundles(LayoutComponent tree, JsonElement data) {
        Intrinsics.checkNotNullParameter(tree, "tree");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        walk(tree, data, linkedHashSet);
        return linkedHashSet;
    }
}
