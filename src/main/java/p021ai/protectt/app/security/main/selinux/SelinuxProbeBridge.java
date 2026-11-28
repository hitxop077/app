package p021ai.protectt.app.security.main.selinux;

import Z1.RXa.UMYqOM;
import kotlin.Metadata;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0082 ¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lai/protectt/app/security/main/selinux/SelinuxProbeBridge;", "", "", "nativeCollectSnapshot", "()Ljava/lang/String;", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SelinuxProbeBridge {
    public static final SelinuxProbeBridge ihueSqAL = new SelinuxProbeBridge();
    public static volatile boolean yDLVZ = false;
    public static volatile String zhrt = "";

    private final native String nativeCollectSnapshot();

    public final String ihueSqAL() {
        try {
            synchronized (this) {
                if (!yDLVZ) {
                    System.loadLibrary("glbrsgqs");
                    yDLVZ = true;
                }
            }
            return nativeCollectSnapshot();
        } catch (Throwable th2) {
            LogUtil.error$default(LogUtil.INSTANCE, "SelinuxProbeBridge", "nativeCollectSnapshot failed: " + th2, null, 4, null);
            return UMYqOM.fuZgdjXmyeNxzYv;
        }
    }
}
