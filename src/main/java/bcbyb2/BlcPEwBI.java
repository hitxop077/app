package bcbyb2;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.EwWEUyG;
import com.google.android.gms.measurement.internal.zzaf;
import com.google.android.gms.measurement.internal.zzak;
import com.google.android.gms.measurement.internal.zzbc;
import com.google.android.gms.measurement.internal.zzbh;
import com.google.android.gms.measurement.internal.zzok;
import com.google.android.gms.measurement.internal.zzp;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.concurrent.internal.IXFl.pdEt;
import p184g0.JD.AKXHYEfN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class BlcPEwBI extends IeqQhX {
    public String gmzPK;
    public final YTT5ppK njNibPNp;
    public Boolean vo5p9AUA;

    public BlcPEwBI(YTT5ppK yTT5ppK) {
        this(yTT5ppK, null);
    }

    /* JADX WARN: Code duplicated, block: B:67:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:69:0x0225  */
    /* JADX WARN: Code duplicated, block: B:93:0x0227 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void aJzbOa5L(Bundle bundle, String str) {
        long j10;
        int size;
        int i10;
        long j11;
        com.google.android.gms.internal.measurement.Y1YjOjK6.MY3jR mY3jR;
        String str2 = str;
        if (bundle.isEmpty()) {
            this.njNibPNp.supclA().yeAakhkZ(str2);
            return;
        }
        this.njNibPNp.supclA().gbFHS2(str2, bundle);
        Bv3FS bv3FSSupclA = this.njNibPNp.supclA();
        f5zilcb.VVpVRy.uTIfLNK0(bundle);
        bv3FSSupclA.q1ORKN();
        bv3FSSupclA.rtsRj();
        long j12 = -1;
        while (true) {
            ArrayList arrayList = new ArrayList();
            int i11 = 0;
            Cursor cursorQuery = null;
            try {
                try {
                    cursorQuery = bv3FSSupclA.mK94T().query("raw_events", new String[]{"rowid", "name", "timestamp", "metadata_fingerprint", "data", "realtime"}, "app_id = ? and rowid > ?", new String[]{str2, String.valueOf(j12)}, null, null, "rowid", "1000");
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return;
                    }
                    while (true) {
                        long j13 = cursorQuery.getLong(i11);
                        long j14 = cursorQuery.getLong(3);
                        boolean z10 = cursorQuery.getLong(5) == 1 ? 1 : i11;
                        try {
                            com.google.android.gms.internal.measurement.Y1YjOjK6.MY3jR mY3jR2 = (com.google.android.gms.internal.measurement.Y1YjOjK6.MY3jR) A7mylo.gA0EO(com.google.android.gms.internal.measurement.Y1YjOjK6.m7KrVcu(), cursorQuery.getBlob(4));
                            String string = cursorQuery.getString(1);
                            if (string == null) {
                                string = "";
                            }
                            mY3jR2.eTQUrp(string).wtGiK9b(cursorQuery.getLong(2));
                            A7mylo a7myloUTIfLNK0 = bv3FSSupclA.uTIfLNK0();
                            com.google.android.gms.internal.measurement.Y1YjOjK6 y1YjOjK6 = (com.google.android.gms.internal.measurement.Y1YjOjK6) ((com.google.android.gms.internal.measurement.XxnYoM8) mY3jR2.uYRSwDm());
                            Bundle bundle2 = new Bundle();
                            for (com.google.android.gms.internal.measurement.Ln4GY ln4GY : y1YjOjK6.yiLiUsMh()) {
                                if (ln4GY.kOOHmYh()) {
                                    mY3jR = mY3jR2;
                                    j10 = j12;
                                    try {
                                        bundle2.putDouble(ln4GY.gOqrBax(), ln4GY.jdF33N());
                                    } catch (SQLiteException e10) {
                                        e = e10;
                                    }
                                } else {
                                    mY3jR = mY3jR2;
                                    j10 = j12;
                                    if (ln4GY.wZvYQ()) {
                                        bundle2.putFloat(ln4GY.gOqrBax(), ln4GY.myMyVU());
                                    } else if (ln4GY.akPTh9t()) {
                                        bundle2.putLong(ln4GY.gOqrBax(), ln4GY.m7KrVcu());
                                    } else if (ln4GY.htsFy()) {
                                        bundle2.putString(ln4GY.gOqrBax(), ln4GY.bzHsCEa());
                                    } else if (ln4GY.jNLC3lHE().isEmpty()) {
                                        a7myloUTIfLNK0.dUI84().gA0EO().aXYSYCVY("Unexpected parameter type for parameter", ln4GY);
                                    } else {
                                        bundle2.putParcelableArray(ln4GY.gOqrBax(), A7mylo.oFBLnx7(ln4GY.jNLC3lHE()));
                                    }
                                }
                                mY3jR2 = mY3jR;
                                j12 = j10;
                            }
                            com.google.android.gms.internal.measurement.Y1YjOjK6.MY3jR mY3jR3 = mY3jR2;
                            j10 = j12;
                            String string2 = bundle2.getString("_o");
                            bundle2.remove("_o");
                            H2DWl h2DWl = new H2DWl(y1YjOjK6.hOK23P5(), string2 == null ? "" : string2, bundle2, y1YjOjK6.sVizei());
                            bv3FSSupclA.oZ7qYn().myMyVU(h2DWl.zDWsfFRp, bundle);
                            bv3FSSupclA.oZ7qYn().ydGaB1bU(h2DWl, bv3FSSupclA.eLbhX59K().bsO5Vo(str2));
                            arrayList.add(new VI3TfJlk(j13, j14, z10, mY3jR3.nyeBEo(), h2DWl));
                        } catch (IOException e11) {
                            j10 = j12;
                            bv3FSSupclA.dUI84().gA0EO().eLbhX59K("Data loss. Failed to merge raw event. appId", O4dWSEah.oyaOvpOs(str2), e11);
                        }
                        if (!cursorQuery.moveToNext()) {
                            break;
                        }
                        j12 = j10;
                        i11 = 0;
                    }
                    cursorQuery.close();
                    size = arrayList.size();
                    i10 = 0;
                    while (i10 < size) {
                        int i12 = i10 + 1;
                        VI3TfJlk vI3TfJlk = (VI3TfJlk) arrayList.get(i10);
                        RwTuuqnz rwTuuqnz = bv3FSSupclA.eszJ2B0a;
                        H2DWl h2DWl2 = vI3TfJlk.ivfTYNl;
                        int i13 = size;
                        IMpOqqn iMpOqqn = new IMpOqqn(rwTuuqnz, h2DWl2.aXYSYCVY, str2, h2DWl2.eszJ2B0a, h2DWl2.eLbhX59K, vI3TfJlk.zDWsfFRp, h2DWl2.zDWsfFRp);
                        long j15 = vI3TfJlk.eszJ2B0a;
                        long j16 = vI3TfJlk.aXYSYCVY;
                        boolean z11 = vI3TfJlk.eLbhX59K;
                        Bv3FS bv3FS = bv3FSSupclA;
                        bv3FS.oqgjooY(j15, iMpOqqn, j16, z11);
                        j11 = vI3TfJlk.eszJ2B0a;
                        if (j11 > j10) {
                            j10 = j11;
                        }
                        str2 = str;
                        bv3FSSupclA = bv3FS;
                        i10 = i12;
                        size = i13;
                    }
                    str2 = str;
                    j12 = j10;
                } catch (SQLiteException e12) {
                    e = e12;
                    j10 = j12;
                }
                size = arrayList.size();
                i10 = 0;
                while (i10 < size) {
                    int i14 = i10 + 1;
                    VI3TfJlk vI3TfJlk2 = (VI3TfJlk) arrayList.get(i10);
                    RwTuuqnz rwTuuqnz2 = bv3FSSupclA.eszJ2B0a;
                    H2DWl h2DWl3 = vI3TfJlk2.ivfTYNl;
                    int i15 = size;
                    IMpOqqn iMpOqqn2 = new IMpOqqn(rwTuuqnz2, h2DWl3.aXYSYCVY, str2, h2DWl3.eszJ2B0a, h2DWl3.eLbhX59K, vI3TfJlk2.zDWsfFRp, h2DWl3.zDWsfFRp);
                    long j17 = vI3TfJlk2.eszJ2B0a;
                    long j18 = vI3TfJlk2.aXYSYCVY;
                    boolean z12 = vI3TfJlk2.eLbhX59K;
                    Bv3FS bv3FS2 = bv3FSSupclA;
                    bv3FS2.oqgjooY(j17, iMpOqqn2, j18, z12);
                    j11 = vI3TfJlk2.eszJ2B0a;
                    if (j11 > j10) {
                        j10 = j11;
                    }
                    str2 = str;
                    bv3FSSupclA = bv3FS2;
                    i10 = i14;
                    size = i15;
                }
                str2 = str;
                j12 = j10;
            } catch (Throwable th2) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th2;
            }
            bv3FSSupclA.dUI84().gA0EO().eLbhX59K("Data loss. Error querying raw events. appId", O4dWSEah.oyaOvpOs(str2), e);
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    public final void ahxwvx7(Runnable runnable) {
        f5zilcb.VVpVRy.uTIfLNK0(runnable);
        if (this.njNibPNp.qLLw0g().egsKh()) {
            runnable.run();
        } else {
            this.njNibPNp.qLLw0g().gA0EO(runnable);
        }
    }

    @Override // bcbyb2.Rdh1Vb
    public final void cS1hSU(zzp zzpVar) {
        ygu2r(zzpVar, false);
        mpAwBV(new WKileomV(this, zzpVar));
    }

    @Override // bcbyb2.Rdh1Vb
    public final void hdY4U1I(final Bundle bundle, zzp zzpVar) {
        ygu2r(zzpVar, false);
        final String str = zzpVar.njNibPNp;
        f5zilcb.VVpVRy.uTIfLNK0(str);
        mpAwBV(new Runnable() { // from class: bcbyb2.M5kWDf
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.jcL6PiUV(bundle, str);
            }
        });
    }

    @Override // bcbyb2.Rdh1Vb
    public final void htsFy(zzbh zzbhVar, zzp zzpVar) {
        f5zilcb.VVpVRy.uTIfLNK0(zzbhVar);
        ygu2r(zzpVar, false);
        mpAwBV(new VxC6IxVA(this, zzbhVar, zzpVar));
    }

    @Override // bcbyb2.Rdh1Vb
    public final void i8UtiT(zzp zzpVar) {
        f5zilcb.VVpVRy.dUI84(zzpVar.njNibPNp);
        mnnFu(zzpVar.njNibPNp, false);
        mpAwBV(new OSWQdga(this, zzpVar));
    }

    public final /* synthetic */ void j7Fl83(zzp zzpVar) {
        this.njNibPNp.cNOKsX();
        this.njNibPNp.e13FQ6(zzpVar);
    }

    public final /* synthetic */ void jcL6PiUV(Bundle bundle, String str) {
        boolean zJAM6dcNA = this.njNibPNp.zlPyDfl().jAM6dcNA(Qq2TyU2J.kuaYnerb);
        boolean zJAM6dcNA2 = this.njNibPNp.zlPyDfl().jAM6dcNA(Qq2TyU2J.r1Qlf);
        if (bundle.isEmpty() && zJAM6dcNA && zJAM6dcNA2) {
            this.njNibPNp.supclA().yeAakhkZ(str);
        } else {
            this.njNibPNp.supclA().gbFHS2(str, bundle);
        }
    }

    @Override // bcbyb2.Rdh1Vb
    public final String kHUok5hr(zzp zzpVar) {
        ygu2r(zzpVar, false);
        return this.njNibPNp.hOK23P5(zzpVar);
    }

    @Override // bcbyb2.Rdh1Vb
    public final void lJEvO(final zzp zzpVar) {
        f5zilcb.VVpVRy.dUI84(zzpVar.njNibPNp);
        f5zilcb.VVpVRy.uTIfLNK0(zzpVar.gzG2nSGx);
        ahxwvx7(new Runnable() { // from class: bcbyb2.IstGFG
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.j7Fl83(zzpVar);
            }
        });
    }

    @Override // bcbyb2.Rdh1Vb
    public final List m7KrVcu(zzp zzpVar, Bundle bundle) {
        ygu2r(zzpVar, false);
        f5zilcb.VVpVRy.uTIfLNK0(zzpVar.njNibPNp);
        try {
            return (List) this.njNibPNp.qLLw0g().n84TFkA9(new BdD6v(this, zzpVar, bundle)).get();
        } catch (InterruptedException | ExecutionException e10) {
            this.njNibPNp.dUI84().gA0EO().eLbhX59K("Failed to get trigger URIs. appId", O4dWSEah.oyaOvpOs(zzpVar.njNibPNp), e10);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // bcbyb2.Rdh1Vb
    public final List mK94T(String str, String str2, String str3, boolean z10) {
        mnnFu(str, true);
        try {
            List<PIpdEzP> list = (List) this.njNibPNp.qLLw0g().n84TFkA9(new W4ATocO(this, str, str2, str3)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (PIpdEzP pIpdEzP : list) {
                if (z10 || !UmEcNy.r5PETn(pIpdEzP.eLbhX59K)) {
                    arrayList.add(new zzok(pIpdEzP));
                }
            }
            return arrayList;
        } catch (InterruptedException e10) {
            e = e10;
            this.njNibPNp.dUI84().gA0EO().eLbhX59K("Failed to get user properties as. appId", O4dWSEah.oyaOvpOs(str), e);
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e11) {
            e = e11;
            this.njNibPNp.dUI84().gA0EO().eLbhX59K("Failed to get user properties as. appId", O4dWSEah.oyaOvpOs(str), e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // bcbyb2.Rdh1Vb
    public final void mO2eijT(zzaf zzafVar) {
        f5zilcb.VVpVRy.uTIfLNK0(zzafVar);
        f5zilcb.VVpVRy.uTIfLNK0(zzafVar.gmzPK);
        f5zilcb.VVpVRy.dUI84(zzafVar.njNibPNp);
        mnnFu(zzafVar.njNibPNp, true);
        mpAwBV(new HjFhl(this, new zzaf(zzafVar)));
    }

    public final zzbh mbqfW(zzbh zzbhVar, zzp zzpVar) {
        zzbc zzbcVar;
        if (!"_cmp".equals(zzbhVar.njNibPNp) || (zzbcVar = zzbhVar.vo5p9AUA) == null || zzbcVar.qLLw0g() == 0) {
            return zzbhVar;
        }
        String strAB0u11 = zzbhVar.vo5p9AUA.aB0u11("_cis");
        if (!"referrer broadcast".equals(strAB0u11) && !"referrer API".equals(strAB0u11)) {
            return zzbhVar;
        }
        this.njNibPNp.dUI84().egsKh().aXYSYCVY("Event has been filtered ", zzbhVar.toString());
        return new zzbh("_cmpx", zzbhVar.vo5p9AUA, zzbhVar.gmzPK, zzbhVar.zYD7SXW6);
    }

    public final void mnnFu(String str, boolean z10) {
        if (TextUtils.isEmpty(str)) {
            this.njNibPNp.dUI84().gA0EO().eszJ2B0a("Measurement Service called without app package");
            throw new SecurityException("Measurement Service called without app package");
        }
        if (z10) {
            try {
                if (this.vo5p9AUA == null) {
                    this.vo5p9AUA = Boolean.valueOf("com.google.android.gms".equals(this.gmzPK) || an89d.O5Z56VT6.eszJ2B0a(this.njNibPNp.zza(), Binder.getCallingUid()) || uchv3v.Bv3FS.eszJ2B0a(this.njNibPNp.zza()).eLbhX59K(Binder.getCallingUid()));
                }
                if (this.vo5p9AUA.booleanValue()) {
                    return;
                }
            } catch (SecurityException e10) {
                this.njNibPNp.dUI84().gA0EO().aXYSYCVY("Measurement Service called with invalid calling package. appId", O4dWSEah.oyaOvpOs(str));
                throw e10;
            }
        }
        if (this.gmzPK == null && uchv3v.JQAVH.q1ORKN(this.njNibPNp.zza(), Binder.getCallingUid(), str)) {
            this.gmzPK = str;
        }
        if (str.equals(this.gmzPK)) {
        } else {
            throw new SecurityException(String.format("Unknown calling package name '%s'.", str));
        }
    }

    public final void mpAwBV(Runnable runnable) {
        f5zilcb.VVpVRy.uTIfLNK0(runnable);
        if (this.njNibPNp.qLLw0g().egsKh()) {
            runnable.run();
        } else {
            this.njNibPNp.qLLw0g().nyeBEo(runnable);
        }
    }

    public final void mtvoSHYx(zzbh zzbhVar, zzp zzpVar) {
        this.njNibPNp.cNOKsX();
        this.njNibPNp.n84TFkA9(zzbhVar, zzpVar);
    }

    @Override // bcbyb2.Rdh1Vb
    public final List myMyVU(zzp zzpVar, boolean z10) {
        ygu2r(zzpVar, false);
        String str = zzpVar.njNibPNp;
        f5zilcb.VVpVRy.uTIfLNK0(str);
        try {
            List<PIpdEzP> list = (List) this.njNibPNp.qLLw0g().n84TFkA9(new UpCEL(this, str)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (PIpdEzP pIpdEzP : list) {
                if (z10 || !UmEcNy.r5PETn(pIpdEzP.eLbhX59K)) {
                    arrayList.add(new zzok(pIpdEzP));
                }
            }
            return arrayList;
        } catch (InterruptedException e10) {
            e = e10;
            this.njNibPNp.dUI84().gA0EO().eLbhX59K("Failed to get user properties. appId", O4dWSEah.oyaOvpOs(zzpVar.njNibPNp), e);
            return null;
        } catch (ExecutionException e11) {
            e = e11;
            this.njNibPNp.dUI84().gA0EO().eLbhX59K("Failed to get user properties. appId", O4dWSEah.oyaOvpOs(zzpVar.njNibPNp), e);
            return null;
        }
    }

    @Override // bcbyb2.Rdh1Vb
    public final void nTsRtF9(zzp zzpVar) {
        f5zilcb.VVpVRy.dUI84(zzpVar.njNibPNp);
        f5zilcb.VVpVRy.uTIfLNK0(zzpVar.gzG2nSGx);
        ahxwvx7(new GOEop(this, zzpVar));
    }

    @Override // bcbyb2.Rdh1Vb
    public final void o2Yc6s8(zzok zzokVar, zzp zzpVar) {
        f5zilcb.VVpVRy.uTIfLNK0(zzokVar);
        ygu2r(zzpVar, false);
        mpAwBV(new IN53Wicu(this, zzokVar, zzpVar));
    }

    @Override // bcbyb2.Rdh1Vb
    public final void oqgjooY(zzbh zzbhVar, String str, String str2) {
        f5zilcb.VVpVRy.uTIfLNK0(zzbhVar);
        f5zilcb.VVpVRy.dUI84(str);
        mnnFu(str, true);
        mpAwBV(new BlLMP4ep(this, zzbhVar, str));
    }

    @Override // bcbyb2.Rdh1Vb
    public final void pXVfQS(zzaf zzafVar, zzp zzpVar) {
        f5zilcb.VVpVRy.uTIfLNK0(zzafVar);
        f5zilcb.VVpVRy.uTIfLNK0(zzafVar.gmzPK);
        ygu2r(zzpVar, false);
        zzaf zzafVar2 = new zzaf(zzafVar);
        zzafVar2.njNibPNp = zzpVar.njNibPNp;
        mpAwBV(new JH85XRg6(this, zzafVar2, zzpVar));
    }

    @Override // bcbyb2.Rdh1Vb
    public final zzak pYrsb(zzp zzpVar) {
        ygu2r(zzpVar, false);
        f5zilcb.VVpVRy.dUI84(zzpVar.njNibPNp);
        try {
            return (zzak) this.njNibPNp.qLLw0g().mK94T(new H6jfjr(this, zzpVar)).get(10000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e10) {
            this.njNibPNp.dUI84().gA0EO().eLbhX59K(pdEt.ZZQlMVGuJEjQbjw, O4dWSEah.oyaOvpOs(zzpVar.njNibPNp), e10);
            return new zzak(null);
        }
    }

    @Override // bcbyb2.Rdh1Vb
    public final byte[] q621agW(zzbh zzbhVar, String str) {
        f5zilcb.VVpVRy.dUI84(str);
        f5zilcb.VVpVRy.uTIfLNK0(zzbhVar);
        mnnFu(str, true);
        this.njNibPNp.dUI84().jdF33N().aXYSYCVY("Log and bundle. event", this.njNibPNp.qCP0O().eLbhX59K(zzbhVar.njNibPNp));
        long jAXYSYCVY = this.njNibPNp.zzb().aXYSYCVY() / 1000000;
        try {
            byte[] bArr = (byte[]) this.njNibPNp.qLLw0g().mK94T(new WU4rYI(this, zzbhVar, str)).get();
            if (bArr == null) {
                this.njNibPNp.dUI84().gA0EO().aXYSYCVY("Log and bundle returned null. appId", O4dWSEah.oyaOvpOs(str));
                bArr = new byte[0];
            }
            this.njNibPNp.dUI84().jdF33N().zDWsfFRp("Log and bundle processed. event, size, time_ms", this.njNibPNp.qCP0O().eLbhX59K(zzbhVar.njNibPNp), Integer.valueOf(bArr.length), Long.valueOf((this.njNibPNp.zzb().aXYSYCVY() / 1000000) - jAXYSYCVY));
            return bArr;
        } catch (InterruptedException e10) {
            e = e10;
            this.njNibPNp.dUI84().gA0EO().zDWsfFRp("Failed to log and bundle. appId, event, error", O4dWSEah.oyaOvpOs(str), this.njNibPNp.qCP0O().eLbhX59K(zzbhVar.njNibPNp), e);
            return null;
        } catch (ExecutionException e11) {
            e = e11;
            this.njNibPNp.dUI84().gA0EO().zDWsfFRp("Failed to log and bundle. appId, event, error", O4dWSEah.oyaOvpOs(str), this.njNibPNp.qCP0O().eLbhX59K(zzbhVar.njNibPNp), e);
            return null;
        }
    }

    @Override // bcbyb2.Rdh1Vb
    public final List rJZoEBN(String str, String str2, boolean z10, zzp zzpVar) {
        ygu2r(zzpVar, false);
        String str3 = zzpVar.njNibPNp;
        f5zilcb.VVpVRy.uTIfLNK0(str3);
        try {
            List<PIpdEzP> list = (List) this.njNibPNp.qLLw0g().n84TFkA9(new HdNpBP(this, str3, str, str2)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (PIpdEzP pIpdEzP : list) {
                if (z10 || !UmEcNy.r5PETn(pIpdEzP.eLbhX59K)) {
                    arrayList.add(new zzok(pIpdEzP));
                }
            }
            return arrayList;
        } catch (InterruptedException e10) {
            e = e10;
            this.njNibPNp.dUI84().gA0EO().eLbhX59K("Failed to query user properties. appId", O4dWSEah.oyaOvpOs(zzpVar.njNibPNp), e);
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e11) {
            e = e11;
            this.njNibPNp.dUI84().gA0EO().eLbhX59K("Failed to query user properties. appId", O4dWSEah.oyaOvpOs(zzpVar.njNibPNp), e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // bcbyb2.Rdh1Vb
    public final List rrOpSI(String str, String str2, String str3) {
        mnnFu(str, true);
        try {
            return (List) this.njNibPNp.qLLw0g().n84TFkA9(new QtOdFx9(this, str, str2, str3)).get();
        } catch (InterruptedException | ExecutionException e10) {
            this.njNibPNp.dUI84().gA0EO().aXYSYCVY("Failed to get conditional user properties as", e10);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // bcbyb2.Rdh1Vb
    public final List sMxPLer(String str, String str2, zzp zzpVar) {
        ygu2r(zzpVar, false);
        String str3 = zzpVar.njNibPNp;
        f5zilcb.VVpVRy.uTIfLNK0(str3);
        try {
            return (List) this.njNibPNp.qLLw0g().n84TFkA9(new VvllXs(this, str3, str, str2)).get();
        } catch (InterruptedException | ExecutionException e10) {
            this.njNibPNp.dUI84().gA0EO().aXYSYCVY("Failed to get conditional user properties", e10);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // bcbyb2.Rdh1Vb
    public final void sVizei(long j10, String str, String str2, String str3) {
        mpAwBV(new PiBgHC(this, str2, str3, str, j10));
    }

    @Override // bcbyb2.Rdh1Vb
    public final void uGNMI(final zzp zzpVar) {
        f5zilcb.VVpVRy.dUI84(zzpVar.njNibPNp);
        f5zilcb.VVpVRy.uTIfLNK0(zzpVar.gzG2nSGx);
        ahxwvx7(new Runnable() { // from class: bcbyb2.QxefRTf2
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.xtQACAHT(zzpVar);
            }
        });
    }

    @Override // bcbyb2.Rdh1Vb
    public final void vY04b(zzp zzpVar) {
        ygu2r(zzpVar, false);
        mpAwBV(new XLs0bX(this, zzpVar));
    }

    @Override // bcbyb2.Rdh1Vb
    public final void wsnPLH(zzp zzpVar) {
        ygu2r(zzpVar, false);
        mpAwBV(new HX5kI(this, zzpVar));
    }

    public final /* synthetic */ void xtQACAHT(zzp zzpVar) {
        this.njNibPNp.cNOKsX();
        this.njNibPNp.cn2fu(zzpVar);
    }

    public final void ygu2r(zzp zzpVar, boolean z10) {
        f5zilcb.VVpVRy.uTIfLNK0(zzpVar);
        f5zilcb.VVpVRy.dUI84(zzpVar.njNibPNp);
        mnnFu(zzpVar.njNibPNp, false);
        this.njNibPNp.pIeOLUO0().gbFHS2(zzpVar.vo5p9AUA, zzpVar.ytgMq);
    }

    @Override // bcbyb2.Rdh1Vb
    public final void zY0gbzI(final Bundle bundle, zzp zzpVar) {
        if (EwWEUyG.eszJ2B0a() && this.njNibPNp.zlPyDfl().jAM6dcNA(Qq2TyU2J.r1Qlf)) {
            ygu2r(zzpVar, false);
            final String str = zzpVar.njNibPNp;
            f5zilcb.VVpVRy.uTIfLNK0(str);
            mpAwBV(new Runnable() { // from class: bcbyb2.EKUrxa
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.aJzbOa5L(bundle, str);
                }
            });
        }
    }

    public BlcPEwBI(YTT5ppK yTT5ppK, String str) {
        f5zilcb.VVpVRy.uTIfLNK0(yTT5ppK);
        this.njNibPNp = yTT5ppK;
        this.gmzPK = null;
    }

    public final void ytuWpJ(zzbh zzbhVar, zzp zzpVar) {
        boolean zZDWsfFRp;
        if (!this.njNibPNp.iQPti().gOqrBax(zzpVar.njNibPNp)) {
            mtvoSHYx(zzbhVar, zzpVar);
            return;
        }
        this.njNibPNp.dUI84().ceTXybVl().aXYSYCVY("EES config found for", zzpVar.njNibPNp);
        BUkEd bUkEdIQPti = this.njNibPNp.iQPti();
        String str = zzpVar.njNibPNp;
        com.google.android.gms.internal.measurement.AliKj1I aliKj1I = TextUtils.isEmpty(str) ? null : (com.google.android.gms.internal.measurement.AliKj1I) bUkEdIQPti.zPJpxWz.zDWsfFRp(str);
        if (aliKj1I == null) {
            this.njNibPNp.dUI84().ceTXybVl().aXYSYCVY("EES not loaded for", zzpVar.njNibPNp);
            mtvoSHYx(zzbhVar, zzpVar);
            return;
        }
        try {
            Map mapANB31q = this.njNibPNp.k1RnCK1W().aNB31q(zzbhVar.vo5p9AUA.egsKh(), true);
            String strEszJ2B0a = GYgUjW6.eszJ2B0a(zzbhVar.njNibPNp);
            if (strEszJ2B0a == null) {
                strEszJ2B0a = zzbhVar.njNibPNp;
            }
            zZDWsfFRp = aliKj1I.zDWsfFRp(new com.google.android.gms.internal.measurement.N1vNRFSd(strEszJ2B0a, zzbhVar.zYD7SXW6, mapANB31q));
        } catch (com.google.android.gms.internal.measurement.Db8eU7XV unused) {
            this.njNibPNp.dUI84().gA0EO().eLbhX59K("EES error. appId, eventName", zzpVar.vo5p9AUA, zzbhVar.njNibPNp);
            zZDWsfFRp = false;
        }
        if (!zZDWsfFRp) {
            this.njNibPNp.dUI84().ceTXybVl().aXYSYCVY("EES was not applied to event", zzbhVar.njNibPNp);
            mtvoSHYx(zzbhVar, zzpVar);
            return;
        }
        if (aliKj1I.dUI84()) {
            this.njNibPNp.dUI84().ceTXybVl().aXYSYCVY("EES edited event", zzbhVar.njNibPNp);
            mtvoSHYx(this.njNibPNp.k1RnCK1W().fk0tr(aliKj1I.eszJ2B0a().zDWsfFRp()), zzpVar);
        } else {
            mtvoSHYx(zzbhVar, zzpVar);
        }
        if (aliKj1I.osx7Pl0E()) {
            for (com.google.android.gms.internal.measurement.N1vNRFSd n1vNRFSd : aliKj1I.eszJ2B0a().osx7Pl0E()) {
                this.njNibPNp.dUI84().ceTXybVl().aXYSYCVY(AKXHYEfN.FSOdbtj, n1vNRFSd.ivfTYNl());
                mtvoSHYx(this.njNibPNp.k1RnCK1W().fk0tr(n1vNRFSd), zzpVar);
            }
        }
    }
}
