package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import net.one97.storefront.R;
import net.one97.storefront.client.internal.SFRVObserver;
import net.one97.storefront.databinding.LytTabbed1Binding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.SFPulseTaskModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.threading.Task;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.view.adapter.Tabbed1Adapter;
import net.one97.storefront.view.viewbindings.CommonColorBindings;
import net.one97.storefront.view.viewbindings.CommonViewBindings;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0010J\u000f\u0010\u0017\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0010J'\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00182\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010!\u001a\u00020\u000e2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0019\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010#\u001a\u00020\u001bH\u0016¢\u0006\u0004\b%\u0010&J\u0019\u0010'\u001a\u00020\u000e2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0014¢\u0006\u0004\b'\u0010\"R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00100\u001a\u0004\b1\u00102R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u00108\u001a\u0004\b9\u0010:R$\u0010;\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0018\u0010B\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010E\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010H\u001a\u00020G8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010K\u001a\u00020J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010L¨\u0006M"}, d2 = {"Lnet/one97/storefront/view/viewholder/Tabbed1VH;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "Landroid/view/ViewGroup;", "parent", "Lnet/one97/storefront/databinding/LytTabbed1Binding;", "mViewDataBinding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "<init>", "(Landroid/view/ViewGroup;Lnet/one97/storefront/databinding/LytTabbed1Binding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;Landroidx/fragment/app/FragmentManager;)V", "", "setViewHolderHeight", "()V", "", "getViewHolderHeight", "()I", "initViews", "(Lnet/one97/storefront/listeners/IGAHandlerListener;)V", "applyHeaderSurface", "handleAccessibility", "Lcom/google/android/material/tabs/TabLayout;", "layoutTabs", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "mItems", "setTabsLayout", "(Lcom/google/android/material/tabs/TabLayout;Ljava/util/List;)V", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "handleSingleTab", "(Lnet/one97/storefront/modal/sfcommon/View;)V", TooltipItemAddressModel.TYPE_ITEM, "Landroid/view/View;", "getWidgetView", "(Lnet/one97/storefront/modal/sfcommon/Item;)Landroid/view/View;", "doBinding", "Landroid/view/ViewGroup;", "getParent", "()Landroid/view/ViewGroup;", "setParent", "(Landroid/view/ViewGroup;)V", "Lnet/one97/storefront/databinding/LytTabbed1Binding;", "getMViewDataBinding", "()Lnet/one97/storefront/databinding/LytTabbed1Binding;", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "getGaListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "Lnet/one97/storefront/widgets/callback/CustomAction;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "setCustomAction", "(Lnet/one97/storefront/widgets/callback/CustomAction;)V", "Landroidx/fragment/app/FragmentManager;", "getFragmentManager", "()Landroidx/fragment/app/FragmentManager;", "tabLayout", "Lcom/google/android/material/tabs/TabLayout;", "getTabLayout", "()Lcom/google/android/material/tabs/TabLayout;", "setTabLayout", "(Lcom/google/android/material/tabs/TabLayout;)V", "Landroidx/viewpager/widget/ViewPager;", "mViewPager", "Landroidx/viewpager/widget/ViewPager;", "Lnet/one97/storefront/view/adapter/Tabbed1Adapter;", "mAdapter", "Lnet/one97/storefront/view/adapter/Tabbed1Adapter;", "Landroidx/databinding/Gyx10a;", "viewStubProxy", "Landroidx/databinding/Gyx10a;", "", "singleTab", "Z", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Tabbed1VH extends ClickableRVChildViewHolder {
    public static final int $stable = 8;
    private CustomAction customAction;
    private final FragmentManager fragmentManager;
    private final IGAHandlerListener gaListener;
    private Tabbed1Adapter mAdapter;
    private final LytTabbed1Binding mViewDataBinding;
    private ViewPager mViewPager;
    private ViewGroup parent;
    private boolean singleTab;
    private TabLayout tabLayout;
    private androidx.databinding.Gyx10a viewStubProxy;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Tabbed1VH(ViewGroup parent, LytTabbed1Binding mViewDataBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, FragmentManager fragmentManager) {
        super(mViewDataBinding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(mViewDataBinding, "mViewDataBinding");
        this.parent = parent;
        this.mViewDataBinding = mViewDataBinding;
        this.gaListener = iGAHandlerListener;
        this.customAction = customAction;
        this.fragmentManager = fragmentManager;
        initViews(iGAHandlerListener);
    }

    private final void applyHeaderSurface() {
        androidx.databinding.Gyx10a gyx10a = this.viewStubProxy;
        androidx.databinding.Gyx10a gyx10a2 = null;
        if (gyx10a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewStubProxy");
            gyx10a = null;
        }
        if (gyx10a.zPJpxWz()) {
            androidx.databinding.Gyx10a gyx10a3 = this.viewStubProxy;
            if (gyx10a3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewStubProxy");
            } else {
                gyx10a2 = gyx10a3;
            }
            View viewOZ7qYn = gyx10a2.oZ7qYn();
            if (viewOZ7qYn == null) {
                return;
            }
            CommonColorBindings.tabbed1WidgetBackground(viewOZ7qYn, this.customAction);
            View viewFindViewById = viewOZ7qYn.findViewById(R.id.background);
            if (viewFindViewById != null) {
                CommonColorBindings.tabbed1WidgetBackground(viewFindViewById, this.customAction);
            }
        }
    }

    private final int getViewHolderHeight() {
        return -1;
    }

    private final void handleAccessibility() {
        androidx.databinding.Gyx10a gyx10a = this.viewStubProxy;
        if (gyx10a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewStubProxy");
            gyx10a = null;
        }
        this.mViewDataBinding.tabbedRootContainer.setContentDescription(((TextView) gyx10a.oZ7qYn().findViewById(R.id.title)).getText());
        androidx.core.view.B7egvu.iQPti(this.mViewDataBinding.infiniteGrid, new androidx.core.view.MY3jR() { // from class: net.one97.storefront.view.viewholder.Tabbed1VH.handleAccessibility.1
            @Override // androidx.core.view.MY3jR
            public void onInitializeAccessibilityNodeInfo(View host, n61oxo9k.LksRT6 info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.cNOKsX(null);
            }
        });
        androidx.core.view.B7egvu.iQPti(this.mViewDataBinding.layoutTabs, new androidx.core.view.MY3jR() { // from class: net.one97.storefront.view.viewholder.Tabbed1VH.handleAccessibility.2
            @Override // androidx.core.view.MY3jR
            public void onInitializeAccessibilityNodeInfo(View host, n61oxo9k.LksRT6 info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.cNOKsX(null);
            }
        });
    }

    private final void handleSingleTab(net.one97.storefront.modal.sfcommon.View view) {
        if (view != null) {
            List<Item> items = view.getItems();
            Tabbed1Adapter tabbed1Adapter = this.mAdapter;
            if (tabbed1Adapter != null) {
                tabbed1Adapter.updateData(items, getAbsoluteAdapterPosition(), view.isShowProductPrice());
            }
            if (items == null || items.size() != 1) {
                this.singleTab = false;
            } else {
                this.singleTab = true;
                String str = items.get(0).getmName();
                androidx.databinding.Gyx10a gyx10a = this.viewStubProxy;
                if (gyx10a == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewStubProxy");
                    gyx10a = null;
                }
                TextView textView = (TextView) gyx10a.oZ7qYn().findViewById(R.id.title);
                view.setTitle(str);
                if (textView != null) {
                    textView.setText(str);
                }
                FrameLayout frameLayout = this.mViewDataBinding.tabContainer;
                if (frameLayout != null) {
                    frameLayout.setVisibility(8);
                }
                Map<String, Object> gAData = getGAData();
                Intrinsics.checkNotNullExpressionValue(gAData, "getGAData(...)");
                gAData.put(GAUtil.KEY_CATEGORY_TAB_NAME, str);
            }
            Tabbed1Adapter tabbed1Adapter2 = this.mAdapter;
            if (tabbed1Adapter2 != null) {
                tabbed1Adapter2.setIsSingleTab(this.singleTab);
            }
        }
    }

    private final void initViews(IGAHandlerListener gaListener) {
        final IGAHandlerListener iGAHandlerListener;
        Tabbed1VH tabbed1VH;
        this.mViewPager = this.mViewDataBinding.infiniteGrid;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        if (this.fragmentManager != null) {
            tabbed1VH = this;
            iGAHandlerListener = gaListener;
            tabbed1VH.mAdapter = new Tabbed1Adapter(this.fragmentManager, this.parent, this.customAction, iGAHandlerListener, tabbed1VH);
        } else {
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            FragmentManager supportFragmentManager = ((AppCompatActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            iGAHandlerListener = gaListener;
            tabbed1VH = this;
            tabbed1VH.mAdapter = new Tabbed1Adapter(supportFragmentManager, this.parent, this.customAction, gaListener, this);
        }
        ViewPager viewPager = tabbed1VH.mViewPager;
        if (viewPager != null) {
            viewPager.setAdapter(tabbed1VH.mAdapter);
        }
        TabLayout tabLayout = tabbed1VH.mViewDataBinding.layoutTabs;
        tabbed1VH.tabLayout = tabLayout;
        if (tabLayout != null) {
            tabLayout.setupWithViewPager(tabbed1VH.mViewPager);
        }
        CommonViewBindings.tabLayoutIndicatorColor(tabbed1VH.tabLayout, tabbed1VH.customAction);
        TabLayout tabLayout2 = tabbed1VH.tabLayout;
        if (tabLayout2 != null) {
            tabLayout2.setTabIndicatorFullWidth(false);
        }
        TabLayout tabLayout3 = tabbed1VH.tabLayout;
        if (tabLayout3 != null) {
            tabLayout3.oZ7qYn(new TabLayout.LNd998w() { // from class: net.one97.storefront.view.viewholder.Tabbed1VH.initViews.1
                @Override // com.google.android.material.tabs.TabLayout.RFQ3AA8
                public void onTabReselected(TabLayout.W7Cnq5 tab) {
                    Intrinsics.checkNotNullParameter(tab, "tab");
                }

                @Override // com.google.android.material.tabs.TabLayout.RFQ3AA8
                public void onTabSelected(TabLayout.W7Cnq5 tab) {
                    IGAHandlerListener iGAHandlerListener2;
                    net.one97.storefront.modal.sfcommon.View sfview;
                    List<Item> items;
                    Intrinsics.checkNotNullParameter(tab, "tab");
                    if (!booleanRef.element && (iGAHandlerListener2 = iGAHandlerListener) != null) {
                        Tabbed1Adapter tabbed1Adapter = this.mAdapter;
                        Item item = (tabbed1Adapter == null || (sfview = tabbed1Adapter.getSfview()) == null || (items = sfview.getItems()) == null) ? null : items.get(tab.dUI84());
                        Intrinsics.checkNotNull(item);
                        ExtensionUtils.INSTANCE.setPromotionCLickData(item, this.getCustomAction());
                        iGAHandlerListener2.onItemClick(item, tab.dUI84());
                    }
                    booleanRef.element = false;
                }

                @Override // com.google.android.material.tabs.TabLayout.RFQ3AA8
                public void onTabUnselected(TabLayout.W7Cnq5 tab) {
                    Intrinsics.checkNotNullParameter(tab, "tab");
                }
            });
        }
    }

    private final void setTabsLayout(final TabLayout layoutTabs, final List<Item> mItems) {
        layoutTabs.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: net.one97.storefront.view.viewholder.XcQi3GR2
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view, int i10, int i11, int i12, int i13) {
                Tabbed1VH.setTabsLayout$lambda$3(mItems, this, layoutTabs, view, i10, i11, i12, i13);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setTabsLayout$lambda$3(final List list, final Tabbed1VH tabbed1VH, final TabLayout tabLayout, final View view, int i10, int i11, int i12, int i13) {
        Task.runOnIOThread(new Runnable() { // from class: net.one97.storefront.view.viewholder.H1bwTCnZ
            @Override // java.lang.Runnable
            public final void run() {
                Tabbed1VH.setTabsLayout$lambda$3$lambda$2(view, list, tabbed1VH, tabLayout);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setTabsLayout$lambda$3$lambda$2(View view, List list, final Tabbed1VH tabbed1VH, TabLayout tabLayout) {
        HashSet<String> tabItemIdSet;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.google.android.material.tabs.TabLayout");
        int tabCount = ((TabLayout) view).getTabCount();
        for (final int i10 = 0; i10 < tabCount; i10++) {
            final Item item = list != null ? (Item) list.get(i10) : null;
            SFRVObserver hostRVObserver = CustomActionHelper.INSTANCE.getHostRVObserver(tabbed1VH.customAction);
            if (hostRVObserver != null) {
                Intrinsics.checkNotNull(item);
                hostRVObserver.handleImpression(new SFPulseTaskModel(tabbed1VH, item, new Function0() { // from class: net.one97.storefront.view.viewholder.QGXQfr23
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Tabbed1VH.setTabsLayout$lambda$3$lambda$2$lambda$1(item, i10, tabbed1VH);
                    }
                }));
            } else {
                SFUtils.handleGAImpression(item, i10, tabbed1VH.gaListener, "ViewHolder");
            }
            Tabbed1Adapter tabbed1Adapter = tabbed1VH.mAdapter;
            if (tabbed1Adapter != null && (tabItemIdSet = tabbed1Adapter.getTabItemIdSet()) != null && tabItemIdSet.isEmpty()) {
                tabLayout.setOnScrollChangeListener(null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setTabsLayout$lambda$3$lambda$2$lambda$1(Item item, int i10, Tabbed1VH tabbed1VH) {
        HashSet<String> tabItemIdSet;
        SFUtils.handleGAImpression(item, i10, tabbed1VH.gaListener, "ViewHolder");
        Tabbed1Adapter tabbed1Adapter = tabbed1VH.mAdapter;
        if (tabbed1Adapter != null && (tabItemIdSet = tabbed1Adapter.getTabItemIdSet()) != null) {
            tabItemIdSet.remove(item.getmId());
        }
        return Unit.INSTANCE;
    }

    private final void setViewHolderHeight() {
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) layoutParams;
        ((ViewGroup.MarginLayoutParams) layoutParams2).height = getViewHolderHeight();
        this.itemView.setLayoutParams(layoutParams2);
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(net.one97.storefront.modal.sfcommon.View view) {
        androidx.databinding.Gyx10a gyx10a = null;
        List<Item> list = view != null ? view.mItems : null;
        Intrinsics.checkNotNull(list);
        for (Item item : list) {
            if (item != null) {
                item.setParentBindPosition(getAbsoluteAdapterPosition());
            }
        }
        setViewHolderHeight();
        this.mViewDataBinding.setView(view);
        Tabbed1Adapter tabbed1Adapter = this.mAdapter;
        if (tabbed1Adapter != null) {
            tabbed1Adapter.setSfView(view);
        }
        Tabbed1Adapter tabbed1Adapter2 = this.mAdapter;
        if (tabbed1Adapter2 != null) {
            TabLayout layoutTabs = this.mViewDataBinding.layoutTabs;
            Intrinsics.checkNotNullExpressionValue(layoutTabs, "layoutTabs");
            tabbed1Adapter2.setTabsLayout(layoutTabs);
        }
        TabLayout layoutTabs2 = this.mViewDataBinding.layoutTabs;
        Intrinsics.checkNotNullExpressionValue(layoutTabs2, "layoutTabs");
        setTabsLayout(layoutTabs2, view != null ? view.mItems : null);
        androidx.databinding.Gyx10a gyx10a2 = this.mViewDataBinding.headerViewStub;
        this.viewStubProxy = gyx10a2;
        if (gyx10a2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewStubProxy");
            gyx10a2 = null;
        }
        if (gyx10a2.rjljd6i() != null) {
            androidx.databinding.Gyx10a gyx10a3 = this.viewStubProxy;
            if (gyx10a3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewStubProxy");
                gyx10a3 = null;
            }
            if (!gyx10a3.zPJpxWz()) {
                androidx.databinding.Gyx10a gyx10a4 = this.viewStubProxy;
                if (gyx10a4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewStubProxy");
                } else {
                    gyx10a = gyx10a4;
                }
                ViewStub viewStubRjljd6i = gyx10a.rjljd6i();
                if (viewStubRjljd6i != null) {
                    viewStubRjljd6i.inflate();
                }
            }
        }
        applyHeaderSurface();
        handleSingleTab(view);
        this.mViewDataBinding.setHandler(this);
        this.mViewDataBinding.setCustomAction(this.customAction);
        handleAccessibility();
        super.doBinding(view);
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final FragmentManager getFragmentManager() {
        return this.fragmentManager;
    }

    public final IGAHandlerListener getGaListener() {
        return this.gaListener;
    }

    public final LytTabbed1Binding getMViewDataBinding() {
        return this.mViewDataBinding;
    }

    public final ViewGroup getParent() {
        return this.parent;
    }

    public final TabLayout getTabLayout() {
        return this.tabLayout;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public View getWidgetView(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        TabLayout.W7Cnq5 w7Cnq5WtGiK9b = this.mViewDataBinding.layoutTabs.wtGiK9b(item.getPosition());
        if (w7Cnq5WtGiK9b != null) {
            return w7Cnq5WtGiK9b.rjljd6i;
        }
        return null;
    }

    public final void setCustomAction(CustomAction customAction) {
        this.customAction = customAction;
    }

    public final void setParent(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.parent = viewGroup;
    }

    public final void setTabLayout(TabLayout tabLayout) {
        this.tabLayout = tabLayout;
    }
}
