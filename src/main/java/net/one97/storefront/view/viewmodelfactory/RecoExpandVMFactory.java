package net.one97.storefront.view.viewmodelfactory;

import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.RecoExpandHelper;
import net.one97.storefront.view.viewmodel.RecoExpandVM;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0007*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\f¨\u0006\r"}, d2 = {"Lnet/one97/storefront/view/viewmodelfactory/RecoExpandVMFactory;", "Landroidx/lifecycle/KpPYc30$LNd998w;", "Lnet/one97/storefront/utils/RecoExpandHelper;", "recoExpandHelper", "<init>", "(Lnet/one97/storefront/utils/RecoExpandHelper;)V", "Landroidx/lifecycle/Q5YIo;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/Q5YIo;", "Lnet/one97/storefront/utils/RecoExpandHelper;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecoExpandVMFactory extends KpPYc30.LNd998w {
    public static final int $stable = 8;
    private final RecoExpandHelper recoExpandHelper;

    public RecoExpandVMFactory(RecoExpandHelper recoExpandHelper) {
        Intrinsics.checkNotNullParameter(recoExpandHelper, "recoExpandHelper");
        this.recoExpandHelper = recoExpandHelper;
    }

    @Override // androidx.lifecycle.KpPYc30.LNd998w, androidx.lifecycle.KpPYc30.RFQ3AA8
    public <T extends Q5YIo> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new RecoExpandVM(this.recoExpandHelper);
    }
}
