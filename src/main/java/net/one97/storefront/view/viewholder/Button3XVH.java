package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.databinding.LayoutButton3xBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Header;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.adapter.Button3XAdapter;
import net.one97.storefront.view.fragment.SFTabbed1Fragment;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import net.one97.storefront.widgets.callback.ISFContainerDataProvider;
import net.one97.storefront.widgets.callback.SFListener;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000k\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0004*\u0001;\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b \u0010\u000fJ\u0017\u0010!\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b!\u0010\u000fJ\u0017\u0010\"\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\"\u0010\u000fJ\u0019\u0010#\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b#\u0010\u000fJ\u0017\u0010$\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b&\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010-\u001a\u0004\b.\u0010/R\u0018\u00100\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00103\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u001b\u0010:\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0016\u0010<\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006>"}, d2 = {"Lnet/one97/storefront/view/viewholder/Button3XVH;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "Lnet/one97/storefront/view/viewholder/OnButton3XClickListener;", "Lnet/one97/storefront/databinding/LayoutButton3xBinding;", "binding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "<init>", "(Lnet/one97/storefront/databinding/LayoutButton3xBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "", "updateData", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "setHeaderImage", "Landroidx/recyclerview/widget/RecyclerView$VI3TfJlk;", "getLayoutManager", "()Landroidx/recyclerview/widget/RecyclerView$VI3TfJlk;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "addItemDecoration", "(Landroidx/recyclerview/widget/RecyclerView;)V", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "Landroid/view/View;", "getWidgetView", "(Lnet/one97/storefront/modal/sfcommon/Item;)Landroid/view/View;", "Landroid/widget/ImageView;", "getChildVHImageView", "()Landroid/widget/ImageView;", "doBinding", "startShimmer", "stopShimmer", "handleHeaderClick", "onRefreshClick", "(Lnet/one97/storefront/modal/sfcommon/Item;)V", "inValidConfig", "Lnet/one97/storefront/databinding/LayoutButton3xBinding;", "getBinding", "()Lnet/one97/storefront/databinding/LayoutButton3xBinding;", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "getGaListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "Lnet/one97/storefront/widgets/callback/CustomAction;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "mView", "Lnet/one97/storefront/modal/sfcommon/View;", "", "spanCount", "I", "Lnet/one97/storefront/view/adapter/Button3XAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "getAdapter", "()Lnet/one97/storefront/view/adapter/Button3XAdapter;", "adapter", "net/one97/storefront/view/viewholder/Button3XVH$itemDecorator$1", "itemDecorator", "Lnet/one97/storefront/view/viewholder/Button3XVH$itemDecorator$1;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Button3XVH extends ClickableRVChildViewHolder implements OnButton3XClickListener {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    private final Lazy adapter;
    private final LayoutButton3xBinding binding;
    private final CustomAction customAction;
    private final IGAHandlerListener gaListener;
    private Button3XVH$itemDecorator$1 itemDecorator;
    private View mView;
    private int spanCount;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r9v4, types: [net.one97.storefront.view.viewholder.Button3XVH$itemDecorator$1] */
    public Button3XVH(LayoutButton3xBinding binding, IGAHandlerListener gaListener, CustomAction customAction) {
        super(binding, gaListener, customAction);
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(gaListener, "gaListener");
        this.binding = binding;
        this.gaListener = gaListener;
        this.customAction = customAction;
        this.spanCount = 3;
        this.adapter = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.view.viewholder.U080F
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Button3XVH.adapter_delegate$lambda$0(this.njNibPNp);
            }
        });
        this.itemDecorator = new RecyclerView.U080F() { // from class: net.one97.storefront.view.viewholder.Button3XVH$itemDecorator$1
            @Override // androidx.recyclerview.widget.RecyclerView.U080F
            public void getItemOffsets(Rect outRect, android.view.View view, RecyclerView parent, RecyclerView.IMpOqqn state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                outRect.top = 0;
                Resources resources = this.this$0.getContext().getResources();
                int i10 = R.dimen.dimen_6dp;
                int dimension = (int) resources.getDimension(i10);
                int dimension2 = (int) this.this$0.getContext().getResources().getDimension(i10);
                if (this.this$0.spanCount != 3) {
                    if (this.this$0.spanCount == 2) {
                        if (childAdapterPosition % 2 == 0) {
                            outRect.right = dimension;
                        } else {
                            outRect.left = dimension;
                        }
                        if (childAdapterPosition > 1) {
                            outRect.top = dimension2;
                            return;
                        }
                        return;
                    }
                    return;
                }
                int i11 = childAdapterPosition % 3;
                if (i11 == 0) {
                    outRect.right = dimension;
                } else if (i11 == 1) {
                    outRect.left = dimension;
                    outRect.right = dimension;
                } else {
                    outRect.left = dimension;
                }
                if (childAdapterPosition > 2) {
                    outRect.top = dimension2;
                }
            }
        };
        RecyclerView recyclerView = binding.accRvThinBanner;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(getLayoutManager());
            recyclerView.setAdapter(getAdapter());
            SFUtils.setScrollObserverForImpression$default(SFUtils.INSTANCE, customAction, recyclerView, null, null, 12, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Button3XAdapter adapter_delegate$lambda$0(Button3XVH button3XVH) {
        return new Button3XAdapter(button3XVH.gaListener, button3XVH.customAction, button3XVH);
    }

    private final Button3XAdapter getAdapter() {
        return (Button3XAdapter) this.adapter.getValue();
    }

    private final RecyclerView.VI3TfJlk getLayoutManager() {
        return new GridLayoutManager(getContext(), this.spanCount);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0048  */
    private final void setHeaderImage(View view) {
        MetaDetails metaDetails;
        ISFContainerDataProvider isfContainerDataProvider;
        Header header = view.getHeader();
        if ((header != null ? header.getImageUrl() : null) == null) {
            this.binding.headerImage.setVisibility(8);
            this.binding.view.setVisibility(8);
            this.binding.ctaLabel.setVisibility(8);
            this.binding.ctaImage.setVisibility(8);
            return;
        }
        this.binding.headerImage.setVisibility(0);
        this.binding.view.setVisibility(0);
        CustomAction customAction = this.customAction;
        if ((customAction != null ? customAction.getIsfContainerDataProvider() : null) == null) {
            metaDetails = null;
        } else {
            ISFContainerDataProvider isfContainerDataProvider2 = this.customAction.getIsfContainerDataProvider();
            if ((isfContainerDataProvider2 != null ? isfContainerDataProvider2.getMetaDetails() : null) == null || (isfContainerDataProvider = this.customAction.getIsfContainerDataProvider()) == null) {
                metaDetails = null;
            } else {
                metaDetails = isfContainerDataProvider.getMetaDetails();
            }
        }
        ImageUtility imageUtility = ImageUtility.getInstance();
        SFBaseImageView sFBaseImageView = this.binding.headerImage;
        Header header2 = view.getHeader();
        imageUtility.loadImageWithOutPlaceHolder(sFBaseImageView, header2 != null ? header2.getImageUrl() : null, false, getContext(), view.getVerticalName(), metaDetails);
    }

    private final void updateData(View view) {
        List<Item> items = view.getItems();
        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
        if (items.isEmpty() || !Intrinsics.areEqual(view.getStateMap().get(SFConstants.SHOW_SHIMMER), Boolean.FALSE)) {
            return;
        }
        setHeaderImage(view);
    }

    public final void addItemDecoration(RecyclerView recyclerView) {
        if (recyclerView != null) {
            if (recyclerView.getItemDecorationCount() == 0) {
                recyclerView.addItemDecoration(this.itemDecorator);
                return;
            }
            if (recyclerView.getLayoutManager() == null || !(recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                return;
            }
            GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
            if (gridLayoutManager == null || gridLayoutManager.getSpanCount() != this.spanCount) {
                recyclerView.removeItemDecorationAt(0);
                recyclerView.addItemDecoration(this.itemDecorator);
            }
        }
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.mView = view;
        this.spanCount = 3;
        this.binding.setVariable(BR.handlerVH, this);
        this.binding.setVariable(BR.view, view);
        HashMap<Object, Object> stateMap = view.getStateMap();
        Object obj = stateMap != null ? stateMap.get(SFConstants.SHOW_SHIMMER) : null;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
        if (!((Boolean) obj).booleanValue()) {
            List<Item> list = view.mItems;
            if (list != null && !list.isEmpty()) {
                if (view.mItems.size() > 3) {
                    view.mItems = view.mItems.subList(0, 3);
                }
                if (view.mItems.size() % 2 == 0) {
                    this.spanCount = 2;
                }
                int size = view.mItems.size();
                for (int i10 = 0; i10 < size; i10++) {
                    Item item = view.mItems.get(i10);
                    if (item != null) {
                        HashMap<Object, Object> stateMap2 = item.getStateMap();
                        Intrinsics.checkNotNullExpressionValue(stateMap2, "getStateMap(...)");
                        stateMap2.put(SFConstants.SPAN_SIZE, Integer.valueOf(this.spanCount));
                    }
                }
            }
            RecyclerView.VI3TfJlk layoutManager = getLayoutManager();
            if ((layoutManager instanceof GridLayoutManager) && (this.binding.accRvThinBanner.getLayoutManager() instanceof GridLayoutManager)) {
                int spanCount = ((GridLayoutManager) layoutManager).getSpanCount();
                RecyclerView.VI3TfJlk layoutManager2 = this.binding.accRvThinBanner.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
                if (spanCount != ((GridLayoutManager) layoutManager2).getSpanCount()) {
                    this.binding.accRvThinBanner.setLayoutManager(layoutManager);
                }
            }
            addItemDecoration(this.binding.accRvThinBanner);
            getAdapter().setData(view, view.getItems(), view.getId());
        }
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ConstraintLayout accClParent = this.binding.accClParent;
        Intrinsics.checkNotNullExpressionValue(accClParent, "accClParent");
        WidgetUtil.setBgAndRadiusV2$default(widgetUtil, view, context, accClParent, null, 8, null);
        updateData(view);
        super.doBinding(view);
    }

    public final LayoutButton3xBinding getBinding() {
        return this.binding;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public ImageView getChildVHImageView() {
        return null;
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final IGAHandlerListener getGaListener() {
        return this.gaListener;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public android.view.View getWidgetView(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return this.binding.accRvThinBanner;
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder
    public void handleHeaderClick(View view) {
        if (view != null) {
            SFJsonObject propertiesMap = view.getPropertiesMap();
            if (view.getHeader() == null || TextUtils.isEmpty(view.getHeader().getUrl())) {
                return;
            }
            String url = view.getHeader().getUrl();
            String string = !TextUtils.isEmpty(propertiesMap.getString("tab_ga_category")) ? propertiesMap.getString("tab_ga_category") : view.getTitle();
            if (TextUtils.isEmpty(url)) {
                return;
            }
            Item item = new Item();
            item.setUrlType("embed");
            item.setmUrl(url);
            item.setParentType(string);
            item.setType(view.getType());
            item.setmId(view.getId() + propertiesMap.getString(SFTabbed1Fragment.TAB_NAME));
            item.setmName("header_url");
            item.setTag(view.getId().toString());
            item.setAddedtoGA(Boolean.TRUE);
            item.setMore(true);
            item.setStorefrontId(view.getStorefrontId());
            SFArtifact.getInstance().getCommunicationListener().handleDeepLink(CustomActionHelper.INSTANCE.getHostActivity(getContext(), this.customAction), SFUtils.INSTANCE.setExpIds(item, view));
            SFArtifact.getInstance().getCommunicationListener().sendCustomGTMEvents(getContext(), view.getType(), SFConstants.HEADER_CTA_CLICKED, view.getHeader().getTitle(), null, view.getGaKey(), view.getVerticalName());
        }
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void inValidConfig(View view) {
        SFListener sfListener;
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getItems().isEmpty()) {
            this.binding.accClParent.setVisibility(8);
            CustomAction customAction = this.customAction;
            if (customAction == null || (sfListener = customAction.getSfListener()) == null) {
                return;
            }
            sfListener.notifyModelRemovedWithModel(getAbsoluteAdapterPosition(), view);
        }
    }

    @Override // net.one97.storefront.view.viewholder.OnButton3XClickListener
    public void onRefreshClick(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        View view = this.mView;
        if ((view != null ? view.getExternalConfig() : null) != null) {
            this.binding.headerImage.setVisibility(4);
            this.binding.view.setVisibility(4);
            refreshWidget(this.mView, item);
        }
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void startShimmer(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.startShimmer(view);
        HashMap<Object, Object> stateMap = view.getStateMap();
        Object obj = stateMap != null ? stateMap.get(SFConstants.SHOW_SHIMMER) : null;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
        LogUtils.d("Button3XVH", "startShimmer called " + ((Boolean) obj));
        if (this.binding != null) {
            HashMap<Object, Object> stateMap2 = view.getStateMap();
            Object obj2 = stateMap2 != null ? stateMap2.get(SFConstants.SHOW_SHIMMER) : null;
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Boolean");
            if (((Boolean) obj2).booleanValue()) {
                this.binding.shimmerButton3x.setVisibility(0);
                this.binding.accRvThinBanner.setVisibility(8);
                this.binding.shimmerButton3x.yxejkub();
            }
        }
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void stopShimmer(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.stopShimmer(view);
        HashMap<Object, Object> stateMap = view.getStateMap();
        Object obj = stateMap != null ? stateMap.get(SFConstants.SHOW_SHIMMER) : null;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
        LogUtils.d("Button3XVH", "stopShimmer called " + ((Boolean) obj));
        HashMap<Object, Object> stateMap2 = view.getStateMap();
        if (stateMap2 != null) {
            stateMap2.put(SFConstants.SHOW_SHIMMER, Boolean.FALSE);
        }
        LayoutButton3xBinding layoutButton3xBinding = this.binding;
        if (layoutButton3xBinding != null) {
            layoutButton3xBinding.accRvThinBanner.setVisibility(0);
            this.binding.shimmerButton3x.setVisibility(8);
            this.binding.shimmerButton3x.mTWLV();
        }
    }
}
