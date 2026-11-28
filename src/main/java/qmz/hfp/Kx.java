package qmz.hfp;

import android.os.Handler;
import android.os.Looper;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import wu.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004H\u0087 J\t\u0010\u0005\u001a\u00020\u0004H\u0087 J\t\u0010\u0006\u001a\u00020\u0004H\u0087 J\t\u0010\u0007\u001a\u00020\u0004H\u0087 J\t\u0010\b\u001a\u00020\u0004H\u0087 J\t\u0010\t\u001a\u00020\u0004H\u0087 J\b\u0010\n\u001a\u00020\u0004H\u0007¨\u0006\u000b"}, d2 = {"Lqmz/hfp/Kx;", "", "()V", "a0", "", "a2", "f0", "f1", "n0", "n1", "s0", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Kx {
    public static final Kx INSTANCE = new Kx();

    private Kx() {
    }

    @JvmStatic
    public static final void s0() {
        Handler handler = new Handler(Looper.getMainLooper());
        handler.post(new MY3jR(handler));
    }

    public final native void a0();

    public final native void a2();

    public final native void f0();

    public final native void f1();

    public final native void n0();

    public final native void n1();
}
