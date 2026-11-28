package bcbyb2;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.measurement.TcuEr;
import com.google.android.gms.measurement.internal.zzaf;
import com.google.android.gms.measurement.internal.zzak;
import com.google.android.gms.measurement.internal.zzbh;
import com.google.android.gms.measurement.internal.zzok;
import com.google.android.gms.measurement.internal.zzp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Eu8HaRy extends JyjRhy {
    public final NDCqtK dUI84;
    public final BKEAPb eLbhX59K;
    public volatile Boolean ivfTYNl;
    public final List oZ7qYn;
    public final XR9Xco osx7Pl0E;
    public final XR9Xco rjljd6i;
    public Rdh1Vb zDWsfFRp;

    public Eu8HaRy(RwTuuqnz rwTuuqnz) {
        super(rwTuuqnz);
        this.oZ7qYn = new ArrayList();
        this.dUI84 = new NDCqtK(rwTuuqnz.zzb());
        this.eLbhX59K = new BKEAPb(this);
        this.osx7Pl0E = new B7bW3g(this, rwTuuqnz);
        this.rjljd6i = new TcB7WRNu(this, rwTuuqnz);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cn2fu() {
        q1ORKN();
        this.dUI84.eLbhX59K();
        this.osx7Pl0E.aXYSYCVY(((Long) Qq2TyU2J.sgXstV.eszJ2B0a(null)).longValue());
    }

    public static /* synthetic */ void gA0EO(Eu8HaRy eu8HaRy, ComponentName componentName) {
        eu8HaRy.q1ORKN();
        if (eu8HaRy.zDWsfFRp != null) {
            eu8HaRy.zDWsfFRp = null;
            eu8HaRy.dUI84().ceTXybVl().aXYSYCVY("Disconnected from device MeasurementService", componentName);
            eu8HaRy.q1ORKN();
            eu8HaRy.jNLC3lHE();
        }
    }

    public static /* synthetic */ void rCZ0V(Eu8HaRy eu8HaRy) {
        eu8HaRy.q1ORKN();
        if (eu8HaRy.pXVfQS()) {
            eu8HaRy.dUI84().ceTXybVl().eszJ2B0a("Inactivity, disconnecting from the service");
            eu8HaRy.kOOHmYh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void supclA() {
        q1ORKN();
        dUI84().ceTXybVl().aXYSYCVY("Processing queued up service tasks", Integer.valueOf(this.oZ7qYn.size()));
        Iterator it2 = this.oZ7qYn.iterator();
        while (it2.hasNext()) {
            try {
                ((Runnable) it2.next()).run();
            } catch (RuntimeException e10) {
                dUI84().gA0EO().aXYSYCVY("Task exception while flushing queue", e10);
            }
        }
        this.oZ7qYn.clear();
        this.rjljd6i.eszJ2B0a();
    }

    private final void ydGaB1bU(Runnable runnable) {
        q1ORKN();
        if (pXVfQS()) {
            runnable.run();
        } else {
            if (this.oZ7qYn.size() >= 1000) {
                dUI84().gA0EO().eszJ2B0a("Discarding data. Max runnable queue size reached");
                return;
            }
            this.oZ7qYn.add(runnable);
            this.rjljd6i.aXYSYCVY(60000L);
            jNLC3lHE();
        }
    }

    public final void aNB31q(AtomicReference atomicReference) {
        q1ORKN();
        oyaOvpOs();
        ydGaB1bU(new XxnYoM8(this, atomicReference, yRhi0ouT(false)));
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ LNd998w aXYSYCVY() {
        return super.aXYSYCVY();
    }

    public final void ajI4U(boolean z10) {
        q1ORKN();
        oyaOvpOs();
        if ((!TcuEr.eszJ2B0a() || !eLbhX59K().jAM6dcNA(Qq2TyU2J.wzitIAJ8)) && z10) {
            yxejkub().fk0tr();
        }
        ydGaB1bU(new Runnable() { // from class: bcbyb2.GXDtP
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.akPTh9t();
            }
        });
    }

    public final /* synthetic */ void akPTh9t() {
        Rdh1Vb rdh1Vb = this.zDWsfFRp;
        if (rdh1Vb == null) {
            dUI84().gA0EO().eszJ2B0a("Failed to send storage consent settings to service");
            return;
        }
        try {
            zzp zzpVarYRhi0ouT = yRhi0ouT(false);
            f5zilcb.VVpVRy.uTIfLNK0(zzpVarYRhi0ouT);
            rdh1Vb.lJEvO(zzpVarYRhi0ouT);
            cn2fu();
        } catch (RemoteException e10) {
            dUI84().gA0EO().aXYSYCVY("Failed to send storage consent settings to the service", e10);
        }
    }

    public final boolean baBvqf() {
        q1ORKN();
        oyaOvpOs();
        return !gbFHS2() || oZ7qYn().jwHWK() >= 200900;
    }

    public final void bzHsCEa() {
        q1ORKN();
        oyaOvpOs();
        zzp zzpVarYRhi0ouT = yRhi0ouT(true);
        yxejkub().z3luKc();
        ydGaB1bU(new X7A0Z9c(this, zzpVarYRhi0ouT));
    }

    public final void ceTXybVl(com.google.android.gms.internal.measurement.MkXy0K3 mkXy0K3, String str, String str2) {
        q1ORKN();
        oyaOvpOs();
        ydGaB1bU(new FL9zl3(this, str, str2, yRhi0ouT(false), mkXy0K3));
    }

    public final void d3penA(com.google.android.gms.internal.measurement.MkXy0K3 mkXy0K3, String str, String str2, boolean z10) {
        q1ORKN();
        oyaOvpOs();
        ydGaB1bU(new S2Bdu(this, str, str2, yRhi0ouT(false), z10, mkXy0K3));
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ O4dWSEah dUI84() {
        return super.dUI84();
    }

    public final void dhljW() {
        q1ORKN();
        oyaOvpOs();
        ydGaB1bU(new DVE5E(this, yRhi0ouT(true)));
    }

    public final void e13FQ6(Bundle bundle) {
        q1ORKN();
        oyaOvpOs();
        if (eLbhX59K().jAM6dcNA(Qq2TyU2J.iQJlO)) {
            ydGaB1bU(new IFn8JoK(this, yRhi0ouT(false), bundle));
        }
    }

    @Override // bcbyb2.JyjRhy
    public final boolean eImdmIyv() {
        return false;
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ GU39Hcg eLbhX59K() {
        return super.eLbhX59K();
    }

    public final void eTQUrp(Bundle bundle) {
        q1ORKN();
        oyaOvpOs();
        ydGaB1bU(new VAi7Yi(this, yRhi0ouT(false), bundle));
    }

    public final void egsKh(com.google.android.gms.internal.measurement.MkXy0K3 mkXy0K3, zzbh zzbhVar, String str) {
        q1ORKN();
        oyaOvpOs();
        if (oZ7qYn().rtsRj(12451000) == 0) {
            ydGaB1bU(new ND6vh(this, zzbhVar, str, mkXy0K3));
        } else {
            dUI84().d3penA().eszJ2B0a("Not bundling data. Service unavailable or out of date");
            oZ7qYn().jNLC3lHE(mkXy0K3, new byte[0]);
        }
    }

    public final void f4bPf(zzaf zzafVar) {
        f5zilcb.VVpVRy.uTIfLNK0(zzafVar);
        q1ORKN();
        oyaOvpOs();
        ydGaB1bU(new UqxrpY(this, true, yRhi0ouT(true), yxejkub().wtGiK9b(zzafVar), new zzaf(zzafVar), zzafVar));
    }

    public final void fIz14cTt(AtomicReference atomicReference, Bundle bundle) {
        q1ORKN();
        oyaOvpOs();
        ydGaB1bU(new WGMCB1(this, atomicReference, yRhi0ouT(false), bundle));
    }

    public final void gOqrBax() {
        q1ORKN();
        oyaOvpOs();
        ydGaB1bU(new ITxD9(this, yRhi0ouT(true)));
    }

    public final boolean gbFHS2() {
        boolean z10;
        q1ORKN();
        oyaOvpOs();
        if (this.ivfTYNl == null) {
            q1ORKN();
            oyaOvpOs();
            Boolean boolMyMyVU = osx7Pl0E().myMyVU();
            boolean z11 = true;
            if (boolMyMyVU == null || !boolMyMyVU.booleanValue()) {
                boolean z12 = false;
                if (uYRSwDm().eTQUrp() == 1) {
                    z10 = true;
                } else {
                    dUI84().ceTXybVl().eszJ2B0a("Checking service availability");
                    int iRtsRj = oZ7qYn().rtsRj(12451000);
                    if (iRtsRj != 0) {
                        if (iRtsRj == 1) {
                            dUI84().ceTXybVl().eszJ2B0a("Service missing");
                        } else if (iRtsRj != 2) {
                            if (iRtsRj == 3) {
                                dUI84().d3penA().eszJ2B0a("Service disabled");
                            } else if (iRtsRj == 9) {
                                dUI84().d3penA().eszJ2B0a("Service invalid");
                            } else if (iRtsRj != 18) {
                                dUI84().d3penA().aXYSYCVY("Unexpected service status", Integer.valueOf(iRtsRj));
                            } else {
                                dUI84().d3penA().eszJ2B0a("Service updating");
                            }
                            z10 = false;
                            z11 = false;
                        } else {
                            dUI84().jdF33N().eszJ2B0a("Service container out of date");
                            if (oZ7qYn().jwHWK() >= 17443) {
                                z11 = boolMyMyVU == null;
                                z10 = false;
                            }
                        }
                        z10 = true;
                        z11 = false;
                    } else {
                        dUI84().ceTXybVl().eszJ2B0a("Service available");
                    }
                    z10 = true;
                }
                if (z11 || !eLbhX59K().rtsRj()) {
                    z12 = z10;
                } else {
                    dUI84().gA0EO().eszJ2B0a("No way to upload. Consider using the full version of Analytics");
                }
                if (z12) {
                    osx7Pl0E().bsO5Vo(z11);
                }
            }
            this.ivfTYNl = Boolean.valueOf(z11);
        }
        return this.ivfTYNl.booleanValue();
    }

    public final zzak hOK23P5() {
        q1ORKN();
        oyaOvpOs();
        Rdh1Vb rdh1Vb = this.zDWsfFRp;
        if (rdh1Vb == null) {
            jNLC3lHE();
            dUI84().jdF33N().eszJ2B0a("Failed to get consents; not connected to service yet.");
            return null;
        }
        zzp zzpVarYRhi0ouT = yRhi0ouT(false);
        f5zilcb.VVpVRy.uTIfLNK0(zzpVarYRhi0ouT);
        try {
            zzak zzakVarPYrsb = rdh1Vb.pYrsb(zzpVarYRhi0ouT);
            cn2fu();
            return zzakVarPYrsb;
        } catch (RemoteException e10) {
            dUI84().gA0EO().aXYSYCVY("Failed to get consents; remote exception", e10);
            return null;
        }
    }

    public final void htsFy() {
        q1ORKN();
        oyaOvpOs();
        ydGaB1bU(new Runnable() { // from class: bcbyb2.FkAZ9SA
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.wZvYQ();
            }
        });
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ Xz7dCg ivfTYNl() {
        return super.ivfTYNl();
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ Eu8HaRy jAM6dcNA() {
        return super.jAM6dcNA();
    }

    public final void jNLC3lHE() {
        q1ORKN();
        oyaOvpOs();
        if (pXVfQS()) {
            return;
        }
        if (gbFHS2()) {
            this.eLbhX59K.eszJ2B0a();
            return;
        }
        if (eLbhX59K().rtsRj()) {
            return;
        }
        List<ResolveInfo> listQueryIntentServices = zza().getPackageManager().queryIntentServices(new Intent().setClassName(zza(), "com.google.android.gms.measurement.AppMeasurementService"), 65536);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            dUI84().gA0EO().eszJ2B0a("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            return;
        }
        Intent intent = new Intent("com.google.android.gms.measurement.START");
        intent.setComponent(new ComponentName(zza(), "com.google.android.gms.measurement.AppMeasurementService"));
        this.eLbhX59K.aXYSYCVY(intent);
    }

    public final void jdF33N(ZNtCTIY zNtCTIY) {
        q1ORKN();
        oyaOvpOs();
        ydGaB1bU(new UWnL2i(this, zNtCTIY));
    }

    public final void kOOHmYh() {
        q1ORKN();
        oyaOvpOs();
        this.eLbhX59K.zDWsfFRp();
        try {
            e6fh2.AAnYcst.aXYSYCVY().eLbhX59K(zza(), this.eLbhX59K);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.zDWsfFRp = null;
    }

    public final void m7KrVcu(AtomicReference atomicReference, String str, String str2, String str3, boolean z10) {
        q1ORKN();
        oyaOvpOs();
        ydGaB1bU(new Pp7Xv6vv(this, atomicReference, str, str2, str3, yRhi0ouT(false), z10));
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ QFe8e mTWLV() {
        return super.mTWLV();
    }

    public final void myMyVU(zzbh zzbhVar, String str) {
        f5zilcb.VVpVRy.uTIfLNK0(zzbhVar);
        q1ORKN();
        oyaOvpOs();
        ydGaB1bU(new GUko5pr(this, true, yRhi0ouT(true), yxejkub().jdF33N(zzbhVar), zzbhVar, str));
    }

    public final void nyeBEo(Rdh1Vb rdh1Vb) {
        q1ORKN();
        f5zilcb.VVpVRy.uTIfLNK0(rdh1Vb);
        this.zDWsfFRp = rdh1Vb;
        cn2fu();
        supclA();
    }

    public final boolean oFBLnx7() {
        q1ORKN();
        oyaOvpOs();
        return !gbFHS2() || oZ7qYn().jwHWK() >= 241200;
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ UmEcNy oZ7qYn() {
        return super.oZ7qYn();
    }

    public final void oqgjooY() {
        q1ORKN();
        oyaOvpOs();
        zzp zzpVarYRhi0ouT = yRhi0ouT(false);
        yxejkub().fk0tr();
        ydGaB1bU(new ZUn3V(this, zzpVarYRhi0ouT));
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ JWMyM osx7Pl0E() {
        return super.osx7Pl0E();
    }

    public final boolean pXVfQS() {
        q1ORKN();
        oyaOvpOs();
        return this.zDWsfFRp != null;
    }

    @Override // bcbyb2.LuF0Mbnr, bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ void q1ORKN() {
        super.q1ORKN();
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ DbVfpSJ qLLw0g() {
        return super.qLLw0g();
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ LQxb1W8 rJCQt16() {
        return super.rJCQt16();
    }

    @Override // bcbyb2.LuF0Mbnr, bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ void rjljd6i() {
        super.rjljd6i();
    }

    public final void rrOpSI(boolean z10) {
        q1ORKN();
        oyaOvpOs();
        if ((!TcuEr.eszJ2B0a() || !eLbhX59K().jAM6dcNA(Qq2TyU2J.wzitIAJ8)) && z10) {
            yxejkub().fk0tr();
        }
        if (zlPyDfl()) {
            ydGaB1bU(new V1NyTkH(this, yRhi0ouT(false)));
        }
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ IeaDhWyT rtsRj() {
        return super.rtsRj();
    }

    public final void sVizei(AtomicReference atomicReference, String str, String str2, String str3) {
        q1ORKN();
        oyaOvpOs();
        ydGaB1bU(new RnbdIhH(this, atomicReference, str, str2, str3, yRhi0ouT(false)));
    }

    public final void sgXstV(zzok zzokVar) {
        q1ORKN();
        oyaOvpOs();
        ydGaB1bU(new WLWkA(this, yRhi0ouT(true), yxejkub().gA0EO(zzokVar), zzokVar));
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ MY3jR uTIfLNK0() {
        return super.uTIfLNK0();
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ JYfojWs uYRSwDm() {
        return super.uYRSwDm();
    }

    public final /* synthetic */ void wZvYQ() {
        Rdh1Vb rdh1Vb = this.zDWsfFRp;
        if (rdh1Vb == null) {
            dUI84().gA0EO().eszJ2B0a("Failed to send Dma consent settings to service");
            return;
        }
        try {
            zzp zzpVarYRhi0ouT = yRhi0ouT(false);
            f5zilcb.VVpVRy.uTIfLNK0(zzpVarYRhi0ouT);
            rdh1Vb.uGNMI(zzpVarYRhi0ouT);
            cn2fu();
        } catch (RemoteException e10) {
            dUI84().gA0EO().aXYSYCVY("Failed to send Dma consent settings to the service", e10);
        }
    }

    public final void wtGiK9b(Rdh1Vb rdh1Vb, AbstractSafeParcelable abstractSafeParcelable, zzp zzpVar) throws Throwable {
        int size;
        q1ORKN();
        oyaOvpOs();
        int i10 = 100;
        int i11 = 0;
        while (i11 < 1001 && i10 == 100) {
            ArrayList arrayList = new ArrayList();
            List listETQUrp = yxejkub().eTQUrp(100);
            if (listETQUrp != null) {
                arrayList.addAll(listETQUrp);
                size = listETQUrp.size();
            } else {
                size = 0;
            }
            if (abstractSafeParcelable != null && size < 100) {
                arrayList.add(abstractSafeParcelable);
            }
            int size2 = arrayList.size();
            int i12 = 0;
            while (i12 < size2) {
                Object obj = arrayList.get(i12);
                i12++;
                AbstractSafeParcelable abstractSafeParcelable2 = (AbstractSafeParcelable) obj;
                if (abstractSafeParcelable2 instanceof zzbh) {
                    try {
                        rdh1Vb.htsFy((zzbh) abstractSafeParcelable2, zzpVar);
                    } catch (RemoteException e10) {
                        dUI84().gA0EO().aXYSYCVY("Failed to send event to the service", e10);
                    }
                } else if (abstractSafeParcelable2 instanceof zzok) {
                    try {
                        rdh1Vb.o2Yc6s8((zzok) abstractSafeParcelable2, zzpVar);
                    } catch (RemoteException e11) {
                        dUI84().gA0EO().aXYSYCVY("Failed to send user property to the service", e11);
                    }
                } else if (abstractSafeParcelable2 instanceof zzaf) {
                    try {
                        rdh1Vb.pXVfQS((zzaf) abstractSafeParcelable2, zzpVar);
                    } catch (RemoteException e12) {
                        dUI84().gA0EO().aXYSYCVY("Failed to send conditional user property to the service", e12);
                    }
                } else {
                    dUI84().gA0EO().eszJ2B0a("Discarding data. Unrecognized parcel type.");
                }
            }
            i11++;
            i10 = size;
        }
    }

    public final zzp yRhi0ouT(boolean z10) {
        return uYRSwDm().mK94T(z10 ? dUI84().sgXstV() : null);
    }

    public final Boolean yiLiUsMh() {
        return this.ivfTYNl;
    }

    @Override // bcbyb2.LuF0Mbnr
    public final /* bridge */ /* synthetic */ Acgsei yxejkub() {
        return super.yxejkub();
    }

    public final void z3luKc(com.google.android.gms.internal.measurement.MkXy0K3 mkXy0K3) {
        q1ORKN();
        oyaOvpOs();
        ydGaB1bU(new RImouE(this, yRhi0ouT(false), mkXy0K3));
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ PGzD6265 zDWsfFRp() {
        return super.zDWsfFRp();
    }

    @Override // bcbyb2.LuF0Mbnr, bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ void zPJpxWz() {
        super.zPJpxWz();
    }

    public final boolean zlPyDfl() {
        q1ORKN();
        oyaOvpOs();
        return !gbFHS2() || oZ7qYn().jwHWK() >= ((Integer) Qq2TyU2J.ax4dV.eszJ2B0a(null)).intValue();
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ an89d.XbU7b zzb() {
        return super.zzb();
    }
}
