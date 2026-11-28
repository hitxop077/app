package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.R;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.databinding.LayoutToggleButtonBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.GaHandler;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0014J\u0010\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001d\u001a\u0004\u0018\u00010\u0011H\u0016J\n\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lnet/one97/storefront/view/viewholder/SFToggleButton;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "viewBinding", "Lnet/one97/storefront/databinding/LayoutToggleButtonBinding;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(Lnet/one97/storefront/databinding/LayoutToggleButtonBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "getViewBinding", "()Lnet/one97/storefront/databinding/LayoutToggleButtonBinding;", "getGaListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "verticalName", "", "screenName", "viewTag", "toggleValue", "", "doBinding", "", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "updateData", "getWidgetViewForTooltip", "Landroid/view/View;", "tooltipType", "getChildVHImageView", "Landroid/widget/ImageView;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFToggleButton extends ClickableRVChildViewHolder {
    public static final int $stable = 8;
    private final CustomAction customAction;
    private final IGAHandlerListener gaListener;
    private String screenName;
    private boolean toggleValue;
    private String verticalName;
    private final LayoutToggleButtonBinding viewBinding;
    private String viewTag;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFToggleButton(LayoutToggleButtonBinding viewBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(viewBinding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        this.viewBinding = viewBinding;
        this.gaListener = iGAHandlerListener;
        this.customAction = customAction;
        viewBinding.darkSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: net.one97.storefront.view.viewholder.EmRtIy
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                SFToggleButton._init_$lambda$0(this.njNibPNp, compoundButton, z10);
            }
        });
        if (StringsKt.equals("v2", getStorefrontUIType(), true)) {
            WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
            RelativeLayout accLlParent = viewBinding.accLlParent;
            Intrinsics.checkNotNullExpressionValue(accLlParent, "accLlParent");
            widgetUtil.setWidgetContainerPadding(accLlParent, widgetUtil.getWLeftRightMarginV2(), widgetUtil.getWLeftRightMarginV2(), widgetUtil.getWLeftRightMarginV2(), widgetUtil.getWLeftRightMarginV2());
            ViewGroup.LayoutParams layoutParams = viewBinding.accLlParent.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.leftMargin = 0;
            marginLayoutParams.rightMargin = 0;
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.bottomMargin = 0;
            viewBinding.accLlParent.setBackground(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(SFToggleButton sFToggleButton, CompoundButton compoundButton, boolean z10) {
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        if (sFToggleButton.toggleValue != z10) {
            GaHandler.getInstance().sendCustomEventGA(sFToggleButton.getContext(), z10 ? SFConstants.TOGGLE_ON : SFConstants.TOGGLE_OFF, sFToggleButton.verticalName, SFConstants.TOGGLE_BUTTON, sFToggleButton.screenName, SFConstants.TOGGLE_BUTTON, SFUtils.getStorefrontUIType(sFToggleButton.customAction));
            SFArtifact.getInstance().getCommunicationListener().setToggleValue(sFToggleButton.getContext(), sFToggleButton.viewTag, z10);
        }
    }

    private final void updateData(View view) {
        this.verticalName = view.getVerticalName();
        this.screenName = view.getGaKey();
        this.viewTag = view.getmViewTag();
        boolean toggleValue = SFArtifact.getInstance().getCommunicationListener().getToggleValue(getContext(), this.viewTag);
        this.toggleValue = toggleValue;
        this.viewBinding.darkSwitch.setChecked(toggleValue);
        int i10 = R.color.color_E0E0E0;
        if (StringsKt.equals("v1", getStorefrontUIType(), true)) {
            RelativeLayout relativeLayout = this.viewBinding.accLlParent;
            WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            MetaLayout metaLayout = view.getmMetaLayout();
            relativeLayout.setBackground(widgetUtil.getWidgetBackground(context, SFSColorUtils.getParsedColor(metaLayout != null ? metaLayout.getmBoundaryColor() : null, this.itemView.getContext(), i10), SFSColorUtils.getParsedColor(null, this.itemView.getContext(), R.color.white), 2));
        } else if (StringsKt.equals("v2", getStorefrontUIType(), true)) {
            RelativeLayout relativeLayout2 = this.viewBinding.accLlParent;
            MetaLayout metaLayout2 = view.getmMetaLayout();
            relativeLayout2.setBackgroundColor(SFSColorUtils.getParsedColor(metaLayout2 != null ? metaLayout2.getBgColor() : null, this.itemView.getContext(), R.color.transparent));
            android.view.View view2 = this.viewBinding.separatorTop;
            MetaLayout metaLayout3 = view.getmMetaLayout();
            view2.setBackgroundColor(SFSColorUtils.getParsedColor(metaLayout3 != null ? metaLayout3.getSeparatorTop() : null, this.itemView.getContext(), i10));
            android.view.View view3 = this.viewBinding.separatorBottom;
            MetaLayout metaLayout4 = view.getmMetaLayout();
            view3.setBackgroundColor(SFSColorUtils.getParsedColor(metaLayout4 != null ? metaLayout4.getSeparatorBottom() : null, this.itemView.getContext(), i10));
        }
        List<Item> items = view.getItems();
        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
        if (items.isEmpty()) {
            return;
        }
        this.viewBinding.darkSwitch.setContentDescription(view.getItems().get(0).getmName());
        this.viewBinding.tvTitle.setImportantForAccessibility(2);
        handleGAImpression(view.getItems().get(0), 0);
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.doBinding(view);
        List<Item> items = view.getItems();
        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
        if (!items.isEmpty() && view.getItems().size() > 0) {
            this.viewBinding.setItem(view.getItems().get(0));
        }
        this.viewBinding.executePendingBindings();
        updateData(view);
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public ImageView getChildVHImageView() {
        LayoutToggleButtonBinding layoutToggleButtonBinding = this.viewBinding;
        if (layoutToggleButtonBinding != null) {
            return layoutToggleButtonBinding.iconIv;
        }
        return null;
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final IGAHandlerListener getGaListener() {
        return this.gaListener;
    }

    public final LayoutToggleButtonBinding getViewBinding() {
        return this.viewBinding;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.view.viewholder.interfaces.IToolTipViewHolder
    public android.view.View getWidgetViewForTooltip(View view, String tooltipType) {
        Intrinsics.checkNotNullParameter(view, "view");
        return Intrinsics.areEqual("highlight", tooltipType) ? this.viewBinding.getRoot() : this.viewBinding.darkSwitch;
    }
}
