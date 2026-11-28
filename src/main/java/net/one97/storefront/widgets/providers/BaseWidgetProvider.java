package net.one97.storefront.widgets.providers;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.blueprints.IWidgetProvider;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lnet/one97/storefront/widgets/providers/BaseWidgetProvider;", "Lnet/one97/storefront/widgets/blueprints/IWidgetProvider;", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "<init>", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "getView", "()Lnet/one97/storefront/modal/sfcommon/View;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseWidgetProvider implements IWidgetProvider {
    public static final int $stable = 8;
    private final View view;

    public BaseWidgetProvider(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
    }

    public final View getView() {
        return this.view;
    }
}
