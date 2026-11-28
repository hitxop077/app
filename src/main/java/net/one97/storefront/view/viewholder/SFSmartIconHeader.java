package net.one97.storefront.view.viewholder;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.SortedMap;
import java.util.TreeMap;
import net.one97.storefront.R;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.ViewUtils;
import net.one97.storefront.customviews.DotsIndicatorDecoration;
import net.one97.storefront.databinding.ItemSmartHeaderRootBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFClientUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.view.adapter.SFItemRVAdapter;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class SFSmartIconHeader extends SFItemVHWithRV {
    private static final int ITEM_COUNT = 3;
    private ItemSmartHeaderRootBinding binding;
    private CustomAction customAction;

    public SFSmartIconHeader(ItemSmartHeaderRootBinding itemSmartHeaderRootBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(itemSmartHeaderRootBinding, iGAHandlerListener, customAction);
        this.binding = itemSmartHeaderRootBinding;
        this.customAction = customAction;
        if (SFClientUtils.isHomeClient(iGAHandlerListener)) {
            if (!ImageUtility.isActivitydestroyed(getContext())) {
                ImageUtility.loadDrawableAsync(itemSmartHeaderRootBinding.backgroundImage, getContext(), R.drawable.smart_icon_bg_rec);
            }
            SFClientUtils.setHomeMargins(itemSmartHeaderRootBinding.accClParent);
        }
        itemSmartHeaderRootBinding.accRvThinBanner.setNestedScrollingEnabled(false);
    }

    private MetaDetails getMetaDetails() {
        CustomAction customAction = this.customAction;
        if (customAction == null || customAction.getIsfContainerDataProvider() == null || this.customAction.getIsfContainerDataProvider().getMetaDetails() == null) {
            return null;
        }
        return this.customAction.getIsfContainerDataProvider().getMetaDetails();
    }

    public static void labelVisibility(View view, List<Item> list, int i10) {
        int i11 = 4;
        try {
            if (!TextUtils.isEmpty(list.get(i10).getLayout().getmLabel())) {
                i11 = 0;
            }
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
        view.setVisibility(i11);
    }

    private net.one97.storefront.modal.sfcommon.View modifyView(net.one97.storefront.modal.sfcommon.View view) {
        view.setSmartItems(setWalletStripMapData(view.getItems()));
        return view;
    }

    public static void setHomeMargins(ViewGroup viewGroup, boolean z10) {
        if (viewGroup == null || !(viewGroup.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams();
        int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(15);
        if (!z10) {
            iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(3);
        }
        marginLayoutParams.bottomMargin = iOsx7Pl0E;
        marginLayoutParams.topMargin = p497q7.LNd998w.osx7Pl0E(0);
    }

    public static void setText(TextView textView, Item item) {
        if (item != null) {
            try {
                if (!TextUtils.isEmpty(item.getmName())) {
                    textView.setText(item.getmName());
                    return;
                }
            } catch (Exception e10) {
                LogUtils.printStackTrace(e10);
                return;
            }
        }
        textView.setVisibility(8);
    }

    public static void setTextnew(TextView textView, List<Item> list, int i10) {
        if (list != null) {
            try {
                if (list.get(i10) != null) {
                    textView.setText(list.get(i10).getmName());
                    return;
                }
            } catch (Exception e10) {
                LogUtils.printStackTrace(e10);
                return;
            }
        }
        textView.setVisibility(8);
    }

    private TreeMap<Integer, List<Item>> setWalletStripMapData(List<Item> list) {
        TreeMap<Integer, List<Item>> treeMap = new TreeMap<>();
        if (list != null && !list.isEmpty()) {
            treeMap.clear();
            int i10 = 0;
            int i11 = 0;
            while (i10 < list.size()) {
                int i12 = i10 + 3;
                ArrayList arrayList = new ArrayList();
                while (i10 < list.size() && i10 < i12) {
                    arrayList.add(list.get(i10));
                    i10++;
                }
                treeMap.put(Integer.valueOf(i11), arrayList);
                i11++;
                i10 = i12;
            }
        }
        return treeMap;
    }

    public static void setlableText(TextView textView, Item item) {
        if (item != null) {
            try {
                if (item.getLayout() != null && !TextUtils.isEmpty(item.getLayout().getmLabel())) {
                    textView.setText(item.getLayout().getmLabel());
                    return;
                }
            } catch (Exception e10) {
                LogUtils.printStackTrace(e10);
                return;
            }
        }
        textView.setVisibility(8);
    }

    @Override // net.one97.storefront.view.viewholder.SFItemVHWithRV
    public void addItemDecoration(RecyclerView recyclerView) {
        try {
            ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) recyclerView.getLayoutParams())).topMargin = (int) recyclerView.getContext().getResources().getDimension(R.dimen.dimen_10dp);
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    @Override // net.one97.storefront.view.viewholder.SFItemVHWithRV, net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(net.one97.storefront.modal.sfcommon.View view) {
        super.doBinding(modifyView(view));
        ImageView imageView = (ImageView) this.mViewDataBinding.getRoot().findViewById(R.id.img_bg);
        boolean z10 = false;
        if (imageView != null && !TextUtils.isEmpty(view.getImageUrl()) && !ImageUtility.isActivitydestroyed(getContext())) {
            imageView.setVisibility(0);
            ImageUtility.loadBackgroundDrawableAsync(imageView, getContext(), view.getImageUrl(), view.getVerticalName(), getMetaDetails());
            z10 = true;
        } else if (imageView != null) {
            imageView.setVisibility(8);
        }
        setHomeMargins(this.binding.accClParent, z10);
    }

    @Override // net.one97.storefront.view.viewholder.SFItemVHWithRV
    public SFItemRVAdapter getAdapter(net.one97.storefront.modal.sfcommon.View view) {
        view.setGaData(getGAData());
        return new SFItemRVAdapter(view, getItems(view), getIgaHandlerListener(), view.getId(), this.customAction);
    }

    @Override // net.one97.storefront.view.viewholder.SFItemVHWithRV
    public DotsIndicatorDecoration getDotIndicator() {
        int dimensionPixelSize = this.mViewDataBinding.getRoot().getContext().getResources().getDimensionPixelSize(R.dimen.radius);
        return new DotsIndicatorDecoration(dimensionPixelSize, dimensionPixelSize * 4, ViewUtils.convertDpToPixel(4.0f, this.itemView.getContext()), fc6oya3h.RFQ3AA8.eLbhX59K(this.mViewDataBinding.getRoot().getContext(), R.color.filter_gray_color), fc6oya3h.RFQ3AA8.eLbhX59K(this.mViewDataBinding.getRoot().getContext(), R.color.sf_new_white));
    }

    @Override // net.one97.storefront.view.viewholder.SFItemVHWithRV
    public List<Item> getItems(net.one97.storefront.modal.sfcommon.View view) {
        SortedMap<Integer, List<Item>> smartItems = view.getSmartItems();
        ArrayList arrayList = new ArrayList();
        if (smartItems != null) {
            for (int i10 = 0; i10 < smartItems.size(); i10++) {
                Item item = new Item();
                try {
                    item.setmId(SFArtifact.getInstance().getCommunicationListener().getClientRequestID() + i10);
                } catch (Exception e10) {
                    LogUtils.printStackTrace(e10);
                    item.setmId(String.valueOf(i10));
                }
                item.setItems(smartItems.get(Integer.valueOf(i10)));
                item.setParentType(ViewHolderFactory.LAYOUT_SMART_ICON_HEADER);
                arrayList.add(item);
            }
        }
        return arrayList;
    }

    @Override // net.one97.storefront.view.viewholder.SFItemVHWithRV
    public boolean shouldRemoveFling() {
        return false;
    }
}
