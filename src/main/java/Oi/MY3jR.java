package Oi;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import net.one97.paytm.phoenix.fragmented.Db8eU7XV;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface MY3jR {

    /* JADX INFO: renamed from: Oi.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class C0147MY3jR {
        public static /* synthetic */ void eszJ2B0a(MY3jR mY3jR, Intent intent, int i10, int i11, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startActivityForResult");
            }
            if ((i12 & 4) != 0) {
                i11 = 0;
            }
            mY3jR.w8CBmK(intent, i10, i11);
        }
    }

    void cYUiV(String[] strArr, int i10);

    Context ca3iT();

    FragmentActivity getContainerActivity();

    by9d0b1.AAnYcst iQPti(boolean z10);

    Db8eU7XV jZtQfzH();

    void w8CBmK(Intent intent, int i10, int i11);
}
