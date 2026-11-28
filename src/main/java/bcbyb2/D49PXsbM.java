package bcbyb2;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.measurement.DGVjZrdA;
import com.google.android.gms.internal.measurement.LuK8f;
import com.google.android.gms.measurement.internal.zzbh;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class D49PXsbM extends GJMKnq {
    public D49PXsbM(YTT5ppK yTT5ppK) {
        super(yTT5ppK);
    }

    private static String eszJ2B0a(String str, String str2) {
        throw new SecurityException("This implementation should not be used.");
    }

    @Override // bcbyb2.GJMKnq
    public final boolean bsO5Vo() {
        return false;
    }

    public final byte[] sMxPLer(zzbh zzbhVar, String str) {
        PIpdEzP pIpdEzP;
        List list;
        com.google.android.gms.internal.measurement.WNxFDvX.MY3jR mY3jR;
        Bundle bundle;
        byte[] bArr;
        com.google.android.gms.internal.measurement.MF0hzK.MY3jR mY3jR2;
        AliKj1I aliKj1IEszJ2B0a;
        long j10;
        q1ORKN();
        this.eszJ2B0a.aNB31q();
        f5zilcb.VVpVRy.uTIfLNK0(zzbhVar);
        f5zilcb.VVpVRy.dUI84(str);
        if (!eLbhX59K().fk0tr(str, Qq2TyU2J.qCP0O)) {
            dUI84().jdF33N().aXYSYCVY("Generating ScionPayload disabled. packageName", str);
            return new byte[0];
        }
        if (!"_iap".equals(zzbhVar.njNibPNp) && !"_iapx".equals(zzbhVar.njNibPNp)) {
            dUI84().jdF33N().eLbhX59K("Generating a payload for this event is not available. package_name, event_name", str, zzbhVar.njNibPNp);
            return null;
        }
        com.google.android.gms.internal.measurement.WNxFDvX.MY3jR mY3jRD3penA = com.google.android.gms.internal.measurement.WNxFDvX.d3penA();
        yxejkub().ixFdeR();
        try {
            WNxFDvX wNxFDvXO2Yc6s8 = yxejkub().o2Yc6s8(str);
            if (wNxFDvXO2Yc6s8 == null) {
                dUI84().jdF33N().aXYSYCVY("Log and bundle not available. package_name", str);
                byte[] bArr2 = new byte[0];
                yxejkub().bYzRfh();
                return bArr2;
            }
            if (!wNxFDvXO2Yc6s8.eTQUrp()) {
                dUI84().jdF33N().aXYSYCVY("Log and bundle disabled. package_name", str);
                byte[] bArr3 = new byte[0];
                yxejkub().bYzRfh();
                return bArr3;
            }
            com.google.android.gms.internal.measurement.MF0hzK.MY3jR mY3jRRxiMtKDl = com.google.android.gms.internal.measurement.MF0hzK.ouycaSm().k1RnCK1W(1).rxiMtKDl("android");
            if (!TextUtils.isEmpty(wNxFDvXO2Yc6s8.q1ORKN())) {
                mY3jRRxiMtKDl.rrOpSI(wNxFDvXO2Yc6s8.q1ORKN());
            }
            if (!TextUtils.isEmpty(wNxFDvXO2Yc6s8.uYRSwDm())) {
                mY3jRRxiMtKDl.pXVfQS((String) f5zilcb.VVpVRy.uTIfLNK0(wNxFDvXO2Yc6s8.uYRSwDm()));
            }
            if (!TextUtils.isEmpty(wNxFDvXO2Yc6s8.yxejkub())) {
                mY3jRRxiMtKDl.qCP0O((String) f5zilcb.VVpVRy.uTIfLNK0(wNxFDvXO2Yc6s8.yxejkub()));
            }
            if (wNxFDvXO2Yc6s8.yiLiUsMh() != -2147483648L) {
                mY3jRRxiMtKDl.gbFHS2((int) wNxFDvXO2Yc6s8.yiLiUsMh());
            }
            mY3jRRxiMtKDl.yRhi0ouT(wNxFDvXO2Yc6s8.aB0u11()).htsFy(wNxFDvXO2Yc6s8.k1RnCK1W());
            String strRJCQt16 = wNxFDvXO2Yc6s8.rJCQt16();
            String strZPJpxWz = wNxFDvXO2Yc6s8.zPJpxWz();
            if (!TextUtils.isEmpty(strRJCQt16)) {
                mY3jRRxiMtKDl.h50zL1N(strRJCQt16);
            } else if (!TextUtils.isEmpty(strZPJpxWz)) {
                mY3jRRxiMtKDl.fk0tr(strZPJpxWz);
            }
            mY3jRRxiMtKDl.gGesuy64(wNxFDvXO2Yc6s8.o2Yc6s8());
            MoZI6DVe moZI6DVeRrOpSI = this.aXYSYCVY.rrOpSI(str);
            mY3jRRxiMtKDl.bzHsCEa(wNxFDvXO2Yc6s8.ax4dV());
            if (this.eszJ2B0a.uYRSwDm() && eLbhX59K().ydGaB1bU(mY3jRRxiMtKDl.wzitIAJ8()) && moZI6DVeRrOpSI.eTQUrp() && !TextUtils.isEmpty(null)) {
                mY3jRRxiMtKDl.jwHWK(null);
            }
            mY3jRRxiMtKDl.ax4dV(moZI6DVeRrOpSI.eImdmIyv());
            if (moZI6DVeRrOpSI.eTQUrp() && wNxFDvXO2Yc6s8.mK94T()) {
                Pair pairC1pvtY = rJCQt16().c1pvtY(wNxFDvXO2Yc6s8.q1ORKN(), moZI6DVeRrOpSI);
                if (wNxFDvXO2Yc6s8.mK94T() && pairC1pvtY != null && !TextUtils.isEmpty((CharSequence) pairC1pvtY.first)) {
                    try {
                        mY3jRRxiMtKDl.k85yoboL(eszJ2B0a((String) pairC1pvtY.first, Long.toString(zzbhVar.zYD7SXW6)));
                        Object obj = pairC1pvtY.second;
                        if (obj != null) {
                            mY3jRRxiMtKDl.wZvYQ(((Boolean) obj).booleanValue());
                        }
                    } catch (SecurityException e10) {
                        dUI84().jdF33N().aXYSYCVY("Resettable device id encryption failed", e10.getMessage());
                        byte[] bArr4 = new byte[0];
                        yxejkub().bYzRfh();
                        return bArr4;
                    }
                }
            }
            zDWsfFRp().uYRSwDm();
            com.google.android.gms.internal.measurement.MF0hzK.MY3jR mY3jRNZaGFW = mY3jRRxiMtKDl.nZaGFW(Build.MODEL);
            zDWsfFRp().uYRSwDm();
            mY3jRNZaGFW.hFmLjv(Build.VERSION.RELEASE).oG3PNj((int) zDWsfFRp().oyaOvpOs()).nCkWf(zDWsfFRp().n84TFkA9());
            try {
                if (moZI6DVeRrOpSI.nyeBEo() && wNxFDvXO2Yc6s8.uTIfLNK0() != null) {
                    mY3jRRxiMtKDl.kOOHmYh(eszJ2B0a((String) f5zilcb.VVpVRy.uTIfLNK0(wNxFDvXO2Yc6s8.uTIfLNK0()), Long.toString(zzbhVar.zYD7SXW6)));
                }
                if (!TextUtils.isEmpty(wNxFDvXO2Yc6s8.mTWLV())) {
                    mY3jRRxiMtKDl.rD35B((String) f5zilcb.VVpVRy.uTIfLNK0(wNxFDvXO2Yc6s8.mTWLV()));
                }
                String strQ1ORKN = wNxFDvXO2Yc6s8.q1ORKN();
                List listRxiMtKDl = yxejkub().rxiMtKDl(strQ1ORKN);
                Iterator it2 = listRxiMtKDl.iterator();
                do {
                    if (!it2.hasNext()) {
                        pIpdEzP = null;
                        break;
                    }
                    pIpdEzP = (PIpdEzP) it2.next();
                } while (!"_lte".equals(pIpdEzP.eLbhX59K));
                if (pIpdEzP == null || pIpdEzP.ivfTYNl == null) {
                    list = listRxiMtKDl;
                    PIpdEzP pIpdEzP2 = new PIpdEzP(strQ1ORKN, "auto", "_lte", zzb().currentTimeMillis(), 0L);
                    list.add(pIpdEzP2);
                    yxejkub().dhljW(pIpdEzP2);
                } else {
                    list = listRxiMtKDl;
                }
                com.google.android.gms.internal.measurement.C5n1dZn[] c5n1dZnArr = new com.google.android.gms.internal.measurement.C5n1dZn[list.size()];
                for (int i10 = 0; i10 < list.size(); i10++) {
                    com.google.android.gms.internal.measurement.C5n1dZn.MY3jR mY3jRC1pvtY = com.google.android.gms.internal.measurement.C5n1dZn.m7KrVcu().bsO5Vo(((PIpdEzP) list.get(i10)).eLbhX59K).c1pvtY(((PIpdEzP) list.get(i10)).zDWsfFRp);
                    uTIfLNK0().yiLiUsMh(mY3jRC1pvtY, ((PIpdEzP) list.get(i10)).ivfTYNl);
                    c5n1dZnArr[i10] = (com.google.android.gms.internal.measurement.C5n1dZn) ((com.google.android.gms.internal.measurement.XxnYoM8) mY3jRC1pvtY.uYRSwDm());
                }
                mY3jRRxiMtKDl.cn2fu(Arrays.asList(c5n1dZnArr));
                uTIfLNK0().hOK23P5(mY3jRRxiMtKDl);
                this.aXYSYCVY.uYRSwDm(wNxFDvXO2Yc6s8, mY3jRRxiMtKDl);
                if (DGVjZrdA.eszJ2B0a() && eLbhX59K().jAM6dcNA(Qq2TyU2J.elpzZmY)) {
                    this.aXYSYCVY.gOqrBax(wNxFDvXO2Yc6s8, mY3jRRxiMtKDl);
                }
                H2DWl h2DWlEszJ2B0a = H2DWl.eszJ2B0a(zzbhVar);
                oZ7qYn().myMyVU(h2DWlEszJ2B0a.zDWsfFRp, yxejkub().r5PETn(str));
                oZ7qYn().ydGaB1bU(h2DWlEszJ2B0a, eLbhX59K().bsO5Vo(str));
                Bundle bundle2 = h2DWlEszJ2B0a.zDWsfFRp;
                bundle2.putLong("_c", 1L);
                dUI84().jdF33N().eszJ2B0a("Marking in-app purchase as real-time");
                bundle2.putLong("_r", 1L);
                bundle2.putString("_o", zzbhVar.gmzPK);
                if (oZ7qYn().nZaGFW(mY3jRRxiMtKDl.wzitIAJ8(), wNxFDvXO2Yc6s8.bsO5Vo())) {
                    oZ7qYn().sgXstV(bundle2, "_dbg", 1L);
                    oZ7qYn().sgXstV(bundle2, "_r", 1L);
                }
                AliKj1I aliKj1IPfHToxF = yxejkub().pfHToxF(str, zzbhVar.njNibPNp);
                if (aliKj1IPfHToxF == null) {
                    bArr = null;
                    bundle = bundle2;
                    mY3jR2 = mY3jRRxiMtKDl;
                    mY3jR = mY3jRD3penA;
                    aliKj1IEszJ2B0a = new AliKj1I(str, zzbhVar.njNibPNp, 0L, 0L, zzbhVar.zYD7SXW6, 0L, null, null, null, null);
                    j10 = 0;
                } else {
                    mY3jR = mY3jRD3penA;
                    bundle = bundle2;
                    bArr = null;
                    mY3jR2 = mY3jRRxiMtKDl;
                    long j11 = aliKj1IPfHToxF.osx7Pl0E;
                    aliKj1IEszJ2B0a = aliKj1IPfHToxF.eszJ2B0a(zzbhVar.zYD7SXW6);
                    j10 = j11;
                }
                AliKj1I aliKj1I = aliKj1IEszJ2B0a;
                yxejkub().rrOpSI(aliKj1I);
                IMpOqqn iMpOqqn = new IMpOqqn(this.eszJ2B0a, zzbhVar.gmzPK, str, zzbhVar.njNibPNp, zzbhVar.zYD7SXW6, j10, bundle);
                com.google.android.gms.internal.measurement.Y1YjOjK6.MY3jR mY3jRSMxPLer = com.google.android.gms.internal.measurement.Y1YjOjK6.m7KrVcu().wtGiK9b(iMpOqqn.zDWsfFRp).eTQUrp(iMpOqqn.aXYSYCVY).sMxPLer(iMpOqqn.ivfTYNl);
                for (String str2 : iMpOqqn.osx7Pl0E) {
                    com.google.android.gms.internal.measurement.Ln4GY.MY3jR mY3jRC1pvtY2 = com.google.android.gms.internal.measurement.Ln4GY.hOK23P5().c1pvtY(str2);
                    Object objZlPyDfl = iMpOqqn.osx7Pl0E.zlPyDfl(str2);
                    if (objZlPyDfl != null) {
                        uTIfLNK0().rrOpSI(mY3jRC1pvtY2, objZlPyDfl);
                        mY3jRSMxPLer.c1pvtY(mY3jRC1pvtY2);
                    }
                }
                com.google.android.gms.internal.measurement.MF0hzK.MY3jR mY3jR3 = mY3jR2;
                mY3jR3.eTQUrp(mY3jRSMxPLer).nyeBEo(com.google.android.gms.internal.measurement.BfwhFBL.jdF33N().rtsRj(com.google.android.gms.internal.measurement.EqoNERY.jdF33N().rtsRj(aliKj1I.eLbhX59K).oyaOvpOs(zzbhVar.njNibPNp)));
                mY3jR3.gA0EO(uYRSwDm().c1pvtY(wNxFDvXO2Yc6s8.q1ORKN(), Collections.EMPTY_LIST, mY3jR3.d3penA(), Long.valueOf(mY3jRSMxPLer.gA0EO()), Long.valueOf(mY3jRSMxPLer.gA0EO())));
                if (mY3jRSMxPLer.d3penA()) {
                    mY3jR3.pv6OM(mY3jRSMxPLer.gA0EO()).supclA(mY3jRSMxPLer.gA0EO());
                }
                long jRE2D9ww = wNxFDvXO2Yc6s8.rE2D9ww();
                if (jRE2D9ww != 0) {
                    mY3jR3.zgyCN88q(jRE2D9ww);
                }
                long jR5PETn = wNxFDvXO2Yc6s8.r5PETn();
                if (jR5PETn != 0) {
                    mY3jR3.pIeOLUO0(jR5PETn);
                } else if (jRE2D9ww != 0) {
                    mY3jR3.pIeOLUO0(jRE2D9ww);
                }
                String strN84TFkA9 = wNxFDvXO2Yc6s8.n84TFkA9();
                if (LuK8f.eszJ2B0a() && eLbhX59K().fk0tr(str, Qq2TyU2J.pIeOLUO0) && strN84TFkA9 != null) {
                    mY3jR3.ixFdeR(strN84TFkA9);
                }
                wNxFDvXO2Yc6s8.eImdmIyv();
                mY3jR3.ajI4U((int) wNxFDvXO2Yc6s8.gGesuy64()).oZuW0(102001L).pfHToxF(zzb().currentTimeMillis()).baBvqf(true);
                this.aXYSYCVY.jdF33N(mY3jR3.wzitIAJ8(), mY3jR3);
                com.google.android.gms.internal.measurement.WNxFDvX.MY3jR mY3jR4 = mY3jR;
                mY3jR4.oyaOvpOs(mY3jR3);
                wNxFDvXO2Yc6s8.nZaGFW(mY3jR3.e13FQ6());
                wNxFDvXO2Yc6s8.u4hrVG5i(mY3jR3.oFBLnx7());
                yxejkub().hOK23P5(wNxFDvXO2Yc6s8, false, false);
                yxejkub().e0iijGfH();
                yxejkub().bYzRfh();
                try {
                    return uTIfLNK0().zlPyDfl(((com.google.android.gms.internal.measurement.WNxFDvX) ((com.google.android.gms.internal.measurement.XxnYoM8) mY3jR4.uYRSwDm())).rjljd6i());
                } catch (IOException e11) {
                    dUI84().gA0EO().eLbhX59K("Data loss. Failed to bundle and serialize. appId", O4dWSEah.oyaOvpOs(str), e11);
                    return bArr;
                }
            } catch (SecurityException e12) {
                dUI84().jdF33N().aXYSYCVY("app instance id encryption failed", e12.getMessage());
                byte[] bArr5 = new byte[0];
                yxejkub().bYzRfh();
                return bArr5;
            }
        } catch (Throwable th2) {
            yxejkub().bYzRfh();
            throw th2;
        }
    }
}
