package net.one97.storefront.utils;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import net.one97.storefront.constant.SFCacheOperation;
import net.one97.storefront.modal.SFCacheItem;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ>\u0010\u0002\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b2\u0018\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u000b\u0012\u0004\u0012\u00020\t0\rH¦@¢\u0006\u0002\u0010\u000fJ \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013H¦@¢\u0006\u0002\u0010\u0014J\u000e\u0010\u0015\u001a\u00020\tH¦@¢\u0006\u0002\u0010\u0016¨\u0006\u0017"}, d2 = {"Lnet/one97/storefront/utils/ISFCacheCrudOperations;", "", "updateItems", "", "operation", "Lnet/one97/storefront/constant/SFCacheOperation;", "sfCacheItem", "Lnet/one97/storefront/modal/SFCacheItem;", "(Lnet/one97/storefront/constant/SFCacheOperation;Lnet/one97/storefront/modal/SFCacheItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "items", "", "completionHandler", "Lkotlin/Function1;", "Lnet/one97/storefront/utils/SFCacheManager$SFCacheOperationResult;", "(Lnet/one97/storefront/constant/SFCacheOperation;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchItems", "Lnet/one97/storefront/modal/sfcommon/Item;", SFConstants.PAGE_ID, "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteAllItem", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ISFCacheCrudOperations {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ Object fetchItems$default(ISFCacheCrudOperations iSFCacheCrudOperations, String str, Continuation continuation, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchItems");
            }
            if ((i10 & 1) != 0) {
                str = null;
            }
            return iSFCacheCrudOperations.fetchItems(str, continuation);
        }
    }

    Object deleteAllItem(Continuation<? super Unit> continuation);

    Object fetchItems(String str, Continuation<? super List<? extends Item>> continuation);

    Object updateItems(SFCacheOperation sFCacheOperation, List<SFCacheItem> list, Function1<? super List<SFCacheManager.SFCacheOperationResult>, Unit> function1, Continuation<? super Unit> continuation);

    Object updateItems(SFCacheOperation sFCacheOperation, SFCacheItem sFCacheItem, Continuation<? super Boolean> continuation);
}
