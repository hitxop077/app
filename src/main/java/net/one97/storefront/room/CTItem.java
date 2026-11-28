package net.one97.storefront.room;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lnet/one97/storefront/room/CTItem;", "", "pageid", "", "items", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "<init>", "(JLjava/util/List;)V", "getPageid", "()J", "setPageid", "(J)V", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CTItem {
    public static final int $stable = 8;
    private List<? extends Item> items;
    private long pageid;

    public CTItem(long j10, List<? extends Item> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.pageid = j10;
        this.items = items;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CTItem copy$default(CTItem cTItem, long j10, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = cTItem.pageid;
        }
        if ((i10 & 2) != 0) {
            list = cTItem.items;
        }
        return cTItem.copy(j10, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getPageid() {
        return this.pageid;
    }

    public final List<Item> component2() {
        return this.items;
    }

    public final CTItem copy(long pageid, List<? extends Item> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        return new CTItem(pageid, items);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CTItem)) {
            return false;
        }
        CTItem cTItem = (CTItem) other;
        return this.pageid == cTItem.pageid && Intrinsics.areEqual(this.items, cTItem.items);
    }

    public final List<Item> getItems() {
        return this.items;
    }

    public final long getPageid() {
        return this.pageid;
    }

    public int hashCode() {
        return (Long.hashCode(this.pageid) * 31) + this.items.hashCode();
    }

    public final void setItems(List<? extends Item> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.items = list;
    }

    public final void setPageid(long j10) {
        this.pageid = j10;
    }

    public String toString() {
        return "CTItem(pageid=" + this.pageid + ", items=" + this.items + ")";
    }
}
