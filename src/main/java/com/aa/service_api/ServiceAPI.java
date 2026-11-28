package com.aa.service_api;

import com.aa.cryptography.FiRequestIP;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import okhttp3.ResponseBody;
import retrofit2.ZKBAd;
import uu.JQAVH;
import uu.Lx1jI;
import uu.MY3jR;
import uu.O5Z56VT6;
import uu.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J;\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u0016\b\u0001\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H§@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ=\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0016\b\u0001\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H§@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lcom/aa/service_api/ServiceAPI;", "", "Lcom/aa/cryptography/FiRequestIP;", "fiRequestIP", "Ljava/util/HashMap;", "", "headers", "Lretrofit2/ZKBAd;", "Lokhttp3/ResponseBody;", "fiRequest", "(Lcom/aa/cryptography/FiRequestIP;Ljava/util/HashMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sessionId", "fiFetch", "(Ljava/lang/String;Ljava/util/HashMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AAClients_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface ServiceAPI {
    @U080F("/aa/api/client/FI/fetch/{sessionId}")
    @Lx1jI({"Accept: application/json"})
    Object fiFetch(@O5Z56VT6("sessionId") String str, @JQAVH HashMap<String, String> map, Continuation<? super ZKBAd<ResponseBody>> continuation);

    @U080F("/aa/api/client/FI/request")
    @Lx1jI({"Accept: application/json"})
    Object fiRequest(@MY3jR FiRequestIP fiRequestIP, @JQAVH HashMap<String, String> map, Continuation<? super ZKBAd<ResponseBody>> continuation);
}
