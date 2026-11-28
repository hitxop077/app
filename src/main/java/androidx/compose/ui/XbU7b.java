package androidx.compose.ui;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b implements JQAVH {
    public final JQAVH ivfTYNl;
    public final JQAVH zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function2 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final String invoke(String str, JQAVH.AAnYcst aAnYcst) {
            if (str.length() == 0) {
                return aAnYcst.toString();
            }
            return str + ", " + aAnYcst;
        }
    }

    public XbU7b(JQAVH jqavh, JQAVH jqavh2) {
        this.zDWsfFRp = jqavh;
        this.ivfTYNl = jqavh2;
    }

    @Override // androidx.compose.ui.JQAVH
    public boolean aXYSYCVY(Function1 function1) {
        return this.zDWsfFRp.aXYSYCVY(function1) && this.ivfTYNl.aXYSYCVY(function1);
    }

    @Override // androidx.compose.ui.JQAVH
    public boolean eLbhX59K(Function1 function1) {
        return this.zDWsfFRp.eLbhX59K(function1) || this.ivfTYNl.eLbhX59K(function1);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof XbU7b)) {
            return false;
        }
        XbU7b xbU7b = (XbU7b) obj;
        return Intrinsics.areEqual(this.zDWsfFRp, xbU7b.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, xbU7b.ivfTYNl);
    }

    @Override // androidx.compose.ui.JQAVH
    public Object eszJ2B0a(Object obj, Function2 function2) {
        return this.ivfTYNl.eszJ2B0a(this.zDWsfFRp.eszJ2B0a(obj, function2), function2);
    }

    public int hashCode() {
        return this.zDWsfFRp.hashCode() + (this.ivfTYNl.hashCode() * 31);
    }

    public final JQAVH qLLw0g() {
        return this.zDWsfFRp;
    }

    public String toString() {
        return '[' + ((String) eszJ2B0a("", MY3jR.INSTANCE)) + ']';
    }

    public final JQAVH zDWsfFRp() {
        return this.ivfTYNl;
    }
}
