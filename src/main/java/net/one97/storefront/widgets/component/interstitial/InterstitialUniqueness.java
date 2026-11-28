package net.one97.storefront.widgets.component.interstitial;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.widgets.viewmodel.InterStitialSharedViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007¨\u0006\n"}, d2 = {"Lnet/one97/storefront/widgets/component/interstitial/InterstitialUniqueness;", "", "<init>", "()V", "isUniqueWidget", "", "activity", "Landroidx/fragment/app/FragmentActivity;", "itemId", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InterstitialUniqueness {
    public static final int $stable = 0;
    public static final InterstitialUniqueness INSTANCE = new InterstitialUniqueness();

    private InterstitialUniqueness() {
    }

    @JvmStatic
    public static final boolean isUniqueWidget(FragmentActivity activity, String itemId) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (itemId == null || itemId.length() == 0) {
            return true;
        }
        return ((InterStitialSharedViewModel) new KpPYc30(activity).eszJ2B0a(InterStitialSharedViewModel.class)).isUniqueWidget(itemId);
    }
}
