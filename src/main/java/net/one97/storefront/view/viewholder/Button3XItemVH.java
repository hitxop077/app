package net.one97.storefront.view.viewholder;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.databinding.LayoutItemButton3xBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J$\u0010\u001b\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lnet/one97/storefront/view/viewholder/Button3XItemVH;", "Lnet/one97/storefront/view/viewholder/SFItemRVViewHolder;", "viewBinding", "Lnet/one97/storefront/databinding/LayoutItemButton3xBinding;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "listener", "Lnet/one97/storefront/view/viewholder/OnButton3XClickListener;", "<init>", "(Lnet/one97/storefront/databinding/LayoutItemButton3xBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;Lnet/one97/storefront/view/viewholder/OnButton3XClickListener;)V", "getViewBinding", "()Lnet/one97/storefront/databinding/LayoutItemButton3xBinding;", "getGaListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "getListener", "()Lnet/one97/storefront/view/viewholder/OnButton3XClickListener;", "bindItem", "", "data", "Lnet/one97/storefront/modal/sfcommon/Item;", "position", "", "setColorOnView", "rebindItem", "payload", "Landroid/os/Bundle;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class Button3XItemVH extends SFItemRVViewHolder {
    public static final int $stable = 8;
    private final CustomAction customAction;
    private final IGAHandlerListener gaListener;
    private final OnButton3XClickListener listener;
    private final LayoutItemButton3xBinding viewBinding;

    public /* synthetic */ Button3XItemVH(LayoutItemButton3xBinding layoutItemButton3xBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, OnButton3XClickListener onButton3XClickListener, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(layoutItemButton3xBinding, iGAHandlerListener, customAction, (i10 & 8) != 0 ? null : onButton3XClickListener);
    }

    private final void setColorOnView(Item data) {
        AppCompatTextView appCompatTextView = this.viewBinding.stripLabel;
        Item.LayoutData layout = data.getLayout();
        appCompatTextView.setTextColor(SFSColorUtils.getParsedColor(layout != null ? layout.getLabelColor() : null, getContext(), R.color.color_101010));
        Drawable background = this.viewBinding.bottomStrip.getBackground();
        Item.LayoutData layout2 = data.getLayout();
        background.setColorFilter(SFSColorUtils.getParsedColor(layout2 != null ? layout2.getLabelBgColor() : null, getContext(), R.color.color_FED533), PorterDuff.Mode.SRC_IN);
    }

    @Override // net.one97.storefront.view.viewholder.SFItemRVViewHolder
    public void bindItem(Item data, int position) {
        Intrinsics.checkNotNullParameter(data, "data");
        setColorOnView(data);
        this.viewBinding.setVariable(BR.listener, this.listener);
        super.bindItem(data, position);
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final IGAHandlerListener getGaListener() {
        return this.gaListener;
    }

    public final OnButton3XClickListener getListener() {
        return this.listener;
    }

    public final LayoutItemButton3xBinding getViewBinding() {
        return this.viewBinding;
    }

    @Override // net.one97.storefront.view.viewholder.SFItemRVViewHolder
    public void rebindItem(Item data, int position, Bundle payload) {
        setGAData(data != null ? data.getGaData() : null);
        this.viewBinding.setItem(data);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Button3XItemVH(LayoutItemButton3xBinding viewBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, OnButton3XClickListener onButton3XClickListener) {
        super(viewBinding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        this.viewBinding = viewBinding;
        this.gaListener = iGAHandlerListener;
        this.customAction = customAction;
        this.listener = onButton3XClickListener;
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        View bottomStrip = viewBinding.bottomStrip;
        Intrinsics.checkNotNullExpressionValue(bottomStrip, "bottomStrip");
        widgetUtil.setCornerRadiusInView(bottomStrip, 8);
    }
}
