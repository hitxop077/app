package androidx.lifecycle;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class ZTkvew3 {
    public static final giothpj5.MY3jR.RFQ3AA8 aXYSYCVY;
    public static final giothpj5.MY3jR.RFQ3AA8 eLbhX59K;
    public static final giothpj5.MY3jR.RFQ3AA8 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements giothpj5.MY3jR.RFQ3AA8 {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements giothpj5.MY3jR.RFQ3AA8 {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements KpPYc30.RFQ3AA8 {
        @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
        public Q5YIo create(KClass modelClass, giothpj5.MY3jR extras) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(extras, "extras");
            return new SavedStateHandlesVM();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements giothpj5.MY3jR.RFQ3AA8 {
    }

    static {
        giothpj5.MY3jR.C1383MY3jR c1383MY3jR = giothpj5.MY3jR.aXYSYCVY;
        eszJ2B0a = new AAnYcst();
        aXYSYCVY = new RFQ3AA8();
        eLbhX59K = new LNd998w();
    }

    public static final FsJiNjAN aXYSYCVY(sw8h7mi.JQAVH jqavh, VaiTyLF vaiTyLF, String str, Bundle bundle) {
        AL02fFI aL02fFIZDWsfFRp = zDWsfFRp(jqavh);
        SavedStateHandlesVM savedStateHandlesVMIvfTYNl = ivfTYNl(vaiTyLF);
        FsJiNjAN fsJiNjAN = (FsJiNjAN) savedStateHandlesVMIvfTYNl.getHandles().get(str);
        if (fsJiNjAN != null) {
            return fsJiNjAN;
        }
        FsJiNjAN fsJiNjANEszJ2B0a = FsJiNjAN.eLbhX59K.eszJ2B0a(aL02fFIZDWsfFRp.eLbhX59K(str), bundle);
        savedStateHandlesVMIvfTYNl.getHandles().put(str, fsJiNjANEszJ2B0a);
        return fsJiNjANEszJ2B0a;
    }

    public static final void eLbhX59K(sw8h7mi.JQAVH jqavh) {
        Intrinsics.checkNotNullParameter(jqavh, "<this>");
        VI3TfJlk.AAnYcst aAnYcstAXYSYCVY = jqavh.getLifecycle().aXYSYCVY();
        if (aAnYcstAXYSYCVY != VI3TfJlk.AAnYcst.INITIALIZED && aAnYcstAXYSYCVY != VI3TfJlk.AAnYcst.CREATED) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (jqavh.getSavedStateRegistry().aXYSYCVY("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
            AL02fFI aL02fFI = new AL02fFI(jqavh.getSavedStateRegistry(), (VaiTyLF) jqavh);
            jqavh.getSavedStateRegistry().eLbhX59K("androidx.lifecycle.internal.SavedStateHandlesProvider", aL02fFI);
            jqavh.getLifecycle().eszJ2B0a(new Kuh1mAB7(aL02fFI));
        }
    }

    public static final FsJiNjAN eszJ2B0a(giothpj5.MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, "<this>");
        sw8h7mi.JQAVH jqavh = (sw8h7mi.JQAVH) mY3jR.eszJ2B0a(eszJ2B0a);
        if (jqavh == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        VaiTyLF vaiTyLF = (VaiTyLF) mY3jR.eszJ2B0a(aXYSYCVY);
        if (vaiTyLF == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) mY3jR.eszJ2B0a(eLbhX59K);
        String str = (String) mY3jR.eszJ2B0a(KpPYc30.eLbhX59K);
        if (str != null) {
            return aXYSYCVY(jqavh, vaiTyLF, str, bundle);
        }
        throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
    }

    public static final SavedStateHandlesVM ivfTYNl(VaiTyLF vaiTyLF) {
        Intrinsics.checkNotNullParameter(vaiTyLF, "<this>");
        return (SavedStateHandlesVM) KpPYc30.AAnYcst.zDWsfFRp(KpPYc30.aXYSYCVY, vaiTyLF, new MY3jR(), null, 4, null).eLbhX59K("androidx.lifecycle.internal.SavedStateHandlesVM", Reflection.getOrCreateKotlinClass(SavedStateHandlesVM.class));
    }

    public static final AL02fFI zDWsfFRp(sw8h7mi.JQAVH jqavh) {
        Intrinsics.checkNotNullParameter(jqavh, "<this>");
        sw8h7mi.W7Cnq5.AAnYcst aAnYcstAXYSYCVY = jqavh.getSavedStateRegistry().aXYSYCVY("androidx.lifecycle.internal.SavedStateHandlesProvider");
        AL02fFI aL02fFI = aAnYcstAXYSYCVY instanceof AL02fFI ? (AL02fFI) aAnYcstAXYSYCVY : null;
        if (aL02fFI != null) {
            return aL02fFI;
        }
        throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
    }
}
