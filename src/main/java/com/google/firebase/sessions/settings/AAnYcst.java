package com.google.firebase.sessions.settings;

import android.content.Context;
import android.os.Bundle;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst implements GU39Hcg {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public final Bundle eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public AAnYcst(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
        this.eszJ2B0a = bundle == null ? Bundle.EMPTY : bundle;
    }

    @Override // com.google.firebase.sessions.settings.GU39Hcg
    public Object aXYSYCVY(Continuation continuation) {
        return GU39Hcg.MY3jR.eszJ2B0a(this, continuation);
    }

    @Override // com.google.firebase.sessions.settings.GU39Hcg
    public Boolean eLbhX59K() {
        if (this.eszJ2B0a.containsKey("firebase_sessions_enabled")) {
            return Boolean.valueOf(this.eszJ2B0a.getBoolean("firebase_sessions_enabled"));
        }
        return null;
    }

    @Override // com.google.firebase.sessions.settings.GU39Hcg
    public Double eszJ2B0a() {
        if (this.eszJ2B0a.containsKey("firebase_sessions_sampling_rate")) {
            return Double.valueOf(this.eszJ2B0a.getDouble("firebase_sessions_sampling_rate"));
        }
        return null;
    }

    @Override // com.google.firebase.sessions.settings.GU39Hcg
    public Duration zDWsfFRp() {
        if (this.eszJ2B0a.containsKey("firebase_sessions_sessions_restart_timeout")) {
            return Duration.m1807boximpl(DurationKt.toDuration(this.eszJ2B0a.getInt("firebase_sessions_sessions_restart_timeout"), DurationUnit.SECONDS));
        }
        return null;
    }
}
