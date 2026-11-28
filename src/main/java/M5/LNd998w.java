package M5;

import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class LNd998w implements Function2 {
    public final /* synthetic */ kotlinx.coroutines.VI3TfJlk njNibPNp;

    public LNd998w(kotlinx.coroutines.VI3TfJlk vI3TfJlk) {
        this.njNibPNp = vI3TfJlk;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.getClass();
        String pkgs = (String) obj2;
        Intrinsics.checkNotNullParameter(pkgs, "pkgs");
        String str = (String) CollectionsKt.firstOrNull(StringsKt.split$default((CharSequence) pkgs, new char[]{','}, false, 0, 6, (Object) null));
        if (str == null || StringsKt.isBlank(str)) {
            str = null;
        }
        if (this.njNibPNp.isActive()) {
            kotlinx.coroutines.VI3TfJlk vI3TfJlk = this.njNibPNp;
            Result.Companion companion = Result.INSTANCE;
            vI3TfJlk.resumeWith(Result.m429constructorimpl(TuplesKt.to(bool, str)));
        }
        return Unit.INSTANCE;
    }
}
