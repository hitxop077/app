package net.one97.storefront.view.adapter;

import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.IntCompanionObject;
import net.one97.storefront.R;
import net.one97.storefront.databinding.ItemCarousel13Binding;
import net.one97.storefront.databinding.LytIframeBannerBinding;
import net.one97.storefront.databinding.LytItemVideoPlayerBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.DataBindingUtils;
import net.one97.storefront.utils.SFClientUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.view.viewholder.SFCarouselItem13;
import net.one97.storefront.view.viewholder.SFIFrameVH;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.view.viewholder.carousel.CarouselVideoController;
import net.one97.storefront.view.viewholder.carousel.CarouselVideoViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class HomeCarousel13Adapter extends RecyclerView.GU39Hcg {
    private CustomAction customAction;
    private IGAHandlerListener gaHandler;
    private List<Item> items;
    private View mView;
    private RecyclerView rv;
    private int screenSize;
    private CarouselVideoController videoController;
    private final String viewType;
    private int adapterPosition = -1;
    private final Map<Integer, CarouselVideoViewHolder> videoHolders = new HashMap();

    public HomeCarousel13Adapter(List<Item> list, View view, IGAHandlerListener iGAHandlerListener, CustomAction customAction, int i10, String str) {
        this.viewType = str;
        this.items = list;
        this.gaHandler = iGAHandlerListener;
        this.mView = view;
        this.screenSize = i10;
        this.customAction = customAction;
    }

    private void clearVideoHolders() {
        this.videoHolders.size();
        this.videoHolders.clear();
    }

    private Item getItem(List<Item> list, int i10) {
        int size = i10 % list.size();
        if (size < 0 || size >= list.size()) {
            return null;
        }
        return list.get(size);
    }

    private void setGaData(int i10) {
        if (this.items.size() <= 0 || this.items.get(i10) == null || this.mView.getGaData() == null) {
            return;
        }
        this.items.get(i10).setGaData(this.mView.getGaData());
    }

    private boolean shouldRenderAsCarouselVideo(Item item) {
        String adType = item.getAdType();
        if (adType == null || adType.trim().isEmpty()) {
            return item.isValidVideo();
        }
        return "video".equalsIgnoreCase(adType.trim()) && item.isValidVideo();
    }

    public int getActualCount() {
        List<Item> list = this.items;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        return this.items.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        List<Item> list = this.items;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        if (!ViewHolderFactory.DYNAMIC_BANNER_WIDGET.equals(this.mView.getType())) {
            return this.items.size();
        }
        if (this.mView.getOrientation() == SFUtils.BannerOrientation.VERTICAL || this.items.size() == 1) {
            return this.items.size();
        }
        return (this.mView.getmMetaLayout() == null || this.mView.getmMetaLayout().isPeakin() || SFClientUtils.isHomeClient(this.gaHandler)) ? IntCompanionObject.MAX_VALUE : this.items.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public long getItemId(int i10) {
        return (getItemViewType(i10) == 1348 || getItemViewType(i10) == 1349) ? this.items.get(i10).getmItemId().longValue() : i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        Item item = getItem(this.items, i10);
        if (item == null) {
            return super.getItemViewType(i10);
        }
        int viewType = ViewHolderFactory.getViewType(item.getParentType());
        SFConstants.BANNER_CASE banner_caseCheckBannerCase = SFUtils.INSTANCE.checkBannerCase(item);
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
        return (("banner-curtain".equals(this.viewType) || ViewHolderFactory.TYPE_BANNER_CURTAIN_HOME_CLASS.equals(this.viewType)) && shouldRenderAsCarouselVideo(item)) ? ViewHolderFactory.CAROUSEL_VIDEO_ITEM : viewType;
    }

    public CarouselVideoViewHolder getVideoHolderAt(int i10) {
        return this.videoHolders.get(Integer.valueOf(i10));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.rv = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        super.onDetachedFromRecyclerView(recyclerView);
        this.rv = null;
    }

    public void registerVideoHolder(int i10, CarouselVideoViewHolder carouselVideoViewHolder) {
        this.videoHolders.put(Integer.valueOf(i10), carouselVideoViewHolder);
    }

    public void setItem(List<Item> list, View view) {
        clearVideoHolders();
        if (list.size() <= 0) {
            list = this.items;
        }
        this.items = list;
        this.mView = view;
        notifyDataSetChanged();
    }

    public void setVideoController(CarouselVideoController carouselVideoController) {
        this.videoController = carouselVideoController;
    }

    public void unregisterVideoHolder(int i10) {
        this.videoHolders.remove(Integer.valueOf(i10));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(SFItemRVViewHolder sFItemRVViewHolder, int i10) {
        int size = i10 % this.items.size();
        setGaData(size);
        if (sFItemRVViewHolder instanceof CarouselVideoViewHolder) {
            ((CarouselVideoViewHolder) sFItemRVViewHolder).bindItemForCarousel(this.items.get(size), this.mView, size);
            return;
        }
        if (sFItemRVViewHolder instanceof SFCarouselItem13) {
            SFCarouselItem13 sFCarouselItem13 = (SFCarouselItem13) sFItemRVViewHolder;
            sFCarouselItem13.setMaxItemCount(getItemCount());
            sFCarouselItem13.bindItem(this.items.get(size), this.mView, this.rv);
        } else if (sFItemRVViewHolder instanceof SFIFrameVH) {
            ((SFIFrameVH) sFItemRVViewHolder).updateView(this.mView);
            sFItemRVViewHolder.bindItem(this.items.get(i10), i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public SFItemRVViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        if (i10 != 1348 && i10 != 1349) {
            if (i10 != 1350) {
                return new SFCarouselItem13((ItemCarousel13Binding) DataBindingUtils.getViewBinding(viewGroup, R.layout.item_carousel_1_3), this.gaHandler, this.customAction, this.screenSize, this.viewType, this.mView);
            }
            CarouselVideoViewHolder carouselVideoViewHolder = new CarouselVideoViewHolder((LytItemVideoPlayerBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.lyt_item_video_player), this.gaHandler, this.customAction, viewGroup, this.screenSize, this.viewType, this.mView);
            carouselVideoViewHolder.setCarouselController(this.videoController);
            return carouselVideoViewHolder;
        }
        SFIFrameVH sFIFrameVH = new SFIFrameVH((LytIframeBannerBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.lyt_iframe_banner), this.gaHandler, this.customAction, this.mView);
        ConstraintLayout constraintLayout = sFIFrameVH.getBinding().accViewPagerLayout;
        View view = this.mView;
        String aspectRatio = (view == null || view.getmMetaLayout() == null) ? "1" : this.mView.getmMetaLayout().getAspectRatio();
        int dimension = 0;
        if (constraintLayout != null) {
            androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8 = new androidx.constraintlayout.widget.RFQ3AA8();
            rfq3aa8.mTWLV(constraintLayout);
            for (int i11 = 0; i11 < constraintLayout.getChildCount(); i11++) {
                android.view.View childAt = constraintLayout.getChildAt(i11);
                if (childAt != null) {
                    rfq3aa8.gOqrBax(childAt.getId(), aspectRatio + ":1");
                }
            }
            rfq3aa8.rjljd6i(constraintLayout);
        }
        if (ViewHolderFactory.TYPE_BANNER_CURTAIN_HOME_CLASS.equalsIgnoreCase(this.viewType)) {
            dimension = (int) constraintLayout.getContext().getResources().getDimension(R.dimen.dimen_12dp);
            constraintLayout.setBackground(null);
            constraintLayout.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(constraintLayout.getContext(), R.drawable.sf_banner_curtain_rounded));
            constraintLayout.setClipToOutline(true);
        } else {
            constraintLayout.setBackground(null);
        }
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.leftMargin = dimension;
            marginLayoutParams.rightMargin = dimension;
        }
        return sFIFrameVH;
    }
}
