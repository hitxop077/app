package net.one97.paytm.phoenix.manager;

import Fi.HicDZW;
import Yi.O5Z56VT6;
import androidx.fragment.app.FragmentActivity;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.data.ToastDetails;
import net.one97.paytm.phoenix.provider.PhoenixDomainControlPermissionProvider;
import net.one97.paytm.phoenix.util.PGzD6265;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import net.one97.paytm.phoenix.util.TPlO3;
import net.one97.paytm.phoenix.util.YcaGN;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class W7Cnq5 implements Fi.W7Cnq5 {
    public final ConcurrentHashMap eszJ2B0a = new ConcurrentHashMap();

    @Override // Fi.W7Cnq5
    public boolean aXYSYCVY(H5Event event, Pi.MY3jR archServiceProviderImpl) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(archServiceProviderImpl, "archServiceProviderImpl");
        FragmentActivity containerActivity = archServiceProviderImpl.q1ORKN().getContainerActivity();
        if (containerActivity != null) {
            event.setActivity(containerActivity);
        }
        if (Si.MY3jR.zPJpxWz(archServiceProviderImpl.dUI84().q1ORKN().aNB31q())) {
            event.setFragment(archServiceProviderImpl.q1ORKN().jZtQfzH());
        }
        return eLbhX59K(event, archServiceProviderImpl);
    }

    public final void dUI84(H5Event event, int i10) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        event.getResponseMetaData().put("version", i10);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0050  */
    /* JADX WARN: Code duplicated, block: B:13:0x005a  */
    /* JADX WARN: Code duplicated, block: B:14:0x0063  */
    @Override // Fi.W7Cnq5
    public boolean eLbhX59K(H5Event event, Pi.MY3jR archServiceProviderImpl) {
        boolean zDoesAppHasPermissionToAccessThisBridge;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(archServiceProviderImpl, "archServiceProviderImpl");
        PhoenixDomainControlPermissionProvider phoenixDomainControlPermissionProvider = (PhoenixDomainControlPermissionProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixDomainControlPermissionProvider.class.getName());
        String bridgeName = event.getBridgeName();
        if (bridgeName == null) {
            return false;
        }
        O5Z56VT6.MY3jR mY3jRQ1ORKN = archServiceProviderImpl.dUI84().q1ORKN();
        if (PGzD6265.eszJ2B0a.eszJ2B0a(TPlO3.UNBLOCK_BRIDGES_STATUS)) {
            YcaGN.eszJ2B0a.eszJ2B0a("Domain whitelisting", "no need to check for bridge blocking");
            if (phoenixDomainControlPermissionProvider != null) {
                zDoesAppHasPermissionToAccessThisBridge = phoenixDomainControlPermissionProvider.doesAppHasPermissionToAccessThisBridge(mY3jRQ1ORKN.fk0tr(), bridgeName);
            } else {
                zDoesAppHasPermissionToAccessThisBridge = true;
            }
        } else {
            PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
            if (phoenixCommonUtils.dhljW(mY3jRQ1ORKN)) {
                zDoesAppHasPermissionToAccessThisBridge = phoenixCommonUtils.htsFy(mY3jRQ1ORKN);
                if (!zDoesAppHasPermissionToAccessThisBridge) {
                    YcaGN.eszJ2B0a.eszJ2B0a("Domain whitelisting", "bridge blocked");
                    phoenixCommonUtils.ax4dV(mY3jRQ1ORKN, bridgeName, archServiceProviderImpl.eLbhX59K());
                }
            } else {
                YcaGN.eszJ2B0a.eszJ2B0a("Domain whitelisting", "no need to check for bridge blocking");
                if (phoenixDomainControlPermissionProvider != null) {
                    zDoesAppHasPermissionToAccessThisBridge = phoenixDomainControlPermissionProvider.doesAppHasPermissionToAccessThisBridge(mY3jRQ1ORKN.fk0tr(), bridgeName);
                } else {
                    zDoesAppHasPermissionToAccessThisBridge = true;
                }
            }
        }
        if (zDoesAppHasPermissionToAccessThisBridge) {
            return rjljd6i(bridgeName, event, archServiceProviderImpl);
        }
        archServiceProviderImpl.aXYSYCVY().dUI84(event, Fi.AAnYcst.FORBIDDEN.ordinal(), "forbidden!");
        return true;
    }

    @Override // Fi.W7Cnq5
    public boolean eszJ2B0a(String actionName) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        return this.eszJ2B0a.get(actionName) != null;
    }

    @Override // Fi.W7Cnq5
    public boolean ivfTYNl(List pluginList) {
        Intrinsics.checkNotNullParameter(pluginList, "pluginList");
        Iterator it2 = pluginList.iterator();
        while (it2.hasNext()) {
            osx7Pl0E((Fi.XbU7b) it2.next());
        }
        return true;
    }

    public final void oZ7qYn(H5Event event, int i10, Pi.MY3jR phoenixArchServiceProviderImpl) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(phoenixArchServiceProviderImpl, "phoenixArchServiceProviderImpl");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("warnMsg", "⚠️ You are calling older version of '" + event.getBridgeName() + "' bridge. The latest version [version : " + i10 + "] of this bridge is present in this build. Please update your flow to support new versions. JSBridge.call( '<BridgeName>', { <Data> }\n, function(result, metaData) { },\n\n{ <Bridge meta data where we can send the version> }\n);");
        event.setJsAction(jSONObject);
        if (Xi.AAnYcst.eszJ2B0a.zPJpxWz() && PGzD6265.eszJ2B0a.eszJ2B0a(TPlO3.VERSIONING_WARNING_STATUS)) {
            phoenixArchServiceProviderImpl.dUI84().eImdmIyv(new ToastDetails("You are calling older version of '" + event.getBridgeName() + "' bridge.The latest version [version : " + i10 + "] of this bridge is present in this build. see details in console", 1));
        }
    }

    @Override // Fi.W7Cnq5
    public boolean osx7Pl0E(Fi.XbU7b plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        Fi.LNd998w lNd998w = new Fi.LNd998w();
        ((net.one97.paytm.phoenix.core.AAnYcst) plugin).onPrepare$phoenix_release(lNd998w);
        Iterator itEszJ2B0a = lNd998w.eszJ2B0a();
        while (itEszJ2B0a.hasNext()) {
            this.eszJ2B0a.put((String) itEszJ2B0a.next(), plugin);
        }
        return true;
    }

    public final boolean rjljd6i(String str, H5Event h5Event, Pi.MY3jR mY3jR) throws JSONException {
        int requestedBridgeVersion = h5Event.getRequestedBridgeVersion();
        Fi.XbU7b xbU7b = (Fi.XbU7b) this.eszJ2B0a.get(str);
        if (xbU7b != null) {
            ((net.one97.paytm.phoenix.core.AAnYcst) xbU7b).setContainerSpecificArchServiceProvider$phoenix_release(mY3jR);
        }
        if (!(xbU7b instanceof HicDZW)) {
            net.one97.paytm.phoenix.core.AAnYcst aAnYcst = (net.one97.paytm.phoenix.core.AAnYcst) xbU7b;
            return aAnYcst != null && aAnYcst.handleEvent(h5Event, mY3jR.aXYSYCVY());
        }
        HicDZW hicDZW = (HicDZW) xbU7b;
        if (requestedBridgeVersion < hicDZW.aXYSYCVY()) {
            oZ7qYn(h5Event, hicDZW.aXYSYCVY(), mY3jR);
            h5Event.setLatestVersionCalled(false);
        }
        int iMin = Math.min(requestedBridgeVersion, hicDZW.aXYSYCVY());
        dUI84(h5Event, iMin);
        if (iMin == 1) {
            return ((net.one97.paytm.phoenix.core.AAnYcst) xbU7b).handleEvent(h5Event, mY3jR.aXYSYCVY());
        }
        if (iMin == 2) {
            return hicDZW.zDWsfFRp(h5Event, mY3jR.aXYSYCVY());
        }
        if (iMin == 3) {
            return hicDZW.dUI84(h5Event, mY3jR.aXYSYCVY());
        }
        if (iMin != 4) {
            return iMin != 5 ? ((net.one97.paytm.phoenix.core.AAnYcst) xbU7b).handleEvent(h5Event, mY3jR.aXYSYCVY()) : hicDZW.rjljd6i(h5Event, mY3jR.aXYSYCVY());
        }
        return hicDZW.oZ7qYn(h5Event, mY3jR.aXYSYCVY());
    }

    @Override // Fi.W7Cnq5
    public boolean zDWsfFRp(List pluginList) {
        Intrinsics.checkNotNullParameter(pluginList, "pluginList");
        Fi.LNd998w lNd998w = new Fi.LNd998w();
        Iterator it2 = pluginList.iterator();
        while (it2.hasNext()) {
            Fi.XbU7b xbU7b = (Fi.XbU7b) it2.next();
            Intrinsics.checkNotNull(xbU7b, "null cannot be cast to non-null type net.one97.paytm.phoenix.core.PhoenixBasePlugin");
            ((net.one97.paytm.phoenix.core.AAnYcst) xbU7b).onPrepare$phoenix_release(lNd998w);
            Iterator itEszJ2B0a = lNd998w.eszJ2B0a();
            while (itEszJ2B0a.hasNext()) {
                this.eszJ2B0a.remove((String) itEszJ2B0a.next());
            }
        }
        return true;
    }
}
