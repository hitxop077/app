package net.one97.paytm.passbook.uthlisting.domain.usercase;

import com.google.gson.JsonObject;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.utility.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class Bv3FS {
    public final p325ki.MY3jR eszJ2B0a;

    public Bv3FS(p325ki.MY3jR repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.eszJ2B0a = repository;
    }

    public static /* synthetic */ Object aXYSYCVY(Bv3FS bv3FS, JsonObject jsonObject, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            jsonObject = null;
        }
        return bv3FS.eszJ2B0a(jsonObject, continuation);
    }

    public final Object eszJ2B0a(JsonObject jsonObject, Continuation continuation) {
        return this.eszJ2B0a.osx7Pl0E(jsonObject, GTMLoader.eszJ2B0a.dSqtT(), continuation);
    }
}
