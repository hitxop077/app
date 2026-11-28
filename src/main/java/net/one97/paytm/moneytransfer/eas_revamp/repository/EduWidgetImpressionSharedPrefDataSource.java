package net.one97.paytm.moneytransfer.eas_revamp.repository;

import Je.XbU7b;
import android.content.Context;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.ToNumberPolicy;
import com.google.gson.reflect.TypeToken;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class EduWidgetImpressionSharedPrefDataSource implements RFQ3AA8 {
    public final Gson aXYSYCVY;
    public final Context eszJ2B0a;

    public EduWidgetImpressionSharedPrefDataSource(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
        this.aXYSYCVY = new GsonBuilder().setObjectToNumberStrategy(ToNumberPolicy.LONG_OR_DOUBLE).create();
    }

    @Override // net.one97.paytm.moneytransfer.eas_revamp.repository.RFQ3AA8
    public HashMap aXYSYCVY() {
        String strSMxPLer = C6.AAnYcst.sMxPLer(XbU7b.eszJ2B0a.eszJ2B0a(this.eszJ2B0a), "pref_education_widget_impression_map", null, false, 4, null);
        if (strSMxPLer == null || strSMxPLer.length() == 0) {
            return new HashMap();
        }
        try {
            Object objFromJson = this.aXYSYCVY.fromJson(strSMxPLer, new TypeToken<HashMap<String, Pair<? extends Integer, ? extends Long>>>() { // from class: net.one97.paytm.moneytransfer.eas_revamp.repository.EduWidgetImpressionSharedPrefDataSource$loadWidgetMap$type$1
            }.getType());
            Intrinsics.checkNotNull(objFromJson);
            return (HashMap) objFromJson;
        } catch (Exception unused) {
            return new HashMap();
        }
    }

    @Override // net.one97.paytm.moneytransfer.eas_revamp.repository.RFQ3AA8
    public void eszJ2B0a(HashMap map) {
        Intrinsics.checkNotNullParameter(map, "map");
        XbU7b.eszJ2B0a.eszJ2B0a(this.eszJ2B0a).wtGiK9b("pref_education_widget_impression_map", this.aXYSYCVY.toJson(map), false);
    }
}
