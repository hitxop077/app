package coil.util;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JmXmcSi implements ComponentCallbacks2, coil.network.N1vNRFSd.MY3jR {
    public static final MY3jR fdmP9GD = new MY3jR(null);
    public final coil.network.N1vNRFSd gmzPK;
    public final Context njNibPNp;
    public final WeakReference vo5p9AUA;
    public final AtomicBoolean xINpNt2d;
    public volatile boolean zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public JmXmcSi(coil.W7Cnq5 w7Cnq5, Context context, boolean z10) {
        coil.network.N1vNRFSd rfq3aa8;
        this.njNibPNp = context;
        this.vo5p9AUA = new WeakReference(w7Cnq5);
        if (z10) {
            w7Cnq5.dUI84();
            rfq3aa8 = coil.network.XbU7b.eszJ2B0a(context, this, null);
        } else {
            rfq3aa8 = new coil.network.RFQ3AA8();
        }
        this.gmzPK = rfq3aa8;
        this.zYD7SXW6 = rfq3aa8.isOnline();
        this.xINpNt2d = new AtomicBoolean(false);
    }

    public final boolean aXYSYCVY() {
        return this.zYD7SXW6;
    }

    public final void eLbhX59K() {
        this.njNibPNp.registerComponentCallbacks(this);
    }

    @Override // coil.network.N1vNRFSd.MY3jR
    public void eszJ2B0a(boolean z10) {
        Unit unit;
        coil.W7Cnq5 w7Cnq5 = (coil.W7Cnq5) this.vo5p9AUA.get();
        if (w7Cnq5 != null) {
            w7Cnq5.dUI84();
            this.zYD7SXW6 = z10;
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            zDWsfFRp();
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        if (((coil.W7Cnq5) this.vo5p9AUA.get()) == null) {
            zDWsfFRp();
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        onTrimMemory(80);
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i10) {
        Unit unit;
        coil.W7Cnq5 w7Cnq5 = (coil.W7Cnq5) this.vo5p9AUA.get();
        if (w7Cnq5 != null) {
            w7Cnq5.dUI84();
            w7Cnq5.qLLw0g(i10);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            zDWsfFRp();
        }
    }

    public final void zDWsfFRp() {
        if (this.xINpNt2d.getAndSet(true)) {
            return;
        }
        this.njNibPNp.unregisterComponentCallbacks(this);
        this.gmzPK.shutdown();
    }
}
