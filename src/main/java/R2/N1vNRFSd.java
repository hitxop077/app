package R2;

import android.content.Context;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.network.utils.RedirectTrail;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.homepage.helper.LE.lqJkkIVotwJU;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p672w2.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class N1vNRFSd {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public static final int zDWsfFRp = 8;
    public final com.paytm.android.chat.AAnYcst aXYSYCVY;
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public N1vNRFSd(Context context, com.paytm.android.chat.AAnYcst chatCommunicator) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(chatCommunicator, "chatCommunicator");
        this.eszJ2B0a = context;
        this.aXYSYCVY = chatCommunicator;
    }

    public static final Unit mTWLV(String str, W7Cnq5 w7Cnq5, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, N1vNRFSd n1vNRFSd) {
        HashMap map = new HashMap();
        map.put("event_category", str);
        map.put("event_action", w7Cnq5.getValue());
        if (str2 != null) {
            map.put("event_label", str2);
        }
        if (str3 != null) {
            map.put("event_label2", str3);
        }
        if (str4 != null) {
            map.put("event_label3", str4);
        }
        if (str5 != null) {
            map.put("event_label4", str5);
        }
        if (str6 != null) {
            map.put("event_label5", str6);
        }
        if (str7 != null) {
            map.put("event_label6", str7);
        }
        if (str8 != null) {
            map.put("event_label7", str8);
        }
        if (str9 != null) {
            map.put("event_label8", str9);
        }
        if (str10 != null) {
            map.put("screenName", str10);
        }
        n1vNRFSd.bsO5Vo(map);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ HashMap n84TFkA9(N1vNRFSd n1vNRFSd, String str, String str2, String str3, String[] strArr, String[] strArr2, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            strArr2 = new String[0];
        }
        return n1vNRFSd.oyaOvpOs(str, str2, str3, strArr, strArr2);
    }

    public static /* synthetic */ String osx7Pl0E(N1vNRFSd n1vNRFSd, U080F u080f, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = "N/A";
        }
        return n1vNRFSd.ivfTYNl(u080f, str);
    }

    public static /* synthetic */ void q1ORKN(N1vNRFSd n1vNRFSd, String str, W7Cnq5 w7Cnq5, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            str4 = null;
        }
        if ((i10 & 32) != 0) {
            str5 = null;
        }
        if ((i10 & 64) != 0) {
            str6 = null;
        }
        if ((i10 & 128) != 0) {
            str7 = null;
        }
        if ((i10 & 256) != 0) {
            str8 = null;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            str9 = null;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            str10 = null;
        }
        if ((i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
            str11 = null;
        }
        n1vNRFSd.oZ7qYn(str, w7Cnq5, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11);
    }

    public static /* synthetic */ void qLLw0g(N1vNRFSd n1vNRFSd, String str, W7Cnq5 w7Cnq5, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        if ((i10 & 16) != 0) {
            str4 = null;
        }
        if ((i10 & 32) != 0) {
            str5 = null;
        }
        if ((i10 & 64) != 0) {
            str6 = null;
        }
        if ((i10 & 128) != 0) {
            str7 = null;
        }
        if ((i10 & 256) != 0) {
            str8 = null;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            str9 = null;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            str10 = null;
        }
        n1vNRFSd.dUI84(str, w7Cnq5, str2, str3, str4, str5, str6, str7, str8, str9, str10);
    }

    public static final Unit rJCQt16(String str, W7Cnq5 w7Cnq5, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, N1vNRFSd n1vNRFSd) {
        HashMap map = new HashMap();
        map.put("event_category", str);
        map.put("event_action", w7Cnq5.getValue());
        if (str2 != null) {
            map.put("event_value", str2);
        }
        if (str3 != null) {
            map.put("event_label", str3);
        }
        if (str4 != null) {
            map.put("event_label2", str4);
        }
        if (str5 != null) {
            map.put("event_label3", str5);
        }
        if (str6 != null) {
            map.put("event_label4", str6);
        }
        if (str7 != null) {
            map.put("event_label5", str7);
        }
        if (str8 != null) {
            map.put("event_label6", str8);
        }
        if (str9 != null) {
            map.put("event_label7", str9);
        }
        if (str10 != null) {
            map.put("event_label8", str10);
        }
        if (str11 != null) {
            map.put("screenName", str11);
        }
        n1vNRFSd.bsO5Vo(map);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Pair rtsRj(N1vNRFSd n1vNRFSd, U080F u080f, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        return n1vNRFSd.jAM6dcNA(u080f, str);
    }

    public static /* synthetic */ void uTIfLNK0(N1vNRFSd n1vNRFSd, String str, W7Cnq5 w7Cnq5, String[] strArr, String[] strArr2, String str2, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            strArr2 = new String[0];
        }
        String[] strArr3 = strArr2;
        if ((i10 & 16) != 0) {
            str2 = null;
        }
        n1vNRFSd.zPJpxWz(str, w7Cnq5, strArr, strArr3, str2);
    }

    public static final Unit uYRSwDm(N1vNRFSd n1vNRFSd, String str, W7Cnq5 w7Cnq5, String[] strArr) {
        n1vNRFSd.bsO5Vo(n84TFkA9(n1vNRFSd, str, w7Cnq5.getValue(), null, strArr, null, 16, null));
        return Unit.INSTANCE;
    }

    public static final Unit yxejkub(N1vNRFSd n1vNRFSd, String str, W7Cnq5 w7Cnq5, String str2, String[] strArr, String[] strArr2) {
        n1vNRFSd.bsO5Vo(n1vNRFSd.oyaOvpOs(str, w7Cnq5.getValue(), str2, strArr, strArr2));
        return Unit.INSTANCE;
    }

    public final void bsO5Vo(HashMap map) {
        map.put("vertical_name", "moneytransfer_chat");
        this.aXYSYCVY.rJCQt16(this.eszJ2B0a, map);
    }

    public final void dUI84(final String eventCategory, final W7Cnq5 eventAction, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9) {
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        AppUtilKt.kOOHmYh(eventAction.getValue(), new Function0() { // from class: R2.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return N1vNRFSd.mTWLV(eventCategory, eventAction, str2, str3, str4, str5, str6, str7, str8, str9, str, this);
            }
        });
    }

    public final String ivfTYNl(U080F u080f, String fallbackName) {
        String strAB0u11;
        Intrinsics.checkNotNullParameter(fallbackName, "fallbackName");
        return (u080f == null || (strAB0u11 = u080f.aB0u11()) == null) ? fallbackName : strAB0u11;
    }

    public final Pair jAM6dcNA(U080F u080f, String str) {
        if (u080f == null) {
            return new Pair("", null);
        }
        return new Pair(u080f.gGesuy64() ? "" : u080f.ceTXybVl().eszJ2B0a().name(), osx7Pl0E(this, u080f, null, 2, null));
    }

    public final void oZ7qYn(final String eventCategory, final W7Cnq5 eventAction, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final String str9, final String str10) {
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        AppUtilKt.kOOHmYh(eventAction.getValue(), new Function0() { // from class: R2.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return N1vNRFSd.rJCQt16(eventCategory, eventAction, str2, str3, str4, str5, str6, str7, str8, str9, str10, str, this);
            }
        });
    }

    public final HashMap oyaOvpOs(String str, String str2, String str3, String[] strArr, String[] strArr2) {
        HashMap map = new HashMap();
        map.put("event_category", str);
        map.put("event_action", str2);
        int length = strArr.length;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            String str4 = strArr[i11];
            int i13 = i12 + 1;
            if (str4 != null) {
                if (i12 == 0) {
                    map.put("event_label", str4);
                } else {
                    map.put("event_label" + i13, str4);
                }
            }
            i11++;
            i12 = i13;
        }
        int length2 = strArr2.length;
        int i14 = 0;
        while (i10 < length2) {
            String str5 = strArr2[i10];
            int i15 = i14 + 1;
            if (i14 == 0) {
                map.put("event_value", str5);
            } else {
                map.put("event_value" + i15, str5);
            }
            i10++;
            i14 = i15;
        }
        if (str3 != null) {
            map.put("screenName", str3);
        }
        return map;
    }

    public final void rjljd6i(final String eventCategory, final W7Cnq5 eventAction, final String... labels) {
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        Intrinsics.checkNotNullParameter(labels, "labels");
        AppUtilKt.kOOHmYh(eventAction.getValue(), new Function0() { // from class: R2.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return N1vNRFSd.uYRSwDm(this.njNibPNp, eventCategory, eventAction, labels);
            }
        });
    }

    public final void zPJpxWz(final String eventCategory, final W7Cnq5 eventAction, final String[] eventLabels, final String[] strArr, final String str) {
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        Intrinsics.checkNotNullParameter(eventLabels, "eventLabels");
        Intrinsics.checkNotNullParameter(strArr, lqJkkIVotwJU.FIEnKSTEYNA);
        AppUtilKt.kOOHmYh(eventAction.getValue(), new Function0() { // from class: R2.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return N1vNRFSd.yxejkub(this.njNibPNp, eventCategory, eventAction, str, eventLabels, strArr);
            }
        });
    }
}
