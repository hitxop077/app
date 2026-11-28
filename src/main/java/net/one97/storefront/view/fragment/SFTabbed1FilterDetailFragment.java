package net.one97.storefront.view.fragment;

import kotlin.Metadata;
import net.one97.storefront.listeners.IOnTabbed1FilterClickListener;
import net.one97.storefront.modal.grid.CJRFilterItem;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\u000b\u0010\fR$\u0010\r\u001a\u0004\u0018\u00010\u00048\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\b¨\u0006\u0012"}, d2 = {"Lnet/one97/storefront/view/fragment/SFTabbed1FilterDetailFragment;", "Lsd/HicDZW;", "<init>", "()V", "Lnet/one97/storefront/listeners/IOnTabbed1FilterClickListener;", "filterChildClickListener", "", "setOnFilterChildClickListener", "(Lnet/one97/storefront/listeners/IOnTabbed1FilterClickListener;)V", "Lnet/one97/storefront/modal/grid/CJRFilterItem;", "cjrFilterItem", "onClear", "(Lnet/one97/storefront/modal/grid/CJRFilterItem;)V", "mOnFilterChildClickListener", "Lnet/one97/storefront/listeners/IOnTabbed1FilterClickListener;", "getMOnFilterChildClickListener", "()Lnet/one97/storefront/listeners/IOnTabbed1FilterClickListener;", "setMOnFilterChildClickListener", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class SFTabbed1FilterDetailFragment extends p562sd.HicDZW {
    public static final int $stable = 8;
    private IOnTabbed1FilterClickListener mOnFilterChildClickListener;

    public final IOnTabbed1FilterClickListener getMOnFilterChildClickListener() {
        return this.mOnFilterChildClickListener;
    }

    public abstract void onClear(CJRFilterItem cjrFilterItem);

    public final void setMOnFilterChildClickListener(IOnTabbed1FilterClickListener iOnTabbed1FilterClickListener) {
        this.mOnFilterChildClickListener = iOnTabbed1FilterClickListener;
    }

    public final void setOnFilterChildClickListener(IOnTabbed1FilterClickListener filterChildClickListener) {
        this.mOnFilterChildClickListener = filterChildClickListener;
    }
}
