package net.one97.storefront.view.viewholder;

import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lnet/one97/storefront/view/viewholder/ViewAllClickListener;", "", "onClick", "", "fromChild", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ViewAllClickListener {

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void onClick$default(ViewAllClickListener viewAllClickListener, boolean z10, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onClick");
            }
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            viewAllClickListener.onClick(z10);
        }
    }

    void onClick(boolean fromChild);
}
