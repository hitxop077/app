package besgcl9a;

import android.content.Context;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b {
    public static final XbU7b eszJ2B0a = new XbU7b();
    public static final String aXYSYCVY = XbU7b.class.getName();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ObjectInputStream {
        public static final C0765MY3jR njNibPNp = new C0765MY3jR(null);

        /* JADX INFO: renamed from: besgcl9a.XbU7b$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0765MY3jR {
            public /* synthetic */ C0765MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public C0765MY3jR() {
            }
        }

        public MY3jR(InputStream inputStream) {
            super(inputStream);
        }

        @Override // java.io.ObjectInputStream
        public ObjectStreamClass readClassDescriptor() throws ClassNotFoundException, IOException {
            ObjectStreamClass resultClassDescriptor = super.readClassDescriptor();
            if (Intrinsics.areEqual(resultClassDescriptor.getName(), "com.facebook.appevents.AppEventsLogger$AccessTokenAppIdPair$SerializationProxyV1")) {
                resultClassDescriptor = ObjectStreamClass.lookup(besgcl9a.MY3jR.AAnYcst.class);
            } else if (Intrinsics.areEqual(resultClassDescriptor.getName(), "com.facebook.appevents.AppEventsLogger$AppEvent$SerializationProxyV2")) {
                resultClassDescriptor = ObjectStreamClass.lookup(LNd998w.AAnYcst.class);
            }
            Intrinsics.checkNotNullExpressionValue(resultClassDescriptor, "resultClassDescriptor");
            return resultClassDescriptor;
        }
    }

    public static final void aXYSYCVY(AfGFIA afGFIA) {
        Context contextQ1ORKN = ui8rywy.O5Z56VT6.q1ORKN();
        ObjectOutputStream objectOutputStream = null;
        try {
            ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(new BufferedOutputStream(contextQ1ORKN.openFileOutput("AppEventsLogger.persistedevents", 0)));
            try {
                objectOutputStream2.writeObject(afGFIA);
                dwu4u.RkdvoZ.rjljd6i(objectOutputStream2);
            } catch (Throwable unused) {
                objectOutputStream = objectOutputStream2;
                try {
                    contextQ1ORKN.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                } catch (Exception unused2) {
                } finally {
                    dwu4u.RkdvoZ.rjljd6i(objectOutputStream);
                }
            }
        } catch (Throwable unused3) {
        }
    }

    public static final synchronized AfGFIA eszJ2B0a() {
        AfGFIA afGFIA;
        MY3jR mY3jR;
        Throwable th2;
        File fileStreamPath;
        hby71.W7Cnq5.aXYSYCVY();
        Context contextQ1ORKN = ui8rywy.O5Z56VT6.q1ORKN();
        afGFIA = null;
        try {
            try {
                FileInputStream fileInputStreamOpenFileInput = contextQ1ORKN.openFileInput("AppEventsLogger.persistedevents");
                Intrinsics.checkNotNullExpressionValue(fileInputStreamOpenFileInput, "context.openFileInput(PERSISTED_EVENTS_FILENAME)");
                mY3jR = new MY3jR(new BufferedInputStream(fileInputStreamOpenFileInput));
                try {
                    Object object = mY3jR.readObject();
                    if (object == null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.facebook.appevents.PersistedEvents");
                    }
                    AfGFIA afGFIA2 = (AfGFIA) object;
                    dwu4u.RkdvoZ.rjljd6i(mY3jR);
                    try {
                        contextQ1ORKN.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                    } catch (Exception unused) {
                    }
                    afGFIA = afGFIA2;
                    if (afGFIA == null) {
                        afGFIA = new AfGFIA();
                    }
                } catch (FileNotFoundException unused2) {
                    dwu4u.RkdvoZ.rjljd6i(mY3jR);
                    fileStreamPath = contextQ1ORKN.getFileStreamPath("AppEventsLogger.persistedevents");
                    fileStreamPath.delete();
                } catch (Exception unused3) {
                    dwu4u.RkdvoZ.rjljd6i(mY3jR);
                    fileStreamPath = contextQ1ORKN.getFileStreamPath("AppEventsLogger.persistedevents");
                    fileStreamPath.delete();
                } catch (Throwable th3) {
                    th2 = th3;
                    dwu4u.RkdvoZ.rjljd6i(mY3jR);
                    try {
                        contextQ1ORKN.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                    } catch (Exception unused4) {
                    }
                    throw th2;
                }
            } catch (FileNotFoundException unused5) {
                mY3jR = null;
            } catch (Exception unused6) {
                mY3jR = null;
            } catch (Throwable th4) {
                mY3jR = null;
                th2 = th4;
            }
        } catch (Exception unused7) {
        }
        return afGFIA;
    }
}
