package p549s;

import android.os.Bundle;
import java.util.Locale;
import p306k.MY3jR;
import p579t.W7Cnq5;
import p610u.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class N1vNRFSd implements MY3jR.AAnYcst {
    public AAnYcst aXYSYCVY;
    public AAnYcst eszJ2B0a;

    public static void aXYSYCVY(AAnYcst aAnYcst, String str, Bundle bundle) {
        if (aAnYcst == null) {
            return;
        }
        aAnYcst.jAM6dcNA(str, bundle);
    }

    public final void eLbhX59K(String str, Bundle bundle) {
        aXYSYCVY("clx".equals(bundle.getString("_o")) ? this.eszJ2B0a : this.aXYSYCVY, str, bundle);
    }

    @Override // k.MY3jR.AAnYcst
    public void eszJ2B0a(int i10, Bundle bundle) {
        String string;
        W7Cnq5.osx7Pl0E().rjljd6i(String.format(Locale.US, "Analytics listener received message. ID: %d, Extras: %s", Integer.valueOf(i10), bundle));
        if (bundle == null || (string = bundle.getString("name")) == null) {
            return;
        }
        Bundle bundle2 = bundle.getBundle("params");
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        eLbhX59K(string, bundle2);
    }

    public void ivfTYNl(AAnYcst aAnYcst) {
        this.eszJ2B0a = aAnYcst;
    }

    public void zDWsfFRp(AAnYcst aAnYcst) {
        this.aXYSYCVY = aAnYcst;
    }
}
