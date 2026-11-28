package net.one97.paytm.pluginupi.common.network;

import java.util.LinkedHashMap;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public static final C1872MY3jR eLbhX59K = new C1872MY3jR(null);
    public static final int zDWsfFRp = 8;
    public final LinkedHashMap aXYSYCVY;
    public final AAnYcst eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        MPIN,
        BIOMETRIC;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<AAnYcst> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.pluginupi.common.network.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1872MY3jR {
        public /* synthetic */ C1872MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C1872MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[AAnYcst.values().length];
            try {
                iArr[AAnYcst.MPIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AAnYcst.BIOMETRIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    public MY3jR(AAnYcst saltType) {
        Intrinsics.checkNotNullParameter(saltType, "saltType");
        this.eszJ2B0a = saltType;
        this.aXYSYCVY = new LinkedHashMap();
    }

    public final Pair aXYSYCVY(String logMessage) {
        List<String> listListOf;
        Intrinsics.checkNotNullParameter(logMessage, "logMessage");
        try {
            int i10 = RFQ3AA8.eszJ2B0a[this.eszJ2B0a.ordinal()];
            if (i10 == 1) {
                listListOf = CollectionsKt.listOf((Object[]) new String[]{"txnId", "txnAmount", "deviceId", "appId", "mobileNumber", "credType", "payerAddr", "payeeAddr", "random"});
            } else {
                if (i10 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                listListOf = CollectionsKt.listOf((Object[]) new String[]{"txnId", "deviceId", "txnAmount", "appId", "mobileNumber", "payeeAddr", "payerAddr", "credType", "txnTimestamp", SDKConstants.PG_BIO_AUTH_REF, "random"});
            }
            JSONObject jSONObject = new JSONObject();
            for (String str : listListOf) {
                Object obj = this.aXYSYCVY.get(str);
                if (obj == null) {
                    O0DWnU.eszJ2B0a("CL_LIB", "Missing required key '" + str + "' for " + this.eszJ2B0a.name() + " salt");
                    return new Pair(null, str);
                }
                jSONObject.put(str, obj);
            }
            O0DWnU.eszJ2B0a("CL_LIB", logMessage + "\n " + jSONObject);
            return new Pair(jSONObject, null);
        } catch (JSONException e10) {
            ZKBAd.zDWsfFRp(e10);
            return new Pair(null, e10.getMessage());
        }
    }

    public final Pair eLbhX59K() {
        return zDWsfFRp("--" + this.eszJ2B0a.name() + "  Salt---");
    }

    public final MY3jR eszJ2B0a(String key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj == null) {
            return this;
        }
        this.aXYSYCVY.put(key, obj);
        return this;
    }

    public final Pair zDWsfFRp(String logMessage) {
        Intrinsics.checkNotNullParameter(logMessage, "logMessage");
        Pair pairAXYSYCVY = aXYSYCVY(logMessage);
        JSONObject jSONObject = (JSONObject) pairAXYSYCVY.component1();
        return jSONObject != null ? new Pair(jSONObject.toString(), null) : new Pair(null, (String) pairAXYSYCVY.component2());
    }
}
