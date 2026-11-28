package net.one97.storefront.client.internal;

import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.Q5YIo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.client.SFContainer;
import net.one97.storefront.client.SFContainerModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lnet/one97/storefront/client/internal/SFViewModel;", "Landroidx/lifecycle/Q5YIo;", "Lnet/one97/storefront/client/SFContainerModel;", "sfInitiateModel", "<init>", "(Lnet/one97/storefront/client/SFContainerModel;)V", "Lnet/one97/storefront/client/SFContainer;", "getStorefrontManager", "()Lnet/one97/storefront/client/SFContainer;", "sfManager", "Lnet/one97/storefront/client/SFContainer;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFViewModel extends Q5YIo {
    public static final int $stable = 8;
    private final SFContainer sfManager;

    public SFViewModel(SFContainerModel sfInitiateModel) {
        Intrinsics.checkNotNullParameter(sfInitiateModel, "sfInitiateModel");
        this.sfManager = new SFContainerImpl(sfInitiateModel, CuakH3s9.eszJ2B0a(this));
    }

    /* JADX INFO: renamed from: getStorefrontManager, reason: from getter */
    public final SFContainer getSfManager() {
        return this.sfManager;
    }
}
