package qyrl36;

import android.app.Notification;
import android.media.session.MediaSession;
import android.support.v4.media.session.MediaSessionCompat;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR {
    public static Notification.MediaStyle aXYSYCVY(Notification.MediaStyle mediaStyle, int[] iArr, MediaSessionCompat.Token token) {
        if (iArr != null) {
            ivfTYNl(mediaStyle, iArr);
        }
        if (token != null) {
            eLbhX59K(mediaStyle, (MediaSession.Token) token.zDWsfFRp());
        }
        return mediaStyle;
    }

    public static void eLbhX59K(Notification.MediaStyle mediaStyle, MediaSession.Token token) {
        mediaStyle.setMediaSession(token);
    }

    public static Notification.MediaStyle eszJ2B0a() {
        return new Notification.MediaStyle();
    }

    public static void ivfTYNl(Notification.MediaStyle mediaStyle, int... iArr) {
        mediaStyle.setShowActionsInCompactView(iArr);
    }

    public static void zDWsfFRp(Notification.Builder builder, Notification.MediaStyle mediaStyle) {
        builder.setStyle(mediaStyle);
    }
}
