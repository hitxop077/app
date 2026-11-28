package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.common.ViewUtils;
import net.one97.storefront.databinding.ItemSmartIconButton2xnRootBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lnet/one97/storefront/view/viewholder/SFSmartIconButton2XN;", "Lnet/one97/storefront/view/viewholder/SFItemVHWithRV;", "Lnet/one97/storefront/databinding/ItemSmartIconButton2xnRootBinding;", "itemSmartIconButton2xnRootBinding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "<init>", "(Lnet/one97/storefront/databinding/ItemSmartIconButton2xnRootBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "", "doBinding", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "", "type", "Landroidx/recyclerview/widget/RecyclerView$VI3TfJlk;", "getLayoutManager", "(Ljava/lang/String;)Landroidx/recyclerview/widget/RecyclerView$VI3TfJlk;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "addItemDecoration", "(Landroidx/recyclerview/widget/RecyclerView;)V", "Lnet/one97/storefront/widgets/callback/CustomAction;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFSmartIconButton2XN extends SFItemVHWithRV {
    private static final int DEFAULT_SPAN_SIZE = 2;
    private final CustomAction customAction;
    public static final int $stable = CustomAction.$stable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFSmartIconButton2XN(ItemSmartIconButton2xnRootBinding itemSmartIconButton2xnRootBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(itemSmartIconButton2xnRootBinding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(itemSmartIconButton2xnRootBinding, "itemSmartIconButton2xnRootBinding");
        this.customAction = customAction;
    }

    @Override // net.one97.storefront.view.viewholder.SFItemVHWithRV
    public void addItemDecoration(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (recyclerView.getItemDecorationCount() == 0) {
            Context context = getContext();
            int i10 = R.drawable.rv_divider;
            Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, i10);
            Intrinsics.checkNotNull(drawableOsx7Pl0E);
            RecyclerView.U080F verticalDividerItemDecorator = new VerticalDividerItemDecorator(drawableOsx7Pl0E);
            Drawable drawableOsx7Pl0E2 = fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), i10);
            Intrinsics.checkNotNull(drawableOsx7Pl0E2);
            HorizontalDividerItemDecorator horizontalDividerItemDecorator = new HorizontalDividerItemDecorator(drawableOsx7Pl0E2, 2);
            horizontalDividerItemDecorator.setMarging(ViewUtils.convertDpToPixel(13.0f, getContext()), ViewUtils.convertDpToPixel(13.0f, getContext()), ViewUtils.convertDpToPixel(20.0f, getContext()), ViewUtils.convertDpToPixel(20.0f, getContext()));
            recyclerView.addItemDecoration(verticalDividerItemDecorator);
            recyclerView.addItemDecoration(horizontalDividerItemDecorator);
        }
    }

    @Override // net.one97.storefront.view.viewholder.SFItemVHWithRV, net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.doBinding(view);
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    @Override // net.one97.storefront.view.viewholder.SFItemVHWithRV
    public RecyclerView.VI3TfJlk getLayoutManager(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new GridLayoutManager(getContext(), 2);
    }
}
