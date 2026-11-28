package net.one97.paytm.passbook.uthlisting.domain.viewmodel;

import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.ZKBAd;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003R(\u0010\f\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u000bR%\u0010\u0014\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00070\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u00118F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/passbook/uthlisting/domain/viewmodel/UTHSharedViewModel;", "Landroidx/lifecycle/Q5YIo;", "<init>", "()V", "", "wsnPLH", "Landroidx/lifecycle/AfGFIA;", "Lkotlin/Pair;", "", "", "njNibPNp", "Landroidx/lifecycle/AfGFIA;", "_isSearchClicked", "vo5p9AUA", "_isFromUPISettings", "gmzPK", "_refreshPassbook", "Landroidx/lifecycle/ZKBAd;", "q621agW", "()Landroidx/lifecycle/ZKBAd;", "isSearchClicked", "hdY4U1I", "refreshPassbook", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UTHSharedViewModel extends Q5YIo {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final AfGFIA _isSearchClicked = new AfGFIA();

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final AfGFIA _isFromUPISettings = new AfGFIA();

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final AfGFIA _refreshPassbook = new AfGFIA();

    public final ZKBAd hdY4U1I() {
        return this._refreshPassbook;
    }

    public final ZKBAd q621agW() {
        return this._isSearchClicked;
    }

    public final void wsnPLH() {
        this._refreshPassbook.setValue(Unit.INSTANCE);
    }
}
