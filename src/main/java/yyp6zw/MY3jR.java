package yyp6zw;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import tggxc6x.FzJ.qYkcJkCHDCbfS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class MY3jR {
    public volatile Context aXYSYCVY;
    public final Set eszJ2B0a = new CopyOnWriteArraySet();

    public final void aXYSYCVY() {
        this.aXYSYCVY = null;
    }

    public final void eLbhX59K(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.aXYSYCVY = context;
        Iterator it2 = this.eszJ2B0a.iterator();
        while (it2.hasNext()) {
            ((AAnYcst) it2.next()).onContextAvailable(context);
        }
    }

    public final void ivfTYNl(AAnYcst listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.eszJ2B0a.remove(listener);
    }

    public final Context zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public final void eszJ2B0a(AAnYcst aAnYcst) {
        Intrinsics.checkNotNullParameter(aAnYcst, qYkcJkCHDCbfS.KFyOFSc);
        Context context = this.aXYSYCVY;
        if (context != null) {
            aAnYcst.onContextAvailable(context);
        }
        this.eszJ2B0a.add(aAnYcst);
    }
}
