package androidx.multidex;

import android.app.Application;
import android.content.Context;
import com.pairip.StartupLauncher;
import isp3n1.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class MultiDexApplication extends Application {
    static {
        StartupLauncher.launch();
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        MY3jR.q1ORKN(this);
    }
}
