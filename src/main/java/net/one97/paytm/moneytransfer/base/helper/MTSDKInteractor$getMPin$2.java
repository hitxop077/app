package net.one97.paytm.moneytransfer.base.helper;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import net.one97.paytm.pluginupi.lite.UpiPluginAuthHelper;
import net.one97.paytm.pluginupi.lite.XVd5q;
import org.npci.upi.security.services.CLRemoteResultReceiver;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MTSDKInteractor$getMPin$2 implements UpiPluginAuthHelper.MY3jR {
    public final /* synthetic */ Activity aXYSYCVY;
    public final /* synthetic */ Ref.BooleanRef dUI84;
    public final /* synthetic */ Ref.IntRef eLbhX59K;
    public final /* synthetic */ Function7 eszJ2B0a;
    public final /* synthetic */ Ref.ObjectRef ivfTYNl;
    public final /* synthetic */ Ref.BooleanRef jAM6dcNA;
    public final /* synthetic */ String mTWLV;
    public final /* synthetic */ String oZ7qYn;
    public final /* synthetic */ CJRCommonNetworkCall.VerticalId osx7Pl0E;
    public final /* synthetic */ String q1ORKN;
    public final /* synthetic */ net.one97.paytm.pluginupi.common.utils.NUIvmoc qLLw0g;
    public final /* synthetic */ Map rJCQt16;
    public final /* synthetic */ String rjljd6i;
    public final /* synthetic */ String uTIfLNK0;
    public final /* synthetic */ ArrayList uYRSwDm;
    public final /* synthetic */ net.one97.paytm.pluginupi.common.model.LNd998w yxejkub;
    public final /* synthetic */ String zDWsfFRp;
    public final /* synthetic */ String zPJpxWz;

    public MTSDKInteractor$getMPin$2(Function7 function7, Activity activity, Ref.IntRef intRef, String str, Ref.ObjectRef objectRef, CJRCommonNetworkCall.VerticalId verticalId, Ref.BooleanRef booleanRef, String str2, String str3, String str4, net.one97.paytm.pluginupi.common.utils.NUIvmoc nUIvmoc, String str5, String str6, ArrayList arrayList, net.one97.paytm.pluginupi.common.model.LNd998w lNd998w, String str7, Map map, Ref.BooleanRef booleanRef2) {
        this.eszJ2B0a = function7;
        this.aXYSYCVY = activity;
        this.eLbhX59K = intRef;
        this.zDWsfFRp = str;
        this.ivfTYNl = objectRef;
        this.osx7Pl0E = verticalId;
        this.dUI84 = booleanRef;
        this.oZ7qYn = str2;
        this.rjljd6i = str3;
        this.zPJpxWz = str4;
        this.qLLw0g = nUIvmoc;
        this.q1ORKN = str5;
        this.uTIfLNK0 = str6;
        this.uYRSwDm = arrayList;
        this.yxejkub = lNd998w;
        this.mTWLV = str7;
        this.rJCQt16 = map;
        this.jAM6dcNA = booleanRef2;
    }

    public static final Unit ivfTYNl(final Activity activity, Ref.IntRef intRef, String str, final Ref.ObjectRef objectRef, final CJRCommonNetworkCall.VerticalId verticalId, final Function7 function7, final Ref.BooleanRef booleanRef, final String str2, final String str3, final String str4, final net.one97.paytm.pluginupi.common.utils.NUIvmoc nUIvmoc, final String str5, final String str6, final ArrayList arrayList, final net.one97.paytm.pluginupi.common.model.LNd998w lNd998w, final String str7, final Map map, final Ref.BooleanRef booleanRef2, boolean z10, final String str8, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        int i10;
        if (z10) {
            p539rk.W7Cnq5.rJCQt16(activity, new rk.W7Cnq5.XbU7b() { // from class: net.one97.paytm.moneytransfer.base.helper.MTSDKInteractor$getMPin$2$success$1$1$1
                @Override // rk.W7Cnq5.XbU7b
                public void onServiceConnected() {
                    MTSDKInteractor mTSDKInteractor = MTSDKInteractor.eszJ2B0a;
                    net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a(mTSDKInteractor.sVizei(), "**** getMPin() onServiceConnected Start CL flow  UpiPluginGetMpin.getPinFromCommonLib()  ****");
                    net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a(mTSDKInteractor.sVizei(), "BioAuth Flow : " + booleanRef.element + " | timestamp = " + str2);
                    net.one97.paytm.pluginupi.common.network.W7Cnq5 w7Cnq5 = net.one97.paytm.pluginupi.common.network.W7Cnq5.eszJ2B0a;
                    String str9 = str3;
                    Intrinsics.checkNotNull(str9);
                    String str10 = str4;
                    Intrinsics.checkNotNull(str10);
                    ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(str10);
                    String str11 = str8;
                    Intrinsics.checkNotNull(str11);
                    w7Cnq5.yxejkub(activity, str9, str5, str6, arrayList, arrayListArrayListOf, CollectionsKt.arrayListOf(nUIvmoc.getType()), str11, lNd998w, new CLRemoteResultReceiver(new MTSDKInteractor$getMPin$2$success$1$1$1$onServiceConnected$1(nUIvmoc, booleanRef, activity, function7, objectRef, verticalId, booleanRef2, str7, str2, new Handler(Looper.getMainLooper()))), booleanRef.element, str7, map, str2);
                }

                @Override // rk.W7Cnq5.XbU7b
                public void onServiceDisconnected() {
                    MTSDKInteractor mTSDKInteractor = MTSDKInteractor.eszJ2B0a;
                    mTSDKInteractor.sVizei();
                    MTSDKInteractor.jNLC3lHE(mTSDKInteractor, false, null, null, false, MTSDKInteractor.d3penA(mTSDKInteractor, "CL Services is null", XVd5q.eszJ2B0a.ajI4U(), null, 4, null), false, null, function7, 110, null);
                }
            });
        } else {
            if (!Intrinsics.areEqual(n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null, XVd5q.eszJ2B0a.iQPti()) || (i10 = intRef.element) <= 0) {
                MTSDKInteractor.jNLC3lHE(MTSDKInteractor.eszJ2B0a, false, null, null, false, n1vNRFSd, false, null, function7, 110, null);
            } else {
                intRef.element = i10 - 1;
                MTSDKInteractor.eszJ2B0a.mK94T(true, activity, str, (UpiPluginAuthHelper.MY3jR) objectRef.element, verticalId, "mpin");
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit zDWsfFRp(final Function7 function7, final Activity activity, final Ref.IntRef intRef, final String str, final Ref.ObjectRef objectRef, final CJRCommonNetworkCall.VerticalId verticalId, final Ref.BooleanRef booleanRef, final String str2, final String str3, final String str4, final net.one97.paytm.pluginupi.common.utils.NUIvmoc nUIvmoc, final String str5, final String str6, final ArrayList arrayList, final net.one97.paytm.pluginupi.common.model.LNd998w lNd998w, final String str7, final Map map, final Ref.BooleanRef booleanRef2, boolean z10, String str8, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        if (z10) {
            MTSDKInteractor.eszJ2B0a.jdF33N(new Function3() { // from class: net.one97.paytm.moneytransfer.base.helper.I8loLBkM
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MTSDKInteractor$getMPin$2.ivfTYNl(activity, intRef, str, objectRef, verticalId, function7, booleanRef, str2, str3, str4, nUIvmoc, str5, str6, arrayList, lNd998w, str7, map, booleanRef2, ((Boolean) obj).booleanValue(), (String) obj2, (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj3);
                }
            });
        } else {
            MTSDKInteractor.jNLC3lHE(MTSDKInteractor.eszJ2B0a, false, null, null, false, n1vNRFSd, false, null, function7, 110, null);
        }
        return Unit.INSTANCE;
    }

    @Override // net.one97.paytm.pluginupi.lite.UpiPluginAuthHelper.MY3jR
    public void eszJ2B0a() {
        MTSDKInteractor mTSDKInteractor = MTSDKInteractor.eszJ2B0a;
        final Function7 function7 = this.eszJ2B0a;
        final Activity activity = this.aXYSYCVY;
        final Ref.IntRef intRef = this.eLbhX59K;
        final String str = this.zDWsfFRp;
        final Ref.ObjectRef objectRef = this.ivfTYNl;
        final CJRCommonNetworkCall.VerticalId verticalId = this.osx7Pl0E;
        final Ref.BooleanRef booleanRef = this.dUI84;
        final String str2 = this.oZ7qYn;
        final String str3 = this.rjljd6i;
        final String str4 = this.zPJpxWz;
        final net.one97.paytm.pluginupi.common.utils.NUIvmoc nUIvmoc = this.qLLw0g;
        final String str5 = this.q1ORKN;
        final String str6 = this.uTIfLNK0;
        final ArrayList arrayList = this.uYRSwDm;
        final net.one97.paytm.pluginupi.common.model.LNd998w lNd998w = this.yxejkub;
        final String str7 = this.mTWLV;
        final Map map = this.rJCQt16;
        final Ref.BooleanRef booleanRef2 = this.jAM6dcNA;
        mTSDKInteractor.nyeBEo(new Function3() { // from class: net.one97.paytm.moneytransfer.base.helper.EzDLb
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return MTSDKInteractor$getMPin$2.zDWsfFRp(function7, activity, intRef, str, objectRef, verticalId, booleanRef, str2, str3, str4, nUIvmoc, str5, str6, arrayList, lNd998w, str7, map, booleanRef2, ((Boolean) obj).booleanValue(), (String) obj2, (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj3);
            }
        });
    }

    @Override // net.one97.paytm.pluginupi.lite.UpiPluginAuthHelper.MY3jR
    public void fail(String str) {
        MTSDKInteractor mTSDKInteractor = MTSDKInteractor.eszJ2B0a;
        if (str == null) {
            str = "device binding failed";
        }
        MTSDKInteractor.jNLC3lHE(mTSDKInteractor, false, null, null, false, MTSDKInteractor.d3penA(mTSDKInteractor, str, XVd5q.eszJ2B0a.iQPti(), null, 4, null), false, null, this.eszJ2B0a, 110, null);
    }
}
