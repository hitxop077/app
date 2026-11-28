package androidx.compose.ui.scrollcapture;

import android.os.CancellationSignal;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class XbU7b {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ CancellationSignal $signal;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(CancellationSignal cancellationSignal) {
            super(1);
            this.$signal = cancellationSignal;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(Throwable th2) {
            if (th2 != null) {
                this.$signal.cancel();
            }
        }
    }

    public static final IDClkQ0 eLbhX59K(QLaNltKD qLaNltKD, CancellationSignal cancellationSignal, Function2 function2) {
        final IDClkQ0 iDClkQ0ZDWsfFRp = kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, function2, 3, null);
        iDClkQ0ZDWsfFRp.q1ORKN(new MY3jR(cancellationSignal));
        cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: androidx.compose.ui.scrollcapture.N1vNRFSd
            @Override // android.os.CancellationSignal.OnCancelListener
            public final void onCancel() {
                XbU7b.zDWsfFRp(iDClkQ0ZDWsfFRp);
            }
        });
        return iDClkQ0ZDWsfFRp;
    }

    public static final void zDWsfFRp(IDClkQ0 iDClkQ0) {
        IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
    }
}
