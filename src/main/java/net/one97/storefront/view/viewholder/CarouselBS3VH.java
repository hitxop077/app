package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.databinding.LytBannerItemBinding;
import net.one97.storefront.databinding.LytRvBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.DataBindingUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.adapter.DiffItemAdapter;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001aB#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\f\u001a\u00020\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lnet/one97/storefront/view/viewholder/CarouselBS3VH;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "binding", "Lnet/one97/storefront/databinding/LytRvBinding;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(Lnet/one97/storefront/databinding/LytRvBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "getBinding", "()Lnet/one97/storefront/databinding/LytRvBinding;", "adapter", "Lnet/one97/storefront/view/viewholder/CarouselBS3VH$CarouselBS3Adapter;", "getAdapter", "()Lnet/one97/storefront/view/viewholder/CarouselBS3VH$CarouselBS3Adapter;", "adapter$delegate", "Lkotlin/Lazy;", "getWidgetView", "Landroid/view/View;", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "doBinding", "", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "CarouselBS3Adapter", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CarouselBS3VH extends ClickableRVChildViewHolder {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    private final Lazy adapter;
    private final LytRvBinding binding;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0011H\u0016J\b\u0010\u0016\u001a\u00020\u0011H\u0016R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lnet/one97/storefront/view/viewholder/CarouselBS3VH$CarouselBS3Adapter;", "Lnet/one97/storefront/view/adapter/DiffItemAdapter;", "Lnet/one97/storefront/view/viewholder/CarouselBS3Item;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "getGaListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "", "holder", "position", "getItemCount", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class CarouselBS3Adapter extends DiffItemAdapter<CarouselBS3Item> {
        public static final int $stable = 8;
        private final CustomAction customAction;
        private final IGAHandlerListener gaListener;

        public CarouselBS3Adapter(IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
            super(null, 1, null);
            this.gaListener = iGAHandlerListener;
            this.customAction = customAction;
        }

        public final CustomAction getCustomAction() {
            return this.customAction;
        }

        public final IGAHandlerListener getGaListener() {
            return this.gaListener;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemCount() {
            return getItems().size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public void onBindViewHolder(CarouselBS3Item holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            holder.bindItem(getItems().get(position), getView(), position);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public CarouselBS3Item onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            androidx.databinding.VI3TfJlk viewBinding = DataBindingUtils.getViewBinding(parent, R.layout.lyt_banner_item);
            Intrinsics.checkNotNullExpressionValue(viewBinding, "getViewBinding(...)");
            return new CarouselBS3Item((LytBannerItemBinding) viewBinding, this.gaListener, this.customAction);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarouselBS3VH(LytRvBinding binding, final IGAHandlerListener iGAHandlerListener, final CustomAction customAction) {
        super(binding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        this.adapter = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.view.viewholder.Gyx10a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CarouselBS3VH.adapter_delegate$lambda$0(iGAHandlerListener, customAction);
            }
        });
        binding.accRvThinBanner.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        binding.accRvThinBanner.setAdapter(getAdapter());
        binding.accRvThinBanner.setClipToPadding(false);
        binding.accRvThinBanner.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        RecyclerView recyclerView = binding.accRvThinBanner;
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        recyclerView.setPadding((int) widgetUtil.getWLeftRightMarginV2(), ((int) widgetUtil.getWTopBottomMarginV2()) * 2, binding.accRvThinBanner.getPaddingRight(), ((int) widgetUtil.getWTopBottomMarginV2()) * 2);
        SFUtils sFUtils = SFUtils.INSTANCE;
        RecyclerView accRvThinBanner = binding.accRvThinBanner;
        Intrinsics.checkNotNullExpressionValue(accRvThinBanner, "accRvThinBanner");
        SFUtils.setScrollObserverForImpression$default(sFUtils, customAction, accRvThinBanner, null, null, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CarouselBS3Adapter adapter_delegate$lambda$0(IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        return new CarouselBS3Adapter(iGAHandlerListener, customAction);
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.doBinding(view);
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        RecyclerView accRvThinBanner = this.binding.accRvThinBanner;
        Intrinsics.checkNotNullExpressionValue(accRvThinBanner, "accRvThinBanner");
        WidgetUtil.setBgAndRadiusV2$default(widgetUtil, view, context, accRvThinBanner, null, 8, null);
        DiffItemAdapter.updateItems$default(getAdapter(), view.getItems(), view, null, 4, null);
    }

    public final CarouselBS3Adapter getAdapter() {
        return (CarouselBS3Adapter) this.adapter.getValue();
    }

    public final LytRvBinding getBinding() {
        return this.binding;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public android.view.View getWidgetView(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return this.binding.accRvThinBanner;
    }
}
