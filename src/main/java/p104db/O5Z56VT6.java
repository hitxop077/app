package p104db;

import android.app.admin.DevicePolicyManager;
import android.content.ComponentName;
import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ScanConfiguration;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class O5Z56VT6 {
    public final Set aXYSYCVY;
    public final VI3TfJlk eLbhX59K;
    public final ScanConfiguration.MdmTrustRules eszJ2B0a;
    public final Set ivfTYNl;
    public final Set osx7Pl0E;
    public final DevicePolicyManager zDWsfFRp;

    /* JADX WARN: Code duplicated, block: B:54:0x00f2  */
    public O5Z56VT6(Context context, ScanConfiguration.MdmTrustRules cfg, Set whitelistedSignatures, VI3TfJlk verifier) {
        Object objM429constructorimpl;
        Object objM429constructorimpl2;
        Set setEmptySet;
        Object objM429constructorimpl3;
        boolean z10;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cfg, "cfg");
        Intrinsics.checkNotNullParameter(whitelistedSignatures, "whitelistedSignatures");
        Intrinsics.checkNotNullParameter(verifier, "verifier");
        this.eszJ2B0a = cfg;
        this.aXYSYCVY = whitelistedSignatures;
        this.eLbhX59K = verifier;
        List<ComponentName> activeAdmins = null;
        try {
            Result.Companion companion = Result.INSTANCE;
            Object systemService = context.getSystemService("device_policy");
            objM429constructorimpl = Result.m429constructorimpl(systemService instanceof DevicePolicyManager ? (DevicePolicyManager) systemService : null);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        DevicePolicyManager devicePolicyManager = (DevicePolicyManager) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
        this.zDWsfFRp = devicePolicyManager;
        if (devicePolicyManager != null) {
            try {
                activeAdmins = devicePolicyManager.getActiveAdmins();
            } catch (Throwable th3) {
                Result.Companion companion3 = Result.INSTANCE;
                objM429constructorimpl2 = Result.m429constructorimpl(ResultKt.createFailure(th3));
            }
        }
        activeAdmins = activeAdmins == null ? CollectionsKt.emptyList() : activeAdmins;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(activeAdmins, 10));
        Iterator<T> it2 = activeAdmins.iterator();
        while (it2.hasNext()) {
            arrayList.add(((ComponentName) it2.next()).getPackageName());
        }
        objM429constructorimpl2 = Result.m429constructorimpl(CollectionsKt.toSet(arrayList));
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl2);
        if (thM432exceptionOrNullimpl != null) {
            LogUtil logUtil = LogUtil.INSTANCE;
            thM432exceptionOrNullimpl.toString();
            logUtil.getClass();
            objM429constructorimpl2 = SetsKt.emptySet();
        }
        Set set = (Set) objM429constructorimpl2;
        this.ivfTYNl = set;
        if (!this.eszJ2B0a.getEnabled() || this.zDWsfFRp == null) {
            setEmptySet = SetsKt.emptySet();
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : set) {
                String str = (String) obj;
                if (!this.eszJ2B0a.getTrustDeviceOwner() || !eszJ2B0a(str)) {
                    if (this.eszJ2B0a.getTrustProfileOwner()) {
                        try {
                            Result.Companion companion4 = Result.INSTANCE;
                            DevicePolicyManager devicePolicyManager2 = this.zDWsfFRp;
                            if (devicePolicyManager2 != null) {
                                boolean zIsProfileOwnerApp = devicePolicyManager2.isProfileOwnerApp(str);
                                z10 = true;
                                if (!zIsProfileOwnerApp) {
                                    z10 = false;
                                }
                            } else {
                                z10 = false;
                            }
                            objM429constructorimpl3 = Result.m429constructorimpl(Boolean.valueOf(z10));
                        } catch (Throwable th4) {
                            Result.Companion companion5 = Result.INSTANCE;
                            objM429constructorimpl3 = Result.m429constructorimpl(ResultKt.createFailure(th4));
                        }
                        if (((Boolean) (Result.m435isFailureimpl(objM429constructorimpl3) ? Boolean.FALSE : objM429constructorimpl3)).booleanValue()) {
                        }
                    }
                }
                arrayList2.add(obj);
            }
            setEmptySet = CollectionsKt.toSet(arrayList2);
        }
        this.osx7Pl0E = setEmptySet;
        LogUtil logUtil2 = LogUtil.INSTANCE;
        this.eszJ2B0a.getEnabled();
        Set set2 = this.ivfTYNl;
        this.aXYSYCVY.size();
        Objects.toString(set2);
        Objects.toString(setEmptySet);
        logUtil2.getClass();
    }

    public final LNd998w aXYSYCVY(String pkg) {
        LNd998w lNd998w;
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        if (!this.eszJ2B0a.getEnabled() || this.zDWsfFRp == null) {
            return LNd998w.NONE;
        }
        if (this.osx7Pl0E.contains(pkg)) {
            LNd998w lNd998w2 = (this.eszJ2B0a.getTrustDeviceOwner() && eszJ2B0a(pkg)) ? LNd998w.DEVICE_OWNER : LNd998w.PROFILE_OWNER;
            LogUtil logUtil = LogUtil.INSTANCE;
            Objects.toString(lNd998w2);
            logUtil.getClass();
            return lNd998w2;
        }
        boolean zContains = this.ivfTYNl.contains(pkg);
        if (this.eLbhX59K.eszJ2B0a(pkg, this.aXYSYCVY)) {
            lNd998w = LNd998w.SIGNED_ACTIVE_ADMIN;
        } else {
            lNd998w = zContains ? LNd998w.UNVERIFIED_ACTIVE_ADMIN : LNd998w.NONE;
        }
        if (lNd998w != LNd998w.NONE) {
            LogUtil logUtil2 = LogUtil.INSTANCE;
            Objects.toString(lNd998w);
            logUtil2.getClass();
        }
        return lNd998w;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0010  */
    public final boolean eszJ2B0a(String str) {
        Object objM429constructorimpl;
        boolean z10;
        try {
            Result.Companion companion = Result.INSTANCE;
            DevicePolicyManager devicePolicyManager = this.zDWsfFRp;
            if (devicePolicyManager != null) {
                boolean zIsDeviceOwnerApp = devicePolicyManager.isDeviceOwnerApp(str);
                z10 = true;
                if (!zIsDeviceOwnerApp) {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            objM429constructorimpl = Result.m429constructorimpl(Boolean.valueOf(z10));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = bool;
        }
        return ((Boolean) objM429constructorimpl).booleanValue();
    }
}
