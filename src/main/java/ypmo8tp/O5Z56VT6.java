package ypmo8tp;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import com.paytm.network.download.FileDownloaderDefaultValues;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import net.one97.paytm.scanner.database.PaytmDbTables$EventLogColumns;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class O5Z56VT6 {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class AAnYcst extends HicDZW {
        public boolean dUI84;
        public IconCompat ivfTYNl;
        public CharSequence oZ7qYn;
        public IconCompat osx7Pl0E;
        public boolean rjljd6i;

        /* JADX INFO: renamed from: ypmo8tp.O5Z56VT6$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static class C2368AAnYcst {
            public static void aXYSYCVY(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
                bigPictureStyle.setContentDescription(charSequence);
            }

            public static void eLbhX59K(Notification.BigPictureStyle bigPictureStyle, boolean z10) {
                bigPictureStyle.showBigPictureWhenCollapsed(z10);
            }

            public static void eszJ2B0a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigPicture(icon);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static class MY3jR {
            public static void eszJ2B0a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigLargeIcon(icon);
            }
        }

        @Override // ypmo8tp.O5Z56VT6.HicDZW
        public void aXYSYCVY(NUIvmoc nUIvmoc) {
            Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(nUIvmoc.eszJ2B0a()).setBigContentTitle(this.aXYSYCVY);
            IconCompat iconCompat = this.ivfTYNl;
            if (iconCompat != null) {
                if (Build.VERSION.SDK_INT >= 31) {
                    C2368AAnYcst.eszJ2B0a(bigContentTitle, this.ivfTYNl.sMxPLer(nUIvmoc instanceof AXWzg4r ? ((AXWzg4r) nUIvmoc).osx7Pl0E() : null));
                } else if (iconCompat.mTWLV() == 1) {
                    bigContentTitle = bigContentTitle.bigPicture(this.ivfTYNl.q1ORKN());
                }
            }
            if (this.dUI84) {
                if (this.osx7Pl0E == null) {
                    bigContentTitle.bigLargeIcon((Bitmap) null);
                } else {
                    MY3jR.eszJ2B0a(bigContentTitle, this.osx7Pl0E.sMxPLer(nUIvmoc instanceof AXWzg4r ? ((AXWzg4r) nUIvmoc).osx7Pl0E() : null));
                }
            }
            if (this.zDWsfFRp) {
                bigContentTitle.setSummaryText(this.eLbhX59K);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                C2368AAnYcst.eLbhX59K(bigContentTitle, this.rjljd6i);
                C2368AAnYcst.aXYSYCVY(bigContentTitle, this.oZ7qYn);
            }
        }

        @Override // ypmo8tp.O5Z56VT6.HicDZW
        public String eLbhX59K() {
            return "androidx.core.app.NotificationCompat$BigPictureStyle";
        }

        public AAnYcst oZ7qYn(Bitmap bitmap) {
            this.osx7Pl0E = bitmap == null ? null : IconCompat.dUI84(bitmap);
            this.dUI84 = true;
            return this;
        }

        public AAnYcst qLLw0g(CharSequence charSequence) {
            this.eLbhX59K = N1vNRFSd.osx7Pl0E(charSequence);
            this.zDWsfFRp = true;
            return this;
        }

        public AAnYcst rjljd6i(Icon icon) {
            this.osx7Pl0E = icon == null ? null : IconCompat.eLbhX59K(icon);
            this.dUI84 = true;
            return this;
        }

        public AAnYcst zPJpxWz(Bitmap bitmap) {
            this.ivfTYNl = bitmap == null ? null : IconCompat.dUI84(bitmap);
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class HicDZW {
        public CharSequence aXYSYCVY;
        public CharSequence eLbhX59K;
        public N1vNRFSd eszJ2B0a;
        public boolean zDWsfFRp = false;

        public abstract void aXYSYCVY(NUIvmoc nUIvmoc);

        public void dUI84(N1vNRFSd n1vNRFSd) {
            if (this.eszJ2B0a != n1vNRFSd) {
                this.eszJ2B0a = n1vNRFSd;
                if (n1vNRFSd != null) {
                    n1vNRFSd.ceTXybVl(this);
                }
            }
        }

        public String eLbhX59K() {
            return null;
        }

        public void eszJ2B0a(Bundle bundle) {
            if (this.zDWsfFRp) {
                bundle.putCharSequence("android.summaryText", this.eLbhX59K);
            }
            CharSequence charSequence = this.aXYSYCVY;
            if (charSequence != null) {
                bundle.putCharSequence("android.title.big", charSequence);
            }
            String strELbhX59K = eLbhX59K();
            if (strELbhX59K != null) {
                bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", strELbhX59K);
            }
        }

        public RemoteViews ivfTYNl(NUIvmoc nUIvmoc) {
            return null;
        }

        public RemoteViews osx7Pl0E(NUIvmoc nUIvmoc) {
            return null;
        }

        public RemoteViews zDWsfFRp(NUIvmoc nUIvmoc) {
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public static Notification.BubbleMetadata eszJ2B0a(LNd998w lNd998w) {
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class MY3jR {
        public IconCompat aXYSYCVY;
        public final int dUI84;
        public final PGzD6265[] eLbhX59K;
        public final Bundle eszJ2B0a;
        public boolean ivfTYNl;
        public final boolean oZ7qYn;
        public boolean osx7Pl0E;
        public boolean q1ORKN;
        public PendingIntent qLLw0g;
        public int rjljd6i;
        public final PGzD6265[] zDWsfFRp;
        public CharSequence zPJpxWz;

        /* JADX INFO: renamed from: ypmo8tp.O5Z56VT6$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2369MY3jR {
            public final CharSequence aXYSYCVY;
            public int dUI84;
            public final PendingIntent eLbhX59K;
            public final IconCompat eszJ2B0a;
            public final Bundle ivfTYNl;
            public boolean oZ7qYn;
            public ArrayList osx7Pl0E;
            public boolean rjljd6i;
            public boolean zDWsfFRp;
            public boolean zPJpxWz;

            public C2369MY3jR(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
                this(i10 != 0 ? IconCompat.qLLw0g(null, "", i10) : null, charSequence, pendingIntent, new Bundle(), null, true, 0, true, false, false);
            }

            public final void aXYSYCVY() {
                if (this.rjljd6i && this.eLbhX59K == null) {
                    throw new NullPointerException("Contextual Actions must contain a valid PendingIntent");
                }
            }

            public MY3jR eszJ2B0a() {
                aXYSYCVY();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = this.osx7Pl0E;
                if (arrayList3 != null) {
                    Iterator it2 = arrayList3.iterator();
                    if (it2.hasNext()) {
                        android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
                        throw null;
                    }
                }
                return new MY3jR(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.ivfTYNl, arrayList2.isEmpty() ? null : (PGzD6265[]) arrayList2.toArray(new PGzD6265[arrayList2.size()]), arrayList.isEmpty() ? null : (PGzD6265[]) arrayList.toArray(new PGzD6265[arrayList.size()]), this.zDWsfFRp, this.dUI84, this.oZ7qYn, this.rjljd6i, this.zPJpxWz);
            }

            public C2369MY3jR(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, PGzD6265[] pGzD6265Arr, boolean z10, int i10, boolean z11, boolean z12, boolean z13) {
                this.zDWsfFRp = true;
                this.oZ7qYn = true;
                this.eszJ2B0a = iconCompat;
                this.aXYSYCVY = N1vNRFSd.osx7Pl0E(charSequence);
                this.eLbhX59K = pendingIntent;
                this.ivfTYNl = bundle;
                this.osx7Pl0E = pGzD6265Arr == null ? null : new ArrayList(Arrays.asList(pGzD6265Arr));
                this.zDWsfFRp = z10;
                this.dUI84 = i10;
                this.oZ7qYn = z11;
                this.rjljd6i = z12;
                this.zPJpxWz = z13;
            }
        }

        public MY3jR(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i10 != 0 ? IconCompat.qLLw0g(null, "", i10) : null, charSequence, pendingIntent);
        }

        public boolean aXYSYCVY() {
            return this.ivfTYNl;
        }

        public boolean dUI84() {
            return this.osx7Pl0E;
        }

        public Bundle eLbhX59K() {
            return this.eszJ2B0a;
        }

        public PendingIntent eszJ2B0a() {
            return this.qLLw0g;
        }

        public PGzD6265[] ivfTYNl() {
            return this.eLbhX59K;
        }

        public CharSequence oZ7qYn() {
            return this.zPJpxWz;
        }

        public int osx7Pl0E() {
            return this.dUI84;
        }

        public boolean rjljd6i() {
            return this.q1ORKN;
        }

        public IconCompat zDWsfFRp() {
            int i10;
            if (this.aXYSYCVY == null && (i10 = this.rjljd6i) != 0) {
                this.aXYSYCVY = IconCompat.qLLw0g(null, "", i10);
            }
            return this.aXYSYCVY;
        }

        public boolean zPJpxWz() {
            return this.oZ7qYn;
        }

        public MY3jR(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), null, null, true, 0, true, false, false);
        }

        public MY3jR(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, PGzD6265[] pGzD6265Arr, PGzD6265[] pGzD6265Arr2, boolean z10, int i10, boolean z11, boolean z12, boolean z13) {
            this.osx7Pl0E = true;
            this.aXYSYCVY = iconCompat;
            if (iconCompat != null && iconCompat.mTWLV() == 2) {
                this.rjljd6i = iconCompat.uTIfLNK0();
            }
            this.zPJpxWz = N1vNRFSd.osx7Pl0E(charSequence);
            this.qLLw0g = pendingIntent;
            this.eszJ2B0a = bundle == null ? new Bundle() : bundle;
            this.eLbhX59K = pGzD6265Arr;
            this.zDWsfFRp = pGzD6265Arr2;
            this.ivfTYNl = z10;
            this.dUI84 = i10;
            this.osx7Pl0E = z11;
            this.oZ7qYn = z12;
            this.q1ORKN = z13;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 extends HicDZW {
        public CharSequence ivfTYNl;

        @Override // ypmo8tp.O5Z56VT6.HicDZW
        public void aXYSYCVY(NUIvmoc nUIvmoc) {
            Notification.BigTextStyle bigTextStyleBigText = new Notification.BigTextStyle(nUIvmoc.eszJ2B0a()).setBigContentTitle(this.aXYSYCVY).bigText(this.ivfTYNl);
            if (this.zDWsfFRp) {
                bigTextStyleBigText.setSummaryText(this.eLbhX59K);
            }
        }

        @Override // ypmo8tp.O5Z56VT6.HicDZW
        public String eLbhX59K() {
            return "androidx.core.app.NotificationCompat$BigTextStyle";
        }

        @Override // ypmo8tp.O5Z56VT6.HicDZW
        public void eszJ2B0a(Bundle bundle) {
            super.eszJ2B0a(bundle);
        }

        public RFQ3AA8 oZ7qYn(CharSequence charSequence) {
            this.ivfTYNl = N1vNRFSd.osx7Pl0E(charSequence);
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class W7Cnq5 extends HicDZW {
        public ArrayList ivfTYNl = new ArrayList();

        @Override // ypmo8tp.O5Z56VT6.HicDZW
        public void aXYSYCVY(NUIvmoc nUIvmoc) {
            Notification.InboxStyle bigContentTitle = new Notification.InboxStyle(nUIvmoc.eszJ2B0a()).setBigContentTitle(this.aXYSYCVY);
            if (this.zDWsfFRp) {
                bigContentTitle.setSummaryText(this.eLbhX59K);
            }
            Iterator it2 = this.ivfTYNl.iterator();
            while (it2.hasNext()) {
                bigContentTitle.addLine((CharSequence) it2.next());
            }
        }

        @Override // ypmo8tp.O5Z56VT6.HicDZW
        public String eLbhX59K() {
            return "androidx.core.app.NotificationCompat$InboxStyle";
        }

        public W7Cnq5 oZ7qYn(CharSequence charSequence) {
            this.eLbhX59K = N1vNRFSd.osx7Pl0E(charSequence);
            this.zDWsfFRp = true;
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class XbU7b extends HicDZW {

        /* JADX INFO: compiled from: Obfuscated */
        public static class MY3jR {
            public static Notification.Style eszJ2B0a() {
                return new Notification.DecoratedCustomViewStyle();
            }
        }

        @Override // ypmo8tp.O5Z56VT6.HicDZW
        public void aXYSYCVY(NUIvmoc nUIvmoc) {
            nUIvmoc.eszJ2B0a().setStyle(MY3jR.eszJ2B0a());
        }

        @Override // ypmo8tp.O5Z56VT6.HicDZW
        public String eLbhX59K() {
            return "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle";
        }

        @Override // ypmo8tp.O5Z56VT6.HicDZW
        public RemoteViews ivfTYNl(NUIvmoc nUIvmoc) {
            return null;
        }

        @Override // ypmo8tp.O5Z56VT6.HicDZW
        public RemoteViews osx7Pl0E(NUIvmoc nUIvmoc) {
            return null;
        }

        @Override // ypmo8tp.O5Z56VT6.HicDZW
        public RemoteViews zDWsfFRp(NUIvmoc nUIvmoc) {
            return null;
        }
    }

    public static Bitmap aXYSYCVY(Context context, Bitmap bitmap) {
        if (bitmap == null || Build.VERSION.SDK_INT >= 27) {
            return bitmap;
        }
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(qojn7z.AAnYcst.compat_notification_large_icon_max_width);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(qojn7z.AAnYcst.compat_notification_large_icon_max_height);
        if (bitmap.getWidth() <= dimensionPixelSize && bitmap.getHeight() <= dimensionPixelSize2) {
            return bitmap;
        }
        double dMin = Math.min(((double) dimensionPixelSize) / ((double) Math.max(1, bitmap.getWidth())), ((double) dimensionPixelSize2) / ((double) Math.max(1, bitmap.getHeight())));
        return Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dMin), (int) Math.ceil(((double) bitmap.getHeight()) * dMin), true);
    }

    public static Bundle eszJ2B0a(Notification notification) {
        return notification.extras;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd {
        public fc6oya3h.LNd998w aNB31q;
        public ArrayList aXYSYCVY;
        public int bsO5Vo;
        public ArrayList bzHsCEa;
        public String c1pvtY;
        public RemoteViews ceTXybVl;
        public RemoteViews d3penA;
        public String dUI84;
        public boolean eImdmIyv;
        public ArrayList eLbhX59K;
        public boolean eTQUrp;
        public Notification egsKh;
        public Context eszJ2B0a;
        public RemoteViews f4bPf;
        public long fIz14cTt;
        public int fk0tr;
        public Bundle gA0EO;
        public Object gOqrBax;
        public Notification hOK23P5;
        public CharSequence ivfTYNl;
        public CharSequence jAM6dcNA;
        public String jdF33N;
        public int m7KrVcu;
        public String mK94T;
        public boolean mTWLV;
        public String myMyVU;
        public int n84TFkA9;
        public boolean nyeBEo;
        public PendingIntent oZ7qYn;
        public CharSequence osx7Pl0E;
        public CharSequence[] oyaOvpOs;
        public CharSequence q1ORKN;
        public IconCompat qLLw0g;
        public HicDZW rJCQt16;
        public PendingIntent rjljd6i;
        public boolean rrOpSI;
        public CharSequence rtsRj;
        public boolean sMxPLer;
        public int sVizei;
        public int sgXstV;
        public int uTIfLNK0;
        public int uYRSwDm;
        public boolean wtGiK9b;
        public String ydGaB1bU;
        public boolean yiLiUsMh;
        public boolean yxejkub;
        public int z3luKc;
        public ArrayList zDWsfFRp;
        public RemoteViews zPJpxWz;

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes7.dex */
        public static class MY3jR {
            public static AudioAttributes.Builder aXYSYCVY() {
                return new AudioAttributes.Builder();
            }

            public static AudioAttributes.Builder eLbhX59K(AudioAttributes.Builder builder, int i10) {
                return builder.setContentType(i10);
            }

            public static AudioAttributes eszJ2B0a(AudioAttributes.Builder builder) {
                return builder.build();
            }

            public static AudioAttributes.Builder zDWsfFRp(AudioAttributes.Builder builder, int i10) {
                return builder.setUsage(i10);
            }
        }

        public N1vNRFSd(Context context, String str) {
            this.aXYSYCVY = new ArrayList();
            this.eLbhX59K = new ArrayList();
            this.zDWsfFRp = new ArrayList();
            this.yxejkub = true;
            this.eTQUrp = false;
            this.fk0tr = 0;
            this.z3luKc = 0;
            this.sgXstV = 0;
            this.sVizei = 0;
            this.m7KrVcu = 0;
            Notification notification = new Notification();
            this.hOK23P5 = notification;
            this.eszJ2B0a = context;
            this.myMyVU = str;
            notification.when = System.currentTimeMillis();
            this.hOK23P5.audioStreamType = -1;
            this.uYRSwDm = 0;
            this.bzHsCEa = new ArrayList();
            this.rrOpSI = true;
        }

        public static CharSequence osx7Pl0E(CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, FileDownloaderDefaultValues.BUFFER_SIZE) : charSequence;
        }

        public N1vNRFSd aNB31q(long j10) {
            this.hOK23P5.when = j10;
            return this;
        }

        public N1vNRFSd aXYSYCVY(MY3jR mY3jR) {
            if (mY3jR != null) {
                this.aXYSYCVY.add(mY3jR);
            }
            return this;
        }

        public N1vNRFSd bsO5Vo(String str) {
            this.c1pvtY = str;
            return this;
        }

        public N1vNRFSd c1pvtY(Bitmap bitmap) {
            this.qLLw0g = bitmap == null ? null : IconCompat.dUI84(O5Z56VT6.aXYSYCVY(this.eszJ2B0a, bitmap));
            return this;
        }

        public N1vNRFSd ceTXybVl(HicDZW hicDZW) {
            if (this.rJCQt16 != hicDZW) {
                this.rJCQt16 = hicDZW;
                if (hicDZW != null) {
                    hicDZW.dUI84(this);
                }
            }
            return this;
        }

        public N1vNRFSd d3penA(CharSequence charSequence) {
            this.jAM6dcNA = osx7Pl0E(charSequence);
            return this;
        }

        public N1vNRFSd dUI84(boolean z10) {
            n84TFkA9(16, z10);
            return this;
        }

        public N1vNRFSd eImdmIyv(int i10, int i11, int i12) {
            Notification notification = this.hOK23P5;
            notification.ledARGB = i10;
            notification.ledOnMS = i11;
            notification.ledOffMS = i12;
            notification.flags = ((i11 == 0 || i12 == 0) ? 0 : 1) | (notification.flags & (-2));
            return this;
        }

        public Notification eLbhX59K() {
            return new AXWzg4r(this).eLbhX59K();
        }

        public N1vNRFSd eTQUrp(int i10) {
            this.uTIfLNK0 = i10;
            return this;
        }

        public N1vNRFSd egsKh(Uri uri) {
            Notification notification = this.hOK23P5;
            notification.sound = uri;
            notification.audioStreamType = -1;
            AudioAttributes.Builder builderZDWsfFRp = MY3jR.zDWsfFRp(MY3jR.eLbhX59K(MY3jR.aXYSYCVY(), 4), 5);
            this.hOK23P5.audioAttributes = MY3jR.eszJ2B0a(builderZDWsfFRp);
            return this;
        }

        public N1vNRFSd eszJ2B0a(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
            this.aXYSYCVY.add(new MY3jR(i10, charSequence, pendingIntent));
            return this;
        }

        public N1vNRFSd f4bPf(CharSequence charSequence) {
            this.hOK23P5.tickerText = osx7Pl0E(charSequence);
            return this;
        }

        public N1vNRFSd fk0tr(boolean z10) {
            this.yiLiUsMh = z10;
            return this;
        }

        public N1vNRFSd gA0EO(boolean z10) {
            this.yxejkub = z10;
            return this;
        }

        public Notification ivfTYNl() {
            return eLbhX59K();
        }

        public N1vNRFSd jAM6dcNA(RemoteViews remoteViews) {
            this.f4bPf = remoteViews;
            return this;
        }

        public N1vNRFSd jdF33N(int i10) {
            this.uYRSwDm = i10;
            return this;
        }

        public N1vNRFSd mK94T(boolean z10) {
            this.eTQUrp = z10;
            return this;
        }

        public N1vNRFSd mTWLV(RemoteViews remoteViews) {
            this.d3penA = remoteViews;
            return this;
        }

        public N1vNRFSd myMyVU(boolean z10) {
            this.mTWLV = z10;
            return this;
        }

        public final void n84TFkA9(int i10, boolean z10) {
            if (z10) {
                Notification notification = this.hOK23P5;
                notification.flags = i10 | notification.flags;
            } else {
                Notification notification2 = this.hOK23P5;
                notification2.flags = (~i10) & notification2.flags;
            }
        }

        public N1vNRFSd nyeBEo(boolean z10) {
            n84TFkA9(2, z10);
            return this;
        }

        public N1vNRFSd oZ7qYn(String str) {
            this.jdF33N = str;
            return this;
        }

        public N1vNRFSd oyaOvpOs(PendingIntent pendingIntent) {
            this.hOK23P5.deleteIntent = pendingIntent;
            return this;
        }

        public N1vNRFSd q1ORKN(RemoteViews remoteViews) {
            this.hOK23P5.contentView = remoteViews;
            return this;
        }

        public N1vNRFSd qLLw0g(boolean z10) {
            this.nyeBEo = z10;
            this.wtGiK9b = true;
            return this;
        }

        public N1vNRFSd rJCQt16(RemoteViews remoteViews) {
            this.ceTXybVl = remoteViews;
            return this;
        }

        public N1vNRFSd rjljd6i(String str) {
            this.myMyVU = str;
            return this;
        }

        public N1vNRFSd rtsRj(int i10) {
            Notification notification = this.hOK23P5;
            notification.defaults = i10;
            if ((i10 & 4) != 0) {
                notification.flags |= 1;
            }
            return this;
        }

        public N1vNRFSd sMxPLer(boolean z10) {
            this.eImdmIyv = z10;
            return this;
        }

        public N1vNRFSd sgXstV(long[] jArr) {
            this.hOK23P5.vibrate = jArr;
            return this;
        }

        public N1vNRFSd uTIfLNK0(PendingIntent pendingIntent) {
            this.oZ7qYn = pendingIntent;
            return this;
        }

        public N1vNRFSd uYRSwDm(CharSequence charSequence) {
            this.osx7Pl0E = osx7Pl0E(charSequence);
            return this;
        }

        public N1vNRFSd wtGiK9b(boolean z10) {
            n84TFkA9(8, z10);
            return this;
        }

        public N1vNRFSd ydGaB1bU(int i10) {
            this.z3luKc = i10;
            return this;
        }

        public N1vNRFSd yxejkub(CharSequence charSequence) {
            this.ivfTYNl = osx7Pl0E(charSequence);
            return this;
        }

        public N1vNRFSd z3luKc(int i10) {
            this.hOK23P5.icon = i10;
            return this;
        }

        public Bundle zDWsfFRp() {
            if (this.gA0EO == null) {
                this.gA0EO = new Bundle();
            }
            return this.gA0EO;
        }

        public N1vNRFSd zPJpxWz(int i10) {
            this.fk0tr = i10;
            return this;
        }

        public N1vNRFSd(Context context) {
            this(context, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class GU39Hcg extends HicDZW {
        public RkdvoZ dUI84;
        public CharSequence oZ7qYn;
        public Boolean rjljd6i;
        public final List ivfTYNl = new ArrayList();
        public final List osx7Pl0E = new ArrayList();

        /* JADX INFO: compiled from: Obfuscated */
        public static class AAnYcst {
            public static Notification.MessagingStyle eszJ2B0a(Notification.MessagingStyle messagingStyle, Notification.MessagingStyle.Message message) {
                return messagingStyle.addHistoricMessage(message);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static class MY3jR {
            public static Notification.MessagingStyle aXYSYCVY(CharSequence charSequence) {
                return new Notification.MessagingStyle(charSequence);
            }

            public static Notification.MessagingStyle eLbhX59K(Notification.MessagingStyle messagingStyle, CharSequence charSequence) {
                return messagingStyle.setConversationTitle(charSequence);
            }

            public static Notification.MessagingStyle eszJ2B0a(Notification.MessagingStyle messagingStyle, Notification.MessagingStyle.Message message) {
                return messagingStyle.addMessage(message);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static class RFQ3AA8 {
            public static Notification.MessagingStyle aXYSYCVY(Notification.MessagingStyle messagingStyle, boolean z10) {
                return messagingStyle.setGroupConversation(z10);
            }

            public static Notification.MessagingStyle eszJ2B0a(Person person) {
                return new Notification.MessagingStyle(person);
            }
        }

        public GU39Hcg(RkdvoZ rkdvoZ) {
            if (TextUtils.isEmpty(rkdvoZ.eLbhX59K())) {
                throw new IllegalArgumentException("User's name must not be empty.");
            }
            this.dUI84 = rkdvoZ;
        }

        @Override // ypmo8tp.O5Z56VT6.HicDZW
        public void aXYSYCVY(NUIvmoc nUIvmoc) {
            qLLw0g(rjljd6i());
            Notification.MessagingStyle messagingStyleEszJ2B0a = Build.VERSION.SDK_INT >= 28 ? RFQ3AA8.eszJ2B0a(this.dUI84.oZ7qYn()) : MY3jR.aXYSYCVY(this.dUI84.eLbhX59K());
            Iterator it2 = this.ivfTYNl.iterator();
            while (it2.hasNext()) {
                MY3jR.eszJ2B0a(messagingStyleEszJ2B0a, ((LNd998w) it2.next()).oZ7qYn());
            }
            if (Build.VERSION.SDK_INT >= 26) {
                Iterator it3 = this.osx7Pl0E.iterator();
                while (it3.hasNext()) {
                    AAnYcst.eszJ2B0a(messagingStyleEszJ2B0a, ((LNd998w) it3.next()).oZ7qYn());
                }
            }
            if (this.rjljd6i.booleanValue() || Build.VERSION.SDK_INT >= 28) {
                MY3jR.eLbhX59K(messagingStyleEszJ2B0a, this.oZ7qYn);
            }
            if (Build.VERSION.SDK_INT >= 28) {
                RFQ3AA8.aXYSYCVY(messagingStyleEszJ2B0a, this.rjljd6i.booleanValue());
            }
            messagingStyleEszJ2B0a.setBuilder(nUIvmoc.eszJ2B0a());
        }

        @Override // ypmo8tp.O5Z56VT6.HicDZW
        public String eLbhX59K() {
            return "androidx.core.app.NotificationCompat$MessagingStyle";
        }

        @Override // ypmo8tp.O5Z56VT6.HicDZW
        public void eszJ2B0a(Bundle bundle) {
            super.eszJ2B0a(bundle);
            bundle.putCharSequence("android.selfDisplayName", this.dUI84.eLbhX59K());
            bundle.putBundle("android.messagingStyleUser", this.dUI84.rjljd6i());
            bundle.putCharSequence("android.hiddenConversationTitle", this.oZ7qYn);
            if (this.oZ7qYn != null && this.rjljd6i.booleanValue()) {
                bundle.putCharSequence("android.conversationTitle", this.oZ7qYn);
            }
            if (!this.ivfTYNl.isEmpty()) {
                bundle.putParcelableArray("android.messages", LNd998w.eszJ2B0a(this.ivfTYNl));
            }
            if (!this.osx7Pl0E.isEmpty()) {
                bundle.putParcelableArray("android.messages.historic", LNd998w.eszJ2B0a(this.osx7Pl0E));
            }
            Boolean bool = this.rjljd6i;
            if (bool != null) {
                bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
            }
        }

        public GU39Hcg oZ7qYn(LNd998w lNd998w) {
            if (lNd998w != null) {
                this.ivfTYNl.add(lNd998w);
                if (this.ivfTYNl.size() > 25) {
                    this.ivfTYNl.remove(0);
                }
            }
            return this;
        }

        public GU39Hcg qLLw0g(boolean z10) {
            this.rjljd6i = Boolean.valueOf(z10);
            return this;
        }

        public boolean rjljd6i() {
            N1vNRFSd n1vNRFSd = this.eszJ2B0a;
            if (n1vNRFSd != null && n1vNRFSd.eszJ2B0a.getApplicationInfo().targetSdkVersion < 28 && this.rjljd6i == null) {
                return this.oZ7qYn != null;
            }
            Boolean bool = this.rjljd6i;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }

        public GU39Hcg zPJpxWz(CharSequence charSequence) {
            this.oZ7qYn = charSequence;
            return this;
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w {
            public final long aXYSYCVY;
            public final RkdvoZ eLbhX59K;
            public final CharSequence eszJ2B0a;
            public String ivfTYNl;
            public Uri osx7Pl0E;
            public Bundle zDWsfFRp = new Bundle();

            /* JADX INFO: compiled from: Obfuscated */
            public static class MY3jR {
                public static Notification.MessagingStyle.Message aXYSYCVY(Notification.MessagingStyle.Message message, String str, Uri uri) {
                    return message.setData(str, uri);
                }

                public static Notification.MessagingStyle.Message eszJ2B0a(CharSequence charSequence, long j10, CharSequence charSequence2) {
                    return new Notification.MessagingStyle.Message(charSequence, j10, charSequence2);
                }
            }

            public LNd998w(CharSequence charSequence, long j10, RkdvoZ rkdvoZ) {
                this.eszJ2B0a = charSequence;
                this.aXYSYCVY = j10;
                this.eLbhX59K = rkdvoZ;
            }

            public static Bundle[] eszJ2B0a(List list) {
                Bundle[] bundleArr = new Bundle[list.size()];
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    bundleArr[i10] = ((LNd998w) list.get(i10)).rjljd6i();
                }
                return bundleArr;
            }

            public String aXYSYCVY() {
                return this.ivfTYNl;
            }

            public LNd998w dUI84(String str, Uri uri) {
                this.ivfTYNl = str;
                this.osx7Pl0E = uri;
                return this;
            }

            public Uri eLbhX59K() {
                return this.osx7Pl0E;
            }

            public CharSequence ivfTYNl() {
                return this.eszJ2B0a;
            }

            public Notification.MessagingStyle.Message oZ7qYn() {
                Notification.MessagingStyle.Message messageEszJ2B0a;
                RkdvoZ rkdvoZZDWsfFRp = zDWsfFRp();
                if (Build.VERSION.SDK_INT >= 28) {
                    messageEszJ2B0a = AAnYcst.aXYSYCVY(ivfTYNl(), osx7Pl0E(), rkdvoZZDWsfFRp != null ? rkdvoZZDWsfFRp.oZ7qYn() : null);
                } else {
                    messageEszJ2B0a = MY3jR.eszJ2B0a(ivfTYNl(), osx7Pl0E(), rkdvoZZDWsfFRp != null ? rkdvoZZDWsfFRp.eLbhX59K() : null);
                }
                if (aXYSYCVY() != null) {
                    MY3jR.aXYSYCVY(messageEszJ2B0a, aXYSYCVY(), eLbhX59K());
                }
                return messageEszJ2B0a;
            }

            public long osx7Pl0E() {
                return this.aXYSYCVY;
            }

            public final Bundle rjljd6i() {
                Bundle bundle = new Bundle();
                CharSequence charSequence = this.eszJ2B0a;
                if (charSequence != null) {
                    bundle.putCharSequence("text", charSequence);
                }
                bundle.putLong(PaytmDbTables$EventLogColumns.COLUMN_TIME, this.aXYSYCVY);
                RkdvoZ rkdvoZ = this.eLbhX59K;
                if (rkdvoZ != null) {
                    bundle.putCharSequence("sender", rkdvoZ.eLbhX59K());
                    if (Build.VERSION.SDK_INT >= 28) {
                        bundle.putParcelable("sender_person", AAnYcst.eszJ2B0a(this.eLbhX59K.oZ7qYn()));
                    } else {
                        bundle.putBundle("person", this.eLbhX59K.rjljd6i());
                    }
                }
                String str = this.ivfTYNl;
                if (str != null) {
                    bundle.putString("type", str);
                }
                Uri uri = this.osx7Pl0E;
                if (uri != null) {
                    bundle.putParcelable("uri", uri);
                }
                Bundle bundle2 = this.zDWsfFRp;
                if (bundle2 != null) {
                    bundle.putBundle(p497q7.SFMiYa.EXTRAS, bundle2);
                }
                return bundle;
            }

            public RkdvoZ zDWsfFRp() {
                return this.eLbhX59K;
            }

            /* JADX INFO: compiled from: Obfuscated */
            public static class AAnYcst {
                public static Notification.MessagingStyle.Message aXYSYCVY(CharSequence charSequence, long j10, Person person) {
                    return new Notification.MessagingStyle.Message(charSequence, j10, person);
                }

                public static Parcelable eszJ2B0a(Person person) {
                    return person;
                }
            }
        }
    }
}
