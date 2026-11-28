package com.paytm.sprint.sdk.sdui.engine;

import com.google.android.exoplayer2.WRf.SMGb;
import com.paytm.sprint.sdk.debug.DataTraceBuffer;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.utilitycommon.UtilsConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002()B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\fJ\u000e\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u000eJ0\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u001a2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\n0\u001cJ\"\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\"\u001a\u00020\u0007H\u0002JN\u0010#\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u001d0$2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00100\u001c2\b\u0010&\u001a\u0004\u0018\u00010\u001d2\b\u0010'\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002R\u000e\u0010\u0015\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/FlattenListPolicy;", "", "<init>", "()V", "rowPosition", "Lcom/paytm/sprint/sdk/sdui/engine/FlattenListPolicy$RowPosition;", "index", "", "count", "isFlattenList", "", "list", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyList;", "findSplit", "Lcom/paytm/sprint/sdk/sdui/engine/FlattenListPolicy$Split;", "template", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "templatesContainFlatten", UtilsConstants.MASTER, "horizontalInsetDp", "split", "DEFAULT_FLATTEN_SHIMMER_COUNT", "buildPlan", "", "Lcom/paytm/sprint/sdk/sdui/engine/FlattenSlot;", "bindValue", "Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", DataTraceBuffer.STATUS_LOADING, "", "", "flattenRowId", "element", "Lkotlinx/serialization/json/JsonElement;", "itemKey", "fallbackIndex", "resolveRowTemplate", "Lkotlin/Pair;", "templates", "itemTypeKey", "single", "RowPosition", "Split", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FlattenListPolicy {
    public static final int $stable = 0;
    public static final int DEFAULT_FLATTEN_SHIMMER_COUNT = 3;
    public static final FlattenListPolicy INSTANCE = new FlattenListPolicy();

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/FlattenListPolicy$RowPosition;", "", "<init>", "(Ljava/lang/String;I)V", "Single", "First", "Middle", "Last", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum RowPosition {
        Single,
        First,
        Middle,
        Last;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<RowPosition> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J?\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u001f"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/FlattenListPolicy$Split;", "", "column", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Column;", "pre", "", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "list", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyList;", "post", "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Column;Ljava/util/List;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyList;Ljava/util/List;)V", "getColumn", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$Column;", "getPre", "()Ljava/util/List;", "getList", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyList;", "getPost", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Split {
        public static final int $stable = 8;
        private final LayoutComponent.Column column;
        private final LayoutComponent.LazyList list;
        private final List<LayoutComponent> post;
        private final List<LayoutComponent> pre;

        /* JADX WARN: Multi-variable type inference failed */
        public Split(LayoutComponent.Column column, List<? extends LayoutComponent> pre, LayoutComponent.LazyList list, List<? extends LayoutComponent> post) {
            Intrinsics.checkNotNullParameter(pre, "pre");
            Intrinsics.checkNotNullParameter(list, "list");
            Intrinsics.checkNotNullParameter(post, "post");
            this.column = column;
            this.pre = pre;
            this.list = list;
            this.post = post;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Split copy$default(Split split, LayoutComponent.Column column, List list, LayoutComponent.LazyList lazyList, List list2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                column = split.column;
            }
            if ((i10 & 2) != 0) {
                list = split.pre;
            }
            if ((i10 & 4) != 0) {
                lazyList = split.list;
            }
            if ((i10 & 8) != 0) {
                list2 = split.post;
            }
            return split.copy(column, list, lazyList, list2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LayoutComponent.Column getColumn() {
            return this.column;
        }

        public final List<LayoutComponent> component2() {
            return this.pre;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final LayoutComponent.LazyList getList() {
            return this.list;
        }

        public final List<LayoutComponent> component4() {
            return this.post;
        }

        public final Split copy(LayoutComponent.Column column, List<? extends LayoutComponent> pre, LayoutComponent.LazyList list, List<? extends LayoutComponent> post) {
            Intrinsics.checkNotNullParameter(pre, "pre");
            Intrinsics.checkNotNullParameter(list, "list");
            Intrinsics.checkNotNullParameter(post, "post");
            return new Split(column, pre, list, post);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Split)) {
                return false;
            }
            Split split = (Split) other;
            return Intrinsics.areEqual(this.column, split.column) && Intrinsics.areEqual(this.pre, split.pre) && Intrinsics.areEqual(this.list, split.list) && Intrinsics.areEqual(this.post, split.post);
        }

        public final LayoutComponent.Column getColumn() {
            return this.column;
        }

        public final LayoutComponent.LazyList getList() {
            return this.list;
        }

        public final List<LayoutComponent> getPost() {
            return this.post;
        }

        public final List<LayoutComponent> getPre() {
            return this.pre;
        }

        public int hashCode() {
            LayoutComponent.Column column = this.column;
            return ((((((column == null ? 0 : column.hashCode()) * 31) + this.pre.hashCode()) * 31) + this.list.hashCode()) * 31) + this.post.hashCode();
        }

        public String toString() {
            return "Split(column=" + this.column + ", pre=" + this.pre + ", list=" + this.list + ", post=" + this.post + ")";
        }
    }

    private FlattenListPolicy() {
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0024  */
    private final String flattenRowId(JsonElement element, String itemKey, int fallbackIndex) {
        String strSubstringAfterLast$default;
        String string;
        JsonObject jsonObject = element instanceof JsonObject ? (JsonObject) element : null;
        if (jsonObject == null) {
            return String.valueOf(fallbackIndex);
        }
        if (itemKey == null || (strSubstringAfterLast$default = StringsKt.substringAfterLast$default(itemKey, '.', (String) null, 2, (Object) null)) == null) {
            strSubstringAfterLast$default = "id";
        } else {
            if (StringsKt.isBlank(strSubstringAfterLast$default)) {
                strSubstringAfterLast$default = null;
            }
            if (strSubstringAfterLast$default == null) {
                strSubstringAfterLast$default = "id";
            }
        }
        JsonElement jsonElement = (JsonElement) jsonObject.get(strSubstringAfterLast$default);
        if (jsonElement != null) {
            JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
            if (jsonPrimitive == null || (string = jsonPrimitive.dUI84()) == null) {
                string = jsonElement.toString();
            }
            if (string != null) {
                return string;
            }
        }
        return String.valueOf(fallbackIndex);
    }

    private static final int horizontalInsetDp$horizontalDp(PaddingValues paddingValues) {
        if (paddingValues == null) {
            return 0;
        }
        Integer horizontal = paddingValues.getHorizontal();
        if (horizontal == null && (horizontal = paddingValues.getStart()) == null) {
            horizontal = paddingValues.getAll();
        }
        if (horizontal != null) {
            return horizontal.intValue();
        }
        return 0;
    }

    private final Pair<LayoutComponent, String> resolveRowTemplate(Map<String, ? extends LayoutComponent> templates, String itemTypeKey, LayoutComponent single, JsonElement element, BindsValue bindValue) {
        String string;
        if (templates.isEmpty()) {
            return TuplesKt.to(single, "single");
        }
        if (itemTypeKey == null || StringsKt.isBlank(itemTypeKey)) {
            string = "viewType";
        } else {
            string = StringsKt.trim((CharSequence) bindValue.resolveString(itemTypeKey)).toString();
            if (string.length() == 0) {
                return TuplesKt.to(null, "skip");
            }
        }
        String listRowTemplateTypeKey = bindValue.readListRowTemplateTypeKey(element, string);
        if (listRowTemplateTypeKey == null) {
            return TuplesKt.to(null, "skip");
        }
        LayoutComponent layoutComponent = templates.get(listRowTemplateTypeKey);
        return layoutComponent != null ? TuplesKt.to(layoutComponent, listRowTemplateTypeKey) : TuplesKt.to(null, "skip");
    }

    public final List<FlattenSlot> buildPlan(LayoutComponent.LazyList master, BindsValue bindValue, Map<String, Boolean> loading) {
        String strValueOf;
        LayoutComponent.Column column;
        LayoutComponent.Column columnCopy$default;
        DataProviderConfig dataProvider;
        DataProviderConfig dataProvider2;
        LayoutComponent.Column column2;
        LayoutComponent.Column columnCopy$default2;
        JsonElement jsonElement;
        BindsValue bindValue2 = bindValue;
        Map<String, Boolean> loading2 = loading;
        Intrinsics.checkNotNullParameter(master, "master");
        Intrinsics.checkNotNullParameter(bindValue2, "bindValue");
        Intrinsics.checkNotNullParameter(loading2, "loading");
        List<JsonElement> listItems = bindValue2.getListItems(master.getItems());
        ArrayList arrayList = new ArrayList(listItems.size());
        int i10 = 0;
        for (Object obj : listItems) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            JsonElement jsonElement2 = (JsonElement) obj;
            FlattenListPolicy flattenListPolicy = INSTANCE;
            Pair<LayoutComponent, String> pairResolveRowTemplate = flattenListPolicy.resolveRowTemplate(master.getItemTemplates(), master.getItemTypeKey(), master.getItemTemplate(), jsonElement2, bindValue2);
            LayoutComponent layoutComponentComponent1 = pairResolveRowTemplate.component1();
            String strComponent2 = pairResolveRowTemplate.component2();
            if (layoutComponentComponent1 != null) {
                JsonObject jsonObject = jsonElement2 instanceof JsonObject ? (JsonObject) jsonElement2 : null;
                if (jsonObject == null || (jsonElement = (JsonElement) jsonObject.get("id")) == null || (strValueOf = jsonElement.toString()) == null) {
                    strValueOf = String.valueOf(i10);
                }
                Split splitFindSplit = flattenListPolicy.findSplit(layoutComponentComponent1);
                if (splitFindSplit == null) {
                    arrayList.add(new FlattenSlot.Whole(i10, layoutComponentComponent1, "sec_" + i10 + "_" + strValueOf, "whole_" + strComponent2));
                } else {
                    if (!splitFindSplit.getPre().isEmpty() && (column2 = splitFindSplit.getColumn()) != null && (columnCopy$default2 = LayoutComponent.Column.copy$default(column2, null, null, null, null, null, null, null, null, null, null, splitFindSplit.getPre(), null, null, null, false, false, null, null, 261119, null)) != null) {
                        arrayList.add(new FlattenSlot.Subtree(i10, columnCopy$default2, "sec_" + i10 + "_pre", "pre_" + strComponent2));
                    }
                    List<JsonElement> listItems2 = bindValue2.getListItems(splitFindSplit.getList().getItems());
                    int iHorizontalInsetDp = flattenListPolicy.horizontalInsetDp(splitFindSplit);
                    LayoutComponent.Column column3 = splitFindSplit.getColumn();
                    String storeAt = (column3 == null || (dataProvider2 = column3.getDataProvider()) == null) ? null : dataProvider2.getStoreAt();
                    LayoutComponent.Column column4 = splitFindSplit.getColumn();
                    ShimmerConfig shimmer = (column4 == null || (dataProvider = column4.getDataProvider()) == null) ? null : dataProvider.getShimmer();
                    boolean z10 = storeAt != null && Intrinsics.areEqual(loading2.get(DataProviderResolver.INSTANCE.normalizeAbsoluteStoreAt(storeAt)), Boolean.FALSE);
                    if (!listItems2.isEmpty() || shimmer == null || z10) {
                        int i12 = 0;
                        for (Object obj2 : listItems2) {
                            int i13 = i12 + 1;
                            if (i12 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            JsonElement jsonElement3 = (JsonElement) obj2;
                            FlattenListPolicy flattenListPolicy2 = INSTANCE;
                            int i14 = i12;
                            Pair<LayoutComponent, String> pairResolveRowTemplate2 = flattenListPolicy2.resolveRowTemplate(splitFindSplit.getList().getItemTemplates(), splitFindSplit.getList().getItemTypeKey(), splitFindSplit.getList().getItemTemplate(), jsonElement3, bindValue2);
                            LayoutComponent layoutComponentComponent2 = pairResolveRowTemplate2.component1();
                            String strComponent3 = pairResolveRowTemplate2.component2();
                            if (layoutComponentComponent2 != null) {
                                int i15 = iHorizontalInsetDp;
                                iHorizontalInsetDp = i15;
                                arrayList.add(new FlattenSlot.Row(splitFindSplit.getList(), i14, listItems2.size(), layoutComponentComponent2, flattenListPolicy2.rowPosition(i14, listItems2.size()), i15, "sec_" + i10 + "_row_" + flattenListPolicy2.flattenRowId(jsonElement3, splitFindSplit.getList().getItemKey(), i14), "row_" + strComponent3));
                            }
                            bindValue2 = bindValue;
                            i12 = i13;
                        }
                    } else {
                        Integer shimmerCount = splitFindSplit.getList().getShimmerCount();
                        int iCoerceAtLeast = RangesKt.coerceAtLeast(shimmerCount != null ? shimmerCount.intValue() : 3, 1);
                        for (int i16 = 0; i16 < iCoerceAtLeast; i16++) {
                            arrayList.add(new FlattenSlot.Shimmer(shimmer, splitFindSplit.getList().getModifier(), INSTANCE.rowPosition(i16, iCoerceAtLeast), iHorizontalInsetDp, "sec_" + i10 + "_shimmer_" + i16, "flatten_shimmer"));
                        }
                    }
                    if (!splitFindSplit.getPost().isEmpty() && (column = splitFindSplit.getColumn()) != null && (columnCopy$default = LayoutComponent.Column.copy$default(column, null, null, null, null, null, null, null, null, null, null, splitFindSplit.getPost(), null, null, null, false, false, null, null, 261119, null)) != null) {
                        arrayList.add(new FlattenSlot.Subtree(i10, columnCopy$default, "sec_" + i10 + "_post", "post_" + strComponent2));
                    }
                }
            }
            bindValue2 = bindValue;
            loading2 = loading;
            i10 = i11;
        }
        return arrayList;
    }

    public final Split findSplit(LayoutComponent template) {
        Intrinsics.checkNotNullParameter(template, "template");
        if (template instanceof LayoutComponent.LazyList) {
            LayoutComponent.LazyList lazyList = (LayoutComponent.LazyList) template;
            if (isFlattenList(lazyList)) {
                return new Split(null, CollectionsKt.emptyList(), lazyList, CollectionsKt.emptyList());
            }
        }
        if (template instanceof LayoutComponent.Column) {
            LayoutComponent.Column column = (LayoutComponent.Column) template;
            Iterator<LayoutComponent> it2 = column.getChildren().iterator();
            int i10 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i10 = -1;
                    break;
                }
                LayoutComponent next = it2.next();
                if ((next instanceof LayoutComponent.LazyList) && INSTANCE.isFlattenList((LayoutComponent.LazyList) next)) {
                    break;
                }
                i10++;
            }
            if (i10 >= 0) {
                List list = CollectionsKt.toList(column.getChildren().subList(0, i10));
                LayoutComponent layoutComponent = column.getChildren().get(i10);
                Intrinsics.checkNotNull(layoutComponent, "null cannot be cast to non-null type com.paytm.sprint.sdk.sdui.engine.LayoutComponent.LazyList");
                return new Split(column, list, (LayoutComponent.LazyList) layoutComponent, CollectionsKt.toList(column.getChildren().subList(i10 + 1, column.getChildren().size())));
            }
        }
        return null;
    }

    public final int horizontalInsetDp(Split split) {
        ComponentModifier modifier;
        Intrinsics.checkNotNullParameter(split, "split");
        LayoutComponent.Column column = split.getColumn();
        if (column == null || (modifier = column.getModifier()) == null) {
            return 0;
        }
        return Math.max(horizontalInsetDp$horizontalDp(modifier.getPadding()), horizontalInsetDp$horizontalDp(modifier.getMargin()));
    }

    public final RowPosition rowPosition(int index, int count) {
        if (count <= 1) {
            return RowPosition.Single;
        }
        if (index <= 0) {
            return RowPosition.First;
        }
        return index >= count - 1 ? RowPosition.Last : RowPosition.Middle;
    }

    public final boolean templatesContainFlatten(LayoutComponent.LazyList master) {
        Intrinsics.checkNotNullParameter(master, "master");
        List listPlus = CollectionsKt.plus((Collection) master.getItemTemplates().values(), (Iterable) CollectionsKt.listOfNotNull(master.getItemTemplate()));
        if ((listPlus instanceof Collection) && listPlus.isEmpty()) {
            return false;
        }
        Iterator it2 = listPlus.iterator();
        while (it2.hasNext()) {
            if (INSTANCE.findSplit((LayoutComponent) it2.next()) != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean isFlattenList(LayoutComponent.LazyList list) {
        Intrinsics.checkNotNullParameter(list, "list");
        String lowerCase = list.getOrientation().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return !Intrinsics.areEqual(lowerCase, "horizontal") && StringsKt.equals(list.getNestedScrollMode(), SMGb.wGWLOP, true);
    }
}
