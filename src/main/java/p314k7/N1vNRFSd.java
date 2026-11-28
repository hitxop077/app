package p314k7;

import com.google.gson.Gson;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p222h7.MY3jR;
import p222h7.RFQ3AA8;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class N1vNRFSd {
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();
    public static final Lazy aXYSYCVY = LazyKt.lazy(new Function0() { // from class: k7.AAnYcst
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return N1vNRFSd.osx7Pl0E();
        }
    });
    public static final Lazy eLbhX59K = LazyKt.lazy(new Function0() { // from class: k7.RFQ3AA8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(N1vNRFSd.oZ7qYn());
        }
    });
    public static final Lazy zDWsfFRp = LazyKt.lazy(new Function0() { // from class: k7.LNd998w
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return N1vNRFSd.qLLw0g();
        }
    });

    public static final boolean oZ7qYn() {
        RFQ3AA8 rfq3aa8AXYSYCVY = MY3jR.eszJ2B0a.aXYSYCVY();
        if (rfq3aa8AXYSYCVY != null) {
            return rfq3aa8AXYSYCVY.getBoolean("perfStatsOn", false);
        }
        return false;
    }

    public static final Gson osx7Pl0E() {
        return new Gson();
    }

    public static final List qLLw0g() {
        return eszJ2B0a.zPJpxWz();
    }

    public final boolean dUI84() {
        return ((Boolean) eLbhX59K.getValue()).booleanValue();
    }

    public final List ivfTYNl() {
        return (List) zDWsfFRp.getValue();
    }

    public final boolean rjljd6i(String workerName) {
        Intrinsics.checkNotNullParameter(workerName, "workerName");
        return dUI84() || ivfTYNl().contains(workerName);
    }

    public final Gson zDWsfFRp() {
        return (Gson) aXYSYCVY.getValue();
    }

    public final List zPJpxWz() {
        String string;
        RFQ3AA8 rfq3aa8AXYSYCVY = MY3jR.eszJ2B0a.aXYSYCVY();
        String str = SFMiYa.SMS_CONSENT_LIST_V2;
        if (rfq3aa8AXYSYCVY != null && (string = rfq3aa8AXYSYCVY.getString("perfStatsConfig", SFMiYa.SMS_CONSENT_LIST_V2)) != null) {
            str = string;
        }
        try {
            return (List) zDWsfFRp().fromJson(str, List.class);
        } catch (Exception e10) {
            e10.getMessage();
            return CollectionsKt.emptyList();
        }
    }
}
