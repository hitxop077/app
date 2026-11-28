package net.one97.storefront.view.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import java.util.List;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.databinding.ItemH1FullBannerBinding;
import net.one97.storefront.databinding.ItemVpH1BannerHomeBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.listeners.IParentListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.DataBindingUtils;
import net.one97.storefront.utils.GaHandler;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.view.actions.IResetListener;
import net.one97.storefront.view.viewholder.SFBaseViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class SliderViewPagerAdapter extends androidx.viewpager.widget.MY3jR {
    private CustomAction customAction;
    private IGAHandlerListener igaHandlerListener;
    private int listMultiplier;
    private int listSize;
    private List<Item> mItems;
    private androidx.databinding.VI3TfJlk mViewDataBinding;
    private String mtype;
    private IParentListener parentListener;

    private SliderViewPagerAdapter(List<Item> list, String str) {
        this.listMultiplier = 100;
        this.mItems = list;
        this.listSize = list == null ? 0 : list.size();
        this.mtype = str;
    }

    private void bindH1Banner(ViewGroup viewGroup) {
        this.mViewDataBinding = DataBindingUtils.getViewBinding(viewGroup, R.layout.item_vp_h1_banner_home);
    }

    private void bindH1FullBanner(ViewGroup viewGroup) {
        this.mViewDataBinding = DataBindingUtils.getViewBinding(viewGroup, R.layout.item_h1_full_banner);
    }

    private void setupViewData(Item item) {
        androidx.databinding.VI3TfJlk vI3TfJlk = this.mViewDataBinding;
        if (vI3TfJlk != null) {
            vI3TfJlk.setVariable(BR.item, item);
            this.mViewDataBinding.setVariable(BR.handler, this);
            this.mViewDataBinding.executePendingBindings();
        }
    }

    @Override // androidx.viewpager.widget.MY3jR
    public void destroyItem(ViewGroup viewGroup, int i10, Object obj) {
        View view = (View) obj;
        if (view instanceof RelativeLayout) {
            ((RelativeLayout) view).removeAllViews();
        }
        try {
            view.setOnClickListener(null);
            view.removeCallbacks(null);
            viewGroup.removeView(view);
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    public int getActualCount() {
        return this.listSize;
    }

    public View.OnClickListener getClickListener(final Item item) {
        return new View.OnClickListener() { // from class: net.one97.storefront.view.adapter.SliderViewPagerAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SliderViewPagerAdapter.this.handleDeepLink(item);
            }
        };
    }

    public Context getContext() {
        CustomAction customAction = this.customAction;
        return (customAction == null || customAction.getActivityListener() == null) ? this.mViewDataBinding.getRoot().getContext() : this.customAction.getActivityListener().getHostActivity();
    }

    @Override // androidx.viewpager.widget.MY3jR
    public int getCount() {
        if (this.mItems == null) {
            return 0;
        }
        if (getActualCount() > 1) {
            return getActualCount() * this.listMultiplier;
        }
        return 1;
    }

    public CustomAction getCustomAction() {
        return this.customAction;
    }

    public String getRequestId() {
        IGAHandlerListener iGAHandlerListener = this.igaHandlerListener;
        if (iGAHandlerListener == null || TextUtils.isEmpty(iGAHandlerListener.getClientRequestID())) {
            return SFArtifact.isSFListenerAvailable() ? SFArtifact.getInstance().getCommunicationListener().getClientRequestID() : "";
        }
        return this.igaHandlerListener.getClientRequestID();
    }

    public AppCompatImageView getView() {
        androidx.databinding.VI3TfJlk vI3TfJlk = this.mViewDataBinding;
        if (vI3TfJlk == null) {
            return null;
        }
        if (vI3TfJlk instanceof ItemVpH1BannerHomeBinding) {
            return ((ItemVpH1BannerHomeBinding) vI3TfJlk).h1ViewpagerImage;
        }
        if (vI3TfJlk instanceof ItemH1FullBannerBinding) {
            return ((ItemH1FullBannerBinding) vI3TfJlk).h1FullAvatar;
        }
        return null;
    }

    public void handleDeepLink(Item item) {
        if (SFBaseViewHolder.isSfImplementationAvailable()) {
            IGAHandlerListener iGAHandlerListener = this.igaHandlerListener;
            if (iGAHandlerListener == null || !iGAHandlerListener.isClickEnable()) {
                GaHandler.getInstance().fireClickEvent(item, this.mItems.indexOf(item));
            } else {
                this.igaHandlerListener.onItemClick(item, this.mItems.indexOf(item));
            }
            SFArtifact.getInstance().getCommunicationListener().handleDeepLink(CustomActionHelper.INSTANCE.getHostActivity(this.mViewDataBinding.getRoot().getContext(), this.customAction), item);
        }
    }

    @Override // androidx.viewpager.widget.MY3jR
    public Object instantiateItem(ViewGroup viewGroup, int i10) {
        int actualCount = i10 % (getActualCount() != 0 ? getActualCount() : 1);
        Item item = this.mItems.get(actualCount);
        if (this.mtype.equals(ViewHolderFactory.TYPE_H1_BANNER)) {
            bindH1Banner(viewGroup);
        } else if (this.mtype.equals(ViewHolderFactory.TYPE_H1_FULL_BANNER)) {
            bindH1FullBanner(viewGroup);
        }
        item.setPosition(actualCount);
        setupViewData(item);
        View root = this.mViewDataBinding.getRoot();
        viewGroup.addView(root);
        return root;
    }

    @Override // androidx.viewpager.widget.MY3jR
    public boolean isViewFromObject(View view, Object obj) {
        return view.equals(obj);
    }

    public void setData(List<Item> list, String str, IResetListener iResetListener) {
        this.mtype = str;
        this.mItems = list;
        this.listSize = list != null ? list.size() : 0;
        notifyDataSetChanged();
        iResetListener.onReset();
    }

    public SliderViewPagerAdapter(List<Item> list, String str, boolean z10, IGAHandlerListener iGAHandlerListener, IParentListener iParentListener, CustomAction customAction) {
        this(list, str);
        this.igaHandlerListener = iGAHandlerListener;
        if (!z10) {
            this.listMultiplier = 1;
        }
        this.parentListener = iParentListener;
        this.customAction = customAction;
    }
}
