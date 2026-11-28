package p317ka;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.QLaNltKD;
import p409na.RkdvoZ;
import p409na.TPlO3;
import p409na.XR9Xco;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public interface AAnYcst extends XR9Xco, QLaNltKD {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static CoroutineContext eszJ2B0a(AAnYcst aAnYcst) {
            return aAnYcst.d2pAT().getCoroutineContext();
        }
    }

    p269io.ktor.client.call.AAnYcst d2pAT();

    CoroutineContext getCoroutineContext();

    RkdvoZ getMethod();

    TPlO3 getUrl();

    p499qa.AAnYcst xh7Miikf();
}
