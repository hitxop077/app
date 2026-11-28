package net.one97.storefront.modal;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.view.viewholder.SFBaseViewHolder;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u0015\u0010\u0016\u001a\n \u0018*\u0004\u0018\u00010\u00170\u0017H\u0016¢\u0006\u0002\u0010\u0019R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lnet/one97/storefront/modal/SFPulseTaskModel;", "", "vh", "Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "calback", "Lkotlin/Function0;", "", "<init>", "(Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;Lnet/one97/storefront/modal/sfcommon/Item;Lkotlin/jvm/functions/Function0;)V", "getVh", "()Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;", "getItem", "()Lnet/one97/storefront/modal/sfcommon/Item;", "getCalback", "()Lkotlin/jvm/functions/Function0;", "hashCode", "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "toString", "", "kotlin.jvm.PlatformType", "()Ljava/lang/String;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFPulseTaskModel {
    public static final int $stable = 8;
    private final Function0<Unit> calback;
    private final Item item;
    private final SFBaseViewHolder vh;

    public SFPulseTaskModel(SFBaseViewHolder vh2, Item item, Function0<Unit> calback) {
        Intrinsics.checkNotNullParameter(vh2, "vh");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(calback, "calback");
        this.vh = vh2;
        this.item = item;
        this.calback = calback;
    }

    public boolean equals(Object other) {
        return (other instanceof SFPulseTaskModel) && this.item.equals(((SFPulseTaskModel) other).item);
    }

    public final Function0<Unit> getCalback() {
        return this.calback;
    }

    public final Item getItem() {
        return this.item;
    }

    public final SFBaseViewHolder getVh() {
        return this.vh;
    }

    public int hashCode() {
        return this.item.hashCode();
    }

    public String toString() {
        return this.item.getmName();
    }
}
