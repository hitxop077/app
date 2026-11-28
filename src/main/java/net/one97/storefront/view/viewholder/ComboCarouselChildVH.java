package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.scannpay.BR;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.customviews.SmartTextView;
import net.one97.storefront.databinding.ItemImageBannerComboBinding;
import net.one97.storefront.databinding.ItemImageBannerRectComboBinding;
import net.one97.storefront.databinding.ItemSmartGrpGridComboBinding;
import net.one97.storefront.databinding.LytRvBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.listeners.IOnVisibilityCallback;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.DataBindingUtils;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.RoundedImageViewUtility;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.SmartGroupGridUtil;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.adapter.DiffItemAdapter;
import net.one97.storefront.view.viewbindings.CommonViewBindings;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.ISFContainerDataProvider;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000  2\u00020\u0001:\u0004 !\"#B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u001a\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\u001bJ\u0012\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006$"}, d2 = {"Lnet/one97/storefront/view/viewholder/ComboCarouselChildVH;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "binding", "Lnet/one97/storefront/databinding/LytRvBinding;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "itemViewLayout", "", "viewTypeString", "", "<init>", "(Lnet/one97/storefront/databinding/LytRvBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;ILjava/lang/String;)V", "adapter", "Lnet/one97/storefront/view/viewholder/ComboCarouselChildVH$ItemAdapter;", "getAdapter", "()Lnet/one97/storefront/view/viewholder/ComboCarouselChildVH$ItemAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "mDivider", "Landroid/graphics/drawable/GradientDrawable;", "getMDivider", "()Landroid/graphics/drawable/GradientDrawable;", "setMDivider", "(Landroid/graphics/drawable/GradientDrawable;)V", "getSpanLookup", "getSpanLookup$storefront_release", "doBinding", "", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "Companion", "ItemAdapter", "ComboButtonItemVH", "ComboItemVH", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ComboCarouselChildVH extends ClickableRVChildViewHolder {
    public static final int INTER_RECT_SPACING = 4;

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    private final Lazy adapter;
    private final LytRvBinding binding;
    private final CustomAction customAction;
    private GradientDrawable mDivider;
    private final String viewTypeString;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017¨\u0006\u0019"}, d2 = {"Lnet/one97/storefront/view/viewholder/ComboCarouselChildVH$ComboButtonItemVH;", "Lnet/one97/storefront/view/viewholder/ComboCarouselChildVH$ComboItemVH;", "Landroidx/databinding/VI3TfJlk;", "viewBinding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "", "viewTypeString", "<init>", "(Landroidx/databinding/VI3TfJlk;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;Ljava/lang/String;)V", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "", "position", "", "bindItem", "(Lnet/one97/storefront/modal/sfcommon/Item;Lnet/one97/storefront/modal/sfcommon/View;I)V", "Landroidx/databinding/VI3TfJlk;", "Lnet/one97/storefront/widgets/callback/CustomAction;", "Ljava/lang/String;", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ComboButtonItemVH extends ComboItemVH {
        public static final int COMBO_BUTTON_ITEM_MARGIN = 8;
        public static final int COMBO_BUTTON_WIDTH = 96;
        private final CustomAction customAction;
        private final androidx.databinding.VI3TfJlk viewBinding;
        private final String viewTypeString;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;
        private static final Lazy<Pair<Integer, Integer>> comboButtonDimens$delegate = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.view.viewholder.RkdvoZ
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ComboCarouselChildVH.ComboButtonItemVH.comboButtonDimens_delegate$lambda$2();
            }
        });
        private static final Lazy<Integer> comboButtonVerticalPadding$delegate = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.view.viewholder.IMpOqqn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(ComboCarouselChildVH.ComboButtonItemVH.comboButtonVerticalPadding_delegate$lambda$3());
            }
        });
        private static final Lazy<Integer> comboButtonHPadding$delegate = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.view.viewholder.PGzD6265
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(ComboCarouselChildVH.ComboButtonItemVH.comboButtonHPadding_delegate$lambda$4());
            }
        });

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R'\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001b\u0010\r\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0011\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u0014"}, d2 = {"Lnet/one97/storefront/view/viewholder/ComboCarouselChildVH$ComboButtonItemVH$Companion;", "", "<init>", "()V", "COMBO_BUTTON_WIDTH", "", "COMBO_BUTTON_ITEM_MARGIN", "comboButtonDimens", "Lkotlin/Pair;", "getComboButtonDimens", "()Lkotlin/Pair;", "comboButtonDimens$delegate", "Lkotlin/Lazy;", "comboButtonVerticalPadding", "getComboButtonVerticalPadding", "()I", "comboButtonVerticalPadding$delegate", "comboButtonHPadding", "getComboButtonHPadding", "comboButtonHPadding$delegate", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final Pair<Integer, Integer> getComboButtonDimens() {
                return (Pair) ComboButtonItemVH.comboButtonDimens$delegate.getValue();
            }

            public final int getComboButtonHPadding() {
                return ((Number) ComboButtonItemVH.comboButtonHPadding$delegate.getValue()).intValue();
            }

            public final int getComboButtonVerticalPadding() {
                return ((Number) ComboButtonItemVH.comboButtonVerticalPadding$delegate.getValue()).intValue();
            }

            private Companion() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ComboButtonItemVH(androidx.databinding.VI3TfJlk viewBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, String viewTypeString) {
            super(viewBinding, iGAHandlerListener, customAction, viewTypeString);
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            Intrinsics.checkNotNullParameter(viewTypeString, "viewTypeString");
            this.viewBinding = viewBinding;
            this.customAction = customAction;
            this.viewTypeString = viewTypeString;
            if (viewBinding instanceof ItemSmartGrpGridComboBinding) {
                ItemSmartGrpGridComboBinding itemSmartGrpGridComboBinding = (ItemSmartGrpGridComboBinding) viewBinding;
                LinearLayout linearLayout = itemSmartGrpGridComboBinding.accClParent;
                Companion companion = INSTANCE;
                linearLayout.setLayoutParams(new ViewGroup.LayoutParams(companion.getComboButtonDimens().getFirst().intValue(), companion.getComboButtonDimens().getSecond().intValue()));
                linearLayout.setPadding(companion.getComboButtonHPadding(), companion.getComboButtonVerticalPadding(), companion.getComboButtonHPadding(), 0);
                try {
                    int i10 = R.color.color_DDE5ED;
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setCornerRadius(p497q7.LNd998w.osx7Pl0E(ComboCarouselVHNew.INSTANCE.itemImageCornerRadiusDp(SFUtils.getStorefrontUIType(itemSmartGrpGridComboBinding.getCustomAction()))));
                    gradientDrawable.setColor(fc6oya3h.RFQ3AA8.eLbhX59K(linearLayout.getContext(), R.color.gray_background_color));
                    linearLayout.setForeground(new RippleDrawable(ColorStateList.valueOf(fc6oya3h.RFQ3AA8.eLbhX59K(linearLayout.getContext(), i10)), null, gradientDrawable));
                } catch (Exception e10) {
                    LogUtils.printStackTrace(e10);
                }
                SmartTextView textView = ((ItemSmartGrpGridComboBinding) this.viewBinding).textView;
                Intrinsics.checkNotNullExpressionValue(textView, "textView");
                SFRobotoTextView categoryTitle = ((ItemSmartGrpGridComboBinding) this.viewBinding).categoryTitle;
                Intrinsics.checkNotNullExpressionValue(categoryTitle, "categoryTitle");
                setInitialBackGroud(textView, categoryTitle, this.customAction);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Pair comboButtonDimens_delegate$lambda$2() {
            return new Pair(Integer.valueOf(p497q7.LNd998w.osx7Pl0E(96)), Integer.valueOf(p497q7.LNd998w.osx7Pl0E(92)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int comboButtonHPadding_delegate$lambda$4() {
            return p497q7.LNd998w.osx7Pl0E(14);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int comboButtonVerticalPadding_delegate$lambda$3() {
            return p497q7.LNd998w.osx7Pl0E(10);
        }

        @Override // net.one97.storefront.view.viewholder.ComboCarouselChildVH.ComboItemVH
        public void bindItem(Item item, View view, int position) {
            Intrinsics.checkNotNullParameter(item, "item");
            super.bindItem(item, view, position);
            androidx.databinding.VI3TfJlk vI3TfJlk = this.viewBinding;
            if (vI3TfJlk instanceof ItemSmartGrpGridComboBinding) {
                int i10 = R.color.sf_white;
                int i11 = R.color.color_F5F9FE;
                LinearLayout linearLayout = ((ItemSmartGrpGridComboBinding) vI3TfJlk).accClParent;
                WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Item.LayoutData layout = item.getLayout();
                int parsedColor = SFSColorUtils.getParsedColor(layout != null ? layout.getBorderColor() : null, getContext(), i11);
                Item.LayoutData layout2 = item.getLayout();
                linearLayout.setBackground(widgetUtil.getWidgetBackground(context, parsedColor, SFSColorUtils.getParsedColor(layout2 != null ? layout2.getBgColor() : null, getContext(), i10), 2));
                if (ComboCarouselVHNew.INSTANCE.isV1Chrome(SFUtils.getStorefrontUIType(getmCustomAction()))) {
                    Drawable background = ((ItemSmartGrpGridComboBinding) this.viewBinding).accClParent.getBackground();
                    GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
                    if (gradientDrawable != null) {
                        gradientDrawable.setCornerRadius(p497q7.LNd998w.osx7Pl0E(24));
                    }
                }
                androidx.databinding.VI3TfJlk vI3TfJlk2 = this.viewBinding;
                SmartGroupItemVH.doImageWork(((ItemSmartGrpGridComboBinding) vI3TfJlk2).groupImageView, ((ItemSmartGrpGridComboBinding) vI3TfJlk2).textView, null, item, view, position, getmCustomAction());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010$\u001a\u00020\f2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b$\u0010%J)\u0010*\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J!\u0010,\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b,\u0010-J!\u0010/\u001a\u0004\u0018\u00010.2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b/\u00100J\u0011\u00101\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b1\u00102R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00103R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00104¨\u00065"}, d2 = {"Lnet/one97/storefront/view/viewholder/ComboCarouselChildVH$ComboItemVH;", "Lnet/one97/storefront/view/viewholder/SFItemRVViewHolder;", "Landroidx/databinding/VI3TfJlk;", "viewBinding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "", "viewTypeString", "<init>", "(Landroidx/databinding/VI3TfJlk;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;Ljava/lang/String;)V", "", "applySquareAndRectImageRounding", "(Landroidx/databinding/VI3TfJlk;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "applyV1GridNx2ItemTextStyle", "()V", "applyV1GridNx2ItemRipple", "applyV1SquareAndRectRipple", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "applyV1BannerPlaceholderMeta", "(Lnet/one97/storefront/modal/sfcommon/Item;)V", "applyV1BannerPlaceholderIfMissing", "Landroid/widget/ImageView;", "iv", "removeDefaultCallout", "(Landroid/widget/ImageView;)V", "Lnet/one97/storefront/databinding/ItemSmartGrpGridComboBinding;", "binding", "setContentDescription", "(Lnet/one97/storefront/databinding/ItemSmartGrpGridComboBinding;Lnet/one97/storefront/modal/sfcommon/Item;)V", "Lnet/one97/storefront/customviews/SmartTextView;", "textView", "Lnet/one97/storefront/customviews/SFRobotoTextView;", "categoryTitle", "setInitialBackGroud", "(Lnet/one97/storefront/customviews/SmartTextView;Lnet/one97/storefront/customviews/SFRobotoTextView;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "", "position", "bindItem", "(Lnet/one97/storefront/modal/sfcommon/Item;Lnet/one97/storefront/modal/sfcommon/View;I)V", "handleDeepLink", "(Lnet/one97/storefront/modal/sfcommon/Item;I)V", "Landroid/view/View$OnClickListener;", "getClickListener", "(Lnet/one97/storefront/modal/sfcommon/Item;I)Landroid/view/View$OnClickListener;", "getChildVHImageView", "()Landroid/widget/ImageView;", "Landroidx/databinding/VI3TfJlk;", "Ljava/lang/String;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static class ComboItemVH extends SFItemRVViewHolder {
        public static final int $stable = 8;
        private final androidx.databinding.VI3TfJlk viewBinding;
        private final String viewTypeString;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ComboItemVH(androidx.databinding.VI3TfJlk viewBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, String viewTypeString) {
            super(viewBinding, iGAHandlerListener, customAction);
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            Intrinsics.checkNotNullParameter(viewTypeString, "viewTypeString");
            this.viewBinding = viewBinding;
            this.viewTypeString = viewTypeString;
            viewBinding.setVariable(net.one97.paytm.common.widgets.RFQ3AA8.aXYSYCVY, this);
            if (viewBinding instanceof ItemSmartGrpGridComboBinding) {
                ((ItemSmartGrpGridComboBinding) viewBinding).setCustomAction(customAction);
            }
            applySquareAndRectImageRounding(viewBinding, customAction);
            if (viewTypeString.equals(ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2) && (viewBinding instanceof ItemSmartGrpGridComboBinding)) {
                SmartTextView textView = ((ItemSmartGrpGridComboBinding) viewBinding).textView;
                Intrinsics.checkNotNullExpressionValue(textView, "textView");
                SFRobotoTextView categoryTitle = ((ItemSmartGrpGridComboBinding) viewBinding).categoryTitle;
                Intrinsics.checkNotNullExpressionValue(categoryTitle, "categoryTitle");
                setInitialBackGroud(textView, categoryTitle, customAction);
                return;
            }
            if (viewBinding instanceof ItemImageBannerComboBinding) {
                if (viewTypeString.equals(ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_PORTRAIT)) {
                    ((ItemImageBannerComboBinding) viewBinding).accImage.setLayoutParams(new ViewGroup.LayoutParams(p497q7.LNd998w.osx7Pl0E(BR.viewModel), p497q7.LNd998w.osx7Pl0E(192)));
                    return;
                } else {
                    ((ItemImageBannerComboBinding) viewBinding).accImage.setLayoutParams(new ViewGroup.LayoutParams(p497q7.LNd998w.osx7Pl0E(200), p497q7.LNd998w.osx7Pl0E(192)));
                    return;
                }
            }
            if (viewBinding instanceof ItemImageBannerRectComboBinding) {
                if (viewTypeString.equals(ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_RECT_V2)) {
                    ((ItemImageBannerRectComboBinding) viewBinding).accImage.setLayoutParams(new LinearLayout.LayoutParams(p497q7.LNd998w.osx7Pl0E(200), p497q7.LNd998w.osx7Pl0E(56)));
                } else {
                    ((ItemImageBannerRectComboBinding) viewBinding).accImage.setLayoutParams(new LinearLayout.LayoutParams(p497q7.LNd998w.osx7Pl0E(230), p497q7.LNd998w.osx7Pl0E(92)));
                }
            }
        }

        private final void applySquareAndRectImageRounding(androidx.databinding.VI3TfJlk viewBinding, CustomAction customAction) {
            String storefrontUIType = SFUtils.getStorefrontUIType(customAction);
            ComboCarouselVHNew.Companion companion = ComboCarouselVHNew.INSTANCE;
            int iSquareOrRectImageClipRadiusDp = companion.squareOrRectImageClipRadiusDp(storefrontUIType, this.viewTypeString);
            int iBannerPicassoCornerRadiusDp = companion.bannerPicassoCornerRadiusDp(storefrontUIType, this.viewTypeString);
            if (viewBinding instanceof ItemImageBannerComboBinding) {
                ItemImageBannerComboBinding itemImageBannerComboBinding = (ItemImageBannerComboBinding) viewBinding;
                itemImageBannerComboBinding.setRoundedImageCornerRadius(Integer.valueOf(iSquareOrRectImageClipRadiusDp));
                itemImageBannerComboBinding.setCornerRadius(Integer.valueOf(iBannerPicassoCornerRadiusDp));
            } else if (viewBinding instanceof ItemImageBannerRectComboBinding) {
                ItemImageBannerRectComboBinding itemImageBannerRectComboBinding = (ItemImageBannerRectComboBinding) viewBinding;
                itemImageBannerRectComboBinding.setRoundedImageCornerRadius(Integer.valueOf(iSquareOrRectImageClipRadiusDp));
                itemImageBannerRectComboBinding.setCornerRadius(Integer.valueOf(iBannerPicassoCornerRadiusDp));
            }
        }

        private final void applyV1BannerPlaceholderIfMissing(Item item) {
            ComboCarouselVHNew.Companion companion = ComboCarouselVHNew.INSTANCE;
            if (companion.shouldUseBannerDarkPlaceholder(SFUtils.getStorefrontUIType(getmCustomAction()), this.viewTypeString)) {
                String str = item.getmImageUrl();
                if (str == null || str.length() == 0) {
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    Drawable drawableBannerImagePlaceholder = companion.bannerImagePlaceholder(context, item, getmCustomAction(), SFUtils.getStorefrontUIType(getmCustomAction()), this.viewTypeString);
                    androidx.databinding.VI3TfJlk vI3TfJlk = this.viewBinding;
                    if (vI3TfJlk instanceof ItemImageBannerComboBinding) {
                        ((ItemImageBannerComboBinding) vI3TfJlk).accImage.setImageDrawable(drawableBannerImagePlaceholder);
                    } else if (vI3TfJlk instanceof ItemImageBannerRectComboBinding) {
                        ((ItemImageBannerRectComboBinding) vI3TfJlk).accImage.setImageDrawable(drawableBannerImagePlaceholder);
                    }
                }
            }
        }

        private final void applyV1BannerPlaceholderMeta(Item item) {
            ISFContainerDataProvider isfContainerDataProvider;
            ComboCarouselVHNew.Companion companion = ComboCarouselVHNew.INSTANCE;
            String storefrontUIType = SFUtils.getStorefrontUIType(getmCustomAction());
            String str = this.viewTypeString;
            CustomAction customAction = getmCustomAction();
            companion.applyV1BannerPlaceholderMeta(item, storefrontUIType, str, (customAction == null || (isfContainerDataProvider = customAction.getIsfContainerDataProvider()) == null) ? null : isfContainerDataProvider.getMetaDetails(), getmCustomAction());
        }

        private final void applyV1GridNx2ItemRipple() {
            if (this.viewTypeString.equals(ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2) && (this.viewBinding instanceof ItemSmartGrpGridComboBinding) && !StringsKt.equals("v2", SFUtils.getStorefrontUIType(getmCustomAction()), true)) {
                WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                RippleDrawable customForeground = widgetUtil.setCustomForeground(context, 0, getmCustomAction());
                if (customForeground == null) {
                    return;
                }
                androidx.databinding.VI3TfJlk vI3TfJlk = this.viewBinding;
                Intrinsics.checkNotNull(vI3TfJlk, "null cannot be cast to non-null type net.one97.storefront.databinding.ItemSmartGrpGridComboBinding");
                ItemSmartGrpGridComboBinding itemSmartGrpGridComboBinding = (ItemSmartGrpGridComboBinding) vI3TfJlk;
                itemSmartGrpGridComboBinding.accClParent.setForeground(customForeground);
                itemSmartGrpGridComboBinding.groupImageView.setForeground(customForeground);
            }
        }

        private final void applyV1GridNx2ItemTextStyle() {
            if (this.viewTypeString.equals(ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2) && (this.viewBinding instanceof ItemSmartGrpGridComboBinding)) {
                if (ComboCarouselVHNew.INSTANCE.isV1Chrome(SFUtils.getStorefrontUIType(getmCustomAction()))) {
                    HomeRevampV3 homeRevampV3 = HomeRevampV3.INSTANCE;
                    androidx.databinding.VI3TfJlk vI3TfJlk = this.viewBinding;
                    Intrinsics.checkNotNull(vI3TfJlk, "null cannot be cast to non-null type net.one97.storefront.databinding.ItemSmartGrpGridComboBinding");
                    SFRobotoTextView categoryTitle = ((ItemSmartGrpGridComboBinding) vI3TfJlk).categoryTitle;
                    Intrinsics.checkNotNullExpressionValue(categoryTitle, "categoryTitle");
                    homeRevampV3.setItemTextStyle(categoryTitle, getmCustomAction());
                }
            }
        }

        private final void applyV1SquareAndRectRipple() {
            int iSquareOrRectImageClipRadiusDp = ComboCarouselVHNew.INSTANCE.squareOrRectImageClipRadiusDp(SFUtils.getStorefrontUIType(getmCustomAction()), this.viewTypeString);
            if (iSquareOrRectImageClipRadiusDp <= 0) {
                return;
            }
            WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            RippleDrawable customForeground = widgetUtil.setCustomForeground(context, Integer.valueOf(p497q7.LNd998w.osx7Pl0E(iSquareOrRectImageClipRadiusDp)), getmCustomAction());
            if (customForeground == null) {
                return;
            }
            androidx.databinding.VI3TfJlk vI3TfJlk = this.viewBinding;
            if (vI3TfJlk instanceof ItemImageBannerComboBinding) {
                ((ItemImageBannerComboBinding) vI3TfJlk).accImage.setForeground(customForeground);
            } else if (vI3TfJlk instanceof ItemImageBannerRectComboBinding) {
                ((ItemImageBannerRectComboBinding) vI3TfJlk).accImage.setForeground(customForeground);
            }
        }

        private final void removeDefaultCallout(ImageView iv) {
            androidx.core.view.B7egvu.iQPti(iv, new androidx.core.view.MY3jR() { // from class: net.one97.storefront.view.viewholder.ComboCarouselChildVH$ComboItemVH$removeDefaultCallout$1
                @Override // androidx.core.view.MY3jR
                public void onInitializeAccessibilityNodeInfo(android.view.View host, n61oxo9k.LksRT6 info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.cNOKsX(null);
                }
            });
        }

        private final void setContentDescription(ItemSmartGrpGridComboBinding binding, Item item) {
            HashMap<Object, Object> stateMap;
            Integer num = (Integer) ((item == null || (stateMap = item.getStateMap()) == null) ? null : stateMap.get(SFConstants.COMBO_SUBVIEW_ITEM_INDEX));
            int iIntValue = num != null ? num.intValue() : 0;
            String str = "button in grid, row " + ((iIntValue % 2) + 1) + ", column " + ((iIntValue / 2) + 1);
            String str2 = item.getmName();
            if (str2 == null) {
                str2 = "";
            }
            CommonViewBindings.setAccessibilityItemContentDescription(binding.accClParent, item, str2 + " " + str, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setInitialBackGroud$lambda$8(SmartTextView smartTextView, ComboItemVH comboItemVH) {
            smartTextView.setBackground(SmartGroupGridUtil.setDrawableColor(comboItemVH.getContext().getResources().getColor(R.color.transparent), comboItemVH.getContext()));
        }

        public void bindItem(Item item, View view, int position) {
            Intrinsics.checkNotNullParameter(item, "item");
            item.setGparentPos(view != null ? view.getParentPos() : null);
            Object obj = item.getStateMap().get(SFConstants.COMBO_SUBVIEW_ITEM_INDEX);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            int iIntValue = num != null ? num.intValue() : 0;
            if (this.viewTypeString.equals(ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2)) {
                androidx.databinding.VI3TfJlk vI3TfJlk = this.viewBinding;
                if (vI3TfJlk instanceof ItemSmartGrpGridComboBinding) {
                    SmartGroupItemVH.doImageWork(((ItemSmartGrpGridComboBinding) vI3TfJlk).groupImageView, ((ItemSmartGrpGridComboBinding) vI3TfJlk).textView, null, item, view, position, getmCustomAction());
                    setContentDescription((ItemSmartGrpGridComboBinding) this.viewBinding, item);
                }
            }
            this.viewBinding.setVariable(net.one97.paytm.common.widgets.RFQ3AA8.eLbhX59K, item);
            this.viewBinding.setVariable(net.one97.paytm.common.widgets.RFQ3AA8.zDWsfFRp, Integer.valueOf(position));
            androidx.databinding.VI3TfJlk vI3TfJlk2 = this.viewBinding;
            if (vI3TfJlk2 instanceof ItemSmartGrpGridComboBinding) {
                ((ItemSmartGrpGridComboBinding) vI3TfJlk2).setCustomAction(getmCustomAction());
            }
            applySquareAndRectImageRounding(this.viewBinding, getmCustomAction());
            applyV1BannerPlaceholderMeta(item);
            this.viewBinding.executePendingBindings();
            applyV1BannerPlaceholderIfMissing(item);
            applyV1GridNx2ItemTextStyle();
            applyV1GridNx2ItemRipple();
            applyV1SquareAndRectRipple();
            handleGAImpression(item, iIntValue);
            HashMap<Object, Object> stateMap = item.getStateMap();
            Object obj2 = stateMap != null ? stateMap.get(SFConstants.COMBO_SUBVIEW) : null;
            View view2 = obj2 instanceof View ? (View) obj2 : null;
            if (Intrinsics.areEqual(view2 != null ? view2.getType() : null, this.viewTypeString) && ((this.viewTypeString.equals(ViewHolderFactory.TYPE_COMBO_CAROUSEL_SQUARE) || this.viewTypeString.equals(ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_PORTRAIT)) && (this.viewBinding instanceof ItemImageBannerComboBinding))) {
                HashMap<Object, Object> stateMap2 = item.getStateMap();
                CommonViewBindings.setBannerContentDescription(((ItemImageBannerComboBinding) this.viewBinding).accImage, (Integer) (stateMap2 != null ? stateMap2.get(SFConstants.COMBO_SUBVIEW_ITEM_INDEX) : null), item);
                return;
            }
            if (!Intrinsics.areEqual(view2 != null ? view2.getType() : null, this.viewTypeString) || ((!this.viewTypeString.equals(ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_RECT) && !this.viewTypeString.equals(ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_RECT_V2)) || !(this.viewBinding instanceof ItemImageBannerRectComboBinding))) {
                if (this.viewTypeString.equals(ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_BUTTON)) {
                    androidx.databinding.VI3TfJlk vI3TfJlk3 = this.viewBinding;
                    if (vI3TfJlk3 instanceof ItemSmartGrpGridComboBinding) {
                        setContentDescription((ItemSmartGrpGridComboBinding) vI3TfJlk3, item);
                        return;
                    }
                    return;
                }
                return;
            }
            HashMap<Object, Object> stateMap3 = item.getStateMap();
            Integer num2 = (Integer) (stateMap3 != null ? stateMap3.get(SFConstants.COMBO_SUBVIEW_ITEM_INDEX) : null);
            int iIntValue2 = num2 != null ? num2.intValue() : 0;
            RoundedImageViewUtility roundedImageViewUtility = ((ItemImageBannerRectComboBinding) this.viewBinding).accImage;
            int i10 = iIntValue2 + 1;
            List<Item> list = view2.mItems;
            roundedImageViewUtility.setContentDescription("Banner " + i10 + " button  row " + i10 + " in grid " + (list != null ? Integer.valueOf(list.size()) : null) + " rows one column");
            RoundedImageViewUtility accImage = ((ItemImageBannerRectComboBinding) this.viewBinding).accImage;
            Intrinsics.checkNotNullExpressionValue(accImage, "accImage");
            removeDefaultCallout(accImage);
        }

        @Override // net.one97.storefront.view.viewholder.SFItemRVViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
        public ImageView getChildVHImageView() {
            androidx.databinding.VI3TfJlk vI3TfJlk = this.viewBinding;
            if (vI3TfJlk instanceof ItemSmartGrpGridComboBinding) {
                return ((ItemSmartGrpGridComboBinding) vI3TfJlk).groupImageView;
            }
            if (vI3TfJlk instanceof ItemImageBannerComboBinding) {
                return ((ItemImageBannerComboBinding) vI3TfJlk).accImage;
            }
            if (vI3TfJlk instanceof ItemImageBannerRectComboBinding) {
                return ((ItemImageBannerRectComboBinding) vI3TfJlk).accImage;
            }
            return null;
        }

        @Override // net.one97.storefront.view.viewholder.SFItemRVViewHolder, net.one97.storefront.view.viewholder.ClickableRVChildViewHolder
        public android.view.View.OnClickListener getClickListener(final Item item, final int position) {
            Intrinsics.checkNotNullParameter(item, "item");
            return new android.view.View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.ComboCarouselChildVH$ComboItemVH$getClickListener$1
                @Override // android.view.View.OnClickListener
                public void onClick(android.view.View view) {
                    item.getParentType();
                    this.handleDeepLink(item, position);
                }
            };
        }

        @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder
        public void handleDeepLink(Item item, int position) {
            HashMap<Object, Object> stateMap;
            Object obj = (item == null || (stateMap = item.getStateMap()) == null) ? null : stateMap.get(SFConstants.COMBO_SUBVIEW_ITEM_INDEX);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            if (num != null) {
                position = num.intValue();
            }
            super.handleDeepLink(item, position);
        }

        public final void setInitialBackGroud(final SmartTextView textView, SFRobotoTextView categoryTitle, CustomAction customAction) {
            Intrinsics.checkNotNullParameter(textView, "textView");
            Intrinsics.checkNotNullParameter(categoryTitle, "categoryTitle");
            textView.setOnVisibilityCallback(new IOnVisibilityCallback() { // from class: net.one97.storefront.view.viewholder.AliKj1I
                @Override // net.one97.storefront.listeners.IOnVisibilityCallback
                public final void onVisibilityVisible() {
                    ComboCarouselChildVH.ComboItemVH.setInitialBackGroud$lambda$8(textView, this);
                }
            });
            if (customAction != null && customAction.getIsfContainerDataProvider() != null) {
                ISFContainerDataProvider isfContainerDataProvider = customAction.getIsfContainerDataProvider();
                if ("v2".equals(isfContainerDataProvider != null ? isfContainerDataProvider.getStorefrontUIType() : null)) {
                    ExtensionUtils.INSTANCE.setCustomFont(categoryTitle, textView.getContext(), SFConstants.INTER_MEDIUM);
                    return;
                }
            }
            if (ComboCarouselVHNew.INSTANCE.isV1Chrome(SFUtils.getStorefrontUIType(customAction))) {
                HomeRevampV3.INSTANCE.setItemTextStyle(categoryTitle, customAction);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\bH\u0016J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\bH\u0016J\b\u0010\u0015\u001a\u00020\bH\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lnet/one97/storefront/view/viewholder/ComboCarouselChildVH$ItemAdapter;", "Lnet/one97/storefront/view/adapter/DiffItemAdapter;", "Lnet/one97/storefront/view/viewholder/ComboCarouselChildVH$ComboItemVH;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "itemViewLayout", "", "viewTypeString", "", "<init>", "(Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;ILjava/lang/String;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "", "holder", "position", "getItemCount", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ItemAdapter extends DiffItemAdapter<ComboItemVH> {
        public static final int $stable = 8;
        private final CustomAction customAction;
        private final IGAHandlerListener gaListener;
        private final int itemViewLayout;
        private final String viewTypeString;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemAdapter(IGAHandlerListener iGAHandlerListener, CustomAction customAction, int i10, String viewTypeString) {
            super(null, 1, null);
            Intrinsics.checkNotNullParameter(viewTypeString, "viewTypeString");
            this.gaListener = iGAHandlerListener;
            this.customAction = customAction;
            this.itemViewLayout = i10;
            this.viewTypeString = viewTypeString;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemCount() {
            return getItems().size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public void onBindViewHolder(ComboItemVH holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            holder.bindItem(getItems().get(position), getView(), position);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public ComboItemVH onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            if (StringsKt.equals(ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_BUTTON, this.viewTypeString, false)) {
                androidx.databinding.VI3TfJlk viewBinding = DataBindingUtils.getViewBinding(parent, this.itemViewLayout);
                Intrinsics.checkNotNullExpressionValue(viewBinding, "getViewBinding(...)");
                return new ComboButtonItemVH(viewBinding, this.gaListener, this.customAction, this.viewTypeString);
            }
            androidx.databinding.VI3TfJlk viewBinding2 = DataBindingUtils.getViewBinding(parent, this.itemViewLayout);
            Intrinsics.checkNotNullExpressionValue(viewBinding2, "getViewBinding(...)");
            return new ComboItemVH(viewBinding2, this.gaListener, this.customAction, this.viewTypeString);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComboCarouselChildVH(LytRvBinding binding, final IGAHandlerListener iGAHandlerListener, CustomAction customAction, final int i10, String viewTypeString) {
        super(binding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(viewTypeString, "viewTypeString");
        this.binding = binding;
        this.customAction = customAction;
        this.viewTypeString = viewTypeString;
        this.adapter = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.view.viewholder.LksRT6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ComboCarouselChildVH.adapter_delegate$lambda$0(iGAHandlerListener, this, i10);
            }
        });
        final int itemLeftMargin = (int) WidgetUtil.INSTANCE.getItemLeftMargin();
        RecyclerView recyclerView = binding.accRvThinBanner;
        GridLayoutManager gridLayoutManager = new GridLayoutManager(binding.getRoot().getContext(), 6, 0, false);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.AAnYcst() { // from class: net.one97.storefront.view.viewholder.ComboCarouselChildVH$1$1
            @Override // androidx.recyclerview.widget.GridLayoutManager.AAnYcst
            public int getSpanSize(int position) {
                ComboCarouselChildVH comboCarouselChildVH = this.this$0;
                return comboCarouselChildVH.getSpanLookup$storefront_release(comboCarouselChildVH.viewTypeString);
            }
        });
        if (viewTypeString.equals(ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_RECT)) {
            binding.accRvThinBanner.addItemDecoration(new RecyclerView.U080F() { // from class: net.one97.storefront.view.viewholder.ComboCarouselChildVH$1$2
                @Override // androidx.recyclerview.widget.RecyclerView.U080F
                public void getItemOffsets(Rect outRect, android.view.View view, RecyclerView parent, RecyclerView.IMpOqqn state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childLayoutPosition = parent.getChildLayoutPosition(view);
                    if (childLayoutPosition % 2 == 1) {
                        outRect.top = p497q7.LNd998w.osx7Pl0E(4);
                    }
                    if (childLayoutPosition > 1) {
                        outRect.left = itemLeftMargin;
                    }
                }
            });
        } else if (viewTypeString.equals(ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_RECT_V2)) {
            binding.accRvThinBanner.addItemDecoration(new RecyclerView.U080F() { // from class: net.one97.storefront.view.viewholder.ComboCarouselChildVH$1$3
                @Override // androidx.recyclerview.widget.RecyclerView.U080F
                public void getItemOffsets(Rect outRect, android.view.View view, RecyclerView parent, RecyclerView.IMpOqqn state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childLayoutPosition = parent.getChildLayoutPosition(view);
                    int i11 = childLayoutPosition % 3;
                    if (i11 == 0) {
                        outRect.bottom = p497q7.LNd998w.osx7Pl0E(4) * 2;
                    } else if (i11 == 1) {
                        outRect.top = p497q7.LNd998w.osx7Pl0E(4);
                        outRect.bottom = p497q7.LNd998w.osx7Pl0E(4);
                    } else {
                        outRect.top = p497q7.LNd998w.osx7Pl0E(4) * 2;
                    }
                    if (childLayoutPosition > 2) {
                        outRect.left = itemLeftMargin;
                    }
                }
            });
        } else if (viewTypeString.equals(ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2)) {
            this.mDivider = (GradientDrawable) fc6oya3h.RFQ3AA8.osx7Pl0E(binding.getRoot().getContext(), R.drawable.item_combo_divider);
            final int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(1);
            binding.accRvThinBanner.addItemDecoration(new RecyclerView.U080F() { // from class: net.one97.storefront.view.viewholder.ComboCarouselChildVH$1$4
                @Override // androidx.recyclerview.widget.RecyclerView.U080F
                public void onDrawOver(Canvas c10, RecyclerView parent, RecyclerView.IMpOqqn state) {
                    Intrinsics.checkNotNullParameter(c10, "c");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.onDrawOver(c10, parent, state);
                    int childCount = parent.getChildCount() - 1;
                    if (childCount < 0) {
                        return;
                    }
                    int i11 = 0;
                    while (true) {
                        if (i11 % 2 == 1) {
                            android.view.View childAt = parent.getChildAt(i11);
                            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                            int top = childAt.getTop();
                            GradientDrawable mDivider = this.this$0.getMDivider();
                            int intrinsicHeight = (mDivider != null ? mDivider.getIntrinsicHeight() : 0) + top;
                            int paddingLeft = parent.getPaddingLeft() + iOsx7Pl0E;
                            int width = (parent.getWidth() - parent.getPaddingRight()) - iOsx7Pl0E;
                            GradientDrawable mDivider2 = this.this$0.getMDivider();
                            if (mDivider2 != null) {
                                mDivider2.setBounds(paddingLeft, top, width, intrinsicHeight);
                            }
                            GradientDrawable mDivider3 = this.this$0.getMDivider();
                            if (mDivider3 != null) {
                                mDivider3.draw(c10);
                            }
                        }
                        if (i11 > 1) {
                            android.view.View childAt2 = parent.getChildAt(i11);
                            Intrinsics.checkNotNullExpressionValue(childAt2, "getChildAt(...)");
                            int left = childAt2.getLeft();
                            GradientDrawable mDivider4 = this.this$0.getMDivider();
                            int intrinsicWidth = (mDivider4 != null ? mDivider4.getIntrinsicWidth() : 0) + left;
                            int paddingTop = parent.getPaddingTop() + iOsx7Pl0E;
                            int height = (parent.getHeight() - parent.getPaddingBottom()) - iOsx7Pl0E;
                            GradientDrawable mDivider5 = this.this$0.getMDivider();
                            if (mDivider5 != null) {
                                mDivider5.setBounds(left, paddingTop, intrinsicWidth, height);
                            }
                            GradientDrawable mDivider6 = this.this$0.getMDivider();
                            if (mDivider6 != null) {
                                mDivider6.draw(c10);
                            }
                        }
                        if (i11 == childCount) {
                            return;
                        } else {
                            i11++;
                        }
                    }
                }
            });
        } else if (ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2_BUTTON.equals(viewTypeString)) {
            binding.accRvThinBanner.addItemDecoration(new RecyclerView.U080F() { // from class: net.one97.storefront.view.viewholder.ComboCarouselChildVH$1$5
                @Override // androidx.recyclerview.widget.RecyclerView.U080F
                public void getItemOffsets(Rect outRect, android.view.View view, RecyclerView parent, RecyclerView.IMpOqqn state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childLayoutPosition = parent.getChildLayoutPosition(view);
                    if (childLayoutPosition % 2 == 1) {
                        outRect.top = p497q7.LNd998w.osx7Pl0E(4);
                    }
                    if (childLayoutPosition > 1) {
                        outRect.left = p497q7.LNd998w.osx7Pl0E(8);
                    }
                }
            });
        } else {
            binding.accRvThinBanner.addItemDecoration(new RecyclerView.U080F() { // from class: net.one97.storefront.view.viewholder.ComboCarouselChildVH$1$6
                @Override // androidx.recyclerview.widget.RecyclerView.U080F
                public void getItemOffsets(Rect outRect, android.view.View view, RecyclerView parent, RecyclerView.IMpOqqn state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    if (parent.getChildLayoutPosition(view) > 0) {
                        outRect.left = itemLeftMargin;
                    }
                }
            });
        }
        recyclerView.setLayoutManager(gridLayoutManager);
        binding.accRvThinBanner.setAdapter(getAdapter());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ItemAdapter adapter_delegate$lambda$0(IGAHandlerListener iGAHandlerListener, ComboCarouselChildVH comboCarouselChildVH, int i10) {
        return new ItemAdapter(iGAHandlerListener, comboCarouselChildVH.customAction, i10, comboCarouselChildVH.viewTypeString);
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(View view) {
        super.doBinding(view);
        if (ViewHolderFactory.TYPE_COMBO_CAROUSEL_NX2.equals(this.viewTypeString)) {
            String storefrontUIType = SFUtils.getStorefrontUIType(this.customAction);
            MetaLayout metaLayout = view != null ? view.getmMetaLayout() : null;
            RecyclerView recyclerView = this.binding.accRvThinBanner;
            WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ComboCarouselVHNew.Companion companion = ComboCarouselVHNew.INSTANCE;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            int iNx2DividerColor = companion.nx2DividerColor(context2, storefrontUIType, metaLayout != null ? metaLayout.getmBoundaryColor() : null, this.customAction);
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            recyclerView.setBackground(widgetUtil.getWidgetBackground(context, iNx2DividerColor, companion.nx2CardBgColor(context3, storefrontUIType, metaLayout != null ? metaLayout.getBgColor() : null, this.customAction), 2));
            if (companion.isV1Chrome(storefrontUIType)) {
                Drawable background = this.binding.accRvThinBanner.getBackground();
                GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
                if (gradientDrawable != null) {
                    gradientDrawable.setCornerRadius(p497q7.LNd998w.osx7Pl0E(24));
                }
            }
            GradientDrawable gradientDrawable2 = this.mDivider;
            if (gradientDrawable2 != null) {
                gradientDrawable2.clearColorFilter();
                Context context4 = getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                gradientDrawable2.setColor(companion.nx2DividerColor(context4, storefrontUIType, metaLayout != null ? metaLayout.getmBoundaryColor() : null, this.customAction));
            }
        }
        if (view != null) {
            DiffItemAdapter.updateItems$default(getAdapter(), view.getItems(), view, null, 4, null);
        }
    }

    public final ItemAdapter getAdapter() {
        return (ItemAdapter) this.adapter.getValue();
    }

    public final GradientDrawable getMDivider() {
        return this.mDivider;
    }

    public final int getSpanLookup$storefront_release(String itemViewLayout) {
        Intrinsics.checkNotNullParameter(itemViewLayout, "itemViewLayout");
        return ComboCarouselVHNew.INSTANCE.getSpanLookup(itemViewLayout);
    }

    public final void setMDivider(GradientDrawable gradientDrawable) {
        this.mDivider = gradientDrawable;
    }
}
