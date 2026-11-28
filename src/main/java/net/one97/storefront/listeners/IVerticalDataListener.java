package net.one97.storefront.listeners;

import android.content.Context;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.SFVerticalDataModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016JL\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f2\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H&JJ\u0010\u0013\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\f2\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u000f0\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H&J\"\u0010\u0015\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000fH&J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0018\u001a\u00020\u0012H&JF\u0010\u0019\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0014\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00010\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00140\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H&J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0005H\u0016¨\u0006\u001c"}, d2 = {"Lnet/one97/storefront/listeners/IVerticalDataListener;", "", "isMethodRegisteredForViewFormatting", "", "methodType", "", "getVerticalSFItems", "", "verticalMethod", "verticalDataModel", "Lnet/one97/storefront/modal/SFVerticalDataModel;", "refreshMap", "", "callbackListener", "Lnet/one97/storefront/listeners/IVerticalCallbackListener;", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "uiContext", "Landroid/content/Context;", "getVerticalSFView", "Lnet/one97/storefront/modal/sfcommon/View;", "handleSFViewsViaVertical", "list", "getUserStageFromPreference", "context", "getVerticalCustomData", "isMethodRegisteredForItemFormatting", "method", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface IVerticalDataListener {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static boolean isMethodRegisteredForItemFormatting(IVerticalDataListener iVerticalDataListener, String method) {
            Intrinsics.checkNotNullParameter(method, "method");
            return true;
        }

        public static boolean isMethodRegisteredForViewFormatting(IVerticalDataListener iVerticalDataListener, String str) {
            return true;
        }
    }

    String getUserStageFromPreference(Context context);

    void getVerticalCustomData(String verticalMethod, SFVerticalDataModel verticalDataModel, Map<String, ? extends Object> refreshMap, IVerticalCallbackListener<View> callbackListener, Context uiContext);

    void getVerticalSFItems(String verticalMethod, SFVerticalDataModel verticalDataModel, Map<String, ? extends Object> refreshMap, IVerticalCallbackListener<List<Item>> callbackListener, Context uiContext);

    void getVerticalSFView(String verticalMethod, SFVerticalDataModel verticalDataModel, Map<String, ? extends Object> refreshMap, IVerticalCallbackListener<List<View>> callbackListener, Context uiContext);

    void handleSFViewsViaVertical(Context uiContext, List<? extends View> list);

    boolean isMethodRegisteredForItemFormatting(String method);

    boolean isMethodRegisteredForViewFormatting(String methodType);
}
