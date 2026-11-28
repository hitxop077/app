package gr61j;

import android.view.Choreographer;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class W7Cnq5 extends VVpVRy {
    public final List dUI84;
    public final Choreographer ivfTYNl;
    public final RFQ3AA8 oZ7qYn;
    public final U080F.AAnYcst osx7Pl0E;
    public final MY3jR rjljd6i;
    public final WeakReference zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SFMiYa {
        public final /* synthetic */ W7Cnq5 aXYSYCVY;
        public final /* synthetic */ XbU7b eszJ2B0a;

        public MY3jR(XbU7b xbU7b, W7Cnq5 w7Cnq5) {
            this.eszJ2B0a = xbU7b;
            this.aXYSYCVY = w7Cnq5;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W7Cnq5(XbU7b jankStats, View view) {
        super(jankStats);
        Intrinsics.checkNotNullParameter(jankStats, "jankStats");
        Intrinsics.checkNotNullParameter(view, "view");
        this.zDWsfFRp = new WeakReference(view);
        Choreographer choreographer = Choreographer.getInstance();
        Intrinsics.checkNotNullExpressionValue(choreographer, "getInstance()");
        this.ivfTYNl = choreographer;
        this.osx7Pl0E = U080F.osx7Pl0E.aXYSYCVY(view);
        ArrayList arrayList = new ArrayList();
        this.dUI84 = arrayList;
        this.oZ7qYn = new RFQ3AA8(0L, 0L, false, arrayList);
        this.rjljd6i = new MY3jR(jankStats, this);
    }

    public final U080F.AAnYcst dUI84() {
        return this.osx7Pl0E;
    }

    public final long ivfTYNl(View view) {
        return AAnYcst.njNibPNp.aXYSYCVY(view);
    }

    public final List oZ7qYn() {
        return this.dUI84;
    }

    public final long osx7Pl0E() throws IllegalAccessException {
        Object obj = AAnYcst.njNibPNp.eszJ2B0a().get(this.ivfTYNl);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Long");
        return ((Long) obj).longValue();
    }

    public final WeakReference zDWsfFRp() {
        return this.zDWsfFRp;
    }
}
