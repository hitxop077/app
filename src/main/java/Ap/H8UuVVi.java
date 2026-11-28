package Ap;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class H8UuVVi {
    public static final Item aXYSYCVY(View view) {
        List<Item> items;
        if (view == null || (items = view.getItems()) == null) {
            return null;
        }
        return (Item) CollectionsKt.firstOrNull((List) items);
    }

    public static final boolean eLbhX59K(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return Intrinsics.areEqual(view.getStateMap().get(SFConstants.SHOW_SHIMMER), Boolean.TRUE);
    }

    public static final boolean eszJ2B0a(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return view.getStateMap().get(SFConstants.CONFIG_RESPONSE_STATUS) == SFAsyncDataSourceManager.Status.FAILURE;
    }

    public static final boolean ivfTYNl(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return view.getExternalConfig() != null && eszJ2B0a(view);
    }

    public static final boolean osx7Pl0E(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        boolean z10 = view.getExternalConfig() != null;
        return ((!eLbhX59K(view) || !z10) && eszJ2B0a(view) && z10) ? false : true;
    }

    public static final boolean zDWsfFRp(View view, View view2) {
        List<Item> items;
        return (view == null || view == view2 || (items = view.getItems()) == null || !(items.isEmpty() ^ true)) ? false : true;
    }
}
