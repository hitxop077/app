package X3;

import W3.XbU7b;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.client.SFRVHybridAdapter;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR extends SFRVHybridAdapter {
    public final XbU7b njNibPNp;
    public static final C0230MY3jR vo5p9AUA = new C0230MY3jR(null);
    public static final int gmzPK = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends RecyclerView.GMtmhHQ {
        public AAnYcst(View view) {
            super(view);
        }
    }

    /* JADX INFO: renamed from: X3.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0230MY3jR {
        public /* synthetic */ C0230MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0230MY3jR() {
        }
    }

    public MY3jR(XbU7b xbU7b) {
        super(null, 1, null);
        this.njNibPNp = xbU7b;
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter
    public void bindViewHolderFromVertical(RecyclerView.GMtmhHQ holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter
    public RecyclerView.GMtmhHQ getViewHolderFromVertical(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new AAnYcst(new View(parent.getContext()));
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter, net.one97.storefront.widgets.callback.SFListener
    public void notifyModelRemovedWithModel(int i10, Object obj) {
        Objects.toString(obj);
        XbU7b xbU7b = this.njNibPNp;
        if (xbU7b != null) {
            xbU7b.rOicYIrx();
        }
    }
}
