package com.aa.perfiossdk;

import android.app.Application;
import android.content.Context;
import androidx.room.H8UuVVi;
import com.aa.db.AnumatiDatabase;
import com.aa.db.dao.AnumatiTransactionsDao;
import com.aa.service_api.ServiceAPI;
import com.google.gson.GsonBuilder;
import dagger.hilt.android.qualifiers.ApplicationContext;
import java.io.File;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Cache;
import okhttp3.OkHttpClient;
import retrofit2.EY5bX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u00122\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\u00152\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/aa/perfiossdk/KoinModule;", "", "<init>", "()V", "Landroid/content/Context;", "appContext", "Lokhttp3/OkHttpClient;", "retrofitHttpClient", "(Landroid/content/Context;)Lokhttp3/OkHttpClient;", "base", "", "initialize", "(Landroid/content/Context;)V", "Lretrofit2/EY5bX;", "retrofit", "Lcom/aa/service_api/ServiceAPI;", "provideApiService", "(Lretrofit2/EY5bX;)Lcom/aa/service_api/ServiceAPI;", "Lcom/aa/db/AnumatiDatabase;", "provideRoomDb", "(Landroid/content/Context;)Lcom/aa/db/AnumatiDatabase;", "Lcom/aa/db/dao/AnumatiTransactionsDao;", "provideDao", "(Landroid/content/Context;)Lcom/aa/db/dao/AnumatiTransactionsDao;", "Landroid/app/Application;", "androidApplication", "retrofitBuilder", "(Landroid/app/Application;)Lretrofit2/EY5bX;", "AAClients_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class KoinModule {
    private final OkHttpClient retrofitHttpClient(@ApplicationContext Context appContext) {
        new Yq.MY3jR(null, 1, 0 == true ? 1 : 0).dUI84(Yq.MY3jR.AAnYcst.BODY);
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        File cacheDir = appContext.getCacheDir();
        Intrinsics.checkNotNullExpressionValue(cacheDir, "appContext.cacheDir");
        builder.cache(new Cache(cacheDir, 10485760L));
        TimeUnit timeUnit = TimeUnit.SECONDS;
        builder.connectTimeout(15L, timeUnit);
        builder.writeTimeout(15L, timeUnit);
        builder.readTimeout(15L, timeUnit);
        builder.retryOnConnectionFailure(true);
        return builder.build();
    }

    public final void initialize(Context base) {
        Intrinsics.checkNotNullParameter(base, "base");
        provideDao(base);
    }

    public final ServiceAPI provideApiService(EY5bX retrofit) {
        Intrinsics.checkNotNullParameter(retrofit, "retrofit");
        Object objAXYSYCVY = retrofit.aXYSYCVY(ServiceAPI.class);
        Intrinsics.checkNotNullExpressionValue(objAXYSYCVY, "retrofit.create(ServiceAPI::class.java)");
        return (ServiceAPI) objAXYSYCVY;
    }

    public final AnumatiTransactionsDao provideDao(@ApplicationContext Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return provideRoomDb(appContext).anumatiTransactionDao();
    }

    public final AnumatiDatabase provideRoomDb(@ApplicationContext Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return (AnumatiDatabase) H8UuVVi.eszJ2B0a(appContext, AnumatiDatabase.class, "AnumatiDatabase.db").zDWsfFRp();
    }

    public final EY5bX retrofitBuilder(Application androidApplication) {
        Intrinsics.checkNotNullParameter(androidApplication, "androidApplication");
        EY5bX eY5bXIvfTYNl = new EY5bX.AAnYcst().eLbhX59K(PerfiosUtil.getAnumatiEnvironementURL(PerfiosSDK.getEnv().toString())).aXYSYCVY(tu.MY3jR.dUI84(new GsonBuilder().setLenient().create())).dUI84(retrofitHttpClient(androidApplication)).ivfTYNl();
        Intrinsics.checkNotNullExpressionValue(eY5bXIvfTYNl, "Builder()\n            .b…on))\n            .build()");
        return eY5bXIvfTYNl;
    }
}
