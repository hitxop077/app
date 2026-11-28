package net.one97.paytm.nativesdk.Utils;

import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.RNKsLmd;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u0014*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u0014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\b\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0007H\u0017¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00018\u0000H\u0017¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000f\u0010\u0004J\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/SingleLiveEvent;", "T", "Landroidx/lifecycle/AfGFIA;", "<init>", "()V", "Landroidx/lifecycle/RkdvoZ;", "owner", "Landroidx/lifecycle/RNKsLmd;", "observer", "", "observe", "(Landroidx/lifecycle/RkdvoZ;Landroidx/lifecycle/RNKsLmd;)V", "t", "setValue", "(Ljava/lang/Object;)V", p497q7.SFMiYa.CST_CTA_CALL_ACTION, "data", "Ljava/util/concurrent/atomic/AtomicBoolean;", "pending", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SingleLiveEvent<T> extends AfGFIA {
    private final AtomicBoolean pending = new AtomicBoolean(false);
    public static final int $stable = 8;
    private static final String TAG = "SingleLiveEvent";

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observe$lambda$0(SingleLiveEvent singleLiveEvent, RNKsLmd rNKsLmd, Object obj) {
        if (singleLiveEvent.pending.compareAndSet(true, false)) {
            rNKsLmd.onChanged(obj);
        }
    }

    public final void call() {
        setValue(null);
    }

    @Override // androidx.lifecycle.ZKBAd
    public void observe(androidx.lifecycle.RkdvoZ owner, final RNKsLmd observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        hasActiveObservers();
        super.observe(owner, new RNKsLmd() { // from class: net.one97.paytm.nativesdk.Utils.NUIvmoc
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                SingleLiveEvent.observe$lambda$0(this.njNibPNp, observer, obj);
            }
        });
    }

    @Override // androidx.lifecycle.AfGFIA, androidx.lifecycle.ZKBAd
    public void setValue(T t10) {
        this.pending.set(true);
        super.setValue(t10);
    }

    public final void call(T data) {
        postValue(data);
    }
}
