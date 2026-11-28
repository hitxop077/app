package p532rd;

import android.widget.LinearLayout;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.databinding.SfBlueStripBinding;
import net.one97.storefront.view.viewholder.BlueStripVH;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR extends BlueStripVH {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MY3jR(SfBlueStripBinding binding, CustomAction customAction) {
        super(binding, null, null);
        Intrinsics.checkNotNullParameter(binding, "binding");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, 0, 0, 0);
        binding.accBlueStrip.setLayoutParams(layoutParams);
    }
}
