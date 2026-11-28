package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.databinding.LytTravelWidgetBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0014\u001a\u00020\u0015H\u0002J\u0012\u0010\u0016\u001a\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0014J\u0012\u0010\u001c\u001a\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002J\u0018\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u001aH\u0002J\u0018\u0010 \u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u001aH\u0002J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0002J\u0010\u0010%\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u0018H\u0002J\u0010\u0010&\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010'\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u001a\u0010(\u001a\u00020\u00152\u0006\u0010)\u001a\u00020*2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u0012\u0010+\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020$H\u0016J\u0010\u0010,\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010-\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lnet/one97/storefront/view/viewholder/SFTravelWidgetVH;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "binding", "Lnet/one97/storefront/databinding/LytTravelWidgetBinding;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "storefrontUiType", "", "<init>", "(Lnet/one97/storefront/databinding/LytTravelWidgetBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;Ljava/lang/String;)V", "getBinding", "()Lnet/one97/storefront/databinding/LytTravelWidgetBinding;", "getGaListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "adapter", "Lnet/one97/storefront/view/viewholder/SFTravelPagerAdapter;", "updateV2UI", "", "doBinding", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "currentTabCount", "", "currentPos", "setTabLayout", "createTabs", "data", "tabCount", "updateTabsData", "createCustomTabView", "Landroid/view/View;", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "determineCurrentTabPosition", "setupTabListeners", "updateAdapter", "onViewAttachedToWindow", "holder", "Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;", "getWidgetView", "startShimmer", "stopShimmer", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFTravelWidgetVH extends ClickableRVChildViewHolder {
    public static final int $stable = 8;
    private SFTravelPagerAdapter adapter;
    private final LytTravelWidgetBinding binding;
    private int currentPos;
    private int currentTabCount;
    private final CustomAction customAction;
    private final IGAHandlerListener gaListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFTravelWidgetVH(LytTravelWidgetBinding binding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, String storefrontUiType) {
        ViewStub viewStubRjljd6i;
        super(binding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(storefrontUiType, "storefrontUiType");
        this.binding = binding;
        this.gaListener = iGAHandlerListener;
        this.customAction = customAction;
        SFTravelPagerAdapter sFTravelPagerAdapter = new SFTravelPagerAdapter(iGAHandlerListener, customAction);
        this.adapter = sFTravelPagerAdapter;
        binding.viewPager.setAdapter(sFTravelPagerAdapter);
        binding.viewPager.zPJpxWz(new ViewPager2.HicDZW() { // from class: net.one97.storefront.view.viewholder.SFTravelWidgetVH.1
            @Override // androidx.viewpager2.widget.ViewPager2.HicDZW
            public void onPageSelected(int position) {
                SFTravelWidgetVH.this.getBinding().tabLayout.myMyVU(SFTravelWidgetVH.this.getBinding().tabLayout.wtGiK9b(position));
            }
        });
        if (Intrinsics.areEqual(storefrontUiType, "v2")) {
            androidx.databinding.Gyx10a headerViewStub = binding.headerViewStub;
            Intrinsics.checkNotNullExpressionValue(headerViewStub, "headerViewStub");
            if (headerViewStub.rjljd6i() != null && !headerViewStub.zPJpxWz() && (viewStubRjljd6i = headerViewStub.rjljd6i()) != null) {
                viewStubRjljd6i.inflate();
            }
            updateV2UI();
        }
        this.currentPos = binding.viewPager.getCurrentItem();
    }

    private final View createCustomTabView(Item item) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.sf_custom_tab, (ViewGroup) null);
        final ImageView imageView = (ImageView) viewInflate.findViewById(R.id.tab_icon);
        ((TextView) viewInflate.findViewById(R.id.tab_text)).setText(item.getmName());
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), item.getmImageUrl(), null, 2, null).gbFHS2(imageView, new B7.RFQ3AA8() { // from class: net.one97.storefront.view.viewholder.SFTravelWidgetVH.createCustomTabView.1
            @Override // B7.RFQ3AA8
            public void onSuccess(Drawable resource, B7.LNd998w imageDataSource) {
                imageView.setImageDrawable(resource);
            }

            @Override // B7.RFQ3AA8
            public void onError(Exception e10) {
            }
        });
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    private final void createTabs(net.one97.storefront.modal.sfcommon.View data, int tabCount) {
        this.binding.tabLayout.ceTXybVl();
        for (int i10 = 0; i10 < tabCount; i10++) {
            TabLayout.W7Cnq5 w7Cnq5Fk0tr = this.binding.tabLayout.fk0tr();
            Intrinsics.checkNotNullExpressionValue(w7Cnq5Fk0tr, "newTab(...)");
            Item item = data.getItems().get(i10);
            Intrinsics.checkNotNullExpressionValue(item, "get(...)");
            w7Cnq5Fk0tr.yxejkub(createCustomTabView(item));
            this.binding.tabLayout.rjljd6i(w7Cnq5Fk0tr);
        }
        setupTabListeners(data);
    }

    private final int determineCurrentTabPosition(net.one97.storefront.modal.sfcommon.View data) {
        Object orDefault = data.getStateMap().getOrDefault("recent_travel_tab", 0);
        Integer num = orDefault instanceof Integer ? (Integer) orDefault : null;
        int iIntValue = num != null ? num.intValue() : 0;
        int i10 = this.currentPos;
        return (i10 == 0 || i10 == -1 || iIntValue != i10) ? iIntValue : i10;
    }

    private final void setTabLayout(net.one97.storefront.modal.sfcommon.View view) {
        if (view != null) {
            if (view.getItems().size() <= 0) {
                this.binding.tabLayout.setVisibility(8);
                this.currentTabCount = 0;
                return;
            }
            this.binding.tabLayout.setVisibility(0);
            int iMin = Math.min(view.getItems().size(), 4);
            this.currentPos = this.binding.viewPager.getCurrentItem();
            if (this.currentTabCount != iMin) {
                createTabs(view, iMin);
                this.currentTabCount = iMin;
            } else {
                updateTabsData(view, iMin);
            }
            this.binding.viewPager.setCurrentItem(determineCurrentTabPosition(view), true);
        }
    }

    private final void setupTabListeners(final net.one97.storefront.modal.sfcommon.View view) {
        this.binding.tabLayout.rtsRj();
        this.binding.tabLayout.oZ7qYn(new TabLayout.LNd998w() { // from class: net.one97.storefront.view.viewholder.SFTravelWidgetVH.setupTabListeners.1
            @Override // com.google.android.material.tabs.TabLayout.RFQ3AA8
            public void onTabReselected(TabLayout.W7Cnq5 tab) {
                TextView textView;
                Intrinsics.checkNotNullParameter(tab, "tab");
                View viewIvfTYNl = tab.ivfTYNl();
                if (viewIvfTYNl == null || (textView = (TextView) viewIvfTYNl.findViewById(R.id.tab_text)) == null) {
                    return;
                }
                ExtensionUtils.INSTANCE.setCustomFont(textView, SFTravelWidgetVH.this.getContext(), SFConstants.INTER_SEMIBOLD);
            }

            @Override // com.google.android.material.tabs.TabLayout.RFQ3AA8
            public void onTabSelected(TabLayout.W7Cnq5 tab) {
                TextView textView;
                Intrinsics.checkNotNullParameter(tab, "tab");
                SFTravelWidgetVH.this.getBinding().viewPager.setCurrentItem(tab.dUI84(), true);
                View viewIvfTYNl = tab.ivfTYNl();
                if (viewIvfTYNl != null && (textView = (TextView) viewIvfTYNl.findViewById(R.id.tab_text)) != null) {
                    ExtensionUtils.INSTANCE.setCustomFont(textView, SFTravelWidgetVH.this.getContext(), SFConstants.INTER_SEMIBOLD);
                }
                IGAHandlerListener gaListener = SFTravelWidgetVH.this.getGaListener();
                if (gaListener != null) {
                    List<Item> items = view.getItems();
                    gaListener.onItemClick(items != null ? items.get(tab.dUI84()) : null, tab.dUI84());
                }
            }

            @Override // com.google.android.material.tabs.TabLayout.RFQ3AA8
            public void onTabUnselected(TabLayout.W7Cnq5 tab) {
                TextView textView;
                Intrinsics.checkNotNullParameter(tab, "tab");
                View viewIvfTYNl = tab.ivfTYNl();
                if (viewIvfTYNl == null || (textView = (TextView) viewIvfTYNl.findViewById(R.id.tab_text)) == null) {
                    return;
                }
                ExtensionUtils.INSTANCE.setCustomFont(textView, SFTravelWidgetVH.this.getContext(), SFConstants.INTER_REGULAR);
            }
        });
    }

    private final void updateAdapter(net.one97.storefront.modal.sfcommon.View view) {
        SFTravelPagerAdapter sFTravelPagerAdapter = this.adapter;
        if (sFTravelPagerAdapter != null) {
            sFTravelPagerAdapter.setItems(view.getItems(), view);
        }
        setGAData(view.getGaData());
    }

    private final void updateTabsData(net.one97.storefront.modal.sfcommon.View data, int tabCount) {
        View viewIvfTYNl;
        for (int i10 = 0; i10 < tabCount; i10++) {
            TabLayout.W7Cnq5 w7Cnq5WtGiK9b = this.binding.tabLayout.wtGiK9b(i10);
            if (w7Cnq5WtGiK9b != null && (viewIvfTYNl = w7Cnq5WtGiK9b.ivfTYNl()) != null) {
                final ImageView imageView = (ImageView) viewIvfTYNl.findViewById(R.id.tab_icon);
                ((TextView) viewIvfTYNl.findViewById(R.id.tab_text)).setText(data.getItems().get(i10).getmName());
                com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), data.getItems().get(i10).getmImageUrl(), null, 2, null).gbFHS2(imageView, new B7.RFQ3AA8() { // from class: net.one97.storefront.view.viewholder.SFTravelWidgetVH$updateTabsData$1$1
                    @Override // B7.RFQ3AA8
                    public void onSuccess(Drawable resource, B7.LNd998w imageDataSource) {
                        if (imageView.getDrawable() != imageDataSource) {
                            imageView.setImageDrawable(resource);
                        }
                    }

                    @Override // B7.RFQ3AA8
                    public void onError(Exception e10) {
                    }
                });
            }
        }
    }

    private final void updateV2UI() {
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        ConstraintLayout accLlParent = this.binding.accLlParent;
        Intrinsics.checkNotNullExpressionValue(accLlParent, "accLlParent");
        widgetUtil.setWidgetContainerMargin(accLlParent, p497q7.LNd998w.osx7Pl0E(0), p497q7.LNd998w.osx7Pl0E(6), p497q7.LNd998w.osx7Pl0E(0), p497q7.LNd998w.osx7Pl0E(6));
        ConstraintLayout accLlParent2 = this.binding.accLlParent;
        Intrinsics.checkNotNullExpressionValue(accLlParent2, "accLlParent");
        widgetUtil.setWidgetContainerPadding(accLlParent2, p497q7.LNd998w.osx7Pl0E(0), p497q7.LNd998w.osx7Pl0E(6), p497q7.LNd998w.osx7Pl0E(0), p497q7.LNd998w.osx7Pl0E(6));
        ViewGroup.LayoutParams layoutParams = this.binding.llTabLayout.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.leftMargin = p497q7.LNd998w.osx7Pl0E(12);
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.rightMargin = p497q7.LNd998w.osx7Pl0E(12);
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = p497q7.LNd998w.osx7Pl0E(2);
        }
        this.binding.llTabLayout.setLayoutParams(marginLayoutParams);
        this.binding.viewPager.setPadding(p497q7.LNd998w.osx7Pl0E(12), 0, p497q7.LNd998w.osx7Pl0E(12), 0);
        this.binding.viewName.setVisibility(8);
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(net.one97.storefront.modal.sfcommon.View view) {
        MetaLayout metaLayout;
        HashMap<Object, Object> stateMap;
        super.doBinding(view);
        Object obj = (view == null || (stateMap = view.getStateMap()) == null) ? null : stateMap.get(SFConstants.SHOW_SHIMMER);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) obj).booleanValue()) {
            return;
        }
        this.binding.setView(view);
        this.binding.setHandler(this);
        this.binding.setCustomAction(this.customAction);
        if (view != null) {
            updateAdapter(view);
        }
        this.binding.setVariable(net.one97.paytm.common.widgets.RFQ3AA8.ivfTYNl, view);
        this.binding.getRoot().setVisibility(0);
        this.binding.executePendingBindings();
        androidx.databinding.Gyx10a headerViewStub = this.binding.headerViewStub;
        Intrinsics.checkNotNullExpressionValue(headerViewStub, "headerViewStub");
        if (headerViewStub.rjljd6i() != null && !headerViewStub.zPJpxWz()) {
            ViewStub viewStubRjljd6i = headerViewStub.rjljd6i();
            Intrinsics.checkNotNull(viewStubRjljd6i);
            viewStubRjljd6i.inflate();
        }
        setTabLayout(view);
        if (!getStorefrontUIType().equals("v1")) {
            if (view == null || (metaLayout = view.getmMetaLayout()) == null) {
                this.binding.accLlParent.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), R.color.transparent));
            } else {
                this.binding.accLlParent.setBackgroundColor(SFSColorUtils.getParsedColor(metaLayout.getBgColor(), getContext(), R.color.transparent));
            }
            this.binding.viewName.setVisibility(8);
            return;
        }
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ConstraintLayout accLlParent = this.binding.accLlParent;
        Intrinsics.checkNotNullExpressionValue(accLlParent, "accLlParent");
        WidgetUtil.updateContainerBackGround$default(widgetUtil, view, context, accLlParent, R.color.sf_white, null, 16, null);
    }

    public final LytTravelWidgetBinding getBinding() {
        return this.binding;
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final IGAHandlerListener getGaListener() {
        return this.gaListener;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public View getWidgetView(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return this.binding.tabLayout;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void onViewAttachedToWindow(SFBaseViewHolder holder, net.one97.storefront.modal.sfcommon.View view) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder, view);
        if (view != null) {
            try {
                List<Item> items = view.getItems();
                if (items != null) {
                    int i10 = 0;
                    for (Object obj : items) {
                        int i11 = i10 + 1;
                        if (i10 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        holder.handleGAImpression((Item) obj, i10);
                        i10 = i11;
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void startShimmer(net.one97.storefront.modal.sfcommon.View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Object obj = view.getStateMap().get(SFConstants.SHOW_SHIMMER);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) obj).booleanValue()) {
            super.startShimmer(view);
            this.binding.shimmerLayout.setVisibility(0);
            this.binding.llTabLayout.setVisibility(8);
            this.binding.shimmerLayout.yxejkub();
        }
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void stopShimmer(net.one97.storefront.modal.sfcommon.View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.stopShimmer(view);
        this.binding.shimmerLayout.setVisibility(8);
        this.binding.llTabLayout.setVisibility(0);
        this.binding.shimmerLayout.mTWLV();
    }
}
