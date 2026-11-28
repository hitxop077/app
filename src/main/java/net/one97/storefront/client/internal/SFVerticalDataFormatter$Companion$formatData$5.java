package net.one97.storefront.client.internal;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public /* synthetic */ class SFVerticalDataFormatter$Companion$formatData$5 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public SFVerticalDataFormatter$Companion$formatData$5(Object obj) {
        super(1, obj, Item.class, "setItemSubtitle", "setItemSubtitle(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String str) {
        ((Item) this.receiver).setItemSubtitle(str);
    }
}
