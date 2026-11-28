package net.one97.paytm.phoenix.plugin;

import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.data.PhoenixTitleBarPluginEvent;
import org.json.JSONException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class TL9Sj extends net.one97.paytm.phoenix.core.AAnYcst {
    public static final MY3jR vo5p9AUA = new MY3jR(null);
    public final String njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public TL9Sj() {
        super("showTitleBar", "paytmShowTitleBar", "paytmChangeStatusBarColor", "setTitle", "setTitleColor", "setTransparentTitle", "setBackButton", "showBackButton", "hideBackButton", "paytmChangeBackButtonColor", "titleClick", "backBtnTextColor");
        this.njNibPNp = "Startup Params PhoenixTitleBarPlugin";
    }

    public static /* synthetic */ boolean bsO5Vo(TL9Sj tL9Sj, H5Event h5Event, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        return tL9Sj.n84TFkA9(h5Event, str, z10);
    }

    public static /* synthetic */ boolean c1pvtY(TL9Sj tL9Sj, H5Event h5Event, String str, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z11 = true;
        }
        return tL9Sj.sMxPLer(h5Event, str, z10, z11);
    }

    public static /* synthetic */ boolean jAM6dcNA(TL9Sj tL9Sj, H5Event h5Event, String str, Integer num, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            num = null;
        }
        if ((i10 & 8) != 0) {
            z10 = true;
        }
        return tL9Sj.rJCQt16(h5Event, str, num, z10);
    }

    public static /* synthetic */ boolean mTWLV(TL9Sj tL9Sj, H5Event h5Event, String str, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        if ((i10 & 8) != 0) {
            z11 = false;
        }
        return tL9Sj.yxejkub(h5Event, str, z10, z11);
    }

    public static /* synthetic */ boolean nyeBEo(TL9Sj tL9Sj, H5Event h5Event, Boolean bool, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        return tL9Sj.eTQUrp(h5Event, bool, z10);
    }

    public final boolean eImdmIyv(H5Event h5Event, String str, boolean z10) throws JSONException {
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.njNibPNp, "setTitleBarImage:" + str);
        if (StringsKt.isBlank(str) && z10) {
            sendError(h5Event, Fi.AAnYcst.INVALID_PARAM, "value empty!");
            return false;
        }
        net.one97.paytm.phoenix.domainLayer.MY3jR phoenixContainerMediator = getPhoenixContainerMediator();
        if (phoenixContainerMediator != null) {
            phoenixContainerMediator.aXYSYCVY(new PhoenixTitleBarPluginEvent.SetTitleBarImage(str));
        }
        if (!z10) {
            return true;
        }
        addDataInResult("success", Boolean.TRUE);
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, true, 2, null);
        return true;
    }

    public final boolean eTQUrp(H5Event h5Event, Boolean bool, boolean z10) throws JSONException {
        TL9Sj tL9Sj;
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a(this.njNibPNp, "showTitleBar: showTitleBar=" + bool + " isResultRequired=" + z10);
        if (bool == null && z10) {
            ycaGN.aXYSYCVY(this.njNibPNp, "showTitleBar: Invalid param, showTitleBar is null");
            sendError(h5Event, Fi.AAnYcst.INVALID_PARAM, "value empty!");
            return false;
        }
        String str = this.njNibPNp;
        Boolean bool2 = Boolean.TRUE;
        ycaGN.eszJ2B0a(str, "showTitleBar: Sending title bar event show=" + Intrinsics.areEqual(bool, bool2));
        net.one97.paytm.phoenix.domainLayer.MY3jR phoenixContainerMediator = getPhoenixContainerMediator();
        if (phoenixContainerMediator != null) {
            phoenixContainerMediator.aXYSYCVY(new PhoenixTitleBarPluginEvent.ShowTitleBar(Intrinsics.areEqual(bool, bool2)));
        }
        if (z10) {
            ycaGN.eszJ2B0a(this.njNibPNp, "showTitleBar: Sending success result to bridge");
            addDataInResult("success", bool2);
            tL9Sj = this;
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(tL9Sj, h5Event, null, false, 6, null);
        } else {
            tL9Sj = this;
        }
        ycaGN.eszJ2B0a(tL9Sj.njNibPNp, "showTitleBar: Operation completed successfully");
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0256, code lost:
    
        if (r2.equals("paytmShowTitleBar") == false) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0259, code lost:
    
        r2 = r11.getParams();
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x025d, code lost:
    
        if (r2 == null) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x025f, code lost:
    
        r9 = java.lang.Boolean.valueOf(r2.optBoolean("value"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0274, code lost:
    
        return nyeBEo(r10, r11, r9, false, 4, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0046, code lost:
    
        if (r2.equals("showTitleBar") == false) goto L135;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // net.one97.paytm.phoenix.core.AAnYcst
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean handleEvent(net.one97.paytm.phoenix.api.H5Event r11, Fi.RFQ3AA8 r12) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 680
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.phoenix.plugin.TL9Sj.handleEvent(net.one97.paytm.phoenix.api.H5Event, Fi.RFQ3AA8):boolean");
    }

    public final boolean mK94T(H5Event h5Event, String str, boolean z10) throws JSONException {
        TL9Sj tL9Sj;
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a(this.njNibPNp, "setTitleBarText: titleBarText=" + str + " isResultRequired=" + z10);
        if ((str == null || StringsKt.isBlank(str)) && z10) {
            ycaGN.aXYSYCVY(this.njNibPNp, "setTitleBarText: Invalid param, titleBarText is null or blank");
            sendError(h5Event, Fi.AAnYcst.INVALID_PARAM, "value empty!");
            return false;
        }
        ycaGN.eszJ2B0a(this.njNibPNp, "setTitleBarText: Sending title bar event with text=" + (str == null ? "" : str));
        net.one97.paytm.phoenix.domainLayer.MY3jR phoenixContainerMediator = getPhoenixContainerMediator();
        if (phoenixContainerMediator != null) {
            if (str == null) {
                str = "";
            }
            phoenixContainerMediator.aXYSYCVY(new PhoenixTitleBarPluginEvent.SetTitleBarText(str));
        }
        if (z10) {
            ycaGN.eszJ2B0a(this.njNibPNp, "setTitleBarText: Sending success result to bridge");
            addDataInResult("success", Boolean.TRUE);
            tL9Sj = this;
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(tL9Sj, h5Event, null, true, 2, null);
        } else {
            tL9Sj = this;
        }
        ycaGN.eszJ2B0a(tL9Sj.njNibPNp, "setTitleBarText: Operation completed successfully");
        return true;
    }

    public final boolean n84TFkA9(H5Event h5Event, String str, boolean z10) throws JSONException {
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.njNibPNp, "setBackButton: " + str);
        if ((str == null || StringsKt.isBlank(str)) && z10) {
            sendError(h5Event, Fi.AAnYcst.INVALID_PARAM, "value empty!");
            return false;
        }
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        if (archServiceProviderImpl != null && (mY3jRDUI84 = archServiceProviderImpl.dUI84()) != null) {
            mY3jRDUI84.aXYSYCVY(new PhoenixTitleBarPluginEvent.SetBackButton(str));
        }
        if (!z10) {
            return true;
        }
        addDataInResult("success", Boolean.TRUE);
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
        return true;
    }

    public final boolean oyaOvpOs(H5Event h5Event) throws JSONException {
        androidx.lifecycle.VI3TfJlk lifecycle;
        FragmentActivity containerActivity = getContainerActivity();
        if (((containerActivity == null || (lifecycle = containerActivity.getLifecycle()) == null) ? null : lifecycle.aXYSYCVY()) == androidx.lifecycle.VI3TfJlk.AAnYcst.DESTROYED) {
            return false;
        }
        addDataInResult("success", Boolean.TRUE);
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
        return true;
    }

    public final boolean rJCQt16(H5Event h5Event, String str, Integer num, boolean z10) throws JSONException {
        TL9Sj tL9Sj;
        net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a(this.njNibPNp, "changeStatusBarColor: statusBarColor=" + str + " statusBarStyle=" + num + " isResultRequired=" + z10);
        net.one97.paytm.phoenix.domainLayer.MY3jR phoenixContainerMediator = getPhoenixContainerMediator();
        if (phoenixContainerMediator != null) {
            phoenixContainerMediator.aXYSYCVY(new PhoenixTitleBarPluginEvent.SetStatusBarColor(Si.MY3jR.mTWLV(str), num));
        }
        if (z10) {
            ycaGN.eszJ2B0a(this.njNibPNp, "changeStatusBarColor: Sending success result to bridge");
            addDataInResult("success", Boolean.TRUE);
            tL9Sj = this;
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(tL9Sj, h5Event, null, false, 6, null);
        } else {
            tL9Sj = this;
        }
        ycaGN.eszJ2B0a(tL9Sj.njNibPNp, "changeStatusBarColor: Operation completed");
        return false;
    }

    public final boolean rtsRj(String str, H5Event h5Event) {
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.njNibPNp, "handleShowBackButton: " + str);
        return bsO5Vo(this, h5Event, str, false, 4, null);
    }

    public final boolean sMxPLer(H5Event h5Event, String str, boolean z10, boolean z11) throws JSONException {
        net.one97.paytm.phoenix.domainLayer.MY3jR phoenixContainerMediator;
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.njNibPNp, "setTitleBarColor:" + str);
        if (!z10 && StringsKt.isBlank(str) && z11) {
            sendError(h5Event, Fi.AAnYcst.INVALID_PARAM, "value empty!");
            return false;
        }
        try {
            net.one97.paytm.phoenix.domainLayer.MY3jR phoenixContainerMediator2 = getPhoenixContainerMediator();
            if (phoenixContainerMediator2 != null) {
                phoenixContainerMediator2.aXYSYCVY(new PhoenixTitleBarPluginEvent.SetTitleBarColor(Si.MY3jR.mTWLV(str)));
            }
            Yi.O5Z56VT6.MY3jR containerData = getContainerData();
            if (containerData != null && containerData.gA0EO() && (phoenixContainerMediator = getPhoenixContainerMediator()) != null) {
                phoenixContainerMediator.aXYSYCVY(new PhoenixTitleBarPluginEvent.SetToolbarSeparatorColor(Si.MY3jR.mTWLV(str)));
            }
        } catch (IllegalArgumentException e10) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY(this.njNibPNp, String.valueOf(e10.getMessage()));
        }
        if (z11) {
            addDataInResult("success", Boolean.TRUE);
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
        }
        return true;
    }

    public final boolean yxejkub(H5Event h5Event, String str, boolean z10, boolean z11) throws JSONException {
        net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a(this.njNibPNp, "changeBackButtonColor:" + str);
        if ((str == null || StringsKt.isBlank(str)) && z10) {
            sendError(h5Event, Fi.AAnYcst.INVALID_PARAM, "value empty!");
            return false;
        }
        net.one97.paytm.phoenix.domainLayer.MY3jR phoenixContainerMediator = getPhoenixContainerMediator();
        if (phoenixContainerMediator != null) {
            phoenixContainerMediator.aXYSYCVY(new PhoenixTitleBarPluginEvent.SetBackButtonColor(Si.MY3jR.mTWLV(str), z11));
        }
        if (!z10) {
            return true;
        }
        addDataInResult("success", Boolean.TRUE);
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
        return true;
    }
}
