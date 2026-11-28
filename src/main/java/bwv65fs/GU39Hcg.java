package bwv65fs;

import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.SFMiYa;
import androidx.lifecycle.VaiTyLF;
import java.util.Arrays;
import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GU39Hcg {
    public static final GU39Hcg eszJ2B0a = new GU39Hcg();

    public final Q5YIo aXYSYCVY(KClass modelClass, giothpj5.MY3jR extras, giothpj5.XbU7b... initializers) {
        Q5YIo q5YIo;
        giothpj5.XbU7b xbU7b;
        Function1 function1AXYSYCVY;
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        Intrinsics.checkNotNullParameter(initializers, "initializers");
        int length = initializers.length;
        int i10 = 0;
        while (true) {
            q5YIo = null;
            if (i10 >= length) {
                xbU7b = null;
                break;
            }
            xbU7b = initializers[i10];
            if (Intrinsics.areEqual(xbU7b.eszJ2B0a(), modelClass)) {
                break;
            }
            i10++;
        }
        if (xbU7b != null && (function1AXYSYCVY = xbU7b.aXYSYCVY()) != null) {
            q5YIo = (Q5YIo) function1AXYSYCVY.invoke(extras);
        }
        if (q5YIo != null) {
            return q5YIo;
        }
        throw new IllegalArgumentException(("No initializer set for given class " + MY3jR.eszJ2B0a(modelClass)).toString());
    }

    public final giothpj5.MY3jR eLbhX59K(VaiTyLF owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        return owner instanceof SFMiYa ? ((SFMiYa) owner).getDefaultViewModelCreationExtras() : giothpj5.MY3jR.AAnYcst.eLbhX59K;
    }

    public final KpPYc30.RFQ3AA8 eszJ2B0a(Collection initializers) {
        Intrinsics.checkNotNullParameter(initializers, "initializers");
        giothpj5.XbU7b[] xbU7bArr = (giothpj5.XbU7b[]) initializers.toArray(new giothpj5.XbU7b[0]);
        return new giothpj5.AAnYcst((giothpj5.XbU7b[]) Arrays.copyOf(xbU7bArr, xbU7bArr.length));
    }

    public final String ivfTYNl(KClass modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        String strEszJ2B0a = MY3jR.eszJ2B0a(modelClass);
        if (strEszJ2B0a == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return "androidx.lifecycle.ViewModelProvider.DefaultKey:" + strEszJ2B0a;
    }

    public final Q5YIo osx7Pl0E() {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }

    public final KpPYc30.RFQ3AA8 zDWsfFRp(VaiTyLF owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        return owner instanceof SFMiYa ? ((SFMiYa) owner).getDefaultViewModelProviderFactory() : LNd998w.aXYSYCVY;
    }
}
