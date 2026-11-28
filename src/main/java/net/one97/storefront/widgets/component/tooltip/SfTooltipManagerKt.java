package net.one97.storefront.widgets.component.tooltip;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\t\n\u0002\u0010\u0000\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"getModelID", "", "", "storefront_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SfTooltipManagerKt {
    public static final long getModelID(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        return (obj instanceof View ? ((View) obj).getId() : Integer.valueOf(obj.hashCode())).longValue();
    }
}
