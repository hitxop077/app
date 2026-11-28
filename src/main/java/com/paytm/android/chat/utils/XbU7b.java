package com.paytm.android.chat.utils;

import android.os.Handler;
import android.os.Message;
import com.paytm.android.chat.activity.APCFullScreenSharedFilesActivity;
import com.paytm.android.chat.services.MediaPlayerService;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class XbU7b extends Handler {
    public WeakReference eszJ2B0a;

    public XbU7b(WeakReference weakReference) {
        Intrinsics.checkNotNullParameter(weakReference, "weakReference");
        this.eszJ2B0a = weakReference;
    }

    @Override // android.os.Handler
    public void handleMessage(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        super.handleMessage(msg);
        APCFullScreenSharedFilesActivity aPCFullScreenSharedFilesActivity = (APCFullScreenSharedFilesActivity) this.eszJ2B0a.get();
        if (aPCFullScreenSharedFilesActivity == null || msg.what != 1 || aPCFullScreenSharedFilesActivity.getMMediaPlayerSvc() == null) {
            return;
        }
        MediaPlayerService mMediaPlayerSvc = aPCFullScreenSharedFilesActivity.getMMediaPlayerSvc();
        Integer numValueOf = mMediaPlayerSvc != null ? Integer.valueOf(mMediaPlayerSvc.osx7Pl0E()) : null;
        MediaPlayerService mMediaPlayerSvc2 = aPCFullScreenSharedFilesActivity.getMMediaPlayerSvc();
        Integer numValueOf2 = mMediaPlayerSvc2 != null ? Integer.valueOf(mMediaPlayerSvc2.ivfTYNl()) : null;
        if (numValueOf2 != null && numValueOf != null) {
            aPCFullScreenSharedFilesActivity.wF4dOnYr().mTWLV(numValueOf.intValue(), numValueOf2.intValue());
        }
        aPCFullScreenSharedFilesActivity.getMAudioHandler().sendEmptyMessageDelayed(1, 100L);
        MediaPlayerService mMediaPlayerSvc3 = aPCFullScreenSharedFilesActivity.getMMediaPlayerSvc();
        if (mMediaPlayerSvc3 != null) {
            aPCFullScreenSharedFilesActivity.wF4dOnYr().rJCQt16(mMediaPlayerSvc3.oZ7qYn());
        }
    }
}
