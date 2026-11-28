package net.one97.storefront.client;

import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.client.internal.jankstats.VHDetailModel;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.ExcludeFromJacocoGeneratedReport;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a+\u0010\b\u001a\u0004\u0018\u00010\u0006*\u00020\u00002\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004H\u0002¢\u0006\u0004\b\b\u0010\t\u001a-\u0010\b\u001a\u0004\u0018\u00010\u0006*\u0004\u0018\u00010\u00052\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004H\u0002¢\u0006\u0004\b\b\u0010\n\u001a'\u0010\u0010\u001a\u00020\u000f*\u00020\u000b2\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\fH\u0003¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lnet/one97/storefront/modal/sfcommon/View;", "", "isGlobalCustomWidget", "(Lnet/one97/storefront/modal/sfcommon/View;)Z", "Ljava/util/HashMap;", "", "Lnet/one97/storefront/client/GlobalCustomWidgetHandler;", "globalWidgetMap", "getWidgetHandler", "(Lnet/one97/storefront/modal/sfcommon/View;Ljava/util/HashMap;)Lnet/one97/storefront/client/GlobalCustomWidgetHandler;", "(Ljava/lang/String;Ljava/util/HashMap;)Lnet/one97/storefront/client/GlobalCustomWidgetHandler;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "", "dataType", "position", "Lnet/one97/storefront/client/internal/jankstats/VHDetailModel;", "getDetails", "(Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;ILjava/lang/Integer;)Lnet/one97/storefront/client/internal/jankstats/VHDetailModel;", "storefront_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SFRVHybridAdapterKt {
    /* JADX INFO: Access modifiers changed from: private */
    @ExcludeFromJacocoGeneratedReport
    public static final VHDetailModel getDetails(RecyclerView.GMtmhHQ gMtmhHQ, int i10, Integer num) {
        String simpleName = gMtmhHQ.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return new VHDetailModel(i10, num, simpleName, gMtmhHQ.getItemViewType());
    }

    public static /* synthetic */ VHDetailModel getDetails$default(RecyclerView.GMtmhHQ gMtmhHQ, int i10, Integer num, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            num = null;
        }
        return getDetails(gMtmhHQ, i10, num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GlobalCustomWidgetHandler getWidgetHandler(View view, HashMap<String, GlobalCustomWidgetHandler> map) {
        String string;
        if (!isGlobalCustomWidget(view) || (string = view.getPropertiesMap().getString("custom_type")) == null) {
            return null;
        }
        return getWidgetHandler(string, map);
    }

    public static final boolean isGlobalCustomWidget(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return Intrinsics.areEqual("custom", view.getType()) && !StringUtils.isEmpty(view.getPropertiesMap().getString("custom_type")) && view.getPropertiesMap().getBooleanWithDefValue(SFConstants.CUSTOM_GLOBAL_KEY, false);
    }

    private static final GlobalCustomWidgetHandler getWidgetHandler(String str, HashMap<String, GlobalCustomWidgetHandler> map) {
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        return map.getOrDefault(str, null);
    }
}
