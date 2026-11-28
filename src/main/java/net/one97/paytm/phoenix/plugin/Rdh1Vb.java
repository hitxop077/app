package net.one97.paytm.phoenix.plugin;

import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.data.PhoenixMiniAppDialogItems;
import org.json.JSONException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Rdh1Vb extends net.one97.paytm.phoenix.core.AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR implements Si.AAnYcst {
        public final /* synthetic */ H5Event aXYSYCVY;

        public MY3jR(H5Event h5Event) {
            this.aXYSYCVY = h5Event;
        }

        @Override // Si.AAnYcst
        public void aXYSYCVY() throws JSONException {
            Rdh1Vb.this.sendCustomErrorMessage(this.aXYSYCVY, Fi.AAnYcst.INVALID_PARAM, "API not found");
        }

        @Override // Si.AAnYcst
        public void eLbhX59K() throws JSONException {
            Rdh1Vb.this.addDataInResult("success", Boolean.TRUE);
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(Rdh1Vb.this, this.aXYSYCVY, null, false, 6, null);
        }

        @Override // Si.AAnYcst
        public void eszJ2B0a() throws JSONException {
            Rdh1Vb.this.addDataInResult("success", Boolean.FALSE);
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(Rdh1Vb.this, this.aXYSYCVY, null, false, 6, null);
        }

        @Override // Si.AAnYcst
        public void zDWsfFRp() throws JSONException {
            Rdh1Vb.this.sendCustomErrorMessage(this.aXYSYCVY, Fi.AAnYcst.NOT_FOUND, "User is already logged out");
        }
    }

    public Rdh1Vb() {
        super("paytmMerchantLogout");
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        PhoenixMiniAppDialogItems phoenixMiniAppDialogItemsAjI4U;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI85;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI86;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN2;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (getContainerActivity() == null) {
            return false;
        }
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        if (archServiceProviderImpl != null && (mY3jRDUI86 = archServiceProviderImpl.dUI84()) != null && (mY3jRQ1ORKN2 = mY3jRDUI86.q1ORKN()) != null && !mY3jRQ1ORKN2.gA0EO()) {
            sendError(event, Fi.AAnYcst.FORBIDDEN, "forbidden!");
            return false;
        }
        Pi.MY3jR archServiceProviderImpl2 = getArchServiceProviderImpl();
        if (archServiceProviderImpl2 != null && (mY3jRDUI85 = archServiceProviderImpl2.dUI84()) != null && (mY3jRQ1ORKN = mY3jRDUI85.q1ORKN()) != null && mY3jRQ1ORKN.asrpyB()) {
            return false;
        }
        Pi.MY3jR archServiceProviderImpl3 = getArchServiceProviderImpl();
        if (archServiceProviderImpl3 != null && (mY3jRDUI84 = archServiceProviderImpl3.dUI84()) != null) {
            Yi.O5Z56VT6.MY3jR containerData = getContainerData();
            mY3jRDUI84.ivfTYNl(new Si.O5Z56VT6((containerData == null || (phoenixMiniAppDialogItemsAjI4U = containerData.ajI4U()) == null) ? null : phoenixMiniAppDialogItemsAjI4U.getClientId(), new MY3jR(event)));
        }
        return true;
    }
}
