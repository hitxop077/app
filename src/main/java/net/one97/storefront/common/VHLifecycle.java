package net.one97.storefront.common;

import androidx.lifecycle.RkdvoZ;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.ExcludeFromJacocoGeneratedReport;
import net.one97.storefront.utils.SmartArrayList;
import net.one97.storefront.view.viewholder.SFBaseViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.LifeCycleModelListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R*\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00168\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lnet/one97/storefront/common/VHLifecycle;", "", "Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;", "holder", "<init>", "(Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;)V", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "Landroidx/lifecycle/RkdvoZ;", "getLifecycleOwner", "(Lnet/one97/storefront/widgets/callback/CustomAction;)Landroidx/lifecycle/RkdvoZ;", "Lnet/one97/storefront/common/VHLifecycleEventObserver;", "observer", "", "addSFVHLifecycleObserver", "(Lnet/one97/storefront/common/VHLifecycleEventObserver;)V", "removeSFVHLifecycleObserver", "lifecycleOwner", "Landroidx/lifecycle/RkdvoZ;", "Lnet/one97/storefront/utils/SmartArrayList;", "vhObserverList", "Lnet/one97/storefront/utils/SmartArrayList;", "", "value", "isVHAttached", "Z", "()Z", "setVHAttached", "(Z)V", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VHLifecycle {
    public static final int $stable = 8;
    private boolean isVHAttached;
    private final RkdvoZ lifecycleOwner;
    private SmartArrayList<VHLifecycleEventObserver> vhObserverList;

    public VHLifecycle(SFBaseViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.vhObserverList = new SmartArrayList<>();
        this.lifecycleOwner = getLifecycleOwner(holder.getmCustomAction());
    }

    private final RkdvoZ getLifecycleOwner(CustomAction customAction) {
        LifeCycleModelListener lifeCycleOwnerListener;
        if (customAction == null || (lifeCycleOwnerListener = customAction.getLifeCycleOwnerListener()) == null) {
            return null;
        }
        return lifeCycleOwnerListener.getLifeCycleOwner();
    }

    @ExcludeFromJacocoGeneratedReport
    public final void addSFVHLifecycleObserver(VHLifecycleEventObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        RkdvoZ rkdvoZ = this.lifecycleOwner;
        if (rkdvoZ == null || !this.vhObserverList.add(observer)) {
            return;
        }
        observer.setLifecycleModel(this);
        rkdvoZ.getLifecycle().eszJ2B0a(observer);
    }

    /* JADX INFO: renamed from: isVHAttached, reason: from getter */
    public final boolean getIsVHAttached() {
        return this.isVHAttached;
    }

    @ExcludeFromJacocoGeneratedReport
    public final void removeSFVHLifecycleObserver(VHLifecycleEventObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        RkdvoZ rkdvoZ = this.lifecycleOwner;
        if (rkdvoZ == null || !this.vhObserverList.remove(observer)) {
            return;
        }
        rkdvoZ.getLifecycle().zDWsfFRp(observer);
    }

    public final void setVHAttached(boolean z10) {
        this.isVHAttached = z10;
        if (z10) {
            RkdvoZ rkdvoZ = this.lifecycleOwner;
            if (rkdvoZ != null) {
                Iterator<VHLifecycleEventObserver> it2 = this.vhObserverList.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    VHLifecycleEventObserver next = it2.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    next.onStateChanged(rkdvoZ, 3);
                }
                return;
            }
            return;
        }
        RkdvoZ rkdvoZ2 = this.lifecycleOwner;
        if (rkdvoZ2 != null) {
            Iterator<VHLifecycleEventObserver> it3 = this.vhObserverList.iterator();
            Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
            while (it3.hasNext()) {
                VHLifecycleEventObserver next2 = it3.next();
                Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                next2.onStateChanged(rkdvoZ2, 4);
            }
        }
    }
}
