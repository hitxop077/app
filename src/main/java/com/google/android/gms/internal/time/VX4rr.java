package com.google.android.gms.internal.time;

import com.google.android.gms.tasks.Task;
import java.lang.ref.WeakReference;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class VX4rr implements LksRT6 {
    public final Object aXYSYCVY = new Object();
    public final GMtmhHQ eLbhX59K;
    public final LksRT6 eszJ2B0a;
    public boolean ivfTYNl;
    public WeakReference zDWsfFRp;

    public VX4rr(LksRT6 lksRT6) {
        Objects.requireNonNull(lksRT6);
        this.eszJ2B0a = lksRT6;
        this.eLbhX59K = new GMtmhHQ() { // from class: com.google.android.gms.internal.time.AL02fFI
            @Override // com.google.android.gms.internal.time.GMtmhHQ
            public final void eszJ2B0a(H8UuVVi h8UuVVi) {
                VX4rr.aXYSYCVY(this.eszJ2B0a, h8UuVVi);
            }
        };
    }

    public static /* synthetic */ void aXYSYCVY(VX4rr vX4rr, H8UuVVi h8UuVVi) {
        synchronized (vX4rr.aXYSYCVY) {
            try {
                WeakReference weakReference = vX4rr.zDWsfFRp;
                if (weakReference == null) {
                    return;
                }
                GMtmhHQ gMtmhHQ = (GMtmhHQ) weakReference.get();
                if (gMtmhHQ == null) {
                    ((ANdw3bYe) Lx1jI.eszJ2B0a.osx7Pl0E()).eszJ2B0a("Not forwarding timeSignal: listener has been garbage collected");
                } else {
                    gMtmhHQ.eszJ2B0a(h8UuVVi);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.time.LksRT6
    public final void eszJ2B0a(GMtmhHQ gMtmhHQ) {
        synchronized (this.aXYSYCVY) {
            try {
                if (this.ivfTYNl) {
                    throw new IllegalStateException("dispose() has been called");
                }
                WeakReference weakReference = this.zDWsfFRp;
                if (weakReference != null) {
                    throw new IllegalStateException("Listener already set:" + weakReference.toString());
                }
                this.zDWsfFRp = new WeakReference(gMtmhHQ);
                this.eszJ2B0a.eszJ2B0a(this.eLbhX59K);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.time.LksRT6
    public final Task zza() {
        synchronized (this.aXYSYCVY) {
            this.ivfTYNl = true;
            this.zDWsfFRp = null;
        }
        return this.eszJ2B0a.zza();
    }
}
