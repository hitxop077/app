package net.one97.storefront.view.adapter;

import android.os.Bundle;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.Objects;
import net.one97.storefront.R;
import net.one97.storefront.databinding.LytBannerItemBinding;
import net.one97.storefront.databinding.LytIframeBannerBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.DataBindingUtils;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFHandler;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.view.util.TimerUtils;
import net.one97.storefront.view.viewbindings.CommonViewBindings;
import net.one97.storefront.view.viewbindings.SFItemDiffCallback;
import net.one97.storefront.view.viewholder.SFIFrameVH;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class BannerItemRVAdapter extends SFItemRVAdapter {
    RecyclerView bannerRecyclerView;
    CustomAction customAction;
    IGAHandlerListener igaHandlerListener;
    SFHandler sfHandler;
    private View view;

    /* JADX INFO: renamed from: net.one97.storefront.view.adapter.BannerItemRVAdapter$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$net$one97$storefront$utils$SFConstants$BANNER_CASE;

        static {
            int[] iArr = new int[SFConstants.BANNER_CASE.values().length];
            $SwitchMap$net$one97$storefront$utils$SFConstants$BANNER_CASE = iArr;
            try {
                iArr[SFConstants.BANNER_CASE.HOCKEY_CURVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$net$one97$storefront$utils$SFConstants$BANNER_CASE[SFConstants.BANNER_CASE.VIDEO_ADS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$net$one97$storefront$utils$SFConstants$BANNER_CASE[SFConstants.BANNER_CASE.PROGRAMMATIC_ADS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public BannerItemRVAdapter(View view, List<Item> list, IGAHandlerListener iGAHandlerListener, Long l10, CustomAction customAction) {
        super(view, list, iGAHandlerListener, l10, customAction);
        this.bannerRecyclerView = null;
        this.view = view;
        this.igaHandlerListener = iGAHandlerListener;
        this.customAction = customAction;
    }

    public int getActualCount() {
        return super.getItemCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public long getItemId(int i10) {
        return (getItemViewType(i10) == 1348 || getItemViewType(i10) == 1349) ? this.mItemList.get(i10).getmItemId().longValue() : i10;
    }

    @Override // net.one97.storefront.view.adapter.SFItemRVAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        int viewType = ViewHolderFactory.getViewType(this.mItemList.get(i10).getParentType());
        if (ViewHolderFactory.TYPE_BANNER_2.equalsIgnoreCase(this.mItemList.get(i10).getParentType()) || ViewHolderFactory.TYPE_BANNER_3.equalsIgnoreCase(this.mItemList.get(i10).getParentType())) {
            boolean zHasValidTimerData = TimerUtils.INSTANCE.hasValidTimerData(this.mItemList.get(i10));
            SFConstants.BANNER_CASE banner_caseCheckBannerCase = SFUtils.INSTANCE.checkBannerCase(this.mItemList.get(i10));
            Objects.toString(banner_caseCheckBannerCase);
            if (banner_caseCheckBannerCase.equals(SFConstants.BANNER_CASE.HOCKEY_CURVE)) {
                return ViewHolderFactory.BANNER_HOCKEY_CURVE;
            }
            if (banner_caseCheckBannerCase.equals(SFConstants.BANNER_CASE.PROGRAMMATIC_ADS)) {
                return ViewHolderFactory.BANNER_PROGRAMMATIC_ADS;
            }
            if (banner_caseCheckBannerCase.equals(SFConstants.BANNER_CASE.VIDEO_ADS)) {
                return ViewHolderFactory.CAROUSEL_VIDEO_ITEM;
            }
            if (zHasValidTimerData) {
                return ViewHolderFactory.BANNER_TIMER;
            }
        }
        return viewType;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.bannerRecyclerView = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        super.onDetachedFromRecyclerView(recyclerView);
        this.bannerRecyclerView = null;
    }

    @Override // net.one97.storefront.view.adapter.SFItemRVAdapter
    public boolean setData(View view, List<Item> list, Long l10) {
        this.view = view;
        updateAdapter(view, view.mItems);
        return true;
    }

    public void setSfHandler(SFHandler sFHandler) {
        this.sfHandler = sFHandler;
    }

    public void updateAdapter(View view, List<Item> list) {
        androidx.recyclerview.widget.JQAVH.N1vNRFSd n1vNRFSdAXYSYCVY = androidx.recyclerview.widget.JQAVH.aXYSYCVY(new SFItemDiffCallback(getCurrentItemList(), list, null));
        updateVariables(view, list, view.getId());
        n1vNRFSdAXYSYCVY.zDWsfFRp(this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.GMtmhHQ gMtmhHQ, int i10, List list) {
        onBindViewHolder((SFItemRVViewHolder) gMtmhHQ, i10, (List<Object>) list);
    }

    @Override // net.one97.storefront.view.adapter.SFItemRVAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public SFItemRVViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        Objects.toString(viewGroup);
        if (i10 != 1348 && i10 != 1349) {
            SFItemRVViewHolder sFItemRVViewHolderOnCreateViewHolder = super.onCreateViewHolder(viewGroup, i10);
            androidx.databinding.VI3TfJlk vI3TfJlk = sFItemRVViewHolderOnCreateViewHolder.getmChildBinding();
            if (vI3TfJlk instanceof LytBannerItemBinding) {
                LytBannerItemBinding lytBannerItemBinding = (LytBannerItemBinding) vI3TfJlk;
                CommonViewBindings.setBannerDimensionRatio(lytBannerItemBinding.accViewPagerLayout, this.view.getType());
                CommonViewBindings.setBannerMargins(lytBannerItemBinding.accViewPagerLayout, this.view.getClassName(), this.view.getStorefrontUiType());
            }
            return sFItemRVViewHolderOnCreateViewHolder;
        }
        SFIFrameVH sFIFrameVH = new SFIFrameVH((LytIframeBannerBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.lyt_iframe_banner), this.igaHandlerListener, this.customAction, this.view, this.sfHandler);
        androidx.databinding.VI3TfJlk vI3TfJlk2 = sFIFrameVH.getmChildBinding();
        LogUtils.e("testing", "setBannerDimensionRatio -> " + vI3TfJlk2);
        LytIframeBannerBinding lytIframeBannerBinding = (LytIframeBannerBinding) vI3TfJlk2;
        CommonViewBindings.setAllChildrenDimensionRatio(lytIframeBannerBinding.accViewPagerLayout, this.view.getType());
        CommonViewBindings.setBannerMargins(lytIframeBannerBinding.accViewPagerLayout, this.view.getClassName(), this.view.getStorefrontUiType());
        return sFIFrameVH;
    }

    @Override // net.one97.storefront.view.adapter.SFItemRVAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onViewAttachedToWindow(SFItemRVViewHolder sFItemRVViewHolder) {
        sFItemRVViewHolder.getVHLifecycle().setVHAttached(true);
        int adapterPosition = sFItemRVViewHolder.getAdapterPosition();
        if (adapterPosition < 0 || adapterPosition >= getCurrentItemList().size()) {
            SFConstants.logMsg("Banner VH attached but not in range " + adapterPosition + "range = " + getCurrentItemList().size());
            return;
        }
        Item item = getCurrentItemList().get(adapterPosition);
        item.isCacheResponse();
        if (sFItemRVViewHolder.getGAData() == null) {
            sFItemRVViewHolder.setGAData(this.view.getGaData());
        }
        sFItemRVViewHolder.attachItem(item);
        int i10 = AnonymousClass1.$SwitchMap$net$one97$storefront$utils$SFConstants$BANNER_CASE[SFUtils.INSTANCE.checkBannerCase(item).ordinal()];
        if (i10 == 1 || i10 == 2) {
            return;
        }
        if (i10 == 3) {
            String adType = item.getAdType();
            if (adType == null || SFConstants.ADS_TYPE_JS.equalsIgnoreCase(adType) || "html".equalsIgnoreCase(adType) || "iframe".equalsIgnoreCase(adType)) {
                return;
            } else {
                "image".equalsIgnoreCase(adType);
            }
        }
        item.isCacheResponse();
        if (sFItemRVViewHolder instanceof SFIFrameVH) {
            ((SFIFrameVH) sFItemRVViewHolder).fireGAImpression();
        } else {
            sFItemRVViewHolder.handleGAImpression(item, adapterPosition);
        }
        SFConstants.logMsg("Scheduled a post for banner at pos " + adapterPosition + SFConstants.getItemDetails(item));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onViewDetachedFromWindow(SFItemRVViewHolder sFItemRVViewHolder) {
        sFItemRVViewHolder.getVHLifecycle().setVHAttached(false);
        int adapterPosition = sFItemRVViewHolder.getAdapterPosition();
        if (adapterPosition < 0 || adapterPosition >= getCurrentItemList().size()) {
            return;
        }
        sFItemRVViewHolder.detachItem(getCurrentItemList().get(adapterPosition));
    }

    @Override // net.one97.storefront.view.adapter.SFItemRVAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(SFItemRVViewHolder sFItemRVViewHolder, int i10) {
        super.onBindViewHolder(sFItemRVViewHolder, i10 % getActualCount());
        if (sFItemRVViewHolder instanceof SFIFrameVH) {
            ((SFIFrameVH) sFItemRVViewHolder).updateView(this.view);
        }
        onViewAttachedToWindow(sFItemRVViewHolder);
        LogUtils.d("jankchangesf", "onBind :: BannerItemRVAdapter " + i10);
    }

    public BannerItemRVAdapter(IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(iGAHandlerListener, customAction);
        this.bannerRecyclerView = null;
        this.igaHandlerListener = iGAHandlerListener;
        this.customAction = customAction;
    }

    public void onBindViewHolder(SFItemRVViewHolder sFItemRVViewHolder, int i10, List<Object> list) {
        if (sFItemRVViewHolder instanceof SFIFrameVH) {
            ((SFIFrameVH) sFItemRVViewHolder).updateView(this.view);
        }
        if (!list.isEmpty() && (list.get(0) instanceof Bundle)) {
            sFItemRVViewHolder.rebindItem(getCurrentItemList().get(i10), i10, (Bundle) list.get(0));
            onViewAttachedToWindow(sFItemRVViewHolder);
            return;
        }
        super.onBindViewHolder((RecyclerView.GMtmhHQ) sFItemRVViewHolder, i10, list);
    }
}
