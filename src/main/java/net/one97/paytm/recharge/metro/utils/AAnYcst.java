package net.one97.paytm.recharge.metro.utils;

import Ml.JQAVH;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.recharge.CJRActiveMetroTicketModel;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryAction;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.recharge.common.utils.EY5bX;
import net.one97.paytm.recharge.model.CJROSActionResponseV2;
import p298jm.GU39Hcg;
import p298jm.U080F;
import p360lm.LNd998w;
import p451om.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst implements JQAVH, U080F, GU39Hcg {
    public View gmzPK;
    public final Context njNibPNp;
    public final InterfaceC1958AAnYcst vo5p9AUA;
    public int zYD7SXW6;
    public static final MY3jR xINpNt2d = new MY3jR(null);
    public static final HashMap fdmP9GD = new HashMap();

    /* JADX INFO: renamed from: net.one97.paytm.recharge.metro.utils.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC1958AAnYcst {
        void aXYSYCVY(Context context, View view, int i10, boolean z10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(long j10, boolean z10) {
            synchronized (AAnYcst.fdmP9GD) {
                AAnYcst.fdmP9GD.put(Long.valueOf(j10), Boolean.valueOf(z10));
                Unit unit = Unit.INSTANCE;
            }
        }

        public MY3jR() {
        }
    }

    public AAnYcst(Context context, InterfaceC1958AAnYcst interfaceC1958AAnYcst) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.njNibPNp = context;
        this.vo5p9AUA = interfaceC1958AAnYcst;
        this.zYD7SXW6 = -1;
    }

    public final void aXYSYCVY(CJRActiveMetroTicketModel ticket) {
        Intrinsics.checkNotNullParameter(ticket, "ticket");
        HashMap map = fdmP9GD;
        synchronized (map) {
            try {
                if (map.containsKey(Long.valueOf(ticket.getProductId()))) {
                    InterfaceC1958AAnYcst interfaceC1958AAnYcst = this.vo5p9AUA;
                    if (interfaceC1958AAnYcst != null) {
                        Context context = this.njNibPNp;
                        View view = this.gmzPK;
                        int i10 = this.zYD7SXW6;
                        Boolean bool = (Boolean) map.get(Long.valueOf(ticket.getProductId()));
                        interfaceC1958AAnYcst.aXYSYCVY(context, view, i10, bool != null ? bool.booleanValue() : false);
                        Unit unit = Unit.INSTANCE;
                    }
                } else {
                    try {
                        try {
                            EY5bX.zDWsfFRp("fetch_order_detail", this.njNibPNp, "Order_history", ticket.getOrderId(), this, this, this, new Handler(Looper.getMainLooper()), 1, p481pm.AAnYcst.eszJ2B0a.oyaOvpOs(p451om.MY3jR.UNDEFINED, N1vNRFSd.UNDEFINED));
                        } catch (NullPointerException e10) {
                            e10.getMessage();
                        }
                    } catch (IllegalStateException e11) {
                        e11.getMessage();
                    }
                    Unit unit2 = Unit.INSTANCE;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final AAnYcst eLbhX59K(int i10) {
        this.zYD7SXW6 = i10;
        return this;
    }

    @Override // p298jm.U080F
    public boolean jeZdGEk(IJRPaytmDataModel iJRPaytmDataModel) {
        CJROrderedCart cJROrderedCart;
        if (iJRPaytmDataModel instanceof CJROrderSummary) {
            ArrayList<CJROrderedCart> orderedCartList = ((CJROrderSummary) iJRPaytmDataModel).getOrderedCartList();
            if (((orderedCartList == null || (cJROrderedCart = orderedCartList.get(0)) == null) ? null : cJROrderedCart.getTapAction()) != null) {
                return true;
            }
        }
        return false;
    }

    @Override // Ml.JQAVH
    public void pz7TsV(String tag, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    @Override // Ml.JQAVH
    public void sisiEl(String tag, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (iJRPaytmDataModel instanceof CJROrderSummary) {
            CJROrderSummaryAction tapAction = ((CJROrderSummary) iJRPaytmDataModel).getOrderedCartList().get(0).getTapAction();
            String url = tapAction.getUrlParams().getUrl();
            Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
            if (url.length() == 0) {
                return;
            }
            LNd998w lNd998wEszJ2B0a = LNd998w.xnFvJEz.eszJ2B0a(this.njNibPNp, "");
            Intrinsics.checkNotNull(tapAction);
            lNd998wEszJ2B0a.zPJpxWz("tap_action", tapAction, p481pm.AAnYcst.eszJ2B0a.oyaOvpOs(p451om.MY3jR.UNDEFINED, N1vNRFSd.UNDEFINED), this);
            return;
        }
        if (iJRPaytmDataModel instanceof CJROSActionResponseV2) {
            CJRMetroUtils.Companion companion = CJRMetroUtils.eszJ2B0a;
            CJROSActionResponseV2 cJROSActionResponseV2 = (CJROSActionResponseV2) iJRPaytmDataModel;
            List listRJCQt16 = companion.rJCQt16(cJROSActionResponseV2.getTickets(), cJROSActionResponseV2.getPasses());
            if (listRJCQt16 == null || listRJCQt16.isEmpty()) {
                return;
            }
            boolean zBsO5Vo = companion.bsO5Vo(listRJCQt16);
            HashMap map = fdmP9GD;
            synchronized (map) {
                map.put(Long.valueOf(((CJRActiveMetroTicketModel) listRJCQt16.get(0)).getProductId()), Boolean.valueOf(zBsO5Vo));
                InterfaceC1958AAnYcst interfaceC1958AAnYcst = this.vo5p9AUA;
                if (interfaceC1958AAnYcst != null) {
                    interfaceC1958AAnYcst.aXYSYCVY(this.njNibPNp, this.gmzPK, this.zYD7SXW6, zBsO5Vo);
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
    }

    public final AAnYcst zDWsfFRp(View view) {
        this.gmzPK = view;
        return this;
    }

    @Override // p298jm.GU39Hcg
    public void jac3rpKK(IJRPaytmDataModel iJRPaytmDataModel) {
    }
}
