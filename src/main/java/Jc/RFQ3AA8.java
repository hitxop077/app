package Jc;

import android.content.Context;
import android.net.Uri;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.deeplink.PaytmDebugDeeplinkHandler;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class RFQ3AA8 {
    public static final MY3jR dUI84 = new MY3jR(null);
    public static final int oZ7qYn = 8;
    public final PaytmDebugDeeplinkHandler.DebuggingRequest aXYSYCVY;
    public final String eLbhX59K;
    public final Context eszJ2B0a;
    public C6.AAnYcst ivfTYNl;
    public final HashMap osx7Pl0E;
    public CJRCommonNetworkCall.VerticalId zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[PaytmDebugDeeplinkHandler.RFQ3AA8.values().length];
            try {
                iArr[PaytmDebugDeeplinkHandler.RFQ3AA8.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PaytmDebugDeeplinkHandler.RFQ3AA8.INT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PaytmDebugDeeplinkHandler.RFQ3AA8.LONG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PaytmDebugDeeplinkHandler.RFQ3AA8.FLOAT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PaytmDebugDeeplinkHandler.RFQ3AA8.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PaytmDebugDeeplinkHandler.RFQ3AA8.STRING_SET.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public RFQ3AA8(Context context, PaytmDebugDeeplinkHandler.DebuggingRequest debugRequest) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(debugRequest, "debugRequest");
        this.eszJ2B0a = context;
        this.aXYSYCVY = debugRequest;
        this.eLbhX59K = RFQ3AA8.class.getSimpleName();
        this.osx7Pl0E = new HashMap();
    }

    public final List aXYSYCVY(String str) {
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{"|"}, false, 0, 6, (Object) null);
        Objects.toString(listSplit$default);
        if (listSplit$default.size() < 3) {
            return null;
        }
        String str2 = (String) listSplit$default.get(0);
        String str3 = (String) listSplit$default.get(1);
        String str4 = (String) listSplit$default.get(2);
        String strDecode = Uri.decode(str3);
        String strDecode2 = Uri.decode(str2);
        Boolean boolAXYSYCVY = Ic.MY3jR.eszJ2B0a.aXYSYCVY((String) (3 < listSplit$default.size() ? listSplit$default.get(3) : SDKConstants.FALSE));
        if (boolAXYSYCVY != null) {
            return CollectionsKt.listOf((Object[]) new String[]{strDecode2, strDecode, str4, String.valueOf(boolAXYSYCVY.booleanValue())});
        }
        return null;
    }

    public final void eLbhX59K(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            List listAXYSYCVY = aXYSYCVY(str);
            if (listAXYSYCVY == null) {
                this.osx7Pl0E.put(str, Boolean.FALSE);
            } else {
                String str2 = (String) listAXYSYCVY.get(0);
                String str3 = (String) listAXYSYCVY.get(1);
                String str4 = (String) listAXYSYCVY.get(2);
                zDWsfFRp(str2, str3, PaytmDebugDeeplinkHandler.RFQ3AA8.Companion.eszJ2B0a(StringsKt.toIntOrNull(str4)), Boolean.parseBoolean((String) listAXYSYCVY.get(3)));
            }
        }
    }

    public void eszJ2B0a() {
        this.aXYSYCVY.getDeeplink();
        CJRCommonNetworkCall.VerticalId verticalIdFromValue = CJRCommonNetworkCall.VerticalId.fromValue(this.aXYSYCVY.getVerticalID());
        if (verticalIdFromValue == null) {
            this.aXYSYCVY.getVerticalID();
            PaytmDebugDeeplinkHandler paytmDebugDeeplinkHandler = PaytmDebugDeeplinkHandler.eszJ2B0a;
            paytmDebugDeeplinkHandler.myMyVU(this.eszJ2B0a, "debugDeeplink", this.aXYSYCVY.getDeeplink(), this.aXYSYCVY.getDeeplinkId(), this.aXYSYCVY.getSource(), this.aXYSYCVY.getFunctionName(), "Invalid verticalID", "Failure");
            PaytmDebugDeeplinkHandler.f4bPf(paytmDebugDeeplinkHandler, this.eszJ2B0a, this.aXYSYCVY.getDeeplink(), null, null, null, "Invalid verticalID", 28, null);
            return;
        }
        this.zDWsfFRp = verticalIdFromValue;
        C6.AAnYcst aAnYcstEszJ2B0a = Ic.MY3jR.eszJ2B0a.eszJ2B0a(this.eszJ2B0a, this.aXYSYCVY, verticalIdFromValue);
        if (aAnYcstEszJ2B0a == null) {
            PaytmDebugDeeplinkHandler paytmDebugDeeplinkHandler2 = PaytmDebugDeeplinkHandler.eszJ2B0a;
            paytmDebugDeeplinkHandler2.myMyVU(this.eszJ2B0a, "debugDeeplink", this.aXYSYCVY.getDeeplink(), this.aXYSYCVY.getDeeplinkId(), this.aXYSYCVY.getSource(), this.aXYSYCVY.getFunctionName(), "Invalid preference name", "Failure");
            PaytmDebugDeeplinkHandler.f4bPf(paytmDebugDeeplinkHandler2, this.eszJ2B0a, this.aXYSYCVY.getDeeplink(), null, null, null, "Invalid preference name", 28, null);
            return;
        }
        this.ivfTYNl = aAnYcstEszJ2B0a;
        List keys = this.aXYSYCVY.getKeys();
        if (keys == null || keys.isEmpty() || (this.aXYSYCVY.getKeys().size() == 1 && StringsKt.isBlank((CharSequence) this.aXYSYCVY.getKeys().get(0)))) {
            PaytmDebugDeeplinkHandler paytmDebugDeeplinkHandler3 = PaytmDebugDeeplinkHandler.eszJ2B0a;
            paytmDebugDeeplinkHandler3.myMyVU(this.eszJ2B0a, "debugDeeplink", this.aXYSYCVY.getDeeplink(), this.aXYSYCVY.getDeeplinkId(), this.aXYSYCVY.getSource(), this.aXYSYCVY.getFunctionName(), "Keys not found", "Failure");
            PaytmDebugDeeplinkHandler.f4bPf(paytmDebugDeeplinkHandler3, this.eszJ2B0a, this.aXYSYCVY.getDeeplink(), null, null, null, "Keys not found", 28, null);
        } else {
            eLbhX59K(this.aXYSYCVY.getKeys());
            PaytmDebugDeeplinkHandler paytmDebugDeeplinkHandler4 = PaytmDebugDeeplinkHandler.eszJ2B0a;
            paytmDebugDeeplinkHandler4.myMyVU(this.eszJ2B0a, "debugDeeplink", this.aXYSYCVY.getDeeplink(), this.aXYSYCVY.getDeeplinkId(), this.aXYSYCVY.getSource(), this.aXYSYCVY.getFunctionName(), this.osx7Pl0E.toString(), "Success");
            PaytmDebugDeeplinkHandler.f4bPf(paytmDebugDeeplinkHandler4, this.eszJ2B0a, this.aXYSYCVY.getDeeplink(), this.osx7Pl0E, null, null, null, 56, null);
        }
    }

    public final void zDWsfFRp(String str, String str2, PaytmDebugDeeplinkHandler.RFQ3AA8 rfq3aa8, boolean z10) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            C6.AAnYcst aAnYcst = null;
            switch (rfq3aa8 == null ? -1 : AAnYcst.eszJ2B0a[rfq3aa8.ordinal()]) {
                case 1:
                    C6.AAnYcst aAnYcst2 = this.ivfTYNl;
                    if (aAnYcst2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("preference");
                        aAnYcst2 = null;
                    }
                    aAnYcst2.bsO5Vo(str, null, z10);
                    C6.AAnYcst aAnYcst3 = this.ivfTYNl;
                    if (aAnYcst3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("preference");
                    } else {
                        aAnYcst = aAnYcst3;
                    }
                    aAnYcst.wtGiK9b(str, str2, z10);
                    break;
                case 2:
                    C6.AAnYcst aAnYcst4 = this.ivfTYNl;
                    if (aAnYcst4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("preference");
                        aAnYcst4 = null;
                    }
                    aAnYcst4.rJCQt16(str, 0, z10);
                    C6.AAnYcst aAnYcst5 = this.ivfTYNl;
                    if (aAnYcst5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("preference");
                    } else {
                        aAnYcst = aAnYcst5;
                    }
                    aAnYcst.eTQUrp(str, Integer.parseInt(str2), z10);
                    break;
                case 3:
                    C6.AAnYcst aAnYcst6 = this.ivfTYNl;
                    if (aAnYcst6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("preference");
                        aAnYcst6 = null;
                    }
                    aAnYcst6.rtsRj(str, 0L, z10);
                    C6.AAnYcst aAnYcst7 = this.ivfTYNl;
                    if (aAnYcst7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("preference");
                    } else {
                        aAnYcst = aAnYcst7;
                    }
                    aAnYcst.nyeBEo(str, Long.parseLong(str2), z10);
                    break;
                case 4:
                    C6.AAnYcst aAnYcst8 = this.ivfTYNl;
                    if (aAnYcst8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("preference");
                        aAnYcst8 = null;
                    }
                    aAnYcst8.uTIfLNK0(str, 0.0f, z10);
                    C6.AAnYcst aAnYcst9 = this.ivfTYNl;
                    if (aAnYcst9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("preference");
                    } else {
                        aAnYcst = aAnYcst9;
                    }
                    aAnYcst.mK94T(str, Float.parseFloat(str2), z10);
                    break;
                case 5:
                    C6.AAnYcst aAnYcst10 = this.ivfTYNl;
                    if (aAnYcst10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("preference");
                        aAnYcst10 = null;
                    }
                    aAnYcst10.qLLw0g(str, false, z10);
                    C6.AAnYcst aAnYcst11 = this.ivfTYNl;
                    if (aAnYcst11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("preference");
                    } else {
                        aAnYcst = aAnYcst11;
                    }
                    aAnYcst.eImdmIyv(str, Boolean.parseBoolean(str2), z10);
                    break;
                case 6:
                    C6.AAnYcst aAnYcst12 = this.ivfTYNl;
                    if (aAnYcst12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("preference");
                        aAnYcst12 = null;
                    }
                    Objects.toString(aAnYcst12.c1pvtY(str, SetsKt.emptySet(), z10));
                    Object objFromJson = new Gson().fromJson(str2, (Class<Object>) String[].class);
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                    Set set = CollectionsKt.toSet(ArraysKt.toList((Object[]) objFromJson));
                    C6.AAnYcst aAnYcst13 = this.ivfTYNl;
                    if (aAnYcst13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("preference");
                    } else {
                        aAnYcst = aAnYcst13;
                    }
                    aAnYcst.jdF33N(str, set, z10);
                    break;
                default:
                    throw new IllegalArgumentException("Invalid type for key: " + str);
            }
            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m436isSuccessimpl(objM429constructorimpl)) {
            this.osx7Pl0E.put(str, Boolean.TRUE);
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            thM432exceptionOrNullimpl.getMessage();
            this.osx7Pl0E.put(str, Boolean.FALSE);
        }
    }
}
