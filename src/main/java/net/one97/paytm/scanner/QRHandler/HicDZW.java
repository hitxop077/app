package net.one97.paytm.scanner.QRHandler;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.scanner.fastscan.I1KGSb0S;
import net.one97.paytm.scanner.models.CameraAttribute;
import net.one97.paytm.scanner.models.QrScanSessionLogger;
import net.one97.paytm.scanner.utils.H8UuVVi;
import org.json.JSONException;
import org.json.JSONObject;
import p184g0.JD.AKXHYEfN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class HicDZW {
    public static int dUI84;
    public static int eLbhX59K;
    public static int ivfTYNl;
    public static Long oZ7qYn;
    public static final String osx7Pl0E;
    public static Long rjljd6i;
    public static int zDWsfFRp;
    public static final HicDZW eszJ2B0a = new HicDZW();
    public static Boolean aXYSYCVY = Boolean.FALSE;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            HicDZW hicDZW = HicDZW.eszJ2B0a;
            Ec.MY3jR.eszJ2B0a().sendScanPayGTMEvents(hicDZW.ivfTYNl(), hicDZW.eLbhX59K(new W7Cnq5(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0).eszJ2B0a("scan_fragment_resume")).aXYSYCVY(p763z6.AAnYcst.Provider.eszJ2B0a().toString()).eLbhX59K(Build.MANUFACTURER + " " + Build.MODEL).uYRSwDm());
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Long $timeTaken;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Long l10, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$timeTaken = l10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$timeTaken, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            HicDZW hicDZW = HicDZW.eszJ2B0a;
            Ec.MY3jR.eszJ2B0a().sendScanPayGTMEvents(hicDZW.ivfTYNl(), hicDZW.eLbhX59K(new W7Cnq5(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0).eszJ2B0a("scan_activity_open")).rjljd6i(String.valueOf(hicDZW.uYRSwDm(this.$timeTaken))).uTIfLNK0().uYRSwDm());
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            HicDZW hicDZW = HicDZW.eszJ2B0a;
            Ec.MY3jR.eszJ2B0a().sendScanPayGTMEvents(hicDZW.ivfTYNl(), hicDZW.eLbhX59K(new W7Cnq5(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0).eszJ2B0a("scan_fragment_view_created")).aXYSYCVY(p763z6.AAnYcst.Provider.eszJ2B0a().toString()).eLbhX59K(Build.MANUFACTURER + " " + Build.MODEL).uYRSwDm());
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        osx7Pl0E = H8UuVVi.aXYSYCVY() ? "camerax" : "camera1";
        dUI84 = 1;
    }

    public static /* synthetic */ void jAM6dcNA(HicDZW hicDZW, Long l10, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        hicDZW.rJCQt16(l10, str);
    }

    public static /* synthetic */ HashMap qLLw0g(HicDZW hicDZW, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "";
        }
        return hicDZW.zPJpxWz(str, str2);
    }

    public static final Unit rtsRj(W7Cnq5 w7Cnq5, String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        w7Cnq5.aXYSYCVY(it2);
        return Unit.INSTANCE;
    }

    public final void bsO5Vo() {
        try {
            Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new RFQ3AA8(null), 3, null);
        } catch (Exception e10) {
            e10.getMessage();
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public final void c1pvtY(String str, Long l10, Set syncQrDataSet, CameraAttribute cameraAttributes) {
        Intrinsics.checkNotNullParameter(syncQrDataSet, "syncQrDataSet");
        Intrinsics.checkNotNullParameter(cameraAttributes, "cameraAttributes");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("min", cameraAttributes.getMinFocalLength());
            jSONObject.put("max", cameraAttributes.getMaxFocalLength());
            Long scanClick_firstFrame = oZ7qYn;
            if (scanClick_firstFrame == null) {
                scanClick_firstFrame = QrScanSessionLogger.getInstance().qrData.getScanClick_firstFrame();
            }
            Long firstFrame_QrFound = rjljd6i;
            if (firstFrame_QrFound == null) {
                firstFrame_QrFound = QrScanSessionLogger.getInstance().qrData.getFirstFrame_QrFound();
            }
            W7Cnq5 w7Cnq5IvfTYNl = new W7Cnq5(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0).eszJ2B0a("scan_telemetry").aXYSYCVY(rjljd6i(syncQrDataSet)).eLbhX59K(str).ivfTYNl(osx7Pl0E(cameraAttributes));
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            W7Cnq5 w7Cnq5ZPJpxWz = w7Cnq5IvfTYNl.q1ORKN(zPJpxWz(string, String.valueOf(ivfTYNl))).zPJpxWz(zPJpxWz(String.valueOf(aXYSYCVY), oZ7qYn()));
            long jLongValue = scanClick_firstFrame.longValue();
            Intrinsics.checkNotNull(firstFrame_QrFound);
            Ec.MY3jR.eszJ2B0a().sendScanPayGTMEvents(ivfTYNl(), w7Cnq5ZPJpxWz.rjljd6i(String.valueOf(uYRSwDm(Long.valueOf(jLongValue + firstFrame_QrFound.longValue() + (l10 != null ? l10.longValue() : 0L))))).uTIfLNK0().uYRSwDm());
        } catch (Exception e10) {
            Fm.AAnYcst.eszJ2B0a.dUI84();
            e10.getMessage();
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public final String dUI84() {
        return osx7Pl0E + "_" + zDWsfFRp();
    }

    public final void eImdmIyv(long j10, String parserLibName, String str, String resolution, Pair previewSize, float f10, String str2) {
        Intrinsics.checkNotNullParameter(parserLibName, "parserLibName");
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        Intrinsics.checkNotNullParameter(previewSize, "previewSize");
        try {
            Ec.MY3jR.eszJ2B0a().sendScanPayGTMEvents(ivfTYNl(), eLbhX59K(new W7Cnq5(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0).eszJ2B0a("scan_processed").qLLw0g(qLLw0g(this, null, dUI84(), 1, null))).eLbhX59K(str).zDWsfFRp(parserLibName).ivfTYNl(str2).osx7Pl0E(resolution).dUI84(previewSize.getFirst() + ku.XbU7b.ANY_MARKER + previewSize.getSecond()).oZ7qYn(String.valueOf(f10)).rjljd6i(String.valueOf(uYRSwDm(Long.valueOf(j10)))).uTIfLNK0().uYRSwDm());
        } catch (Exception e10) {
            e10.getMessage();
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public final W7Cnq5 eLbhX59K(W7Cnq5 w7Cnq5) {
        return w7Cnq5.q1ORKN(zPJpxWz(String.valueOf(QrScanSessionLogger.getInstance().getUiMode().value), ""));
    }

    public final void eTQUrp(int i10) {
        ivfTYNl = i10;
    }

    public final void gA0EO(Boolean bool) {
        aXYSYCVY = bool;
    }

    public final Context ivfTYNl() {
        Context context = Ec.MY3jR.eszJ2B0a().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    public final void jdF33N(int i10) {
        dUI84 = i10;
    }

    public final void mK94T(Long l10) {
        try {
            W7Cnq5 w7Cnq5ELbhX59K = eLbhX59K(new W7Cnq5(0 == true ? 1 : 0, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0).eszJ2B0a("swipe_down").qLLw0g(qLLw0g(this, null, dUI84(), 1, null)));
            Integer numUYRSwDm = uYRSwDm(l10);
            Ec.MY3jR.eszJ2B0a().sendScanPayGTMEvents(ivfTYNl(), w7Cnq5ELbhX59K.rjljd6i(numUYRSwDm != null ? numUYRSwDm.toString() : null).uTIfLNK0().uYRSwDm());
        } catch (Exception e10) {
            e10.getMessage();
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public final void mTWLV(String str, String str2, Long l10, int i10) {
        try {
            Ec.MY3jR.eszJ2B0a().sendScanPayGTMEvents(ivfTYNl(), eLbhX59K(new W7Cnq5(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0).eszJ2B0a("scan_qr_resolve").qLLw0g(qLLw0g(this, null, dUI84(), 1, null))).eLbhX59K(str).zDWsfFRp(q1ORKN(i10)).ivfTYNl(String.valueOf(aXYSYCVY)).dUI84(str2).rjljd6i(String.valueOf(uYRSwDm(l10))).uTIfLNK0().uYRSwDm());
        } catch (Exception e10) {
            e10.getMessage();
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public final void n84TFkA9() {
        try {
            Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new AAnYcst(null), 3, null);
        } catch (Exception e10) {
            e10.getMessage();
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public final void nyeBEo(int i10) {
        eLbhX59K = i10;
    }

    public final String oZ7qYn() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("dark_pixels", String.valueOf(eLbhX59K));
        jSONObject.put("light_pixels", String.valueOf(zDWsfFRp));
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String osx7Pl0E(CameraAttribute cameraAttribute) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("min", cameraAttribute.getMinAperture());
        jSONObject.put("max", cameraAttribute.getMaxAperture());
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("sensor_size", cameraAttribute.getSensorSize());
        jSONObject2.put("aperture_size", jSONObject.toString());
        jSONObject2.put("optical_zoom", cameraAttribute.getOpticalZoom());
        jSONObject2.put("hdr", cameraAttribute.getHdr());
        jSONObject2.put("megapixel", Fm.AAnYcst.eszJ2B0a.ivfTYNl());
        String string = jSONObject2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void oyaOvpOs(Long l10) {
        try {
            Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new MY3jR(l10, null), 3, null);
        } catch (Exception e10) {
            e10.getMessage();
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public final String q1ORKN(int i10) {
        if (i10 != 0) {
            return i10 != 1 ? "None" : "Firebase";
        }
        return "Zxing";
    }

    public final void rJCQt16(Long l10, String str) {
        try {
            W7Cnq5 w7Cnq5ELbhX59K = eLbhX59K(new W7Cnq5(0 == true ? 1 : 0, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0).eszJ2B0a("screen_close").qLLw0g(qLLw0g(this, null, dUI84(), 1, null)));
            Integer numUYRSwDm = uYRSwDm(l10);
            final W7Cnq5 w7Cnq5Rjljd6i = w7Cnq5ELbhX59K.rjljd6i(numUYRSwDm != null ? numUYRSwDm.toString() : null);
            p454op.AAnYcst.osx7Pl0E(str, new Function1() { // from class: net.one97.paytm.scanner.QRHandler.GU39Hcg
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HicDZW.rtsRj(w7Cnq5Rjljd6i, (String) obj);
                }
            });
            Ec.MY3jR.eszJ2B0a().sendScanPayGTMEvents(ivfTYNl(), w7Cnq5Rjljd6i.uTIfLNK0().uYRSwDm());
        } catch (Exception e10) {
            e10.getMessage();
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public final String rjljd6i(Set set) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            I1KGSb0S i1KGSb0S = (I1KGSb0S) it2.next();
            String strUTIfLNK0 = eszJ2B0a.uTIfLNK0(i1KGSb0S.ivfTYNl());
            if (strUTIfLNK0 != null) {
                jSONObject.put(strUTIfLNK0, i1KGSb0S.ivfTYNl());
            }
        }
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String uTIfLNK0(String str) {
        String queryParameter = Uri.parse(str).getQueryParameter("pa");
        if (queryParameter == null) {
            return null;
        }
        String strSubstring = queryParameter.substring(StringsKt.lastIndexOf$default((CharSequence) queryParameter, "@", 0, false, 6, (Object) null));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final Integer uYRSwDm(Long l10) {
        Double dValueOf = l10 != null ? Double.valueOf(l10.longValue()) : null;
        if (dValueOf != null) {
            return Integer.valueOf(p454op.AAnYcst.uTIfLNK0(dValueOf.doubleValue()));
        }
        return null;
    }

    public final void wtGiK9b(int i10) {
        zDWsfFRp = i10;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0063  */
    public final void yxejkub(String winnerLibName, String qrDataValue, String status, String eventLabel5, long j10, long j11, String isWinnerQR, boolean z10) {
        String strSubstring;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(winnerLibName, "winnerLibName");
        Intrinsics.checkNotNullParameter(qrDataValue, "qrDataValue");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(eventLabel5, "eventLabel5");
        Intrinsics.checkNotNullParameter(isWinnerQR, "isWinnerQR");
        try {
            String queryParameter = Uri.parse(qrDataValue).getQueryParameter("pa");
            String str = null;
            byte b10 = 0;
            byte b11 = 0;
            if (queryParameter != null) {
                strSubstring = queryParameter.substring(StringsKt.lastIndexOf$default((CharSequence) queryParameter, "@", 0, false, 6, (Object) null));
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            } else {
                strSubstring = null;
            }
            Integer numUYRSwDm = uYRSwDm(Long.valueOf(j11));
            Integer numUYRSwDm2 = uYRSwDm(Long.valueOf(j10));
            if (numUYRSwDm2 != null) {
                int iIntValue = numUYRSwDm2.intValue();
                if (numUYRSwDm != null) {
                    numValueOf = Integer.valueOf(numUYRSwDm.intValue() + iIntValue);
                } else {
                    numValueOf = null;
                }
            } else {
                numValueOf = null;
            }
            W7Cnq5 w7Cnq5Osx7Pl0E = eLbhX59K(new W7Cnq5(str, b11 == true ? 1 : 0, 3, b10 == true ? 1 : 0).eszJ2B0a("scan_qr_completed").aXYSYCVY(strSubstring).eLbhX59K(qrDataValue).zDWsfFRp(winnerLibName).ivfTYNl(status).dUI84(isWinnerQR).rjljd6i(String.valueOf(numValueOf)).qLLw0g(qLLw0g(this, null, dUI84(), 1, null))).osx7Pl0E(eventLabel5);
            if (z10) {
                w7Cnq5Osx7Pl0E.oZ7qYn("align_qr_text_shown");
            }
            Ec.MY3jR.eszJ2B0a().sendScanPayGTMEvents(ivfTYNl(), w7Cnq5Osx7Pl0E.uTIfLNK0().uYRSwDm());
        } catch (Exception e10) {
            e10.getMessage();
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public final int zDWsfFRp() {
        if (H8UuVVi.aXYSYCVY()) {
            return 1;
        }
        return dUI84;
    }

    public final HashMap zPJpxWz(String str, String str2) {
        HashMap map = new HashMap();
        map.put("id", str);
        map.put("bucket_label", str2);
        return map;
    }

    public final void sMxPLer(long j10, String resolution, Pair previewSize, float f10, String str, String Trigger_point) {
        String str2 = AKXHYEfN.nghS;
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        Intrinsics.checkNotNullParameter(previewSize, "previewSize");
        Intrinsics.checkNotNullParameter(Trigger_point, "Trigger_point");
        try {
            Ec.MY3jR.eszJ2B0a().sendScanPayGTMEvents(ivfTYNl(), eLbhX59K(new W7Cnq5(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0).eszJ2B0a("scan_initialise").aXYSYCVY(Trigger_point).zDWsfFRp(resolution).ivfTYNl(str).osx7Pl0E(resolution).eLbhX59K(previewSize.getFirst() + str2 + previewSize.getSecond()).oZ7qYn(String.valueOf(f10)).dUI84(previewSize.getFirst() + str2 + previewSize.getSecond()).qLLw0g(qLLw0g(this, null, dUI84(), 1, null))).rjljd6i(String.valueOf(uYRSwDm(Long.valueOf(j10)))).uTIfLNK0().uYRSwDm());
        } catch (Exception e10) {
            e10.getMessage();
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }
}
