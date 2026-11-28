package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.R;
import net.one97.storefront.databinding.LayoutWidgetWithSeparatorBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001/B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ+\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0019\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010!\u001a\u00020\f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0014¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b#\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b)\u0010*R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010+R\u0018\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00060"}, d2 = {"Lnet/one97/storefront/view/viewholder/SFIconTab3XN;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "Lnet/one97/storefront/databinding/LayoutWidgetWithSeparatorBinding;", "viewBinding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "<init>", "(Lnet/one97/storefront/databinding/LayoutWidgetWithSeparatorBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "configureRv", "(Landroidx/recyclerview/widget/RecyclerView;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "viewDataBinding", "setBgAndBorder", "(Lnet/one97/storefront/modal/sfcommon/View;Lnet/one97/storefront/databinding/LayoutWidgetWithSeparatorBinding;)V", "", "getDefaultBgColor", "()I", "Landroidx/databinding/VI3TfJlk;", "binding", "updateView", "(Lnet/one97/storefront/modal/sfcommon/View;Landroidx/databinding/VI3TfJlk;)V", "updateAdapter", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "Landroid/os/Bundle;", ScanNPayPaymentsConstants.KEY_BUNDLE, "Lnet/one97/storefront/view/viewholder/SFBaseViewHolder$IParentListProvider;", "parentListProvider", "doRebinding", "(Landroid/os/Bundle;Lnet/one97/storefront/modal/sfcommon/View;Lnet/one97/storefront/view/viewholder/SFBaseViewHolder$IParentListProvider;)V", "doBinding", "Lnet/one97/storefront/databinding/LayoutWidgetWithSeparatorBinding;", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "getGaListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "Lnet/one97/storefront/widgets/callback/CustomAction;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "Landroidx/recyclerview/widget/RecyclerView;", "Lnet/one97/storefront/view/viewholder/SFSmartIconButton3xNAdapter;", "adapter", "Lnet/one97/storefront/view/viewholder/SFSmartIconButton3xNAdapter;", "MarginItemDecoration", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFIconTab3XN extends ClickableRVChildViewHolder {
    public static final int $stable = 8;
    private SFSmartIconButton3xNAdapter adapter;
    private final CustomAction customAction;
    private final IGAHandlerListener gaListener;
    private final RecyclerView recyclerView;
    private final LayoutWidgetWithSeparatorBinding viewBinding;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017¨\u0006\u001b"}, d2 = {"Lnet/one97/storefront/view/viewholder/SFIconTab3XN$MarginItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$U080F;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", SFConstants.VIEW, "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$IMpOqqn;", "state", "", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$IMpOqqn;)V", "", "topMargin", "I", "getTopMargin", "()I", "setTopMargin", "(I)V", "interItem", "getInterItem", "setInterItem", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class MarginItemDecoration extends RecyclerView.U080F {
        public static final int $stable = 8;
        private int interItem;
        private int topMargin;

        public MarginItemDecoration(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.topMargin = (int) context.getResources().getDimension(R.dimen.dimen_12dp);
            this.interItem = ((int) context.getResources().getDimension(R.dimen.dimen_6dp)) / 2;
        }

        public final int getInterItem() {
            return this.interItem;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.U080F
        public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.IMpOqqn state) {
            Intrinsics.checkNotNullParameter(outRect, "outRect");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            super.getItemOffsets(outRect, view, parent, state);
            int childAdapterPosition = parent.getChildAdapterPosition(view);
            if (childAdapterPosition > 2) {
                outRect.top = this.topMargin;
            } else {
                outRect.top = 0;
            }
            int i10 = childAdapterPosition % 3;
            if (i10 == 0) {
                outRect.right = this.interItem;
            } else {
                if (i10 != 1) {
                    outRect.left = this.interItem;
                    return;
                }
                int i11 = this.interItem;
                outRect.left = i11;
                outRect.right = i11;
            }
        }

        public final int getTopMargin() {
            return this.topMargin;
        }

        public final void setInterItem(int i10) {
            this.interItem = i10;
        }

        public final void setTopMargin(int i10) {
            this.topMargin = i10;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFIconTab3XN(LayoutWidgetWithSeparatorBinding viewBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(viewBinding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        this.viewBinding = viewBinding;
        this.gaListener = iGAHandlerListener;
        this.customAction = customAction;
        RecyclerView accRv = viewBinding.accRv;
        Intrinsics.checkNotNullExpressionValue(accRv, "accRv");
        this.recyclerView = accRv;
        configureRv(accRv, iGAHandlerListener, customAction);
    }

    private final void configureRv(RecyclerView recyclerView, IGAHandlerListener gaListener, CustomAction customAction) {
        if (recyclerView.getItemDecorationCount() == 0) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            recyclerView.addItemDecoration(new MarginItemDecoration(context));
        }
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 3, 1, false));
        SFSmartIconButton3xNAdapter sFSmartIconButton3xNAdapter = new SFSmartIconButton3xNAdapter(null, gaListener, customAction);
        this.adapter = sFSmartIconButton3xNAdapter;
        recyclerView.setAdapter(sFSmartIconButton3xNAdapter);
        recyclerView.setItemAnimator(null);
    }

    private final int getDefaultBgColor() {
        return R.color.white;
    }

    private final void setBgAndBorder(net.one97.storefront.modal.sfcommon.View view, LayoutWidgetWithSeparatorBinding viewDataBinding) {
        View view2 = viewDataBinding.separatorTop;
        MetaLayout metaLayout = view.getmMetaLayout();
        String separatorTop = metaLayout != null ? metaLayout.getSeparatorTop() : null;
        Context context = this.itemView.getContext();
        int i10 = R.color.transparent;
        view2.setBackgroundColor(SFSColorUtils.getParsedColor(separatorTop, context, i10));
        View view3 = viewDataBinding.separatorBottom;
        MetaLayout metaLayout2 = view.getmMetaLayout();
        view3.setBackgroundColor(SFSColorUtils.getParsedColor(metaLayout2 != null ? metaLayout2.getSeparatorBottom() : null, this.itemView.getContext(), i10));
        MetaLayout metaLayout3 = view.getmMetaLayout();
        this.viewBinding.accLlParent.setBackgroundColor(SFSColorUtils.getParsedColor(metaLayout3 != null ? metaLayout3.getBgColor() : null, getContext(), getDefaultBgColor()));
    }

    private final void updateAdapter(net.one97.storefront.modal.sfcommon.View view) {
        SFSmartIconButton3xNAdapter sFSmartIconButton3xNAdapter = this.adapter;
        if (sFSmartIconButton3xNAdapter != null) {
            sFSmartIconButton3xNAdapter.setData(view, view.getItems(), view.getId());
        }
        setGAData(view.getGaData());
    }

    private final void updateView(net.one97.storefront.modal.sfcommon.View view, androidx.databinding.VI3TfJlk binding) {
        if (binding != null) {
            binding.setVariable(net.one97.paytm.common.widgets.RFQ3AA8.ivfTYNl, view);
        }
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(net.one97.storefront.modal.sfcommon.View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.doBinding(view);
        updateAdapter(view);
        updateView(view, this.viewBinding);
        setBgAndBorder(view, this.viewBinding);
        this.viewBinding.executePendingBindings();
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doRebinding(Bundle bundle, net.one97.storefront.modal.sfcommon.View view, SFBaseViewHolder.IParentListProvider parentListProvider) {
        super.doRebinding(bundle, view, parentListProvider);
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final IGAHandlerListener getGaListener() {
        return this.gaListener;
    }
}
