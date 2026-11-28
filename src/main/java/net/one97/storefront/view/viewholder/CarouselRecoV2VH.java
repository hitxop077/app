package net.one97.storefront.view.viewholder;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.R;
import net.one97.storefront.databinding.ItemReco4xRvBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.view.adapter.SmartRemainderAdapter;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0014J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0013H\u0002J\b\u0010\u001a\u001a\u00020\u0013H\u0002J\u0018\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001f"}, d2 = {"Lnet/one97/storefront/view/viewholder/CarouselRecoV2VH;", "Lnet/one97/storefront/view/viewholder/SmartRemainderVH;", "binding", "Lnet/one97/storefront/databinding/ItemReco4xRvBinding;", "listener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customActionVar", "Lnet/one97/storefront/widgets/callback/CustomAction;", "type", "", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lnet/one97/storefront/databinding/ItemReco4xRvBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;ILandroid/view/ViewGroup;)V", "getBinding", "()Lnet/one97/storefront/databinding/ItemReco4xRvBinding;", "getListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "doBinding", "", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "handleMoreClick", "textView", "Landroid/view/View;", "startCloseAnimation", "setItem", "setMoreText", "Landroid/widget/TextView;", "newStateExpanded", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CarouselRecoV2VH extends SmartRemainderVH {
    public static final int $stable = 8;
    private final ItemReco4xRvBinding binding;
    private final IGAHandlerListener listener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarouselRecoV2VH(ItemReco4xRvBinding binding, IGAHandlerListener listener, CustomAction customAction, int i10, ViewGroup parent) {
        super(binding, listener, customAction, i10, parent, "v1");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.binding = binding;
        this.listener = listener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setItem() {
        SmartRemainderAdapter smartRemainderAdapter = getSmartRemainderAdapter();
        if (smartRemainderAdapter != null) {
            ArrayList<Item> arrayList = new ArrayList<>();
            ArrayList<Item> filteredList = getFilteredList();
            if (filteredList != null) {
                arrayList.addAll(filteredList);
            }
            smartRemainderAdapter.setItem(arrayList, getView());
        }
    }

    private final void setMoreText(TextView textView, boolean newStateExpanded) {
        Context context = textView.getContext();
        String string = context.getString(R.string.view_all);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = context.getString(R.string.view_less);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        int iBsO5Vo = p497q7.Lx1jI.bsO5Vo(newStateExpanded ? 13 : 20);
        if (newStateExpanded) {
            string = string2;
        }
        textView.setText(string);
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, fc6oya3h.RFQ3AA8.osx7Pl0E(context, newStateExpanded ? R.drawable.reco_show_less_up_arrow : R.drawable.reco_show_more_down_arrow), (Drawable) null);
        textView.setPadding(iBsO5Vo, textView.getPaddingTop(), iBsO5Vo, textView.getPaddingBottom());
    }

    private final void startCloseAnimation() {
        ValueAnimator valueAnimatorOfInt;
        View view = getView();
        if (view != null) {
            valueAnimatorOfInt = ValueAnimator.ofInt(this.binding.accExpandGroup4x.getMeasuredHeight(), view.getMaxItemsShown());
        } else {
            valueAnimatorOfInt = null;
        }
        final ViewGroup.LayoutParams layoutParams = this.binding.accExpandGroup4x.getLayoutParams();
        Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
        if (valueAnimatorOfInt != null) {
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: net.one97.storefront.view.viewholder.Jg4Z0Io9
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    CarouselRecoV2VH.startCloseAnimation$lambda$2(layoutParams, this, valueAnimator);
                }
            });
        }
        if (valueAnimatorOfInt != null) {
            valueAnimatorOfInt.setDuration(1000L);
        }
        if (valueAnimatorOfInt != null) {
            valueAnimatorOfInt.addListener(new AnimatorListenerAdapter() { // from class: net.one97.storefront.view.viewholder.CarouselRecoV2VH.startCloseAnimation.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    SmartRemainderAdapter smartRemainderAdapter = CarouselRecoV2VH.this.getSmartRemainderAdapter();
                    if (smartRemainderAdapter != null) {
                        CarouselRecoV2VH carouselRecoV2VH = CarouselRecoV2VH.this;
                        ViewGroup.LayoutParams layoutParams2 = layoutParams;
                        smartRemainderAdapter.setMaxValue(3);
                        carouselRecoV2VH.setItem();
                        layoutParams2.height = -2;
                        carouselRecoV2VH.getBinding().accExpandGroup4x.setLayoutParams(layoutParams2);
                    }
                    View view2 = CarouselRecoV2VH.this.getView();
                    if (view2 != null) {
                        view2.setViewAlreadyExpanded(false);
                    }
                }
            });
        }
        if (valueAnimatorOfInt != null) {
            valueAnimatorOfInt.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startCloseAnimation$lambda$2(ViewGroup.LayoutParams layoutParams, CarouselRecoV2VH carouselRecoV2VH, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.height = ((Integer) animatedValue).intValue();
        carouselRecoV2VH.binding.accExpandGroup4x.setLayoutParams(layoutParams);
    }

    @Override // net.one97.storefront.view.viewholder.SmartRemainderVH, net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(View view) {
        SmartRemainderAdapter smartRemainderAdapter;
        Intrinsics.checkNotNullParameter(view, "view");
        super.doBinding(view);
        int i10 = 8;
        this.binding.reccoTitle.setVisibility(8);
        String type = view.getType();
        if (type != null && StringsKt.equals(type, ViewHolderFactory.TYPE_RECO_RECHARGE, true) && !view.isViewExpanded() && (smartRemainderAdapter = getSmartRemainderAdapter()) != null) {
            smartRemainderAdapter.setMaxValue(3);
        }
        AppCompatTextView appCompatTextView = this.binding.showMore;
        SmartRemainderAdapter smartRemainderAdapter2 = getSmartRemainderAdapter();
        if ((smartRemainderAdapter2 != null ? smartRemainderAdapter2.getActualCount() : 0) > 3) {
            i10 = 0;
        } else {
            ConstraintLayout constraintLayout = this.binding.accMainLayout;
            constraintLayout.setPadding(constraintLayout.getPaddingLeft(), this.binding.accMainLayout.getPaddingTop(), this.binding.accMainLayout.getPaddingRight(), 0);
        }
        appCompatTextView.setVisibility(i10);
        AppCompatTextView showMore = this.binding.showMore;
        Intrinsics.checkNotNullExpressionValue(showMore, "showMore");
        setMoreText(showMore, view.isViewExpanded());
        this.binding.accExpandGroup4x.measure(0, 0);
        if (view.getMaxItemsShown() == 0) {
            view.setMaxItemsShown(this.binding.accExpandGroup4x.getMeasuredHeight());
        }
        SFUtils sFUtils = SFUtils.INSTANCE;
        CustomAction customAction = getCustomAction();
        RecyclerView accExpandGroup4x = this.binding.accExpandGroup4x;
        Intrinsics.checkNotNullExpressionValue(accExpandGroup4x, "accExpandGroup4x");
        SFUtils.setScrollObserverForImpression$default(sFUtils, customAction, accExpandGroup4x, null, null, 12, null);
    }

    public final ItemReco4xRvBinding getBinding() {
        return this.binding;
    }

    public final IGAHandlerListener getListener() {
        return this.listener;
    }

    @Override // net.one97.storefront.view.viewholder.SmartRemainderVH
    public void handleMoreClick(android.view.View textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        View view = getView();
        boolean zIsViewExpanded = view != null ? view.isViewExpanded() : false;
        boolean z10 = !zIsViewExpanded;
        View view2 = getView();
        if (view2 != null) {
            view2.setExpanded(z10);
        }
        if (textView instanceof TextView) {
            setMoreText((TextView) textView, z10);
        }
        if (zIsViewExpanded) {
            if (getLinearLayoutManager().getChildCount() > 3) {
                startCloseAnimation();
            }
        } else {
            SmartRemainderAdapter smartRemainderAdapter = getSmartRemainderAdapter();
            if (smartRemainderAdapter != null) {
                smartRemainderAdapter.setMaxValue(IntCompanionObject.MAX_VALUE);
                setItem();
            }
        }
    }
}
