package com.paytm.integrity.securitymonitor;

import M5.GU39Hcg;
import M5.HicDZW;
import N5.AXWzg4r;
import N5.Bv3FS;
import N5.Gyx10a;
import N5.LksRT6;
import N5.NUIvmoc;
import N5.VVpVRy;
import O5.W7Cnq5;
import O5.XbU7b;
import android.app.Activity;
import android.app.Application;
import android.content.ContextWrapper;
import android.telephony.TelephonyManager;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.O0DWnU;
import androidx.lifecycle.RkdvoZ;
import com.paytm.integrity.securitymonitor.DeviceIntegrityObserver;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.VI3TfJlk;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.homepage.fragment.CP.aOrlEQzSQza;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \f2\u00020\u0001:\u0001\rJ%\u0010\b\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ%\u0010\b\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\nH\u0007¢\u0006\u0004\b\b\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/paytm/integrity/securitymonitor/DeviceIntegrityObserver;", "Landroidx/lifecycle/N1vNRFSd;", "", "LM5/MY3jR;", "monitorsList", "LO5/AAnYcst;", "result", "", "getDeviceIntegrityStatus", "(Ljava/util/List;LO5/AAnYcst;)V", "LO5/RFQ3AA8;", "(Ljava/util/List;LO5/RFQ3AA8;)V", "i2VlO", "Companion", "android-module-integrity_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DeviceIntegrityObserver implements androidx.lifecycle.N1vNRFSd {

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();
    public O5.LNd998w fdmP9GD;
    public XbU7b gmzPK;
    public final ContextWrapper njNibPNp;
    public LksRT6 pz7TsV;
    public O5.N1vNRFSd vskcqLTQ;
    public W7Cnq5 xINpNt2d;
    public O5.MY3jR zYD7SXW6;
    public final QLaNltKD vo5p9AUA = YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY().plus(S104V.aXYSYCVY(null, 1, null)));
    public NUIvmoc dNE3s = new NUIvmoc(true, true, true);

    public DeviceIntegrityObserver(ContextWrapper contextWrapper) {
        this.njNibPNp = contextWrapper;
    }

    public static final Object dUI84(DeviceIntegrityObserver deviceIntegrityObserver, Continuation continuation) throws Throwable {
        deviceIntegrityObserver.getClass();
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        p585t5.AAnYcst.eszJ2B0a.yxejkub(new M5.XbU7b(vI3TfJlk));
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    public static final /* synthetic */ String eLbhX59K(DeviceIntegrityObserver deviceIntegrityObserver) {
        deviceIntegrityObserver.getClass();
        return "DIU::DeviceIntegrityObserver";
    }

    @JvmStatic
    public static final DeviceIntegrityObserver init(ComponentActivity componentActivity, List<? extends M5.MY3jR> list) {
        return INSTANCE.init(componentActivity, list);
    }

    public static final Object oZ7qYn(DeviceIntegrityObserver deviceIntegrityObserver, Continuation continuation) throws Throwable {
        deviceIntegrityObserver.getClass();
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        p585t5.AAnYcst.eszJ2B0a.rJCQt16(ArraysKt.toList(A5.RFQ3AA8.values()), new M5.W7Cnq5(new AtomicBoolean(false), vI3TfJlk));
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    public static final Object osx7Pl0E(DeviceIntegrityObserver deviceIntegrityObserver, Continuation continuation) throws Throwable {
        deviceIntegrityObserver.getClass();
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        p585t5.AAnYcst.eszJ2B0a.uYRSwDm(ArraysKt.toList(A5.MY3jR.values()), new M5.N1vNRFSd(new AtomicBoolean(false), vI3TfJlk));
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    public static final void qLLw0g(DeviceIntegrityObserver deviceIntegrityObserver, List list, HashMap map) {
        deviceIntegrityObserver.getClass();
        M5.MY3jR mY3jR = M5.MY3jR.ACTIVE_CALL;
        if (list.contains(mY3jR)) {
            TelephonyManager telephonyManager = Bv3FS.eszJ2B0a;
            map.put(mY3jR, Boolean.valueOf(Bv3FS.zDWsfFRp(deviceIntegrityObserver.njNibPNp)));
        }
        M5.MY3jR mY3jR2 = M5.MY3jR.NETWORK_VPN;
        if (list.contains(mY3jR2)) {
            LinkedHashMap linkedHashMap = AXWzg4r.eszJ2B0a;
            ContextWrapper context = deviceIntegrityObserver.njNibPNp;
            Intrinsics.checkNotNullParameter(context, "context");
            if (AXWzg4r.ivfTYNl == null) {
                AXWzg4r.eLbhX59K(context);
            }
            map.put(mY3jR2, AXWzg4r.ivfTYNl);
        }
        M5.MY3jR mY3jR3 = M5.MY3jR.NETWORK_PROXY;
        if (list.contains(mY3jR3)) {
            LinkedHashMap linkedHashMap2 = AXWzg4r.eszJ2B0a;
            ContextWrapper context2 = deviceIntegrityObserver.njNibPNp;
            Intrinsics.checkNotNullParameter(context2, "context");
            if (AXWzg4r.osx7Pl0E == null) {
                AXWzg4r.eLbhX59K(context2);
            }
            map.put(mY3jR3, AXWzg4r.osx7Pl0E);
        }
        M5.MY3jR mY3jR4 = M5.MY3jR.NETWORK_SECURE_WIFI;
        if (list.contains(mY3jR4)) {
            LinkedHashMap linkedHashMap3 = AXWzg4r.eszJ2B0a;
            ContextWrapper context3 = deviceIntegrityObserver.njNibPNp;
            Intrinsics.checkNotNullParameter(context3, "context");
            if (AXWzg4r.dUI84 == null) {
                AXWzg4r.eLbhX59K(context3);
            }
            map.put(mY3jR4, AXWzg4r.dUI84);
        }
        M5.MY3jR mY3jR5 = M5.MY3jR.MALICIOUS_CERTIFICATE;
        if (list.contains(mY3jR5)) {
            Boolean boolValueOf = Gyx10a.eLbhX59K;
            if (boolValueOf == null) {
                boolValueOf = Boolean.valueOf(Gyx10a.aXYSYCVY());
                Gyx10a.eLbhX59K = boolValueOf;
            }
            map.put(mY3jR5, boolValueOf);
        }
        M5.MY3jR mY3jR6 = M5.MY3jR.DEVELOPER_OPTIONS;
        if (list.contains(mY3jR6)) {
            LinkedHashSet linkedHashSet = VVpVRy.eszJ2B0a;
            ContextWrapper context4 = deviceIntegrityObserver.njNibPNp;
            Intrinsics.checkNotNullParameter(context4, "context");
            Boolean boolValueOf2 = VVpVRy.eLbhX59K;
            if (boolValueOf2 == null) {
                boolValueOf2 = Boolean.valueOf(VVpVRy.eLbhX59K(context4));
                VVpVRy.eLbhX59K = boolValueOf2;
            }
            map.put(mY3jR6, boolValueOf2);
        }
        M5.MY3jR mY3jR7 = M5.MY3jR.USB_DEBUGGING;
        if (list.contains(mY3jR7)) {
            LinkedHashSet linkedHashSet2 = VVpVRy.eszJ2B0a;
            ContextWrapper context5 = deviceIntegrityObserver.njNibPNp;
            Intrinsics.checkNotNullParameter(context5, "context");
            Boolean boolValueOf3 = VVpVRy.zDWsfFRp;
            if (boolValueOf3 == null) {
                boolValueOf3 = Boolean.valueOf(VVpVRy.ivfTYNl(context5));
                VVpVRy.zDWsfFRp = boolValueOf3;
            }
            map.put(mY3jR7, boolValueOf3);
        }
        M5.MY3jR mY3jR8 = M5.MY3jR.ACTIVE_USB_DEBUGGING;
        if (list.contains(mY3jR8)) {
            LinkedHashSet linkedHashSet3 = VVpVRy.eszJ2B0a;
            ContextWrapper context6 = deviceIntegrityObserver.njNibPNp;
            Intrinsics.checkNotNullParameter(context6, "context");
            Intrinsics.checkNotNullParameter(context6, "context");
            N5.AAnYcst aAnYcstEszJ2B0a = N5.RFQ3AA8.eszJ2B0a(context6);
            if (aAnYcstEszJ2B0a.eszJ2B0a) {
                p585t5.AAnYcst.eszJ2B0a.eTQUrp("settingsManipulation", "aud", aAnYcstEszJ2B0a.aXYSYCVY.zzzipaaa);
            }
            map.put(mY3jR8, Boolean.valueOf(aAnYcstEszJ2B0a.eszJ2B0a));
        }
    }

    public static final Object rjljd6i(DeviceIntegrityObserver deviceIntegrityObserver, Continuation continuation) throws Throwable {
        deviceIntegrityObserver.getClass();
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        if (deviceIntegrityObserver.njNibPNp instanceof Activity) {
            LksRT6 lksRT6 = deviceIntegrityObserver.pz7TsV;
            if (lksRT6 == null) {
                lksRT6 = new LksRT6();
            }
            lksRT6.ivfTYNl((Activity) deviceIntegrityObserver.njNibPNp, new GU39Hcg(vI3TfJlk));
        } else {
            vI3TfJlk.resumeWith(Result.m429constructorimpl(null));
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    public static final Unit rtsRj(O5.RFQ3AA8 rfq3aa8, HashMap data, HashMap details) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(details, "details");
        rfq3aa8.eszJ2B0a(data, details);
        return Unit.INSTANCE;
    }

    public static final Object zDWsfFRp(DeviceIntegrityObserver deviceIntegrityObserver, Continuation continuation) throws Throwable {
        deviceIntegrityObserver.getClass();
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        p585t5.AAnYcst.eszJ2B0a.q1ORKN(deviceIntegrityObserver.njNibPNp, new M5.LNd998w(vI3TfJlk));
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    public static final Object zPJpxWz(DeviceIntegrityObserver deviceIntegrityObserver, Continuation continuation) throws Throwable {
        deviceIntegrityObserver.getClass();
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        p585t5.AAnYcst.eszJ2B0a.jAM6dcNA(deviceIntegrityObserver.njNibPNp, new HicDZW(vI3TfJlk));
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    public final void getDeviceIntegrityStatus(List<? extends M5.MY3jR> monitorsList, final O5.AAnYcst result) {
        Intrinsics.checkNotNullParameter(monitorsList, "monitorsList");
        Intrinsics.checkNotNullParameter(result, "result");
        Lx1jI.zDWsfFRp(this.vo5p9AUA, null, null, new M5.NUIvmoc(this, monitorsList, false, new Function2() { // from class: M5.AAnYcst
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DeviceIntegrityObserver.jAM6dcNA(result, (HashMap) obj, (HashMap) obj2);
            }
        }, null), 3, null);
    }

    @Override // androidx.lifecycle.N1vNRFSd
    public final void onPause(RkdvoZ owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onPause(owner);
        this.njNibPNp.getClass();
        owner.getClass();
        O5.LNd998w lNd998w = this.fdmP9GD;
        if (lNd998w != null) {
            VVpVRy.osx7Pl0E(lNd998w);
        }
        XbU7b xbU7b = this.gmzPK;
        if (xbU7b != null) {
            Gyx10a.ivfTYNl(xbU7b);
        }
    }

    @Override // androidx.lifecycle.N1vNRFSd
    public final void onResume(RkdvoZ owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onResume(owner);
        this.njNibPNp.getClass();
        owner.getClass();
        O5.LNd998w lNd998w = this.fdmP9GD;
        if (lNd998w != null) {
            if (owner instanceof O0DWnU) {
                VVpVRy.eszJ2B0a(lNd998w);
            } else {
                VVpVRy.zDWsfFRp(lNd998w);
            }
            VVpVRy.aXYSYCVY(this.njNibPNp);
        }
        XbU7b xbU7b = this.gmzPK;
        if (xbU7b != null) {
            if (owner instanceof O0DWnU) {
                Gyx10a.eszJ2B0a(xbU7b);
            } else {
                Gyx10a.zDWsfFRp(xbU7b);
            }
            Gyx10a.eLbhX59K();
        }
        O5.N1vNRFSd n1vNRFSd = this.vskcqLTQ;
        if (n1vNRFSd != null) {
            N5.VI3TfJlk.eszJ2B0a(n1vNRFSd);
            N5.VI3TfJlk.aXYSYCVY(this.njNibPNp);
        }
    }

    @Override // androidx.lifecycle.N1vNRFSd
    public final void onStart(RkdvoZ owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onStart(owner);
        this.njNibPNp.getClass();
        owner.getClass();
        XbU7b xbU7b = this.gmzPK;
        if (xbU7b != null) {
            LinkedHashMap linkedHashMap = AXWzg4r.eszJ2B0a;
            AXWzg4r.aXYSYCVY(xbU7b, this.dNE3s);
            AXWzg4r.rjljd6i(this.njNibPNp);
        }
        O5.MY3jR mY3jR = this.zYD7SXW6;
        if (mY3jR != null) {
            Bv3FS.eLbhX59K(mY3jR);
            Bv3FS.osx7Pl0E(this.njNibPNp);
        }
        W7Cnq5 w7Cnq5 = this.xINpNt2d;
        if (w7Cnq5 == null || !(this.njNibPNp instanceof Activity)) {
            return;
        }
        LksRT6 lksRT6 = new LksRT6();
        this.pz7TsV = lksRT6;
        lksRT6.eLbhX59K(w7Cnq5);
        lksRT6.zDWsfFRp((Activity) this.njNibPNp);
    }

    @Override // androidx.lifecycle.N1vNRFSd
    public final void onStop(RkdvoZ owner) {
        LksRT6 lksRT6;
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onStop(owner);
        this.njNibPNp.getClass();
        owner.getClass();
        XbU7b xbU7b = this.gmzPK;
        if (xbU7b != null) {
            AXWzg4r.eszJ2B0a(xbU7b);
        }
        O5.MY3jR mY3jR = this.zYD7SXW6;
        if (mY3jR != null) {
            Bv3FS.ivfTYNl(mY3jR);
        }
        O5.N1vNRFSd n1vNRFSd = this.vskcqLTQ;
        if (n1vNRFSd != null) {
            N5.VI3TfJlk.eLbhX59K(n1vNRFSd);
        }
        W7Cnq5 w7Cnq5 = this.xINpNt2d;
        if (w7Cnq5 == null || (lksRT6 = this.pz7TsV) == null) {
            return;
        }
        lksRT6.dUI84(w7Cnq5);
        lksRT6.osx7Pl0E(this.njNibPNp);
    }

    @JvmStatic
    public static final void init(Application application, XbU7b xbU7b, O5.MY3jR mY3jR, O5.LNd998w lNd998w, O5.N1vNRFSd n1vNRFSd) {
        INSTANCE.init(application, xbU7b, mY3jR, lNd998w, n1vNRFSd);
    }

    public static final Unit jAM6dcNA(O5.AAnYcst aAnYcst, HashMap map, HashMap map2) {
        Intrinsics.checkNotNullParameter(map, aOrlEQzSQza.mwmdCZgGkdz);
        Intrinsics.checkNotNullParameter(map2, "<unused var>");
        aAnYcst.onResult(map);
        return Unit.INSTANCE;
    }

    @JvmStatic
    public static final void init(ComponentActivity componentActivity, XbU7b xbU7b, O5.MY3jR mY3jR, W7Cnq5 w7Cnq5, O5.LNd998w lNd998w, O5.N1vNRFSd n1vNRFSd) {
        INSTANCE.init(componentActivity, xbU7b, mY3jR, w7Cnq5, lNd998w, n1vNRFSd);
    }

    public final void getDeviceIntegrityStatus(List<? extends M5.MY3jR> monitorsList, final O5.RFQ3AA8 result) {
        Intrinsics.checkNotNullParameter(monitorsList, "monitorsList");
        Intrinsics.checkNotNullParameter(result, "result");
        Lx1jI.zDWsfFRp(this.vo5p9AUA, null, null, new M5.NUIvmoc(this, monitorsList, true, new Function2() { // from class: M5.RFQ3AA8
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DeviceIntegrityObserver.rtsRj(result, (HashMap) obj, (HashMap) obj2);
            }
        }, null), 3, null);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001JS\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010JG\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0013J%\u0010\u000f\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0007¢\u0006\u0004\b\u000f\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/paytm/integrity/securitymonitor/DeviceIntegrityObserver$Companion;", "", "Landroidx/activity/ComponentActivity;", "activity", "LO5/XbU7b;", "networkListeners", "LO5/MY3jR;", "callListeners", "LO5/W7Cnq5;", "recordingListeners", "LO5/LNd998w;", "developerOptionsListeners", "LO5/N1vNRFSd;", "hookDetectionListeners", "", "init", "(Landroidx/activity/ComponentActivity;LO5/XbU7b;LO5/MY3jR;LO5/W7Cnq5;LO5/LNd998w;LO5/N1vNRFSd;)V", "Landroid/app/Application;", "application", "(Landroid/app/Application;LO5/XbU7b;LO5/MY3jR;LO5/LNd998w;LO5/N1vNRFSd;)V", "", "LM5/MY3jR;", "monitorsList", "Lcom/paytm/integrity/securitymonitor/DeviceIntegrityObserver;", "(Landroidx/activity/ComponentActivity;Ljava/util/List;)Lcom/paytm/integrity/securitymonitor/DeviceIntegrityObserver;", "", "FRIDA_DETAIL_HINT", "Ljava/lang/String;", "android-module-integrity_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        @JvmStatic
        public final void init(ComponentActivity activity, XbU7b networkListeners, O5.MY3jR callListeners, W7Cnq5 recordingListeners, O5.LNd998w developerOptionsListeners, O5.N1vNRFSd hookDetectionListeners) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            DeviceIntegrityObserver deviceIntegrityObserver = new DeviceIntegrityObserver(activity);
            activity.getLifecycle().eszJ2B0a(deviceIntegrityObserver);
            deviceIntegrityObserver.gmzPK = networkListeners;
            deviceIntegrityObserver.zYD7SXW6 = callListeners;
            deviceIntegrityObserver.xINpNt2d = recordingListeners;
            deviceIntegrityObserver.fdmP9GD = developerOptionsListeners;
            deviceIntegrityObserver.vskcqLTQ = hookDetectionListeners;
        }

        @JvmStatic
        public final void init(Application application, XbU7b networkListeners, O5.MY3jR callListeners, O5.LNd998w developerOptionsListeners, O5.N1vNRFSd hookDetectionListeners) {
            Intrinsics.checkNotNullParameter(application, "application");
            DeviceIntegrityObserver deviceIntegrityObserver = new DeviceIntegrityObserver(application);
            O0DWnU.dNE3s.eszJ2B0a().getLifecycle().eszJ2B0a(deviceIntegrityObserver);
            deviceIntegrityObserver.gmzPK = networkListeners;
            deviceIntegrityObserver.zYD7SXW6 = callListeners;
            deviceIntegrityObserver.fdmP9GD = developerOptionsListeners;
            deviceIntegrityObserver.vskcqLTQ = hookDetectionListeners;
        }

        @JvmStatic
        public final DeviceIntegrityObserver init(ComponentActivity activity, List<? extends M5.MY3jR> monitorsList) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(monitorsList, "monitorsList");
            boolean zContains = monitorsList.contains(M5.MY3jR.NETWORK_VPN);
            boolean zContains2 = monitorsList.contains(M5.MY3jR.NETWORK_PROXY);
            boolean zContains3 = monitorsList.contains(M5.MY3jR.NETWORK_SECURE_WIFI);
            boolean zContains4 = monitorsList.contains(M5.MY3jR.MALICIOUS_CERTIFICATE);
            boolean zContains5 = monitorsList.contains(M5.MY3jR.ACTIVE_SCREEN_RECORDING);
            boolean zContains6 = monitorsList.contains(M5.MY3jR.DEVELOPER_OPTIONS);
            boolean zContains7 = monitorsList.contains(M5.MY3jR.USB_DEBUGGING);
            boolean zContains8 = monitorsList.contains(M5.MY3jR.ACTIVE_CALL);
            boolean zContains9 = monitorsList.contains(M5.MY3jR.FRIDA_DETECTION);
            LNd998w lNd998w = (zContains || zContains2 || zContains3 || zContains4) ? new LNd998w() : null;
            MY3jR mY3jR = zContains8 ? new MY3jR() : null;
            N1vNRFSd n1vNRFSd = zContains5 ? new N1vNRFSd() : null;
            AAnYcst aAnYcst = (zContains6 || zContains7) ? new AAnYcst() : null;
            RFQ3AA8 rfq3aa8 = zContains9 ? new RFQ3AA8() : null;
            DeviceIntegrityObserver deviceIntegrityObserver = new DeviceIntegrityObserver(activity);
            DeviceIntegrityObserver.eLbhX59K(deviceIntegrityObserver);
            deviceIntegrityObserver.gmzPK = lNd998w;
            deviceIntegrityObserver.zYD7SXW6 = mY3jR;
            deviceIntegrityObserver.xINpNt2d = n1vNRFSd;
            deviceIntegrityObserver.fdmP9GD = aAnYcst;
            deviceIntegrityObserver.vskcqLTQ = rfq3aa8;
            deviceIntegrityObserver.dNE3s = new NUIvmoc(zContains3, zContains2, zContains);
            activity.getLifecycle().eszJ2B0a(deviceIntegrityObserver);
            return deviceIntegrityObserver;
        }
    }
}
