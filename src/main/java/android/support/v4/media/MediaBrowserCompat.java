package android.support.v4.media;

import android.content.ComponentName;
import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.BadParcelableException;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.os.RemoteException;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.os.ResultReceiver;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import ypmo8tp.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MediaBrowserCompat {
    public static final boolean aXYSYCVY = Log.isLoggable("MediaBrowserCompat", 3);
    public final RFQ3AA8 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public InterfaceC0277AAnYcst aXYSYCVY;
        public final MediaBrowser.ConnectionCallback eszJ2B0a = new MY3jR();

        /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public interface InterfaceC0277AAnYcst {
            void dUI84();

            void eszJ2B0a();

            void osx7Pl0E();
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends MediaBrowser.ConnectionCallback {
            public MY3jR() {
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public void onConnected() {
                InterfaceC0277AAnYcst interfaceC0277AAnYcst = AAnYcst.this.aXYSYCVY;
                if (interfaceC0277AAnYcst != null) {
                    interfaceC0277AAnYcst.osx7Pl0E();
                }
                AAnYcst.this.eszJ2B0a();
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public void onConnectionFailed() {
                InterfaceC0277AAnYcst interfaceC0277AAnYcst = AAnYcst.this.aXYSYCVY;
                if (interfaceC0277AAnYcst != null) {
                    interfaceC0277AAnYcst.dUI84();
                }
                AAnYcst.this.aXYSYCVY();
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public void onConnectionSuspended() {
                InterfaceC0277AAnYcst interfaceC0277AAnYcst = AAnYcst.this.aXYSYCVY;
                if (interfaceC0277AAnYcst != null) {
                    interfaceC0277AAnYcst.eszJ2B0a();
                }
                AAnYcst.this.eLbhX59K();
            }
        }

        public abstract void aXYSYCVY();

        public abstract void eLbhX59K();

        public abstract void eszJ2B0a();

        public void zDWsfFRp(InterfaceC0277AAnYcst interfaceC0277AAnYcst) {
            this.aXYSYCVY = interfaceC0277AAnYcst;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class GU39Hcg {
        public Bundle aXYSYCVY;
        public Messenger eszJ2B0a;

        public GU39Hcg(IBinder iBinder, Bundle bundle) {
            this.eszJ2B0a = new Messenger(iBinder);
            this.aXYSYCVY = bundle;
        }

        public final void aXYSYCVY(int i10, Bundle bundle, Messenger messenger) throws RemoteException {
            Message messageObtain = Message.obtain();
            messageObtain.what = i10;
            messageObtain.arg1 = 1;
            messageObtain.setData(bundle);
            messageObtain.replyTo = messenger;
            this.eszJ2B0a.send(messageObtain);
        }

        public void eLbhX59K(Messenger messenger) throws RemoteException {
            aXYSYCVY(7, null, messenger);
        }

        public void eszJ2B0a(Context context, Messenger messenger) throws RemoteException {
            Bundle bundle = new Bundle();
            bundle.putString("data_package_name", context.getPackageName());
            bundle.putInt("data_calling_pid", Process.myPid());
            bundle.putBundle("data_root_hints", this.aXYSYCVY);
            aXYSYCVY(6, bundle, messenger);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class ItemReceiver extends ResultReceiver {
        @Override // android.support.v4.os.ResultReceiver
        public void eszJ2B0a(int i10, Bundle bundle) {
            if (bundle != null) {
                bundle = MediaSessionCompat.eLbhX59K(bundle);
            }
            if (i10 != 0 || bundle == null || !bundle.containsKey("media_item")) {
                throw null;
            }
            Parcelable parcelable = bundle.getParcelable("media_item");
            if (parcelable != null && !(parcelable instanceof MediaItem)) {
                throw null;
            }
            throw null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends Handler {
        public WeakReference aXYSYCVY;
        public final WeakReference eszJ2B0a;

        public MY3jR(W7Cnq5 w7Cnq5) {
            this.eszJ2B0a = new WeakReference(w7Cnq5);
        }

        public void eszJ2B0a(Messenger messenger) {
            this.aXYSYCVY = new WeakReference(messenger);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            WeakReference weakReference = this.aXYSYCVY;
            if (weakReference == null || weakReference.get() == null || this.eszJ2B0a.get() == null) {
                return;
            }
            Bundle data = message.getData();
            MediaSessionCompat.eszJ2B0a(data);
            W7Cnq5 w7Cnq5 = (W7Cnq5) this.eszJ2B0a.get();
            Messenger messenger = (Messenger) this.aXYSYCVY.get();
            try {
                int i10 = message.what;
                if (i10 == 1) {
                    Bundle bundle = data.getBundle("data_root_hints");
                    MediaSessionCompat.eszJ2B0a(bundle);
                    w7Cnq5.oZ7qYn(messenger, data.getString("data_media_item_id"), (MediaSessionCompat.Token) data.getParcelable("data_media_session_token"), bundle);
                } else {
                    if (i10 == 2) {
                        w7Cnq5.zDWsfFRp(messenger);
                        return;
                    }
                    if (i10 != 3) {
                        message.toString();
                        return;
                    }
                    Bundle bundle2 = data.getBundle("data_options");
                    MediaSessionCompat.eszJ2B0a(bundle2);
                    Bundle bundle3 = data.getBundle("data_notify_children_changed_options");
                    MediaSessionCompat.eszJ2B0a(bundle3);
                    w7Cnq5.ivfTYNl(messenger, data.getString("data_media_item_id"), data.getParcelableArrayList("data_media_item_list"), bundle2, bundle3);
                }
            } catch (BadParcelableException unused) {
                if (message.what == 1) {
                    w7Cnq5.zDWsfFRp(messenger);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MediaItem implements Parcelable {
        public static final Parcelable.Creator<MediaItem> CREATOR = new MY3jR();
        public final int njNibPNp;
        public final MediaDescriptionCompat vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public MediaItem[] newArray(int i10) {
                return new MediaItem[i10];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public MediaItem createFromParcel(Parcel parcel) {
                return new MediaItem(parcel);
            }
        }

        public MediaItem(Parcel parcel) {
            this.njNibPNp = parcel.readInt();
            this.vo5p9AUA = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "MediaItem{mFlags=" + this.njNibPNp + ", mDescription=" + this.vo5p9AUA + '}';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.njNibPNp);
            this.vo5p9AUA.writeToParcel(parcel, i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd extends LNd998w {
        public N1vNRFSd(Context context, ComponentName componentName, AAnYcst aAnYcst, Bundle bundle) {
            super(context, componentName, aAnYcst, bundle);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        void aXYSYCVY();

        void eLbhX59K();

        MediaSessionCompat.Token getSessionToken();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class SearchResultReceiver extends ResultReceiver {
        @Override // android.support.v4.os.ResultReceiver
        public void eszJ2B0a(int i10, Bundle bundle) {
            if (bundle != null) {
                bundle = MediaSessionCompat.eLbhX59K(bundle);
            }
            if (i10 != 0 || bundle == null || !bundle.containsKey("search_results")) {
                throw null;
            }
            Parcelable[] parcelableArray = bundle.getParcelableArray("search_results");
            parcelableArray.getClass();
            ArrayList arrayList = new ArrayList();
            for (Parcelable parcelable : parcelableArray) {
                arrayList.add((MediaItem) parcelable);
            }
            throw null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface W7Cnq5 {
        void ivfTYNl(Messenger messenger, String str, List list, Bundle bundle, Bundle bundle2);

        void oZ7qYn(Messenger messenger, String str, MediaSessionCompat.Token token, Bundle bundle);

        void zDWsfFRp(Messenger messenger);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class XbU7b extends N1vNRFSd {
        public XbU7b(Context context, ComponentName componentName, AAnYcst aAnYcst, Bundle bundle) {
            super(context, componentName, aAnYcst, bundle);
        }
    }

    public MediaBrowserCompat(Context context, ComponentName componentName, AAnYcst aAnYcst, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.eszJ2B0a = new XbU7b(context, componentName, aAnYcst, bundle);
        } else {
            this.eszJ2B0a = new N1vNRFSd(context, componentName, aAnYcst, bundle);
        }
    }

    public void aXYSYCVY() {
        this.eszJ2B0a.aXYSYCVY();
    }

    public MediaSessionCompat.Token eLbhX59K() {
        return this.eszJ2B0a.getSessionToken();
    }

    public void eszJ2B0a() {
        this.eszJ2B0a.eLbhX59K();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w implements RFQ3AA8, W7Cnq5, AAnYcst.InterfaceC0277AAnYcst {
        public final MediaBrowser aXYSYCVY;
        public GU39Hcg dUI84;
        public final Bundle eLbhX59K;
        public final Context eszJ2B0a;
        public Messenger oZ7qYn;
        public int osx7Pl0E;
        public MediaSessionCompat.Token rjljd6i;
        public final MY3jR zDWsfFRp = new MY3jR(this);
        public final androidx.collection.MY3jR ivfTYNl = new androidx.collection.MY3jR();

        public LNd998w(Context context, ComponentName componentName, AAnYcst aAnYcst, Bundle bundle) {
            this.eszJ2B0a = context;
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            this.eLbhX59K = bundle2;
            bundle2.putInt("extra_client_version", 1);
            bundle2.putInt("extra_calling_pid", Process.myPid());
            aAnYcst.zDWsfFRp(this);
            this.aXYSYCVY = new MediaBrowser(context, componentName, aAnYcst.eszJ2B0a, bundle2);
        }

        @Override // android.support.v4.media.MediaBrowserCompat.RFQ3AA8
        public void aXYSYCVY() {
            Messenger messenger;
            GU39Hcg gU39Hcg = this.dUI84;
            if (gU39Hcg != null && (messenger = this.oZ7qYn) != null) {
                try {
                    gU39Hcg.eLbhX59K(messenger);
                } catch (RemoteException unused) {
                }
            }
            this.aXYSYCVY.disconnect();
        }

        @Override // android.support.v4.media.MediaBrowserCompat.RFQ3AA8
        public void eLbhX59K() {
            this.aXYSYCVY.connect();
        }

        @Override // android.support.v4.media.MediaBrowserCompat.AAnYcst.InterfaceC0277AAnYcst
        public void eszJ2B0a() {
            this.dUI84 = null;
            this.oZ7qYn = null;
            this.rjljd6i = null;
            this.zDWsfFRp.eszJ2B0a(null);
        }

        @Override // android.support.v4.media.MediaBrowserCompat.RFQ3AA8
        public MediaSessionCompat.Token getSessionToken() {
            if (this.rjljd6i == null) {
                this.rjljd6i = MediaSessionCompat.Token.eszJ2B0a(this.aXYSYCVY.getSessionToken());
            }
            return this.rjljd6i;
        }

        @Override // android.support.v4.media.MediaBrowserCompat.W7Cnq5
        public void ivfTYNl(Messenger messenger, String str, List list, Bundle bundle, Bundle bundle2) {
            if (this.oZ7qYn != messenger) {
                return;
            }
            android.support.v4.media.MY3jR.eszJ2B0a(this.ivfTYNl.get(str));
            boolean z10 = MediaBrowserCompat.aXYSYCVY;
        }

        @Override // android.support.v4.media.MediaBrowserCompat.AAnYcst.InterfaceC0277AAnYcst
        public void osx7Pl0E() {
            try {
                Bundle extras = this.aXYSYCVY.getExtras();
                if (extras == null) {
                    return;
                }
                this.osx7Pl0E = extras.getInt("extra_service_version", 0);
                IBinder iBinderEszJ2B0a = HicDZW.eszJ2B0a(extras, "extra_messenger");
                if (iBinderEszJ2B0a != null) {
                    this.dUI84 = new GU39Hcg(iBinderEszJ2B0a, this.eLbhX59K);
                    Messenger messenger = new Messenger(this.zDWsfFRp);
                    this.oZ7qYn = messenger;
                    this.zDWsfFRp.eszJ2B0a(messenger);
                    try {
                        this.dUI84.eszJ2B0a(this.eszJ2B0a, this.oZ7qYn);
                    } catch (RemoteException unused) {
                    }
                }
                android.support.v4.media.session.AAnYcst aAnYcstM8rcW6 = android.support.v4.media.session.AAnYcst.MY3jR.m8rcW6(HicDZW.eszJ2B0a(extras, "extra_session_binder"));
                if (aAnYcstM8rcW6 != null) {
                    this.rjljd6i = MediaSessionCompat.Token.aXYSYCVY(this.aXYSYCVY.getSessionToken(), aAnYcstM8rcW6);
                }
            } catch (IllegalStateException unused2) {
            }
        }

        @Override // android.support.v4.media.MediaBrowserCompat.AAnYcst.InterfaceC0277AAnYcst
        public void dUI84() {
        }

        @Override // android.support.v4.media.MediaBrowserCompat.W7Cnq5
        public void zDWsfFRp(Messenger messenger) {
        }

        @Override // android.support.v4.media.MediaBrowserCompat.W7Cnq5
        public void oZ7qYn(Messenger messenger, String str, MediaSessionCompat.Token token, Bundle bundle) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class CustomActionResultReceiver extends ResultReceiver {
        @Override // android.support.v4.os.ResultReceiver
        public void eszJ2B0a(int i10, Bundle bundle) {
        }
    }
}
