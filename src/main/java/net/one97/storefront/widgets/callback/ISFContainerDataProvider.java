package net.one97.storefront.widgets.callback;

import android.view.View;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.tooltip.ITooltipManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\u0014\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u0003H\u0016J$\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\fj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r`\u000eH\u0016J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\b\u0010\u0014\u001a\u00020\u0012H\u0016¨\u0006\u0015"}, d2 = {"Lnet/one97/storefront/widgets/callback/ISFContainerDataProvider;", "", "getStorefrontUIType", "", "getPageObstructions", "Lkotlin/Function0;", "", "Landroid/view/View;", "getTooltipManager", "Lnet/one97/storefront/widgets/component/tooltip/ITooltipManager;", "getSFFlavour", "getBundledIconMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "getMetaDetails", "Lnet/one97/storefront/client/MetaDetails;", "isHomeExperimentEnabled", "", "isPaytmColorSupported", "isPaytmDarkEnabled", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ISFContainerDataProvider {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static HashMap<String, Integer> getBundledIconMap(ISFContainerDataProvider iSFContainerDataProvider) {
            return new HashMap<>();
        }

        public static MetaDetails getMetaDetails(ISFContainerDataProvider iSFContainerDataProvider) {
            return null;
        }

        public static String getSFFlavour(ISFContainerDataProvider iSFContainerDataProvider) {
            return SFConstants.FLAVOUR_TYPE_LEGACY;
        }

        public static boolean isHomeExperimentEnabled(ISFContainerDataProvider iSFContainerDataProvider) {
            return false;
        }

        public static boolean isPaytmColorSupported(ISFContainerDataProvider iSFContainerDataProvider) {
            return false;
        }

        public static boolean isPaytmDarkEnabled(ISFContainerDataProvider iSFContainerDataProvider) {
            return false;
        }
    }

    HashMap<String, Integer> getBundledIconMap();

    MetaDetails getMetaDetails();

    Function0<List<View>> getPageObstructions();

    String getSFFlavour();

    String getStorefrontUIType();

    ITooltipManager getTooltipManager();

    boolean isHomeExperimentEnabled();

    boolean isPaytmColorSupported();

    boolean isPaytmDarkEnabled();
}
