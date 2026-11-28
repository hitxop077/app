package net.one97.storefront.widgets.component.tooltip;

import com.google.android.gms.common.data.kSd.tqdchUKWAvwgVj;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.viewholder.interfaces.IToolTipViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lnet/one97/storefront/widgets/component/tooltip/SFTooltipViewTaskModel;", "Lnet/one97/storefront/widgets/component/tooltip/SFTooltipTaskModel;", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "id", "", "vh", "Lnet/one97/storefront/view/viewholder/interfaces/IToolTipViewHolder;", "position", "", "<init>", "(Lnet/one97/storefront/modal/sfcommon/View;Ljava/lang/String;Lnet/one97/storefront/view/viewholder/interfaces/IToolTipViewHolder;I)V", "getView", "()Lnet/one97/storefront/modal/sfcommon/View;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFTooltipViewTaskModel extends SFTooltipTaskModel {
    public static final int $stable = 8;
    private final View view;

    public final View getView() {
        return this.view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFTooltipViewTaskModel(View view, String str, IToolTipViewHolder<?> vh2, int i10) {
        super(str, vh2, i10, -1);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(str, tqdchUKWAvwgVj.FICNZMGjaQ);
        Intrinsics.checkNotNullParameter(vh2, "vh");
        this.view = view;
    }
}
