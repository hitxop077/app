package p477pi;

import Jg.UthFilterValue;
import Mj.UpiMultiPspBankAccount;
import Mj.UpiSinglePspBankAccount;
import com.google.gson.JsonObject;
import com.paytm.android.pd.common.activities.Gje.fhlIYZ;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class GU39Hcg {
    public static final GU39Hcg eszJ2B0a = new GU39Hcg();

    public static /* synthetic */ JsonObject aXYSYCVY(GU39Hcg gU39Hcg, List list, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return gU39Hcg.eszJ2B0a(list, z10);
    }

    public static /* synthetic */ void zDWsfFRp(GU39Hcg gU39Hcg, UthFilterValue uthFilterValue, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = StringsKt.equals(uthFilterValue.getRequestParamValue(), "upi_credit_card", true);
        }
        gU39Hcg.eLbhX59K(uthFilterValue, z10);
    }

    public final Map dUI84(UpiMultiPspBankAccount account) {
        Intrinsics.checkNotNullParameter(account, "account");
        String maskedAccountNumber = account.getMaskedAccountNumber();
        String strTakeLast = maskedAccountNumber != null ? StringsKt.takeLast(maskedAccountNumber, 4) : null;
        if (strTakeLast == null) {
            strTakeLast = "";
        }
        String ifsc = account.getIfsc();
        String str = ifsc != null ? ifsc : "";
        if (strTakeLast.length() == 0 && str.length() == 0) {
            return null;
        }
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.put("instrumentType", 3);
        mapCreateMapBuilder.put(CJRConstants.PASS_ACCT_TYPE, "CREDITLINE");
        if (strTakeLast.length() > 0) {
            mapCreateMapBuilder.put("lastFourDigit", strTakeLast);
        }
        if (str.length() > 0) {
            mapCreateMapBuilder.put("ifsc", str);
        }
        if (strTakeLast.length() > 0 && str.length() > 0) {
            mapCreateMapBuilder.put("identifier", strTakeLast + "_" + str);
        }
        return MapsKt.build(mapCreateMapBuilder);
    }

    public final void eLbhX59K(UthFilterValue value, boolean z10) {
        String identifierValue;
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.getFilterIdentifier() == null && (identifierValue = value.getIdentifierValue()) != null) {
            if (identifierValue.length() <= 0) {
                identifierValue = null;
            }
            if (identifierValue == null) {
                return;
            }
            value.setFilterIdentifier(oZ7qYn(identifierValue, z10));
        }
    }

    public final JsonObject eszJ2B0a(List filterIdentifiers, boolean z10) {
        Intrinsics.checkNotNullParameter(filterIdentifiers, "filterIdentifiers");
        JsonObject jsonObject = new JsonObject();
        Boolean bool = Boolean.TRUE;
        jsonObject.addProperty("filterApplied", bool);
        if (z10) {
            jsonObject.addProperty("passbookFilter", bool);
        }
        jsonObject.add("filterIdentifier", Lx1jI.eszJ2B0a.rjljd6i(filterIdentifiers));
        return jsonObject;
    }

    public final Map ivfTYNl(UpiMultiPspBankAccount account) {
        Intrinsics.checkNotNullParameter(account, "account");
        String maskedAccountNumber = account.getMaskedAccountNumber();
        String strTakeLast = maskedAccountNumber != null ? StringsKt.takeLast(maskedAccountNumber, 4) : null;
        if (strTakeLast == null) {
            strTakeLast = "";
        }
        String ifsc = account.getIfsc();
        String str = ifsc != null ? ifsc : "";
        if (strTakeLast.length() == 0 && str.length() == 0) {
            return null;
        }
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.put("instrumentType", 3);
        String accountType = account.getAccountType();
        if (accountType != null) {
            mapCreateMapBuilder.put(CJRConstants.PASS_ACCT_TYPE, accountType);
        }
        if (strTakeLast.length() > 0) {
            mapCreateMapBuilder.put("lastFourDigit", strTakeLast);
        }
        if (str.length() > 0) {
            mapCreateMapBuilder.put("ifsc", str);
        }
        if (strTakeLast.length() > 0 && str.length() > 0) {
            mapCreateMapBuilder.put("identifier", strTakeLast + "_" + str);
        }
        return MapsKt.build(mapCreateMapBuilder);
    }

    public final Map oZ7qYn(String identifier, boolean z10) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        if (z10) {
            Map mapCreateMapBuilder = MapsKt.createMapBuilder();
            mapCreateMapBuilder.put("instrumentType", 3);
            mapCreateMapBuilder.put("identifier", identifier);
            mapCreateMapBuilder.put("maskedCardNo", identifier);
            return MapsKt.build(mapCreateMapBuilder);
        }
        List listSplit$default = StringsKt.split$default((CharSequence) identifier, new String[]{"_"}, false, 2, 2, (Object) null);
        if (listSplit$default.size() != 2) {
            return MapsKt.mapOf(TuplesKt.to("instrumentType", 3), TuplesKt.to("identifier", identifier));
        }
        Map mapCreateMapBuilder2 = MapsKt.createMapBuilder();
        mapCreateMapBuilder2.put("instrumentType", 3);
        mapCreateMapBuilder2.put("lastFourDigit", listSplit$default.get(0));
        mapCreateMapBuilder2.put("ifsc", listSplit$default.get(1));
        mapCreateMapBuilder2.put("identifier", identifier);
        return MapsKt.build(mapCreateMapBuilder2);
    }

    public final Map qLLw0g() {
        return MapsKt.mapOf(TuplesKt.to("instrumentType", 3), TuplesKt.to("subInstrumentType", 10));
    }

    public final Map rjljd6i(UpiSinglePspBankAccount bank, boolean z10) {
        String str;
        Intrinsics.checkNotNullParameter(bank, "bank");
        if (z10) {
            String maskedAccountNumber = bank.getMaskedAccountNumber();
            str = maskedAccountNumber != null ? maskedAccountNumber : "";
            Map mapCreateMapBuilder = MapsKt.createMapBuilder();
            mapCreateMapBuilder.put("instrumentType", 3);
            if (str.length() > 0) {
                mapCreateMapBuilder.put("maskedCardNo", str);
                mapCreateMapBuilder.put("identifier", str);
            }
            return MapsKt.build(mapCreateMapBuilder);
        }
        String maskedAccountNumber2 = bank.getMaskedAccountNumber();
        String strTakeLast = maskedAccountNumber2 != null ? StringsKt.takeLast(maskedAccountNumber2, 4) : null;
        if (strTakeLast == null) {
            strTakeLast = "";
        }
        String ifsc = bank.getIfsc();
        str = ifsc != null ? ifsc : "";
        Map mapCreateMapBuilder2 = MapsKt.createMapBuilder();
        mapCreateMapBuilder2.put("instrumentType", 3);
        if (strTakeLast.length() > 0) {
            mapCreateMapBuilder2.put("lastFourDigit", strTakeLast);
        }
        if (str.length() > 0) {
            mapCreateMapBuilder2.put("ifsc", str);
        }
        String accountType = bank.getAccountType();
        if (accountType != null) {
            mapCreateMapBuilder2.put(CJRConstants.PASS_ACCT_TYPE, accountType);
        }
        if (strTakeLast.length() > 0 && str.length() > 0) {
            mapCreateMapBuilder2.put("identifier", strTakeLast + "_" + str);
        }
        return MapsKt.build(mapCreateMapBuilder2);
    }

    public final Map zPJpxWz() {
        return MapsKt.mapOf(TuplesKt.to("instrumentType", 3), TuplesKt.to("subInstrumentType", 21));
    }

    public final Map osx7Pl0E(UpiMultiPspBankAccount account) {
        Intrinsics.checkNotNullParameter(account, "account");
        String maskedAccountNumber = account.getMaskedAccountNumber();
        if (maskedAccountNumber != null) {
            if (StringsKt.isBlank(maskedAccountNumber)) {
                maskedAccountNumber = null;
            }
            if (maskedAccountNumber != null) {
                Map mapCreateMapBuilder = MapsKt.createMapBuilder();
                mapCreateMapBuilder.put("instrumentType", 3);
                mapCreateMapBuilder.put("subInstrumentType", 12);
                mapCreateMapBuilder.put(fhlIYZ.ANb, maskedAccountNumber);
                mapCreateMapBuilder.put("identifier", maskedAccountNumber);
                return MapsKt.build(mapCreateMapBuilder);
            }
        }
        return null;
    }
}
