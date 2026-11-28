package V9;

import android.content.Context;
import android.content.res.Resources;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.BlackListAppInfo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class D4KLUvX {
    public static void aXYSYCVY(String blockListApp) {
        String appHashOne;
        String appHashTwo;
        String appHashThree;
        Intrinsics.checkNotNullParameter(blockListApp, "blockListApp");
        try {
            if (p104db.ItX6BnZf.rjljd6i.contains(blockListApp)) {
                xu.N1vNRFSd n1vNRFSd = CuakH3s9.akPTh9t;
                Intrinsics.checkNotNull(n1vNRFSd);
                if (n1vNRFSd.fdmP9GD.contains(blockListApp)) {
                    return;
                }
                xu.N1vNRFSd n1vNRFSd2 = CuakH3s9.akPTh9t;
                Intrinsics.checkNotNull(n1vNRFSd2);
                n1vNRFSd2.fdmP9GD.add(blockListApp);
                return;
            }
            if (pu.MY3jR.eLbhX59K == null) {
                pu.MY3jR.eLbhX59K = new pu.MY3jR();
            }
            pu.MY3jR mY3jR = pu.MY3jR.eLbhX59K;
            Intrinsics.checkNotNull(mY3jR);
            mY3jR.getClass();
            BlackListAppInfo blackListAppInfoEszJ2B0a = pu.MY3jR.eszJ2B0a(blockListApp);
            if (blackListAppInfoEszJ2B0a != null && (appHashOne = blackListAppInfoEszJ2B0a.getAppHashOne()) != null && appHashOne.length() != 0 && (appHashTwo = blackListAppInfoEszJ2B0a.getAppHashTwo()) != null && appHashTwo.length() != 0 && (appHashThree = blackListAppInfoEszJ2B0a.getAppHashThree()) != null && appHashThree.length() != 0) {
                if (CollectionsKt.contains(p104db.ItX6BnZf.zPJpxWz, blackListAppInfoEszJ2B0a.getAppHashOne()) || CollectionsKt.contains(p104db.ItX6BnZf.zPJpxWz, blackListAppInfoEszJ2B0a.getAppHashTwo()) || CollectionsKt.contains(p104db.ItX6BnZf.zPJpxWz, blackListAppInfoEszJ2B0a.getAppHashThree())) {
                    xu.N1vNRFSd n1vNRFSd3 = CuakH3s9.akPTh9t;
                    Intrinsics.checkNotNull(n1vNRFSd3);
                    if (n1vNRFSd3.fdmP9GD.contains(blockListApp)) {
                        return;
                    }
                    xu.N1vNRFSd n1vNRFSd4 = CuakH3s9.akPTh9t;
                    Intrinsics.checkNotNull(n1vNRFSd4);
                    n1vNRFSd4.fdmP9GD.add(blockListApp);
                }
            }
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            e10.toString();
            logUtil.getClass();
        }
    }

    public static xu.N1vNRFSd eLbhX59K() {
        return CuakH3s9.supclA;
    }

    public static void eszJ2B0a() {
        try {
            CheckBox checkBox = CuakH3s9.nyeBEo;
            if (checkBox == null) {
                Intrinsics.throwUninitializedPropertyAccessException("checkbox_skip");
                checkBox = null;
            }
            checkBox.setVisibility(8);
            checkBox.setChecked(false);
        } catch (Exception unused) {
        }
    }

    public static xu.N1vNRFSd ivfTYNl() {
        return CuakH3s9.qCP0O;
    }

    public static CardView osx7Pl0E() {
        CardView cardView = CuakH3s9.uTIfLNK0;
        if (cardView != null) {
            return cardView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cvLayoutFixIssue");
        return null;
    }

    public static int zDWsfFRp() {
        try {
            TextView textView = CuakH3s9.rtsRj;
            TextView textView2 = null;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tv_issuesCount");
                textView = null;
            }
            Context context = textView.getContext();
            Resources resources = context.getResources();
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            int identifier = resources.getIdentifier("ap_tv_issue_found", "string", NVYHbAY.yDLVZ().getPackageName());
            TextView textView3 = CuakH3s9.rtsRj;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tv_issuesCount");
            } else {
                textView2 = textView3;
            }
            ArrayList arrayList = CuakH3s9.zPJpxWz;
            textView2.setText(arrayList.size() + " " + (identifier != 0 ? context.getString(identifier) : "Issues Found!"));
            LogUtil logUtil = LogUtil.INSTANCE;
            arrayList.size();
            ArrayList arrayList2 = CuakH3s9.eLbhX59K;
            arrayList2.size();
            logUtil.getClass();
            return arrayList.size() + arrayList2.size();
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, RkpDetection.RKP_TAG, e10.toString(), null, 4, null);
            return 0;
        }
    }
}
