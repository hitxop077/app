package net.one97.storefront.view.viewholder;

import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.common.ViewUtils;
import net.one97.storefront.customviews.PriceRangeSeekBar;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.databinding.ItemSmartIconButtonBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J$\u0010\u0012\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0011H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0019"}, d2 = {"Lnet/one97/storefront/view/viewholder/SmartIconButtonItemV2VH;", "Lnet/one97/storefront/view/viewholder/SmartIconButtonItemVH;", "binding", "Lnet/one97/storefront/databinding/ItemSmartIconButtonBinding;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(Lnet/one97/storefront/databinding/ItemSmartIconButtonBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "getBinding", "()Lnet/one97/storefront/databinding/ItemSmartIconButtonBinding;", "bindItem", "", "data", "Lnet/one97/storefront/modal/sfcommon/Item;", "position", "", "rebindItem", "payload", "Landroid/os/Bundle;", "getRoundedDrawableWithStroke", "Landroid/graphics/drawable/GradientDrawable;", "color", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmartIconButtonItemV2VH extends SmartIconButtonItemVH {
    public static final float BACKGROUND_CORNER_RADIUS = 8.0f;
    public static final int BACKGROUND_STROKE_WIDTH = 3;
    private final ItemSmartIconButtonBinding binding;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartIconButtonItemV2VH(ItemSmartIconButtonBinding binding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(binding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
    }

    private final GradientDrawable getRoundedDrawableWithStroke(int color) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(color);
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(ViewUtils.convertDpToPixel(8.0f, getContext()));
        gradientDrawable.setStroke(3, fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), R.color.color_E0E0E0));
        return gradientDrawable;
    }

    @Override // net.one97.storefront.view.viewholder.SmartIconButtonItemVH, net.one97.storefront.view.viewholder.SFItemRVViewHolder
    public void bindItem(Item data, int position) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.bindItem(data, position);
        this.binding.tvLabel.setVisibility(8);
        this.binding.tvName.setTextSize(14.0f);
        int iPxToDp = PriceRangeSeekBar.pxToDp(this.itemView.getContext(), 6);
        ConstraintLayout accCashbackView = this.binding.accCashbackView;
        Intrinsics.checkNotNullExpressionValue(accCashbackView, "accCashbackView");
        accCashbackView.setPadding(accCashbackView.getPaddingLeft(), iPxToDp, accCashbackView.getPaddingRight(), iPxToDp);
        this.binding.accCashbackView.setBackground(null);
        int i10 = R.color.color_F5F9FE;
        ConstraintLayout constraintLayout = this.binding.accCashbackView;
        Item.LayoutData layout = data.getLayout();
        constraintLayout.setBackground(getRoundedDrawableWithStroke(SFSColorUtils.getParsedColor(layout != null ? layout.getBgColor() : null, getContext(), i10)));
        String str = data.getmTitle();
        if (str == null || str.length() == 0) {
            this.binding.tvName.setVisibility(8);
        } else {
            this.binding.tvName.setVisibility(0);
            this.binding.tvName.setText(getFormattedCashbackTitle(data));
            ExtensionUtils.Companion companion = ExtensionUtils.INSTANCE;
            SFRobotoTextView tvName = this.binding.tvName;
            Intrinsics.checkNotNullExpressionValue(tvName, "tvName");
            companion.setCustomFont(tvName, getViewBinding().tvName.getContext(), SFConstants.INTER_SEMIBOLD);
            int i11 = R.color.color_101010;
            SFRobotoTextView sFRobotoTextView = this.binding.tvName;
            Item.LayoutData layout2 = data.getLayout();
            sFRobotoTextView.setTextColor(SFSColorUtils.getParsedColor(layout2 != null ? layout2.getTitleTextColor() : null, getContext(), i11));
        }
        String str2 = data.getmName();
        if (str2 == null || str2.length() == 0) {
            this.binding.tvTitle.setVisibility(8);
            return;
        }
        this.binding.tvTitle.setVisibility(0);
        this.binding.tvTitle.setText(data.getmName());
        ExtensionUtils.Companion companion2 = ExtensionUtils.INSTANCE;
        TextView tvTitle = this.binding.tvTitle;
        Intrinsics.checkNotNullExpressionValue(tvTitle, "tvTitle");
        companion2.setCustomFont(tvTitle, getViewBinding().tvTitle.getContext(), SFConstants.INTER_REGULAR);
        int i12 = R.color.color_101010;
        TextView textView = this.binding.tvTitle;
        Item.LayoutData layout3 = data.getLayout();
        textView.setTextColor(SFSColorUtils.getParsedColor(layout3 != null ? layout3.getNameTextColor() : null, getContext(), i12));
    }

    public final ItemSmartIconButtonBinding getBinding() {
        return this.binding;
    }

    @Override // net.one97.storefront.view.viewholder.SmartIconButtonItemVH, net.one97.storefront.view.viewholder.SFItemRVViewHolder
    public void rebindItem(Item data, int position, Bundle payload) {
        setGAData(data != null ? data.getGaData() : null);
        if (data != null) {
            bindItem(data, position);
        }
    }
}
