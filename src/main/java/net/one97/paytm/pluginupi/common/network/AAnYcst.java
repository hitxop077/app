package net.one97.paytm.pluginupi.common.network;

import Tm.Ulw.WLAGPlVMjw;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.utils.FsJiNjAN;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public static final int zDWsfFRp = 8;
    public final LinkedHashMap aXYSYCVY;
    public final EnumC1870AAnYcst eszJ2B0a;

    /* JADX INFO: renamed from: net.one97.paytm.pluginupi.common.network.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public enum EnumC1870AAnYcst {
        MPIN,
        BIOMETRIC;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<EnumC1870AAnYcst> getEntries() {
            return $ENTRIES;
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

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[EnumC1870AAnYcst.values().length];
            try {
                iArr[EnumC1870AAnYcst.MPIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1870AAnYcst.BIOMETRIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    public AAnYcst(EnumC1870AAnYcst trustType) {
        Intrinsics.checkNotNullParameter(trustType, "trustType");
        this.eszJ2B0a = trustType;
        this.aXYSYCVY = new LinkedHashMap();
    }

    public final AAnYcst eszJ2B0a(String key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj == null) {
            return this;
        }
        this.aXYSYCVY.put(key, obj);
        return this;
    }

    public final Pair aXYSYCVY(String logMessage) {
        List<String> listListOf;
        String str = WLAGPlVMjw.BFHGnzMSm;
        Intrinsics.checkNotNullParameter(logMessage, "logMessage");
        try {
            int i10 = RFQ3AA8.eszJ2B0a[this.eszJ2B0a.ordinal()];
            if (i10 == 1) {
                listListOf = CollectionsKt.listOf((Object[]) new String[]{"context", "txnIds", "credType", "payerVPA", "payeeVPA", "amount", WLAGPlVMjw.BFHGnzMSm, "appId", "mobile", "deviceId"});
            } else {
                if (i10 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                listListOf = CollectionsKt.listOf((Object[]) new String[]{"context", "txnIds", "credType", "payerVPA", "payeeVPA", "amount", WLAGPlVMjw.BFHGnzMSm, SDKConstants.PG_BIO_AUTH_REF, "timestamp", "appId", "mobile", "deviceId"});
            }
            for (String str2 : listListOf) {
                if (this.aXYSYCVY.get(str2) == null) {
                    return new Pair(null, "Missing required key '" + str2 + "' for " + this.eszJ2B0a.name() + " trust");
                }
            }
            Objects.toString(this.aXYSYCVY.get(str));
            JsonObject jsonObject = new JsonObject();
            Object obj = this.aXYSYCVY.get("credType");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.util.ArrayList<*>");
            int i11 = 0;
            for (Object obj2 : (ArrayList) obj) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(obj2);
                sb2.append("|");
                Object obj3 = this.aXYSYCVY.get("txnIds");
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type java.util.ArrayList<*>");
                sb2.append(((ArrayList) obj3).get(i11));
                sb2.append("|");
                sb2.append(this.aXYSYCVY.get("appId"));
                sb2.append("|");
                sb2.append(this.aXYSYCVY.get("mobile"));
                sb2.append("|");
                sb2.append(this.aXYSYCVY.get("deviceId"));
                sb2.append("|");
                sb2.append(this.aXYSYCVY.get("payerVPA"));
                sb2.append("|");
                sb2.append(this.aXYSYCVY.get("payeeVPA"));
                sb2.append("|");
                sb2.append(this.aXYSYCVY.get("amount"));
                if (this.eszJ2B0a == EnumC1870AAnYcst.BIOMETRIC) {
                    sb2.append("|");
                    sb2.append(this.aXYSYCVY.get("timestamp"));
                    sb2.append("|");
                    sb2.append(this.aXYSYCVY.get(SDKConstants.PG_BIO_AUTH_REF));
                }
                String string = sb2.toString();
                Object obj4 = this.aXYSYCVY.get(str);
                Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.String");
                String str3 = (String) obj4;
                Object obj5 = this.aXYSYCVY.get("random");
                String str4 = obj5 instanceof String ? (String) obj5 : null;
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                String str5 = (String) obj2;
                Object obj6 = this.aXYSYCVY.get("randomBytes");
                jsonObject.addProperty((String) obj2, FsJiNjAN.eszJ2B0a(string, str3, str4, str5, obj6 instanceof byte[] ? (byte[]) obj6 : null));
                i11 = i12;
            }
            String string2 = jsonObject.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            return new Pair(string2, null);
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
            return new Pair(null, e10.getMessage());
        }
    }
}
