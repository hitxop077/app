package net.one97.storefront.widgets.component.smarticongrid.view;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import androidx.fragment.app.AfGFIA;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import androidx.viewpager.widget.ViewPager;
import com.airbnb.lottie.LottieAnimationView;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import net.one97.storefront.R;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.customviews.CirclePageIndicator;
import net.one97.storefront.databinding.SfGridPopupLayoutBinding;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.CategoryImpressionAndApiHandler;
import net.one97.storefront.utils.HomeUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.view.customviews.SFCustomPager;
import net.one97.storefront.view.viewmodel.HomeResponse;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import net.one97.storefront.widgets.component.smarticongrid.GTMDataController;
import net.one97.storefront.widgets.component.smarticongrid.constant.SmartIconGridConstants;
import net.one97.storefront.widgets.component.smarticongrid.model.GroupGridLayoutDataModel;
import net.one97.storefront.widgets.component.smarticongrid.viewmodel.SFSmartIconFragmentViewModel;
import net.one97.storefront.widgets.component.smarticongrid.viewmodel.SmartGridDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u0000 g2\u00020\u00012\u00020\u0002:\u0003higB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\n\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0012J\u000f\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\u0012J\u0019\u0010\u001f\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J-\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b&\u0010'J!\u0010)\u001a\u00020\t2\u0006\u0010(\u001a\u00020%2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\tH\u0016¢\u0006\u0004\b+\u0010\u0004J\u0017\u0010.\u001a\u00020\t2\b\u0010-\u001a\u0004\u0018\u00010,¢\u0006\u0004\b.\u0010/J'\u00104\u001a\u0012\u0012\u0004\u0012\u00020201j\b\u0012\u0004\u0012\u000202`32\u0006\u00100\u001a\u00020\u0014H\u0016¢\u0006\u0004\b4\u00105J'\u00109\u001a\u00020\t2\u0006\u00106\u001a\u00020\u00142\u0006\u00107\u001a\u0002022\u0006\u00108\u001a\u00020\u0014H\u0016¢\u0006\u0004\b9\u0010:J\u0015\u0010<\u001a\u00020\t2\u0006\u0010;\u001a\u00020\u0019¢\u0006\u0004\b<\u0010=J\u0015\u0010@\u001a\u00020\t2\u0006\u0010?\u001a\u00020>¢\u0006\u0004\b@\u0010AR\u001f\u0010G\u001a\u00060BR\u00020\u00008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\"\u0010I\u001a\u00020H8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010P\u001a\u00020O8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\"\u0010?\u001a\u00020V8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\u0018\u0010\\\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010^\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010`\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010_R\u0016\u0010b\u001a\u00020a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010d\u001a\u00020a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010cR&\u0010e\u001a\u0012\u0012\u0004\u0012\u00020\r01j\b\u0012\u0004\u0012\u00020\r`38\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010f¨\u0006j"}, d2 = {"Lnet/one97/storefront/widgets/component/smarticongrid/view/SFSmartIconFragment;", "Lsd/GU39Hcg;", "Lnet/one97/storefront/widgets/component/smarticongrid/view/SmartIconListFragment$ItemListListner;", "<init>", "()V", "Lnet/one97/storefront/customviews/CirclePageIndicator;", "indicator", "Landroidx/viewpager/widget/ViewPager;", "gridViewPager", "", "setupPagerIndicator", "(Lnet/one97/storefront/customviews/CirclePageIndicator;Landroidx/viewpager/widget/ViewPager;)V", "", "Lnet/one97/storefront/widgets/component/smarticongrid/model/GroupGridLayoutDataModel;", "reponseList", "handleResponseList", "(Ljava/util/List;)V", "setupViewPager", "(Landroidx/viewpager/widget/ViewPager;)V", "viewPager", "", "state", "handleScrollState", "(Landroidx/viewpager/widget/ViewPager;I)V", "setNextItemIfNeeded", "", "isScrollStateSettling", "()Z", "handleSetNextItem", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "Lnet/one97/storefront/widgets/component/smarticongrid/view/SFSmartIconFragment$OnItemClickListner;", "listner", "setItemClickListner", "(Lnet/one97/storefront/widgets/component/smarticongrid/view/SFSmartIconFragment$OnItemClickListner;)V", "position", "Ljava/util/ArrayList;", "Lnet/one97/storefront/modal/sfcommon/Item;", "Lkotlin/collections/ArrayList;", "getItemList", "(I)Ljava/util/ArrayList;", "pos", TooltipItemAddressModel.TYPE_ITEM, "listSize", "itemClick", "(ILnet/one97/storefront/modal/sfcommon/Item;I)V", "show", "showProgressbar", "(Z)V", "Lnet/one97/storefront/view/viewmodel/HomeResponse;", "dataModel", "onApiSuccess", "(Lnet/one97/storefront/view/viewmodel/HomeResponse;)V", "Lnet/one97/storefront/widgets/component/smarticongrid/view/SFSmartIconFragment$SmartIconPagerAdapter;", "smartIconPagerAdapter$delegate", "Lkotlin/Lazy;", "getSmartIconPagerAdapter", "()Lnet/one97/storefront/widgets/component/smarticongrid/view/SFSmartIconFragment$SmartIconPagerAdapter;", "smartIconPagerAdapter", "Lnet/one97/storefront/databinding/SfGridPopupLayoutBinding;", "dataBinding", "Lnet/one97/storefront/databinding/SfGridPopupLayoutBinding;", "getDataBinding", "()Lnet/one97/storefront/databinding/SfGridPopupLayoutBinding;", "setDataBinding", "(Lnet/one97/storefront/databinding/SfGridPopupLayoutBinding;)V", "Lnet/one97/storefront/widgets/component/smarticongrid/viewmodel/SFSmartIconFragmentViewModel;", "viewModel", "Lnet/one97/storefront/widgets/component/smarticongrid/viewmodel/SFSmartIconFragmentViewModel;", "getViewModel", "()Lnet/one97/storefront/widgets/component/smarticongrid/viewmodel/SFSmartIconFragmentViewModel;", "setViewModel", "(Lnet/one97/storefront/widgets/component/smarticongrid/viewmodel/SFSmartIconFragmentViewModel;)V", "Lnet/one97/storefront/widgets/component/smarticongrid/viewmodel/SmartGridDataModel;", "Lnet/one97/storefront/widgets/component/smarticongrid/viewmodel/SmartGridDataModel;", "getDataModel", "()Lnet/one97/storefront/widgets/component/smarticongrid/viewmodel/SmartGridDataModel;", "setDataModel", "(Lnet/one97/storefront/widgets/component/smarticongrid/viewmodel/SmartGridDataModel;)V", "itemClickListner", "Lnet/one97/storefront/widgets/component/smarticongrid/view/SFSmartIconFragment$OnItemClickListner;", "mCurrentPosition", "I", "mScrollState", "", "mViewType", "Ljava/lang/String;", "promotionName", "finalList", "Ljava/util/ArrayList;", "Companion", "SmartIconPagerAdapter", "OnItemClickListner", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFSmartIconFragment extends p562sd.GU39Hcg implements SmartIconListFragment.ItemListListner {
    public SfGridPopupLayoutBinding dataBinding;
    private OnItemClickListner itemClickListner;
    private int mCurrentPosition;
    private int mScrollState;
    public SFSmartIconFragmentViewModel viewModel;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: smartIconPagerAdapter$delegate, reason: from kotlin metadata */
    private final Lazy smartIconPagerAdapter = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.widgets.component.smarticongrid.view.N1vNRFSd
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SFSmartIconFragment.smartIconPagerAdapter_delegate$lambda$0(this.njNibPNp);
        }
    });
    private SmartGridDataModel dataModel = new SmartGridDataModel();
    private String mViewType = "";
    private String promotionName = "";
    private ArrayList<GroupGridLayoutDataModel> finalList = new ArrayList<>();

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JF\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\tH\u0002JT\u0010\u0011\u001a\u00020\u00052\u001a\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0013j\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\u00142\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\t2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000bH\u0007J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0002J\u0018\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0002¨\u0006\u001a"}, d2 = {"Lnet/one97/storefront/widgets/component/smarticongrid/view/SFSmartIconFragment$Companion;", "", "<init>", "()V", "addDataInGTMController", "", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "position", "", "name", "", "context", "Landroid/content/Context;", "containerInstanceId", "promotionName", "itemListSize", "sendImpressionEvent", "itemList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "parentPosition", "isSendImpressionElligible", "", "itemId", "addImpressionDataToCommonMap", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void addDataInGTMController(Item item, int position, String name, Context context, String containerInstanceId, String promotionName, int itemListSize) {
            ArrayList arrayList = new ArrayList();
            GTMDataController.Companion companion = GTMDataController.INSTANCE;
            String str = item.getmId();
            String str2 = item.getmGaCategory();
            String str3 = item.getmName();
            int parentBindPosition = item.getParentBindPosition() + 1;
            Item.LayoutData layout = item.getLayout();
            TreeMap<String, String> mappedItemsForGA = companion.getMappedItemsForGA(str, name, str2, str3, position, "", parentBindPosition, containerInstanceId, layout != null ? layout.mLabel : null, itemListSize);
            if (mappedItemsForGA == null) {
                mappedItemsForGA = new TreeMap<>();
            }
            arrayList.add(mappedItemsForGA);
            companion.addToQueue(arrayList, context, promotionName == null ? "" : promotionName);
        }

        private final void addImpressionDataToCommonMap(String itemId, String promotionName) {
            if (SFConstants.SMART_ICON_LIST_MORE.equals(promotionName)) {
                CategoryImpressionAndApiHandler.INSTANCE.getShowMoreImpressionsData().add(itemId);
            } else if (StringsKt.contains$default((CharSequence) promotionName, (CharSequence) SFConstants.DRAWER_POSTFIX, false, 2, (Object) null)) {
                CategoryImpressionAndApiHandler.INSTANCE.getCategoryPopupImpressionsData().add(itemId);
            }
        }

        private final boolean isSendImpressionElligible(String itemId, String promotionName) {
            if (SFConstants.SMART_ICON_LIST_MORE.equals(promotionName) && CategoryImpressionAndApiHandler.INSTANCE.getShowMoreImpressionsData().contains(itemId)) {
                return false;
            }
            return (StringsKt.contains$default((CharSequence) promotionName, (CharSequence) SFConstants.DRAWER_POSTFIX, false, 2, (Object) null) && CategoryImpressionAndApiHandler.INSTANCE.getCategoryPopupImpressionsData().contains(itemId)) ? false : true;
        }

        public static /* synthetic */ void sendImpressionEvent$default(Companion companion, ArrayList arrayList, Context context, String str, String str2, int i10, String str3, int i11, Object obj) {
            if ((i11 & 16) != 0) {
                i10 = -1;
            }
            int i12 = i10;
            if ((i11 & 32) != 0) {
                str3 = null;
            }
            companion.sendImpressionEvent(arrayList, context, str, str2, i12, str3);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x007f  */
        @JvmStatic
        public final void sendImpressionEvent(ArrayList<Item> itemList, Context context, String containerInstanceId, String name, int parentPosition, String promotionName) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(name, "name");
            if (itemList != null) {
                int i10 = 0;
                for (Item item : itemList) {
                    int i11 = i10 + 1;
                    if (!item.getAddedtoGA().booleanValue()) {
                        Companion companion = SFSmartIconFragment.INSTANCE;
                        String str = item.getmId();
                        Intrinsics.checkNotNullExpressionValue(str, "getmId(...)");
                        if (companion.isSendImpressionElligible(str, name)) {
                            item.setParentBindPosition(parentPosition);
                            HomeUtils.d("Impression Fired + " + item.getmName(), false);
                            companion.addDataInGTMController(item, i10, name, context, containerInstanceId == null ? item.getContainerinstatnceid() : containerInstanceId, promotionName, itemList.size());
                            item.setAddedtoGA(Boolean.TRUE);
                            String str2 = item.getmId();
                            Intrinsics.checkNotNullExpressionValue(str2, "getmId(...)");
                            companion.addImpressionDataToCommonMap(str2, name);
                        }
                    }
                    i10 = i11;
                }
            }
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\n"}, d2 = {"Lnet/one97/storefront/widgets/component/smarticongrid/view/SFSmartIconFragment$OnItemClickListner;", "", "onItemClick", "", "pos", "", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "size", "onTickerItemClick", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface OnItemClickListner {
        void onItemClick(int pos, Item item, int size);

        void onTickerItemClick(int pos, Item item);
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lnet/one97/storefront/widgets/component/smarticongrid/view/SFSmartIconFragment$SmartIconPagerAdapter;", "Landroidx/fragment/app/AfGFIA;", "Landroidx/fragment/app/FragmentManager;", "fm", "<init>", "(Lnet/one97/storefront/widgets/component/smarticongrid/view/SFSmartIconFragment;Landroidx/fragment/app/FragmentManager;)V", "", "position", "Lnet/one97/storefront/widgets/component/smarticongrid/view/SmartIconListFragment;", "getSmartIconListFragment", "(I)Lnet/one97/storefront/widgets/component/smarticongrid/view/SmartIconListFragment;", "", "setTickerClickListner", "(I)V", "", "deeplink", "Lnet/one97/storefront/modal/sfcommon/Item;", "constructItem", "(Ljava/lang/String;)Lnet/one97/storefront/modal/sfcommon/Item;", "Landroidx/fragment/app/Fragment;", "getItem", "(I)Landroidx/fragment/app/Fragment;", "getCount", "()I", "", TooltipItemAddressModel.TYPE_ITEM, "getItemPosition", "(Ljava/lang/Object;)I", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class SmartIconPagerAdapter extends AfGFIA {
        final /* synthetic */ SFSmartIconFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SmartIconPagerAdapter(SFSmartIconFragment sFSmartIconFragment, FragmentManager fm2) {
            super(fm2);
            Intrinsics.checkNotNullParameter(fm2, "fm");
            this.this$0 = sFSmartIconFragment;
        }

        private final Item constructItem(String deeplink) {
            Item item = new Item();
            item.setUrlType("cash_wallet");
            item.setmUrl(deeplink);
            return item;
        }

        private final SmartIconListFragment getSmartIconListFragment(int position) {
            SmartIconListFragment smartIconListFragment = new SmartIconListFragment();
            Bundle bundle = new Bundle();
            bundle.putInt(SmartIconGridConstants.KEY_HOME_POSITION, position);
            smartIconListFragment.setArguments(bundle);
            setTickerClickListner(position);
            return smartIconListFragment;
        }

        private final void setTickerClickListner(final int position) {
            LinearLayout linearLayout = this.this$0.getDataBinding().tickerLayout;
            final SFSmartIconFragment sFSmartIconFragment = this.this$0;
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.widgets.component.smarticongrid.view.XbU7b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SFSmartIconFragment.SmartIconPagerAdapter.setTickerClickListner$lambda$0(sFSmartIconFragment, position, this, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setTickerClickListner$lambda$0(SFSmartIconFragment sFSmartIconFragment, int i10, SmartIconPagerAdapter smartIconPagerAdapter, View view) {
            if (sFSmartIconFragment.finalList.size() > i10) {
                if (((GroupGridLayoutDataModel) sFSmartIconFragment.finalList.get(i10)).getMTickerItem().getMUrl() != null) {
                    OnItemClickListner onItemClickListner = sFSmartIconFragment.itemClickListner;
                    if (onItemClickListner != null) {
                        onItemClickListner.onTickerItemClick(i10, ((GroupGridLayoutDataModel) sFSmartIconFragment.finalList.get(i10)).getMTickerItem());
                    }
                } else {
                    SFArtifact.getInstance().getCommunicationListener().handleDeepLink(sFSmartIconFragment.getActivity(), smartIconPagerAdapter.constructItem("paytmmp://cash_wallet?featuretype=vip&screen=newvouchers"));
                }
            }
            sFSmartIconFragment.dismiss();
        }

        @Override // androidx.viewpager.widget.MY3jR
        public int getCount() {
            return this.this$0.finalList.size();
        }

        @Override // androidx.fragment.app.AfGFIA
        public Fragment getItem(int position) {
            return getSmartIconListFragment(position);
        }

        @Override // androidx.viewpager.widget.MY3jR
        public int getItemPosition(Object item) {
            Intrinsics.checkNotNullParameter(item, "item");
            return -2;
        }
    }

    private final SmartIconPagerAdapter getSmartIconPagerAdapter() {
        return (SmartIconPagerAdapter) this.smartIconPagerAdapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleResponseList(List<GroupGridLayoutDataModel> reponseList) {
        ArrayList<GroupGridLayoutDataModel> arrayList = new ArrayList<>(reponseList);
        this.finalList = arrayList;
        this.dataModel.setfinalList(arrayList);
        getSmartIconPagerAdapter().notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleScrollState(ViewPager viewPager, int state) {
        if (state == 0 && this.mScrollState == 1) {
            setNextItemIfNeeded(viewPager);
        }
    }

    private final void handleSetNextItem(ViewPager gridViewPager) {
        int count = getSmartIconPagerAdapter().getCount() - 1;
        int i10 = this.mCurrentPosition;
        if (i10 == 0) {
            gridViewPager.setCurrentItem(count, true);
        } else if (i10 == count) {
            gridViewPager.setCurrentItem(0, true);
        }
    }

    private final boolean isScrollStateSettling() {
        return this.mScrollState == 2;
    }

    @JvmStatic
    public static final void sendImpressionEvent(ArrayList<Item> arrayList, Context context, String str, String str2, int i10, String str3) {
        INSTANCE.sendImpressionEvent(arrayList, context, str, str2, i10, str3);
    }

    private final void setNextItemIfNeeded(ViewPager viewPager) {
        if (isScrollStateSettling()) {
            return;
        }
        handleSetNextItem(viewPager);
    }

    private final void setupPagerIndicator(CirclePageIndicator indicator, ViewPager gridViewPager) {
        if (indicator != null) {
            indicator.setViewPager(gridViewPager);
            indicator.setStrokeWidth(1.0f);
            indicator.setStrokeColor(fc6oya3h.RFQ3AA8.eLbhX59K(indicator.getContext(), R.color.sf_new_white));
            indicator.setFillColor(fc6oya3h.RFQ3AA8.eLbhX59K(indicator.getContext(), R.color.blue));
        }
    }

    private final void setupViewPager(final ViewPager gridViewPager) {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        if (gridViewPager != null) {
            gridViewPager.addOnPageChangeListener(new ViewPager.HicDZW() { // from class: net.one97.storefront.widgets.component.smarticongrid.view.SFSmartIconFragment$setupViewPager$1$1
                @Override // androidx.viewpager.widget.ViewPager.HicDZW
                public void onPageScrollStateChanged(int p10) {
                    if (SFArtifact.isSFListenerAvailable() && SFArtifact.getInstance().getCommunicationListener().getGTMBoolean(SmartIconGridConstants.IS_NEED_POPUP_SCROLL, true)) {
                        this.this$0.handleScrollState(gridViewPager, p10);
                        this.this$0.mScrollState = p10;
                    }
                }

                @Override // androidx.viewpager.widget.ViewPager.HicDZW
                public void onPageScrolled(int p10, float positionOffset, int positionOffsetPixels) {
                    if (booleanRef.element && positionOffset == 0.0f && positionOffsetPixels == 0) {
                        onPageSelected(0);
                        booleanRef.element = false;
                    }
                }

                @Override // androidx.viewpager.widget.ViewPager.HicDZW
                public void onPageSelected(int position) {
                    this.this$0.mCurrentPosition = position;
                    this.this$0.getDataModel().setPosition(position);
                    SFSmartIconFragment.Companion companion = SFSmartIconFragment.INSTANCE;
                    GroupGridLayoutDataModel groupGridLayoutDataModel = (GroupGridLayoutDataModel) CollectionsKt.getOrNull(this.this$0.finalList, position);
                    ArrayList<Item> mGridItemlist = groupGridLayoutDataModel != null ? groupGridLayoutDataModel.getMGridItemlist() : null;
                    Context context = gridViewPager.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    SFSmartIconFragment.Companion.sendImpressionEvent$default(companion, mGridItemlist, context, null, this.this$0.promotionName, 0, null, 48, null);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SmartIconPagerAdapter smartIconPagerAdapter_delegate$lambda$0(SFSmartIconFragment sFSmartIconFragment) {
        FragmentManager childFragmentManager = sFSmartIconFragment.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        return new SmartIconPagerAdapter(sFSmartIconFragment, childFragmentManager);
    }

    public final SfGridPopupLayoutBinding getDataBinding() {
        SfGridPopupLayoutBinding sfGridPopupLayoutBinding = this.dataBinding;
        if (sfGridPopupLayoutBinding != null) {
            return sfGridPopupLayoutBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dataBinding");
        return null;
    }

    public final SmartGridDataModel getDataModel() {
        return this.dataModel;
    }

    @Override // net.one97.storefront.widgets.component.smarticongrid.view.SmartIconListFragment.ItemListListner
    public ArrayList<Item> getItemList(int position) {
        return this.finalList.size() > position ? this.finalList.get(position).getMGridItemlist() : new ArrayList<>();
    }

    public final SFSmartIconFragmentViewModel getViewModel() {
        SFSmartIconFragmentViewModel sFSmartIconFragmentViewModel = this.viewModel;
        if (sFSmartIconFragmentViewModel != null) {
            return sFSmartIconFragmentViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    @Override // net.one97.storefront.widgets.component.smarticongrid.view.SmartIconListFragment.ItemListListner
    public void itemClick(int pos, Item item, int listSize) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (isStateSaved()) {
            return;
        }
        OnItemClickListner onItemClickListner = this.itemClickListner;
        if (onItemClickListner != null) {
            onItemClickListner.onItemClick(pos, item, listSize);
        }
        dismiss();
    }

    public final void onApiSuccess(HomeResponse dataModel) {
        Intrinsics.checkNotNullParameter(dataModel, "dataModel");
        getViewModel().handleApiResponse(dataModel).observe(getViewLifecycleOwner(), new RNKsLmd() { // from class: net.one97.storefront.widgets.component.smarticongrid.view.SFSmartIconFragment.onApiSuccess.1
            @Override // androidx.lifecycle.RNKsLmd
            public void onChanged(List<GroupGridLayoutDataModel> responseList) {
                Intrinsics.checkNotNullParameter(responseList, "responseList");
                SFSmartIconFragment.this.handleResponseList(responseList);
            }
        });
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        String string;
        super.onCreate(savedInstanceState);
        if (getActivity() == null) {
            dismiss();
        }
        setViewModel((SFSmartIconFragmentViewModel) new KpPYc30(this).eszJ2B0a(SFSmartIconFragmentViewModel.class));
        SFSmartIconFragmentViewModel viewModel = getViewModel();
        Bundle arguments = getArguments();
        ArrayList<String> stringArrayList = arguments != null ? arguments.getStringArrayList(SmartIconGridConstants.KEY_HOME_ICON_VIEW_ID) : null;
        Intrinsics.checkNotNull(stringArrayList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>");
        viewModel.setIconViewIds(stringArrayList);
        SFSmartIconFragmentViewModel viewModel2 = getViewModel();
        Bundle arguments2 = getArguments();
        ArrayList<String> stringArrayList2 = arguments2 != null ? arguments2.getStringArrayList(SmartIconGridConstants.KEY_HOME_TICKER_ID) : null;
        Intrinsics.checkNotNull(stringArrayList2, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>");
        viewModel2.setTickerViewIds(stringArrayList2);
        Bundle arguments3 = getArguments();
        if (arguments3 == null || (string = arguments3.getString(SmartIconGridConstants.VIEW_TYPE)) == null) {
            string = "";
        }
        this.mViewType = string;
        if (StringsKt.equals(ViewHolderFactory.LAYOUT_SMART_ICON_GROUP_GRID, string, true)) {
            this.promotionName = SFConstants.SMART_ICON_GROUP_GRID_DRAWER;
            return;
        }
        if (StringsKt.equals(ViewHolderFactory.LAYOUT_SMART_ICON_GROUP_GRID_4XN, this.mViewType, true)) {
            this.promotionName = SFConstants.SMART_ICON_GRID_4XN_DRAWER;
            return;
        }
        this.promotionName = this.mViewType + SFConstants.DRAWER_POSTFIX;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(0));
            }
            dialog.setCanceledOnTouchOutside(true);
            Window window2 = dialog.getWindow();
            if (window2 != null) {
                window2.setLayout(-2, -2);
            }
        }
        setDataBinding((SfGridPopupLayoutBinding) androidx.databinding.W7Cnq5.oZ7qYn(inflater, R.layout.sf_grid_popup_layout, container, false));
        return getDataBinding().getRoot();
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(-1, -2);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setWindowAnimations(R.style.sf_dialog_animation_fade);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getDataBinding().gridViewPager.setAdapter(getSmartIconPagerAdapter());
        CirclePageIndicator circlePageIndicator = getDataBinding().indicator;
        SFCustomPager gridViewPager = getDataBinding().gridViewPager;
        Intrinsics.checkNotNullExpressionValue(gridViewPager, "gridViewPager");
        setupPagerIndicator(circlePageIndicator, gridViewPager);
        getDataBinding().setDataModel(this.dataModel);
        getViewModel().loadData().observe(getViewLifecycleOwner(), new RNKsLmd() { // from class: net.one97.storefront.widgets.component.smarticongrid.view.SFSmartIconFragment.onViewCreated.1
            @Override // androidx.lifecycle.RNKsLmd
            public void onChanged(List<GroupGridLayoutDataModel> reponseList) {
                Intrinsics.checkNotNullParameter(reponseList, "reponseList");
                SFSmartIconFragment.this.handleResponseList(reponseList);
            }
        });
        setupViewPager(getDataBinding().gridViewPager);
        getDataBinding().popupLayout.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.widgets.component.smarticongrid.view.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.njNibPNp.dismiss();
            }
        });
    }

    public final void setDataBinding(SfGridPopupLayoutBinding sfGridPopupLayoutBinding) {
        Intrinsics.checkNotNullParameter(sfGridPopupLayoutBinding, "<set-?>");
        this.dataBinding = sfGridPopupLayoutBinding;
    }

    public final void setDataModel(SmartGridDataModel smartGridDataModel) {
        Intrinsics.checkNotNullParameter(smartGridDataModel, "<set-?>");
        this.dataModel = smartGridDataModel;
    }

    public final void setItemClickListner(OnItemClickListner listner) {
        this.itemClickListner = listner;
    }

    public final void setViewModel(SFSmartIconFragmentViewModel sFSmartIconFragmentViewModel) {
        Intrinsics.checkNotNullParameter(sFSmartIconFragmentViewModel, "<set-?>");
        this.viewModel = sFSmartIconFragmentViewModel;
    }

    public final void showProgressbar(boolean show) {
        LottieAnimationView lottieAnimationView = getDataBinding().progressLottie;
        if (show) {
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.playAnimation();
        } else {
            lottieAnimationView.setVisibility(8);
            lottieAnimationView.cancelAnimation();
        }
    }
}
