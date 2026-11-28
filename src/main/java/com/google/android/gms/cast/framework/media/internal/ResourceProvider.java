package com.google.android.gms.cast.framework.media.internal;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import n6gcj6.Lx1jI;
import n6gcj6.W7Cnq5;
import n6gcj6.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ResourceProvider {
    public static final Map eszJ2B0a;

    static {
        HashMap map = new HashMap();
        map.put("smallIconDrawableResId", Integer.valueOf(W7Cnq5.cast_ic_notification_small_icon));
        map.put("stopLiveStreamDrawableResId", Integer.valueOf(W7Cnq5.cast_ic_notification_stop_live_stream));
        map.put("pauseDrawableResId", Integer.valueOf(W7Cnq5.cast_ic_notification_pause));
        map.put("playDrawableResId", Integer.valueOf(W7Cnq5.cast_ic_notification_play));
        map.put("skipNextDrawableResId", Integer.valueOf(W7Cnq5.cast_ic_notification_skip_next));
        map.put("skipPrevDrawableResId", Integer.valueOf(W7Cnq5.cast_ic_notification_skip_prev));
        map.put("forwardDrawableResId", Integer.valueOf(W7Cnq5.cast_ic_notification_forward));
        map.put("forward10DrawableResId", Integer.valueOf(W7Cnq5.cast_ic_notification_forward10));
        map.put("forward30DrawableResId", Integer.valueOf(W7Cnq5.cast_ic_notification_forward30));
        map.put("rewindDrawableResId", Integer.valueOf(W7Cnq5.cast_ic_notification_rewind));
        map.put("rewind10DrawableResId", Integer.valueOf(W7Cnq5.cast_ic_notification_rewind10));
        map.put("rewind30DrawableResId", Integer.valueOf(W7Cnq5.cast_ic_notification_rewind30));
        map.put("disconnectDrawableResId", Integer.valueOf(W7Cnq5.cast_ic_notification_disconnect));
        map.put("notificationImageSizeDimenResId", Integer.valueOf(XbU7b.cast_notification_image_size));
        map.put("castingToDeviceStringResId", Integer.valueOf(Lx1jI.cast_casting_to_device));
        map.put("stopLiveStreamStringResId", Integer.valueOf(Lx1jI.cast_stop_live_stream));
        map.put("pauseStringResId", Integer.valueOf(Lx1jI.cast_pause));
        map.put("playStringResId", Integer.valueOf(Lx1jI.cast_play));
        map.put("skipNextStringResId", Integer.valueOf(Lx1jI.cast_skip_next));
        map.put("skipPrevStringResId", Integer.valueOf(Lx1jI.cast_skip_prev));
        map.put("forwardStringResId", Integer.valueOf(Lx1jI.cast_forward));
        map.put("forward10StringResId", Integer.valueOf(Lx1jI.cast_forward_10));
        map.put("forward30StringResId", Integer.valueOf(Lx1jI.cast_forward_30));
        map.put("rewindStringResId", Integer.valueOf(Lx1jI.cast_rewind));
        map.put("rewind10StringResId", Integer.valueOf(Lx1jI.cast_rewind_10));
        map.put("rewind30StringResId", Integer.valueOf(Lx1jI.cast_rewind_30));
        map.put("disconnectStringResId", Integer.valueOf(Lx1jI.cast_disconnect));
        eszJ2B0a = Collections.unmodifiableMap(map);
    }

    public static Integer findResourceByName(String str) {
        if (str == null) {
            return null;
        }
        return (Integer) eszJ2B0a.get(str);
    }
}
