package Z;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AAnYcst implements MY3jR.AAnYcst {
    private final WeakReference<MY3jR.AAnYcst> appStateCallback;
    private final MY3jR appStateMonitor;
    private p307k0.LNd998w currentAppState;
    private boolean isRegisteredForAppState;

    public AAnYcst() {
        this(MY3jR.ivfTYNl());
    }

    public p307k0.LNd998w getAppState() {
        return this.currentAppState;
    }

    public WeakReference<MY3jR.AAnYcst> getAppStateCallback() {
        return this.appStateCallback;
    }

    public void incrementTsnsCount(int i10) {
        this.appStateMonitor.oZ7qYn(i10);
    }

    @Override // Z.MY3jR.AAnYcst
    public void onUpdateAppState(p307k0.LNd998w lNd998w) {
        p307k0.LNd998w lNd998w2 = this.currentAppState;
        p307k0.LNd998w lNd998w3 = p307k0.LNd998w.APPLICATION_PROCESS_STATE_UNKNOWN;
        if (lNd998w2 == lNd998w3) {
            this.currentAppState = lNd998w;
        } else {
            if (lNd998w2 == lNd998w || lNd998w == lNd998w3) {
                return;
            }
            this.currentAppState = p307k0.LNd998w.FOREGROUND_BACKGROUND;
        }
    }

    public void registerForAppState() {
        if (this.isRegisteredForAppState) {
            return;
        }
        this.currentAppState = this.appStateMonitor.zDWsfFRp();
        this.appStateMonitor.uYRSwDm(this.appStateCallback);
        this.isRegisteredForAppState = true;
    }

    public void unregisterForAppState() {
        if (this.isRegisteredForAppState) {
            this.appStateMonitor.rtsRj(this.appStateCallback);
            this.isRegisteredForAppState = false;
        }
    }

    public AAnYcst(MY3jR mY3jR) {
        this.isRegisteredForAppState = false;
        this.currentAppState = p307k0.LNd998w.APPLICATION_PROCESS_STATE_UNKNOWN;
        this.appStateMonitor = mY3jR;
        this.appStateCallback = new WeakReference<>(this);
    }
}
