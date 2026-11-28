package net.one97.storefront.widgets.component.tooltip;

import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import net.one97.storefront.widgets.blueprints.IWidgetProvider;
import net.one97.storefront.widgets.component.model.TooltipViewAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H&J(\u0010\u0005\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006j\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u0001`\tH&J\n\u0010\n\u001a\u0004\u0018\u00010\u000bH&¨\u0006\f"}, d2 = {"Lnet/one97/storefront/widgets/component/tooltip/ITooltipDataProvider;", "", "getPageWalkthroughList", "", "Lnet/one97/storefront/widgets/component/model/TooltipViewAddressModel;", "getSfWidgets", "Ljava/util/LinkedHashMap;", "", "Lnet/one97/storefront/widgets/blueprints/IWidgetProvider;", "Lkotlin/collections/LinkedHashMap;", "getPageTooltipType", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ITooltipDataProvider {
    String getPageTooltipType();

    List<TooltipViewAddressModel> getPageWalkthroughList();

    LinkedHashMap<Integer, IWidgetProvider> getSfWidgets();
}
