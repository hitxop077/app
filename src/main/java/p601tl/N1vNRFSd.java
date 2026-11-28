package p601tl;

import android.content.Context;
import android.view.View;
import net.one97.paytm.R;
import p497q7.JmXmcSi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class N1vNRFSd {

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public final /* synthetic */ JmXmcSi njNibPNp;

        public MY3jR(JmXmcSi jmXmcSi) {
            this.njNibPNp = jmXmcSi;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.njNibPNp.cancel();
        }
    }

    public static void eszJ2B0a(Context context, String str, String str2) {
        JmXmcSi jmXmcSi = new JmXmcSi(context);
        jmXmcSi.setTitle(str);
        jmXmcSi.zDWsfFRp(str2);
        jmXmcSi.eLbhX59K(-3, context.getResources().getString(R.string.p2p_ok), new MY3jR(jmXmcSi));
        jmXmcSi.show();
    }
}
