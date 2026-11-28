package net.one97.storefront.view.adapter;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.databinding.ItemRecoDismissTextBinding;
import net.one97.storefront.modal.reco.DismissRecoAction;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.DataBindingUtils;
import net.one97.storefront.utils.RecoUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u0000 42\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000245B_\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u00126\u0010\u0011\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\n¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001f\u0010 J-\u0010%\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0016¢\u0006\u0004\b%\u0010&J\u001f\u0010%\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b%\u0010'R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010)R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010*RD\u0010\u0011\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010+R\u0016\u0010,\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010.\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u001c\u00102\u001a\b\u0012\u0004\u0012\u000201008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103¨\u00066"}, d2 = {"Lnet/one97/storefront/view/adapter/RecoDismissalAdapter;", "Landroidx/recyclerview/widget/RecyclerView$GU39Hcg;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "", "Lnet/one97/storefront/modal/reco/DismissRecoAction;", "recoDismissalList", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "dismissRecoAction", "", "position", "", "onDismissItemClick", "<init>", "(Ljava/util/List;Lnet/one97/storefront/modal/sfcommon/Item;Lnet/one97/storefront/widgets/callback/CustomAction;Lkotlin/jvm/functions/Function2;)V", "", "isInProgress", "updateLoadingState", "(IZ)V", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "getItemCount", "()I", "holder", "", "", "payloads", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;ILjava/util/List;)V", "(Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;I)V", "Ljava/util/List;", "Lnet/one97/storefront/modal/sfcommon/Item;", "Lnet/one97/storefront/widgets/callback/CustomAction;", "Lkotlin/jvm/functions/Function2;", "loadingPosition", "I", "isApiInProgress", "Z", "", "", "impressionSet", "Ljava/util/Set;", "Companion", "RecoDismissVH", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecoDismissalAdapter extends RecyclerView.GU39Hcg {
    private static final String KEY_IS_CURRENT_STATE_LOADING = "isCurrentStateLoading";
    private final CustomAction customAction;
    private Set<String> impressionSet;
    private boolean isApiInProgress;
    private final Item item;
    private int loadingPosition;
    private final Function2<DismissRecoAction, Integer, Unit> onDismissItemClick;
    private final List<DismissRecoAction> recoDismissalList;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0017J]\u0010!\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b26\u0010 \u001a2\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\r0\u001d¢\u0006\u0004\b!\u0010\"Ju\u0010'\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b26\u0010 \u001a2\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\r0\u001d2\u0006\u0010#\u001a\u00020\u00112\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u0011¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010+R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010,R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010-R\u0018\u0010/\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00061"}, d2 = {"Lnet/one97/storefront/view/adapter/RecoDismissalAdapter$RecoDismissVH;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "Lnet/one97/storefront/databinding/ItemRecoDismissTextBinding;", "viewBinding", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "", "", "impressionSet", "<init>", "(Lnet/one97/storefront/databinding/ItemRecoDismissTextBinding;Lnet/one97/storefront/widgets/callback/CustomAction;Ljava/util/Set;)V", "Landroid/widget/ImageView;", "imageView", "", "startRotationAnimation", "(Landroid/widget/ImageView;)V", "stopRotationAnimation", "", "isThisItemLoading", "updateLoaderState", "(Z)V", "isApiInProgress", "updateAlphaState", "(ZZ)V", "shouldDisable", "Lnet/one97/storefront/modal/reco/DismissRecoAction;", "dismissRecoAction", "", "position", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "onDismissItemClick", "updateClickState", "(ZLnet/one97/storefront/modal/reco/DismissRecoAction;ILkotlin/jvm/functions/Function2;)V", "isLastItem", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "loadingPosition", "bind", "(Lnet/one97/storefront/modal/reco/DismissRecoAction;ILkotlin/jvm/functions/Function2;ZLnet/one97/storefront/modal/sfcommon/Item;IZ)V", "Lnet/one97/storefront/databinding/ItemRecoDismissTextBinding;", "getViewBinding", "()Lnet/one97/storefront/databinding/ItemRecoDismissTextBinding;", "Lnet/one97/storefront/widgets/callback/CustomAction;", "Ljava/util/Set;", "Landroid/animation/ObjectAnimator;", "rotationAnimator", "Landroid/animation/ObjectAnimator;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class RecoDismissVH extends RecyclerView.GMtmhHQ {
        public static final int $stable = 8;
        private final CustomAction customAction;
        private final Set<String> impressionSet;
        private ObjectAnimator rotationAnimator;
        private final ItemRecoDismissTextBinding viewBinding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RecoDismissVH(ItemRecoDismissTextBinding viewBinding, CustomAction customAction, Set<String> impressionSet) {
            super(viewBinding.getRoot());
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            Intrinsics.checkNotNullParameter(impressionSet, "impressionSet");
            this.viewBinding = viewBinding;
            this.customAction = customAction;
            this.impressionSet = impressionSet;
            ConstraintLayout constraintLayout = viewBinding.recoDismissContainer;
            WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
            Context context = viewBinding.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            constraintLayout.setForeground(widgetUtil.setCustomForeground(context, null, customAction));
        }

        private final void startRotationAnimation(ImageView imageView) {
            ObjectAnimator objectAnimator = this.rotationAnimator;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "rotation", 0.0f, 360.0f);
            objectAnimatorOfFloat.setDuration(1000L);
            objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            objectAnimatorOfFloat.setRepeatCount(-1);
            objectAnimatorOfFloat.start();
            this.rotationAnimator = objectAnimatorOfFloat;
        }

        private final void stopRotationAnimation(ImageView imageView) {
            ObjectAnimator objectAnimator = this.rotationAnimator;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            this.rotationAnimator = null;
            imageView.setRotation(0.0f);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void updateClickState$lambda$3(Function2 function2, DismissRecoAction dismissRecoAction, int i10, View view) {
            function2.invoke(dismissRecoAction, Integer.valueOf(i10));
        }

        public final void bind(DismissRecoAction dismissRecoAction, int position, Function2<? super DismissRecoAction, ? super Integer, Unit> onDismissItemClick, boolean isLastItem, Item item, int loadingPosition, boolean isApiInProgress) {
            Intrinsics.checkNotNullParameter(dismissRecoAction, "dismissRecoAction");
            Intrinsics.checkNotNullParameter(onDismissItemClick, "onDismissItemClick");
            Intrinsics.checkNotNullParameter(item, "item");
            TextView tvRecoDismiss = this.viewBinding.tvRecoDismiss;
            Intrinsics.checkNotNullExpressionValue(tvRecoDismiss, "tvRecoDismiss");
            SFPaletteUtility.setSfTextColor(tvRecoDismiss, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.VIEW_TITLE_COLOR, R.color.title_color_regular, dismissRecoAction.getTextColor(), this.customAction));
            this.viewBinding.setDismissAction(dismissRecoAction);
            this.viewBinding.setCustomAction(this.customAction);
            this.viewBinding.vDivider.setVisibility(!isLastItem ? 0 : 8);
            boolean z10 = loadingPosition == position;
            updateLoaderState(z10);
            updateAlphaState(isApiInProgress, z10);
            updateClickState(isApiInProgress, dismissRecoAction, position, onDismissItemClick);
            String label = dismissRecoAction.getLabel();
            if (label == null) {
                label = String.valueOf(position);
            }
            if (this.impressionSet.contains(label)) {
                return;
            }
            RecoUtils.Companion.fireCustomActionEvent$default(RecoUtils.INSTANCE, SFConstants.MENU_OPTION_IMPRESSION, dismissRecoAction.getLabel(), String.valueOf(position + 1), item, null, 16, null);
            this.impressionSet.add(label);
        }

        public final ItemRecoDismissTextBinding getViewBinding() {
            return this.viewBinding;
        }

        public final void updateAlphaState(boolean isApiInProgress, boolean isThisItemLoading) {
            if (!isApiInProgress || isThisItemLoading) {
                this.viewBinding.tvRecoDismiss.setAlpha(1.0f);
                this.viewBinding.recoDismissContainer.setAlpha(1.0f);
            } else {
                this.viewBinding.tvRecoDismiss.setAlpha(0.5f);
                this.viewBinding.recoDismissContainer.setAlpha(1.0f);
                this.viewBinding.imageView2.setAlpha(1.0f);
            }
        }

        public final void updateClickState(boolean shouldDisable, final DismissRecoAction dismissRecoAction, final int position, final Function2<? super DismissRecoAction, ? super Integer, Unit> onDismissItemClick) {
            Intrinsics.checkNotNullParameter(dismissRecoAction, "dismissRecoAction");
            Intrinsics.checkNotNullParameter(onDismissItemClick, "onDismissItemClick");
            if (shouldDisable) {
                this.viewBinding.recoDismissContainer.setClickable(false);
                this.viewBinding.recoDismissContainer.setEnabled(false);
                this.viewBinding.recoDismissContainer.setForeground(null);
            } else {
                this.viewBinding.recoDismissContainer.setClickable(true);
                this.viewBinding.recoDismissContainer.setEnabled(true);
                ItemRecoDismissTextBinding itemRecoDismissTextBinding = this.viewBinding;
                ConstraintLayout constraintLayout = itemRecoDismissTextBinding.recoDismissContainer;
                WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
                Context context = itemRecoDismissTextBinding.getRoot().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                constraintLayout.setForeground(widgetUtil.setCustomForeground(context, null, this.customAction));
            }
            if (shouldDisable) {
                this.viewBinding.recoDismissContainer.setOnClickListener(null);
            } else {
                this.viewBinding.recoDismissContainer.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.adapter.W7Cnq5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        RecoDismissalAdapter.RecoDismissVH.updateClickState$lambda$3(onDismissItemClick, dismissRecoAction, position, view);
                    }
                });
            }
        }

        public final void updateLoaderState(boolean isThisItemLoading) {
            ImageView imageView = (ImageView) this.viewBinding.getRoot().findViewById(R.id.progressIndicator);
            if (isThisItemLoading) {
                this.viewBinding.imageView2.setVisibility(4);
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
                if (imageView != null) {
                    startRotationAnimation(imageView);
                    return;
                }
                return;
            }
            if (imageView != null) {
                stopRotationAnimation(imageView);
            }
            this.viewBinding.imageView2.setVisibility(0);
            if (imageView != null) {
                imageView.setVisibility(8);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RecoDismissalAdapter(List<DismissRecoAction> recoDismissalList, Item item, CustomAction customAction, Function2<? super DismissRecoAction, ? super Integer, Unit> onDismissItemClick) {
        Intrinsics.checkNotNullParameter(recoDismissalList, "recoDismissalList");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(onDismissItemClick, "onDismissItemClick");
        this.recoDismissalList = recoDismissalList;
        this.item = item;
        this.customAction = customAction;
        this.onDismissItemClick = onDismissItemClick;
        this.loadingPosition = -1;
        this.impressionSet = new LinkedHashSet();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.recoDismissalList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int position) {
        Integer dismissType = this.recoDismissalList.get(position).getDismissType();
        return (dismissType != null && dismissType.intValue() == 2) ? 2 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int position, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (!payloads.isEmpty()) {
            if (payloads.get(0) instanceof Bundle) {
                Object obj = payloads.get(0);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.os.Bundle");
                boolean z10 = ((Bundle) obj).getBoolean(KEY_IS_CURRENT_STATE_LOADING, false);
                DismissRecoAction dismissRecoAction = this.recoDismissalList.get(position);
                RecoDismissVH recoDismissVH = (RecoDismissVH) holder;
                boolean z11 = this.loadingPosition == position;
                boolean z12 = this.isApiInProgress;
                if (z10) {
                    recoDismissVH.updateLoaderState(z11);
                    recoDismissVH.updateAlphaState(this.isApiInProgress, z11);
                } else {
                    recoDismissVH.updateAlphaState(z12, z11);
                    recoDismissVH.updateLoaderState(z11);
                }
                recoDismissVH.updateClickState(z12, dismissRecoAction, position, this.onDismissItemClick);
                return;
            }
        }
        super.onBindViewHolder(holder, position, payloads);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        androidx.databinding.VI3TfJlk viewBinding = DataBindingUtils.getViewBinding(parent, R.layout.item_reco_dismiss_text);
        Intrinsics.checkNotNullExpressionValue(viewBinding, "getViewBinding(...)");
        RecoDismissVH recoDismissVH = new RecoDismissVH((ItemRecoDismissTextBinding) viewBinding, this.customAction, this.impressionSet);
        TextView tvRecoDismiss = recoDismissVH.getViewBinding().tvRecoDismiss;
        Intrinsics.checkNotNullExpressionValue(tvRecoDismiss, "tvRecoDismiss");
        SFPaletteUtility.setSfTextColor(tvRecoDismiss, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.VIEW_TITLE_COLOR, R.color.title_color_regular, null, this.customAction));
        View vDivider = recoDismissVH.getViewBinding().vDivider;
        Intrinsics.checkNotNullExpressionValue(vDivider, "vDivider");
        SFPaletteUtility.setSfBorderColor$default(vDivider, SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.DIVIDER_BORDER_COLOR, R.color.color_10101012, null, this.customAction), null, 4, null);
        return recoDismissVH;
    }

    public final void updateLoadingState(int position, boolean isInProgress) {
        int i10 = this.loadingPosition;
        if (!isInProgress) {
            position = -1;
        }
        this.loadingPosition = position;
        this.isApiInProgress = isInProgress;
        if (i10 != position) {
            int itemCount = getItemCount();
            int i11 = 0;
            while (i11 < itemCount) {
                Bundle bundle = new Bundle();
                bundle.putBoolean(KEY_IS_CURRENT_STATE_LOADING, i11 == this.loadingPosition);
                notifyItemChanged(i11, bundle);
                i11++;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ((RecoDismissVH) holder).bind(this.recoDismissalList.get(position), position, this.onDismissItemClick, position == CollectionsKt.getLastIndex(this.recoDismissalList), this.item, this.loadingPosition, this.isApiInProgress);
    }
}
