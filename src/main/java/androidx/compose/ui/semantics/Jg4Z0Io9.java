package androidx.compose.ui.semantics;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Jg4Z0Io9 {
    public final Function2 aXYSYCVY;
    public boolean eLbhX59K;
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function2 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return obj == null ? obj2 : obj;
        }
    }

    public Jg4Z0Io9(String str, Function2 function2) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = function2;
    }

    public final boolean aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final Object eLbhX59K(Object obj, Object obj2) {
        return this.aXYSYCVY.invoke(obj, obj2);
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "AccessibilityKey: " + this.eszJ2B0a;
    }

    public final void zDWsfFRp(XR9Xco xR9Xco, KProperty kProperty, Object obj) {
        xR9Xco.eLbhX59K(this, obj);
    }

    public /* synthetic */ Jg4Z0Io9(String str, Function2 function2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? MY3jR.INSTANCE : function2);
    }

    public Jg4Z0Io9(String str, boolean z10) {
        this(str, null, 2, 0 == true ? 1 : 0);
        this.eLbhX59K = z10;
    }

    public Jg4Z0Io9(String str, boolean z10, Function2 function2) {
        this(str, function2);
        this.eLbhX59K = z10;
    }
}
