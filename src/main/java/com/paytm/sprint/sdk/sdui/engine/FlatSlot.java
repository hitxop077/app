package com.paytm.sprint.sdk.sdui.engine;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0004\n\u000b\f\rB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007\u0082\u0001\u0004\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/FlatSlot;", "", "<init>", "()V", "key", "", "getKey", "()Ljava/lang/String;", p497q7.SFMiYa.WX_CONTENT_TYPE, "getContentType", "Whole", "Subtree", "Row", "Shimmer", "Lcom/paytm/sprint/sdk/sdui/engine/FlatSlot$Row;", "Lcom/paytm/sprint/sdk/sdui/engine/FlatSlot$Shimmer;", "Lcom/paytm/sprint/sdk/sdui/engine/FlatSlot$Subtree;", "Lcom/paytm/sprint/sdk/sdui/engine/FlatSlot$Whole;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
abstract class FlatSlot {

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\r\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0014\u0010\u0010\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 ¨\u0006\""}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/FlatSlot$Row;", "Lcom/paytm/sprint/sdk/sdui/engine/FlatSlot;", "flattenList", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyList;", "rowElement", "Lkotlinx/serialization/json/JsonElement;", "rowIndex", "", "rowCount", "rowTemplate", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "position", "Lcom/paytm/sprint/sdk/sdui/engine/FlattenListPolicy$RowPosition;", "horizontalInsetDp", "key", "", p497q7.SFMiYa.WX_CONTENT_TYPE, "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyList;Lkotlinx/serialization/json/JsonElement;IILcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;Lcom/paytm/sprint/sdk/sdui/engine/FlattenListPolicy$RowPosition;ILjava/lang/String;Ljava/lang/String;)V", "getFlattenList", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyList;", "getRowElement", "()Lkotlinx/serialization/json/JsonElement;", "getRowIndex", "()I", "getRowCount", "getRowTemplate", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getPosition", "()Lcom/paytm/sprint/sdk/sdui/engine/FlattenListPolicy$RowPosition;", "getHorizontalInsetDp", "getKey", "()Ljava/lang/String;", "getContentType", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Row extends FlatSlot {
        public static final int $stable = 8;
        private final String contentType;
        private final LayoutComponent.LazyList flattenList;
        private final int horizontalInsetDp;
        private final String key;
        private final FlattenListPolicy.RowPosition position;
        private final int rowCount;
        private final JsonElement rowElement;
        private final int rowIndex;
        private final LayoutComponent rowTemplate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Row(LayoutComponent.LazyList flattenList, JsonElement rowElement, int i10, int i11, LayoutComponent rowTemplate, FlattenListPolicy.RowPosition position, int i12, String key, String contentType) {
            super(null);
            Intrinsics.checkNotNullParameter(flattenList, "flattenList");
            Intrinsics.checkNotNullParameter(rowElement, "rowElement");
            Intrinsics.checkNotNullParameter(rowTemplate, "rowTemplate");
            Intrinsics.checkNotNullParameter(position, "position");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            this.flattenList = flattenList;
            this.rowElement = rowElement;
            this.rowIndex = i10;
            this.rowCount = i11;
            this.rowTemplate = rowTemplate;
            this.position = position;
            this.horizontalInsetDp = i12;
            this.key = key;
            this.contentType = contentType;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.FlatSlot
        public String getContentType() {
            return this.contentType;
        }

        public final LayoutComponent.LazyList getFlattenList() {
            return this.flattenList;
        }

        public final int getHorizontalInsetDp() {
            return this.horizontalInsetDp;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.FlatSlot
        public String getKey() {
            return this.key;
        }

        public final FlattenListPolicy.RowPosition getPosition() {
            return this.position;
        }

        public final int getRowCount() {
            return this.rowCount;
        }

        public final JsonElement getRowElement() {
            return this.rowElement;
        }

        public final int getRowIndex() {
            return this.rowIndex;
        }

        public final LayoutComponent getRowTemplate() {
            return this.rowTemplate;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\f\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/FlatSlot$Shimmer;", "Lcom/paytm/sprint/sdk/sdui/engine/FlatSlot;", "shimmer", "Lcom/paytm/sprint/sdk/sdui/engine/ShimmerConfig;", "listModifier", "Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "position", "Lcom/paytm/sprint/sdk/sdui/engine/FlattenListPolicy$RowPosition;", "horizontalInsetDp", "", "key", "", p497q7.SFMiYa.WX_CONTENT_TYPE, "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/ShimmerConfig;Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Lcom/paytm/sprint/sdk/sdui/engine/FlattenListPolicy$RowPosition;ILjava/lang/String;Ljava/lang/String;)V", "getShimmer", "()Lcom/paytm/sprint/sdk/sdui/engine/ShimmerConfig;", "getListModifier", "()Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "getPosition", "()Lcom/paytm/sprint/sdk/sdui/engine/FlattenListPolicy$RowPosition;", "getHorizontalInsetDp", "()I", "getKey", "()Ljava/lang/String;", "getContentType", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Shimmer extends FlatSlot {
        public static final int $stable = 0;
        private final String contentType;
        private final int horizontalInsetDp;
        private final String key;
        private final ComponentModifier listModifier;
        private final FlattenListPolicy.RowPosition position;
        private final ShimmerConfig shimmer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Shimmer(ShimmerConfig shimmer, ComponentModifier componentModifier, FlattenListPolicy.RowPosition position, int i10, String key, String contentType) {
            super(null);
            Intrinsics.checkNotNullParameter(shimmer, "shimmer");
            Intrinsics.checkNotNullParameter(position, "position");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            this.shimmer = shimmer;
            this.listModifier = componentModifier;
            this.position = position;
            this.horizontalInsetDp = i10;
            this.key = key;
            this.contentType = contentType;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.FlatSlot
        public String getContentType() {
            return this.contentType;
        }

        public final int getHorizontalInsetDp() {
            return this.horizontalInsetDp;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.FlatSlot
        public String getKey() {
            return this.key;
        }

        public final ComponentModifier getListModifier() {
            return this.listModifier;
        }

        public final FlattenListPolicy.RowPosition getPosition() {
            return this.position;
        }

        public final ShimmerConfig getShimmer() {
            return this.shimmer;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\n\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/FlatSlot$Subtree;", "Lcom/paytm/sprint/sdk/sdui/engine/FlatSlot;", "sectionIndex", "", "element", "Lkotlinx/serialization/json/JsonElement;", "subtree", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "key", "", p497q7.SFMiYa.WX_CONTENT_TYPE, "<init>", "(ILkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;Ljava/lang/String;Ljava/lang/String;)V", "getSectionIndex", "()I", "getElement", "()Lkotlinx/serialization/json/JsonElement;", "getSubtree", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getKey", "()Ljava/lang/String;", "getContentType", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Subtree extends FlatSlot {
        public static final int $stable = 8;
        private final String contentType;
        private final JsonElement element;
        private final String key;
        private final int sectionIndex;
        private final LayoutComponent subtree;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Subtree(int i10, JsonElement element, LayoutComponent subtree, String key, String contentType) {
            super(null);
            Intrinsics.checkNotNullParameter(element, "element");
            Intrinsics.checkNotNullParameter(subtree, "subtree");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            this.sectionIndex = i10;
            this.element = element;
            this.subtree = subtree;
            this.key = key;
            this.contentType = contentType;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.FlatSlot
        public String getContentType() {
            return this.contentType;
        }

        public final JsonElement getElement() {
            return this.element;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.FlatSlot
        public String getKey() {
            return this.key;
        }

        public final int getSectionIndex() {
            return this.sectionIndex;
        }

        public final LayoutComponent getSubtree() {
            return this.subtree;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\n\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/FlatSlot$Whole;", "Lcom/paytm/sprint/sdk/sdui/engine/FlatSlot;", "sectionIndex", "", "element", "Lkotlinx/serialization/json/JsonElement;", "template", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "key", "", p497q7.SFMiYa.WX_CONTENT_TYPE, "<init>", "(ILkotlinx/serialization/json/JsonElement;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;Ljava/lang/String;Ljava/lang/String;)V", "getSectionIndex", "()I", "getElement", "()Lkotlinx/serialization/json/JsonElement;", "getTemplate", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getKey", "()Ljava/lang/String;", "getContentType", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Whole extends FlatSlot {
        public static final int $stable = 8;
        private final String contentType;
        private final JsonElement element;
        private final String key;
        private final int sectionIndex;
        private final LayoutComponent template;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Whole(int i10, JsonElement element, LayoutComponent template, String key, String contentType) {
            super(null);
            Intrinsics.checkNotNullParameter(element, "element");
            Intrinsics.checkNotNullParameter(template, "template");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            this.sectionIndex = i10;
            this.element = element;
            this.template = template;
            this.key = key;
            this.contentType = contentType;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.FlatSlot
        public String getContentType() {
            return this.contentType;
        }

        public final JsonElement getElement() {
            return this.element;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.FlatSlot
        public String getKey() {
            return this.key;
        }

        public final int getSectionIndex() {
            return this.sectionIndex;
        }

        public final LayoutComponent getTemplate() {
            return this.template;
        }
    }

    public /* synthetic */ FlatSlot(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String getContentType();

    public abstract String getKey();

    private FlatSlot() {
    }
}
