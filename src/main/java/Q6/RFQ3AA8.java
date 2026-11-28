package Q6;

import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.VI3TfJlk;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class RFQ3AA8 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements androidx.lifecycle.N1vNRFSd {
        public final /* synthetic */ Function0 njNibPNp;
        public final /* synthetic */ VI3TfJlk vo5p9AUA;

        public MY3jR(Function0 function0, VI3TfJlk vI3TfJlk) {
            this.njNibPNp = function0;
            this.vo5p9AUA = vI3TfJlk;
        }

        @Override // androidx.lifecycle.N1vNRFSd
        public void onDestroy(RkdvoZ owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            this.njNibPNp.invoke();
            this.vo5p9AUA.zDWsfFRp(this);
        }
    }

    public static final void eszJ2B0a(VI3TfJlk vI3TfJlk, Function0 block) {
        Intrinsics.checkNotNullParameter(vI3TfJlk, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        vI3TfJlk.eszJ2B0a(new MY3jR(block, vI3TfJlk));
    }
}
