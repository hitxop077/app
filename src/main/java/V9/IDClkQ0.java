package V9;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class IDClkQ0 {
    public static boolean aXYSYCVY(Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            return CollectionsKt.contains(CollectionsKt.arrayListOf(30, 25, 44, 41, 31, 24, 35, 5, 217, 11), response.getVulnerabilityCode());
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "CustomAdapters", e10.toString(), null, 4, null);
            return false;
        }
    }

    public static void eszJ2B0a(Response itemData, ArrayList data) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            int size = data.size();
            for (int i10 = 0; i10 < size; i10++) {
                HicDZW hicDZW = CuakH3s9.q1ORKN;
                Intrinsics.checkNotNull(hicDZW);
                hicDZW.notifyItemRemoved(i10);
                HicDZW hicDZW2 = CuakH3s9.q1ORKN;
                Intrinsics.checkNotNull(hicDZW2);
                hicDZW2.notifyItemRangeChanged(i10, data.size());
                HicDZW hicDZW3 = CuakH3s9.q1ORKN;
                Intrinsics.checkNotNull(hicDZW3);
                hicDZW3.notifyDataSetChanged();
                if (Intrinsics.areEqual(itemData.getVulnerabilityCode(), ((Response) data.get(i10)).getVulnerabilityCode())) {
                    HicDZW hicDZW4 = CuakH3s9.q1ORKN;
                    Intrinsics.checkNotNull(hicDZW4);
                    hicDZW4.notifyDataSetChanged();
                    HicDZW hicDZW5 = CuakH3s9.q1ORKN;
                    Intrinsics.checkNotNull(hicDZW5);
                    hicDZW5.notifyItemRangeChanged(i10, data.size());
                    HicDZW hicDZW6 = HicDZW.fdmP9GD;
                    Intrinsics.checkNotNull(hicDZW6);
                    hicDZW6.zPJpxWz(i10, itemData);
                    return;
                }
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "CustomAdapters", e10.toString(), null, 4, null);
        }
    }
}
