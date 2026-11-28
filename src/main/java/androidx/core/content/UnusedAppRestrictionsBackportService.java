package androidx.core.content;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import cmbbdm4y.AAnYcst;
import fc6oya3h.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class UnusedAppRestrictionsBackportService extends Service {
    public AAnYcst.MY3jR njNibPNp = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends AAnYcst.MY3jR {
        public MY3jR() {
        }

        @Override // cmbbdm4y.AAnYcst
        public void sgXstV(cmbbdm4y.MY3jR mY3jR) {
            if (mY3jR == null) {
                return;
            }
            UnusedAppRestrictionsBackportService.this.eszJ2B0a(new GU39Hcg(mY3jR));
        }
    }

    public abstract void eszJ2B0a(GU39Hcg gU39Hcg);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.njNibPNp;
    }
}
