package tf9n8a5;

import android.net.Network;
import android.net.NetworkCapabilities;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JmDWKvbs extends Lambda implements Function0 {
    public final /* synthetic */ Network ihueSqAL;
    public final /* synthetic */ NetworkCapabilities zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JmDWKvbs(Network network, NetworkCapabilities networkCapabilities) {
        super(0);
        this.ihueSqAL = network;
        this.zhrt = networkCapabilities;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        kotlinx.coroutines.QLaNltKD qLaNltKD = O5Z56VT6.eszJ2B0a;
        O5Z56VT6.ivfTYNl(this.ihueSqAL, this.zhrt);
        return Unit.INSTANCE;
    }
}
