package E0;

import N0.GU39Hcg;
import N0.Gyx10a;
import N0.ItX6BnZf;
import N0.NUIvmoc;
import N0.O5Z56VT6;
import N0.PGzD6265;
import N0.QLaNltKD;
import N0.Qq2TyU2J;
import N0.UjGBKKw;
import N0.ZKBAd;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import android.media.Image;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.CPitRVD;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.CWlPQz9u;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.FsJiNjAN;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.LksRT6;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.ZQB7k;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzam;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzan;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzao;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzap;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzaq;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzar;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzas;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzat;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzau;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzav;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzaw;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzax;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzay;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzba;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzbc;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzbe;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzcc;
import com.google.android.libraries.barhopper.BarhopperV3;
import com.google.android.libraries.barhopper.MultiScaleDecodingOptions;
import com.google.android.libraries.barhopper.MultiScaleDetectionOptions;
import com.google.android.libraries.barhopper.RecognitionOptions;
import i19vi2zz.AAnYcst;
import i19vi2zz.RFQ3AA8;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;
import y2p8z.Bv3FS;
import y2p8z.HicDZW;
import y2p8z.JQAVH;
import y2p8z.LNd998w;
import y2p8z.N1vNRFSd;
import y2p8z.U080F;
import y2p8z.VVpVRy;
import y2p8z.W7Cnq5;
import y2p8z.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR extends LksRT6 {
    public BarhopperV3 gmzPK;
    public final Context njNibPNp;
    public final zzba vo5p9AUA;
    public static final int[] zYD7SXW6 = {5, 7, 7, 7, 5, 5};
    public static final double[][] xINpNt2d = {new double[]{0.075d, 1.0d}, new double[]{0.1d, 1.0d}, new double[]{0.125d, 1.0d}, new double[]{0.2d, 2.0d}, new double[]{0.2d, 0.5d}, new double[]{0.15d, 1.0d}, new double[]{0.2d, 1.0d}, new double[]{0.25d, 1.0d}, new double[]{0.35d, 2.0d}, new double[]{0.35d, 0.5d}, new double[]{0.35d, 3.0d}, new double[]{0.35d, 0.3333d}, new double[]{0.3d, 1.0d}, new double[]{0.4d, 1.0d}, new double[]{0.5d, 1.0d}, new double[]{0.5d, 2.0d}, new double[]{0.5d, 0.5d}, new double[]{0.5d, 3.0d}, new double[]{0.5d, 0.3333d}, new double[]{0.6d, 1.0d}, new double[]{0.8d, 1.0d}, new double[]{1.0d, 1.0d}, new double[]{0.65d, 2.0d}, new double[]{0.65d, 0.5d}, new double[]{0.65d, 3.0d}, new double[]{0.65d, 0.3333d}, new double[]{1.0d, 1.0d}, new double[]{0.8d, 2.0d}, new double[]{0.8d, 0.5d}, new double[]{0.8d, 3.0d}, new double[]{0.8d, 0.3333d}, new double[]{1.0d, 1.0d}, new double[]{0.95d, 2.0d}, new double[]{0.95d, 0.5d}, new double[]{0.95d, 3.0d}, new double[]{0.95d, 0.3333d}};

    public MY3jR(Context context, zzba zzbaVar) {
        this.njNibPNp = context;
        this.vo5p9AUA = zzbaVar;
    }

    public static zzan jcL6PiUV(PGzD6265 pGzD6265, String str, String str2) {
        if (pGzD6265 == null || str == null) {
            return null;
        }
        Matcher matcher = Pattern.compile(str2).matcher(str);
        return new zzan(pGzD6265.sgXstV(), pGzD6265.f4bPf(), pGzD6265.egsKh(), pGzD6265.ceTXybVl(), pGzD6265.d3penA(), pGzD6265.myMyVU(), pGzD6265.fIz14cTt(), matcher.find() ? matcher.group(1) : null);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.RkdvoZ
    public final void aNB31q(zzbe zzbeVar) {
        aXYSYCVY();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.RkdvoZ
    public final void aXYSYCVY() {
        if (this.gmzPK != null) {
            return;
        }
        this.gmzPK = new BarhopperV3();
        Bv3FS bv3FSEgsKh = VVpVRy.egsKh();
        HicDZW hicDZWEgsKh = JQAVH.egsKh();
        int i10 = 16;
        int i11 = 0;
        for (int i12 = 0; i12 < 6; i12++) {
            XbU7b xbU7bEgsKh = W7Cnq5.egsKh();
            xbU7bEgsKh.oyaOvpOs(i10);
            xbU7bEgsKh.n84TFkA9(i10);
            for (int i13 = 0; i13 < zYD7SXW6[i12]; i13++) {
                double[] dArr = xINpNt2d[i11];
                double d10 = dArr[0] * 320.0d;
                float fSqrt = (float) Math.sqrt(dArr[1]);
                float f10 = (float) d10;
                xbU7bEgsKh.uYRSwDm(f10 / fSqrt);
                xbU7bEgsKh.rtsRj(f10 * fSqrt);
                i11++;
            }
            i10 += i10;
            hicDZWEgsKh.uYRSwDm(xbU7bEgsKh);
        }
        bv3FSEgsKh.uYRSwDm(hicDZWEgsKh);
        try {
            InputStream inputStreamOpen = this.njNibPNp.getAssets().open("mlkit_barcode_models/barcode_ssd_mobilenet_v1_dmp25_quant.tflite");
            try {
                InputStream inputStreamOpen2 = this.njNibPNp.getAssets().open("mlkit_barcode_models/oned_auto_regressor_mobile.tflite");
                try {
                    InputStream inputStreamOpen3 = this.njNibPNp.getAssets().open("mlkit_barcode_models/oned_feature_extractor_mobile.tflite");
                    try {
                        BarhopperV3 barhopperV3 = (BarhopperV3) f5zilcb.VVpVRy.uTIfLNK0(this.gmzPK);
                        U080F u080fEgsKh = y2p8z.MY3jR.egsKh();
                        bv3FSEgsKh.rtsRj(CPitRVD.zzs(inputStreamOpen));
                        u080fEgsKh.uYRSwDm(bv3FSEgsKh);
                        LNd998w lNd998wEgsKh = N1vNRFSd.egsKh();
                        lNd998wEgsKh.uYRSwDm(CPitRVD.zzs(inputStreamOpen2));
                        lNd998wEgsKh.rtsRj(CPitRVD.zzs(inputStreamOpen3));
                        u080fEgsKh.rtsRj(lNd998wEgsKh);
                        barhopperV3.eszJ2B0a((y2p8z.MY3jR) u080fEgsKh.dUI84());
                        if (inputStreamOpen3 != null) {
                            inputStreamOpen3.close();
                        }
                        if (inputStreamOpen2 != null) {
                            inputStreamOpen2.close();
                        }
                        if (inputStreamOpen != null) {
                            inputStreamOpen.close();
                        }
                    } catch (Throwable th2) {
                        if (inputStreamOpen3 != null) {
                            try {
                                inputStreamOpen3.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    if (inputStreamOpen2 != null) {
                        try {
                            inputStreamOpen2.close();
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                        }
                    }
                    throw th4;
                }
            } catch (Throwable th6) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (Throwable th7) {
                        th6.addSuppressed(th7);
                    }
                }
                throw th6;
            }
        } catch (IOException e10) {
            throw new IllegalStateException("Failed to open Barcode models", e10);
        }
    }

    public final N0.MY3jR ahxwvx7(ByteBuffer byteBuffer, zzcc zzccVar, RecognitionOptions recognitionOptions) {
        BarhopperV3 barhopperV3 = (BarhopperV3) f5zilcb.VVpVRy.uTIfLNK0(this.gmzPK);
        if (((ByteBuffer) f5zilcb.VVpVRy.uTIfLNK0(byteBuffer)).isDirect()) {
            return barhopperV3.ivfTYNl(zzccVar.egsKh(), zzccVar.qLLw0g(), byteBuffer, recognitionOptions);
        }
        if (byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            return barhopperV3.osx7Pl0E(zzccVar.egsKh(), zzccVar.qLLw0g(), byteBuffer.array(), recognitionOptions);
        }
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        return barhopperV3.osx7Pl0E(zzccVar.egsKh(), zzccVar.qLLw0g(), bArr, recognitionOptions);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.RkdvoZ
    public final List ksKCnVS(AAnYcst aAnYcst, zzcc zzccVar, zzbc zzbcVar) {
        RecognitionOptions recognitionOptionsOuycaSm = ouycaSm();
        MultiScaleDecodingOptions multiScaleDecodingOptions = new MultiScaleDecodingOptions();
        multiScaleDecodingOptions.eszJ2B0a(zzbcVar.qLLw0g().yxejkub());
        multiScaleDecodingOptions.aXYSYCVY(zzbcVar.qLLw0g().qLLw0g());
        multiScaleDecodingOptions.eLbhX59K(zzbcVar.qLLw0g().q1ORKN());
        recognitionOptionsOuycaSm.zDWsfFRp(multiScaleDecodingOptions);
        MultiScaleDetectionOptions multiScaleDetectionOptions = new MultiScaleDetectionOptions();
        multiScaleDetectionOptions.eszJ2B0a(zzbcVar.qLLw0g().yxejkub());
        recognitionOptionsOuycaSm.ivfTYNl(multiScaleDetectionOptions);
        recognitionOptionsOuycaSm.dUI84(zzbcVar.q1ORKN());
        return mnnFu(aAnYcst, zzccVar, recognitionOptionsOuycaSm);
    }

    public final List mnnFu(AAnYcst aAnYcst, zzcc zzccVar, RecognitionOptions recognitionOptions) {
        N0.MY3jR mY3jRDUI84;
        zzar zzarVar;
        zzau zzauVar;
        zzav zzavVar;
        zzax zzaxVar;
        zzaw zzawVar;
        zzas zzasVar;
        zzao zzaoVar;
        zzap zzapVar;
        zzaq zzaqVar;
        byte b10;
        Point[] pointArr;
        int i10;
        zzau[] zzauVarArr;
        zzar[] zzarVarArr;
        zzam[] zzamVarArr;
        int iQ1ORKN = zzccVar.q1ORKN();
        byte b11 = -1;
        if (iQ1ORKN == -1) {
            mY3jRDUI84 = ((BarhopperV3) f5zilcb.VVpVRy.uTIfLNK0(this.gmzPK)).dUI84((Bitmap) RFQ3AA8.jcL6PiUV(aAnYcst), recognitionOptions);
        } else if (iQ1ORKN == 17) {
            mY3jRDUI84 = ahxwvx7((ByteBuffer) RFQ3AA8.jcL6PiUV(aAnYcst), zzccVar, recognitionOptions);
        } else if (iQ1ORKN != 35) {
            if (iQ1ORKN != 842094169) {
                throw new IllegalArgumentException("Unsupported image format: " + zzccVar.q1ORKN());
            }
            mY3jRDUI84 = ahxwvx7((ByteBuffer) RFQ3AA8.jcL6PiUV(aAnYcst), zzccVar, recognitionOptions);
        } else {
            mY3jRDUI84 = ahxwvx7(((Image) f5zilcb.VVpVRy.uTIfLNK0((Image) RFQ3AA8.jcL6PiUV(aAnYcst))).getPlanes()[0].getBuffer(), zzccVar, recognitionOptions);
        }
        ArrayList arrayList = new ArrayList();
        Matrix matrixIvfTYNl = J0.LNd998w.aXYSYCVY().ivfTYNl(zzccVar.egsKh(), zzccVar.qLLw0g(), zzccVar.yxejkub());
        for (O5Z56VT6 o5z56vt6 : mY3jRDUI84.d3penA()) {
            if (o5z56vt6.ceTXybVl() > 0 && matrixIvfTYNl != null) {
                float[] fArr = new float[8];
                List listGOqrBax = o5z56vt6.gOqrBax();
                int iCeTXybVl = o5z56vt6.ceTXybVl();
                for (int i11 = 0; i11 < iCeTXybVl; i11++) {
                    int i12 = i11 + i11;
                    fArr[i12] = ((GU39Hcg) listGOqrBax.get(i11)).egsKh();
                    fArr[i12 + 1] = ((GU39Hcg) listGOqrBax.get(i11)).ceTXybVl();
                }
                matrixIvfTYNl.mapPoints(fArr);
                int iYxejkub = zzccVar.yxejkub();
                int i13 = 0;
                while (i13 < iCeTXybVl) {
                    NUIvmoc nUIvmoc = (NUIvmoc) o5z56vt6.rjljd6i();
                    int i14 = i13 + i13;
                    byte b12 = b11;
                    N0.W7Cnq5 w7Cnq5D3penA = GU39Hcg.d3penA();
                    w7Cnq5D3penA.uYRSwDm((int) fArr[i14]);
                    w7Cnq5D3penA.rtsRj((int) fArr[i14 + 1]);
                    nUIvmoc.uYRSwDm((i13 + iYxejkub) % iCeTXybVl, (GU39Hcg) w7Cnq5D3penA.dUI84());
                    o5z56vt6 = (O5Z56VT6) nUIvmoc.dUI84();
                    i13++;
                    b11 = b12;
                }
            }
            byte b13 = b11;
            if (o5z56vt6.akPTh9t()) {
                UjGBKKw ujGBKKwANB31q = o5z56vt6.aNB31q();
                zzarVar = new zzar(ujGBKKwANB31q.sgXstV() - 1, ujGBKKwANB31q.d3penA(), ujGBKKwANB31q.myMyVU(), ujGBKKwANB31q.f4bPf());
            } else {
                zzarVar = null;
            }
            if (o5z56vt6.htsFy()) {
                ZQB7k zQB7kD3penA = o5z56vt6.d3penA();
                zzauVar = new zzau(zQB7kD3penA.f4bPf() - 1, zQB7kD3penA.d3penA());
            } else {
                zzauVar = null;
            }
            if (o5z56vt6.dhljW()) {
                N0.JQAVH jqavhSVizei = o5z56vt6.sVizei();
                zzavVar = new zzav(jqavhSVizei.d3penA(), jqavhSVizei.f4bPf());
            } else {
                zzavVar = null;
            }
            if (o5z56vt6.baBvqf()) {
                Gyx10a gyx10aRrOpSI = o5z56vt6.rrOpSI();
                zzaxVar = new zzax(gyx10aRrOpSI.f4bPf(), gyx10aRrOpSI.d3penA(), gyx10aRrOpSI.myMyVU() - 1);
            } else {
                zzaxVar = null;
            }
            if (o5z56vt6.pXVfQS()) {
                N0.VVpVRy vVpVRyM7KrVcu = o5z56vt6.m7KrVcu();
                zzawVar = new zzaw(vVpVRyM7KrVcu.d3penA(), vVpVRyM7KrVcu.f4bPf());
            } else {
                zzawVar = null;
            }
            if (o5z56vt6.oqgjooY()) {
                QLaNltKD qLaNltKDFIz14cTt = o5z56vt6.fIz14cTt();
                zzasVar = new zzas(qLaNltKDFIz14cTt.egsKh(), qLaNltKDFIz14cTt.ceTXybVl());
            } else {
                zzasVar = null;
            }
            if (o5z56vt6.jNLC3lHE()) {
                ItX6BnZf itX6BnZfMyMyVU = o5z56vt6.myMyVU();
                zzaoVar = new zzao(itX6BnZfMyMyVU.fIz14cTt(), itX6BnZfMyMyVU.myMyVU(), itX6BnZfMyMyVU.sgXstV(), itX6BnZfMyMyVU.ydGaB1bU(), itX6BnZfMyMyVU.aNB31q(), jcL6PiUV(itX6BnZfMyMyVU.ceTXybVl(), o5z56vt6.hOK23P5().zzn() ? o5z56vt6.hOK23P5().zzt() : null, "DTSTART:([0-9TZ]*)"), jcL6PiUV(itX6BnZfMyMyVU.egsKh(), o5z56vt6.hOK23P5().zzn() ? o5z56vt6.hOK23P5().zzt() : null, "DTEND:([0-9TZ]*)"));
            } else {
                zzaoVar = null;
            }
            if (o5z56vt6.kOOHmYh()) {
                ZKBAd zKBAdSgXstV = o5z56vt6.sgXstV();
                FsJiNjAN fsJiNjANEgsKh = zKBAdSgXstV.egsKh();
                zzat zzatVar = fsJiNjANEgsKh != null ? new zzat(fsJiNjANEgsKh.f4bPf(), fsJiNjANEgsKh.aNB31q(), fsJiNjANEgsKh.ydGaB1bU(), fsJiNjANEgsKh.d3penA(), fsJiNjANEgsKh.sgXstV(), fsJiNjANEgsKh.myMyVU(), fsJiNjANEgsKh.fIz14cTt()) : null;
                String strF4bPf = zKBAdSgXstV.f4bPf();
                String strMyMyVU = zKBAdSgXstV.myMyVU();
                List listANB31q = zKBAdSgXstV.aNB31q();
                if (listANB31q.isEmpty()) {
                    zzauVarArr = null;
                } else {
                    zzau[] zzauVarArr2 = new zzau[listANB31q.size()];
                    for (int i15 = 0; i15 < listANB31q.size(); i15++) {
                        zzauVarArr2[i15] = new zzau(((ZQB7k) listANB31q.get(i15)).f4bPf() - 1, ((ZQB7k) listANB31q.get(i15)).d3penA());
                    }
                    zzauVarArr = zzauVarArr2;
                }
                List listYdGaB1bU = zKBAdSgXstV.ydGaB1bU();
                if (listYdGaB1bU.isEmpty()) {
                    zzarVarArr = null;
                } else {
                    zzar[] zzarVarArr2 = new zzar[listYdGaB1bU.size()];
                    for (int i16 = 0; i16 < listYdGaB1bU.size(); i16++) {
                        zzarVarArr2[i16] = new zzar(((UjGBKKw) listYdGaB1bU.get(i16)).sgXstV() - 1, ((UjGBKKw) listYdGaB1bU.get(i16)).d3penA(), ((UjGBKKw) listYdGaB1bU.get(i16)).myMyVU(), ((UjGBKKw) listYdGaB1bU.get(i16)).f4bPf());
                    }
                    zzarVarArr = zzarVarArr2;
                }
                String[] strArr = (String[]) zKBAdSgXstV.fIz14cTt().toArray(new String[0]);
                List listSgXstV = zKBAdSgXstV.sgXstV();
                if (listSgXstV.isEmpty()) {
                    zzamVarArr = null;
                } else {
                    zzam[] zzamVarArr2 = new zzam[listSgXstV.size()];
                    for (int i17 = 0; i17 < listSgXstV.size(); i17++) {
                        zzamVarArr2[i17] = new zzam(((CWlPQz9u) listSgXstV.get(i17)).d3penA() - 1, (String[]) ((CWlPQz9u) listSgXstV.get(i17)).ceTXybVl().toArray(new String[0]));
                    }
                    zzamVarArr = zzamVarArr2;
                }
                zzapVar = new zzap(zzatVar, strF4bPf, strMyMyVU, zzauVarArr, zzarVarArr, strArr, zzamVarArr);
            } else {
                zzapVar = null;
            }
            if (o5z56vt6.wZvYQ()) {
                Qq2TyU2J qq2TyU2JYdGaB1bU = o5z56vt6.ydGaB1bU();
                zzaqVar = new zzaq(qq2TyU2JYdGaB1bU.aNB31q(), qq2TyU2JYdGaB1bU.sVizei(), qq2TyU2JYdGaB1bU.bzHsCEa(), qq2TyU2JYdGaB1bU.yiLiUsMh(), qq2TyU2JYdGaB1bU.m7KrVcu(), qq2TyU2JYdGaB1bU.myMyVU(), qq2TyU2JYdGaB1bU.d3penA(), qq2TyU2JYdGaB1bU.f4bPf(), qq2TyU2JYdGaB1bU.sgXstV(), qq2TyU2JYdGaB1bU.gOqrBax(), qq2TyU2JYdGaB1bU.rrOpSI(), qq2TyU2JYdGaB1bU.fIz14cTt(), qq2TyU2JYdGaB1bU.ydGaB1bU(), qq2TyU2JYdGaB1bU.hOK23P5());
            } else {
                zzaqVar = null;
            }
            int i18 = 4;
            switch (o5z56vt6.zlPyDfl() - 1) {
                case 0:
                    b10 = 0;
                    break;
                case 1:
                    b10 = 1;
                    break;
                case 2:
                    b10 = 2;
                    break;
                case 3:
                    b10 = 4;
                    break;
                case 4:
                    b10 = 8;
                    break;
                case 5:
                    b10 = 16;
                    break;
                case 6:
                    b10 = 32;
                    break;
                case 7:
                    b10 = 64;
                    break;
                case 8:
                    b10 = ByteCompanionObject.MIN_VALUE;
                    break;
                case 9:
                    b10 = UByte.MIN_VALUE;
                    break;
                case 10:
                    b10 = UByte.MIN_VALUE;
                    break;
                case 11:
                    b10 = UByte.MIN_VALUE;
                    break;
                case 12:
                    b10 = UByte.MIN_VALUE;
                    break;
                case 13:
                    b10 = UByte.MIN_VALUE;
                    break;
                default:
                    b10 = b13;
                    break;
            }
            String strYiLiUsMh = o5z56vt6.yiLiUsMh();
            String strZzt = o5z56vt6.hOK23P5().zzn() ? o5z56vt6.hOK23P5().zzt() : null;
            byte[] bArrZzw = o5z56vt6.hOK23P5().zzw();
            List listGOqrBax2 = o5z56vt6.gOqrBax();
            if (listGOqrBax2.isEmpty()) {
                pointArr = null;
            } else {
                Point[] pointArr2 = new Point[listGOqrBax2.size()];
                for (int i19 = 0; i19 < listGOqrBax2.size(); i19++) {
                    pointArr2[i19] = new Point(((GU39Hcg) listGOqrBax2.get(i19)).egsKh(), ((GU39Hcg) listGOqrBax2.get(i19)).ceTXybVl());
                }
                pointArr = pointArr2;
            }
            switch (o5z56vt6.egsKh() - 1) {
                case 1:
                    i10 = 1;
                    continue;
                    arrayList.add(new zzay(b10, strYiLiUsMh, strZzt, bArrZzw, pointArr, i10, zzarVar, zzauVar, zzavVar, zzaxVar, zzawVar, zzasVar, zzaoVar, zzapVar, zzaqVar));
                    b11 = b13;
                    break;
                case 2:
                    i10 = 2;
                    continue;
                    arrayList.add(new zzay(b10, strYiLiUsMh, strZzt, bArrZzw, pointArr, i10, zzarVar, zzauVar, zzavVar, zzaxVar, zzawVar, zzasVar, zzaoVar, zzapVar, zzaqVar));
                    b11 = b13;
                    break;
                case 3:
                    i18 = 3;
                    break;
                case 4:
                    break;
                case 5:
                    i18 = 5;
                    break;
                case 6:
                    i18 = 6;
                    break;
                case 7:
                    i18 = 7;
                    break;
                case 8:
                    i10 = 8;
                    continue;
                    arrayList.add(new zzay(b10, strYiLiUsMh, strZzt, bArrZzw, pointArr, i10, zzarVar, zzauVar, zzavVar, zzaxVar, zzawVar, zzasVar, zzaoVar, zzapVar, zzaqVar));
                    b11 = b13;
                    break;
                case 9:
                    i18 = 9;
                    break;
                case 10:
                    i18 = 10;
                    break;
                case 11:
                    i18 = 11;
                    break;
                case 12:
                    i18 = 12;
                    break;
                default:
                    i10 = 0;
                    continue;
                    arrayList.add(new zzay(b10, strYiLiUsMh, strZzt, bArrZzw, pointArr, i10, zzarVar, zzauVar, zzavVar, zzaxVar, zzawVar, zzasVar, zzaoVar, zzapVar, zzaqVar));
                    b11 = b13;
                    break;
            }
            i10 = i18;
            arrayList.add(new zzay(b10, strYiLiUsMh, strZzt, bArrZzw, pointArr, i10, zzarVar, zzauVar, zzavVar, zzaxVar, zzawVar, zzasVar, zzaoVar, zzapVar, zzaqVar));
            b11 = b13;
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.RkdvoZ
    public final List n40GqHTQ(AAnYcst aAnYcst, zzcc zzccVar) {
        return mnnFu(aAnYcst, zzccVar, ouycaSm());
    }

    public final RecognitionOptions ouycaSm() {
        RecognitionOptions recognitionOptions = new RecognitionOptions();
        recognitionOptions.eszJ2B0a(this.vo5p9AUA.qLLw0g());
        recognitionOptions.osx7Pl0E(this.vo5p9AUA.q1ORKN());
        recognitionOptions.aXYSYCVY(true);
        recognitionOptions.eLbhX59K(true);
        return recognitionOptions;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.RkdvoZ
    public final void zDWsfFRp() {
        BarhopperV3 barhopperV3 = this.gmzPK;
        if (barhopperV3 != null) {
            barhopperV3.close();
            this.gmzPK = null;
        }
    }
}
