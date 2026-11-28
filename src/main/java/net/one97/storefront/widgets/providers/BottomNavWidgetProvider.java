package net.one97.storefront.widgets.providers;

import androidx.fragment.app.FragmentActivity;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.widgets.blueprints.SFWidget;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016¨\u0006\u0010"}, d2 = {"Lnet/one97/storefront/widgets/providers/BottomNavWidgetProvider;", "Lnet/one97/storefront/widgets/providers/BaseWidgetProvider;", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "<init>", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "getWidget", "Lnet/one97/storefront/widgets/blueprints/SFWidget;", "activity", "Landroidx/fragment/app/FragmentActivity;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "isValid", "", "getWidgetType", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BottomNavWidgetProvider extends BaseWidgetProvider {
    public static final int $stable = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomNavWidgetProvider(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // net.one97.storefront.widgets.blueprints.IWidgetProvider
    public SFWidget getWidget(FragmentActivity activity, IGAHandlerListener gaListener) {
        return new SFWidget() { // from class: net.one97.storefront.widgets.providers.BottomNavWidgetProvider.getWidget.1
            @Override // net.one97.storefront.widgets.blueprints.SFWidget
            public void dismissWidget() {
                throw new NotImplementedError("An operation is not implemented: Not yet implemented");
            }

            @Override // net.one97.storefront.widgets.blueprints.SFWidget
            public void setOnDismissListener(SFWidget.DismissListener dismissListener) {
                throw new NotImplementedError("An operation is not implemented: Not yet implemented");
            }

            @Override // net.one97.storefront.widgets.blueprints.SFWidget
            public void showWidget(HashMap<String, Object> queryMap) {
                throw new NotImplementedError("An operation is not implemented: Not yet implemented");
            }
        };
    }

    @Override // net.one97.storefront.widgets.blueprints.IWidgetProvider
    public int getWidgetType() {
        Object obj = getView().getPropertiesMap().get("theme");
        return (obj == null || !obj.equals(SFConstants.UI_TYPE_DARK)) ? 110 : 114;
    }

    @Override // net.one97.storefront.widgets.blueprints.IWidgetProvider
    public boolean isValid() {
        return SFUtils.INSTANCE.isValidBottomNavData(getView());
    }
}
