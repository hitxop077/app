package net.one97.storefront.customviews;

import android.content.Context;
import android.util.AttributeSet;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.SFBaseViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lnet/one97/storefront/customviews/SFImageView;", "Lnet/one97/storefront/sfbaseviews/SFBaseImageView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "parentVH", "Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;", "getParentVH", "()Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;", "setParentVH", "(Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;)V", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFImageView extends SFBaseImageView {
    public static final int $stable = 8;
    public SFBaseViewHolder parentVH;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SFImageView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final SFBaseViewHolder getParentVH() {
        SFBaseViewHolder sFBaseViewHolder = this.parentVH;
        if (sFBaseViewHolder != null) {
            return sFBaseViewHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parentVH");
        return null;
    }

    public final void setParentVH(SFBaseViewHolder sFBaseViewHolder) {
        Intrinsics.checkNotNullParameter(sFBaseViewHolder, "<set-?>");
        this.parentVH = sFBaseViewHolder;
    }

    public /* synthetic */ SFImageView(Context context, AttributeSet attributeSet, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
