package androidx.datastore.preferences.core;

import androidx.datastore.core.GMtmhHQ;
import androidx.datastore.core.U080F;
import java.io.File;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd {
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        final /* synthetic */ Function0<File> $produceFile;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(Function0<? extends File> function0) {
            super(0);
            this.$produceFile = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final File invoke() {
            File fileInvoke = this.$produceFile.invoke();
            if (Intrinsics.areEqual(FilesKt.getExtension(fileInvoke), "preferences_pb")) {
                File absoluteFile = fileInvoke.getAbsoluteFile();
                Intrinsics.checkNotNullExpressionValue(absoluteFile, "file.absoluteFile");
                return absoluteFile;
            }
            throw new IllegalStateException(("File extension for file: " + fileInvoke + " does not match required extension for Preferences file: preferences_pb").toString());
        }
    }

    public static /* synthetic */ androidx.datastore.core.HicDZW eLbhX59K(N1vNRFSd n1vNRFSd, o13po.AAnYcst aAnYcst, List list, QLaNltKD qLaNltKD, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aAnYcst = null;
        }
        if ((i10 & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((i10 & 4) != 0) {
            qLaNltKD = YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY().plus(S104V.aXYSYCVY(null, 1, null)));
        }
        return n1vNRFSd.aXYSYCVY(aAnYcst, list, qLaNltKD, function0);
    }

    public final androidx.datastore.core.HicDZW aXYSYCVY(o13po.AAnYcst aAnYcst, List migrations, QLaNltKD scope, Function0 produceFile) {
        Intrinsics.checkNotNullParameter(migrations, "migrations");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(produceFile, "produceFile");
        return new LNd998w(eszJ2B0a(new U080F(GU39Hcg.eszJ2B0a, null, new MY3jR(produceFile), 2, null), aAnYcst, migrations, scope));
    }

    public final androidx.datastore.core.HicDZW eszJ2B0a(GMtmhHQ storage, o13po.AAnYcst aAnYcst, List migrations, QLaNltKD scope) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        Intrinsics.checkNotNullParameter(migrations, "migrations");
        Intrinsics.checkNotNullParameter(scope, "scope");
        return new LNd998w(androidx.datastore.core.JQAVH.eszJ2B0a.eszJ2B0a(storage, aAnYcst, migrations, scope));
    }
}
