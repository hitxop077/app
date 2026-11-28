package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.provider.zRw.YiyAhAFssd;
import p012a8.QSF.unxpZGuGQEiNMG;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\n\u000b\f\rB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007\u0082\u0001\u0004\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/FlattenSlot;", "", "<init>", "()V", "key", "", "getKey", "()Ljava/lang/String;", p497q7.SFMiYa.WX_CONTENT_TYPE, "getContentType", "Whole", "Subtree", "Row", "Shimmer", "Lcom/paytm/sprint/sdk/sdui/engine/FlattenSlot$Row;", "Lcom/paytm/sprint/sdk/sdui/engine/FlattenSlot$Shimmer;", "Lcom/paytm/sprint/sdk/sdui/engine/FlattenSlot$Subtree;", "Lcom/paytm/sprint/sdk/sdui/engine/FlattenSlot$Whole;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class FlattenSlot {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\t\u0010\"\u001a\u00020\nHÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\rHÆ\u0003J\t\u0010%\u001a\u00020\rHÆ\u0003JY\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020\u0005HÖ\u0001J\t\u0010,\u001a\u00020\rHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u000e\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001c¨\u0006-"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/FlattenSlot$Row;", "Lcom/paytm/sprint/sdk/sdui/engine/FlattenSlot;", "flattenList", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyList;", "rowIndex", "", "rowCount", "rowTemplate", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "position", "Lcom/paytm/sprint/sdk/sdui/engine/FlattenListPolicy$RowPosition;", "horizontalInsetDp", "key", "", p497q7.SFMiYa.WX_CONTENT_TYPE, "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyList;IILcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;Lcom/paytm/sprint/sdk/sdui/engine/FlattenListPolicy$RowPosition;ILjava/lang/String;Ljava/lang/String;)V", "getFlattenList", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyList;", "getRowIndex", "()I", "getRowCount", "getRowTemplate", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getPosition", "()Lcom/paytm/sprint/sdk/sdui/engine/FlattenListPolicy$RowPosition;", "getHorizontalInsetDp", "getKey", "()Ljava/lang/String;", "getContentType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Row extends FlattenSlot {
        public static final int $stable = 0;
        private final String contentType;
        private final LayoutComponent.LazyList flattenList;
        private final int horizontalInsetDp;
        private final String key;
        private final FlattenListPolicy.RowPosition position;
        private final int rowCount;
        private final int rowIndex;
        private final LayoutComponent rowTemplate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Row(LayoutComponent.LazyList flattenList, int i10, int i11, LayoutComponent rowTemplate, FlattenListPolicy.RowPosition position, int i12, String key, String contentType) {
            super(null);
            Intrinsics.checkNotNullParameter(flattenList, "flattenList");
            Intrinsics.checkNotNullParameter(rowTemplate, "rowTemplate");
            Intrinsics.checkNotNullParameter(position, "position");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            this.flattenList = flattenList;
            this.rowIndex = i10;
            this.rowCount = i11;
            this.rowTemplate = rowTemplate;
            this.position = position;
            this.horizontalInsetDp = i12;
            this.key = key;
            this.contentType = contentType;
        }

        public static /* synthetic */ Row copy$default(Row row, LayoutComponent.LazyList lazyList, int i10, int i11, LayoutComponent layoutComponent, FlattenListPolicy.RowPosition rowPosition, int i12, String str, String str2, int i13, Object obj) {
            if ((i13 & 1) != 0) {
                lazyList = row.flattenList;
            }
            if ((i13 & 2) != 0) {
                i10 = row.rowIndex;
            }
            if ((i13 & 4) != 0) {
                i11 = row.rowCount;
            }
            if ((i13 & 8) != 0) {
                layoutComponent = row.rowTemplate;
            }
            if ((i13 & 16) != 0) {
                rowPosition = row.position;
            }
            if ((i13 & 32) != 0) {
                i12 = row.horizontalInsetDp;
            }
            if ((i13 & 64) != 0) {
                str = row.key;
            }
            if ((i13 & 128) != 0) {
                str2 = row.contentType;
            }
            String str3 = str;
            String str4 = str2;
            FlattenListPolicy.RowPosition rowPosition2 = rowPosition;
            int i14 = i12;
            return row.copy(lazyList, i10, i11, layoutComponent, rowPosition2, i14, str3, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LayoutComponent.LazyList getFlattenList() {
            return this.flattenList;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getRowIndex() {
            return this.rowIndex;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getRowCount() {
            return this.rowCount;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final LayoutComponent getRowTemplate() {
            return this.rowTemplate;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final FlattenListPolicy.RowPosition getPosition() {
            return this.position;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getHorizontalInsetDp() {
            return this.horizontalInsetDp;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getContentType() {
            return this.contentType;
        }

        public final Row copy(LayoutComponent.LazyList flattenList, int rowIndex, int rowCount, LayoutComponent rowTemplate, FlattenListPolicy.RowPosition position, int horizontalInsetDp, String key, String contentType) {
            Intrinsics.checkNotNullParameter(flattenList, "flattenList");
            Intrinsics.checkNotNullParameter(rowTemplate, "rowTemplate");
            Intrinsics.checkNotNullParameter(position, "position");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            return new Row(flattenList, rowIndex, rowCount, rowTemplate, position, horizontalInsetDp, key, contentType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Row)) {
                return false;
            }
            Row row = (Row) other;
            return Intrinsics.areEqual(this.flattenList, row.flattenList) && this.rowIndex == row.rowIndex && this.rowCount == row.rowCount && Intrinsics.areEqual(this.rowTemplate, row.rowTemplate) && this.position == row.position && this.horizontalInsetDp == row.horizontalInsetDp && Intrinsics.areEqual(this.key, row.key) && Intrinsics.areEqual(this.contentType, row.contentType);
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.FlattenSlot
        public String getContentType() {
            return this.contentType;
        }

        public final LayoutComponent.LazyList getFlattenList() {
            return this.flattenList;
        }

        public final int getHorizontalInsetDp() {
            return this.horizontalInsetDp;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.FlattenSlot
        public String getKey() {
            return this.key;
        }

        public final FlattenListPolicy.RowPosition getPosition() {
            return this.position;
        }

        public final int getRowCount() {
            return this.rowCount;
        }

        public final int getRowIndex() {
            return this.rowIndex;
        }

        public final LayoutComponent getRowTemplate() {
            return this.rowTemplate;
        }

        public int hashCode() {
            return (((((((((((((this.flattenList.hashCode() * 31) + Integer.hashCode(this.rowIndex)) * 31) + Integer.hashCode(this.rowCount)) * 31) + this.rowTemplate.hashCode()) * 31) + this.position.hashCode()) * 31) + Integer.hashCode(this.horizontalInsetDp)) * 31) + this.key.hashCode()) * 31) + this.contentType.hashCode();
        }

        public String toString() {
            return unxpZGuGQEiNMG.usRwFKR + this.flattenList + ", rowIndex=" + this.rowIndex + ", rowCount=" + this.rowCount + ", rowTemplate=" + this.rowTemplate + ", position=" + this.position + ", horizontalInsetDp=" + this.horizontalInsetDp + ", key=" + this.key + ", contentType=" + this.contentType + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÆ\u0003JG\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020\tHÖ\u0001J\t\u0010&\u001a\u00020\u000bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\f\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018¨\u0006'"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/FlattenSlot$Shimmer;", "Lcom/paytm/sprint/sdk/sdui/engine/FlattenSlot;", "shimmer", "Lcom/paytm/sprint/sdk/sdui/engine/ShimmerConfig;", "listModifier", "Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "position", "Lcom/paytm/sprint/sdk/sdui/engine/FlattenListPolicy$RowPosition;", "horizontalInsetDp", "", "key", "", p497q7.SFMiYa.WX_CONTENT_TYPE, "<init>", "(Lcom/paytm/sprint/sdk/sdui/engine/ShimmerConfig;Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;Lcom/paytm/sprint/sdk/sdui/engine/FlattenListPolicy$RowPosition;ILjava/lang/String;Ljava/lang/String;)V", "getShimmer", "()Lcom/paytm/sprint/sdk/sdui/engine/ShimmerConfig;", "getListModifier", "()Lcom/paytm/sprint/sdk/sdui/engine/ComponentModifier;", "getPosition", "()Lcom/paytm/sprint/sdk/sdui/engine/FlattenListPolicy$RowPosition;", "getHorizontalInsetDp", "()I", "getKey", "()Ljava/lang/String;", "getContentType", "component1", "component2", "component3", "component4", "component5", "component6", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Shimmer extends FlattenSlot {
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

        public static /* synthetic */ Shimmer copy$default(Shimmer shimmer, ShimmerConfig shimmerConfig, ComponentModifier componentModifier, FlattenListPolicy.RowPosition rowPosition, int i10, String str, String str2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                shimmerConfig = shimmer.shimmer;
            }
            if ((i11 & 2) != 0) {
                componentModifier = shimmer.listModifier;
            }
            if ((i11 & 4) != 0) {
                rowPosition = shimmer.position;
            }
            if ((i11 & 8) != 0) {
                i10 = shimmer.horizontalInsetDp;
            }
            if ((i11 & 16) != 0) {
                str = shimmer.key;
            }
            if ((i11 & 32) != 0) {
                str2 = shimmer.contentType;
            }
            String str3 = str;
            String str4 = str2;
            return shimmer.copy(shimmerConfig, componentModifier, rowPosition, i10, str3, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ShimmerConfig getShimmer() {
            return this.shimmer;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final ComponentModifier getListModifier() {
            return this.listModifier;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final FlattenListPolicy.RowPosition getPosition() {
            return this.position;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getHorizontalInsetDp() {
            return this.horizontalInsetDp;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getContentType() {
            return this.contentType;
        }

        public final Shimmer copy(ShimmerConfig shimmer, ComponentModifier listModifier, FlattenListPolicy.RowPosition position, int horizontalInsetDp, String key, String contentType) {
            Intrinsics.checkNotNullParameter(shimmer, "shimmer");
            Intrinsics.checkNotNullParameter(position, "position");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            return new Shimmer(shimmer, listModifier, position, horizontalInsetDp, key, contentType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Shimmer)) {
                return false;
            }
            Shimmer shimmer = (Shimmer) other;
            return Intrinsics.areEqual(this.shimmer, shimmer.shimmer) && Intrinsics.areEqual(this.listModifier, shimmer.listModifier) && this.position == shimmer.position && this.horizontalInsetDp == shimmer.horizontalInsetDp && Intrinsics.areEqual(this.key, shimmer.key) && Intrinsics.areEqual(this.contentType, shimmer.contentType);
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.FlattenSlot
        public String getContentType() {
            return this.contentType;
        }

        public final int getHorizontalInsetDp() {
            return this.horizontalInsetDp;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.FlattenSlot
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

        public int hashCode() {
            int iHashCode = this.shimmer.hashCode() * 31;
            ComponentModifier componentModifier = this.listModifier;
            return ((((((((iHashCode + (componentModifier == null ? 0 : componentModifier.hashCode())) * 31) + this.position.hashCode()) * 31) + Integer.hashCode(this.horizontalInsetDp)) * 31) + this.key.hashCode()) * 31) + this.contentType.hashCode();
        }

        public String toString() {
            return "Shimmer(shimmer=" + this.shimmer + ", listModifier=" + this.listModifier + ", position=" + this.position + ", horizontalInsetDp=" + this.horizontalInsetDp + ", key=" + this.key + ", contentType=" + this.contentType + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\b\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/FlattenSlot$Subtree;", "Lcom/paytm/sprint/sdk/sdui/engine/FlattenSlot;", "sectionIndex", "", "subtree", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "key", "", p497q7.SFMiYa.WX_CONTENT_TYPE, "<init>", "(ILcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;Ljava/lang/String;Ljava/lang/String;)V", "getSectionIndex", "()I", "getSubtree", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getKey", "()Ljava/lang/String;", "getContentType", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Subtree extends FlattenSlot {
        public static final int $stable = 0;
        private final String contentType;
        private final String key;
        private final int sectionIndex;
        private final LayoutComponent subtree;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Subtree(int i10, LayoutComponent subtree, String key, String contentType) {
            super(null);
            Intrinsics.checkNotNullParameter(subtree, "subtree");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            this.sectionIndex = i10;
            this.subtree = subtree;
            this.key = key;
            this.contentType = contentType;
        }

        public static /* synthetic */ Subtree copy$default(Subtree subtree, int i10, LayoutComponent layoutComponent, String str, String str2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = subtree.sectionIndex;
            }
            if ((i11 & 2) != 0) {
                layoutComponent = subtree.subtree;
            }
            if ((i11 & 4) != 0) {
                str = subtree.key;
            }
            if ((i11 & 8) != 0) {
                str2 = subtree.contentType;
            }
            return subtree.copy(i10, layoutComponent, str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getSectionIndex() {
            return this.sectionIndex;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LayoutComponent getSubtree() {
            return this.subtree;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getContentType() {
            return this.contentType;
        }

        public final Subtree copy(int sectionIndex, LayoutComponent subtree, String key, String contentType) {
            Intrinsics.checkNotNullParameter(subtree, "subtree");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            return new Subtree(sectionIndex, subtree, key, contentType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Subtree)) {
                return false;
            }
            Subtree subtree = (Subtree) other;
            return this.sectionIndex == subtree.sectionIndex && Intrinsics.areEqual(this.subtree, subtree.subtree) && Intrinsics.areEqual(this.key, subtree.key) && Intrinsics.areEqual(this.contentType, subtree.contentType);
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.FlattenSlot
        public String getContentType() {
            return this.contentType;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.FlattenSlot
        public String getKey() {
            return this.key;
        }

        public final int getSectionIndex() {
            return this.sectionIndex;
        }

        public final LayoutComponent getSubtree() {
            return this.subtree;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.sectionIndex) * 31) + this.subtree.hashCode()) * 31) + this.key.hashCode()) * 31) + this.contentType.hashCode();
        }

        public String toString() {
            return YiyAhAFssd.hfTyI + this.sectionIndex + ", subtree=" + this.subtree + ", key=" + this.key + ", contentType=" + this.contentType + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\b\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/FlattenSlot$Whole;", "Lcom/paytm/sprint/sdk/sdui/engine/FlattenSlot;", "sectionIndex", "", "template", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "key", "", p497q7.SFMiYa.WX_CONTENT_TYPE, "<init>", "(ILcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;Ljava/lang/String;Ljava/lang/String;)V", "getSectionIndex", "()I", "getTemplate", "()Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "getKey", "()Ljava/lang/String;", "getContentType", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Whole extends FlattenSlot {
        public static final int $stable = 0;
        private final String contentType;
        private final String key;
        private final int sectionIndex;
        private final LayoutComponent template;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Whole(int i10, LayoutComponent template, String key, String contentType) {
            super(null);
            Intrinsics.checkNotNullParameter(template, "template");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            this.sectionIndex = i10;
            this.template = template;
            this.key = key;
            this.contentType = contentType;
        }

        public static /* synthetic */ Whole copy$default(Whole whole, int i10, LayoutComponent layoutComponent, String str, String str2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = whole.sectionIndex;
            }
            if ((i11 & 2) != 0) {
                layoutComponent = whole.template;
            }
            if ((i11 & 4) != 0) {
                str = whole.key;
            }
            if ((i11 & 8) != 0) {
                str2 = whole.contentType;
            }
            return whole.copy(i10, layoutComponent, str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getSectionIndex() {
            return this.sectionIndex;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LayoutComponent getTemplate() {
            return this.template;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getContentType() {
            return this.contentType;
        }

        public final Whole copy(int sectionIndex, LayoutComponent template, String key, String contentType) {
            Intrinsics.checkNotNullParameter(template, "template");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            return new Whole(sectionIndex, template, key, contentType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Whole)) {
                return false;
            }
            Whole whole = (Whole) other;
            return this.sectionIndex == whole.sectionIndex && Intrinsics.areEqual(this.template, whole.template) && Intrinsics.areEqual(this.key, whole.key) && Intrinsics.areEqual(this.contentType, whole.contentType);
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.FlattenSlot
        public String getContentType() {
            return this.contentType;
        }

        @Override // com.paytm.sprint.sdk.sdui.engine.FlattenSlot
        public String getKey() {
            return this.key;
        }

        public final int getSectionIndex() {
            return this.sectionIndex;
        }

        public final LayoutComponent getTemplate() {
            return this.template;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.sectionIndex) * 31) + this.template.hashCode()) * 31) + this.key.hashCode()) * 31) + this.contentType.hashCode();
        }

        public String toString() {
            return "Whole(sectionIndex=" + this.sectionIndex + ", template=" + this.template + ", key=" + this.key + ", contentType=" + this.contentType + ")";
        }
    }

    public /* synthetic */ FlattenSlot(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String getContentType();

    public abstract String getKey();

    private FlattenSlot() {
    }
}
