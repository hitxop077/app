package net.one97.storefront.widgets.component.tooltip;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.storefront.R;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.ViewUtils;
import net.one97.storefront.databinding.TooltipPopupWindowBinding;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.ExcludeFromJacocoGeneratedReport;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.Utils;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@ExcludeFromJacocoGeneratedReport
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0017\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u001d\u001a\u00020\u001eH\u0002J\u0010\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0015H\u0002J*\u00104\u001a\u00020\u001e2\f\u00105\u001a\b\u0012\u0004\u0012\u000207062\b\u00108\u001a\u0004\u0018\u00010\u00072\b\u00109\u001a\u0004\u0018\u00010\u0007H\u0002JH\u0010:\u001a\u00020\u001e2\b\u0010;\u001a\u0004\u0018\u00010\u000f2\f\u00105\u001a\b\u0012\u0004\u0012\u000207062\b\u00108\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u00072\b\b\u0002\u0010<\u001a\u00020\u00112\b\b\u0002\u0010=\u001a\u00020\u0011H\u0002J:\u0010>\u001a\u00020\u001e2\b\u0010;\u001a\u0004\u0018\u00010\u000f2\u0006\u0010?\u001a\u00020\u00112\u0006\u0010@\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010<\u001a\u00020\u00112\u0006\u0010=\u001a\u00020\u0011H\u0002J \u0010A\u001a\u00020\u00152\u0006\u0010B\u001a\u00020\u00112\u0006\u0010C\u001a\u00020\u00112\u0006\u0010D\u001a\u00020\u0011H\u0002J0\u0010E\u001a\u00020\u001e2\b\u0010;\u001a\u0004\u0018\u00010\u000f2\f\u00105\u001a\b\u0012\u0004\u0012\u000207062\b\u00108\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0016\u001a\u00020\u0007J\u0016\u0010F\u001a\u00020\u001e2\f\u00105\u001a\b\u0012\u0004\u0012\u00020706H\u0002JT\u0010G\u001a\u00020\u001e2\b\u0010;\u001a\u0004\u0018\u00010\u000f2\f\u00105\u001a\b\u0012\u0004\u0012\u000207062\u0006\u0010<\u001a\u00020\u00112\u0006\u0010=\u001a\u00020\u00112\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u001e0I2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u001e0I2\b\u00108\u001a\u0004\u0018\u00010\u0007J\u0018\u0010K\u001a\u0004\u0018\u00010\u00072\f\u0010L\u001a\b\u0012\u0004\u0012\u00020706H\u0002J\u001e\u0010M\u001a\u00020\u001e2\f\u00105\u001a\b\u0012\u0004\u0012\u000207062\u0006\u0010N\u001a\u00020OH\u0002J&\u0010P\u001a\u00020\u001e2\u0006\u0010N\u001a\u00020O2\u0006\u0010Q\u001a\u00020R2\f\u00105\u001a\b\u0012\u0004\u0012\u00020706H\u0002J&\u0010S\u001a\u00020\u001e2\u0006\u0010N\u001a\u00020O2\u0006\u0010Q\u001a\u00020R2\f\u00105\u001a\b\u0012\u0004\u0012\u00020706H\u0002J\u001a\u0010T\u001a\u00020\u001e2\b\u0010U\u001a\u0004\u0018\u00010\u00072\u0006\u0010V\u001a\u000207H\u0002J\u0018\u0010W\u001a\u00020X2\u0006\u0010Y\u001a\u00020X2\u0006\u0010Z\u001a\u00020XH\u0002J\u0010\u0010[\u001a\u00020\\2\u0006\u0010]\u001a\u00020\u0011H\u0002J*\u0010^\u001a\u00020\u001e2\u0006\u0010_\u001a\u00020\u00072\u0006\u0010`\u001a\u00020\u00072\u0006\u0010a\u001a\u00020\u00072\b\u0010V\u001a\u0004\u0018\u000107H\u0002JL\u0010b\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020d\u0018\u00010cj\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020d\u0018\u0001`e2\u0006\u0010f\u001a\u00020\u00072\u0006\u0010g\u001a\u00020\u00072\b\u0010h\u001a\u0004\u0018\u00010\u00072\b\u0010V\u001a\u0004\u0018\u000107H\u0014J\u0010\u0010i\u001a\u00020\u00152\u0006\u0010j\u001a\u00020kH\u0002J\u0018\u0010l\u001a\u00020\"2\u0006\u0010m\u001a\u00020X2\u0006\u0010n\u001a\u00020XH\u0002J8\u0010o\u001a\u00020\u001e2\u0006\u0010p\u001a\u00020X2\u0006\u0010q\u001a\u00020X2\u0006\u0010r\u001a\u00020X2\u0006\u0010s\u001a\u00020X2\u0006\u0010m\u001a\u00020X2\u0006\u0010n\u001a\u00020XH\u0002J\u0018\u0010t\u001a\u00020\u001e2\u0006\u0010u\u001a\u00020\u00072\u0006\u0010v\u001a\u00020\u0007H\u0002J\b\u0010w\u001a\u00020\u001eH\u0016J\u0006\u0010x\u001a\u00020\u001eJ0\u0010y\u001a\u00020\u001e2\u0006\u0010Y\u001a\u00020\u00112\u0006\u0010z\u001a\u00020\u00112\u0006\u0010{\u001a\u00020\u00112\u0006\u0010|\u001a\u00020\u00112\u0006\u0010}\u001a\u00020\u0015H\u0016J\u0012\u0010~\u001a\u00020\u00152\b\u0010\u007f\u001a\u0004\u0018\u00010\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0012R\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0012R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0017\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010!\u001a\u0004\u0018\u00010\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0010\u0010'\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010(\u001a\u0004\u0018\u00010)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0018\u0010.\u001a\n /*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u00100R\u000e\u00101\u001a\u000202X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000202X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0080\u0001"}, d2 = {"Lnet/one97/storefront/widgets/component/tooltip/SFPopupWindow;", "Landroid/widget/PopupWindow;", "binding", "Lnet/one97/storefront/databinding/TooltipPopupWindowBinding;", "activity", "Landroid/app/Activity;", "storefrontUIType", "", "<init>", "(Lnet/one97/storefront/databinding/TooltipPopupWindowBinding;Landroid/app/Activity;Ljava/lang/String;)V", "getActivity", "()Landroid/app/Activity;", "getStorefrontUIType", "()Ljava/lang/String;", "anchorView", "Landroid/view/View;", "anchorDecorX", "", "Ljava/lang/Integer;", "anchorDecorY", "initializeOnce", "", "tooltipType", "overlayView", "Lnet/one97/storefront/widgets/component/tooltip/OverlayView;", "getOverlayView", "()Lnet/one97/storefront/widgets/component/tooltip/OverlayView;", "overlayView$delegate", "Lkotlin/Lazy;", "setUpHighLightView", "", "setOverlayVisibility", "visibility", "dismissAnimation", "Landroid/view/animation/AnimationSet;", "getDismissAnimation", "()Landroid/view/animation/AnimationSet;", "setDismissAnimation", "(Landroid/view/animation/AnimationSet;)V", "toolTipId", "adapter", "Lnet/one97/storefront/widgets/component/tooltip/TooltipRVAdapter;", "getAdapter", "()Lnet/one97/storefront/widgets/component/tooltip/TooltipRVAdapter;", "setAdapter", "(Lnet/one97/storefront/widgets/component/tooltip/TooltipRVAdapter;)V", RkpDetection.RKP_TAG, "kotlin.jvm.PlatformType", "Ljava/lang/String;", "fadeInAnimationDuration", "", "scaleAnimationDuration", "setupRecyclerView", "tooltips", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "id", "secondItemName", "showAsDropDown", "anchor", "currentIndex", "totalCount", "displayTooltip", "anchorX", "isAbove", "setPopupMarginsIfRequired", "leftMargin", "rightMargin", "leftRightMarginToApply", "showAsDropDownForAuto", "setCTATextForAuto", "showAsDropDownForWalkThrough", "onNextClicked", "Lkotlin/Function0;", "onSkipClicked", "getSwappedItemName", "list", "handlePreviousAndNextArrow", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "prevArrowClick", "layoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "nextArrowClick", "setTooltipBgColor", "bgColor", TooltipItemAddressModel.TYPE_ITEM, "getTipXCoordinate", "", "x", "rightMarginX", "getDotIndicator", "Lnet/one97/storefront/widgets/component/tooltip/TooltipDotsIndicatorDecoration;", "activeColor", "sendCustomClickEvent", "action", "category", "label", "getEventMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "eventAction", TxnTagBottomSheetV3.EVENT_CATEGORY, "eventLabel", "isAccessibilityOn", "context", "Landroid/content/Context;", "createPopupAnimation", "pivotX", "pivotY", "createDismissAnimation", "fromX", "toX", "fromY", "toY", "loge", Item.KEY_TAG, "msg", "dismiss", "dismissHighlightOverlay", p497q7.SFMiYa.PARAM_TYPE_UPDATE, "y", p497q7.SFMiYa.WIDTH, "height", "force", "isHighlightPaddingNotRequired", "parentType", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class SFPopupWindow extends PopupWindow {
    public static final int $stable = 8;
    private final String TAG;
    private final Activity activity;
    private TooltipRVAdapter adapter;
    private Integer anchorDecorX;
    private Integer anchorDecorY;
    private View anchorView;
    private final TooltipPopupWindowBinding binding;
    private AnimationSet dismissAnimation;
    private final long fadeInAnimationDuration;
    private boolean initializeOnce;

    /* JADX INFO: renamed from: overlayView$delegate, reason: from kotlin metadata */
    private final Lazy overlayView;
    private final long scaleAnimationDuration;
    private final String storefrontUIType;
    private String toolTipId;
    private String tooltipType;

    /* JADX INFO: renamed from: net.one97.storefront.widgets.component.tooltip.SFPopupWindow$handlePreviousAndNextArrow$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @ExcludeFromJacocoGeneratedReport
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\u000b\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"net/one97/storefront/widgets/component/tooltip/SFPopupWindow$handlePreviousAndNextArrow$1", "Landroidx/recyclerview/widget/RecyclerView$AXWzg4r;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "newState", "", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 extends RecyclerView.AXWzg4r {
        final /* synthetic */ LinearLayoutManager $layoutManager;
        final /* synthetic */ Drawable $nextArrowDrawable;
        final /* synthetic */ List<Item> $tooltips;
        final /* synthetic */ SFPopupWindow this$0;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(LinearLayoutManager linearLayoutManager, SFPopupWindow sFPopupWindow, List<? extends Item> list, Drawable drawable) {
            this.$layoutManager = linearLayoutManager;
            this.this$0 = sFPopupWindow;
            this.$tooltips = list;
            this.$nextArrowDrawable = drawable;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
        public void onScrollStateChanged(final RecyclerView recyclerView, int newState) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, newState);
            if (newState == 0) {
                int iFindFirstVisibleItemPosition = this.$layoutManager.findFirstVisibleItemPosition();
                if (iFindFirstVisibleItemPosition == 0) {
                    this.this$0.binding.prevArrow.setVisibility(8);
                } else {
                    this.this$0.binding.prevArrow.setVisibility(0);
                }
                TooltipRVAdapter adapter = this.this$0.getAdapter();
                if (adapter != null) {
                    adapter.fireTooltipGA(iFindFirstVisibleItemPosition, this.$tooltips, this.this$0.toolTipId);
                }
                if (iFindFirstVisibleItemPosition == this.$tooltips.size() - 1) {
                    this.this$0.binding.prevArrow.setVisibility(8);
                    this.this$0.binding.nextArrow.setImageDrawable(this.this$0.binding.prevArrow.getDrawable());
                    this.this$0.binding.nextArrow.setContentDescription(this.this$0.binding.getRoot().getContext().getString(R.string.sf_tooltip_previous));
                    SFBaseImageView sFBaseImageView = this.this$0.binding.nextArrow;
                    final SFPopupWindow sFPopupWindow = this.this$0;
                    final LinearLayoutManager linearLayoutManager = this.$layoutManager;
                    final List<Item> list = this.$tooltips;
                    sFBaseImageView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.widgets.component.tooltip.JQAVH
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            SFPopupWindow.access$prevArrowClick(sFPopupWindow, recyclerView, linearLayoutManager, list);
                        }
                    });
                    return;
                }
                this.this$0.binding.nextArrow.setImageDrawable(this.$nextArrowDrawable);
                this.this$0.binding.nextArrow.setVisibility(0);
                this.this$0.binding.nextArrow.setContentDescription(this.this$0.binding.getRoot().getContext().getString(R.string.sf_tooltip_next));
                SFBaseImageView sFBaseImageView2 = this.this$0.binding.nextArrow;
                final SFPopupWindow sFPopupWindow2 = this.this$0;
                final LinearLayoutManager linearLayoutManager2 = this.$layoutManager;
                final List<Item> list2 = this.$tooltips;
                sFBaseImageView2.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.widgets.component.tooltip.Lx1jI
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SFPopupWindow.access$nextArrowClick(sFPopupWindow2, recyclerView, linearLayoutManager2, list2);
                    }
                });
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFPopupWindow(TooltipPopupWindowBinding binding, Activity activity, String storefrontUIType) {
        super(binding.getRoot(), -2, -2);
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(storefrontUIType, "storefrontUIType");
        this.binding = binding;
        this.activity = activity;
        this.storefrontUIType = storefrontUIType;
        this.initializeOnce = true;
        this.overlayView = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.widgets.component.tooltip.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SFPopupWindow.overlayView_delegate$lambda$1(this.njNibPNp);
            }
        });
        this.toolTipId = "";
        this.TAG = SFPopupWindow.class.getSimpleName();
        this.fadeInAnimationDuration = 400L;
        this.scaleAnimationDuration = 200L;
    }

    public static final /* synthetic */ void access$nextArrowClick(SFPopupWindow sFPopupWindow, RecyclerView recyclerView, LinearLayoutManager linearLayoutManager, List list) {
        sFPopupWindow.nextArrowClick(recyclerView, linearLayoutManager, list);
    }

    public static final /* synthetic */ void access$prevArrowClick(SFPopupWindow sFPopupWindow, RecyclerView recyclerView, LinearLayoutManager linearLayoutManager, List list) {
        sFPopupWindow.prevArrowClick(recyclerView, linearLayoutManager, list);
    }

    private final void createDismissAnimation(float fromX, float toX, float fromY, float toY, float pivotX, float pivotY) {
        long j10 = this.scaleAnimationDuration;
        AnimationSet animationSet = new AnimationSet(true);
        ScaleAnimation scaleAnimation = new ScaleAnimation(fromX, toX, fromY, toY, pivotX, pivotY);
        scaleAnimation.setDuration(j10);
        animationSet.addAnimation(new AlphaAnimation(1.0f, 0.0f));
        animationSet.addAnimation(scaleAnimation);
        animationSet.setDuration(this.fadeInAnimationDuration);
        this.dismissAnimation = animationSet;
    }

    private final AnimationSet createPopupAnimation(float pivotX, float pivotY) {
        long j10 = this.scaleAnimationDuration;
        AnimationSet animationSet = new AnimationSet(true);
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, pivotX, pivotY);
        scaleAnimation.setDuration(j10);
        animationSet.addAnimation(new AlphaAnimation(0.0f, 1.0f));
        animationSet.addAnimation(scaleAnimation);
        animationSet.setDuration(this.fadeInAnimationDuration);
        createDismissAnimation(1.0f, 0.0f, 1.0f, 0.0f, pivotX, pivotY);
        return animationSet;
    }

    private final void displayTooltip(final View anchor, final int anchorX, final boolean isAbove, final String tooltipType, int currentIndex, int totalCount) {
        Context context = this.binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (isAccessibilityOn(context)) {
            setFocusable(true);
            update();
            getContentView().setFocusable(true);
            String string = this.binding.getRoot().getContext().getString(R.string.sf_tooltip_user_education_opened);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (Intrinsics.areEqual(tooltipType, "walkthrough")) {
                string = currentIndex + "/" + totalCount + " " + string;
            }
            getContentView().setContentDescription(string);
            getContentView().requestFocus();
        }
        this.binding.getRoot().measure(0, 0);
        getContentView().setVisibility(4);
        this.binding.getRoot().post(new Runnable() { // from class: net.one97.storefront.widgets.component.tooltip.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                SFPopupWindow.displayTooltip$lambda$5(this.njNibPNp, anchorX, anchor, isAbove, tooltipType);
            }
        });
        String TAG = this.TAG;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        loge(TAG, "displayTooltip() , isAbove = " + isAbove);
        if (isAbove) {
            showAsDropDown(anchor, 0, -((anchor != null ? anchor.getMeasuredHeight() : 0) + this.binding.getRoot().getMeasuredHeight()));
        } else {
            super.showAsDropDown(anchor, 0, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayTooltip$lambda$5(SFPopupWindow sFPopupWindow, int i10, View view, boolean z10, String str) {
        int[] iArr = new int[2];
        sFPopupWindow.binding.getRoot().getLocationOnScreen(iArr);
        Point point = new Point(iArr[0], iArr[1]);
        int iConvertDpToPixel = ViewUtils.convertDpToPixel(24.0f, sFPopupWindow.binding.getRoot().getContext()) / 2;
        int width = Resources.getSystem().getDisplayMetrics().widthPixels - (iArr[0] + sFPopupWindow.binding.content.getWidth());
        int i11 = iArr[0];
        int iConvertDpToPixel2 = ViewUtils.convertDpToPixel(12.0f, sFPopupWindow.binding.getRoot().getContext());
        if (!sFPopupWindow.setPopupMarginsIfRequired(i11, width, iConvertDpToPixel2)) {
            iConvertDpToPixel2 = 0;
        }
        float f10 = i10;
        float width2 = (f10 - point.x) + ((view != null ? view.getWidth() : 0) / 2);
        float f11 = iConvertDpToPixel;
        float f12 = iConvertDpToPixel2;
        float f13 = (width2 - f11) + f12;
        float width3 = Resources.getSystem().getDisplayMetrics().widthPixels - (((f10 + f11) + f12) + ((view != null ? view.getWidth() : 0) / 2));
        sFPopupWindow.loge("SFPopupWindow", "displayTooltip() rightMarginX = " + width3);
        if (z10) {
            sFPopupWindow.binding.bottomArrow.setX(sFPopupWindow.getTipXCoordinate(f13, width3));
            sFPopupWindow.binding.topArrow.setVisibility(8);
            sFPopupWindow.binding.bottomArrow.setVisibility(0);
            sFPopupWindow.getContentView().startAnimation(sFPopupWindow.createPopupAnimation(sFPopupWindow.binding.bottomArrow.getX() + (sFPopupWindow.binding.bottomArrow.getWidth() / 2), sFPopupWindow.binding.bottomArrow.getPivotY() + sFPopupWindow.binding.getRoot().getMeasuredHeight()));
            sFPopupWindow.getContentView().setVisibility(0);
            if (Intrinsics.areEqual(str, "highlight")) {
                sFPopupWindow.setOverlayVisibility(true);
                return;
            }
            return;
        }
        sFPopupWindow.binding.topArrow.setX(sFPopupWindow.getTipXCoordinate(f13, width3));
        sFPopupWindow.binding.bottomArrow.setVisibility(8);
        sFPopupWindow.binding.topArrow.setVisibility(0);
        float x10 = sFPopupWindow.binding.topArrow.getX() + (sFPopupWindow.binding.topArrow.getWidth() / 2);
        SFBaseImageView sFBaseImageView = sFPopupWindow.binding.topArrow;
        sFPopupWindow.getContentView().startAnimation(sFPopupWindow.createPopupAnimation(x10, sFBaseImageView != null ? sFBaseImageView.getPivotY() : 0.0f));
        sFPopupWindow.getContentView().setVisibility(0);
        if (Intrinsics.areEqual(str, "highlight")) {
            sFPopupWindow.setOverlayVisibility(true);
        }
    }

    private final TooltipDotsIndicatorDecoration getDotIndicator(int activeColor) {
        int dimensionPixelSize = this.binding.getRoot().getContext().getResources().getDimensionPixelSize(R.dimen.dimen_4dp);
        return new TooltipDotsIndicatorDecoration(dimensionPixelSize, dimensionPixelSize * 4, 0, fc6oya3h.RFQ3AA8.eLbhX59K(this.binding.getRoot().getContext(), R.color.filter_gray_color), activeColor);
    }

    private final OverlayView getOverlayView() {
        return (OverlayView) this.overlayView.getValue();
    }

    private final String getSwappedItemName(List<? extends Item> list) {
        String str;
        int i10 = 0;
        String str2 = "";
        int i11 = -1;
        int length = 0;
        for (Item item : list) {
            int i12 = i10 + 1;
            if (item.getmName() != null && length < item.getmName().length()) {
                length = item.getmName().length();
                str2 = item.getmName();
                i11 = i10;
            }
            i10 = i12;
        }
        if (i11 > 1) {
            str = list.get(1).getmName();
            list.get(1).setmName(str2);
        } else {
            str = null;
        }
        String TAG = this.TAG;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        loge(TAG, "maxLength " + length + " , swapped string " + str + ", maxIndex " + i11 + " ,  " + ((Object) str2));
        return str;
    }

    private final float getTipXCoordinate(float x10, float rightMarginX) {
        float fDp2px = Utils.dp2px(16.0f);
        if (rightMarginX < fDp2px) {
            float f10 = x10 - (fDp2px - rightMarginX);
            loge("SFPopupWindow", "getTipXCoordinate() rightMarginX is less than 16f , returning " + x10 + " - ( " + fDp2px + " - " + rightMarginX + ") , " + f10);
            return f10;
        }
        if (x10 < fDp2px) {
            loge("SFPopupWindow", "getTipXCoordinate() x is less than 16f");
            return fDp2px;
        }
        if (this.binding.content.getWidth() - x10 >= fDp2px) {
            loge("SFPopupWindow", "getTipXCoordinate() returning " + x10);
            return x10;
        }
        loge("SFPopupWindow", "getTipXCoordinate() " + (this.binding.content.getWidth() - x10) + " is less than 16f");
        return (this.binding.content.getWidth() - x10) - fDp2px;
    }

    private final void handlePreviousAndNextArrow(final List<? extends Item> tooltips, final RecyclerView recyclerView) {
        if (tooltips.size() <= 1) {
            this.binding.prevArrow.setVisibility(8);
            this.binding.nextArrow.setVisibility(8);
        } else {
            this.binding.nextArrow.setVisibility(0);
        }
        RecyclerView.VI3TfJlk layoutManager = recyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        final LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        recyclerView.addOnScrollListener(new AnonymousClass1(linearLayoutManager, this, tooltips, this.binding.nextArrow.getDrawable()));
        this.binding.nextArrow.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.widgets.component.tooltip.W7Cnq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.nextArrowClick(recyclerView, linearLayoutManager, tooltips);
            }
        });
        this.binding.prevArrow.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.widgets.component.tooltip.GU39Hcg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.prevArrowClick(recyclerView, linearLayoutManager, tooltips);
            }
        });
    }

    private final boolean isAccessibilityOn(Context context) {
        Object systemService = context.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        return accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled();
    }

    private final boolean isHighlightPaddingNotRequired(String parentType) {
        return Intrinsics.areEqual(parentType, "floating-nav");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void nextArrowClick(RecyclerView recyclerView, LinearLayoutManager layoutManager, List<? extends Item> tooltips) {
        if (layoutManager.findFirstVisibleItemPosition() < tooltips.size() - 1) {
            recyclerView.smoothScrollToPosition(layoutManager.findFirstVisibleItemPosition() + 1);
        }
        sendCustomClickEvent(SFConstants.RIGHT_ARROW_CLICKED, SFConstants.COACHMARK_NAVIGATION, SFConstants.COACHMARK_MULTI_SCREEN, tooltips.get(layoutManager.findFirstVisibleItemPosition()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OverlayView overlayView_delegate$lambda$1(SFPopupWindow sFPopupWindow) {
        Context context = sFPopupWindow.binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        OverlayView overlayView = new OverlayView(context);
        overlayView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return overlayView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void prevArrowClick(RecyclerView recyclerView, LinearLayoutManager layoutManager, List<? extends Item> tooltips) {
        if (layoutManager.findFirstVisibleItemPosition() > 0) {
            recyclerView.smoothScrollToPosition(layoutManager.findLastVisibleItemPosition() - 1);
        }
        sendCustomClickEvent(SFConstants.LEFT_ARROW_CLICKED, SFConstants.COACHMARK_NAVIGATION, SFConstants.COACHMARK_MULTI_SCREEN, tooltips.get(layoutManager.findFirstVisibleItemPosition()));
    }

    private final void sendCustomClickEvent(String action, String category, String label, Item item) {
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", getEventMap(action, category, label, item), SFArtifact.getInstance().getContext());
    }

    private final void setCTATextForAuto(final List<? extends Item> tooltips) {
        Item item;
        ItemCTA cta;
        String label;
        if (tooltips.size() == 1) {
            Item item2 = (Item) CollectionsKt.getOrNull(tooltips, 0);
            if ((item2 != null ? item2.getCta() : null) == null || (item = (Item) CollectionsKt.getOrNull(tooltips, 0)) == null || (cta = item.getCta()) == null || (label = cta.getLabel()) == null || label.length() <= 0) {
                return;
            }
            final ItemCTA cta2 = tooltips.get(0).getCta();
            CustomTooltipRecyclerView customTooltipRecyclerView = this.binding.tooltipRv;
            customTooltipRecyclerView.setPadding(customTooltipRecyclerView.getPaddingLeft(), this.binding.tooltipRv.getPaddingTop(), this.binding.tooltipRv.getPaddingRight(), p497q7.LNd998w.osx7Pl0E(48));
            this.binding.ctaTv.setVisibility(0);
            this.binding.ctaTv.setText(cta2.getLabel());
            String label2 = cta2.getLabel();
            String string = label2 != null ? StringsKt.trim((CharSequence) label2).toString() : null;
            if (string == null) {
                string = "";
            }
            if (string.length() == 0) {
                string = this.binding.getRoot().getContext().getString(R.string.sf_tooltip_cta_label_fallback);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            TooltipPopupWindowBinding tooltipPopupWindowBinding = this.binding;
            tooltipPopupWindowBinding.ctaTv.setContentDescription(tooltipPopupWindowBinding.getRoot().getContext().getString(R.string.sf_a11y_labeled_button, string));
            TextView textView = this.binding.ctaTv;
            String textColor = cta2.getTextColor();
            Context context = this.binding.getRoot().getContext();
            int i10 = R.color.white;
            textView.setTextColor(SFSColorUtils.getParsedColor(textColor, context, i10));
            Drawable background = this.binding.ctaTv.getBackground();
            GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
            if (gradientDrawable != null) {
                gradientDrawable.setColor(ColorStateList.valueOf(SFSColorUtils.getParsedColor(cta2.getBgColor(), this.binding.getRoot().getContext(), R.color.transparent)));
            }
            if (gradientDrawable != null) {
                gradientDrawable.setStroke(p497q7.LNd998w.osx7Pl0E(1), SFSColorUtils.getParsedColor(cta2.getBorderColor(), this.binding.getRoot().getContext(), i10));
            }
            if (gradientDrawable != null) {
                this.binding.ctaTv.setBackground(gradientDrawable);
            }
            this.binding.ctaTv.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.widgets.component.tooltip.HicDZW
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SFPopupWindow.setCTATextForAuto$lambda$11(cta2, this, tooltips, view);
                }
            });
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setCornerRadius(p497q7.LNd998w.osx7Pl0E(80));
            gradientDrawable2.setColor(fc6oya3h.RFQ3AA8.eLbhX59K(this.binding.getRoot().getContext(), R.color.gray_background_color));
            this.binding.ctaTv.setForeground(new RippleDrawable(ColorStateList.valueOf(fc6oya3h.RFQ3AA8.eLbhX59K(this.binding.getRoot().getContext(), R.color.color_DDE5ED)), null, gradientDrawable2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCTATextForAuto$lambda$11(ItemCTA itemCTA, SFPopupWindow sFPopupWindow, List list, View view) {
        Item item = new Item();
        item.setmUrl(itemCTA.getUrl());
        if (!TextUtils.isEmpty(itemCTA.getUrlType())) {
            item.setmUrlType(itemCTA.getUrlType());
        }
        SFArtifact.getInstance().getCommunicationListener().handleDeeplinkUrl(sFPopupWindow.binding.getRoot().getContext(), item);
        String label = itemCTA.getLabel();
        if (label != null) {
            String lowerCase = SFConstants.CTA_CLICKED.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            sFPopupWindow.sendCustomClickEvent(lowerCase, SFConstants.COACHMARK_CTA, label, (Item) CollectionsKt.getOrNull(list, 0));
        }
        sFPopupWindow.dismiss();
    }

    private final void setOverlayVisibility(boolean visibility) {
        getOverlayView().setVisibility(visibility ? 0 : 8);
    }

    private final boolean setPopupMarginsIfRequired(int leftMargin, int rightMargin, int leftRightMarginToApply) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (rightMargin == 0 || rightMargin < leftRightMarginToApply) {
            ViewGroup.LayoutParams layoutParams = this.binding.content.getLayoutParams();
            marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams == null) {
                return false;
            }
            marginLayoutParams.setMarginEnd(leftRightMarginToApply);
            this.binding.content.setLayoutParams(marginLayoutParams);
            String TAG = this.TAG;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            loge(TAG, "Right margin =" + rightMargin + " , is 0 or less than " + leftRightMarginToApply + " so applying");
            return true;
        }
        if (leftMargin != 0 && leftMargin >= leftRightMarginToApply) {
            return false;
        }
        ViewGroup.LayoutParams layoutParams2 = this.binding.content.getLayoutParams();
        marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (marginLayoutParams == null) {
            return false;
        }
        marginLayoutParams.setMarginStart(leftRightMarginToApply);
        this.binding.content.setLayoutParams(marginLayoutParams);
        String TAG2 = this.TAG;
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        loge(TAG2, "Right margin =" + rightMargin + " , is 0 or less than " + leftRightMarginToApply + " so applying");
        return true;
    }

    private final void setTooltipBgColor(String bgColor, Item item) {
        if (bgColor == null || bgColor.length() == 0 || !(this.binding.content.getBackground() instanceof GradientDrawable)) {
            Drawable background = this.binding.content.getBackground();
            Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            GradientDrawable gradientDrawable = (GradientDrawable) background;
            gradientDrawable.clearColorFilter();
            try {
                Context context = this.binding.getRoot().getContext();
                int i10 = R.color.color_27AE5F;
                gradientDrawable.setColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, i10));
                TooltipPopupWindowBinding tooltipPopupWindowBinding = this.binding;
                tooltipPopupWindowBinding.topArrow.setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(tooltipPopupWindowBinding.getRoot().getContext(), i10));
                TooltipPopupWindowBinding tooltipPopupWindowBinding2 = this.binding;
                tooltipPopupWindowBinding2.bottomArrow.setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(tooltipPopupWindowBinding2.getRoot().getContext(), i10));
                return;
            } catch (Exception e10) {
                String TAG = this.TAG;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                loge(TAG, "catch block" + e10.getMessage());
                return;
            }
        }
        Drawable background2 = this.binding.content.getBackground();
        Intrinsics.checkNotNull(background2, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        GradientDrawable gradientDrawable2 = (GradientDrawable) background2;
        gradientDrawable2.clearColorFilter();
        try {
            String TAG2 = this.TAG;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            Item.LayoutData layout = item.getLayout();
            loge(TAG2, "bgColor" + (layout != null ? layout.getBgColor() : null));
            Item.LayoutData layout2 = item.getLayout();
            String bgColor2 = layout2 != null ? layout2.getBgColor() : null;
            Context context2 = this.binding.getRoot().getContext();
            int i11 = R.color.color_27AE5F;
            gradientDrawable2.setColor(SFSColorUtils.getParsedColor(bgColor2, context2, i11));
            SFBaseImageView sFBaseImageView = this.binding.topArrow;
            Item.LayoutData layout3 = item.getLayout();
            sFBaseImageView.setColorFilter(SFSColorUtils.getParsedColor(layout3 != null ? layout3.getBgColor() : null, this.binding.getRoot().getContext(), i11));
            SFBaseImageView sFBaseImageView2 = this.binding.bottomArrow;
            Item.LayoutData layout4 = item.getLayout();
            sFBaseImageView2.setColorFilter(SFSColorUtils.getParsedColor(layout4 != null ? layout4.getBgColor() : null, this.binding.getRoot().getContext(), i11));
        } catch (Exception unused) {
            String TAG3 = this.TAG;
            Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
            Item.LayoutData layout5 = item.getLayout();
            loge(TAG3, "catch block" + (layout5 != null ? layout5.getBgColor() : null));
        }
    }

    private final void setUpHighLightView() {
        Window window;
        Activity activity = this.activity;
        if (activity == null) {
            Context context = this.binding.getRoot().getContext();
            activity = context instanceof Activity ? (Activity) context : null;
        }
        View decorView = (activity == null || (window = activity.getWindow()) == null) ? null : window.getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup != null) {
            viewGroup.addView(getOverlayView());
        }
        getOverlayView().setStoreFrontUiType(this.storefrontUIType);
        getOverlayView().setVisibility(8);
        getOverlayView().setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.widgets.component.tooltip.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.dismiss();
            }
        });
    }

    private final void setupRecyclerView(final List<? extends Item> tooltips, String id2, final String secondItemName) {
        this.binding.tooltipRv.setLayoutManager(new LinearLayoutManager(this.binding.getRoot().getContext(), 0, false));
        TooltipRVAdapter tooltipRVAdapter = new TooltipRVAdapter(tooltips, id2);
        this.adapter = tooltipRVAdapter;
        this.binding.tooltipRv.setAdapter(tooltipRVAdapter);
        if (tooltips.size() > 2 && secondItemName != null) {
            this.binding.tooltipRv.post(new Runnable() { // from class: net.one97.storefront.widgets.component.tooltip.XbU7b
                @Override // java.lang.Runnable
                public final void run() {
                    SFPopupWindow.setupRecyclerView$lambda$3(tooltips, secondItemName, this);
                }
            });
        }
        new androidx.recyclerview.widget.Jg4Z0Io9().attachToRecyclerView(this.binding.tooltipRv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupRecyclerView$lambda$3(List list, String str, SFPopupWindow sFPopupWindow) {
        ((Item) list.get(1)).setmName(str);
        RecyclerView.GU39Hcg adapter = sFPopupWindow.binding.tooltipRv.getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type net.one97.storefront.widgets.component.tooltip.TooltipRVAdapter");
        ((TooltipRVAdapter) adapter).notifyItemChanged(1);
    }

    private final void showAsDropDown(View anchor, List<? extends Item> tooltips, String id2, String tooltipType, int currentIndex, int totalCount) {
        String swappedItemName;
        Context context;
        Resources resources;
        this.toolTipId = id2;
        int[] iArr = new int[2];
        if (anchor != null) {
            anchor.getLocationOnScreen(iArr);
        }
        int i10 = iArr[0];
        int i11 = iArr[1];
        if (tooltips.size() > 2) {
            swappedItemName = getSwappedItemName(tooltips);
            String TAG = this.TAG;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            loge(TAG, "secondItemName " + swappedItemName);
        } else {
            swappedItemName = null;
        }
        if (Intrinsics.areEqual(tooltipType, "highlight")) {
            this.tooltipType = "highlight";
            this.anchorView = anchor;
            setUpHighLightView();
            if (anchor != null) {
                float fOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(6);
                float fOsx7Pl0E2 = p497q7.LNd998w.osx7Pl0E(6);
                if (isHighlightPaddingNotRequired(tooltips.get(0).getParentType())) {
                    String TAG2 = this.TAG;
                    Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                    loge(TAG2, "Floating Nav highlight , so padding is not required");
                    fOsx7Pl0E = 0.0f;
                    fOsx7Pl0E2 = 0.0f;
                }
                int i12 = iArr[0];
                getOverlayView().setHole(new RectF(i12 + fOsx7Pl0E, iArr[1], (i12 + anchor.getWidth()) - fOsx7Pl0E2, iArr[1] + anchor.getHeight()));
            }
        }
        setupRecyclerView(tooltips, id2, swappedItemName);
        DisplayMetrics displayMetrics = (anchor == null || (context = anchor.getContext()) == null || (resources = context.getResources()) == null) ? null : resources.getDisplayMetrics();
        Double dValueOf = displayMetrics != null ? Double.valueOf(((double) displayMetrics.heightPixels) * 0.5d) : null;
        Item.LayoutData layout = tooltips.get(0).getLayout();
        setTooltipBgColor(layout != null ? layout.getBgColor() : null, tooltips.get(0));
        double d10 = i11;
        Intrinsics.checkNotNull(dValueOf);
        if (d10 > dValueOf.doubleValue()) {
            displayTooltip(anchor, i10, true, tooltipType, currentIndex, totalCount);
        } else {
            displayTooltip(anchor, i10, false, tooltipType, currentIndex, totalCount);
        }
    }

    public static /* synthetic */ void showAsDropDown$default(SFPopupWindow sFPopupWindow, View view, List list, String str, String str2, int i10, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showAsDropDown");
        }
        if ((i12 & 8) != 0) {
            str2 = "auto";
        }
        sFPopupWindow.showAsDropDown(view, list, str, str2, (i12 & 16) != 0 ? 0 : i10, (i12 & 32) != 0 ? 0 : i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAsDropDownForWalkThrough$lambda$12(SFPopupWindow sFPopupWindow, Function0 function0, List list, View view) {
        sFPopupWindow.binding.next.setClickable(false);
        function0.invoke();
        sFPopupWindow.sendCustomClickEvent(SFConstants.NEXT_BUTTON_CLICKED, SFConstants.WALKTHROUGH_TIPS, "walkthrough", list != null ? (Item) CollectionsKt.getOrNull(list, 0) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAsDropDownForWalkThrough$lambda$13(SFPopupWindow sFPopupWindow, Function0 function0, List list, View view) {
        sFPopupWindow.binding.skip.setClickable(false);
        function0.invoke();
        sFPopupWindow.sendCustomClickEvent("skip_button_clicked", SFConstants.WALKTHROUGH_TIPS, "walkthrough", list != null ? (Item) CollectionsKt.getOrNull(list, 0) : null);
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        dismissHighlightOverlay();
        super.dismiss();
    }

    public final void dismissHighlightOverlay() {
        if (Intrinsics.areEqual(this.tooltipType, "highlight")) {
            String TAG = this.TAG;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            loge(TAG, "dismissHighlightOverlay called");
            setOverlayVisibility(false);
        }
    }

    public final Activity getActivity() {
        return this.activity;
    }

    public final TooltipRVAdapter getAdapter() {
        return this.adapter;
    }

    public final AnimationSet getDismissAnimation() {
        return this.dismissAnimation;
    }

    public HashMap<String, Object> getEventMap(String eventAction, String eventCategory, String eventLabel, Item item) {
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_action", eventAction);
        map.put("event_category", eventCategory);
        map.put(GAUtil.EVENT, "custom_event");
        String ctCampaignId = item != null ? item.getCtCampaignId() : null;
        if (ctCampaignId != null && ctCampaignId.length() != 0) {
            String ctCampaignId2 = item != null ? item.getCtCampaignId() : null;
            Intrinsics.checkNotNull(ctCampaignId2);
            map.put(GAUtil.CAMPAIGN_ID, ctCampaignId2);
        }
        String itemType = item != null ? item.getItemType() : null;
        if (itemType != null && itemType.length() != 0) {
            String itemType2 = item != null ? item.getItemType() : null;
            Intrinsics.checkNotNull(itemType2);
            map.put("item_type", itemType2);
        }
        if (eventLabel != null && !TextUtils.isEmpty(eventLabel)) {
            map.put("event_label", eventLabel);
        }
        String adRequestId = item != null ? item.getAdRequestId() : null;
        if (adRequestId != null && adRequestId.length() != 0) {
            String adRequestId2 = item != null ? item.getAdRequestId() : null;
            Intrinsics.checkNotNull(adRequestId2);
            map.put("request_id", adRequestId2);
        }
        String parentId = item != null ? item.getParentId() : null;
        if (parentId != null && parentId.length() != 0) {
            String parentId2 = item != null ? item.getParentId() : null;
            Intrinsics.checkNotNull(parentId2);
            map.put("view_id", parentId2);
        }
        String screenName = item != null ? item.getScreenName() : null;
        if (screenName != null && screenName.length() != 0) {
            String screenName2 = item != null ? item.getScreenName() : null;
            Intrinsics.checkNotNull(screenName2);
            map.put("screenName", screenName2);
        }
        String str = item != null ? item.getmId() : null;
        if (str != null && str.length() != 0) {
            map.put("bannerId", (item != null ? item.getmClassName() : null) + "_" + (item != null ? item.getmId() : null));
        }
        String verticalName = item != null ? item.getVerticalName() : null;
        if (verticalName != null && verticalName.length() != 0) {
            String verticalName2 = item != null ? item.getVerticalName() : null;
            Intrinsics.checkNotNull(verticalName2);
            map.put("vertical_name", verticalName2);
        }
        return map;
    }

    public final String getStorefrontUIType() {
        return this.storefrontUIType;
    }

    public final void setAdapter(TooltipRVAdapter tooltipRVAdapter) {
        this.adapter = tooltipRVAdapter;
    }

    public final void setDismissAnimation(AnimationSet animationSet) {
        this.dismissAnimation = animationSet;
    }

    public final void showAsDropDownForAuto(View anchor, List<? extends Item> tooltips, String id2, String tooltipType) {
        Intrinsics.checkNotNullParameter(tooltips, "tooltips");
        Intrinsics.checkNotNullParameter(tooltipType, "tooltipType");
        Item.LayoutData layout = tooltips.get(0).getLayout();
        int parsedColor = SFSColorUtils.getParsedColor(layout != null ? layout.getTextColor() : null, this.binding.getRoot().getContext(), R.color.white);
        TooltipDotsIndicatorDecoration dotIndicator = getDotIndicator(parsedColor);
        if (this.binding.tooltipRv.getItemDecorationCount() != 0 || tooltips.size() <= 1) {
            CustomTooltipRecyclerView customTooltipRecyclerView = this.binding.tooltipRv;
            customTooltipRecyclerView.setPadding(customTooltipRecyclerView.getPaddingLeft(), this.binding.tooltipRv.getPaddingTop(), this.binding.tooltipRv.getPaddingRight(), 0);
        } else {
            this.binding.tooltipRv.addItemDecoration(dotIndicator);
        }
        this.binding.prevArrow.setColorFilter(parsedColor);
        this.binding.nextArrow.setColorFilter(parsedColor);
        setCTATextForAuto(tooltips);
        showAsDropDown$default(this, anchor, tooltips, id2, tooltipType, 0, 0, 48, null);
        CustomTooltipRecyclerView tooltipRv = this.binding.tooltipRv;
        Intrinsics.checkNotNullExpressionValue(tooltipRv, "tooltipRv");
        handlePreviousAndNextArrow(tooltips, tooltipRv);
    }

    public final void showAsDropDownForWalkThrough(View anchor, final List<? extends Item> tooltips, int currentIndex, int totalCount, final Function0<Unit> onNextClicked, final Function0<Unit> onSkipClicked, String id2) {
        Intrinsics.checkNotNullParameter(tooltips, "tooltips");
        Intrinsics.checkNotNullParameter(onNextClicked, "onNextClicked");
        Intrinsics.checkNotNullParameter(onSkipClicked, "onSkipClicked");
        if (totalCount == 1 || currentIndex == totalCount) {
            this.binding.next.setVisibility(8);
        } else {
            this.binding.next.setVisibility(0);
        }
        ((TextView) this.binding.skip.findViewById(R.id.skip)).setVisibility(0);
        this.binding.walkthroughCount.setText(currentIndex + "/" + totalCount);
        TextView textView = this.binding.walkthroughCount;
        Item.LayoutData layout = tooltips.get(0).getLayout();
        textView.setTextColor(SFSColorUtils.getParsedColor(layout != null ? layout.getTextColor() : null, this.binding.getRoot().getContext(), R.color.white));
        this.binding.walkthroughCount.setVisibility(0);
        this.binding.next.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.widgets.component.tooltip.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SFPopupWindow.showAsDropDownForWalkThrough$lambda$12(this.njNibPNp, onNextClicked, tooltips, view);
            }
        });
        this.binding.skip.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.widgets.component.tooltip.N1vNRFSd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SFPopupWindow.showAsDropDownForWalkThrough$lambda$13(this.njNibPNp, onSkipClicked, tooltips, view);
            }
        });
        setFocusable(false);
        setOutsideTouchable(false);
        showAsDropDown(anchor, CollectionsKt.listOf(tooltips.get(0)), id2, "walkthrough", currentIndex, totalCount);
    }

    @Override // android.widget.PopupWindow
    public void update(int x10, int y10, int width, int height, boolean force) {
        View view;
        if (this.initializeOnce) {
            this.initializeOnce = false;
            this.anchorDecorX = Integer.valueOf(x10);
            this.anchorDecorY = Integer.valueOf(y10);
        }
        String TAG = this.TAG;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        loge(TAG, "update: called with x " + x10 + " , y " + y10 + " , width = " + width + " , height = " + height + " , force = " + force);
        super.update(x10, y10, width, height, force);
        Integer num = this.anchorDecorY;
        if ((num != null && y10 == num.intValue()) || !Intrinsics.areEqual(this.tooltipType, "highlight") || (view = this.anchorView) == null) {
            return;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        getOverlayView().setHole(new RectF(iArr[0] + p497q7.LNd998w.osx7Pl0E(6), iArr[1], (iArr[0] + view.getWidth()) - p497q7.LNd998w.osx7Pl0E(6), iArr[1] + view.getHeight()));
    }

    private final void loge(String tag, String msg) {
    }
}
