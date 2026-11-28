package androidx.activity;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AfGFIA {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ZKBAd {
        public final /* synthetic */ Function1 eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(boolean z10, Function1 function1) {
            super(z10);
            this.eszJ2B0a = function1;
        }

        @Override // androidx.activity.ZKBAd
        public void handleOnBackPressed() {
            this.eszJ2B0a.invoke(this);
        }
    }

    public static /* synthetic */ ZKBAd aXYSYCVY(EY5bX eY5bX, androidx.lifecycle.RkdvoZ rkdvoZ, boolean z10, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            rkdvoZ = null;
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return eszJ2B0a(eY5bX, rkdvoZ, z10, function1);
    }

    public static final ZKBAd eszJ2B0a(EY5bX eY5bX, androidx.lifecycle.RkdvoZ rkdvoZ, boolean z10, Function1 onBackPressed) {
        Intrinsics.checkNotNullParameter(eY5bX, "<this>");
        Intrinsics.checkNotNullParameter(onBackPressed, "onBackPressed");
        MY3jR mY3jR = new MY3jR(z10, onBackPressed);
        if (rkdvoZ != null) {
            eY5bX.rjljd6i(rkdvoZ, mY3jR);
            return mY3jR;
        }
        eY5bX.oZ7qYn(mY3jR);
        return mY3jR;
    }
}
