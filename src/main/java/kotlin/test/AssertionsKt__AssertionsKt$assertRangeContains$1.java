package kotlin.test;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "R", "V", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
public final class AssertionsKt__AssertionsKt$assertRangeContains$1 extends Lambda implements Function0<String> {
    final /* synthetic */ String $message;
    final /* synthetic */ R $range;
    final /* synthetic */ V $value;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AssertionsKt__AssertionsKt$assertRangeContains$1(String str, R r10, V v10) {
        super(0);
        this.$message = str;
        this.$range = r10;
        this.$value = v10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return UtilsKt.messagePrefix(this.$message) + "Expected the range <" + this.$range + "> to contain the value <" + this.$value + ">.";
    }
}
