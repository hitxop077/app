package Au;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.Fo9J;
import p021ai.protectt.app.security.V8oir;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class HicDZW implements ServiceConnection {
    public final /* synthetic */ N1vNRFSd njNibPNp;

    public HicDZW(N1vNRFSd n1vNRFSd) {
        this.njNibPNp = n1vNRFSd;
    }

    public static final void aXYSYCVY(N1vNRFSd this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ExecutorService executorService = N1vNRFSd.rjljd6i;
        this$0.eLbhX59K();
    }

    public static final void eszJ2B0a(N1vNRFSd this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ExecutorService executorService = N1vNRFSd.rjljd6i;
        this$0.eLbhX59K();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName name, IBinder binder) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(binder, "binder");
        try {
            N1vNRFSd n1vNRFSd = this.njNibPNp;
            n1vNRFSd.osx7Pl0E.removeCallbacks(n1vNRFSd.dUI84);
            this.njNibPNp.aXYSYCVY = V8oir.asInterface(binder);
            Fo9J fo9J = this.njNibPNp.aXYSYCVY;
            String result = fo9J != null ? fo9J.getResult() : null;
            if (result == null) {
                result = "";
            }
            LogUtil.INSTANCE.getClass();
            N1vNRFSd n1vNRFSd2 = this.njNibPNp;
            n1vNRFSd2.getClass();
            n1vNRFSd2.ivfTYNl(N1vNRFSd.eszJ2B0a(result));
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            e10.getLocalizedMessage();
            logUtil.getClass();
            N1vNRFSd n1vNRFSd3 = this.njNibPNp;
            Boolean bool = Boolean.FALSE;
            n1vNRFSd3.ivfTYNl(new JQAVH(false, bool, bool, bool, bool, bool, bool, bool, "SERVICE_ERROR"));
        } finally {
            final N1vNRFSd n1vNRFSd4 = this.njNibPNp;
            n1vNRFSd4.osx7Pl0E.post(new Runnable() { // from class: Au.W7Cnq5
                @Override // java.lang.Runnable
                public final void run() {
                    HicDZW.eszJ2B0a(n1vNRFSd4);
                }
            });
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName name) {
        Intrinsics.checkNotNullParameter(name, "name");
        N1vNRFSd n1vNRFSd = this.njNibPNp;
        n1vNRFSd.aXYSYCVY = null;
        if (!n1vNRFSd.zDWsfFRp) {
            LogUtil.INSTANCE.getClass();
            N1vNRFSd n1vNRFSd2 = this.njNibPNp;
            Boolean bool = Boolean.FALSE;
            n1vNRFSd2.ivfTYNl(new JQAVH(false, bool, bool, bool, bool, bool, bool, bool, "SERVICE_DISCONNECTED"));
        }
        final N1vNRFSd n1vNRFSd3 = this.njNibPNp;
        n1vNRFSd3.osx7Pl0E.post(new Runnable() { // from class: Au.GU39Hcg
            @Override // java.lang.Runnable
            public final void run() {
                HicDZW.aXYSYCVY(n1vNRFSd3);
            }
        });
    }
}
