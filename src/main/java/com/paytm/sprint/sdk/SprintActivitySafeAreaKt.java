package com.paytm.sprint.sdk;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u0018\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\u0000\u001a\u0014\u0010\b\u001a\u00020\t*\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¨\u0006\n"}, d2 = {"statusBarHeightPx", "", "activity", "Landroid/app/Activity;", "pxToDpRound", "px", "density", "", "withStatusBarSafeArea", "Lcom/paytm/sprint/sdk/SprintModelParcelable;", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SprintActivitySafeAreaKt {
    public static final int pxToDpRound(int i10, float f10) {
        if (i10 <= 0 || f10 <= 0.0f) {
            return 0;
        }
        return (int) ((i10 / f10) + 0.5f);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f  */
    public static final int statusBarHeightPx(Activity activity) {
        int i10;
        View decorView;
        androidx.core.view.HTDmd hTDmdZ3luKc;
        xg1i86h.N1vNRFSd n1vNRFSdOsx7Pl0E;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Window window = activity.getWindow();
        if (window == null || (decorView = window.getDecorView()) == null) {
            i10 = 0;
        } else {
            if (!decorView.isAttachedToWindow()) {
                decorView = null;
            }
            if (decorView == null || (hTDmdZ3luKc = androidx.core.view.B7egvu.z3luKc(decorView)) == null || (n1vNRFSdOsx7Pl0E = hTDmdZ3luKc.osx7Pl0E(androidx.core.view.HTDmd.VI3TfJlk.dUI84())) == null) {
                i10 = 0;
            } else {
                i10 = n1vNRFSdOsx7Pl0E.aXYSYCVY;
            }
        }
        if (i10 > 0) {
            return i10;
        }
        int identifier = activity.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return activity.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static final SprintModelParcelable withStatusBarSafeArea(SprintModelParcelable sprintModelParcelable, Activity activity) {
        Intrinsics.checkNotNullParameter(sprintModelParcelable, "<this>");
        Intrinsics.checkNotNullParameter(activity, "activity");
        return sprintModelParcelable.copy((15871 & 1) != 0 ? sprintModelParcelable.layoutUrl : null, (15871 & 2) != 0 ? sprintModelParcelable.dataUrl : null, (15871 & 4) != 0 ? sprintModelParcelable.layoutType : null, (15871 & 8) != 0 ? sprintModelParcelable.dataType : null, (15871 & 16) != 0 ? sprintModelParcelable.layoutCacheTag : null, (15871 & 32) != 0 ? sprintModelParcelable.dataCacheTag : null, (15871 & 64) != 0 ? sprintModelParcelable.layoutMetaCommandsJson : null, (15871 & 128) != 0 ? sprintModelParcelable.dataMetaCommandsJson : null, (15871 & 256) != 0 ? sprintModelParcelable.title : null, (15871 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? sprintModelParcelable.extras : MapsKt.plus(sprintModelParcelable.getExtras(), MapsKt.mapOf(TuplesKt.to(SprintSafeAreaDelegateKt.SAFE_AREA_TOP_EXTRA, String.valueOf(pxToDpRound(statusBarHeightPx(activity), activity.getResources().getDisplayMetrics().density))))), (15871 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? sprintModelParcelable.mode : null, (15871 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? sprintModelParcelable.presentationStyle : null, (15871 & 4096) != 0 ? sprintModelParcelable.dataInline : null, (15871 & 8192) != 0 ? sprintModelParcelable.refPolicy : null);
    }
}
