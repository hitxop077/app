package net.one97.storefront.view.viewholder;

import android.widget.RelativeLayout;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.databinding.SfErrorLayoutBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Properties;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0014J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lnet/one97/storefront/view/viewholder/ErrorVH;", "Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;", "binding", "Lnet/one97/storefront/databinding/SfErrorLayoutBinding;", "listener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "isCustomWidget", "", "<init>", "(Lnet/one97/storefront/databinding/SfErrorLayoutBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;Z)V", "getBinding", "()Lnet/one97/storefront/databinding/SfErrorLayoutBinding;", "getListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "doBinding", "", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "startShimmer", "stopShimmer", "inValidConfig", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ErrorVH extends SFBaseViewHolder {
    public static final int $stable = 8;
    private final SfErrorLayoutBinding binding;
    private final CustomAction customAction;
    private final boolean isCustomWidget;
    private final IGAHandlerListener listener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ErrorVH(SfErrorLayoutBinding binding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, boolean z10) {
        super(binding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        this.listener = iGAHandlerListener;
        this.customAction = customAction;
        this.isCustomWidget = z10;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(View view) {
        String str;
        Properties properties;
        if (!SFArtifact.getInstance().getCommunicationListener().isDebug()) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(0, 0);
            layoutParams.setMargins(0, 0, 0, 0);
            this.itemView.setLayoutParams(layoutParams);
            return;
        }
        if (this.isCustomWidget) {
            String customType = null;
            String type = view != null ? view.getType() : null;
            if (view != null && (properties = view.getProperties()) != null) {
                customType = properties.getCustomType();
            }
            str = "This " + type + " widget type is not configured with customType " + customType + " at position " + getAdapterPosition();
        } else {
            str = "This widget type with custom POJO is not configured in client adapter at position " + getAdapterPosition();
        }
        ((TextView) this.itemView.findViewById(R.id.tvData)).setText(str);
    }

    public final SfErrorLayoutBinding getBinding() {
        return this.binding;
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final IGAHandlerListener getListener() {
        return this.listener;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void inValidConfig(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.inValidConfig(view);
        LogUtils.d("ErrorVH", "inValidConfig");
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void startShimmer(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.startShimmer(view);
        LogUtils.d("ErrorVH", "startShimmer");
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void stopShimmer(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.stopShimmer(view);
        LogUtils.d("ErrorVH", "stopShimmer");
    }
}
