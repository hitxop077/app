package net.one97.storefront.utils;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public /* synthetic */ class SFSanitizationHelper$setupCopyOverImpl$1$funcSetItems$1 extends FunctionReferenceImpl implements Function1<List<Item>, Unit> {
    public SFSanitizationHelper$setupCopyOverImpl$1$funcSetItems$1(Object obj) {
        super(1, obj, View.class, "setItems", "setItems(Ljava/util/List;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<Item> list) {
        invoke2(list);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(List<Item> list) {
        ((View) this.receiver).setItems(list);
    }
}
