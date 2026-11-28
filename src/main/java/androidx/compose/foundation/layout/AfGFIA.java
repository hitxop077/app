package androidx.compose.foundation.layout;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AfGFIA extends ItX6BnZf {
    public static final AfGFIA dUI84;
    public static final AfGFIA oZ7qYn;
    public static final MY3jR osx7Pl0E = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AfGFIA eszJ2B0a() {
            return AfGFIA.oZ7qYn;
        }

        public MY3jR() {
        }
    }

    static {
        int i10 = 0;
        Function1 function1 = null;
        dUI84 = new AfGFIA(ItX6BnZf.MY3jR.Visible, 0, i10, null, function1, 30, null);
        oZ7qYn = new AfGFIA(ItX6BnZf.MY3jR.Clip, i10, 0, function1, null, 30, null);
    }

    public /* synthetic */ AfGFIA(ItX6BnZf.MY3jR mY3jR, int i10, int i11, Function1 function1, Function1 function2, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(mY3jR, (i12 & 2) != 0 ? 0 : i10, (i12 & 4) != 0 ? 0 : i11, (i12 & 8) != 0 ? null : function1, (i12 & 16) != 0 ? null : function2);
    }

    public AfGFIA(ItX6BnZf.MY3jR mY3jR, int i10, int i11, Function1 function1, Function1 function2) {
        super(mY3jR, i10, i11, function1, function2, null);
    }
}
