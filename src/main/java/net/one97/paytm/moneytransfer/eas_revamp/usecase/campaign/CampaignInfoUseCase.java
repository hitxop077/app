package net.one97.paytm.moneytransfer.eas_revamp.usecase.campaign;

import Je.XbU7b;
import android.content.Context;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.ToNumberPolicy;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.moneytransfer.eas.model.AAnYcst;
import net.one97.paytm.pluginupi.common.model.transaction.CampaignInfo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class CampaignInfoUseCase {
    public final String aXYSYCVY;
    public final Context eszJ2B0a;

    public CampaignInfoUseCase(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
        this.aXYSYCVY = "MTEAS";
    }

    public static final long aXYSYCVY(long j10, int i10) {
        return j10 + ((long) (i10 * 3600000));
    }

    public final AAnYcst eszJ2B0a(CampaignInfo apiCampaignInfo) {
        HashMap map;
        Intrinsics.checkNotNullParameter(apiCampaignInfo, "apiCampaignInfo");
        if (apiCampaignInfo.getId() != null) {
            String resetTimeInHrs = apiCampaignInfo.getResetTimeInHrs();
            if ((resetTimeInHrs != null ? StringsKt.toIntOrNull(resetTimeInHrs) : null) != null) {
                Gson gsonCreate = new GsonBuilder().setObjectToNumberStrategy(ToNumberPolicy.LONG_OR_DOUBLE).create();
                String strSMxPLer = C6.AAnYcst.sMxPLer(XbU7b.eszJ2B0a.eszJ2B0a(this.eszJ2B0a), "pref_combination_campaign_id_map", null, false, 4, null);
                Type type = new TypeToken<HashMap<String, AAnYcst>>() { // from class: net.one97.paytm.moneytransfer.eas_revamp.usecase.campaign.CampaignInfoUseCase$invoke$type$1
                }.getType();
                if (strSMxPLer == null || strSMxPLer.length() == 0) {
                    map = new HashMap();
                } else {
                    try {
                        Object objFromJson = gsonCreate.fromJson(strSMxPLer, type);
                        Intrinsics.checkNotNull(objFromJson);
                        map = (HashMap) objFromJson;
                    } catch (Exception unused) {
                        map = new HashMap();
                    }
                }
                AAnYcst aAnYcst = (AAnYcst) map.getOrDefault(apiCampaignInfo.getId(), null);
                AAnYcst aAnYcst2 = new AAnYcst(apiCampaignInfo.getId(), null, null, null, null, 30, null);
                long jCurrentTimeMillis = System.currentTimeMillis();
                String resetTimeInHrs2 = apiCampaignInfo.getResetTimeInHrs();
                Integer intOrNull = resetTimeInHrs2 != null ? StringsKt.toIntOrNull(resetTimeInHrs2) : null;
                if (aAnYcst == null) {
                    aAnYcst2.setStartTime(Long.valueOf(jCurrentTimeMillis));
                    aAnYcst2.setResetTimeInHrs(intOrNull);
                    aAnYcst2.setCount(1);
                } else {
                    aAnYcst.toString();
                    Integer resetTimeInHrs3 = aAnYcst.getResetTimeInHrs();
                    Long startTime = aAnYcst.getStartTime();
                    Integer count = aAnYcst.getCount();
                    if (!Intrinsics.areEqual(intOrNull, resetTimeInHrs3) || resetTimeInHrs3 == null || startTime == null || jCurrentTimeMillis > aXYSYCVY(startTime.longValue(), resetTimeInHrs3.intValue())) {
                        aAnYcst2.setStartTime(Long.valueOf(jCurrentTimeMillis));
                        aAnYcst2.setResetTimeInHrs(intOrNull);
                        aAnYcst2.setCount(1);
                    } else {
                        aAnYcst2.setStartTime(startTime);
                        aAnYcst2.setResetTimeInHrs(resetTimeInHrs3);
                        aAnYcst2.setCount(count != null ? Integer.valueOf(count.intValue() + 1) : 1);
                    }
                }
                String id2 = aAnYcst2.getId();
                if (id2 != null) {
                    map.put(id2, aAnYcst2);
                }
                XbU7b.eszJ2B0a.eszJ2B0a(this.eszJ2B0a).wtGiK9b("pref_combination_campaign_id_map", gsonCreate.toJson(map), false);
                return aAnYcst2;
            }
        }
        apiCampaignInfo.toString();
        return null;
    }
}
