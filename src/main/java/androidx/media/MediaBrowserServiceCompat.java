package androidx.media;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.media.browse.MediaBrowser;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.service.media.MediaBrowserService;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MediaBrowserServiceCompat extends Service {
    public static final boolean pz7TsV = Log.isLoggable("MBServiceCompat", 3);
    public W7Cnq5 njNibPNp;
    public MediaSessionCompat.Token vskcqLTQ;
    public XbU7b xINpNt2d;
    public final XbU7b vo5p9AUA = new XbU7b("android.media.session.MediaController", -1, -1, null, null);
    public final ArrayList gmzPK = new ArrayList();
    public final androidx.collection.MY3jR zYD7SXW6 = new androidx.collection.MY3jR();
    public final Gyx10a fdmP9GD = new Gyx10a();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends Bv3FS {
        public final /* synthetic */ ResultReceiver osx7Pl0E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Object obj, ResultReceiver resultReceiver) {
            super(obj);
            this.osx7Pl0E = resultReceiver;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.Bv3FS
        /* JADX INFO: renamed from: oZ7qYn, reason: merged with bridge method [inline-methods] */
        public void zDWsfFRp(MediaBrowserCompat.MediaItem mediaItem) {
            if ((eszJ2B0a() & 2) != 0) {
                this.osx7Pl0E.aXYSYCVY(-1, null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putParcelable("media_item", mediaItem);
            this.osx7Pl0E.aXYSYCVY(0, bundle);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Bv3FS {
        public boolean aXYSYCVY;
        public boolean eLbhX59K;
        public final Object eszJ2B0a;
        public int ivfTYNl;
        public boolean zDWsfFRp;

        public Bv3FS(Object obj) {
            this.eszJ2B0a = obj;
        }

        public boolean aXYSYCVY() {
            return this.aXYSYCVY || this.eLbhX59K || this.zDWsfFRp;
        }

        public void dUI84(int i10) {
            this.ivfTYNl = i10;
        }

        public void eLbhX59K(Bundle bundle) {
            throw new UnsupportedOperationException("It is not supported to send an error for " + this.eszJ2B0a);
        }

        public int eszJ2B0a() {
            return this.ivfTYNl;
        }

        public void ivfTYNl(Bundle bundle) {
            if (!this.eLbhX59K && !this.zDWsfFRp) {
                this.zDWsfFRp = true;
                eLbhX59K(bundle);
            } else {
                throw new IllegalStateException("sendError() called when either sendResult() or sendError() had already been called for: " + this.eszJ2B0a);
            }
        }

        public void osx7Pl0E(Object obj) {
            if (!this.eLbhX59K && !this.zDWsfFRp) {
                this.eLbhX59K = true;
                zDWsfFRp(obj);
            } else {
                throw new IllegalStateException("sendResult() called when either sendResult() or sendError() had already been called for: " + this.eszJ2B0a);
            }
        }

        public abstract void zDWsfFRp(Object obj);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg implements W7Cnq5 {
        public MediaBrowserService aXYSYCVY;
        public Messenger eLbhX59K;
        public final List eszJ2B0a = new ArrayList();

        /* JADX INFO: compiled from: Obfuscated */
        public class AAnYcst extends MediaBrowserService {
            public AAnYcst(Context context) {
                attachBaseContext(context);
            }

            @Override // android.service.media.MediaBrowserService
            public MediaBrowserService.BrowserRoot onGetRoot(String str, int i10, Bundle bundle) {
                MediaSessionCompat.eszJ2B0a(bundle);
                N1vNRFSd n1vNRFSdAXYSYCVY = GU39Hcg.this.aXYSYCVY(str, i10, bundle == null ? null : new Bundle(bundle));
                if (n1vNRFSdAXYSYCVY == null) {
                    return null;
                }
                return new MediaBrowserService.BrowserRoot(n1vNRFSdAXYSYCVY.eszJ2B0a, n1vNRFSdAXYSYCVY.aXYSYCVY);
            }

            @Override // android.service.media.MediaBrowserService
            public void onLoadChildren(String str, MediaBrowserService.Result result) {
                GU39Hcg.this.eLbhX59K(str, new VVpVRy(result));
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends Bv3FS {
            public final /* synthetic */ VVpVRy osx7Pl0E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Object obj, VVpVRy vVpVRy) {
                super(obj);
                this.osx7Pl0E = vVpVRy;
            }

            @Override // androidx.media.MediaBrowserServiceCompat.Bv3FS
            /* JADX INFO: renamed from: oZ7qYn, reason: merged with bridge method [inline-methods] */
            public void zDWsfFRp(List list) {
                ArrayList arrayList;
                if (list != null) {
                    arrayList = new ArrayList();
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        MediaBrowserCompat.MediaItem mediaItem = (MediaBrowserCompat.MediaItem) it2.next();
                        Parcel parcelObtain = Parcel.obtain();
                        mediaItem.writeToParcel(parcelObtain, 0);
                        arrayList.add(parcelObtain);
                    }
                } else {
                    arrayList = null;
                }
                this.osx7Pl0E.aXYSYCVY(arrayList);
            }
        }

        public GU39Hcg() {
        }

        public N1vNRFSd aXYSYCVY(String str, int i10, Bundle bundle) {
            Bundle bundleELbhX59K;
            int i11 = -1;
            if (bundle == null || bundle.getInt("extra_client_version", 0) == 0) {
                bundleELbhX59K = null;
            } else {
                bundle.remove("extra_client_version");
                this.eLbhX59K = new Messenger(MediaBrowserServiceCompat.this.fdmP9GD);
                bundleELbhX59K = new Bundle();
                bundleELbhX59K.putInt("extra_service_version", 2);
                ypmo8tp.HicDZW.aXYSYCVY(bundleELbhX59K, "extra_messenger", this.eLbhX59K.getBinder());
                MediaSessionCompat.Token token = MediaBrowserServiceCompat.this.vskcqLTQ;
                if (token != null) {
                    android.support.v4.media.session.AAnYcst aAnYcstELbhX59K = token.eLbhX59K();
                    ypmo8tp.HicDZW.aXYSYCVY(bundleELbhX59K, "extra_session_binder", aAnYcstELbhX59K == null ? null : aAnYcstELbhX59K.asBinder());
                } else {
                    this.eszJ2B0a.add(bundleELbhX59K);
                }
                i11 = bundle.getInt("extra_calling_pid", -1);
                bundle.remove("extra_calling_pid");
            }
            XbU7b xbU7b = MediaBrowserServiceCompat.this.new XbU7b(str, i11, i10, bundle, null);
            MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
            mediaBrowserServiceCompat.xINpNt2d = xbU7b;
            N1vNRFSd n1vNRFSdIvfTYNl = mediaBrowserServiceCompat.ivfTYNl(str, i10, bundle);
            MediaBrowserServiceCompat mediaBrowserServiceCompat2 = MediaBrowserServiceCompat.this;
            mediaBrowserServiceCompat2.xINpNt2d = null;
            if (n1vNRFSdIvfTYNl == null) {
                return null;
            }
            if (this.eLbhX59K != null) {
                mediaBrowserServiceCompat2.gmzPK.add(xbU7b);
            }
            if (bundleELbhX59K == null) {
                bundleELbhX59K = n1vNRFSdIvfTYNl.eLbhX59K();
            } else if (n1vNRFSdIvfTYNl.eLbhX59K() != null) {
                bundleELbhX59K.putAll(n1vNRFSdIvfTYNl.eLbhX59K());
            }
            return new N1vNRFSd(n1vNRFSdIvfTYNl.zDWsfFRp(), bundleELbhX59K);
        }

        public void eLbhX59K(String str, VVpVRy vVpVRy) {
            MY3jR mY3jR = new MY3jR(str, vVpVRy);
            MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
            mediaBrowserServiceCompat.xINpNt2d = mediaBrowserServiceCompat.vo5p9AUA;
            mediaBrowserServiceCompat.osx7Pl0E(str, mY3jR);
            MediaBrowserServiceCompat.this.xINpNt2d = null;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.W7Cnq5
        public IBinder eszJ2B0a(Intent intent) {
            return this.aXYSYCVY.onBind(intent);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class Gyx10a extends Handler {
        public final SFMiYa eszJ2B0a;

        public Gyx10a() {
            this.eszJ2B0a = MediaBrowserServiceCompat.this.new SFMiYa();
        }

        public void eszJ2B0a(Runnable runnable) {
            if (Thread.currentThread() == getLooper().getThread()) {
                runnable.run();
            } else {
                post(runnable);
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Bundle data = message.getData();
            switch (message.what) {
                case 1:
                    Bundle bundle = data.getBundle("data_root_hints");
                    MediaSessionCompat.eszJ2B0a(bundle);
                    this.eszJ2B0a.aXYSYCVY(data.getString("data_package_name"), data.getInt("data_calling_pid"), data.getInt("data_calling_uid"), bundle, new VI3TfJlk(message.replyTo));
                    break;
                case 2:
                    this.eszJ2B0a.eLbhX59K(new VI3TfJlk(message.replyTo));
                    break;
                case 3:
                    Bundle bundle2 = data.getBundle("data_options");
                    MediaSessionCompat.eszJ2B0a(bundle2);
                    this.eszJ2B0a.eszJ2B0a(data.getString("data_media_item_id"), ypmo8tp.HicDZW.eszJ2B0a(data, "data_callback_token"), bundle2, new VI3TfJlk(message.replyTo));
                    break;
                case 4:
                    this.eszJ2B0a.osx7Pl0E(data.getString("data_media_item_id"), ypmo8tp.HicDZW.eszJ2B0a(data, "data_callback_token"), new VI3TfJlk(message.replyTo));
                    break;
                case 5:
                    this.eszJ2B0a.zDWsfFRp(data.getString("data_media_item_id"), (ResultReceiver) data.getParcelable("data_result_receiver"), new VI3TfJlk(message.replyTo));
                    break;
                case 6:
                    Bundle bundle3 = data.getBundle("data_root_hints");
                    MediaSessionCompat.eszJ2B0a(bundle3);
                    this.eszJ2B0a.ivfTYNl(new VI3TfJlk(message.replyTo), data.getString("data_package_name"), data.getInt("data_calling_pid"), data.getInt("data_calling_uid"), bundle3);
                    break;
                case 7:
                    this.eszJ2B0a.rjljd6i(new VI3TfJlk(message.replyTo));
                    break;
                case 8:
                    Bundle bundle4 = data.getBundle("data_search_extras");
                    MediaSessionCompat.eszJ2B0a(bundle4);
                    this.eszJ2B0a.dUI84(data.getString("data_search_query"), bundle4, (ResultReceiver) data.getParcelable("data_result_receiver"), new VI3TfJlk(message.replyTo));
                    break;
                case 9:
                    Bundle bundle5 = data.getBundle("data_custom_action_extras");
                    MediaSessionCompat.eszJ2B0a(bundle5);
                    this.eszJ2B0a.oZ7qYn(data.getString("data_custom_action"), bundle5, (ResultReceiver) data.getParcelable("data_result_receiver"), new VI3TfJlk(message.replyTo));
                    break;
                default:
                    message.toString();
                    break;
            }
        }

        @Override // android.os.Handler
        public boolean sendMessageAtTime(Message message, long j10) {
            Bundle data = message.getData();
            data.setClassLoader(MediaBrowserCompat.class.getClassLoader());
            data.putInt("data_calling_uid", Binder.getCallingUid());
            int callingPid = Binder.getCallingPid();
            if (callingPid > 0) {
                data.putInt("data_calling_pid", callingPid);
            } else if (!data.containsKey("data_calling_pid")) {
                data.putInt("data_calling_pid", -1);
            }
            return super.sendMessageAtTime(message, j10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class HicDZW extends GU39Hcg {

        /* JADX INFO: compiled from: Obfuscated */
        public class AAnYcst extends GU39Hcg.AAnYcst {
            public AAnYcst(Context context) {
                super(context);
            }

            @Override // android.service.media.MediaBrowserService
            public void onLoadItem(String str, MediaBrowserService.Result result) {
                HicDZW.this.zDWsfFRp(str, new VVpVRy(result));
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends Bv3FS {
            public final /* synthetic */ VVpVRy osx7Pl0E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Object obj, VVpVRy vVpVRy) {
                super(obj);
                this.osx7Pl0E = vVpVRy;
            }

            @Override // androidx.media.MediaBrowserServiceCompat.Bv3FS
            /* JADX INFO: renamed from: oZ7qYn, reason: merged with bridge method [inline-methods] */
            public void zDWsfFRp(MediaBrowserCompat.MediaItem mediaItem) {
                if (mediaItem == null) {
                    this.osx7Pl0E.aXYSYCVY(null);
                    return;
                }
                Parcel parcelObtain = Parcel.obtain();
                mediaItem.writeToParcel(parcelObtain, 0);
                this.osx7Pl0E.aXYSYCVY(parcelObtain);
            }
        }

        public HicDZW() {
            super();
        }

        @Override // androidx.media.MediaBrowserServiceCompat.W7Cnq5
        public void onCreate() {
            AAnYcst aAnYcst = new AAnYcst(MediaBrowserServiceCompat.this);
            this.aXYSYCVY = aAnYcst;
            aAnYcst.onCreate();
        }

        public void zDWsfFRp(String str, VVpVRy vVpVRy) {
            MY3jR mY3jR = new MY3jR(str, vVpVRy);
            MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
            mediaBrowserServiceCompat.xINpNt2d = mediaBrowserServiceCompat.vo5p9AUA;
            mediaBrowserServiceCompat.oZ7qYn(str, mY3jR);
            MediaBrowserServiceCompat.this.xINpNt2d = null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class JQAVH extends HicDZW {

        /* JADX INFO: compiled from: Obfuscated */
        public class AAnYcst extends HicDZW.AAnYcst {
            public AAnYcst(Context context) {
                super(context);
            }

            @Override // android.service.media.MediaBrowserService
            public void onLoadChildren(String str, MediaBrowserService.Result result, Bundle bundle) {
                MediaSessionCompat.eszJ2B0a(bundle);
                JQAVH jqavh = JQAVH.this;
                MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
                mediaBrowserServiceCompat.xINpNt2d = mediaBrowserServiceCompat.vo5p9AUA;
                jqavh.ivfTYNl(str, new VVpVRy(result), bundle);
                MediaBrowserServiceCompat.this.xINpNt2d = null;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends Bv3FS {
            public final /* synthetic */ Bundle dUI84;
            public final /* synthetic */ VVpVRy osx7Pl0E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Object obj, VVpVRy vVpVRy, Bundle bundle) {
                super(obj);
                this.osx7Pl0E = vVpVRy;
                this.dUI84 = bundle;
            }

            @Override // androidx.media.MediaBrowserServiceCompat.Bv3FS
            /* JADX INFO: renamed from: oZ7qYn, reason: merged with bridge method [inline-methods] */
            public void zDWsfFRp(List list) {
                if (list == null) {
                    this.osx7Pl0E.aXYSYCVY(null);
                    return;
                }
                if ((eszJ2B0a() & 1) != 0) {
                    list = MediaBrowserServiceCompat.this.aXYSYCVY(list, this.dUI84);
                }
                ArrayList arrayList = new ArrayList();
                for (MediaBrowserCompat.MediaItem mediaItem : list) {
                    Parcel parcelObtain = Parcel.obtain();
                    mediaItem.writeToParcel(parcelObtain, 0);
                    arrayList.add(parcelObtain);
                }
                this.osx7Pl0E.aXYSYCVY(arrayList);
            }
        }

        public JQAVH() {
            super();
        }

        public void ivfTYNl(String str, VVpVRy vVpVRy, Bundle bundle) {
            MY3jR mY3jR = new MY3jR(str, vVpVRy, bundle);
            MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
            mediaBrowserServiceCompat.xINpNt2d = mediaBrowserServiceCompat.vo5p9AUA;
            mediaBrowserServiceCompat.dUI84(str, mY3jR, bundle);
            MediaBrowserServiceCompat.this.xINpNt2d = null;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.HicDZW, androidx.media.MediaBrowserServiceCompat.W7Cnq5
        public void onCreate() {
            AAnYcst aAnYcst = new AAnYcst(MediaBrowserServiceCompat.this);
            this.aXYSYCVY = aAnYcst;
            aAnYcst.onCreate();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w extends Bv3FS {
        public final /* synthetic */ ResultReceiver osx7Pl0E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(Object obj, ResultReceiver resultReceiver) {
            super(obj);
            this.osx7Pl0E = resultReceiver;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.Bv3FS
        public void eLbhX59K(Bundle bundle) {
            this.osx7Pl0E.aXYSYCVY(-1, bundle);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.Bv3FS
        /* JADX INFO: renamed from: oZ7qYn, reason: merged with bridge method [inline-methods] */
        public void zDWsfFRp(Bundle bundle) {
            this.osx7Pl0E.aXYSYCVY(0, bundle);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Lx1jI extends JQAVH {
        public Lx1jI() {
            super();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends Bv3FS {
        public final /* synthetic */ String dUI84;
        public final /* synthetic */ Bundle oZ7qYn;
        public final /* synthetic */ XbU7b osx7Pl0E;
        public final /* synthetic */ Bundle rjljd6i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Object obj, XbU7b xbU7b, String str, Bundle bundle, Bundle bundle2) {
            super(obj);
            this.osx7Pl0E = xbU7b;
            this.dUI84 = str;
            this.oZ7qYn = bundle;
            this.rjljd6i = bundle2;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.Bv3FS
        /* JADX INFO: renamed from: oZ7qYn, reason: merged with bridge method [inline-methods] */
        public void zDWsfFRp(List list) {
            if (MediaBrowserServiceCompat.this.zYD7SXW6.get(this.osx7Pl0E.osx7Pl0E.asBinder()) != this.osx7Pl0E) {
                if (MediaBrowserServiceCompat.pz7TsV) {
                    String str = this.osx7Pl0E.eszJ2B0a;
                }
            } else {
                if ((eszJ2B0a() & 1) != 0) {
                    list = MediaBrowserServiceCompat.this.aXYSYCVY(list, this.oZ7qYn);
                }
                try {
                    this.osx7Pl0E.osx7Pl0E.eszJ2B0a(this.dUI84, list, this.oZ7qYn, this.rjljd6i);
                } catch (RemoteException unused) {
                    String str2 = this.osx7Pl0E.eszJ2B0a;
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd {
        public final Bundle aXYSYCVY;
        public final String eszJ2B0a;

        public N1vNRFSd(String str, Bundle bundle) {
            if (str == null) {
                throw new IllegalArgumentException("The root id in BrowserRoot cannot be null. Use null for BrowserRoot instead");
            }
            this.eszJ2B0a = str;
            this.aXYSYCVY = bundle;
        }

        public Bundle eLbhX59K() {
            return this.aXYSYCVY;
        }

        public String zDWsfFRp() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends Bv3FS {
        public final /* synthetic */ ResultReceiver osx7Pl0E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Object obj, ResultReceiver resultReceiver) {
            super(obj);
            this.osx7Pl0E = resultReceiver;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.Bv3FS
        /* JADX INFO: renamed from: oZ7qYn, reason: merged with bridge method [inline-methods] */
        public void zDWsfFRp(List list) {
            if ((eszJ2B0a() & 4) != 0 || list == null) {
                this.osx7Pl0E.aXYSYCVY(-1, null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putParcelableArray("search_results", (Parcelable[]) list.toArray(new MediaBrowserCompat.MediaItem[0]));
            this.osx7Pl0E.aXYSYCVY(0, bundle);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class SFMiYa {

        /* JADX INFO: compiled from: Obfuscated */
        public class AAnYcst implements Runnable {
            public final /* synthetic */ U080F njNibPNp;

            public AAnYcst(U080F u080f) {
                this.njNibPNp = u080f;
            }

            @Override // java.lang.Runnable
            public void run() {
                XbU7b xbU7b = (XbU7b) MediaBrowserServiceCompat.this.zYD7SXW6.remove(this.njNibPNp.asBinder());
                if (xbU7b != null) {
                    xbU7b.osx7Pl0E.asBinder().unlinkToDeath(xbU7b, 0);
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class GU39Hcg implements Runnable {
            public final /* synthetic */ Bundle gmzPK;
            public final /* synthetic */ U080F njNibPNp;
            public final /* synthetic */ String vo5p9AUA;
            public final /* synthetic */ ResultReceiver zYD7SXW6;

            public GU39Hcg(U080F u080f, String str, Bundle bundle, ResultReceiver resultReceiver) {
                this.njNibPNp = u080f;
                this.vo5p9AUA = str;
                this.gmzPK = bundle;
                this.zYD7SXW6 = resultReceiver;
            }

            @Override // java.lang.Runnable
            public void run() {
                XbU7b xbU7b = (XbU7b) MediaBrowserServiceCompat.this.zYD7SXW6.get(this.njNibPNp.asBinder());
                if (xbU7b == null) {
                    return;
                }
                MediaBrowserServiceCompat.this.yxejkub(this.vo5p9AUA, this.gmzPK, xbU7b, this.zYD7SXW6);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class HicDZW implements Runnable {
            public final /* synthetic */ Bundle gmzPK;
            public final /* synthetic */ U080F njNibPNp;
            public final /* synthetic */ String vo5p9AUA;
            public final /* synthetic */ ResultReceiver zYD7SXW6;

            public HicDZW(U080F u080f, String str, Bundle bundle, ResultReceiver resultReceiver) {
                this.njNibPNp = u080f;
                this.vo5p9AUA = str;
                this.gmzPK = bundle;
                this.zYD7SXW6 = resultReceiver;
            }

            @Override // java.lang.Runnable
            public void run() {
                XbU7b xbU7b = (XbU7b) MediaBrowserServiceCompat.this.zYD7SXW6.get(this.njNibPNp.asBinder());
                if (xbU7b == null) {
                    Objects.toString(this.gmzPK);
                } else {
                    MediaBrowserServiceCompat.this.q1ORKN(this.vo5p9AUA, this.gmzPK, xbU7b, this.zYD7SXW6);
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class LNd998w implements Runnable {
            public final /* synthetic */ IBinder gmzPK;
            public final /* synthetic */ U080F njNibPNp;
            public final /* synthetic */ String vo5p9AUA;

            public LNd998w(U080F u080f, String str, IBinder iBinder) {
                this.njNibPNp = u080f;
                this.vo5p9AUA = str;
                this.gmzPK = iBinder;
            }

            @Override // java.lang.Runnable
            public void run() {
                XbU7b xbU7b = (XbU7b) MediaBrowserServiceCompat.this.zYD7SXW6.get(this.njNibPNp.asBinder());
                if (xbU7b == null) {
                    return;
                }
                MediaBrowserServiceCompat.this.mTWLV(this.vo5p9AUA, xbU7b, this.gmzPK);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Runnable {
            public final /* synthetic */ int gmzPK;
            public final /* synthetic */ U080F njNibPNp;
            public final /* synthetic */ String vo5p9AUA;
            public final /* synthetic */ Bundle xINpNt2d;
            public final /* synthetic */ int zYD7SXW6;

            public MY3jR(U080F u080f, String str, int i10, int i11, Bundle bundle) {
                this.njNibPNp = u080f;
                this.vo5p9AUA = str;
                this.gmzPK = i10;
                this.zYD7SXW6 = i11;
                this.xINpNt2d = bundle;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // java.lang.Runnable
            public void run() {
                IBinder iBinderAsBinder = this.njNibPNp.asBinder();
                MediaBrowserServiceCompat.this.zYD7SXW6.remove(iBinderAsBinder);
                XbU7b xbU7b = MediaBrowserServiceCompat.this.new XbU7b(this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.njNibPNp);
                MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
                mediaBrowserServiceCompat.xINpNt2d = xbU7b;
                N1vNRFSd n1vNRFSdIvfTYNl = mediaBrowserServiceCompat.ivfTYNl(this.vo5p9AUA, this.zYD7SXW6, this.xINpNt2d);
                xbU7b.oZ7qYn = n1vNRFSdIvfTYNl;
                MediaBrowserServiceCompat mediaBrowserServiceCompat2 = MediaBrowserServiceCompat.this;
                mediaBrowserServiceCompat2.xINpNt2d = null;
                if (n1vNRFSdIvfTYNl == null) {
                    try {
                        this.njNibPNp.aXYSYCVY();
                        return;
                    } catch (RemoteException unused) {
                        return;
                    }
                }
                try {
                    mediaBrowserServiceCompat2.zYD7SXW6.put(iBinderAsBinder, xbU7b);
                    iBinderAsBinder.linkToDeath(xbU7b, 0);
                    if (MediaBrowserServiceCompat.this.vskcqLTQ != null) {
                        this.njNibPNp.eLbhX59K(xbU7b.oZ7qYn.zDWsfFRp(), MediaBrowserServiceCompat.this.vskcqLTQ, xbU7b.oZ7qYn.eLbhX59K());
                    }
                } catch (RemoteException unused2) {
                    MediaBrowserServiceCompat.this.zYD7SXW6.remove(iBinderAsBinder);
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class N1vNRFSd implements Runnable {
            public final /* synthetic */ ResultReceiver gmzPK;
            public final /* synthetic */ U080F njNibPNp;
            public final /* synthetic */ String vo5p9AUA;

            public N1vNRFSd(U080F u080f, String str, ResultReceiver resultReceiver) {
                this.njNibPNp = u080f;
                this.vo5p9AUA = str;
                this.gmzPK = resultReceiver;
            }

            @Override // java.lang.Runnable
            public void run() {
                XbU7b xbU7b = (XbU7b) MediaBrowserServiceCompat.this.zYD7SXW6.get(this.njNibPNp.asBinder());
                if (xbU7b == null) {
                    return;
                }
                MediaBrowserServiceCompat.this.uYRSwDm(this.vo5p9AUA, xbU7b, this.gmzPK);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class RFQ3AA8 implements Runnable {
            public final /* synthetic */ IBinder gmzPK;
            public final /* synthetic */ U080F njNibPNp;
            public final /* synthetic */ String vo5p9AUA;
            public final /* synthetic */ Bundle zYD7SXW6;

            public RFQ3AA8(U080F u080f, String str, IBinder iBinder, Bundle bundle) {
                this.njNibPNp = u080f;
                this.vo5p9AUA = str;
                this.gmzPK = iBinder;
                this.zYD7SXW6 = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                XbU7b xbU7b = (XbU7b) MediaBrowserServiceCompat.this.zYD7SXW6.get(this.njNibPNp.asBinder());
                if (xbU7b == null) {
                    return;
                }
                MediaBrowserServiceCompat.this.eszJ2B0a(this.vo5p9AUA, xbU7b, this.gmzPK, this.zYD7SXW6);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class W7Cnq5 implements Runnable {
            public final /* synthetic */ U080F njNibPNp;

            public W7Cnq5(U080F u080f) {
                this.njNibPNp = u080f;
            }

            @Override // java.lang.Runnable
            public void run() {
                IBinder iBinderAsBinder = this.njNibPNp.asBinder();
                XbU7b xbU7b = (XbU7b) MediaBrowserServiceCompat.this.zYD7SXW6.remove(iBinderAsBinder);
                if (xbU7b != null) {
                    iBinderAsBinder.unlinkToDeath(xbU7b, 0);
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class XbU7b implements Runnable {
            public final /* synthetic */ String gmzPK;
            public final /* synthetic */ U080F njNibPNp;
            public final /* synthetic */ int vo5p9AUA;
            public final /* synthetic */ Bundle xINpNt2d;
            public final /* synthetic */ int zYD7SXW6;

            public XbU7b(U080F u080f, int i10, String str, int i11, Bundle bundle) {
                this.njNibPNp = u080f;
                this.vo5p9AUA = i10;
                this.gmzPK = str;
                this.zYD7SXW6 = i11;
                this.xINpNt2d = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                XbU7b xbU7b;
                IBinder iBinderAsBinder = this.njNibPNp.asBinder();
                MediaBrowserServiceCompat.this.zYD7SXW6.remove(iBinderAsBinder);
                Iterator it2 = MediaBrowserServiceCompat.this.gmzPK.iterator();
                while (true) {
                    xbU7b = null;
                    if (!it2.hasNext()) {
                        break;
                    }
                    XbU7b xbU7b2 = (XbU7b) it2.next();
                    if (xbU7b2.eLbhX59K == this.vo5p9AUA) {
                        xbU7b = (TextUtils.isEmpty(this.gmzPK) || this.zYD7SXW6 <= 0) ? MediaBrowserServiceCompat.this.new XbU7b(xbU7b2.eszJ2B0a, xbU7b2.aXYSYCVY, xbU7b2.eLbhX59K, this.xINpNt2d, this.njNibPNp) : null;
                        it2.remove();
                        break;
                    }
                }
                if (xbU7b == null) {
                    xbU7b = MediaBrowserServiceCompat.this.new XbU7b(this.gmzPK, this.zYD7SXW6, this.vo5p9AUA, this.xINpNt2d, this.njNibPNp);
                }
                MediaBrowserServiceCompat.this.zYD7SXW6.put(iBinderAsBinder, xbU7b);
                try {
                    iBinderAsBinder.linkToDeath(xbU7b, 0);
                } catch (RemoteException unused) {
                }
            }
        }

        public SFMiYa() {
        }

        public void aXYSYCVY(String str, int i10, int i11, Bundle bundle, U080F u080f) {
            if (MediaBrowserServiceCompat.this.eLbhX59K(str, i11)) {
                MediaBrowserServiceCompat.this.fdmP9GD.eszJ2B0a(new MY3jR(u080f, str, i10, i11, bundle));
                return;
            }
            throw new IllegalArgumentException("Package/uid mismatch: uid=" + i11 + " package=" + str);
        }

        public void dUI84(String str, Bundle bundle, ResultReceiver resultReceiver, U080F u080f) {
            if (TextUtils.isEmpty(str) || resultReceiver == null) {
                return;
            }
            MediaBrowserServiceCompat.this.fdmP9GD.eszJ2B0a(new GU39Hcg(u080f, str, bundle, resultReceiver));
        }

        public void eLbhX59K(U080F u080f) {
            MediaBrowserServiceCompat.this.fdmP9GD.eszJ2B0a(new AAnYcst(u080f));
        }

        public void eszJ2B0a(String str, IBinder iBinder, Bundle bundle, U080F u080f) {
            MediaBrowserServiceCompat.this.fdmP9GD.eszJ2B0a(new RFQ3AA8(u080f, str, iBinder, bundle));
        }

        public void ivfTYNl(U080F u080f, String str, int i10, int i11, Bundle bundle) {
            MediaBrowserServiceCompat.this.fdmP9GD.eszJ2B0a(new XbU7b(u080f, i11, str, i10, bundle));
        }

        public void oZ7qYn(String str, Bundle bundle, ResultReceiver resultReceiver, U080F u080f) {
            if (TextUtils.isEmpty(str) || resultReceiver == null) {
                return;
            }
            MediaBrowserServiceCompat.this.fdmP9GD.eszJ2B0a(new HicDZW(u080f, str, bundle, resultReceiver));
        }

        public void osx7Pl0E(String str, IBinder iBinder, U080F u080f) {
            MediaBrowserServiceCompat.this.fdmP9GD.eszJ2B0a(new LNd998w(u080f, str, iBinder));
        }

        public void rjljd6i(U080F u080f) {
            MediaBrowserServiceCompat.this.fdmP9GD.eszJ2B0a(new W7Cnq5(u080f));
        }

        public void zDWsfFRp(String str, ResultReceiver resultReceiver, U080F u080f) {
            if (TextUtils.isEmpty(str) || resultReceiver == null) {
                return;
            }
            MediaBrowserServiceCompat.this.fdmP9GD.eszJ2B0a(new N1vNRFSd(u080f, str, resultReceiver));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface U080F {
        void aXYSYCVY();

        IBinder asBinder();

        void eLbhX59K(String str, MediaSessionCompat.Token token, Bundle bundle);

        void eszJ2B0a(String str, List list, Bundle bundle, Bundle bundle2);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class VI3TfJlk implements U080F {
        public final Messenger eszJ2B0a;

        public VI3TfJlk(Messenger messenger) {
            this.eszJ2B0a = messenger;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.U080F
        public void aXYSYCVY() throws RemoteException {
            zDWsfFRp(2, null);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.U080F
        public IBinder asBinder() {
            return this.eszJ2B0a.getBinder();
        }

        @Override // androidx.media.MediaBrowserServiceCompat.U080F
        public void eLbhX59K(String str, MediaSessionCompat.Token token, Bundle bundle) throws RemoteException {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putInt("extra_service_version", 2);
            Bundle bundle2 = new Bundle();
            bundle2.putString("data_media_item_id", str);
            bundle2.putParcelable("data_media_session_token", token);
            bundle2.putBundle("data_root_hints", bundle);
            zDWsfFRp(1, bundle2);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.U080F
        public void eszJ2B0a(String str, List list, Bundle bundle, Bundle bundle2) throws RemoteException {
            Bundle bundle3 = new Bundle();
            bundle3.putString("data_media_item_id", str);
            bundle3.putBundle("data_options", bundle);
            bundle3.putBundle("data_notify_children_changed_options", bundle2);
            if (list != null) {
                bundle3.putParcelableArrayList("data_media_item_list", list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
            }
            zDWsfFRp(3, bundle3);
        }

        public final void zDWsfFRp(int i10, Bundle bundle) throws RemoteException {
            Message messageObtain = Message.obtain();
            messageObtain.what = i10;
            messageObtain.arg1 = 2;
            messageObtain.setData(bundle);
            this.eszJ2B0a.send(messageObtain);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class VVpVRy {
        public MediaBrowserService.Result eszJ2B0a;

        public VVpVRy(MediaBrowserService.Result result) {
            this.eszJ2B0a = result;
        }

        public void aXYSYCVY(Object obj) {
            if (obj instanceof List) {
                this.eszJ2B0a.sendResult(eszJ2B0a((List) obj));
                return;
            }
            if (!(obj instanceof Parcel)) {
                this.eszJ2B0a.sendResult(null);
                return;
            }
            Parcel parcel = (Parcel) obj;
            parcel.setDataPosition(0);
            this.eszJ2B0a.sendResult(MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
            parcel.recycle();
        }

        public List eszJ2B0a(List list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Parcel parcel = (Parcel) it2.next();
                parcel.setDataPosition(0);
                arrayList.add((MediaBrowser.MediaItem) MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
                parcel.recycle();
            }
            return arrayList;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface W7Cnq5 {
        IBinder eszJ2B0a(Intent intent);

        void onCreate();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b implements IBinder.DeathRecipient {
        public final int aXYSYCVY;
        public final HashMap dUI84 = new HashMap();
        public final int eLbhX59K;
        public final String eszJ2B0a;
        public final Bundle ivfTYNl;
        public N1vNRFSd oZ7qYn;
        public final U080F osx7Pl0E;
        public final ebkxp8r.AAnYcst zDWsfFRp;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Runnable {
            public MY3jR() {
            }

            @Override // java.lang.Runnable
            public void run() {
                XbU7b xbU7b = XbU7b.this;
                MediaBrowserServiceCompat.this.zYD7SXW6.remove(xbU7b.osx7Pl0E.asBinder());
            }
        }

        public XbU7b(String str, int i10, int i11, Bundle bundle, U080F u080f) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = i10;
            this.eLbhX59K = i11;
            this.zDWsfFRp = new ebkxp8r.AAnYcst(str, i10, i11);
            this.ivfTYNl = bundle;
            this.osx7Pl0E = u080f;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            MediaBrowserServiceCompat.this.fdmP9GD.post(new MY3jR());
        }
    }

    public List aXYSYCVY(List list, Bundle bundle) {
        if (list == null) {
            return null;
        }
        int i10 = bundle.getInt("android.media.browse.extra.PAGE", -1);
        int i11 = bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1);
        if (i10 == -1 && i11 == -1) {
            return list;
        }
        int i12 = i11 * i10;
        int size = i12 + i11;
        if (i10 < 0 || i11 < 1 || i12 >= list.size()) {
            return Collections.EMPTY_LIST;
        }
        if (size > list.size()) {
            size = list.size();
        }
        return list.subList(i12, size);
    }

    public void dUI84(String str, Bv3FS bv3FS, Bundle bundle) {
        bv3FS.dUI84(1);
        osx7Pl0E(str, bv3FS);
    }

    public boolean eLbhX59K(String str, int i10) {
        if (str == null) {
            return false;
        }
        for (String str2 : getPackageManager().getPackagesForUid(i10)) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public void eszJ2B0a(String str, XbU7b xbU7b, IBinder iBinder, Bundle bundle) {
        List<wodoxfe.N1vNRFSd> arrayList = (List) xbU7b.dUI84.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        for (wodoxfe.N1vNRFSd n1vNRFSd : arrayList) {
            if (iBinder == n1vNRFSd.eszJ2B0a && ebkxp8r.MY3jR.eszJ2B0a(bundle, (Bundle) n1vNRFSd.aXYSYCVY)) {
                return;
            }
        }
        arrayList.add(new wodoxfe.N1vNRFSd(iBinder, bundle));
        xbU7b.dUI84.put(str, arrayList);
        uTIfLNK0(str, xbU7b, bundle, null);
        this.xINpNt2d = xbU7b;
        zPJpxWz(str, bundle);
        this.xINpNt2d = null;
    }

    public abstract N1vNRFSd ivfTYNl(String str, int i10, Bundle bundle);

    public boolean mTWLV(String str, XbU7b xbU7b, IBinder iBinder) {
        boolean z10 = false;
        try {
            if (iBinder != null) {
                List list = (List) xbU7b.dUI84.get(str);
                if (list != null) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (iBinder == ((wodoxfe.N1vNRFSd) it2.next()).eszJ2B0a) {
                            it2.remove();
                            z10 = true;
                        }
                    }
                    if (list.size() == 0) {
                        xbU7b.dUI84.remove(str);
                    }
                }
            } else if (xbU7b.dUI84.remove(str) != null) {
                z10 = true;
            }
            this.xINpNt2d = xbU7b;
            qLLw0g(str);
            this.xINpNt2d = null;
            return z10;
        } catch (Throwable th2) {
            this.xINpNt2d = xbU7b;
            qLLw0g(str);
            this.xINpNt2d = null;
            throw th2;
        }
    }

    public void oZ7qYn(String str, Bv3FS bv3FS) {
        bv3FS.dUI84(2);
        bv3FS.osx7Pl0E(null);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.njNibPNp.eszJ2B0a(intent);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            this.njNibPNp = new Lx1jI();
        } else if (i10 >= 26) {
            this.njNibPNp = new JQAVH();
        } else {
            this.njNibPNp = new HicDZW();
        }
        this.njNibPNp.onCreate();
    }

    public abstract void osx7Pl0E(String str, Bv3FS bv3FS);

    public void q1ORKN(String str, Bundle bundle, XbU7b xbU7b, ResultReceiver resultReceiver) {
        LNd998w lNd998w = new LNd998w(str, resultReceiver);
        this.xINpNt2d = xbU7b;
        zDWsfFRp(str, bundle, lNd998w);
        this.xINpNt2d = null;
        if (lNd998w.aXYSYCVY()) {
            return;
        }
        throw new IllegalStateException("onCustomAction must call detach() or sendResult() or sendError() before returning for action=" + str + " extras=" + bundle);
    }

    public void rjljd6i(String str, Bundle bundle, Bv3FS bv3FS) {
        bv3FS.dUI84(4);
        bv3FS.osx7Pl0E(null);
    }

    public void uTIfLNK0(String str, XbU7b xbU7b, Bundle bundle, Bundle bundle2) {
        MY3jR mY3jR = new MY3jR(str, xbU7b, str, bundle, bundle2);
        this.xINpNt2d = xbU7b;
        if (bundle == null) {
            osx7Pl0E(str, mY3jR);
        } else {
            dUI84(str, mY3jR, bundle);
        }
        this.xINpNt2d = null;
        if (mY3jR.aXYSYCVY()) {
            return;
        }
        throw new IllegalStateException("onLoadChildren must call detach() or sendResult() before returning for package=" + xbU7b.eszJ2B0a + " id=" + str);
    }

    public void uYRSwDm(String str, XbU7b xbU7b, ResultReceiver resultReceiver) {
        AAnYcst aAnYcst = new AAnYcst(str, resultReceiver);
        this.xINpNt2d = xbU7b;
        oZ7qYn(str, aAnYcst);
        this.xINpNt2d = null;
        if (aAnYcst.aXYSYCVY()) {
            return;
        }
        throw new IllegalStateException("onLoadItem must call detach() or sendResult() before returning for id=" + str);
    }

    public void yxejkub(String str, Bundle bundle, XbU7b xbU7b, ResultReceiver resultReceiver) {
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(str, resultReceiver);
        this.xINpNt2d = xbU7b;
        rjljd6i(str, bundle, rfq3aa8);
        this.xINpNt2d = null;
        if (rfq3aa8.aXYSYCVY()) {
            return;
        }
        throw new IllegalStateException("onSearch must call detach() or sendResult() before returning for query=" + str);
    }

    public void zDWsfFRp(String str, Bundle bundle, Bv3FS bv3FS) {
        bv3FS.ivfTYNl(null);
    }

    public void qLLw0g(String str) {
    }

    public void zPJpxWz(String str, Bundle bundle) {
    }

    @Override // android.app.Service
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
