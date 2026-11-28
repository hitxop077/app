package net.one97.paytm.vipcashback.pps.injection.repo;

import androidx.lifecycle.ZKBAd;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.listeners.IVerticalCallbackListener;
import tggxc6x.FzJ.qYkcJkCHDCbfS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class N1vNRFSd implements LNd998w {
    public final LNd998w eszJ2B0a;

    public N1vNRFSd(LNd998w remoteDataSource) {
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        this.eszJ2B0a = remoteDataSource;
    }

    @Override // net.one97.paytm.vipcashback.pps.injection.repo.LNd998w
    public Object eLbhX59K(ConcurrentHashMap concurrentHashMap, IVerticalCallbackListener iVerticalCallbackListener, Continuation continuation) {
        return this.eszJ2B0a.eLbhX59K(concurrentHashMap, iVerticalCallbackListener, continuation);
    }

    @Override // net.one97.paytm.vipcashback.pps.injection.repo.LNd998w
    public ZKBAd eszJ2B0a(String str) {
        return this.eszJ2B0a.eszJ2B0a(str);
    }

    @Override // net.one97.paytm.vipcashback.pps.injection.repo.LNd998w
    public Object zDWsfFRp(String str, String str2, ConcurrentHashMap concurrentHashMap, IVerticalCallbackListener iVerticalCallbackListener, Continuation continuation) {
        return this.eszJ2B0a.zDWsfFRp(str, str2, concurrentHashMap, iVerticalCallbackListener, continuation);
    }

    @Override // net.one97.paytm.vipcashback.pps.injection.repo.LNd998w
    public ZKBAd aXYSYCVY(String str, String source, String screenName, ConcurrentHashMap mapOfTxnWithRequestId) {
        Intrinsics.checkNotNullParameter(str, qYkcJkCHDCbfS.IAzYqfQjLfGA);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(mapOfTxnWithRequestId, "mapOfTxnWithRequestId");
        return this.eszJ2B0a.aXYSYCVY(str, source, screenName, mapOfTxnWithRequestId);
    }
}
