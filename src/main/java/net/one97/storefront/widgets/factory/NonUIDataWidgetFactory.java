package net.one97.storefront.widgets.factory;

import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R!\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\bj\b\u0012\u0004\u0012\u00020\u0005`\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR!\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u00050\bj\b\u0012\u0004\u0012\u00020\u0005`\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b¨\u0006\u0013"}, d2 = {"Lnet/one97/storefront/widgets/factory/NonUIDataWidgetFactory;", "", "<init>", "()V", "APP_DATA_CONFIG_WIDGET", "", RkpDetection.RKP_TAG, "widgetTypes", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "getWidgetTypes", "()Ljava/util/HashSet;", "apiOnlyWidgetTypes", "getApiOnlyWidgetTypes", "isNonUIDataWidget", "", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "isNonUIDataApiOnlyWidget", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NonUIDataWidgetFactory {
    public static final int $stable;
    public static final String APP_DATA_CONFIG_WIDGET = "app-data-config";
    public static final NonUIDataWidgetFactory INSTANCE = new NonUIDataWidgetFactory();
    public static final String TAG = "Non_UI_Widget";
    private static final HashSet<String> apiOnlyWidgetTypes;
    private static final HashSet<String> widgetTypes;

    static {
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add(APP_DATA_CONFIG_WIDGET);
        widgetTypes = hashSet;
        HashSet<String> hashSet2 = new HashSet<>();
        hashSet2.add(APP_DATA_CONFIG_WIDGET);
        apiOnlyWidgetTypes = hashSet2;
        $stable = 8;
    }

    private NonUIDataWidgetFactory() {
    }

    public final HashSet<String> getApiOnlyWidgetTypes() {
        return apiOnlyWidgetTypes;
    }

    public final HashSet<String> getWidgetTypes() {
        return widgetTypes;
    }

    public final boolean isNonUIDataApiOnlyWidget(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return apiOnlyWidgetTypes.contains(view.getType());
    }

    public final boolean isNonUIDataWidget(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return widgetTypes.contains(view.getType());
    }
}
