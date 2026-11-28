package net.one97.storefront.widgets.component.tooltip;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.Stack;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import net.one97.storefront.R;
import net.one97.storefront.client.SFRVHybridAdapter;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.ExcludeFromJacocoGeneratedReport;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.view.viewholder.IHorizontalVH;
import net.one97.storefront.widgets.blueprints.IWidgetProvider;
import net.one97.storefront.widgets.callback.ActivityListener;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.ISFContainerDataProvider;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import net.one97.storefront.widgets.component.model.TooltipViewAddressModel;
import net.one97.storefront.widgets.providers.BaseWidgetProvider;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001:\u0001OB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0014\u0010\bJ\u000f\u0010\u0017\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0016\u0010\bJ\u000f\u0010\u0019\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0018\u0010\bJ\u000f\u0010\u001b\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u001a\u0010\bJ\u000f\u0010\u001d\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u001c\u0010\bJ\u000f\u0010\u001f\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u001e\u0010\bJ\u000f\u0010!\u001a\u00020\u0006H\u0001¢\u0006\u0004\b \u0010\bJ\u000f\u0010#\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\"\u0010\bJ\u000f\u0010%\u001a\u00020\u0006H\u0000¢\u0006\u0004\b$\u0010\bJ\u000f\u0010'\u001a\u00020\u0006H\u0000¢\u0006\u0004\b&\u0010\bJ\u000f\u0010)\u001a\u00020\u0006H\u0001¢\u0006\u0004\b(\u0010\bJ\u001f\u0010/\u001a\u00020\u00062\u000e\u0010,\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010*H\u0000¢\u0006\u0004\b-\u0010.J\u001d\u00102\u001a\u00020\u00062\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+00H\u0000¢\u0006\u0004\b1\u0010.J\u000f\u00104\u001a\u00020\u0006H\u0000¢\u0006\u0004\b3\u0010\bJ\u0017\u00108\u001a\u00020\u00062\u0006\u00105\u001a\u00020\fH\u0000¢\u0006\u0004\b6\u00107J\u0019\u0010=\u001a\u00020\f2\b\u0010:\u001a\u0004\u0018\u000109H\u0000¢\u0006\u0004\b;\u0010<J\u0017\u0010@\u001a\u00020\u00062\u0006\u0010>\u001a\u00020\fH\u0000¢\u0006\u0004\b?\u00107R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010AR\u001b\u0010G\u001a\u00020B8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR$\u0010I\u001a\u0004\u0018\u00010H8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010N¨\u0006P"}, d2 = {"Lnet/one97/storefront/widgets/component/tooltip/TooltipWalkthroughController;", "", "Lnet/one97/storefront/widgets/component/tooltip/SfTooltipManager;", "manager", "<init>", "(Lnet/one97/storefront/widgets/component/tooltip/SfTooltipManager;)V", "", "checkScrollAndShowTooltip$storefront_release", "()V", "checkScrollAndShowTooltip", "", "position", "", "isNextWidgetLarge$storefront_release", "(I)Z", "isNextWidgetLarge", "widgetType", "checkAndShowTooltipOnCustomWidget$storefront_release", "(I)V", "checkAndShowTooltipOnCustomWidget", "checkScrollAndShowTooltipAtItem$storefront_release", "checkScrollAndShowTooltipAtItem", "onNextClicked$storefront_release", "onNextClicked", "nextButtonClickAction$storefront_release", "nextButtonClickAction", "skipButtonClickAction$storefront_release", "skipButtonClickAction", "onSkipClicked$storefront_release", "onSkipClicked", "resetRecyclerViewToTop$storefront_release", "resetRecyclerViewToTop", "disableOutsideTouch$storefront_release", "disableOutsideTouch", "setPreviousTooltip$storefront_release", "setPreviousTooltip", "checkAndAbortWalkthrough$storefront_release", "checkAndAbortWalkthrough", "abortWalkthroughAfterDelay$storefront_release", "abortWalkthroughAfterDelay", "enableOutsideTouch$storefront_release", "enableOutsideTouch", "", "Lnet/one97/storefront/widgets/component/model/TooltipViewAddressModel;", "walkthroughIndexList", "updateWalkthroughQueue$storefront_release", "(Ljava/util/List;)V", "updateWalkthroughQueue", "", "updateFinalWalkthroughList$storefront_release", "updateFinalWalkthroughList", "initializeWalkthrough$storefront_release", "initializeWalkthrough", p497q7.SFMiYa.WEEX_VIEW_VISIBLE_KEY, "updateObstructionViewVisibility$storefront_release", "(Z)V", "updateObstructionViewVisibility", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "isRecyclerViewAtTop$storefront_release", "(Landroidx/recyclerview/widget/RecyclerView;)Z", "isRecyclerViewAtTop", "value", "setWalkthroughValueForAdapter$storefront_release", "setWalkthroughValueForAdapter", "Lnet/one97/storefront/widgets/component/tooltip/SfTooltipManager;", "Lnet/one97/storefront/widgets/component/tooltip/TooltipWalkthroughController$SmartLinearSmoothScroller;", "smoothScroller$delegate", "Lkotlin/Lazy;", "getSmoothScroller$storefront_release", "()Lnet/one97/storefront/widgets/component/tooltip/TooltipWalkthroughController$SmartLinearSmoothScroller;", "smoothScroller", "Landroidx/recyclerview/widget/RecyclerView$AXWzg4r;", "localRecyclerViewScrollListener", "Landroidx/recyclerview/widget/RecyclerView$AXWzg4r;", "getLocalRecyclerViewScrollListener$storefront_release", "()Landroidx/recyclerview/widget/RecyclerView$AXWzg4r;", "setLocalRecyclerViewScrollListener$storefront_release", "(Landroidx/recyclerview/widget/RecyclerView$AXWzg4r;)V", "SmartLinearSmoothScroller", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TooltipWalkthroughController {
    public static final int $stable = 8;
    private RecyclerView.AXWzg4r localRecyclerViewScrollListener;
    private final SfTooltipManager manager;

    /* JADX INFO: renamed from: smoothScroller$delegate, reason: from kotlin metadata */
    private final Lazy smoothScroller;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rR\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lnet/one97/storefront/widgets/component/tooltip/TooltipWalkthroughController$SmartLinearSmoothScroller;", "Landroidx/recyclerview/widget/U080F;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/DisplayMetrics;", "displayMetrics", "", "calculateSpeedPerPixel", "(Landroid/util/DisplayMetrics;)F", "", "getVerticalSnapPreference", "()I", "", "accurateMode", "Z", "getAccurateMode", "()Z", "setAccurateMode", "(Z)V", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class SmartLinearSmoothScroller extends androidx.recyclerview.widget.U080F {
        public static final int $stable = 8;
        private boolean accurateMode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SmartLinearSmoothScroller(Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
        }

        @Override // androidx.recyclerview.widget.U080F
        public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
            Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
            return 120.0f / displayMetrics.densityDpi;
        }

        public final boolean getAccurateMode() {
            return this.accurateMode;
        }

        @Override // androidx.recyclerview.widget.U080F
        public int getVerticalSnapPreference() {
            if (this.accurateMode) {
                return -1;
            }
            return super.getVerticalSnapPreference();
        }

        public final void setAccurateMode(boolean z10) {
            this.accurateMode = z10;
        }
    }

    public TooltipWalkthroughController(SfTooltipManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.manager = manager;
        this.smoothScroller = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.widgets.component.tooltip.H8UuVVi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TooltipWalkthroughController.smoothScroller_delegate$lambda$15(this.njNibPNp);
            }
        });
        this.localRecyclerViewScrollListener = new RecyclerView.AXWzg4r() { // from class: net.one97.storefront.widgets.component.tooltip.TooltipWalkthroughController$localRecyclerViewScrollListener$1
            @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
            public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrollStateChanged(recyclerView, newState);
                if (newState == 0) {
                    this.this$0.manager.logD$storefront_release(this.this$0.manager.getTAG(), "LocalListener onScrollStateChanged() called with SCROLL_STATE_IDLE");
                    if (this.this$0.manager.getIsCallbackRequiredForAnimationFinish()) {
                        this.this$0.manager.logD$storefront_release(this.this$0.manager.getTAG(), "LocalListener rV is idle , giving manager.callback to adapter to perform actions");
                        Function0<Unit> callback$storefront_release = this.this$0.manager.getCallback$storefront_release();
                        if (callback$storefront_release != null) {
                            callback$storefront_release.invoke();
                        }
                        this.this$0.manager.setCallbackRequiredForAnimationFinish$storefront_release(false);
                        RecyclerView recyclerView2 = this.this$0.manager.getRecyclerView();
                        if (recyclerView2 != null) {
                            recyclerView2.removeOnScrollListener(this);
                        }
                    }
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void abortWalkthroughAfterDelay$lambda$8(TooltipWalkthroughController tooltipWalkthroughController) {
        if (tooltipWalkthroughController.manager.getCurrentPopupWindow() != null) {
            SfTooltipManager sfTooltipManager = tooltipWalkthroughController.manager;
            sfTooltipManager.logD$storefront_release(sfTooltipManager.getTAG(), "abortWalkthroughAfterDelay not aborting as manager.currentPopupWindow is not null");
            return;
        }
        SfTooltipManager sfTooltipManager2 = tooltipWalkthroughController.manager;
        sfTooltipManager2.logD$storefront_release(sfTooltipManager2.getTAG(), "abortWalkthroughAfterDelay aborting as current popupWindow is null ");
        tooltipWalkthroughController.enableOutsideTouch$storefront_release();
        ArrayDeque<TooltipViewAddressModel> walkthroughIndexQueue$storefront_release = tooltipWalkthroughController.manager.getWalkthroughIndexQueue$storefront_release();
        if (walkthroughIndexQueue$storefront_release != null) {
            walkthroughIndexQueue$storefront_release.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkAndAbortWalkthrough$lambda$7(TooltipWalkthroughController tooltipWalkthroughController, SFPopupWindow sFPopupWindow) {
        Stack<Integer> tooltipStack$storefront_release = tooltipWalkthroughController.manager.getTooltipStack$storefront_release();
        SfTooltipManager sfTooltipManager = tooltipWalkthroughController.manager;
        sfTooltipManager.logD$storefront_release(sfTooltipManager.getTAG(), "check for aborting walkthrough " + tooltipStack$storefront_release.peek().hashCode() + " " + sFPopupWindow.hashCode());
        Integer numPeek = tooltipStack$storefront_release.peek();
        int iHashCode = sFPopupWindow.hashCode();
        if (numPeek != null && numPeek.intValue() == iHashCode) {
            tooltipWalkthroughController.onSkipClicked$storefront_release();
            SfTooltipManager sfTooltipManager2 = tooltipWalkthroughController.manager;
            sfTooltipManager2.logD$storefront_release(sfTooltipManager2.getTAG(), "aborting walkthrough " + tooltipStack$storefront_release.peek().hashCode() + " " + sFPopupWindow.hashCode());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean disableOutsideTouch$lambda$6(View view, MotionEvent motionEvent) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SmartLinearSmoothScroller smoothScroller_delegate$lambda$15(TooltipWalkthroughController tooltipWalkthroughController) {
        RecyclerView recyclerView = tooltipWalkthroughController.manager.getRecyclerView();
        Context context = recyclerView != null ? recyclerView.getContext() : null;
        Intrinsics.checkNotNull(context);
        return new SmartLinearSmoothScroller(context);
    }

    public final void abortWalkthroughAfterDelay$storefront_release() {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: net.one97.storefront.widgets.component.tooltip.LksRT6
            @Override // java.lang.Runnable
            public final void run() {
                TooltipWalkthroughController.abortWalkthroughAfterDelay$lambda$8(this.njNibPNp);
            }
        }, 4000L);
    }

    public final void checkAndAbortWalkthrough$storefront_release() {
        final SFPopupWindow previousPopupWindow = this.manager.getPreviousPopupWindow();
        if (previousPopupWindow == null || previousPopupWindow.isShowing()) {
            return;
        }
        new Handler(Looper.getMainLooper()).removeCallbacksAndMessages(null);
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: net.one97.storefront.widgets.component.tooltip.RkdvoZ
            @Override // java.lang.Runnable
            public final void run() {
                TooltipWalkthroughController.checkAndAbortWalkthrough$lambda$7(this.njNibPNp, previousPopupWindow);
            }
        }, 4000L);
    }

    public final void checkAndShowTooltipOnCustomWidget$storefront_release(int widgetType) {
        net.one97.storefront.modal.sfcommon.View view;
        LinkedHashMap<Integer, IWidgetProvider> sfWidgets;
        ITooltipDataProvider tooltipDataProvider = this.manager.getTooltipDataProvider();
        IWidgetProvider iWidgetProvider = (tooltipDataProvider == null || (sfWidgets = tooltipDataProvider.getSfWidgets()) == null) ? null : sfWidgets.get(Integer.valueOf(widgetType));
        BaseWidgetProvider baseWidgetProvider = iWidgetProvider instanceof BaseWidgetProvider ? (BaseWidgetProvider) iWidgetProvider : null;
        List<Item> items = (baseWidgetProvider == null || (view = baseWidgetProvider.getView()) == null) ? null : view.getItems();
        TooltipViewAddressModel activeWalkthroughAddress = this.manager.getActiveWalkthroughAddress();
        if (activeWalkthroughAddress != null) {
            TooltipItemAddressModel tooltipItemAddressModel = activeWalkthroughAddress.getTooltipItemAddressModel();
            if ((tooltipItemAddressModel != null ? Integer.valueOf(tooltipItemAddressModel.getIndex()) : null) != null) {
                if ((items != null ? items.get(activeWalkthroughAddress.getTooltipItemAddressModel().getIndex()) : null) != null) {
                    TooltipViewProvider tooltipViewProvider = this.manager.getTooltipViewProvider();
                    if ((tooltipViewProvider != null ? tooltipViewProvider.getTooltipView(widgetType, activeWalkthroughAddress.getTooltipItemAddressModel().getIndex()) : null) != null) {
                        SfTooltipManager sfTooltipManager = this.manager;
                        TooltipViewProvider tooltipViewProvider2 = sfTooltipManager.getTooltipViewProvider();
                        View tooltipView = tooltipViewProvider2 != null ? tooltipViewProvider2.getTooltipView(widgetType, activeWalkthroughAddress.getTooltipItemAddressModel().getIndex()) : null;
                        Intrinsics.checkNotNull(tooltipView);
                        Item item = items.get(activeWalkthroughAddress.getTooltipItemAddressModel().getIndex());
                        Intrinsics.checkNotNullExpressionValue(item, "get(...)");
                        sfTooltipManager.showCustomTooltipForView(tooltipView, item);
                        return;
                    }
                }
            }
            this.manager.logD$storefront_release("SfTooltipManager", "manager.tooltipViewProvider view null case");
            ArrayDeque<TooltipViewAddressModel> walkthroughIndexQueue$storefront_release = this.manager.getWalkthroughIndexQueue$storefront_release();
            if (walkthroughIndexQueue$storefront_release != null) {
                walkthroughIndexQueue$storefront_release.removeFirst();
            }
            checkAndAbortWalkthrough$storefront_release();
            checkScrollAndShowTooltip$storefront_release();
        }
    }

    @ExcludeFromJacocoGeneratedReport
    public final void checkScrollAndShowTooltip$storefront_release() {
        TooltipItemAddressModel tooltipItemAddressModel;
        ArrayDeque<TooltipViewAddressModel> walkthroughIndexQueue$storefront_release = this.manager.getWalkthroughIndexQueue$storefront_release();
        if (walkthroughIndexQueue$storefront_release == null || walkthroughIndexQueue$storefront_release.isEmpty()) {
            SfTooltipManager sfTooltipManager = this.manager;
            sfTooltipManager.logD$storefront_release(sfTooltipManager.getTAG(), "checkScrollAndShowTooltip manager.walkthroughIndexQueue is empty");
            checkAndAbortWalkthrough$storefront_release();
            enableOutsideTouch$storefront_release();
            return;
        }
        SfTooltipManager sfTooltipManager2 = this.manager;
        sfTooltipManager2.logD$storefront_release(sfTooltipManager2.getTAG(), "manager.walkthroughIndexQueue checkScrollAndShowTooltip " + walkthroughIndexQueue$storefront_release);
        this.manager.setActiveWalkthroughAddress$storefront_release(walkthroughIndexQueue$storefront_release != null ? walkthroughIndexQueue$storefront_release.first() : null);
        SfTooltipManager sfTooltipManager3 = this.manager;
        sfTooltipManager3.logD$storefront_release(sfTooltipManager3.getTAG(), "manager.activeWalkthroughAddress popped " + this.manager.getActiveWalkthroughAddress());
        TooltipViewAddressModel activeWalkthroughAddress = this.manager.getActiveWalkthroughAddress();
        Integer numValueOf = activeWalkthroughAddress != null ? Integer.valueOf(activeWalkthroughAddress.getViewIndex()) : null;
        if (numValueOf != null) {
            int i10 = 104;
            if (numValueOf.intValue() == -3 || numValueOf.intValue() == -1 || numValueOf.intValue() == 104) {
                if (numValueOf.intValue() == 104) {
                    PriorityQueue<TooltipPopupData> tooltipInViewPortQueue$storefront_release = this.manager.getTooltipInViewPortQueue$storefront_release();
                    this.manager.getTooltipInViewPortQueue$storefront_release().size();
                    Objects.toString(tooltipInViewPortQueue$storefront_release);
                    this.manager.showPopup$storefront_release();
                    return;
                }
                if (numValueOf.intValue() == -3) {
                    i10 = 107;
                } else if (numValueOf.intValue() != 104) {
                    i10 = 110;
                }
                checkAndShowTooltipOnCustomWidget$storefront_release(i10);
                return;
            }
            RecyclerView recyclerView = this.manager.getRecyclerView();
            RecyclerView.VI3TfJlk layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
            if (layoutManager instanceof LinearLayoutManager) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                int iFindFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
                int iFindLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
                SfTooltipManager sfTooltipManager4 = this.manager;
                sfTooltipManager4.logD$storefront_release(sfTooltipManager4.getTAG(), "checkScrollAndShowTooltip firstVisiblePosition for view " + iFindFirstCompletelyVisibleItemPosition + " lastVisiblePosition for view " + iFindLastCompletelyVisibleItemPosition);
                if (!new IntRange(iFindFirstCompletelyVisibleItemPosition, iFindLastCompletelyVisibleItemPosition).contains(numValueOf.intValue())) {
                    if (numValueOf.intValue() < iFindFirstCompletelyVisibleItemPosition) {
                        SfTooltipManager sfTooltipManager5 = this.manager;
                        sfTooltipManager5.logE$storefront_release(sfTooltipManager5.getTAG(), "position is " + numValueOf + " < " + iFindFirstCompletelyVisibleItemPosition + " skipping walkthrough");
                        onSkipClicked$storefront_release();
                        return;
                    }
                    boolean zIsNextWidgetLarge$storefront_release = isNextWidgetLarge$storefront_release(numValueOf.intValue() + 1);
                    SfTooltipManager sfTooltipManager6 = this.manager;
                    sfTooltipManager6.logD$storefront_release(sfTooltipManager6.getTAG(), "pageWalkthroughIndexList item with position " + numValueOf + " not in viewport , " + zIsNextWidgetLarge$storefront_release);
                    SmartLinearSmoothScroller smoothScroller$storefront_release = getSmoothScroller$storefront_release();
                    int iIntValue = numValueOf.intValue();
                    if (!zIsNextWidgetLarge$storefront_release) {
                        iIntValue++;
                    }
                    smoothScroller$storefront_release.setTargetPosition(iIntValue);
                    getSmoothScroller$storefront_release().setAccurateMode(zIsNextWidgetLarge$storefront_release);
                    linearLayoutManager.startSmoothScroll(getSmoothScroller$storefront_release());
                    return;
                }
                SfTooltipManager sfTooltipManager7 = this.manager;
                sfTooltipManager7.logD$storefront_release(sfTooltipManager7.getTAG(), "checkScrollAndShowTooltip() : pageWalkthroughIndexList item with position " + numValueOf + " already in viewport");
                TooltipViewAddressModel activeWalkthroughAddress2 = this.manager.getActiveWalkthroughAddress();
                if (((activeWalkthroughAddress2 == null || (tooltipItemAddressModel = activeWalkthroughAddress2.getTooltipItemAddressModel()) == null) ? null : Integer.valueOf(tooltipItemAddressModel.getIndex())) != null) {
                    SfTooltipManager sfTooltipManager8 = this.manager;
                    sfTooltipManager8.logD$storefront_release(sfTooltipManager8.getTAG(), "CheckScrollAndShowTooltip(): View position " + numValueOf + " is in ViewPort check itemScroll");
                    checkScrollAndShowTooltipAtItem$storefront_release();
                    return;
                }
                PriorityQueue<TooltipPopupData> tooltipInViewPortQueue$storefront_release2 = this.manager.getTooltipInViewPortQueue$storefront_release();
                if (tooltipInViewPortQueue$storefront_release2 != null && tooltipInViewPortQueue$storefront_release2.isEmpty()) {
                    SfTooltipManager sfTooltipManager9 = this.manager;
                    sfTooltipManager9.logD$storefront_release(sfTooltipManager9.getTAG(), "CheckScrollAndShowTooltip(): View position " + numValueOf + " is visible but , visibility queue is empty , so updating it");
                    this.manager.updateVisibleItemTooltipQueue$storefront_release();
                }
                this.manager.showPopup$storefront_release();
                this.manager.setActiveWalkthroughAddress$storefront_release(null);
                checkAndAbortWalkthrough$storefront_release();
            }
        }
    }

    public final void checkScrollAndShowTooltipAtItem$storefront_release() {
        TooltipItemAddressModel tooltipItemAddressModel;
        TooltipViewAddressModel activeWalkthroughAddress = this.manager.getActiveWalkthroughAddress();
        Integer numValueOf = activeWalkthroughAddress != null ? Integer.valueOf(activeWalkthroughAddress.getViewIndex()) : null;
        if (numValueOf != null) {
            RecyclerView recyclerView = this.manager.getRecyclerView();
            Object objFindViewHolderForAdapterPosition = recyclerView != null ? recyclerView.findViewHolderForAdapterPosition(numValueOf.intValue()) : null;
            if (!(objFindViewHolderForAdapterPosition instanceof IHorizontalVH)) {
                PriorityQueue<TooltipPopupData> tooltipInViewPortQueue$storefront_release = this.manager.getTooltipInViewPortQueue$storefront_release();
                if (tooltipInViewPortQueue$storefront_release != null && tooltipInViewPortQueue$storefront_release.isEmpty()) {
                    SfTooltipManager sfTooltipManager = this.manager;
                    sfTooltipManager.logD$storefront_release(sfTooltipManager.getTAG(), "checkScrollAndShowTooltipAtItem(): View position " + numValueOf + " is visible and itemScroll is not required but , visibility queue is empty , so updating it");
                    this.manager.updateVisibleItemTooltipQueue$storefront_release();
                }
                this.manager.showPopup$storefront_release();
                this.manager.setActiveWalkthroughAddress$storefront_release(null);
                checkAndAbortWalkthrough$storefront_release();
                return;
            }
            IHorizontalVH iHorizontalVH = (IHorizontalVH) objFindViewHolderForAdapterPosition;
            int firstVisibleItemPosition = iHorizontalVH.getFirstVisibleItemPosition();
            int lastVisibleItemPosition = iHorizontalVH.getLastVisibleItemPosition();
            SfTooltipManager sfTooltipManager2 = this.manager;
            sfTooltipManager2.logD$storefront_release(sfTooltipManager2.getTAG(), "firstVisiblePosition for item " + firstVisibleItemPosition + " lastVisiblePosition for item " + lastVisibleItemPosition);
            TooltipViewAddressModel activeWalkthroughAddress2 = this.manager.getActiveWalkthroughAddress();
            Integer numValueOf2 = (activeWalkthroughAddress2 == null || (tooltipItemAddressModel = activeWalkthroughAddress2.getTooltipItemAddressModel()) == null) ? null : Integer.valueOf(tooltipItemAddressModel.getIndex());
            if (numValueOf2 != null && !new IntRange(firstVisibleItemPosition, lastVisibleItemPosition).contains(numValueOf2.intValue())) {
                SfTooltipManager sfTooltipManager3 = this.manager;
                sfTooltipManager3.logD$storefront_release(sfTooltipManager3.getTAG(), "smoothScrollToPosition for item called for " + numValueOf2);
                iHorizontalVH.smoothScrollToPosition(numValueOf2.intValue());
                return;
            }
            PriorityQueue<TooltipPopupData> tooltipInViewPortQueue$storefront_release2 = this.manager.getTooltipInViewPortQueue$storefront_release();
            if (tooltipInViewPortQueue$storefront_release2 != null && tooltipInViewPortQueue$storefront_release2.isEmpty()) {
                SfTooltipManager sfTooltipManager4 = this.manager;
                sfTooltipManager4.logD$storefront_release(sfTooltipManager4.getTAG(), "checkScrollAndShowTooltipAtItem(): View position " + numValueOf + " is visible and item is also visible but , visibility queue is empty , so updating it");
                this.manager.updateVisibleItemTooltipQueue$storefront_release();
            }
            this.manager.showPopup$storefront_release();
            this.manager.setActiveWalkthroughAddress$storefront_release(null);
            checkAndAbortWalkthrough$storefront_release();
        }
    }

    @ExcludeFromJacocoGeneratedReport
    public final void disableOutsideTouch$storefront_release() {
        Context context;
        Window window;
        CustomAction customAction;
        ActivityListener activityListener;
        SfTooltipManager sfTooltipManager = this.manager;
        sfTooltipManager.logE$storefront_release(sfTooltipManager.getTAG(), "disableOutsideTouch() called");
        RecyclerView recyclerView = this.manager.getRecyclerView();
        Context context2 = recyclerView != null ? recyclerView.getContext() : null;
        Activity hostActivity = context2 instanceof Activity ? (Activity) context2 : null;
        if (hostActivity == null) {
            RecyclerView recyclerView2 = this.manager.getRecyclerView();
            RecyclerView.GU39Hcg adapter = recyclerView2 != null ? recyclerView2.getAdapter() : null;
            SFRVHybridAdapter sFRVHybridAdapter = adapter instanceof SFRVHybridAdapter ? (SFRVHybridAdapter) adapter : null;
            hostActivity = (sFRVHybridAdapter == null || (customAction = sFRVHybridAdapter.getCustomAction()) == null || (activityListener = customAction.getActivityListener()) == null) ? null : activityListener.getHostActivity();
        }
        View decorView = (hostActivity == null || (window = hostActivity.getWindow()) == null) ? null : window.getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if ((viewGroup != null ? viewGroup.findViewWithTag("OVERLAY_TAG") : null) != null || hostActivity == null) {
            return;
        }
        View view = new View(hostActivity);
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        view.setTag("OVERLAY_TAG");
        RecyclerView recyclerView3 = this.manager.getRecyclerView();
        if (recyclerView3 != null && (context = recyclerView3.getContext()) != null) {
            view.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent));
        }
        view.setOnTouchListener(new View.OnTouchListener() { // from class: net.one97.storefront.widgets.component.tooltip.XR9Xco
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return TooltipWalkthroughController.disableOutsideTouch$lambda$6(view2, motionEvent);
            }
        });
        Window window2 = hostActivity.getWindow();
        View decorView2 = window2 != null ? window2.getDecorView() : null;
        ViewGroup viewGroup2 = decorView2 instanceof ViewGroup ? (ViewGroup) decorView2 : null;
        if (viewGroup2 != null) {
            viewGroup2.addView(view);
        }
        this.manager.setTouchOutsideDisabled$storefront_release(true);
    }

    @ExcludeFromJacocoGeneratedReport
    public final void enableOutsideTouch$storefront_release() {
        Window window;
        CustomAction customAction;
        ActivityListener activityListener;
        SfTooltipManager sfTooltipManager = this.manager;
        sfTooltipManager.logE$storefront_release(sfTooltipManager.getTAG(), "enableOutsideTouch() called");
        RecyclerView recyclerView = this.manager.getRecyclerView();
        Context context = recyclerView != null ? recyclerView.getContext() : null;
        Activity hostActivity = context instanceof Activity ? (Activity) context : null;
        if (hostActivity == null) {
            RecyclerView recyclerView2 = this.manager.getRecyclerView();
            RecyclerView.GU39Hcg adapter = recyclerView2 != null ? recyclerView2.getAdapter() : null;
            SFRVHybridAdapter sFRVHybridAdapter = adapter instanceof SFRVHybridAdapter ? (SFRVHybridAdapter) adapter : null;
            hostActivity = (sFRVHybridAdapter == null || (customAction = sFRVHybridAdapter.getCustomAction()) == null || (activityListener = customAction.getActivityListener()) == null) ? null : activityListener.getHostActivity();
        }
        View decorView = (hostActivity == null || (window = hostActivity.getWindow()) == null) ? null : window.getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        View viewFindViewWithTag = viewGroup != null ? viewGroup.findViewWithTag("OVERLAY_TAG") : null;
        if (viewFindViewWithTag != null && viewGroup != null) {
            viewGroup.removeView(viewFindViewWithTag);
        }
        if (Intrinsics.areEqual("walkthrough", this.manager.getTooltipType())) {
            updateObstructionViewVisibility$storefront_release(true);
            TooltipViewProvider tooltipViewProvider = this.manager.getTooltipViewProvider();
            if (tooltipViewProvider != null) {
                ArrayDeque<TooltipViewAddressModel> walkthroughIndexQueue$storefront_release = this.manager.getWalkthroughIndexQueue$storefront_release();
                tooltipViewProvider.onWalkthroughSessionComplete(walkthroughIndexQueue$storefront_release != null && walkthroughIndexQueue$storefront_release.isEmpty());
            }
        }
        ArrayDeque<TooltipViewAddressModel> walkthroughIndexQueue$storefront_release2 = this.manager.getWalkthroughIndexQueue$storefront_release();
        if (walkthroughIndexQueue$storefront_release2 != null) {
            walkthroughIndexQueue$storefront_release2.clear();
        }
        this.manager.setWalkthroughRunning$storefront_release(false);
        setWalkthroughValueForAdapter$storefront_release(false);
        this.manager.setTouchOutsideDisabled$storefront_release(false);
        this.manager.setWalkthroughAborted$storefront_release(true);
    }

    /* JADX INFO: renamed from: getLocalRecyclerViewScrollListener$storefront_release, reason: from getter */
    public final RecyclerView.AXWzg4r getLocalRecyclerViewScrollListener() {
        return this.localRecyclerViewScrollListener;
    }

    public final SmartLinearSmoothScroller getSmoothScroller$storefront_release() {
        return (SmartLinearSmoothScroller) this.smoothScroller.getValue();
    }

    public final void initializeWalkthrough$storefront_release() {
        SfTooltipManager sfTooltipManager = this.manager;
        sfTooltipManager.logD$storefront_release(sfTooltipManager.getTooltipInitialisation(), "initializeWalkthrough() called : Starting walkthrough now");
        updateObstructionViewVisibility$storefront_release(false);
        TooltipViewProvider tooltipViewProvider = this.manager.getTooltipViewProvider();
        if (tooltipViewProvider != null) {
            tooltipViewProvider.prepareForWalkthroughStart();
        }
        disableOutsideTouch$storefront_release();
        this.manager.setWalkthroughStarted$storefront_release(true);
    }

    public final boolean isNextWidgetLarge$storefront_release(int position) {
        List<Item> items;
        RecyclerView recyclerView = this.manager.getRecyclerView();
        RecyclerView.GU39Hcg adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        SFRVHybridAdapter sFRVHybridAdapter = adapter instanceof SFRVHybridAdapter ? (SFRVHybridAdapter) adapter : null;
        List<Object> modelList = sFRVHybridAdapter != null ? sFRVHybridAdapter.getModelList() : null;
        Object orNull = modelList != null ? CollectionsKt.getOrNull(modelList, position) : null;
        net.one97.storefront.modal.sfcommon.View view = orNull instanceof net.one97.storefront.modal.sfcommon.View ? (net.one97.storefront.modal.sfcommon.View) orNull : null;
        if (ViewHolderFactory.isTiWidgetFamily(view != null ? view.getType() : null)) {
            if (((view == null || (items = view.getItems()) == null) ? 0 : items.size()) > 6) {
                return true;
            }
        }
        return false;
    }

    public final boolean isRecyclerViewAtTop$storefront_release(RecyclerView recyclerView) {
        RecyclerView.VI3TfJlk layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        Integer numValueOf = linearLayoutManager != null ? Integer.valueOf(linearLayoutManager.findFirstVisibleItemPosition()) : null;
        return numValueOf != null && numValueOf.intValue() == 0;
    }

    public final void nextButtonClickAction$storefront_release() {
        ArrayDeque<TooltipViewAddressModel> walkthroughIndexQueue$storefront_release = this.manager.getWalkthroughIndexQueue$storefront_release();
        if (walkthroughIndexQueue$storefront_release != null && walkthroughIndexQueue$storefront_release.isEmpty()) {
            resetRecyclerViewToTop$storefront_release();
        }
        setPreviousTooltip$storefront_release();
        checkScrollAndShowTooltip$storefront_release();
    }

    public final void onNextClicked$storefront_release() {
        SfTooltipManager sfTooltipManager = this.manager;
        sfTooltipManager.logE$storefront_release(sfTooltipManager.getTAG(), "onNextClicked() called");
        this.manager.dismissCurrentTooltipPopup(false);
    }

    public final void onSkipClicked$storefront_release() {
        this.manager.dismissCurrentTooltipPopup(true);
    }

    @ExcludeFromJacocoGeneratedReport
    public final void resetRecyclerViewToTop$storefront_release() {
        RecyclerView.VI3TfJlk layoutManager;
        RecyclerView recyclerView;
        SfTooltipManager sfTooltipManager = this.manager;
        sfTooltipManager.logD$storefront_release(sfTooltipManager.getTAG(), "resetRecyclerViewToTop() as walkthrough is finished");
        this.manager.setWalkthroughIndexQueue$storefront_release(null);
        if (!this.manager.getIsWalkthroughStarted()) {
            Function0<Unit> callback$storefront_release = this.manager.getCallback$storefront_release();
            if (callback$storefront_release != null) {
                callback$storefront_release.invoke();
                return;
            }
            return;
        }
        this.manager.setWalkthroughStarted$storefront_release(false);
        RecyclerView recyclerView2 = this.manager.getRecyclerView();
        if (recyclerView2 == null || (layoutManager = recyclerView2.getLayoutManager()) == null) {
            Function0<Unit> callback$storefront_release2 = this.manager.getCallback$storefront_release();
            if (callback$storefront_release2 != null) {
                callback$storefront_release2.invoke();
                return;
            }
            return;
        }
        if ((layoutManager instanceof LinearLayoutManager) && ((LinearLayoutManager) layoutManager).findFirstCompletelyVisibleItemPosition() == 0) {
            SfTooltipManager sfTooltipManager2 = this.manager;
            sfTooltipManager2.logD$storefront_release(sfTooltipManager2.getTAG(), "resetRecyclerViewToTop() called but already at top");
            Function0<Unit> callback$storefront_release3 = this.manager.getCallback$storefront_release();
            if (callback$storefront_release3 != null) {
                callback$storefront_release3.invoke();
            }
        }
        getSmoothScroller$storefront_release().setTargetPosition(0);
        this.manager.setCallbackRequiredForAnimationFinish$storefront_release(true);
        RecyclerView.AXWzg4r aXWzg4r = this.localRecyclerViewScrollListener;
        if (aXWzg4r != null && (recyclerView = this.manager.getRecyclerView()) != null) {
            recyclerView.addOnScrollListener(aXWzg4r);
        }
        layoutManager.startSmoothScroll(getSmoothScroller$storefront_release());
    }

    public final void setLocalRecyclerViewScrollListener$storefront_release(RecyclerView.AXWzg4r aXWzg4r) {
        this.localRecyclerViewScrollListener = aXWzg4r;
    }

    public final void setPreviousTooltip$storefront_release() {
        SfTooltipManager sfTooltipManager = this.manager;
        sfTooltipManager.setPreviousPopupWindow$storefront_release(sfTooltipManager.getCurrentPopupWindow());
        SfTooltipManager sfTooltipManager2 = this.manager;
        String tag = sfTooltipManager2.getTAG();
        SFPopupWindow previousPopupWindow = this.manager.getPreviousPopupWindow();
        sfTooltipManager2.logD$storefront_release(tag, "setPreviousTooltip " + (previousPopupWindow != null ? previousPopupWindow.hashCode() : 0));
    }

    public final void setWalkthroughValueForAdapter$storefront_release(boolean value) {
        SfTooltipManager sfTooltipManager = this.manager;
        sfTooltipManager.logD$storefront_release(sfTooltipManager.getTooltipInitialisation(), "setWalkthroughEnable() called");
        RecyclerView recyclerView = this.manager.getRecyclerView();
        RecyclerView.GU39Hcg adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        SFRVHybridAdapter sFRVHybridAdapter = adapter instanceof SFRVHybridAdapter ? (SFRVHybridAdapter) adapter : null;
        if (sFRVHybridAdapter != null) {
            sFRVHybridAdapter.setWalkthroughEnabledValue(value);
        }
    }

    public final void skipButtonClickAction$storefront_release() {
        ArrayDeque<TooltipViewAddressModel> walkthroughIndexQueue$storefront_release = this.manager.getWalkthroughIndexQueue$storefront_release();
        if (walkthroughIndexQueue$storefront_release != null) {
            walkthroughIndexQueue$storefront_release.clear();
        }
        resetRecyclerViewToTop$storefront_release();
    }

    public final void updateFinalWalkthroughList$storefront_release(List<TooltipViewAddressModel> walkthroughIndexList) {
        LinkedHashMap linkedHashMap;
        Integer orDefault;
        Iterable<IndexedValue> iterableWithIndex;
        Intrinsics.checkNotNullParameter(walkthroughIndexList, "walkthroughIndexList");
        RecyclerView recyclerView = this.manager.getRecyclerView();
        RecyclerView.GU39Hcg adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        SFRVHybridAdapter sFRVHybridAdapter = adapter instanceof SFRVHybridAdapter ? (SFRVHybridAdapter) adapter : null;
        List<Object> modelList = sFRVHybridAdapter != null ? sFRVHybridAdapter.getModelList() : null;
        SfTooltipManager sfTooltipManager = this.manager;
        if (modelList == null || (iterableWithIndex = CollectionsKt.withIndex(modelList)) == null) {
            linkedHashMap = null;
        } else {
            linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(iterableWithIndex, 10)), 16));
            for (IndexedValue indexedValue : iterableWithIndex) {
                Pair pair = TuplesKt.to(Long.valueOf(SfTooltipManagerKt.getModelID(indexedValue.getValue())), Integer.valueOf(indexedValue.getIndex()));
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
        }
        sfTooltipManager.setViewToIndexMap$storefront_release(linkedHashMap);
        SfTooltipManager sfTooltipManager2 = this.manager;
        sfTooltipManager2.logD$storefront_release(sfTooltipManager2.getTAG(), "toolTipVisibilityQueue: " + this.manager.getTooltipInViewPortQueue$storefront_release());
        SfTooltipManager sfTooltipManager3 = this.manager;
        sfTooltipManager3.logD$storefront_release(sfTooltipManager3.getTAG(), "manager.viewToIndexMap: " + this.manager.getViewToIndexMap$storefront_release());
        Collection<SFTooltipTaskModel> collectionValues = this.manager.getTooltipTaskList$storefront_release().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj : collectionValues) {
            Integer numValueOf = Integer.valueOf(((SFTooltipTaskModel) obj).getViewPos());
            Object arrayList = linkedHashMap2.get(numValueOf);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap2.put(numValueOf, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        Map mutableMap = MapsKt.toMutableMap(linkedHashMap2);
        for (TooltipViewAddressModel tooltipViewAddressModel : walkthroughIndexList) {
            Map<Long, Integer> viewToIndexMap$storefront_release = this.manager.getViewToIndexMap$storefront_release();
            if (viewToIndexMap$storefront_release != null) {
                net.one97.storefront.modal.sfcommon.View view = tooltipViewAddressModel.getView();
                orDefault = viewToIndexMap$storefront_release.getOrDefault(view != null ? view.getId() : null, Integer.valueOf(this.manager.getINVALID_VIEW_POS()));
            } else {
                orDefault = null;
            }
            int invalid_view_pos = this.manager.getINVALID_VIEW_POS();
            if (orDefault == null || orDefault.intValue() != invalid_view_pos) {
                if (orDefault != null) {
                    SfTooltipManager sfTooltipManager4 = this.manager;
                    String tag = sfTooltipManager4.getTAG();
                    net.one97.storefront.modal.sfcommon.View view2 = tooltipViewAddressModel.getView();
                    String type = view2 != null ? view2.getType() : null;
                    net.one97.storefront.modal.sfcommon.View view3 = tooltipViewAddressModel.getView();
                    Long id2 = view3 != null ? view3.getId() : null;
                    sfTooltipManager4.logD$storefront_release(tag, "view:" + type + " ,id " + id2 + ": old index " + tooltipViewAddressModel.getViewIndex() + " new index " + orDefault + " , " + this.manager.getTooltipTaskList$storefront_release());
                    List<SFTooltipTaskModel> list = (List) mutableMap.get(Integer.valueOf(tooltipViewAddressModel.getViewIndex()));
                    if (list != null) {
                        for (SFTooltipTaskModel sFTooltipTaskModel : list) {
                            if (sFTooltipTaskModel instanceof SFTooltipItemTaskModel) {
                                SfTooltipManager sfTooltipManager5 = this.manager;
                                String tag2 = sfTooltipManager5.getTAG();
                                net.one97.storefront.modal.sfcommon.View view4 = tooltipViewAddressModel.getView();
                                String type2 = view4 != null ? view4.getType() : null;
                                sfTooltipManager5.logD$storefront_release(tag2, "SFTooltipItemTaskModel: view:" + type2 + ": old index " + sFTooltipTaskModel.getViewPos() + " new index " + orDefault);
                                sFTooltipTaskModel.setViewPos(orDefault.intValue());
                            } else if (sFTooltipTaskModel instanceof SFTooltipViewTaskModel) {
                                SfTooltipManager sfTooltipManager6 = this.manager;
                                String tag3 = sfTooltipManager6.getTAG();
                                net.one97.storefront.modal.sfcommon.View view5 = tooltipViewAddressModel.getView();
                                String type3 = view5 != null ? view5.getType() : null;
                                sfTooltipManager6.logD$storefront_release(tag3, "SFTooltipViewTaskModel: view:" + type3 + ": old index " + sFTooltipTaskModel.getViewPos() + " new index " + orDefault);
                                sFTooltipTaskModel.setViewPos(orDefault.intValue());
                            }
                        }
                    }
                    mutableMap.remove(Integer.valueOf(tooltipViewAddressModel.getViewIndex()));
                    tooltipViewAddressModel.setViewIndex(orDefault.intValue());
                }
            }
        }
        SfTooltipManager sfTooltipManager7 = this.manager;
        sfTooltipManager7.logD$storefront_release(sfTooltipManager7.getTAG(), "Updated Task List is " + this.manager.getTooltipTaskList$storefront_release());
    }

    public final void updateObstructionViewVisibility$storefront_release(boolean visible) {
        CustomAction customAction;
        ISFContainerDataProvider isfContainerDataProvider;
        Function0<List<View>> pageObstructions;
        List<View> listInvoke;
        RecyclerView recyclerView = this.manager.getRecyclerView();
        RecyclerView.GU39Hcg adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        SFRVHybridAdapter sFRVHybridAdapter = adapter instanceof SFRVHybridAdapter ? (SFRVHybridAdapter) adapter : null;
        if (sFRVHybridAdapter == null || (customAction = sFRVHybridAdapter.getCustomAction()) == null || (isfContainerDataProvider = customAction.getIsfContainerDataProvider()) == null || (pageObstructions = isfContainerDataProvider.getPageObstructions()) == null || (listInvoke = pageObstructions.invoke()) == null) {
            return;
        }
        for (View view : listInvoke) {
            SfTooltipManager sfTooltipManager = this.manager;
            sfTooltipManager.logD$storefront_release(sfTooltipManager.getTooltipInitialisation(), "updateObstructionViewVisibility() called for should show = " + visible + " ,  " + view);
            view.setVisibility(visible ? 0 : 4);
        }
    }

    public final void updateWalkthroughQueue$storefront_release(List<TooltipViewAddressModel> walkthroughIndexList) {
        if (this.manager.getIsWalkthroughStarted()) {
            return;
        }
        this.manager.setWalkthroughIndexQueue$storefront_release(walkthroughIndexList != null ? (ArrayDeque) CollectionsKt.toCollection(walkthroughIndexList, new ArrayDeque()) : null);
    }
}
