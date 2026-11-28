package M5;

import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class HicDZW implements Function2 {
    public final /* synthetic */ kotlinx.coroutines.VI3TfJlk njNibPNp;

    public HicDZW(kotlinx.coroutines.VI3TfJlk vI3TfJlk) {
        this.njNibPNp = vI3TfJlk;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.getClass();
        String hint = (String) obj2;
        Intrinsics.checkNotNullParameter(hint, "hint");
        if (this.njNibPNp.isActive()) {
            if (StringsKt.isBlank(hint)) {
                hint = null;
            }
            kotlinx.coroutines.VI3TfJlk vI3TfJlk = this.njNibPNp;
            Result.Companion companion = Result.INSTANCE;
            vI3TfJlk.resumeWith(Result.m429constructorimpl(TuplesKt.to(bool, hint)));
        }
        return Unit.INSTANCE;
    }
}
