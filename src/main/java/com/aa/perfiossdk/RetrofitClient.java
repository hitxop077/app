package com.aa.perfiossdk;

import retrofit2.EY5bX;
import su.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class RetrofitClient {
    private static EY5bX retrofit;

    public static IntegrationAPI getApiService(String str) {
        return (IntegrationAPI) getClient(str).aXYSYCVY(IntegrationAPI.class);
    }

    private static EY5bX getClient(String str) {
        if (retrofit == null) {
            retrofit = new EY5bX.AAnYcst().eLbhX59K(str).aXYSYCVY(tu.MY3jR.osx7Pl0E()).eszJ2B0a(GU39Hcg.zDWsfFRp()).ivfTYNl();
        }
        return retrofit;
    }
}
