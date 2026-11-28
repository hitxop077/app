package kotlin.test.junit;

import kotlin.Metadata;
import kotlin.test.Asserter;
import kotlin.test.AsserterContributor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lkotlin/test/junit/JUnitContributor;", "Lkotlin/test/AsserterContributor;", "()V", "hasJUnitInClassPath", "", "contribute", "Lkotlin/test/Asserter;", "kotlin-test-junit"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class JUnitContributor implements AsserterContributor {
    private final boolean hasJUnitInClassPath = true;

    @Override // kotlin.test.AsserterContributor
    public Asserter contribute() {
        if (this.hasJUnitInClassPath) {
            return JUnitAsserter.INSTANCE;
        }
        return null;
    }
}
