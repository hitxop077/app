package com.google.android.gms.internal.time;

import com.google.android.gms.tasks.Task;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class VVpVRy implements LksRT6 {
    public final Jg4Z0Io9 aXYSYCVY;
    public final GMtmhHQ eLbhX59K;
    public final String eszJ2B0a;
    public boolean ivfTYNl;
    public final I1KGSb0S osx7Pl0E;
    public final Object zDWsfFRp;

    public VVpVRy(I1KGSb0S i1KGSb0S) {
        Jg4Z0Io9 jg4Z0Io9 = new Jg4Z0Io9(OQ2mkx.eszJ2B0a(), Db8eU7XV.eszJ2B0a("DelegatingInternalTimeSignalSupplier"));
        String str = "DelegatingInternalTimeSignalSupplier[" + System.identityHashCode(this) + "]";
        this.eszJ2B0a = str;
        this.zDWsfFRp = new Object();
        Objects.requireNonNull(i1KGSb0S);
        this.osx7Pl0E = i1KGSb0S;
        this.aXYSYCVY = jg4Z0Io9;
        GMtmhHQ gMtmhHQ = new GMtmhHQ() { // from class: com.google.android.gms.internal.time.Bv3FS
            @Override // com.google.android.gms.internal.time.GMtmhHQ
            public final void eszJ2B0a(H8UuVVi h8UuVVi) {
                VVpVRy.aXYSYCVY(this.eszJ2B0a, h8UuVVi);
            }
        };
        this.eLbhX59K = gMtmhHQ;
        i1KGSb0S.aXYSYCVY(gMtmhHQ);
        ((ANdw3bYe) Lx1jI.eszJ2B0a.osx7Pl0E()).osx7Pl0E("%s: Construction complete", str);
    }

    public static /* synthetic */ void aXYSYCVY(VVpVRy vVpVRy, H8UuVVi h8UuVVi) {
        synchronized (vVpVRy.zDWsfFRp) {
            try {
                if (vVpVRy.ivfTYNl) {
                    ((ANdw3bYe) Lx1jI.eszJ2B0a.osx7Pl0E()).aXYSYCVY("%s: Discarding timeSignal=%s, instance is disposed()", vVpVRy.eszJ2B0a, h8UuVVi);
                    return;
                }
                ((ANdw3bYe) Lx1jI.eszJ2B0a.osx7Pl0E()).aXYSYCVY("%s: Notifying listener about timeSignal=%s", vVpVRy.eszJ2B0a, h8UuVVi);
                Jg4Z0Io9 jg4Z0Io9 = vVpVRy.aXYSYCVY;
                Objects.requireNonNull(jg4Z0Io9);
                jg4Z0Io9.osx7Pl0E(h8UuVVi);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.time.LksRT6
    public final void eszJ2B0a(GMtmhHQ gMtmhHQ) {
        ((ANdw3bYe) Lx1jI.eszJ2B0a.osx7Pl0E()).aXYSYCVY("%s: Adding listener %s", this.eszJ2B0a, gMtmhHQ);
        synchronized (this.zDWsfFRp) {
            try {
                if (this.ivfTYNl) {
                    throw new IllegalStateException("dispose() has been called");
                }
                if (this.aXYSYCVY.aXYSYCVY() != 0) {
                    throw new IllegalStateException("listener already set");
                }
                Jg4Z0Io9 jg4Z0Io9 = this.aXYSYCVY;
                Objects.requireNonNull(gMtmhHQ);
                jg4Z0Io9.zDWsfFRp(gMtmhHQ);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final String toString() {
        String str;
        synchronized (this.zDWsfFRp) {
            str = "DelegatingInternalTimeSignalSupplier{supplierIdentity='" + this.eszJ2B0a + "', sharedTimeSignalSupplier=" + String.valueOf(this.osx7Pl0E) + ", internalListenersManager=" + String.valueOf(this.aXYSYCVY) + ", sharedTimeSignalSupplierListener=" + String.valueOf(this.eLbhX59K) + ", disposed=" + this.ivfTYNl + "}";
        }
        return str;
    }

    @Override // com.google.android.gms.internal.time.LksRT6
    public final Task zza() {
        ((ANdw3bYe) Lx1jI.eszJ2B0a.osx7Pl0E()).osx7Pl0E("%s: dispose() called", this.eszJ2B0a);
        synchronized (this.zDWsfFRp) {
            try {
                if (this.ivfTYNl) {
                    return a4dh7ol.Lx1jI.osx7Pl0E(null);
                }
                this.aXYSYCVY.ivfTYNl();
                this.ivfTYNl = true;
                this.osx7Pl0E.eLbhX59K(this.eLbhX59K);
                return this.osx7Pl0E.eszJ2B0a();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
