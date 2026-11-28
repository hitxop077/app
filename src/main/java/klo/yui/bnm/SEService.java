package klo.yui.bnm;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import kotlin.Metadata;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p021ai.protectt.app.security.V8oir;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.selinux.SelinuxProbeBridge;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0005*\u0001\t\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lklo/yui/bnm/SEService;", "Landroid/app/Service;", "<init>", "()V", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "klo/yui/bnm/SEService$MY3jR", "njNibPNp", "Lklo/yui/bnm/SEService$MY3jR;", "binder", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SEService extends Service {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final MY3jR binder = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends V8oir {
        @Override // p021ai.protectt.app.security.Fo9J
        public String getResult() {
            try {
                String str = SelinuxProbeBridge.zhrt;
                if (str.length() <= 0) {
                    str = null;
                }
                return str == null ? "" : str;
            } catch (Exception e10) {
                LogUtil logUtil = LogUtil.INSTANCE;
                e10.toString();
                logUtil.getClass();
                return "";
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.binder;
    }
}
