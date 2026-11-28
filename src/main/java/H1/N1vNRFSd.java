package H1;

import C1.JQAVH;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: loaded from: classes8.dex */
public abstract class N1vNRFSd {
    public static JQAVH eszJ2B0a = JQAVH.UNKNOWN;

    public class MY3jR extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            JQAVH jqavh;
            if (intent.getAction() == "android.media.action.HDMI_AUDIO_PLUG") {
                int intExtra = intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", -1);
                if (intExtra == 0) {
                    jqavh = JQAVH.NOT_DETECTED;
                } else if (intExtra != 1) {
                    return;
                } else {
                    jqavh = JQAVH.UNKNOWN;
                }
                JQAVH unused = N1vNRFSd.eszJ2B0a = jqavh;
            }
        }
    }

    public static void eLbhX59K(Context context) {
        context.registerReceiver(new MY3jR(), new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"));
    }

    public static JQAVH eszJ2B0a() {
        return H1.MY3jR.eszJ2B0a() != C1.W7Cnq5.CTV ? JQAVH.UNKNOWN : eszJ2B0a;
    }
}
