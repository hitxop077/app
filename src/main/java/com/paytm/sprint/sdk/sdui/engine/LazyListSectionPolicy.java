package com.paytm.sprint.sdk.sdui.engine;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ*\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0011J7\u0010\u0012\u001a\u0004\u0018\u00010\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0014\u001a\u00020\r2\b\b\u0002\u0010\u0015\u001a\u00020\r2\b\b\u0002\u0010\u0016\u001a\u00020\r¢\u0006\u0002\u0010\u0017J)\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u001dJ\u001e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0019R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/LazyListSectionPolicy;", "", "<init>", "()V", "META_KEY_INDEX", "", "META_KEY_ACTIVE", "shouldTrackSections", "", "list", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyList;", "sectionHeaderRenderIndices", "", "", "items", "Lkotlinx/serialization/json/JsonElement;", "bindsValue", "Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "activeHeaderRenderIndex", "headerRenderIndices", "firstVisibleIndex", "firstVisibleScrollOffsetPx", "activationOffsetPx", "(Ljava/util/List;III)Ljava/lang/Integer;", "buildSectionMeta", "Lkotlinx/serialization/json/JsonObject;", "row", "default", "renderIndex", "(Lkotlinx/serialization/json/JsonElement;Lkotlinx/serialization/json/JsonObject;Ljava/lang/Integer;)Lkotlinx/serialization/json/JsonObject;", "publish", "", "namespace", "meta", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LazyListSectionPolicy {
    public static final int $stable = 0;
    public static final LazyListSectionPolicy INSTANCE = new LazyListSectionPolicy();
    public static final String META_KEY_ACTIVE = "active";
    public static final String META_KEY_INDEX = "index";

    private LazyListSectionPolicy() {
    }

    public static /* synthetic */ Integer activeHeaderRenderIndex$default(LazyListSectionPolicy lazyListSectionPolicy, List list, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            i12 = 0;
        }
        return lazyListSectionPolicy.activeHeaderRenderIndex(list, i10, i11, i12);
    }

    public final Integer activeHeaderRenderIndex(List<Integer> headerRenderIndices, int firstVisibleIndex, int firstVisibleScrollOffsetPx, int activationOffsetPx) {
        Integer numPrevious;
        Intrinsics.checkNotNullParameter(headerRenderIndices, "headerRenderIndices");
        ListIterator<Integer> listIterator = headerRenderIndices.listIterator(headerRenderIndices.size());
        while (listIterator.hasPrevious()) {
            numPrevious = listIterator.previous();
            int iIntValue = numPrevious.intValue();
            if (firstVisibleIndex > iIntValue || (firstVisibleIndex == iIntValue && firstVisibleScrollOffsetPx >= activationOffsetPx)) {
                return numPrevious;
            }
        }
        numPrevious = null;
        return numPrevious;
    }

    public final JsonObject buildSectionMeta(JsonElement row, JsonObject jsonObject, Integer renderIndex) {
        JsonObject jsonObject2 = row instanceof JsonObject ? (JsonObject) row : null;
        if (jsonObject2 != null) {
            jsonObject = jsonObject2;
        } else if (jsonObject == null) {
            jsonObject = new JsonObject(MapsKt.emptyMap());
        }
        return new JsonObject(MapsKt.plus(jsonObject, MapsKt.mapOf(TuplesKt.to("index", Db.JQAVH.aXYSYCVY(Integer.valueOf(renderIndex != null ? renderIndex.intValue() : -1))), TuplesKt.to("active", Db.JQAVH.eszJ2B0a(Boolean.valueOf(row != null))))));
    }

    public final void publish(BindsValue bindsValue, String namespace, JsonObject meta) {
        Intrinsics.checkNotNullParameter(bindsValue, "bindsValue");
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Intrinsics.checkNotNullParameter(meta, "meta");
        if (StringsKt.isBlank(namespace)) {
            return;
        }
        bindsValue.getRootScope().publishSectionContext(namespace, "$." + namespace, meta);
    }

    public final List<Integer> sectionHeaderRenderIndices(List<? extends JsonElement> items, LayoutComponent.LazyList list, BindsValue bindsValue) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(bindsValue, "bindsValue");
        if (!shouldTrackSections(list)) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int size = items.size();
        for (int i10 = 0; i10 < size; i10++) {
            String strResolveListRowTemplateKey = bindsValue.resolveListRowTemplateKey(items.get(i10), list.getItemTypeKey(), list.getItemTypeExpr());
            if (strResolveListRowTemplateKey != null && list.getSectionHeaderTemplates().contains(strResolveListRowTemplateKey)) {
                arrayList.add(Integer.valueOf(i10));
            }
        }
        return arrayList;
    }

    public final boolean shouldTrackSections(LayoutComponent.LazyList list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (!list.getUseLazy()) {
            return false;
        }
        String lowerCase = list.getOrientation().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return (Intrinsics.areEqual(lowerCase, "horizontal") || list.getSectionHeaderTemplates().isEmpty()) ? false : true;
    }
}
