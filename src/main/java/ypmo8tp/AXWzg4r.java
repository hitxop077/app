package ypmo8tp;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.app.RemoteInput;
import android.content.Context;
import android.content.LocusId;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.io.ConstantsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AXWzg4r implements NUIvmoc {
    public final Notification.Builder aXYSYCVY;
    public final O5Z56VT6.N1vNRFSd eLbhX59K;
    public final Context eszJ2B0a;
    public RemoteViews ivfTYNl;
    public int oZ7qYn;
    public RemoteViews rjljd6i;
    public RemoteViews zDWsfFRp;
    public final List osx7Pl0E = new ArrayList();
    public final Bundle dUI84 = new Bundle();

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public static Notification.Builder aXYSYCVY(Notification.Builder builder, String str) {
            return builder.setCategory(str);
        }

        public static Notification.Builder eLbhX59K(Notification.Builder builder, int i10) {
            return builder.setColor(i10);
        }

        public static Notification.Builder eszJ2B0a(Notification.Builder builder, String str) {
            return builder.addPerson(str);
        }

        public static Notification.Builder ivfTYNl(Notification.Builder builder, Uri uri, Object obj) {
            return builder.setSound(uri, (AudioAttributes) obj);
        }

        public static Notification.Builder osx7Pl0E(Notification.Builder builder, int i10) {
            return builder.setVisibility(i10);
        }

        public static Notification.Builder zDWsfFRp(Notification.Builder builder, Notification notification) {
            return builder.setPublicVersion(notification);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class GU39Hcg {
        public static Notification.Builder aXYSYCVY(Notification.Builder builder, int i10) {
            return builder.setForegroundServiceBehavior(i10);
        }

        public static Notification.Action.Builder eszJ2B0a(Notification.Action.Builder builder, boolean z10) {
            return builder.setAuthenticationRequired(z10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW {
        public static Notification.Builder eszJ2B0a(Notification.Builder builder, String str) {
            return builder.setShortCriticalText(str);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w {
        public static Notification.Builder aXYSYCVY(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomBigContentView(remoteViews);
        }

        public static Notification.Builder eLbhX59K(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomContentView(remoteViews);
        }

        public static Notification.Action.Builder eszJ2B0a(Notification.Action.Builder builder, boolean z10) {
            return builder.setAllowGeneratedReplies(z10);
        }

        public static Notification.Builder ivfTYNl(Notification.Builder builder, CharSequence[] charSequenceArr) {
            return builder.setRemoteInputHistory(charSequenceArr);
        }

        public static Notification.Builder zDWsfFRp(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomHeadsUpContentView(remoteViews);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static Notification.Action.Builder aXYSYCVY(Notification.Action.Builder builder, Bundle bundle) {
            return builder.addExtras(bundle);
        }

        public static Notification.Builder dUI84(Notification.Builder builder, boolean z10) {
            return builder.setGroupSummary(z10);
        }

        public static Notification.Action.Builder eLbhX59K(Notification.Action.Builder builder, RemoteInput remoteInput) {
            return builder.addRemoteInput(remoteInput);
        }

        public static Notification.Builder eszJ2B0a(Notification.Builder builder, Notification.Action action) {
            return builder.addAction(action);
        }

        public static String ivfTYNl(Notification notification) {
            return notification.getGroup();
        }

        public static Notification.Builder oZ7qYn(Notification.Builder builder, boolean z10) {
            return builder.setLocalOnly(z10);
        }

        public static Notification.Builder osx7Pl0E(Notification.Builder builder, String str) {
            return builder.setGroup(str);
        }

        public static Notification.Builder rjljd6i(Notification.Builder builder, String str) {
            return builder.setSortKey(str);
        }

        public static Notification.Action zDWsfFRp(Notification.Action.Builder builder) {
            return builder.build();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd {
        public static Notification.Builder aXYSYCVY(Notification.Builder builder, int i10) {
            return builder.setBadgeIconType(i10);
        }

        public static Notification.Builder dUI84(Notification.Builder builder, long j10) {
            return builder.setTimeoutAfter(j10);
        }

        public static Notification.Builder eLbhX59K(Notification.Builder builder, boolean z10) {
            return builder.setColorized(z10);
        }

        public static Notification.Builder eszJ2B0a(Context context, String str) {
            return new Notification.Builder(context, str);
        }

        public static Notification.Builder ivfTYNl(Notification.Builder builder, CharSequence charSequence) {
            return builder.setSettingsText(charSequence);
        }

        public static Notification.Builder osx7Pl0E(Notification.Builder builder, String str) {
            return builder.setShortcutId(str);
        }

        public static Notification.Builder zDWsfFRp(Notification.Builder builder, int i10) {
            return builder.setGroupAlertBehavior(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
        public static Notification.Builder aXYSYCVY(Notification.Builder builder, Icon icon) {
            return builder.setLargeIcon(icon);
        }

        public static Notification.Builder eLbhX59K(Notification.Builder builder, Object obj) {
            return builder.setSmallIcon((Icon) obj);
        }

        public static Notification.Action.Builder eszJ2B0a(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
            return new Notification.Action.Builder(icon, charSequence, pendingIntent);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class W7Cnq5 {
        public static Notification.Builder aXYSYCVY(Notification.Builder builder, Notification.BubbleMetadata bubbleMetadata) {
            return builder.setBubbleMetadata(bubbleMetadata);
        }

        public static Notification.Action.Builder eLbhX59K(Notification.Action.Builder builder, boolean z10) {
            return builder.setContextual(z10);
        }

        public static Notification.Builder eszJ2B0a(Notification.Builder builder, boolean z10) {
            return builder.setAllowSystemGeneratedContextualActions(z10);
        }

        public static Notification.Builder zDWsfFRp(Notification.Builder builder, Object obj) {
            return builder.setLocusId((LocusId) obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class XbU7b {
        public static Notification.Action.Builder aXYSYCVY(Notification.Action.Builder builder, int i10) {
            return builder.setSemanticAction(i10);
        }

        public static Notification.Builder eszJ2B0a(Notification.Builder builder, Person person) {
            return builder.addPerson(person);
        }
    }

    public AXWzg4r(O5Z56VT6.N1vNRFSd n1vNRFSd) {
        int i10;
        this.eLbhX59K = n1vNRFSd;
        Context context = n1vNRFSd.eszJ2B0a;
        this.eszJ2B0a = context;
        if (Build.VERSION.SDK_INT >= 26) {
            this.aXYSYCVY = N1vNRFSd.eszJ2B0a(context, n1vNRFSd.myMyVU);
        } else {
            this.aXYSYCVY = new Notification.Builder(n1vNRFSd.eszJ2B0a);
        }
        Notification notification = n1vNRFSd.hOK23P5;
        this.aXYSYCVY.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, n1vNRFSd.zPJpxWz).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(n1vNRFSd.ivfTYNl).setContentText(n1vNRFSd.osx7Pl0E).setContentInfo(n1vNRFSd.q1ORKN).setContentIntent(n1vNRFSd.oZ7qYn).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(n1vNRFSd.rjljd6i, (notification.flags & 128) != 0).setNumber(n1vNRFSd.uTIfLNK0).setProgress(n1vNRFSd.n84TFkA9, n1vNRFSd.bsO5Vo, n1vNRFSd.sMxPLer);
        Notification.Builder builder = this.aXYSYCVY;
        IconCompat iconCompat = n1vNRFSd.qLLw0g;
        RFQ3AA8.aXYSYCVY(builder, iconCompat == null ? null : iconCompat.sMxPLer(context));
        this.aXYSYCVY.setSubText(n1vNRFSd.jAM6dcNA).setUsesChronometer(n1vNRFSd.mTWLV).setPriority(n1vNRFSd.uYRSwDm);
        Iterator it2 = n1vNRFSd.aXYSYCVY.iterator();
        while (it2.hasNext()) {
            aXYSYCVY((O5Z56VT6.MY3jR) it2.next());
        }
        Bundle bundle = n1vNRFSd.gA0EO;
        if (bundle != null) {
            this.dUI84.putAll(bundle);
        }
        int i11 = Build.VERSION.SDK_INT;
        this.zDWsfFRp = n1vNRFSd.ceTXybVl;
        this.ivfTYNl = n1vNRFSd.d3penA;
        this.aXYSYCVY.setShowWhen(n1vNRFSd.yxejkub);
        MY3jR.oZ7qYn(this.aXYSYCVY, n1vNRFSd.eTQUrp);
        MY3jR.osx7Pl0E(this.aXYSYCVY, n1vNRFSd.c1pvtY);
        MY3jR.rjljd6i(this.aXYSYCVY, n1vNRFSd.mK94T);
        MY3jR.dUI84(this.aXYSYCVY, n1vNRFSd.eImdmIyv);
        this.oZ7qYn = n1vNRFSd.sVizei;
        AAnYcst.aXYSYCVY(this.aXYSYCVY, n1vNRFSd.jdF33N);
        AAnYcst.eLbhX59K(this.aXYSYCVY, n1vNRFSd.fk0tr);
        AAnYcst.osx7Pl0E(this.aXYSYCVY, n1vNRFSd.z3luKc);
        AAnYcst.zDWsfFRp(this.aXYSYCVY, n1vNRFSd.egsKh);
        AAnYcst.ivfTYNl(this.aXYSYCVY, notification.sound, notification.audioAttributes);
        List listIvfTYNl = i11 < 28 ? ivfTYNl(dUI84(n1vNRFSd.eLbhX59K), n1vNRFSd.bzHsCEa) : n1vNRFSd.bzHsCEa;
        if (listIvfTYNl != null && !listIvfTYNl.isEmpty()) {
            Iterator it3 = listIvfTYNl.iterator();
            while (it3.hasNext()) {
                AAnYcst.eszJ2B0a(this.aXYSYCVY, (String) it3.next());
            }
        }
        this.rjljd6i = n1vNRFSd.f4bPf;
        if (n1vNRFSd.zDWsfFRp.size() > 0) {
            Bundle bundle2 = n1vNRFSd.zDWsfFRp().getBundle("android.car.EXTENSIONS");
            bundle2 = bundle2 == null ? new Bundle() : bundle2;
            Bundle bundle3 = new Bundle(bundle2);
            Bundle bundle4 = new Bundle();
            for (int i12 = 0; i12 < n1vNRFSd.zDWsfFRp.size(); i12++) {
                bundle4.putBundle(Integer.toString(i12), JmXmcSi.eszJ2B0a((O5Z56VT6.MY3jR) n1vNRFSd.zDWsfFRp.get(i12)));
            }
            bundle2.putBundle("invisible_actions", bundle4);
            bundle3.putBundle("invisible_actions", bundle4);
            n1vNRFSd.zDWsfFRp().putBundle("android.car.EXTENSIONS", bundle2);
            this.dUI84.putBundle("android.car.EXTENSIONS", bundle3);
        }
        int i13 = Build.VERSION.SDK_INT;
        Object obj = n1vNRFSd.gOqrBax;
        if (obj != null) {
            RFQ3AA8.eLbhX59K(this.aXYSYCVY, obj);
        }
        this.aXYSYCVY.setExtras(n1vNRFSd.gA0EO);
        LNd998w.ivfTYNl(this.aXYSYCVY, n1vNRFSd.oyaOvpOs);
        RemoteViews remoteViews = n1vNRFSd.ceTXybVl;
        if (remoteViews != null) {
            LNd998w.eLbhX59K(this.aXYSYCVY, remoteViews);
        }
        RemoteViews remoteViews2 = n1vNRFSd.d3penA;
        if (remoteViews2 != null) {
            LNd998w.aXYSYCVY(this.aXYSYCVY, remoteViews2);
        }
        RemoteViews remoteViews3 = n1vNRFSd.f4bPf;
        if (remoteViews3 != null) {
            LNd998w.zDWsfFRp(this.aXYSYCVY, remoteViews3);
        }
        if (i13 >= 26) {
            N1vNRFSd.aXYSYCVY(this.aXYSYCVY, n1vNRFSd.sgXstV);
            N1vNRFSd.ivfTYNl(this.aXYSYCVY, n1vNRFSd.rtsRj);
            N1vNRFSd.osx7Pl0E(this.aXYSYCVY, n1vNRFSd.ydGaB1bU);
            N1vNRFSd.dUI84(this.aXYSYCVY, n1vNRFSd.fIz14cTt);
            N1vNRFSd.zDWsfFRp(this.aXYSYCVY, n1vNRFSd.sVizei);
            if (n1vNRFSd.wtGiK9b) {
                N1vNRFSd.eLbhX59K(this.aXYSYCVY, n1vNRFSd.nyeBEo);
            }
            if (!TextUtils.isEmpty(n1vNRFSd.myMyVU)) {
                this.aXYSYCVY.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i13 >= 28) {
            Iterator it4 = n1vNRFSd.eLbhX59K.iterator();
            while (it4.hasNext()) {
                XbU7b.eszJ2B0a(this.aXYSYCVY, ((RkdvoZ) it4.next()).oZ7qYn());
            }
        }
        int i14 = Build.VERSION.SDK_INT;
        if (i14 >= 29) {
            W7Cnq5.eszJ2B0a(this.aXYSYCVY, n1vNRFSd.rrOpSI);
            W7Cnq5.aXYSYCVY(this.aXYSYCVY, O5Z56VT6.LNd998w.eszJ2B0a(null));
            fc6oya3h.LNd998w lNd998w = n1vNRFSd.aNB31q;
            if (lNd998w != null) {
                W7Cnq5.zDWsfFRp(this.aXYSYCVY, lNd998w.eLbhX59K());
            }
        }
        if (i14 >= 31 && (i10 = n1vNRFSd.m7KrVcu) != 0) {
            GU39Hcg.aXYSYCVY(this.aXYSYCVY, i10);
        }
        if (i14 >= 36) {
            HicDZW.eszJ2B0a(this.aXYSYCVY, n1vNRFSd.dUI84);
        }
        if (n1vNRFSd.yiLiUsMh) {
            if (this.eLbhX59K.eImdmIyv) {
                this.oZ7qYn = 2;
            } else {
                this.oZ7qYn = 1;
            }
            this.aXYSYCVY.setVibrate(null);
            this.aXYSYCVY.setSound(null);
            int i15 = notification.defaults & (-4);
            notification.defaults = i15;
            this.aXYSYCVY.setDefaults(i15);
            if (i14 >= 26) {
                if (TextUtils.isEmpty(this.eLbhX59K.c1pvtY)) {
                    MY3jR.osx7Pl0E(this.aXYSYCVY, "silent");
                }
                N1vNRFSd.zDWsfFRp(this.aXYSYCVY, this.oZ7qYn);
            }
        }
    }

    public static List dUI84(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(((RkdvoZ) it2.next()).dUI84());
        }
        return arrayList;
    }

    public static List ivfTYNl(List list, List list2) {
        if (list == null) {
            return list2;
        }
        if (list2 == null) {
            return list;
        }
        androidx.collection.AAnYcst aAnYcst = new androidx.collection.AAnYcst(list.size() + list2.size());
        aAnYcst.addAll(list);
        aAnYcst.addAll(list2);
        return new ArrayList(aAnYcst);
    }

    public final void aXYSYCVY(O5Z56VT6.MY3jR mY3jR) {
        IconCompat iconCompatZDWsfFRp = mY3jR.zDWsfFRp();
        Notification.Action.Builder builderEszJ2B0a = RFQ3AA8.eszJ2B0a(iconCompatZDWsfFRp != null ? iconCompatZDWsfFRp.bsO5Vo() : null, mY3jR.oZ7qYn(), mY3jR.eszJ2B0a());
        if (mY3jR.ivfTYNl() != null) {
            for (RemoteInput remoteInput : PGzD6265.aXYSYCVY(mY3jR.ivfTYNl())) {
                MY3jR.eLbhX59K(builderEszJ2B0a, remoteInput);
            }
        }
        Bundle bundle = mY3jR.eLbhX59K() != null ? new Bundle(mY3jR.eLbhX59K()) : new Bundle();
        bundle.putBoolean("android.support.allowGeneratedReplies", mY3jR.aXYSYCVY());
        int i10 = Build.VERSION.SDK_INT;
        LNd998w.eszJ2B0a(builderEszJ2B0a, mY3jR.aXYSYCVY());
        bundle.putInt("android.support.action.semanticAction", mY3jR.osx7Pl0E());
        if (i10 >= 28) {
            XbU7b.aXYSYCVY(builderEszJ2B0a, mY3jR.osx7Pl0E());
        }
        if (i10 >= 29) {
            W7Cnq5.eLbhX59K(builderEszJ2B0a, mY3jR.zPJpxWz());
        }
        if (i10 >= 31) {
            GU39Hcg.eszJ2B0a(builderEszJ2B0a, mY3jR.rjljd6i());
        }
        bundle.putBoolean("android.support.action.showsUserInterface", mY3jR.dUI84());
        MY3jR.aXYSYCVY(builderEszJ2B0a, bundle);
        MY3jR.eszJ2B0a(this.aXYSYCVY, MY3jR.zDWsfFRp(builderEszJ2B0a));
    }

    public Notification eLbhX59K() {
        Bundle bundleEszJ2B0a;
        RemoteViews remoteViewsOsx7Pl0E;
        RemoteViews remoteViewsZDWsfFRp;
        O5Z56VT6.HicDZW hicDZW = this.eLbhX59K.rJCQt16;
        if (hicDZW != null) {
            hicDZW.aXYSYCVY(this);
        }
        RemoteViews remoteViewsIvfTYNl = hicDZW != null ? hicDZW.ivfTYNl(this) : null;
        Notification notificationZDWsfFRp = zDWsfFRp();
        if (remoteViewsIvfTYNl != null) {
            notificationZDWsfFRp.contentView = remoteViewsIvfTYNl;
        } else {
            RemoteViews remoteViews = this.eLbhX59K.ceTXybVl;
            if (remoteViews != null) {
                notificationZDWsfFRp.contentView = remoteViews;
            }
        }
        if (hicDZW != null && (remoteViewsZDWsfFRp = hicDZW.zDWsfFRp(this)) != null) {
            notificationZDWsfFRp.bigContentView = remoteViewsZDWsfFRp;
        }
        if (hicDZW != null && (remoteViewsOsx7Pl0E = this.eLbhX59K.rJCQt16.osx7Pl0E(this)) != null) {
            notificationZDWsfFRp.headsUpContentView = remoteViewsOsx7Pl0E;
        }
        if (hicDZW != null && (bundleEszJ2B0a = O5Z56VT6.eszJ2B0a(notificationZDWsfFRp)) != null) {
            hicDZW.eszJ2B0a(bundleEszJ2B0a);
        }
        return notificationZDWsfFRp;
    }

    @Override // ypmo8tp.NUIvmoc
    public Notification.Builder eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public final void oZ7qYn(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    public Context osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public Notification zDWsfFRp() {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.aXYSYCVY.build();
        }
        Notification notificationBuild = this.aXYSYCVY.build();
        if (this.oZ7qYn != 0) {
            if (MY3jR.ivfTYNl(notificationBuild) != null && (notificationBuild.flags & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 && this.oZ7qYn == 2) {
                oZ7qYn(notificationBuild);
            }
            if (MY3jR.ivfTYNl(notificationBuild) != null && (notificationBuild.flags & ConstantsKt.MINIMUM_BLOCK_SIZE) == 0 && this.oZ7qYn == 1) {
                oZ7qYn(notificationBuild);
            }
        }
        return notificationBuild;
    }
}
