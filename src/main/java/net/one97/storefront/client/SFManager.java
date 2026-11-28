package net.one97.storefront.client;

import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.VaiTyLF;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import net.one97.storefront.client.internal.SFViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lnet/one97/storefront/client/SFManager;", "", "<init>", "()V", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFManager {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ%\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\r¨\u0006\u000e"}, d2 = {"Lnet/one97/storefront/client/SFManager$Companion;", "", "<init>", "()V", "Landroidx/lifecycle/VaiTyLF;", "viewModelStoreOwner", "Lnet/one97/storefront/client/SFContainerModel;", "sfInitiateModel", "Lnet/one97/storefront/client/SFContainer;", "getInstance", "(Landroidx/lifecycle/VaiTyLF;Lnet/one97/storefront/client/SFContainerModel;)Lnet/one97/storefront/client/SFContainer;", "", "isMultiContainerRequired", "(Landroidx/lifecycle/VaiTyLF;Lnet/one97/storefront/client/SFContainerModel;Z)Lnet/one97/storefront/client/SFContainer;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SFContainer getInstance(VaiTyLF viewModelStoreOwner, final SFContainerModel sfInitiateModel) {
            Intrinsics.checkNotNullParameter(viewModelStoreOwner, "viewModelStoreOwner");
            Intrinsics.checkNotNullParameter(sfInitiateModel, "sfInitiateModel");
            return ((SFViewModel) new KpPYc30(viewModelStoreOwner, new KpPYc30.RFQ3AA8() { // from class: net.one97.storefront.client.SFManager$Companion$getInstance$1
                @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
                public /* bridge */ /* synthetic */ Q5YIo create(Class cls, giothpj5.MY3jR mY3jR) {
                    return super.create(cls, mY3jR);
                }

                @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
                public /* bridge */ /* synthetic */ Q5YIo create(KClass kClass, giothpj5.MY3jR mY3jR) {
                    return super.create(kClass, mY3jR);
                }

                @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
                public <T extends Q5YIo> T create(Class<T> modelClass) {
                    Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                    return new SFViewModel(sfInitiateModel);
                }
            }).eszJ2B0a(SFViewModel.class)).getSfManager();
        }

        private Companion() {
        }

        public final SFContainer getInstance(VaiTyLF viewModelStoreOwner, SFContainerModel sfInitiateModel, boolean isMultiContainerRequired) {
            Intrinsics.checkNotNullParameter(viewModelStoreOwner, "viewModelStoreOwner");
            Intrinsics.checkNotNullParameter(sfInitiateModel, "sfInitiateModel");
            if (isMultiContainerRequired) {
                return new SFViewModel(sfInitiateModel).getSfManager();
            }
            return getInstance(viewModelStoreOwner, sfInitiateModel);
        }
    }
}
