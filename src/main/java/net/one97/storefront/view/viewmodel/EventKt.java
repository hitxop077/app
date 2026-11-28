package net.one97.storefront.view.viewmodel;

import androidx.lifecycle.TPlO3;
import androidx.lifecycle.ZKBAd;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.GAUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a.\u0010\u0004\u001a\u0013\u0012\u000f\u0012\r\u0012\t\u0012\u00078\u0000¢\u0006\u0002\b\u00030\u00020\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"T", "Landroidx/lifecycle/ZKBAd;", "Lnet/one97/storefront/view/viewmodel/Event;", "Lkotlin/jvm/JvmSuppressWildcards;", GAUtil.EVENT, "(Landroidx/lifecycle/ZKBAd;)Landroidx/lifecycle/ZKBAd;", "storefront_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class EventKt {
    public static final <T> ZKBAd event(ZKBAd zKBAd) {
        Intrinsics.checkNotNullParameter(zKBAd, "<this>");
        return TPlO3.aXYSYCVY(zKBAd, new Function1() { // from class: net.one97.storefront.view.viewmodel.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EventKt.event$lambda$0(obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Event event$lambda$0(Object obj) {
        return new Event(obj);
    }
}
