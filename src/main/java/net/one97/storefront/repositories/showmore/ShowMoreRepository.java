package net.one97.storefront.repositories.showmore;

import android.content.Context;
import androidx.lifecycle.ZKBAd;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ$\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b2\u0006\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ$\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b2\u0006\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012¨\u0006\u0013"}, d2 = {"Lnet/one97/storefront/repositories/showmore/ShowMoreRepository;", "Lnet/one97/storefront/repositories/showmore/IShowMoreRepository;", "Landroid/content/Context;", "context", "Lnet/one97/storefront/repositories/showmore/IShowMoreDataSource;", "cacheDataSource", "networkDataSource", "<init>", "(Landroid/content/Context;Lnet/one97/storefront/repositories/showmore/IShowMoreDataSource;Lnet/one97/storefront/repositories/showmore/IShowMoreDataSource;)V", "", "url", "Landroidx/lifecycle/ZKBAd;", "Lnet/one97/storefront/network/Resource;", "Lnet/one97/storefront/view/viewmodel/HomeResponse;", "getShowMoreCacheResponse", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getShowMoreNetworkResponse", "Landroid/content/Context;", "Lnet/one97/storefront/repositories/showmore/IShowMoreDataSource;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShowMoreRepository implements IShowMoreRepository {
    public static final int $stable = 8;
    private final IShowMoreDataSource cacheDataSource;
    private final Context context;
    private final IShowMoreDataSource networkDataSource;

    public ShowMoreRepository(Context context, IShowMoreDataSource cacheDataSource, IShowMoreDataSource networkDataSource) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cacheDataSource, "cacheDataSource");
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        this.context = context;
        this.cacheDataSource = cacheDataSource;
        this.networkDataSource = networkDataSource;
    }

    @Override // net.one97.storefront.repositories.showmore.IShowMoreRepository
    public Object getShowMoreCacheResponse(String str, Continuation<? super ZKBAd> continuation) {
        return this.cacheDataSource.getHomeResponse(str, continuation);
    }

    @Override // net.one97.storefront.repositories.showmore.IShowMoreRepository
    public Object getShowMoreNetworkResponse(String str, Continuation<? super ZKBAd> continuation) {
        return this.networkDataSource.getHomeResponse(str, continuation);
    }
}
