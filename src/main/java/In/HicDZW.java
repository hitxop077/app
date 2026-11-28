package In;

import En.JmXmcSi;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;
import net.one97.storefront.utils.ViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HicDZW {
    public static final HicDZW eszJ2B0a = new HicDZW();
    public static final Set aXYSYCVY = SetsKt.setOf((Object[]) new String[]{ViewHolderFactory.TYPE_CAROUSEL_SCRATCH_CARD, ViewHolderFactory.TYPE_CAROUSEL_LOCKED_CARD, ViewHolderFactory.TYPE_P4B_ANNOUNCEMENT, ViewHolderFactory.TYPE_P4B_QR, ViewHolderFactory.TYPE_P4B_HOMETABS, ViewHolderFactory.TYPE_P4B_BANNER, "custom", "smart-icon-bottom-nav"});

    public final boolean aXYSYCVY(JmXmcSi view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return CollectionsKt.contains(aXYSYCVY, view.getType()) && !eszJ2B0a(view);
    }

    public final boolean eszJ2B0a(JmXmcSi view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return view.getExternalConfig() instanceof JsonObject;
    }
}
