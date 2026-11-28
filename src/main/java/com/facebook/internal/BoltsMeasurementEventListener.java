package com.facebook.internal;

import Ac.RFQ3AA8;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import besgcl9a.Qq2TyU2J;
import btgy23u.MY3jR;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000b\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\bJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\bR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/facebook/internal/BoltsMeasurementEventListener;", "Landroid/content/BroadcastReceiver;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "finalize", "()V", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "ivfTYNl", "zDWsfFRp", "eszJ2B0a", "Landroid/content/Context;", "applicationContext", "aXYSYCVY", "MY3jR", "facebook-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class BoltsMeasurementEventListener extends BroadcastReceiver {
    public static BoltsMeasurementEventListener eLbhX59K;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public final Context applicationContext;

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String zDWsfFRp = "com.parse.bolts.measurement_event";

    /* JADX INFO: renamed from: com.facebook.internal.BoltsMeasurementEventListener$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final BoltsMeasurementEventListener eszJ2B0a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (BoltsMeasurementEventListener.eszJ2B0a() != null) {
                return BoltsMeasurementEventListener.eszJ2B0a();
            }
            BoltsMeasurementEventListener boltsMeasurementEventListener = new BoltsMeasurementEventListener(context, null);
            BoltsMeasurementEventListener.aXYSYCVY(boltsMeasurementEventListener);
            BoltsMeasurementEventListener.eLbhX59K(boltsMeasurementEventListener);
            return BoltsMeasurementEventListener.eszJ2B0a();
        }

        public Companion() {
        }
    }

    public /* synthetic */ BoltsMeasurementEventListener(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    public static final /* synthetic */ void aXYSYCVY(BoltsMeasurementEventListener boltsMeasurementEventListener) {
        if (MY3jR.zDWsfFRp(BoltsMeasurementEventListener.class)) {
            return;
        }
        try {
            boltsMeasurementEventListener.ivfTYNl();
        } catch (Throwable th2) {
            MY3jR.aXYSYCVY(th2, BoltsMeasurementEventListener.class);
        }
    }

    public static final /* synthetic */ void eLbhX59K(BoltsMeasurementEventListener boltsMeasurementEventListener) {
        if (MY3jR.zDWsfFRp(BoltsMeasurementEventListener.class)) {
            return;
        }
        try {
            eLbhX59K = boltsMeasurementEventListener;
        } catch (Throwable th2) {
            MY3jR.aXYSYCVY(th2, BoltsMeasurementEventListener.class);
        }
    }

    public static final /* synthetic */ BoltsMeasurementEventListener eszJ2B0a() {
        if (MY3jR.zDWsfFRp(BoltsMeasurementEventListener.class)) {
            return null;
        }
        try {
            return eLbhX59K;
        } catch (Throwable th2) {
            MY3jR.aXYSYCVY(th2, BoltsMeasurementEventListener.class);
            return null;
        }
    }

    public final void finalize() {
        if (MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            zDWsfFRp();
        } catch (Throwable th2) {
            MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final void ivfTYNl() {
        if (MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            aedbszp.MY3jR mY3jRAXYSYCVY = aedbszp.MY3jR.aXYSYCVY(this.applicationContext);
            Intrinsics.checkNotNullExpressionValue(mY3jRAXYSYCVY, "getInstance(applicationContext)");
            mY3jRAXYSYCVY.eLbhX59K(this, new IntentFilter(zDWsfFRp));
        } catch (Throwable th2) {
            MY3jR.aXYSYCVY(th2, this);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            Qq2TyU2J qq2TyU2J = new Qq2TyU2J(context);
            Set<String> setKeySet = null;
            String strStringPlus = Intrinsics.stringPlus("bf_", intent == null ? null : intent.getStringExtra(SFMiYa.KEY_EVENT_NAME));
            Bundle bundleExtra = intent == null ? null : intent.getBundleExtra("event_args");
            Bundle bundle = new Bundle();
            if (bundleExtra != null) {
                setKeySet = bundleExtra.keySet();
            }
            if (setKeySet != null) {
                for (String key : setKeySet) {
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    bundle.putString(new Regex("[ -]*$").replace(new Regex("^[ -]*").replace(new Regex("[^0-9a-zA-Z _-]").replace(key, RFQ3AA8.GTM_CONSTANTS_SEPERATER), ""), ""), (String) bundleExtra.get(key));
                }
            }
            qq2TyU2J.zDWsfFRp(strStringPlus, bundle);
        } catch (Throwable th2) {
            MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final void zDWsfFRp() {
        if (MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            aedbszp.MY3jR mY3jRAXYSYCVY = aedbszp.MY3jR.aXYSYCVY(this.applicationContext);
            Intrinsics.checkNotNullExpressionValue(mY3jRAXYSYCVY, "getInstance(applicationContext)");
            mY3jRAXYSYCVY.osx7Pl0E(this);
        } catch (Throwable th2) {
            MY3jR.aXYSYCVY(th2, this);
        }
    }

    public BoltsMeasurementEventListener(Context context) {
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        this.applicationContext = applicationContext;
    }
}
