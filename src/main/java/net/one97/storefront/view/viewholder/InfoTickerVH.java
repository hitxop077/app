package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ViewFlipper;
import android.widget.ViewSwitcher;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.common.ViewUtils;
import net.one97.storefront.databinding.SfLayoutInfoTickerBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001d\u0010\u0018J\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001e\u0010\u0018J\u0011\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0011\u0010\"\u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b\"\u0010!J\u0011\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b$\u0010%J\u0011\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b'\u0010(J\u0011\u0010)\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b)\u0010\u0018J\u0011\u0010*\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b*\u0010%J\u0011\u0010+\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b+\u0010\u0018J\u0011\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b-\u0010.J\u0011\u0010/\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b/\u0010%J\u0011\u00101\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\b1\u00102J\u0011\u00103\u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b3\u0010!J\u0011\u00104\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b4\u0010%J\u0011\u00105\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b5\u0010%J\u0011\u00106\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\b6\u00102J\u0011\u00107\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b7\u0010%J!\u0010;\u001a\u00020\n2\u0006\u00109\u001a\u0002082\b\u0010:\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b;\u0010<J\u001f\u0010@\u001a\u00020\n2\u0006\u0010>\u001a\u00020=2\u0006\u0010?\u001a\u00020=H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bC\u0010DJ\r\u0010E\u001a\u00020B¢\u0006\u0004\bE\u0010DJ\u0017\u0010G\u001a\u00020\n2\u0006\u0010F\u001a\u00020\u001fH\u0016¢\u0006\u0004\bG\u0010HJ\u0017\u0010G\u001a\u00020\n2\u0006\u0010F\u001a\u00020\u0016H\u0016¢\u0006\u0004\bG\u0010IJ/\u0010M\u001a\u00020\n2\u0006\u00109\u001a\u0002082\u0006\u0010F\u001a\u00020\u001f2\u0006\u0010J\u001a\u00020B2\u0006\u0010L\u001a\u00020KH\u0016¢\u0006\u0004\bM\u0010NJ'\u0010M\u001a\u00020\n2\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u00020\u00162\u0006\u0010J\u001a\u00020BH\u0016¢\u0006\u0004\bM\u0010OJ'\u0010M\u001a\u00020\n2\u0006\u00109\u001a\u0002082\u0006\u0010P\u001a\u00020&2\u0006\u0010J\u001a\u00020BH\u0016¢\u0006\u0004\bM\u0010QJ\u000f\u0010S\u001a\u00020RH\u0016¢\u0006\u0004\bS\u0010TR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010UR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010VR\u0018\u0010X\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010Y¨\u0006Z"}, d2 = {"Lnet/one97/storefront/view/viewholder/InfoTickerVH;", "Lnet/one97/storefront/view/viewholder/InfoBar2xVH;", "Landroidx/databinding/VI3TfJlk;", "childBinding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "<init>", "(Landroidx/databinding/VI3TfJlk;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "", "updateWidgetForDarkType", "()V", "Lnet/one97/storefront/modal/sfcommon/MetaLayout;", "it", "updateWidget", "(Lnet/one97/storefront/modal/sfcommon/MetaLayout;)V", "Landroid/view/View;", "getDivider", "()Landroid/view/View;", "getBinding", "()Landroidx/databinding/VI3TfJlk;", "Landroid/view/ViewGroup;", "getParentViewGroup", "()Landroid/view/ViewGroup;", "", "getEventAction", "()Ljava/lang/String;", "getClickEventName", "getLLRoot", "getChildOne", "Landroid/widget/TextView;", "getLabel", "()Landroid/widget/TextView;", "getLabelTwo", "Landroid/widget/ImageView;", "getIcon", "()Landroid/widget/ImageView;", "Landroid/widget/ViewFlipper;", "getViewFlipperLeft", "()Landroid/widget/ViewFlipper;", "getLlChildOne", "getLlIconTwo", "getLlChildTwo", "Landroid/widget/ViewSwitcher;", "getViewSwitcherFlipTwo", "()Landroid/widget/ViewSwitcher;", "getIconTwo", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getFlipLlChildTwo", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "getFlipLabelTwo", "getChevronTwo", "getIconTwoRight", "getFlipChildTwo", "getFlipIconTwo", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "viewGroup", "setPillBG", "(Lnet/one97/storefront/modal/sfcommon/Item;Landroid/view/ViewGroup;)V", "Landroid/graphics/drawable/GradientDrawable;", "shape", "gd", "setBG", "(Landroid/graphics/drawable/GradientDrawable;Landroid/graphics/drawable/GradientDrawable;)V", "", "getDefaultBgColor", "()I", "getDefaultPillBgColor", "label", "updateForeground", "(Landroid/widget/TextView;)V", "(Landroid/view/ViewGroup;)V", "pos", "", SFConstants.LEFT, "settingClick", "(Lnet/one97/storefront/modal/sfcommon/Item;Landroid/widget/TextView;IZ)V", "(Lnet/one97/storefront/modal/sfcommon/Item;Landroid/view/ViewGroup;I)V", "viewFlipper", "(Lnet/one97/storefront/modal/sfcommon/Item;Landroid/widget/ViewFlipper;I)V", "", "getRadius", "()F", "Landroidx/databinding/VI3TfJlk;", "Lnet/one97/storefront/widgets/callback/CustomAction;", "Lnet/one97/storefront/databinding/SfLayoutInfoTickerBinding;", "sfTickerBinding", "Lnet/one97/storefront/databinding/SfLayoutInfoTickerBinding;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InfoTickerVH extends InfoBar2xVH {
    public static final int $stable = 8;
    private final androidx.databinding.VI3TfJlk childBinding;
    private final CustomAction customAction;
    private SfLayoutInfoTickerBinding sfTickerBinding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfoTickerVH(androidx.databinding.VI3TfJlk childBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(childBinding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(childBinding, "childBinding");
        this.childBinding = childBinding;
        this.customAction = customAction;
        if (childBinding instanceof SfLayoutInfoTickerBinding) {
            this.sfTickerBinding = (SfLayoutInfoTickerBinding) childBinding;
        }
    }

    @Override // net.one97.storefront.view.viewholder.InfoBar2xVH
    public androidx.databinding.VI3TfJlk getBinding() {
        SfLayoutInfoTickerBinding sfLayoutInfoTickerBinding = this.sfTickerBinding;
        if (sfLayoutInfoTickerBinding != null) {
            return sfLayoutInfoTickerBinding;
        }
        return null;
    }

    @Override // net.one97.storefront.view.viewholder.InfoBar2xVH
    public ImageView getChevronTwo() {
        SfLayoutInfoTickerBinding sfLayoutInfoTickerBinding = this.sfTickerBinding;
        if (sfLayoutInfoTickerBinding != null) {
            return sfLayoutInfoTickerBinding.flipChevronTwo;
        }
        return null;
    }

    @Override // net.one97.storefront.view.viewholder.InfoBar2xVH
    public ViewGroup getChildOne() {
        SfLayoutInfoTickerBinding sfLayoutInfoTickerBinding = this.sfTickerBinding;
        if (sfLayoutInfoTickerBinding != null) {
            return sfLayoutInfoTickerBinding.llChildOne;
        }
        return null;
    }

    @Override // net.one97.storefront.view.viewholder.InfoBar2xVH
    public String getClickEventName() {
        return GAUtil.INFO_TICKER_RIGHT_SECONDARY_CLICK;
    }

    @Override // net.one97.storefront.view.viewholder.InfoBar2xVH
    public int getDefaultBgColor() {
        return R.color.color_ffffff;
    }

    public final int getDefaultPillBgColor() {
        return R.color.color_F3F6F9;
    }

    @Override // net.one97.storefront.view.viewholder.InfoBar2xVH
    public View getDivider() {
        return null;
    }

    @Override // net.one97.storefront.view.viewholder.InfoBar2xVH
    public String getEventAction() {
        return GAUtil.INFO_TICKER_ANIMATION_PLAYED;
    }

    @Override // net.one97.storefront.view.viewholder.InfoBar2xVH
    public ConstraintLayout getFlipChildTwo() {
        SfLayoutInfoTickerBinding sfLayoutInfoTickerBinding = this.sfTickerBinding;
        if (sfLayoutInfoTickerBinding != null) {
            return sfLayoutInfoTickerBinding.flipLlChildTwo;
        }
        return null;
    }

    @Override // net.one97.storefront.view.viewholder.InfoBar2xVH
    public ImageView getFlipIconTwo() {
        SfLayoutInfoTickerBinding sfLayoutInfoTickerBinding = this.sfTickerBinding;
        if (sfLayoutInfoTickerBinding != null) {
            return sfLayoutInfoTickerBinding.flipIconTwo;
        }
        return null;
    }

    @Override // net.one97.storefront.view.viewholder.InfoBar2xVH
    public TextView getFlipLabelTwo() {
        SfLayoutInfoTickerBinding sfLayoutInfoTickerBinding = this.sfTickerBinding;
        if (sfLayoutInfoTickerBinding != null) {
            return sfLayoutInfoTickerBinding.flipLabelTwo;
        }
        return null;
    }

    @Override // net.one97.storefront.view.viewholder.InfoBar2xVH
    public ConstraintLayout getFlipLlChildTwo() {
        SfLayoutInfoTickerBinding sfLayoutInfoTickerBinding = this.sfTickerBinding;
        if (sfLayoutInfoTickerBinding != null) {
            return sfLayoutInfoTickerBinding.flipLlChildTwo;
        }
        return null;
    }

    @Override // net.one97.storefront.view.viewholder.InfoBar2xVH
    public ImageView getIcon() {
        SfLayoutInfoTickerBinding sfLayoutInfoTickerBinding = this.sfTickerBinding;
        if (sfLayoutInfoTickerBinding != null) {
            return sfLayoutInfoTickerBinding.icon;
        }
        return null;
    }

    @Override // net.one97.storefront.view.viewholder.InfoBar2xVH
    public ImageView getIconTwo() {
        SfLayoutInfoTickerBinding sfLayoutInfoTickerBinding = this.sfTickerBinding;
        if (sfLayoutInfoTickerBinding != null) {
            return sfLayoutInfoTickerBinding.iconTwo;
        }
        return null;
    }

    @Override // net.one97.storefront.view.viewholder.InfoBar2xVH
    public ImageView getIconTwoRight() {
        SfLayoutInfoTickerBinding sfLayoutInfoTickerBinding = this.sfTickerBinding;
        if (sfLayoutInfoTickerBinding != null) {
            return sfLayoutInfoTickerBinding.iconTwoRight;
        }
        return null;
    }

    @Override // net.one97.storefront.view.viewholder.InfoBar2xVH
    public ViewGroup getLLRoot() {
        SfLayoutInfoTickerBinding sfLayoutInfoTickerBinding = this.sfTickerBinding;
        if (sfLayoutInfoTickerBinding != null) {
            return sfLayoutInfoTickerBinding.llRoot;
        }
        return null;
    }

    @Override // net.one97.storefront.view.viewholder.InfoBar2xVH
    public TextView getLabel() {
        SfLayoutInfoTickerBinding sfLayoutInfoTickerBinding = this.sfTickerBinding;
        if (sfLayoutInfoTickerBinding != null) {
            return sfLayoutInfoTickerBinding.label;
        }
        return null;
    }

    @Override // net.one97.storefront.view.viewholder.InfoBar2xVH
    public TextView getLabelTwo() {
        SfLayoutInfoTickerBinding sfLayoutInfoTickerBinding = this.sfTickerBinding;
        if (sfLayoutInfoTickerBinding != null) {
            return sfLayoutInfoTickerBinding.labelTwo;
        }
        return null;
    }

    @Override // net.one97.storefront.view.viewholder.InfoBar2xVH
    public ViewGroup getLlChildOne() {
        SfLayoutInfoTickerBinding sfLayoutInfoTickerBinding = this.sfTickerBinding;
        if (sfLayoutInfoTickerBinding != null) {
            return sfLayoutInfoTickerBinding.llChildOne;
        }
        return null;
    }

    @Override // net.one97.storefront.view.viewholder.InfoBar2xVH
    public ViewGroup getLlChildTwo() {
        SfLayoutInfoTickerBinding sfLayoutInfoTickerBinding = this.sfTickerBinding;
        if (sfLayoutInfoTickerBinding != null) {
            return sfLayoutInfoTickerBinding.llChildTwo;
        }
        return null;
    }

    @Override // net.one97.storefront.view.viewholder.InfoBar2xVH
    public ImageView getLlIconTwo() {
        SfLayoutInfoTickerBinding sfLayoutInfoTickerBinding = this.sfTickerBinding;
        if (sfLayoutInfoTickerBinding != null) {
            return sfLayoutInfoTickerBinding.iconTwo;
        }
        return null;
    }

    @Override // net.one97.storefront.view.viewholder.InfoBar2xVH
    public ViewGroup getParentViewGroup() {
        SfLayoutInfoTickerBinding sfLayoutInfoTickerBinding = this.sfTickerBinding;
        if (sfLayoutInfoTickerBinding != null) {
            return sfLayoutInfoTickerBinding.accLlParent;
        }
        return null;
    }

    @Override // net.one97.storefront.view.viewholder.InfoBar2xVH
    public float getRadius() {
        return 0.0f;
    }

    @Override // net.one97.storefront.view.viewholder.InfoBar2xVH
    public ViewFlipper getViewFlipperLeft() {
        SfLayoutInfoTickerBinding sfLayoutInfoTickerBinding = this.sfTickerBinding;
        if (sfLayoutInfoTickerBinding != null) {
            return sfLayoutInfoTickerBinding.viewFlipperLeft;
        }
        return null;
    }

    @Override // net.one97.storefront.view.viewholder.InfoBar2xVH
    public ViewSwitcher getViewSwitcherFlipTwo() {
        SfLayoutInfoTickerBinding sfLayoutInfoTickerBinding = this.sfTickerBinding;
        if (sfLayoutInfoTickerBinding != null) {
            return sfLayoutInfoTickerBinding.flipTwo;
        }
        return null;
    }

    @Override // net.one97.storefront.view.viewholder.InfoBar2xVH
    public void setBG(GradientDrawable shape, GradientDrawable gd2) {
        Intrinsics.checkNotNullParameter(shape, "shape");
        Intrinsics.checkNotNullParameter(gd2, "gd");
        ViewGroup lLRoot = getLLRoot();
        if (lLRoot != null) {
            lLRoot.setBackground(shape);
        }
    }

    @Override // net.one97.storefront.view.viewholder.InfoBar2xVH
    public void setPillBG(Item item, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(item, "item");
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        Float DIMEN_8_F = SFConstants.DIMEN_8_F;
        Intrinsics.checkNotNullExpressionValue(DIMEN_8_F, "DIMEN_8_F");
        float fConvertDpToPixel = ViewUtils.convertDpToPixel(DIMEN_8_F.floatValue(), getContext());
        gradientDrawable.setCornerRadii(new float[]{fConvertDpToPixel, fConvertDpToPixel, fConvertDpToPixel, fConvertDpToPixel, fConvertDpToPixel, fConvertDpToPixel, fConvertDpToPixel, fConvertDpToPixel});
        int iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), getDefaultPillBgColor());
        Context context = getContext();
        int i10 = R.color.transparent;
        int iELbhX59K2 = fc6oya3h.RFQ3AA8.eLbhX59K(context, i10);
        Item.LayoutData layout = item.getLayout();
        String bgColor = layout != null ? layout.getBgColor() : null;
        if (bgColor != null && bgColor.length() != 0) {
            Item.LayoutData layout2 = item.getLayout();
            iELbhX59K = SFSColorUtils.getParsedColor(layout2 != null ? layout2.getBgColor() : null, getContext(), getDefaultPillBgColor());
        }
        Item.LayoutData layout3 = item.getLayout();
        String borderColor = layout3 != null ? layout3.getBorderColor() : null;
        if (borderColor != null && borderColor.length() != 0) {
            iELbhX59K2 = SFSColorUtils.getParsedColor(item.getLayout().getBorderColor(), getContext(), i10);
        }
        gradientDrawable.setColor(iELbhX59K);
        gradientDrawable.setStroke(2, iELbhX59K2);
        if (viewGroup != null) {
            viewGroup.setBackground(gradientDrawable);
        }
        if (viewGroup != null) {
            viewGroup.setForeground(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), R.drawable.sf_item_list_ripple_8dp_radius));
        }
    }

    @Override // net.one97.storefront.view.viewholder.InfoBar2xVH
    public void settingClick(final Item item, TextView label, final int pos, boolean left) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(label, "label");
        if (left) {
            ViewGroup childOne = getChildOne();
            if (childOne != null) {
                childOne.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.VX4rr
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.njNibPNp.handleDeepLink(item, pos);
                    }
                });
                return;
            }
            return;
        }
        ViewSwitcher viewSwitcherFlipTwo = getViewSwitcherFlipTwo();
        if (viewSwitcherFlipTwo != null) {
            viewSwitcherFlipTwo.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.ZnYtB8l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.njNibPNp.handleDeepLink(item, pos);
                }
            });
        }
    }

    @Override // net.one97.storefront.view.viewholder.InfoBar2xVH
    public void updateForeground(ViewGroup label) {
        Intrinsics.checkNotNullParameter(label, "label");
    }

    @Override // net.one97.storefront.view.viewholder.InfoBar2xVH
    public void updateWidgetForDarkType() {
        super.updateWidgetForDarkType();
    }

    @Override // net.one97.storefront.view.viewholder.InfoBar2xVH
    public void updateForeground(TextView label) {
        Intrinsics.checkNotNullParameter(label, "label");
    }

    @Override // net.one97.storefront.view.viewholder.InfoBar2xVH
    public void settingClick(final Item item, ViewGroup viewGroup, int pos) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        viewGroup.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.AL02fFI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.handleInfoBarCTAClick(item);
            }
        });
    }

    @Override // net.one97.storefront.view.viewholder.InfoBar2xVH
    public void settingClick(final Item item, ViewFlipper viewFlipper, final int pos) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(viewFlipper, "viewFlipper");
        ViewFlipper viewFlipperLeft = getViewFlipperLeft();
        if (viewFlipperLeft != null) {
            viewFlipperLeft.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.ZQB7k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.njNibPNp.handleDeepLink(item, pos);
                }
            });
        }
    }

    @Override // net.one97.storefront.view.viewholder.InfoBar2xVH
    public void updateWidget(MetaLayout it2) {
    }
}
