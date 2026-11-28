package Jc;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.widget.Toast;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import net.one97.paytm.deeplink.PaytmDebugDeeplinkHandler;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class N1vNRFSd {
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

    public N1vNRFSd(Context context, PaytmDebugDeeplinkHandler.DebuggingRequest debugRequest) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(debugRequest, "debugRequest");
        this.eszJ2B0a = context;
        this.aXYSYCVY = debugRequest;
        this.eLbhX59K = Reflection.getOrCreateKotlinClass(N1vNRFSd.class).getSimpleName();
        this.osx7Pl0E = new HashMap();
    }

    public static final Unit ivfTYNl(Context context, N1vNRFSd n1vNRFSd) {
        Object systemService = ((Activity) context).getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("data ", n1vNRFSd.osx7Pl0E.toString()));
        if (Build.VERSION.SDK_INT <= 32) {
            Toast.makeText(context, "Copied", 0).show();
        }
        return Unit.INSTANCE;
    }

    public void aXYSYCVY() {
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
            dUI84(this.aXYSYCVY.getKeys());
            zDWsfFRp(this.eszJ2B0a);
            PaytmDebugDeeplinkHandler paytmDebugDeeplinkHandler4 = PaytmDebugDeeplinkHandler.eszJ2B0a;
            paytmDebugDeeplinkHandler4.myMyVU(this.eszJ2B0a, "debugDeeplink", this.aXYSYCVY.getDeeplink(), this.aXYSYCVY.getDeeplinkId(), this.aXYSYCVY.getSource(), this.aXYSYCVY.getFunctionName(), new Gson().toJson(this.osx7Pl0E), "Success");
            PaytmDebugDeeplinkHandler.f4bPf(paytmDebugDeeplinkHandler4, this.eszJ2B0a, this.aXYSYCVY.getDeeplink(), null, null, null, this.osx7Pl0E.toString(), 28, null);
        }
    }

    public final void dUI84(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            Triple tripleOsx7Pl0E = osx7Pl0E(str);
            if (tripleOsx7Pl0E == null) {
                this.osx7Pl0E.put(str, "Invalid key");
            } else {
                eLbhX59K((String) tripleOsx7Pl0E.component1(), (PaytmDebugDeeplinkHandler.RFQ3AA8) tripleOsx7Pl0E.component2(), ((Boolean) tripleOsx7Pl0E.component3()).booleanValue());
            }
        }
    }

    public final void eLbhX59K(String str, PaytmDebugDeeplinkHandler.RFQ3AA8 rfq3aa8, boolean z10) {
        String string;
        C6.AAnYcst aAnYcst = this.ivfTYNl;
        C6.AAnYcst aAnYcst2 = null;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("preference");
            aAnYcst = null;
        }
        if (!aAnYcst.dUI84(str, z10)) {
            this.osx7Pl0E.put(str, "key value not exist");
            return;
        }
        switch (AAnYcst.eszJ2B0a[rfq3aa8.ordinal()]) {
            case 1:
                C6.AAnYcst aAnYcst3 = this.ivfTYNl;
                if (aAnYcst3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("preference");
                    aAnYcst3 = null;
                }
                String strBsO5Vo = aAnYcst3.bsO5Vo(str, null, z10);
                this.osx7Pl0E.put(str, strBsO5Vo != null ? strBsO5Vo : "key value not exist");
                return;
            case 2:
                C6.AAnYcst aAnYcst4 = this.ivfTYNl;
                if (aAnYcst4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("preference");
                } else {
                    aAnYcst2 = aAnYcst4;
                }
                this.osx7Pl0E.put(str, String.valueOf(aAnYcst2.rJCQt16(str, 0, z10)));
                return;
            case 3:
                C6.AAnYcst aAnYcst5 = this.ivfTYNl;
                if (aAnYcst5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("preference");
                } else {
                    aAnYcst2 = aAnYcst5;
                }
                this.osx7Pl0E.put(str, String.valueOf(aAnYcst2.rtsRj(str, 0L, z10)));
                return;
            case 4:
                C6.AAnYcst aAnYcst6 = this.ivfTYNl;
                if (aAnYcst6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("preference");
                } else {
                    aAnYcst2 = aAnYcst6;
                }
                this.osx7Pl0E.put(str, String.valueOf(aAnYcst2.uTIfLNK0(str, 0.0f, z10)));
                return;
            case 5:
                C6.AAnYcst aAnYcst7 = this.ivfTYNl;
                if (aAnYcst7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("preference");
                } else {
                    aAnYcst2 = aAnYcst7;
                }
                this.osx7Pl0E.put(str, String.valueOf(aAnYcst2.qLLw0g(str, false, z10)));
                return;
            case 6:
                C6.AAnYcst aAnYcst8 = this.ivfTYNl;
                if (aAnYcst8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("preference");
                    aAnYcst8 = null;
                }
                Set setC1pvtY = aAnYcst8.c1pvtY(str, null, z10);
                HashMap map = this.osx7Pl0E;
                if (setC1pvtY == null || (string = setC1pvtY.toString()) == null) {
                    string = "Not Found";
                }
                map.put(str, string);
                Objects.toString(setC1pvtY);
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final Triple osx7Pl0E(String str) {
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{"|"}, false, 0, 6, (Object) null);
        Objects.toString(listSplit$default);
        if (listSplit$default.size() < 2) {
            return null;
        }
        String strDecode = Uri.decode((String) listSplit$default.get(0));
        PaytmDebugDeeplinkHandler.RFQ3AA8 rfq3aa8EszJ2B0a = PaytmDebugDeeplinkHandler.RFQ3AA8.Companion.eszJ2B0a(StringsKt.toIntOrNull((String) listSplit$default.get(1)));
        if (rfq3aa8EszJ2B0a == null) {
            return null;
        }
        Boolean boolAXYSYCVY = Ic.MY3jR.eszJ2B0a.aXYSYCVY((String) (2 < listSplit$default.size() ? listSplit$default.get(2) : SDKConstants.FALSE));
        if (boolAXYSYCVY == null) {
            return null;
        }
        rfq3aa8EszJ2B0a.toString();
        return new Triple(strDecode, rfq3aa8EszJ2B0a, boolAXYSYCVY);
    }

    public final void zDWsfFRp(final Context context) {
        if (this.aXYSYCVY.getShowDialog() && (context instanceof Activity) && !((Activity) context).isFinishing()) {
            PaytmDebugDeeplinkHandler paytmDebugDeeplinkHandler = PaytmDebugDeeplinkHandler.eszJ2B0a;
            String string = this.osx7Pl0E.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            paytmDebugDeeplinkHandler.ydGaB1bU(context, "View Preference", string, true, new Function0() { // from class: Jc.LNd998w
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return N1vNRFSd.ivfTYNl(context, this);
                }
            });
        }
    }
}
