package B4;

import D4.GU39Hcg;
import D4.N1vNRFSd;
import D4.XbU7b;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.client.SFRVHybridAdapter;
import net.one97.storefront.utils.ViewHolderFactory;
import p497q7.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR extends SFRVHybridAdapter {
    public final com.paytm.android.receivemoney.MY3jR gmzPK;
    public final O3.RFQ3AA8 njNibPNp;
    public final AAnYcst vo5p9AUA;
    public final Function0 zYD7SXW6;

    /* JADX INFO: renamed from: B4.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public final class C0010MY3jR extends RecyclerView.GMtmhHQ {
        public final /* synthetic */ MY3jR njNibPNp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0010MY3jR(MY3jR mY3jR, View v10) {
            super(v10);
            Intrinsics.checkNotNullParameter(v10, "v");
            this.njNibPNp = mY3jR;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MY3jR(O3.RFQ3AA8 communicator, AAnYcst recentTransactionListener, com.paytm.android.receivemoney.MY3jR receiveMoneyManager, Function0 function0) {
        super(new RFQ3AA8());
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        Intrinsics.checkNotNullParameter(recentTransactionListener, "recentTransactionListener");
        Intrinsics.checkNotNullParameter(receiveMoneyManager, "receiveMoneyManager");
        this.njNibPNp = communicator;
        this.vo5p9AUA = recentTransactionListener;
        this.gmzPK = receiveMoneyManager;
        this.zYD7SXW6 = function0;
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter
    public void bindViewHolderFromVertical(RecyclerView.GMtmhHQ holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Boolean boolAkPTh9t = LNd998w.akPTh9t();
        Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
        boolean zBooleanValue = boolAkPTh9t.booleanValue();
        if (holder instanceof G4.MY3jR) {
            ((G4.MY3jR) holder).bsO5Vo(zBooleanValue);
            return;
        }
        if (holder instanceof G4.AAnYcst) {
            ((G4.AAnYcst) holder).bsO5Vo(zBooleanValue);
            return;
        }
        if (holder instanceof G4.LNd998w) {
            G4.LNd998w lNd998w = (G4.LNd998w) holder;
            Object item = getItem(lNd998w.getBindingAdapterPosition());
            GU39Hcg gU39Hcg = item instanceof GU39Hcg ? (GU39Hcg) item : null;
            if (gU39Hcg != null) {
                lNd998w.eImdmIyv(gU39Hcg, zBooleanValue);
            }
        }
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter
    public int getItemViewTypeFromVertical(Object model, int i10) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (model instanceof N1vNRFSd) {
            return 806;
        }
        if (model instanceof XbU7b) {
            return 807;
        }
        if (model instanceof GU39Hcg) {
            return 809;
        }
        return ViewHolderFactory.CUSTOM_WIDGET_TYPE;
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter
    public RecyclerView.GMtmhHQ getViewHolderFromVertical(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i10 == 806) {
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return new G4.MY3jR(new ComposeView(context, null, 0, 6, null), this.gmzPK);
        }
        if (i10 == 807) {
            Context context2 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            ComposeView composeView = new ComposeView(context2, null, 0, 6, null);
            composeView.setTranslationZ(1.0f);
            return new G4.AAnYcst(composeView, this.gmzPK);
        }
        if (i10 != 809) {
            return new C0010MY3jR(this, new View(parent.getContext()));
        }
        Context context3 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        return new G4.LNd998w(this.njNibPNp, new ComposeView(context3, null, 0, 6, null), this.vo5p9AUA, this.zYD7SXW6);
    }

    public final Object sMxPLer(int i10) {
        if (i10 < 0 || i10 >= getItemCount()) {
            return null;
        }
        return getItem(i10);
    }
}
