package androidx.browser.customtabs;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import xxi6q.AAnYcst;
import xxi6q.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class PostMessageService extends Service {
    public N1vNRFSd.MY3jR njNibPNp = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends N1vNRFSd.MY3jR {
        public MY3jR() {
        }

        @Override // xxi6q.N1vNRFSd
        public void kwniG(AAnYcst aAnYcst, String str, Bundle bundle) {
            aAnYcst.gUh8W(str, bundle);
        }

        @Override // xxi6q.N1vNRFSd
        public void mdZSo(AAnYcst aAnYcst, Bundle bundle) {
            aAnYcst.kYt7w(bundle);
        }

        @Override // xxi6q.N1vNRFSd
        public int osx7Pl0E() {
            return 1;
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.njNibPNp;
    }
}
