package net.one97.storefront.common;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\b"}, d2 = {"Lnet/one97/storefront/common/IConfigWidget;", "", "startShimmer", "", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "stopShimmer", "inValidConfig", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface IConfigWidget {

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void inValidConfig(IConfigWidget iConfigWidget, View view) {
            Intrinsics.checkNotNullParameter(view, "view");
        }

        public static void startShimmer(IConfigWidget iConfigWidget, View view) {
            Intrinsics.checkNotNullParameter(view, "view");
        }

        public static void stopShimmer(IConfigWidget iConfigWidget, View view) {
            Intrinsics.checkNotNullParameter(view, "view");
        }
    }

    void inValidConfig(View view);

    void startShimmer(View view);

    void stopShimmer(View view);
}
