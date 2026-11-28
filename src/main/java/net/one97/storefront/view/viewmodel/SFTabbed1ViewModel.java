package net.one97.storefront.view.viewmodel;

import android.content.Context;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.ZKBAd;
import com.android.volley.VolleyError;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.grid.CJRFrontEndFilter;
import net.one97.storefront.modal.grid.CJRFrontEndFilterItem;
import net.one97.storefront.modal.grid.CJRGrid;
import net.one97.storefront.network.SFNetworkService;
import net.one97.storefront.repositories.SFTabbed1Repository;
import net.one97.storefront.utils.SFGsonUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u001b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u001a2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\n2\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010 ¨\u0006!"}, d2 = {"Lnet/one97/storefront/view/viewmodel/SFTabbed1ViewModel;", "Landroidx/lifecycle/Q5YIo;", "<init>", "()V", "Lnet/one97/storefront/modal/grid/CJRGrid;", "grid", "getGridObject", "(Lnet/one97/storefront/modal/grid/CJRGrid;)Lnet/one97/storefront/modal/grid/CJRGrid;", "Lnet/one97/storefront/modal/grid/CJRFrontEndFilterItem;", "cjrFrontEndFilter", "", "parentId", "", "sanitizeFilters", "(Lnet/one97/storefront/modal/grid/CJRFrontEndFilterItem;Ljava/lang/String;)V", "", "isRequesting", "()Z", "requesting", "setRequesting", "(Z)V", "Landroid/content/Context;", "context", "url", "", "pos", "Landroidx/lifecycle/ZKBAd;", "fetchGridResponse", "(Landroid/content/Context;Ljava/lang/String;I)Landroidx/lifecycle/ZKBAd;", "Lnet/one97/storefront/repositories/SFTabbed1Repository;", "mRepository", "Lnet/one97/storefront/repositories/SFTabbed1Repository;", "Z", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFTabbed1ViewModel extends Q5YIo {
    public static final int $stable = 8;
    private SFTabbed1Repository mRepository;
    private boolean requesting;

    public static /* synthetic */ ZKBAd fetchGridResponse$default(SFTabbed1ViewModel sFTabbed1ViewModel, Context context, String str, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = -1;
        }
        return sFTabbed1ViewModel.fetchGridResponse(context, str, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CJRGrid getGridObject(CJRGrid grid) {
        List<CJRFrontEndFilter> frontEndFilterList;
        if (grid != null && (frontEndFilterList = grid.getFrontEndFilterList()) != null) {
            Iterator<CJRFrontEndFilter> it2 = frontEndFilterList.iterator();
            while (it2.hasNext()) {
                sanitizeFilters(it2.next().getFrontEndRootFilterItem(), null);
            }
        }
        return grid;
    }

    private final void sanitizeFilters(CJRFrontEndFilterItem cjrFrontEndFilter, String parentId) {
        if (cjrFrontEndFilter != null) {
            cjrFrontEndFilter.setParentId(parentId);
            List<CJRFrontEndFilterItem> frontEndFilterItemList = cjrFrontEndFilter.getFrontEndFilterItemList();
            if (frontEndFilterItemList != null) {
                Iterator<CJRFrontEndFilterItem> it2 = frontEndFilterItemList.iterator();
                while (it2.hasNext()) {
                    sanitizeFilters(it2.next(), cjrFrontEndFilter.getID());
                }
            }
        }
    }

    public final ZKBAd fetchGridResponse(Context context, String url, int pos) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        final AfGFIA afGFIA = new AfGFIA();
        this.mRepository = new SFTabbed1Repository();
        setRequesting(true);
        SFTabbed1Repository sFTabbed1Repository = this.mRepository;
        if (sFTabbed1Repository != null) {
            sFTabbed1Repository.getGridResponse(context, url, new SFNetworkService.IResponseListener() { // from class: net.one97.storefront.view.viewmodel.SFTabbed1ViewModel.fetchGridResponse.1
                @Override // net.one97.storefront.network.SFNetworkService.IResponseListener
                public void onError(VolleyError error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    SFTabbed1ViewModel.this.setRequesting(false);
                    afGFIA.postValue(null);
                }

                @Override // net.one97.storefront.network.SFNetworkService.IResponseListener
                public void onSuccess(String stringData, JsonObject response) {
                    Intrinsics.checkNotNullParameter(stringData, "stringData");
                    Intrinsics.checkNotNullParameter(response, "response");
                    try {
                        CJRGrid cJRGrid = (CJRGrid) SFGsonUtils.INSTANCE.getMGson().fromJson(stringData, CJRGrid.class);
                        SFTabbed1ViewModel.this.setRequesting(false);
                        afGFIA.postValue(SFTabbed1ViewModel.this.getGridObject(cJRGrid));
                    } catch (Exception unused) {
                        SFTabbed1ViewModel.this.setRequesting(false);
                        afGFIA.postValue(null);
                    }
                }
            });
        }
        return afGFIA;
    }

    /* JADX INFO: renamed from: isRequesting, reason: from getter */
    public final boolean getRequesting() {
        return this.requesting;
    }

    public final void setRequesting(boolean requesting) {
        this.requesting = requesting;
    }
}
