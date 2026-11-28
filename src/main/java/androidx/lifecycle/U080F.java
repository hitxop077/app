package androidx.lifecycle;

import android.os.Bundle;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class U080F {
    public static final U080F eszJ2B0a = new U080F();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class AAnYcst implements XR9Xco {
        public final /* synthetic */ VI3TfJlk njNibPNp;
        public final /* synthetic */ sw8h7mi.W7Cnq5 vo5p9AUA;

        public AAnYcst(VI3TfJlk vI3TfJlk, sw8h7mi.W7Cnq5 w7Cnq5) {
            this.njNibPNp = vI3TfJlk;
            this.vo5p9AUA = w7Cnq5;
        }

        @Override // androidx.lifecycle.XR9Xco
        public void onStateChanged(RkdvoZ source, VI3TfJlk.MY3jR event) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(event, "event");
            if (event == VI3TfJlk.MY3jR.ON_START) {
                this.njNibPNp.zDWsfFRp(this);
                this.vo5p9AUA.zDWsfFRp(MY3jR.class);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class MY3jR implements sw8h7mi.W7Cnq5.MY3jR {
        @Override // sw8h7mi.W7Cnq5.MY3jR
        public void eszJ2B0a(sw8h7mi.JQAVH owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            if (!(owner instanceof VaiTyLF)) {
                throw new IllegalStateException(("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner. Received owner: " + owner).toString());
            }
            PNhZ1c viewModelStore = ((VaiTyLF) owner).getViewModelStore();
            sw8h7mi.W7Cnq5 savedStateRegistry = owner.getSavedStateRegistry();
            Iterator it2 = viewModelStore.eLbhX59K().iterator();
            while (it2.hasNext()) {
                Q5YIo q5YIoAXYSYCVY = viewModelStore.aXYSYCVY((String) it2.next());
                if (q5YIoAXYSYCVY != null) {
                    U080F.eszJ2B0a(q5YIoAXYSYCVY, savedStateRegistry, owner.getLifecycle());
                }
            }
            if (viewModelStore.eLbhX59K().isEmpty()) {
                return;
            }
            savedStateRegistry.zDWsfFRp(MY3jR.class);
        }
    }

    public static final ECK8f aXYSYCVY(sw8h7mi.W7Cnq5 registry, VI3TfJlk lifecycle, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNull(str);
        ECK8f eCK8f = new ECK8f(str, FsJiNjAN.eLbhX59K.eszJ2B0a(registry.eszJ2B0a(str), bundle));
        eCK8f.eszJ2B0a(registry, lifecycle);
        eszJ2B0a.eLbhX59K(registry, lifecycle);
        return eCK8f;
    }

    public static final void eszJ2B0a(Q5YIo viewModel, sw8h7mi.W7Cnq5 registry, VI3TfJlk lifecycle) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        ECK8f eCK8f = (ECK8f) viewModel.getCloseable("androidx.lifecycle.savedstate.vm.tag");
        if (eCK8f == null || eCK8f.dUI84()) {
            return;
        }
        eCK8f.eszJ2B0a(registry, lifecycle);
        eszJ2B0a.eLbhX59K(registry, lifecycle);
    }

    public final void eLbhX59K(sw8h7mi.W7Cnq5 w7Cnq5, VI3TfJlk vI3TfJlk) {
        VI3TfJlk.AAnYcst aAnYcstAXYSYCVY = vI3TfJlk.aXYSYCVY();
        if (aAnYcstAXYSYCVY == VI3TfJlk.AAnYcst.INITIALIZED || aAnYcstAXYSYCVY.isAtLeast(VI3TfJlk.AAnYcst.STARTED)) {
            w7Cnq5.zDWsfFRp(MY3jR.class);
        } else {
            vI3TfJlk.eszJ2B0a(new AAnYcst(vI3TfJlk, w7Cnq5));
        }
    }
}
