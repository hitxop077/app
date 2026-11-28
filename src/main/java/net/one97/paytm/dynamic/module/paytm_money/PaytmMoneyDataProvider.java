package net.one97.paytm.dynamic.module.paytm_money;

import android.app.Application;
import com.paytmmoney.lite.mod.PaytmMoneyManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.dynamic.module.money.PaytmMoneyModuleHelper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lnet/one97/paytm/dynamic/module/paytm_money/PaytmMoneyDataProvider;", "", "<init>", "()V", "isInitCalled", "", "()Z", "setInitCalled", "(Z)V", "initPMLiteModule", "", "application", "Landroid/app/Application;", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmMoneyDataProvider {
    private static boolean isInitCalled;
    public static final PaytmMoneyDataProvider INSTANCE = new PaytmMoneyDataProvider();
    public static final int $stable = 8;

    private PaytmMoneyDataProvider() {
    }

    public final void initPMLiteModule(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        if (isInitCalled) {
            return;
        }
        PaytmMoneyManager paytmMoneyManager = PaytmMoneyManager.INSTANCE;
        paytmMoneyManager.init(application, false);
        paytmMoneyManager.initListeners(PaytmMoneyModuleHelper.INSTANCE);
    }

    public final boolean isInitCalled() {
        return isInitCalled;
    }

    public final void setInitCalled(boolean z10) {
        isInitCalled = z10;
    }
}
