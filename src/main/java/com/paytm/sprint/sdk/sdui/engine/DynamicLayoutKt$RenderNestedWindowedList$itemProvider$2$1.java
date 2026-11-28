package com.paytm.sprint.sdk.sdui.engine;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public /* synthetic */ class DynamicLayoutKt$RenderNestedWindowedList$itemProvider$2$1 extends FunctionReferenceImpl implements Function1<Integer, String> {
    final /* synthetic */ BindsValue $bindValue;
    final /* synthetic */ LayoutComponent.LazyList $component;
    final /* synthetic */ List<JsonElement> $items;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DynamicLayoutKt$RenderNestedWindowedList$itemProvider$2$1(LayoutComponent.LazyList lazyList, List<? extends JsonElement> list, BindsValue bindsValue) {
        super(1, Intrinsics.Kotlin.class, "contentTypeOf", "RenderNestedWindowedList$contentTypeOf(Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyList;Ljava/util/List;Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;I)Ljava/lang/String;", 0);
        this.$component = lazyList;
        this.$items = list;
        this.$bindValue = bindsValue;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ String invoke(Integer num) {
        return invoke(num.intValue());
    }

    public final String invoke(int i10) {
        return DynamicLayoutKt.RenderNestedWindowedList$contentTypeOf(this.$component, this.$items, this.$bindValue, i10);
    }
}
