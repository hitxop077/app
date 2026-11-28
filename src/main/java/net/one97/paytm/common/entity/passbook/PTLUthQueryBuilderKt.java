package net.one97.paytm.common.entity.passbook;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a%\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0006"}, d2 = {"buildPTLUthQueryBuilder", "Lnet/one97/paytm/common/entity/passbook/PTLUthQueryBuilder$Builder;", "func", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "android-module-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class PTLUthQueryBuilderKt {
    public static final PTLUthQueryBuilder.Builder buildPTLUthQueryBuilder(Function1<? super PTLUthQueryBuilder.Builder, Unit> func) {
        Intrinsics.checkNotNullParameter(func, "func");
        PTLUthQueryBuilder.Builder builder = new PTLUthQueryBuilder.Builder();
        func.invoke(builder);
        return builder;
    }
}
