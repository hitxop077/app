package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.VHLifecycleEventObserver;
import net.one97.storefront.databinding.LytMarqueeBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Accessibility;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.modal.sfcommon.ViewTab;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.MarqueeScrollListener;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFMarqueeAnimator;
import net.one97.storefront.utils.SFMarqueeUtil;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.view.adapter.SFMarqueeAdapter;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import net.one97.storefront.widgets.callback.ISFContainerDataProvider;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 p2\u00020\u00012\u00020\u0002:\u0001pB#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\u00132\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001c\u0010\u0018J\u0017\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001d\u0010\u001bJ\u000f\u0010\u001e\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001e\u0010\u0018J\u0017\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001f\u0010\u001bJ\u000f\u0010 \u001a\u00020\fH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\fH\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0016H\u0002¢\u0006\u0004\b%\u0010\u0018J\u0017\u0010&\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b&\u0010\u001bJ\u000f\u0010'\u001a\u00020\u0016H\u0002¢\u0006\u0004\b'\u0010\u0018J\u0017\u0010(\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b(\u0010\u001bJ!\u0010,\u001a\u00020\u00132\u0006\u0010*\u001a\u00020)2\b\b\u0001\u0010+\u001a\u00020\fH\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0013H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020\u00132\u0006\u00101\u001a\u000200H\u0003¢\u0006\u0004\b2\u00103J\u001f\u00108\u001a\u00020\u00132\u0006\u00105\u001a\u0002042\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u00132\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u00020\u00132\u0006\u0010<\u001a\u000204H\u0003¢\u0006\u0004\b=\u0010;JE\u0010C\u001a\u00020\u00132\u0006\u00105\u001a\u0002042\u0006\u0010?\u001a\u00020>2\u0006\u00101\u001a\u0002002\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020@0\u000f2\u0006\u0010A\u001a\u00020\u00162\u0006\u0010B\u001a\u00020\fH\u0002¢\u0006\u0004\bC\u0010DJ\u001f\u0010F\u001a\u00020\u00132\u0006\u00105\u001a\u0002042\u0006\u0010E\u001a\u00020\fH\u0002¢\u0006\u0004\bF\u0010GJ\u0017\u0010H\u001a\u00020\u00132\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\bH\u0010;J\u000f\u0010I\u001a\u00020\u0013H\u0002¢\u0006\u0004\bI\u0010/J\u001f\u0010J\u001a\u00020\u00132\u0006\u00101\u001a\u0002002\u0006\u0010A\u001a\u00020\u0016H\u0003¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020\u0013H\u0003¢\u0006\u0004\bL\u0010/J\u000f\u0010M\u001a\u00020\u0013H\u0002¢\u0006\u0004\bM\u0010/J\u001d\u0010N\u001a\u00020\u00132\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020@0\u000fH\u0002¢\u0006\u0004\bN\u0010\u0015J\u0017\u0010O\u001a\u00020\u00132\u0006\u00101\u001a\u000200H\u0014¢\u0006\u0004\bO\u00103J\u001f\u0010R\u001a\u00020\u00132\u0006\u0010P\u001a\u00020\f2\u0006\u0010Q\u001a\u00020\fH\u0016¢\u0006\u0004\bR\u0010SJ\u0017\u0010U\u001a\u00020\u00132\u0006\u0010T\u001a\u00020\fH\u0016¢\u0006\u0004\bU\u0010$J\u0017\u0010W\u001a\u00020\u00132\u0006\u0010V\u001a\u00020\fH\u0016¢\u0006\u0004\bW\u0010$R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010XR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010YR\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010ZR\u0018\u0010\\\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010^\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010a\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010d\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010f\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010i\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0014\u0010k\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u0014\u0010n\u001a\u00020m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010o¨\u0006q"}, d2 = {"Lnet/one97/storefront/view/viewholder/SFMarqueeVH;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "Lnet/one97/storefront/utils/MarqueeScrollListener;", "Lnet/one97/storefront/databinding/LytMarqueeBinding;", "viewBinding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "<init>", "(Lnet/one97/storefront/databinding/LytMarqueeBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "", "", "getImpressedItemIndicesSet", "()Ljava/util/Set;", "", "getCurrentlyVisibleItems", "()Ljava/util/List;", "items", "", "setCurrentlyVisibleItems", "(Ljava/util/List;)V", "", "getWasAnimatingBeforePause", "()Z", "value", "setWasAnimatingBeforePause", "(Z)V", "getIsLifecyclePaused", "setIsLifecyclePaused", "getWasAnimatingBeforeDetach", "setWasAnimatingBeforeDetach", "getCompletedLoops", "()I", "count", "setCompletedLoops", "(I)V", "isInitialSetupDone", "setInitialSetupDone", "getHasSeenOther", "setHasSeenOther", "Landroidx/lifecycle/RkdvoZ;", "source", GAUtil.EVENT, "handleLifecycleEvent", "(Landroidx/lifecycle/RkdvoZ;I)V", "cleanupAnimation", "()V", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "setupMarquee", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "Landroidx/recyclerview/widget/RecyclerView;", "rv", "", "firstItemId", "attachLoopDetectionListener", "(Landroidx/recyclerview/widget/RecyclerView;Ljava/lang/String;)V", "removeLoopDetectionListener", "(Landroidx/recyclerview/widget/RecyclerView;)V", "recyclerView", "disableUserScrolling", "Lnet/one97/storefront/view/adapter/SFMarqueeAdapter;", "adapter", "Lnet/one97/storefront/modal/sfcommon/Item;", "animationDisabled", "parentWidth", "applyMarqueeMeasureAndMode", "(Landroidx/recyclerview/widget/RecyclerView;Lnet/one97/storefront/view/adapter/SFMarqueeAdapter;Lnet/one97/storefront/modal/sfcommon/View;Ljava/util/List;ZI)V", "widthPx", "setRecyclerViewWidth", "(Landroidx/recyclerview/widget/RecyclerView;I)V", "resetRecyclerViewToWrapContent", "startMarqueeAnimation", "updateTouchOverlayAccessibility", "(Lnet/one97/storefront/modal/sfcommon/View;Z)V", "setupTouchHandling", "handleClick", "fireInitialImpressions", "doBinding", "scrollX", "viewportWidth", "onScrollPositionChanged", "(II)V", "currentLoop", "onLoopCompleted", "completedLoops", "onAnimationStopped", "Lnet/one97/storefront/databinding/LytMarqueeBinding;", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "Lnet/one97/storefront/widgets/callback/CustomAction;", "Lnet/one97/storefront/utils/SFMarqueeAnimator;", "animator", "Lnet/one97/storefront/utils/SFMarqueeAnimator;", "currentView", "Lnet/one97/storefront/modal/sfcommon/View;", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "Ljava/lang/Runnable;", "longPressRunnable", "Ljava/lang/Runnable;", "isLongPressActive", "Z", "Landroidx/recyclerview/widget/RecyclerView$AXWzg4r;", "loopDetectionListener", "Landroidx/recyclerview/widget/RecyclerView$AXWzg4r;", "marqueeAdapter", "Lnet/one97/storefront/view/adapter/SFMarqueeAdapter;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "marqueeLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFMarqueeVH extends ClickableRVChildViewHolder implements MarqueeScrollListener {
    private static final String KEY_COMPLETED_LOOPS = "marquee_completed_loops";
    private static final String KEY_HAS_SEEN_OTHER = "marquee_has_seen_other";
    private static final String KEY_IMPRESSED_ITEMS = "marquee_impressed_items";
    private static final String KEY_INITIAL_SETUP_DONE = "marquee_initial_setup_done";
    private static final String KEY_IS_LIFECYCLE_PAUSED = "marquee_is_lifecycle_paused";
    private static final String KEY_VISIBLE_ITEMS = "marquee_visible_items";
    private static final String KEY_WAS_ANIMATING_BEFORE_DETACH = "marquee_was_animating_before_detach";
    private static final String KEY_WAS_ANIMATING_BEFORE_PAUSE = "marquee_was_animating_before_pause";
    private static final String TAG = "SFMarqueeVH";
    private SFMarqueeAnimator animator;
    private View currentView;
    private final CustomAction customAction;
    private final IGAHandlerListener gaListener;
    private final Handler handler;
    private boolean isLongPressActive;
    private Runnable longPressRunnable;
    private RecyclerView.AXWzg4r loopDetectionListener;
    private final SFMarqueeAdapter marqueeAdapter;
    private final LinearLayoutManager marqueeLayoutManager;
    private final LytMarqueeBinding viewBinding;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: net.one97.storefront.view.viewholder.SFMarqueeVH$setupMarquee$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"net/one97/storefront/view/viewholder/SFMarqueeVH$setupMarquee$1", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "onGlobalLayout", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ViewTreeObserverOnGlobalLayoutListenerC28021 implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ SFMarqueeAdapter $adapter;
        final /* synthetic */ boolean $animationDisabled;
        final /* synthetic */ List<Item> $items;
        final /* synthetic */ RecyclerView $rv;
        final /* synthetic */ View $view;

        public ViewTreeObserverOnGlobalLayoutListenerC28021(RecyclerView recyclerView, SFMarqueeAdapter sFMarqueeAdapter, View view, List<Item> list, boolean z10) {
            this.$rv = recyclerView;
            this.$adapter = sFMarqueeAdapter;
            this.$view = view;
            this.$items = list;
            this.$animationDisabled = z10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onGlobalLayout$lambda$0(SFMarqueeVH sFMarqueeVH, RecyclerView recyclerView, SFMarqueeAdapter sFMarqueeAdapter, View view, List list, boolean z10, int i10) {
            sFMarqueeVH.applyMarqueeMeasureAndMode(recyclerView, sFMarqueeAdapter, view, list, z10, i10);
            sFMarqueeVH.setInitialSetupDone(true);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (SFMarqueeVH.this.isInitialSetupDone()) {
                this.$rv.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                return;
            }
            this.$rv.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            final int width = SFMarqueeVH.this.viewBinding.marqueeContainer.getWidth();
            final RecyclerView recyclerView = this.$rv;
            final SFMarqueeVH sFMarqueeVH = SFMarqueeVH.this;
            final SFMarqueeAdapter sFMarqueeAdapter = this.$adapter;
            final View view = this.$view;
            final List<Item> list = this.$items;
            final boolean z10 = this.$animationDisabled;
            recyclerView.post(new Runnable() { // from class: net.one97.storefront.view.viewholder.QwG7ExJ
                @Override // java.lang.Runnable
                public final void run() {
                    SFMarqueeVH.ViewTreeObserverOnGlobalLayoutListenerC28021.onGlobalLayout$lambda$0(sFMarqueeVH, recyclerView, sFMarqueeAdapter, view, list, z10, width);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFMarqueeVH(LytMarqueeBinding viewBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(viewBinding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        this.viewBinding = viewBinding;
        this.gaListener = iGAHandlerListener;
        this.customAction = customAction;
        this.handler = new Handler(Looper.getMainLooper());
        SFMarqueeAdapter sFMarqueeAdapter = new SFMarqueeAdapter(null, null, null, 7, null);
        this.marqueeAdapter = sFMarqueeAdapter;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(viewBinding.getRoot().getContext(), 0, false);
        this.marqueeLayoutManager = linearLayoutManager;
        RecyclerView marqueeRecyclerView = viewBinding.marqueeRecyclerView;
        Intrinsics.checkNotNullExpressionValue(marqueeRecyclerView, "marqueeRecyclerView");
        marqueeRecyclerView.setAdapter(sFMarqueeAdapter);
        marqueeRecyclerView.setLayoutManager(linearLayoutManager);
        getVHLifecycle().addSFVHLifecycleObserver(new VHLifecycleEventObserver() { // from class: net.one97.storefront.view.viewholder.SFMarqueeVH.1
            @Override // net.one97.storefront.common.VHLifecycleEventObserver
            public void onStateChanged(androidx.lifecycle.RkdvoZ source, @VHLifecycleEventObserver.VHLifecycleEvent.VHLifeCycle int event) {
                Intrinsics.checkNotNullParameter(source, "source");
                SFMarqueeVH.this.handleLifecycleEvent(source, event);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyMarqueeMeasureAndMode(final RecyclerView rv, SFMarqueeAdapter adapter, final View view, final List<? extends Item> items, boolean animationDisabled, int parentWidth) {
        int singleSetSize = adapter.getSingleSetSize();
        int iFindLastCompletelyVisibleItemPosition = this.marqueeLayoutManager.findLastCompletelyVisibleItemPosition();
        if (!(!animationDisabled && singleSetSize > 0 && iFindLastCompletelyVisibleItemPosition >= 0 && iFindLastCompletelyVisibleItemPosition < singleSetSize - 1)) {
            fireInitialImpressions(items);
            return;
        }
        setRecyclerViewWidth(rv, -1);
        adapter.setUseInfiniteScroll(true);
        adapter.setTrailingSeparator(true);
        this.marqueeLayoutManager.scrollToPositionWithOffset(0, 0);
        rv.post(new Runnable() { // from class: net.one97.storefront.view.viewholder.IWF8xU2q
            @Override // java.lang.Runnable
            public final void run() {
                SFMarqueeVH.applyMarqueeMeasureAndMode$lambda$9(this.njNibPNp, view, rv, items);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void applyMarqueeMeasureAndMode$lambda$9(SFMarqueeVH sFMarqueeVH, View view, RecyclerView recyclerView, List list) {
        int completedLoops = sFMarqueeVH.getCompletedLoops();
        int intOrDefault = view.getPropertiesMap().getIntOrDefault("loop_count", 0);
        if (intOrDefault <= 0 || completedLoops < intOrDefault) {
            sFMarqueeVH.startMarqueeAnimation();
        } else {
            sFMarqueeVH.resetRecyclerViewToWrapContent(recyclerView);
            sFMarqueeVH.fireInitialImpressions(list);
        }
    }

    private final void attachLoopDetectionListener(RecyclerView rv, final String firstItemId) {
        removeLoopDetectionListener(rv);
        setHasSeenOther(false);
        RecyclerView.AXWzg4r aXWzg4r = new RecyclerView.AXWzg4r() { // from class: net.one97.storefront.view.viewholder.SFMarqueeVH$attachLoopDetectionListener$listener$1
            @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                int iFindFirstCompletelyVisibleItemPosition;
                RecyclerView.GMtmhHQ gMtmhHQFindViewHolderForAdapterPosition;
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                RecyclerView.VI3TfJlk layoutManager = recyclerView.getLayoutManager();
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                if (linearLayoutManager != null && (iFindFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition()) >= 0 && (gMtmhHQFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iFindFirstCompletelyVisibleItemPosition)) != null && (gMtmhHQFindViewHolderForAdapterPosition instanceof SFMarqueeAdapter.ItemViewHolder)) {
                    if (!Intrinsics.areEqual(((SFMarqueeAdapter.ItemViewHolder) gMtmhHQFindViewHolderForAdapterPosition).getItemId(), firstItemId)) {
                        if (this.getHasSeenOther()) {
                            return;
                        }
                        this.setHasSeenOther(true);
                    } else if (this.getHasSeenOther() && linearLayoutManager.findFirstVisibleItemPosition() == iFindFirstCompletelyVisibleItemPosition) {
                        this.setHasSeenOther(false);
                        SFMarqueeAnimator sFMarqueeAnimator = this.animator;
                        if (sFMarqueeAnimator != null) {
                            sFMarqueeAnimator.notifyLoopCompleted();
                        }
                    }
                }
            }
        };
        this.loopDetectionListener = aXWzg4r;
        rv.addOnScrollListener(aXWzg4r);
    }

    private final void cleanupAnimation() {
        SFMarqueeAnimator sFMarqueeAnimator = this.animator;
        if (sFMarqueeAnimator != null) {
            sFMarqueeAnimator.stopAnimation();
        }
        this.animator = null;
        RecyclerView marqueeRecyclerView = this.viewBinding.marqueeRecyclerView;
        Intrinsics.checkNotNullExpressionValue(marqueeRecyclerView, "marqueeRecyclerView");
        removeLoopDetectionListener(marqueeRecyclerView);
        Runnable runnable = this.longPressRunnable;
        if (runnable != null) {
            this.handler.removeCallbacks(runnable);
        }
        this.longPressRunnable = null;
        this.isLongPressActive = false;
    }

    private final void disableUserScrolling(RecyclerView recyclerView) {
        recyclerView.setOnTouchListener(new android.view.View.OnTouchListener() { // from class: net.one97.storefront.view.viewholder.Kb9URZ
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(android.view.View view, MotionEvent motionEvent) {
                return SFMarqueeVH.disableUserScrolling$lambda$8(view, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean disableUserScrolling$lambda$8(android.view.View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        return (action == 0 || action == 1 || action == 3) ? false : true;
    }

    private final void fireInitialImpressions(List<? extends Item> items) {
        Set<Integer> impressedItemIndicesSet = getImpressedItemIndicesSet();
        int i10 = 0;
        for (Object obj : items) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Item item = (Item) obj;
            if (!impressedItemIndicesSet.contains(Integer.valueOf(i10))) {
                impressedItemIndicesSet.add(Integer.valueOf(i10));
                item.setItemListSize(items.size());
                handleGAImpression(item, i10);
                item.getmName();
            }
            i10 = i11;
        }
        setCurrentlyVisibleItems(CollectionsKt.toList(CollectionsKt.getIndices(items)));
    }

    private final int getCompletedLoops() {
        HashMap<Object, Object> stateMap;
        View view = this.currentView;
        Object obj = (view == null || (stateMap = view.getStateMap()) == null) ? null : stateMap.get(KEY_COMPLETED_LOOPS);
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    private final List<Integer> getCurrentlyVisibleItems() {
        HashMap<Object, Object> stateMap;
        View view = this.currentView;
        if (view == null || (stateMap = view.getStateMap()) == null) {
            return CollectionsKt.emptyList();
        }
        Object obj = stateMap.get(KEY_VISIBLE_ITEMS);
        if (obj instanceof List) {
            Iterable iterable = (Iterable) obj;
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    if (!(it2.next() instanceof Integer)) {
                    }
                }
            }
            return (List) obj;
        }
        return CollectionsKt.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getHasSeenOther() {
        HashMap<Object, Object> stateMap;
        View view = this.currentView;
        Object obj = (view == null || (stateMap = view.getStateMap()) == null) ? null : stateMap.get(KEY_HAS_SEEN_OTHER);
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    private final Set<Integer> getImpressedItemIndicesSet() {
        HashMap<Object, Object> stateMap;
        View view = this.currentView;
        if (view == null || (stateMap = view.getStateMap()) == null) {
            return new LinkedHashSet();
        }
        Object linkedHashSet = stateMap.get(KEY_IMPRESSED_ITEMS);
        if (linkedHashSet == null) {
            linkedHashSet = new LinkedHashSet();
            stateMap.put(KEY_IMPRESSED_ITEMS, linkedHashSet);
        }
        if (TypeIntrinsics.isMutableSet(linkedHashSet)) {
            Iterable iterable = (Iterable) linkedHashSet;
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    if (!(it2.next() instanceof Integer)) {
                    }
                }
            }
            return TypeIntrinsics.asMutableSet(linkedHashSet);
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        stateMap.put(KEY_IMPRESSED_ITEMS, linkedHashSet2);
        return linkedHashSet2;
    }

    private final boolean getIsLifecyclePaused() {
        HashMap<Object, Object> stateMap;
        View view = this.currentView;
        Object obj = (view == null || (stateMap = view.getStateMap()) == null) ? null : stateMap.get(KEY_IS_LIFECYCLE_PAUSED);
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    private final boolean getWasAnimatingBeforeDetach() {
        HashMap<Object, Object> stateMap;
        View view = this.currentView;
        Object obj = (view == null || (stateMap = view.getStateMap()) == null) ? null : stateMap.get(KEY_WAS_ANIMATING_BEFORE_DETACH);
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    private final boolean getWasAnimatingBeforePause() {
        HashMap<Object, Object> stateMap;
        View view = this.currentView;
        Object obj = (view == null || (stateMap = view.getStateMap()) == null) ? null : stateMap.get(KEY_WAS_ANIMATING_BEFORE_PAUSE);
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    private final void handleClick() {
        ViewTab viewTab;
        String url;
        String label;
        List<Item> list;
        View view = this.currentView;
        if (view != null && (list = view.mItems) != null) {
            list.size();
        }
        View view2 = this.currentView;
        if (view2 == null || (viewTab = view2.getViewTab()) == null || (url = viewTab.getUrl()) == null || url.length() <= 0) {
            return;
        }
        Item item = new Item();
        item.setUrlType(view2.getUrlType());
        ViewTab viewTab2 = view2.getViewTab();
        item.setmUrl(viewTab2 != null ? viewTab2.getUrl() : null);
        ViewTab viewTab3 = view2.getViewTab();
        if (viewTab3 == null || (label = viewTab3.getLabel()) == null) {
            label = "";
        }
        item.setmName(label);
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_category", view2.getType());
        map.put("vertical_name", view2.getVerticalName());
        map.put("event_label", view2.getId());
        map.put(GAUtil.EVENT, "custom_event");
        map.put("screenName", view2.getGaKey());
        map.put(GAUtil.STOREFRONT_ID, view2.getStorefrontId());
        map.put("event_action", GAUtil.MARQUEE_CLICKED);
        map.put("request_id", view2.getAdRequestId());
        map.put("view_pos", view2.getParentPos());
        map.put("storefront_ui_type", view2.getStorefrontUiType());
        ISFContainerDataProvider isfContainerDataProvider = getmCustomAction().getIsfContainerDataProvider();
        map.put("is_dark", Boolean.valueOf(isfContainerDataProvider != null ? isfContainerDataProvider.get$isDark() : false));
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, getContext());
        SFArtifact.getInstance().getCommunicationListener().handleDeepLink(CustomActionHelper.INSTANCE.getHostActivity(getContext(), this.customAction), item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleLifecycleEvent(androidx.lifecycle.RkdvoZ source, @VHLifecycleEventObserver.VHLifecycleEvent.VHLifeCycle int event) {
        View view;
        String str;
        List<Item> list;
        Item item;
        SFJsonObject propertiesMap;
        int intOrDefault = 0;
        if (event == 2) {
            setIsLifecyclePaused(false);
            if (getWasAnimatingBeforePause()) {
                SFMarqueeAnimator sFMarqueeAnimator = this.animator;
                if (sFMarqueeAnimator != null) {
                    sFMarqueeAnimator.resume();
                }
                setWasAnimatingBeforePause(false);
                return;
            }
            return;
        }
        if (event != 3) {
            if (event == 4) {
                SFMarqueeAnimator sFMarqueeAnimator2 = this.animator;
                if (sFMarqueeAnimator2 != null) {
                    boolean zIsAnimating = sFMarqueeAnimator2.isAnimating();
                    setWasAnimatingBeforeDetach(zIsAnimating);
                    if (zIsAnimating) {
                        sFMarqueeAnimator2.stopAnimation();
                        this.animator = null;
                        return;
                    }
                    return;
                }
                return;
            }
            if (event != 5) {
                if (event != 7) {
                    return;
                }
                cleanupAnimation();
                return;
            }
            setIsLifecyclePaused(true);
            setHasSeenOther(false);
            SFMarqueeAnimator sFMarqueeAnimator3 = this.animator;
            if (sFMarqueeAnimator3 != null) {
                setWasAnimatingBeforePause(!sFMarqueeAnimator3.getIsPaused());
                if (sFMarqueeAnimator3.getIsPaused()) {
                    return;
                }
                sFMarqueeAnimator3.pause();
                return;
            }
            return;
        }
        if (!getWasAnimatingBeforeDetach() || ((view = this.currentView) != null && view.isCacheResponse())) {
            View view2 = this.currentView;
            if (view2 != null) {
                view2.isCacheResponse();
            }
            this.marqueeLayoutManager.scrollToPositionWithOffset(0, 0);
            return;
        }
        setWasAnimatingBeforeDetach(false);
        View view3 = this.currentView;
        if (view3 != null && (propertiesMap = view3.getPropertiesMap()) != null) {
            intOrDefault = propertiesMap.getIntOrDefault("loop_count", 0);
        }
        int completedLoops = getCompletedLoops();
        if (intOrDefault <= 0 || completedLoops < intOrDefault) {
            RecyclerView marqueeRecyclerView = this.viewBinding.marqueeRecyclerView;
            Intrinsics.checkNotNullExpressionValue(marqueeRecyclerView, "marqueeRecyclerView");
            this.animator = new SFMarqueeAnimator(marqueeRecyclerView, this);
            View view4 = this.currentView;
            if (view4 == null || (list = view4.mItems) == null || (item = (Item) CollectionsKt.firstOrNull((List) list)) == null || (str = item.getmId()) == null) {
                str = "";
            }
            attachLoopDetectionListener(marqueeRecyclerView, str);
            SFMarqueeAnimator sFMarqueeAnimator4 = this.animator;
            if (sFMarqueeAnimator4 != null) {
                sFMarqueeAnimator4.startAnimation(intOrDefault, completedLoops);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isInitialSetupDone() {
        HashMap<Object, Object> stateMap;
        View view = this.currentView;
        Object obj = (view == null || (stateMap = view.getStateMap()) == null) ? null : stateMap.get(KEY_INITIAL_SETUP_DONE);
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    private final void removeLoopDetectionListener(RecyclerView rv) {
        RecyclerView.AXWzg4r aXWzg4r = this.loopDetectionListener;
        if (aXWzg4r != null) {
            rv.removeOnScrollListener(aXWzg4r);
        }
        this.loopDetectionListener = null;
    }

    private final void resetRecyclerViewToWrapContent(RecyclerView rv) {
        ViewGroup.LayoutParams layoutParams = rv.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null || ((ViewGroup.MarginLayoutParams) layoutParams2).width == -2) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) layoutParams2).width = -2;
        rv.setLayoutParams(layoutParams2);
        rv.requestLayout();
    }

    private final void setCompletedLoops(int count) {
        HashMap<Object, Object> stateMap;
        View view = this.currentView;
        if (view == null || (stateMap = view.getStateMap()) == null) {
            return;
        }
        stateMap.put(KEY_COMPLETED_LOOPS, Integer.valueOf(count));
    }

    private final void setCurrentlyVisibleItems(List<Integer> items) {
        HashMap<Object, Object> stateMap;
        View view = this.currentView;
        if (view == null || (stateMap = view.getStateMap()) == null) {
            return;
        }
        stateMap.put(KEY_VISIBLE_ITEMS, items);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setHasSeenOther(boolean value) {
        HashMap<Object, Object> stateMap;
        View view = this.currentView;
        if (view == null || (stateMap = view.getStateMap()) == null) {
            return;
        }
        stateMap.put(KEY_HAS_SEEN_OTHER, Boolean.valueOf(value));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setInitialSetupDone(boolean value) {
        HashMap<Object, Object> stateMap;
        View view = this.currentView;
        if (view == null || (stateMap = view.getStateMap()) == null) {
            return;
        }
        stateMap.put(KEY_INITIAL_SETUP_DONE, Boolean.valueOf(value));
    }

    private final void setIsLifecyclePaused(boolean value) {
        HashMap<Object, Object> stateMap;
        View view = this.currentView;
        if (view == null || (stateMap = view.getStateMap()) == null) {
            return;
        }
        stateMap.put(KEY_IS_LIFECYCLE_PAUSED, Boolean.valueOf(value));
    }

    private final void setRecyclerViewWidth(RecyclerView rv, int widthPx) {
        ViewGroup.LayoutParams layoutParams = rv.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null || ((ViewGroup.MarginLayoutParams) layoutParams2).width == widthPx) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) layoutParams2).width = widthPx;
        rv.setLayoutParams(layoutParams2);
        rv.requestLayout();
    }

    private final void setWasAnimatingBeforeDetach(boolean value) {
        HashMap<Object, Object> stateMap;
        View view = this.currentView;
        if (view == null || (stateMap = view.getStateMap()) == null) {
            return;
        }
        stateMap.put(KEY_WAS_ANIMATING_BEFORE_DETACH, Boolean.valueOf(value));
    }

    private final void setWasAnimatingBeforePause(boolean value) {
        HashMap<Object, Object> stateMap;
        View view = this.currentView;
        if (view == null || (stateMap = view.getStateMap()) == null) {
            return;
        }
        stateMap.put(KEY_WAS_ANIMATING_BEFORE_PAUSE, Boolean.valueOf(value));
    }

    private final void setupMarquee(View view) {
        List<Item> list = view.mItems;
        List<Item> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        setInitialSetupDone(false);
        getImpressedItemIndicesSet().clear();
        setCurrentlyVisibleItems(CollectionsKt.emptyList());
        String className = view.getClassName();
        boolean z10 = className != null && StringsKt.equals(className, ViewHolderFactory.CLASS_FULL_WIDTH_IMAGE, true);
        boolean z11 = view.getPropertiesMap().getIntOrDefault("loop_count", 0) == -1;
        SFMarqueeUtil sFMarqueeUtil = SFMarqueeUtil.INSTANCE;
        ConstraintLayout marqueeContainer = this.viewBinding.marqueeContainer;
        Intrinsics.checkNotNullExpressionValue(marqueeContainer, "marqueeContainer");
        android.view.View bgColorView = this.viewBinding.bgColorView;
        Intrinsics.checkNotNullExpressionValue(bgColorView, "bgColorView");
        sFMarqueeUtil.setupContainerStyle(marqueeContainer, bgColorView, z10);
        ConstraintLayout marqueeContainer2 = this.viewBinding.marqueeContainer;
        Intrinsics.checkNotNullExpressionValue(marqueeContainer2, "marqueeContainer");
        RecyclerView marqueeRecyclerView = this.viewBinding.marqueeRecyclerView;
        Intrinsics.checkNotNullExpressionValue(marqueeRecyclerView, "marqueeRecyclerView");
        ImageView bgImage = this.viewBinding.bgImage;
        Intrinsics.checkNotNullExpressionValue(bgImage, "bgImage");
        sFMarqueeUtil.setupClipping(marqueeContainer2, marqueeRecyclerView, bgImage, z10);
        ImageView bgImage2 = this.viewBinding.bgImage;
        Intrinsics.checkNotNullExpressionValue(bgImage2, "bgImage");
        android.view.View bgColorView2 = this.viewBinding.bgColorView;
        Intrinsics.checkNotNullExpressionValue(bgColorView2, "bgColorView");
        Context context = this.viewBinding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        sFMarqueeUtil.setupBackground(bgImage2, bgColorView2, view, context, this.customAction, z10);
        setCustomForeground(this.viewBinding.touchOverlay, z10 ? p497q7.LNd998w.osx7Pl0E(0) : p497q7.LNd998w.osx7Pl0E(16));
        updateTouchOverlayAccessibility(view, z11);
        RecyclerView marqueeRecyclerView2 = this.viewBinding.marqueeRecyclerView;
        Intrinsics.checkNotNullExpressionValue(marqueeRecyclerView2, "marqueeRecyclerView");
        marqueeRecyclerView2.setItemAnimator(null);
        SFMarqueeAdapter sFMarqueeAdapter = this.marqueeAdapter;
        MetaLayout metaLayout = view.getmMetaLayout();
        sFMarqueeAdapter.setBinding(view, metaLayout != null ? metaLayout.getTitleTextColor() : null, this.customAction);
        this.marqueeAdapter.setUseInfiniteScroll(false);
        this.marqueeAdapter.setTrailingSeparator(false);
        this.marqueeAdapter.submitList(list);
        SFMarqueeAdapter sFMarqueeAdapter2 = this.marqueeAdapter;
        resetRecyclerViewToWrapContent(marqueeRecyclerView2);
        disableUserScrolling(marqueeRecyclerView2);
        if (!z11) {
            setupTouchHandling();
        }
        marqueeRecyclerView2.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC28021(marqueeRecyclerView2, sFMarqueeAdapter2, view, list, z11));
    }

    private final void setupTouchHandling() {
        final long longPressTimeout = ViewConfiguration.getLongPressTimeout();
        this.viewBinding.touchOverlay.setOnTouchListener(new android.view.View.OnTouchListener() { // from class: net.one97.storefront.view.viewholder.Ncz6mJ
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(android.view.View view, MotionEvent motionEvent) {
                return SFMarqueeVH.setupTouchHandling$lambda$15(this.njNibPNp, longPressTimeout, view, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setupTouchHandling$lambda$15(final SFMarqueeVH sFMarqueeVH, long j10, android.view.View view, MotionEvent motionEvent) {
        motionEvent.getAction();
        int action = motionEvent.getAction();
        if (action == 0) {
            sFMarqueeVH.isLongPressActive = false;
            view.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
            view.setPressed(true);
            Runnable runnable = new Runnable() { // from class: net.one97.storefront.view.viewholder.CkUmZ9
                @Override // java.lang.Runnable
                public final void run() {
                    SFMarqueeVH.setupTouchHandling$lambda$15$lambda$10(this.njNibPNp);
                }
            };
            sFMarqueeVH.longPressRunnable = runnable;
            sFMarqueeVH.handler.postDelayed(runnable, j10);
            return true;
        }
        if (action == 1) {
            Runnable runnable2 = sFMarqueeVH.longPressRunnable;
            if (runnable2 != null) {
                sFMarqueeVH.handler.removeCallbacks(runnable2);
            }
            view.setPressed(false);
            if (sFMarqueeVH.isLongPressActive) {
                SFMarqueeAnimator sFMarqueeAnimator = sFMarqueeVH.animator;
                if (sFMarqueeAnimator != null) {
                    sFMarqueeAnimator.resume();
                }
                sFMarqueeVH.isLongPressActive = false;
            } else {
                sFMarqueeVH.handleClick();
            }
            return true;
        }
        if (action != 2) {
            if (action != 3) {
                return false;
            }
            Runnable runnable3 = sFMarqueeVH.longPressRunnable;
            if (runnable3 != null) {
                sFMarqueeVH.handler.removeCallbacks(runnable3);
            }
            view.setPressed(false);
            if (sFMarqueeVH.isLongPressActive) {
                SFMarqueeAnimator sFMarqueeAnimator2 = sFMarqueeVH.animator;
                if (sFMarqueeAnimator2 != null) {
                    sFMarqueeAnimator2.resume();
                }
                sFMarqueeVH.isLongPressActive = false;
            }
            return true;
        }
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        if (x10 < 0.0f || x10 > view.getWidth() || y10 < 0.0f || y10 > view.getHeight()) {
            Runnable runnable4 = sFMarqueeVH.longPressRunnable;
            if (runnable4 != null) {
                sFMarqueeVH.handler.removeCallbacks(runnable4);
            }
            view.setPressed(false);
            if (sFMarqueeVH.isLongPressActive) {
                SFMarqueeAnimator sFMarqueeAnimator3 = sFMarqueeVH.animator;
                if (sFMarqueeAnimator3 != null) {
                    sFMarqueeAnimator3.resume();
                }
                sFMarqueeVH.isLongPressActive = false;
            }
        } else {
            view.drawableHotspotChanged(x10, y10);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupTouchHandling$lambda$15$lambda$10(SFMarqueeVH sFMarqueeVH) {
        sFMarqueeVH.isLongPressActive = true;
        SFMarqueeAnimator sFMarqueeAnimator = sFMarqueeVH.animator;
        if (sFMarqueeAnimator != null) {
            sFMarqueeAnimator.pause();
        }
    }

    private final void startMarqueeAnimation() {
        String str;
        List<Item> list;
        Item item;
        SFJsonObject propertiesMap;
        List<Item> listEmptyList;
        View view = this.currentView;
        int intOrDefault = 0;
        if (view != null && view.isCacheResponse()) {
            RecyclerView marqueeRecyclerView = this.viewBinding.marqueeRecyclerView;
            Intrinsics.checkNotNullExpressionValue(marqueeRecyclerView, "marqueeRecyclerView");
            resetRecyclerViewToWrapContent(marqueeRecyclerView);
            this.marqueeAdapter.setUseInfiniteScroll(false);
            this.marqueeAdapter.setTrailingSeparator(false);
            View view2 = this.currentView;
            if (view2 == null || (listEmptyList = view2.mItems) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            fireInitialImpressions(listEmptyList);
            return;
        }
        SFMarqueeAnimator sFMarqueeAnimator = this.animator;
        if (sFMarqueeAnimator == null || sFMarqueeAnimator == null || !sFMarqueeAnimator.isAnimating()) {
            View view3 = this.currentView;
            if (view3 != null && (propertiesMap = view3.getPropertiesMap()) != null) {
                intOrDefault = propertiesMap.getIntOrDefault("loop_count", 0);
            }
            int completedLoops = getCompletedLoops();
            if (intOrDefault <= 0 || intOrDefault - completedLoops > 0) {
                RecyclerView marqueeRecyclerView2 = this.viewBinding.marqueeRecyclerView;
                Intrinsics.checkNotNullExpressionValue(marqueeRecyclerView2, "marqueeRecyclerView");
                this.animator = new SFMarqueeAnimator(marqueeRecyclerView2, this);
                View view4 = this.currentView;
                if (view4 == null || (list = view4.mItems) == null || (item = (Item) CollectionsKt.firstOrNull((List) list)) == null || (str = item.getmId()) == null) {
                    str = "";
                }
                attachLoopDetectionListener(marqueeRecyclerView2, str);
                SFMarqueeAnimator sFMarqueeAnimator2 = this.animator;
                if (sFMarqueeAnimator2 != null) {
                    sFMarqueeAnimator2.startAnimation(intOrDefault, completedLoops);
                }
            }
        }
    }

    private final void updateTouchOverlayAccessibility(View view, boolean animationDisabled) {
        Item item;
        String label = null;
        if (animationDisabled) {
            this.viewBinding.touchOverlay.setImportantForAccessibility(2);
            this.viewBinding.touchOverlay.setContentDescription(null);
            return;
        }
        this.viewBinding.touchOverlay.setImportantForAccessibility(1);
        Accessibility accessibility = view.getAccessibility();
        String accessibilityLabel = accessibility != null ? accessibility.getAccessibilityLabel() : null;
        android.view.View view2 = this.viewBinding.touchOverlay;
        if (accessibilityLabel == null || StringsKt.isBlank(accessibilityLabel)) {
            ViewTab viewTab = view.getViewTab();
            String label2 = viewTab != null ? viewTab.getLabel() : null;
            if (label2 == null || StringsKt.isBlank(label2)) {
                String title = view.getTitle();
                if (title == null || StringsKt.isBlank(title)) {
                    List<Item> list = view.mItems;
                    if (list != null && (item = (Item) CollectionsKt.firstOrNull((List) list)) != null) {
                        label = item.getmName();
                    }
                } else {
                    accessibilityLabel = view.getTitle();
                }
            } else {
                ViewTab viewTab2 = view.getViewTab();
                if (viewTab2 != null) {
                    label = viewTab2.getLabel();
                }
            }
            accessibilityLabel = label;
        }
        view2.setContentDescription(accessibilityLabel);
        this.viewBinding.marqueeRecyclerView.setImportantForAccessibility(2);
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.doBinding(view);
        cleanupAnimation();
        this.currentView = view;
        if (getIsLifecyclePaused()) {
            return;
        }
        setupMarquee(view);
    }

    @Override // net.one97.storefront.utils.MarqueeScrollListener
    public void onAnimationStopped(int completedLoops) {
        List<Item> listEmptyList;
        setCompletedLoops(completedLoops);
        RecyclerView marqueeRecyclerView = this.viewBinding.marqueeRecyclerView;
        Intrinsics.checkNotNullExpressionValue(marqueeRecyclerView, "marqueeRecyclerView");
        this.marqueeAdapter.setTrailingSeparator(false);
        resetRecyclerViewToWrapContent(marqueeRecyclerView);
        View view = this.currentView;
        if (view == null || (listEmptyList = view.mItems) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        fireInitialImpressions(listEmptyList);
    }

    @Override // net.one97.storefront.utils.MarqueeScrollListener
    public void onLoopCompleted(int currentLoop) {
        setCompletedLoops(currentLoop);
    }

    @Override // net.one97.storefront.utils.MarqueeScrollListener
    public void onScrollPositionChanged(int scrollX, int viewportWidth) {
        List<Item> list;
        int i10;
        View view = this.currentView;
        if (view == null || (list = view.mItems) == null) {
            return;
        }
        SFMarqueeAdapter sFMarqueeAdapter = this.marqueeAdapter;
        int singleSetSize = sFMarqueeAdapter.getSingleSetSize();
        int originalItemCount = sFMarqueeAdapter.getOriginalItemCount();
        if (list.isEmpty() || originalItemCount == 0 || singleSetSize == 0) {
            return;
        }
        RecyclerView.VI3TfJlk layoutManager = this.viewBinding.marqueeRecyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        if (iFindFirstVisibleItemPosition < 0 || iFindLastVisibleItemPosition < 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Set<Integer> impressedItemIndicesSet = getImpressedItemIndicesSet();
        if (iFindFirstVisibleItemPosition <= iFindLastVisibleItemPosition) {
            while (true) {
                if (sFMarqueeAdapter.getItemViewType(iFindFirstVisibleItemPosition) == 0 && (i10 = (iFindFirstVisibleItemPosition % singleSetSize) / 2) >= 0 && i10 < originalItemCount) {
                    arrayList.add(Integer.valueOf(i10));
                    if (!impressedItemIndicesSet.contains(Integer.valueOf(i10))) {
                        impressedItemIndicesSet.add(Integer.valueOf(i10));
                        Item item = (Item) CollectionsKt.getOrNull(list, i10);
                        if (item != null) {
                            item.setItemListSize(list.size());
                            handleGAImpression(item, i10);
                            item.getmName();
                        }
                    }
                }
                if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
                    break;
                } else {
                    iFindFirstVisibleItemPosition++;
                }
            }
        }
        if (Intrinsics.areEqual(CollectionsKt.distinct(arrayList), getCurrentlyVisibleItems())) {
            return;
        }
        setCurrentlyVisibleItems(CollectionsKt.distinct(arrayList));
    }
}
