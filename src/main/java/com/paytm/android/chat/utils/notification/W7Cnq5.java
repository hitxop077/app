package com.paytm.android.chat.utils.notification;

import android.app.Notification;
import android.app.NotificationChannel;
import android.content.Context;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ypmo8tp.Jg4Z0Io9;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class W7Cnq5 implements XbU7b {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final int eLbhX59K = 8;
    public final Jg4Z0Io9 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public W7Cnq5(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Jg4Z0Io9 jg4Z0Io9Osx7Pl0E = Jg4Z0Io9.osx7Pl0E(context);
        Intrinsics.checkNotNullExpressionValue(jg4Z0Io9Osx7Pl0E, "from(...)");
        this.eszJ2B0a = jg4Z0Io9Osx7Pl0E;
    }

    @Override // com.paytm.android.chat.utils.notification.XbU7b
    public void aXYSYCVY(String channelId) {
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        try {
            Result.Companion companion = Result.INSTANCE;
            this.eszJ2B0a.ivfTYNl(channelId);
            Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }

    @Override // com.paytm.android.chat.utils.notification.XbU7b
    public void eLbhX59K(NotificationChannel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.eszJ2B0a.zDWsfFRp(channel);
    }

    @Override // com.paytm.android.chat.utils.notification.XbU7b
    public void eszJ2B0a(int i10, Notification notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        this.eszJ2B0a.rjljd6i(i10, notification);
    }

    @Override // com.paytm.android.chat.utils.notification.XbU7b
    public void ivfTYNl(int i10) {
        this.eszJ2B0a.aXYSYCVY(i10);
    }

    @Override // com.paytm.android.chat.utils.notification.XbU7b
    public boolean zDWsfFRp(String notificationChannelId) {
        Intrinsics.checkNotNullParameter(notificationChannelId, "notificationChannelId");
        return this.eszJ2B0a.oZ7qYn(notificationChannelId) != null;
    }
}
