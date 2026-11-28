package net.one97.storefront.widgets.component.tooltip;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.view.viewholder.interfaces.IToolTipViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0000H\u0096\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012¨\u0006\u0017"}, d2 = {"Lnet/one97/storefront/widgets/component/tooltip/SFTooltipTaskModel;", "", "id", "", "vh", "Lnet/one97/storefront/view/viewholder/interfaces/IToolTipViewHolder;", "viewPos", "", "itemPos", "<init>", "(Ljava/lang/String;Lnet/one97/storefront/view/viewholder/interfaces/IToolTipViewHolder;II)V", "getId", "()Ljava/lang/String;", "getVh", "()Lnet/one97/storefront/view/viewholder/interfaces/IToolTipViewHolder;", "getViewPos", "()I", "setViewPos", "(I)V", "getItemPos", "setItemPos", "compareTo", StateTabSnapshotBuilder.GROUP_OTHER, "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class SFTooltipTaskModel implements Comparable<SFTooltipTaskModel> {
    public static final int $stable = 8;
    private final String id;
    private int itemPos;
    private final IToolTipViewHolder<?> vh;
    private int viewPos;

    public SFTooltipTaskModel(String id2, IToolTipViewHolder<?> vh2, int i10, int i11) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(vh2, "vh");
        this.id = id2;
        this.vh = vh2;
        this.viewPos = i10;
        this.itemPos = i11;
    }

    public final String getId() {
        return this.id;
    }

    public final int getItemPos() {
        return this.itemPos;
    }

    public final IToolTipViewHolder<?> getVh() {
        return this.vh;
    }

    public final int getViewPos() {
        return this.viewPos;
    }

    public final void setItemPos(int i10) {
        this.itemPos = i10;
    }

    public final void setViewPos(int i10) {
        this.viewPos = i10;
    }

    @Override // java.lang.Comparable
    public int compareTo(SFTooltipTaskModel other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int i10 = this.viewPos;
        int i11 = other.viewPos;
        return i10 != i11 ? i10 - i11 : this.itemPos - other.itemPos;
    }
}
