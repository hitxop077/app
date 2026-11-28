package net.one97.storefront.view.viewholder.interfaces;

import android.view.View;
import kotlin.Metadata;
import net.one97.storefront.modal.sfcommon.SFJsonObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lnet/one97/storefront/view/viewholder/interfaces/IAnimationVH;", "", "getAnimationView", "Landroid/view/View;", "playAnimation", "", "animationMeta", "Lnet/one97/storefront/modal/sfcommon/SFJsonObject;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface IAnimationVH {
    View getAnimationView();

    void playAnimation(SFJsonObject animationMeta);
}
