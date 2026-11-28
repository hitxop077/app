package net.one97.paytm.oauth.sprint.login.layout;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class VI3TfJlk extends IllegalStateException {
    public static final int $stable = 0;
    private final Gyx10a verdict;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VI3TfJlk(Gyx10a verdict) {
        super("Login layout rejected: " + verdict);
        Intrinsics.checkNotNullParameter(verdict, "verdict");
        this.verdict = verdict;
    }

    public final Gyx10a getVerdict() {
        return this.verdict;
    }
}
