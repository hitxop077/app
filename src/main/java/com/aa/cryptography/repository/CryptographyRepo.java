package com.aa.cryptography.repository;

import com.aa.cryptography.FiRequestIP;
import com.aa.service_api.ServiceAPI;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JI\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0007\u001a\u00020\u00062&\u0010\u000b\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t0\bj\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t`\nH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJI\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0010\u001a\u00020\t2&\u0010\u000b\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t0\bj\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t`\nH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0014"}, d2 = {"Lcom/aa/cryptography/repository/CryptographyRepo;", "", "Lcom/aa/service_api/ServiceAPI;", "serviceAPI", "<init>", "(Lcom/aa/service_api/ServiceAPI;)V", "Lcom/aa/cryptography/FiRequestIP;", "fiRequestIP", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "headers", "Lretrofit2/ZKBAd;", "Lokhttp3/ResponseBody;", "fiRequest", "(Lcom/aa/cryptography/FiRequestIP;Ljava/util/HashMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "session", "fiFetch", "(Ljava/lang/String;Ljava/util/HashMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/aa/service_api/ServiceAPI;", "AAClients_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CryptographyRepo {
    private final ServiceAPI serviceAPI;

    public CryptographyRepo(ServiceAPI serviceAPI) {
        Intrinsics.checkNotNullParameter(serviceAPI, "serviceAPI");
        this.serviceAPI = serviceAPI;
    }

    public final Object fiFetch(String str, HashMap<String, String> map, Continuation<? super ZKBAd<ResponseBody>> continuation) {
        return this.serviceAPI.fiFetch(str, map, continuation);
    }

    public final Object fiRequest(FiRequestIP fiRequestIP, HashMap<String, String> map, Continuation<? super ZKBAd<ResponseBody>> continuation) {
        return this.serviceAPI.fiRequest(fiRequestIP, map, continuation);
    }
}
