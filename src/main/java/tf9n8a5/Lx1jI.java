package tf9n8a5;

import android.net.Network;
import android.os.SystemClock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Lx1jI extends Lambda implements Function0 {
    public final /* synthetic */ Network ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Lx1jI(Network network) {
        super(0);
        this.ihueSqAL = network;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        kotlinx.coroutines.QLaNltKD qLaNltKD = O5Z56VT6.eszJ2B0a;
        Network network = this.ihueSqAL;
        if (O5Z56VT6.osx7Pl0E) {
            O5Z56VT6.oZ7qYn = network;
            O5Z56VT6.rjljd6i = SystemClock.elapsedRealtime();
            O5Z56VT6.zPJpxWz = null;
            O5Z56VT6.qLLw0g = false;
            O5Z56VT6.q1ORKN = false;
            kotlinx.coroutines.IDClkQ0 iDClkQ0 = O5Z56VT6.bsO5Vo;
            if (iDClkQ0 != null) {
                kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
            }
            O5Z56VT6.bsO5Vo = kotlinx.coroutines.Lx1jI.zDWsfFRp(O5Z56VT6.eszJ2B0a, null, null, new OKFkKs(null), 3, null);
        }
        return Unit.INSTANCE;
    }
}
