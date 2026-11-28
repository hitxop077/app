package androidx.datastore.preferences;

import android.content.Context;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.properties.ReadOnlyProperty;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR {

    /* JADX INFO: renamed from: androidx.datastore.preferences.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0592MY3jR extends Lambda implements Function1 {
        public static final C0592MY3jR INSTANCE = new C0592MY3jR();

        public C0592MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final List<androidx.datastore.core.W7Cnq5> invoke(Context it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            return CollectionsKt.emptyList();
        }
    }

    public static /* synthetic */ ReadOnlyProperty aXYSYCVY(String str, o13po.AAnYcst aAnYcst, Function1 function1, QLaNltKD qLaNltKD, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            aAnYcst = null;
        }
        if ((i10 & 4) != 0) {
            function1 = C0592MY3jR.INSTANCE;
        }
        if ((i10 & 8) != 0) {
            qLaNltKD = YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY().plus(S104V.aXYSYCVY(null, 1, null)));
        }
        return eszJ2B0a(str, aAnYcst, function1, qLaNltKD);
    }

    public static final ReadOnlyProperty eszJ2B0a(String name, o13po.AAnYcst aAnYcst, Function1 produceMigrations, QLaNltKD scope) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(produceMigrations, "produceMigrations");
        Intrinsics.checkNotNullParameter(scope, "scope");
        return new RFQ3AA8(name, aAnYcst, produceMigrations, scope);
    }
}
