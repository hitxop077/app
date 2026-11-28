package net.one97.storefront.customviews;

import android.view.View;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.widgets.callback.ISFContainerDataProvider;
import net.one97.storefront.widgets.component.tooltip.ITooltipManager;
import net.one97.storefront.widgets.component.tooltip.SfTooltipManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0014\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005H\u0016J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u000bH\u0016¨\u0006\u000e"}, d2 = {"net/one97/storefront/customviews/RecoBottomSheetFragment$onViewCreated$2$1", "Lnet/one97/storefront/widgets/callback/ISFContainerDataProvider;", "getStorefrontUIType", "", "getPageObstructions", "Lkotlin/Function0;", "", "Landroid/view/View;", "getTooltipManager", "Lnet/one97/storefront/widgets/component/tooltip/ITooltipManager;", "isHomeExperimentEnabled", "", "isPaytmColorSupported", "isPaytmDarkEnabled", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecoBottomSheetFragment$onViewCreated$2$1 implements ISFContainerDataProvider {
    final /* synthetic */ boolean $isDarkMode;

    public RecoBottomSheetFragment$onViewCreated$2$1(boolean z10) {
        this.$isDarkMode = z10;
    }

    @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
    public HashMap<String, Integer> getBundledIconMap() {
        return ISFContainerDataProvider.DefaultImpls.getBundledIconMap(this);
    }

    @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
    public MetaDetails getMetaDetails() {
        return ISFContainerDataProvider.DefaultImpls.getMetaDetails(this);
    }

    @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
    public Function0<List<View>> getPageObstructions() {
        return new Function0() { // from class: net.one97.storefront.customviews.U080F
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CollectionsKt.emptyList();
            }
        };
    }

    @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
    /* JADX INFO: renamed from: getSFFlavour */
    public String getSfFlavour() {
        return ISFContainerDataProvider.DefaultImpls.getSFFlavour(this);
    }

    @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
    public String getStorefrontUIType() {
        return "v1";
    }

    @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
    public ITooltipManager getTooltipManager() {
        return new SfTooltipManager();
    }

    @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
    public boolean isHomeExperimentEnabled() {
        return true;
    }

    @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
    /* JADX INFO: renamed from: isPaytmColorSupported, reason: from getter */
    public boolean get$isDarkMode() {
        return this.$isDarkMode;
    }

    @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
    public boolean isPaytmDarkEnabled() {
        return this.$isDarkMode;
    }
}
