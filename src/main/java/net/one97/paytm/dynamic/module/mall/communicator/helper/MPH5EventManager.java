package net.one97.paytm.dynamic.module.mall.communicator.helper;

import android.content.Context;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.PhoenixManager;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lnet/one97/paytm/dynamic/module/mall/communicator/helper/MPH5EventManager;", "", "<init>", "()V", "Companion", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MPH5EventManager {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String cartRefreshEvent = "mpRefreshCart";

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lnet/one97/paytm/dynamic/module/mall/communicator/helper/MPH5EventManager$Companion;", "", "<init>", "()V", "cartRefreshEvent", "", "registerCartRefreshEvent", "", "dispatchCartRefreshEvent", "context", "Landroid/content/Context;", "removeCartRefreshEvent", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void dispatchCartRefreshEvent(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            PhoenixManager.sendDataOnSubscribeEvent(MPH5EventManager.cartRefreshEvent, new JSONObject(), context);
        }

        public final void registerCartRefreshEvent() {
            removeCartRefreshEvent();
            PhoenixManager.addSubscribeBridges(CollectionsKt.mutableListOf(MPH5EventManager.cartRefreshEvent));
        }

        public final void removeCartRefreshEvent() {
            PhoenixManager.removeSubScribeBridges(MPH5EventManager.cartRefreshEvent);
        }

        private Companion() {
        }
    }
}
