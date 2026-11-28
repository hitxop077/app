package net.one97.storefront.view.viewmodel;

import androidx.lifecycle.EY5bX;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.RkdvoZ;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class SingleEventLiveData<T> extends EY5bX {
    private final AtomicBoolean mPending = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$observe$0(RNKsLmd rNKsLmd, Object obj) {
        if (this.mPending.compareAndSet(true, false)) {
            rNKsLmd.onChanged(obj);
        }
    }

    @Override // androidx.lifecycle.ZKBAd
    public void observe(RkdvoZ rkdvoZ, final RNKsLmd rNKsLmd) {
        super.observe(rkdvoZ, new RNKsLmd() { // from class: net.one97.storefront.view.viewmodel.GU39Hcg
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                this.njNibPNp.lambda$observe$0(rNKsLmd, obj);
            }
        });
    }

    @Override // androidx.lifecycle.AfGFIA, androidx.lifecycle.ZKBAd
    public void setValue(T t10) {
        this.mPending.set(true);
        super.setValue(t10);
    }
}
