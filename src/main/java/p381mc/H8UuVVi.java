package p381mc;

import android.content.Context;
import com.google.firebase.messaging.RemoteMessage;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class H8UuVVi {
    public static final H8UuVVi eszJ2B0a = new H8UuVVi();

    public final boolean aXYSYCVY(RemoteMessage remoteMessage) {
        Intrinsics.checkNotNullParameter(remoteMessage, "remoteMessage");
        return remoteMessage.qLLw0g().containsKey("calling_voip");
    }

    public final void eszJ2B0a(Context context, RemoteMessage remoteMessage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(remoteMessage, "remoteMessage");
        AXWzg4r.eszJ2B0a.eszJ2B0a("CallingPushHandler", "VoIP push received - Calling SDK VoipNotificationHandler not yet wired (PAI-44276/PAI-44278)");
    }
}
