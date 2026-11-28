package p585t5;

import C5.MY3jR;
import C6.AAnYcst;
import android.content.Context;
import android.media.AudioManager;
import android.util.Base64;
import com.paytm.integrity.model.IntegrityPayload;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.utils.CJRNetworkConstants;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;
import p136ed.XbU7b;
import p497q7.SFMiYa;
import p497q7.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class JQAVH {
    public static final JQAVH eszJ2B0a = new JQAVH();
    public static List aXYSYCVY = new ArrayList();

    public static final AAnYcst q1ORKN(Lazy lazy) {
        return (AAnYcst) lazy.getValue();
    }

    public static final AAnYcst qLLw0g(Context context) {
        AAnYcst.MY3jR mY3jR = AAnYcst.aXYSYCVY;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.dUI84(applicationContext, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH);
    }

    public final String aXYSYCVY(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        byte[] bArrDecode = Base64.decode(string, 2);
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
        Charset charsetForName = Charset.forName("UTF-8");
        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
        return new String(bArrDecode, charsetForName);
    }

    public final int dUI84(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AAnYcst aAnYcstZPJpxWz = zPJpxWz(context);
        GMtmhHQ[] gMtmhHQArr = GMtmhHQ.zzzipaaa;
        return aAnYcstZPJpxWz.rJCQt16(SFMiYa.CURRENT_ROOT_VERDICT_SOURCE, 0, false);
    }

    public final String eLbhX59K(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        Charset charsetForName = Charset.forName("UTF-8");
        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
        byte[] bytes = string.getBytes(charsetForName);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strEncodeToString = Base64.encodeToString(bytes, 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    public final boolean ivfTYNl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return zPJpxWz(context).qLLw0g("is_app_tampered", false, false);
    }

    public final List jAM6dcNA(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        try {
            JSONObject jSONObject = new JSONObject(json);
            ArrayList arrayList = new ArrayList();
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                arrayList.add(new Pair(next, jSONObject.getString(next)));
            }
            return arrayList;
        } catch (Exception unused) {
            return CollectionsKt.emptyList();
        }
    }

    public final boolean mTWLV(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Object systemService = context.getSystemService("audio");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            return ((AudioManager) systemService).getMode() == 2;
        } catch (Exception unused) {
            return false;
        }
    }

    public final Pair oZ7qYn(Context context, String pbid) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pbid, "pbid");
        return MY3jR.eszJ2B0a.eszJ2B0a(context, pbid);
    }

    public final boolean osx7Pl0E(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return zPJpxWz(context).qLLw0g(SFMiYa.IS_CLONE_ENV_FOUND, false, false);
    }

    public final void oyaOvpOs(Context context, IntegrityPayload integrityPayload, IntegrityPayload integrityPayload2) {
        List<String> deviceRecognitionVerdict;
        Intrinsics.checkNotNullParameter(context, "context");
        ZKBAd[] zKBAdArr = ZKBAd.zzzipaaa;
        int i10 = 1;
        if (integrityPayload != null) {
            List<String> deviceRecognitionVerdict2 = integrityPayload.getDeviceRecognitionVerdict();
            int i11 = (deviceRecognitionVerdict2 == null || !deviceRecognitionVerdict2.isEmpty()) ? 1 : 0;
            List<String> deviceRecognitionVerdict3 = integrityPayload.getDeviceRecognitionVerdict();
            if (deviceRecognitionVerdict3 != null && deviceRecognitionVerdict3.contains("MEETS_BASIC_INTEGRITY")) {
                i11 = 1;
            }
            List<String> deviceRecognitionVerdict4 = integrityPayload.getDeviceRecognitionVerdict();
            if (deviceRecognitionVerdict4 != null && deviceRecognitionVerdict4.contains("MEETS_DEVICE_INTEGRITY")) {
                i11 = 2;
            }
            List<String> deviceRecognitionVerdict5 = integrityPayload.getDeviceRecognitionVerdict();
            if (deviceRecognitionVerdict5 != null && deviceRecognitionVerdict5.contains("MEETS_STRONG_INTEGRITY")) {
                i11 = 3;
            }
            List<String> deviceRecognitionVerdict6 = integrityPayload.getDeviceRecognitionVerdict();
            i10 = (deviceRecognitionVerdict6 == null || !deviceRecognitionVerdict6.contains("MEETS_VIRTUAL_INTEGRITY")) ? i11 : 4;
        } else if (integrityPayload2 != null && (deviceRecognitionVerdict = integrityPayload2.getDeviceRecognitionVerdict()) != null && deviceRecognitionVerdict.isEmpty()) {
            i10 = 0;
        }
        zPJpxWz(context).eTQUrp("cached_integrity_verdict", i10, false);
    }

    public final boolean rJCQt16() {
        try {
            return XbU7b.zDWsfFRp().getBoolean(SFMiYa.ENABLE_PLAY_INTEGRITY, false);
        } catch (Exception unused) {
            return true;
        }
    }

    public final int rjljd6i(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (zPJpxWz(context).qLLw0g(SFMiYa.IS_DEVICE_ROOTED, false, false)) {
            ZKBAd[] zKBAdArr = ZKBAd.zzzipaaa;
            return 0;
        }
        if (rJCQt16()) {
            AAnYcst aAnYcstZPJpxWz = zPJpxWz(context);
            ZKBAd[] zKBAdArr2 = ZKBAd.zzzipaaa;
            return aAnYcstZPJpxWz.rJCQt16("cached_integrity_verdict", 1, false);
        }
        boolean zQ1ORKN = AAnYcst.q1ORKN(zPJpxWz(context), SFMiYa.LAST_RESULT_FROM_SAFETYNET, false, false, 4, null);
        boolean zQ1ORKN2 = AAnYcst.q1ORKN(zPJpxWz(context), SFMiYa.IS_DEVICE_ROOTED, false, false, 4, null);
        if (!zQ1ORKN) {
            ZKBAd[] zKBAdArr3 = ZKBAd.zzzipaaa;
            return 1;
        }
        if (zQ1ORKN2) {
            ZKBAd[] zKBAdArr4 = ZKBAd.zzzipaaa;
            return 0;
        }
        ZKBAd[] zKBAdArr5 = ZKBAd.zzzipaaa;
        return 1;
    }

    public final void rtsRj(Context context, String headersMeta) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(headersMeta, "headersMeta");
        synchronized (aXYSYCVY) {
            aXYSYCVY.clear();
            eszJ2B0a.zPJpxWz(context).wtGiK9b("post_login_integrity_meta", headersMeta, false);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final Pair uTIfLNK0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AAnYcst aAnYcstZPJpxWz = zPJpxWz(context);
        String str = CJRNetworkConstants.LOCATION_DEFAULT_VALUE;
        String strBsO5Vo = aAnYcstZPJpxWz.bsO5Vo(SFMiYa.PREF_KEY_LATITUDE, CJRNetworkConstants.LOCATION_DEFAULT_VALUE, false);
        if (strBsO5Vo == null) {
            strBsO5Vo = CJRNetworkConstants.LOCATION_DEFAULT_VALUE;
        }
        String strBsO5Vo2 = zPJpxWz(context).bsO5Vo(SFMiYa.PREF_KEY_LONGITUDE, CJRNetworkConstants.LOCATION_DEFAULT_VALUE, false);
        if (strBsO5Vo2 != null) {
            str = strBsO5Vo2;
        }
        return new Pair(strBsO5Vo, str);
    }

    public final boolean uYRSwDm(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return zPJpxWz(context).qLLw0g(GU39Hcg.eszJ2B0a.eszJ2B0a(), false, false);
    }

    public final List yxejkub(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        synchronized (aXYSYCVY) {
            if (!aXYSYCVY.isEmpty()) {
                Objects.toString(aXYSYCVY);
                return aXYSYCVY;
            }
            JQAVH jqavh = eszJ2B0a;
            String strValueOf = String.valueOf(jqavh.zPJpxWz(context).bsO5Vo("post_login_integrity_meta", "", false));
            if (strValueOf.length() == 0) {
                return CollectionsKt.emptyList();
            }
            List listJAM6dcNA = jqavh.jAM6dcNA(strValueOf);
            aXYSYCVY = CollectionsKt.toMutableList((Collection) listJAM6dcNA);
            return listJAM6dcNA;
        }
    }

    public final boolean zDWsfFRp(int i10, String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        if (i10 == -1) {
            return false;
        }
        if (i10 == 100) {
            return true;
        }
        if (userId.length() == 0) {
            return false;
        }
        try {
            return i10 >= 0 && Integer.parseInt(StringsKt.takeLast(userId, 2)) <= i10;
        } catch (Exception unused) {
        }
    }

    public final AAnYcst zPJpxWz(final Context context) {
        return q1ORKN(LazyKt.lazy(new Function0() { // from class: t5.HicDZW
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return JQAVH.qLLw0g(context);
            }
        }));
    }
}
