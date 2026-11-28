package net.one97.storefront.view.viewholder;

import android.app.Activity;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import net.one97.paytm.phoenix.provider.zRw.YiyAhAFssd;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.common.ViewUtils;
import net.one97.storefront.customviews.DotsIndicatorDecoration;
import net.one97.storefront.databinding.AdsCarousel13Binding;
import net.one97.storefront.databinding.Carousel13Binding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.listeners.ISnapPositionChangeListener;
import net.one97.storefront.listeners.ITimerListener;
import net.one97.storefront.listeners.SnapOnScrollListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.BannerLinearSnapHelper;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFHandler;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.adapter.HomeCarousel13Adapter;
import net.one97.storefront.view.viewholder.carousel.CarouselVideoController;
import net.one97.storefront.view.viewholder.carousel.CarouselVideoViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import net.one97.storefront.widgets.callback.LifeCycleModelListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class SFCarousel13 extends ClickableRVChildViewHolder implements ITimerListener, androidx.lifecycle.XR9Xco, CarouselVideoController {
    private static final int DEFAULT_SCROLL_DURATION_MS = 6000;
    private static final String IS_ON_PDS_CALLED = "isOnPSDCalled";
    private static final String IS_VIEW_DETACHED = "isViewDetached";
    private static final String STATE_KEY_AUTO_SCROLL_PAUSED = "isAutoScrollPausedForVideo";
    private static final String STATE_KEY_CAROUSEL_ACTIVE = "isCarouselActive";
    private static final String STATE_KEY_CURRENT_VIDEO_POSITION = "currentVisibleVideoPosition";
    private static final String TAG_VIDEO = "CarouselVideoController";
    private static final boolean VERBOSE_SCROLL_LOGGING = false;
    protected androidx.databinding.VI3TfJlk binding;
    private HomeCarousel13Adapter carousel13Adapter;
    private CustomAction customAction;
    private DotsIndicatorDecoration dotsIndicator;
    private BannerLinearSnapHelper helper;
    private LinearLayoutManager layoutManager;
    private androidx.recyclerview.widget.U080F linearSmoothScroller;
    private IGAHandlerListener listener;
    private ViewGroup parent;
    private RecyclerView.AXWzg4r parentScrollListener;
    protected RecyclerView recyclerView;
    protected int scrollCount;
    private SFHandler sfHandler;
    private SnapOnScrollListener snapOnScrollListener;
    private ISnapPositionChangeListener snaplistener;
    private boolean userDrag;
    public View view;
    private final String viewType;

    public SFCarousel13(androidx.databinding.VI3TfJlk vI3TfJlk, IGAHandlerListener iGAHandlerListener, CustomAction customAction, ViewGroup viewGroup, String str) {
        LifeCycleModelListener lifeCycleOwnerListener;
        androidx.lifecycle.RkdvoZ lifeCycleOwner;
        super(vI3TfJlk, iGAHandlerListener, customAction);
        this.scrollCount = -1;
        this.userDrag = false;
        this.viewType = str;
        this.binding = vI3TfJlk;
        this.listener = iGAHandlerListener;
        this.parent = viewGroup;
        this.customAction = customAction;
        this.dotsIndicator = getDotIndicator();
        boolean z10 = vI3TfJlk instanceof Carousel13Binding;
        if (z10) {
            Carousel13Binding carousel13Binding = (Carousel13Binding) vI3TfJlk;
            this.recyclerView = carousel13Binding.carousel13Rv;
            if ("v2".equalsIgnoreCase(getStorefrontUIType())) {
                updateDynamicBannerWidgetV2(carousel13Binding);
            }
        } else if (vI3TfJlk instanceof AdsCarousel13Binding) {
            AdsCarousel13Binding adsCarousel13Binding = (AdsCarousel13Binding) vI3TfJlk;
            this.recyclerView = adsCarousel13Binding.carousel13Rv;
            if ("v2".equalsIgnoreCase(getStorefrontUIType())) {
                updateAdsDynamicBannerWidgetV2(adsCarousel13Binding);
            }
        }
        configRV(this.recyclerView, customAction, this.listener);
        if (this.customAction != null && (lifeCycleOwnerListener = customAction.getLifeCycleOwnerListener()) != null && (lifeCycleOwner = lifeCycleOwnerListener.getLifeCycleOwner()) != null) {
            lifeCycleOwner.getLifecycle().eszJ2B0a(this);
        }
        if ("v1".equalsIgnoreCase(getStorefrontUIType()) && z10 && str.equalsIgnoreCase(ViewHolderFactory.TYPE_BANNER_CURTAIN_HOME_CLASS)) {
            Carousel13Binding carousel13Binding2 = (Carousel13Binding) vI3TfJlk;
            RecyclerView recyclerView = carousel13Binding2.carousel13Rv;
            int paddingLeft = recyclerView.getPaddingLeft();
            HomeRevampV3 homeRevampV3 = HomeRevampV3.INSTANCE;
            recyclerView.setPadding(paddingLeft, homeRevampV3.getTOP_BOTTOM_MARGIN_V3(), carousel13Binding2.carousel13Rv.getPaddingRight(), homeRevampV3.getTOP_BOTTOM_MARGIN_V3());
        }
    }

    private void activateVideoAt(int i10, CarouselVideoViewHolder carouselVideoViewHolder) {
        int currentVisibleVideoPosition = getCurrentVisibleVideoPosition();
        LogUtils.d(TAG_VIDEO, ">>> activateVideoAt: position=" + i10 + ", currentVisibleVideoPosition=" + currentVisibleVideoPosition);
        CarouselVideoViewHolder currentActiveVideoHolder = getCurrentActiveVideoHolder();
        if (currentActiveVideoHolder != null && currentVisibleVideoPosition != i10) {
            LogUtils.d(TAG_VIDEO, ">>> activateVideoAt: Deactivating video at old position " + currentVisibleVideoPosition);
            currentActiveVideoHolder.onBecameHidden();
        }
        setCurrentVisibleVideoPosition(i10);
        LogUtils.d(TAG_VIDEO, ">>> activateVideoAt: Calling onBecameVisible on video at position " + i10);
        carouselVideoViewHolder.onBecameVisible();
    }

    private void deactivateCurrentVideo() {
        CarouselVideoViewHolder currentActiveVideoHolder = getCurrentActiveVideoHolder();
        int currentVisibleVideoPosition = getCurrentVisibleVideoPosition();
        if (currentActiveVideoHolder == null) {
            LogUtils.d(TAG_VIDEO, ">>> deactivateCurrentVideo: No active video to deactivate");
            return;
        }
        LogUtils.d(TAG_VIDEO, ">>> deactivateCurrentVideo: position=" + currentVisibleVideoPosition);
        currentActiveVideoHolder.onBecameHidden();
        setCurrentVisibleVideoPosition(-1);
    }

    private boolean getCarouselActiveState() {
        View view = this.view;
        if (view == null) {
            return false;
        }
        Boolean bool = (Boolean) view.getStateMap().get(STATE_KEY_CAROUSEL_ACTIVE);
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCenter() {
        if (this.layoutManager == null || this.recyclerView == null) {
            return 0;
        }
        View view = this.view;
        if (view == null || view.getmMetaLayout() == null || !this.view.getmMetaLayout().isPeakin()) {
            return this.layoutManager.findFirstVisibleItemPosition();
        }
        return this.recyclerView.getChildAdapterPosition(this.helper.findSnapView(this.layoutManager));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CarouselVideoViewHolder getCurrentActiveVideoHolder() {
        HomeCarousel13Adapter homeCarousel13Adapter;
        int currentVisibleVideoPosition = getCurrentVisibleVideoPosition();
        if (currentVisibleVideoPosition < 0 || (homeCarousel13Adapter = this.carousel13Adapter) == null) {
            return null;
        }
        CarouselVideoViewHolder videoHolderAt = homeCarousel13Adapter.getVideoHolderAt(currentVisibleVideoPosition);
        if (videoHolderAt == null || videoHolderAt.itemView.isAttachedToWindow()) {
            return videoHolderAt;
        }
        LogUtils.d(TAG_VIDEO, "getCurrentActiveVideoHolder: Holder found but view not attached, returning null");
        return null;
    }

    private int getCurrentVisibleVideoPosition() {
        Integer num;
        View view = this.view;
        if (view == null || (num = (Integer) view.getStateMap().get(STATE_KEY_CURRENT_VIDEO_POSITION)) == null) {
            return -1;
        }
        return num.intValue();
    }

    private Item getItemsForGa(View view, int i10) {
        List<Item> items = getItems(view);
        if (i10 == -1 || i10 >= items.size()) {
            return null;
        }
        return items.get(i10);
    }

    private int getScreenSize() {
        ViewGroup viewGroup = this.parent;
        if (viewGroup != null && viewGroup.getMeasuredWidth() != 0) {
            return this.parent.getMeasuredWidth();
        }
        ViewGroup viewGroup2 = this.parent;
        if (viewGroup2 != null && (viewGroup2.getParent() instanceof ViewGroup)) {
            return ((ViewGroup) this.parent.getParent()).getMeasuredWidth();
        }
        Display defaultDisplay = ((WindowManager) this.parent.getContext().getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        return point.x;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleVideoVisibilityOnScroll() {
        boolean zIsCarouselActive = isCarouselActive();
        LogUtils.d(TAG_VIDEO, ">>> handleVideoVisibilityOnScroll: START, isCarouselActive=" + zIsCarouselActive);
        if (!zIsCarouselActive || this.carousel13Adapter == null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(">>> handleVideoVisibilityOnScroll: SKIPPING - isCarouselActive=");
            sb2.append(zIsCarouselActive);
            sb2.append(", adapter=");
            sb2.append(this.carousel13Adapter != null ? "SET" : "NULL");
            LogUtils.d(TAG_VIDEO, sb2.toString());
            return;
        }
        int center = getCenter();
        int actualCount = this.carousel13Adapter.getActualCount();
        LogUtils.d(TAG_VIDEO, ">>> handleVideoVisibilityOnScroll: centeredPosition=" + center + ", actualCount=" + actualCount);
        if (actualCount <= 0) {
            LogUtils.d(TAG_VIDEO, ">>> handleVideoVisibilityOnScroll: SKIPPING - actualCount=" + actualCount);
            return;
        }
        int i10 = center % actualCount;
        LogUtils.d(TAG_VIDEO, ">>> handleVideoVisibilityOnScroll: actualPosition=" + i10);
        CarouselVideoViewHolder videoHolderAt = this.carousel13Adapter.getVideoHolderAt(i10);
        if (videoHolderAt != null) {
            LogUtils.d(TAG_VIDEO, ">>> handleVideoVisibilityOnScroll: Found video holder at position " + i10 + ", activating");
            activateVideoAt(i10, videoHolderAt);
            return;
        }
        LogUtils.d(TAG_VIDEO, ">>> handleVideoVisibilityOnScroll: No video holder at position " + i10 + ", deactivating current");
        deactivateCurrentVideo();
    }

    private boolean isAutoScrollPausedForVideo() {
        Boolean bool;
        View view = this.view;
        if (view == null || (bool = (Boolean) view.getStateMap().get(STATE_KEY_AUTO_SCROLL_PAUSED)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public static boolean isLastPosInRange(int i10, List<Item> list) {
        return (list == null || i10 == -1 || i10 >= list.size()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$doBinding$0(View view) {
        this.sfHandler = initAutoScrollNew(view, this.sfHandler, this, view.getDwellTime() > 0.0f ? (long) (view.getDwellTime() * 1000.0f) : 6000L, view.getAutoScroll());
        handleVideoVisibilityOnScroll();
    }

    private void pauseCurrentVideo() {
        CarouselVideoViewHolder currentActiveVideoHolder = getCurrentActiveVideoHolder();
        int currentVisibleVideoPosition = getCurrentVisibleVideoPosition();
        if (currentActiveVideoHolder == null) {
            LogUtils.d(TAG_VIDEO, ">>> pauseCurrentVideo: No active video to pause");
            return;
        }
        LogUtils.d(TAG_VIDEO, ">>> pauseCurrentVideo: position=" + currentVisibleVideoPosition);
        currentActiveVideoHolder.pauseVideoExternal();
    }

    private void removeParentScrollListener() {
        RecyclerView.AXWzg4r aXWzg4r;
        ViewGroup viewGroup = this.parent;
        if (!(viewGroup instanceof RecyclerView) || (aXWzg4r = this.parentScrollListener) == null) {
            return;
        }
        ((RecyclerView) viewGroup).removeOnScrollListener(aXWzg4r);
        this.parentScrollListener = null;
        LogUtils.d(TAG_VIDEO, "removeParentScrollListener: Removed scroll listener from parent RecyclerView");
    }

    private void setAutoScrollPausedForVideo(boolean z10) {
        View view = this.view;
        if (view != null) {
            view.getStateMap().put(STATE_KEY_AUTO_SCROLL_PAUSED, Boolean.valueOf(z10));
        }
    }

    private void setCarouselActive(boolean z10) {
        View view = this.view;
        if (view != null) {
            view.getStateMap().put(STATE_KEY_CAROUSEL_ACTIVE, Boolean.valueOf(z10));
        }
    }

    private void setCurrentVisibleVideoPosition(int i10) {
        View view = this.view;
        if (view != null) {
            view.getStateMap().put(STATE_KEY_CURRENT_VIDEO_POSITION, Integer.valueOf(i10));
        }
    }

    private void setScrollState() {
        if (isLastPosInRange(this.view.getLastItemPosition(), getItems(this.view))) {
            int lastItemPosition = this.view.getLastItemPosition();
            this.scrollCount = lastItemPosition;
            this.recyclerView.scrollToPosition(lastItemPosition);
            androidx.recyclerview.widget.U080F u080f = this.linearSmoothScroller;
            if (u080f != null) {
                u080f.setTargetPosition(this.scrollCount);
                this.layoutManager.startSmoothScroll(this.linearSmoothScroller);
            }
        }
    }

    private void setSnapHelperNew(final View view, RecyclerView recyclerView) {
        this.helper = new BannerLinearSnapHelper();
        recyclerView.setOnFlingListener(null);
        if (view == null || view.getItems() == null || view.getItems().isEmpty() || view.getItems().size() <= 1) {
            this.helper.attachToRecyclerView(recyclerView);
            return;
        }
        if (view.getmMetaLayout().isPeakin() && view.getOrientation() == SFUtils.BannerOrientation.HORIZONTAL) {
            this.helper.attachToRecyclerView(recyclerView);
            return;
        }
        this.helper.attachToRecyclerView(recyclerView);
        ISnapPositionChangeListener iSnapPositionChangeListener = new ISnapPositionChangeListener() { // from class: net.one97.storefront.view.viewholder.HUx1xD
            @Override // net.one97.storefront.listeners.ISnapPositionChangeListener
            public final void onSnapPositionChange(int i10) {
                this.eszJ2B0a.lambda$setSnapHelperNew$1(view, i10);
            }
        };
        this.snaplistener = iSnapPositionChangeListener;
        SnapOnScrollListener snapOnScrollListener = this.snapOnScrollListener;
        if (snapOnScrollListener != null) {
            snapOnScrollListener.setOnSnapPositionChangeListener(iSnapPositionChangeListener);
            return;
        }
        SnapOnScrollListener snapOnScrollListener2 = new SnapOnScrollListener(this.helper, SnapOnScrollListener.Behavior.NOTIFY_ON_SCROLL, this.snaplistener);
        this.snapOnScrollListener = snapOnScrollListener2;
        recyclerView.addOnScrollListener(snapOnScrollListener2);
    }

    private void setupParentScrollListener() {
        ViewGroup viewGroup = this.parent;
        if (!(viewGroup instanceof RecyclerView)) {
            LogUtils.d(TAG_VIDEO, "setupParentScrollListener: Parent is not a RecyclerView, skipping");
            return;
        }
        RecyclerView recyclerView = (RecyclerView) viewGroup;
        RecyclerView.AXWzg4r aXWzg4r = this.parentScrollListener;
        if (aXWzg4r != null) {
            recyclerView.removeOnScrollListener(aXWzg4r);
        }
        RecyclerView.AXWzg4r aXWzg4r2 = new RecyclerView.AXWzg4r() { // from class: net.one97.storefront.view.viewholder.SFCarousel13.4
            @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
            public void onScrolled(RecyclerView recyclerView2, int i10, int i11) {
                CarouselVideoViewHolder currentActiveVideoHolder;
                super.onScrolled(recyclerView2, i10, i11);
                if (i11 == 0 || (currentActiveVideoHolder = SFCarousel13.this.getCurrentActiveVideoHolder()) == null) {
                    return;
                }
                currentActiveVideoHolder.onScrollPositionChanged();
            }
        };
        this.parentScrollListener = aXWzg4r2;
        recyclerView.addOnScrollListener(aXWzg4r2);
        LogUtils.d(TAG_VIDEO, "setupParentScrollListener: Added scroll listener to parent RecyclerView");
    }

    private void updateAdsDynamicBannerWidgetV2(AdsCarousel13Binding adsCarousel13Binding) {
        RecyclerView recyclerView = adsCarousel13Binding.carousel13Rv;
        int paddingLeft = recyclerView.getPaddingLeft();
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        recyclerView.setPadding(paddingLeft, (int) widgetUtil.getWTopBottomItemSpacingV2(), adsCarousel13Binding.carousel13Rv.getPaddingRight(), (int) widgetUtil.getWTopBottomItemSpacingV2());
    }

    private void updateDynamicBannerWidgetV2(Carousel13Binding carousel13Binding) {
        int wTopBottomMarginV2 = "banner-curtain".equalsIgnoreCase(this.viewType) ? 0 : (int) WidgetUtil.INSTANCE.getWTopBottomMarginV2();
        RecyclerView recyclerView = carousel13Binding.carousel13Rv;
        recyclerView.setPadding(recyclerView.getPaddingLeft(), wTopBottomMarginV2, carousel13Binding.carousel13Rv.getPaddingRight(), wTopBottomMarginV2);
    }

    public void configRV(RecyclerView recyclerView, CustomAction customAction, IGAHandlerListener iGAHandlerListener) {
        HomeCarousel13Adapter homeCarousel13Adapter = new HomeCarousel13Adapter(null, null, this.listener, customAction, getScreenSize(), this.viewType);
        this.carousel13Adapter = homeCarousel13Adapter;
        homeCarousel13Adapter.setVideoController(this);
        LogUtils.d(TAG_VIDEO, "configRV: VideoController set on adapter");
        recyclerView.setAdapter(this.carousel13Adapter);
        recyclerView.setNestedScrollingEnabled(false);
        setSnapHelperNew(this.view, recyclerView);
        recyclerView.addOnScrollListener(new RecyclerView.AXWzg4r() { // from class: net.one97.storefront.view.viewholder.SFCarousel13.1
            private int lastCenteredPosition = -1;

            @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
            public void onScrolled(RecyclerView recyclerView2, int i10, int i11) {
                super.onScrolled(recyclerView2, i10, i11);
                CarouselVideoViewHolder currentActiveVideoHolder = SFCarousel13.this.getCurrentActiveVideoHolder();
                if (currentActiveVideoHolder != null) {
                    currentActiveVideoHolder.onScrollPositionChanged();
                }
                int center = SFCarousel13.this.getCenter();
                if (center == this.lastCenteredPosition || SFCarousel13.this.carousel13Adapter == null || SFCarousel13.this.carousel13Adapter.getActualCount() <= 0) {
                    return;
                }
                int i12 = this.lastCenteredPosition;
                if (i12 >= 0) {
                    int actualCount = i12 % SFCarousel13.this.carousel13Adapter.getActualCount();
                }
                int actualCount2 = center % SFCarousel13.this.carousel13Adapter.getActualCount();
                this.lastCenteredPosition = center;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
            public void onScrollStateChanged(RecyclerView recyclerView2, int i10) {
                super.onScrollStateChanged(recyclerView2, i10);
                LogUtils.d(SFCarousel13.TAG_VIDEO, "onScrollStateChanged: newState=" + i10 + " (IDLE=0, DRAGGING=1, SETTLING=2)");
                if (i10 == 1) {
                    LogUtils.d(SFCarousel13.TAG_VIDEO, "onScrollStateChanged: User started dragging, visibility will be checked in onScrolled");
                } else if (i10 == 0) {
                    LogUtils.d(SFCarousel13.TAG_VIDEO, YiyAhAFssd.QWiAPzcE);
                    SFCarousel13.this.handleVideoVisibilityOnScroll();
                }
            }
        });
        SFUtils.INSTANCE.setScrollObserverForImpression(customAction, recyclerView, null, new Function2<RecyclerView, Integer, Unit>() { // from class: net.one97.storefront.view.viewholder.SFCarousel13.2
            @Override // kotlin.jvm.functions.Function2
            public Unit invoke(RecyclerView recyclerView2, Integer num) {
                if (num.intValue() == 1) {
                    LogUtils.d("DynamicBannerWidget", "Disabling timer as user interacted manually.");
                    SFCarousel13.this.stopScrolling();
                    SFCarousel13.this.userDrag = true;
                    return null;
                }
                if (num.intValue() != 0 || !SFCarousel13.this.userDrag) {
                    return null;
                }
                SFCarousel13 sFCarousel13 = SFCarousel13.this;
                sFCarousel13.scrollCount = sFCarousel13.getCenter();
                SFCarousel13.this.userDrag = false;
                return null;
            }
        });
        this.linearSmoothScroller = new androidx.recyclerview.widget.U080F(getContext()) { // from class: net.one97.storefront.view.viewholder.SFCarousel13.3
            @Override // androidx.recyclerview.widget.U080F
            public int calculateDtToFit(int i10, int i11, int i12, int i13, int i14) {
                return ((i12 + i13) / 2) - ((i10 + i11) / 2);
            }

            @Override // androidx.recyclerview.widget.U080F
            public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                return 75.0f / displayMetrics.densityDpi;
            }

            @Override // androidx.recyclerview.widget.U080F
            public int getHorizontalSnapPreference() {
                return -1;
            }

            @Override // androidx.recyclerview.widget.U080F
            public int getVerticalSnapPreference() {
                return -1;
            }
        };
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(final View view) {
        setGAData(view.getGaData());
        this.binding.setVariable(BR.view, view);
        this.binding.setVariable(BR.handler, this);
        this.binding.setVariable(BR.position, Integer.valueOf(getAdapterPosition()));
        this.view = view;
        this.scrollCount = -1;
        setBackground(view);
        setLayoutManager(this.recyclerView);
        setDots(view, this.recyclerView);
        updateItemList();
        this.binding.executePendingBindings();
        boolean z10 = false;
        if (this.binding.getRoot() != null && (("banner-curtain".equalsIgnoreCase(this.viewType) || ViewHolderFactory.TYPE_BANNER_CURTAIN_HOME_CLASS.equalsIgnoreCase(this.viewType)) && ("v2".equalsIgnoreCase(getStorefrontUIType()) || SFConstants.UI_TYPE_DARK.equalsIgnoreCase(getStorefrontUIType())))) {
            if (ViewHolderFactory.TYPE_BANNER_CURTAIN_HOME_CLASS.equalsIgnoreCase(this.viewType)) {
                int wTopBottomMarginV2 = (int) WidgetUtil.INSTANCE.getWTopBottomMarginV2();
                this.binding.getRoot().setPadding(0, wTopBottomMarginV2, 0, wTopBottomMarginV2);
            } else {
                this.binding.getRoot().setPadding(0, 0, 0, 0);
            }
        }
        if (this.recyclerView != null) {
            boolean z11 = view.getStateMap().get(IS_VIEW_DETACHED) != null && ((Boolean) view.getStateMap().getOrDefault(IS_VIEW_DETACHED, Boolean.FALSE)).booleanValue();
            if (this.recyclerView.getParent() != null && this.recyclerView.getWindowToken() != null) {
                z10 = true;
            }
            if (z11 || !z10) {
                return;
            }
            this.recyclerView.post(new Runnable() { // from class: net.one97.storefront.view.viewholder.GJpNs6
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.lambda$doBinding$0(view);
                }
            });
        }
    }

    public DotsIndicatorDecoration getDotIndicator() {
        return new DotsIndicatorDecoration(this.binding.getRoot().getContext().getResources().getDimensionPixelSize(R.dimen.radius_banner), this.binding.getRoot().getContext().getResources().getDimensionPixelSize(R.dimen.dimen_4dp), 0, SFSColorUtils.getParsedColor("", getContext(), R.color.color_66E5E5E5), resolveColorInVH(SFPalette.BG.BANNER_INDICATOR_ACTIVE, (String) null, R.color.blue), ViewUtils.convertDpToPixel(24.0f, this.binding.getRoot().getContext()));
    }

    public List<Item> getItems(View view) {
        return view.getItems();
    }

    @Override // net.one97.storefront.listeners.ITimerListener
    public Activity getView() {
        return CustomActionHelper.INSTANCE.getHostActivity(this.binding.getRoot().getContext(), this.customAction);
    }

    /* JADX INFO: renamed from: handleSnapForPosition, reason: merged with bridge method [inline-methods] */
    public void lambda$setSnapHelperNew$1(View view, int i10) {
        if (i10 < 0 || view.mItems.size() <= i10) {
            return;
        }
        handleGAImpression(getItemsForGa(view, i10), i10);
        handleVideoVisibilityOnScroll();
    }

    public void initAutoScroll() {
        restartScrolling();
    }

    @Override // net.one97.storefront.view.viewholder.carousel.CarouselVideoController
    public boolean isCarouselActive() {
        boolean carouselActiveState = getCarouselActiveState();
        LogUtils.d(TAG_VIDEO, ">>> CONTROLLER.isCarouselActive: " + carouselActiveState);
        return carouselActiveState;
    }

    @Override // net.one97.storefront.view.viewholder.carousel.CarouselVideoController
    public void onCarouselScrolled() {
        LogUtils.d(TAG_VIDEO, ">>> CONTROLLER.onCarouselScrolled: called");
        CarouselVideoViewHolder currentActiveVideoHolder = getCurrentActiveVideoHolder();
        if (currentActiveVideoHolder != null) {
            currentActiveVideoHolder.onScrollPositionChanged();
        }
    }

    @Override // androidx.lifecycle.XR9Xco
    public void onStateChanged(androidx.lifecycle.RkdvoZ rkdvoZ, androidx.lifecycle.VI3TfJlk.MY3jR mY3jR) {
        if (mY3jR == androidx.lifecycle.VI3TfJlk.MY3jR.ON_DESTROY || mY3jR == androidx.lifecycle.VI3TfJlk.MY3jR.ON_PAUSE || mY3jR == androidx.lifecycle.VI3TfJlk.MY3jR.ON_STOP) {
            LogUtils.d("DynamicBannerWidget", "Destroy or pause or stop");
            setCarouselActive(false);
            stopScrolling();
            pauseCurrentVideo();
            return;
        }
        if (mY3jR == androidx.lifecycle.VI3TfJlk.MY3jR.ON_RESUME) {
            LogUtils.d("DynamicBannerWidget", "RESUME");
            setCarouselActive(true);
            restartScrolling();
            handleVideoVisibilityOnScroll();
        }
    }

    @Override // net.one97.storefront.listeners.ITimerListener
    public void onTick() {
        HomeCarousel13Adapter homeCarousel13Adapter;
        int itemCount;
        int iFindFirstVisibleItemPosition;
        LogUtils.d("DynamicBannerWidget", "onTick called");
        if (this.recyclerView == null || this.layoutManager == null || (homeCarousel13Adapter = this.carousel13Adapter) == null || (itemCount = homeCarousel13Adapter.getItemCount()) <= 1 || (iFindFirstVisibleItemPosition = this.layoutManager.findFirstVisibleItemPosition()) == -1) {
            return;
        }
        int i10 = (iFindFirstVisibleItemPosition + 1) % itemCount;
        LogUtils.d("DynamicBannerWidget", "onTick scrolling from " + iFindFirstVisibleItemPosition + " to " + i10);
        this.recyclerView.smoothScrollToPosition(i10);
    }

    @Override // net.one97.storefront.view.viewholder.carousel.CarouselVideoController
    public void onVideoCompleted(int i10) {
        LogUtils.d(TAG_VIDEO, ">>> CONTROLLER.onVideoCompleted: position=" + i10 + " (auto-scroll already running - no action needed)");
    }

    @Override // net.one97.storefront.view.viewholder.carousel.CarouselVideoController
    public void onVideoItemBecameHidden(int i10, CarouselVideoViewHolder carouselVideoViewHolder) {
        int currentVisibleVideoPosition = getCurrentVisibleVideoPosition();
        LogUtils.d(TAG_VIDEO, ">>> CONTROLLER.onVideoItemBecameHidden: position=" + i10 + ", currentVisibleVideoPosition=" + currentVisibleVideoPosition);
        if (currentVisibleVideoPosition == i10) {
            LogUtils.d(TAG_VIDEO, ">>> CONTROLLER.onVideoItemBecameHidden: Deactivating current video");
            deactivateCurrentVideo();
        }
        HomeCarousel13Adapter homeCarousel13Adapter = this.carousel13Adapter;
        if (homeCarousel13Adapter != null) {
            homeCarousel13Adapter.unregisterVideoHolder(i10);
        }
    }

    @Override // net.one97.storefront.view.viewholder.carousel.CarouselVideoController
    public void onVideoItemBecameVisible(int i10, CarouselVideoViewHolder carouselVideoViewHolder) {
        LogUtils.d(TAG_VIDEO, ">>> CONTROLLER.onVideoItemBecameVisible: position=" + i10);
        HomeCarousel13Adapter homeCarousel13Adapter = this.carousel13Adapter;
        if (homeCarousel13Adapter != null) {
            homeCarousel13Adapter.registerVideoHolder(i10, carouselVideoViewHolder);
        }
        int center = getCenter();
        LogUtils.d(TAG_VIDEO, ">>> CONTROLLER.onVideoItemBecameVisible: centeredPosition=" + center);
        HomeCarousel13Adapter homeCarousel13Adapter2 = this.carousel13Adapter;
        if (homeCarousel13Adapter2 == null || homeCarousel13Adapter2.getActualCount() <= 0) {
            LogUtils.d(TAG_VIDEO, ">>> CONTROLLER.onVideoItemBecameVisible: Adapter null or empty, skipping activation check");
            return;
        }
        int actualCount = center % this.carousel13Adapter.getActualCount();
        boolean zIsCarouselActive = isCarouselActive();
        LogUtils.d(TAG_VIDEO, ">>> CONTROLLER.onVideoItemBecameVisible: actualCenteredPosition=" + actualCount + ", isCarouselActive=" + zIsCarouselActive);
        if (actualCount == i10 && zIsCarouselActive) {
            LogUtils.d(TAG_VIDEO, ">>> CONTROLLER.onVideoItemBecameVisible: Position matches centered, activating video");
            activateVideoAt(i10, carouselVideoViewHolder);
            return;
        }
        LogUtils.d(TAG_VIDEO, ">>> CONTROLLER.onVideoItemBecameVisible: Position " + i10 + " does NOT match centered " + actualCount + ", not activating");
    }

    @Override // net.one97.storefront.view.viewholder.carousel.CarouselVideoController
    public void onVideoStartedPlaying(int i10) {
        LogUtils.d(TAG_VIDEO, ">>> CONTROLLER.onVideoStartedPlaying: position=" + i10 + " (auto-scroll continues - both video and scroll work together)");
    }

    @Override // net.one97.storefront.view.viewholder.carousel.CarouselVideoController
    public void onVideoStoppedPlaying(int i10) {
        LogUtils.d(TAG_VIDEO, ">>> CONTROLLER.onVideoStoppedPlaying: position=" + i10);
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void onViewAttachedToWindow(SFBaseViewHolder sFBaseViewHolder, View view) {
        super.onViewAttachedToWindow(sFBaseViewHolder, view);
        LogUtils.d("DynamicBannerWidget", "onViewAttachedToWindow");
        if (view == null) {
            return;
        }
        view.getStateMap().put(IS_VIEW_DETACHED, Boolean.FALSE);
        setCarouselActive(true);
        this.sfHandler = initAutoScrollNew(view, this.sfHandler, this, view.getDwellTime() > 0.0f ? (long) (view.getDwellTime() * 1000.0f) : 6000L, view.getAutoScroll());
        setupParentScrollListener();
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.post(new Runnable() { // from class: net.one97.storefront.view.viewholder.HTDmd
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.handleVideoVisibilityOnScroll();
                }
            });
        }
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void onViewDetachedFromWindow(SFBaseViewHolder sFBaseViewHolder, View view) {
        super.onViewDetachedFromWindow(sFBaseViewHolder, view);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("onViewDetachedFromWindow ");
        sb2.append(view != null ? view.getType() : p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL);
        LogUtils.d("DynamicBannerWidget", sb2.toString());
        if (view != null) {
            view.getStateMap().put(IS_VIEW_DETACHED, Boolean.TRUE);
        }
        setCarouselActive(false);
        removeParentScrollListener();
        deactivateCurrentVideo();
        resetScroll();
    }

    @Override // net.one97.storefront.view.viewholder.carousel.CarouselVideoController
    public void pauseAutoScroll() {
        LogUtils.d(TAG_VIDEO, ">>> CONTROLLER.pauseAutoScroll: no-op (video and auto-scroll work together)");
    }

    public void resetScroll() {
        HomeCarousel13Adapter homeCarousel13Adapter;
        int actualCount;
        stopScrolling();
        View view = this.view;
        if (view == null || getItems(view) == null || getItems(this.view).size() <= 0 || (homeCarousel13Adapter = this.carousel13Adapter) == null || (actualCount = homeCarousel13Adapter.getActualCount()) <= 0) {
            return;
        }
        this.view.setLastItemPosition(getCenter() % actualCount);
        setScrollState();
    }

    public void restartScrolling() {
        View view = this.view;
        if ((view == null || view.getStateMap().get(IS_VIEW_DETACHED) == null || !((Boolean) this.view.getStateMap().getOrDefault(IS_VIEW_DETACHED, Boolean.FALSE)).booleanValue()) && this.sfHandler != null) {
            LogUtils.d("DynamicBannerWidget", "restartScrolling called");
            this.sfHandler.restartHandler();
        }
    }

    @Override // net.one97.storefront.view.viewholder.carousel.CarouselVideoController
    public void resumeAutoScroll() {
        LogUtils.d(TAG_VIDEO, ">>> CONTROLLER.resumeAutoScroll: no-op (video and auto-scroll work together)");
    }

    public void setBackground(View view) {
        if (this.recyclerView != null) {
            if (view == null || view.getmMetaLayout() == null) {
                this.recyclerView.setBackground(null);
            } else {
                this.recyclerView.setBackgroundColor(SFSColorUtils.getParsedColor(!TextUtils.isEmpty(view.getmMetaLayout().getBgColor()) ? view.getmMetaLayout().getBgColor() : SFConstants.SF_TRANSPARENT_COLOR_CONSTANT, this.binding.getRoot().getContext(), WidgetUtil.INSTANCE.getDefaultBorderColor()));
            }
        }
    }

    public void setDots(View view, RecyclerView recyclerView) {
        DotsIndicatorDecoration dotsIndicatorDecoration;
        if (view == null || view.getItems() == null || view.getItems().isEmpty() || view.getItems().size() <= 1) {
            if (recyclerView == null || recyclerView.getItemDecorationCount() <= 0 || !(recyclerView.getItemDecorationAt(0) instanceof DotsIndicatorDecoration)) {
                return;
            }
            recyclerView.removeItemDecorationAt(0);
            return;
        }
        if (!view.getmMetaLayout().isPeakin() || view.getOrientation() != SFUtils.BannerOrientation.HORIZONTAL) {
            if (recyclerView.getItemDecorationCount() != 0 || (dotsIndicatorDecoration = this.dotsIndicator) == null) {
                return;
            }
            recyclerView.addItemDecoration(dotsIndicatorDecoration);
            return;
        }
        if (recyclerView == null || recyclerView.getItemDecorationCount() <= 0 || !(recyclerView.getItemDecorationAt(0) instanceof DotsIndicatorDecoration)) {
            return;
        }
        recyclerView.removeItemDecorationAt(0);
    }

    public void setLayoutManager(RecyclerView recyclerView) {
        if (this.view.getOrientation() == SFUtils.BannerOrientation.VERTICAL) {
            this.layoutManager = new LinearLayoutManager(this.binding.getRoot().getContext(), 1, false);
        } else {
            this.layoutManager = new LinearLayoutManager(this.binding.getRoot().getContext(), 0, false);
        }
        recyclerView.setLayoutManager(this.layoutManager);
        setScrollState();
    }

    @Override // net.one97.storefront.view.viewholder.carousel.CarouselVideoController
    public boolean shouldVideoAutoPlay() {
        View view = this.view;
        boolean z10 = false;
        boolean z11 = (view == null || view.getStateMap().get(IS_VIEW_DETACHED) == null || !((Boolean) this.view.getStateMap().getOrDefault(IS_VIEW_DETACHED, Boolean.FALSE)).booleanValue()) ? false : true;
        View view2 = this.view;
        boolean z12 = (view2 == null || view2.getPropertiesMap() == null || !this.view.getPropertiesMap().getBoolean(SFConstants.AUTO_PLAY)) ? false : true;
        boolean zIsCarouselActive = isCarouselActive();
        View view3 = this.view;
        boolean z13 = view3 != null && view3.isCacheResponse();
        if (zIsCarouselActive && !z11 && z12 && !z13) {
            z10 = true;
        }
        LogUtils.d(TAG_VIDEO, ">>> CONTROLLER.shouldVideoAutoPlay: isCarouselActive=" + zIsCarouselActive + ", isViewDetached=" + z11 + ", autoPlayEnabled=" + z12 + ", isCacheResponse=" + z13 + ", RESULT=" + z10);
        return z10;
    }

    public void stopScrolling() {
        SFHandler sFHandler = this.sfHandler;
        if (sFHandler != null) {
            sFHandler.stopHandler();
        }
    }

    public void updateItemList() {
        HomeCarousel13Adapter homeCarousel13Adapter = this.carousel13Adapter;
        if (homeCarousel13Adapter != null) {
            View view = this.view;
            homeCarousel13Adapter.setItem(view.mItems, view);
        }
    }
}
