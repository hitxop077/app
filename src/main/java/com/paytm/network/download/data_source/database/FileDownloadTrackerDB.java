package com.paytm.network.download.data_source.database;

import android.content.Context;
import androidx.room.H8UuVVi;
import androidx.room.Qq2TyU2J;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/paytm/network/download/data_source/database/FileDownloadTrackerDB;", "Landroidx/room/Qq2TyU2J;", "<init>", "()V", "Lcom/paytm/network/download/data_source/database/FileDownloadTrackerDao;", "fileDownloadTrackerDao", "()Lcom/paytm/network/download/data_source/database/FileDownloadTrackerDao;", "Companion", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class FileDownloadTrackerDB extends Qq2TyU2J {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String DB_NAME = "FileDownloadTrackerDB";
    private static FileDownloadTrackerDB dbInstance;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/paytm/network/download/data_source/database/FileDownloadTrackerDB$Companion;", "", "<init>", "()V", "DB_NAME", "", "dbInstance", "Lcom/paytm/network/download/data_source/database/FileDownloadTrackerDB;", "getInstance", "context", "Landroid/content/Context;", "getFileDownloadTrackerDao", "Lcom/paytm/network/download/data_source/database/FileDownloadTrackerDao;", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final FileDownloadTrackerDao getFileDownloadTrackerDao(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return getInstance(context).fileDownloadTrackerDao();
        }

        public final FileDownloadTrackerDB getInstance(Context context) {
            FileDownloadTrackerDB fileDownloadTrackerDB;
            Intrinsics.checkNotNullParameter(context, "context");
            FileDownloadTrackerDB fileDownloadTrackerDB2 = FileDownloadTrackerDB.dbInstance;
            if (fileDownloadTrackerDB2 != null) {
                return fileDownloadTrackerDB2;
            }
            synchronized (FileDownloadTrackerDB.class) {
                fileDownloadTrackerDB = FileDownloadTrackerDB.dbInstance;
                if (fileDownloadTrackerDB == null) {
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    Qq2TyU2J qq2TyU2JZDWsfFRp = H8UuVVi.eszJ2B0a(applicationContext, FileDownloadTrackerDB.class, FileDownloadTrackerDB.DB_NAME).zDWsfFRp();
                    FileDownloadTrackerDB.dbInstance = (FileDownloadTrackerDB) qq2TyU2JZDWsfFRp;
                    fileDownloadTrackerDB = (FileDownloadTrackerDB) qq2TyU2JZDWsfFRp;
                }
            }
            return fileDownloadTrackerDB;
        }

        private Companion() {
        }
    }

    public abstract FileDownloadTrackerDao fileDownloadTrackerDao();
}
