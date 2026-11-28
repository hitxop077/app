package giothpj5;

import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import java.util.Arrays;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst implements KpPYc30.RFQ3AA8 {
    public final XbU7b[] aXYSYCVY;

    public AAnYcst(XbU7b... initializers) {
        Intrinsics.checkNotNullParameter(initializers, "initializers");
        this.aXYSYCVY = initializers;
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public Q5YIo create(Class modelClass, MY3jR extras) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        bwv65fs.GU39Hcg gU39Hcg = bwv65fs.GU39Hcg.eszJ2B0a;
        KClass kotlinClass = JvmClassMappingKt.getKotlinClass(modelClass);
        XbU7b[] xbU7bArr = this.aXYSYCVY;
        return gU39Hcg.aXYSYCVY(kotlinClass, extras, (XbU7b[]) Arrays.copyOf(xbU7bArr, xbU7bArr.length));
    }
}
