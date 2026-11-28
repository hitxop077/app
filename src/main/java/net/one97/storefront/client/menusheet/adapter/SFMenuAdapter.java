package net.one97.storefront.client.menusheet.adapter;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.client.menusheet.adapter.SFMenuAdapter;
import net.one97.storefront.client.menusheet.model.SFActionModel;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.databinding.ItemActionModelTextBinding;
import net.one97.storefront.databinding.ItemActionModelToggleBinding;
import net.one97.storefront.utils.DataBindingUtils;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFCacheUtils;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.widgets.callback.CustomAction;
import p497q7.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0001\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\"#$B\u008f\u0001\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00126\u0010\r\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0006\u00126\u0010\u000e\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0006\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fRD\u0010\r\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010 RD\u0010\u000e\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010 R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010!¨\u0006%"}, d2 = {"Lnet/one97/storefront/client/menusheet/adapter/SFMenuAdapter;", "Landroidx/recyclerview/widget/RecyclerView$GU39Hcg;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "", "Lnet/one97/storefront/client/menusheet/model/SFActionModel;", "sfActionModelList", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "SFActionModel", "", "position", "", "actionModelClickLambda", "actionModelImpressionLambda", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "getItemCount", "()I", "holder", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;I)V", "getItemViewType", "(I)I", "Ljava/util/List;", "Lkotlin/jvm/functions/Function2;", "Lnet/one97/storefront/widgets/callback/CustomAction;", "Companion", "ActionModelVH", "ToggleActionModelVH", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFMenuAdapter extends RecyclerView.GU39Hcg {
    public static final int ITEM_TYPE_TOGGLE = 100;
    public static final String ITEM_TYPE_TOGGLE_STRING = "toggle";
    private final Function2<SFActionModel, Integer, Unit> actionModelClickLambda;
    private final Function2<SFActionModel, Integer, Unit> actionModelImpressionLambda;
    private final CustomAction customAction;
    private final List<SFActionModel> sfActionModelList;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0095\u0001\u0010\u0015\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n26\u0010\u0011\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\n¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00100\f2\u0006\u0010\u0013\u001a\u00020\u001226\u0010\u0014\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\n¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00100\f¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lnet/one97/storefront/client/menusheet/adapter/SFMenuAdapter$ActionModelVH;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "Lnet/one97/storefront/databinding/ItemActionModelTextBinding;", "viewBinding", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "<init>", "(Lnet/one97/storefront/databinding/ItemActionModelTextBinding;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "Lnet/one97/storefront/client/menusheet/model/SFActionModel;", "sfActionModel", "", "position", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "SFActionModel", "", "onDismissItemClick", "", "isLastItem", "impressionCallback", "bind", "(Lnet/one97/storefront/client/menusheet/model/SFActionModel;ILkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function2;)V", "Lnet/one97/storefront/databinding/ItemActionModelTextBinding;", "getViewBinding", "()Lnet/one97/storefront/databinding/ItemActionModelTextBinding;", "Lnet/one97/storefront/widgets/callback/CustomAction;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ActionModelVH extends RecyclerView.GMtmhHQ {
        public static final int $stable = 8;
        private final CustomAction customAction;
        private final ItemActionModelTextBinding viewBinding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ActionModelVH(ItemActionModelTextBinding viewBinding, CustomAction customAction) {
            super(viewBinding.getRoot());
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            this.viewBinding = viewBinding;
            this.customAction = customAction;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(Function2 function2, SFActionModel sFActionModel, int i10, View view) {
            function2.invoke(sFActionModel, Integer.valueOf(i10));
        }

        public final void bind(final SFActionModel sfActionModel, final int position, final Function2<? super SFActionModel, ? super Integer, Unit> onDismissItemClick, boolean isLastItem, Function2<? super SFActionModel, ? super Integer, Unit> impressionCallback) {
            Intrinsics.checkNotNullParameter(sfActionModel, "sfActionModel");
            Intrinsics.checkNotNullParameter(onDismissItemClick, "onDismissItemClick");
            Intrinsics.checkNotNullParameter(impressionCallback, "impressionCallback");
            this.viewBinding.setActionModel(sfActionModel);
            this.viewBinding.setCustomAction(this.customAction);
            this.viewBinding.vDivider.setVisibility(!isLastItem ? 0 : 8);
            this.viewBinding.actionModelContainer.setOnClickListener(new View.OnClickListener() { // from class: rq.RFQ3AA8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SFMenuAdapter.ActionModelVH.bind$lambda$0(onDismissItemClick, sfActionModel, position, view);
                }
            });
            impressionCallback.invoke(sfActionModel, Integer.valueOf(position));
            ItemActionModelTextBinding itemActionModelTextBinding = this.viewBinding;
            TextView textView = itemActionModelTextBinding.tvRecoDismiss;
            Context context = itemActionModelTextBinding.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setTextColor(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR, R.color.title_color_regular, null, this.customAction), false, 4, null));
            ItemActionModelTextBinding itemActionModelTextBinding2 = this.viewBinding;
            View view = itemActionModelTextBinding2.vDivider;
            Context context2 = itemActionModelTextBinding2.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            view.setBackgroundTintList(ColorStateList.valueOf(SFPaletteUtility.resolveColor$default(context2, SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.DIVIDER_BORDER_COLOR, R.color.color_EBEBEB, null, this.customAction), false, 4, null)));
            ItemActionModelTextBinding itemActionModelTextBinding3 = this.viewBinding;
            ConstraintLayout constraintLayout = itemActionModelTextBinding3.actionModelContainer;
            WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
            Context context3 = itemActionModelTextBinding3.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            constraintLayout.setForeground(widgetUtil.setCustomForeground(context3, Integer.valueOf(LNd998w.osx7Pl0E(12)), this.customAction));
        }

        public final CustomAction getCustomAction() {
            return this.customAction;
        }

        public final ItemActionModelTextBinding getViewBinding() {
            return this.viewBinding;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007JW\u0010\u0013\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\b26\u0010\u0011\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0095\u0001\u0010\u0017\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e26\u0010\u0011\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\n2\u0006\u0010\u0015\u001a\u00020\u001226\u0010\u0016\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\n¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lnet/one97/storefront/client/menusheet/adapter/SFMenuAdapter$ToggleActionModelVH;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "Lnet/one97/storefront/databinding/ItemActionModelToggleBinding;", "viewBinding", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "<init>", "(Lnet/one97/storefront/databinding/ItemActionModelToggleBinding;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "Lnet/one97/storefront/client/menusheet/model/SFActionModel;", "sfActionModel", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "SFActionModel", "", "position", "", "onDismissItemClick", "", "getToggleValue", "(Lnet/one97/storefront/client/menusheet/model/SFActionModel;Lkotlin/jvm/functions/Function2;I)Z", "isLastItem", "impressionCallback", "bind", "(Lnet/one97/storefront/client/menusheet/model/SFActionModel;ILkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function2;)V", "Lnet/one97/storefront/databinding/ItemActionModelToggleBinding;", "getViewBinding", "()Lnet/one97/storefront/databinding/ItemActionModelToggleBinding;", "Lnet/one97/storefront/widgets/callback/CustomAction;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ToggleActionModelVH extends RecyclerView.GMtmhHQ {
        public static final int $stable = 8;
        private final CustomAction customAction;
        private final ItemActionModelToggleBinding viewBinding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ToggleActionModelVH(ItemActionModelToggleBinding viewBinding, CustomAction customAction) {
            super(viewBinding.getRoot());
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            this.viewBinding = viewBinding;
            this.customAction = customAction;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(SFActionModel sFActionModel, Function2 function2, int i10, CompoundButton compoundButton, boolean z10) {
            Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
            sFActionModel.setToggleValue(Boolean.valueOf(z10));
            sFActionModel.setToggleFromDefault$storefront_release(false);
            function2.invoke(sFActionModel, Integer.valueOf(i10));
        }

        private final boolean getToggleValue(SFActionModel sfActionModel, Function2<? super SFActionModel, ? super Integer, Unit> onDismissItemClick, int position) {
            String toggleTag = sfActionModel.getToggleTag();
            Boolean toggleValue = sfActionModel.getToggleValue();
            if (toggleTag == null) {
                if (toggleValue != null) {
                    return toggleValue.booleanValue();
                }
                return false;
            }
            Object verticalData = SFCacheUtils.INSTANCE.getVerticalData(toggleTag);
            if (verticalData != null) {
                return SFUtils.INSTANCE.parseObject(verticalData);
            }
            if (toggleValue != null) {
                LogUtils.d("SFMenuAdapter", "default value used from SF BE " + toggleValue + ", providing callback to client");
                onDismissItemClick.invoke(sfActionModel, Integer.valueOf(position));
            }
            if (toggleValue != null) {
                return toggleValue.booleanValue();
            }
            return false;
        }

        public final void bind(final SFActionModel sfActionModel, final int position, final Function2<? super SFActionModel, ? super Integer, Unit> onDismissItemClick, boolean isLastItem, Function2<? super SFActionModel, ? super Integer, Unit> impressionCallback) {
            Intrinsics.checkNotNullParameter(sfActionModel, "sfActionModel");
            Intrinsics.checkNotNullParameter(onDismissItemClick, "onDismissItemClick");
            Intrinsics.checkNotNullParameter(impressionCallback, "impressionCallback");
            this.viewBinding.setActionModel(sfActionModel);
            this.viewBinding.setCustomAction(this.customAction);
            this.viewBinding.vDivider.setVisibility(!isLastItem ? 0 : 8);
            this.viewBinding.toggleButton.setChecked(getToggleValue(sfActionModel, onDismissItemClick, position));
            impressionCallback.invoke(sfActionModel, Integer.valueOf(position));
            this.viewBinding.toggleButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: rq.LNd998w
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                    SFMenuAdapter.ToggleActionModelVH.bind$lambda$0(sfActionModel, onDismissItemClick, position, compoundButton, z10);
                }
            });
            ItemActionModelToggleBinding itemActionModelToggleBinding = this.viewBinding;
            TextView textView = itemActionModelToggleBinding.tvRecoDismiss;
            Context context = itemActionModelToggleBinding.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setTextColor(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR, R.color.title_color_regular, null, this.customAction), false, 4, null));
            ItemActionModelToggleBinding itemActionModelToggleBinding2 = this.viewBinding;
            View view = itemActionModelToggleBinding2.vDivider;
            Context context2 = itemActionModelToggleBinding2.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            view.setBackgroundTintList(ColorStateList.valueOf(SFPaletteUtility.resolveColor$default(context2, SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.DIVIDER_BORDER_COLOR, R.color.color_EBEBEB, null, this.customAction), false, 4, null)));
            ItemActionModelToggleBinding itemActionModelToggleBinding3 = this.viewBinding;
            ConstraintLayout constraintLayout = itemActionModelToggleBinding3.actionModelContainer;
            WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
            Context context3 = itemActionModelToggleBinding3.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            constraintLayout.setForeground(widgetUtil.setCustomForeground(context3, Integer.valueOf(LNd998w.osx7Pl0E(12)), this.customAction));
        }

        public final CustomAction getCustomAction() {
            return this.customAction;
        }

        public final ItemActionModelToggleBinding getViewBinding() {
            return this.viewBinding;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SFMenuAdapter(List<SFActionModel> sfActionModelList, Function2<? super SFActionModel, ? super Integer, Unit> actionModelClickLambda, Function2<? super SFActionModel, ? super Integer, Unit> actionModelImpressionLambda, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(sfActionModelList, "sfActionModelList");
        Intrinsics.checkNotNullParameter(actionModelClickLambda, "actionModelClickLambda");
        Intrinsics.checkNotNullParameter(actionModelImpressionLambda, "actionModelImpressionLambda");
        this.sfActionModelList = sfActionModelList;
        this.actionModelClickLambda = actionModelClickLambda;
        this.actionModelImpressionLambda = actionModelImpressionLambda;
        this.customAction = customAction;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$0(SFMenuAdapter sFMenuAdapter, SFActionModel model, int i10) {
        Intrinsics.checkNotNullParameter(model, "model");
        sFMenuAdapter.actionModelImpressionLambda.invoke(model, Integer.valueOf(i10));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$1(SFMenuAdapter sFMenuAdapter, SFActionModel model, int i10) {
        Intrinsics.checkNotNullParameter(model, "model");
        sFMenuAdapter.actionModelImpressionLambda.invoke(model, Integer.valueOf(i10));
        return Unit.INSTANCE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.sfActionModelList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int position) {
        SFActionModel sFActionModel = (SFActionModel) CollectionsKt.getOrNull(this.sfActionModelList, position);
        if (ITEM_TYPE_TOGGLE_STRING.equals(sFActionModel != null ? sFActionModel.getType() : null)) {
            return 100;
        }
        return super.getItemViewType(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int position) {
        int i10;
        Intrinsics.checkNotNullParameter(holder, "holder");
        SFActionModel sFActionModel = this.sfActionModelList.get(position);
        ActionModelVH actionModelVH = holder instanceof ActionModelVH ? (ActionModelVH) holder : null;
        if (actionModelVH != null) {
            i10 = position;
            actionModelVH.bind(sFActionModel, i10, this.actionModelClickLambda, position == CollectionsKt.getLastIndex(this.sfActionModelList), new Function2() { // from class: rq.MY3jR
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SFMenuAdapter.onBindViewHolder$lambda$0(this.njNibPNp, (SFActionModel) obj, ((Integer) obj2).intValue());
                }
            });
        } else {
            i10 = position;
        }
        ToggleActionModelVH toggleActionModelVH = holder instanceof ToggleActionModelVH ? (ToggleActionModelVH) holder : null;
        if (toggleActionModelVH != null) {
            toggleActionModelVH.bind(sFActionModel, i10, this.actionModelClickLambda, i10 == CollectionsKt.getLastIndex(this.sfActionModelList), new Function2() { // from class: rq.AAnYcst
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SFMenuAdapter.onBindViewHolder$lambda$1(this.njNibPNp, (SFActionModel) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 100) {
            VI3TfJlk viewBinding = DataBindingUtils.getViewBinding(parent, R.layout.item_action_model_toggle);
            Intrinsics.checkNotNullExpressionValue(viewBinding, "getViewBinding(...)");
            return new ToggleActionModelVH((ItemActionModelToggleBinding) viewBinding, this.customAction);
        }
        VI3TfJlk viewBinding2 = DataBindingUtils.getViewBinding(parent, R.layout.item_action_model_text);
        Intrinsics.checkNotNullExpressionValue(viewBinding2, "getViewBinding(...)");
        return new ActionModelVH((ItemActionModelTextBinding) viewBinding2, this.customAction);
    }
}
