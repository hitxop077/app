package vtiwnr1;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class JQAVH implements ServiceConnection {
    private Context mApplicationContext;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends LNd998w {
        public MY3jR(xxi6q.RFQ3AA8 rfq3aa8, ComponentName componentName, Context context) {
            super(rfq3aa8, componentName, context);
        }
    }

    public Context getApplicationContext() {
        return this.mApplicationContext;
    }

    public abstract void onCustomTabsServiceConnected(ComponentName componentName, LNd998w lNd998w);

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (this.mApplicationContext == null) {
            throw new IllegalStateException("Custom Tabs Service connected before an applicationcontext has been provided.");
        }
        onCustomTabsServiceConnected(componentName, new MY3jR(xxi6q.RFQ3AA8.MY3jR.m8rcW6(iBinder), componentName, this.mApplicationContext));
    }

    public void setApplicationContext(Context context) {
        this.mApplicationContext = context;
    }
}
