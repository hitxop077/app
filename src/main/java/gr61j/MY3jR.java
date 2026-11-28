package gr61j;

import android.view.FrameMetrics;
import android.view.View;
import android.view.Window;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR implements Window.OnFrameMetricsAvailableListener {
    public boolean aXYSYCVY;
    public final List eLbhX59K;
    public final List eszJ2B0a;
    public final List zDWsfFRp;

    public MY3jR(List delegates) {
        Intrinsics.checkNotNullParameter(delegates, "delegates");
        this.eszJ2B0a = delegates;
        this.eLbhX59K = new ArrayList();
        this.zDWsfFRp = new ArrayList();
    }

    public final void aXYSYCVY(Window.OnFrameMetricsAvailableListener delegate, Window window) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(window, "window");
        synchronized (this) {
            try {
                if (this.aXYSYCVY) {
                    this.zDWsfFRp.add(delegate);
                } else {
                    boolean zIsEmpty = this.eszJ2B0a.isEmpty();
                    this.eszJ2B0a.remove(delegate);
                    if (!zIsEmpty && this.eszJ2B0a.isEmpty()) {
                        window.removeOnFrameMetricsAvailableListener(this);
                        window.getDecorView().setTag(VI3TfJlk.metricsDelegator, null);
                    }
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void eszJ2B0a(Window.OnFrameMetricsAvailableListener delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        synchronized (this) {
            try {
                if (this.aXYSYCVY) {
                    this.eLbhX59K.add(delegate);
                } else {
                    this.eszJ2B0a.add(delegate);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.view.Window.OnFrameMetricsAvailableListener
    public void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i10) {
        View decorView;
        synchronized (this) {
            try {
                this.aXYSYCVY = true;
                Iterator it2 = this.eszJ2B0a.iterator();
                while (it2.hasNext()) {
                    ((Window.OnFrameMetricsAvailableListener) it2.next()).onFrameMetricsAvailable(window, frameMetrics, i10);
                }
                if (!this.eLbhX59K.isEmpty()) {
                    Iterator it3 = this.eLbhX59K.iterator();
                    while (it3.hasNext()) {
                        this.eszJ2B0a.add((Window.OnFrameMetricsAvailableListener) it3.next());
                    }
                    this.eLbhX59K.clear();
                }
                if (!this.zDWsfFRp.isEmpty()) {
                    boolean zIsEmpty = this.eszJ2B0a.isEmpty();
                    Iterator it4 = this.zDWsfFRp.iterator();
                    while (it4.hasNext()) {
                        this.eszJ2B0a.remove((Window.OnFrameMetricsAvailableListener) it4.next());
                    }
                    this.zDWsfFRp.clear();
                    if (!zIsEmpty && this.eszJ2B0a.isEmpty()) {
                        if (window != null) {
                            window.removeOnFrameMetricsAvailableListener(this);
                        }
                        if (window != null && (decorView = window.getDecorView()) != null) {
                            decorView.setTag(VI3TfJlk.metricsDelegator, null);
                        }
                    }
                }
                this.aXYSYCVY = false;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (window != null) {
            U080F.MY3jR mY3jR = U080F.osx7Pl0E;
            View decorView2 = window.getDecorView();
            Intrinsics.checkNotNullExpressionValue(decorView2, "window.decorView");
            U080F u080fEszJ2B0a = mY3jR.aXYSYCVY(decorView2).eszJ2B0a();
            if (u080fEszJ2B0a != null) {
                u080fEszJ2B0a.aXYSYCVY();
            }
        }
    }
}
