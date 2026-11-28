package wu;

import android.os.Handler;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.random.Random;
import p133ea.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class MY3jR implements Runnable {
    public final /* synthetic */ Handler njNibPNp;

    public MY3jR(Handler handler) {
        this.njNibPNp = handler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            List list = HicDZW.eszJ2B0a;
            Unit unit = Unit.INSTANCE;
            cflp1x3.MY3jR.eszJ2B0a.eszJ2B0a();
            int iNextInt = Random.INSTANCE.nextInt(list.size());
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                try {
                    ((Function0) list.get((iNextInt + i10) % list.size())).invoke();
                    break;
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable unused2) {
        }
        this.njNibPNp.post(this);
    }
}
