package net.one97.storefront.widgets.component.tooltip;

import android.view.View;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bH&J\b\u0010\f\u001a\u00020\nH\u0016¨\u0006\r"}, d2 = {"Lnet/one97/storefront/widgets/component/tooltip/TooltipViewProvider;", "", "getTooltipView", "Landroid/view/View;", "widgetType", "", "position", "isVerticalScreenActiveToShowTooltip", "", "onWalkthroughSessionComplete", "", "wasWalkthroughComplete", "prepareForWalkthroughStart", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface TooltipViewProvider {
    View getTooltipView(int widgetType, int position);

    boolean isVerticalScreenActiveToShowTooltip();

    void onWalkthroughSessionComplete(boolean wasWalkthroughComplete);

    void prepareForWalkthroughStart();

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static boolean isVerticalScreenActiveToShowTooltip(TooltipViewProvider tooltipViewProvider) {
            return true;
        }

        public static void prepareForWalkthroughStart(TooltipViewProvider tooltipViewProvider) {
        }
    }
}
