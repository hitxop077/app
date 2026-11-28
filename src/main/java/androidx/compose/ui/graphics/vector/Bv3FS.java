package androidx.compose.ui.graphics.vector;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Bv3FS {
    public Function1 eszJ2B0a;

    public /* synthetic */ Bv3FS(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public Function1 aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final void eLbhX59K() {
        Function1 function1AXYSYCVY = aXYSYCVY();
        if (function1AXYSYCVY != null) {
            function1AXYSYCVY.invoke(this);
        }
    }

    public abstract void eszJ2B0a(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b);

    public void zDWsfFRp(Function1 function1) {
        this.eszJ2B0a = function1;
    }

    public Bv3FS() {
    }
}
