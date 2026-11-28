package com.paytm.sprint.sdk.sdui.dependencies;

import com.paytm.sprint.sdk.sdui.engine.LayoutComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000bJ\u001e\u0010\f\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\bH¦@¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH&¨\u0006\u0011"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/dependencies/ComponentCacheService;", "", "initialize", "", "maxSize", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", CJRConstants.KEY_ACTION_GET, "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "hash", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "put", "component", "(Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateHash", "jsonString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ComponentCacheService {
    String generateHash(String jsonString);

    Object get(String str, Continuation<? super LayoutComponent> continuation);

    Object initialize(int i10, Continuation<? super Unit> continuation);

    Object put(String str, LayoutComponent layoutComponent, Continuation<? super Unit> continuation);
}
