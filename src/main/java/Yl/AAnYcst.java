package Yl;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u001a\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"LYl/AAnYcst;", "LYl/MY3jR;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "Lnet/one97/paytm/common/entity/recharge/CJRActiveMetroTicketModel;", "tickets", "", "wPmIc", "(Ljava/util/List;)V", "LYl/AAnYcst$MY3jR;", "ca3iT", "LYl/AAnYcst$MY3jR;", "getOnTicketsInflatedListener", "()LYl/AAnYcst$MY3jR;", "zQo6G", "(LYl/AAnYcst$MY3jR;)V", "onTicketsInflatedListener", "MY3jR", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AAnYcst extends Yl.MY3jR {

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public MY3jR onTicketsInflatedListener;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void eszJ2B0a(List list);
    }

    @Override // Yl.MY3jR, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(net.one97.paytm.recharge.SFMiYa.fragment_active_metro_tickets_v8, container, false);
    }

    @Override // Yl.MY3jR
    public void wPmIc(List tickets) {
        Intrinsics.checkNotNullParameter(tickets, "tickets");
        super.wPmIc(tickets);
        MY3jR mY3jR = this.onTicketsInflatedListener;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a(tickets);
        }
    }

    public final void zQo6G(MY3jR mY3jR) {
        this.onTicketsInflatedListener = mY3jR;
    }
}
