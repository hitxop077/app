package com.google.android.gms.internal.time;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class IxACKa implements LksRT6 {
    public final YcaGN aXYSYCVY;
    public final O0DWnU eLbhX59K;
    public final VI3TfJlk eszJ2B0a;
    public final Jg4Z0Io9 ivfTYNl;
    public boolean osx7Pl0E;
    public final Object zDWsfFRp;

    public IxACKa(Context context, VI3TfJlk vI3TfJlk, zzk zzkVar, Executor executor) {
        BgOcqi bgOcqi = new BgOcqi(context, zzkVar);
        O0DWnU o0DWnU = new O0DWnU(zzkVar);
        Jg4Z0Io9 jg4Z0Io9 = new Jg4Z0Io9(executor, Db8eU7XV.eszJ2B0a("BasicInternalTimeSignalSupplier"));
        this.zDWsfFRp = new Object();
        this.aXYSYCVY = bgOcqi;
        Objects.requireNonNull(vI3TfJlk);
        this.eszJ2B0a = vI3TfJlk;
        this.eLbhX59K = o0DWnU;
        this.ivfTYNl = jg4Z0Io9;
    }

    public final void aXYSYCVY() {
        synchronized (this.zDWsfFRp) {
            this.ivfTYNl.ivfTYNl();
            this.aXYSYCVY.zza();
            this.osx7Pl0E = true;
        }
    }

    public final void eLbhX59K(zzq zzqVar) {
        synchronized (this.zDWsfFRp) {
            try {
                if (this.osx7Pl0E) {
                    return;
                }
                O0DWnU o0DWnU = this.eLbhX59K;
                zzo zzoVarYxejkub = zzqVar.yxejkub();
                H8UuVVi h8UuVVi = new H8UuVVi(zzqVar.qLLw0g(), zzqVar.q1ORKN(), cfjx7a8d.AAnYcst.osx7Pl0E(o0DWnU.eszJ2B0a(zzoVarYxejkub.qLLw0g()), zzoVarYxejkub.q1ORKN()), zzqVar.fIz14cTt(), zzqVar.egsKh());
                H8UuVVi h8UuVVi2 = (H8UuVVi) this.ivfTYNl.eLbhX59K();
                if (h8UuVVi2 == null || !h8UuVVi2.eszJ2B0a().eLbhX59K(h8UuVVi.eszJ2B0a())) {
                    this.ivfTYNl.osx7Pl0E(h8UuVVi);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.time.LksRT6
    public final void eszJ2B0a(GMtmhHQ gMtmhHQ) {
        synchronized (this.zDWsfFRp) {
            try {
                if (this.osx7Pl0E) {
                    throw new IllegalStateException("dispose() has been called");
                }
                if (this.ivfTYNl.aXYSYCVY() != 0) {
                    throw new IllegalStateException("Listener already set");
                }
                Jg4Z0Io9 jg4Z0Io9 = this.ivfTYNl;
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
            str = "BasicInternalTimeSignalSupplier{parentInitializer=" + String.valueOf(this.eszJ2B0a) + ", tickerFactory=" + String.valueOf(this.eLbhX59K) + ", internalListenersManager=" + String.valueOf(this.ivfTYNl) + ", timeSignalResultReceiver=" + String.valueOf(this.aXYSYCVY) + ", disposed=" + this.osx7Pl0E + "}";
        }
        return str;
    }

    public final void zDWsfFRp() {
        this.aXYSYCVY.eszJ2B0a(null, new wodoxfe.MY3jR() { // from class: com.google.android.gms.internal.time.ZSCv5
            @Override // wodoxfe.MY3jR
            public final void accept(Object obj) {
                this.eszJ2B0a.eLbhX59K((zzq) obj);
            }
        });
    }

    @Override // com.google.android.gms.internal.time.LksRT6
    public final Task zza() {
        synchronized (this.zDWsfFRp) {
            try {
                if (this.osx7Pl0E) {
                    return a4dh7ol.Lx1jI.osx7Pl0E(null);
                }
                aXYSYCVY();
                return this.eszJ2B0a.zzb();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
