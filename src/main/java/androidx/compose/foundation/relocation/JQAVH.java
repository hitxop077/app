package androidx.compose.foundation.relocation;

import android.graphics.Rect;
import android.view.View;
import androidx.compose.ui.layout.Jg4Z0Io9;
import androidx.compose.ui.layout.XR9Xco;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class JQAVH {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements androidx.compose.foundation.relocation.MY3jR {
        public final /* synthetic */ androidx.compose.ui.node.JQAVH njNibPNp;

        public MY3jR(androidx.compose.ui.node.JQAVH jqavh) {
            this.njNibPNp = jqavh;
        }

        @Override // androidx.compose.foundation.relocation.MY3jR
        public final Object yeAakhkZ(Jg4Z0Io9 jg4Z0Io9, Function0 function0, Continuation continuation) {
            View viewEszJ2B0a = androidx.compose.ui.node.Bv3FS.eszJ2B0a(this.njNibPNp);
            long jIvfTYNl = XR9Xco.ivfTYNl(jg4Z0Io9);
            fu36n3.HicDZW hicDZW = (fu36n3.HicDZW) function0.invoke();
            fu36n3.HicDZW hicDZWOyaOvpOs = hicDZW != null ? hicDZW.oyaOvpOs(jIvfTYNl) : null;
            if (hicDZWOyaOvpOs != null) {
                viewEszJ2B0a.requestRectangleOnScreen(JQAVH.eLbhX59K(hicDZWOyaOvpOs), false);
            }
            return Unit.INSTANCE;
        }
    }

    public static final androidx.compose.foundation.relocation.MY3jR aXYSYCVY(androidx.compose.ui.node.JQAVH jqavh) {
        return new MY3jR(jqavh);
    }

    public static final Rect eLbhX59K(fu36n3.HicDZW hicDZW) {
        return new Rect((int) hicDZW.rjljd6i(), (int) hicDZW.q1ORKN(), (int) hicDZW.zPJpxWz(), (int) hicDZW.ivfTYNl());
    }
}
