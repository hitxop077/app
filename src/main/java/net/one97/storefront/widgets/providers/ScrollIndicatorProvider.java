package net.one97.storefront.widgets.providers;

import an89d.W7Cnq5;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.blueprints.SFWidget;
import net.one97.storefront.widgets.component.smarticongrid.view.ScrollIndicatorView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016¨\u0006\u0010"}, d2 = {"Lnet/one97/storefront/widgets/providers/ScrollIndicatorProvider;", "Lnet/one97/storefront/widgets/providers/BaseWidgetProvider;", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "<init>", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "getWidget", "Lnet/one97/storefront/widgets/blueprints/SFWidget;", "activity", "Landroidx/fragment/app/FragmentActivity;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "isValid", "", "getWidgetType", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScrollIndicatorProvider extends BaseWidgetProvider {
    public static final int $stable = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollIndicatorProvider(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // net.one97.storefront.widgets.blueprints.IWidgetProvider
    public SFWidget getWidget(FragmentActivity activity, IGAHandlerListener gaListener) {
        return new ScrollIndicatorView(activity, getView(), gaListener);
    }

    @Override // net.one97.storefront.widgets.blueprints.IWidgetProvider
    public int getWidgetType() {
        return 113;
    }

    @Override // net.one97.storefront.widgets.blueprints.IWidgetProvider
    public boolean isValid() {
        return (W7Cnq5.eszJ2B0a(getView().mItems) || TextUtils.isEmpty(getView().getItems().get(0).getmImageUrl())) ? false : true;
    }
}
