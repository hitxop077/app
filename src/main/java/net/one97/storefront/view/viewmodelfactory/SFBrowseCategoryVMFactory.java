package net.one97.storefront.view.viewmodelfactory;

import android.app.Application;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.repositories.showmore.IShowMoreRepository;
import net.one97.storefront.utils.RecentsManager;
import net.one97.storefront.view.viewmodel.SFBrowseCategoryVM;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000e\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012¨\u0006\u0013"}, d2 = {"Lnet/one97/storefront/view/viewmodelfactory/SFBrowseCategoryVMFactory;", "Landroidx/lifecycle/KpPYc30$LNd998w;", "Lnet/one97/storefront/utils/RecentsManager;", "recentManager", "Lnet/one97/storefront/repositories/showmore/IShowMoreRepository;", "repository", "Landroid/app/Application;", "application", "<init>", "(Lnet/one97/storefront/utils/RecentsManager;Lnet/one97/storefront/repositories/showmore/IShowMoreRepository;Landroid/app/Application;)V", "Landroidx/lifecycle/Q5YIo;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/Q5YIo;", "Lnet/one97/storefront/utils/RecentsManager;", "Lnet/one97/storefront/repositories/showmore/IShowMoreRepository;", "Landroid/app/Application;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFBrowseCategoryVMFactory extends KpPYc30.LNd998w {
    public static final int $stable = 8;
    private final Application application;
    private final RecentsManager recentManager;
    private final IShowMoreRepository repository;

    public SFBrowseCategoryVMFactory(RecentsManager recentManager, IShowMoreRepository repository, Application application) {
        Intrinsics.checkNotNullParameter(recentManager, "recentManager");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(application, "application");
        this.recentManager = recentManager;
        this.repository = repository;
        this.application = application;
    }

    @Override // androidx.lifecycle.KpPYc30.LNd998w, androidx.lifecycle.KpPYc30.RFQ3AA8
    public <T extends Q5YIo> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new SFBrowseCategoryVM(this.recentManager, this.repository, this.application);
    }
}
