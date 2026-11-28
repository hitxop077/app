package com.paytm.sprint.sdk.debug;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u00142\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000e¨\u0006#"}, d2 = {"Lcom/paytm/sprint/sdk/debug/RenderSnapshot;", "", "components", "", "Lcom/paytm/sprint/sdk/debug/RenderTraceBuffer$ComponentRenders;", "sections", "Lcom/paytm/sprint/sdk/debug/RenderTraceBuffer$SectionEvent;", "slotRekeys", "Lcom/paytm/sprint/sdk/debug/RenderTraceBuffer$SlotRekey;", "sheetGeometry", "Lcom/paytm/sprint/sdk/debug/RenderTraceBuffer$SheetGeometryEntry;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/paytm/sprint/sdk/debug/RenderTraceBuffer$SheetGeometryEntry;)V", "getComponents", "()Ljava/util/List;", "getSections", "getSlotRekeys", "getSheetGeometry", "()Lcom/paytm/sprint/sdk/debug/RenderTraceBuffer$SheetGeometryEntry;", "isEmpty", "", "()Z", "outliers", "getOutliers", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RenderSnapshot {
    public static final int $stable = 8;
    private final List<RenderTraceBuffer.ComponentRenders> components;
    private final List<RenderTraceBuffer.SectionEvent> sections;
    private final RenderTraceBuffer.SheetGeometryEntry sheetGeometry;
    private final List<RenderTraceBuffer.SlotRekey> slotRekeys;

    public RenderSnapshot(List<RenderTraceBuffer.ComponentRenders> components, List<RenderTraceBuffer.SectionEvent> sections, List<RenderTraceBuffer.SlotRekey> slotRekeys, RenderTraceBuffer.SheetGeometryEntry sheetGeometryEntry) {
        Intrinsics.checkNotNullParameter(components, "components");
        Intrinsics.checkNotNullParameter(sections, "sections");
        Intrinsics.checkNotNullParameter(slotRekeys, "slotRekeys");
        this.components = components;
        this.sections = sections;
        this.slotRekeys = slotRekeys;
        this.sheetGeometry = sheetGeometryEntry;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RenderSnapshot copy$default(RenderSnapshot renderSnapshot, List list, List list2, List list3, RenderTraceBuffer.SheetGeometryEntry sheetGeometryEntry, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = renderSnapshot.components;
        }
        if ((i10 & 2) != 0) {
            list2 = renderSnapshot.sections;
        }
        if ((i10 & 4) != 0) {
            list3 = renderSnapshot.slotRekeys;
        }
        if ((i10 & 8) != 0) {
            sheetGeometryEntry = renderSnapshot.sheetGeometry;
        }
        return renderSnapshot.copy(list, list2, list3, sheetGeometryEntry);
    }

    public final List<RenderTraceBuffer.ComponentRenders> component1() {
        return this.components;
    }

    public final List<RenderTraceBuffer.SectionEvent> component2() {
        return this.sections;
    }

    public final List<RenderTraceBuffer.SlotRekey> component3() {
        return this.slotRekeys;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final RenderTraceBuffer.SheetGeometryEntry getSheetGeometry() {
        return this.sheetGeometry;
    }

    public final RenderSnapshot copy(List<RenderTraceBuffer.ComponentRenders> components, List<RenderTraceBuffer.SectionEvent> sections, List<RenderTraceBuffer.SlotRekey> slotRekeys, RenderTraceBuffer.SheetGeometryEntry sheetGeometry) {
        Intrinsics.checkNotNullParameter(components, "components");
        Intrinsics.checkNotNullParameter(sections, "sections");
        Intrinsics.checkNotNullParameter(slotRekeys, "slotRekeys");
        return new RenderSnapshot(components, sections, slotRekeys, sheetGeometry);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RenderSnapshot)) {
            return false;
        }
        RenderSnapshot renderSnapshot = (RenderSnapshot) other;
        return Intrinsics.areEqual(this.components, renderSnapshot.components) && Intrinsics.areEqual(this.sections, renderSnapshot.sections) && Intrinsics.areEqual(this.slotRekeys, renderSnapshot.slotRekeys) && Intrinsics.areEqual(this.sheetGeometry, renderSnapshot.sheetGeometry);
    }

    public final List<RenderTraceBuffer.ComponentRenders> getComponents() {
        return this.components;
    }

    public final List<RenderTraceBuffer.ComponentRenders> getOutliers() {
        List<RenderTraceBuffer.ComponentRenders> list = this.components;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((RenderTraceBuffer.ComponentRenders) obj).getOutlier()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final List<RenderTraceBuffer.SectionEvent> getSections() {
        return this.sections;
    }

    public final RenderTraceBuffer.SheetGeometryEntry getSheetGeometry() {
        return this.sheetGeometry;
    }

    public final List<RenderTraceBuffer.SlotRekey> getSlotRekeys() {
        return this.slotRekeys;
    }

    public int hashCode() {
        int iHashCode = ((((this.components.hashCode() * 31) + this.sections.hashCode()) * 31) + this.slotRekeys.hashCode()) * 31;
        RenderTraceBuffer.SheetGeometryEntry sheetGeometryEntry = this.sheetGeometry;
        return iHashCode + (sheetGeometryEntry == null ? 0 : sheetGeometryEntry.hashCode());
    }

    public final boolean isEmpty() {
        return this.components.isEmpty() && this.sections.isEmpty() && this.slotRekeys.isEmpty() && this.sheetGeometry == null;
    }

    public String toString() {
        return "RenderSnapshot(components=" + this.components + ", sections=" + this.sections + ", slotRekeys=" + this.slotRekeys + ", sheetGeometry=" + this.sheetGeometry + ")";
    }
}
