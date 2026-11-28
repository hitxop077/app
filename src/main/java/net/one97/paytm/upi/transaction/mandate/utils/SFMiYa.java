package net.one97.paytm.upi.transaction.mandate.utils;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class SFMiYa {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SFMiYa {
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, jGfEYZZVjlBl.ReIGTyWszSjUa);
            this.eszJ2B0a = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SFMiYa {
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String errorMsg) {
            super(null);
            Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
            this.eszJ2B0a = errorMsg;
        }
    }

    public /* synthetic */ SFMiYa(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public SFMiYa() {
    }
}
