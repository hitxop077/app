package com.paytm.notification.carousel;

import android.content.Context;
import com.paytm.notification.models.PaytmCarouselData;
import com.paytm.notification.models.PaytmCarouselImage;
import com.paytm.notification.models.PushMessage;
import com.paytm.taskpilot.JQAVH;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();
    public static final HashMap aXYSYCVY = new HashMap();

    public final void aXYSYCVY(Context context, PushMessage pushMessage, String[] imageUrls, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
        Intrinsics.checkNotNullParameter(imageUrls, "imageUrls");
        Integer notificationId = pushMessage.getNotificationId();
        if (notificationId != null) {
            int iIntValue = notificationId.intValue();
            int length = imageUrls.length;
            HashMap map = aXYSYCVY;
            map.put(notificationId, pushMessage);
            map.size();
            JQAVH.eszJ2B0a.eszJ2B0a(context).osx7Pl0E(p376m7.MY3jR.NOTIFICATION_WORKER, p345l7.MY3jR.PARALLEL, new p437o7.MY3jR.C2138MY3jR(PaytmCarouselPrefetchWorker.class).rJCQt16(new androidx.work.XbU7b.MY3jR().uTIfLNK0("image_urls", (String[]) ArraysKt.toList(imageUrls).toArray(new String[0])).rjljd6i("notification_id", iIntValue).ivfTYNl("is_auto_scroll", z10).ivfTYNl("enable_auto_scroll", z11).eszJ2B0a()).eszJ2B0a("carousel_prefetch_" + iIntValue).aXYSYCVY());
        }
    }

    public final void eLbhX59K(Context context, PushMessage pushMessage, boolean z10, boolean z11) {
        Integer notificationId;
        boolean z12;
        boolean z13;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
        try {
            PaytmCarouselData paytmCarouselDataQ1ORKN = com.paytm.notification.utils.LNd998w.eszJ2B0a.q1ORKN(pushMessage);
            if (paytmCarouselDataQ1ORKN != null && paytmCarouselDataQ1ORKN.isValid()) {
                List<PaytmCarouselImage> validImages = paytmCarouselDataQ1ORKN.getValidImages();
                ArrayList arrayList = new ArrayList();
                Iterator<T> it2 = validImages.iterator();
                while (it2.hasNext()) {
                    String imageUrl = ((PaytmCarouselImage) it2.next()).getImageUrl();
                    if (imageUrl != null) {
                        arrayList.add(imageUrl);
                    }
                }
                String[] strArr = (String[]) arrayList.toArray(new String[0]);
                if (strArr.length == 0 || (notificationId = pushMessage.getNotificationId()) == null) {
                    return;
                }
                int iIntValue = notificationId.intValue();
                boolean zIsAutoScroll = paytmCarouselDataQ1ORKN.isAutoScroll();
                paytmCarouselDataQ1ORKN.getScrollType();
                List<PaytmCarouselImage> images = paytmCarouselDataQ1ORKN.getImages();
                if (images != null) {
                    images.size();
                }
                if (PaytmCarouselPrefetchWorker.INSTANCE.eszJ2B0a(context, iIntValue, strArr.length)) {
                    aXYSYCVY.put(notificationId, pushMessage);
                    N1vNRFSd.eszJ2B0a.dUI84(context, pushMessage, iIntValue, 0, strArr.length, zIsAutoScroll, z10, z11, true);
                    if (z10 || z11 || !zIsAutoScroll) {
                        return;
                    }
                    MY3jR.eszJ2B0a.zDWsfFRp(context, pushMessage, iIntValue, strArr.length);
                    return;
                }
                if (z10 || z11 || !zIsAutoScroll) {
                    z12 = false;
                    z13 = zIsAutoScroll;
                } else {
                    z13 = zIsAutoScroll;
                    z12 = true;
                }
                aXYSYCVY(context, pushMessage, strArr, z13, z12);
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final PushMessage eszJ2B0a(int i10) {
        return (PushMessage) aXYSYCVY.get(Integer.valueOf(i10));
    }
}
