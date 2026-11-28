package com.paytm.utility.permission;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.eventflux.model.permission.PermissionEvent;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Lx1jI {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final int eLbhX59K = 8;
    public JQAVH eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public final void aXYSYCVY(List list) {
        JQAVH jqavh = this.eszJ2B0a;
        if (jqavh != null) {
            jqavh.onAllowClicked(list);
        }
    }

    public final void dUI84() {
        JQAVH jqavh = this.eszJ2B0a;
        if (jqavh != null) {
            jqavh.onDialogDismissed();
        }
    }

    public final boolean eLbhX59K(Context context, ArrayList blockedList) {
        Intrinsics.checkNotNullParameter(blockedList, "blockedList");
        if (VVpVRy.eszJ2B0a) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Set not to ask again:");
            Iterator it2 = blockedList.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                Object next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                sb2.append(" ");
                sb2.append((String) next);
            }
            VVpVRy.ivfTYNl(sb2.toString());
        }
        q1ORKN(PermissionEvent.EventType.BLOCKED, blockedList);
        JQAVH jqavh = this.eszJ2B0a;
        if (jqavh != null) {
            return jqavh.onBlocked(context, blockedList);
        }
        return false;
    }

    public final JQAVH eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public final void ivfTYNl(Context context, ArrayList deniedPermissions) {
        Intrinsics.checkNotNullParameter(deniedPermissions, "deniedPermissions");
        if (context == null) {
            return;
        }
        if (VVpVRy.eszJ2B0a) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Denied:");
            Iterator it2 = deniedPermissions.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                Object next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                sb2.append(" ");
                sb2.append((String) next);
            }
            VVpVRy.ivfTYNl(sb2.toString());
        }
        JQAVH jqavh = this.eszJ2B0a;
        if (jqavh != null) {
            jqavh.onDenied(context, deniedPermissions);
        }
        q1ORKN(PermissionEvent.EventType.DENIED, deniedPermissions);
    }

    public final void oZ7qYn() {
        JQAVH jqavh = this.eszJ2B0a;
        if (jqavh != null) {
            jqavh.onGoToSettings();
        }
    }

    public final void osx7Pl0E() {
        JQAVH jqavh = this.eszJ2B0a;
        if (jqavh != null) {
            jqavh.onDialogDestroyed();
        }
    }

    public final void q1ORKN(PermissionEvent.EventType eventType, List list) {
        HicDZW.njNibPNp.eszJ2B0a(eventType, list);
    }

    public final void qLLw0g(List grantedPermissions, List deniedPermissions) {
        Intrinsics.checkNotNullParameter(grantedPermissions, "grantedPermissions");
        Intrinsics.checkNotNullParameter(deniedPermissions, "deniedPermissions");
        JQAVH jqavh = this.eszJ2B0a;
        if (jqavh != null) {
            jqavh.onReturnFromSettings(grantedPermissions, deniedPermissions);
        }
        q1ORKN(PermissionEvent.EventType.GRANTED, grantedPermissions);
        q1ORKN(PermissionEvent.EventType.DENIED, deniedPermissions);
    }

    public final void rjljd6i(Context context, ArrayList grantedPermissions) {
        Intrinsics.checkNotNullParameter(grantedPermissions, "grantedPermissions");
        JQAVH jqavh = this.eszJ2B0a;
        if (jqavh != null) {
            jqavh.onGranted(context, grantedPermissions);
        }
        q1ORKN(PermissionEvent.EventType.GRANTED, grantedPermissions);
    }

    public final void uTIfLNK0(JQAVH jqavh) {
        this.eszJ2B0a = jqavh;
    }

    public final void zDWsfFRp() {
        JQAVH jqavh = this.eszJ2B0a;
        if (jqavh != null) {
            jqavh.onCancelled();
        }
    }

    public final void zPJpxWz(Context context, ArrayList justBlockedList, ArrayList deniedPermissions) {
        Intrinsics.checkNotNullParameter(justBlockedList, "justBlockedList");
        Intrinsics.checkNotNullParameter(deniedPermissions, "deniedPermissions");
        if (VVpVRy.eszJ2B0a) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Just set not to ask again:");
            Iterator it2 = justBlockedList.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                Object next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                sb2.append(" ");
                sb2.append((String) next);
            }
            VVpVRy.ivfTYNl(sb2.toString());
        }
        ivfTYNl(context, deniedPermissions);
        JQAVH jqavh = this.eszJ2B0a;
        if (jqavh != null) {
            jqavh.onJustBlocked(context, justBlockedList, deniedPermissions);
        }
        q1ORKN(PermissionEvent.EventType.BLOCKED, justBlockedList);
    }
}
