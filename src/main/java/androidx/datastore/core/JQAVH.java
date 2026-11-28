package androidx.datastore.core;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class JQAVH {
    public static final JQAVH eszJ2B0a = new JQAVH();

    public final HicDZW eszJ2B0a(GMtmhHQ storage, o13po.AAnYcst aAnYcst, List migrations, QLaNltKD scope) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        Intrinsics.checkNotNullParameter(migrations, "migrations");
        Intrinsics.checkNotNullParameter(scope, "scope");
        N1vNRFSd mY3jR = aAnYcst;
        if (aAnYcst == null) {
            mY3jR = new o13po.MY3jR();
        }
        return new Lx1jI(storage, CollectionsKt.listOf(GU39Hcg.eszJ2B0a.aXYSYCVY(migrations)), mY3jR, scope);
    }
}
