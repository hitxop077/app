package net.one97.storefront.view.viewholder;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ4\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0014\u0010\rJ\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\r\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001f\u0010\r\"\u0004\b \u0010\u001e¨\u0006!"}, d2 = {"Lnet/one97/storefront/view/viewholder/MeasuredRow;", "", "", "Landroidx/compose/ui/layout/CuakH3s9;", "items", "", p497q7.SFMiYa.WIDTH, "height", "<init>", "(Ljava/util/List;II)V", "component1", "()Ljava/util/List;", "component2", "()I", "component3", "copy", "(Ljava/util/List;II)Lnet/one97/storefront/view/viewholder/MeasuredRow;", "", "toString", "()Ljava/lang/String;", "hashCode", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getItems", "I", "getWidth", "setWidth", "(I)V", "getHeight", "setHeight", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class MeasuredRow {
    private int height;
    private final List<androidx.compose.ui.layout.CuakH3s9> items;
    private int width;

    public MeasuredRow(List<androidx.compose.ui.layout.CuakH3s9> items, int i10, int i11) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.items = items;
        this.width = i10;
        this.height = i11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MeasuredRow copy$default(MeasuredRow measuredRow, List list, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            list = measuredRow.items;
        }
        if ((i12 & 2) != 0) {
            i10 = measuredRow.width;
        }
        if ((i12 & 4) != 0) {
            i11 = measuredRow.height;
        }
        return measuredRow.copy(list, i10, i11);
    }

    public final List<androidx.compose.ui.layout.CuakH3s9> component1() {
        return this.items;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    public final MeasuredRow copy(List<androidx.compose.ui.layout.CuakH3s9> items, int width, int height) {
        Intrinsics.checkNotNullParameter(items, "items");
        return new MeasuredRow(items, width, height);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MeasuredRow)) {
            return false;
        }
        MeasuredRow measuredRow = (MeasuredRow) other;
        return Intrinsics.areEqual(this.items, measuredRow.items) && this.width == measuredRow.width && this.height == measuredRow.height;
    }

    public final int getHeight() {
        return this.height;
    }

    public final List<androidx.compose.ui.layout.CuakH3s9> getItems() {
        return this.items;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        return (((this.items.hashCode() * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.height);
    }

    public final void setHeight(int i10) {
        this.height = i10;
    }

    public final void setWidth(int i10) {
        this.width = i10;
    }

    public String toString() {
        return "MeasuredRow(items=" + this.items + ", width=" + this.width + ", height=" + this.height + ")";
    }
}
