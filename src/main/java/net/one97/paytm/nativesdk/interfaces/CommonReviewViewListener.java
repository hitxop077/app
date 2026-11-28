package net.one97.paytm.nativesdk.interfaces;

import android.content.Context;
import android.view.View;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/interfaces/CommonReviewViewListener;", "", "setItineraryReviewView", "Landroid/view/View;", "context", "Landroid/content/Context;", "onResumeCallBack", "", "onStopCallBack", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CommonReviewViewListener {
    void onResumeCallBack();

    void onStopCallBack();

    View setItineraryReviewView(Context context);
}
