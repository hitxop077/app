package net.one97.storefront.view.viewholder;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.client.SFCacheDataType;
import net.one97.storefront.client.SFVerticalCacheData;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.databinding.LytParentSmartStatus4xnBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Header;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.LevelUpUtils;
import net.one97.storefront.utils.SFCacheUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.view.adapter.SmartStatus4xnAdapter;
import net.one97.storefront.view.util.TimerUtils;
import net.one97.storefront.view.viewbindings.CommonViewBindings;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0087\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001%\b\u0007\u0018\u0000 O2\u00020\u0001:\u0001OB!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0012\u0010\u0014\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0014J\u001a\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0016H\u0002J\u0010\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0010\u0010 \u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0010\u0010!\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u001dH\u0002J\u0010\u0010#\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010'\u001a\u00020\u0011H\u0002J\u0010\u0010(\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u0013H\u0002J!\u0010*\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u00162\n\b\u0002\u0010,\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0002\u0010.J!\u0010/\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u00162\n\b\u0002\u0010,\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0002\u0010.J\u0010\u00100\u001a\u00020\u00112\b\u00101\u001a\u0004\u0018\u000102J\u0010\u00103\u001a\u00020\u00112\u0006\u00104\u001a\u000202H\u0002J&\u00105\u001a\u00020\u00112\b\u00106\u001a\u0004\u0018\u0001072\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u00108\u001a\u0004\u0018\u00010\u001dH\u0002J\"\u00109\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\u00192\b\u00106\u001a\u0004\u0018\u0001072\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0012\u0010;\u001a\u0004\u0018\u0001072\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0018\u0010<\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u00132\u0006\u0010=\u001a\u00020\u0016H\u0002J\u0018\u0010>\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u00132\u0006\u0010=\u001a\u00020\u0016H\u0002J \u0010?\u001a\u00020\u00112\u0006\u0010=\u001a\u00020\u00162\u0006\u0010+\u001a\u00020\u00132\u0006\u0010@\u001a\u00020AH\u0002J\u0018\u0010B\u001a\u00020\u00112\u0006\u0010C\u001a\u00020\u00132\u0006\u0010D\u001a\u00020EH\u0002J\u0010\u0010F\u001a\u00020\u00112\u0006\u0010D\u001a\u00020EH\u0002J*\u0010G\u001a\u0004\u0018\u00010\u00162\u001e\u0010H\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010Ij\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u0001`JH\u0002J\u001a\u0010K\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010C\u001a\u00020\u0013H\u0002J\u0016\u0010L\u001a\u00020\u00112\u0006\u0010=\u001a\u00020\u00162\u0006\u0010M\u001a\u00020\u0016J\u0018\u0010N\u001a\u00020\u00112\u0006\u0010=\u001a\u00020\u00162\u0006\u0010M\u001a\u00020\u0016H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u0010\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0004\n\u0002\u0010&¨\u0006P"}, d2 = {"Lnet/one97/storefront/view/viewholder/SmartStatus4xnVH;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "binding", "Lnet/one97/storefront/databinding/LytParentSmartStatus4xnBinding;", "igaHandlerListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(Lnet/one97/storefront/databinding/LytParentSmartStatus4xnBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "layoutManager", "Landroidx/recyclerview/widget/GridLayoutManager;", "getLayoutManager", "()Landroidx/recyclerview/widget/GridLayoutManager;", "layoutManager$delegate", "Lkotlin/Lazy;", "updateV2View", "", "root", "Landroid/view/View;", "doBinding", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "handleTitleVisibility", "visibility", "", "subView", "fireEventFluxOnDisplay", "getWidgetInPos", "", "startShimmer", "changeDataLayoutVisibility", "changeItemDataLayoutVisibility", "log", "msg", "stopShimmer", "itemClickListener", "net/one97/storefront/view/viewholder/SmartStatus4xnVH$itemClickListener$1", "Lnet/one97/storefront/view/viewholder/SmartStatus4xnVH$itemClickListener$1;", "resize", "updatePointerTrianglePosition", "itemView", "initViewBindings", "parentView", "isSubView", "", "(Lnet/one97/storefront/modal/sfcommon/View;Ljava/lang/Boolean;)V", "setItemsRV", "itemCtaClick", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "fireCustomPulseEventOnCTAClick", "ctaItem", "fireCustomPulseEventOnCompletedState", "widgetInPos", "", "subViewTag", "fireCustomPulseEventOnDisplay", "totalItemCount", "getExpiryTimeInSeconds", "slideUp", "sfView", "slideDown", "removeViewWithAnimation", "defTime", "", "handleCongratsViewAnimation", "inflatedView", "congratsContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "dynamicallyHandleCongrats", "getSubView", "subViews", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "handleLottieAfterCompletion", "closeClick", "visibleSubView", "fireCustomPulseOnCloseClick", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmartStatus4xnVH extends ClickableRVChildViewHolder {
    private static final String ALPHA = "alpha";
    private static final float ANIM_ROOT_ALPHA = 0.2f;
    private static final long ANIM_ROOT_DURATION = 400;
    private static final long CLOSE_BUTTON_DEF_TIME = 200;
    private static final String DEF_TIMEOUT_KEY = "TIMEOUT";
    private static final long DEF_TIMEOUT_REMOVAL = 3500;
    private static final long DELAY_FOR_CONGRATS_VIEW = 3000;
    private static final String EVENT_LABEL_4 = "event_label4";
    private static final long FADE_IN_SUBTITLE_DURATION = 2000;
    private static final long FADE_IN_TITLE_DURATION = 1000;
    private static final long PARENT_VIEW_ANIM_DURATION = 350;
    private static final String SHOW_CLOSE = "close";
    private static final String WIDGET_POS = "pos";
    private final LytParentSmartStatus4xnBinding binding;
    private final CustomAction customAction;
    private final IGAHandlerListener igaHandlerListener;
    private final SmartStatus4xnVH$itemClickListener$1 itemClickListener;

    /* JADX INFO: renamed from: layoutManager$delegate, reason: from kotlin metadata */
    private final Lazy layoutManager;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static int clickedPos = -1;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lnet/one97/storefront/view/viewholder/SmartStatus4xnVH$Companion;", "", "<init>", "()V", "ALPHA", "", "FADE_IN_TITLE_DURATION", "", "FADE_IN_SUBTITLE_DURATION", "DEF_TIMEOUT_REMOVAL", "CLOSE_BUTTON_DEF_TIME", "DEF_TIMEOUT_KEY", "PARENT_VIEW_ANIM_DURATION", "ANIM_ROOT_ALPHA", "", "ANIM_ROOT_DURATION", "DELAY_FOR_CONGRATS_VIEW", "WIDGET_POS", "EVENT_LABEL_4", "SHOW_CLOSE", "clickedPos", "", "getClickedPos", "()I", "setClickedPos", "(I)V", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getClickedPos() {
            return SmartStatus4xnVH.clickedPos;
        }

        public final void setClickedPos(int i10) {
            SmartStatus4xnVH.clickedPos = i10;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v3, types: [net.one97.storefront.view.viewholder.SmartStatus4xnVH$itemClickListener$1] */
    public SmartStatus4xnVH(LytParentSmartStatus4xnBinding binding, IGAHandlerListener igaHandlerListener, CustomAction customAction) {
        super(binding, igaHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(igaHandlerListener, "igaHandlerListener");
        this.binding = binding;
        this.igaHandlerListener = igaHandlerListener;
        this.customAction = customAction;
        this.layoutManager = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.view.viewholder.ZDPWXd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SmartStatus4xnVH.layoutManager_delegate$lambda$1(this.njNibPNp);
            }
        });
        this.itemClickListener = new OnItemClickListener() { // from class: net.one97.storefront.view.viewholder.SmartStatus4xnVH$itemClickListener$1
            @Override // net.one97.storefront.view.viewholder.OnItemClickListener
            public void onItemClick(Item item, View itemView) {
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                this.this$0.resize();
                this.this$0.binding.setItem(item);
                LytParentSmartStatus4xnBinding lytParentSmartStatus4xnBinding = this.this$0.binding;
                LevelUpUtils levelUpUtils = LevelUpUtils.INSTANCE;
                lytParentSmartStatus4xnBinding.setIsCompleted(Boolean.valueOf(levelUpUtils.isComplete(item)));
                TextView textView = this.this$0.binding.levelUpDescriptionSubtitle;
                this.this$0.binding.itemIconUrl.setVisibility((TextUtils.isEmpty(item.getIconUrl()) || TextUtils.isEmpty(item.getItemSubtitle())) ? 4 : 0);
                levelUpUtils.isStatusDone(item);
                this.this$0.updatePointerTrianglePosition(itemView);
                SmartStatus4xnVH.INSTANCE.setClickedPos(item.getPosition());
                RecyclerView.GU39Hcg adapter = this.this$0.binding.levelUpRv.getAdapter();
                SmartStatus4xnAdapter smartStatus4xnAdapter = adapter instanceof SmartStatus4xnAdapter ? (SmartStatus4xnAdapter) adapter : null;
                if (smartStatus4xnAdapter != null) {
                    smartStatus4xnAdapter.notifyItems(item.getPosition());
                }
                this.this$0.changeItemDataLayoutVisibility(0);
                this.this$0.binding.levelUpRv.setVisibility(0);
            }

            @Override // net.one97.storefront.view.viewholder.OnItemClickListener
            public void updateColor(Item item, View container) {
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(container, "container");
                this.this$0.binding.setItem(item);
                this.this$0.binding.setIsCompleted(Boolean.valueOf(LevelUpUtils.INSTANCE.isComplete(item)));
                this.this$0.updatePointerTrianglePosition(container);
            }
        };
    }

    private final void changeDataLayoutVisibility(int visibility) {
        if (visibility == 4) {
            changeItemDataLayoutVisibility(visibility);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void changeItemDataLayoutVisibility(int visibility) {
        this.binding.levelUpDescriptionView.setVisibility(visibility);
        this.binding.pointerTriangle.setVisibility(visibility);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void doBinding$lambda$3$lambda$2(SmartStatus4xnVH smartStatus4xnVH, net.one97.storefront.modal.sfcommon.View view) {
        smartStatus4xnVH.binding.closeImage.setVisibility(4);
        RecyclerView levelUpRv = smartStatus4xnVH.binding.levelUpRv;
        Intrinsics.checkNotNullExpressionValue(levelUpRv, "levelUpRv");
        smartStatus4xnVH.slideDown(levelUpRv, view);
        String widgetInPos = smartStatus4xnVH.getWidgetInPos(view);
        net.one97.storefront.modal.sfcommon.View subView = smartStatus4xnVH.getSubView(view.getSubViews());
        smartStatus4xnVH.fireCustomPulseEventOnCompletedState(widgetInPos, view, subView != null ? subView.getmViewTag() : null);
    }

    private final void dynamicallyHandleCongrats(ConstraintLayout congratsContainer) {
        ImageView imageView = (ImageView) congratsContainer.findViewById(R.id.iv_task_done);
        TextView textView = (TextView) congratsContainer.findViewById(R.id.tv_congrats);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = (int) (((double) this.binding.levelUpRoot.getHeight()) * 0.1d);
        imageView.setLayoutParams(marginLayoutParams);
        ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        marginLayoutParams2.topMargin = (int) (((double) this.binding.levelUpRoot.getHeight()) * 0.09d);
        textView.setLayoutParams(marginLayoutParams2);
    }

    private final void fireCustomPulseEventOnCTAClick(Item ctaItem) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_action", SFConstants.LEVEL_UP_CTA_CLICKED);
        map.put("event_label", Integer.valueOf(ctaItem.getPosition() + 1));
        map.put("event_category", SFConstants.LEVEL_UP_EVENT_CATEGORY);
        map.put("screenName", ctaItem.getScreenName());
        map.put("vertical_name", ctaItem.getVerticalName());
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
    }

    private final void fireCustomPulseEventOnCompletedState(Object widgetInPos, net.one97.storefront.modal.sfcommon.View view, String subViewTag) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_action", SFConstants.LEVEL_UP_CONGRATULATIONS_DISPLAYED);
        map.put("event_category", SFConstants.LEVEL_UP_EVENT_CATEGORY);
        map.put("event_label", subViewTag);
        map.put("event_label3", widgetInPos);
        map.put("screenName", view != null ? view.getGaKey() : null);
        map.put("vertical_name", view != null ? view.getVerticalName() : null);
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
    }

    private final void fireCustomPulseEventOnDisplay(int totalItemCount, Object widgetInPos, net.one97.storefront.modal.sfcommon.View view) {
        String str;
        List<Item> list;
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_action", SFConstants.LEVEL_UP_WIDGET_DISPLAYED);
        map.put("event_category", SFConstants.LEVEL_UP_EVENT_CATEGORY);
        net.one97.storefront.modal.sfcommon.View subView = getSubView(view.getSubViews());
        int i10 = 0;
        if (subView != null && (list = subView.mItems) != null) {
            List<Item> list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                for (Item item : list2) {
                    LevelUpUtils levelUpUtils = LevelUpUtils.INSTANCE;
                    Intrinsics.checkNotNull(item);
                    if (levelUpUtils.isComplete(item) && (i10 = i10 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
        }
        Object expiryTimeInSeconds = getExpiryTimeInSeconds(view);
        map.put("event_label", Integer.valueOf(i10));
        map.put("event_label2", Integer.valueOf(totalItemCount));
        map.put("event_label3", widgetInPos);
        map.put("event_label4", expiryTimeInSeconds);
        net.one97.storefront.modal.sfcommon.View subView2 = getSubView(view.getSubViews());
        if (subView2 == null || (str = subView2.getmViewTag()) == null) {
            str = "";
        }
        map.put("event_label5", str);
        map.put("screenName", view.getGaKey());
        map.put("vertical_name", view.getVerticalName());
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
    }

    private final void fireCustomPulseOnCloseClick(net.one97.storefront.modal.sfcommon.View sfView, net.one97.storefront.modal.sfcommon.View visibleSubView) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("screenName", sfView.getGaKey());
        map.put("vertical_name", sfView.getVerticalName());
        map.put("event_category", SFConstants.LEVEL_UP_EVENT_CATEGORY);
        map.put("event_action", SFConstants.LEVEL_UP_CLOSED);
        map.put("event_label2", visibleSubView.getId().toString());
        map.put("event_label3", getWidgetInPos(sfView));
        map.put("event_label4", "$D_" + (System.currentTimeMillis() / ((long) 1000)));
        String str = visibleSubView.getmViewTag();
        if (str == null) {
            str = "";
        }
        map.put("event_label5", str);
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
    }

    private final void fireEventFluxOnDisplay(net.one97.storefront.modal.sfcommon.View view) {
        List<Item> items;
        HashMap<Object, Object> stateMap;
        Long id2;
        net.one97.storefront.modal.sfcommon.View subView = getSubView(view.getSubViews());
        LevelUpUtils levelUpUtils = LevelUpUtils.INSTANCE;
        if (CollectionsKt.contains(levelUpUtils.getSubViewIdMap(), subView != null ? subView.getId() : null)) {
            return;
        }
        levelUpUtils.getSubViewIdMap().add(Long.valueOf((subView == null || (id2 = subView.getId()) == null) ? -1L : id2.longValue()));
        if (subView != null && (stateMap = subView.getStateMap()) != null) {
            stateMap.put(SFConstants.IS_DISPLAYED, Boolean.TRUE);
        }
        fireCustomPulseEventOnDisplay((subView == null || (items = subView.getItems()) == null) ? 0 : items.size(), getWidgetInPos(view), view);
    }

    private final Object getExpiryTimeInSeconds(net.one97.storefront.modal.sfcommon.View view) {
        ArrayList<net.one97.storefront.modal.sfcommon.View> subViews;
        net.one97.storefront.modal.sfcommon.View view2;
        ArrayList<net.one97.storefront.modal.sfcommon.View> subViews2 = view.getSubViews();
        if (subViews2 != null && (!subViews2.isEmpty()) && (subViews = view.getSubViews()) != null && (view2 = (net.one97.storefront.modal.sfcommon.View) CollectionsKt.getOrNull(subViews, 0)) != null) {
            TimerUtils timerUtils = TimerUtils.INSTANCE;
            SFJsonObject propertiesMap = view2.getPropertiesMap();
            Object obj = propertiesMap != null ? propertiesMap.get((Object) "expiry") : null;
            long timeDifference = timerUtils.getTimeDifference(obj instanceof String ? (String) obj : null);
            if (timeDifference != -1) {
                return Long.valueOf(timeDifference / ((long) 1000));
            }
        }
        return -1;
    }

    private final net.one97.storefront.modal.sfcommon.View getSubView(ArrayList<net.one97.storefront.modal.sfcommon.View> subViews) {
        if (subViews == null || !(!subViews.isEmpty())) {
            return null;
        }
        return (net.one97.storefront.modal.sfcommon.View) CollectionsKt.getOrNull(subViews, 0);
    }

    private final String getWidgetInPos(net.one97.storefront.modal.sfcommon.View view) {
        SFJsonObject propertiesMap;
        Object orDefault;
        String string;
        net.one97.storefront.modal.sfcommon.View subView = getSubView(view.getSubViews());
        return (subView == null || (propertiesMap = subView.getPropertiesMap()) == null || (orDefault = propertiesMap.getOrDefault(WIDGET_POS, (Object) (-1))) == null || (string = orDefault.toString()) == null) ? "" : string;
    }

    private final void handleCongratsViewAnimation(View inflatedView, ConstraintLayout congratsContainer) {
        TextView textView = (TextView) inflatedView.findViewById(R.id.tv_task_done);
        TextView textView2 = (TextView) inflatedView.findViewById(R.id.tv_congrats);
        ImageView imageView = (ImageView) inflatedView.findViewById(R.id.iv_task_done);
        dynamicallyHandleCongrats(congratsContainer);
        if (textView != null) {
            textView.setVisibility(0);
        }
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView2, ALPHA, 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(1000L);
        objectAnimatorOfFloat.start();
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView, ALPHA, 0.0f, 1.0f);
        objectAnimatorOfFloat2.setDuration(2000L);
        objectAnimatorOfFloat2.start();
    }

    private final void handleLottieAfterCompletion(net.one97.storefront.modal.sfcommon.View view, View inflatedView) {
        Header header;
        Header header2;
        String altImageUrl = null;
        net.one97.storefront.modal.sfcommon.View subView = getSubView(view != null ? view.getSubViews() : null);
        String imageUrl = (subView == null || (header2 = subView.getHeader()) == null) ? null : header2.getImageUrl();
        net.one97.storefront.modal.sfcommon.View subView2 = getSubView(view != null ? view.getSubViews() : null);
        if (subView2 != null && (header = subView2.getHeader()) != null) {
            altImageUrl = header.getAltImageUrl();
        }
        final LottieAnimationView lottieAnimationView = (LottieAnimationView) inflatedView.findViewById(R.id.level_up_lottie);
        final LottieAnimationView lottieAnimationView2 = (LottieAnimationView) inflatedView.findViewById(R.id.iv_task_done);
        if (lottieAnimationView != null) {
            if (imageUrl != null) {
                try {
                    if (imageUrl.length() == 0) {
                        lottieAnimationView.setVisibility(4);
                    } else {
                        lottieAnimationView.clearAnimation();
                        lottieAnimationView.enableMergePathsForKitKatAndAbove(true);
                        lottieAnimationView.setAnimationFromUrl(imageUrl);
                        lottieAnimationView.playAnimation();
                        lottieAnimationView.addAnimatorUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: net.one97.storefront.view.viewholder.Wn5N6LvC
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                SmartStatus4xnVH.handleLottieAfterCompletion$lambda$19$lambda$17(lottieAnimationView, valueAnimator);
                            }
                        });
                        lottieAnimationView.setFailureListener(new com.airbnb.lottie.YcaGN() { // from class: net.one97.storefront.view.viewholder.MOQYNQe
                            @Override // com.airbnb.lottie.YcaGN
                            public final void onResult(Object obj) {
                                lottieAnimationView.setVisibility(4);
                            }
                        });
                    }
                } catch (Exception unused) {
                    lottieAnimationView.setVisibility(4);
                }
            } else {
                lottieAnimationView.setVisibility(4);
            }
        }
        if (lottieAnimationView2 != null) {
            if (altImageUrl != null) {
                try {
                    if (altImageUrl.length() == 0) {
                        lottieAnimationView2.setVisibility(4);
                    } else {
                        lottieAnimationView2.clearAnimation();
                        lottieAnimationView2.enableMergePathsForKitKatAndAbove(true);
                        lottieAnimationView2.setAnimationFromUrl(altImageUrl);
                        lottieAnimationView2.playAnimation();
                        lottieAnimationView2.addAnimatorUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: net.one97.storefront.view.viewholder.LoWAB
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                SmartStatus4xnVH.handleLottieAfterCompletion$lambda$22$lambda$20(lottieAnimationView2, valueAnimator);
                            }
                        });
                        lottieAnimationView2.setFailureListener(new com.airbnb.lottie.YcaGN() { // from class: net.one97.storefront.view.viewholder.QBYFX
                            @Override // com.airbnb.lottie.YcaGN
                            public final void onResult(Object obj) {
                                lottieAnimationView2.setVisibility(4);
                            }
                        });
                    }
                } catch (Exception unused2) {
                    lottieAnimationView2.setVisibility(4);
                }
            } else {
                lottieAnimationView2.setVisibility(4);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleLottieAfterCompletion$lambda$19$lambda$17(LottieAnimationView lottieAnimationView, ValueAnimator it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        lottieAnimationView.setVisibility(0);
        lottieAnimationView.removeAllUpdateListeners();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleLottieAfterCompletion$lambda$22$lambda$20(LottieAnimationView lottieAnimationView, ValueAnimator it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        lottieAnimationView.setVisibility(0);
        lottieAnimationView.removeAllUpdateListeners();
    }

    private final void handleTitleVisibility(int visibility, net.one97.storefront.modal.sfcommon.View subView) {
        String title;
        if ((subView != null ? subView.getTitle() : null) == null || ((title = subView.getTitle()) != null && title.length() == 0)) {
            this.binding.levelUpTitle.setVisibility(8);
        } else {
            this.binding.levelUpTitle.setVisibility(visibility);
        }
    }

    private final void initViewBindings(net.one97.storefront.modal.sfcommon.View parentView, Boolean isSubView) {
        if (Intrinsics.areEqual(isSubView, Boolean.TRUE)) {
            this.binding.setSubview(getSubView(parentView.getSubViews()));
        } else {
            this.binding.setSubview(parentView);
        }
        this.binding.setHandler(this);
        this.binding.setMainView(parentView);
        this.binding.executePendingBindings();
    }

    public static /* synthetic */ void initViewBindings$default(SmartStatus4xnVH smartStatus4xnVH, net.one97.storefront.modal.sfcommon.View view, Boolean bool, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            bool = Boolean.FALSE;
        }
        smartStatus4xnVH.initViewBindings(view, bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GridLayoutManager layoutManager_delegate$lambda$1(SmartStatus4xnVH smartStatus4xnVH) {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(smartStatus4xnVH.binding.getRoot().getContext(), 4);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.AAnYcst() { // from class: net.one97.storefront.view.viewholder.SmartStatus4xnVH$layoutManager$2$1$1
            @Override // androidx.recyclerview.widget.GridLayoutManager.AAnYcst
            public int getSpanSize(int position) {
                return 1;
            }
        });
        return gridLayoutManager;
    }

    private final void removeViewWithAnimation(final net.one97.storefront.modal.sfcommon.View sfView, final View parentView, long defTime) {
        try {
            SFJsonObject propertiesMap = sfView.getPropertiesMap();
            Object obj = propertiesMap != null ? propertiesMap.get(DEF_TIMEOUT_KEY) : null;
            Long l10 = obj instanceof Long ? (Long) obj : null;
            if (l10 != null) {
                defTime = l10.longValue();
            }
        } catch (Exception unused) {
            defTime = DEF_TIMEOUT_REMOVAL;
        }
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: net.one97.storefront.view.viewholder.FLPyF60W
            @Override // java.lang.Runnable
            public final void run() {
                SmartStatus4xnVH.removeViewWithAnimation$lambda$16(this.njNibPNp, parentView, sfView);
            }
        }, defTime);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void removeViewWithAnimation$lambda$16(final SmartStatus4xnVH smartStatus4xnVH, View view, final net.one97.storefront.modal.sfcommon.View view2) {
        smartStatus4xnVH.binding.levelUpRoot.animate().translationY(-view.getHeight()).alpha(ANIM_ROOT_ALPHA).setDuration(400L).withEndAction(new Runnable() { // from class: net.one97.storefront.view.viewholder.ZbNvtLI
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.removeViewHolder(view2);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resize() {
        double width = this.binding.levelUpRv.getWidth();
        this.binding.levelUpTitle.setMaxWidth((int) (0.89d * width));
        this.binding.levelUpDescriptionTitle.setMaxWidth((int) (0.7d * width));
        this.binding.levelUpDescriptionSubtitle.setMaxWidth((int) (width * 0.6d));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0033  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bb A[PHI: r11
  0x00bb: PHI (r11v1 'parentView' net.one97.storefront.modal.sfcommon.View) = 
  (r11v0 'parentView' net.one97.storefront.modal.sfcommon.View)
  (r11v25 'parentView' net.one97.storefront.modal.sfcommon.View)
  (r11v25 'parentView' net.one97.storefront.modal.sfcommon.View)
 binds: [B:11:0x0031, B:36:0x0099, B:40:0x00a5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:65:0x0105  */
    /* JADX WARN: Code duplicated, block: B:68:0x0118  */
    /* JADX WARN: Code duplicated, block: B:70:0x0132  */
    /* JADX WARN: Code duplicated, block: B:72:0x013e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0143  */
    /* JADX WARN: Code duplicated, block: B:76:0x0156  */
    /* JADX WARN: Code duplicated, block: B:89:? A[RETURN, SYNTHETIC] */
    private final void setItemsRV(net.one97.storefront.modal.sfcommon.View parentView, Boolean isSubView) {
        List<Item> items;
        List<Item> list;
        net.one97.storefront.modal.sfcommon.View view;
        String imageUrl;
        int i10;
        SmartStatus4xnAdapter smartStatus4xnAdapter;
        LevelUpUtils levelUpUtils;
        String title;
        ArrayList<net.one97.storefront.modal.sfcommon.View> subViews;
        ArrayList<net.one97.storefront.modal.sfcommon.View> subViews2;
        Boolean boolValueOf;
        boolean z10;
        this.binding.levelUpRv.setLayoutManager(getLayoutManager());
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(isSubView, bool)) {
            net.one97.storefront.modal.sfcommon.View subView = getSubView(parentView.getSubViews());
            if (subView != null) {
                items = subView.getItems();
            } else {
                list = null;
            }
            if (Intrinsics.areEqual(isSubView, bool)) {
                subViews = parentView.getSubViews();
                if (subViews != null || !(!subViews.isEmpty()) || (subViews2 = parentView.getSubViews()) == null || (parentView = (net.one97.storefront.modal.sfcommon.View) CollectionsKt.getOrNull(subViews2, 0)) == null) {
                    view = null;
                } else {
                    parentView.setParentPos(String.valueOf(getAbsoluteAdapterPosition() + 1));
                    List<Item> items2 = parentView.getItems();
                    if (items2 != null) {
                        List<Item> list2 = items2;
                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                            Iterator<T> it2 = list2.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    z10 = true;
                                    break;
                                }
                                Item item = (Item) it2.next();
                                LevelUpUtils levelUpUtils2 = LevelUpUtils.INSTANCE;
                                Intrinsics.checkNotNull(item);
                                if (!levelUpUtils2.isComplete(item)) {
                                    z10 = false;
                                    break;
                                }
                            }
                        } else {
                            z10 = true;
                            break;
                        }
                        boolValueOf = Boolean.valueOf(z10);
                    } else {
                        boolValueOf = null;
                    }
                    Boolean bool2 = Boolean.TRUE;
                    if (Intrinsics.areEqual(boolValueOf, bool2)) {
                        String str = parentView.getmViewTag();
                        if (str == null) {
                            str = "";
                        }
                        SFCacheUtils.INSTANCE.updateVerticalData(new SFVerticalCacheData(str, new SFCacheDataType.BooleanTypeSF(true), true));
                        parentView.getStateMap().put(SFConstants.CONGRATS_BANNER_TO_BE_SHOWN, bool2);
                    }
                    view = parentView;
                }
            } else {
                view = parentView;
            }
            SFBaseImageView sFBaseImageView = this.binding.levelUpTitleImage;
            if (view != null) {
                imageUrl = view.getImageUrl();
            } else {
                imageUrl = null;
            }
            if (TextUtils.isEmpty(imageUrl)) {
                i10 = 8;
            } else {
                if (view != null) {
                    title = view.getTitle();
                } else {
                    title = null;
                }
                if (TextUtils.isEmpty(title)) {
                    i10 = 8;
                } else {
                    i10 = 0;
                }
            }
            sFBaseImageView.setVisibility(i10);
            if ((list == null && list.isEmpty()) || view == null) {
                return;
            }
            if (view.getPropertiesMap().getBoolean("close")) {
                this.binding.closeImage.setVisibility(0);
            } else {
                this.binding.closeImage.setVisibility(8);
            }
            if (this.binding.levelUpRv.getAdapter() == null) {
                RecyclerView recyclerView = this.binding.levelUpRv;
                Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.List<net.one97.storefront.modal.sfcommon.Item>");
                recyclerView.setAdapter(new SmartStatus4xnAdapter(view, list, this.igaHandlerListener, this.customAction, this.itemClickListener, this.binding.levelUpRv));
                return;
            }
            RecyclerView.GU39Hcg adapter = this.binding.levelUpRv.getAdapter();
            smartStatus4xnAdapter = adapter instanceof SmartStatus4xnAdapter ? (SmartStatus4xnAdapter) adapter : null;
            if (smartStatus4xnAdapter != null) {
                Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.List<net.one97.storefront.modal.sfcommon.Item>");
                smartStatus4xnAdapter.setItems(view, list, view.getId());
                levelUpUtils = LevelUpUtils.INSTANCE;
                if (levelUpUtils.getLastSelectedItemPosition(view) != -1) {
                    smartStatus4xnAdapter.notifyItemChanged(levelUpUtils.getLastSelectedItemPosition(view));
                }
                levelUpUtils.print("clickedPos -- " + clickedPos);
                if (clickedPos != -1 || levelUpUtils.getLastSelectedItemPosition(view) == -1 || clickedPos == levelUpUtils.getLastSelectedItemPosition(view)) {
                    return;
                }
                smartStatus4xnAdapter.notifyItemChanged(clickedPos);
                return;
            }
        }
        items = parentView.getItems();
        list = items;
        if (Intrinsics.areEqual(isSubView, bool)) {
            view = parentView;
        } else {
            subViews = parentView.getSubViews();
            if (subViews != null) {
            }
            view = null;
        }
        SFBaseImageView sFBaseImageView2 = this.binding.levelUpTitleImage;
        if (view != null) {
            imageUrl = view.getImageUrl();
        } else {
            imageUrl = null;
        }
        if (TextUtils.isEmpty(imageUrl)) {
            i10 = 8;
        } else {
            if (view != null) {
                title = view.getTitle();
            } else {
                title = null;
            }
            if (TextUtils.isEmpty(title)) {
                i10 = 0;
            } else {
                i10 = 8;
            }
        }
        sFBaseImageView2.setVisibility(i10);
        if (list == null) {
        }
        if (view.getPropertiesMap().getBoolean("close")) {
            this.binding.closeImage.setVisibility(0);
        } else {
            this.binding.closeImage.setVisibility(8);
        }
        if (this.binding.levelUpRv.getAdapter() == null) {
            RecyclerView recyclerView2 = this.binding.levelUpRv;
            Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.List<net.one97.storefront.modal.sfcommon.Item>");
            recyclerView2.setAdapter(new SmartStatus4xnAdapter(view, list, this.igaHandlerListener, this.customAction, this.itemClickListener, this.binding.levelUpRv));
            return;
        }
        RecyclerView.GU39Hcg adapter2 = this.binding.levelUpRv.getAdapter();
        if (adapter2 instanceof SmartStatus4xnAdapter) {
        }
        if (smartStatus4xnAdapter != null) {
            Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.List<net.one97.storefront.modal.sfcommon.Item>");
            smartStatus4xnAdapter.setItems(view, list, view.getId());
            levelUpUtils = LevelUpUtils.INSTANCE;
            if (levelUpUtils.getLastSelectedItemPosition(view) != -1) {
                smartStatus4xnAdapter.notifyItemChanged(levelUpUtils.getLastSelectedItemPosition(view));
            }
            levelUpUtils.print("clickedPos -- " + clickedPos);
            if (clickedPos != -1) {
            }
        }
    }

    public static /* synthetic */ void setItemsRV$default(SmartStatus4xnVH smartStatus4xnVH, net.one97.storefront.modal.sfcommon.View view, Boolean bool, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            bool = Boolean.FALSE;
        }
        smartStatus4xnVH.setItemsRV(view, bool);
    }

    private final void slideDown(final View parentView, final net.one97.storefront.modal.sfcommon.View sfView) {
        changeDataLayoutVisibility(4);
        handleTitleVisibility(4, getSubView(sfView.getSubViews()));
        this.binding.levelUpTitleImage.setVisibility(4);
        parentView.animate().translationY(parentView.getHeight()).alpha(0.0f).setDuration(350L).withEndAction(new Runnable() { // from class: net.one97.storefront.view.viewholder.EknO3
            @Override // java.lang.Runnable
            public final void run() {
                SmartStatus4xnVH.slideDown$lambda$14(this.njNibPNp, sfView, parentView);
            }
        }).start();
        removeViewWithAnimation(sfView, parentView, DEF_TIMEOUT_REMOVAL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void slideDown$lambda$14(SmartStatus4xnVH smartStatus4xnVH, net.one97.storefront.modal.sfcommon.View view, View view2) {
        ViewStub viewStubRjljd6i;
        androidx.databinding.Gyx10a congratsViewStub = smartStatus4xnVH.binding.congratsViewStub;
        Intrinsics.checkNotNullExpressionValue(congratsViewStub, "congratsViewStub");
        View viewInflate = null;
        if (congratsViewStub.rjljd6i() != null && !congratsViewStub.zPJpxWz() && (viewStubRjljd6i = congratsViewStub.rjljd6i()) != null) {
            viewInflate = viewStubRjljd6i.inflate();
        }
        if (viewInflate != null) {
            CommonViewBindings.setHeaderBackground(smartStatus4xnVH.binding.levelUpRoot, smartStatus4xnVH.getSubView(view.getSubViews()));
            viewInflate.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
            layoutParams.height = smartStatus4xnVH.binding.levelUpRoot.getHeight() - p497q7.LNd998w.osx7Pl0E(32);
            viewInflate.setLayoutParams(layoutParams);
            ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate.findViewById(R.id.congrats_cc);
            if (constraintLayout != null) {
                constraintLayout.setVisibility(0);
            }
            view2.setVisibility(4);
            Intrinsics.checkNotNull(constraintLayout);
            smartStatus4xnVH.handleCongratsViewAnimation(viewInflate, constraintLayout);
            smartStatus4xnVH.handleLottieAfterCompletion(view, viewInflate);
        }
    }

    private final void slideUp(final View parentView, final net.one97.storefront.modal.sfcommon.View sfView) {
        final int height = parentView.getHeight();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(height, 0);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: net.one97.storefront.view.viewholder.RZwu3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SmartStatus4xnVH.slideUp$lambda$12(parentView, height, valueAnimator);
            }
        });
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfInt.addListener(new AnimatorListenerAdapter() { // from class: net.one97.storefront.view.viewholder.SmartStatus4xnVH.slideUp.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                SmartStatus4xnVH.this.removeViewHolder(sfView);
            }
        });
        valueAnimatorOfInt.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void slideUp$lambda$12(View view, int i10, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = iIntValue;
        view.setLayoutParams(layoutParams);
        view.setAlpha(iIntValue / i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updatePointerTrianglePosition(final View itemView) {
        final View pointerTriangle = this.binding.pointerTriangle;
        Intrinsics.checkNotNullExpressionValue(pointerTriangle, "pointerTriangle");
        if (itemView != null) {
            itemView.post(new Runnable() { // from class: net.one97.storefront.view.viewholder.SggC3CNl
                @Override // java.lang.Runnable
                public final void run() {
                    SmartStatus4xnVH.updatePointerTrianglePosition$lambda$4(itemView, pointerTriangle);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updatePointerTrianglePosition$lambda$4(final View view, final View view2) {
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: net.one97.storefront.view.viewholder.SmartStatus4xnVH$updatePointerTrianglePosition$1$1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    view.getWidth();
                    view.getLeft();
                    view.getRight();
                    view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    view2.setX(((view.getLeft() + view.getRight()) - ((int) (((double) view.getWidth()) * 0.11d))) / 2);
                    view2.invalidate();
                    view2.requestLayout();
                }
            });
        }
    }

    private final void updateV2View(View root) {
        if (Intrinsics.areEqual(SFUtils.getStorefrontUIType(this.customAction), "v2")) {
            ViewGroup.LayoutParams layoutParams = this.binding.levelUpRoot.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            ViewGroup.LayoutParams layoutParams2 = this.binding.closeImage.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            int dimensionPixelSize = root.getContext().getResources().getDimensionPixelSize(R.dimen.dimen_12dp);
            int dimensionPixelSize2 = root.getContext().getResources().getDimensionPixelSize(R.dimen.dimen_10dp);
            this.binding.topGuidelineSs.setGuidelineBegin(dimensionPixelSize);
            marginLayoutParams2.topMargin = dimensionPixelSize2;
            this.binding.closeImage.setLayoutParams(marginLayoutParams2);
            this.binding.levelUpRoot.setPadding(0, 0, 0, dimensionPixelSize);
            Resources resources = root.getContext().getResources();
            int i10 = R.dimen.wLeftRightMarginV2;
            marginLayoutParams.setMarginStart(resources.getDimensionPixelSize(i10));
            marginLayoutParams.setMarginEnd(root.getContext().getResources().getDimensionPixelSize(i10));
            this.binding.levelUpRoot.setLayoutParams(marginLayoutParams);
            ViewGroup.LayoutParams layoutParams3 = this.binding.levelUpTitle.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.LayoutParams layoutParams4 = this.binding.levelUpTitleImage.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams4;
            marginLayoutParams3.topMargin = root.getContext().getResources().getDimensionPixelSize(R.dimen.dimen_1dp);
            this.binding.levelUpTitle.setHeight(root.getContext().getResources().getDimensionPixelSize(R.dimen.dimen_20dp));
            ExtensionUtils.Companion companion = ExtensionUtils.INSTANCE;
            TextView levelUpTitle = this.binding.levelUpTitle;
            Intrinsics.checkNotNullExpressionValue(levelUpTitle, "levelUpTitle");
            companion.setCustomFont(levelUpTitle, getContext(), SFConstants.INTER_SEMIBOLD);
            this.binding.levelUpTitle.setTextSize(1, 12.0f);
            this.binding.levelUpTitle.setAllCaps(true);
            this.binding.levelUpTitle.setLayoutParams((ViewGroup.MarginLayoutParams) layoutParams3);
            this.binding.levelUpTitleImage.setLayoutParams(marginLayoutParams3);
        }
    }

    public final void closeClick(net.one97.storefront.modal.sfcommon.View sfView, net.one97.storefront.modal.sfcommon.View visibleSubView) {
        Intrinsics.checkNotNullParameter(sfView, "sfView");
        Intrinsics.checkNotNullParameter(visibleSubView, "visibleSubView");
        ConstraintLayout levelUpRoot = this.binding.levelUpRoot;
        Intrinsics.checkNotNullExpressionValue(levelUpRoot, "levelUpRoot");
        slideUp(levelUpRoot, sfView);
        fireCustomPulseOnCloseClick(sfView, visibleSubView);
        LevelUpUtils.INSTANCE.dismissSubView(visibleSubView);
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(final net.one97.storefront.modal.sfcommon.View view) {
        List<Item> items;
        String str;
        HashMap<Object, Object> stateMap;
        super.doBinding(view);
        if (view != null) {
            View root = this.binding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            updateV2View(root);
            Objects.toString(view.getStateMap().get(SFConstants.SHOW_SHIMMER));
            Object obj = view.getStateMap().get(SFConstants.SHOW_SHIMMER);
            Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
            Boolean bool2 = Boolean.TRUE;
            if (Intrinsics.areEqual(bool, bool2) || view.getExternalConfig() == null) {
                if (view.getExternalConfig() == null) {
                    CommonViewBindings.setGradientBg(this.binding.levelUpRoot, view);
                    Boolean bool3 = Boolean.FALSE;
                    initViewBindings(view, bool3);
                    setItemsRV(view, bool3);
                    changeDataLayoutVisibility(0);
                    handleTitleVisibility(0, view);
                    return;
                }
                return;
            }
            net.one97.storefront.modal.sfcommon.View subView = getSubView(view.getSubViews());
            if (subView == null || (items = subView.getItems()) == null || !(!items.isEmpty())) {
                removeViewHolder(view);
                return;
            }
            CommonViewBindings.setGradientBg(this.binding.levelUpRoot, getSubView(view.getSubViews()));
            initViewBindings(view, bool2);
            setItemsRV(view, bool2);
            fireEventFluxOnDisplay(view);
            changeDataLayoutVisibility(0);
            handleTitleVisibility(0, getSubView(view.getSubViews()));
            SFCacheUtils.Companion companion = SFCacheUtils.INSTANCE;
            net.one97.storefront.modal.sfcommon.View subView2 = getSubView(view.getSubViews());
            if (subView2 == null || (str = subView2.getmViewTag()) == null) {
                str = "";
            }
            Object verticalData = companion.getVerticalData(str);
            net.one97.storefront.modal.sfcommon.View subView3 = getSubView(view.getSubViews());
            Object obj2 = (subView3 == null || (stateMap = subView3.getStateMap()) == null) ? null : stateMap.get(SFConstants.CONGRATS_BANNER_TO_BE_SHOWN);
            boolean zAreEqual = Intrinsics.areEqual(obj2 instanceof Boolean ? (Boolean) obj2 : null, bool2);
            Objects.toString(verticalData);
            if (Intrinsics.areEqual(verticalData, bool2) || zAreEqual) {
                HashMap<Object, Object> stateMap2 = view.getStateMap();
                Intrinsics.checkNotNullExpressionValue(stateMap2, "getStateMap(...)");
                stateMap2.put(SFConstants.CONGRATS_BANNER_TO_BE_SHOWN, Boolean.FALSE);
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: net.one97.storefront.view.viewholder.SvuYQNU
                    @Override // java.lang.Runnable
                    public final void run() {
                        SmartStatus4xnVH.doBinding$lambda$3$lambda$2(this.njNibPNp, view);
                    }
                }, 3000L);
            }
        }
    }

    public final GridLayoutManager getLayoutManager() {
        return (GridLayoutManager) this.layoutManager.getValue();
    }

    public final void itemCtaClick(Item item) {
        if (item != null) {
            Item item2 = new Item();
            item2.setmId(item.getmId());
            ItemCTA cta = item.getCta();
            item2.setUrl(cta != null ? cta.getUrl() : null);
            ItemCTA cta2 = item.getCta();
            item2.setUrlType(cta2 != null ? cta2.getUrlType() : null);
            ItemCTA cta3 = item.getCta();
            item2.setmName(cta3 != null ? cta3.getLabel() : null);
            item2.setPosition(item.getPosition());
            item2.setScreenName(item.getScreenName());
            item2.setVerticalName(item.getVerticalName());
            item2.setTag(item.getTag());
            SFArtifact.getInstance().getCommunicationListener().handleDeepLink(CustomActionHelper.INSTANCE.getHostActivity(this.binding.getRoot().getContext(), this.customAction), item2);
            fireCustomPulseEventOnCTAClick(item2);
        }
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void startShimmer(net.one97.storefront.modal.sfcommon.View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        log("startShimmer");
        Object obj = view.getStateMap().get(SFConstants.SHOW_SHIMMER);
        if (Intrinsics.areEqual(obj instanceof Boolean ? (Boolean) obj : null, Boolean.TRUE)) {
            log("startShimmer inside");
            super.startShimmer(view);
            changeDataLayoutVisibility(4);
            handleTitleVisibility(4, getSubView(view.getSubViews()));
            this.binding.levelUpRv.setVisibility(4);
            this.binding.shimmerLayout.yxejkub();
            this.binding.shimmerLayout.setVisibility(0);
        }
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void stopShimmer(net.one97.storefront.modal.sfcommon.View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        log("stopShimmer");
        super.stopShimmer(view);
        this.binding.shimmerLayout.mTWLV();
        this.binding.shimmerLayout.setVisibility(8);
    }

    private final void log(String msg) {
    }
}
