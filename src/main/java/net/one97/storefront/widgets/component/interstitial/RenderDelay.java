package net.one97.storefront.widgets.component.interstitial;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\b"}, d2 = {"Lnet/one97/storefront/widgets/component/interstitial/RenderDelay;", "", "<init>", "()V", "getRenderDelayMs", "", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RenderDelay {
    public static final int $stable = 0;
    public static final RenderDelay INSTANCE = new RenderDelay();

    private RenderDelay() {
    }

    @JvmStatic
    public static final long getRenderDelayMs(View view) {
        int i10;
        if (view == null || view.getPropertiesMap() == null || !view.getPropertiesMap().containsKey(SFConstants.KEY_RENDER_DELAY) || (i10 = view.getPropertiesMap().getInt(SFConstants.KEY_RENDER_DELAY)) <= 0) {
            return 0L;
        }
        return i10;
    }
}
