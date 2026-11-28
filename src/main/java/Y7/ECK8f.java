package Y7;

import android.content.Context;
import com.paytmbank.commontools.appmanager.BankAppManagerDataProvider;
import com.paytmbank.commontools.appmanager.api.local.db.BankAppManagerDatabase;
import com.paytmbank.commontools.appmanager.model.KeyValueModel;
import com.paytmbank.commontools.appmanager.model.RawKeyResponse;
import com.paytmbank.commontools.utils.BankModulesInitChecksResponse;
import com.paytmbank.commontools.utils.PBLogs;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class ECK8f {
    public static final Lazy zDWsfFRp = LazyKt.lazy(new Function0() { // from class: Y7.YcaGN
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ECK8f.qLLw0g();
        }
    });
    public boolean aXYSYCVY;
    public final Lazy eLbhX59K;
    public final Map eszJ2B0a;

    public ECK8f() {
        Map mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(...)");
        this.eszJ2B0a = mapSynchronizedMap;
        this.eLbhX59K = LazyKt.lazy(new Function0() { // from class: Y7.FsJiNjAN
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ECK8f.uTIfLNK0();
            }
        });
    }

    public static final Unit ivfTYNl(ECK8f eCK8f, List data) {
        Intrinsics.checkNotNullParameter(data, "data");
        PBLogs.INSTANCE.d("AppManagerTag", "RawKeyValueLoader:: loading cache data into map");
        Iterator it2 = data.iterator();
        while (it2.hasNext()) {
            KeyValueModel keyValueModel = (KeyValueModel) it2.next();
            eCK8f.eszJ2B0a.put(keyValueModel.getKey(), keyValueModel.getValue());
        }
        return Unit.INSTANCE;
    }

    public static final Unit osx7Pl0E(BankModulesInitChecksResponse bankModulesInitChecksResponse, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        bankModulesInitChecksResponse.onError(msg);
        return Unit.INSTANCE;
    }

    public static final ECK8f qLLw0g() throws InterruptedException {
        BankAppManagerDataProvider bankAppManagerDataProvider;
        String stringFromGTM;
        RNKsLmd rNKsLmd = RNKsLmd.aXYSYCVY;
        String str = "FEATURE_FALLBACK";
        if (rNKsLmd != null && (bankAppManagerDataProvider = rNKsLmd.eszJ2B0a) != null && (stringFromGTM = bankAppManagerDataProvider.getStringFromGTM("bankAppManagerFeatureStatus", "FEATURE_FALLBACK")) != null) {
            str = stringFromGTM;
        }
        if (Intrinsics.areEqual(str, "FEATURE_DISABLE")) {
            QChIE25g.eszJ2B0a("App manager is disable", null, null, null, null, 62);
            return null;
        }
        ECK8f eCK8f = new ECK8f();
        eCK8f.dUI84();
        Thread.sleep(300L);
        return eCK8f;
    }

    public static final ZTkvew3 uTIfLNK0() {
        BankAppManagerDataProvider bankAppManagerDataProvider;
        Context applicationContext;
        Context context;
        BankAppManagerDatabase bankAppManagerDatabase;
        RNKsLmd rNKsLmd = RNKsLmd.aXYSYCVY;
        if (rNKsLmd == null || (bankAppManagerDataProvider = rNKsLmd.eszJ2B0a) == null || (applicationContext = bankAppManagerDataProvider.getApplicationContext()) == null || (context = applicationContext.getApplicationContext()) == null) {
            return null;
        }
        D4KLUvX d4KLUvX = BankAppManagerDatabase.eszJ2B0a;
        Intrinsics.checkNotNullParameter(context, "context");
        synchronized (d4KLUvX) {
            bankAppManagerDatabase = BankAppManagerDatabase.aXYSYCVY;
            if (bankAppManagerDatabase == null) {
                Context applicationContext2 = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                bankAppManagerDatabase = (BankAppManagerDatabase) androidx.room.H8UuVVi.eszJ2B0a(applicationContext2, BankAppManagerDatabase.class, "bank_app_manager_database").eLbhX59K().eszJ2B0a(new IJQvNt()).zDWsfFRp();
                BankAppManagerDatabase.aXYSYCVY = bankAppManagerDatabase;
            }
        }
        return new ZTkvew3(new Qq2TyU2J(bankAppManagerDatabase), new UjGBKKw());
    }

    public static final Unit zDWsfFRp(ECK8f eCK8f, BankModulesInitChecksResponse bankModulesInitChecksResponse, RawKeyResponse rawKeyResponse) {
        eCK8f.aXYSYCVY = true;
        PBLogs.INSTANCE.d("AppManagerTag", "RawKeyValueLoader:: loading remote data into map");
        if (rawKeyResponse != null) {
            List<KeyValueModel> deletedList = rawKeyResponse.getDeletedList();
            if (deletedList != null) {
                Iterator<KeyValueModel> it2 = deletedList.iterator();
                while (it2.hasNext()) {
                    eCK8f.eszJ2B0a.remove(it2.next().getKey());
                }
            }
            for (KeyValueModel keyValueModel : rawKeyResponse.getList()) {
                eCK8f.eszJ2B0a.put(keyValueModel.getKey(), keyValueModel.getValue());
            }
        }
        bankModulesInitChecksResponse.onSuccess();
        return Unit.INSTANCE;
    }

    public final long aXYSYCVY(String key, long j10) {
        String strELbhX59K;
        Intrinsics.checkNotNullParameter(key, "key");
        if (key.length() != 0) {
            try {
                rjljd6i(key);
                if (this.eszJ2B0a.isEmpty()) {
                    ZTkvew3 zTkvew3 = (ZTkvew3) this.eLbhX59K.getValue();
                    strELbhX59K = zTkvew3 != null ? zTkvew3.eLbhX59K(key) : null;
                } else {
                    strELbhX59K = (String) this.eszJ2B0a.get(key);
                }
                O0DWnU.eszJ2B0a("GTM Long: [key= " + key + ", default= " + j10 + ", value= " + strELbhX59K + "] :: [rawKeyMap= " + this.eszJ2B0a.size() + "]");
                if (strELbhX59K != null) {
                    try {
                        return Long.parseLong(strELbhX59K);
                    } catch (Exception e10) {
                        O0DWnU.eszJ2B0a("GTM Long: [key= " + key + ", default= " + j10 + ", value= " + strELbhX59K + "] ; exception: " + e10.getMessage());
                    }
                }
            } catch (Exception e11) {
                O0DWnU.eszJ2B0a("getSafeValue Exception: " + e11.getMessage());
            }
        }
        return j10;
    }

    public final void dUI84() {
        PBLogs.INSTANCE.d("AppManagerTag", "RawKeyValueLoader:: initAppManager");
        ZTkvew3 zTkvew3 = (ZTkvew3) this.eLbhX59K.getValue();
        if (zTkvew3 != null) {
            Function1 responseReceived = new Function1() { // from class: Y7.Kuh1mAB7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ECK8f.ivfTYNl(this.njNibPNp, (List) obj);
                }
            };
            Intrinsics.checkNotNullParameter(responseReceived, "responseReceived");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new QLaNltKD(zTkvew3, responseReceived, null), 3, null);
        }
    }

    public final String eLbhX59K(String key, String str) {
        String strELbhX59K;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(str, "default");
        if (key.length() == 0) {
            return str;
        }
        try {
            rjljd6i(key);
            if (this.eszJ2B0a.isEmpty()) {
                ZTkvew3 zTkvew3 = (ZTkvew3) this.eLbhX59K.getValue();
                if (zTkvew3 == null || (strELbhX59K = zTkvew3.eLbhX59K(key)) == null) {
                    strELbhX59K = str;
                }
            } else {
                strELbhX59K = (String) this.eszJ2B0a.getOrDefault(key, str);
            }
            O0DWnU.eszJ2B0a("GTM String: [key= " + key + ", default: " + str + ", value= " + strELbhX59K + "] :: [rawKeyMap= " + this.eszJ2B0a.size() + "]");
        } catch (Exception e10) {
            O0DWnU.eszJ2B0a("getSafeValue Exception: " + e10.getMessage());
            strELbhX59K = str;
        }
        return strELbhX59K == null ? str : strELbhX59K;
    }

    public final int eszJ2B0a(String key, int i10) {
        String strELbhX59K;
        Intrinsics.checkNotNullParameter(key, "key");
        if (key.length() != 0) {
            try {
                rjljd6i(key);
                if (this.eszJ2B0a.isEmpty()) {
                    ZTkvew3 zTkvew3 = (ZTkvew3) this.eLbhX59K.getValue();
                    strELbhX59K = zTkvew3 != null ? zTkvew3.eLbhX59K(key) : null;
                } else {
                    strELbhX59K = (String) this.eszJ2B0a.get(key);
                }
                O0DWnU.eszJ2B0a("GTM Int: [key= " + key + ", default= " + i10 + ", value= " + strELbhX59K + "] :: [rawKeyMap= " + this.eszJ2B0a.size() + "]");
                if (strELbhX59K != null) {
                    try {
                        return Integer.parseInt(strELbhX59K);
                    } catch (Exception e10) {
                        O0DWnU.eszJ2B0a("GTM Int: [key= " + key + ", default= " + i10 + ", value= " + strELbhX59K + "] ; exception: " + e10.getMessage());
                    }
                }
            } catch (Exception e11) {
                O0DWnU.eszJ2B0a("getSafeValue Exception: " + e11.getMessage());
            }
        }
        return i10;
    }

    public final void oZ7qYn(final BankModulesInitChecksResponse responseReceived) {
        Intrinsics.checkNotNullParameter(responseReceived, "responseReceived");
        if (this.aXYSYCVY) {
            responseReceived.onSuccess();
            return;
        }
        ZTkvew3 zTkvew3 = (ZTkvew3) this.eLbhX59K.getValue();
        if (zTkvew3 != null) {
            Function1 responseReceived2 = new Function1() { // from class: Y7.CWlPQz9u
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ECK8f.zDWsfFRp(this.njNibPNp, responseReceived, (RawKeyResponse) obj);
                }
            };
            Function1 onError = new Function1() { // from class: Y7.BgOcqi
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ECK8f.osx7Pl0E(responseReceived, (String) obj);
                }
            };
            Intrinsics.checkNotNullParameter(responseReceived2, "responseReceived");
            Intrinsics.checkNotNullParameter(onError, "onError");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new UvR31Td(zTkvew3, responseReceived2, onError, null), 3, null);
        }
    }

    public final boolean q1ORKN(String key) {
        boolean z10;
        Intrinsics.checkNotNullParameter(key, "key");
        boolean zContainsKey = true;
        if (this.eszJ2B0a.isEmpty()) {
            ZTkvew3 zTkvew3 = (ZTkvew3) this.eLbhX59K.getValue();
            z10 = false;
            if ((zTkvew3 != null ? zTkvew3.eLbhX59K(key) : null) == null) {
                zContainsKey = false;
            }
        } else {
            z10 = true;
            zContainsKey = this.eszJ2B0a.containsKey(key);
        }
        if (!zContainsKey) {
            List listAXYSYCVY = com.paytmbank.commontools.appmanager.MY3jR.aXYSYCVY();
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = key.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            boolean zContains = listAXYSYCVY.contains(lowerCase);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("pushHawkEye: ");
            sb2.append(!zContains);
            sb2.append(" ; for: ");
            sb2.append(key);
            O0DWnU.eszJ2B0a(sb2.toString());
            if (zContains) {
                O0DWnU.eszJ2B0a("avoiding hawkeyeLog for: " + key);
            } else {
                QChIE25g.eszJ2B0a("Going for fallback as app manager key not found", "[key = " + key + "]", "[appManagerInitialised = " + z10 + " ; updatedDataFetched = " + this.aXYSYCVY + "]", null, null, 56);
            }
        }
        O0DWnU.eszJ2B0a("checkIfKeyExist: [key= " + key + "] :: [appManagerInitialised= " + z10 + "] :: [rawKeyMap= " + this.eszJ2B0a.size() + "] :: [checkIfKeyExist= " + zContainsKey + "]");
        return zContainsKey;
    }

    public final void rjljd6i(String str) {
        if (this.aXYSYCVY || Intrinsics.areEqual(str, "bankAppManagerAvoidKeyList")) {
            return;
        }
        List listAXYSYCVY = com.paytmbank.commontools.appmanager.MY3jR.aXYSYCVY();
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (listAXYSYCVY.contains(lowerCase)) {
            return;
        }
        QChIE25g.eszJ2B0a("BankAppManager key access before module initialised", "[key = " + str + "]", null, null, null, 60);
    }

    public final boolean zPJpxWz(String key, boolean z10) {
        String strELbhX59K;
        Intrinsics.checkNotNullParameter(key, "key");
        if (key.length() != 0) {
            try {
                rjljd6i(key);
                if (this.eszJ2B0a.isEmpty()) {
                    ZTkvew3 zTkvew3 = (ZTkvew3) this.eLbhX59K.getValue();
                    strELbhX59K = zTkvew3 != null ? zTkvew3.eLbhX59K(key) : null;
                } else {
                    strELbhX59K = (String) this.eszJ2B0a.get(key);
                }
                O0DWnU.eszJ2B0a("GTM Boolean: [key= " + key + ", default= " + z10 + ", value= " + strELbhX59K + "] :: [rawKeyMap= " + this.eszJ2B0a.size() + "]");
                if (strELbhX59K != null) {
                    try {
                        return Boolean.parseBoolean(strELbhX59K);
                    } catch (Exception e10) {
                        O0DWnU.eszJ2B0a("GTM Boolean: [key= " + key + ", default= " + z10 + ", value= " + strELbhX59K + "] ; exception: " + e10.getMessage());
                    }
                }
            } catch (Exception e11) {
                O0DWnU.eszJ2B0a("getSafeValue Exception: " + e11.getMessage());
            }
        }
        return z10;
    }
}
