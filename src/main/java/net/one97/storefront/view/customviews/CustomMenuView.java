package net.one97.storefront.view.customviews;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.ZKBAd;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.client.menusheet.adapter.SFMenuAdapter;
import net.one97.storefront.client.menusheet.model.SFActionModel;
import net.one97.storefront.client.menusheet.model.SFMenuModel;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.databinding.LytCustomMenuViewBinding;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ?\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0011\u0010#\u001a\u00020 8F¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0011\u0010'\u001a\u00020$8F¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lnet/one97/storefront/view/customviews/CustomMenuView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lnet/one97/storefront/client/menusheet/model/SFMenuModel;", "menuModel", "Landroidx/lifecycle/ZKBAd;", "Lnet/one97/storefront/client/menusheet/model/SFActionModel;", "actionObserver", "Landroidx/lifecycle/RkdvoZ;", "lifecycleOwner", "Lkotlin/Function1;", "", "onActionClick", "setupMenu", "(Lnet/one97/storefront/client/menusheet/model/SFMenuModel;Landroidx/lifecycle/ZKBAd;Landroidx/lifecycle/RkdvoZ;Lkotlin/jvm/functions/Function1;)V", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "setCustomAction", "(Lnet/one97/storefront/widgets/callback/CustomAction;)V", "Lnet/one97/storefront/databinding/LytCustomMenuViewBinding;", "binding", "Lnet/one97/storefront/databinding/LytCustomMenuViewBinding;", "Landroid/widget/TextView;", "getDismissCancel", "()Landroid/widget/TextView;", "dismissCancel", "Landroidx/recyclerview/widget/RecyclerView;", "getRvMenu", "()Landroidx/recyclerview/widget/RecyclerView;", "rvMenu", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CustomMenuView extends LinearLayout {
    public static final int $stable = 8;
    private final LytCustomMenuViewBinding binding;
    private CustomAction customAction;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomMenuView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupMenu$lambda$0(SFMenuModel sFMenuModel, Function1 function1, SFActionModel action, int i10) {
        Intrinsics.checkNotNullParameter(action, "action");
        action.setFragmentTag(sFMenuModel.getFragmentTag());
        action.setImpression(false);
        function1.invoke(action);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupMenu$lambda$1(SFMenuModel sFMenuModel, Function1 function1, SFActionModel action, int i10) {
        Intrinsics.checkNotNullParameter(action, "action");
        action.setFragmentTag(sFMenuModel.getFragmentTag());
        action.setImpression(true);
        function1.invoke(action);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupMenu$lambda$3(SFMenuModel sFMenuModel, Function1 function1, View view) {
        sFMenuModel.getCancelModel().setFragmentTag(sFMenuModel.getFragmentTag());
        SFActionModel cancelModel = sFMenuModel.getCancelModel();
        if (cancelModel != null) {
            function1.invoke(cancelModel);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupMenu$lambda$4(Function1 function1, SFActionModel sFActionModel) {
        Intrinsics.checkNotNull(sFActionModel);
        function1.invoke(sFActionModel);
        return Unit.INSTANCE;
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final TextView getDismissCancel() {
        TextView dismissCancel = this.binding.dismissCancel;
        Intrinsics.checkNotNullExpressionValue(dismissCancel, "dismissCancel");
        return dismissCancel;
    }

    public final RecyclerView getRvMenu() {
        RecyclerView rvMenu = this.binding.rvMenu;
        Intrinsics.checkNotNullExpressionValue(rvMenu, "rvMenu");
        return rvMenu;
    }

    public final void setCustomAction(CustomAction customAction) {
        this.customAction = customAction;
    }

    public final void setupMenu(final SFMenuModel menuModel, ZKBAd actionObserver, RkdvoZ lifecycleOwner, final Function1<? super SFActionModel, Unit> onActionClick) {
        Intrinsics.checkNotNullParameter(menuModel, "menuModel");
        Intrinsics.checkNotNullParameter(actionObserver, "actionObserver");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(onActionClick, "onActionClick");
        this.binding.rvMenu.setLayoutManager(new LinearLayoutManager(getContext()));
        this.binding.rvMenu.setAdapter(new SFMenuAdapter(menuModel.getActionModelList(), new Function2() { // from class: net.one97.storefront.view.customviews.MY3jR
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CustomMenuView.setupMenu$lambda$0(menuModel, onActionClick, (SFActionModel) obj, ((Integer) obj2).intValue());
            }
        }, new Function2() { // from class: net.one97.storefront.view.customviews.AAnYcst
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CustomMenuView.setupMenu$lambda$1(menuModel, onActionClick, (SFActionModel) obj, ((Integer) obj2).intValue());
            }
        }, this.customAction));
        this.binding.dismissCancel.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.customviews.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomMenuView.setupMenu$lambda$3(menuModel, onActionClick, view);
            }
        });
        TextView textView = this.binding.dismissCancel;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setTextColor(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR, R.color.title_color_regular, null, this.customAction), false, 4, null));
        TextView textView2 = this.binding.dismissCancel;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        SFPalette.BG bg2 = SFPalette.BG.BOTTOMSHEET_BG_COLOR;
        int i10 = R.color.sf_new_white;
        textView2.setBackgroundTintList(ColorStateList.valueOf(SFPaletteUtility.resolveColor$default(context2, SFPaletteUtility.createSfBgColor(bg2, i10, null, this.customAction), false, 4, null)));
        RecyclerView recyclerView = this.binding.rvMenu;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        recyclerView.setBackgroundTintList(ColorStateList.valueOf(SFPaletteUtility.resolveColor$default(context3, SFPaletteUtility.createSfBgColor(bg2, i10, null, this.customAction), false, 4, null)));
        TextView textView3 = this.binding.dismissCancel;
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        textView3.setForeground(widgetUtil.setCustomForeground(context4, Integer.valueOf(p497q7.LNd998w.osx7Pl0E(12)), this.customAction));
        actionObserver.observe(lifecycleOwner, new CustomMenuView$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: net.one97.storefront.view.customviews.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CustomMenuView.setupMenu$lambda$4(onActionClick, (SFActionModel) obj);
            }
        }));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ CustomMenuView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomMenuView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        LytCustomMenuViewBinding lytCustomMenuViewBindingInflate = LytCustomMenuViewBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(lytCustomMenuViewBindingInflate, "inflate(...)");
        this.binding = lytCustomMenuViewBindingInflate;
    }
}
