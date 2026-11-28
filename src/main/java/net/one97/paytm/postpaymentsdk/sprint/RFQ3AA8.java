package net.one97.paytm.postpaymentsdk.sprint;

import Db.AliKj1I;
import Db.Jg4Z0Io9;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();
    public static final Db.AAnYcst aXYSYCVY = Jg4Z0Io9.aXYSYCVY(null, new Function1() { // from class: net.one97.paytm.postpaymentsdk.sprint.AAnYcst
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return RFQ3AA8.eLbhX59K((Db.N1vNRFSd) obj);
        }
    }, 1, null);
    public static final int eLbhX59K = 8;

    public static final Unit eLbhX59K(Db.N1vNRFSd Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.osx7Pl0E(true);
        Json.dUI84(true);
        return Unit.INSTANCE;
    }

    public final String aXYSYCVY(String dataJson, int i10) {
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(dataJson, "dataJson");
        try {
            JsonObject jsonObjectYxejkub = Db.JQAVH.yxejkub(aXYSYCVY.oZ7qYn(dataJson));
            Object obj = jsonObjectYxejkub.get("bottomSheetList");
            JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
            if (jsonArray == null || i10 < 0 || i10 >= jsonArray.size()) {
                return dataJson;
            }
            JsonObject jsonObjectYxejkub2 = Db.JQAVH.yxejkub(jsonArray.get(i10));
            AliKj1I aliKj1I = new AliKj1I();
            Iterator<T> it2 = jsonObjectYxejkub2.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                aliKj1I.aXYSYCVY((String) entry.getKey(), (JsonElement) entry.getValue());
            }
            if (jsonObjectYxejkub2.get("sheetHeaderColor") == null && !jsonArray.isEmpty() && (jsonElement = (JsonElement) Db.JQAVH.yxejkub(jsonArray.get(0)).get("sheetHeaderColor")) != null) {
                aliKj1I.aXYSYCVY("sheetHeaderColor", jsonElement);
            }
            JsonObject jsonObjectEszJ2B0a = aliKj1I.eszJ2B0a();
            AliKj1I aliKj1I2 = new AliKj1I();
            Iterator<T> it3 = jsonObjectYxejkub.entrySet().iterator();
            while (it3.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it3.next();
                aliKj1I2.aXYSYCVY((String) entry2.getKey(), (JsonElement) entry2.getValue());
            }
            aliKj1I2.aXYSYCVY("activeSheet", jsonObjectEszJ2B0a);
            aliKj1I2.aXYSYCVY("bottomSheetListIndex", Db.JQAVH.aXYSYCVY(Integer.valueOf(i10)));
            return aliKj1I2.eszJ2B0a().toString();
        } catch (Exception unused) {
            return dataJson;
        }
    }
}
