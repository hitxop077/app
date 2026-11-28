package net.one97.storefront.view.adapter;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.UjGBKKw;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.tabs.TabLayout;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.dynamic.module.mall.communicator.h5.H5FireGAEventPlugin;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.fragment.SFTabbed1Fragment;
import net.one97.storefront.view.viewholder.SFBaseViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0001\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001e\u001a\u00020\u00102\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00102\b\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b$\u0010\u0017J\u000f\u0010%\u001a\u00020\u0013H\u0016¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b(\u0010)J/\u0010/\u001a\u00020\u00102\u0010\u0010,\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010+\u0018\u00010*2\u0006\u0010-\u001a\u00020\u00132\u0006\u0010.\u001a\u00020\u0018¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\u00132\u0006\u00101\u001a\u00020\u001cH\u0016¢\u0006\u0004\b2\u00103J\u0015\u00106\u001a\u00020\u00102\u0006\u00105\u001a\u000204¢\u0006\u0004\b6\u00107J\u0015\u00109\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u0018¢\u0006\u0004\b9\u0010:R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010;\u001a\u0004\b<\u0010=R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010>\u001a\u0004\b?\u0010@R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010A\u001a\u0004\bB\u0010CR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010D\u001a\u0004\bE\u0010FR \u0010G\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010+\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR$\u0010I\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010K\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010M\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010.\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010NR'\u0010Q\u001a\u0012\u0012\u0004\u0012\u00020\u000e0Oj\b\u0012\u0004\u0012\u00020\u000e`P8\u0006¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR$\u0010U\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010#R$\u00105\u001a\u0004\u0018\u0001048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u00107R\"\u00108\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010N\u001a\u0004\b^\u0010\u001a\"\u0004\b_\u0010:¨\u0006`"}, d2 = {"Lnet/one97/storefront/view/adapter/Tabbed1Adapter;", "Landroidx/fragment/app/UjGBKKw;", "Landroidx/fragment/app/FragmentManager;", "fm", "Landroid/view/ViewGroup;", "parent", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;", "sfBaseVH", "<init>", "(Landroidx/fragment/app/FragmentManager;Landroid/view/ViewGroup;Lnet/one97/storefront/widgets/callback/CustomAction;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;)V", "", "msg", "", "logD", "(Ljava/lang/String;)V", "", "position", "Landroidx/fragment/app/Fragment;", "getInfiniteFragment", "(I)Landroidx/fragment/app/Fragment;", "", "getHardResetValue", "()Z", "", "", H5FireGAEventPlugin.KEY_GA_DATA, "setGAData", "(Ljava/util/Map;)V", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "setSfView", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "getItem", "getCount", "()I", "", "getPageTitle", "(I)Ljava/lang/CharSequence;", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "items", "adapterPosition", "showProductPrice", "updateData", "(Ljava/util/List;IZ)V", p497q7.SFMiYa.PARAM_TYPE_OBJECT, "getItemPosition", "(Ljava/lang/Object;)I", "Lcom/google/android/material/tabs/TabLayout;", "layoutTabs", "setTabsLayout", "(Lcom/google/android/material/tabs/TabLayout;)V", "singleTab", "setIsSingleTab", "(Z)V", "Landroid/view/ViewGroup;", "getParent", "()Landroid/view/ViewGroup;", "Lnet/one97/storefront/widgets/callback/CustomAction;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "getGaListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;", "getSfBaseVH", "()Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;", "mItems", "Ljava/util/List;", "mGAData", "Ljava/util/Map;", "mAdapterPosition", "I", "reloadFragments", "Z", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "tabItemIdSet", "Ljava/util/HashSet;", "getTabItemIdSet", "()Ljava/util/HashSet;", "sfview", "Lnet/one97/storefront/modal/sfcommon/View;", "getSfview", "()Lnet/one97/storefront/modal/sfcommon/View;", "setSfview", "Lcom/google/android/material/tabs/TabLayout;", "getLayoutTabs", "()Lcom/google/android/material/tabs/TabLayout;", "setLayoutTabs", "getSingleTab", "setSingleTab", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Tabbed1Adapter extends UjGBKKw {
    public static final int $stable = 8;
    private final CustomAction customAction;
    private final IGAHandlerListener gaListener;
    private TabLayout layoutTabs;
    private int mAdapterPosition;
    private Map<String, ? extends Object> mGAData;
    private List<? extends Item> mItems;
    private final ViewGroup parent;
    private boolean reloadFragments;
    private final SFBaseViewHolder sfBaseVH;
    private View sfview;
    private boolean showProductPrice;
    private boolean singleTab;
    private final HashSet<String> tabItemIdSet;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Tabbed1Adapter(FragmentManager fm2, ViewGroup parent, CustomAction customAction, IGAHandlerListener iGAHandlerListener, SFBaseViewHolder sFBaseViewHolder) {
        super(fm2);
        Intrinsics.checkNotNullParameter(fm2, "fm");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.parent = parent;
        this.customAction = customAction;
        this.gaListener = iGAHandlerListener;
        this.sfBaseVH = sFBaseViewHolder;
        this.showProductPrice = true;
        this.tabItemIdSet = new HashSet<>();
    }

    private final boolean getHardResetValue() {
        return false;
    }

    private final Fragment getInfiniteFragment(int position) {
        Item item;
        Item item2;
        Item item3;
        Item item4;
        Item item5;
        Item item6;
        SFTabbed1Fragment.Companion companion = SFTabbed1Fragment.INSTANCE;
        List<? extends Item> list = this.mItems;
        String mUrl = (list == null || (item6 = list.get(position)) == null) ? null : item6.getMUrl();
        int i10 = this.mAdapterPosition;
        boolean z10 = this.showProductPrice;
        List<? extends Item> list2 = this.mItems;
        String userTier = (list2 == null || (item5 = list2.get(position)) == null) ? null : item5.getUserTier();
        List<? extends Item> list3 = this.mItems;
        String str = (list3 == null || (item4 = list3.get(position)) == null) ? null : item4.getmName();
        List<? extends Item> list4 = this.mItems;
        String str2 = (list4 == null || (item3 = list4.get(position)) == null) ? null : item3.getmId();
        List<? extends Item> list5 = this.mItems;
        String adRequestId = (list5 == null || (item2 = list5.get(position)) == null) ? null : item2.getAdRequestId();
        List<? extends Item> list6 = this.mItems;
        SFTabbed1Fragment companion2 = companion.getInstance(mUrl, i10, z10, userTier, position, str, str2, adRequestId, (list6 == null || (item = list6.get(position)) == null) ? null : item.getBannerId(), this.singleTab);
        companion2.setGAData(this.gaListener, companion2.getMGAData());
        ViewGroup viewGroup = this.parent;
        Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        companion2.setParentRV((RecyclerView) viewGroup);
        companion2.setSfView(this.sfview);
        List<? extends Item> list7 = this.mItems;
        companion2.setSfItem(list7 != null ? list7.get(position) : null);
        companion2.setCustomAction(this.customAction);
        return companion2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getPageTitle$lambda$4$lambda$3$lambda$2(Item item, int i10, Tabbed1Adapter tabbed1Adapter) {
        item.setPosition(i10);
        SFBaseViewHolder sFBaseViewHolder = tabbed1Adapter.sfBaseVH;
        if (sFBaseViewHolder != null) {
            sFBaseViewHolder.handleGAImpression(item, i10);
        }
    }

    private final void logD(String msg) {
        LogUtils.d("Tabbed1Adapter", msg);
    }

    @Override // androidx.viewpager.widget.MY3jR
    public int getCount() {
        List<? extends Item> list = this.mItems;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final IGAHandlerListener getGaListener() {
        return this.gaListener;
    }

    @Override // androidx.fragment.app.UjGBKKw
    public Fragment getItem(int position) {
        return getInfiniteFragment(position);
    }

    @Override // androidx.viewpager.widget.MY3jR
    public int getItemPosition(Object object) {
        Intrinsics.checkNotNullParameter(object, "object");
        if (this.reloadFragments || getHardResetValue()) {
            return -2;
        }
        return super.getItemPosition(object);
    }

    public final TabLayout getLayoutTabs() {
        return this.layoutTabs;
    }

    @Override // androidx.viewpager.widget.MY3jR
    public CharSequence getPageTitle(final int position) {
        List<? extends Item> list = this.mItems;
        if (list == null) {
            return "";
        }
        final Item item = list.get(position);
        String str = null;
        if (item != null) {
            this.tabItemIdSet.add(item.getmId());
            TabLayout tabLayout = this.layoutTabs;
            logD("getPageTitle called " + (tabLayout != null ? tabLayout.getChildAt(position) : null));
            TabLayout tabLayout2 = this.layoutTabs;
            if (tabLayout2 != null) {
                tabLayout2.post(new Runnable() { // from class: net.one97.storefront.view.adapter.O5Z56VT6
                    @Override // java.lang.Runnable
                    public final void run() {
                        Tabbed1Adapter.getPageTitle$lambda$4$lambda$3$lambda$2(item, position, this);
                    }
                });
            }
            str = item.getmName();
        }
        return str == null ? "" : str;
    }

    public final ViewGroup getParent() {
        return this.parent;
    }

    public final SFBaseViewHolder getSfBaseVH() {
        return this.sfBaseVH;
    }

    public final View getSfview() {
        return this.sfview;
    }

    public final boolean getSingleTab() {
        return this.singleTab;
    }

    public final HashSet<String> getTabItemIdSet() {
        return this.tabItemIdSet;
    }

    public final void setGAData(Map<String, ? extends Object> gaData) {
        this.mGAData = gaData;
    }

    public final void setIsSingleTab(boolean singleTab) {
        this.singleTab = singleTab;
    }

    public final void setLayoutTabs(TabLayout tabLayout) {
        this.layoutTabs = tabLayout;
    }

    public final void setSfView(View view) {
        this.sfview = view;
    }

    public final void setSfview(View view) {
        this.sfview = view;
    }

    public final void setSingleTab(boolean z10) {
        this.singleTab = z10;
    }

    public final void setTabsLayout(TabLayout layoutTabs) {
        Intrinsics.checkNotNullParameter(layoutTabs, "layoutTabs");
        this.layoutTabs = layoutTabs;
    }

    public final void updateData(List<? extends Item> items, int adapterPosition, boolean showProductPrice) {
        try {
            this.mItems = items;
            this.mAdapterPosition = adapterPosition;
            this.showProductPrice = showProductPrice;
            notifyDataSetChanged();
        } catch (Exception e10) {
            logD("updateData() exception: " + e10);
        }
    }
}
