package eti6s88;

import java.lang.reflect.InvocationHandler;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class HicDZW extends ysf3a8.MY3jR {
    public final JsReplyProxyBoundaryInterface eszJ2B0a;

    public HicDZW(JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface) {
        this.eszJ2B0a = jsReplyProxyBoundaryInterface;
    }

    public static /* synthetic */ Object aXYSYCVY(JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface) {
        return new HicDZW(jsReplyProxyBoundaryInterface);
    }

    public static HicDZW eLbhX59K(InvocationHandler invocationHandler) {
        final JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface = (JsReplyProxyBoundaryInterface) Ht.MY3jR.eszJ2B0a(JsReplyProxyBoundaryInterface.class, invocationHandler);
        return (HicDZW) jsReplyProxyBoundaryInterface.getOrCreatePeer(new Callable() { // from class: eti6s88.GU39Hcg
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return HicDZW.aXYSYCVY(jsReplyProxyBoundaryInterface);
            }
        });
    }

    @Override // ysf3a8.MY3jR
    public void eszJ2B0a(String str) {
        if (!SFMiYa.gOqrBax.zDWsfFRp()) {
            throw SFMiYa.eszJ2B0a();
        }
        this.eszJ2B0a.postMessage(str);
    }
}
